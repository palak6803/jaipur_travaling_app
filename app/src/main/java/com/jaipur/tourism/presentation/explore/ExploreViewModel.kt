package com.jaipur.tourism.presentation.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jaipur.tourism.domain.model.Destination
import com.jaipur.tourism.domain.model.DestinationCategory
import com.jaipur.tourism.domain.repository.DestinationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExploreUiState(
    val featured: List<Destination> = emptyList(),
    val destinations: List<Destination> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedCategory: DestinationCategory = DestinationCategory.ALL,
    val searchQuery: String = "",
    val isOffline: Boolean = false
)

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val destinationRepository: DestinationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState())
    val uiState: StateFlow<ExploreUiState> = _uiState.asStateFlow()

    init {
        loadFeatured()
        loadDestinations()
        refresh()
    }

    private fun loadFeatured() {
        viewModelScope.launch {
            destinationRepository.getFeaturedDestinations()
                .catch { _uiState.update { it.copy(error = it.error) } }
                .collect { featured -> _uiState.update { it.copy(featured = featured) } }
        }
    }

    private fun loadDestinations() {
        viewModelScope.launch {
            val state = _uiState.value
            destinationRepository.getDestinations(
                category = if (state.selectedCategory == DestinationCategory.ALL) null else state.selectedCategory.name,
                search = state.searchQuery.ifBlank { null }
            ).catch { _uiState.update { it.copy(error = "Failed to load destinations") } }
             .collect { destinations -> _uiState.update { it.copy(destinations = destinations, isLoading = false) } }
        }
    }

    fun selectCategory(category: DestinationCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
        loadDestinations()
    }

    fun onSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        loadDestinations()
    }

    private fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                destinationRepository.refreshDestinations()
                _uiState.update { it.copy(isLoading = false, isOffline = false) }
            } catch (_: Exception) {
                _uiState.update { it.copy(isLoading = false, isOffline = true) }
            }
        }
    }
}
