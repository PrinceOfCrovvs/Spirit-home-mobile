package db

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class LogsRepository @Inject constructor(
    private val logsDao: LogsDao
) {
    suspend fun saveLog(log: LogDbEntity) = logsDao.insertLog(log)

    suspend fun updateLog(log: LogDbEntity) = logsDao.updateLog(log)

    fun getAllLogs(): Flow<List<LogDbEntity>> = logsDao.getAll()

    suspend fun getLogById(id: Long): LogDbEntity? = logsDao.getLogById(id)

    suspend fun deleteLogs(targetLogsIds: Set<Long>) = logsDao.deleteLogs(targetLogsIds)
}