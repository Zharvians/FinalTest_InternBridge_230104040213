package id.antasari.internbridge_230104040213.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface InternshipDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(internship: InternshipEntity)

    @Query("SELECT * FROM internships")
    suspend fun getAllInternships(): List<InternshipEntity>

    @Query("SELECT * FROM internships WHERE id = :id LIMIT 1")
    suspend fun getInternshipById(id: String): InternshipEntity?
}
