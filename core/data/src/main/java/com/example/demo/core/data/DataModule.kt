package com.example.demo.core.data

import android.content.Context
import coil3.ImageLoader
import coil3.disk.DiskCache
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.request.crossfade
import com.example.demo.core.data.api.UserApiService
import com.example.demo.core.data.repository.UserRepository
import com.example.demo.core.data.repository.UserRepositoryImpl
import com.example.demo.core.network.CacheDir
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okio.Path.Companion.toOkioPath
import retrofit2.Retrofit
import java.io.File
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    companion object {

        private const val COIL_DISK_CACHE_SIZE = 50L * 1024 * 1024 // 50 MB

        @Provides
        @Singleton
        @CacheDir
        fun provideCacheDir(@ApplicationContext context: Context): File {
            return context.cacheDir
        }

        @Provides
        @Singleton
        fun provideUserApiService(retrofit: Retrofit): UserApiService {
            return retrofit.create(UserApiService::class.java)
        }

        @Provides
        @Singleton
        fun provideCoilImageLoader(
            okHttpClient: OkHttpClient,
            @ApplicationContext context: Context
        ): ImageLoader {
            return ImageLoader.Builder(context)
                .components {
                    add(OkHttpNetworkFetcherFactory(callFactory = { okHttpClient }))
                }
                .crossfade(true)
                .diskCache {
                    DiskCache.Builder()
                        .directory(context.cacheDir.resolve("coil_image_cache").toOkioPath())
                        .maxSizeBytes(COIL_DISK_CACHE_SIZE)
                        .build()
                }
                .build()
        }
    }
}
