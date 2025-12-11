cmake_minimum_required(VERSION 3.18.1)

# Declares and names the project
project("voicegenius-native")

# Define the library name
add_library(
        voicegenius-native
        SHARED
        native-lib.cpp)

# Searches for a specified prebuilt library and stores the path as a variable.
# NDK default libraries like 'log' are included here.
find_library(
        log-lib
        log)

# Include the cloned llama.cpp project
# This assumes llama.cpp is cloned in src/main/cpp/llama.cpp
set(LLAMA_BUILD_COMMON ON) # We might need common for sampling
set(LLAMA_CURL OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_SERVER OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_TESTS OFF CACHE BOOL "" FORCE)
set(LLAMA_BUILD_EXAMPLES OFF CACHE BOOL "" FORCE)
add_subdirectory(llama.cpp)

# Specifies libraries CMake should link to your target library.
target_link_libraries(
        voicegenius-native
        llama
        ${log-lib})
