package com.ute.expedientepoli.ui.expediente

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.expedientepoli.domain.model.Expediente
import com.ute.expedientepoli.domain.model.ExpedienteFilters
import com.ute.expedientepoli.domain.model.ExpedientePayload
import com.ute.expedientepoli.domain.repository.ExpedienteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExpedienteViewModel @Inject constructor(
    private val repository: ExpedienteRepository
) : ViewModel() {

    var state by mutableStateOf(ExpedienteState())
        private set

    // Form states
    var numeroCaso by mutableStateOf("")
    var descripcion by mutableStateOf("")
    var estadoSeleccionado by mutableStateOf("ABIERTO")

    init {
        loadExpedientes()
    }

    fun loadExpedientes(isRefresh: Boolean = false) {
        if (isRefresh) {
            state = state.copy(page = 1, expedientes = emptyList())
        }
        
        if (state.isLoading || (!isRefresh && state.expedientes.size >= state.totalCount && state.totalCount > 0)) return

        viewModelScope.launch {
            state = state.copy(isLoading = true, error = null)
            val filters = ExpedienteFilters(
                search = state.searchQuery,
                page = state.page
            )
            
            repository.getExpedientes(filters)
                .onSuccess { (list, total) ->
                    state = state.copy(
                        expedientes = if (isRefresh) list else state.expedientes + list,
                        totalCount = total,
                        isLoading = false,
                        page = state.page + 1
                    )
                }
                .onFailure {
                    state = state.copy(isLoading = false, error = it.message ?: "Error desconocido")
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        state = state.copy(searchQuery = query)
        // Debounce search could be added here
        loadExpedientes(isRefresh = true)
    }

    fun createExpediente(onSuccess: () -> Unit) {
        viewModelScope.launch {
            state = state.copy(isSaving = true, error = null)
            val payload = ExpedientePayload(
                numeroCaso = numeroCaso,
                descripcion = descripcion,
                estado = estadoSeleccionado
            )
            repository.createExpediente(payload)
                .onSuccess {
                    state = state.copy(isSaving = false)
                    onSuccess()
                    loadExpedientes(isRefresh = true)
                    clearForm()
                }
                .onFailure {
                    state = state.copy(isSaving = false, error = it.message ?: "Error al guardar")
                }
        }
    }

    private fun clearForm() {
        numeroCaso = ""
        descripcion = ""
        estadoSeleccionado = "ABIERTO"
    }
}

data class ExpedienteState(
    val expedientes: List<Expediente> = emptyList(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val page: Int = 1,
    val totalCount: Int = 0
)
