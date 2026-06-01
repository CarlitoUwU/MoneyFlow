# feature-dashboard

## Rol
Pantalla principal con resumen financiero del mes, balance, salud financiera y últimos movimientos.

## Componentes
- `DashboardScreen`: UI Compose con tarjetas de balance, ingresos/gastos, racha y transacciones recientes.
- `DashboardViewModel`: expone `DashboardUiState` a partir de `GetDashboardSummaryUseCase`.
- `DashboardUiState`: estado de UI (Loading/Success/Error).

## Evidencias
- [feature/feature-dashboard/src/main/java/com/moneyflow/feature/dashboard/presentation/DashboardScreen.kt](feature/feature-dashboard/src/main/java/com/moneyflow/feature/dashboard/presentation/DashboardScreen.kt)
- [feature/feature-dashboard/src/main/java/com/moneyflow/feature/dashboard/presentation/DashboardViewModel.kt](feature/feature-dashboard/src/main/java/com/moneyflow/feature/dashboard/presentation/DashboardViewModel.kt)
