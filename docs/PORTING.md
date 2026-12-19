# AE2 MEGA Things Reforged - NeoForge 26.1.2 (port Velron-Devs)

Parte de `AE2MEGAThings-NeoForge-1.21.1` (ver su `docs/PORTING.md` para la migracion Kotlin -> Java, ModDevGradle y las diferencias del fork de AE2 Things). Aqui solo el salto 1.21.1 -> 26.1.2.

## Build
- Java 25 (`jdk-25.0.5.0.3`), Gradle 9.1.0, ModDevGradle `2.0.150` (estructura de `AE2Things-NeoForge-26.1.2/build.gradle`: runs `clientData` / `serverData`, salida en `src/generated/client` y `src/generated/server`).
- NeoForge `26.1.2.130` (el fork de appmek y Modern Mekanism exigen >= .130). `pack.mcmeta` con `min_format/max_format` (84 / 101.1).
- Dependencias: AE2 `26.1.15-beta` (Maven NeoForged), JEI `29.54.0.123`, AE2 Things, MEGACells y Modern Applied Mekanistics (forks Velron-Devs, `com.github.Velron-Devs:<Repo>:1.0.0-neoforge-26.1.2`) por JitPack; Modern Mekanism `10.8.6-neoforge-26.1.2` por JitPack (`compileOnly` api / `runtimeOnly` all, igual que el fork de appmek).

## Cambios de API absorbidos (1.21.1 -> 26.1.2)
- `ResourceLocation` -> `Identifier`; `ResourceLocationArgument` -> `IdentifierArgument`; `BuiltInRegistries.ITEM.get(id)` -> `getValue(id)`.
- Items: se registran con `DeferredRegister.Items#registerItem(path, props -> ...)` y el `Item.Properties` (con id) entra por el constructor de cada item (`DISKHousing`, `AbstractDISKDrive`, `ItemDISKDrive`, `FluidDISKDrive`, `ChemicalDISKDrive`). `MEGADISKDriveFactory` recibe ahora las `Properties`.
- `Item#use` devuelve `InteractionResult` (ya no `InteractionResultHolder`); `InteractionResult.sidedSuccess` -> `SUCCESS`; `Inventory#getSelected/selected` -> `getSelectedItem()/getSelectedSlot()`; `Player#displayClientMessage` -> `sendOverlayMessage`.
- Tooltip: `appendHoverText(stack, ctx, TooltipDisplay, Consumer<Component>, flag)`; `DISKCellHandler/IDISKCellItem.addCellInformationToTooltip` del fork de AE2 Things ahora toman `Consumer<Component>`.
- Comandos: permiso `Commands.LEVEL_GAMEMASTERS.check(source.permissions())` en lugar de `hasPermission(2)`.
- Tinte del LED: ya no hay `RegisterColorHandlersEvent.Item` ni `FastColor` (`ARGB`); se usa un `ItemTintSource` propio (`velrondevs.ae2_mega_things.client.DiskCellStateTintSource`, id `ae2_mega_things:disk_cell_state`, registrado con `RegisterColorHandlersEvent.ItemTintSources`) referenciado desde las definiciones de item generadas. Igual que el fork de AE2 Things con sus discos, usa el estado de cliente guardado en el stack (`getClientStatus`, el almacenamiento del DISK solo existe en el servidor); `ae2:storage_cell_state` de AE2 no sirve en cliente para estos discos. `AE2MEGAThingsClient` registra la fuente de tinte e inicializa la integracion de appmek.
- `StorageCellModels.registerModel` pasa de `FMLClientSetupEvent` a `FMLCommonSetupEvent`: AE2 26.x registra el modelo standalone de cada celda a partir de ese registro (igual que hace AE2 Things).
- Datagen reescrito: `AE2BlockStateProvider`/`ItemModelProvider` (ya no existen) -> un `ModelProvider` (`AE2MTModelProvider`) que genera `assets/ae2_mega_things/items/*.json`, los modelos de item y los 25 modelos de celda (JSON identico al de 1.21.1, mismos UV); `GatherDataEvent.Client/Server`, `RecipeProvider.Runner` (sin `PackOutput`), `@EventBusSubscriber` sin `bus`.
- Mixin `MixinAE2ThingsCommand`: el lambda del texto `/ae2things recover <UUID>` del fork pasa de `lambda$help$3` a `lambda$help$1` (comprobado con `javap` sobre el jar publicado de AE2 Things 26.1.2). `MixinDISKCellHandler` (`DISKCellHandler.getCellInventory` dentro de `addCellInformationToTooltip`) y `MixinDISKCellInventory` (`IDISKCellItem.isBlackListed` dentro de `insert`) siguen apuntando a metodos reales (comprobado con `javap`).
- Applied Mekanistics: `me.ramidzkh.mekae2.*` -> `velrondevs.appmek.*` (`AMItems`, `ae2.MekanismKey`, `ae2.MekanismKeyType`); la API de quimicos de Modern Mekanism que usamos (`ChemicalAttributeValidator.DEFAULT.process(ChemicalStack)`) no cambia.

## Diferencias del fork de AE2 Things (adicionales a 1.21.1)
- `DiskCellStateTintSource` del fork solo vale para sus discos (usa `DISKCellHandler.INSTANCE`, que no reconoce los nuestros): se replica una fuente de tinte propia que usa `AE2MTDISKCellHandler` + `getClientStatus()` (el original usaba `BasicStorageCell.getColor`, que en el fork daria siempre LED vacio en cliente porque `getStatus()` lee el almacenamiento del servidor).

## Verificacion
- `gradlew.bat build`, `gradlew.bat runClientData runServerData` (110 ficheros generados: 30 item defs, 30 modelos de item, 25 modelos de celda, lang, 55 recetas + 55 advancements). No se ha abierto Minecraft.

## Reproducir
```
set JAVA_HOME=C:\Program Files\Java\jdk-25.0.5.0.3
gradlew.bat build
gradlew.bat runClientData runServerData
gradlew.bat publishToMavenLocal
```
