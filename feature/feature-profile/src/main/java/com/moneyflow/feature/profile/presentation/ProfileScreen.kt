package com.moneyflow.feature.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.moneyflow.core.common.extensions.toCurrencyString
import com.moneyflow.domain.model.Achievement
import com.moneyflow.domain.model.Settings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showBudgetDialog by remember { mutableStateOf(false) }

    if (showBudgetDialog) {
        EditSettingsDialog(
            settings = uiState.settings,
            onDismiss = { showBudgetDialog = false },
            onConfirm = { settings ->
                viewModel.updateSettings(settings)
                showBudgetDialog = false
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Perfil", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { UserCard(uiState.settings) }
            item { BudgetCard(uiState.settings, onEdit = { showBudgetDialog = true }) }
            item { StreakCard(uiState.settings) }

            val unlockedCount = uiState.achievements.count { it.isUnlocked }
            if (uiState.achievements.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Logros", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Text("$unlockedCount / ${uiState.achievements.size} desbloqueados",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                        }
                        Text("${uiState.settings.totalPoints} pts",
                            style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary)
                    }
                }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(uiState.achievements) { achievement ->
                            AchievementChip(achievement)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun UserCard(settings: Settings) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text("👤", fontSize = 28.sp)
            }
            Column {
                Text(settings.userName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary)
                Text("${settings.totalPoints} puntos totales",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
private fun BudgetCard(settings: Settings, onEdit: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Configuración financiera",
                    style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, "Editar", modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Presupuesto mensual", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                    Text(
                        if (settings.monthlyBudget > 0) settings.monthlyBudget.toCurrencyString()
                        else "No configurado",
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Meta de ahorro", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                    Text(
                        if (settings.monthlySavingGoal > 0) settings.monthlySavingGoal.toCurrencyString()
                        else "No configurada",
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun StreakCard(settings: Settings) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("🔥", fontSize = 36.sp)
            Column {
                Text("Racha actual",
                    style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text("${settings.currentStreak} días consecutivos",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (settings.currentStreak > 0) Color(0xFFFF9800)
                            else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
private fun AchievementChip(achievement: Achievement) {
    Surface(
        modifier = Modifier.alpha(if (achievement.isUnlocked) 1f else 0.4f),
        shape = MaterialTheme.shapes.large,
        color = if (achievement.isUnlocked) MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surfaceVariant,
        border = if (achievement.isUnlocked)
            androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        else null
    ) {
        Column(
            modifier = Modifier.padding(12.dp).width(100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                when (achievement.id) {
                    "FIRST_TRANSACTION" -> "🥇"
                    "TEN_TRANSACTIONS" -> "⭐"
                    "FIFTY_TRANSACTIONS" -> "🏅"
                    "FIRST_GOAL" -> "🚩"
                    "FIRST_GOAL_COMPLETED" -> "🏆"
                    "STREAK_7" -> "🔥"
                    "STREAK_30" -> "💥"
                    "SAVER" -> "💰"
                    "BUDGET_KEEPER" -> "✅"
                    else -> "🎖️"
                },
                fontSize = 28.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(
                achievement.title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (achievement.isUnlocked) FontWeight.Bold else FontWeight.Normal,
                color = if (achievement.isUnlocked) MaterialTheme.colorScheme.onPrimaryContainer
                        else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                maxLines = 2,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            if (achievement.isUnlocked) {
                Text("+${achievement.points}pts",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun EditSettingsDialog(
    settings: Settings,
    onDismiss: () -> Unit,
    onConfirm: (Settings) -> Unit
) {
    var budget by remember { mutableStateOf(if (settings.monthlyBudget > 0) settings.monthlyBudget.toString() else "") }
    var savingGoal by remember { mutableStateOf(if (settings.monthlySavingGoal > 0) settings.monthlySavingGoal.toString() else "") }
    var userName by remember { mutableStateOf(settings.userName) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Configuración", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = userName, onValueChange = { userName = it },
                    label = { Text("Nombre") }, singleLine = true,
                    modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.large
                )
                OutlinedTextField(
                    value = budget,
                    onValueChange = { budget = it.filter { c -> c.isDigit() || c == '.' } },
                    label = { Text("Presupuesto mensual") },
                    leadingIcon = { Text("S/", modifier = Modifier.padding(start = 12.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true, modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large
                )
                OutlinedTextField(
                    value = savingGoal,
                    onValueChange = { savingGoal = it.filter { c -> c.isDigit() || c == '.' } },
                    label = { Text("Meta de ahorro mensual") },
                    leadingIcon = { Text("S/", modifier = Modifier.padding(start = 12.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true, modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                onConfirm(
                    settings.copy(
                        userName = userName.ifBlank { "Usuario" },
                        monthlyBudget = budget.toDoubleOrNull() ?: 0.0,
                        monthlySavingGoal = savingGoal.toDoubleOrNull() ?: 0.0
                    )
                )
            }) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}