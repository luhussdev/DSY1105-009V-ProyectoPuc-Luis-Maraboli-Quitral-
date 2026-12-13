# App Móvil CIM UC — Centro de Innovación en Madera UC

* **Asignatura:** DSY1105 – Desarrollo de Aplicaciones Móviles
* **Estudiante:** Luis Marabolí Quitral (Modalidad Individual)

## 1. Descripción del Proyecto y Funcionalidades
Aplicación móvil nativa en Android desarrollada en Kotlin y Jetpack Compose bajo arquitectura MVVM, orientada a la gestión y difusión de proyectos de investigación aplicada, servicios tecnológicos y foro técnico del Centro de Innovación en Madera de la Pontificia Universidad Católica de Chile (CIM UC).

**Funcionalidades principales:**
* **Control de acceso y 4 roles de usuario:** Inicio de sesión, registro, recuperación de contraseña y privilegios diferenciados (Administrador, Investigador, Evaluador/Empresa y Visitante).
* **Gestión de perfil y recursos nativos:** Modificación de datos de usuario e integración segura de **Cámara** y **Galería** para fotografía de perfil.
* **Gestión de Proyectos I+D (CRUD completo):** Creación, listado, edición y eliminación de proyectos sincronizados con microservicio Spring Boot y caché local Room.
* **Foro Técnico:** Consumo de API REST externa con retroalimentación visual y animaciones funcionales en Compose.

## 2. Arquitectura y Stack Tecnológico
* **UI:** Jetpack Compose + Material Design 3 + Navigation Compose.
* **Arquitectura:** MVVM (Model - View - ViewModel - Repository).
* **Persistencia Local:** SQLite mediante Room (`AppDatabase` v11, `ProyectoEntity`, `UsuarioEntity`).
* **Consumo REST:** Retrofit 2 + Gson + Coroutines.
* **Microservicio Propio:** Java 17 + Spring Boot + Spring Data JPA desplegado en Render (`https://cimuc-api.onrender.com/api/proyectos`).
* **API Externa:** JSONPlaceholder (`https://jsonplaceholder.typicode.com/posts`) con operaciones CRUD completas.

## 3. Endpoints Integrados

### Microservicio Propio CIM UC (`cimuc-api`)
* `GET /api/proyectos` — Lista todos los proyectos I+D desde el servidor y los sincroniza en caché local Room.
* `POST /api/proyectos` — Registra un nuevo proyecto I+D incluyendo su `institucionFinanciadora`.
* `PUT /api/proyectos/{id}` — Actualiza los datos de un proyecto existente.
* `DELETE /api/proyectos/{id}` — Elimina un proyecto del servidor y de la base local.

### API Externa (Foro Técnico)
* `GET /posts`, `POST /posts`, `PUT /posts/{id}`, `DELETE /posts/{id}`.

## 4. Instrucciones de Ejecución
1. Clonar el repositorio: `git clone https://github.com/luhussdev/DSY1105-009V-ProyectoPuc-Luis-Maraboli-Quitral-.git`
2. Abrir el proyecto en **Android Studio** (JDK 17 / Android SDK 34+).
3. Agregar las propiedades de firma (`KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) en el archivo `local.properties` de la raíz.
4. Ejecutar la aplicación en un emulador o dispositivo físico (`Run 'app'`) o instalar directamente el ejecutable firmado ubicado en `app/release/app-release.apk`.

## 5. Pruebas Unitarias y Cobertura
Ejecutadas con JUnit 4 + Kotlin Coroutines Test + Android Studio Coverage:
* **ViewModels (lógica de negocio):** 87% cobertura de líneas / 94% clases (`AuthViewModel` 100%, `EstadoViewModel` 100%, `PostViewModel` 100%, `UsuarioViewModel` 100%, `ProyectoViewModel` 80%, `PerfilViewModel` 80%).
* **Models:** 100% cobertura.

## 6. Seguridad y Generación de APK Release
* **Archivo `.jks` y credenciales:** El almacén de claves (`keystore_cimuc.jks`) se gestiona localmente fuera del repositorio y sus credenciales se externalizan en `local.properties` (excluido mediante `.gitignore`), referenciadas desde `app/build.gradle.kts` (`signingConfigs`).
* **APK firmado en repositorio:** `app/release/app-release.apk` (generado desde `app/build/outputs/apk/release/app-release.apk`).

## 7. Repositorios
* **App Móvil (Android):** https://github.com/luhussdev/DSY1105-009V-ProyectoPuc-Luis-Maraboli-Quitral-
* **Microservicio (Spring Boot):** https://github.com/luhussdev/cimuc-api
