# Módulo data

## Rol dentro de la arquitectura
Implementa los contratos del dominio, orquesta el acceso a Room y transforma entidades de persistencia en modelos de dominio.

## Componentes principales
- `repository/*RepositoryImpl`: implementaciones de los repositorios del dominio.
- `mapper/*Mapper`: mapeo entre `Entity` (Room) y `Model` (dominio).
- `di/DataModule.kt`: bindings Hilt de repositorios y provisión de DAOs.
- `initializer/DataInitializer`: carga datos iniciales (settings, categorías y logros).

## Evidencias
- [data/src/main/java/com/moneyflow/data/repository](data/src/main/java/com/moneyflow/data/repository)
- [data/src/main/java/com/moneyflow/data/mapper](data/src/main/java/com/moneyflow/data/mapper)
- [data/src/main/java/com/moneyflow/data/di/DataModule.kt](data/src/main/java/com/moneyflow/data/di/DataModule.kt)
- [data/src/main/java/com/moneyflow/data/initializer/DataInitializer.kt](data/src/main/java/com/moneyflow/data/initializer/DataInitializer.kt)
