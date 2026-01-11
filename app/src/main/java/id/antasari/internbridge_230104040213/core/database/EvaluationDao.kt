package id.antasari.internbridge_230104040213.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface EvaluationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(evaluation: EvaluationEntity)

    @Query("SELECT * FROM evaluations WHERE userId = :userId")
    suspend fun getEvaluationsByUser(userId: String): List<EvaluationEntity>

    @Query("SELECT * FROM evaluations WHERE id = :id LIMIT 1")
    suspend fun getEvaluationById(id: String): EvaluationEntity?
}
