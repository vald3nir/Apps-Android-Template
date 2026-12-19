package com.vald3nir.projectbase.repository.database.dao

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "exemplo")
internal data class ExemploEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id") val id: Long,
    @ColumnInfo(name = "name") val name: String,
)

@Dao
internal interface ExemploDao {

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(entity: ExemploEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entities: List<ExemploEntity>)

    @Query("DELETE FROM exemplo")
    suspend fun deleteAll()

    @Transaction
    suspend fun clearAndInsertAll(entities: List<ExemploEntity>) {
        deleteAll()
        insertAll(entities)
    }

    @Query("SELECT * FROM exemplo")
    fun getAllFlow(): Flow<List<ExemploEntity>>
}