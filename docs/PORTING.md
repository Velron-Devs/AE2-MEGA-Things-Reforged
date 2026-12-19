# AE2 MEGA Things Reforged - NeoForge 26.2 (port Velron-Devs)

Parte de `AE2MEGAThings-NeoForge-26.1.2` (ver su `docs/PORTING.md` y el de `AE2MEGAThings-NeoForge-1.21.1`). Aqui solo el salto 26.1.2 -> 26.2.

## Build
- Java 25 (`jdk-25.0.5.0.3`), Gradle 9.1.0, ModDevGradle `2.0.150`. NeoForge `26.2.0.88`. `pack.mcmeta` min_format 88 / max_format 107.
- Dependencias: AE2 `26.2.1-alpha`, JEI `30.48.0.244`, AE2 Things, MEGACells y Modern Applied Mekanistics (forks Velron-Devs, JitPack `com.github.Velron-Devs:<Repo>:1.0.0-neoforge-26.2`) y Modern Mekanism `10.8.6-neoforge-26.1.2` solo como `compileOnly`.

## Cambios de codigo respecto a 26.1.2
- Ninguno de API: el codigo Java es el mismo que en 26.1.2 (mismos mixins; el fork de AE2 Things 26.2 conserva `lambda$help$1`).

## Limitacion: Modern Mekanism no existe para 26.2
- No hay Mekanism / Modern Mekanism para 26.2, asi que la integracion con Applied Mekanistics (discos de quimicos) compila pero no puede cargarse en runtime ni en datagen aqui (no hay `runtimeOnly` de Mekanism/appmek). La integracion queda protegida por `AppMek.INSTANCE.isLoaded()` (tambien en `AE2MTRecipeProvider`, para no tocar `AMIntegrationItems` sin appmek).
- Por eso `runClientData/runServerData` solo generan lo no quimico (18 item defs, 18 modelos de item, 15 modelos de celda, 33 recetas + 33 advancements). Los ficheros de los discos quimicos y el `en_us.json` completo se copiaron desde `AE2MEGAThings-NeoForge-26.1.2/src/generated` (donde Modern Mekanism si existe), adaptando el formato de 26.2: el JSON de receta de 26.2 no lleva `"category": "misc"` y los ficheros generados no terminan en salto de linea. El datagen borra esos ficheros copiados al regenerar (comprobado): despues de cada `runClientData runServerData` hay que volver a copiarlos desde 26.1.2; no regenerar hasta que exista Modern Mekanism 26.2.

## Verificacion
- `gradlew.bat build`, `gradlew.bat runClientData runServerData`, `gradlew.bat publishToMavenLocal`. No se ha abierto Minecraft.
- Coordenadas publicadas: `velrondevs.ae2_mega_things:AE2MEGAThingsReforged:1.0.0-neoforge-26.2`.

## Reproducir
```
set JAVA_HOME=C:\Program Files\Java\jdk-25.0.5.0.3
gradlew.bat build
gradlew.bat publishToMavenLocal
```
