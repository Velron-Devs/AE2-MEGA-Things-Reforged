# AE2 MEGA Things Reforged - NeoForge 1.21.1 (port Velron-Devs)

Origen: `AE2MEGAThings Reforged` (upstream Lapis256, `io.github.lapis256.ae2_mega_things`, Kotlin + Kotlin for Forge, NeoForge 21.1.77).
Modid sin cambios: `ae2_mega_things`. Paquete Java nuevo: `velrondevs.ae2_mega_things`.

## Migracion de build
- Gradle: templates del usuario (ModDevGradle `net.neoforged.moddev`, groovy). Eliminados `buildSrc`, `*.gradle.kts`, `gradle/libs.versions.toml`, ModPublisher, plugin Kotlin y `localRuntime`. `release.yml` (usaba ModPublisher) eliminado; queda `build.yml`.
- `src/main/templates` movido al esquema estandar: `src/main/resources/META-INF/neoforge.mods.toml`, `pack.mcmeta`, `ae2_mega_things.mixins.json` (sin `refmap`, los mixins son `remap = false`). Propiedades expandidas desde `replaceProperties` (versiones `[${x_version},)`).
- `gradle.properties`: `mod_version=1.0.0`, `mod_group_id=velrondevs.ae2_mega_things`, `mod_authors=Lapis256, VelronDevs`, `mod_license=LGPL-3.0-only` (la del upstream; cambiable). `mod_description` en ingles redactada desde el README del upstream (pendiente de OK del usuario).
- Bloque `publishing` (maven-publish): `velrondevs.ae2_mega_things:AE2MEGAThingsReforged:1.0.0-neoforge-1.21.1`.
- El `LICENSE` (LGPL-3.0) se copia dentro del jar como `LICENSE_ae2_mega_things`; el `.cache` del datagen no va al jar.

## Kotlin -> Java
Todo reescrito a Java conservando el comportamiento (se elimina la dependencia de Kotlin for Forge): `object` -> singletons `INSTANCE`, extensiones (`StorageTierExt`, `CommandContextExt`) -> utilidades estaticas, `data class DISKDriveDefinition` -> `record`, `@Mod` de cliente con `dist = Dist.CLIENT` igual que antes.

## Dependencias (forks de Velron-Devs)
- **AE2 Things**: `com.github.Velron-Devs:AE2-Things-NeoForge:1.0.0-neoforge-1.21.1` por JitPack (repo `Velron-Devs/AE2-Things-NeoForge`, tag `1.0.0-neoforge-1.21.1`). Nunca el jar de CurseMaven original.
- **MEGACells**: el ORIGINAL por CurseMaven (`curse.maven:mega-cells-622112:7952621`, v4.11.0, paquete `gripe._90.megacells`), porque el fork de Velron-Devs para 1.21.1 no va a git. Los imports `velrondevs.megacells.*` pasan a `gripe._90.megacells.*` (`MEGACells.makeId`, `MEGAItems.TIER_*`, `CELL_COMPONENT_*` y las carcasas `MEGA_*_CELL_HOUSING` existen en el original). Sin `mavenLocal` en el build (el CI no lo tiene).
- **AE2**: Maven oficial NeoForged `org.appliedenergistics:appliedenergistics2:19.2.20` (antes 19.0.20-beta por CurseMaven).
- **Mekanism** (api, compileOnly) y runtime: Maven oficial modmaven.dev `mekanism:Mekanism:1.21.1-10.7.19.85`.
- **Applied Mekanistics** (integracion opcional, `appmek`): el fork de Velron-Devs solo existe desde 26.1.2, por lo que aqui se usa el original por CurseMaven (`curse.maven:applied-mekanistics-574300:7096962`, v1.6.3, paquete `me.ramidzkh.mekae2`). Se adaptara al fork al llegar a 26.1.2. Mekanism Generators (runtime de pruebas del upstream) se quito del build.

## Diferencias del fork de AE2 Things frente al original que hubo que absorber
El fork (`velrondevs.ae2things`, paquete antes `io.github.projectet.ae2things`) cambia la API usada por el addon:
1. Paquete: `io.github.projectet.ae2things.*` -> `velrondevs.ae2things.*` (codigo, mixins y strings `@At(target=...)`).
2. `DISKCellInventory.createInventory(ItemStack, ISaveProvider)` ya no recibe `StorageManager`; el constructor es `DISKCellInventory(IDISKCellItem, ItemStack, ISaveProvider)`. `AE2MTDISKCellInventory`/`AE2MTDISKCellHandler` adaptados (sin 3er parametro, ya no existe `AE2Things.currentStorageManager()`; ahora `AE2Things.STORAGE_INSTANCE` estatico).
3. Data components: `AE2Things.DATA_DISK_ID` -> `AE2Things.DISK_UUID.get()`, `DATA_DISK_ITEM_COUNT` -> `DISK_ITEM_COUNT.get()` (son `Supplier<DataComponentType<..>>`), `DATA_FUZZY_MODE` -> `AEComponents.STORAGE_CELL_FUZZY_MODE` de AE2.
4. `MixinDISKCellHandler`: en el fork `addCellInformationToTooltip` ya no llama a la estatica `DISKCellInventory.createInventory(...)` sino a `DISKCellHandler.getCellInventory(ItemStack, ISaveProvider)`; el `@At(INVOKE target=...)` apunta ahora a ese metodo (comprobado con `javap`).
5. `MixinDISKCellInventory`: el `INVOKE IDISKCellItem.isBlackListed(ItemStack, AEKey)Z` sigue existiendo en `insert` del fork (comprobado con `javap`).
6. `MixinAE2ThingsCommand`: el lambda `lambda$help$3` del fork sigue siendo el texto `/ae2things recover <UUID> ...` (comprobado con `javap`).
7. `AbstractDISKDrive.clone(...)` (copia con UUID nuevo) eliminado: ya no existe en `IDISKCellItem` del fork; el clon creativo (clic central) lo hace ahora el mixin `CursedInternalSlotMixin` del fork para cualquier `IDISKCellItem`, incluidos nuestros discos.
8. `/ae2things recover <uuid> [disk]`: usa `AE2Things.STORAGE_INSTANCE`, `DISK_UUID` y `DISK_ITEM_COUNT` y las mismas claves de idioma `command.ae2things.recover_*` del fork.

9. Tinte del LED del cliente: `BasicStorageCell.getColor` (estado del servidor) se sustituye por `AbstractDISKDrive.getColor`, que usa `AE2MTDISKCellInventory.getClientStatus()` (estado guardado en el stack), igual que el `DISKDrive.getColor` del fork; en el fork `getStatus()` lee el `StorageManager` local, que en cliente esta vacio.

## Cambios de API menores (Kotlin -> Java)
- `ResourceLocation`, `FastColor.ARGB32`, `InteractionResultHolder` siguen siendo los de 1.21.1 (sin cambios).
- `@EventBusSubscriber(bus = MOD)` del datagen sigue valido en NeoForge 21.1 (aviso de deprecacion ignorado).

## Verificacion
- `gradlew.bat build` con JDK 21 y `gradlew.bat runData` (regenera `src/generated/resources`).
- No se ha abierto Minecraft (el lead hace el `runClient` de humo).

## Reproducir
```
set JAVA_HOME=C:\Program Files\Java\jdk-21.0.11
gradlew.bat build
gradlew.bat runData
gradlew.bat publishToMavenLocal
```
