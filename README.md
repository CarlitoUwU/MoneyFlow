# MoneyFlow

MoneyFlow es una aplicación Android desarrollada con Kotlin y Jetpack Compose para la gestión de finanzas personales. El proyecto está organizado por capas y módulos para mantener la lógica de negocio separada de la UI y la persistencia.

La app permite:
- Registrar ingresos y gastos.
- Gestionar categorías.
- Visualizar un resumen financiero mensual.
- Consultar reportes y estadísticas.
- Configurar presupuesto y metas de ahorro.
- Mantener logros y racha de hábitos financieros.

## Objetivo del proyecto
Construir una app financiera moderna con buenas prácticas de arquitectura (Clean Architecture + MVVM), usando Compose, Room y Hilt para lograr código mantenible y escalable.

## Funcionalidades principales
- Dashboard con balance del mes, ingresos, gastos, salud financiera y últimos movimientos.
- Gestión de transacciones con búsqueda, filtros y formulario en Bottom Sheet.
- Reportes mensuales con gráfico comparativo de ingresos vs gastos y detalle por mes.
- Perfil con configuración de presupuesto, metas de ahorro y logros.

## Tecnologías utilizadas
- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Room Database
- Hilt
- Coroutines y StateFlow
- MVVM + Clean Architecture

## Arquitectura (resumen real)
Capas y módulos existentes:
- app: entrada de la app, navegación y configuración global.
- domain: modelos, contratos y casos de uso.
- data: repositorios, mappers e inicialización de datos.
- core: infraestructura común (Room, tema, utilidades).
- feature-*: pantallas y ViewModels por funcionalidad.

## Estructura general (real)
MoneyFlow/
├── app/
├── domain/
├── data/
├── core/
│   ├── core-database/
│   ├── core-ui/
│   └── core-common/
└── feature/
	├── feature-dashboard/
	├── feature-transactions/
	├── feature-reports/
	├── feature-profile/
	└── feature-goals/

## Navegación principal
Rutas definidas en navegación inferior:
- dashboard
- transactions
- goals
- reports
- profile

## Modelo de datos (dominio)
Modelos principales en `domain/model`:
- Transaction, Category, Goal, Settings, Achievement, DashboardSummary, MonthlyReport, FinancialHealth

## Persistencia (Room)
Entidades y DAOs en `core-database`:
- Entities: TransactionEntity, CategoryEntity, GoalEntity, SettingsEntity, AchievementEntity
- DAOs: TransactionDao, CategoryDao, GoalDao, SettingsDao, AchievementDao
- Convertidores: DateConverter, StringListConverter

## Inicialización de datos
Al iniciar la app se cargan datos base:
- Settings iniciales
- Categorías por defecto
- Logros por defecto
Esto se ejecuta desde `DataInitializer` y se dispara en `MoneyFlowApp`.

## Casos de uso reales
- Dashboard: `GetDashboardSummaryUseCase`, `CalculateFinancialHealthUseCase`, `CalculateCurrentStreakUseCase`
- Transacciones: `GetTransactionsUseCase`, `AddTransactionUseCase`, `UpdateTransactionUseCase`, `DeleteTransactionUseCase`
- Metas: `CreateGoalUseCase`, `GetGoalsUseCase`, `UpdateGoalProgressUseCase`
- Reportes: `GetReportsUseCase`

## Aplicación de SOLID (resumen)
- SRP: cada caso de uso cumple una sola operación de negocio.
- OCP: repositorios extendibles sin cambiar contratos.
- LSP: las implementaciones respetan sus interfaces.
- ISP: repositorios separados por entidad.
- DIP: la UI depende de contratos del dominio, no de implementaciones.

## Requisitos
- Android Studio actualizado
- JDK 17
- Dispositivo o emulador compatible con Compose

## Compilación y ejecución
- Desde Android Studio: abrir el proyecto, sincronizar Gradle y ejecutar.
- Desde línea de comandos: ./gradlew assembleDebug

## Archivos recomendados para empezar
- [app/src/main/java/com/app/MainActivity.kt](app/src/main/java/com/app/MainActivity.kt)
- [app/src/main/java/com/app/MoneyFlowApp.kt](app/src/main/java/com/app/MoneyFlowApp.kt)
- [app/src/main/java/com/app/navigation/MoneyFlowNavHost.kt](app/src/main/java/com/app/navigation/MoneyFlowNavHost.kt)
- [domain/src/main/java/com/moneyflow/domain/repository](domain/src/main/java/com/moneyflow/domain/repository)
- [core/core-database/src/main/java/com/moneyflow/core/database/MoneyFlowDatabase.kt](core/core-database/src/main/java/com/moneyflow/core/database/MoneyFlowDatabase.kt)
- [data/src/main/java/com/moneyflow/data/initializer/DataInitializer.kt](data/src/main/java/com/moneyflow/data/initializer/DataInitializer.kt)
- [feature/feature-dashboard/src/main/java/com/moneyflow/feature/dashboard/presentation/DashboardScreen.kt](feature/feature-dashboard/src/main/java/com/moneyflow/feature/dashboard/presentation/DashboardScreen.kt)
- [feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/list/TransactionsScreen.kt](feature/feature-transactions/src/main/java/com/moneyflow/feature/transactions/presentation/list/TransactionsScreen.kt)

## Estado del proyecto
Proyecto académico con enfoque en arquitectura limpia y modular. Algunas piezas están en construcción (por ejemplo, el módulo goals y algunos archivos placeholder en UI).
