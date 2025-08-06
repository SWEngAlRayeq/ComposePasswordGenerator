package app.password_generator.di

import app.password_generator.data.remote.PasswordApi
import app.password_generator.data.repo_impl.PasswordRepositoryImpl
import app.password_generator.domain.repo.PasswordRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        interceptor: HttpLoggingInterceptor
    ): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(interceptor)
        .build()

    @Provides
    @Singleton
    fun providePasswordApi(client: OkHttpClient): PasswordApi {
        return Retrofit.Builder()
            .baseUrl("https://passwordwolf.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(PasswordApi::class.java)
    }

    @Provides
    @Singleton
    fun providePasswordRepository(api: PasswordApi): PasswordRepository {
        return PasswordRepositoryImpl(api)
    }

}
