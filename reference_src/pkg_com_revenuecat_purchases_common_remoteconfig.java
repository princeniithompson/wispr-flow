// Package bundle: com.revenuecat.purchases.common.remoteconfig (84 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigItemSerializer
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class ConfigItemSerializer {
    private static final String BLOB_REF_KEY = "blob_ref";
    public static final ConfigItemSerializer INSTANCE = null;
    private static final String PREFETCH_KEY = "prefetch";
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new ConfigItemSerializer();
        INSTANCE = new ConfigItemSerializer(..);
        c.Companion.serializer();
        JsonObject$Companion.serializer(..).getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private ConfigItemSerializer() {
        new Object();
        return;
    }

    public RemoteConfiguration$ConfigItem deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(this)) goto L_b;
      L_b:
      L_c:
        if (if-eqz(0)) goto L_b7;
        0.k();
        if (if-eqz(0)) goto L_1a;
      L_1a:
      L_1b:
        if (if-eqz(0)) goto L_9e;
        0.get("blob_ref");
        if (if-eqz(v2)) goto L_2a;
      L_2a:
      L_2b:
        if (if-eqz(0)) goto L_3c;
        0.b();
        if (if-eqz(d.b(..))) goto L_34;
      L_34:
      L_35:
        if (if-eqz(0)) goto L_3c;
        0.a();
      L_3c:
      L_3d:
        0.get("prefetch");
        if (if-eqz(v4)) goto L_4a;
      L_4a:
        if (if-eqz(c.get(..))) goto L_57;
        vv2.e(c.get(..));
        if (if-eqz(vv2.e(..))) goto L_57;
        Boolean.booleanValue();
      L_57:
      L_58:
        new LinkedHashMap();
        d.entrySet();
        Map.entrySet(..).iterator();
      L_67:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_91;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), "blob_ref");
        if (if-nez(Intrinsics.c(..))) goto L_67;
        Intrinsics.c(Map$Entry.getKey(..), "prefetch");
        if (if-nez(Intrinsics.c(..))) goto L_67;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_91:
        new Object();
        d = new LinkedHashMap(..);
        new RemoteConfiguration$ConfigItem(0, 0, new Object(..));
        return new RemoteConfiguration$ConfigItem(..);
      L_9e:
        new StringBuilder("ConfigItem must be a JSON object, but was: ");
        new StringBuilder(..).append(new Object(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
      L_b7:
        new IllegalArgumentException("ConfigItem can only be deserialized from JSON.");
        throw new IllegalArgumentException(..);
    }

    public Object deserialize(Decoder p0) {
        ConfigItemSerializer.deserialize(p0);
        return ConfigItemSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ConfigItemSerializer.descriptor;
    }

    public void serialize(Encoder p0, RemoteConfiguration$ConfigItem p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(this)) goto L_d;
      L_d:
      L_e:
        if (if-eqz(0)) goto L_4e;
        new MapBuilder();
        p1.getMetadata();
        new MapBuilder(..).putAll(RemoteConfiguration$ConfigItem.getMetadata(..));
        p1.getBlobRef();
        if (if-eqz(RemoteConfiguration$ConfigItem.getBlobRef(..))) goto L_2e;
        vv2.c(RemoteConfiguration$ConfigItem.getBlobRef(..));
        new MapBuilder(..).put("blob_ref", vv2.c(..));
      L_2e:
        p1.getPrefetch();
        if (if-eqz(RemoteConfiguration$ConfigItem.getPrefetch(..))) goto L_3f;
        vv2.a(Boolean.TRUE);
        new MapBuilder(..).put("prefetch", vv2.a(..));
      L_3f:
        new MapBuilder(..).b();
        new Object();
        d = MapBuilder.b(..);
        0.p(new Object(..));
        return;
      L_4e:
        new IllegalArgumentException("ConfigItem can only be serialized to JSON.");
        throw new IllegalArgumentException(..);
    }

    public void serialize(Encoder p0, Object p1) {
        ConfigItemSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigTopic
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class ConfigTopic {
    private static final ConfigTopic$Companion Companion = null;
    private static final int HEX_BYTE_MASK = 255;
    private final y63 contentHash$delegate;
    private final Map items;

    static <clinit>() {
        new ConfigTopic$Companion(0);
        Companion = new ConfigTopic$Companion(..);
        return;
    }

    public ConfigTopic(Map p0) {
        p0.getClass();
        new Object();
        items = p0;
        new ConfigTopic$contentHash$2(new Object(..));
        a.b(new ConfigTopic$contentHash$2(..));
        contentHash$delegate = a.b(..);
        return;
    }

    public static final ConfigTopic$Companion access$getCompanion$p() {
        return ConfigTopic.Companion;
    }

    public static ConfigTopic copy$default(ConfigTopic p0, Map p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(items);
        return ConfigTopic.copy(..);
    }

    public void clear() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final Map component1() {
        return items;
    }

    public RemoteConfiguration$ConfigItem compute(String p0, BiFunction p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object compute(Object p0, BiFunction p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public RemoteConfiguration$ConfigItem computeIfAbsent(String p0, Function p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object computeIfAbsent(Object p0, Function p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public RemoteConfiguration$ConfigItem computeIfPresent(String p0, BiFunction p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object computeIfPresent(Object p0, BiFunction p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final boolean containsKey(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.containsKey(p0);
        return ConfigTopic.containsKey(..);
    }

    public boolean containsKey(String p0) {
        p0.getClass();
        items.containsKey(p0);
        return Map.containsKey(..);
    }

    public boolean containsValue(RemoteConfiguration$ConfigItem p0) {
        p0.getClass();
        items.containsValue(p0);
        return Map.containsValue(..);
    }

    public final boolean containsValue(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.containsValue(p0);
        return ConfigTopic.containsValue(..);
    }

    public final ConfigTopic copy(Map p0) {
        p0.getClass();
        new ConfigTopic(p0);
        return new ConfigTopic(..);
    }

    public final Set entrySet() {
        ConfigTopic.getEntries();
        return ConfigTopic.getEntries(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(items, items);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final RemoteConfiguration$ConfigItem get(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.get(p0);
        return ConfigTopic.get(..);
    }

    public RemoteConfiguration$ConfigItem get(String p0) {
        p0.getClass();
        items.get(p0);
        return Map.get(..);
    }

    public final Object get(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.get(p0);
        return ConfigTopic.get(..);
    }

    public final String getContentHash() {
        contentHash$delegate.getValue();
        return y63.getValue(..);
    }

    public Set getEntries() {
        items.entrySet();
        return Map.entrySet(..);
    }

    public final Map getItems() {
        return items;
    }

    public Set getKeys() {
        items.keySet();
        return Map.keySet(..);
    }

    public int getSize() {
        items.size();
        return Map.size(..);
    }

    public Collection getValues() {
        items.values();
        return Map.values(..);
    }

    public int hashCode() {
        items.hashCode();
        return Object.hashCode(..);
    }

    public boolean isEmpty() {
        items.isEmpty();
        return Map.isEmpty(..);
    }

    public final Set keySet() {
        ConfigTopic.getKeys();
        return ConfigTopic.getKeys(..);
    }

    public RemoteConfiguration$ConfigItem merge(String p0, RemoteConfiguration$ConfigItem p1, BiFunction p2) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object merge(Object p0, Object p1, BiFunction p2) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public RemoteConfiguration$ConfigItem put(String p0, RemoteConfiguration$ConfigItem p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object put(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void putAll(Map p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public RemoteConfiguration$ConfigItem putIfAbsent(String p0, RemoteConfiguration$ConfigItem p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object putIfAbsent(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public RemoteConfiguration$ConfigItem remove(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object remove(Object p0) {
        ConfigTopic.remove(p0);
        return ConfigTopic.remove(..);
    }

    public boolean remove(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public RemoteConfiguration$ConfigItem replace(String p0, RemoteConfiguration$ConfigItem p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object replace(Object p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean replace(Object p0, Object p1, Object p2) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean replace(String p0, RemoteConfiguration$ConfigItem p1, RemoteConfiguration$ConfigItem p2) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void replaceAll(BiFunction p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final int size() {
        ConfigTopic.getSize();
        return ConfigTopic.getSize(..);
    }

    public String toString() {
        new StringBuilder("ConfigTopic(items=");
        xp5.o(new StringBuilder(..), items, 41);
        return xp5.o(..);
    }

    public final Collection values() {
        ConfigTopic.getValues();
        return ConfigTopic.getValues(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigTopicSerializer
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class ConfigTopicSerializer {
    public static final ConfigTopicSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new ConfigTopicSerializer();
        INSTANCE = new ConfigTopicSerializer(..);
        RemoteConfigurationKt.access$getConfigItemMapSerializer$p();
        kh5.getDescriptor();
        descriptor = kh5.getDescriptor(..);
        return;
    }

    private ConfigTopicSerializer() {
        new Object();
        return;
    }

    public ConfigTopic deserialize(Decoder p0) {
        p0.getClass();
        RemoteConfigurationKt.access$getConfigItemMapSerializer$p();
        KSerializer.deserialize(p0);
        new ConfigTopic(KSerializer.deserialize(..));
        return new ConfigTopic(..);
    }

    public Object deserialize(Decoder p0) {
        ConfigTopicSerializer.deserialize(p0);
        return ConfigTopicSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ConfigTopicSerializer.descriptor;
    }

    public void serialize(Encoder p0, ConfigTopic p1) {
        p0.getClass();
        p1.getClass();
        RemoteConfigurationKt.access$getConfigItemMapSerializer$p();
        p1.getItems();
        kh5.serialize(p0, ConfigTopic.getItems(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ConfigTopicSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.DefaultRemoteConfigSourceProvider
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class DefaultRemoteConfigSourceProvider {
    private static final long API_FAILOVER_RESTART_INTERVAL = 0L;
    private static final String API_ITEM = "api";
    private static final String BLOB_ITEM = "blob";
    private static final DefaultRemoteConfigSourceProvider$Companion Companion = null;
    private static final List DEFAULT_API_SOURCES = null;
    private static final String PRIORITY_KEY = "priority";
    private static final String SOURCES_KEY = "sources";
    private static final String URL_FORMAT_KEY = "url_format";
    private static final String URL_KEY = "url";
    private static final String WEIGHT_KEY = "weight";
    private SourceFailover api;
    private Long apiFailoverStartedAtMs;
    private SourceFailover blob;
    private String builtHash;
    private final DateProvider dateProvider;
    private final Object lock;
    private final Random random;
    private final RemoteConfigTopicStore topicStore;

    static <clinit>() {
        new DefaultRemoteConfigSourceProvider$Companion(0);
        Companion = new DefaultRemoteConfigSourceProvider$Companion(..);
        dd0.k0(2, DurationUnit.A);
        API_FAILOVER_RESTART_INTERVAL = dd0.k0(..);
        new RemoteConfigSource("https://api.revenuecat.com/", 100000, 1);
        new RemoteConfigSource("https://api.rc-backup.com/", 100001, 1);
        b.j(RemoteConfigSource.<init>(..));
        DEFAULT_API_SOURCES = b.j(..);
        return;
    }

    public DefaultRemoteConfigSourceProvider(RemoteConfigTopicStore p0, Random p1, DateProvider p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        topicStore = p0;
        random = p1;
        dateProvider = p2;
        new Object();
        lock = new Object(..);
        DefaultRemoteConfigSourceProvider$Companion.sourcesFor(0, RemoteConfigSourceHandle$Purpose.API);
        DefaultRemoteConfigSourceProvider$Companion.dedupe(DefaultRemoteConfigSourceProvider$Companion.sourcesFor(..));
        new SourceFailover(RemoteConfigSourceHandle$Purpose.API, DefaultRemoteConfigSourceProvider$Companion.dedupe(..), p1, 0, 8, 0);
        api = new SourceFailover(..);
        DefaultRemoteConfigSourceProvider$Companion.sourcesFor(0, RemoteConfigSourceHandle$Purpose.BLOB);
        DefaultRemoteConfigSourceProvider$Companion.dedupe(DefaultRemoteConfigSourceProvider$Companion.sourcesFor(..));
        new SourceFailover(RemoteConfigSourceHandle$Purpose.BLOB, DefaultRemoteConfigSourceProvider$Companion.dedupe(..), p1, 0, 8, 0);
        blob = new SourceFailover(..);
        return;
    }

    public DefaultRemoteConfigSourceProvider(RemoteConfigTopicStore p0, Random p1, DateProvider p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_f;
        new DefaultDateProvider();
      L_f:
        new DefaultRemoteConfigSourceProvider(p0, Random.d, new DefaultDateProvider(..));
        return;
    }

    public static final DefaultRemoteConfigSourceProvider$Companion access$getCompanion$p() {
        return DefaultRemoteConfigSourceProvider.Companion;
    }

    public static final List access$getDEFAULT_API_SOURCES$cp() {
        return DefaultRemoteConfigSourceProvider.DEFAULT_API_SOURCES;
    }

    private final SourceFailover failoverFor(RemoteConfigSourceHandle$Purpose p0) {
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_16;
        if (if-ne(Enum.ordinal(..), 2)) goto L_11;
        return blob;
      L_11:
        ra0.d();
        return 0;
      L_16:
        return api;
    }

    private final void rebuild(ConfigTopic p0) {
        api.getCurrentToken();
        blob.getCurrentToken();
        Math.max(SourceFailover.getCurrentToken(..), SourceFailover.getCurrentToken(..));
        DefaultRemoteConfigSourceProvider$Companion.sourcesFor(p0, RemoteConfigSourceHandle$Purpose.API);
        DefaultRemoteConfigSourceProvider$Companion.dedupe(DefaultRemoteConfigSourceProvider$Companion.sourcesFor(..));
        new SourceFailover(RemoteConfigSourceHandle$Purpose.API, DefaultRemoteConfigSourceProvider$Companion.dedupe(..), random, Math.max(..));
        api = new SourceFailover(..);
        DefaultRemoteConfigSourceProvider$Companion.sourcesFor(p0, RemoteConfigSourceHandle$Purpose.BLOB);
        DefaultRemoteConfigSourceProvider$Companion.dedupe(DefaultRemoteConfigSourceProvider$Companion.sourcesFor(..));
        new SourceFailover(RemoteConfigSourceHandle$Purpose.BLOB, DefaultRemoteConfigSourceProvider$Companion.dedupe(..), random, Math.max(..));
        blob = new SourceFailover(..);
        if (if-eqz(p0)) goto L_42;
        p0.getContentHash();
      L_42:
      L_43:
        builtHash = 0;
        apiFailoverStartedAtMs = 0;
        return;
    }

    private final boolean rebuildIfChanged() {
        topicStore.topic(RemoteConfigTopic.Sources);
        if (if-eqz(RemoteConfigTopicStore.topic(..))) goto L_f;
        RemoteConfigTopicStore.topic(..).getContentHash();
      L_f:
      L_10:
        Intrinsics.c(0, builtHash);
        if (if-eqz(Intrinsics.c(..))) goto L_1a;
        return 0;
      L_1a:
        0.rebuild(RemoteConfigTopicStore.topic(..));
        return 1;
    }

    private final void restartAPIIfExpired() {
        if (if-eqz(apiFailoverStartedAtMs)) goto L_25;
        apiFailoverStartedAtMs.longValue();
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        xh1.e(DefaultRemoteConfigSourceProvider.API_FAILOVER_RESTART_INTERVAL, v1);
        if (if-ltz(xh1.e(..))) goto L_25;
        api.restart();
        apiFailoverStartedAtMs = 0;
      L_25:
        return;
    }

    public void clear() {
        DefaultRemoteConfigSourceProvider.rebuild(0);
        return;
        throw this;
    }

    public RemoteConfigSourceHandle getCurrent(RemoteConfigSourceHandle$Purpose p0) {
        p0.getClass();
        DefaultRemoteConfigSourceProvider.rebuildIfChanged();
        DefaultRemoteConfigSourceProvider.restartAPIIfExpired();
        DefaultRemoteConfigSourceProvider.failoverFor(p0);
        SourceFailover.getCurrent();
        return SourceFailover.getCurrent(..);
        throw SourceFailover.getCurrent(..);
    }

    public void reportUnhealthy(RemoteConfigSourceHandle p0) {
        p0.getClass();
        DefaultRemoteConfigSourceProvider.rebuildIfChanged();
        if (if-eqz(DefaultRemoteConfigSourceProvider.rebuildIfChanged(..))) goto L_e;
        return;
      L_e:
        DefaultRemoteConfigSourceProvider.restartAPIIfExpired();
        p0.getPurpose();
        DefaultRemoteConfigSourceProvider.failoverFor(RemoteConfigSourceHandle.getPurpose(..));
        SourceFailover.reportUnhealthy(p0);
        if (if-eqz(SourceFailover.reportUnhealthy(..))) goto L_3e;
        p0.getPurpose();
        if (if-ne(RemoteConfigSourceHandle.getPurpose(..), RemoteConfigSourceHandle$Purpose.API)) goto L_3e;
        if (if-nez(apiFailoverStartedAtMs)) goto L_3e;
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        Long.valueOf(Date.getTime(..), v2);
        apiFailoverStartedAtMs = Long.valueOf(..);
      L_3e:
        return;
      L_40:
        throw this;
    }

    public void restart(RemoteConfigSourceHandle$Purpose p0) {
        p0.getClass();
        DefaultRemoteConfigSourceProvider.rebuildIfChanged();
        if (if-nez(DefaultRemoteConfigSourceProvider.rebuildIfChanged(..))) goto L_1d;
        DefaultRemoteConfigSourceProvider.failoverFor(p0);
        SourceFailover.restart();
        if (if-ne(p0, RemoteConfigSourceHandle$Purpose.API)) goto L_1d;
        apiFailoverStartedAtMs = 0;
      L_1d:
        return;
      L_1f:
        throw this;
    }

    public boolean restartIfExhausted(RemoteConfigSourceHandle$Purpose p0) {
        p0.getClass();
        DefaultRemoteConfigSourceProvider.rebuildIfChanged();
        if (if-eqz(DefaultRemoteConfigSourceProvider.rebuildIfChanged(..))) goto L_f;
        return 1;
      L_f:
        DefaultRemoteConfigSourceProvider.restartAPIIfExpired();
        DefaultRemoteConfigSourceProvider.failoverFor(p0);
        SourceFailover.getCurrent();
        if (if-nez(SourceFailover.getCurrent(..))) goto L_29;
        SourceFailover.restart();
        if (if-ne(p0, RemoteConfigSourceHandle$Purpose.API)) goto L_2a;
        apiFailoverStartedAtMs = 0;
      L_29:
      L_2a:
        return 0;
      L_2c:
        throw this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.GenerationGuardedCache
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class GenerationGuardedCache {
    private int lastGeneration;
    private final Object lock;
    private Object value;

    public GenerationGuardedCache() {
        new Object();
        new Object();
        lock = new Object(..);
        lastGeneration = -1;
        return;
    }

    public final Object getCached() {
        return value;
    }

    public final void invalidate(int p0) {
        if (if-lt(p0, lastGeneration)) goto L_f;
        lastGeneration = p0;
        value = 0;
      L_f:
        return;
      L_11:
        throw this;
    }

    public final boolean isAtOrAbove(int p0) {
        if (if-lt(lastGeneration, p0)) goto L_9;
      L_9:
      L_a:
        return 0;
        throw 0;
    }

    public final boolean isCurrent(int p0) {
        if (if-lt(p0, lastGeneration)) goto L_9;
      L_9:
      L_a:
        return 0;
        throw 0;
    }

    public final boolean isWarm() {
        if (if-eqz(value)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final boolean isWarmAtOrAbove(int p0) {
        if (if-lt(lastGeneration, p0)) goto L_f;
        if (if-eqz(value)) goto L_f;
      L_f:
      L_10:
        return 0;
      L_12:
        throw 0;
    }

    public final void store(int p0, Object p1) {
        p1.getClass();
        if (if-lt(p0, lastGeneration)) goto L_11;
        lastGeneration = p0;
        value = p1;
      L_11:
        return;
      L_13:
        throw this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.PersistedRemoteConfigurationState
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class PersistedRemoteConfigurationState {
    private static final KSerializer[] $childSerializers;
    public static final PersistedRemoteConfigurationState$Companion Companion;
    private final List activeTopics;
    private final String domain;
    private final Long lastRefreshTime;
    private final String manifest;
    private final List prefetchBlobs;
    private final Map topics;

    static <clinit>() {
        new PersistedRemoteConfigurationState$Companion(0);
        Companion = new PersistedRemoteConfigurationState$Companion(..);
        new ep(bw5.a, 0);
        new ep(bw5.a, 0);
        new kb2(bw5.a, ConfigTopicSerializer.INSTANCE, 1);
        $childSerializers = 6;
        return;
    }

    public PersistedRemoteConfigurationState(int p0, String p1, String p2, List p3, List p4, Map p5, Long p6, ih5 p7) {
        if (if-ne(3, p7)) goto L_3a;
        new Object();
        domain = p1;
        manifest = p2;
        if (if-nez(p1)) goto L_16;
        activeTopics = EmptyList.d;
      L_16:
        activeTopics = p3;
      L_18:
        if (if-nez(EmptyList.d)) goto L_21;
        prefetchBlobs = EmptyList.d;
      L_21:
        prefetchBlobs = p4;
      L_23:
        if (if-nez(EmptyList.d)) goto L_2e;
        c.c();
        topics = c.c(..);
      L_2e:
        topics = p5;
      L_30:
        if (if-nez(p0)) goto L_37;
        lastRefreshTime = 0;
        return;
      L_37:
        lastRefreshTime = p6;
        return;
      L_3a:
        PersistedRemoteConfigurationState$$serializer.getDescriptor();
        de4.H(p0, 3, PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        throw 0;
    }

    public PersistedRemoteConfigurationState(String p0, String p1, List p2, List p3, Map p4, Long p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        domain = p0;
        manifest = p1;
        activeTopics = p2;
        prefetchBlobs = p3;
        topics = p4;
        lastRefreshTime = p5;
        return;
    }

    public PersistedRemoteConfigurationState(String p0, String p1, List p2, List p3, Map p4, Long p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(EmptyList.d)) goto L_d;
      L_d:
        if (if-eqz(EmptyList.d)) goto L_16;
        c.c();
      L_16:
        if (if-eqz(EmptyList.d)) goto L_1c;
      L_1c:
        new PersistedRemoteConfigurationState(p0, p1, EmptyList.d, EmptyList.d, c.c(..), 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PersistedRemoteConfigurationState.$childSerializers;
    }

    public static PersistedRemoteConfigurationState copy$default(PersistedRemoteConfigurationState p0, String p1, String p2, List p3, List p4, Map p5, Long p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(domain, manifest, activeTopics, prefetchBlobs, topics, lastRefreshTime);
        return PersistedRemoteConfigurationState.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(PersistedRemoteConfigurationState p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, domain);
        p1.U(p2, 1, manifest);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_15;
      L_15:
        Intrinsics.c(activeTopics, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_29;
      L_1f:
        p1.V(p2, 2, EmptyList.d, activeTopics);
      L_29:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_30;
      L_30:
        Intrinsics.c(prefetchBlobs, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_44;
      L_3a:
        p1.V(p2, 3, EmptyList.d, prefetchBlobs);
      L_44:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4b;
      L_4b:
        c.c();
        Intrinsics.c(topics, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_61;
      L_57:
        p1.V(p2, 4, PersistedRemoteConfigurationState.$childSerializers, topics);
      L_61:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_68;
      L_68:
        if (if-eqz(lastRefreshTime)) goto L_74;
      L_6c:
        p1.A(p2, 5, uj3.a, lastRefreshTime);
      L_74:
        return;
    }

    public final String component1() {
        return domain;
    }

    public final String component2() {
        return manifest;
    }

    public final List component3() {
        return activeTopics;
    }

    public final List component4() {
        return prefetchBlobs;
    }

    public final Map component5() {
        return topics;
    }

    public final Long component6() {
        return lastRefreshTime;
    }

    public final PersistedRemoteConfigurationState copy(String p0, String p1, List p2, List p3, Map p4, Long p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new PersistedRemoteConfigurationState(p0, p1, p2, p3, p4, p5);
        return new PersistedRemoteConfigurationState(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(domain, domain);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(manifest, manifest);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(activeTopics, activeTopics);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(prefetchBlobs, prefetchBlobs);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(topics, topics);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(lastRefreshTime, lastRefreshTime);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final List getActiveTopics() {
        return activeTopics;
    }

    public final String getDomain() {
        return domain;
    }

    public final Long getLastRefreshTime() {
        return lastRefreshTime;
    }

    public final String getManifest() {
        return manifest;
    }

    public final List getPrefetchBlobs() {
        return prefetchBlobs;
    }

    public final Map getTopics() {
        return topics;
    }

    public int hashCode() {
        domain.hashCode();
        xp5.f(String.hashCode(..), manifest, 31);
        xp5.d(xp5.f(..), 31, activeTopics);
        xp5.d(xp5.d(..), 31, prefetchBlobs);
        xp5.h(topics, xp5.d(..), 31);
        if (if-nez(lastRefreshTime)) goto L_27;
      L_27:
        0.hashCode();
      L_2b:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("PersistedRemoteConfigurationState(domain=");
        new StringBuilder(..).append(domain);
        new StringBuilder(..).append(", manifest=");
        new StringBuilder(..).append(manifest);
        new StringBuilder(..).append(", activeTopics=");
        new StringBuilder(..).append(activeTopics);
        new StringBuilder(..).append(", prefetchBlobs=");
        new StringBuilder(..).append(prefetchBlobs);
        new StringBuilder(..).append(", topics=");
        new StringBuilder(..).append(topics);
        new StringBuilder(..).append(", lastRefreshTime=");
        new StringBuilder(..).append(lastRefreshTime);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigBlobFetcher {
    private static final RemoteConfigBlobFetcher$Companion Companion = null;
    private static final int MAX_CONCURRENT_DOWNLOADS = 4;
    private static final int QUEUE_INITIAL_CAPACITY = 11;
    private final RemoteConfigBlobStore blobStore;
    private final HashSet inFlight;
    private final Object lock;
    private final HashMap pending;
    private final PriorityQueue queue;
    private final CoroutineScope scope;
    private long seqCounter;
    private final Channel signal;
    private final RemoteConfigSourceProvider sourceProvider;
    private final HTTPTimeoutManager timeoutManager;
    private final UrlConnectionFactory urlConnectionFactory;

    static <clinit>() {
        new RemoteConfigBlobFetcher$Companion(0);
        Companion = new RemoteConfigBlobFetcher$Companion(..);
        return;
    }

    public RemoteConfigBlobFetcher(RemoteConfigBlobStore p0, RemoteConfigSourceProvider p1, HTTPTimeoutManager p2, UrlConnectionFactory p3, CoroutineScope p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        blobStore = p0;
        sourceProvider = p1;
        timeoutManager = p2;
        urlConnectionFactory = p3;
        scope = p4;
        new Object();
        lock = new Object(..);
        new HashMap();
        pending = new HashMap(..);
        new HashSet();
        inFlight = new HashSet(..);
        new RemoteConfigBlobFetcher$special$$inlined$compareByDescending$1();
        new RemoteConfigBlobFetcher$special$$inlined$thenBy$1(new RemoteConfigBlobFetcher$special$$inlined$compareByDescending$1(..));
        new PriorityQueue(11, new RemoteConfigBlobFetcher$special$$inlined$thenBy$1(..));
        queue = new PriorityQueue(..);
        ChannelKt.a(0x7FFFFFFF, 6, 0);
        signal = ChannelKt.a(..);
      L_50:
        if (if-ge(0, 4)) goto L_61;
        new RemoteConfigBlobFetcher$1$1(new Object(..), 0);
        BuildersKt.d(scope, 0, 0, new RemoteConfigBlobFetcher$1$1(..), 3);
      L_61:
        return;
    }

    public RemoteConfigBlobFetcher(RemoteConfigBlobStore p0, RemoteConfigSourceProvider p1, HTTPTimeoutManager p2, UrlConnectionFactory p3, CoroutineScope p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_9;
        new DefaultUrlConnectionFactory();
      L_9:
        if (if-eqz(new DefaultUrlConnectionFactory(..))) goto L_20;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_20:
        new RemoteConfigBlobFetcher(p0, p1, p2, new DefaultUrlConnectionFactory(..), CoroutineScopeKt.a(..));
        return;
    }

    public static final CompletableDeferred access$enqueue(RemoteConfigBlobFetcher p0, String p1, RemoteConfigBlobFetcher$Priority p2) {
        p0.enqueue(p1, p2);
        return RemoteConfigBlobFetcher.enqueue(..);
    }

    public static final RemoteConfigBlobStore access$getBlobStore$p(RemoteConfigBlobFetcher p0) {
        return blobStore;
    }

    public static final Object access$runWorker(RemoteConfigBlobFetcher p0, nv0 p1) {
        p0.runWorker(p1);
        return RemoteConfigBlobFetcher.runWorker(..);
    }

    private final RemoteConfigBlobFetcher$PendingDownload claimNext() {
        queue.poll();
        if (if-eqz(PriorityQueue.poll(..))) goto L_19;
        PriorityQueue.poll(..).getRef();
        inFlight.add(RemoteConfigBlobFetcher$PendingDownload.getRef(..));
      L_19:
      L_1a:
        return 0;
      L_1c:
        throw inFlight;
    }

    private final void complete(RemoteConfigBlobFetcher$PendingDownload p0, boolean p1) {
        p0.getRef();
        pending.remove(RemoteConfigBlobFetcher$PendingDownload.getRef(..));
        p0.getRef();
        inFlight.remove(RemoteConfigBlobFetcher$PendingDownload.getRef(..));
        p0.getAwaiters();
        CollectionsKt.n0(RemoteConfigBlobFetcher$PendingDownload.getAwaiters(..));
        CollectionsKt.n0(..).iterator();
      L_22:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_36;
        Iterable.iterator(..).next();
        Boolean.valueOf(p1);
        Iterator.next(..).O(Boolean.valueOf(..));
      L_36:
        return;
        throw Iterable.iterator(..);
    }

    private final boolean downloadAndStore(String p0) {
        blobStore.contains(p0);
        if (if-eqz(RemoteConfigBlobStore.contains(..))) goto L_a;
        return 1;
      L_a:
        sourceProvider.getCurrent(RemoteConfigSourceHandle$Purpose.BLOB);
      L_13:
        if (if-eqz(RemoteConfigSourceProvider.getCurrent(..))) goto L_80;
        if (if-nez(0)) goto L_80;
        RemoteConfigSourceHandle.getUrl();
        d.r(RemoteConfigSourceHandle.getUrl(..), "{blob_ref}", p0);
        RemoteConfigBlobFetcher.tryDownloadVerifyStore(d.r(..), p0);
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_7d;
        if (if-eq(Enum.ordinal(..), 2)) goto L_7a;
        if (if-eq(Enum.ordinal(..), 3)) goto L_36;
      L_36:
        sourceProvider.reportUnhealthy(RemoteConfigSourceProvider.getCurrent(..));
        sourceProvider.getCurrent(RemoteConfigSourceHandle$Purpose.BLOB);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_13;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        g.l("Remote config blob source unhealthy for '", p0, "'; ");
        if (if-eqz(RemoteConfigSourceProvider.getCurrent(..))) goto L_6d;
      L_6d:
      L_6f:
        g.l(..).append("no sources left.");
        g.l(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_7a:
      L_7d:
      L_80:
        if (if-eqz(Boolean.TRUE)) goto L_87;
        Boolean.TRUE.booleanValue();
        return Boolean.booleanValue(..);
      L_87:
        return 0;
    }

    private final CompletableDeferred enqueue(String p0, RemoteConfigBlobFetcher$Priority p1) {
        CompletableDeferredKt.a();
        pending.get(p0);
        if (if-eqz(HashMap.get(..))) goto L_47;
        HashMap.get(..).getAwaiters();
        List.add(CompletableDeferredKt.a(..));
        HashMap.get(..).getPriority();
        p1.compareTo(RemoteConfigBlobFetcher$PendingDownload.getPriority(..));
        if (if-lez(Enum.compareTo(..))) goto L_45;
        inFlight.contains(p0);
        if (if-nez(HashSet.contains(..))) goto L_45;
        queue.remove(HashMap.get(..));
        HashMap.get(..).setPriority(p1);
        seqCounter = 1L;
        HashMap.get(..).setSeq(seqCounter, p1);
        queue.offer(HashMap.get(..));
      L_45:
        return CompletableDeferredKt.a(..);
      L_47:
        seqCounter = 1L;
        new RemoteConfigBlobFetcher$PendingDownload(seqCounter, p1, seqCounter, v6, 0, 8, 0);
        RemoteConfigBlobFetcher$PendingDownload.getAwaiters();
        List.add(CompletableDeferredKt.a(..));
        pending.put(seqCounter, new RemoteConfigBlobFetcher$PendingDownload(..));
        queue.offer(new RemoteConfigBlobFetcher$PendingDownload(..));
        signal.d(Unit.a);
        return CompletableDeferredKt.a(..);
      L_71:
        throw signal;
    }

    private final String hostOf(String p0) {
        new URL(p0);
        new URL(..).getHost();
        if (if-eqz(URL.getHost(..))) goto L_16;
        StringsKt.N(URL.getHost(..));
        if (if-nez(StringsKt.N(..))) goto L_13;
        return URL.getHost(..);
      L_13:
        return 0;
      L_16:
        return 0;
      L_17:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_4a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        g.l("Could not resolve host for remote config blob URL ", StringsKt.N(..), ": ");
        URL.getHost(..).getMessage();
        g.l(..).append(Throwable.getMessage(..));
        g.l(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_4a:
        return 0;
    }

    private final Object runWorker(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigBlobFetcher$runWorker$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2b;
        b.b(result);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
      L_35:
        L$0 = 0;
        label = 1;
        signal.b(new RemoteConfigBlobFetcher$runWorker$1(..));
        if (if-ne(ReceiveChannel.b(..), CoroutineSingletons.d)) goto L_42;
        return CoroutineSingletons.d;
      L_42:
        0.claimNext();
        if (if-nez(RemoteConfigBlobFetcher.claimNext(..))) goto L_49;
      L_49:
        RemoteConfigBlobFetcher$PendingDownload.getRef();
        0.downloadAndStore(RemoteConfigBlobFetcher$PendingDownload.getRef(..));
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Unexpected failure downloading remote config blob '");
        RemoteConfigBlobFetcher$PendingDownload.getRef();
        db0.o(new StringBuilder(..), RemoteConfigBlobFetcher$PendingDownload.getRef(..), "'.");
        LogHandler.e("[Purchases] - ERROR", db0.o(..), RemoteConfigBlobFetcher.downloadAndStore(..));
      L_6f:
        if (if-nez(0)) goto L_7d;
        RemoteConfigBlobFetcher$PendingDownload.getRef();
        blobStore.contains(RemoteConfigBlobFetcher$PendingDownload.getRef(..));
        if (if-eqz(RemoteConfigBlobStore.contains(..))) goto L_7e;
      L_7d:
      L_7e:
        0.complete(RemoteConfigBlobFetcher.claimNext(..), 1);
    }

    private final RemoteConfigBlobFetcher$DownloadOutcome tryDownloadVerifyStore(String p0, String p1) {
        RemoteConfigBlobFetcher.hostOf(p0);
        timeoutManager.getTimeoutForRequest(RemoteConfigBlobFetcher.hostOf(..), 0, 0, 0, 1);
        UrlConnectionFactory.createConnection$default(urlConnectionFactory, p0, HTTPTimeoutManager.getTimeoutForRequest(..), HTTPTimeoutManager.getTimeoutForRequest(..), 0, 8, 0);
        UrlConnection.getResponseCode();
        if (if-eq(UrlConnection.getResponseCode(..), 200)) goto L_a1;
        if (if-eq(UrlConnection.getResponseCode(..), 404)) goto L_7d;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("HTTP ");
        new StringBuilder(..).append(UrlConnection.getResponseCode(..));
        new StringBuilder(..).append(" downloading remote config blob '");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("' from ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
      L_6c:
      L_71:
      L_76:
      L_7d:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder(RemoteConfigBlobFetcher$DownloadOutcome.SOURCE_UNHEALTHY);
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("' not found at ");
        new StringBuilder(..).append(UrlConnectionFactory.createConnection$default(..));
        new StringBuilder(..).append(" (404).");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
      L_a1:
        UrlConnection.getInputStream();
        ra7.U(UrlConnection.getInputStream(..));
        UrlConnection.getInputStream(..).close();
        RemoteConfigBlobFetcher.verifyAndStore(ra7.U(..), p1, UrlConnectionFactory.createConnection$default(..));
      L_b3:
        timeoutManager.recordRequestResult(RemoteConfigBlobFetcher.hostOf(..), UrlConnectionFactory.createConnection$default(..));
        UrlConnection.disconnect();
        return RemoteConfigBlobFetcher.verifyAndStore(..);
        throw RemoteConfigBlobFetcher.verifyAndStore(..);
        ra7.n(UrlConnection.getInputStream(..), RemoteConfigBlobFetcher.verifyAndStore(..));
        throw RemoteConfigBlobFetcher.verifyAndStore(..);
      L_ca:
      L_ce:
      L_d9:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to download remote config blob '");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("' from ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), RemoteConfigBlobFetcher.verifyAndStore(..));
        timeoutManager.recordRequestResult(RemoteConfigBlobFetcher.hostOf(..), UrlConnection.getInputStream(..));
        if (if-eqz(0)) goto L_137;
      L_fe:
        0.disconnect();
      L_103:
      L_10d:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder(0);
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("' from ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(LogWrapperKt.getCurrentLogHandler(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), RemoteConfigBlobFetcher$DownloadOutcome.SOURCE_UNHEALTHY);
        timeoutManager.recordRequestResult(RemoteConfigBlobFetcher.hostOf(..), HTTPTimeoutManager$RequestResult.MAIN_SOURCE_TIMED_OUT);
        if (if-eqz(0)) goto L_137;
      L_137:
        return RemoteConfigBlobFetcher$DownloadOutcome.SOURCE_UNHEALTHY;
      L_13b:
        timeoutManager.recordRequestResult(RemoteConfigBlobFetcher.hostOf(..), HTTPTimeoutManager$RequestResult.MAIN_SOURCE_TIMED_OUT);
        if (if-eqz(HTTPTimeoutManager$RequestResult.MAIN_SOURCE_TIMED_OUT)) goto L_145;
        UrlConnection.disconnect();
      L_145:
        throw RemoteConfigBlobFetcher$DownloadOutcome.SOURCE_UNHEALTHY;
    }

    private final RemoteConfigBlobFetcher$DownloadOutcome verifyAndStore(byte[] p0, String p1, String p2) {
        RemoteConfigUtils.INSTANCE.contentAddressRef(p0);
        Intrinsics.c(RemoteConfigUtils.contentAddressRef(..), p1);
        if (if-nez(Intrinsics.c(..))) goto L_23;
        LogWrapperKt.getCurrentLogHandler();
        db0.k("Remote config blob '", p1, "' from ", p2, " failed content-address verification.");
        LogHandler.e("[Purchases] - ERROR", db0.k(..), 0);
        return RemoteConfigBlobFetcher$DownloadOutcome.BLOB_UNAVAILABLE;
      L_23:
        blobStore.write("[Purchases] - ERROR", db0.k(..));
        if (if-eqz(RemoteConfigBlobStore.write(..))) goto L_6b;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_68;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        g.l("Downloaded and stored remote config blob '", "[Purchases] - ERROR", "' (");
        g.l(..).append(db0.k(..));
        g.l(..).append(" bytes) from ");
        g.l(..).append(0);
        g.l(..).append(46);
        g.l(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_68:
        return RemoteConfigBlobFetcher$DownloadOutcome.SUCCESS;
      L_6b:
        return RemoteConfigBlobFetcher$DownloadOutcome.BLOB_UNAVAILABLE;
    }

    public final Object ensureDownloaded(String p0, nv0 p1) {
        RemoteConfigUtils.INSTANCE.isValidRef(p0);
        if (if-nez(RemoteConfigUtils.isValidRef(..))) goto L_1d;
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Refusing to download remote config blob with malformed ref '", p0, "'.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), 0);
        return Boolean.FALSE;
      L_1d:
        blobStore.contains(db0.j(..));
        if (if-eqz(RemoteConfigBlobStore.contains(..))) goto L_28;
        return Boolean.TRUE;
      L_28:
        sourceProvider.restartIfExhausted(RemoteConfigSourceHandle$Purpose.BLOB);
        Boolean.TRUE.enqueue(db0.j(..), RemoteConfigBlobFetcher$Priority.HIGH);
        RemoteConfigBlobFetcher.enqueue(..).q0("[Purchases] - ERROR");
        return Deferred.q0(..);
    }

    public final Object ensureDownloaded(List p0, nv0 p1) {
        new RemoteConfigBlobFetcher$ensureDownloaded$4(p0, this, 0);
        CoroutineScopeKt.c(new RemoteConfigBlobFetcher$ensureDownloaded$4(..), p1);
        return CoroutineScopeKt.c(..);
    }

    public final void prefetch(List p0) {
        p0.getClass();
        new RemoteConfigBlobFetcher$prefetch$1(p0, this, 0);
        BuildersKt.d(scope, 0, 0, new RemoteConfigBlobFetcher$prefetch$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcherKt
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigBlobFetcherKt {
    private static final String BLOB_REF_PLACEHOLDER = "{blob_ref}";

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobStore
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigBlobStore {
    private static final String BLOBS_DIR = "blobs";
    private static final RemoteConfigBlobStore$Companion Companion = null;
    private static final String REMOTE_CONFIG_ROOT = "RevenueCat";
    private final Context applicationContext;
    private Set knownRefs;
    private final Object lock;

    static <clinit>() {
        new RemoteConfigBlobStore$Companion(0);
        Companion = new RemoteConfigBlobStore$Companion(..);
        return;
    }

    public RemoteConfigBlobStore(Context p0) {
        p0.getClass();
        new Object();
        applicationContext = p0;
        new Object();
        lock = new Object(..);
        return;
    }

    private final File blobFile(String p0) {
        RemoteConfigUtils.INSTANCE.isValidRef(p0);
        if (if-eqz(RemoteConfigUtils.isValidRef(..))) goto L_12;
        RemoteConfigBlobStore.blobsDir();
        new File(RemoteConfigBlobStore.blobsDir(..), p0);
        return new File(..);
      L_12:
        return 0;
    }

    private final File blobsDir() {
        applicationContext.getNoBackupFilesDir();
        new File(Context.getNoBackupFilesDir(..), "RevenueCat");
        new File(new File(..), "blobs");
        return new File(..);
    }

    private final void deleteQuietly(File p0) {
        p0.delete();
        if (if-nez(File.delete(..))) goto L_2a;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to delete unreferenced remote config blob '");
        p0.getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return;
      L_2a:
        return;
      L_2b:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to delete unreferenced remote config blob '");
        p0.getName();
        new StringBuilder(..).append(File.getName(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), LogWrapperKt.getCurrentLogHandler(..));
        return;
    }

    private final Set loadedRefs() {
        if (if-nez(knownRefs)) goto L_4e;
        RemoteConfigBlobStore.blobsDir();
        RemoteConfigBlobStore.blobsDir(..).exists();
        if (if-eqz(File.exists(..))) goto L_f;
      L_f:
      L_10:
        if (if-eqz(0)) goto L_46;
        0.listFiles();
        if (if-eqz(File.listFiles(..))) goto L_46;
        yp.r(File.listFiles(..));
        if (if-eqz(yp.r(..))) goto L_46;
        a.j(yp.r(..), RemoteConfigBlobStore$loadedRefs$1$scanned$2.INSTANCE);
        a.q(a.j(..), RemoteConfigBlobStore$loadedRefs$1$scanned$3.INSTANCE);
        new LinkedHashSet();
        a.q(..).iterator();
      L_33:
        e.hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4b;
        zc6.iterator(..).next();
        new LinkedHashSet(..).add(d71.next(..));
      L_46:
        new LinkedHashSet();
      L_4b:
        knownRefs = new LinkedHashSet(..);
        return new LinkedHashSet(..);
      L_4e:
        return zc6.iterator(..);
    }

    public final Set cachedRefs() {
        RemoteConfigBlobStore.loadedRefs();
        CollectionsKt.q0(RemoteConfigBlobStore.loadedRefs(..));
        return CollectionsKt.q0(..);
        throw CollectionsKt.q0(..);
    }

    public final void clear() {
        RemoteConfigBlobStore.blobsDir();
        RemoteConfigBlobStore.blobsDir(..).exists();
        if (if-eqz(File.exists(..))) goto L_24;
        RemoteConfigBlobStore.blobsDir(..).listFiles();
        if (if-eqz(File.listFiles(..))) goto L_24;
      L_15:
        if (if-ge(0, File.exists(..))) goto L_24;
        Object.getClass();
        RemoteConfigBlobStore.deleteQuietly(v4);
      L_24:
        new LinkedHashSet();
        knownRefs = new LinkedHashSet(..);
        return;
      L_2d:
        throw this;
    }

    public final boolean contains(String p0) {
        p0.getClass();
        RemoteConfigBlobStore.loadedRefs();
        RemoteConfigBlobStore.loadedRefs(..).contains(p0);
        return Set.contains(..);
        throw Set.contains(..);
    }

    public final byte[] read(String p0) {
        p0.getClass();
        RemoteConfigBlobStore.blobFile(p0);
        if (if-eqz(RemoteConfigBlobStore.blobFile(..))) goto L_11;
        RemoteConfigBlobStore.blobFile(..).exists();
        if (if-eqz(File.exists(..))) goto L_11;
      L_11:
      L_12:
        if (if-nez(0)) goto L_25;
        if (if-eqz(knownRefs)) goto L_21;
        knownRefs.remove(p0);
      L_21:
        return 0;
      L_23:
        throw knownRefs;
      L_25:
        tu1.a(lock);
        return tu1.a(..);
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to read remote config blob '", p0, "' from disk.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), tu1.a(..));
        return 0;
    }

    public final void retainOnly(Set p0) {
        p0.getClass();
        RemoteConfigBlobStore.blobsDir();
        RemoteConfigBlobStore.blobsDir(..).exists();
        if (if-eqz(File.exists(..))) goto L_4b;
        RemoteConfigBlobStore.blobsDir(..).listFiles();
        if (if-eqz(File.listFiles(..))) goto L_4b;
        new ArrayList();
      L_1a:
        if (if-ge(0, v2)) goto L_34;
        File.isFile();
        if (if-eqz(File.isFile(..))) goto L_31;
        File.getName();
        p0.contains(File.getName(..));
        if (if-nez(Set.contains(..))) goto L_31;
        new ArrayList(..).add(v4);
      L_31:
      L_34:
        new ArrayList(..).iterator();
      L_38:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4b;
        Iterable.iterator(..).next();
        Iterator.next(..).getClass();
        RemoteConfigBlobStore.deleteQuietly(Iterator.next(..));
      L_4b:
        RemoteConfigBlobStore.loadedRefs();
        RemoteConfigBlobStore.loadedRefs(..).retainAll(p0);
        return;
        throw RemoteConfigBlobStore.loadedRefs(..);
    }

    public final boolean write(String p0, byte[] p1) {
        p0.getClass();
        p1.getClass();
        RemoteConfigBlobStore.blobFile(p0);
        if (if-nez(RemoteConfigBlobStore.blobFile(..))) goto L_20;
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Refusing to write remote config blob with malformed ref '", p0, "'.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), 0);
        return 0;
      L_20:
        new dj0(0, 6);
        new dj0(..).c0();
        dj0.c0(..).write("[Purchases] - ERROR");
        new dj0(..).t(dj0.c0(..));
        RemoteConfigBlobStore.loadedRefs();
        RemoteConfigBlobStore.loadedRefs(..).add(db0.j(..));
        return 1;
        throw 1;
        new dj0(..).s(dj0.c0(..));
        throw 1;
      L_47:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to persist remote config blob '", db0.j(..), "' to disk.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), 1);
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigCommitListener
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public abstract class RemoteConfigCommitListener {
    public static void access$onConfigInvalidated$jd(RemoteConfigCommitListener p0, int p1) {
        p0.onConfigInvalidated(p1);
        return;
    }

    public static void access$onRemoteConfigDisabled$jd(RemoteConfigCommitListener p0, int p1) {
        p0.onRemoteConfigDisabled(p1);
        return;
    }

    public abstract void onConfigCommitted(int p0) {
        // native or abstract
    }

    public void onConfigInvalidated(int p0) {
        return;
    }

    public void onRemoteConfigDisabled(int p0) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigDiskCache
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigDiskCache {
    private static final RemoteConfigDiskCache$Companion Companion = null;
    private static final String REMOTE_CONFIG_FILE_NAME = "remote_config.json";
    private static final String REMOTE_CONFIG_ROOT = "RevenueCat";
    private static final String REMOTE_CONFIG_SUBDIR = "remote_config";
    private final Context applicationContext;
    private final xu2 json;
    private final Object lock;
    private PersistedRemoteConfigurationState snapshot;
    private boolean snapshotLoaded;

    static <clinit>() {
        new RemoteConfigDiskCache$Companion(0);
        Companion = new RemoteConfigDiskCache$Companion(..);
        return;
    }

    public RemoteConfigDiskCache(Context p0) {
        p0.getClass();
        new Object();
        applicationContext = p0;
        JsonProvider.Companion.getDefaultJson();
        json = JsonProvider$Companion.getDefaultJson(..);
        new Object();
        lock = new Object(..);
        return;
    }

    private final PersistedRemoteConfigurationState readFromDisk() {
        RemoteConfigDiskCache.targetFile();
        RemoteConfigDiskCache.targetFile(..).exists();
        if (if-nez(File.exists(..))) goto L_d;
      L_d:
        new dj0(RemoteConfigDiskCache.targetFile(..), 6);
        PersistedRemoteConfigurationState$Companion.serializer();
        new dj0(..).Q();
        new String(dj0.Q(..), Charsets.UTF_8);
        json.b(new String(..), PersistedRemoteConfigurationState$Companion.serializer(..));
        return xu2.b(..);
      L_33:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to deserialize remote config from disk.", xu2.b(..));
      L_3d:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to read remote config from disk.", xu2.b(..));
      L_46:
        return 0;
    }

    private final File targetFile() {
        applicationContext.getNoBackupFilesDir();
        new File(Context.getNoBackupFilesDir(..), "RevenueCat");
        new File(new File(..), "remote_config");
        new File(new File(..), "remote_config.json");
        return new File(..);
    }

    private final boolean writeToDisk(PersistedRemoteConfigurationState p0) {
        RemoteConfigDiskCache.targetFile();
        RemoteConfigDiskCache.targetFile(..).getParentFile();
        if (if-eqz(File.getParentFile(..))) goto L_1a;
        File.getParentFile(..).exists();
        if (if-nez(File.exists(..))) goto L_1a;
        File.getParentFile(..).mkdirs();
      L_1a:
        PersistedRemoteConfigurationState$Companion.serializer();
        json.d(PersistedRemoteConfigurationState$Companion.serializer(..), p0);
        new dj0(RemoteConfigDiskCache.targetFile(..), 6);
        new dj0(..).c0();
        xu2.d(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        dj0.c0(..).write(String.getBytes(..));
        new dj0(..).t(dj0.c0(..));
        return 1;
        new dj0(..).s(dj0.c0(..));
        throw 1;
      L_48:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to serialize remote config for disk persistence.", 1);
      L_52:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to persist remote config to disk.", 1);
      L_5b:
        return 0;
    }

    public final void clear() {
        snapshot = 0;
        snapshotLoaded = 1;
        RemoteConfigDiskCache.targetFile();
        new StringBuilder();
        RemoteConfigDiskCache.targetFile(..).getPath();
        new StringBuilder(..).append(File.getPath(..));
        new StringBuilder(..).append(".new");
        new StringBuilder(..).toString();
        new File(StringBuilder.toString(..));
        new StringBuilder();
        RemoteConfigDiskCache.targetFile(..).getPath();
        new StringBuilder(..).append(File.getPath(..));
        new StringBuilder(..).append(".bak");
        new StringBuilder(..).toString();
        new File(StringBuilder.toString(..));
        RemoteConfigDiskCache.targetFile(..).delete();
        new File(..).delete();
        new File(..).delete();
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to clear remote config from disk.", RemoteConfigDiskCache.targetFile(..));
      L_59:
        return;
      L_5b:
        throw RemoteConfigDiskCache.targetFile(..);
    }

    public final PersistedRemoteConfigurationState read() {
        if (if-nez(snapshotLoaded)) goto L_13;
        RemoteConfigDiskCache.readFromDisk();
        snapshot = RemoteConfigDiskCache.readFromDisk(..);
        snapshotLoaded = 1;
      L_13:
        return snapshot;
      L_17:
        throw snapshot;
    }

    public final boolean write(PersistedRemoteConfigurationState p0) {
        p0.getClass();
        RemoteConfigDiskCache.writeToDisk(p0);
        if (if-eqz(RemoteConfigDiskCache.writeToDisk(..))) goto L_14;
        snapshot = p0;
        snapshotLoaded = 1;
      L_14:
        return RemoteConfigDiskCache.writeToDisk(..);
      L_16:
        throw this;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigFetchContext
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigFetchContext extends Enum {
    private static final RemoteConfigFetchContext[] $VALUES;
    public static final RemoteConfigFetchContext AppStart;
    public static final RemoteConfigFetchContext Foreground;
    public static final RemoteConfigFetchContext IdentityChange;
    public static final RemoteConfigFetchContext Read;
    private final String wireName;

    private static final RemoteConfigFetchContext[] $values() {
        return v0;
    }

    static <clinit>() {
        new RemoteConfigFetchContext("AppStart", 0, "app_start");
        AppStart = new RemoteConfigFetchContext(..);
        new RemoteConfigFetchContext("Foreground", 1, "foreground");
        Foreground = new RemoteConfigFetchContext(..);
        new RemoteConfigFetchContext("IdentityChange", 2, "identity_change");
        IdentityChange = new RemoteConfigFetchContext(..);
        new RemoteConfigFetchContext("Read", 3, "read");
        Read = new RemoteConfigFetchContext(..);
        RemoteConfigFetchContext.$values();
        $VALUES = RemoteConfigFetchContext.$values(..);
        return;
    }

    private RemoteConfigFetchContext(String p0, int p1, String p2) {
        new Enum(p0, p1);
        wireName = p2;
        return;
    }

    public static RemoteConfigFetchContext valueOf(String p0) {
        Enum.valueOf(RemoteConfigFetchContext.class, p0);
        return Enum.valueOf(..);
    }

    public static RemoteConfigFetchContext[] values() {
        RemoteConfigFetchContext.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getWireName() {
        return wireName;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigManager {
    private static final RemoteConfigManager$Companion Companion = null;
    private static final String DEFAULT_DOMAIN = "app";
    private static final long REFRESH_ATTEMPT_COOLDOWN;
    private final Function0 appUserIDProvider;
    private final Backend backend;
    private final RemoteConfigBlobFetcher blobFetcher;
    private final RemoteConfigBlobStore blobStore;
    private final Function1 cacheDurationProvider;
    private final Object cacheLock;
    private String currentAppUserID;
    private final DateProvider dateProvider;
    private boolean disabled;
    private final RemoteConfigDiskCache diskCache;
    private final AtomicInteger epoch;
    private final AtomicInteger generation;
    private boolean hasCommittedInitialConfig;
    private final CoroutineDispatcher ioDispatcher;
    private final AtomicBoolean isRefreshing;
    private Date lastRefreshAttemptAt;
    private Date lastRefreshedAt;
    private final CopyOnWriteArrayList listeners;
    private CompletableDeferred refreshCompletion;
    private final CoroutineScope scope;
    private final RemoteConfigSourceProvider sourceProvider;
    private final RemoteConfigTopicStore topicStore;

    static <clinit>() {
        new RemoteConfigManager$Companion(0);
        Companion = new RemoteConfigManager$Companion(..);
        dd0.k0(1, DurationUnit.w);
        REFRESH_ATTEMPT_COOLDOWN = dd0.k0(..);
        return;
    }

    public RemoteConfigManager(Backend p0, RemoteConfigDiskCache p1, RemoteConfigBlobStore p2, DateProvider p3, CoroutineScope p4, CoroutineDispatcher p5, RemoteConfigTopicStore p6, RemoteConfigSourceProvider p7, RemoteConfigBlobFetcher p8, Function0 p9, Function1 p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        backend = p0;
        diskCache = p1;
        blobStore = p2;
        dateProvider = p3;
        scope = p4;
        ioDispatcher = p5;
        topicStore = p6;
        sourceProvider = p7;
        blobFetcher = p8;
        appUserIDProvider = p9;
        cacheDurationProvider = p10;
        new AtomicBoolean(0);
        isRefreshing = new AtomicBoolean(..);
        new AtomicInteger(0);
        epoch = new AtomicInteger(..);
        new Object();
        cacheLock = new Object(..);
        new AtomicInteger(0);
        generation = new AtomicInteger(..);
        new CopyOnWriteArrayList();
        listeners = new CopyOnWriteArrayList(..);
        return;
    }

    public RemoteConfigManager(Backend p0, RemoteConfigDiskCache p1, RemoteConfigBlobStore p2, DateProvider p3, CoroutineScope p4, CoroutineDispatcher p5, RemoteConfigTopicStore p6, RemoteConfigSourceProvider p7, RemoteConfigBlobFetcher p8, Function0 p9, Function1 p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v1)) goto L_d;
        new DefaultDateProvider();
      L_d:
      L_f:
        if (if-eqz(new DefaultDateProvider(..))) goto L_27;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), DefaultIoScheduler.e);
        CoroutineScopeKt.a(e.c(..));
      L_27:
      L_29:
        if (if-eqz(CoroutineScopeKt.a(..))) goto L_33;
      L_33:
      L_35:
        if (if-eqz(DefaultIoScheduler.e)) goto L_3d;
      L_3d:
      L_3f:
        if (if-eqz(p11)) goto L_53;
      L_46:
      L_53:
      L_56:
        new RemoteConfigManager(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static final Object access$awaitConfigForRead(RemoteConfigManager p0, nv0 p1) {
        p0.awaitConfigForRead(p1);
        return RemoteConfigManager.awaitConfigForRead(..);
    }

    public static final Object access$awaitInFlightRefresh(RemoteConfigManager p0, nv0 p1) {
        p0.awaitInFlightRefresh(p1);
        return RemoteConfigManager.awaitInFlightRefresh(..);
    }

    public static final Object access$committedItem(RemoteConfigManager p0, RemoteConfigTopic p1, String p2, nv0 p3) {
        p0.committedItem(p1, p2, p3);
        return RemoteConfigManager.committedItem(..);
    }

    public static final Object access$committedTopic(RemoteConfigManager p0, RemoteConfigTopic p1, nv0 p2) {
        p0.committedTopic(p1, p2);
        return RemoteConfigManager.committedTopic(..);
    }

    public static final RemoteConfigBlobFetcher access$getBlobFetcher$p(RemoteConfigManager p0) {
        return blobFetcher;
    }

    public static final Object access$getCacheLock$p(RemoteConfigManager p0) {
        return cacheLock;
    }

    public static final DateProvider access$getDateProvider$p(RemoteConfigManager p0) {
        return dateProvider;
    }

    public static final boolean access$getDisabled$p(RemoteConfigManager p0) {
        return disabled;
    }

    public static final RemoteConfigDiskCache access$getDiskCache$p(RemoteConfigManager p0) {
        return diskCache;
    }

    public static final AtomicInteger access$getEpoch$p(RemoteConfigManager p0) {
        return epoch;
    }

    public static final CoroutineScope access$getScope$p(RemoteConfigManager p0) {
        return scope;
    }

    public static final RemoteConfigTopicStore access$getTopicStore$p(RemoteConfigManager p0) {
        return topicStore;
    }

    public static final void access$handleMainRefreshError(RemoteConfigManager p0, int p1, boolean p2, String p3, boolean p4, PurchasesError p5, GetRemoteConfigErrorHandlingBehavior p6) {
        p0.handleMainRefreshError(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final void access$handleMainRefreshSuccess(RemoteConfigManager p0, int p1, PersistedRemoteConfigurationState p2, RCContainer p3, Date p4) {
        p0.handleMainRefreshSuccess(p1, p2, p3, p4);
        return;
    }

    public static final void access$handleRefreshError(RemoteConfigManager p0, int p1, PurchasesError p2, GetRemoteConfigErrorHandlingBehavior p3) {
        p0.handleRefreshError(p1, p2, p3);
        return;
    }

    public static final Object access$mergedBlobObject(RemoteConfigManager p0, RemoteConfigTopic p1, Collection p2, nv0 p3) {
        p0.mergedBlobObject(p1, p2, p3);
        return RemoteConfigManager.mergedBlobObject(..);
    }

    public static final void access$persist(RemoteConfigManager p0, PersistedRemoteConfigurationState p1, RemoteConfiguration p2, RCContainer p3, Date p4) {
        p0.persist(p1, p2, p3, p4);
        return;
    }

    public static final boolean access$releaseGuardIfOwned(RemoteConfigManager p0, int p1) {
        p0.releaseGuardIfOwned(p1);
        return RemoteConfigManager.releaseGuardIfOwned(..);
    }

    public static final Object access$resolveBlobBytes(RemoteConfigManager p0, RemoteConfigTopic p1, String p2, nv0 p3) {
        p0.resolveBlobBytes(p1, p2, p3);
        return RemoteConfigManager.resolveBlobBytes(..);
    }

    public static final void access$setHasCommittedInitialConfig$p(RemoteConfigManager p0, boolean p1) {
        hasCommittedInitialConfig = p1;
        return;
    }

    public static final void access$setLastRefreshAttemptAt$p(RemoteConfigManager p0, Date p1) {
        lastRefreshAttemptAt = p1;
        return;
    }

    public static final void access$setLastRefreshedAt$p(RemoteConfigManager p0, Date p1) {
        lastRefreshedAt = p1;
        return;
    }

    private final Object awaitConfigForRead(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigManager$awaitConfigForRead$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_3a;
        if (if-eq(label, 1)) goto L_32;
        if (if-ne(label, 2)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
      L_3a:
        b.b(result);
        L$0 = L$0;
        label = 1;
        L$0.awaitInFlightRefresh(new RemoteConfigManager$awaitConfigForRead$1(..));
        if (if-ne(RemoteConfigManager.awaitInFlightRefresh(..), CoroutineSingletons.d)) goto L_49;
      L_49:
        Boolean.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_7d;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_7a;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Cold remote config read waiting on the refresh already in progress.");
      L_7a:
        return Unit.a;
      L_7d:
        if (if-nez(currentAppUserID)) goto L_89;
        appUserIDProvider.invoke();
      L_89:
        if (if-eqz(Function0.invoke(..))) goto L_92;
        StringsKt.N(Function0.invoke(..));
        if (if-nez(StringsKt.N(..))) goto L_92;
      L_92:
      L_93:
        if (if-nez(disabled)) goto L_d4;
        if (if-eqz(0)) goto L_d4;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_c1;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Cold remote config read requesting an on-demand sync.");
      L_c1:
        Unit.a.refreshRemoteConfigIfStale(0, 0, RemoteConfigFetchContext.Read);
        L$0 = 0;
        label = 2;
        Unit.a.awaitInFlightRefresh("Cold remote config read waiting on the refresh already in progress.");
        if (if-ne(RemoteConfigManager.awaitInFlightRefresh(..), CoroutineSingletons.d)) goto L_d1;
      L_d0:
        return CoroutineSingletons.d;
      L_d1:
        return Unit.a;
      L_d4:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_113;
        new StringBuilder(RemoteConfigFetchContext.Read);
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Cold remote config read skipped on-demand sync (disabled=");
        new StringBuilder(..).append(disabled);
        new StringBuilder(..).append(", user known=");
        if (if-eqz(0)) goto L_103;
      L_103:
      L_104:
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(").");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_113:
        return Unit.a;
    }

    private final Object awaitInFlightRefresh(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigManager$awaitInFlightRefresh$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        if (if-nez(refreshCompletion)) goto L_3c;
        return Boolean.FALSE;
      L_3c:
        label = 1;
        Boolean.FALSE.q0(new RemoteConfigManager$awaitInFlightRefresh$1(..));
        if (if-ne(Deferred.q0(..), CoroutineSingletons.d)) goto L_45;
        return CoroutineSingletons.d;
      L_45:
        return Boolean.TRUE;
        throw Boolean.TRUE;
    }

    private final Object committedItem(RemoteConfigTopic p0, String p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigManager$committedItem$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_40;
        if (if-ne(label, 1)) goto L_3a;
        b.b(result);
      L_3a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_40:
        b.b(result);
        topicStore.topic(L$1);
        if (if-eqz(RemoteConfigTopicStore.topic(..))) goto L_54;
        RemoteConfigTopicStore.topic(..).get(L$2);
        if (if-eqz(ConfigTopic.get(..))) goto L_54;
        return ConfigTopic.get(..);
      L_54:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_83;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config item '");
        new StringBuilder(..).append(L$2);
        new StringBuilder(..).append("' not committed yet; awaiting config.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_83:
        L$0 = "call to 'resume' before 'invoke' with coroutine";
        L$1 = L$1;
        L$2 = L$2;
        label = 1;
        RemoteConfigManager.awaitConfigForRead(new RemoteConfigManager$committedItem$1(..));
        if (if-ne(RemoteConfigManager.awaitConfigForRead(..), CoroutineSingletons.d)) goto L_92;
        return CoroutineSingletons.d;
      L_92:
        topicStore.topic(L$1);
        if (if-eqz(RemoteConfigTopicStore.topic(..))) goto L_a1;
        RemoteConfigTopicStore.topic(..).get(L$2);
      L_a1:
        if (if-nez(ConfigTopic.get(..))) goto L_d7;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_d7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        g.l("Remote config item '", L$2, "' not found in topic '");
        L$1.getWireName();
        g.l(..).append(RemoteConfigTopic.getWireName(..));
        g.l(..).append("'.");
        g.l(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_d7:
        return ConfigTopic.get(..);
    }

    private final Object committedTopic(RemoteConfigTopic p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigManager$committedTopic$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_38;
        if (if-ne(label, 1)) goto L_32;
        b.b(result);
      L_32:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_38:
        b.b(result);
        if (if-eqz(disabled)) goto L_75;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_74;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config disabled (4xx); skipping topic read '");
        L$0.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_74:
        return 0;
      L_75:
        topicStore.topic(StringBuilder.toString(..));
        if (if-nez(RemoteConfigTopicStore.topic(..))) goto L_90;
        L$0 = StringBuilder.toString(..);
        L$1 = db0.g(..);
        label = 1;
        db0.g(..).awaitConfigForRead(new StringBuilder(..));
        if (if-ne(RemoteConfigManager.awaitConfigForRead(..), "Remote config disabled (4xx); skipping topic read '")) goto L_8a;
        return "Remote config disabled (4xx); skipping topic read '";
      L_8a:
        topicStore.topic(StringBuilder.toString(..));
      L_90:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_e7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        if (if-eqz(RemoteConfigTopicStore.topic(..))) goto L_c3;
        new StringBuilder();
        RemoteConfigTopicStore.topic(..).size();
        new StringBuilder(..).append(ConfigTopic.size(..));
        new StringBuilder(..).append(" items");
        new StringBuilder(..).toString();
      L_c3:
      L_c5:
        new StringBuilder("Reading remote config topic '");
        StringBuilder.toString(..).getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("': ");
        new StringBuilder(..).append("not cached");
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_e7:
        return RemoteConfigTopicStore.topic(..);
    }

    private final void completeRefresh() {
        if (if-eqz(refreshCompletion)) goto L_9;
        refreshCompletion.O(Unit.a);
      L_9:
        refreshCompletion = 0;
        return;
    }

    private final void extractInlineBlobs(RCContainer p0, Set p1) {
        p0.getContentElements();
        RCContainer.getContentElements(..).iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7c;
        Iterable.iterator(..).next();
        Iterator.next(..).checksumBase64();
        p1.contains(RCElement.checksumBase64(..));
        if (if-eqz(Set.contains(..))) goto L_8;
        blobStore.contains(RCElement.checksumBase64(..));
        if (if-eqz(RemoteConfigBlobStore.contains(..))) goto L_27;
      L_27:
        Iterator.next(..).decode();
        blobStore.write(RCElement.checksumBase64(..), RCElement.decode(..));
        if (if-eqz(RemoteConfigBlobStore.write(..))) goto L_8;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        g.l("Stored inlined remote config blob '", RCElement.checksumBase64(..), "' (");
        g.l(..).append(RCElement.decode(..));
        g.l(..).append(" bytes).");
        g.l(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Skipping remote config blob '", g.l(..), "': could not decode or verify its content.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), StringBuilder.toString(..));
      L_7c:
        return;
    }

    private final RemoteConfigFetchContext fetchContextForRequest(RemoteConfigFetchContext p0) {
        if (if-eqz(hasCommittedInitialConfig)) goto L_5;
        return p0;
      L_5:
        return RemoteConfigFetchContext.AppStart;
    }

    private final void fetchFromFallback(int p0, boolean p1, String p2) {
        epoch.get();
        if (if-eq(AtomicInteger.get(..), p0)) goto L_9;
        return;
      L_9:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_32;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Main remote config request failed with no cached config; trying the fallback endpoint.");
      L_32:
        new RemoteConfigManager$fetchFromFallback$2(this, p0);
        new RemoteConfigManager$fetchFromFallback$3(this, p0);
        backend.getRemoteConfigFallback(p1, p2, new RemoteConfigManager$fetchFromFallback$2(..), new RemoteConfigManager$fetchFromFallback$3(..));
        return;
    }

    private final void handleMainRefreshError(int p0, boolean p1, String p2, boolean p3, PurchasesError p4, GetRemoteConfigErrorHandlingBehavior p5) {
        if (if-ne(p5, GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY)) goto L_a;
        if (if-nez(p3)) goto L_a;
        RemoteConfigManager.fetchFromFallback(p0, p1, p2);
        return;
      L_a:
        RemoteConfigManager.handleRefreshError(p0, p4, p5);
        return;
    }

    private final void handleMainRefreshSuccess(int p0, PersistedRemoteConfigurationState p1, RCContainer p2, Date p3) {
        epoch.get();
        if (if-eq(AtomicInteger.get(..), p0)) goto L_9;
        return;
      L_9:
        if (if-nez(p3)) goto L_34;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_34;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Remote config response carried no X-RevenueCat-Request-Time header. Keeping the previous refresh time; the server cannot see how fresh this client's configuration is.");
      L_34:
        if (if-nez(p2)) goto L_3a;
        RemoteConfigManager.handleNotModified(p0, p3);
        return;
      L_3a:
        new RemoteConfigManager$handleMainRefreshSuccess$2(p2, this, p0, p1, p3, 0);
        BuildersKt.d(scope, 0, 0, new RemoteConfigManager$handleMainRefreshSuccess$2(..), 3);
        return;
    }

    private final void handleNotModified(int p0, Date p1) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Remote config unchanged (204 Not Modified).");
      L_1e:
        new RemoteConfigManager$handleNotModified$2(this, p0, p1, 0);
        BuildersKt.d(scope, 0, 0, new RemoteConfigManager$handleNotModified$2(..), 3);
        return;
    }

    private final void handleRefreshError(int p0, PurchasesError p1, GetRemoteConfigErrorHandlingBehavior p2) {
        if (if-ne(p2, GetRemoteConfigErrorHandlingBehavior.SHOULD_DISABLE)) goto L_3d;
        if (if-nez(disabled)) goto L_3d;
        disabled = 1;
        generation.incrementAndGet();
        listeners.iterator();
      L_17:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Iterable.iterator(..).next();
        Iterator.next(..).onConfigInvalidated(AtomicInteger.incrementAndGet(..));
      L_27:
        listeners.iterator();
      L_2d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        Iterator.next(..).onRemoteConfigDisabled(AtomicInteger.incrementAndGet(..));
      L_3d:
        RemoteConfigManager.releaseGuardIfOwned(p0);
        if (if-eqz(RemoteConfigManager.releaseGuardIfOwned(..))) goto L_20d;
        if (if-ne(p2, GetRemoteConfigErrorHandlingBehavior.SHOULD_DISABLE)) goto L_20a;
        new RemoteConfigManager$handleRefreshError$$inlined$log$1(LogIntent.RC_ERROR, p1);
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
      L_20a:
        LogUtilsKt.errorLog(LogWrapperKt.getCurrentLogHandler(..));
      L_20d:
        return;
    }

    private final boolean isRefreshAttemptCooldownElapsed(Date p0) {
        if (if-eqz(lastRefreshAttemptAt)) goto L_15;
        DurationExtensionsKt.between(xh1.e, lastRefreshAttemptAt, p0);
        xh1.d(DurationExtensionsKt.between(..), p0, RemoteConfigManager.REFRESH_ATTEMPT_COOLDOWN, v1);
        if (if-ltz(xh1.d(..))) goto L_13;
      L_13:
        return 0;
      L_15:
        return 1;
    }

    private final void issueConfigRequest(boolean p0, int p1, String p2, RemoteConfigFetchContext p3) {
        diskCache.read();
        blobStore.cachedRefs();
        if (if-eqz(RemoteConfigDiskCache.read(..))) goto L_1b;
        RemoteConfigDiskCache.read(..).getDomain();
        if (if-nez(PersistedRemoteConfigurationState.getDomain(..))) goto L_17;
      L_17:
      L_1b:
      L_1e:
        RemoteConfigManager.logRefreshStart(RemoteConfigDiskCache.read(..), p0);
        if (if-eqz(RemoteConfigDiskCache.read(..))) goto L_2c;
        RemoteConfigDiskCache.read(..).getManifest();
      L_2c:
      L_2d:
        if (if-eqz(RemoteConfigDiskCache.read(..))) goto L_3e;
        RemoteConfigDiskCache.read(..).getLastRefreshTime();
        if (if-eqz(PersistedRemoteConfigurationState.getLastRefreshTime(..))) goto L_3e;
        Number.longValue();
        new Date(Number.longValue(..), v8);
      L_3e:
        if (if-eqz(RemoteConfigDiskCache.read(..))) goto L_69;
        RemoteConfigDiskCache.read(..).getPrefetchBlobs();
        if (if-eqz(PersistedRemoteConfigurationState.getPrefetchBlobs(..))) goto L_69;
        new ArrayList();
        Iterable.iterator();
      L_50:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_67;
        Iterable.iterator(..).next();
        RemoteConfigBlobStore.cachedRefs(..).contains(Iterator.next(..));
        if (if-eqz(Set.contains(..))) goto L_50;
        new ArrayList(..).add(Iterator.next(..));
      L_67:
      L_69:
      L_6c:
        new RemoteConfigManager$issueConfigRequest$3(this, p1, RemoteConfigDiskCache.read(..));
        new RemoteConfigManager$issueConfigRequest$4(this, p1, p0, PersistedRemoteConfigurationState.getDomain(..), RemoteConfigDiskCache.read(..));
        backend.getRemoteConfig(p0, p2, p3, PersistedRemoteConfigurationState.getDomain(..), 0, new Date(..), new ArrayList(..), new RemoteConfigManager$issueConfigRequest$3(..), new RemoteConfigManager$issueConfigRequest$4);
        return;
    }

    private final void logRefreshStart(PersistedRemoteConfigurationState p0, boolean p1) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_5a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Refreshing remote config (domain=");
        if (if-eqz(p0)) goto L_2c;
        p0.getDomain();
        if (if-nez(PersistedRemoteConfigurationState.getDomain(..))) goto L_2e;
      L_2c:
      L_2e:
        new StringBuilder(..).append("app");
        new StringBuilder(..).append(", manifest present=");
        if (if-eqz(p0)) goto L_3d;
        p0.getManifest();
      L_3d:
      L_3e:
        if (if-eqz(0)) goto L_42;
      L_42:
      L_43:
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(", appInBackground=");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(").");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_5a:
        return;
    }

    private final Object mergedBlobObject(RemoteConfigTopic p0, Collection p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigManager$mergedBlobObject$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_39;
        if (if-ne(label, 1)) goto L_33;
        b.b(result);
      L_33:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_39:
        b.b(result);
        if (if-eqz(disabled)) goto L_76;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_161;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config disabled (4xx); skipping merged read for topic '");
        L$0.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
        return 0;
      L_76:
        Object.getClass();
        CollectionsKt.p0(LogWrapperKt.getCurrentLogHandler(..));
        CollectionsKt.n0(CollectionsKt.p0(..));
        CollectionsKt.n0(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_bd;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_161;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("No item keys requested for merged remote config read in topic '");
        StringBuilder.toString(..).getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
        return 0;
      L_bd:
        new RemoteConfigManager$mergedBlobObject$resolved$1(LogWrapperKt.getCurrentLogHandler(..), db0.g(..), StringBuilder.toString(..), 0);
        L$0 = StringBuilder.toString(..);
        L$1 = LogWrapperKt.getCurrentLogHandler(..);
        label = 1;
        CoroutineScopeKt.c(new RemoteConfigManager$mergedBlobObject$resolved$1(..), "No item keys requested for merged remote config read in topic '");
        if (if-ne(CoroutineScopeKt.c(..), CoroutineSingletons.d)) goto L_cf;
        return CoroutineSingletons.d;
      L_cf:
      L_d0:
        new LinkedHashMap();
        CoroutineScopeKt.c(..).entrySet();
        Map.entrySet(..).iterator();
      L_df:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ff;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        if (if-nez(Map$Entry.getValue(..))) goto L_df;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_ff:
        new LinkedHashMap(..).keySet();
        LinkedHashMap.keySet(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_162;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_161;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Could not resolve remote config blob(s) for ");
        LinkedHashMap.keySet(..).size();
        new StringBuilder(..).append(Set.size(..));
        new StringBuilder(..).append(" of ");
        CoroutineScopeKt.c(..).size();
        new StringBuilder(..).append(Map.size(..));
        new StringBuilder(..).append(" requested item(s) in topic '");
        StringBuilder.toString(..).getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("': ");
        new StringBuilder(..).append(LinkedHashMap.keySet(..));
        new StringBuilder(..).append(". Returning null.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_161:
        return 0;
      L_162:
        new LinkedHashMap();
        db0.g(..).iterator();
      L_16b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1b5;
        List.iterator(..).next();
        JsonProvider.Companion.getDefaultJson();
        c.d(" requested item(s) in topic '", Iterator.next(..));
        c.d(..).getClass();
        d.k(c.d(..));
        xu2.e(d.k(..));
        new LinkedHashMap(..).put(Iterator.next(..), xu2.e(..));
        LogWrapperKt.getCurrentLogHandler();
        g.l("Remote config blob for item '", Iterator.next(..), "' in topic '");
        StringBuilder.toString(..).getWireName();
        g.l(..).append(RemoteConfigTopic.getWireName(..));
        g.l(..).append("' is not valid JSON.");
        g.l(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), List.iterator(..));
        return 0;
      L_1b5:
        new Object();
        d = LogWrapperKt.getCurrentLogHandler(..);
        return new Object(..);
    }

    private final void persist(PersistedRemoteConfigurationState p0, RemoteConfiguration p1, RCContainer p2, Date p3) {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_5f;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        p1.getTopics();
        RemoteConfiguration.getTopics(..).entrySet();
        CollectionsKt.S(Map.entrySet(..), 0, 0, 0, RemoteConfigManager$persist$1$changed$1.INSTANCE, 31);
        new StringBuilder("Received remote config: active topics=");
        p1.getActiveTopics();
        new StringBuilder(..).append(RemoteConfiguration.getActiveTopics(..));
        new StringBuilder(..).append("; changed topics: [");
        CollectionsKt.S(..).length();
        if (if-nez(String.length(..))) goto L_50;
      L_50:
        new StringBuilder(..).append("none");
        new StringBuilder(..).append("].");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_5f:
        if (if-eqz(p0)) goto L_67;
        p0.getTopics();
        if (if-nez(PersistedRemoteConfigurationState.getTopics(..))) goto L_6b;
      L_67:
        c.c();
      L_6b:
        p1.getTopics();
        c.j(c.c(..), RemoteConfiguration.getTopics(..));
        new LinkedHashMap();
        c.j(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_80:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a8;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        p1.getActiveTopics();
        List.contains(Map$Entry.getKey(..));
        if (if-eqz(List.contains(..))) goto L_80;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_a8:
        p1.getPrefetchBlobs();
        CollectionsKt.q0(RemoteConfiguration.getPrefetchBlobs(..));
        RemoteConfigManagerKt.toTopicBlobRefs(new LinkedHashMap(..));
        Map.values();
        ok0.q(Map.values(..));
        oj5.h(CollectionsKt.q0(..), ok0.q(..));
        p1.getDomain();
        p1.getManifest();
        p1.getActiveTopics();
        p1.getPrefetchBlobs();
        if (if-eqz(p3)) goto L_e3;
        p3.getTime();
        Long.valueOf(Date.getTime(..), v12);
      L_e1:
      L_e3:
        if (if-eqz(Long.valueOf(..))) goto L_ea;
        Long.valueOf(..).getLastRefreshTime();
      L_ea:
      L_eb:
        new PersistedRemoteConfigurationState(RemoteConfiguration.getDomain(..), RemoteConfiguration.getManifest(..), RemoteConfiguration.getActiveTopics(..), RemoteConfiguration.getPrefetchBlobs(..), new LinkedHashMap(..), 0);
        diskCache.write(new PersistedRemoteConfigurationState(..));
        if (if-eqz(RemoteConfigDiskCache.write(..))) goto L_17c;
        dateProvider.getNow();
        lastRefreshedAt = DateProvider.getNow(..);
        lastRefreshAttemptAt = 0;
        hasCommittedInitialConfig = 1;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_152;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Persisted remote config (domain=");
        p1.getDomain();
        new StringBuilder(..).append(RemoteConfiguration.getDomain(..));
        new StringBuilder(..).append(", ");
        p1.getActiveTopics();
        List.size();
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).append(" active topics, ");
        oj5.h(..).size();
        new StringBuilder(..).append(Set.size(..));
        new StringBuilder(..).append(" blobs wanted).");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_152:
        if (if-eqz(p2)) goto L_157;
        RemoteConfigManager.extractInlineBlobs(p2, oj5.h(..));
      L_157:
        blobStore.retainOnly(oj5.h(..));
        RemoteConfigManager.prefetchBlobs(p1, new LinkedHashMap(..));
        generation.incrementAndGet();
        listeners.iterator();
      L_16b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_17b;
        Iterable.iterator(..).next();
        Iterator.next(..).onConfigCommitted(AtomicInteger.incrementAndGet(..));
      L_17b:
        return;
      L_17c:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Skipping remote config blob sync: failed to persist the configuration.", StringBuilder.toString(..));
        return;
    }

    private final void prefetchBlobs(RemoteConfiguration p0, Map p1) {
        sourceProvider.restartIfExhausted(RemoteConfigSourceHandle$Purpose.BLOB);
        a.b();
        p0.getPrefetchBlobs();
        a.b(..).addAll(RemoteConfiguration.getPrefetchBlobs(..));
        p1.values();
        Map.values(..).iterator();
      L_1c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4e;
        Iterable.iterator(..).next();
        Iterator.next(..).values();
        ConfigTopic.values(..).iterator();
      L_32:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1c;
        Iterable.iterator(..).next();
        Iterator.next(..).getPrefetch();
        if (if-eqz(RemoteConfiguration$ConfigItem.getPrefetch(..))) goto L_32;
        Iterator.next(..).getBlobRef();
        if (if-eqz(RemoteConfiguration$ConfigItem.getBlobRef(..))) goto L_32;
        a.b(..).add(RemoteConfiguration$ConfigItem.getBlobRef(..));
      L_4e:
        a.a(a.b(..));
        a.a(..).getClass();
        CollectionsKt.p0(a.a(..));
        CollectionsKt.n0(CollectionsKt.p0(..));
        new ArrayList();
        CollectionsKt.n0(..).iterator();
      L_66:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7f;
        Iterable.iterator(..).next();
        blobStore.contains(Iterator.next(..));
        if (if-nez(RemoteConfigBlobStore.contains(..))) goto L_66;
        new ArrayList(..).add(Iterator.next(..));
      L_7f:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_b6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Prefetching ");
        new ArrayList(..).size();
        new StringBuilder(..).append(ArrayList.size(..));
        new StringBuilder(..).append(" remote config blob(s).");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_b6:
        blobFetcher.prefetch(new ArrayList(..));
        return;
    }

    private final void refreshRemoteConfig(boolean p0, String p1, RemoteConfigFetchContext p2, boolean p3) {
        if (if-eqz(disabled)) goto L_27;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_b8;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Remote config is disabled for this session (4xx). Skipping refresh.");
        return;
      L_27:
        dateProvider.getNow();
        isRefreshing.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_65;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_63;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), "Remote config refresh already in progress. Skipping.");
      L_63:
      L_65:
        if (if-eqz(0)) goto L_95;
        LogLevel.DEBUG.isRefreshAttemptCooldownElapsed(new StringBuilder(..));
        if (if-nez(RemoteConfigManager.isRefreshAttemptCooldownElapsed(..))) goto L_95;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_63;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), "Remote config refresh was attempted recently. Skipping stale-gated refresh.");
      L_95:
        if (if-eqz(StringBuilder.toString(..))) goto L_99;
        lastRefreshAttemptAt = new StringBuilder(..);
      L_99:
        isRefreshing.set(1);
        epoch.get();
        if (if-nez(currentAppUserID)) goto L_aa;
      L_aa:
      L_ab:
        LogLevel.DEBUG.fetchContextForRequest("Remote config is disabled for this session (4xx). Skipping refresh.");
        CompletableDeferredKt.a();
        refreshCompletion = CompletableDeferredKt.a(..);
      L_b5:
        if (if-nez(1)) goto L_b9;
      L_b8:
        return;
      L_b9:
        LogLevel.DEBUG.issueConfigRequest(LogWrapperKt.getCurrentLogHandler(..), AtomicInteger.get(..), currentAppUserID, RemoteConfigManager.fetchContextForRequest(..));
        return;
      L_bd:
        throw LogLevel.DEBUG;
    }

    private final boolean releaseGuardIfOwned(int p0) {
        epoch.get();
        if (if-ne(AtomicInteger.get(..), p0)) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_1c;
        isRefreshing.set(0);
        RemoteConfigManager.completeRefresh();
      L_1c:
        return 0;
      L_1e:
        throw this;
    }

    private final Object resolveBlobBytes(RemoteConfigTopic p0, String p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new RemoteConfigManager$resolveBlobBytes$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_50;
        if (if-eq(label, 1)) goto L_42;
        if (if-ne(label, 2)) goto L_3c;
        b.b(result);
      L_3c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_42:
        b.b(result);
      L_50:
        b.b(result);
        if (if-eqz(disabled)) goto L_87;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_86;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config disabled (4xx); skipping read of item '");
        new StringBuilder(..).append(L$1);
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_86:
        return 0;
      L_87:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_c4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Reading remote config blob (topic='");
        RemoteConfigTopic.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("', item='");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("').");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_c4:
        L$0 = db0.g(..);
        L$1 = StringBuilder.toString(..);
        label = 1;
        db0.g(..).committedItem(LogWrapperKt.getCurrentLogHandler(..), StringBuilder.toString(..), "Remote config disabled (4xx); skipping read of item '");
        if (if-ne(RemoteConfigManager.committedItem(..), CoroutineSingletons.d)) goto L_d1;
      L_d1:
        if (if-eqz(RemoteConfigManager.committedItem(..))) goto L_da;
        RemoteConfiguration$ConfigItem.getBlobRef();
      L_da:
      L_db:
        if (if-nez(0)) goto L_10f;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_10e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Remote config item '");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).append("' is missing or has no blob ref; returning null.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_10e:
        return 0;
      L_10f:
        L$0 = db0.g(..);
        L$1 = StringBuilder.toString(..);
        L$2 = LogWrapperKt.getCurrentLogHandler(..);
        label = 2;
        blobFetcher.ensureDownloaded(LogWrapperKt.getCurrentLogHandler(..), "Remote config item '");
        if (if-ne(RemoteConfigBlobFetcher.ensureDownloaded(..), CoroutineSingletons.d)) goto L_120;
      L_11f:
        return CoroutineSingletons.d;
      L_120:
      L_124:
        Boolean.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_193;
        blobStore.read(LogWrapperKt.getCurrentLogHandler(..));
        if (if-eqz(RemoteConfigBlobStore.read(..))) goto L_16c;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_192;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        g.m("Resolved '", StringBuilder.toString(..), "' from remote config blob '", LogWrapperKt.getCurrentLogHandler(..), "' (");
        g.m(..).append(StringBuilder.toString(..));
        g.m(..).append(" bytes).");
        g.m(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
        return RemoteConfigBlobStore.read(..);
      L_16c:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_192;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        db0.k("Remote config blob '", StringBuilder.toString(..), LogWrapperKt.getCurrentLogHandler(..), " bytes).", "' downloaded but read back null.");
        LogHandler.w(db0.g(..), db0.k(..));
      L_192:
        return RemoteConfigBlobStore.read(..);
      L_193:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1b7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        db0.k("Failed to resolve remote config blob '", db0.k(..), LogWrapperKt.getCurrentLogHandler(..), " bytes).", "' downloaded but read back null.");
        LogHandler.w(db0.g(..), db0.k(..));
      L_1b7:
        return 0;
    }

    public final Object awaitTopicAndPrefetchBlobsReady(RemoteConfigTopic p0, nv0 p1) {
        new RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2(this, p0, 0);
        BuildersKt.g(ioDispatcher, new RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2(..), p1);
        return BuildersKt.g(..);
    }

    public final Object blobData(RemoteConfigTopic p0, String p1, Function1 p2, nv0 p3) {
        new RemoteConfigManager$blobData$4(this, p0, p1, p2, 0);
        BuildersKt.g(ioDispatcher, new RemoteConfigManager$blobData$4(..), p3);
        return BuildersKt.g(..);
    }

    public final Object blobData(RemoteConfigTopic p0, String p1, nv0 p2) {
        Intrinsics.h();
        throw 0;
    }

    public final void clearCache(String p0) {
        p0.getClass();
        scope.getCoroutineContext();
        CoroutineContext.get(Job$Key.d);
        if (if-eqz(CoroutineContext.get(..))) goto L_2e;
        CoroutineContext.get(..).p();
        if (if-eqz(Job.p(..))) goto L_2e;
        Job.p(..).iterator();
      L_1e:
        Sequence.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Sequence.iterator(..).next();
        Iterator.next(..).e(0);
      L_2e:
        epoch.incrementAndGet();
        currentAppUserID = p0;
        isRefreshing.set(0);
        lastRefreshedAt = 0;
        lastRefreshAttemptAt = 0;
        RemoteConfigManager.completeRefresh();
        diskCache.clear();
        blobStore.clear();
        sourceProvider.clear();
        generation.incrementAndGet();
        listeners.iterator();
      L_60:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_72;
        Iterable.iterator(..).next();
        Iterator.next(..).onConfigInvalidated(AtomicInteger.incrementAndGet(..));
      L_72:
        return;
      L_74:
        throw Iterable.iterator(..);
    }

    public final void close() {
        CoroutineScopeKt.b(scope, 0);
        isRefreshing.set(0);
        RemoteConfigManager.completeRefresh();
        return;
        throw this;
    }

    public final Object committedTopicAfterInFlightRefresh(RemoteConfigTopic p0, nv0 p1) {
        new RemoteConfigManager$committedTopicAfterInFlightRefresh$2(this, p0, 0);
        BuildersKt.g(ioDispatcher, new RemoteConfigManager$committedTopicAfterInFlightRefresh$2(..), p1);
        return BuildersKt.g(..);
    }

    public final Object committedTopicOrNull(RemoteConfigTopic p0, nv0 p1) {
        new RemoteConfigManager$committedTopicOrNull$2(this, p0, 0);
        BuildersKt.g(ioDispatcher, new RemoteConfigManager$committedTopicOrNull$2(..), p1);
        return BuildersKt.g(..);
    }

    public final int getConfigGeneration() {
        generation.get();
        return AtomicInteger.get(..);
    }

    public final boolean isDisabled() {
        return disabled;
    }

    public final Object mergeItemsBlobData(RemoteConfigTopic p0, Collection p1, Function1 p2, nv0 p3) {
        new RemoteConfigManager$mergeItemsBlobData$4(this, p0, p1, p2, 0);
        BuildersKt.g(ioDispatcher, new RemoteConfigManager$mergeItemsBlobData$4(..), p3);
        return BuildersKt.g(..);
    }

    public final Object mergeItemsBlobData(RemoteConfigTopic p0, Collection p1, nv0 p2) {
        Intrinsics.h();
        throw 0;
    }

    public final void refreshRemoteConfig(boolean p0, String p1, RemoteConfigFetchContext p2) {
        p1.getClass();
        p2.getClass();
        RemoteConfigManager.refreshRemoteConfig(p0, p1, p2, 0);
        return;
    }

    public final void refreshRemoteConfigIfStale(boolean p0, String p1, RemoteConfigFetchContext p2) {
        p1.getClass();
        p2.getClass();
        DateExtensionsKt.isCacheStale(lastRefreshedAt, p0, dateProvider, cacheDurationProvider);
        if (if-eqz(DateExtensionsKt.isCacheStale(..))) goto L_17;
        RemoteConfigManager.refreshRemoteConfig(p0, p1, p2, 1);
        return;
      L_17:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_4e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Committed remote configuration is still fresh; skipping the ");
        p2.getWireName();
        new StringBuilder(..).append(RemoteConfigFetchContext.getWireName(..));
        new StringBuilder(..).append(" refresh.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_4e:
        return;
    }

    public final void registerListener(RemoteConfigCommitListener p0) {
        p0.getClass();
        listeners.add(p0);
        return;
    }

    public final Object topic(RemoteConfigTopic p0, nv0 p1) {
        new RemoteConfigManager$topic$2(this, p0, 0);
        BuildersKt.g(ioDispatcher, new RemoteConfigManager$topic$2(..), p1);
        return BuildersKt.g(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManagerKt
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigManagerKt {
    public static final Map toTopicBlobRefs(Map p0) {
        p0.getClass();
        p0.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_1a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_59;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).values();
        new ArrayList();
        ConfigTopic.values(..).iterator();
      L_3f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_55;
        Iterable.iterator(..).next();
        Iterator.next(..).getBlobRef();
        if (if-eqz(RemoteConfiguration$ConfigItem.getBlobRef(..))) goto L_3f;
        new ArrayList(..).add(RemoteConfiguration$ConfigItem.getBlobRef(..));
      L_55:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new ArrayList(..));
      L_59:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigSource
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigSource {
    private final int priority;
    private final String url;
    private final int weight;

    public RemoteConfigSource(String p0, int p1, int p2) {
        p0.getClass();
        new Object();
        url = p0;
        priority = p1;
        weight = p2;
        return;
    }

    public static RemoteConfigSource copy$default(RemoteConfigSource p0, String p1, int p2, int p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(url, priority, weight);
        return RemoteConfigSource.copy(..);
    }

    public final String component1() {
        return url;
    }

    public final int component2() {
        return priority;
    }

    public final int component3() {
        return weight;
    }

    public final RemoteConfigSource copy(String p0, int p1, int p2) {
        p0.getClass();
        new RemoteConfigSource(p0, p1, p2);
        return new RemoteConfigSource(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(priority, priority)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(weight, weight)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public int getPriority() {
        return priority;
    }

    public final String getUrl() {
        return url;
    }

    public int getWeight() {
        return weight;
    }

    public int hashCode() {
        url.hashCode();
        sx2.a(priority, String.hashCode(..), 31);
        Integer.hashCode(weight);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RemoteConfigSource(url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", priority=");
        new StringBuilder(..).append(priority);
        new StringBuilder(..).append(", weight=");
        db0.l(new StringBuilder(..), weight, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigSourceHandle
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigSourceHandle {
    private final RemoteConfigSourceHandle$Purpose purpose;
    private final RemoteConfigSource source;
    private final int token;

    public RemoteConfigSourceHandle(RemoteConfigSourceHandle$Purpose p0, RemoteConfigSource p1, int p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        purpose = p0;
        source = p1;
        token = p2;
        return;
    }

    public static RemoteConfigSourceHandle copy$default(RemoteConfigSourceHandle p0, RemoteConfigSourceHandle$Purpose p1, RemoteConfigSource p2, int p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(purpose, source, token);
        return RemoteConfigSourceHandle.copy(..);
    }

    public final RemoteConfigSourceHandle$Purpose component1() {
        return purpose;
    }

    public final RemoteConfigSource component2() {
        return source;
    }

    public final int component3() {
        return token;
    }

    public final RemoteConfigSourceHandle copy(RemoteConfigSourceHandle$Purpose p0, RemoteConfigSource p1, int p2) {
        p0.getClass();
        p1.getClass();
        new RemoteConfigSourceHandle(p0, p1, p2);
        return new RemoteConfigSourceHandle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(purpose, purpose)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(source, source);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(token, token)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final RemoteConfigSourceHandle$Purpose getPurpose() {
        return purpose;
    }

    public final RemoteConfigSource getSource() {
        return source;
    }

    public final int getToken() {
        return token;
    }

    public final String getUrl() {
        source.getUrl();
        return RemoteConfigSource.getUrl(..);
    }

    public int hashCode() {
        purpose.hashCode();
        source.hashCode();
        Integer.hashCode(token);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RemoteConfigSourceHandle(purpose=");
        new StringBuilder(..).append(purpose);
        new StringBuilder(..).append(", source=");
        new StringBuilder(..).append(source);
        new StringBuilder(..).append(", token=");
        db0.l(new StringBuilder(..), token, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigSourceProvider
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public abstract class RemoteConfigSourceProvider {
    public static void access$clear$jd(RemoteConfigSourceProvider p0) {
        p0.clear();
        return;
    }

    public static RemoteConfigSourceHandle access$currentAPISource$jd(RemoteConfigSourceProvider p0) {
        p0.currentAPISource();
        return RemoteConfigSourceProvider.currentAPISource(..);
    }

    public void clear() {
        return;
    }

    public RemoteConfigSourceHandle currentAPISource() {
        RemoteConfigSourceProvider.getCurrent(RemoteConfigSourceHandle$Purpose.API);
        return RemoteConfigSourceProvider.getCurrent(..);
    }

    public abstract RemoteConfigSourceHandle getCurrent(RemoteConfigSourceHandle$Purpose p0) {
        // native or abstract
    }

    public abstract void reportUnhealthy(RemoteConfigSourceHandle p0) {
        // native or abstract
    }

    public abstract void restart(RemoteConfigSourceHandle$Purpose p0) {
        // native or abstract
    }

    public abstract boolean restartIfExhausted(RemoteConfigSourceHandle$Purpose p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigTopic
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigTopic extends Enum {
    private static final RemoteConfigTopic[] $VALUES;
    public static final RemoteConfigTopic Audiences;
    public static final RemoteConfigTopic CheckpointRules;
    public static final RemoteConfigTopic Sources;
    public static final RemoteConfigTopic UiConfig;
    public static final RemoteConfigTopic Workflows;
    private final String wireName;

    private static final RemoteConfigTopic[] $values() {
        return v0;
    }

    static <clinit>() {
        new RemoteConfigTopic("Workflows", 0, "workflows");
        Workflows = new RemoteConfigTopic(..);
        new RemoteConfigTopic("UiConfig", 1, "ui_config");
        UiConfig = new RemoteConfigTopic(..);
        new RemoteConfigTopic("Sources", 2, "sources");
        Sources = new RemoteConfigTopic(..);
        new RemoteConfigTopic("CheckpointRules", 3, "checkpoint_rules");
        CheckpointRules = new RemoteConfigTopic(..);
        new RemoteConfigTopic("Audiences", 4, "audiences");
        Audiences = new RemoteConfigTopic(..);
        RemoteConfigTopic.$values();
        $VALUES = RemoteConfigTopic.$values(..);
        return;
    }

    private RemoteConfigTopic(String p0, int p1, String p2) {
        new Enum(p0, p1);
        wireName = p2;
        return;
    }

    public static RemoteConfigTopic valueOf(String p0) {
        Enum.valueOf(RemoteConfigTopic.class, p0);
        return Enum.valueOf(..);
    }

    public static RemoteConfigTopic[] values() {
        RemoteConfigTopic.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getWireName() {
        return wireName;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigTopicStore
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public abstract class RemoteConfigTopicStore {
    public abstract ConfigTopic topic(RemoteConfigTopic p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigUtils
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigUtils {
    public static final RemoteConfigUtils INSTANCE = null;
    private static final int REF_HASH_BYTES = 24;
    private static final Regex REF_REGEX = null;
    private static final String SHA_256_ALGORITHM = "SHA-256";

    static <clinit>() {
        new RemoteConfigUtils();
        INSTANCE = new RemoteConfigUtils(..);
        new Regex("^[A-Za-z0-9_-]{32}$");
        REF_REGEX = new Regex(..);
        return;
    }

    private RemoteConfigUtils() {
        new Object();
        return;
    }

    public final String contentAddressRef(byte[] p0) {
        p0.getClass();
        MessageDigest.getInstance("SHA-256");
        MessageDigest.getInstance(..).digest(p0);
        MessageDigest.digest(..).getClass();
        Arrays.copyOf(MessageDigest.digest(..), 24);
        Base64.encodeToString(Arrays.copyOf(..), 11);
        Base64.encodeToString(..).getClass();
        return Base64.encodeToString(..);
    }

    public final boolean isValidRef(String p0) {
        p0.getClass();
        RemoteConfigUtils.REF_REGEX.e(p0);
        return Regex.e(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfiguration {
    private static final KSerializer[] $childSerializers;
    public static final RemoteConfiguration$Companion Companion;
    private final List activeTopics;
    private final String appUuid;
    private final String domain;
    private final String manifest;
    private final List prefetchBlobs;
    private final String stateHash;
    private final List subdomains;
    private final Map topics;

    static <clinit>() {
        new RemoteConfiguration$Companion(0);
        Companion = new RemoteConfiguration$Companion(..);
        new ep(bw5.a, 0);
        new ep(bw5.a, 0);
        new ep(bw5.a, 0);
        new kb2(bw5.a, ConfigTopicSerializer.INSTANCE, 1);
        $childSerializers = 8;
        return;
    }

    public RemoteConfiguration(int p0, String p1, List p2, String p3, String p4, List p5, List p6, Map p7, String p8, ih5 p9) {
        if (if-ne(9, p9)) goto L_4f;
        new Object();
        domain = p1;
        if (if-nez(p1)) goto L_15;
        subdomains = EmptyList.d;
      L_15:
        subdomains = p2;
      L_17:
        if (if-nez(EmptyList.d)) goto L_1e;
        appUuid = 0;
      L_1e:
        appUuid = p3;
      L_20:
        manifest = p4;
        if (if-nez(EmptyList.d)) goto L_2b;
        activeTopics = EmptyList.d;
      L_2b:
        activeTopics = p5;
      L_2d:
        if (if-nez(EmptyList.d)) goto L_36;
        prefetchBlobs = EmptyList.d;
      L_36:
        prefetchBlobs = p6;
      L_38:
        if (if-nez(EmptyList.d)) goto L_43;
        c.c();
        topics = c.c(..);
      L_43:
        topics = p7;
      L_45:
        if (if-nez(p0)) goto L_4c;
        stateHash = 0;
        return;
      L_4c:
        stateHash = p8;
        return;
      L_4f:
        RemoteConfiguration$$serializer.getDescriptor();
        de4.H(p0, 9, RemoteConfiguration$$serializer.getDescriptor(..));
        throw 0;
    }

    public RemoteConfiguration(String p0, List p1, String p2, String p3, List p4, List p5, Map p6, String p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        domain = p0;
        subdomains = p1;
        appUuid = p2;
        manifest = p3;
        activeTopics = p4;
        prefetchBlobs = p5;
        topics = p6;
        stateHash = p7;
        return;
    }

    public RemoteConfiguration(String p0, List p1, String p2, String p3, List p4, List p5, Map p6, String p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_8;
      L_8:
        if (if-eqz(EmptyList.d)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(EmptyList.d)) goto L_19;
      L_19:
      L_1a:
        if (if-eqz(EmptyList.d)) goto L_22;
      L_22:
      L_23:
        if (if-eqz(EmptyList.d)) goto L_2d;
        c.c();
      L_2d:
      L_2f:
        if (if-eqz(c.c(..))) goto L_38;
      L_38:
      L_3d:
        new RemoteConfiguration(p0, EmptyList.d, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return RemoteConfiguration.$childSerializers;
    }

    public static RemoteConfiguration copy$default(RemoteConfiguration p0, String p1, List p2, String p3, String p4, List p5, List p6, Map p7, String p8, int p9, Object p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p10)) goto L_12;
      L_12:
        if (if-eqz(p10)) goto L_18;
      L_18:
        if (if-eqz(p10)) goto L_1e;
      L_1e:
        if (if-eqz(p10)) goto L_24;
      L_24:
        if (if-eqz(p10)) goto L_2a;
      L_2a:
        if (if-eqz(p9)) goto L_30;
      L_30:
        p0.copy(domain, subdomains, appUuid, manifest, activeTopics, prefetchBlobs, topics, stateHash);
        return RemoteConfiguration.copy(..);
    }

    public static void getActiveTopics$annotations() {
        return;
    }

    public static void getAppUuid$annotations() {
        return;
    }

    public static void getPrefetchBlobs$annotations() {
        return;
    }

    public static void getStateHash$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(RemoteConfiguration p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, domain);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f;
      L_f:
        Intrinsics.c(subdomains, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_23;
      L_19:
        p1.V(p2, 1, EmptyList.d, subdomains);
      L_23:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2a;
      L_2a:
        if (if-eqz(appUuid)) goto L_36;
      L_2e:
        p1.A(p2, 2, bw5.a, appUuid);
      L_36:
        p1.U(p2, 3, manifest);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_43;
      L_43:
        Intrinsics.c(activeTopics, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_57;
      L_4d:
        p1.V(p2, 4, EmptyList.d, activeTopics);
      L_57:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5e;
      L_5e:
        Intrinsics.c(prefetchBlobs, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_72;
      L_68:
        p1.V(p2, 5, EmptyList.d, prefetchBlobs);
      L_72:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_79;
      L_79:
        c.c();
        Intrinsics.c(topics, c.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_8f;
      L_85:
        p1.V(p2, 6, RemoteConfiguration.$childSerializers, topics);
      L_8f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_96;
      L_96:
        if (if-eqz(stateHash)) goto L_a2;
      L_9a:
        p1.A(p2, 7, bw5.a, stateHash);
      L_a2:
        return;
    }

    public final String component1() {
        return domain;
    }

    public final List component2() {
        return subdomains;
    }

    public final String component3() {
        return appUuid;
    }

    public final String component4() {
        return manifest;
    }

    public final List component5() {
        return activeTopics;
    }

    public final List component6() {
        return prefetchBlobs;
    }

    public final Map component7() {
        return topics;
    }

    public final String component8() {
        return stateHash;
    }

    public final RemoteConfiguration copy(String p0, List p1, String p2, String p3, List p4, List p5, Map p6, String p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new RemoteConfiguration(p0, p1, p2, p3, p4, p5, p6, p7);
        return new RemoteConfiguration(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(domain, domain);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(subdomains, subdomains);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(appUuid, appUuid);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(manifest, manifest);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(activeTopics, activeTopics);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(prefetchBlobs, prefetchBlobs);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(topics, topics);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(stateHash, stateHash);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        return 1;
    }

    public final List getActiveTopics() {
        return activeTopics;
    }

    public final String getAppUuid() {
        return appUuid;
    }

    public final String getDomain() {
        return domain;
    }

    public final String getManifest() {
        return manifest;
    }

    public final List getPrefetchBlobs() {
        return prefetchBlobs;
    }

    public final String getStateHash() {
        return stateHash;
    }

    public final List getSubdomains() {
        return subdomains;
    }

    public final Map getTopics() {
        return topics;
    }

    public int hashCode() {
        domain.hashCode();
        xp5.d(String.hashCode(..), 31, subdomains);
        if (if-nez(appUuid)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        xp5.f(xp5.d(..), manifest, 31);
        xp5.d(xp5.f(..), 31, activeTopics);
        xp5.d(xp5.d(..), 31, prefetchBlobs);
        xp5.h(topics, xp5.d(..), 31);
        if (if-nez(stateHash)) goto L_39;
      L_39:
        stateHash.hashCode();
      L_3d:
        return xp5.h(..);
    }

    public String toString() {
        new StringBuilder("RemoteConfiguration(domain=");
        new StringBuilder(..).append(domain);
        new StringBuilder(..).append(", subdomains=");
        new StringBuilder(..).append(subdomains);
        new StringBuilder(..).append(", appUuid=");
        new StringBuilder(..).append(appUuid);
        new StringBuilder(..).append(", manifest=");
        new StringBuilder(..).append(manifest);
        new StringBuilder(..).append(", activeTopics=");
        new StringBuilder(..).append(activeTopics);
        new StringBuilder(..).append(", prefetchBlobs=");
        new StringBuilder(..).append(prefetchBlobs);
        new StringBuilder(..).append(", topics=");
        new StringBuilder(..).append(topics);
        new StringBuilder(..).append(", stateHash=");
        sx2.r(new StringBuilder(..), stateHash, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigurationKt
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigurationKt {
    private static final KSerializer configItemMapSerializer;

    static <clinit>() {
        np3.H0(yv5.a);
        RemoteConfiguration$ConfigItem$Companion.serializer();
        np3.e(bw5.a, RemoteConfiguration$ConfigItem$Companion.serializer(..));
        configItemMapSerializer = np3.e(..);
        return;
    }

    public static final KSerializer access$getConfigItemMapSerializer$p() {
        return RemoteConfigurationKt.configItemMapSerializer;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.SourceFailover
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class SourceFailover {
    private final RemoteConfigSourceHandle$Purpose purpose;
    private final WeightedSourceSelector selector;
    private int token;

    public SourceFailover(RemoteConfigSourceHandle$Purpose p0, List p1, Random p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        purpose = p0;
        new WeightedSourceSelector(p1, p2);
        selector = new WeightedSourceSelector(..);
        token = p3;
        return;
    }

    public SourceFailover(RemoteConfigSourceHandle$Purpose p0, List p1, Random p2, int p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new SourceFailover(p0, p1, p2, 0);
        return;
    }

    public final RemoteConfigSourceHandle getCurrent() {
        selector.getCurrent();
        if (if-eqz(WeightedSourceSelector.getCurrent(..))) goto L_14;
        new RemoteConfigSourceHandle(purpose, WeightedSourceSelector.getCurrent(..), token);
        return new RemoteConfigSourceHandle(..);
      L_14:
        return 0;
    }

    public final int getCurrentToken() {
        return token;
    }

    public final boolean reportUnhealthy(RemoteConfigSourceHandle p0) {
        p0.getClass();
        p0.getToken();
        if (if-eq(RemoteConfigSourceHandle.getToken(..), token)) goto L_d;
        return 0;
      L_d:
        selector.advance();
        token = token;
        return 1;
    }

    public final void restart() {
        selector.reset();
        token = token;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.WeightedSource
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public abstract class WeightedSource {
    public abstract int getPriority() {
        // native or abstract
    }

    public abstract int getWeight() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.WeightedSourceSelector
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class WeightedSourceSelector {
    private static final WeightedSourceSelector$Companion Companion;
    private WeightedSource current;
    private Iterator iterator;
    private final List orderedSources;

    static <clinit>() {
        new WeightedSourceSelector$Companion(0);
        Companion = new WeightedSourceSelector$Companion(..);
        return;
    }

    public WeightedSourceSelector(List p0, Random p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        WeightedSourceSelector.Companion.computeOrder(p0, p1);
        orderedSources = WeightedSourceSelector$Companion.computeOrder(..);
        List.iterator();
        iterator = List.iterator(..);
        new Object(..).nextOrNull();
        current = WeightedSourceSelector.nextOrNull(..);
        return;
    }

    public WeightedSourceSelector(List p0, Random p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        new WeightedSourceSelector(p0, Random.d);
        return;
    }

    public static final WeightedSourceSelector$Companion access$getCompanion$p() {
        return WeightedSourceSelector.Companion;
    }

    private final WeightedSource nextOrNull() {
        iterator.hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11;
        iterator.next();
        return Iterator.next(..);
      L_11:
        return 0;
    }

    public final WeightedSource advance() {
        WeightedSourceSelector.nextOrNull();
        current = WeightedSourceSelector.nextOrNull(..);
        return WeightedSourceSelector.nextOrNull(..);
    }

    public final WeightedSource getCurrent() {
        return current;
    }

    public final void reset() {
        orderedSources.iterator();
        iterator = List.iterator(..);
        WeightedSourceSelector.nextOrNull();
        current = WeightedSourceSelector.nextOrNull(..);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigTopic$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class ConfigTopic$Companion {
    private ConfigTopic$Companion() {
        new Object();
        return;
    }

    public ConfigTopic$Companion(DefaultConstructorMarker p0) {
        new ConfigTopic$Companion();
        return;
    }

    public static final String access$computeHash(ConfigTopic$Companion p0, Map p1) {
        p0.computeHash(p1);
        return ConfigTopic$Companion.computeHash(..);
    }

    private final b canonicalize(b p0) {
        if (if-eqz(this)) goto L_59;
        d.entrySet();
        new ConfigTopic$Companion$canonicalize$$inlined$sortedBy$1();
        CollectionsKt.i0(Map.entrySet(..), new ConfigTopic$Companion$canonicalize$$inlined$sortedBy$1(..));
        ok0.p(CollectionsKt.i0(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_26;
      L_26:
        new LinkedHashMap(16);
        CollectionsKt.i0(..).iterator();
      L_2f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        ConfigTopic.access$getCompanion$p();
        Iterator.next(..).getValue();
        ConfigTopic$Companion.canonicalize(Map$Entry.getValue(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), ConfigTopic$Companion.canonicalize(..));
      L_51:
        new Object();
        d = new LinkedHashMap(..);
        return new Object(..);
      L_59:
        if (if-eqz(new Object(..))) goto L_8e;
        ok0.p(ConfigTopic$Companion.canonicalize(..), new LinkedHashMap(..));
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_6c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_84;
        Iterable.iterator(..).next();
        ConfigTopic.access$getCompanion$p();
        ConfigTopic$Companion.canonicalize(Iterator.next(..));
        new ArrayList(..).add(ConfigTopic$Companion.canonicalize(..));
      L_84:
        new Object();
        d = new ArrayList(..);
        VarHandle.storeStoreFence();
      L_8e:
        return new Object(..);
    }

    private final String computeHash(Map p0) {
        JsonProvider.Companion.getDefaultJson();
        RemoteConfigurationKt.access$getConfigItemMapSerializer$p();
        xu2.c(RemoteConfigurationKt.access$getConfigItemMapSerializer$p(..), p0);
        ConfigTopic$Companion.canonicalize(xu2.c(..));
        Object.toString();
        ConfigTopic$Companion.sha256Hex(Object.toString(..));
        return ConfigTopic$Companion.sha256Hex(..);
    }

    private final String sha256Hex(String p0) {
        MessageDigest.getInstance("SHA-256");
        p0.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        MessageDigest.getInstance(..).digest(String.getBytes(..));
        MessageDigest.digest(..).getClass();
        yp.E(MessageDigest.digest(..), ConfigTopic$Companion$sha256Hex$1.INSTANCE);
        return yp.E(..);
    }

    public final KSerializer serializer() {
        return ConfigTopicSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigTopic$Companion$canonicalize$$inlined$sortedBy$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class ConfigTopic$Companion$canonicalize$$inlined$sortedBy$1 {
    public ConfigTopic$Companion$canonicalize$$inlined$sortedBy$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p0.getKey();
        p1.getKey();
        jm0.a(Map$Entry.getKey(..), Map$Entry.getKey(..));
        return jm0.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigTopic$Companion$sha256Hex$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class ConfigTopic$Companion$sha256Hex$1 extends Lambda {
    public static final ConfigTopic$Companion$sha256Hex$1 INSTANCE;

    static <clinit>() {
        new ConfigTopic$Companion$sha256Hex$1();
        INSTANCE = new ConfigTopic$Companion$sha256Hex$1(..);
        return;
    }

    public ConfigTopic$Companion$sha256Hex$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(byte p0) {
        Integer.valueOf(this);
        Arrays.copyOf(v0, 1);
        String.format("%02x", Arrays.copyOf(..));
        return String.format(..);
    }

    public Object invoke(Object p0) {
        p0.byteValue();
        ConfigTopic$Companion$sha256Hex$1.invoke(Number.byteValue(..));
        return ConfigTopic$Companion$sha256Hex$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.ConfigTopic$contentHash$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class ConfigTopic$contentHash$2 extends Lambda {
    final ConfigTopic this$0;

    public ConfigTopic$contentHash$2(ConfigTopic p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ConfigTopic$contentHash$2.invoke();
        return ConfigTopic$contentHash$2.invoke(..);
    }

    public final String invoke() {
        ConfigTopic.access$getCompanion$p();
        this$0.getItems();
        ConfigTopic$Companion.access$computeHash(ConfigTopic.access$getCompanion$p(..), ConfigTopic.getItems(..));
        return ConfigTopic$Companion.access$computeHash(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.DefaultRemoteConfigSourceProvider$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class DefaultRemoteConfigSourceProvider$Companion {
    private DefaultRemoteConfigSourceProvider$Companion() {
        new Object();
        return;
    }

    public DefaultRemoteConfigSourceProvider$Companion(DefaultConstructorMarker p0) {
        new DefaultRemoteConfigSourceProvider$Companion();
        return;
    }

    private final Integer int(c p0, String p1) {
        p0.get(p1);
        if (if-eqz(p0)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_14;
        vv2.f(0);
        return vv2.f(..);
      L_14:
        return 0;
    }

    private final String string(c p0, String p1) {
        p0.get(p1);
        if (if-eqz(p0)) goto L_c;
      L_c:
      L_d:
        if (if-eqz(0)) goto L_1e;
        0.b();
        if (if-eqz(d.b(..))) goto L_16;
      L_16:
      L_17:
        if (if-eqz(0)) goto L_1e;
        0.a();
        return d.a(..);
      L_1e:
        return 0;
    }

    public final List dedupe(List p0) {
        p0.getClass();
        new LinkedHashMap();
        p0.iterator();
      L_c:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9e;
        List.iterator(..).next();
        Iterator.next(..).getUrl();
        new LinkedHashMap(..).get(RemoteConfigSource.getUrl(..));
        if (if-nez(LinkedHashMap.get(..))) goto L_2c;
        Iterator.next(..).getUrl();
        new LinkedHashMap(..).put(RemoteConfigSource.getUrl(..), Iterator.next(..));
      L_2c:
        Iterator.next(..).getPriority();
        RemoteConfigSource.getUrl(..).getPriority();
        if (if-ne(RemoteConfigSource.getPriority(..), RemoteConfigSource.getPriority(..))) goto L_40;
        Iterator.next(..).getWeight();
        RemoteConfigSource.getUrl(..).getWeight();
        if (if-eq(RemoteConfigSource.getWeight(..), RemoteConfigSource.getWeight(..))) goto L_77;
      L_40:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_77;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Found remote config sources sharing the same URL with conflicting priority/weight (");
        Iterator.next(..).getUrl();
        new StringBuilder(..).append(RemoteConfigSource.getUrl(..));
        new StringBuilder(..).append("). Keeping the highest-priority one (lowest priority number), tie-broken by weight.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_77:
        Iterator.next(..).getPriority();
        RemoteConfigSource.getUrl(..).getPriority();
        if (if-lt(RemoteConfigSource.getPriority(..), RemoteConfigSource.getPriority(..))) goto L_95;
        Iterator.next(..).getPriority();
        RemoteConfigSource.getUrl(..).getPriority();
        if (if-ne(RemoteConfigSource.getPriority(..), RemoteConfigSource.getPriority(..))) goto L_c;
        Iterator.next(..).getWeight();
        RemoteConfigSource.getUrl(..).getWeight();
        if (if-le(RemoteConfigSource.getWeight(..), RemoteConfigSource.getWeight(..))) goto L_c;
      L_95:
        Iterator.next(..).getUrl();
        new LinkedHashMap(..).put(RemoteConfigSource.getUrl(..), Iterator.next(..));
      L_9e:
        new LinkedHashMap(..).values();
        LinkedHashMap.values(..).getClass();
        CollectionsKt.n0(LinkedHashMap.values(..));
        return CollectionsKt.n0(..);
    }

    public final List parseSources(ConfigTopic p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        if (if-eqz(p0)) goto L_20;
        p0.get(p1);
        if (if-eqz(ConfigTopic.get(..))) goto L_20;
        ConfigTopic.get(..).getMetadata();
        if (if-eqz(RemoteConfiguration$ConfigItem.getMetadata(..))) goto L_20;
        c.get("sources");
      L_20:
      L_21:
        if (if-eqz("sources")) goto L_28;
      L_28:
      L_29:
        if (if-nez(0)) goto L_2e;
        return EmptyList.d;
      L_2e:
        new ArrayList();
        0.iterator();
      L_37:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_85;
        Iterable.iterator(..).next();
        if (if-eqz(v1)) goto L_4a;
      L_4a:
      L_4b:
        if (if-nez(EmptyList.d)) goto L_4f;
      L_4d:
      L_4f:
        DefaultRemoteConfigSourceProvider.access$getCompanion$p();
        DefaultRemoteConfigSourceProvider$Companion.string(EmptyList.d, p2);
        if (if-nez(DefaultRemoteConfigSourceProvider$Companion.string(..))) goto L_5a;
      L_5a:
        DefaultRemoteConfigSourceProvider.access$getCompanion$p();
        DefaultRemoteConfigSourceProvider$Companion.int(EmptyList.d, "priority");
        if (if-eqz(DefaultRemoteConfigSourceProvider$Companion.int(..))) goto L_4d;
        Integer.intValue();
        DefaultRemoteConfigSourceProvider.access$getCompanion$p();
        DefaultRemoteConfigSourceProvider$Companion.int(EmptyList.d, "weight");
        if (if-eqz(DefaultRemoteConfigSourceProvider$Companion.int(..))) goto L_4d;
        Integer.intValue();
        new RemoteConfigSource(DefaultRemoteConfigSourceProvider$Companion.string(..), Integer.intValue(..), Integer.intValue(..));
      L_7f:
        if (if-eqz(new RemoteConfigSource(..))) goto L_37;
        new ArrayList(..).add(new RemoteConfigSource(..));
      L_85:
        return new ArrayList(..);
    }

    public final List sourcesFor(ConfigTopic p0, RemoteConfigSourceHandle$Purpose p1) {
        p1.getClass();
        p1.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1f;
        if (if-ne(Enum.ordinal(..), 2)) goto L_1a;
        DefaultRemoteConfigSourceProvider$Companion.parseSources(p0, "blob", "url_format");
        return DefaultRemoteConfigSourceProvider$Companion.parseSources(..);
      L_1a:
        ra0.d();
        return 0;
      L_1f:
        0.parseSources(p0, "api", "url");
        Collection.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_31;
        DefaultRemoteConfigSourceProvider.access$getDEFAULT_API_SOURCES$cp();
      L_31:
        return DefaultRemoteConfigSourceProvider.access$getDEFAULT_API_SOURCES$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.PersistedRemoteConfigurationState$$serializer
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class PersistedRemoteConfigurationState$$serializer {
    public static final PersistedRemoteConfigurationState$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PersistedRemoteConfigurationState$$serializer();
        INSTANCE = new PersistedRemoteConfigurationState$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.remoteconfig.PersistedRemoteConfigurationState", new PersistedRemoteConfigurationState$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("domain", 0);
        PluginGeneratedSerialDescriptor.j("manifest", 0);
        PluginGeneratedSerialDescriptor.j("activeTopics", 1);
        PluginGeneratedSerialDescriptor.j("prefetchBlobs", 1);
        PluginGeneratedSerialDescriptor.j("topics", 1);
        PluginGeneratedSerialDescriptor.j("lastRefreshTime", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PersistedRemoteConfigurationState$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PersistedRemoteConfigurationState.access$get$childSerializers$cp();
        np3.H(uj3.a);
        return 6;
    }

    public PersistedRemoteConfigurationState deserialize(Decoder p0) {
        p0.getClass();
        PersistedRemoteConfigurationState$$serializer.getDescriptor();
        p0.a(PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        PersistedRemoteConfigurationState.access$get$childSerializers$cp();
      L_1a:
        if (if-eqz(1)) goto L_71;
        Decoder.a(..).u(PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PersistedRemoteConfigurationState$$serializer.getDescriptor(..), 5, uj3.a, 0);
        Decoder.a(..).c0(PersistedRemoteConfigurationState$$serializer.getDescriptor(..), 4, 5, 0);
        Decoder.a(..).c0(PersistedRemoteConfigurationState$$serializer.getDescriptor(..), 3, 5, 0);
        Decoder.a(..).c0(PersistedRemoteConfigurationState$$serializer.getDescriptor(..), 2, 5, 0);
        Decoder.a(..).r(PersistedRemoteConfigurationState$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(PersistedRemoteConfigurationState$$serializer.getDescriptor(..), 0);
      L_71:
        Decoder.a(..).b(PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        new PersistedRemoteConfigurationState(0, kp0.r(..), kp0.r(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new PersistedRemoteConfigurationState(..);
    }

    public Object deserialize(Decoder p0) {
        PersistedRemoteConfigurationState$$serializer.deserialize(p0);
        return PersistedRemoteConfigurationState$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PersistedRemoteConfigurationState$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PersistedRemoteConfigurationState p1) {
        p0.getClass();
        p1.getClass();
        PersistedRemoteConfigurationState$$serializer.getDescriptor();
        p0.a(PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        PersistedRemoteConfigurationState.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        Encoder.a(..).b(PersistedRemoteConfigurationState$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PersistedRemoteConfigurationState$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.PersistedRemoteConfigurationState$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class PersistedRemoteConfigurationState$Companion {
    private PersistedRemoteConfigurationState$Companion() {
        new Object();
        return;
    }

    public PersistedRemoteConfigurationState$Companion(DefaultConstructorMarker p0) {
        new PersistedRemoteConfigurationState$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PersistedRemoteConfigurationState$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$1$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$1$1 extends SuspendLambda {
    int label;
    final RemoteConfigBlobFetcher this$0;

    public RemoteConfigBlobFetcher$1$1(RemoteConfigBlobFetcher p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigBlobFetcher$1$1(this$0, p1);
        return new RemoteConfigBlobFetcher$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigBlobFetcher$1$1.invoke(p0, p1);
        return RemoteConfigBlobFetcher$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigBlobFetcher$1$1.create(p0, p1);
        RemoteConfigBlobFetcher$1$1.invokeSuspend(Unit.a);
        return RemoteConfigBlobFetcher$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        RemoteConfigBlobFetcher.access$runWorker(this$0, 0);
        if (if-ne(RemoteConfigBlobFetcher.access$runWorker(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$Companion {
    private RemoteConfigBlobFetcher$Companion() {
        new Object();
        return;
    }

    public RemoteConfigBlobFetcher$Companion(DefaultConstructorMarker p0) {
        new RemoteConfigBlobFetcher$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$DownloadOutcome
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$DownloadOutcome extends Enum {
    private static final RemoteConfigBlobFetcher$DownloadOutcome[] $VALUES;
    public static final RemoteConfigBlobFetcher$DownloadOutcome BLOB_UNAVAILABLE;
    public static final RemoteConfigBlobFetcher$DownloadOutcome SOURCE_UNHEALTHY;
    public static final RemoteConfigBlobFetcher$DownloadOutcome SUCCESS;

    private static final RemoteConfigBlobFetcher$DownloadOutcome[] $values() {
        return v0;
    }

    static <clinit>() {
        new RemoteConfigBlobFetcher$DownloadOutcome("SUCCESS", 0);
        SUCCESS = new RemoteConfigBlobFetcher$DownloadOutcome(..);
        new RemoteConfigBlobFetcher$DownloadOutcome("SOURCE_UNHEALTHY", 1);
        SOURCE_UNHEALTHY = new RemoteConfigBlobFetcher$DownloadOutcome(..);
        new RemoteConfigBlobFetcher$DownloadOutcome("BLOB_UNAVAILABLE", 2);
        BLOB_UNAVAILABLE = new RemoteConfigBlobFetcher$DownloadOutcome(..);
        RemoteConfigBlobFetcher$DownloadOutcome.$values();
        $VALUES = RemoteConfigBlobFetcher$DownloadOutcome.$values(..);
        return;
    }

    private RemoteConfigBlobFetcher$DownloadOutcome(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static RemoteConfigBlobFetcher$DownloadOutcome valueOf(String p0) {
        Enum.valueOf(RemoteConfigBlobFetcher$DownloadOutcome.class, p0);
        return Enum.valueOf(..);
    }

    public static RemoteConfigBlobFetcher$DownloadOutcome[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$PendingDownload
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$PendingDownload {
    private final List awaiters;
    private RemoteConfigBlobFetcher$Priority priority;
    private final String ref;
    private long seq;

    public RemoteConfigBlobFetcher$PendingDownload(String p0, RemoteConfigBlobFetcher$Priority p1, long p2, List p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Object();
        ref = p0;
        priority = p1;
        seq = p2;
        awaiters = p3;
        return;
    }

    public RemoteConfigBlobFetcher$PendingDownload(String p0, RemoteConfigBlobFetcher$Priority p1, long p2, List p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_9;
        new ArrayList();
      L_9:
        new RemoteConfigBlobFetcher$PendingDownload(p0, p1, p2, v4, new ArrayList(..));
        return;
    }

    public final List getAwaiters() {
        return awaiters;
    }

    public final RemoteConfigBlobFetcher$Priority getPriority() {
        return priority;
    }

    public final String getRef() {
        return ref;
    }

    public final long getSeq() {
        return seq;
    }

    public final void setPriority(RemoteConfigBlobFetcher$Priority p0) {
        p0.getClass();
        priority = p0;
        return;
    }

    public final void setSeq(long p0) {
        seq = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$Priority
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$Priority extends Enum {
    private static final RemoteConfigBlobFetcher$Priority[] $VALUES;
    public static final RemoteConfigBlobFetcher$Priority HIGH;
    public static final RemoteConfigBlobFetcher$Priority LOW;

    private static final RemoteConfigBlobFetcher$Priority[] $values() {
        return v0;
    }

    static <clinit>() {
        new RemoteConfigBlobFetcher$Priority("LOW", 0);
        LOW = new RemoteConfigBlobFetcher$Priority(..);
        new RemoteConfigBlobFetcher$Priority("HIGH", 1);
        HIGH = new RemoteConfigBlobFetcher$Priority(..);
        RemoteConfigBlobFetcher$Priority.$values();
        $VALUES = RemoteConfigBlobFetcher$Priority.$values(..);
        return;
    }

    private RemoteConfigBlobFetcher$Priority(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static RemoteConfigBlobFetcher$Priority valueOf(String p0) {
        Enum.valueOf(RemoteConfigBlobFetcher$Priority.class, p0);
        return Enum.valueOf(..);
    }

    public static RemoteConfigBlobFetcher$Priority[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$ensureDownloaded$4
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$ensureDownloaded$4 extends SuspendLambda {
    final List $refs;
    private Object L$0;
    int label;
    final RemoteConfigBlobFetcher this$0;

    public RemoteConfigBlobFetcher$ensureDownloaded$4(List p0, RemoteConfigBlobFetcher p1, nv0 p2) {
        $refs = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigBlobFetcher$ensureDownloaded$4($refs, this$0, p1);
        L$0 = p0;
        return new RemoteConfigBlobFetcher$ensureDownloaded$4(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigBlobFetcher$ensureDownloaded$4.invoke(p0, p1);
        return RemoteConfigBlobFetcher$ensureDownloaded$4.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigBlobFetcher$ensureDownloaded$4.create(p0, p1);
        RemoteConfigBlobFetcher$ensureDownloaded$4.invokeSuspend(Unit.a);
        return RemoteConfigBlobFetcher$ensureDownloaded$4.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        ok0.p($refs, 10);
        new ArrayList(ok0.p(..));
        $refs.iterator();
      L_2e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_48;
        Iterable.iterator(..).next();
        new RemoteConfigBlobFetcher$ensureDownloaded$4$1$1(this$0, Iterator.next(..), 0);
        BuildersKt.b(L$0, 0, new RemoteConfigBlobFetcher$ensureDownloaded$4$1$1(..), 3);
        new ArrayList(..).add(BuildersKt.b(..));
      L_48:
        label = 1;
        AwaitKt.a(new ArrayList(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(AwaitKt.a(..), CoroutineSingletons.d)) goto L_51;
        return CoroutineSingletons.d;
      L_51:
        if (if-eqz("call to 'resume' before 'invoke' with coroutine")) goto L_61;
        AwaitKt.a(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_61;
      L_61:
        AwaitKt.a(..).iterator();
      L_65:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_78;
        Iterable.iterator(..).next();
        Iterator.next(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_65;
      L_78:
        Boolean.valueOf(0);
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$ensureDownloaded$4$1$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$ensureDownloaded$4$1$1 extends SuspendLambda {
    final String $it;
    int label;
    final RemoteConfigBlobFetcher this$0;

    public RemoteConfigBlobFetcher$ensureDownloaded$4$1$1(RemoteConfigBlobFetcher p0, String p1, nv0 p2) {
        this$0 = p0;
        $it = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigBlobFetcher$ensureDownloaded$4$1$1(this$0, $it, p1);
        return new RemoteConfigBlobFetcher$ensureDownloaded$4$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigBlobFetcher$ensureDownloaded$4$1$1.invoke(p0, p1);
        return RemoteConfigBlobFetcher$ensureDownloaded$4$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigBlobFetcher$ensureDownloaded$4$1$1.create(p0, p1);
        RemoteConfigBlobFetcher$ensureDownloaded$4$1$1.invokeSuspend(Unit.a);
        return RemoteConfigBlobFetcher$ensureDownloaded$4$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
        return p0;
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        this$0.ensureDownloaded($it, 0);
        if (if-ne(RemoteConfigBlobFetcher.ensureDownloaded(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return RemoteConfigBlobFetcher.ensureDownloaded(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$prefetch$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$prefetch$1 extends SuspendLambda {
    final List $refs;
    int label;
    final RemoteConfigBlobFetcher this$0;

    public RemoteConfigBlobFetcher$prefetch$1(List p0, RemoteConfigBlobFetcher p1, nv0 p2) {
        $refs = p0;
        this$0 = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigBlobFetcher$prefetch$1($refs, this$0, p1);
        return new RemoteConfigBlobFetcher$prefetch$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigBlobFetcher$prefetch$1.invoke(p0, p1);
        return RemoteConfigBlobFetcher$prefetch$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigBlobFetcher$prefetch$1.create(p0, p1);
        RemoteConfigBlobFetcher$prefetch$1.invokeSuspend(Unit.a);
        return RemoteConfigBlobFetcher$prefetch$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_78;
        b.b(p0);
        new Object();
        $refs.iterator();
      L_16:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Iterable.iterator(..).next();
        RemoteConfigUtils.INSTANCE.isValidRef(Iterator.next(..));
        if (if-eqz(RemoteConfigUtils.isValidRef(..))) goto L_16;
        RemoteConfigBlobFetcher.access$getBlobStore$p(this$0);
        RemoteConfigBlobStore.contains(Iterator.next(..));
        if (if-nez(RemoteConfigBlobStore.contains(..))) goto L_16;
        RemoteConfigBlobFetcher.access$enqueue(this$0, Iterator.next(..), RemoteConfigBlobFetcher$Priority.LOW);
        d = d;
      L_40:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_75;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Enqueued ");
        new StringBuilder(..).append(d);
        new StringBuilder(..).append(" remote config blob(s) for prefetch.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_75:
        return Unit.a;
      L_78:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$runWorker$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobFetcher$runWorker$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final RemoteConfigBlobFetcher this$0;

    public RemoteConfigBlobFetcher$runWorker$1(RemoteConfigBlobFetcher p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigBlobFetcher.access$runWorker(this$0, this);
        return RemoteConfigBlobFetcher.access$runWorker(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$special$$inlined$compareByDescending$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigBlobFetcher$special$$inlined$compareByDescending$1 {
    public RemoteConfigBlobFetcher$special$$inlined$compareByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getPriority();
        p0.getPriority();
        jm0.a(RemoteConfigBlobFetcher$PendingDownload.getPriority(..), RemoteConfigBlobFetcher$PendingDownload.getPriority(..));
        return jm0.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobFetcher$special$$inlined$thenBy$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigBlobFetcher$special$$inlined$thenBy$1 {
    final Comparator $this_thenBy;

    public RemoteConfigBlobFetcher$special$$inlined$thenBy$1(Comparator p0) {
        $this_thenBy = p0;
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        $this_thenBy.compare(p0, p1);
        if (if-eqz(Comparator.compare(..))) goto L_9;
        return Comparator.compare(..);
      L_9:
        p0.getSeq();
        Long.valueOf(RemoteConfigBlobFetcher$PendingDownload.getSeq(..), p0);
        p1.getSeq();
        Long.valueOf(RemoteConfigBlobFetcher$PendingDownload.getSeq(..), p1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobStore$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobStore$Companion {
    private RemoteConfigBlobStore$Companion() {
        new Object();
        return;
    }

    public RemoteConfigBlobStore$Companion(DefaultConstructorMarker p0) {
        new RemoteConfigBlobStore$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobStore$loadedRefs$1$scanned$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobStore$loadedRefs$1$scanned$2 extends Lambda {
    public static final RemoteConfigBlobStore$loadedRefs$1$scanned$2 INSTANCE;

    static <clinit>() {
        new RemoteConfigBlobStore$loadedRefs$1$scanned$2();
        INSTANCE = new RemoteConfigBlobStore$loadedRefs$1$scanned$2(..);
        return;
    }

    public RemoteConfigBlobStore$loadedRefs$1$scanned$2() {
        new Lambda(1);
        return;
    }

    public final Boolean invoke(File p0) {
        p0.isFile();
        if (if-eqz(File.isFile(..))) goto L_17;
        p0.getName();
        File.getName(..).getClass();
        RemoteConfigUtils.INSTANCE.isValidRef(File.getName(..));
        if (if-eqz(RemoteConfigUtils.isValidRef(..))) goto L_17;
      L_17:
      L_18:
        Boolean.valueOf(0);
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        RemoteConfigBlobStore$loadedRefs$1$scanned$2.invoke(p0);
        return RemoteConfigBlobStore$loadedRefs$1$scanned$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigBlobStore$loadedRefs$1$scanned$3
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigBlobStore$loadedRefs$1$scanned$3 extends Lambda {
    public static final RemoteConfigBlobStore$loadedRefs$1$scanned$3 INSTANCE;

    static <clinit>() {
        new RemoteConfigBlobStore$loadedRefs$1$scanned$3();
        INSTANCE = new RemoteConfigBlobStore$loadedRefs$1$scanned$3(..);
        return;
    }

    public RemoteConfigBlobStore$loadedRefs$1$scanned$3() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RemoteConfigBlobStore$loadedRefs$1$scanned$3.invoke(p0);
        return RemoteConfigBlobStore$loadedRefs$1$scanned$3.invoke(..);
    }

    public final String invoke(File p0) {
        p0.getName();
        return File.getName(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigCommitListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigCommitListener$DefaultImpls {
    public static void onConfigInvalidated(RemoteConfigCommitListener p0, int p1) {
        RemoteConfigCommitListener.access$onConfigInvalidated$jd(p0, p1);
        return;
    }

    public static void onRemoteConfigDisabled(RemoteConfigCommitListener p0, int p1) {
        RemoteConfigCommitListener.access$onRemoteConfigDisabled$jd(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigDiskCache$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigDiskCache$Companion {
    private RemoteConfigDiskCache$Companion() {
        new Object();
        return;
    }

    public RemoteConfigDiskCache$Companion(DefaultConstructorMarker p0) {
        new RemoteConfigDiskCache$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$1 extends Lambda {
    public static final RemoteConfigManager$1 INSTANCE;

    static <clinit>() {
        new RemoteConfigManager$1();
        INSTANCE = new RemoteConfigManager$1(..);
        return;
    }

    public RemoteConfigManager$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        RemoteConfigManager$1.invoke();
        return RemoteConfigManager$1.invoke(..);
    }

    public final Void invoke() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$2 extends FunctionReferenceImpl {
    public static final RemoteConfigManager$2 INSTANCE;

    static <clinit>() {
        new RemoteConfigManager$2();
        INSTANCE = new RemoteConfigManager$2(..);
        return;
    }

    public RemoteConfigManager$2() {
        new FunctionReferenceImpl(1, DateExtensionsKt.class, "cacheDuration", "cacheDuration(Z)J", 1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        RemoteConfigManager$2.invoke-5sfh64U(Boolean.booleanValue(..));
        new Object();
        d = RemoteConfigManager$2.invoke-5sfh64U(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final long invoke-5sfh64U(boolean p0) {
        DateExtensionsKt.cacheDuration(p0);
        return DateExtensionsKt.cacheDuration(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$Companion {
    private RemoteConfigManager$Companion() {
        new Object();
        return;
    }

    public RemoteConfigManager$Companion(DefaultConstructorMarker p0) {
        new RemoteConfigManager$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$awaitConfigForRead$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$awaitConfigForRead$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$awaitConfigForRead$1(RemoteConfigManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigManager.access$awaitConfigForRead(this$0, this);
        return RemoteConfigManager.access$awaitConfigForRead(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$awaitInFlightRefresh$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$awaitInFlightRefresh$1 extends ContinuationImpl {
    int label;
    Object result;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$awaitInFlightRefresh$1(RemoteConfigManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigManager.access$awaitInFlightRefresh(this$0, this);
        return RemoteConfigManager.access$awaitInFlightRefresh(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2 extends SuspendLambda {
    final RemoteConfigTopic $topic;
    Object L$0;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2(RemoteConfigManager p0, RemoteConfigTopic p1, nv0 p2) {
        this$0 = p0;
        $topic = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2(this$0, $topic, p1);
        return new RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2.invoke(p0, p1);
        return RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2.create(p0, p1);
        RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2.invokeSuspend(Unit.a);
        return RemoteConfigManager$awaitTopicAndPrefetchBlobsReady$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_2e;
        if (if-eq(label, 1)) goto L_2a;
        if (if-eq(label, 2)) goto L_21;
        if (if-ne(label, 3)) goto L_1a;
        b.b(p0);
      L_1a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_21:
        b.b(p0);
      L_2a:
        b.b(p0);
      L_2e:
        b.b(p0);
        label = 1;
        RemoteConfigManager.access$committedTopic(this$0, $topic, 0);
        if (if-ne(RemoteConfigManager.access$committedTopic(..), CoroutineSingletons.d)) goto L_3f;
      L_3f:
      L_41:
        if (if-eqz(RemoteConfigManager.access$committedTopic(..))) goto L_133;
        ConfigTopic.values();
        new ArrayList();
        ConfigTopic.values(..).iterator();
      L_53:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6a;
        Iterable.iterator(..).next();
        Iterator.next(..).getPrefetch();
        if (if-eqz(RemoteConfiguration$ConfigItem.getPrefetch(..))) goto L_53;
        new ArrayList(..).add(Iterator.next(..));
      L_6a:
        new ArrayList();
        new ArrayList(..).iterator();
      L_73:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_89;
        Iterable.iterator(..).next();
        Iterator.next(..).getBlobRef();
        if (if-eqz(RemoteConfiguration$ConfigItem.getBlobRef(..))) goto L_73;
        new ArrayList(..).add(RemoteConfiguration$ConfigItem.getBlobRef(..));
      L_89:
        new ArrayList(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_e3;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Awaiting ");
        new ArrayList(..).size();
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).append(" prefetch blob(s) for topic '");
        $topic.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_d2:
        RemoteConfigManager.access$getBlobFetcher$p(this$0);
        L$0 = RemoteConfigManager.access$committedTopic(..);
        label = 2;
        RemoteConfigBlobFetcher.ensureDownloaded(new ArrayList(..), 0);
        if (if-ne(RemoteConfigBlobFetcher.ensureDownloaded(..), CoroutineSingletons.d)) goto L_e3;
      L_e3:
        L$0 = RemoteConfigManager.access$committedTopic(..);
        label = 3;
        RemoteConfigManager.access$committedTopic(this$0, $topic, 0);
        if (if-ne(RemoteConfigManager.access$committedTopic(..), CoroutineSingletons.d)) goto L_f2;
      L_f1:
        return CoroutineSingletons.d;
      L_f2:
        Intrinsics.c(RemoteConfigManager.access$committedTopic(..), RemoteConfigManager.access$committedTopic(..));
        if (if-nez(Intrinsics.c(..))) goto L_133;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_41;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Committed '");
        $topic.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("' changed during prefetch wait; re-awaiting.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_133:
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$blobData$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigManager$blobData$2 extends Lambda {
    final String $itemKey;

    public RemoteConfigManager$blobData$2(String p0) {
        $itemKey = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RemoteConfigManager$blobData$2.invoke(p0);
        return RemoteConfigManager$blobData$2.invoke(..);
    }

    public final Object invoke(byte[] p0) {
        p0.getClass();
        JsonTools.INSTANCE.getJson();
        d.k(p0);
        Intrinsics.h();
        throw 0;
        LogWrapperKt.getCurrentLogHandler();
        db0.j("Failed to parse remote config blob for item '", $itemKey, "' as JSON.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), b);
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$blobData$4
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$blobData$4 extends SuspendLambda {
    final String $itemKey;
    final RemoteConfigTopic $topic;
    final Function1 $transform;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$blobData$4(RemoteConfigManager p0, RemoteConfigTopic p1, String p2, Function1 p3, nv0 p4) {
        this$0 = p0;
        $topic = p1;
        $itemKey = p2;
        $transform = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$blobData$4(this$0, $topic, $itemKey, $transform, p1);
        return new RemoteConfigManager$blobData$4(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$blobData$4.invoke(p0, p1);
        return RemoteConfigManager$blobData$4.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$blobData$4.create(p0, p1);
        RemoteConfigManager$blobData$4.invokeSuspend(Unit.a);
        return RemoteConfigManager$blobData$4.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        RemoteConfigManager.access$resolveBlobBytes(this$0, $topic, $itemKey, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(RemoteConfigManager.access$resolveBlobBytes(..), CoroutineSingletons.d)) goto L_26;
        return CoroutineSingletons.d;
      L_26:
        if (if-eqz(RemoteConfigManager.access$resolveBlobBytes(..))) goto L_31;
        $transform.invoke(RemoteConfigManager.access$resolveBlobBytes(..));
        return Function1.invoke(..);
      L_31:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$committedItem$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$committedItem$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$committedItem$1(RemoteConfigManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigManager.access$committedItem(this$0, 0, 0, this);
        return RemoteConfigManager.access$committedItem(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$committedTopic$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$committedTopic$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$committedTopic$1(RemoteConfigManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigManager.access$committedTopic(this$0, 0, this);
        return RemoteConfigManager.access$committedTopic(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$committedTopicAfterInFlightRefresh$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$committedTopicAfterInFlightRefresh$2 extends SuspendLambda {
    final RemoteConfigTopic $topic;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$committedTopicAfterInFlightRefresh$2(RemoteConfigManager p0, RemoteConfigTopic p1, nv0 p2) {
        this$0 = p0;
        $topic = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$committedTopicAfterInFlightRefresh$2(this$0, $topic, p1);
        return new RemoteConfigManager$committedTopicAfterInFlightRefresh$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$committedTopicAfterInFlightRefresh$2.invoke(p0, p1);
        return RemoteConfigManager$committedTopicAfterInFlightRefresh$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$committedTopicAfterInFlightRefresh$2.create(p0, p1);
        RemoteConfigManager$committedTopicAfterInFlightRefresh$2.invokeSuspend(Unit.a);
        return RemoteConfigManager$committedTopicAfterInFlightRefresh$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        RemoteConfigManager.access$awaitInFlightRefresh(this$0, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(RemoteConfigManager.access$awaitInFlightRefresh(..), CoroutineSingletons.d)) goto L_22;
        return CoroutineSingletons.d;
      L_22:
        RemoteConfigManager.access$getDisabled$p(this$0);
        if (if-eqz(RemoteConfigManager.access$getDisabled$p(..))) goto L_2b;
        return 0;
      L_2b:
        RemoteConfigManager.access$getTopicStore$p(this$0);
        RemoteConfigTopicStore.topic($topic);
        return RemoteConfigTopicStore.topic(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$committedTopicOrNull$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$committedTopicOrNull$2 extends SuspendLambda {
    final RemoteConfigTopic $topic;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$committedTopicOrNull$2(RemoteConfigManager p0, RemoteConfigTopic p1, nv0 p2) {
        this$0 = p0;
        $topic = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$committedTopicOrNull$2(this$0, $topic, p1);
        return new RemoteConfigManager$committedTopicOrNull$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$committedTopicOrNull$2.invoke(p0, p1);
        return RemoteConfigManager$committedTopicOrNull$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$committedTopicOrNull$2.create(p0, p1);
        RemoteConfigManager$committedTopicOrNull$2.invokeSuspend(Unit.a);
        return RemoteConfigManager$committedTopicOrNull$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_20;
        b.b(p0);
        RemoteConfigManager.access$getDisabled$p(this$0);
        if (if-eqz(RemoteConfigManager.access$getDisabled$p(..))) goto L_13;
        return 0;
      L_13:
        RemoteConfigManager.access$getTopicStore$p(this$0);
        RemoteConfigTopicStore.topic($topic);
        return RemoteConfigTopicStore.topic(..);
      L_20:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$fetchFromFallback$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$fetchFromFallback$2 extends Lambda {
    final int $requestEpoch;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$fetchFromFallback$2(RemoteConfigManager p0, int p1) {
        this$0 = p0;
        $requestEpoch = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$fetchFromFallback$2.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(RemoteConfiguration p0, VerificationResult p1) {
        p0.getClass();
        p1.getClass();
        RemoteConfigManager.access$getEpoch$p(this$0);
        AtomicInteger.get();
        if (if-eq(AtomicInteger.get(..), $requestEpoch)) goto L_15;
        return;
      L_15:
        RemoteConfigManager.access$getScope$p(this$0);
        new RemoteConfigManager$fetchFromFallback$2$1(this$0, $requestEpoch, p0, 0);
        BuildersKt.d(RemoteConfigManager.access$getScope$p(..), 0, 0, new RemoteConfigManager$fetchFromFallback$2$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$fetchFromFallback$2$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$fetchFromFallback$2$1 extends SuspendLambda {
    final int $requestEpoch;
    final RemoteConfiguration $response;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$fetchFromFallback$2$1(RemoteConfigManager p0, int p1, RemoteConfiguration p2, nv0 p3) {
        this$0 = p0;
        $requestEpoch = p1;
        $response = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$fetchFromFallback$2$1(this$0, $requestEpoch, $response, p1);
        return new RemoteConfigManager$fetchFromFallback$2$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$fetchFromFallback$2$1.invoke(p0, p1);
        return RemoteConfigManager$fetchFromFallback$2$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$fetchFromFallback$2$1.create(p0, p1);
        RemoteConfigManager$fetchFromFallback$2$1.invokeSuspend(Unit.a);
        return RemoteConfigManager$fetchFromFallback$2$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_48;
        b.b(p0);
        RemoteConfigManager.access$getCacheLock$p(this$0);
        RemoteConfigManager.access$getEpoch$p(this$0);
        AtomicInteger.get();
        if (if-eq(AtomicInteger.get(..), $requestEpoch)) goto L_30;
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        return Unit.a;
      L_30:
        RemoteConfigManager.access$persist(Unit.a, 0, $response, 0, 0);
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        return Unit.a;
      L_3e:
        throw Unit.a;
      L_40:
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        throw this$0;
      L_48:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$fetchFromFallback$3
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$fetchFromFallback$3 extends Lambda {
    final int $requestEpoch;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$fetchFromFallback$3(RemoteConfigManager p0, int p1) {
        this$0 = p0;
        $requestEpoch = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$fetchFromFallback$3.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, GetRemoteConfigErrorHandlingBehavior p1) {
        p0.getClass();
        p1.getClass();
        RemoteConfigManager.access$handleRefreshError(this$0, $requestEpoch, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$handleMainRefreshSuccess$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$handleMainRefreshSuccess$2 extends SuspendLambda {
    final RCContainer $container;
    final PersistedRemoteConfigurationState $persisted;
    final Date $requestDate;
    final int $requestEpoch;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$handleMainRefreshSuccess$2(RCContainer p0, RemoteConfigManager p1, int p2, PersistedRemoteConfigurationState p3, Date p4, nv0 p5) {
        $container = p0;
        this$0 = p1;
        $requestEpoch = p2;
        $persisted = p3;
        $requestDate = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$handleMainRefreshSuccess$2($container, this$0, $requestEpoch, $persisted, $requestDate, p1);
        return new RemoteConfigManager$handleMainRefreshSuccess$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$handleMainRefreshSuccess$2.invoke(p0, p1);
        return RemoteConfigManager$handleMainRefreshSuccess$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$handleMainRefreshSuccess$2.create(p0, p1);
        RemoteConfigManager$handleMainRefreshSuccess$2.invokeSuspend(Unit.a);
        return RemoteConfigManager$handleMainRefreshSuccess$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_74;
        b.b(p0);
        $container.getConfig();
        RemoteConfiguration.Companion.parse(RCContainer.getConfig(..));
        RemoteConfigManager.access$getCacheLock$p(this$0);
        RemoteConfigManager.access$getEpoch$p(this$0);
        AtomicInteger.get();
        if (if-eq(AtomicInteger.get(..), $requestEpoch)) goto L_43;
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        return Unit.a;
      L_43:
        RemoteConfigManager.access$persist(this$0, $persisted, Unit.a, $container, $requestDate);
      L_47:
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
      L_4f:
        throw this$0;
      L_51:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to decode remote config response. Keeping the cached configuration.", this$0);
      L_5d:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to parse remote config response. Keeping the cached configuration.", this$0);
      L_69:
        return Unit.a;
      L_6c:
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        throw this$0;
      L_74:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$handleNotModified$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$handleNotModified$2 extends SuspendLambda {
    final Date $requestDate;
    final int $requestEpoch;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$handleNotModified$2(RemoteConfigManager p0, int p1, Date p2, nv0 p3) {
        this$0 = p0;
        $requestEpoch = p1;
        $requestDate = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$handleNotModified$2(this$0, $requestEpoch, $requestDate, p1);
        return new RemoteConfigManager$handleNotModified$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$handleNotModified$2.invoke(p0, p1);
        return RemoteConfigManager$handleNotModified$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$handleNotModified$2.create(p0, p1);
        RemoteConfigManager$handleNotModified$2.invokeSuspend(Unit.a);
        return RemoteConfigManager$handleNotModified$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_80;
        b.b(p0);
        RemoteConfigManager.access$getCacheLock$p(this$0);
        RemoteConfigManager.access$getEpoch$p(this$0);
        AtomicInteger.get();
        if (if-eq(AtomicInteger.get(..), $requestEpoch)) goto L_31;
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        return Unit.a;
      L_31:
        RemoteConfigManager.access$getDateProvider$p(Unit.a);
        DateProvider.getNow();
        RemoteConfigManager.access$setLastRefreshedAt$p(Unit.a, DateProvider.getNow(..));
        RemoteConfigManager.access$setLastRefreshAttemptAt$p(Unit.a, 0);
        RemoteConfigManager.access$setHasCommittedInitialConfig$p(Unit.a, 1);
        if (if-eqz($requestDate)) goto L_6b;
        RemoteConfigManager.access$getDiskCache$p(Unit.a);
        RemoteConfigDiskCache.read();
        if (if-eqz(RemoteConfigDiskCache.read(..))) goto L_6b;
        RemoteConfigManager.access$getDiskCache$p(Unit.a);
        $requestDate.getTime();
        new Long(Date.getTime(..), DateProvider.getNow(..));
        PersistedRemoteConfigurationState.copy$default(RemoteConfigDiskCache.read(..), 0, 0, 0, 0, 0, new Long(..), 31, 0);
        RemoteConfigDiskCache.write(PersistedRemoteConfigurationState.copy$default(..));
      L_6b:
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        return Unit.a;
      L_76:
        throw RemoteConfigManager.access$getDiskCache$p(..);
      L_78:
        RemoteConfigManager.access$releaseGuardIfOwned(this$0, $requestEpoch);
        throw this$0;
      L_80:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return PersistedRemoteConfigurationState.copy$default(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$handleRefreshError$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigManager$handleRefreshError$$inlined$log$1 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;

    public RemoteConfigManager$handleRefreshError$$inlined$log$1(LogIntent p0, PurchasesError p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        RemoteConfigManager$handleRefreshError$$inlined$log$1.invoke();
        return RemoteConfigManager$handleRefreshError$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder("Disabling remote config for this session after receiving a 4xx response. Error: ");
        new StringBuilder(..).append($error$inlined);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$issueConfigRequest$3
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$issueConfigRequest$3 extends Lambda {
    final PersistedRemoteConfigurationState $persisted;
    final int $requestEpoch;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$issueConfigRequest$3(RemoteConfigManager p0, int p1, PersistedRemoteConfigurationState p2) {
        this$0 = p0;
        $requestEpoch = p1;
        $persisted = p2;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        RemoteConfigManager$issueConfigRequest$3.invoke(p0, p1, p2);
        return Unit.a;
    }

    public final void invoke(RCContainer p0, Date p1, VerificationResult p2) {
        p2.getClass();
        RemoteConfigManager.access$handleMainRefreshSuccess(this$0, $requestEpoch, $persisted, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$issueConfigRequest$4
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$issueConfigRequest$4 extends Lambda {
    final boolean $appInBackground;
    final String $domain;
    final PersistedRemoteConfigurationState $persisted;
    final int $requestEpoch;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$issueConfigRequest$4(RemoteConfigManager p0, int p1, boolean p2, String p3, PersistedRemoteConfigurationState p4) {
        this$0 = p0;
        $requestEpoch = p1;
        $appInBackground = p2;
        $domain = p3;
        $persisted = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$issueConfigRequest$4.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, GetRemoteConfigErrorHandlingBehavior p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz($persisted)) goto L_17;
      L_13:
      L_17:
      L_19:
        RemoteConfigManager.access$handleMainRefreshError(this$0, $requestEpoch, $appInBackground, $domain, 1, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$mergeItemsBlobData$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigManager$mergeItemsBlobData$2 extends Lambda {
    final RemoteConfigTopic $topic;

    public RemoteConfigManager$mergeItemsBlobData$2(RemoteConfigTopic p0) {
        $topic = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RemoteConfigManager$mergeItemsBlobData$2.invoke(p0);
        return RemoteConfigManager$mergeItemsBlobData$2.invoke(..);
    }

    public final Object invoke(c p0) {
        p0.getClass();
        JsonTools.INSTANCE.getJson();
        Intrinsics.h();
        throw 0;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to decode merged remote config blobs from topic '");
        $topic.getWireName();
        new StringBuilder(..).append(RemoteConfigTopic.getWireName(..));
        new StringBuilder(..).append("' as JSON.");
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), b);
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$mergeItemsBlobData$4
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$mergeItemsBlobData$4 extends SuspendLambda {
    final Collection $itemKeys;
    final RemoteConfigTopic $topic;
    final Function1 $transform;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$mergeItemsBlobData$4(RemoteConfigManager p0, RemoteConfigTopic p1, Collection p2, Function1 p3, nv0 p4) {
        this$0 = p0;
        $topic = p1;
        $itemKeys = p2;
        $transform = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$mergeItemsBlobData$4(this$0, $topic, $itemKeys, $transform, p1);
        return new RemoteConfigManager$mergeItemsBlobData$4(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$mergeItemsBlobData$4.invoke(p0, p1);
        return RemoteConfigManager$mergeItemsBlobData$4.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$mergeItemsBlobData$4.create(p0, p1);
        RemoteConfigManager$mergeItemsBlobData$4.invokeSuspend(Unit.a);
        return RemoteConfigManager$mergeItemsBlobData$4.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_e;
        b.b(p0);
      L_e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        RemoteConfigManager.access$mergedBlobObject(this$0, $topic, $itemKeys, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(RemoteConfigManager.access$mergedBlobObject(..), CoroutineSingletons.d)) goto L_26;
        return CoroutineSingletons.d;
      L_26:
        if (if-eqz(RemoteConfigManager.access$mergedBlobObject(..))) goto L_31;
        $transform.invoke(RemoteConfigManager.access$mergedBlobObject(..));
        return Function1.invoke(..);
      L_31:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$mergedBlobObject$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$mergedBlobObject$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$mergedBlobObject$1(RemoteConfigManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigManager.access$mergedBlobObject(this$0, 0, 0, this);
        return RemoteConfigManager.access$mergedBlobObject(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$mergedBlobObject$resolved$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$mergedBlobObject$resolved$1 extends SuspendLambda {
    final List $keys;
    final RemoteConfigTopic $topic;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$mergedBlobObject$resolved$1(List p0, RemoteConfigManager p1, RemoteConfigTopic p2, nv0 p3) {
        $keys = p0;
        this$0 = p1;
        $topic = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$mergedBlobObject$resolved$1($keys, this$0, $topic, p1);
        L$0 = p0;
        return new RemoteConfigManager$mergedBlobObject$resolved$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$mergedBlobObject$resolved$1.invoke(p0, p1);
        return RemoteConfigManager$mergedBlobObject$resolved$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$mergedBlobObject$resolved$1.create(p0, p1);
        RemoteConfigManager$mergedBlobObject$resolved$1.invokeSuspend(Unit.a);
        return RemoteConfigManager$mergedBlobObject$resolved$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_23;
        if (if-ne(label, 1)) goto L_1d;
        b.b(p0);
      L_1d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return L$2;
      L_23:
        b.b(p0);
        ok0.p($keys, 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_41;
      L_41:
        new LinkedHashMap(16);
        $keys.iterator();
      L_48:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_63;
        Iterable.iterator(..).next();
        new RemoteConfigManager$mergedBlobObject$resolved$1$1$1(this$0, $topic, Iterator.next(..), L$2);
        BuildersKt.b(L$0, L$2, new RemoteConfigManager$mergedBlobObject$resolved$1$1$1(..), 3);
        new LinkedHashMap(..).put(Iterator.next(..), BuildersKt.b(..));
      L_63:
        new LinkedHashMap(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        new LinkedHashMap(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_7c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ab;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        L$0 = new LinkedHashMap(..);
        L$1 = Iterable.iterator(..);
        L$2 = new LinkedHashMap(..);
        L$3 = Map$Entry.getKey(..);
        label = 1;
        Map$Entry.getValue(..).q0("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Deferred.q0(..), CoroutineSingletons.d)) goto L_a3;
        return CoroutineSingletons.d;
      L_a3:
      L_a4:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Deferred.q0(..));
      L_ab:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$mergedBlobObject$resolved$1$1$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$mergedBlobObject$resolved$1$1$1 extends SuspendLambda {
    final String $key;
    final RemoteConfigTopic $topic;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$mergedBlobObject$resolved$1$1$1(RemoteConfigManager p0, RemoteConfigTopic p1, String p2, nv0 p3) {
        this$0 = p0;
        $topic = p1;
        $key = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$mergedBlobObject$resolved$1$1$1(this$0, $topic, $key, p1);
        return new RemoteConfigManager$mergedBlobObject$resolved$1$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$mergedBlobObject$resolved$1$1$1.invoke(p0, p1);
        return RemoteConfigManager$mergedBlobObject$resolved$1$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$mergedBlobObject$resolved$1$1$1.create(p0, p1);
        RemoteConfigManager$mergedBlobObject$resolved$1$1$1.invokeSuspend(Unit.a);
        return RemoteConfigManager$mergedBlobObject$resolved$1$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
        return p0;
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        RemoteConfigManager.access$resolveBlobBytes(this$0, $topic, $key, 0);
        if (if-ne(RemoteConfigManager.access$resolveBlobBytes(..), CoroutineSingletons.d)) goto L_26;
        return CoroutineSingletons.d;
      L_26:
        return RemoteConfigManager.access$resolveBlobBytes(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$persist$1$changed$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$persist$1$changed$1 extends Lambda {
    public static final RemoteConfigManager$persist$1$changed$1 INSTANCE;

    static <clinit>() {
        new RemoteConfigManager$persist$1$changed$1();
        INSTANCE = new RemoteConfigManager$persist$1$changed$1(..);
        return;
    }

    public RemoteConfigManager$persist$1$changed$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(Map$Entry p0) {
        p0.getClass();
        p0.getKey();
        p0.getValue();
        db0.s(Map$Entry.getKey(..), " -> items=");
        Map$Entry.getValue(..).keySet();
        db0.s(..).append(ConfigTopic.keySet(..));
        db0.s(..).toString();
        return StringBuilder.toString(..);
    }

    public Object invoke(Object p0) {
        RemoteConfigManager$persist$1$changed$1.invoke(p0);
        return RemoteConfigManager$persist$1$changed$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$resolveBlobBytes$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$resolveBlobBytes$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$resolveBlobBytes$1(RemoteConfigManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        RemoteConfigManager.access$resolveBlobBytes(this$0, 0, 0, this);
        return RemoteConfigManager.access$resolveBlobBytes(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigManager$topic$2
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class RemoteConfigManager$topic$2 extends SuspendLambda {
    final RemoteConfigTopic $topic;
    int label;
    final RemoteConfigManager this$0;

    public RemoteConfigManager$topic$2(RemoteConfigManager p0, RemoteConfigTopic p1, nv0 p2) {
        this$0 = p0;
        $topic = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new RemoteConfigManager$topic$2(this$0, $topic, p1);
        return new RemoteConfigManager$topic$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        RemoteConfigManager$topic$2.invoke(p0, p1);
        return RemoteConfigManager$topic$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        RemoteConfigManager$topic$2.create(p0, p1);
        RemoteConfigManager$topic$2.invokeSuspend(Unit.a);
        return RemoteConfigManager$topic$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
        return p0;
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        label = 1;
        RemoteConfigManager.access$committedTopic(this$0, $topic, 0);
        if (if-ne(RemoteConfigManager.access$committedTopic(..), CoroutineSingletons.d)) goto L_24;
        return CoroutineSingletons.d;
      L_24:
        return RemoteConfigManager.access$committedTopic(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigSourceHandle$Purpose
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigSourceHandle$Purpose extends Enum {
    private static final RemoteConfigSourceHandle$Purpose[] $VALUES;
    public static final RemoteConfigSourceHandle$Purpose API;
    public static final RemoteConfigSourceHandle$Purpose BLOB;

    private static final RemoteConfigSourceHandle$Purpose[] $values() {
        return v0;
    }

    static <clinit>() {
        new RemoteConfigSourceHandle$Purpose("API", 0);
        API = new RemoteConfigSourceHandle$Purpose(..);
        new RemoteConfigSourceHandle$Purpose("BLOB", 1);
        BLOB = new RemoteConfigSourceHandle$Purpose(..);
        RemoteConfigSourceHandle$Purpose.$values();
        $VALUES = RemoteConfigSourceHandle$Purpose.$values(..);
        return;
    }

    private RemoteConfigSourceHandle$Purpose(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static RemoteConfigSourceHandle$Purpose valueOf(String p0) {
        Enum.valueOf(RemoteConfigSourceHandle$Purpose.class, p0);
        return Enum.valueOf(..);
    }

    public static RemoteConfigSourceHandle$Purpose[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfigSourceProvider$DefaultImpls
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfigSourceProvider$DefaultImpls {
    public static void clear(RemoteConfigSourceProvider p0) {
        RemoteConfigSourceProvider.access$clear$jd(p0);
        return;
    }

    public static RemoteConfigSourceHandle currentAPISource(RemoteConfigSourceProvider p0) {
        RemoteConfigSourceProvider.access$currentAPISource$jd(p0);
        return RemoteConfigSourceProvider.access$currentAPISource$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration$$serializer
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfiguration$$serializer {
    public static final RemoteConfiguration$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new RemoteConfiguration$$serializer();
        INSTANCE = new RemoteConfiguration$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration", new RemoteConfiguration$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("domain", 0);
        PluginGeneratedSerialDescriptor.j("subdomains", 1);
        PluginGeneratedSerialDescriptor.j("app_uuid", 1);
        PluginGeneratedSerialDescriptor.j("manifest", 0);
        PluginGeneratedSerialDescriptor.j("active_topics", 1);
        PluginGeneratedSerialDescriptor.j("prefetch_blobs", 1);
        PluginGeneratedSerialDescriptor.j("topics", 1);
        PluginGeneratedSerialDescriptor.j("state_hash", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private RemoteConfiguration$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        RemoteConfiguration.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 8;
    }

    public RemoteConfiguration deserialize(Decoder p0) {
        p0.getClass();
        RemoteConfiguration$$serializer.getDescriptor();
        p0.a(RemoteConfiguration$$serializer.getDescriptor(..));
        RemoteConfiguration.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_93;
        Decoder.a(..).u(RemoteConfiguration$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(RemoteConfiguration$$serializer.getDescriptor(..), 7, bw5.a, 0);
      L_36:
        Decoder.a(..).c0(RemoteConfiguration$$serializer.getDescriptor(..), 6, 0, 0);
        Decoder.a(..).c0(RemoteConfiguration$$serializer.getDescriptor(..), 5, 0, 0);
        Decoder.a(..).c0(RemoteConfiguration$$serializer.getDescriptor(..), 4, 0, 0);
        Decoder.a(..).r(RemoteConfiguration$$serializer.getDescriptor(..), 3);
        Decoder.a(..).a0(RemoteConfiguration$$serializer.getDescriptor(..), 2, bw5.a, 0);
        Decoder.a(..).c0(RemoteConfiguration$$serializer.getDescriptor(..), 1, kp0.a0(..), 0);
        Decoder.a(..).r(RemoteConfiguration$$serializer.getDescriptor(..), 0);
      L_93:
        Decoder.a(..).b(RemoteConfiguration$$serializer.getDescriptor(..));
        new RemoteConfiguration(0, kp0.r(..), kp0.c0(..), kp0.a0(..), kp0.r(..), kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new RemoteConfiguration(..);
    }

    public Object deserialize(Decoder p0) {
        RemoteConfiguration$$serializer.deserialize(p0);
        return RemoteConfiguration$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return RemoteConfiguration$$serializer.descriptor;
    }

    public void serialize(Encoder p0, RemoteConfiguration p1) {
        p0.getClass();
        p1.getClass();
        RemoteConfiguration$$serializer.getDescriptor();
        p0.a(RemoteConfiguration$$serializer.getDescriptor(..));
        RemoteConfiguration.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), RemoteConfiguration$$serializer.getDescriptor(..));
        Encoder.a(..).b(RemoteConfiguration$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        RemoteConfiguration$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfiguration$Companion {
    private RemoteConfiguration$Companion() {
        new Object();
        return;
    }

    public RemoteConfiguration$Companion(DefaultConstructorMarker p0) {
        new RemoteConfiguration$Companion();
        return;
    }

    public final RemoteConfiguration parse(ByteBuffer p0) {
        p0.getClass();
        p0.duplicate();
        ByteBuffer.duplicate(..).remaining();
        ByteBuffer.duplicate(..).get(Buffer.remaining(..));
        RemoteConfiguration$Companion.parse(Buffer.remaining(..));
        return RemoteConfiguration$Companion.parse(..);
    }

    public final RemoteConfiguration parse(byte[] p0) {
        p0.getClass();
        JsonProvider.Companion.getDefaultJson();
        RemoteConfiguration$Companion.serializer();
        d.k(p0);
        xu2.b(d.k(..), RemoteConfiguration$Companion.serializer(..));
        return xu2.b(..);
    }

    public final KSerializer serializer() {
        return RemoteConfiguration$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration$ConfigItem
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfiguration$ConfigItem {
    public static final RemoteConfiguration$ConfigItem$Companion Companion;
    private final String blobRef;
    private final c metadata;
    private final boolean prefetch;

    static <clinit>() {
        new RemoteConfiguration$ConfigItem$Companion(0);
        Companion = new RemoteConfiguration$ConfigItem$Companion(..);
        return;
    }

    public RemoteConfiguration$ConfigItem() {
        new RemoteConfiguration$ConfigItem(0, 0, 0, 7, 0);
        return;
    }

    public RemoteConfiguration$ConfigItem(String p0, boolean p1, c p2) {
        p2.getClass();
        new Object();
        blobRef = p0;
        prefetch = p1;
        metadata = p2;
        return;
    }

    public RemoteConfiguration$ConfigItem(String p0, boolean p1, c p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        if (if-eqz(p4)) goto L_a;
      L_a:
        if (if-eqz(p3)) goto L_19;
        c.c();
        new Object();
        d = c.c(..);
      L_19:
        new RemoteConfiguration$ConfigItem(0, 0, new Object(..));
        return;
    }

    public static RemoteConfiguration$ConfigItem copy$default(RemoteConfiguration$ConfigItem p0, String p1, boolean p2, c p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(blobRef, prefetch, metadata);
        return RemoteConfiguration$ConfigItem.copy(..);
    }

    public final String component1() {
        return blobRef;
    }

    public final boolean component2() {
        return prefetch;
    }

    public final c component3() {
        return metadata;
    }

    public final RemoteConfiguration$ConfigItem copy(String p0, boolean p1, c p2) {
        p2.getClass();
        new RemoteConfiguration$ConfigItem(p0, p1, p2);
        return new RemoteConfiguration$ConfigItem(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(blobRef, blobRef);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(prefetch, prefetch)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(metadata, metadata);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final String getBlobRef() {
        return blobRef;
    }

    public final c getMetadata() {
        return metadata;
    }

    public final boolean getPrefetch() {
        return prefetch;
    }

    public int hashCode() {
        if (if-nez(blobRef)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        xp5.e(String.hashCode(..), 31, prefetch);
        d.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ConfigItem(blobRef=");
        new StringBuilder(..).append(blobRef);
        new StringBuilder(..).append(", prefetch=");
        new StringBuilder(..).append(prefetch);
        new StringBuilder(..).append(", metadata=");
        new StringBuilder(..).append(metadata);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.RemoteConfiguration$ConfigItem$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class RemoteConfiguration$ConfigItem$Companion {
    private RemoteConfiguration$ConfigItem$Companion() {
        new Object();
        return;
    }

    public RemoteConfiguration$ConfigItem$Companion(DefaultConstructorMarker p0) {
        new RemoteConfiguration$ConfigItem$Companion();
        return;
    }

    public final KSerializer serializer() {
        return ConfigItemSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.WeightedSourceSelector$Companion
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

final class WeightedSourceSelector$Companion {
    private WeightedSourceSelector$Companion() {
        new Object();
        return;
    }

    public WeightedSourceSelector$Companion(DefaultConstructorMarker p0) {
        new WeightedSourceSelector$Companion();
        return;
    }

    public final List computeOrder(List p0, Random p1) {
        p0.getClass();
        p1.getClass();
        new LinkedHashMap();
        p0.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_38;
        Iterable.iterator(..).next();
        Iterator.next(..).getPriority();
        Integer.valueOf(WeightedSource.getPriority(..));
        new LinkedHashMap(..).get(Integer.valueOf(..));
        if (if-nez(LinkedHashMap.get(..))) goto L_32;
        new ArrayList();
        new LinkedHashMap(..).put(Integer.valueOf(..), new ArrayList(..));
      L_32:
        new ArrayList(..).add(Iterator.next(..));
      L_38:
        new LinkedHashMap(..).entrySet();
        new WeightedSourceSelector$Companion$computeOrder$$inlined$sortedBy$1();
        CollectionsKt.i0(LinkedHashMap.entrySet(..), new WeightedSourceSelector$Companion$computeOrder$$inlined$sortedBy$1(..));
        new ArrayList();
        CollectionsKt.i0(..).iterator();
      L_50:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6e;
        Iterable.iterator(..).next();
        WeightedSourceSelector.access$getCompanion$p();
        Iterator.next(..).getValue();
        WeightedSourceSelector$Companion.weightedShuffle(Map$Entry.getValue(..), p1);
        sk0.t(WeightedSourceSelector$Companion.weightedShuffle(..), new ArrayList(..));
      L_6e:
        return new ArrayList(..);
    }

    public final int sumOrIntMax(int p0, int p1) {
        if (if-lez(p1)) goto L_b;
      L_b:
        return 2147483647L;
    }

    public final int weightedPickIndex(List p0, Random p1) {
        p0.getClass();
        p1.getClass();
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_15:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).getWeight();
        Math.max(0, WeightedSource.getWeight(..));
        Integer.valueOf(Math.max(..));
        new ArrayList(..).add(Integer.valueOf(..));
      L_32:
        new ArrayList(..).iterator();
      L_37:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        ArrayList.iterator(..).next();
        Iterator.next(..).intValue();
        WeightedSourceSelector$Companion.sumOrIntMax(0, Number.intValue(..));
      L_4c:
        if (if-gtz(WeightedSourceSelector$Companion.sumOrIntMax(..))) goto L_57;
        p0.size();
        p1.c(List.size(..));
        return Random.c(..);
      L_57:
        p1.c(WeightedSourceSelector$Companion.sumOrIntMax(..));
        new ArrayList(..).size();
        new ArrayList(..).size();
      L_65:
        if (if-ge(0, ArrayList.size(..))) goto L_78;
        new ArrayList(..).get(0);
        ArrayList.get(..).intValue();
        if (if-gez(Random.c(..))) goto L_75;
        return 0;
      L_75:
      L_78:
        return ArrayList.size(..);
    }

    public final List weightedShuffle(List p0, Random p1) {
        p0.getClass();
        p1.getClass();
        p0.size();
        if (if-gt(List.size(..), 1)) goto L_e;
        return p0;
      L_e:
        new ArrayList(p0);
        new ArrayList(..).size();
        new ArrayList(ArrayList.size(..));
      L_1c:
        new ArrayList(..).size();
        if (if-le(ArrayList.size(..), 1)) goto L_2e;
        WeightedSourceSelector$Companion.weightedPickIndex(new ArrayList(..), p1);
        new ArrayList(..).remove(WeightedSourceSelector$Companion.weightedPickIndex(..));
        new ArrayList(..).add(ArrayList.remove(..));
      L_2e:
        CollectionsKt.N(new ArrayList(..));
        new ArrayList(..).add(CollectionsKt.N(..));
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.remoteconfig.WeightedSourceSelector$Companion$computeOrder$$inlined$sortedBy$1
// ============================================================
package com.revenuecat.purchases.common.remoteconfig;

public final class WeightedSourceSelector$Companion$computeOrder$$inlined$sortedBy$1 {
    public WeightedSourceSelector$Companion$computeOrder$$inlined$sortedBy$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p0.getKey();
        p1.getKey();
        jm0.a(Map$Entry.getKey(..), Map$Entry.getKey(..));
        return jm0.a(..);
    }

}

