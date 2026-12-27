# More Barrel Slots

Lightweight Fabric and NeoForge mod that upgrades vanilla Minecraft barrels from **27 slots (3 rows)** to **54 slots (6 rows)**. 

## Main Features

- **Double Capacity:** Every vanilla barrel holds 54 item stacks instead of 27. 
- **Full Redstone Support:** Hoppers, droppers, and redstone comparators automatically recognize and interact with all 54 slots.
- **Use in already existing Worlds:** Existing 27-slot barrels in your worlds will automatically expand to 54 slots while keeping all stored items intact.
- **Both Server and Client Side:** Works in Singleplayer (mod installed on client) and on servers (mod installed server-side). 

## Requirements

- **Minecraft:** `26.3`
- **Mod Loader:** [Fabric Loader](https://fabricmc.net/) `0.20.1` or newer
- **Dependencies:** [Fabric API](https://modrinth.com/mod/fabric-api)

## Compatibility

- **Adding to an existing world:** Safe, existing barrels keep their contents and gain 27 extra empty slots.
- **Removing from a world:** Before uninstalling the mod, move any items stored in **rows 4-6 (slots 28-54)** out of your barrels. Vanilla Minecraft only reads the first 27 slots of a barrel, so items left in the bottom three rows would be lost if opened/saved without the mod. 
- **Modpacks:** Uses Mixins to change how a barrel entity behaves. If other mod you use change that as well, it may cause problems

## AI 

## License

This project is licensed under the [MIT License](LICENSE) - feel free to use it in modpacks, modify it, or create your own forks.
