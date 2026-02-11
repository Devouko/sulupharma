package com.sulufirm.ecommerce.di

import android.content.Context
import androidx.room.Room
import com.sulufirm.ecommerce.data.local.CartDao
import com.sulufirm.ecommerce.data.local.ProductDao
import com.sulufirm.ecommerce.data.local.SuluFirmDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SuluFirmDatabase {
        return Room.databaseBuilder(
            context,
            SuluFirmDatabase::class.java,
            "sulufirm_db"
        ).build()
    }
    
    @Provides
    fun provideCartDao(database: SuluFirmDatabase): CartDao {
        return database.cartDao()
    }
    
    @Provides
    fun provideProductDao(database: SuluFirmDatabase): ProductDao {
        return database.productDao()
    }
}
