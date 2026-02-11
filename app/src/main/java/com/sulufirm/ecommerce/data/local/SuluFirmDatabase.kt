package com.sulufirm.ecommerce.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [CartItemEntity::class, ProductEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SuluFirmDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
    abstract fun productDao(): ProductDao
}
