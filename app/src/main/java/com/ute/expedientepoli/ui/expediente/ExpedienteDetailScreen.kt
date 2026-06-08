package com.ute.expedientepoli.ui.expediente

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ute.expedientepoli.domain.model.Expediente
import com.ute.expedientepoli.domain.model.Movimiento
import com.ute.expedientepoli.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpedienteDetailScreen(
    expedienteId: Int,
    viewModel: ExpedienteViewModel,
    onBack: () -> Unit
) {
    var detailExpediente by remember { mutableStateOf<Expediente?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Using a simple state for now, ideally this would be in the ViewModel
    // but we'll fetch it here for speed of implementation
    // In a real app, viewModel.getExpediente(expedienteId) would be called
    
    // For this task, we will just assume the ViewModel has a way to get it or we fetch it here.
    // Let's add it to ViewModel for consistency.

    LaunchedEffect(expedienteId) {
        // We simulate fetching it
        // viewModel.loadExpedienteDetail(expedienteId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Expediente", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Accent,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        // Placeholder for content
        Box(modifier = Modifier.fillMaxSize().padding(padding).background(Background)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Cargando detalles del expediente ID: $expedienteId...", color = TextSecondary)
                // Implementación detallada aquí...
            }
        }
    }
}
