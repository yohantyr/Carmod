# Car Mod (Fabric, Minecraft 1.21.11)

Five drivable cars: Compact, Sports, Truck, Buggy and a Hypercar modelled on the Lamborghini Terzo Millennio concept.

## Build / run
1. Install JDK 21.
2. Gradle wrapper: copy `gradlew`, `gradlew.bat` and `gradle/wrapper/gradle-wrapper.jar`
   from the official Fabric example mod (1.21.11 branch), or run `gradle wrapper` if Gradle is installed.
3. `./gradlew runClient` to test, `./gradlew build` for the jar (build/libs).
   If a dependency version isn't found, bump `fabric_version` / `loader_version` in gradle.properties.

## Controls
- Right-click a block with a car item to place it. Right-click the car to get in.
- W/S throttle and brake/reverse, A/D steer, Shift to get out, punch the car to pick it up.

## Adding a car
Add a line in `CarType`, then a texture (`textures/entity/car/<id>.png`, 128x128),
an item icon, `items/<id>.json`, `models/item/<id>.json`, a lang entry and a recipe.

## Porting later
Uses Mojang mappings, so class names carry over to 26.1+. The 26.1 port needs Java 25,
the `net.fabricmc.fabric-loom` plugin and Fabric API renames; the renderer is the part most likely to change.

## GitHub
1. Make sure the Gradle wrapper files (`gradlew`, `gradlew.bat`, `gradle/wrapper/`) are committed.
2. Push to the `main` branch. The workflow in `.github/workflows/build.yml` builds the jar
   and attaches it to the run as an artifact.

## Hypercar model
`HypercarModel.java` is a detailed model of the Terzo Millennio concept: low graphite wedge, raked glass canopy,
raised front wings over the wheels, big rear haunches, flying buttresses, red lamp signatures, orange accents
and orange-spoked wheels (rear wheels are bigger than the front). It is about 50 parts built from rotated boxes.
The 512x256 texture (`textures/entity/car/hypercar.png`) was generated together with the class, so the UVs match.
If you edit parts, keep each part's `texOffs` in step with the texture.
