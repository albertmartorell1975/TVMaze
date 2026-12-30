package com.albertmartorell.tvmaze.data.di

import com.albertmartorell.tvmaze.data.cache.InMemoryShowCache
import com.albertmartorell.tvmaze.data.cache.ShowCacheDataSource
import com.albertmartorell.tvmaze.data.cache.SystemTimeProvider
import com.albertmartorell.tvmaze.data.cache.TimeProvider
import com.albertmartorell.tvmaze.data.repository.ShowRepositoryImpl
import com.albertmartorell.tvmaze.domain.repository.ShowRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataBindingsModule {

    @Binds
    @Singleton
    abstract fun bindShowRepository(impl: ShowRepositoryImpl): ShowRepository

    @Binds
    @Singleton
    abstract fun bindShowCacheDataSource(impl: InMemoryShowCache): ShowCacheDataSource

    @Binds
    @Singleton
    abstract fun bindTimeProvider(impl: SystemTimeProvider): TimeProvider
}
