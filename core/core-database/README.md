# core-database

## Rol dentro de la arquitectura
Encapsula la persistencia local con Room. Expone `MoneyFlowDatabase`, DAOs y entidades.

## Componentes clave
- `MoneyFlowDatabase`: define entidades y DAOs.
- `dao/*Dao`: acceso a datos por entidad.
- `entity/*Entity`: modelos persistentes.
- `converter/*`: convertidores de tipos (`LocalDate`, listas).
- `di/DatabaseModule`: provisión de la base de datos con Hilt.

## Observación
Los paquetes de DAOs y entidades son `com.moneyflow.data.local.*` aunque estén ubicados físicamente en este módulo.

## Evidencias
- [core/core-database/src/main/java/com/moneyflow/core/database/MoneyFlowDatabase.kt](core/core-database/src/main/java/com/moneyflow/core/database/MoneyFlowDatabase.kt)
- [core/core-database/src/main/java/com/moneyflow/core/database/di/DatabaseModule.kt](core/core-database/src/main/java/com/moneyflow/core/database/di/DatabaseModule.kt)
