# feature-transactions

## Rol
Gestión de movimientos (ingresos y gastos): listado, búsqueda, filtros y formulario en Bottom Sheet.

## Componentes
- `TransactionsScreen`: listado, filtros y FAB para agregar.
- `TransactionsViewModel`: combina búsqueda, filtro y categorías.
- `TransactionFormBottomSheet`: formulario para crear/editar movimientos.
- `TransactionFormViewModel`: delega en casos de uso Add/Update.

## Observaciones
- `TransactionFormScreen.kt` y `TransactionFormUiState.kt` están vacíos (posible placeholder).
- `TransactionsModule.kt` está vacío.

## Evidencias
- [feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/list/TransactionsScreen.kt](feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/list/TransactionsScreen.kt)
- [feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/list/TransactionFormBottomSheet.kt](feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/list/TransactionFormBottomSheet.kt)
- [feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/form/TransactionFormViewModel.kt](feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/form/TransactionFormViewModel.kt)
