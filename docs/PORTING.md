# AE2 MEGA Things Reforged - NeoForge 26.3 (port Velron-Devs)

Parte de `AE2MEGAThings-NeoForge-26.2` (ver su `docs/PORTING.md` y los de 26.1.2 / 1.21.1). Aqui solo el salto 26.2 -> 26.3.

## Build
- Java 25, Gradle 9.1.0, ModDevGradle `2.0.150`. NeoForge `26.3.0.100`. `pack.mcmeta` min_format 97 / max_format 121. AE2 `26.3.3-alpha`, JEI `31.25.0.136`. `mod_version=1.0.0`.
- `build.gradle`: `exclude '.cache/**'` + `duplicatesStrategy = EXCLUDE` en `processResources`.
- Dependencias: AE2 Things 1.0.0 / MEGACells 1.0.0 / Applied Mekanistics 1.0.0 (forks Velron-Devs) por JitPack (`com.github.Velron-Devs`); Modern Mekanism `10.8.6-neoforge-26.1.2` solo `compileOnly` (no existe para 26.3).

## Cambios de API absorbidos (26.2 -> 26.3)
- `Inventory#placeItemBackInInventory(stack)` -> `placeItemBackInInventory(stack, Prediction.SERVER_ONLY)` (`net.minecraft.util.Prediction`), usado en `AbstractDISKDrive`.
- Las recetas pasan a ser un registro de datapack: `AE2MTRecipeProvider extends RecipeProvider` con constructor `(BootstrapContext<Recipe<?>>, BootstrapContext<Advancement>)`, sin `Runner`; `AE2MEGAThingsDataGenerator` registra `GatherDataRegistryEntriesEvent.recipe(AE2MTRecipeProvider::new)` y el `ModelProvider`/lang van por el evento de cliente. Efecto: recetas y advancements se generan tanto en `src/generated/client/data` como en `src/generated/server/data` (identicos; `duplicatesStrategy = EXCLUDE` evita el choque al empaquetar).
- Formato de datos: el advancement de receta pasa de `"recipe": "<id>"` a `"recipes": "<id>"` en el criterio `has_the_recipe`; el resto igual que 26.2.
- Appmek (`AppMek.INSTANCE.isLoaded()`) sigue protegiendo las recetas quimicas.

## Limitacion: Modern Mekanism no existe para 26.3
- Igual que 26.2: la integracion de discos de quimicos solo compila. Los ficheros generados de los discos quimicos (items, modelos, 10 modelos de celda, recetas/advancements) y el `en_us.json` completo se copiaron desde `AE2MEGAThings-NeoForge-26.2/src/generated` (a su vez de 26.1.2), cambiando `"recipe"` -> `"recipes"` en los advancements (y copiando recetas/advancements a las dos ramas client/server). El datagen borra esos ficheros al regenerar: volver a copiarlos despues de cada `runClientData runServerData`.

## Verificacion
- `gradlew.bat build runClientData runServerData publishToMavenLocal` contra MEGACells `1.0.0-neoforge-26.3` (rehecho por el agente A). No se ha abierto Minecraft.
- Coordenadas publicadas: `velrondevs.ae2_mega_things:AE2MEGAThingsReforged:1.0.0-neoforge-26.3`.

## Reproducir
```
set JAVA_HOME=C:\Program Files\Java\jdk-25.0.5.0.3
gradlew.bat build
gradlew.bat publishToMavenLocal
```
