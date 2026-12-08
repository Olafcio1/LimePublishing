package pl.olafcio.limepublish.enums

import pl.olafcio.limepublish.enums.group.IPlatform
import pl.olafcio.limepublish.enums.platform.Name

enum Platform implements IPlatform {
    // Mods
    FABRIC,
    FORGE,
    NEOFORGE,
    QUILT,
    LITELOADER,
    RIFT,
    ORNITHE,
    NILLOADER,
    @Deprecated(forRemoval = true, since = "v1.3.5") @Name("legacy-fabric") LEGACY_FABIC,
    LEGACY_FABRIC,
    @Name("bta-babric") BTA,
    BABRIC,
    @Name("modloader") RISUGAMIS_MODLOADER,
    JAVA_AGENT,

    // Plugins
    PAPER,
    PURPUR,
    SPIGOT,
    BUKKIT,
    SPONGE,
    FOLIA,
    BUNGEECORD,
    VELOCITY,
    WATERFALL,

    // Packs
    MINECRAFT,

    // Shaders
    OPTIFINE,
    IRIS,
    CANVAS,
    @Name("vanilla") VANILLA_SHADER
}
