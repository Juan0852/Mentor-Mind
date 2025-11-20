# MentorMind – Sistema de Diseño (UI Theme)

Este documento describe la estructura, convenciones y decisiones iniciales del sistema de diseño utilizado en la aplicación **MentorMind**.  

El propósito es mantener consistencia visual, facilitar la escalabilidad y establecer una base clara durante el maquetado inicial.

---

## 📁 Estructura del Theme
```
ui/theme/
│
├── Color.kt        // Paleta y roles de Material 3
├── Theme.kt        // MaterialTheme principal
├── Type.kt         // Tipografías (Montserrat)
├── Shapes.kt       // Esquinas y radios
└── Spacing.kt      // Espaciado global + Spacers composables
```
---

## 🎨 1. Colores

Los colores se encuentran definidos en `Color.kt`.  
Incluyen tanto la **paleta base** como los **roles de Material Design 3**:

- `primary`, `onPrimary`
- `primaryContainer`, `onPrimaryContainer`
- `secondary`, `onSecondary`
- `surface`, `background`
- `error`, `onError`

> **Nota:** Los valores actuales forman parte del maquetado inicial y pueden ajustarse a medida que el diseño evolucione.

---

## 🖋 2. Tipografías (Type.kt)

Se utiliza la familia tipográfica **Montserrat** mediante Google Fonts.

Pesos actualmente incluidos:

- **Regular 400**
- **SemiBold 600**
- **Bold 700**

Definidos en:

```kotlin
val MontserratFontFamily = FontFamily(
    Font(googleFont = Montserrat, weight = FontWeight.Normal),
    Font(googleFont = Montserrat, weight = FontWeight.SemiBold),
    Font(googleFont = Montserrat, weight = FontWeight.Bold)
)
```

> **Nota:** Esta configuración es parte del maquetado.
Se pueden añadir pesos adicionales (Light, Medium, ExtraBold) si el diseño futuro lo requiere.

---

## 📐 3. Shapes (Shapes.kt)
Sistema estándar de Material Design 3:


- `extraSmall = 4.dp`
- `small      = 8.dp`
- `medium     = 12.dp`
- `large      = 16.dp`
- `extraLarge = 24.dp`


Estos valores afectan:

- Cards
- Diálogos
- Componentes de superficie
- Botones
- Menús



> **Nota:** Los valores pueden ajustarse según las necesidades futuras del proyecto.

---

## 📏 4. Espaciado (Spacing.kt)

Escala global de espaciados utilizada en toda la app:

```Kotlin
XXS = 4.dp
XS  = 8.dp
S   = 12.dp
M   = 16.dp
L   = 20.dp
XL  = 24.dp
XXL = 32.dp
```

Composables incluidos para maquetado más rápido:

```Kotlin
@Composable fun VerticalSpacerXXS() = Spacer(modifier = Modifier.height(Spacing.XXS))
@Composable fun VerticalSpacerXS() = Spacer(modifier = Modifier.height(Spacing.XS))
@Composable fun HorizontalSpacerXXS() = Spacer(modifier = Modifier.width(Spacing.XXS))
@Composable fun HorizontalSpacerXS() = Spacer(modifier = Modifier.width(Spacing.XS))
```

Estos valores facilitan el maquetado inicial.
Podrían ampliarse o ajustarse conforme crezca el número de componentes.

---

## 🎛 5. Theme principal (Theme.kt)
Ejemplo de uso:

```Kotlin
MaterialTheme(
    colorScheme = LightColors,
    typography = AppTypography,
    shapes = AppShapes
) {
    // Contenido de la aplicación
} 
```

El Theme integra:


- `Color.kt`
- `Type.kt`
- `Shapes.kt`
- `Spacing.kt`
- `Font.kt`

---

## 🔄 6. Evolución del Sistema de Diseño
Este theme forma parte del maquetado inicial.
A medida que la app avance se pueden añadir:


- [ ] Nuevos pesos de Montserrat
- [ ] Estados de color adicionales (hover, pressed, disabled)
- [ ] Dimensiones responsivas
- [ ] Componentes personalizados estilo MentorMind
- [ ] Soporte para modo oscuro
- [ ] Variantes completas de layout



Este archivo debe actualizarse si se realizan cambios estructurales en la UI.

---

## ✔ 7. Buenas prácticas


- [ ] Mantener la consistencia usando MaterialTheme
- [ ] Evitar definir colores o tamaños directamente en componentes
- [ ] Usar los s pacers definidos (ej: SpacerM())
- [ ] Documentar cambios significativos en este archivo
- [ ] Mantener los nombres simples y coherentes



Fin del documento.

---
