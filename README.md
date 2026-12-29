# MobboB

Client-side Fabric mod giving players, villagers, animals, and mobs a shared dance animation.

**NOT AN OFFICIAL MINECRAFT MOD. NOT APPROVED BY OR ASSOCIATED WITH MOJANG OR MICROSOFT.**

## Requirements

- Minecraft Java Edition **26.1, 26.1.1, 26.1.2, 26.2, 26.3, 26.4, or 26.4.1**
- **Java 25**
- **Fabric Loader 0.20.1+** (no Fabric API or server installation required)

## Usage

Press **K** while in a world to open the settings overlay (`config/mobbob.properties`):
- Toggle animation **ON/OFF**
- Adjust **Intensity** (`0%–150%`)
- Enable or disable entity groups (**Players**, **Villagers**, **Animals**, **Other mobs**)

## Build

```bash
./gradlew -Pmc_ver=26.4.1 build
```

Built JARs are written to `fabric/build/libs/`. Replace `<mc_ver>` with any file name under `versionProperties/`.

## License

Licensed under the [MIT License](LICENSE). See [NOTICE.txt](fabric/src/main/resources/NOTICE.txt) for credits and disclosures.
