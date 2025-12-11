package io.apptitude.voicegenius.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import io.apptitude.voicegenius.data.model.Transcript

@Database(entities = [Transcript::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transcriptDao(): TranscriptDao
}
