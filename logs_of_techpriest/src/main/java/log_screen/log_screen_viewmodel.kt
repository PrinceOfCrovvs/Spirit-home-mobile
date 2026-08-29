package log_screen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import db.LogDbEntity
import db.LogsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import logs_main_screen.LogUIModel
import logs_main_screen.toDomain
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import javax.inject.Inject


sealed interface LogUiState {

    object Loading : LogUiState
    data class EditMode(val log: Log) : LogUiState
    data class CreateMode(val emptyLog: Log) : LogUiState
    data class Error(val message: String) : LogUiState

}

data class Log(
    val id: Long? = null,
    val title: String = "",
    val time: LocalTime = LocalTime.now(),
    val date: LocalDate = LocalDate.now(),
    val payload: String = "",
    val notificationTime: LocalTime? = null,
    val notificationDate: LocalDate? = null
) {
    fun toDbEntity(): LogDbEntity = LogDbEntity(
        id = id ?: 0,
        title = title,
        timeMillis = time.toNanoOfDay() / 1_000_000,
        dateMillis = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(),
        payload = payload,
        notificationTime = notificationTime?.toNanoOfDay()?.div(1_000_000),
        notificationDate = notificationDate?.atStartOfDay(ZoneId.systemDefault())?.toInstant()
            ?.toEpochMilli()
    )

    fun toUiModel(): LogUIModel = LogUIModel(
        id = id ?: -1,
        title = title,
        time = LocalDateTime.of(date, time)
    )
}



@HiltViewModel
class LogViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val logsRepository: LogsRepository
) : ViewModel() {

    private val _uiState: MutableStateFlow<LogUiState> = MutableStateFlow<LogUiState>(LogUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val logId: Long? = savedStateHandle["logId"]

    init {
        if (logId == null) {
            _uiState.value = LogUiState.CreateMode(Log())
        } else {
            loadLogById(logId)
        }
    }

    private fun loadLogById(id: Long) {
        viewModelScope.launch {
            try {
                val dbLog = logsRepository.getLogById(id)
                if (dbLog != null) {
                    _uiState.value = LogUiState.EditMode(dbLog.toDomain())
                } else {
                    _uiState.value = LogUiState.Error("Лог не найден")
                }
            } catch (e: Exception) {
                _uiState.value = LogUiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }

    fun saveLog() {
        viewModelScope.launch {
            when (val currentState = _uiState.value) {
                is LogUiState.EditMode -> {
                    logsRepository.updateLog(currentState.log.toDbEntity())
                }
                is LogUiState.CreateMode -> {
                    logsRepository.saveLog(currentState.emptyLog.toDbEntity())
                }
                else -> {}
            }
        }
    }

    fun updateTitle(newTitle: String) {
        when (val state = _uiState.value) {
            is LogUiState.CreateMode -> _uiState.value = state.copy(emptyLog = state.emptyLog.copy(title = newTitle))
            is LogUiState.EditMode -> _uiState.value = state.copy(log = state.log.copy(title = newTitle))
            else -> {}
        }
    }

    fun updatePayload(newPayload: String) {
        when (val state = _uiState.value) {
            is LogUiState.CreateMode -> _uiState.value = state.copy(emptyLog = state.emptyLog.copy(payload = newPayload))
            is LogUiState.EditMode -> _uiState.value = state.copy(log = state.log.copy(payload = newPayload))
            else -> {}
        }
    }
}
