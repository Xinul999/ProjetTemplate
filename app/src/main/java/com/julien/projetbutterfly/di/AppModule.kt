package com.julien.projetbutterfly.di

import com.julien.projetbutterfly.data.location.LocationProvider
import com.julien.projetbutterfly.data.remote.AuthApi
import com.julien.projetbutterfly.data.remote.ObservationApi
import com.julien.projetbutterfly.data.remote.PapillonApi
import com.julien.projetbutterfly.data.remote.createHttpClient
import com.julien.projetbutterfly.data.session.SessionManager
import com.julien.projetbutterfly.data.session.TokenManager
import com.julien.projetbutterfly.presentation.EditionObservationViewModel
import com.julien.projetbutterfly.presentation.LieuViewModel
import com.julien.projetbutterfly.presentation.LoginViewModel
import com.julien.projetbutterfly.presentation.MapViewModel
import com.julien.projetbutterfly.presentation.MonObservationViewModel
import com.julien.projetbutterfly.presentation.ObservationsViewModel
import com.julien.projetbutterfly.presentation.PapillonDetailsViewModel
import com.julien.projetbutterfly.presentation.PapillonViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val appModule = module {
    // get => recuperer le paramètre
    viewModel { PapillonViewModel(get(), get(), get(), get()) }
    viewModel { (papillonId: Int) -> PapillonDetailsViewModel(papillonId, get(), get(), get() ) }
    viewModel { LoginViewModel(get(), get()) }
    viewModel { MapViewModel(get()) }
    viewModel { LieuViewModel(get()) }
    viewModel { (type: String, nom: String) -> ObservationsViewModel(type, nom, get(), get()) }
    viewModel { MonObservationViewModel(get(), get()) }
    viewModel { (releve: String) -> EditionObservationViewModel(releve,get(), get()) }
    // single => une seule instance partagée dans toute l'appli (le token est donc le même partout)
    single { SessionManager(androidContext()) }
    single { createHttpClient(get()) }
    single { PapillonApi(get()) }
    single { AuthApi(get()) }
    single { LocationProvider(androidContext())}
    single { TokenManager(get(), get()) }
    single { ObservationApi(get(), get()) }
}