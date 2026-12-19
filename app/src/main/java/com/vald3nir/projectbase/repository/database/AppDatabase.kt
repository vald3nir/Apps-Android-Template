package com.vald3nir.projectbase.repository.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.vald3nir.projectbase.BuildConfig
import com.vald3nir.projectbase.repository.database.dao.ExemploDao
import com.vald3nir.projectbase.repository.database.dao.ExemploEntity

@Database(
    version = BuildConfig.DB_VERSION,
    exportSchema = false,
    entities = [
        ExemploEntity::class,
    ],
)
@TypeConverters(DatabaseConverters::class)
internal abstract class AppDatabase : RoomDatabase() {
    abstract fun getExemploDao(): ExemploDao
}