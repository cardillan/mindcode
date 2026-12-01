# Function reference for target `8.2`

This document contains function reference for all built-in Mindcode functions. Functions are grouped by the
instruction they encapsulate so that functions with similar logic are listed together. The Mindcode source
listed in the **Function call** column is compiled to the instruction in the **Generated instruction**
column.

In some cases, a single instruction can be generated in more than one way (e.g., the `radar` instruction,
which can be written as a `turret.radar` function, or as a `radar` function which takes `turret` as a parameter).
Both ways are identical. Additionally, some functions have output parameters, which are marked by the `out` modifier.
Output parameters are optional, and you may omit them if you don't need the value they return. Mindcode allows
you to omit all optional arguments, but in this case the entire instruction will be considered useless
and may be removed by the optimizer.

Instruction names in this documentation are present as they appear in the Mindustry user interface. Examples of
generated code use mlog opcodes.

# Index

* Input & Output
  * [Instruction `draw` (Draw)](#instruction-draw-draw)
  * [Instruction `format` (Format)](#instruction-format-format)
  * [Instruction `print` (Print)](#instruction-print-print)
  * [Instruction `printchar` (Print Char)](#instruction-printchar-print-char)
  * [Instruction `read` (Read)](#instruction-read-read)
  * [Instruction `write` (Write)](#instruction-write-write)
* Block Control
  * [Instruction `control` (Control)](#instruction-control-control)
  * [Instruction `drawflush` (Draw Flush)](#instruction-drawflush-draw-flush)
  * [Instruction `getlink` (Get Link)](#instruction-getlink-get-link)
  * [Instruction `printflush` (Print Flush)](#instruction-printflush-print-flush)
  * [Instruction `radar` (Radar)](#instruction-radar-radar)
  * [Instruction `sensor` (Sensor)](#instruction-sensor-sensor)
* Operations
  * [Instruction `lookup` (Lookup)](#instruction-lookup-lookup)
  * [Instruction `op` (Operation)](#instruction-op-operation)
  * [Instruction `packcolor` (Pack Color)](#instruction-packcolor-pack-color)
  * [Instruction `unpackcolor` (Unpack Color)](#instruction-unpackcolor-unpack-color)
* Flow Control
  * [Instruction `end` (End)](#instruction-end-end)
  * [Instruction `setrate` (Set Rate)](#instruction-setrate-set-rate)
  * [Instruction `stop` (Stop)](#instruction-stop-stop)
  * [Instruction `wait` (Wait)](#instruction-wait-wait)
* Unit Control
  * [Instruction `ubind` (Unit Bind)](#instruction-ubind-unit-bind)
  * [Instruction `ucontrol` (Unit Control)](#instruction-ucontrol-unit-control)
  * [Instruction `ulocate` (Unit Locate)](#instruction-ulocate-unit-locate)
  * [Instruction `uradar` (Unit Radar)](#instruction-uradar-unit-radar)
* World
  * [Instruction `bullet` (Spawn Bullet)](#instruction-bullet-spawn-bullet)
  * [Instruction `cutscene` (Cutscene)](#instruction-cutscene-cutscene)
  * [Instruction `effect` (Effect)](#instruction-effect-effect)
  * [Instruction `explosion` (Explosion)](#instruction-explosion-explosion)
  * [Instruction `fetch` (Fetch)](#instruction-fetch-fetch)
  * [Instruction `getblock` (Get Block)](#instruction-getblock-get-block)
  * [Instruction `getflag` (Get Flag)](#instruction-getflag-get-flag)
  * [Instruction `localeprint` (Locale Print)](#instruction-localeprint-locale-print)
  * [Instruction `makemarker` (Make Marker)](#instruction-makemarker-make-marker)
  * [Instruction `message` (Flush Message)](#instruction-message-flush-message)
  * [Instruction `playmusic` (Play Music)](#instruction-playmusic-play-music)
  * [Instruction `playsound` (Play Sound)](#instruction-playsound-play-sound)
  * [Instruction `query` (Query)](#instruction-query-query)
  * [Instruction `setblock` (Set Block)](#instruction-setblock-set-block)
  * [Instruction `setflag` (Set Flag)](#instruction-setflag-set-flag)
  * [Instruction `setmarker` (Set Marker)](#instruction-setmarker-set-marker)
  * [Instruction `setprop` (Set Prop)](#instruction-setprop-set-prop)
  * [Instruction `setrule` (Set Rule)](#instruction-setrule-set-rule)
  * [Instruction `spawn` (Spawn Unit)](#instruction-spawn-spawn-unit)
  * [Instruction `spawnwave` (Spawn Wave)](#instruction-spawnwave-spawn-wave)
  * [Instruction `status` (Apply Status)](#instruction-status-apply-status)
  * [Instruction `sync` (Sync)](#instruction-sync-sync)
  * [Instruction `weathersense` (Weather Sense)](#instruction-weathersense-weather-sense)
  * [Instruction `weatherset` (Weather Set)](#instruction-weatherset-weather-set)

# Input & Output

## Instruction `draw` (Draw)

Add an operation to the drawing buffer.
Does not display anything until **Draw Flush** is used.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#draw-draw)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`clear(r, g, b)`|`draw clear r g b 0 0 0`|
|`color(r, g, b, a)`|`draw color r g b a 0 0`|
|`col(color)`|`draw col color 0 0 0 0 0`|
|`stroke(width)`|`draw stroke width 0 0 0 0 0`|
|`line(x, y, x2, y2)`|`draw line x y x2 y2 0 0`|
|`rect(x, y, width, height)`|`draw rect x y width height 0 0`|
|`lineRect(x, y, width, height)`|`draw lineRect x y width height 0 0`|
|`poly(x, y, sides, radius, rotation)`|`draw poly x y sides radius rotation 0`|
|`linePoly(x, y, sides, radius, rotation)`|`draw linePoly x y sides radius rotation 0`|
|`triangle(x, y, x2, y2, x3, y3)`|`draw triangle x y x2 y2 x3 y3`|
|`image(x, y, image, size, rotation)`|`draw image x y image size rotation 0`|
|`drawPrint(x, y, align)`<br/>`align` - accepts `bottom`, `bottomLeft`, `bottomRight`, `center`, `left`, `right`, `top`, `topLeft`, `topRight`.|`draw print x y align 0 0 0`|
|`translate(x, y)`|`draw translate x y 0 0 0 0`|
|`scale(x, y)`|`draw scale x y 0 0 0 0`|
|`rotate(degrees)`|`draw rotate 0 0 degrees 0 0 0`|
|`reset()`|`draw reset 0 0 0 0 0 0`|

## Instruction `format` (Format)

Replace next placeholder in text buffer with a value.
Does not do anything if placeholder pattern is invalid.
Placeholder pattern: "{**number 0-9**}"
Example:
```
\[accent\]print "test {0}"
format "example"
```

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#format-format)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`format(value)`|`format value`|

## Instruction `print` (Print)

Add text to the print buffer.
Does not display anything until **Print Flush** is used.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#print-print)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`print(what)`|`print what`|

## Instruction `printchar` (Print Char)

Add a UTF-16 character or content icon to the print buffer.
Does not display anything until **Print Flush** is used.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#printchar-print-char)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`printchar(value)`|`printchar value`|

## Instruction `read` (Read)

Read a number from a linked memory cell.
Can also read from variables in other processors.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#read-read)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = processor1.read(name)`|`read result processor1 name`|

## Instruction `write` (Write)

Write a number to a linked memory cell.
Can also write to variables in other processors.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#write-write)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`processor1.write(value, name)`|`write value processor1 name`|

# Block Control

## Instruction `control` (Control)

Control a building.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#control-control)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`block.enabled(value)`|`control enabled block value 0 0 0`|
|`block.enabled = value`|`control enabled block value 0 0 0`|
|`block.shoot(x, y, shoot)`|`control shoot block x y shoot 0`|
|`block.shootp(unit, shoot)`|`control shootp block unit shoot 0 0`|
|`block.configure(value)`<br/>Deprecated. Use `config` instead.|`control config block value 0 0 0`|
|`block.config(value)`|`control config block value 0 0 0`|
|`block.configure = value`<br/>Deprecated. Use `config` instead.|`control config block value 0 0 0`|
|`block.config = value`|`control config block value 0 0 0`|
|`block.color(packedColor)`|`control color block packedColor 0 0 0`|
|`block.color = packedColor`|`control color block packedColor 0 0 0`|

## Instruction `drawflush` (Draw Flush)

Flush queued **Draw** operations to a display.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#drawflush-draw-flush)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`display1.drawflush()`|`drawflush display1`|
|`drawflush(display1)`|`drawflush display1`|

## Instruction `getlink` (Get Link)

Get a processor link by index. Starts at 0.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#getlink-get-link)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`block = getlink(linkNum)`|`getlink block linkNum`|

## Instruction `printflush` (Print Flush)

Flush queued **Print** operations to a message block.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#printflush-print-flush)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`message1.printflush()`|`printflush message1`|
|`printflush(message1)`|`printflush message1`|

## Instruction `radar` (Radar)

Locate units around a building with range.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#radar-radar)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = turret.radar(attr1, attr2, attr3, sort, order)`<br/>`attr1` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`attr2` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`attr3` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`sort` - one of `:armor`, `:distance`, `:health`, `:maxHealth`, `:shield`.|`radar attr1 attr2 attr3 sort turret order result`|
|`result = radar(attr1, attr2, attr3, sort, turret, order)`<br/>`attr1` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`attr2` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`attr3` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`sort` - one of `:armor`, `:distance`, `:health`, `:maxHealth`, `:shield`.|`radar attr1 attr2 attr3 sort turret order result`|

## Instruction `sensor` (Sensor)

Get data from a building or unit.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#sensor-sensor)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = object.sensor(property)`<br/>`property` - accepts `@ammo`, `@ammoCapacity`, `@armor`, `@boosting`, `@breaking`, `@bufferSize`, `@buildX`, `@buildY`, `@building`, `@bulletLifetime`, `@bulletTime`, `@cameraHeight`, `@cameraWidth`, `@cameraX`, `@cameraY`, `@color`, `@config`, `@controlled`, `@controller`, `@currentAmmoType`, `@dead`, `@displayHeight`, `@displayWidth`, `@efficiency`, `@enabled`, `@firstItem`, `@flag`, `@flying`, `@health`, `@heat`, `@id`, `@itemCapacity`, `@liquidCapacity`, `@maxHealth`, `@maxUnits`, `@memoryCapacity`, `@mineX`, `@mineY`, `@mining`, `@name`, `@operations`, `@payloadCapacity`, `@payloadCount`, `@payloadType`, `@pingText`, `@pingX`, `@pingY`, `@powerCapacity`, `@powerNetCapacity`, `@powerNetIn`, `@powerNetOut`, `@powerNetStored`, `@progress`, `@range`, `@rotation`, `@selectedBlock`, `@selectedRotation`, `@shield`, `@shootX`, `@shootY`, `@shooting`, `@size`, `@solid`, `@speed`, `@team`, `@timescale`, `@totalItems`, `@totalLiquids`, `@totalPayload`, `@totalPower`, `@type`, `@velocityX`, `@velocityY`, `@x`, `@y`.|`sensor result object property`|
|`result = sensor(object, property)`<br/>`property` - accepts `@ammo`, `@ammoCapacity`, `@armor`, `@boosting`, `@breaking`, `@bufferSize`, `@buildX`, `@buildY`, `@building`, `@bulletLifetime`, `@bulletTime`, `@cameraHeight`, `@cameraWidth`, `@cameraX`, `@cameraY`, `@color`, `@config`, `@controlled`, `@controller`, `@currentAmmoType`, `@dead`, `@displayHeight`, `@displayWidth`, `@efficiency`, `@enabled`, `@firstItem`, `@flag`, `@flying`, `@health`, `@heat`, `@id`, `@itemCapacity`, `@liquidCapacity`, `@maxHealth`, `@maxUnits`, `@memoryCapacity`, `@mineX`, `@mineY`, `@mining`, `@name`, `@operations`, `@payloadCapacity`, `@payloadCount`, `@payloadType`, `@pingText`, `@pingX`, `@pingY`, `@powerCapacity`, `@powerNetCapacity`, `@powerNetIn`, `@powerNetOut`, `@powerNetStored`, `@progress`, `@range`, `@rotation`, `@selectedBlock`, `@selectedRotation`, `@shield`, `@shootX`, `@shootY`, `@shooting`, `@size`, `@solid`, `@speed`, `@team`, `@timescale`, `@totalItems`, `@totalLiquids`, `@totalPayload`, `@totalPower`, `@type`, `@velocityX`, `@velocityY`, `@x`, `@y`.|`sensor result object property`|

# Operations

## Instruction `lookup` (Lookup)

Look up an item/liquid/unit/block type by ID.
Total counts of each type can be accessed with:
**`@unitCount`** / **`@itemCount`** / **`@liquidCount`** / **`@blockCount`**
For the inverse operation, sense **`@id`** of the object.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#lookup-lookup)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = lookup(type, index)`<br/>`type` - one of `:block`, `:item`, `:liquid`, `:team`, `:unit`.|`lookup type result index`|

## Instruction `op` (Operation)

Perform an operation on 1-2 variables.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#op-operation)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = max(a, b)`|`op max result a b`|
|`result = min(a, b)`|`op min result a b`|
|`result = angle(a, b)`|`op angle result a b`|
|`result = angleDiff(a, b)`|`op angleDiff result a b`|
|`result = len(a, b)`|`op len result a b`|
|`result = noise(a, b)`|`op noise result a b`|
|`result = abs(a)`|`op abs result a 0`|
|`result = sign(a)`|`op sign result a 0`|
|`result = log(a)`|`op log result a 0`|
|`result = logn(a, b)`|`op logn result a b`|
|`result = log10(a)`|`op log10 result a 0`|
|`result = floor(a)`|`op floor result a 0`|
|`result = ceil(a)`|`op ceil result a 0`|
|`result = round(a)`|`op round result a 0`|
|`result = sqrt(a)`|`op sqrt result a 0`|
|`result = rand(a)`|`op rand result a 0`|
|`result = sin(a)`|`op sin result a 0`|
|`result = cos(a)`|`op cos result a 0`|
|`result = tan(a)`|`op tan result a 0`|
|`result = asin(a)`|`op asin result a 0`|
|`result = acos(a)`|`op acos result a 0`|
|`result = atan(a)`|`op atan result a 0`|

## Instruction `packcolor` (Pack Color)

Pack \[0, 1\] RGBA components into a single number for drawing or rule-setting.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#packcolor-pack-color)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = packcolor(r, g, b, a)`|`packcolor result r g b a`|

## Instruction `unpackcolor` (Unpack Color)

Unpack RGBA components from a color that was packed using Pack Color.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#unpackcolor-unpack-color)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`unpackcolor(out r, out g, out b, out a, color)`|`unpackcolor r g b a color`|

# Flow Control

## Instruction `end` (End)

Jump to the top of the instruction stack.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#end-end)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`end()`|`end`|

## Instruction `setrate` (Set Rate)

Set processor execution speed in instructions/tick.
Cannot surpass maximum execution speed.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#setrate-set-rate)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`setrate(ipt)`|`setrate ipt`|

## Instruction `stop` (Stop)

Halt execution of this processor.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#stop-stop)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`stopProcessor()`|`stop`|

## Instruction `wait` (Wait)

Wait a certain number of seconds.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#wait-wait)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`wait(sec)`|`wait sec`|

# Unit Control

## Instruction `ubind` (Unit Bind)

Bind to the next unit of a type, and store it in **`@unit`**.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#ubind-unit-bind)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`unit = ubind(type)`<br/>`type` - accepts `@aegires`, `@alpha`, `@anthicus`, `@anthicus-missile`, `@antumbra`, `@arkyid`, `@assembly-drone`, `@atrax`, `@avert`, `@beta`, `@block`, `@bryde`, `@cleroi`, `@collaris`, `@conquer`, `@corvus`, `@crawler`, `@cyerce`, `@dagger`, `@disrupt`, `@disrupt-missile`, `@dummy`, `@eclipse`, `@elude`, `@emanate`, `@evoke`, `@flare`, `@fortress`, `@gamma`, `@horizon`, `@incite`, `@latum`, `@locus`, `@mace`, `@manifold`, `@mega`, `@merui`, `@minke`, `@mono`, `@navanax`, `@nova`, `@obviate`, `@oct`, `@omura`, `@oxynoe`, `@poly`, `@precept`, `@pulsar`, `@quad`, `@quasar`, `@quell`, `@quell-missile`, `@reign`, `@renale`, `@retusa`, `@risso`, `@scathe-missile`, `@scathe-missile-phase`, `@scathe-missile-surge`, `@scathe-missile-surge-split`, `@scepter`, `@sei`, `@spiroct`, `@stell`, `@tecta`, `@toxopid`, `@turret-unit-build-tower`, `@vanquish`, `@vela`, `@zenith`.|`ubind type`|

## Instruction `ucontrol` (Unit Control)

Control the currently bound unit.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#ucontrol-unit-control)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`idle()`|`ucontrol idle 0 0 0 0 0`|
|`stop()`|`ucontrol stop 0 0 0 0 0`|
|`move(x, y)`|`ucontrol move x y 0 0 0`|
|`approach(x, y, radius)`|`ucontrol approach x y radius 0 0`|
|`autoPathfind()`|`ucontrol autoPathfind 0 0 0 0 0`|
|`pathfind(x, y)`|`ucontrol pathfind x y 0 0 0`|
|`boost(enable)`|`ucontrol boost enable 0 0 0 0`|
|`target(x, y, shoot)`|`ucontrol target x y shoot 0 0`|
|`targetp(unit, shoot)`|`ucontrol targetp unit shoot 0 0 0`|
|`itemDrop(to, amount)`|`ucontrol itemDrop to amount 0 0 0`|
|`itemTake(from, item, amount)`<br/>`item` - accepts `@beryllium`, `@blast-compound`, `@carbide`, `@coal`, `@copper`, `@dormant-cyst`, `@fissile-matter`, `@graphite`, `@lead`, `@metaglass`, `@oxide`, `@phase-fabric`, `@plastanium`, `@pyratite`, `@sand`, `@scrap`, `@silicon`, `@spore-pod`, `@surge-alloy`, `@thorium`, `@titanium`, `@tungsten`.|`ucontrol itemTake from item amount 0 0`|
|`payDrop()`|`ucontrol payDrop 0 0 0 0 0`|
|`payTake(takeUnits)`|`ucontrol payTake takeUnits 0 0 0 0`|
|`payEnter()`|`ucontrol payEnter 0 0 0 0 0`|
|`mine(x, y)`|`ucontrol mine x y 0 0 0`|
|`flag(value)`|`ucontrol flag value 0 0 0 0`|
|`build(x, y, block, rotation, config)`|`ucontrol build x y block rotation config`|
|`deconstruct(x, y)`|`ucontrol deconstruct x y 0 0 0`|
|`building = getBlock(x, y, out type, out floor)`|`ucontrol getBlock x y type building floor`|
|`result = within(x, y, radius)`|`ucontrol within x y radius result 0`|
|`unbind()`|`ucontrol unbind 0 0 0 0 0`|

## Instruction `ulocate` (Unit Locate)

Locate a specific type of position/building anywhere on the map.
Requires a bound unit.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#ulocate-unit-locate)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`found = ulocate(:ore, oreType, out outx, out outy)`<br/>`oreType` - accepts `@beryllium`, `@blast-compound`, `@carbide`, `@coal`, `@copper`, `@dormant-cyst`, `@fissile-matter`, `@graphite`, `@lead`, `@metaglass`, `@oxide`, `@phase-fabric`, `@plastanium`, `@pyratite`, `@sand`, `@scrap`, `@silicon`, `@spore-pod`, `@surge-alloy`, `@thorium`, `@titanium`, `@tungsten`.|`ulocate ore core true oreType outx outy found 0`|
|`building = ulocate(:building, group, enemy, out outx, out outy, out found)`<br/>`group` - one of `:battery`, `:core`, `:drill`, `:factory`, `:generator`, `:reactor`, `:repair`, `:shield`, `:storage`, `:turret`.|`ulocate building group enemy @copper outx outy found building`|
|`building = ulocate(:spawn, out outx, out outy, out found)`|`ulocate spawn core true @copper outx outy found building`|
|`building = ulocate(:damaged, out outx, out outy, out found)`|`ulocate damaged core true @copper outx outy found building`|

## Instruction `uradar` (Unit Radar)

Locate units around the currently bound unit.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#uradar-unit-radar)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = uradar(attr1, attr2, attr3, sort, order)`<br/>`attr1` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`attr2` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`attr3` - one of `:ally`, `:any`, `:attacker`, `:boss`, `:enemy`, `:flying`, `:ground`, `:player`.<br/>`sort` - one of `:armor`, `:distance`, `:health`, `:maxHealth`, `:shield`.|`uradar attr1 attr2 attr3 sort 0 order result`|

# World

These instructions are only available to the World Processor,
which can be placed in map editor or sandbox in Mindustry 7 or higher.

## Instruction `bullet` (Spawn Bullet)

Spawns a bullet at a location.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#bullet-spawn-bullet)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = bullet(from, index, x, y, rotation, team, owner, damage, velocityScl, lifeScl, aimX, aimY)`|`bullet result from index x y rotation team owner damage velocityScl lifeScl aimX aimY`|

## Instruction `cutscene` (Cutscene)

Manipulate the player camera.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#cutscene-cutscene)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = cutscene(:active)`|`cutscene active result 0 0 0`|
|`cutscene(:pan, x, y, speed)`|`cutscene pan x y speed 0`|
|`cutscene(:zoom, level)`|`cutscene zoom level 0 0 0`|
|`cutscene(:stop)`|`cutscene stop 0 0 0 0`|
|`cutscene(:shake, amount, duration)`|`cutscene shake amount duration 0 0`|
|`result = cutscene(:getHud)`|`cutscene getHud result 0 0 0`|
|`cutscene(:setHud, shown)`|`cutscene setHud shown 0 0 0`|

## Instruction `effect` (Effect)

Create a particle effect.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#effect-effect)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`effect(:warn, x, y)`|`effect warn x y 0 0 0`|
|`effect(:cross, x, y)`|`effect cross x y 0 0 0`|
|`effect(:blockFall, x, y, blocktype)`|`effect blockFall x y 0 0 blocktype`|
|`effect(:placeBlock, x, y, size)`|`effect placeBlock x y size 0 0`|
|`effect(:placeBlockSpark, x, y, size)`|`effect placeBlockSpark x y size 0 0`|
|`effect(:breakBlock, x, y, size)`|`effect breakBlock x y size 0 0`|
|`effect(:spawn, x, y)`|`effect spawn x y 0 0 0`|
|`effect(:trail, x, y, size, color)`|`effect trail x y size color 0`|
|`effect(:breakProp, x, y, size, color)`|`effect breakProp x y size color 0`|
|`effect(:smokeCloud, x, y, color)`|`effect smokeCloud x y 0 color 0`|
|`effect(:vapor, x, y, color)`|`effect vapor x y 0 color 0`|
|`effect(:hit, x, y, color)`|`effect hit x y 0 color 0`|
|`effect(:hitSquare, x, y, color)`|`effect hitSquare x y 0 color 0`|
|`effect(:shootSmall, x, y, rotation, color)`|`effect shootSmall x y rotation color 0`|
|`effect(:shootBig, x, y, rotation, color)`|`effect shootBig x y rotation color 0`|
|`effect(:smokeSmall, x, y, color)`|`effect smokeSmall x y 0 color 0`|
|`effect(:smokeBig, x, y, color)`|`effect smokeBig x y 0 color 0`|
|`effect(:smokeColor, x, y, rotation, color)`|`effect smokeColor x y rotation color 0`|
|`effect(:smokeSquare, x, y, rotation, color)`|`effect smokeSquare x y rotation color 0`|
|`effect(:smokeSquareBig, x, y, rotation, color)`|`effect smokeSquareBig x y rotation color 0`|
|`effect(:spark, x, y, color)`|`effect spark x y 0 color 0`|
|`effect(:sparkBig, x, y, color)`|`effect sparkBig x y 0 color 0`|
|`effect(:sparkShoot, x, y, rotation, color)`|`effect sparkShoot x y rotation color 0`|
|`effect(:sparkShootBig, x, y, rotation, color)`|`effect sparkShootBig x y rotation color 0`|
|`effect(:drill, x, y, color)`|`effect drill x y 0 color 0`|
|`effect(:drillBig, x, y, color)`|`effect drillBig x y 0 color 0`|
|`effect(:lightBlock, x, y, size, color)`|`effect lightBlock x y size color 0`|
|`effect(:explosion, x, y, size)`|`effect explosion x y size 0 0`|
|`effect(:smokePuff, x, y, color)`|`effect smokePuff x y 0 color 0`|
|`effect(:sparkExplosion, x, y, color)`|`effect sparkExplosion x y 0 color 0`|
|`effect(:crossExplosion, x, y, size, color)`|`effect crossExplosion x y size color 0`|
|`effect(:wave, x, y, size, color)`|`effect wave x y size color 0`|
|`effect(:bubble, x, y)`|`effect bubble x y 0 0 0`|

## Instruction `explosion` (Explosion)

Create an explosion at a location.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#explosion-explosion)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`explosion(team, x, y, radius, damage, air, ground, pierce, effect)`|`explosion team x y radius damage air ground pierce effect`|

## Instruction `fetch` (Fetch)

Lookup units, cores, players or buildings by index.
Indices start at 0 and end at their returned count.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#fetch-fetch)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = fetch(:unitCount, team, type)`|`fetch unitCount result team 0 type`|
|`result = fetch(:playerCount, team)`|`fetch playerCount result team 0 0`|
|`result = fetch(:coreCount, team)`|`fetch coreCount result team 0 0`|
|`result = fetch(:buildCount, team, type)`|`fetch buildCount result team 0 type`|
|`result = fetch(:unit, team, index, type)`|`fetch unit result team index type`|
|`result = fetch(:player, team, index)`|`fetch player result team index 0`|
|`result = fetch(:core, team, index)`|`fetch core result team index 0`|
|`result = fetch(:build, team, index, type)`|`fetch build result team index type`|

## Instruction `getblock` (Get Block)

Get tile data at any location.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#getblock-get-block)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = getblock(layer, x, y)`<br/>`layer` - one of `:block`, `:building`, `:floor`, `:ore`.|`getblock layer result x y`|

## Instruction `getflag` (Get Flag)

Check if a global flag is set.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#getflag-get-flag)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = getflag(flag)`|`getflag result flag`|

## Instruction `localeprint` (Locale Print)

Add map locale property value to the text buffer.
To set map locale bundles in map editor, check **Map Info > Locale Bundles**.
If client is a mobile device, tries to print a property ending in ".mobile" first.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#localeprint-locale-print)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`localeprint(property)`|`localeprint property`|

## Instruction `makemarker` (Make Marker)

Create a new logic marker in the world.
An ID to identify this marker must be provided.
Markers currently limited to 20,000 per world.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#makemarker-make-marker)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`makemarker(marker, id, x, y, replace)`<br/>`marker` - one of `:light`, `:line`, `:point`, `:quad`, `:shape`, `:shapeText`, `:text`, `:texture`.|`makemarker marker id x y replace`|

## Instruction `message` (Flush Message)

Display a message on the screen from the text buffer.
If the success result variable is **`@wait`**,
will wait until the previous message finishes.
Otherwise, outputs whether displaying the message succeeded.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#message-flush-message)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`message(:notify, out success)`|`message notify 0 success`|
|`message(:mission, out success)`|`message mission 0 success`|
|`message(:announce, duration, out success)`|`message announce duration success`|
|`message(:toast, duration, out success)`|`message toast duration success`|

## Instruction `playmusic` (Play Music)

Plays a music track by name, e.g. **"game1"**.
If **interrupt** is `true`, the previously playing music will be stopped.
Playing with `null` music and interrupt set to `true` will stop the current track.
Note that music from data patches must be prefixed with **dp-**.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#playmusic-play-music)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`playmusic(name, interrupt)`|`playmusic name interrupt`|

## Instruction `playsound` (Play Sound)

Plays a sound.
Volume and pan can be a global value, or calculated based on position.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#playsound-play-sound)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`playsound(:true, sound, volume, pitch, x, y, limit)`<br/>`sound` - accepts `@sfx-acceleratorCharge`, `@sfx-acceleratorConstruct`, `@sfx-acceleratorLaunch`, `@sfx-acceleratorLightning1`, `@sfx-acceleratorLightning2`, `@sfx-beamHeal`, `@sfx-beamLustre`, `@sfx-beamMeltdown`, `@sfx-beamParallax`, `@sfx-beamPlasma`, `@sfx-beamPlasmaSmall`, `@sfx-blockBreak1`, `@sfx-blockBreak2`, `@sfx-blockBreak3`, `@sfx-blockExplode1`, `@sfx-blockExplode1Alt`, `@sfx-blockExplode2`, `@sfx-blockExplode2Alt`, `@sfx-blockExplode3`, `@sfx-blockExplodeElectric`, `@sfx-blockExplodeElectricBig`, `@sfx-blockExplodeExplosive`, `@sfx-blockExplodeExplosiveAlt`, `@sfx-blockExplodeFlammable`, `@sfx-blockExplodeWall`, `@sfx-blockHeal`, `@sfx-blockPlace1`, `@sfx-blockPlace2`, `@sfx-blockPlace3`, `@sfx-blockRepair`, `@sfx-blockRotate`, `@sfx-chargeCorvus`, `@sfx-chargeLancer`, `@sfx-chargeVela`, `@sfx-click`, `@sfx-coreLand`, `@sfx-coreLaunch`, `@sfx-door`, `@sfx-drillCharge`, `@sfx-drillImpact`, `@sfx-explosion`, `@sfx-explosionAfflict`, `@sfx-explosionArtillery`, `@sfx-explosionArtilleryShock`, `@sfx-explosionArtilleryShockBig`, `@sfx-explosionCleroi`, `@sfx-explosionCore`, `@sfx-explosionCrawler`, `@sfx-explosionDull`, `@sfx-explosionMissile`, `@sfx-explosionNavanax`, `@sfx-explosionObviate`, `@sfx-explosionPlasmaSmall`, `@sfx-explosionQuad`, `@sfx-explosionReactor`, `@sfx-explosionReactor2`, `@sfx-explosionReactorNeoplasm`, `@sfx-explosionTitan`, `@sfx-healWave`, `@sfx-loopBio`, `@sfx-loopBuild`, `@sfx-loopCircuit`, `@sfx-loopCombustion`, `@sfx-loopConveyor`, `@sfx-loopCultivator`, `@sfx-loopCutter`, `@sfx-loopDifferential`, `@sfx-loopDrill`, `@sfx-loopElectricHum`, `@sfx-loopExtract`, `@sfx-loopFire`, `@sfx-loopFlux`, `@sfx-loopGlow`, `@sfx-loopGrind`, `@sfx-loopHover`, `@sfx-loopHover2`, `@sfx-loopHum`, `@sfx-loopMachine`, `@sfx-loopMachine2`, `@sfx-loopMachineSpin`, `@sfx-loopMalign`, `@sfx-loopMineBeam`, `@sfx-loopMissileTrail`, `@sfx-loopPulse`, `@sfx-loopRegen`, `@sfx-loopShield`, `@sfx-loopSmelter`, `@sfx-loopSpray`, `@sfx-loopSteam`, `@sfx-loopTech`, `@sfx-loopThoriumReactor`, `@sfx-loopThruster`, `@sfx-loopUnitBuilding`, `@sfx-massdriver`, `@sfx-massdriverReceive`, `@sfx-mechStep`, `@sfx-mechStepHeavy`, `@sfx-mechStepSmall`, `@sfx-padLand`, `@sfx-padLaunch`, `@sfx-payloadDrop1`, `@sfx-payloadDrop2`, `@sfx-payloadDrop3`, `@sfx-payloadPickup`, `@sfx-plantBreak`, `@sfx-rain`, `@sfx-rockBreak`, `@sfx-shieldBreak`, `@sfx-shieldBreakSmall`, `@sfx-shieldHit`, `@sfx-shieldWave`, `@sfx-shipMove`, `@sfx-shipMoveBig`, `@sfx-shockBullet`, `@sfx-shockwaveTower`, `@sfx-shoot`, `@sfx-shootAfflict`, `@sfx-shootAlpha`, `@sfx-shootArc`, `@sfx-shootArtillery`, `@sfx-shootArtillerySap`, `@sfx-shootArtillerySapBig`, `@sfx-shootArtillerySmall`, `@sfx-shootAtrax`, `@sfx-shootAvert`, `@sfx-shootBeamPlasma`, `@sfx-shootBeamPlasmaSmall`, `@sfx-shootBreach`, `@sfx-shootBreachCarbide`, `@sfx-shootCleroi`, `@sfx-shootCollaris`, `@sfx-shootConquer`, `@sfx-shootCorvus`, `@sfx-shootCyclone`, `@sfx-shootDiffuse`, `@sfx-shootDisperse`, `@sfx-shootDuo`, `@sfx-shootEclipse`, `@sfx-shootElude`, `@sfx-shootEnergyField`, `@sfx-shootFlame`, `@sfx-shootFlamePlasma`, `@sfx-shootForeshadow`, `@sfx-shootFuse`, `@sfx-shootHorizon`, `@sfx-shootLancer`, `@sfx-shootLaser`, `@sfx-shootLocus`, `@sfx-shootMalign`, `@sfx-shootMeltdown`, `@sfx-shootMerui`, `@sfx-shootMissile`, `@sfx-shootMissileLarge`, `@sfx-shootMissileLong`, `@sfx-shootMissilePlasma`, `@sfx-shootMissilePlasmaShort`, `@sfx-shootMissileShort`, `@sfx-shootMissileSmall`, `@sfx-shootNavanax`, `@sfx-shootOmura`, `@sfx-shootPayload`, `@sfx-shootPulsar`, `@sfx-shootQuad`, `@sfx-shootReign`, `@sfx-shootRetusa`, `@sfx-shootRipple`, `@sfx-shootSalvo`, `@sfx-shootSap`, `@sfx-shootScathe`, `@sfx-shootScatter`, `@sfx-shootScepter`, `@sfx-shootScepterSecondary`, `@sfx-shootSegment`, `@sfx-shootSmite`, `@sfx-shootSpectre`, `@sfx-shootStell`, `@sfx-shootSublimate`, `@sfx-shootTank`, `@sfx-shootToxopidShotgun`, `@sfx-stepMud`, `@sfx-stepWater`, `@sfx-tankMove`, `@sfx-tankMoveHeavy`, `@sfx-tankMoveSmall`, `@sfx-uiBack`, `@sfx-uiButton`, `@sfx-uiChat`, `@sfx-uiFavorite`, `@sfx-uiNotify`, `@sfx-uiUnlock`, `@sfx-unitCreate`, `@sfx-unitCreateBig`, `@sfx-unitExplode1`, `@sfx-unitExplode2`, `@sfx-unitExplode3`, `@sfx-walkerStep`, `@sfx-walkerStepSmall`, `@sfx-walkerStepTiny`, `@sfx-waveSpawn`, `@sfx-wind`, `@sfx-wind2`, `@sfx-wind3`, `@sfx-windHowl`, `@sfx-wreckFall`, `@sfx-wreckFallBig`.|`playsound true sound volume pitch 0 x y limit`|
|`playsound(:false, sound, volume, pitch, pan, limit)`<br/>`sound` - accepts `@sfx-acceleratorCharge`, `@sfx-acceleratorConstruct`, `@sfx-acceleratorLaunch`, `@sfx-acceleratorLightning1`, `@sfx-acceleratorLightning2`, `@sfx-beamHeal`, `@sfx-beamLustre`, `@sfx-beamMeltdown`, `@sfx-beamParallax`, `@sfx-beamPlasma`, `@sfx-beamPlasmaSmall`, `@sfx-blockBreak1`, `@sfx-blockBreak2`, `@sfx-blockBreak3`, `@sfx-blockExplode1`, `@sfx-blockExplode1Alt`, `@sfx-blockExplode2`, `@sfx-blockExplode2Alt`, `@sfx-blockExplode3`, `@sfx-blockExplodeElectric`, `@sfx-blockExplodeElectricBig`, `@sfx-blockExplodeExplosive`, `@sfx-blockExplodeExplosiveAlt`, `@sfx-blockExplodeFlammable`, `@sfx-blockExplodeWall`, `@sfx-blockHeal`, `@sfx-blockPlace1`, `@sfx-blockPlace2`, `@sfx-blockPlace3`, `@sfx-blockRepair`, `@sfx-blockRotate`, `@sfx-chargeCorvus`, `@sfx-chargeLancer`, `@sfx-chargeVela`, `@sfx-click`, `@sfx-coreLand`, `@sfx-coreLaunch`, `@sfx-door`, `@sfx-drillCharge`, `@sfx-drillImpact`, `@sfx-explosion`, `@sfx-explosionAfflict`, `@sfx-explosionArtillery`, `@sfx-explosionArtilleryShock`, `@sfx-explosionArtilleryShockBig`, `@sfx-explosionCleroi`, `@sfx-explosionCore`, `@sfx-explosionCrawler`, `@sfx-explosionDull`, `@sfx-explosionMissile`, `@sfx-explosionNavanax`, `@sfx-explosionObviate`, `@sfx-explosionPlasmaSmall`, `@sfx-explosionQuad`, `@sfx-explosionReactor`, `@sfx-explosionReactor2`, `@sfx-explosionReactorNeoplasm`, `@sfx-explosionTitan`, `@sfx-healWave`, `@sfx-loopBio`, `@sfx-loopBuild`, `@sfx-loopCircuit`, `@sfx-loopCombustion`, `@sfx-loopConveyor`, `@sfx-loopCultivator`, `@sfx-loopCutter`, `@sfx-loopDifferential`, `@sfx-loopDrill`, `@sfx-loopElectricHum`, `@sfx-loopExtract`, `@sfx-loopFire`, `@sfx-loopFlux`, `@sfx-loopGlow`, `@sfx-loopGrind`, `@sfx-loopHover`, `@sfx-loopHover2`, `@sfx-loopHum`, `@sfx-loopMachine`, `@sfx-loopMachine2`, `@sfx-loopMachineSpin`, `@sfx-loopMalign`, `@sfx-loopMineBeam`, `@sfx-loopMissileTrail`, `@sfx-loopPulse`, `@sfx-loopRegen`, `@sfx-loopShield`, `@sfx-loopSmelter`, `@sfx-loopSpray`, `@sfx-loopSteam`, `@sfx-loopTech`, `@sfx-loopThoriumReactor`, `@sfx-loopThruster`, `@sfx-loopUnitBuilding`, `@sfx-massdriver`, `@sfx-massdriverReceive`, `@sfx-mechStep`, `@sfx-mechStepHeavy`, `@sfx-mechStepSmall`, `@sfx-padLand`, `@sfx-padLaunch`, `@sfx-payloadDrop1`, `@sfx-payloadDrop2`, `@sfx-payloadDrop3`, `@sfx-payloadPickup`, `@sfx-plantBreak`, `@sfx-rain`, `@sfx-rockBreak`, `@sfx-shieldBreak`, `@sfx-shieldBreakSmall`, `@sfx-shieldHit`, `@sfx-shieldWave`, `@sfx-shipMove`, `@sfx-shipMoveBig`, `@sfx-shockBullet`, `@sfx-shockwaveTower`, `@sfx-shoot`, `@sfx-shootAfflict`, `@sfx-shootAlpha`, `@sfx-shootArc`, `@sfx-shootArtillery`, `@sfx-shootArtillerySap`, `@sfx-shootArtillerySapBig`, `@sfx-shootArtillerySmall`, `@sfx-shootAtrax`, `@sfx-shootAvert`, `@sfx-shootBeamPlasma`, `@sfx-shootBeamPlasmaSmall`, `@sfx-shootBreach`, `@sfx-shootBreachCarbide`, `@sfx-shootCleroi`, `@sfx-shootCollaris`, `@sfx-shootConquer`, `@sfx-shootCorvus`, `@sfx-shootCyclone`, `@sfx-shootDiffuse`, `@sfx-shootDisperse`, `@sfx-shootDuo`, `@sfx-shootEclipse`, `@sfx-shootElude`, `@sfx-shootEnergyField`, `@sfx-shootFlame`, `@sfx-shootFlamePlasma`, `@sfx-shootForeshadow`, `@sfx-shootFuse`, `@sfx-shootHorizon`, `@sfx-shootLancer`, `@sfx-shootLaser`, `@sfx-shootLocus`, `@sfx-shootMalign`, `@sfx-shootMeltdown`, `@sfx-shootMerui`, `@sfx-shootMissile`, `@sfx-shootMissileLarge`, `@sfx-shootMissileLong`, `@sfx-shootMissilePlasma`, `@sfx-shootMissilePlasmaShort`, `@sfx-shootMissileShort`, `@sfx-shootMissileSmall`, `@sfx-shootNavanax`, `@sfx-shootOmura`, `@sfx-shootPayload`, `@sfx-shootPulsar`, `@sfx-shootQuad`, `@sfx-shootReign`, `@sfx-shootRetusa`, `@sfx-shootRipple`, `@sfx-shootSalvo`, `@sfx-shootSap`, `@sfx-shootScathe`, `@sfx-shootScatter`, `@sfx-shootScepter`, `@sfx-shootScepterSecondary`, `@sfx-shootSegment`, `@sfx-shootSmite`, `@sfx-shootSpectre`, `@sfx-shootStell`, `@sfx-shootSublimate`, `@sfx-shootTank`, `@sfx-shootToxopidShotgun`, `@sfx-stepMud`, `@sfx-stepWater`, `@sfx-tankMove`, `@sfx-tankMoveHeavy`, `@sfx-tankMoveSmall`, `@sfx-uiBack`, `@sfx-uiButton`, `@sfx-uiChat`, `@sfx-uiFavorite`, `@sfx-uiNotify`, `@sfx-uiUnlock`, `@sfx-unitCreate`, `@sfx-unitCreateBig`, `@sfx-unitExplode1`, `@sfx-unitExplode2`, `@sfx-unitExplode3`, `@sfx-walkerStep`, `@sfx-walkerStepSmall`, `@sfx-walkerStepTiny`, `@sfx-waveSpawn`, `@sfx-wind`, `@sfx-wind2`, `@sfx-wind3`, `@sfx-windHowl`, `@sfx-wreckFall`, `@sfx-wreckFallBig`.|`playsound false sound volume pitch pan 0 0 limit`|

## Instruction `query` (Query)

Queries units/buildings in a specified area.
Results are outputted into **`@queries`**.
Results can be read from **`@queries`** using the **Read** instruction and an index.
Length of **`@queries`** can be sensed using **`@size`** as a parameter.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#query-query)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`query(:circle, type, team, x, y, radius)`<br/>`type` - one of `:building`, `:unit`.|`query circle type team x y radius 0`|
|`query(:rect, type, team, x, y, width, height)`<br/>`type` - one of `:building`, `:unit`.|`query rect type team x y width height`|

## Instruction `setblock` (Set Block)

Set tile data at any location.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#setblock-set-block)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`setblock(:floor, to, x, y)`|`setblock floor to x y 0 0`|
|`setblock(:ore, to, x, y)`<br/>`to` - accepts `@beryllium`, `@blast-compound`, `@carbide`, `@coal`, `@copper`, `@dormant-cyst`, `@fissile-matter`, `@graphite`, `@lead`, `@metaglass`, `@oxide`, `@phase-fabric`, `@plastanium`, `@pyratite`, `@sand`, `@scrap`, `@silicon`, `@spore-pod`, `@surge-alloy`, `@thorium`, `@titanium`, `@tungsten`.|`setblock ore to x y 0 0`|
|`setblock(:block, to, x, y, team, rotation)`|`setblock block to x y team rotation`|

## Instruction `setflag` (Set Flag)

Set a global flag that can be read by all processors.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#setflag-set-flag)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`setflag(flag, value)`|`setflag flag value`|

## Instruction `setmarker` (Set Marker)

Set a property for a marker.
The ID used must be the same as in the Make Marker instruction.
**`null` **values are ignored.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#setmarker-set-marker)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`setmarker(:remove, id)`|`setmarker remove id 0 0 0`|
|`setmarker(:world, id, boolean)`|`setmarker world id boolean 0 0`|
|`setmarker(:minimap, id, boolean)`|`setmarker minimap id boolean 0 0`|
|`setmarker(:light, id, boolean)`|`setmarker light id boolean 0 0`|
|`setmarker(:autoscale, id, boolean)`|`setmarker autoscale id boolean 0 0`|
|`setmarker(:pos, id, x, y)`|`setmarker pos id x y 0`|
|`setmarker(:endPos, id, x, y)`|`setmarker endPos id x y 0`|
|`setmarker(:drawLayer, id, layer)`|`setmarker drawLayer id layer 0 0`|
|`setmarker(:color, id, color)`|`setmarker color id color 0 0`|
|`setmarker(:radius, id, radius)`|`setmarker radius id radius 0 0`|
|`setmarker(:stroke, id, stroke)`|`setmarker stroke id stroke 0 0`|
|`setmarker(:outline, id, outline)`|`setmarker outline id outline 0 0`|
|`setmarker(:rotation, id, rotation)`|`setmarker rotation id rotation 0 0`|
|`setmarker(:shape, id, sides, fill, outline)`|`setmarker shape id sides fill outline`|
|`setmarker(:arc, id, from, to)`|`setmarker arc id from to 0`|
|`setmarker(:flushText, id, fetch)`|`setmarker flushText id fetch 0 0`|
|`setmarker(:fontSize, id, size)`|`setmarker fontSize id size 0 0`|
|`setmarker(:textHeight, id, height)`|`setmarker textHeight id height 0 0`|
|`setmarker(:textAlign, id, alignment)`<br/>`alignment` - accepts `bottom`, `bottomLeft`, `bottomRight`, `center`, `left`, `right`, `top`, `topLeft`, `topRight`.|`setmarker textAlign id alignment 0 0`|
|`setmarker(:lineAlign, id, alignment)`<br/>`alignment` - accepts `bottom`, `bottomLeft`, `bottomRight`, `center`, `left`, `right`, `top`, `topLeft`, `topRight`.|`setmarker lineAlign id alignment 0 0`|
|`setmarker(:labelFlags, id, background, outline)`|`setmarker labelFlags id background outline 0`|
|`setmarker(:texture, id, printFlush, name)`|`setmarker texture id printFlush name 0`|
|`setmarker(:textureSize, id, width, height)`|`setmarker textureSize id width height 0`|
|`setmarker(:posi, id, index, x, y)`|`setmarker posi id index x y`|
|`setmarker(:uvi, id, index, x, y)`|`setmarker uvi id index x y`|
|`setmarker(:colori, id, index, color)`|`setmarker colori id index color 0`|

## Instruction `setprop` (Set Prop)

Sets a property of a unit or building.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#setprop-set-prop)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`object.setprop(property, value)`<br/>`property` - accepts `@armor`, `@bulletLifetime`, `@bulletTime`, `@flag`, `@health`, `@payloadType`, `@rotation`, `@shield`, `@speed`, `@team`, `@totalPower`, `@velocityX`, `@velocityY`, `@x`, `@y`.|`setprop property object value`|

## Instruction `setrule` (Set Rule)

Set a game rule.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#setrule-set-rule)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`setrule(:currentWaveTime, value)`|`setrule currentWaveTime value 0 0 0 0`|
|`setrule(:waveTimer, value)`|`setrule waveTimer value 0 0 0 0`|
|`setrule(:waves, value)`|`setrule waves value 0 0 0 0`|
|`setrule(:wave, value)`|`setrule wave value 0 0 0 0`|
|`setrule(:waveSpacing, value)`|`setrule waveSpacing value 0 0 0 0`|
|`setrule(:waveSending, value)`|`setrule waveSending value 0 0 0 0`|
|`setrule(:attackMode, value)`|`setrule attackMode value 0 0 0 0`|
|`setrule(:enemyCoreBuildRadius, value)`|`setrule enemyCoreBuildRadius value 0 0 0 0`|
|`setrule(:dropZoneRadius, value)`|`setrule dropZoneRadius value 0 0 0 0`|
|`setrule(:unitCap, value)`|`setrule unitCap value 0 0 0 0`|
|`setrule(:mapArea, x, y, width, height)`|`setrule mapArea 0 x y width height`|
|`setrule(:lighting, value)`|`setrule lighting value 0 0 0 0`|
|`setrule(:canGameOver, value)`|`setrule canGameOver value 0 0 0 0`|
|`setrule(:ambientLight, value)`|`setrule ambientLight value 0 0 0 0`|
|`setrule(:unitLight, value)`|`setrule unitLight value 0 0 0 0`|
|`setrule(:solarMultiplier, value)`|`setrule solarMultiplier value 0 0 0 0`|
|`setrule(:dragMultiplier, value)`|`setrule dragMultiplier value 0 0 0 0`|
|`setrule(:ban, value)`|`setrule ban value 0 0 0 0`|
|`setrule(:unban, value)`|`setrule unban value 0 0 0 0`|
|`setrule(:pauseDisabled, value)`|`setrule pauseDisabled value 0 0 0 0`|
|`setrule(:musicVolume, value)`|`setrule musicVolume value 0 0 0 0`|
|`setrule(:buildSpeed, value, team)`|`setrule buildSpeed value team 0 0 0`|
|`setrule(:unitHealth, value, team)`|`setrule unitHealth value team 0 0 0`|
|`setrule(:unitBuildSpeed, value, team)`|`setrule unitBuildSpeed value team 0 0 0`|
|`setrule(:unitMineSpeed, value, team)`|`setrule unitMineSpeed value team 0 0 0`|
|`setrule(:unitCost, value, team)`|`setrule unitCost value team 0 0 0`|
|`setrule(:unitDamage, value, team)`|`setrule unitDamage value team 0 0 0`|
|`setrule(:blockHealth, value, team)`|`setrule blockHealth value team 0 0 0`|
|`setrule(:blockDamage, value, team)`|`setrule blockDamage value team 0 0 0`|
|`setrule(:rtsMinWeight, value, team)`|`setrule rtsMinWeight value team 0 0 0`|
|`setrule(:rtsMinSquad, value, team)`|`setrule rtsMinSquad value team 0 0 0`|

## Instruction `spawn` (Spawn Unit)

Spawn unit at a location.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#spawn-spawn-unit)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = spawn(unit, x, y, rotation, team, effect)`<br/>`unit` - accepts `@aegires`, `@alpha`, `@anthicus`, `@anthicus-missile`, `@antumbra`, `@arkyid`, `@assembly-drone`, `@atrax`, `@avert`, `@beta`, `@block`, `@bryde`, `@cleroi`, `@collaris`, `@conquer`, `@corvus`, `@crawler`, `@cyerce`, `@dagger`, `@disrupt`, `@disrupt-missile`, `@dummy`, `@eclipse`, `@elude`, `@emanate`, `@evoke`, `@flare`, `@fortress`, `@gamma`, `@horizon`, `@incite`, `@latum`, `@locus`, `@mace`, `@manifold`, `@mega`, `@merui`, `@minke`, `@mono`, `@navanax`, `@nova`, `@obviate`, `@oct`, `@omura`, `@oxynoe`, `@poly`, `@precept`, `@pulsar`, `@quad`, `@quasar`, `@quell`, `@quell-missile`, `@reign`, `@renale`, `@retusa`, `@risso`, `@scathe-missile`, `@scathe-missile-phase`, `@scathe-missile-surge`, `@scathe-missile-surge-split`, `@scepter`, `@sei`, `@spiroct`, `@stell`, `@tecta`, `@toxopid`, `@turret-unit-build-tower`, `@vanquish`, `@vela`, `@zenith`.|`spawn unit x y rotation team result effect`|

## Instruction `spawnwave` (Spawn Wave)

Spawn a wave.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#spawnwave-spawn-wave)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`spawnwave(x, y, natural)`|`spawnwave x y natural`|

## Instruction `status` (Apply Status)

Apply or clear a status effect from a unit.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#status-apply-status)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`applyStatus(status, unit, duration)`<br/>`status` - accepts `@status-blasted`, `@status-boss`, `@status-burning`, `@status-corroded`, `@status-disarmed`, `@status-dynamic`, `@status-electrified`, `@status-fast`, `@status-freezing`, `@status-invincible`, `@status-melting`, `@status-muddy`, `@status-none`, `@status-overclock`, `@status-overdrive`, `@status-sapped`, `@status-shielded`, `@status-shocked`, `@status-slow`, `@status-spore-slowed`, `@status-tarred`, `@status-unmoving`, `@status-wet`.|`status false status unit duration`|
|`clearStatus(status, unit)`<br/>`status` - accepts `@status-blasted`, `@status-boss`, `@status-burning`, `@status-corroded`, `@status-disarmed`, `@status-dynamic`, `@status-electrified`, `@status-fast`, `@status-freezing`, `@status-invincible`, `@status-melting`, `@status-muddy`, `@status-none`, `@status-overclock`, `@status-overdrive`, `@status-sapped`, `@status-shielded`, `@status-shocked`, `@status-slow`, `@status-spore-slowed`, `@status-tarred`, `@status-unmoving`, `@status-wet`.|`status true status unit 0`|

## Instruction `sync` (Sync)

Sync a variable across the network.
Limited to 20 times a second per variable.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#sync-sync)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`sync(out var)`|`sync var`|

## Instruction `weathersense` (Weather Sense)

Check if a type of weather is active.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#weathersense-weather-sense)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`result = weathersense(weather)`<br/>`weather` - accepts `@fog`, `@rain`, `@sandstorm`, `@snowing`, `@sporestorm`, `@suspend-particles`.|`weathersense result weather`|

## Instruction `weatherset` (Weather Set)

Set the current state of a type of weather.

[Yruei's documentation](https://yrueii.github.io/MlogDocs/#weatherset-weather-set)

|Function&nbsp;call&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|Generated&nbsp;instruction&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|
|-------------|---------------------|
|`weatherset(weather, active)`<br/>`weather` - accepts `@fog`, `@rain`, `@sandstorm`, `@snowing`, `@sporestorm`, `@suspend-particles`.|`weatherset weather active`|

---

[&#xAB; Previous: Function reference for target `8.1`](FUNCTIONS-81.markdown) &nbsp; | &nbsp; [Up: Logic functions](FUNCTIONS.markdown)
