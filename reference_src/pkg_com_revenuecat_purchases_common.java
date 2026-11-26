// Package bundle: com.revenuecat.purchases.common (109 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.AppConfig
// ============================================================
package com.revenuecat.purchases.common;

public final class AppConfig {
    public static final AppConfig$Companion Companion = null;
    private static final URL adEventsURL = null;
    public static final String baseUrlString = "https://api.revenuecat.com/";
    private static final URL diagnosticsURL;
    private static final URL fallbackURL;
    private static final URL paywallEventsURL;
    private final AtomicBoolean _isAppBackgrounded;
    private final APIKeyValidator$ValidationResult apiKeyValidationResult;
    private final URL baseURL;
    private final DangerousSettings dangerousSettings;
    private final boolean enableOfflineEntitlements;
    private final List fallbackBaseURLs;
    private boolean finishTransactions;
    private boolean forceSigningErrors;
    private final boolean hasProxyURL;
    private final boolean isDebugBuild;
    private final String languageTag;
    private final String packageName;
    private final PlatformInfo platformInfo;
    private final String playServicesVersionName;
    private final String playStoreVersionName;
    private final PurchasesAreCompletedBy purchasesAreCompletedBy;
    private final boolean runningTests;
    private final boolean showInAppMessagesAutomatically;
    private final Store store;
    private final String versionName;

    static <clinit>() {
        new AppConfig$Companion(0);
        Companion = new AppConfig$Companion(..);
        new URL("https://api-diagnostics.revenuecat.com/");
        diagnosticsURL = new URL(..);
        new URL("https://api-paywalls.revenuecat.com/");
        paywallEventsURL = new URL(..);
        new URL("https://a.revenue.cat/");
        adEventsURL = new URL(..);
        new URL("https://api-production.8-lives-cat.io/");
        fallbackURL = new URL(..);
        return;
    }

    public AppConfig(Context p0, PurchasesAreCompletedBy p1, boolean p2, PlatformInfo p3, URL p4, Store p5, boolean p6, APIKeyValidator$ValidationResult p7, DangerousSettings p8, boolean p9, boolean p10, String p11) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p5.getClass();
        p7.getClass();
        p8.getClass();
        p11.getClass();
        new Object();
        purchasesAreCompletedBy = p1;
        showInAppMessagesAutomatically = p2;
        platformInfo = p3;
        store = p5;
        isDebugBuild = p6;
        apiKeyValidationResult = p7;
        dangerousSettings = p8;
        runningTests = p9;
        forceSigningErrors = p10;
        new AtomicBoolean(1);
        _isAppBackgrounded = new AtomicBoolean(..);
        enableOfflineEntitlements = 1;
        UtilsKt.getLocale(p0);
        if (if-eqz(UtilsKt.getLocale(..))) goto L_40;
        UtilsKt.getLocale(..).toLanguageTag();
      L_40:
      L_41:
        if (if-nez(0)) goto L_46;
      L_46:
        languageTag = "";
        UtilsKt.getVersionName(p0);
        if (if-nez(UtilsKt.getVersionName(..))) goto L_4f;
      L_4f:
      L_50:
        versionName = UtilsKt.getVersionName(..);
        p0.getPackageName();
        Context.getPackageName(..).getClass();
        packageName = Context.getPackageName(..);
        PurchasesAreCompletedByKt.getFinishTransactions(p1);
        finishTransactions = PurchasesAreCompletedByKt.getFinishTransactions(..);
        if (if-eqz(p4)) goto L_64;
      L_64:
      L_65:
        hasProxyURL = 0;
        if (if-eqz(p4)) goto L_22d;
        new AppConfig$baseURL$lambda$1$$inlined$log$1(LogIntent.INFO);
        LogIntent.INFO.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_132:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_22b:
      L_22d:
        new URL(p11);
      L_232:
        baseURL = new URL(..);
        if (if-eqz(p4)) goto L_239;
      L_239:
        a.c(AppConfig.fallbackURL);
      L_23f:
        fallbackBaseURLs = a.c(..);
        UtilsKt.getPlayStoreVersionName(p0);
        playStoreVersionName = UtilsKt.getPlayStoreVersionName(..);
        UtilsKt.getPlayServicesVersionName(p0);
        playServicesVersionName = UtilsKt.getPlayServicesVersionName(..);
        return;
    }

    public AppConfig(Context p0, PurchasesAreCompletedBy p1, boolean p2, PlatformInfo p3, URL p4, Store p5, boolean p6, APIKeyValidator$ValidationResult p7, DangerousSettings p8, boolean p9, boolean p10, String p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_e;
        new DangerousSettings(1);
      L_e:
      L_10:
        if (if-eqz(new DangerousSettings(..))) goto L_17;
      L_17:
      L_19:
        if (if-eqz(new DangerousSettings(..))) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(p12)) goto L_3b;
      L_28:
      L_3b:
      L_3e:
        new AppConfig(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static final URL access$getAdEventsURL$cp() {
        return AppConfig.adEventsURL;
    }

    public static final URL access$getDiagnosticsURL$cp() {
        return AppConfig.diagnosticsURL;
    }

    public static final URL access$getFallbackURL$cp() {
        return AppConfig.fallbackURL;
    }

    public static final URL access$getPaywallEventsURL$cp() {
        return AppConfig.paywallEventsURL;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_b;
        p0.getClass();
      L_b:
      L_c:
        AppConfig.class.equals(0);
        if (if-nez(Object.equals(..))) goto L_16;
        return 0;
      L_16:
        p0.getClass();
        Intrinsics.c(platformInfo, platformInfo);
        if (if-nez(Intrinsics.c(..))) goto L_26;
        return 0;
      L_26:
        if (if-eq(store, store)) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(isDebugBuild, isDebugBuild)) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(dangerousSettings, dangerousSettings);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(languageTag, languageTag);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(versionName, versionName);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(packageName, packageName);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        if (if-eq(finishTransactions, finishTransactions)) goto L_67;
        return 0;
      L_67:
        AppConfig.getForceSigningErrors();
        p0.getForceSigningErrors();
        if (if-eq(AppConfig.getForceSigningErrors(..), AppConfig.getForceSigningErrors(..))) goto L_72;
        return 0;
      L_72:
        Intrinsics.c(baseURL, baseURL);
        if (if-nez(Intrinsics.c(..))) goto L_7d;
        return 0;
      L_7d:
        if (if-eq(showInAppMessagesAutomatically, showInAppMessagesAutomatically)) goto L_84;
        return 0;
      L_84:
        AppConfig.isAppBackgrounded();
        p0.isAppBackgrounded();
        if (if-eq(AppConfig.isAppBackgrounded(..), AppConfig.isAppBackgrounded(..))) goto L_8f;
        return 0;
      L_8f:
        if (if-eq(apiKeyValidationResult, apiKeyValidationResult)) goto L_96;
        return 0;
      L_96:
        return 1;
    }

    public final APIKeyValidator$ValidationResult getApiKeyValidationResult() {
        return apiKeyValidationResult;
    }

    public final boolean getApplyObfuscatedAccountIdToSubscriptionChanges() {
        dangerousSettings.getApplyObfuscatedAccountIdToSubscriptionChanges$purchases_defaultsRelease();
        return DangerousSettings.getApplyObfuscatedAccountIdToSubscriptionChanges$purchases_defaultsRelease(..);
    }

    public final URL getBaseURL() {
        return baseURL;
    }

    public final boolean getCustomEntitlementComputation() {
        dangerousSettings.getCustomEntitlementComputation$purchases_defaultsRelease();
        return DangerousSettings.getCustomEntitlementComputation$purchases_defaultsRelease(..);
    }

    public final DangerousSettings getDangerousSettings() {
        return dangerousSettings;
    }

    public final boolean getEnableOfflineEntitlements() {
        return enableOfflineEntitlements;
    }

    public final List getFallbackBaseURLs() {
        return fallbackBaseURLs;
    }

    public final boolean getFinishTransactions() {
        return finishTransactions;
    }

    public final boolean getForceSigningErrors() {
        if (if-eqz(runningTests)) goto L_a;
        if (if-eqz(forceSigningErrors)) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public final boolean getHasProxyURL() {
        return hasProxyURL;
    }

    public final String getLanguageTag() {
        return languageTag;
    }

    public final String getPackageName() {
        return packageName;
    }

    public final PlatformInfo getPlatformInfo() {
        return platformInfo;
    }

    public final String getPlayServicesVersionName() {
        return playServicesVersionName;
    }

    public final String getPlayStoreVersionName() {
        return playStoreVersionName;
    }

    public final PurchasesAreCompletedBy getPurchasesAreCompletedBy() {
        return purchasesAreCompletedBy;
    }

    public final boolean getRunningTests() {
        return runningTests;
    }

    public final boolean getShowInAppMessagesAutomatically() {
        return showInAppMessagesAutomatically;
    }

    public final Store getStore() {
        return store;
    }

    public final boolean getUiPreviewMode() {
        dangerousSettings.getUiPreviewMode$purchases_defaultsRelease();
        return DangerousSettings.getUiPreviewMode$purchases_defaultsRelease(..);
    }

    public final boolean getUsesRemoteConfigAPISources() {
        dangerousSettings.getUsesRemoteConfigAPISources$purchases_defaultsRelease();
        return DangerousSettings.getUsesRemoteConfigAPISources$purchases_defaultsRelease(..);
    }

    public final String getVersionName() {
        return versionName;
    }

    public int hashCode() {
        platformInfo.hashCode();
        store.hashCode();
        xp5.e(Object.hashCode(..), 31, isDebugBuild);
        dangerousSettings.hashCode();
        xp5.f(DangerousSettings.hashCode(..), languageTag, 31);
        xp5.f(xp5.f(..), versionName, 31);
        xp5.f(xp5.f(..), packageName, 31);
        xp5.e(xp5.f(..), 31, finishTransactions);
        AppConfig.getForceSigningErrors();
        Boolean.hashCode(AppConfig.getForceSigningErrors(..));
        baseURL.hashCode();
        xp5.e(URL.hashCode(..), 31, showInAppMessagesAutomatically);
        AppConfig.isAppBackgrounded();
        Boolean.hashCode(AppConfig.isAppBackgrounded(..));
        apiKeyValidationResult.hashCode();
        return Object.hashCode(..);
    }

    public final boolean isAppBackgrounded() {
        _isAppBackgrounded.get();
        return AtomicBoolean.get(..);
    }

    public final boolean isDebugBuild() {
        return isDebugBuild;
    }

    public final void setAppBackgrounded(boolean p0) {
        _isAppBackgrounded.set(p0);
        return;
    }

    public final void setFinishTransactions(boolean p0) {
        finishTransactions = p0;
        return;
    }

    public final void setForceSigningErrors(boolean p0) {
        forceSigningErrors = p0;
        return;
    }

    public String toString() {
        new StringBuilder("AppConfig(platformInfo=");
        new StringBuilder(..).append(platformInfo);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", isDebugBuild=");
        new StringBuilder(..).append(isDebugBuild);
        new StringBuilder(..).append(", dangerousSettings=");
        new StringBuilder(..).append(dangerousSettings);
        new StringBuilder(..).append(", languageTag='");
        new StringBuilder(..).append(languageTag);
        new StringBuilder(..).append("', versionName='");
        new StringBuilder(..).append(versionName);
        new StringBuilder(..).append("', packageName='");
        new StringBuilder(..).append(packageName);
        new StringBuilder(..).append("', finishTransactions=");
        new StringBuilder(..).append(finishTransactions);
        new StringBuilder(..).append(", showInAppMessagesAutomatically=");
        new StringBuilder(..).append(showInAppMessagesAutomatically);
        new StringBuilder(..).append(", apiKeyValidationResult=");
        new StringBuilder(..).append(apiKeyValidationResult);
        new StringBuilder(..).append(", baseURL=");
        new StringBuilder(..).append(baseURL);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend {
    private static final String APP_USER_ID = "app_user_id";
    public static final Backend$Companion Companion = null;
    private static final String FETCH_TOKEN = "fetch_token";
    private static final String NEW_APP_USER_ID = "new_app_user_id";
    private static final int POST_RECEIPT_PAYLOAD_VERSION = 1;
    private static final xu2 json;
    private Map aliasCallbacks;
    private final AppConfig appConfig;
    private final BackendHelper backendHelper;
    private Map callbacks;
    private Map createSupportTicketCallbacks;
    private Map customerCenterCallbacks;
    private Map diagnosticsCallbacks;
    private final Dispatcher dispatcher;
    private final Dispatcher eventsDispatcher;
    private final HTTPClient httpClient;
    private Map identifyCallbacks;
    private Map offeringsCallbacks;
    private Map paywallEventsCallbacks;
    private Map postReceiptCallbacks;
    private Map productEntitlementCallbacks;
    private Map redeemWebPurchaseCallbacks;
    private Map remoteConfigCallbacks;
    private final Dispatcher remoteConfigDispatcher;
    private Map remoteConfigFallbackCallbacks;
    private Map rewardVerificationResultCallbacks;
    private Map virtualCurrenciesCallbacks;
    private Map webBillingProductsCallbacks;

    static <clinit>() {
        new Backend$Companion(0);
        Companion = new Backend$Companion(..);
        db7.a(Backend$Companion$json$1.INSTANCE);
        json = db7.a(..);
        return;
    }

    public Backend(AppConfig p0, Dispatcher p1, Dispatcher p2, HTTPClient p3, BackendHelper p4, Dispatcher p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        appConfig = p0;
        dispatcher = p1;
        eventsDispatcher = p2;
        httpClient = p3;
        backendHelper = p4;
        remoteConfigDispatcher = p5;
        new LinkedHashMap();
        callbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        postReceiptCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        offeringsCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        identifyCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        aliasCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        diagnosticsCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        paywallEventsCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        productEntitlementCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        customerCenterCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        createSupportTicketCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        redeemWebPurchaseCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        virtualCurrenciesCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        webBillingProductsCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        rewardVerificationResultCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        remoteConfigCallbacks = new LinkedHashMap(..);
        new LinkedHashMap();
        remoteConfigFallbackCallbacks = new LinkedHashMap(..);
        return;
    }

    public Backend(AppConfig p0, Dispatcher p1, Dispatcher p2, HTTPClient p3, BackendHelper p4, Dispatcher p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        new Backend(p0, p1, p2, p3, p4, p1);
        return;
    }

    public static final PostReceiptErrorHandlingBehavior access$determinePostReceiptErrorHandlingBehavior(Backend p0, int p1, PurchasesError p2) {
        p0.determinePostReceiptErrorHandlingBehavior(p1, p2);
        return Backend.determinePostReceiptErrorHandlingBehavior(..);
    }

    public static final AppConfig access$getAppConfig$p(Backend p0) {
        return appConfig;
    }

    public static final BackendHelper access$getBackendHelper$p(Backend p0) {
        return backendHelper;
    }

    public static final HTTPClient access$getHttpClient$p(Backend p0) {
        return httpClient;
    }

    public static final xu2 access$getJson$cp() {
        return Backend.json;
    }

    private final void addBackgroundAwareCallback(Map p0, Dispatcher$AsyncCall p1, Dispatcher p2, BackgroundAwareCallbackCacheKey p3, Pair p4, Delay p5) {
        BackgroundAwareCallbackCacheKey.copy$default(p3, 0, 0, 1, 0);
        p0.containsKey(BackgroundAwareCallbackCacheKey.copy$default(..));
        p3.getAppInBackground();
        if (if-eqz(BackgroundAwareCallbackCacheKey.getAppInBackground(..))) goto L_5b;
        if (if-eqz(Map.containsKey(..))) goto L_5b;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_51;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Arrays.copyOf(v5, 1);
        String.format("Request already scheduled without jitter delay, adding callbacks to unjittered request with key: %s", Arrays.copyOf(..));
        LogHandler.d(StringBuilder.toString(..), String.format(..));
      L_51:
      L_52:
      L_5b:
      L_5d:
        Backend.addCallback(p0, p1, p2, p3, p4, p5);
        BackgroundAwareCallbackCacheKey.copy$default(p3, 0, 1, 1, 0);
        p0.containsKey(BackgroundAwareCallbackCacheKey.copy$default(..));
        p3.getAppInBackground();
        if (if-nez(BackgroundAwareCallbackCacheKey.getAppInBackground(..))) goto L_c9;
        if (if-eqz(Map.containsKey(..))) goto L_c9;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_a3;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Arrays.copyOf(v6, 1);
        String.format("Request already scheduled with jitter delay, adding existing callbacks to unjittered request with key: %s", Arrays.copyOf(..));
        LogHandler.d(StringBuilder.toString(..), String.format(..));
      L_a3:
        p0.remove(BackgroundAwareCallbackCacheKey.copy$default(..));
        if (if-eqz(Map.remove(..))) goto L_c9;
        Map.remove(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_b2;
      L_b2:
        if (if-eqz(Map.remove(..))) goto L_c9;
        p0.containsKey(p3);
        if (if-eqz(Map.containsKey(..))) goto L_c6;
        p0.get(p3);
        if (if-eqz(Map.get(..))) goto L_c9;
        Map.get(..).addAll(Map.remove(..));
      L_c6:
        p0.put(Map.get(..), Map.remove(..));
      L_c9:
        return;
      L_cb:
        throw Map.get(..);
    }

    public static void addBackgroundAwareCallback$default(Backend p0, Map p1, Dispatcher$AsyncCall p2, Dispatcher p3, BackgroundAwareCallbackCacheKey p4, Pair p5, Delay p6, int p7, Object p8) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        p0.addBackgroundAwareCallback(p1, p2, p3, p4, p5, Delay.NONE);
        return;
    }

    private final void addCallback(Map p0, Dispatcher$AsyncCall p1, Dispatcher p2, Object p3, Object p4, Delay p5) {
        p0.containsKey(p3);
        if (if-nez(Map.containsKey(..))) goto L_17;
        b.l(v6);
        p0.put(p3, b.l(..));
        backendHelper.enqueue(p1, p2, p5);
        return;
      L_17:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_46;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Arrays.copyOf(v7, 1);
        String.format("Same call already in progress, adding to callbacks map with key: %s", Arrays.copyOf(..));
        LogHandler.d(db0.g(..), String.format(..));
      L_46:
        p0.get(p3);
        Map.get(..).getClass();
        Map.get(..).add(b.l(..));
        return;
    }

    public static void addCallback$default(Backend p0, Map p1, Dispatcher$AsyncCall p2, Dispatcher p3, Object p4, Object p5, Delay p6, int p7, Object p8) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        p0.addCallback(p1, p2, p3, p4, p5, Delay.NONE);
        return;
    }

    private final PostReceiptErrorHandlingBehavior determinePostReceiptErrorHandlingBehavior(int p0, PurchasesError p1) {
        RCHTTPStatusCodes.INSTANCE.isServerError(p0);
        if (if-eqz(RCHTTPStatusCodes.isServerError(..))) goto L_b;
        return PostReceiptErrorHandlingBehavior.SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME;
      L_b:
        p1.getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.UnsupportedError)) goto L_16;
        return PostReceiptErrorHandlingBehavior.SHOULD_NOT_CONSUME;
      L_16:
        return PostReceiptErrorHandlingBehavior.SHOULD_BE_MARKED_SYNCED;
    }

    public static void postReceiptData$default(Backend p0, String p1, String p2, boolean p3, boolean p4, Map p5, ReceiptInfo p6, PostReceiptInitiationSource p7, PaywallPostReceiptData p8, WorkflowMetadata p9, PurchasesAreCompletedBy p10, Function1 p11, u52 p12, int p13, Object p14) {
        if (if-eqz(p13)) goto L_1f;
      L_8:
      L_1f:
      L_22:
        p0.postReceiptData(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public final void aliasUsers(String p0, String p1, Function0 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        yp.v(Object.getClass(..));
        new Backend$aliasUsers$call$1(p0, p1, this, yp.v(..));
        new Pair(p2, p3);
        Backend.addCallback$default(this, aliasCallbacks, new Backend$aliasUsers$call$1(..), dispatcher, yp.v(..), new Pair(..), 0, 16, 0);
        return;
      L_2e:
      L_33:
        throw Object.getClass(..);
    }

    public final void clearCaches() {
        httpClient.clearCaches();
        return;
    }

    public final void close() {
        dispatcher.close();
        remoteConfigDispatcher.close();
        return;
    }

    public final Map getAliasCallbacks() {
        return aliasCallbacks;
        throw aliasCallbacks;
    }

    public final Map getCallbacks() {
        return callbacks;
        throw callbacks;
    }

    public final Map getCreateSupportTicketCallbacks() {
        return createSupportTicketCallbacks;
        throw createSupportTicketCallbacks;
    }

    public final Map getCustomerCenterCallbacks() {
        return customerCenterCallbacks;
        throw customerCenterCallbacks;
    }

    public final void getCustomerCenterConfig(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Endpoint$GetCustomerCenterConfig(p0);
        Endpoint.getPath$default(new Endpoint$GetCustomerCenterConfig(..), 0, 1, 0);
        new Backend$getCustomerCenterConfig$call$1(this, new Endpoint$GetCustomerCenterConfig(..), Endpoint.getPath$default(..));
        new Pair(p1, p2);
        Backend.addCallback(customerCenterCallbacks, new Backend$getCustomerCenterConfig$call$1(..), dispatcher, Endpoint.getPath$default(..), new Pair(..), Delay.NONE);
        return;
      L_2d:
      L_32:
        throw new Endpoint$GetCustomerCenterConfig(..);
    }

    public final void getCustomerInfo(String p0, boolean p1, Function1 p2, Function2 p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Endpoint$GetCustomerInfo(p0);
        Endpoint.getPath$default(new Endpoint$GetCustomerInfo(..), 0, 1, 0);
        postReceiptCallbacks.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_2d;
        a.c(Endpoint.getPath$default(..));
        new BackgroundAwareCallbackCacheKey(a.c(..), p1);
      L_27:
      L_2d:
        a.c(new Endpoint$GetCustomerInfo(..));
        callbacks.size();
        String.valueOf(Map.size(..));
        CollectionsKt.b0(a.c(..), String.valueOf(..));
        new BackgroundAwareCallbackCacheKey(CollectionsKt.b0(..), p1);
      L_45:
        new Backend$getCustomerInfo$call$1(this, new Endpoint$GetCustomerInfo(..), new BackgroundAwareCallbackCacheKey(..));
        Delay.Companion.jitterOnlyIfInBackground(p1);
        new Pair(p2, p3);
        Backend.addBackgroundAwareCallback(callbacks, new Backend$getCustomerInfo$call$1(..), dispatcher, new BackgroundAwareCallbackCacheKey(..), new Pair(..), Delay$Companion.jitterOnlyIfInBackground(..));
        return;
      L_62:
      L_67:
        throw new Endpoint$GetCustomerInfo(..);
      L_6c:
        throw new Endpoint$GetCustomerInfo(..);
    }

    public final Map getDiagnosticsCallbacks() {
        return diagnosticsCallbacks;
        throw diagnosticsCallbacks;
    }

    public final Map getIdentifyCallbacks() {
        return identifyCallbacks;
        throw identifyCallbacks;
    }

    public final void getOfferings(String p0, boolean p1, u52 p2, Function2 p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Endpoint$GetOfferings(p0);
        Endpoint.getPath$default(new Endpoint$GetOfferings(..), 0, 1, 0);
        a.c(Endpoint.getPath$default(..));
        new BackgroundAwareCallbackCacheKey(a.c(..), p1);
        new Backend$getOfferings$call$1(this, new Endpoint$GetOfferings(..), new BackgroundAwareCallbackCacheKey(..));
        Delay.Companion.jitterOnlyIfInBackground(p1);
        new Pair(p2, p3);
        Backend.addBackgroundAwareCallback(offeringsCallbacks, new Backend$getOfferings$call$1(..), dispatcher, new BackgroundAwareCallbackCacheKey(..), new Pair(..), Delay$Companion.jitterOnlyIfInBackground(..));
        return;
      L_3a:
      L_3f:
        throw new Endpoint$GetOfferings(..);
    }

    public final Map getOfferingsCallbacks() {
        return offeringsCallbacks;
        throw offeringsCallbacks;
    }

    public final Map getPaywallEventsCallbacks() {
        return paywallEventsCallbacks;
        throw paywallEventsCallbacks;
    }

    public final Map getPostReceiptCallbacks() {
        return postReceiptCallbacks;
        throw postReceiptCallbacks;
    }

    public final Map getProductEntitlementCallbacks() {
        return productEntitlementCallbacks;
        throw productEntitlementCallbacks;
    }

    public final void getProductEntitlementMapping(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        Endpoint.getPath$default(Endpoint$GetProductEntitlementMapping.INSTANCE, 0, 1, 0);
        new Backend$getProductEntitlementMapping$call$1(this, Endpoint$GetProductEntitlementMapping.INSTANCE, Endpoint.getPath$default(..));
        new Pair(p0, p1);
        Backend.addCallback(productEntitlementCallbacks, new Backend$getProductEntitlementMapping$call$1(..), dispatcher, Endpoint.getPath$default(..), new Pair(..), Delay.LONG);
        return;
      L_27:
      L_2c:
        throw Endpoint$GetProductEntitlementMapping.INSTANCE;
    }

    public final Map getRedeemWebPurchaseCallbacks() {
        return redeemWebPurchaseCallbacks;
        throw redeemWebPurchaseCallbacks;
    }

    public final void getRemoteConfig(boolean p0, String p1, RemoteConfigFetchContext p2, String p3, String p4, Date p5, List p6, u52 p7, Function2 p8) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        new Endpoint$GetRemoteConfig(p3);
        Endpoint.getPath$default(new Endpoint$GetRemoteConfig(..), 0, 1, 0);
        b.j(v4);
        new BackgroundAwareCallbackCacheKey(b.j(..), p0);
        appConfig.getBaseURL();
        new MapBuilder();
        new MapBuilder(..).put("app_user_id", p1);
        p2.getWireName();
        new MapBuilder(..).put("fetch_context", RemoteConfigFetchContext.getWireName(..));
        if (if-eqz(p4)) goto L_4b;
        new MapBuilder(..).put("manifest", p4);
      L_4b:
        new MapBuilder(..).put("prefetched_blobs", p6);
        new MapBuilder(..).b();
        if (if-eqz(p5)) goto L_78;
        backendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        p5.getTime();
        String.valueOf(Date.getTime(..), v9);
        new Pair("X-RC-Last-Refresh-Time", String.valueOf(..));
        c.k(new Pair(..), BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..));
        if (if-nez(c.k(..))) goto L_74;
      L_74:
      L_78:
        backendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
      L_7f:
        new Backend$getRemoteConfig$call$1(this, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), new Endpoint$GetRemoteConfig(..), MapBuilder.b(..), c.k(..), new BackgroundAwareCallbackCacheKey(..));
        Delay.Companion.jitterOnlyIfInBackground(p0);
        new Pair(p7, p8);
        Backend.addBackgroundAwareCallback(remoteConfigCallbacks, new Backend$getRemoteConfig$call$1(..), remoteConfigDispatcher, new BackgroundAwareCallbackCacheKey(..), new Pair(..), Delay$Companion.jitterOnlyIfInBackground(..));
        return;
        throw new Backend$getRemoteConfig$call$1(..);
    }

    public final Map getRemoteConfigCallbacks() {
        return remoteConfigCallbacks;
        throw remoteConfigCallbacks;
    }

    public final void getRemoteConfigFallback(boolean p0, String p1, Function2 p2, Function2 p3) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        appConfig.getFallbackBaseURLs();
        CollectionsKt.firstOrNull(AppConfig.getFallbackBaseURLs(..));
        if (if-nez(CollectionsKt.firstOrNull(..))) goto L_29;
        new PurchasesError(PurchasesErrorCode.UnknownError, "No fallback base URL configured for remote config.");
        LogUtilsKt.errorLog(new PurchasesError(..));
        p3.invoke(new PurchasesError(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
        return;
      L_29:
        new Endpoint$GetRemoteConfigFallback("No fallback base URL configured for remote config.");
        Endpoint.getPath$default(new Endpoint$GetRemoteConfigFallback(..), 0, 1, 0);
        a.c(Endpoint.getPath$default(..));
        new BackgroundAwareCallbackCacheKey(a.c(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
        new Backend$getRemoteConfigFallback$call$1(new PurchasesError(..), CollectionsKt.firstOrNull(..), new Endpoint$GetRemoteConfigFallback(..), new BackgroundAwareCallbackCacheKey(..));
        Delay.Companion.jitterOnlyIfInBackground(GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
        new Pair(p2, p3);
        new PurchasesError(..).addBackgroundAwareCallback(remoteConfigFallbackCallbacks, new Backend$getRemoteConfigFallback$call$1(..), remoteConfigDispatcher, new BackgroundAwareCallbackCacheKey(..), new Pair(..), Delay$Companion.jitterOnlyIfInBackground(..));
        return;
      L_5a:
      L_5f:
        throw CollectionsKt.firstOrNull(..);
    }

    public final Map getRemoteConfigFallbackCallbacks() {
        return remoteConfigFallbackCallbacks;
        throw remoteConfigFallbackCallbacks;
    }

    public final void getRewardVerificationResult(String p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Endpoint$GetRewardVerification(p0, p1);
        Endpoint.getPath$default(new Endpoint$GetRewardVerification(..), 0, 1, 0);
        a.c(Endpoint.getPath$default(..));
        new BackgroundAwareCallbackCacheKey(a.c(..), 0);
        new Backend$getRewardVerificationResult$call$1(this, new Endpoint$GetRewardVerification(..), new BackgroundAwareCallbackCacheKey(..));
        new Pair(p2, p3);
        Backend.addBackgroundAwareCallback(rewardVerificationResultCallbacks, new Backend$getRewardVerificationResult$call$1(..), dispatcher, new BackgroundAwareCallbackCacheKey(..), new Pair(..), Delay.NONE);
        return;
      L_39:
      L_3e:
        throw new Endpoint$GetRewardVerification(..);
    }

    public final Map getRewardVerificationResultCallbacks() {
        return rewardVerificationResultCallbacks;
        throw rewardVerificationResultCallbacks;
    }

    public final SignatureVerificationMode getVerificationMode() {
        httpClient.getSigningManager();
        HTTPClient.getSigningManager(..).getSignatureVerificationMode();
        return SigningManager.getSignatureVerificationMode(..);
    }

    public final void getVirtualCurrencies(String p0, boolean p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Endpoint$GetVirtualCurrencies(p0);
        Endpoint.getPath$default(new Endpoint$GetVirtualCurrencies(..), 0, 1, 0);
        a.c(Endpoint.getPath$default(..));
        new BackgroundAwareCallbackCacheKey(a.c(..), p1);
        new Backend$getVirtualCurrencies$call$1(this, new Endpoint$GetVirtualCurrencies(..), new BackgroundAwareCallbackCacheKey(..));
        Delay.Companion.jitterOnlyIfInBackground(p1);
        new Pair(p2, p3);
        Backend.addBackgroundAwareCallback(virtualCurrenciesCallbacks, new Backend$getVirtualCurrencies$call$1(..), dispatcher, new BackgroundAwareCallbackCacheKey(..), new Pair(..), Delay$Companion.jitterOnlyIfInBackground(..));
        return;
      L_3a:
      L_3f:
        throw new Endpoint$GetVirtualCurrencies(..);
    }

    public final Map getVirtualCurrenciesCallbacks() {
        return virtualCurrenciesCallbacks;
        throw virtualCurrenciesCallbacks;
    }

    public final void getWebBillingProducts(String p0, Set p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Endpoint$WebBillingGetProducts(p0, p1);
        Endpoint.getPath$default(new Endpoint$WebBillingGetProducts(..), 0, 1, 0);
        new Backend$getWebBillingProducts$call$1(this, new Endpoint$WebBillingGetProducts(..), Endpoint.getPath$default(..));
        new Pair(p2, p3);
        Backend.addCallback(webBillingProductsCallbacks, new Backend$getWebBillingProducts$call$1(..), dispatcher, Endpoint.getPath$default(..), new Pair(..), Delay.NONE);
        return;
      L_30:
      L_35:
        throw new Endpoint$WebBillingGetProducts(..);
    }

    public final Map getWebBillingProductsCallbacks() {
        return webBillingProductsCallbacks;
        throw webBillingProductsCallbacks;
    }

    public final void logIn(String p0, String p1, Function2 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        yp.v(Object.getClass(..));
        new Backend$logIn$call$1(p0, p1, this, yp.v(..));
        new Pair(p2, p3);
        Backend.addCallback$default(this, identifyCallbacks, new Backend$logIn$call$1(..), dispatcher, yp.v(..), new Pair(..), 0, 16, 0);
        return;
      L_2e:
      L_33:
        throw Object.getClass(..);
    }

    public final void postCreateSupportTicket(String p0, String p1, String p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        Endpoint.getPath$default(Endpoint$PostCreateSupportTicket.INSTANCE, 0, 1, 0);
        new Pair("app_user_id", p0);
        new Pair("customer_email", p1);
        new Pair("issue_description", p2);
        c.f(Pair.<init>(..));
        new Backend$postCreateSupportTicket$call$1(this, Endpoint$PostCreateSupportTicket.INSTANCE, c.f(..), Endpoint.getPath$default(..));
        new Pair(p3, p4);
        Backend.addCallback(createSupportTicketCallbacks, new Backend$postCreateSupportTicket$call$1(..), dispatcher, Endpoint.getPath$default(..), new Pair(..), Delay.NONE);
        return;
        throw Endpoint$PostCreateSupportTicket.INSTANCE;
    }

    public final void postDiagnostics(List p0, Function1 p1, Function2 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        ok0.p(p0, 10);
        new ArrayList(ok0.p(..));
        p0.iterator();
      L_18:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        Iterable.iterator(..).next();
        Iterator.next(..).hashCode();
        String.valueOf(Object.hashCode(..));
        new ArrayList(..).add(String.valueOf(..));
      L_30:
        new JSONArray(p0);
        new Pair("entries", new JSONArray(..));
        um3.b(new Pair(..));
        new Backend$postDiagnostics$call$1(this, um3.b(..), new ArrayList(..));
        new Pair(p1, p2);
        Backend.addCallback(diagnosticsCallbacks, new Backend$postDiagnostics$call$1(..), eventsDispatcher, new ArrayList(..), new Pair(..), Delay.LONG);
        return;
      L_58:
      L_5d:
        throw "entries";
    }

    public final void postEvents(EventsRequest p0, URL p1, Delay p2, Function0 p3, Function2 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        JsonProvider.Companion.getDefaultJson();
        Object.getClass();
        EventsRequest.Companion.serializer();
        xu2.c(EventsRequest$Companion.serializer(..), p0);
        JsonElementExtensionsKt.asMap(xu2.c(..));
        if (if-nez(JsonElementExtensionsKt.asMap(..))) goto L_3c;
        new PurchasesError(PurchasesErrorCode.UnknownError, "Error encoding paywall event request");
        LogUtilsKt.errorLog(new PurchasesError(..));
        p4.invoke(new PurchasesError(..), Boolean.TRUE);
        return;
      L_3c:
        new Backend$postEvents$call$1(new PurchasesError(..), "Error encoding paywall event request", JsonElementExtensionsKt.asMap(..), Boolean.TRUE);
        Boolean.TRUE.getCacheKey();
        new Pair(p3, p4);
        new PurchasesError(..).addCallback(paywallEventsCallbacks, new Backend$postEvents$call$1(..), eventsDispatcher, EventsRequest.getCacheKey(..), new Pair(..), p2);
        return;
      L_57:
      L_5c:
        throw JsonElementExtensionsKt.asMap(..);
    }

    public final void postReceiptData(String p0, String p1, boolean p2, boolean p3, Map p4, ReceiptInfo p5, PostReceiptInitiationSource p6, PaywallPostReceiptData p7, WorkflowMetadata p8, PurchasesAreCompletedBy p9, Function1 p10, u52 p11) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        String.valueOf(p2);
        String.valueOf(p3);
        p4.toString();
        p5.toString();
        p9.toString();
        yp.v(v0);
        new Pair("fetch_token", p0);
        p5.getProductIDs();
        new Pair("product_ids", ReceiptInfo.getProductIDs(..));
        p5.getPlatformProductIds();
        new Pair("platform_product_ids", ReceiptInfo.getPlatformProductIds(..));
        new Pair("app_user_id", p1);
        Boolean.valueOf(p2);
        new Pair("is_restore", Boolean.valueOf(..));
        p5.getPresentedOfferingContext();
        if (if-eqz(ReceiptInfo.getPresentedOfferingContext(..))) goto L_7a;
        PresentedOfferingContext.getOfferingIdentifier();
      L_78:
      L_7a:
      L_7c:
        new Pair("presented_offering_identifier", 0);
        p5.getPresentedOfferingContext();
        if (if-eqz(ReceiptInfo.getPresentedOfferingContext(..))) goto L_8f;
        PresentedOfferingContext.getPlacementIdentifier();
      L_8f:
      L_91:
        new Pair("presented_placement_identifier", 0);
        p5.getPresentedOfferingContext();
        if (if-eqz(ReceiptInfo.getPresentedOfferingContext(..))) goto L_c8;
        PresentedOfferingContext.getTargetingContext();
        if (if-eqz(PresentedOfferingContext.getTargetingContext(..))) goto L_c8;
        PresentedOfferingContext$TargetingContext.getRevision();
        Integer.valueOf(PresentedOfferingContext$TargetingContext.getRevision(..));
        new Pair("revision", Integer.valueOf(..));
        PresentedOfferingContext$TargetingContext.getRuleId();
        new Pair("rule_id", PresentedOfferingContext$TargetingContext.getRuleId(..));
        c.f(Pair.<init>(..));
      L_c6:
      L_c8:
      L_ca:
        new Pair("applied_targeting_rule", 0);
        Boolean.valueOf("rule_id");
        new Pair("observer_mode", Boolean.valueOf(..));
        p9.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new Pair("purchase_completed_by", String.toLowerCase(..));
        p5.getPrice();
        new Pair("price", ReceiptInfo.getPrice(..));
        p5.getCurrency();
        new Pair("currency", ReceiptInfo.getCurrency(..));
        p4.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_125;
        appConfig.getCustomEntitlementComputation();
        if (if-eqz(AppConfig.getCustomEntitlementComputation(..))) goto L_120;
      L_120:
      L_122:
      L_125:
      L_127:
        new Pair("attributes", 0);
        p5.getDuration();
        new Pair("normal_duration", ReceiptInfo.getDuration(..));
        p5.getStoreUserID();
        new Pair("store_user_id", ReceiptInfo.getStoreUserID(..));
        p5.getPricingPhases();
        if (if-eqz(ReceiptInfo.getPricingPhases(..))) goto L_175;
        ok0.p(ReceiptInfo.getPricingPhases(..), 10);
        new ArrayList(ok0.p(..));
        ReceiptInfo.getPricingPhases(..).iterator();
      L_161:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_178;
        Iterable.iterator(..).next();
        BackendKt.toMap(Iterator.next(..));
        new ArrayList(..).add(BackendKt.toMap(..));
      L_175:
      L_178:
        new Pair("pricing_phases", 0);
        p5.getReplacementMode();
        if (if-eqz(ReceiptInfo.getReplacementMode(..))) goto L_190;
        appConfig.getStore();
        ReplacementModeKt.backendName(ReceiptInfo.getReplacementMode(..), AppConfig.getStore(..));
      L_190:
      L_191:
        new Pair("proration_mode", 0);
        p6.getPostReceiptFieldValue();
        new Pair("initiation_source", PostReceiptInitiationSource.getPostReceiptFieldValue(..));
        if (if-eqz(p7)) goto L_1ae;
        p7.toMap();
      L_1ab:
      L_1ae:
      L_1b0:
        new Pair("paywall", 0);
        if (if-eqz(p8)) goto L_1c0;
        p8.getWorkflowId();
      L_1bd:
      L_1c0:
      L_1c2:
        new Pair("presented_workflow_id", 0);
        if (if-eqz(p8)) goto L_1d2;
        p8.getStepId();
      L_1cf:
      L_1d2:
      L_1d4:
        new Pair("presented_step_id", 0);
        p5.getSdkOriginated();
        Boolean.valueOf(ReceiptInfo.getSdkOriginated(..));
        new Pair("sdk_originated", Boolean.valueOf(..));
        Integer.valueOf(1);
        new Pair("payload_version", Integer.valueOf(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        new Pair("app_user_id", p1);
        new Pair("fetch_token", p0);
        b.j(Pair.<init>(..));
        p5.getFormattedPrice();
        new Pair("price_string", ReceiptInfo.getFormattedPrice(..));
        p5.getMarketplace();
        new Pair("marketplace", ReceiptInfo.getMarketplace(..));
        c.f(Pair.<init>(..));
        MapExtensionsKt.filterNotNullValues(c.f(..));
        new Backend$postReceiptData$call$1(this, MapExtensionsKt.filterNotNullValues(..), b.j(..), MapExtensionsKt.filterNotNullValues(..), yp.v(..));
        new Pair(p10, p11);
        Backend.addCallback$default(this, postReceiptCallbacks, new Backend$postReceiptData$call$1(..), dispatcher, yp.v(..), new Pair(..), 0, 16, 0);
        return;
        throw new Backend$postReceiptData$call$1(..);
    }

    public final void postRedeemWebPurchase(String p0, String p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        Endpoint.getPath$default(Endpoint$PostRedeemWebPurchase.INSTANCE, 0, 1, 0);
        new Pair("redemption_token", p1);
        new Pair("app_user_id", p0);
        c.f(Pair.<init>(..));
        new Backend$postRedeemWebPurchase$call$1(this, Endpoint$PostRedeemWebPurchase.INSTANCE, c.f(..), Endpoint.getPath$default(..));
        Backend.addCallback(redeemWebPurchaseCallbacks, new Backend$postRedeemWebPurchase$call$1(..), dispatcher, Endpoint.getPath$default(..), p2, Delay.NONE);
        return;
      L_3c:
      L_41:
        throw Endpoint$PostRedeemWebPurchase.INSTANCE;
    }

    public final void setAliasCallbacks(Map p0) {
        p0.getClass();
        aliasCallbacks = p0;
        return;
        throw p0;
    }

    public final void setCallbacks(Map p0) {
        p0.getClass();
        callbacks = p0;
        return;
        throw p0;
    }

    public final void setCreateSupportTicketCallbacks(Map p0) {
        p0.getClass();
        createSupportTicketCallbacks = p0;
        return;
        throw p0;
    }

    public final void setCustomerCenterCallbacks(Map p0) {
        p0.getClass();
        customerCenterCallbacks = p0;
        return;
        throw p0;
    }

    public final void setDiagnosticsCallbacks(Map p0) {
        p0.getClass();
        diagnosticsCallbacks = p0;
        return;
        throw p0;
    }

    public final void setIdentifyCallbacks(Map p0) {
        p0.getClass();
        identifyCallbacks = p0;
        return;
        throw p0;
    }

    public final void setOfferingsCallbacks(Map p0) {
        p0.getClass();
        offeringsCallbacks = p0;
        return;
        throw p0;
    }

    public final void setPaywallEventsCallbacks(Map p0) {
        p0.getClass();
        paywallEventsCallbacks = p0;
        return;
        throw p0;
    }

    public final void setPostReceiptCallbacks(Map p0) {
        p0.getClass();
        postReceiptCallbacks = p0;
        return;
        throw p0;
    }

    public final void setProductEntitlementCallbacks(Map p0) {
        p0.getClass();
        productEntitlementCallbacks = p0;
        return;
        throw p0;
    }

    public final void setRedeemWebPurchaseCallbacks(Map p0) {
        p0.getClass();
        redeemWebPurchaseCallbacks = p0;
        return;
        throw p0;
    }

    public final void setRemoteConfigCallbacks(Map p0) {
        p0.getClass();
        remoteConfigCallbacks = p0;
        return;
        throw p0;
    }

    public final void setRemoteConfigFallbackCallbacks(Map p0) {
        p0.getClass();
        remoteConfigFallbackCallbacks = p0;
        return;
        throw p0;
    }

    public final void setRewardVerificationResultCallbacks(Map p0) {
        p0.getClass();
        rewardVerificationResultCallbacks = p0;
        return;
        throw p0;
    }

    public final void setVirtualCurrenciesCallbacks(Map p0) {
        p0.getClass();
        virtualCurrenciesCallbacks = p0;
        return;
        throw p0;
    }

    public final void setWebBillingProductsCallbacks(Map p0) {
        p0.getClass();
        webBillingProductsCallbacks = p0;
        return;
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackendErrorCode
// ============================================================
package com.revenuecat.purchases.common;

public final class BackendErrorCode extends Enum {
    private static final BackendErrorCode[] $VALUES;
    public static final BackendErrorCode BackendBadRequest;
    public static final BackendErrorCode BackendCannotTransferPurchase;
    public static final BackendErrorCode BackendCouldNotCreateAlias;
    public static final BackendErrorCode BackendEmptyAppUserId;
    public static final BackendErrorCode BackendExpiredWebRedemptionToken;
    public static final BackendErrorCode BackendInternalServerError;
    public static final BackendErrorCode BackendInvalidAPIKey;
    public static final BackendErrorCode BackendInvalidAppStoreSharedSecret;
    public static final BackendErrorCode BackendInvalidAppUserId;
    public static final BackendErrorCode BackendInvalidAppleSubscriptionKey;
    public static final BackendErrorCode BackendInvalidAuthToken;
    public static final BackendErrorCode BackendInvalidPaymentModeOrIntroPriceNotProvided;
    public static final BackendErrorCode BackendInvalidPlatform;
    public static final BackendErrorCode BackendInvalidPlayStoreCredentials;
    public static final BackendErrorCode BackendInvalidReceiptToken;
    public static final BackendErrorCode BackendInvalidSubscriberAttributes;
    public static final BackendErrorCode BackendInvalidSubscriberAttributesBody;
    public static final BackendErrorCode BackendInvalidWebRedemptionToken;
    public static final BackendErrorCode BackendPaymentNotComplete;
    public static final BackendErrorCode BackendPlayStoreGenericError;
    public static final BackendErrorCode BackendPlayStoreInvalidPackageName;
    public static final BackendErrorCode BackendPlayStoreQuotaExceeded;
    public static final BackendErrorCode BackendProductIDsMalformed;
    public static final BackendErrorCode BackendProductIdForGoogleReceiptNotProvided;
    public static final BackendErrorCode BackendPurchaseBelongsToOtherUser;
    public static final BackendErrorCode BackendRequestAlreadyInProgress;
    public static final BackendErrorCode BackendStoreProblem;
    public static final BackendErrorCode BackendSubscriberAttributesAreBeingUpdated;
    public static final BackendErrorCode BackendUserIneligibleForPromoOffer;
    public static final BackendErrorCode$Companion Companion;
    private final int value;

    private static final BackendErrorCode[] $values() {
        return v0;
    }

    static <clinit>() {
        new BackendErrorCode("BackendInvalidPlatform", 0, 7000);
        BackendInvalidPlatform = new BackendErrorCode(..);
        new BackendErrorCode("BackendStoreProblem", 1, 7101);
        BackendStoreProblem = new BackendErrorCode(..);
        new BackendErrorCode("BackendCannotTransferPurchase", 2, 7102);
        BackendCannotTransferPurchase = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidReceiptToken", 3, 7103);
        BackendInvalidReceiptToken = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidAppStoreSharedSecret", 4, 7104);
        BackendInvalidAppStoreSharedSecret = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidPaymentModeOrIntroPriceNotProvided", 5, 7105);
        BackendInvalidPaymentModeOrIntroPriceNotProvided = new BackendErrorCode(..);
        new BackendErrorCode("BackendProductIdForGoogleReceiptNotProvided", 6, 7106);
        BackendProductIdForGoogleReceiptNotProvided = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidPlayStoreCredentials", 7, 7107);
        BackendInvalidPlayStoreCredentials = new BackendErrorCode(..);
        new BackendErrorCode("BackendInternalServerError", 8, 7110);
        BackendInternalServerError = new BackendErrorCode(..);
        new BackendErrorCode("BackendEmptyAppUserId", 9, 7220);
        BackendEmptyAppUserId = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidAuthToken", 10, 7224);
        BackendInvalidAuthToken = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidAPIKey", 11, 7225);
        BackendInvalidAPIKey = new BackendErrorCode(..);
        new BackendErrorCode("BackendBadRequest", 12, 7226);
        BackendBadRequest = new BackendErrorCode(..);
        new BackendErrorCode("BackendPlayStoreQuotaExceeded", 13, 7229);
        BackendPlayStoreQuotaExceeded = new BackendErrorCode(..);
        new BackendErrorCode("BackendPlayStoreInvalidPackageName", 14, 7230);
        BackendPlayStoreInvalidPackageName = new BackendErrorCode(..);
        new BackendErrorCode("BackendPlayStoreGenericError", 15, 7231);
        BackendPlayStoreGenericError = new BackendErrorCode(..);
        new BackendErrorCode("BackendUserIneligibleForPromoOffer", 16, 7232);
        BackendUserIneligibleForPromoOffer = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidAppleSubscriptionKey", 17, 7234);
        BackendInvalidAppleSubscriptionKey = new BackendErrorCode(..);
        new BackendErrorCode("BackendCouldNotCreateAlias", 18, 7255);
        BackendCouldNotCreateAlias = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidAppUserId", 19, 7256);
        BackendInvalidAppUserId = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidSubscriberAttributes", 20, 7263);
        BackendInvalidSubscriberAttributes = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidSubscriberAttributesBody", 21, 7264);
        BackendInvalidSubscriberAttributesBody = new BackendErrorCode(..);
        new BackendErrorCode("BackendSubscriberAttributesAreBeingUpdated", 22, 7629);
        BackendSubscriberAttributesAreBeingUpdated = new BackendErrorCode(..);
        new BackendErrorCode("BackendPaymentNotComplete", 23, 7651);
        BackendPaymentNotComplete = new BackendErrorCode(..);
        new BackendErrorCode("BackendRequestAlreadyInProgress", 24, 7638);
        BackendRequestAlreadyInProgress = new BackendErrorCode(..);
        new BackendErrorCode("BackendProductIDsMalformed", 25, 7662);
        BackendProductIDsMalformed = new BackendErrorCode(..);
        new BackendErrorCode("BackendInvalidWebRedemptionToken", 26, 7849);
        BackendInvalidWebRedemptionToken = new BackendErrorCode(..);
        new BackendErrorCode("BackendPurchaseBelongsToOtherUser", 27, 7852);
        BackendPurchaseBelongsToOtherUser = new BackendErrorCode(..);
        new BackendErrorCode("BackendExpiredWebRedemptionToken", 28, 7853);
        BackendExpiredWebRedemptionToken = new BackendErrorCode(..);
        BackendErrorCode.$values();
        $VALUES = BackendErrorCode.$values(..);
        new BackendErrorCode$Companion(0);
        Companion = new BackendErrorCode$Companion(..);
        return;
    }

    private BackendErrorCode(String p0, int p1, int p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static BackendErrorCode valueOf(String p0) {
        Enum.valueOf(BackendErrorCode.class, p0);
        return Enum.valueOf(..);
    }

    public static BackendErrorCode[] values() {
        BackendErrorCode.$VALUES.clone();
        return Object.clone(..);
    }

    public final int getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackendHelper
// ============================================================
package com.revenuecat.purchases.common;

public final class BackendHelper {
    private final String apiKey;
    private final AppConfig appConfig;
    private final Map authenticationHeaders;
    private final Dispatcher dispatcher;
    private final HTTPClient httpClient;

    public BackendHelper(String p0, Dispatcher p1, AppConfig p2, HTTPClient p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        apiKey = p0;
        dispatcher = p1;
        appConfig = p2;
        httpClient = p3;
        db0.i("Bearer ", p0);
        xp5.q("Authorization", db0.i(..));
        authenticationHeaders = xp5.q(..);
        return;
    }

    public static final AppConfig access$getAppConfig$p(BackendHelper p0) {
        return appConfig;
    }

    public static final HTTPClient access$getHttpClient$p(BackendHelper p0) {
        return httpClient;
    }

    public static void enqueue$default(BackendHelper p0, Dispatcher$AsyncCall p1, Dispatcher p2, Delay p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        p0.enqueue(p1, p2, Delay.NONE);
        return;
    }

    public final void enqueue(Dispatcher$AsyncCall p0, Dispatcher p1, Delay p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.isClosed();
        if (if-eqz(Dispatcher.isClosed(..))) goto L_1c;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Enqueuing operation in closed dispatcher.", 0);
        return;
      L_1c:
        Dispatcher.enqueue("[Purchases] - ERROR", 0);
        return;
    }

    public final Map getAuthenticationHeaders$purchases_defaultsRelease() {
        return authenticationHeaders;
    }

    public final void performRequest(Endpoint p0, Map p1, List p2, Delay p3, Function1 p4, u52 p5) {
        p0.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new BackendHelper$performRequest$1(this, p0, p1, p2, p4, p5);
        BackendHelper.enqueue(new BackendHelper$performRequest$1(..), dispatcher, p3);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackendHelperKt
// ============================================================
package com.revenuecat.purchases.common;

public final class BackendHelperKt {
    public static final boolean isSuccessful(HTTPResult p0) {
        p0.getClass();
        p0.getResponseCode();
        if (if-ge(HTTPResult.getResponseCode(..), 300)) goto L_d;
        return 1;
      L_d:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackendKt
// ============================================================
package com.revenuecat.purchases.common;

public final class BackendKt {
    public static final String ATTRIBUTES_ERROR_RESPONSE_KEY = "attributes_error_response";
    public static final String ATTRIBUTE_ERRORS_KEY = "attribute_errors";

    public static void CustomerCenterCallback$annotations() {
        return;
    }

    public static void OfferingsCallback$annotations() {
        return;
    }

    public static void OfferingsSuccessCallback$annotations() {
        return;
    }

    public static void ProductEntitlementCallback$annotations() {
        return;
    }

    public static void RewardVerificationResultCallback$annotations() {
        return;
    }

    public static final Map toMap(PricingPhase p0) {
        p0.getClass();
        p0.getBillingPeriod();
        PricingPhase.getBillingPeriod(..).getIso8601();
        new Pair("billingPeriod", Period.getIso8601(..));
        p0.getBillingCycleCount();
        new Pair("billingCycleCount", PricingPhase.getBillingCycleCount(..));
        p0.getRecurrenceMode();
        PricingPhase.getRecurrenceMode(..).getIdentifier();
        new Pair("recurrenceMode", RecurrenceMode.getIdentifier(..));
        p0.getPrice();
        PricingPhase.getPrice(..).getFormatted();
        new Pair("formattedPrice", Price.getFormatted(..));
        p0.getPrice();
        PricingPhase.getPrice(..).getAmountMicros();
        Long.valueOf(Price.getAmountMicros(..), v6);
        new Pair("priceAmountMicros", Long.valueOf(..));
        p0.getPrice();
        PricingPhase.getPrice(..).getCurrencyCode();
        new Pair("priceCurrencyCode", Price.getCurrencyCode(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackgroundAwareCallbackCacheKey
// ============================================================
package com.revenuecat.purchases.common;

public final class BackgroundAwareCallbackCacheKey {
    private final boolean appInBackground;
    private final List cacheKey;

    public BackgroundAwareCallbackCacheKey(List p0, boolean p1) {
        p0.getClass();
        new Object();
        cacheKey = p0;
        appInBackground = p1;
        return;
    }

    public static BackgroundAwareCallbackCacheKey copy$default(BackgroundAwareCallbackCacheKey p0, List p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(cacheKey, appInBackground);
        return BackgroundAwareCallbackCacheKey.copy(..);
    }

    public final List component1() {
        return cacheKey;
    }

    public final boolean component2() {
        return appInBackground;
    }

    public final BackgroundAwareCallbackCacheKey copy(List p0, boolean p1) {
        p0.getClass();
        new BackgroundAwareCallbackCacheKey(p0, p1);
        return new BackgroundAwareCallbackCacheKey(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(cacheKey, cacheKey);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(appInBackground, appInBackground)) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final boolean getAppInBackground() {
        return appInBackground;
    }

    public final List getCacheKey() {
        return cacheKey;
    }

    public int hashCode() {
        cacheKey.hashCode();
        Boolean.hashCode(appInBackground);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BackgroundAwareCallbackCacheKey(cacheKey=");
        new StringBuilder(..).append(cacheKey);
        new StringBuilder(..).append(", appInBackground=");
        sx2.s(new StringBuilder(..), appInBackground, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BillingAbstract
// ============================================================
package com.revenuecat.purchases.common;

public abstract class BillingAbstract {
    private final PurchasesStateProvider purchasesStateProvider;
    private BillingAbstract$PurchasesUpdatedListener purchasesUpdatedListener;
    private BillingAbstract$StateListener stateListener;

    public BillingAbstract(PurchasesStateProvider p0) {
        p0.getClass();
        new Object();
        purchasesStateProvider = p0;
        return;
    }

    public static void makePurchaseAsync$default(BillingAbstract p0, Activity p1, String p2, PurchasingData p3, ReplaceProductInfo p4, PresentedOfferingContext p5, Boolean p6, int p7, Object p8) {
        if (if-nez(p8)) goto L_12;
        if (if-eqz(p7)) goto L_7;
      L_7:
        p0.makePurchaseAsync(p1, p2, p3, p4, p5, 0);
        return;
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: makePurchaseAsync");
        return;
    }

    public static void startConnection$default(BillingAbstract p0, long p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_c;
        if (if-eqz(p2)) goto L_8;
      L_8:
        p0.startConnection(0L, v2);
        return;
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: startConnection");
        return;
    }

    public void close() {
        purchasesUpdatedListener = 0;
        BillingAbstract.endConnection();
        return;
    }

    public abstract void consumeAndSave(boolean p0, StoreTransaction p1, boolean p2, PostReceiptInitiationSource p3) {
        // native or abstract
    }

    public abstract void endConnection() {
        // native or abstract
    }

    public abstract void findPurchaseInPurchaseHistory(String p0, ProductType p1, String p2, Function1 p3, Function1 p4) {
        // native or abstract
    }

    public void getAmazonLWAConsentStatus(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        p0.invoke(AmazonLWAConsentStatus.UNAVAILABLE);
        return;
    }

    public final PurchasesStateProvider getPurchasesStateProvider() {
        return purchasesStateProvider;
    }

    public final BillingAbstract$PurchasesUpdatedListener getPurchasesUpdatedListener() {
        return purchasesUpdatedListener;
        throw purchasesUpdatedListener;
    }

    public final BillingAbstract$StateListener getStateListener() {
        return stateListener;
        throw stateListener;
    }

    public abstract void getStorefront(Function1 p0, Function1 p1) {
        // native or abstract
    }

    public abstract boolean isConnected() {
        // native or abstract
    }

    public abstract void makePurchaseAsync(Activity p0, String p1, PurchasingData p2, ReplaceProductInfo p3, PresentedOfferingContext p4, Boolean p5) {
        // native or abstract
    }

    public void normalizePurchaseData(String p0, String p1, String p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p3.invoke(p0);
        return;
    }

    public abstract void queryAllPurchases(String p0, Function1 p1, Function1 p2) {
        // native or abstract
    }

    public abstract void queryProductDetailsAsync(ProductType p0, Set p1, Function1 p2, Function1 p3) {
        // native or abstract
    }

    public abstract void queryPurchases(String p0, Function1 p1, Function1 p2) {
        // native or abstract
    }

    public final void setPurchasesUpdatedListener(BillingAbstract$PurchasesUpdatedListener p0) {
        purchasesUpdatedListener = p0;
        return;
    }

    public final void setStateListener(BillingAbstract$StateListener p0) {
        stateListener = p0;
        return;
        throw p0;
    }

    public abstract void showInAppMessagesIfNeeded(Activity p0, List p1, Function0 p2) {
        // native or abstract
    }

    public abstract void startConnection(long p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BillingAbstractKt
// ============================================================
package com.revenuecat.purchases.common;

public final class BillingAbstractKt {
    public static void StoreProductsCallback$annotations() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.CancellableContinuationExtensionsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class CancellableContinuationExtensionsKt {
    public static final void safeResume(CancellableContinuation p0, Object p1) {
        p0.getClass();
        p0.isActive();
        if (if-eqz(CancellableContinuation.isActive(..))) goto L_e;
        p0.resumeWith(p1);
      L_e:
        return;
    }

    public static final void safeResumeWithException(CancellableContinuation p0, Throwable p1) {
        p0.getClass();
        p1.getClass();
        p0.isActive();
        if (if-eqz(CancellableContinuation.isActive(..))) goto L_15;
        b.a(p1);
        p0.resumeWith(b.a(..));
      L_15:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Config
// ============================================================
package com.revenuecat.purchases.common;

public final class Config {
    public static final Config INSTANCE = null;
    public static final String frameworkVersion = "10.19.1";
    private static LogLevel logLevel;

    static <clinit>() {
        new Config();
        INSTANCE = new Config(..);
        LogUtilsKt.debugLogsEnabled(LogLevel.Companion, 0);
        logLevel = LogUtilsKt.debugLogsEnabled(..);
        return;
    }

    private Config() {
        new Object();
        return;
    }

    public final LogLevel getLogLevel() {
        return Config.logLevel;
    }

    public final void setLogLevel(LogLevel p0) {
        p0.getClass();
        logLevel = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Constants
// ============================================================
package com.revenuecat.purchases.common;

public final class Constants {
    public static final String AMAZON_STORE_MANAGEMENT_URL = "amzn://apps/library/subscriptions";
    public static final String GALAXY_STORE_MANAGEMENT_URL = "samsungapps://SubscriptionList/";
    public static final String GOOGLE_PLAY_MANAGEMENT_URL = "https://play.google.com/store/account/subscriptions";
    public static final Constants INSTANCE = null;
    public static final String SUBS_ID_BASE_PLAN_ID_SEPARATOR = ":";

    static <clinit>() {
        new Constants();
        INSTANCE = new Constants(..);
        return;
    }

    private Constants() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.CustomVariableKeyValidator
// ============================================================
package com.revenuecat.purchases.common;

public final class CustomVariableKeyValidator {
    public static final CustomVariableKeyValidator INSTANCE;

    static <clinit>() {
        new CustomVariableKeyValidator();
        INSTANCE = new CustomVariableKeyValidator(..);
        return;
    }

    private CustomVariableKeyValidator() {
        new Object();
        return;
    }

    public final boolean isValidKey(String p0) {
        p0.getClass();
        p0.length();
        if (if-lez(CharSequence.length(..))) goto L_34;
        pw5.B(p0);
        Character.isLetter(pw5.B(..));
        if (if-eqz(Character.isLetter(..))) goto L_34;
      L_15:
        p0.length();
        if (if-ge(0, CharSequence.length(..))) goto L_32;
        p0.charAt(0);
        Character.isLetter(CharSequence.charAt(..));
        if (if-nez(Character.isLetter(..))) goto L_2f;
        Character.isDigit(CharSequence.charAt(..));
        if (if-nez(Character.isDigit(..))) goto L_2f;
        if (if-ne(CharSequence.charAt(..), 95)) goto L_34;
      L_2f:
      L_32:
        return 1;
      L_34:
        return 0;
    }

    public final Map validateAndFilter(Map p0) {
        p0.getClass();
        new LinkedHashMap();
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_10:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6b;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        CustomVariableKeyValidator.INSTANCE.isValidKey(Map$Entry.getKey(..));
        if (if-nez(CustomVariableKeyValidator.isValidKey(..))) goto L_5d;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_5d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Custom variable key '");
        new StringBuilder(..).append(Map$Entry.getKey(..));
        new StringBuilder(..).append("' is invalid and will be ignored. Keys must start with a letter and contain only letters, numbers, and underscores.");
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_5d:
        if (if-eqz(CustomVariableKeyValidator.isValidKey(..))) goto L_10;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_6b:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.CustomerInfoFactory
// ============================================================
package com.revenuecat.purchases.common;

public final class CustomerInfoFactory {
    public static final CustomerInfoFactory INSTANCE;

    static <clinit>() {
        new CustomerInfoFactory();
        INSTANCE = new CustomerInfoFactory(..);
        return;
    }

    private CustomerInfoFactory() {
        new Object();
        return;
    }

    public static CustomerInfo buildCustomerInfo$default(CustomerInfoFactory p0, JSONObject p1, Date p2, VerificationResult p3, CustomerInfoOriginalSource p4, boolean p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(CustomerInfoOriginalSource.MAIN)) goto L_c;
      L_c:
        p0.buildCustomerInfo(p1, p2, p3, CustomerInfoOriginalSource.MAIN, 0);
        return CustomerInfoFactory.buildCustomerInfo(..);
    }

    private final HashMap parseDates(JSONObject p0, String p1) {
        new HashMap();
        p0.keys();
      L_9:
        JSONObject.keys(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        JSONObject.keys(..).next();
        p0.getJSONObject(Iterator.next(..));
        JSONObject.getJSONObject(..).optString("product_plan_identifier");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_29;
      L_29:
      L_2a:
        p0.getJSONObject(Iterator.next(..));
        if (if-eqz(0)) goto L_36;
        sx2.h(58, Iterator.next(..), 0);
      L_36:
        sx2.h(..).getClass();
        JSONObject.getJSONObject(..).getClass();
        JSONObjectExtensionsKt.optDate(JSONObject.getJSONObject(..), p1);
        new HashMap(..).put(sx2.h(..), JSONObjectExtensionsKt.optDate(..));
      L_44:
        return new HashMap(..);
    }

    private final Map parseExpirations(JSONObject p0) {
        CustomerInfoFactory.parseDates(p0, "expires_date");
        return CustomerInfoFactory.parseDates(..);
    }

    private final Map parsePurchaseDates(JSONObject p0) {
        CustomerInfoFactory.parseDates(p0, "purchase_date");
        return CustomerInfoFactory.parseDates(..);
    }

    public final CustomerInfo buildCustomerInfo(HTTPResult p0) {
        p0.getClass();
        p0.isLoadShedderResponse();
        if (if-ne(HTTPResult.isLoadShedderResponse(..), 1)) goto L_e;
      L_c:
      L_e:
      L_11:
        p0.getBody();
        p0.getRequestDate();
        p0.getVerificationResult();
        CustomerInfoFactory.buildCustomerInfo(HTTPResult.getBody(..), HTTPResult.getRequestDate(..), HTTPResult.getVerificationResult(..), CustomerInfoOriginalSource.LOAD_SHEDDER, 0);
        return CustomerInfoFactory.buildCustomerInfo(..);
    }

    public final CustomerInfo buildCustomerInfo(JSONObject p0, Date p1, VerificationResult p2, CustomerInfoOriginalSource p3, boolean p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p0.getJSONObject("subscriber");
        JSONObject.getJSONObject(..).getJSONObject("non_subscriptions");
        new JSONObject();
        JSONObject.getJSONObject(..).keys();
        JSONObject.keys(..).getClass();
      L_23:
        JSONObject.keys(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        JSONObject.keys(..).next();
        JSONObject.getJSONObject(..).getJSONArray(Iterator.next(..));
        JSONObject.getJSONArray(..).length();
        if (if-lez(JSONArray.length(..))) goto L_23;
        JSONObject.getJSONArray(..).getJSONObject(JSONArray.length(..));
        new JSONObject(..).put(Iterator.next(..), JSONArray.getJSONObject(..));
      L_43:
        JSONObject.getJSONObject(..).getJSONObject("subscriptions");
        JSONObject.getJSONObject(..).getClass();
        CustomerInfoFactory.parseExpirations(JSONObject.getJSONObject(..));
        CustomerInfoFactory.parsePurchaseDates(JSONObject.getJSONObject(..));
        CustomerInfoFactory.parsePurchaseDates(new JSONObject(..));
        c.j(CustomerInfoFactory.parsePurchaseDates(..), CustomerInfoFactory.parsePurchaseDates(..));
        JSONObject.getJSONObject(..).optJSONObject("entitlements");
        if (if-nez(p1)) goto L_6f;
        p0.getString("request_date");
        Iso8601Utils.parse(JSONObject.getString(..));
      L_6f:
      L_70:
        JSONObject.getJSONObject(..).getString("first_seen");
        Iso8601Utils.parse(JSONObject.getString(..));
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_88;
        p1.getClass();
        EntitlementInfoFactoriesKt.buildEntitlementInfos(JSONObject.optJSONObject(..), JSONObject.getJSONObject(..), new JSONObject(..), p1, p2);
        if (if-nez(EntitlementInfoFactoriesKt.buildEntitlementInfos(..))) goto L_86;
      L_86:
      L_88:
        Collections.EMPTY_MAP.getClass();
        new EntitlementInfos(Collections.EMPTY_MAP, EntitlementInfoFactoriesKt.buildEntitlementInfos(..));
      L_93:
        JSONObjectExtensionsKt.optNullableString(JSONObject.getJSONObject(..), "management_url");
        JSONObjectExtensionsKt.optNullableString(JSONObject.getJSONObject(..), "original_purchase_date");
        if (if-eqz(JSONObjectExtensionsKt.optNullableString(..))) goto L_ab;
        Iso8601Utils.parse(JSONObjectExtensionsKt.optNullableString(..));
        if (if-nez(Iso8601Utils.parse(..))) goto L_a9;
      L_a9:
      L_ab:
      L_ac:
        p0.optInt("schema_version", 3);
        JSONObject.getJSONObject(..).optString("original_app_user_id");
        if (if-eqz(JSONObjectExtensionsKt.optNullableString(..))) goto L_bf;
        Uri.parse(JSONObjectExtensionsKt.optNullableString(..));
      L_bf:
        p1.getClass();
        Iso8601Utils.parse(..).getClass();
        JSONObject.optString(..).getClass();
        new CustomerInfo(EntitlementInfoFactoriesKt.buildEntitlementInfos(..), CustomerInfoFactory.parseExpirations(..), c.j(..), p1, JSONObject.optInt(..), Iso8601Utils.parse(..), JSONObject.optString(..), Uri.parse(..), 0, p0, p3, p4);
        return new CustomerInfo(..);
    }

    public final Map parseSubscriptionInfos(JSONObject p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new LinkedHashMap();
        p0.getJSONObject("subscriptions");
        JSONObject.getJSONObject(..).keys();
        JSONObject.keys(..).getClass();
      L_1a:
        JSONObject.keys(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_75;
        JSONObject.keys(..).next();
        JSONObject.getJSONObject(..).getJSONObject(Iterator.next(..));
        JsonProvider.Companion.getDefaultJson();
        JSONObject.getJSONObject(..).toString();
        JSONObject.toString(..).getClass();
        Object.getClass();
        SubscriptionInfoResponse.Companion.serializer();
        xu2.b(JSONObject.toString(..), SubscriptionInfoResponse$Companion.serializer(..));
        Iterator.next(..).getClass();
        new SubscriptionInfo(Iterator.next(..), p1, xu2.b(..), 0, 8, 0);
        new LinkedHashMap(..).put(Iterator.next(..), new SubscriptionInfo(..));
      L_62:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Error deserializing subscription information. The input is not a SubscriptionInfo", JSONObject.keys(..));
      L_6c:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Error deserializing subscription information", JSONObject.keys(..));
      L_75:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.DateProvider
// ============================================================
package com.revenuecat.purchases.common;

public abstract class DateProvider {
    public abstract Date getNow() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.DefaultDateProvider
// ============================================================
package com.revenuecat.purchases.common;

public final class DefaultDateProvider {
    public DefaultDateProvider() {
        new Object();
        return;
    }

    public Date getNow() {
        new Date();
        return new Date(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.DefaultLocaleProvider
// ============================================================
package com.revenuecat.purchases.common;

public final class DefaultLocaleProvider {
    private String preferredLocaleOverride;

    public DefaultLocaleProvider() {
        new Object();
        return;
    }

    public String getCurrentLocalesLanguageTags() {
        if (if-eqz(preferredLocaleOverride)) goto L_21;
        yh3.c();
        a.toLanguageTags();
        LocaleList.toLanguageTags(..).getClass();
        LocaleList.toLanguageTags(..).length();
        if (if-nez(String.length(..))) goto L_1a;
        return preferredLocaleOverride;
      L_1a:
        sx2.h(44, preferredLocaleOverride, LocaleList.toLanguageTags(..));
        return sx2.h(..);
      L_21:
        yh3.c();
        a.toLanguageTags();
        LocaleList.toLanguageTags(..).getClass();
        return LocaleList.toLanguageTags(..);
    }

    public final void setPreferredLocaleOverride(String p0) {
        preferredLocaleOverride = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.DefaultLogHandler
// ============================================================
package com.revenuecat.purchases.common;

final class DefaultLogHandler {
    public DefaultLogHandler() {
        new Object();
        return;
    }

    public void d(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void e(String p0, String p1, Throwable p2) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(p2)) goto L_c;
        j0.e(p0, p1, p2);
        return;
      L_c:
        j0.d(p0, p1);
        return;
    }

    public void i(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void v(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public void w(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        j0.o(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Delay
// ============================================================
package com.revenuecat.purchases.common;

public final class Delay extends Enum {
    private static final Delay[] $VALUES;
    public static final Delay$Companion Companion;
    public static final Delay DEFAULT;
    public static final Delay LONG;
    public static final Delay NONE;
    private final long maxDelay;
    private final long minDelay;

    private static final Delay[] $values() {
        return v0;
    }

    static <clinit>() {
        dd0.k0(0, DurationUnit.i);
        dd0.k0(0, DurationUnit.i);
        new Delay("NONE", 0, dd0.k0(..), v4, dd0.k0(..), v6);
        NONE = new Delay(..);
        dd0.k0(0, DurationUnit.i);
        DispatcherConstants.INSTANCE.getJitterDelay-UwyO8pc();
        new Delay("DEFAULT", 1, dd0.k0(..), v13, DispatcherConstants.getJitterDelay-UwyO8pc(..), v15);
        DEFAULT = new Delay(..);
        DispatcherConstants.INSTANCE.getJitterDelay-UwyO8pc();
        DispatcherConstants.INSTANCE.getJitterLongDelay-UwyO8pc();
        new Delay("LONG", 2, DispatcherConstants.getJitterDelay-UwyO8pc(..), dd0.k0(..), DispatcherConstants.getJitterLongDelay-UwyO8pc(..), DurationUnit.i);
        LONG = new Delay(..);
        Delay.$values();
        $VALUES = Delay.$values(..);
        new Delay$Companion(0);
        Companion = new Delay$Companion(..);
        return;
    }

    private Delay(String p0, int p1, long p2, long p3) {
        new Enum(p0, p1);
        minDelay = p2;
        maxDelay = p3;
        return;
    }

    public static Delay valueOf(String p0) {
        Enum.valueOf(Delay.class, p0);
        return Enum.valueOf(..);
    }

    public static Delay[] values() {
        Delay.$VALUES.clone();
        return Object.clone(..);
    }

    public final long getMaxDelay-UwyO8pc() {
        return maxDelay;
    }

    public final long getMinDelay-UwyO8pc() {
        return minDelay;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Dispatcher
// ============================================================
package com.revenuecat.purchases.common;

public class Dispatcher {
    private static final Dispatcher$Companion Companion = null;
    public static final double INTEGRATION_TEST_DELAY_PERCENTAGE = 0.01;
    private final ExecutorService executorService;
    private final Handler mainHandler;
    private final boolean runningIntegrationTests;

    static <clinit>() {
        new Dispatcher$Companion(0);
        Companion = new Dispatcher$Companion(..);
        return;
    }

    public Dispatcher(ExecutorService p0, Handler p1, boolean p2) {
        p0.getClass();
        new Object();
        executorService = p0;
        mainHandler = p1;
        runningIntegrationTests = p2;
        return;
    }

    public Dispatcher(ExecutorService p0, Handler p1, boolean p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_d;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
      L_d:
        if (if-eqz(p3)) goto L_12;
      L_12:
        new Dispatcher(p0, new Handler(..), 0);
        return;
    }

    public static void a(Runnable p0, Dispatcher p1) {
        Dispatcher.enqueue$lambda$3$lambda$2(p0, p1);
        return;
    }

    public static void b(Throwable p0) {
        Dispatcher.enqueue$lambda$3$lambda$2$lambda$1(p0);
        return;
    }

    public static void enqueue$default(Dispatcher p0, Runnable p1, Delay p2, int p3, Object p4) {
        if (if-nez(p4)) goto L_c;
        if (if-eqz(p3)) goto L_8;
      L_8:
        p0.enqueue(p1, Delay.NONE);
        return;
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: enqueue");
        return;
    }

    private static final void enqueue$lambda$3$lambda$2(Runnable p0, Dispatcher p1) {
        p0.run();
        return;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Exception running command: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        if (if-eqz(mainHandler)) goto L_2f;
        new j20(1);
        e = p0;
        VarHandle.storeStoreFence();
        mainHandler.post(new j20(..));
      L_2f:
        return;
    }

    private static final void enqueue$lambda$3$lambda$2$lambda$1(Throwable p0) {
        throw p0;
    }

    public void close() {
        executorService.shutdownNow();
        return;
        throw executorService;
    }

    public void enqueue(Runnable p0, Delay p1) {
        p0.getClass();
        p1.getClass();
        executorService.isShutdown();
        if (if-nez(ExecutorService.isShutdown(..))) goto L_6f;
        new st4(19);
        i = p0;
        e = this;
        VarHandle.storeStoreFence();
        if (if-eq(p1, Delay.NONE)) goto L_6a;
        if (if-eqz(executorService)) goto L_6a;
        p1.getMinDelay-UwyO8pc();
        xh1.e(Delay.getMinDelay-UwyO8pc(..), v3);
        p1.getMaxDelay-UwyO8pc();
        xh1.e(Delay.getMaxDelay-UwyO8pc(..), v5);
        new tj3(xh1.e(..), v3, xh1.e(..), v5);
        Random.d.getClass();
        lb4.z(Random.d, new tj3(..));
        if (if-eqz(runningIntegrationTests)) goto L_53;
      L_53:
        executorService.schedule(new st4(..), lb4.z(..), Random.d, TimeUnit.MILLISECONDS);
        executorService.getMessage();
        new NoSuchElementException(Throwable.getMessage(..));
        throw new NoSuchElementException(..);
      L_6a:
        executorService.submit(new st4(..));
      L_6f:
        return;
      L_71:
        throw executorService;
    }

    public boolean isClosed() {
        executorService.isShutdown();
        return ExecutorService.isShutdown(..);
        throw ExecutorService.isShutdown(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.DispatcherConstants
// ============================================================
package com.revenuecat.purchases.common;

public final class DispatcherConstants {
    public static final DispatcherConstants INSTANCE;
    private static final long jitterDelay;
    private static final long jitterLongDelay;

    static <clinit>() {
        new DispatcherConstants();
        INSTANCE = new DispatcherConstants(..);
        dd0.l0(5000L, v2, DurationUnit.i);
        jitterDelay = dd0.l0(..);
        dd0.l0(10000L, v2, DurationUnit.i);
        jitterLongDelay = dd0.l0(..);
        return;
    }

    private DispatcherConstants() {
        new Object();
        return;
    }

    public final long getJitterDelay-UwyO8pc() {
        return DispatcherConstants.jitterDelay;
    }

    public final long getJitterLongDelay-UwyO8pc() {
        return DispatcherConstants.jitterLongDelay;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.DurationExtensionsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class DurationExtensionsKt {
    public static final long between(wh1 p0, Date p1, Date p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p2.getTime();
        p1.getTime();
        dd0.l0(Date.getTime(..), v1, DurationUnit.i);
        return dd0.l0(..);
    }

    public static final long min-QTBD994(long p0, long p1) {
        xh1.d(p0, v2, p1, v4);
        if (if-gez(xh1.d(..))) goto L_7;
        return p0;
      L_7:
        return p1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.EntitlementInfoFactoriesKt
// ============================================================
package com.revenuecat.purchases.common;

public final class EntitlementInfoFactoriesKt {
    public static final EntitlementInfo buildEntitlementInfo(JSONObject p0, String p1, JSONObject p2, Date p3, VerificationResult p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        JSONObjectExtensionsKt.optDate(p0, "expires_date");
        JSONObjectExtensionsKt.optDate(p2, "unsubscribe_detected_at");
        JSONObjectExtensionsKt.optDate(p2, "billing_issues_detected_at");
        EntitlementInfoFactoriesKt.optPeriodType(p2, "period_type");
        EntitlementInfoFactoriesKt.getStore(p2, "store");
        EntitlementInfoFactoriesKt.isDateActive(p1, JSONObjectExtensionsKt.optDate(..), p3);
        EntitlementInfoHelper.INSTANCE.getWillRenew(EntitlementInfoFactoriesKt.getStore(..), JSONObjectExtensionsKt.optDate(..), JSONObjectExtensionsKt.optDate(..), JSONObjectExtensionsKt.optDate(..), EntitlementInfoFactoriesKt.optPeriodType(..));
        JSONObjectExtensionsKt.getDate(p0, "purchase_date");
        JSONObjectExtensionsKt.getDate(p2, "original_purchase_date");
        p0.getString("product_identifier");
        JSONObject.getString(..).getClass();
        JSONObjectExtensionsKt.optNullableString(p0, "product_plan_identifier");
        p2.getBoolean("is_sandbox");
        EntitlementInfoFactoriesKt.optOwnershipType(p2, "ownership_type");
        new EntitlementInfo(p1, EntitlementInfoFactoriesKt.isDateActive(..), EntitlementInfoHelper.getWillRenew(..), EntitlementInfoFactoriesKt.optPeriodType(..), JSONObjectExtensionsKt.getDate(..), JSONObjectExtensionsKt.getDate(..), JSONObjectExtensionsKt.optDate(..), EntitlementInfoFactoriesKt.getStore(..), JSONObject.getString(..), JSONObjectExtensionsKt.optNullableString(..), JSONObject.getBoolean(..), JSONObjectExtensionsKt.optDate(..), JSONObjectExtensionsKt.optDate(..), EntitlementInfoFactoriesKt.optOwnershipType(..), p0);
        return new EntitlementInfo(..);
    }

    public static final EntitlementInfos buildEntitlementInfos(JSONObject p0, JSONObject p1, JSONObject p2, Date p3, VerificationResult p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new LinkedHashMap();
        p0.keys();
        JSONObject.keys(..).getClass();
      L_1b:
        JSONObject.keys(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6e;
        JSONObject.keys(..).next();
        p0.getJSONObject(Iterator.next(..));
        JSONObject.getJSONObject(..).optString("product_identifier");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_3b;
      L_3b:
      L_3c:
        if (if-eqz(0)) goto L_1b;
        p1.has(0);
        if (if-eqz(JSONObject.has(..))) goto L_56;
        Iterator.next(..).getClass();
        p1.getJSONObject(0);
        JSONObject.getJSONObject(..).getClass();
        EntitlementInfoFactoriesKt.buildEntitlementInfo(JSONObject.getJSONObject(..), Iterator.next(..), JSONObject.getJSONObject(..), p3, p4);
        new LinkedHashMap(..).put(Iterator.next(..), EntitlementInfoFactoriesKt.buildEntitlementInfo(..));
      L_56:
        p2.has(JSONObject.getJSONObject(..));
        if (if-eqz(JSONObject.has(..))) goto L_1b;
        Iterator.next(..).getClass();
        p2.getJSONObject(JSONObject.getJSONObject(..));
        JSONObject.getJSONObject(..).getClass();
        EntitlementInfoFactoriesKt.buildEntitlementInfo(EntitlementInfoFactoriesKt.buildEntitlementInfo(..), Iterator.next(..), JSONObject.getJSONObject(..), p3, p4);
        new LinkedHashMap(..).put(Iterator.next(..), EntitlementInfoFactoriesKt.buildEntitlementInfo(..));
      L_6e:
        new EntitlementInfos(new LinkedHashMap(..), p4);
        return new EntitlementInfos(..);
    }

    public static final Store getStore(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getString(p1);
        JSONObject.getString(..).getClass();
        Store.Companion.fromString(JSONObject.getString(..));
        return Store$Companion.fromString(..);
    }

    private static final boolean isDateActive(String p0, Date p1, Date p2) {
        DateHelper$Companion.isDateActive-SxA4cEA$default(DateHelper.Companion, p1, p2, 0L, v4, 4, 0);
        DateActive.isActive();
        if (if-nez(DateActive.isActive(..))) goto L_47;
        DateActive.getInGracePeriod();
        if (if-nez(DateActive.getInGracePeriod(..))) goto L_47;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_47;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Arrays.copyOf(v7, 3);
        String.format("Entitlement %s is no longer active (expired %s) and it's outside grace period window (last updated %s)", Arrays.copyOf(..));
        LogHandler.w(db0.g(..), String.format(..));
      L_47:
        DateActive.isActive();
        return DateActive.isActive(..);
    }

    public static final OwnershipType optOwnershipType(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.optString(p1);
        Intrinsics.c(JSONObject.optString(..), "PURCHASED");
        if (if-eqz(Intrinsics.c(..))) goto L_15;
        return OwnershipType.PURCHASED;
      L_15:
        Intrinsics.c(OwnershipType.PURCHASED, "FAMILY_SHARED");
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        return OwnershipType.FAMILY_SHARED;
      L_20:
        return OwnershipType.UNKNOWN;
    }

    public static final PeriodType optPeriodType(JSONObject p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.optString(p1);
        if (if-eqz(JSONObject.optString(..))) goto L_44;
        JSONObject.optString(..).hashCode();
        JSONObject.optString(..).equals("trial");
        if (if-nez(String.equals(..))) goto L_1d;
      L_1d:
        return PeriodType.TRIAL;
        PeriodType.TRIAL.equals("intro");
        if (if-nez(String.equals(..))) goto L_29;
      L_29:
        return PeriodType.INTRO;
        PeriodType.INTRO.equals("prepaid");
        if (if-nez(String.equals(..))) goto L_35;
      L_35:
        return PeriodType.PREPAID;
        PeriodType.PREPAID.equals("normal");
        if (if-nez(String.equals(..))) goto L_41;
      L_41:
        return PeriodType.NORMAL;
      L_44:
        return PeriodType.NORMAL;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.ErrorsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class ErrorsKt {
    private static final PurchasesError toPurchasesError(BackendErrorCode p0, String p1) {
        ErrorsKt.toPurchasesErrorCode(p0);
        new PurchasesError(ErrorsKt.toPurchasesErrorCode(..), p1);
        return new PurchasesError(..);
    }

    public static final PurchasesError toPurchasesError(HTTPResult p0) {
        p0.getClass();
        p0.getBackendErrorCode();
        p0.getBackendErrorMessage();
        if (if-nez(HTTPResult.getBackendErrorMessage(..))) goto L_f;
      L_f:
        if (if-eqz(HTTPResult.getBackendErrorCode(..))) goto L_25;
        HTTPResult.getBackendErrorCode(..).intValue();
        BackendErrorCode.Companion.valueOf(Number.intValue(..));
        if (if-eqz(BackendErrorCode$Companion.valueOf(..))) goto L_25;
        ErrorsKt.toPurchasesError(BackendErrorCode$Companion.valueOf(..), "");
        if (if-nez(ErrorsKt.toPurchasesError(..))) goto L_24;
      L_24:
        return ErrorsKt.toPurchasesError(..);
      L_25:
        new StringBuilder("Backend Code: ");
        if (if-nez(HTTPResult.getBackendErrorCode(..))) goto L_34;
      L_34:
        new StringBuilder(..).append("N/A");
        new StringBuilder(..).append(" - ");
        new StringBuilder(..).append("");
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.UnknownBackendError, StringBuilder.toString(..));
        return new PurchasesError(..);
    }

    public static final PurchasesError toPurchasesError(Exception p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(1)) goto L_19;
        p0.getLocalizedMessage();
        new PurchasesError(PurchasesErrorCode.NetworkError, Throwable.getLocalizedMessage(..));
        return new PurchasesError(..);
      L_19:
        if (if-eqz(new PurchasesError(..))) goto L_2b;
        Throwable.getLocalizedMessage(..).getLocalizedMessage();
        new PurchasesError(PurchasesErrorCode.InsufficientPermissionsError, Throwable.getLocalizedMessage(..));
        return new PurchasesError(..);
      L_2b:
        if (if-eqz(new PurchasesError(..))) goto L_3d;
        Throwable.getLocalizedMessage(..).getLocalizedMessage();
        new PurchasesError(PurchasesErrorCode.SignatureVerificationError, Throwable.getLocalizedMessage(..));
        return new PurchasesError(..);
      L_3d:
        if (if-eqz(new PurchasesError(..))) goto L_69;
        new StringBuilder("In some devices, there seems to be an error when trying to parse the error response. Original error message: ");
        Throwable.getLocalizedMessage(..).getCause();
        if (if-eqz(Throwable.getCause(..))) goto L_58;
        Throwable.getCause(..).getLocalizedMessage();
        if (if-nez(Throwable.getLocalizedMessage(..))) goto L_5e;
      L_58:
        Throwable.getLocalizedMessage(..).getLocalizedMessage();
      L_5e:
        new StringBuilder(..).append(Throwable.getLocalizedMessage(..));
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.UnknownError, StringBuilder.toString(..));
        return new PurchasesError(..);
      L_69:
        StringBuilder.toString(..).getLocalizedMessage();
        new PurchasesError(PurchasesErrorCode.UnknownError, Throwable.getLocalizedMessage(..));
        return new PurchasesError(..);
    }

    private static final PurchasesErrorCode toPurchasesErrorCode(BackendErrorCode p0) {
        p0.ordinal();
        ra0.d();
        return 0;
        return PurchasesErrorCode.PurchaseInvalidError;
        return PurchasesErrorCode.ProductAlreadyPurchasedError;
        return PurchasesErrorCode.PurchaseInvalidError;
        return PurchasesErrorCode.UnsupportedError;
        return PurchasesErrorCode.ConfigurationError;
        return PurchasesErrorCode.PaymentPendingError;
        return PurchasesErrorCode.OperationAlreadyInProgressError;
        return PurchasesErrorCode.UnexpectedBackendResponseError;
        return PurchasesErrorCode.InvalidSubscriberAttributesError;
        return PurchasesErrorCode.IneligibleError;
        return PurchasesErrorCode.StoreProblemError;
        return PurchasesErrorCode.ConfigurationError;
        return PurchasesErrorCode.StoreProblemError;
        return PurchasesErrorCode.InvalidAppUserIdError;
        return PurchasesErrorCode.PurchaseInvalidError;
        return PurchasesErrorCode.InvalidCredentialsError;
        return PurchasesErrorCode.InvalidReceiptError;
        return PurchasesErrorCode.ReceiptAlreadyInUseError;
        return PurchasesErrorCode.StoreProblemError;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.FileHelper
// ============================================================
package com.revenuecat.purchases.common;

public final class FileHelper {
    private final Context applicationContext;

    public FileHelper(Context p0) {
        p0.getClass();
        new Object();
        applicationContext = p0;
        return;
    }

    private final File getFileInFilesDir(String p0) {
        FileHelper.getFilesDir();
        new File(FileHelper.getFilesDir(..), p0);
        return new File(..);
    }

    private final File getFilesDir() {
        applicationContext.getFilesDir();
        Context.getFilesDir(..).getClass();
        return Context.getFilesDir(..);
    }

    private final void openBufferedReader(String p0, Function1 p1) {
        FileHelper.getFileInFilesDir(p0);
        new FileInputStream(FileHelper.getFileInFilesDir(..));
        a.g(new FileInputStream(..), FileHelper.getFileInFilesDir(..));
        new InputStreamReader(a.g(..));
        new BufferedReader(new InputStreamReader(..));
        p1.invoke(new BufferedReader(..));
        new BufferedReader(..).close();
        new InputStreamReader(..).close();
        a.g(..).close();
        return;
        throw p1;
        ra7.n(new BufferedReader(..), p1);
        throw v2;
      L_2f:
        throw p1;
        ra7.n(new InputStreamReader(..), p1);
        throw new BufferedReader(..);
      L_35:
        throw p1;
        ra7.n(a.g(..), p1);
        throw new InputStreamReader(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6e;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("FileHelper: file not found when trying to read: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(". Treating as empty.");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_6e:
        return;
    }

    public static void removeFirstLinesFromFile$default(FileHelper p0, String p1, int p2, Function1 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.removeFirstLinesFromFile(p1, p2, 0);
        return;
    }

    public final void appendToFile(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        FileHelper.getFileInFilesDir(p0);
        FileHelper.getFileInFilesDir(..).getParentFile();
        if (if-eqz(File.getParentFile(..))) goto L_13;
        File.getParentFile(..).mkdirs();
      L_13:
        new FileOutputStream(FileHelper.getFileInFilesDir(..), 1);
        a.i(FileHelper.getFileInFilesDir(..), new FileOutputStream(..), 1);
        p1.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        a.i(..).write(String.getBytes(..));
        a.i(..).close();
        return;
        throw String.getBytes(..);
        ra7.n(a.i(..), String.getBytes(..));
        throw p1;
    }

    public final boolean deleteFile(String p0) {
        p0.getClass();
        FileHelper.getFileInFilesDir(p0);
        FileHelper.getFileInFilesDir(..).delete();
        return File.delete(..);
    }

    public final boolean fileIsEmpty(String p0) {
        p0.getClass();
        FileHelper.getFileInFilesDir(p0);
        FileHelper.getFileInFilesDir(..).exists();
        if (if-eqz(File.exists(..))) goto L_1a;
        FileHelper.getFileInFilesDir(..).length();
        if (if-nez(File.length(..))) goto L_18;
      L_18:
        return 0;
      L_1a:
        return 1;
    }

    public final double fileSizeInKB(String p0) {
        p0.getClass();
        FileHelper.getFileInFilesDir(p0);
        FileExtensionsKt.getSizeInKB(FileHelper.getFileInFilesDir(..));
        return FileExtensionsKt.getSizeInKB(..);
    }

    public final void readFilePerLines(String p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new FileHelper$readFilePerLines$1(p1);
        FileHelper.openBufferedReader(p0, new FileHelper$readFilePerLines$1(..));
        return;
    }

    public final void removeFirstLinesFromFile(String p0, int p1, Function1 p2) {
        p0.getClass();
        new StringBuilder();
        new FileHelper$removeFirstLinesFromFile$1(p1, new StringBuilder(..));
        FileHelper.readFilePerLines(p0, new FileHelper$removeFirstLinesFromFile$1(..));
        FileHelper.deleteFile(p0);
        new StringBuilder(..).toString();
        FileHelper.appendToFile(p0, StringBuilder.toString(..));
        return;
      L_23:
        if (if-eqz(p2)) goto L_28;
        p2.invoke(this);
      L_28:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("FileHelper: error removing first lines from file: ", p0, ". Ignoring.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), this);
        throw this;
      L_36:
        if (if-eqz("FileHelper: error removing first lines from file: ")) goto L_3b;
        Function1.invoke(this);
      L_3b:
        LogWrapperKt.getCurrentLogHandler();
        db0.j("FileHelper: file not found when trying to remove first lines from file: ", db0.j(..), ". Ignoring.");
        LogHandler.e("[Purchases] - ERROR", db0.j(..), this);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.GetOfferingsErrorHandlingBehavior
// ============================================================
package com.revenuecat.purchases.common;

public final class GetOfferingsErrorHandlingBehavior extends Enum {
    private static final GetOfferingsErrorHandlingBehavior[] $VALUES;
    public static final GetOfferingsErrorHandlingBehavior SHOULD_FALLBACK_TO_CACHED_OFFERINGS;
    public static final GetOfferingsErrorHandlingBehavior SHOULD_NOT_FALLBACK;

    private static final GetOfferingsErrorHandlingBehavior[] $values() {
        return v0;
    }

    static <clinit>() {
        new GetOfferingsErrorHandlingBehavior("SHOULD_FALLBACK_TO_CACHED_OFFERINGS", 0);
        SHOULD_FALLBACK_TO_CACHED_OFFERINGS = new GetOfferingsErrorHandlingBehavior(..);
        new GetOfferingsErrorHandlingBehavior("SHOULD_NOT_FALLBACK", 1);
        SHOULD_NOT_FALLBACK = new GetOfferingsErrorHandlingBehavior(..);
        GetOfferingsErrorHandlingBehavior.$values();
        $VALUES = GetOfferingsErrorHandlingBehavior.$values(..);
        return;
    }

    private GetOfferingsErrorHandlingBehavior(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GetOfferingsErrorHandlingBehavior valueOf(String p0) {
        Enum.valueOf(GetOfferingsErrorHandlingBehavior.class, p0);
        return Enum.valueOf(..);
    }

    public static GetOfferingsErrorHandlingBehavior[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.GetRemoteConfigErrorHandlingBehavior
// ============================================================
package com.revenuecat.purchases.common;

public final class GetRemoteConfigErrorHandlingBehavior extends Enum {
    private static final GetRemoteConfigErrorHandlingBehavior[] $VALUES;
    public static final GetRemoteConfigErrorHandlingBehavior SHOULD_DISABLE;
    public static final GetRemoteConfigErrorHandlingBehavior SHOULD_RETRY;

    private static final GetRemoteConfigErrorHandlingBehavior[] $values() {
        return v0;
    }

    static <clinit>() {
        new GetRemoteConfigErrorHandlingBehavior("SHOULD_RETRY", 0);
        SHOULD_RETRY = new GetRemoteConfigErrorHandlingBehavior(..);
        new GetRemoteConfigErrorHandlingBehavior("SHOULD_DISABLE", 1);
        SHOULD_DISABLE = new GetRemoteConfigErrorHandlingBehavior(..);
        GetRemoteConfigErrorHandlingBehavior.$values();
        $VALUES = GetRemoteConfigErrorHandlingBehavior.$values(..);
        return;
    }

    private GetRemoteConfigErrorHandlingBehavior(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GetRemoteConfigErrorHandlingBehavior valueOf(String p0) {
        Enum.valueOf(GetRemoteConfigErrorHandlingBehavior.class, p0);
        return Enum.valueOf(..);
    }

    public static GetRemoteConfigErrorHandlingBehavior[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.GoogleOfferingParser
// ============================================================
package com.revenuecat.purchases.common;

public final class GoogleOfferingParser extends OfferingParser {
    public GoogleOfferingParser() {
        new GoogleOfferingParser(0, 1, 0);
        return;
    }

    public GoogleOfferingParser(Function0 p0) {
        p0.getClass();
        new OfferingParser(p0);
        return;
    }

    public GoogleOfferingParser(Function0 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new GoogleOfferingParser(GoogleOfferingParser$1.INSTANCE);
        return;
    }

    public StoreProduct findMatchingProduct(Map p0, JSONObject p1) {
        p0.getClass();
        p1.getClass();
        p1.getString("platform_product_identifier");
        p1.optString("platform_product_plan_identifier");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_1d;
      L_1d:
      L_1e:
        p0.get(JSONObject.getString(..));
        if (if-nez(0)) goto L_4e;
        if (if-eqz(Map.get(..))) goto L_30;
        Map.get(..).size();
        if (if-ne(List.size(..), 1)) goto L_30;
      L_30:
      L_31:
        if (if-eqz(0)) goto L_4d;
        0.get(0);
        List.get(..).getType();
        if (if-ne(StoreProduct.getType(..), ProductType.INAPP)) goto L_43;
      L_43:
      L_44:
        if (if-eqz(0)) goto L_4d;
        CollectionsKt.firstOrNull(0);
        return CollectionsKt.firstOrNull(..);
      L_4d:
        return 0;
      L_4e:
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_7c;
        CollectionsKt.firstOrNull(..).iterator();
      L_54:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7a;
        Iterable.iterator(..).next();
        Iterator.next(..).getSubscriptionOptions();
        if (if-eqz(StoreProduct.getSubscriptionOptions(..))) goto L_72;
        SubscriptionOptions.getBasePlan();
        if (if-eqz(SubscriptionOptions.getBasePlan(..))) goto L_72;
        SubscriptionOptions.getBasePlan(..).getId();
      L_72:
      L_73:
        Intrinsics.c(0, ProductType.INAPP);
        if (if-eqz(Intrinsics.c(..))) goto L_54;
      L_7a:
      L_7c:
        return Iterator.next(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.GooglePlatformProductId
// ============================================================
package com.revenuecat.purchases.common;

final class GooglePlatformProductId extends PlatformProductId {
    private final String basePlanId;
    private final String offerId;
    private final String productId;

    public GooglePlatformProductId(String p0, String p1, String p2) {
        p0.getClass();
        new PlatformProductId(p0);
        productId = p0;
        basePlanId = p1;
        offerId = p2;
        return;
    }

    public GooglePlatformProductId(String p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_b;
      L_b:
        new GooglePlatformProductId(p0, 0, 0);
        return;
    }

    public Map getAsMap() {
        GooglePlatformProductId.getProductId();
        new Pair("product_id", GooglePlatformProductId.getProductId(..));
        new Pair("base_plan_id", basePlanId);
        new Pair("offer_id", offerId);
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final String getBasePlanId() {
        return basePlanId;
    }

    public final String getOfferId() {
        return offerId;
    }

    public String getProductId() {
        return productId;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient {
    public static final HTTPClient$Companion Companion = null;
    public static final int MAX_API_SOURCE_ATTEMPTS = 5;
    public static final int NO_STATUS_CODE = 0xFFFFFFFF;
    public static final String RC_FORMAT_ACCEPT = "application/x-rc-format";
    public static final String RC_FORMAT_ACCEPT_ENCODING = "gzip";
    public static final String RC_FORMAT_ACCEPT_ENCODING_HEADER = "Accept-RC-Element-Encoding";
    private final APISourceFailover apiSourceFailover;
    private final AppConfig appConfig;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final ETagManager eTagManager;
    private final boolean enableExtraRequestLogging;
    private final ForceServerErrorStrategy forceServerErrorStrategy;
    private final LocaleProvider localeProvider;
    private final MapConverter mapConverter;
    private final RequestResponseListener requestResponseListener;
    private final SigningManager signingManager;
    private final StorefrontProvider storefrontProvider;
    private final HTTPTimeoutManager timeoutManager;

    static <clinit>() {
        new HTTPClient$Companion(0);
        Companion = new HTTPClient$Companion(..);
        return;
    }

    public HTTPClient(AppConfig p0, ETagManager p1, DiagnosticsTracker p2, SigningManager p3, StorefrontProvider p4, APISourceFailover p5, DateProvider p6, MapConverter p7, LocaleProvider p8, ForceServerErrorStrategy p9, RequestResponseListener p10, HTTPTimeoutManager p11) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p11.getClass();
        new Object();
        appConfig = p0;
        eTagManager = p1;
        diagnosticsTrackerIfEnabled = p2;
        signingManager = p3;
        storefrontProvider = p4;
        apiSourceFailover = p5;
        dateProvider = p6;
        mapConverter = p7;
        localeProvider = p8;
        forceServerErrorStrategy = p9;
        requestResponseListener = p10;
        timeoutManager = p11;
        enableExtraRequestLogging = 0;
        return;
    }

    public HTTPClient(AppConfig p0, ETagManager p1, DiagnosticsTracker p2, SigningManager p3, StorefrontProvider p4, APISourceFailover p5, DateProvider p6, MapConverter p7, LocaleProvider p8, ForceServerErrorStrategy p9, RequestResponseListener p10, HTTPTimeoutManager p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_d;
        new DefaultDateProvider();
      L_d:
      L_f:
        if (if-eqz(new DefaultDateProvider(..))) goto L_1a;
        new MapConverter();
      L_1a:
      L_1c:
        if (if-eqz(new MapConverter(..))) goto L_23;
      L_23:
      L_25:
        if (if-eqz(new MapConverter(..))) goto L_2b;
      L_2b:
      L_2d:
        if (if-eqz(p12)) goto L_47;
        new HTTPTimeoutManager(p0, p6);
      L_39:
      L_47:
      L_4c:
        new HTTPClient(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    private final BufferedWriter buffer(OutputStream p0) {
        new OutputStreamWriter(p0);
        new BufferedWriter(new OutputStreamWriter(..));
        return new BufferedWriter(..);
    }

    private final String describeForLogging(byte[] p0, Endpoint p1, int p2) {
        p1.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_1d;
        RCHTTPStatusCodes.INSTANCE.isSuccessful(p2);
        if (if-eqz(RCHTTPStatusCodes.isSuccessful(..))) goto L_1d;
        new StringBuilder("<rc-format: ");
        db0.m(new StringBuilder(..), p0, " bytes>");
        return db0.m(..);
      L_1d:
        new String(p0, Charsets.UTF_8);
        return new String(..);
    }

    private final HttpURLConnection getConnection(HTTPRequest p0, long p1) {
        p0.getFullURL();
        HTTPRequest.getFullURL(..).openConnection();
        URL.openConnection(..).getClass();
        URL.openConnection(..).setConnectTimeout(p1);
        p0.getHeaders();
        HTTPRequest.getHeaders(..).entrySet();
        Map.entrySet(..).iterator();
      L_1d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        URL.openConnection(..).addRequestProperty(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_39:
        p0.getBody();
        if (if-eqz(HTTPRequest.getBody(..))) goto L_5d;
        URL.openConnection(..).setDoOutput(1);
        URL.openConnection(..).setRequestMethod("POST");
        URL.openConnection(..).getOutputStream();
        URLConnection.getOutputStream(..).getClass();
        HTTPClient.buffer(URLConnection.getOutputStream(..));
        HTTPRequest.getBody(..).toString();
        JSONObject.toString(..).getClass();
        HTTPClient.writeFully(HTTPClient.buffer(..), JSONObject.toString(..));
      L_5d:
        return URL.openConnection(..);
    }

    private final String getETagHeader(URLConnection p0) {
        p0.getHeaderField("X-RevenueCat-ETag");
        return URLConnection.getHeaderField(..);
    }

    private final Map getHeaders(Map p0, URL p1, boolean p2, String p3, boolean p4, String p5, Endpoint p6) {
        new Pair("Content-Type", "application/json");
        p6.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_15;
      L_15:
      L_16:
        new Pair("Accept", 0);
        p6.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_27;
      L_27:
      L_29:
        new Pair("Accept-RC-Element-Encoding", 0);
        appConfig.getStore();
        StorePlatformKt.getPlatformName(AppConfig.getStore(..));
        new Pair("X-Platform", StorePlatformKt.getPlatformName(..));
        appConfig.getPlatformInfo();
        AppConfig.getPlatformInfo(..).getFlavor();
        new Pair("X-Platform-Flavor", PlatformInfo.getFlavor(..));
        appConfig.getPlatformInfo();
        AppConfig.getPlatformInfo(..).getVersion();
        new Pair("X-Platform-Flavor-Version", PlatformInfo.getVersion(..));
        String.valueOf(Build$VERSION.SDK_INT);
        new Pair("X-Platform-Version", String.valueOf(..));
        new Pair("X-Platform-Device", Build.MODEL);
        new Pair("X-Platform-Brand", Build.BRAND);
        new Pair("X-Version", "10.19.1");
        localeProvider.getCurrentLocalesLanguageTags();
        d.q(LocaleProvider.getCurrentLocalesLanguageTags(..), 45, 95);
        new Pair("X-Preferred-Locales", d.q(..));
        appConfig.getLanguageTag();
        new Pair("X-Client-Locale", AppConfig.getLanguageTag(..));
        appConfig.getVersionName();
        new Pair("X-Client-Version", AppConfig.getVersionName(..));
        appConfig.getPackageName();
        new Pair("X-Client-Bundle-ID", AppConfig.getPackageName(..));
        appConfig.getFinishTransactions();
        if (if-eqz(AppConfig.getFinishTransactions(..))) goto L_e3;
      L_e1:
      L_e3:
      L_e7:
        new Pair("X-Observer-Mode-Enabled", new Pair(..));
        new Pair("X-Nonce", p3);
        new Pair("X-Post-Params-Hash", p5);
        appConfig.getCustomEntitlementComputation();
        if (if-eqz(AppConfig.getCustomEntitlementComputation(..))) goto L_111;
      L_111:
      L_112:
        new Pair("X-Custom-Entitlements-Computation", 0);
        appConfig.getUiPreviewMode();
        if (if-eqz(AppConfig.getUiPreviewMode(..))) goto L_126;
      L_126:
      L_127:
        new Pair("X-UI-Preview-Mode", 0);
        storefrontProvider.getStorefront();
        new Pair("X-Storefront", StorefrontProvider.getStorefront(..));
        appConfig.isDebugBuild();
        String.valueOf(AppConfig.isDebugBuild(..));
        new Pair("X-Is-Debug-Build", String.valueOf(..));
        s43.A.toString();
        new Pair("X-Kotlin-Version", s43.toString(..));
        appConfig.isAppBackgrounded();
        String.valueOf(AppConfig.isAppBackgrounded(..));
        new Pair("X-Is-Backgrounded", String.valueOf(..));
        new Pair("X-Billing-Client-Sdk-Version", "8.3.0");
        c.f(Pair.<init>(..));
        c.j(c.f(..), p0);
        p6.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_1ae;
        c.c();
      L_1ae:
        p1.toString();
        URL.toString(..).getClass();
        eTagManager.getETagHeaders$purchases_defaultsRelease(URL.toString(..), p4, p2);
      L_1bf:
        c.j(c.j(..), ETagManager.getETagHeaders$purchases_defaultsRelease(..));
        MapExtensionsKt.filterNotNullValues(c.j(..));
        return MapExtensionsKt.filterNotNullValues(..);
    }

    private final boolean getLoadShedderHeader(URLConnection p0) {
        p0.getHeaderField("x-revenuecat-fortress");
        if (if-eqz(URLConnection.getHeaderField(..))) goto L_12;
        URLConnection.getHeaderField(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
      L_12:
      L_13:
        Intrinsics.c(0, "true");
        return Intrinsics.c(..);
    }

    private final Date getRequestDateHeader(URLConnection p0) {
        HTTPClient.getRequestTimeHeader(p0);
        if (if-eqz(HTTPClient.getRequestTimeHeader(..))) goto L_16;
        StringsKt.g0(HTTPClient.getRequestTimeHeader(..));
        if (if-eqz(StringsKt.g0(..))) goto L_16;
        StringsKt.g0(..).longValue();
        new Date(Number.longValue(..), p0);
        return new Date(..);
      L_16:
        return 0;
    }

    private final String getRequestTimeHeader(URLConnection p0) {
        p0.getHeaderField("X-RevenueCat-Request-Time");
        if (if-eqz(URLConnection.getHeaderField(..))) goto L_10;
        StringsKt.N(URLConnection.getHeaderField(..));
        if (if-nez(StringsKt.N(..))) goto L_10;
        return URLConnection.getHeaderField(..);
      L_10:
        return 0;
    }

    private final HTTPClient$AttemptOutcome performAttempt(URL p0, boolean p1, boolean p2, boolean p3, Endpoint p4, Map p5, List p6, Map p7, boolean p8) {
        dateProvider.getNow();
        new Object();
        new HTTPClient$performAttempt$1(new Object(..));
        HTTPClient.performCall(p0, p1, p4, p5, p6, p7, p8, new HTTPClient$performAttempt$1(..));
        if (if-eqz(p2)) goto L_41;
        if (if-eqz(d)) goto L_41;
        d.intValue();
        RCHTTPStatusCodes.INSTANCE.isSuccessful(Number.intValue(..));
        if (if-ne(RCHTTPStatusCodes.isSuccessful(..), 1)) goto L_41;
      L_41:
        p0.getHost();
        timeoutManager.recordRequestResult(URL.getHost(..), HTTPTimeoutManager$RequestResult.SUCCESS_ON_MAIN_BACKEND);
        HTTPClient.trackHttpRequestPerformedIfNeeded(p0, p4, DateProvider.getNow(..), 1, HTTPClient.performCall(..), p8, 0);
      L_5d:
        if (if-eqz(timeoutManager)) goto L_6c;
        if (if-eqz(p2)) goto L_6c;
      L_6c:
      L_6d:
        appConfig.getUsesRemoteConfigAPISources();
        if (if-nez(AppConfig.getUsesRemoteConfigAPISources(..))) goto L_77;
        if (if-eqz(p3)) goto L_78;
      L_77:
      L_78:
        if (if-eqz(0)) goto L_81;
        if (if-eqz(1)) goto L_81;
      L_81:
        if (if-eqz(p2)) goto L_97;
        if (if-eqz(d)) goto L_97;
        d.intValue();
        RCHTTPStatusCodes.INSTANCE.isSuccessful(Number.intValue(..));
        if (if-ne(RCHTTPStatusCodes.isSuccessful(..), 1)) goto L_97;
      L_97:
        p0.getHost();
        timeoutManager.recordRequestResult(URL.getHost(..), HTTPTimeoutManager$RequestResult.SUCCESS_ON_MAIN_BACKEND);
        HTTPClient.trackHttpRequestPerformedIfNeeded(p0, p4, DateProvider.getNow(..), 0, HTTPClient.performCall(..), p8, timeoutManager);
      L_ab:
        if (if-eqz(timeoutManager)) goto L_b3;
        new HTTPClient$AttemptOutcome$Failed(timeoutManager);
      L_b3:
        new HTTPClient$AttemptOutcome$Completed(HTTPClient.performCall(..));
      L_b8:
        return new HTTPClient$AttemptOutcome$Completed(..);
      L_b9:
        if (if-eqz(p2)) goto L_cf;
        if (if-eqz(d)) goto L_cf;
        d.intValue();
        RCHTTPStatusCodes.INSTANCE.isSuccessful(Number.intValue(..));
        if (if-ne(RCHTTPStatusCodes.isSuccessful(..), 1)) goto L_cf;
      L_cf:
        p0.getHost();
        timeoutManager.recordRequestResult(URL.getHost(..), HTTPTimeoutManager$RequestResult.SUCCESS_ON_MAIN_BACKEND);
        HTTPClient.trackHttpRequestPerformedIfNeeded(p0, p4, DateProvider.getNow(..), 0, HTTPClient.performCall(..), p8, timeoutManager);
        throw new HTTPClient$AttemptOutcome$Completed(..);
    }

    private final HTTPResult performCall(URL p0, boolean p1, Endpoint p2, Map p3, List p4, Map p5, boolean p6, Function1 p7) {
        if (if-eqz(p3)) goto L_1d;
        mapConverter.convertToJSON$purchases_defaultsRelease(p3);
      L_1d:
      L_1e:
        p2.getPath(p1);
        signingManager.shouldVerifyEndpoint(p2);
        if (if-eqz(SigningManager.shouldVerifyEndpoint(..))) goto L_33;
        p2.getNeedsNonceToPerformSigning();
        if (if-eqz(Endpoint.getNeedsNonceToPerformSigning(..))) goto L_33;
      L_33:
      L_34:
        appConfig.getRunningTests();
        if (if-eqz(AppConfig.getRunningTests(..))) goto L_7a;
        if (if-eqz(forceServerErrorStrategy)) goto L_7a;
        forceServerErrorStrategy.fakeResponseWithoutPerformingRequest(p0, p2);
        if (if-eqz(ForceServerErrorStrategy.fakeResponseWithoutPerformingRequest(..))) goto L_7a;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_79;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("Faking response for request to ");
        Endpoint.getPath$default(p2, 0, 1, 0);
        new StringBuilder(..).append(Endpoint.getPath$default(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_79:
        return ForceServerErrorStrategy.fakeResponseWithoutPerformingRequest(..);
      L_7a:
        new URL(db0.g(..), Endpoint.getPath(..));
        appConfig.getRunningTests();
        if (if-eqz(AppConfig.getRunningTests(..))) goto L_dc;
        if (if-eqz(forceServerErrorStrategy)) goto L_dc;
        forceServerErrorStrategy.shouldForceServerError(db0.g(..), p2);
        if (if-ne(ForceServerErrorStrategy.shouldForceServerError(..), 1)) goto L_dc;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_d0;
        new StringBuilder(StringBuilder.toString(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("Forcing server error for request to ");
        new URL(db0.g(..), Endpoint.getPath(..));
        new StringBuilder(..).append(new URL(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), StringBuilder.toString(..));
      L_d0:
        forceServerErrorStrategy.getServerErrorURL();
        new URL(ForceServerErrorStrategy.getServerErrorURL(..));
      L_dc:
        if (if-eqz(forceServerErrorStrategy)) goto L_e8;
        forceServerErrorStrategy.modifyRequestURL(new URL(..), p2);
        if (if-nez(ForceServerErrorStrategy.modifyRequestURL(..))) goto L_e7;
      L_e7:
      L_e8:
        if (if-eqz(0)) goto L_f2;
        signingManager.createRandomNonce();
      L_f2:
      L_f4:
        if (if-eqz(Endpoint.getPath$default(..))) goto L_10d;
        if (if-eqz(SigningManager.shouldVerifyEndpoint(..))) goto L_fa;
      L_fa:
      L_fc:
        if (if-eqz(0)) goto L_10d;
        signingManager.getPostParamsForSigningHeaderIfNeeded(p2, Endpoint.getPath$default(..));
      L_107:
      L_10d:
      L_111:
        HTTPClient.getHeaders(p5, SigningManager.getPostParamsForSigningHeaderIfNeeded(..), p6, 0, SigningManager.shouldVerifyEndpoint(..), 0, p2);
        new HTTPRequest(SigningManager.getPostParamsForSigningHeaderIfNeeded(..), HTTPClient.getHeaders(..), 0);
        if (if-eqz(enableExtraRequestLogging)) goto L_157;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_159;
        new StringBuilder(StringBuilder.toString(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("HTTP request:\\n ");
        HTTPClient.toCurlRequest(new HTTPRequest(..));
        new StringBuilder(..).append(HTTPClient.toCurlRequest(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), StringBuilder.toString(..));
      L_157:
      L_159:
        db0.g(..).getHost();
        if (if-nez(p1)) goto L_16b;
        p2.getTargetsFallbackHost();
        if (if-eqz(Endpoint.getTargetsFallbackHost(..))) goto L_168;
      L_168:
      L_16b:
      L_16d:
        p2.getSupportsFallbackBaseURLs();
        if (if-eqz(Endpoint.getSupportsFallbackBaseURLs(..))) goto L_182;
        appConfig.getFallbackBaseURLs();
        AppConfig.getFallbackBaseURLs(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_182;
      L_182:
      L_184:
        appConfig.getHasProxyURL();
        appConfig.getUsesRemoteConfigAPISources();
        timeoutManager.getTimeoutForRequest(URL.getHost(..), 1, 0, AppConfig.getHasProxyURL(..), AppConfig.getUsesRemoteConfigAPISources(..));
        HTTPClient.getConnection(new HTTPRequest(..), HTTPTimeoutManager.getTimeoutForRequest(..), 0);
        HTTPClient.getInputStream$purchases_defaultsRelease(HTTPClient.getConnection(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e3;
        new StringBuilder(StringBuilder.toString(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        HTTPClient.getConnection(..).getRequestMethod();
        Arrays.copyOf(v6, 2);
        String.format("API request started: %s %s", Arrays.copyOf(..));
        LogHandler.d(StringBuilder.toString(..), String.format(..));
      L_1e3:
      L_1e9:
        HTTPClient.getConnection(..).getResponseCode();
        if (if-eqz(HTTPClient.getInputStream$purchases_defaultsRelease(..))) goto L_1f4;
        HTTPClient.readBytesFully(HTTPClient.getInputStream$purchases_defaultsRelease(..));
      L_1f4:
      L_1f6:
        if (if-eqz(enableExtraRequestLogging)) goto L_238;
        LogWrapperKt.getCurrentLogHandler();
        StringBuilder.toString(..).getLogLevel();
        Config.getLogLevel(..).compareTo(HTTPClient.getConnection(..));
        if (if-gtz(Enum.compareTo(..))) goto L_238;
        new StringBuilder(StringBuilder.toString(..));
        HTTPClient.getConnection(..).name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        new StringBuilder("HTTP response:\\n  status code: ");
        new StringBuilder(..).append(HttpURLConnection.getResponseCode(..));
        new StringBuilder(..).append(" \\n  body: ");
        if (if-eqz(0)) goto L_22c;
        HTTPClient.describeForLogging(0, p2, HttpURLConnection.getResponseCode(..));
      L_22c:
      L_22e:
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), StringBuilder.toString(..));
      L_238:
        if (if-eqz(HTTPClient.getInputStream$purchases_defaultsRelease(..))) goto L_23d;
        InputStream.close();
      L_23d:
        HTTPClient.getConnection(..).disconnect();
        LogWrapperKt.getCurrentLogHandler();
        StringBuilder.toString(..).getLogLevel();
        Config.getLogLevel(..).compareTo(HTTPClient.getConnection(..));
        if (if-gtz(Enum.compareTo(..))) goto L_271;
        new StringBuilder(StringBuilder.toString(..));
        db0.g(HTTPClient.getConnection(..), new StringBuilder(..));
        HTTPClient.getConnection(..).getRequestMethod();
        Integer.valueOf(HttpURLConnection.getResponseCode(..));
        Arrays.copyOf(v5, 3);
        String.format("API request completed with status: %s %s %s", Arrays.copyOf(..));
        LogHandler.d(db0.g(..), String.format(..));
      L_271:
        Integer.valueOf(HttpURLConnection.getResponseCode(..));
        p7.invoke(Integer.valueOf(..));
        if (if-nez(0)) goto L_28d;
        if (if-ne(HttpURLConnection.getResponseCode(..), 204)) goto L_287;
        p2.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_287;
      L_287:
        z92.g("HTTP Response payload is null");
        return 0;
      L_28d:
        if (if-nez(0)) goto L_292;
      L_292:
        p2.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_2a9;
        RCHTTPStatusCodes.INSTANCE.isSuccessful(HttpURLConnection.getResponseCode(..));
        if (if-eqz(RCHTTPStatusCodes.isSuccessful(..))) goto L_2a9;
        new HTTPResult$Payload$RCFormat(0);
      L_2a6:
      L_2a9:
        new String(0, Charsets.UTF_8);
        new HTTPResult$Payload$Text(new String(..));
      L_2b6:
        new HTTPResult$Payload$RCFormat(..).getText();
        appConfig.getRunningTests();
        if (if-eqz(AppConfig.getRunningTests(..))) goto L_3a6;
        if (if-eqz(requestResponseListener)) goto L_39b;
        new LinkedHashMap();
        HTTPClient.getConnection(..).getHeaderFields();
        URLConnection.getHeaderFields(..).getClass();
        URLConnection.getHeaderFields(..).entrySet();
        Map.entrySet(..).iterator();
      L_2e0:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_317;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        if (if-eqz(Map$Entry.getKey(..))) goto L_2e0;
        Map$Entry.getValue(..).getClass();
        Map$Entry.getValue(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_2e0;
        CollectionsKt.S(Map$Entry.getValue(..), ", ", 0, 0, 0, 62);
        new LinkedHashMap(..).put(Map$Entry.getKey(..), CollectionsKt.S(..));
      L_317:
        new URL("HTTP Response payload is null", Endpoint.getPath(..));
        new URL(..).toString();
        URL.toString(..).getClass();
        HTTPClient.getConnection(..).getRequestMethod();
        Object.getClass();
        HTTPClient.getHeaders(p5, new URL(..), p6, 0, String.format(..), 2, p2);
        if (if-eqz(0)) goto L_34e;
        0.toString();
      L_34b:
      L_34e:
      L_350:
        if (if-nez(HTTPResult$Payload.getText(..))) goto L_357;
      L_354:
      L_357:
      L_35a:
        requestResponseListener.onRequestResponse(URL.toString(..), HttpURLConnection.getRequestMethod(..), HTTPClient.getHeaders(..), 0, HttpURLConnection.getResponseCode(..), new LinkedHashMap(..), HTTPResult$Payload.getText(..));
      L_36a:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3b1;
        new StringBuilder(StringBuilder.toString(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        new StringBuilder("RequestResponseListener error: ");
        HTTPClient.getHeaders(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.w(db0.g(..), StringBuilder.toString(..));
      L_39b:
      L_3a6:
      L_3b1:
        if (if-eqz(0)) goto L_3e2;
        RCHTTPStatusCodes.INSTANCE.isSuccessful(requestResponseListener);
        if (if-eqz(RCHTTPStatusCodes.isSuccessful(..))) goto L_3e2;
        p2.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_3d7;
        if (if-ne(requestResponseListener, 204)) goto L_3d2;
        if (if-nez(Endpoint.getExpectsRCFormatResponse(..))) goto L_3d2;
        HTTPClient.verifyRCFormatNoContentResponse(Endpoint.getPath(..), HTTPClient.getConnection(..), 0);
      L_3cc:
      L_3d2:
        HTTPClient.verifyRCFormatResponse(Endpoint.getPath(..), HTTPClient.getConnection(..), HTTPResult$Payload.getText(..), 0);
      L_3d7:
        HTTPClient.verifyResponse(Endpoint.getPath(..), HTTPClient.getConnection(..), HTTPResult$Payload.getText(..), 0, HTTPClient.verifyRCFormatNoContentResponse(..));
      L_3e0:
      L_3e2:
      L_3e9:
        if (if-ne(HTTPClient.verifyResponse(..), VerificationResult.FAILED)) goto L_3fe;
        signingManager.getSignatureVerificationMode();
        if (if-nez(SigningManager.getSignatureVerificationMode(..))) goto L_3f8;
      L_3f8:
        new SignatureVerificationException(Endpoint.getPath(..));
        throw new SignatureVerificationException(..);
      L_3fe:
        HTTPClient.getLoadShedderHeader(HTTPClient.getConnection(..));
        p2.getExpectsRCFormatResponse();
        if (if-eqz(Endpoint.getExpectsRCFormatResponse(..))) goto L_41a;
        HTTPClient.getRequestDateHeader(HTTPClient.getConnection(..));
        new HTTPResult(requestResponseListener, new HTTPResult$Payload$RCFormat(..), HTTPResult$Origin.BACKEND, HTTPClient.getRequestDateHeader(..), HTTPClient.verifyResponse(..), HTTPClient.getLoadShedderHeader(..), p1);
      L_41a:
        if (if-nez(HTTPClient.getRequestDateHeader(..))) goto L_424;
      L_424:
      L_425:
        requestResponseListener.getETagHeader(HTTPResult$Origin.BACKEND);
        StringBuilder.toString(..).toString();
        URL.toString(..).getClass();
        requestResponseListener.getRequestDateHeader(HTTPResult$Origin.BACKEND);
        eTagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(requestResponseListener, HTTPClient.getRequestDateHeader(..), HTTPClient.getETagHeader(..), URL.toString(..), p6, HTTPClient.getRequestDateHeader(..), p1, HTTPClient.getLoadShedderHeader(..), p1);
      L_440:
        return ETagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(..);
      L_441:
        if (if-eqz(enableExtraRequestLogging)) goto L_453;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "HTTP request failed", ETagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(..));
      L_453:
        throw ETagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(..);
      L_454:
        if (if-eqz(HTTPClient.getRequestDateHeader(..))) goto L_459;
        HTTPClient.getRequestDateHeader(..).close();
      L_459:
        HTTPClient.getETagHeader(..).disconnect();
        throw ETagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(..);
      L_460:
        z92.l(ETagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsRelease(..));
        return "RequestResponseListener error: ";
    }

    private static final boolean performRequest$canUseFallback(Endpoint p0, int p1, List p2) {
        p0.getSupportsFallbackBaseURLs();
        if (if-eqz(Endpoint.getSupportsFallbackBaseURLs(..))) goto L_10;
        if (if-ltz(p1)) goto L_10;
        p2.size();
        if (if-ge(p1, Collection.size(..))) goto L_10;
        return 1;
      L_10:
        return 0;
    }

    public static HTTPResult performRequest$default(HTTPClient p0, URL p1, Endpoint p2, Map p3, List p4, Map p5, boolean p6, List p7, int p8, int p9, Object p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_11;
      L_11:
        p0.performRequest(p1, p2, p3, p4, p5, 0, EmptyList.d, 0);
        return HTTPClient.performRequest(..);
    }

    private static final HTTPResult performRequest$performRequestToFallbackURL(List p0, int p1, HTTPClient p2, Endpoint p3, Map p4, List p5, Map p6, boolean p7) {
        p0.get(p1);
        new HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1(LogIntent.DEBUG, p3, List.get(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d1:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1ca;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1ca:
        p2.performRequest(List.get(..), p3, p4, p5, p6, p7, p0, v9);
        return HTTPClient.performRequest(..);
    }

    private final byte[] readBytesFully(InputStream p0) {
        ra7.U(p0);
        return ra7.U(..);
    }

    private final APISourceFailover$ResolvedSource sourceToRetryOn(APISourceFailover$ResolvedSource p0, int p1, Endpoint p2, IOException p3) {
        if (if-eqz(p0)) goto L_13;
        if (if-ge(p1, 5)) goto L_7;
      L_7:
      L_8:
        if (if-eqz(0)) goto L_13;
        if (if-eqz(apiSourceFailover)) goto L_13;
        apiSourceFailover.onRequestFailure(0, p3);
      L_13:
      L_14:
        if (if-eqz(0)) goto L_1b;
      L_1b:
      L_1c:
        if (if-eqz(0)) goto L_1e6;
        0.getNext();
        if (if-eqz(APISourceFailover$FailureDecision$RetryNextSource.getNext(..))) goto L_1e6;
        new HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1(LogIntent.DEBUG, p2, APISourceFailover$FailureDecision$RetryNextSource.getNext(..));
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1e5:
        return APISourceFailover$FailureDecision$RetryNextSource.getNext(..);
      L_1e6:
        return new StringBuilder(..);
    }

    private final String toCurlRequest(HTTPRequest p0) {
        new StringBuilder("curl -v -X ");
        p0.getBody();
        if (if-nez(HTTPRequest.getBody(..))) goto L_10;
      L_10:
      L_12:
        new StringBuilder(..).append("POST");
        new StringBuilder(..).append(" \\\n  ");
        p0.getHeaders();
        HTTPRequest.getHeaders(..).entrySet();
        Map.entrySet(..).iterator();
      L_26:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_54;
        Set.iterator(..).next();
        new StringBuilder(..).append("-H \"");
        Iterator.next(..).getKey();
        new StringBuilder(..).append(Map$Entry.getKey(..));
        new StringBuilder(..).append(":");
        Iterator.next(..).getValue();
        new StringBuilder(..).append(Map$Entry.getValue(..));
        new StringBuilder(..).append("\" \\\n  ");
      L_54:
        p0.getBody();
        if (if-eqz(HTTPRequest.getBody(..))) goto L_6f;
        new StringBuilder(..).append("-d '");
        p0.getBody();
        HTTPRequest.getBody(..).toString();
        new StringBuilder(..).append(JSONObject.toString(..));
        new StringBuilder(..).append("' \\\n  ");
      L_6f:
        new StringBuilder(..).append("\"");
        p0.getFullURL();
        new StringBuilder(..).append(HTTPRequest.getFullURL(..));
        new StringBuilder(..).append("\"");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    private final void trackHttpRequestPerformedIfNeeded(URL p0, Endpoint p1, Date p2, boolean p3, HTTPResult p4, boolean p5, IOException p6) {
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_69;
        dateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p2, DateProvider.getNow(..));
        if (if-eqz(p3)) goto L_1f;
        if (if-eqz(p4)) goto L_1c;
        p4.getResponseCode();
      L_1a:
      L_1c:
      L_1f:
      L_21:
        if (if-eqz(p4)) goto L_2a;
        p4.getOrigin();
      L_2a:
      L_2b:
        if (if-eqz(p4)) goto L_36;
        p4.getVerificationResult();
        if (if-nez(HTTPResult.getVerificationResult(..))) goto L_34;
      L_34:
      L_36:
      L_39:
        if (if-eqz(p3)) goto L_46;
        RCHTTPStatusCodes.INSTANCE.isSuccessful(HTTPResult.getResponseCode(..));
        if (if-eqz(RCHTTPStatusCodes.isSuccessful(..))) goto L_46;
      L_44:
      L_46:
      L_48:
        if (if-eqz(p6)) goto L_52;
        ConnectionErrorReason.Companion.fromIOException(p6);
      L_52:
      L_53:
        p0.getHost();
        URL.getHost(..).getClass();
        if (if-eqz(p4)) goto L_60;
        p4.getBackendErrorCode();
      L_60:
        diagnosticsTrackerIfEnabled.trackHttpRequestPerformed--XzGXFE(URL.getHost(..), p1, DurationExtensionsKt.between(..), v4, 1, HTTPResult.getResponseCode(..), HTTPResult.getBackendErrorCode(..), 0, HTTPResult.getVerificationResult(..), p5, 0);
      L_69:
        return;
    }

    private final VerificationResult verifyRCFormatNoContentResponse(String p0, URLConnection p1, String p2) {
        p1.getHeaderField("X-Signature");
        HTTPClient.getRequestTimeHeader(p1);
        HTTPClient.getETagHeader(p1);
        signingManager.verifyResponse(p0, URLConnection.getHeaderField(..), p2, v4, HTTPClient.getRequestTimeHeader(..), HTTPClient.getETagHeader(..), 0);
        return SigningManager.verifyResponse(..);
    }

    private final VerificationResult verifyRCFormatResponse(String p0, URLConnection p1, byte[] p2, String p3) {
        RCContainer.Companion.parse(p2);
        RCContainer$Companion.parse(..).getConfig();
        p1.getHeaderField("X-Signature");
        HTTPClient.getRequestTimeHeader(p1);
        HTTPClient.getETagHeader(p1);
        signingManager.verifyResponse(p0, URLConnection.getHeaderField(..), p3, RCContainer.getConfig(..), HTTPClient.getRequestTimeHeader(..), HTTPClient.getETagHeader(..), 0);
        return SigningManager.verifyResponse(..);
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v11, 1);
        String.format("Verification: Request to '%s' failed verification.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), signingManager);
        return VerificationResult.FAILED;
    }

    private final VerificationResult verifyResponse(String p0, URLConnection p1, String p2, String p3, String p4) {
        p1.getHeaderField("X-Signature");
        if (if-eqz(p2)) goto L_15;
        p2.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
      L_13:
      L_15:
      L_17:
        HTTPClient.getRequestTimeHeader(p1);
        HTTPClient.getETagHeader(p1);
        signingManager.verifyResponse(p0, URLConnection.getHeaderField(..), p3, String.getBytes(..), HTTPClient.getRequestTimeHeader(..), HTTPClient.getETagHeader(..), p4);
        return SigningManager.verifyResponse(..);
    }

    private final void writeFully(BufferedWriter p0, String p1) {
        p0.write(p1);
        p0.flush();
        return;
    }

    public final void clearCaches() {
        eTagManager.clearCaches$purchases_defaultsRelease();
        return;
    }

    public final InputStream getInputStream$purchases_defaultsRelease(HttpURLConnection p0) {
        p0.getClass();
        p0.getInputStream();
        return URLConnection.getInputStream(..);
        if (if-eqz(v0)) goto L_f;
      L_f:
      L_11:
        if (if-eqz(1)) goto L_1e6;
        new HTTPClient$getInputStream$$inlined$log$1(LogIntent.WARNING, URLConnection.getInputStream(..));
        LogIntent.WARNING.ordinal();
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d6:
        p0.getErrorStream();
        return HttpURLConnection.getErrorStream(..);
        HttpURLConnection.getErrorStream(..).getMessage();
        new NullPointerReadingErrorStreamException(Throwable.getMessage(..), HttpURLConnection.getErrorStream(..));
        throw new NullPointerReadingErrorStreamException(..);
      L_1e6:
        throw HttpURLConnection.getErrorStream(..);
    }

    public final SigningManager getSigningManager() {
        return signingManager;
    }

    public final HTTPResult performRequest(URL p0, Endpoint p1, Map p2, List p3, Map p4, boolean p5, List p6, int p7) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        p6.getClass();
        if (if-nez(p7)) goto L_1f;
        p1.getTargetsFallbackHost();
        if (if-nez(Endpoint.getTargetsFallbackHost(..))) goto L_1f;
      L_1f:
      L_20:
        if (if-eqz(apiSourceFailover)) goto L_2e;
        apiSourceFailover.currentSource(p1, p0, v4);
      L_2e:
      L_31:
      L_32:
        if (if-eqz(0)) goto L_3b;
        0.getUrl();
        if (if-nez(APISourceFailover$ResolvedSource.getUrl(..))) goto L_3c;
      L_3b:
      L_3c:
        if (if-lez(p7)) goto L_41;
      L_3f:
      L_41:
      L_43:
        HTTPClient.performRequest$canUseFallback(p1, p7, p6);
        HTTPClient.performAttempt(p0, 0, 0, HTTPClient.performRequest$canUseFallback(..), p1, p2, p3, p4, p5);
        HTTPClient.performAttempt(..).getCanFailOverToNextSource();
        if (if-eqz(HTTPClient$AttemptOutcome.getCanFailOverToNextSource(..))) goto L_71;
        HTTPClient.performAttempt(..).getConnectionException();
        HTTPClient.sourceToRetryOn(0, 0, p1, HTTPClient$AttemptOutcome.getConnectionException(..));
        if (if-eqz(HTTPClient.sourceToRetryOn(..))) goto L_71;
      L_71:
        if (if-eqz(0)) goto L_b4;
        HTTPClient.performRequest$canUseFallback(p1, p7, p6);
        if (if-eqz(HTTPClient.performRequest$canUseFallback(..))) goto L_ab;
        HTTPClient.performRequest$performRequestToFallbackURL(p6, p7, this, p1, p2, p3, p4, p5);
        HTTPResult.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-eqz(RCHTTPStatusCodes.isServerError(..))) goto L_aa;
        HTTPClient.performRequest$canUseFallback(p1, p7, p6);
        if (if-eqz(HTTPClient.performRequest$canUseFallback(..))) goto L_aa;
        HTTPClient.performRequest$performRequestToFallbackURL(p6, p7, this, p1, p2, p3, p4, p5);
        return HTTPClient.performRequest$performRequestToFallbackURL(..);
      L_aa:
        return HTTPClient.performRequest$performRequestToFallbackURL(..);
      L_ab:
        p7.getException();
        throw HTTPClient$AttemptOutcome$Failed.getException(..);
      L_b4:
        if (if-eqz(HTTPClient$AttemptOutcome$Failed.getException(..))) goto L_2c1;
        p7.getResult();
        if (if-nez(HTTPClient$AttemptOutcome$Completed.getResult(..))) goto L_299;
        new HTTPClient$performRequest$$inlined$log$1(LogIntent.WARNING);
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_18b:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_284;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_284:
        HTTPClient.performRequest(p0, p1, p2, p3, p4, 1, p6, p7);
        return HTTPClient.performRequest(..);
      L_299:
        p7.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-eqz(RCHTTPStatusCodes.isServerError(..))) goto L_2c0;
        HTTPClient.performRequest$canUseFallback(p1, p7, p6);
        if (if-eqz(HTTPClient.performRequest$canUseFallback(..))) goto L_2c0;
        HTTPClient.performRequest$performRequestToFallbackURL(p6, p7, this, p1, p2, p3, p4, p5);
        return HTTPClient.performRequest$performRequestToFallbackURL(..);
      L_2c0:
        return p7;
      L_2c1:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPResponseOriginalSource
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPResponseOriginalSource extends Enum {
    private static final HTTPResponseOriginalSource[] $VALUES;
    public static final HTTPResponseOriginalSource FALLBACK;
    public static final HTTPResponseOriginalSource LOAD_SHEDDER;
    public static final HTTPResponseOriginalSource MAIN;

    private static final HTTPResponseOriginalSource[] $values() {
        return v0;
    }

    static <clinit>() {
        new HTTPResponseOriginalSource("MAIN", 0);
        MAIN = new HTTPResponseOriginalSource(..);
        new HTTPResponseOriginalSource("LOAD_SHEDDER", 1);
        LOAD_SHEDDER = new HTTPResponseOriginalSource(..);
        new HTTPResponseOriginalSource("FALLBACK", 2);
        FALLBACK = new HTTPResponseOriginalSource(..);
        HTTPResponseOriginalSource.$values();
        $VALUES = HTTPResponseOriginalSource.$values(..);
        return;
    }

    private HTTPResponseOriginalSource(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static HTTPResponseOriginalSource valueOf(String p0) {
        Enum.valueOf(HTTPResponseOriginalSource.class, p0);
        return Enum.valueOf(..);
    }

    public static HTTPResponseOriginalSource[] values() {
        HTTPResponseOriginalSource.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPResponseOriginalSourceKt
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPResponseOriginalSourceKt {
    public static final HTTPResponseOriginalSource getOriginalDataSource(HTTPResult p0) {
        p0.getClass();
        p0.isLoadShedderResponse();
        if (if-eqz(HTTPResult.isLoadShedderResponse(..))) goto L_1b;
        p0.isFallbackURL();
        if (if-eqz(HTTPResult.isFallbackURL(..))) goto L_1b;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Request to fallback URL was handled by load shedder, which should never happen. Defaulting to fallback source.", 0);
      L_1b:
        p0.isFallbackURL();
        if (if-eqz(HTTPResult.isFallbackURL(..))) goto L_24;
        return HTTPResponseOriginalSource.FALLBACK;
      L_24:
        HTTPResponseOriginalSource.FALLBACK.isLoadShedderResponse();
        if (if-eqz(HTTPResult.isLoadShedderResponse(..))) goto L_2d;
        return HTTPResponseOriginalSource.LOAD_SHEDDER;
      L_2d:
        return HTTPResponseOriginalSource.MAIN;
    }

    public static void getOriginalDataSource$annotations(HTTPResult p0) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.IntExtensionsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class IntExtensionsKt {
    public static final int fromLittleEndianBytes(op2 p0, byte[] p1) {
        p0.getClass();
        p1.getClass();
        ByteBuffer.wrap(p1);
        ByteBuffer.wrap(..).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer.order(..).getInt();
        return ByteBuffer.getInt(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.JsonProvider
// ============================================================
package com.revenuecat.purchases.common;

public abstract class JsonProvider {
    public static final JsonProvider$Companion Companion;
    private static final xu2 defaultJson;

    static <clinit>() {
        new JsonProvider$Companion(0);
        Companion = new JsonProvider$Companion(..);
        db7.a(JsonProvider$Companion$defaultJson$1.INSTANCE);
        defaultJson = db7.a(..);
        return;
    }

    private JsonProvider() {
        new Object();
        return;
    }

    public JsonProvider(DefaultConstructorMarker p0) {
        new JsonProvider();
        return;
    }

    public static final xu2 access$getDefaultJson$cp() {
        return JsonProvider.defaultJson;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LocaleProvider
// ============================================================
package com.revenuecat.purchases.common;

public abstract class LocaleProvider {
    public abstract String getCurrentLocalesLanguageTags() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LogIntent
// ============================================================
package com.revenuecat.purchases.common;

public final class LogIntent extends Enum {
    private static final LogIntent[] $VALUES;
    public static final LogIntent AMAZON_ERROR;
    public static final LogIntent AMAZON_WARNING;
    public static final LogIntent DEBUG;
    public static final LogIntent GALAXY_ERROR;
    public static final LogIntent GALAXY_WARNING;
    public static final LogIntent GOOGLE_ERROR;
    public static final LogIntent GOOGLE_WARNING;
    public static final LogIntent INFO;
    public static final LogIntent PURCHASE;
    public static final LogIntent RC_ERROR;
    public static final LogIntent RC_PURCHASE_SUCCESS;
    public static final LogIntent RC_SUCCESS;
    public static final LogIntent USER;
    public static final LogIntent WARNING;
    private final List emojiList;

    private static final LogIntent[] $values() {
        return v0;
    }

    static <clinit>() {
        a.c("ℹ️");
        new LogIntent("DEBUG", 0, a.c(..));
        DEBUG = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("GOOGLE_ERROR", 1, b.j(..));
        GOOGLE_ERROR = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("GOOGLE_WARNING", 2, b.j(..));
        GOOGLE_WARNING = new LogIntent(..);
        a.c("ℹ️");
        new LogIntent("INFO", 3, a.c(..));
        INFO = new LogIntent(..);
        a.c("������");
        new LogIntent("PURCHASE", 4, a.c(..));
        PURCHASE = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("RC_ERROR", 5, b.j(..));
        RC_ERROR = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("RC_PURCHASE_SUCCESS", 6, b.j(..));
        RC_PURCHASE_SUCCESS = new LogIntent(..);
        a.c("������");
        new LogIntent("RC_SUCCESS", 7, a.c(..));
        RC_SUCCESS = new LogIntent(..);
        a.c("������");
        new LogIntent("USER", 8, a.c(..));
        USER = new LogIntent(..);
        a.c("⚠️");
        new LogIntent("WARNING", 9, a.c(..));
        WARNING = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("AMAZON_WARNING", 10, b.j(..));
        AMAZON_WARNING = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("AMAZON_ERROR", 11, b.j(..));
        AMAZON_ERROR = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("GALAXY_WARNING", 12, b.j(..));
        GALAXY_WARNING = new LogIntent(..);
        b.j(LogIntent.<init>(..));
        new LogIntent("GALAXY_ERROR", 13, b.j(..));
        GALAXY_ERROR = new LogIntent(..);
        LogIntent.$values();
        $VALUES = LogIntent.$values(..);
        return;
    }

    private LogIntent(String p0, int p1, List p2) {
        new Enum(p0, p1);
        emojiList = p2;
        return;
    }

    public static LogIntent valueOf(String p0) {
        Enum.valueOf(LogIntent.class, p0);
        return Enum.valueOf(..);
    }

    public static LogIntent[] values() {
        LogIntent.$VALUES.clone();
        return Object.clone(..);
    }

    public final List getEmojiList() {
        return emojiList;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LogUtilsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class LogUtilsKt {
    private static final String PURCHASES_LOG_TAG = "[Purchases]";

    public static final void debugLog(Function0 p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        p0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_29:
        return;
    }

    public static final LogLevel debugLogsEnabled(LogLevel$Companion p0, boolean p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_8;
        return LogLevel.DEBUG;
      L_8:
        return LogLevel.INFO;
    }

    public static final void errorLog(PurchasesError p0) {
        p0.getClass();
        p0.getCode();
        PurchasesError.getCode(..).ordinal();
        new LogUtilsKt$errorLog$$inlined$log$2(LogIntent.GOOGLE_ERROR, p0);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        new LogUtilsKt$errorLog$$inlined$log$1(LogIntent.RC_ERROR, db0.g(..));
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(Function0.invoke(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_394;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_394:
        return;
    }

    public static final void errorLog(Throwable p0, Function0 p1) {
        p1.getClass();
        LogWrapperKt.getCurrentLogHandler();
        p1.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), p0);
        return;
    }

    public static void errorLog$default(Throwable p0, Function0 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p1.getClass();
        LogWrapperKt.getCurrentLogHandler();
        p1.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
    }

    public static final boolean getDebugLogsEnabled(LogLevel p0) {
        p0.getClass();
        p0.compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_d;
        return 1;
      L_d:
        return 0;
    }

    public static final void infoLog(Function0 p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        p0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
      L_29:
        return;
    }

    private static final void logIfEnabled(LogLevel p0, Function2 p1, Function0 p2) {
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(p0);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        db0.g(p0, new StringBuilder(..));
        p2.invoke();
        p1.invoke(db0.g(..), Function0.invoke(..));
      L_1e:
        return;
    }

    public static final void verboseLog(Function0 p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        p0.invoke();
        LogHandler.v(db0.g(..), Function0.invoke(..));
      L_29:
        return;
    }

    public static final void warnLog(Function0 p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        p0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
      L_29:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LogWrapperKt
// ============================================================
package com.revenuecat.purchases.common;

public final class LogWrapperKt {
    private static LogHandler currentLogHandler;

    static <clinit>() {
        new DefaultLogHandler();
        currentLogHandler = new DefaultLogHandler(..);
        return;
    }

    public static final LogHandler getCurrentLogHandler() {
        return LogWrapperKt.currentLogHandler;
    }

    public static final void log(LogIntent p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        new LogWrapperKt$log$fullMessageBuilder$1(p0, p1);
        p0.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1c6:
        return;
    }

    public static final void setCurrentLogHandler(LogHandler p0) {
        p0.getClass();
        currentLogHandler = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.OfferingParser
// ============================================================
package com.revenuecat.purchases.common;

public abstract class OfferingParser {
    private final Function0 shouldParsePaywallComponents;

    public OfferingParser() {
        new OfferingParser(0, 1, 0);
        return;
    }

    public OfferingParser(Function0 p0) {
        p0.getClass();
        new Object();
        shouldParsePaywallComponents = p0;
        return;
    }

    public OfferingParser(Function0 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new OfferingParser(OfferingParser$1.INSTANCE);
        return;
    }

    public static Offerings createOfferings$default(OfferingParser p0, JSONObject p1, Map p2, HTTPResponseOriginalSource p3, boolean p4, Store p5, int p6, Object p7) {
        if (if-nez(p7)) goto L_1d;
        if (if-eqz(p7)) goto L_7;
      L_7:
        if (if-eqz(0)) goto L_d;
      L_d:
        if (if-eqz(0)) goto L_14;
      L_14:
        p0.createOfferings(p1, p2, 0, 0, Store.PLAY_STORE);
        return OfferingParser.createOfferings(..);
      L_1d:
        ts3.m("Super calls with default arguments not supported in this target, function: createOfferings");
        return 0;
    }

    private final Offering$PaywallComponents createPaywallComponents(JSONObject p0, UiConfig p1, boolean p2) {
        if (if-eqz(p0)) goto L_57;
        if (if-nez(p1)) goto L_6;
      L_6:
        if (if-nez(p2)) goto L_32;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_31;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Skipping paywall components data with unexpected shape for offering");
      L_31:
        return 0;
      L_32:
        shouldParsePaywallComponents.invoke();
        Function0.invoke(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_41;
        return 0;
      L_41:
        JSONObject.toString();
        JSONObject.toString(..).getClass();
        UtilsKt.sha256(JSONObject.toString(..));
        new OfferingParser$createPaywallComponents$2(JSONObject.toString(..));
        new Offering$PaywallComponents("Skipping paywall components data with unexpected shape for offering", UtilsKt.sha256(..), new OfferingParser$createPaywallComponents$2(..));
        return new Offering$PaywallComponents(..);
      L_57:
        return new OfferingParser$createPaywallComponents$2(..);
    }

    private final boolean hasWellShapedPaywallComponents(JSONObject p0, UiConfig p1) {
        if (if-eqz(p0)) goto L_c;
        if (if-eqz(p1)) goto L_c;
        OfferingParserKt.access$hasPaywallComponentsShape(p0);
        if (if-eqz(OfferingParserKt.access$hasPaywallComponentsShape(..))) goto L_c;
        return 1;
      L_c:
        return 0;
    }

    private final String offeringEmptyMessage(String p0, Store p1) {
        if (if-ne(p1, Store.TEST_STORE)) goto L_7;
      L_7:
      L_9:
        Arrays.copyOf(v1, 1);
        String.format("There's a problem with your configuration. No packages could be found for offering with identifier %s. This could be due to Products not being configured correctly in the RevenueCat dashboard or Play Store.\nTo configure products, follow the instructions in https://rev.cat/how-to-configure-offerings.\nMore information: https://rev.cat/why-are-offerings-empty", Arrays.copyOf(..));
        return String.format(..);
    }

    public final Offering createOffering(JSONObject p0, Map p1, UiConfig p2) {
        p0.getClass();
        p1.getClass();
        p0.getString("identifier");
        p0.optJSONObject("metadata");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_1e;
        JSONObjectExtensionsKt.toMap(JSONObject.optJSONObject(..), 1);
        if (if-nez(JSONObjectExtensionsKt.toMap(..))) goto L_1c;
      L_1c:
      L_1e:
        c.c();
      L_23:
        p0.getJSONArray("packages");
        JSONObject.getString(..).getClass();
        new PresentedOfferingContext(JSONObject.getString(..));
        new ArrayList();
        JSONObject.getJSONArray(..).length();
      L_3b:
        if (if-ge(0, JSONArray.length(..))) goto L_50;
        JSONObject.getJSONArray(..).getJSONObject(0);
        JSONArray.getJSONObject(..).getClass();
        OfferingParser.createPackage(JSONArray.getJSONObject(..), p1, new PresentedOfferingContext(..));
        if (if-eqz(OfferingParser.createPackage(..))) goto L_4d;
        new ArrayList(..).add(OfferingParser.createPackage(..));
      L_4d:
      L_50:
        p0.optJSONObject("paywall");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_88;
        JsonTools.INSTANCE.getJson();
        JSONObject.optJSONObject(..).toString();
        JSONObject.toString(..).getClass();
        JsonTools.getJson(..).getClass();
        PaywallData.Companion.serializer();
        JsonTools.getJson(..).b(JSONObject.toString(..), PaywallData$Companion.serializer(..));
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Error deserializing paywall data", JsonTools.getJson(..));
      L_86:
      L_88:
      L_89:
        p0.optJSONObject("paywall_components");
        OfferingParser.hasWellShapedPaywallComponents(JSONObject.optJSONObject(..), p2);
        OfferingParser.createPaywallComponents(JSONObject.optJSONObject(..), p2, OfferingParser.hasWellShapedPaywallComponents(..));
        OfferingParserKt.access$getWebCheckoutURL(p0);
        new ArrayList(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_b2;
        p0.getString("description");
        JSONObject.getString(..).getClass();
        new Offering(JSONObject.getString(..), JSONObject.getString(..), JSONObjectExtensionsKt.toMap(..), new ArrayList(..), 0, OfferingParser.createPaywallComponents(..), OfferingParserKt.access$getWebCheckoutURL(..));
        new Offering(..).setHasPaywallComponents$purchases_defaultsRelease(OfferingParser.hasWellShapedPaywallComponents(..));
      L_b2:
        return new Offering(..);
    }

    public final Offerings createOfferings(JSONObject p0, Map p1) {
        p0.getClass();
        p1.getClass();
        OfferingParser.createOfferings$default(this, p0, p1, 0, 0, 0, 28, 0);
        return OfferingParser.createOfferings$default(..);
    }

    public final Offerings createOfferings(JSONObject p0, Map p1, HTTPResponseOriginalSource p2) {
        p0.getClass();
        p1.getClass();
        OfferingParser.createOfferings$default(this, p0, p1, p2, 0, 0, 24, 0);
        return OfferingParser.createOfferings$default(..);
    }

    public final Offerings createOfferings(JSONObject p0, Map p1, HTTPResponseOriginalSource p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        OfferingParser.createOfferings$default(this, p0, p1, p2, p3, 0, 16, 0);
        return OfferingParser.createOfferings$default(..);
    }

    public final Offerings createOfferings(JSONObject p0, Map p1, HTTPResponseOriginalSource p2, boolean p3, Store p4) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        new OfferingParser$createOfferings$$inlined$log$1(LogIntent.DEBUG, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d9:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d2:
        p0.getJSONArray("offerings");
        p0.getString("current_offering_id");
        p0.optJSONObject("ui_config");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_20f;
        JsonTools.INSTANCE.getJson();
        JSONObject.optJSONObject(..).toString();
        JSONObject.toString(..).getClass();
        JsonTools.getJson(..).getClass();
        UiConfig.Companion.serializer();
        JsonTools.getJson(..).b(JSONObject.toString(..), UiConfig$Companion.serializer(..));
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Error deserializing ui_config", xu2.b(..));
      L_20f:
      L_210:
        new LinkedHashMap();
        JSONObject.getJSONArray(..).length();
      L_21b:
        if (if-ge(0, JSONArray.length(..))) goto L_269;
        JSONObject.getJSONArray(..).getJSONObject(0);
        JSONArray.getJSONObject(..).getClass();
        OfferingParser.createOffering(JSONArray.getJSONObject(..), p1, 0);
        if (if-eqz(OfferingParser.createOffering(..))) goto L_264;
        OfferingParser.createOffering(..).getIdentifier();
        new LinkedHashMap(..).put(Offering.getIdentifier(..), OfferingParser.createOffering(..));
        OfferingParser.createOffering(..).getAvailablePackages();
        Offering.getAvailablePackages(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_264;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_264;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        OfferingParser.createOffering(..).getIdentifier();
        OfferingParser.offeringEmptyMessage(Offering.getIdentifier(..), p4);
        LogHandler.w(db0.g(..), OfferingParser.offeringEmptyMessage(..));
      L_264:
      L_266:
      L_269:
        p0.optJSONObject("targeting");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_2b5;
        JSONObjectExtensionsKt.optNullableInt(JSONObject.optJSONObject(..), "revision");
        JSONObjectExtensionsKt.optNullableString(JSONObject.optJSONObject(..), "rule_id");
        if (if-eqz(JSONObjectExtensionsKt.optNullableInt(..))) goto L_28b;
        if (if-eqz(JSONObjectExtensionsKt.optNullableString(..))) goto L_28b;
        Integer.intValue();
        new Offerings$Targeting(Integer.intValue(..), JSONObjectExtensionsKt.optNullableString(..));
      L_28b:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_2b2;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Error while parsing targeting - skipping");
      L_2b2:
      L_2b3:
      L_2b5:
      L_2b6:
        p0.optJSONObject("placements");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_2e5;
        JSONObjectExtensionsKt.getNullableString(JSONObject.optJSONObject(..), "fallback_offering_id");
        JSONObject.optJSONObject(..).optJSONObject("offering_ids_by_placement");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_2da;
        JSONObjectExtensionsKt.toMap$default(JSONObject.optJSONObject(..), 0, 1, 0);
        if (if-eqz(JSONObjectExtensionsKt.toMap$default(..))) goto L_2da;
        JSONObjectExtensionsKt.replaceJsonNullWithKotlinNull(JSONObjectExtensionsKt.toMap$default(..));
        if (if-eqz(JSONObjectExtensionsKt.replaceJsonNullWithKotlinNull(..))) goto L_2da;
      L_2da:
        c.c();
      L_2de:
        new Offerings$Placements(JSONObjectExtensionsKt.getNullableString(..), c.c(..));
      L_2e5:
      L_2e6:
        new LinkedHashMap(..).get(JSONObject.getString(..));
        if (if-eqz(Map.get(..))) goto L_2f4;
        OfferingsKt.withPresentedContext(Map.get(..), 0, 0);
      L_2f4:
        new Offerings(OfferingsKt.withPresentedContext(..), new LinkedHashMap(..), 0, 0, p2, p3);
        return new Offerings(..);
    }

    public final Package createPackage(JSONObject p0, Map p1, PresentedOfferingContext p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getString("identifier");
        OfferingParser.findMatchingProduct(p1, p0);
        JSONObject.getString(..).getClass();
        OfferingParserKt.access$toPackageType(JSONObject.getString(..));
        OfferingParserKt.access$getWebCheckoutURL(p0);
        if (if-eqz(OfferingParser.findMatchingProduct(..))) goto L_2b;
        StoreProduct.copyWithPresentedOfferingContext(p2);
        new Package(JSONObject.getString(..), OfferingParserKt.access$toPackageType(..), StoreProduct.copyWithPresentedOfferingContext(..), p2, OfferingParserKt.access$getWebCheckoutURL(..));
        return new Package(..);
      L_2b:
        return 0;
    }

    public abstract StoreProduct findMatchingProduct(Map p0, JSONObject p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.OfferingParserKt
// ============================================================
package com.revenuecat.purchases.common;

public final class OfferingParserKt {
    public static final URL access$getWebCheckoutURL(JSONObject p0) {
        OfferingParserKt.getWebCheckoutURL(p0);
        return OfferingParserKt.getWebCheckoutURL(..);
    }

    public static final boolean access$hasPaywallComponentsShape(JSONObject p0) {
        OfferingParserKt.hasPaywallComponentsShape(p0);
        return OfferingParserKt.hasPaywallComponentsShape(..);
    }

    public static final PackageType access$toPackageType(String p0) {
        OfferingParserKt.toPackageType(p0);
        return OfferingParserKt.toPackageType(..);
    }

    private static final URL getWebCheckoutURL(JSONObject p0) {
        p0.optString("web_checkout_url");
        if (if-eqz(JSONObject.optString(..))) goto L_f;
        JSONObject.optString(..).length();
        if (if-nez(CharSequence.length(..))) goto L_10;
      L_f:
      L_10:
        if (if-eqz(0)) goto L_29;
        new URL(0);
        LogWrapperKt.getCurrentLogHandler();
        "Error parsing web checkout URL: ".concat(0);
        LogHandler.e("[Purchases] - ERROR", String.concat(..), new URL(..));
      L_29:
        return new URL(..);
    }

    private static final boolean hasPaywallComponentsShape(JSONObject p0) {
        p0.has("template_name");
        if (if-eqz(JSONObject.has(..))) goto L_2a;
        p0.has("asset_base_url");
        if (if-eqz(JSONObject.has(..))) goto L_2a;
        p0.has("components_config");
        if (if-eqz(JSONObject.has(..))) goto L_2a;
        p0.has("components_localizations");
        if (if-eqz(JSONObject.has(..))) goto L_2a;
        p0.has("default_locale");
        if (if-eqz(JSONObject.has(..))) goto L_2a;
        return 1;
      L_2a:
        return 0;
    }

    private static final PackageType toPackageType(String p0) {
        PackageType.values();
      L_7:
        if (if-ge(0, v1)) goto L_19;
        PackageType.getIdentifier();
        Intrinsics.c(PackageType.getIdentifier(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_16;
      L_16:
      L_19:
      L_1a:
        if (if-nez(0)) goto L_2a;
        d.t(p0, "$rc_", 0);
        if (if-eqz(d.t(..))) goto L_27;
        return PackageType.UNKNOWN;
      L_27:
        return PackageType.CUSTOM;
      L_2a:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.PlatformInfo
// ============================================================
package com.revenuecat.purchases.common;

public final class PlatformInfo {
    private final String flavor;
    private final String version;

    public PlatformInfo(String p0, String p1) {
        p0.getClass();
        new Object();
        flavor = p0;
        version = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(flavor, flavor);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(version, version);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getFlavor() {
        return flavor;
    }

    public final String getVersion() {
        return version;
    }

    public int hashCode() {
        flavor.hashCode();
        if (if-nez(version)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PlatformInfo(flavor=");
        new StringBuilder(..).append(flavor);
        new StringBuilder(..).append(", version=");
        sx2.r(new StringBuilder(..), version, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.PlatformProductId
// ============================================================
package com.revenuecat.purchases.common;

class PlatformProductId {
    private final String productId;

    public PlatformProductId(String p0) {
        p0.getClass();
        new Object();
        productId = p0;
        return;
    }

    public Map getAsMap() {
        PlatformProductId.getProductId();
        xp5.q("product_id", PlatformProductId.getProductId(..));
        return xp5.q(..);
    }

    public String getProductId() {
        return productId;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.PostReceiptErrorHandlingBehavior
// ============================================================
package com.revenuecat.purchases.common;

public final class PostReceiptErrorHandlingBehavior extends Enum {
    private static final PostReceiptErrorHandlingBehavior[] $VALUES;
    public static final PostReceiptErrorHandlingBehavior SHOULD_BE_MARKED_SYNCED;
    public static final PostReceiptErrorHandlingBehavior SHOULD_NOT_CONSUME;
    public static final PostReceiptErrorHandlingBehavior SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME;

    private static final PostReceiptErrorHandlingBehavior[] $values() {
        return v0;
    }

    static <clinit>() {
        new PostReceiptErrorHandlingBehavior("SHOULD_BE_MARKED_SYNCED", 0);
        SHOULD_BE_MARKED_SYNCED = new PostReceiptErrorHandlingBehavior(..);
        new PostReceiptErrorHandlingBehavior("SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME", 1);
        SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME = new PostReceiptErrorHandlingBehavior(..);
        new PostReceiptErrorHandlingBehavior("SHOULD_NOT_CONSUME", 2);
        SHOULD_NOT_CONSUME = new PostReceiptErrorHandlingBehavior(..);
        PostReceiptErrorHandlingBehavior.$values();
        $VALUES = PostReceiptErrorHandlingBehavior.$values(..);
        return;
    }

    private PostReceiptErrorHandlingBehavior(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PostReceiptErrorHandlingBehavior valueOf(String p0) {
        Enum.valueOf(PostReceiptErrorHandlingBehavior.class, p0);
        return Enum.valueOf(..);
    }

    public static PostReceiptErrorHandlingBehavior[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.PurchaseExtensionsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class PurchaseExtensionsKt {
    public static final String getFirstProductId(Purchase p0) {
        p0.getClass();
        p0.a();
        Purchase.a(..).get(0);
        ArrayList.get(..).getClass();
        return ArrayList.get(..);
    }

    public static final String toHumanReadableDescription(Purchase p0) {
        p0.getClass();
        new StringBuilder("productIds: ");
        p0.a();
        CollectionsKt.S(Purchase.a(..), 0, "[", "]", 0, 57);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(", orderId: ");
        c.optString("orderId");
        TextUtils.isEmpty(JSONObject.optString(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_31;
      L_31:
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(", purchaseToken: ");
        p0.b();
        new StringBuilder(..).append(Purchase.b(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.ReceiptInfo
// ============================================================
package com.revenuecat.purchases.common;

public final class ReceiptInfo {
    private static final KSerializer[] $childSerializers;
    public static final ReceiptInfo$Companion Companion;
    private final String currency;
    private final String duration;
    private final String formattedPrice;
    private final String marketplace;
    private final Period period;
    private final List platformProductIds;
    private final PresentedOfferingContext presentedOfferingContext;
    private final Double price;
    private final List pricingPhases;
    private final List productIDs;
    private final Long purchaseTime;
    private final ReplacementMode replacementMode;
    private final boolean sdkOriginated;
    private final String storeUserID;

    static <clinit>() {
        new ReceiptInfo$Companion(0);
        Companion = new ReceiptInfo$Companion(..);
        new ep(bw5.a, 0);
        new ep(PricingPhaseSerializer.INSTANCE, 0);
        np3.H(bw5.a);
        new kb2(bw5.a, np3.H(..), 1);
        new ep(new kb2(..), 0);
        $childSerializers = 14;
        return;
    }

    public ReceiptInfo(int p0, List p1, Long p2, PresentedOfferingContext p3, Double p4, String p5, String p6, Period p7, List p8, ReplacementMode p9, List p10, boolean p11, String p12, String p13, String p14, ih5 p15) {
        if (if-ne(1, v0)) goto L_9c;
        new Object();
        productIDs = p1;
        if (if-nez(p1)) goto L_12;
        purchaseTime = 0;
      L_12:
        purchaseTime = p2;
      L_14:
        if (if-nez(p1)) goto L_1b;
        presentedOfferingContext = 0;
      L_1b:
        presentedOfferingContext = p3;
      L_1d:
        if (if-nez(p1)) goto L_24;
        price = 0;
      L_24:
        price = p4;
      L_26:
        if (if-nez(p1)) goto L_2d;
        formattedPrice = 0;
      L_2d:
        formattedPrice = p5;
      L_2f:
        if (if-nez(p1)) goto L_36;
        currency = 0;
      L_36:
        currency = p6;
      L_38:
        if (if-nez(p1)) goto L_3f;
        period = 0;
      L_3f:
        period = p7;
      L_41:
        if (if-nez(p1)) goto L_48;
        pricingPhases = 0;
      L_48:
        pricingPhases = p8;
      L_4a:
        if (if-nez(p1)) goto L_51;
        replacementMode = 0;
      L_51:
        replacementMode = p9;
      L_53:
        if (if-nez(p1)) goto L_5c;
        platformProductIds = EmptyList.d;
      L_5c:
        platformProductIds = p10;
      L_5e:
        if (if-nez(EmptyList.d)) goto L_66;
        sdkOriginated = 0;
      L_66:
        sdkOriginated = p11;
      L_68:
        if (if-nez(0)) goto L_6f;
        storeUserID = 0;
      L_6f:
        storeUserID = p12;
      L_73:
        if (if-nez(p12)) goto L_7a;
        marketplace = 0;
      L_7a:
        marketplace = p13;
      L_7e:
        if (if-nez(p0)) goto L_97;
        if (if-eqz(period)) goto L_94;
        period.getIso8601();
        if (if-eqz(Period.getIso8601(..))) goto L_94;
        Period.getIso8601(..).length();
        if (if-nez(CharSequence.length(..))) goto L_93;
      L_93:
      L_94:
        duration = Period.getIso8601(..);
        return;
      L_97:
        duration = p14;
        return;
      L_9c:
        ReceiptInfo$$serializer.INSTANCE.getDescriptor();
        de4.H(p14, 1, ReceiptInfo$$serializer.getDescriptor(..));
        throw Period.getIso8601(..);
    }

    public ReceiptInfo(List p0, Long p1, PresentedOfferingContext p2, Double p3, String p4, String p5, Period p6, List p7, ReplacementMode p8, List p9, boolean p10, String p11, String p12) {
        p0.getClass();
        p9.getClass();
        new Object();
        productIDs = p0;
        purchaseTime = p1;
        presentedOfferingContext = p2;
        price = p3;
        formattedPrice = p4;
        currency = p5;
        period = p6;
        pricingPhases = p7;
        replacementMode = p8;
        platformProductIds = p9;
        sdkOriginated = p10;
        storeUserID = p11;
        marketplace = p12;
        if (if-eqz(p6)) goto L_34;
        p6.getIso8601();
        if (if-eqz(Period.getIso8601(..))) goto L_34;
        Period.getIso8601(..).length();
        if (if-nez(CharSequence.length(..))) goto L_33;
      L_33:
      L_34:
        duration = Period.getIso8601(..);
        return;
    }

    public ReceiptInfo(List p0, Long p1, PresentedOfferingContext p2, Double p3, String p4, String p5, Period p6, List p7, ReplacementMode p8, List p9, boolean p10, String p11, String p12, int p13, DefaultConstructorMarker p14) {
        if (if-eqz(v1)) goto L_8;
      L_8:
        if (if-eqz(v1)) goto L_e;
      L_e:
      L_f:
        if (if-eqz(v3)) goto L_15;
      L_15:
      L_17:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_25;
      L_25:
      L_27:
        if (if-eqz(v6)) goto L_2d;
      L_2d:
      L_2f:
        if (if-eqz(v7)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(v8)) goto L_3d;
      L_3d:
      L_3f:
        if (if-eqz(v9)) goto L_46;
      L_46:
      L_48:
        if (if-eqz(v10)) goto L_4e;
      L_4e:
      L_50:
        if (if-eqz(v11)) goto L_56;
      L_56:
      L_58:
        if (if-eqz(p13)) goto L_77;
      L_5e:
      L_77:
      L_7a:
        new ReceiptInfo(p0, 0, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p10);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return ReceiptInfo.$childSerializers;
    }

    public static ReceiptInfo copy$default(ReceiptInfo p0, List p1, Long p2, PresentedOfferingContext p3, Double p4, String p5, String p6, Period p7, List p8, ReplacementMode p9, List p10, boolean p11, String p12, String p13, int p14, Object p15) {
        if (if-eqz(v1)) goto L_8;
      L_8:
        if (if-eqz(v1)) goto L_f;
      L_f:
      L_10:
        if (if-eqz(v2)) goto L_17;
      L_17:
      L_18:
        if (if-eqz(v3)) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(v4)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v5)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(v6)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(v7)) goto L_43;
      L_43:
      L_45:
        if (if-eqz(v8)) goto L_4c;
      L_4c:
      L_4e:
        if (if-eqz(v9)) goto L_55;
      L_55:
      L_57:
        if (if-eqz(v10)) goto L_5e;
      L_5e:
      L_60:
        if (if-eqz(v11)) goto L_67;
      L_67:
      L_69:
        if (if-eqz(p14)) goto L_8a;
      L_71:
      L_8a:
      L_8d:
        p0.copy(productIDs, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p11);
        return ReceiptInfo.copy(..);
    }

    public static void getDuration$annotations() {
        return;
    }

    public static void getPeriod$annotations() {
        return;
    }

    public static void getPresentedOfferingContext$annotations() {
        return;
    }

    public static void getReplacementMode$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(ReceiptInfo p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, v2, productIDs);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(purchaseTime)) goto L_1f;
      L_17:
        p1.A(p2, 1, uj3.a, purchaseTime);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(presentedOfferingContext)) goto L_32;
      L_2a:
        p1.A(p2, 2, PresentedOfferingContextSerializer.INSTANCE, presentedOfferingContext);
      L_32:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_39;
      L_39:
        if (if-eqz(price)) goto L_45;
      L_3d:
        p1.A(p2, 3, ze1.a, price);
      L_45:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4c;
      L_4c:
        if (if-eqz(formattedPrice)) goto L_58;
      L_50:
        p1.A(p2, 4, bw5.a, formattedPrice);
      L_58:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5f;
      L_5f:
        if (if-eqz(currency)) goto L_6b;
      L_63:
        p1.A(p2, 5, bw5.a, currency);
      L_6b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_72;
      L_72:
        if (if-eqz(period)) goto L_7e;
      L_76:
        p1.A(p2, 6, PeriodSerializer.INSTANCE, period);
      L_7e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_85;
      L_85:
        if (if-eqz(pricingPhases)) goto L_93;
      L_89:
        p1.A(p2, 7, period, pricingPhases);
      L_93:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9a;
      L_9a:
        if (if-eqz(replacementMode)) goto L_a7;
      L_9e:
        p1.A(p2, 8, ReplacementModeSerializer.INSTANCE, replacementMode);
      L_a7:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ae;
      L_ae:
        Intrinsics.c(platformProductIds, EmptyList.d);
        if (if-nez(Intrinsics.c(..))) goto L_c3;
      L_b8:
        p1.V(p2, 9, ReceiptInfo.$childSerializers, platformProductIds);
      L_c3:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ca;
      L_ca:
        if (if-eqz(sdkOriginated)) goto L_d5;
      L_ce:
        p1.T(p2, 10, sdkOriginated);
      L_d5:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_dc;
      L_dc:
        if (if-eqz(storeUserID)) goto L_e9;
      L_e0:
        p1.A(p2, 11, bw5.a, storeUserID);
      L_e9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f0;
      L_f0:
        if (if-eqz(marketplace)) goto L_fd;
      L_f4:
        p1.A(p2, 12, bw5.a, marketplace);
      L_fd:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_104;
      L_104:
        if (if-eqz(period)) goto L_119;
        period.getIso8601();
        if (if-eqz(Period.getIso8601(..))) goto L_119;
        Period.getIso8601(..).length();
        if (if-nez(String.length(..))) goto L_118;
      L_118:
      L_119:
        Intrinsics.c(duration, Period.getIso8601(..));
        if (if-nez(Intrinsics.c(..))) goto L_128;
      L_11f:
        p1.A(p2, 13, bw5.a, duration);
      L_128:
        return;
    }

    public final List component1() {
        return productIDs;
    }

    public final List component10() {
        return platformProductIds;
    }

    public final boolean component11() {
        return sdkOriginated;
    }

    public final String component12() {
        return storeUserID;
    }

    public final String component13() {
        return marketplace;
    }

    public final Long component2() {
        return purchaseTime;
    }

    public final PresentedOfferingContext component3() {
        return presentedOfferingContext;
    }

    public final Double component4() {
        return price;
    }

    public final String component5() {
        return formattedPrice;
    }

    public final String component6() {
        return currency;
    }

    public final Period component7() {
        return period;
    }

    public final List component8() {
        return pricingPhases;
    }

    public final ReplacementMode component9() {
        return replacementMode;
    }

    public final ReceiptInfo copy(List p0, Long p1, PresentedOfferingContext p2, Double p3, String p4, String p5, Period p6, List p7, ReplacementMode p8, List p9, boolean p10, String p11, String p12) {
        p0.getClass();
        p9.getClass();
        new ReceiptInfo(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return new ReceiptInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productIDs, productIDs);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(purchaseTime, purchaseTime);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(formattedPrice, formattedPrice);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(currency, currency);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(period, period);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(pricingPhases, pricingPhases);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(replacementMode, replacementMode);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(platformProductIds, platformProductIds);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        if (if-eq(sdkOriginated, sdkOriginated)) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(storeUserID, storeUserID);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(marketplace, marketplace);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        return 1;
    }

    public final String getCurrency() {
        return currency;
    }

    public final String getDuration() {
        return duration;
    }

    public final String getFormattedPrice() {
        return formattedPrice;
    }

    public final String getMarketplace() {
        return marketplace;
    }

    public final Period getPeriod() {
        return period;
    }

    public final List getPlatformProductIds() {
        return platformProductIds;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final Double getPrice() {
        return price;
    }

    public final List getPricingPhases() {
        return pricingPhases;
    }

    public final List getProductIDs() {
        return productIDs;
    }

    public final Long getPurchaseTime() {
        return purchaseTime;
    }

    public final ReplacementMode getReplacementMode() {
        return replacementMode;
    }

    public final boolean getSdkOriginated() {
        return sdkOriginated;
    }

    public final String getStoreUserID() {
        return storeUserID;
    }

    public int hashCode() {
        productIDs.hashCode();
        if (if-nez(purchaseTime)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(presentedOfferingContext)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(price)) goto L_28;
      L_28:
        0.hashCode();
      L_2c:
        if (if-nez(formattedPrice)) goto L_34;
      L_34:
        0.hashCode();
      L_38:
        if (if-nez(currency)) goto L_40;
      L_40:
        0.hashCode();
      L_44:
        if (if-nez(period)) goto L_4c;
      L_4c:
        0.hashCode();
      L_50:
        if (if-nez(pricingPhases)) goto L_58;
      L_58:
        0.hashCode();
      L_5c:
        if (if-nez(replacementMode)) goto L_64;
      L_64:
        0.hashCode();
      L_68:
        xp5.d(Object.hashCode(..), 31, platformProductIds);
        xp5.e(xp5.d(..), 31, sdkOriginated);
        if (if-nez(storeUserID)) goto L_7c;
      L_7c:
        0.hashCode();
      L_80:
        if (if-nez(marketplace)) goto L_87;
      L_87:
        marketplace.hashCode();
      L_8b:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("ReceiptInfo(productIDs=");
        new StringBuilder(..).append(productIDs);
        new StringBuilder(..).append(", purchaseTime=");
        new StringBuilder(..).append(purchaseTime);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", formattedPrice=");
        new StringBuilder(..).append(formattedPrice);
        new StringBuilder(..).append(", currency=");
        new StringBuilder(..).append(currency);
        new StringBuilder(..).append(", period=");
        new StringBuilder(..).append(period);
        new StringBuilder(..).append(", pricingPhases=");
        new StringBuilder(..).append(pricingPhases);
        new StringBuilder(..).append(", replacementMode=");
        new StringBuilder(..).append(replacementMode);
        new StringBuilder(..).append(", platformProductIds=");
        new StringBuilder(..).append(platformProductIds);
        new StringBuilder(..).append(", sdkOriginated=");
        new StringBuilder(..).append(sdkOriginated);
        new StringBuilder(..).append(", storeUserID=");
        new StringBuilder(..).append(storeUserID);
        new StringBuilder(..).append(", marketplace=");
        sx2.r(new StringBuilder(..), marketplace, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.ReceiptInfoKt
// ============================================================
package com.revenuecat.purchases.common;

public final class ReceiptInfoKt {
    public static final PlatformProductId access$platformProductId(StoreProduct p0) {
        ReceiptInfoKt.platformProductId(p0);
        return ReceiptInfoKt.platformProductId(..);
    }

    public static final PlatformProductId access$platformProductId(SubscriptionOption p0) {
        ReceiptInfoKt.platformProductId(p0);
        return ReceiptInfoKt.platformProductId(..);
    }

    private static final PlatformProductId platformProductId(StoreProduct p0) {
        p0.getId();
        new PlatformProductId(StoreProduct.getId(..));
        return new PlatformProductId(..);
    }

    private static final PlatformProductId platformProductId(SubscriptionOption p0) {
        if (if-eqz(v0)) goto L_18;
        p0.getProductId();
        p0.getBasePlanId();
        p0.getOfferId();
        new GooglePlatformProductId(GoogleSubscriptionOption.getProductId(..), GoogleSubscriptionOption.getBasePlanId(..), GoogleSubscriptionOption.getOfferId(..));
        return new GooglePlatformProductId(..);
      L_18:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.ReplaceProductInfo
// ============================================================
package com.revenuecat.purchases.common;

public final class ReplaceProductInfo {
    private final StoreTransaction oldPurchase;
    private final ReplacementMode replacementMode;

    public ReplaceProductInfo(StoreTransaction p0, ReplacementMode p1) {
        p0.getClass();
        new Object();
        oldPurchase = p0;
        replacementMode = p1;
        return;
    }

    public ReplaceProductInfo(StoreTransaction p0, ReplacementMode p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new ReplaceProductInfo(p0, 0);
        return;
    }

    public static ReplaceProductInfo copy$default(ReplaceProductInfo p0, StoreTransaction p1, ReplacementMode p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(oldPurchase, replacementMode);
        return ReplaceProductInfo.copy(..);
    }

    public final StoreTransaction component1() {
        return oldPurchase;
    }

    public final ReplacementMode component2() {
        return replacementMode;
    }

    public final ReplaceProductInfo copy(StoreTransaction p0, ReplacementMode p1) {
        p0.getClass();
        new ReplaceProductInfo(p0, p1);
        return new ReplaceProductInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(oldPurchase, oldPurchase);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(replacementMode, replacementMode);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final StoreTransaction getOldPurchase() {
        return oldPurchase;
    }

    public final ReplacementMode getReplacementMode() {
        return replacementMode;
    }

    public int hashCode() {
        oldPurchase.hashCode();
        if (if-nez(replacementMode)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return StoreTransaction.hashCode(..);
    }

    public String toString() {
        new StringBuilder("ReplaceProductInfo(oldPurchase=");
        new StringBuilder(..).append(oldPurchase);
        new StringBuilder(..).append(", replacementMode=");
        new StringBuilder(..).append(replacementMode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.RequestResponseListener
// ============================================================
package com.revenuecat.purchases.common;

public abstract class RequestResponseListener {
    public abstract void onRequestResponse(String p0, String p1, Map p2, String p3, int p4, Map p5, String p6) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedConstants
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedConstants {
    public static final SharedConstants INSTANCE = null;
    public static final double MICRO_MULTIPLIER = 1000000.0;
    public static final String RC_CUSTOMER_CENTER_TAG = "rc-customer-center";

    static <clinit>() {
        new SharedConstants();
        INSTANCE = new SharedConstants(..);
        return;
    }

    private SharedConstants() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedPreferencesManager {
    public static final SharedPreferencesManager$Companion Companion = null;
    public static final int EXPECTED_VERSION = 1;
    public static final String EXPECTED_VERSION_KEY = "com.revenuecat.purchases.shared_preferences_version";
    public static final String SHARED_PREFERENCES_PREFIX = "com.revenuecat.purchases.";
    private final y63 legacySharedPreferences;
    private final SharedPreferences revenueCatSharedPreferences;

    static <clinit>() {
        new SharedPreferencesManager$Companion(0);
        Companion = new SharedPreferencesManager$Companion(..);
        return;
    }

    public SharedPreferencesManager(Context p0, SharedPreferences p1, y63 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        revenueCatSharedPreferences = p1;
        legacySharedPreferences = p2;
        return;
    }

    public SharedPreferencesManager(Context p0, SharedPreferences p1, y63 p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_e;
        p0.getSharedPreferences("com_revenuecat_purchases_preferences", 0);
        Context.getSharedPreferences(..).getClass();
      L_e:
        if (if-eqz(p3)) goto L_1b;
        new SharedPreferencesManager$1(p0);
        a.b(new SharedPreferencesManager$1(..));
      L_1b:
        new SharedPreferencesManager(p0, Context.getSharedPreferences(..), a.b(..));
        return;
    }

    private final void ensureMigrated() {
        SharedPreferencesManager.hasRevenueCatVersion();
        if (if-nez(SharedPreferencesManager.hasRevenueCatVersion(..))) goto L_4a;
        legacySharedPreferences.getValue();
        y63.getValue(..).getAll();
        SharedPreferences.getAll(..).keySet();
        new ArrayList();
        Map.keySet(..).iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3e;
        Iterable.iterator(..).next();
        Iterator.next(..).getClass();
        d.t(Iterator.next(..), "com.revenuecat.purchases.", 0);
        if (if-eqz(d.t(..))) goto L_21;
        new ArrayList(..).add(Iterator.next(..));
      L_3e:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_47;
        SharedPreferencesManager.performMigration(SharedPreferences.getAll(..), new ArrayList(..));
      L_47:
        SharedPreferencesManager.updateSharedPreferencesVersion();
      L_4a:
        return;
    }

    private final boolean hasRevenueCatVersion() {
        revenueCatSharedPreferences.contains("com.revenuecat.purchases.shared_preferences_version");
        return SharedPreferences.contains(..);
    }

    private final boolean migratePreferenceValue(Object p0, SharedPreferences$Editor p1, String p2) {
        if (if-eqz(v1)) goto L_11;
        p1.putString(p2, p0);
        return 1;
      L_11:
        if (if-eqz(v1)) goto L_1f;
        p0.booleanValue();
        p1.putBoolean(p2, Boolean.booleanValue(..));
        return 1;
      L_1f:
        if (if-eqz(v1)) goto L_2d;
        Boolean.booleanValue(..).intValue();
        p1.putInt(p2, Number.intValue(..));
        return 1;
      L_2d:
        if (if-eqz(v1)) goto L_3b;
        Number.intValue(..).longValue();
        p1.putLong(p2, Number.longValue(..), v4);
        return 1;
      L_3b:
        if (if-eqz(v1)) goto L_49;
        Number.intValue(..).floatValue();
        p1.putFloat(p2, Number.floatValue(..));
        return 1;
      L_49:
        if (if-eqz(v1)) goto L_53;
        p1.putStringSet(p2, Number.floatValue(..));
        return 1;
      L_53:
        new SharedPreferencesManager$migratePreferenceValue$$inlined$log$1(LogIntent.WARNING, p2, Number.floatValue(..));
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_137:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_25b:
        return 0;
      L_25c:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Failed to migrate preference with key due to type casting: ");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), StringBuilder.toString(..));
        return 0;
    }

    private final void performMigration(Map p0, List p1) {
        new SharedPreferencesManager$performMigration$$inlined$log$1(LogIntent.DEBUG);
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
        new SharedPreferencesManager$performMigration$$inlined$log$2(LogIntent.DEBUG, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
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
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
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
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_386;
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
        if (if-gtz(Enum.compareTo(..))) goto L_386;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_386:
        revenueCatSharedPreferences.edit();
        SharedPreferences.edit(..).getClass();
        p1.iterator();
      L_393:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3a7;
        List.iterator(..).next();
        p0.get(Iterator.next(..));
        SharedPreferencesManager.migratePreferenceValue(Map.get(..), SharedPreferences.edit(..), Iterator.next(..));
      L_3a7:
        SharedPreferences.edit(..).apply();
        new SharedPreferencesManager$performMigration$$inlined$log$3(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_567;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_567:
        return;
    }

    private final void updateSharedPreferencesVersion() {
        revenueCatSharedPreferences.edit();
        SharedPreferences.edit(..).getClass();
        SharedPreferences.edit(..).putInt("com.revenuecat.purchases.shared_preferences_version", 1);
        SharedPreferences.edit(..).apply();
        return;
    }

    public final SharedPreferences getSharedPreferences() {
        SharedPreferencesManager.ensureMigrated();
        return revenueCatSharedPreferences;
        throw v0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.StorePlatformKt
// ============================================================
package com.revenuecat.purchases.common;

public final class StorePlatformKt {
    public static final String getPlatformName(Store p0) {
        p0.getClass();
        p0.ordinal();
        if (if-ne(Enum.ordinal(..), 1)) goto L_11;
        return "amazon";
      L_11:
        return "android";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SubscriberAttributeError
// ============================================================
package com.revenuecat.purchases.common;

public final class SubscriberAttributeError {
    private final String keyName;
    private final String message;

    public SubscriberAttributeError(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        keyName = p0;
        message = p1;
        return;
    }

    public static SubscriberAttributeError copy$default(SubscriberAttributeError p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(keyName, message);
        return SubscriberAttributeError.copy(..);
    }

    public final String component1() {
        return keyName;
    }

    public final String component2() {
        return message;
    }

    public final SubscriberAttributeError copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new SubscriberAttributeError(p0, p1);
        return new SubscriberAttributeError(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(keyName, keyName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(message, message);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getKeyName() {
        return keyName;
    }

    public final String getMessage() {
        return message;
    }

    public int hashCode() {
        keyName.hashCode();
        message.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SubscriberAttributeError(keyName=");
        new StringBuilder(..).append(keyName);
        new StringBuilder(..).append(", message=");
        sx2.r(new StringBuilder(..), message, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.UtilsKt
// ============================================================
package com.revenuecat.purchases.common;

public final class UtilsKt {
    public static final Locale getLocale(Context p0) {
        p0.getClass();
        p0.getResources();
        Context.getResources(..).getConfiguration();
        Resources.getConfiguration(..).getLocales();
        Configuration.getLocales(..).get(0);
        return LocaleList.get(..);
    }

    public static final String getPlayServicesVersionName(Context p0) {
        p0.getClass();
        UtilsKt.packageVersionName(p0, "com.google.android.gms");
        return UtilsKt.packageVersionName(..);
    }

    public static final String getPlayStoreVersionName(Context p0) {
        p0.getClass();
        UtilsKt.packageVersionName(p0, "com.android.vending");
        return UtilsKt.packageVersionName(..);
    }

    public static final String getVersionName(Context p0) {
        p0.getClass();
        p0.getPackageManager();
        p0.getPackageName();
        Context.getPackageManager(..).getPackageInfo(Context.getPackageName(..), 0);
        return versionName;
    }

    public static final boolean isDeviceProtectedStorageCompat(Context p0) {
        p0.getClass();
        p0.isDeviceProtectedStorage();
        return Context.isDeviceProtectedStorage(..);
    }

    public static final String md5Hex(byte[] p0) {
        p0.getClass();
        MessageDigest.getInstance("MD5");
        MessageDigest.getInstance(..).digest(p0);
        MessageDigest.digest(..).getClass();
        ChecksumKt.toHexString(MessageDigest.digest(..));
        return ChecksumKt.toHexString(..);
    }

    private static final String packageVersionName(Context p0, String p1) {
        p0.getPackageManager();
        Context.getPackageManager(..).getPackageInfo(p1, 0);
        return versionName;
        return 0;
    }

    public static final String sha1(String p0) {
        p0.getClass();
        MessageDigest.getInstance("SHA-1");
        p0.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        MessageDigest.getInstance(..).digest(String.getBytes(..));
        Base64.encode(MessageDigest.digest(..), 2);
        Base64.encode(..).getClass();
        new String(Base64.encode(..), Charsets.UTF_8);
        return new String(..);
    }

    public static final String sha256(String p0) {
        p0.getClass();
        MessageDigest.getInstance("SHA-256");
        p0.getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        MessageDigest.getInstance(..).digest(String.getBytes(..));
        Base64.encode(MessageDigest.digest(..), 2);
        Base64.encode(..).getClass();
        new String(Base64.encode(..), Charsets.UTF_8);
        return new String(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.AppConfig$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class AppConfig$Companion {
    private AppConfig$Companion() {
        new Object();
        return;
    }

    public AppConfig$Companion(DefaultConstructorMarker p0) {
        new AppConfig$Companion();
        return;
    }

    public final URL getAdEventsURL() {
        AppConfig.access$getAdEventsURL$cp();
        return AppConfig.access$getAdEventsURL$cp(..);
    }

    public final URL getDiagnosticsURL() {
        AppConfig.access$getDiagnosticsURL$cp();
        return AppConfig.access$getDiagnosticsURL$cp(..);
    }

    public final URL getFallbackURL() {
        AppConfig.access$getFallbackURL$cp();
        return AppConfig.access$getFallbackURL$cp(..);
    }

    public final URL getPaywallEventsURL() {
        AppConfig.access$getPaywallEventsURL$cp();
        return AppConfig.access$getPaywallEventsURL$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.AppConfig$baseURL$lambda$1$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class AppConfig$baseURL$lambda$1$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public AppConfig$baseURL$lambda$1$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AppConfig$baseURL$lambda$1$$inlined$log$1.invoke();
        return AppConfig$baseURL$lambda$1$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Purchases is being configured using a proxy for RevenueCat");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$Companion {
    private Backend$Companion() {
        new Object();
        return;
    }

    public Backend$Companion(DefaultConstructorMarker p0) {
        new Backend$Companion();
        return;
    }

    public static void getJson$purchases_defaultsRelease$annotations() {
        return;
    }

    public final xu2 getJson$purchases_defaultsRelease() {
        Backend.access$getJson$cp();
        return Backend.access$getJson$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$Companion$json$1
// ============================================================
package com.revenuecat.purchases.common;

final class Backend$Companion$json$1 extends Lambda {
    public static final Backend$Companion$json$1 INSTANCE;

    static <clinit>() {
        new Backend$Companion$json$1();
        INSTANCE = new Backend$Companion$json$1(..);
        return;
    }

    public Backend$Companion$json$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        Backend$Companion$json$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(gv2 p0) {
        p0.getClass();
        c = 1;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$aliasUsers$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$aliasUsers$call$1 extends Dispatcher$AsyncCall {
    final List $cacheKey;
    final String $newAppUserID;
    final String $oldAppUserID;
    final Backend this$0;

    public Backend$aliasUsers$call$1(String p0, String p1, Backend p2, List p3) {
        $oldAppUserID = p0;
        $newAppUserID = p1;
        this$0 = p2;
        $cacheKey = p3;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        new Pair("app_user_id", $oldAppUserID);
        new Pair("new_app_user_id", $newAppUserID);
        c.f(Pair.<init>(..));
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        new Endpoint$AliasUsers($oldAppUserID);
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), new Endpoint$AliasUsers(..), c.f(..), 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_37;
        this$0.getAliasCallbacks();
        Backend.getAliasCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_33;
        Map.remove(..).iterator();
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Iterable.iterator(..).next();
        d.invoke();
      L_33:
        return;
        throw Iterable.iterator(..);
      L_37:
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Iterable.iterator(..).onError(ErrorsKt.toPurchasesError(..));
        return;
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getAliasCallbacks();
        Backend.getAliasCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getCustomerCenterConfig$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getCustomerCenterConfig$call$1 extends Dispatcher$AsyncCall {
    final Endpoint$GetCustomerCenterConfig $endpoint;
    final String $path;
    final Backend this$0;

    public Backend$getCustomerCenterConfig$call$1(Backend p0, Endpoint$GetCustomerCenterConfig p1, String p2) {
        this$0 = p0;
        $endpoint = p1;
        $path = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getCustomerCenterCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_7b;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7b;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_70;
        Backend.Companion.getJson$purchases_defaultsRelease();
        p0.getPayloadText();
        Object.getClass();
        CustomerCenterRoot.Companion.serializer();
        xu2.b(HTTPResult.getPayloadText(..), CustomerCenterRoot$Companion.serializer(..));
        xu2.b(..).getCustomerCenter();
        d.invoke(CustomerCenterRoot.getCustomerCenter(..));
      L_5a:
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_65:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_70:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_7b:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getCustomerCenterCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getCustomerInfo$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getCustomerInfo$call$1 extends Dispatcher$AsyncCall {
    final BackgroundAwareCallbackCacheKey $cacheKey;
    final Endpoint$GetCustomerInfo $endpoint;
    final Backend this$0;

    public Backend$getCustomerInfo$call$1(Backend p0, Endpoint$GetCustomerInfo p1, BackgroundAwareCallbackCacheKey p2) {
        this$0 = p0;
        $endpoint = p1;
        $cacheKey = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getCallbacks();
        Backend.getCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_65;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_65;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_3f;
        CustomerInfoFactory.INSTANCE.buildCustomerInfo(p0);
        d.invoke(CustomerInfoFactory.buildCustomerInfo(..));
      L_3f:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        Boolean.valueOf(RCHTTPStatusCodes.isServerError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), Boolean.valueOf(..));
      L_58:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), Boolean.FALSE);
      L_65:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getCallbacks();
        Backend.getCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2f;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Iterable.iterator(..).next();
        e.invoke(p0, Boolean.FALSE);
      L_2f:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getOfferings$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getOfferings$call$1 extends Dispatcher$AsyncCall {
    final BackgroundAwareCallbackCacheKey $cacheKey;
    final Endpoint$GetOfferings $endpoint;
    final Backend this$0;

    public Backend$getOfferings$call$1(Backend p0, Endpoint$GetOfferings p1, BackgroundAwareCallbackCacheKey p2) {
        this$0 = p0;
        $endpoint = p1;
        $cacheKey = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getOfferingsCallbacks();
        Backend.getOfferingsCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_6d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6d;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_51;
        p0.getBody();
        HTTPResponseOriginalSourceKt.getOriginalDataSource(p0);
        p0.getPayloadText();
        d.invoke(HTTPResult.getBody(..), HTTPResponseOriginalSourceKt.getOriginalDataSource(..), HTTPResult.getPayloadText(..));
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), GetOfferingsErrorHandlingBehavior.SHOULD_FALLBACK_TO_CACHED_OFFERINGS);
      L_51:
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-eqz(RCHTTPStatusCodes.isServerError(..))) goto L_60;
      L_60:
      L_62:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), GetOfferingsErrorHandlingBehavior.SHOULD_NOT_FALLBACK);
      L_6d:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getOfferingsCallbacks();
        Backend.getOfferingsCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2f;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Iterable.iterator(..).next();
        e.invoke(p0, GetOfferingsErrorHandlingBehavior.SHOULD_FALLBACK_TO_CACHED_OFFERINGS);
      L_2f:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getProductEntitlementMapping$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getProductEntitlementMapping$call$1 extends Dispatcher$AsyncCall {
    final Endpoint$GetProductEntitlementMapping $endpoint;
    final String $path;
    final Backend this$0;

    public Backend$getProductEntitlementMapping$call$1(Backend p0, Endpoint$GetProductEntitlementMapping p1, String p2) {
        this$0 = p0;
        $endpoint = p1;
        $path = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getProductEntitlementCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_58;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_58;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_4d;
        p0.getBody();
        ProductEntitlementMapping.Companion.fromNetwork$purchases_defaultsRelease(HTTPResult.getBody(..), p0);
        d.invoke(ProductEntitlementMapping$Companion.fromNetwork$purchases_defaultsRelease(..));
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_4d:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_58:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getProductEntitlementCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getRemoteConfig$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getRemoteConfig$call$1 extends Dispatcher$AsyncCall {
    final URL $baseURL;
    final Map $body;
    final BackgroundAwareCallbackCacheKey $cacheKey;
    final Endpoint$GetRemoteConfig $endpoint;
    final Map $requestHeaders;
    final Backend this$0;

    public Backend$getRemoteConfig$call$1(Backend p0, URL p1, Endpoint$GetRemoteConfig p2, Map p3, Map p4, BackgroundAwareCallbackCacheKey p5) {
        this$0 = p0;
        $baseURL = p1;
        $endpoint = p2;
        $body = p3;
        $requestHeaders = p4;
        $cacheKey = p5;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), $baseURL, $endpoint, $body, 0, $requestHeaders, 0, 0, 0, 224, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getRemoteConfigCallbacks();
        Backend.getRemoteConfigCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_af;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_af;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_88;
        p0.getResponseCode();
        if (if-ne(HTTPResult.getResponseCode(..), 204)) goto L_48;
        p0.getRequestDate();
        p0.getVerificationResult();
        d.invoke(0, HTTPResult.getRequestDate(..), HTTPResult.getVerificationResult(..));
      L_48:
        p0.getPayload();
        if (if-nez(0)) goto L_62;
        new PurchasesError(PurchasesErrorCode.UnknownError, "Expected an RC Container Format payload for remote config.");
        LogUtilsKt.errorLog(new PurchasesError(..));
        HTTPResult.getRequestDate(..).invoke(new PurchasesError(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_62:
        HTTPResult$Payload$RCFormat.getBytes();
        RCContainer.Companion.parse(HTTPResult$Payload$RCFormat.getBytes(..));
        p0.getRequestDate();
        p0.getVerificationResult();
        new PurchasesError(..).invoke(RCContainer$Companion.parse(..), HTTPResult.getRequestDate(..), HTTPResult.getVerificationResult(..));
        ErrorsKt.toPurchasesError(new PurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        HTTPResult.getRequestDate(..).invoke(ErrorsKt.toPurchasesError(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_88:
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isSuccessful(HTTPResult.getResponseCode(..));
        if (if-nez(RCHTTPStatusCodes.isSuccessful(..))) goto L_a1;
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-nez(RCHTTPStatusCodes.isServerError(..))) goto L_a1;
      L_a1:
      L_a3:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        HTTPResult.getRequestDate(..).invoke(ErrorsKt.toPurchasesError(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_af:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getRemoteConfigCallbacks();
        Backend.getRemoteConfigCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2f;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Iterable.iterator(..).next();
        e.invoke(p0, GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_2f:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getRemoteConfigFallback$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getRemoteConfigFallback$call$1 extends Dispatcher$AsyncCall {
    final BackgroundAwareCallbackCacheKey $cacheKey;
    final Endpoint$GetRemoteConfigFallback $endpoint;
    final URL $fallbackURL;
    final Backend this$0;

    public Backend$getRemoteConfigFallback$call$1(Backend p0, URL p1, Endpoint$GetRemoteConfigFallback p2, BackgroundAwareCallbackCacheKey p3) {
        this$0 = p0;
        $fallbackURL = p1;
        $endpoint = p2;
        $cacheKey = p3;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), $fallbackURL, $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, 0, 0, 224, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getRemoteConfigFallbackCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_85;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_85;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_5f;
        p0.getPayloadText();
        HTTPResult.getPayloadText(..).getClass();
        HTTPResult.getPayloadText(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        RemoteConfiguration.Companion.parse(String.getBytes(..));
        p0.getVerificationResult();
        d.invoke(RemoteConfiguration$Companion.parse(..), HTTPResult.getVerificationResult(..));
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_5f:
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isSuccessful(HTTPResult.getResponseCode(..));
        if (if-nez(RCHTTPStatusCodes.isSuccessful(..))) goto L_78;
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-nez(RCHTTPStatusCodes.isServerError(..))) goto L_78;
      L_78:
      L_7a:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_85:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getRemoteConfigFallbackCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2f;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2f;
        Iterable.iterator(..).next();
        e.invoke(p0, GetRemoteConfigErrorHandlingBehavior.SHOULD_RETRY);
      L_2f:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getRewardVerificationResult$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getRewardVerificationResult$call$1 extends Dispatcher$AsyncCall {
    final BackgroundAwareCallbackCacheKey $cacheKey;
    final Endpoint$GetRewardVerification $endpoint;
    final Backend this$0;

    public Backend$getRewardVerificationResult$call$1(Backend p0, Endpoint$GetRewardVerification p1, BackgroundAwareCallbackCacheKey p2) {
        this$0 = p0;
        $endpoint = p1;
        $cacheKey = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getRewardVerificationResultCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_95;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_95;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_7b;
        Backend.Companion.getJson$purchases_defaultsRelease();
        p0.getPayloadText();
        Object.getClass();
        RewardVerificationResponse.Companion.serializer();
        xu2.b(HTTPResult.getPayloadText(..), RewardVerificationResponse$Companion.serializer(..));
        xu2.b(..).toRewardVerificationPollStatus();
        d.invoke(RewardVerificationResponse.toRewardVerificationPollStatus(..));
      L_5b:
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        new RewardVerificationError(ErrorsKt.toPurchasesError(..), 0);
        e.invoke(new RewardVerificationError(..));
      L_6b:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        new RewardVerificationError(ErrorsKt.toPurchasesError(..), 0);
        e.invoke(new RewardVerificationError(..));
      L_7b:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        new RewardVerificationError(ErrorsKt.toPurchasesError(..), RCHTTPStatusCodes.isServerError(..));
        e.invoke(new RewardVerificationError(..));
      L_95:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getRewardVerificationResultCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_33;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Iterable.iterator(..).next();
        new RewardVerificationError(p0, 0);
        e.invoke(new RewardVerificationError(..));
      L_33:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getVirtualCurrencies$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getVirtualCurrencies$call$1 extends Dispatcher$AsyncCall {
    final BackgroundAwareCallbackCacheKey $cacheKey;
    final Endpoint$GetVirtualCurrencies $endpoint;
    final Backend this$0;

    public Backend$getVirtualCurrencies$call$1(Backend p0, Endpoint$GetVirtualCurrencies p1, BackgroundAwareCallbackCacheKey p2) {
        this$0 = p0;
        $endpoint = p1;
        $cacheKey = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getVirtualCurrenciesCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_6f;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6f;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_64;
        VirtualCurrenciesFactory.INSTANCE.buildVirtualCurrencies(p0);
        d.invoke(VirtualCurrenciesFactory.buildVirtualCurrencies(..));
      L_43:
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_4e:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_59:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_64:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_6f:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getVirtualCurrenciesCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$getWebBillingProducts$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$getWebBillingProducts$call$1 extends Dispatcher$AsyncCall {
    final Endpoint$WebBillingGetProducts $endpoint;
    final String $path;
    final Backend this$0;

    public Backend$getWebBillingProducts$call$1(Backend p0, Endpoint$WebBillingGetProducts p1, String p2) {
        this$0 = p0;
        $endpoint = p1;
        $path = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, 0, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getWebBillingProductsCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_77;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_77;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_6c;
        Backend.Companion.getJson$purchases_defaultsRelease();
        p0.getPayloadText();
        Object.getClass();
        WebBillingProductsResponse.Companion.serializer();
        xu2.b(HTTPResult.getPayloadText(..), WebBillingProductsResponse$Companion.serializer(..));
        d.invoke(xu2.b(..));
      L_56:
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_61:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_6c:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_77:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getWebBillingProductsCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$logIn$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$logIn$call$1 extends Dispatcher$AsyncCall {
    final String $appUserID;
    final List $cacheKey;
    final String $newAppUserID;
    final Backend this$0;

    public Backend$logIn$call$1(String p0, String p1, Backend p2, List p3) {
        $appUserID = p0;
        $newAppUserID = p1;
        this$0 = p2;
        $cacheKey = p3;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        new Pair("app_user_id", $appUserID);
        new Pair("new_app_user_id", $newAppUserID);
        c.f(Pair.<init>(..));
        new Pair("app_user_id", $appUserID);
        new Pair("new_app_user_id", $newAppUserID);
        b.j(Pair.<init>(..));
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), Endpoint$LogIn.INSTANCE, c.f(..), b.j(..), BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_6a;
        this$0.getIdentifyCallbacks();
        Backend.getIdentifyCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_66;
        Map.remove(..).iterator();
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_66;
        Iterable.iterator(..).next();
        p0.getResponseCode();
        if (if-ne(HTTPResult.getResponseCode(..), 201)) goto L_3d;
      L_3d:
      L_3e:
        p0.getBody();
        HTTPResult.getBody(..).length();
        if (if-lez(JSONObject.length(..))) goto L_56;
        CustomerInfoFactory.INSTANCE.buildCustomerInfo(p0);
        Boolean.valueOf(0);
        d.invoke(CustomerInfoFactory.buildCustomerInfo(..), Boolean.valueOf(..));
      L_56:
        new PurchasesError(PurchasesErrorCode.UnknownError, 0, 2, 0);
        LogUtilsKt.errorLog(new PurchasesError(..));
        Function1.invoke(new PurchasesError(..));
      L_66:
        return;
        throw Iterable.iterator(..);
      L_6a:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Iterable.iterator(..).onError(ErrorsKt.toPurchasesError(..));
        return;
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getIdentifyCallbacks();
        Backend.getIdentifyCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$postCreateSupportTicket$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$postCreateSupportTicket$call$1 extends Dispatcher$AsyncCall {
    final Map $body;
    final Endpoint$PostCreateSupportTicket $endpoint;
    final String $path;
    final Backend this$0;

    public Backend$postCreateSupportTicket$call$1(Backend p0, Endpoint$PostCreateSupportTicket p1, Map p2, String p3) {
        this$0 = p0;
        $endpoint = p1;
        $body = p2;
        $path = p3;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, $body, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getCreateSupportTicketCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_6b;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6b;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_60;
        p0.getBody();
        HTTPResult.getBody(..).optBoolean("sent", 0);
        Boolean.valueOf(JSONObject.optBoolean(..));
        d.invoke(Boolean.valueOf(..));
      L_4a:
        ErrorsKt.toPurchasesError(d);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_55:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_60:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..));
      L_6b:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getCreateSupportTicketCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$postDiagnostics$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$postDiagnostics$call$1 extends Dispatcher$AsyncCall {
    final Map $body;
    final List $cacheKey;
    final Backend this$0;

    public Backend$postDiagnostics$call$1(Backend p0, Map p1, List p2) {
        this$0 = p0;
        $body = p1;
        $cacheKey = p2;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        AppConfig.Companion.getDiagnosticsURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig$Companion.getDiagnosticsURL(..), Endpoint$PostDiagnostics.INSTANCE, $body, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getDiagnosticsCallbacks();
        Backend.getDiagnosticsCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_5f;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5f;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_3b;
        p0.getBody();
        d.invoke(HTTPResult.getBody(..));
      L_3b:
        ErrorsKt.toPurchasesError(p0);
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-nez(RCHTTPStatusCodes.isServerError(..))) goto L_56;
        ErrorsKt.toPurchasesError(..).getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.NetworkError)) goto L_54;
      L_54:
      L_56:
      L_57:
        Boolean.valueOf(1);
        HTTPResult.getBody(..).invoke(ErrorsKt.toPurchasesError(..), Boolean.valueOf(..));
      L_5f:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getDiagnosticsCallbacks();
        Backend.getDiagnosticsCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_3c;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3c;
        Iterable.iterator(..).next();
        p0.getCode();
        if (if-ne(PurchasesError.getCode(..), PurchasesErrorCode.NetworkError)) goto L_33;
      L_33:
      L_34:
        Boolean.valueOf(0);
        e.invoke(p0, Boolean.valueOf(..));
      L_3c:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$postEvents$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$postEvents$call$1 extends Dispatcher$AsyncCall {
    final URL $baseURL;
    final Map $body;
    final EventsRequest $paywallEventRequest;
    final Backend this$0;

    public Backend$postEvents$call$1(Backend p0, URL p1, Map p2, EventsRequest p3) {
        this$0 = p0;
        $baseURL = p1;
        $body = p2;
        $paywallEventRequest = p3;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), $baseURL, Endpoint$PostEvents.INSTANCE, $body, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getPaywallEventsCallbacks();
        $paywallEventRequest.getCacheKey();
        Map.remove(EventsRequest.getCacheKey(..));
        if (if-eqz(Map.remove(..))) goto L_51;
        Map.remove(..).iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_3b;
        d.invoke();
      L_3b:
        ErrorsKt.toPurchasesError(p0);
        p0.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isSynced(HTTPResult.getResponseCode(..));
        Boolean.valueOf(RCHTTPStatusCodes.isSynced(..));
        e.invoke(ErrorsKt.toPurchasesError(..), Boolean.valueOf(..));
      L_51:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getPaywallEventsCallbacks();
        $paywallEventRequest.getCacheKey();
        Map.remove(EventsRequest.getCacheKey(..));
        if (if-eqz(Map.remove(..))) goto L_33;
        Map.remove(..).iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Iterable.iterator(..).next();
        e.invoke(p0, Boolean.FALSE);
      L_33:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$postReceiptData$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$postReceiptData$call$1 extends Dispatcher$AsyncCall {
    final Map $body;
    final List $cacheKey;
    final Map $extraHeaders;
    final List $postFieldsToSign;
    final Backend this$0;

    public Backend$postReceiptData$call$1(Backend p0, Map p1, List p2, Map p3, List p4) {
        this$0 = p0;
        $body = p1;
        $postFieldsToSign = p2;
        $extraHeaders = p3;
        $cacheKey = p4;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        c.j(BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), $extraHeaders);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), Endpoint$PostReceipt.INSTANCE, $body, $postFieldsToSign, c.j(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getPostReceiptCallbacks();
        Backend.getPostReceiptCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_64;
        Map.remove(..).iterator();
      L_1b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_64;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_3f;
        PostReceiptResponseKt.buildPostReceiptResponse(p0);
        d.invoke(PostReceiptResponseKt.buildPostReceiptResponse(..));
      L_3f:
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        p0.getResponseCode();
        Backend.access$determinePostReceiptErrorHandlingBehavior(this$0, HTTPResult.getResponseCode(..), ErrorsKt.toPurchasesError(..));
        p0.getBody();
        e.invoke(ErrorsKt.toPurchasesError(..), Backend.access$determinePostReceiptErrorHandlingBehavior(..), HTTPResult.getBody(..));
      L_56:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        e.invoke(ErrorsKt.toPurchasesError(..), PostReceiptErrorHandlingBehavior.SHOULD_NOT_CONSUME, 0);
      L_64:
        return;
        throw this$0;
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getPostReceiptCallbacks();
        Backend.getPostReceiptCallbacks(..).remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_30;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        Iterable.iterator(..).next();
        e.invoke(p0, PostReceiptErrorHandlingBehavior.SHOULD_NOT_CONSUME, 0);
      L_30:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Backend$postRedeemWebPurchase$call$1
// ============================================================
package com.revenuecat.purchases.common;

public final class Backend$postRedeemWebPurchase$call$1 extends Dispatcher$AsyncCall {
    final Map $body;
    final Endpoint$PostRedeemWebPurchase $endpoint;
    final String $path;
    final Backend this$0;

    public Backend$postRedeemWebPurchase$call$1(Backend p0, Endpoint$PostRedeemWebPurchase p1, Map p2, String p3) {
        this$0 = p0;
        $endpoint = p1;
        $body = p2;
        $path = p3;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        Backend.access$getHttpClient$p(this$0);
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getBaseURL();
        Backend.access$getBackendHelper$p(this$0);
        BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease();
        Backend.access$getAppConfig$p(this$0);
        Backend.access$getAppConfig$p(..).getFallbackBaseURLs();
        HTTPClient.performRequest$default(Backend.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, $body, 0, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        this$0.getRedeemWebPurchaseCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_cc;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_cc;
        Iterable.iterator(..).next();
        BackendHelperKt.isSuccessful(p0);
        if (if-eqz(BackendHelperKt.isSuccessful(..))) goto L_3a;
        CustomerInfoFactory.INSTANCE.buildCustomerInfo(p0);
        new RedeemWebPurchaseListener$Result$Success(CustomerInfoFactory.buildCustomerInfo(..));
        Iterator.next(..).invoke(new RedeemWebPurchaseListener$Result$Success(..));
      L_3a:
        p0.getBackendErrorCode();
        BackendErrorCode.getValue();
        if (if-nez(HTTPResult.getBackendErrorCode(..))) goto L_47;
      L_47:
        HTTPResult.getBackendErrorCode(..).intValue();
        if (if-ne(Integer.intValue(..), BackendErrorCode.getValue(..))) goto L_53;
        Iterator.next(..).invoke(RedeemWebPurchaseListener$Result$InvalidToken.INSTANCE);
      L_53:
        BackendErrorCode.getValue();
        if (if-nez(RedeemWebPurchaseListener$Result$InvalidToken.INSTANCE)) goto L_5c;
      L_5c:
        Integer.intValue();
        if (if-ne(Integer.intValue(..), BackendErrorCode.getValue(..))) goto L_a8;
        p0.getBody();
        HTTPResult.getBody(..).optJSONObject("purchase_redemption_error_info");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_76;
        JSONObject.optJSONObject(..).optString("obfuscated_email");
      L_76:
      L_77:
        if (if-nez(0)) goto L_9e;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Error parsing expired redemption token response: ");
        new StringBuilder(..).append(HTTPResult.getBody(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        ErrorsKt.toPurchasesError(p0);
        new RedeemWebPurchaseListener$Result$Error(ErrorsKt.toPurchasesError(..));
        Iterator.next(..).invoke(new RedeemWebPurchaseListener$Result$Error(..));
      L_9e:
        new RedeemWebPurchaseListener$Result$Expired(ErrorsKt.toPurchasesError(..));
        Iterator.next(..).invoke(new RedeemWebPurchaseListener$Result$Expired(..));
      L_a8:
        BackendErrorCode.getValue();
        if (if-nez(new RedeemWebPurchaseListener$Result$Expired(..))) goto L_b1;
      L_b1:
        Integer.intValue();
        if (if-ne(Integer.intValue(..), BackendErrorCode.getValue(..))) goto L_be;
        Iterator.next(..).invoke(RedeemWebPurchaseListener$Result$PurchaseBelongsToOtherUser.INSTANCE);
      L_be:
        ErrorsKt.toPurchasesError(p0);
        new RedeemWebPurchaseListener$Result$Error(ErrorsKt.toPurchasesError(..));
        Iterator.next(..).invoke(new RedeemWebPurchaseListener$Result$Error(..));
      L_cc:
        return;
        throw Iterable.iterator(..);
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        this$0.getRedeemWebPurchaseCallbacks();
        Map.remove($path);
        if (if-eqz(Map.remove(..))) goto L_2e;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Iterable.iterator(..).next();
        new RedeemWebPurchaseListener$Result$Error(p0);
        Iterator.next(..).invoke(new RedeemWebPurchaseListener$Result$Error(..));
      L_2e:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackendErrorCode$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class BackendErrorCode$Companion {
    private BackendErrorCode$Companion() {
        new Object();
        return;
    }

    public BackendErrorCode$Companion(DefaultConstructorMarker p0) {
        new BackendErrorCode$Companion();
        return;
    }

    public final BackendErrorCode valueOf(int p0) {
        BackendErrorCode.values();
      L_6:
        if (if-ge(0, v0)) goto L_14;
        BackendErrorCode.getValue();
        if (if-ne(BackendErrorCode.getValue(..), p0)) goto L_11;
        return v2;
      L_11:
      L_14:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BackendHelper$performRequest$1
// ============================================================
package com.revenuecat.purchases.common;

public final class BackendHelper$performRequest$1 extends Dispatcher$AsyncCall {
    final Map $body;
    final Endpoint $endpoint;
    final u52 $onCompleted;
    final Function1 $onError;
    final List $postFieldsToSign;
    final BackendHelper this$0;

    public BackendHelper$performRequest$1(BackendHelper p0, Endpoint p1, Map p2, List p3, Function1 p4, u52 p5) {
        this$0 = p0;
        $endpoint = p1;
        $body = p2;
        $postFieldsToSign = p3;
        $onError = p4;
        $onCompleted = p5;
        new Dispatcher$AsyncCall();
        return;
    }

    public HTTPResult call() {
        BackendHelper.access$getHttpClient$p(this$0);
        BackendHelper.access$getAppConfig$p(this$0);
        AppConfig.getBaseURL();
        this$0.getAuthenticationHeaders$purchases_defaultsRelease();
        BackendHelper.access$getAppConfig$p(this$0);
        AppConfig.getFallbackBaseURLs();
        HTTPClient.performRequest$default(BackendHelper.access$getHttpClient$p(..), AppConfig.getBaseURL(..), $endpoint, $body, $postFieldsToSign, BackendHelper.getAuthenticationHeaders$purchases_defaultsRelease(..), 0, AppConfig.getFallbackBaseURLs(..), 0, 160, 0);
        return HTTPClient.performRequest$default(..);
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        BackendHelperKt.isSuccessful(p0);
        if (if-nez(BackendHelperKt.isSuccessful(..))) goto L_11;
        ErrorsKt.toPurchasesError(p0);
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
      L_11:
      L_12:
        p0.getResponseCode();
        Integer.valueOf(HTTPResult.getResponseCode(..));
        p0.getBody();
        $onCompleted.invoke(0, Integer.valueOf(..), HTTPResult.getBody(..));
        return;
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BillingAbstract$PurchasesUpdatedListener
// ============================================================
package com.revenuecat.purchases.common;

public abstract class BillingAbstract$PurchasesUpdatedListener {
    public abstract void onPurchasesFailedToUpdate(PurchasesError p0) {
        // native or abstract
    }

    public abstract void onPurchasesUpdated(List p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.BillingAbstract$StateListener
// ============================================================
package com.revenuecat.purchases.common;

public abstract class BillingAbstract$StateListener {
    public abstract void onConnected() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Delay$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class Delay$Companion {
    private Delay$Companion() {
        new Object();
        return;
    }

    public Delay$Companion(DefaultConstructorMarker p0) {
        new Delay$Companion();
        return;
    }

    public final Delay jitterOnlyIfInBackground(boolean p0) {
        if (if-eqz(p0)) goto L_5;
        return Delay.DEFAULT;
      L_5:
        return Delay.NONE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Dispatcher$AsyncCall
// ============================================================
package com.revenuecat.purchases.common;

public abstract class Dispatcher$AsyncCall {
    public Dispatcher$AsyncCall() {
        new Object();
        return;
    }

    public abstract HTTPResult call() {
        // native or abstract
    }

    public void onCompletion(HTTPResult p0) {
        p0.getClass();
        return;
    }

    public void onError(PurchasesError p0) {
        p0.getClass();
        return;
    }

    public void run() {
        Dispatcher$AsyncCall.call();
        Dispatcher$AsyncCall.onCompletion(Dispatcher$AsyncCall.call(..));
        return;
      L_12:
        ErrorsKt.toPurchasesError(Dispatcher$AsyncCall.call(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Dispatcher$AsyncCall.onError(ErrorsKt.toPurchasesError(..));
      L_1d:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Dispatcher$AsyncCall.onError(ErrorsKt.toPurchasesError(..));
      L_28:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Dispatcher$AsyncCall.onError(ErrorsKt.toPurchasesError(..));
      L_33:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Dispatcher$AsyncCall.onError(ErrorsKt.toPurchasesError(..));
      L_3e:
        ErrorsKt.toPurchasesError(ErrorsKt.toPurchasesError(..));
        LogUtilsKt.errorLog(ErrorsKt.toPurchasesError(..));
        Dispatcher$AsyncCall.onError(ErrorsKt.toPurchasesError(..));
      L_48:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.Dispatcher$Companion
// ============================================================
package com.revenuecat.purchases.common;

final class Dispatcher$Companion {
    private Dispatcher$Companion() {
        new Object();
        return;
    }

    public Dispatcher$Companion(DefaultConstructorMarker p0) {
        new Dispatcher$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.FileHelper$readFilePerLines$1
// ============================================================
package com.revenuecat.purchases.common;

final class FileHelper$readFilePerLines$1 extends Lambda {
    final Function1 $block;

    public FileHelper$readFilePerLines$1(Function1 p0) {
        $block = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        FileHelper$readFilePerLines$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(BufferedReader p0) {
        p0.getClass();
        nf4.p(p0);
        $block.invoke(nf4.p(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.FileHelper$removeFirstLinesFromFile$1
// ============================================================
package com.revenuecat.purchases.common;

final class FileHelper$removeFirstLinesFromFile$1 extends Lambda {
    final int $numberOfLinesToRemove;
    final StringBuilder $textToAppend;

    public FileHelper$removeFirstLinesFromFile$1(int p0, StringBuilder p1) {
        $numberOfLinesToRemove = p0;
        $textToAppend = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        FileHelper$removeFirstLinesFromFile$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Sequence p0) {
        p0.getClass();
        a.i(p0, $numberOfLinesToRemove);
        a.i(..).iterator();
      L_f:
        Sequence.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_24;
        Sequence.iterator(..).next();
        $textToAppend.append(Iterator.next(..));
        $textToAppend.append("\n");
      L_24:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.GoogleOfferingParser$1
// ============================================================
package com.revenuecat.purchases.common;

final class GoogleOfferingParser$1 extends Lambda {
    public static final GoogleOfferingParser$1 INSTANCE;

    static <clinit>() {
        new GoogleOfferingParser$1();
        INSTANCE = new GoogleOfferingParser$1(..);
        return;
    }

    public GoogleOfferingParser$1() {
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        return Boolean.TRUE;
    }

    public Object invoke() {
        GoogleOfferingParser$1.invoke();
        return GoogleOfferingParser$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$AttemptOutcome
// ============================================================
package com.revenuecat.purchases.common;

abstract class HTTPClient$AttemptOutcome {
    public static boolean access$getCanFailOverToNextSource$jd(HTTPClient$AttemptOutcome p0) {
        p0.getCanFailOverToNextSource();
        return HTTPClient$AttemptOutcome.getCanFailOverToNextSource(..);
    }

    public static IOException access$getConnectionException$jd(HTTPClient$AttemptOutcome p0) {
        p0.getConnectionException();
        return HTTPClient$AttemptOutcome.getConnectionException(..);
    }

    public boolean getCanFailOverToNextSource() {
        if (if-eqz(v0)) goto L_6;
        return 1;
      L_6:
        if (if-eqz(v0)) goto L_21;
        HTTPClient$AttemptOutcome$Completed.getResult();
        if (if-eqz(HTTPClient$AttemptOutcome$Completed.getResult(..))) goto L_20;
        HTTPResult.getResponseCode();
        RCHTTPStatusCodes.INSTANCE.isServerError(HTTPResult.getResponseCode(..));
        if (if-ne(RCHTTPStatusCodes.isServerError(..), 1)) goto L_20;
        return 1;
      L_20:
        return 0;
      L_21:
        ra0.d();
        return 0;
    }

    public IOException getConnectionException() {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        if (if-eqz(0)) goto L_10;
        0.getException();
        return HTTPClient$AttemptOutcome$Failed.getException(..);
      L_10:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$AttemptOutcome$Completed
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$AttemptOutcome$Completed {
    private final HTTPResult result;

    public HTTPClient$AttemptOutcome$Completed(HTTPResult p0) {
        new Object();
        result = p0;
        return;
    }

    public static HTTPClient$AttemptOutcome$Completed copy$default(HTTPClient$AttemptOutcome$Completed p0, HTTPResult p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(result);
        return HTTPClient$AttemptOutcome$Completed.copy(..);
    }

    public final HTTPResult component1() {
        return result;
    }

    public final HTTPClient$AttemptOutcome$Completed copy(HTTPResult p0) {
        new HTTPClient$AttemptOutcome$Completed(p0);
        return new HTTPClient$AttemptOutcome$Completed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(result, result);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final HTTPResult getResult() {
        return result;
    }

    public int hashCode() {
        if (if-nez(result)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return HTTPResult.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Completed(result=");
        new StringBuilder(..).append(result);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$AttemptOutcome$DefaultImpls
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$AttemptOutcome$DefaultImpls {
    public static boolean getCanFailOverToNextSource(HTTPClient$AttemptOutcome p0) {
        HTTPClient$AttemptOutcome.access$getCanFailOverToNextSource$jd(p0);
        return HTTPClient$AttemptOutcome.access$getCanFailOverToNextSource$jd(..);
    }

    public static IOException getConnectionException(HTTPClient$AttemptOutcome p0) {
        HTTPClient$AttemptOutcome.access$getConnectionException$jd(p0);
        return HTTPClient$AttemptOutcome.access$getConnectionException$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$AttemptOutcome$Failed
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$AttemptOutcome$Failed {
    private final IOException exception;

    public HTTPClient$AttemptOutcome$Failed(IOException p0) {
        p0.getClass();
        new Object();
        exception = p0;
        return;
    }

    public static HTTPClient$AttemptOutcome$Failed copy$default(HTTPClient$AttemptOutcome$Failed p0, IOException p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(exception);
        return HTTPClient$AttemptOutcome$Failed.copy(..);
    }

    public final IOException component1() {
        return exception;
    }

    public final HTTPClient$AttemptOutcome$Failed copy(IOException p0) {
        p0.getClass();
        new HTTPClient$AttemptOutcome$Failed(p0);
        return new HTTPClient$AttemptOutcome$Failed(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(exception, exception);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final IOException getException() {
        return exception;
    }

    public int hashCode() {
        exception.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Failed(exception=");
        new StringBuilder(..).append(exception);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$Companion {
    private HTTPClient$Companion() {
        new Object();
        return;
    }

    public HTTPClient$Companion(DefaultConstructorMarker p0) {
        new HTTPClient$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$getInputStream$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$getInputStream$$inlined$log$1 extends Lambda {
    final Exception $e$inlined;
    final LogIntent $intent;

    public HTTPClient$getInputStream$$inlined$log$1(LogIntent p0, Exception p1) {
        $intent = p0;
        $e$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        HTTPClient$getInputStream$$inlined$log$1.invoke();
        return HTTPClient$getInputStream$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $e$inlined.getMessage();
        sx2.t(v8, 1, "Unable to start a network connection due to a network configuration issue: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$performAttempt$1
// ============================================================
package com.revenuecat.purchases.common;

final class HTTPClient$performAttempt$1 extends Lambda {
    final Ref$ObjectRef $responseCode;

    public HTTPClient$performAttempt$1(Ref$ObjectRef p0) {
        $responseCode = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.intValue();
        HTTPClient$performAttempt$1.invoke(Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(int p0) {
        Integer.valueOf(p0);
        d = Integer.valueOf(..);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$performRequest$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$performRequest$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public HTTPClient$performRequest$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        HTTPClient$performRequest$$inlined$log$1.invoke();
        return HTTPClient$performRequest$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" We were expecting to be able to return a cached response, but we can't find it. Retrying call with a new ETag");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1 extends Lambda {
    final Endpoint $endpoint$inlined;
    final URL $fallbackBaseURL$inlined;
    final LogIntent $intent;

    public HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1(LogIntent p0, Endpoint p1, URL p2) {
        $intent = p0;
        $endpoint$inlined = p1;
        $fallbackBaseURL$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke();
        return HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $endpoint$inlined.getPath(1);
        sx2.t(v8, 2, "Retrying request %s using fallback URL %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1 extends Lambda {
    final Endpoint $endpoint$inlined;
    final LogIntent $intent;
    final APISourceFailover$ResolvedSource $it$inlined;

    public HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1(LogIntent p0, Endpoint p1, APISourceFailover$ResolvedSource p2) {
        $intent = p0;
        $endpoint$inlined = p1;
        $it$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1.invoke();
        return HTTPClient$sourceToRetryOn$lambda$8$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $endpoint$inlined.getName();
        $it$inlined.getUrl();
        sx2.t(v8, 2, "Retrying request %s using next API source host %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.JsonProvider$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class JsonProvider$Companion {
    private JsonProvider$Companion() {
        new Object();
        return;
    }

    public JsonProvider$Companion(DefaultConstructorMarker p0) {
        new JsonProvider$Companion();
        return;
    }

    public final xu2 getDefaultJson() {
        JsonProvider.access$getDefaultJson$cp();
        return JsonProvider.access$getDefaultJson$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.JsonProvider$Companion$defaultJson$1
// ============================================================
package com.revenuecat.purchases.common;

final class JsonProvider$Companion$defaultJson$1 extends Lambda {
    public static final JsonProvider$Companion$defaultJson$1 INSTANCE;

    static <clinit>() {
        new JsonProvider$Companion$defaultJson$1();
        INSTANCE = new JsonProvider$Companion$defaultJson$1(..);
        return;
    }

    public JsonProvider$Companion$defaultJson$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        JsonProvider$Companion$defaultJson$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(gv2 p0) {
        p0.getClass();
        new a();
        f35.a.getOrCreateKotlinClass(BackendEvent.class);
        new l81(g35.getOrCreateKotlinClass(..));
        f35.a.getOrCreateKotlinClass(BackendEvent$CustomerCenter.class);
        BackendEvent$CustomerCenter$Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendEvent$CustomerCenter$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendEvent$Checkpoint.class);
        BackendEvent$Checkpoint.Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendEvent$Checkpoint$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendEvent$Paywalls.class);
        BackendEvent$Paywalls.Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendEvent$Paywalls$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendEvent$Workflows.class);
        BackendEvent$Workflows.Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendEvent$Workflows$Companion.serializer(..));
        new l81(..).x(new a(..));
        new a(..).f();
        h = a.f(..);
        e = "discriminator";
        a = 0;
        c = 1;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LogUtilsKt$errorLog$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class LogUtilsKt$errorLog$$inlined$log$1 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;

    public LogUtilsKt$errorLog$$inlined$log$1(LogIntent p0, PurchasesError p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        LogUtilsKt$errorLog$$inlined$log$1.invoke();
        return LogUtilsKt$errorLog$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $error$inlined.toString();
        new StringBuilder(..).append(PurchasesError.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LogUtilsKt$errorLog$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.common;

public final class LogUtilsKt$errorLog$$inlined$log$2 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;

    public LogUtilsKt$errorLog$$inlined$log$2(LogIntent p0, PurchasesError p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        LogUtilsKt$errorLog$$inlined$log$2.invoke();
        return LogUtilsKt$errorLog$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $error$inlined.toString();
        new StringBuilder(..).append(PurchasesError.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.LogWrapperKt$log$fullMessageBuilder$1
// ============================================================
package com.revenuecat.purchases.common;

public final class LogWrapperKt$log$fullMessageBuilder$1 extends Lambda {
    final LogIntent $intent;
    final Function0 $messageBuilder;

    public LogWrapperKt$log$fullMessageBuilder$1(LogIntent p0, Function0 p1) {
        $intent = p0;
        $messageBuilder = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        LogWrapperKt$log$fullMessageBuilder$1.invoke();
        return LogWrapperKt$log$fullMessageBuilder$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $messageBuilder.invoke();
        new StringBuilder(..).append(Function0.invoke(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.OfferingParser$1
// ============================================================
package com.revenuecat.purchases.common;

final class OfferingParser$1 extends Lambda {
    public static final OfferingParser$1 INSTANCE;

    static <clinit>() {
        new OfferingParser$1();
        INSTANCE = new OfferingParser$1(..);
        return;
    }

    public OfferingParser$1() {
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        return Boolean.TRUE;
    }

    public Object invoke() {
        OfferingParser$1.invoke();
        return OfferingParser$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.OfferingParser$createOfferings$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class OfferingParser$createOfferings$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Map $productsById$inlined;

    public OfferingParser$createOfferings$$inlined$log$1(LogIntent p0, Map p1) {
        $intent = p0;
        $productsById$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        OfferingParser$createOfferings$$inlined$log$1.invoke();
        return OfferingParser$createOfferings$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $productsById$inlined.size();
        Integer.valueOf(Map.size(..));
        sx2.t(v8, 1, "Building offerings response with %d products", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.OfferingParser$createPaywallComponents$2
// ============================================================
package com.revenuecat.purchases.common;

final class OfferingParser$createPaywallComponents$2 extends Lambda {
    final String $rawPaywallComponents;

    public OfferingParser$createPaywallComponents$2(String p0) {
        $rawPaywallComponents = p0;
        new Lambda(0);
        return;
    }

    public final PaywallComponentsData invoke() {
        JsonTools.INSTANCE.getJson();
        JsonTools.getJson(..).getClass();
        PaywallComponentsData.Companion.serializer();
        JsonTools.getJson(..).b($rawPaywallComponents, PaywallComponentsData$Companion.serializer(..));
        return xu2.b(..);
    }

    public Object invoke() {
        OfferingParser$createPaywallComponents$2.invoke();
        return OfferingParser$createPaywallComponents$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.ReceiptInfo$$serializer
// ============================================================
package com.revenuecat.purchases.common;

public final class ReceiptInfo$$serializer {
    public static final ReceiptInfo$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new ReceiptInfo$$serializer();
        INSTANCE = new ReceiptInfo$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.ReceiptInfo", new ReceiptInfo$$serializer(..), 14);
        PluginGeneratedSerialDescriptor.j("productIDs", 0);
        PluginGeneratedSerialDescriptor.j("purchaseTime", 1);
        PluginGeneratedSerialDescriptor.j("presentedOfferingContext", 1);
        PluginGeneratedSerialDescriptor.j("price", 1);
        PluginGeneratedSerialDescriptor.j("formattedPrice", 1);
        PluginGeneratedSerialDescriptor.j("currency", 1);
        PluginGeneratedSerialDescriptor.j("period", 1);
        PluginGeneratedSerialDescriptor.j("pricingPhases", 1);
        PluginGeneratedSerialDescriptor.j("replacementMode", 1);
        PluginGeneratedSerialDescriptor.j("platformProductIds", 1);
        PluginGeneratedSerialDescriptor.j("sdkOriginated", 1);
        PluginGeneratedSerialDescriptor.j("storeUserID", 1);
        PluginGeneratedSerialDescriptor.j("marketplace", 1);
        PluginGeneratedSerialDescriptor.j("duration", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private ReceiptInfo$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        ReceiptInfo.access$get$childSerializers$cp();
        np3.H(uj3.a);
        np3.H(PresentedOfferingContextSerializer.INSTANCE);
        np3.H(ze1.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(PeriodSerializer.INSTANCE);
        np3.H(v11);
        np3.H(ReplacementModeSerializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 14;
    }

    public ReceiptInfo deserialize(Decoder p0) {
        p0.getClass();
        ReceiptInfo$$serializer.getDescriptor();
        p0.a(ReceiptInfo$$serializer.getDescriptor(..));
        ReceiptInfo.access$get$childSerializers$cp();
      L_29:
        if (if-eqz(1)) goto L_148;
        Decoder.a(..).u(ReceiptInfo$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 13, bw5.a, 0);
      L_46:
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 12, bw5.a, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 11, bw5.a, 0);
        Decoder.a(..).W(ReceiptInfo$$serializer.getDescriptor(..), 10);
        Decoder.a(..).c0(ReceiptInfo$$serializer.getDescriptor(..), 9, 11, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 8, ReplacementModeSerializer.INSTANCE, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 7, 8, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 6, PeriodSerializer.INSTANCE, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 5, bw5.a, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 3, ze1.a, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 2, PresentedOfferingContextSerializer.INSTANCE, 0);
        Decoder.a(..).a0(ReceiptInfo$$serializer.getDescriptor(..), 1, uj3.a, 2);
      L_11f:
        Decoder.a(..).c0(ReceiptInfo$$serializer.getDescriptor(..), 0, kp0.a0(..), kp0.a0(..));
      L_13b:
      L_148:
        Decoder.a(..).b(ReceiptInfo$$serializer.getDescriptor(..));
        new ReceiptInfo(0, kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.W(..), 0, kp0.c0(..), kp0.a0(..));
        return new ReceiptInfo(..);
    }

    public Object deserialize(Decoder p0) {
        ReceiptInfo$$serializer.deserialize(p0);
        return ReceiptInfo$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return ReceiptInfo$$serializer.descriptor;
    }

    public void serialize(Encoder p0, ReceiptInfo p1) {
        p0.getClass();
        p1.getClass();
        ReceiptInfo$$serializer.getDescriptor();
        p0.a(ReceiptInfo$$serializer.getDescriptor(..));
        ReceiptInfo.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), ReceiptInfo$$serializer.getDescriptor(..));
        Encoder.a(..).b(ReceiptInfo$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        ReceiptInfo$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.ReceiptInfo$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class ReceiptInfo$Companion {
    private ReceiptInfo$Companion() {
        new Object();
        return;
    }

    public ReceiptInfo$Companion(DefaultConstructorMarker p0) {
        new ReceiptInfo$Companion();
        return;
    }

    public static ReceiptInfo from$default(ReceiptInfo$Companion p0, StoreTransaction p1, StoreProduct p2, Map p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        p0.from(p1, p2, p3, 0);
        return ReceiptInfo$Companion.from(..);
    }

    public final ReceiptInfo from(StoreTransaction p0, StoreProduct p1, Map p2, boolean p3) {
        p0.getClass();
        if (if-eqz(p1)) goto L_32;
        p1.getSubscriptionOptions();
        if (if-eqz(StoreProduct.getSubscriptionOptions(..))) goto L_32;
        Iterable.iterator();
      L_12:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Iterable.iterator(..).next();
        Iterator.next(..).getId();
        p0.getSubscriptionOptionId();
        Intrinsics.c(SubscriptionOption.getId(..), StoreTransaction.getSubscriptionOptionId(..));
        if (if-eqz(Intrinsics.c(..))) goto L_12;
      L_2e:
      L_2f:
      L_32:
      L_33:
        if (if-eqz(0)) goto L_3b;
        ReceiptInfoKt.access$platformProductId(0);
        if (if-nez(ReceiptInfoKt.access$platformProductId(..))) goto L_43;
      L_3b:
        if (if-eqz(p1)) goto L_42;
        ReceiptInfoKt.access$platformProductId(p1);
      L_42:
      L_43:
        p0.getProductIds();
        ok0.p(StoreTransaction.getProductIds(..), 10);
        new ArrayList(ok0.p(..));
        StoreTransaction.getProductIds(..).iterator();
      L_56:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9a;
        Iterable.iterator(..).next();
        if (if-eqz(0)) goto L_69;
        0.getProductId();
      L_69:
      L_6a:
        Intrinsics.c(Iterator.next(..), 0);
        if (if-eqz(Intrinsics.c(..))) goto L_75;
        0.getAsMap();
      L_75:
        if (if-eqz(p2)) goto L_8d;
        p2.get(PlatformProductId.getAsMap(..));
        if (if-eqz(Map.get(..))) goto L_8d;
        ReceiptInfoKt.access$platformProductId(Map.get(..));
        if (if-eqz(ReceiptInfoKt.access$platformProductId(..))) goto L_8d;
        PlatformProductId.getAsMap();
        if (if-eqz(PlatformProductId.getAsMap(..))) goto L_8d;
      L_8d:
        new PlatformProductId(PlatformProductId.getAsMap(..));
        new PlatformProductId(..).getAsMap();
      L_96:
        new ArrayList(..).add(PlatformProductId.getAsMap(..));
      L_9a:
        p0.getProductIds();
        p0.getPurchaseTime();
        Long.valueOf(StoreTransaction.getPurchaseTime(..), v8);
        p0.getPresentedOfferingContext();
        if (if-eqz(p1)) goto L_c5;
        p1.getPrice();
        if (if-eqz(StoreProduct.getPrice(..))) goto L_c5;
        StoreProduct.getPrice(..).getAmountMicros();
        Double.valueOf(Price.getAmountMicros(..), v10);
      L_c5:
      L_c6:
        if (if-eqz(p1)) goto L_d4;
        p1.getPrice();
        if (if-eqz(StoreProduct.getPrice(..))) goto L_d4;
        StoreProduct.getPrice(..).getFormatted();
      L_d4:
      L_d5:
        if (if-eqz(p1)) goto L_e3;
        p1.getPrice();
        if (if-eqz(StoreProduct.getPrice(..))) goto L_e3;
        StoreProduct.getPrice(..).getCurrencyCode();
      L_e3:
      L_e4:
        if (if-eqz(p1)) goto L_ec;
        p1.getPeriod();
      L_ec:
      L_ed:
        if (if-eqz(0)) goto L_f3;
        0.getPricingPhases();
      L_f3:
        p0.getReplacementMode();
        p0.getStoreUserID();
        p0.getMarketplace();
        new ReceiptInfo(StoreTransaction.getProductIds(..), Long.valueOf(..), StoreTransaction.getPresentedOfferingContext(..), 0, 0, 0, 0, SubscriptionOption.getPricingPhases(..), StoreTransaction.getReplacementMode(..), new ArrayList(..), p3, StoreTransaction.getStoreUserID(..), StoreTransaction.getMarketplace(..));
        return new ReceiptInfo(..);
    }

    public final KSerializer serializer() {
        return ReceiptInfo$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager$1
// ============================================================
package com.revenuecat.purchases.common;

final class SharedPreferencesManager$1 extends Lambda {
    final Context $context;

    public SharedPreferencesManager$1(Context p0) {
        $context = p0;
        new Lambda(0);
        return;
    }

    public final SharedPreferences invoke() {
        PreferenceManager.getDefaultSharedPreferences($context);
        return PreferenceManager.getDefaultSharedPreferences(..);
    }

    public Object invoke() {
        SharedPreferencesManager$1.invoke();
        return SharedPreferencesManager$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager$Companion
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedPreferencesManager$Companion {
    private SharedPreferencesManager$Companion() {
        new Object();
        return;
    }

    public SharedPreferencesManager$Companion(DefaultConstructorMarker p0) {
        new SharedPreferencesManager$Companion();
        return;
    }

    public static void getEXPECTED_VERSION$annotations() {
        return;
    }

    public static void getEXPECTED_VERSION_KEY$annotations() {
        return;
    }

    public static void getSHARED_PREFERENCES_PREFIX$annotations() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager$migratePreferenceValue$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedPreferencesManager$migratePreferenceValue$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $key$inlined;
    final Object $value$inlined;

    public SharedPreferencesManager$migratePreferenceValue$$inlined$log$1(LogIntent p0, String p1, Object p2) {
        $intent = p0;
        $key$inlined = p1;
        $value$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SharedPreferencesManager$migratePreferenceValue$$inlined$log$1.invoke();
        return SharedPreferencesManager$migratePreferenceValue$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder("Unknown preference type for key ");
        new StringBuilder(..).append($key$inlined);
        new StringBuilder(..).append(": ");
        if (if-eqz($value$inlined)) goto L_3c;
        $value$inlined.getClass();
        Object.getClass(..).getSimpleName();
      L_3c:
      L_3d:
        new StringBuilder(..).append(0);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager$performMigration$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedPreferencesManager$performMigration$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public SharedPreferencesManager$performMigration$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SharedPreferencesManager$performMigration$$inlined$log$1.invoke();
        return SharedPreferencesManager$performMigration$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Starting shared preferences migration from legacy to RevenueCat-specific preferences");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager$performMigration$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedPreferencesManager$performMigration$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final List $revenueCatKeys$inlined;

    public SharedPreferencesManager$performMigration$$inlined$log$2(LogIntent p0, List p1) {
        $intent = p0;
        $revenueCatKeys$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SharedPreferencesManager$performMigration$$inlined$log$2.invoke();
        return SharedPreferencesManager$performMigration$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        new StringBuilder("Found ");
        $revenueCatKeys$inlined.size();
        new StringBuilder(..).append(List.size(..));
        new StringBuilder(..).append(" RevenueCat keys to migrate: ");
        new StringBuilder(..).append($revenueCatKeys$inlined);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.SharedPreferencesManager$performMigration$$inlined$log$3
// ============================================================
package com.revenuecat.purchases.common;

public final class SharedPreferencesManager$performMigration$$inlined$log$3 extends Lambda {
    final LogIntent $intent;

    public SharedPreferencesManager$performMigration$$inlined$log$3(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SharedPreferencesManager$performMigration$$inlined$log$3.invoke();
        return SharedPreferencesManager$performMigration$$inlined$log$3.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Finished shared preferences migration from legacy to RevenueCat-specific preferences");
        return String.concat(..);
    }

}

