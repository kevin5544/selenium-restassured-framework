# QA Automation Framework — Selenium + RestAssured

Framework de automatización de pruebas **UI y API** en Java, construido con buenas prácticas para proyectos empresariales.

## Stack
Java 17 · Selenium 4 · TestNG · Maven · RestAssured · Jackson · Allure · Page Object Model

## Arquitectura
```
src/test/java/kevin/example/
├── config/      ConfigReader: config externa, sobreescribible con -D
├── driver/      DriverFactory: Chrome / Edge, headless, ThreadLocal para paralelo
├── base/        BaseTest (ciclo de vida) y BasePage (esperas explícitas)
├── pages/       Page Objects con interfaz fluida
├── data/        DataProviders (data-driven testing)
├── listeners/   Captura de pantalla automática al fallar → Allure
├── tests/       Pruebas UI (login, compra E2E)
└── api/         Clients, models (records) y pruebas de API
```

## Cómo correrlo
```bash
./mvnw clean test                          # regresión completa (UI + API, en paralelo)
./mvnw clean test -DsuiteXml=smoke.xml     # solo pruebas críticas
./mvnw clean test -DsuiteXml=api.xml       # solo API
./mvnw clean test -Dbrowser=edge -Dheadless=true
./mvnw allure:serve                        # abre el reporte
```

## Buenas prácticas aplicadas
- POM: localizadores privados, sin asserts en las páginas, métodos que regresan la siguiente página
- Esperas explícitas centralizadas, sin `Thread.sleep`
- Ejecución en paralelo segura con `ThreadLocal`
- Grupos `smoke` / `regression` / `api` y suites XML
- Casos negativos (401, 400, 404, credenciales inválidas)
- `BigDecimal` para montos
- Configuración externa: sin credenciales reales en el código

## Aplicaciones bajo prueba
- UI: [saucedemo.com](https://www.saucedemo.com)
- API: [dummyjson.com](https://dummyjson.com)