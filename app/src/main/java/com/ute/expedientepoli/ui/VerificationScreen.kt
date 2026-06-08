package com.ute.expedientepoli.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ute.expedientepoli.theme.Accent
import com.ute.expedientepoli.theme.Background
import com.ute.expedientepoli.theme.Border
import com.ute.expedientepoli.theme.Success
import com.ute.expedientepoli.theme.TextSecondary
import com.ute.expedientepoli.BuildConfig
import com.ute.expedientepoli.theme.*

@Composable
fun VerificationScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "ExpedientePoli",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Accent,
                modifier = Modifier.padding(bottom = 24.dp),
            )

            EnvCard(
                items = listOf(
                    "API URL" to BuildConfig.API_BASE_URL,
                    "Estado" to "Configurado",
                ),
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Sección de Red (API Clients)
            SectionTitle("Interfaces de Red (API)")
            val apiList = listOf("AuthApi.kt", "TipoExpedienteApi.kt", "ExpedienteApi.kt", "UserApi.kt")
            apiList.forEach { file -> FileCheckItem("data/remote/api/$file") }

            Spacer(modifier = Modifier.height(16.dp))

            // Sección de DTOs
            SectionTitle("Data Transfer Objects (DTO)")
            val dtoList = listOf("AuthDto.kt", "TipoExpedienteDto.kt", "Tramite.kt", "UserDto.kt")
            dtoList.forEach { file -> FileCheckItem("data/remote/dto/$file") }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelSmall,
        color = TextSecondary,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(top = 16.dp, bottom = 8.dp).fillMaxWidth(),
    )
}

@Composable
private fun FileCheckItem(fileName: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = fileName, style = MaterialTheme.typography.bodySmall, color = Accent)
        Text(text = "✓", color = Success)
    }
}

@Composable
private fun EnvCard(items: List<Pair<String, String>>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Surface, RoundedCornerShape(16.dp))
            .border(1.dp, Border, RoundedCornerShape(16.dp))
            .padding(16.dp),
    ) {
        items.forEach { item ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = item.first, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Text(text = item.second, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}