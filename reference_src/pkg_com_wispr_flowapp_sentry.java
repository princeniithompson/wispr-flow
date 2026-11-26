// Package bundle: com.wispr.flowapp.sentry (141 classes)

// ============================================================
// CLASS: com.wispr.flowapp.sentry.AccessibilityGhostMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class AccessibilityGhostMetrics {
    public static final int $stable = 0;
    public static final AccessibilityGhostMetrics INSTANCE = null;
    private static final String METRIC_EPISODE = "android.accessibility.ghost_episode";
    private static final String METRIC_RECOVERY_MS = "android.accessibility.ghost_recovery_ms";
    private static final String MSG_EPISODE = "accessibility_ghost_episode";
    private static final String TAG = "AccessibilityGhostMetrics";
    private static final TelemetryStormCap logStormCap;

    static <clinit>() {
        new AccessibilityGhostMetrics();
        INSTANCE = new AccessibilityGhostMetrics(..);
        new TelemetryStormCap(60000L, v3, 20, 0, 4, 0);
        logStormCap = new TelemetryStormCap(..);
        return;
    }

    private AccessibilityGhostMetrics() {
        new Object();
        return;
    }

    private final void safeEmit(String p0, Function0 p1) {
        p1.invoke();
        return;
        Throwable.getMessage();
        sx2.p("ghost telemetry emit failed (", p0, "): ", Throwable.getMessage(..));
        FlowLoggerKt.loge("AccessibilityGhostMetrics", sx2.p(..), this);
        return;
    }

    public final Map buildEpisodeTags(GhostEpisodeTags p0, SessionInfo p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new MapBuilder();
        p1.getAppVersion();
        p1.isInternalUser();
        SentryStandardTagsKt.putSharedIdentityTags(new MapBuilder(..), p2, p3, SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        p0.getPhase();
        GhostEpisodeTags.getPhase(..).getTag();
        new MapBuilder(..).put("phase", GhostEpisodePhase.getTag(..));
        p0.getGhostKind();
        new MapBuilder(..).put("ghost_kind", GhostEpisodeTags.getGhostKind(..));
        p0.getProbe();
        new MapBuilder(..).put("probe", GhostEpisodeTags.getProbe(..));
        p0.getAttachResult();
        new MapBuilder(..).put("attach_result", GhostEpisodeTags.getAttachResult(..));
        p0.getRecoveryPath();
        new MapBuilder(..).put("recovery_path", GhostEpisodeTags.getRecoveryPath(..));
        p0.getVariant();
        new MapBuilder(..).put("variant", GhostEpisodeTags.getVariant(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildLogAttributes(GhostEpisodeTags p0, String p1, long p2, SessionInfo p3, String p4, String p5) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new MapBuilder();
        p3.getAnonymizedUserId();
        if (if-eqz(SessionInfo.getAnonymizedUserId(..))) goto L_22;
        new MapBuilder(..).put("user_id", SessionInfo.getAnonymizedUserId(..));
      L_22:
        AccessibilityGhostMetrics.INSTANCE.buildEpisodeTags(p0, p3, p4, p5);
        new MapBuilder(..).putAll(AccessibilityGhostMetrics.buildEpisodeTags(..));
        new MapBuilder(..).put("loss_id", p1);
        if (if-gez(p3)) goto L_37;
      L_37:
        String.valueOf(0L, v6);
        new MapBuilder(..).put("duration_ms", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildRecoveryTags(GhostEpisodeTags p0, SessionInfo p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new MapBuilder();
        p1.getAppVersion();
        p1.isInternalUser();
        SentryStandardTagsKt.putSharedIdentityTags(new MapBuilder(..), p2, p3, SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        p0.getGhostKind();
        new MapBuilder(..).put("ghost_kind", GhostEpisodeTags.getGhostKind(..));
        p0.getRecoveryPath();
        new MapBuilder(..).put("recovery_path", GhostEpisodeTags.getRecoveryPath(..));
        p0.getVariant();
        new MapBuilder(..).put("variant", GhostEpisodeTags.getVariant(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emitEpisode(GhostEpisodeTags p0, SessionInfo p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        AccessibilityGhostMetrics.INSTANCE.buildEpisodeTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.accessibility.ghost_episode", AccessibilityGhostMetrics.buildEpisodeTags(..));
        return;
        Throwable.getMessage();
        db0.x("ghost telemetry emit failed (android.accessibility.ghost_episode): ", Throwable.getMessage(..), "AccessibilityGhostMetrics", "android.accessibility.ghost_episode");
        return;
    }

    public final void emitEpisodeLog(GhostEpisodeTags p0, String p1, long p2, SessionInfo p3, String p4, String p5) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        TelemetryStormCap.admit();
        if (if-eqz(TelemetryStormCap.admit(..))) goto L_4c;
        p0.getPhase();
        GhostEpisodeTags.getPhase(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_39;
        if (if-eq(Enum.ordinal(..), 2)) goto L_39;
        if (if-eq(Enum.ordinal(..), 3)) goto L_36;
        if (if-ne(Enum.ordinal(..), 4)) goto L_30;
      L_30:
        new RuntimeException();
        throw new RuntimeException(..);
      L_36:
      L_39:
      L_3b:
        AccessibilityGhostMetrics.INSTANCE.buildLogAttributes(p0, p1, p2, v4, p3, p4, p5);
        SentryStandardTagsKt.emitSentryLog(SentryLogLevel.WARN, "accessibility_ghost_episode", AccessibilityGhostMetrics.buildLogAttributes(..));
      L_4c:
        return;
        AccessibilityGhostMetrics.INSTANCE.getMessage();
        db0.x("ghost telemetry emit failed (accessibility_ghost_episode): ", Throwable.getMessage(..), "AccessibilityGhostMetrics", AccessibilityGhostMetrics.INSTANCE);
        return;
    }

    public final void emitRecoveryMs(long p0, GhostEpisodeTags p1, SessionInfo p2, String p3, String p4) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        if (if-gez(v2)) goto L_15;
      L_15:
        AccessibilityGhostMetrics.INSTANCE.buildRecoveryTags(p1, p2, p3, p4);
        SentryStandardTagsKt.emitSentryDistribution("android.accessibility.ghost_recovery_ms", 0L, v5, AccessibilityGhostMetrics.buildRecoveryTags(..));
        return;
        Throwable.getMessage();
        db0.x("ghost telemetry emit failed (android.accessibility.ghost_recovery_ms): ", Throwable.getMessage(..), "AccessibilityGhostMetrics", "android.accessibility.ghost_recovery_ms");
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AccessibilityServiceLifecycleDiagnostics
// ============================================================
package com.wispr.flowapp.sentry;

public final class AccessibilityServiceLifecycleDiagnostics {
    public static final int $stable = 0;
    public static final AccessibilityServiceLifecycleDiagnostics INSTANCE = null;
    public static final long SELF_KILL_WINDOW_MS = 30000L;
    public static final String SENTRY_FINGERPRINT_PREFIX = "accessibility-process-terminated";

    static <clinit>() {
        new AccessibilityServiceLifecycleDiagnostics();
        INSTANCE = new AccessibilityServiceLifecycleDiagnostics(..);
        return;
    }

    private AccessibilityServiceLifecycleDiagnostics() {
        new Object();
        return;
    }

    public static boolean isSelfKill$default(AccessibilityServiceLifecycleDiagnostics p0, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot p1, List p2, long p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        p0.isSelfKill(p1, p2, 30000L, v4);
        return AccessibilityServiceLifecycleDiagnostics.isSelfKill(..);
    }

    public static AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot latestAccessibilityExit$default(AccessibilityServiceLifecycleDiagnostics p0, List p1, List p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.latestAccessibilityExit(p1, EmptyList.d);
        return AccessibilityServiceLifecycleDiagnostics.latestAccessibilityExit(..);
    }

    public static List selectReportableExits$default(AccessibilityServiceLifecycleDiagnostics p0, List p1, long p2, List p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        p0.selectReportableExits(p1, p2, v3, EmptyList.d);
        return AccessibilityServiceLifecycleDiagnostics.selectReportableExits(..);
    }

    public final AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination buildUnexpectedTermination(long p0, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot p1, long p2) {
        p1.getClass();
        p1.getTimestamp();
        AccessibilityServiceLifecycleDiagnostics.computeDurationMs(p0, v5, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getTimestamp(..), v2);
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics.computeDurationMs(..))) goto L_49;
        Long.longValue();
        p1.getTimestamp();
        p1.getTimestamp();
        if (if-gez(v12)) goto L_28;
      L_28:
      L_29:
        p1.getReason();
        p1.getReason();
        AccessibilityServiceLifecycleDiagnostics.reasonName(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getReason(..));
        p1.getImportance();
        p1.getDescription();
        p1.getPssKb();
        p1.getRssKb();
        new AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(p0, v5, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getTimestamp(..), v7, Long.longValue(..), v9, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getTimestamp(..), v11, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getReason(..), AccessibilityServiceLifecycleDiagnostics.reasonName(..), AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getImportance(..), AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getDescription(..), AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getPssKb(..), v17, AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getRssKb(..));
        return new AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(..);
      L_49:
        return 0;
    }

    public final Long computeDurationMs(long p0, long p1) {
        if (if-gtz(this)) goto L_8;
        return 0;
      L_8:
        if (if-gez(this)) goto L_d;
        return 0;
      L_d:
        Long.valueOf(p1, v6);
        return Long.valueOf(..);
    }

    public final SentryLevel eventLevelForUnexpectedTermination(int p0) {
        if (if-eq(p0, 4)) goto L_f;
        if (if-eq(p0, 5)) goto L_f;
        if (if-eq(p0, 6)) goto L_f;
        if (if-eq(p0, 7)) goto L_f;
        return SentryLevel.WARNING;
      L_f:
        return SentryLevel.ERROR;
    }

    public final boolean isAccessibilityProcessExit(String p0) {
        if (if-eqz(p0)) goto L_d;
        d.m(p0, ":accessibility", 0);
        if (if-ne(d.m(..), 1)) goto L_d;
        return 1;
      L_d:
        return 0;
    }

    public final boolean isExpectedExitReason(int p0) {
        if (if-eq(p0, 1)) goto L_13;
        if (if-eq(p0, 8)) goto L_13;
        if (if-eq(p0, 10)) goto L_13;
        if (if-eq(p0, 11)) goto L_13;
      L_13:
        return 0;
    }

    public final boolean isSelfKill(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot p0, List p1, long p2) {
        p0.getClass();
        p1.getClass();
        p0.getPid();
        if (if-lez(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getPid(..))) goto L_61;
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_14;
      L_14:
        p0.getReason();
        if (if-eq(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getReason(..), 2)) goto L_25;
        p0.getReason();
        if (if-ne(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getReason(..), 13)) goto L_24;
      L_24:
        return 0;
      L_25:
        p1.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_2c;
        return 0;
      L_2c:
        p1.iterator();
      L_30:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_61;
        Iterable.iterator(..).next();
        Iterator.next(..).getPid();
        p0.getPid();
        if (if-ne(SelfKillRecord.getPid(..), AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getPid(..))) goto L_30;
        p0.getTimestamp();
        Iterator.next(..).getRecordedAtMs();
        if (if-ltz(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getTimestamp(..))) goto L_30;
        p0.getTimestamp();
        Iterator.next(..).getRecordedAtMs();
        if (if-gtz(Iterator.next(..))) goto L_30;
        return 1;
      L_61:
        return 0;
    }

    public final boolean isSentryReportable(int p0, int p1) {
        AccessibilityServiceLifecycleDiagnostics.isSentryReportableReason(p0);
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics.isSentryReportableReason(..))) goto L_e;
        AccessibilityServiceLifecycleDiagnostics.wasServing(p1);
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics.wasServing(..))) goto L_e;
        return 1;
      L_e:
        return 0;
    }

    public final boolean isSentryReportableReason(int p0) {
        if (if-eq(p0, 13)) goto L_6;
        return 1;
      L_6:
        return 0;
    }

    public final AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot latestAccessibilityExit(List p0, List p1) {
        p0.getClass();
        p1.getClass();
        new ArrayList();
        p0.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3a;
        Iterable.iterator(..).next();
        Iterator.next(..).getProcessName();
        AccessibilityServiceLifecycleDiagnostics.isAccessibilityProcessExit(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getProcessName(..));
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics.isAccessibilityProcessExit(..))) goto L_38;
        AccessibilityServiceLifecycleDiagnostics.isSelfKill$default(AccessibilityServiceLifecycleDiagnostics.INSTANCE, Iterator.next(..), p1, 0L, v5, 4, 0);
        if (if-nez(AccessibilityServiceLifecycleDiagnostics.isSelfKill$default(..))) goto L_36;
        new ArrayList(..).add(Iterator.next(..));
      L_36:
      L_38:
      L_3a:
        new ArrayList(..).iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_46;
      L_46:
        0.next();
        0.hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_52;
      L_50:
      L_52:
        Iterator.next(..).getTimestamp();
      L_59:
        Iterator.next(..).next();
        Iterator.next(..).getTimestamp();
        if (if-gez(0L)) goto L_6a;
      L_6a:
        Iterator.next(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_59;
      L_71:
        return Iterator.next(..);
    }

    public final String reasonName(int p0) {
        xp5.j(p0, "UNKNOWN_");
        return xp5.j(..);
        return "PACKAGE_UPDATED";
        return "PACKAGE_STATE_CHANGE";
        return "FREEZER";
        return "OTHER";
        return "DEPENDENCY_DIED";
        return "USER_STOPPED";
        return "USER_REQUESTED";
        return "EXCESSIVE_RESOURCE_USAGE";
        return "PERMISSION_CHANGE";
        return "INITIALIZATION_FAILURE";
        return "ANR";
        return "CRASH_NATIVE";
        return "CRASH";
        return "LOW_MEMORY";
        return "SIGNALED";
        return "EXIT_SELF";
        return "UNKNOWN";
    }

    public final List selectReportableExits(List p0, long p1, List p2) {
        p0.getClass();
        p2.getClass();
        new ArrayList();
        p0.iterator();
      L_f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        Iterable.iterator(..).next();
        Iterator.next(..).getTimestamp();
        if (if-lez(v1)) goto L_4a;
        Iterator.next(..).getProcessName();
        AccessibilityServiceLifecycleDiagnostics.isAccessibilityProcessExit(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getProcessName(..));
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics.isAccessibilityProcessExit(..))) goto L_4a;
        Iterator.next(..).getReason();
        AccessibilityServiceLifecycleDiagnostics.isExpectedExitReason(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.getReason(..));
        if (if-nez(AccessibilityServiceLifecycleDiagnostics.isExpectedExitReason(..))) goto L_4a;
        AccessibilityServiceLifecycleDiagnostics.isSelfKill$default(AccessibilityServiceLifecycleDiagnostics.INSTANCE, Iterator.next(..), p2, 0L, v5, 4, 0);
        if (if-nez(AccessibilityServiceLifecycleDiagnostics.isSelfKill$default(..))) goto L_48;
        new ArrayList(..).add(Iterator.next(..));
      L_48:
      L_4a:
      L_4c:
        return new ArrayList(..);
    }

    public final List sentryFingerprint(String p0) {
        p0.getClass();
        b.j(Object.getClass(..));
        return b.j(..);
    }

    public final boolean wasServing(int p0) {
        if (if-lez(p0)) goto L_8;
        if (if-gt(p0, 230)) goto L_8;
        return 1;
      L_8:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AccessibilitySwitchOffMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class AccessibilitySwitchOffMetrics {
    public static final int $stable = 0;
    public static final AccessibilitySwitchOffMetrics INSTANCE = null;
    private static final String METRIC_SWITCH_OFF = "android.accessibility.switch_off";
    private static final String TAG = "AccessibilitySwitchOffMetrics";
    private static final String UNKNOWN = "unknown";

    static <clinit>() {
        new AccessibilitySwitchOffMetrics();
        INSTANCE = new AccessibilitySwitchOffMetrics(..);
        return;
    }

    private AccessibilitySwitchOffMetrics() {
        new Object();
        return;
    }

    public final void emitIfSwitchOff(Map p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_d;
        return;
      L_d:
        new Pair("device_manufacturer", p1);
        AnalyticsEvent$Property.getKey();
        AnalyticsEvent$Property.getKey();
        p0.get(AnalyticsEvent$Property.getKey(..));
        if (if-eqz(Map.get(..))) goto L_2e;
        Map.get(..).toString();
        if (if-nez(Object.toString(..))) goto L_2f;
      L_2e:
      L_2f:
        new Pair(AnalyticsEvent$Property.getKey(..), "unknown");
        AnalyticsEvent$Property.INSTALLER.getKey();
        AnalyticsEvent$Property.INSTALLER.getKey();
        p0.get(AnalyticsEvent$Property.getKey(..));
        if (if-eqz(Map.get(..))) goto L_4c;
        Map.get(..).toString();
        if (if-nez(Object.toString(..))) goto L_4b;
      L_4b:
      L_4c:
        new Pair(AnalyticsEvent$Property.getKey(..), Object.toString(..));
        c.f(Pair.<init>(..));
        SentryStandardTagsKt.emitSentryCount("android.accessibility.switch_off", c.f(..));
        return;
        "android.accessibility.switch_off".getMessage();
        db0.x("switch-off metric emit failed: ", Throwable.getMessage(..), "AccessibilitySwitchOffMetrics", "android.accessibility.switch_off");
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator
// ============================================================
package com.wispr.flowapp.sentry;

public final class AppLivenessCoordinator {
    public static final int $stable = 0;
    private static final DateTimeFormatter DAY_FORMAT = null;
    private static final long DEVICE_SNAPSHOT_REFRESH_MS = 3600000L;
    private static final String EMITTED_VIA_RESTART = "restart_reconcile";
    private static final String EMITTED_VIA_ROLLOVER = "rollover";
    private static final int EXIT_FETCH_COUNT = 10;
    private static final long FLUSH_THROTTLE_MS = 120000L;
    public static final AppLivenessCoordinator INSTANCE = null;
    private static final long LIVENESS_HEARTBEAT_MS = 300000L;
    private static final long LIVENESS_PERSIST_EVERY_N_TICKS = 2L;
    private static final int MAX_PENDING_DAYS = 3;
    private static final int MAX_PENDING_LIVENESS = 5;
    private static final long MIN_DOWNTIME_MS = 60000L;
    private static final String PREF_KEY_DAILY_OWNER = "pref_bubble_visibility_daily_owner";
    private static final String PREF_KEY_DAILY_STATE = "pref_bubble_visibility_daily_state";
    private static final String PREF_KEY_DEVICE_SNAPSHOT = "pref_bubble_visibility_device_snapshot";
    private static final String PREF_KEY_HEARTBEAT_INTERVAL = "pref_liveness_heartbeat_interval";
    private static final String PREF_KEY_LAST_ALIVE = "pref_liveness_last_alive";
    private static final String PREF_KEY_LAST_ALIVE_ELAPSED = "pref_liveness_last_alive_elapsed";
    private static final String PREF_KEY_PENDING_DAY = "pref_bubble_visibility_pending_days";
    private static final String PREF_KEY_PENDING_DAYS_DROPPED = "pref_bubble_visibility_pending_days_dropped";
    private static final String PREF_KEY_PENDING_LIVENESS = "pref_liveness_pending_sessions";
    private static final String PREF_KEY_SESSION_START = "pref_liveness_session_start";
    private static final String PREF_KEY_SESSION_START_ELAPSED = "pref_liveness_session_start_elapsed";
    private static final String TAG = "AppLivenessCoordinator";
    private static Context appContext;
    private static Function0 isServiceBound;
    private static final AtomicLong lastPersistElapsedMs;
    private static final AppLivenessCoordinator$lifecycleObserver$1 lifecycleObserver;
    private static final AtomicLong livenessTickCount;
    private static final AtomicReference pendingDayEmit;
    private static final AtomicReference pendingDowntime;
    private static final AtomicReference pendingLivenessSession;
    private static SharedPrefsManager prefs;
    private static Function0 resolveDailyVariant;
    private static final AtomicBoolean restored;
    private static final CoroutineScope scope;
    private static final AtomicBoolean started;
    private static final AtomicBoolean suspended;

    static <clinit>() {
        new AppLivenessCoordinator();
        INSTANCE = new AppLivenessCoordinator(..);
        SupervisorKt.b();
        DefaultIoScheduler.e.J0(1);
        e.c(SupervisorKt.b(..), DefaultIoScheduler.J0(..));
        CoroutineScopeKt.a(e.c(..));
        scope = CoroutineScopeKt.a(..);
        new AtomicBoolean(0);
        started = new AtomicBoolean(..);
        new AtomicBoolean(0);
        restored = new AtomicBoolean(..);
        new AtomicReference(0);
        pendingDowntime = new AtomicReference(..);
        new AtomicReference(EmptyList.d);
        pendingLivenessSession = new AtomicReference(..);
        new AtomicReference(EmptyList.d);
        pendingDayEmit = new AtomicReference(..);
        new AtomicLong(0L, v3);
        lastPersistElapsedMs = new AtomicLong(..);
        new AtomicLong(0L, v3);
        livenessTickCount = new AtomicLong(..);
        new AtomicBoolean(0);
        suspended = new AtomicBoolean(..);
        new u6(22);
        resolveDailyVariant = new u6(..);
        new u6(23);
        isServiceBound = new u6(..);
        new AppLivenessCoordinator$lifecycleObserver$1();
        lifecycleObserver = new AppLivenessCoordinator$lifecycleObserver$1(..);
        DateTimeFormatter.ISO_LOCAL_DATE.withZone(ZoneOffset.UTC);
        DAY_FORMAT = DateTimeFormatter.withZone(..);
        return;
    }

    private AppLivenessCoordinator() {
        new Object();
        return;
    }

    public static boolean a() {
        AppLivenessCoordinator.isServiceBound$lambda$0();
        return AppLivenessCoordinator.isServiceBound$lambda$0(..);
    }

    public static final String access$currentUserId(AppLivenessCoordinator p0) {
        p0.currentUserId();
        return AppLivenessCoordinator.currentUserId(..);
    }

    public static final Object access$drainPendingEmits-d1pmJ48(AppLivenessCoordinator p0) {
        p0.drainPendingEmits-d1pmJ48();
        return AppLivenessCoordinator.drainPendingEmits-d1pmJ48(..);
    }

    public static final Function0 access$getResolveDailyVariant$p() {
        return AppLivenessCoordinator.resolveDailyVariant;
    }

    public static final CoroutineScope access$getScope$p() {
        return AppLivenessCoordinator.scope;
    }

    public static final AtomicBoolean access$getSuspended$p() {
        return AppLivenessCoordinator.suspended;
    }

    public static final boolean access$maybeRollOver(AppLivenessCoordinator p0) {
        p0.maybeRollOver();
        return AppLivenessCoordinator.maybeRollOver(..);
    }

    public static final Object access$onLivenessTick-d1pmJ48(AppLivenessCoordinator p0) {
        p0.onLivenessTick-d1pmJ48();
        return AppLivenessCoordinator.onLivenessTick-d1pmJ48(..);
    }

    public static final Object access$persist-d1pmJ48(AppLivenessCoordinator p0) {
        p0.persist-d1pmJ48();
        return AppLivenessCoordinator.persist-d1pmJ48(..);
    }

    public static final Object access$reconcileOnStart-d1pmJ48(AppLivenessCoordinator p0) {
        p0.reconcileOnStart-d1pmJ48();
        return AppLivenessCoordinator.reconcileOnStart-d1pmJ48(..);
    }

    public static final void access$sampleBound(AppLivenessCoordinator p0) {
        p0.sampleBound();
        return;
    }

    public static String b() {
        AppLivenessCoordinator.resolveDailyVariant$lambda$0();
        return AppLivenessCoordinator.resolveDailyVariant$lambda$0(..);
    }

    private final List capPendingDays(List p0) {
        p0.size();
        if (if-gez(List.size(..))) goto L_9;
      L_9:
        if (if-lez(0)) goto L_30;
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_2c;
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_28;
        AppLivenessCoordinator.prefs.getLong("pref_bubble_visibility_pending_days_dropped", 0L, v4);
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_pending_days_dropped", 0L, v4, 0, 4, 0);
      L_28:
        Intrinsics.i(0L);
        throw "pref_bubble_visibility_pending_days_dropped";
      L_2c:
        Intrinsics.i(0L);
        throw "pref_bubble_visibility_pending_days_dropped";
      L_30:
        CollectionsKt.k0(3, p0);
        return CollectionsKt.k0(..);
    }

    private final void clearPendingDays() {
        AtomicReference.set(EmptyList.d);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_12;
        AppLivenessCoordinator.prefs.remove("pref_bubble_visibility_pending_days", 1);
        return;
      L_12:
        Intrinsics.i("prefs");
        throw 0;
    }

    private final void clearPendingLiveness() {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_b;
        AppLivenessCoordinator.prefs.remove("pref_liveness_pending_sessions", 1);
        return;
      L_b:
        Intrinsics.i("prefs");
        throw 0;
    }

    private final DowntimeRecord computeDowntime(ApplicationExitInfo p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_90;
        AppLivenessCoordinator.prefs.getLong("pref_liveness_last_alive", 0L, v4);
        if (if-lez(v5)) goto L_1d;
        p0.getTimestamp();
        if (if-gez(SharedPrefsManager.getLong(..))) goto L_1d;
        return 0;
      L_1d:
        System.currentTimeMillis();
        p0.getTimestamp();
        if (if-gez(ApplicationExitInfo.getTimestamp(..))) goto L_2d;
      L_2d:
      L_2e:
        if (if-gez(60000L)) goto L_36;
        return 0;
      L_36:
        BubbleVisibilityDailyStore.INSTANCE.lastBoundStateOrNull();
        Intrinsics.c(BubbleVisibilityDailyStore.lastBoundStateOrNull(..), Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_48;
      L_46:
      L_48:
        Intrinsics.c(BubbleVisibilityDailyStore.lastBoundStateOrNull(..), Boolean.FALSE);
        if (if-eqz(Intrinsics.c(..))) goto L_53;
      L_53:
        if (if-nez(BubbleVisibilityDailyStore.lastBoundStateOrNull(..))) goto L_8c;
      L_58:
        p0.getTimestamp();
        SystemClock.elapsedRealtime();
        if (if-gez(SystemClock.elapsedRealtime(..))) goto L_69;
      L_67:
      L_69:
      L_6b:
        p0.getReason();
        AppLivenessCoordinator.isCleanExit(ApplicationExitInfo.getReason(..));
        if (if-eqz(AppLivenessCoordinator.isCleanExit(..))) goto L_7b;
      L_79:
      L_7b:
      L_7e:
        p0.getReason();
        AccessibilityServiceLifecycleDiagnostics.reasonName(ApplicationExitInfo.getReason(..));
        new DowntimeRecord(ApplicationExitInfo.getTimestamp(..), v7, ApplicationExitInfo.getTimestamp(..), v9, System.currentTimeMillis(..), v11, 1, DowntimeRecord$ShutdownKind.CLEAN, AccessibilityServiceLifecycleDiagnostics.reasonName(..), DowntimeRecord$LastState.BOUND);
        return new DowntimeRecord(..);
      L_8c:
        ra0.d();
        return AccessibilityServiceLifecycleDiagnostics.INSTANCE;
      L_90:
        Intrinsics.i("prefs");
        throw AccessibilityServiceLifecycleDiagnostics.INSTANCE;
    }

    private final LivenessSessionRecord computeLivenessSession(ApplicationExitInfo p0, long p1) {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_6c;
        AppLivenessCoordinator.prefs.getLong("pref_liveness_session_start", 0L, v6);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_68;
        AppLivenessCoordinator.prefs.getLong("pref_liveness_last_alive", 0L, v6);
        System.currentTimeMillis();
        if (if-eqz(p0)) goto L_2a;
        p0.getTimestamp();
        Long.valueOf(ApplicationExitInfo.getTimestamp(..), v14);
      L_2a:
      L_2b:
        if (if-eqz(p0)) goto L_39;
        p0.getReason();
        AccessibilityServiceLifecycleDiagnostics.reasonName(ApplicationExitInfo.getReason(..));
        if (if-nez(AccessibilityServiceLifecycleDiagnostics.reasonName(..))) goto L_3b;
      L_39:
      L_3b:
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_64;
        AppLivenessCoordinator.prefs.getLong("pref_liveness_session_start_elapsed", 0L, v6);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_60;
        AppLivenessCoordinator.prefs.getLong("pref_liveness_last_alive_elapsed", 0L, v6);
        LivenessSessionRecord.Companion.reconstruct(SharedPrefsManager.getLong(..), SharedPrefsManager.getLong(..), SharedPrefsManager.getLong(..), "unknown", System.currentTimeMillis(..), v6, 0, "unknown", p1, v10, SharedPrefsManager.getLong(..), v12, SharedPrefsManager.getLong(..), "pref_liveness_session_start_elapsed");
        return LivenessSessionRecord$Companion.reconstruct(..);
      L_60:
        Intrinsics.i(SharedPrefsManager.getLong(..));
        throw SharedPrefsManager.getLong(..);
      L_64:
        Intrinsics.i(SharedPrefsManager.getLong(..));
        throw SharedPrefsManager.getLong(..);
      L_68:
        Intrinsics.i(SharedPrefsManager.getLong(..));
        throw SharedPrefsManager.getLong(..);
      L_6c:
        Intrinsics.i(SharedPrefsManager.getLong(..));
        throw SharedPrefsManager.getLong(..);
    }

    private final String currentUserId() {
        SentryIdentityHolderKt.processSessionInfo();
        SessionInfo.getAnonymizedUserId();
        if (if-eqz(SessionInfo.getAnonymizedUserId(..))) goto L_12;
        StringsKt.N(SessionInfo.getAnonymizedUserId(..));
        if (if-nez(StringsKt.N(..))) goto L_12;
        return SessionInfo.getAnonymizedUserId(..);
      L_12:
        return 0;
    }

    private final String dayUtcOf(long p0) {
        Instant.ofEpochMilli(p0, v2);
        AppLivenessCoordinator.DAY_FORMAT.format(Instant.ofEpochMilli(..));
        DateTimeFormatter.format(..).getClass();
        return DateTimeFormatter.format(..);
    }

    private final Object drainPendingEmits-d1pmJ48() {
        FeatureFlagsState.INSTANCE.isLoaded();
        if (if-eqz(FeatureFlagsState.isLoaded(..))) goto L_125;
        BubbleVisibilityDailyArm.INSTANCE.getVariantBps();
        SentryIdentityHolderKt.processSessionInfo();
        SessionInfo.getAnonymizedUserId();
        if (if-nez(SessionInfo.getAnonymizedUserId(..))) goto L_1e;
      L_1e:
        AppLivenessCoordinator.storeOwnerMatches(SessionInfo.getAnonymizedUserId(..));
        BubbleVisibilityDailySampling.shouldEmit(SessionInfo.getAnonymizedUserId(..), BubbleVisibilityDailyArm.getVariantBps(..));
        if (if-nez(BubbleVisibilityDailySampling.shouldEmit(..))) goto L_4f;
        AtomicReference.set(0);
        AtomicReference.set(EmptyList.d);
        AppLivenessCoordinator.clearPendingLiveness();
        AppLivenessCoordinator.clearPendingDays();
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_4b;
        AppLivenessCoordinator.prefs.remove("pref_bubble_visibility_pending_days_dropped", 1);
      L_4b:
        Intrinsics.i("prefs");
        throw 0;
      L_4f:
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_11f;
        DeviceStateProbe.INSTANCE.capture(AppLivenessCoordinator.appContext);
        AtomicReference.getAndSet(0);
        if (if-eqz(AtomicReference.getAndSet(..))) goto L_68;
        BubbleVisibilityDailyMetrics.emitDowntime(SentryIdentityHolderKt.processSessionInfo(..), DeviceStateProbe.capture(..), AtomicReference.getAndSet(..), BubbleVisibilityDailyArm.getVariantBps(..));
      L_68:
        AtomicReference.getAndSet(EmptyList.d);
        AtomicReference.getAndSet(..).getClass();
        AtomicReference.getAndSet(..).iterator();
      L_79:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_94;
        Iterable.iterator(..).next();
        Iterator.next(..).getSessionStartWallclock();
        AppLivenessCoordinator.prefs.dayUtcOf(LivenessSessionRecord.getSessionStartWallclock(..), v14);
        BubbleVisibilityDailyMetrics.emitLivenessSession(SentryIdentityHolderKt.processSessionInfo(..), DeviceStateProbe.capture(..), Iterator.next(..), AppLivenessCoordinator.dayUtcOf(..), BubbleVisibilityDailyArm.getVariantBps(..));
      L_94:
        AppLivenessCoordinator.prefs.clearPendingLiveness();
        AtomicReference.getAndSet(EmptyList.d);
        if (if-eqz(AppLivenessCoordinator.storeOwnerMatches(..))) goto L_11b;
        AtomicReference.getAndSet(..).getClass();
        AtomicReference.getAndSet(..).isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_11b;
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_117;
        AppLivenessCoordinator.prefs.getLong("pref_bubble_visibility_pending_days_dropped", 0L, AppLivenessCoordinator.dayUtcOf(..));
        AtomicReference.getAndSet(..).iterator();
      L_bb:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_11b;
        Iterable.iterator(..).next();
        if (if-ltz(0)) goto L_113;
        if (if-nez(0)) goto L_f9;
        if (if-lez(LivenessSessionRecord.getSessionStartWallclock(..))) goto L_f9;
        Iterator.next(..).getDevice();
        BubbleDeviceCounters.copy$default(AppLivenessCoordinator$CompletedDay.getDevice(..), 0L, v15, 0L, v17, 0L, v19, 0L, v21, SharedPrefsManager.getLong(..), v23, 0L, v25, 0L, v27, 111);
        AppLivenessCoordinator$CompletedDay.copy$default(Iterator.next(..), 0, 0, 0, BubbleDeviceCounters.copy$default(..), 0, 23, 0);
      L_f9:
      L_fb:
        AppLivenessCoordinator.prefs.emitDay(SentryIdentityHolderKt.processSessionInfo(..), DeviceStateProbe.capture(..), AppLivenessCoordinator$CompletedDay.copy$default(..), BubbleVisibilityDailyArm.getVariantBps(..));
        if (if-nez(0)) goto L_110;
        if (if-lez(0)) goto L_110;
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_10c;
        AppLivenessCoordinator.prefs.remove("pref_bubble_visibility_pending_days_dropped", 1);
      L_10c:
        Intrinsics.i("prefs");
        throw 0;
      L_110:
      L_113:
        b.o();
        throw 0;
      L_117:
        Intrinsics.i("prefs");
        throw 0;
      L_11b:
        AppLivenessCoordinator.prefs.clearPendingDays();
      L_11f:
        Intrinsics.i("appContext");
        throw 0;
      L_125:
        b.a(Unit.a);
      L_12f:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_140;
        Result.b(..).getMessage();
        db0.y("drainPendingEmits failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_140:
        return b.a(..);
    }

    private final void emitDay(SessionInfo p0, DeviceStateSnapshot p1, AppLivenessCoordinator$CompletedDay p2, int p3) {
        p2.getSnapshot();
        if (if-nez(AppLivenessCoordinator$CompletedDay.getSnapshot(..))) goto L_8;
      L_8:
      L_9:
        p2.getDevice();
        p2.getDay();
        p2.getEmittedVia();
        BubbleVisibilityDailyMetrics.emitDevice(p0, AppLivenessCoordinator$CompletedDay.getSnapshot(..), AppLivenessCoordinator$CompletedDay.getDevice(..), AppLivenessCoordinator$CompletedDay.getDay(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..), p3);
        p2.getRows();
        Iterable.iterator();
      L_24:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3a;
        Iterable.iterator(..).next();
        p2.getDay();
        BubbleVisibilityDailyMetrics.emitByApp(p0, Iterator.next(..), AppLivenessCoordinator$CompletedDay.getDay(..), p3);
      L_3a:
        return;
    }

    private final boolean isCleanExit(int p0) {
        if (if-eq(p0, 1)) goto L_9;
        if (if-ne(p0, 10)) goto L_8;
      L_8:
      L_9:
        return 0;
    }

    private static final boolean isServiceBound$lambda$0() {
        return 0;
    }

    private final DeviceStateSnapshot loadDeviceSnapshot(String p0) {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_4a;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_device_snapshot", 0, 2, 0);
        if (if-nez(SharedPrefsManager.getString$default(..))) goto L_f;
      L_f:
        new JSONObject(SharedPrefsManager.getString$default(..));
        b.a(SharedPrefsManager.getString$default(..));
      L_1e:
        if (if-eqz(SharedPrefsManager.getString$default(..))) goto L_23;
      L_23:
        if (if-nez(0)) goto L_28;
      L_28:
        0.optString("cap_day");
        Intrinsics.c(JSONObject.optString(..), p0);
        if (if-nez(Intrinsics.c(..))) goto L_35;
      L_34:
        return 0;
      L_35:
        AppLivenessCoordinator.toDeviceSnapshot(0);
        b.a(AppLivenessCoordinator.toDeviceSnapshot(..));
      L_41:
        if (if-eqz(Result.e)) goto L_46;
      L_46:
      L_47:
        return b.a(..);
      L_4a:
        Intrinsics.i("prefs");
        throw b.a(..);
    }

    private final List loadPendingDays() {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_7b;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_pending_days", 0, 2, 0);
        if (if-nez(SharedPrefsManager.getString$default(..))) goto L_11;
        return EmptyList.d;
      L_11:
        new JSONArray(EmptyList.d);
        b.a(EmptyList.d);
      L_20:
        Result.b(b.a(..));
        if (if-nez(Result.b(..))) goto L_6d;
        b.a(..).length();
        ny4.m(0, JSONArray.length(..));
        new ArrayList();
        ny4.m(..).iterator();
      L_3a:
        if (if-eqz(i)) goto L_6c;
        a.iterator(..).nextInt();
        b.a(..).getJSONObject(rp2.nextInt(..));
        JSONArray.getJSONObject(..).getClass();
        AppLivenessCoordinator.INSTANCE.toCompletedDay(JSONArray.getJSONObject(..));
        b.a(AppLivenessCoordinator.toCompletedDay(..));
      L_5f:
        if (if-eqz(Result.e)) goto L_64;
      L_64:
        if (if-eqz(0)) goto L_3a;
        new ArrayList(..).add(0);
      L_6c:
        return new ArrayList(..);
      L_6d:
        a.iterator(..).getMessage();
        db0.y("pending-day array parse failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", a.iterator(..));
        return EmptyList.d;
      L_7b:
        Intrinsics.i("prefs");
        throw Throwable.getMessage(..);
    }

    private final List loadPendingLiveness() {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_85;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_liveness_pending_sessions", 0, 2, 0);
        if (if-nez(SharedPrefsManager.getString$default(..))) goto L_11;
        return EmptyList.d;
      L_11:
        new JSONArray(EmptyList.d);
        b.a(EmptyList.d);
      L_20:
        Result.b(b.a(..));
        if (if-nez(Result.b(..))) goto L_77;
        b.a(..).length();
        ny4.m(0, JSONArray.length(..));
        new ArrayList();
        ny4.m(..).iterator();
      L_3a:
        if (if-eqz(i)) goto L_76;
        a.iterator(..).nextInt();
        b.a(..).getJSONObject(rp2.nextInt(..));
        JSONArray.getJSONObject(..).getClass();
        AppLivenessCoordinator.INSTANCE.toLivenessRecord(JSONArray.getJSONObject(..));
        b.a(AppLivenessCoordinator.toLivenessRecord(..));
      L_5f:
        if (if-eqz(Result.e)) goto L_64;
      L_64:
        if (if-eqz(0)) goto L_6f;
        0.getTilesExactly();
        if (if-eqz(LivenessSessionRecord.getTilesExactly(..))) goto L_6f;
      L_6f:
      L_70:
        if (if-eqz(0)) goto L_3a;
        new ArrayList(..).add(0);
      L_76:
        return new ArrayList(..);
      L_77:
        a.iterator(..).getMessage();
        db0.y("pending-liveness array parse failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", a.iterator(..));
        return EmptyList.d;
      L_85:
        Intrinsics.i("prefs");
        throw Throwable.getMessage(..);
    }

    private final void maybePersistDeviceSnapshot() {
        System.currentTimeMillis();
        AppLivenessCoordinator.todayUtc();
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_24;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_device_snapshot", 0, 2, 0);
        if (if-eqz(SharedPrefsManager.getString$default(..))) goto L_22;
        new JSONObject(SharedPrefsManager.getString$default(..));
      L_22:
      L_24:
        Intrinsics.i("prefs");
        throw 0;
      L_28:
        b.a(SharedPrefsManager.getString$default(..));
      L_2e:
        if (if-eqz(SharedPrefsManager.getString$default(..))) goto L_33;
      L_33:
        if (if-eqz(0)) goto L_53;
        0.optString("cap_day");
        Intrinsics.c(JSONObject.optString(..), AppLivenessCoordinator.todayUtc(..));
        if (if-eqz(Intrinsics.c(..))) goto L_53;
        0.optLong("cap_at");
        if (if-gez(0)) goto L_53;
      L_53:
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_80;
        DeviceStateProbe.INSTANCE.capture(AppLivenessCoordinator.appContext);
        AppLivenessCoordinator.toJson(DeviceStateProbe.capture(..));
        AppLivenessCoordinator.toJson(..).put("cap_day", AppLivenessCoordinator.todayUtc(..));
        JSONObject.put(..).put("cap_at", System.currentTimeMillis(..), v3);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_7c;
        JSONObject.put(..).toString();
        SharedPrefsManager.putString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_device_snapshot", JSONObject.toString(..), 0, 4, 0);
      L_7c:
        Intrinsics.i("prefs");
        throw 0;
      L_80:
        Intrinsics.i("appContext");
        throw 0;
        b.a("cap_at");
      L_8e:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_9f;
        Result.b(..).getMessage();
        db0.y("device-snapshot persist failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_9f:
        return;
    }

    private final boolean maybeRollOver() {
        AppLivenessCoordinator.todayUtc();
        BubbleVisibilityDailyStore.INSTANCE.getDayUtc();
        Intrinsics.c(BubbleVisibilityDailyStore.getDayUtc(..), AppLivenessCoordinator.todayUtc(..));
        if (if-eqz(Intrinsics.c(..))) goto L_12;
        return 0;
      L_12:
        SentryIdentityHolderKt.processSessionInfo();
        SessionInfo.getAnonymizedUserId();
        if (if-eqz(SessionInfo.getAnonymizedUserId(..))) goto L_24;
        StringsKt.N(SessionInfo.getAnonymizedUserId(..));
        if (if-nez(StringsKt.N(..))) goto L_24;
      L_24:
      L_25:
        FeatureFlagsState.INSTANCE.isLoaded();
        if (if-eqz(FeatureFlagsState.isLoaded(..))) goto L_6c;
        if (if-nez(0)) goto L_32;
      L_32:
        0.storeOwnerMatches(0);
        BubbleVisibilityDailyArm.INSTANCE.getVariantBps();
        if (if-eqz(AppLivenessCoordinator.storeOwnerMatches(..))) goto L_a3;
        BubbleVisibilityDailySampling.shouldEmit(0, BubbleVisibilityDailyArm.getVariantBps(..));
        if (if-eqz(BubbleVisibilityDailySampling.shouldEmit(..))) goto L_a3;
        BubbleVisibilityDailyStore.INSTANCE.snapshotDaily();
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_68;
        DeviceStateProbe.INSTANCE.capture(AppLivenessCoordinator.appContext);
        DailySnapshot.getRows();
        DailySnapshot.getDevice();
        new AppLivenessCoordinator$CompletedDay(BubbleVisibilityDailyStore.getDayUtc(..), "rollover", DailySnapshot.getRows(..), DailySnapshot.getDevice(..), DeviceStateProbe.capture(..));
        0.emitDay(SentryIdentityHolderKt.processSessionInfo(..), DeviceStateProbe.capture(..), new AppLivenessCoordinator$CompletedDay(..), BubbleVisibilityDailyArm.getVariantBps(..));
      L_68:
        Intrinsics.i(DailySnapshot.getDevice(..));
        throw "rollover";
      L_6c:
        BubbleVisibilityDailyStore.INSTANCE.snapshotDaily();
        DailySnapshot.getRows();
        DailySnapshot.getDevice();
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_ac;
        DeviceStateProbe.INSTANCE.capture(AppLivenessCoordinator.appContext);
        new AppLivenessCoordinator$CompletedDay(BubbleVisibilityDailyStore.getDayUtc(..), "rollover", DailySnapshot.getRows(..), DailySnapshot.getDevice(..), DeviceStateProbe.capture(..));
        AtomicReference.get();
        AtomicReference.get(..).getClass();
        CollectionsKt.b0(AtomicReference.get(..), new AppLivenessCoordinator$CompletedDay(..));
        0.capPendingDays(CollectionsKt.b0(..));
        0.setPendingDays(AppLivenessCoordinator.capPendingDays(..));
      L_a3:
        SystemClock.elapsedRealtime();
        BubbleVisibilityDailyStore.INSTANCE.resetForNewDay(AppLivenessCoordinator.todayUtc(..), SystemClock.elapsedRealtime(..), AtomicReference.get(..));
        return 1;
      L_ac:
        Intrinsics.i(DailySnapshot.getDevice(..));
        throw "rollover";
    }

    private final Object onLivenessTick-d1pmJ48() {
        AppLivenessCoordinator.sampleBound();
        AppLivenessCoordinator.maybeRollOver();
        System.currentTimeMillis();
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_59;
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_last_alive", System.currentTimeMillis(..), v4, 0, 4, 0);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_55;
        SystemClock.elapsedRealtime();
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_last_alive_elapsed", SystemClock.elapsedRealtime(..), v13, 0, 4, 0);
        AppLivenessCoordinator.suspended.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_3b;
        if (if-eqz(AppLivenessCoordinator.maybeRollOver(..))) goto L_52;
        AppLivenessCoordinator.persist-d1pmJ48();
      L_3b:
        AppLivenessCoordinator.maybePersistDeviceSnapshot();
        if (if-nez(AppLivenessCoordinator.maybeRollOver(..))) goto L_4f;
        AtomicLong.incrementAndGet();
        if (if-nez(AtomicLong.incrementAndGet(..))) goto L_52;
      L_4f:
        AppLivenessCoordinator.persist-d1pmJ48();
      L_52:
      L_55:
        Intrinsics.i("prefs");
        throw 0;
      L_59:
        Intrinsics.i("prefs");
        throw 0;
        b.a(Unit.a);
      L_64:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_75;
        Result.b(..).getMessage();
        db0.y("onLivenessTick failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_75:
        return b.a(..);
    }

    private final Object persist-d1pmJ48() {
        SystemClock.elapsedRealtime();
        AtomicLong.set(SystemClock.elapsedRealtime(..), v2);
        AppLivenessCoordinator.currentUserId();
        if (if-eqz(AppLivenessCoordinator.currentUserId(..))) goto L_33;
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_39;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_daily_owner", 0, 2, 0);
        if (if-eqz(SharedPrefsManager.getString$default(..))) goto L_27;
        StringsKt.N(SharedPrefsManager.getString$default(..));
        if (if-eqz(StringsKt.N(..))) goto L_33;
      L_27:
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_35;
        SharedPrefsManager.putString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_daily_owner", AppLivenessCoordinator.currentUserId(..), 0, 4, 0);
      L_33:
      L_35:
        Intrinsics.i("prefs");
        throw 0;
      L_39:
        Intrinsics.i("prefs");
        throw 0;
      L_3d:
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_52;
        BubbleVisibilityDailyStore.INSTANCE.serialize();
        SharedPrefsManager.putString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_daily_state", BubbleVisibilityDailyStore.serialize(..), 0, 4, 0);
      L_52:
        Intrinsics.i(Unit.a);
        throw "pref_bubble_visibility_daily_state";
        b.a(AppLivenessCoordinator.prefs);
      L_5e:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_6f;
        Result.b(..).getMessage();
        db0.y("persist failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_6f:
        return b.a(..);
    }

    private final Object persistPendingLiveness-IoAF18A(List p0) {
        new JSONArray();
        p0.iterator();
      L_b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f;
        Iterable.iterator(..).next();
        AppLivenessCoordinator.toJson(Iterator.next(..));
        new JSONArray(..).put(AppLivenessCoordinator.toJson(..));
      L_1f:
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_30;
        new JSONArray(..).toString();
        AppLivenessCoordinator.prefs.putString("pref_liveness_pending_sessions", JSONArray.toString(..), 1);
      L_30:
        Intrinsics.i("prefs");
        throw 0;
        b.a(0);
      L_3e:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_4f;
        Result.b(..).getMessage();
        db0.y("pending-liveness persist failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_4f:
        return b.a(..);
    }

    private final ApplicationExitInfo readMostRecentMainProcessExit() {
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_6f;
        AppLivenessCoordinator.appContext.getSystemService("activity");
        if (if-eqz("activity")) goto L_14;
      L_14:
      L_15:
        if (if-nez(0)) goto L_18;
        return 0;
      L_18:
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_5a;
        AppLivenessCoordinator.appContext.getPackageName();
        0.getHistoricalProcessExitReasons(Context.getPackageName(..), 0, 10);
        Object.getClass();
        Iterable.iterator();
      L_30:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_56;
        Iterable.iterator(..).next();
        Iterator.next(..).getProcessName();
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_52;
        AppLivenessCoordinator.appContext.getPackageName();
        Intrinsics.c(ApplicationExitInfo.getProcessName(..), Context.getPackageName(..));
        if (if-eqz(Intrinsics.c(..))) goto L_30;
      L_52:
        Intrinsics.i("appContext");
        throw 0;
      L_56:
      L_57:
      L_5a:
        Intrinsics.i("appContext");
        throw 0;
      L_5e:
        b.a(Iterable.iterator(..));
      L_64:
        if (if-eqz(Result.e)) goto L_6b;
      L_6b:
      L_6c:
        return b.a(..);
      L_6f:
        Intrinsics.i(Result.e);
        throw b.a(..);
    }

    private final Object reconcileOnStart-d1pmJ48() {
        AppLivenessCoordinator.todayUtc();
        AppLivenessCoordinator.restoreStore();
        AppLivenessCoordinator.restored.set(1);
        AppLivenessCoordinator.loadPendingDays();
        CollectionsKt.o0(AppLivenessCoordinator.loadPendingDays(..));
        BubbleVisibilityDailyStore.INSTANCE.getDayUtc();
        String.length();
        if (if-lez(String.length(..))) goto L_69;
        Object.equals(AppLivenessCoordinator.todayUtc(..));
        if (if-nez(Object.equals(..))) goto L_69;
        CollectionsKt.o0(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_32;
      L_32:
        CollectionsKt.o0(..).iterator();
      L_36:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4d;
        ArrayList.iterator(..).next();
        Iterator.next(..).getDay();
        Intrinsics.c(AppLivenessCoordinator$CompletedDay.getDay(..), BubbleVisibilityDailyStore.getDayUtc(..));
        if (if-eqz(Intrinsics.c(..))) goto L_36;
      L_4d:
        BubbleVisibilityDailyStore.INSTANCE.snapshotDaily();
        DailySnapshot.getRows();
        DailySnapshot.getDevice();
        AppLivenessCoordinator.loadDeviceSnapshot(BubbleVisibilityDailyStore.getDayUtc(..));
        new AppLivenessCoordinator$CompletedDay(BubbleVisibilityDailyStore.getDayUtc(..), "restart_reconcile", DailySnapshot.getRows(..), DailySnapshot.getDevice(..), AppLivenessCoordinator.loadDeviceSnapshot(..));
        CollectionsKt.o0(..).add(new AppLivenessCoordinator$CompletedDay(..));
      L_69:
        AppLivenessCoordinator.capPendingDays(CollectionsKt.o0(..));
        AppLivenessCoordinator.setPendingDays(AppLivenessCoordinator.capPendingDays(..));
        AppLivenessCoordinator.readMostRecentMainProcessExit();
        AppLivenessCoordinator.computeDowntime(AppLivenessCoordinator.readMostRecentMainProcessExit(..));
        AtomicReference.set(AppLivenessCoordinator.computeDowntime(..));
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_12c;
        AppLivenessCoordinator.prefs.getLong("pref_liveness_heartbeat_interval", 300000L, AppLivenessCoordinator.loadDeviceSnapshot(..));
        AppLivenessCoordinator.loadPendingLiveness();
        AppLivenessCoordinator.computeLivenessSession(AppLivenessCoordinator.readMostRecentMainProcessExit(..), SharedPrefsManager.getLong(..), 300000L);
        if (if-eqz(AppLivenessCoordinator.computeLivenessSession(..))) goto L_9c;
        AppLivenessCoordinator.stampedWithRecoveryContext(AppLivenessCoordinator.computeLivenessSession(..));
      L_9c:
      L_9d:
        b.k(0);
        CollectionsKt.Z(b.k(..), AppLivenessCoordinator.loadPendingLiveness(..));
        CollectionsKt.k0(5, CollectionsKt.Z(..));
        AppLivenessCoordinator.persistPendingLiveness-IoAF18A(CollectionsKt.k0(..));
        AtomicReference.set(CollectionsKt.k0(..));
        System.currentTimeMillis();
        SystemClock.elapsedRealtime();
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_128;
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_session_start", System.currentTimeMillis(..), v10, 0, 4, 0);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_124;
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_last_alive", System.currentTimeMillis(..), v10, 0, 4, 0);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_120;
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_session_start_elapsed", SystemClock.elapsedRealtime(..), v14, 0, 4, 0);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_11c;
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_last_alive_elapsed", SystemClock.elapsedRealtime(..), v14, 0, 4, 0);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_118;
        SharedPrefsManager.putLong$default(AppLivenessCoordinator.prefs, "pref_liveness_heartbeat_interval", 300000L, v18, 0, 4, 0);
        Object.equals(AppLivenessCoordinator.todayUtc(..));
        if (if-nez(Object.equals(..))) goto L_10f;
        BubbleVisibilityDailyStore.INSTANCE.resetForNewDay(AppLivenessCoordinator.todayUtc(..), SystemClock.elapsedRealtime(..), v14);
        AppLivenessCoordinator.persist-d1pmJ48();
      L_10f:
        AppLivenessCoordinator.sampleBound();
        AppLivenessCoordinator.maybePersistDeviceSnapshot();
      L_118:
        Intrinsics.i("prefs");
        throw 0;
      L_11c:
        Intrinsics.i("prefs");
        throw 0;
      L_120:
        Intrinsics.i("prefs");
        throw 0;
      L_124:
        Intrinsics.i("prefs");
        throw 0;
      L_128:
        Intrinsics.i("prefs");
        throw 0;
      L_12c:
        Intrinsics.i("prefs");
        throw 0;
        b.a(Unit.a);
      L_137:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_148;
        Result.b(..).getMessage();
        db0.y("reconcileOnStart failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_148:
        return b.a(..);
    }

    private static final String resolveDailyVariant$lambda$0() {
        return 0;
    }

    private final void restoreStore() {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_32;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_daily_state", 0, 2, 0);
        if (if-nez(SharedPrefsManager.getString$default(..))) goto L_f;
      L_f:
        BubbleVisibilityDailyStore.INSTANCE.restore(SharedPrefsManager.getString$default(..));
        b.a(Unit.a);
      L_20:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_31;
        Result.b(..).getMessage();
        db0.y("restore failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_31:
        return;
      L_32:
        Intrinsics.i("prefs");
        throw Throwable.getMessage(..);
    }

    private final JSONObject rowToJson(BubbleAppRow p0) {
        new JSONObject();
        p0.getPackageName();
        new JSONObject(..).put("pkg", BubbleAppRow.getPackageName(..));
        p0.getSurfaceClass();
        new JSONObject(..).put("surface", BubbleAppRow.getSurfaceClass(..));
        p0.getFocusEligible();
        new JSONObject(..).put("focus", BubbleAppRow.getFocusEligible(..), v2);
        p0.getBubbleShown();
        new JSONObject(..).put("shown", BubbleAppRow.getBubbleShown(..), v2);
        p0.getRenderP50Ms();
        new JSONObject(..).put("p50", BubbleAppRow.getRenderP50Ms(..));
        p0.getRenderP95Ms();
        new JSONObject(..).put("p95", BubbleAppRow.getRenderP95Ms(..));
        p0.getFocusSuppressed();
        new JSONObject(..).put("suppressed", BubbleAppRow.getFocusSuppressed(..), v2);
        BubbleFailBucket.getEntries();
        BubbleFailBucket.getEntries(..).iterator();
      L_4c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_6e;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        p0.getFails();
        c.d(BubbleAppRow.getFails(..), Iterator.next(..));
        c.d(..).longValue();
        new JSONObject(..).put(BubbleFailBucket.getKey(..), Number.longValue(..), v4);
      L_6e:
        return new JSONObject(..);
    }

    private final void sampleBound() {
        Function0.invoke();
        Function0.invoke(..).booleanValue();
        SystemClock.elapsedRealtime();
        BubbleVisibilityDailyStore.INSTANCE.sampleServiceBound(Boolean.booleanValue(..), SystemClock.elapsedRealtime(..), v2);
        return;
    }

    private final void setPendingDays(List p0) {
        AtomicReference.set(p0);
        new JSONArray();
        p0.iterator();
      L_10:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_24;
        Iterable.iterator(..).next();
        AppLivenessCoordinator.toJson(Iterator.next(..));
        new JSONArray(..).put(AppLivenessCoordinator.toJson(..));
      L_24:
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_35;
        new JSONArray(..).toString();
        AppLivenessCoordinator.prefs.putString("pref_bubble_visibility_pending_days", JSONArray.toString(..), 1);
      L_35:
        Intrinsics.i("prefs");
        throw 0;
        b.a(0);
      L_43:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_54;
        Result.b(..).getMessage();
        db0.y("pending-day persist failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_54:
        return;
    }

    private final LivenessSessionRecord stampedWithRecoveryContext(LivenessSessionRecord p0) {
        if (if-eqz(AppLivenessCoordinator.appContext)) goto L_5c;
        DeviceStateProbe.INSTANCE.captureRecoveryPower(AppLivenessCoordinator.appContext);
        BubbleVisibilityDailyStore.INSTANCE.lastBoundStateOrNull();
        Intrinsics.c(BubbleVisibilityDailyStore.lastBoundStateOrNull(..), Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_1e;
      L_1b:
      L_1e:
        Intrinsics.c("bound", Boolean.FALSE);
        if (if-eqz(Intrinsics.c(..))) goto L_29;
      L_29:
        if (if-nez("unbound")) goto L_58;
      L_2e:
        DeviceStateProbe$RecoveryPower.isDoze();
        DeviceStateProbe$RecoveryPower.isPowerSaveMode();
        DeviceStateProbe$RecoveryPower.getBatteryOptimisationExempt();
        LivenessSessionRecord.copy$default(p0, 0L, v4, 0L, v6, 0L, v8, 0L, v10, 0L, v12, 0L, v14, 0, 0L, v17);
        return LivenessSessionRecord.copy$default(..);
      L_58:
        ra0.d();
        return p0;
      L_5c:
        Intrinsics.i("appContext");
        throw p0;
    }

    private final boolean storeOwnerMatches(String p0) {
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_4e;
        SharedPrefsManager.getString$default(AppLivenessCoordinator.prefs, "pref_bubble_visibility_daily_owner", 0, 2, 0);
        if (if-eqz(SharedPrefsManager.getString$default(..))) goto L_17;
        StringsKt.N(SharedPrefsManager.getString$default(..));
        if (if-nez(StringsKt.N(..))) goto L_17;
      L_17:
      L_18:
        Intrinsics.c(0, p0);
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        return 1;
      L_20:
        if (if-nez(0)) goto L_2e;
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_2a;
        AppLivenessCoordinator.prefs.putString("pref_bubble_visibility_daily_owner", p0, 1);
        return 1;
      L_2a:
        Intrinsics.i("prefs");
        throw 0;
      L_2e:
        AppLivenessCoordinator.prefs.todayUtc();
        SystemClock.elapsedRealtime();
        BubbleVisibilityDailyStore.INSTANCE.resetForNewDay(AppLivenessCoordinator.todayUtc(..), SystemClock.elapsedRealtime(..), v7);
        AppLivenessCoordinator.prefs.clearPendingDays();
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_4a;
        AppLivenessCoordinator.prefs.putString("pref_bubble_visibility_daily_owner", p0, 1);
        AppLivenessCoordinator.prefs.persist-d1pmJ48();
        return 0;
      L_4a:
        Intrinsics.i("prefs");
        throw 0;
      L_4e:
        Intrinsics.i("prefs");
        throw 0;
    }

    private final AppLivenessCoordinator$CompletedDay toCompletedDay(JSONObject p0) {
        p0.optJSONArray("rows");
        if (if-nez(JSONObject.optJSONArray(..))) goto L_f;
        new JSONArray();
      L_f:
        new JSONArray(..).length();
        ny4.m(0, JSONArray.length(..));
        ok0.p(ny4.m(..), 10);
        new ArrayList(ok0.p(..));
        ny4.m(..).iterator();
      L_27:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c2;
        Iterable.iterator(..).nextInt();
        new JSONArray(..).getJSONObject(rp2.nextInt(..));
        JSONArray.getJSONObject(..).optString("pkg");
        JSONObject.optString(..).getClass();
        JSONArray.getJSONObject(..).optString("surface");
        JSONObject.optString(..).getClass();
        JSONArray.getJSONObject(..).optLong("focus");
        JSONArray.getJSONObject(..).optLong("shown");
        JSONArray.getJSONObject(..).optInt("p50", -1);
        JSONArray.getJSONObject(..).optInt("p95", -1);
        BubbleFailBucket.getEntries();
        ok0.p(BubbleFailBucket.getEntries(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_7a;
      L_7a:
        new LinkedHashMap(16);
        BubbleFailBucket.getEntries(..).iterator();
      L_81:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_aa;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        JSONArray.getJSONObject(..).optLong(BubbleFailBucket.getKey(..), 0L, Iterable.iterator(..));
        Long.valueOf(JSONObject.optLong(..), Iterable.iterator(..));
        new LinkedHashMap(..).put(Iterator.next(..), Long.valueOf(..));
      L_aa:
        JSONArray.getJSONObject(..).optLong("suppressed", Iterable.iterator(..), Iterable.iterator(..));
        new BubbleAppRow(JSONObject.optString(..), JSONObject.optString(..), JSONObject.optLong(..), v12, JSONObject.optLong(..), v14, JSONObject.optInt(..), JSONObject.optInt(..), new LinkedHashMap(..), JSONObject.optLong(..), v19);
        new ArrayList(..).add(new BubbleAppRow(..));
      L_c2:
        p0.getString("day");
        JSONObject.getString(..).getClass();
        p0.optString("via", "restart_reconcile");
        JSONObject.optString(..).getClass();
        p0.optLong("bound");
        p0.optLong("unbound");
        p0.optLong("suppressed");
        p0.optLong("total");
        p0.optLong("ghost");
        p0.optLong("ghost_eps");
        new BubbleDeviceCounters(JSONObject.optLong(..), JSONObject.optString(..), JSONObject.optLong(..), JSONObject.optLong(..), JSONObject.optLong(..), JSONObject.optLong(..), JSONObject.optLong(..), JSONObject.optInt(..), 0L, new LinkedHashMap(..), JSONObject.optLong(..), v19, JSONObject.optLong(..), new JSONArray(..), 16);
        p0.optJSONObject("snap");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_116;
        AppLivenessCoordinator.toDeviceSnapshot(JSONObject.optJSONObject(..));
      L_113:
      L_116:
      L_118:
        new AppLivenessCoordinator$CompletedDay(JSONObject.getString(..), JSONObject.optString(..), new ArrayList(..), new BubbleDeviceCounters(..), AppLivenessCoordinator.toDeviceSnapshot(..));
        return new AppLivenessCoordinator$CompletedDay(..);
    }

    private final DeviceStateSnapshot toDeviceSnapshot(JSONObject p0) {
        p0.optString("mfr");
        JSONObject.optString(..).getClass();
        p0.optString("model");
        JSONObject.optString(..).getClass();
        p0.optInt("sdk");
        p0.optString("skin");
        JSONObject.optString(..).getClass();
        p0.optString("ime");
        JSONObject.optString(..).getClass();
        p0.optBoolean("ovp");
        p0.optBoolean("ovo");
        p0.optBoolean("bx");
        p0.optBoolean("ps");
        p0.optBoolean("dz");
        p0.optBoolean("a11y");
        new DeviceStateSnapshot(JSONObject.optString(..), JSONObject.optString(..), JSONObject.optInt(..), JSONObject.optString(..), JSONObject.optString(..), JSONObject.optBoolean(..), JSONObject.optBoolean(..), JSONObject.optBoolean(..), JSONObject.optBoolean(..), JSONObject.optBoolean(..), JSONObject.optBoolean(..));
        return new DeviceStateSnapshot(..);
    }

    private final JSONObject toJson(AppLivenessCoordinator$CompletedDay p0) {
        new JSONObject();
        p0.getDay();
        new JSONObject(..).put("day", AppLivenessCoordinator$CompletedDay.getDay(..));
        p0.getEmittedVia();
        new JSONObject(..).put("via", AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        p0.getDevice();
        BubbleDeviceCounters.getMsServiceBound();
        new JSONObject(..).put("bound", BubbleDeviceCounters.getMsServiceBound(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        p0.getDevice();
        BubbleDeviceCounters.getMsServiceUnbound();
        new JSONObject(..).put("unbound", BubbleDeviceCounters.getMsServiceUnbound(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        p0.getDevice();
        BubbleDeviceCounters.getFocusSuppressed();
        new JSONObject(..).put("suppressed", BubbleDeviceCounters.getFocusSuppressed(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        p0.getDevice();
        BubbleDeviceCounters.getFocusEligibleTotal();
        new JSONObject(..).put("total", BubbleDeviceCounters.getFocusEligibleTotal(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        p0.getDevice();
        BubbleDeviceCounters.getMsGhost();
        new JSONObject(..).put("ghost", BubbleDeviceCounters.getMsGhost(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        p0.getDevice();
        BubbleDeviceCounters.getGhostEpisodes();
        new JSONObject(..).put("ghost_eps", BubbleDeviceCounters.getGhostEpisodes(..), AppLivenessCoordinator$CompletedDay.getEmittedVia(..));
        new JSONArray();
        p0.getRows();
        Iterable.iterator();
      L_72:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_88;
        Iterable.iterator(..).next();
        AppLivenessCoordinator.INSTANCE.rowToJson(Iterator.next(..));
        new JSONArray(..).put(AppLivenessCoordinator.rowToJson(..));
      L_88:
        new JSONObject(..).put("rows", new JSONArray(..));
        p0.getSnapshot();
        if (if-eqz(AppLivenessCoordinator$CompletedDay.getSnapshot(..))) goto L_9e;
        AppLivenessCoordinator.INSTANCE.toJson(AppLivenessCoordinator$CompletedDay.getSnapshot(..));
        new JSONObject(..).put("snap", AppLivenessCoordinator.toJson(..));
      L_9e:
        return new JSONObject(..);
    }

    private final JSONObject toJson(DeviceStateSnapshot p0) {
        new JSONObject();
        p0.getDeviceManufacturer();
        new JSONObject(..).put("mfr", DeviceStateSnapshot.getDeviceManufacturer(..));
        p0.getModel();
        new JSONObject(..).put("model", DeviceStateSnapshot.getModel(..));
        p0.getAndroidSdkInt();
        new JSONObject(..).put("sdk", DeviceStateSnapshot.getAndroidSdkInt(..));
        p0.getOemSkinVersion();
        new JSONObject(..).put("skin", DeviceStateSnapshot.getOemSkinVersion(..));
        p0.getImePackage();
        new JSONObject(..).put("ime", DeviceStateSnapshot.getImePackage(..));
        p0.getOverlayPermissionGranted();
        new JSONObject(..).put("ovp", DeviceStateSnapshot.getOverlayPermissionGranted(..));
        p0.getOverlayOpAllowed();
        new JSONObject(..).put("ovo", DeviceStateSnapshot.getOverlayOpAllowed(..));
        p0.getBatteryOptimisationExempt();
        new JSONObject(..).put("bx", DeviceStateSnapshot.getBatteryOptimisationExempt(..));
        p0.isPowerSaveMode();
        new JSONObject(..).put("ps", DeviceStateSnapshot.isPowerSaveMode(..));
        p0.isDoze();
        new JSONObject(..).put("dz", DeviceStateSnapshot.isDoze(..));
        p0.getAccessibilityEnabled();
        new JSONObject(..).put("a11y", DeviceStateSnapshot.getAccessibilityEnabled(..));
        return new JSONObject(..);
    }

    private final JSONObject toJson(LivenessSessionRecord p0) {
        new JSONObject();
        p0.getSessionStartWallclock();
        new JSONObject(..).put("s", LivenessSessionRecord.getSessionStartWallclock(..), v2);
        p0.getLastAliveWallclock();
        new JSONObject(..).put("l", LivenessSessionRecord.getLastAliveWallclock(..), v2);
        p0.getRecoveredAtWallclock();
        new JSONObject(..).put("r", LivenessSessionRecord.getRecoveredAtWallclock(..), v2);
        p0.getAliveObservedMs();
        new JSONObject(..).put("a", LivenessSessionRecord.getAliveObservedMs(..), v2);
        p0.getUnobservedMs();
        new JSONObject(..).put("u", LivenessSessionRecord.getUnobservedMs(..), v2);
        p0.getDowntimeMs();
        new JSONObject(..).put("d", LivenessSessionRecord.getDowntimeMs(..), v2);
        p0.getEndedReason();
        new JSONObject(..).put("reason", LivenessSessionRecord.getEndedReason(..));
        p0.getHeartbeatIntervalMs();
        new JSONObject(..).put("hb", LivenessSessionRecord.getHeartbeatIntervalMs(..), v2);
        p0.isClockAnomaly();
        new JSONObject(..).put("clk", LivenessSessionRecord.isClockAnomaly(..));
        p0.getLastStateBeforeGap();
        new JSONObject(..).put("st", LivenessSessionRecord.getLastStateBeforeGap(..));
        p0.isDozeAtRecovery();
        new JSONObject(..).put("dz", LivenessSessionRecord.isDozeAtRecovery(..));
        p0.isPowerSaveAtRecovery();
        new JSONObject(..).put("ps", LivenessSessionRecord.isPowerSaveAtRecovery(..));
        p0.getBatteryOptExemptAtRecovery();
        new JSONObject(..).put("bx", LivenessSessionRecord.getBatteryOptExemptAtRecovery(..));
        return new JSONObject(..);
    }

    private final LivenessSessionRecord toLivenessRecord(JSONObject p0) {
        p0.getLong("s");
        p0.getLong("l");
        p0.getLong("r");
        p0.getLong("a");
        p0.getLong("u");
        p0.getLong("d");
        p0.optString("reason", "unknown");
        JSONObject.optString(..).getClass();
        p0.getLong("hb");
        p0.optBoolean("clk", 0);
        p0.optString("st", "unknown");
        JSONObject.optString(..).getClass();
        p0.optBoolean("dz", 0);
        p0.optBoolean("ps", 0);
        p0.optBoolean("bx", 0);
        new LivenessSessionRecord(JSONObject.getLong(..), 0, JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.getLong(..), JSONObject.optString(..), JSONObject.getLong(..), JSONObject.optBoolean(..));
        return new LivenessSessionRecord(..);
    }

    private final String todayUtc() {
        System.currentTimeMillis();
        AppLivenessCoordinator.dayUtcOf(System.currentTimeMillis(..), v1);
        return AppLivenessCoordinator.dayUtcOf(..);
    }

    public final void onFlagsLoaded() {
        AppLivenessCoordinator.started.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_9;
        return;
      L_9:
        new AppLivenessCoordinator$onFlagsLoaded$1(0);
        BuildersKt.d(AppLivenessCoordinator.scope, 0, 0, new AppLivenessCoordinator$onFlagsLoaded$1(..), 3);
        return;
    }

    public final void onServiceBoundChanged(boolean p0) {
        AppLivenessCoordinator.started.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_1d;
        AppLivenessCoordinator.suspended.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_11;
      L_11:
        new AppLivenessCoordinator$onServiceBoundChanged$1(p0, 0);
        BuildersKt.d(AppLivenessCoordinator.scope, 0, 0, new AppLivenessCoordinator$onServiceBoundChanged$1(..), 3);
      L_1d:
        return;
    }

    public final void persistNow() {
        AppLivenessCoordinator.started.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_61;
        AppLivenessCoordinator.suspended.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_11;
      L_11:
        AppLivenessCoordinator.restored.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_1a;
      L_1a:
        Function0.invoke();
        Function0.invoke(..).booleanValue();
        SystemClock.elapsedRealtime();
        BubbleVisibilityDailyStore.INSTANCE.sampleServiceBound(Boolean.booleanValue(..), SystemClock.elapsedRealtime(..), v2);
        if (if-eqz(AppLivenessCoordinator.prefs)) goto L_42;
        BubbleVisibilityDailyStore.INSTANCE.serialize();
        AppLivenessCoordinator.prefs.putString("pref_bubble_visibility_daily_state", BubbleVisibilityDailyStore.serialize(..), 1);
      L_42:
        Intrinsics.i("prefs");
        throw 0;
        b.a(0);
      L_50:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_61;
        Result.b(..).getMessage();
        db0.y("persistNow failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_61:
        return;
    }

    public final void requestFlush() {
        AppLivenessCoordinator.started.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_38;
        AppLivenessCoordinator.suspended.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_11;
      L_11:
        SystemClock.elapsedRealtime();
        AtomicLong.get();
        if (if-gez(v4)) goto L_25;
      L_25:
        AtomicLong.compareAndSet(AtomicLong.get(..), v3, SystemClock.elapsedRealtime(..), v1);
        if (if-nez(AtomicLong.compareAndSet(..))) goto L_2c;
      L_2c:
        new AppLivenessCoordinator$requestFlush$1(0);
        BuildersKt.d(AppLivenessCoordinator.scope, 0, 0, new AppLivenessCoordinator$requestFlush$1(..), 3);
      L_38:
        return;
    }

    public final void start(Context p0, SharedPrefsManager p1, Function0 p2, Function0 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        AppLivenessCoordinator.started.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_17;
        return;
      L_17:
        p0.getApplicationContext();
        Context.getApplicationContext(..).getClass();
        appContext = Context.getApplicationContext(..);
        prefs = p1;
        resolveDailyVariant = p2;
        isServiceBound = p3;
        new AppLivenessCoordinator$start$1(0);
        BuildersKt.d(AppLivenessCoordinator.scope, 0, 0, new AppLivenessCoordinator$start$1(..), 3);
        new AppLivenessCoordinator$start$2(0);
        BuildersKt.d(AppLivenessCoordinator.scope, 0, 0, new AppLivenessCoordinator$start$2(..), 3);
        A.addObserver(AppLivenessCoordinator.lifecycleObserver);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AttemptStamp
// ============================================================
package com.wispr.flowapp.sentry;

public final class AttemptStamp {
    public static final int $stable;
    private final String attemptId;
    private final long generation;

    public AttemptStamp(long p0, String p1) {
        p1.getClass();
        new Object();
        generation = p0;
        attemptId = p1;
        return;
    }

    public static AttemptStamp copy$default(AttemptStamp p0, long p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(generation, v2, attemptId);
        return AttemptStamp.copy(..);
    }

    public final long component1() {
        return generation;
    }

    public final String component2() {
        return attemptId;
    }

    public final AttemptStamp copy(long p0, String p1) {
        p1.getClass();
        new AttemptStamp(p0, v2, p1);
        return new AttemptStamp(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        Intrinsics.c(attemptId, attemptId);
        if (if-nez(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        return 1;
    }

    public final String getAttemptId() {
        return attemptId;
    }

    public final long getGeneration() {
        return generation;
    }

    public int hashCode() {
        Long.hashCode(generation, v1);
        attemptId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AttemptStamp(generation=");
        new StringBuilder(..).append(generation, v1);
        new StringBuilder(..).append(", attemptId=");
        new StringBuilder(..).append(attemptId);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AudioAfterCommit
// ============================================================
package com.wispr.flowapp.sentry;

public final class AudioAfterCommit {
    public static final int $stable = 0;
    public static final AudioAfterCommit$Companion Companion = null;
    public static final String SPLIT_MIXED = "mixed";
    public static final String SPLIT_NONE = "none";
    public static final String SPLIT_PENDING = "pending";
    public static final String SPLIT_POST_RELEASE = "post_release";
    public static final String SPLIT_PRE_RELEASE = "pre_release";
    public static final String SPLIT_UNKNOWN = "unknown";
    public static final String TRANSPORT_FAILED = "failed";
    public static final String TRANSPORT_HTTP_FALLBACK = "http_fallback";
    public static final String TRANSPORT_NONE = "none";
    public static final String TRANSPORT_STREAM = "stream";
    private final long droppedMs;
    private final boolean emptyRecording;
    private final Long preReleaseMs;
    private final String split;

    static <clinit>() {
        new AudioAfterCommit$Companion(0);
        Companion = new AudioAfterCommit$Companion(..);
        return;
    }

    public AudioAfterCommit(long p0, Long p1, String p2, boolean p3) {
        p2.getClass();
        new Object();
        droppedMs = p0;
        preReleaseMs = p1;
        split = p2;
        emptyRecording = p3;
        return;
    }

    public AudioAfterCommit(long p0, Long p1, String p2, boolean p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new AudioAfterCommit(p0, v2, p1, p2, 0);
        return;
    }

    public static AudioAfterCommit copy$default(AudioAfterCommit p0, long p1, Long p2, String p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(droppedMs)) goto L_d;
      L_d:
        if (if-eqz(droppedMs)) goto L_14;
      L_14:
        if (if-eqz(droppedMs)) goto L_1b;
      L_1b:
        p0.copy(droppedMs, v2, preReleaseMs, split, emptyRecording);
        return AudioAfterCommit.copy(..);
    }

    public final long component1() {
        return droppedMs;
    }

    public final Long component2() {
        return preReleaseMs;
    }

    public final String component3() {
        return split;
    }

    public final boolean component4() {
        return emptyRecording;
    }

    public final AudioAfterCommit copy(long p0, Long p1, String p2, boolean p3) {
        p2.getClass();
        new AudioAfterCommit(p0, v2, p1, p2, p3);
        return new AudioAfterCommit(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        Intrinsics.c(preReleaseMs, preReleaseMs);
        if (if-nez(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        Intrinsics.c(split, split);
        if (if-nez(Intrinsics.c(..))) goto L_2b;
        return 0;
      L_2b:
        if (if-eq(emptyRecording, emptyRecording)) goto L_32;
        return 0;
      L_32:
        return 1;
    }

    public final long getDroppedMs() {
        return droppedMs;
    }

    public final boolean getEmptyRecording() {
        return emptyRecording;
    }

    public final Long getPreReleaseMs() {
        return preReleaseMs;
    }

    public final String getSplit() {
        return split;
    }

    public int hashCode() {
        Long.hashCode(droppedMs, v1);
        if (if-nez(preReleaseMs)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        xp5.f(Long.hashCode(..), split, 31);
        Boolean.hashCode(emptyRecording);
        return Boolean.hashCode(..);
    }

    public final boolean isDropped() {
        if (if-lez(this)) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public final Map journeyExtra(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new MapBuilder();
        new MapBuilder(..).put("split", split);
        String.valueOf(droppedMs, split);
        new MapBuilder(..).put("after_commit_ms", String.valueOf(..));
        if (if-eqz(preReleaseMs)) goto L_31;
        preReleaseMs.longValue();
        String.valueOf(Number.longValue(..), "after_commit_ms");
        new MapBuilder(..).put("after_commit_pre_release_ms", String.valueOf(..));
      L_31:
        new MapBuilder(..).put("transport", p1);
        String.valueOf(emptyRecording);
        new MapBuilder(..).put("empty_recording", String.valueOf(..));
        new MapBuilder(..).put("arm", p0);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map terminalExtra() {
        new MapBuilder();
        Intrinsics.c(split, "pending");
        if (if-nez(Intrinsics.c(..))) goto L_1a;
        String.valueOf(droppedMs, "pending");
        new MapBuilder(..).put("after_commit_ms", String.valueOf(..));
      L_1a:
        new MapBuilder(..).put("after_commit_split", split);
        if (if-eqz(emptyRecording)) goto L_2c;
        new MapBuilder(..).put("after_commit_empty_recording", "true");
      L_2c:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public String toString() {
        new StringBuilder("AudioAfterCommit(droppedMs=");
        new StringBuilder(..).append(droppedMs, v1);
        new StringBuilder(..).append(", preReleaseMs=");
        new StringBuilder(..).append(preReleaseMs);
        new StringBuilder(..).append(", split=");
        new StringBuilder(..).append(split);
        new StringBuilder(..).append(", emptyRecording=");
        new StringBuilder(..).append(emptyRecording);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final boolean warns(String p0) {
        p0.getClass();
        AudioAfterCommit.isDropped();
        if (if-eqz(AudioAfterCommit.isDropped(..))) goto L_17;
        if (if-eqz(emptyRecording)) goto L_15;
        Intrinsics.c(p0, "http_fallback");
        if (if-nez(Intrinsics.c(..))) goto L_17;
      L_15:
        return 1;
      L_17:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AudioAfterCommitKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class AudioAfterCommitKt {
    public static final Map afterCommitTerminalExtra(DictationAttempt p0, String p1) {
        if (if-eqz(p0)) goto L_22;
        if (if-eqz(p1)) goto L_22;
        p0.getTranscriptionId();
        Intrinsics.c(DictationAttempt.getTranscriptionId(..), p1);
        if (if-nez(Intrinsics.c(..))) goto L_f;
      L_f:
        p0.getAfterCommit();
        if (if-eqz(DictationAttempt.getAfterCommit(..))) goto L_1d;
        DictationAttempt.getAfterCommit(..).terminalExtra();
        if (if-nez(AudioAfterCommit.terminalExtra(..))) goto L_1c;
      L_1c:
        return AudioAfterCommit.terminalExtra(..);
      L_1d:
        c.c();
        return c.c(..);
      L_22:
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AudioSharingMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class AudioSharingMetrics {
    public static final int $stable = 0;
    public static final AudioSharingMetrics INSTANCE = null;
    private static final String METRIC_DECISION = "android.audio_sharing.decision";

    static <clinit>() {
        new AudioSharingMetrics();
        INSTANCE = new AudioSharingMetrics(..);
        return;
    }

    private AudioSharingMetrics() {
        new Object();
        return;
    }

    public final Map buildDecisionTags(String p0, String p1, String p2, String p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Pair("outcome", p0);
        new Pair("reason", p1);
        new Pair("arm", p2);
        new Pair("content", p3);
        new Pair("app_version", p4);
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public void onDecision(String p0, String p1, String p2, String p3) {
        g.z(p0, p1, p2, p3);
        AudioSharingMetrics.buildDecisionTags(p0, p1, p2, p3, "2.8.7");
        SentryStandardTagsKt.emitSentryCount("android.audio_sharing.decision", AudioSharingMetrics.buildDecisionTags(..));
        return;
      L_15:
      L_1a:
        KotlinExtensionKt.tag("android.audio_sharing.decision");
        "android.audio_sharing.decision".getMessage();
        db0.x("audio sharing telemetry emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), "android.audio_sharing.decision");
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AuthSignalMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class AuthSignalMetrics {
    public static final int $stable = 0;
    public static final AuthSignalMetrics INSTANCE = null;
    private static final int LOG_CAP_PER_WINDOW = 30;
    private static final String MESSAGE = "flow_auth_signal";
    private static final String METRIC_LOG_OVERFLOW = "android.auth.signal_log_overflow";
    private static final String METRIC_PREFIX = "android.auth.";
    private static final long STORM_WINDOW_MS = 60000L;
    private static final Map logCaps;

    static <clinit>() {
        new AuthSignalMetrics();
        INSTANCE = new AuthSignalMetrics(..);
        AuthSignalTelemetry$Signal.c();
        ok0.p(AuthSignalTelemetry$Signal.c(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_1c;
      L_1c:
        new LinkedHashMap(16);
        AuthSignalTelemetry$Signal.c(..).iterator();
      L_23:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_41;
        Iterable.iterator(..).next();
        new TelemetryStormCap(60000L, v6, 30, 0, 4, 0);
        new LinkedHashMap(..).put(Iterator.next(..), new TelemetryStormCap(..));
      L_41:
        logCaps = new LinkedHashMap(..);
        return;
    }

    private AuthSignalMetrics() {
        new Object();
        return;
    }

    public final Map buildCounterTags(Map p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Pair("app_version", p1);
        c.k(new Pair(..), p0);
        return c.k(..);
    }

    public final Map buildLogAttributes(AuthSignalTelemetry$Signal p0, Map p1, Long p2, String p3, String p4, String p5) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new MapBuilder();
        AuthSignalMetrics.INSTANCE.signalKey(p0);
        new MapBuilder(..).put("signal", AuthSignalMetrics.signalKey(..));
        new MapBuilder(..).putAll(p1);
        if (if-eqz(p2)) goto L_34;
        p2.longValue();
        String.valueOf(Number.longValue(..), p1);
        new MapBuilder(..).put("duration_ms", String.valueOf(..));
      L_34:
        new MapBuilder(..).put("device_manufacturer", p3);
        new MapBuilder(..).put("android_version", p4);
        new MapBuilder(..).put("app_version", p5);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final String durationMetricName(AuthSignalTelemetry$Signal p0) {
        p0.getClass();
        AuthSignalMetrics.metricName(p0);
        xp5.l(AuthSignalMetrics.metricName(..), "_ms");
        return xp5.l(..);
    }

    public final SentryLogLevel levelFor(boolean p0) {
        if (if-eqz(p0)) goto L_5;
        return SentryLogLevel.WARN;
      L_5:
        return SentryLogLevel.INFO;
    }

    public final String metricName(AuthSignalTelemetry$Signal p0) {
        p0.getClass();
        AuthSignalMetrics.signalKey(p0);
        db0.i("android.auth.", AuthSignalMetrics.signalKey(..));
        return db0.i(..);
    }

    public void onSignal(AuthSignalTelemetry$Signal p0, Map p1, Long p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        AuthSignalMetrics.buildCounterTags(p1, "2.8.7");
        AuthSignalMetrics.metricName(p0);
        SentryStandardTagsKt.emitSentryCount(AuthSignalMetrics.metricName(..), AuthSignalMetrics.buildCounterTags(..));
        if (if-eqz(p2)) goto L_28;
        p2.longValue();
        AuthSignalMetrics.INSTANCE.durationMetricName(p0);
        SentryStandardTagsKt.emitSentryDistribution(AuthSignalMetrics.durationMetricName(..), Number.longValue(..), v2, AuthSignalMetrics.buildCounterTags(..));
      L_28:
        c.d(AuthSignalMetrics.logCaps, AuthSignalMetrics.buildCounterTags(..));
        c.d(..).admit();
        if (if-nez(TelemetryStormCap.admit(..))) goto L_4f;
        AuthSignalMetrics.signalKey(AuthSignalMetrics.buildCounterTags(..));
        new Pair("signal", AuthSignalMetrics.signalKey(..));
        um3.b(new Pair(..));
        AuthSignalMetrics.buildCounterTags(um3.b(..), "2.8.7");
        SentryStandardTagsKt.emitSentryCount("android.auth.signal_log_overflow", AuthSignalMetrics.buildCounterTags(..));
        return;
      L_4f:
        Build.MANUFACTURER.getClass();
        String.valueOf(Build$VERSION.SDK_INT);
        AuthSignalMetrics.buildLogAttributes(AuthSignalMetrics.buildCounterTags(..), "android.auth.signal_log_overflow", "signal", Build.MANUFACTURER, String.valueOf(..), "2.8.7");
        AuthSignalMetrics.levelFor(new Pair(..));
        SentryStandardTagsKt.emitSentryLog(AuthSignalMetrics.levelFor(..), "flow_auth_signal", AuthSignalMetrics.buildLogAttributes(..));
        return;
      L_6d:
      L_72:
        KotlinExtensionKt.tag(AuthSignalMetrics.buildLogAttributes(..));
        Build$VERSION.SDK_INT.getMessage();
        db0.x("auth signal telemetry emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), Build$VERSION.SDK_INT);
        return;
    }

    public final String signalKey(AuthSignalTelemetry$Signal p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return "auth_tab_result";
        return "appsflyer_identity";
        return "workos_session_ended";
        return "workos_primary_result";
        return "error_link_accepted";
        return "error_link_ignored";
        return "deep_link_refused";
        return "request_refresh_timeout";
        return "request_refresh";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AuthStorageMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class AuthStorageMetrics {
    public static final int $stable = 0;
    public static final AuthStorageMetrics INSTANCE = null;
    private static final String MESSAGE = "flow_auth_storage";
    private static final String METRIC_CIPHER_FAILURE = "android.auth.cipher_failure";
    private static final String METRIC_DELETE = "android.auth.session_delete";
    private static final String METRIC_LOG_OVERFLOW = "android.auth.storage_log_overflow";
    private static final String METRIC_MIGRATION = "android.auth.session_migration";
    private static final String METRIC_PRE_SINK_DROPS = "android.auth.storage_pre_sink_drops";
    private static final String METRIC_RESTORE = "android.auth.session_restore";
    private static final String METRIC_WRITE = "android.auth.session_write";
    private static final long STORM_WINDOW_MS = 60000L;
    private static final Map caps;

    static <clinit>() {
        new AuthStorageMetrics();
        INSTANCE = new AuthStorageMetrics(..);
        AuthStorageMetrics$Group.getEntries();
        ok0.p(AuthStorageMetrics$Group.getEntries(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_1c;
      L_1c:
        new LinkedHashMap(16);
        Iterable.iterator();
      L_23:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        Iterable.iterator(..).next();
        Iterator.next(..).getCapPerWindow();
        new TelemetryStormCap(60000L, v6, AuthStorageMetrics$Group.getCapPerWindow(..), 0, 4, 0);
        new LinkedHashMap(..).put(Iterator.next(..), new TelemetryStormCap(..));
      L_43:
        caps = new LinkedHashMap(..);
        return;
    }

    private AuthStorageMetrics() {
        new Object();
        return;
    }

    private final AuthStorageMetrics$Group groupOf(AuthStorageTelemetry$Event p0) {
        p0.ordinal();
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_20;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_1d;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_1d;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_1d;
        if (if-ne(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 5)) goto L_18;
      L_18:
        ra0.d();
        return 0;
      L_1d:
        return AuthStorageMetrics$Group.SESSION;
      L_20:
        return AuthStorageMetrics$Group.MIGRATION;
    }

    private final void putFlags(Map p0, Map p1, String[] p2) {
      L_3:
        if (if-ge(0, this)) goto L_1f;
        p1.get(v2);
        if (if-eqz(Map.get(..))) goto L_14;
        Map.get(..).booleanValue();
      L_14:
      L_15:
        String.valueOf(0);
        p0.put(v2, String.valueOf(..));
      L_1f:
        return;
    }

    private final void record(AuthStorageTelemetry$Event p0, String p1, String p2, Map p3) {
        String.valueOf(Build$VERSION.SDK_INT);
        Build.MANUFACTURER.getClass();
        AuthStorageMetrics.buildCounterTags(p0, p1, p2, p3, Build.MANUFACTURER, String.valueOf(..), "2.8.7");
        SentryStandardTagsKt.emitSentryCount(d, e);
        AuthStorageMetrics.groupOf(p0);
        c.d(AuthStorageMetrics.caps, AuthStorageMetrics.groupOf(..));
        c.d(..).admit();
        if (if-nez(TelemetryStormCap.admit(..))) goto L_56;
        AuthStorageMetrics.groupOf(..).getTag();
        new Pair("group", AuthStorageMetrics$Group.getTag(..));
        new Pair("app_version", "2.8.7");
        c.f(Pair.<init>(..));
        SentryStandardTagsKt.emitSentryCount("android.auth.storage_log_overflow", c.f(..));
        return;
      L_54:
      L_56:
        AuthStorageMetrics.buildAttributes(p0, p1, p2, p3, Build.MANUFACTURER, String.valueOf(..), "2.8.7");
        y3.k();
        AuthStorageMetrics.levelFor(p0, p1, p3);
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_73:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_93;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_93:
        new ArrayList(..).toArray(a4.a(..));
        Arrays.copyOf(Collection.toArray(..), a4.a(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(AuthStorageMetrics.levelFor(..), g.a(..), "flow_auth_storage", 0);
        return;
      L_b6:
        KotlinExtensionKt.tag(0);
        0.getMessage();
        db0.x("auth storage telemetry emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), 0);
        return;
    }

    public final Map buildAttributes(AuthStorageTelemetry$Event p0, String p1, String p2, Map p3, String p4, String p5, String p6) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("event", AuthStorageTelemetry$Event.getKey(..));
        new MapBuilder(..).put("outcome", p1);
        if (if-eqz(p2)) goto L_2f;
        new MapBuilder(..).put("reason", p2);
      L_2f:
        p3.entrySet();
        Map.entrySet(..).iterator();
      L_37:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5b;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).booleanValue();
        String.valueOf(Boolean.booleanValue(..));
        new MapBuilder(..).put(Map$Entry.getKey(..), String.valueOf(..));
      L_5b:
        new MapBuilder(..).put("app_version", p6);
        new MapBuilder(..).put("device_manufacturer", p4);
        new MapBuilder(..).put("android_version", p5);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Pair buildCounterTags(AuthStorageTelemetry$Event p0, String p1, String p2, Map p3, String p4, String p5, String p6) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p0.ordinal();
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_c6;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_a4;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_84;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_64;
        if (if-ne(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 5)) goto L_5f;
        new MapBuilder();
        new MapBuilder(..).put("outcome", p1);
        if (if-nez(p2)) goto L_3b;
      L_3b:
        new MapBuilder(..).put("reason", "other");
        new MapBuilder(..).put("device_manufacturer", p4);
        new MapBuilder(..).put("android_version", p5);
        AuthStorageMetrics.INSTANCE.putFlags(new MapBuilder(..), p3, MapBuilder.put(..));
        new MapBuilder(..).b();
        new Pair("android.auth.cipher_failure", MapBuilder.b(..));
        return new Pair(..);
      L_5f:
        ra0.d();
        return 0;
      L_64:
        new MapBuilder();
        new MapBuilder(..).put("outcome", "android.auth.cipher_failure");
        new MapBuilder(..).put("app_version", p6);
        AuthStorageMetrics.INSTANCE.putFlags(new MapBuilder(..), p3, MapBuilder.put(..));
        new MapBuilder(..).b();
        new Pair("android.auth.session_delete", MapBuilder.b(..));
        return new Pair(..);
      L_84:
        new MapBuilder();
        new MapBuilder(..).put("outcome", "android.auth.session_delete");
        new MapBuilder(..).put("app_version", p6);
        AuthStorageMetrics.INSTANCE.putFlags(new MapBuilder(..), p3, MapBuilder.put(..));
        new MapBuilder(..).b();
        new Pair("android.auth.session_write", MapBuilder.b(..));
        return new Pair(..);
      L_a4:
        new MapBuilder();
        new MapBuilder(..).put("outcome", "android.auth.session_write");
        new MapBuilder(..).put("app_version", p6);
        AuthStorageMetrics.INSTANCE.putFlags(new MapBuilder(..), p3, MapBuilder.put(..));
        new MapBuilder(..).b();
        new Pair("android.auth.session_restore", MapBuilder.b(..));
        return new Pair(..);
      L_c6:
        new MapBuilder();
        new MapBuilder(..).put("outcome", "android.auth.session_restore");
        new MapBuilder(..).put("app_version", p6);
        AuthStorageMetrics.INSTANCE.putFlags(new MapBuilder(..), p3, MapBuilder.put(..));
        new MapBuilder(..).b();
        new Pair("android.auth.session_migration", MapBuilder.b(..));
        return new Pair(..);
    }

    public final String capGroupTag(AuthStorageTelemetry$Event p0) {
        p0.getClass();
        AuthStorageMetrics.groupOf(p0);
        AuthStorageMetrics.groupOf(..).getTag();
        return AuthStorageMetrics$Group.getTag(..);
    }

    public final SentryLogLevel levelFor(AuthStorageTelemetry$Event p0, String p1, Map p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.ordinal();
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_5b;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_44;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_36;
        if (if-eq(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_28;
        if (if-ne(AuthStorageMetrics$WhenMappings.$EnumSwitchMapping$0, 5)) goto L_23;
        return SentryLogLevel.WARN;
      L_23:
        ra0.d();
        return 0;
      L_28:
        Intrinsics.c(p1, "deleted");
        if (if-eqz(Intrinsics.c(..))) goto L_33;
        return SentryLogLevel.INFO;
      L_33:
        return SentryLogLevel.WARN;
      L_36:
        Intrinsics.c(p1, "stored");
        if (if-eqz(Intrinsics.c(..))) goto L_41;
        return SentryLogLevel.INFO;
      L_41:
        return SentryLogLevel.WARN;
      L_44:
        Intrinsics.c(p1, "restored");
        if (if-nez(Intrinsics.c(..))) goto L_58;
        Intrinsics.c(p1, "absent");
        if (if-eqz(Intrinsics.c(..))) goto L_55;
      L_55:
        return SentryLogLevel.WARN;
      L_58:
        return SentryLogLevel.INFO;
      L_5b:
        p2.get("unmatched_sb_key");
        Intrinsics.c(Map.get(..), Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_6c;
        return SentryLogLevel.WARN;
      L_6c:
        p2.get("purge_failed");
        Intrinsics.c(Map.get(..), Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_7b;
        return SentryLogLevel.WARN;
      L_7b:
        Intrinsics.c(p1, "claim_failed");
        if (if-nez(Intrinsics.c(..))) goto L_8f;
        Intrinsics.c(p1, "import_write_failed");
        if (if-eqz(Intrinsics.c(..))) goto L_8c;
      L_8c:
        return SentryLogLevel.INFO;
      L_8f:
        return SentryLogLevel.WARN;
    }

    public void onEvent(AuthStorageTelemetry$Event p0, String p1, String p2, Map p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        AuthStorageMetrics.record(p0, p1, p2, p3);
        return;
    }

    public void onPreSinkDrops(int p0) {
        new Pair("app_version", "2.8.7");
        um3.b(new Pair(..));
        SentryStandardTagsKt.emitSentryDistribution("android.auth.storage_pre_sink_drops", this, p0, um3.b(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BoundIntegral
// ============================================================
package com.wispr.flowapp.sentry;

final class BoundIntegral {
    private final long anchorElapsedMs;
    private final boolean bound;
    private final long boundMs;
    private final boolean observed;
    private final long unboundMs;

    public BoundIntegral(boolean p0, long p1, long p2, long p3, boolean p4) {
        new Object();
        bound = p0;
        anchorElapsedMs = p1;
        boundMs = p2;
        unboundMs = p3;
        observed = p4;
        return;
    }

    public BoundIntegral(boolean p0, long p1, long p2, long p3, boolean p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(v0)) goto L_d;
      L_6:
      L_d:
      L_10:
        new BoundIntegral(p0, p1, v4, p2, v6, p3, v8, p4);
        return;
    }

    public static BoundIntegral copy$default(BoundIntegral p0, boolean p1, long p2, long p3, long p4, boolean p5, int p6, Object p7) {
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
        p0.copy(bound, anchorElapsedMs, v5, boundMs, v7, unboundMs, p6, observed);
        return BoundIntegral.copy(..);
    }

    public final boolean component1() {
        return bound;
    }

    public final long component2() {
        return anchorElapsedMs;
    }

    public final long component3() {
        return boundMs;
    }

    public final long component4() {
        return unboundMs;
    }

    public final boolean component5() {
        return observed;
    }

    public final BoundIntegral copy(boolean p0, long p1, long p2, long p3, boolean p4) {
        new BoundIntegral(p0, p1, v3, p2, v5, p3, v7, p4);
        return new BoundIntegral(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(bound, bound)) goto L_13;
        return 0;
      L_13:
        if (if-eqz(bound)) goto L_1c;
        return 0;
      L_1c:
        if (if-eqz(bound)) goto L_25;
        return 0;
      L_25:
        if (if-eqz(bound)) goto L_2e;
        return 0;
      L_2e:
        if (if-eq(observed, observed)) goto L_35;
        return 0;
      L_35:
        return 1;
    }

    public final long getAnchorElapsedMs() {
        return anchorElapsedMs;
    }

    public final boolean getBound() {
        return bound;
    }

    public final long getBoundMs() {
        return boundMs;
    }

    public final boolean getObserved() {
        return observed;
    }

    public final long getUnboundMs() {
        return unboundMs;
    }

    public int hashCode() {
        Boolean.hashCode(bound);
        sx2.b(Boolean.hashCode(..), 31, anchorElapsedMs, v3);
        sx2.b(sx2.b(..), 31, boundMs, v3);
        sx2.b(sx2.b(..), 31, unboundMs, v3);
        Boolean.hashCode(observed);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BoundIntegral(bound=");
        new StringBuilder(..).append(bound);
        new StringBuilder(..).append(", anchorElapsedMs=");
        new StringBuilder(..).append(anchorElapsedMs, v2);
        g.C(new StringBuilder(..), ", boundMs=", boundMs, v4, ", unboundMs=");
        new StringBuilder(..).append(unboundMs, v6);
        new StringBuilder(..).append(", observed=");
        new StringBuilder(..).append(observed);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleAppCounters
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleAppCounters {
    public static final int $stable = 0;
    private static final BubbleAppCounters$Companion Companion = null;
    public static final int RENDER_PERSIST_SAMPLES = 16;
    public static final int RENDER_SAMPLE_CAP = 128;
    private final AtomicLong bubbleShown;
    private final Map fails;
    private final AtomicLong focusEligible;
    private final AtomicLong focusSuppressed;
    private final List renderSamples;
    private long renderSeen;
    private final Random rng;
    private final String surfaceClass;

    static <clinit>() {
        new BubbleAppCounters$Companion(0);
        Companion = new BubbleAppCounters$Companion(..);
        $stable = 8;
        return;
    }

    public BubbleAppCounters(String p0) {
        p0.getClass();
        new Object();
        surfaceClass = p0;
        new AtomicLong(0L, v1);
        focusEligible = new AtomicLong(..);
        new AtomicLong(0L, v1);
        bubbleShown = new AtomicLong(..);
        new AtomicLong(0L, v1);
        focusSuppressed = new AtomicLong(..);
        BubbleFailBucket.getEntries();
        ok0.p(BubbleFailBucket.getEntries(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_34;
      L_34:
        new LinkedHashMap(16);
        BubbleFailBucket.getEntries(..).iterator();
      L_3b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        new AtomicLong(0L, v1);
        new LinkedHashMap(..).put(Iterator.next(..), new AtomicLong(..));
      L_51:
        fails = new LinkedHashMap(..);
        new ArrayList(128);
        Collections.synchronizedList(new ArrayList(..));
        renderSamples = Collections.synchronizedList(..);
        new Random();
        rng = new Random(..);
        return;
    }

    private final int percentileOf(List p0, double p1) {
        p0.size();
        p0.size();
        ny4.f(List.size(..), 0, List.size(..));
        p0.get(ny4.f(..));
        List.get(..).intValue();
        return Number.intValue(..);
    }

    public final long failTotal() {
        fails.values();
        Map.values(..).iterator();
      L_e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_20;
        Iterable.iterator(..).next();
        Iterator.next(..).get();
      L_20:
        return 0L;
    }

    public final AtomicLong getBubbleShown() {
        return bubbleShown;
    }

    public final Map getFails() {
        return fails;
    }

    public final AtomicLong getFocusEligible() {
        return focusEligible;
    }

    public final AtomicLong getFocusSuppressed() {
        return focusSuppressed;
    }

    public final String getSurfaceClass() {
        return surfaceClass;
    }

    public final void recordRender(int p0) {
        renderSamples.getClass();
        renderSeen = renderSeen;
        renderSamples.size();
        if (if-ge(List.size(..), 128)) goto L_23;
        Integer.valueOf(p0);
        renderSamples.add(Integer.valueOf(..));
      L_23:
        rng.nextDouble();
        if (if-gez(128L)) goto L_3e;
        Integer.valueOf(Integer.valueOf(..));
        renderSamples.set(Random.nextDouble(..), Integer.valueOf(..));
      L_3e:
        return;
      L_40:
        throw renderSamples;
    }

    public final Pair renderPercentiles() {
        Integer.valueOf(-1);
        renderSamples.getClass();
        renderSamples.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_1a;
        new Pair(Integer.valueOf(..), Integer.valueOf(..));
        return new Pair(..);
      L_1a:
        renderSamples.getClass();
        CollectionsKt.h0(renderSamples);
        new Pair(..).percentileOf(CollectionsKt.h0(..), Color(0x3FE00000), v3);
        Integer.valueOf(BubbleAppCounters.percentileOf(..));
        new Pair(..).percentileOf(CollectionsKt.h0(..), 0.95, v4);
        Integer.valueOf(BubbleAppCounters.percentileOf(..));
        new Pair(Integer.valueOf(..), Integer.valueOf(..));
        return new Pair(..);
        throw Integer.valueOf(..);
    }

    public final List renderSampleSnapshot() {
        renderSamples.getClass();
        renderSamples.size();
        if (if-gt(List.size(..), 16)) goto L_1c;
        renderSamples.getClass();
        CollectionsKt.n0(renderSamples);
      L_1c:
        CollectionsKt.n0(..).getClass();
        a.d(CollectionsKt.n0(..));
        CollectionsKt.j0(a.d(..), 16);
      L_27:
        return CollectionsKt.j0(..);
      L_29:
        throw CollectionsKt.j0(..);
    }

    public final void seedRenderSamples(List p0) {
        p0.getClass();
        renderSamples.getClass();
        renderSamples.clear();
        CollectionsKt.j0(p0, 128);
        renderSamples.addAll(CollectionsKt.j0(..));
        renderSamples.size();
        renderSeen = renderSamples;
        return;
        throw this;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleAppRow
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleAppRow {
    public static final int $stable = 8;
    private final long bubbleShown;
    private final Map fails;
    private final long focusEligible;
    private final long focusSuppressed;
    private final String packageName;
    private final int renderP50Ms;
    private final int renderP95Ms;
    private final String surfaceClass;

    public BubbleAppRow(String p0, String p1, long p2, long p3, int p4, int p5, Map p6, long p7) {
        p0.getClass();
        p1.getClass();
        p6.getClass();
        new Object();
        packageName = p0;
        surfaceClass = p1;
        focusEligible = p2;
        bubbleShown = p3;
        renderP50Ms = p4;
        renderP95Ms = p5;
        fails = p6;
        focusSuppressed = p7;
        return;
    }

    public BubbleAppRow(String p0, String p1, long p2, long p3, int p4, int p5, Map p6, long p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p8)) goto L_18;
      L_9:
      L_18:
      L_1b:
        new BubbleAppRow(p0, p1, p2, v6, p3, v8, p4, p5, p6, p7, v13);
        return;
    }

    public static BubbleAppRow copy$default(BubbleAppRow p0, String p1, String p2, long p3, long p4, int p5, int p6, Map p7, long p8, int p9, Object p10) {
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
        p0.copy(packageName, surfaceClass, focusEligible, v6, bubbleShown, renderP95Ms, renderP50Ms, renderP95Ms, fails, focusSuppressed, p10);
        return BubbleAppRow.copy(..);
    }

    public final String component1() {
        return packageName;
    }

    public final String component2() {
        return surfaceClass;
    }

    public final long component3() {
        return focusEligible;
    }

    public final long component4() {
        return bubbleShown;
    }

    public final int component5() {
        return renderP50Ms;
    }

    public final int component6() {
        return renderP95Ms;
    }

    public final Map component7() {
        return fails;
    }

    public final long component8() {
        return focusSuppressed;
    }

    public final BubbleAppRow copy(String p0, String p1, long p2, long p3, int p4, int p5, Map p6, long p7) {
        p0.getClass();
        p1.getClass();
        p6.getClass();
        new BubbleAppRow(p0, p1, p2, v4, p3, v6, p4, p5, p6, p7, v11);
        return new BubbleAppRow(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(packageName, packageName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(surfaceClass, surfaceClass);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eqz(Intrinsics.c(..))) goto L_2b;
        return 0;
      L_2b:
        if (if-eqz(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        if (if-eq(renderP50Ms, renderP50Ms)) goto L_3b;
        return 0;
      L_3b:
        if (if-eq(renderP95Ms, renderP95Ms)) goto L_42;
        return 0;
      L_42:
        Intrinsics.c(fails, fails);
        if (if-nez(Intrinsics.c(..))) goto L_4d;
        return 0;
      L_4d:
        if (if-eqz(focusSuppressed)) goto L_56;
        return 0;
      L_56:
        return 1;
    }

    public final long getBubbleShown() {
        return bubbleShown;
    }

    public final Map getFails() {
        return fails;
    }

    public final long getFocusEligible() {
        return focusEligible;
    }

    public final long getFocusSuppressed() {
        return focusSuppressed;
    }

    public final String getPackageName() {
        return packageName;
    }

    public final int getRenderP50Ms() {
        return renderP50Ms;
    }

    public final int getRenderP95Ms() {
        return renderP95Ms;
    }

    public final String getSurfaceClass() {
        return surfaceClass;
    }

    public int hashCode() {
        packageName.hashCode();
        xp5.f(String.hashCode(..), surfaceClass, 31);
        sx2.b(xp5.f(..), 31, focusEligible, v3);
        sx2.b(sx2.b(..), 31, bubbleShown, v3);
        sx2.a(renderP50Ms, sx2.b(..), 31);
        sx2.a(renderP95Ms, sx2.a(..), 31);
        xp5.h(fails, sx2.a(..), 31);
        Long.hashCode(focusSuppressed, fails);
        return Long.hashCode(..);
    }

    public String toString() {
        g.m("BubbleAppRow(packageName=", packageName, ", surfaceClass=", surfaceClass, ", focusEligible=");
        g.m(..).append(focusEligible, v3);
        g.C(g.m(..), ", bubbleShown=", bubbleShown, v5, ", renderP50Ms=");
        db0.z(g.m(..), renderP50Ms, ", renderP95Ms=", renderP95Ms, ", fails=");
        g.m(..).append(fails);
        g.m(..).append(", focusSuppressed=");
        g.m(..).append(focusSuppressed, v10);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleAttachFailureKind
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleAttachFailureKind extends Enum {
    private static final qm1 $ENTRIES;
    private static final BubbleAttachFailureKind[] $VALUES;
    public static final BubbleAttachFailureKind ILLEGAL_ARGUMENT;
    public static final BubbleAttachFailureKind ILLEGAL_STATE;
    public static final BubbleAttachFailureKind SECURITY;
    private final String tag;

    private static final BubbleAttachFailureKind[] $values() {
        return v0;
    }

    static <clinit>() {
        new BubbleAttachFailureKind("ILLEGAL_STATE", 0, "illegal_state");
        ILLEGAL_STATE = new BubbleAttachFailureKind(..);
        new BubbleAttachFailureKind("ILLEGAL_ARGUMENT", 1, "illegal_argument");
        ILLEGAL_ARGUMENT = new BubbleAttachFailureKind(..);
        new BubbleAttachFailureKind("SECURITY", 2, "security");
        SECURITY = new BubbleAttachFailureKind(..);
        BubbleAttachFailureKind.$values();
        $VALUES = BubbleAttachFailureKind.$values(..);
        a.a(BubbleAttachFailureKind.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private BubbleAttachFailureKind(String p0, int p1, String p2) {
        new Enum(p0, p1);
        tag = p2;
        return;
    }

    public static qm1 getEntries() {
        return BubbleAttachFailureKind.$ENTRIES;
    }

    public static BubbleAttachFailureKind valueOf(String p0) {
        Enum.valueOf(BubbleAttachFailureKind.class, p0);
        return Enum.valueOf(..);
    }

    public static BubbleAttachFailureKind[] values() {
        BubbleAttachFailureKind.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getTag() {
        return tag;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleDeviceCounters
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleDeviceCounters {
    public static final int $stable;
    private final long focusEligibleTotal;
    private final long focusSuppressed;
    private final long ghostEpisodes;
    private final long msGhost;
    private final long msServiceBound;
    private final long msServiceUnbound;
    private final long pendingDaysDropped;

    public BubbleDeviceCounters(long p0, long p1, long p2, long p3, long p4, long p5, long p6) {
        new Object();
        msServiceBound = p0;
        msServiceUnbound = p1;
        focusSuppressed = p2;
        focusEligibleTotal = p3;
        pendingDaysDropped = p4;
        msGhost = p5;
        ghostEpisodes = p6;
        return;
    }

    public BubbleDeviceCounters(long p0, long p1, long p2, long p3, long p4, long p5, long p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_a:
        if (if-eqz(v0)) goto L_10;
      L_10:
      L_12:
        if (if-eqz(v0)) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(v0)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(v0)) goto L_2f;
      L_28:
      L_2f:
      L_32:
        new BubbleDeviceCounters(p0, v5, p1, v7, p2, v9, p3, v11, p4, v13, p5, v15, p6, v17);
        return;
    }

    public static BubbleDeviceCounters copy$default(BubbleDeviceCounters p0, long p1, long p2, long p3, long p4, long p5, long p6, long p7, int p8, Object p9) {
        if (if-eqz(v0)) goto L_7;
      L_7:
      L_8:
        if (if-eqz(v2)) goto L_f;
      L_f:
      L_11:
        if (if-eqz(v4)) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(v6)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(v8)) goto L_2a;
      L_2a:
      L_2c:
        if (if-eqz(v10)) goto L_33;
      L_33:
      L_35:
        if (if-eqz(v12)) goto L_4b;
      L_3d:
      L_4b:
      L_4e:
        p0.copy(p1, p2, p2, p3, p3, p4, p4, p5, p5, p6, p6, p7, p7, p8);
        return BubbleDeviceCounters.copy(..);
    }

    public final long component1() {
        return msServiceBound;
    }

    public final long component2() {
        return msServiceUnbound;
    }

    public final long component3() {
        return focusSuppressed;
    }

    public final long component4() {
        return focusEligibleTotal;
    }

    public final long component5() {
        return pendingDaysDropped;
    }

    public final long component6() {
        return msGhost;
    }

    public final long component7() {
        return ghostEpisodes;
    }

    public final BubbleDeviceCounters copy(long p0, long p1, long p2, long p3, long p4, long p5, long p6) {
        new BubbleDeviceCounters(p0, v2, p1, v4, p2, v6, p3, v8, p4, v10, p5, v12, p6, v14);
        return new BubbleDeviceCounters(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        if (if-eqz(v1)) goto L_1e;
        return 0;
      L_1e:
        if (if-eqz(v1)) goto L_27;
        return 0;
      L_27:
        if (if-eqz(v1)) goto L_30;
        return 0;
      L_30:
        if (if-eqz(v1)) goto L_39;
        return 0;
      L_39:
        if (if-eqz(v1)) goto L_42;
        return 0;
      L_42:
        if (if-eqz(ghostEpisodes)) goto L_4b;
        return 0;
      L_4b:
        return 1;
    }

    public final long getFocusEligibleTotal() {
        return focusEligibleTotal;
    }

    public final long getFocusSuppressed() {
        return focusSuppressed;
    }

    public final long getGhostEpisodes() {
        return ghostEpisodes;
    }

    public final long getMsGhost() {
        return msGhost;
    }

    public final long getMsServiceBound() {
        return msServiceBound;
    }

    public final long getMsServiceUnbound() {
        return msServiceUnbound;
    }

    public final long getPendingDaysDropped() {
        return pendingDaysDropped;
    }

    public int hashCode() {
        Long.hashCode(msServiceBound, v1);
        sx2.b(Long.hashCode(..), 31, msServiceUnbound, v3);
        sx2.b(sx2.b(..), 31, focusSuppressed, v3);
        sx2.b(sx2.b(..), 31, focusEligibleTotal, v3);
        sx2.b(sx2.b(..), 31, pendingDaysDropped, v3);
        sx2.b(sx2.b(..), 31, msGhost, v3);
        Long.hashCode(ghostEpisodes, msGhost);
        return Long.hashCode(..);
    }

    public String toString() {
        xp5.p(msServiceBound, v1, "BubbleDeviceCounters(msServiceBound=", ", msServiceUnbound=");
        xp5.p(..).append(msServiceUnbound, v3);
        g.C(xp5.p(..), ", focusSuppressed=", focusSuppressed, v5, ", focusEligibleTotal=");
        xp5.p(..).append(focusEligibleTotal, v7);
        g.C(xp5.p(..), ", pendingDaysDropped=", pendingDaysDropped, v9, ", msGhost=");
        xp5.p(..).append(msGhost, v11);
        xp5.p(..).append(", ghostEpisodes=");
        xp5.p(..).append(ghostEpisodes, v13);
        xp5.p(..).append(")");
        xp5.p(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleFailBucket
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleFailBucket extends Enum {
    private static final qm1 $ENTRIES;
    private static final BubbleFailBucket[] $VALUES;
    public static final BubbleFailBucket NEVER_VISIBLE;
    public static final BubbleFailBucket OVERLAY_OP_DENIED;
    public static final BubbleFailBucket SERVICE_UNBOUND;
    public static final BubbleFailBucket WINDOW_ADD_THREW;
    private final String key;

    private static final BubbleFailBucket[] $values() {
        return v0;
    }

    static <clinit>() {
        new BubbleFailBucket("SERVICE_UNBOUND", 0, "fail_service_unbound");
        SERVICE_UNBOUND = new BubbleFailBucket(..);
        new BubbleFailBucket("OVERLAY_OP_DENIED", 1, "fail_overlay_op_denied");
        OVERLAY_OP_DENIED = new BubbleFailBucket(..);
        new BubbleFailBucket("WINDOW_ADD_THREW", 2, "fail_window_add_threw");
        WINDOW_ADD_THREW = new BubbleFailBucket(..);
        new BubbleFailBucket("NEVER_VISIBLE", 3, "fail_never_visible");
        NEVER_VISIBLE = new BubbleFailBucket(..);
        BubbleFailBucket.$values();
        $VALUES = BubbleFailBucket.$values(..);
        a.a(BubbleFailBucket.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private BubbleFailBucket(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return BubbleFailBucket.$ENTRIES;
    }

    public static BubbleFailBucket valueOf(String p0) {
        Enum.valueOf(BubbleFailBucket.class, p0);
        return Enum.valueOf(..);
    }

    public static BubbleFailBucket[] values() {
        BubbleFailBucket.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleMissReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleMissReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final BubbleMissReason[] $VALUES;
    public static final BubbleMissReason ADD_VIEW_FAILED;
    public static final BubbleMissReason ALPHA_ZERO;
    public static final BubbleMissReason DETACHED;
    public static final BubbleMissReason INELIGIBLE;
    public static final BubbleMissReason NONE;
    public static final BubbleMissReason NO_OVERLAY_PERMISSION;
    public static final BubbleMissReason RENDER_UNCONFIRMED;
    public static final BubbleMissReason SNAPSHOT_ERROR;
    public static final BubbleMissReason SNOOZED;
    public static final BubbleMissReason SUPERSEDED;
    public static final BubbleMissReason TEARDOWN;
    private final String tag;

    private static final BubbleMissReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new BubbleMissReason("NONE", 0, "none");
        NONE = new BubbleMissReason(..);
        new BubbleMissReason("INELIGIBLE", 1, "ineligible");
        INELIGIBLE = new BubbleMissReason(..);
        new BubbleMissReason("NO_OVERLAY_PERMISSION", 2, "no_overlay_permission");
        NO_OVERLAY_PERMISSION = new BubbleMissReason(..);
        new BubbleMissReason("SNOOZED", 3, "snoozed");
        SNOOZED = new BubbleMissReason(..);
        new BubbleMissReason("ADD_VIEW_FAILED", 4, "add_view_failed");
        ADD_VIEW_FAILED = new BubbleMissReason(..);
        new BubbleMissReason("SUPERSEDED", 5, "superseded");
        SUPERSEDED = new BubbleMissReason(..);
        new BubbleMissReason("DETACHED", 6, "detached");
        DETACHED = new BubbleMissReason(..);
        new BubbleMissReason("ALPHA_ZERO", 7, "alpha_zero");
        ALPHA_ZERO = new BubbleMissReason(..);
        new BubbleMissReason("TEARDOWN", 8, "teardown");
        TEARDOWN = new BubbleMissReason(..);
        new BubbleMissReason("SNAPSHOT_ERROR", 9, "snapshot_error");
        SNAPSHOT_ERROR = new BubbleMissReason(..);
        new BubbleMissReason("RENDER_UNCONFIRMED", 10, "render_unconfirmed");
        RENDER_UNCONFIRMED = new BubbleMissReason(..);
        BubbleMissReason.$values();
        $VALUES = BubbleMissReason.$values(..);
        a.a(BubbleMissReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private BubbleMissReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        tag = p2;
        return;
    }

    public static qm1 getEntries() {
        return BubbleMissReason.$ENTRIES;
    }

    public static BubbleMissReason valueOf(String p0) {
        Enum.valueOf(BubbleMissReason.class, p0);
        return Enum.valueOf(..);
    }

    public static BubbleMissReason[] values() {
        BubbleMissReason.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getTag() {
        return tag;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleOpportunity
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleOpportunity {
    public static final int $stable;
    private final String epochId;
    private final String flowState;
    private final long openedAtMs;
    private final String packageName;
    private final long seq;
    private final String transcriptionId;

    public BubbleOpportunity(String p0, long p1, String p2, String p3, long p4, String p5) {
        p0.getClass();
        p2.getClass();
        new Object();
        epochId = p0;
        seq = p1;
        flowState = p2;
        packageName = p3;
        openedAtMs = p4;
        transcriptionId = p5;
        return;
    }

    public BubbleOpportunity(String p0, long p1, String p2, String p3, long p4, String p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(v0)) goto L_e;
      L_6:
      L_e:
      L_11:
        new BubbleOpportunity(p0, p1, v4, p2, p3, p4, v8, p5);
        return;
    }

    public static BubbleOpportunity copy$default(BubbleOpportunity p0, String p1, long p2, String p3, String p4, long p5, String p6, int p7, Object p8) {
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
        p0.copy(epochId, seq, packageName, flowState, packageName, openedAtMs, p7, transcriptionId);
        return BubbleOpportunity.copy(..);
    }

    public final String component1() {
        return epochId;
    }

    public final long component2() {
        return seq;
    }

    public final String component3() {
        return flowState;
    }

    public final String component4() {
        return packageName;
    }

    public final long component5() {
        return openedAtMs;
    }

    public final String component6() {
        return transcriptionId;
    }

    public final BubbleOpportunity copy(String p0, long p1, String p2, String p3, long p4, String p5) {
        p0.getClass();
        p2.getClass();
        new BubbleOpportunity(p0, p1, v3, p2, p3, p4, v7, p5);
        return new BubbleOpportunity(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(epochId, epochId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        Intrinsics.c(flowState, flowState);
        if (if-nez(Intrinsics.c(..))) goto L_2b;
        return 0;
      L_2b:
        Intrinsics.c(packageName, packageName);
        if (if-nez(Intrinsics.c(..))) goto L_36;
        return 0;
      L_36:
        if (if-eqz(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(transcriptionId, transcriptionId);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        return 1;
    }

    public final String getEpochId() {
        return epochId;
    }

    public final String getFlowState() {
        return flowState;
    }

    public final long getOpenedAtMs() {
        return openedAtMs;
    }

    public final String getPackageName() {
        return packageName;
    }

    public final long getSeq() {
        return seq;
    }

    public final String getTranscriptionId() {
        return transcriptionId;
    }

    public int hashCode() {
        epochId.hashCode();
        sx2.b(String.hashCode(..), 31, seq, v3);
        xp5.f(sx2.b(..), flowState, 31);
        if (if-nez(packageName)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        sx2.b(xp5.f(..), 31, openedAtMs, v5);
        if (if-nez(transcriptionId)) goto L_2d;
      L_2d:
        transcriptionId.hashCode();
      L_31:
        return sx2.b(..);
    }

    public String toString() {
        new StringBuilder("BubbleOpportunity(epochId=");
        new StringBuilder(..).append(epochId);
        new StringBuilder(..).append(", seq=");
        new StringBuilder(..).append(seq, v2);
        xp5.x(new StringBuilder(..), ", flowState=", flowState, ", packageName=", packageName);
        g.C(new StringBuilder(..), ", openedAtMs=", openedAtMs, v6, ", transcriptionId=");
        db0.o(new StringBuilder(..), transcriptionId, ")");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleOpportunityResult
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleOpportunityResult {
    public static final int $stable;
    private final BubbleAttachFailureKind attachFailure;
    private final Long deadlineOverrunMs;
    private final long elapsedMs;
    private final BubbleOpportunity opportunity;
    private final BubbleVisibilityOutcome outcome;
    private final BubbleMissReason reason;
    private final boolean renderConfirmed;

    public BubbleOpportunityResult(BubbleOpportunity p0, BubbleVisibilityOutcome p1, BubbleMissReason p2, boolean p3, long p4, Long p5, BubbleAttachFailureKind p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        opportunity = p0;
        outcome = p1;
        reason = p2;
        renderConfirmed = p3;
        elapsedMs = p4;
        deadlineOverrunMs = p5;
        attachFailure = p6;
        return;
    }

    public static BubbleOpportunityResult copy$default(BubbleOpportunityResult p0, BubbleOpportunity p1, BubbleVisibilityOutcome p2, BubbleMissReason p3, boolean p4, long p5, Long p6, BubbleAttachFailureKind p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(opportunity, outcome, reason, renderConfirmed, elapsedMs, attachFailure, deadlineOverrunMs, attachFailure);
        return BubbleOpportunityResult.copy(..);
    }

    public final BubbleOpportunity component1() {
        return opportunity;
    }

    public final BubbleVisibilityOutcome component2() {
        return outcome;
    }

    public final BubbleMissReason component3() {
        return reason;
    }

    public final boolean component4() {
        return renderConfirmed;
    }

    public final long component5() {
        return elapsedMs;
    }

    public final Long component6() {
        return deadlineOverrunMs;
    }

    public final BubbleAttachFailureKind component7() {
        return attachFailure;
    }

    public final BubbleOpportunityResult copy(BubbleOpportunity p0, BubbleVisibilityOutcome p1, BubbleMissReason p2, boolean p3, long p4, Long p5, BubbleAttachFailureKind p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new BubbleOpportunityResult(p0, p1, p2, p3, p4, v6, p5, p6);
        return new BubbleOpportunityResult(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(opportunity, opportunity);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(outcome, outcome)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(reason, reason)) goto L_25;
        return 0;
      L_25:
        if (if-eq(renderConfirmed, renderConfirmed)) goto L_2c;
        return 0;
      L_2c:
        if (if-eqz(renderConfirmed)) goto L_35;
        return 0;
      L_35:
        Intrinsics.c(deadlineOverrunMs, deadlineOverrunMs);
        if (if-nez(Intrinsics.c(..))) goto L_40;
        return 0;
      L_40:
        if (if-eq(attachFailure, attachFailure)) goto L_47;
        return 0;
      L_47:
        return 1;
    }

    public final BubbleAttachFailureKind getAttachFailure() {
        return attachFailure;
    }

    public final Long getDeadlineOverrunMs() {
        return deadlineOverrunMs;
    }

    public final long getElapsedMs() {
        return elapsedMs;
    }

    public final BubbleOpportunity getOpportunity() {
        return opportunity;
    }

    public final BubbleVisibilityOutcome getOutcome() {
        return outcome;
    }

    public final BubbleMissReason getReason() {
        return reason;
    }

    public final boolean getRenderConfirmed() {
        return renderConfirmed;
    }

    public int hashCode() {
        opportunity.hashCode();
        outcome.hashCode();
        reason.hashCode();
        xp5.e(Object.hashCode(..), 31, renderConfirmed);
        sx2.b(xp5.e(..), 31, elapsedMs, v3);
        if (if-nez(deadlineOverrunMs)) goto L_2c;
      L_2c:
        0.hashCode();
      L_30:
        if (if-nez(attachFailure)) goto L_37;
      L_37:
        attachFailure.hashCode();
      L_3b:
        return sx2.b(..);
    }

    public String toString() {
        new StringBuilder("BubbleOpportunityResult(opportunity=");
        new StringBuilder(..).append(opportunity);
        new StringBuilder(..).append(", outcome=");
        new StringBuilder(..).append(outcome);
        new StringBuilder(..).append(", reason=");
        new StringBuilder(..).append(reason);
        new StringBuilder(..).append(", renderConfirmed=");
        new StringBuilder(..).append(renderConfirmed);
        new StringBuilder(..).append(", elapsedMs=");
        new StringBuilder(..).append(elapsedMs, v5);
        new StringBuilder(..).append(", deadlineOverrunMs=");
        new StringBuilder(..).append(deadlineOverrunMs);
        new StringBuilder(..).append(", attachFailure=");
        new StringBuilder(..).append(attachFailure);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleSurfaceClassifier
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleSurfaceClassifier {
    public static final int $stable;
    public static final BubbleSurfaceClassifier INSTANCE;

    static <clinit>() {
        new BubbleSurfaceClassifier();
        INSTANCE = new BubbleSurfaceClassifier(..);
        return;
    }

    private BubbleSurfaceClassifier() {
        new Object();
        return;
    }

    public final String classify(String p0) {
        if (if-eqz(p0)) goto L_40;
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_9;
      L_9:
        p0.equals("com.android.systemui");
        if (if-eqz(Object.equals(..))) goto L_12;
      L_12:
        StringsKt.F(p0, "launcher", 0);
        if (if-eqz(StringsKt.F(..))) goto L_1c;
        return "launcher";
      L_1c:
        d.m(p0, ".settings", 0);
        if (if-nez(d.m(..))) goto L_3d;
        p0.equals("com.android.settings");
        if (if-eqz(Object.equals(..))) goto L_2d;
      L_2d:
        StringsKt.F(p0, "dialer", 0);
        if (if-nez(StringsKt.F(..))) goto L_3d;
        StringsKt.F(p0, "contacts", 0);
        if (if-eqz(StringsKt.F(..))) goto L_40;
      L_3d:
        return "system_ui";
      L_40:
        return "standard";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailyArm
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailyArm {
    public static final int $stable;
    public static final BubbleVisibilityDailyArm INSTANCE;
    private static final AtomicInteger evaluatedLoadCount;
    private static int variantBps;

    static <clinit>() {
        new BubbleVisibilityDailyArm();
        INSTANCE = new BubbleVisibilityDailyArm(..);
        new AtomicInteger(0);
        evaluatedLoadCount = new AtomicInteger(..);
        return;
    }

    private BubbleVisibilityDailyArm() {
        new Object();
        return;
    }

    public final int getVariantBps() {
        return BubbleVisibilityDailyArm.variantBps;
    }

    public final void refresh(boolean p0, int p1, Function0 p2) {
        p2.getClass();
        if (if-nez(p0)) goto L_9;
        BubbleVisibilityDailyArm.revert();
        return;
      L_9:
        AtomicInteger.get();
        if (if-ne(p1, AtomicInteger.get(..))) goto L_12;
      L_12:
        AtomicInteger.compareAndSet(AtomicInteger.get(..), p1);
        if (if-nez(AtomicInteger.compareAndSet(..))) goto L_19;
      L_18:
        return;
      L_19:
        p2.invoke();
        Function0.invoke(..).intValue();
        variantBps = Number.intValue(..);
        return;
    }

    public final void revert() {
        variantBps = 0;
        AtomicInteger.set(0);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailyMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailyMetrics {
    public static final int $stable = 0;
    private static final DateTimeFormatter DAY_FORMAT = null;
    private static final long DAY_MS = 86400000L;
    public static final BubbleVisibilityDailyMetrics INSTANCE = null;
    private static final String MSG_BY_APP = "bubble_visibility_daily_by_app";
    private static final String MSG_DEVICE = "bubble_visibility_daily";
    private static final String MSG_DOWNTIME = "app_downtime";
    private static final String MSG_LIVENESS = "app_liveness_session";
    private static final String TAG = "BubbleVisibilityDailyMetrics";
    private static final TelemetryStormCap stormCap;

    static <clinit>() {
        new BubbleVisibilityDailyMetrics();
        INSTANCE = new BubbleVisibilityDailyMetrics(..);
        new TelemetryStormCap(60000L, v3, 150, 0, 4, 0);
        stormCap = new TelemetryStormCap(..);
        DateTimeFormatter.ISO_LOCAL_DATE.withZone(ZoneOffset.UTC);
        DAY_FORMAT = DateTimeFormatter.withZone(..);
        return;
    }

    private BubbleVisibilityDailyMetrics() {
        new Object();
        return;
    }

    private final String androidVersion() {
        String.valueOf(Build$VERSION.SDK_INT);
        return String.valueOf(..);
    }

    private final void putIdentityAndSampling(Map p0, SessionInfo p1, String p2, String p3, int p4) {
        p1.getAnonymizedUserId();
        if (if-eqz(SessionInfo.getAnonymizedUserId(..))) goto L_e;
        p0.put("user_id", SessionInfo.getAnonymizedUserId(..));
      L_e:
        p1.getAppVersion();
        p1.isInternalUser();
        SentryStandardTagsKt.putSharedIdentityTags(p0, p2, p3, SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        BubbleVisibilityDailySampling.bpsToVariant(p4);
        p0.put("sample_variant", BubbleVisibilityDailySampling.bpsToVariant(..));
        String.valueOf(p4);
        p0.put("sample_rate_bps", String.valueOf(..));
        return;
    }

    private final void safeEmit(SentryLogLevel p0, String p1, Function0 p2) {
        TelemetryStormCap.admit();
        if (if-nez(TelemetryStormCap.admit(..))) goto L_9;
        return;
      L_9:
        p2.invoke();
        Function0.invoke(..).size();
        new ArrayList(Map.size(..));
        Function0.invoke(..).entrySet();
        Map.entrySet(..).iterator();
      L_20:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_42;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_42:
        new ArrayList(..).toArray(a4.a(..));
        y3.k();
        Arrays.copyOf(Collection.toArray(..), Map$Entry.getKey(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(p0, g.a(..), p1, 0);
        return;
      L_64:
        0.getMessage();
        sx2.p("daily rollup emit failed (", p1, "): ", Throwable.getMessage(..));
        FlowLoggerKt.loge("BubbleVisibilityDailyMetrics", sx2.p(..), 0);
        return;
    }

    public final Map buildByAppAttributes(SessionInfo p0, BubbleAppRow p1, String p2, String p3, String p4, int p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new MapBuilder();
        BubbleVisibilityDailyMetrics.putIdentityAndSampling(new MapBuilder(..), p0, p3, p4, p5);
        new MapBuilder(..).put("day", p2);
        p1.getPackageName();
        new MapBuilder(..).put("package_name", BubbleAppRow.getPackageName(..));
        p1.getSurfaceClass();
        new MapBuilder(..).put("surface_class", BubbleAppRow.getSurfaceClass(..));
        p1.getFocusEligible();
        String.valueOf(BubbleAppRow.getFocusEligible(..), BubbleAppRow.getSurfaceClass(..));
        new MapBuilder(..).put("focus_eligible", String.valueOf(..));
        p1.getBubbleShown();
        String.valueOf(BubbleAppRow.getBubbleShown(..), "focus_eligible");
        new MapBuilder(..).put("bubble_shown", String.valueOf(..));
        p1.getRenderP50Ms();
        if (if-ltz(BubbleAppRow.getRenderP50Ms(..))) goto L_61;
        p1.getRenderP50Ms();
        String.valueOf(BubbleAppRow.getRenderP50Ms(..));
        new MapBuilder(..).put("bubble_shown_p50_ms", String.valueOf(..));
      L_61:
        p1.getRenderP95Ms();
        if (if-ltz(BubbleAppRow.getRenderP95Ms(..))) goto L_74;
        p1.getRenderP95Ms();
        String.valueOf(BubbleAppRow.getRenderP95Ms(..));
        new MapBuilder(..).put("bubble_shown_p95_ms", String.valueOf(..));
      L_74:
        p1.getFocusSuppressed();
        String.valueOf(BubbleAppRow.getFocusSuppressed(..), "bubble_shown_p95_ms");
        new MapBuilder(..).put("focus_suppressed", String.valueOf(..));
        p1.getFails();
        BubbleAppRow.getFails(..).entrySet();
        Map.entrySet(..).iterator();
      L_8d:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b5;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).longValue();
        Map$Entry.getKey(..).getKey();
        String.valueOf(Number.longValue(..), p3);
        new MapBuilder(..).put(BubbleFailBucket.getKey(..), String.valueOf(..));
      L_b5:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildDeviceAttributes(SessionInfo p0, DeviceStateSnapshot p1, BubbleDeviceCounters p2, String p3, String p4, int p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new MapBuilder();
        p1.getDeviceManufacturer();
        p1.getAndroidSdkInt();
        String.valueOf(DeviceStateSnapshot.getAndroidSdkInt(..));
        BubbleVisibilityDailyMetrics.putIdentityAndSampling(new MapBuilder(..), p0, DeviceStateSnapshot.getDeviceManufacturer(..), String.valueOf(..), p5);
        new MapBuilder(..).put("day", p3);
        new MapBuilder(..).put("emitted_via", p4);
        p1.getModel();
        new MapBuilder(..).put("model", DeviceStateSnapshot.getModel(..));
        p1.getOemSkinVersion();
        new MapBuilder(..).put("oem_skin_version", DeviceStateSnapshot.getOemSkinVersion(..));
        p1.getImePackage();
        new MapBuilder(..).put("ime_package", DeviceStateSnapshot.getImePackage(..));
        p1.getOverlayPermissionGranted();
        String.valueOf(DeviceStateSnapshot.getOverlayPermissionGranted(..));
        new MapBuilder(..).put("overlay_permission_granted", String.valueOf(..));
        p1.getOverlayOpAllowed();
        String.valueOf(DeviceStateSnapshot.getOverlayOpAllowed(..));
        new MapBuilder(..).put("overlay_op_allowed", String.valueOf(..));
        p1.getBatteryOptimisationExempt();
        String.valueOf(DeviceStateSnapshot.getBatteryOptimisationExempt(..));
        new MapBuilder(..).put("battery_optimisation_exempt", String.valueOf(..));
        p1.isPowerSaveMode();
        String.valueOf(DeviceStateSnapshot.isPowerSaveMode(..));
        new MapBuilder(..).put("is_power_save_mode", String.valueOf(..));
        p1.isDoze();
        String.valueOf(DeviceStateSnapshot.isDoze(..));
        new MapBuilder(..).put("is_doze", String.valueOf(..));
        p1.getAccessibilityEnabled();
        String.valueOf(DeviceStateSnapshot.getAccessibilityEnabled(..));
        new MapBuilder(..).put("accessibility_enabled", String.valueOf(..));
        p2.getMsServiceBound();
        p2.getMsServiceUnbound();
        if (if-lez(String.valueOf(..))) goto L_b2;
      L_b2:
      L_b3:
        if (if-eqz(0)) goto L_c2;
        if (if-lez(v8)) goto L_c2;
        p2.getMsServiceBound();
      L_c2:
        p2.getMsServiceBound();
      L_c6:
        if (if-eqz(0)) goto L_d3;
        if (if-lez(v10)) goto L_d3;
        p2.getMsServiceUnbound();
      L_d3:
        p2.getMsServiceUnbound();
      L_d7:
        String.valueOf(BubbleDeviceCounters.getMsServiceBound(..), v9);
        new MapBuilder(..).put("ms_service_bound", String.valueOf(..));
        String.valueOf(BubbleDeviceCounters.getMsServiceUnbound(..), v11);
        new MapBuilder(..).put("ms_service_unbound", String.valueOf(..));
        String.valueOf(0);
        new MapBuilder(..).put("service_ms_clamped", String.valueOf(..));
        p2.getMsGhost();
        p2.getMsServiceUnbound();
        if (if-gez("ms_service_bound")) goto L_100;
      L_100:
      L_101:
        ny4.h(BubbleDeviceCounters.getMsGhost(..), v11, 0L, v13, BubbleDeviceCounters.getMsServiceUnbound(..), v15);
        if (if-eqz(0)) goto L_10f;
        if (if-lez(0)) goto L_10f;
      L_10f:
        String.valueOf(ny4.h(..), String.valueOf(..));
        new MapBuilder(..).put("ms_ghost", String.valueOf(..));
        p2.getGhostEpisodes();
        String.valueOf(BubbleDeviceCounters.getGhostEpisodes(..), DeviceStateSnapshot.getDeviceManufacturer(..));
        new MapBuilder(..).put("ghost_episodes", String.valueOf(..));
        p2.getFocusSuppressed();
        String.valueOf(BubbleDeviceCounters.getFocusSuppressed(..), DeviceStateSnapshot.getDeviceManufacturer(..));
        new MapBuilder(..).put("focus_suppressed", String.valueOf(..));
        p2.getFocusEligibleTotal();
        String.valueOf(BubbleDeviceCounters.getFocusEligibleTotal(..), DeviceStateSnapshot.getDeviceManufacturer(..));
        new MapBuilder(..).put("focus_eligible_total", String.valueOf(..));
        p2.getPendingDaysDropped();
        String.valueOf(BubbleDeviceCounters.getPendingDaysDropped(..), DeviceStateSnapshot.getDeviceManufacturer(..));
        new MapBuilder(..).put("pending_days_dropped", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildDowntimeAttributes(SessionInfo p0, DeviceStateSnapshot p1, DowntimeRecord p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        p1.getDeviceManufacturer();
        p1.getAndroidSdkInt();
        String.valueOf(DeviceStateSnapshot.getAndroidSdkInt(..));
        BubbleVisibilityDailyMetrics.putIdentityAndSampling(new MapBuilder(..), p0, DeviceStateSnapshot.getDeviceManufacturer(..), String.valueOf(..), p3);
        p2.getRecoveredAtWallclock();
        Instant.ofEpochMilli(DowntimeRecord.getRecoveredAtWallclock(..), DeviceStateSnapshot.getDeviceManufacturer(..));
        DateTimeFormatter.format(Instant.ofEpochMilli(..));
        DateTimeFormatter.format(..).getClass();
        new MapBuilder(..).put("day", DateTimeFormatter.format(..));
        p2.getDowntimeMs();
        String.valueOf(DowntimeRecord.getDowntimeMs(..), "day");
        new MapBuilder(..).put("downtime_ms", String.valueOf(..));
        p2.getExitWallclock();
        String.valueOf(DowntimeRecord.getExitWallclock(..), "downtime_ms");
        new MapBuilder(..).put("exit_wallclock", String.valueOf(..));
        p2.getRecoveredAtWallclock();
        String.valueOf(DowntimeRecord.getRecoveredAtWallclock(..), "exit_wallclock");
        new MapBuilder(..).put("recovered_at_wallclock", String.valueOf(..));
        p2.getWasReboot();
        String.valueOf(DowntimeRecord.getWasReboot(..));
        new MapBuilder(..).put("was_reboot", String.valueOf(..));
        p2.getShutdownKind();
        DowntimeRecord.getShutdownKind(..).getKey();
        new MapBuilder(..).put("shutdown_kind", DowntimeRecord$ShutdownKind.getKey(..));
        p2.getExitReason();
        new MapBuilder(..).put("exit_reason", DowntimeRecord.getExitReason(..));
        p2.getLastStateBeforeGap();
        DowntimeRecord$LastState.getKey();
        new MapBuilder(..).put("last_state_before_gap", DowntimeRecord$LastState.getKey(..));
        p1.isDoze();
        String.valueOf(DeviceStateSnapshot.isDoze(..));
        new MapBuilder(..).put("is_doze", String.valueOf(..));
        p1.isPowerSaveMode();
        String.valueOf(DeviceStateSnapshot.isPowerSaveMode(..));
        new MapBuilder(..).put("is_power_save_mode", String.valueOf(..));
        p1.getBatteryOptimisationExempt();
        String.valueOf(DeviceStateSnapshot.getBatteryOptimisationExempt(..));
        new MapBuilder(..).put("battery_optimisation_exempt", String.valueOf(..));
        p1.getOverlayPermissionGranted();
        String.valueOf(DeviceStateSnapshot.getOverlayPermissionGranted(..));
        new MapBuilder(..).put("overlay_permission_granted", String.valueOf(..));
        p1.getOverlayOpAllowed();
        String.valueOf(DeviceStateSnapshot.getOverlayOpAllowed(..));
        new MapBuilder(..).put("overlay_op_allowed", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildLivenessSessionAttributes(SessionInfo p0, DeviceStateSnapshot p1, LivenessSessionRecord p2, String p3, int p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new MapBuilder();
        p1.getDeviceManufacturer();
        p1.getAndroidSdkInt();
        String.valueOf(DeviceStateSnapshot.getAndroidSdkInt(..));
        BubbleVisibilityDailyMetrics.putIdentityAndSampling(new MapBuilder(..), p0, DeviceStateSnapshot.getDeviceManufacturer(..), String.valueOf(..), p4);
        new MapBuilder(..).put("day", p3);
        p2.getEmittedVia();
        new MapBuilder(..).put("emitted_via", LivenessSessionRecord.getEmittedVia(..));
        p2.getSessionStartWallclock();
        String.valueOf(LivenessSessionRecord.getSessionStartWallclock(..), LivenessSessionRecord.getEmittedVia(..));
        new MapBuilder(..).put("session_start_wallclock", String.valueOf(..));
        p2.getLastAliveWallclock();
        String.valueOf(LivenessSessionRecord.getLastAliveWallclock(..), "session_start_wallclock");
        new MapBuilder(..).put("last_alive_wallclock", String.valueOf(..));
        p2.getRecoveredAtWallclock();
        String.valueOf(LivenessSessionRecord.getRecoveredAtWallclock(..), "last_alive_wallclock");
        new MapBuilder(..).put("recovered_at_wallclock", String.valueOf(..));
        p2.getAliveObservedMs();
        String.valueOf(LivenessSessionRecord.getAliveObservedMs(..), "recovered_at_wallclock");
        new MapBuilder(..).put("alive_observed_ms", String.valueOf(..));
        p2.getUnobservedMs();
        String.valueOf(LivenessSessionRecord.getUnobservedMs(..), "alive_observed_ms");
        new MapBuilder(..).put("unobserved_ms", String.valueOf(..));
        p2.getDowntimeMs();
        String.valueOf(LivenessSessionRecord.getDowntimeMs(..), "unobserved_ms");
        new MapBuilder(..).put("downtime_ms", String.valueOf(..));
        p2.getEndedReason();
        new MapBuilder(..).put("ended_reason", LivenessSessionRecord.getEndedReason(..));
        p2.getHeartbeatIntervalMs();
        String.valueOf(LivenessSessionRecord.getHeartbeatIntervalMs(..), LivenessSessionRecord.getEndedReason(..));
        new MapBuilder(..).put("heartbeat_interval_ms", String.valueOf(..));
        p2.isClockAnomaly();
        String.valueOf(LivenessSessionRecord.isClockAnomaly(..));
        new MapBuilder(..).put("is_clock_anomaly", String.valueOf(..));
        p2.getLastStateBeforeGap();
        new MapBuilder(..).put("last_state_before_gap", LivenessSessionRecord.getLastStateBeforeGap(..));
        p2.isDozeAtRecovery();
        String.valueOf(LivenessSessionRecord.isDozeAtRecovery(..));
        new MapBuilder(..).put("is_doze_at_recovery", String.valueOf(..));
        p2.isPowerSaveAtRecovery();
        String.valueOf(LivenessSessionRecord.isPowerSaveAtRecovery(..));
        new MapBuilder(..).put("is_power_save_mode_at_recovery", String.valueOf(..));
        p2.getBatteryOptExemptAtRecovery();
        String.valueOf(LivenessSessionRecord.getBatteryOptExemptAtRecovery(..));
        new MapBuilder(..).put("battery_optimisation_exempt_at_recovery", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emitByApp(SessionInfo p0, BubbleAppRow p1, String p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        TelemetryStormCap.admit();
        if (if-eqz(TelemetryStormCap.admit(..))) goto L_88;
        Build.MANUFACTURER.getClass();
        BubbleVisibilityDailyMetrics.androidVersion();
        BubbleVisibilityDailyMetrics.buildByAppAttributes(p0, p1, p2, Build.MANUFACTURER, BubbleVisibilityDailyMetrics.androidVersion(..), p3);
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_39:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_59;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_59:
        new ArrayList(..).toArray(a4.a(..));
        y3.k();
        Arrays.copyOf(Collection.toArray(..), Map$Entry.getKey(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(SentryLogLevel.INFO, g.a(..), "bubble_visibility_daily_by_app", 0);
        "bubble_visibility_daily_by_app".getMessage();
        db0.x("daily rollup emit failed (bubble_visibility_daily_by_app): ", Throwable.getMessage(..), "BubbleVisibilityDailyMetrics", "bubble_visibility_daily_by_app");
      L_88:
        return;
    }

    public final void emitDevice(SessionInfo p0, DeviceStateSnapshot p1, BubbleDeviceCounters p2, String p3, String p4, int p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        TelemetryStormCap.admit();
        if (if-eqz(TelemetryStormCap.admit(..))) goto L_87;
        BubbleVisibilityDailyMetrics.buildDeviceAttributes(p0, p1, p2, p3, p4, p5);
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_38:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_58;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_58:
        new ArrayList(..).toArray(a4.a(..));
        y3.k();
        Arrays.copyOf(Collection.toArray(..), Map$Entry.getKey(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(SentryLogLevel.INFO, g.a(..), "bubble_visibility_daily", 0);
        "bubble_visibility_daily".getMessage();
        db0.x("daily rollup emit failed (bubble_visibility_daily): ", Throwable.getMessage(..), "BubbleVisibilityDailyMetrics", "bubble_visibility_daily");
      L_87:
        return;
    }

    public final void emitDowntime(SessionInfo p0, DeviceStateSnapshot p1, DowntimeRecord p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        TelemetryStormCap.admit();
        if (if-eqz(TelemetryStormCap.admit(..))) goto L_7a;
        BubbleVisibilityDailyMetrics.buildDowntimeAttributes(p0, p1, p2, p3);
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_2c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_4c:
        new ArrayList(..).toArray(a4.a(..));
        y3.k();
        Arrays.copyOf(Collection.toArray(..), Map$Entry.getKey(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(SentryLogLevel.WARN, g.a(..), "app_downtime", 0);
        SentryLogLevel.WARN.getMessage();
        db0.x("daily rollup emit failed (app_downtime): ", Throwable.getMessage(..), "BubbleVisibilityDailyMetrics", SentryLogLevel.WARN);
      L_7a:
        return;
    }

    public final void emitLivenessSession(SessionInfo p0, DeviceStateSnapshot p1, LivenessSessionRecord p2, String p3, int p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        TelemetryStormCap.admit();
        if (if-eqz(TelemetryStormCap.admit(..))) goto L_83;
        BubbleVisibilityDailyMetrics.buildLivenessSessionAttributes(p0, p1, p2, p3, p4);
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_34:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_54;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_54:
        new ArrayList(..).toArray(a4.a(..));
        y3.k();
        Arrays.copyOf(Collection.toArray(..), Map$Entry.getKey(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(SentryLogLevel.INFO, g.a(..), "app_liveness_session", 0);
        "app_liveness_session".getMessage();
        db0.x("daily rollup emit failed (app_liveness_session): ", Throwable.getMessage(..), "BubbleVisibilityDailyMetrics", "app_liveness_session");
      L_83:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailySampling
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailySampling {
    public static final int $stable = 0;
    private static final int BPS_DENOMINATOR = 10000;
    public static final BubbleVisibilityDailySampling INSTANCE = null;
    private static final String SALT = "bubble_visibility_daily_v1";
    public static final String VARIANT_FULL = "full";
    public static final String VARIANT_OFF = "off";
    public static final String VARIANT_SAMPLE_1 = "sample_1";
    public static final String VARIANT_SAMPLE_10 = "sample_10";
    public static final String VARIANT_SAMPLE_50 = "sample_50";

    static <clinit>() {
        new BubbleVisibilityDailySampling();
        INSTANCE = new BubbleVisibilityDailySampling(..);
        return;
    }

    private BubbleVisibilityDailySampling() {
        new Object();
        return;
    }

    public final String bpsToVariant(int p0) {
        if (if-eq(p0, 100)) goto L_1c;
        if (if-eq(p0, 1000)) goto L_19;
        if (if-eq(p0, 5000)) goto L_16;
        if (if-eq(p0, 10000)) goto L_13;
        return "off";
      L_13:
        return "full";
      L_16:
        return "sample_50";
      L_19:
        return "sample_10";
      L_1c:
        return "sample_1";
    }

    public final int bucketOf(String p0) {
        p0.getClass();
        MessageDigest.getInstance("SHA-256");
        xp5.l(p0, ":bubble_visibility_daily_v1");
        xp5.l(..).getBytes(Charsets.UTF_8);
        String.getBytes(..).getClass();
        MessageDigest.getInstance(..).digest(String.getBytes(..));
      L_1f:
        if (if-ge(0, 8)) goto L_2e;
      L_2e:
        return 0x7fffffffffffffffL;
    }

    public final boolean shouldEmit(String p0, int p1) {
        p0.getClass();
        if (if-lez(p1)) goto L_d;
        BubbleVisibilityDailySampling.bucketOf(p0);
        if (if-ge(BubbleVisibilityDailySampling.bucketOf(..), p1)) goto L_d;
        return 1;
      L_d:
        return 0;
    }

    public final int variantToBps(String p0) {
        if (if-eqz(p0)) goto L_39;
        p0.hashCode();
        p0.equals("sample_1");
        if (if-nez(String.equals(..))) goto L_13;
      L_13:
        return 100;
        p0.equals("sample_50");
        if (if-nez(String.equals(..))) goto L_1f;
      L_1f:
        return 5000;
        p0.equals("sample_10");
        if (if-nez(String.equals(..))) goto L_2b;
      L_2b:
        return 1000;
        p0.equals("full");
        if (if-eqz(String.equals(..))) goto L_39;
        return 10000;
      L_39:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailyStore
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailyStore {
    public static final int $stable = 0;
    public static final BubbleVisibilityDailyStore INSTANCE = null;
    private static final String OTHER_PKG = "other";
    private static final String SURFACE_OTHER = "other";
    private static final int TOP_FAILING = 20;
    private static final int TOP_N = 10;
    private static final String UNKNOWN_PKG = "unknown";
    private static final ConcurrentHashMap apps;
    private static final AtomicReference boundIntegral;
    private static String dayUtc;
    private static final AtomicLong focusSuppressed;
    private static final AtomicReference ghostIntegral;
    private static final Object resetLock;

    static <clinit>() {
        new BubbleVisibilityDailyStore();
        INSTANCE = new BubbleVisibilityDailyStore(..);
        dayUtc = "";
        new ConcurrentHashMap();
        apps = new ConcurrentHashMap(..);
        new Object();
        resetLock = new Object(..);
        new BoundIntegral(0, -1L, v4, 0L, v6, 0L, v8, 0, 16, 0);
        new AtomicReference(new BoundIntegral(..));
        boundIntegral = new AtomicReference(..);
        new GhostIntegral(0, -1L, v4, 0L, v6, 0L, v8);
        new AtomicReference(new GhostIntegral(..));
        ghostIntegral = new AtomicReference(..);
        new AtomicLong(0L, 0);
        focusSuppressed = new AtomicLong(..);
        return;
    }

    private BubbleVisibilityDailyStore() {
        new Object();
        return;
    }

    public static BubbleAppCounters a(String p0, String p1) {
        BubbleVisibilityDailyStore.countersFor$lambda$0(p0, p1);
        return BubbleVisibilityDailyStore.countersFor$lambda$0(..);
    }

    private final GhostIntegral advance(GhostIntegral p0, boolean p1, long p2) {
        p0.getAnchorElapsedMs();
        if (if-gez(this)) goto L_1b;
        GhostIntegral.copy$default(p0, p1, p2, v7, 0L, v9, 0L, v11, 12, 0);
        return GhostIntegral.copy$default(..);
      L_1b:
        p0.getAnchorElapsedMs();
        if (if-gez(GhostIntegral.copy$default(..))) goto L_26;
      L_26:
        p0.getGhostMs();
        p0.getGhost();
        if (if-eqz(GhostIntegral.getGhost(..))) goto L_31;
      L_31:
        GhostIntegral.copy$default(p0, p1, p2, v3, GhostIntegral.getGhostMs(..), p1, 0L, v7, 8, 0);
        return GhostIntegral.copy$default(..);
    }

    private final JSONObject appCountersToJson(String p0, BubbleAppCounters p1) {
        new JSONObject();
        new JSONObject(..).put("pkg", p0);
        p1.getSurfaceClass();
        new JSONObject(..).put("surface", BubbleAppCounters.getSurfaceClass(..));
        p1.getFocusEligible();
        AtomicLong.get();
        new JSONObject(..).put("focus", AtomicLong.get(..), v1);
        p1.getBubbleShown();
        BubbleAppCounters.getBubbleShown(..).get();
        new JSONObject(..).put("shown", AtomicLong.get(..), v1);
        p1.getFocusSuppressed();
        AtomicLong.get();
        new JSONObject(..).put("suppressed", AtomicLong.get(..), v1);
        BubbleFailBucket.getEntries();
        BubbleFailBucket.getEntries(..).iterator();
      L_42:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_64;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        p1.getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        c.d(..).get();
        new JSONObject(..).put(BubbleFailBucket.getKey(..), AtomicLong.get(..), v3);
      L_64:
        p1.renderSampleSnapshot();
        new JSONArray(BubbleAppCounters.renderSampleSnapshot(..));
        new JSONObject(..).put("samples", new JSONArray(..));
        return new JSONObject(..);
    }

    public static BubbleAppCounters b(b10 p0, Object p1) {
        BubbleVisibilityDailyStore.countersFor$lambda$1(p0, p1);
        return BubbleVisibilityDailyStore.countersFor$lambda$1(..);
    }

    public static GhostIntegral c(GhostIntegral p0) {
        BubbleVisibilityDailyStore.onGhostEpisodeConfirmed$lambda$0(p0);
        return BubbleVisibilityDailyStore.onGhostEpisodeConfirmed$lambda$0(..);
    }

    private final BubbleAppCounters countersFor(String p0, String p1) {
        if (if-nez(p0)) goto L_6;
      L_6:
        new b10(4);
        e = p1;
        VarHandle.storeStoreFence();
        new o60(0);
        b = new b10(..);
        VarHandle.storeStoreFence();
        BubbleVisibilityDailyStore.apps.computeIfAbsent("unknown", new o60(..));
        Object.getClass();
        return ConcurrentHashMap.computeIfAbsent(..);
    }

    private static final BubbleAppCounters countersFor$lambda$0(String p0, String p1) {
        p1.getClass();
        new BubbleAppCounters(p0);
        return new BubbleAppCounters(..);
    }

    private static final BubbleAppCounters countersFor$lambda$1(Function1 p0, Object p1) {
        p0.invoke(p1);
        return Function1.invoke(..);
    }

    public static GhostIntegral d(long p0, GhostIntegral p1) {
        BubbleVisibilityDailyStore.foldGhost$lambda$0(p0, v1, p1);
        return BubbleVisibilityDailyStore.foldGhost$lambda$0(..);
    }

    public static GhostIntegral e(boolean p0, long p1, GhostIntegral p2) {
        BubbleVisibilityDailyStore.sampleGhost$lambda$0(p0, p1, v2, p2);
        return BubbleVisibilityDailyStore.sampleGhost$lambda$0(..);
    }

    public static GhostIntegral f(JSONObject p0, GhostIntegral p1) {
        BubbleVisibilityDailyStore.restore$lambda$0(p0, p1);
        return BubbleVisibilityDailyStore.restore$lambda$0(..);
    }

    private static final GhostIntegral foldGhost$lambda$0(long p0, GhostIntegral p1) {
        p1.getClass();
        p1.getGhost();
        BubbleVisibilityDailyStore.INSTANCE.advance(p1, GhostIntegral.getGhost(..), p0, v3);
        return BubbleVisibilityDailyStore.advance(..);
    }

    public static BoundIntegral g(boolean p0, long p1, BoundIntegral p2) {
        BubbleVisibilityDailyStore.sampleServiceBound$lambda$0(p0, p1, v2, p2);
        return BubbleVisibilityDailyStore.sampleServiceBound$lambda$0(..);
    }

    private final Set keptAppKeys(List p0) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Intrinsics.c(Map$Entry.getKey(..), "other");
        if (if-nez(Intrinsics.c(..))) goto L_9;
        new ArrayList(..).add(Iterator.next(..));
      L_26:
        new LinkedHashSet();
        new BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1();
        CollectionsKt.i0(new ArrayList(..), new BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1(..));
        CollectionsKt.j0(CollectionsKt.i0(..), 10);
        CollectionsKt.j0(..).iterator();
      L_3e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_52;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        new LinkedHashSet(..).add(Map$Entry.getKey(..));
      L_52:
        new ArrayList();
        new ArrayList(..).iterator();
      L_5b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7c;
        Iterable.iterator(..).next();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).failTotal();
        if (if-lez(BubbleAppCounters.failTotal(..))) goto L_5b;
        new ArrayList(..).add(Iterator.next(..));
      L_7c:
        new BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2();
        CollectionsKt.i0(new ArrayList(..), new BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2(..));
        CollectionsKt.j0(CollectionsKt.i0(..), 20);
        CollectionsKt.j0(..).iterator();
      L_8f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a3;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        new LinkedHashSet(..).add(Map$Entry.getKey(..));
      L_a3:
        return new LinkedHashSet(..);
    }

    private static final GhostIntegral onGhostEpisodeConfirmed$lambda$0(GhostIntegral p0) {
        p0.getClass();
        p0.getEpisodes();
        GhostIntegral.copy$default(p0, 0, 0L, v7, 0L, v9, v10, v11, 7, 0);
        return GhostIntegral.copy$default(..);
    }

    public static void resetForNewDay$default(BubbleVisibilityDailyStore p0, String p1, long p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.resetForNewDay(p1, -1L, v3);
        return;
    }

    private static final GhostIntegral restore$lambda$0(JSONObject p0, GhostIntegral p1) {
        p1.getClass();
        p1.getAnchorElapsedMs();
        if (if-ltz(GhostIntegral.getAnchorElapsedMs(..))) goto L_13;
        p1.getGhost();
      L_11:
      L_13:
        p0.optBoolean("last_ghost", 0);
      L_1b:
        p1.getGhostMs();
        p0.optLong("ms_ghost", 0L, v3);
        p1.getEpisodes();
        p0.optLong("ghost_episodes", 0L, v3);
        GhostIntegral.copy$default(p1, GhostIntegral.getGhost(..), 0L, v7, v8, v9, v10, v11, 2, 0);
        return GhostIntegral.copy$default(..);
    }

    private static final GhostIntegral sampleGhost$lambda$0(boolean p0, long p1, GhostIntegral p2) {
        p2.getClass();
        BubbleVisibilityDailyStore.INSTANCE.advance(p2, p0, p1, v3);
        return BubbleVisibilityDailyStore.advance(..);
    }

    private static final BoundIntegral sampleServiceBound$lambda$0(boolean p0, long p1, BoundIntegral p2) {
        p2.getAnchorElapsedMs();
        if (if-gez(BoundIntegral.getAnchorElapsedMs(..))) goto L_1c;
        BoundIntegral.copy$default(p2, p0, p1, v7, 0L, v9, 0L, v11, 1, 12, 0);
        return BoundIntegral.copy$default(..);
      L_1c:
        p2.getAnchorElapsedMs();
        if (if-gez(p2)) goto L_27;
      L_27:
        p2.getBoundMs();
        p2.getBound();
        if (if-eqz(BoundIntegral.getBound(..))) goto L_35;
      L_35:
      L_36:
        p2.getUnboundMs();
        p2.getBound();
        if (if-eqz(BoundIntegral.getBound(..))) goto L_42;
      L_42:
      L_43:
        new BoundIntegral(BoundIntegral.copy$default(..), p1, v3, BoundIntegral.getBoundMs(..), BoundIntegral.getBoundMs(..), BoundIntegral.getUnboundMs(..), BoundIntegral.getUnboundMs(..), 1);
        return new BoundIntegral(..);
    }

    private final BubbleAppRow toRow(BubbleAppCounters p0, String p1) {
        p0.renderPercentiles();
        d.intValue();
        e.intValue();
        p0.getSurfaceClass();
        p0.getFocusEligible();
        AtomicLong.get();
        p0.getBubbleShown();
        BubbleAppCounters.getBubbleShown(..).get();
        BubbleFailBucket.getEntries();
        ok0.p(BubbleFailBucket.getEntries(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_3d;
      L_3d:
        new LinkedHashMap(16);
        BubbleFailBucket.getEntries(..).iterator();
      L_44:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_67;
        Iterable.iterator(..).next();
        p0.getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        c.d(..).get();
        Long.valueOf(AtomicLong.get(..), BubbleAppCounters.getFails(..));
        new LinkedHashMap(..).put(Iterator.next(..), Long.valueOf(..));
      L_67:
        p0.getFocusSuppressed();
        AtomicLong.get();
        new BubbleAppRow(p1, BubbleAppCounters.getSurfaceClass(..), AtomicLong.get(..), v5, AtomicLong.get(..), v7, Number.intValue(..), Number.intValue(..), new LinkedHashMap(..), AtomicLong.get(..), v12);
        return new BubbleAppRow(..);
    }

    public final Pair boundDurations() {
        AtomicReference.get();
        AtomicReference.get(..).getBoundMs();
        Long.valueOf(BoundIntegral.getBoundMs(..), v1);
        AtomicReference.get(..).getUnboundMs();
        Long.valueOf(BoundIntegral.getUnboundMs(..), v2);
        new Pair(Long.valueOf(..), Long.valueOf(..));
        return new Pair(..);
    }

    public final void foldGhost(long p0) {
        new Object();
        a = p0;
        VarHandle.storeStoreFence();
        AtomicReference.updateAndGet(new Object(..));
        return;
    }

    public final String getDayUtc() {
        return BubbleVisibilityDailyStore.dayUtc;
    }

    public final Pair ghostCounters() {
        AtomicReference.get();
        AtomicReference.get(..).getGhostMs();
        Long.valueOf(GhostIntegral.getGhostMs(..), v1);
        AtomicReference.get(..).getEpisodes();
        Long.valueOf(GhostIntegral.getEpisodes(..), v2);
        new Pair(Long.valueOf(..), Long.valueOf(..));
        return new Pair(..);
    }

    public final boolean lastBoundState() {
        AtomicReference.get();
        AtomicReference.get(..).getBound();
        return BoundIntegral.getBound(..);
    }

    public final Boolean lastBoundStateOrNull() {
        AtomicReference.get();
        AtomicReference.get(..).getObserved();
        if (if-eqz(BoundIntegral.getObserved(..))) goto L_17;
        AtomicReference.get(..).getBound();
        Boolean.valueOf(BoundIntegral.getBound(..));
        return Boolean.valueOf(..);
      L_17:
        return 0;
    }

    public final boolean lastGhostState() {
        AtomicReference.get();
        AtomicReference.get(..).getGhost();
        return GhostIntegral.getGhost(..);
    }

    public final void onFailure(String p0, String p1, BubbleFailBucket p2) {
        p1.getClass();
        p2.getClass();
        BubbleVisibilityDailyStore.countersFor(p0, p1);
        BubbleAppCounters.getFails();
        c.d(BubbleAppCounters.getFails(..), p2);
        c.d(..).incrementAndGet();
        return;
    }

    public final void onFocusSuppressed(String p0, String p1) {
        p1.getClass();
        AtomicLong.incrementAndGet();
        BubbleVisibilityDailyStore.countersFor(p0, p1);
        BubbleAppCounters.getFocusSuppressed();
        AtomicLong.incrementAndGet();
        return;
    }

    public final void onGhostEpisodeConfirmed() {
        new Object();
        AtomicReference.updateAndGet(new Object(..));
        return;
    }

    public final void onOpportunityOpened(String p0, String p1) {
        p1.getClass();
        BubbleVisibilityDailyStore.countersFor(p0, p1);
        BubbleAppCounters.getFocusEligible();
        AtomicLong.incrementAndGet();
        return;
    }

    public final void onShown(String p0, String p1, Integer p2) {
        p1.getClass();
        BubbleVisibilityDailyStore.countersFor(p0, p1);
        BubbleAppCounters.getBubbleShown();
        BubbleAppCounters.getBubbleShown(..).incrementAndGet();
        if (if-eqz(p2)) goto L_17;
        p2.intValue();
        BubbleAppCounters.recordRender(Number.intValue(..));
      L_17:
        return;
    }

    public final void resetForNewDay(String p0, long p1) {
        p0.getClass();
        dayUtc = p0;
        BubbleVisibilityDailyStore.apps.clear();
        AtomicLong.set(0L, v3);
        AtomicReference.get();
        AtomicReference.get(..).getBound();
        AtomicReference.get(..).getObserved();
        new BoundIntegral(BoundIntegral.getBound(..), p1, v6, 0L, v8, 0L, v10, BoundIntegral.getObserved(..));
        AtomicReference.set(new BoundIntegral(..));
        AtomicReference.get();
        AtomicReference.get(..).getGhost();
        new GhostIntegral(GhostIntegral.getGhost(..), p1, v15, 0L, v17, 0L, v19);
        AtomicReference.set(new GhostIntegral(..));
        return;
        throw BubbleVisibilityDailyStore.ghostIntegral;
    }

    public final void restore(String p0) {
        p0.getClass();
        new JSONObject(p0);
        new JSONObject(..).optString("day", "");
        JSONObject.optString(..).getClass();
        dayUtc = JSONObject.optString(..);
        AtomicReference.get();
        AtomicReference.get(..).getObserved();
        if (if-eqz(BoundIntegral.getObserved(..))) goto L_2f;
        AtomicReference.get(..).getBound();
      L_2f:
        new JSONObject(..).optBoolean("last_bound", 0);
      L_33:
        AtomicReference.get(..).getAnchorElapsedMs();
        AtomicReference.get(..).getBoundMs();
        new JSONObject(..).optLong("ms_bound", 0L, v14);
        AtomicReference.get(..).getUnboundMs();
        new JSONObject(..).optLong("ms_unbound", 0L, v14);
        AtomicReference.get(..).getObserved();
        if (if-nez(BoundIntegral.getObserved(..))) goto L_67;
        new JSONObject(..).has("last_bound");
        new JSONObject(..).optBoolean("last_bound_observed", JSONObject.has(..));
        if (if-eqz(JSONObject.optBoolean(..))) goto L_62;
      L_62:
      L_65:
      L_67:
      L_6c:
        new BoundIntegral(JSONObject.optBoolean(..), BoundIntegral.getAnchorElapsedMs(..), BoundIntegral.getAnchorElapsedMs(..), JSONObject.optLong(..), BoundIntegral.getUnboundMs(..), JSONObject.optLong(..), JSONObject.optLong(..), 1);
        AtomicReference.set(new BoundIntegral(..));
        new JSONObject(..).optLong("focus_suppressed", 0L, v14);
        AtomicLong.addAndGet(JSONObject.optLong(..), new BoundIntegral(..));
        new Object();
        a = new JSONObject(..);
        VarHandle.storeStoreFence();
        AtomicReference.updateAndGet(new Object(..));
        new JSONObject(..).optJSONArray("apps");
        if (if-nez(JSONObject.optJSONArray(..))) goto L_96;
      L_96:
        JSONObject.optJSONArray(..).length();
      L_9b:
        if (if-ge(0, JSONArray.length(..))) goto L_1ee;
        JSONObject.optJSONArray(..).getJSONObject(0);
        JSONArray.getJSONObject(..).optString("pkg", "unknown");
        JSONArray.getJSONObject(..).optJSONArray("samples");
        if (if-eqz(JSONObject.optJSONArray(..))) goto L_e2;
        JSONObject.optJSONArray(..).length();
        ny4.m(0, JSONArray.length(..));
        ok0.p(ny4.m(..), 10);
        new ArrayList(ok0.p(..));
        ny4.m(..).iterator();
      L_c8:
        if (if-eqz(i)) goto L_107;
        a.iterator(..).nextInt();
        JSONObject.optJSONArray(..).getInt(rp2.nextInt(..));
        Integer.valueOf(JSONArray.getInt(..));
        new ArrayList(..).add(Integer.valueOf(..));
      L_e2:
        JSONArray.getJSONObject(..).optInt("p50", -1);
        Integer.valueOf(JSONObject.optInt(..));
        if (if-ltz(JSONObject.optInt(..))) goto L_f1;
      L_f1:
      L_f2:
        JSONArray.getJSONObject(..).optInt("p95", -1);
        Integer.valueOf(JSONObject.optInt(..));
        if (if-ltz(JSONObject.optInt(..))) goto L_ff;
      L_ff:
        yp.v(v5);
      L_107:
        BubbleVisibilityDailyStore.apps.get(JSONObject.optString(..));
        if (if-nez(ConcurrentHashMap.get(..))) goto L_17f;
        JSONArray.getJSONObject(..).optString("surface", "other");
        JSONObject.optString(..).getClass();
        new BubbleAppCounters(JSONObject.optString(..));
        new BubbleAppCounters(..).getFocusEligible();
        JSONArray.getJSONObject(..).optLong("focus", 0L, v14);
        AtomicLong.set(JSONObject.optLong(..), JSONArray.length(..));
        new BubbleAppCounters(..).getBubbleShown();
        JSONArray.getJSONObject(..).optLong("shown", 0L, v14);
        BubbleAppCounters.getBubbleShown(..).set(JSONObject.optLong(..), "focus");
        new BubbleAppCounters(..).getFocusSuppressed();
        JSONArray.getJSONObject(..).optLong("suppressed", 0L, v14);
        AtomicLong.set(JSONObject.optLong(..), "focus");
        BubbleFailBucket.getEntries();
        BubbleFailBucket.getEntries(..).iterator();
      L_154:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_176;
        Iterable.iterator(..).next();
        new BubbleAppCounters(..).getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        Iterator.next(..).getKey();
        JSONArray.getJSONObject(..).optLong(BubbleFailBucket.getKey(..), 0L, v14);
        c.d(..).set(JSONObject.optLong(..), "focus");
      L_176:
        new BubbleAppCounters(..).seedRenderSamples(yp.v(..));
        BubbleVisibilityDailyStore.apps.put(JSONObject.optString(..), new BubbleAppCounters(..));
      L_17f:
        new BubbleAppCounters(..).getFocusEligible();
        JSONArray.getJSONObject(..).optLong("focus", 0L, v14);
        AtomicLong.addAndGet(JSONObject.optLong(..), BubbleAppCounters.getFocusEligible(..));
        new BubbleAppCounters(..).getBubbleShown();
        JSONArray.getJSONObject(..).optLong(JSONObject.optLong(..), 0L, v14);
        BubbleAppCounters.getBubbleShown(..).addAndGet(JSONObject.optLong(..), JSONObject.optLong(..));
        new BubbleAppCounters(..).getFocusSuppressed();
        JSONArray.getJSONObject(..).optLong(c.d(..), 0L, v14);
        AtomicLong.addAndGet(JSONObject.optLong(..), JSONObject.optLong(..));
        BubbleFailBucket.getEntries();
        BubbleFailBucket.getEntries(..).iterator();
      L_1ac:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1ce;
        Iterable.iterator(..).next();
        new BubbleAppCounters(..).getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        Iterator.next(..).getKey();
        JSONArray.getJSONObject(..).optLong(BubbleFailBucket.getKey(..), 0L, v14);
        c.d(..).addAndGet(JSONObject.optLong(..), JSONObject.optLong(..));
      L_1ce:
        yp.v(..).iterator();
      L_1d2:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e6;
        Iterable.iterator(..).next();
        Iterator.next(..).intValue();
        new BubbleAppCounters(..).recordRender(Number.intValue(..));
      L_1e6:
      L_1ee:
        return;
    }

    public final void sampleGhost(boolean p0, long p1) {
        new c(1);
        b = p0;
        c = p1;
        VarHandle.storeStoreFence();
        AtomicReference.updateAndGet(new c(..));
        return;
    }

    public final void sampleServiceBound(boolean p0, long p1) {
        new c(0);
        b = p0;
        c = p1;
        VarHandle.storeStoreFence();
        AtomicReference.updateAndGet(new c(..));
        BubbleVisibilityDailyStore.foldGhost(p1, v6);
        return;
    }

    public final String serialize() {
        new JSONObject();
        new JSONObject(..).put("day", BubbleVisibilityDailyStore.dayUtc);
        BubbleVisibilityDailyStore.INSTANCE.boundDurations();
        d.longValue();
        e.longValue();
        new JSONObject(..).put("ms_bound", Number.longValue(..), v4);
        new JSONObject(..).put("ms_unbound", Number.longValue(..), v6);
        BubbleVisibilityDailyStore.INSTANCE.lastBoundState();
        new JSONObject(..).put("last_bound", BubbleVisibilityDailyStore.lastBoundState(..));
        AtomicReference.get();
        AtomicReference.get(..).getObserved();
        new JSONObject(..).put("last_bound_observed", BoundIntegral.getObserved(..));
        AtomicLong.get();
        new JSONObject(..).put("focus_suppressed", AtomicLong.get(..), v4);
        BubbleVisibilityDailyStore.INSTANCE.ghostCounters();
        d.longValue();
        e.longValue();
        new JSONObject(..).put("ms_ghost", Number.longValue(..), v4);
        new JSONObject(..).put("ghost_episodes", Number.longValue(..), v6);
        BubbleVisibilityDailyStore.INSTANCE.lastGhostState();
        new JSONObject(..).put("last_ghost", BubbleVisibilityDailyStore.lastGhostState(..));
        BubbleVisibilityDailyStore.apps.entrySet();
        ConcurrentHashMap.entrySet(..).getClass();
        CollectionsKt.n0(ConcurrentHashMap.entrySet(..));
        BubbleVisibilityDailyStore.INSTANCE.keptAppKeys(CollectionsKt.n0(..));
        new JSONArray();
        new BubbleAppCounters("other");
        CollectionsKt.n0(..).iterator();
      L_9f:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_13b;
        List.iterator(..).next();
        Iterator.next(..).getClass();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).getClass();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getClass();
        Intrinsics.c(Map$Entry.getKey(..), "other");
        if (if-nez(Intrinsics.c(..))) goto L_db;
        Set.contains(Map$Entry.getKey(..));
        if (if-eqz(Set.contains(..))) goto L_db;
        BubbleVisibilityDailyStore.INSTANCE.appCountersToJson(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new JSONArray(..).put(BubbleVisibilityDailyStore.appCountersToJson(..));
      L_db:
        new BubbleAppCounters(..).getFocusEligible();
        BubbleAppCounters.getFocusEligible();
        AtomicLong.get();
        AtomicLong.addAndGet(AtomicLong.get(..), BubbleVisibilityDailyStore.INSTANCE);
        new BubbleAppCounters(..).getBubbleShown();
        BubbleAppCounters.getBubbleShown();
        BubbleAppCounters.getBubbleShown(..).get();
        BubbleAppCounters.getBubbleShown(..).addAndGet(AtomicLong.get(..), BubbleVisibilityDailyStore.INSTANCE);
        new BubbleAppCounters(..).getFocusSuppressed();
        BubbleAppCounters.getFocusSuppressed();
        AtomicLong.get();
        AtomicLong.addAndGet(AtomicLong.get(..), BubbleVisibilityDailyStore.INSTANCE);
        BubbleFailBucket.getEntries();
        BubbleFailBucket.getEntries(..).iterator();
      L_110:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_138;
        Iterable.iterator(..).next();
        new BubbleAppCounters(..).getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        BubbleAppCounters.getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        c.d(..).get();
        c.d(..).addAndGet(AtomicLong.get(..), v10);
      L_138:
      L_13b:
        if (if-eqz(1)) goto L_148;
        BubbleVisibilityDailyStore.INSTANCE.appCountersToJson("other", new BubbleAppCounters(..));
        new JSONArray(..).put(BubbleVisibilityDailyStore.appCountersToJson(..));
      L_148:
        new JSONObject(..).put("apps", new JSONArray(..));
        new JSONObject(..).toString();
        JSONObject.toString(..).getClass();
        return JSONObject.toString(..);
      L_156:
        throw JSONObject.toString(..);
    }

    public final List snapshotByApp() {
        BubbleVisibilityDailyStore.apps.entrySet();
        ConcurrentHashMap.entrySet(..).getClass();
        CollectionsKt.n0(ConcurrentHashMap.entrySet(..));
        BubbleVisibilityDailyStore.keptAppKeys(CollectionsKt.n0(..));
        new ArrayList();
        new BubbleAppCounters("other");
        CollectionsKt.n0(..).iterator();
      L_24:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b9;
        List.iterator(..).next();
        Iterator.next(..).getClass();
        Iterator.next(..).getKey();
        Map$Entry.getKey(..).getClass();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).getClass();
        Intrinsics.c(Map$Entry.getKey(..), "other");
        if (if-nez(Intrinsics.c(..))) goto L_59;
        Set.contains(Map$Entry.getKey(..));
        if (if-eqz(Set.contains(..))) goto L_59;
        BubbleVisibilityDailyStore.toRow(Map$Entry.getValue(..), Map$Entry.getKey(..));
        new ArrayList(..).add(BubbleVisibilityDailyStore.toRow(..));
      L_59:
        new BubbleAppCounters(..).getFocusEligible();
        BubbleVisibilityDailyStore.toRow(..).getFocusEligible();
        AtomicLong.get();
        AtomicLong.addAndGet(AtomicLong.get(..), Set.contains(..));
        new BubbleAppCounters(..).getBubbleShown();
        BubbleVisibilityDailyStore.toRow(..).getBubbleShown();
        BubbleAppCounters.getBubbleShown(..).get();
        BubbleAppCounters.getBubbleShown(..).addAndGet(AtomicLong.get(..), Set.contains(..));
        new BubbleAppCounters(..).getFocusSuppressed();
        BubbleVisibilityDailyStore.toRow(..).getFocusSuppressed();
        AtomicLong.get();
        AtomicLong.addAndGet(AtomicLong.get(..), Set.contains(..));
        BubbleFailBucket.getEntries();
        BubbleFailBucket.getEntries(..).iterator();
      L_8e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_b6;
        Iterable.iterator(..).next();
        new BubbleAppCounters(..).getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        BubbleVisibilityDailyStore.toRow(..).getFails();
        c.d(BubbleAppCounters.getFails(..), Iterator.next(..));
        c.d(..).get();
        c.d(..).addAndGet(AtomicLong.get(..), v10);
      L_b6:
      L_b9:
        if (if-eqz(1)) goto L_c2;
        BubbleVisibilityDailyStore.toRow(new BubbleAppCounters(..), "other");
        new ArrayList(..).add(BubbleVisibilityDailyStore.toRow(..));
      L_c2:
        return new ArrayList(..);
    }

    public final DailySnapshot snapshotDaily() {
        BubbleVisibilityDailyStore.snapshotByApp();
        BubbleVisibilityDailyStore.boundDurations();
        d.longValue();
        e.longValue();
        BubbleVisibilityDailyStore.ghostCounters();
        d.longValue();
        e.longValue();
        AtomicLong.get();
        Iterable.iterator();
      L_39:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4b;
        Iterable.iterator(..).next();
        Iterator.next(..).getFocusEligible();
      L_4b:
        new BubbleDeviceCounters(Number.longValue(..), v5, Number.longValue(..), v7, AtomicLong.get(..), v9, 0L, v11, 0L, v13, Number.longValue(..), v15, Number.longValue(..), v17, 16);
        new DailySnapshot(BubbleVisibilityDailyStore.snapshotByApp(..), new BubbleDeviceCounters(..));
        return new DailySnapshot(..);
    }

    public final BubbleDeviceCounters snapshotDevice() {
        BubbleVisibilityDailyStore.boundDurations();
        d.longValue();
        e.longValue();
        BubbleVisibilityDailyStore.ghostCounters();
        d.longValue();
        e.longValue();
        AtomicLong.get();
        BubbleVisibilityDailyStore.totalFocusEligible();
        new BubbleDeviceCounters(Number.longValue(..), v4, Number.longValue(..), v6, AtomicLong.get(..), v8, BubbleVisibilityDailyStore.totalFocusEligible(..), v10, 0L, v12, Number.longValue(..), v14, Number.longValue(..), v16, 16);
        return new BubbleDeviceCounters(..);
    }

    public final long totalFocusEligible() {
        BubbleVisibilityDailyStore.apps.values();
        ConcurrentHashMap.values(..).getClass();
        ConcurrentHashMap.values(..).iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Iterable.iterator(..).next();
        Iterator.next(..).getFocusEligible();
        AtomicLong.get();
      L_27:
        return 0L;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailyStoreKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailyStoreKt {
    public static final BubbleFailBucket dailyFailBucketFor(BubbleMissReason p0) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        return 0;
        return BubbleFailBucket.NEVER_VISIBLE;
        return BubbleFailBucket.WINDOW_ADD_THREW;
        return BubbleFailBucket.SERVICE_UNBOUND;
        return BubbleFailBucket.OVERLAY_OP_DENIED;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityMetrics {
    public static final int $stable = 0;
    public static final BubbleVisibilityMetrics INSTANCE = null;
    private static final String METRIC_ATTACH_FAILURE = "android.bubble.attach_failure";
    private static final String METRIC_LOST_IN_FLIGHT = "android.bubble.opportunity_lost_in_flight";
    private static final String METRIC_OPPORTUNITY_OPENED = "android.bubble.opportunity_opened";
    private static final String METRIC_OPPORTUNITY_OVERFLOW = "android.bubble.opportunity_overflow";
    private static final String METRIC_TIME_TO_RENDER_MS = "android.bubble.time_to_render_ms";
    private static final String METRIC_VISIBILITY_OUTCOME = "android.bubble.visibility_outcome";

    static <clinit>() {
        new BubbleVisibilityMetrics();
        INSTANCE = new BubbleVisibilityMetrics(..);
        return;
    }

    private BubbleVisibilityMetrics() {
        new Object();
        return;
    }

    public final Map buildAttachFailureTags(BubbleAttachFailureKind p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        new MapBuilder();
        p0.getTag();
        new MapBuilder(..).put("exception", BubbleAttachFailureKind.getTag(..));
        SentryStandardTagsKt.putStandardSentryTags(new MapBuilder(..), p1);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildOpenedTags(String p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        new MapBuilder();
        new MapBuilder(..).put("flow_state", p0);
        SentryStandardTagsKt.putStandardSentryTags(new MapBuilder(..), p1);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildOutcomeTags(BubbleOpportunityResult p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        new MapBuilder();
        p0.getOutcome();
        BubbleVisibilityOutcome.getTag();
        new MapBuilder(..).put("outcome", BubbleVisibilityOutcome.getTag(..));
        p0.getReason();
        if (if-eq(BubbleOpportunityResult.getReason(..), BubbleMissReason.NONE)) goto L_2d;
        p0.getReason();
        BubbleMissReason.getTag();
        new MapBuilder(..).put("reason", BubbleMissReason.getTag(..));
      L_2d:
        p0.getOpportunity();
        BubbleOpportunity.getFlowState();
        new MapBuilder(..).put("flow_state", BubbleOpportunity.getFlowState(..));
        p0.getRenderConfirmed();
        String.valueOf(BubbleOpportunityResult.getRenderConfirmed(..));
        new MapBuilder(..).put("render_confirmed", String.valueOf(..));
        SentryStandardTagsKt.putStandardSentryTags(new MapBuilder(..), p1);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emitAttachFailure(BubbleAttachFailureKind p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        BubbleVisibilityMetrics.buildAttachFailureTags(p0, p1);
        SentryStandardTagsKt.emitSentryCount("android.bubble.attach_failure", BubbleVisibilityMetrics.buildAttachFailureTags(..));
        return;
    }

    public final void emitLostInFlight(SentryTagContext p0) {
        p0.getClass();
        new MapBuilder();
        SentryStandardTagsKt.putStandardSentryTags(new MapBuilder(..), p0);
        new MapBuilder(..).b();
        SentryStandardTagsKt.emitSentryCount("android.bubble.opportunity_lost_in_flight", MapBuilder.b(..));
        return;
    }

    public final void emitOpened(String p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        BubbleVisibilityMetrics.buildOpenedTags(p0, p1);
        SentryStandardTagsKt.emitSentryCount("android.bubble.opportunity_opened", BubbleVisibilityMetrics.buildOpenedTags(..));
        return;
    }

    public final void emitOutcome(BubbleOpportunityResult p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        BubbleVisibilityMetrics.buildOutcomeTags(p0, p1);
        SentryStandardTagsKt.emitSentryCount("android.bubble.visibility_outcome", BubbleVisibilityMetrics.buildOutcomeTags(..));
        p0.getOutcome();
        if (if-ne(BubbleOpportunityResult.getOutcome(..), BubbleVisibilityOutcome.SHOWN)) goto L_2d;
        p0.getElapsedMs();
        p0.getOpportunity();
        BubbleOpportunity.getFlowState();
        BubbleVisibilityMetrics.buildOpenedTags(BubbleOpportunity.getFlowState(..), p1);
        SentryStandardTagsKt.emitSentryDistribution("android.bubble.time_to_render_ms", BubbleOpportunityResult.getElapsedMs(..), BubbleVisibilityOutcome.SHOWN, BubbleVisibilityMetrics.buildOpenedTags(..));
      L_2d:
        return;
    }

    public final void emitOverflow(SentryTagContext p0) {
        p0.getClass();
        new MapBuilder();
        SentryStandardTagsKt.putStandardSentryTags(new MapBuilder(..), p0);
        new MapBuilder(..).b();
        SentryStandardTagsKt.emitSentryCount("android.bubble.opportunity_overflow", MapBuilder.b(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityOutcome
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityOutcome extends Enum {
    private static final qm1 $ENTRIES;
    private static final BubbleVisibilityOutcome[] $VALUES;
    public static final BubbleVisibilityOutcome KNOWN_NOT_SHOWN;
    public static final BubbleVisibilityOutcome SHOWN;
    public static final BubbleVisibilityOutcome UNKNOWN;
    private final String tag;

    private static final BubbleVisibilityOutcome[] $values() {
        return v0;
    }

    static <clinit>() {
        new BubbleVisibilityOutcome("SHOWN", 0, "shown");
        SHOWN = new BubbleVisibilityOutcome(..);
        new BubbleVisibilityOutcome("KNOWN_NOT_SHOWN", 1, "known_not_shown");
        KNOWN_NOT_SHOWN = new BubbleVisibilityOutcome(..);
        new BubbleVisibilityOutcome("UNKNOWN", 2, "unknown");
        UNKNOWN = new BubbleVisibilityOutcome(..);
        BubbleVisibilityOutcome.$values();
        $VALUES = BubbleVisibilityOutcome.$values(..);
        a.a(BubbleVisibilityOutcome.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private BubbleVisibilityOutcome(String p0, int p1, String p2) {
        new Enum(p0, p1);
        tag = p2;
        return;
    }

    public static qm1 getEntries() {
        return BubbleVisibilityOutcome.$ENTRIES;
    }

    public static BubbleVisibilityOutcome valueOf(String p0) {
        Enum.valueOf(BubbleVisibilityOutcome.class, p0);
        return Enum.valueOf(..);
    }

    public static BubbleVisibilityOutcome[] values() {
        BubbleVisibilityOutcome.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getTag() {
        return tag;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleWindowSnapshot
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleWindowSnapshot {
    public static final int $stable;
    private final boolean attached;
    private final boolean eligible;
    private final boolean hasOverlayPermission;
    private final boolean snoozed;
    private final float windowAlpha;

    public BubbleWindowSnapshot(boolean p0, float p1, boolean p2, boolean p3, boolean p4) {
        new Object();
        attached = p0;
        windowAlpha = p1;
        hasOverlayPermission = p2;
        eligible = p3;
        snoozed = p4;
        return;
    }

    public static BubbleWindowSnapshot copy$default(BubbleWindowSnapshot p0, boolean p1, float p2, boolean p3, boolean p4, boolean p5, int p6, Object p7) {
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
        p0.copy(attached, windowAlpha, hasOverlayPermission, eligible, snoozed);
        return BubbleWindowSnapshot.copy(..);
    }

    public final boolean component1() {
        return attached;
    }

    public final float component2() {
        return windowAlpha;
    }

    public final boolean component3() {
        return hasOverlayPermission;
    }

    public final boolean component4() {
        return eligible;
    }

    public final boolean component5() {
        return snoozed;
    }

    public final BubbleWindowSnapshot copy(boolean p0, float p1, boolean p2, boolean p3, boolean p4) {
        new BubbleWindowSnapshot(p0, p1, p2, p3, p4);
        return new BubbleWindowSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(attached, attached)) goto L_13;
        return 0;
      L_13:
        Float.compare(windowAlpha, windowAlpha);
        if (if-eqz(Float.compare(..))) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(hasOverlayPermission, hasOverlayPermission)) goto L_25;
        return 0;
      L_25:
        if (if-eq(eligible, eligible)) goto L_2c;
        return 0;
      L_2c:
        if (if-eq(snoozed, snoozed)) goto L_33;
        return 0;
      L_33:
        return 1;
    }

    public final boolean getAttached() {
        return attached;
    }

    public final boolean getEligible() {
        return eligible;
    }

    public final boolean getHasOverlayPermission() {
        return hasOverlayPermission;
    }

    public final boolean getSnoozed() {
        return snoozed;
    }

    public final float getWindowAlpha() {
        return windowAlpha;
    }

    public int hashCode() {
        Boolean.hashCode(attached);
        db0.a(Boolean.hashCode(..), 31, windowAlpha);
        xp5.e(db0.a(..), 31, hasOverlayPermission);
        xp5.e(xp5.e(..), 31, eligible);
        Boolean.hashCode(snoozed);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BubbleWindowSnapshot(attached=");
        new StringBuilder(..).append(attached);
        new StringBuilder(..).append(", windowAlpha=");
        new StringBuilder(..).append(windowAlpha);
        new StringBuilder(..).append(", hasOverlayPermission=");
        db0.B(new StringBuilder(..), hasOverlayPermission, ", eligible=", eligible, ", snoozed=");
        g.k(new StringBuilder(..), snoozed, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.CaptureGap
// ============================================================
package com.wispr.flowapp.sentry;

public final class CaptureGap extends Enum {
    private static final qm1 $ENTRIES = null;
    private static final CaptureGap[] $VALUES = null;
    public static final CaptureGap$Companion Companion = null;
    public static final CaptureGap LONG = null;
    private static final double MIN_GAP_FRACTION = 0.02;
    private static final long MIN_GAP_MS = 200L;
    public static final CaptureGap OK;
    public static final CaptureGap SHORT;
    private final String key;

    private static final CaptureGap[] $values() {
        return v0;
    }

    static <clinit>() {
        new CaptureGap("SHORT", 0, "short");
        SHORT = new CaptureGap(..);
        new CaptureGap("OK", 1, "ok");
        OK = new CaptureGap(..);
        new CaptureGap("LONG", 2, "long");
        LONG = new CaptureGap(..);
        CaptureGap.$values();
        $VALUES = CaptureGap.$values(..);
        a.a(CaptureGap.$values(..));
        $ENTRIES = a.a(..);
        new CaptureGap$Companion(0);
        Companion = new CaptureGap$Companion(..);
        return;
    }

    private CaptureGap(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return CaptureGap.$ENTRIES;
    }

    public static CaptureGap valueOf(String p0) {
        Enum.valueOf(CaptureGap.class, p0);
        return Enum.valueOf(..);
    }

    public static CaptureGap[] values() {
        CaptureGap.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DailySnapshot
// ============================================================
package com.wispr.flowapp.sentry;

public final class DailySnapshot {
    public static final int $stable = 8;
    private final BubbleDeviceCounters device;
    private final List rows;

    public DailySnapshot(List p0, BubbleDeviceCounters p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        rows = p0;
        device = p1;
        return;
    }

    public static DailySnapshot copy$default(DailySnapshot p0, List p1, BubbleDeviceCounters p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(rows, device);
        return DailySnapshot.copy(..);
    }

    public final List component1() {
        return rows;
    }

    public final BubbleDeviceCounters component2() {
        return device;
    }

    public final DailySnapshot copy(List p0, BubbleDeviceCounters p1) {
        p0.getClass();
        p1.getClass();
        new DailySnapshot(p0, p1);
        return new DailySnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(rows, rows);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(device, device);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final BubbleDeviceCounters getDevice() {
        return device;
    }

    public final List getRows() {
        return rows;
    }

    public int hashCode() {
        rows.hashCode();
        device.hashCode();
        return BubbleDeviceCounters.hashCode(..);
    }

    public String toString() {
        new StringBuilder("DailySnapshot(rows=");
        new StringBuilder(..).append(rows);
        new StringBuilder(..).append(", device=");
        new StringBuilder(..).append(device);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DeviceStateProbe
// ============================================================
package com.wispr.flowapp.sentry;

public final class DeviceStateProbe {
    public static final int $stable = 0;
    public static final DeviceStateProbe INSTANCE = null;
    private static final String UNKNOWN = "unknown";

    static <clinit>() {
        new DeviceStateProbe();
        INSTANCE = new DeviceStateProbe(..);
        return;
    }

    private DeviceStateProbe() {
        new Object();
        return;
    }

    private final String defaultImePackage(Context p0) {
        p0.getContentResolver();
        Settings$Secure.getString(Context.getContentResolver(..), "default_input_method");
        if (if-eqz(Settings$Secure.getString(..))) goto L_23;
        StringsKt.c0(Settings$Secure.getString(..), 47);
        StringsKt.N(StringsKt.c0(..));
        if (if-nez(StringsKt.N(..))) goto L_1d;
      L_1d:
      L_1e:
        if (if-nez(0)) goto L_2b;
      L_23:
      L_25:
        b.a("unknown");
      L_2b:
        if (if-eqz(Result.e)) goto L_30;
      L_30:
      L_31:
        return b.a(..);
    }

    private final boolean overlayOpAllowed(Context p0) {
        p0.getSystemService("appops");
        Context.getSystemService(..).getClass();
        Process.myUid();
        p0.getPackageName();
        Context.getSystemService(..).unsafeCheckOpNoThrow("android:system_alert_window", Process.myUid(..), Context.getPackageName(..));
        if (if-nez(AppOpsManager.unsafeCheckOpNoThrow(..))) goto L_1f;
      L_1f:
      L_20:
        Boolean.valueOf(0);
        b.a(Boolean.valueOf(..));
      L_2c:
        if (if-eqz("android:system_alert_window")) goto L_33;
      L_33:
        Boolean.FALSE.booleanValue();
        return Boolean.booleanValue(..);
    }

    private final boolean overlayPermissionGranted(Context p0) {
        Settings.canDrawOverlays(p0);
        Boolean.valueOf(Settings.canDrawOverlays(..));
        b.a(Boolean.valueOf(..));
      L_12:
        if (if-eqz(v0)) goto L_19;
      L_19:
        Boolean.FALSE.booleanValue();
        return Boolean.booleanValue(..);
    }

    public final DeviceStateSnapshot capture(Context p0) {
        p0.getClass();
        BatterySnapshot.INSTANCE.capture(p0);
        Build.MANUFACTURER.getClass();
        Build.MODEL.getClass();
        DeviceProtectionManager.INSTANCE.getOemSkinVersion();
        DeviceStateProbe.defaultImePackage(p0);
        DeviceStateProbe.overlayPermissionGranted(p0);
        DeviceStateProbe.overlayOpAllowed(p0);
        DeviceProtectionManager.INSTANCE.isBatteryOptimizationExempt(p0);
        Boolean.valueOf(DeviceProtectionManager.isBatteryOptimizationExempt(..));
        b.a(DeviceProtectionManager.INSTANCE);
      L_3a:
        if (if-eqz(v2)) goto L_41;
      L_41:
        Boolean.FALSE.booleanValue();
        BatterySnapshot.capture(..).get("is_power_save");
        if (if-eqz(Boolean.FALSE)) goto L_55;
      L_55:
      L_56:
        if (if-eqz(0)) goto L_5f;
        0.booleanValue();
      L_5f:
      L_60:
        BatterySnapshot.capture(..).get("is_doze");
        if (if-eqz(BatterySnapshot.capture(..))) goto L_6d;
      L_6d:
        if (if-eqz(Map.get(..))) goto L_73;
        Map.get(..).booleanValue();
      L_73:
        ContextExtensionKt.isAccessibilityServiceEnabled(p0);
        Boolean.valueOf(ContextExtensionKt.isAccessibilityServiceEnabled(..));
        b.a(Boolean.booleanValue(..));
      L_85:
        if (if-eqz(Boolean.booleanValue(..))) goto L_8c;
      L_8c:
        Boolean.FALSE.booleanValue();
        new DeviceStateSnapshot(Build.MANUFACTURER, Build.MODEL, Build$VERSION.SDK_INT, DeviceProtectionManager.getOemSkinVersion(..), DeviceStateProbe.defaultImePackage(..), DeviceStateProbe.overlayPermissionGranted(..), DeviceStateProbe.overlayOpAllowed(..), Boolean.booleanValue(..), 0, Boolean.booleanValue(..), Boolean.booleanValue(..));
        return new DeviceStateSnapshot(..);
    }

    public final DeviceStateProbe$RecoveryPower captureRecoveryPower(Context p0) {
        p0.getClass();
        p0.getSystemService("power");
        if (if-eqz(v0)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(0)) goto L_1f;
        0.isDeviceIdleMode();
        if (if-ne(PowerManager.isDeviceIdleMode(..), 1)) goto L_1f;
      L_1f:
      L_23:
        Boolean.valueOf(0);
      L_28:
        b.a(Boolean.valueOf(..));
      L_2e:
        if (if-eqz(v4)) goto L_35;
      L_35:
        Boolean.FALSE.booleanValue();
        if (if-eqz(0)) goto L_47;
        0.isPowerSaveMode();
        if (if-ne(PowerManager.isPowerSaveMode(..), 1)) goto L_47;
      L_47:
        Boolean.valueOf(1);
      L_4c:
        b.a(Boolean.valueOf(..));
      L_52:
        if (if-eqz(1)) goto L_59;
      L_59:
        Boolean.FALSE.booleanValue();
        DeviceProtectionManager.INSTANCE.isBatteryOptimizationExempt(p0);
        Boolean.valueOf(DeviceProtectionManager.isBatteryOptimizationExempt(..));
        b.a(Boolean.valueOf(..));
      L_71:
        if (if-eqz(1)) goto L_78;
      L_78:
        Boolean.FALSE.booleanValue();
        new DeviceStateProbe$RecoveryPower(Boolean.booleanValue(..), Boolean.booleanValue(..), Boolean.booleanValue(..));
        return new DeviceStateProbe$RecoveryPower(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DeviceStateSnapshot
// ============================================================
package com.wispr.flowapp.sentry;

public final class DeviceStateSnapshot {
    public static final int $stable;
    private final boolean accessibilityEnabled;
    private final int androidSdkInt;
    private final boolean batteryOptimisationExempt;
    private final String deviceManufacturer;
    private final String imePackage;
    private final boolean isDoze;
    private final boolean isPowerSaveMode;
    private final String model;
    private final String oemSkinVersion;
    private final boolean overlayOpAllowed;
    private final boolean overlayPermissionGranted;

    public DeviceStateSnapshot(String p0, String p1, int p2, String p3, String p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10) {
        g.z(p0, p1, p3, p4);
        new Object();
        deviceManufacturer = p0;
        model = p1;
        androidSdkInt = p2;
        oemSkinVersion = p3;
        imePackage = p4;
        overlayPermissionGranted = p5;
        overlayOpAllowed = p6;
        batteryOptimisationExempt = p7;
        isPowerSaveMode = p8;
        isDoze = p9;
        accessibilityEnabled = p10;
        return;
    }

    public static DeviceStateSnapshot copy$default(DeviceStateSnapshot p0, String p1, String p2, int p3, String p4, String p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10, boolean p11, int p12, Object p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_c;
      L_c:
        if (if-eqz(p13)) goto L_12;
      L_12:
        if (if-eqz(p13)) goto L_18;
      L_18:
        if (if-eqz(p13)) goto L_1e;
      L_1e:
        if (if-eqz(p13)) goto L_24;
      L_24:
        if (if-eqz(p13)) goto L_2a;
      L_2a:
        if (if-eqz(p13)) goto L_30;
      L_30:
        if (if-eqz(p13)) goto L_36;
      L_36:
        if (if-eqz(p13)) goto L_3c;
      L_3c:
        if (if-eqz(p12)) goto L_42;
      L_42:
        p0.copy(deviceManufacturer, model, androidSdkInt, oemSkinVersion, imePackage, overlayPermissionGranted, overlayOpAllowed, batteryOptimisationExempt, isPowerSaveMode, isDoze, accessibilityEnabled);
        return DeviceStateSnapshot.copy(..);
    }

    public final String component1() {
        return deviceManufacturer;
    }

    public final boolean component10() {
        return isDoze;
    }

    public final boolean component11() {
        return accessibilityEnabled;
    }

    public final String component2() {
        return model;
    }

    public final int component3() {
        return androidSdkInt;
    }

    public final String component4() {
        return oemSkinVersion;
    }

    public final String component5() {
        return imePackage;
    }

    public final boolean component6() {
        return overlayPermissionGranted;
    }

    public final boolean component7() {
        return overlayOpAllowed;
    }

    public final boolean component8() {
        return batteryOptimisationExempt;
    }

    public final boolean component9() {
        return isPowerSaveMode;
    }

    public final DeviceStateSnapshot copy(String p0, String p1, int p2, String p3, String p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9, boolean p10) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        new DeviceStateSnapshot(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return new DeviceStateSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(deviceManufacturer, deviceManufacturer);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(model, model);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(androidSdkInt, androidSdkInt)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(oemSkinVersion, oemSkinVersion);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(imePackage, imePackage);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        if (if-eq(overlayPermissionGranted, overlayPermissionGranted)) goto L_46;
        return 0;
      L_46:
        if (if-eq(overlayOpAllowed, overlayOpAllowed)) goto L_4d;
        return 0;
      L_4d:
        if (if-eq(batteryOptimisationExempt, batteryOptimisationExempt)) goto L_54;
        return 0;
      L_54:
        if (if-eq(isPowerSaveMode, isPowerSaveMode)) goto L_5b;
        return 0;
      L_5b:
        if (if-eq(isDoze, isDoze)) goto L_62;
        return 0;
      L_62:
        if (if-eq(accessibilityEnabled, accessibilityEnabled)) goto L_69;
        return 0;
      L_69:
        return 1;
    }

    public final boolean getAccessibilityEnabled() {
        return accessibilityEnabled;
    }

    public final int getAndroidSdkInt() {
        return androidSdkInt;
    }

    public final boolean getBatteryOptimisationExempt() {
        return batteryOptimisationExempt;
    }

    public final String getDeviceManufacturer() {
        return deviceManufacturer;
    }

    public final String getImePackage() {
        return imePackage;
    }

    public final String getModel() {
        return model;
    }

    public final String getOemSkinVersion() {
        return oemSkinVersion;
    }

    public final boolean getOverlayOpAllowed() {
        return overlayOpAllowed;
    }

    public final boolean getOverlayPermissionGranted() {
        return overlayPermissionGranted;
    }

    public int hashCode() {
        deviceManufacturer.hashCode();
        xp5.f(String.hashCode(..), model, 31);
        sx2.a(androidSdkInt, xp5.f(..), 31);
        xp5.f(sx2.a(..), oemSkinVersion, 31);
        xp5.f(xp5.f(..), imePackage, 31);
        xp5.e(xp5.f(..), 31, overlayPermissionGranted);
        xp5.e(xp5.e(..), 31, overlayOpAllowed);
        xp5.e(xp5.e(..), 31, batteryOptimisationExempt);
        xp5.e(xp5.e(..), 31, isPowerSaveMode);
        xp5.e(xp5.e(..), 31, isDoze);
        Boolean.hashCode(accessibilityEnabled);
        return Boolean.hashCode(..);
    }

    public final boolean isDoze() {
        return isDoze;
    }

    public final boolean isPowerSaveMode() {
        return isPowerSaveMode;
    }

    public String toString() {
        g.m("DeviceStateSnapshot(deviceManufacturer=", deviceManufacturer, ", model=", model, ", androidSdkInt=");
        sx2.A(androidSdkInt, ", oemSkinVersion=", oemSkinVersion, ", imePackage=", g.m(..));
        xp5.y(g.m(..), imePackage, ", overlayPermissionGranted=", overlayPermissionGranted, ", overlayOpAllowed=");
        db0.B(g.m(..), overlayOpAllowed, ", batteryOptimisationExempt=", batteryOptimisationExempt, ", isPowerSaveMode=");
        db0.B(g.m(..), isPowerSaveMode, ", isDoze=", isDoze, ", accessibilityEnabled=");
        g.k(g.m(..), accessibilityEnabled, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationAttempt
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationAttempt {
    public static final int $stable;
    private final AudioAfterCommit afterCommit;
    private final String attemptId;
    private final Long captureAudioMs;
    private final String captureGap;
    private final Long captureWallMs;
    private final TelemetryGateSnapshot gate;
    private final long generation;
    private final String instantStartArm;
    private final boolean isRetry;
    private final DictationFailureReason pendingFailureReason;
    private final String serverRegion;
    private final boolean sessionOpened;
    private final Long startElapsedMs;
    private final Long stopElapsedMs;
    private final boolean terminalBooked;
    private final String transcriptionId;

    static <clinit>() {
        $stable = AudioAfterCommit.$stable;
        return;
    }

    public DictationAttempt(String p0, long p1, TelemetryGateSnapshot p2, String p3, Long p4, Long p5, DictationFailureReason p6, boolean p7, boolean p8, String p9, boolean p10, String p11, String p12, Long p13, Long p14, AudioAfterCommit p15) {
        p0.getClass();
        p2.getClass();
        new Object();
        attemptId = p0;
        generation = p1;
        gate = p2;
        serverRegion = p3;
        startElapsedMs = p4;
        stopElapsedMs = p5;
        pendingFailureReason = p6;
        terminalBooked = p7;
        sessionOpened = p8;
        transcriptionId = p9;
        isRetry = p10;
        instantStartArm = p11;
        captureGap = p12;
        captureWallMs = p13;
        captureAudioMs = p14;
        afterCommit = p15;
        return;
    }

    public DictationAttempt(String p0, long p1, TelemetryGateSnapshot p2, String p3, Long p4, Long p5, DictationFailureReason p6, boolean p7, boolean p8, String p9, boolean p10, String p11, String p12, Long p13, Long p14, AudioAfterCommit p15, int p16, DefaultConstructorMarker p17) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_19;
      L_19:
      L_1b:
        if (if-eqz(v1)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(v1)) goto L_2a;
      L_2a:
      L_2c:
        if (if-eqz(v1)) goto L_32;
      L_32:
      L_34:
        if (if-eqz(v1)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(v1)) goto L_42;
      L_42:
      L_44:
        if (if-eqz(v1)) goto L_4b;
      L_4b:
      L_4d:
        if (if-eqz(v1)) goto L_54;
      L_54:
      L_56:
        if (if-eqz(v1)) goto L_5d;
      L_5d:
      L_5f:
        if (if-eqz(v1)) goto L_66;
      L_66:
      L_68:
        if (if-eqz(p16)) goto L_79;
      L_70:
      L_79:
      L_7c:
        new DictationAttempt(p0, p1, v6, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static DictationAttempt copy$default(DictationAttempt p0, String p1, long p2, TelemetryGateSnapshot p3, String p4, Long p5, Long p6, DictationFailureReason p7, boolean p8, boolean p9, String p10, boolean p11, String p12, String p13, Long p14, Long p15, AudioAfterCommit p16, int p17, Object p18) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v5)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v6)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v7)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v10)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v11)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v12)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v13)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v14)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v15)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(p1)) goto L_82;
      L_82:
      L_84:
        if (if-eqz(p14)) goto L_8d;
      L_8d:
      L_8f:
        if (if-eqz(p17)) goto L_bb;
      L_9a:
      L_bb:
      L_be:
        p0.copy(p1, p2, p3, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return DictationAttempt.copy(..);
    }

    public final Map captureExtra(String p0) {
        if (if-eqz(p0)) goto L_e;
        Intrinsics.c(transcriptionId, p0);
        if (if-eqz(Intrinsics.c(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(captureGap)) goto L_48;
        if (if-nez(0)) goto L_14;
      L_14:
        new MapBuilder();
        new MapBuilder(..).put("capture_gap", captureGap);
        if (if-eqz(captureWallMs)) goto L_32;
        captureWallMs.longValue();
        String.valueOf(Number.longValue(..), "capture_gap");
        new MapBuilder(..).put("capture_wall_ms", String.valueOf(..));
      L_32:
        if (if-eqz(captureAudioMs)) goto L_43;
        captureAudioMs.longValue();
        String.valueOf(Number.longValue(..), "capture_gap");
        new MapBuilder(..).put("capture_audio_ms", String.valueOf(..));
      L_43:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
      L_48:
        c.c();
        return c.c(..);
    }

    public final String component1() {
        return attemptId;
    }

    public final String component10() {
        return transcriptionId;
    }

    public final boolean component11() {
        return isRetry;
    }

    public final String component12() {
        return instantStartArm;
    }

    public final String component13() {
        return captureGap;
    }

    public final Long component14() {
        return captureWallMs;
    }

    public final Long component15() {
        return captureAudioMs;
    }

    public final AudioAfterCommit component16() {
        return afterCommit;
    }

    public final long component2() {
        return generation;
    }

    public final TelemetryGateSnapshot component3() {
        return gate;
    }

    public final String component4() {
        return serverRegion;
    }

    public final Long component5() {
        return startElapsedMs;
    }

    public final Long component6() {
        return stopElapsedMs;
    }

    public final DictationFailureReason component7() {
        return pendingFailureReason;
    }

    public final boolean component8() {
        return terminalBooked;
    }

    public final boolean component9() {
        return sessionOpened;
    }

    public final DictationAttempt copy(String p0, long p1, TelemetryGateSnapshot p2, String p3, Long p4, Long p5, DictationFailureReason p6, boolean p7, boolean p8, String p9, boolean p10, String p11, String p12, Long p13, Long p14, AudioAfterCommit p15) {
        p0.getClass();
        p2.getClass();
        new DictationAttempt(p0, p1, v3, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return new DictationAttempt(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(attemptId, attemptId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        Intrinsics.c(gate, gate);
        if (if-nez(Intrinsics.c(..))) goto L_2b;
        return 0;
      L_2b:
        Intrinsics.c(serverRegion, serverRegion);
        if (if-nez(Intrinsics.c(..))) goto L_36;
        return 0;
      L_36:
        Intrinsics.c(startElapsedMs, startElapsedMs);
        if (if-nez(Intrinsics.c(..))) goto L_41;
        return 0;
      L_41:
        Intrinsics.c(stopElapsedMs, stopElapsedMs);
        if (if-nez(Intrinsics.c(..))) goto L_4c;
        return 0;
      L_4c:
        if (if-eq(pendingFailureReason, pendingFailureReason)) goto L_53;
        return 0;
      L_53:
        if (if-eq(terminalBooked, terminalBooked)) goto L_5a;
        return 0;
      L_5a:
        if (if-eq(sessionOpened, sessionOpened)) goto L_61;
        return 0;
      L_61:
        Intrinsics.c(transcriptionId, transcriptionId);
        if (if-nez(Intrinsics.c(..))) goto L_6c;
        return 0;
      L_6c:
        if (if-eq(isRetry, isRetry)) goto L_73;
        return 0;
      L_73:
        Intrinsics.c(instantStartArm, instantStartArm);
        if (if-nez(Intrinsics.c(..))) goto L_7e;
        return 0;
      L_7e:
        Intrinsics.c(captureGap, captureGap);
        if (if-nez(Intrinsics.c(..))) goto L_89;
        return 0;
      L_89:
        Intrinsics.c(captureWallMs, captureWallMs);
        if (if-nez(Intrinsics.c(..))) goto L_94;
        return 0;
      L_94:
        Intrinsics.c(captureAudioMs, captureAudioMs);
        if (if-nez(Intrinsics.c(..))) goto L_9f;
        return 0;
      L_9f:
        Intrinsics.c(afterCommit, afterCommit);
        if (if-nez(Intrinsics.c(..))) goto L_aa;
        return 0;
      L_aa:
        return 1;
    }

    public final AudioAfterCommit getAfterCommit() {
        return afterCommit;
    }

    public final String getAttemptId() {
        return attemptId;
    }

    public final Long getCaptureAudioMs() {
        return captureAudioMs;
    }

    public final String getCaptureGap() {
        return captureGap;
    }

    public final Long getCaptureWallMs() {
        return captureWallMs;
    }

    public final TelemetryGateSnapshot getGate() {
        return gate;
    }

    public final long getGeneration() {
        return generation;
    }

    public final String getInstantStartArm() {
        return instantStartArm;
    }

    public final DictationFailureReason getPendingFailureReason() {
        return pendingFailureReason;
    }

    public final String getServerRegion() {
        return serverRegion;
    }

    public final boolean getSessionOpened() {
        return sessionOpened;
    }

    public final Long getStartElapsedMs() {
        return startElapsedMs;
    }

    public final Long getStopElapsedMs() {
        return stopElapsedMs;
    }

    public final boolean getTerminalBooked() {
        return terminalBooked;
    }

    public final String getTranscriptionId() {
        return transcriptionId;
    }

    public int hashCode() {
        attemptId.hashCode();
        sx2.b(String.hashCode(..), 31, generation, v3);
        gate.hashCode();
        if (if-nez(serverRegion)) goto L_1e;
      L_1e:
        0.hashCode();
      L_22:
        if (if-nez(startElapsedMs)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(stopElapsedMs)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(pendingFailureReason)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        xp5.e(TelemetryGateSnapshot.hashCode(..), 31, terminalBooked);
        xp5.e(xp5.e(..), 31, sessionOpened);
        if (if-nez(transcriptionId)) goto L_5a;
      L_5a:
        0.hashCode();
      L_5e:
        xp5.e(xp5.e(..), 31, isRetry);
        if (if-nez(instantStartArm)) goto L_6c;
      L_6c:
        0.hashCode();
      L_70:
        if (if-nez(captureGap)) goto L_78;
      L_78:
        0.hashCode();
      L_7c:
        if (if-nez(captureWallMs)) goto L_84;
      L_84:
        0.hashCode();
      L_88:
        if (if-nez(captureAudioMs)) goto L_90;
      L_90:
        0.hashCode();
      L_94:
        if (if-nez(afterCommit)) goto L_9b;
      L_9b:
        afterCommit.hashCode();
      L_9f:
        return xp5.e(..);
    }

    public final boolean isRetry() {
        return isRetry;
    }

    public final boolean isUnendedSession() {
        if (if-eqz(sessionOpened)) goto L_12;
        if (if-nez(terminalBooked)) goto L_12;
        gate.getEnabled();
        if (if-eqz(TelemetryGateSnapshot.getEnabled(..))) goto L_12;
        return 1;
      L_12:
        return 0;
    }

    public final boolean owns(String p0) {
        if (if-nez(p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(transcriptionId)) goto L_d;
        Intrinsics.c(transcriptionId, p0);
        return Intrinsics.c(..);
      L_d:
        return isRetry;
    }

    public String toString() {
        new StringBuilder("DictationAttempt(attemptId=");
        new StringBuilder(..).append(attemptId);
        new StringBuilder(..).append(", generation=");
        new StringBuilder(..).append(generation, v3);
        new StringBuilder(..).append(", gate=");
        new StringBuilder(..).append(gate);
        new StringBuilder(..).append(", serverRegion=");
        new StringBuilder(..).append(serverRegion);
        new StringBuilder(..).append(", startElapsedMs=");
        new StringBuilder(..).append(startElapsedMs);
        new StringBuilder(..).append(", stopElapsedMs=");
        new StringBuilder(..).append(stopElapsedMs);
        new StringBuilder(..).append(", pendingFailureReason=");
        new StringBuilder(..).append(pendingFailureReason);
        new StringBuilder(..).append(", terminalBooked=");
        new StringBuilder(..).append(terminalBooked);
        new StringBuilder(..).append(", sessionOpened=");
        new StringBuilder(..).append(sessionOpened);
        new StringBuilder(..).append(", transcriptionId=");
        new StringBuilder(..).append(transcriptionId);
        new StringBuilder(..).append(", isRetry=");
        new StringBuilder(..).append(isRetry);
        new StringBuilder(..).append(", instantStartArm=");
        new StringBuilder(..).append(instantStartArm);
        new StringBuilder(..).append(", captureGap=");
        new StringBuilder(..).append(captureGap);
        new StringBuilder(..).append(", captureWallMs=");
        new StringBuilder(..).append(captureWallMs);
        new StringBuilder(..).append(", captureAudioMs=");
        new StringBuilder(..).append(captureAudioMs);
        new StringBuilder(..).append(", afterCommit=");
        new StringBuilder(..).append(afterCommit);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final DictationAttempt withCapture(String p0, String p1, Long p2, Long p3) {
        p1.getClass();
        if (if-eqz(p0)) goto L_31;
        Intrinsics.c(transcriptionId, p0);
        if (if-nez(Intrinsics.c(..))) goto L_12;
      L_12:
        DictationAttempt.copy$default(this, 0, 0L, v4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p1, p2);
        return DictationAttempt.copy$default(..);
      L_31:
        return this;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationAttemptRegistry
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationAttemptRegistry {
    public static final int $stable = 8;
    private final AtomicReference current;
    private final AtomicLong generations;
    private final AtomicReference lastBooked;
    private final Function0 newAttemptId;

    public DictationAttemptRegistry() {
        new DictationAttemptRegistry(0, 1, 0);
        return;
    }

    public DictationAttemptRegistry(Function0 p0) {
        p0.getClass();
        new Object();
        newAttemptId = p0;
        new AtomicReference(0);
        current = new AtomicReference(..);
        new AtomicLong(0L, v2);
        generations = new AtomicLong(..);
        new AtomicReference(0);
        lastBooked = new AtomicReference(..);
        return;
    }

    public DictationAttemptRegistry(Function0 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_b;
        new qy0(14);
      L_b:
        new DictationAttemptRegistry(new qy0(..));
        return;
    }

    private static final String _init_$lambda$0() {
        db0.f();
        return db0.f(..);
    }

    public static String a() {
        DictationAttemptRegistry._init_$lambda$0();
        return DictationAttemptRegistry._init_$lambda$0(..);
    }

    public static DictationAttemptRegistry$Transition begin$default(DictationAttemptRegistry p0, TelemetryGateSnapshot p1, boolean p2, Long p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        if (if-eqz(p4)) goto L_a;
      L_a:
        p0.begin(p1, 0, 0);
        return DictationAttemptRegistry.begin(..);
    }

    public static boolean hasUnbookedAttempt$default(DictationAttemptRegistry p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.hasUnbookedAttempt(0);
        return DictationAttemptRegistry.hasUnbookedAttempt(..);
    }

    private final boolean isDurableDuplicate(String p0) {
        lastBooked.get();
        if (if-nez(AtomicReference.get(..))) goto L_c;
        return 0;
      L_c:
        AtomicReference.get(..).getTranscriptionId();
        Intrinsics.c(DictationAttemptRegistry$BookedTerminal.getTranscriptionId(..), p0);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        current.get();
        if (if-eqz(AtomicReference.get(..))) goto L_35;
        AtomicReference.get(..).isRetry();
        if (if-eqz(DictationAttempt.isRetry(..))) goto L_35;
        AtomicReference.get(..).getGeneration();
        AtomicReference.get(..).getGeneration();
        if (if-gtz(DictationAttempt.getGeneration(..))) goto L_34;
      L_34:
        return 0;
      L_35:
        return 1;
    }

    public final DictationAttemptRegistry$Transition begin(TelemetryGateSnapshot p0, boolean p1, Long p2) {
        p0.getClass();
        newAttemptId.invoke();
        generations.incrementAndGet();
        new DictationAttempt(Function0.invoke(..), AtomicLong.incrementAndGet(..), v4, p0, 0, p2, 0, 0, 0, 0, 0, p1, 0, 0, 0);
        current.getAndSet(new DictationAttempt(..));
        new DictationAttemptRegistry$Transition(AtomicReference.getAndSet(..), new DictationAttempt(..));
        return new DictationAttemptRegistry$Transition(..);
    }

    public final TerminalBooking bookTerminal(String p0) {
        if (if-eqz(p0)) goto L_f;
        DictationAttemptRegistry.isDurableDuplicate(p0);
        if (if-eqz(DictationAttemptRegistry.isDurableDuplicate(..))) goto L_f;
        return TerminalBooking.ALREADY_BOOKED;
      L_f:
        current.get();
        if (if-nez(AtomicReference.get(..))) goto L_1d;
        return TerminalBooking.NOT_OWNED;
      L_1d:
        AtomicReference.get(..).owns(p0);
        if (if-nez(DictationAttempt.owns(..))) goto L_26;
        return TerminalBooking.NOT_OWNED;
      L_26:
        AtomicReference.get(..).getTerminalBooked();
        if (if-eqz(DictationAttempt.getTerminalBooked(..))) goto L_2f;
        return TerminalBooking.ALREADY_BOOKED;
      L_2f:
        DictationAttempt.copy$default(AtomicReference.get(..), 0, 0L, v6, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0);
        current.compareAndSet(AtomicReference.get(..), DictationAttempt.copy$default(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_f;
        if (if-eqz(p0)) goto L_66;
        AtomicReference.get(..).getGeneration();
        new DictationAttemptRegistry$BookedTerminal(p0, DictationAttempt.getGeneration(..), DictationAttempt.copy$default(..));
        lastBooked.set(new DictationAttemptRegistry$BookedTerminal(..));
      L_66:
        return TerminalBooking.BOOKED;
    }

    public final void clear() {
        current.set(0);
        return;
    }

    public final DictationFailureReason consumePendingFailureReason() {
      L_2:
        current.get();
        if (if-nez(AtomicReference.get(..))) goto L_f;
        return 0;
      L_f:
        AtomicReference.get(..).getPendingFailureReason();
        if (if-nez(DictationAttempt.getPendingFailureReason(..))) goto L_16;
        return 0;
      L_16:
        DictationAttempt.copy$default(AtomicReference.get(..), 0, 0L, v5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        current.compareAndSet(AtomicReference.get(..), DictationAttempt.copy$default(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_2;
        return DictationAttempt.getPendingFailureReason(..);
    }

    public final Long consumeStartStamp() {
      L_2:
        current.get();
        if (if-nez(AtomicReference.get(..))) goto L_f;
        return 0;
      L_f:
        AtomicReference.get(..).getStartElapsedMs();
        if (if-eqz(DictationAttempt.getStartElapsedMs(..))) goto L_3c;
        DictationAttempt.copy$default(AtomicReference.get(..), 0, 0L, v5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        current.compareAndSet(AtomicReference.get(..), DictationAttempt.copy$default(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_2;
        return DictationAttempt.getStartElapsedMs(..);
      L_3c:
        return AtomicReference.compareAndSet(..);
    }

    public final Long consumeStopStamp() {
      L_2:
        current.get();
        if (if-nez(AtomicReference.get(..))) goto L_f;
        return 0;
      L_f:
        AtomicReference.get(..).getStopElapsedMs();
        if (if-eqz(DictationAttempt.getStopElapsedMs(..))) goto L_3c;
        DictationAttempt.copy$default(AtomicReference.get(..), 0, 0L, v5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        current.compareAndSet(AtomicReference.get(..), DictationAttempt.copy$default(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_2;
        return DictationAttempt.getStopElapsedMs(..);
      L_3c:
        return AtomicReference.compareAndSet(..);
    }

    public final boolean hasUnbookedAttempt(String p0) {
        current.get();
        if (if-eqz(AtomicReference.get(..))) goto L_19;
        AtomicReference.get(..).getTerminalBooked();
        if (if-nez(DictationAttempt.getTerminalBooked(..))) goto L_19;
        AtomicReference.get(..).owns(p0);
        if (if-eqz(DictationAttempt.owns(..))) goto L_19;
        return 1;
      L_19:
        return 0;
    }

    public final String instantStartArmFor(String p0) {
        current.get();
        if (if-eqz(AtomicReference.get(..))) goto L_1a;
        AtomicReference.get(..).owns(p0);
        if (if-eqz(DictationAttempt.owns(..))) goto L_12;
      L_12:
      L_13:
        if (if-eqz(0)) goto L_1a;
        0.getInstantStartArm();
        return DictationAttempt.getInstantStartArm(..);
      L_1a:
        return 0;
    }

    public final void markConcluded(long p0) {
      L_2:
        current.get();
        if (if-nez(AtomicReference.get(..))) goto L_e;
      L_e:
        AtomicReference.get(..).getGeneration();
        if (if-eqz(AtomicReference.get(..))) goto L_17;
      L_17:
        DictationAttempt.copy$default(AtomicReference.get(..), 0, 0L, v5, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0);
        current.compareAndSet(AtomicReference.get(..), DictationAttempt.copy$default(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_2;
        AtomicReference.get(..).getTranscriptionId();
        if (if-eqz(DictationAttempt.getTranscriptionId(..))) goto L_51;
        AtomicReference.get(..).getGeneration();
        new DictationAttemptRegistry$BookedTerminal(DictationAttempt.getTranscriptionId(..), DictationAttempt.getGeneration(..), v5);
        lastBooked.set(new DictationAttemptRegistry$BookedTerminal(..));
      L_51:
        return;
    }

    public final DictationAttempt peek() {
        current.get();
        return AtomicReference.get(..);
    }

    public final DictationAttempt update(Function1 p0) {
        p0.getClass();
      L_3:
        current.get();
        if (if-nez(AtomicReference.get(..))) goto L_f;
        return 0;
      L_f:
        p0.invoke(AtomicReference.get(..));
        current.compareAndSet(AtomicReference.get(..), Function1.invoke(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_3;
        return Function1.invoke(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationCancellationReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationCancellationReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final DictationCancellationReason[] $VALUES;
    public static final DictationCancellationReason EMPTY_RECORDING;
    public static final DictationCancellationReason LONG_INITIALIZATION;
    public static final DictationCancellationReason OVERLAY_HIDDEN;
    public static final DictationCancellationReason USER_ACTION_STOP;
    private final String key;

    private static final DictationCancellationReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new DictationCancellationReason("USER_ACTION_STOP", 0, "user_action_stop");
        USER_ACTION_STOP = new DictationCancellationReason(..);
        new DictationCancellationReason("EMPTY_RECORDING", 1, "empty_recording");
        EMPTY_RECORDING = new DictationCancellationReason(..);
        new DictationCancellationReason("LONG_INITIALIZATION", 2, "long_initialization");
        LONG_INITIALIZATION = new DictationCancellationReason(..);
        new DictationCancellationReason("OVERLAY_HIDDEN", 3, "overlay_hidden");
        OVERLAY_HIDDEN = new DictationCancellationReason(..);
        DictationCancellationReason.$values();
        $VALUES = DictationCancellationReason.$values(..);
        a.a(DictationCancellationReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DictationCancellationReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return DictationCancellationReason.$ENTRIES;
    }

    public static DictationCancellationReason valueOf(String p0) {
        Enum.valueOf(DictationCancellationReason.class, p0);
        return Enum.valueOf(..);
    }

    public static DictationCancellationReason[] values() {
        DictationCancellationReason.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationFailureReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationFailureReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final DictationFailureReason[] $VALUES;
    public static final DictationFailureReason AUDIO_CAPTURE_ERROR;
    public static final DictationFailureReason CLIENT_STATE_ERROR;
    public static final DictationFailureReason EXCESSIVE_DURATION_ERROR;
    public static final DictationFailureReason INSERTION_ERROR;
    public static final DictationFailureReason NETWORK_ERROR;
    public static final DictationFailureReason PROCESSING_TIMEOUT;
    public static final DictationFailureReason SERVICE_DESTROYED;
    public static final DictationFailureReason SESSION_UNENDED;
    public static final DictationFailureReason START_ABORTED;
    public static final DictationFailureReason TERMINAL_MISSING;
    public static final DictationFailureReason TRANSCRIPTION_ERROR;
    private final String key;

    private static final DictationFailureReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new DictationFailureReason("PROCESSING_TIMEOUT", 0, "processing_timeout");
        PROCESSING_TIMEOUT = new DictationFailureReason(..);
        new DictationFailureReason("TRANSCRIPTION_ERROR", 1, "transcription_error");
        TRANSCRIPTION_ERROR = new DictationFailureReason(..);
        new DictationFailureReason("SESSION_UNENDED", 2, "session_unended");
        SESSION_UNENDED = new DictationFailureReason(..);
        new DictationFailureReason("SERVICE_DESTROYED", 3, "service_destroyed");
        SERVICE_DESTROYED = new DictationFailureReason(..);
        new DictationFailureReason("START_ABORTED", 4, "start_aborted");
        START_ABORTED = new DictationFailureReason(..);
        new DictationFailureReason("EXCESSIVE_DURATION_ERROR", 5, "excessive_duration_error");
        EXCESSIVE_DURATION_ERROR = new DictationFailureReason(..);
        new DictationFailureReason("AUDIO_CAPTURE_ERROR", 6, "audio_capture_error");
        AUDIO_CAPTURE_ERROR = new DictationFailureReason(..);
        new DictationFailureReason("NETWORK_ERROR", 7, "network_error");
        NETWORK_ERROR = new DictationFailureReason(..);
        new DictationFailureReason("CLIENT_STATE_ERROR", 8, "client_state_error");
        CLIENT_STATE_ERROR = new DictationFailureReason(..);
        new DictationFailureReason("INSERTION_ERROR", 9, "insertion_error");
        INSERTION_ERROR = new DictationFailureReason(..);
        new DictationFailureReason("TERMINAL_MISSING", 10, "terminal_missing");
        TERMINAL_MISSING = new DictationFailureReason(..);
        DictationFailureReason.$values();
        $VALUES = DictationFailureReason.$values(..);
        a.a(DictationFailureReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DictationFailureReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return DictationFailureReason.$ENTRIES;
    }

    public static DictationFailureReason valueOf(String p0) {
        Enum.valueOf(DictationFailureReason.class, p0);
        return Enum.valueOf(..);
    }

    public static DictationFailureReason[] values() {
        DictationFailureReason.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationGestureSuppressionReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationGestureSuppressionReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final DictationGestureSuppressionReason[] $VALUES;
    public static final DictationGestureSuppressionReason DEBOUNCE_POPO;
    public static final DictationGestureSuppressionReason DEBOUNCE_PTT;
    public static final DictationGestureSuppressionReason RETRY_IN_FLIGHT;
    private final String key;

    private static final DictationGestureSuppressionReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new DictationGestureSuppressionReason("DEBOUNCE_PTT", 0, "debounce_ptt");
        DEBOUNCE_PTT = new DictationGestureSuppressionReason(..);
        new DictationGestureSuppressionReason("DEBOUNCE_POPO", 1, "debounce_popo");
        DEBOUNCE_POPO = new DictationGestureSuppressionReason(..);
        new DictationGestureSuppressionReason("RETRY_IN_FLIGHT", 2, "retry_in_flight");
        RETRY_IN_FLIGHT = new DictationGestureSuppressionReason(..);
        DictationGestureSuppressionReason.$values();
        $VALUES = DictationGestureSuppressionReason.$values(..);
        a.a(DictationGestureSuppressionReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DictationGestureSuppressionReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return DictationGestureSuppressionReason.$ENTRIES;
    }

    public static DictationGestureSuppressionReason valueOf(String p0) {
        Enum.valueOf(DictationGestureSuppressionReason.class, p0);
        return Enum.valueOf(..);
    }

    public static DictationGestureSuppressionReason[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationJourneyLog
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationJourneyLog {
    public static final int $stable = 0;
    public static final DictationJourneyLog INSTANCE = null;
    private static final String MESSAGE = "flow_journey_node";
    private static final long STORM_WINDOW_MS = 60000L;
    private static final Map caps;

    static <clinit>() {
        new DictationJourneyLog();
        INSTANCE = new DictationJourneyLog(..);
        DictationJourneyLog$NodeGroup.getEntries();
        ok0.p(DictationJourneyLog$NodeGroup.getEntries(..), 10);
        um3.a(ok0.p(..));
        if (if-ge(um3.a(..), 16)) goto L_1c;
      L_1c:
        new LinkedHashMap(16);
        Iterable.iterator();
      L_23:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        Iterable.iterator(..).next();
        Iterator.next(..).getCapPerWindow();
        new TelemetryStormCap(60000L, v6, DictationJourneyLog$NodeGroup.getCapPerWindow(..), 0, 4, 0);
        new LinkedHashMap(..).put(Iterator.next(..), new TelemetryStormCap(..));
      L_43:
        caps = new LinkedHashMap(..);
        return;
    }

    private DictationJourneyLog() {
        new Object();
        return;
    }

    public static Map buildAttributes$default(DictationJourneyLog p0, JourneyNode p1, SessionInfo p2, String p3, String p4, String p5, String p6, JourneyContext p7, Long p8, Long p9, Long p10, Map p11, int p12, Object p13) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_2a;
        new JourneyContext(0, 0, 0, 0, 0, 0, 0, 127, 0);
      L_2a:
      L_2c:
        if (if-eqz(v1)) goto L_32;
      L_32:
      L_34:
        if (if-eqz(v1)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(v1)) goto L_42;
      L_42:
      L_44:
        if (if-eqz(p12)) goto L_58;
        c.c();
      L_4d:
      L_58:
      L_5b:
        p0.buildAttributes(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return DictationJourneyLog.buildAttributes(..);
    }

    public static void emit$default(DictationJourneyLog p0, JourneyNode p1, SessionInfo p2, String p3, String p4, JourneyContext p5, Long p6, Long p7, Long p8, Map p9, int p10, Object p11) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_28;
        new JourneyContext(0, 0, 0, 0, 0, 0, 0, 127, 0);
      L_28:
      L_2a:
        if (if-eqz(v1)) goto L_30;
      L_30:
      L_32:
        if (if-eqz(v1)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v1)) goto L_40;
      L_40:
      L_42:
        if (if-eqz(p10)) goto L_52;
        c.c();
      L_4b:
      L_52:
      L_55:
        p0.emit(p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    private final DictationJourneyLog$NodeGroup groupOf(JourneyNode p0) {
        p0.ordinal();
        ra0.d();
        return 0;
        return DictationJourneyLog$NodeGroup.TERMINAL;
        return DictationJourneyLog$NodeGroup.AFTER_COMMIT;
        return DictationJourneyLog$NodeGroup.GESTURE;
        return DictationJourneyLog$NodeGroup.BUBBLE;
    }

    public final Map buildAttributes(JourneyNode p0, SessionInfo p1, String p2, String p3, String p4, String p5, JourneyContext p6, Long p7, Long p8, Long p9, Map p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p6.getClass();
        p10.getClass();
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("node", JourneyNode.getKey(..));
        if (if-eqz(p4)) goto L_2a;
        new MapBuilder(..).put("outcome", p4);
      L_2a:
        if (if-eqz(p5)) goto L_34;
        new MapBuilder(..).put("reason", p5);
      L_34:
        p6.getAttemptId();
        if (if-eqz(JourneyContext.getAttemptId(..))) goto L_42;
        new MapBuilder(..).put("attempt_id", JourneyContext.getAttemptId(..));
      L_42:
        p6.getTranscriptionId();
        if (if-eqz(JourneyContext.getTranscriptionId(..))) goto L_50;
        new MapBuilder(..).put("transcription_id", JourneyContext.getTranscriptionId(..));
      L_50:
        p6.getOpportunityId();
        if (if-eqz(JourneyContext.getOpportunityId(..))) goto L_5e;
        new MapBuilder(..).put("opportunity_id", JourneyContext.getOpportunityId(..));
      L_5e:
        p6.getPackageName();
        if (if-eqz(JourneyContext.getPackageName(..))) goto L_6c;
        new MapBuilder(..).put("package_name", JourneyContext.getPackageName(..));
      L_6c:
        p6.getFlowState();
        if (if-eqz(JourneyContext.getFlowState(..))) goto L_7a;
        new MapBuilder(..).put("flow_state", JourneyContext.getFlowState(..));
      L_7a:
        p6.getServerRegion();
        if (if-eqz(JourneyContext.getServerRegion(..))) goto L_88;
        new MapBuilder(..).put("server_region", JourneyContext.getServerRegion(..));
      L_88:
        p6.getRepairState();
        if (if-eqz(JourneyContext.getRepairState(..))) goto L_96;
        new MapBuilder(..).put("repair_state", JourneyContext.getRepairState(..));
      L_96:
        if (if-eqz(p7)) goto L_a8;
        p7.longValue();
        String.valueOf(Number.longValue(..), p5);
        new MapBuilder(..).put("latency_ms", String.valueOf(..));
      L_a8:
        if (if-eqz(p8)) goto L_ba;
        p8.longValue();
        String.valueOf(Number.longValue(..), p5);
        new MapBuilder(..).put("elapsed_ms", String.valueOf(..));
      L_ba:
        if (if-eqz(p9)) goto L_cc;
        p9.longValue();
        String.valueOf(Number.longValue(..), p5);
        new MapBuilder(..).put("seq", String.valueOf(..));
      L_cc:
        p1.getAnonymizedUserId();
        if (if-eqz(SessionInfo.getAnonymizedUserId(..))) goto L_da;
        new MapBuilder(..).put("user_id", SessionInfo.getAnonymizedUserId(..));
      L_da:
        p1.getAppVersion();
        new MapBuilder(..).put("app_version", SessionInfo.getAppVersion(..));
        new MapBuilder(..).put("device_manufacturer", p2);
        new MapBuilder(..).put("android_version", p3);
        p1.isInternalUser();
        String.valueOf(SessionInfo.isInternalUser(..));
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        p10.entrySet();
        Map.entrySet(..).iterator();
      L_102:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_124;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new MapBuilder(..).containsKey(Map$Entry.getKey(..));
        if (if-nez(MapBuilder.containsKey(..))) goto L_102;
        new MapBuilder(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_124:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emit(JourneyNode p0, SessionInfo p1, String p2, String p3, JourneyContext p4, Long p5, Long p6, Long p7, Map p8) {
        p0.getClass();
        p1.getClass();
        p4.getClass();
        p8.getClass();
        String.valueOf(Build$VERSION.SDK_INT);
        DictationJourneyLog.groupOf(p0);
        c.d(DictationJourneyLog.caps, DictationJourneyLog.groupOf(..));
        c.d(..).admit();
        if (if-nez(TelemetryStormCap.admit(..))) goto L_48;
        DictationJourneyLog.groupOf(..).getTag();
        Build.MANUFACTURER.getClass();
        p1.getAppVersion();
        p1.isInternalUser();
        DictationMetrics.INSTANCE.emitJourneyLogOverflow(DictationJourneyLog$NodeGroup.getTag(..), Build.MANUFACTURER, String.valueOf(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        return;
      L_48:
        Build.MANUFACTURER.getClass();
        DictationJourneyLog.buildAttributes(DictationJourneyLog$NodeGroup.getTag(..), DictationJourneyLog$NodeGroup.getTag(..), Build.MANUFACTURER, String.valueOf(..), Build.MANUFACTURER, String.valueOf(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p6, p7, p8);
        Map.size();
        new ArrayList(Map.size(..));
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_71:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_91;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_91:
        new ArrayList(..).toArray(a4.a(..));
        y3.k();
        DictationJourneyLog.levelFor(DictationJourneyLog$NodeGroup.getTag(..), Build.MANUFACTURER);
        Arrays.copyOf(Collection.toArray(..), DictationJourneyLog$NodeGroup.getTag(..));
        b4.a(Arrays.copyOf(..));
        g.a(b4.a(..));
        y3.k(..).e(DictationJourneyLog.levelFor(..), g.a(..), "flow_journey_node", 0);
        return;
      L_bb:
        KotlinExtensionKt.tag(this);
        DictationJourneyLog.levelFor(..).getMessage();
        db0.x("journey log emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationJourneyLog.levelFor(..));
        return;
    }

    public final SentryLogLevel levelFor(JourneyNode p0, String p1) {
        p0.getClass();
        p0.ordinal();
        ra0.d();
        return 0;
        Intrinsics.c(p1, "success");
        if (if-eqz(Intrinsics.c(..))) goto L_1e;
        return SentryLogLevel.INFO;
      L_1e:
        return SentryLogLevel.WARN;
        return SentryLogLevel.WARN;
        return SentryLogLevel.WARN;
        return SentryLogLevel.INFO;
        Intrinsics.c(p1, "shown");
        if (if-eqz(Intrinsics.c(..))) goto L_35;
        return SentryLogLevel.INFO;
      L_35:
        return SentryLogLevel.WARN;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationLifecycleEvent
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationLifecycleEvent extends Enum {
    private static final qm1 $ENTRIES;
    private static final DictationLifecycleEvent[] $VALUES;
    public static final DictationLifecycleEvent AUDIO_SILENCE_DETECTED;
    public static final DictationLifecycleEvent BUBBLE_VISIBILITY_OUTCOME;
    public static final DictationLifecycleEvent DICTATION_ATTEMPTED;
    public static final DictationLifecycleEvent DICTATION_CANCELLED;
    public static final DictationLifecycleEvent DICTATION_FAILURE;
    public static final DictationLifecycleEvent DICTATION_REJECTED;
    public static final DictationLifecycleEvent DICTATION_STARTED;
    public static final DictationLifecycleEvent DICTATION_STOPPED;
    public static final DictationLifecycleEvent FOCUS_CLEARED;
    public static final DictationLifecycleEvent INSERT_TEXT_ERROR;
    public static final DictationLifecycleEvent MIC_ACQUISITION;
    public static final DictationLifecycleEvent PASTE_ERROR;
    public static final DictationLifecycleEvent POST_SUBMISSION_ERROR;
    public static final DictationLifecycleEvent SERVICE_CREATED;
    public static final DictationLifecycleEvent SERVICE_DESTROYED;
    public static final DictationLifecycleEvent TEXT_FIELD_FOCUSED;
    public static final DictationLifecycleEvent TRANSCRIPTION_ERROR;
    private final String spanOperation;

    private static final DictationLifecycleEvent[] $values() {
        return v0;
    }

    static <clinit>() {
        new DictationLifecycleEvent("SERVICE_CREATED", 0, "service.created");
        SERVICE_CREATED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("TEXT_FIELD_FOCUSED", 1, "ui.text_field_focused");
        TEXT_FIELD_FOCUSED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("BUBBLE_VISIBILITY_OUTCOME", 2, "ui.bubble_visibility_outcome");
        BUBBLE_VISIBILITY_OUTCOME = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("FOCUS_CLEARED", 3, "ui.focus_cleared");
        FOCUS_CLEARED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("DICTATION_ATTEMPTED", 4, "dictation.attempted");
        DICTATION_ATTEMPTED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("DICTATION_REJECTED", 5, "dictation.rejected");
        DICTATION_REJECTED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("DICTATION_CANCELLED", 6, "dictation.cancelled");
        DICTATION_CANCELLED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("DICTATION_FAILURE", 7, "dictation.failure");
        DICTATION_FAILURE = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("MIC_ACQUISITION", 8, "dictation.mic_acquisition");
        MIC_ACQUISITION = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("AUDIO_SILENCE_DETECTED", 9, "dictation.audio_silence_detected");
        AUDIO_SILENCE_DETECTED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("DICTATION_STARTED", 10, "dictation.started");
        DICTATION_STARTED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("DICTATION_STOPPED", 11, "dictation.stopped");
        DICTATION_STOPPED = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("TRANSCRIPTION_ERROR", 12, "dictation.transcription_error");
        TRANSCRIPTION_ERROR = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("POST_SUBMISSION_ERROR", 13, "dictation.post_submission_error");
        POST_SUBMISSION_ERROR = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("INSERT_TEXT_ERROR", 14, "dictation.insert_text_error");
        INSERT_TEXT_ERROR = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("PASTE_ERROR", 15, "dictation.paste_error");
        PASTE_ERROR = new DictationLifecycleEvent(..);
        new DictationLifecycleEvent("SERVICE_DESTROYED", 16, "service.destroyed");
        SERVICE_DESTROYED = new DictationLifecycleEvent(..);
        DictationLifecycleEvent.$values();
        $VALUES = DictationLifecycleEvent.$values(..);
        a.a(DictationLifecycleEvent.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DictationLifecycleEvent(String p0, int p1, String p2) {
        new Enum(p0, p1);
        spanOperation = p2;
        return;
    }

    public static qm1 getEntries() {
        return DictationLifecycleEvent.$ENTRIES;
    }

    public static DictationLifecycleEvent valueOf(String p0) {
        Enum.valueOf(DictationLifecycleEvent.class, p0);
        return Enum.valueOf(..);
    }

    public static DictationLifecycleEvent[] values() {
        DictationLifecycleEvent.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getSpanOperation() {
        return spanOperation;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationMetrics {
    public static final int $stable = 0;
    public static final String HTTP_FALLBACK_RESULT_DROPPED = "dropped";
    public static final DictationMetrics INSTANCE = null;
    private static final String METRIC_ATTEMPTED = "android.dictation.attempted";
    private static final String METRIC_AUDIO_SENT_RATIO = "android.dictation.audio_sent_to_recorded_ratio";
    private static final String METRIC_AUDIO_SILENCE_DETECTED = "android.dictation.audio_silence_detected";
    private static final String METRIC_AUDIO_TAIL_DROPPED_BYTES = "android.dictation.audio_tail_dropped_bytes";
    private static final String METRIC_AUDIO_UNSENT_BYTES = "android.dictation.audio_unsent_bytes";
    private static final String METRIC_CANCELLED = "android.dictation.cancelled";
    private static final String METRIC_CONTEXT_CAPTURE_DROPPED = "android.dictation.context_capture_dropped";
    private static final String METRIC_EARLY_MIC_DISCARDED = "android.dictation.early_mic_discarded";
    private static final String METRIC_FAILURE = "android.dictation.failure";
    private static final String METRIC_GESTURE_SUPPRESSED = "android.dictation.gesture_suppressed";
    private static final String METRIC_HEAD_SILENCE_MS = "android.dictation.head_silence_ms";
    private static final String METRIC_HTTP_FALLBACK = "android.grpc.http_fallback";
    private static final String METRIC_JOURNEY_LOG_OVERFLOW = "android.dictation.journey_log_overflow";
    private static final String METRIC_LATENCY = "android.dictation.latency";
    private static final String METRIC_MIC_ACQUISITION_FAILURE = "android.dictation.mic_acquisition_failure";
    private static final String METRIC_MIC_ACQUISITION_LATENCY = "android.dictation.mic_acquisition_latency";
    private static final String METRIC_MIC_ACQUISITION_SUCCESS = "android.dictation.mic_acquisition_success";
    private static final String METRIC_REJECTED = "android.dictation.rejected";
    private static final String METRIC_SERVER_STATUS = "android.dictation.server_status";
    private static final String METRIC_SIGNIN_GATE_EVAL = "android.dictation.signin_gate_eval";
    private static final String METRIC_STOPPED = "android.dictation.stopped";
    private static final String METRIC_STREAM_ABANDONED = "android.grpc.stream_abandoned";
    private static final String METRIC_STREAM_DEGRADED = "android.grpc.stream_degraded";
    private static final String METRIC_SUCCESS = "android.dictation.success";
    private static final String METRIC_TAP_TO_MIC_LATENCY = "android.dictation.tap_to_mic_latency";

    static <clinit>() {
        new DictationMetrics();
        INSTANCE = new DictationMetrics(..);
        return;
    }

    private DictationMetrics() {
        new Object();
        return;
    }

    private final Map buildReliabilityTags(String p0, String p1, String p2, boolean p3) {
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p1);
        new MapBuilder(..).put("arm", p0);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildAudioSilenceTags(String p0, boolean p1) {
        p0.getClass();
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p0);
        String.valueOf(p1);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildCancelledTags(DictationCancellationReason p0, String p1, String p2, boolean p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("cancellation_reason", DictationCancellationReason.getKey(..));
        new MapBuilder(..).put("device_manufacturer", p1);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).put("instant_start", p4);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildContextCaptureDroppedTags(String p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p0);
        new MapBuilder(..).put("variant", p1);
        String.valueOf(p2);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildEarlyMicDiscardedTags(String p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        new MapBuilder(..).put("reason", p0);
        new MapBuilder(..).put("instant_start", p1);
        new MapBuilder(..).put("device_manufacturer", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildFailureTags(DictationFailureReason p0, String p1, String p2, boolean p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("failure_reason", DictationFailureReason.getKey(..));
        new MapBuilder(..).put("device_manufacturer", p1);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).put("instant_start", p4);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildGestureSuppressedTags(DictationGestureSuppressionReason p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("suppression_reason", DictationGestureSuppressionReason.getKey(..));
        new MapBuilder(..).put("device_manufacturer", p1);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildLatencyTags(String p0, String p1, String p2, boolean p3, boolean p4, String p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.getClass();
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p0);
        new MapBuilder(..).put("server_region", p1);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        String.valueOf(p4);
        new MapBuilder(..).put("is_fallback", String.valueOf(..));
        new MapBuilder(..).put("instant_start", p5);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildMicTags(String p0, boolean p1, boolean p2, String p3) {
        p0.getClass();
        p3.getClass();
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p0);
        String.valueOf(p1);
        new MapBuilder(..).put("is_bluetooth", String.valueOf(..));
        String.valueOf(p2);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).put("instant_start", p3);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildRejectedTags(DictationRejectionReason p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("rejection_reason", DictationRejectionReason.getKey(..));
        new MapBuilder(..).put("device_manufacturer", p1);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildSignInGateEvalTags(String p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        new MapBuilder();
        new MapBuilder(..).put("arm", p0);
        new MapBuilder(..).put("device_manufacturer", p1);
        String.valueOf(p2);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildTapToMicTags(String p0, String p1, boolean p2, String p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p0);
        new MapBuilder(..).put("variant", p1);
        String.valueOf(p2);
        new MapBuilder(..).put("context_awareness_enabled", String.valueOf(..));
        new MapBuilder(..).put("instant_start", p3);
        String.valueOf(p4);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildVersionedTags(String p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p0);
        new MapBuilder(..).put("android_version", p1);
        new MapBuilder(..).put("app_version", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emitAttempted(String p0, String p1, String p2, boolean p3) {
        xp5.w(p0, p1, p2);
        DictationMetrics.buildVersionedTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.attempted", DictationMetrics.buildVersionedTags(..));
        return;
    }

    public final void emitAudioSentRatio(double p0, String p1, String p2, String p3, boolean p4, String p5) {
        g.z(p1, p2, p3, p5);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        new Pair("instant_start", p5);
        c.k(new Pair(..), DictationMetrics.buildReliabilityTags(..));
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.audio_sent_to_recorded_ratio", p0, v2, c.k(..));
        return;
    }

    public final void emitAudioSilenceDetected(String p0, boolean p1) {
        p0.getClass();
        DictationMetrics.buildAudioSilenceTags(p0, p1);
        SentryStandardTagsKt.emitSentryCount("android.dictation.audio_silence_detected", DictationMetrics.buildAudioSilenceTags(..));
        return;
    }

    public final void emitAudioTailDroppedBytes(int p0, String p1, String p2, String p3, boolean p4) {
        xp5.w(p1, p2, p3);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.audio_tail_dropped_bytes", v0, v1, DictationMetrics.buildReliabilityTags(..));
        return;
    }

    public final void emitAudioUnsentBytes(long p0, String p1, String p2, String p3, boolean p4) {
        xp5.w(p1, p2, p3);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.audio_unsent_bytes", p0, v2, DictationMetrics.buildReliabilityTags(..));
        return;
    }

    public final void emitCancelled(DictationCancellationReason p0, String p1, String p2, boolean p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        DictationMetrics.buildCancelledTags(p0, p1, p2, p3, p4);
        SentryStandardTagsKt.emitSentryCount("android.dictation.cancelled", DictationMetrics.buildCancelledTags(..));
        return;
    }

    public final void emitContextCaptureDropped(String p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        DictationMetrics.buildContextCaptureDroppedTags(p0, p1, p2);
        SentryStandardTagsKt.emitSentryCount("android.dictation.context_capture_dropped", DictationMetrics.buildContextCaptureDroppedTags(..));
        return;
    }

    public final void emitEarlyMicDiscarded(String p0, String p1, String p2, boolean p3) {
        xp5.w(p0, p1, p2);
        DictationMetrics.buildEarlyMicDiscardedTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.early_mic_discarded", DictationMetrics.buildEarlyMicDiscardedTags(..));
        return;
    }

    public final void emitFailure(DictationFailureReason p0, String p1, String p2, boolean p3, String p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        DictationMetrics.buildFailureTags(p0, p1, p2, p3, p4);
        SentryStandardTagsKt.emitSentryCount("android.dictation.failure", DictationMetrics.buildFailureTags(..));
        return;
    }

    public final void emitGestureSuppressed(DictationGestureSuppressionReason p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        DictationMetrics.buildGestureSuppressedTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.gesture_suppressed", DictationMetrics.buildGestureSuppressedTags(..));
        return;
    }

    public final void emitHeadSilenceMs(long p0, String p1, String p2, boolean p3, String p4) {
        xp5.w(p1, p2, p4);
        new MapBuilder();
        new MapBuilder(..).put("device_manufacturer", p2);
        new MapBuilder(..).put("variant", p1);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).put("instant_start", p4);
        new MapBuilder(..).b();
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.head_silence_ms", this, p0, MapBuilder.b(..));
        return;
    }

    public final void emitHttpFallbackOutcome(String p0, String p1, String p2, String p3, boolean p4) {
        g.z(p0, p1, p2, p3);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        new Pair("result", p0);
        c.k(new Pair(..), DictationMetrics.buildReliabilityTags(..));
        SentryStandardTagsKt.emitSentryCount("android.grpc.http_fallback", c.k(..));
        return;
    }

    public final void emitJourneyLogOverflow(String p0, String p1, String p2, String p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new MapBuilder();
        new MapBuilder(..).put("node_group", p0);
        DictationMetrics.INSTANCE.buildVersionedTags(p1, p2, p3, p4);
        new MapBuilder(..).putAll(DictationMetrics.buildVersionedTags(..));
        new MapBuilder(..).b();
        SentryStandardTagsKt.emitSentryCount("android.dictation.journey_log_overflow", MapBuilder.b(..));
        return;
    }

    public final void emitLatency(long p0, String p1, String p2, String p3, boolean p4, boolean p5, String p6) {
        g.z(p1, p2, p3, p6);
        DictationMetrics.buildLatencyTags(p1, p2, p3, p4, p5, p6);
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.latency", p0, v9, DictationMetrics.buildLatencyTags(..));
        return;
    }

    public final void emitMicAcquisitionFailure(String p0, boolean p1, boolean p2, String p3) {
        p0.getClass();
        p3.getClass();
        DictationMetrics.buildMicTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.mic_acquisition_failure", DictationMetrics.buildMicTags(..));
        return;
    }

    public final void emitMicAcquisitionLatency(long p0, String p1, boolean p2, boolean p3, String p4) {
        p1.getClass();
        p4.getClass();
        DictationMetrics.buildMicTags(p1, p2, p3, p4);
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.mic_acquisition_latency", p0, v2, DictationMetrics.buildMicTags(..));
        return;
    }

    public final void emitMicAcquisitionSuccess(String p0, boolean p1, boolean p2, String p3) {
        p0.getClass();
        p3.getClass();
        DictationMetrics.buildMicTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.mic_acquisition_success", DictationMetrics.buildMicTags(..));
        return;
    }

    public final void emitRejected(DictationRejectionReason p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        DictationMetrics.buildRejectedTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.rejected", DictationMetrics.buildRejectedTags(..));
        return;
    }

    public final void emitServerStatus(String p0, String p1, String p2, String p3, boolean p4, String p5) {
        g.A(p0, p1, p2, p3, p5);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        new Pair("status", p0);
        new Pair("instant_start", p5);
        c.f(Pair.<init>(..));
        c.j(DictationMetrics.buildReliabilityTags(..), c.f(..));
        SentryStandardTagsKt.emitSentryCount("android.dictation.server_status", c.j(..));
        return;
    }

    public final void emitSignInGateEval(String p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        DictationMetrics.buildSignInGateEvalTags(p0, p1, p2);
        SentryStandardTagsKt.emitSentryCount("android.dictation.signin_gate_eval", DictationMetrics.buildSignInGateEvalTags(..));
        return;
    }

    public final void emitStopped(String p0, String p1, String p2, boolean p3) {
        xp5.w(p0, p1, p2);
        DictationMetrics.buildVersionedTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.stopped", DictationMetrics.buildVersionedTags(..));
        return;
    }

    public final void emitStreamAbandoned(String p0, String p1, String p2, String p3, boolean p4, String p5) {
        g.A(p0, p1, p2, p3, p5);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        new Pair("reason", p0);
        new Pair("instant_start", p5);
        c.f(Pair.<init>(..));
        c.j(DictationMetrics.buildReliabilityTags(..), c.f(..));
        SentryStandardTagsKt.emitSentryCount("android.grpc.stream_abandoned", c.j(..));
        return;
    }

    public final void emitStreamDegraded(String p0, String p1, String p2, String p3, boolean p4, String p5) {
        g.A(p0, p1, p2, p3, p5);
        DictationMetrics.buildReliabilityTags(p1, p2, p3, p4);
        new Pair("reason", p0);
        new Pair("instant_start", p5);
        c.f(Pair.<init>(..));
        c.j(DictationMetrics.buildReliabilityTags(..), c.f(..));
        SentryStandardTagsKt.emitSentryCount("android.grpc.stream_degraded", c.j(..));
        return;
    }

    public final void emitSuccess(String p0, String p1, String p2, boolean p3) {
        xp5.w(p0, p1, p2);
        DictationMetrics.buildVersionedTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.dictation.success", DictationMetrics.buildVersionedTags(..));
        return;
    }

    public final void emitTapToMicLatency(long p0, String p1, String p2, boolean p3, String p4, boolean p5) {
        xp5.w(p1, p2, p4);
        DictationMetrics.buildTapToMicTags(p1, p2, p3, p4, p5);
        SentryStandardTagsKt.emitSentryDistribution("android.dictation.tap_to_mic_latency", p0, v8, DictationMetrics.buildTapToMicTags(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationRejectionReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationRejectionReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final DictationRejectionReason[] $VALUES;
    public static final DictationRejectionReason ACCESSIBILITY_NOT_ENABLED;
    public static final DictationRejectionReason IT_ADMIN_BLOCKED;
    public static final DictationRejectionReason MIC_PERMISSION_DENIED;
    public static final DictationRejectionReason NOT_SIGNED_IN;
    public static final DictationRejectionReason NO_INTERNET;
    public static final DictationRejectionReason OVERLAY_PERMISSION_DENIED;
    public static final DictationRejectionReason WEEKLY_WORD_LIMIT;
    public static final DictationRejectionReason WEEKLY_WORD_LIMIT_SOFT;
    public static final DictationRejectionReason WEEKLY_WORD_LIMIT_WARNING;
    private final String key;

    private static final DictationRejectionReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new DictationRejectionReason("WEEKLY_WORD_LIMIT", 0, "weekly_word_limit");
        WEEKLY_WORD_LIMIT = new DictationRejectionReason(..);
        new DictationRejectionReason("WEEKLY_WORD_LIMIT_WARNING", 1, "weekly_word_limit_warning");
        WEEKLY_WORD_LIMIT_WARNING = new DictationRejectionReason(..);
        new DictationRejectionReason("WEEKLY_WORD_LIMIT_SOFT", 2, "weekly_word_limit_soft");
        WEEKLY_WORD_LIMIT_SOFT = new DictationRejectionReason(..);
        new DictationRejectionReason("NO_INTERNET", 3, "no_internet");
        NO_INTERNET = new DictationRejectionReason(..);
        new DictationRejectionReason("NOT_SIGNED_IN", 4, "not_signed_in");
        NOT_SIGNED_IN = new DictationRejectionReason(..);
        new DictationRejectionReason("IT_ADMIN_BLOCKED", 5, "it_admin_blocked");
        IT_ADMIN_BLOCKED = new DictationRejectionReason(..);
        new DictationRejectionReason("MIC_PERMISSION_DENIED", 6, "mic_permission_denied");
        MIC_PERMISSION_DENIED = new DictationRejectionReason(..);
        new DictationRejectionReason("OVERLAY_PERMISSION_DENIED", 7, "overlay_permission_denied");
        OVERLAY_PERMISSION_DENIED = new DictationRejectionReason(..);
        new DictationRejectionReason("ACCESSIBILITY_NOT_ENABLED", 8, "accessibility_not_enabled");
        ACCESSIBILITY_NOT_ENABLED = new DictationRejectionReason(..);
        DictationRejectionReason.$values();
        $VALUES = DictationRejectionReason.$values(..);
        a.a(DictationRejectionReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DictationRejectionReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return DictationRejectionReason.$ENTRIES;
    }

    public static DictationRejectionReason valueOf(String p0) {
        Enum.valueOf(DictationRejectionReason.class, p0);
        return Enum.valueOf(..);
    }

    public static DictationRejectionReason[] values() {
        DictationRejectionReason.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationTracer {
    public static final int $stable;
    public static final DictationTracer$Companion Companion;
    private static final y63 instance$delegate;
    private final DictationAttemptRegistry attempts;
    private String currentBubbleOpportunityId;
    private String currentSessionTranscriptionId;
    private final EventDeduplicator deduplicator;
    private f1 dictationTransaction;
    private String dictationTransactionId;
    private DictationTracer$DictationCorrelation lastStartedCorrelation;
    private final Mutex mutex;
    private f1 serviceTransaction;
    private String serviceTransactionId;
    private Function0 sessionInfoProvider;
    private TelemetryGate telemetryGate;
    private final SentryTransactionManager transactionManager;

    static <clinit>() {
        new DictationTracer$Companion(0);
        Companion = new DictationTracer$Companion(..);
        $stable = 8;
        new qy0(15);
        a.b(new qy0(..));
        instance$delegate = a.b(..);
        return;
    }

    public DictationTracer() {
        new DictationTracer(0, 1, 0);
        return;
    }

    public DictationTracer(SentryTransactionManager p0) {
        p0.getClass();
        new Object();
        transactionManager = p0;
        new MutexImpl();
        mutex = new MutexImpl(..);
        new EventDeduplicator();
        deduplicator = new EventDeduplicator(..);
        new DictationAttemptRegistry(0, 1, 0);
        attempts = new DictationAttemptRegistry(..);
        TelemetryGate.Companion.getDENY_ALL();
        telemetryGate = TelemetryGate$Companion.getDENY_ALL(..);
        return;
    }

    public DictationTracer(SentryTransactionManager p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        SentryTransactionManager.Companion.getInstance();
      L_a:
        new DictationTracer(SentryTransactionManager$Companion.getInstance(..));
        return;
    }

    public static DictationAttempt a(String p0, CaptureGap p1, long p2, long p3, DictationAttempt p4) {
        DictationTracer.onCaptureTiming$lambda$0(p0, p1, p2, v3, p3, v5, p4);
        return DictationTracer.onCaptureTiming$lambda$0(..);
    }

    public static final Object access$finishDictationSession(DictationTracer p0, SpanStatus p1, nv0 p2) {
        p0.finishDictationSession(p1, p2);
        return DictationTracer.finishDictationSession(..);
    }

    public static final y63 access$getInstance$delegate$cp() {
        return DictationTracer.instance$delegate;
    }

    private final void addBreadcrumb(DictationLifecycleEvent p0, Map p1) {
        new f();
        p0.getSpanOperation();
        v = DictationLifecycleEvent.getSpanOperation(..);
        B = "dictation.lifecycle";
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_29;
        if (if-eq(Enum.ordinal(..), 2)) goto L_29;
        if (if-eq(Enum.ordinal(..), 3)) goto L_29;
        if (if-eq(Enum.ordinal(..), 4)) goto L_29;
        if (if-eq(Enum.ordinal(..), 5)) goto L_29;
      L_29:
      L_2b:
        M = SentryLevel.ERROR;
        if (if-eqz(currentBubbleOpportunityId)) goto L_36;
        new f(..).d(currentBubbleOpportunityId, "bubble_opportunity_id");
      L_36:
        p1.entrySet();
        Map.entrySet(..).iterator();
      L_3e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5c;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).toString();
        new f(..).d(Object.toString(..), Map$Entry.getKey(..));
      L_5c:
        y3.a(new f(..));
        return;
    }

    public static void addBreadcrumb$default(DictationTracer p0, DictationLifecycleEvent p1, Map p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_8;
        c.c();
      L_8:
        p0.addBreadcrumb(p1, c.c(..));
        return;
    }

    public static DictationAttempt b(String p0, DictationAttempt p1) {
        DictationTracer.recordServerRegion$lambda$0(p0, p1);
        return DictationTracer.recordServerRegion$lambda$0(..);
    }

    public static AttemptStamp beginAttempt$default(DictationTracer p0, boolean p1, Long p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        if (if-eqz(p3)) goto L_a;
      L_a:
        p0.beginAttempt(0, 0);
        return DictationTracer.beginAttempt(..);
    }

    public static DictationAttempt c(DictationFailureReason p0, DictationAttempt p1) {
        DictationTracer.recordFailureCause$lambda$0(p0, p1);
        return DictationTracer.recordFailureCause$lambda$0(..);
    }

    private final Map captureExtra(String p0) {
        attempts.peek();
        if (if-nez(DictationAttemptRegistry.peek(..))) goto L_d;
        c.c();
        return c.c(..);
      L_d:
        c.c(..).captureExtra(p0);
        AudioAfterCommitKt.afterCommitTerminalExtra(c.c(..), p0);
        c.j(DictationAttempt.captureExtra(..), AudioAfterCommitKt.afterCommitTerminalExtra(..));
        return c.j(..);
    }

    public static DictationAttempt d(String p0, DictationAttempt p1) {
        DictationTracer.recordInstantStartArm$lambda$0(p0, p1);
        return DictationTracer.recordInstantStartArm$lambda$0(..);
    }

    public static DictationAttempt e(String p0, DictationAttempt p1) {
        DictationTracer.onCaptureUnmeasured$lambda$0(p0, p1);
        return DictationTracer.onCaptureUnmeasured$lambda$0(..);
    }

    private final void emitServiceDestroyed() {
        attempts.peek();
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_6f;
        DictationAttemptRegistry.peek(..).getTerminalBooked();
        if (if-nez(DictationAttempt.getTerminalBooked(..))) goto L_12;
      L_12:
      L_13:
        if (if-nez(0)) goto L_16;
      L_16:
        DictationTracer.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_6a;
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        0.getInstantStartArm();
        if (if-nez(DictationAttempt.getInstantStartArm(..))) goto L_3a;
        DictationTracerKt.access$getUNRESOLVED_ARM$p();
      L_3a:
        DictationMetrics.INSTANCE.emitFailure(DictationFailureReason.SERVICE_DESTROYED, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), DictationTracerKt.access$getUNRESOLVED_ARM$p(..));
        DictationFailureReason.getKey();
        0.getAttemptId();
        0.getTranscriptionId();
        0.getServerRegion();
        new JourneyContext(DictationAttempt.getAttemptId(..), DictationAttempt.getTranscriptionId(..), 0, 0, 0, DictationAttempt.getServerRegion(..), 0, 92, 0);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_TERMINAL, DictationTracer.getSessionInfo(..), "failure", DictationFailureReason.getKey(..), new JourneyContext(..), 0, 0, 0, 0, 480, 0);
      L_6a:
        attempts.bookTerminal(0);
      L_6f:
        return;
    }

    public static DictationTracer f() {
        DictationTracer.instance_delegate$lambda$0();
        return DictationTracer.instance_delegate$lambda$0(..);
    }

    private final Object finishDictationSession(SpanStatus p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new DictationTracer$finishDictationSession$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_36;
        if (if-ne(label, 1)) goto L_30;
        b.b(result);
      L_30:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_36:
        b.b(result);
        if (if-eqz(dictationTransactionId)) goto L_69;
        KotlinExtensionKt.tag("call to 'resume' before 'invoke' with coroutine");
        new StringBuilder("Sentry: finishing dictation.lifecycle transactionId=");
        new StringBuilder(..).append(dictationTransactionId);
        new StringBuilder(..).append(" status=");
        new StringBuilder(..).append(L$0);
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        L$0 = 0;
        L$1 = 0;
        label = 1;
        transactionManager.finishTransaction(dictationTransactionId, L$0, new DictationTracer$finishDictationSession$1(..));
        if (if-ne(SentryTransactionManager.finishTransaction(..), CoroutineSingletons.d)) goto L_69;
        return CoroutineSingletons.d;
      L_69:
        dictationTransactionId = 0;
        dictationTransaction = 0;
        currentBubbleOpportunityId = 0;
        currentSessionTranscriptionId = 0;
        return Unit.a;
    }

    private final void finishTransactionsNow() {
        if (if-eqz(dictationTransactionId)) goto L_b;
        transactionManager.finishTransactionNow(dictationTransactionId, SpanStatus.CANCELLED);
      L_b:
        dictationTransactionId = 0;
        dictationTransaction = 0;
        currentBubbleOpportunityId = 0;
        currentSessionTranscriptionId = 0;
        if (if-eqz(serviceTransactionId)) goto L_1f;
        transactionManager.finishTransactionNow(serviceTransactionId, SpanStatus.OK);
      L_1f:
        serviceTransactionId = 0;
        serviceTransaction = 0;
        return;
    }

    public static DictationAttempt g(String p0, AudioAfterCommit p1, DictationAttempt p2) {
        DictationTracer.recordAudioAfterCommit$lambda$0(p0, p1, p2);
        return DictationTracer.recordAudioAfterCommit$lambda$0(..);
    }

    private final String getAndroidVersion() {
        String.valueOf(Build$VERSION.SDK_INT);
        return String.valueOf(..);
    }

    private final String getDeviceManufacturer() {
        Build.MANUFACTURER.getClass();
        return Build.MANUFACTURER;
    }

    private final SessionInfo getSessionInfo() {
        if (if-eqz(sessionInfoProvider)) goto L_e;
        sessionInfoProvider.invoke();
        if (if-nez(Function0.invoke(..))) goto L_d;
      L_d:
        return Function0.invoke(..);
      L_e:
        SentryIdentityHolderKt.processSessionInfo();
        return SentryIdentityHolderKt.processSessionInfo(..);
    }

    public static DictationAttempt h(String p0, DictationAttempt p1) {
        DictationTracer.onDictationStarted$lambda$0$1$1(p0, p1);
        return DictationTracer.onDictationStarted$lambda$0$1$1(..);
    }

    public static DictationAttempt i(long p0, DictationAttempt p1) {
        DictationTracer.recordDictationStop$lambda$0(p0, v1, p1);
        return DictationTracer.recordDictationStop$lambda$0(..);
    }

    private static final DictationTracer instance_delegate$lambda$0() {
        new DictationTracer(0, 1, 0);
        return new DictationTracer(..);
    }

    private final JourneyContext journeyContext(String p0, String p1, String p2, Long p3) {
        attempts.peek();
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_1e;
        DictationAttemptRegistry.peek(..).owns(p0);
        if (if-ne(DictationAttempt.owns(..), 1)) goto L_1e;
        if (if-eqz(p3)) goto L_1f;
        DictationAttemptRegistry.peek(..).getGeneration();
        p3.longValue();
        if (if-nez(DictationAttempt.owns(..))) goto L_1e;
      L_1e:
      L_1f:
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_2b;
        DictationAttemptRegistry.peek(..).getAttemptId();
        if (if-eqz(DictationAttempt.getAttemptId(..))) goto L_2b;
        if (if-eqz(0)) goto L_2b;
      L_2b:
      L_2c:
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_38;
        DictationAttemptRegistry.peek(..).getServerRegion();
        if (if-eqz(DictationAttempt.getServerRegion(..))) goto L_38;
        if (if-eqz(0)) goto L_38;
      L_38:
      L_39:
        new JourneyContext(0, p0, p1, p2, 0, 0, 0, 80, 0);
        return new JourneyContext(..);
    }

    public static JourneyContext journeyContext$default(DictationTracer p0, String p1, String p2, String p3, Long p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p5)) goto L_15;
      L_15:
        p0.journeyContext(0, 0, 0, 0);
        return DictationTracer.journeyContext(..);
    }

    private static final DictationAttempt onCaptureTiming$lambda$0(String p0, CaptureGap p1, long p2, long p3, DictationAttempt p4) {
        p4.getClass();
        p1.getKey();
        Long.valueOf(p2, v3);
        Long.valueOf(p3, v5);
        p4.withCapture(p0, CaptureGap.getKey(..), Long.valueOf(..), Long.valueOf(..));
        return DictationAttempt.withCapture(..);
    }

    private static final DictationAttempt onCaptureUnmeasured$lambda$0(String p0, DictationAttempt p1) {
        p1.getClass();
        p1.withCapture(p0, "unmeasured", 0, 0);
        return DictationAttempt.withCapture(..);
    }

    public static Object onDictationCancelled$default(DictationTracer p0, DictationCancellationReason p1, String p2, String p3, String p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        p0.onDictationCancelled(p1, 0, p3, 0, p5);
        return DictationTracer.onDictationCancelled(..);
    }

    public static Object onDictationFailure$default(DictationTracer p0, DictationFailureReason p1, String p2, String p3, String p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        p0.onDictationFailure(p1, 0, 0, 0, p5);
        return DictationTracer.onDictationFailure(..);
    }

    public static Object onDictationRejected$default(DictationTracer p0, DictationRejectionReason p1, String p2, AttemptStamp p3, nv0 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        p0.onDictationRejected(p1, 0, 0, p4);
        return DictationTracer.onDictationRejected(..);
    }

    public static Object onDictationStarted$default(DictationTracer p0, String p1, String p2, String p3, nv0 p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        p0.onDictationStarted(p1, p2, 0, p4);
        return DictationTracer.onDictationStarted(..);
    }

    private static final DictationAttempt onDictationStarted$lambda$0$1$1(String p0, DictationAttempt p1) {
        p1.getClass();
        DictationAttempt.copy$default(p1, 0, 0L, v4, 0, 0, 0, 0, 0, 0, 1, p0, 0, 0, 0, 0);
        return DictationAttempt.copy$default(..);
    }

    public static Object onDictationSuccess$default(DictationTracer p0, int p1, String p2, String p3, Long p4, String p5, boolean p6, String p7, String p8, nv0 p9, int p10, Object p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_b;
      L_b:
        if (if-eqz(p11)) goto L_10;
      L_10:
        if (if-eqz(p10)) goto L_15;
      L_15:
        p0.onDictationSuccess(p1, p2, p3, 0, 0, 0, p7, 0, p9);
        return DictationTracer.onDictationSuccess(..);
    }

    public static Object onFocusCleared$default(DictationTracer p0, String p1, String p2, String p3, String p4, Integer p5, nv0 p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_15;
      L_15:
        p0.onFocusCleared(p1, 0, 0, 0, 0, p6);
        return DictationTracer.onFocusCleared(..);
    }

    public static Object onInsertTextError$default(DictationTracer p0, String p1, String p2, String p3, String p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz("ime_commit_text")) goto L_c;
      L_c:
        p0.onInsertTextError(p1, p2, "ime_commit_text", 0, p5);
        return DictationTracer.onInsertTextError(..);
    }

    public static Object onPasteError$default(DictationTracer p0, int p1, String p2, String p3, String p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        p0.onPasteError(p1, p2, p3, 0, p5);
        return DictationTracer.onPasteError(..);
    }

    public static Object onPostSubmissionError$default(DictationTracer p0, FinalErrorReason p1, String p2, String p3, nv0 p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        p0.onPostSubmissionError(p1, p2, 0, p4);
        return DictationTracer.onPostSubmissionError(..);
    }

    public static Object onTextFieldFocused$default(DictationTracer p0, String p1, String p2, String p3, String p4, Integer p5, nv0 p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        p0.onTextFieldFocused(p1, p2, p3, 0, 0, p6);
        return DictationTracer.onTextFieldFocused(..);
    }

    public static void onTextInsertionOutcome$default(DictationTracer p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8) {
        if (if-eqz(p7)) goto L_5;
      L_5:
        p0.onTextInsertionOutcome(p1, p2, p3, p4, p5, 0);
        return;
    }

    public static Object onTranscriptionError$default(DictationTracer p0, FinalErrorReason p1, ErrorSource p2, String p3, String p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        p0.onTranscriptionError(p1, p2, p3, 0, p5);
        return DictationTracer.onTranscriptionError(..);
    }

    private static final DictationAttempt recordAudioAfterCommit$lambda$0(String p0, AudioAfterCommit p1, DictationAttempt p2) {
        p2.getClass();
        p2.getTranscriptionId();
        Intrinsics.c(DictationAttempt.getTranscriptionId(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_2e;
        DictationAttempt.copy$default(p2, 0, 0L, v4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return DictationAttempt.copy$default(..);
      L_2e:
        return p2;
    }

    private static final DictationAttempt recordDictationStop$lambda$0(long p0, DictationAttempt p1) {
        p1.getClass();
        Long.valueOf(p0, v22);
        DictationAttempt.copy$default(p1, 0, 0L, v4, 0, 0, 0, Long.valueOf(..), 0, 0, 0, 0, 0, 0, 0, 0);
        return DictationAttempt.copy$default(..);
    }

    private static final DictationAttempt recordFailureCause$lambda$0(DictationFailureReason p0, DictationAttempt p1) {
        p1.getClass();
        DictationAttempt.copy$default(p1, 0, 0L, v4, 0, 0, 0, 0, p0, 0, 0, 0, 0, 0, 0, 0);
        return DictationAttempt.copy$default(..);
    }

    private static final DictationAttempt recordInstantStartArm$lambda$0(String p0, DictationAttempt p1) {
        p1.getClass();
        DictationAttempt.copy$default(p1, 0, 0L, v4, 0, 0, 0, 0, 0, 0, 0, 0, 0, p0, 0, 0);
        return DictationAttempt.copy$default(..);
    }

    private static final DictationAttempt recordServerRegion$lambda$0(String p0, DictationAttempt p1) {
        p1.getClass();
        DictationAttempt.copy$default(p1, 0, 0L, v4, 0, p0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return DictationAttempt.copy$default(..);
    }

    private final Object safeTrace(String p0, Function1 p1, nv0 p2) {
        p1.invoke(p2);
        KotlinExtensionKt.tag(this);
        p1.getMessage();
        sx2.p("Tracing error in ", p0, ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), p1);
      L_18:
        return Unit.a;
        throw Unit.a;
    }

    public final String attemptServerRegion() {
        attempts.peek();
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_d;
        DictationAttemptRegistry.peek(..).getServerRegion();
        return DictationAttempt.getServerRegion(..);
      L_d:
        return 0;
    }

    public final AttemptStamp beginAttempt(boolean p0, Long p1) {
        TelemetryGateSnapshot.Companion.of(telemetryGate);
        KotlinExtensionKt.tag(this);
        Throwable.getMessage();
        db0.x("telemetry gate read failed, defaulting to disabled: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), TelemetryGateSnapshot$Companion.of(..));
        TelemetryGateSnapshot.Companion.getDISABLED();
      L_1f:
        attempts.begin(TelemetryGateSnapshot$Companion.getDISABLED(..), p0, p1);
        DictationAttemptRegistry.begin(..).getSuperseded();
        if (if-eqz(DictationAttemptRegistry$Transition.getSuperseded(..))) goto L_99;
        DictationAttempt.isUnendedSession();
        if (if-eqz(DictationAttempt.isUnendedSession(..))) goto L_36;
      L_36:
      L_37:
        if (if-eqz(0)) goto L_99;
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        0.getInstantStartArm();
        if (if-nez(DictationAttempt.getInstantStartArm(..))) goto L_57;
        DictationTracerKt.access$getUNRESOLVED_ARM$p();
      L_57:
      L_5b:
        DictationMetrics.INSTANCE.emitFailure(DictationFailureReason.SESSION_UNENDED, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), DictationTracerKt.access$getUNRESOLVED_ARM$p(..));
        DictationFailureReason.getKey();
        0.getAttemptId();
        0.getTranscriptionId();
        0.getServerRegion();
        new JourneyContext(DictationAttempt.getAttemptId(..), DictationAttempt.getTranscriptionId(..), 0, 0, 0, DictationAttempt.getServerRegion(..), 0, 92, 0);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_TERMINAL, DictationTracer.getSessionInfo(..), "failure", DictationFailureReason.getKey(..), new JourneyContext(..), 0, 0, 0, 0, 480, 0);
      L_8c:
        KotlinExtensionKt.tag(this);
        0.getMessage();
        db0.x("session_unended emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), 0);
      L_99:
        DictationAttemptRegistry.begin(..).getStarted();
        DictationAttempt.getGeneration();
        DictationAttemptRegistry.begin(..).getStarted();
        DictationAttempt.getAttemptId();
        new AttemptStamp(DictationAttempt.getGeneration(..), "session_unended emit failed: ", DictationAttempt.getAttemptId(..));
        return new AttemptStamp(..);
    }

    public final Object bookTerminalIfNone(String p0, nv0 p1) {
        attempts.hasUnbookedAttempt(p0);
        if (if-eqz(DictationAttemptRegistry.hasUnbookedAttempt(..))) goto L_1e;
        DictationTracer.onDictationFailure$default(this, DictationFailureReason.TERMINAL_MISSING, p0, 0, 0, p1, 12, 0);
        if (if-ne(DictationTracer.onDictationFailure$default(..), CoroutineSingletons.d)) goto L_1b;
        return DictationTracer.onDictationFailure$default(..);
      L_1b:
        return Unit.a;
      L_1e:
        return Unit.a;
    }

    public final DictationFailureReason consumeFailureCause() {
        attempts.consumePendingFailureReason();
        return DictationAttemptRegistry.consumePendingFailureReason(..);
    }

    public final Long consumeStopStamp() {
        attempts.consumeStopStamp();
        return DictationAttemptRegistry.consumeStopStamp(..);
    }

    public final void detachHost() {
        sessionInfoProvider = 0;
        TelemetryGate.Companion.getDENY_ALL();
        telemetryGate = TelemetryGate$Companion.getDENY_ALL(..);
        return;
    }

    public final Function0 getSessionInfoProvider() {
        return sessionInfoProvider;
    }

    public final TelemetryGate getTelemetryGate$app() {
        return telemetryGate;
    }

    public final boolean journeyEnabled$app() {
        attempts.peek();
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_13;
        DictationAttemptRegistry.peek(..).getGate();
        if (if-eqz(DictationAttempt.getGate(..))) goto L_13;
        DictationAttempt.getGate(..).getEnabled();
        return TelemetryGateSnapshot.getEnabled(..);
      L_13:
        telemetryGate.journeyEnabled();
        return TelemetryGate.journeyEnabled(..);
    }

    public final void markAttemptConcluded(long p0) {
        attempts.markConcluded(p0, v2);
        return;
    }

    public final Object onAudioAfterCommit$app(AudioAfterCommit p0, String p1, String p2, boolean p3, String p4, nv0 p5) {
        p0.warns(p4);
        if (if-eqz(AudioAfterCommit.warns(..))) goto L_42;
        if (if-nez(p3)) goto L_d;
      L_d:
        DictationTracer.getSessionInfo();
        DictationTracer.journeyContext$default(this, p2, 0, 0, 0, 14, 0);
        p0.journeyExtra(p1, p4);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.AUDIO_AFTER_COMMIT, DictationTracer.getSessionInfo(..), 0, 0, DictationTracer.journeyContext$default(..), 0, 0, 0, AudioAfterCommit.journeyExtra(..), 236, 0);
        KotlinExtensionKt.tag(this);
        p0.getMessage();
        db0.x("Tracing error in onAudioAfterCommit: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), p0);
      L_42:
        return Unit.a;
        throw p0;
    }

    public final Object onAudioIntegrity(int p0, long p1, long p2, String p3, String p4, nv0 p5) {
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitAudioTailDroppedBytes(p0, p3, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitAudioUnsentBytes(p2, p3, p3, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        if (if-lez(p0)) goto L_5d;
        if (if-gez(p0)) goto L_36;
      L_36:
      L_37:
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitAudioSentRatio(p2, p3, p3, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p4);
        KotlinExtensionKt.tag(this);
        DictationTracer.getSessionInfo(..).getMessage();
        db0.x("Tracing error in onAudioIntegrity: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationTracer.getSessionInfo(..));
      L_5d:
        return Unit.a;
        throw DictationTracer.getSessionInfo(..);
    }

    public final Object onAudioSilenceDetected(nv0 p0) {
        DictationTracer.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_1a;
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitAudioSilenceDetected(DictationTracer.getDeviceManufacturer(..), SessionInfo.isInternalUser(..));
      L_1a:
        DictationTracer.addBreadcrumb$default(this, DictationLifecycleEvent.AUDIO_SILENCE_DETECTED, 0, 2, 0);
      L_22:
        KotlinExtensionKt.tag(this);
        Throwable.getMessage();
        db0.x("Tracing error in onAudioSilenceDetected: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationLifecycleEvent.AUDIO_SILENCE_DETECTED);
      L_2f:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onBubbleVisibilityOutcome(String p0, String p1, String p2, String p3, nv0 p4) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new DictationTracer$onBubbleVisibilityOutcome$1(this, p4);
      L_18:
        if (if-eqz(label)) goto L_5d;
        if (if-ne(label, 1)) goto L_57;
        b.b(result);
      L_57:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_5d:
        b.b(result);
        DictationTracer.Companion.buildBubbleOutcomeAttributes$app(L$9, L$8, L$7, L$5);
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = "call to 'resume' before 'invoke' with coroutine";
        L$5 = "onBubbleVisibilityOutcome";
        L$6 = 0;
        L$7 = DictationLifecycleEvent.BUBBLE_VISIBILITY_OUTCOME;
        L$8 = DictationTracer$Companion.buildBubbleOutcomeAttributes$app(..);
        L$9 = mutex;
        L$10 = 0;
        label = 1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), L$4)) goto L_8b;
        return L$4;
      L_8b:
      L_8e:
        if (if-eqz(dictationTransaction)) goto L_c5;
        DictationLifecycleEvent.getSpanOperation();
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Bubble visibility outcome");
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_a4:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c0;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_c0:
        f1.y(..).o(SpanStatus.OK);
      L_c5:
        mutex.p(0);
        new f();
        DictationLifecycleEvent.getSpanOperation();
        v = DictationLifecycleEvent.getSpanOperation(..);
        B = "bubble.visibility";
        M = SentryLevel.INFO;
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_e3:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_101;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).toString();
        new f(..).d(Object.toString(..), Map$Entry.getKey(..));
      L_101:
        y3.a(new f(..));
      L_105:
        Set.iterator(..).p(0);
        throw new f(..);
      L_10d:
        KotlinExtensionKt.tag(new f(..));
        Set.iterator(..).getMessage();
        sx2.p("Tracing error in ", SpanStatus.OK, ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), Set.iterator(..));
      L_120:
        return Unit.a;
        throw Unit.a;
    }

    public final void onCaptureTiming(long p0, long p1, String p2) {
        CaptureGap.Companion.classify(p0, v5, p1, v7);
        new c40(1);
        v = p2;
        w = CaptureGap$Companion.classify(..);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        attempts.update(new c40(..));
        return;
    }

    public final void onCaptureUnmeasured(String p0) {
        new b10(11);
        e = p0;
        VarHandle.storeStoreFence();
        attempts.update(new b10(..));
        return;
    }

    public final Object onContextCaptureDropped(String p0, nv0 p1) {
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitContextCaptureDropped(DictationTracer.getDeviceManufacturer(..), p0, SessionInfo.isInternalUser(..));
        KotlinExtensionKt.tag(this);
        p0.getMessage();
        db0.x("Tracing error in onContextCaptureDropped: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), p0);
      L_20:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationAttempted(AttemptStamp p0, nv0 p1) {
        DictationTracer.getSessionInfo();
        DictationTracer.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_5e;
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getAndroidVersion();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitAttempted(DictationTracer.getDeviceManufacturer(..), DictationTracer.getAndroidVersion(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        p0.getGeneration();
        new Long(AttemptStamp.getGeneration(..), SessionInfo.getAppVersion(..));
        DictationTracer.journeyContext$default(this, 0, 0, 0, new Long(..), 7, 0);
        p0.getAttemptId();
        JourneyContext.copy$default(DictationTracer.journeyContext$default(..), AttemptStamp.getAttemptId(..), 0, 0, 0, 0, 0, 0, 126, 0);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_ATTEMPTED, DictationTracer.getSessionInfo(..), 0, 0, JourneyContext.copy$default(..), 0, 0, 0, 0, 492, 0);
      L_5e:
        DictationTracer.addBreadcrumb$default(this, DictationLifecycleEvent.DICTATION_ATTEMPTED, 0, 2, 0);
      L_69:
        KotlinExtensionKt.tag(this);
        Throwable.getMessage();
        db0.x("Tracing error in onDictationAttempted: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationLifecycleEvent.DICTATION_ATTEMPTED);
      L_76:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationCancelled(DictationCancellationReason p0, String p1, String p2, String p3, nv0 p4) {
        if (if-eqz(v3)) goto L_1a;
        if (if-eqz(v6)) goto L_1a;
        label = label;
      L_18:
      L_1a:
        new DictationTracer$onDictationCancelled$1(this, p4);
      L_20:
        if (if-eqz(label)) goto L_b5;
        if (if-eq(label, 1)) goto L_76;
        if (if-ne(label, 2)) goto L_70;
        b.b(result);
      L_70:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_76:
        b.b(result);
      L_b2:
      L_b5:
        b.b(L$9);
        L$4.getSessionInfo();
        attempts.bookTerminal(L$11);
        L$4.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_119;
        L$4.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitCancelled(p0, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p2);
        if (if-eq(DictationAttemptRegistry.bookTerminal(..), TerminalBooking.ALREADY_BOOKED)) goto L_119;
        p0.getKey();
        DictationTracer.journeyContext$default(L$4, L$11, 0, 0, 0, 14, 0);
        L$4.captureExtra(L$11);
        DictationTracer.Companion.httpFallbackExtra$app(p3);
        c.j(DictationTracer.captureExtra(..), DictationTracer$Companion.httpFallbackExtra$app(..));
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_TERMINAL, DictationTracer.getSessionInfo(..), "cancelled", DictationCancellationReason.getKey(..), DictationTracer.journeyContext$default(..), 0, 0, 0, c.j(..), 224, 0);
      L_119:
        DictationLifecycleEvent.getSpanOperation();
        new Object();
        L$0 = p0;
        L$1 = L$11;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onDictationCancelled";
        L$6 = 0;
        L$7 = 0;
        L$8 = 0;
        L$9 = DictationLifecycleEvent.getSpanOperation(..);
        L$10 = new Object(..);
        L$11 = mutex;
        L$12 = 0;
        label = L$1;
        mutex.g("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_14b;
      L_14b:
      L_150:
        if (if-eqz(L$11)) goto L_1b8;
        L$11.equals(currentSessionTranscriptionId);
        if (if-eqz(Object.equals(..))) goto L_1b8;
        d = currentBubbleOpportunityId;
        if (if-eqz(dictationTransaction)) goto L_181;
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Dictation cancelled");
        p0.getKey();
        f1.y(..).r(DictationCancellationReason.getKey(..), "cancellation_reason");
        if (if-eqz(d)) goto L_17c;
        f1.y(..).r(d, "bubble_opportunity_id");
      L_17c:
        f1.y(..).o(SpanStatus.CANCELLED);
      L_181:
        L$0 = p0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onDictationCancelled";
        L$6 = 0;
        L$7 = 0;
        L$8 = 0;
        L$9 = DictationLifecycleEvent.getSpanOperation(..);
        L$10 = new Object(..);
        L$11 = mutex;
        L$12 = 0;
        label = 2;
        mutex.finishDictationSession(SpanStatus.CANCELLED, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(DictationTracer.finishDictationSession(..), CoroutineSingletons.d)) goto L_1a6;
      L_1a5:
        return CoroutineSingletons.d;
      L_1a6:
      L_1ab:
      L_1b0:
        mutex.p(0);
        throw p0;
      L_1b8:
      L_1b9:
        mutex.p(0);
        new f();
        v = DictationLifecycleEvent.getSpanOperation(..);
        B = "dictation.lifecycle";
        M = SentryLevel.INFO;
        p0.getKey();
        new f(..).d(DictationCancellationReason.getKey(..), "cancellation_reason");
        if (if-eqz(d)) goto L_1e0;
        new f(..).d(d, "bubble_opportunity_id");
      L_1e0:
        y3.a(new f(..));
      L_1e4:
        KotlinExtensionKt.tag(L$4);
        new f(..).getMessage();
        sx2.p("Tracing error in ", "onDictationCancelled", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), new f(..));
      L_1f7:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationFailure(DictationFailureReason p0, String p1, String p2, String p3, nv0 p4) {
        if (if-eqz(v3)) goto L_1a;
        if (if-eqz(v6)) goto L_1a;
        label = label;
      L_18:
      L_1a:
        new DictationTracer$onDictationFailure$1(this, p4);
      L_20:
        if (if-eqz(label)) goto L_c3;
        if (if-eq(label, 1)) goto L_7c;
        if (if-ne(label, 2)) goto L_76;
        b.b(result);
      L_76:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_7c:
        b.b(result);
      L_c0:
      L_c3:
        b.b(L$10);
        L$4.getSessionInfo();
        if (if-nez(p2)) goto L_e1;
        attempts.instantStartArmFor(L$13);
        if (if-nez(DictationAttemptRegistry.instantStartArmFor(..))) goto L_da;
        DictationTracerKt.access$getUNRESOLVED_ARM$p();
      L_da:
      L_e1:
      L_e3:
        attempts.bookTerminal(L$13);
        L$4.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_137;
        L$4.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitFailure(p0, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p2);
        if (if-eq(DictationAttemptRegistry.bookTerminal(..), TerminalBooking.ALREADY_BOOKED)) goto L_137;
        p0.getKey();
        DictationTracer.journeyContext$default(L$4, L$13, 0, 0, 0, 14, 0);
        L$4.captureExtra(L$13);
        DictationTracer.Companion.httpFallbackExtra$app(p3);
        c.j(DictationTracer.captureExtra(..), DictationTracer$Companion.httpFallbackExtra$app(..));
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_TERMINAL, DictationTracer.getSessionInfo(..), "failure", DictationFailureReason.getKey(..), DictationTracer.journeyContext$default(..), 0, 0, 0, c.j(..), 224, 0);
      L_137:
        DictationLifecycleEvent.getSpanOperation();
        p0.getKey();
        new Pair("failure_reason", DictationFailureReason.getKey(..));
        um3.b(new Pair(..));
        new Object();
        L$0 = 0;
        L$1 = L$13;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onDictationFailure";
        L$6 = 0;
        L$7 = 0;
        L$8 = 0;
        L$9 = 0;
        L$10 = DictationLifecycleEvent.getSpanOperation(..);
        L$11 = um3.b(..);
        L$12 = new Object(..);
        L$13 = mutex;
        L$14 = 0;
        label = L$4;
        mutex.g("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Mutex.g(..), L$1)) goto L_17b;
      L_17b:
      L_183:
        if (if-eqz(L$13)) goto L_192;
        L$13.equals(currentSessionTranscriptionId);
        if (if-eqz(Object.equals(..))) goto L_1d3;
      L_192:
        d = currentBubbleOpportunityId;
        if (if-eqz(dictationTransaction)) goto L_1d3;
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Dictation failure");
        um3.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_1a8:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1c5;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_1c5:
        if (if-eqz(d)) goto L_1ce;
        f1.y(..).r(d, "bubble_opportunity_id");
      L_1ce:
        f1.y(..).o(SpanStatus.INTERNAL_ERROR);
      L_1d3:
        if (if-eqz(L$13)) goto L_211;
        L$13.equals(currentSessionTranscriptionId);
        if (if-eqz(Object.equals(..))) goto L_211;
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onDictationFailure";
        L$6 = 0;
        L$7 = 0;
        L$8 = 0;
        L$9 = 0;
        L$10 = DictationLifecycleEvent.getSpanOperation(..);
        L$11 = um3.b(..);
        L$12 = new Object(..);
        L$13 = mutex;
        L$14 = 0;
        label = 2;
        mutex.finishDictationSession(SpanStatus.INTERNAL_ERROR, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(DictationTracer.finishDictationSession(..), L$1)) goto L_207;
      L_206:
        return L$1;
      L_207:
      L_20c:
      L_211:
        mutex.p(0);
        new f();
        v = DictationLifecycleEvent.getSpanOperation(..);
        B = "dictation.lifecycle";
        M = SentryLevel.ERROR;
        um3.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_22c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_24a;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).toString();
        new f(..).d(Object.toString(..), Map$Entry.getKey(..));
      L_24a:
        if (if-eqz(d)) goto L_253;
        new f(..).d(d, "bubble_opportunity_id");
      L_253:
        y3.a(new f(..));
      L_257:
        d.p(0);
        throw new f(..);
      L_25f:
        KotlinExtensionKt.tag(d);
        new f(..).getMessage();
        sx2.p("Tracing error in ", "onDictationFailure", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), new f(..));
      L_272:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationRejected(DictationRejectionReason p0, String p1, AttemptStamp p2, nv0 p3) {
        DictationTracer.getSessionInfo();
        DictationTracer.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_91;
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitRejected(p0, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        p0.getKey();
        if (if-eqz(p2)) goto L_3c;
        p2.getGeneration();
        new Long(AttemptStamp.getGeneration(..), DictationTracer.getDeviceManufacturer(..));
      L_36:
      L_3c:
      L_3d:
        DictationTracer.journeyContext$default(this, 0, p1, 0, 0, 5, 0);
        if (if-eqz(p2)) goto L_58;
        p2.getAttemptId();
        if (if-nez(AttemptStamp.getAttemptId(..))) goto L_52;
      L_52:
      L_58:
        attempts.peek();
        if (if-eqz(DictationAttemptRegistry.peek(..))) goto L_65;
        DictationAttemptRegistry.peek(..).getAttemptId();
      L_65:
      L_66:
        DictationTracerKt.processRepairState();
        JourneyContext.copy$default(this, 0, 0, 0, 0, 0, 0, DictationTracerKt.processRepairState(..), 62, 0);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_REJECTED, DictationTracer.getSessionInfo(..), "rejected", DictationRejectionReason.getKey(..), JourneyContext.copy$default(..), 0, 0, 0, 0, 480, 0);
      L_91:
      L_97:
        if (if-eqz(p2)) goto L_a3;
        p2.getGeneration();
        attempts.markConcluded(AttemptStamp.getGeneration(..), DictationTracer.getSessionInfo(..));
      L_a3:
        attempts.bookTerminal(0);
      L_a6:
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("rejection_reason", DictationRejectionReason.getKey(..));
        if (if-eqz(p1)) goto L_bb;
        new MapBuilder(..).put("bubble_opportunity_id", p1);
      L_bb:
        new MapBuilder(..).b();
        DictationTracer.addBreadcrumb(DictationLifecycleEvent.DICTATION_REJECTED, MapBuilder.b(..));
      L_c5:
        KotlinExtensionKt.tag(this);
        MapBuilder.b(..).getMessage();
        db0.x("Tracing error in onDictationRejected: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), MapBuilder.b(..));
      L_d2:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationStarted(String p0, String p1, String p2, nv0 p3) {
        if (if-eqz(v6)) goto L_20;
        if (if-eqz(v9)) goto L_20;
        label = label;
      L_1e:
      L_20:
        new DictationTracer$onDictationStarted$1(this, p3);
      L_26:
        if (if-eqz(label)) goto L_ed;
        if (if-eq(label, 1)) goto L_b9;
        if (if-eq(label, 2)) goto L_80;
        if (if-ne(label, 3)) goto L_7a;
        b.b(result);
      L_77:
      L_7a:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_80:
        b.b(result);
      L_b9:
        b.b(result);
      L_ed:
        b.b(L$6);
        DictationLifecycleEvent.getSpanOperation();
        new StringBuilder();
        new StringBuilder(..).append(DictationLifecycleEvent.getSpanOperation(..));
        new StringBuilder(..).append(":");
        new StringBuilder(..).append(L$9);
        new StringBuilder(..).toString();
        EventDeduplicator.shouldEmit$default(deduplicator, StringBuilder.toString(..), 0L, v17, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_2f1;
        new MapBuilder();
        if (if-eqz(L$9)) goto L_12a;
        new MapBuilder(..).put("package_name", L$9);
      L_12a:
        if (if-eqz(L$9)) goto L_131;
        new MapBuilder(..).put("transcription_id", L$9);
      L_131:
        if (if-eqz(L$7)) goto L_138;
        new MapBuilder(..).put("bubble_opportunity_id", L$7);
      L_138:
        new MapBuilder(..).b();
        currentBubbleOpportunityId = L$7;
        L$0 = L$9;
        L$1 = L$9;
        L$2 = L$7;
        L$3 = L$3;
        L$4 = "onDictationStarted";
        L$5 = 0;
        L$6 = DictationLifecycleEvent.DICTATION_STARTED;
        L$7 = mutex;
        L$8 = 0;
        L$9 = MapBuilder.b(..);
        label = L$3;
        mutex.g(p3);
        if (if-ne(Mutex.g(..), L$4)) goto L_15e;
      L_15e:
      L_165:
        L$3.getSessionInfo();
        if (if-eqz(dictationTransactionId)) goto L_1af;
        L$0 = L$9;
        L$1 = L$9;
        L$2 = L$7;
        L$3 = L$3;
        L$4 = "onDictationStarted";
        L$5 = 0;
        L$6 = DictationLifecycleEvent.DICTATION_STARTED;
        L$7 = mutex;
        L$8 = 0;
        L$9 = MapBuilder.b(..);
        L$10 = DictationTracer.getSessionInfo(..);
        L$11 = 0;
        label = 2;
        transactionManager.finishTransaction(dictationTransactionId, SpanStatus.CANCELLED, p3);
        if (if-ne(SentryTransactionManager.finishTransaction(..), L$4)) goto L_197;
      L_197:
      L_19a:
      L_19e:
      L_1a5:
      L_1af:
      L_1b7:
        L$0 = DictationTracer.getSessionInfo(..);
        L$1 = L$9;
        L$2 = L$7;
        L$3 = L$3;
        L$4 = L$3;
        L$5 = 0;
        L$6 = "onDictationStarted";
        L$7 = DictationLifecycleEvent.DICTATION_STARTED;
        L$8 = 0;
        L$9 = 0;
        L$10 = 0;
        L$11 = 0;
        label = 3;
        SentryTransactionManager.startTransaction$default(transactionManager, "dictation.lifecycle", "dictation.lifecycle", DictationTracer.getSessionInfo(..), 0, 0, p3, 16, 0);
        if (if-ne(SentryTransactionManager.startTransaction$default(..), "onDictationStarted")) goto L_1f1;
      L_1f0:
        return "onDictationStarted";
      L_1f1:
      L_1fc:
        TransactionHandle.getTransactionId();
        dictationTransactionId = TransactionHandle.getTransactionId(..);
        TransactionHandle.getSpan();
        dictationTransaction = TransactionHandle.getSpan(..);
        currentSessionTranscriptionId = L$9;
        new DictationTracer$DictationCorrelation(L$9, L$7);
        lastStartedCorrelation = new DictationTracer$DictationCorrelation(..);
        new b10(12);
        e = L$9;
        VarHandle.storeStoreFence();
        attempts.update(new b10(..));
        KotlinExtensionKt.tag(L$3);
        TransactionHandle.getTransactionId();
        new StringBuilder("Sentry: dictation.lifecycle transactionId=");
        new StringBuilder(..).append(TransactionHandle.getTransactionId(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        TransactionHandle.getSpan();
        "onDictationStarted".getSpanOperation();
        TransactionHandle.getSpan(..).y(DictationLifecycleEvent.getSpanOperation(..), "Dictation started");
        0.entrySet();
        Map.entrySet(..).iterator();
      L_251:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_270;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_270:
        f1.y(..).o(SpanStatus.OK);
        Mutex.p(0);
        L$3.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_2aa;
        L$3.getSessionInfo();
        DictationTracer.journeyContext$default(L$3, L$9, L$3, DictationTracer.getSessionInfo(..), 0, 8, 0);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_STARTED, DictationTracer.getSessionInfo(..), 0, 0, DictationTracer.journeyContext$default(..), 0, 0, 0, 0, 492, 0);
      L_2aa:
        L$3.addBreadcrumb("onDictationStarted", 0);
        KotlinExtensionKt.tag(L$3);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "Sentry: dictation.lifecycle transaction started");
      L_2b8:
      L_2c1:
      L_2d7:
        DictationJourneyLog.INSTANCE.p(Map$Entry.getValue(..));
        throw KotlinExtensionKt.tag(..);
      L_2de:
        KotlinExtensionKt.tag(DictationTracer.getSessionInfo(..));
        KotlinExtensionKt.tag(..).getMessage();
        sx2.p("Tracing error in ", L$3, ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), KotlinExtensionKt.tag(..));
      L_2f1:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationStopped(String p0, Integer p1, nv0 p2) {
        if (if-eqz(v3)) goto L_1a;
        if (if-eqz(v6)) goto L_1a;
        label = label;
      L_18:
      L_1a:
        new DictationTracer$onDictationStopped$1(this, p2);
      L_20:
        if (if-eqz(label)) goto L_63;
        if (if-ne(label, 1)) goto L_5d;
        b.b(result);
      L_5d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_63:
        b.b(result);
        DictationLifecycleEvent.getSpanOperation();
        new StringBuilder();
        new StringBuilder(..).append(DictationLifecycleEvent.getSpanOperation(..));
        new StringBuilder(..).append(":");
        new StringBuilder(..).append(L$9);
        new StringBuilder(..).toString();
        EventDeduplicator.shouldEmit$default(deduplicator, StringBuilder.toString(..), 0L, v16, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_190;
        new MapBuilder();
        if (if-eqz(L$9)) goto L_a1;
        new MapBuilder(..).put("transcription_id", L$9);
      L_a1:
        if (if-eqz(p1)) goto L_b1;
        p1.intValue();
        new Integer(Number.intValue(..));
        new MapBuilder(..).put("text_length", new Integer(..));
      L_b1:
        new MapBuilder(..).put("submit", Boolean.TRUE);
        new MapBuilder(..).b();
        L$2.getSessionInfo();
        L$2.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_118;
        L$2.getDeviceManufacturer();
        L$2.getAndroidVersion();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitStopped(DictationTracer.getDeviceManufacturer(..), DictationTracer.getAndroidVersion(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        DictationTracer.journeyContext$default(L$2, L$9, 0, 0, 0, 14, 0);
        if (if-eqz(p1)) goto L_102;
        p1.intValue();
        String.valueOf(Number.intValue(..));
        new Pair("text_length", String.valueOf(..));
        um3.b(new Pair(..));
        if (if-nez(um3.b(..))) goto L_ff;
      L_ff:
      L_102:
        c.c();
      L_107:
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_STOPPED, DictationTracer.getSessionInfo(..), 0, 0, DictationTracer.journeyContext$default(..), 0, 0, 0, um3.b(..), 236, 0);
      L_118:
        L$0 = 0;
        L$1 = 0;
        L$2 = L$2;
        L$3 = "onDictationStopped";
        L$4 = 0;
        L$5 = DictationLifecycleEvent.DICTATION_STOPPED;
        L$6 = 0;
        L$7 = mutex;
        L$8 = 0;
        L$9 = MapBuilder.b(..);
        label = 1;
        mutex.g("call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Mutex.g(..), L$1)) goto L_137;
        return L$1;
      L_137:
      L_13b:
        if (if-eqz(dictationTransaction)) goto L_172;
        DictationLifecycleEvent.getSpanOperation();
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Dictation stopped for transcription");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_151:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_16d;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_16d:
        f1.y(..).o(SpanStatus.OK);
      L_172:
        mutex.p(0);
        L$2.addBreadcrumb(DictationLifecycleEvent.DICTATION_STOPPED, MapBuilder.b(..));
      L_179:
        mutex.p(0);
        throw f1.y(..);
      L_17d:
        KotlinExtensionKt.tag(L$2);
        f1.y(..).getMessage();
        sx2.p("Tracing error in ", "onDictationStopped", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), f1.y(..));
      L_190:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onDictationSuccess(int p0, String p1, String p2, Long p3, String p4, boolean p5, String p6, String p7, nv0 p8) {
        if (if-eqz(v4)) goto L_1e;
        if (if-eqz(v7)) goto L_1e;
        label = label;
      L_1c:
      L_1e:
        new DictationTracer$onDictationSuccess$1(this, p8);
      L_24:
        if (if-eqz(label)) goto L_d2;
        if (if-eq(label, 1)) goto L_83;
        if (if-ne(label, 2)) goto L_7d;
        b.b(result);
      L_7d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_83:
        b.b(result);
      L_cf:
      L_d2:
        b.b(result);
        new MapBuilder();
        new Integer(I$0);
        new MapBuilder(..).put(L$6, new Integer(..));
        new MapBuilder(..).put("transcription_status", p2);
        new MapBuilder(..).put("insert_status", "success");
        if (if-eqz(L$12)) goto L_fd;
        new MapBuilder(..).put("transcription_id", L$12);
      L_fd:
        new MapBuilder(..).b();
        L$6.getSessionInfo();
        attempts.bookTerminal(L$12);
        L$6.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_1c5;
        L$6.getDeviceManufacturer();
        L$6.getAndroidVersion();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitSuccess(DictationTracer.getDeviceManufacturer(..), DictationTracer.getAndroidVersion(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        if (if-eqz(p3)) goto L_14a;
        p3.longValue();
        L$6.getDeviceManufacturer();
        if (if-nez(p4)) goto L_137;
      L_137:
      L_139:
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitLatency(Long.longValue(..), v21, DictationTracer.getDeviceManufacturer(..), p4, SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p5, p6);
      L_14a:
        if (if-eq(DictationAttemptRegistry.bookTerminal(..), TerminalBooking.ALREADY_BOOKED)) goto L_1c5;
        DictationTracer.journeyContext$default(L$6, L$12, 0, 0, 0, 14, 0);
        if (if-eqz(p4)) goto L_17a;
        JourneyContext.copy$default(DictationTracer.journeyContext$default(..), 0, 0, 0, 0, 0, p4, 0, 95, 0);
      L_17a:
      L_17e:
      L_181:
        String.valueOf(p5);
        new Pair("is_fallback", String.valueOf(..));
        String.valueOf(I$0);
        new Pair(L$6, String.valueOf(..));
        c.f(Pair.<init>(..));
        L$6.captureExtra(L$12);
        c.j(c.f(..), DictationTracer.captureExtra(..));
        DictationTracer.Companion.httpFallbackExtra$app(p7);
        c.j(c.j(..), DictationTracer$Companion.httpFallbackExtra$app(..));
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_TERMINAL, DictationTracer.getSessionInfo(..), "success", 0, JourneyContext.copy$default(..), p3, 0, 0, c.j(..), 200, 0);
      L_1c5:
      L_1c7:
        new Object();
        L$0 = L$12;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        L$5 = 0;
        L$6 = L$6;
        L$7 = "onDictationSuccess";
        L$8 = 0;
        L$9 = 0;
        L$10 = 0;
        L$11 = new Object(..);
        L$12 = mutex;
        L$13 = c.j(..);
        L$14 = 0;
        I$0 = I$0;
        Z$0 = p5;
        label = 1;
        mutex.g(p8);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_1fe;
      L_1fe:
      L_205:
        if (if-eqz(L$12)) goto L_28b;
        L$12.equals(currentSessionTranscriptionId);
        if (if-eqz(Object.equals(..))) goto L_28b;
        d = currentBubbleOpportunityId;
        if (if-eqz(dictationTransaction)) goto L_252;
        dictationTransaction.y("dictation.completed", "Dictation completed successfully");
        c.j(..).entrySet();
        Map.entrySet(..).iterator();
      L_225:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_244;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_244:
        if (if-eqz(d)) goto L_24d;
        f1.y(..).r(d, "bubble_opportunity_id");
      L_24d:
        f1.y(..).o(SpanStatus.OK);
      L_252:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        L$5 = 0;
        L$6 = L$6;
        L$7 = "onDictationSuccess";
        L$8 = 0;
        L$9 = 0;
        L$10 = 0;
        L$11 = new Object(..);
        L$12 = mutex;
        L$13 = "onDictationSuccess";
        L$14 = 0;
        I$0 = I$0;
        Z$0 = p5;
        label = 2;
        mutex.finishDictationSession(SpanStatus.OK, p8);
        if (if-ne(DictationTracer.finishDictationSession(..), CoroutineSingletons.d)) goto L_281;
      L_280:
        return CoroutineSingletons.d;
      L_281:
      L_286:
      L_28b:
      L_28d:
        mutex.p(0);
        throw "onDictationSuccess";
      L_295:
        mutex.p(0);
        new f();
        v = "dictation.completed";
        B = "dictation.lifecycle";
        M = SentryLevel.INFO;
        "onDictationSuccess".entrySet();
        Map.entrySet(..).iterator();
      L_2af:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2cd;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).toString();
        new f(..).d(Object.toString(..), Map$Entry.getKey(..));
      L_2cd:
        if (if-eqz(d)) goto L_2d6;
        new f(..).d(d, "bubble_opportunity_id");
      L_2d6:
        y3.a(new f(..));
      L_2e0:
        KotlinExtensionKt.tag(d);
        new f(..).getMessage();
        sx2.p("Tracing error in ", "onDictationSuccess", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), new f(..));
      L_2f3:
        return Unit.a;
      L_2f6:
        throw Unit.a;
    }

    public final Object onEarlyMicDiscarded(String p0, String p1, nv0 p2) {
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitEarlyMicDiscarded(p0, p1, DictationTracer.getDeviceManufacturer(..), SessionInfo.isInternalUser(..));
        KotlinExtensionKt.tag(this);
        p0.getMessage();
        db0.x("Tracing error in onEarlyMicDiscarded: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), p0);
      L_20:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onFocusCleared(String p0, String p1, String p2, String p3, Integer p4, nv0 p5) {
        if (if-eqz(v6)) goto L_1f;
        if (if-eqz(v9)) goto L_1f;
        label = label;
      L_1f:
        new DictationTracer$onFocusCleared$1(this, p5);
      L_24:
        if (if-eqz(label)) goto L_73;
        if (if-ne(label, 1)) goto L_6d;
        b.b(result);
      L_6d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_73:
        b.b(result);
        DictationLifecycleEvent.getSpanOperation();
        new StringBuilder();
        new StringBuilder(..).append(DictationLifecycleEvent.getSpanOperation(..));
        new StringBuilder(..).append(":");
        new StringBuilder(..).append("call to 'resume' before 'invoke' with coroutine");
        new StringBuilder(..).toString();
        EventDeduplicator.shouldEmit$default(deduplicator, StringBuilder.toString(..), 0L, v16, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_155;
        new MapBuilder();
        new MapBuilder(..).put("confidence", "call to 'resume' before 'invoke' with coroutine");
        if (if-eqz(L$10)) goto L_b6;
        new MapBuilder(..).put("package_name", L$10);
      L_b6:
        if (if-eqz(L$8)) goto L_bd;
        new MapBuilder(..).put("view_class", L$8);
      L_bd:
        if (if-eqz("onFocusCleared")) goto L_c4;
        new MapBuilder(..).put("keyboard_state", "onFocusCleared");
      L_c4:
        if (if-eqz(p4)) goto L_d4;
        p4.intValue();
        new Integer(Number.intValue(..));
        new MapBuilder(..).put("accessibility_event_type", new Integer(..));
      L_d4:
        new MapBuilder(..).b();
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        L$5 = L$5;
        L$6 = "onFocusCleared";
        L$7 = 0;
        L$8 = DictationLifecycleEvent.FOCUS_CLEARED;
        L$9 = 0;
        L$10 = mutex;
        L$11 = 0;
        L$12 = MapBuilder.b(..);
        label = 1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), L$5)) goto L_fd;
        return L$5;
      L_fd:
      L_100:
        if (if-eqz(serviceTransaction)) goto L_137;
        DictationLifecycleEvent.getSpanOperation();
        serviceTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Focus cleared");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_116:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_132;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_132:
        f1.y(..).o(SpanStatus.OK);
      L_137:
        mutex.p(0);
        L$5.addBreadcrumb(DictationLifecycleEvent.FOCUS_CLEARED, MapBuilder.b(..));
      L_13e:
        mutex.p(0);
        throw MapBuilder.b(..);
      L_142:
        KotlinExtensionKt.tag(L$5);
        MapBuilder.b(..).getMessage();
        sx2.p("Tracing error in ", "onFocusCleared", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), MapBuilder.b(..));
      L_155:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onGestureSuppressed(DictationGestureSuppressionReason p0, nv0 p1) {
        DictationTracer.getSessionInfo();
        telemetryGate.journeyEnabled();
        if (if-eqz(TelemetryGate.journeyEnabled(..))) goto L_20;
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitGestureSuppressed(p0, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
      L_20:
        new f();
        v = "dictation.gesture_suppressed";
        B = "dictation.lifecycle";
        M = SentryLevel.INFO;
        p0.getKey();
        new f(..).d(DictationGestureSuppressionReason.getKey(..), "suppression_reason");
        y3.a(new f(..));
      L_3e:
        KotlinExtensionKt.tag(this);
        Throwable.getMessage();
        db0.x("Tracing error in onGestureSuppressed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationGestureSuppressionReason.getKey(..));
      L_4b:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onHeadSilence(long p0, String p1, String p2, nv0 p3) {
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitHeadSilenceMs(p0, v2, p1, DictationTracer.getDeviceManufacturer(..), SessionInfo.isInternalUser(..), p2);
        KotlinExtensionKt.tag(this);
        DictationMetrics.INSTANCE.getMessage();
        db0.x("Tracing error in onHeadSilence: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationMetrics.INSTANCE);
      L_24:
        return Unit.a;
        throw DictationMetrics.INSTANCE;
    }

    public final void onHostDestroyedSync() {
        DictationTracer.emitServiceDestroyed();
        DictationTracer.finishTransactionsNow();
        return;
    }

    public final Object onHttpFallbackOutcome(String p0, String p1, nv0 p2) {
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitHttpFallbackOutcome(p0, p1, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..));
        KotlinExtensionKt.tag(this);
        DictationMetrics.INSTANCE.getMessage();
        db0.x("Tracing error in onHttpFallbackOutcome: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationMetrics.INSTANCE);
      L_27:
        return Unit.a;
        throw DictationMetrics.INSTANCE;
    }

    public final Object onInsertTextError(String p0, String p1, String p2, String p3, nv0 p4) {
        if (if-eqz(v5)) goto L_1d;
        if (if-eqz(v8)) goto L_1d;
        label = label;
      L_1d:
        new DictationTracer$onInsertTextError$1(this, p4);
      L_22:
        if (if-eqz(label)) goto L_69;
        if (if-ne(label, 1)) goto L_63;
        b.b(result);
      L_63:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_69:
        b.b(result);
        DictationLifecycleEvent.getSpanOperation();
        new StringBuilder();
        new StringBuilder(..).append(DictationLifecycleEvent.getSpanOperation(..));
        new StringBuilder(..).append(":");
        new StringBuilder(..).append("call to 'resume' before 'invoke' with coroutine");
        new StringBuilder(..).toString();
        EventDeduplicator.shouldEmit$default(deduplicator, StringBuilder.toString(..), 0L, v13, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_13c;
        new MapBuilder();
        new MapBuilder(..).put("failure_reason", "call to 'resume' before 'invoke' with coroutine");
        new MapBuilder(..).put("insert_method", p2);
        if (if-eqz(L$8)) goto L_b1;
        new MapBuilder(..).put("package_name", L$8);
      L_b1:
        if (if-eqz(L$7)) goto L_b8;
        new MapBuilder(..).put("transcription_id", L$7);
      L_b8:
        new MapBuilder(..).put("insert_status", "error");
        new MapBuilder(..).b();
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onInsertTextError";
        L$6 = 0;
        L$7 = DictationLifecycleEvent.INSERT_TEXT_ERROR;
        L$8 = mutex;
        L$9 = 0;
        L$10 = MapBuilder.b(..);
        label = L$1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), "onInsertTextError")) goto L_e4;
        return "onInsertTextError";
      L_e4:
      L_e7:
        if (if-eqz(dictationTransaction)) goto L_11e;
        DictationLifecycleEvent.getSpanOperation();
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Text insertion error");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_fd:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_119;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_119:
        f1.y(..).o(SpanStatus.INTERNAL_ERROR);
      L_11e:
        mutex.p(0);
        L$4.addBreadcrumb(DictationLifecycleEvent.INSERT_TEXT_ERROR, MapBuilder.b(..));
      L_125:
        mutex.p(0);
        throw MapBuilder.b(..);
      L_129:
        KotlinExtensionKt.tag(L$4);
        MapBuilder.b(..).getMessage();
        sx2.p("Tracing error in ", "onInsertTextError", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), MapBuilder.b(..));
      L_13c:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onMicAcquisitionOutcome(boolean p0, boolean p1, Long p2, String p3, nv0 p4) {
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationTracer.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_2c;
        if (if-eqz(p0)) goto L_2e;
        DictationTracer.getDeviceManufacturer();
        DictationMetrics.INSTANCE.emitMicAcquisitionSuccess(DictationTracer.getDeviceManufacturer(..), p1, SessionInfo.isInternalUser(..), p3);
        if (if-eqz(p2)) goto L_2c;
        p2.longValue();
        DictationTracer.getDeviceManufacturer();
        DictationMetrics.INSTANCE.emitMicAcquisitionLatency(Long.longValue(..), v2, DictationTracer.getDeviceManufacturer(..), p1, SessionInfo.isInternalUser(..), p3);
      L_2c:
      L_2e:
        DictationTracer.getDeviceManufacturer();
        DictationMetrics.INSTANCE.emitMicAcquisitionFailure(DictationTracer.getDeviceManufacturer(..), p1, SessionInfo.isInternalUser(..), p3);
      L_39:
        new MapBuilder();
        Boolean.valueOf(DictationMetrics.INSTANCE);
        new MapBuilder(..).put("success", Boolean.valueOf(..));
        Boolean.valueOf(p1);
        new MapBuilder(..).put("is_bluetooth", Boolean.valueOf(..));
        new MapBuilder(..).b();
        DictationTracer.addBreadcrumb(DictationLifecycleEvent.MIC_ACQUISITION, MapBuilder.b(..));
      L_5a:
        KotlinExtensionKt.tag(this);
        MapBuilder.b(..).getMessage();
        db0.x("Tracing error in onMicAcquisitionOutcome: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), MapBuilder.b(..));
      L_67:
        return Unit.a;
        throw DictationMetrics.INSTANCE;
    }

    public final Object onPasteError(int p0, String p1, String p2, String p3, nv0 p4) {
        if (if-eqz(v5)) goto L_1e;
        if (if-eqz(v8)) goto L_1e;
        label = label;
      L_1c:
      L_1e:
        new DictationTracer$onPasteError$1(this, p4);
      L_24:
        if (if-eqz(label)) goto L_b1;
        if (if-eq(label, 1)) goto L_72;
        if (if-ne(label, 2)) goto L_6c;
        b.b(result);
      L_6c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_72:
        b.b(result);
      L_ae:
      L_b1:
        b.b(result);
        new MapBuilder();
        new Integer(I$0);
        new MapBuilder(..).put("text_length", new Integer(..));
        if (if-eqz(L$6)) goto L_d3;
        new MapBuilder(..).put("package_name", L$6);
      L_d3:
        new MapBuilder(..).put("insert_status", "clipboard_fallback");
        new MapBuilder(..).b();
        L$3.getSessionInfo();
        attempts.bookTerminal(L$9);
        L$3.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_143;
        L$3.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        attempts.instantStartArmFor(L$9);
        if (if-nez(DictationAttemptRegistry.instantStartArmFor(..))) goto L_10a;
        DictationTracerKt.access$getUNRESOLVED_ARM$p();
      L_10a:
        DictationMetrics.INSTANCE.emitFailure(DictationFailureReason.INSERTION_ERROR, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), DictationTracerKt.access$getUNRESOLVED_ARM$p(..));
        if (if-eq(DictationAttemptRegistry.bookTerminal(..), TerminalBooking.ALREADY_BOOKED)) goto L_143;
        DictationFailureReason.getKey();
        DictationTracer.journeyContext$default(L$3, L$9, 0, L$6, 0, 10, 0);
        L$3.captureExtra(L$9);
        DictationTracer.Companion.httpFallbackExtra$app(p3);
        c.j(DictationTracer.captureExtra(..), DictationTracer$Companion.httpFallbackExtra$app(..));
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.DICTATION_TERMINAL, DictationTracer.getSessionInfo(..), "failure", DictationFailureReason.getKey(..), DictationTracer.journeyContext$default(..), 0, 0, 0, c.j(..), 224, 0);
      L_143:
        L$0 = 0;
        L$1 = L$9;
        L$2 = 0;
        L$3 = L$3;
        L$4 = "onPasteError";
        L$5 = 0;
        L$6 = DictationLifecycleEvent.PASTE_ERROR;
        L$7 = 0;
        L$8 = 0;
        L$9 = mutex;
        L$10 = 0;
        L$11 = MapBuilder.b(..);
        I$0 = I$0;
        label = L$1;
        mutex.g(p4);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_169;
      L_169:
      L_16e:
        if (if-eqz(L$9)) goto L_1d8;
        L$9.equals(currentSessionTranscriptionId);
        if (if-eqz(Object.equals(..))) goto L_1d8;
        if (if-eqz(dictationTransaction)) goto L_1af;
        DictationLifecycleEvent.PASTE_ERROR.getSpanOperation();
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Clipboard paste fallback");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_18e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1aa;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_1aa:
        f1.y(..).o(SpanStatus.INTERNAL_ERROR);
      L_1af:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = L$3;
        L$4 = "onPasteError";
        L$5 = 0;
        L$6 = DictationLifecycleEvent.PASTE_ERROR;
        L$7 = 0;
        L$8 = 0;
        L$9 = mutex;
        L$10 = 0;
        L$11 = MapBuilder.b(..);
        I$0 = I$0;
        label = 2;
        L$3.finishDictationSession(SpanStatus.INTERNAL_ERROR, p4);
        if (if-ne(DictationTracer.finishDictationSession(..), CoroutineSingletons.d)) goto L_1d4;
      L_1d3:
        return CoroutineSingletons.d;
      L_1d4:
      L_1d6:
      L_1d8:
      L_1da:
        mutex.p(0);
        throw MapBuilder.b(..);
      L_1e2:
        mutex.p(0);
        L$3.addBreadcrumb(DictationLifecycleEvent.PASTE_ERROR, MapBuilder.b(..));
      L_1e9:
        KotlinExtensionKt.tag(L$3);
        MapBuilder.b(..).getMessage();
        sx2.p("Tracing error in ", "onPasteError", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), MapBuilder.b(..));
      L_1fc:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onPostSubmissionError(FinalErrorReason p0, String p1, String p2, nv0 p3) {
        if (if-eqz(v4)) goto L_1b;
        if (if-eqz(v7)) goto L_1b;
        label = label;
      L_1b:
        new DictationTracer$onPostSubmissionError$1(this, p3);
      L_20:
        if (if-eqz(label)) goto L_97;
        if (if-eq(label, 1)) goto L_66;
        if (if-ne(label, 2)) goto L_60;
        b.b(result);
      L_60:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_66:
        b.b(result);
      L_94:
      L_97:
        b.b(L$4);
        DictationLifecycleEvent.getSpanOperation();
        EventDeduplicator.shouldEmit$default(deduplicator, DictationLifecycleEvent.getSpanOperation(..), 0L, v13, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_17a;
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("error_reason", FinalErrorReason.getKey(..));
        if (if-eqz(L$9)) goto L_c8;
        new MapBuilder(..).put("error_message", L$9);
      L_c8:
        if (if-eqz(L$7)) goto L_cf;
        new MapBuilder(..).put("transcription_id", L$7);
      L_cf:
        new MapBuilder(..).put("transcription_status", "error");
        new MapBuilder(..).b();
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = L$3;
        L$4 = "onPostSubmissionError";
        L$5 = 0;
        L$6 = DictationLifecycleEvent.POST_SUBMISSION_ERROR;
        L$7 = mutex;
        L$8 = 0;
        L$9 = MapBuilder.b(..);
        label = "onPostSubmissionError";
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), L$6)) goto L_f9;
      L_f9:
      L_fa:
        if (if-eqz(dictationTransaction)) goto L_132;
        DictationLifecycleEvent.getSpanOperation();
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Post-submission error");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_110:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_12d;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_12d:
        f1.y(..).o(SpanStatus.INTERNAL_ERROR);
      L_132:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = L$3;
        L$4 = "onPostSubmissionError";
        L$5 = 0;
        L$6 = "onPostSubmissionError";
        L$7 = mutex;
        L$8 = 0;
        L$9 = MapBuilder.b(..);
        label = L$3;
        L$3.finishDictationSession(SpanStatus.INTERNAL_ERROR, L$0);
        if (if-ne(DictationTracer.finishDictationSession(..), L$6)) goto L_151;
      L_150:
        return L$6;
      L_151:
      L_154:
        mutex.p(0);
        L$3.addBreadcrumb("onPostSubmissionError", MapBuilder.b(..));
      L_15f:
        mutex.p(0);
        throw MapBuilder.b(..);
      L_167:
        KotlinExtensionKt.tag(L$3);
        MapBuilder.b(..).getMessage();
        sx2.p("Tracing error in ", "onPostSubmissionError", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), MapBuilder.b(..));
      L_17a:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onServerStatus(String p0, String p1, String p2, nv0 p3) {
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitServerStatus(p0, p1, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p2);
        KotlinExtensionKt.tag(this);
        DictationMetrics.INSTANCE.getMessage();
        db0.x("Tracing error in onServerStatus: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationMetrics.INSTANCE);
      L_28:
        return Unit.a;
        throw DictationMetrics.INSTANCE;
    }

    public final Object onServiceCreated(nv0 p0) {
        if (if-eqz(v3)) goto L_1a;
        if (if-eqz(v6)) goto L_1a;
        label = label;
      L_18:
      L_1a:
        new DictationTracer$onServiceCreated$1(this, p0);
      L_20:
        if (if-eqz(label)) goto L_79;
        if (if-eq(label, 1)) goto L_55;
        if (if-ne(label, 2)) goto L_4f;
        b.b(result);
      L_4f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_55:
        b.b("call to 'resume' before 'invoke' with coroutine");
      L_72:
      L_79:
        b.b(L$3);
        DictationLifecycleEvent.getSpanOperation();
        EventDeduplicator.shouldEmit$default(deduplicator, DictationLifecycleEvent.getSpanOperation(..), 0L, v18, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_152;
        L$0 = L$0;
        L$1 = "onServiceCreated";
        L$2 = 0;
        L$3 = DictationLifecycleEvent.SERVICE_CREATED;
        L$4 = mutex;
        L$5 = 0;
        label = L$0;
        mutex.g(p0);
        if (if-ne(Mutex.g(..), L$4)) goto L_a9;
      L_a9:
      L_ab:
        L$0.getSessionInfo();
        L$0 = L$0;
        L$1 = mutex;
        L$2 = 0;
        L$3 = DictationLifecycleEvent.SERVICE_CREATED;
        L$4 = deduplicator;
        L$5 = 0;
        label = 2;
        SentryTransactionManager.startTransaction$default(transactionManager, "service.lifecycle", "accessibility.service", DictationTracer.getSessionInfo(..), 0, 0, p0, 24, 0);
        if (if-ne(SentryTransactionManager.startTransaction$default(..), L$4)) goto L_d9;
      L_d8:
        return L$4;
      L_d9:
      L_e1:
        TransactionHandle.getTransactionId();
        serviceTransactionId = TransactionHandle.getTransactionId(..);
        TransactionHandle.getSpan();
        serviceTransaction = TransactionHandle.getSpan(..);
        KotlinExtensionKt.tag(L$0);
        TransactionHandle.getTransactionId();
        new StringBuilder("Sentry: service.lifecycle transactionId=");
        new StringBuilder(..).append(TransactionHandle.getTransactionId(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        TransactionHandle.getSpan();
        DictationLifecycleEvent.getSpanOperation();
        TransactionHandle.getSpan(..).y(DictationLifecycleEvent.getSpanOperation(..), "FlowService created");
        f1.y(..).o(SpanStatus.OK);
        deduplicator.p(0);
        DictationTracer.addBreadcrumb$default(L$0, DictationLifecycleEvent.SERVICE_CREATED, 0, 2, 0);
        KotlinExtensionKt.tag(L$0);
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), "Sentry: service.lifecycle transaction started");
      L_12e:
      L_13a:
        deduplicator.p(0);
        throw KotlinExtensionKt.tag(..);
      L_13f:
        KotlinExtensionKt.tag(L$0);
        KotlinExtensionKt.tag(..).getMessage();
        sx2.p("Tracing error in ", L$0, ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), KotlinExtensionKt.tag(..));
      L_152:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onServiceDestroyed(String p0, nv0 p1) {
        if (if-eqz(v3)) goto L_19;
        if (if-eqz(v6)) goto L_19;
        label = label;
      L_19:
        new DictationTracer$onServiceDestroyed$1(this, p1);
      L_1e:
        if (if-eqz(label)) goto L_bc;
        if (if-eq(label, 1)) goto L_91;
        if (if-eq(label, 2)) goto L_64;
        if (if-ne(label, 3)) goto L_5e;
        b.b(result);
      L_5e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_64:
        b.b(L$1);
      L_91:
        b.b(L$1);
      L_bc:
        b.b(L$1);
        DictationLifecycleEvent.getSpanOperation();
        EventDeduplicator.shouldEmit$default(deduplicator, DictationLifecycleEvent.getSpanOperation(..), 0L, v14, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_1eb;
        L$0.getClass();
        new Pair("destroy_reason", L$0);
        um3.b(new Pair(..));
        L$0 = L$0;
        L$1 = L$6;
        L$2 = "onServiceDestroyed";
        L$3 = 0;
        L$4 = DictationLifecycleEvent.SERVICE_DESTROYED;
        L$5 = um3.b(..);
        L$6 = mutex;
        L$7 = 0;
        label = L$4;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), L$6)) goto L_fe;
      L_fe:
      L_100:
        L$0 = L$0;
        L$1 = L$6;
        L$2 = "onServiceDestroyed";
        L$3 = 0;
        L$4 = DictationLifecycleEvent.SERVICE_DESTROYED;
        L$5 = um3.b(..);
        L$6 = mutex;
        L$7 = 0;
        label = L$4;
        L$6.finishDictationSession(SpanStatus.CANCELLED, L$0);
        if (if-ne(DictationTracer.finishDictationSession(..), L$6)) goto L_11c;
      L_11c:
      L_122:
        if (if-eqz(serviceTransaction)) goto L_15c;
        DictationLifecycleEvent.getSpanOperation();
        serviceTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "FlowService destroyed");
        um3.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_138:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_157;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_157:
        f1.y(..).o(SpanStatus.OK);
      L_15c:
        if (if-eqz(serviceTransactionId)) goto L_1a0;
        KotlinExtensionKt.tag(L$6);
        new StringBuilder();
        new StringBuilder(..).append("Sentry: finishing service.lifecycle transactionId=");
        new StringBuilder(..).append(serviceTransactionId);
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        L$0 = L$0;
        L$1 = L$6;
        L$2 = "onServiceDestroyed";
        L$3 = 0;
        L$4 = DictationLifecycleEvent.SERVICE_DESTROYED;
        L$5 = um3.b(..);
        L$6 = mutex;
        L$7 = 0;
        L$8 = 0;
        label = "onServiceDestroyed";
        transactionManager.finishTransaction(serviceTransactionId, SpanStatus.OK, L$0);
        if (if-ne(SentryTransactionManager.finishTransaction(..), mutex)) goto L_197;
      L_196:
        return mutex;
      L_197:
      L_19c:
      L_1a0:
      L_1a2:
        serviceTransactionId = 0;
        serviceTransaction = 0;
        Mutex.p(0);
        L$6.addBreadcrumb(DictationLifecycleEvent.SERVICE_DESTROYED, um3.b(..));
        KotlinExtensionKt.tag(L$6);
        new StringBuilder();
        new StringBuilder(..).append("Sentry: service.lifecycle transaction finished (reason=");
        new StringBuilder(..).append(L$0);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
      L_1d3:
        L$0.p(0);
        throw KotlinExtensionKt.tag(..);
      L_1d8:
        KotlinExtensionKt.tag(L$6);
        KotlinExtensionKt.tag(..).getMessage();
        sx2.p("Tracing error in ", "onServiceDestroyed", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), KotlinExtensionKt.tag(..));
      L_1eb:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onSignInGateEval(String p0, nv0 p1) {
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitSignInGateEval(p0, DictationTracer.getDeviceManufacturer(..), SessionInfo.isInternalUser(..));
        KotlinExtensionKt.tag(this);
        p0.getMessage();
        db0.x("Tracing error in onSignInGateEval: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), p0);
      L_20:
        return Unit.a;
        throw Unit.a;
    }

    public final Object onStreamAbandoned(String p0, String p1, String p2, nv0 p3) {
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitStreamAbandoned(p0, p1, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p2);
        KotlinExtensionKt.tag(this);
        DictationMetrics.INSTANCE.getMessage();
        db0.x("Tracing error in onStreamAbandoned: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationMetrics.INSTANCE);
      L_28:
        return Unit.a;
        throw DictationMetrics.INSTANCE;
    }

    public final Object onStreamDegraded(String p0, String p1, String p2, nv0 p3) {
        DictationTracer.getSessionInfo();
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).getAppVersion();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitStreamDegraded(p0, p1, DictationTracer.getDeviceManufacturer(..), SessionInfo.getAppVersion(..), SessionInfo.isInternalUser(..), p2);
        KotlinExtensionKt.tag(this);
        DictationMetrics.INSTANCE.getMessage();
        db0.x("Tracing error in onStreamDegraded: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationMetrics.INSTANCE);
      L_28:
        return Unit.a;
        throw DictationMetrics.INSTANCE;
    }

    public final Object onTapToMicLatency(long p0, String p1, boolean p2, String p3, nv0 p4) {
        attempts.consumeStartStamp();
        if (if-eqz(DictationAttemptRegistry.consumeStartStamp(..))) goto L_38;
        Long.longValue();
        if (if-ltz(0L)) goto L_38;
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo();
        DictationTracer.getSessionInfo(..).isInternalUser();
        DictationMetrics.INSTANCE.emitTapToMicLatency(v3, v4, DictationTracer.getDeviceManufacturer(..), p1, p2, p3, SessionInfo.isInternalUser(..));
        KotlinExtensionKt.tag(this);
        Long.longValue(..).getMessage();
        db0.x("Tracing error in onTapToMicLatency: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), Long.longValue(..));
      L_38:
        return Unit.a;
        throw Long.longValue(..);
    }

    public final Object onTextFieldFocused(String p0, String p1, String p2, String p3, Integer p4, nv0 p5) {
        if (if-eqz(v7)) goto L_21;
        if (if-eqz(v10)) goto L_21;
        label = label;
      L_21:
        new DictationTracer$onTextFieldFocused$1(this, p5);
      L_26:
        if (if-eqz(label)) goto L_75;
        if (if-ne(label, 1)) goto L_6f;
        b.b(result);
      L_6f:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_75:
        b.b(result);
        DictationLifecycleEvent.getSpanOperation();
        new StringBuilder();
        new StringBuilder(..).append(DictationLifecycleEvent.getSpanOperation(..));
        new StringBuilder(..).append(L$5);
        new StringBuilder(..).append("call to 'resume' before 'invoke' with coroutine");
        new StringBuilder(..).append(L$5);
        new StringBuilder(..).append(L$8);
        new StringBuilder(..).toString();
        EventDeduplicator.shouldEmit$default(deduplicator, StringBuilder.toString(..), 0L, v17, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_15b;
        new MapBuilder();
        if (if-eqz("call to 'resume' before 'invoke' with coroutine")) goto L_b7;
        new MapBuilder(..).put("package_name", "call to 'resume' before 'invoke' with coroutine");
      L_b7:
        if (if-eqz(L$10)) goto L_be;
        new MapBuilder(..).put("view_class", L$10);
      L_be:
        new MapBuilder(..).put("confidence", L$8);
        if (if-eqz("onTextFieldFocused")) goto L_ca;
        new MapBuilder(..).put("keyboard_state", "onTextFieldFocused");
      L_ca:
        if (if-eqz(p4)) goto L_da;
        p4.intValue();
        new Integer(Number.intValue(..));
        new MapBuilder(..).put("accessibility_event_type", new Integer(..));
      L_da:
        new MapBuilder(..).b();
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        L$5 = L$5;
        L$6 = "onTextFieldFocused";
        L$7 = 0;
        L$8 = DictationLifecycleEvent.TEXT_FIELD_FOCUSED;
        L$9 = 0;
        L$10 = mutex;
        L$11 = 0;
        L$12 = MapBuilder.b(..);
        label = 1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), L$1)) goto L_103;
        return L$1;
      L_103:
      L_106:
        if (if-eqz(serviceTransaction)) goto L_13d;
        DictationLifecycleEvent.getSpanOperation();
        serviceTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Text field focused");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_11c:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_138;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_138:
        f1.y(..).o(SpanStatus.OK);
      L_13d:
        mutex.p(0);
        L$5.addBreadcrumb(DictationLifecycleEvent.TEXT_FIELD_FOCUSED, MapBuilder.b(..));
      L_144:
        mutex.p(0);
        throw MapBuilder.b(..);
      L_148:
        KotlinExtensionKt.tag(L$5);
        MapBuilder.b(..).getMessage();
        sx2.p("Tracing error in ", "onTextFieldFocused", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), MapBuilder.b(..));
      L_15b:
        return Unit.a;
        throw Unit.a;
    }

    public final void onTextInsertionOutcome(String p0, String p1, String p2, String p3, String p4, String p5) {
        p1.getClass();
        p2.getClass();
        if (if-eqz(lastStartedCorrelation)) goto L_21;
        lastStartedCorrelation.getTranscriptionId();
      L_21:
      L_22:
        if (if-eqz(lastStartedCorrelation)) goto L_28;
        lastStartedCorrelation.getBubbleOpportunityId();
      L_28:
        DictationTracer.Companion.resolveCorrelatedBubbleId$app(p0, 0, DictationTracer$DictationCorrelation.getBubbleOpportunityId(..));
        DictationTracer.getSessionInfo();
        DictationTracer.journeyEnabled$app();
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_43;
        DictationTracer.getDeviceManufacturer();
        DictationTracer.getSessionInfo(..).isInternalUser();
        TextInsertionMetrics.INSTANCE.emitOutcome(p1, p2, DictationTracer.getDeviceManufacturer(..), SessionInfo.isInternalUser(..));
      L_43:
        new MapBuilder();
        new MapBuilder(..).put("experiment_variant", p2);
        if (if-eqz(p5)) goto L_57;
        new MapBuilder(..).put("bridge_reason", p5);
      L_57:
        if (if-eqz(p3)) goto L_5e;
        new MapBuilder(..).put("detected_language", p3);
      L_5e:
        new MapBuilder(..).b();
        p1.equals("success");
        if (if-eqz(Object.equals(..))) goto L_6d;
      L_6d:
      L_6f:
        new f();
        v = "text_insertion.outcome";
        B = "text_insertion";
        M = SentryLevel.WARNING;
        MapBuilder.b(..).entrySet();
        MapBuilder.entrySet(..).iterator();
      L_88:
        dm3.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a4;
        dm3.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new f(..).d(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_a4:
        if (if-eqz(p0)) goto L_ab;
        new f(..).d(p0, "transcription_id");
      L_ab:
        if (if-eqz(DictationTracer$Companion.resolveCorrelatedBubbleId$app(..))) goto L_b2;
        new f(..).d(DictationTracer$Companion.resolveCorrelatedBubbleId$app(..), "bubble_opportunity_id");
      L_b2:
        y3.a(new f(..));
        if (if-eqz(DictationTracer.journeyEnabled$app(..))) goto L_ea;
        DictationTracer.journeyContext$default(this, p0, DictationTracer$Companion.resolveCorrelatedBubbleId$app(..), p4, 0, 8, 0);
        DictationTracerKt.processRepairState();
        JourneyContext.copy$default(DictationTracer.journeyContext$default(..), 0, 0, 0, 0, 0, 0, DictationTracerKt.processRepairState(..), 63, 0);
        DictationJourneyLog.emit$default(DictationJourneyLog.INSTANCE, JourneyNode.TEXT_INSERTION_OUTCOME, DictationTracer.getSessionInfo(..), p1, 0, JourneyContext.copy$default(..), 0, 0, 0, MapBuilder.b(..), 232, 0);
      L_ea:
        return;
      L_eb:
        KotlinExtensionKt.tag(this);
        DictationJourneyLog.INSTANCE.getMessage();
        db0.x("Tracing error in onTextInsertionOutcome: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), DictationJourneyLog.INSTANCE);
        return;
    }

    public final Object onTranscriptionError(FinalErrorReason p0, ErrorSource p1, String p2, String p3, nv0 p4) {
        if (if-eqz(v4)) goto L_1b;
        if (if-eqz(v7)) goto L_1b;
        label = label;
      L_1b:
        new DictationTracer$onTranscriptionError$1(this, p4);
      L_20:
        if (if-eqz(label)) goto L_a0;
        if (if-eq(label, 1)) goto L_6a;
        if (if-ne(label, 2)) goto L_64;
        b.b(result);
      L_64:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_6a:
        b.b(result);
      L_9d:
      L_a0:
        b.b(L$5);
        DictationLifecycleEvent.getSpanOperation();
        EventDeduplicator.shouldEmit$default(deduplicator, DictationLifecycleEvent.getSpanOperation(..), 0L, v13, 2, 0);
        if (if-eqz(EventDeduplicator.shouldEmit$default(..))) goto L_190;
        new MapBuilder();
        p0.getKey();
        new MapBuilder(..).put("error_reason", FinalErrorReason.getKey(..));
        p1.getKey();
        new MapBuilder(..).put("error_source", ErrorSource.getKey(..));
        if (if-eqz(L$10)) goto L_da;
        new MapBuilder(..).put("error_message", L$10);
      L_da:
        if (if-eqz(L$8)) goto L_e1;
        new MapBuilder(..).put("transcription_id", L$8);
      L_e1:
        new MapBuilder(..).put("transcription_status", "error");
        new MapBuilder(..).b();
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onTranscriptionError";
        L$6 = 0;
        L$7 = DictationLifecycleEvent.TRANSCRIPTION_ERROR;
        L$8 = mutex;
        L$9 = 0;
        L$10 = MapBuilder.b(..);
        label = "onTranscriptionError";
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), L$7)) goto L_10d;
      L_10d:
      L_10e:
        if (if-eqz(dictationTransaction)) goto L_146;
        DictationLifecycleEvent.getSpanOperation();
        dictationTransaction.y(DictationLifecycleEvent.getSpanOperation(..), "Transcription error");
        MapBuilder.b(..).entrySet();
        Map.entrySet(..).iterator();
      L_124:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_141;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_141:
        f1.y(..).o(SpanStatus.INTERNAL_ERROR);
      L_146:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = L$4;
        L$5 = "onTranscriptionError";
        L$6 = 0;
        L$7 = "onTranscriptionError";
        L$8 = mutex;
        L$9 = 0;
        L$10 = MapBuilder.b(..);
        label = L$4;
        L$4.finishDictationSession(SpanStatus.INTERNAL_ERROR, L$0);
        if (if-ne(DictationTracer.finishDictationSession(..), L$7)) goto L_167;
      L_166:
        return L$7;
      L_167:
      L_16a:
        mutex.p(0);
        L$4.addBreadcrumb("onTranscriptionError", MapBuilder.b(..));
      L_175:
        mutex.p(0);
        throw MapBuilder.b(..);
      L_17d:
        KotlinExtensionKt.tag(L$4);
        MapBuilder.b(..).getMessage();
        sx2.p("Tracing error in ", "onTranscriptionError", ": ", Throwable.getMessage(..));
        FlowLoggerKt.loge(KotlinExtensionKt.tag(..), sx2.p(..), MapBuilder.b(..));
      L_190:
        return Unit.a;
        throw Unit.a;
    }

    public final void recordAudioAfterCommit$app(AudioAfterCommit p0, String p1) {
        p0.getClass();
        if (if-nez(p1)) goto L_6;
        return;
      L_6:
        new y(15);
        e = p1;
        i = p0;
        VarHandle.storeStoreFence();
        attempts.update(new y(..));
        return;
    }

    public final void recordDictationStop(long p0) {
        new od(3);
        e = p0;
        VarHandle.storeStoreFence();
        attempts.update(new od(..));
        return;
    }

    public final void recordFailureCause(DictationFailureReason p0) {
        p0.getClass();
        new b0(20);
        e = p0;
        VarHandle.storeStoreFence();
        attempts.update(new b0(..));
        return;
    }

    public final void recordInstantStartArm(String p0) {
        p0.getClass();
        new b10(9);
        e = p0;
        VarHandle.storeStoreFence();
        attempts.update(new b10(..));
        return;
    }

    public final void recordServerRegion(String p0) {
        p0.getClass();
        new b10(10);
        e = p0;
        VarHandle.storeStoreFence();
        attempts.update(new b10(..));
        return;
    }

    public final void setSessionInfoProvider(Function0 p0) {
        sessionInfoProvider = p0;
        return;
    }

    public final void setTelemetryGate$app(TelemetryGate p0) {
        p0.getClass();
        telemetryGate = p0;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracerKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationTracerKt {
    private static final String UNRESOLVED_ARM;

    static <clinit>() {
        MultivariateArmResolverKt.getArmTag(MultivariateArm.Unresolved);
        UNRESOLVED_ARM = MultivariateArmResolverKt.getArmTag(..);
        return;
    }

    public static final String access$getUNRESOLVED_ARM$p() {
        return DictationTracerKt.UNRESOLVED_ARM;
    }

    public static final String journeyKey(AccessibilityHealth p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_28;
        if (if-eq(Enum.ordinal(..), 3)) goto L_25;
        if (if-eq(Enum.ordinal(..), 4)) goto L_22;
        if (if-ne(Enum.ordinal(..), 5)) goto L_1d;
        return "permission_revoked";
      L_1d:
        ra0.d();
        return 0;
      L_22:
        return "service_unresponsive";
      L_25:
        return "rebinding";
      L_28:
        return "healthy";
      L_2b:
        return 0;
    }

    public static final String processRepairState() {
        AccessibilityHealthState.INSTANCE.getHealth();
        StateFlow.getValue();
        DictationTracerKt.journeyKey(StateFlow.getValue(..));
        return DictationTracerKt.journeyKey(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracingContractKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationTracingContractKt {
    public static final String CAPTURE_GAP_UNMEASURED = "unmeasured";

    public static final DictationFailureReason connectFailureReason(Throwable p0) {
        p0.getClass();
        if (if-eqz(p0)) goto L_a;
        return DictationFailureReason.CLIENT_STATE_ERROR;
      L_a:
        return DictationFailureReason.NETWORK_ERROR;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DowntimeRecord
// ============================================================
package com.wispr.flowapp.sentry;

public final class DowntimeRecord {
    public static final int $stable;
    private final long downtimeMs;
    private final String exitReason;
    private final long exitWallclock;
    private final DowntimeRecord$LastState lastStateBeforeGap;
    private final long recoveredAtWallclock;
    private final DowntimeRecord$ShutdownKind shutdownKind;
    private final boolean wasReboot;

    public DowntimeRecord(long p0, long p1, long p2, boolean p3, DowntimeRecord$ShutdownKind p4, String p5, DowntimeRecord$LastState p6) {
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        downtimeMs = p0;
        exitWallclock = p1;
        recoveredAtWallclock = p2;
        wasReboot = p3;
        shutdownKind = p4;
        exitReason = p5;
        lastStateBeforeGap = p6;
        return;
    }

    public static DowntimeRecord copy$default(DowntimeRecord p0, long p1, long p2, long p3, boolean p4, DowntimeRecord$ShutdownKind p5, String p6, DowntimeRecord$LastState p7, int p8, Object p9) {
        if (if-eqz(v0)) goto L_6;
      L_6:
        if (if-eqz(downtimeMs)) goto L_d;
      L_d:
        if (if-eqz(downtimeMs)) goto L_16;
      L_16:
      L_18:
        if (if-eqz(recoveredAtWallclock)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(wasReboot)) goto L_2a;
      L_2a:
      L_2c:
        if (if-eqz(shutdownKind)) goto L_34;
      L_34:
      L_36:
        if (if-eqz(exitReason)) goto L_3f;
      L_3d:
      L_3f:
      L_42:
        p0.copy(downtimeMs, v2, exitWallclock, v4, p3, v6, p4, p5, p6, p7);
        return DowntimeRecord.copy(..);
    }

    public final long component1() {
        return downtimeMs;
    }

    public final long component2() {
        return exitWallclock;
    }

    public final long component3() {
        return recoveredAtWallclock;
    }

    public final boolean component4() {
        return wasReboot;
    }

    public final DowntimeRecord$ShutdownKind component5() {
        return shutdownKind;
    }

    public final String component6() {
        return exitReason;
    }

    public final DowntimeRecord$LastState component7() {
        return lastStateBeforeGap;
    }

    public final DowntimeRecord copy(long p0, long p1, long p2, boolean p3, DowntimeRecord$ShutdownKind p4, String p5, DowntimeRecord$LastState p6) {
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new DowntimeRecord(p0, v2, p1, v4, p2, v6, p3, p4, p5, p6);
        return new DowntimeRecord(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        if (if-eqz(v1)) goto L_1e;
        return 0;
      L_1e:
        if (if-eqz(v1)) goto L_27;
        return 0;
      L_27:
        if (if-eq(wasReboot, wasReboot)) goto L_2e;
        return 0;
      L_2e:
        if (if-eq(shutdownKind, shutdownKind)) goto L_35;
        return 0;
      L_35:
        Intrinsics.c(exitReason, exitReason);
        if (if-nez(Intrinsics.c(..))) goto L_40;
        return 0;
      L_40:
        if (if-eq(lastStateBeforeGap, lastStateBeforeGap)) goto L_47;
        return 0;
      L_47:
        return 1;
    }

    public final long getDowntimeMs() {
        return downtimeMs;
    }

    public final String getExitReason() {
        return exitReason;
    }

    public final long getExitWallclock() {
        return exitWallclock;
    }

    public final DowntimeRecord$LastState getLastStateBeforeGap() {
        return lastStateBeforeGap;
    }

    public final long getRecoveredAtWallclock() {
        return recoveredAtWallclock;
    }

    public final DowntimeRecord$ShutdownKind getShutdownKind() {
        return shutdownKind;
    }

    public final boolean getWasReboot() {
        return wasReboot;
    }

    public int hashCode() {
        Long.hashCode(downtimeMs, v1);
        sx2.b(Long.hashCode(..), 31, exitWallclock, v3);
        sx2.b(sx2.b(..), 31, recoveredAtWallclock, v3);
        xp5.e(sx2.b(..), 31, wasReboot);
        shutdownKind.hashCode();
        xp5.f(Object.hashCode(..), exitReason, 31);
        lastStateBeforeGap.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        xp5.p(downtimeMs, v1, "DowntimeRecord(downtimeMs=", ", exitWallclock=");
        xp5.p(..).append(exitWallclock, v3);
        g.C(xp5.p(..), ", recoveredAtWallclock=", recoveredAtWallclock, v5, ", wasReboot=");
        xp5.p(..).append(wasReboot);
        xp5.p(..).append(", shutdownKind=");
        xp5.p(..).append(shutdownKind);
        xp5.p(..).append(", exitReason=");
        xp5.p(..).append(exitReason);
        xp5.p(..).append(", lastStateBeforeGap=");
        xp5.p(..).append(lastStateBeforeGap);
        xp5.p(..).append(")");
        xp5.p(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.ErrorSource
// ============================================================
package com.wispr.flowapp.sentry;

public final class ErrorSource extends Enum {
    private static final qm1 $ENTRIES;
    private static final ErrorSource[] $VALUES;
    public static final ErrorSource ACCESSIBILITY_SERVICE;
    public static final ErrorSource AUDIO_ENGINE;
    public static final ErrorSource INSERTION;
    public static final ErrorSource MICROPHONE;
    public static final ErrorSource NETWORK;
    public static final ErrorSource OVERLAY;
    public static final ErrorSource TRANSCRIPTION;
    private final String key;

    private static final ErrorSource[] $values() {
        return v0;
    }

    static <clinit>() {
        new ErrorSource("AUDIO_ENGINE", 0, "audio_engine");
        AUDIO_ENGINE = new ErrorSource(..);
        new ErrorSource("TRANSCRIPTION", 1, "transcription");
        TRANSCRIPTION = new ErrorSource(..);
        new ErrorSource("NETWORK", 2, "network");
        NETWORK = new ErrorSource(..);
        new ErrorSource("MICROPHONE", 3, "microphone");
        MICROPHONE = new ErrorSource(..);
        new ErrorSource("INSERTION", 4, "insertion");
        INSERTION = new ErrorSource(..);
        new ErrorSource("OVERLAY", 5, "overlay");
        OVERLAY = new ErrorSource(..);
        new ErrorSource("ACCESSIBILITY_SERVICE", 6, "accessibility_service");
        ACCESSIBILITY_SERVICE = new ErrorSource(..);
        ErrorSource.$values();
        $VALUES = ErrorSource.$values(..);
        a.a(ErrorSource.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private ErrorSource(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return ErrorSource.$ENTRIES;
    }

    public static ErrorSource valueOf(String p0) {
        Enum.valueOf(ErrorSource.class, p0);
        return Enum.valueOf(..);
    }

    public static ErrorSource[] values() {
        ErrorSource.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.EventDeduplicator
// ============================================================
package com.wispr.flowapp.sentry;

public final class EventDeduplicator {
    public static final int $stable = 0;
    public static final EventDeduplicator$Companion Companion = null;
    public static final long DEFAULT_DEDUPE_WINDOW_MS = 100L;
    private String lastEventKey;
    private long lastEventTimeMs;
    private final Object lock;

    static <clinit>() {
        new EventDeduplicator$Companion(0);
        Companion = new EventDeduplicator$Companion(..);
        $stable = 8;
        return;
    }

    public EventDeduplicator() {
        new Object();
        new Object();
        lock = new Object(..);
        return;
    }

    public static boolean shouldEmit$default(EventDeduplicator p0, String p1, long p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.shouldEmit(p1, 100L, v3);
        return EventDeduplicator.shouldEmit(..);
    }

    public final boolean shouldEmit(String p0, long p1) {
        p0.getClass();
        System.currentTimeMillis();
        Intrinsics.c(p0, lastEventKey);
        if (if-eqz(Intrinsics.c(..))) goto L_1f;
        if (if-gez(p1)) goto L_1f;
        return 0;
      L_1f:
        lastEventKey = p0;
        lastEventTimeMs = System.currentTimeMillis(..);
        return 1;
      L_26:
        throw 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.FileTranscribeMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class FileTranscribeMetrics {
    public static final int $stable = 0;
    public static final FileTranscribeMetrics INSTANCE = null;
    private static final String METRIC_FILE_TRANSCRIBE = "android.transcribe.file";
    private static final String METRIC_FILE_TRANSCRIBE_DURATION = "android.transcribe.file.duration_ms";

    static <clinit>() {
        new FileTranscribeMetrics();
        INSTANCE = new FileTranscribeMetrics(..);
        return;
    }

    private FileTranscribeMetrics() {
        new Object();
        return;
    }

    public final Map buildOutcomeTags(String p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Pair("surface", p0);
        new Pair("result", p1);
        new Pair("app_version", p2);
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public void onOutcome(String p0, String p1, long p2) {
        p0.getClass();
        p1.getClass();
        FileTranscribeMetrics.buildOutcomeTags(p0, p1, "2.8.7");
        SentryStandardTagsKt.emitSentryCount("android.transcribe.file", FileTranscribeMetrics.buildOutcomeTags(..));
        SentryStandardTagsKt.emitSentryDistribution("android.transcribe.file.duration_ms", p2, v5, FileTranscribeMetrics.buildOutcomeTags(..));
        return;
        KotlinExtensionKt.tag(this);
        Throwable.getMessage();
        db0.x("file transcribe telemetry emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), FileTranscribeMetrics.buildOutcomeTags(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.FinalErrorReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class FinalErrorReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final FinalErrorReason[] $VALUES;
    public static final FinalErrorReason AUDIO_CAPTURE_ERROR;
    public static final FinalErrorReason EMPTY_AUDIO;
    public static final FinalErrorReason EMPTY_RESPONSE;
    public static final FinalErrorReason NETWORK_ERROR;
    public static final FinalErrorReason TRANSCRIPTION_ERROR;
    private final String key;

    private static final FinalErrorReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new FinalErrorReason("AUDIO_CAPTURE_ERROR", 0, "audio_capture_error");
        AUDIO_CAPTURE_ERROR = new FinalErrorReason(..);
        new FinalErrorReason("EMPTY_AUDIO", 1, "empty_audio");
        EMPTY_AUDIO = new FinalErrorReason(..);
        new FinalErrorReason("TRANSCRIPTION_ERROR", 2, "transcription_error");
        TRANSCRIPTION_ERROR = new FinalErrorReason(..);
        new FinalErrorReason("NETWORK_ERROR", 3, "network_error");
        NETWORK_ERROR = new FinalErrorReason(..);
        new FinalErrorReason("EMPTY_RESPONSE", 4, "empty_response");
        EMPTY_RESPONSE = new FinalErrorReason(..);
        FinalErrorReason.$values();
        $VALUES = FinalErrorReason.$values(..);
        a.a(FinalErrorReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private FinalErrorReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return FinalErrorReason.$ENTRIES;
    }

    public static FinalErrorReason valueOf(String p0) {
        Enum.valueOf(FinalErrorReason.class, p0);
        return Enum.valueOf(..);
    }

    public static FinalErrorReason[] values() {
        FinalErrorReason.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.GhostEpisodePhase
// ============================================================
package com.wispr.flowapp.sentry;

public final class GhostEpisodePhase extends Enum {
    private static final qm1 $ENTRIES;
    private static final GhostEpisodePhase[] $VALUES;
    public static final GhostEpisodePhase CONFIRMED;
    public static final GhostEpisodePhase EXHAUSTED;
    public static final GhostEpisodePhase PROBED;
    public static final GhostEpisodePhase RECOVERED;
    private final String tag;

    private static final GhostEpisodePhase[] $values() {
        return v0;
    }

    static <clinit>() {
        new GhostEpisodePhase("PROBED", 0, "probed");
        PROBED = new GhostEpisodePhase(..);
        new GhostEpisodePhase("CONFIRMED", 1, "confirmed");
        CONFIRMED = new GhostEpisodePhase(..);
        new GhostEpisodePhase("RECOVERED", 2, "recovered");
        RECOVERED = new GhostEpisodePhase(..);
        new GhostEpisodePhase("EXHAUSTED", 3, "exhausted");
        EXHAUSTED = new GhostEpisodePhase(..);
        GhostEpisodePhase.$values();
        $VALUES = GhostEpisodePhase.$values(..);
        a.a(GhostEpisodePhase.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private GhostEpisodePhase(String p0, int p1, String p2) {
        new Enum(p0, p1);
        tag = p2;
        return;
    }

    public static qm1 getEntries() {
        return GhostEpisodePhase.$ENTRIES;
    }

    public static GhostEpisodePhase valueOf(String p0) {
        Enum.valueOf(GhostEpisodePhase.class, p0);
        return Enum.valueOf(..);
    }

    public static GhostEpisodePhase[] values() {
        GhostEpisodePhase.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getTag() {
        return tag;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.GhostEpisodeTags
// ============================================================
package com.wispr.flowapp.sentry;

public final class GhostEpisodeTags {
    public static final int $stable;
    private final String attachResult;
    private final String ghostKind;
    private final GhostEpisodePhase phase;
    private final String probe;
    private final String recoveryPath;
    private final String variant;

    public GhostEpisodeTags(GhostEpisodePhase p0, String p1, String p2, String p3, String p4, String p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        phase = p0;
        ghostKind = p1;
        probe = p2;
        attachResult = p3;
        recoveryPath = p4;
        variant = p5;
        return;
    }

    public static GhostEpisodeTags copy$default(GhostEpisodeTags p0, GhostEpisodePhase p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8) {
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
        p0.copy(phase, ghostKind, probe, attachResult, recoveryPath, variant);
        return GhostEpisodeTags.copy(..);
    }

    public final GhostEpisodePhase component1() {
        return phase;
    }

    public final String component2() {
        return ghostKind;
    }

    public final String component3() {
        return probe;
    }

    public final String component4() {
        return attachResult;
    }

    public final String component5() {
        return recoveryPath;
    }

    public final String component6() {
        return variant;
    }

    public final GhostEpisodeTags copy(GhostEpisodePhase p0, String p1, String p2, String p3, String p4, String p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new GhostEpisodeTags(p0, p1, p2, p3, p4, p5);
        return new GhostEpisodeTags(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(phase, phase)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(ghostKind, ghostKind);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(probe, probe);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(attachResult, attachResult);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(recoveryPath, recoveryPath);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(variant, variant);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        return 1;
    }

    public final String getAttachResult() {
        return attachResult;
    }

    public final String getGhostKind() {
        return ghostKind;
    }

    public final GhostEpisodePhase getPhase() {
        return phase;
    }

    public final String getProbe() {
        return probe;
    }

    public final String getRecoveryPath() {
        return recoveryPath;
    }

    public final String getVariant() {
        return variant;
    }

    public int hashCode() {
        phase.hashCode();
        xp5.f(Object.hashCode(..), ghostKind, 31);
        xp5.f(xp5.f(..), probe, 31);
        xp5.f(xp5.f(..), attachResult, 31);
        xp5.f(xp5.f(..), recoveryPath, 31);
        String.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GhostEpisodeTags(phase=");
        new StringBuilder(..).append(phase);
        new StringBuilder(..).append(", ghostKind=");
        new StringBuilder(..).append(ghostKind);
        new StringBuilder(..).append(", probe=");
        xp5.x(new StringBuilder(..), probe, ", attachResult=", attachResult, ", recoveryPath=");
        db0.p(new StringBuilder(..), recoveryPath, ", variant=", variant, ")");
        return db0.p(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.GhostIntegral
// ============================================================
package com.wispr.flowapp.sentry;

final class GhostIntegral {
    private final long anchorElapsedMs;
    private final long episodes;
    private final boolean ghost;
    private final long ghostMs;

    public GhostIntegral(boolean p0, long p1, long p2, long p3) {
        new Object();
        ghost = p0;
        anchorElapsedMs = p1;
        ghostMs = p2;
        episodes = p3;
        return;
    }

    public static GhostIntegral copy$default(GhostIntegral p0, boolean p1, long p2, long p3, long p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(ghost, anchorElapsedMs, v5, ghostMs, v7, episodes, p6);
        return GhostIntegral.copy(..);
    }

    public final boolean component1() {
        return ghost;
    }

    public final long component2() {
        return anchorElapsedMs;
    }

    public final long component3() {
        return ghostMs;
    }

    public final long component4() {
        return episodes;
    }

    public final GhostIntegral copy(boolean p0, long p1, long p2, long p3) {
        new GhostIntegral(p0, p1, v3, p2, v5, p3, v7);
        return new GhostIntegral(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(ghost, ghost)) goto L_13;
        return 0;
      L_13:
        if (if-eqz(ghost)) goto L_1c;
        return 0;
      L_1c:
        if (if-eqz(ghost)) goto L_25;
        return 0;
      L_25:
        if (if-eqz(episodes)) goto L_2e;
        return 0;
      L_2e:
        return 1;
    }

    public final long getAnchorElapsedMs() {
        return anchorElapsedMs;
    }

    public final long getEpisodes() {
        return episodes;
    }

    public final boolean getGhost() {
        return ghost;
    }

    public final long getGhostMs() {
        return ghostMs;
    }

    public int hashCode() {
        Boolean.hashCode(ghost);
        sx2.b(Boolean.hashCode(..), 31, anchorElapsedMs, v3);
        sx2.b(sx2.b(..), 31, ghostMs, v3);
        Long.hashCode(episodes, ghostMs);
        return Long.hashCode(..);
    }

    public String toString() {
        new StringBuilder("GhostIntegral(ghost=");
        new StringBuilder(..).append(ghost);
        new StringBuilder(..).append(", anchorElapsedMs=");
        new StringBuilder(..).append(anchorElapsedMs, v2);
        g.C(new StringBuilder(..), ", ghostMs=", ghostMs, v4, ", episodes=");
        sx2.l(episodes, v6, ")", new StringBuilder(..));
        return sx2.l(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.JourneyContext
// ============================================================
package com.wispr.flowapp.sentry;

public final class JourneyContext {
    public static final int $stable;
    private final String attemptId;
    private final String flowState;
    private final String opportunityId;
    private final String packageName;
    private final String repairState;
    private final String serverRegion;
    private final String transcriptionId;

    public JourneyContext() {
        new JourneyContext(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public JourneyContext(String p0, String p1, String p2, String p3, String p4, String p5, String p6) {
        new Object();
        attemptId = p0;
        transcriptionId = p1;
        opportunityId = p2;
        packageName = p3;
        flowState = p4;
        serverRegion = p5;
        repairState = p6;
        return;
    }

    public JourneyContext(String p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_10;
      L_10:
        if (if-eqz(p8)) goto L_15;
      L_15:
        if (if-eqz(p8)) goto L_1a;
      L_1a:
        if (if-eqz(p8)) goto L_1f;
      L_1f:
        if (if-eqz(p7)) goto L_24;
      L_24:
        new JourneyContext(0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public static JourneyContext copy$default(JourneyContext p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(attemptId, transcriptionId, opportunityId, packageName, flowState, serverRegion, repairState);
        return JourneyContext.copy(..);
    }

    public final String component1() {
        return attemptId;
    }

    public final String component2() {
        return transcriptionId;
    }

    public final String component3() {
        return opportunityId;
    }

    public final String component4() {
        return packageName;
    }

    public final String component5() {
        return flowState;
    }

    public final String component6() {
        return serverRegion;
    }

    public final String component7() {
        return repairState;
    }

    public final JourneyContext copy(String p0, String p1, String p2, String p3, String p4, String p5, String p6) {
        new JourneyContext(p0, p1, p2, p3, p4, p5, p6);
        return new JourneyContext(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(attemptId, attemptId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(transcriptionId, transcriptionId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(opportunityId, opportunityId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(packageName, packageName);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(flowState, flowState);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(serverRegion, serverRegion);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(repairState, repairState);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        return 1;
    }

    public final String getAttemptId() {
        return attemptId;
    }

    public final String getFlowState() {
        return flowState;
    }

    public final String getOpportunityId() {
        return opportunityId;
    }

    public final String getPackageName() {
        return packageName;
    }

    public final String getRepairState() {
        return repairState;
    }

    public final String getServerRegion() {
        return serverRegion;
    }

    public final String getTranscriptionId() {
        return transcriptionId;
    }

    public int hashCode() {
        if (if-nez(attemptId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(transcriptionId)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(opportunityId)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(packageName)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(flowState)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(serverRegion)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(repairState)) goto L_53;
      L_53:
        repairState.hashCode();
      L_57:
        return String.hashCode(..);
    }

    public String toString() {
        g.m("JourneyContext(attemptId=", attemptId, ", transcriptionId=", transcriptionId, ", opportunityId=");
        xp5.x(g.m(..), opportunityId, ", packageName=", packageName, ", flowState=");
        xp5.x(g.m(..), flowState, ", serverRegion=", serverRegion, ", repairState=");
        db0.o(g.m(..), repairState, ")");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.JourneyNode
// ============================================================
package com.wispr.flowapp.sentry;

public final class JourneyNode extends Enum {
    private static final qm1 $ENTRIES;
    private static final JourneyNode[] $VALUES;
    public static final JourneyNode AUDIO_AFTER_COMMIT;
    public static final JourneyNode BUBBLE_VISIBILITY_OUTCOME;
    public static final JourneyNode DICTATION_ATTEMPTED;
    public static final JourneyNode DICTATION_REJECTED;
    public static final JourneyNode DICTATION_STARTED;
    public static final JourneyNode DICTATION_STOPPED;
    public static final JourneyNode DICTATION_TERMINAL;
    public static final JourneyNode TEXT_INSERTION_OUTCOME;
    private final String key;

    private static final JourneyNode[] $values() {
        return v0;
    }

    static <clinit>() {
        new JourneyNode("AUDIO_AFTER_COMMIT", 0, "audio_after_commit");
        AUDIO_AFTER_COMMIT = new JourneyNode(..);
        new JourneyNode("BUBBLE_VISIBILITY_OUTCOME", 1, "bubble_visibility_outcome");
        BUBBLE_VISIBILITY_OUTCOME = new JourneyNode(..);
        new JourneyNode("DICTATION_ATTEMPTED", 2, "dictation_attempted");
        DICTATION_ATTEMPTED = new JourneyNode(..);
        new JourneyNode("DICTATION_REJECTED", 3, "dictation_rejected");
        DICTATION_REJECTED = new JourneyNode(..);
        new JourneyNode("DICTATION_STARTED", 4, "dictation_started");
        DICTATION_STARTED = new JourneyNode(..);
        new JourneyNode("DICTATION_STOPPED", 5, "dictation_stopped");
        DICTATION_STOPPED = new JourneyNode(..);
        new JourneyNode("DICTATION_TERMINAL", 6, "dictation_terminal");
        DICTATION_TERMINAL = new JourneyNode(..);
        new JourneyNode("TEXT_INSERTION_OUTCOME", 7, "text_insertion_outcome");
        TEXT_INSERTION_OUTCOME = new JourneyNode(..);
        JourneyNode.$values();
        $VALUES = JourneyNode.$values(..);
        a.a(JourneyNode.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private JourneyNode(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return JourneyNode.$ENTRIES;
    }

    public static JourneyNode valueOf(String p0) {
        Enum.valueOf(JourneyNode.class, p0);
        return Enum.valueOf(..);
    }

    public static JourneyNode[] values() {
        JourneyNode.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.JourneyOutcome
// ============================================================
package com.wispr.flowapp.sentry;

public final class JourneyOutcome {
    public static final int $stable = 0;
    public static final String CANCELLED = "cancelled";
    public static final String FAILURE = "failure";
    public static final JourneyOutcome INSTANCE = null;
    public static final String REJECTED = "rejected";
    public static final String SHOWN = "shown";
    public static final String SUCCESS = "success";

    static <clinit>() {
        new JourneyOutcome();
        INSTANCE = new JourneyOutcome(..);
        return;
    }

    private JourneyOutcome() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.LivenessSessionRecord
// ============================================================
package com.wispr.flowapp.sentry;

public final class LivenessSessionRecord {
    public static final int $stable = 0;
    private static final long CLOCK_ANOMALY_TOLERANCE_MS = 2000L;
    public static final LivenessSessionRecord$Companion Companion = null;
    public static final String EMITTED_VIA_FRESH = "fresh";
    public static final String EMITTED_VIA_REPLAYED = "replayed";
    public static final String STATE_BOUND = "bound";
    public static final String STATE_UNBOUND = "unbound";
    public static final String STATE_UNKNOWN = "unknown";
    private final long aliveObservedMs;
    private final boolean batteryOptExemptAtRecovery;
    private final long downtimeMs;
    private final String emittedVia;
    private final String endedReason;
    private final long heartbeatIntervalMs;
    private final boolean isClockAnomaly;
    private final boolean isDozeAtRecovery;
    private final boolean isPowerSaveAtRecovery;
    private final long lastAliveWallclock;
    private final String lastStateBeforeGap;
    private final long recoveredAtWallclock;
    private final long sessionStartWallclock;
    private final long unobservedMs;

    static <clinit>() {
        new LivenessSessionRecord$Companion(0);
        Companion = new LivenessSessionRecord$Companion(..);
        return;
    }

    public LivenessSessionRecord(long p0, long p1, long p2, long p3, long p4, long p5, String p6, long p7, boolean p8, String p9, boolean p10, boolean p11, boolean p12, String p13) {
        xp5.w(p6, p9, p13);
        new Object();
        sessionStartWallclock = p0;
        lastAliveWallclock = p1;
        recoveredAtWallclock = p2;
        aliveObservedMs = p3;
        unobservedMs = p4;
        downtimeMs = p5;
        endedReason = p6;
        heartbeatIntervalMs = p7;
        isClockAnomaly = p8;
        lastStateBeforeGap = p9;
        isDozeAtRecovery = p10;
        isPowerSaveAtRecovery = p11;
        batteryOptExemptAtRecovery = p12;
        emittedVia = p13;
        return;
    }

    public LivenessSessionRecord(long p0, long p1, long p2, long p3, long p4, long p5, String p6, long p7, boolean p8, String p9, boolean p10, boolean p11, boolean p12, String p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v1)) goto L_b;
      L_b:
      L_d:
        if (if-eqz("unknown")) goto L_15;
      L_15:
      L_17:
        if (if-eqz("unknown")) goto L_1e;
      L_1e:
      L_20:
        if (if-eqz("unknown")) goto L_27;
      L_27:
      L_29:
        if (if-eqz(p14)) goto L_46;
      L_31:
      L_46:
      L_49:
        new LivenessSessionRecord(p0, v4, p1, v6, p2, v8, p3, v10, p4, v12, p5, v14, p6, p7, v17);
        return;
    }

    public static LivenessSessionRecord copy$default(LivenessSessionRecord p0, long p1, long p2, long p3, long p4, long p5, long p6, String p7, long p8, boolean p9, String p10, boolean p11, boolean p12, boolean p13, String p14, int p15, Object p16) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v4)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v6)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v8)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v10)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v12)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v14)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v15)) goto L_4b;
      L_4b:
      L_4e:
        if (if-eqz(p8)) goto L_57;
      L_57:
      L_59:
        if (if-eqz(v3)) goto L_60;
      L_60:
      L_62:
        if (if-eqz(p9)) goto L_6b;
      L_6b:
      L_6d:
        if (if-eqz(p11)) goto L_76;
      L_76:
      L_78:
        if (if-eqz(p12)) goto L_81;
      L_81:
      L_83:
        if (if-eqz(p15)) goto L_a8;
      L_8b:
      L_a8:
      L_ab:
        p0.copy(heartbeatIntervalMs, p9, p2, p12, p3, p4, p4, p5, p5, p6, p6, p7, p7, p8, p9);
        return LivenessSessionRecord.copy(..);
    }

    public final long component1() {
        return sessionStartWallclock;
    }

    public final String component10() {
        return lastStateBeforeGap;
    }

    public final boolean component11() {
        return isDozeAtRecovery;
    }

    public final boolean component12() {
        return isPowerSaveAtRecovery;
    }

    public final boolean component13() {
        return batteryOptExemptAtRecovery;
    }

    public final String component14() {
        return emittedVia;
    }

    public final long component2() {
        return lastAliveWallclock;
    }

    public final long component3() {
        return recoveredAtWallclock;
    }

    public final long component4() {
        return aliveObservedMs;
    }

    public final long component5() {
        return unobservedMs;
    }

    public final long component6() {
        return downtimeMs;
    }

    public final String component7() {
        return endedReason;
    }

    public final long component8() {
        return heartbeatIntervalMs;
    }

    public final boolean component9() {
        return isClockAnomaly;
    }

    public final LivenessSessionRecord copy(long p0, long p1, long p2, long p3, long p4, long p5, String p6, long p7, boolean p8, String p9, boolean p10, boolean p11, boolean p12, String p13) {
        p6.getClass();
        p9.getClass();
        p13.getClass();
        new LivenessSessionRecord(p0, v2, p1, v4, p2, v6, p3, v8, p4, v10, p5, v12, p6, p7, v15);
        return new LivenessSessionRecord(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        if (if-eqz(v1)) goto L_1e;
        return 0;
      L_1e:
        if (if-eqz(v1)) goto L_27;
        return 0;
      L_27:
        if (if-eqz(v1)) goto L_30;
        return 0;
      L_30:
        if (if-eqz(v1)) goto L_39;
        return 0;
      L_39:
        if (if-eqz(v1)) goto L_42;
        return 0;
      L_42:
        Intrinsics.c(endedReason, endedReason);
        if (if-nez(Intrinsics.c(..))) goto L_4d;
        return 0;
      L_4d:
        if (if-eqz(Intrinsics.c(..))) goto L_56;
        return 0;
      L_56:
        if (if-eq(isClockAnomaly, isClockAnomaly)) goto L_5d;
        return 0;
      L_5d:
        Intrinsics.c(lastStateBeforeGap, lastStateBeforeGap);
        if (if-nez(Intrinsics.c(..))) goto L_68;
        return 0;
      L_68:
        if (if-eq(isDozeAtRecovery, isDozeAtRecovery)) goto L_6f;
        return 0;
      L_6f:
        if (if-eq(isPowerSaveAtRecovery, isPowerSaveAtRecovery)) goto L_76;
        return 0;
      L_76:
        if (if-eq(batteryOptExemptAtRecovery, batteryOptExemptAtRecovery)) goto L_7d;
        return 0;
      L_7d:
        Intrinsics.c(emittedVia, emittedVia);
        if (if-nez(Intrinsics.c(..))) goto L_88;
        return 0;
      L_88:
        return 1;
    }

    public final long getAliveObservedMs() {
        return aliveObservedMs;
    }

    public final boolean getBatteryOptExemptAtRecovery() {
        return batteryOptExemptAtRecovery;
    }

    public final long getDowntimeMs() {
        return downtimeMs;
    }

    public final String getEmittedVia() {
        return emittedVia;
    }

    public final String getEndedReason() {
        return endedReason;
    }

    public final long getHeartbeatIntervalMs() {
        return heartbeatIntervalMs;
    }

    public final long getLastAliveWallclock() {
        return lastAliveWallclock;
    }

    public final String getLastStateBeforeGap() {
        return lastStateBeforeGap;
    }

    public final long getRecoveredAtWallclock() {
        return recoveredAtWallclock;
    }

    public final long getSessionStartWallclock() {
        return sessionStartWallclock;
    }

    public final boolean getTilesExactly() {
        if (if-lez(v4)) goto L_25;
        if (if-ltz(v6)) goto L_25;
        if (if-ltz(v8)) goto L_25;
        if (if-ltz(0L)) goto L_25;
        if (if-nez(this)) goto L_25;
        return 1;
      L_25:
        return 0;
    }

    public final long getUnobservedMs() {
        return unobservedMs;
    }

    public int hashCode() {
        Long.hashCode(sessionStartWallclock, v1);
        sx2.b(Long.hashCode(..), 31, lastAliveWallclock, v3);
        sx2.b(sx2.b(..), 31, recoveredAtWallclock, v3);
        sx2.b(sx2.b(..), 31, aliveObservedMs, v3);
        sx2.b(sx2.b(..), 31, unobservedMs, v3);
        sx2.b(sx2.b(..), 31, downtimeMs, v3);
        xp5.f(sx2.b(..), endedReason, 31);
        sx2.b(xp5.f(..), 31, heartbeatIntervalMs, v3);
        xp5.e(sx2.b(..), 31, isClockAnomaly);
        xp5.f(xp5.e(..), lastStateBeforeGap, 31);
        xp5.e(xp5.f(..), 31, isDozeAtRecovery);
        xp5.e(xp5.e(..), 31, isPowerSaveAtRecovery);
        xp5.e(xp5.e(..), 31, batteryOptExemptAtRecovery);
        emittedVia.hashCode();
        return String.hashCode(..);
    }

    public final boolean isClockAnomaly() {
        return isClockAnomaly;
    }

    public final boolean isDozeAtRecovery() {
        return isDozeAtRecovery;
    }

    public final boolean isPowerSaveAtRecovery() {
        return isPowerSaveAtRecovery;
    }

    public String toString() {
        xp5.p(sessionStartWallclock, v2, "LivenessSessionRecord(sessionStartWallclock=", ", lastAliveWallclock=");
        xp5.p(..).append(lastAliveWallclock, v4);
        g.C(xp5.p(..), ", recoveredAtWallclock=", recoveredAtWallclock, v6, ", aliveObservedMs=");
        xp5.p(..).append(aliveObservedMs, v8);
        g.C(xp5.p(..), ", unobservedMs=", unobservedMs, v10, ", downtimeMs=");
        xp5.p(..).append(downtimeMs, v12);
        xp5.p(..).append(", endedReason=");
        xp5.p(..).append(endedReason);
        g.C(xp5.p(..), ", heartbeatIntervalMs=", heartbeatIntervalMs, v4, ", isClockAnomaly=");
        xp5.p(..).append(isClockAnomaly);
        xp5.p(..).append(", lastStateBeforeGap=");
        xp5.p(..).append(lastStateBeforeGap);
        xp5.p(..).append(", isDozeAtRecovery=");
        db0.B(xp5.p(..), isDozeAtRecovery, ", isPowerSaveAtRecovery=", isPowerSaveAtRecovery, ", batteryOptExemptAtRecovery=");
        xp5.p(..).append(batteryOptExemptAtRecovery);
        xp5.p(..).append(", emittedVia=");
        xp5.p(..).append(emittedVia);
        xp5.p(..).append(")");
        xp5.p(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.MicPermissionSheetTelemetry
// ============================================================
package com.wispr.flowapp.sentry;

public final class MicPermissionSheetTelemetry {
    public static final int $stable = 0;
    public static final MicPermissionSheetTelemetry INSTANCE = null;
    private static final String MESSAGE = "mic_permission_sheet";

    static <clinit>() {
        new MicPermissionSheetTelemetry();
        INSTANCE = new MicPermissionSheetTelemetry(..);
        return;
    }

    private MicPermissionSheetTelemetry() {
        new Object();
        return;
    }

    public final Map buildAttributes(String p0, String p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Pair("stage", p0);
        new Pair("surface", p1);
        new Pair("device_manufacturer", p2);
        new Pair("android_version", p3);
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final void emit(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        Build.MANUFACTURER.getClass();
        String.valueOf(Build$VERSION.SDK_INT);
        MicPermissionSheetTelemetry.buildAttributes(p0, p1, Build.MANUFACTURER, String.valueOf(..));
        SentryStandardTagsKt.emitSentryLog(SentryLogLevel.INFO, "mic_permission_sheet", MicPermissionSheetTelemetry.buildAttributes(..));
        return;
        KotlinExtensionKt.tag(this);
        Throwable.getMessage();
        db0.x("mic permission sheet telemetry emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), MicPermissionSheetTelemetry.buildAttributes(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.PasteTextMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class PasteTextMetrics {
    public static final int $stable = 0;
    public static final PasteTextMetrics INSTANCE = null;
    private static final Set KNOWN_BRIDGE_FAILURE_REASONS = null;
    private static final String METRIC_BRIDGE_FAILURE = "android.paste_text.bridge_failure";
    private static final String METRIC_NODE_WRITE = "android.paste_text.node_write";
    private static final String METRIC_SYNC_OUTCOME = "android.paste_text.sync_outcome";
    private static final String METRIC_TRANSCRIPTION_RECEIVED = "android.paste_text.transcription_received";
    private static final String METRIC_VERIFICATION_OUTCOME = "android.paste_text.verification_outcome";

    static <clinit>() {
        new PasteTextMetrics();
        INSTANCE = new PasteTextMetrics(..);
        yp.P(PasteTextMetrics.<init>(..));
        KNOWN_BRIDGE_FAILURE_REASONS = yp.P(..);
        return;
    }

    private PasteTextMetrics() {
        new Object();
        return;
    }

    private final void emitCount(String p0, Map p1) {
        SentryStandardTagsKt.emitSentryCount(p0, p1);
        return;
    }

    private final void putStandardTags(Map p0, String p1, String p2, String p3, String p4, boolean p5) {
        SentryStandardTagsKt.putStandardSentryTags(p0, p1, p2, p3, p4, p5);
        return;
    }

    public final Map buildBridgeFailureTags(String p0, String p1, String p2, String p3, String p4, String p5, boolean p6) {
        g.A(p0, p1, p2, p3, p4);
        p5.getClass();
        new MapBuilder();
        PasteTextMetrics.INSTANCE.normalizeBridgeReason(p0);
        new MapBuilder(..).put("reason", PasteTextMetrics.normalizeBridgeReason(..));
        new MapBuilder(..).put("insertion_arm", p1);
        PasteTextMetrics.INSTANCE.putStandardTags(new MapBuilder(..), p2, p3, p4, p5, p6);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildNodeWriteTags(String p0, String p1, String p2, String p3, String p4, String p5, String p6, boolean p7) {
        g.A(p0, p1, p3, p4, p5);
        p6.getClass();
        new MapBuilder();
        new MapBuilder(..).put("decision", p0);
        new MapBuilder(..).put("insertion_arm", p1);
        if (if-eqz(p2)) goto L_20;
        new MapBuilder(..).put("reacquire", p2);
      L_20:
        PasteTextMetrics.INSTANCE.putStandardTags(new MapBuilder(..), p3, p4, p5, p6, p7);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildSyncOutcomeTags(boolean p0, int p1, InputAccessibilityService$InsertTextFailureReason p2, String p3, String p4, String p5, String p6, String p7, boolean p8) {
        g.A(p3, p4, p5, p6, p7);
        if (if-eqz(p0)) goto L_b;
        if (if-ne(p1, 1)) goto L_b;
      L_b:
        if (if-eqz(p0)) goto L_10;
      L_10:
      L_12:
        new MapBuilder();
        new MapBuilder(..).put("outcome", "failure");
        new MapBuilder(..).put("insertion_arm", p3);
        if (if-nez(p0)) goto L_32;
        if (if-eqz(p2)) goto L_2b;
        p2.name();
        if (if-nez(Enum.name(..))) goto L_2d;
      L_2b:
      L_2d:
        new MapBuilder(..).put("failure_reason", "UNKNOWN");
      L_32:
        PasteTextMetrics.INSTANCE.putStandardTags(new MapBuilder(..), p4, p5, p6, p7, p8);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildTranscriptionReceivedTags(String p0, String p1, String p2, String p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new MapBuilder();
        PasteTextMetrics.INSTANCE.putStandardTags(new MapBuilder(..), p0, p1, p2, p3, p4);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildVerificationOutcomeTags(InputAccessibilityService$VerificationOutcome p0, String p1, String p2, String p3, String p4, String p5, String p6, boolean p7) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new MapBuilder();
        p0.getTag();
        new MapBuilder(..).put("outcome", InputAccessibilityService$VerificationOutcome.getTag(..));
        new MapBuilder(..).put("insertion_arm", p2);
        if (if-eqz(p1)) goto L_2d;
        new MapBuilder(..).put("inconclusive_reason", p1);
      L_2d:
        PasteTextMetrics.INSTANCE.putStandardTags(new MapBuilder(..), p3, p4, p5, p6, p7);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emitBridgeFailure(String p0, String p1, String p2, String p3, String p4, String p5, boolean p6) {
        g.A(p0, p1, p2, p3, p4);
        p5.getClass();
        PasteTextMetrics.buildBridgeFailureTags(p0, p1, p2, p3, p4, p5, p6);
        PasteTextMetrics.emitCount("android.paste_text.bridge_failure", PasteTextMetrics.buildBridgeFailureTags(..));
        return;
    }

    public final void emitNodeWrite(String p0, String p1, String p2, String p3, String p4, String p5, String p6, boolean p7) {
        g.A(p0, p1, p3, p4, p5);
        p6.getClass();
        PasteTextMetrics.buildNodeWriteTags(p0, p1, p2, p3, p4, p5, p6, p7);
        PasteTextMetrics.emitCount("android.paste_text.node_write", PasteTextMetrics.buildNodeWriteTags(..));
        return;
    }

    public final void emitSyncOutcome(boolean p0, int p1, InputAccessibilityService$InsertTextFailureReason p2, String p3, String p4, String p5, String p6, String p7, boolean p8) {
        g.A(p3, p4, p5, p6, p7);
        PasteTextMetrics.buildSyncOutcomeTags(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        PasteTextMetrics.emitCount("android.paste_text.sync_outcome", PasteTextMetrics.buildSyncOutcomeTags(..));
        return;
    }

    public final void emitTranscriptionReceived(String p0, String p1, String p2, String p3, boolean p4) {
        g.z(p0, p1, p2, p3);
        PasteTextMetrics.buildTranscriptionReceivedTags(p0, p1, p2, p3, p4);
        PasteTextMetrics.emitCount("android.paste_text.transcription_received", PasteTextMetrics.buildTranscriptionReceivedTags(..));
        return;
    }

    public final void emitVerificationOutcome(InputAccessibilityService$VerificationOutcome p0, String p1, String p2, String p3, String p4, String p5, String p6, boolean p7) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        PasteTextMetrics.buildVerificationOutcomeTags(p0, p1, p2, p3, p4, p5, p6, p7);
        PasteTextMetrics.emitCount("android.paste_text.verification_outcome", PasteTextMetrics.buildVerificationOutcomeTags(..));
        return;
    }

    public final boolean isInternalUser(String p0) {
        SentryStandardTagsKt.isInternalWisprUser(p0);
        return SentryStandardTagsKt.isInternalWisprUser(..);
    }

    public final String normalizeBridgeReason(String p0) {
        p0.getClass();
        Set.contains(p0);
        if (if-eqz(Set.contains(..))) goto L_c;
        return p0;
      L_c:
        return "REMOTE_EXCEPTION";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryIdentity
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryIdentity {
    public static final int $stable;
    private final String userEmail;
    private final String userId;

    public SentryIdentity(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        userId = p0;
        userEmail = p1;
        return;
    }

    public static SentryIdentity copy$default(SentryIdentity p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(userId, userEmail);
        return SentryIdentity.copy(..);
    }

    public final String component1() {
        return userId;
    }

    public final String component2() {
        return userEmail;
    }

    public final SentryIdentity copy(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new SentryIdentity(p0, p1);
        return new SentryIdentity(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(userId, userId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(userEmail, userEmail);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getUserEmail() {
        return userEmail;
    }

    public final String getUserId() {
        return userId;
    }

    public int hashCode() {
        userId.hashCode();
        userEmail.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        db0.k("SentryIdentity(userId=", userId, ", userEmail=", userEmail, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryIdentityHolder
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryIdentityHolder {
    public static final int $stable = 0;
    public static final SentryIdentityHolder INSTANCE = null;
    private static final String UNKNOWN = "unknown";
    private static final AtomicReference identity;

    static <clinit>() {
        new SentryIdentityHolder();
        INSTANCE = new SentryIdentityHolder(..);
        new SentryIdentity("unknown", "unknown");
        new AtomicReference(new SentryIdentity(..));
        identity = new AtomicReference(..);
        return;
    }

    private SentryIdentityHolder() {
        new Object();
        return;
    }

    public final SentryIdentity current() {
        SentryIdentityHolder.identity.get();
        AtomicReference.get(..).getClass();
        return AtomicReference.get(..);
    }

    public final void update(String p0, String p1) {
        if (if-nez(p0)) goto L_9;
      L_9:
        if (if-nez(p1)) goto L_c;
      L_c:
        new SentryIdentity("unknown", "unknown");
        SentryIdentityHolder.identity.set(new SentryIdentity(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryIdentityHolderKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryIdentityHolderKt {
    public static final SessionInfo processSessionInfo() {
        SentryIdentityHolder.INSTANCE.current();
        SentryIdentityHolder.current(..).getUserId();
        SentryIdentityHolder.current(..).getUserEmail();
        SentryStandardTagsKt.isInternalWisprUser(SentryIdentity.getUserEmail(..));
        new SessionInfo(0, SentryIdentity.getUserId(..), "2.8.7", SentryStandardTagsKt.isInternalWisprUser(..));
        return new SessionInfo(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryStandardTagsKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryStandardTagsKt {
    public static final void emitSentryCount(String p0, Map p1) {
        p0.getClass();
        p1.getClass();
        y3.e();
        y3.e(..).q();
        SentryStandardTagsKt.metricsParams(p1);
        y0.q(..).d(p0, SentryStandardTagsKt.metricsParams(..));
        return;
    }

    public static final void emitSentryDistribution(String p0, double p1, Map p2) {
        p0.getClass();
        p2.getClass();
        y3.e();
        y3.e(..).q();
        Double.valueOf(p1, v3);
        SentryStandardTagsKt.metricsParams(p2);
        y0.q(..).f(p0, Double.valueOf(..), SentryStandardTagsKt.metricsParams(..));
        return;
    }

    public static final void emitSentryLog(SentryLogLevel p0, String p1, Map p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        y3.k();
        SentryStandardTagsKt.sentryAttributes(p2);
        g.a(SentryStandardTagsKt.sentryAttributes(..));
        y3.k(..).e(p0, g.a(..), p1, 0);
        return;
    }

    public static final boolean isInternalWisprUser(String p0) {
        if (if-eqz(p0)) goto L_24;
        p0.length();
        if (if-nez(String.length(..))) goto L_a;
      L_a:
        d.m(p0, "@wispr.ai", 0);
        if (if-nez(d.m(..))) goto L_22;
        d.m(p0, "@wisprslam.com", 0);
        if (if-nez(d.m(..))) goto L_22;
        d.m(p0, "@wisprjam.com", 0);
        if (if-eqz(d.m(..))) goto L_24;
      L_22:
        return 1;
      L_24:
        return 0;
    }

    private static final f metricsParams(Map p0) {
        SentryStandardTagsKt.sentryAttributes(p0);
        new Object();
        a = SentryStandardTagsKt.sentryAttributes(..);
        return new Object(..);
    }

    public static final void putSharedIdentityTags(Map p0, String p1, String p2, String p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p0.put("device_manufacturer", p1);
        p0.put("android_version", p2);
        p0.put("app_version", p3);
        String.valueOf(p4);
        p0.put("is_internal_user", String.valueOf(..));
        return;
    }

    public static final void putStandardSentryTags(Map p0, SentryTagContext p1) {
        p0.getClass();
        p1.getClass();
        p1.getPackageName();
        p1.getDeviceManufacturer();
        p1.getAndroidVersion();
        p1.getAppVersion();
        p1.isInternalUser();
        SentryStandardTagsKt.putStandardSentryTags(p0, SentryTagContext.getPackageName(..), SentryTagContext.getDeviceManufacturer(..), SentryTagContext.getAndroidVersion(..), SentryTagContext.getAppVersion(..), SentryTagContext.isInternalUser(..));
        return;
    }

    public static final void putStandardSentryTags(Map p0, String p1, String p2, String p3, String p4, boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p0.put("package_name", p1);
        SentryStandardTagsKt.putSharedIdentityTags(p0, p2, p3, p4, p5);
        return;
    }

    private static final b4 sentryAttributes(Map p0) {
        p0.size();
        new ArrayList(Map.size(..));
        p0.entrySet();
        Map.entrySet(..).iterator();
      L_11:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        a4.a(Map$Entry.getKey(..), Map$Entry.getValue(..));
        new ArrayList(..).add(a4.a(..));
      L_31:
        new ArrayList(..).toArray(0);
        Arrays.copyOf(Collection.toArray(..), new ArrayList(..));
        b4.a(Arrays.copyOf(..));
        return b4.a(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryTagContext
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryTagContext {
    public static final int $stable;
    private final String androidVersion;
    private final String appVersion;
    private final String deviceManufacturer;
    private final boolean isInternalUser;
    private final String packageName;

    public SentryTagContext(String p0, String p1, String p2, String p3, boolean p4) {
        g.z(p0, p1, p2, p3);
        new Object();
        packageName = p0;
        deviceManufacturer = p1;
        androidVersion = p2;
        appVersion = p3;
        isInternalUser = p4;
        return;
    }

    public static SentryTagContext copy$default(SentryTagContext p0, String p1, String p2, String p3, String p4, boolean p5, int p6, Object p7) {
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
        p0.copy(packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
        return SentryTagContext.copy(..);
    }

    public final String component1() {
        return packageName;
    }

    public final String component2() {
        return deviceManufacturer;
    }

    public final String component3() {
        return androidVersion;
    }

    public final String component4() {
        return appVersion;
    }

    public final boolean component5() {
        return isInternalUser;
    }

    public final SentryTagContext copy(String p0, String p1, String p2, String p3, boolean p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new SentryTagContext(p0, p1, p2, p3, p4);
        return new SentryTagContext(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(packageName, packageName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(deviceManufacturer, deviceManufacturer);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(androidVersion, androidVersion);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(appVersion, appVersion);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        if (if-eq(isInternalUser, isInternalUser)) goto L_3f;
        return 0;
      L_3f:
        return 1;
    }

    public final String getAndroidVersion() {
        return androidVersion;
    }

    public final String getAppVersion() {
        return appVersion;
    }

    public final String getDeviceManufacturer() {
        return deviceManufacturer;
    }

    public final String getPackageName() {
        return packageName;
    }

    public int hashCode() {
        packageName.hashCode();
        xp5.f(String.hashCode(..), deviceManufacturer, 31);
        xp5.f(xp5.f(..), androidVersion, 31);
        xp5.f(xp5.f(..), appVersion, 31);
        Boolean.hashCode(isInternalUser);
        return Boolean.hashCode(..);
    }

    public final boolean isInternalUser() {
        return isInternalUser;
    }

    public String toString() {
        g.m("SentryTagContext(packageName=", packageName, ", deviceManufacturer=", deviceManufacturer, ", androidVersion=");
        xp5.x(g.m(..), androidVersion, ", appVersion=", appVersion, ", isInternalUser=");
        g.k(g.m(..), isInternalUser, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryTransactionManager
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryTransactionManager {
    public static final int $stable;
    public static final SentryTransactionManager$Companion Companion;
    private static final y63 instance$delegate;
    private final ConcurrentHashMap activeTransactions;
    private final String deviceManufacturer;
    private final Mutex mutex;

    static <clinit>() {
        new SentryTransactionManager$Companion(0);
        Companion = new SentryTransactionManager$Companion(..);
        $stable = 8;
        new c85(19);
        a.b(new c85(..));
        instance$delegate = a.b(..);
        return;
    }

    public SentryTransactionManager() {
        new SentryTransactionManager(0, 1, 0);
        return;
    }

    public SentryTransactionManager(String p0) {
        p0.getClass();
        new Object();
        deviceManufacturer = p0;
        new MutexImpl();
        mutex = new MutexImpl(..);
        new ConcurrentHashMap();
        activeTransactions = new ConcurrentHashMap(..);
        return;
    }

    public SentryTransactionManager(String p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_9;
        Build.MANUFACTURER.getClass();
      L_9:
        new SentryTransactionManager(Build.MANUFACTURER);
        return;
    }

    public static SentryTransactionManager a() {
        SentryTransactionManager.instance_delegate$lambda$0();
        return SentryTransactionManager.instance_delegate$lambda$0(..);
    }

    public static final y63 access$getInstance$delegate$cp() {
        return SentryTransactionManager.instance$delegate;
    }

    public static Object finishTransaction$default(SentryTransactionManager p0, String p1, SpanStatus p2, nv0 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        p0.finishTransaction(p1, SpanStatus.OK, p3);
        return SentryTransactionManager.finishTransaction(..);
    }

    public static void finishTransactionNow$default(SentryTransactionManager p0, String p1, SpanStatus p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.finishTransactionNow(p1, SpanStatus.OK);
        return;
    }

    private static final SentryTransactionManager instance_delegate$lambda$0() {
        new SentryTransactionManager(0, 1, 0);
        return new SentryTransactionManager(..);
    }

    private final Map standardAttributes(SessionInfo p0) {
        p0.getSessionId();
        if (if-nez(SessionInfo.getSessionId(..))) goto L_9;
      L_9:
        new Pair("flow.session_id", "unknown");
        p0.getAnonymizedUserId();
        if (if-nez(SessionInfo.getAnonymizedUserId(..))) goto L_17;
      L_17:
      L_18:
        new Pair("flow.user_id", SessionInfo.getAnonymizedUserId(..));
        new Pair("flow.process", "accessibility_service");
        p0.getAppVersion();
        new Pair("flow.app_version", SessionInfo.getAppVersion(..));
        new Pair("flow.device_manufacturer", deviceManufacturer);
        new Pair("flow.platform", "android");
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public static f1 startChildSpan$default(SentryTransactionManager p0, f1 p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        p0.startChildSpan(p1, p2, "");
        return SentryTransactionManager.startChildSpan(..);
    }

    public static Object startTransaction$default(SentryTransactionManager p0, String p1, String p2, SessionInfo p3, Map p4, String p5, nv0 p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_8;
        c.c();
      L_8:
        if (if-eqz(c.c(..))) goto L_e;
      L_e:
        p0.startTransaction(p1, p2, p3, c.c(..), 0, p6);
        return SentryTransactionManager.startTransaction(..);
    }

    public final Object finishTransaction(String p0, SpanStatus p1, nv0 p2) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SentryTransactionManager$finishTransaction$1(this, p2);
      L_18:
        if (if-eqz(label)) goto L_3c;
        if (if-ne(label, 1)) goto L_36;
        b.b(result);
      L_36:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_3c:
        b.b(L$2);
        L$0 = L$0;
        L$1 = L$1;
        L$2 = mutex;
        label = 1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_50;
        return CoroutineSingletons.d;
      L_50:
        SentryTransactionManager.finishTransactionNow(L$0, L$1);
        mutex.p(0);
        return Unit.a;
        mutex.p(0);
        throw Unit.a;
    }

    public final void finishTransactionNow(String p0, SpanStatus p1) {
        p0.getClass();
        p1.getClass();
        activeTransactions.remove(p0);
        if (if-eqz(ConcurrentHashMap.remove(..))) goto L_13;
        ConcurrentHashMap.remove(..).o(p1);
      L_13:
        return;
    }

    public final f1 startChildSpan(f1 p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.y(p1, p2);
        return f1.y(..);
    }

    public final Object startTransaction(String p0, String p1, SessionInfo p2, Map p3, String p4, nv0 p5) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SentryTransactionManager$startTransaction$1(this, p5);
      L_18:
        if (if-eqz(label)) goto L_4b;
        if (if-ne(label, 1)) goto L_45;
        b.b(result);
      L_45:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_4b:
        b.b(L$5);
        L$0 = L$0;
        L$1 = L$1;
        L$2 = L$2;
        L$3 = L$3;
        L$4 = L$4;
        L$5 = mutex;
        label = 1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_65;
        return CoroutineSingletons.d;
      L_65:
        UUID.randomUUID();
        UUID.randomUUID(..).toString();
        UUID.toString(..).getClass();
        if (if-eqz(L$4)) goto L_a3;
        d.r(L$4, "-", "");
        d.r(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new u(String.toLowerCase(..));
        new k6();
        new o6(new u(..), new k6(..), 0, 0);
        a.P(L$0, "name is required");
        T = L$0;
        a.P(L$1, "operation is required");
        w = L$1;
      L_a3:
        new o6("operation is required", L$1);
      L_a8:
        new p6();
        d = ScopeBindingMode.ON;
        y3.o(new o6(..), new p6(..));
        y3.o(..).getClass();
        SentryTransactionManager.standardAttributes(L$2);
        c.j(SentryTransactionManager.standardAttributes(..), L$3);
        c.j(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_c8:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_e2;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        y3.o(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_e2:
        activeTransactions.put(UUID.toString(..), y3.o(..));
        new TransactionHandle(UUID.toString(..), y3.o(..));
        mutex.p(0);
        return new TransactionHandle(..);
      L_f0:
        mutex.p(0);
        throw new TransactionHandle(..);
    }

    public final Object transaction(String p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SentryTransactionManager$transaction$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_38;
        if (if-ne(label, 1)) goto L_32;
        b.b(result);
      L_32:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_38:
        b.b(L$1);
        L$0 = L$0;
        L$1 = mutex;
        label = 1;
        mutex.g(L$0);
        if (if-ne(Mutex.g(..), CoroutineSingletons.d)) goto L_4a;
        return CoroutineSingletons.d;
      L_4a:
        activeTransactions.get(L$0);
        mutex.p(0);
        return ConcurrentHashMap.get(..);
        mutex.p(0);
        throw ConcurrentHashMap.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryUserManager
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryUserManager {
    public static final int $stable = 0;
    public static final SentryUserManager$Companion Companion = null;
    private static final String TAG = "SentryUserManager";
    private final AuthenticatorRepository authenticatorRepository;
    private String cachedUserId;
    private boolean initialized;
    private boolean isUserSet;
    private final CoroutineScope scope;

    static <clinit>() {
        new SentryUserManager$Companion(0);
        Companion = new SentryUserManager$Companion(..);
        $stable = 8;
        return;
    }

    public SentryUserManager(AuthenticatorRepository p0) {
        p0.getClass();
        new Object();
        authenticatorRepository = p0;
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), w);
        CoroutineScopeKt.a(e.c(..));
        scope = CoroutineScopeKt.a(..);
        return;
    }

    public static final void access$clearUser(SentryUserManager p0) {
        p0.clearUser();
        return;
    }

    public static final AuthenticatorRepository access$getAuthenticatorRepository$p(SentryUserManager p0) {
        return authenticatorRepository;
    }

    public static final void access$setUser(SentryUserManager p0, String p1) {
        p0.setUser(p1);
        return;
    }

    private final void clearUser() {
        if (if-nez(isUserSet)) goto L_5;
        return;
      L_5:
        cachedUserId = 0;
        isUserSet = 0;
        y3.n(0);
        FlowLoggerKt.logd("SentryUserManager", "Sentry user cleared");
        return;
    }

    private final void setUser(String p0) {
        Intrinsics.c(p0, cachedUserId);
        if (if-eqz(Intrinsics.c(..))) goto L_9;
        return;
      L_9:
        cachedUserId = p0;
        isUserSet = 1;
        new Object();
        e = p0;
        y3.n(new Object(..));
        new StringBuilder("Sentry setUser: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("SentryUserManager", StringBuilder.toString(..));
        return;
    }

    public final void start() {
        if (if-eqz(initialized)) goto L_5;
        return;
      L_5:
        initialized = 1;
        new SentryUserManager$start$1(this, 0);
        BuildersKt.d(scope, 0, 0, new SentryUserManager$start$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryUserManager_Factory
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryUserManager_Factory {
    private final xw4 authenticatorRepositoryProvider;

    private SentryUserManager_Factory(xw4 p0) {
        new Object();
        authenticatorRepositoryProvider = p0;
        return;
    }

    public static SentryUserManager_Factory create(xw4 p0) {
        new SentryUserManager_Factory(p0);
        return new SentryUserManager_Factory(..);
    }

    public static SentryUserManager newInstance(AuthenticatorRepository p0) {
        new SentryUserManager(p0);
        return new SentryUserManager(..);
    }

    public SentryUserManager get() {
        authenticatorRepositoryProvider.get();
        SentryUserManager_Factory.newInstance(yw4.get(..));
        return SentryUserManager_Factory.newInstance(..);
    }

    public Object get() {
        SentryUserManager_Factory.get();
        return SentryUserManager_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SessionInfo
// ============================================================
package com.wispr.flowapp.sentry;

public final class SessionInfo {
    public static final int $stable;
    private final String anonymizedUserId;
    private final String appVersion;
    private final boolean isInternalUser;
    private final String sessionId;

    public SessionInfo(String p0, String p1, String p2, boolean p3) {
        p2.getClass();
        new Object();
        sessionId = p0;
        anonymizedUserId = p1;
        appVersion = p2;
        isInternalUser = p3;
        return;
    }

    public static SessionInfo copy$default(SessionInfo p0, String p1, String p2, String p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(sessionId, anonymizedUserId, appVersion, isInternalUser);
        return SessionInfo.copy(..);
    }

    public final String component1() {
        return sessionId;
    }

    public final String component2() {
        return anonymizedUserId;
    }

    public final String component3() {
        return appVersion;
    }

    public final boolean component4() {
        return isInternalUser;
    }

    public final SessionInfo copy(String p0, String p1, String p2, boolean p3) {
        p2.getClass();
        new SessionInfo(p0, p1, p2, p3);
        return new SessionInfo(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(sessionId, sessionId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(anonymizedUserId, anonymizedUserId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(appVersion, appVersion);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(isInternalUser, isInternalUser)) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final String getAnonymizedUserId() {
        return anonymizedUserId;
    }

    public final String getAppVersion() {
        return appVersion;
    }

    public final String getSessionId() {
        return sessionId;
    }

    public int hashCode() {
        if (if-nez(sessionId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(anonymizedUserId)) goto L_13;
      L_13:
        anonymizedUserId.hashCode();
      L_17:
        xp5.f(String.hashCode(..), appVersion, 31);
        Boolean.hashCode(isInternalUser);
        return Boolean.hashCode(..);
    }

    public final boolean isInternalUser() {
        return isInternalUser;
    }

    public String toString() {
        g.m("SessionInfo(sessionId=", sessionId, ", anonymizedUserId=", anonymizedUserId, ", appVersion=");
        g.m(..).append(appVersion);
        g.m(..).append(", isInternalUser=");
        g.m(..).append(isInternalUser);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SpanExtensionsKt
// ============================================================
package com.wispr.flowapp.sentry;

public final class SpanExtensionsKt {
    public static final Object withChildSpan(f1 p0, String p1, String p2, Map p3, Function1 p4, nv0 p5) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new SpanExtensionsKt$withChildSpan$1(p5);
      L_18:
        if (if-eqz(label)) goto L_48;
        if (if-ne(label, 1)) goto L_42;
        b.b(result);
      L_42:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_48:
        b.b(result);
        f1.y(L$0, p2);
        p3.entrySet();
        Map.entrySet(..).iterator();
      L_57:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        f1.y(..).r(Map$Entry.getValue(..), Map$Entry.getKey(..));
      L_71:
        L$0 = 0;
        L$1 = 0;
        L$2 = 0;
        L$3 = 0;
        L$4 = 0;
        L$5 = f1.y(..);
        label = 1;
        p4.invoke(new SpanExtensionsKt$withChildSpan$1(..));
        if (if-ne(Function1.invoke(..), CoroutineSingletons.d)) goto L_86;
        return CoroutineSingletons.d;
      L_86:
        f1.y(..).o(SpanStatus.OK);
        return Function1.invoke(..);
      L_8c:
        SpanStatus.OK.getClass();
        f35.a.getOrCreateKotlinClass(Object.getClass(..));
        g35.getOrCreateKotlinClass(..).getSimpleName();
        if (if-nez(nz2.getSimpleName(..))) goto L_9e;
      L_9e:
        f1.y(..).r("Unknown", "error.type");
        SpanStatus.OK.getMessage();
        if (if-nez(Throwable.getMessage(..))) goto L_ab;
      L_ab:
        f1.y(..).r("No message", "error.message");
        f1.y(..).o(SpanStatus.INTERNAL_ERROR);
        throw SpanStatus.OK;
    }

    public static Object withChildSpan$default(f1 p0, String p1, String p2, Map p3, Function1 p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz("")) goto L_f;
        c.c();
      L_f:
        SpanExtensionsKt.withChildSpan(p0, p1, "", c.c(..), p4, p5);
        return SpanExtensionsKt.withChildSpan(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryArms
// ============================================================
package com.wispr.flowapp.sentry;

public final class TelemetryArms {
    public static final int $stable;
    public static final TelemetryArms INSTANCE;
    private static final AtomicInteger evaluatedLoadCount;
    private static boolean journey;

    static <clinit>() {
        new TelemetryArms();
        INSTANCE = new TelemetryArms(..);
        new AtomicInteger(0);
        evaluatedLoadCount = new AtomicInteger(..);
        return;
    }

    private TelemetryArms() {
        new Object();
        return;
    }

    public final AtomicInteger getEvaluatedLoadCount() {
        return TelemetryArms.evaluatedLoadCount;
    }

    public final boolean getJourney() {
        return TelemetryArms.journey;
    }

    public final void revert() {
        journey = 0;
        TelemetryArms.evaluatedLoadCount.set(0);
        return;
    }

    public final void setJourney(boolean p0) {
        journey = p0;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryGate
// ============================================================
package com.wispr.flowapp.sentry;

public abstract class TelemetryGate {
    public static final TelemetryGate$Companion Companion;

    static <clinit>() {
        Companion = TelemetryGate$Companion.$$INSTANCE;
        return;
    }

    public abstract boolean journeyEnabled() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryGateSnapshot
// ============================================================
package com.wispr.flowapp.sentry;

public final class TelemetryGateSnapshot {
    public static final int $stable;
    public static final TelemetryGateSnapshot$Companion Companion;
    private static final TelemetryGateSnapshot DISABLED;
    private static final TelemetryGateSnapshot ENABLED;
    private final boolean enabled;

    static <clinit>() {
        new TelemetryGateSnapshot$Companion(0);
        Companion = new TelemetryGateSnapshot$Companion(..);
        new TelemetryGateSnapshot(1);
        ENABLED = new TelemetryGateSnapshot(..);
        new TelemetryGateSnapshot(0);
        DISABLED = new TelemetryGateSnapshot(..);
        return;
    }

    public TelemetryGateSnapshot(boolean p0) {
        new Object();
        enabled = p0;
        return;
    }

    public static final TelemetryGateSnapshot access$getDISABLED$cp() {
        return TelemetryGateSnapshot.DISABLED;
    }

    public static final TelemetryGateSnapshot access$getENABLED$cp() {
        return TelemetryGateSnapshot.ENABLED;
    }

    public static TelemetryGateSnapshot copy$default(TelemetryGateSnapshot p0, boolean p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(enabled);
        return TelemetryGateSnapshot.copy(..);
    }

    public final boolean component1() {
        return enabled;
    }

    public final TelemetryGateSnapshot copy(boolean p0) {
        new TelemetryGateSnapshot(p0);
        return new TelemetryGateSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(enabled, enabled)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final boolean getEnabled() {
        return enabled;
    }

    public int hashCode() {
        Boolean.hashCode(enabled);
        return Boolean.hashCode(..);
    }

    public String toString() {
        sx2.q("TelemetryGateSnapshot(enabled=", ")", enabled);
        return sx2.q(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryStormCap
// ============================================================
package com.wispr.flowapp.sentry;

public final class TelemetryStormCap {
    public static final int $stable = 8;
    private final int capPerWindow;
    private final Function0 now;
    private final AtomicReference window;
    private final long windowMs;

    public TelemetryStormCap(long p0, int p1, Function0 p2) {
        p2.getClass();
        new Object();
        windowMs = p0;
        capPerWindow = p1;
        now = p2;
        new TelemetryStormCap$Window(0L, p2, 0);
        new AtomicReference(new TelemetryStormCap$Window(..));
        window = new AtomicReference(..);
        return;
    }

    public TelemetryStormCap(long p0, int p1, Function0 p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        new TelemetryStormCap(p0, v2, p1, TelemetryStormCap$1.INSTANCE);
        return;
    }

    public final boolean admit() {
      L_0:
        window.get();
        now.invoke();
        Function0.invoke(..).longValue();
        AtomicReference.get(..).getCount();
        if (if-eqz(TelemetryStormCap$Window.getCount(..))) goto L_38;
        AtomicReference.get(..).getStartMs();
        if (if-ltz(TelemetryStormCap$Window.getCount(..))) goto L_29;
      L_29:
        AtomicReference.get(..).getCount();
        TelemetryStormCap$Window.copy$default(AtomicReference.get(..), 0L, v3, TelemetryStormCap$Window.getStartMs(..), 1, 0);
      L_38:
        new TelemetryStormCap$Window(0L, v3, 1);
      L_3d:
        window.compareAndSet(AtomicReference.get(..), new TelemetryStormCap$Window(..));
        if (if-eqz(AtomicReference.compareAndSet(..))) goto L_0;
        new TelemetryStormCap$Window(..).getCount();
        if (if-gt(TelemetryStormCap$Window.getCount(..), capPerWindow)) goto L_4e;
        return 1;
      L_4e:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TemporaryErrorCardCounters
// ============================================================
package com.wispr.flowapp.sentry;

public final class TemporaryErrorCardCounters {
    public static final int $stable = 0;
    public static final String COUNTER_SERVICE_NOT_RUNNING_CTA_CLICK = "android.error_card.service_not_running_cta_click";
    public static final TemporaryErrorCardCounters INSTANCE = null;
    public static final String VERSION = "2026-03-21-error-card-monitoring";

    static <clinit>() {
        new TemporaryErrorCardCounters();
        INSTANCE = new TemporaryErrorCardCounters(..);
        return;
    }

    private TemporaryErrorCardCounters() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TemporaryInsertionCounters
// ============================================================
package com.wispr.flowapp.sentry;

public final class TemporaryInsertionCounters {
    public static final int $stable = 0;
    public static final String COUNTER_ALLOWED_ON_UNKNOWN_FOCUS = "android.insert.allowed_on_unknown_focus";
    public static final String COUNTER_BLOCKED_ON_CLEARED_FOCUS = "android.insert.blocked_on_cleared_focus";
    public static final String COUNTER_BLOCKED_ON_UNKNOWN_FOCUS = "android.insert.blocked_on_unknown_focus";
    public static final String COUNTER_COMMIT_TEXT_SILENT_FAILURE = "android.insert.commit_text_silent_failure";
    public static final String COUNTER_DUPLICATE_INSERTION_PREVENTED = "android.insert.duplicate_insertion_prevented";
    public static final String COUNTER_INPUT_NOT_SYSTEM_FOCUS = "android.insert.input_not_system_focus";
    public static final String COUNTER_RETRY_SUCCESS = "android.insert.retry_success";
    public static final String COUNTER_SILENT_FAILURE_RECOVERY = "android.insert.silent_failure_recovery";
    public static final TemporaryInsertionCounters INSTANCE = null;
    public static final String VERSION = "2026-02-18-second-dictation-monitoring";

    static <clinit>() {
        new TemporaryInsertionCounters();
        INSTANCE = new TemporaryInsertionCounters(..);
        return;
    }

    private TemporaryInsertionCounters() {
        new Object();
        return;
    }

    public final String counterNameForFailure(InputAccessibilityService$InsertTextFailureReason p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(TemporaryInsertionCounters$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_10;
        return 0;
      L_10:
        return "android.insert.input_not_system_focus";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TerminalBooking
// ============================================================
package com.wispr.flowapp.sentry;

public final class TerminalBooking extends Enum {
    private static final qm1 $ENTRIES;
    private static final TerminalBooking[] $VALUES;
    public static final TerminalBooking ALREADY_BOOKED;
    public static final TerminalBooking BOOKED;
    public static final TerminalBooking NOT_OWNED;

    private static final TerminalBooking[] $values() {
        return v0;
    }

    static <clinit>() {
        new TerminalBooking("BOOKED", 0);
        BOOKED = new TerminalBooking(..);
        new TerminalBooking("ALREADY_BOOKED", 1);
        ALREADY_BOOKED = new TerminalBooking(..);
        new TerminalBooking("NOT_OWNED", 2);
        NOT_OWNED = new TerminalBooking(..);
        TerminalBooking.$values();
        $VALUES = TerminalBooking.$values(..);
        a.a(TerminalBooking.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private TerminalBooking(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return TerminalBooking.$ENTRIES;
    }

    public static TerminalBooking valueOf(String p0) {
        Enum.valueOf(TerminalBooking.class, p0);
        return Enum.valueOf(..);
    }

    public static TerminalBooking[] values() {
        TerminalBooking.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TextInsertionMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class TextInsertionMetrics {
    public static final int $stable = 0;
    public static final TextInsertionMetrics INSTANCE = null;
    private static final Set KNOWN_VARIANTS = null;
    private static final String METRIC_OUTCOME = "android.text_insertion.outcome";
    public static final String OUTCOME_BRIDGE_FAILURE = "bridge_failure";
    public static final String OUTCOME_CLIPBOARD_FALLBACK = "clipboard_fallback";
    public static final String OUTCOME_SUCCESS = "success";
    public static final String VARIANT_NONE = "none";
    private static final String VARIANT_OTHER = "other";

    static <clinit>() {
        new TextInsertionMetrics();
        INSTANCE = new TextInsertionMetrics(..);
        yp.P(TextInsertionMetrics.<init>(..));
        KNOWN_VARIANTS = yp.P(..);
        return;
    }

    private TextInsertionMetrics() {
        new Object();
        return;
    }

    public final Map buildOutcomeTags(String p0, String p1, String p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        new MapBuilder(..).put("outcome_class", p0);
        TextInsertionMetrics.KNOWN_VARIANTS.contains(p1);
        if (if-eqz(Set.contains(..))) goto L_1c;
      L_1c:
      L_1d:
        if (if-nez(0)) goto L_21;
      L_21:
        new MapBuilder(..).put("experiment_variant", "other");
        new MapBuilder(..).put("device_manufacturer", p2);
        String.valueOf(p3);
        new MapBuilder(..).put("is_internal_user", String.valueOf(..));
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final void emitOutcome(String p0, String p1, String p2, boolean p3) {
        xp5.w(p0, p1, p2);
        TextInsertionMetrics.buildOutcomeTags(p0, p1, p2, p3);
        SentryStandardTagsKt.emitSentryCount("android.text_insertion.outcome", TextInsertionMetrics.buildOutcomeTags(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TlsMetrics
// ============================================================
package com.wispr.flowapp.sentry;

public final class TlsMetrics {
    public static final int $stable = 0;
    public static final TlsMetrics INSTANCE = null;
    private static final String METRIC_HANDSHAKE = "android.tls.handshake";

    static <clinit>() {
        new TlsMetrics();
        INSTANCE = new TlsMetrics(..);
        return;
    }

    private TlsMetrics() {
        new Object();
        return;
    }

    public final Map buildHandshakeTags(String p0, String p1, String p2, String p3, String p4, int p5, int p6, String p7) {
        g.A(p0, p1, p2, p3, p4);
        p7.getClass();
        new Pair("transport", p0);
        new Pair("host_class", p1);
        new Pair("outcome", p2);
        new Pair("issuer", p3);
        new Pair("tls_version", p4);
        String.valueOf(p5);
        new Pair("sample_rate_bps", String.valueOf(..));
        String.valueOf(p6);
        new Pair("android_version", String.valueOf(..));
        new Pair("app_version", p7);
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public void onHandshake(String p0, String p1, String p2, String p3, String p4, int p5) {
        g.A(p0, p1, p2, p3, p4);
        TlsMetrics.buildHandshakeTags(p0, p1, p2, p3, p4, p5, Build$VERSION.SDK_INT, "2.8.7");
        SentryStandardTagsKt.emitSentryCount("android.tls.handshake", TlsMetrics.buildHandshakeTags(..));
        return;
        KotlinExtensionKt.tag(this);
        "android.tls.handshake".getMessage();
        db0.x("tls telemetry emit failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), "android.tls.handshake");
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TracingFallbackReason
// ============================================================
package com.wispr.flowapp.sentry;

public final class TracingFallbackReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final TracingFallbackReason[] $VALUES;
    public static final TracingFallbackReason AUTH_ERROR;
    public static final TracingFallbackReason HANDSHAKE_FAIL;
    public static final TracingFallbackReason PONG_TIMEOUT;
    public static final TracingFallbackReason SERVER_ERROR;
    public static final TracingFallbackReason TIMEOUT;
    public static final TracingFallbackReason WEBSOCKET_ERROR;
    private final String key;

    private static final TracingFallbackReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new TracingFallbackReason("HANDSHAKE_FAIL", 0, "handshake_fail");
        HANDSHAKE_FAIL = new TracingFallbackReason(..);
        new TracingFallbackReason("WEBSOCKET_ERROR", 1, "websocket_error");
        WEBSOCKET_ERROR = new TracingFallbackReason(..);
        new TracingFallbackReason("PONG_TIMEOUT", 2, "pong_timeout");
        PONG_TIMEOUT = new TracingFallbackReason(..);
        new TracingFallbackReason("SERVER_ERROR", 3, "server_error");
        SERVER_ERROR = new TracingFallbackReason(..);
        new TracingFallbackReason("AUTH_ERROR", 4, "auth_error");
        AUTH_ERROR = new TracingFallbackReason(..);
        new TracingFallbackReason("TIMEOUT", 5, "timeout");
        TIMEOUT = new TracingFallbackReason(..);
        TracingFallbackReason.$values();
        $VALUES = TracingFallbackReason.$values(..);
        a.a(TracingFallbackReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private TracingFallbackReason(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return TracingFallbackReason.$ENTRIES;
    }

    public static TracingFallbackReason valueOf(String p0) {
        Enum.valueOf(TracingFallbackReason.class, p0);
        return Enum.valueOf(..);
    }

    public static TracingFallbackReason[] values() {
        TracingFallbackReason.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TransactionHandle
// ============================================================
package com.wispr.flowapp.sentry;

public final class TransactionHandle {
    public static final int $stable = 8;
    private final h1 span;
    private final String transactionId;

    public TransactionHandle(String p0, h1 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        transactionId = p0;
        span = p1;
        return;
    }

    public static TransactionHandle copy$default(TransactionHandle p0, String p1, h1 p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(transactionId, span);
        return TransactionHandle.copy(..);
    }

    public final String component1() {
        return transactionId;
    }

    public final h1 component2() {
        return span;
    }

    public final TransactionHandle copy(String p0, h1 p1) {
        p0.getClass();
        p1.getClass();
        new TransactionHandle(p0, p1);
        return new TransactionHandle(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(transactionId, transactionId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(span, span);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final h1 getSpan() {
        return span;
    }

    public final String getTransactionId() {
        return transactionId;
    }

    public int hashCode() {
        transactionId.hashCode();
        span.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TransactionHandle(transactionId=");
        new StringBuilder(..).append(transactionId);
        new StringBuilder(..).append(", span=");
        new StringBuilder(..).append(span);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppClass_019 (orig: a)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.sentry.AppClass_019
package com.wispr.flowapp.sentry;

public final class AppClass_019 /* orig: a */ {
    public final Object invoke() {
        AppLivenessCoordinator$onFlagsLoaded$1.f();
        Integer.valueOf(AppLivenessCoordinator$onFlagsLoaded$1.f(..));
        return Integer.valueOf(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppClass_020 (orig: b)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.sentry.AppClass_020
package com.wispr.flowapp.sentry;

public final class AppClass_020 /* orig: b */ {
    public final Object apply(Object p0) {
        BubbleVisibilityDailyStore.c(p0);
        return BubbleVisibilityDailyStore.c(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppClass_021 (orig: c)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.sentry.AppClass_021
package com.wispr.flowapp.sentry;

public final class AppClass_021 /* orig: c */ {
    public final int a;
    public boolean b;
    public long c;

    public c(int p0) {
        a = p0;
        new Object();
        return;
    }

    public final Object apply(Object p0) {
        BubbleVisibilityDailyStore.e(b, c, v2, p0);
        return BubbleVisibilityDailyStore.e(..);
        BubbleVisibilityDailyStore.g(b, c, v2, p0);
        return BubbleVisibilityDailyStore.g(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppClass_022 (orig: d)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.sentry.AppClass_022
package com.wispr.flowapp.sentry;

public final class AppClass_022 /* orig: d */ {
    public JSONObject a;

    public final Object apply(Object p0) {
        BubbleVisibilityDailyStore.f(a, p0);
        return BubbleVisibilityDailyStore.f(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppClass_023 (orig: e)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.sentry.AppClass_023
package com.wispr.flowapp.sentry;

public final class AppClass_023 /* orig: e */ {
    public long a;

    public final Object apply(Object p0) {
        BubbleVisibilityDailyStore.d(a, v1, p0);
        return BubbleVisibilityDailyStore.d(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot
// ============================================================
package com.wispr.flowapp.sentry;

public final class AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot {
    public static final int $stable;
    private final String description;
    private final int importance;
    private final int pid;
    private final String processName;
    private final long pssKb;
    private final int reason;
    private final long rssKb;
    private final long timestamp;

    public AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot(int p0, int p1, long p2, String p3, String p4, int p5, long p6, long p7) {
        new Object();
        reason = p0;
        importance = p1;
        timestamp = p2;
        description = p3;
        processName = p4;
        pid = p5;
        pssKb = p6;
        rssKb = p7;
        return;
    }

    public AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot(int p0, int p1, long p2, String p3, String p4, int p5, long p6, long p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(0)) goto L_13;
      L_13:
      L_15:
        if (if-eqz(p8)) goto L_25;
      L_25:
      L_31:
        new AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot(p0, p1, p2, v6, p3, p4, p5, p6, v11, p7, v13);
        return;
    }

    public static AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot copy$default(AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot p0, int p1, int p2, long p3, String p4, String p5, int p6, long p7, long p8, int p9, Object p10) {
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
        p0.copy(reason, importance, timestamp, processName, description, processName, pid, pssKb, v11, rssKb, p10);
        return AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot.copy(..);
    }

    public final int component1() {
        return reason;
    }

    public final int component2() {
        return importance;
    }

    public final long component3() {
        return timestamp;
    }

    public final String component4() {
        return description;
    }

    public final String component5() {
        return processName;
    }

    public final int component6() {
        return pid;
    }

    public final long component7() {
        return pssKb;
    }

    public final long component8() {
        return rssKb;
    }

    public final AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot copy(int p0, int p1, long p2, String p3, String p4, int p5, long p6, long p7) {
        new AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot(p0, p1, p2, v4, p3, p4, p5, p6, v9, p7, v11);
        return new AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(reason, reason)) goto L_13;
        return 0;
      L_13:
        if (if-eq(importance, importance)) goto L_1a;
        return 0;
      L_1a:
        if (if-eqz(importance)) goto L_23;
        return 0;
      L_23:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_2e;
        return 0;
      L_2e:
        Intrinsics.c(processName, processName);
        if (if-nez(Intrinsics.c(..))) goto L_39;
        return 0;
      L_39:
        if (if-eq(pid, pid)) goto L_40;
        return 0;
      L_40:
        if (if-eqz(pid)) goto L_49;
        return 0;
      L_49:
        if (if-eqz(rssKb)) goto L_52;
        return 0;
      L_52:
        return 1;
    }

    public final String getDescription() {
        return description;
    }

    public final int getImportance() {
        return importance;
    }

    public final int getPid() {
        return pid;
    }

    public final String getProcessName() {
        return processName;
    }

    public final long getPssKb() {
        return pssKb;
    }

    public final int getReason() {
        return reason;
    }

    public final long getRssKb() {
        return rssKb;
    }

    public final long getTimestamp() {
        return timestamp;
    }

    public int hashCode() {
        Integer.hashCode(reason);
        sx2.a(importance, Integer.hashCode(..), 31);
        sx2.b(sx2.a(..), 31, timestamp, v3);
        if (if-nez(description)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        if (if-nez(processName)) goto L_27;
      L_27:
        processName.hashCode();
      L_2b:
        sx2.a(pid, sx2.b(..), 31);
        sx2.b(sx2.a(..), 31, pssKb, String.hashCode(..));
        Long.hashCode(rssKb, pssKb);
        return Long.hashCode(..);
    }

    public String toString() {
        sx2.x("ExitInfoSnapshot(reason=", reason, importance, ", importance=", ", timestamp=");
        sx2.x(..).append(timestamp, v3);
        sx2.x(..).append(", description=");
        sx2.x(..).append(description);
        sx2.x(..).append(", processName=");
        sx2.x(..).append(processName);
        sx2.x(..).append(", pid=");
        sx2.x(..).append(pid);
        g.C(sx2.x(..), ", pssKb=", pssKb, v8, ", rssKb=");
        sx2.l(rssKb, v10, ")", sx2.x(..));
        return sx2.l(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination
// ============================================================
package com.wispr.flowapp.sentry;

public final class AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination {
    public static final int $stable;
    private final String description;
    private final long durationMs;
    private final long exitTimestampMs;
    private final int importance;
    private final long pssKb;
    private final int reasonCode;
    private final String reasonName;
    private final long rssKb;
    private final long serviceStartedAtMs;
    private final long timeSinceExitMs;

    public AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(long p0, long p1, long p2, long p3, int p4, String p5, int p6, String p7, long p8, long p9) {
        p5.getClass();
        new Object();
        serviceStartedAtMs = p0;
        exitTimestampMs = p1;
        durationMs = p2;
        timeSinceExitMs = p3;
        reasonCode = p4;
        reasonName = p5;
        importance = p6;
        description = p7;
        pssKb = p8;
        rssKb = p9;
        return;
    }

    public AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(long p0, long p1, long p2, long p3, int p4, String p5, int p6, String p7, long p8, long p9, int p10, DefaultConstructorMarker p11) {
        if (if-eqz(v1)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(p10)) goto L_26;
      L_13:
      L_26:
      L_29:
        new AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(p0, v6, p1, v8, p2, v10, p3, v12, p4, p5, p6, p7, p8, v18, p9);
        return;
    }

    public static AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination copy$default(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination p0, long p1, long p2, long p3, long p4, int p5, String p6, int p7, String p8, long p9, long p10, int p11, Object p12) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v4)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v6)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v8)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v10)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v11)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v12)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v13)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v14)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(p11)) goto L_74;
      L_61:
      L_74:
      L_79:
        p0.copy(p1, p2, p2, p3, p3, p4, p4, p5, p5, p6, p7, p8, p9, p10, p10);
        return AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.copy(..);
    }

    public final long component1() {
        return serviceStartedAtMs;
    }

    public final long component10() {
        return rssKb;
    }

    public final long component2() {
        return exitTimestampMs;
    }

    public final long component3() {
        return durationMs;
    }

    public final long component4() {
        return timeSinceExitMs;
    }

    public final int component5() {
        return reasonCode;
    }

    public final String component6() {
        return reasonName;
    }

    public final int component7() {
        return importance;
    }

    public final String component8() {
        return description;
    }

    public final long component9() {
        return pssKb;
    }

    public final AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination copy(long p0, long p1, long p2, long p3, int p4, String p5, int p6, String p7, long p8, long p9) {
        p5.getClass();
        new AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(p0, v2, p1, v4, p2, v6, p3, v8, p4, p5, p6, p7, p8, v14, p9);
        return new AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        if (if-eqz(v1)) goto L_1e;
        return 0;
      L_1e:
        if (if-eqz(v1)) goto L_27;
        return 0;
      L_27:
        if (if-eqz(v1)) goto L_30;
        return 0;
      L_30:
        if (if-eq(reasonCode, reasonCode)) goto L_37;
        return 0;
      L_37:
        Intrinsics.c(reasonName, reasonName);
        if (if-nez(Intrinsics.c(..))) goto L_42;
        return 0;
      L_42:
        if (if-eq(importance, importance)) goto L_49;
        return 0;
      L_49:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_54;
        return 0;
      L_54:
        if (if-eqz(Intrinsics.c(..))) goto L_5d;
        return 0;
      L_5d:
        if (if-eqz(rssKb)) goto L_66;
        return 0;
      L_66:
        return 1;
    }

    public final String getDescription() {
        return description;
    }

    public final long getDurationMs() {
        return durationMs;
    }

    public final long getExitTimestampMs() {
        return exitTimestampMs;
    }

    public final int getImportance() {
        return importance;
    }

    public final long getPssKb() {
        return pssKb;
    }

    public final int getReasonCode() {
        return reasonCode;
    }

    public final String getReasonName() {
        return reasonName;
    }

    public final long getRssKb() {
        return rssKb;
    }

    public final long getServiceStartedAtMs() {
        return serviceStartedAtMs;
    }

    public final long getTimeSinceExitMs() {
        return timeSinceExitMs;
    }

    public int hashCode() {
        Long.hashCode(serviceStartedAtMs, v1);
        sx2.b(Long.hashCode(..), 31, exitTimestampMs, v3);
        sx2.b(sx2.b(..), 31, durationMs, v3);
        sx2.b(sx2.b(..), 31, timeSinceExitMs, v3);
        sx2.a(reasonCode, sx2.b(..), 31);
        xp5.f(sx2.a(..), reasonName, 31);
        sx2.a(importance, xp5.f(..), 31);
        if (if-nez(description)) goto L_33;
      L_33:
        0.hashCode();
      L_37:
        sx2.b(sx2.a(..), 31, pssKb, v3);
        Long.hashCode(rssKb, pssKb);
        return Long.hashCode(..);
    }

    public String toString() {
        xp5.p(serviceStartedAtMs, v2, "UnexpectedTermination(serviceStartedAtMs=", ", exitTimestampMs=");
        xp5.p(..).append(exitTimestampMs, v4);
        g.C(xp5.p(..), ", durationMs=", durationMs, v6, ", timeSinceExitMs=");
        xp5.p(..).append(timeSinceExitMs, v8);
        xp5.p(..).append(", reasonCode=");
        xp5.p(..).append(reasonCode);
        xp5.p(..).append(", reasonName=");
        xp5.p(..).append(reasonName);
        xp5.p(..).append(", importance=");
        xp5.p(..).append(importance);
        xp5.p(..).append(", description=");
        xp5.p(..).append(description);
        xp5.p(..).append(", pssKb=");
        xp5.p(..).append(pssKb, ", timeSinceExitMs=");
        xp5.p(..).append(", rssKb=");
        xp5.p(..).append(rssKb, v14);
        xp5.p(..).append(")");
        xp5.p(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$CompletedDay
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$CompletedDay {
    private final String day;
    private final BubbleDeviceCounters device;
    private final String emittedVia;
    private final List rows;
    private final DeviceStateSnapshot snapshot;

    public AppLivenessCoordinator$CompletedDay(String p0, String p1, List p2, BubbleDeviceCounters p3, DeviceStateSnapshot p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        day = p0;
        emittedVia = p1;
        rows = p2;
        device = p3;
        snapshot = p4;
        return;
    }

    public static AppLivenessCoordinator$CompletedDay copy$default(AppLivenessCoordinator$CompletedDay p0, String p1, String p2, List p3, BubbleDeviceCounters p4, DeviceStateSnapshot p5, int p6, Object p7) {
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
        p0.copy(day, emittedVia, rows, device, snapshot);
        return AppLivenessCoordinator$CompletedDay.copy(..);
    }

    public final String component1() {
        return day;
    }

    public final String component2() {
        return emittedVia;
    }

    public final List component3() {
        return rows;
    }

    public final BubbleDeviceCounters component4() {
        return device;
    }

    public final DeviceStateSnapshot component5() {
        return snapshot;
    }

    public final AppLivenessCoordinator$CompletedDay copy(String p0, String p1, List p2, BubbleDeviceCounters p3, DeviceStateSnapshot p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new AppLivenessCoordinator$CompletedDay(p0, p1, p2, p3, p4);
        return new AppLivenessCoordinator$CompletedDay(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(day, day);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(emittedVia, emittedVia);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(rows, rows);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(device, device);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(snapshot, snapshot);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final String getDay() {
        return day;
    }

    public final BubbleDeviceCounters getDevice() {
        return device;
    }

    public final String getEmittedVia() {
        return emittedVia;
    }

    public final List getRows() {
        return rows;
    }

    public final DeviceStateSnapshot getSnapshot() {
        return snapshot;
    }

    public int hashCode() {
        day.hashCode();
        xp5.f(String.hashCode(..), emittedVia, 31);
        xp5.d(xp5.f(..), 31, rows);
        device.hashCode();
        if (if-nez(snapshot)) goto L_23;
      L_23:
        0.hashCode();
      L_27:
        return BubbleDeviceCounters.hashCode(..);
    }

    public String toString() {
        g.m("CompletedDay(day=", day, ", emittedVia=", emittedVia, ", rows=");
        g.m(..).append(rows);
        g.m(..).append(", device=");
        g.m(..).append(device);
        g.m(..).append(", snapshot=");
        g.m(..).append(snapshot);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$lifecycleObserver$1
// ============================================================
package com.wispr.flowapp.sentry;

public final class AppLivenessCoordinator$lifecycleObserver$1 {
    public AppLivenessCoordinator$lifecycleObserver$1() {
        new Object();
        return;
    }

    public static final void access$log(AppLivenessCoordinator$lifecycleObserver$1 p0, Throwable p1) {
        p0.log(p1);
        return;
    }

    private final void log(Throwable p0) {
        p0.getMessage();
        db0.y("lifecycle transition failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", p0);
        return;
    }

    public void onCreate(ec3 p0) {
        DefaultLifecycleObserver.onCreate(p0);
        return;
    }

    public void onDestroy(ec3 p0) {
        DefaultLifecycleObserver.onDestroy(p0);
        return;
    }

    public void onPause(ec3 p0) {
        DefaultLifecycleObserver.onPause(p0);
        return;
    }

    public void onResume(ec3 p0) {
        DefaultLifecycleObserver.onResume(p0);
        return;
    }

    public void onStart(ec3 p0) {
        p0.getClass();
        AppLivenessCoordinator.access$getSuspended$p();
        AtomicBoolean.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_e;
        return;
      L_e:
        AppLivenessCoordinator.access$getScope$p();
        new AppLivenessCoordinator$lifecycleObserver$1$onStart$1(this, 0);
        BuildersKt.d(AppLivenessCoordinator.access$getScope$p(..), 0, 0, new AppLivenessCoordinator$lifecycleObserver$1$onStart$1(..), 3);
        return;
    }

    public void onStop(ec3 p0) {
        p0.getClass();
        AppLivenessCoordinator.access$getSuspended$p();
        AtomicBoolean.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_e;
        return;
      L_e:
        AppLivenessCoordinator.access$getScope$p();
        new AppLivenessCoordinator$lifecycleObserver$1$onStop$1(this, 0);
        BuildersKt.d(AppLivenessCoordinator.access$getScope$p(..), 0, 0, new AppLivenessCoordinator$lifecycleObserver$1$onStop$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$lifecycleObserver$1$onStart$1
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$lifecycleObserver$1$onStart$1 extends SuspendLambda {
    private Object L$0;
    int label;
    final AppLivenessCoordinator$lifecycleObserver$1 this$0;

    public AppLivenessCoordinator$lifecycleObserver$1$onStart$1(AppLivenessCoordinator$lifecycleObserver$1 p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$lifecycleObserver$1$onStart$1(this$0, p1);
        L$0 = p0;
        return new AppLivenessCoordinator$lifecycleObserver$1$onStart$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$lifecycleObserver$1$onStart$1.invoke(p0, p1);
        return AppLivenessCoordinator$lifecycleObserver$1$onStart$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$lifecycleObserver$1$onStart$1.create(p0, p1);
        AppLivenessCoordinator$lifecycleObserver$1$onStart$1.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$lifecycleObserver$1$onStart$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_35;
        b.b(p0);
        AppLivenessCoordinator.access$sampleBound(AppLivenessCoordinator.INSTANCE);
        AppLivenessCoordinator.access$maybeRollOver(AppLivenessCoordinator.INSTANCE);
        AppLivenessCoordinator.access$persist-d1pmJ48(AppLivenessCoordinator.INSTANCE);
        Result.a(AppLivenessCoordinator.access$persist-d1pmJ48(..));
        b.a(Result.a(..));
      L_27:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_32;
        AppLivenessCoordinator$lifecycleObserver$1.access$log(this$0, Result.b(..));
      L_32:
        return Unit.a;
      L_35:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$lifecycleObserver$1$onStop$1
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$lifecycleObserver$1$onStop$1 extends SuspendLambda {
    private Object L$0;
    int label;
    final AppLivenessCoordinator$lifecycleObserver$1 this$0;

    public AppLivenessCoordinator$lifecycleObserver$1$onStop$1(AppLivenessCoordinator$lifecycleObserver$1 p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$lifecycleObserver$1$onStop$1(this$0, p1);
        L$0 = p0;
        return new AppLivenessCoordinator$lifecycleObserver$1$onStop$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$lifecycleObserver$1$onStop$1.invoke(p0, p1);
        return AppLivenessCoordinator$lifecycleObserver$1$onStop$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$lifecycleObserver$1$onStop$1.create(p0, p1);
        AppLivenessCoordinator$lifecycleObserver$1$onStop$1.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$lifecycleObserver$1$onStop$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_32;
        b.b(p0);
        AppLivenessCoordinator.access$sampleBound(AppLivenessCoordinator.INSTANCE);
        AppLivenessCoordinator.access$persist-d1pmJ48(AppLivenessCoordinator.INSTANCE);
        Result.a(AppLivenessCoordinator.access$persist-d1pmJ48(..));
        b.a(Result.a(..));
      L_24:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_2f;
        AppLivenessCoordinator$lifecycleObserver$1.access$log(this$0, Result.b(..));
      L_2f:
        return Unit.a;
      L_32:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$onFlagsLoaded$1
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$onFlagsLoaded$1 extends SuspendLambda {
    private Object L$0;
    int label;

    public AppLivenessCoordinator$onFlagsLoaded$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public static int f() {
        AppLivenessCoordinator$onFlagsLoaded$1.invokeSuspend$lambda$0$0();
        return AppLivenessCoordinator$onFlagsLoaded$1.invokeSuspend$lambda$0$0(..);
    }

    private static final int invokeSuspend$lambda$0$0() {
        AppLivenessCoordinator.access$getResolveDailyVariant$p();
        Function0.invoke();
        BubbleVisibilityDailySampling.variantToBps(Function0.invoke(..));
        return BubbleVisibilityDailySampling.variantToBps(..);
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$onFlagsLoaded$1(p1);
        L$0 = p0;
        return new AppLivenessCoordinator$onFlagsLoaded$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$onFlagsLoaded$1.invoke(p0, p1);
        return AppLivenessCoordinator$onFlagsLoaded$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$onFlagsLoaded$1.create(p0, p1);
        AppLivenessCoordinator$onFlagsLoaded$1.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$onFlagsLoaded$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_6e;
        b.b(p0);
        FeatureFlagsState.INSTANCE.isLoaded();
        FeatureFlagsState.INSTANCE.getLoadCount();
        new Object();
        BubbleVisibilityDailyArm.INSTANCE.refresh(FeatureFlagsState.isLoaded(..), FeatureFlagsState.getLoadCount(..), new Object(..));
        AppLivenessCoordinator.access$drainPendingEmits-d1pmJ48(AppLivenessCoordinator.INSTANCE);
        AppLivenessCoordinator.access$currentUserId(AppLivenessCoordinator.INSTANCE);
        BubbleVisibilityDailyArm.INSTANCE.getVariantBps();
        if (if-nez(AppLivenessCoordinator.access$currentUserId(..))) goto L_3a;
        if (if-eqz(BubbleVisibilityDailyArm.getVariantBps(..))) goto L_38;
      L_38:
      L_3a:
        BubbleVisibilityDailySampling.shouldEmit(AppLivenessCoordinator.access$currentUserId(..), 0);
      L_40:
        AppLivenessCoordinator.access$getSuspended$p();
        FeatureFlagsState.INSTANCE.isLoaded();
        if (if-eqz(FeatureFlagsState.isLoaded(..))) goto L_4d;
        if (if-nez(BubbleVisibilityDailySampling.shouldEmit(..))) goto L_4d;
      L_4d:
        AtomicBoolean.set(1);
        b.a(Unit.a);
      L_5a:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_6b;
        Result.b(..).getMessage();
        db0.y("onFlagsLoaded failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_6b:
        return Unit.a;
      L_6e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$onServiceBoundChanged$1
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$onServiceBoundChanged$1 extends SuspendLambda {
    final boolean $bound;
    int label;

    public AppLivenessCoordinator$onServiceBoundChanged$1(boolean p0, nv0 p1) {
        $bound = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$onServiceBoundChanged$1($bound, p1);
        return new AppLivenessCoordinator$onServiceBoundChanged$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$onServiceBoundChanged$1.invoke(p0, p1);
        return AppLivenessCoordinator$onServiceBoundChanged$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$onServiceBoundChanged$1.create(p0, p1);
        AppLivenessCoordinator$onServiceBoundChanged$1.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$onServiceBoundChanged$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_17;
        b.b(p0);
        SystemClock.elapsedRealtime();
        BubbleVisibilityDailyStore.INSTANCE.sampleServiceBound($bound, SystemClock.elapsedRealtime(..), v1);
        return Unit.a;
      L_17:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$requestFlush$1
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$requestFlush$1 extends SuspendLambda {
    private Object L$0;
    int label;

    public AppLivenessCoordinator$requestFlush$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$requestFlush$1(p1);
        L$0 = p0;
        return new AppLivenessCoordinator$requestFlush$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$requestFlush$1.invoke(p0, p1);
        return AppLivenessCoordinator$requestFlush$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$requestFlush$1.create(p0, p1);
        AppLivenessCoordinator$requestFlush$1.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$requestFlush$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_3b;
        b.b(p0);
        AppLivenessCoordinator.access$sampleBound(AppLivenessCoordinator.INSTANCE);
        AppLivenessCoordinator.access$maybeRollOver(AppLivenessCoordinator.INSTANCE);
        AppLivenessCoordinator.access$persist-d1pmJ48(AppLivenessCoordinator.INSTANCE);
        Result.a(AppLivenessCoordinator.access$persist-d1pmJ48(..));
        b.a(Result.a(..));
      L_27:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_38;
        Result.b(..).getMessage();
        db0.y("requestFlush failed: ", Throwable.getMessage(..), "AppLivenessCoordinator", Result.b(..));
      L_38:
        return Unit.a;
      L_3b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$start$1
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$start$1 extends SuspendLambda {
    int label;

    public AppLivenessCoordinator$start$1(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$start$1(p1);
        return new AppLivenessCoordinator$start$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$start$1.invoke(p0, p1);
        return AppLivenessCoordinator$start$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$start$1.create(p0, p1);
        AppLivenessCoordinator$start$1.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$start$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_11;
        b.b(p0);
        AppLivenessCoordinator.access$reconcileOnStart-d1pmJ48(AppLivenessCoordinator.INSTANCE);
        return Unit.a;
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AppLivenessCoordinator$start$2
// ============================================================
package com.wispr.flowapp.sentry;

final class AppLivenessCoordinator$start$2 extends SuspendLambda {
    private Object L$0;
    int label;

    public AppLivenessCoordinator$start$2(nv0 p0) {
        new SuspendLambda(2, p0);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AppLivenessCoordinator$start$2(p1);
        L$0 = p0;
        return new AppLivenessCoordinator$start$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        AppLivenessCoordinator$start$2.invoke(p0, p1);
        return AppLivenessCoordinator$start$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AppLivenessCoordinator$start$2.create(p0, p1);
        AppLivenessCoordinator$start$2.invokeSuspend(Unit.a);
        return AppLivenessCoordinator$start$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_18;
        if (if-ne(label, 1)) goto L_11;
        b.b(p0);
      L_11:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(p0);
      L_1b:
        CoroutineScopeKt.d(L$0);
        if (if-eqz(CoroutineScopeKt.d(..))) goto L_35;
        L$0 = L$0;
        label = 1;
        DelayKt.b(300000L, v5, 0);
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_2f;
        return CoroutineSingletons.d;
      L_2f:
        AppLivenessCoordinator.access$onLivenessTick-d1pmJ48(AppLivenessCoordinator.INSTANCE);
      L_35:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AudioAfterCommit$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class AudioAfterCommit$Companion {
    private AudioAfterCommit$Companion() {
        new Object();
        return;
    }

    public AudioAfterCommit$Companion(DefaultConstructorMarker p0) {
        new AudioAfterCommit$Companion();
        return;
    }

    public static AudioAfterCommit from$default(AudioAfterCommit$Companion p0, long p1, Long p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.from(p1, v2, p2, 0);
        return AudioAfterCommit$Companion.from(..);
    }

    public final AudioAfterCommit from(long p0, Long p1, boolean p2) {
        if (if-gtz(this)) goto L_1c;
        Long.valueOf(0L, v8);
        new AudioAfterCommit(0L, v11, Long.valueOf(..), "none", p2);
        return new AudioAfterCommit(..);
      L_1c:
        if (if-nez(p1)) goto L_29;
        new AudioAfterCommit(v5, v6, 0, "unknown", p2);
        return new AudioAfterCommit(..);
      L_29:
        p1.longValue();
        if (if-gez(this)) goto L_32;
      L_32:
        Math.min(p0, v1, 0, 0L);
        if (if-ltz(this)) goto L_40;
      L_3e:
      L_40:
        if (if-lez("pre_release")) goto L_47;
      L_47:
      L_4a:
        Long.valueOf(p0, v1);
        new AudioAfterCommit(v5, v6, Long.valueOf(..), "pre_release", p2);
        return new AudioAfterCommit(..);
    }

    public final AudioAfterCommit pending(boolean p0) {
        new AudioAfterCommit(0L, v2, 0, "pending", p0);
        return new AudioAfterCommit(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.AuthStorageMetrics$Group
// ============================================================
package com.wispr.flowapp.sentry;

final class AuthStorageMetrics$Group extends Enum {
    private static final qm1 $ENTRIES;
    private static final AuthStorageMetrics$Group[] $VALUES;
    public static final AuthStorageMetrics$Group MIGRATION;
    public static final AuthStorageMetrics$Group SESSION;
    private final int capPerWindow;
    private final String tag;

    private static final AuthStorageMetrics$Group[] $values() {
        return v0;
    }

    static <clinit>() {
        new AuthStorageMetrics$Group("MIGRATION", 0, "migration", 4);
        MIGRATION = new AuthStorageMetrics$Group(..);
        new AuthStorageMetrics$Group("SESSION", 1, "session", 30);
        SESSION = new AuthStorageMetrics$Group(..);
        AuthStorageMetrics$Group.$values();
        $VALUES = AuthStorageMetrics$Group.$values(..);
        a.a(AuthStorageMetrics$Group.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private AuthStorageMetrics$Group(String p0, int p1, String p2, int p3) {
        new Enum(p0, p1);
        tag = p2;
        capPerWindow = p3;
        return;
    }

    public static qm1 getEntries() {
        return AuthStorageMetrics$Group.$ENTRIES;
    }

    public static AuthStorageMetrics$Group valueOf(String p0) {
        Enum.valueOf(AuthStorageMetrics$Group.class, p0);
        return Enum.valueOf(..);
    }

    public static AuthStorageMetrics$Group[] values() {
        AuthStorageMetrics$Group.$VALUES.clone();
        return Object.clone(..);
    }

    public final int getCapPerWindow() {
        return capPerWindow;
    }

    public final String getTag() {
        return tag;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleAppCounters$Companion
// ============================================================
package com.wispr.flowapp.sentry;

final class BubbleAppCounters$Companion {
    private BubbleAppCounters$Companion() {
        new Object();
        return;
    }

    public BubbleAppCounters$Companion(DefaultConstructorMarker p0) {
        new BubbleAppCounters$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1 {
    public BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getValue();
        Map$Entry.getValue(..).getFocusEligible();
        AtomicLong.get();
        Long.valueOf(AtomicLong.get(..), v1);
        p0.getValue();
        Map$Entry.getValue(..).getFocusEligible();
        AtomicLong.get();
        Long.valueOf(AtomicLong.get(..), p1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2
// ============================================================
package com.wispr.flowapp.sentry;

public final class BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2 {
    public BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2() {
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        p1.getValue();
        Map$Entry.getValue(..).failTotal();
        Long.valueOf(BubbleAppCounters.failTotal(..), v1);
        p0.getValue();
        Map$Entry.getValue(..).failTotal();
        Long.valueOf(BubbleAppCounters.failTotal(..), p1);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        return Comparable.compareTo(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.CaptureGap$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class CaptureGap$Companion {
    private CaptureGap$Companion() {
        new Object();
        return;
    }

    public CaptureGap$Companion(DefaultConstructorMarker p0) {
        new CaptureGap$Companion();
        return;
    }

    private final boolean isSignificant(long p0, long p1) {
        if (if-ltz(this)) goto L_14;
        if (if-ltz(this)) goto L_14;
        return 1;
      L_14:
        return 0;
    }

    public final CaptureGap classify(long p0, long p1) {
        if (if-lez(0L)) goto L_11;
        CaptureGap$Companion.isSignificant(p1, v6, p0, v4);
        if (if-eqz(CaptureGap$Companion.isSignificant(..))) goto L_11;
        return CaptureGap.SHORT;
      L_11:
        if (if-gez(0L)) goto L_1d;
        CaptureGap.SHORT.isSignificant(p1, v6, p0, v4);
        if (if-eqz(CaptureGap$Companion.isSignificant(..))) goto L_1d;
        return CaptureGap.LONG;
      L_1d:
        return CaptureGap.OK;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DeviceStateProbe$RecoveryPower
// ============================================================
package com.wispr.flowapp.sentry;

public final class DeviceStateProbe$RecoveryPower {
    public static final int $stable;
    private final boolean batteryOptimisationExempt;
    private final boolean isDoze;
    private final boolean isPowerSaveMode;

    public DeviceStateProbe$RecoveryPower(boolean p0, boolean p1, boolean p2) {
        new Object();
        isDoze = p0;
        isPowerSaveMode = p1;
        batteryOptimisationExempt = p2;
        return;
    }

    public static DeviceStateProbe$RecoveryPower copy$default(DeviceStateProbe$RecoveryPower p0, boolean p1, boolean p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(isDoze, isPowerSaveMode, batteryOptimisationExempt);
        return DeviceStateProbe$RecoveryPower.copy(..);
    }

    public final boolean component1() {
        return isDoze;
    }

    public final boolean component2() {
        return isPowerSaveMode;
    }

    public final boolean component3() {
        return batteryOptimisationExempt;
    }

    public final DeviceStateProbe$RecoveryPower copy(boolean p0, boolean p1, boolean p2) {
        new DeviceStateProbe$RecoveryPower(p0, p1, p2);
        return new DeviceStateProbe$RecoveryPower(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(isDoze, isDoze)) goto L_13;
        return 0;
      L_13:
        if (if-eq(isPowerSaveMode, isPowerSaveMode)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(batteryOptimisationExempt, batteryOptimisationExempt)) goto L_21;
        return 0;
      L_21:
        return 1;
    }

    public final boolean getBatteryOptimisationExempt() {
        return batteryOptimisationExempt;
    }

    public int hashCode() {
        Boolean.hashCode(isDoze);
        xp5.e(Boolean.hashCode(..), 31, isPowerSaveMode);
        Boolean.hashCode(batteryOptimisationExempt);
        return Boolean.hashCode(..);
    }

    public final boolean isDoze() {
        return isDoze;
    }

    public final boolean isPowerSaveMode() {
        return isPowerSaveMode;
    }

    public String toString() {
        new StringBuilder("RecoveryPower(isDoze=");
        new StringBuilder(..).append(isDoze);
        new StringBuilder(..).append(", isPowerSaveMode=");
        new StringBuilder(..).append(isPowerSaveMode);
        new StringBuilder(..).append(", batteryOptimisationExempt=");
        g.k(new StringBuilder(..), batteryOptimisationExempt, ")");
        return g.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationAttemptRegistry$BookedTerminal
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationAttemptRegistry$BookedTerminal {
    private final long generation;
    private final String transcriptionId;

    public DictationAttemptRegistry$BookedTerminal(String p0, long p1) {
        p0.getClass();
        new Object();
        transcriptionId = p0;
        generation = p1;
        return;
    }

    public static DictationAttemptRegistry$BookedTerminal copy$default(DictationAttemptRegistry$BookedTerminal p0, String p1, long p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(transcriptionId, generation, v3);
        return DictationAttemptRegistry$BookedTerminal.copy(..);
    }

    public final String component1() {
        return transcriptionId;
    }

    public final long component2() {
        return generation;
    }

    public final DictationAttemptRegistry$BookedTerminal copy(String p0, long p1) {
        p0.getClass();
        new DictationAttemptRegistry$BookedTerminal(p0, p1, v3);
        return new DictationAttemptRegistry$BookedTerminal(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(transcriptionId, transcriptionId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eqz(generation)) goto L_20;
        return 0;
      L_20:
        return 1;
    }

    public final long getGeneration() {
        return generation;
    }

    public final String getTranscriptionId() {
        return transcriptionId;
    }

    public int hashCode() {
        transcriptionId.hashCode();
        Long.hashCode(generation, v2);
        return Long.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BookedTerminal(transcriptionId=");
        new StringBuilder(..).append(transcriptionId);
        new StringBuilder(..).append(", generation=");
        new StringBuilder(..).append(generation, v2);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationAttemptRegistry$Transition
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationAttemptRegistry$Transition {
    public static final int $stable;
    private final DictationAttempt started;
    private final DictationAttempt superseded;

    static <clinit>() {
        $stable = AudioAfterCommit.$stable;
        return;
    }

    public DictationAttemptRegistry$Transition(DictationAttempt p0, DictationAttempt p1) {
        p1.getClass();
        new Object();
        superseded = p0;
        started = p1;
        return;
    }

    public static DictationAttemptRegistry$Transition copy$default(DictationAttemptRegistry$Transition p0, DictationAttempt p1, DictationAttempt p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(superseded, started);
        return DictationAttemptRegistry$Transition.copy(..);
    }

    public final DictationAttempt component1() {
        return superseded;
    }

    public final DictationAttempt component2() {
        return started;
    }

    public final DictationAttemptRegistry$Transition copy(DictationAttempt p0, DictationAttempt p1) {
        p1.getClass();
        new DictationAttemptRegistry$Transition(p0, p1);
        return new DictationAttemptRegistry$Transition(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(superseded, superseded);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(started, started);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final DictationAttempt getStarted() {
        return started;
    }

    public final DictationAttempt getSuperseded() {
        return superseded;
    }

    public int hashCode() {
        if (if-nez(superseded)) goto L_6;
      L_6:
        0.hashCode();
      L_a:
        started.hashCode();
        return DictationAttempt.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Transition(superseded=");
        new StringBuilder(..).append(superseded);
        new StringBuilder(..).append(", started=");
        new StringBuilder(..).append(started);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationJourneyLog$NodeGroup
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationJourneyLog$NodeGroup extends Enum {
    private static final qm1 $ENTRIES;
    private static final DictationJourneyLog$NodeGroup[] $VALUES;
    public static final DictationJourneyLog$NodeGroup AFTER_COMMIT;
    public static final DictationJourneyLog$NodeGroup BUBBLE;
    public static final DictationJourneyLog$NodeGroup GESTURE;
    public static final DictationJourneyLog$NodeGroup TERMINAL;
    private final int capPerWindow;
    private final String tag;

    private static final DictationJourneyLog$NodeGroup[] $values() {
        return v0;
    }

    static <clinit>() {
        new DictationJourneyLog$NodeGroup("BUBBLE", 0, "bubble", 120);
        BUBBLE = new DictationJourneyLog$NodeGroup(..);
        new DictationJourneyLog$NodeGroup("GESTURE", 1, "gesture", 60);
        GESTURE = new DictationJourneyLog$NodeGroup(..);
        new DictationJourneyLog$NodeGroup("TERMINAL", 2, "terminal", 60);
        TERMINAL = new DictationJourneyLog$NodeGroup(..);
        new DictationJourneyLog$NodeGroup("AFTER_COMMIT", 3, "after_commit", 60);
        AFTER_COMMIT = new DictationJourneyLog$NodeGroup(..);
        DictationJourneyLog$NodeGroup.$values();
        $VALUES = DictationJourneyLog$NodeGroup.$values(..);
        a.a(DictationJourneyLog$NodeGroup.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DictationJourneyLog$NodeGroup(String p0, int p1, String p2, int p3) {
        new Enum(p0, p1);
        tag = p2;
        capPerWindow = p3;
        return;
    }

    public static qm1 getEntries() {
        return DictationJourneyLog$NodeGroup.$ENTRIES;
    }

    public static DictationJourneyLog$NodeGroup valueOf(String p0) {
        Enum.valueOf(DictationJourneyLog$NodeGroup.class, p0);
        return Enum.valueOf(..);
    }

    public static DictationJourneyLog$NodeGroup[] values() {
        Object.clone();
        return Object.clone(..);
    }

    public final int getCapPerWindow() {
        return capPerWindow;
    }

    public final String getTag() {
        return tag;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class DictationTracer$Companion {
    private DictationTracer$Companion() {
        new Object();
        return;
    }

    public DictationTracer$Companion(DefaultConstructorMarker p0) {
        new DictationTracer$Companion();
        return;
    }

    public final Map buildBubbleOutcomeAttributes$app(String p0, String p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new MapBuilder();
        new MapBuilder(..).put("outcome", p0);
        p1.equals("none");
        if (if-nez(Object.equals(..))) goto L_20;
        new MapBuilder(..).put("reason", p1);
      L_20:
        if (if-eqz(p2)) goto L_27;
        new MapBuilder(..).put("package_name", p2);
      L_27:
        new MapBuilder(..).put("opportunity_id", p3);
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final DictationTracer getInstance() {
        DictationTracer.access$getInstance$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final Map httpFallbackExtra$app(String p0) {
        if (if-nez(p0)) goto L_7;
        c.c();
        return c.c(..);
      L_7:
        xp5.q("http_fallback_result", p0);
        return xp5.q(..);
    }

    public final String resolveCorrelatedBubbleId$app(String p0, String p1, String p2) {
        if (if-eqz(p0)) goto L_9;
        p0.equals(p1);
        if (if-eqz(Object.equals(..))) goto L_9;
        return p2;
      L_9:
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$DictationCorrelation
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$DictationCorrelation {
    private final String bubbleOpportunityId;
    private final String transcriptionId;

    public DictationTracer$DictationCorrelation(String p0, String p1) {
        new Object();
        transcriptionId = p0;
        bubbleOpportunityId = p1;
        return;
    }

    public static DictationTracer$DictationCorrelation copy$default(DictationTracer$DictationCorrelation p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(transcriptionId, bubbleOpportunityId);
        return DictationTracer$DictationCorrelation.copy(..);
    }

    public final String component1() {
        return transcriptionId;
    }

    public final String component2() {
        return bubbleOpportunityId;
    }

    public final DictationTracer$DictationCorrelation copy(String p0, String p1) {
        new DictationTracer$DictationCorrelation(p0, p1);
        return new DictationTracer$DictationCorrelation(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(transcriptionId, transcriptionId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(bubbleOpportunityId, bubbleOpportunityId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getBubbleOpportunityId() {
        return bubbleOpportunityId;
    }

    public final String getTranscriptionId() {
        return transcriptionId;
    }

    public int hashCode() {
        if (if-nez(transcriptionId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(bubbleOpportunityId)) goto L_12;
      L_12:
        bubbleOpportunityId.hashCode();
      L_16:
        return String.hashCode(..);
    }

    public String toString() {
        db0.k("DictationCorrelation(transcriptionId=", transcriptionId, ", bubbleOpportunityId=", bubbleOpportunityId, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$finishDictationSession$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$finishDictationSession$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$finishDictationSession$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        DictationTracer.access$finishDictationSession(this$0, 0, this);
        return DictationTracer.access$finishDictationSession(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onBubbleVisibilityOutcome$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onBubbleVisibilityOutcome$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onBubbleVisibilityOutcome$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onBubbleVisibilityOutcome(0, 0, 0, 0, this);
        return DictationTracer.onBubbleVisibilityOutcome(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onDictationCancelled$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onDictationCancelled$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onDictationCancelled$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onDictationCancelled(0, 0, 0, 0, this);
        return DictationTracer.onDictationCancelled(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onDictationFailure$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onDictationFailure$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onDictationFailure$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onDictationFailure(0, 0, 0, 0, this);
        return DictationTracer.onDictationFailure(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onDictationStarted$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onDictationStarted$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onDictationStarted$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onDictationStarted(0, 0, 0, this);
        return DictationTracer.onDictationStarted(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onDictationStopped$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onDictationStopped$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onDictationStopped$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onDictationStopped(0, 0, this);
        return DictationTracer.onDictationStopped(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onDictationSuccess$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onDictationSuccess$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onDictationSuccess$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onDictationSuccess(0, 0, 0, 0, 0, 0, 0, 0, this);
        return DictationTracer.onDictationSuccess(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onFocusCleared$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onFocusCleared$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onFocusCleared$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onFocusCleared(0, 0, 0, 0, 0, this);
        return DictationTracer.onFocusCleared(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onInsertTextError$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onInsertTextError$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onInsertTextError$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onInsertTextError(0, 0, 0, 0, this);
        return DictationTracer.onInsertTextError(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onPasteError$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onPasteError$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onPasteError$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onPasteError(0, 0, 0, 0, this);
        return DictationTracer.onPasteError(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onPostSubmissionError$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onPostSubmissionError$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onPostSubmissionError$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onPostSubmissionError(0, 0, 0, this);
        return DictationTracer.onPostSubmissionError(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onServiceCreated$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onServiceCreated$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onServiceCreated$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onServiceCreated(this);
        return DictationTracer.onServiceCreated(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onServiceDestroyed$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onServiceDestroyed$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onServiceDestroyed$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onServiceDestroyed(0, this);
        return DictationTracer.onServiceDestroyed(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onTextFieldFocused$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onTextFieldFocused$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onTextFieldFocused$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onTextFieldFocused(0, 0, 0, 0, 0, this);
        return DictationTracer.onTextFieldFocused(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DictationTracer$onTranscriptionError$1
// ============================================================
package com.wispr.flowapp.sentry;

final class DictationTracer$onTranscriptionError$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    Object result;
    final DictationTracer this$0;

    public DictationTracer$onTranscriptionError$1(DictationTracer p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.onTranscriptionError(0, 0, 0, 0, this);
        return DictationTracer.onTranscriptionError(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DowntimeRecord$LastState
// ============================================================
package com.wispr.flowapp.sentry;

public final class DowntimeRecord$LastState extends Enum {
    private static final qm1 $ENTRIES;
    private static final DowntimeRecord$LastState[] $VALUES;
    public static final DowntimeRecord$LastState BOUND;
    public static final DowntimeRecord$LastState UNBOUND;
    public static final DowntimeRecord$LastState UNKNOWN;
    private final String key;

    private static final DowntimeRecord$LastState[] $values() {
        return v0;
    }

    static <clinit>() {
        new DowntimeRecord$LastState("BOUND", 0, "bound");
        BOUND = new DowntimeRecord$LastState(..);
        new DowntimeRecord$LastState("UNBOUND", 1, "unbound");
        UNBOUND = new DowntimeRecord$LastState(..);
        new DowntimeRecord$LastState("UNKNOWN", 2, "unknown");
        UNKNOWN = new DowntimeRecord$LastState(..);
        DowntimeRecord$LastState.$values();
        $VALUES = DowntimeRecord$LastState.$values(..);
        a.a(DowntimeRecord$LastState.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DowntimeRecord$LastState(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return DowntimeRecord$LastState.$ENTRIES;
    }

    public static DowntimeRecord$LastState valueOf(String p0) {
        Enum.valueOf(DowntimeRecord$LastState.class, p0);
        return Enum.valueOf(..);
    }

    public static DowntimeRecord$LastState[] values() {
        DowntimeRecord$LastState.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.DowntimeRecord$ShutdownKind
// ============================================================
package com.wispr.flowapp.sentry;

public final class DowntimeRecord$ShutdownKind extends Enum {
    private static final qm1 $ENTRIES;
    private static final DowntimeRecord$ShutdownKind[] $VALUES;
    public static final DowntimeRecord$ShutdownKind CLEAN;
    public static final DowntimeRecord$ShutdownKind UNEXPECTED;
    private final String key;

    private static final DowntimeRecord$ShutdownKind[] $values() {
        return v0;
    }

    static <clinit>() {
        new DowntimeRecord$ShutdownKind("CLEAN", 0, "clean");
        CLEAN = new DowntimeRecord$ShutdownKind(..);
        new DowntimeRecord$ShutdownKind("UNEXPECTED", 1, "unexpected");
        UNEXPECTED = new DowntimeRecord$ShutdownKind(..);
        DowntimeRecord$ShutdownKind.$values();
        $VALUES = DowntimeRecord$ShutdownKind.$values(..);
        a.a(DowntimeRecord$ShutdownKind.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private DowntimeRecord$ShutdownKind(String p0, int p1, String p2) {
        new Enum(p0, p1);
        key = p2;
        return;
    }

    public static qm1 getEntries() {
        return DowntimeRecord$ShutdownKind.$ENTRIES;
    }

    public static DowntimeRecord$ShutdownKind valueOf(String p0) {
        Enum.valueOf(DowntimeRecord$ShutdownKind.class, p0);
        return Enum.valueOf(..);
    }

    public static DowntimeRecord$ShutdownKind[] values() {
        DowntimeRecord$ShutdownKind.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getKey() {
        return key;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.EventDeduplicator$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class EventDeduplicator$Companion {
    private EventDeduplicator$Companion() {
        new Object();
        return;
    }

    public EventDeduplicator$Companion(DefaultConstructorMarker p0) {
        new EventDeduplicator$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.LivenessSessionRecord$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class LivenessSessionRecord$Companion {
    private LivenessSessionRecord$Companion() {
        new Object();
        return;
    }

    public LivenessSessionRecord$Companion(DefaultConstructorMarker p0) {
        new LivenessSessionRecord$Companion();
        return;
    }

    private final boolean isClockAnomaly(long p0, long p1, long p2, long p3) {
        if (if-lez(this)) goto L_1b;
        if (if-gez(this)) goto L_c;
      L_c:
        Math.abs(p1, v6);
        if (if-lez(Math.abs(..))) goto L_1b;
        return 1;
      L_1b:
        return 0;
    }

    public static LivenessSessionRecord reconstruct$default(LivenessSessionRecord$Companion p0, long p1, long p2, long p3, Long p4, String p5, long p6, long p7, long p8, int p9, Object p10) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(p9)) goto L_21;
      L_12:
      L_21:
      L_24:
        p0.reconstruct(p1, v6, p2, v8, p3, v10, p4, p5, p6, v14, p7, v16, p8, v18);
        return LivenessSessionRecord$Companion.reconstruct(..);
    }

    public final LivenessSessionRecord reconstruct(long p0, long p1, long p2, Long p3, String p4, long p5, long p6, long p7) {
        p4.getClass();
        if (if-lez(v2)) goto L_78;
        if (if-ltz(v2)) goto L_78;
        if (if-gez(v2)) goto L_14;
      L_14:
        if (if-eqz(p3)) goto L_24;
        p3.longValue();
        if (if-gtz(v2)) goto L_24;
        if (if-gtz(v2)) goto L_24;
      L_24:
        if (if-eqz(p3)) goto L_2b;
        p3.longValue();
      L_2b:
      L_2d:
        if (if-eqz(p3)) goto L_39;
        p3.longValue();
      L_39:
        if (if-eqz(p3)) goto L_4a;
      L_4a:
      L_58:
        LivenessSessionRecord$Companion.isClockAnomaly(p0, v2, p1, p2, p6, v6, p7, v8);
        new LivenessSessionRecord(p0, v8, p1, v10, p2, v12, v13, v14, v15, v16, Number.longValue(..), v18, "unknown", p5, v21);
        return new LivenessSessionRecord(..);
      L_78:
        return p1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.MicPermissionSheetTelemetry$Stage
// ============================================================
package com.wispr.flowapp.sentry;

public final class MicPermissionSheetTelemetry$Stage {
    public static final int $stable = 0;
    public static final String CTA_TAPPED = "cta_tapped";
    public static final String DISMISSED = "dismissed";
    public static final MicPermissionSheetTelemetry$Stage INSTANCE = null;
    public static final String VIEWED = "viewed";

    static <clinit>() {
        new MicPermissionSheetTelemetry$Stage();
        INSTANCE = new MicPermissionSheetTelemetry$Stage(..);
        return;
    }

    private MicPermissionSheetTelemetry$Stage() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryTransactionManager$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryTransactionManager$Companion {
    private SentryTransactionManager$Companion() {
        new Object();
        return;
    }

    public SentryTransactionManager$Companion(DefaultConstructorMarker p0) {
        new SentryTransactionManager$Companion();
        return;
    }

    public final SentryTransactionManager getInstance() {
        SentryTransactionManager.access$getInstance$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryTransactionManager$finishTransaction$1
// ============================================================
package com.wispr.flowapp.sentry;

final class SentryTransactionManager$finishTransaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;
    final SentryTransactionManager this$0;

    public SentryTransactionManager$finishTransaction$1(SentryTransactionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.finishTransaction(0, 0, this);
        return SentryTransactionManager.finishTransaction(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryTransactionManager$startTransaction$1
// ============================================================
package com.wispr.flowapp.sentry;

final class SentryTransactionManager$startTransaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    Object result;
    final SentryTransactionManager this$0;

    public SentryTransactionManager$startTransaction$1(SentryTransactionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.startTransaction(0, 0, 0, 0, 0, this);
        return SentryTransactionManager.startTransaction(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryTransactionManager$transaction$1
// ============================================================
package com.wispr.flowapp.sentry;

final class SentryTransactionManager$transaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final SentryTransactionManager this$0;

    public SentryTransactionManager$transaction$1(SentryTransactionManager p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.transaction(0, this);
        return SentryTransactionManager.transaction(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryUserManager$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class SentryUserManager$Companion {
    private SentryUserManager$Companion() {
        new Object();
        return;
    }

    public SentryUserManager$Companion(DefaultConstructorMarker p0) {
        new SentryUserManager$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryUserManager$start$1
// ============================================================
package com.wispr.flowapp.sentry;

final class SentryUserManager$start$1 extends SuspendLambda {
    int label;
    final SentryUserManager this$0;

    public SentryUserManager$start$1(SentryUserManager p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new SentryUserManager$start$1(this$0, p1);
        return new SentryUserManager$start$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        SentryUserManager$start$1.invoke(p0, p1);
        return SentryUserManager$start$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        SentryUserManager$start$1.create(p0, p1);
        SentryUserManager$start$1.create(..).invokeSuspend(Unit.a);
        return SentryUserManager$start$1.invokeSuspend(..);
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
        SentryUserManager.access$getAuthenticatorRepository$p(this$0);
        AuthenticatorRepository.g0();
        SentryUserManager.access$getAuthenticatorRepository$p(this$0);
        AuthenticatorRepository.t0();
        new SentryUserManager$start$1$1(0);
        FlowKt.w(AuthenticatorRepository.g0(..), AuthenticatorRepository.t0(..), new SentryUserManager$start$1$1(..));
        new SentryUserManager$start$1$2(this$0);
        label = 1;
        FlowKt.w(..).collect(new SentryUserManager$start$1$2(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(FlowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(..), CoroutineSingletons.d)) goto L_44;
        return CoroutineSingletons.d;
      L_44:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryUserManager$start$1$1
// ============================================================
package com.wispr.flowapp.sentry;

final class SentryUserManager$start$1$1 extends SuspendLambda {
    Object L$0;
    Object L$1;
    int label;

    public SentryUserManager$start$1$1(nv0 p0) {
        new SuspendLambda(3, p0);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        SentryUserManager$start$1$1.invoke(p0, p1, p2);
        return SentryUserManager$start$1$1.invoke(..);
    }

    public final Object invoke(vu p0, UserMetadata p1, nv0 p2) {
        new SentryUserManager$start$1$1(p2);
        L$0 = p0;
        L$1 = p1;
        new SentryUserManager$start$1$1(..).invokeSuspend(Unit.a);
        return SentryUserManager$start$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_17;
        b.b(p0);
        new Pair(L$0, L$1);
        return new Pair(..);
      L_17:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SentryUserManager$start$1$2
// ============================================================
package com.wispr.flowapp.sentry;

final class SentryUserManager$start$1$2 {
    final SentryUserManager this$0;

    public SentryUserManager$start$1$2(SentryUserManager p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public Object emit(Object p0, nv0 p1) {
        SentryUserManager$start$1$2.emit(p0, p1);
        return SentryUserManager$start$1$2.emit(..);
    }

    public final Object emit(Pair p0, nv0 p1) {
        if (if-eqz(d)) goto L_1c;
        if (if-eqz(e)) goto L_1c;
        SentryUserManager.access$getAuthenticatorRepository$p(this$0);
        AuthenticatorRepository.q0();
        SentryUserManager.access$setUser(this$0, AuthenticatorRepository.q0(..));
      L_1c:
        SentryUserManager.access$clearUser(this$0);
      L_21:
        return Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.SpanExtensionsKt$withChildSpan$1
// ============================================================
package com.wispr.flowapp.sentry;

final class SpanExtensionsKt$withChildSpan$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    Object result;

    public SpanExtensionsKt$withChildSpan$1(nv0 p0) {
        new ContinuationImpl(p0);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        SpanExtensionsKt.withChildSpan(0, 0, 0, 0, 0, this);
        return SpanExtensionsKt.withChildSpan(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryGate$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class TelemetryGate$Companion {
    static final TelemetryGate$Companion $$INSTANCE;
    private static final TelemetryGate DENY_ALL;

    static <clinit>() {
        new TelemetryGate$Companion();
        $$INSTANCE = new TelemetryGate$Companion(..);
        new TelemetryGate$Companion$DENY_ALL$1();
        DENY_ALL = new TelemetryGate$Companion$DENY_ALL$1(..);
        return;
    }

    private TelemetryGate$Companion() {
        new Object();
        return;
    }

    public final TelemetryGate getDENY_ALL() {
        return TelemetryGate$Companion.DENY_ALL;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryGate$Companion$DENY_ALL$1
// ============================================================
package com.wispr.flowapp.sentry;

public final class TelemetryGate$Companion$DENY_ALL$1 {
    public TelemetryGate$Companion$DENY_ALL$1() {
        new Object();
        return;
    }

    public boolean journeyEnabled() {
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryGateSnapshot$Companion
// ============================================================
package com.wispr.flowapp.sentry;

public final class TelemetryGateSnapshot$Companion {
    private TelemetryGateSnapshot$Companion() {
        new Object();
        return;
    }

    public TelemetryGateSnapshot$Companion(DefaultConstructorMarker p0) {
        new TelemetryGateSnapshot$Companion();
        return;
    }

    public final TelemetryGateSnapshot getDISABLED() {
        TelemetryGateSnapshot.access$getDISABLED$cp();
        return TelemetryGateSnapshot.access$getDISABLED$cp(..);
    }

    public final TelemetryGateSnapshot getENABLED() {
        TelemetryGateSnapshot.access$getENABLED$cp();
        return TelemetryGateSnapshot.access$getENABLED$cp(..);
    }

    public final TelemetryGateSnapshot of(TelemetryGate p0) {
        p0.getClass();
        p0.journeyEnabled();
        new TelemetryGateSnapshot(TelemetryGate.journeyEnabled(..));
        return new TelemetryGateSnapshot(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryStormCap$1
// ============================================================
package com.wispr.flowapp.sentry;

final class TelemetryStormCap$1 extends FunctionReferenceImpl {
    public static final TelemetryStormCap$1 INSTANCE;

    static <clinit>() {
        new TelemetryStormCap$1();
        INSTANCE = new TelemetryStormCap$1(..);
        return;
    }

    public TelemetryStormCap$1() {
        new FunctionReferenceImpl(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        return;
    }

    public final Long invoke() {
        SystemClock.elapsedRealtime();
        Long.valueOf(SystemClock.elapsedRealtime(..), v1);
        return Long.valueOf(..);
    }

    public Object invoke() {
        TelemetryStormCap$1.invoke();
        return TelemetryStormCap$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.sentry.TelemetryStormCap$Window
// ============================================================
package com.wispr.flowapp.sentry;

final class TelemetryStormCap$Window {
    private final int count;
    private final long startMs;

    public TelemetryStormCap$Window(long p0, int p1) {
        new Object();
        startMs = p0;
        count = p1;
        return;
    }

    public static TelemetryStormCap$Window copy$default(TelemetryStormCap$Window p0, long p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(startMs, v2, count);
        return TelemetryStormCap$Window.copy(..);
    }

    public final long component1() {
        return startMs;
    }

    public final int component2() {
        return count;
    }

    public final TelemetryStormCap$Window copy(long p0, int p1) {
        new TelemetryStormCap$Window(p0, v2, p1);
        return new TelemetryStormCap$Window(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eqz(v1)) goto L_15;
        return 0;
      L_15:
        if (if-eq(count, count)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public final int getCount() {
        return count;
    }

    public final long getStartMs() {
        return startMs;
    }

    public int hashCode() {
        Long.hashCode(startMs, v1);
        Integer.hashCode(count);
        return Integer.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Window(startMs=");
        new StringBuilder(..).append(startMs, v1);
        new StringBuilder(..).append(", count=");
        new StringBuilder(..).append(count);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}

