package com.example.smart_notes.di

import android.app.Application
import androidx.room.Room
import com.example.smart_notes.data.local.AppDatabase
import com.example.smart_notes.data.remote.SummarizerApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "smart_notes_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideNoteDao(db: AppDatabase) = db.noteDao()

    @Provides
    @Singleton
    fun provideSummarizerApi(): SummarizerApi {
        return Retrofit.Builder()
            // FIXED: Updated to the new Hugging Face Router URL
            .baseUrl("https://router.huggingface.co/hf-inference/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SummarizerApi::class.java)
    }
}