<div align="center">

<img src="app/src/main/res/drawable/mentor_mind_logo_recortado.png" alt="Logo de MentorMind" width="150">

# MentorMind · App Android

**Cliente Android nativo de una plataforma social para aprender programación: feed, cursos, mensajería, notificaciones y perfil con rangos.**

![Kotlin](https://img.shields.io/badge/Kotlin-2.3-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material_3-757575?style=for-the-badge&logo=materialdesign&logoColor=white)
![Retrofit](https://img.shields.io/badge/Retrofit-OkHttp-48B983?style=for-the-badge&logo=square&logoColor=white)
![Android](https://img.shields.io/badge/Android-7.0+-3DDC84?style=for-the-badge&logo=android&logoColor=white)

</div>

---

## Descripción

MentorMind es una red social educativa para estudiantes y profesores de programación. Este repositorio contiene la app Android nativa, escrita en Kotlin con Jetpack Compose, que consume un [backend propio en Spring Boot](https://github.com/Juan0852/Mentor-Mind-Backend) mediante una API REST autenticada con JWT.

Es el proyecto final del ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM).

| Indicador | Detalle |
|:--|:--|
| **Código** | 214 archivos Kotlin, unas 17.000 líneas |
| **Pantallas** | 10 flujos, cada uno con su `ViewModel` y su estado |
| **Interfaz** | 100 % Jetpack Compose y Material 3 |
| **SDK** | mínimo 24 (Android 7.0), objetivo 36 |

<!-- VÍDEO Y CAPTURAS: cuando estén grabados, colócalos aquí
<div align="center">
  <img src="docs/screenshots/feed.png" width="220" alt="Feed">
  <img src="docs/screenshots/perfil.png" width="220" alt="Perfil">
  <img src="docs/screenshots/cursos.png" width="220" alt="Cursos">
</div>
-->

## Puntos técnicos

- **MVVM con flujo de datos unidireccional.** Cada pantalla tiene un `ViewModel` que expone un `UiState` inmutable mediante `StateFlow`. En los flujos de inicio de sesión, registro y publicación, los eventos de un solo uso (navegación, avisos) salen por un `SharedFlow` tipado con interfaces selladas.
- **Separación en capas `data / domain / ui`.** La interfaz depende de contratos de repositorio definidos en `domain`; las implementaciones, las APIs y los DTOs viven en `data`, con mappers entre DTO, modelo de dominio y modelo de interfaz.
- **Capa de red.** Retrofit y OkHttp con un `BearerAuthInterceptor` que añade el token JWT leído de DataStore, y serialización con Kotlinx Serialization.
- **Errores tipados.** Los siete repositorios llaman a la API a través de `safeNetworkCall`, que convierte respuestas y excepciones en un `AppResult<T>` sellado con errores `AppError` (red, validación, no autorizado, servidor).
- **Inyección de dependencias manual.** Un contenedor de aplicación (`MentorMindAppContainer`) construye el cliente HTTP, las APIs y los repositorios, sin frameworks de DI.
- **Asincronía.** Corrutinas lanzadas en `viewModelScope` y funciones `suspend` en la capa de datos.
- **Sistema de diseño propio** sobre Material 3: colores, tipografía, formas y espaciado centralizados, documentados en [`README_UI_THEME.md`](app/src/main/java/com/mentormindapp/mentormind/ui/theme/README_UI_THEME.md).

## Arquitectura

```mermaid
flowchart TD
    UI["UI · Jetpack Compose"] -->|"acciones del usuario"| VM["ViewModel"]
    VM -->|"StateFlow de UiState"| UI
    VM --> CONTRACT["Repositorio · contrato en domain"]
    CONTRACT --> IMPL["Repositorio · implementación en data"]
    IMPL --> API["APIs de Retrofit"]
    IMPL --> STORE["DataStore · sesión"]
    API -->|"HTTP + Bearer JWT"| BACKEND["Backend Spring Boot"]
```

```
app/src/main/java/com/mentormindapp/mentormind/
├── data/
│   ├── remote/       APIs de Retrofit, DTOs, interceptores y llamadas seguras
│   ├── repository/   Implementaciones de los repositorios
│   ├── mapper/       Conversión entre DTO, dominio e interfaz
│   └── di/           Contenedor de dependencias
├── domain/
│   ├── model/        Modelos de la aplicación
│   └── repository/   Contratos de los repositorios
├── ui/
│   ├── screens/      Una carpeta por pantalla, con su ViewModel y su estado
│   ├── components/   Componentes reutilizables de Compose
│   └── theme/        Sistema de diseño
└── navigation/       Rutas y grafo de navegación
```

## Pantallas

| Pantalla | Qué hace |
|---|---|
| **Splash y onboarding** | Arranque de la app y presentación inicial. |
| **Registro e inicio de sesión** | Alta con elección de rol (estudiante o profesor), validación de campos y acceso con JWT. |
| **Feed** | Publicaciones de la comunidad con filtros, estrellas, comentarios y visor de imágenes. |
| **Publicar** | Creación de publicaciones y de cursos, con selector y recorte de imagen. |
| **Cursos** | Catálogo de cursos e inscripción. |
| **Carrito** | Carrito de cursos y mentorías. |
| **Mensajes** | Salas de mensajes de cada curso. |
| **Notificaciones** | Avisos de actividad: amistades, comentarios, estrellas y rangos. |
| **Perfil** | Datos del usuario, lenguajes, amigos y medallas con progreso al siguiente rango. |

## Tecnologías

- **Kotlin** y **Jetpack Compose** con **Material 3**
- **Navigation Compose**
- **Retrofit** y **OkHttp**
- **Kotlinx Serialization**
- **DataStore**
- **ViewModel**, **corrutinas** y **Flow**

## Puesta en marcha

1. Arranca el [backend](https://github.com/Juan0852/Mentor-Mind-Backend) en tu equipo (puerto 8080).
2. Abre este proyecto en Android Studio.
3. Ejecuta la app en un emulador.

La app apunta por defecto a `http://10.0.2.2:8080/`, que es la dirección del equipo anfitrión vista desde el emulador de Android.

## Autoría

Desarrollado por **Juan José Montero** ([@Juan0852](https://github.com/Juan0852)), con la colaboración de Juan Giraldo en los primeros componentes de interfaz.
