// Package bundle: com.revenuecat.purchases.subscriberattributes (26 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.BackendHelpersKt
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class BackendHelpersKt {
    public static final List getAttributeErrors(JSONObject p0) {
        if (if-nez(p0)) goto L_5;
        return EmptyList.d;
      L_5:
        EmptyList.d.optJSONObject("attributes_error_response");
        if (if-nez(JSONObject.optJSONObject(..))) goto L_e;
      L_e:
      L_f:
        JSONObject.optJSONObject(..).optJSONArray("attribute_errors");
        if (if-eqz(JSONObject.optJSONArray(..))) goto L_a5;
        JSONObject.optJSONArray(..).length();
        ny4.m(0, JSONArray.length(..));
        ok0.p(ny4.m(..), 10);
        new ArrayList(ok0.p(..));
        ny4.m(..).iterator();
      L_2f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        Iterable.iterator(..).nextInt();
        JSONObject.optJSONArray(..).getJSONObject(rp2.nextInt(..));
        new ArrayList(..).add(JSONArray.getJSONObject(..));
      L_44:
        new ArrayList();
        new ArrayList(..).iterator();
      L_4d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6e;
        Iterable.iterator(..).next();
        Iterator.next(..).has("key_name");
        if (if-eqz(JSONObject.has(..))) goto L_4d;
        Iterator.next(..).has("message");
        if (if-eqz(JSONObject.has(..))) goto L_4d;
        new ArrayList(..).add(Iterator.next(..));
      L_6e:
        ok0.p(new ArrayList(..), 10);
        new ArrayList(ok0.p(..));
        new ArrayList(..).iterator();
      L_7b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9e;
        Iterable.iterator(..).next();
        Iterator.next(..).getString(JSONObject.has(..));
        JSONObject.getString(..).getClass();
        Iterator.next(..).getString(JSONObject.has(..));
        JSONObject.getString(..).getClass();
        new SubscriberAttributeError(JSONObject.getString(..), JSONObject.getString(..));
        new ArrayList(..).add(new SubscriberAttributeError(..));
      L_9e:
        CollectionsKt.n0(new ArrayList(..));
        if (if-eqz(CollectionsKt.n0(..))) goto L_a5;
        return CollectionsKt.n0(..);
      L_a5:
        return EmptyList.d;
    }

    public static final Map toBackendMap(Map p0) {
        p0.getClass();
        p0.size();
        new ArrayList(Map.size(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_14:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).toBackendMap();
        new Pair(Map$Entry.getKey(..), SubscriberAttribute.toBackendMap(..));
        new ArrayList(..).add(new Pair(..));
      L_39:
        c.o(new ArrayList(..));
        return c.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttribute
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttribute {
    private final DateProvider dateProvider;
    private final boolean isSynced;
    private final SubscriberAttributeKey key;
    private final Date setTime;
    private final String value;

    public SubscriberAttribute(SubscriberAttributeKey p0, String p1, DateProvider p2, Date p3, boolean p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        key = p0;
        value = p1;
        dateProvider = p2;
        setTime = p3;
        isSynced = p4;
        return;
    }

    public SubscriberAttribute(SubscriberAttributeKey p0, String p1, DateProvider p2, Date p3, boolean p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_9;
        new DefaultDateProvider();
      L_9:
        if (if-eqz(new DefaultDateProvider(..))) goto L_12;
        new DefaultDateProvider(..).getNow();
      L_12:
        if (if-eqz(new DefaultDateProvider(..))) goto L_18;
      L_18:
        new SubscriberAttribute(p0, p1, new DefaultDateProvider(..), DateProvider.getNow(..), 0);
        return;
    }

    public SubscriberAttribute(String p0, String p1, DateProvider p2, Date p3, boolean p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        SpecialSubscriberAttributesKt.getSubscriberAttributeKey(p0);
        new SubscriberAttribute(SpecialSubscriberAttributesKt.getSubscriberAttributeKey(..), p1, 0, p3, p4, 4, 0);
        return;
    }

    public SubscriberAttribute(String p0, String p1, DateProvider p2, Date p3, boolean p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_9;
        new DefaultDateProvider();
      L_9:
        if (if-eqz(new DefaultDateProvider(..))) goto L_12;
        new DefaultDateProvider(..).getNow();
      L_12:
        if (if-eqz(new DefaultDateProvider(..))) goto L_18;
      L_18:
        new SubscriberAttribute(p0, p1, new DefaultDateProvider(..), DateProvider.getNow(..), 0);
        return;
    }

    public SubscriberAttribute(JSONObject p0) {
        p0.getClass();
        p0.getString("key");
        JSONObject.getString(..).getClass();
        SpecialSubscriberAttributesKt.getSubscriberAttributeKey(JSONObject.getString(..));
        JSONObjectExtensionsKt.getNullableString(p0, "value");
        p0.getLong("set_time");
        new Date(JSONObject.getLong(..), v1);
        p0.getBoolean("is_synced");
        new SubscriberAttribute(SpecialSubscriberAttributesKt.getSubscriberAttributeKey(..), JSONObjectExtensionsKt.getNullableString(..), 0, new Date(..), JSONObject.getBoolean(..), 4, 0);
        return;
    }

    public static SubscriberAttribute copy$default(SubscriberAttribute p0, SubscriberAttributeKey p1, String p2, DateProvider p3, Date p4, boolean p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(key, value, dateProvider, setTime, isSynced);
        return SubscriberAttribute.copy(..);
    }

    public final SubscriberAttributeKey component1() {
        return key;
    }

    public final String component2() {
        return value;
    }

    public final DateProvider component3() {
        return dateProvider;
    }

    public final Date component4() {
        return setTime;
    }

    public final boolean component5() {
        return isSynced;
    }

    public final SubscriberAttribute copy(SubscriberAttributeKey p0, String p1, DateProvider p2, Date p3, boolean p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new SubscriberAttribute(p0, p1, p2, p3, p4);
        return new SubscriberAttribute(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_b;
        p0.getClass();
      L_b:
      L_c:
        SubscriberAttribute.class.equals(0);
        if (if-nez(Object.equals(..))) goto L_16;
        return 0;
      L_16:
        p0.getClass();
        Intrinsics.c(key, key);
        if (if-nez(Intrinsics.c(..))) goto L_26;
        return 0;
      L_26:
        Intrinsics.c(value, value);
        if (if-nez(Intrinsics.c(..))) goto L_31;
        return 0;
      L_31:
        Intrinsics.c(setTime, setTime);
        if (if-nez(Intrinsics.c(..))) goto L_3c;
        return 0;
      L_3c:
        if (if-eq(isSynced, isSynced)) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final DateProvider getDateProvider() {
        return dateProvider;
    }

    public final SubscriberAttributeKey getKey() {
        return key;
    }

    public final Date getSetTime() {
        return setTime;
    }

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        key.hashCode();
        if (if-eqz(value)) goto L_11;
        String.hashCode();
      L_11:
      L_12:
        setTime.hashCode();
        Boolean.hashCode(isSynced);
        return Boolean.hashCode(..);
    }

    public final boolean isSynced() {
        return isSynced;
    }

    public final Map toBackendMap() {
        new Pair("value", value);
        setTime.getTime();
        Long.valueOf(Date.getTime(..), v3);
        new Pair("updated_at_ms", Long.valueOf(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final JSONObject toJSONObject() {
        new JSONObject();
        key.getBackendKey();
        new JSONObject(..).put("key", SubscriberAttributeKey.getBackendKey(..));
        if (if-eqz(value)) goto L_1c;
        new JSONObject(..).put("value", value);
        if (if-nez(JSONObject.put(..))) goto L_21;
      L_1c:
        new JSONObject(..).put("value", JSONObject.NULL);
      L_21:
        setTime.getTime();
        new JSONObject(..).put("set_time", Date.getTime(..), "value");
        new JSONObject(..).put("is_synced", isSynced);
        return new JSONObject(..);
    }

    public String toString() {
        new StringBuilder("SubscriberAttribute(key=");
        new StringBuilder(..).append(key);
        new StringBuilder(..).append(", value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(", setTime=");
        new StringBuilder(..).append(setTime);
        new StringBuilder(..).append(", isSynced=");
        sx2.s(new StringBuilder(..), isSynced, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributeKt {
    public static final String BACKEND_NAME_TIMESTAMP = "updated_at_ms";
    public static final String BACKEND_NAME_VALUE = "value";
    public static final String JSON_NAME_IS_SYNCED = "is_synced";
    public static final String JSON_NAME_KEY = "key";
    public static final String JSON_NAME_SET_TIME = "set_time";
    public static final String JSON_NAME_VALUE = "value";

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesFactoriesKt
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesFactoriesKt {
    public static final Map buildLegacySubscriberAttributes(JSONObject p0) {
        p0.getClass();
        p0.getJSONObject("attributes");
        JSONObject.getJSONObject(..).getClass();
        SubscriberAttributesFactoriesKt.buildSubscriberAttributesMap(JSONObject.getJSONObject(..));
        return SubscriberAttributesFactoriesKt.buildSubscriberAttributesMap(..);
    }

    public static final Map buildSubscriberAttributesMap(JSONObject p0) {
        p0.getClass();
        p0.keys();
        JSONObject.keys(..).getClass();
        bh5.c(JSONObject.keys(..));
        new SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1(p0);
        a.q(bh5.c(..), new SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1(..));
        c.n(a.q(..));
        return c.n(..);
    }

    public static final Map buildSubscriberAttributesMapPerUser(JSONObject p0) {
        p0.getClass();
        p0.getJSONObject("attributes");
        JSONObject.getJSONObject(..).keys();
        JSONObject.keys(..).getClass();
        bh5.c(JSONObject.keys(..));
        new SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1(JSONObject.getJSONObject(..));
        a.q(bh5.c(..), new SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1(..));
        c.n(a.q(..));
        return c.n(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesManager {
    private final boolean automaticDeviceIdentifierCollectionEnabled;
    private final SubscriberAttributesPoster backend;
    private final SubscriberAttributesCache deviceCache;
    private final DeviceIdentifiersFetcher deviceIdentifiersFetcher;
    private final SubscriberAttributesManager$ObtainDeviceIdentifiersObservable obtainingDeviceIdentifiersObservable;

    public SubscriberAttributesManager(SubscriberAttributesCache p0, SubscriberAttributesPoster p1, DeviceIdentifiersFetcher p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        deviceCache = p0;
        backend = p1;
        deviceIdentifiersFetcher = p2;
        automaticDeviceIdentifierCollectionEnabled = p3;
        new SubscriberAttributesManager$ObtainDeviceIdentifiersObservable();
        obtainingDeviceIdentifiersObservable = new SubscriberAttributesManager$ObtainDeviceIdentifiersObservable(..);
        return;
    }

    public static final SubscriberAttributesManager$ObtainDeviceIdentifiersObservable access$getObtainingDeviceIdentifiersObservable$p(SubscriberAttributesManager p0) {
        return obtainingDeviceIdentifiersObservable;
    }

    private final void getDeviceIdentifiers(Application p0, Function1 p1) {
        obtainingDeviceIdentifiersObservable.getNumberOfProcesses();
        obtainingDeviceIdentifiersObservable.setNumberOfProcesses(SubscriberAttributesManager$ObtainDeviceIdentifiersObservable.getNumberOfProcesses(..));
        new SubscriberAttributesManager$getDeviceIdentifiers$1(p1, this);
        deviceIdentifiersFetcher.getDeviceIdentifiers(p0, new SubscriberAttributesManager$getDeviceIdentifiers$1(..));
        return;
    }

    private final void storeAttributesIfNeeded(Map p0, String p1) {
        deviceCache.getAllStoredSubscriberAttributes(p1);
        new LinkedHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_13:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_55;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map.containsKey(Map$Entry.getKey(..));
        if (if-eqz(Map.containsKey(..))) goto L_49;
        Map.get(Map$Entry.getKey(..));
        if (if-eqz(Map.get(..))) goto L_3e;
        Map.get(..).getValue();
      L_3e:
      L_3f:
        Map$Entry.getValue(..).getValue();
        Intrinsics.c(0, SubscriberAttribute.getValue(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
      L_49:
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_55:
        new LinkedHashMap(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_60;
        deviceCache.setAttributes(p1, new LinkedHashMap(..));
      L_60:
        return;
    }

    public static void synchronizeSubscriberAttributesForAllUsers$default(SubscriberAttributesManager p0, String p1, Delay p2, Function0 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.synchronizeSubscriberAttributesForAllUsers(p1, p2, 0);
        return;
    }

    public final void collectDeviceIdentifiers(String p0, Application p1) {
        p0.getClass();
        p1.getClass();
        new SubscriberAttributesManager$collectDeviceIdentifiers$1(this, p0);
        SubscriberAttributesManager.getDeviceIdentifiers(p1, new SubscriberAttributesManager$collectDeviceIdentifiers$1(..));
        return;
    }

    public final void copyUnsyncedSubscriberAttributes(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        deviceCache.getUnsyncedSubscriberAttributes(p0);
        Map.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_17;
        return;
      L_17:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_4e;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Arrays.copyOf(v4, 2);
        String.format("Copying unsynced subscriber attributes from user %s to user %s", Arrays.copyOf(..));
        LogHandler.i(StringBuilder.toString(..), String.format(..));
      L_4e:
        deviceCache.setAttributes(p1, SubscriberAttributesCache.getUnsyncedSubscriberAttributes(..));
        deviceCache.clearAllSubscriberAttributesFromUser(p0);
        return;
      L_5a:
        throw p0;
    }

    public final SubscriberAttributesPoster getBackend() {
        return backend;
    }

    public final SubscriberAttributesCache getDeviceCache() {
        return deviceCache;
    }

    public final void getUnsyncedSubscriberAttributes(String p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1(p1, this, p0);
        obtainingDeviceIdentifiersObservable.waitUntilIdle(new SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1(..));
        return;
        throw p0;
    }

    public final void markAsSynced(String p0, Map p1, List p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p2.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_268;
        new SubscriberAttributesManager$markAsSynced$$inlined$log$1(LogIntent.RC_ERROR, p2);
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(0);
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(Function0.invoke(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_13a:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder(StringBuilder.toString(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_26c;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_268:
      L_26c:
        p1.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_274;
        return;
      L_274:
        new SubscriberAttributesManager$markAsSynced$$inlined$log$2(LogIntent.INFO, p0, p1);
        LogIntent.INFO.ordinal();
      L_288:
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder(LogWrapperKt$WhenMappings.$EnumSwitchMapping$0);
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder(new SubscriberAttributesManager$markAsSynced$$inlined$log$1(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_288;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4a1;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_4a1:
        deviceCache.getAllStoredSubscriberAttributes(p0);
        c.r(SubscriberAttributesCache.getAllStoredSubscriberAttributes(..));
        p1.entrySet();
        Map.entrySet(..).iterator();
      L_4b3:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_500;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map.get(Map$Entry.getKey(..));
        if (if-eqz(Map.get(..))) goto L_4b3;
        Map.get(..).isSynced();
        if (if-nez(SubscriberAttribute.isSynced(..))) goto L_4db;
      L_4db:
      L_4dc:
        if (if-eqz(0)) goto L_4b3;
        0.getValue();
        Map$Entry.getValue(..).getValue();
        Intrinsics.c(SubscriberAttribute.getValue(..), SubscriberAttribute.getValue(..));
        if (if-eqz(Intrinsics.c(..))) goto L_4ed;
      L_4ed:
      L_4ee:
        if (if-eqz(0)) goto L_4b3;
        SubscriberAttribute.copy$default(Map$Entry.getValue(..), 0, 0, 0, 0, 1, 15, 0);
        c.r(..).put(Map$Entry.getKey(..), SubscriberAttribute.copy$default(..));
      L_500:
        deviceCache.setAttributes(p0, c.r(..));
        return;
      L_507:
        throw p0;
    }

    public final void setAppsFlyerConversionData(String p0, Map p1) {
        p0.getClass();
        if (if-nez(p1)) goto L_7;
      L_7:
        new LinkedHashMap();
        MapExtensionsKt.getStringValueForPrimitive(p1, "media_source");
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_1e;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), MapExtensionsKt.getStringValueForPrimitive(..));
      L_1e:
        MapExtensionsKt.getStringValueForPrimitive(p1, "af_status");
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_38;
        String.equalsIgnoreCase("Organic");
        if (if-ne(String.equalsIgnoreCase(..), 1)) goto L_38;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), "Organic");
      L_38:
        MapExtensionsKt.getStringValueForPrimitive(p1, "campaign");
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_49;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), MapExtensionsKt.getStringValueForPrimitive(..));
      L_49:
        MapExtensionsKt.getStringValueForPrimitive(p1, "adgroup");
        if (if-nez(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_57;
        MapExtensionsKt.getStringValueForPrimitive(p1, "adset");
      L_57:
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_62;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), MapExtensionsKt.getStringValueForPrimitive(..));
      L_62:
        MapExtensionsKt.getStringValueForPrimitive(p1, "af_ad");
        if (if-nez(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_70;
        MapExtensionsKt.getStringValueForPrimitive(p1, "ad_id");
      L_70:
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_7b;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), MapExtensionsKt.getStringValueForPrimitive(..));
      L_7b:
        MapExtensionsKt.getStringValueForPrimitive(p1, "af_keywords");
        if (if-nez(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_89;
        MapExtensionsKt.getStringValueForPrimitive(p1, "keyword");
      L_89:
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_94;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), MapExtensionsKt.getStringValueForPrimitive(..));
      L_94:
        MapExtensionsKt.getStringValueForPrimitive(p1, "creative");
        if (if-nez(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_a2;
        MapExtensionsKt.getStringValueForPrimitive(p1, "af_creative");
      L_a2:
        if (if-eqz(MapExtensionsKt.getStringValueForPrimitive(..))) goto L_ad;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), MapExtensionsKt.getStringValueForPrimitive(..));
      L_ad:
        new LinkedHashMap(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_b6;
        SubscriberAttributesManager.setAttributes(new LinkedHashMap(..), p0);
      L_b6:
        return;
    }

    public final void setAppstackAttributionParams(String p0, Map p1, Application p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new LinkedHashMap();
        p1.get("appstack_adnetwork");
        if (if-eqz(Map.get(..))) goto L_2f;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_20;
      L_20:
      L_21:
        if (if-eqz(0)) goto L_2f;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), 0);
        new LinkedHashMap(..).put("appstack_adnetwork", 0);
      L_2f:
        p1.get("appstack_campaign");
        if (if-eqz(Map.get(..))) goto L_4f;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_40;
      L_40:
      L_41:
        if (if-eqz(0)) goto L_4f;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), 0);
        new LinkedHashMap(..).put("appstack_campaign", 0);
      L_4f:
        p1.get("appstack_adset");
        if (if-eqz(Map.get(..))) goto L_6f;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_60;
      L_60:
      L_61:
        if (if-eqz(0)) goto L_6f;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), 0);
        new LinkedHashMap(..).put("appstack_adset", 0);
      L_6f:
        p1.get("appstack_ad");
        if (if-eqz(Map.get(..))) goto L_8f;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_80;
      L_80:
      L_81:
        if (if-eqz(0)) goto L_8f;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), 0);
        new LinkedHashMap(..).put("appstack_ad", 0);
      L_8f:
        p1.get("appstack_keywords");
        if (if-eqz(Map.get(..))) goto L_af;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_a0;
      L_a0:
      L_a1:
        if (if-eqz(0)) goto L_af;
        SubscriberAttributeKey.getBackendKey();
        new LinkedHashMap(..).put(SubscriberAttributeKey.getBackendKey(..), 0);
        new LinkedHashMap(..).put("appstack_keywords", 0);
      L_af:
        b.j(Map.put(..));
        b.j(..).iterator();
      L_c5:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e7;
        Iterable.iterator(..).next();
        p1.get(Iterator.next(..));
        if (if-eqz(Map.get(..))) goto L_c5;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_e0;
      L_e0:
      L_e1:
        if (if-eqz(0)) goto L_c5;
        new LinkedHashMap(..).put(Iterator.next(..), 0);
      L_e7:
        new LinkedHashMap(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_f0;
        SubscriberAttributesManager.setAttributes(new LinkedHashMap(..), p0);
      L_f0:
        p1.get("appstack_id");
        if (if-eqz(Map.get(..))) goto L_108;
        StringsKt.N(Map.get(..));
        if (if-nez(StringsKt.N(..))) goto L_101;
      L_101:
        if (if-eqz(Map.get(..))) goto L_108;
        SubscriberAttributesManager.setAttributionID(SubscriberAttributeKey$AttributionIds$Appstack.INSTANCE, Map.get(..), p0, p2);
      L_108:
        return;
    }

    public final void setAttribute(SubscriberAttributeKey p0, String p1, String p2) {
        p0.getClass();
        p2.getClass();
        p0.getBackendKey();
        new Pair(SubscriberAttributeKey.getBackendKey(..), p1);
        um3.b(new Pair(..));
        SubscriberAttributesManager.setAttributes(um3.b(..), p2);
        return;
        throw um3.b(..);
    }

    public final void setAttributes(Map p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.size();
        new ArrayList(Map.size(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_18:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_49;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new SubscriberAttribute(Map$Entry.getKey(..), Map$Entry.getValue(..), 0, 0, 0, 28, 0);
        new Pair(Map$Entry.getKey(..), new SubscriberAttribute(..));
        new ArrayList(..).add(new Pair(..));
      L_49:
        c.o(new ArrayList(..));
        SubscriberAttributesManager.storeAttributesIfNeeded(c.o(..), p1);
        return;
      L_52:
        throw c.o(..);
    }

    public final void setAttributionID(SubscriberAttributeKey$AttributionIds p0, String p1, String p2, Application p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new SubscriberAttributesManager$setAttributionID$setAttributes$1(p0, p1, this, p2);
        if (if-eqz(automaticDeviceIdentifierCollectionEnabled)) goto L_1b;
        new SubscriberAttributesManager$setAttributionID$1(new SubscriberAttributesManager$setAttributionID$setAttributes$1(..));
        SubscriberAttributesManager.getDeviceIdentifiers(p3, new SubscriberAttributesManager$setAttributionID$1(..));
        return;
      L_1b:
        c.c();
        Function1.invoke(c.c(..));
        return;
    }

    public final void synchronizeSubscriberAttributesForAllUsers(String p0, Delay p1, Function0 p2) {
        p0.getClass();
        p1.getClass();
        new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1(this, p2, p1, p0);
        obtainingDeviceIdentifiersObservable.waitUntilIdle(new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesPoster
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesPoster {
    private final BackendHelper backendHelper;

    public SubscriberAttributesPoster(BackendHelper p0) {
        p0.getClass();
        new Object();
        backendHelper = p0;
        return;
    }

    public final void postSubscriberAttributes(Map p0, String p1, Delay p2, Function0 p3, u52 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Endpoint$PostAttributes(p1);
        new Pair("attributes", p0);
        um3.b(new Pair(..));
        new SubscriberAttributesPoster$postSubscriberAttributes$1(p4);
        new SubscriberAttributesPoster$postSubscriberAttributes$2(p3, p4);
        backendHelper.performRequest(new Endpoint$PostAttributes(..), um3.b(..), 0, p2, new SubscriberAttributesPoster$postSubscriberAttributes$1(..), new SubscriberAttributesPoster$postSubscriberAttributes$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.AppClass_013 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.subscriberattributes.AppClass_013
package com.revenuecat.purchases.subscriberattributes;

public final class AppClass_013 /* orig: a */ {
    public SubscriberAttributesManager$ObtainDeviceIdentifiersObservable a;

    public final void update(Observable p0, Object p1) {
        SubscriberAttributesManager$ObtainDeviceIdentifiersObservable.a(a, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1 extends Lambda {
    final JSONObject $this_buildSubscriberAttributesMap;

    public SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1(JSONObject p0) {
        $this_buildSubscriberAttributesMap = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1.invoke(p0);
        return SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1.invoke(..);
    }

    public final Pair invoke(String p0) {
        $this_buildSubscriberAttributesMap.get(p0);
        JSONObject.get(..).getClass();
        new SubscriberAttribute(JSONObject.get(..));
        new Pair(p0, new SubscriberAttribute(..));
        return new Pair(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1 extends Lambda {
    final JSONObject $attributesJSONObject;

    public SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1(JSONObject p0) {
        $attributesJSONObject = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1.invoke(p0);
        return SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1.invoke(..);
    }

    public final Pair invoke(String p0) {
        $attributesJSONObject.get(p0);
        JSONObject.get(..).getClass();
        SubscriberAttributesFactoriesKt.buildSubscriberAttributesMap(JSONObject.get(..));
        new Pair(p0, SubscriberAttributesFactoriesKt.buildSubscriberAttributesMap(..));
        return new Pair(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$ObtainDeviceIdentifiersObservable
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$ObtainDeviceIdentifiersObservable extends Observable {
    private final ArrayList listeners;
    private int numberOfProcesses;

    public SubscriberAttributesManager$ObtainDeviceIdentifiersObservable() {
        new Observable();
        new ArrayList();
        listeners = new ArrayList(..);
        new Object();
        a = new Observable(..);
        VarHandle.storeStoreFence();
        new Observable(..).addObserver(new Object(..));
        return;
    }

    private static final void _init_$lambda$2(SubscriberAttributesManager$ObtainDeviceIdentifiersObservable p0, Observable p1, Object p2) {
        p1.getClass();
        if (if-nez(numberOfProcesses)) goto L_2b;
        listeners.iterator();
      L_10:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_22;
        Iterable.iterator(..).next();
        Iterator.next(..).invoke();
      L_22:
        listeners.clear();
        return;
      L_29:
        throw listeners;
      L_2b:
        return;
    }

    public static void a(SubscriberAttributesManager$ObtainDeviceIdentifiersObservable p0, Observable p1, Object p2) {
        SubscriberAttributesManager$ObtainDeviceIdentifiersObservable._init_$lambda$2(p0, p1, p2);
        return;
    }

    public final int getNumberOfProcesses() {
        return numberOfProcesses;
        throw numberOfProcesses;
    }

    public final void setNumberOfProcesses(int p0) {
        if (if-ne(numberOfProcesses, p0)) goto L_7;
        return;
      L_7:
        numberOfProcesses = p0;
        Observable.setChanged();
        Observable.notifyObservers();
        return;
        throw p0;
    }

    public final void waitUntilIdle(Function0 p0) {
        p0.getClass();
        if (if-nez(numberOfProcesses)) goto L_e;
        p0.invoke();
      L_e:
        new SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1(p0);
        listeners.add(new SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1(..));
      L_18:
        return;
      L_1a:
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1 extends Lambda {
    final Function0 $completion;

    public SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1(Function0 p0) {
        $completion = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$ObtainDeviceIdentifiersObservable$waitUntilIdle$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $completion.invoke();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$collectDeviceIdentifiers$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$collectDeviceIdentifiers$1 extends Lambda {
    final String $appUserID;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$collectDeviceIdentifiers$1(SubscriberAttributesManager p0, String p1) {
        this$0 = p0;
        $appUserID = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesManager$collectDeviceIdentifiers$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        this$0.setAttributes(p0, $appUserID);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$getDeviceIdentifiers$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$getDeviceIdentifiers$1 extends Lambda {
    final Function1 $completion;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$getDeviceIdentifiers$1(Function1 p0, SubscriberAttributesManager p1) {
        $completion = p0;
        this$0 = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesManager$getDeviceIdentifiers$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        $completion.invoke(p0);
        SubscriberAttributesManager.access$getObtainingDeviceIdentifiersObservable$p(this$0);
        SubscriberAttributesManager$ObtainDeviceIdentifiersObservable.getNumberOfProcesses();
        SubscriberAttributesManager$ObtainDeviceIdentifiersObservable.setNumberOfProcesses(SubscriberAttributesManager$ObtainDeviceIdentifiersObservable.getNumberOfProcesses(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1 extends Lambda {
    final String $appUserID;
    final Function1 $completion;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1(Function1 p0, SubscriberAttributesManager p1, String p2) {
        $completion = p0;
        this$0 = p1;
        $appUserID = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$getUnsyncedSubscriberAttributes$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.getDeviceCache();
        SubscriberAttributesCache.getUnsyncedSubscriberAttributes($appUserID);
        $completion.invoke(SubscriberAttributesCache.getUnsyncedSubscriberAttributes(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$markAsSynced$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesManager$markAsSynced$$inlined$log$1 extends Lambda {
    final List $attributeErrors$inlined;
    final LogIntent $intent;

    public SubscriberAttributesManager$markAsSynced$$inlined$log$1(LogIntent p0, List p1) {
        $intent = p0;
        $attributeErrors$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$markAsSynced$$inlined$log$1.invoke();
        return SubscriberAttributesManager$markAsSynced$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "There were some subscriber attributes errors: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$markAsSynced$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesManager$markAsSynced$$inlined$log$2 extends Lambda {
    final String $appUserID$inlined;
    final Map $attributesToMarkAsSynced$inlined;
    final LogIntent $intent;

    public SubscriberAttributesManager$markAsSynced$$inlined$log$2(LogIntent p0, String p1, Map p2) {
        $intent = p0;
        $appUserID$inlined = p1;
        $attributesToMarkAsSynced$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$markAsSynced$$inlined$log$2.invoke();
        return SubscriberAttributesManager$markAsSynced$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Arrays.copyOf(StringBuilder.append(..), 1);
        String.format("Marking the following attributes as synced for App User ID: %s", Arrays.copyOf(..));
        $attributesToMarkAsSynced$inlined.values();
        CollectionsKt.S(Map.values(..), "\n", 0, 0, 0, 62);
        String.format(..).concat(CollectionsKt.S(..));
        new StringBuilder(..).append(String.concat(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$setAttributionID$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$setAttributionID$1 extends Lambda {
    final Function1 $setAttributes;

    public SubscriberAttributesManager$setAttributionID$1(Function1 p0) {
        $setAttributes = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesManager$setAttributionID$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        $setAttributes.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$setAttributionID$setAttributes$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$setAttributionID$setAttributes$1 extends Lambda {
    final String $appUserID;
    final SubscriberAttributeKey$AttributionIds $attributionKey;
    final String $value;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$setAttributionID$setAttributes$1(SubscriberAttributeKey$AttributionIds p0, String p1, SubscriberAttributesManager p2, String p3) {
        $attributionKey = p0;
        $value = p1;
        this$0 = p2;
        $appUserID = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesManager$setAttributionID$setAttributes$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        $attributionKey.getBackendKey();
        new Pair(SubscriberAttributeKey.getBackendKey(..), $value);
        um3.b(new Pair(..));
        c.j(um3.b(..), p0);
        this$0.setAttributes(c.j(..), $appUserID);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1 extends Lambda {
    final Function0 $completion;
    final String $currentAppUserID;
    final Delay $delay;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1(SubscriberAttributesManager p0, Function0 p1, Delay p2, String p3) {
        this$0 = p0;
        $completion = p1;
        $delay = p2;
        $currentAppUserID = p3;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.getDeviceCache();
        SubscriberAttributesCache.getUnsyncedSubscriberAttributes();
        new LinkedHashMap();
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_17:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3b;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        StringsKt.N(Map$Entry.getKey(..));
        if (if-nez(StringsKt.N(..))) goto L_17;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_3b:
        new LinkedHashMap(..).isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_20c;
        new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_10b:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_204;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_204:
        if (if-eqz($completion)) goto L_266;
        $completion.invoke();
        return;
      L_20c:
        Function0.invoke(..).size();
        new Object();
        Function0.invoke(..).entrySet();
        Map.entrySet(..).iterator();
      L_227:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_266;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        this$0.getBackend();
        BackendHelpersKt.toBackendMap(Map$Entry.getValue(..));
        new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1(this$0, Map$Entry.getKey(..), Map$Entry.getValue(..), $currentAppUserID, new Object(..), $completion, Map.size(..));
        new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2(this$0, Map$Entry.getKey(..), Map$Entry.getValue(..), new Object(..), $completion, Map.size(..));
        SubscriberAttributesPoster.postSubscriberAttributes(BackendHelpersKt.toBackendMap(..), Map$Entry.getKey(..), $delay, new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1(..), new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2);
      L_266:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1 extends Lambda {
    final Function0 $completion;
    final String $currentAppUserID;
    final Ref$IntRef $currentSyncedAttributeCount;
    final String $syncingAppUserID;
    final Map $unsyncedAttributesForUser;
    final int $unsyncedStoredAttributesCount;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1(SubscriberAttributesManager p0, String p1, Map p2, String p3, Ref$IntRef p4, Function0 p5, int p6) {
        this$0 = p0;
        $syncingAppUserID = p1;
        $unsyncedAttributesForUser = p2;
        $currentAppUserID = p3;
        $currentSyncedAttributeCount = p4;
        $completion = p5;
        $unsyncedStoredAttributesCount = p6;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.markAsSynced($syncingAppUserID, $unsyncedAttributesForUser, EmptyList.d);
        new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1(LogIntent.RC_SUCCESS, $syncingAppUserID);
        LogIntent.RC_SUCCESS.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d7:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d0;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d0:
        Intrinsics.c($currentAppUserID, $syncingAppUserID);
        if (if-nez(Intrinsics.c(..))) goto L_1e5;
        this$0.getDeviceCache();
        SubscriberAttributesCache.clearSubscriberAttributesIfSyncedForSubscriber($syncingAppUserID);
      L_1e5:
        d = d;
        if (if-eqz($completion)) goto L_1f8;
        if (if-ne(d, $unsyncedStoredAttributesCount)) goto L_1f8;
        $completion.invoke();
      L_1f8:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $syncingAppUserID$inlined;

    public SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $syncingAppUserID$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1.invoke();
        return SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$1$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Subscriber attributes synced successfully for App User ID: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2 extends Lambda {
    final Function0 $completion;
    final Ref$IntRef $currentSyncedAttributeCount;
    final String $syncingAppUserID;
    final Map $unsyncedAttributesForUser;
    final int $unsyncedStoredAttributesCount;
    final SubscriberAttributesManager this$0;

    public SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2(SubscriberAttributesManager p0, String p1, Map p2, Ref$IntRef p3, Function0 p4, int p5) {
        this$0 = p0;
        $syncingAppUserID = p1;
        $unsyncedAttributesForUser = p2;
        $currentSyncedAttributeCount = p3;
        $completion = p4;
        $unsyncedStoredAttributesCount = p5;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p1.booleanValue();
        SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2.invoke(p0, Boolean.booleanValue(..), p2);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, boolean p1, List p2) {
        p0.getClass();
        p2.getClass();
        if (if-eqz(p1)) goto L_11;
        this$0.markAsSynced($syncingAppUserID, $unsyncedAttributesForUser, p2);
      L_11:
        new SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1(LogIntent.RC_ERROR, $syncingAppUserID, p0);
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_dd:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d6:
        d = d;
        if (if-eqz($completion)) goto L_1e9;
        if (if-ne(d, $unsyncedStoredAttributesCount)) goto L_1e9;
        $completion.invoke();
      L_1e9:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;
    final String $syncingAppUserID$inlined;

    public SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1(LogIntent p0, String p1, PurchasesError p2) {
        $intent = p0;
        $syncingAppUserID$inlined = p1;
        $error$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1.invoke();
        return SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$2$2$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 2, "Error when syncing subscriber attributes. App User ID: %s, Error: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

public final class SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1.invoke();
        return SubscriberAttributesManager$synchronizeSubscriberAttributesForAllUsers$1$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" No subscriber attributes to synchronize.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesPoster$postSubscriberAttributes$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesPoster$postSubscriberAttributes$1 extends Lambda {
    final u52 $onErrorHandler;

    public SubscriberAttributesPoster$postSubscriberAttributes$1(u52 p0) {
        $onErrorHandler = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SubscriberAttributesPoster$postSubscriberAttributes$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        $onErrorHandler.invoke(p0, Boolean.FALSE, EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesPoster$postSubscriberAttributes$2
// ============================================================
package com.revenuecat.purchases.subscriberattributes;

final class SubscriberAttributesPoster$postSubscriberAttributes$2 extends Lambda {
    final u52 $onErrorHandler;
    final Function0 $onSuccessHandler;

    public SubscriberAttributesPoster$postSubscriberAttributes$2(Function0 p0, u52 p1) {
        $onSuccessHandler = p0;
        $onErrorHandler = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p1.intValue();
        SubscriberAttributesPoster$postSubscriberAttributes$2.invoke(p0, Number.intValue(..), p2);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, int p1, JSONObject p2) {
        p2.getClass();
        if (if-eqz(p0)) goto L_33;
        RCHTTPStatusCodes.INSTANCE.isServerError(p1);
        if (if-ne(p1, 404)) goto L_15;
      L_15:
      L_16:
        if (if-nez(RCHTTPStatusCodes.isServerError(..))) goto L_1b;
        if (if-nez(0)) goto L_1b;
      L_1b:
        p0.getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.InvalidSubscriberAttributesError)) goto L_29;
        BackendHelpersKt.getAttributeErrors(p2);
      L_29:
        Boolean.valueOf(1);
        $onErrorHandler.invoke(p0, Boolean.valueOf(..), BackendHelpersKt.getAttributeErrors(..));
      L_33:
      L_34:
        if (if-nez(0)) goto L_3b;
        $onSuccessHandler.invoke();
      L_3b:
        return;
    }

}

