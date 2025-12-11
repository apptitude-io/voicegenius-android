package io.apptitude.voicegenius.data.remote

import io.apptitude.voicegenius.data.model.SidecarRequest
import io.apptitude.voicegenius.data.model.SidecarResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface SidecarService {
    @POST("/chat")
    suspend fun chat(@Body request: SidecarRequest): SidecarResponse
}
