// Package bundle: com.revenuecat.purchases.subscriberattributes.caching (8 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.CachingHelpersKt
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class CachingHelpersKt {
    public static final JSONObject toJSONObject(Map p0) {
        p0.getClass();
        new JSONObject();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_10:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_59;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new JSONObject();
        Map$Entry.getValue(..).entrySet();
        Map.entrySet(..).iterator();
      L_35:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_55;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).toJSONObject();
        new JSONObject(..).put(Map$Entry.getKey(..), SubscriberAttribute.toJSONObject(..));
      L_55:
        new JSONObject(..).put(Map$Entry.getKey(..), new JSONObject(..));
      L_59:
        new JSONObject();
        new JSONObject(..).put("attributes", new JSONObject(..));
        return new JSONObject(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesCache
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class SubscriberAttributesCache {
    private final DeviceCache deviceCache;
    private final y63 subscriberAttributesCacheKey$delegate;

    public SubscriberAttributesCache(DeviceCache p0) {
        p0.getClass();
        new Object();
        deviceCache = p0;
        new SubscriberAttributesCache$subscriberAttributesCacheKey$2(new Object(..));
        a.b(new SubscriberAttributesCache$subscriberAttributesCacheKey$2(..));
        subscriberAttributesCacheKey$delegate = a.b(..);
        return;
    }

    private final void deleteSyncedSubscriberAttributesForOtherUsers(String p0, SharedPreferences$Editor p1) {
        new SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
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
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_fe:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder("[Purchases] - ");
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
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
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
        if (if-gtz(Enum.compareTo(..))) goto L_227;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_227:
        SubscriberAttributesCache.getAllStoredSubscriberAttributes();
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_23c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29b;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Intrinsics.c(p0, Map$Entry.getKey(..));
        if (if-nez(Intrinsics.c(..))) goto L_291;
        new LinkedHashMap();
        Map$Entry.getValue(..).entrySet();
        Map.entrySet(..).iterator();
      L_267:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28b;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).isSynced();
        if (if-nez(SubscriberAttribute.isSynced(..))) goto L_267;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_28b:
        new Pair(Map$Entry.getKey(..), new LinkedHashMap(..));
      L_291:
        new Pair(Map$Entry.getKey(..), new Pair(..));
      L_297:
        new ArrayList(..).add(new Pair(..));
      L_29b:
        c.o(new ArrayList(..));
        new LinkedHashMap();
        c.o(..).entrySet();
        Map.entrySet(..).iterator();
      L_2ac:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d0;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_2ac;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_2d0:
        SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease();
        CachingHelpersKt.toJSONObject(new LinkedHashMap(..));
        CachingHelpersKt.toJSONObject(..).toString();
        p1.putString(SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..), JSONObject.toString(..));
        return;
      L_2e1:
        throw SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..);
    }

    private final Map filterUnsynced(Map p0, String p1) {
        new LinkedHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).isSynced();
        if (if-nez(SubscriberAttribute.isSynced(..))) goto L_d;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_31:
        new SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1(LogIntent.DEBUG, new LinkedHashMap(..), p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1f3:
        return new LinkedHashMap(..);
    }

    private final void putAttributes(DeviceCache p0, Map p1) {
        SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease();
        CachingHelpersKt.toJSONObject(p1);
        CachingHelpersKt.toJSONObject(..).toString();
        JSONObject.toString(..).getClass();
        deviceCache.putString$purchases_defaultsRelease(SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..), JSONObject.toString(..));
        return;
    }

    public final void cleanUpSubscriberAttributeCache(String p0, SharedPreferences$Editor p1) {
        p0.getClass();
        p1.getClass();
        SubscriberAttributesMigrationExtensionsKt.migrateSubscriberAttributesIfNeeded(this, p1);
        SubscriberAttributesCache.deleteSyncedSubscriberAttributesForOtherUsers(p0, p1);
        return;
        throw p0;
    }

    public final void clearAllSubscriberAttributesFromUser(String p0) {
        p0.getClass();
        new SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_101:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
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
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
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
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_22a:
        SubscriberAttributesCache.getAllStoredSubscriberAttributes();
        c.r(SubscriberAttributesCache.getAllStoredSubscriberAttributes(..));
        c.r(..).remove(p0);
        c.p(c.r(..));
        SubscriberAttributesCache.putAttributes(deviceCache, c.p(..));
        return;
      L_240:
        throw c.p(..);
    }

    public final void clearSubscriberAttributesIfSyncedForSubscriber(String p0) {
        p0.getClass();
        SubscriberAttributesCache.getUnsyncedSubscriberAttributes(p0);
        Map.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_14;
        SubscriberAttributesCache.clearAllSubscriberAttributesFromUser(p0);
      L_14:
        return;
      L_16:
        throw p0;
    }

    public final Map getAllStoredSubscriberAttributes() {
        SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease();
        deviceCache.getJSONObjectOrNull$purchases_defaultsRelease(SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..));
        if (if-eqz(DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..))) goto L_16;
        SubscriberAttributesFactoriesKt.buildSubscriberAttributesMapPerUser(DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..));
        if (if-eqz(SubscriberAttributesFactoriesKt.buildSubscriberAttributesMapPerUser(..))) goto L_16;
      L_16:
        c.c();
      L_1a:
        return c.c(..);
      L_1c:
        throw c.c(..);
    }

    public final Map getAllStoredSubscriberAttributes(String p0) {
        p0.getClass();
        SubscriberAttributesCache.getAllStoredSubscriberAttributes();
        Map.get(p0);
        if (if-nez(Map.get(..))) goto L_17;
        c.c();
      L_17:
        return c.c(..);
      L_19:
        throw c.c(..);
    }

    public final DeviceCache getDeviceCache$purchases_defaultsRelease() {
        return deviceCache;
    }

    public final String getSubscriberAttributesCacheKey$purchases_defaultsRelease() {
        y63.getValue();
        return y63.getValue(..);
    }

    public final Map getUnsyncedSubscriberAttributes() {
        SubscriberAttributesCache.getAllStoredSubscriberAttributes();
        Map.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_1c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_45;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        SubscriberAttributesCache.filterUnsynced(Map$Entry.getValue(..), Map$Entry.getKey(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), SubscriberAttributesCache.filterUnsynced(..));
      L_45:
        new LinkedHashMap();
        new LinkedHashMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_52:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_76;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_52;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_76:
        return new LinkedHashMap(..);
      L_78:
        throw new LinkedHashMap(..);
    }

    public final Map getUnsyncedSubscriberAttributes(String p0) {
        p0.getClass();
        SubscriberAttributesCache.getAllStoredSubscriberAttributes(p0);
        SubscriberAttributesCache.filterUnsynced(SubscriberAttributesCache.getAllStoredSubscriberAttributes(..), p0);
        return SubscriberAttributesCache.filterUnsynced(..);
        throw SubscriberAttributesCache.filterUnsynced(..);
    }

    public final void setAttributes(String p0, Map p1) {
        p0.getClass();
        p1.getClass();
        SubscriberAttributesCache.getAllStoredSubscriberAttributes();
        Map.get(p0);
        if (if-nez(Map.get(..))) goto L_1a;
        c.c();
      L_1a:
        c.j(c.c(..), p1);
        new Pair(p0, c.j(..));
        um3.b(new Pair(..));
        c.j(SubscriberAttributesCache.getAllStoredSubscriberAttributes(..), um3.b(..));
        SubscriberAttributesCache.putAttributes(deviceCache, c.j(..));
        return;
      L_32:
        throw c.j(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesCacheKt
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class SubscriberAttributesCacheKt {
}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesMigrationExtensionsKt
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class SubscriberAttributesMigrationExtensionsKt {
    public static final Map getAllLegacyStoredSubscriberAttributes(SubscriberAttributesCache p0) {
        p0.getClass();
        SubscriberAttributesMigrationExtensionsKt.legacySubscriberAttributesCacheKey(p0, "");
        p0.getDeviceCache$purchases_defaultsRelease();
        DeviceCache.findKeysThatStartWith$purchases_defaultsRelease(SubscriberAttributesMigrationExtensionsKt.legacySubscriberAttributesCacheKey(..));
        ok0.p(DeviceCache.findKeysThatStartWith$purchases_defaultsRelease(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_25;
      L_25:
        new LinkedHashMap(16);
        Iterable.iterator();
      L_2e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_66;
        Iterable.iterator(..).next();
        StringsKt.V(Iterator.next(..), v5, 0, 6);
        StringsKt.V(..).get(1);
        p0.getDeviceCache$purchases_defaultsRelease();
        DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(Iterator.next(..));
        if (if-eqz(DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..))) goto L_5e;
        SubscriberAttributesFactoriesKt.buildLegacySubscriberAttributes(DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..));
        if (if-eqz(SubscriberAttributesFactoriesKt.buildLegacySubscriberAttributes(..))) goto L_5e;
      L_5e:
        c.c();
      L_62:
        new LinkedHashMap(..).put(List.get(..), c.c(..));
      L_66:
        return new LinkedHashMap(..);
      L_68:
        throw p0;
    }

    public static final String legacySubscriberAttributesCacheKey(SubscriberAttributesCache p0, String p1) {
        p0.getClass();
        p1.getClass();
        new StringBuilder();
        p0.getSubscriberAttributesCacheKey$purchases_defaultsRelease();
        new StringBuilder(..).append(SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public static final void migrateSubscriberAttributes(SubscriberAttributesCache p0, Map p1, SharedPreferences$Editor p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getAllStoredSubscriberAttributes();
        c.r(SubscriberAttributesCache.getAllStoredSubscriberAttributes(..));
        p1.entrySet();
        Map.entrySet(..).iterator();
      L_1c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_52;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map.get(Map$Entry.getKey(..));
        if (if-nez(Map.get(..))) goto L_43;
        c.c();
      L_43:
        c.j(Map$Entry.getValue(..), c.c(..));
        c.r(..).put(Map$Entry.getKey(..), c.j(..));
        SubscriberAttributesMigrationExtensionsKt.legacySubscriberAttributesCacheKey(p0, Map$Entry.getKey(..));
        p2.remove(SubscriberAttributesMigrationExtensionsKt.legacySubscriberAttributesCacheKey(..));
      L_52:
        p0.getSubscriberAttributesCacheKey$purchases_defaultsRelease();
        CachingHelpersKt.toJSONObject(c.r(..));
        CachingHelpersKt.toJSONObject(..).toString();
        p2.putString(SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..), JSONObject.toString(..));
        return;
      L_63:
        throw SubscriberAttributesCache.getSubscriberAttributesCacheKey$purchases_defaultsRelease(..);
    }

    public static final void migrateSubscriberAttributesIfNeeded(SubscriberAttributesCache p0, SharedPreferences$Editor p1) {
        p0.getClass();
        p1.getClass();
        SubscriberAttributesMigrationExtensionsKt.getAllLegacyStoredSubscriberAttributes(p0);
        Map.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_14;
      L_14:
      L_15:
        if (if-eqz(0)) goto L_1d;
        SubscriberAttributesMigrationExtensionsKt.migrateSubscriberAttributes(p0, 0, p1);
      L_1d:
        return;
      L_1f:
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1 extends Lambda {
    final String $appUserID$inlined;
    final LogIntent $intent;

    public SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $appUserID$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1.invoke();
        return SubscriberAttributesCache$clearAllSubscriberAttributesFromUser$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Deleting subscriber attributes for %s from cache", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1 extends Lambda {
    final String $currentAppUserID$inlined;
    final LogIntent $intent;

    public SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $currentAppUserID$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1.invoke();
        return SubscriberAttributesCache$deleteSyncedSubscriberAttributesForOtherUsers$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Deleting old synced subscriber attributes that don't belong to %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

public final class SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1 extends Lambda {
    final String $appUserID$inlined;
    final LogIntent $intent;
    final Map $unsyncedAttributesByKey$inlined;

    public SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1(LogIntent p0, Map p1, String p2) {
        $intent = p0;
        $unsyncedAttributesByKey$inlined = p1;
        $appUserID$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1.invoke();
        return SubscriberAttributesCache$filterUnsynced$lambda$10$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $unsyncedAttributesByKey$inlined.size();
        Integer.valueOf(Map.size(..));
        Arrays.copyOf(v1, 2);
        String.format("Found %d unsynced attributes for App User ID: %s", Arrays.copyOf(..));
        $unsyncedAttributesByKey$inlined.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_56;
        $unsyncedAttributesByKey$inlined.values();
        CollectionsKt.S(Map.values(..), "\n", 0, 0, 0, 62);
      L_56:
      L_58:
        String.format(..).concat("");
        new StringBuilder(..).append(String.concat(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.subscriberattributes.caching.SubscriberAttributesCache$subscriberAttributesCacheKey$2
// ============================================================
package com.revenuecat.purchases.subscriberattributes.caching;

final class SubscriberAttributesCache$subscriberAttributesCacheKey$2 extends Lambda {
    final SubscriberAttributesCache this$0;

    public SubscriberAttributesCache$subscriberAttributesCacheKey$2(SubscriberAttributesCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SubscriberAttributesCache$subscriberAttributesCacheKey$2.invoke();
        return SubscriberAttributesCache$subscriberAttributesCacheKey$2.invoke(..);
    }

    public final String invoke() {
        this$0.getDeviceCache$purchases_defaultsRelease();
        DeviceCache.newKey$purchases_defaultsRelease("subscriberAttributes");
        return DeviceCache.newKey$purchases_defaultsRelease(..);
    }

}

