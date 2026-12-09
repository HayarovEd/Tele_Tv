package com.kvadroks.base_module.di

import com.kvadroks.impuls.tele_tv.data.repository.DataStoreRepositoryImpl
import com.kvadroks.impuls.tele_tv.data.repository.DownloadRepositoryImpl
import com.kvadroks.impuls.tele_tv.data.repository.InstallerImpl
import com.kvadroks.impuls.tele_tv.data.repository.LocalRepositoryImpl
import com.kvadroks.impuls.tele_tv.data.repository.RemoteRepositoryImpl
import com.kvadroks.impuls.tele_tv.data.repository.ServiceRepositoryImpl
import com.kvadroks.impuls.tele_tv.domain.repository.DataStoreRepository
import com.kvadroks.impuls.tele_tv.domain.repository.DownloadRepository
import com.kvadroks.impuls.tele_tv.domain.repository.Installer
import com.kvadroks.impuls.tele_tv.domain.repository.LocalRepository
import com.kvadroks.impuls.tele_tv.domain.repository.RemoteRepository
import com.kvadroks.impuls.tele_tv.domain.repository.ServiceRepository


import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val repoModule = module {
    singleOf(::RemoteRepositoryImpl) { bind<RemoteRepository>() }
    singleOf(::DataStoreRepositoryImpl) { bind<DataStoreRepository>() }
    singleOf(::DownloadRepositoryImpl) { bind<DownloadRepository>() }
    singleOf(::ServiceRepositoryImpl) { bind<ServiceRepository>() }
    singleOf(::InstallerImpl) { bind<Installer>() }
    singleOf(::LocalRepositoryImpl) { bind<LocalRepository>() }

}
