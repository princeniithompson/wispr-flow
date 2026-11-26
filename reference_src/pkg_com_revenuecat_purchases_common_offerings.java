// Package bundle: com.revenuecat.purchases.common.offerings (37 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsCache
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsCache {
    private String cachedLanguageTags;
    private final DateProvider dateProvider;
    private final DeviceCache deviceCache;
    private final LocaleProvider localeProvider;
    private final InMemoryCachedObject offeringsCachedObject;

    public OfferingsCache(DeviceCache p0, DateProvider p1, InMemoryCachedObject p2, LocaleProvider p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        deviceCache = p0;
        dateProvider = p1;
        offeringsCachedObject = p2;
        localeProvider = p3;
        return;
    }

    public OfferingsCache(DeviceCache p0, DateProvider p1, InMemoryCachedObject p2, LocaleProvider p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_9;
        new DefaultDateProvider();
      L_9:
        if (if-eqz(p4)) goto L_14;
        new InMemoryCachedObject(0, new DefaultDateProvider(..), 1, 0);
      L_14:
        new OfferingsCache(p0, new DefaultDateProvider(..), new InMemoryCachedObject(..), p3);
        return;
    }

    public final void cacheOfferings(Offerings p0, String p1) {
        p0.getClass();
        offeringsCachedObject.cacheInstance(p0);
        if (if-eqz(p1)) goto L_13;
        deviceCache.cacheOfferingsResponse$purchases_defaultsRelease(p1);
      L_13:
        dateProvider.getNow();
        offeringsCachedObject.updateCacheTimestamp(DateProvider.getNow(..));
        localeProvider.getCurrentLocalesLanguageTags();
        String.toCharArray();
        String.toCharArray(..).getClass();
        new String(String.toCharArray(..));
        cachedLanguageTags = new String(..);
        return;
      L_34:
        throw new String(..);
    }

    public final void clearCache() {
        offeringsCachedObject.clearCache();
        deviceCache.clearOfferingsResponseCache$purchases_defaultsRelease();
        cachedLanguageTags = 0;
        return;
        throw 0;
    }

    public final void clearInMemoryOfferingsCache() {
        offeringsCachedObject.clearCache();
        cachedLanguageTags = 0;
        return;
        throw 0;
    }

    public final void forceCacheStale() {
        offeringsCachedObject.clearCacheTimestamp();
        cachedLanguageTags = 0;
        return;
        throw 0;
    }

    public final Offerings getCachedOfferings() {
        offeringsCachedObject.getCachedInstance();
        return InMemoryCachedObject.getCachedInstance(..);
        throw InMemoryCachedObject.getCachedInstance(..);
    }

    public final JSONObject getCachedOfferingsResponse() {
        deviceCache.getOfferingsResponseCache$purchases_defaultsRelease();
        return DeviceCache.getOfferingsResponseCache$purchases_defaultsRelease(..);
        throw DeviceCache.getOfferingsResponseCache$purchases_defaultsRelease(..);
    }

    public final boolean isOfferingsCacheStale(boolean p0) {
        offeringsCachedObject.getLastUpdatedAt$purchases_defaultsRelease();
        DateExtensionsKt.isCacheStale$default(InMemoryCachedObject.getLastUpdatedAt$purchases_defaultsRelease(..), p0, dateProvider, 0, 4, 0);
        if (if-nez(DateExtensionsKt.isCacheStale$default(..))) goto L_27;
        localeProvider.getCurrentLocalesLanguageTags();
        Intrinsics.c(cachedLanguageTags, LocaleProvider.getCurrentLocalesLanguageTags(..));
        if (if-nez(Intrinsics.c(..))) goto L_22;
      L_22:
      L_27:
      L_28:
        return 1;
      L_2a:
        throw 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsFactory {
    private final AppConfig appConfig;
    private final BillingAbstract billing;
    private final Dispatcher dispatcher;
    private final OfferingParser offeringParser;

    public OfferingsFactory(BillingAbstract p0, OfferingParser p1, Dispatcher p2, AppConfig p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        billing = p0;
        offeringParser = p1;
        dispatcher = p2;
        appConfig = p3;
        return;
    }

    public static final AppConfig access$getAppConfig$p(OfferingsFactory p0) {
        return appConfig;
    }

    public static final BillingAbstract access$getBilling$p(OfferingsFactory p0) {
        return billing;
    }

    public static final Dispatcher access$getDispatcher$p(OfferingsFactory p0) {
        return dispatcher;
    }

    public static final OfferingParser access$getOfferingParser$p(OfferingsFactory p0) {
        return offeringParser;
    }

    private final Set extractProductIdentifiers(JSONObject p0) {
        p0.getJSONArray("offerings");
        new LinkedHashSet();
        JSONObject.getJSONArray(..).length();
      L_11:
        if (if-ge(0, JSONArray.length(..))) goto L_44;
        JSONObject.getJSONArray(..).getJSONObject(0);
        JSONArray.getJSONObject(..).getJSONArray("packages");
        JSONObject.getJSONArray(..).length();
      L_22:
        if (if-ge(0, JSONArray.length(..))) goto L_41;
        JSONObject.getJSONArray(..).getJSONObject(0);
        JSONArray.getJSONObject(..).optString("platform_product_identifier");
        JSONObject.optString(..).getClass();
        StringsKt.N(JSONObject.optString(..));
        if (if-nez(StringsKt.N(..))) goto L_38;
      L_38:
      L_39:
        if (if-eqz(0)) goto L_3e;
        new LinkedHashSet(..).add(0);
      L_3e:
      L_41:
      L_44:
        return new LinkedHashSet(..);
    }

    private final void getStoreProductsById(Set p0, Function1 p1, Function1 p2) {
        new OfferingsFactory$getStoreProductsById$1(this, p0, p1, p2);
        new OfferingsFactory$getStoreProductsById$2(p2);
        billing.queryProductDetailsAsync(ProductType.SUBS, p0, new OfferingsFactory$getStoreProductsById$1(..), new OfferingsFactory$getStoreProductsById$2(..));
        return;
    }

    public final void createOfferings(JSONObject p0, HTTPResponseOriginalSource p1, boolean p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        OfferingsFactory.extractProductIdentifiers(p0);
        Set.isEmpty();
        if (if-eqz(Set.isEmpty(..))) goto L_34;
        appConfig.getApiKeyValidationResult();
        appConfig.getStore();
        OfferingStrings.INSTANCE.getConfigurationErrorNoProductsForOfferings(AppConfig.getApiKeyValidationResult(..), AppConfig.getStore(..));
        new PurchasesError(PurchasesErrorCode.ConfigurationError, OfferingStrings.getConfigurationErrorNoProductsForOfferings(..));
        p3.invoke(new PurchasesError(..));
        return;
      L_34:
        new OfferingsFactory$createOfferings$1(OfferingsFactory.extractProductIdentifiers(..), Set.isEmpty(..), new PurchasesError(..), PurchasesErrorCode.ConfigurationError, OfferingStrings.INSTANCE, p3, AppConfig.getApiKeyValidationResult(..));
        new OfferingsFactory$createOfferings$2(p3);
        Set.isEmpty(..).getStoreProductsById(OfferingsFactory.extractProductIdentifiers(..), new OfferingsFactory$createOfferings$1(..), new OfferingsFactory$createOfferings$2(..));
        return;
      L_49:
      L_4e:
        new OfferingsFactory$createOfferings$$inlined$log$1(LogIntent.RC_ERROR, new OfferingsFactory$createOfferings$1(..));
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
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
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_118:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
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
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_211;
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
        if (if-gtz(Enum.compareTo(..))) goto L_211;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_211:
        Throwable.getLocalizedMessage();
        new PurchasesError(PurchasesErrorCode.UnexpectedBackendResponseError, Throwable.getLocalizedMessage(..));
        p3.invoke(new PurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager {
    private final Backend backend;
    private final AtomicInteger cacheGeneration;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final Dispatcher dispatcher;
    private final Offerings emptyOfferings;
    private final Handler mainHandler;
    private final OfferingFontPreDownloader offeringFontPreDownloader;
    private final OfferingImagePreDownloader offeringImagePreDownloader;
    private final OfferingWebViewPrewarmer offeringWebViewPrewarmer;
    private final OfferingsCache offeringsCache;
    private final OfferingsFactory offeringsFactory;
    private final boolean uiPreviewMode;
    private final WorkflowManager workflowManager;

    public OfferingsManager(OfferingsCache p0, Backend p1, OfferingsFactory p2, OfferingImagePreDownloader p3, DiagnosticsTracker p4, OfferingFontPreDownloader p5, OfferingWebViewPrewarmer p6, Dispatcher p7, boolean p8, DateProvider p9, Handler p10, WorkflowManager p11) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        p9.getClass();
        new Object();
        offeringsCache = p0;
        backend = p1;
        offeringsFactory = p2;
        offeringImagePreDownloader = p3;
        diagnosticsTrackerIfEnabled = p4;
        offeringFontPreDownloader = p5;
        offeringWebViewPrewarmer = p6;
        dispatcher = p7;
        uiPreviewMode = p8;
        dateProvider = p9;
        mainHandler = p10;
        workflowManager = p11;
        c.c();
        new Offerings(0, c.c(..));
        emptyOfferings = new Offerings(..);
        new AtomicInteger(0);
        cacheGeneration = new AtomicInteger(..);
        return;
    }

    public OfferingsManager(OfferingsCache p0, Backend p1, OfferingsFactory p2, OfferingImagePreDownloader p3, DiagnosticsTracker p4, OfferingFontPreDownloader p5, OfferingWebViewPrewarmer p6, Dispatcher p7, boolean p8, DateProvider p9, Handler p10, WorkflowManager p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(0)) goto L_16;
        new DefaultDateProvider();
      L_16:
      L_18:
        if (if-eqz(new DefaultDateProvider(..))) goto L_27;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
      L_27:
      L_29:
        if (if-eqz(p12)) goto L_41;
      L_2f:
      L_41:
      L_44:
        new OfferingsManager(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static void a(Function0 p0) {
        OfferingsManager.dispatch$lambda$6(p0);
        return;
    }

    public static final void access$createAndCacheOfferings(OfferingsManager p0, JSONObject p1, HTTPResponseOriginalSource p2, String p3, int p4, Function1 p5, Function1 p6) {
        p0.createAndCacheOfferings(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final void access$dispatch(OfferingsManager p0, Function0 p1) {
        p0.dispatch(p1);
        return;
    }

    public static final AtomicInteger access$getCacheGeneration$p(OfferingsManager p0) {
        return cacheGeneration;
    }

    public static final Dispatcher access$getDispatcher$p(OfferingsManager p0) {
        return dispatcher;
    }

    public static final Offerings access$getEmptyOfferings$p(OfferingsManager p0) {
        return emptyOfferings;
    }

    public static final OfferingFontPreDownloader access$getOfferingFontPreDownloader$p(OfferingsManager p0) {
        return offeringFontPreDownloader;
    }

    public static final OfferingImagePreDownloader access$getOfferingImagePreDownloader$p(OfferingsManager p0) {
        return offeringImagePreDownloader;
    }

    public static final OfferingWebViewPrewarmer access$getOfferingWebViewPrewarmer$p(OfferingsManager p0) {
        return offeringWebViewPrewarmer;
    }

    public static final OfferingsCache access$getOfferingsCache$p(OfferingsManager p0) {
        return offeringsCache;
    }

    public static final WorkflowManager access$getWorkflowManager$p(OfferingsManager p0) {
        return workflowManager;
    }

    public static final void access$handleErrorFetchingOfferings(OfferingsManager p0, PurchasesError p1, Function1 p2) {
        p0.handleErrorFetchingOfferings(p1, p2);
        return;
    }

    public static final void access$trackGetOfferingsResultIfNeeded(OfferingsManager p0, Date p1, DiagnosticsTracker$CacheStatus p2, PurchasesError p3, Set p4, Set p5) {
        p0.trackGetOfferingsResultIfNeeded(p1, p2, p3, p4, p5);
        return;
    }

    public static void clearInMemoryOfferingsCache$default(OfferingsManager p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.clearInMemoryOfferingsCache(0);
        return;
    }

    private final void createAndCacheOfferings(JSONObject p0, HTTPResponseOriginalSource p1, String p2, int p3, Function1 p4, Function1 p5) {
        if (if-nez(p2)) goto L_5;
      L_3:
      L_5:
      L_7:
        new OfferingsManager$createAndCacheOfferings$1(this, p4);
        new OfferingsManager$createAndCacheOfferings$2(this, p3, p2, p0, p1, p4, p5);
        offeringsFactory.createOfferings(p0, p1, 0, new OfferingsManager$createAndCacheOfferings$1(..), new OfferingsManager$createAndCacheOfferings$2(..));
        return;
    }

    public static void createAndCacheOfferings$default(OfferingsManager p0, JSONObject p1, HTTPResponseOriginalSource p2, String p3, int p4, Function1 p5, Function1 p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        p0.createAndCacheOfferings(p1, p2, p3, p4, 0, 0);
        return;
    }

    private final Pair createTrackedOfferingsCallbacks(Date p0, Function1 p1, Function1 p2) {
        new OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1(this, p0, p1);
        new OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1(this, p0, p2);
        new Pair(new OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1(..), new OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1(..));
        return new Pair(..);
    }

    private final void dispatch(Function0 p0) {
        Thread.currentThread();
        Looper.getMainLooper();
        Looper.getMainLooper(..).getThread();
        Intrinsics.c(Thread.currentThread(..), Looper.getThread(..));
        if (if-nez(Intrinsics.c(..))) goto L_2f;
        if (if-nez(mainHandler)) goto L_1f;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
      L_1f:
        new c9(14);
        e = p0;
        VarHandle.storeStoreFence();
        new Handler(..).post(new c9(..));
        return;
      L_2f:
        p0.invoke();
        return;
    }

    private static final void dispatch$lambda$6(Function0 p0) {
        p0.invoke();
        return;
    }

    public static void fetchAndCacheOfferings$default(OfferingsManager p0, String p1, boolean p2, Function1 p3, Function1 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        p0.fetchAndCacheOfferings(p1, p2, 0, 0);
        return;
    }

    private final void fetchOfferingsFromNetwork(String p0, boolean p1, DiagnosticsTracker$CacheStatus p2, Function2 p3, Function2 p4) {
        new OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1(LogIntent.DEBUG, p2);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_ca:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c3:
        new OfferingsManager$fetchOfferingsFromNetwork$2(p3, p2);
        new OfferingsManager$fetchOfferingsFromNetwork$3(p4, p2);
        OfferingsManager.fetchAndCacheOfferings(p0, p1, new OfferingsManager$fetchOfferingsFromNetwork$2(..), new OfferingsManager$fetchOfferingsFromNetwork$3(..));
        return;
    }

    public static void getOfferings$default(OfferingsManager p0, String p1, boolean p2, Function1 p3, Function1 p4, boolean p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        p0.getOfferings(p1, p2, 0, 0, 0);
        return;
    }

    private final void handleErrorFetchingOfferings(PurchasesError p0, Function1 p1) {
        yp.P(v0);
        p0.getCode();
        yp.P(..).contains(PurchasesError.getCode(..));
        if (if-eqz(Set.contains(..))) goto L_19;
      L_19:
      L_1b:
        new OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1(LogIntent.GOOGLE_ERROR, p0);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_e3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1dc:
        offeringsCache.forceCacheStale();
        new OfferingsManager$handleErrorFetchingOfferings$2(p1, p0);
        OfferingsManager.dispatch(new OfferingsManager$handleErrorFetchingOfferings$2(..));
        return;
    }

    private final void trackGetOfferingsResultIfNeeded(Date p0, DiagnosticsTracker$CacheStatus p1, PurchasesError p2, Set p3, Set p4) {
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_5;
        return;
      L_5:
        dateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p0, DateProvider.getNow(..));
        if (if-eqz(p2)) goto L_1c;
        p2.getMessage();
      L_1c:
      L_1d:
        if (if-eqz(p2)) goto L_2d;
        p2.getCode();
        if (if-eqz(PurchasesError.getCode(..))) goto L_2d;
        PurchasesError.getCode(..).getCode();
        Integer.valueOf(PurchasesErrorCode.getCode(..));
      L_2d:
        diagnosticsTrackerIfEnabled.trackGetOfferingsResult-B8UsjHI(p3, p4, 0, Integer.valueOf(..), 0, p1, DurationExtensionsKt.between(..), v10);
        return;
    }

    private final void trackGetOfferingsStartedIfNeeded() {
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_7;
        diagnosticsTrackerIfEnabled.trackGetOfferingsStarted();
      L_7:
        return;
    }

    private final void vendCachedOfferingsAndMaybeRefresh(String p0, boolean p1, Offerings p2, Date p3, Function1 p4) {
        new OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_ca:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c3:
        offeringsCache.isOfferingsCacheStale(p1);
        if (if-eqz(OfferingsCache.isOfferingsCacheStale(..))) goto L_1cf;
      L_1cd:
      L_1cf:
      L_1d2:
        OfferingsManager.trackGetOfferingsResultIfNeeded(p3, DiagnosticsTracker$CacheStatus.STALE, 0, 0, 0);
        new OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1(this, p4, p2);
        if (if-eqz(workflowManager)) goto L_1ee;
        workflowManager.onPaywallConfigReady(new OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1(..));
      L_1ee:
      L_1ef:
        if (if-nez(0)) goto L_1f4;
        Function0.invoke();
      L_1f4:
        if (if-eqz(OfferingsCache.isOfferingsCacheStale(..))) goto L_3c4;
        new OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2(LogIntent.DEBUG, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3b9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_3b9:
        OfferingsManager.fetchAndCacheOfferings$default(this, p0, p1, 0, 0, 12, 0);
      L_3c4:
        return;
    }

    public final void clearInMemoryOfferingsCache(boolean p0) {
        if (if-eqz(p0)) goto L_7;
        cacheGeneration.incrementAndGet();
      L_7:
        offeringsCache.clearInMemoryOfferingsCache();
        return;
    }

    public final void fetchAndCacheOfferings(String p0, boolean p1, Function1 p2, Function1 p3) {
        p0.getClass();
        if (if-eqz(uiPreviewMode)) goto L_10;
        new OfferingsManager$fetchAndCacheOfferings$1(p3, this);
        OfferingsManager.dispatch(new OfferingsManager$fetchAndCacheOfferings$1(..));
        return;
      L_10:
        new OfferingsManager$fetchAndCacheOfferings$$inlined$log$1(LogIntent.RC_SUCCESS);
        LogIntent.RC_SUCCESS.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_da:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d3:
        cacheGeneration.get();
        new OfferingsManager$fetchAndCacheOfferings$3(this, AtomicInteger.get(..), p2, p3);
        new OfferingsManager$fetchAndCacheOfferings$4(this, p2, AtomicInteger.get(..), p3);
        backend.getOfferings(new OfferingsManager$fetchAndCacheOfferings$1(..), p1, new OfferingsManager$fetchAndCacheOfferings$3(..), new OfferingsManager$fetchAndCacheOfferings$4(..));
        return;
    }

    public final String getCachedCurrentOfferingIdentifier() {
        offeringsCache.getCachedOfferings();
        if (if-eqz(OfferingsCache.getCachedOfferings(..))) goto L_13;
        Offerings.getCurrent();
        if (if-eqz(Offerings.getCurrent(..))) goto L_13;
        Offerings.getCurrent(..).getIdentifier();
        return Offering.getIdentifier(..);
      L_13:
        return 0;
    }

    public final Offerings getCachedOfferings() {
        offeringsCache.getCachedOfferings();
        return OfferingsCache.getCachedOfferings(..);
    }

    public final void getOfferings(String p0, boolean p1, Function1 p2, Function1 p3, boolean p4) {
        p0.getClass();
        if (if-eqz(uiPreviewMode)) goto L_10;
        new OfferingsManager$getOfferings$1(p3, this);
        OfferingsManager.dispatch(new OfferingsManager$getOfferings$1(..));
        return;
      L_10:
        OfferingsManager.trackGetOfferingsStartedIfNeeded();
        dateProvider.getNow();
        OfferingsManager.createTrackedOfferingsCallbacks(DateProvider.getNow(..), p2, p3);
        offeringsCache.getCachedOfferings();
        if (if-eqz(p4)) goto L_38;
        OfferingsManager.fetchOfferingsFromNetwork(new OfferingsManager$getOfferings$1(..), p1, DiagnosticsTracker$CacheStatus.NOT_CHECKED, d, e);
        return;
      L_38:
        if (if-nez(OfferingsCache.getCachedOfferings(..))) goto L_43;
        OfferingsManager.fetchOfferingsFromNetwork(new OfferingsManager$getOfferings$1(..), p1, DiagnosticsTracker$CacheStatus.NOT_FOUND, d, e);
        return;
      L_43:
        OfferingsManager.vendCachedOfferingsAndMaybeRefresh(new OfferingsManager$getOfferings$1(..), p1, OfferingsCache.getCachedOfferings(..), DateProvider.getNow(..), p3);
        return;
    }

    public final void onAppForeground(String p0) {
        p0.getClass();
        if (if-eqz(uiPreviewMode)) goto L_9;
      L_9:
        offeringsCache.isOfferingsCacheStale(0);
        if (if-eqz(OfferingsCache.isOfferingsCacheStale(..))) goto L_1e0;
        new OfferingsManager$onAppForeground$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_dc:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d5:
        OfferingsManager.fetchAndCacheOfferings$default(this, p0, 0, 0, 0, 12, 0);
      L_1e0:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsResultData
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsResultData {
    private final Set notFoundProductIds;
    private final Offerings offerings;
    private final Set requestedProductIds;

    public OfferingsResultData(Offerings p0, Set p1, Set p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        offerings = p0;
        requestedProductIds = p1;
        notFoundProductIds = p2;
        return;
    }

    public static OfferingsResultData copy$default(OfferingsResultData p0, Offerings p1, Set p2, Set p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(offerings, requestedProductIds, notFoundProductIds);
        return OfferingsResultData.copy(..);
    }

    public final Offerings component1() {
        return offerings;
    }

    public final Set component2() {
        return requestedProductIds;
    }

    public final Set component3() {
        return notFoundProductIds;
    }

    public final OfferingsResultData copy(Offerings p0, Set p1, Set p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new OfferingsResultData(p0, p1, p2);
        return new OfferingsResultData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(offerings, offerings);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(requestedProductIds, requestedProductIds);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(notFoundProductIds, notFoundProductIds);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final Set getNotFoundProductIds() {
        return notFoundProductIds;
    }

    public final Offerings getOfferings() {
        return offerings;
    }

    public final Set getRequestedProductIds() {
        return requestedProductIds;
    }

    public int hashCode() {
        offerings.hashCode();
        requestedProductIds.hashCode();
        notFoundProductIds.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("OfferingsResultData(offerings=");
        new StringBuilder(..).append(offerings);
        new StringBuilder(..).append(", requestedProductIds=");
        new StringBuilder(..).append(requestedProductIds);
        new StringBuilder(..).append(", notFoundProductIds=");
        new StringBuilder(..).append(notFoundProductIds);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.AppClass_005 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.common.offerings.AppClass_005
package com.revenuecat.purchases.common.offerings;

public final class AppClass_005 /* orig: a */ {
    public List d;
    public Set e;
    public OfferingsFactory i;
    public Function1 v;
    public Function1 w;

    public final void run() {
        OfferingsFactory$getStoreProductsById$1.a(d, e, i, v, w);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.AppClass_006 (orig: b)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.common.offerings.AppClass_006
package com.revenuecat.purchases.common.offerings;

public final class AppClass_006 /* orig: b */ {
    public final int d;
    public Object e;
    public Object i;
    public Object v;

    public b(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        OfferingsManager$createAndCacheOfferings$2.a(e, i, v);
        return;
        OfferingsFactory$getStoreProductsById$1$1$1.a(e, i, v);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$createOfferings$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsFactory$createOfferings$$inlined$log$1 extends Lambda {
    final JSONException $error$inlined;
    final LogIntent $intent;

    public OfferingsFactory$createOfferings$$inlined$log$1(LogIntent p0, JSONException p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsFactory$createOfferings$$inlined$log$1.invoke();
        return OfferingsFactory$createOfferings$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $error$inlined.getLocalizedMessage();
        sx2.t(v8, 1, "JSONException when building Offerings object. Message: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$createOfferings$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsFactory$createOfferings$1 extends Lambda {
    final Set $allRequestedProductIdentifiers;
    final boolean $loadedFromDiskCache;
    final JSONObject $offeringsJSON;
    final Function1 $onError;
    final Function1 $onSuccess;
    final HTTPResponseOriginalSource $originalDataSource;
    final OfferingsFactory this$0;

    public OfferingsFactory$createOfferings$1(Set p0, OfferingsFactory p1, JSONObject p2, HTTPResponseOriginalSource p3, boolean p4, Function1 p5, Function1 p6) {
        $allRequestedProductIdentifiers = p0;
        this$0 = p1;
        $offeringsJSON = p2;
        $originalDataSource = p3;
        $loadedFromDiskCache = p4;
        $onError = p5;
        $onSuccess = p6;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsFactory$createOfferings$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        new ArrayList();
        $allRequestedProductIdentifiers.iterator();
      L_16:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Iterable.iterator(..).next();
        p0.containsKey(Iterator.next(..));
        if (if-nez(Map.containsKey(..))) goto L_16;
        new ArrayList(..).add(Iterator.next(..));
      L_31:
        CollectionsKt.q0(new ArrayList(..));
        CollectionsKt.q0(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_40;
      L_40:
      L_41:
        if (if-eqz(0)) goto L_277;
        OfferingsFactory.access$getAppConfig$p(this$0);
        AppConfig.getStore();
        if (if-ne(AppConfig.getStore(..), Store.TEST_STORE)) goto L_53;
      L_53:
      L_54:
        new OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1(LogIntent.GOOGLE_WARNING, 0, 0);
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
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
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_141:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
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
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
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
        if (if-gtz(Enum.compareTo(..))) goto L_277;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_277:
        OfferingsFactory.access$getOfferingParser$p(this$0);
        OfferingsFactory.access$getAppConfig$p(this$0);
        AppConfig.getStore();
        OfferingParser.createOfferings($offeringsJSON, Iterable.iterator(..), $originalDataSource, $loadedFromDiskCache, AppConfig.getStore(..));
        OfferingParser.createOfferings(..).getAll();
        Offerings.getAll(..).isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_2bc;
        OfferingsFactory.access$getAppConfig$p(this$0);
        AppConfig.getStore();
        if (if-ne(AppConfig.getStore(..), Store.TEST_STORE)) goto L_2b3;
      L_2b3:
      L_2b5:
        new PurchasesError(PurchasesErrorCode.ConfigurationError, "There's a problem with your configuration. None of the products registered in the RevenueCat dashboard could be fetched from the Play Store.\nMore information: https://rev.cat/why-are-offerings-empty");
        $onError.invoke(new PurchasesError(..));
        return;
      L_2bc:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_2fe;
        new StringBuilder();
        new StringBuilder(..).append("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        $onError.getAll();
        Offerings.getAll(..).size();
        Integer.valueOf(Map.size(..));
        Arrays.copyOf(v8, 1);
        String.format("Offerings object created with %d offerings", Arrays.copyOf(..));
        LogHandler.v(StringBuilder.toString(..), String.format(..));
      L_2fe:
        new OfferingsResultData($onError, $allRequestedProductIdentifiers, new PurchasesError(..));
        $onSuccess.invoke(new OfferingsResultData(..));
        return;
      L_30b:
        if (if-eqz(new PurchasesError(..))) goto L_310;
      L_310:
      L_312:
        if (if-eqz(1)) goto L_4ec;
        new OfferingsFactory$createOfferings$1$invoke$$inlined$log$1(LogIntent.RC_ERROR, $onError);
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4db;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_4db:
        $onError.getLocalizedMessage();
        new PurchasesError(PurchasesErrorCode.UnexpectedBackendResponseError, Throwable.getLocalizedMessage(..));
        $onError.invoke(new PurchasesError(..));
        return;
      L_4ec:
        throw Throwable.getLocalizedMessage(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$createOfferings$1$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsFactory$createOfferings$1$invoke$$inlined$log$1 extends Lambda {
    final Exception $error$inlined;
    final LogIntent $intent;

    public OfferingsFactory$createOfferings$1$invoke$$inlined$log$1(LogIntent p0, Exception p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsFactory$createOfferings$1$invoke$$inlined$log$1.invoke();
        return OfferingsFactory$createOfferings$1$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $error$inlined.getLocalizedMessage();
        sx2.t(v8, 1, "JSONException when building Offerings object. Message: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final boolean $isTestStore$inlined;
    final Set $missingProducts$inlined;

    public OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1(LogIntent p0, boolean p1, Set p2) {
        $intent = p0;
        $isTestStore$inlined = p1;
        $missingProducts$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1.invoke();
        return OfferingsFactory$createOfferings$1$invoke$lambda$3$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        if (if-eqz($isTestStore$inlined)) goto L_25;
      L_25:
      L_27:
        CollectionsKt.S($missingProducts$inlined, ", ", 0, 0, 0, 62);
        sx2.t(v8, 1, "Could not find ProductDetails for %s \nThere is a problem with your configuration in Play Store Developer Console. More info here: https://errors.rev.cat/configuring-products", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$createOfferings$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsFactory$createOfferings$2 extends Lambda {
    final Function1 $onError;

    public OfferingsFactory$createOfferings$2(Function1 p0) {
        $onError = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsFactory$createOfferings$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$getStoreProductsById$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsFactory$getStoreProductsById$1 extends Lambda {
    final Function1 $onCompleted;
    final Function1 $onError;
    final Set $productIds;
    final OfferingsFactory this$0;

    public OfferingsFactory$getStoreProductsById$1(OfferingsFactory p0, Set p1, Function1 p2, Function1 p3) {
        this$0 = p0;
        $productIds = p1;
        $onCompleted = p2;
        $onError = p3;
        new Lambda(1);
        return;
    }

    public static void a(List p0, Set p1, OfferingsFactory p2, Function1 p3, Function1 p4) {
        OfferingsFactory$getStoreProductsById$1.invoke$lambda$1(p0, p1, p2, p3, p4);
        return;
    }

    private static final void invoke$lambda$1(List p0, Set p1, OfferingsFactory p2, Function1 p3, Function1 p4) {
        new LinkedHashMap();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).getPurchasingData();
        StoreProduct.getPurchasingData(..).getProductId();
        new LinkedHashMap(..).get(PurchasingData.getProductId(..));
        if (if-nez(Map.get(..))) goto L_2c;
        new ArrayList();
        new LinkedHashMap(..).put(PurchasingData.getProductId(..), new ArrayList(..));
      L_2c:
        new ArrayList(..).add(Iterator.next(..));
      L_32:
        new LinkedHashMap(new LinkedHashMap(..));
        new LinkedHashMap(..).keySet();
        oj5.f(p1, LinkedHashMap.keySet(..));
        oj5.f(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_5e;
        OfferingsFactory.access$getBilling$p(p2);
        new OfferingsFactory$getStoreProductsById$1$1$1(p2, new LinkedHashMap(..), p3);
        new OfferingsFactory$getStoreProductsById$1$1$2(p4);
        BillingAbstract.queryProductDetailsAsync(ProductType.INAPP, oj5.f(..), new OfferingsFactory$getStoreProductsById$1$1$1(..), new OfferingsFactory$getStoreProductsById$1$1$2(..));
        return;
      L_5e:
        p3.invoke(new OfferingsFactory$getStoreProductsById$1$1$2(..));
        return;
    }

    public Object invoke(Object p0) {
        OfferingsFactory$getStoreProductsById$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        OfferingsFactory.access$getDispatcher$p(this$0);
        new Object();
        d = p0;
        e = $productIds;
        i = this$0;
        v = $onCompleted;
        w = $onError;
        VarHandle.storeStoreFence();
        Dispatcher.enqueue$default(OfferingsFactory.access$getDispatcher$p(..), new Object(..), 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$getStoreProductsById$1$1$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsFactory$getStoreProductsById$1$1$1 extends Lambda {
    final Function1 $onCompleted;
    final Map $productsById;
    final OfferingsFactory this$0;

    public OfferingsFactory$getStoreProductsById$1$1$1(OfferingsFactory p0, Map p1, Function1 p2) {
        this$0 = p0;
        $productsById = p1;
        $onCompleted = p2;
        new Lambda(1);
        return;
    }

    public static void a(Map p0, List p1, Function1 p2) {
        OfferingsFactory$getStoreProductsById$1$1$1.invoke$lambda$1(p0, p1, p2);
        return;
    }

    private static final void invoke$lambda$1(Map p0, List p1, Function1 p2) {
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        Iterable.iterator(..).next();
        Iterator.next(..).getPurchasingData();
        StoreProduct.getPurchasingData(..).getProductId();
        a.c(Iterator.next(..));
        new Pair(PurchasingData.getProductId(..), a.c(..));
        new ArrayList(..).add(new Pair(..));
      L_30:
        c.m(p0, new ArrayList(..));
        p2.invoke(p0);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsFactory$getStoreProductsById$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        OfferingsFactory.access$getDispatcher$p(this$0);
        new b(0);
        e = $productsById;
        i = p0;
        v = $onCompleted;
        VarHandle.storeStoreFence();
        Dispatcher.enqueue$default(OfferingsFactory.access$getDispatcher$p(..), new b(..), 0, 2, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$getStoreProductsById$1$1$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsFactory$getStoreProductsById$1$1$2 extends Lambda {
    final Function1 $onError;

    public OfferingsFactory$getStoreProductsById$1$1$2(Function1 p0) {
        $onError = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsFactory$getStoreProductsById$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsFactory$getStoreProductsById$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsFactory$getStoreProductsById$2 extends Lambda {
    final Function1 $onError;

    public OfferingsFactory$getStoreProductsById$2(Function1 p0) {
        $onError = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsFactory$getStoreProductsById$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createAndCacheOfferings$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$createAndCacheOfferings$1 extends Lambda {
    final Function1 $onError;
    final OfferingsManager this$0;

    public OfferingsManager$createAndCacheOfferings$1(OfferingsManager p0, Function1 p1) {
        this$0 = p0;
        $onError = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsManager$createAndCacheOfferings$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        OfferingsManager.access$handleErrorFetchingOfferings(this$0, p0, $onError);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createAndCacheOfferings$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$createAndCacheOfferings$2 extends Lambda {
    final int $fetchGeneration;
    final JSONObject $offeringsJSON;
    final Function1 $onError;
    final Function1 $onSuccess;
    final HTTPResponseOriginalSource $originalDataSource;
    final String $responsePayloadToCache;
    final OfferingsManager this$0;

    public OfferingsManager$createAndCacheOfferings$2(OfferingsManager p0, int p1, String p2, JSONObject p3, HTTPResponseOriginalSource p4, Function1 p5, Function1 p6) {
        this$0 = p0;
        $fetchGeneration = p1;
        $responsePayloadToCache = p2;
        $offeringsJSON = p3;
        $originalDataSource = p4;
        $onError = p5;
        $onSuccess = p6;
        new Lambda(1);
        return;
    }

    public static void a(OfferingsResultData p0, OfferingsManager p1, Offering p2) {
        OfferingsManager$createAndCacheOfferings$2.invoke$lambda$2(p0, p1, p2);
        return;
    }

    private static final void invoke$lambda$2(OfferingsResultData p0, OfferingsManager p1, Offering p2) {
        p0.getOfferings();
        PrewarmTargetOfferingsKt.prewarmTargetOfferings(OfferingsResultData.getOfferings(..));
        new ArrayList();
        Iterable.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Iterable.iterator(..).next();
        Iterator.next(..).getIdentifier();
        if (if-eqz(p2)) goto L_29;
        p2.getIdentifier();
      L_29:
      L_2a:
        Intrinsics.c(Offering.getIdentifier(..), 0);
        if (if-nez(Intrinsics.c(..))) goto L_11;
        new ArrayList(..).add(Iterator.next(..));
      L_34:
        OfferingsManager.access$getOfferingImagePreDownloader$p(p1);
        new ArrayList(..).iterator();
      L_3c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        Iterable.iterator(..).next();
        OfferingImagePreDownloader.preDownloadOfferingImages(Iterator.next(..));
      L_4c:
        OfferingsManager.access$getOfferingWebViewPrewarmer$p(p1);
        OfferingWebViewPrewarmer.prewarmWebViews(PrewarmTargetOfferingsKt.prewarmTargetOfferings(..));
        return;
    }

    public Object invoke(Object p0) {
        OfferingsManager$createAndCacheOfferings$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(OfferingsResultData p0) {
        p0.getClass();
        OfferingsManager.access$getCacheGeneration$p(this$0);
        AtomicInteger.get();
        if (if-ne(AtomicInteger.get(..), $fetchGeneration)) goto L_7a;
        p0.getOfferings();
        OfferingsResultData.getOfferings(..).getCurrent();
        if (if-eqz(Offerings.getCurrent(..))) goto L_25;
        OfferingsManager.access$getOfferingImagePreDownloader$p(this$0);
        OfferingImagePreDownloader.preDownloadOfferingImages(Offerings.getCurrent(..));
      L_25:
        OfferingsManager.access$getOfferingFontPreDownloader$p(this$0);
        p0.getOfferings();
        OfferingFontPreDownloader.preDownloadOfferingFontsIfNeeded(OfferingsResultData.getOfferings(..));
        OfferingsManager.access$getOfferingsCache$p(this$0);
        p0.getOfferings();
        OfferingsCache.cacheOfferings(OfferingsResultData.getOfferings(..), $responsePayloadToCache);
        new OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1(this$0, $onSuccess, p0);
        OfferingsManager.access$getWorkflowManager$p(this$0);
        if (if-eqz(OfferingsManager.access$getWorkflowManager$p(..))) goto L_58;
        WorkflowManager.onPaywallConfigReady(new OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1(..));
      L_58:
      L_59:
        if (if-nez(0)) goto L_5e;
        Function0.invoke();
      L_5e:
        OfferingsManager.access$getDispatcher$p(this$0);
        new b(1);
        e = p0;
        i = this$0;
        v = Offerings.getCurrent(..);
        VarHandle.storeStoreFence();
        Dispatcher.enqueue$default(OfferingsManager.access$getDispatcher$p(..), new b(..), 0, 2, 0);
        return;
      L_7a:
        new OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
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
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_143:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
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
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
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
        if (if-gtz(Enum.compareTo(..))) goto L_23c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_23c:
        OfferingsManager.access$getCacheGeneration$p(this$0);
        AtomicInteger.get();
        OfferingsManager.access$createAndCacheOfferings(this$0, $offeringsJSON, $originalDataSource, $responsePayloadToCache, AtomicInteger.get(..), $onError, $onSuccess);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1 extends Lambda {
    final OfferingsResultData $offeringsResultData;
    final Function1 $onSuccess;
    final OfferingsManager this$0;

    public OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1(OfferingsManager p0, Function1 p1, OfferingsResultData p2) {
        this$0 = p0;
        $onSuccess = p1;
        $offeringsResultData = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        new OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1($onSuccess, $offeringsResultData);
        OfferingsManager.access$dispatch(this$0, new OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1 extends Lambda {
    final OfferingsResultData $offeringsResultData;
    final Function1 $onSuccess;

    public OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1(Function1 p0, OfferingsResultData p1) {
        $onSuccess = p0;
        $offeringsResultData = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$createAndCacheOfferings$2$dispatchSuccess$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($onSuccess)) goto L_9;
        $onSuccess.invoke($offeringsResultData);
      L_9:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1.invoke();
        return OfferingsManager$createAndCacheOfferings$2$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Offerings cache was invalidated during fetch; skipping stale cache write.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1 extends Lambda {
    final Function1 $onError;
    final Date $startTime;
    final OfferingsManager this$0;

    public OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1(OfferingsManager p0, Date p1, Function1 p2) {
        this$0 = p0;
        $startTime = p1;
        $onError = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        OfferingsManager$createTrackedOfferingsCallbacks$onErrorWithTracking$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, DiagnosticsTracker$CacheStatus p1) {
        p0.getClass();
        p1.getClass();
        OfferingsManager.access$trackGetOfferingsResultIfNeeded(this$0, $startTime, p1, p0, 0, 0);
        if (if-eqz($onError)) goto L_18;
        $onError.invoke(p0);
      L_18:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1 extends Lambda {
    final Function1 $onSuccess;
    final Date $startTime;
    final OfferingsManager this$0;

    public OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1(OfferingsManager p0, Date p1, Function1 p2) {
        this$0 = p0;
        $startTime = p1;
        $onSuccess = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        OfferingsManager$createTrackedOfferingsCallbacks$onSuccessWithTracking$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(OfferingsResultData p0, DiagnosticsTracker$CacheStatus p1) {
        p0.getClass();
        p1.getClass();
        p0.getRequestedProductIds();
        p0.getNotFoundProductIds();
        OfferingsManager.access$trackGetOfferingsResultIfNeeded(this$0, $startTime, p1, 0, OfferingsResultData.getRequestedProductIds(..), OfferingsResultData.getNotFoundProductIds(..));
        if (if-eqz($onSuccess)) goto L_22;
        p0.getOfferings();
        $onSuccess.invoke(OfferingsResultData.getOfferings(..));
      L_22:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchAndCacheOfferings$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$fetchAndCacheOfferings$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public OfferingsManager$fetchAndCacheOfferings$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$fetchAndCacheOfferings$$inlined$log$1.invoke();
        return OfferingsManager$fetchAndCacheOfferings$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Start Offerings update from network.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchAndCacheOfferings$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$fetchAndCacheOfferings$1 extends Lambda {
    final Function1 $onSuccess;
    final OfferingsManager this$0;

    public OfferingsManager$fetchAndCacheOfferings$1(Function1 p0, OfferingsManager p1) {
        $onSuccess = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$fetchAndCacheOfferings$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($onSuccess)) goto L_14;
        OfferingsManager.access$getEmptyOfferings$p(this$0);
        new OfferingsResultData(OfferingsManager.access$getEmptyOfferings$p(..), EmptySet.d, EmptySet.d);
        $onSuccess.invoke(new OfferingsResultData(..));
      L_14:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchAndCacheOfferings$3
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$fetchAndCacheOfferings$3 extends Lambda {
    final int $fetchGeneration;
    final Function1 $onError;
    final Function1 $onSuccess;
    final OfferingsManager this$0;

    public OfferingsManager$fetchAndCacheOfferings$3(OfferingsManager p0, int p1, Function1 p2, Function1 p3) {
        this$0 = p0;
        $fetchGeneration = p1;
        $onError = p2;
        $onSuccess = p3;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        OfferingsManager$fetchAndCacheOfferings$3.invoke(p0, p1, p2);
        return Unit.a;
    }

    public final void invoke(JSONObject p0, HTTPResponseOriginalSource p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        OfferingsManager.access$createAndCacheOfferings(this$0, p0, p1, p2, $fetchGeneration, $onError, $onSuccess);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchAndCacheOfferings$4
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$fetchAndCacheOfferings$4 extends Lambda {
    final int $fetchGeneration;
    final Function1 $onError;
    final Function1 $onSuccess;
    final OfferingsManager this$0;

    public OfferingsManager$fetchAndCacheOfferings$4(OfferingsManager p0, Function1 p1, int p2, Function1 p3) {
        this$0 = p0;
        $onError = p1;
        $fetchGeneration = p2;
        $onSuccess = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        OfferingsManager$fetchAndCacheOfferings$4.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, GetOfferingsErrorHandlingBehavior p1) {
        p0.getClass();
        p1.getClass();
        p1.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1d;
        if (if-eq(Enum.ordinal(..), 2)) goto L_15;
        return;
      L_15:
        OfferingsManager.access$handleErrorFetchingOfferings(this$0, p0, $onError);
        return;
      L_1d:
        OfferingsManager.access$getOfferingsCache$p(this$0);
        OfferingsCache.getCachedOfferingsResponse();
        if (if-nez(OfferingsCache.getCachedOfferingsResponse(..))) goto L_31;
        OfferingsManager.access$handleErrorFetchingOfferings(this$0, p0, $onError);
        return;
      L_31:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_5a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Error fetching offerings. Using disk cache.");
      L_5a:
        OfferingsManager.access$createAndCacheOfferings(this$0, OfferingsCache.getCachedOfferingsResponse(..), 0, 0, $fetchGeneration, $onError, $onSuccess);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1 extends Lambda {
    final DiagnosticsTracker$CacheStatus $cacheStatus$inlined;
    final LogIntent $intent;

    public OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1(LogIntent p0, DiagnosticsTracker$CacheStatus p1) {
        $intent = p0;
        $cacheStatus$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1.invoke();
        return OfferingsManager$fetchOfferingsFromNetwork$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $cacheStatus$inlined.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_3a;
        if (if-ne(Enum.ordinal(..), 2)) goto L_31;
      L_31:
        l.i($cacheStatus$inlined, "Unexpected cache status for fetch: ");
        return 0;
      L_3a:
      L_3c:
        StringBuilder.append("Latest Offerings requested, fetching from network");
        StringBuilder.toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchOfferingsFromNetwork$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$fetchOfferingsFromNetwork$2 extends Lambda {
    final DiagnosticsTracker$CacheStatus $cacheStatus;
    final Function2 $onErrorTracked;

    public OfferingsManager$fetchOfferingsFromNetwork$2(Function2 p0, DiagnosticsTracker$CacheStatus p1) {
        $onErrorTracked = p0;
        $cacheStatus = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsManager$fetchOfferingsFromNetwork$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        $onErrorTracked.invoke(p0, $cacheStatus);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$fetchOfferingsFromNetwork$3
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$fetchOfferingsFromNetwork$3 extends Lambda {
    final DiagnosticsTracker$CacheStatus $cacheStatus;
    final Function2 $onSuccessTracked;

    public OfferingsManager$fetchOfferingsFromNetwork$3(Function2 p0, DiagnosticsTracker$CacheStatus p1) {
        $onSuccessTracked = p0;
        $cacheStatus = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfferingsManager$fetchOfferingsFromNetwork$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(OfferingsResultData p0) {
        p0.getClass();
        $onSuccessTracked.invoke(p0, $cacheStatus);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$getOfferings$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$getOfferings$1 extends Lambda {
    final Function1 $onSuccess;
    final OfferingsManager this$0;

    public OfferingsManager$getOfferings$1(Function1 p0, OfferingsManager p1) {
        $onSuccess = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$getOfferings$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($onSuccess)) goto L_d;
        OfferingsManager.access$getEmptyOfferings$p(this$0);
        $onSuccess.invoke(OfferingsManager.access$getEmptyOfferings$p(..));
      L_d:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;

    public OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1(LogIntent p0, PurchasesError p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1.invoke();
        return OfferingsManager$handleErrorFetchingOfferings$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Error fetching offerings - %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$handleErrorFetchingOfferings$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$handleErrorFetchingOfferings$2 extends Lambda {
    final PurchasesError $error;
    final Function1 $onError;

    public OfferingsManager$handleErrorFetchingOfferings$2(Function1 p0, PurchasesError p1) {
        $onError = p0;
        $error = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$handleErrorFetchingOfferings$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($onError)) goto L_9;
        $onError.invoke($error);
      L_9:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$onAppForeground$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$onAppForeground$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public OfferingsManager$onAppForeground$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$onAppForeground$$inlined$log$1.invoke();
        return OfferingsManager$onAppForeground$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Offerings cache is stale, updating from network in foreground");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1.invoke();
        return OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Vending Offerings from cache");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.common.offerings;

public final class OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2 extends Lambda {
    final boolean $appInBackground$inlined;
    final LogIntent $intent;

    public OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2(LogIntent p0, boolean p1) {
        $intent = p0;
        $appInBackground$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2.invoke();
        return OfferingsManager$vendCachedOfferingsAndMaybeRefresh$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        if (if-eqz($appInBackground$inlined)) goto L_25;
      L_25:
      L_27:
        new StringBuilder(..).append("Offerings cache is stale, updating from network in foreground");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1 extends Lambda {
    final Offerings $cachedOfferings;
    final Function1 $onSuccess;
    final OfferingsManager this$0;

    public OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1(OfferingsManager p0, Function1 p1, Offerings p2) {
        this$0 = p0;
        $onSuccess = p1;
        $cachedOfferings = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        new OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1($onSuccess, $cachedOfferings);
        OfferingsManager.access$dispatch(this$0, new OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offerings.OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1
// ============================================================
package com.revenuecat.purchases.common.offerings;

final class OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1 extends Lambda {
    final Offerings $cachedOfferings;
    final Function1 $onSuccess;

    public OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1(Function1 p0, Offerings p1) {
        $onSuccess = p0;
        $cachedOfferings = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingsManager$vendCachedOfferingsAndMaybeRefresh$dispatchSuccess$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($onSuccess)) goto L_9;
        $onSuccess.invoke($cachedOfferings);
      L_9:
        return;
    }

}

