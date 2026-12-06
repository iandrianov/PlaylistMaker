package com.example.playlistmaker.di

import com.example.playlistmaker.data.repository.MediaPlayerRepository
import com.example.playlistmaker.domain.repository.PlayerRepository
import com.example.playlistmaker.search.data.repository.SearchHistoryRepositoryImpl
import com.example.playlistmaker.search.data.repository.TracksRepositoryImpl
import com.example.playlistmaker.search.domain.repository.SearchHistoryRepository
import com.example.playlistmaker.search.domain.repository.TracksRepository
import com.example.playlistmaker.settings.data.SettingsRepositoryImpl
import com.example.playlistmaker.settings.domain.SettingsRepository
import org.koin.dsl.module

val repositoryModule = module {

    single<TracksRepository> {
        TracksRepositoryImpl(get())
    }

    single<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(
            get(SEARCH_HISTORY_PREFS),
            get()
        )
    }

    single<SettingsRepository> {
        SettingsRepositoryImpl(
            get(SETTINGS_PREFS)
        )
    }

    factory<PlayerRepository> {
        MediaPlayerRepository(get())
    }
}