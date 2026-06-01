package com.moneyflow.feature.transactions.presentation.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.moneyflow.core.common.extensions.toDayMonthString
import com.moneyflow.domain.model.Category
import com.moneyflow.domain.model.CategoryType
import com.moneyflow.domain.model.Transaction
import com.moneyflow.domain.model.TransactionType
import com.moneyflow.feature.transactions.presentation.form.TransactionFormViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionFormBottomSheet(
    transactionToEdit: Transaction? = null,
    categories: List<Category>,
    onDismiss: () -> Unit,
    viewModel: TransactionFormViewModel = hiltViewModel()
) {
    var type by remember { mutableStateOf(transactionToEdit?.type ?: TransactionType.EXPENSE) }
    var amount by remember { mutableStateOf(transactionToEdit?.amount?.toString() ?: "") }
    var description by remember { mutableStateOf(transactionToEdit?.description ?: "") }
    var selectedCategoryId by remember { mutableStateOf(transactionToEdit?.categoryId) }
    var date by remember { mutableStateOf(transactionToEdit?.date ?: LocalDate.now()) }

    val visibleCategories = categories.filter {
        if (type == TransactionType.INCOME) it.type == CategoryType.INCOME
        else it.type == CategoryType.NEED || it.type == CategoryType.WANT
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = if (transactionToEdit == null) "Nuevo Movimiento" else "Editar Movimiento",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TransactionType.values().forEach { txType ->
                    val isSelected = type == txType
                    val label = if (txType == TransactionType.INCOME) "Ingreso" else "Gasto"
                    val color = if (txType == TransactionType.INCOME) Color(0xFF00C853) else Color(0xFFFF5252)
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { type = txType },
                        shape = MaterialTheme.shapes.large,
                        color = if (isSelected) color.copy(alpha = 0.15f)
                                else MaterialTheme.colorScheme.surfaceVariant,
                        border = if (isSelected) BorderStroke(2.dp, color) else null
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (txType == TransactionType.INCOME) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward,
                                contentDescription = null,
                                tint = if (isSelected) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                label,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }

            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it.filter { c -> c.isDigit() || c == '.' } },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Monto") },
                leadingIcon = { Text("S/", modifier = Modifier.padding(start = 12.dp), fontWeight = FontWeight.Bold) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = MaterialTheme.shapes.large
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Descripción") },
                leadingIcon = { Icon(Icons.Default.Notes, null) },
                singleLine = true,
                shape = MaterialTheme.shapes.large
            )

            if (visibleCategories.isNotEmpty()) {
                Text("Categoría", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(visibleCategories) { category ->
                        val isSelected = selectedCategoryId == category.id
                        val catColor = try {
                            Color(android.graphics.Color.parseColor(category.color))
                        } catch (e: Exception) { MaterialTheme.colorScheme.primary }
                        Surface(
                            modifier = Modifier.clickable { selectedCategoryId = category.id },
                            shape = MaterialTheme.shapes.large,
                            color = if (isSelected) catColor.copy(alpha = 0.2f)
                                    else MaterialTheme.colorScheme.surfaceVariant,
                            border = if (isSelected) BorderStroke(1.5.dp, catColor) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(catColor)
                                )
                                Text(
                                    category.name,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }

            val amountDouble = amount.toDoubleOrNull() ?: 0.0
            Button(
                onClick = {
                    if (amountDouble > 0 && description.isNotBlank()) {
                        val transaction = Transaction(
                            id = transactionToEdit?.id ?: 0L,
                            amount = amountDouble,
                            description = description,
                            type = type,
                            date = date,
                            categoryId = selectedCategoryId
                        )
                        if (transactionToEdit == null) viewModel.addTransaction(transaction)
                        else viewModel.updateTransaction(transaction)
                        onDismiss()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = amountDouble > 0 && description.isNotBlank(),
                shape = MaterialTheme.shapes.large
            ) {
                Icon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (transactionToEdit == null) "Guardar Movimiento" else "Actualizar",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}