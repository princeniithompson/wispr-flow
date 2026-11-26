// Package bundle: com.revenuecat.purchases.common.caching (39 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DateExtensionsKt
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DateExtensionsKt {
    private static final long CACHE_REFRESH_PERIOD_IN_BACKGROUND;
    private static final long CACHE_REFRESH_PERIOD_IN_FOREGROUND;

    static <clinit>() {
        dd0.k0(5, DurationUnit.w);
        CACHE_REFRESH_PERIOD_IN_FOREGROUND = dd0.k0(..);
        dd0.k0(25, DurationUnit.A);
        CACHE_REFRESH_PERIOD_IN_BACKGROUND = dd0.k0(..);
        return;
    }

    public static final long cacheDuration(boolean p0) {
        if (if-eqz(p0)) goto L_5;
        return DateExtensionsKt.CACHE_REFRESH_PERIOD_IN_BACKGROUND;
      L_5:
        return DateExtensionsKt.CACHE_REFRESH_PERIOD_IN_FOREGROUND;
    }

    public static final boolean isCacheStale(Date p0, boolean p1, DateProvider p2, Function1 p3) {
        p2.getClass();
        p3.getClass();
        if (if-eqz(p0)) goto L_1dc;
        new DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1(LogIntent.DEBUG, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d2:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cb;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cb:
        Boolean.valueOf(p1);
        p3.invoke(Boolean.valueOf(..));
        DateExtensionsKt.isCacheStale-8Mi8wO0(p0, d, Function0.invoke(..), p2);
        return DateExtensionsKt.isCacheStale-8Mi8wO0(..);
      L_1dc:
        return 1;
    }

    public static boolean isCacheStale$default(Date p0, boolean p1, DateProvider p2, Function1 p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_9;
        new DefaultDateProvider();
      L_9:
        if (if-eqz(p4)) goto L_f;
      L_f:
        DateExtensionsKt.isCacheStale(p0, p1, new DefaultDateProvider(..), DateExtensionsKt$isCacheStale$1.INSTANCE);
        return DateExtensionsKt.isCacheStale(..);
    }

    public static final boolean isCacheStale-8Mi8wO0(Date p0, long p1, DateProvider p2) {
        p2.getClass();
        if (if-eqz(p0)) goto L_24;
        p2.getNow();
        DateProvider.getNow(..).getTime();
        p0.getTime();
        dd0.l0(Date.getTime(..), v2, DurationUnit.i);
        xh1.d(dd0.l0(..), v2, p1, v7);
        if (if-ltz(xh1.d(..))) goto L_22;
        return 1;
      L_22:
        return 0;
      L_24:
        return 1;
    }

    public static boolean isCacheStale-8Mi8wO0$default(Date p0, long p1, DateProvider p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_9;
        new DefaultDateProvider();
      L_9:
        DateExtensionsKt.isCacheStale-8Mi8wO0(p0, p1, v2, new DefaultDateProvider(..));
        return DateExtensionsKt.isCacheStale-8Mi8wO0(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache
// ============================================================
package com.revenuecat.purchases.common.caching;

public class DeviceCache {
    private static final String CUSTOMER_INFO_ORIGINAL_SOURCE_KEY = "customer_info_original_source";
    private static final String CUSTOMER_INFO_REQUEST_DATE_KEY = "customer_info_request_date";
    private static final String CUSTOMER_INFO_SCHEMA_VERSION_KEY = "schema_version";
    private static final String CUSTOMER_INFO_VERIFICATION_RESULT_KEY = "verification_result";
    private static final DeviceCache$Companion Companion;
    private final String apiKey;
    private final y63 apiKeyPrefix$delegate;
    private final y63 appUserIDCacheKey$delegate;
    private final String attributionCacheKey;
    private final y63 customerInfoCachesLastUpdatedCacheBaseKey$delegate;
    private final DateProvider dateProvider;
    private final y63 legacyAppUserIDCacheKey$delegate;
    private final y63 legacyTokensCacheKey$delegate;
    private final y63 offeringsResponseCacheKey$delegate;
    private final SharedPreferences preferences;
    private final y63 productEntitlementMappingCacheKey$delegate;
    private final y63 productEntitlementMappingLastUpdatedCacheKey$delegate;
    private final y63 storefrontCacheKey$delegate;
    private Map tokenMapCache;
    private final y63 tokensCacheKey$delegate;
    private final y63 virtualCurrenciesCacheBaseKey$delegate;
    private final y63 virtualCurrenciesLastUpdatedCacheBaseKey$delegate;

    static <clinit>() {
        new DeviceCache$Companion(0);
        Companion = new DeviceCache$Companion(..);
        return;
    }

    public DeviceCache(SharedPreferences p0, String p1, DateProvider p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        preferences = p0;
        apiKey = p1;
        dateProvider = p2;
        new DeviceCache$apiKeyPrefix$2(new Object(..));
        a.b(new DeviceCache$apiKeyPrefix$2(..));
        apiKeyPrefix$delegate = a.b(..);
        new DeviceCache$legacyAppUserIDCacheKey$2(new Object(..));
        a.b(new DeviceCache$legacyAppUserIDCacheKey$2(..));
        legacyAppUserIDCacheKey$delegate = a.b(..);
        new DeviceCache$appUserIDCacheKey$2(new Object(..));
        a.b(new DeviceCache$appUserIDCacheKey$2(..));
        appUserIDCacheKey$delegate = a.b(..);
        attributionCacheKey = "com.revenuecat.purchases..attribution";
        new DeviceCache$legacyTokensCacheKey$2(new Object(..));
        a.b(new DeviceCache$legacyTokensCacheKey$2(..));
        legacyTokensCacheKey$delegate = a.b(..);
        new DeviceCache$tokensCacheKey$2(new Object(..));
        a.b(new DeviceCache$tokensCacheKey$2(..));
        tokensCacheKey$delegate = a.b(..);
        a.b(DeviceCache$storefrontCacheKey$2.INSTANCE);
        storefrontCacheKey$delegate = a.b(..);
        new DeviceCache$productEntitlementMappingCacheKey$2(new Object(..));
        a.b(new DeviceCache$productEntitlementMappingCacheKey$2(..));
        productEntitlementMappingCacheKey$delegate = a.b(..);
        new DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2(new Object(..));
        a.b(new DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2(..));
        productEntitlementMappingLastUpdatedCacheKey$delegate = a.b(..);
        new DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2(new Object(..));
        a.b(new DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2(..));
        customerInfoCachesLastUpdatedCacheBaseKey$delegate = a.b(..);
        new DeviceCache$virtualCurrenciesCacheBaseKey$2(new Object(..));
        a.b(new DeviceCache$virtualCurrenciesCacheBaseKey$2(..));
        virtualCurrenciesCacheBaseKey$delegate = a.b(..);
        new DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2(new Object(..));
        a.b(new DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2(..));
        virtualCurrenciesLastUpdatedCacheBaseKey$delegate = a.b(..);
        new DeviceCache$offeringsResponseCacheKey$2(new Object(..));
        a.b(new DeviceCache$offeringsResponseCacheKey$2(..));
        offeringsResponseCacheKey$delegate = a.b(..);
        return;
    }

    public DeviceCache(SharedPreferences p0, String p1, DateProvider p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new DeviceCache(p0, p1, new DefaultDateProvider(..));
        return;
    }

    public static final String access$getApiKey$p(DeviceCache p0) {
        return apiKey;
    }

    public static final String access$getApiKeyPrefix(DeviceCache p0) {
        p0.getApiKeyPrefix();
        return DeviceCache.getApiKeyPrefix(..);
    }

    public static void addSuccessfullyPostedToken$default(DeviceCache p0, String p1, Boolean p2, int p3, Object p4) {
        if (if-nez(p4)) goto L_b;
        if (if-eqz(p3)) goto L_7;
      L_7:
        p0.addSuccessfullyPostedToken(p1, 0);
        return;
      L_b:
        ts3.m("Super calls with default arguments not supported in this target, function: addSuccessfullyPostedToken");
        return;
    }

    private final SharedPreferences$Editor clearAppUserID(SharedPreferences$Editor p0) {
        DeviceCache.getAppUserIDCacheKey$purchases_defaultsRelease();
        p0.remove(DeviceCache.getAppUserIDCacheKey$purchases_defaultsRelease(..));
        DeviceCache.getLegacyAppUserIDCacheKey$purchases_defaultsRelease();
        p0.remove(DeviceCache.getLegacyAppUserIDCacheKey$purchases_defaultsRelease(..));
        return p0;
    }

    private final SharedPreferences$Editor clearCustomerInfo(SharedPreferences$Editor p0) {
        DeviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_d;
        DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..));
        p0.remove(DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(..));
      L_d:
        DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..))) goto L_1a;
        DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..));
        p0.remove(DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(..));
      L_1a:
        return p0;
    }

    private final SharedPreferences$Editor clearCustomerInfoCacheTimestamp(SharedPreferences$Editor p0, String p1) {
        DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(p1);
        p0.remove(DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(..));
        return p0;
    }

    private final SharedPreferences$Editor clearVirtualCurrenciesCache(SharedPreferences$Editor p0, String p1) {
        DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(p1);
        p0.remove(DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(..));
        DeviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_14;
        DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..));
        p0.remove(DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(..));
      L_14:
        DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..))) goto L_21;
        DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..));
        p0.remove(DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(..));
      L_21:
        return p0;
    }

    private final SharedPreferences$Editor clearVirtualCurrenciesCacheTimestamp(SharedPreferences$Editor p0, String p1) {
        DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(p1);
        p0.remove(DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(..));
        DeviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_14;
        DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..));
        p0.remove(DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(..));
      L_14:
        DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..))) goto L_21;
        DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..));
        p0.remove(DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(..));
      L_21:
        return p0;
    }

    private final String getApiKeyPrefix() {
        apiKeyPrefix$delegate.getValue();
        return y63.getValue(..);
    }

    public static void getAppUserIDCacheKey$purchases_defaultsRelease$annotations() {
        return;
    }

    private final Date getCustomerInfoCachesLastUpdated(String p0) {
        DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(p0);
        preferences.getLong(DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(..), 0L, v3);
        new Date(SharedPreferences.getLong(..), 0L);
        return new Date(..);
        throw DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(..);
    }

    private final String getCustomerInfoCachesLastUpdatedCacheBaseKey() {
        y63.getValue();
        return y63.getValue(..);
    }

    public static void getLegacyAppUserIDCacheKey$purchases_defaultsRelease$annotations() {
        return;
    }

    private final String getOfferingsResponseCacheKey() {
        offeringsResponseCacheKey$delegate.getValue();
        return y63.getValue(..);
    }

    private final String getProductEntitlementMappingCacheKey() {
        y63.getValue();
        return y63.getValue(..);
    }

    private final Date getProductEntitlementMappingLastUpdated() {
        DeviceCache.getProductEntitlementMappingLastUpdatedCacheKey();
        preferences.contains(DeviceCache.getProductEntitlementMappingLastUpdatedCacheKey(..));
        if (if-eqz(SharedPreferences.contains(..))) goto L_1e;
        DeviceCache.getProductEntitlementMappingLastUpdatedCacheKey();
        preferences.getLong(DeviceCache.getProductEntitlementMappingLastUpdatedCacheKey(..), -1L, v3);
        new Date(SharedPreferences.getLong(..), -1L);
        return new Date(..);
      L_1e:
        return 0;
    }

    private final String getProductEntitlementMappingLastUpdatedCacheKey() {
        y63.getValue();
        return y63.getValue(..);
    }

    public static void getStorefrontCacheKey$purchases_defaultsRelease$annotations() {
        return;
    }

    private final Map getTokenMap() {
        if (if-eqz(tokenMapCache)) goto L_7;
        return tokenMapCache;
      L_7:
        DeviceCache.loadTokenMapFromPreferences();
        tokenMapCache = DeviceCache.loadTokenMapFromPreferences(..);
        return DeviceCache.loadTokenMapFromPreferences(..);
        throw DeviceCache.loadTokenMapFromPreferences(..);
    }

    private final String getVirtualCurrenciesCacheBaseKey() {
        y63.getValue();
        return y63.getValue(..);
    }

    private final Date getVirtualCurrenciesCacheLastUpdated(String p0) {
        DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(p0);
        preferences.getLong(DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(..), 0L, v3);
        new Date(SharedPreferences.getLong(..), 0L);
        return new Date(..);
        throw DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(..);
    }

    private final String getVirtualCurrenciesLastUpdatedCacheBaseKey() {
        y63.getValue();
        return y63.getValue(..);
    }

    private final Map loadTokenMapFromPreferences() {
        DeviceCache.getTokensCacheKey$purchases_defaultsRelease();
        preferences.getString(DeviceCache.getTokensCacheKey$purchases_defaultsRelease(..), 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_26;
        DeviceCacheKt.access$getTokenMapSerializer$p();
        xu2.d.b(SharedPreferences.getString(..), DeviceCacheKt.access$getTokenMapSerializer$p(..));
        return xu2.b(..);
        c.c();
        c.c();
      L_25:
        return c.c(..);
      L_26:
        c.c(..).getLegacyTokensCacheKey$purchases_defaultsRelease();
        preferences.getStringSet(DeviceCache.getLegacyTokensCacheKey$purchases_defaultsRelease(..), 0);
        if (if-eqz(SharedPreferences.getStringSet(..))) goto L_39;
        CollectionsKt.q0(SharedPreferences.getStringSet(..));
      L_39:
      L_3a:
        if (if-eqz(0)) goto L_2a1;
        ok0.p(0, 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_4f;
      L_4f:
        new LinkedHashMap(16);
        0.iterator();
      L_56:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6d;
        Iterable.iterator(..).next();
        new TokenCacheEntry(0, 1, 0);
        new LinkedHashMap(..).put(Iterator.next(..), new TokenCacheEntry(..));
      L_6d:
        c.c(..).saveTokenMap(new LinkedHashMap(..));
        preferences.edit();
        c.c(..).getLegacyTokensCacheKey$purchases_defaultsRelease();
        SharedPreferences.edit(..).remove(DeviceCache.getLegacyTokensCacheKey$purchases_defaultsRelease(..));
        SharedPreferences$Editor.remove(..).apply();
        new DeviceCache$loadTokenMapFromPreferences$$inlined$log$1(LogIntent.DEBUG, new LinkedHashMap(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        return new LinkedHashMap(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2a0;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_29d:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_2a0:
        return new LinkedHashMap(..);
      L_2a1:
        c.c();
        return c.c(..);
        c.c();
        return c.c(..);
    }

    private final void saveTokenMap(Map p0) {
        new DeviceCache$saveTokenMap$$inlined$log$1(LogIntent.DEBUG, p0);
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
        DeviceCache.getTokensCacheKey$purchases_defaultsRelease();
        DeviceCacheKt.access$getTokenMapSerializer$p();
        xu2.d.d(DeviceCacheKt.access$getTokenMapSerializer$p(..), p0);
        DeviceCache.putString$purchases_defaultsRelease(DeviceCache.getTokensCacheKey$purchases_defaultsRelease(..), xu2.d(..));
        tokenMapCache = p0;
        return;
      L_23e:
        throw p0;
    }

    private final void setProductEntitlementMappingCacheTimestamp(Date p0) {
        preferences.edit();
        DeviceCache.getProductEntitlementMappingLastUpdatedCacheKey();
        p0.getTime();
        SharedPreferences.edit(..).putLong(DeviceCache.getProductEntitlementMappingLastUpdatedCacheKey(..), Date.getTime(..), v2);
        SharedPreferences$Editor.putLong(..).apply();
        return;
    }

    private final void setVirtualCurrenciesCacheTimestamp(String p0, Date p1) {
        preferences.edit();
        DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(p0);
        p1.getTime();
        SharedPreferences.edit(..).putLong(DeviceCache.virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(..), Date.getTime(..), v2);
        SharedPreferences$Editor.putLong(..).apply();
        return;
        throw SharedPreferences$Editor.putLong(..);
    }

    private final void setVirtualCurrenciesCacheTimestampToNow(String p0) {
        dateProvider.getNow();
        DeviceCache.setVirtualCurrenciesCacheTimestamp(p0, DateProvider.getNow(..));
        return;
        throw p0;
    }

    public final void addSuccessfullyPostedToken(String p0, Boolean p1) {
        p0.getClass();
        UtilsKt.sha1(p0);
        new DeviceCache$addSuccessfullyPostedToken$$inlined$log$1(LogIntent.DEBUG, p0, UtilsKt.sha1(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder(Function0.invoke(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_131:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_25d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_25d:
        DeviceCache.getTokenMap();
        c.r(DeviceCache.getTokenMap(..));
        new DeviceCache$addSuccessfullyPostedToken$$inlined$log$2(LogIntent.DEBUG, c.r(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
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
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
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
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_488;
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
        if (if-gtz(Enum.compareTo(..))) goto L_488;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_488:
        c.r(..).get(UtilsKt.sha1(..));
        if (if-nez(LinkedHashMap.get(..))) goto L_49e;
        new TokenCacheEntry(p1);
        c.r(..).put(UtilsKt.sha1(..), new TokenCacheEntry(..));
        DeviceCache.saveTokenMap(c.r(..));
      L_49e:
        if (if-eqz(p1)) goto L_4b6;
        new TokenCacheEntry(..).isAutoRenewing();
        Intrinsics.c(TokenCacheEntry.isAutoRenewing(..), p1);
        if (if-nez(Intrinsics.c(..))) goto L_4b6;
        new TokenCacheEntry(..).copy(p1);
        c.r(..).put(UtilsKt.sha1(..), TokenCacheEntry.copy(..));
        DeviceCache.saveTokenMap(c.r(..));
      L_4b6:
        return;
      L_4b8:
        throw c.r(..);
    }

    public final SharedPreferences$Editor cacheAppUserID$purchases_defaultsRelease(String p0, SharedPreferences$Editor p1) {
        p0.getClass();
        p1.getClass();
        DeviceCache.getAppUserIDCacheKey$purchases_defaultsRelease();
        p1.putString(DeviceCache.getAppUserIDCacheKey$purchases_defaultsRelease(..), p0);
        Object.getClass();
        return SharedPreferences$Editor.putString(..);
        throw SharedPreferences$Editor.putString(..);
    }

    public final void cacheAppUserID$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        SharedPreferences.edit(..).getClass();
        DeviceCache.cacheAppUserID$purchases_defaultsRelease(p0, SharedPreferences.edit(..));
        SharedPreferences$Editor.apply();
        return;
        throw DeviceCache.cacheAppUserID$purchases_defaultsRelease(..);
    }

    public final void cacheCustomerInfo$purchases_defaultsRelease(String p0, CustomerInfo p1) {
        p0.getClass();
        p1.getClass();
        p1.getRawData();
        CustomerInfo.getRawData(..).put("schema_version", 3);
        p1.getEntitlements();
        CustomerInfo.getEntitlements(..).getVerification();
        EntitlementInfos.getVerification(..).name();
        CustomerInfo.getRawData(..).put("verification_result", Enum.name(..));
        p1.getRequestDate();
        CustomerInfo.getRequestDate(..).getTime();
        CustomerInfo.getRawData(..).put("customer_info_request_date", Date.getTime(..), v3);
        p1.getOriginalSource$purchases_defaultsRelease();
        Enum.name();
        CustomerInfo.getRawData(..).put("customer_info_original_source", Enum.name(..));
        preferences.edit();
        DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(p0);
        CustomerInfo.getRawData(..).toString();
        SharedPreferences.edit(..).putString(DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(..), JSONObject.toString(..));
        SharedPreferences$Editor.apply();
        DeviceCache.setCustomerInfoCacheTimestampToNow$purchases_defaultsRelease(p0);
        return;
        throw p0;
    }

    public final void cacheOfferingsResponse$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        DeviceCache.getOfferingsResponseCacheKey();
        SharedPreferences.edit(..).putString(DeviceCache.getOfferingsResponseCacheKey(..), p0);
        SharedPreferences$Editor.apply();
        return;
        throw SharedPreferences$Editor.putString(..);
    }

    public final void cacheProductEntitlementMapping$purchases_defaultsRelease(ProductEntitlementMapping p0) {
        p0.getClass();
        p0.toJson$purchases_defaultsRelease();
        preferences.edit();
        DeviceCache.getProductEntitlementMappingCacheKey();
        JSONObject.toString();
        SharedPreferences.edit(..).putString(DeviceCache.getProductEntitlementMappingCacheKey(..), JSONObject.toString(..));
        SharedPreferences$Editor.apply();
        DeviceCache.setProductEntitlementMappingCacheTimestampToNow$purchases_defaultsRelease();
        return;
        throw SharedPreferences$Editor.putString(..);
    }

    public final void cacheVirtualCurrencies$purchases_defaultsRelease(String p0, VirtualCurrencies p1) {
        p0.getClass();
        p1.getClass();
        VirtualCurrencies.Companion.serializer();
        xu2.d.d(VirtualCurrencies$Companion.serializer(..), p1);
        preferences.edit();
        DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(p0);
        SharedPreferences.edit(..).putString(DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(..), xu2.d(..));
        SharedPreferences$Editor.apply();
        DeviceCache.setVirtualCurrenciesCacheTimestampToNow(p0);
        return;
        throw p0;
    }

    public final void cleanPreviouslySentTokens$purchases_defaultsRelease(Set p0) {
        p0.getClass();
        new DeviceCache$cleanPreviouslySentTokens$$inlined$log$1(LogIntent.DEBUG);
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
        DeviceCache.getTokenMap();
        new LinkedHashMap();
        DeviceCache.getTokenMap(..).entrySet();
        Map.entrySet(..).iterator();
      L_23b:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_25f;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        p0.contains(Map$Entry.getKey(..));
        if (if-eqz(Set.contains(..))) goto L_23b;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_25f:
        DeviceCache.saveTokenMap(new LinkedHashMap(..));
        return;
      L_264:
        throw p0;
    }

    public final void cleanupOldAttributionData$purchases_defaultsRelease() {
        preferences.edit();
        preferences.getAll();
        SharedPreferences.getAll(..).keySet();
        Map.keySet(..).iterator();
      L_15:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Set.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_15;
        d.t(Iterator.next(..), attributionCacheKey, 0);
        if (if-eqz(d.t(..))) goto L_15;
        SharedPreferences.edit(..).remove(Iterator.next(..));
      L_32:
        SharedPreferences.edit(..).apply();
        return;
      L_37:
        throw SharedPreferences.edit(..);
    }

    public final void clearCachesForAppUserID$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        SharedPreferences.edit(..).getClass();
        DeviceCache.clearCustomerInfo(SharedPreferences.edit(..));
        DeviceCache.clearAppUserID(DeviceCache.clearCustomerInfo(..));
        DeviceCache.clearCustomerInfoCacheTimestamp(DeviceCache.clearAppUserID(..), p0);
        DeviceCache.clearVirtualCurrenciesCacheTimestamp(DeviceCache.clearCustomerInfoCacheTimestamp(..), p0);
        DeviceCache.clearVirtualCurrenciesCache(DeviceCache.clearVirtualCurrenciesCacheTimestamp(..), p0);
        SharedPreferences$Editor.apply();
        return;
        throw DeviceCache.clearVirtualCurrenciesCache(..);
    }

    public final void clearCustomerInfoCache$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        SharedPreferences.edit(..).getClass();
        DeviceCache.clearCustomerInfoCache$purchases_defaultsRelease(p0, SharedPreferences.edit(..));
        SharedPreferences.edit(..).apply();
        return;
        throw p0;
    }

    public final void clearCustomerInfoCache$purchases_defaultsRelease(String p0, SharedPreferences$Editor p1) {
        p0.getClass();
        p1.getClass();
        DeviceCache.clearCustomerInfoCacheTimestamp(p1, p0);
        DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(p0);
        p1.remove(DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(..));
        return;
        throw DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(..);
    }

    public final void clearCustomerInfoCacheTimestamp$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        SharedPreferences.edit(..).getClass();
        DeviceCache.clearCustomerInfoCacheTimestamp(SharedPreferences.edit(..), p0);
        SharedPreferences$Editor.apply();
        return;
        throw DeviceCache.clearCustomerInfoCacheTimestamp(..);
    }

    public final void clearOfferingsResponseCache$purchases_defaultsRelease() {
        preferences.edit();
        DeviceCache.getOfferingsResponseCacheKey();
        SharedPreferences.edit(..).remove(DeviceCache.getOfferingsResponseCacheKey(..));
        SharedPreferences$Editor.remove(..).apply();
        return;
        throw SharedPreferences$Editor.remove(..);
    }

    public final void clearVirtualCurrenciesCache$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        SharedPreferences.edit(..).getClass();
        DeviceCache.clearVirtualCurrenciesCache$purchases_defaultsRelease(p0, SharedPreferences.edit(..));
        SharedPreferences.edit(..).apply();
        return;
        throw p0;
    }

    public final void clearVirtualCurrenciesCache$purchases_defaultsRelease(String p0, SharedPreferences$Editor p1) {
        p0.getClass();
        p1.getClass();
        DeviceCache.clearVirtualCurrenciesCacheTimestamp(p1, p0);
        DeviceCache.clearVirtualCurrenciesCache(p1, p0);
        return;
        throw p0;
    }

    public final String customerInfoCacheKey$purchases_defaultsRelease(String p0) {
        p0.getClass();
        new StringBuilder();
        DeviceCache.getLegacyAppUserIDCacheKey$purchases_defaultsRelease();
        new StringBuilder(..).append(DeviceCache.getLegacyAppUserIDCacheKey$purchases_defaultsRelease(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final String customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(String p0) {
        p0.getClass();
        new StringBuilder();
        DeviceCache.getCustomerInfoCachesLastUpdatedCacheBaseKey();
        new StringBuilder(..).append(DeviceCache.getCustomerInfoCachesLastUpdatedCacheBaseKey(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final Set findKeysThatStartWith$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.getAll();
        if (if-eqz(SharedPreferences.getAll(..))) goto L_47;
        new LinkedHashMap();
        SharedPreferences.getAll(..).entrySet();
        Map.entrySet(..).iterator();
      L_18:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_40;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).getClass();
        d.t(Map$Entry.getKey(..), p0, 0);
        if (if-eqz(d.t(..))) goto L_18;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_40:
        new LinkedHashMap(..).keySet();
        if (if-eqz(LinkedHashMap.keySet(..))) goto L_47;
        return LinkedHashMap.keySet(..);
      L_47:
        return EmptySet.d;
        return EmptySet.d;
    }

    public final List getActivePurchasesNotInCache$purchases_defaultsRelease(Map p0) {
        p0.getClass();
        DeviceCache.getPreviouslySentHashedTokens$purchases_defaultsRelease();
        c.g(p0, DeviceCache.getPreviouslySentHashedTokens$purchases_defaultsRelease(..));
        c.g(..).values();
        CollectionsKt.n0(Map.values(..));
        return CollectionsKt.n0(..);
        throw CollectionsKt.n0(..);
    }

    public final String getAppUserIDCacheKey$purchases_defaultsRelease() {
        appUserIDCacheKey$delegate.getValue();
        return y63.getValue(..);
    }

    public final String getAttributionCacheKey$purchases_defaultsRelease() {
        return attributionCacheKey;
    }

    public final String getCachedAppUserID$purchases_defaultsRelease() {
        DeviceCache.getAppUserIDCacheKey$purchases_defaultsRelease();
        preferences.getString(DeviceCache.getAppUserIDCacheKey$purchases_defaultsRelease(..), 0);
        return SharedPreferences.getString(..);
        throw SharedPreferences.getString(..);
    }

    public final CustomerInfo getCachedCustomerInfo$purchases_defaultsRelease(String p0) {
        p0.getClass();
        DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(p0);
        preferences.getString(DeviceCache.customerInfoCacheKey$purchases_defaultsRelease(..), 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_75;
        new JSONObject(SharedPreferences.getString(..));
        new JSONObject(..).optInt("schema_version");
        new JSONObject(..).has("verification_result");
        if (if-eqz(JSONObject.has(..))) goto L_2c;
        new JSONObject(..).getString("verification_result");
      L_2c:
      L_2e:
        new JSONObject(..).optLong("customer_info_request_date");
        Long.valueOf(JSONObject.optLong(..), v6);
        Long.valueOf(..).longValue();
        if (if-lez(Number.longValue(..))) goto L_41;
      L_41:
      L_42:
        if (if-eqz(0)) goto L_4f;
        0.longValue();
        new Date(Number.longValue(..), Number.longValue(..));
      L_4f:
      L_50:
        JSONObjectExtensionsKt.optNullableString(new JSONObject(..), "customer_info_original_source");
        CustomerInfoOriginalSource.Companion.fromString(JSONObjectExtensionsKt.optNullableString(..));
        new JSONObject(..).remove("verification_result");
        new JSONObject(..).remove("customer_info_request_date");
        new JSONObject(..).remove("customer_info_original_source");
        "NOT_REQUESTED".getClass();
        VerificationResult.valueOf("NOT_REQUESTED");
        if (if-ne(JSONObject.optInt(..), 3)) goto L_75;
        CustomerInfoFactory.INSTANCE.buildCustomerInfo(new JSONObject(..), 0, VerificationResult.valueOf(..), CustomerInfoOriginalSource$Companion.fromString(..), 1);
        return CustomerInfoFactory.buildCustomerInfo(..);
      L_75:
        return 0;
    }

    public final VirtualCurrencies getCachedVirtualCurrencies$purchases_defaultsRelease(String p0) {
        p0.getClass();
        DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(p0);
        preferences.getString(DeviceCache.virtualCurrenciesCacheKey$purchases_defaultsRelease(..), 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_6eb;
        VirtualCurrenciesFactory.INSTANCE.buildVirtualCurrencies(SharedPreferences.getString(..));
        return VirtualCurrenciesFactory.buildVirtualCurrencies(..);
      L_86:
        new DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3(LogIntent.WARNING, VirtualCurrenciesFactory.buildVirtualCurrencies(..));
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder(Function0.invoke(..));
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ERROR");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_2a0:
        new DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2(LogIntent.WARNING, StringBuilder.toString(..));
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder(new DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_4ca:
        new DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1(LogIntent.WARNING, StringBuilder.toString(..));
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_5b7:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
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
        if (if-gtz(Enum.compareTo(..))) goto L_6eb;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_6eb:
        return 0;
      L_6ed:
        throw StringBuilder.toString(..);
    }

    public JSONObject getJSONObjectOrNull$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.getString(p0, 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_12;
        new JSONObject(SharedPreferences.getString(..));
      L_12:
        return new JSONObject(..);
    }

    public final String getLegacyAppUserIDCacheKey$purchases_defaultsRelease() {
        legacyAppUserIDCacheKey$delegate.getValue();
        return y63.getValue(..);
    }

    public final String getLegacyCachedAppUserID$purchases_defaultsRelease() {
        DeviceCache.getLegacyAppUserIDCacheKey$purchases_defaultsRelease();
        preferences.getString(DeviceCache.getLegacyAppUserIDCacheKey$purchases_defaultsRelease(..), 0);
        return SharedPreferences.getString(..);
        throw SharedPreferences.getString(..);
    }

    public final String getLegacyTokensCacheKey$purchases_defaultsRelease() {
        legacyTokensCacheKey$delegate.getValue();
        return y63.getValue(..);
    }

    public final JSONObject getOfferingsResponseCache$purchases_defaultsRelease() {
        DeviceCache.getOfferingsResponseCacheKey();
        DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(DeviceCache.getOfferingsResponseCacheKey(..));
        return DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..);
        throw DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..);
    }

    public final Set getPreviouslySentHashedTokens$purchases_defaultsRelease() {
        DeviceCache.getTokenMap();
        DeviceCache.getTokenMap(..).keySet();
        new DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1(LogIntent.DEBUG, Map.keySet(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_106:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22f;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_22f:
        return Map.keySet(..);
      L_231:
        throw StringBuilder.toString(..);
    }

    public final ProductEntitlementMapping getProductEntitlementMapping$purchases_defaultsRelease() {
        DeviceCache.getProductEntitlementMappingCacheKey();
        preferences.getString(DeviceCache.getProductEntitlementMappingCacheKey(..), 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_48;
        new JSONObject(SharedPreferences.getString(..));
        ProductEntitlementMapping.Companion.fromJson$purchases_defaultsRelease(new JSONObject(..), 1);
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v0, 1);
        String.format("Error parsing cached product entitlement mapping: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), new JSONObject(..));
        preferences.edit();
        DeviceCache.getProductEntitlementMappingCacheKey();
        SharedPreferences.edit(..).remove(DeviceCache.getProductEntitlementMappingCacheKey(..));
        SharedPreferences$Editor.remove(..).apply();
      L_46:
        return ProductEntitlementMapping$Companion.fromJson$purchases_defaultsRelease(..);
      L_48:
        return ProductEntitlementMapping$Companion.fromJson$purchases_defaultsRelease(..);
      L_4a:
        throw SharedPreferences$Editor.remove(..);
    }

    public final List getPurchasesWithAutoRenewingChange$purchases_defaultsRelease(Map p0) {
        p0.getClass();
        DeviceCache.getTokenMap();
        new LinkedHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_15:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5d;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        DeviceCache.getTokenMap(..).get(Map$Entry.getKey(..));
        if (if-eqz(Map.get(..))) goto L_15;
        Map.get(..).isAutoRenewing();
        if (if-eqz(TokenCacheEntry.isAutoRenewing(..))) goto L_15;
        Map$Entry.getValue(..).isAutoRenewing();
        if (if-eqz(StoreTransaction.isAutoRenewing(..))) goto L_15;
        Map$Entry.getValue(..).isAutoRenewing();
        Map.get(..).isAutoRenewing();
        Intrinsics.c(StoreTransaction.isAutoRenewing(..), TokenCacheEntry.isAutoRenewing(..));
        if (if-nez(Intrinsics.c(..))) goto L_15;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_5d:
        new LinkedHashMap(..).values();
        CollectionsKt.n0(Map.values(..));
        return CollectionsKt.n0(..);
      L_69:
        throw CollectionsKt.n0(..);
    }

    public String getStorefront() {
        DeviceCache.getStorefrontCacheKey$purchases_defaultsRelease();
        preferences.getString(DeviceCache.getStorefrontCacheKey$purchases_defaultsRelease(..), 0);
        if (if-nez(SharedPreferences.getString(..))) goto L_3a;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), "Getting storefront from cache was null.");
      L_3a:
        return SharedPreferences.getString(..);
      L_3c:
        throw StringBuilder.toString(..);
    }

    public final String getStorefrontCacheKey$purchases_defaultsRelease() {
        storefrontCacheKey$delegate.getValue();
        return y63.getValue(..);
    }

    public final String getTokensCacheKey$purchases_defaultsRelease() {
        tokensCacheKey$delegate.getValue();
        return y63.getValue(..);
    }

    public final boolean isCustomerInfoCacheStale$purchases_defaultsRelease(String p0, boolean p1) {
        p0.getClass();
        DeviceCache.getCustomerInfoCachesLastUpdated(p0);
        DateExtensionsKt.isCacheStale$default(DeviceCache.getCustomerInfoCachesLastUpdated(..), p1, dateProvider, 0, 4, 0);
        return DateExtensionsKt.isCacheStale$default(..);
        throw DeviceCache.getCustomerInfoCachesLastUpdated(..);
    }

    public final boolean isProductEntitlementMappingCacheStale$purchases_defaultsRelease() {
        DeviceCache.getProductEntitlementMappingLastUpdated();
        DeviceCacheKt.access$getPRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD$p();
        DateExtensionsKt.isCacheStale-8Mi8wO0(DeviceCache.getProductEntitlementMappingLastUpdated(..), DeviceCacheKt.access$getPRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD$p(..), v2, dateProvider);
        return DateExtensionsKt.isCacheStale-8Mi8wO0(..);
        throw DateExtensionsKt.isCacheStale-8Mi8wO0(..);
    }

    public final boolean isVirtualCurrenciesCacheStale$purchases_defaultsRelease(String p0, boolean p1) {
        p0.getClass();
        DeviceCache.getVirtualCurrenciesCacheLastUpdated(p0);
        DateExtensionsKt.isCacheStale$default(DeviceCache.getVirtualCurrenciesCacheLastUpdated(..), p1, dateProvider, 0, 4, 0);
        return DateExtensionsKt.isCacheStale$default(..);
        throw DeviceCache.getVirtualCurrenciesCacheLastUpdated(..);
    }

    public final String newKey$purchases_defaultsRelease(String p0) {
        p0.getClass();
        new StringBuilder();
        DeviceCache.getApiKeyPrefix();
        new StringBuilder(..).append(DeviceCache.getApiKeyPrefix(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void putString$purchases_defaultsRelease(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        preferences.edit();
        SharedPreferences.edit(..).putString(p0, p1);
        SharedPreferences$Editor.apply();
        return;
    }

    public final void remove$purchases_defaultsRelease(String p0) {
        p0.getClass();
        preferences.edit();
        SharedPreferences.edit(..).remove(p0);
        SharedPreferences$Editor.remove(..).apply();
        return;
    }

    public final void saveAutoRenewingStatus$purchases_defaultsRelease(Map p0) {
        p0.getClass();
        DeviceCache.getTokenMap();
        c.r(DeviceCache.getTokenMap(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_15:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_58;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        c.r(..).get(Map$Entry.getKey(..));
        if (if-eqz(LinkedHashMap.get(..))) goto L_15;
        Map$Entry.getValue(..).isAutoRenewing();
        if (if-eqz(StoreTransaction.isAutoRenewing(..))) goto L_15;
        LinkedHashMap.get(..).isAutoRenewing();
        Map$Entry.getValue(..).isAutoRenewing();
        Intrinsics.c(TokenCacheEntry.isAutoRenewing(..), StoreTransaction.isAutoRenewing(..));
        if (if-nez(Intrinsics.c(..))) goto L_15;
        Map$Entry.getValue(..).isAutoRenewing();
        LinkedHashMap.get(..).copy(StoreTransaction.isAutoRenewing(..));
        c.r(..).put(Map$Entry.getKey(..), TokenCacheEntry.copy(..));
      L_58:
        if (if-eqz(1)) goto L_5d;
        DeviceCache.saveTokenMap(c.r(..));
      L_5d:
        return;
      L_5f:
        throw Set.iterator(..);
    }

    public final void setCustomerInfoCacheTimestamp$purchases_defaultsRelease(String p0, Date p1) {
        p0.getClass();
        p1.getClass();
        preferences.edit();
        DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(p0);
        p1.getTime();
        SharedPreferences.edit(..).putLong(DeviceCache.customerInfoLastUpdatedCacheKey$purchases_defaultsRelease(..), Date.getTime(..), v2);
        SharedPreferences$Editor.putLong(..).apply();
        return;
        throw SharedPreferences$Editor.putLong(..);
    }

    public final void setCustomerInfoCacheTimestampToNow$purchases_defaultsRelease(String p0) {
        p0.getClass();
        dateProvider.getNow();
        DeviceCache.setCustomerInfoCacheTimestamp$purchases_defaultsRelease(p0, DateProvider.getNow(..));
        return;
        throw p0;
    }

    public final void setProductEntitlementMappingCacheTimestampToNow$purchases_defaultsRelease() {
        dateProvider.getNow();
        DeviceCache.setProductEntitlementMappingCacheTimestamp(DateProvider.getNow(..));
        return;
        throw DateProvider.getNow(..);
    }

    public final void setStorefront$purchases_defaultsRelease(String p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_3d;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Arrays.copyOf(v3, 1);
        String.format("Setting storefront cache to %s", Arrays.copyOf(..));
        LogHandler.v(StringBuilder.toString(..), String.format(..));
      L_3d:
        preferences.edit();
        DeviceCache.getStorefrontCacheKey$purchases_defaultsRelease();
        SharedPreferences.edit(..).putString(DeviceCache.getStorefrontCacheKey$purchases_defaultsRelease(..), p0);
        SharedPreferences$Editor.apply();
        return;
      L_50:
        throw SharedPreferences$Editor.putString(..);
    }

    public final SharedPreferences$Editor startEditing$purchases_defaultsRelease() {
        preferences.edit();
        SharedPreferences.edit(..).getClass();
        return SharedPreferences.edit(..);
    }

    public final String virtualCurrenciesCacheKey$purchases_defaultsRelease(String p0) {
        p0.getClass();
        new StringBuilder();
        DeviceCache.getVirtualCurrenciesCacheBaseKey();
        new StringBuilder(..).append(DeviceCache.getVirtualCurrenciesCacheBaseKey(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final String virtualCurrenciesLastUpdatedCacheKey$purchases_defaultsRelease(String p0) {
        p0.getClass();
        new StringBuilder();
        DeviceCache.getVirtualCurrenciesLastUpdatedCacheBaseKey();
        new StringBuilder(..).append(DeviceCache.getVirtualCurrenciesLastUpdatedCacheBaseKey(..));
        new StringBuilder(..).append(46);
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCacheKt
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCacheKt {
    public static final int CUSTOMER_INFO_SCHEMA_VERSION = 3;
    private static final long PRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD = 0L;
    private static final String SHARED_PREFERENCES_PREFIX = "com.revenuecat.purchases.";
    private static final KSerializer tokenMapSerializer;

    static <clinit>() {
        dd0.k0(25, DurationUnit.A);
        PRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD = dd0.k0(..);
        np3.H0(yv5.a);
        TokenCacheEntry.Companion.serializer();
        np3.e(bw5.a, TokenCacheEntry$Companion.serializer(..));
        tokenMapSerializer = np3.e(..);
        return;
    }

    public static final long access$getPRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD$p() {
        return DeviceCacheKt.PRODUCT_ENTITLEMENT_MAPPING_CACHE_REFRESH_PERIOD;
    }

    public static final KSerializer access$getTokenMapSerializer$p() {
        return DeviceCacheKt.tokenMapSerializer;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.InMemoryCachedObject
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class InMemoryCachedObject {
    private Object cachedInstance;
    private final DateProvider dateProvider;
    private Date lastUpdatedAt;

    public InMemoryCachedObject() {
        new InMemoryCachedObject(0, 0, 3, 0);
        return;
    }

    public InMemoryCachedObject(Date p0, DateProvider p1) {
        p1.getClass();
        new Object();
        lastUpdatedAt = p0;
        dateProvider = p1;
        return;
    }

    public InMemoryCachedObject(Date p0, DateProvider p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        if (if-eqz(p2)) goto L_e;
        new DefaultDateProvider();
      L_e:
        new InMemoryCachedObject(0, new DefaultDateProvider(..));
        return;
    }

    public final void cacheInstance(Object p0) {
        cachedInstance = p0;
        dateProvider.getNow();
        lastUpdatedAt = DateProvider.getNow(..);
        return;
    }

    public final void clearCache() {
        InMemoryCachedObject.clearCacheTimestamp();
        cachedInstance = 0;
        return;
    }

    public final void clearCacheTimestamp() {
        lastUpdatedAt = 0;
        return;
    }

    public final Object getCachedInstance() {
        return cachedInstance;
    }

    public final Date getLastUpdatedAt$purchases_defaultsRelease() {
        return lastUpdatedAt;
    }

    public final void setCachedInstance(Object p0) {
        cachedInstance = p0;
        return;
    }

    public final void setLastUpdatedAt$purchases_defaultsRelease(Date p0) {
        lastUpdatedAt = p0;
        return;
    }

    public final void updateCacheTimestamp(Date p0) {
        p0.getClass();
        lastUpdatedAt = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.LocalTransactionMetadata
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class LocalTransactionMetadata {
    private static final KSerializer[] $childSerializers;
    public static final LocalTransactionMetadata$Companion Companion;
    private final PaywallPostReceiptData paywallPostReceiptData;
    private final PurchasesAreCompletedBy purchasesAreCompletedBy;
    private final ReceiptInfo receiptInfo;
    private final String token;
    private final WorkflowMetadata workflowMetadata;

    static <clinit>() {
        new LocalTransactionMetadata$Companion(0);
        Companion = new LocalTransactionMetadata$Companion(..);
        PurchasesAreCompletedBy.values();
        PurchasesAreCompletedBy.values(..).getClass();
        new wm1("com.revenuecat.purchases.PurchasesAreCompletedBy", PurchasesAreCompletedBy.values(..));
        $childSerializers = 5;
        return;
    }

    public LocalTransactionMetadata(int p0, String p1, ReceiptInfo p2, PaywallPostReceiptData p3, PurchasesAreCompletedBy p4, WorkflowMetadata p5, ih5 p6) {
        if (if-ne(11, p6)) goto L_23;
        new Object();
        token = p1;
        receiptInfo = p2;
        if (if-nez(p1)) goto L_15;
        paywallPostReceiptData = 0;
      L_15:
        paywallPostReceiptData = p3;
      L_17:
        purchasesAreCompletedBy = p4;
        if (if-nez(p0)) goto L_20;
        workflowMetadata = 0;
        return;
      L_20:
        workflowMetadata = p5;
        return;
      L_23:
        LocalTransactionMetadata$$serializer.getDescriptor();
        de4.H(p0, 11, LocalTransactionMetadata$$serializer.getDescriptor(..));
        throw 0;
    }

    public LocalTransactionMetadata(String p0, ReceiptInfo p1, PaywallPostReceiptData p2, PurchasesAreCompletedBy p3, WorkflowMetadata p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Object();
        token = p0;
        receiptInfo = p1;
        paywallPostReceiptData = p2;
        purchasesAreCompletedBy = p3;
        workflowMetadata = p4;
        return;
    }

    public LocalTransactionMetadata(String p0, ReceiptInfo p1, PaywallPostReceiptData p2, PurchasesAreCompletedBy p3, WorkflowMetadata p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        new LocalTransactionMetadata(p0, p1, 0, p3, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return LocalTransactionMetadata.$childSerializers;
    }

    public static LocalTransactionMetadata copy$default(LocalTransactionMetadata p0, String p1, ReceiptInfo p2, PaywallPostReceiptData p3, PurchasesAreCompletedBy p4, WorkflowMetadata p5, int p6, Object p7) {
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
        p0.copy(token, receiptInfo, paywallPostReceiptData, purchasesAreCompletedBy, workflowMetadata);
        return LocalTransactionMetadata.copy(..);
    }

    public static void getPaywallPostReceiptData$annotations() {
        return;
    }

    public static void getPurchasesAreCompletedBy$annotations() {
        return;
    }

    public static void getReceiptInfo$annotations() {
        return;
    }

    public static void getToken$annotations() {
        return;
    }

    public static void getWorkflowMetadata$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(LocalTransactionMetadata p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, token);
        p1.V(p2, 1, ReceiptInfo$$serializer.INSTANCE, receiptInfo);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_17;
      L_17:
        if (if-eqz(paywallPostReceiptData)) goto L_23;
      L_1b:
        p1.A(p2, 2, PaywallPostReceiptData$$serializer.INSTANCE, paywallPostReceiptData);
      L_23:
        p1.V(p2, 3, LocalTransactionMetadata.$childSerializers, purchasesAreCompletedBy);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_34;
      L_34:
        if (if-eqz(workflowMetadata)) goto L_40;
      L_38:
        p1.A(p2, 4, WorkflowMetadata$$serializer.INSTANCE, workflowMetadata);
      L_40:
        return;
    }

    public final String component1() {
        return token;
    }

    public final ReceiptInfo component2() {
        return receiptInfo;
    }

    public final PaywallPostReceiptData component3() {
        return paywallPostReceiptData;
    }

    public final PurchasesAreCompletedBy component4() {
        return purchasesAreCompletedBy;
    }

    public final WorkflowMetadata component5() {
        return workflowMetadata;
    }

    public final LocalTransactionMetadata copy(String p0, ReceiptInfo p1, PaywallPostReceiptData p2, PurchasesAreCompletedBy p3, WorkflowMetadata p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new LocalTransactionMetadata(p0, p1, p2, p3, p4);
        return new LocalTransactionMetadata(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(token, token);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(receiptInfo, receiptInfo);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(paywallPostReceiptData, paywallPostReceiptData);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(purchasesAreCompletedBy, purchasesAreCompletedBy)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(workflowMetadata, workflowMetadata);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final PaywallPostReceiptData getPaywallPostReceiptData() {
        return paywallPostReceiptData;
    }

    public final PurchasesAreCompletedBy getPurchasesAreCompletedBy() {
        return purchasesAreCompletedBy;
    }

    public final ReceiptInfo getReceiptInfo() {
        return receiptInfo;
    }

    public final String getToken() {
        return token;
    }

    public final WorkflowMetadata getWorkflowMetadata() {
        return workflowMetadata;
    }

    public int hashCode() {
        token.hashCode();
        receiptInfo.hashCode();
        if (if-nez(paywallPostReceiptData)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        purchasesAreCompletedBy.hashCode();
        if (if-nez(workflowMetadata)) goto L_2d;
      L_2d:
        workflowMetadata.hashCode();
      L_31:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("LocalTransactionMetadata(token=");
        new StringBuilder(..).append(token);
        new StringBuilder(..).append(", receiptInfo=");
        new StringBuilder(..).append(receiptInfo);
        new StringBuilder(..).append(", paywallPostReceiptData=");
        new StringBuilder(..).append(paywallPostReceiptData);
        new StringBuilder(..).append(", purchasesAreCompletedBy=");
        new StringBuilder(..).append(purchasesAreCompletedBy);
        new StringBuilder(..).append(", workflowMetadata=");
        new StringBuilder(..).append(workflowMetadata);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.LocalTransactionMetadataStore
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class LocalTransactionMetadataStore {
    private static final LocalTransactionMetadataStore$Companion Companion = null;
    public static final String KEY_PREFIX = "local_transaction_metadata_";
    private final String apiKey;
    private final xu2 json;
    private final SharedPreferences sharedPreferences;

    static <clinit>() {
        new LocalTransactionMetadataStore$Companion(0);
        Companion = new LocalTransactionMetadataStore$Companion(..);
        return;
    }

    public LocalTransactionMetadataStore(Context p0, String p1, SharedPreferences p2, xu2 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        apiKey = p1;
        sharedPreferences = p2;
        json = p3;
        return;
    }

    public LocalTransactionMetadataStore(Context p0, String p1, SharedPreferences p2, xu2 p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_a;
        LocalTransactionMetadataStore$Companion.initializeSharedPreferences(p0, p1);
      L_a:
        if (if-eqz(p4)) goto L_14;
        JsonTools.INSTANCE.getJson();
      L_14:
        new LocalTransactionMetadataStore(p0, p1, LocalTransactionMetadataStore$Companion.initializeSharedPreferences(..), JsonTools.getJson(..));
        return;
    }

    private final String getTokenHash(String p0) {
        UtilsKt.sha1(p0);
        return UtilsKt.sha1(..);
    }

    private final boolean hasCachedData(String p0) {
        new StringBuilder("local_transaction_metadata_");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        sharedPreferences.contains(StringBuilder.toString(..));
        return SharedPreferences.contains(..);
    }

    public final void cacheLocalTransactionMetadata(String p0, LocalTransactionMetadata p1) {
        p0.getClass();
        p1.getClass();
        LocalTransactionMetadataStore.getTokenHash(p0);
        LocalTransactionMetadataStore.hasCachedData(LocalTransactionMetadataStore.getTokenHash(..));
        if (if-eqz(LocalTransactionMetadataStore.hasCachedData(..))) goto L_54;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_52;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Purchase data already cached for token: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". Skipping cache.");
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), StringBuilder.toString(..));
      L_52:
        return;
      L_54:
        new StringBuilder(new StringBuilder(..));
        new StringBuilder(..).append(LocalTransactionMetadataStore.getTokenHash(..));
        new StringBuilder(..).toString();
        LocalTransactionMetadata.Companion.serializer();
        json.d(LocalTransactionMetadata$Companion.serializer(..), StringBuilder.toString(..));
        sharedPreferences.edit();
        SharedPreferences.edit(..).getClass();
        SharedPreferences.edit(..).putString(StringBuilder.toString(..), xu2.d(..));
        SharedPreferences.edit(..).apply();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_b1;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), "Local transaction metadata cache updated");
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to serialize local transaction metadata", StringBuilder.toString(..));
      L_b1:
        return;
      L_b3:
        throw StringBuilder.toString(..);
    }

    public final void clearLocalTransactionMetadata(Set p0) {
        p0.getClass();
        p0.isEmpty();
        if (if-eqz(Set.isEmpty(..))) goto L_c;
        return;
      L_c:
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Iterable.iterator(..).next();
        LocalTransactionMetadataStore.getTokenHash(Iterator.next(..));
        new ArrayList(..).add(LocalTransactionMetadataStore.getTokenHash(..));
      L_34:
        sharedPreferences.edit();
        SharedPreferences.edit(..).getClass();
        new ArrayList(..).iterator();
      L_42:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6d;
        Iterable.iterator(..).next();
        new StringBuilder();
        new StringBuilder(..).append("local_transaction_metadata_");
        new StringBuilder(..).append(Iterator.next(..));
        new StringBuilder(..).toString();
        sharedPreferences.contains(StringBuilder.toString(..));
        if (if-eqz(SharedPreferences.contains(..))) goto L_42;
        SharedPreferences.edit(..).remove(StringBuilder.toString(..));
      L_6d:
        SharedPreferences.edit(..).apply();
        if (if-lez(0)) goto L_b3;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_df;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder();
        new StringBuilder(..).append("Cleared local transaction metadata for ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(" token(s)");
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), StringBuilder.toString(..));
      L_b3:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_df;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), "No transaction metadata found to clear from local cache.");
      L_df:
        return;
      L_e1:
        throw StringBuilder.toString(..);
    }

    public final List getAllLocalTransactionMetadata() {
        sharedPreferences.getAll();
        SharedPreferences.getAll(..).keySet();
        new ArrayList();
        Map.keySet(..).iterator();
      L_15:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).getClass();
        d.t(Iterator.next(..), "local_transaction_metadata_", 0);
        if (if-eqz(d.t(..))) goto L_15;
        new ArrayList(..).add(Iterator.next(..));
      L_32:
        new ArrayList();
        new ArrayList(..).iterator();
      L_3b:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8c;
        ArrayList.iterator(..).next();
        sharedPreferences.getString(Iterator.next(..), 0);
        if (if-eqz(SharedPreferences.getString(..))) goto L_3b;
        LocalTransactionMetadata.Companion.serializer();
        json.b(SharedPreferences.getString(..), LocalTransactionMetadata$Companion.serializer(..));
        new ArrayList(..).add(xu2.b(..));
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to deserialize transaction metadata for key: ");
        new StringBuilder(..).append(Iterator.next(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), xu2.b(..));
        sharedPreferences.edit();
        SharedPreferences.edit(..).getClass();
        SharedPreferences.edit(..).remove(Iterator.next(..));
        SharedPreferences.edit(..).apply();
      L_8c:
        return new ArrayList(..);
    }

    public final LocalTransactionMetadata getLocalTransactionMetadata(String p0) {
        p0.getClass();
        LocalTransactionMetadataStore.getTokenHash(p0);
        db0.i("local_transaction_metadata_", LocalTransactionMetadataStore.getTokenHash(..));
        sharedPreferences.getString(db0.i(..), 0);
        if (if-nez(SharedPreferences.getString(..))) goto L_17;
        return 0;
      L_17:
        LocalTransactionMetadata.Companion.serializer();
        json.b(SharedPreferences.getString(..), LocalTransactionMetadata$Companion.serializer(..));
        return xu2.b(..);
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Failed to deserialize local transaction metadata. Clearing cache.", xu2.b(..));
        sharedPreferences.edit();
        SharedPreferences.edit(..).getClass();
        SharedPreferences.edit(..).remove(db0.i(..));
        SharedPreferences.edit(..).apply();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.TokenCacheEntry
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class TokenCacheEntry {
    public static final TokenCacheEntry$Companion Companion;
    private final Boolean isAutoRenewing;

    static <clinit>() {
        new TokenCacheEntry$Companion(0);
        Companion = new TokenCacheEntry$Companion(..);
        return;
    }

    public TokenCacheEntry() {
        new TokenCacheEntry(0, 1, 0);
        return;
    }

    public TokenCacheEntry(int p0, Boolean p1, ih5 p2) {
        new Object();
        if (if-nez(p0)) goto L_b;
        isAutoRenewing = 0;
        return;
      L_b:
        isAutoRenewing = p1;
        return;
    }

    public TokenCacheEntry(Boolean p0) {
        new Object();
        isAutoRenewing = p0;
        return;
    }

    public TokenCacheEntry(Boolean p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new TokenCacheEntry(0);
        return;
    }

    public static TokenCacheEntry copy$default(TokenCacheEntry p0, Boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(isAutoRenewing);
        return TokenCacheEntry.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(TokenCacheEntry p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(isAutoRenewing)) goto L_13;
      L_b:
        p1.A(p2, 0, z30.a, isAutoRenewing);
      L_13:
        return;
    }

    public final Boolean component1() {
        return isAutoRenewing;
    }

    public final TokenCacheEntry copy(Boolean p0) {
        new TokenCacheEntry(p0);
        return new TokenCacheEntry(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(isAutoRenewing, isAutoRenewing);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public int hashCode() {
        if (if-nez(isAutoRenewing)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return Object.hashCode(..);
    }

    public final Boolean isAutoRenewing() {
        return isAutoRenewing;
    }

    public String toString() {
        new StringBuilder("TokenCacheEntry(isAutoRenewing=");
        new StringBuilder(..).append(isAutoRenewing);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.WorkflowMetadata
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class WorkflowMetadata {
    public static final WorkflowMetadata$Companion Companion;
    private final String stepId;
    private final String workflowId;

    static <clinit>() {
        new WorkflowMetadata$Companion(0);
        Companion = new WorkflowMetadata$Companion(..);
        return;
    }

    public WorkflowMetadata(int p0, String p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        workflowId = p1;
        stepId = p2;
        return;
      L_d:
        WorkflowMetadata$$serializer.getDescriptor();
        de4.H(p0, 3, WorkflowMetadata$$serializer.getDescriptor(..));
        throw 0;
    }

    public WorkflowMetadata(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        workflowId = p0;
        stepId = p1;
        return;
    }

    public static WorkflowMetadata copy$default(WorkflowMetadata p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(workflowId, stepId);
        return WorkflowMetadata.copy(..);
    }

    public static void getStepId$annotations() {
        return;
    }

    public static void getWorkflowId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(WorkflowMetadata p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, workflowId);
        p1.U(p2, 1, stepId);
        return;
    }

    public final String component1() {
        return workflowId;
    }

    public final String component2() {
        return stepId;
    }

    public final WorkflowMetadata copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new WorkflowMetadata(p0, p1);
        return new WorkflowMetadata(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getStepId() {
        return stepId;
    }

    public final String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        workflowId.hashCode();
        stepId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WorkflowMetadata(workflowId=");
        new StringBuilder(..).append(workflowId);
        new StringBuilder(..).append(", stepId=");
        sx2.r(new StringBuilder(..), stepId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DateExtensionsKt$isCacheStale$1
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DateExtensionsKt$isCacheStale$1 extends FunctionReferenceImpl {
    public static final DateExtensionsKt$isCacheStale$1 INSTANCE;

    static <clinit>() {
        new DateExtensionsKt$isCacheStale$1();
        INSTANCE = new DateExtensionsKt$isCacheStale$1(..);
        return;
    }

    public DateExtensionsKt$isCacheStale$1() {
        new FunctionReferenceImpl(1, DateExtensionsKt.class, "cacheDuration", "cacheDuration(Z)J", 1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        DateExtensionsKt$isCacheStale$1.invoke-5sfh64U(Boolean.booleanValue(..));
        new Object();
        d = DateExtensionsKt$isCacheStale$1.invoke-5sfh64U(..);
        VarHandle.storeStoreFence();
        return new Object(..);
    }

    public final long invoke-5sfh64U(boolean p0) {
        DateExtensionsKt.cacheDuration(p0);
        return DateExtensionsKt.cacheDuration(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1 extends Lambda {
    final boolean $appInBackground$inlined;
    final LogIntent $intent;

    public DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1(LogIntent p0, boolean p1) {
        $intent = p0;
        $appInBackground$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1.invoke();
        return DateExtensionsKt$isCacheStale$lambda$1$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Boolean.valueOf($appInBackground$inlined);
        sx2.t(v8, 1, "Checking if cache is stale AppInBackground %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$Companion
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$Companion {
    private DeviceCache$Companion() {
        new Object();
        return;
    }

    public DeviceCache$Companion(DefaultConstructorMarker p0) {
        new DeviceCache$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$addSuccessfullyPostedToken$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$addSuccessfullyPostedToken$$inlined$log$1 extends Lambda {
    final String $hashedToken$inlined;
    final LogIntent $intent;
    final String $token$inlined;

    public DeviceCache$addSuccessfullyPostedToken$$inlined$log$1(LogIntent p0, String p1, String p2) {
        $intent = p0;
        $token$inlined = p1;
        $hashedToken$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$addSuccessfullyPostedToken$$inlined$log$1.invoke();
        return DeviceCache$addSuccessfullyPostedToken$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 2, "Saving token %s with hash %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$addSuccessfullyPostedToken$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$addSuccessfullyPostedToken$$inlined$log$2 extends Lambda {
    final Map $current$inlined;
    final LogIntent $intent;

    public DeviceCache$addSuccessfullyPostedToken$$inlined$log$2(LogIntent p0, Map p1) {
        $intent = p0;
        $current$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$addSuccessfullyPostedToken$$inlined$log$2.invoke();
        return DeviceCache$addSuccessfullyPostedToken$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $current$inlined.keySet();
        sx2.t(v8, 1, "Tokens in cache before saving %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$apiKeyPrefix$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$apiKeyPrefix$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$apiKeyPrefix$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$apiKeyPrefix$2.invoke();
        return DeviceCache$apiKeyPrefix$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder("com.revenuecat.purchases.");
        DeviceCache.access$getApiKey$p(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKey$p(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$appUserIDCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$appUserIDCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$appUserIDCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$appUserIDCacheKey$2.invoke();
        return DeviceCache$appUserIDCacheKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".new");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$cleanPreviouslySentTokens$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$cleanPreviouslySentTokens$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public DeviceCache$cleanPreviouslySentTokens$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$cleanPreviouslySentTokens$$inlined$log$1.invoke();
        return DeviceCache$cleanPreviouslySentTokens$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Cleaning previously sent tokens");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2.invoke();
        return DeviceCache$customerInfoCachesLastUpdatedCacheBaseKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".purchaserInfoLastUpdated");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1 extends Lambda {
    final JSONException $error$inlined;
    final LogIntent $intent;

    public DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1(LogIntent p0, JSONException p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1.invoke();
        return DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Couldn't decode cached VirtualCurrencies. Error: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2 extends Lambda {
    final SerializationException $error$inlined;
    final LogIntent $intent;

    public DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2(LogIntent p0, SerializationException p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2.invoke();
        return DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Couldn't decode cached VirtualCurrencies. Error: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3 extends Lambda {
    final IllegalArgumentException $error$inlined;
    final LogIntent $intent;

    public DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3(LogIntent p0, IllegalArgumentException p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3.invoke();
        return DeviceCache$getCachedVirtualCurrencies$lambda$11$$inlined$log$3.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Couldn't decode cached VirtualCurrencies. Error: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Set $it$inlined;

    public DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1(LogIntent p0, Set p1) {
        $intent = p0;
        $it$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1.invoke();
        return DeviceCache$getPreviouslySentHashedTokens$lambda$21$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Tokens already posted: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$legacyAppUserIDCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$legacyAppUserIDCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$legacyAppUserIDCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$legacyAppUserIDCacheKey$2.invoke();
        return DeviceCache$legacyAppUserIDCacheKey$2.invoke(..);
    }

    public final String invoke() {
        DeviceCache.access$getApiKeyPrefix(this$0);
        return DeviceCache.access$getApiKeyPrefix(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$legacyTokensCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$legacyTokensCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$legacyTokensCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$legacyTokensCacheKey$2.invoke();
        return DeviceCache$legacyTokensCacheKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".tokens");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$loadTokenMapFromPreferences$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$loadTokenMapFromPreferences$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Map $migrated$inlined;

    public DeviceCache$loadTokenMapFromPreferences$$inlined$log$1(LogIntent p0, Map p1) {
        $intent = p0;
        $migrated$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$loadTokenMapFromPreferences$$inlined$log$1.invoke();
        return DeviceCache$loadTokenMapFromPreferences$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $migrated$inlined.keySet();
        sx2.t(v8, 1, "Tokens already posted: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$offeringsResponseCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$offeringsResponseCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$offeringsResponseCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$offeringsResponseCacheKey$2.invoke();
        return DeviceCache$offeringsResponseCacheKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".offeringsResponse");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$productEntitlementMappingCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$productEntitlementMappingCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$productEntitlementMappingCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$productEntitlementMappingCacheKey$2.invoke();
        return DeviceCache$productEntitlementMappingCacheKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".productEntitlementMapping");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2.invoke();
        return DeviceCache$productEntitlementMappingLastUpdatedCacheKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".productEntitlementMappingLastUpdated");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$saveTokenMap$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class DeviceCache$saveTokenMap$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Map $tokenMap$inlined;

    public DeviceCache$saveTokenMap$$inlined$log$1(LogIntent p0, Map p1) {
        $intent = p0;
        $tokenMap$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$saveTokenMap$$inlined$log$1.invoke();
        return DeviceCache$saveTokenMap$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $tokenMap$inlined.keySet();
        sx2.t(v8, 1, "Saving tokens %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$storefrontCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$storefrontCacheKey$2 extends Lambda {
    public static final DeviceCache$storefrontCacheKey$2 INSTANCE;

    static <clinit>() {
        new DeviceCache$storefrontCacheKey$2();
        INSTANCE = new DeviceCache$storefrontCacheKey$2(..);
        return;
    }

    public DeviceCache$storefrontCacheKey$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$storefrontCacheKey$2.invoke();
        return DeviceCache$storefrontCacheKey$2.invoke(..);
    }

    public final String invoke() {
        return "storefrontCacheKey";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$tokensCacheKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$tokensCacheKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$tokensCacheKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$tokensCacheKey$2.invoke();
        return DeviceCache$tokensCacheKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".tokensV2");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$virtualCurrenciesCacheBaseKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$virtualCurrenciesCacheBaseKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$virtualCurrenciesCacheBaseKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$virtualCurrenciesCacheBaseKey$2.invoke();
        return DeviceCache$virtualCurrenciesCacheBaseKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".virtualCurrencies");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2
// ============================================================
package com.revenuecat.purchases.common.caching;

final class DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2 extends Lambda {
    final DeviceCache this$0;

    public DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2(DeviceCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2.invoke();
        return DeviceCache$virtualCurrenciesLastUpdatedCacheBaseKey$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        DeviceCache.access$getApiKeyPrefix(this$0);
        new StringBuilder(..).append(DeviceCache.access$getApiKeyPrefix(..));
        new StringBuilder(..).append(".virtualCurrenciesLastUpdated");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.LocalTransactionMetadata$$serializer
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class LocalTransactionMetadata$$serializer {
    public static final LocalTransactionMetadata$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new LocalTransactionMetadata$$serializer();
        INSTANCE = new LocalTransactionMetadata$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.caching.LocalTransactionMetadata", new LocalTransactionMetadata$$serializer(..), 5);
        PluginGeneratedSerialDescriptor.j("token", 0);
        PluginGeneratedSerialDescriptor.j("receipt_info", 0);
        PluginGeneratedSerialDescriptor.j("paywall_data", 1);
        PluginGeneratedSerialDescriptor.j("purchases_are_completed_by", 0);
        PluginGeneratedSerialDescriptor.j("workflow_metadata", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private LocalTransactionMetadata$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        LocalTransactionMetadata.access$get$childSerializers$cp();
        np3.H(PaywallPostReceiptData$$serializer.INSTANCE);
        np3.H(WorkflowMetadata$$serializer.INSTANCE);
        return 5;
    }

    public LocalTransactionMetadata deserialize(Decoder p0) {
        p0.getClass();
        LocalTransactionMetadata$$serializer.getDescriptor();
        p0.a(LocalTransactionMetadata$$serializer.getDescriptor(..));
        LocalTransactionMetadata.access$get$childSerializers$cp();
      L_19:
        if (if-eqz(1)) goto L_6e;
        Decoder.a(..).u(LocalTransactionMetadata$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_6c;
        if (if-eqz(kp0.u(..))) goto L_65;
        if (if-eq(kp0.u(..), 1)) goto L_59;
        if (if-eq(kp0.u(..), 2)) goto L_4d;
        if (if-eq(kp0.u(..), 3)) goto L_3f;
        if (if-ne(kp0.u(..), 4)) goto L_3b;
        Decoder.a(..).a0(LocalTransactionMetadata$$serializer.getDescriptor(..), 4, WorkflowMetadata$$serializer.INSTANCE, 0);
      L_3b:
        l61.f(kp0.a0(..));
        return 0;
      L_3f:
        Decoder.a(..).c0(LocalTransactionMetadata$$serializer.getDescriptor(..), 4, kp0.a0(..), 0);
      L_4d:
        Decoder.a(..).a0(LocalTransactionMetadata$$serializer.getDescriptor(..), 4, PaywallPostReceiptData$$serializer.INSTANCE, 0);
      L_59:
        Decoder.a(..).c0(LocalTransactionMetadata$$serializer.getDescriptor(..), 1, ReceiptInfo$$serializer.INSTANCE, 0);
      L_65:
        Decoder.a(..).r(LocalTransactionMetadata$$serializer.getDescriptor(..), 0);
      L_6c:
      L_6e:
        Decoder.a(..).b(LocalTransactionMetadata$$serializer.getDescriptor(..));
        new LocalTransactionMetadata(0, kp0.r(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), 0);
        return new LocalTransactionMetadata(..);
    }

    public Object deserialize(Decoder p0) {
        LocalTransactionMetadata$$serializer.deserialize(p0);
        return LocalTransactionMetadata$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return LocalTransactionMetadata$$serializer.descriptor;
    }

    public void serialize(Encoder p0, LocalTransactionMetadata p1) {
        p0.getClass();
        p1.getClass();
        LocalTransactionMetadata$$serializer.getDescriptor();
        p0.a(LocalTransactionMetadata$$serializer.getDescriptor(..));
        LocalTransactionMetadata.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), LocalTransactionMetadata$$serializer.getDescriptor(..));
        Encoder.a(..).b(LocalTransactionMetadata$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        LocalTransactionMetadata$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.LocalTransactionMetadata$Companion
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class LocalTransactionMetadata$Companion {
    private LocalTransactionMetadata$Companion() {
        new Object();
        return;
    }

    public LocalTransactionMetadata$Companion(DefaultConstructorMarker p0) {
        new LocalTransactionMetadata$Companion();
        return;
    }

    public final KSerializer serializer() {
        return LocalTransactionMetadata$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.LocalTransactionMetadataStore$Companion
// ============================================================
package com.revenuecat.purchases.common.caching;

final class LocalTransactionMetadataStore$Companion {
    private LocalTransactionMetadataStore$Companion() {
        new Object();
        return;
    }

    public LocalTransactionMetadataStore$Companion(DefaultConstructorMarker p0) {
        new LocalTransactionMetadataStore$Companion();
        return;
    }

    public final SharedPreferences initializeSharedPreferences(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        new StringBuilder("com.revenuecat.purchases.transaction_metadata.");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        p0.getSharedPreferences(StringBuilder.toString(..), 0);
        Context.getSharedPreferences(..).getClass();
        return Context.getSharedPreferences(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.TokenCacheEntry$$serializer
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class TokenCacheEntry$$serializer {
    public static final TokenCacheEntry$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new TokenCacheEntry$$serializer();
        INSTANCE = new TokenCacheEntry$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.caching.TokenCacheEntry", new TokenCacheEntry$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("isAutoRenewing", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private TokenCacheEntry$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(z30.a);
        return 1;
    }

    public TokenCacheEntry deserialize(Decoder p0) {
        p0.getClass();
        TokenCacheEntry$$serializer.getDescriptor();
        p0.a(TokenCacheEntry$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(TokenCacheEntry$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).a0(TokenCacheEntry$$serializer.getDescriptor(..), 0, z30.a, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(TokenCacheEntry$$serializer.getDescriptor(..));
        new TokenCacheEntry(1, kp0.a0(..), 0);
        return new TokenCacheEntry(..);
    }

    public Object deserialize(Decoder p0) {
        TokenCacheEntry$$serializer.deserialize(p0);
        return TokenCacheEntry$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return TokenCacheEntry$$serializer.descriptor;
    }

    public void serialize(Encoder p0, TokenCacheEntry p1) {
        p0.getClass();
        p1.getClass();
        TokenCacheEntry$$serializer.getDescriptor();
        p0.a(TokenCacheEntry$$serializer.getDescriptor(..));
        TokenCacheEntry.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), TokenCacheEntry$$serializer.getDescriptor(..));
        Encoder.a(..).b(TokenCacheEntry$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        TokenCacheEntry$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.TokenCacheEntry$Companion
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class TokenCacheEntry$Companion {
    private TokenCacheEntry$Companion() {
        new Object();
        return;
    }

    public TokenCacheEntry$Companion(DefaultConstructorMarker p0) {
        new TokenCacheEntry$Companion();
        return;
    }

    public final KSerializer serializer() {
        return TokenCacheEntry$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.WorkflowMetadata$$serializer
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class WorkflowMetadata$$serializer {
    public static final WorkflowMetadata$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WorkflowMetadata$$serializer();
        INSTANCE = new WorkflowMetadata$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.caching.WorkflowMetadata", new WorkflowMetadata$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("workflow_id", 0);
        PluginGeneratedSerialDescriptor.j("step_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WorkflowMetadata$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public WorkflowMetadata deserialize(Decoder p0) {
        p0.getClass();
        WorkflowMetadata$$serializer.getDescriptor();
        p0.a(WorkflowMetadata$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(WorkflowMetadata$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-eqz(kp0.u(..))) goto L_2a;
        if (if-ne(kp0.u(..), 1)) goto L_26;
        Decoder.a(..).r(WorkflowMetadata$$serializer.getDescriptor(..), 1);
      L_26:
        l61.f(kp0.u(..));
        return 0;
      L_2a:
        Decoder.a(..).r(WorkflowMetadata$$serializer.getDescriptor(..), 0);
      L_31:
      L_33:
        Decoder.a(..).b(WorkflowMetadata$$serializer.getDescriptor(..));
        new WorkflowMetadata(0, kp0.r(..), kp0.r(..), 0);
        return new WorkflowMetadata(..);
    }

    public Object deserialize(Decoder p0) {
        WorkflowMetadata$$serializer.deserialize(p0);
        return WorkflowMetadata$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WorkflowMetadata$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WorkflowMetadata p1) {
        p0.getClass();
        p1.getClass();
        WorkflowMetadata$$serializer.getDescriptor();
        p0.a(WorkflowMetadata$$serializer.getDescriptor(..));
        WorkflowMetadata.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), WorkflowMetadata$$serializer.getDescriptor(..));
        Encoder.a(..).b(WorkflowMetadata$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WorkflowMetadata$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.caching.WorkflowMetadata$Companion
// ============================================================
package com.revenuecat.purchases.common.caching;

public final class WorkflowMetadata$Companion {
    private WorkflowMetadata$Companion() {
        new Object();
        return;
    }

    public WorkflowMetadata$Companion(DefaultConstructorMarker p0) {
        new WorkflowMetadata$Companion();
        return;
    }

    public final WorkflowMetadata from(String p0, String p1) {
        if (if-eqz(p0)) goto L_a;
        if (if-eqz(p1)) goto L_a;
        new WorkflowMetadata(p0, p1);
        return new WorkflowMetadata(..);
      L_a:
        return 0;
    }

    public final KSerializer serializer() {
        return WorkflowMetadata$$serializer.INSTANCE;
    }

}

