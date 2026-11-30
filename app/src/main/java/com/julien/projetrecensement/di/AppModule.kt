package com.julien.projetrecensement.di

import com.julien.projetrecensement.data.remote.AuthApi
import com.julien.projetrecensement.data.remote.PapillonApi
import com.julien.projetrecensement.data.remote.createHttpClient
import com.julien.projetrecensement.data.session.SessionManager
import com.julien.projetrecensement.presentation.LoginViewModel
import com.julien.projetrecensement.presentation.PapillonDetailsViewModel
import com.julien.projetrecensement.presentation.PapillonViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val appModule = module {
    // get => recuperer le paramètre
    viewModel { PapillonViewModel(get(), get()) }
    viewModel { (papillonId: Int) -> PapillonDetailsViewModel(papillonId, get()) }
    viewModel { LoginViewModel(get(), get()) }
    // single => une seule instance partagée dans toute l'appli (le token est donc le même partout)
    single { SessionManager(androidContext()) }
    single { createHttpClient(get()) }
    single { PapillonApi(get()) }
    single { AuthApi(get()) }
}