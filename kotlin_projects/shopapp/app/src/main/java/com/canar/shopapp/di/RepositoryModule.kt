// di/RepositoryModule.kt
package com.canar.shopapp.di

import com.canar.shopapp.data.repository.AuthRepositoryImpl
import com.canar.shopapp.data.repository.CategoryRepositoryImpl
import com.canar.shopapp.domain.repository.AuthRepository
import com.canar.shopapp.domain.repository.CategoryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository
}