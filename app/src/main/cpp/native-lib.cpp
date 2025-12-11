#include <jni.h>
#include <string>
#include <android/log.h>
#include <vector>
#include "llama.h"

#define TAG "VoiceGeniusNative"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, TAG, __VA_ARGS__)

static llama_model *g_model = nullptr;
static llama_context *g_ctx = nullptr;

extern "C" {

JNIEXPORT jboolean JNICALL
Java_io_apptitude_voicegenius_service_llm_LlamaCppService_loadModelNative(JNIEnv *env, jobject thiz, jstring path) {
    const char *nativePath = env->GetStringUTFChars(path, 0);
    LOGD("Loading model from: %s", nativePath);
    
    llama_backend_init();

    llama_model_params model_params = llama_model_default_params();
    // Use modern API: llama_model_load_from_file
    g_model = llama_model_load_from_file(nativePath, model_params);
    
    env->ReleaseStringUTFChars(path, nativePath);

    if (g_model == nullptr) {
        LOGE("Failed to load model");
        return JNI_FALSE;
    }

    // Create Context
    llama_context_params ctx_params = llama_context_default_params();
    ctx_params.n_ctx = 2048; 
    
    // Modern API replacement
    g_ctx = llama_init_from_model(g_model, ctx_params);
    
    if (g_ctx == nullptr) {
        LOGE("Failed to create context");
        llama_model_free(g_model);
        g_model = nullptr;
        return JNI_FALSE;
    }

    LOGD("Model loaded successfully");
    return JNI_TRUE;
}

JNIEXPORT void JNICALL
Java_io_apptitude_voicegenius_service_llm_LlamaCppService_unloadNative(JNIEnv *env, jobject thiz) {
    LOGD("Unloading model");
    if (g_ctx != nullptr) {
        llama_free(g_ctx);
        g_ctx = nullptr;
    }
    if (g_model != nullptr) {
        llama_model_free(g_model); // Modern API
        g_model = nullptr;
    }
    llama_backend_free();
}

// Helper to replace llama_batch_add which might be missing in headers or static/inline
void batch_add(struct llama_batch &batch, llama_token id, llama_pos pos, const std::vector<llama_seq_id> &seq_ids, bool logits) {
    batch.token[batch.n_tokens] = id;
    batch.pos[batch.n_tokens] = pos;
    batch.n_seq_id[batch.n_tokens] = seq_ids.size();
    for (size_t i = 0; i < seq_ids.size(); ++i) {
        batch.seq_id[batch.n_tokens][i] = seq_ids[i];
    }
    batch.logits[batch.n_tokens] = logits;
    batch.n_tokens++;
}

void batch_clear(struct llama_batch &batch) {
    batch.n_tokens = 0;
}

JNIEXPORT void JNICALL
Java_io_apptitude_voicegenius_service_llm_LlamaCppService_generateNative(JNIEnv *env, jobject thiz, jstring prompt, jobject callback) {
    if (g_model == nullptr || g_ctx == nullptr) {
        LOGE("Model not loaded");
        return;
    }

    const char *nativePrompt = env->GetStringUTFChars(prompt, 0);
    std::string promptStr(nativePrompt);
    env->ReleaseStringUTFChars(prompt, nativePrompt);

    LOGD("Generating for prompt: %s", promptStr.c_str());

    jclass callbackClass = env->GetObjectClass(callback);
    jmethodID onTokenMethod = env->GetMethodID(callbackClass, "onToken", "(Ljava/lang/String;)V");

    if (onTokenMethod == nullptr) {
        LOGE("Could not find onToken method");
        return;
    }

    // Modern Tokenize needs vocab
    const llama_vocab *vocab = llama_model_get_vocab(g_model);

    std::vector<llama_token> tokens_list;
    // Heuristic size...
    tokens_list.resize(promptStr.size() + 16); 
    
    // llama_tokenize takes vocab
    int n_tokens = llama_tokenize(vocab, promptStr.c_str(), promptStr.length(), tokens_list.data(), tokens_list.size(), true, false);
    if (n_tokens < 0) {
        tokens_list.resize(-n_tokens);
        n_tokens = llama_tokenize(vocab, promptStr.c_str(), promptStr.length(), tokens_list.data(), tokens_list.size(), true, false);
    }
    tokens_list.resize(n_tokens);

    LOGD("Tokenized %d tokens", n_tokens);

    // Prepare batch
    llama_batch batch = llama_batch_init(2048, 0, 1);
    
    // Add prompt
    for (int i = 0; i < n_tokens; i++) {
        batch_add(batch, tokens_list[i], i, {0}, false);
    }
    // Enable logits for last token
    batch.logits[batch.n_tokens - 1] = true;

    if (llama_decode(g_ctx, batch) != 0) {
        LOGE("llama_decode failed");
        return;
    }

    int n_cur = batch.n_tokens;
    int n_decode = 0;
    const int max_tokens = 100;

    while (n_decode < max_tokens) {
        // Modern vocabulary API: takes vocab
        auto n_vocab = llama_vocab_n_tokens(vocab);
        auto * logits = llama_get_logits_ith(g_ctx, batch.n_tokens - 1);
        
        llama_token new_token_id = 0;
        float max_prob = -1e9;
        // Naive greedy sampling
        for (int i = 0; i < n_vocab; i++) {
            if (logits[i] > max_prob) {
                max_prob = logits[i];
                new_token_id = i;
            }
        }

        // EOS check: takes vocab
        if (new_token_id == llama_vocab_eos(vocab)) {
            LOGD("EOS reached");
            break;
        }

        char buf[256];
        // token_to_piece: takes vocab
        // signature: vocab, token, buf, length, lstrip, special
        int n = llama_token_to_piece(vocab, new_token_id, buf, sizeof(buf), 0, false);
        if (n < 0) {
             // ignore error
        } else {
            buf[n] = '\0';
            std::string piece(buf);
            
            jstring jPiece = env->NewStringUTF(piece.c_str());
            env->CallVoidMethod(callback, onTokenMethod, jPiece);
            env->DeleteLocalRef(jPiece);
        }

        batch_clear(batch);
        batch_add(batch, new_token_id, n_cur, {0}, true);
        
        n_cur++;
        n_decode++;

        if (llama_decode(g_ctx, batch) != 0) {
            LOGE("llama_decode failed during generation");
            break;
        }
    }
    
    llama_batch_free(batch);
    LOGD("Generation complete");
}

}
