package io.github.cardillan.mindcode.logic.mimex;

import io.github.cardillan.mindcode.evaluator.Color;
import io.github.cardillan.mindcode.logic.opcodes.ProcessorVersion;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@NullMarked
public class MindustryMetadata {
    public static final String MIMEX_DATA = "/mimex/data/";

    private final ProcessorVersion processorVersion;

    private MindustryMetadata(ProcessorVersion processorVersion) {
        this.processorVersion = processorVersion;
    }

    private static final Map<String, MindustryMetadata> cache = new ConcurrentHashMap<>();

    public static MindustryMetadata forVersion(ProcessorVersion processorVersion) {
        return cache.computeIfAbsent(processorVersion.mimexVersion, _ -> new MindustryMetadata(processorVersion));
    }

    public ProcessorVersion getProcessorVersion() {
        return processorVersion;
    }

    // Raw metadata
    private final Map<String, MimexFile> mimexFiles = new ConcurrentHashMap<>();
    private final Map<String, MimexFile> mimexClassFiles = new ConcurrentHashMap<>();

    private final AtomicReference<@Nullable Set<String>> stableBuiltins = new AtomicReference<>();
    private final AtomicReference<@Nullable Icons> icons = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, NamedColor>> colors = new AtomicReference<>();

    private final AtomicReference<@Nullable Map<String, BlockType>> blockMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, Item>> itemMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, Liquid>> liquidMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, Team>> teamMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, Unit>> unitMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, UnitCommand>> unitCommandMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, LAccess>> lAccessMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, LVariable>> lVarMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, LogicStatement>> logicStatementMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<String, Weather>> weatherMap = new AtomicReference<>();

    private final AtomicReference<@Nullable Map<Integer, BlockType>> blockIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Item>> itemIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Liquid>> liquidIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Team>> teamIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Unit>> unitIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, UnitCommand>> unitCommandIdMap = new AtomicReference<>();

    private final AtomicReference<@Nullable Map<Integer, BlockType>> blockLogicIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Item>> itemLogicIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Liquid>> liquidLogicIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Team>> teamLogicIdMap = new AtomicReference<>();
    private final AtomicReference<@Nullable Map<Integer, Unit>> unitLogicIdMap = new AtomicReference<>();

    private final AtomicReference<@Nullable Map<String, MindustryContent>> allConstants = new AtomicReference<>();

    private final AtomicReference<@Nullable Set<String>> alignments = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> blockFlags = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> conditions = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> cutsceneActions = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> effects = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> fetchTypes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> graphicsTypes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> lAccessNames = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> lAccessControllable = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> lAccessSettable = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> locateTypes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> logicRules = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> lookableContents = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> markerControls = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> markerTypes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> messageTypes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> operations = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> queryTypes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> queryShapes = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> radarSorts = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> radarTargets = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> soundNames = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> statusEffects = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> statusEffectVars = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> tileLayers = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> tileLayersSettable = new AtomicReference<>();
    private final AtomicReference<@Nullable Set<String>> unitControls = new AtomicReference<>();

    public static MindustryMetadata getLatest() {
        return forVersion(ProcessorVersion.MAX);
    }

    //<editor-fold desc="Raw metadata">
    private MimexFile getMimexFile(String fileName) {
        return mimexFiles.computeIfAbsent(fileName, _ -> MimexFile.load(MIMEX_DATA + processorVersion.mimexVersion, fileName));
    }

    private MimexFile getClassMap() {
        return getMimexFile("mimex-class-map.txt");
    }

    private MimexFile loadFileForClass(String className) {
        return getClassMap().findAttribute("class", className, "file")
                .map(this::getMimexFile).orElseThrow();

    }

    public MimexFile getFileForClass(String className) {
        return mimexClassFiles.computeIfAbsent(className, _ -> loadFileForClass(className));
    }
    //</editor-fold>

    //<editor-fold desc="Lazy initialization">

    // Lazy initialization via AtomicReference
    private <T> T cacheInstance(AtomicReference<@Nullable T> reference, Supplier<T> supplier) {
        T value = reference.get();
        if (value == null) {
            value = supplier.get();
            reference.compareAndSet(null, value);
        }
        return value;
    }

    Set<String> getStableBuiltins() {
        return cacheInstance(stableBuiltins, () -> {
            try (InputStream input = Objects.requireNonNull(BlockTypeReader.class.getResourceAsStream(MIMEX_DATA + "stable-builtins.txt"))) {
                return new BufferedReader(new InputStreamReader(input)).lines().collect(Collectors.toCollection(HashSet::new));
            } catch (IOException e) {
                throw new RuntimeException("Cannot read resource " + MIMEX_DATA + " stable-builtins.txt", e);
            }
        });
    }

    public boolean isStableBuiltin(String name) {
        return getStableBuiltins().contains(name);
    }

    // Icons
    public Icons getIcons() {
        return cacheInstance(icons, () -> new Icons(processorVersion.mimexVersion));
    }

    // Named color
    private Map<String, NamedColor> getNamedColors() {
        return cacheInstance(colors, () -> new NamedColorReader("mimex-colors.txt").createFromResource());
    }

    public Set<String> getColorNames() {
        return getNamedColors().keySet();
    }
    // Name to instance maps

    Map<String, BlockType> getBlockMap() {
        return cacheInstance(blockMap, () -> new BlockTypeReader("mimex-blocks.txt").createFromResource());
    }

    Map<String, Item> getItemMap() {
        return cacheInstance(itemMap, () -> new SimpleReader<>("mimex-items.txt", Item::new).createFromResource());
    }

    Map<String, Liquid> getLiquidMap() {
        return cacheInstance(liquidMap, () -> new SimpleReader<>("mimex-liquids.txt", Liquid::new).createFromResource());
    }

    Map<String, Team> getTeamMap() {
        return cacheInstance(teamMap, () -> new SimpleReader<>("mimex-teams.txt", Team::new).createFromResource());
    }

    Map<String, Unit> getUnitMap() {
        return cacheInstance(unitMap, () -> new SimpleReader<>("mimex-units.txt", Unit::new).createFromResource());
    }

    private Map<String, UnitCommand> getUnitCommandMap() {
        // Not supported in V6
        if (processorVersion == ProcessorVersion.V6) return Map.of();

        return cacheInstance(unitCommandMap, () -> new SimpleReader<>("mimex-commands.txt", UnitCommand::create).createFromResource());
    }

    public Collection<LAccess> getAllLAccesses() {
        return getLAccessMap().values();
    }

    private Map<String, LAccess> getLAccessMap() {
        return cacheInstance(lAccessMap, () -> new LAccessReader("mimex-laccess.txt").createFromResource());
    }

    Map<String, LVariable> getLVarMap() {
        return cacheInstance(lVarMap, () -> new LVarReader("mimex-vars.txt").createFromResource());
    }

    Map<String, LogicStatement> getLogicStatementMap() {
        return cacheInstance(logicStatementMap, () -> new LogicStatementReader("mimex-logic-statements.txt").createFromResource());
    }

    Map<String, Weather> getWeatherMap() {
        return cacheInstance(weatherMap, () -> new SimpleReader<>("mimex-weathers.txt", Weather::new).createFromResource());
    }

    // ID to instance maps

    private <T extends MindustryContent> Map<Integer, T> createIdMap(Map<String, T> map) {
        return map.values().stream().collect(Collectors.toMap(MindustryContent::id, obj -> obj));
    }

    private Map<Integer, BlockType> getBlockIdMap() {
        return cacheInstance(blockIdMap, () -> createIdMap(getBlockMap()));
    }

    private Map<Integer, Item> getItemIdMap() {
        return cacheInstance(itemIdMap, () -> createIdMap(getItemMap()));
    }

    private Map<Integer, Liquid> getLiquidIdMap() {
        return cacheInstance(liquidIdMap, () -> createIdMap(getLiquidMap()));
    }

    private Map<Integer, Team> getTeamIdMap() {
        return cacheInstance(teamIdMap, () -> createIdMap(getTeamMap()));
    }

    private Map<Integer, Unit> getUnitIdMap() {
        return cacheInstance(unitIdMap, () -> createIdMap(getUnitMap()));
    }

    private Map<Integer, UnitCommand> getUnitCommandIdMap() {
        return cacheInstance(unitCommandIdMap, () -> createIdMap(getUnitCommandMap()));
    }

    // LogicId to instance maps

    private <T extends MindustryContent> Map<Integer, T> createLogicIdMap(Map<String, T> map) {
        return map.values().stream().filter(t -> t.logicId() >= 0)
                .collect(Collectors.toMap(MindustryContent::logicId, obj -> obj));
    }

    private Map<Integer, BlockType> getBlockLogicIdMap() {
        return cacheInstance(blockLogicIdMap, () -> createLogicIdMap(getBlockMap()));
    }

    private Map<Integer, Item> getItemLogicIdMap() {
        return cacheInstance(itemLogicIdMap, () -> createLogicIdMap(getItemMap()));
    }

    private Map<Integer, Liquid> getLiquidLogicIdMap() {
        return cacheInstance(liquidLogicIdMap, () -> createLogicIdMap(getLiquidMap()));
    }

    private Map<Integer, Team> getTeamLogicIdMap() {
        return cacheInstance(teamLogicIdMap, () -> createLogicIdMap(getTeamMap()));
    }

    private Map<Integer, Unit> getUnitLogicIdMap() {
        return cacheInstance(unitLogicIdMap, () -> createLogicIdMap(getUnitMap()));
    }

    // All constants
    private Map<String, MindustryContent> getAllConstants() {
        // Note: in version 6, the block map contains entries conflicting with other content (e.g., water)
        // The block map is processed last and any conflicting items are discarded
        return cacheInstance(allConstants, () ->
                Stream.of(getItemMap(), getLiquidMap(), getUnitMap(), getUnitCommandMap(), getBlockMap())
                        .flatMap(m -> m.values().stream())
                        .filter(o -> !o.legacy())
                        .collect(Collectors.toMap(MindustryContent::name, t -> t,
                                (a, _) -> a, HashMap::new)));
    }

    // String metadata
    public Set<String> getAlignments() {
        return cacheInstance(alignments, () -> new NamedReader("mimex-alignments.txt").createFromResource());
    }

    public Set<String> getBlockFlags() {
        return cacheInstance(blockFlags, () -> new NamedReader("mimex-block-flags.txt",
                "ulocate", "true"::equalsIgnoreCase).createFromResource());
    }

    public Set<String> getConditions() {
        return cacheInstance(conditions, () -> new NamedReader("mimex-conditions.txt").createFromResource());
    }

    public Set<String> getCutsceneActions() {
        return cacheInstance(cutsceneActions, () -> new NamedReader("mimex-cutscene-actions.txt").createFromResource());
    }

    public Set<String> getEffects() {
        return cacheInstance(effects, () -> new NamedReader("mimex-effects.txt").createFromResource());
    }

    public Set<String> getFetchTypes() {
        return cacheInstance(fetchTypes, () -> new NamedReader("mimex-fetch-types.txt").createFromResource());
    }

    public Set<String> getGraphicsTypes() {
        return cacheInstance(graphicsTypes, () -> new NamedReader("mimex-graphics-types.txt").createFromResource());
    }

    public Set<String> getLAccessNames() {
        return cacheInstance(lAccessNames, () -> getLAccessMap().values().stream()
                .filter(LAccess::privileged)
                .map(LAccess::name)
                .collect(Collectors.toCollection(LinkedHashSet::new)));
    }

    public Set<String> getLAccessControllableNames() {
        return cacheInstance(lAccessControllable, () -> getLAccessMap().values().stream()
                .filter(LAccess::control)
                .map(LAccess::name)
                .collect(Collectors.toCollection(LinkedHashSet::new)));
    }

    public Set<String> getLAccessSettableNames() {
        return cacheInstance(lAccessSettable, () -> getLAccessMap().values().stream()
                .filter(LAccess::setprop)
                .map(LAccess::name)
                .collect(Collectors.toCollection(LinkedHashSet::new)));
    }

    public Set<String> getLocateTypes() {
        return cacheInstance(locateTypes, () -> new NamedReader("mimex-locate.txt").createFromResource());
    }

    public Set<String> getLogicRules() {
        return cacheInstance(logicRules, () -> new NamedReader("mimex-logic-rules.txt").createFromResource());
    }

    public Set<String> getLookableContents() {
        return cacheInstance(lookableContents, () -> new NamedReader("mimex-contents.txt",
                "lookup", "true"::equalsIgnoreCase).createFromResource());
    }

    public Set<String> getMarkerControls() {
        return cacheInstance(markerControls, () -> new NamedReader("mimex-marker-control.txt").createFromResource());
    }

    public Set<String> getMarkerTypes() {
        return cacheInstance(markerTypes, () -> new NamedReader("mimex-markers.txt").createFromResource());
    }

    public Set<String> getMessageTypes() {
        return cacheInstance(messageTypes, () -> new NamedReader("mimex-message-types.txt").createFromResource());
    }

    public Set<String> getOperations() {
        return cacheInstance(operations, () -> new NamedReader("mimex-operations.txt").createFromResource());
    }

    public Set<String> getQueryTypes() {
        return cacheInstance(queryTypes, () -> new NamedReader("mimex-query-types.txt",
                "queryable", "true"::equalsIgnoreCase).createFromResource());
    }

    public Set<String> getQueryShapes() {
        return cacheInstance(queryShapes, () -> new NamedReader("mimex-query-shapes.txt").createFromResource());
    }

    public Set<String> getRadarSorts() {
        return cacheInstance(radarSorts, () -> new NamedReader("mimex-radar-sorts.txt").createFromResource());
    }

    public Set<String> getRadarTargets() {
        return cacheInstance(radarTargets, () -> new NamedReader("mimex-radar-targets.txt").createFromResource());
    }

    public Set<String> getSoundNames() {
        return cacheInstance(soundNames, () -> new NamedReader("mimex-sounds.txt", s -> "@sfx-" + s).createFromResource());
    }

    public Set<String> getStatusEffects() {
        return cacheInstance(statusEffects, () -> new NamedReader("mimex-status-effects.txt").createFromResource());
    }

    public Set<String> getStatusEffectVars() {
        return cacheInstance(statusEffectVars, () -> new NamedReader("mimex-status-effects.txt", s -> "@status-" + s).createFromResource());
    }

    public Set<String> getTileLayers() {
        return cacheInstance(tileLayers, () -> new NamedReader("mimex-layers.txt").createFromResource());
    }

    public Set<String> getTileLayersSettable() {
        return cacheInstance(tileLayersSettable, () -> new NamedReader("mimex-layers.txt",
                "setblock", "true"::equalsIgnoreCase).createFromResource());
    }

    public Set<String> getUnitControls() {
        return cacheInstance(unitControls, () -> new NamedReader("mimex-unit-control.txt").createFromResource());
    }

    public Set<String> getUnitTypes() {
        return getUnitMap().keySet();
    }

    public Set<String> getWeathers() {
        return getWeatherMap().keySet();
    }
    //</editor-fold>

    //<editor-fold desc="All content">
    public @Nullable MindustryContent getNamedContent(String name) {
        return getAllConstants().get(name);
    }

    public @Nullable Map<Integer, ? extends MindustryContent> getLookupMap(String type) {
        return switch (type) {
            case "block" -> getBlockLogicIdMap();
            case "item" -> getItemLogicIdMap();
            case "liquid" -> getLiquidLogicIdMap();
            case "team" -> getTeamLogicIdMap();
            case "unit" -> getUnitLogicIdMap();
            default -> null;
        };
    }

    public @Nullable MindustryContent getNamedContent(ContentType type, String name) {
        name = "@" + name;
        return switch (type) {
            case BLOCK -> getBlockByName(name);
            case ITEM -> getItemByName(name);
            case LIQUID -> getLiquidByName(name);
            case UNIT -> getUnitByName(name);
            case UNIT_COMMAND -> getUnitCommandByName(name);
            default -> null;
        };
    }

    public @Nullable MindustryContent getNamedContentById(@Nullable ContentType type, int id) {
        return switch (type) {
            case BLOCK -> getBlockById(id);
            case ITEM -> getItemById(id);
            case LIQUID -> getLiquidById(id);
            case TEAM -> getTeamById(id);
            case UNIT -> getUnitById(id);
            case UNIT_COMMAND -> getUnitCommandById(id);
            case null, default -> null;
        };
    }

    public @Nullable MindustryContent getNamedContentByLogicId(@Nullable ContentType type, int id) {
        return switch (type) {
            case BLOCK -> getBlockByLogicId(id);
            case ITEM -> getItemByLogicId(id);
            case LIQUID -> getLiquidByLogicId(id);
            case TEAM -> getTeamByLogicId(id);
            case UNIT -> getUnitByLogicId(id);
            case null, default -> null;
        };
    }
    //</editor-fold>

    //<editor-fold desc="Block types">
    public int getBlockCount() {
        return getBlockLogicIdMap().size();
    }

    public boolean isBlockNameValid(String name) {
        return getBlockMap().containsKey(name);
    }

    public BlockType getExistingBlock(String name) {
        return Objects.requireNonNull(getBlockMap().get(name));
    }

    public @Nullable BlockType getBlockByName(@Nullable String name) {
        return getBlockMap().get(name);
    }

    public @Nullable BlockType getBlockById(int id) {
        return getBlockIdMap().get(id);
    }

    public @Nullable BlockType getBlockByLogicId(int id) {
        return getBlockLogicIdMap().get(id);
    }

    public Collection<BlockType> getAllBlocks() {
        return getBlockMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="Colors">
    public boolean isValidColorName(String name) {
        return getNamedColors().containsKey(name);
    }

    public @Nullable NamedColor getColorByName(String name) {
        return getNamedColors().get(name);
    }
    //</editor-fold>

    //<editor-fold desc="Items">
    public int getItemCount() {
        return getItemLogicIdMap().size();
    }

    public @Nullable Item getItemByName(String name) {
        return getItemMap().get(name);
    }

    public @Nullable Item getItemById(int id) {
        return getItemIdMap().get(id);
    }

    public @Nullable Item getItemByLogicId(int id) {
        return getItemLogicIdMap().get(id);
    }

    public Set<String> getItemNames() {
        return getItemMap().keySet();
    }

    public Collection<Item> getAllItems() {
        return getItemMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="Liquids">
    public int getLiquidCount() {
        return getLiquidLogicIdMap().size();
    }

    public @Nullable Liquid getLiquidByName(String name) {
        return getLiquidMap().get(name);
    }

    public @Nullable Liquid getLiquidById(int id) {
        return getLiquidIdMap().get(id);
    }

    public @Nullable Liquid getLiquidByLogicId(int id) {
        return getLiquidLogicIdMap().get(id);
    }

    public Collection<Liquid> getAllLiquids() {
        return getLiquidMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="Logic statements">
    public int getLogicStatementCount() {
        return getLogicStatementMap().size();
    }

    public Optional<LogicStatement> getLogicStatementByOpcode(String opcode) {
        return Optional.ofNullable(getLogicStatementMap().get(opcode));
    }

    public Collection<LogicStatement> getAllLogicStatements() {
        return getLogicStatementMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="Teams">
    public int getTeamCount() {
        return getTeamLogicIdMap().size();
    }

    public @Nullable Team getTeamByName(String name) {
        return getTeamMap().get(name);
    }

    public @Nullable Team getTeamById(int id) {
        return getTeamIdMap().get(id);
    }

    public @Nullable Team getTeamByLogicId(int id) {
        return getTeamLogicIdMap().get(id);
    }

    public Collection<Team> getAllTeams() {
        return getTeamMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="Units">
    public int getUnitCount() {
        return getUnitLogicIdMap().size();
    }

    public @Nullable Unit getUnitByName(String name) {
        return getUnitMap().get(name);
    }

    public @Nullable Unit getUnitById(int id) {
        return getUnitIdMap().get(id);
    }

    public @Nullable Unit getUnitByLogicId(int id) {
        return getUnitLogicIdMap().get(id);
    }

    public Collection<Unit> getAllUnits() {
        return getUnitMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="UnitCommands">
    public @Nullable UnitCommand getUnitCommandByName(String name) {
        return getUnitCommandMap().get(name);
    }

    public @Nullable UnitCommand getUnitCommandById(int id) {
        return getUnitCommandIdMap().get(id);
    }
    //</editor-fold>

    //<editor-fold desc="Vars">
    public boolean isValidBuiltIn(String name) {
        return getLVarMap().containsKey(name);
    }

    public Collection<LVariable> getAllLVars() {
        return getLVarMap().values();
    }

    public @Nullable LVariable getLVar(String name) {
        return getLVarMap().get(name);
    }
    //</editor-fold>

    //<editor-fold desc="Weathers">
    public Collection<Weather> getAllWeathers() {
        return getWeatherMap().values();
    }
    //</editor-fold>

    //<editor-fold desc="Metadata loading">
    private abstract class AbstractReader {
        protected final String resourceName;
        protected final List<String> lines;
        protected final List<String> header;

        protected abstract void parseHeader();

        protected AbstractReader(String resource) {
            this.resourceName = MIMEX_DATA + processorVersion.mimexVersion + "/" + resource;

            try (InputStream input = MindustryMetadata.class.getResourceAsStream(resourceName)) {
                if (input == null) {
                    lines = List.of();
                    header = List.of();
                } else {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(input));
                    lines = reader.lines()
                            .filter(l -> !l.startsWith("//") && !l.isBlank())
                            .toList();
                    header = List.of(lines.getFirst().split(";"));
                    parseHeader();
                }
            } catch (IOException e) {
                throw new RuntimeException("Cannot read resource " + resourceName, e);
            } catch (Exception e) {
                throw new RuntimeException("Error parsing file " + resourceName, e);
            }
        }

        protected int findColumn(String columnName) {
            int index = header.indexOf(columnName);
            if (index < 0 && !header.isEmpty()) {
                throw new IllegalStateException("Cannot locate column " + columnName + " in " + lines.getFirst());
            }
            return index;
        }

        protected int findColumn(String... columnNames) {
            for (String columnName : columnNames) {
                int index = header.indexOf(columnName);
                if (index >= 0) return index;
            }
            throw new IllegalStateException("Cannot locate any of the columns " + Arrays.toString(columnNames) + " in " + lines.getFirst());
        }
    }

    private abstract class AbstractContentReader<T> extends  AbstractReader {
        protected final int logicIdIndex;

        protected AbstractContentReader(String resource) {
            super(resource);
            logicIdIndex = header.indexOf("logicId");
        }

        protected abstract @Nullable T create(String[] columns);

        protected abstract String mappingName(T object);

        protected List<T> createUnregistered() {
            return List.of();
        }

        protected int parseLogicId(String[] columns) {
            if (logicIdIndex < 0) return -1;
            return Integer.parseInt(columns[logicIdIndex]);
        }

        public Map<String, T> createFromResource() {
            try {
                ArrayList<@Nullable T> list = new ArrayList<>();
                for (int i = 1; i < lines.size(); i++) {
                    String[] columns = lines.get(i).split(";", -1);
                    list.add(create(columns));
                }
                Map<String, T> result = list.stream().filter(Objects::nonNull).collect(Collectors.toMap(this::mappingName,
                        t -> t, (a, _) -> a, LinkedHashMap::new));
                createUnregistered().forEach(t -> result.putIfAbsent(mappingName(t), t));

                return Collections.unmodifiableMap(result);
            } catch (Exception e) {
                throw new RuntimeException("Error parsing file " + resourceName, e);
            }
        }
    }

    private abstract class AbstractNamedContentReader<T extends NamedContent> extends  AbstractContentReader<T> {
        protected AbstractNamedContentReader(String resource) {
            super(resource);
        }

        @Override
        protected String mappingName(T object) {
            return object.name();
        }
    }

    private class SimpleReader<T extends MindustryContent> extends AbstractNamedContentReader<T> {
        private interface ItemConstructor<T extends MindustryContent> {
            T construct(String contentName, String name, int id, int logicId);
        }

        private final SimpleReader.ItemConstructor<T> itemConstructor;
        private int name, id;

        public SimpleReader(String resource, SimpleReader.ItemConstructor<T> itemConstructor) {
            super(resource);
            this.itemConstructor = itemConstructor;
        }

        @Override
        protected void parseHeader() {
            name = findColumn("name");
            id = findColumn("id");
        }

        @Override
        protected T create(String[] columns) {
            return itemConstructor.construct(
                    columns[name],
                    "@" + columns[name],
                    Integer.parseInt(columns[id]),
                    parseLogicId(columns));
        }
    }

    private class BlockTypeReader extends AbstractNamedContentReader<BlockType> {
        private int name, id, visibility, implementation, legacy, size, hasPower, configurable, category, range, maxNodes,
                rotate, unitPlans, memoryCapacity, iptDefault, iptLimit, instructionScale;

        public BlockTypeReader(String resource) {
            super(resource);
        }

        @Override
        protected void parseHeader() {
            name = findColumn("name");
            id = findColumn("id");
            visibility = findColumn("visibility");
            implementation = findColumn("subclass");
            legacy = findColumn("legacy");
            size = findColumn("size");
            hasPower = findColumn("hasPower");
            configurable = findColumn("configurable");
            category = findColumn("category");
            maxNodes = findColumn("maxNodes");
            range = findColumn("range");
            rotate = findColumn("rotate");
            unitPlans = findColumn("unitPlans");
            memoryCapacity = findColumn("memoryCapacity");
            iptDefault = findColumn("iptDefault");
            iptLimit = findColumn("iptLimit");
            instructionScale = findColumn("instructionScale");
        }

        @Override
        protected BlockType create(String[] columns) {
            return new BlockType(
                    columns[name],
                    "@" + columns[name],
                    Integer.parseInt(columns[id]),
                    parseLogicId(columns),
                    columns[visibility],
                    columns[implementation].toUpperCase(),
                    Boolean.parseBoolean(columns[legacy]),
                    Integer.parseInt(columns[size]),
                    Boolean.parseBoolean(columns[hasPower]),
                    Boolean.parseBoolean(columns[configurable]),
                    (columns[category]),
                    Float.parseFloat(columns[range]),
                    Integer.parseInt(columns[maxNodes]),
                    Boolean.parseBoolean(columns[rotate]),
                    parseUnitPlans(columns[unitPlans]),
                    Integer.parseInt(columns[memoryCapacity]),
                    Integer.parseInt(columns[iptDefault]),
                    Integer.parseInt(columns[iptLimit]),
                    Integer.parseInt(columns[instructionScale])
            );
        }

        private List<String> parseUnitPlans(String unitPlans) {
            return unitPlans.isBlank() ? List.of() : Stream.of(unitPlans.split("\\|")).map("@"::concat).toList();
        }
    }

    private class NamedColorReader extends AbstractNamedContentReader<NamedColor> {
        private int name, rgba;

        public NamedColorReader(String resource) {
            super(resource);
        }

        @Override
        protected void parseHeader() {
            name = findColumn("name");
            rgba = findColumn("rgba");
        }

        @Override
        protected NamedColor create(String[] columns) {
            return new NamedColor(
                    columns[name],
                    Color.parseColor(columns[rgba]));
        }
    }

    private class LAccessReader extends AbstractNamedContentReader<LAccess> {
        private int name, sensor, privileged, control, setprop, parameters;

        public LAccessReader(String resource) {
            super(resource);
        }

        @Override
        protected void parseHeader() {
            name = findColumn("name");
            sensor = findColumn("sensor");
            privileged = findColumn("privileged", "sensor");
            control = findColumn("control");
            setprop = findColumn("setprop");
            parameters = findColumn("parameters");
        }

        @Override
        protected LAccess create(String[] columns) {
            return new LAccess(
                    columns[name],
                    "@" + columns[name],
                    Boolean.parseBoolean(columns[sensor]),
                    Boolean.parseBoolean(columns[privileged]),
                    Boolean.parseBoolean(columns[control]),
                    Boolean.parseBoolean(columns[setprop]),
                    columns[parameters]);
        }
    }

    private class LVarReader extends AbstractNamedContentReader<LVariable> {
        private int name, global, isobj, constant, numval, isNull, privileged;

        public LVarReader(String resource) {
            super(resource);
        }

        @Override
        protected List<LVariable> createUnregistered() {
            return List.of(
                    new LVariable("links", "@links", false, false, false, 0.0, true, false, true),
                    new LVariable("mapw", "@mapw", false, false, false, 0.0, true, false, true),
                    new LVariable("maph", "@maph", false, false, false, 0.0, true, false, true),
                    new LVariable("wait", "@wait", false, false, false, 0.0, true, true, true),
                    new LVariable("thisx", "@thisx", false, false, false, 0.0, true, false, true),
                    new LVariable("thisy", "@thisy", false, false, false, 0.0, true, false, true)
            );
        }

        @Override
        protected void parseHeader() {
            name = findColumn("name");
            global = findColumn("global");
            isobj = findColumn("isobj");
            constant = findColumn("constant");
            numval = findColumn("numval");
            isNull = findColumn("isnull");
            privileged = findColumn("privileged");
        }

        @Override
        protected @Nullable LVariable create(String[] columns) {
            String name = columns[this.name];
            return new LVariable(
                    name.startsWith("@") ? name.substring(1) : "",
                    name,
                    "global".equals(columns[global]),
                    Boolean.parseBoolean(columns[isobj]),
                    Boolean.parseBoolean(columns[constant]),
                    Double.parseDouble(columns[numval]),
                    Boolean.parseBoolean(columns[isNull]),
                    Boolean.parseBoolean(columns[privileged]),
                    false);
        }
    }

    private class LogicStatementReader extends AbstractContentReader<LogicStatement> {
        private int opcode, arguments, argumentTypes, argumentNames, name, typeName, hidden, privileged, nonPrivileged,
                hint, categoryName, categoryColor, categoryDescription;

        public LogicStatementReader(String resource) {
            super(resource);
        }

        @Override
        protected void parseHeader() {
            opcode = findColumn("opcode");
            arguments = findColumn("arguments");
            argumentTypes = findColumn("argumentTypes");
            argumentNames = findColumn("argumentNames");
            name = findColumn("name");
            typeName = findColumn("typeName");
            hidden = findColumn("hidden");
            privileged = findColumn("privileged");
            nonPrivileged = findColumn("nonPrivileged");
            hint = findColumn("hint");
            categoryName = findColumn("categoryName");
            categoryColor = findColumn("categoryColor");
            categoryDescription = findColumn("categoryDescription");
        }

        @Override
        protected LogicStatement create(String[] columns) {
            return new LogicStatement(
                    columns[opcode],
                    splitSpaces(columns[arguments]),
                    splitSpaces(columns[argumentTypes]),
                    splitSpaces(columns[argumentNames]),
                    columns[name],
                    columns[typeName],
                    Boolean.parseBoolean(columns[hidden]),
                    Boolean.parseBoolean(columns[privileged]),
                    Boolean.parseBoolean(columns[nonPrivileged]),
                    decode(columns[hint]),
                    columns[categoryName],
                    Color.parseColor(columns[categoryColor]),
                    decode(columns[categoryDescription]));
        }

        @Override
        protected String mappingName(LogicStatement object) {
            return object.opcode();
        }

        private String decode(String encoded) {
            return URLDecoder.decode(encoded, StandardCharsets.UTF_8);
        }
    }

    private List<String> splitSpaces(String values) {
        return values.isBlank() ? List.of() : List.of(values.split(" +"));
    }

    private class NamedReader extends AbstractReader {
        private final int filterColumn;
        private final Predicate<String> filter;
        private final Function<String, String> decorator;
        private int name;

        public NamedReader(String resource) {
            super(resource);
            filterColumn = 0;
            filter = _ -> true;
            decorator = s -> s;
        }

        public NamedReader(String resource, String filterColumn, Predicate<String> filter) {
            super(resource);
            this.filterColumn = header.indexOf(filterColumn);
            this.filter = filter;
            this.decorator = s -> s;
            if (this.filterColumn < 0 && !header.isEmpty()) {
                throw new IllegalArgumentException("Cannot find column " + filterColumn + " in " + lines.getFirst());
            }
        }

        public NamedReader(String resource, Function<String, String> decorator) {
            super(resource);
            this.filterColumn = 0;
            this.filter = _ -> true;
            this.decorator = decorator;
        }

        protected void parseHeader() {
            name = findColumn("name");
        }

        protected boolean matches(String[] columns) {
            return filter.test(columns[filterColumn]);
        }

        public Set<String> createFromResource() {
            try {
                Set<String> set = lines.stream().skip(1)
                        .map(l -> l.split(";", -1))
                        .filter(this::matches)
                        .map(columns -> decorator.apply(columns[name]))
                        .collect(Collectors.toCollection(LinkedHashSet::new));
                return Collections.unmodifiableSet(set);
            } catch (Exception e) {
                throw new RuntimeException("Error parsing file " + resourceName, e);
            }
        }
    }
    //</editor-fold>
}
