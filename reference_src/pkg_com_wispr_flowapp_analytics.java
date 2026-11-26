// Package bundle: com.wispr.flowapp.analytics (11 classes)

// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetry {
    public static final int $stable;
    public static final AccessibilityServiceTerminationTelemetry INSTANCE;

    static <clinit>() {
        new AccessibilityServiceTerminationTelemetry();
        INSTANCE = new AccessibilityServiceTerminationTelemetry(..);
        return;
    }

    private AccessibilityServiceTerminationTelemetry() {
        new Object();
        return;
    }

    private final AccessibilityServiceTerminationTelemetry$PermissionChange disabledPermissionChange(AccessibilityServiceTerminationTelemetry$RecentExitReason p0, long p1) {
        new AccessibilityServiceTerminationTelemetry$PermissionChange(0, "accessibility_service_disabled", "unknown");
        if (if-nez(p0)) goto L_d;
      L_d:
        p0.getTimestampMs();
        if (if-lez(p1)) goto L_1a;
      L_1a:
        p0.getReasonCode();
        AccessibilityServiceTerminationTelemetry.terminatedByForExitReason(AccessibilityServiceTerminationTelemetry$RecentExitReason.getReasonCode(..));
        Intrinsics.c(AccessibilityServiceTerminationTelemetry.terminatedByForExitReason(..), "unknown");
        if (if-eqz(Intrinsics.c(..))) goto L_29;
      L_28:
        return new AccessibilityServiceTerminationTelemetry$PermissionChange(..);
      L_29:
        p0.getReasonCode();
        AccessibilityServiceLifecycleDiagnostics.reasonName(AccessibilityServiceTerminationTelemetry$RecentExitReason.getReasonCode(..));
        new AccessibilityServiceTerminationTelemetry$PermissionChange(0, AccessibilityServiceLifecycleDiagnostics.reasonName(..), AccessibilityServiceTerminationTelemetry.terminatedByForExitReason(..));
        return new AccessibilityServiceTerminationTelemetry$PermissionChange(..);
    }

    public static AccessibilityServiceTerminationTelemetry$PermissionChange permissionChangeForStateTransition$default(AccessibilityServiceTerminationTelemetry p0, Boolean p1, boolean p2, AccessibilityServiceTerminationTelemetry$RecentExitReason p3, long p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        if (if-eqz(0)) goto L_e;
        System.currentTimeMillis();
      L_e:
        p0.permissionChangeForStateTransition(p1, p2, 0, System.currentTimeMillis(..), v5);
        return AccessibilityServiceTerminationTelemetry.permissionChangeForStateTransition(..);
    }

    private final String terminatedByForExitReason(int p0) {
        return "unknown";
        return "user";
        return "system";
        return "app";
    }

    public final Map buildDisabledEventProperties(AccessibilityServiceTerminationTelemetry$LastAppContext p0, String p1, AccessibilityServiceTerminationTelemetry$PermissionChange p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        AnalyticsEvent$Property.getKey();
        p2.getChangedBy();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry$PermissionChange.getChangedBy(..));
        AnalyticsEvent$Property.getKey();
        p2.getReason();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry$PermissionChange.getReason(..));
        AnalyticsEvent$Property.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), p1);
        AnalyticsEvent$Property.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.FALSE);
        p0.getPackageName();
        if (if-eqz(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..))) goto L_55;
        StringsKt.N(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..));
        if (if-nez(StringsKt.N(..))) goto L_49;
      L_49:
      L_4a:
        if (if-eqz(0)) goto L_55;
        AnalyticsEvent$Property.APP_PACKAGE.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_55:
        p0.getUrl();
        AccessibilityServiceTerminationTelemetry.scrubUrl$app(AccessibilityServiceTerminationTelemetry$LastAppContext.getUrl(..));
        if (if-eqz(AccessibilityServiceTerminationTelemetry.scrubUrl$app(..))) goto L_6a;
        AnalyticsEvent$Property.URL.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry.scrubUrl$app(..));
      L_6a:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildPermissionChangeEventProperties(AccessibilityServiceTerminationTelemetry$LastAppContext p0, AccessibilityServiceTerminationTelemetry$PermissionChange p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new MapBuilder();
        AnalyticsEvent$Property.GRANTED.getKey();
        p1.getGranted();
        Boolean.valueOf(AccessibilityServiceTerminationTelemetry$PermissionChange.getGranted(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
        AnalyticsEvent$Property.getKey();
        p1.getGranted();
        Boolean.valueOf(AccessibilityServiceTerminationTelemetry$PermissionChange.getGranted(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
        AnalyticsEvent$Property.SOURCE.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), p2);
        AnalyticsEvent$Property.getKey();
        p1.getReason();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry$PermissionChange.getReason(..));
        AnalyticsEvent$Property.getKey();
        p1.getChangedBy();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry$PermissionChange.getChangedBy(..));
        p0.getPackageName();
        if (if-eqz(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..))) goto L_6c;
        StringsKt.N(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..));
        if (if-nez(StringsKt.N(..))) goto L_60;
      L_60:
      L_61:
        if (if-eqz(0)) goto L_6c;
        AnalyticsEvent$Property.APP_PACKAGE.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_6c:
        p0.getUrl();
        AccessibilityServiceTerminationTelemetry.scrubUrl$app(AccessibilityServiceTerminationTelemetry$LastAppContext.getUrl(..));
        if (if-eqz(AccessibilityServiceTerminationTelemetry.scrubUrl$app(..))) goto L_81;
        AnalyticsEvent$Property.URL.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry.scrubUrl$app(..));
      L_81:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final Map buildUnexpectedTerminationProperties(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination p0, boolean p1, AccessibilityServiceTerminationTelemetry$LastAppContext p2) {
        p0.getClass();
        p2.getClass();
        new MapBuilder();
        AnalyticsEvent$Property.getKey();
        p0.getReasonCode();
        AccessibilityServiceTerminationTelemetry.terminatedByForExitReason(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getReasonCode(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry.terminatedByForExitReason(..));
        AnalyticsEvent$Property.getKey();
        p0.getReasonName();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getReasonName(..));
        AnalyticsEvent$Property.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), "historical_exit_reason");
        AnalyticsEvent$Property.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.TRUE);
        AnalyticsEvent$Property.DEATH_REASON.getKey();
        p0.getReasonCode();
        Integer.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getReasonCode(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
        AnalyticsEvent$Property.getKey();
        p0.getReasonName();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getReasonName(..));
        AnalyticsEvent$Property.getKey();
        p0.getImportance();
        Integer.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
        AnalyticsEvent$Property.WAS_SERVING.getKey();
        p0.getImportance();
        AccessibilityServiceLifecycleDiagnostics.wasServing(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        Boolean.valueOf(AccessibilityServiceLifecycleDiagnostics.wasServing(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
        AnalyticsEvent$Property.DEATH_PSS_KB.getKey();
        p0.getPssKb();
        Long.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getPssKb(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
        AnalyticsEvent$Property.DEATH_RSS_KB.getKey();
        p0.getRssKb();
        Long.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getRssKb(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
        AnalyticsEvent$Property.getKey();
        p0.getExitTimestampMs();
        Long.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getExitTimestampMs(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
        AnalyticsEvent$Property.getKey();
        p0.getTimeSinceExitMs();
        Long.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getTimeSinceExitMs(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
        AnalyticsEvent$Property.getKey();
        Boolean.valueOf(p1);
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
        AnalyticsEvent$Property.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Boolean.FALSE);
        AnalyticsEvent$Property.getKey();
        p0.getDurationMs();
        Long.valueOf(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getDurationMs(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getImportance(..));
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
        p2.getPackageName();
        if (if-eqz(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..))) goto L_10e;
        StringsKt.N(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..));
        if (if-nez(StringsKt.N(..))) goto L_102;
      L_102:
      L_103:
        if (if-eqz(0)) goto L_10e;
        AnalyticsEvent$Property.APP_PACKAGE.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_10e:
        p2.getUrl();
        AccessibilityServiceTerminationTelemetry.scrubUrl$app(AccessibilityServiceTerminationTelemetry$LastAppContext.getUrl(..));
        if (if-eqz(AccessibilityServiceTerminationTelemetry.scrubUrl$app(..))) goto L_121;
        AnalyticsEvent$Property.URL.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceTerminationTelemetry.scrubUrl$app(..));
      L_121:
        p0.getDescription();
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getDescription(..))) goto L_139;
        StringsKt.N(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getDescription(..));
        if (if-nez(StringsKt.N(..))) goto L_12e;
      L_12e:
        if (if-eqz(AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getDescription(..))) goto L_139;
        AnalyticsEvent$Property.getKey();
        new MapBuilder(..).put(AnalyticsEvent$Property.getKey(..), AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination.getDescription(..));
      L_139:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final AccessibilityServiceTerminationTelemetry$PermissionChange permissionChangeForStateTransition(Boolean p0, boolean p1, AccessibilityServiceTerminationTelemetry$RecentExitReason p2, long p3) {
        if (if-eqz(p0)) goto L_1f;
        Boolean.valueOf(p1);
        p0.equals(Boolean.valueOf(..));
        if (if-eqz(Object.equals(..))) goto L_d;
      L_d:
        if (if-eqz(p1)) goto L_1a;
        new AccessibilityServiceTerminationTelemetry$PermissionChange(1, "accessibility_service_enabled", "user");
        return new AccessibilityServiceTerminationTelemetry$PermissionChange(..);
      L_1a:
        AccessibilityServiceTerminationTelemetry.disabledPermissionChange(1, p3, v6);
        return AccessibilityServiceTerminationTelemetry.disabledPermissionChange(..);
      L_1f:
        return 0;
    }

    public final String scrubUrl$app(String p0) {
        if (if-eqz(p0)) goto L_64;
        StringsKt.h0(p0);
        StringsKt.h0(..).toString();
        if (if-eqz(Object.toString(..))) goto L_64;
        StringsKt.N(Object.toString(..));
        if (if-nez(StringsKt.N(..))) goto L_16;
      L_16:
      L_17:
        if (if-nez(0)) goto L_1a;
      L_1a:
        Uri.parse(0);
        Uri.parse(..).getHost();
        b.a(Uri.getHost(..));
      L_2c:
        if (if-eqz(Result.e)) goto L_31;
      L_31:
        if (if-eqz(0)) goto L_40;
        StringsKt.N(0);
        if (if-nez(StringsKt.N(..))) goto L_3c;
      L_3c:
      L_3d:
        if (if-eqz(0)) goto L_40;
        return 0;
      L_40:
        "https://".concat(0);
        Uri.parse(String.concat(..));
        Uri.parse(..).getHost();
        b.a(Uri.getHost(..));
      L_54:
        if (if-eqz(Result.e)) goto L_59;
      L_59:
        if (if-eqz(0)) goto L_64;
        StringsKt.N(0);
        if (if-nez(StringsKt.N(..))) goto L_64;
      L_64:
        return 0;
    }

    public final boolean shouldCaptureDisabledTransition(Boolean p0, boolean p1) {
        Intrinsics.c(p0, Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_c;
        if (if-nez(p1)) goto L_c;
        return 1;
      L_c:
        return 0;
    }

    public final AccessibilityServiceTerminationTelemetry$LastAppContext updateContextForFreshUrl(AccessibilityServiceTerminationTelemetry$LastAppContext p0, String p1, String p2) {
        p0.getClass();
        if (if-eqz(p1)) goto L_19;
        StringsKt.N(p1);
        if (if-nez(StringsKt.N(..))) goto L_c;
      L_c:
      L_d:
        if (if-nez(0)) goto L_10;
      L_10:
        AccessibilityServiceTerminationTelemetry.scrubUrl$app(p2);
        new AccessibilityServiceTerminationTelemetry$LastAppContext(0, AccessibilityServiceTerminationTelemetry.scrubUrl$app(..));
      L_19:
        return new AccessibilityServiceTerminationTelemetry$LastAppContext(..);
    }

    public final AccessibilityServiceTerminationTelemetry$LastAppContext updateContextForObservedPackage(AccessibilityServiceTerminationTelemetry$LastAppContext p0, String p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_22;
        StringsKt.N(p1);
        if (if-nez(StringsKt.N(..))) goto L_d;
      L_d:
      L_e:
        if (if-nez(0)) goto L_11;
      L_11:
        p0.getPackageName();
        0.equals(AccessibilityServiceTerminationTelemetry$LastAppContext.getPackageName(..));
        if (if-eqz(Object.equals(..))) goto L_1c;
        return p0;
      L_1c:
        new AccessibilityServiceTerminationTelemetry$LastAppContext(0, 0);
        return new AccessibilityServiceTerminationTelemetry$LastAppContext(..);
      L_22:
        return p0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetryKt
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetryKt {
    public static final void addDeviceProperties(Map p0) {
        p0.getClass();
        AnalyticsEvent$Property.PLATFORM.getKey();
        p0.put(AnalyticsEvent$Property.getKey(..), "android");
        AnalyticsEvent$Property.getKey();
        p0.put(AnalyticsEvent$Property.getKey(..), Build.MANUFACTURER);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.InstallSourceTelemetry
// ============================================================
package com.wispr.flowapp.analytics;

public final class InstallSourceTelemetry {
    public static final int $stable = 0;
    public static final InstallSourceTelemetry INSTANCE = null;
    private static final String PLAY_STORE_PACKAGE = "com.android.vending";
    private static final String UNKNOWN = "unknown";

    static <clinit>() {
        new InstallSourceTelemetry();
        INSTANCE = new InstallSourceTelemetry(..);
        return;
    }

    private InstallSourceTelemetry() {
        new Object();
        return;
    }

    public final String installerValue(String p0) {
        if (if-nez(p0)) goto L_5;
        return "none";
      L_5:
        p0.equals("com.android.vending");
        if (if-eqz(Object.equals(..))) goto L_10;
        return "play";
      L_10:
        return "other";
    }

    public final String packageSourceValue(Integer p0) {
        if (if-nez(p0)) goto L_3;
      L_3:
        p0.intValue();
        if (if-ne(Integer.intValue(..), 2)) goto L_d;
        return "store";
      L_d:
        if (if-nez(p0)) goto L_10;
      L_10:
        p0.intValue();
        if (if-ne(Integer.intValue(..), 3)) goto L_1a;
        return "local_file";
      L_1a:
        if (if-nez(p0)) goto L_1d;
      L_1d:
        p0.intValue();
        if (if-ne(Integer.intValue(..), 4)) goto L_27;
        return "downloaded_file";
      L_27:
        if (if-nez(p0)) goto L_2a;
      L_2a:
        p0.intValue();
        if (if-ne(Integer.intValue(..), 1)) goto L_34;
        return "other";
      L_34:
        if (if-nez(p0)) goto L_37;
      L_37:
        p0.intValue();
        if (if-nez(Integer.intValue(..))) goto L_40;
        return "unspecified";
      L_40:
        return "unknown";
    }

    public final Map properties(Context p0) {
        p0.getClass();
        p0.getPackageManager();
        p0.getPackageName();
        Context.getPackageManager(..).getInstallSourceInfo(Context.getPackageName(..));
      L_12:
        AnalyticsEvent$Property.getKey();
        if (if-eqz(0)) goto L_22;
        0.getPackageSource();
        Integer.valueOf(InstallSourceInfo.getPackageSource(..));
      L_22:
        InstallSourceTelemetry.packageSourceValue(Integer.valueOf(..));
        new Pair(AnalyticsEvent$Property.getKey(..), InstallSourceTelemetry.packageSourceValue(..));
        AnalyticsEvent$Property.INSTALLER.getKey();
        if (if-nez(0)) goto L_36;
      L_36:
        0.getInstallingPackageName();
        "unknown".installerValue(InstallSourceInfo.getInstallingPackageName(..));
      L_3e:
        new Pair(AnalyticsEvent$Property.getKey(..), InstallSourceTelemetry.installerValue(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.RecentPaymentAppTracker
// ============================================================
package com.wispr.flowapp.analytics;

public final class RecentPaymentAppTracker {
    public static final int $stable = 0;
    public static final RecentPaymentAppTracker$Companion Companion = null;
    private static final long NEVER = -9223372036854775808L;
    public static final long WINDOW_MS = 600000L;
    private final Function0 elapsedRealtimeMs;
    private final Function1 isPaymentApp;
    private final AtomicLong lastSeenAtMs;

    static <clinit>() {
        new RecentPaymentAppTracker$Companion(0);
        Companion = new RecentPaymentAppTracker$Companion(..);
        $stable = 8;
        return;
    }

    public RecentPaymentAppTracker(Function1 p0, Function0 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        isPaymentApp = p0;
        elapsedRealtimeMs = p1;
        new AtomicLong(Color(0x80000000), v1);
        lastSeenAtMs = new AtomicLong(..);
        return;
    }

    public final Map consumeSwitchOffProperties() {
        lastSeenAtMs.getAndSet(Color(0x80000000), v2);
        if (if-nez(lastSeenAtMs)) goto L_e;
      L_e:
        elapsedRealtimeMs.invoke();
        Function0.invoke(..).longValue();
        RecentPaymentAppTracker.Companion.recencyBucket(Number.longValue(..), v2);
      L_21:
        if (if-nez(RecentPaymentAppTracker$Companion.recencyBucket(..))) goto L_35;
        AnalyticsEvent$Property.getKey();
        new Pair(AnalyticsEvent$Property.getKey(..), Boolean.FALSE);
        um3.b(new Pair(..));
        return um3.b(..);
      L_35:
        AnalyticsEvent$Property.getKey();
        new Pair(AnalyticsEvent$Property.getKey(..), Boolean.TRUE);
        AnalyticsEvent$Property.getKey();
        new Pair(AnalyticsEvent$Property.getKey(..), um3.b(..));
        c.f(Pair.<init>(..));
        return c.f(..);
    }

    public final void onPackageObserved(String p0) {
        p0.getClass();
        StringsKt.N(p0);
        if (if-nez(StringsKt.N(..))) goto L_28;
        isPaymentApp.invoke(p0);
        Function1.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_28;
        elapsedRealtimeMs.invoke();
        Function0.invoke(..).longValue();
        lastSeenAtMs.set(Number.longValue(..), v1);
      L_28:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.SwitchOffContext
// ============================================================
package com.wispr.flowapp.analytics;

public final class SwitchOffContext {
    public static final int $stable;
    public static final SwitchOffContext INSTANCE;

    static <clinit>() {
        new SwitchOffContext();
        INSTANCE = new SwitchOffContext(..);
        return;
    }

    private SwitchOffContext() {
        new Object();
        return;
    }

    public final Map properties(AccessibilityHealth p0, AccessibilityHealth p1, Function0 p2, RecentPaymentAppTracker p3, Function0 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        if (if-ne(p1, AccessibilityHealth.PermissionRevoked)) goto L_38;
        if (if-ne(p0, AccessibilityHealth.Unknown)) goto L_18;
      L_18:
        p2.invoke();
        Function0.invoke(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_29;
        p3.consumeSwitchOffProperties();
      L_29:
        c.c();
      L_2d:
        p4.invoke();
        c.j(c.c(..), Function0.invoke(..));
        return c.j(..);
      L_38:
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry$LastAppContext
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetry$LastAppContext {
    public static final int $stable;
    public static final AccessibilityServiceTerminationTelemetry$LastAppContext$Companion Companion;
    private final String packageName;
    private final String url;

    static <clinit>() {
        new AccessibilityServiceTerminationTelemetry$LastAppContext$Companion(0);
        Companion = new AccessibilityServiceTerminationTelemetry$LastAppContext$Companion(..);
        return;
    }

    public AccessibilityServiceTerminationTelemetry$LastAppContext(String p0, String p1) {
        new Object();
        packageName = p0;
        url = p1;
        return;
    }

    public static AccessibilityServiceTerminationTelemetry$LastAppContext copy$default(AccessibilityServiceTerminationTelemetry$LastAppContext p0, String p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(packageName, url);
        return AccessibilityServiceTerminationTelemetry$LastAppContext.copy(..);
    }

    public final String component1() {
        return packageName;
    }

    public final String component2() {
        return url;
    }

    public final AccessibilityServiceTerminationTelemetry$LastAppContext copy(String p0, String p1) {
        new AccessibilityServiceTerminationTelemetry$LastAppContext(p0, p1);
        return new AccessibilityServiceTerminationTelemetry$LastAppContext(..);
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
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final String getPackageName() {
        return packageName;
    }

    public final String getUrl() {
        return url;
    }

    public int hashCode() {
        if (if-nez(packageName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(url)) goto L_12;
      L_12:
        url.hashCode();
      L_16:
        return String.hashCode(..);
    }

    public String toString() {
        db0.k("LastAppContext(packageName=", packageName, ", url=", url, ")");
        return db0.k(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry$LastAppContext$Companion
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetry$LastAppContext$Companion {
    private AccessibilityServiceTerminationTelemetry$LastAppContext$Companion() {
        new Object();
        return;
    }

    public AccessibilityServiceTerminationTelemetry$LastAppContext$Companion(DefaultConstructorMarker p0) {
        new AccessibilityServiceTerminationTelemetry$LastAppContext$Companion();
        return;
    }

    public final AccessibilityServiceTerminationTelemetry$LastAppContext loadFromPrefs(SharedPrefsManager p0) {
        p0.getClass();
        SharedPrefsManager.getString$default(p0, "accessibility_last_focused_app_package", 0, 2, 0);
        SharedPrefsManager.getString$default(p0, "accessibility_last_focused_app_url", 0, 2, 0);
        new AccessibilityServiceTerminationTelemetry$LastAppContext(SharedPrefsManager.getString$default(..), SharedPrefsManager.getString$default(..));
        return new AccessibilityServiceTerminationTelemetry$LastAppContext(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry$PermissionChange
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetry$PermissionChange {
    public static final int $stable;
    private final String changedBy;
    private final boolean granted;
    private final String reason;

    public AccessibilityServiceTerminationTelemetry$PermissionChange(boolean p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        granted = p0;
        reason = p1;
        changedBy = p2;
        return;
    }

    public static AccessibilityServiceTerminationTelemetry$PermissionChange copy$default(AccessibilityServiceTerminationTelemetry$PermissionChange p0, boolean p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(granted, reason, changedBy);
        return AccessibilityServiceTerminationTelemetry$PermissionChange.copy(..);
    }

    public final boolean component1() {
        return granted;
    }

    public final String component2() {
        return reason;
    }

    public final String component3() {
        return changedBy;
    }

    public final AccessibilityServiceTerminationTelemetry$PermissionChange copy(boolean p0, String p1, String p2) {
        p1.getClass();
        p2.getClass();
        new AccessibilityServiceTerminationTelemetry$PermissionChange(p0, p1, p2);
        return new AccessibilityServiceTerminationTelemetry$PermissionChange(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(granted, granted)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(reason, reason);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(changedBy, changedBy);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public final String getChangedBy() {
        return changedBy;
    }

    public final boolean getGranted() {
        return granted;
    }

    public final String getReason() {
        return reason;
    }

    public int hashCode() {
        Boolean.hashCode(granted);
        xp5.f(Boolean.hashCode(..), reason, 31);
        changedBy.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PermissionChange(granted=");
        new StringBuilder(..).append(granted);
        new StringBuilder(..).append(", reason=");
        new StringBuilder(..).append(reason);
        new StringBuilder(..).append(", changedBy=");
        db0.o(new StringBuilder(..), changedBy, ")");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry$Prefs
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetry$Prefs {
    public static final int $stable = 0;
    public static final AccessibilityServiceTerminationTelemetry$Prefs INSTANCE = null;
    public static final String LAST_EXIT_REASON_CODE = "accessibility_last_exit_reason_code";
    public static final String LAST_EXIT_REASON_TIMESTAMP = "accessibility_last_exit_reason_timestamp";
    public static final String LAST_FOCUSED_APP_PACKAGE = "accessibility_last_focused_app_package";
    public static final String LAST_FOCUSED_APP_URL = "accessibility_last_focused_app_url";
    public static final String LAST_KNOWN_SERVICE_ENABLED = "accessibility_last_known_service_enabled";
    public static final long RECENT_EXIT_REASON_WINDOW_MS = 600000L;

    static <clinit>() {
        new AccessibilityServiceTerminationTelemetry$Prefs();
        INSTANCE = new AccessibilityServiceTerminationTelemetry$Prefs(..);
        return;
    }

    private AccessibilityServiceTerminationTelemetry$Prefs() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.AccessibilityServiceTerminationTelemetry$RecentExitReason
// ============================================================
package com.wispr.flowapp.analytics;

public final class AccessibilityServiceTerminationTelemetry$RecentExitReason {
    public static final int $stable;
    private final int reasonCode;
    private final long timestampMs;

    public AccessibilityServiceTerminationTelemetry$RecentExitReason(int p0, long p1) {
        new Object();
        reasonCode = p0;
        timestampMs = p1;
        return;
    }

    public static AccessibilityServiceTerminationTelemetry$RecentExitReason copy$default(AccessibilityServiceTerminationTelemetry$RecentExitReason p0, int p1, long p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(reasonCode, timestampMs, v3);
        return AccessibilityServiceTerminationTelemetry$RecentExitReason.copy(..);
    }

    public final int component1() {
        return reasonCode;
    }

    public final long component2() {
        return timestampMs;
    }

    public final AccessibilityServiceTerminationTelemetry$RecentExitReason copy(int p0, long p1) {
        new AccessibilityServiceTerminationTelemetry$RecentExitReason(p0, p1, v3);
        return new AccessibilityServiceTerminationTelemetry$RecentExitReason(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(reasonCode, reasonCode)) goto L_13;
        return 0;
      L_13:
        if (if-eqz(timestampMs)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public final int getReasonCode() {
        return reasonCode;
    }

    public final long getTimestampMs() {
        return timestampMs;
    }

    public int hashCode() {
        Integer.hashCode(reasonCode);
        Long.hashCode(timestampMs, v2);
        return Long.hashCode(..);
    }

    public String toString() {
        new StringBuilder("RecentExitReason(reasonCode=");
        new StringBuilder(..).append(reasonCode);
        new StringBuilder(..).append(", timestampMs=");
        new StringBuilder(..).append(timestampMs, v2);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.analytics.RecentPaymentAppTracker$Companion
// ============================================================
package com.wispr.flowapp.analytics;

public final class RecentPaymentAppTracker$Companion {
    private RecentPaymentAppTracker$Companion() {
        new Object();
        return;
    }

    public RecentPaymentAppTracker$Companion(DefaultConstructorMarker p0) {
        new RecentPaymentAppTracker$Companion();
        return;
    }

    public final String recencyBucket(long p0) {
        if (if-gez(this)) goto L_8;
        return 0;
      L_8:
        if (if-gez(this)) goto L_12;
        return "lt_1m";
      L_12:
        if (if-gez("lt_1m")) goto L_1c;
        return "1_5m";
      L_1c:
        if (if-gez("1_5m")) goto L_26;
        return "5_10m";
      L_26:
        return 0;
    }

}

