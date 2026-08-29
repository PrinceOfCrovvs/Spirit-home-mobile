package logs_main_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import db.LogDbEntity
import db.LogsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import log_screen.Log
import java.time.Instant
import java.time.ZoneId
import javax.inject.Inject


fun LogDbEntity.toDomain(): Log = Log(
    id = id,
    title = title,
    time = Instant.ofEpochMilli(timeMillis).atZone(ZoneId.systemDefault()).toLocalTime(),
    date = Instant.ofEpochMilli(dateMillis).atZone(ZoneId.systemDefault()).toLocalDate(),
    payload = payload,
    notificationTime = notificationTime?.let {
        Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalTime()
    },
    notificationDate = notificationDate?.let {
        Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
    }
)



@HiltViewModel
class LogsViewModel @Inject constructor(
    private val logsRepo: LogsRepository
) : ViewModel() {


    val logs: StateFlow<Set<Log>> = logsRepo
        .getAllLogs()
        .map { entities ->
            entities.map { it.toDomain() }.toSet()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptySet()
        )

    val uiLogs: StateFlow<List<LogUIModel>> = logs.map { logs ->
        logs.map { it.toUiModel() }.toList()
    }
    .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _selectedLogs = MutableStateFlow<Set<Long>>(emptySet())
    val selectedLogs: StateFlow<Set<Long>> = _selectedLogs

    fun updateSelectedLogs(id: Long) {

        if (id in _selectedLogs.value) {
            _selectedLogs.update { currentSet ->
                currentSet - id
            }
        } else {
            _selectedLogs.update { currentSet ->
                currentSet + id
            }
        }
    }

    fun deleteLogs() {

        viewModelScope.launch {
            logsRepo.deleteLogs(selectedLogs.value)
        }
    }


}