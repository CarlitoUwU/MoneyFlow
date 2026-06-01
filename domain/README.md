# Módulo domain

## Rol dentro de la arquitectura
Contiene el núcleo de negocio: modelos puros, contratos de repositorio y casos de uso. No depende de la UI ni de Room.

## Paquetes principales
- `model`: entidades de negocio (`Transaction`, `Goal`, `Settings`, etc.).
- `repository`: contratos para acceso a datos.
- `usecase`: lógica de aplicación (casos de uso).

## Casos de uso detectados
- Dashboard: `GetDashboardSummaryUseCase`, `CalculateFinancialHealthUseCase`, `CalculateCurrentStreakUseCase`.
- Transacciones: `AddTransactionUseCase`, `UpdateTransactionUseCase`, `DeleteTransactionUseCase`, `GetTransactionsUseCase`.
- Metas: `CreateGoalUseCase`, `GetGoalsUseCase`, `UpdateGoalProgressUseCase`.
- Reportes: `GetReportsUseCase`.

## Observación de estructura
Los archivos de `usecase` están físicamente bajo `domain/src/main/java/com/moneyflow/domain/repository/usecase/*` pero usan el package `com.moneyflow.domain.usecase.*`.

## Evidencias
- [domain/src/main/java/com/moneyflow/domain/model](domain/src/main/java/com/moneyflow/domain/model)
- [domain/src/main/java/com/moneyflow/domain/repository](domain/src/main/java/com/moneyflow/domain/repository)
- [domain/src/main/java/com/moneyflow/domain/usecase/dashboard](domain/src/main/java/com/moneyflow/domain/usecase/dashboard)
