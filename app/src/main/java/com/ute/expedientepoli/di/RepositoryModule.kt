package com.ute.expedientepoli.di

import com.ute.expedientepoli.data.local.TokenDataStore
import com.ute.expedientepoli.data.remote.api.AuthApi
import com.ute.expedientepoli.data.remote.api.ExpedienteApi
import com.ute.expedientepoli.data.remote.api.TipoExpedienteApi
import com.ute.expedientepoli.data.remote.api.UserApi
import com.ute.expedientepoli.data.repository.AuthRepositoryImpl
import com.ute.expedientepoli.data.repository.ExpedienteRepositoryImpl
import com.ute.expedientepoli.data.repository.TipoExpedienteRepositoryImpl
import com.ute.expedientepoli.data.repository.UserRepositoryImpl
import com.ute.expedientepoli.domain.repository.AuthRepository
import com.ute.expedientepoli.domain.repository.ExpedienteRepository
import com.ute.expedientepoli.domain.repository.TipoExpedienteRepository
import com.ute.expedientepoli.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideTipoExpedienteRepository(
        api: TipoExpedienteApi
    ): TipoExpedienteRepository = TipoExpedienteRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideAuthRepository(
        api: AuthApi,
        tokenDataStore: TokenDataStore
    ): AuthRepository = AuthRepositoryImpl(api, tokenDataStore)

    @Provides
    @Singleton
    fun provideExpedienteRepository(
        api: ExpedienteApi
    ): ExpedienteRepository = ExpedienteRepositoryImpl(api)

    @Provides
    @Singleton
    fun provideUserRepository(
        api: UserApi
    ): UserRepository = UserRepositoryImpl(api)

}
