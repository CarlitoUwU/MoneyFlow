# Módulo app

## Rol dentro de la arquitectura
Punto de entrada de la aplicación. Inicializa Hilt, configura el `NavHost` y compone la UI base mediante `Scaffold`.

## Componentes clave
- `MoneyFlowApp`: aplicación `@HiltAndroidApp`, ejecuta `DataInitializer` al iniciar.
- `MainActivity`: define el `Scaffold` y la navegación principal.
- `navigation/`: rutas y Bottom Navigation.

## Flujo principal
`MainActivity` -> `MoneyFlowNavHost` -> pantallas de feature (dashboard, transactions, reports, profile).

## Evidencias
- [app/src/main/java/com/app/MoneyFlowApp.kt](app/src/main/java/com/app/MoneyFlowApp.kt)
- [app/src/main/java/com/app/MainActivity.kt](app/src/main/java/com/app/MainActivity.kt)
- [app/src/main/java/com/app/navigation/MoneyFlowNavHost.kt](app/src/main/java/com/app/navigation/MoneyFlowNavHost.kt)
