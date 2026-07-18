package com.example.ember.di

import android.content.Context
import com.example.ember.data.datasource.FakeQuizApi
import com.example.ember.data.datasource.QuizApi
import com.example.ember.data.repository.QuizRepositoryImpl
import com.example.ember.domain.repository.QuizRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindQuizRepository(impl: QuizRepositoryImpl): QuizRepository

    companion object {

        @Provides
        @Singleton
        fun provideJson(): Json = Json { ignoreUnknownKeys = true }

        @Provides
        @Singleton
        fun provideQuizApi(
            @ApplicationContext context: Context,
            json: Json,
        ): QuizApi = FakeQuizApi(context, json)
    }
}
