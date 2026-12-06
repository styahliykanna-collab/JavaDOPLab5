# Лабораторна робота №5 — Java 25 / Kotlin Interoperability

**Студентка:** Стяглюк Анна, ІС-41. **Номер у списку:** 17; **V = 17 mod 3 = 2**.

**Варіант 2:** оптимізатор динамічного каталогу та цінових стратегій.

Java-модуль містить `ProductBatchQuery`, `PricingSummary` (records із валідацією), `JavaProductRepository` із затримкою 150–250 мс і nullable результатом (`@Nullable`, пакет `@NullMarked`). Kotlin-сервіс `ProductCatalogOptimizer` паралельно запитує ціни через `async`/`awaitAll` на диспетчері `Executors.newVirtualThreadPerTaskExecutor().asCoroutineDispatcher()`, обробляє відсутню ціну оператором `?:`, обчислює суму і повертає `PricingSummary`. Фасад `@JvmStatic @JvmOverloads @Throws` надає `CompletableFuture` з Java. Extension `storeHeader()` викликається з Java як `RepositoryExtensionsKt.storeHeader(repo)`.

## Запуск (JDK 25 + Gradle 9.9.2)
**Спочатку:** `SETUP_WINDOWS.cmd` у корені проєкту, щоб створити Gradle Wrapper і виконати тести.
- `gradlew.bat clean test` — тести Java ↔ Kotlin.
- `gradlew.bat run` — Java-клієнт `ua.kpi.comsys.java.HybridApp`.
- `javap -verbose build/classes/kotlin/main/ua/kpi/comsys/polyglot/kotlin/ProductCatalogOptimizer.class | findstr "major version"` — перевірка Kotlin-байткоду: **major version: 69**.

На Linux/macOS використовуйте `./gradlew` і `grep` замість `findstr`.

Не додавайте до GitHub `.gradle/`, `build/`, локальні шляхи `org.gradle.java.home`.
