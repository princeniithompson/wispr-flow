// Package bundle: com.wispr.flowapp.activity (72 classes)

// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity extends Hilt_AccessibilitySettingsPipActivity {
    public static final int $stable = 0;
    private static final String ACTION_ACCESSIBILITY_DETAILS_SETTINGS = "android.settings.ACCESSIBILITY_DETAILS_SETTINGS";
    private static final Rational COMPOSABLE_ASPECT_RATIO = null;
    public static final AccessibilitySettingsPipActivity$Companion Companion = null;
    private static final String EXTRA_COMPONENT_NAME = "android.intent.extra.COMPONENT_NAME";
    private static final String EXTRA_CONTENT_MODE = "extra_content_mode";
    private static final String EXTRA_GHOST_KIND = "extra_ghost_kind";
    private static final String FALLBACK_TRIGGER_HARD_CAP = "hard_cap";
    private static final String FALLBACK_TRIGGER_TIMER = "timer";
    private static final long FIRST_FRAME_PIP_TIMEOUT_MS = 1500L;
    private static final long GHOST_BOUND_RECHECK_DELAY_MS = 1500L;
    private static final String LATENCY_SOURCE_AUTO_ENTER = "auto_enter";
    private static final String LATENCY_SOURCE_REQUEST = "request";
    private static final Rational VIDEO_ASPECT_RATIO;
    private static final long pipBackground;
    private final AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1 accessibilitySettingsObserver;
    public AnalyticsInteractor analyticsInteractor;
    private pp1 boundPlayer;
    private AccessibilitySettingsPipActivity$PipContentMode contentMode;
    public PipAccessibilityDelayGate delayGate;
    private final AccessibilitySettingsPipActivity$firstFrameListener$1 firstFrameListener;
    private boolean firstFrameRendered;
    private final Runnable firstFrameTimeoutFallback;
    private final Runnable ghostBoundRecheck;
    private GhostKind ghostKind;
    private final Runnable hardCapFallback;
    private boolean hasEnteredPipOnce;
    private boolean hasOpenedAccessibilitySettings;
    private boolean hasRequestedPip;
    private final Runnable launchSettingsFallback;
    private final Handler mainHandler;
    private final Function1 onVideoPlayerBoundCallback;
    private final Function0 onVideoPlayerReleasedCallback;
    private long pendingFallbackDelayMs;
    private String pendingFallbackTrigger;
    private boolean pendingOpenSettings;
    private String pipDelaySource;
    private boolean pipDelaysResolved;
    private boolean pipEntryDeferred;
    private String pipOemGroup;
    private boolean pipOutcomeReported;
    private long pipRequestUptimeMs;
    private long resolvedFallbackMs;
    private long resolvedHardCapMs;

    static <clinit>() {
        new AccessibilitySettingsPipActivity$Companion(0);
        Companion = new AccessibilitySettingsPipActivity$Companion(..);
        $stable = 8;
        new Rational(286, 190);
        COMPOSABLE_ASPECT_RATIO = new Rational(..);
        new Rational(85, 128);
        VIDEO_ASPECT_RATIO = new Rational(..);
        ColorKt.getNeutral800();
        pipBackground = ColorKt.getNeutral800(..);
        return;
    }

    public AccessibilitySettingsPipActivity() {
        new Hilt_AccessibilitySettingsPipActivity();
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        mainHandler = new Handler(..);
        contentMode = AccessibilitySettingsPipActivity$PipContentMode.VIDEO;
        ghostKind = GhostKind.None;
        pipOemGroup = "";
        pipDelaySource = "default";
        new AccessibilitySettingsPipActivity$firstFrameListener$1(new Hilt_AccessibilitySettingsPipActivity(..));
        firstFrameListener = new AccessibilitySettingsPipActivity$firstFrameListener$1(..);
        new h5(0);
        e = new Hilt_AccessibilitySettingsPipActivity(..);
        VarHandle.storeStoreFence();
        firstFrameTimeoutFallback = new h5(..);
        new AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1(new Hilt_AccessibilitySettingsPipActivity(..));
        onVideoPlayerBoundCallback = new AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1(..);
        new AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1(new Hilt_AccessibilitySettingsPipActivity(..));
        onVideoPlayerReleasedCallback = new AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1(..);
        new AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1(new Hilt_AccessibilitySettingsPipActivity(..), new Handler(..));
        accessibilitySettingsObserver = new AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1(..);
        new h5(1);
        e = new Hilt_AccessibilitySettingsPipActivity(..);
        VarHandle.storeStoreFence();
        ghostBoundRecheck = new h5(..);
        new h5(2);
        e = new Hilt_AccessibilitySettingsPipActivity(..);
        VarHandle.storeStoreFence();
        launchSettingsFallback = new h5(..);
        new h5(3);
        e = new Hilt_AccessibilitySettingsPipActivity(..);
        VarHandle.storeStoreFence();
        hardCapFallback = new h5(..);
        return;
    }

    public static final PictureInPictureParams access$buildAccessibilityPipParams(AccessibilitySettingsPipActivity p0) {
        p0.buildAccessibilityPipParams();
        return AccessibilitySettingsPipActivity.buildAccessibilityPipParams(..);
    }

    public static final boolean access$dismissIfAccessibilityEnabled(AccessibilitySettingsPipActivity p0, String p1) {
        p0.dismissIfAccessibilityEnabled(p1);
        return AccessibilitySettingsPipActivity.dismissIfAccessibilityEnabled(..);
    }

    public static final AccessibilitySettingsPipActivity$PipContentMode access$getContentMode$p(AccessibilitySettingsPipActivity p0) {
        return contentMode;
    }

    public static final Runnable access$getGhostBoundRecheck$p(AccessibilitySettingsPipActivity p0) {
        return ghostBoundRecheck;
    }

    public static final Handler access$getMainHandler$p(AccessibilitySettingsPipActivity p0) {
        return mainHandler;
    }

    public static final boolean access$isCurrentlyInPip(AccessibilitySettingsPipActivity p0) {
        p0.isCurrentlyInPip();
        return AccessibilitySettingsPipActivity.isCurrentlyInPip(..);
    }

    public static final boolean access$isPipSupported(AccessibilitySettingsPipActivity p0) {
        p0.isPipSupported();
        return AccessibilitySettingsPipActivity.isPipSupported(..);
    }

    public static final void access$onFirstFrameRendered(AccessibilitySettingsPipActivity p0) {
        p0.onFirstFrameRendered();
        return;
    }

    public static final void access$onVideoPlayerBound(AccessibilitySettingsPipActivity p0, pp1 p1) {
        p0.onVideoPlayerBound(p1);
        return;
    }

    public static final void access$onVideoPlayerReleased(AccessibilitySettingsPipActivity p0) {
        p0.onVideoPlayerReleased();
        return;
    }

    private final PictureInPictureParams buildAccessibilityPipParams() {
        contentMode.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1c;
        if (if-eq(Enum.ordinal(..), 2)) goto L_19;
        if (if-ne(Enum.ordinal(..), 3)) goto L_14;
      L_14:
        ra0.d();
        return 0;
      L_19:
      L_1c:
      L_1e:
        new PictureInPictureParams$Builder();
        PictureInPictureParams$Builder.setAspectRatio(AccessibilitySettingsPipActivity.VIDEO_ASPECT_RATIO);
        PictureInPictureParams$Builder.setAutoEnterEnabled(1);
        PictureInPictureParams$Builder.setSeamlessResizeEnabled(0);
        PictureInPictureParams$Builder.build();
        Object.getClass();
        return PictureInPictureParams$Builder.build(..);
    }

    private final String contentModeName() {
        contentMode.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        return String.toLowerCase(..);
    }

    private final boolean dismissIfAccessibilityEnabled(String p0) {
        if (if-ne(contentMode, AccessibilitySettingsPipActivity$PipContentMode.GHOST_GUIDE)) goto L_15;
        ContextExtensionKt.readAccessibilityBindingState(this);
        AccessibilityBindingState.getBoundPerManager();
        Intrinsics.c(AccessibilityBindingState.getBoundPerManager(..), Boolean.TRUE);
      L_15:
        ContextExtensionKt.isAccessibilityServiceEnabled(this);
      L_19:
        if (if-nez(ContextExtensionKt.isAccessibilityServiceEnabled(..))) goto L_1d;
        return 0;
      L_1d:
        KotlinExtensionKt.tag(0);
        new StringBuilder("Closing accessibility PiP because permission is enabled (");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        mainHandler.removeCallbacks(launchSettingsFallback);
        mainHandler.removeCallbacks(hardCapFallback);
        0.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_4e;
        0.finish();
      L_4e:
        return 1;
    }

    private final void ensurePipDelaysResolved() {
        if (if-eqz(pipDelaysResolved)) goto L_5;
        return;
      L_5:
        AccessibilitySettingsPipActivity.getDelayGate();
        AccessibilitySettingsPipActivity.isVideoMode();
        PipAccessibilityDelayGate.resolve(AccessibilitySettingsPipActivity.isVideoMode(..));
        PipDelayResolution.getOemGroup();
        pipOemGroup = PipDelayResolution.getOemGroup(..);
        PipDelayResolution.getDelaySource();
        pipDelaySource = PipDelayResolution.getDelaySource(..);
        PipDelayResolution.getDelays();
        PipDelayResolution.getDelays(..).getFallbackMs();
        resolvedFallbackMs = ResolvedPipDelays.getFallbackMs(..);
        PipDelayResolution.getDelays();
        PipDelayResolution.getDelays(..).getHardCapMs();
        resolvedHardCapMs = ResolvedPipDelays.getHardCapMs(..);
        pipDelaysResolved = 1;
        return;
    }

    private final void enterAccessibilityPipNow() {
        if (if-nez(hasEnteredPipOnce)) goto L_af;
        Activity.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_af;
        if (if-eqz(pipOutcomeReported)) goto L_10;
      L_10:
        hasEnteredPipOnce = 1;
        pipEntryDeferred = 0;
        mainHandler.removeCallbacks(firstFrameTimeoutFallback);
        AccessibilitySettingsPipActivity.ensurePipDelaysResolved();
        AccessibilitySettingsPipActivity.buildAccessibilityPipParams();
        SystemClock.uptimeMillis();
        pipRequestUptimeMs = SystemClock.uptimeMillis(..);
        Activity.setPictureInPictureParams(AccessibilitySettingsPipActivity.buildAccessibilityPipParams(..));
        Activity.enterPictureInPictureMode(AccessibilitySettingsPipActivity.buildAccessibilityPipParams(..));
        Boolean.valueOf(Activity.enterPictureInPictureMode(..));
        b.a(Boolean.valueOf(..));
      L_3f:
        if (if-eqz(v3)) goto L_46;
      L_46:
        Boolean.FALSE.booleanValue();
        KotlinExtensionKt.tag(this);
        new StringBuilder("Requested onboarding accessibility PiP: entered=");
        new StringBuilder(..).append(Boolean.booleanValue(..));
        new StringBuilder(..).append(" fallback=");
        new StringBuilder(..).append(resolvedFallbackMs, v4);
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        if (if-eqz(Boolean.booleanValue(..))) goto L_9f;
        AccessibilitySettingsPipActivity.getAnalyticsInteractor();
        AccessibilitySettingsPipActivity.contentModeName();
        AnalyticsInteractor.captureOnboardingPipLaunched(AccessibilitySettingsPipActivity.contentModeName(..), pipOemGroup, resolvedFallbackMs, v8, pipDelaySource);
        mainHandler.removeCallbacks(launchSettingsFallback);
        mainHandler.removeCallbacks(hardCapFallback);
        mainHandler.postDelayed(launchSettingsFallback, resolvedFallbackMs, StringBuilder.toString(..));
        mainHandler.postDelayed(hardCapFallback, resolvedHardCapMs, StringBuilder.toString(..));
      L_9f:
        AccessibilitySettingsPipActivity.getAnalyticsInteractor();
        AnalyticsInteractor.captureOnboardingPipNotShown();
        AccessibilitySettingsPipActivity.markPipOutcomeReported();
        AccessibilitySettingsPipActivity.openAccessibilitySettings(hardCapFallback);
        Activity.finish();
      L_af:
        return;
    }

    public static void f(AccessibilitySettingsPipActivity p0) {
        AccessibilitySettingsPipActivity.scheduleEnterAccessibilityPip$lambda$0(p0);
        return;
    }

    private static final void firstFrameTimeoutFallback$lambda$0(AccessibilitySettingsPipActivity p0) {
        if (if-eqz(pipEntryDeferred)) goto L_21;
        if (if-nez(hasEnteredPipOnce)) goto L_21;
        p0.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_21;
        KotlinExtensionKt.tag(p0);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "PiP first-frame timeout; entering PiP without a rendered frame");
        p0.getAnalyticsInteractor();
        AnalyticsInteractor.captureOnboardingPipFirstFrameTimeout();
        p0.enterAccessibilityPipNow();
      L_21:
        return;
    }

    public static void g(AccessibilitySettingsPipActivity p0) {
        AccessibilitySettingsPipActivity.firstFrameTimeoutFallback$lambda$0(p0);
        return;
    }

    private static final void ghostBoundRecheck$lambda$0(AccessibilitySettingsPipActivity p0) {
        p0.dismissIfAccessibilityEnabled("ghost-bound-recheck");
        return;
    }

    public static void h(AccessibilitySettingsPipActivity p0) {
        AccessibilitySettingsPipActivity.ghostBoundRecheck$lambda$0(p0);
        return;
    }

    private static final void hardCapFallback$lambda$0(AccessibilitySettingsPipActivity p0) {
        if (if-nez(pipOutcomeReported)) goto L_14;
        KotlinExtensionKt.tag(p0);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "PiP hard-cap reached; opening accessibility settings so the user is not stranded");
        p0.openFallbackSettings("hard_cap", resolvedHardCapMs, v2);
      L_14:
        return;
    }

    public static Unit i(AccessibilitySettingsPipActivity p0, yo0 p1, int p2) {
        AccessibilitySettingsPipActivity.onCreate$lambda$2(p0, p1, p2);
        return AccessibilitySettingsPipActivity.onCreate$lambda$2(..);
    }

    private final void installBackHandler() {
        en0.getOnBackPressedDispatcher();
        new AccessibilitySettingsPipActivity$installBackHandler$1(this);
        en0.getOnBackPressedDispatcher(..).a(this, new AccessibilitySettingsPipActivity$installBackHandler$1(..));
        return;
    }

    private final boolean isCurrentlyInPip() {
        Activity.isInPictureInPictureMode();
        return Activity.isInPictureInPictureMode(..);
    }

    private final boolean isPipSupported() {
        Context.getPackageManager();
        Context.getPackageManager(..).hasSystemFeature("android.software.picture_in_picture");
        return PackageManager.hasSystemFeature(..);
    }

    private final boolean isVideoMode() {
        if (if-ne(contentMode, AccessibilitySettingsPipActivity$PipContentMode.VIDEO)) goto L_8;
        return 1;
      L_8:
        return 0;
    }

    public static void j(AccessibilitySettingsPipActivity p0) {
        AccessibilitySettingsPipActivity.launchSettingsFallback$lambda$0(p0);
        return;
    }

    public static void k(AccessibilitySettingsPipActivity p0) {
        AccessibilitySettingsPipActivity.hardCapFallback$lambda$0(p0);
        return;
    }

    public static Unit l(AccessibilitySettingsPipActivity p0, yo0 p1, int p2) {
        AccessibilitySettingsPipActivity.onCreate$lambda$2$0(p0, p1, p2);
        return AccessibilitySettingsPipActivity.onCreate$lambda$2$0(..);
    }

    private static final void launchSettingsFallback$lambda$0(AccessibilitySettingsPipActivity p0) {
        if (if-nez(pipOutcomeReported)) goto L_1a;
        p0.isCurrentlyInPip();
        if (if-eqz(AccessibilitySettingsPipActivity.isCurrentlyInPip(..))) goto L_1a;
        KotlinExtensionKt.tag(p0);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "PiP callback delayed; opening accessibility settings via fallback");
        p0.openFallbackSettings("timer", resolvedFallbackMs, v2);
      L_1a:
        return;
    }

    public static Unit m(AccessibilitySettingsPipActivity p0) {
        AccessibilitySettingsPipActivity.onCreate$lambda$2$0$1$0(p0);
        return AccessibilitySettingsPipActivity.onCreate$lambda$2$0$1$0(..);
    }

    private final void markPipOutcomeReported() {
        pipOutcomeReported = 1;
        pipEntryDeferred = 0;
        mainHandler.removeCallbacks(launchSettingsFallback);
        mainHandler.removeCallbacks(hardCapFallback);
        mainHandler.removeCallbacks(firstFrameTimeoutFallback);
        return;
    }

    private static final Unit onCreate$lambda$2(AccessibilitySettingsPipActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_2e;
        new j5(0);
        e = p0;
        VarHandle.storeStoreFence();
        i13.E(-702251419, new j5(..), p1);
        ThemeKt.FlowAppTheme(0, 0, i13.E(..), p1, 384, 3);
      L_2e:
        p1.Y();
      L_31:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$2$0(AccessibilitySettingsPipActivity p0, yo0 p1, int p2) {
        if (if-eq(v1, 2)) goto L_b;
      L_b:
      L_c:
        p1.V(v5, 0);
        if (if-eqz(gp0.V(..))) goto L_f2;
        nx3.q(b.c, AccessibilitySettingsPipActivity.pipBackground, v6, np3.O);
        p1.Q();
        if (if-ne(gp0.Q(..), xo0.a)) goto L_31;
        t40.d();
        p1.o0(t40.d(..));
      L_31:
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_40;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_4d;
      L_40:
        new i5(0);
        e = p0;
        VarHandle.storeStoreFence();
        p1.o0(new i5(..));
      L_4d:
        e.b(nx3.q(..), t40.d(..), 0, 0, 0, new i5(..), 28);
        x40.d(g26.L, 0);
        Long.hashCode(T, np3.O);
        p1.l();
        b.d(p1, e.b(..));
        Object.getClass();
        p1.i0();
        if (if-eqz(S)) goto L_7f;
        p1.k(d.b);
      L_7f:
        p1.r0();
      L_82:
        ha4.z(p1, x40.d(..), d.g);
        ha4.z(p1, gp0.l(..), d.f);
        Integer.valueOf(Long.hashCode(..));
        ha4.s(p1, Integer.valueOf(..), d.j);
        ha4.w(p1, d.k);
        ha4.z(p1, b.d(..), d.d);
        contentMode.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_de;
        if (if-eq(Enum.ordinal(..), 2)) goto L_d1;
        if (if-ne(Enum.ordinal(..), 3)) goto L_c9;
        p1.e0(1974942719);
        DeviceProtectionManager.requiresAutostartForGhostRecovery$default(DeviceProtectionManager.INSTANCE, 0, 1, 0);
        AccessibilityGhostGuideComposableKt.AccessibilityGhostGuideComposable(ghostKind, DeviceProtectionManager.requiresAutostartForGhostRecovery$default(..), 0, p1, 0, 4);
        p1.q(0);
      L_c9:
        xp5.r(1587711176, p1, 0);
        throw xp5.r(..);
      L_d1:
        p1.e0(1974786262);
        AccessibilitySettingsPipGuideComposableKt.AccessibilitySettingsPipGuideComposable(0, p1, 0, 1);
        p1.q(0);
      L_de:
        p1.e0(1974456763);
        AccessibilitySettingsPipVideoComposableKt.AccessibilitySettingsPipVideoComposable(onVideoPlayerBoundCallback, onVideoPlayerReleasedCallback, p1, 0, 0);
        p1.q(0);
      L_ee:
        p1.q(1);
      L_f2:
        p1.Y();
      L_f5:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$2$0$1$0(AccessibilitySettingsPipActivity p0) {
        p0.reenterPipIfExpanded();
        return Unit.a;
    }

    private final void onFirstFrameRendered() {
        if (if-eqz(firstFrameRendered)) goto L_5;
      L_5:
        firstFrameRendered = 1;
        if (if-eqz(pipEntryDeferred)) goto L_13;
        if (if-nez(hasEnteredPipOnce)) goto L_13;
        AccessibilitySettingsPipActivity.enterAccessibilityPipNow();
      L_13:
        return;
    }

    private final void onVideoPlayerBound(pp1 p0) {
        if (if-ne(boundPlayer, p0)) goto L_5;
        return;
      L_5:
        if (if-eqz(boundPlayer)) goto L_e;
        boundPlayer.x(firstFrameListener);
      L_e:
        boundPlayer = p0;
        firstFrameRendered = 0;
        firstFrameListener.getClass();
        l.a(firstFrameListener);
        return;
    }

    private final void onVideoPlayerReleased() {
        if (if-eqz(boundPlayer)) goto L_b;
        boundPlayer.x(firstFrameListener);
      L_b:
        boundPlayer = 0;
        return;
    }

    private final AccessibilitySettingsPipActivity$OpenResult openAccessibilitySettings(boolean p0) {
        if (if-eqz(hasOpenedAccessibilitySettings)) goto L_7;
        return AccessibilitySettingsPipActivity$OpenResult.LAUNCHED;
      L_7:
        AccessibilitySettingsPipActivity.dismissIfAccessibilityEnabled("openAccessibilitySettings");
        if (if-eqz(AccessibilitySettingsPipActivity.dismissIfAccessibilityEnabled(..))) goto L_12;
        return AccessibilitySettingsPipActivity$OpenResult.DISMISSED;
      L_12:
        if (if-eqz(p0)) goto L_2b;
        en0.getLifecycle();
        en0.getLifecycle(..).getCurrentState();
        Lifecycle.getCurrentState(..).compareTo(Lifecycle$State.v);
        if (if-ltz(Enum.compareTo(..))) goto L_26;
      L_26:
        pendingOpenSettings = 1;
        return AccessibilitySettingsPipActivity$OpenResult.DEFERRED;
      L_2b:
        if (if-ne(contentMode, AccessibilitySettingsPipActivity$PipContentMode.GHOST_GUIDE)) goto L_3f;
        Context.getPackageName();
        Context.getPackageName(..).getClass();
        AccessibilitySettingsPipActivity$Companion.ghostSettingsIntentCandidates$app(Context.getPackageName(..));
      L_3f:
        new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        new Intent(..).addFlags(0x10000000);
        a.c(new Intent(..));
      L_4f:
        if (if-eqz(a.c(..))) goto L_58;
        a.c(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_58;
      L_58:
        a.c(..).iterator();
      L_5c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_91;
        Iterable.iterator(..).next();
        Context.startActivity(Iterator.next(..));
        b.a(Unit.a);
      L_77:
        if (if-nez(b.a(..))) goto L_5c;
        hasOpenedAccessibilitySettings = 1;
        pendingOpenSettings = 0;
        mainHandler.removeCallbacks(launchSettingsFallback);
        mainHandler.removeCallbacks(hardCapFallback);
      L_91:
        KotlinExtensionKt.tag(AccessibilitySettingsPipActivity$OpenResult.LAUNCHED);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "Failed to open accessibility settings from PiP");
        Activity.finish();
      L_9f:
        return AccessibilitySettingsPipActivity$OpenResult.FAILED;
    }

    public static AccessibilitySettingsPipActivity$OpenResult openAccessibilitySettings$default(AccessibilitySettingsPipActivity p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.openAccessibilitySettings(1);
        return AccessibilitySettingsPipActivity.openAccessibilitySettings(..);
    }

    private final void openFallbackSettings(String p0, long p1) {
        AccessibilitySettingsPipActivity.markPipOutcomeReported();
        pendingFallbackTrigger = p0;
        pendingFallbackDelayMs = p1;
        AccessibilitySettingsPipActivity.openAccessibilitySettings$default(this, 0, 1, 0);
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_29;
        if (if-eq(Enum.ordinal(..), 2)) goto L_28;
        if (if-eq(Enum.ordinal(..), 3)) goto L_26;
        if (if-ne(Enum.ordinal(..), 4)) goto L_22;
      L_22:
        ra0.d();
        return;
      L_26:
        pendingFallbackTrigger = 0;
      L_28:
        return;
      L_29:
        AccessibilitySettingsPipActivity.reportPendingFallback();
        return;
    }

    private final void reenterPipIfExpanded() {
        AccessibilitySettingsPipActivity.isCurrentlyInPip();
        if (if-nez(AccessibilitySettingsPipActivity.isCurrentlyInPip(..))) goto L_3b;
        AccessibilitySettingsPipActivity.isPipSupported();
        if (if-eqz(AccessibilitySettingsPipActivity.isPipSupported(..))) goto L_3b;
        Activity.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_3b;
        AccessibilitySettingsPipActivity.buildAccessibilityPipParams();
        Activity.enterPictureInPictureMode(AccessibilitySettingsPipActivity.buildAccessibilityPipParams(..));
        Boolean.valueOf(Activity.enterPictureInPictureMode(..));
        b.a(Boolean.valueOf(..));
      L_28:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_3b;
        KotlinExtensionKt.tag(this);
        Result.b(..).getMessage();
        g.y("Failed to re-enter PiP: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..));
      L_3b:
        return;
    }

    private final void registerAccessibilitySettingsObserver() {
        Context.getContentResolver();
        Settings$Secure.getUriFor("accessibility_enabled");
        Context.getContentResolver(..).registerContentObserver(Settings$Secure.getUriFor(..), 0, accessibilitySettingsObserver);
        Context.getContentResolver();
        Settings$Secure.getUriFor("enabled_accessibility_services");
        Context.getContentResolver(..).registerContentObserver(Settings$Secure.getUriFor(..), 0, accessibilitySettingsObserver);
        return;
    }

    private final void reportPendingFallback() {
        if (if-nez(pendingFallbackTrigger)) goto L_5;
        return;
      L_5:
        AccessibilitySettingsPipActivity.getAnalyticsInteractor();
        AccessibilitySettingsPipActivity.contentModeName();
        AnalyticsInteractor.captureOnboardingPipFallbackLaunched(AccessibilitySettingsPipActivity.contentModeName(..), pipOemGroup, pendingFallbackDelayMs, v4, pendingFallbackTrigger);
        pendingFallbackTrigger = 0;
        return;
    }

    private final void scheduleEnterAccessibilityPip() {
        AccessibilitySettingsPipActivity.shouldWaitForFirstFrameBeforePip();
        if (if-eqz(AccessibilitySettingsPipActivity.shouldWaitForFirstFrameBeforePip(..))) goto L_1e;
        if (if-nez(firstFrameRendered)) goto L_1e;
        pipEntryDeferred = 1;
        mainHandler.removeCallbacks(firstFrameTimeoutFallback);
        mainHandler.postDelayed(firstFrameTimeoutFallback, 1500L, v2);
        return;
      L_1e:
        new h5(4);
        e = firstFrameTimeoutFallback;
        VarHandle.storeStoreFence();
        mainHandler.post(new h5(..));
        return;
    }

    private static final void scheduleEnterAccessibilityPip$lambda$0(AccessibilitySettingsPipActivity p0) {
        p0.enterAccessibilityPipNow();
        return;
    }

    private final boolean shouldWaitForFirstFrameBeforePip() {
        if (if-eq(contentMode, AccessibilitySettingsPipActivity$PipContentMode.VIDEO)) goto L_8;
        return 0;
      L_8:
        DeviceProtectionManager.INSTANCE.getManufacturer();
        if (if-ne(DeviceProtectionManager.getManufacturer(..), DeviceProtectionManager$Manufacturer.ONEPLUS)) goto L_14;
        return 1;
      L_14:
        return 0;
    }

    public final AnalyticsInteractor getAnalyticsInteractor() {
        if (if-eqz(analyticsInteractor)) goto L_5;
        return analyticsInteractor;
      L_5:
        Intrinsics.i("analyticsInteractor");
        throw 0;
    }

    public final PipAccessibilityDelayGate getDelayGate() {
        if (if-eqz(delayGate)) goto L_5;
        return delayGate;
      L_5:
        Intrinsics.i("delayGate");
        throw 0;
    }

    public void onCreate(Bundle p0) {
        Hilt_AccessibilitySettingsPipActivity.onCreate(p0);
        Activity.getIntent();
        if (if-eqz(Activity.getIntent(..))) goto L_2a;
        Activity.getIntent(..).getStringExtra("extra_content_mode");
        if (if-eqz(Intent.getStringExtra(..))) goto L_2a;
        AccessibilitySettingsPipActivity$PipContentMode.valueOf(Intent.getStringExtra(..));
        b.a(AccessibilitySettingsPipActivity$PipContentMode.valueOf(..));
      L_20:
        if (if-eqz(Result.e)) goto L_25;
      L_25:
        if (if-eqz(0)) goto L_2a;
      L_2a:
      L_2c:
        contentMode = AccessibilitySettingsPipActivity$PipContentMode.VIDEO;
        Activity.getIntent();
        if (if-eqz(Activity.getIntent(..))) goto L_55;
        Activity.getIntent(..).getStringExtra("extra_ghost_kind");
        if (if-eqz(Intent.getStringExtra(..))) goto L_55;
        GhostKind.valueOf(Intent.getStringExtra(..));
        b.a(GhostKind.valueOf(..));
      L_4a:
        if (if-eqz(Result.e)) goto L_4f;
      L_4f:
      L_50:
        if (if-eqz(b.a(..))) goto L_55;
      L_55:
      L_57:
        ghostKind = GhostKind.None;
        AccessibilitySettingsPipActivity.installBackHandler();
        AccessibilitySettingsPipActivity.registerAccessibilitySettingsObserver();
        AccessibilitySettingsPipActivity.isPipSupported();
        if (if-eqz(AccessibilitySettingsPipActivity.isPipSupported(..))) goto L_6f;
        AccessibilitySettingsPipActivity.ensurePipDelaysResolved();
        AccessibilitySettingsPipActivity.buildAccessibilityPipParams();
        Activity.setPictureInPictureParams(AccessibilitySettingsPipActivity.buildAccessibilityPipParams(..));
      L_6f:
        cj1.b(this);
        new j5(1);
        e = this;
        VarHandle.storeStoreFence();
        new a(1, -1774946720, new j5(..));
        fn0.a(this, new a(..));
        return;
    }

    public void onDestroy() {
        mainHandler.removeCallbacks(launchSettingsFallback);
        mainHandler.removeCallbacks(hardCapFallback);
        mainHandler.removeCallbacks(firstFrameTimeoutFallback);
        mainHandler.removeCallbacks(ghostBoundRecheck);
        if (if-eqz(boundPlayer)) goto L_27;
        boundPlayer.x(firstFrameListener);
      L_27:
        boundPlayer = 0;
        Context.getContentResolver();
        Context.getContentResolver(..).unregisterContentObserver(accessibilitySettingsObserver);
        Hilt_AccessibilitySettingsPipActivity.onDestroy();
        return;
    }

    public void onPictureInPictureModeChanged(boolean p0, Configuration p1) {
        p1.getClass();
        en0.onPictureInPictureModeChanged(p0, p1);
        KotlinExtensionKt.tag(this);
        new StringBuilder("AccessibilitySettingsPipActivity PiP changed: isInPiP=");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        if (if-eqz(p0)) goto L_5b;
        if (if-nez(pipOutcomeReported)) goto L_5b;
        AccessibilitySettingsPipActivity.ensurePipDelaysResolved();
        if (if-lez(pipRequestUptimeMs)) goto L_3f;
        SystemClock.uptimeMillis();
        if (if-gez(pipRequestUptimeMs)) goto L_38;
      L_38:
        pipRequestUptimeMs = 0L;
      L_3f:
      L_43:
        AccessibilitySettingsPipActivity.getAnalyticsInteractor();
        AccessibilitySettingsPipActivity.contentModeName();
        AnalyticsInteractor.captureOnboardingPipShown("request", v4, AccessibilitySettingsPipActivity.contentModeName(..), pipOemGroup, resolvedFallbackMs, v8, "auto_enter");
        AccessibilitySettingsPipActivity.markPipOutcomeReported();
        AccessibilitySettingsPipActivity.openAccessibilitySettings$default(this, 0, 1, 0);
      L_5b:
        return;
    }

    public void onResume() {
        Activity.onResume();
        AccessibilitySettingsPipActivity.dismissIfAccessibilityEnabled("onResume");
        if (if-eqz(AccessibilitySettingsPipActivity.dismissIfAccessibilityEnabled(..))) goto L_c;
      L_c:
        if (if-eqz(pendingOpenSettings)) goto L_22;
        if (if-nez(hasOpenedAccessibilitySettings)) goto L_22;
        AccessibilitySettingsPipActivity.openAccessibilitySettings$default(this, 0, 1, 0);
        if (if-ne(AccessibilitySettingsPipActivity.openAccessibilitySettings$default(..), AccessibilitySettingsPipActivity$OpenResult.LAUNCHED)) goto L_22;
        AccessibilitySettingsPipActivity.reportPendingFallback();
      L_22:
        AccessibilitySettingsPipActivity.isPipSupported();
        if (if-nez(AccessibilitySettingsPipActivity.isPipSupported(..))) goto L_42;
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "PiP unsupported; opening accessibility settings directly");
        AccessibilitySettingsPipActivity.getAnalyticsInteractor();
        AnalyticsInteractor.captureOnboardingPipNotShown();
        AccessibilitySettingsPipActivity.markPipOutcomeReported();
        AccessibilitySettingsPipActivity.openAccessibilitySettings(0);
        Activity.finish();
        return;
      L_42:
        if (if-nez(hasRequestedPip)) goto L_4b;
        hasRequestedPip = "PiP unsupported; opening accessibility settings directly";
        AccessibilitySettingsPipActivity.scheduleEnterAccessibilityPip();
      L_4b:
        return;
    }

    public void onUserLeaveHint() {
        en0.onUserLeaveHint();
        AccessibilitySettingsPipActivity.reenterPipIfExpanded();
        return;
    }

    public final void setAnalyticsInteractor(AnalyticsInteractor p0) {
        p0.getClass();
        analyticsInteractor = p0;
        return;
    }

    public final void setDelayGate(PipAccessibilityDelayGate p0) {
        p0.getClass();
        delayGate = p0;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity_GeneratedInjector
// ============================================================
package com.wispr.flowapp.activity;

public abstract class AccessibilitySettingsPipActivity_GeneratedInjector {
    public abstract void injectAccessibilitySettingsPipActivity(AccessibilitySettingsPipActivity p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity_MembersInjector
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity_MembersInjector {
    private final xw4 analyticsInteractorProvider;
    private final xw4 delayGateProvider;

    private AccessibilitySettingsPipActivity_MembersInjector(xw4 p0, xw4 p1) {
        new Object();
        analyticsInteractorProvider = p0;
        delayGateProvider = p1;
        return;
    }

    public static sq3 create(xw4 p0, xw4 p1) {
        new AccessibilitySettingsPipActivity_MembersInjector(p0, p1);
        return new AccessibilitySettingsPipActivity_MembersInjector(..);
    }

    public static void injectAnalyticsInteractor(AccessibilitySettingsPipActivity p0, AnalyticsInteractor p1) {
        analyticsInteractor = p1;
        return;
    }

    public static void injectDelayGate(AccessibilitySettingsPipActivity p0, PipAccessibilityDelayGate p1) {
        delayGate = p1;
        return;
    }

    public void injectMembers(AccessibilitySettingsPipActivity p0) {
        analyticsInteractorProvider.get();
        AccessibilitySettingsPipActivity_MembersInjector.injectAnalyticsInteractor(p0, yw4.get(..));
        delayGateProvider.get();
        AccessibilitySettingsPipActivity_MembersInjector.injectDelayGate(p0, yw4.get(..));
        return;
    }

    public void injectMembers(Object p0) {
        AccessibilitySettingsPipActivity_MembersInjector.injectMembers(p0);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilityShortcutInfoActivity
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilityShortcutInfoActivity extends en0 {
    public static final int $stable = 8;

    public AccessibilityShortcutInfoActivity() {
        new en0();
        return;
    }

    private final void InfoComposable(yo0 p0, int p1) {
        p0.g0(1283935935);
        if (if-nez(1283935935)) goto L_1d;
        p0.h(this);
        if (if-eqz(gp0.h(..))) goto L_19;
      L_19:
      L_1a:
      L_1d:
      L_1f:
        if (if-eq(v4, 2)) goto L_27;
      L_27:
      L_28:
        p0.V(p1, 0);
        if (if-eqz(gp0.V(..))) goto L_156;
        DpSize.INSTANCE.getExtraLarge-D9Ej5fM();
        qa7.Q(b.c, DpSize.getExtraLarge-D9Ej5fM(..));
        nx3.q(qa7.Q(..), wk0.l, v4, np3.O);
        x40.d(g26.L, 0);
        Long.hashCode(T, v9);
        p0.l();
        b.d(p0, nx3.q(..));
        Object.getClass();
        p0.i0();
        if (if-eqz(S)) goto L_69;
        p0.k(d.b);
      L_69:
        p0.r0();
      L_6c:
        ha4.z(p0, x40.d(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        Integer.valueOf(Long.hashCode(..));
        ha4.s(p0, Integer.valueOf(..), d.j);
        ha4.w(p0, d.k);
        ha4.z(p0, b.d(..), d.d);
        ColorKt.getM3Gray();
        DpSize.INSTANCE.getLargeRounded-D9Ej5fM();
        f95.b(DpSize.getLargeRounded-D9Ej5fM(..));
        nx3.q(xu3.d, ColorKt.getM3Gray(..), v13, f95.b(..));
        DpSize.INSTANCE.getMedium-D9Ej5fM();
        qa7.Q(nx3.q(..), DpSize.getMedium-D9Ej5fM(..));
        ol0.a(wo.c, g26.U, p0, 48);
        Long.hashCode(T, d.j);
        p0.l();
        b.d(p0, qa7.Q(..));
        p0.i0();
        if (if-eqz(S)) goto L_c7;
        p0.k(d.b);
      L_c7:
        p0.r0();
      L_ca:
        ha4.z(p0, ol0.a(..), d.g);
        ha4.z(p0, gp0.l(..), d.f);
        db0.w(Long.hashCode(..), p0, d.j, p0, d.k);
        ha4.z(p0, b.d(..), d.d);
        TypeKt.getLargeTextStyle();
        a36.a(3);
        h76.d("The Wispr Flow accessibility shortcut is not required for the app to function.\n\nWe recommend keeping it disabled and enabling the \"Use Wispr Flow\" option.", 0, wk0.f, 0, 0, 0L, gp0.l(..), 0, 0L, d.d, a36.a(..), 0L, xu3.d, 0, 0, 0);
        DpSize.INSTANCE.getExtraLarge-D9Ej5fM();
        b.g(xu3.d, DpSize.getExtraLarge-D9Ej5fM(..));
        nf4.b(p0, b.g(..));
        p0.h(this);
        p0.Q();
        if (if-nez(gp0.h(..))) goto L_133;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_141;
      L_133:
        new i5(1);
        e = this;
        VarHandle.storeStoreFence();
        p0.o0(new i5(..));
      L_141:
        ButtonComponentsKt.OnboardingButton(0, 0, "Open Settings", new i5(..), p0, 384, 3);
        p0.q(1);
        p0.q(1);
      L_156:
        p0.Y();
      L_159:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_170;
        new o5(0);
        e = this;
        i = p1;
        VarHandle.storeStoreFence();
        d = new o5(..);
      L_170:
        return;
    }

    private static final Unit InfoComposable$lambda$0$0$0$0(AccessibilityShortcutInfoActivity p0) {
        new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        p0.startActivity(new Intent(..));
        p0.finish();
        return Unit.a;
    }

    private static final Unit InfoComposable$lambda$1(AccessibilityShortcutInfoActivity p0, int p1, yo0 p2, int p3) {
        ec4.S(p1);
        p0.InfoComposable(p2, ec4.S(..));
        return Unit.a;
    }

    private final void InfoComposablePreview(yo0 p0, int p1) {
        p0.g0(-522297463);
        if (if-nez(-522297463)) goto L_18;
        p0.h(this);
        if (if-eqz(gp0.h(..))) goto L_15;
      L_15:
      L_16:
      L_18:
      L_19:
        if (if-eq(v2, 2)) goto L_20;
      L_20:
      L_21:
        p0.V(v2, 0);
        if (if-eqz(gp0.V(..))) goto L_2f;
        AccessibilityShortcutInfoActivity.InfoComposable(p0, p1);
      L_2f:
        p0.Y();
      L_32:
        p0.u();
        if (if-eqz(gp0.u(..))) goto L_46;
        new o5(1);
        e = this;
        i = p1;
        VarHandle.storeStoreFence();
        d = new o5(..);
      L_46:
        return;
    }

    private static final Unit InfoComposablePreview$lambda$0(AccessibilityShortcutInfoActivity p0, int p1, yo0 p2, int p3) {
        ec4.S(p1);
        p0.InfoComposablePreview(p2, ec4.S(..));
        return Unit.a;
    }

    public static Unit f(AccessibilityShortcutInfoActivity p0, yo0 p1, int p2) {
        AccessibilityShortcutInfoActivity.onCreate$lambda$0(p0, p1, p2);
        return AccessibilityShortcutInfoActivity.onCreate$lambda$0(..);
    }

    public static Unit g(AccessibilityShortcutInfoActivity p0, int p1, yo0 p2, int p3) {
        AccessibilityShortcutInfoActivity.InfoComposable$lambda$1(p0, p1, p2, p3);
        return AccessibilityShortcutInfoActivity.InfoComposable$lambda$1(..);
    }

    public static Unit h(AccessibilityShortcutInfoActivity p0) {
        AccessibilityShortcutInfoActivity.InfoComposable$lambda$0$0$0$0(p0);
        return AccessibilityShortcutInfoActivity.InfoComposable$lambda$0$0$0$0(..);
    }

    public static Unit i(AccessibilityShortcutInfoActivity p0, int p1, yo0 p2, int p3) {
        AccessibilityShortcutInfoActivity.InfoComposablePreview$lambda$0(p0, p1, p2, p3);
        return AccessibilityShortcutInfoActivity.InfoComposablePreview$lambda$0(..);
    }

    public static Unit j(AccessibilityShortcutInfoActivity p0, yo0 p1, int p2) {
        AccessibilityShortcutInfoActivity.onCreate$lambda$0$0(p0, p1, p2);
        return AccessibilityShortcutInfoActivity.onCreate$lambda$0$0(..);
    }

    private static final Unit onCreate$lambda$0(AccessibilityShortcutInfoActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_2e;
        new p5(0);
        e = p0;
        VarHandle.storeStoreFence();
        i13.E(-907077237, new p5(..), p1);
        ThemeKt.FlowAppTheme(0, 0, i13.E(..), p1, 384, 3);
      L_2e:
        p1.Y();
      L_31:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0(AccessibilityShortcutInfoActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_17;
        p0.InfoComposable(p1, 0);
      L_17:
        p1.Y();
      L_1a:
        return Unit.a;
    }

    public void attachBaseContext(Context p0) {
        if (if-eqz(p0)) goto L_f;
        p0.getResources();
        if (if-eqz(Context.getResources(..))) goto L_f;
        Context.getResources(..).getConfiguration();
      L_f:
      L_10:
        new Configuration(0);
        ConfigurationCompat.safelyResetFontWeightAdjustment(new Configuration(..));
        ContextThemeWrapper.applyOverrideConfiguration(new Configuration(..));
        ContextWrapper.attachBaseContext(p0);
        return;
    }

    public void onCreate(Bundle p0) {
        en0.onCreate(p0);
        new p5(1);
        e = this;
        VarHandle.storeStoreFence();
        new a(1, -975110458, new p5(..));
        fn0.a(this, new a(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_AccessibilitySettingsPipActivity
// ============================================================
package com.wispr.flowapp.activity;

public abstract class Hilt_AccessibilitySettingsPipActivity extends en0 {
    private a8 componentManager;
    private final Object componentManagerLock;
    private boolean injected;

    public Hilt_AccessibilitySettingsPipActivity() {
        new en0();
        new Object();
        componentManagerLock = new Object(..);
        injected = 0;
        new en0(..)._initHiltInternal();
        return;
    }

    public Hilt_AccessibilitySettingsPipActivity(int p0) {
        new en0(p0);
        new Object();
        componentManagerLock = new Object(..);
        injected = 0;
        new en0(..)._initHiltInternal();
        return;
    }

    private void _initHiltInternal() {
        new Hilt_AccessibilitySettingsPipActivity$1(this);
        en0.addOnContextAvailableListener(new Hilt_AccessibilitySettingsPipActivity$1(..));
        return;
    }

    private void initSavedStateHandleHolders() {
        Hilt_AccessibilitySettingsPipActivity.componentManager();
        a8.b();
        return;
    }

    public final a8 componentManager() {
        if (if-nez(componentManager)) goto L_18;
        if (if-nez(componentManager)) goto L_14;
        Hilt_AccessibilitySettingsPipActivity.createComponentManager();
        componentManager = Hilt_AccessibilitySettingsPipActivity.createComponentManager(..);
      L_14:
      L_16:
        throw this;
      L_18:
        return componentManager;
    }

    public c72 componentManager() {
        Hilt_AccessibilitySettingsPipActivity.componentManager();
        return Hilt_AccessibilitySettingsPipActivity.componentManager(..);
    }

    public a8 createComponentManager() {
        new a8(this);
        return new a8(..);
    }

    public final Object generatedComponent() {
        Hilt_AccessibilitySettingsPipActivity.componentManager();
        a8.generatedComponent();
        return a8.generatedComponent(..);
    }

    public ip6 getDefaultViewModelProviderFactory() {
        en0.getDefaultViewModelProviderFactory();
        ra7.A(this, en0.getDefaultViewModelProviderFactory(..));
        return ra7.A(..);
    }

    public void inject() {
        if (if-nez(injected)) goto L_12;
        injected = 1;
        Hilt_AccessibilitySettingsPipActivity.generatedComponent();
        AccessibilitySettingsPipActivity_GeneratedInjector.injectAccessibilitySettingsPipActivity(this);
      L_12:
        return;
    }

    public void onCreate(Bundle p0) {
        en0.onCreate(p0);
        Hilt_AccessibilitySettingsPipActivity.initSavedStateHandleHolders();
        return;
    }

    public void onDestroy() {
        Activity.onDestroy();
        Hilt_AccessibilitySettingsPipActivity.componentManager();
        if (if-eqz(w)) goto L_e;
        i = 0;
      L_e:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_MainActivity
// ============================================================
package com.wispr.flowapp.activity;

public abstract class Hilt_MainActivity extends en0 {
    private a8 componentManager;
    private final Object componentManagerLock;
    private boolean injected;

    public Hilt_MainActivity() {
        new en0();
        new Object();
        componentManagerLock = new Object(..);
        injected = 0;
        new en0(..)._initHiltInternal();
        return;
    }

    public Hilt_MainActivity(int p0) {
        new en0(p0);
        new Object();
        componentManagerLock = new Object(..);
        injected = 0;
        new en0(..)._initHiltInternal();
        return;
    }

    private void _initHiltInternal() {
        new Hilt_MainActivity$1(this);
        en0.addOnContextAvailableListener(new Hilt_MainActivity$1(..));
        return;
    }

    private void initSavedStateHandleHolders() {
        Hilt_MainActivity.componentManager();
        a8.b();
        return;
    }

    public final a8 componentManager() {
        if (if-nez(componentManager)) goto L_18;
        if (if-nez(componentManager)) goto L_14;
        Hilt_MainActivity.createComponentManager();
        componentManager = Hilt_MainActivity.createComponentManager(..);
      L_14:
      L_16:
        throw this;
      L_18:
        return componentManager;
    }

    public c72 componentManager() {
        Hilt_MainActivity.componentManager();
        return Hilt_MainActivity.componentManager(..);
    }

    public a8 createComponentManager() {
        new a8(this);
        return new a8(..);
    }

    public final Object generatedComponent() {
        Hilt_MainActivity.componentManager();
        a8.generatedComponent();
        return a8.generatedComponent(..);
    }

    public ip6 getDefaultViewModelProviderFactory() {
        en0.getDefaultViewModelProviderFactory();
        ra7.A(this, en0.getDefaultViewModelProviderFactory(..));
        return ra7.A(..);
    }

    public void inject() {
        if (if-nez(injected)) goto L_12;
        injected = 1;
        Hilt_MainActivity.generatedComponent();
        MainActivity_GeneratedInjector.injectMainActivity(this);
      L_12:
        return;
    }

    public void onCreate(Bundle p0) {
        en0.onCreate(p0);
        Hilt_MainActivity.initSavedStateHandleHolders();
        return;
    }

    public void onDestroy() {
        Activity.onDestroy();
        Hilt_MainActivity.componentManager();
        if (if-eqz(w)) goto L_e;
        i = 0;
      L_e:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_PromptActivity
// ============================================================
package com.wispr.flowapp.activity;

public abstract class Hilt_PromptActivity extends TranslucentSheetActivity {
    private a8 componentManager;
    private final Object componentManagerLock;
    private boolean injected;

    public Hilt_PromptActivity() {
        new TranslucentSheetActivity();
        new Object();
        componentManagerLock = new Object(..);
        injected = 0;
        new TranslucentSheetActivity(..)._initHiltInternal();
        return;
    }

    private void _initHiltInternal() {
        new Hilt_PromptActivity$1(this);
        en0.addOnContextAvailableListener(new Hilt_PromptActivity$1(..));
        return;
    }

    private void initSavedStateHandleHolders() {
        Hilt_PromptActivity.componentManager();
        a8.b();
        return;
    }

    public final a8 componentManager() {
        if (if-nez(componentManager)) goto L_18;
        if (if-nez(componentManager)) goto L_14;
        Hilt_PromptActivity.createComponentManager();
        componentManager = Hilt_PromptActivity.createComponentManager(..);
      L_14:
      L_16:
        throw this;
      L_18:
        return componentManager;
    }

    public c72 componentManager() {
        Hilt_PromptActivity.componentManager();
        return Hilt_PromptActivity.componentManager(..);
    }

    public a8 createComponentManager() {
        new a8(this);
        return new a8(..);
    }

    public final Object generatedComponent() {
        Hilt_PromptActivity.componentManager();
        a8.generatedComponent();
        return a8.generatedComponent(..);
    }

    public ip6 getDefaultViewModelProviderFactory() {
        en0.getDefaultViewModelProviderFactory();
        ra7.A(this, en0.getDefaultViewModelProviderFactory(..));
        return ra7.A(..);
    }

    public void inject() {
        if (if-nez(injected)) goto L_12;
        injected = 1;
        Hilt_PromptActivity.generatedComponent();
        PromptActivity_GeneratedInjector.injectPromptActivity(this);
      L_12:
        return;
    }

    public void onCreate(Bundle p0) {
        TranslucentSheetActivity.onCreate(p0);
        Hilt_PromptActivity.initSavedStateHandleHolders();
        return;
    }

    public void onDestroy() {
        Activity.onDestroy();
        Hilt_PromptActivity.componentManager();
        if (if-eqz(w)) goto L_e;
        i = 0;
      L_e:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_WordLimitSheetActivity
// ============================================================
package com.wispr.flowapp.activity;

public abstract class Hilt_WordLimitSheetActivity extends TranslucentSheetActivity {
    private a8 componentManager;
    private final Object componentManagerLock;
    private boolean injected;

    public Hilt_WordLimitSheetActivity() {
        new TranslucentSheetActivity();
        new Object();
        componentManagerLock = new Object(..);
        injected = 0;
        new TranslucentSheetActivity(..)._initHiltInternal();
        return;
    }

    private void _initHiltInternal() {
        new Hilt_WordLimitSheetActivity$1(this);
        en0.addOnContextAvailableListener(new Hilt_WordLimitSheetActivity$1(..));
        return;
    }

    private void initSavedStateHandleHolders() {
        Hilt_WordLimitSheetActivity.componentManager();
        a8.b();
        return;
    }

    public final a8 componentManager() {
        if (if-nez(componentManager)) goto L_18;
        if (if-nez(componentManager)) goto L_14;
        Hilt_WordLimitSheetActivity.createComponentManager();
        componentManager = Hilt_WordLimitSheetActivity.createComponentManager(..);
      L_14:
      L_16:
        throw this;
      L_18:
        return componentManager;
    }

    public c72 componentManager() {
        Hilt_WordLimitSheetActivity.componentManager();
        return Hilt_WordLimitSheetActivity.componentManager(..);
    }

    public a8 createComponentManager() {
        new a8(this);
        return new a8(..);
    }

    public final Object generatedComponent() {
        Hilt_WordLimitSheetActivity.componentManager();
        a8.generatedComponent();
        return a8.generatedComponent(..);
    }

    public ip6 getDefaultViewModelProviderFactory() {
        en0.getDefaultViewModelProviderFactory();
        ra7.A(this, en0.getDefaultViewModelProviderFactory(..));
        return ra7.A(..);
    }

    public void inject() {
        if (if-nez(injected)) goto L_12;
        injected = 1;
        Hilt_WordLimitSheetActivity.generatedComponent();
        WordLimitSheetActivity_GeneratedInjector.injectWordLimitSheetActivity(this);
      L_12:
        return;
    }

    public void onCreate(Bundle p0) {
        TranslucentSheetActivity.onCreate(p0);
        Hilt_WordLimitSheetActivity.initSavedStateHandleHolders();
        return;
    }

    public void onDestroy() {
        Activity.onDestroy();
        Hilt_WordLimitSheetActivity.componentManager();
        if (if-eqz(w)) goto L_e;
        i = 0;
      L_e:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.MainActivity
// ============================================================
package com.wispr.flowapp.activity;

public final class MainActivity extends Hilt_MainActivity {
    public static final int $stable = 0;
    private static final MainActivity$Companion Companion = null;
    public static final String KEY_PLAN_PAGE_HANDLED = "plan_page_notification_handled";
    public static final String KEY_REVIEW_HANDLED = "review_notification_handled";
    private final y63 appNavViewModel$delegate;
    private final AuthTabResults authTabResults;
    private boolean planPageNotificationHandled;
    private boolean reviewNotificationHandled;

    static <clinit>() {
        new MainActivity$Companion(0);
        Companion = new MainActivity$Companion(..);
        $stable = 8;
        return;
    }

    public MainActivity() {
        new Hilt_MainActivity();
        new MainActivity$special$$inlined$viewModels$default$1(new Hilt_MainActivity(..));
        f35.a.getOrCreateKotlinClass(AppNavViewModel.class);
        new MainActivity$special$$inlined$viewModels$default$2(new Hilt_MainActivity(..));
        new MainActivity$special$$inlined$viewModels$default$3(0, new Hilt_MainActivity(..));
        new gp6(g35.getOrCreateKotlinClass(..), new MainActivity$special$$inlined$viewModels$default$2(..), new MainActivity$special$$inlined$viewModels$default$1(..), new MainActivity$special$$inlined$viewModels$default$3(..));
        appNavViewModel$delegate = new gp6(..);
        new nk3(0);
        e = new Hilt_MainActivity(..);
        VarHandle.storeStoreFence();
        new AuthTabResults(new Hilt_MainActivity(..), new nk3(..));
        authTabResults = new AuthTabResults(..);
        return;
    }

    private static final Unit authTabResults$lambda$0(MainActivity p0, Uri p1) {
        p1.getClass();
        new Intent("android.intent.action.VIEW", p1);
        MainActivity.checkForDeepLink$default(p0, new Intent(..), 0, 2, 0);
        return Unit.a;
    }

    private final void checkForDeepLink(Intent p0, boolean p1) {
        MainActivity.getAppNavViewModel();
        MainActivity.getAppNavViewModel(..).handleDeepLink(p0, p1);
        return;
    }

    public static void checkForDeepLink$default(MainActivity p0, Intent p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.checkForDeepLink(p1, 0);
        return;
    }

    private final void checkForGhostUpdateAction(Intent p0) {
        p0.getBooleanExtra("com.wispr.flowapp.extra.START_IN_APP_UPDATE", 0);
        if (if-eqz(Intent.getBooleanExtra(..))) goto L_13;
        MainActivity.getAppNavViewModel();
        MainActivity.getAppNavViewModel(..).onGhostUpdateActionTapped();
        p0.removeExtra("com.wispr.flowapp.extra.START_IN_APP_UPDATE");
      L_13:
        return;
    }

    private final void checkForPlanPageRequest(Intent p0) {
        if (if-eqz(planPageNotificationHandled)) goto L_5;
      L_5:
        PlanPageIntents.INSTANCE.fromIntent(p0, "notification");
        if (if-nez(PlanPageIntents.fromIntent(..))) goto L_10;
      L_f:
        return;
      L_10:
        MainActivity.getAppNavViewModel();
        MainActivity.getAppNavViewModel(..).onPlanPageRequested(PlanPageIntents.fromIntent(..));
        planPageNotificationHandled = 1;
        PlanPageIntents.INSTANCE.clear(p0);
        return;
    }

    private final void checkForReviewNotification(Intent p0) {
        if (if-nez(reviewNotificationHandled)) goto L_1a;
        p0.getBooleanExtra("extra_show_review_nudge", 0);
        if (if-eqz(Intent.getBooleanExtra(..))) goto L_1a;
        MainActivity.getAppNavViewModel();
        MainActivity.getAppNavViewModel(..).onReviewNotificationTapped();
        reviewNotificationHandled = 1;
        p0.removeExtra("extra_show_review_nudge");
      L_1a:
        return;
    }

    public static Unit f(MainActivity p0, yo0 p1, int p2) {
        MainActivity.onCreate$lambda$0(p0, p1, p2);
        return MainActivity.onCreate$lambda$0(..);
    }

    public static Unit g(MainActivity p0) {
        MainActivity.onCreate$lambda$0$0$1$0(p0);
        return MainActivity.onCreate$lambda$0$0$1$0(..);
    }

    private final AppNavViewModel getAppNavViewModel() {
        appNavViewModel$delegate.getValue();
        return y63.getValue(..);
    }

    public static Unit h(MainActivity p0) {
        MainActivity.onCreate$lambda$0$0$3$0(p0);
        return MainActivity.onCreate$lambda$0$0$3$0(..);
    }

    public static Unit i(MainActivity p0) {
        MainActivity.onCreate$lambda$0$0$2$0(p0);
        return MainActivity.onCreate$lambda$0$0$2$0(..);
    }

    public static Unit j(MainActivity p0, Uri p1) {
        MainActivity.authTabResults$lambda$0(p0, p1);
        return MainActivity.authTabResults$lambda$0(..);
    }

    public static Unit k(MainActivity p0) {
        MainActivity.onCreate$lambda$0$0$0$0(p0);
        return MainActivity.onCreate$lambda$0$0$0$0(..);
    }

    public static Unit l(MainActivity p0, yo0 p1, int p2) {
        MainActivity.onCreate$lambda$0$0(p0, p1, p2);
        return MainActivity.onCreate$lambda$0$0(..);
    }

    public static Unit m(MainActivity p0, boolean p1) {
        MainActivity.onCreate$lambda$0$0$4$0(p0, p1);
        return MainActivity.onCreate$lambda$0$0$4$0(..);
    }

    private static final Unit onCreate$lambda$0(MainActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_2e;
        new mk3(0);
        e = p0;
        VarHandle.storeStoreFence();
        i13.E(1726748293, new mk3(..), p1);
        ThemeKt.FlowAppTheme(0, 0, i13.E(..), p1, 390, 2);
      L_2e:
        p1.Y();
      L_31:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0(MainActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_ae;
        p0.getAppNavViewModel();
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_26;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_33;
      L_26:
        new ok3(0);
        e = p0;
        VarHandle.storeStoreFence();
        p1.o0(new ok3(..));
      L_33:
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_42;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_4f;
      L_42:
        new ok3(1);
        e = p0;
        VarHandle.storeStoreFence();
        p1.o0(new ok3(..));
      L_4f:
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_5e;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_6b;
      L_5e:
        new ok3(2);
        e = p0;
        VarHandle.storeStoreFence();
        p1.o0(new ok3(..));
      L_6b:
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_7a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_88;
      L_7a:
        new ok3(3);
        e = p0;
        VarHandle.storeStoreFence();
        p1.o0(new ok3(..));
      L_88:
        p1.h(p0);
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_97;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_a4;
      L_97:
        new nk3(1);
        e = p0;
        VarHandle.storeStoreFence();
        p1.o0(new nk3(..));
      L_a4:
        AppNavScreenKt.AppNavScreen(MainActivity.getAppNavViewModel(..), new ok3(..), new ok3(..), new ok3(..), new ok3(..), new nk3(..), p1, AppNavViewModel.$stable, 0);
      L_ae:
        p1.Y();
      L_b1:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0$0$0(MainActivity p0) {
        new Intent(p0, OnboardingService.class);
        p0.startService(new Intent(..));
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0$1$0(MainActivity p0) {
        p0.openAccessibilitySettingsWithPip();
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0$2$0(MainActivity p0) {
        new Intent(p0, BatteryOptimizationMonitorService.class);
        p0.startService(new Intent(..));
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0$3$0(MainActivity p0) {
        new Intent(p0, BatteryOptimizationMonitorService.class);
        p0.stopService(new Intent(..));
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0$4$0(MainActivity p0, boolean p1) {
        new Intent(p0, FlowService.class);
        if (if-eqz(p1)) goto L_c;
      L_c:
      L_e:
        new Intent(..).setAction("com.wispr.flowapp.ACTION_SHOW");
        p0.startService(new Intent(..));
        if (if-nez(p1)) goto L_19;
        p0.finish();
      L_19:
        return Unit.a;
    }

    private final void openAccessibilitySettingsWithPip() {
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "Opening dedicated accessibility PiP activity");
        AccessibilitySettingsPipActivity$Companion.newIntent$default(AccessibilitySettingsPipActivity.Companion, this, 0, 0, 6, 0);
        Context.startActivity(AccessibilitySettingsPipActivity$Companion.newIntent$default(..));
        return;
    }

    public void attachBaseContext(Context p0) {
        if (if-eqz(p0)) goto L_f;
        p0.getResources();
        if (if-eqz(Context.getResources(..))) goto L_f;
        Context.getResources(..).getConfiguration();
      L_f:
      L_10:
        new Configuration(0);
        ConfigurationCompat.clampFontScale(new Configuration(..));
        ConfigurationCompat.safelyResetFontWeightAdjustment(new Configuration(..));
        ContextThemeWrapper.applyOverrideConfiguration(new Configuration(..));
        ContextWrapper.attachBaseContext(p0);
        FontScaleTags.INSTANCE.tagActivity(fontScale, fontScale);
        return;
    }

    public void launchAuthTab(Uri p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        authTabResults.launchAuthTab(p0, p1, p2);
        return;
    }

    public void onCreate(Bundle p0) {
        Hilt_MainActivity.onCreate(p0);
        if (if-eqz(p0)) goto L_d;
        p0.getBoolean("review_notification_handled", 0);
      L_d:
      L_e:
        reviewNotificationHandled = 0;
        if (if-eqz(p0)) goto L_19;
        p0.getBoolean("plan_page_notification_handled", 0);
      L_19:
      L_1a:
        planPageNotificationHandled = 0;
        new wy5(6);
        new e16(0, 0, 1, new wy5(..));
        new wy5(6);
        new e16(0, 0, 1, new wy5(..));
        cj1.a(this, new e16(..), new e16(..));
        new mk3(1);
        e = this;
        VarHandle.storeStoreFence();
        new a(1, 1784145280, new mk3(..));
        fn0.a(this, new a(..));
        MainActivity.getAppNavViewModel();
        MainActivity.getAppNavViewModel(..).onActivityCreated();
        Activity.getIntent();
        Activity.getIntent(..).getClass();
        if (if-eqz(p0)) goto L_5b;
      L_5b:
        MainActivity.checkForDeepLink(Activity.getIntent(..), 1);
        Activity.getIntent();
        Activity.getIntent(..).getClass();
        MainActivity.checkForReviewNotification(Activity.getIntent(..));
        Activity.getIntent();
        Activity.getIntent(..).getClass();
        MainActivity.checkForGhostUpdateAction(Activity.getIntent(..));
        Activity.getIntent();
        Activity.getIntent(..).getClass();
        MainActivity.checkForPlanPageRequest(Activity.getIntent(..));
        return;
    }

    public void onNewIntent(Intent p0) {
        p0.getClass();
        en0.onNewIntent(p0);
        KotlinExtensionKt.tag(this);
        p0.getAction();
        g.y("#activity #auth? #onboard?: new intent received action=", Intent.getAction(..), KotlinExtensionKt.tag(..));
        reviewNotificationHandled = 0;
        planPageNotificationHandled = 0;
        MainActivity.checkForDeepLink$default(this, p0, 0, 2, 0);
        MainActivity.checkForReviewNotification(p0);
        MainActivity.checkForGhostUpdateAction(p0);
        MainActivity.checkForPlanPageRequest(p0);
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        p0.getClass();
        en0.onSaveInstanceState(p0);
        p0.putBoolean("review_notification_handled", reviewNotificationHandled);
        p0.putBoolean("plan_page_notification_handled", planPageNotificationHandled);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.MainActivity_GeneratedInjector
// ============================================================
package com.wispr.flowapp.activity;

public abstract class MainActivity_GeneratedInjector {
    public abstract void injectMainActivity(MainActivity p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PipAccessibilityDelayGate
// ============================================================
package com.wispr.flowapp.activity;

public final class PipAccessibilityDelayGate {
    public static final int $stable = 0;
    public static final PipAccessibilityDelayGate$Companion Companion = null;
    public static final String DELAY_SOURCE_DEFAULT = "default";
    public static final String DELAY_SOURCE_PAYLOAD = "payload";
    private final AnalyticsInteractor analyticsInteractor;

    static <clinit>() {
        new PipAccessibilityDelayGate$Companion(0);
        Companion = new PipAccessibilityDelayGate$Companion(..);
        $stable = 8;
        return;
    }

    public PipAccessibilityDelayGate(AnalyticsInteractor p0) {
        p0.getClass();
        new Object();
        analyticsInteractor = p0;
        return;
    }

    public final PipDelayResolution resolve(boolean p0) {
        DeviceProtectionManager.INSTANCE.getManufacturer();
        Enum.name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        RemoteConfigKeys.getKey();
        analyticsInteractor.featureFlagPayload(RemoteConfigKeys.getKey(..));
        PerOemPipDelayConfigKt.parsePerOemPipDelayConfig(AnalyticsInteractor.featureFlagPayload(..));
        PerOemPipDelayConfig.Companion.getDEFAULT();
        Intrinsics.c(PerOemPipDelayConfigKt.parsePerOemPipDelayConfig(..), PerOemPipDelayConfig$Companion.getDEFAULT(..));
        if (if-nez(Intrinsics.c(..))) goto L_32;
      L_32:
      L_34:
        PerOemPipDelayConfig.resolve(String.toLowerCase(..), p0);
        new PipDelayResolution(PerOemPipDelayConfig.resolve(..), String.toLowerCase(..), "default");
        return new PipDelayResolution(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PipAccessibilityDelayGate_Factory
// ============================================================
package com.wispr.flowapp.activity;

public final class PipAccessibilityDelayGate_Factory {
    private final xw4 analyticsInteractorProvider;

    private PipAccessibilityDelayGate_Factory(xw4 p0) {
        new Object();
        analyticsInteractorProvider = p0;
        return;
    }

    public static PipAccessibilityDelayGate_Factory create(xw4 p0) {
        new PipAccessibilityDelayGate_Factory(p0);
        return new PipAccessibilityDelayGate_Factory(..);
    }

    public static PipAccessibilityDelayGate newInstance(AnalyticsInteractor p0) {
        new PipAccessibilityDelayGate(p0);
        return new PipAccessibilityDelayGate(..);
    }

    public PipAccessibilityDelayGate get() {
        analyticsInteractorProvider.get();
        PipAccessibilityDelayGate_Factory.newInstance(yw4.get(..));
        return PipAccessibilityDelayGate_Factory.newInstance(..);
    }

    public Object get() {
        PipAccessibilityDelayGate_Factory.get();
        return PipAccessibilityDelayGate_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PipDelayResolution
// ============================================================
package com.wispr.flowapp.activity;

public final class PipDelayResolution {
    public static final int $stable = 8;
    private final String delaySource;
    private final ResolvedPipDelays delays;
    private final String oemGroup;

    public PipDelayResolution(ResolvedPipDelays p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        delays = p0;
        oemGroup = p1;
        delaySource = p2;
        return;
    }

    public static PipDelayResolution copy$default(PipDelayResolution p0, ResolvedPipDelays p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(delays, oemGroup, delaySource);
        return PipDelayResolution.copy(..);
    }

    public final ResolvedPipDelays component1() {
        return delays;
    }

    public final String component2() {
        return oemGroup;
    }

    public final String component3() {
        return delaySource;
    }

    public final PipDelayResolution copy(ResolvedPipDelays p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new PipDelayResolution(p0, p1, p2);
        return new PipDelayResolution(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(delays, delays);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(oemGroup, oemGroup);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(delaySource, delaySource);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getDelaySource() {
        return delaySource;
    }

    public final ResolvedPipDelays getDelays() {
        return delays;
    }

    public final String getOemGroup() {
        return oemGroup;
    }

    public int hashCode() {
        delays.hashCode();
        xp5.f(ResolvedPipDelays.hashCode(..), oemGroup, 31);
        delaySource.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PipDelayResolution(delays=");
        new StringBuilder(..).append(delays);
        new StringBuilder(..).append(", oemGroup=");
        new StringBuilder(..).append(oemGroup);
        new StringBuilder(..).append(", delaySource=");
        db0.o(new StringBuilder(..), delaySource, ")");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptActivity
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptActivity extends Hilt_PromptActivity {
    public static final int $stable;
    private final y63 viewModel$delegate;

    static <clinit>() {
        $stable = TranslucentSheetActivity.$stable;
        return;
    }

    public PromptActivity() {
        new Hilt_PromptActivity();
        new PromptActivity$special$$inlined$viewModels$default$1(new Hilt_PromptActivity(..));
        f35.a.getOrCreateKotlinClass(PromptViewModel.class);
        new PromptActivity$special$$inlined$viewModels$default$2(new Hilt_PromptActivity(..));
        new PromptActivity$special$$inlined$viewModels$default$3(0, new Hilt_PromptActivity(..));
        new gp6(g35.getOrCreateKotlinClass(..), new PromptActivity$special$$inlined$viewModels$default$2(..), new PromptActivity$special$$inlined$viewModels$default$1(..), new PromptActivity$special$$inlined$viewModels$default$3(..));
        viewModel$delegate = new gp6(..);
        return;
    }

    private final void MicPermissionSheet(Function0 p0, Function0 p1, yo0 p2, int p3) {
        p2.g0(761014701);
        if (if-nez(761014701)) goto L_1d;
        p2.h(p0);
        if (if-eqz(gp0.h(..))) goto L_1a;
      L_1a:
      L_1b:
      L_1d:
      L_1e:
        if (if-nez(v3)) goto L_2e;
        p2.h(p1);
        if (if-eqz(gp0.h(..))) goto L_2b;
      L_2b:
      L_2d:
      L_2e:
        if (if-nez(16)) goto L_47;
        if (if-nez(16)) goto L_3b;
        p2.f(this);
      L_3b:
        p2.h(this);
      L_3f:
        if (if-eqz(gp0.h(..))) goto L_44;
      L_44:
      L_46:
      L_47:
        if (if-eq(128, 146)) goto L_4f;
      L_4f:
      L_50:
        p2.V(146, 0);
        if (if-eqz(gp0.V(..))) goto L_af;
        Context.getResources();
        p2.f(Context.getResources(..));
        p2.Q();
        if (if-nez(gp0.f(..))) goto L_6a;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_78;
      L_6a:
        PromptActivity.getViewModel();
        Context.getResources(..).getClass();
        PromptActivity.getViewModel(..).createMicPermissionErrorCard(Context.getResources(..), p1);
        p2.o0(PromptViewModel.createMicPermissionErrorCard(..));
      L_78:
        xe4.w(p2, R$string.dismiss_content_description);
        xe4.w(p2, 0x7F11018B);
        PromptActivityKt.access$getSheetContentPadding$p();
        new uc0(14);
        e = PromptViewModel.createMicPermissionErrorCard(..);
        VarHandle.storeStoreFence();
        i13.E(339682821, new uc0(..), p2);
        OverlayBottomSheetKt.OverlayBottomSheet-1YH7lEI(p0, xe4.w(..), 0, xe4.w(..), 0, 0L, v8, PromptActivityKt.access$getSheetContentPadding$p(..), i13.E(..), p2, v12, 52);
      L_af:
        p2.Y();
      L_b2:
        p2.u();
        if (if-eqz(gp0.u(..))) goto L_cc;
        new vf(17);
        v = this;
        w = p0;
        e = p1;
        i = p3;
        VarHandle.storeStoreFence();
        d = new vf(..);
      L_cc:
        return;
    }

    private static final Unit MicPermissionSheet$lambda$1(ErrorCard$MicPermissionErrorMissingCard p0, rl0 p1, yo0 p2, int p3) {
        p1.getClass();
        if (if-eq(v0, 16)) goto L_c;
      L_c:
      L_d:
        p2.V(16, 0);
        if (if-eqz(gp0.V(..))) goto L_94;
        xe4.w(p2, 0x7F11018B);
        TypeKt.getExtraLargeTextStyle();
        h76.d(xe4.w(..), 0, 0L, v5, 0, 0L, v8, 0, 0L, v11, 0, 0L, v14, 0, 0, 0);
        DpSize.INSTANCE.getExtraLarge-D9Ej5fM();
        b.g(xu3.d, DpSize.getExtraLarge-D9Ej5fM(..));
        nf4.b(p2, b.g(..));
        DpSize.INSTANCE.getMedium-D9Ej5fM();
        qa7.S(xu3.d, DpSize.getMedium-D9Ej5fM(..), 0, 2);
        p0.getTitle();
        p0.getDescription();
        p0.getButtonLabel();
        p0.getTitleStyle();
        p0.getTitleFontWeight();
        p0.getDescriptionStyle();
        p0.getButtonTextStyle();
        p0.getContentPadding();
        p0.getOuterHorizontalPadding-D9Ej5fM();
        p0.getOnButtonClick();
        NonErrorCardComposableKt.NonErrorCardComposable-SP1uraA(qa7.S(..), ActionCard.getTitle(..), ActionCard.getDescription(..), ActionCard.getButtonLabel(..), 0L, 0L, ActionCard.getTitleStyle(..), ActionCard.getTitleFontWeight(..), ActionCard.getDescriptionStyle(..), ActionCard.getButtonTextStyle(..), ActionCard.getContentPadding(..), ActionCard.getOuterHorizontalPadding-D9Ej5fM(..), 0, ActionCard.getOnButtonClick(..), p2, 0);
      L_94:
        qa7.S(..).Y();
      L_98:
        return Unit.a;
    }

    private static final Unit MicPermissionSheet$lambda$2(PromptActivity p0, Function0 p1, Function0 p2, int p3, yo0 p4, int p5) {
        ec4.S(p3);
        p0.MicPermissionSheet(p1, p2, p4, ec4.S(..));
        return Unit.a;
    }

    public static Unit f(PromptActivity p0) {
        PromptActivity.onCreate$lambda$0(p0);
        return PromptActivity.onCreate$lambda$0(..);
    }

    public static Unit g(PromptActivity p0) {
        PromptActivity.onCreate$lambda$1(p0);
        return PromptActivity.onCreate$lambda$1(..);
    }

    private final String getSurface() {
        Activity.getIntent();
        if (if-eqz(Activity.getIntent(..))) goto L_10;
        Activity.getIntent(..).getStringExtra("extra_mic_permission_surface");
        if (if-nez(Intent.getStringExtra(..))) goto L_f;
      L_f:
        return Intent.getStringExtra(..);
      L_10:
        return "bubble_tap";
    }

    private final PromptViewModel getViewModel() {
        y63.getValue();
        return y63.getValue(..);
    }

    public static Unit h(PromptActivity p0, Function0 p1, Function0 p2, yo0 p3, int p4) {
        PromptActivity.onCreate$lambda$2$0(p0, p1, p2, p3, p4);
        return PromptActivity.onCreate$lambda$2$0(..);
    }

    public static Unit i(PromptActivity p0, Function0 p1, Function0 p2, int p3, yo0 p4, int p5) {
        PromptActivity.MicPermissionSheet$lambda$2(p0, p1, p2, p3, p4, p5);
        return PromptActivity.MicPermissionSheet$lambda$2(..);
    }

    public static Unit j(PromptActivity p0, av4 p1, av4 p2, yo0 p3, int p4) {
        PromptActivity.onCreate$lambda$2(p0, p1, p2, p3, p4);
        return PromptActivity.onCreate$lambda$2(..);
    }

    public static Unit k(ErrorCard$MicPermissionErrorMissingCard p0, rl0 p1, yo0 p2, int p3) {
        PromptActivity.MicPermissionSheet$lambda$1(p0, p1, p2, p3);
        return PromptActivity.MicPermissionSheet$lambda$1(..);
    }

    private static final Unit onCreate$lambda$0(PromptActivity p0) {
        p0.getViewModel();
        p0.getSurface();
        PromptActivity.getViewModel(..).onDismissed(PromptActivity.getSurface(..));
        p0.finishWithoutAnimation();
        return Unit.a;
    }

    private static final Unit onCreate$lambda$1(PromptActivity p0) {
        p0.getViewModel();
        p0.getSurface();
        PromptActivity.getViewModel(..).onGoToSettingsTapped(PromptActivity.getSurface(..));
        p0.getViewModel();
        PromptActivity.getViewModel(..).openAppSettings();
        p0.finishWithoutAnimation();
        return Unit.a;
    }

    private static final Unit onCreate$lambda$2(PromptActivity p0, Function0 p1, Function0 p2, yo0 p3, int p4) {
        if (if-eq(v0, 2)) goto L_8;
      L_8:
      L_9:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_33;
        new hg(12);
        e = p0;
        v = p1;
        i = p2;
        VarHandle.storeStoreFence();
        i13.E(-1548962203, new hg(..), p3);
        ThemeKt.FlowAppTheme(0, 0, i13.E(..), p3, 384, 3);
      L_33:
        p3.Y();
      L_36:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$2$0(PromptActivity p0, Function0 p1, Function0 p2, yo0 p3, int p4) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_17;
        p0.MicPermissionSheet(p1, p2, p3, 0);
      L_17:
        p3.Y();
      L_1a:
        return Unit.a;
    }

    public void onCreate(Bundle p0) {
        Hilt_PromptActivity.onCreate(p0);
        if (if-nez(p0)) goto L_10;
        PromptActivity.getViewModel();
        PromptActivity.getSurface();
        PromptActivity.getViewModel(..).onSheetShown(PromptActivity.getSurface(..));
      L_10:
        new av4(0);
        e = this;
        VarHandle.storeStoreFence();
        new av4(1);
        e = this;
        VarHandle.storeStoreFence();
        new hg(13);
        e = this;
        v = new av4(..);
        i = new av4(..);
        VarHandle.storeStoreFence();
        new a(1, 1582469088, new hg(..));
        fn0.a(this, new a(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptActivityKt
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptActivityKt {
    private static final cd4 SheetContentPadding;

    static <clinit>() {
        new gd4(0, 0, 0, 0);
        SheetContentPadding = new gd4(..);
        return;
    }

    public static final cd4 access$getSheetContentPadding$p() {
        return PromptActivityKt.SheetContentPadding;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptActivity_GeneratedInjector
// ============================================================
package com.wispr.flowapp.activity;

public abstract class PromptActivity_GeneratedInjector {
    public abstract void injectPromptActivity(PromptActivity p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final Context context;
    private Boolean telemetryEnabled;

    public PromptViewModel(Context p0, AnalyticsInteractor p1) {
        p0.getClass();
        p1.getClass();
        new dp6();
        context = p0;
        analyticsInteractor = p1;
        return;
    }

    private final void emitStage(String p0, String p1) {
        PromptViewModel.telemetryEnabled();
        if (if-eqz(PromptViewModel.telemetryEnabled(..))) goto L_b;
        MicPermissionSheetTelemetry.INSTANCE.emit(p0, p1);
      L_b:
        return;
    }

    private final boolean telemetryEnabled() {
        if (if-eqz(telemetryEnabled)) goto L_9;
        telemetryEnabled.booleanValue();
        return Boolean.booleanValue(..);
      L_9:
        analyticsInteractor.isMicPermissionSheetTelemetryEnabled();
        Boolean.valueOf(AnalyticsInteractor.isMicPermissionSheetTelemetryEnabled(..));
        telemetryEnabled = Boolean.valueOf(..);
        return AnalyticsInteractor.isMicPermissionSheetTelemetryEnabled(..);
    }

    public final ErrorCard$MicPermissionErrorMissingCard createMicPermissionErrorCard(Resources p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        p0.getString(0x7F110189);
        Resources.getString(..).getClass();
        new hi(Resources.getString(..));
        p0.getString(0x7F110188);
        Resources.getString(..).getClass();
        new hi(Resources.getString(..));
        p0.getString(0x7F11018A);
        Resources.getString(..).getClass();
        new ErrorCard$MicPermissionErrorMissingCard(new hi(..), new hi(..), Resources.getString(..), p1);
        return new ErrorCard$MicPermissionErrorMissingCard(..);
    }

    public final void onDismissed(String p0) {
        p0.getClass();
        PromptViewModel.emitStage("dismissed", p0);
        return;
    }

    public final void onGoToSettingsTapped(String p0) {
        p0.getClass();
        PromptViewModel.emitStage("cta_tapped", p0);
        return;
    }

    public final void onSheetShown(String p0) {
        p0.getClass();
        PromptViewModel.emitStage("viewed", p0);
        return;
    }

    public final void openAppSettings() {
        new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        context.getPackageName();
        Uri.fromParts("package", Context.getPackageName(..), 0);
        new Intent(..).setData(Uri.fromParts(..));
        new Intent(..).addFlags(0x10000000);
        context.startActivity(new Intent(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_Factory
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel_Factory {
    private final xw4 analyticsInteractorProvider;
    private final xw4 contextProvider;

    private PromptViewModel_Factory(xw4 p0, xw4 p1) {
        new Object();
        contextProvider = p0;
        analyticsInteractorProvider = p1;
        return;
    }

    public static PromptViewModel_Factory create(xw4 p0, xw4 p1) {
        new PromptViewModel_Factory(p0, p1);
        return new PromptViewModel_Factory(..);
    }

    public static PromptViewModel newInstance(Context p0, AnalyticsInteractor p1) {
        new PromptViewModel(p0, p1);
        return new PromptViewModel(..);
    }

    public PromptViewModel get() {
        contextProvider.get();
        analyticsInteractorProvider.get();
        PromptViewModel_Factory.newInstance(yw4.get(..), yw4.get(..));
        return PromptViewModel_Factory.newInstance(..);
    }

    public Object get() {
        PromptViewModel_Factory.get();
        return PromptViewModel_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel_HiltModules {
    private PromptViewModel_HiltModules() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules_BindsModule_Binds_LazyMapKey
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static PromptViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.PromptViewModel";

    public PromptViewModel_HiltModules_BindsModule_Binds_LazyMapKey() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules_KeyModule_ProvideFactory
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel_HiltModules_KeyModule_ProvideFactory {
    public PromptViewModel_HiltModules_KeyModule_ProvideFactory() {
        new Object();
        return;
    }

    public static PromptViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return PromptViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        PromptViewModel_HiltModules$KeyModule.provide();
        return PromptViewModel_HiltModules$KeyModule.provide(..);
    }

    public Boolean get() {
        PromptViewModel_HiltModules_KeyModule_ProvideFactory.provide();
        Boolean.valueOf(PromptViewModel_HiltModules_KeyModule_ProvideFactory.provide(..));
        return Boolean.valueOf(..);
    }

    public Object get() {
        PromptViewModel_HiltModules_KeyModule_ProvideFactory.get();
        return PromptViewModel_HiltModules_KeyModule_ProvideFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules_KeyModule_Provide_LazyMapKey
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static PromptViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.PromptViewModel";

    public PromptViewModel_HiltModules_KeyModule_Provide_LazyMapKey() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.SpeechPermissionActivity
// ============================================================
package com.wispr.flowapp.activity;

public final class SpeechPermissionActivity extends en0 {
    public static final int $stable = 8;
    private final l8 launcher;
    private long requestedAtMs;

    public SpeechPermissionActivity() {
        new en0();
        new k8(0);
        new t8(29);
        e = new en0(..);
        VarHandle.storeStoreFence();
        new en0(..).registerForActivityResult(new k8(..), new t8(..));
        launcher = en0.registerForActivityResult(..);
        return;
    }

    public static void f(SpeechPermissionActivity p0, boolean p1) {
        SpeechPermissionActivity.launcher$lambda$0(p0, p1);
        return;
    }

    private final String getSurface() {
        Activity.getIntent();
        if (if-eqz(Activity.getIntent(..))) goto L_10;
        Activity.getIntent(..).getStringExtra("extra_mic_permission_surface");
        if (if-nez(Intent.getStringExtra(..))) goto L_f;
      L_f:
        return Intent.getStringExtra(..);
      L_10:
        return "bubble_tap";
    }

    private static final void launcher$lambda$0(SpeechPermissionActivity p0, boolean p1) {
        if (if-nez(p1)) goto L_31;
        SystemClock.elapsedRealtime();
        p0.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO");
        MicPermissionGate.INSTANCE.isUnpromptableAfterDenial(Activity.shouldShowRequestPermissionRationale(..), SystemClock.elapsedRealtime(..), v1);
        if (if-eqz(MicPermissionGate.isUnpromptableAfterDenial(..))) goto L_31;
        new Intent(p0, PromptActivity.class);
        p0.getSurface();
        new Intent(..).putExtra("extra_mic_permission_surface", SpeechPermissionActivity.getSurface(..));
        Intent.putExtra(..).addFlags(0x10000000);
        p0.startActivity(Intent.addFlags(..));
      L_31:
        p0.finish();
        return;
    }

    public void onCreate(Bundle p0) {
        en0.onCreate(p0);
        ContextExtensionKt.hasMicPermission(this);
        if (if-eqz(ContextExtensionKt.hasMicPermission(..))) goto L_d;
        Activity.finish();
        return;
      L_d:
        SystemClock.elapsedRealtime();
        requestedAtMs = SystemClock.elapsedRealtime(..);
        launcher.a("android.permission.RECORD_AUDIO");
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.TranslucentSheetActivity
// ============================================================
package com.wispr.flowapp.activity;

public abstract class TranslucentSheetActivity extends en0 {
    public static final int $stable = 8;

    public TranslucentSheetActivity() {
        new en0();
        return;
    }

    private final void overridePendingTransitionCompat() {
        Activity.overridePendingTransition(0, 0);
        return;
    }

    public void attachBaseContext(Context p0) {
        if (if-eqz(p0)) goto L_f;
        p0.getResources();
        if (if-eqz(Context.getResources(..))) goto L_f;
        Context.getResources(..).getConfiguration();
      L_f:
      L_10:
        new Configuration(0);
        ConfigurationCompat.clampFontScale(new Configuration(..));
        ConfigurationCompat.safelyResetFontWeightAdjustment(new Configuration(..));
        ContextThemeWrapper.applyOverrideConfiguration(new Configuration(..));
        ContextWrapper.attachBaseContext(p0);
        FontScaleTags.INSTANCE.tagActivity(fontScale, fontScale);
        return;
    }

    public final void finishWithoutAnimation() {
        if (if-lt(Build$VERSION.SDK_INT, 34)) goto L_d;
        vn3.q(this);
        Activity.finish();
        return;
      L_d:
        Activity.finish();
        TranslucentSheetActivity.overridePendingTransitionCompat();
        return;
    }

    public void onCreate(Bundle p0) {
        en0.onCreate(p0);
        if (if-lt(Build$VERSION.SDK_INT, 34)) goto L_d;
        vn3.u(this);
        return;
      L_d:
        TranslucentSheetActivity.overridePendingTransitionCompat();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivity
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetActivity extends Hilt_WordLimitSheetActivity {
    public static final int $stable;
    private final MutableStateFlow args;
    private final y63 viewModel$delegate;

    static <clinit>() {
        $stable = TranslucentSheetActivity.$stable;
        return;
    }

    public WordLimitSheetActivity() {
        new Hilt_WordLimitSheetActivity();
        new WordLimitSheetActivity$special$$inlined$viewModels$default$1(new Hilt_WordLimitSheetActivity(..));
        f35.a.getOrCreateKotlinClass(WordLimitSheetViewModel.class);
        new WordLimitSheetActivity$special$$inlined$viewModels$default$2(new Hilt_WordLimitSheetActivity(..));
        new WordLimitSheetActivity$special$$inlined$viewModels$default$3(0, new Hilt_WordLimitSheetActivity(..));
        new gp6(g35.getOrCreateKotlinClass(..), new WordLimitSheetActivity$special$$inlined$viewModels$default$2(..), new WordLimitSheetActivity$special$$inlined$viewModels$default$1(..), new WordLimitSheetActivity$special$$inlined$viewModels$default$3(..));
        viewModel$delegate = new gp6(..);
        StateFlowKt.a(0);
        args = StateFlowKt.a(..);
        return;
    }

    public static final MutableStateFlow access$getArgs$p(WordLimitSheetActivity p0) {
        return args;
    }

    public static final WordLimitSheetViewModel access$getViewModel(WordLimitSheetActivity p0) {
        p0.getViewModel();
        return WordLimitSheetActivity.getViewModel(..);
    }

    public static Unit f(WordLimitSheetActivity p0, yo0 p1, int p2) {
        WordLimitSheetActivity.onCreate$lambda$0$0(p0, p1, p2);
        return WordLimitSheetActivity.onCreate$lambda$0$0(..);
    }

    public static Unit g(WordLimitSheetActivity p0, WordLimitSheetLaunch$Args p1) {
        WordLimitSheetActivity.onCreate$lambda$0$0$1$0$0(p0, p1);
        return WordLimitSheetActivity.onCreate$lambda$0$0$1$0$0(..);
    }

    private final WordLimitSheetViewModel getViewModel() {
        y63.getValue();
        return y63.getValue(..);
    }

    public static Unit h(WordLimitSheetActivity p0, WordLimitSheetLaunch$Args p1) {
        WordLimitSheetActivity.onCreate$lambda$0$0$1$1$0(p0, p1);
        return WordLimitSheetActivity.onCreate$lambda$0$0$1$1$0(..);
    }

    public static Unit i(WordLimitSheetActivity p0, yo0 p1, int p2) {
        WordLimitSheetActivity.onCreate$lambda$0(p0, p1, p2);
        return WordLimitSheetActivity.onCreate$lambda$0(..);
    }

    private static final Unit onCreate$lambda$0(WordLimitSheetActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_2e;
        new iv6(0);
        e = p0;
        VarHandle.storeStoreFence();
        i13.E(-2087379547, new iv6(..), p1);
        ThemeKt.FlowAppTheme(0, 0, i13.E(..), p1, 384, 3);
      L_2e:
        p1.Y();
      L_31:
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0(WordLimitSheetActivity p0, yo0 p1, int p2) {
        if (if-eq(v0, 2)) goto L_9;
      L_9:
      L_a:
        p1.V(p2, 0);
        if (if-eqz(gp0.V(..))) goto L_7e;
        a.b(args, p1, 0);
        WordLimitSheetActivity.onCreate$lambda$0$0$0(a.b(..));
        if (if-nez(WordLimitSheetActivity.onCreate$lambda$0$0$0(..))) goto L_29;
        p1.e0(1707512776);
        p1.q(0);
      L_29:
        p1.e0(1707512777);
        p1.h(1707512776);
        p1.h(WordLimitSheetActivity.onCreate$lambda$0$0$0(..));
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_42;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_51;
      L_42:
        new hv6(0);
        e = 1707512776;
        i = WordLimitSheetActivity.onCreate$lambda$0$0$0(..);
        VarHandle.storeStoreFence();
        p1.o0(new hv6(..));
      L_51:
        p1.h(1707512776);
        p1.h(WordLimitSheetActivity.onCreate$lambda$0$0$0(..));
        p1.Q();
        if (if-nez(gp0.h(..))) goto L_64;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_73;
      L_64:
        new hv6(1);
        e = 1707512776;
        i = WordLimitSheetActivity.onCreate$lambda$0$0$0(..);
        VarHandle.storeStoreFence();
        p1.o0(new hv6(..));
      L_73:
        WordLimitSheetActivityKt.access$WordLimitSheet(WordLimitSheetActivity.onCreate$lambda$0$0$0(..), new hv6(..), new hv6(..), p1, WordLimitSheetLaunch$Args.$stable);
        p1.q(0);
      L_7e:
        p1.Y();
      L_81:
        return Unit.a;
    }

    private static final WordLimitSheetLaunch$Args onCreate$lambda$0$0$0(zt5 p0) {
        p0.getValue();
        return zt5.getValue(..);
    }

    private static final Unit onCreate$lambda$0$0$1$0$0(WordLimitSheetActivity p0, WordLimitSheetLaunch$Args p1) {
        p0.getViewModel();
        p1.getKind();
        WordLimitSheetViewModel.onCtaTapped(WordLimitSheetLaunch$Args.getKind(..));
        PlanPageIntents.INSTANCE.openPlanPage(p0, "bubble_modal", 1);
        p0.startActivity(PlanPageIntents.openPlanPage(..));
        p0.finishWithoutAnimation();
        return Unit.a;
    }

    private static final Unit onCreate$lambda$0$0$1$1$0(WordLimitSheetActivity p0, WordLimitSheetLaunch$Args p1) {
        p0.getViewModel();
        p1.getKind();
        WordLimitSheetViewModel.onDismissed(WordLimitSheetLaunch$Args.getKind(..));
        p0.finishWithoutAnimation();
        return Unit.a;
    }

    private final void show(WordLimitSheetLaunch$Args p0, boolean p1) {
        args.setValue(p0);
        Context.getResources();
        Context.getResources(..).getClass();
        WordLimitSheetActivityKt.access$resolveCopy(Context.getResources(..), p0);
        WordLimitCopy.getTitle();
        Activity.setTitle(WordLimitCopy.getTitle(..));
        if (if-eqz(p1)) goto L_24;
        WordLimitSheetActivity.getViewModel();
        p0.getKind();
        WordLimitSheetViewModel.onShown(WordLimitSheetLaunch$Args.getKind(..));
      L_24:
        return;
    }

    public void onCreate(Bundle p0) {
        Hilt_WordLimitSheetActivity.onCreate(p0);
        Activity.getIntent();
        if (if-eqz(Activity.getIntent(..))) goto L_11;
        Activity.getIntent(..).getExtras();
      L_11:
      L_12:
        WordLimitSheetLaunch.INSTANCE.fromExtras(0);
        if (if-nez(WordLimitSheetLaunch.fromExtras(..))) goto L_1c;
        TranslucentSheetActivity.finishWithoutAnimation();
        return;
      L_1c:
        if (if-nez(p0)) goto L_21;
      L_21:
      L_22:
        WordLimitSheetActivity.show(WordLimitSheetLaunch.fromExtras(..), 0);
        n.a(this);
        new WordLimitSheetActivity$onCreate$1(this, 0);
        BuildersKt.d(n.a(..), 0, 0, new WordLimitSheetActivity$onCreate$1(..), 3);
        new iv6(1);
        e = this;
        VarHandle.storeStoreFence();
        new a(1, 319201568, new iv6(..));
        fn0.a(this, new a(..));
        return;
    }

    public void onNewIntent(Intent p0) {
        p0.getClass();
        en0.onNewIntent(p0);
        Activity.setIntent(p0);
        p0.getExtras();
        WordLimitSheetLaunch.INSTANCE.fromExtras(Intent.getExtras(..));
        if (if-nez(WordLimitSheetLaunch.fromExtras(..))) goto L_16;
      L_16:
        args.getValue();
        WordLimitSheetLaunch.fromExtras(..).equals(MutableStateFlow.getValue(..));
        if (if-nez(WordLimitSheetLaunch$Args.equals(..))) goto L_26;
        WordLimitSheetActivity.show(WordLimitSheetLaunch.fromExtras(..), 1);
      L_26:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivityKt
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetActivityKt {
    private static final void WordLimitSheet(WordLimitSheetLaunch$Args p0, Function0 p1, Function0 p2, yo0 p3, int p4) {
        p3.g0(-1199151054);
        if (if-nez(-1199151054)) goto L_25;
        if (if-nez(-1199151054)) goto L_1a;
        p3.f(p0);
      L_1a:
        p3.h(p0);
      L_1e:
        if (if-eqz(gp0.h(..))) goto L_22;
      L_22:
      L_23:
      L_25:
      L_26:
        if (if-nez(v3)) goto L_36;
        p3.h(p1);
        if (if-eqz(gp0.h(..))) goto L_33;
      L_33:
      L_35:
      L_36:
        if (if-nez(16)) goto L_46;
        p3.h(p2);
        if (if-eqz(gp0.h(..))) goto L_43;
      L_43:
      L_45:
      L_46:
        if (if-eq(128, 146)) goto L_50;
      L_50:
      L_51:
        p3.V(146, 0);
        if (if-eqz(gp0.V(..))) goto L_d0;
        p3.j(g.b);
        gp0.j(..).getResources();
        if (if-eq(146, 4)) goto L_73;
        if (if-eqz(4)) goto L_74;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_74;
      L_73:
      L_74:
        p3.f(Context.getResources(..));
        p3.Q();
        if (if-nez(gp0.f(..))) goto L_83;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_8d;
      L_83:
        Context.getResources(..).getClass();
        WordLimitSheetActivityKt.resolveCopy(Context.getResources(..), p0);
        p3.o0(WordLimitSheetActivityKt.resolveCopy(..));
      L_8d:
        xe4.w(p3, R$string.dismiss_content_description);
        WordLimitCopy.getTitle();
        p0.getKind();
        WordLimitSheetKind.getShowsClose();
        if (if-eqz(WordLimitSheetKind.getShowsClose(..))) goto L_a5;
      L_a5:
      L_a6:
        new tn(12);
        e = WordLimitSheetActivityKt.resolveCopy(..);
        i = p1;
        VarHandle.storeStoreFence();
        i13.E(293546122, new tn(..), p3);
        OverlayBottomSheetKt.OverlayBottomSheet-1YH7lEI(p2, xe4.w(..), 0, WordLimitCopy.getTitle(..), 0, 0L, new tn(..), 0, i13.E(..), p3, v10, 100);
      L_d0:
        p3.Y();
      L_d3:
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_ed;
        new vf(24);
        v = p0;
        w = p1;
        e = p2;
        i = p4;
        VarHandle.storeStoreFence();
        d = new vf(..);
      L_ed:
        return;
    }

    private static final Unit WordLimitSheet$lambda$1(WordLimitCopy p0, Function0 p1, rl0 p2, yo0 p3, int p4) {
        p2.getClass();
        if (if-eq(p2, 16)) goto L_c;
      L_c:
      L_d:
        p3.V(p4, 0);
        if (if-eqz(gp0.V(..))) goto L_34;
        p0.getTitle();
        p0.getBody();
        p0.getCtaLabel();
        xe4.w(p3, R$string.word_limit_sheet_glyph);
        WordLimitSheetContentKt.WordLimitSheetContent-RFMEUTM(WordLimitCopy.getTitle(..), WordLimitCopy.getBody(..), WordLimitCopy.getCtaLabel(..), p1, 0, xe4.w(..), 0L, v7, p3, 0, 80);
      L_34:
        p3.Y();
      L_37:
        return Unit.a;
    }

    private static final Unit WordLimitSheet$lambda$2(WordLimitSheetLaunch$Args p0, Function0 p1, Function0 p2, int p3, yo0 p4, int p5) {
        ec4.S(p3);
        WordLimitSheetActivityKt.WordLimitSheet(p0, p1, p2, p4, ec4.S(..));
        return Unit.a;
    }

    public static Unit a(WordLimitCopy p0, Function0 p1, rl0 p2, yo0 p3, int p4) {
        WordLimitSheetActivityKt.WordLimitSheet$lambda$1(p0, p1, p2, p3, p4);
        return WordLimitSheetActivityKt.WordLimitSheet$lambda$1(..);
    }

    public static final void access$WordLimitSheet(WordLimitSheetLaunch$Args p0, Function0 p1, Function0 p2, yo0 p3, int p4) {
        WordLimitSheetActivityKt.WordLimitSheet(p0, p1, p2, p3, p4);
        return;
    }

    public static final WordLimitCopy access$resolveCopy(Resources p0, WordLimitSheetLaunch$Args p1) {
        WordLimitSheetActivityKt.resolveCopy(p0, p1);
        return WordLimitSheetActivityKt.resolveCopy(..);
    }

    public static Unit b(WordLimitSheetLaunch$Args p0, Function0 p1, Function0 p2, int p3, yo0 p4, int p5) {
        WordLimitSheetActivityKt.WordLimitSheet$lambda$2(p0, p1, p2, p3, p4, p5);
        return WordLimitSheetActivityKt.WordLimitSheet$lambda$2(..);
    }

    private static final WordLimitCopy resolveCopy(Resources p0, WordLimitSheetLaunch$Args p1) {
        p1.getKind();
        WordLimitCopyKt.resolveWordLimitCopy(p0, WordLimitSheetLaunch$Args.getKind(..));
        return WordLimitCopyKt.resolveWordLimitCopy(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivity_GeneratedInjector
// ============================================================
package com.wispr.flowapp.activity;

public abstract class WordLimitSheetActivity_GeneratedInjector {
    public abstract void injectWordLimitSheetActivity(WordLimitSheetActivity p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetLaunch
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetLaunch {
    public static final int $stable = 0;
    public static final String EXTRA_KIND = "extra_word_limit_sheet_kind";
    public static final String EXTRA_WORDS = "extra_word_limit_sheet_words";
    public static final int FLAGS = 805306368;
    public static final WordLimitSheetLaunch INSTANCE;

    static <clinit>() {
        new WordLimitSheetLaunch();
        INSTANCE = new WordLimitSheetLaunch(..);
        return;
    }

    private WordLimitSheetLaunch() {
        new Object();
        return;
    }

    public final Map extras(WordLimitSheetKind p0, int p1) {
        p0.getClass();
        p0.getWireName();
        new Pair("extra_word_limit_sheet_kind", WordLimitSheetKind.getWireName(..));
        Integer.valueOf(p1);
        new Pair("extra_word_limit_sheet_words", Integer.valueOf(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final WordLimitSheetLaunch$Args fromExtras(Bundle p0) {
        if (if-eqz(p0)) goto L_a;
        p0.getString("extra_word_limit_sheet_kind");
      L_a:
      L_b:
        if (if-eqz(p0)) goto L_1f;
        p0.getInt("extra_word_limit_sheet_words", -1);
        Integer.valueOf(BaseBundle.getInt(..));
        Integer.valueOf(..).intValue();
        if (if-ltz(Number.intValue(..))) goto L_1f;
      L_1f:
        WordLimitSheetLaunch.fromValues(0, Integer.valueOf(..));
        return WordLimitSheetLaunch.fromValues(..);
    }

    public final WordLimitSheetLaunch$Args fromValues(String p0, Integer p1) {
        WordLimitSheetKind.Companion.fromWireName(p0);
        if (if-nez(WordLimitSheetKind$Companion.fromWireName(..))) goto L_a;
        return 0;
      L_a:
        if (if-eqz(p1)) goto L_1c;
        p1.intValue();
        if (if-gez(Integer.intValue(..))) goto L_13;
      L_13:
        p1.intValue();
        new WordLimitSheetLaunch$Args(WordLimitSheetKind$Companion.fromWireName(..), Integer.intValue(..));
      L_1c:
        return new WordLimitSheetLaunch$Args(..);
    }

    public final Intent intent(Context p0, WordLimitSheetKind p1, int p2) {
        p0.getClass();
        p1.getClass();
        new Intent(p0, WordLimitSheetActivity.class);
        p1.getWireName();
        new Intent(..).putExtra("extra_word_limit_sheet_kind", WordLimitSheetKind.getWireName(..));
        Intent.putExtra(..).putExtra("extra_word_limit_sheet_words", p2);
        Intent.putExtra(..).addFlags(0x30000000);
        Intent.addFlags(..).getClass();
        return Intent.addFlags(..);
    }

    public final boolean launch(Context p0, WordLimitSheetKind p1, int p2) {
        p0.getClass();
        p1.getClass();
        WordLimitSheetLaunch.intent(p0, p1, p2);
        p0.startActivity(WordLimitSheetLaunch.intent(..));
        return 1;
        p1.name();
        new StringBuilder("Word-limit sheet launch failed for ");
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logw("WordLimitSheetLaunch", StringBuilder.toString(..), 1);
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetLaunchKt
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetLaunchKt {
    private static final String TAG = "WordLimitSheetLaunch";

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final StateFlow dictationStatus;
    private final Set shownKinds;
    private final WordLimitEngine wordLimitEngine;

    public WordLimitSheetViewModel(WordLimitEngine p0, AnalyticsInteractor p1, DictationStateManager p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new dp6();
        wordLimitEngine = p0;
        analyticsInteractor = p1;
        p2.getStatus();
        dictationStatus = DictationStateManager.getStatus(..);
        new LinkedHashSet();
        shownKinds = new LinkedHashSet(..);
        return;
    }

    private final void capture(AnalyticsEvent$MonetizationEvent p0) {
        AnalyticsInteractor.capture$default(analyticsInteractor, p0, 0, 0, 0, 0, 30, 0);
        return;
    }

    public final Flow dismissWhenStale(WordLimitSheetKind p0) {
        p0.getClass();
        wordLimitEngine.getWordLimitStateFlow();
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1(WordLimitEngine.getWordLimitStateFlow(..), p0);
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2(dictationStatus);
        FlowKt.z(2);
        FlowKt.H(FlowKt.z(..));
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1(FlowKt.H(..));
        return new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1(..);
    }

    public final void onCtaTapped(WordLimitSheetKind p0) {
        p0.getClass();
        p0.getAnalyticsModal();
        new Pair("modal", WordLimitSheetKind.getAnalyticsModal(..));
        new Pair("cta", "upgrade");
        c.f(Pair.<init>(..));
        new AnalyticsEvent$MonetizationEvent$BubbleModalCtaTapped(c.f(..));
        WordLimitSheetViewModel.capture(new AnalyticsEvent$MonetizationEvent$BubbleModalCtaTapped(..));
        new Pair("cta_name", "get_unlimited_words");
        new Pair("entry_point", "bubble_modal");
        c.f(Pair.<init>(..));
        new AnalyticsEvent$MonetizationEvent$UpgradeCtaTapped(c.f(..));
        WordLimitSheetViewModel.capture(new AnalyticsEvent$MonetizationEvent$UpgradeCtaTapped(..));
        return;
    }

    public final void onDismissed(WordLimitSheetKind p0) {
        p0.getClass();
        p0.getAnalyticsModal();
        xp5.q("modal", WordLimitSheetKind.getAnalyticsModal(..));
        new AnalyticsEvent$MonetizationEvent$BubbleModalDismissed(xp5.q(..));
        WordLimitSheetViewModel.capture(new AnalyticsEvent$MonetizationEvent$BubbleModalDismissed(..));
        return;
    }

    public final void onShown(WordLimitSheetKind p0) {
        p0.getClass();
        shownKinds.add(p0);
        if (if-nez(Set.add(..))) goto L_c;
        return;
      L_c:
        p0.ordinal();
        if (if-eq(WordLimitSheetViewModel$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_28;
        if (if-eq(WordLimitSheetViewModel$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_22;
        if (if-ne(WordLimitSheetViewModel$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_1e;
      L_1e:
        ra0.d();
        return;
      L_22:
        wordLimitEngine.recordSoftGateShown();
      L_28:
        wordLimitEngine.recordWarningGateShown();
      L_2d:
        p0.getAnalyticsModal();
        xp5.q("modal", WordLimitSheetKind.getAnalyticsModal(..));
        new AnalyticsEvent$MonetizationEvent$BubbleModalViewed(xp5.q(..));
        WordLimitSheetViewModel.capture(new AnalyticsEvent$MonetizationEvent$BubbleModalViewed(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_Factory
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel_Factory {
    private final xw4 analyticsInteractorProvider;
    private final xw4 dictationStateManagerProvider;
    private final xw4 wordLimitEngineProvider;

    private WordLimitSheetViewModel_Factory(xw4 p0, xw4 p1, xw4 p2) {
        new Object();
        wordLimitEngineProvider = p0;
        analyticsInteractorProvider = p1;
        dictationStateManagerProvider = p2;
        return;
    }

    public static WordLimitSheetViewModel_Factory create(xw4 p0, xw4 p1, xw4 p2) {
        new WordLimitSheetViewModel_Factory(p0, p1, p2);
        return new WordLimitSheetViewModel_Factory(..);
    }

    public static WordLimitSheetViewModel newInstance(WordLimitEngine p0, AnalyticsInteractor p1, DictationStateManager p2) {
        new WordLimitSheetViewModel(p0, p1, p2);
        return new WordLimitSheetViewModel(..);
    }

    public WordLimitSheetViewModel get() {
        wordLimitEngineProvider.get();
        analyticsInteractorProvider.get();
        dictationStateManagerProvider.get();
        WordLimitSheetViewModel_Factory.newInstance(yw4.get(..), yw4.get(..), yw4.get(..));
        return WordLimitSheetViewModel_Factory.newInstance(..);
    }

    public Object get() {
        WordLimitSheetViewModel_Factory.get();
        return WordLimitSheetViewModel_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel_HiltModules {
    private WordLimitSheetViewModel_HiltModules() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules_BindsModule_Binds_LazyMapKey
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static WordLimitSheetViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.WordLimitSheetViewModel";

    public WordLimitSheetViewModel_HiltModules_BindsModule_Binds_LazyMapKey() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory {
    public WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory() {
        new Object();
        return;
    }

    public static WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        WordLimitSheetViewModel_HiltModules$KeyModule.provide();
        return WordLimitSheetViewModel_HiltModules$KeyModule.provide(..);
    }

    public Boolean get() {
        WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory.provide();
        Boolean.valueOf(WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory.provide(..));
        return Boolean.valueOf(..);
    }

    public Object get() {
        WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory.get();
        return WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules_KeyModule_Provide_LazyMapKey
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static WordLimitSheetViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.flowapp.activity.WordLimitSheetViewModel";

    public WordLimitSheetViewModel_HiltModules_KeyModule_Provide_LazyMapKey() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$Companion
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity$Companion {
    private AccessibilitySettingsPipActivity$Companion() {
        new Object();
        return;
    }

    public AccessibilitySettingsPipActivity$Companion(DefaultConstructorMarker p0) {
        new AccessibilitySettingsPipActivity$Companion();
        return;
    }

    public static Intent newIntent$default(AccessibilitySettingsPipActivity$Companion p0, Context p1, AccessibilitySettingsPipActivity$PipContentMode p2, GhostKind p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_c;
      L_c:
        p0.newIntent(p1, AccessibilitySettingsPipActivity$PipContentMode.VIDEO, GhostKind.None);
        return AccessibilitySettingsPipActivity$Companion.newIntent(..);
    }

    public final List ghostSettingsIntentCandidates$app(String p0) {
        p0.getClass();
        new ComponentName(p0, "com.wispr.flowapp.service.FlowAccessibilityService");
        new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS");
        new ComponentName(..).flattenToString();
        new Intent(..).putExtra("android.intent.extra.COMPONENT_NAME", ComponentName.flattenToString(..));
        new Intent(..).addFlags(0x10000000);
        new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        new Intent(..).addFlags(0x10000000);
        b.j(Intent.addFlags(..));
        return b.j(..);
    }

    public final Intent newIntent(Context p0, AccessibilitySettingsPipActivity$PipContentMode p1, GhostKind p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Intent(p0, AccessibilitySettingsPipActivity.class);
        p1.name();
        new Intent(..).putExtra("extra_content_mode", Enum.name(..));
        p2.name();
        new Intent(..).putExtra("extra_ghost_kind", Enum.name(..));
        return new Intent(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$OpenResult
// ============================================================
package com.wispr.flowapp.activity;

final class AccessibilitySettingsPipActivity$OpenResult extends Enum {
    private static final qm1 $ENTRIES;
    private static final AccessibilitySettingsPipActivity$OpenResult[] $VALUES;
    public static final AccessibilitySettingsPipActivity$OpenResult DEFERRED;
    public static final AccessibilitySettingsPipActivity$OpenResult DISMISSED;
    public static final AccessibilitySettingsPipActivity$OpenResult FAILED;
    public static final AccessibilitySettingsPipActivity$OpenResult LAUNCHED;

    private static final AccessibilitySettingsPipActivity$OpenResult[] $values() {
        return v0;
    }

    static <clinit>() {
        new AccessibilitySettingsPipActivity$OpenResult("LAUNCHED", 0);
        LAUNCHED = new AccessibilitySettingsPipActivity$OpenResult(..);
        new AccessibilitySettingsPipActivity$OpenResult("DEFERRED", 1);
        DEFERRED = new AccessibilitySettingsPipActivity$OpenResult(..);
        new AccessibilitySettingsPipActivity$OpenResult("DISMISSED", 2);
        DISMISSED = new AccessibilitySettingsPipActivity$OpenResult(..);
        new AccessibilitySettingsPipActivity$OpenResult("FAILED", 3);
        FAILED = new AccessibilitySettingsPipActivity$OpenResult(..);
        AccessibilitySettingsPipActivity$OpenResult.$values();
        $VALUES = AccessibilitySettingsPipActivity$OpenResult.$values(..);
        a.a(AccessibilitySettingsPipActivity$OpenResult.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private AccessibilitySettingsPipActivity$OpenResult(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return AccessibilitySettingsPipActivity$OpenResult.$ENTRIES;
    }

    public static AccessibilitySettingsPipActivity$OpenResult valueOf(String p0) {
        Enum.valueOf(AccessibilitySettingsPipActivity$OpenResult.class, p0);
        return Enum.valueOf(..);
    }

    public static AccessibilitySettingsPipActivity$OpenResult[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$PipContentMode
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity$PipContentMode extends Enum {
    private static final qm1 $ENTRIES;
    private static final AccessibilitySettingsPipActivity$PipContentMode[] $VALUES;
    public static final AccessibilitySettingsPipActivity$PipContentMode COMPOSABLE;
    public static final AccessibilitySettingsPipActivity$PipContentMode GHOST_GUIDE;
    public static final AccessibilitySettingsPipActivity$PipContentMode VIDEO;

    private static final AccessibilitySettingsPipActivity$PipContentMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new AccessibilitySettingsPipActivity$PipContentMode("VIDEO", 0);
        VIDEO = new AccessibilitySettingsPipActivity$PipContentMode(..);
        new AccessibilitySettingsPipActivity$PipContentMode("COMPOSABLE", 1);
        COMPOSABLE = new AccessibilitySettingsPipActivity$PipContentMode(..);
        new AccessibilitySettingsPipActivity$PipContentMode("GHOST_GUIDE", 2);
        GHOST_GUIDE = new AccessibilitySettingsPipActivity$PipContentMode(..);
        AccessibilitySettingsPipActivity$PipContentMode.$values();
        $VALUES = AccessibilitySettingsPipActivity$PipContentMode.$values(..);
        a.a(AccessibilitySettingsPipActivity$PipContentMode.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private AccessibilitySettingsPipActivity$PipContentMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return AccessibilitySettingsPipActivity$PipContentMode.$ENTRIES;
    }

    public static AccessibilitySettingsPipActivity$PipContentMode valueOf(String p0) {
        Enum.valueOf(AccessibilitySettingsPipActivity$PipContentMode.class, p0);
        return Enum.valueOf(..);
    }

    public static AccessibilitySettingsPipActivity$PipContentMode[] values() {
        Object.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1 extends ContentObserver {
    final AccessibilitySettingsPipActivity this$0;

    public AccessibilitySettingsPipActivity$accessibilitySettingsObserver$1(AccessibilitySettingsPipActivity p0, Handler p1) {
        this$0 = p0;
        new ContentObserver(p1);
        return;
    }

    public void onChange(boolean p0) {
        ContentObserver.onChange(p0);
        AccessibilitySettingsPipActivity.access$dismissIfAccessibilityEnabled(this$0, "settings-observer");
        if (if-eqz(AccessibilitySettingsPipActivity.access$dismissIfAccessibilityEnabled(..))) goto L_e;
      L_e:
        AccessibilitySettingsPipActivity.access$getContentMode$p(this$0);
        if (if-ne(AccessibilitySettingsPipActivity.access$getContentMode$p(..), AccessibilitySettingsPipActivity$PipContentMode.GHOST_GUIDE)) goto L_38;
        AccessibilitySettingsPipActivity.access$getMainHandler$p(this$0);
        AccessibilitySettingsPipActivity.access$getGhostBoundRecheck$p(this$0);
        Handler.removeCallbacks(AccessibilitySettingsPipActivity.access$getGhostBoundRecheck$p(..));
        AccessibilitySettingsPipActivity.access$getMainHandler$p(this$0);
        AccessibilitySettingsPipActivity.access$getGhostBoundRecheck$p(this$0);
        Handler.postDelayed(AccessibilitySettingsPipActivity.access$getGhostBoundRecheck$p(..), 1500L, v1);
      L_38:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$firstFrameListener$1
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity$firstFrameListener$1 {
    final AccessibilitySettingsPipActivity this$0;

    public AccessibilitySettingsPipActivity$firstFrameListener$1(AccessibilitySettingsPipActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onAudioAttributesChanged(js p0) {
        return;
    }

    public void onAudioSessionIdChanged(int p0) {
        return;
    }

    public void onAvailableCommandsChanged(qm4 p0) {
        return;
    }

    public void onCues(List p0) {
        return;
    }

    public void onCues(kx0 p0) {
        return;
    }

    public void onDeviceInfoChanged(rb1 p0) {
        return;
    }

    public void onDeviceVolumeChanged(int p0, boolean p1) {
        return;
    }

    public void onEvents(um4 p0, rm4 p1) {
        return;
    }

    public void onIsLoadingChanged(boolean p0) {
        return;
    }

    public void onIsPlayingChanged(boolean p0) {
        return;
    }

    public void onLoadingChanged(boolean p0) {
        return;
    }

    public void onMaxSeekToPreviousPositionChanged(long p0) {
        return;
    }

    public void onMediaItemTransition(bp3 p0, int p1) {
        return;
    }

    public void onMediaMetadataChanged(fp3 p0) {
        return;
    }

    public void onMetadata(et3 p0) {
        return;
    }

    public void onPlayWhenReadyChanged(boolean p0, int p1) {
        return;
    }

    public void onPlaybackParametersChanged(pm4 p0) {
        return;
    }

    public void onPlaybackStateChanged(int p0) {
        return;
    }

    public void onPlaybackSuppressionReasonChanged(int p0) {
        return;
    }

    public void onPlayerError(PlaybackException p0) {
        return;
    }

    public void onPlayerErrorChanged(PlaybackException p0) {
        return;
    }

    public void onPlayerStateChanged(boolean p0, int p1) {
        return;
    }

    public void onPlaylistMetadataChanged(fp3 p0) {
        return;
    }

    public void onPositionDiscontinuity(int p0) {
        return;
    }

    public void onPositionDiscontinuity(tm4 p0, tm4 p1, int p2) {
        return;
    }

    public void onRenderedFirstFrame() {
        AccessibilitySettingsPipActivity.access$onFirstFrameRendered(this$0);
        return;
    }

    public void onRepeatModeChanged(int p0) {
        return;
    }

    public void onSeekBackIncrementChanged(long p0) {
        return;
    }

    public void onSeekForwardIncrementChanged(long p0) {
        return;
    }

    public void onShuffleModeEnabledChanged(boolean p0) {
        return;
    }

    public void onSkipSilenceEnabledChanged(boolean p0) {
        return;
    }

    public void onSurfaceSizeChanged(int p0, int p1) {
        return;
    }

    public void onTimelineChanged(j96 p0, int p1) {
        return;
    }

    public void onTrackSelectionParametersChanged(wb6 p0) {
        return;
    }

    public void onTracksChanged(bc6 p0) {
        return;
    }

    public void onVideoSizeChanged(jo6 p0) {
        return;
    }

    public void onVolumeChanged(float p0) {
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$installBackHandler$1
// ============================================================
package com.wispr.flowapp.activity;

public final class AccessibilitySettingsPipActivity$installBackHandler$1 extends q64 {
    final AccessibilitySettingsPipActivity this$0;

    public AccessibilitySettingsPipActivity$installBackHandler$1(AccessibilitySettingsPipActivity p0) {
        this$0 = p0;
        new q64(1);
        return;
    }

    public void handleOnBackPressed() {
        AccessibilitySettingsPipActivity.access$isPipSupported(this$0);
        if (if-eqz(AccessibilitySettingsPipActivity.access$isPipSupported(..))) goto L_42;
        AccessibilitySettingsPipActivity.access$isCurrentlyInPip(this$0);
        if (if-nez(AccessibilitySettingsPipActivity.access$isCurrentlyInPip(..))) goto L_42;
        this$0.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_42;
        AccessibilitySettingsPipActivity.access$buildAccessibilityPipParams(this$0);
        this$0.enterPictureInPictureMode(AccessibilitySettingsPipActivity.access$buildAccessibilityPipParams(..));
        Boolean.valueOf(Activity.enterPictureInPictureMode(..));
        b.a(Boolean.valueOf(..));
      L_32:
        if (if-eqz(Result.e)) goto L_39;
      L_39:
        Boolean.FALSE.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_42;
        return;
      L_42:
        q64.setEnabled(0);
        this$0.getOnBackPressedDispatcher();
        c.a();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1
// ============================================================
package com.wispr.flowapp.activity;

final class AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1 extends FunctionReferenceImpl {
    public AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1(Object p0) {
        new FunctionReference(1, p0, AccessibilitySettingsPipActivity.class, "onVideoPlayerBound", "onVideoPlayerBound(Landroidx/media3/exoplayer/ExoPlayer;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        AccessibilitySettingsPipActivity$onVideoPlayerBoundCallback$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(pp1 p0) {
        p0.getClass();
        AccessibilitySettingsPipActivity.access$onVideoPlayerBound(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1
// ============================================================
package com.wispr.flowapp.activity;

final class AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1 extends FunctionReferenceImpl {
    public AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1(Object p0) {
        new FunctionReference(0, p0, AccessibilitySettingsPipActivity.class, "onVideoPlayerReleased", "onVideoPlayerReleased()V", 0);
        return;
    }

    public Object invoke() {
        AccessibilitySettingsPipActivity$onVideoPlayerReleasedCallback$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        AccessibilitySettingsPipActivity.access$onVideoPlayerReleased(receiver);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_AccessibilitySettingsPipActivity$1
// ============================================================
package com.wispr.flowapp.activity;

class Hilt_AccessibilitySettingsPipActivity$1 {
    final Hilt_AccessibilitySettingsPipActivity this$0;

    public Hilt_AccessibilitySettingsPipActivity$1(Hilt_AccessibilitySettingsPipActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onContextAvailable(Context p0) {
        this$0.inject();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_MainActivity$1
// ============================================================
package com.wispr.flowapp.activity;

class Hilt_MainActivity$1 {
    final Hilt_MainActivity this$0;

    public Hilt_MainActivity$1(Hilt_MainActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onContextAvailable(Context p0) {
        this$0.inject();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_PromptActivity$1
// ============================================================
package com.wispr.flowapp.activity;

class Hilt_PromptActivity$1 {
    final Hilt_PromptActivity this$0;

    public Hilt_PromptActivity$1(Hilt_PromptActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onContextAvailable(Context p0) {
        this$0.inject();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.Hilt_WordLimitSheetActivity$1
// ============================================================
package com.wispr.flowapp.activity;

class Hilt_WordLimitSheetActivity$1 {
    final Hilt_WordLimitSheetActivity this$0;

    public Hilt_WordLimitSheetActivity$1(Hilt_WordLimitSheetActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onContextAvailable(Context p0) {
        this$0.inject();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.MainActivity$Companion
// ============================================================
package com.wispr.flowapp.activity;

final class MainActivity$Companion {
    private MainActivity$Companion() {
        new Object();
        return;
    }

    public MainActivity$Companion(DefaultConstructorMarker p0) {
        new MainActivity$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PipAccessibilityDelayGate$Companion
// ============================================================
package com.wispr.flowapp.activity;

public final class PipAccessibilityDelayGate$Companion {
    private PipAccessibilityDelayGate$Companion() {
        new Object();
        return;
    }

    public PipAccessibilityDelayGate$Companion(DefaultConstructorMarker p0) {
        new PipAccessibilityDelayGate$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules$BindsModule
// ============================================================
package com.wispr.flowapp.activity;

public abstract class PromptViewModel_HiltModules$BindsModule {
    private PromptViewModel_HiltModules$BindsModule() {
        new Object();
        return;
    }

    public abstract dp6 binds(PromptViewModel p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules$KeyModule
// ============================================================
package com.wispr.flowapp.activity;

public final class PromptViewModel_HiltModules$KeyModule {
    private PromptViewModel_HiltModules$KeyModule() {
        new Object();
        return;
    }

    public static boolean provide() {
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.PromptViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder
// ============================================================
package com.wispr.flowapp.activity;

final class PromptViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder {
    static final PromptViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE;

    static <clinit>() {
        new PromptViewModel_HiltModules_KeyModule_ProvideFactory();
        INSTANCE = new PromptViewModel_HiltModules_KeyModule_ProvideFactory(..);
        return;
    }

    private PromptViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1
// ============================================================
package com.wispr.flowapp.activity;

final class WordLimitSheetActivity$onCreate$1 extends SuspendLambda {
    int label;
    final WordLimitSheetActivity this$0;

    public WordLimitSheetActivity$onCreate$1(WordLimitSheetActivity p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitSheetActivity$onCreate$1(this$0, p1);
        return new WordLimitSheetActivity$onCreate$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitSheetActivity$onCreate$1.invoke(p0, p1);
        return WordLimitSheetActivity$onCreate$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitSheetActivity$onCreate$1.create(p0, p1);
        WordLimitSheetActivity$onCreate$1.invokeSuspend(Unit.a);
        return WordLimitSheetActivity$onCreate$1.invokeSuspend(..);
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
        new WordLimitSheetActivity$onCreate$1$1(this$0, 0);
        label = 1;
        u.a(this$0, Lifecycle$State.v, new WordLimitSheetActivity$onCreate$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(u.a(..), CoroutineSingletons.d)) goto L_29;
        return CoroutineSingletons.d;
      L_29:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1
// ============================================================
package com.wispr.flowapp.activity;

final class WordLimitSheetActivity$onCreate$1$1 extends SuspendLambda {
    int label;
    final WordLimitSheetActivity this$0;

    public WordLimitSheetActivity$onCreate$1$1(WordLimitSheetActivity p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WordLimitSheetActivity$onCreate$1$1(this$0, p1);
        return new WordLimitSheetActivity$onCreate$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WordLimitSheetActivity$onCreate$1$1.invoke(p0, p1);
        return WordLimitSheetActivity$onCreate$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WordLimitSheetActivity$onCreate$1$1.create(p0, p1);
        WordLimitSheetActivity$onCreate$1$1.invokeSuspend(Unit.a);
        return WordLimitSheetActivity$onCreate$1$1.invokeSuspend(..);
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
        WordLimitSheetActivity.access$getArgs$p(this$0);
        FlowKt.r(WordLimitSheetActivity.access$getArgs$p(..));
        new WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1(0, this$0);
        FlowKt.I(FlowKt.r(..), new WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1(..));
        new WordLimitSheetActivity$onCreate$1$1$2(this$0);
        label = 1;
        FlowKt.I(..).collect(new WordLimitSheetActivity$onCreate$1$1$2(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(ChannelFlowOperator.collect(..), CoroutineSingletons.d)) goto L_3c;
        return CoroutineSingletons.d;
      L_3c:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1$2
// ============================================================
package com.wispr.flowapp.activity;

final class WordLimitSheetActivity$onCreate$1$1$2 {
    final WordLimitSheetActivity this$0;

    public WordLimitSheetActivity$onCreate$1$1$2(WordLimitSheetActivity p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public Object emit(Object p0, nv0 p1) {
        WordLimitSheetActivity$onCreate$1$1$2.emit(p0, p1);
        return WordLimitSheetActivity$onCreate$1$1$2.emit(..);
    }

    public final Object emit(Unit p0, nv0 p1) {
        this$0.finishWithoutAnimation();
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda {
    private Object L$0;
    Object L$1;
    int label;
    final WordLimitSheetActivity this$0;

    public WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1(nv0 p0, WordLimitSheetActivity p1) {
        this$0 = p1;
        new SuspendLambda(3, p0);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1.invoke(p0, p1, p2);
        return WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1.invoke(..);
    }

    public final Object invoke(FlowCollector p0, Object p1, nv0 p2) {
        new WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1(p2, this$0);
        L$0 = p0;
        L$1 = p1;
        WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.a);
        return WordLimitSheetActivity$onCreate$1$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_18;
        if (if-ne(label, 1)) goto L_12;
        b.b(p0);
      L_12:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(p0);
        WordLimitSheetActivity.access$getViewModel(this$0);
        L$1.getKind();
        WordLimitSheetViewModel.dismissWhenStale(WordLimitSheetLaunch$Args.getKind(..));
        L$0 = 0;
        L$1 = 0;
        label = 1;
        FlowKt.p(L$0, WordLimitSheetViewModel.dismissWhenStale(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(FlowKt.p(..), CoroutineSingletons.d)) goto L_3e;
        return CoroutineSingletons.d;
      L_3e:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetLaunch$Args
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetLaunch$Args {
    public static final int $stable;
    private final WordLimitSheetKind kind;
    private final int words;

    public WordLimitSheetLaunch$Args(WordLimitSheetKind p0, int p1) {
        p0.getClass();
        new Object();
        kind = p0;
        words = p1;
        return;
    }

    public static WordLimitSheetLaunch$Args copy$default(WordLimitSheetLaunch$Args p0, WordLimitSheetKind p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(kind, words);
        return WordLimitSheetLaunch$Args.copy(..);
    }

    public final WordLimitSheetKind component1() {
        return kind;
    }

    public final int component2() {
        return words;
    }

    public final WordLimitSheetLaunch$Args copy(WordLimitSheetKind p0, int p1) {
        p0.getClass();
        new WordLimitSheetLaunch$Args(p0, p1);
        return new WordLimitSheetLaunch$Args(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(kind, kind)) goto L_13;
        return 0;
      L_13:
        if (if-eq(words, words)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public final WordLimitSheetKind getKind() {
        return kind;
    }

    public final int getWords() {
        return words;
    }

    public int hashCode() {
        kind.hashCode();
        Integer.hashCode(words);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Args(kind=");
        new StringBuilder(..).append(kind);
        new StringBuilder(..).append(", words=");
        new StringBuilder(..).append(words);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1 {
    final WordLimitSheetKind $kind$inlined;
    final Flow $this_unsafeTransform$inlined;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1(Flow p0, WordLimitSheetKind p1) {
        $this_unsafeTransform$inlined = p0;
        $kind$inlined = p1;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3a;
        if (if-ne(label, 1)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2(p0, $kind$inlined);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        label = 1;
        $this_unsafeTransform$inlined.collect(new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2(..), new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1(..));
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_55;
        return CoroutineSingletons.d;
      L_55:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1 this$0;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$1(WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.collect(0, this);
        return WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1.collect(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2 {
    final WordLimitSheetKind $kind$inlined;
    final FlowCollector $this_unsafeFlow;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2(FlowCollector p0, WordLimitSheetKind p1) {
        $this_unsafeFlow = p0;
        $kind$inlined = p1;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        $kind$inlined.stillApplies(p0);
        if (if-nez(WordLimitSheetKind.stillApplies(..))) goto L_57;
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        label = 1;
        $this_unsafeFlow.emit(p0, new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_57;
        return CoroutineSingletons.d;
      L_57:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2 this$0;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2$1(WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$1$2.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2 {
    final Flow $this_unsafeTransform$inlined;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2(Flow p0) {
        $this_unsafeTransform$inlined = p0;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3a;
        if (if-ne(label, 1)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2(p0);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        label = 1;
        $this_unsafeTransform$inlined.collect(new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2(..), new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1(..));
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_53;
        return CoroutineSingletons.d;
      L_53:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2 this$0;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$1(WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.collect(0, this);
        return WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2.collect(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2 {
    final FlowCollector $this_unsafeFlow;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2(FlowCollector p0) {
        $this_unsafeFlow = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        p0.isActive();
        if (if-eqz(DictationStatus.isActive(..))) goto L_55;
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        label = 1;
        $this_unsafeFlow.emit(p0, new WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_55;
        return CoroutineSingletons.d;
      L_55:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2 this$0;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2$1(WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return WordLimitSheetViewModel$dismissWhenStale$$inlined$filter$2$2.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1 {
    final Flow $this_unsafeTransform$inlined;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1(Flow p0) {
        $this_unsafeTransform$inlined = p0;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_3a;
        if (if-ne(label, 1)) goto L_34;
        b.b(result);
      L_34:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3a:
        b.b(result);
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2(p0);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        label = 1;
        $this_unsafeTransform$inlined.collect(new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2(..), new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1(..));
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_53;
        return CoroutineSingletons.d;
      L_53:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1 this$0;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$1(WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.collect(0, this);
        return WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1.collect(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2 {
    final FlowCollector $this_unsafeFlow;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2(FlowCollector p0) {
        $this_unsafeFlow = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(p0)) goto L_13;
        if (if-eqz(v2)) goto L_13;
        label = label;
      L_13:
        new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        label = 1;
        $this_unsafeFlow.emit(Unit.a, new WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_4e;
        return CoroutineSingletons.d;
      L_4e:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;
    final WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2 this$0;

    public WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2$1(WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return WordLimitSheetViewModel$dismissWhenStale$$inlined$map$1$2.emit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules$BindsModule
// ============================================================
package com.wispr.flowapp.activity;

public abstract class WordLimitSheetViewModel_HiltModules$BindsModule {
    private WordLimitSheetViewModel_HiltModules$BindsModule() {
        new Object();
        return;
    }

    public abstract dp6 binds(WordLimitSheetViewModel p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules$KeyModule
// ============================================================
package com.wispr.flowapp.activity;

public final class WordLimitSheetViewModel_HiltModules$KeyModule {
    private WordLimitSheetViewModel_HiltModules$KeyModule() {
        new Object();
        return;
    }

    public static boolean provide() {
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.activity.WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder
// ============================================================
package com.wispr.flowapp.activity;

final class WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder {
    static final WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE;

    static <clinit>() {
        new WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory();
        INSTANCE = new WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory(..);
        return;
    }

    private WordLimitSheetViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder() {
        new Object();
        return;
    }

}

