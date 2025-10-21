package com.fastjetservice.myonlineshop.di

import android.content.Context
import androidx.room.Room
import com.fastjetservice.myonlineshop.data.local.db.AppDatabase
import com.fastjetservice.myonlineshop.data.local.db.dao.ProductDao
import com.fastjetservice.myonlineshop.data.local.db.dao.UserDao
import com.fastjetservice.myonlineshop.data.local.ds.DataStoreManager
import com.fastjetservice.myonlineshop.data.remote.api.ApiService
import com.fastjetservice.myonlineshop.data.repository.AuthRepositoryImpl
import com.fastjetservice.myonlineshop.data.repository.HomeRepositoryImpl
import com.fastjetservice.myonlineshop.data.repository.ProductRepositoryImpl
import com.fastjetservice.myonlineshop.domain.repository.AuthRepository
import com.fastjetservice.myonlineshop.domain.repository.HomeRepository
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import com.fastjetservice.myonlineshop.util.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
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
    fun provideRetrofit(): Retrofit {
        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.BODY)

        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext, // Use applicationContext for safety
            AppDatabase::class.java,
            "online_shop.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideProductDao(database: AppDatabase): ProductDao {
        return database.productDao()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    @Singleton
    fun provideDataStoreManager(@ApplicationContext context: Context): DataStoreManager {
        return DataStoreManager(context.applicationContext) // Use applicationContext for safety
    }

    @Provides
    @Singleton
    fun provideAuthRepository(
        api: ApiService,
        userDao: UserDao,
        ds: DataStoreManager // Added DataStoreManager
    ): AuthRepository {
        return AuthRepositoryImpl(api, userDao, ds)
    }

    @Provides
    @Singleton
    fun provideProductRepository(
        api: ApiService,
        productDao: ProductDao,
    ): ProductRepository {
        return ProductRepositoryImpl(api, productDao)
    }

    @Provides
    @Singleton
    fun provideHomeRepository(
        api: ApiService,
    ): HomeRepository {
        return HomeRepositoryImpl(api)
    }
}
