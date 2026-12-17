# Tema 8 · Toolbar, NavigationView y Fragments

Proyecto `MiApp`. Práctica de Aplicaciones Móviles (Ingeniería de Software, UTEQ). La app tiene una sola Activity, un menú lateral (NavigationView dentro de un DrawerLayout), una MaterialToolbar y varias pantallas (fragments) que cambian dentro de un NavHostFragment.

- Proyecto: `MiApp` · paquete `com.example.miapp` · Kotlin + XML (Android Views)
- minSdk 24 · compileSdk/targetSdk 37 · AGP 9.4.1 · Gradle 9.6.0

## Bibliotecas (diapositiva 4)

```kotlin
implementation("androidx.appcompat:appcompat:1.8.0")
implementation("com.google.android.material:material:1.14.0")
implementation("androidx.drawerlayout:drawerlayout:1.2.0")
implementation("androidx.navigation:navigation-fragment:2.10.2")
implementation("androidx.navigation:navigation-ui:2.10.2")
implementation("de.hdodenhof:circleimageview:3.1.0")
```

## Archivos y qué produce cada uno

| Archivo | Qué hace en pantalla |
|---|---|
| `res/values/themes.xml` | `Theme.MiApp` hereda de `Theme.Material3.DayNight.NoActionBar`, así no salen dos barras superiores |
| `res/layout/activity_main.xml` | `DrawerLayout` con dos hijos: el contenido (`MaterialToolbar` y `FragmentContainerView` con `NavHostFragment`) y el `NavigationView` |
| `res/layout/nav_header.xml` | Cabecera del menú: fondo `header_uteq`, nombre y foto circular (`CircleImageView`, imagen `me`) |
| `res/menu/drawer_menu.xml` | Las 7 opciones del menú lateral con sus iconos. Sus id coinciden con los destinos del graph |
| `res/navigation/nav_graph.xml` | Los 8 destinos, la acción `action_clientes_to_detalle` y `startDestination = homeFragment`. Cada `android:label` es el título de la Toolbar |
| `res/layout/fragment_*.xml` | Un layout centrado por fragment. `fragment_clientes.xml` lleva además el botón `btn_detalle` |
| `res/menu/toolbar_menu.xml` | Acción opcional "Información" en el menú de tres puntos de la Toolbar |
| `MainActivity.kt` | Conecta Toolbar y NavigationView con el `NavController` (`NavigationUI` + `AppBarConfiguration` con los 7 destinos principales), cierra primero el menú al pulsar Atrás (`OnBackPressedCallback`), infla el menú de la Toolbar y aplica los insets |
| `ClientesFragment.kt` | El botón "Ver Detalles" navega a Detalle con `findNavController().navigate(R.id.action_clientes_to_detalle)` |
| `HomeFragment.kt` … `DetalleFragment.kt` | `class XFragment : Fragment(R.layout.fragment_x)` |
| `PerfilHeader.kt` | Añadido: foto y nombre de la cabecera editables (ver abajo) |

## Flujo de navegación verificado

1. Al abrir la app sale **Inicio**.
2. ☰ abre el menú: cabecera, iconos y la opción actual resaltada.
3. Cada una de las 7 opciones cambia el fragment, el título de la Toolbar y la opción seleccionada.
4. Clientes → **Ver Detalles** abre *Detalle del cliente* con la flecha ← (Up); la Toolbar se mantiene.
5. Atrás o ← en Detalle vuelve a Clientes. Con el menú abierto, Atrás lo cierra primero.
6. Al rotar la pantalla se conserva el destino actual, sin duplicarlo.

## Añadido: foto y nombre editables en la cabecera

No está en el documento: se pidió para poner los datos de la estudiante.

- Tocar la **foto** abre el selector de fotos del sistema. La foto elegida se copia a la memoria interna de la app.
- Tocar el **nombre** abre un cuadro para escribirlo. Se guarda en `SharedPreferences`.
- Los dos se conservan al cerrar la app. Si no se ha cambiado nada, se usan `@drawable/me` y el nombre de `nav_header.xml`.

## Desvíos respecto al documento y motivo

| Desvío | Motivo |
|---|---|
| `classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21")` en el `build.gradle.kts` raíz | El Kotlin que trae AGP 9.4.1 es más viejo que el usado para compilar las bibliotecas AndroidX actuales y falla con un error de metadata |
| `header_uteq` y `me` se recortaron de la captura del documento | El pptx no trae esas imágenes como archivos. Al fondo se le quitaron la foto y el nombre que salían encima en la captura |
| Iconos del menú dibujados como vectores propios | El documento no trae los iconos. Se hicieron parecidos a los de la captura (casa, personas, caja, periódico, libro, video, lista de videos) |
| Los layouts de Inicio, Productos, Noticias, Revistas, Videos y TikTok muestran el nombre en mayúsculas | El documento pide layouts centrados pero no dice qué texto llevan; se siguió el patrón de `CLIENTES` |
| `nav_header.xml`: FrameLayout con 200dp de alto, no `match_parent` | Lo recomienda la diapositiva 11 para fijar la altura de la cabecera |
| `android:id="@+id/nombre_perfil"` en el TextView del nombre y la clase `PerfilHeader.kt` | Necesarios para poder cambiar el nombre y la foto desde la app |
| El ejemplo de `popBackStack(R.id.homeFragment, false)` (diapositiva 23) no se usa | La propia diapositiva dice que NavigationUI ya gestiona volver a Inicio desde el menú; el regreso programático es solo un ejemplo sin pantalla asociada |
| `android:windowLightStatusBar` en `Theme.MiApp` | En Android 15 o superior la app va de borde a borde y la barra de estado es transparente: sin esto, la hora y los iconos salían blancos sobre fondo claro |
| La cabecera del menú recibe el alto de la barra de estado como relleno superior (en el listener de insets de `MainActivity`) | La diapositiva 26 pide probar los insets del NavigationView: sin esto, la barra de estado tapaba el logo. Así queda como en la captura |
| La acción opcional "Información" sí se incluye | La lista de archivos de la diapositiva 25 nombra `toolbar_menu.xml` (opcional). Agrega los tres puntos a la Toolbar, que la captura no tiene |

## Compilar

```bash
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew assembleDebug
```
