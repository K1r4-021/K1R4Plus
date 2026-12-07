# K1R4Plus

**Repository:** [K1r4-021/K1R4Plus](https://github.com/K1r4-021/K1R4Plus)

K1R4Plus is a configurable Spigot plugin with server utility, player navigation, PvP, entity transport, spawn protection, and administrative command announcement features.

Every feature and command is enabled by default.

## Requirements

| Requirement | Version |
|---|---|
| Java | 25 |
| Spigot API | 26.3 |
| Maven | 3.9 or newer |

## Installation

1. Build the plugin or download `K1R4Plus-1.0.jar`.
2. Place the JAR in the server's `plugins` directory.
3. Start or restart the server.
4. Edit `plugins/K1R4Plus/config.yml`.
5. Restart or reload the server after configuration changes.

## Build

```powershell
mvn clean package
```

The compiled plugin is written to:

```text
target/K1R4Plus-1.0.jar
```

# Features

## Player navigation

### `/die`

Immediately kills the player who runs the command.

### `/home`

Teleports the player to their respawn location. If no respawn location is set, it uses the player's world spawn.

### `/loc <player>`

Displays the target player's coordinates and dimension: Overworld, Nether, or End.

### `/return [player]`

Teleports the player to their stored last-death location.

- Running `/return` without arguments returns the command sender.
- An operator may use `/return <player>` to return an online player.
- The stored death location is consumed after use.

## Death and respawn system

When a player dies, K1R4Plus:

- Disables vanilla inventory drops and keeps the player's inventory empty.
- Clears dropped experience.
- Saves the player's total experience and death location.
- Announces the death coordinates and dimension.
- Restores saved experience on respawn.
- Removes one XP level while preserving the remaining XP bar.

## Bed and rest system

Leaving a bed at night when the player has a respawn point:

- Calculates consecutive rest penalties from `TIME_SINCE_REST`.
- Changes the world time to day.
- Reduces the player's level based on missed sleep days.
- Resets their current XP bar.

## Entity storage and transport

### `/store <entity_id> <entity_name>`

Creates a goat horn that can be used to teleport or locate a named entity.

- `entity_id` must be a valid, alive, spawnable entity type.
- `entity_name` must match the entity's custom name.
- Players cannot store a player entity.
- Existing K1R4Plus horns are removed from the player's inventory and ender chest before a replacement is created.
- The horn stores the entity UUID, owner name, and entity type.

### Goat-horn transport

Right-clicking the stored goat horn:

- Teleports the linked entity to the owner.
- Applies a five-minute cooldown per player.
- Prevents ownership transfer and removes a horn used by someone else.
- Allows only one K1R4Plus horn in a player's inventory.
- Reports the location of a leashed horse without moving it.
- Reports when the linked entity no longer exists.

## Horse ownership protection

Players cannot mount a horse owned by another player. Horses without an owner remain unrestricted.

## PvP arena

The `/pvp` command teleports a player to the configured arena spawn.

When PvP arena behavior is enabled:

- Players must both be inside the configured arena to damage each other.
- Projectile attacks follow the same arena boundary rule.
- Item damage and item consumption are blocked inside the arena.
- Arena deaths keep inventory and clear death drops.
- The arena killer is restored to full health, food, and saturation.

## Spawn protection

Non-operators cannot place or break blocks inside the configured spawn-protection area. Operators remain exempt.

## Player join and leave messages

- Displays a welcome title to new and returning players.
- Plays a short experience-orb sound sequence for joining players.
- Replaces the join message with a colored server notification.
- Replaces the leave message with a colored departure notification.

## Administrative command announcements

K1R4Plus broadcasts selected Minecraft operator commands to every player using an `[ADMIN]` prefix.

Supported command categories include:

- Gamemode and operator changes
- Teleportation, spawn, and world settings
- Item, experience, effect, and entity management
- Difficulty, gamerules, weather, and time
- Scoreboards, bossbars, world borders, and datapacks
- Kick, ban, whitelist, and server lifecycle commands
- Tell, title, particle, sound, and scheduled command operations
- Gamemode-change events

Plugin commands and unrecognized commands are excluded from announcements.

# Commands

| Command | Permission | Description |
|---|---|---|
| `/die` | `k1r4plus.command.die` | Kills the command sender |
| `/return [player]` | `k1r4plus.command.return` | Returns to the sender's or target's saved death location |
| `/home` | `k1r4plus.command.home` | Teleports to the respawn or world spawn point |
| `/loc <player>` | `k1r4plus.command.loc` | Displays a target player's location |
| `/store <entity_id> <entity_name>` | `k1r4plus.command.store` | Creates an entity goat horn |
| `/pvp` | `k1r4plus.command.pvp` | Teleports to the configured PvP arena |

The wildcard permission `k1r4plus.*` grants every plugin command and defaults to operators.

# Configuration

All feature and command toggles default to `true`.

## Feature toggles

```yaml
features:
  bed_leave: true
  server_join: true
  death: true
  server_leave: true
  entity_transport: true
  mount: true
  command_listener: true
  spawn_protection: true
  pvp_arena: true
```

Set any feature to `false` to prevent its listener from being registered. The plugin needs to reload or restart after changing this file.

| Toggle | Controls |
|---|---|
| `bed_leave` | Bed-rest penalties and world-time changes |
| `server_join` | Join messages, titles, and sounds |
| `death` | Death storage and respawn experience restoration |
| `server_leave` | Leave messages |
| `entity_transport` | Stored goat-horn transport |
| `mount` | Horse ownership restrictions |
| `command_listener` | Administrative vanilla-command announcements |
| `spawn_protection` | Protected-area block building and breaking |
| `pvp_arena` | PvP arena combat and death rules |

## Command toggles

```yaml
commands:
  die: true
  return: true
  home: true
  loc: true
  store: true
  pvp: true
```

Set an entry to `false` to disable that command at plugin startup.

## Spawn-protection settings

```yaml
spawn_proc:
  pvp_arena:
    world: world
    x: 0.5
    y: 64.0
    z: 0.5
    radius: 16.0
```

Coordinates use block/world coordinates. `radius` defines the horizontal protected radius and half-height around the configured Y coordinate.

## PvP arena settings

```yaml
pvp_arena:
  enabled: true
  world: world
  spawn:
    x: 0.5
    y: 64.0
    z: 0.5
  radius: 16.0
```

Set `enabled` to `false` to disable arena listener behavior. Set `radius` to `0` to disable an area bounded by the configured radius.
