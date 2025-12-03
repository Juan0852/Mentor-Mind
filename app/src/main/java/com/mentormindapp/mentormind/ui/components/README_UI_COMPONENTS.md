### 📘 UI Components – Functional Documentation

Este documento describe la funcionalidad y responsabilidad de cada uno de los componentes introducidos en el commit. El objetivo es mantener una arquitectura coherente, escalable y con un comportamiento claro para cada elemento UI.

## 🧩 Componentes Base y Su Funcionalidad

### ButtonShoppingCart

Botón diseñado específicamente para interacciones relacionadas con el carrito de compras.
Su propósito es ofrecer una acción rápida y reconocible, normalmente para:

Añadir items al carrito.

Acceder al carrito desde cualquier vista.

Mostrar visualmente el estado del carrito (cantidad, notificaciones, etc.).

### ButtonSocialMedia

Botón individual enfocado en interacción social (compartir, abrir perfiles, redirigir a plataformas).
Cada instancia representa una red social concreta, con iconografía y comportamiento asociado.

### ButtonsSocialMedia

Contenedor que agrupa varios ButtonSocialMedia para mostrarlos como un bloque coherente.
Su función principal es mantener consistencia visual y funcional cuando se quieren presentar varias opciones sociales a la vez.

### FilterNavigationTab

Componente estructural que sirve como contenedor principal de pestañas que aplican filtros en una vista.
Su responsabilidad:

Organizar los elementos de filtrado.

Gestionar estados de selección a nivel de navegación.

Mejorar la experiencia al navegar entre categorías o tipos de contenido.

### FilterTabItem

Elemento individual dentro de FilterNavigationTab.
Representa un filtro seleccionable por el usuario.
Cada tab:

Tiene un estado (seleccionado / no seleccionado).

Puede disparar un evento que modifica el contenido mostrado.

### GameCard

Tarjeta diseñada para representar un videojuego o un producto similar.
Generalmente contiene:

Imagen principal.

Título.

Información relevante (precio, categoría, rating…).

Acciones rápidas (añadir al carrito, ver detalles).

Es un componente visual clave para catálogos o listados.

### NavigationBarComponent

Barra de navegación inferior o superior que centraliza accesos directos esenciales de la app.
Su objetivo:

Proveer navegación estable.

Mantener consistencia entre pantallas.

Unificar iconos y acciones.

### TabType

Modelo o enumeración que define los diferentes tipos de tabs utilizados por otros componentes.
Su rol es puramente estructural:

Evita valores mágicos.

Define comportamientos según el tipo de tab.

Mejora la escalabilidad del sistema de navegación.

### TopBarScaffold

Estructura superior que sirve como contenedor para pantallas completas.
Generalmente incluye:

Título o encabezado.

Botones de acción.

Área de contenido.

Su función es proporcionar una estructura común a las vistas principales.

### UploadCertificationCard

Tarjeta interactiva para subir certificaciones, archivos o documentos.
Suele incluir:

Área para “arrastrar y soltar”.

Indicadores visuales de subida.

Estado de carga (pendiente, completado, error).

Es un componente clave para flujos administrativos o de verificación.

### UserRolePanel

Panel que muestra el rol actual del usuario y opciones relacionadas.
Útil en sistemas donde existen varios permisos o perfiles (admin, user, seller…).
Responsabilidades:

Visualizar el rol activo.

Mostrar acciones específicas según el rol.

Aportar claridad al flujo de permisos.

### TitleSmall

Componente tipográfico para títulos secundarios o elementos de jerarquía baja.
Asegura consistencia en tamaños, espaciados y estilo visual.

### 🏗️ Resumen Conceptual

Estos componentes siguen una arquitectura basada en:

Responsabilidad única: cada uno hace una cosa y la hace bien.

Reusabilidad: diseñados para ser usados en múltiples pantallas.

Consistencia: misma lógica visual y funcional en toda la aplicación.

Escalabilidad: componentes pequeños componen estructuras más grandes (Tabs → FilterNavigationTab, Social Buttons → ButtonsSocialMedia, etc.).