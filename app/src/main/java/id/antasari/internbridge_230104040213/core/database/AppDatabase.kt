package id.antasari.internbridge_230104040213.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [
        UserEntity::class,
        InternshipEntity::class,
        ReportEntity::class,
        EvaluationEntity::class,
        MessageEntity::class
    ],
    version = 1,
    exportSchema = false // hilangkan warning schema
)
@TypeConverters(Converters::class, DatabaseConverters::class)
abstract class AppDatabase : RoomDatabase() {

    // =====================
    // DAO ABSTRACTS
    // =====================
    abstract fun userDao(): UserDao
    abstract fun internshipDao(): InternshipDao
    abstract fun reportDao(): ReportDao
    abstract fun evaluationDao(): EvaluationDao
    abstract fun messageDao(): MessageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "internbridge_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        fun destroyInstance() {
            INSTANCE = null
        }
    }
}

// =====================
// TYPE CONVERTERS
// =====================
class DatabaseConverters {

    @androidx.room.TypeConverter
    fun fromListString(value: List<String>?): String? {
        return value?.joinToString(",")
    }

    @androidx.room.TypeConverter
    fun toListString(value: String?): List<String>? {
        return value?.split(",")?.map { it.trim() }
    }
}
