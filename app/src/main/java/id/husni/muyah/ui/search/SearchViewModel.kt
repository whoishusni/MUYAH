package id.husni.muyah.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.husni.muyah.data.source.MuyahRepository
import id.husni.muyah.data.source.local.database.SearchWordResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SearchUiState(
    val query: String = "",
    val results: List<SearchWordResult> = emptyList(),
    val isLoading: Boolean = false
)

class SearchViewModel(private val muyahRepository: MuyahRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun search(query: String) {
        val trimmed = query.trim()
        _uiState.update { it.copy(query = query) }

        searchJob?.cancel()
        if (trimmed.isEmpty()) {
            _uiState.update { it.copy(results = emptyList(), isLoading = false) }
            return
        }

        searchJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            muyahRepository.ensureAllSeeded()
            val results = muyahRepository.searchIndonesianWords(trimmed)
            _uiState.update { it.copy(results = results, isLoading = false) }
        }
    }
}
