package io.apptitude.voicegenius.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import io.apptitude.voicegenius.data.model.Transcript
import kotlinx.coroutines.flow.Flow

@Dao
interface TranscriptDao {
    @Query("SELECT * FROM transcripts ORDER BY timestamp DESC")
    fun getAll(): Flow<List<Transcript>>

    @Insert
    suspend fun insert(transcript: Transcript)

    @Query("DELETE FROM transcripts")
    suspend fun clearAll()
}
