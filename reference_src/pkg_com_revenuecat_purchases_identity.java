// Package bundle: com.revenuecat.purchases.identity (17 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager {
    public static final IdentityManager$Companion Companion = null;
    public static final String UI_PREVIEW_MODE_APP_USER_ID = "$RC_PREVIEW_MODE_USER";
    private static final Regex anonymousIdRegex;
    private final AppConfig appConfig;
    private final Backend backend;
    private final DeviceCache deviceCache;
    private final Dispatcher dispatcher;
    private final OfferingsCache offeringsCache;
    private final OfflineEntitlementsManager offlineEntitlementsManager;
    private final RemoteConfigManager remoteConfigManager;
    private final SubscriberAttributesCache subscriberAttributesCache;
    private final SubscriberAttributesManager subscriberAttributesManager;
    private final boolean uiPreviewMode;

    static <clinit>() {
        new IdentityManager$Companion(0);
        Companion = new IdentityManager$Companion(..);
        new Regex("^\\$RCAnonymousID:([a-f0-9]{32})$");
        anonymousIdRegex = new Regex(..);
        return;
    }

    public IdentityManager(AppConfig p0, DeviceCache p1, SubscriberAttributesCache p2, SubscriberAttributesManager p3, OfferingsCache p4, RemoteConfigManager p5, Backend p6, OfflineEntitlementsManager p7, Dispatcher p8, boolean p9) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        p7.getClass();
        p8.getClass();
        new Object();
        appConfig = p0;
        deviceCache = p1;
        subscriberAttributesCache = p2;
        subscriberAttributesManager = p3;
        offeringsCache = p4;
        remoteConfigManager = p5;
        backend = p6;
        offlineEntitlementsManager = p7;
        dispatcher = p8;
        uiPreviewMode = p9;
        return;
    }

    public IdentityManager(AppConfig p0, DeviceCache p1, SubscriberAttributesCache p2, SubscriberAttributesManager p3, OfferingsCache p4, RemoteConfigManager p5, Backend p6, OfflineEntitlementsManager p7, Dispatcher p8, boolean p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(p10)) goto L_19;
      L_8:
      L_19:
      L_1c:
        new IdentityManager(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static void a(Function0 p0) {
        IdentityManager.enqueue$lambda$13(p0);
        return;
    }

    public static final void access$clearRemoteConfigThenOfferingsCaches(IdentityManager p0, String p1) {
        p0.clearRemoteConfigThenOfferingsCaches(p1);
        return;
    }

    public static final void access$copySubscriberAttributesToNewUserIfOldIsAnonymous(IdentityManager p0, String p1, String p2) {
        p0.copySubscriberAttributesToNewUserIfOldIsAnonymous(p1, p2);
        return;
    }

    public static final String access$generateRandomID(IdentityManager p0) {
        p0.generateRandomID();
        return IdentityManager.generateRandomID(..);
    }

    public static final Regex access$getAnonymousIdRegex$cp() {
        return IdentityManager.anonymousIdRegex;
    }

    public static final Backend access$getBackend$p(IdentityManager p0) {
        return backend;
    }

    public static final DeviceCache access$getDeviceCache$p(IdentityManager p0) {
        return deviceCache;
    }

    public static final OfflineEntitlementsManager access$getOfflineEntitlementsManager$p(IdentityManager p0) {
        return offlineEntitlementsManager;
    }

    public static final SubscriberAttributesCache access$getSubscriberAttributesCache$p(IdentityManager p0) {
        return subscriberAttributesCache;
    }

    public static final void access$resetAndSaveUserID(IdentityManager p0, String p1) {
        p0.resetAndSaveUserID(p1);
        return;
    }

    private final void clearRemoteConfigThenOfferingsCaches(String p0) {
        if (if-eqz(remoteConfigManager)) goto L_7;
        remoteConfigManager.clearCache(p0);
      L_7:
        offeringsCache.clearCache();
        return;
    }

    private final void copySubscriberAttributesToNewUserIfOldIsAnonymous(String p0, String p1) {
        IdentityManager.Companion.isUserIDAnonymous(p0);
        if (if-eqz(IdentityManager$Companion.isUserIDAnonymous(..))) goto L_d;
        subscriberAttributesManager.copyUnsyncedSubscriberAttributes(p0, p1);
      L_d:
        return;
    }

    private final void enqueue(Function0 p0) {
        new c9(12);
        e = p0;
        VarHandle.storeStoreFence();
        dispatcher.enqueue(new c9(..), Delay.NONE);
        return;
        throw Delay.NONE;
    }

    private static final void enqueue$lambda$13(Function0 p0) {
        p0.invoke();
        return;
    }

    private final String generateRandomID() {
        db0.f();
        Locale.ROOT.getClass();
        db0.f(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        d.r(String.toLowerCase(..), "-", "");
        new IdentityManager$generateRandomID$lambda$12$$inlined$log$1(LogIntent.USER);
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_e2:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1db;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1db:
        "$RCAnonymousID:".concat(d.r(..));
        return String.concat(..);
    }

    private final void invalidateETagCacheIfNeeded(String p0) {
        backend.getVerificationMode();
        Intrinsics.c(Backend.getVerificationMode(..), SignatureVerificationMode$Disabled.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_f;
      L_f:
        deviceCache.getCachedCustomerInfo$purchases_defaultsRelease(p0);
        IdentityManager.shouldInvalidateETagCache(DeviceCache.getCachedCustomerInfo$purchases_defaultsRelease(..));
        if (if-eqz(IdentityManager.shouldInvalidateETagCache(..))) goto L_49;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_44;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.i(StringBuilder.toString(..), "Detected unverified cached CustomerInfo but verification is enabled. Invalidating Etag cache.");
      L_44:
        backend.clearCaches();
      L_49:
        return;
    }

    private final void resetAndSaveUserID(String p0) {
        IdentityManager.getCurrentAppUserID();
        deviceCache.clearCachesForAppUserID$purchases_defaultsRelease(IdentityManager.getCurrentAppUserID(..));
        IdentityManager.clearRemoteConfigThenOfferingsCaches(p0);
        IdentityManager.getCurrentAppUserID();
        subscriberAttributesCache.clearSubscriberAttributesIfSyncedForSubscriber(IdentityManager.getCurrentAppUserID(..));
        offlineEntitlementsManager.resetOfflineCustomerInfoCache();
        deviceCache.cacheAppUserID$purchases_defaultsRelease(p0);
        backend.clearCaches();
        return;
        throw backend;
    }

    private final boolean shouldInvalidateETagCache(CustomerInfo p0) {
        if (if-eqz(p0)) goto L_1e;
        p0.getEntitlements();
        CustomerInfo.getEntitlements(..).getVerification();
        if (if-ne(EntitlementInfos.getVerification(..), VerificationResult.NOT_REQUESTED)) goto L_1e;
        backend.getVerificationMode();
        Intrinsics.c(Backend.getVerificationMode(..), SignatureVerificationMode$Disabled.INSTANCE);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 1;
      L_1e:
        return 0;
    }

    public final Object aliasCurrentUserIdTo(String p0, nv0 p1) {
        IdentityManager.getCurrentAppUserID();
        ms2.b(p1);
        new CancellableContinuationImpl(1, ms2.b(..));
        new CancellableContinuationImpl(..).s();
        IdentityManager.access$getBackend$p(this);
        new IdentityManager$aliasCurrentUserIdTo$2$1(this, new CancellableContinuationImpl(..), IdentityManager.getCurrentAppUserID(..), p0);
        new IdentityManager$aliasCurrentUserIdTo$2$2(new CancellableContinuationImpl(..));
        Backend.aliasUsers(p0, IdentityManager.getCurrentAppUserID(..), new IdentityManager$aliasCurrentUserIdTo$2$1(..), new IdentityManager$aliasCurrentUserIdTo$2$2(..));
        new CancellableContinuationImpl(..).r();
        if (if-ne(CancellableContinuationImpl.r(..), CoroutineSingletons.d)) goto L_2b;
        return CancellableContinuationImpl.r(..);
      L_2b:
        return Unit.a;
    }

    public final void configure(String p0) {
        if (if-eqz(uiPreviewMode)) goto L_27a;
        new IdentityManager$configure$$inlined$log$1(LogIntent.USER);
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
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
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_14e:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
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
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_276;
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
        if (if-gtz(Enum.compareTo(..))) goto L_276;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
      L_276:
      L_27a:
        if (if-eqz(p0)) goto L_287;
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_283;
      L_283:
      L_287:
        if (if-eqz(p0)) goto L_4b1;
        StringsKt.N(p0);
        if (if-ne(StringsKt.N(..), 1)) goto L_4b1;
        new IdentityManager$configure$$inlined$log$2(LogIntent.WARNING);
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder(new StringBuilder(..));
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
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder(Function0.invoke(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder(StringBuilder.toString(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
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
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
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
        if (if-gtz(Enum.compareTo(..))) goto L_4b1;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_4b1:
        deviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-nez(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_4c5;
        deviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease();
        if (if-nez(DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..))) goto L_4c5;
        IdentityManager.generateRandomID();
      L_4c5:
        new IdentityManager$configure$$inlined$log$3(LogIntent.USER, IdentityManager.generateRandomID(..));
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_6ee;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_6ee:
        deviceCache.startEditing$purchases_defaultsRelease();
        deviceCache.cacheAppUserID$purchases_defaultsRelease(IdentityManager.generateRandomID(..), DeviceCache.startEditing$purchases_defaultsRelease(..));
        subscriberAttributesCache.cleanUpSubscriberAttributeCache(IdentityManager.generateRandomID(..), DeviceCache.startEditing$purchases_defaultsRelease(..));
        IdentityManager.invalidateETagCacheIfNeeded(IdentityManager.generateRandomID(..));
        SharedPreferences$Editor.apply();
        new IdentityManager$configure$2(this);
        IdentityManager.enqueue(new IdentityManager$configure$2(..));
        return;
      L_70e:
        throw new IdentityManager$configure$2(..);
    }

    public final boolean currentUserIsAnonymous() {
        deviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-nez(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_10;
      L_10:
        IdentityManager.Companion.isUserIDAnonymous("");
        deviceCache.getCachedAppUserID$purchases_defaultsRelease();
        deviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease();
        Intrinsics.c(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..), DeviceCache.getLegacyCachedAppUserID$purchases_defaultsRelease(..));
        if (if-nez(IdentityManager$Companion.isUserIDAnonymous(..))) goto L_2b;
        if (if-eqz(Intrinsics.c(..))) goto L_29;
      L_29:
      L_2b:
      L_2c:
        return 1;
      L_2e:
        throw 1;
    }

    public final String getCurrentAppUserID() {
        deviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-nez(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_a;
      L_a:
        return "";
    }

    public final void logIn(String p0, Function2 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        IdentityManager.getCurrentAppUserID();
        Intrinsics.c(IdentityManager.getCurrentAppUserID(..), "$RC_PREVIEW_MODE_USER");
        if (if-nez(Intrinsics.c(..))) goto L_1b;
        Intrinsics.c(p0, "$RC_PREVIEW_MODE_USER");
        if (if-eqz(Intrinsics.c(..))) goto L_1e;
      L_1b:
      L_1e:
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_34;
        new PurchasesError(PurchasesErrorCode.InvalidAppUserIdError, "Error logging in: appUserID can't be null, empty or blank");
        LogUtilsKt.errorLog(new PurchasesError(..));
        p2.invoke(new PurchasesError(..));
        return;
      L_34:
        new IdentityManager$logIn$$inlined$log$1(LogIntent.USER, new PurchasesError(..), PurchasesErrorCode.InvalidAppUserIdError);
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_fe:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1f7:
        new PurchasesError(..).getCurrentAppUserID();
        appConfig.isAppBackgrounded();
        Delay.Companion.jitterOnlyIfInBackground(AppConfig.isAppBackgrounded(..));
        new IdentityManager$logIn$4(new PurchasesError(..), IdentityManager.getCurrentAppUserID(..), PurchasesErrorCode.InvalidAppUserIdError, p2, "Error logging in: appUserID can't be null, empty or blank");
        subscriberAttributesManager.synchronizeSubscriberAttributesForAllUsers(PurchasesErrorCode.InvalidAppUserIdError, Delay$Companion.jitterOnlyIfInBackground(..), new IdentityManager$logIn$4(..));
        return;
      L_216:
        new PurchasesError(PurchasesErrorCode.UnsupportedError, "Operation not supported in UI preview mode");
        LogUtilsKt.errorLog(new PurchasesError(..));
        p2.invoke(new PurchasesError(..));
        return;
    }

    public final void logOut(Function1 p0) {
        p0.getClass();
        IdentityManager.getCurrentAppUserID();
        Intrinsics.c(IdentityManager.getCurrentAppUserID(..), "$RC_PREVIEW_MODE_USER");
        if (if-eqz(Intrinsics.c(..))) goto L_38;
        new PurchasesError(PurchasesErrorCode.UnsupportedError, "Operation not supported in UI preview mode");
        LogUtilsKt.errorLog(new PurchasesError(..));
        p0.invoke(new PurchasesError(..));
        return;
      L_38:
        IdentityManager.currentUserIsAnonymous();
        if (if-eqz(IdentityManager.currentUserIsAnonymous(..))) goto L_25a;
        new IdentityManager$logOut$$inlined$log$1(LogIntent.RC_ERROR);
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_124:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_24d;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_24d:
        new PurchasesError(PurchasesErrorCode.LogOutWithAnonymousUserError, 0, 2, 0);
        p0.invoke(new PurchasesError(..));
        return;
      L_25a:
        IdentityManager.getCurrentAppUserID();
        appConfig.isAppBackgrounded();
        Delay.Companion.jitterOnlyIfInBackground(AppConfig.isAppBackgrounded(..));
        new IdentityManager$logOut$3(this, p0);
        subscriberAttributesManager.synchronizeSubscriberAttributesForAllUsers(IdentityManager.getCurrentAppUserID(..), Delay$Companion.jitterOnlyIfInBackground(..), new IdentityManager$logOut$3(..));
        return;
      L_276:
        throw p0;
    }

    public final void switchUser(String p0) {
        p0.getClass();
        IdentityManager.getCurrentAppUserID();
        Intrinsics.c(IdentityManager.getCurrentAppUserID(..), "$RC_PREVIEW_MODE_USER");
        if (if-nez(Intrinsics.c(..))) goto L_49;
        Intrinsics.c(p0, "$RC_PREVIEW_MODE_USER");
        if (if-eqz(Intrinsics.c(..))) goto L_16;
      L_16:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_45;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Arrays.copyOf(v3, 1);
        String.format("Switching to user %s.", Arrays.copyOf(..));
        LogHandler.d(db0.g(..), String.format(..));
      L_45:
        IdentityManager.resetAndSaveUserID(p0);
        return;
      L_49:
        new PurchasesError(PurchasesErrorCode.UnsupportedError, "Operation not supported in UI preview mode");
        LogUtilsKt.errorLog(new PurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$Companion
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$Companion {
    private IdentityManager$Companion() {
        new Object();
        return;
    }

    public IdentityManager$Companion(DefaultConstructorMarker p0) {
        new IdentityManager$Companion();
        return;
    }

    public final boolean isUserIDAnonymous(String p0) {
        p0.getClass();
        IdentityManager.access$getAnonymousIdRegex$cp();
        Regex.e(p0);
        return Regex.e(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$aliasCurrentUserIdTo$2$1
// ============================================================
package com.revenuecat.purchases.identity;

final class IdentityManager$aliasCurrentUserIdTo$2$1 extends Lambda {
    final CancellableContinuation $continuation;
    final String $newAppUserID;
    final String $oldAppUserID;
    final IdentityManager this$0;

    public IdentityManager$aliasCurrentUserIdTo$2$1(IdentityManager p0, CancellableContinuation p1, String p2, String p3) {
        this$0 = p0;
        $continuation = p1;
        $newAppUserID = p2;
        $oldAppUserID = p3;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$aliasCurrentUserIdTo$2$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        new IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1(LogIntent.USER, $oldAppUserID, $newAppUserID);
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_104:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22d;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_22d:
        IdentityManager.access$clearRemoteConfigThenOfferingsCaches(this$0, $newAppUserID);
        IdentityManager.access$getDeviceCache$p(this$0);
        DeviceCache.clearCustomerInfoCache$purchases_defaultsRelease($newAppUserID);
        IdentityManager.access$getOfflineEntitlementsManager$p(this$0);
        OfflineEntitlementsManager.resetOfflineCustomerInfoCache();
        CancellableContinuationExtensionsKt.safeResume($continuation, Unit.a);
        return;
      L_247:
        throw $continuation;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $newAppUserID$inlined;
    final String $oldAppUserID$inlined;

    public IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1(LogIntent p0, String p1, String p2) {
        $intent = p0;
        $oldAppUserID$inlined = p1;
        $newAppUserID$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1.invoke();
        return IdentityManager$aliasCurrentUserIdTo$2$1$invoke$lambda$1$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 2, "Successfully aliased old user ID %s to current user ID %s.", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$aliasCurrentUserIdTo$2$2
// ============================================================
package com.revenuecat.purchases.identity;

final class IdentityManager$aliasCurrentUserIdTo$2$2 extends Lambda {
    final CancellableContinuation $continuation;

    public IdentityManager$aliasCurrentUserIdTo$2$2(CancellableContinuation p0) {
        $continuation = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        IdentityManager$aliasCurrentUserIdTo$2$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        new PurchasesException(p0);
        CancellableContinuationExtensionsKt.safeResumeWithException($continuation, new PurchasesException(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$configure$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$configure$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public IdentityManager$configure$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$configure$$inlined$log$1.invoke();
        return IdentityManager$configure$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Configuring with UI preview mode user ID");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$configure$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$configure$$inlined$log$2 extends Lambda {
    final LogIntent $intent;

    public IdentityManager$configure$$inlined$log$2(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$configure$$inlined$log$2.invoke();
        return IdentityManager$configure$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Identifying with empty App User ID will be treated as anonymous.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$configure$$inlined$log$3
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$configure$$inlined$log$3 extends Lambda {
    final String $appUserIDToUse$inlined;
    final LogIntent $intent;

    public IdentityManager$configure$$inlined$log$3(LogIntent p0, String p1) {
        $intent = p0;
        $appUserIDToUse$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$configure$$inlined$log$3.invoke();
        return IdentityManager$configure$$inlined$log$3.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Identifying App User ID: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$configure$2
// ============================================================
package com.revenuecat.purchases.identity;

final class IdentityManager$configure$2 extends Lambda {
    final IdentityManager this$0;

    public IdentityManager$configure$2(IdentityManager p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$configure$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        IdentityManager.access$getDeviceCache$p(this$0);
        DeviceCache.cleanupOldAttributionData$purchases_defaultsRelease();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$generateRandomID$lambda$12$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$generateRandomID$lambda$12$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public IdentityManager$generateRandomID$lambda$12$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$generateRandomID$lambda$12$$inlined$log$1.invoke();
        return IdentityManager$generateRandomID$lambda$12$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Setting new anonymous App User ID - %s");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logIn$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$logIn$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $newAppUserID$inlined;
    final IdentityManager this$0;

    public IdentityManager$logIn$$inlined$log$1(LogIntent p0, IdentityManager p1, String p2) {
        $intent = p0;
        this$0 = p1;
        $newAppUserID$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$logIn$$inlined$log$1.invoke();
        return IdentityManager$logIn$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        this$0.getCurrentAppUserID();
        sx2.t(v8, 2, "Logging in from %s -> %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logIn$4
// ============================================================
package com.revenuecat.purchases.identity;

final class IdentityManager$logIn$4 extends Lambda {
    final String $newAppUserID;
    final String $oldAppUserID;
    final Function1 $onError;
    final Function2 $onSuccess;
    final IdentityManager this$0;

    public IdentityManager$logIn$4(IdentityManager p0, String p1, String p2, Function1 p3, Function2 p4) {
        this$0 = p0;
        $oldAppUserID = p1;
        $newAppUserID = p2;
        $onError = p3;
        $onSuccess = p4;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$logIn$4.invoke();
        return Unit.a;
    }

    public final void invoke() {
        IdentityManager.access$getBackend$p(this$0);
        new IdentityManager$logIn$4$1(this$0, $onSuccess, $oldAppUserID, $newAppUserID);
        Backend.logIn($oldAppUserID, $newAppUserID, new IdentityManager$logIn$4$1(..), $onError);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logIn$4$1
// ============================================================
package com.revenuecat.purchases.identity;

final class IdentityManager$logIn$4$1 extends Lambda {
    final String $newAppUserID;
    final String $oldAppUserID;
    final Function2 $onSuccess;
    final IdentityManager this$0;

    public IdentityManager$logIn$4$1(IdentityManager p0, Function2 p1, String p2, String p3) {
        this$0 = p0;
        $onSuccess = p1;
        $oldAppUserID = p2;
        $newAppUserID = p3;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.booleanValue();
        IdentityManager$logIn$4$1.invoke(p0, Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(CustomerInfo p0, boolean p1) {
        p0.getClass();
        new IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1(LogIntent.USER, $newAppUserID, p1);
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_10d:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder(Function0.invoke(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), StringBuilder.toString(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_236;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_236:
        IdentityManager.access$getDeviceCache$p(this$0);
        DeviceCache.clearCachesForAppUserID$purchases_defaultsRelease($oldAppUserID);
        IdentityManager.access$clearRemoteConfigThenOfferingsCaches(this$0, $newAppUserID);
        IdentityManager.access$getSubscriberAttributesCache$p(this$0);
        SubscriberAttributesCache.clearSubscriberAttributesIfSyncedForSubscriber($oldAppUserID);
        IdentityManager.access$getDeviceCache$p(this$0);
        DeviceCache.cacheAppUserID$purchases_defaultsRelease($newAppUserID);
        IdentityManager.access$getDeviceCache$p(this$0);
        DeviceCache.cacheCustomerInfo$purchases_defaultsRelease($newAppUserID, p0);
        IdentityManager.access$copySubscriberAttributesToNewUserIfOldIsAnonymous(this$0, $oldAppUserID, $newAppUserID);
        IdentityManager.access$getOfflineEntitlementsManager$p(this$0);
        OfflineEntitlementsManager.resetOfflineCustomerInfoCache();
        Boolean.valueOf(p1);
        $onSuccess.invoke(p0, Boolean.valueOf(..));
        return;
      L_26e:
        throw $onSuccess;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1 extends Lambda {
    final boolean $created$inlined;
    final LogIntent $intent;
    final String $newAppUserID$inlined;

    public IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1(LogIntent p0, String p1, boolean p2) {
        $intent = p0;
        $newAppUserID$inlined = p1;
        $created$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1.invoke();
        return IdentityManager$logIn$4$1$invoke$lambda$1$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        Boolean.valueOf($created$inlined);
        sx2.t(v8, 2, "Logged in successfully as %s. Created: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logOut$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$logOut$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public IdentityManager$logOut$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$logOut$$inlined$log$1.invoke();
        return IdentityManager$logOut$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Called logOut but the current user is anonymous");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logOut$3
// ============================================================
package com.revenuecat.purchases.identity;

final class IdentityManager$logOut$3 extends Lambda {
    final Function1 $completion;
    final IdentityManager this$0;

    public IdentityManager$logOut$3(IdentityManager p0, Function1 p1) {
        this$0 = p0;
        $completion = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$logOut$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        IdentityManager.access$generateRandomID(this$0);
        IdentityManager.access$resetAndSaveUserID(this$0, IdentityManager.access$generateRandomID(..));
        new IdentityManager$logOut$3$invoke$$inlined$log$1(LogIntent.USER);
        LogIntent.USER.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cc:
        $completion.invoke(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.identity.IdentityManager$logOut$3$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.identity;

public final class IdentityManager$logOut$3$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public IdentityManager$logOut$3$invoke$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        IdentityManager$logOut$3$invoke$$inlined$log$1.invoke();
        return IdentityManager$logOut$3$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Logged out successfully");
        return String.concat(..);
    }

}

