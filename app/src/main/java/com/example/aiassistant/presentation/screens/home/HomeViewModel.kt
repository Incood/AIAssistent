package com.example.aiassistant.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.aiassistant.domain.usecases.home.CreateChatUseCase
import com.example.aiassistant.domain.usecases.home.DeleteChatUseCase
import com.example.aiassistant.domain.usecases.home.GetChatsPagingUseCase
import com.example.aiassistant.domain.usecases.home.GetTokenUseCase
import com.example.aiassistant.presentation.screens.home.state.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getChatsPagingUseCase: GetChatsPagingUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val createChatUseCase: CreateChatUseCase,
    private val deleteChatUseCase: DeleteChatUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val searchQueryFlow = MutableStateFlow("")

    init {
        initialize()
        setupPagingFlow()
    }

    private fun initialize() {
        viewModelScope.launch {
            getTokenUseCase()
        }
    }

    private fun setupPagingFlow() {
        searchQueryFlow
            .debounce(300L)
            .distinctUntilChanged()
            .onEach { query ->
                val pagingFlow = getChatsPagingUseCase(query)
                    .cachedIn(viewModelScope)

                _uiState.update { it.copy(pagingChats = pagingFlow) }
            }
            .launchIn(viewModelScope)
    }

    fun onSearchQueryChange(query: String) {
        searchQueryFlow.value = query
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun toggleSearch() {
        val isSearchActive = !_uiState.value.isSearchActive
        _uiState.update {
            it.copy(
                isSearchActive = isSearchActive,
                searchQuery = if (isSearchActive) it.searchQuery else ""
            )
        }

        if (!isSearchActive) {
            searchQueryFlow.value = ""
        }
    }

    fun clearSearch() {
        _uiState.update {
            it.copy(
                searchQuery = "",
                isSearchActive = false
            )
        }
        searchQueryFlow.value = ""
    }

    fun showCreateChatDialog() {
        _uiState.update { it.copy(showCreateChatDialog = true) }
    }

    fun dismissCreateChatDialog() {
        _uiState.update { it.copy(showCreateChatDialog = false) }
    }

    suspend fun createNewChat(title: String): String? {
        _uiState.update { it.copy(isLoading = true) }

        val result = createChatUseCase(title)

        return result.fold(
            onSuccess = { chat ->
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        showCreateChatDialog = false
                    )
                }
                refreshChats()
                chat.id
            },
            onFailure = { error ->
                _uiState.update {
                    it.copy(
                        error = error.message,
                        isLoading = false,
                        showCreateChatDialog = false
                    )
                }
                null
            }
        )
    }

    fun deleteChat(chatId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            deleteChatUseCase(chatId)
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false) }
                    refreshChats()
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            error = error.message,
                            isLoading = false
                        )
                    }
                }
        }
    }

    private fun refreshChats() {
        val currentQuery = searchQueryFlow.value
        searchQueryFlow.value = currentQuery
    }
}