package com.kvadroks.base_module.di

import com.kvadroks.tele_tv.data.repository.DataStoreRepositoryImpl
import com.kvadroks.tele_tv.data.repository.DownloadRepositoryImpl
import com.kvadroks.tele_tv.data.repository.InstallerImpl
import com.kvadroks.tele_tv.data.repository.LocalRepositoryImpl
import com.kvadroks.tele_tv.data.repository.RemoteRepositoryImpl
import com.kvadroks.tele_tv.data.repository.ServiceRepositoryImpl



import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val repoModule = module {
    singleOf(::RemoteRepositoryImpl) { bind<com.kvadroks.tele_tv.domain.repository.RemoteRepository>() }
    singleOf(::DataStoreRepositoryImpl) { bind<com.kvadroks.tele_tv.domain.repository.DataStoreRepository>() }
    singleOf(::DownloadRepositoryImpl) { bind<com.kvadroks.tele_tv.domain.repository.DownloadRepository>() }
    singleOf(::ServiceRepositoryImpl) { bind<com.kvadroks.tele_tv.domain.repository.ServiceRepository>() }
    singleOf(::InstallerImpl) { bind<com.kvadroks.tele_tv.domain.repository.Installer>() }
    singleOf(::LocalRepositoryImpl) { bind<com.kvadroks.tele_tv.domain.repository.LocalRepository>() }

}
