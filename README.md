# App Móvil CIM UC — Centro de Innovación en Madera UC
**Asignatura:** DSY1105 – Desarrollo de Aplicaciones Móviles  
**Estudiante:** Luis Marabolí Quitral  

## 1. Descripción del Proyecto
Aplicación móvil nativa en Android desarrollada en **Kotlin** y **Jetpack Compose** bajo arquitectura **MVVM**, orientada a la gestión y difusión de proyectos de investigación aplicada, servicios tecnológicos y foro técnico del Centro de Innovación en Madera de la Pontificia Universidad Católica de Chile (CIM UC).

## 2. Arquitectura y Stack Tecnológico
* **UI:** Jetpack Compose + Material Design 3 + Navigation Compose.
* **Arquitectura:** MVVM (`Model - View - ViewModel - Repository`).
* **Persistencia Local:** SQLite mediante **Room** (`AppDatabase` v11, `ProyectoEntity`, `UsuarioEntity`).
* **Consumo REST:** **Retrofit 2 + Gson + Coroutines**.
* **Microservicio Propio:** Java 17 + **Spring Boot** + Spring Data JPA desplegado en Render (`https://cimuc-api.onrender.com/api/proyectos`).
* **API Externa:** JSONPlaceholder (`https://jsonplaceholder.typicode.com/posts`) con operaciones CRUD completas.

## 3. Endpoints Integrados
### Microservicio Propio CIM UC (`cimuc-api`)
* `GET /api/proyectos` — Lista todos los proyectos I+D desde el servidor y los sincroniza en caché local Room.
* `POST /api/proyectos` — Registra un nuevo proyecto I+D incluyendo su `institucionFinanciadora`.
* `PUT /api/proyectos/{id}` — Actualiza los datos de un proyecto existente.
* `DELETE /api/proyectos/{id}` — Elimina un proyecto del servidor y de la base local.

### API Externa (Foro Técnico)
* `GET /posts`, `POST /posts`, `PUT /posts/{id}`, `DELETE /posts/{id}`.

## 4. Pruebas Unitarias y Cobertura
* Ejecutadas con **JUnit 4 + Kotlin Coroutines Test + Android Studio Coverage**:
  * **ViewModels (lógica de negocio):** **87% cobertura de líneas / 94% clases** (`AuthViewModel 100%`, `EstadoViewModel 100%`, `PostViewModel 100%`, `UsuarioViewModel 100%`, `ProyectoViewModel 80%`, `PerfilViewModel 80%`).
  * **Models:** **100% cobertura**.

## 5. Seguridad y Generación de APK Release
* Credenciales de firma (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`) externalizadas en `local.properties` y excluidas del control de versiones mediante `.gitignore`.
* APK firmado en variante `release`: `app/build/outputs/apk/release/app-release.apk`.

## 6. Repositorios y Gestión
* **App Móvil (Android):** https://github.com/luhussdev/DSY1105-009V-ProyectoPuc-Luis-Maraboli-Quitral-
* **Microservicio (Spring Boot):** https://github.com/luhussdev/cimuc-api
