// Package bundle: com.wispr.flowapp (8 classes)

// ============================================================
// CLASS: com.wispr.flowapp.MainApplication
// ============================================================
package com.wispr.flowapp;

public class MainApplication extends xc2 {
    public static final int $stable = 8;
    public x63 analyticsInteractorLazy;
    private final CoroutineScope applicationScope;
    public x63 authenticatorRepositoryLazy;
    public x63 connectivityManagerLazy;
    public x63 customerIoInteractorLazy;
    public x63 featureFlagStateHolderLazy;
    public x63 historyLimitProviderLazy;
    public x63 localDataRetentionRepositoryLazy;
    public x63 monetizationGateLazy;
    public x63 onboardingSignOutResetCoordinatorLazy;
    public x63 sentryUserManagerLazy;
    public x63 sharedPrefsManagerLazy;
    public x63 subscriptionsClientLazy;
    public x63 userScopedPreferencesCoordinatorLazy;
    public x63 wordLimitNotificationCoordinatorLazy;

    public MainApplication() {
        new xc2();
        SupervisorKt.b();
        MainDispatcherLoader.a.plus(SupervisorKt.b(..));
        CoroutineScopeKt.a(a.plus(..));
        applicationScope = CoroutineScopeKt.a(..);
        return;
    }

    public static String a(AnalyticsInteractor p0) {
        MainApplication.onCreate$lambda$0$2$0(p0);
        return MainApplication.onCreate$lambda$0$2$0(..);
    }

    private final void assertAccessibilityProcessSplitInManifest() {
        return;
    }

    public static boolean b() {
        MainApplication.onCreate$lambda$0$1();
        return MainApplication.onCreate$lambda$0$1(..);
    }

    public static void c(MainApplication p0, ec3 p1, Lifecycle$Event p2) {
        MainApplication.onCreate$lambda$0$4(p0, p1, p2);
        return;
    }

    public static Unit d(FeatureFlagStateHolder p0, AnalyticsInteractor p1) {
        MainApplication.onCreate$lambda$0$2(p0, p1);
        return MainApplication.onCreate$lambda$0$2(..);
    }

    public static Unit e(MainApplication p0, TranscriptionHistoryLimitProvider$StorageLevel p1) {
        MainApplication.onCreate$lambda$0$3(p0, p1);
        return MainApplication.onCreate$lambda$0$3(..);
    }

    public static String f(AnalyticsInteractor p0) {
        MainApplication.onCreate$lambda$0$0(p0);
        return MainApplication.onCreate$lambda$0$0(..);
    }

    public static void g(MainApplication p0, SharedPrefsManager p1, boolean p2) {
        MainApplication.onCreate$lambda$0(p0, p1, p2);
        return;
    }

    private final boolean isAccessibilityProcess() {
        Application.getProcessName();
        if (if-eqz(Application.getProcessName(..))) goto L_11;
        d.m(Application.getProcessName(..), ":accessibility", 0);
        if (if-ne(d.m(..), 1)) goto L_11;
        return 1;
      L_11:
        return 0;
    }

    private static final void onCreate$lambda$0(MainApplication p0, SharedPrefsManager p1, boolean p2) {
        p0.getAnalyticsInteractorLazy();
        te1.get();
        te1.get(..).getClass();
        p0.getHistoryLimitProviderLazy();
        te1.get();
        te1.get(..).getClass();
        p0.getFeatureFlagStateHolderLazy();
        te1.get();
        te1.get(..).getClass();
        p1.migrateInstallScopedKeysIfNeeded();
        p0.getUserScopedPreferencesCoordinatorLazy();
        te1.get();
        te1.get(..).start();
        p0.getOnboardingSignOutResetCoordinatorLazy();
        te1.get();
        te1.get(..).a();
        new ib(4);
        e = te1.get(..);
        VarHandle.storeStoreFence();
        new lh3(18);
        AppLivenessCoordinator.INSTANCE.start(p0, p1, new ib(..), new lh3(..));
        new p02(15);
        e = te1.get(..);
        i = te1.get(..);
        VarHandle.storeStoreFence();
        ContextExtensionKt.initAnalytics$default(p0, 0, 0, new lh3(..), new p02(..), 2, 0);
        if (if-nez(p2)) goto L_85;
        te1.get(..).enableFeatureFlagTracking();
      L_85:
        p0.getCustomerIoInteractorLazy();
        te1.get();
        te1.get(..).initialize();
        new MainApplication$onCreate$4$4(p0, te1.get(..), 0);
        BuildersKt.d(applicationScope, 0, 0, new MainApplication$onCreate$4$4(..), 3);
        p0.getWordLimitNotificationCoordinatorLazy();
        te1.get();
        te1.get(..).start();
        new y02(19);
        e = p0;
        VarHandle.storeStoreFence();
        te1.get(..).setOnStorageWarning(new y02(..));
        te1.get(..).evaluate();
        new pu(3);
        e = p0;
        VarHandle.storeStoreFence();
        A.addObserver(new pu(..));
        MainServiceWatchdog.Companion.ensureStarted(p0, "application");
        return;
    }

    private static final String onCreate$lambda$0$0(AnalyticsInteractor p0) {
        p0.bubbleVisibilityDailyVariant();
        return AnalyticsInteractor.bubbleVisibilityDailyVariant(..);
    }

    private static final boolean onCreate$lambda$0$1() {
        AccessibilityServiceStateHolder.isBound();
        return AccessibilityServiceStateHolder.isBound(..);
    }

    private static final Unit onCreate$lambda$0$2(FeatureFlagStateHolder p0, AnalyticsInteractor p1) {
        p0.onFlagsChanged();
        p1.distinctId();
        FeatureFlagsState.INSTANCE.markLoaded(AnalyticsInteractor.distinctId(..));
        AppLivenessCoordinator.INSTANCE.onFlagsLoaded();
        FeatureFlagsState.INSTANCE.isLoaded();
        FeatureFlagsState.INSTANCE.getLoadCount();
        new ib(3);
        e = p1;
        VarHandle.storeStoreFence();
        r96.a.p(FeatureFlagsState.isLoaded(..), FeatureFlagsState.getLoadCount(..), new ib(..));
        return Unit.a;
    }

    private static final String onCreate$lambda$0$2$0(AnalyticsInteractor p0) {
        p0.tlsHandshakeTelemetryVariant();
        return AnalyticsInteractor.tlsHandshakeTelemetryVariant(..);
    }

    private static final Unit onCreate$lambda$0$3(MainApplication p0, TranscriptionHistoryLimitProvider$StorageLevel p1) {
        p1.getClass();
        ApplicationExtensionsKt.handleStorageLevel(p0, p1);
        return Unit.a;
    }

    private static final void onCreate$lambda$0$4(MainApplication p0, ec3 p1, Lifecycle$Event p2) {
        p1.getClass();
        p2.getClass();
        if (if-ne(p2, Lifecycle$Event.ON_START)) goto L_29;
        new MainApplication$onCreate$4$6$1(p0, 0);
        BuildersKt.d(applicationScope, DefaultIoScheduler.e, 0, new MainApplication$onCreate$4$6$1(..), 2);
        p0.getAuthenticatorRepositoryLazy();
        te1.get();
        te1.get(..).D0();
      L_29:
        return;
    }

    public final x63 getAnalyticsInteractorLazy() {
        if (if-eqz(analyticsInteractorLazy)) goto L_5;
        return analyticsInteractorLazy;
      L_5:
        Intrinsics.i("analyticsInteractorLazy");
        throw 0;
    }

    public final x63 getAuthenticatorRepositoryLazy() {
        if (if-eqz(authenticatorRepositoryLazy)) goto L_5;
        return authenticatorRepositoryLazy;
      L_5:
        Intrinsics.i("authenticatorRepositoryLazy");
        throw 0;
    }

    public final x63 getConnectivityManagerLazy() {
        if (if-eqz(connectivityManagerLazy)) goto L_5;
        return connectivityManagerLazy;
      L_5:
        Intrinsics.i("connectivityManagerLazy");
        throw 0;
    }

    public final x63 getCustomerIoInteractorLazy() {
        if (if-eqz(customerIoInteractorLazy)) goto L_5;
        return customerIoInteractorLazy;
      L_5:
        Intrinsics.i("customerIoInteractorLazy");
        throw 0;
    }

    public final x63 getFeatureFlagStateHolderLazy() {
        if (if-eqz(featureFlagStateHolderLazy)) goto L_5;
        return featureFlagStateHolderLazy;
      L_5:
        Intrinsics.i("featureFlagStateHolderLazy");
        throw 0;
    }

    public final x63 getHistoryLimitProviderLazy() {
        if (if-eqz(historyLimitProviderLazy)) goto L_5;
        return historyLimitProviderLazy;
      L_5:
        Intrinsics.i("historyLimitProviderLazy");
        throw 0;
    }

    public final x63 getLocalDataRetentionRepositoryLazy() {
        if (if-eqz(localDataRetentionRepositoryLazy)) goto L_5;
        return localDataRetentionRepositoryLazy;
      L_5:
        Intrinsics.i("localDataRetentionRepositoryLazy");
        throw 0;
    }

    public final x63 getMonetizationGateLazy() {
        if (if-eqz(monetizationGateLazy)) goto L_5;
        return monetizationGateLazy;
      L_5:
        Intrinsics.i("monetizationGateLazy");
        throw 0;
    }

    public final x63 getOnboardingSignOutResetCoordinatorLazy() {
        if (if-eqz(onboardingSignOutResetCoordinatorLazy)) goto L_5;
        return onboardingSignOutResetCoordinatorLazy;
      L_5:
        Intrinsics.i("onboardingSignOutResetCoordinatorLazy");
        throw 0;
    }

    public final x63 getSentryUserManagerLazy() {
        if (if-eqz(sentryUserManagerLazy)) goto L_5;
        return sentryUserManagerLazy;
      L_5:
        Intrinsics.i("sentryUserManagerLazy");
        throw 0;
    }

    public final x63 getSharedPrefsManagerLazy() {
        if (if-eqz(sharedPrefsManagerLazy)) goto L_5;
        return sharedPrefsManagerLazy;
      L_5:
        Intrinsics.i("sharedPrefsManagerLazy");
        throw 0;
    }

    public final x63 getSubscriptionsClientLazy() {
        if (if-eqz(subscriptionsClientLazy)) goto L_5;
        return subscriptionsClientLazy;
      L_5:
        Intrinsics.i("subscriptionsClientLazy");
        throw 0;
    }

    public final x63 getUserScopedPreferencesCoordinatorLazy() {
        if (if-eqz(userScopedPreferencesCoordinatorLazy)) goto L_5;
        return userScopedPreferencesCoordinatorLazy;
      L_5:
        Intrinsics.i("userScopedPreferencesCoordinatorLazy");
        throw 0;
    }

    public final x63 getWordLimitNotificationCoordinatorLazy() {
        if (if-eqz(wordLimitNotificationCoordinatorLazy)) goto L_5;
        return wordLimitNotificationCoordinatorLazy;
      L_5:
        Intrinsics.i("wordLimitNotificationCoordinatorLazy");
        throw 0;
    }

    public void onCreate() {
        SystemClock.uptimeMillis();
        d.b();
        if (if-nez(i)) goto L_1a;
        w.d(SystemClock.uptimeMillis(..), v1);
        d.b(..).g(this);
      L_1a:
        xc2.onCreate();
        ApplicationExtensionsKt.initSentry(this);
        MainApplication.isAccessibilityProcess();
        if (if-eqz(MainApplication.isAccessibilityProcess(..))) goto L_39;
        MainApplication.getSharedPrefsManagerLazy();
        te1.get();
        te1.get(..).init(this);
        d.c(this);
        return;
      L_39:
        MainApplication.assertAccessibilityProcessSplitInManifest();
        AuthStorageTelemetry.INSTANCE.configure(AuthStorageMetrics.INSTANCE, MainApplication$onCreate$1.d);
        AudioSharingTelemetry.INSTANCE.configure(AudioSharingMetrics.INSTANCE, MainApplication$onCreate$2.d);
        FileTranscribeTelemetry.INSTANCE.configure(FileTranscribeMetrics.INSTANCE);
        r96.a.g(TlsMetrics.INSTANCE);
        AuthSignalTelemetry.a.e(AuthSignalMetrics.INSTANCE, MainApplication$onCreate$3.d);
        MainApplication.getSharedPrefsManagerLazy();
        te1.get();
        te1.get(..).getClass();
        MainApplication.getSentryUserManagerLazy();
        te1.get();
        te1.get(..).getClass();
        te1.get(..).start();
        ApplicationExtensionsKt.initAppsFlyer(this);
        f35.a.getOrCreateKotlinClass(MainApplication.class);
        SentryExtensionKt.checkConfigurationCompatibility(g35.getOrCreateKotlinClass(..));
        te1.get(..).init(this);
        te1.get(..).backfillStylePersonalizationIfNeeded();
        te1.get(..).getBoolean("isOnboardingCompleted", 0);
        BubbleEligibilityGate.INSTANCE.seedOnboardingComplete(SharedPrefsManager.getBoolean(..));
        StylePersonalizationPrefsKt.readStylePersonalizationSnapshot(te1.get(..), 0);
        StylePersonalizationState.INSTANCE.seed(StylePersonalizationPrefsKt.readStylePersonalizationSnapshot(..));
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new pk3(0);
        i = this;
        v = te1.get(..);
        e = SharedPrefsManager.getBoolean(..);
        VarHandle.storeStoreFence();
        new Handler(..).post(new pk3(..));
        d.c(this);
        return;
    }

    public void onTerminate() {
        MainApplication.isAccessibilityProcess();
        if (if-nez(MainApplication.isAccessibilityProcess(..))) goto L_15;
        MainApplication.getConnectivityManagerLazy();
        te1.get();
        te1.get(..).cleanup();
      L_15:
        Application.onTerminate();
        return;
    }

    public final void setAnalyticsInteractorLazy(x63 p0) {
        p0.getClass();
        analyticsInteractorLazy = p0;
        return;
    }

    public final void setAuthenticatorRepositoryLazy(x63 p0) {
        p0.getClass();
        authenticatorRepositoryLazy = p0;
        return;
    }

    public final void setConnectivityManagerLazy(x63 p0) {
        p0.getClass();
        connectivityManagerLazy = p0;
        return;
    }

    public final void setCustomerIoInteractorLazy(x63 p0) {
        p0.getClass();
        customerIoInteractorLazy = p0;
        return;
    }

    public final void setFeatureFlagStateHolderLazy(x63 p0) {
        p0.getClass();
        featureFlagStateHolderLazy = p0;
        return;
    }

    public final void setHistoryLimitProviderLazy(x63 p0) {
        p0.getClass();
        historyLimitProviderLazy = p0;
        return;
    }

    public final void setLocalDataRetentionRepositoryLazy(x63 p0) {
        p0.getClass();
        localDataRetentionRepositoryLazy = p0;
        return;
    }

    public final void setMonetizationGateLazy(x63 p0) {
        p0.getClass();
        monetizationGateLazy = p0;
        return;
    }

    public final void setOnboardingSignOutResetCoordinatorLazy(x63 p0) {
        p0.getClass();
        onboardingSignOutResetCoordinatorLazy = p0;
        return;
    }

    public final void setSentryUserManagerLazy(x63 p0) {
        p0.getClass();
        sentryUserManagerLazy = p0;
        return;
    }

    public final void setSharedPrefsManagerLazy(x63 p0) {
        p0.getClass();
        sharedPrefsManagerLazy = p0;
        return;
    }

    public final void setSubscriptionsClientLazy(x63 p0) {
        p0.getClass();
        subscriptionsClientLazy = p0;
        return;
    }

    public final void setUserScopedPreferencesCoordinatorLazy(x63 p0) {
        p0.getClass();
        userScopedPreferencesCoordinatorLazy = p0;
        return;
    }

    public final void setWordLimitNotificationCoordinatorLazy(x63 p0) {
        p0.getClass();
        wordLimitNotificationCoordinatorLazy = p0;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$1
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$1 extends FunctionReferenceImpl {
    public static final MainApplication$onCreate$1 d;

    static <clinit>() {
        new FunctionReferenceImpl(0, AuthStorageTelemetryFlagKt.class, "authStorageTelemetryEnabled", "authStorageTelemetryEnabled()Ljava/lang/Boolean;", 1);
        d = new FunctionReferenceImpl(..);
        return;
    }

    public final Object invoke() {
        AuthStorageTelemetryFlagKt.authStorageTelemetryEnabled();
        return AuthStorageTelemetryFlagKt.authStorageTelemetryEnabled(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$2
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$2 extends FunctionReferenceImpl {
    public static final MainApplication$onCreate$2 d;

    static <clinit>() {
        new FunctionReferenceImpl(0, AudioSharingTelemetryFlagKt.class, "audioSharingTelemetryEnabled", "audioSharingTelemetryEnabled()Ljava/lang/Boolean;", 1);
        d = new FunctionReferenceImpl(..);
        return;
    }

    public final Object invoke() {
        AudioSharingTelemetryFlagKt.audioSharingTelemetryEnabled();
        return AudioSharingTelemetryFlagKt.audioSharingTelemetryEnabled(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$3
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$3 extends FunctionReferenceImpl {
    public static final MainApplication$onCreate$3 d;

    static <clinit>() {
        new FunctionReferenceImpl(0, AuthSignalTelemetryFlagKt.class, "authSignalTelemetryEnabled", "authSignalTelemetryEnabled()Ljava/lang/Boolean;", 1);
        d = new FunctionReferenceImpl(..);
        return;
    }

    public final Object invoke() {
        AuthSignalTelemetryFlagKt.authSignalTelemetryEnabled();
        return AuthSignalTelemetryFlagKt.authSignalTelemetryEnabled(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$4$4
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$4$4 extends SuspendLambda {
    public int d;
    public final MainApplication e;
    public final FeatureFlagStateHolder i;

    public MainApplication$onCreate$4$4(MainApplication p0, FeatureFlagStateHolder p1, nv0 p2) {
        e = p0;
        i = p1;
        new SuspendLambda(2, p2);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new MainApplication$onCreate$4$4(e, i, p1);
        return new MainApplication$onCreate$4$4(..);
    }

    public final Object invoke(Object p0, Object p1) {
        MainApplication$onCreate$4$4.create(p0, p1);
        MainApplication$onCreate$4$4.invokeSuspend(Unit.a);
        return MainApplication$onCreate$4$4.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_16;
        if (if-ne(d, 1)) goto L_10;
        b.b(p0);
      L_10:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_16:
        b.b(p0);
        e.getMonetizationGateLazy();
        te1.get();
        te1.get(..).isEnabledFlow();
        RemoteConfigKeys.getKey();
        i.flagFlow(RemoteConfigKeys.getKey(..), 1);
        FlowKt.b(i);
        ServiceStateHolder.INSTANCE.isRunning();
        new SuspendLambda(5, 0);
        FlowKt.h(MonetizationGate.isEnabledFlow(..), FeatureFlagStateHolder.flagFlow(..), FlowKt.b(..), ServiceStateHolder.isRunning(..), new SuspendLambda(..));
        new SuspendLambda(2, 0);
        d = 1;
        FlowKt.t(FlowKt.h(..), new SuspendLambda(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(FlowKt.t(..), CoroutineSingletons.d)) goto L_5e;
        return CoroutineSingletons.d;
      L_5e:
        e.getSubscriptionsClientLazy();
        te1.get();
        te1.get(..).initialize();
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$4$4$1
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$4$4$1 extends SuspendLambda {
    public boolean d;
    public boolean e;
    public Lifecycle$State i;
    public boolean v;

    public final Object invoke(Object p0, Object p1, Object p2, Object p3, Object p4) {
        p0.booleanValue();
        p1.booleanValue();
        p3.booleanValue();
        new SuspendLambda(5, p4);
        d = Boolean.booleanValue(..);
        e = Boolean.booleanValue(..);
        i = p2;
        v = Boolean.booleanValue(..);
        new SuspendLambda(..).invokeSuspend(Unit.a);
        return MainApplication$onCreate$4$4$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        i.compareTo(Lifecycle$State.v);
        if (if-ltz(Enum.compareTo(..))) goto L_19;
      L_19:
      L_1a:
        BillingInitPolicy.INSTANCE.shouldInitialize(d, e, 0, v);
        Boolean.valueOf(BillingInitPolicy.shouldInitialize(..));
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$4$4$2
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$4$4$2 extends SuspendLambda {
    public boolean d;

    public final nv0 create(Object p0, nv0 p1) {
        new SuspendLambda(2, p1);
        p0.booleanValue();
        d = Boolean.booleanValue(..);
        return new SuspendLambda(..);
    }

    public final Object invoke(Object p0, Object p1) {
        p0.booleanValue();
        MainApplication$onCreate$4$4$2.create(p0, p1);
        MainApplication$onCreate$4$4$2.invokeSuspend(Unit.a);
        return MainApplication$onCreate$4$4$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        b.b(p0);
        Boolean.valueOf(d);
        return Boolean.valueOf(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.MainApplication$onCreate$4$6$1
// ============================================================
package com.wispr.flowapp;

final class MainApplication$onCreate$4$6$1 extends SuspendLambda {
    public int d;
    public final MainApplication e;

    public MainApplication$onCreate$4$6$1(MainApplication p0, nv0 p1) {
        e = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new MainApplication$onCreate$4$6$1(e, p1);
        return new MainApplication$onCreate$4$6$1(..);
    }

    public final Object invoke(Object p0, Object p1) {
        MainApplication$onCreate$4$6$1.create(p0, p1);
        MainApplication$onCreate$4$6$1.invokeSuspend(Unit.a);
        return MainApplication$onCreate$4$6$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(d)) goto L_14;
        if (if-ne(d, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        e.getLocalDataRetentionRepositoryLazy();
        te1.get();
        d = 1;
        te1.get(..).enforceForCurrentAccount(0);
        if (if-ne(LocalDataRetentionRepository.enforceForCurrentAccount(..), CoroutineSingletons.d)) goto L_2e;
        return CoroutineSingletons.d;
      L_2e:
        return Unit.a;
    }

}

