package com.example.playlistmaker.di

import com.example.playlistmaker.data.network.MusicApi
import com.example.playlistmaker.data.network.NetworkClient
import com.example.playlistmaker.data.network.RetrofitNetworkClient
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.media.MediaPlayer
import com.google.gson.Gson
import android.content.Context
import android.content.SharedPreferences
import com.example.playlistmaker.utils.PLAYLIST_MAKER_PREFERENCES
import org.koin.android.ext.koin.androidContext
import com.example.playlistmaker.utils.SEARCH_HISTORY_PREFERENCES

private const val MUSIC_BASE_URL = "https://itunes.apple.com/"

val dataModule = module {

    single {
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(MUSIC_BASE_URL)
            .client(get<OkHttpClient>())
            .addConverterFactory(GsonConverterFactory.create(get<Gson>()))
            .build()
    }

    single<MusicApi> {
        get<Retrofit>().create(MusicApi::class.java)
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get())
    }

    single {
        Gson()
    }

    factory {
        MediaPlayer()
    }

    single<SharedPreferences>(SEARCH_HISTORY_PREFS) {
        androidContext().getSharedPreferences(
            SEARCH_HISTORY_PREFERENCES,
            Context.MODE_PRIVATE
        )
    }

    single<SharedPreferences>(SETTINGS_PREFS) {
        androidContext().getSharedPreferences(
            PLAYLIST_MAKER_PREFERENCES,
            Context.MODE_PRIVATE
        )
    }
}