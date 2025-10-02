package com.vinu.characterlist.di

import android.content.Context
import androidx.room.Room
import com.vinu.characterlist.data.api.HarryPotterApi
import com.vinu.characterlist.data.database.CharacterDao
import com.vinu.characterlist.data.database.CharacterListDatabase
import com.vinu.characterlist.data.database.Converters
import com.vinu.characterlist.data.database.LocalCharacterListRepository
import com.vinu.characterlist.data.repository.CharacterListRepositoryImp
import com.vinu.characterlist.data.repository.CharacterListService
import com.vinu.characterlist.data.repository.CharacterMapper
import com.vinu.characterlist.domain.repository.CharacterListRepository
import com.vinu.characterlist.utils.Constants.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class CharacterListModule {

    @Singleton
    @Provides
    fun provideHarryPotterApi(retrofit: Retrofit): HarryPotterApi =
        retrofit.create(HarryPotterApi::class.java)

    @Singleton
    @Provides
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(OkHttpClient())
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Singleton
    @Provides
    fun provideCharacterListRepository(
        service: CharacterListService,
        mapper: CharacterMapper,
        localRepo: LocalCharacterListRepository
    ): CharacterListRepository =
        CharacterListRepositoryImp(service, mapper, localRepo)

    @Singleton
    @Provides
    fun provideCharacterDao(database: CharacterListDatabase): CharacterDao = database.characterDao()

    @Singleton
    @Provides
    fun provideCharacterDatabase(
        @ApplicationContext context: Context,
        converters: Converters
    ): CharacterListDatabase = Room.databaseBuilder(
        context,
        CharacterListDatabase::class.java,
        "characters_db"
    )
        .fallbackToDestructiveMigration(false)
        .addTypeConverter(converters)
        .build()

}