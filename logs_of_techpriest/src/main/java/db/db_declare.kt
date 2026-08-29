package db

import android.content.Context
import androidx.room3.ColumnInfo
import androidx.room3.Dao
import androidx.room3.Database
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.PrimaryKey
import androidx.room3.Query
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.room3.Update
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "logs")
data class LogDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val title: String,
    @ColumnInfo(name = "time") val timeMillis: Long,
    @ColumnInfo(name = "date") val dateMillis: Long,
    val payload: String,
    @ColumnInfo(name = "notification_time") val notificationTime: Long? = 0,
    @ColumnInfo(name = "notification_date") val notificationDate: Long? = 0,
)




@Dao
interface LogsDao {
    @Insert
    suspend fun insertLog(log: LogDbEntity)

    @Update
    suspend fun updateLog(log: LogDbEntity)

    @Query("SELECT * FROM logs")
    fun getAll(): Flow<List<LogDbEntity>>

    @Query("SELECT * FROM logs WHERE id = :id")
    suspend fun getLogById(id: Long): LogDbEntity?

    @Query("DELETE FROM logs WHERE id IN (:targetLogsIds)")
    suspend fun deleteLogs(targetLogsIds: Set<Long>)
}


@Database(
    version = 1,
    entities = [LogDbEntity::class],
    exportSchema = true
)
abstract class LogsDatabase: RoomDatabase() {

    abstract fun getLogsDao(): LogsDao

}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ): LogsDatabase =
        Room.databaseBuilder(context, LogsDatabase::class.java, "database.db").build()

    @Provides
    fun provideLogsDao(database: LogsDatabase): LogsDao {
        return database.getLogsDao()
    }
}



