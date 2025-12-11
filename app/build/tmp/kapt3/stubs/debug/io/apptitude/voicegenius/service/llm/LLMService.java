package io.apptitude.voicegenius.service.llm;

import io.apptitude.voicegenius.data.model.LLMMessage;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u00a6@\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2 = {"Lio/apptitude/voicegenius/service/llm/LLMService;", "", "generate", "Lkotlinx/coroutines/flow/Flow;", "", "history", "", "Lio/apptitude/voicegenius/data/model/LLMMessage;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadModel", "", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unload", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface LLMService {
    
    /**
     * Loads the model from the specified path.
     * @param path Absolute path to the .gguf model file, or null for remote services.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object loadModel(@org.jetbrains.annotations.Nullable()
    java.lang.String path, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion);
    
    /**
     * Generates a response based on the conversation history.
     * Returns a Flow to support streaming (even if the backend isn't streaming yet, the UI expects it).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generate(@org.jetbrains.annotations.NotNull()
    java.util.List<io.apptitude.voicegenius.data.model.LLMMessage> history, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<java.lang.String>> $completion);
    
    /**
     * Unloads the model to free up memory (Crucial for mobile).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object unload(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}