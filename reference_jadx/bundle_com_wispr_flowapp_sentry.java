
// ===== FILE: com/wispr/flowapp/sentry/AccessibilityGhostMetrics.java =====
package com.wispr.flowapp.sentry;

import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.FlowLoggerKt;
import io.sentry.SentryLogLevel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import p000.db0;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J.\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J6\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J2\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J2\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005JB\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001fH\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AccessibilityGhostMetrics;", "", "<init>", "()V", "METRIC_EPISODE", "", "METRIC_RECOVERY_MS", "MSG_EPISODE", "logStormCap", "Lcom/wispr/flowapp/sentry/TelemetryStormCap;", "emitEpisode", "", "tags", "Lcom/wispr/flowapp/sentry/GhostEpisodeTags;", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "Lcom/wispr/flowapp/sentry/SessionInfo;", "deviceManufacturer", "androidVersion", "emitRecoveryMs", "recoveryMs", "", "emitEpisodeLog", "lossId", "durationMs", "buildEpisodeTags", "", "buildRecoveryTags", "buildLogAttributes", "safeEmit", "what", "block", "Lkotlin/Function0;", "TAG", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityGhostMetrics {
    public static final int $stable = 0;
    private static final String METRIC_EPISODE = "android.accessibility.ghost_episode";
    private static final String METRIC_RECOVERY_MS = "android.accessibility.ghost_recovery_ms";
    private static final String MSG_EPISODE = "accessibility_ghost_episode";
    private static final String TAG = "AccessibilityGhostMetrics";
    public static final AccessibilityGhostMetrics INSTANCE = new AccessibilityGhostMetrics();
    private static final TelemetryStormCap logStormCap = new TelemetryStormCap(60000, 20, null, 4, null);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GhostEpisodePhase.values().length];
            try {
                iArr[GhostEpisodePhase.CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GhostEpisodePhase.EXHAUSTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GhostEpisodePhase.PROBED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GhostEpisodePhase.RECOVERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AccessibilityGhostMetrics() {
    }

    private final void safeEmit(String what, Function0<Unit> block) {
        try {
            block.invoke();
        } catch (Exception e) {
            FlowLoggerKt.loge(TAG, sx2.m19184p("ghost telemetry emit failed (", what, "): ", e.getMessage()), (Throwable) e);
        }
    }

    public final Map<String, String> buildEpisodeTags(GhostEpisodeTags tags, SessionInfo session, String deviceManufacturer, String androidVersion) {
        tags.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        SentryStandardTagsKt.putSharedIdentityTags(mapBuilder, deviceManufacturer, androidVersion, session.getAppVersion(), session.isInternalUser());
        mapBuilder.put("phase", tags.getPhase().getTag());
        mapBuilder.put("ghost_kind", tags.getGhostKind());
        mapBuilder.put("probe", tags.getProbe());
        mapBuilder.put("attach_result", tags.getAttachResult());
        mapBuilder.put("recovery_path", tags.getRecoveryPath());
        mapBuilder.put("variant", tags.getVariant());
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildLogAttributes(GhostEpisodeTags tags, String lossId, long durationMs, SessionInfo session, String deviceManufacturer, String androidVersion) {
        tags.getClass();
        lossId.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        String anonymizedUserId = session.getAnonymizedUserId();
        if (anonymizedUserId != null) {
        }
        mapBuilder.putAll(INSTANCE.buildEpisodeTags(tags, session, deviceManufacturer, androidVersion));
        mapBuilder.put("loss_id", lossId);
        if (durationMs < 0) {
            durationMs = 0;
        }
        mapBuilder.put("duration_ms", String.valueOf(durationMs));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildRecoveryTags(GhostEpisodeTags tags, SessionInfo session, String deviceManufacturer, String androidVersion) {
        tags.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        SentryStandardTagsKt.putSharedIdentityTags(mapBuilder, deviceManufacturer, androidVersion, session.getAppVersion(), session.isInternalUser());
        mapBuilder.put("ghost_kind", tags.getGhostKind());
        mapBuilder.put("recovery_path", tags.getRecoveryPath());
        mapBuilder.put("variant", tags.getVariant());
        return mapBuilder.m14824b();
    }

    public final void emitEpisode(GhostEpisodeTags tags, SessionInfo session, String deviceManufacturer, String androidVersion) {
        tags.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        try {
            SentryStandardTagsKt.emitSentryCount(METRIC_EPISODE, INSTANCE.buildEpisodeTags(tags, session, deviceManufacturer, androidVersion));
        } catch (Exception e) {
            db0.m9174x("ghost telemetry emit failed (android.accessibility.ghost_episode): ", e.getMessage(), TAG, e);
        }
    }

    public final void emitEpisodeLog(GhostEpisodeTags tags, String lossId, long durationMs, SessionInfo session, String deviceManufacturer, String androidVersion) {
        SentryLogLevel sentryLogLevel;
        tags.getClass();
        lossId.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        try {
            if (logStormCap.admit()) {
                int i = WhenMappings.$EnumSwitchMapping$0[tags.getPhase().ordinal()];
                if (i == 1 || i == 2) {
                    sentryLogLevel = SentryLogLevel.WARN;
                } else {
                    if (i != 3 && i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    sentryLogLevel = SentryLogLevel.INFO;
                }
                SentryStandardTagsKt.emitSentryLog(sentryLogLevel, MSG_EPISODE, INSTANCE.buildLogAttributes(tags, lossId, durationMs, session, deviceManufacturer, androidVersion));
            }
        } catch (Exception e) {
            db0.m9174x("ghost telemetry emit failed (accessibility_ghost_episode): ", e.getMessage(), TAG, e);
        }
    }

    public final void emitRecoveryMs(long recoveryMs, GhostEpisodeTags tags, SessionInfo session, String deviceManufacturer, String androidVersion) {
        tags.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        if (recoveryMs < 0) {
            recoveryMs = 0;
        }
        try {
            SentryStandardTagsKt.emitSentryDistribution(METRIC_RECOVERY_MS, recoveryMs, INSTANCE.buildRecoveryTags(tags, session, deviceManufacturer, androidVersion));
        } catch (Exception e) {
            db0.m9174x("ghost telemetry emit failed (android.accessibility.ghost_recovery_ms): ", e.getMessage(), TAG, e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.boot.SelfKillRecord;
import com.wispr.flowapp.service.AndroidGhostDeviceState;
import io.sentry.SentryLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0012J\u0016\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010\u000f\u001a\u00020\u0010J2\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010!\u001a\u00020\u00072\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eJ&\u0010$\u001a\u0004\u0018\u00010\t2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eJ&\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\b\b\u0002\u0010(\u001a\u00020\u0007R\u000e\u0010)\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002¨\u0006-"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics;", "", "<init>", "()V", "buildUnexpectedTermination", "Lcom/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination;", "serviceStartedAtMs", "", "exitInfo", "Lcom/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot;", "nowMs", "computeDurationMs", "startedAtMs", "endedAtMs", "(JJ)Ljava/lang/Long;", "reasonName", "", "reason", "", "eventLevelForUnexpectedTermination", "Lio/sentry/SentryLevel;", "isExpectedExitReason", "", "isAccessibilityProcessExit", "processName", "isSentryReportableReason", "wasServing", "importance", "isSentryReportable", "sentryFingerprint", "", "selectReportableExits", "snapshots", "lastReportedTimestampMs", "excludedKills", "Lcom/wispr/data/boot/SelfKillRecord;", "latestAccessibilityExit", "isSelfKill", "snapshot", "kills", "windowMs", "SELF_KILL_WINDOW_MS", "SENTRY_FINGERPRINT_PREFIX", "ExitInfoSnapshot", "UnexpectedTermination", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityServiceLifecycleDiagnostics {
    public static final int $stable = 0;
    public static final AccessibilityServiceLifecycleDiagnostics INSTANCE = new AccessibilityServiceLifecycleDiagnostics();
    public static final long SELF_KILL_WINDOW_MS = 30000;
    public static final String SENTRY_FINGERPRINT_PREFIX = "accessibility-process-terminated";

    private AccessibilityServiceLifecycleDiagnostics() {
    }

    public static /* synthetic */ boolean isSelfKill$default(AccessibilityServiceLifecycleDiagnostics accessibilityServiceLifecycleDiagnostics, ExitInfoSnapshot exitInfoSnapshot, List list, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 30000;
        }
        return accessibilityServiceLifecycleDiagnostics.isSelfKill(exitInfoSnapshot, list, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ExitInfoSnapshot latestAccessibilityExit$default(AccessibilityServiceLifecycleDiagnostics accessibilityServiceLifecycleDiagnostics, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = EmptyList.f27311d;
        }
        return accessibilityServiceLifecycleDiagnostics.latestAccessibilityExit(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List selectReportableExits$default(AccessibilityServiceLifecycleDiagnostics accessibilityServiceLifecycleDiagnostics, List list, long j, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = EmptyList.f27311d;
        }
        return accessibilityServiceLifecycleDiagnostics.selectReportableExits(list, j, list2);
    }

    public final UnexpectedTermination buildUnexpectedTermination(long serviceStartedAtMs, ExitInfoSnapshot exitInfo, long nowMs) {
        exitInfo.getClass();
        Long computeDurationMs = computeDurationMs(serviceStartedAtMs, exitInfo.getTimestamp());
        if (computeDurationMs == null) {
            return null;
        }
        long longValue = computeDurationMs.longValue();
        long timestamp = exitInfo.getTimestamp();
        long timestamp2 = nowMs - exitInfo.getTimestamp();
        return new UnexpectedTermination(serviceStartedAtMs, timestamp, longValue, timestamp2 >= 0 ? timestamp2 : 0L, exitInfo.getReason(), reasonName(exitInfo.getReason()), exitInfo.getImportance(), exitInfo.getDescription(), exitInfo.getPssKb(), exitInfo.getRssKb());
    }

    public final Long computeDurationMs(long startedAtMs, long endedAtMs) {
        if (startedAtMs > 0 && endedAtMs >= startedAtMs) {
            return Long.valueOf(endedAtMs - startedAtMs);
        }
        return null;
    }

    public final SentryLevel eventLevelForUnexpectedTermination(int reason) {
        return (reason == 4 || reason == 5 || reason == 6 || reason == 7) ? SentryLevel.ERROR : SentryLevel.WARNING;
    }

    public final boolean isAccessibilityProcessExit(String processName) {
        return processName != null && C3328d.m15206m(processName, AndroidGhostDeviceState.ACCESSIBILITY_PROCESS_SUFFIX, false);
    }

    public final boolean isExpectedExitReason(int reason) {
        if (reason == 1 || reason == 8 || reason == 10 || reason == 11) {
            return true;
        }
        switch (reason) {
        }
        return true;
    }

    public final boolean isSelfKill(ExitInfoSnapshot snapshot, List<SelfKillRecord> kills, long windowMs) {
        snapshot.getClass();
        kills.getClass();
        if (snapshot.getPid() <= 0 || kills.isEmpty() || (!(snapshot.getReason() == 2 || snapshot.getReason() == 13) || kills.isEmpty())) {
            return false;
        }
        for (SelfKillRecord selfKillRecord : kills) {
            if (selfKillRecord.getPid() == snapshot.getPid() && snapshot.getTimestamp() >= selfKillRecord.getRecordedAtMs() && snapshot.getTimestamp() - selfKillRecord.getRecordedAtMs() <= windowMs) {
                return true;
            }
        }
        return false;
    }

    public final boolean isSentryReportable(int reason, int importance) {
        return isSentryReportableReason(reason) && wasServing(importance);
    }

    public final boolean isSentryReportableReason(int reason) {
        return reason != 13;
    }

    public final ExitInfoSnapshot latestAccessibilityExit(List<ExitInfoSnapshot> snapshots, List<SelfKillRecord> excludedKills) {
        Object obj;
        List<SelfKillRecord> list;
        snapshots.getClass();
        excludedKills.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : snapshots) {
            ExitInfoSnapshot exitInfoSnapshot = (ExitInfoSnapshot) obj2;
            AccessibilityServiceLifecycleDiagnostics accessibilityServiceLifecycleDiagnostics = INSTANCE;
            if (accessibilityServiceLifecycleDiagnostics.isAccessibilityProcessExit(exitInfoSnapshot.getProcessName())) {
                list = excludedKills;
                if (!isSelfKill$default(accessibilityServiceLifecycleDiagnostics, exitInfoSnapshot, list, 0L, 4, null)) {
                    arrayList.add(obj2);
                }
            } else {
                list = excludedKills;
            }
            excludedKills = list;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long timestamp = ((ExitInfoSnapshot) next).getTimestamp();
                do {
                    Object next2 = it.next();
                    long timestamp2 = ((ExitInfoSnapshot) next2).getTimestamp();
                    if (timestamp < timestamp2) {
                        next = next2;
                        timestamp = timestamp2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (ExitInfoSnapshot) obj;
    }

    public final String reasonName(int reason) {
        switch (reason) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "EXIT_SELF";
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
                return "INITIALIZATION_FAILURE";
            case 8:
                return "PERMISSION_CHANGE";
            case 9:
                return "EXCESSIVE_RESOURCE_USAGE";
            case 10:
                return "USER_REQUESTED";
            case 11:
                return "USER_STOPPED";
            case 12:
                return "DEPENDENCY_DIED";
            case 13:
                return "OTHER";
            case 14:
                return "FREEZER";
            case 15:
                return "PACKAGE_STATE_CHANGE";
            case 16:
                return "PACKAGE_UPDATED";
            default:
                return xp5.m20978j(reason, "UNKNOWN_");
        }
    }

    public final List<ExitInfoSnapshot> selectReportableExits(List<ExitInfoSnapshot> snapshots, long lastReportedTimestampMs, List<SelfKillRecord> excludedKills) {
        List<SelfKillRecord> list;
        snapshots.getClass();
        excludedKills.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : snapshots) {
            ExitInfoSnapshot exitInfoSnapshot = (ExitInfoSnapshot) obj;
            if (exitInfoSnapshot.getTimestamp() > lastReportedTimestampMs) {
                AccessibilityServiceLifecycleDiagnostics accessibilityServiceLifecycleDiagnostics = INSTANCE;
                if (accessibilityServiceLifecycleDiagnostics.isAccessibilityProcessExit(exitInfoSnapshot.getProcessName()) && !accessibilityServiceLifecycleDiagnostics.isExpectedExitReason(exitInfoSnapshot.getReason())) {
                    list = excludedKills;
                    if (!isSelfKill$default(accessibilityServiceLifecycleDiagnostics, exitInfoSnapshot, list, 0L, 4, null)) {
                        arrayList.add(obj);
                    }
                    excludedKills = list;
                }
            }
            list = excludedKills;
            excludedKills = list;
        }
        return arrayList;
    }

    public final List<String> sentryFingerprint(String reasonName) {
        reasonName.getClass();
        return C3246b.m14801j(SENTRY_FINGERPRINT_PREFIX, reasonName);
    }

    public final boolean wasServing(int importance) {
        return importance > 0 && importance <= 230;
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jo\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\bHÖ\u0081\u0004J\n\u0010-\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012Ê\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0002¨\u0006."}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination;", "", "serviceStartedAtMs", "", "exitTimestampMs", "durationMs", "timeSinceExitMs", "reasonCode", "", "reasonName", "", "importance", "description", "pssKb", "rssKb", "<init>", "(JJJJILjava/lang/String;ILjava/lang/String;JJ)V", "getServiceStartedAtMs", "()J", "getExitTimestampMs", "getDurationMs", "getTimeSinceExitMs", "getReasonCode", "()I", "getReasonName", "()Ljava/lang/String;", "getImportance", "getDescription", "getPssKb", "getRssKb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class UnexpectedTermination {
        public static final int $stable = 0;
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

        public /* synthetic */ UnexpectedTermination(long j, long j2, long j3, long j4, int i, String str, int i2, String str2, long j5, long j6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, j3, j4, i, str, i2, str2, (i3 & y13.f42929j) != 0 ? 0L : j5, (i3 & 512) != 0 ? 0L : j6);
        }

        public static /* synthetic */ UnexpectedTermination copy$default(UnexpectedTermination unexpectedTermination, long j, long j2, long j3, long j4, int i, String str, int i2, String str2, long j5, long j6, int i3, Object obj) {
            long j7;
            long j8;
            long j9 = (i3 & 1) != 0 ? unexpectedTermination.serviceStartedAtMs : j;
            long j10 = (i3 & 2) != 0 ? unexpectedTermination.exitTimestampMs : j2;
            long j11 = (i3 & 4) != 0 ? unexpectedTermination.durationMs : j3;
            long j12 = (i3 & 8) != 0 ? unexpectedTermination.timeSinceExitMs : j4;
            int i4 = (i3 & 16) != 0 ? unexpectedTermination.reasonCode : i;
            String str3 = (i3 & 32) != 0 ? unexpectedTermination.reasonName : str;
            int i5 = (i3 & 64) != 0 ? unexpectedTermination.importance : i2;
            String str4 = (i3 & 128) != 0 ? unexpectedTermination.description : str2;
            long j13 = (i3 & y13.f42929j) != 0 ? unexpectedTermination.pssKb : j5;
            if ((i3 & 512) != 0) {
                j7 = unexpectedTermination.rssKb;
                j8 = j9;
            } else {
                j7 = j6;
                j8 = j9;
            }
            return unexpectedTermination.copy(j8, j10, j11, j12, i4, str3, i5, str4, j13, j7);
        }

        /* renamed from: component1, reason: from getter */
        public final long getServiceStartedAtMs() {
            return this.serviceStartedAtMs;
        }

        /* renamed from: component10, reason: from getter */
        public final long getRssKb() {
            return this.rssKb;
        }

        /* renamed from: component2, reason: from getter */
        public final long getExitTimestampMs() {
            return this.exitTimestampMs;
        }

        /* renamed from: component3, reason: from getter */
        public final long getDurationMs() {
            return this.durationMs;
        }

        /* renamed from: component4, reason: from getter */
        public final long getTimeSinceExitMs() {
            return this.timeSinceExitMs;
        }

        /* renamed from: component5, reason: from getter */
        public final int getReasonCode() {
            return this.reasonCode;
        }

        /* renamed from: component6, reason: from getter */
        public final String getReasonName() {
            return this.reasonName;
        }

        /* renamed from: component7, reason: from getter */
        public final int getImportance() {
            return this.importance;
        }

        /* renamed from: component8, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component9, reason: from getter */
        public final long getPssKb() {
            return this.pssKb;
        }

        public final UnexpectedTermination copy(long serviceStartedAtMs, long exitTimestampMs, long durationMs, long timeSinceExitMs, int reasonCode, String reasonName, int importance, String description, long pssKb, long rssKb) {
            reasonName.getClass();
            return new UnexpectedTermination(serviceStartedAtMs, exitTimestampMs, durationMs, timeSinceExitMs, reasonCode, reasonName, importance, description, pssKb, rssKb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnexpectedTermination)) {
                return false;
            }
            UnexpectedTermination unexpectedTermination = (UnexpectedTermination) other;
            return this.serviceStartedAtMs == unexpectedTermination.serviceStartedAtMs && this.exitTimestampMs == unexpectedTermination.exitTimestampMs && this.durationMs == unexpectedTermination.durationMs && this.timeSinceExitMs == unexpectedTermination.timeSinceExitMs && this.reasonCode == unexpectedTermination.reasonCode && Intrinsics.m14858c(this.reasonName, unexpectedTermination.reasonName) && this.importance == unexpectedTermination.importance && Intrinsics.m14858c(this.description, unexpectedTermination.description) && this.pssKb == unexpectedTermination.pssKb && this.rssKb == unexpectedTermination.rssKb;
        }

        public final String getDescription() {
            return this.description;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final long getExitTimestampMs() {
            return this.exitTimestampMs;
        }

        public final int getImportance() {
            return this.importance;
        }

        public final long getPssKb() {
            return this.pssKb;
        }

        public final int getReasonCode() {
            return this.reasonCode;
        }

        public final String getReasonName() {
            return this.reasonName;
        }

        public final long getRssKb() {
            return this.rssKb;
        }

        public final long getServiceStartedAtMs() {
            return this.serviceStartedAtMs;
        }

        public final long getTimeSinceExitMs() {
            return this.timeSinceExitMs;
        }

        public int hashCode() {
            int m19169a = sx2.m19169a(this.importance, xp5.m20974f(sx2.m19169a(this.reasonCode, sx2.m19170b(sx2.m19170b(sx2.m19170b(Long.hashCode(this.serviceStartedAtMs) * 31, 31, this.exitTimestampMs), 31, this.durationMs), 31, this.timeSinceExitMs), 31), this.reasonName, 31), 31);
            String str = this.description;
            return Long.hashCode(this.rssKb) + sx2.m19170b((m19169a + (str == null ? 0 : str.hashCode())) * 31, 31, this.pssKb);
        }

        public String toString() {
            long j = this.serviceStartedAtMs;
            long j2 = this.exitTimestampMs;
            long j3 = this.durationMs;
            long j4 = this.timeSinceExitMs;
            int i = this.reasonCode;
            String str = this.reasonName;
            int i2 = this.importance;
            String str2 = this.description;
            long j5 = this.pssKb;
            long j6 = this.rssKb;
            StringBuilder m20984p = xp5.m20984p(j, "UnexpectedTermination(serviceStartedAtMs=", ", exitTimestampMs=");
            m20984p.append(j2);
            AbstractC2387g.m11477C(m20984p, ", durationMs=", j3, ", timeSinceExitMs=");
            m20984p.append(j4);
            m20984p.append(", reasonCode=");
            m20984p.append(i);
            m20984p.append(", reasonName=");
            m20984p.append(str);
            m20984p.append(", importance=");
            m20984p.append(i2);
            m20984p.append(", description=");
            m20984p.append(str2);
            m20984p.append(", pssKb=");
            m20984p.append(j5);
            m20984p.append(", rssKb=");
            m20984p.append(j6);
            m20984p.append(")");
            return m20984p.toString();
        }

        public UnexpectedTermination(long j, long j2, long j3, long j4, int i, String str, int i2, String str2, long j5, long j6) {
            str.getClass();
            this.serviceStartedAtMs = j;
            this.exitTimestampMs = j2;
            this.durationMs = j3;
            this.timeSinceExitMs = j4;
            this.reasonCode = i;
            this.reasonName = str;
            this.importance = i2;
            this.description = str2;
            this.pssKb = j5;
            this.rssKb = j6;
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J]\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010'\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0002¨\u0006("}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics$ExitInfoSnapshot;", "", "reason", "", "importance", DiagnosticsEntry.TIMESTAMP_KEY, "", "description", "", "processName", "pid", "pssKb", "rssKb", "<init>", "(IIJLjava/lang/String;Ljava/lang/String;IJJ)V", "getReason", "()I", "getImportance", "getTimestamp", "()J", "getDescription", "()Ljava/lang/String;", "getProcessName", "getPid", "getPssKb", "getRssKb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class ExitInfoSnapshot {
        public static final int $stable = 0;
        private final String description;
        private final int importance;
        private final int pid;
        private final String processName;
        private final long pssKb;
        private final int reason;
        private final long rssKb;
        private final long timestamp;

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ ExitInfoSnapshot(int r15, int r16, long r17, java.lang.String r19, java.lang.String r20, int r21, long r22, long r24, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
            /*
                r14 = this;
                r0 = r26
                r1 = r0 & 32
                if (r1 == 0) goto L9
                r1 = 0
                r9 = r1
                goto Lb
            L9:
                r9 = r21
            Lb:
                r1 = r0 & 64
                r2 = 0
                if (r1 == 0) goto L13
                r10 = r2
                goto L15
            L13:
                r10 = r22
            L15:
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L25
                r12 = r2
                r4 = r16
                r5 = r17
                r7 = r19
                r8 = r20
                r2 = r14
                r3 = r15
                goto L31
            L25:
                r12 = r24
                r2 = r14
                r3 = r15
                r4 = r16
                r5 = r17
                r7 = r19
                r8 = r20
            L31:
                r2.<init>(r3, r4, r5, r7, r8, r9, r10, r12)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wispr.flowapp.sentry.AccessibilityServiceLifecycleDiagnostics.ExitInfoSnapshot.<init>(int, int, long, java.lang.String, java.lang.String, int, long, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ ExitInfoSnapshot copy$default(ExitInfoSnapshot exitInfoSnapshot, int i, int i2, long j, String str, String str2, int i3, long j2, long j3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = exitInfoSnapshot.reason;
            }
            if ((i4 & 2) != 0) {
                i2 = exitInfoSnapshot.importance;
            }
            if ((i4 & 4) != 0) {
                j = exitInfoSnapshot.timestamp;
            }
            if ((i4 & 8) != 0) {
                str = exitInfoSnapshot.description;
            }
            if ((i4 & 16) != 0) {
                str2 = exitInfoSnapshot.processName;
            }
            if ((i4 & 32) != 0) {
                i3 = exitInfoSnapshot.pid;
            }
            if ((i4 & 64) != 0) {
                j2 = exitInfoSnapshot.pssKb;
            }
            if ((i4 & 128) != 0) {
                j3 = exitInfoSnapshot.rssKb;
            }
            long j4 = j3;
            int i5 = i3;
            String str3 = str;
            long j5 = j;
            return exitInfoSnapshot.copy(i, i2, j5, str3, str2, i5, j2, j4);
        }

        /* renamed from: component1, reason: from getter */
        public final int getReason() {
            return this.reason;
        }

        /* renamed from: component2, reason: from getter */
        public final int getImportance() {
            return this.importance;
        }

        /* renamed from: component3, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* renamed from: component4, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: component5, reason: from getter */
        public final String getProcessName() {
            return this.processName;
        }

        /* renamed from: component6, reason: from getter */
        public final int getPid() {
            return this.pid;
        }

        /* renamed from: component7, reason: from getter */
        public final long getPssKb() {
            return this.pssKb;
        }

        /* renamed from: component8, reason: from getter */
        public final long getRssKb() {
            return this.rssKb;
        }

        public final ExitInfoSnapshot copy(int reason, int importance, long timestamp, String description, String processName, int pid, long pssKb, long rssKb) {
            return new ExitInfoSnapshot(reason, importance, timestamp, description, processName, pid, pssKb, rssKb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExitInfoSnapshot)) {
                return false;
            }
            ExitInfoSnapshot exitInfoSnapshot = (ExitInfoSnapshot) other;
            return this.reason == exitInfoSnapshot.reason && this.importance == exitInfoSnapshot.importance && this.timestamp == exitInfoSnapshot.timestamp && Intrinsics.m14858c(this.description, exitInfoSnapshot.description) && Intrinsics.m14858c(this.processName, exitInfoSnapshot.processName) && this.pid == exitInfoSnapshot.pid && this.pssKb == exitInfoSnapshot.pssKb && this.rssKb == exitInfoSnapshot.rssKb;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getImportance() {
            return this.importance;
        }

        public final int getPid() {
            return this.pid;
        }

        public final String getProcessName() {
            return this.processName;
        }

        public final long getPssKb() {
            return this.pssKb;
        }

        public final int getReason() {
            return this.reason;
        }

        public final long getRssKb() {
            return this.rssKb;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            int m19170b = sx2.m19170b(sx2.m19169a(this.importance, Integer.hashCode(this.reason) * 31, 31), 31, this.timestamp);
            String str = this.description;
            int hashCode = (m19170b + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.processName;
            return Long.hashCode(this.rssKb) + sx2.m19170b(sx2.m19169a(this.pid, (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31, this.pssKb);
        }

        public String toString() {
            int i = this.reason;
            int i2 = this.importance;
            long j = this.timestamp;
            String str = this.description;
            String str2 = this.processName;
            int i3 = this.pid;
            long j2 = this.pssKb;
            long j3 = this.rssKb;
            StringBuilder m19192x = sx2.m19192x("ExitInfoSnapshot(reason=", i, i2, ", importance=", ", timestamp=");
            m19192x.append(j);
            m19192x.append(", description=");
            m19192x.append(str);
            m19192x.append(", processName=");
            m19192x.append(str2);
            m19192x.append(", pid=");
            m19192x.append(i3);
            AbstractC2387g.m11477C(m19192x, ", pssKb=", j2, ", rssKb=");
            return sx2.m19180l(j3, ")", m19192x);
        }

        public ExitInfoSnapshot(int i, int i2, long j, String str, String str2, int i3, long j2, long j3) {
            this.reason = i;
            this.importance = i2;
            this.timestamp = j;
            this.description = str;
            this.processName = str2;
            this.pid = i3;
            this.pssKb = j2;
            this.rssKb = j3;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AccessibilitySwitchOffMetrics.java =====
package com.wispr.flowapp.sentry;

import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import p000.db0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AccessibilitySwitchOffMetrics;", "", "<init>", "()V", "METRIC_SWITCH_OFF", "", "UNKNOWN", "emitIfSwitchOff", "", "switchOffProps", "", "deviceManufacturer", "TAG", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilitySwitchOffMetrics {
    public static final int $stable = 0;
    public static final AccessibilitySwitchOffMetrics INSTANCE = new AccessibilitySwitchOffMetrics();
    private static final String METRIC_SWITCH_OFF = "android.accessibility.switch_off";
    private static final String TAG = "AccessibilitySwitchOffMetrics";
    private static final String UNKNOWN = "unknown";

    private AccessibilitySwitchOffMetrics() {
    }

    public final void emitIfSwitchOff(Map<String, ? extends Object> switchOffProps, String deviceManufacturer) {
        String str;
        String obj;
        switchOffProps.getClass();
        deviceManufacturer.getClass();
        if (switchOffProps.isEmpty()) {
            return;
        }
        try {
            Pair pair = new Pair("device_manufacturer", deviceManufacturer);
            AnalyticsEvent.Property property = AnalyticsEvent.Property.PAYMENT_APP_RECENT;
            String key = property.getKey();
            Object obj2 = switchOffProps.get(property.getKey());
            String str2 = "unknown";
            if (obj2 == null || (str = obj2.toString()) == null) {
                str = "unknown";
            }
            Pair pair2 = new Pair(key, str);
            AnalyticsEvent.Property property2 = AnalyticsEvent.Property.INSTALLER;
            String key2 = property2.getKey();
            Object obj3 = switchOffProps.get(property2.getKey());
            if (obj3 != null && (obj = obj3.toString()) != null) {
                str2 = obj;
            }
            SentryStandardTagsKt.emitSentryCount(METRIC_SWITCH_OFF, C3248c.m14838f(pair, pair2, new Pair(key2, str2)));
        } catch (Exception e) {
            db0.m9174x("switch-off metric emit failed: ", e.getMessage(), TAG, e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$lifecycleObserver$1$onStart$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$lifecycleObserver$1$onStart$1", m19201f = "AppLivenessCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$lifecycleObserver$1$onStart$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppLivenessCoordinator$lifecycleObserver$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLivenessCoordinator$lifecycleObserver$1$onStart$1(AppLivenessCoordinator$lifecycleObserver$1 appLivenessCoordinator$lifecycleObserver$1, nv0<? super AppLivenessCoordinator$lifecycleObserver$1$onStart$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = appLivenessCoordinator$lifecycleObserver$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AppLivenessCoordinator$lifecycleObserver$1$onStart$1 appLivenessCoordinator$lifecycleObserver$1$onStart$1 = new AppLivenessCoordinator$lifecycleObserver$1$onStart$1(this.this$0, nv0Var);
        appLivenessCoordinator$lifecycleObserver$1$onStart$1.L$0 = obj;
        return appLivenessCoordinator$lifecycleObserver$1$onStart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$lifecycleObserver$1$onStart$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object m22777persistd1pmJ48;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            u55 u55Var = Result.f27295e;
            AppLivenessCoordinator appLivenessCoordinator = AppLivenessCoordinator.INSTANCE;
            appLivenessCoordinator.sampleBound();
            appLivenessCoordinator.maybeRollOver();
            m22777persistd1pmJ48 = appLivenessCoordinator.m22777persistd1pmJ48();
            m14747a = Result.m14742a(m22777persistd1pmJ48);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        AppLivenessCoordinator$lifecycleObserver$1 appLivenessCoordinator$lifecycleObserver$1 = this.this$0;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            appLivenessCoordinator$lifecycleObserver$1.log(m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$lifecycleObserver$1$onStop$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$lifecycleObserver$1$onStop$1", m19201f = "AppLivenessCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$lifecycleObserver$1$onStop$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppLivenessCoordinator$lifecycleObserver$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLivenessCoordinator$lifecycleObserver$1$onStop$1(AppLivenessCoordinator$lifecycleObserver$1 appLivenessCoordinator$lifecycleObserver$1, nv0<? super AppLivenessCoordinator$lifecycleObserver$1$onStop$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = appLivenessCoordinator$lifecycleObserver$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AppLivenessCoordinator$lifecycleObserver$1$onStop$1 appLivenessCoordinator$lifecycleObserver$1$onStop$1 = new AppLivenessCoordinator$lifecycleObserver$1$onStop$1(this.this$0, nv0Var);
        appLivenessCoordinator$lifecycleObserver$1$onStop$1.L$0 = obj;
        return appLivenessCoordinator$lifecycleObserver$1$onStop$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$lifecycleObserver$1$onStop$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object m22777persistd1pmJ48;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            u55 u55Var = Result.f27295e;
            AppLivenessCoordinator appLivenessCoordinator = AppLivenessCoordinator.INSTANCE;
            appLivenessCoordinator.sampleBound();
            m22777persistd1pmJ48 = appLivenessCoordinator.m22777persistd1pmJ48();
            m14747a = Result.m14742a(m22777persistd1pmJ48);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        AppLivenessCoordinator$lifecycleObserver$1 appLivenessCoordinator$lifecycleObserver$1 = this.this$0;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            appLivenessCoordinator$lifecycleObserver$1.log(m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$lifecycleObserver$1.java =====
package com.wispr.flowapp.sentry;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.ec3;

@Metadata(m14735d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m14736d2 = {"com/wispr/flowapp/sentry/AppLivenessCoordinator$lifecycleObserver$1", "Landroidx/lifecycle/DefaultLifecycleObserver;", "", "t", "", "log", "(Ljava/lang/Throwable;)V", "Lec3;", "owner", "onStart", "(Lec3;)V", "onStop", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$lifecycleObserver$1 implements DefaultLifecycleObserver {
    /* JADX INFO: Access modifiers changed from: private */
    public final void log(Throwable t) {
        db0.m9175y("lifecycle transition failed: ", t.getMessage(), "AppLivenessCoordinator", t);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onCreate(ec3 ec3Var) {
        super.onCreate(ec3Var);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onDestroy(ec3 ec3Var) {
        super.onDestroy(ec3Var);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onPause(ec3 ec3Var) {
        super.onPause(ec3Var);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(ec3 ec3Var) {
        super.onResume(ec3Var);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(ec3 owner) {
        AtomicBoolean atomicBoolean;
        CoroutineScope coroutineScope;
        owner.getClass();
        atomicBoolean = AppLivenessCoordinator.suspended;
        if (atomicBoolean.get()) {
            return;
        }
        coroutineScope = AppLivenessCoordinator.scope;
        BuildersKt.m15240d(coroutineScope, null, null, new AppLivenessCoordinator$lifecycleObserver$1$onStart$1(this, null), 3);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(ec3 owner) {
        AtomicBoolean atomicBoolean;
        CoroutineScope coroutineScope;
        owner.getClass();
        atomicBoolean = AppLivenessCoordinator.suspended;
        if (atomicBoolean.get()) {
            return;
        }
        coroutineScope = AppLivenessCoordinator.scope;
        BuildersKt.m15240d(coroutineScope, null, null, new AppLivenessCoordinator$lifecycleObserver$1$onStop$1(this, null), 3);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$onFlagsLoaded$1.java =====
package com.wispr.flowapp.sentry;

import com.wispr.analytics.FeatureFlagsState;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$onFlagsLoaded$1", m19201f = "AppLivenessCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$onFlagsLoaded$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public AppLivenessCoordinator$onFlagsLoaded$1(nv0<? super AppLivenessCoordinator$onFlagsLoaded$1> nv0Var) {
        super(2, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invokeSuspend$lambda$0$0() {
        Function0 function0;
        BubbleVisibilityDailySampling bubbleVisibilityDailySampling = BubbleVisibilityDailySampling.INSTANCE;
        function0 = AppLivenessCoordinator.resolveDailyVariant;
        return bubbleVisibilityDailySampling.variantToBps((String) function0.invoke());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AppLivenessCoordinator$onFlagsLoaded$1 appLivenessCoordinator$onFlagsLoaded$1 = new AppLivenessCoordinator$onFlagsLoaded$1(nv0Var);
        appLivenessCoordinator$onFlagsLoaded$1.L$0 = obj;
        return appLivenessCoordinator$onFlagsLoaded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$onFlagsLoaded$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        String currentUserId;
        AtomicBoolean atomicBoolean;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            u55 u55Var = Result.f27295e;
            BubbleVisibilityDailyArm bubbleVisibilityDailyArm = BubbleVisibilityDailyArm.INSTANCE;
            FeatureFlagsState featureFlagsState = FeatureFlagsState.INSTANCE;
            bubbleVisibilityDailyArm.refresh(featureFlagsState.isLoaded(), featureFlagsState.getLoadCount(), new C1858a());
            AppLivenessCoordinator appLivenessCoordinator = AppLivenessCoordinator.INSTANCE;
            appLivenessCoordinator.m22775drainPendingEmitsd1pmJ48();
            currentUserId = appLivenessCoordinator.currentUserId();
            int variantBps = bubbleVisibilityDailyArm.getVariantBps();
            boolean z = false;
            boolean shouldEmit = currentUserId == null ? variantBps != 0 : BubbleVisibilityDailySampling.INSTANCE.shouldEmit(currentUserId, variantBps);
            atomicBoolean = AppLivenessCoordinator.suspended;
            if (featureFlagsState.isLoaded() && !shouldEmit) {
                z = true;
            }
            atomicBoolean.set(z);
            m14747a = Unit.f27308a;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("onFlagsLoaded failed: ", m14743b.getMessage(), "AppLivenessCoordinator", m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$onServiceBoundChanged$1.java =====
package com.wispr.flowapp.sentry;

import android.os.SystemClock;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$onServiceBoundChanged$1", m19201f = "AppLivenessCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$onServiceBoundChanged$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ boolean $bound;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLivenessCoordinator$onServiceBoundChanged$1(boolean z, nv0<? super AppLivenessCoordinator$onServiceBoundChanged$1> nv0Var) {
        super(2, nv0Var);
        this.$bound = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppLivenessCoordinator$onServiceBoundChanged$1(this.$bound, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$onServiceBoundChanged$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        BubbleVisibilityDailyStore.INSTANCE.sampleServiceBound(this.$bound, SystemClock.elapsedRealtime());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$requestFlush$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u55;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$requestFlush$1", m19201f = "AppLivenessCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$requestFlush$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public AppLivenessCoordinator$requestFlush$1(nv0<? super AppLivenessCoordinator$requestFlush$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AppLivenessCoordinator$requestFlush$1 appLivenessCoordinator$requestFlush$1 = new AppLivenessCoordinator$requestFlush$1(nv0Var);
        appLivenessCoordinator$requestFlush$1.L$0 = obj;
        return appLivenessCoordinator$requestFlush$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$requestFlush$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m14747a;
        Object m22777persistd1pmJ48;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        try {
            u55 u55Var = Result.f27295e;
            AppLivenessCoordinator appLivenessCoordinator = AppLivenessCoordinator.INSTANCE;
            appLivenessCoordinator.sampleBound();
            appLivenessCoordinator.maybeRollOver();
            m22777persistd1pmJ48 = appLivenessCoordinator.m22777persistd1pmJ48();
            m14747a = Result.m14742a(m22777persistd1pmJ48);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("requestFlush failed: ", m14743b.getMessage(), "AppLivenessCoordinator", m14743b);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$start$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$start$1", m19201f = "AppLivenessCoordinator.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;

    public AppLivenessCoordinator$start$1(nv0<? super AppLivenessCoordinator$start$1> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AppLivenessCoordinator$start$1(nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        AppLivenessCoordinator.INSTANCE.m22779reconcileOnStartd1pmJ48();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator$start$2.java =====
package com.wispr.flowapp.sentry;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.AppLivenessCoordinator$start$2", m19201f = "AppLivenessCoordinator.kt", m19202l = {115}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator$start$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public AppLivenessCoordinator$start$2(nv0<? super AppLivenessCoordinator$start$2> nv0Var) {
        super(2, nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        AppLivenessCoordinator$start$2 appLivenessCoordinator$start$2 = new AppLivenessCoordinator$start$2(nv0Var);
        appLivenessCoordinator$start$2.L$0 = obj;
        return appLivenessCoordinator$start$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AppLivenessCoordinator$start$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002c -> B:5:0x002f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (CoroutineScopeKt.m15290d(coroutineScope)) {
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            AppLivenessCoordinator.INSTANCE.m22776onLivenessTickd1pmJ48();
            if (CoroutineScopeKt.m15290d(coroutineScope)) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.m15300b(300000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                AppLivenessCoordinator.INSTANCE.m22776onLivenessTickd1pmJ48();
                if (CoroutineScopeKt.m15290d(coroutineScope)) {
                    return Unit.f27308a;
                }
            }
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AppLivenessCoordinator.java =====
package com.wispr.flowapp.sentry;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.flowapp.sentry.DeviceStateProbe;
import com.wispr.flowapp.sentry.DowntimeRecord;
import com.wispr.flowapp.sentry.LivenessSessionRecord;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.AbstractC3253e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC2387g;
import p000.C3745u6;
import p000.db0;
import p000.ny4;
import p000.ok0;
import p000.qm1;
import p000.ra0;
import p000.rp2;
import p000.u55;
import p000.um3;
import p000.xp5;
import p000.yp2;

@Metadata(m14735d1 = {"\u0000³\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000*\u0001/\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001}B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aJ\u0006\u0010!\u001a\u00020\u001fJ\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001dJ\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020\u001fJ\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0'H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001f0'H\u0002¢\u0006\u0004\b+\u0010)J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001f0'H\u0002¢\u0006\u0004\b-\u0010)J\b\u00101\u001a\u00020\u001fH\u0002J\b\u00102\u001a\u00020\u001dH\u0002J(\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020:H\u0002J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001f0'H\u0002¢\u0006\u0004\b<\u0010)J\b\u0010=\u001a\u00020\u001fH\u0002J\n\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u0014\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010A\u001a\u0004\u0018\u00010?H\u0002J\u001c\u0010B\u001a\u0004\u0018\u00010\u000e2\b\u0010A\u001a\u0004\u0018\u00010?2\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020:H\u0002J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J#\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001f0'2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\bJ\u0010KJ\b\u0010L\u001a\u00020\u001fH\u0002J\n\u0010M\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010N\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020\u001bH\u0002J\u001c\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002J\u0016\u0010R\u001a\u00020\u001f2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002J\b\u0010S\u001a\u00020\u001fH\u0002J\u000e\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002J\u0012\u0010U\u001a\u0004\u0018\u0001072\u0006\u0010V\u001a\u00020\u001bH\u0002J\b\u0010W\u001a\u00020\u001fH\u0002J\f\u0010X\u001a\u00020Y*\u00020\u0010H\u0002J\f\u0010X\u001a\u00020Y*\u000207H\u0002J\f\u0010Z\u001a\u000207*\u00020YH\u0002J\u0010\u0010[\u001a\u00020Y2\u0006\u0010\\\u001a\u00020]H\u0002J\f\u0010^\u001a\u00020\u0010*\u00020YH\u0002J\f\u0010_\u001a\u00020\u000e*\u00020\u000eH\u0002J\f\u0010X\u001a\u00020Y*\u00020\u000eH\u0002J\f\u0010`\u001a\u00020\u000e*\u00020YH\u0002J\b\u0010a\u001a\u00020\u001bH\u0002J\u0010\u0010b\u001a\u00020\u001b2\u0006\u0010c\u001a\u00020DH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100R\u000e\u0010d\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010o\u001a\n q*\u0004\u0018\u00010p0pX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020DX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020DX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020DX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020DX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020DX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\r\b\u007f\u0012\t\b\u0080\u0001\u0012\u0004\b\u0003\u0010\u0002¨\u0006~"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AppLivenessCoordinator;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "restored", "pendingDowntime", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/flowapp/sentry/DowntimeRecord;", "pendingLivenessSession", "", "Lcom/wispr/flowapp/sentry/LivenessSessionRecord;", "pendingDayEmit", "Lcom/wispr/flowapp/sentry/AppLivenessCoordinator$CompletedDay;", "lastPersistElapsedMs", "Ljava/util/concurrent/atomic/AtomicLong;", "livenessTickCount", "suspended", "appContext", "Landroid/content/Context;", "prefs", "Lcom/wispr/data/preferences/SharedPrefsManager;", "resolveDailyVariant", "Lkotlin/Function0;", "", "isServiceBound", "", "start", "", "context", "onFlagsLoaded", "onServiceBoundChanged", LivenessSessionRecord.STATE_BOUND, "requestFlush", "persistNow", "reconcileOnStart", "Lkotlin/Result;", "reconcileOnStart-d1pmJ48", "()Ljava/lang/Object;", "onLivenessTick", "onLivenessTick-d1pmJ48", "drainPendingEmits", "drainPendingEmits-d1pmJ48", "lifecycleObserver", "com/wispr/flowapp/sentry/AppLivenessCoordinator$lifecycleObserver$1", "Lcom/wispr/flowapp/sentry/AppLivenessCoordinator$lifecycleObserver$1;", "sampleBound", "maybeRollOver", "emitDay", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "Lcom/wispr/flowapp/sentry/SessionInfo;", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;", "day", "bps", "", "persist", "persist-d1pmJ48", "restoreStore", "readMostRecentMainProcessExit", "Landroid/app/ApplicationExitInfo;", "computeDowntime", "exit", "computeLivenessSession", "heartbeatIntervalMs", "", "isCleanExit", "reason", "loadPendingLiveness", "persistPendingLiveness", "records", "persistPendingLiveness-IoAF18A", "(Ljava/util/List;)Ljava/lang/Object;", "clearPendingLiveness", "currentUserId", "storeOwnerMatches", "userId", "capPendingDays", "days", "setPendingDays", "clearPendingDays", "loadPendingDays", "loadDeviceSnapshot", "forDay", "maybePersistDeviceSnapshot", "toJson", "Lorg/json/JSONObject;", "toDeviceSnapshot", "rowToJson", "row", "Lcom/wispr/flowapp/sentry/BubbleAppRow;", "toCompletedDay", "stampedWithRecoveryContext", "toLivenessRecord", "todayUtc", "dayUtcOf", "wallclockMs", "PREF_KEY_DAILY_STATE", "PREF_KEY_SESSION_START", "PREF_KEY_LAST_ALIVE", "PREF_KEY_SESSION_START_ELAPSED", "PREF_KEY_LAST_ALIVE_ELAPSED", "PREF_KEY_HEARTBEAT_INTERVAL", "PREF_KEY_PENDING_LIVENESS", "PREF_KEY_PENDING_DAY", "PREF_KEY_PENDING_DAYS_DROPPED", "PREF_KEY_DAILY_OWNER", "PREF_KEY_DEVICE_SNAPSHOT", "DAY_FORMAT", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "MIN_DOWNTIME_MS", "FLUSH_THROTTLE_MS", "LIVENESS_HEARTBEAT_MS", "LIVENESS_PERSIST_EVERY_N_TICKS", "DEVICE_SNAPSHOT_REFRESH_MS", "MAX_PENDING_LIVENESS", "MAX_PENDING_DAYS", "EXIT_FETCH_COUNT", "EMITTED_VIA_ROLLOVER", "EMITTED_VIA_RESTART", "TAG", "CompletedDay", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AppLivenessCoordinator {
    public static final int $stable = 0;
    private static final DateTimeFormatter DAY_FORMAT;
    private static final long DEVICE_SNAPSHOT_REFRESH_MS = 3600000;
    private static final String EMITTED_VIA_RESTART = "restart_reconcile";
    private static final String EMITTED_VIA_ROLLOVER = "rollover";
    private static final int EXIT_FETCH_COUNT = 10;
    private static final long FLUSH_THROTTLE_MS = 120000;
    public static final AppLivenessCoordinator INSTANCE = new AppLivenessCoordinator();
    private static final long LIVENESS_HEARTBEAT_MS = 300000;
    private static final long LIVENESS_PERSIST_EVERY_N_TICKS = 2;
    private static final int MAX_PENDING_DAYS = 3;
    private static final int MAX_PENDING_LIVENESS = 5;
    private static final long MIN_DOWNTIME_MS = 60000;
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
    private static Function0<Boolean> isServiceBound;
    private static final AtomicLong lastPersistElapsedMs;
    private static final AppLivenessCoordinator$lifecycleObserver$1 lifecycleObserver;
    private static final AtomicLong livenessTickCount;
    private static final AtomicReference<List<CompletedDay>> pendingDayEmit;
    private static final AtomicReference<DowntimeRecord> pendingDowntime;
    private static final AtomicReference<List<LivenessSessionRecord>> pendingLivenessSession;
    private static SharedPrefsManager prefs;
    private static Function0<String> resolveDailyVariant;
    private static final AtomicBoolean restored;
    private static final CoroutineScope scope;
    private static final AtomicBoolean started;
    private static final AtomicBoolean suspended;

    @Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AppLivenessCoordinator$CompletedDay;", "", "day", "", "emittedVia", "rows", "", "Lcom/wispr/flowapp/sentry/BubbleAppRow;", "device", "Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "snapshot", "Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;)V", "getDay", "()Ljava/lang/String;", "getEmittedVia", "getRows", "()Ljava/util/List;", "getDevice", "()Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "getSnapshot", "()Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class CompletedDay {
        private final String day;
        private final BubbleDeviceCounters device;
        private final String emittedVia;
        private final List<BubbleAppRow> rows;
        private final DeviceStateSnapshot snapshot;

        public CompletedDay(String str, String str2, List<BubbleAppRow> list, BubbleDeviceCounters bubbleDeviceCounters, DeviceStateSnapshot deviceStateSnapshot) {
            str.getClass();
            str2.getClass();
            list.getClass();
            bubbleDeviceCounters.getClass();
            this.day = str;
            this.emittedVia = str2;
            this.rows = list;
            this.device = bubbleDeviceCounters;
            this.snapshot = deviceStateSnapshot;
        }

        public static /* synthetic */ CompletedDay copy$default(CompletedDay completedDay, String str, String str2, List list, BubbleDeviceCounters bubbleDeviceCounters, DeviceStateSnapshot deviceStateSnapshot, int i, Object obj) {
            if ((i & 1) != 0) {
                str = completedDay.day;
            }
            if ((i & 2) != 0) {
                str2 = completedDay.emittedVia;
            }
            if ((i & 4) != 0) {
                list = completedDay.rows;
            }
            if ((i & 8) != 0) {
                bubbleDeviceCounters = completedDay.device;
            }
            if ((i & 16) != 0) {
                deviceStateSnapshot = completedDay.snapshot;
            }
            DeviceStateSnapshot deviceStateSnapshot2 = deviceStateSnapshot;
            List list2 = list;
            return completedDay.copy(str, str2, list2, bubbleDeviceCounters, deviceStateSnapshot2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDay() {
            return this.day;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEmittedVia() {
            return this.emittedVia;
        }

        public final List<BubbleAppRow> component3() {
            return this.rows;
        }

        /* renamed from: component4, reason: from getter */
        public final BubbleDeviceCounters getDevice() {
            return this.device;
        }

        /* renamed from: component5, reason: from getter */
        public final DeviceStateSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final CompletedDay copy(String day, String emittedVia, List<BubbleAppRow> rows, BubbleDeviceCounters device, DeviceStateSnapshot snapshot) {
            day.getClass();
            emittedVia.getClass();
            rows.getClass();
            device.getClass();
            return new CompletedDay(day, emittedVia, rows, device, snapshot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletedDay)) {
                return false;
            }
            CompletedDay completedDay = (CompletedDay) other;
            return Intrinsics.m14858c(this.day, completedDay.day) && Intrinsics.m14858c(this.emittedVia, completedDay.emittedVia) && Intrinsics.m14858c(this.rows, completedDay.rows) && Intrinsics.m14858c(this.device, completedDay.device) && Intrinsics.m14858c(this.snapshot, completedDay.snapshot);
        }

        public final String getDay() {
            return this.day;
        }

        public final BubbleDeviceCounters getDevice() {
            return this.device;
        }

        public final String getEmittedVia() {
            return this.emittedVia;
        }

        public final List<BubbleAppRow> getRows() {
            return this.rows;
        }

        public final DeviceStateSnapshot getSnapshot() {
            return this.snapshot;
        }

        public int hashCode() {
            int hashCode = (this.device.hashCode() + xp5.m20972d(xp5.m20974f(this.day.hashCode() * 31, this.emittedVia, 31), 31, this.rows)) * 31;
            DeviceStateSnapshot deviceStateSnapshot = this.snapshot;
            return hashCode + (deviceStateSnapshot == null ? 0 : deviceStateSnapshot.hashCode());
        }

        public String toString() {
            String str = this.day;
            String str2 = this.emittedVia;
            List<BubbleAppRow> list = this.rows;
            BubbleDeviceCounters bubbleDeviceCounters = this.device;
            DeviceStateSnapshot deviceStateSnapshot = this.snapshot;
            StringBuilder m11491m = AbstractC2387g.m11491m("CompletedDay(day=", str, ", emittedVia=", str2, ", rows=");
            m11491m.append(list);
            m11491m.append(", device=");
            m11491m.append(bubbleDeviceCounters);
            m11491m.append(", snapshot=");
            m11491m.append(deviceStateSnapshot);
            m11491m.append(")");
            return m11491m.toString();
        }
    }

    static {
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        scope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, DefaultIoScheduler.f29260e.mo9895J0(1)));
        started = new AtomicBoolean(false);
        restored = new AtomicBoolean(false);
        pendingDowntime = new AtomicReference<>(null);
        EmptyList emptyList = EmptyList.f27311d;
        pendingLivenessSession = new AtomicReference<>(emptyList);
        pendingDayEmit = new AtomicReference<>(emptyList);
        lastPersistElapsedMs = new AtomicLong(0L);
        livenessTickCount = new AtomicLong(0L);
        suspended = new AtomicBoolean(false);
        resolveDailyVariant = new C3745u6(22);
        isServiceBound = new C3745u6(23);
        lifecycleObserver = new AppLivenessCoordinator$lifecycleObserver$1();
        DAY_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE.withZone(ZoneOffset.UTC);
    }

    private AppLivenessCoordinator() {
    }

    private final List<CompletedDay> capPendingDays(List<CompletedDay> days) {
        int size = days.size() - 3;
        if (size < 0) {
            size = 0;
        }
        if (size > 0) {
            SharedPrefsManager sharedPrefsManager = prefs;
            if (sharedPrefsManager == null) {
                Intrinsics.m14864i("prefs");
                throw null;
            }
            if (sharedPrefsManager == null) {
                Intrinsics.m14864i("prefs");
                throw null;
            }
            SharedPrefsManager.putLong$default(sharedPrefsManager, PREF_KEY_PENDING_DAYS_DROPPED, sharedPrefsManager.getLong(PREF_KEY_PENDING_DAYS_DROPPED, 0L) + size, false, 4, null);
        }
        return CollectionsKt.m14780k0(3, days);
    }

    private final void clearPendingDays() {
        pendingDayEmit.set(EmptyList.f27311d);
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager != null) {
            sharedPrefsManager.remove(PREF_KEY_PENDING_DAY, true);
        } else {
            Intrinsics.m14864i("prefs");
            throw null;
        }
    }

    private final void clearPendingLiveness() {
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager != null) {
            sharedPrefsManager.remove(PREF_KEY_PENDING_LIVENESS, true);
        } else {
            Intrinsics.m14864i("prefs");
            throw null;
        }
    }

    private final DowntimeRecord computeDowntime(ApplicationExitInfo exit) {
        DowntimeRecord.LastState lastState;
        if (exit == null) {
            return null;
        }
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        long j = sharedPrefsManager.getLong(PREF_KEY_LAST_ALIVE, 0L);
        if (j > 0 && exit.getTimestamp() < j) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long timestamp = currentTimeMillis - exit.getTimestamp();
        long j2 = timestamp < 0 ? 0L : timestamp;
        if (j2 < 60000) {
            return null;
        }
        Boolean lastBoundStateOrNull = BubbleVisibilityDailyStore.INSTANCE.lastBoundStateOrNull();
        if (Intrinsics.m14858c(lastBoundStateOrNull, Boolean.TRUE)) {
            lastState = DowntimeRecord.LastState.BOUND;
        } else if (Intrinsics.m14858c(lastBoundStateOrNull, Boolean.FALSE)) {
            lastState = DowntimeRecord.LastState.UNBOUND;
        } else {
            if (lastBoundStateOrNull != null) {
                ra0.m18540d();
                return null;
            }
            lastState = DowntimeRecord.LastState.UNKNOWN;
        }
        return new DowntimeRecord(j2, exit.getTimestamp(), currentTimeMillis, SystemClock.elapsedRealtime() < j2, isCleanExit(exit.getReason()) ? DowntimeRecord.ShutdownKind.CLEAN : DowntimeRecord.ShutdownKind.UNEXPECTED, AccessibilityServiceLifecycleDiagnostics.INSTANCE.reasonName(exit.getReason()), lastState);
    }

    private final LivenessSessionRecord computeLivenessSession(ApplicationExitInfo exit, long heartbeatIntervalMs) {
        String str;
        LivenessSessionRecord.Companion companion = LivenessSessionRecord.INSTANCE;
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        long j = sharedPrefsManager.getLong(PREF_KEY_SESSION_START, 0L);
        SharedPrefsManager sharedPrefsManager2 = prefs;
        if (sharedPrefsManager2 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        long j2 = sharedPrefsManager2.getLong(PREF_KEY_LAST_ALIVE, 0L);
        long currentTimeMillis = System.currentTimeMillis();
        Long valueOf = exit != null ? Long.valueOf(exit.getTimestamp()) : null;
        if (exit == null || (str = AccessibilityServiceLifecycleDiagnostics.INSTANCE.reasonName(exit.getReason())) == null) {
            str = "unknown";
        }
        SharedPrefsManager sharedPrefsManager3 = prefs;
        if (sharedPrefsManager3 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        long j3 = sharedPrefsManager3.getLong(PREF_KEY_SESSION_START_ELAPSED, 0L);
        SharedPrefsManager sharedPrefsManager4 = prefs;
        if (sharedPrefsManager4 != null) {
            return companion.reconstruct(j, j2, currentTimeMillis, valueOf, str, heartbeatIntervalMs, j3, sharedPrefsManager4.getLong(PREF_KEY_LAST_ALIVE_ELAPSED, 0L));
        }
        Intrinsics.m14864i("prefs");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String currentUserId() {
        String anonymizedUserId = SentryIdentityHolderKt.processSessionInfo().getAnonymizedUserId();
        if (anonymizedUserId == null || StringsKt.m15169N(anonymizedUserId)) {
            return null;
        }
        return anonymizedUserId;
    }

    private final String dayUtcOf(long wallclockMs) {
        String format = DAY_FORMAT.format(Instant.ofEpochMilli(wallclockMs));
        format.getClass();
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: drainPendingEmits-d1pmJ48, reason: not valid java name */
    public final Object m22775drainPendingEmitsd1pmJ48() {
        Object m14747a;
        CompletedDay completedDay;
        BubbleDeviceCounters copy;
        try {
            u55 u55Var = Result.f27295e;
            if (FeatureFlagsState.INSTANCE.isLoaded()) {
                int variantBps = BubbleVisibilityDailyArm.INSTANCE.getVariantBps();
                SessionInfo processSessionInfo = SentryIdentityHolderKt.processSessionInfo();
                String anonymizedUserId = processSessionInfo.getAnonymizedUserId();
                if (anonymizedUserId != null) {
                    boolean storeOwnerMatches = storeOwnerMatches(anonymizedUserId);
                    if (BubbleVisibilityDailySampling.INSTANCE.shouldEmit(anonymizedUserId, variantBps)) {
                        DeviceStateProbe deviceStateProbe = DeviceStateProbe.INSTANCE;
                        Context context = appContext;
                        if (context == null) {
                            Intrinsics.m14864i("appContext");
                            throw null;
                        }
                        DeviceStateSnapshot capture = deviceStateProbe.capture(context);
                        DowntimeRecord andSet = pendingDowntime.getAndSet(null);
                        if (andSet != null) {
                            BubbleVisibilityDailyMetrics.INSTANCE.emitDowntime(processSessionInfo, capture, andSet, variantBps);
                        }
                        List<LivenessSessionRecord> andSet2 = pendingLivenessSession.getAndSet(EmptyList.f27311d);
                        andSet2.getClass();
                        for (LivenessSessionRecord livenessSessionRecord : andSet2) {
                            BubbleVisibilityDailyMetrics.INSTANCE.emitLivenessSession(processSessionInfo, capture, livenessSessionRecord, dayUtcOf(livenessSessionRecord.getSessionStartWallclock()), variantBps);
                        }
                        clearPendingLiveness();
                        List<CompletedDay> andSet3 = pendingDayEmit.getAndSet(EmptyList.f27311d);
                        if (storeOwnerMatches) {
                            andSet3.getClass();
                            if (!andSet3.isEmpty()) {
                                SharedPrefsManager sharedPrefsManager = prefs;
                                if (sharedPrefsManager == null) {
                                    Intrinsics.m14864i("prefs");
                                    throw null;
                                }
                                long j = sharedPrefsManager.getLong(PREF_KEY_PENDING_DAYS_DROPPED, 0L);
                                int i = 0;
                                for (Object obj : andSet3) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        C3246b.m14806o();
                                        throw null;
                                    }
                                    CompletedDay completedDay2 = (CompletedDay) obj;
                                    if (i != 0 || j <= 0) {
                                        completedDay = completedDay2;
                                    } else {
                                        copy = r13.copy((r29 & 1) != 0 ? r13.msServiceBound : 0L, (r29 & 2) != 0 ? r13.msServiceUnbound : 0L, (r29 & 4) != 0 ? r13.focusSuppressed : 0L, (r29 & 8) != 0 ? r13.focusEligibleTotal : 0L, (r29 & 16) != 0 ? r13.pendingDaysDropped : j, (r29 & 32) != 0 ? r13.msGhost : 0L, (r29 & 64) != 0 ? completedDay2.getDevice().ghostEpisodes : 0L);
                                        completedDay = CompletedDay.copy$default(completedDay2, null, null, null, copy, null, 23, null);
                                    }
                                    emitDay(processSessionInfo, capture, completedDay, variantBps);
                                    if (i == 0 && j > 0) {
                                        SharedPrefsManager sharedPrefsManager2 = prefs;
                                        if (sharedPrefsManager2 == null) {
                                            Intrinsics.m14864i("prefs");
                                            throw null;
                                        }
                                        sharedPrefsManager2.remove(PREF_KEY_PENDING_DAYS_DROPPED, true);
                                    }
                                    i = i2;
                                }
                            }
                        }
                        clearPendingDays();
                    } else {
                        pendingDowntime.set(null);
                        pendingLivenessSession.set(EmptyList.f27311d);
                        clearPendingLiveness();
                        clearPendingDays();
                        SharedPrefsManager sharedPrefsManager3 = prefs;
                        if (sharedPrefsManager3 == null) {
                            Intrinsics.m14864i("prefs");
                            throw null;
                        }
                        sharedPrefsManager3.remove(PREF_KEY_PENDING_DAYS_DROPPED, true);
                    }
                }
            }
            m14747a = Unit.f27308a;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("drainPendingEmits failed: ", m14743b.getMessage(), TAG, m14743b);
        }
        return m14747a;
    }

    private final void emitDay(SessionInfo session, DeviceStateSnapshot fallback, CompletedDay day, int bps) {
        DeviceStateSnapshot snapshot = day.getSnapshot();
        BubbleVisibilityDailyMetrics.INSTANCE.emitDevice(session, snapshot == null ? fallback : snapshot, day.getDevice(), day.getDay(), day.getEmittedVia(), bps);
        Iterator<T> it = day.getRows().iterator();
        while (it.hasNext()) {
            BubbleVisibilityDailyMetrics.INSTANCE.emitByApp(session, (BubbleAppRow) it.next(), day.getDay(), bps);
        }
    }

    private final boolean isCleanExit(int reason) {
        return reason == 1 || reason == 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isServiceBound$lambda$0() {
        return false;
    }

    private final DeviceStateSnapshot loadDeviceSnapshot(String forDay) {
        Object m14747a;
        Object m14747a2;
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PREF_KEY_DEVICE_SNAPSHOT, null, 2, null);
        if (string$default != null) {
            try {
                u55 u55Var = Result.f27295e;
                m14747a = new JSONObject(string$default);
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            if (m14747a instanceof Result.Failure) {
                m14747a = null;
            }
            JSONObject jSONObject = (JSONObject) m14747a;
            if (jSONObject != null && Intrinsics.m14858c(jSONObject.optString("cap_day"), forDay)) {
                try {
                    m14747a2 = toDeviceSnapshot(jSONObject);
                } catch (Throwable th2) {
                    u55 u55Var3 = Result.f27295e;
                    m14747a2 = AbstractC3244b.m14747a(th2);
                }
                return (DeviceStateSnapshot) (m14747a2 instanceof Result.Failure ? null : m14747a2);
            }
        }
        return null;
    }

    private final List<CompletedDay> loadPendingDays() {
        Object m14747a;
        Object m14747a2;
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PREF_KEY_PENDING_DAY, null, 2, null);
        if (string$default == null) {
            return EmptyList.f27311d;
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = new JSONArray(string$default);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("pending-day array parse failed: ", m14743b.getMessage(), TAG, m14743b);
            return EmptyList.f27311d;
        }
        JSONArray jSONArray = (JSONArray) m14747a;
        IntRange m17301m = ny4.m17301m(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = m17301m.iterator();
        while (((yp2) it).f43599i) {
            int nextInt = ((rp2) it).nextInt();
            AppLivenessCoordinator appLivenessCoordinator = INSTANCE;
            try {
                u55 u55Var3 = Result.f27295e;
                JSONObject jSONObject = jSONArray.getJSONObject(nextInt);
                jSONObject.getClass();
                m14747a2 = appLivenessCoordinator.toCompletedDay(jSONObject);
            } catch (Throwable th2) {
                u55 u55Var4 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th2);
            }
            if (m14747a2 instanceof Result.Failure) {
                m14747a2 = null;
            }
            CompletedDay completedDay = (CompletedDay) m14747a2;
            if (completedDay != null) {
                arrayList.add(completedDay);
            }
        }
        return arrayList;
    }

    private final List<LivenessSessionRecord> loadPendingLiveness() {
        Object m14747a;
        Object m14747a2;
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PREF_KEY_PENDING_LIVENESS, null, 2, null);
        if (string$default == null) {
            return EmptyList.f27311d;
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = new JSONArray(string$default);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("pending-liveness array parse failed: ", m14743b.getMessage(), TAG, m14743b);
            return EmptyList.f27311d;
        }
        JSONArray jSONArray = (JSONArray) m14747a;
        IntRange m17301m = ny4.m17301m(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = m17301m.iterator();
        while (((yp2) it).f43599i) {
            int nextInt = ((rp2) it).nextInt();
            AppLivenessCoordinator appLivenessCoordinator = INSTANCE;
            try {
                u55 u55Var3 = Result.f27295e;
                JSONObject jSONObject = jSONArray.getJSONObject(nextInt);
                jSONObject.getClass();
                m14747a2 = appLivenessCoordinator.toLivenessRecord(jSONObject);
            } catch (Throwable th2) {
                u55 u55Var4 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th2);
            }
            if (m14747a2 instanceof Result.Failure) {
                m14747a2 = null;
            }
            LivenessSessionRecord livenessSessionRecord = (LivenessSessionRecord) m14747a2;
            if (livenessSessionRecord == null || !livenessSessionRecord.getTilesExactly()) {
                livenessSessionRecord = null;
            }
            if (livenessSessionRecord != null) {
                arrayList.add(livenessSessionRecord);
            }
        }
        return arrayList;
    }

    private final void maybePersistDeviceSnapshot() {
        Object m14747a;
        Object m14747a2;
        DeviceStateProbe deviceStateProbe;
        Context context;
        SharedPrefsManager sharedPrefsManager;
        long currentTimeMillis = System.currentTimeMillis();
        String str = todayUtc();
        try {
            u55 u55Var = Result.f27295e;
            sharedPrefsManager = prefs;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PREF_KEY_DEVICE_SNAPSHOT, null, 2, null);
        m14747a = string$default != null ? new JSONObject(string$default) : null;
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        JSONObject jSONObject = (JSONObject) m14747a;
        if (jSONObject == null || !Intrinsics.m14858c(jSONObject.optString("cap_day"), str) || currentTimeMillis - jSONObject.optLong("cap_at") >= 3600000) {
            try {
                deviceStateProbe = DeviceStateProbe.INSTANCE;
                context = appContext;
            } catch (Throwable th2) {
                u55 u55Var3 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th2);
            }
            if (context == null) {
                Intrinsics.m14864i("appContext");
                throw null;
            }
            JSONObject put = toJson(deviceStateProbe.capture(context)).put("cap_day", str).put("cap_at", currentTimeMillis);
            SharedPrefsManager sharedPrefsManager2 = prefs;
            if (sharedPrefsManager2 == null) {
                Intrinsics.m14864i("prefs");
                throw null;
            }
            SharedPrefsManager.putString$default(sharedPrefsManager2, PREF_KEY_DEVICE_SNAPSHOT, put.toString(), false, 4, null);
            m14747a2 = Unit.f27308a;
            Throwable m14743b = Result.m14743b(m14747a2);
            if (m14743b != null) {
                db0.m9175y("device-snapshot persist failed: ", m14743b.getMessage(), TAG, m14743b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean maybeRollOver() {
        String str = todayUtc();
        BubbleVisibilityDailyStore bubbleVisibilityDailyStore = BubbleVisibilityDailyStore.INSTANCE;
        String dayUtc = bubbleVisibilityDailyStore.getDayUtc();
        if (Intrinsics.m14858c(dayUtc, str)) {
            return false;
        }
        SessionInfo processSessionInfo = SentryIdentityHolderKt.processSessionInfo();
        String anonymizedUserId = processSessionInfo.getAnonymizedUserId();
        if (anonymizedUserId == null || StringsKt.m15169N(anonymizedUserId)) {
            anonymizedUserId = null;
        }
        if (!FeatureFlagsState.INSTANCE.isLoaded() || anonymizedUserId == null) {
            DailySnapshot snapshotDaily = bubbleVisibilityDailyStore.snapshotDaily();
            List<BubbleAppRow> rows = snapshotDaily.getRows();
            BubbleDeviceCounters device = snapshotDaily.getDevice();
            DeviceStateProbe deviceStateProbe = DeviceStateProbe.INSTANCE;
            Context context = appContext;
            if (context == null) {
                Intrinsics.m14864i("appContext");
                throw null;
            }
            CompletedDay completedDay = new CompletedDay(dayUtc, EMITTED_VIA_ROLLOVER, rows, device, deviceStateProbe.capture(context));
            List<CompletedDay> list = pendingDayEmit.get();
            list.getClass();
            setPendingDays(capPendingDays(CollectionsKt.m14771b0(list, completedDay)));
        } else {
            boolean storeOwnerMatches = storeOwnerMatches(anonymizedUserId);
            int variantBps = BubbleVisibilityDailyArm.INSTANCE.getVariantBps();
            if (storeOwnerMatches && BubbleVisibilityDailySampling.INSTANCE.shouldEmit(anonymizedUserId, variantBps)) {
                DailySnapshot snapshotDaily2 = bubbleVisibilityDailyStore.snapshotDaily();
                DeviceStateProbe deviceStateProbe2 = DeviceStateProbe.INSTANCE;
                Context context2 = appContext;
                if (context2 == null) {
                    Intrinsics.m14864i("appContext");
                    throw null;
                }
                DeviceStateSnapshot capture = deviceStateProbe2.capture(context2);
                emitDay(processSessionInfo, capture, new CompletedDay(dayUtc, EMITTED_VIA_ROLLOVER, snapshotDaily2.getRows(), snapshotDaily2.getDevice(), capture), variantBps);
            }
        }
        bubbleVisibilityDailyStore.resetForNewDay(str, SystemClock.elapsedRealtime());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onLivenessTick-d1pmJ48, reason: not valid java name */
    public final Object m22776onLivenessTickd1pmJ48() {
        Object m14747a;
        boolean maybeRollOver;
        long currentTimeMillis;
        SharedPrefsManager sharedPrefsManager;
        try {
            u55 u55Var = Result.f27295e;
            sampleBound();
            maybeRollOver = maybeRollOver();
            currentTimeMillis = System.currentTimeMillis();
            sharedPrefsManager = prefs;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager, PREF_KEY_LAST_ALIVE, currentTimeMillis, false, 4, null);
        SharedPrefsManager sharedPrefsManager2 = prefs;
        if (sharedPrefsManager2 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager2, PREF_KEY_LAST_ALIVE_ELAPSED, SystemClock.elapsedRealtime(), false, 4, null);
        if (!suspended.get()) {
            maybePersistDeviceSnapshot();
            if (maybeRollOver || livenessTickCount.incrementAndGet() % LIVENESS_PERSIST_EVERY_N_TICKS == 0) {
                m22777persistd1pmJ48();
            }
        } else if (maybeRollOver) {
            m22777persistd1pmJ48();
        }
        m14747a = Unit.f27308a;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("onLivenessTick failed: ", m14743b.getMessage(), TAG, m14743b);
        }
        return m14747a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: persist-d1pmJ48, reason: not valid java name */
    public final Object m22777persistd1pmJ48() {
        Object m14747a;
        SharedPrefsManager sharedPrefsManager;
        try {
            u55 u55Var = Result.f27295e;
            lastPersistElapsedMs.set(SystemClock.elapsedRealtime());
            String currentUserId = currentUserId();
            if (currentUserId != null) {
                SharedPrefsManager sharedPrefsManager2 = prefs;
                if (sharedPrefsManager2 == null) {
                    Intrinsics.m14864i("prefs");
                    throw null;
                }
                String string$default = SharedPrefsManager.getString$default(sharedPrefsManager2, PREF_KEY_DAILY_OWNER, null, 2, null);
                if (string$default == null || StringsKt.m15169N(string$default)) {
                    SharedPrefsManager sharedPrefsManager3 = prefs;
                    if (sharedPrefsManager3 == null) {
                        Intrinsics.m14864i("prefs");
                        throw null;
                    }
                    SharedPrefsManager.putString$default(sharedPrefsManager3, PREF_KEY_DAILY_OWNER, currentUserId, false, 4, null);
                }
            }
            sharedPrefsManager = prefs;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putString$default(sharedPrefsManager, PREF_KEY_DAILY_STATE, BubbleVisibilityDailyStore.INSTANCE.serialize(), false, 4, null);
        m14747a = Unit.f27308a;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("persist failed: ", m14743b.getMessage(), TAG, m14743b);
        }
        return m14747a;
    }

    /* renamed from: persistPendingLiveness-IoAF18A, reason: not valid java name */
    private final Object m22778persistPendingLivenessIoAF18A(List<LivenessSessionRecord> records) {
        Object m14747a;
        JSONArray jSONArray;
        SharedPrefsManager sharedPrefsManager;
        try {
            u55 u55Var = Result.f27295e;
            jSONArray = new JSONArray();
            Iterator<T> it = records.iterator();
            while (it.hasNext()) {
                jSONArray.put(toJson((LivenessSessionRecord) it.next()));
            }
            sharedPrefsManager = prefs;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        sharedPrefsManager.putString(PREF_KEY_PENDING_LIVENESS, jSONArray.toString(), true);
        m14747a = Unit.f27308a;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("pending-liveness persist failed: ", m14743b.getMessage(), TAG, m14743b);
        }
        return m14747a;
    }

    private final ApplicationExitInfo readMostRecentMainProcessExit() {
        Object m14747a;
        Context context;
        Object obj;
        Context context2 = appContext;
        if (context2 == null) {
            Intrinsics.m14864i("appContext");
            throw null;
        }
        Object systemService = context2.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return null;
        }
        try {
            u55 u55Var = Result.f27295e;
            context = appContext;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (context == null) {
            Intrinsics.m14864i("appContext");
            throw null;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 10);
        historicalProcessExitReasons.getClass();
        Iterator<T> it = historicalProcessExitReasons.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String processName = ((ApplicationExitInfo) obj).getProcessName();
            Context context3 = appContext;
            if (context3 == null) {
                Intrinsics.m14864i("appContext");
                throw null;
            }
            if (Intrinsics.m14858c(processName, context3.getPackageName())) {
                break;
            }
        }
        m14747a = (ApplicationExitInfo) obj;
        u55 u55Var3 = Result.f27295e;
        return (ApplicationExitInfo) (m14747a instanceof Result.Failure ? null : m14747a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: reconcileOnStart-d1pmJ48, reason: not valid java name */
    public final Object m22779reconcileOnStartd1pmJ48() {
        Object m14747a;
        String str;
        String dayUtc;
        ApplicationExitInfo readMostRecentMainProcessExit;
        SharedPrefsManager sharedPrefsManager;
        try {
            u55 u55Var = Result.f27295e;
            str = todayUtc();
            restoreStore();
            restored.set(true);
            ArrayList m14784o0 = CollectionsKt.m14784o0(loadPendingDays());
            dayUtc = BubbleVisibilityDailyStore.INSTANCE.getDayUtc();
            if (dayUtc.length() > 0 && !dayUtc.equals(str)) {
                if (!m14784o0.isEmpty()) {
                    Iterator it = m14784o0.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m14858c(((CompletedDay) it.next()).getDay(), dayUtc)) {
                            break;
                        }
                    }
                }
                DailySnapshot snapshotDaily = BubbleVisibilityDailyStore.INSTANCE.snapshotDaily();
                m14784o0.add(new CompletedDay(dayUtc, EMITTED_VIA_RESTART, snapshotDaily.getRows(), snapshotDaily.getDevice(), loadDeviceSnapshot(dayUtc)));
            }
            setPendingDays(capPendingDays(m14784o0));
            readMostRecentMainProcessExit = readMostRecentMainProcessExit();
            pendingDowntime.set(computeDowntime(readMostRecentMainProcessExit));
            sharedPrefsManager = prefs;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        long j = sharedPrefsManager.getLong(PREF_KEY_HEARTBEAT_INTERVAL, 300000L);
        List<LivenessSessionRecord> loadPendingLiveness = loadPendingLiveness();
        LivenessSessionRecord computeLivenessSession = computeLivenessSession(readMostRecentMainProcessExit, j);
        List<LivenessSessionRecord> m14780k0 = CollectionsKt.m14780k0(5, CollectionsKt.m14769Z(C3246b.m14802k(computeLivenessSession != null ? stampedWithRecoveryContext(computeLivenessSession) : null), loadPendingLiveness));
        m22778persistPendingLivenessIoAF18A(m14780k0);
        pendingLivenessSession.set(m14780k0);
        long currentTimeMillis = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        SharedPrefsManager sharedPrefsManager2 = prefs;
        if (sharedPrefsManager2 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager2, PREF_KEY_SESSION_START, currentTimeMillis, false, 4, null);
        SharedPrefsManager sharedPrefsManager3 = prefs;
        if (sharedPrefsManager3 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager3, PREF_KEY_LAST_ALIVE, currentTimeMillis, false, 4, null);
        SharedPrefsManager sharedPrefsManager4 = prefs;
        if (sharedPrefsManager4 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager4, PREF_KEY_SESSION_START_ELAPSED, elapsedRealtime, false, 4, null);
        SharedPrefsManager sharedPrefsManager5 = prefs;
        if (sharedPrefsManager5 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager5, PREF_KEY_LAST_ALIVE_ELAPSED, elapsedRealtime, false, 4, null);
        SharedPrefsManager sharedPrefsManager6 = prefs;
        if (sharedPrefsManager6 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        SharedPrefsManager.putLong$default(sharedPrefsManager6, PREF_KEY_HEARTBEAT_INTERVAL, 300000L, false, 4, null);
        if (!dayUtc.equals(str)) {
            BubbleVisibilityDailyStore.INSTANCE.resetForNewDay(str, elapsedRealtime);
            m22777persistd1pmJ48();
        }
        sampleBound();
        maybePersistDeviceSnapshot();
        m14747a = Unit.f27308a;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("reconcileOnStart failed: ", m14743b.getMessage(), TAG, m14743b);
        }
        return m14747a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resolveDailyVariant$lambda$0() {
        return null;
    }

    private final void restoreStore() {
        Object m14747a;
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PREF_KEY_DAILY_STATE, null, 2, null);
        if (string$default == null) {
            return;
        }
        try {
            u55 u55Var = Result.f27295e;
            BubbleVisibilityDailyStore.INSTANCE.restore(string$default);
            m14747a = Unit.f27308a;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("restore failed: ", m14743b.getMessage(), TAG, m14743b);
        }
    }

    private final JSONObject rowToJson(BubbleAppRow row) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pkg", row.getPackageName());
        jSONObject.put("surface", row.getSurfaceClass());
        jSONObject.put("focus", row.getFocusEligible());
        jSONObject.put("shown", row.getBubbleShown());
        jSONObject.put("p50", row.getRenderP50Ms());
        jSONObject.put("p95", row.getRenderP95Ms());
        jSONObject.put("suppressed", row.getFocusSuppressed());
        for (BubbleFailBucket bubbleFailBucket : BubbleFailBucket.getEntries()) {
            jSONObject.put(bubbleFailBucket.getKey(), ((Number) C3248c.m14836d(row.getFails(), bubbleFailBucket)).longValue());
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sampleBound() {
        BubbleVisibilityDailyStore.INSTANCE.sampleServiceBound(((Boolean) isServiceBound.invoke()).booleanValue(), SystemClock.elapsedRealtime());
    }

    private final void setPendingDays(List<CompletedDay> days) {
        Object m14747a;
        JSONArray jSONArray;
        SharedPrefsManager sharedPrefsManager;
        pendingDayEmit.set(days);
        try {
            u55 u55Var = Result.f27295e;
            jSONArray = new JSONArray();
            Iterator<T> it = days.iterator();
            while (it.hasNext()) {
                jSONArray.put(toJson((CompletedDay) it.next()));
            }
            sharedPrefsManager = prefs;
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        sharedPrefsManager.putString(PREF_KEY_PENDING_DAY, jSONArray.toString(), true);
        m14747a = Unit.f27308a;
        Throwable m14743b = Result.m14743b(m14747a);
        if (m14743b != null) {
            db0.m9175y("pending-day persist failed: ", m14743b.getMessage(), TAG, m14743b);
        }
    }

    private final LivenessSessionRecord stampedWithRecoveryContext(LivenessSessionRecord livenessSessionRecord) {
        String str;
        DeviceStateProbe deviceStateProbe = DeviceStateProbe.INSTANCE;
        Context context = appContext;
        if (context == null) {
            Intrinsics.m14864i("appContext");
            throw null;
        }
        DeviceStateProbe.RecoveryPower captureRecoveryPower = deviceStateProbe.captureRecoveryPower(context);
        Boolean lastBoundStateOrNull = BubbleVisibilityDailyStore.INSTANCE.lastBoundStateOrNull();
        if (Intrinsics.m14858c(lastBoundStateOrNull, Boolean.TRUE)) {
            str = LivenessSessionRecord.STATE_BOUND;
        } else if (Intrinsics.m14858c(lastBoundStateOrNull, Boolean.FALSE)) {
            str = LivenessSessionRecord.STATE_UNBOUND;
        } else {
            if (lastBoundStateOrNull != null) {
                ra0.m18540d();
                return null;
            }
            str = "unknown";
        }
        return LivenessSessionRecord.copy$default(livenessSessionRecord, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, false, str, captureRecoveryPower.isDoze(), captureRecoveryPower.isPowerSaveMode(), captureRecoveryPower.getBatteryOptimisationExempt(), LivenessSessionRecord.EMITTED_VIA_FRESH, 511, null);
    }

    private final boolean storeOwnerMatches(String userId) {
        SharedPrefsManager sharedPrefsManager = prefs;
        if (sharedPrefsManager == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PREF_KEY_DAILY_OWNER, null, 2, null);
        if (string$default == null || StringsKt.m15169N(string$default)) {
            string$default = null;
        }
        if (Intrinsics.m14858c(string$default, userId)) {
            return true;
        }
        if (string$default == null) {
            SharedPrefsManager sharedPrefsManager2 = prefs;
            if (sharedPrefsManager2 != null) {
                sharedPrefsManager2.putString(PREF_KEY_DAILY_OWNER, userId, true);
                return true;
            }
            Intrinsics.m14864i("prefs");
            throw null;
        }
        BubbleVisibilityDailyStore.INSTANCE.resetForNewDay(todayUtc(), SystemClock.elapsedRealtime());
        clearPendingDays();
        SharedPrefsManager sharedPrefsManager3 = prefs;
        if (sharedPrefsManager3 == null) {
            Intrinsics.m14864i("prefs");
            throw null;
        }
        sharedPrefsManager3.putString(PREF_KEY_DAILY_OWNER, userId, true);
        m22777persistd1pmJ48();
        return false;
    }

    private final CompletedDay toCompletedDay(JSONObject jSONObject) {
        Iterator it;
        JSONArray optJSONArray = jSONObject.optJSONArray("rows");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        IntRange m17301m = ny4.m17301m(0, optJSONArray.length());
        int i = 10;
        ArrayList arrayList = new ArrayList(ok0.m17613p(m17301m, 10));
        Iterator it2 = m17301m.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObject2 = optJSONArray.getJSONObject(((rp2) it2).nextInt());
            String optString = jSONObject2.optString("pkg");
            optString.getClass();
            String optString2 = jSONObject2.optString("surface");
            optString2.getClass();
            long optLong = jSONObject2.optLong("focus");
            long optLong2 = jSONObject2.optLong("shown");
            int optInt = jSONObject2.optInt("p50", -1);
            int optInt2 = jSONObject2.optInt("p95", -1);
            qm1 entries = BubbleFailBucket.getEntries();
            int m19855a = um3.m19855a(ok0.m17613p(entries, i));
            JSONArray jSONArray = optJSONArray;
            if (m19855a < 16) {
                m19855a = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
            Iterator it3 = entries.iterator();
            while (true) {
                Iterator it4 = it3;
                it = it2;
                if (it3.hasNext()) {
                    Object next = it4.next();
                    linkedHashMap.put(next, Long.valueOf(jSONObject2.optLong(((BubbleFailBucket) next).getKey(), 0L)));
                    it3 = it4;
                    it2 = it;
                }
            }
            arrayList.add(new BubbleAppRow(optString, optString2, optLong, optLong2, optInt, optInt2, linkedHashMap, jSONObject2.optLong("suppressed", 0L)));
            optJSONArray = jSONArray;
            it2 = it;
            i = 10;
        }
        String string = jSONObject.getString("day");
        string.getClass();
        String optString3 = jSONObject.optString("via", EMITTED_VIA_RESTART);
        optString3.getClass();
        BubbleDeviceCounters bubbleDeviceCounters = new BubbleDeviceCounters(jSONObject.optLong(LivenessSessionRecord.STATE_BOUND), jSONObject.optLong(LivenessSessionRecord.STATE_UNBOUND), jSONObject.optLong("suppressed"), jSONObject.optLong("total"), 0L, jSONObject.optLong("ghost"), jSONObject.optLong("ghost_eps"), 16, null);
        JSONObject optJSONObject = jSONObject.optJSONObject("snap");
        return new CompletedDay(string, optString3, arrayList, bubbleDeviceCounters, optJSONObject != null ? toDeviceSnapshot(optJSONObject) : null);
    }

    private final DeviceStateSnapshot toDeviceSnapshot(JSONObject jSONObject) {
        String optString = jSONObject.optString("mfr");
        optString.getClass();
        String optString2 = jSONObject.optString("model");
        optString2.getClass();
        int optInt = jSONObject.optInt("sdk");
        String optString3 = jSONObject.optString("skin");
        optString3.getClass();
        String optString4 = jSONObject.optString("ime");
        optString4.getClass();
        return new DeviceStateSnapshot(optString, optString2, optInt, optString3, optString4, jSONObject.optBoolean("ovp"), jSONObject.optBoolean("ovo"), jSONObject.optBoolean("bx"), jSONObject.optBoolean("ps"), jSONObject.optBoolean("dz"), jSONObject.optBoolean("a11y"));
    }

    private final JSONObject toJson(CompletedDay completedDay) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("day", completedDay.getDay());
        jSONObject.put("via", completedDay.getEmittedVia());
        jSONObject.put(LivenessSessionRecord.STATE_BOUND, completedDay.getDevice().getMsServiceBound());
        jSONObject.put(LivenessSessionRecord.STATE_UNBOUND, completedDay.getDevice().getMsServiceUnbound());
        jSONObject.put("suppressed", completedDay.getDevice().getFocusSuppressed());
        jSONObject.put("total", completedDay.getDevice().getFocusEligibleTotal());
        jSONObject.put("ghost", completedDay.getDevice().getMsGhost());
        jSONObject.put("ghost_eps", completedDay.getDevice().getGhostEpisodes());
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = completedDay.getRows().iterator();
        while (it.hasNext()) {
            jSONArray.put(INSTANCE.rowToJson((BubbleAppRow) it.next()));
        }
        jSONObject.put("rows", jSONArray);
        DeviceStateSnapshot snapshot = completedDay.getSnapshot();
        if (snapshot != null) {
            jSONObject.put("snap", INSTANCE.toJson(snapshot));
        }
        return jSONObject;
    }

    private final LivenessSessionRecord toLivenessRecord(JSONObject jSONObject) {
        long j = jSONObject.getLong("s");
        long j2 = jSONObject.getLong("l");
        long j3 = jSONObject.getLong("r");
        long j4 = jSONObject.getLong("a");
        long j5 = jSONObject.getLong("u");
        long j6 = jSONObject.getLong("d");
        String optString = jSONObject.optString("reason", "unknown");
        optString.getClass();
        long j7 = jSONObject.getLong("hb");
        boolean optBoolean = jSONObject.optBoolean("clk", false);
        String optString2 = jSONObject.optString("st", "unknown");
        optString2.getClass();
        return new LivenessSessionRecord(j, j2, j3, j4, j5, j6, optString, j7, optBoolean, optString2, jSONObject.optBoolean("dz", false), jSONObject.optBoolean("ps", false), jSONObject.optBoolean("bx", false), LivenessSessionRecord.EMITTED_VIA_REPLAYED);
    }

    private final String todayUtc() {
        return dayUtcOf(System.currentTimeMillis());
    }

    public final void onFlagsLoaded() {
        if (started.get()) {
            BuildersKt.m15240d(scope, null, null, new AppLivenessCoordinator$onFlagsLoaded$1(null), 3);
        }
    }

    public final void onServiceBoundChanged(boolean bound) {
        if (!started.get() || suspended.get()) {
            return;
        }
        BuildersKt.m15240d(scope, null, null, new AppLivenessCoordinator$onServiceBoundChanged$1(bound, null), 3);
    }

    public final void persistNow() {
        Object m14747a;
        BubbleVisibilityDailyStore bubbleVisibilityDailyStore;
        SharedPrefsManager sharedPrefsManager;
        if (started.get() && !suspended.get() && restored.get()) {
            try {
                u55 u55Var = Result.f27295e;
                bubbleVisibilityDailyStore = BubbleVisibilityDailyStore.INSTANCE;
                bubbleVisibilityDailyStore.sampleServiceBound(((Boolean) isServiceBound.invoke()).booleanValue(), SystemClock.elapsedRealtime());
                sharedPrefsManager = prefs;
            } catch (Throwable th) {
                u55 u55Var2 = Result.f27295e;
                m14747a = AbstractC3244b.m14747a(th);
            }
            if (sharedPrefsManager == null) {
                Intrinsics.m14864i("prefs");
                throw null;
            }
            sharedPrefsManager.putString(PREF_KEY_DAILY_STATE, bubbleVisibilityDailyStore.serialize(), true);
            m14747a = Unit.f27308a;
            Throwable m14743b = Result.m14743b(m14747a);
            if (m14743b != null) {
                db0.m9175y("persistNow failed: ", m14743b.getMessage(), TAG, m14743b);
            }
        }
    }

    public final void requestFlush() {
        if (!started.get() || suspended.get()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = lastPersistElapsedMs;
        long j = atomicLong.get();
        if (elapsedRealtime - j >= 120000 && atomicLong.compareAndSet(j, elapsedRealtime)) {
            BuildersKt.m15240d(scope, null, null, new AppLivenessCoordinator$requestFlush$1(null), 3);
        }
    }

    public final void start(Context context, SharedPrefsManager prefs2, Function0<String> resolveDailyVariant2, Function0<Boolean> isServiceBound2) {
        context.getClass();
        prefs2.getClass();
        resolveDailyVariant2.getClass();
        isServiceBound2.getClass();
        if (started.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            appContext = applicationContext;
            prefs = prefs2;
            resolveDailyVariant = resolveDailyVariant2;
            isServiceBound = isServiceBound2;
            CoroutineScope coroutineScope = scope;
            BuildersKt.m15240d(coroutineScope, null, null, new AppLivenessCoordinator$start$1(null), 3);
            BuildersKt.m15240d(coroutineScope, null, null, new AppLivenessCoordinator$start$2(null), 3);
            ProcessLifecycleOwner.f5621L.f5622A.addObserver(lifecycleObserver);
        }
    }

    private final JSONObject toJson(DeviceStateSnapshot deviceStateSnapshot) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mfr", deviceStateSnapshot.getDeviceManufacturer());
        jSONObject.put("model", deviceStateSnapshot.getModel());
        jSONObject.put("sdk", deviceStateSnapshot.getAndroidSdkInt());
        jSONObject.put("skin", deviceStateSnapshot.getOemSkinVersion());
        jSONObject.put("ime", deviceStateSnapshot.getImePackage());
        jSONObject.put("ovp", deviceStateSnapshot.getOverlayPermissionGranted());
        jSONObject.put("ovo", deviceStateSnapshot.getOverlayOpAllowed());
        jSONObject.put("bx", deviceStateSnapshot.getBatteryOptimisationExempt());
        jSONObject.put("ps", deviceStateSnapshot.isPowerSaveMode());
        jSONObject.put("dz", deviceStateSnapshot.isDoze());
        jSONObject.put("a11y", deviceStateSnapshot.getAccessibilityEnabled());
        return jSONObject;
    }

    private final JSONObject toJson(LivenessSessionRecord livenessSessionRecord) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("s", livenessSessionRecord.getSessionStartWallclock());
        jSONObject.put("l", livenessSessionRecord.getLastAliveWallclock());
        jSONObject.put("r", livenessSessionRecord.getRecoveredAtWallclock());
        jSONObject.put("a", livenessSessionRecord.getAliveObservedMs());
        jSONObject.put("u", livenessSessionRecord.getUnobservedMs());
        jSONObject.put("d", livenessSessionRecord.getDowntimeMs());
        jSONObject.put("reason", livenessSessionRecord.getEndedReason());
        jSONObject.put("hb", livenessSessionRecord.getHeartbeatIntervalMs());
        jSONObject.put("clk", livenessSessionRecord.isClockAnomaly());
        jSONObject.put("st", livenessSessionRecord.getLastStateBeforeGap());
        jSONObject.put("dz", livenessSessionRecord.isDozeAtRecovery());
        jSONObject.put("ps", livenessSessionRecord.isPowerSaveAtRecovery());
        jSONObject.put("bx", livenessSessionRecord.getBatteryOptExemptAtRecovery());
        return jSONObject;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AttemptStamp.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AttemptStamp;", "", "generation", "", "attemptId", "", "<init>", "(JLjava/lang/String;)V", "getGeneration", "()J", "getAttemptId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AttemptStamp {
    public static final int $stable = 0;
    private final String attemptId;
    private final long generation;

    public AttemptStamp(long j, String str) {
        str.getClass();
        this.generation = j;
        this.attemptId = str;
    }

    public static /* synthetic */ AttemptStamp copy$default(AttemptStamp attemptStamp, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = attemptStamp.generation;
        }
        if ((i & 2) != 0) {
            str = attemptStamp.attemptId;
        }
        return attemptStamp.copy(j, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAttemptId() {
        return this.attemptId;
    }

    public final AttemptStamp copy(long generation, String attemptId) {
        attemptId.getClass();
        return new AttemptStamp(generation, attemptId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttemptStamp)) {
            return false;
        }
        AttemptStamp attemptStamp = (AttemptStamp) other;
        return this.generation == attemptStamp.generation && Intrinsics.m14858c(this.attemptId, attemptStamp.attemptId);
    }

    public final String getAttemptId() {
        return this.attemptId;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public int hashCode() {
        return this.attemptId.hashCode() + (Long.hashCode(this.generation) * 31);
    }

    public String toString() {
        return "AttemptStamp(generation=" + this.generation + ", attemptId=" + this.attemptId + ")";
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AudioAfterCommit.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.AuthSignalTelemetry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.xp5;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006J\"\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0018J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J8\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002¨\u0006'"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "", "droppedMs", "", "preReleaseMs", "split", "", "emptyRecording", "", "<init>", "(JLjava/lang/Long;Ljava/lang/String;Z)V", "getDroppedMs", "()J", "getPreReleaseMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSplit", "()Ljava/lang/String;", "getEmptyRecording", "()Z", "isDropped", "warns", "transport", "journeyExtra", "", AuthSignalTelemetry.C1705a.ARM, "terminalExtra", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/Long;Ljava/lang/String;Z)Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "equals", "other", "hashCode", "", "toString", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AudioAfterCommit {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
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

    public AudioAfterCommit(long j, Long l, String str, boolean z) {
        str.getClass();
        this.droppedMs = j;
        this.preReleaseMs = l;
        this.split = str;
        this.emptyRecording = z;
    }

    public static /* synthetic */ AudioAfterCommit copy$default(AudioAfterCommit audioAfterCommit, long j, Long l, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = audioAfterCommit.droppedMs;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            l = audioAfterCommit.preReleaseMs;
        }
        Long l2 = l;
        if ((i & 4) != 0) {
            str = audioAfterCommit.split;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z = audioAfterCommit.emptyRecording;
        }
        return audioAfterCommit.copy(j2, l2, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDroppedMs() {
        return this.droppedMs;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getPreReleaseMs() {
        return this.preReleaseMs;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSplit() {
        return this.split;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getEmptyRecording() {
        return this.emptyRecording;
    }

    public final AudioAfterCommit copy(long droppedMs, Long preReleaseMs, String split, boolean emptyRecording) {
        split.getClass();
        return new AudioAfterCommit(droppedMs, preReleaseMs, split, emptyRecording);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioAfterCommit)) {
            return false;
        }
        AudioAfterCommit audioAfterCommit = (AudioAfterCommit) other;
        return this.droppedMs == audioAfterCommit.droppedMs && Intrinsics.m14858c(this.preReleaseMs, audioAfterCommit.preReleaseMs) && Intrinsics.m14858c(this.split, audioAfterCommit.split) && this.emptyRecording == audioAfterCommit.emptyRecording;
    }

    public final long getDroppedMs() {
        return this.droppedMs;
    }

    public final boolean getEmptyRecording() {
        return this.emptyRecording;
    }

    public final Long getPreReleaseMs() {
        return this.preReleaseMs;
    }

    public final String getSplit() {
        return this.split;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.droppedMs) * 31;
        Long l = this.preReleaseMs;
        return Boolean.hashCode(this.emptyRecording) + xp5.m20974f((hashCode + (l == null ? 0 : l.hashCode())) * 31, this.split, 31);
    }

    public final boolean isDropped() {
        return this.droppedMs > 0;
    }

    public final Map<String, String> journeyExtra(String arm, String transport) {
        arm.getClass();
        transport.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("split", this.split);
        mapBuilder.put("after_commit_ms", String.valueOf(this.droppedMs));
        Long l = this.preReleaseMs;
        if (l != null) {
        }
        mapBuilder.put("transport", transport);
        mapBuilder.put("empty_recording", String.valueOf(this.emptyRecording));
        mapBuilder.put(AuthSignalTelemetry.C1705a.ARM, arm);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> terminalExtra() {
        MapBuilder mapBuilder = new MapBuilder();
        if (!Intrinsics.m14858c(this.split, SPLIT_PENDING)) {
            mapBuilder.put("after_commit_ms", String.valueOf(this.droppedMs));
        }
        mapBuilder.put("after_commit_split", this.split);
        if (this.emptyRecording) {
            mapBuilder.put("after_commit_empty_recording", "true");
        }
        return mapBuilder.m14824b();
    }

    public String toString() {
        return "AudioAfterCommit(droppedMs=" + this.droppedMs + ", preReleaseMs=" + this.preReleaseMs + ", split=" + this.split + ", emptyRecording=" + this.emptyRecording + ")";
    }

    public final boolean warns(String transport) {
        transport.getClass();
        if (isDropped()) {
            return (this.emptyRecording && Intrinsics.m14858c(transport, TRANSPORT_HTTP_FALLBACK)) ? false : true;
        }
        return false;
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AudioAfterCommit$Companion;", "", "<init>", "()V", "SPLIT_NONE", "", "SPLIT_PENDING", "SPLIT_PRE_RELEASE", "SPLIT_POST_RELEASE", "SPLIT_MIXED", "SPLIT_UNKNOWN", "TRANSPORT_STREAM", "TRANSPORT_HTTP_FALLBACK", "TRANSPORT_FAILED", "TRANSPORT_NONE", AudioAfterCommit.SPLIT_PENDING, "Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "emptyRecording", "", "from", "droppedBytes", "", "postStopQueuedBytes", "(JLjava/lang/Long;Z)Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AudioAfterCommit from$default(Companion companion, long j, Long l, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.from(j, l, z);
        }

        public final AudioAfterCommit from(long droppedBytes, Long postStopQueuedBytes, boolean emptyRecording) {
            long j = droppedBytes / 32;
            if (j <= 0) {
                return new AudioAfterCommit(0L, 0L, "none", emptyRecording);
            }
            if (postStopQueuedBytes == null) {
                return new AudioAfterCommit(j, null, "unknown", emptyRecording);
            }
            long longValue = postStopQueuedBytes.longValue();
            if (longValue < 0) {
                longValue = 0;
            }
            long min = (droppedBytes - Math.min(droppedBytes, longValue)) / 32;
            return new AudioAfterCommit(j, Long.valueOf(min), min >= j ? AudioAfterCommit.SPLIT_PRE_RELEASE : min > 0 ? AudioAfterCommit.SPLIT_MIXED : AudioAfterCommit.SPLIT_POST_RELEASE, emptyRecording);
        }

        public final AudioAfterCommit pending(boolean emptyRecording) {
            return new AudioAfterCommit(0L, null, AudioAfterCommit.SPLIT_PENDING, emptyRecording);
        }

        private Companion() {
        }
    }

    public /* synthetic */ AudioAfterCommit(long j, Long l, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, l, str, (i & 8) != 0 ? false : z);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AudioAfterCommitKt.java =====
package com.wispr.flowapp.sentry;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0006"}, m14736d2 = {"afterCommitTerminalExtra", "", "", "attempt", "Lcom/wispr/flowapp/sentry/DictationAttempt;", "transcriptionId", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioAfterCommitKt {
    public static final Map<String, String> afterCommitTerminalExtra(DictationAttempt dictationAttempt, String str) {
        Map<String, String> terminalExtra;
        if (dictationAttempt == null || str == null || !Intrinsics.m14858c(dictationAttempt.getTranscriptionId(), str)) {
            return C3248c.m14835c();
        }
        AudioAfterCommit afterCommit = dictationAttempt.getAfterCommit();
        return (afterCommit == null || (terminalExtra = afterCommit.terminalExtra()) == null) ? C3248c.m14835c() : terminalExtra;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AudioSharingMetrics.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import p000.AbstractC2387g;
import p000.db0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J:\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AudioSharingMetrics;", "Lcom/wispr/data/privacy/AudioSharingTelemetry$Sink;", "<init>", "()V", "METRIC_DECISION", "", "onDecision", "", AuthSignalTelemetry.C1705a.OUTCOME, "reason", AuthSignalTelemetry.C1705a.ARM, "content", "buildDecisionTags", "", DeviceDimensionProvider.KEY_APP_VERSION, "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AudioSharingMetrics implements AudioSharingTelemetry.Sink {
    public static final int $stable = 0;
    public static final AudioSharingMetrics INSTANCE = new AudioSharingMetrics();
    private static final String METRIC_DECISION = "android.audio_sharing.decision";

    private AudioSharingMetrics() {
    }

    public final Map<String, String> buildDecisionTags(String outcome, String reason, String arm, String content, String appVersion) {
        outcome.getClass();
        reason.getClass();
        arm.getClass();
        content.getClass();
        appVersion.getClass();
        return C3248c.m14838f(new Pair(AuthSignalTelemetry.C1705a.OUTCOME, outcome), new Pair("reason", reason), new Pair(AuthSignalTelemetry.C1705a.ARM, arm), new Pair("content", content), new Pair("app_version", appVersion));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.wispr.data.privacy.AudioSharingTelemetry.Sink
    public void onDecision(String outcome, String reason, String arm, String content) {
        AbstractC2387g.m11504z(outcome, reason, arm, content);
        try {
            SentryStandardTagsKt.emitSentryCount(METRIC_DECISION, buildDecisionTags(outcome, reason, arm, content, "2.8.7"));
        } catch (Exception e) {
            db0.m9174x("audio sharing telemetry emit failed: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AuthSignalMetrics.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.SentryLogLevel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import p000.db0;
import p000.ok0;
import p000.qm1;
import p000.ra0;
import p000.um3;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0011J5\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016JW\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AuthSignalMetrics;", "Lcom/wispr/auth/AuthSignalTelemetry$b;", "<init>", "()V", "Lcom/wispr/auth/AuthSignalTelemetry$Signal;", "signal", "", "", "attributes", "", "durationMs", "", JourneyOutcome.FAILURE, "", "onSignal", "(Lcom/wispr/auth/AuthSignalTelemetry$Signal;Ljava/util/Map;Ljava/lang/Long;Z)V", "signalKey", "(Lcom/wispr/auth/AuthSignalTelemetry$Signal;)Ljava/lang/String;", "metricName", "durationMetricName", DeviceDimensionProvider.KEY_APP_VERSION, "buildCounterTags", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "deviceManufacturer", "androidVersion", "buildLogAttributes", "(Lcom/wispr/auth/AuthSignalTelemetry$Signal;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lio/sentry/SentryLogLevel;", "levelFor", "(Z)Lio/sentry/SentryLogLevel;", "MESSAGE", "Ljava/lang/String;", "METRIC_PREFIX", "METRIC_LOG_OVERFLOW", "STORM_WINDOW_MS", "J", "", "LOG_CAP_PER_WINDOW", "I", "Lcom/wispr/flowapp/sentry/TelemetryStormCap;", "logCaps", "Ljava/util/Map;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthSignalMetrics implements AuthSignalTelemetry.InterfaceC1706b {
    public static final int $stable = 0;
    public static final AuthSignalMetrics INSTANCE = new AuthSignalMetrics();
    private static final int LOG_CAP_PER_WINDOW = 30;
    private static final String MESSAGE = "flow_auth_signal";
    private static final String METRIC_LOG_OVERFLOW = "android.auth.signal_log_overflow";
    private static final String METRIC_PREFIX = "android.auth.";
    private static final long STORM_WINDOW_MS = 60000;
    private static final Map<AuthSignalTelemetry.Signal, TelemetryStormCap> logCaps;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthSignalTelemetry.Signal.values().length];
            try {
                iArr[AuthSignalTelemetry.Signal.f11498d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11499e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11500i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11501v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11502w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11492A.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11493B.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11494L.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AuthSignalTelemetry.Signal.f11495M.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        qm1 m5028c = AuthSignalTelemetry.Signal.m5028c();
        int m19855a = um3.m19855a(ok0.m17613p(m5028c, 10));
        if (m19855a < 16) {
            m19855a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
        for (Object obj : m5028c) {
            linkedHashMap.put(obj, new TelemetryStormCap(60000L, 30, null, 4, null));
        }
        logCaps = linkedHashMap;
    }

    private AuthSignalMetrics() {
    }

    public final Map<String, String> buildCounterTags(Map<String, String> attributes, String appVersion) {
        attributes.getClass();
        appVersion.getClass();
        return C3248c.m14843k(new Pair("app_version", appVersion), attributes);
    }

    public final Map<String, String> buildLogAttributes(AuthSignalTelemetry.Signal signal, Map<String, String> attributes, Long durationMs, String deviceManufacturer, String androidVersion, String appVersion) {
        signal.getClass();
        attributes.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("signal", INSTANCE.signalKey(signal));
        mapBuilder.putAll(attributes);
        if (durationMs != null) {
        }
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("android_version", androidVersion);
        mapBuilder.put("app_version", appVersion);
        return mapBuilder.m14824b();
    }

    public final String durationMetricName(AuthSignalTelemetry.Signal signal) {
        signal.getClass();
        return xp5.m20980l(metricName(signal), "_ms");
    }

    public final SentryLogLevel levelFor(boolean failure) {
        return failure ? SentryLogLevel.WARN : SentryLogLevel.INFO;
    }

    public final String metricName(AuthSignalTelemetry.Signal signal) {
        signal.getClass();
        return db0.m9159i(METRIC_PREFIX, signalKey(signal));
    }

    @Override // com.wispr.auth.AuthSignalTelemetry.InterfaceC1706b
    public void onSignal(AuthSignalTelemetry.Signal signal, Map<String, String> attributes, Long durationMs, boolean failure) {
        AuthSignalMetrics authSignalMetrics;
        Exception exc;
        signal.getClass();
        attributes.getClass();
        try {
            Map<String, String> buildCounterTags = buildCounterTags(attributes, "2.8.7");
            SentryStandardTagsKt.emitSentryCount(metricName(signal), buildCounterTags);
            if (durationMs != null) {
                try {
                    SentryStandardTagsKt.emitSentryDistribution(INSTANCE.durationMetricName(signal), durationMs.longValue(), buildCounterTags);
                } catch (Exception e) {
                    exc = e;
                    authSignalMetrics = this;
                    db0.m9174x("auth signal telemetry emit failed: ", exc.getMessage(), KotlinExtensionKt.tag(authSignalMetrics), exc);
                }
            }
            if (!((TelemetryStormCap) C3248c.m14836d(logCaps, signal)).admit()) {
                SentryStandardTagsKt.emitSentryCount(METRIC_LOG_OVERFLOW, buildCounterTags(um3.m19856b(new Pair("signal", signalKey(signal))), "2.8.7"));
                return;
            }
            String str = Build.MANUFACTURER;
            str.getClass();
            authSignalMetrics = this;
            try {
                SentryStandardTagsKt.emitSentryLog(authSignalMetrics.levelFor(failure), MESSAGE, authSignalMetrics.buildLogAttributes(signal, attributes, durationMs, str, String.valueOf(Build.VERSION.SDK_INT), "2.8.7"));
            } catch (Exception e2) {
                e = e2;
                exc = e;
                db0.m9174x("auth signal telemetry emit failed: ", exc.getMessage(), KotlinExtensionKt.tag(authSignalMetrics), exc);
            }
        } catch (Exception e3) {
            e = e3;
            authSignalMetrics = this;
        }
    }

    public final String signalKey(AuthSignalTelemetry.Signal signal) {
        signal.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[signal.ordinal()]) {
            case 1:
                return "request_refresh";
            case 2:
                return "request_refresh_timeout";
            case 3:
                return "deep_link_refused";
            case 4:
                return "error_link_ignored";
            case 5:
                return "error_link_accepted";
            case 6:
                return "workos_primary_result";
            case 7:
                return "workos_session_ended";
            case 8:
                return "appsflyer_identity";
            case 9:
                return "auth_tab_result";
            default:
                ra0.m18540d();
                return null;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/AuthStorageMetrics.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.AuthStorageTelemetry;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.AbstractC3159y3;
import io.sentry.C2599a4;
import io.sentry.C2810b4;
import io.sentry.SentryLogLevel;
import io.sentry.logger.C2957g;
import io.sentry.logger.InterfaceC2951a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.ok0;
import p000.qm1;
import p000.ra0;
import p000.um3;

@Metadata(m14735d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J6\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u0010H\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J6\u0010 \u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u0010H\u0002Jd\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00100\"2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00102\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005JE\u0010&\u001a\u00020\u0018*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00102\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050)\"\u00020\u0005H\u0002¢\u0006\u0002\u0010*JX\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00102\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J*\u0010,\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00052\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b0\u0012\b\b1\u0012\u0004\b\u0003\u0010\u0002¨\u0006/"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AuthStorageMetrics;", "Lcom/wispr/util/AuthStorageTelemetry$Sink;", "<init>", "()V", "MESSAGE", "", "METRIC_MIGRATION", "METRIC_RESTORE", "METRIC_WRITE", "METRIC_DELETE", "METRIC_CIPHER_FAILURE", "METRIC_LOG_OVERFLOW", "METRIC_PRE_SINK_DROPS", "STORM_WINDOW_MS", "", "caps", "", "Lcom/wispr/flowapp/sentry/AuthStorageMetrics$Group;", "Lcom/wispr/flowapp/sentry/TelemetryStormCap;", "groupOf", "event", "Lcom/wispr/util/AuthStorageTelemetry$Event;", "capGroupTag", "onEvent", "", AuthSignalTelemetry.C1705a.OUTCOME, "reason", "flags", "", "onPreSinkDrops", "count", "", "record", "buildCounterTags", "Lkotlin/Pair;", "deviceManufacturer", "androidVersion", DeviceDimensionProvider.KEY_APP_VERSION, "putFlags", "", "names", "", "(Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "buildAttributes", "levelFor", "Lio/sentry/SentryLogLevel;", "Group", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AuthStorageMetrics implements AuthStorageTelemetry.Sink {
    public static final int $stable = 0;
    public static final AuthStorageMetrics INSTANCE = new AuthStorageMetrics();
    private static final String MESSAGE = "flow_auth_storage";
    private static final String METRIC_CIPHER_FAILURE = "android.auth.cipher_failure";
    private static final String METRIC_DELETE = "android.auth.session_delete";
    private static final String METRIC_LOG_OVERFLOW = "android.auth.storage_log_overflow";
    private static final String METRIC_MIGRATION = "android.auth.session_migration";
    private static final String METRIC_PRE_SINK_DROPS = "android.auth.storage_pre_sink_drops";
    private static final String METRIC_RESTORE = "android.auth.session_restore";
    private static final String METRIC_WRITE = "android.auth.session_write";
    private static final long STORM_WINDOW_MS = 60000;
    private static final Map<Group, TelemetryStormCap> caps;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/AuthStorageMetrics$Group;", "", "tag", "", "capPerWindow", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getTag", "()Ljava/lang/String;", "getCapPerWindow", "()I", "MIGRATION", "SESSION", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Group {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Group[] $VALUES;
        public static final Group MIGRATION = new Group("MIGRATION", 0, "migration", 4);
        public static final Group SESSION = new Group("SESSION", 1, EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, 30);
        private final int capPerWindow;
        private final String tag;

        private static final /* synthetic */ Group[] $values() {
            return new Group[]{MIGRATION, SESSION};
        }

        static {
            Group[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Group(String str, int i, String str2, int i2) {
            this.tag = str2;
            this.capPerWindow = i2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Group valueOf(String str) {
            return (Group) Enum.valueOf(Group.class, str);
        }

        public static Group[] values() {
            return (Group[]) $VALUES.clone();
        }

        public final int getCapPerWindow() {
            return this.capPerWindow;
        }

        public final String getTag() {
            return this.tag;
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthStorageTelemetry.Event.values().length];
            try {
                iArr[AuthStorageTelemetry.Event.MIGRATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthStorageTelemetry.Event.SESSION_RESTORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthStorageTelemetry.Event.SESSION_WRITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AuthStorageTelemetry.Event.SESSION_DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AuthStorageTelemetry.Event.CIPHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        qm1 entries = Group.getEntries();
        int m19855a = um3.m19855a(ok0.m17613p(entries, 10));
        if (m19855a < 16) {
            m19855a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
        for (Object obj : entries) {
            linkedHashMap.put(obj, new TelemetryStormCap(60000L, ((Group) obj).getCapPerWindow(), null, 4, null));
        }
        caps = linkedHashMap;
    }

    private AuthStorageMetrics() {
    }

    private final Group groupOf(AuthStorageTelemetry.Event event) {
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            return Group.MIGRATION;
        }
        if (i == 2 || i == 3 || i == 4 || i == 5) {
            return Group.SESSION;
        }
        ra0.m18540d();
        return null;
    }

    private final void putFlags(Map<String, String> map, Map<String, Boolean> map2, String... strArr) {
        for (String str : strArr) {
            Boolean bool = map2.get(str);
            map.put(str, String.valueOf(bool != null ? bool.booleanValue() : false));
        }
    }

    private final void record(AuthStorageTelemetry.Event event, String outcome, String reason, Map<String, Boolean> flags) {
        AuthStorageMetrics authStorageMetrics;
        try {
            String str = Build.MANUFACTURER;
            String valueOf = String.valueOf(Build.VERSION.SDK_INT);
            str.getClass();
            authStorageMetrics = this;
            try {
                Pair<String, Map<String, String>> buildCounterTags = authStorageMetrics.buildCounterTags(event, outcome, reason, flags, str, valueOf, "2.8.7");
                SentryStandardTagsKt.emitSentryCount((String) buildCounterTags.f27293d, (Map) buildCounterTags.f27294e);
                Group groupOf = authStorageMetrics.groupOf(event);
                if (!((TelemetryStormCap) C3248c.m14836d(caps, groupOf)).admit()) {
                    SentryStandardTagsKt.emitSentryCount(METRIC_LOG_OVERFLOW, C3248c.m14838f(new Pair("group", groupOf.getTag()), new Pair("app_version", "2.8.7")));
                    return;
                }
                Map<String, String> buildAttributes = authStorageMetrics.buildAttributes(event, outcome, reason, flags, str, valueOf, "2.8.7");
                InterfaceC2951a m13850k = AbstractC3159y3.m13850k();
                SentryLogLevel levelFor = authStorageMetrics.levelFor(event, outcome, flags);
                ArrayList arrayList = new ArrayList(buildAttributes.size());
                for (Map.Entry<String, String> entry : buildAttributes.entrySet()) {
                    arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
                }
                C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
                m13850k.mo13625e(levelFor, C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), MESSAGE, new Object[0]);
            } catch (Exception e) {
                e = e;
                Exception exc = e;
                db0.m9174x("auth storage telemetry emit failed: ", exc.getMessage(), KotlinExtensionKt.tag(authStorageMetrics), exc);
            }
        } catch (Exception e2) {
            e = e2;
            authStorageMetrics = this;
        }
    }

    public final Map<String, String> buildAttributes(AuthStorageTelemetry.Event event, String outcome, String reason, Map<String, Boolean> flags, String deviceManufacturer, String androidVersion, String appVersion) {
        event.getClass();
        outcome.getClass();
        flags.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("event", event.getKey());
        mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
        if (reason != null) {
        }
        for (Map.Entry<String, Boolean> entry : flags.entrySet()) {
            mapBuilder.put(entry.getKey(), String.valueOf(entry.getValue().booleanValue()));
        }
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("android_version", androidVersion);
        return mapBuilder.m14824b();
    }

    public final Pair<String, Map<String, String>> buildCounterTags(AuthStorageTelemetry.Event event, String outcome, String reason, Map<String, Boolean> flags, String deviceManufacturer, String androidVersion, String appVersion) {
        event.getClass();
        outcome.getClass();
        flags.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
            mapBuilder.put("app_version", appVersion);
            INSTANCE.putFlags(mapBuilder, flags, AuthStorageTelemetry.Flag.LEGACY_PREFS_NONEMPTY, AuthStorageTelemetry.Flag.UNMATCHED_SB_KEY, AuthStorageTelemetry.Flag.PURGE_FAILED);
            return new Pair<>(METRIC_MIGRATION, mapBuilder.m14824b());
        }
        if (i == 2) {
            MapBuilder mapBuilder2 = new MapBuilder();
            mapBuilder2.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
            mapBuilder2.put("app_version", appVersion);
            INSTANCE.putFlags(mapBuilder2, flags, AuthStorageTelemetry.Flag.FROM_LEGACY, AuthStorageTelemetry.Flag.WORKOS_STORE);
            return new Pair<>(METRIC_RESTORE, mapBuilder2.m14824b());
        }
        if (i == 3) {
            MapBuilder mapBuilder3 = new MapBuilder();
            mapBuilder3.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
            mapBuilder3.put("app_version", appVersion);
            INSTANCE.putFlags(mapBuilder3, flags, AuthStorageTelemetry.Flag.WORKOS_STORE);
            return new Pair<>(METRIC_WRITE, mapBuilder3.m14824b());
        }
        if (i == 4) {
            MapBuilder mapBuilder4 = new MapBuilder();
            mapBuilder4.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
            mapBuilder4.put("app_version", appVersion);
            INSTANCE.putFlags(mapBuilder4, flags, AuthStorageTelemetry.Flag.WORKOS_STORE);
            return new Pair<>(METRIC_DELETE, mapBuilder4.m14824b());
        }
        if (i != 5) {
            ra0.m18540d();
            return null;
        }
        MapBuilder mapBuilder5 = new MapBuilder();
        mapBuilder5.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
        if (reason == null) {
            reason = "other";
        }
        mapBuilder5.put("reason", reason);
        mapBuilder5.put("device_manufacturer", deviceManufacturer);
        mapBuilder5.put("android_version", androidVersion);
        INSTANCE.putFlags(mapBuilder5, flags, AuthStorageTelemetry.Flag.WORKOS_STORE);
        return new Pair<>(METRIC_CIPHER_FAILURE, mapBuilder5.m14824b());
    }

    public final String capGroupTag(AuthStorageTelemetry.Event event) {
        event.getClass();
        return groupOf(event).getTag();
    }

    public final SentryLogLevel levelFor(AuthStorageTelemetry.Event event, String outcome, Map<String, Boolean> flags) {
        event.getClass();
        outcome.getClass();
        flags.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            Boolean bool = flags.get(AuthStorageTelemetry.Flag.UNMATCHED_SB_KEY);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.m14858c(bool, bool2) && !Intrinsics.m14858c(flags.get(AuthStorageTelemetry.Flag.PURGE_FAILED), bool2)) {
                return (Intrinsics.m14858c(outcome, AuthStorageTelemetry.Outcome.CLAIM_FAILED) || Intrinsics.m14858c(outcome, AuthStorageTelemetry.Outcome.IMPORT_WRITE_FAILED)) ? SentryLogLevel.WARN : SentryLogLevel.INFO;
            }
            return SentryLogLevel.WARN;
        }
        if (i == 2) {
            return (Intrinsics.m14858c(outcome, "restored") || Intrinsics.m14858c(outcome, AuthStorageTelemetry.Outcome.ABSENT)) ? SentryLogLevel.INFO : SentryLogLevel.WARN;
        }
        if (i == 3) {
            return Intrinsics.m14858c(outcome, AuthStorageTelemetry.Outcome.STORED) ? SentryLogLevel.INFO : SentryLogLevel.WARN;
        }
        if (i == 4) {
            return Intrinsics.m14858c(outcome, AuthStorageTelemetry.Outcome.DELETED) ? SentryLogLevel.INFO : SentryLogLevel.WARN;
        }
        if (i == 5) {
            return SentryLogLevel.WARN;
        }
        ra0.m18540d();
        return null;
    }

    @Override // com.wispr.util.AuthStorageTelemetry.Sink
    public void onEvent(AuthStorageTelemetry.Event event, String outcome, String reason, Map<String, Boolean> flags) {
        event.getClass();
        outcome.getClass();
        flags.getClass();
        record(event, outcome, reason, flags);
    }

    @Override // com.wispr.util.AuthStorageTelemetry.Sink
    public void onPreSinkDrops(int count) {
        SentryStandardTagsKt.emitSentryDistribution(METRIC_PRE_SINK_DROPS, count, um3.m19856b(new Pair("app_version", "2.8.7")));
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BoundIntegral.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC2387g;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BoundIntegral;", "", LivenessSessionRecord.STATE_BOUND, "", "anchorElapsedMs", "", "boundMs", "unboundMs", "observed", "<init>", "(ZJJJZ)V", "getBound", "()Z", "getAnchorElapsedMs", "()J", "getBoundMs", "getUnboundMs", "getObserved", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class BoundIntegral {
    private final long anchorElapsedMs;
    private final boolean bound;
    private final long boundMs;
    private final boolean observed;
    private final long unboundMs;

    public /* synthetic */ BoundIntegral(boolean z, long j, long j2, long j3, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, j, j2, j3, (i & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ BoundIntegral copy$default(BoundIntegral boundIntegral, boolean z, long j, long j2, long j3, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = boundIntegral.bound;
        }
        if ((i & 2) != 0) {
            j = boundIntegral.anchorElapsedMs;
        }
        if ((i & 4) != 0) {
            j2 = boundIntegral.boundMs;
        }
        if ((i & 8) != 0) {
            j3 = boundIntegral.unboundMs;
        }
        if ((i & 16) != 0) {
            z2 = boundIntegral.observed;
        }
        boolean z3 = z2;
        long j4 = j3;
        return boundIntegral.copy(z, j, j2, j4, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getBound() {
        return this.bound;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAnchorElapsedMs() {
        return this.anchorElapsedMs;
    }

    /* renamed from: component3, reason: from getter */
    public final long getBoundMs() {
        return this.boundMs;
    }

    /* renamed from: component4, reason: from getter */
    public final long getUnboundMs() {
        return this.unboundMs;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getObserved() {
        return this.observed;
    }

    public final BoundIntegral copy(boolean bound, long anchorElapsedMs, long boundMs, long unboundMs, boolean observed) {
        return new BoundIntegral(bound, anchorElapsedMs, boundMs, unboundMs, observed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundIntegral)) {
            return false;
        }
        BoundIntegral boundIntegral = (BoundIntegral) other;
        return this.bound == boundIntegral.bound && this.anchorElapsedMs == boundIntegral.anchorElapsedMs && this.boundMs == boundIntegral.boundMs && this.unboundMs == boundIntegral.unboundMs && this.observed == boundIntegral.observed;
    }

    public final long getAnchorElapsedMs() {
        return this.anchorElapsedMs;
    }

    public final boolean getBound() {
        return this.bound;
    }

    public final long getBoundMs() {
        return this.boundMs;
    }

    public final boolean getObserved() {
        return this.observed;
    }

    public final long getUnboundMs() {
        return this.unboundMs;
    }

    public int hashCode() {
        return Boolean.hashCode(this.observed) + sx2.m19170b(sx2.m19170b(sx2.m19170b(Boolean.hashCode(this.bound) * 31, 31, this.anchorElapsedMs), 31, this.boundMs), 31, this.unboundMs);
    }

    public String toString() {
        boolean z = this.bound;
        long j = this.anchorElapsedMs;
        long j2 = this.boundMs;
        long j3 = this.unboundMs;
        boolean z2 = this.observed;
        StringBuilder sb = new StringBuilder("BoundIntegral(bound=");
        sb.append(z);
        sb.append(", anchorElapsedMs=");
        sb.append(j);
        AbstractC2387g.m11477C(sb, ", boundMs=", j2, ", unboundMs=");
        sb.append(j3);
        sb.append(", observed=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public BoundIntegral(boolean z, long j, long j2, long j3, boolean z2) {
        this.bound = z;
        this.anchorElapsedMs = j;
        this.boundMs = j2;
        this.unboundMs = j3;
        this.observed = z2;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleAppCounters.java =====
package com.wispr.flowapp.sentry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3245a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.ny4;
import p000.ok0;
import p000.qm1;
import p000.um3;

@Metadata(m14735d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0017J\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\"J\u001e\u0010#\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010%\u001a\u00020&H\u0002J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\u0014\u0010(\u001a\u00020\u001f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\u0006\u0010*\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R2\u0010\u0015\u001a&\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u0017 \u0018*\u0012\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u0017\u0018\u00010\u00190\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleAppCounters;", "", "surfaceClass", "", "<init>", "(Ljava/lang/String;)V", "getSurfaceClass", "()Ljava/lang/String;", "focusEligible", "Ljava/util/concurrent/atomic/AtomicLong;", "getFocusEligible", "()Ljava/util/concurrent/atomic/AtomicLong;", "bubbleShown", "getBubbleShown", "focusSuppressed", "getFocusSuppressed", "fails", "", "Lcom/wispr/flowapp/sentry/BubbleFailBucket;", "getFails", "()Ljava/util/Map;", "renderSamples", "", "", "kotlin.jvm.PlatformType", "", "renderSeen", "", "rng", "Ljava/util/Random;", "recordRender", "", "ms", "renderPercentiles", "Lkotlin/Pair;", "percentileOf", "sorted", "fraction", "", "renderSampleSnapshot", "seedRenderSamples", "samples", "failTotal", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleAppCounters {

    @Deprecated
    public static final int RENDER_PERSIST_SAMPLES = 16;

    @Deprecated
    public static final int RENDER_SAMPLE_CAP = 128;
    private final AtomicLong bubbleShown;
    private final Map<BubbleFailBucket, AtomicLong> fails;
    private final AtomicLong focusEligible;
    private final AtomicLong focusSuppressed;
    private final List<Integer> renderSamples;
    private long renderSeen;
    private final Random rng;
    private final String surfaceClass;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public BubbleAppCounters(String str) {
        str.getClass();
        this.surfaceClass = str;
        this.focusEligible = new AtomicLong(0L);
        this.bubbleShown = new AtomicLong(0L);
        this.focusSuppressed = new AtomicLong(0L);
        qm1 entries = BubbleFailBucket.getEntries();
        int m19855a = um3.m19855a(ok0.m17613p(entries, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a < 16 ? 16 : m19855a);
        for (Object obj : entries) {
            linkedHashMap.put(obj, new AtomicLong(0L));
        }
        this.fails = linkedHashMap;
        this.renderSamples = Collections.synchronizedList(new ArrayList(128));
        this.rng = new Random();
    }

    private final int percentileOf(List<Integer> sorted, double fraction) {
        return sorted.get(ny4.m17294f((int) ((sorted.size() - 1) * fraction), 0, sorted.size() - 1)).intValue();
    }

    public final long failTotal() {
        Iterator<T> it = this.fails.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((AtomicLong) it.next()).get();
        }
        return j;
    }

    public final AtomicLong getBubbleShown() {
        return this.bubbleShown;
    }

    public final Map<BubbleFailBucket, AtomicLong> getFails() {
        return this.fails;
    }

    public final AtomicLong getFocusEligible() {
        return this.focusEligible;
    }

    public final AtomicLong getFocusSuppressed() {
        return this.focusSuppressed;
    }

    public final String getSurfaceClass() {
        return this.surfaceClass;
    }

    public final void recordRender(int ms) {
        List<Integer> list = this.renderSamples;
        list.getClass();
        synchronized (list) {
            try {
                this.renderSeen++;
                if (this.renderSamples.size() < 128) {
                    this.renderSamples.add(Integer.valueOf(ms));
                } else {
                    long nextDouble = (long) (this.rng.nextDouble() * this.renderSeen);
                    if (nextDouble < 128) {
                        this.renderSamples.set((int) nextDouble, Integer.valueOf(ms));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Pair<Integer, Integer> renderPercentiles() {
        List<Integer> list = this.renderSamples;
        list.getClass();
        synchronized (list) {
            if (this.renderSamples.isEmpty()) {
                return new Pair<>(-1, -1);
            }
            List<Integer> list2 = this.renderSamples;
            list2.getClass();
            List<Integer> m14777h0 = CollectionsKt.m14777h0(list2);
            return new Pair<>(Integer.valueOf(percentileOf(m14777h0, 0.5d)), Integer.valueOf(percentileOf(m14777h0, 0.95d)));
        }
    }

    public final List<Integer> renderSampleSnapshot() {
        List<Integer> m14779j0;
        List<Integer> list = this.renderSamples;
        list.getClass();
        synchronized (list) {
            try {
                int size = this.renderSamples.size();
                List<Integer> list2 = this.renderSamples;
                if (size <= 16) {
                    list2.getClass();
                    m14779j0 = CollectionsKt.m14783n0(list2);
                } else {
                    list2.getClass();
                    m14779j0 = CollectionsKt.m14779j0(C3245a.m14795d(list2), 16);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m14779j0;
    }

    public final void seedRenderSamples(List<Integer> samples) {
        samples.getClass();
        List<Integer> list = this.renderSamples;
        list.getClass();
        synchronized (list) {
            this.renderSamples.clear();
            this.renderSamples.addAll(CollectionsKt.m14779j0(samples, 128));
            this.renderSeen = this.renderSamples.size();
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleAppCounters$Companion;", "", "<init>", "()V", "RENDER_SAMPLE_CAP", "", "RENDER_PERSIST_SAMPLES", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleAppRow.java =====
package com.wispr.flowapp.sentry;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\fHÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003Je\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\tHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0000¨\u0006+"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleAppRow;", "", "packageName", "", "surfaceClass", "focusEligible", "", "bubbleShown", "renderP50Ms", "", "renderP95Ms", "fails", "", "Lcom/wispr/flowapp/sentry/BubbleFailBucket;", "focusSuppressed", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJIILjava/util/Map;J)V", "getPackageName", "()Ljava/lang/String;", "getSurfaceClass", "getFocusEligible", "()J", "getBubbleShown", "getRenderP50Ms", "()I", "getRenderP95Ms", "getFails", "()Ljava/util/Map;", "getFocusSuppressed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BubbleAppRow {
    public static final int $stable = 8;
    private final long bubbleShown;
    private final Map<BubbleFailBucket, Long> fails;
    private final long focusEligible;
    private final long focusSuppressed;
    private final String packageName;
    private final int renderP50Ms;
    private final int renderP95Ms;
    private final String surfaceClass;

    public /* synthetic */ BubbleAppRow(String str, String str2, long j, long j2, int i, int i2, Map map, long j3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, i, i2, map, (i3 & 128) != 0 ? 0L : j3);
    }

    public static /* synthetic */ BubbleAppRow copy$default(BubbleAppRow bubbleAppRow, String str, String str2, long j, long j2, int i, int i2, Map map, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = bubbleAppRow.packageName;
        }
        if ((i3 & 2) != 0) {
            str2 = bubbleAppRow.surfaceClass;
        }
        if ((i3 & 4) != 0) {
            j = bubbleAppRow.focusEligible;
        }
        if ((i3 & 8) != 0) {
            j2 = bubbleAppRow.bubbleShown;
        }
        if ((i3 & 16) != 0) {
            i = bubbleAppRow.renderP50Ms;
        }
        if ((i3 & 32) != 0) {
            i2 = bubbleAppRow.renderP95Ms;
        }
        if ((i3 & 64) != 0) {
            map = bubbleAppRow.fails;
        }
        if ((i3 & 128) != 0) {
            j3 = bubbleAppRow.focusSuppressed;
        }
        Map map2 = map;
        int i4 = i;
        long j4 = j2;
        long j5 = j;
        return bubbleAppRow.copy(str, str2, j5, j4, i4, i2, map2, j3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSurfaceClass() {
        return this.surfaceClass;
    }

    /* renamed from: component3, reason: from getter */
    public final long getFocusEligible() {
        return this.focusEligible;
    }

    /* renamed from: component4, reason: from getter */
    public final long getBubbleShown() {
        return this.bubbleShown;
    }

    /* renamed from: component5, reason: from getter */
    public final int getRenderP50Ms() {
        return this.renderP50Ms;
    }

    /* renamed from: component6, reason: from getter */
    public final int getRenderP95Ms() {
        return this.renderP95Ms;
    }

    public final Map<BubbleFailBucket, Long> component7() {
        return this.fails;
    }

    /* renamed from: component8, reason: from getter */
    public final long getFocusSuppressed() {
        return this.focusSuppressed;
    }

    public final BubbleAppRow copy(String packageName, String surfaceClass, long focusEligible, long bubbleShown, int renderP50Ms, int renderP95Ms, Map<BubbleFailBucket, Long> fails, long focusSuppressed) {
        packageName.getClass();
        surfaceClass.getClass();
        fails.getClass();
        return new BubbleAppRow(packageName, surfaceClass, focusEligible, bubbleShown, renderP50Ms, renderP95Ms, fails, focusSuppressed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleAppRow)) {
            return false;
        }
        BubbleAppRow bubbleAppRow = (BubbleAppRow) other;
        return Intrinsics.m14858c(this.packageName, bubbleAppRow.packageName) && Intrinsics.m14858c(this.surfaceClass, bubbleAppRow.surfaceClass) && this.focusEligible == bubbleAppRow.focusEligible && this.bubbleShown == bubbleAppRow.bubbleShown && this.renderP50Ms == bubbleAppRow.renderP50Ms && this.renderP95Ms == bubbleAppRow.renderP95Ms && Intrinsics.m14858c(this.fails, bubbleAppRow.fails) && this.focusSuppressed == bubbleAppRow.focusSuppressed;
    }

    public final long getBubbleShown() {
        return this.bubbleShown;
    }

    public final Map<BubbleFailBucket, Long> getFails() {
        return this.fails;
    }

    public final long getFocusEligible() {
        return this.focusEligible;
    }

    public final long getFocusSuppressed() {
        return this.focusSuppressed;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getRenderP50Ms() {
        return this.renderP50Ms;
    }

    public final int getRenderP95Ms() {
        return this.renderP95Ms;
    }

    public final String getSurfaceClass() {
        return this.surfaceClass;
    }

    public int hashCode() {
        return Long.hashCode(this.focusSuppressed) + xp5.m20976h(this.fails, sx2.m19169a(this.renderP95Ms, sx2.m19169a(this.renderP50Ms, sx2.m19170b(sx2.m19170b(xp5.m20974f(this.packageName.hashCode() * 31, this.surfaceClass, 31), 31, this.focusEligible), 31, this.bubbleShown), 31), 31), 31);
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.surfaceClass;
        long j = this.focusEligible;
        long j2 = this.bubbleShown;
        int i = this.renderP50Ms;
        int i2 = this.renderP95Ms;
        Map<BubbleFailBucket, Long> map = this.fails;
        long j3 = this.focusSuppressed;
        StringBuilder m11491m = AbstractC2387g.m11491m("BubbleAppRow(packageName=", str, ", surfaceClass=", str2, ", focusEligible=");
        m11491m.append(j);
        AbstractC2387g.m11477C(m11491m, ", bubbleShown=", j2, ", renderP50Ms=");
        db0.m9176z(m11491m, i, ", renderP95Ms=", i2, ", fails=");
        m11491m.append(map);
        m11491m.append(", focusSuppressed=");
        m11491m.append(j3);
        m11491m.append(")");
        return m11491m.toString();
    }

    public BubbleAppRow(String str, String str2, long j, long j2, int i, int i2, Map<BubbleFailBucket, Long> map, long j3) {
        str.getClass();
        str2.getClass();
        map.getClass();
        this.packageName = str;
        this.surfaceClass = str2;
        this.focusEligible = j;
        this.bubbleShown = j2;
        this.renderP50Ms = i;
        this.renderP95Ms = i2;
        this.fails = map;
        this.focusSuppressed = j3;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleAttachFailureKind.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleAttachFailureKind;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "ILLEGAL_STATE", "ILLEGAL_ARGUMENT", "SECURITY", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleAttachFailureKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BubbleAttachFailureKind[] $VALUES;
    private final String tag;
    public static final BubbleAttachFailureKind ILLEGAL_STATE = new BubbleAttachFailureKind("ILLEGAL_STATE", 0, "illegal_state");
    public static final BubbleAttachFailureKind ILLEGAL_ARGUMENT = new BubbleAttachFailureKind("ILLEGAL_ARGUMENT", 1, "illegal_argument");
    public static final BubbleAttachFailureKind SECURITY = new BubbleAttachFailureKind("SECURITY", 2, "security");

    private static final /* synthetic */ BubbleAttachFailureKind[] $values() {
        return new BubbleAttachFailureKind[]{ILLEGAL_STATE, ILLEGAL_ARGUMENT, SECURITY};
    }

    static {
        BubbleAttachFailureKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BubbleAttachFailureKind(String str, int i, String str2) {
        this.tag = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BubbleAttachFailureKind valueOf(String str) {
        return (BubbleAttachFailureKind) Enum.valueOf(BubbleAttachFailureKind.class, str);
    }

    public static BubbleAttachFailureKind[] values() {
        return (BubbleAttachFailureKind[]) $VALUES.clone();
    }

    public final String getTag() {
        return this.tag;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleDeviceCounters.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "", "msServiceBound", "", "msServiceUnbound", "focusSuppressed", "focusEligibleTotal", "pendingDaysDropped", "msGhost", "ghostEpisodes", "<init>", "(JJJJJJJ)V", "getMsServiceBound", "()J", "getMsServiceUnbound", "getFocusSuppressed", "getFocusEligibleTotal", "getPendingDaysDropped", "getMsGhost", "getGhostEpisodes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BubbleDeviceCounters {
    public static final int $stable = 0;
    private final long focusEligibleTotal;
    private final long focusSuppressed;
    private final long ghostEpisodes;
    private final long msGhost;
    private final long msServiceBound;
    private final long msServiceUnbound;
    private final long pendingDaysDropped;

    public /* synthetic */ BubbleDeviceCounters(long j, long j2, long j3, long j4, long j5, long j6, long j7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? 0L : j5, (i & 32) != 0 ? 0L : j6, (i & 64) != 0 ? 0L : j7);
    }

    /* renamed from: component1, reason: from getter */
    public final long getMsServiceBound() {
        return this.msServiceBound;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMsServiceUnbound() {
        return this.msServiceUnbound;
    }

    /* renamed from: component3, reason: from getter */
    public final long getFocusSuppressed() {
        return this.focusSuppressed;
    }

    /* renamed from: component4, reason: from getter */
    public final long getFocusEligibleTotal() {
        return this.focusEligibleTotal;
    }

    /* renamed from: component5, reason: from getter */
    public final long getPendingDaysDropped() {
        return this.pendingDaysDropped;
    }

    /* renamed from: component6, reason: from getter */
    public final long getMsGhost() {
        return this.msGhost;
    }

    /* renamed from: component7, reason: from getter */
    public final long getGhostEpisodes() {
        return this.ghostEpisodes;
    }

    public final BubbleDeviceCounters copy(long msServiceBound, long msServiceUnbound, long focusSuppressed, long focusEligibleTotal, long pendingDaysDropped, long msGhost, long ghostEpisodes) {
        return new BubbleDeviceCounters(msServiceBound, msServiceUnbound, focusSuppressed, focusEligibleTotal, pendingDaysDropped, msGhost, ghostEpisodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleDeviceCounters)) {
            return false;
        }
        BubbleDeviceCounters bubbleDeviceCounters = (BubbleDeviceCounters) other;
        return this.msServiceBound == bubbleDeviceCounters.msServiceBound && this.msServiceUnbound == bubbleDeviceCounters.msServiceUnbound && this.focusSuppressed == bubbleDeviceCounters.focusSuppressed && this.focusEligibleTotal == bubbleDeviceCounters.focusEligibleTotal && this.pendingDaysDropped == bubbleDeviceCounters.pendingDaysDropped && this.msGhost == bubbleDeviceCounters.msGhost && this.ghostEpisodes == bubbleDeviceCounters.ghostEpisodes;
    }

    public final long getFocusEligibleTotal() {
        return this.focusEligibleTotal;
    }

    public final long getFocusSuppressed() {
        return this.focusSuppressed;
    }

    public final long getGhostEpisodes() {
        return this.ghostEpisodes;
    }

    public final long getMsGhost() {
        return this.msGhost;
    }

    public final long getMsServiceBound() {
        return this.msServiceBound;
    }

    public final long getMsServiceUnbound() {
        return this.msServiceUnbound;
    }

    public final long getPendingDaysDropped() {
        return this.pendingDaysDropped;
    }

    public int hashCode() {
        return Long.hashCode(this.ghostEpisodes) + sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(Long.hashCode(this.msServiceBound) * 31, 31, this.msServiceUnbound), 31, this.focusSuppressed), 31, this.focusEligibleTotal), 31, this.pendingDaysDropped), 31, this.msGhost);
    }

    public String toString() {
        long j = this.msServiceBound;
        long j2 = this.msServiceUnbound;
        long j3 = this.focusSuppressed;
        long j4 = this.focusEligibleTotal;
        long j5 = this.pendingDaysDropped;
        long j6 = this.msGhost;
        long j7 = this.ghostEpisodes;
        StringBuilder m20984p = xp5.m20984p(j, "BubbleDeviceCounters(msServiceBound=", ", msServiceUnbound=");
        m20984p.append(j2);
        AbstractC2387g.m11477C(m20984p, ", focusSuppressed=", j3, ", focusEligibleTotal=");
        m20984p.append(j4);
        AbstractC2387g.m11477C(m20984p, ", pendingDaysDropped=", j5, ", msGhost=");
        m20984p.append(j6);
        m20984p.append(", ghostEpisodes=");
        m20984p.append(j7);
        m20984p.append(")");
        return m20984p.toString();
    }

    public BubbleDeviceCounters(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.msServiceBound = j;
        this.msServiceUnbound = j2;
        this.focusSuppressed = j3;
        this.focusEligibleTotal = j4;
        this.pendingDaysDropped = j5;
        this.msGhost = j6;
        this.ghostEpisodes = j7;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleFailBucket.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleFailBucket;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SERVICE_UNBOUND", "OVERLAY_OP_DENIED", "WINDOW_ADD_THREW", "NEVER_VISIBLE", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleFailBucket {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BubbleFailBucket[] $VALUES;
    private final String key;
    public static final BubbleFailBucket SERVICE_UNBOUND = new BubbleFailBucket("SERVICE_UNBOUND", 0, "fail_service_unbound");
    public static final BubbleFailBucket OVERLAY_OP_DENIED = new BubbleFailBucket("OVERLAY_OP_DENIED", 1, "fail_overlay_op_denied");
    public static final BubbleFailBucket WINDOW_ADD_THREW = new BubbleFailBucket("WINDOW_ADD_THREW", 2, "fail_window_add_threw");
    public static final BubbleFailBucket NEVER_VISIBLE = new BubbleFailBucket("NEVER_VISIBLE", 3, "fail_never_visible");

    private static final /* synthetic */ BubbleFailBucket[] $values() {
        return new BubbleFailBucket[]{SERVICE_UNBOUND, OVERLAY_OP_DENIED, WINDOW_ADD_THREW, NEVER_VISIBLE};
    }

    static {
        BubbleFailBucket[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BubbleFailBucket(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BubbleFailBucket valueOf(String str) {
        return (BubbleFailBucket) Enum.valueOf(BubbleFailBucket.class, str);
    }

    public static BubbleFailBucket[] values() {
        return (BubbleFailBucket[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleMissReason.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.bw6;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleMissReason;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "NONE", "INELIGIBLE", "NO_OVERLAY_PERMISSION", "SNOOZED", "ADD_VIEW_FAILED", "SUPERSEDED", "DETACHED", "ALPHA_ZERO", "TEARDOWN", "SNAPSHOT_ERROR", "RENDER_UNCONFIRMED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleMissReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BubbleMissReason[] $VALUES;
    private final String tag;
    public static final BubbleMissReason NONE = new BubbleMissReason("NONE", 0, "none");
    public static final BubbleMissReason INELIGIBLE = new BubbleMissReason("INELIGIBLE", 1, "ineligible");
    public static final BubbleMissReason NO_OVERLAY_PERMISSION = new BubbleMissReason("NO_OVERLAY_PERMISSION", 2, "no_overlay_permission");
    public static final BubbleMissReason SNOOZED = new BubbleMissReason("SNOOZED", 3, "snoozed");
    public static final BubbleMissReason ADD_VIEW_FAILED = new BubbleMissReason("ADD_VIEW_FAILED", 4, "add_view_failed");
    public static final BubbleMissReason SUPERSEDED = new BubbleMissReason("SUPERSEDED", 5, bw6.ADOPT_FAILED_SUPERSEDED);
    public static final BubbleMissReason DETACHED = new BubbleMissReason("DETACHED", 6, "detached");
    public static final BubbleMissReason ALPHA_ZERO = new BubbleMissReason("ALPHA_ZERO", 7, "alpha_zero");
    public static final BubbleMissReason TEARDOWN = new BubbleMissReason("TEARDOWN", 8, "teardown");
    public static final BubbleMissReason SNAPSHOT_ERROR = new BubbleMissReason("SNAPSHOT_ERROR", 9, "snapshot_error");
    public static final BubbleMissReason RENDER_UNCONFIRMED = new BubbleMissReason("RENDER_UNCONFIRMED", 10, "render_unconfirmed");

    private static final /* synthetic */ BubbleMissReason[] $values() {
        return new BubbleMissReason[]{NONE, INELIGIBLE, NO_OVERLAY_PERMISSION, SNOOZED, ADD_VIEW_FAILED, SUPERSEDED, DETACHED, ALPHA_ZERO, TEARDOWN, SNAPSHOT_ERROR, RENDER_UNCONFIRMED};
    }

    static {
        BubbleMissReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BubbleMissReason(String str, int i, String str2) {
        this.tag = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BubbleMissReason valueOf(String str) {
        return (BubbleMissReason) Enum.valueOf(BubbleMissReason.class, str);
    }

    public static BubbleMissReason[] values() {
        return (BubbleMissReason[]) $VALUES.clone();
    }

    public final String getTag() {
        return this.tag;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleOpportunity.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleOpportunity;", "", "epochId", "", "seq", "", "flowState", "packageName", "openedAtMs", "transcriptionId", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getEpochId", "()Ljava/lang/String;", "getSeq", "()J", "getFlowState", "getPackageName", "getOpenedAtMs", "getTranscriptionId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BubbleOpportunity {
    public static final int $stable = 0;
    private final String epochId;
    private final String flowState;
    private final long openedAtMs;
    private final String packageName;
    private final long seq;
    private final String transcriptionId;

    public BubbleOpportunity(String str, long j, String str2, String str3, long j2, String str4) {
        str.getClass();
        str2.getClass();
        this.epochId = str;
        this.seq = j;
        this.flowState = str2;
        this.packageName = str3;
        this.openedAtMs = j2;
        this.transcriptionId = str4;
    }

    public static /* synthetic */ BubbleOpportunity copy$default(BubbleOpportunity bubbleOpportunity, String str, long j, String str2, String str3, long j2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bubbleOpportunity.epochId;
        }
        if ((i & 2) != 0) {
            j = bubbleOpportunity.seq;
        }
        if ((i & 4) != 0) {
            str2 = bubbleOpportunity.flowState;
        }
        if ((i & 8) != 0) {
            str3 = bubbleOpportunity.packageName;
        }
        if ((i & 16) != 0) {
            j2 = bubbleOpportunity.openedAtMs;
        }
        if ((i & 32) != 0) {
            str4 = bubbleOpportunity.transcriptionId;
        }
        String str5 = str4;
        return bubbleOpportunity.copy(str, j, str2, str3, j2, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEpochId() {
        return this.epochId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getSeq() {
        return this.seq;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFlowState() {
        return this.flowState;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component5, reason: from getter */
    public final long getOpenedAtMs() {
        return this.openedAtMs;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTranscriptionId() {
        return this.transcriptionId;
    }

    public final BubbleOpportunity copy(String epochId, long seq, String flowState, String packageName, long openedAtMs, String transcriptionId) {
        epochId.getClass();
        flowState.getClass();
        return new BubbleOpportunity(epochId, seq, flowState, packageName, openedAtMs, transcriptionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleOpportunity)) {
            return false;
        }
        BubbleOpportunity bubbleOpportunity = (BubbleOpportunity) other;
        return Intrinsics.m14858c(this.epochId, bubbleOpportunity.epochId) && this.seq == bubbleOpportunity.seq && Intrinsics.m14858c(this.flowState, bubbleOpportunity.flowState) && Intrinsics.m14858c(this.packageName, bubbleOpportunity.packageName) && this.openedAtMs == bubbleOpportunity.openedAtMs && Intrinsics.m14858c(this.transcriptionId, bubbleOpportunity.transcriptionId);
    }

    public final String getEpochId() {
        return this.epochId;
    }

    public final String getFlowState() {
        return this.flowState;
    }

    public final long getOpenedAtMs() {
        return this.openedAtMs;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getSeq() {
        return this.seq;
    }

    public final String getTranscriptionId() {
        return this.transcriptionId;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(sx2.m19170b(this.epochId.hashCode() * 31, 31, this.seq), this.flowState, 31);
        String str = this.packageName;
        int m19170b = sx2.m19170b((m20974f + (str == null ? 0 : str.hashCode())) * 31, 31, this.openedAtMs);
        String str2 = this.transcriptionId;
        return m19170b + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.epochId;
        long j = this.seq;
        String str2 = this.flowState;
        String str3 = this.packageName;
        long j2 = this.openedAtMs;
        String str4 = this.transcriptionId;
        StringBuilder sb = new StringBuilder("BubbleOpportunity(epochId=");
        sb.append(str);
        sb.append(", seq=");
        sb.append(j);
        xp5.m20992x(sb, ", flowState=", str2, ", packageName=", str3);
        AbstractC2387g.m11477C(sb, ", openedAtMs=", j2, ", transcriptionId=");
        return db0.m9165o(sb, str4, ")");
    }

    public /* synthetic */ BubbleOpportunity(String str, long j, String str2, String str3, long j2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, str3, j2, (i & 32) != 0 ? null : str4);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleOpportunityResult.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.AuthSignalTelemetry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003JX\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fÊ\u0001\f\b0\u0012\b\b1\u0012\u0004\b\u0003\u0010\u0002¨\u0006/"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleOpportunityResult;", "", "opportunity", "Lcom/wispr/flowapp/sentry/BubbleOpportunity;", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/flowapp/sentry/BubbleVisibilityOutcome;", "reason", "Lcom/wispr/flowapp/sentry/BubbleMissReason;", "renderConfirmed", "", "elapsedMs", "", "deadlineOverrunMs", "attachFailure", "Lcom/wispr/flowapp/sentry/BubbleAttachFailureKind;", "<init>", "(Lcom/wispr/flowapp/sentry/BubbleOpportunity;Lcom/wispr/flowapp/sentry/BubbleVisibilityOutcome;Lcom/wispr/flowapp/sentry/BubbleMissReason;ZJLjava/lang/Long;Lcom/wispr/flowapp/sentry/BubbleAttachFailureKind;)V", "getOpportunity", "()Lcom/wispr/flowapp/sentry/BubbleOpportunity;", "getOutcome", "()Lcom/wispr/flowapp/sentry/BubbleVisibilityOutcome;", "getReason", "()Lcom/wispr/flowapp/sentry/BubbleMissReason;", "getRenderConfirmed", "()Z", "getElapsedMs", "()J", "getDeadlineOverrunMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAttachFailure", "()Lcom/wispr/flowapp/sentry/BubbleAttachFailureKind;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/wispr/flowapp/sentry/BubbleOpportunity;Lcom/wispr/flowapp/sentry/BubbleVisibilityOutcome;Lcom/wispr/flowapp/sentry/BubbleMissReason;ZJLjava/lang/Long;Lcom/wispr/flowapp/sentry/BubbleAttachFailureKind;)Lcom/wispr/flowapp/sentry/BubbleOpportunityResult;", "equals", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BubbleOpportunityResult {
    public static final int $stable = 0;
    private final BubbleAttachFailureKind attachFailure;
    private final Long deadlineOverrunMs;
    private final long elapsedMs;
    private final BubbleOpportunity opportunity;
    private final BubbleVisibilityOutcome outcome;
    private final BubbleMissReason reason;
    private final boolean renderConfirmed;

    public BubbleOpportunityResult(BubbleOpportunity bubbleOpportunity, BubbleVisibilityOutcome bubbleVisibilityOutcome, BubbleMissReason bubbleMissReason, boolean z, long j, Long l, BubbleAttachFailureKind bubbleAttachFailureKind) {
        bubbleOpportunity.getClass();
        bubbleVisibilityOutcome.getClass();
        bubbleMissReason.getClass();
        this.opportunity = bubbleOpportunity;
        this.outcome = bubbleVisibilityOutcome;
        this.reason = bubbleMissReason;
        this.renderConfirmed = z;
        this.elapsedMs = j;
        this.deadlineOverrunMs = l;
        this.attachFailure = bubbleAttachFailureKind;
    }

    public static /* synthetic */ BubbleOpportunityResult copy$default(BubbleOpportunityResult bubbleOpportunityResult, BubbleOpportunity bubbleOpportunity, BubbleVisibilityOutcome bubbleVisibilityOutcome, BubbleMissReason bubbleMissReason, boolean z, long j, Long l, BubbleAttachFailureKind bubbleAttachFailureKind, int i, Object obj) {
        if ((i & 1) != 0) {
            bubbleOpportunity = bubbleOpportunityResult.opportunity;
        }
        if ((i & 2) != 0) {
            bubbleVisibilityOutcome = bubbleOpportunityResult.outcome;
        }
        if ((i & 4) != 0) {
            bubbleMissReason = bubbleOpportunityResult.reason;
        }
        if ((i & 8) != 0) {
            z = bubbleOpportunityResult.renderConfirmed;
        }
        if ((i & 16) != 0) {
            j = bubbleOpportunityResult.elapsedMs;
        }
        if ((i & 32) != 0) {
            l = bubbleOpportunityResult.deadlineOverrunMs;
        }
        if ((i & 64) != 0) {
            bubbleAttachFailureKind = bubbleOpportunityResult.attachFailure;
        }
        long j2 = j;
        BubbleMissReason bubbleMissReason2 = bubbleMissReason;
        boolean z2 = z;
        return bubbleOpportunityResult.copy(bubbleOpportunity, bubbleVisibilityOutcome, bubbleMissReason2, z2, j2, l, bubbleAttachFailureKind);
    }

    /* renamed from: component1, reason: from getter */
    public final BubbleOpportunity getOpportunity() {
        return this.opportunity;
    }

    /* renamed from: component2, reason: from getter */
    public final BubbleVisibilityOutcome getOutcome() {
        return this.outcome;
    }

    /* renamed from: component3, reason: from getter */
    public final BubbleMissReason getReason() {
        return this.reason;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRenderConfirmed() {
        return this.renderConfirmed;
    }

    /* renamed from: component5, reason: from getter */
    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getDeadlineOverrunMs() {
        return this.deadlineOverrunMs;
    }

    /* renamed from: component7, reason: from getter */
    public final BubbleAttachFailureKind getAttachFailure() {
        return this.attachFailure;
    }

    public final BubbleOpportunityResult copy(BubbleOpportunity opportunity, BubbleVisibilityOutcome outcome, BubbleMissReason reason, boolean renderConfirmed, long elapsedMs, Long deadlineOverrunMs, BubbleAttachFailureKind attachFailure) {
        opportunity.getClass();
        outcome.getClass();
        reason.getClass();
        return new BubbleOpportunityResult(opportunity, outcome, reason, renderConfirmed, elapsedMs, deadlineOverrunMs, attachFailure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleOpportunityResult)) {
            return false;
        }
        BubbleOpportunityResult bubbleOpportunityResult = (BubbleOpportunityResult) other;
        return Intrinsics.m14858c(this.opportunity, bubbleOpportunityResult.opportunity) && this.outcome == bubbleOpportunityResult.outcome && this.reason == bubbleOpportunityResult.reason && this.renderConfirmed == bubbleOpportunityResult.renderConfirmed && this.elapsedMs == bubbleOpportunityResult.elapsedMs && Intrinsics.m14858c(this.deadlineOverrunMs, bubbleOpportunityResult.deadlineOverrunMs) && this.attachFailure == bubbleOpportunityResult.attachFailure;
    }

    public final BubbleAttachFailureKind getAttachFailure() {
        return this.attachFailure;
    }

    public final Long getDeadlineOverrunMs() {
        return this.deadlineOverrunMs;
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final BubbleOpportunity getOpportunity() {
        return this.opportunity;
    }

    public final BubbleVisibilityOutcome getOutcome() {
        return this.outcome;
    }

    public final BubbleMissReason getReason() {
        return this.reason;
    }

    public final boolean getRenderConfirmed() {
        return this.renderConfirmed;
    }

    public int hashCode() {
        int m19170b = sx2.m19170b(xp5.m20973e((this.reason.hashCode() + ((this.outcome.hashCode() + (this.opportunity.hashCode() * 31)) * 31)) * 31, 31, this.renderConfirmed), 31, this.elapsedMs);
        Long l = this.deadlineOverrunMs;
        int hashCode = (m19170b + (l == null ? 0 : l.hashCode())) * 31;
        BubbleAttachFailureKind bubbleAttachFailureKind = this.attachFailure;
        return hashCode + (bubbleAttachFailureKind != null ? bubbleAttachFailureKind.hashCode() : 0);
    }

    public String toString() {
        return "BubbleOpportunityResult(opportunity=" + this.opportunity + ", outcome=" + this.outcome + ", reason=" + this.reason + ", renderConfirmed=" + this.renderConfirmed + ", elapsedMs=" + this.elapsedMs + ", deadlineOverrunMs=" + this.deadlineOverrunMs + ", attachFailure=" + this.attachFailure + ")";
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleSurfaceClassifier.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleSurfaceClassifier;", "", "<init>", "()V", "classify", "", "packageName", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleSurfaceClassifier {
    public static final int $stable = 0;
    public static final BubbleSurfaceClassifier INSTANCE = new BubbleSurfaceClassifier();

    private BubbleSurfaceClassifier() {
    }

    public final String classify(String packageName) {
        return (packageName == null || StringsKt.m15169N(packageName)) ? "standard" : packageName.equals("com.android.systemui") ? "system_ui" : StringsKt.m15161F(packageName, "launcher", false) ? "launcher" : (C3328d.m15206m(packageName, ".settings", false) || packageName.equals("com.android.settings") || StringsKt.m15161F(packageName, "dialer", false) || StringsKt.m15161F(packageName, "contacts", false)) ? "system_ui" : "standard";
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityDailyArm.java =====
package com.wispr.flowapp.sentry;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011J\u0006\u0010\u0012\u001a\u00020\fR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleVisibilityDailyArm;", "", "<init>", "()V", "value", "", "variantBps", "getVariantBps", "()I", "evaluatedLoadCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "refresh", "", "isLoaded", "", "loadCount", "resolveBps", "Lkotlin/Function0;", "revert", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityDailyArm {
    public static final int $stable = 0;
    public static final BubbleVisibilityDailyArm INSTANCE = new BubbleVisibilityDailyArm();
    private static final AtomicInteger evaluatedLoadCount = new AtomicInteger(0);
    private static volatile int variantBps;

    private BubbleVisibilityDailyArm() {
    }

    public final int getVariantBps() {
        return variantBps;
    }

    public final void refresh(boolean isLoaded, int loadCount, Function0<Integer> resolveBps) {
        resolveBps.getClass();
        if (!isLoaded) {
            revert();
            return;
        }
        AtomicInteger atomicInteger = evaluatedLoadCount;
        int i = atomicInteger.get();
        if (loadCount != i && atomicInteger.compareAndSet(i, loadCount)) {
            variantBps = ((Number) resolveBps.invoke()).intValue();
        }
    }

    public final void revert() {
        variantBps = 0;
        evaluatedLoadCount.set(0);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityDailyMetrics.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.wispr.p010ui.bubble.SnoozeConstants;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.FlowLoggerKt;
import io.sentry.AbstractC3159y3;
import io.sentry.C2599a4;
import io.sentry.C2810b4;
import io.sentry.SentryLogLevel;
import io.sentry.logger.C2957g;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import p000.db0;
import p000.ny4;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J&\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J&\u0010\u001a\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J.\u0010\u001d\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016JB\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016JB\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J2\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J:\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J8\u0010&\u001a\u00020\f*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J3\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00052\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 0-H\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082T¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\n 2*\u0004\u0018\u00010101X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b5\u0012\b\b6\u0012\u0004\b\u0003\u0010\u0002¨\u00064"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleVisibilityDailyMetrics;", "", "<init>", "()V", "MSG_DEVICE", "", "MSG_BY_APP", "MSG_DOWNTIME", "MSG_LIVENESS", "stormCap", "Lcom/wispr/flowapp/sentry/TelemetryStormCap;", "emitDevice", "", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "Lcom/wispr/flowapp/sentry/SessionInfo;", "snapshot", "Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;", "device", "Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "day", "emittedVia", "sampleRateBps", "", "emitByApp", "row", "Lcom/wispr/flowapp/sentry/BubbleAppRow;", "emitDowntime", "record", "Lcom/wispr/flowapp/sentry/DowntimeRecord;", "emitLivenessSession", "Lcom/wispr/flowapp/sentry/LivenessSessionRecord;", "buildDeviceAttributes", "", "buildByAppAttributes", "deviceManufacturer", "androidVersion", "buildDowntimeAttributes", "buildLivenessSessionAttributes", "putIdentityAndSampling", "", "safeEmit", "level", "Lio/sentry/SentryLogLevel;", "message", "attrs", "Lkotlin/Function0;", "DAY_MS", "", "DAY_FORMAT", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "TAG", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityDailyMetrics {
    public static final int $stable = 0;
    private static final long DAY_MS = 86400000;
    private static final String MSG_BY_APP = "bubble_visibility_daily_by_app";
    private static final String MSG_DEVICE = "bubble_visibility_daily";
    private static final String MSG_DOWNTIME = "app_downtime";
    private static final String MSG_LIVENESS = "app_liveness_session";
    private static final String TAG = "BubbleVisibilityDailyMetrics";
    public static final BubbleVisibilityDailyMetrics INSTANCE = new BubbleVisibilityDailyMetrics();
    private static final TelemetryStormCap stormCap = new TelemetryStormCap(60000, SnoozeConstants.EXIT_DURATION_MS, null, 4, null);
    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE.withZone(ZoneOffset.UTC);

    private BubbleVisibilityDailyMetrics() {
    }

    private final String androidVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    private final void putIdentityAndSampling(Map<String, String> map, SessionInfo sessionInfo, String str, String str2, int i) {
        String anonymizedUserId = sessionInfo.getAnonymizedUserId();
        if (anonymizedUserId != null) {
            map.put("user_id", anonymizedUserId);
        }
        SentryStandardTagsKt.putSharedIdentityTags(map, str, str2, sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
        map.put("sample_variant", BubbleVisibilityDailySampling.INSTANCE.bpsToVariant(i));
        map.put("sample_rate_bps", String.valueOf(i));
    }

    private final void safeEmit(SentryLogLevel level, String message, Function0<? extends Map<String, String>> attrs) {
        try {
            if (stormCap.admit()) {
                Map map = (Map) attrs.invoke();
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(C2599a4.m13031a((String) entry.getKey(), (String) entry.getValue()));
                }
                C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
                AbstractC3159y3.m13850k().mo13625e(level, C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), message, new Object[0]);
            }
        } catch (Exception e) {
            FlowLoggerKt.loge(TAG, sx2.m19184p("daily rollup emit failed (", message, "): ", e.getMessage()), (Throwable) e);
        }
    }

    public final Map<String, String> buildByAppAttributes(SessionInfo session, BubbleAppRow row, String day, String deviceManufacturer, String androidVersion, int sampleRateBps) {
        session.getClass();
        row.getClass();
        day.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        INSTANCE.putIdentityAndSampling(mapBuilder, session, deviceManufacturer, androidVersion, sampleRateBps);
        mapBuilder.put("day", day);
        mapBuilder.put("package_name", row.getPackageName());
        mapBuilder.put("surface_class", row.getSurfaceClass());
        mapBuilder.put("focus_eligible", String.valueOf(row.getFocusEligible()));
        mapBuilder.put("bubble_shown", String.valueOf(row.getBubbleShown()));
        if (row.getRenderP50Ms() >= 0) {
            mapBuilder.put("bubble_shown_p50_ms", String.valueOf(row.getRenderP50Ms()));
        }
        if (row.getRenderP95Ms() >= 0) {
            mapBuilder.put("bubble_shown_p95_ms", String.valueOf(row.getRenderP95Ms()));
        }
        mapBuilder.put("focus_suppressed", String.valueOf(row.getFocusSuppressed()));
        for (Map.Entry<BubbleFailBucket, Long> entry : row.getFails().entrySet()) {
            mapBuilder.put(entry.getKey().getKey(), String.valueOf(entry.getValue().longValue()));
        }
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildDeviceAttributes(SessionInfo session, DeviceStateSnapshot snapshot, BubbleDeviceCounters device, String day, String emittedVia, int sampleRateBps) {
        session.getClass();
        snapshot.getClass();
        device.getClass();
        day.getClass();
        emittedVia.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        INSTANCE.putIdentityAndSampling(mapBuilder, session, snapshot.getDeviceManufacturer(), String.valueOf(snapshot.getAndroidSdkInt()), sampleRateBps);
        mapBuilder.put("day", day);
        mapBuilder.put("emitted_via", emittedVia);
        mapBuilder.put("model", snapshot.getModel());
        mapBuilder.put("oem_skin_version", snapshot.getOemSkinVersion());
        mapBuilder.put("ime_package", snapshot.getImePackage());
        mapBuilder.put("overlay_permission_granted", String.valueOf(snapshot.getOverlayPermissionGranted()));
        mapBuilder.put("overlay_op_allowed", String.valueOf(snapshot.getOverlayOpAllowed()));
        mapBuilder.put("battery_optimisation_exempt", String.valueOf(snapshot.getBatteryOptimisationExempt()));
        mapBuilder.put("is_power_save_mode", String.valueOf(snapshot.isPowerSaveMode()));
        mapBuilder.put("is_doze", String.valueOf(snapshot.isDoze()));
        mapBuilder.put("accessibility_enabled", String.valueOf(snapshot.getAccessibilityEnabled()));
        long msServiceUnbound = device.getMsServiceUnbound() + device.getMsServiceBound();
        boolean z = msServiceUnbound > 86400000;
        long msServiceBound = (!z || msServiceUnbound <= 0) ? device.getMsServiceBound() : (device.getMsServiceBound() * 86400000) / msServiceUnbound;
        long msServiceUnbound2 = (!z || msServiceUnbound <= 0) ? device.getMsServiceUnbound() : (device.getMsServiceUnbound() * 86400000) / msServiceUnbound;
        mapBuilder.put("ms_service_bound", String.valueOf(msServiceBound));
        mapBuilder.put("ms_service_unbound", String.valueOf(msServiceUnbound2));
        mapBuilder.put("service_ms_clamped", String.valueOf(z));
        long msGhost = device.getMsGhost();
        long msServiceUnbound3 = device.getMsServiceUnbound();
        long m17296h = ny4.m17296h(msGhost, 0L, msServiceUnbound3 < 0 ? 0L : msServiceUnbound3);
        if (z && msServiceUnbound > 0) {
            m17296h = (m17296h * 86400000) / msServiceUnbound;
        }
        mapBuilder.put("ms_ghost", String.valueOf(m17296h));
        mapBuilder.put("ghost_episodes", String.valueOf(device.getGhostEpisodes()));
        mapBuilder.put("focus_suppressed", String.valueOf(device.getFocusSuppressed()));
        mapBuilder.put("focus_eligible_total", String.valueOf(device.getFocusEligibleTotal()));
        mapBuilder.put("pending_days_dropped", String.valueOf(device.getPendingDaysDropped()));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildDowntimeAttributes(SessionInfo session, DeviceStateSnapshot snapshot, DowntimeRecord record, int sampleRateBps) {
        session.getClass();
        snapshot.getClass();
        record.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        INSTANCE.putIdentityAndSampling(mapBuilder, session, snapshot.getDeviceManufacturer(), String.valueOf(snapshot.getAndroidSdkInt()), sampleRateBps);
        String format = DAY_FORMAT.format(Instant.ofEpochMilli(record.getRecoveredAtWallclock()));
        format.getClass();
        mapBuilder.put("day", format);
        mapBuilder.put("downtime_ms", String.valueOf(record.getDowntimeMs()));
        mapBuilder.put("exit_wallclock", String.valueOf(record.getExitWallclock()));
        mapBuilder.put("recovered_at_wallclock", String.valueOf(record.getRecoveredAtWallclock()));
        mapBuilder.put("was_reboot", String.valueOf(record.getWasReboot()));
        mapBuilder.put("shutdown_kind", record.getShutdownKind().getKey());
        mapBuilder.put("exit_reason", record.getExitReason());
        mapBuilder.put("last_state_before_gap", record.getLastStateBeforeGap().getKey());
        mapBuilder.put("is_doze", String.valueOf(snapshot.isDoze()));
        mapBuilder.put("is_power_save_mode", String.valueOf(snapshot.isPowerSaveMode()));
        mapBuilder.put("battery_optimisation_exempt", String.valueOf(snapshot.getBatteryOptimisationExempt()));
        mapBuilder.put("overlay_permission_granted", String.valueOf(snapshot.getOverlayPermissionGranted()));
        mapBuilder.put("overlay_op_allowed", String.valueOf(snapshot.getOverlayOpAllowed()));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildLivenessSessionAttributes(SessionInfo session, DeviceStateSnapshot snapshot, LivenessSessionRecord record, String day, int sampleRateBps) {
        session.getClass();
        snapshot.getClass();
        record.getClass();
        day.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        INSTANCE.putIdentityAndSampling(mapBuilder, session, snapshot.getDeviceManufacturer(), String.valueOf(snapshot.getAndroidSdkInt()), sampleRateBps);
        mapBuilder.put("day", day);
        mapBuilder.put("emitted_via", record.getEmittedVia());
        mapBuilder.put("session_start_wallclock", String.valueOf(record.getSessionStartWallclock()));
        mapBuilder.put("last_alive_wallclock", String.valueOf(record.getLastAliveWallclock()));
        mapBuilder.put("recovered_at_wallclock", String.valueOf(record.getRecoveredAtWallclock()));
        mapBuilder.put("alive_observed_ms", String.valueOf(record.getAliveObservedMs()));
        mapBuilder.put("unobserved_ms", String.valueOf(record.getUnobservedMs()));
        mapBuilder.put("downtime_ms", String.valueOf(record.getDowntimeMs()));
        mapBuilder.put("ended_reason", record.getEndedReason());
        mapBuilder.put("heartbeat_interval_ms", String.valueOf(record.getHeartbeatIntervalMs()));
        mapBuilder.put("is_clock_anomaly", String.valueOf(record.isClockAnomaly()));
        mapBuilder.put("last_state_before_gap", record.getLastStateBeforeGap());
        mapBuilder.put("is_doze_at_recovery", String.valueOf(record.isDozeAtRecovery()));
        mapBuilder.put("is_power_save_mode_at_recovery", String.valueOf(record.isPowerSaveAtRecovery()));
        mapBuilder.put("battery_optimisation_exempt_at_recovery", String.valueOf(record.getBatteryOptExemptAtRecovery()));
        return mapBuilder.m14824b();
    }

    public final void emitByApp(SessionInfo session, BubbleAppRow row, String day, int sampleRateBps) {
        session.getClass();
        row.getClass();
        day.getClass();
        SentryLogLevel sentryLogLevel = SentryLogLevel.INFO;
        try {
            if (stormCap.admit()) {
                BubbleVisibilityDailyMetrics bubbleVisibilityDailyMetrics = INSTANCE;
                String str = Build.MANUFACTURER;
                str.getClass();
                Map<String, String> buildByAppAttributes = bubbleVisibilityDailyMetrics.buildByAppAttributes(session, row, day, str, bubbleVisibilityDailyMetrics.androidVersion(), sampleRateBps);
                ArrayList arrayList = new ArrayList(buildByAppAttributes.size());
                for (Map.Entry<String, String> entry : buildByAppAttributes.entrySet()) {
                    arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
                }
                C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
                AbstractC3159y3.m13850k().mo13625e(sentryLogLevel, C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), MSG_BY_APP, new Object[0]);
            }
        } catch (Exception e) {
            db0.m9174x("daily rollup emit failed (bubble_visibility_daily_by_app): ", e.getMessage(), TAG, e);
        }
    }

    public final void emitDevice(SessionInfo session, DeviceStateSnapshot snapshot, BubbleDeviceCounters device, String day, String emittedVia, int sampleRateBps) {
        session.getClass();
        snapshot.getClass();
        device.getClass();
        day.getClass();
        emittedVia.getClass();
        SentryLogLevel sentryLogLevel = SentryLogLevel.INFO;
        try {
            if (stormCap.admit()) {
                Map<String, String> buildDeviceAttributes = INSTANCE.buildDeviceAttributes(session, snapshot, device, day, emittedVia, sampleRateBps);
                ArrayList arrayList = new ArrayList(buildDeviceAttributes.size());
                for (Map.Entry<String, String> entry : buildDeviceAttributes.entrySet()) {
                    arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
                }
                C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
                AbstractC3159y3.m13850k().mo13625e(sentryLogLevel, C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), MSG_DEVICE, new Object[0]);
            }
        } catch (Exception e) {
            db0.m9174x("daily rollup emit failed (bubble_visibility_daily): ", e.getMessage(), TAG, e);
        }
    }

    public final void emitDowntime(SessionInfo session, DeviceStateSnapshot snapshot, DowntimeRecord record, int sampleRateBps) {
        session.getClass();
        snapshot.getClass();
        record.getClass();
        SentryLogLevel sentryLogLevel = SentryLogLevel.WARN;
        try {
            if (stormCap.admit()) {
                Map<String, String> buildDowntimeAttributes = INSTANCE.buildDowntimeAttributes(session, snapshot, record, sampleRateBps);
                ArrayList arrayList = new ArrayList(buildDowntimeAttributes.size());
                for (Map.Entry<String, String> entry : buildDowntimeAttributes.entrySet()) {
                    arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
                }
                C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
                AbstractC3159y3.m13850k().mo13625e(sentryLogLevel, C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), MSG_DOWNTIME, new Object[0]);
            }
        } catch (Exception e) {
            db0.m9174x("daily rollup emit failed (app_downtime): ", e.getMessage(), TAG, e);
        }
    }

    public final void emitLivenessSession(SessionInfo session, DeviceStateSnapshot snapshot, LivenessSessionRecord record, String day, int sampleRateBps) {
        session.getClass();
        snapshot.getClass();
        record.getClass();
        day.getClass();
        SentryLogLevel sentryLogLevel = SentryLogLevel.INFO;
        try {
            if (stormCap.admit()) {
                Map<String, String> buildLivenessSessionAttributes = INSTANCE.buildLivenessSessionAttributes(session, snapshot, record, day, sampleRateBps);
                ArrayList arrayList = new ArrayList(buildLivenessSessionAttributes.size());
                for (Map.Entry<String, String> entry : buildLivenessSessionAttributes.entrySet()) {
                    arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
                }
                C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
                AbstractC3159y3.m13850k().mo13625e(sentryLogLevel, C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), MSG_LIVENESS, new Object[0]);
            }
        } catch (Exception e) {
            db0.m9174x("daily rollup emit failed (app_liveness_session): ", e.getMessage(), TAG, e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityDailySampling.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.workos.WorkOsSessionDelegate;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.text.Charsets;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleVisibilityDailySampling;", "", "<init>", "()V", "VARIANT_OFF", "", "VARIANT_SAMPLE_1", "VARIANT_SAMPLE_10", "VARIANT_SAMPLE_50", "VARIANT_FULL", "SALT", "BPS_DENOMINATOR", "", "variantToBps", "variant", "bpsToVariant", "bps", "bucketOf", "userId", "shouldEmit", "", "variantBps", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityDailySampling {
    public static final int $stable = 0;
    private static final int BPS_DENOMINATOR = 10000;
    public static final BubbleVisibilityDailySampling INSTANCE = new BubbleVisibilityDailySampling();
    private static final String SALT = "bubble_visibility_daily_v1";
    public static final String VARIANT_FULL = "full";
    public static final String VARIANT_OFF = "off";
    public static final String VARIANT_SAMPLE_1 = "sample_1";
    public static final String VARIANT_SAMPLE_10 = "sample_10";
    public static final String VARIANT_SAMPLE_50 = "sample_50";

    private BubbleVisibilityDailySampling() {
    }

    public final String bpsToVariant(int bps) {
        return bps != 100 ? bps != 1000 ? bps != 5000 ? bps != 10000 ? "off" : VARIANT_FULL : VARIANT_SAMPLE_50 : VARIANT_SAMPLE_10 : VARIANT_SAMPLE_1;
    }

    public final int bucketOf(String userId) {
        userId.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = xp5.m20980l(userId, ":bubble_visibility_daily_v1").getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] digest = messageDigest.digest(bytes);
        long j = 0;
        for (int i = 0; i < 8; i++) {
            j = (j << 8) | (digest[i] & 255);
        }
        return (int) ((Long.MAX_VALUE & j) % 10000);
    }

    public final boolean shouldEmit(String userId, int variantBps) {
        userId.getClass();
        return variantBps > 0 && bucketOf(userId) < variantBps;
    }

    public final int variantToBps(String variant) {
        if (variant == null) {
            return 0;
        }
        switch (variant.hashCode()) {
            case 3154575:
                return variant.equals(VARIANT_FULL) ? 10000 : 0;
            case 1113005268:
                if (variant.equals(VARIANT_SAMPLE_10)) {
                    return WorkOsSessionDelegate.f12623z;
                }
                return 0;
            case 1113005392:
                return !variant.equals(VARIANT_SAMPLE_50) ? 0 : 5000;
            case 1975566044:
                return !variant.equals(VARIANT_SAMPLE_1) ? 0 : 100;
            default:
                return 0;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityDailyStore.java =====
package com.wispr.flowapp.sentry;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.C3916yp;
import p000.b10;
import p000.ny4;
import p000.o60;
import p000.ok0;
import p000.qm1;
import p000.rp2;
import p000.um3;
import p000.yp2;

@Metadata(m14735d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0010&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u0018\u0010\u0019\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0005J'\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0'J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u000e\u0010*\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%J\u001c\u0010+\u001a\u00020\u0012*\u00020\u00122\u0006\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0006\u0010,\u001a\u00020\u0016J\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0'J\u0006\u0010.\u001a\u00020#J\u0006\u0010/\u001a\u00020#J\r\u00100\u001a\u0004\u0018\u00010#¢\u0006\u0002\u00101J\u001a\u00102\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J(\u00103\u001a\b\u0012\u0004\u0012\u00020\u0005042\u0018\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0706H\u0002J\f\u00108\u001a\b\u0012\u0004\u0012\u00020906J\u0016\u0010:\u001a\u00020;H\u0007b\f\b<\u0012\b\b=\u0012\u0004\b\u0003\u0010\u0004J\u0006\u0010>\u001a\u00020?J\u0006\u0010@\u001a\u00020%J\u0018\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020%J\u0006\u0010C\u001a\u00020\u0005J\u0018\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u000bH\u0002J\u000e\u0010H\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u0005J\u0014\u0010J\u001a\u000209*\u00020\u000b2\u0006\u0010F\u001a\u00020\u0005H\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00120\u00120\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u001cX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\bQ\u0012\b\bR\u0012\u0004\b\u0003\u0010\u0002¨\u0006P"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleVisibilityDailyStore;", "", "<init>", "()V", "value", "", "dayUtc", "getDayUtc", "()Ljava/lang/String;", "apps", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/wispr/flowapp/sentry/BubbleAppCounters;", "resetLock", "boundIntegral", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/flowapp/sentry/BoundIntegral;", "kotlin.jvm.PlatformType", "ghostIntegral", "Lcom/wispr/flowapp/sentry/GhostIntegral;", "focusSuppressed", "Ljava/util/concurrent/atomic/AtomicLong;", "onOpportunityOpened", "", "packageName", "surfaceClass", "onFocusSuppressed", "onShown", "renderMs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "onFailure", "bucket", "Lcom/wispr/flowapp/sentry/BubbleFailBucket;", "sampleServiceBound", "nowBound", "", "nowElapsedMs", "", "boundDurations", "Lkotlin/Pair;", "sampleGhost", "nowGhost", "foldGhost", "advance", "onGhostEpisodeConfirmed", "ghostCounters", "lastGhostState", "lastBoundState", "lastBoundStateOrNull", "()Ljava/lang/Boolean;", "countersFor", "keptAppKeys", "", "entries", "", "", "snapshotByApp", "Lcom/wispr/flowapp/sentry/BubbleAppRow;", "snapshotDevice", "Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "Landroidx/annotation/VisibleForTesting;", "otherwise", "snapshotDaily", "Lcom/wispr/flowapp/sentry/DailySnapshot;", "totalFocusEligible", "resetForNewDay", "day", "serialize", "appCountersToJson", "Lorg/json/JSONObject;", "pkg", "c", "restore", "json", "toRow", "TOP_N", "TOP_FAILING", "UNKNOWN_PKG", "OTHER_PKG", "SURFACE_OTHER", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityDailyStore {
    public static final int $stable = 0;
    private static final String OTHER_PKG = "other";
    private static final String SURFACE_OTHER = "other";
    private static final int TOP_FAILING = 20;
    private static final int TOP_N = 10;
    private static final String UNKNOWN_PKG = "unknown";
    public static final BubbleVisibilityDailyStore INSTANCE = new BubbleVisibilityDailyStore();
    private static volatile String dayUtc = "";
    private static final ConcurrentHashMap<String, BubbleAppCounters> apps = new ConcurrentHashMap<>();
    private static final Object resetLock = new Object();
    private static final AtomicReference<BoundIntegral> boundIntegral = new AtomicReference<>(new BoundIntegral(false, -1, 0, 0, false, 16, null));
    private static final AtomicReference<GhostIntegral> ghostIntegral = new AtomicReference<>(new GhostIntegral(false, -1, 0, 0));
    private static final AtomicLong focusSuppressed = new AtomicLong(0);

    private BubbleVisibilityDailyStore() {
    }

    private final GhostIntegral advance(GhostIntegral ghostIntegral2, boolean z, long j) {
        if (ghostIntegral2.getAnchorElapsedMs() < 0) {
            return GhostIntegral.copy$default(ghostIntegral2, z, j, 0L, 0L, 12, null);
        }
        long anchorElapsedMs = j - ghostIntegral2.getAnchorElapsedMs();
        if (anchorElapsedMs < 0) {
            anchorElapsedMs = 0;
        }
        return GhostIntegral.copy$default(ghostIntegral2, z, j, ghostIntegral2.getGhostMs() + (ghostIntegral2.getGhost() ? anchorElapsedMs : 0L), 0L, 8, null);
    }

    private final JSONObject appCountersToJson(String pkg, BubbleAppCounters c) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pkg", pkg);
        jSONObject.put("surface", c.getSurfaceClass());
        jSONObject.put("focus", c.getFocusEligible().get());
        jSONObject.put("shown", c.getBubbleShown().get());
        jSONObject.put("suppressed", c.getFocusSuppressed().get());
        for (BubbleFailBucket bubbleFailBucket : BubbleFailBucket.getEntries()) {
            jSONObject.put(bubbleFailBucket.getKey(), ((AtomicLong) C3248c.m14836d(c.getFails(), bubbleFailBucket)).get());
        }
        jSONObject.put("samples", new JSONArray((Collection) c.renderSampleSnapshot()));
        return jSONObject;
    }

    private final BubbleAppCounters countersFor(String packageName, String surfaceClass) {
        ConcurrentHashMap<String, BubbleAppCounters> concurrentHashMap = apps;
        if (packageName == null) {
            packageName = "unknown";
        }
        b10 b10Var = new b10(4);
        b10Var.f7369e = surfaceClass;
        VarHandle.storeStoreFence();
        o60 o60Var = new o60(0);
        o60Var.f33044b = b10Var;
        VarHandle.storeStoreFence();
        BubbleAppCounters computeIfAbsent = concurrentHashMap.computeIfAbsent(packageName, o60Var);
        computeIfAbsent.getClass();
        return computeIfAbsent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BubbleAppCounters countersFor$lambda$0(String str, String str2) {
        str2.getClass();
        return new BubbleAppCounters(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BubbleAppCounters countersFor$lambda$1(Function1 function1, Object obj) {
        return (BubbleAppCounters) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GhostIntegral foldGhost$lambda$0(long j, GhostIntegral ghostIntegral2) {
        BubbleVisibilityDailyStore bubbleVisibilityDailyStore = INSTANCE;
        ghostIntegral2.getClass();
        return bubbleVisibilityDailyStore.advance(ghostIntegral2, ghostIntegral2.getGhost(), j);
    }

    private final Set<String> keptAppKeys(List<? extends Map.Entry<String, BubbleAppCounters>> entries) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (!Intrinsics.m14858c(((Map.Entry) obj).getKey(), "other")) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = CollectionsKt.m14779j0(CollectionsKt.m14778i0(arrayList, new Comparator() { // from class: com.wispr.flowapp.sentry.BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Long.valueOf(((BubbleAppCounters) ((Map.Entry) t2).getValue()).getFocusEligible().get()).compareTo(Long.valueOf(((BubbleAppCounters) ((Map.Entry) t).getValue()).getFocusEligible().get()));
            }
        }), 10).iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((Map.Entry) it.next()).getKey());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((BubbleAppCounters) ((Map.Entry) obj2).getValue()).failTotal() > 0) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = CollectionsKt.m14779j0(CollectionsKt.m14778i0(arrayList2, new Comparator() { // from class: com.wispr.flowapp.sentry.BubbleVisibilityDailyStore$keptAppKeys$$inlined$sortedByDescending$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Long.valueOf(((BubbleAppCounters) ((Map.Entry) t2).getValue()).failTotal()).compareTo(Long.valueOf(((BubbleAppCounters) ((Map.Entry) t).getValue()).failTotal()));
            }
        }), 20).iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((Map.Entry) it2.next()).getKey());
        }
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GhostIntegral onGhostEpisodeConfirmed$lambda$0(GhostIntegral ghostIntegral2) {
        ghostIntegral2.getClass();
        return GhostIntegral.copy$default(ghostIntegral2, false, 0L, 0L, ghostIntegral2.getEpisodes() + 1, 7, null);
    }

    public static /* synthetic */ void resetForNewDay$default(BubbleVisibilityDailyStore bubbleVisibilityDailyStore, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = -1;
        }
        bubbleVisibilityDailyStore.resetForNewDay(str, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GhostIntegral restore$lambda$0(JSONObject jSONObject, GhostIntegral ghostIntegral2) {
        ghostIntegral2.getClass();
        return GhostIntegral.copy$default(ghostIntegral2, ghostIntegral2.getAnchorElapsedMs() >= 0 ? ghostIntegral2.getGhost() : jSONObject.optBoolean("last_ghost", false), 0L, jSONObject.optLong("ms_ghost", 0L) + ghostIntegral2.getGhostMs(), jSONObject.optLong("ghost_episodes", 0L) + ghostIntegral2.getEpisodes(), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GhostIntegral sampleGhost$lambda$0(boolean z, long j, GhostIntegral ghostIntegral2) {
        BubbleVisibilityDailyStore bubbleVisibilityDailyStore = INSTANCE;
        ghostIntegral2.getClass();
        return bubbleVisibilityDailyStore.advance(ghostIntegral2, z, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BoundIntegral sampleServiceBound$lambda$0(boolean z, long j, BoundIntegral boundIntegral2) {
        if (boundIntegral2.getAnchorElapsedMs() < 0) {
            return BoundIntegral.copy$default(boundIntegral2, z, j, 0L, 0L, true, 12, null);
        }
        long anchorElapsedMs = j - boundIntegral2.getAnchorElapsedMs();
        if (anchorElapsedMs < 0) {
            anchorElapsedMs = 0;
        }
        return new BoundIntegral(z, j, boundIntegral2.getBoundMs() + (boundIntegral2.getBound() ? anchorElapsedMs : 0L), boundIntegral2.getUnboundMs() + (boundIntegral2.getBound() ? 0L : anchorElapsedMs), true);
    }

    private final BubbleAppRow toRow(BubbleAppCounters bubbleAppCounters, String str) {
        Pair<Integer, Integer> renderPercentiles = bubbleAppCounters.renderPercentiles();
        int intValue = ((Number) renderPercentiles.f27293d).intValue();
        int intValue2 = ((Number) renderPercentiles.f27294e).intValue();
        String surfaceClass = bubbleAppCounters.getSurfaceClass();
        long j = bubbleAppCounters.getFocusEligible().get();
        long j2 = bubbleAppCounters.getBubbleShown().get();
        qm1 entries = BubbleFailBucket.getEntries();
        int m19855a = um3.m19855a(ok0.m17613p(entries, 10));
        if (m19855a < 16) {
            m19855a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
        for (Object obj : entries) {
            linkedHashMap.put(obj, Long.valueOf(((AtomicLong) C3248c.m14836d(bubbleAppCounters.getFails(), (BubbleFailBucket) obj)).get()));
        }
        return new BubbleAppRow(str, surfaceClass, j, j2, intValue, intValue2, linkedHashMap, bubbleAppCounters.getFocusSuppressed().get());
    }

    public final Pair<Long, Long> boundDurations() {
        BoundIntegral boundIntegral2 = boundIntegral.get();
        return new Pair<>(Long.valueOf(boundIntegral2.getBoundMs()), Long.valueOf(boundIntegral2.getUnboundMs()));
    }

    public final void foldGhost(long nowElapsedMs) {
        AtomicReference<GhostIntegral> atomicReference = ghostIntegral;
        C1862e c1862e = new C1862e();
        c1862e.f13798a = nowElapsedMs;
        VarHandle.storeStoreFence();
        atomicReference.updateAndGet(c1862e);
    }

    public final String getDayUtc() {
        return dayUtc;
    }

    public final Pair<Long, Long> ghostCounters() {
        GhostIntegral ghostIntegral2 = ghostIntegral.get();
        return new Pair<>(Long.valueOf(ghostIntegral2.getGhostMs()), Long.valueOf(ghostIntegral2.getEpisodes()));
    }

    public final boolean lastBoundState() {
        return boundIntegral.get().getBound();
    }

    public final Boolean lastBoundStateOrNull() {
        BoundIntegral boundIntegral2 = boundIntegral.get();
        if (boundIntegral2.getObserved()) {
            return Boolean.valueOf(boundIntegral2.getBound());
        }
        return null;
    }

    public final boolean lastGhostState() {
        return ghostIntegral.get().getGhost();
    }

    public final void onFailure(String packageName, String surfaceClass, BubbleFailBucket bucket) {
        surfaceClass.getClass();
        bucket.getClass();
        ((AtomicLong) C3248c.m14836d(countersFor(packageName, surfaceClass).getFails(), bucket)).incrementAndGet();
    }

    public final void onFocusSuppressed(String packageName, String surfaceClass) {
        surfaceClass.getClass();
        focusSuppressed.incrementAndGet();
        countersFor(packageName, surfaceClass).getFocusSuppressed().incrementAndGet();
    }

    public final void onGhostEpisodeConfirmed() {
        ghostIntegral.updateAndGet(new C1859b());
    }

    public final void onOpportunityOpened(String packageName, String surfaceClass) {
        surfaceClass.getClass();
        countersFor(packageName, surfaceClass).getFocusEligible().incrementAndGet();
    }

    public final void onShown(String packageName, String surfaceClass, Integer renderMs) {
        surfaceClass.getClass();
        BubbleAppCounters countersFor = countersFor(packageName, surfaceClass);
        countersFor.getBubbleShown().incrementAndGet();
        if (renderMs != null) {
            countersFor.recordRender(renderMs.intValue());
        }
    }

    public final void resetForNewDay(String day, long nowElapsedMs) {
        day.getClass();
        synchronized (resetLock) {
            dayUtc = day;
            apps.clear();
            focusSuppressed.set(0L);
            AtomicReference<BoundIntegral> atomicReference = boundIntegral;
            BoundIntegral boundIntegral2 = atomicReference.get();
            atomicReference.set(new BoundIntegral(boundIntegral2.getBound(), nowElapsedMs, 0L, 0L, boundIntegral2.getObserved()));
            AtomicReference<GhostIntegral> atomicReference2 = ghostIntegral;
            atomicReference2.set(new GhostIntegral(atomicReference2.get().getGhost(), nowElapsedMs, 0L, 0L));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.wispr.flowapp.sentry.BubbleAppCounters, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    public final void restore(String json) {
        long j;
        long j2;
        boolean z;
        ?? m21341v;
        JSONArray jSONArray;
        int i;
        json.getClass();
        JSONObject jSONObject = new JSONObject(json);
        String optString = jSONObject.optString("day", "");
        optString.getClass();
        dayUtc = optString;
        AtomicReference<BoundIntegral> atomicReference = boundIntegral;
        BoundIntegral boundIntegral2 = atomicReference.get();
        boolean bound = boundIntegral2.getObserved() ? boundIntegral2.getBound() : jSONObject.optBoolean("last_bound", false);
        long anchorElapsedMs = boundIntegral2.getAnchorElapsedMs();
        long optLong = jSONObject.optLong("ms_bound", 0L) + boundIntegral2.getBoundMs();
        long optLong2 = jSONObject.optLong("ms_unbound", 0L) + boundIntegral2.getUnboundMs();
        if (boundIntegral2.getObserved() || jSONObject.optBoolean("last_bound_observed", jSONObject.has("last_bound"))) {
            j = anchorElapsedMs;
            j2 = optLong;
            z = true;
        } else {
            j = anchorElapsedMs;
            j2 = optLong;
            z = false;
        }
        atomicReference.set(new BoundIntegral(bound, j, j2, optLong2, z));
        focusSuppressed.addAndGet(jSONObject.optLong("focus_suppressed", 0L));
        AtomicReference<GhostIntegral> atomicReference2 = ghostIntegral;
        C1861d c1861d = new C1861d();
        c1861d.f13797a = jSONObject;
        VarHandle.storeStoreFence();
        atomicReference2.updateAndGet(c1861d);
        JSONArray optJSONArray = jSONObject.optJSONArray("apps");
        if (optJSONArray == null) {
            return;
        }
        int length = optJSONArray.length();
        int i2 = 0;
        while (i2 < length) {
            JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
            String optString2 = jSONObject2.optString("pkg", "unknown");
            JSONArray optJSONArray2 = jSONObject2.optJSONArray("samples");
            if (optJSONArray2 != null) {
                IntRange m17301m = ny4.m17301m(0, optJSONArray2.length());
                m21341v = new ArrayList(ok0.m17613p(m17301m, 10));
                Iterator it = m17301m.iterator();
                while (((yp2) it).f43599i) {
                    m21341v.add(Integer.valueOf(optJSONArray2.getInt(((rp2) it).nextInt())));
                }
            } else {
                int optInt = jSONObject2.optInt("p50", -1);
                Integer valueOf = Integer.valueOf(optInt);
                if (optInt < 0) {
                    valueOf = null;
                }
                int optInt2 = jSONObject2.optInt("p95", -1);
                m21341v = C3916yp.m21341v(new Integer[]{valueOf, optInt2 >= 0 ? Integer.valueOf(optInt2) : null});
            }
            BubbleAppCounters bubbleAppCounters = apps.get(optString2);
            if (bubbleAppCounters == null) {
                String optString3 = jSONObject2.optString("surface", "other");
                optString3.getClass();
                ?? bubbleAppCounters2 = new BubbleAppCounters(optString3);
                jSONArray = optJSONArray;
                i = length;
                bubbleAppCounters2.getFocusEligible().set(jSONObject2.optLong("focus", 0L));
                bubbleAppCounters2.getBubbleShown().set(jSONObject2.optLong("shown", 0L));
                bubbleAppCounters2.getFocusSuppressed().set(jSONObject2.optLong("suppressed", 0L));
                for (BubbleFailBucket bubbleFailBucket : BubbleFailBucket.getEntries()) {
                    ((AtomicLong) C3248c.m14836d(bubbleAppCounters2.getFails(), bubbleFailBucket)).set(jSONObject2.optLong(bubbleFailBucket.getKey(), 0L));
                }
                bubbleAppCounters2.seedRenderSamples(m21341v);
                apps.put(optString2, bubbleAppCounters2);
            } else {
                jSONArray = optJSONArray;
                i = length;
                bubbleAppCounters.getFocusEligible().addAndGet(jSONObject2.optLong("focus", 0L));
                bubbleAppCounters.getBubbleShown().addAndGet(jSONObject2.optLong("shown", 0L));
                bubbleAppCounters.getFocusSuppressed().addAndGet(jSONObject2.optLong("suppressed", 0L));
                for (BubbleFailBucket bubbleFailBucket2 : BubbleFailBucket.getEntries()) {
                    ((AtomicLong) C3248c.m14836d(bubbleAppCounters.getFails(), bubbleFailBucket2)).addAndGet(jSONObject2.optLong(bubbleFailBucket2.getKey(), 0L));
                }
                Iterator it2 = m21341v.iterator();
                while (it2.hasNext()) {
                    bubbleAppCounters.recordRender(((Number) it2.next()).intValue());
                }
            }
            i2++;
            optJSONArray = jSONArray;
            length = i;
        }
    }

    public final void sampleGhost(boolean nowGhost, long nowElapsedMs) {
        AtomicReference<GhostIntegral> atomicReference = ghostIntegral;
        C1860c c1860c = new C1860c(1);
        c1860c.f13795b = nowGhost;
        c1860c.f13796c = nowElapsedMs;
        VarHandle.storeStoreFence();
        atomicReference.updateAndGet(c1860c);
    }

    public final void sampleServiceBound(boolean nowBound, long nowElapsedMs) {
        AtomicReference<BoundIntegral> atomicReference = boundIntegral;
        C1860c c1860c = new C1860c(0);
        c1860c.f13795b = nowBound;
        c1860c.f13796c = nowElapsedMs;
        VarHandle.storeStoreFence();
        atomicReference.updateAndGet(c1860c);
        foldGhost(nowElapsedMs);
    }

    public final String serialize() {
        String jSONObject;
        synchronized (resetLock) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("day", dayUtc);
                BubbleVisibilityDailyStore bubbleVisibilityDailyStore = INSTANCE;
                Pair<Long, Long> boundDurations = bubbleVisibilityDailyStore.boundDurations();
                long longValue = ((Number) boundDurations.f27293d).longValue();
                long longValue2 = ((Number) boundDurations.f27294e).longValue();
                jSONObject2.put("ms_bound", longValue);
                jSONObject2.put("ms_unbound", longValue2);
                jSONObject2.put("last_bound", bubbleVisibilityDailyStore.lastBoundState());
                jSONObject2.put("last_bound_observed", boundIntegral.get().getObserved());
                jSONObject2.put("focus_suppressed", focusSuppressed.get());
                Pair<Long, Long> ghostCounters = bubbleVisibilityDailyStore.ghostCounters();
                long longValue3 = ((Number) ghostCounters.f27293d).longValue();
                long longValue4 = ((Number) ghostCounters.f27294e).longValue();
                jSONObject2.put("ms_ghost", longValue3);
                jSONObject2.put("ghost_episodes", longValue4);
                jSONObject2.put("last_ghost", bubbleVisibilityDailyStore.lastGhostState());
                Set<Map.Entry<String, BubbleAppCounters>> entrySet = apps.entrySet();
                entrySet.getClass();
                List<? extends Map.Entry<String, BubbleAppCounters>> m14783n0 = CollectionsKt.m14783n0(entrySet);
                Set<String> keptAppKeys = bubbleVisibilityDailyStore.keptAppKeys(m14783n0);
                JSONArray jSONArray = new JSONArray();
                BubbleAppCounters bubbleAppCounters = new BubbleAppCounters("other");
                boolean z = false;
                for (Map.Entry<String, BubbleAppCounters> entry : m14783n0) {
                    entry.getClass();
                    Map.Entry<String, BubbleAppCounters> entry2 = entry;
                    String key = entry2.getKey();
                    key.getClass();
                    String str = key;
                    BubbleAppCounters value = entry2.getValue();
                    value.getClass();
                    BubbleAppCounters bubbleAppCounters2 = value;
                    if (Intrinsics.m14858c(str, "other") || !keptAppKeys.contains(str)) {
                        bubbleAppCounters.getFocusEligible().addAndGet(bubbleAppCounters2.getFocusEligible().get());
                        bubbleAppCounters.getBubbleShown().addAndGet(bubbleAppCounters2.getBubbleShown().get());
                        bubbleAppCounters.getFocusSuppressed().addAndGet(bubbleAppCounters2.getFocusSuppressed().get());
                        for (BubbleFailBucket bubbleFailBucket : BubbleFailBucket.getEntries()) {
                            ((AtomicLong) C3248c.m14836d(bubbleAppCounters.getFails(), bubbleFailBucket)).addAndGet(((AtomicLong) C3248c.m14836d(bubbleAppCounters2.getFails(), bubbleFailBucket)).get());
                        }
                        z = true;
                    } else {
                        jSONArray.put(INSTANCE.appCountersToJson(str, bubbleAppCounters2));
                    }
                }
                if (z) {
                    jSONArray.put(INSTANCE.appCountersToJson("other", bubbleAppCounters));
                }
                jSONObject2.put("apps", jSONArray);
                jSONObject = jSONObject2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        jSONObject.getClass();
        return jSONObject;
    }

    public final List<BubbleAppRow> snapshotByApp() {
        Set<Map.Entry<String, BubbleAppCounters>> entrySet = apps.entrySet();
        entrySet.getClass();
        List<? extends Map.Entry<String, BubbleAppCounters>> m14783n0 = CollectionsKt.m14783n0(entrySet);
        Set<String> keptAppKeys = keptAppKeys(m14783n0);
        ArrayList arrayList = new ArrayList();
        BubbleAppCounters bubbleAppCounters = new BubbleAppCounters("other");
        boolean z = false;
        for (Map.Entry<String, BubbleAppCounters> entry : m14783n0) {
            entry.getClass();
            Map.Entry<String, BubbleAppCounters> entry2 = entry;
            String key = entry2.getKey();
            key.getClass();
            String str = key;
            BubbleAppCounters value = entry2.getValue();
            value.getClass();
            BubbleAppCounters bubbleAppCounters2 = value;
            if (Intrinsics.m14858c(str, "other") || !keptAppKeys.contains(str)) {
                bubbleAppCounters.getFocusEligible().addAndGet(bubbleAppCounters2.getFocusEligible().get());
                bubbleAppCounters.getBubbleShown().addAndGet(bubbleAppCounters2.getBubbleShown().get());
                bubbleAppCounters.getFocusSuppressed().addAndGet(bubbleAppCounters2.getFocusSuppressed().get());
                for (BubbleFailBucket bubbleFailBucket : BubbleFailBucket.getEntries()) {
                    ((AtomicLong) C3248c.m14836d(bubbleAppCounters.getFails(), bubbleFailBucket)).addAndGet(((AtomicLong) C3248c.m14836d(bubbleAppCounters2.getFails(), bubbleFailBucket)).get());
                }
                z = true;
            } else {
                arrayList.add(toRow(bubbleAppCounters2, str));
            }
        }
        if (z) {
            arrayList.add(toRow(bubbleAppCounters, "other"));
        }
        return arrayList;
    }

    public final DailySnapshot snapshotDaily() {
        List<BubbleAppRow> snapshotByApp = snapshotByApp();
        Pair<Long, Long> boundDurations = boundDurations();
        long longValue = ((Number) boundDurations.f27293d).longValue();
        long longValue2 = ((Number) boundDurations.f27294e).longValue();
        Pair<Long, Long> ghostCounters = ghostCounters();
        long longValue3 = ((Number) ghostCounters.f27293d).longValue();
        long longValue4 = ((Number) ghostCounters.f27294e).longValue();
        long j = focusSuppressed.get();
        Iterator<T> it = snapshotByApp.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((BubbleAppRow) it.next()).getFocusEligible();
        }
        return new DailySnapshot(snapshotByApp, new BubbleDeviceCounters(longValue, longValue2, j, j2, 0L, longValue3, longValue4, 16, null));
    }

    public final BubbleDeviceCounters snapshotDevice() {
        Pair<Long, Long> boundDurations = boundDurations();
        long longValue = ((Number) boundDurations.f27293d).longValue();
        long longValue2 = ((Number) boundDurations.f27294e).longValue();
        Pair<Long, Long> ghostCounters = ghostCounters();
        return new BubbleDeviceCounters(longValue, longValue2, focusSuppressed.get(), totalFocusEligible(), 0L, ((Number) ghostCounters.f27293d).longValue(), ((Number) ghostCounters.f27294e).longValue(), 16, null);
    }

    public final long totalFocusEligible() {
        Collection<BubbleAppCounters> values = apps.values();
        values.getClass();
        Iterator<T> it = values.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((BubbleAppCounters) it.next()).getFocusEligible().get();
        }
        return j;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityDailyStoreKt.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m14736d2 = {"dailyFailBucketFor", "Lcom/wispr/flowapp/sentry/BubbleFailBucket;", "reason", "Lcom/wispr/flowapp/sentry/BubbleMissReason;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityDailyStoreKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BubbleMissReason.values().length];
            try {
                iArr[BubbleMissReason.NO_OVERLAY_PERMISSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BubbleMissReason.DETACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BubbleMissReason.ADD_VIEW_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BubbleMissReason.RENDER_UNCONFIRMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BubbleMissReason.ALPHA_ZERO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BubbleMissReason.SNAPSHOT_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BubbleMissReason.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BubbleMissReason.INELIGIBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BubbleMissReason.SNOOZED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BubbleMissReason.SUPERSEDED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BubbleMissReason.TEARDOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final BubbleFailBucket dailyFailBucketFor(BubbleMissReason bubbleMissReason) {
        bubbleMissReason.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[bubbleMissReason.ordinal()]) {
            case 1:
                return BubbleFailBucket.OVERLAY_OP_DENIED;
            case 2:
                return BubbleFailBucket.SERVICE_UNBOUND;
            case 3:
                return BubbleFailBucket.WINDOW_ADD_THREW;
            case 4:
            case 5:
            case 6:
                return BubbleFailBucket.NEVER_VISIBLE;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return null;
            default:
                ra0.m18540d();
                return null;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityMetrics.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.AuthSignalTelemetry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleVisibilityMetrics;", "", "<init>", "()V", "METRIC_OPPORTUNITY_OPENED", "", "METRIC_VISIBILITY_OUTCOME", "METRIC_LOST_IN_FLIGHT", "METRIC_OPPORTUNITY_OVERFLOW", "METRIC_ATTACH_FAILURE", "METRIC_TIME_TO_RENDER_MS", "emitOpened", "", "flowState", "context", "Lcom/wispr/flowapp/sentry/SentryTagContext;", "buildOpenedTags", "", "emitOutcome", "result", "Lcom/wispr/flowapp/sentry/BubbleOpportunityResult;", "buildOutcomeTags", "emitLostInFlight", "emitOverflow", "emitAttachFailure", "kind", "Lcom/wispr/flowapp/sentry/BubbleAttachFailureKind;", "buildAttachFailureTags", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityMetrics {
    public static final int $stable = 0;
    public static final BubbleVisibilityMetrics INSTANCE = new BubbleVisibilityMetrics();
    private static final String METRIC_ATTACH_FAILURE = "android.bubble.attach_failure";
    private static final String METRIC_LOST_IN_FLIGHT = "android.bubble.opportunity_lost_in_flight";
    private static final String METRIC_OPPORTUNITY_OPENED = "android.bubble.opportunity_opened";
    private static final String METRIC_OPPORTUNITY_OVERFLOW = "android.bubble.opportunity_overflow";
    private static final String METRIC_TIME_TO_RENDER_MS = "android.bubble.time_to_render_ms";
    private static final String METRIC_VISIBILITY_OUTCOME = "android.bubble.visibility_outcome";

    private BubbleVisibilityMetrics() {
    }

    public final Map<String, String> buildAttachFailureTags(BubbleAttachFailureKind kind, SentryTagContext context) {
        kind.getClass();
        context.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("exception", kind.getTag());
        SentryStandardTagsKt.putStandardSentryTags(mapBuilder, context);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildOpenedTags(String flowState, SentryTagContext context) {
        flowState.getClass();
        context.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("flow_state", flowState);
        SentryStandardTagsKt.putStandardSentryTags(mapBuilder, context);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildOutcomeTags(BubbleOpportunityResult result, SentryTagContext context) {
        result.getClass();
        context.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, result.getOutcome().getTag());
        if (result.getReason() != BubbleMissReason.NONE) {
            mapBuilder.put("reason", result.getReason().getTag());
        }
        mapBuilder.put("flow_state", result.getOpportunity().getFlowState());
        mapBuilder.put("render_confirmed", String.valueOf(result.getRenderConfirmed()));
        SentryStandardTagsKt.putStandardSentryTags(mapBuilder, context);
        return mapBuilder.m14824b();
    }

    public final void emitAttachFailure(BubbleAttachFailureKind kind, SentryTagContext context) {
        kind.getClass();
        context.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_ATTACH_FAILURE, buildAttachFailureTags(kind, context));
    }

    public final void emitLostInFlight(SentryTagContext context) {
        context.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        SentryStandardTagsKt.putStandardSentryTags(mapBuilder, context);
        SentryStandardTagsKt.emitSentryCount(METRIC_LOST_IN_FLIGHT, mapBuilder.m14824b());
    }

    public final void emitOpened(String flowState, SentryTagContext context) {
        flowState.getClass();
        context.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_OPPORTUNITY_OPENED, buildOpenedTags(flowState, context));
    }

    public final void emitOutcome(BubbleOpportunityResult result, SentryTagContext context) {
        result.getClass();
        context.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_VISIBILITY_OUTCOME, buildOutcomeTags(result, context));
        if (result.getOutcome() == BubbleVisibilityOutcome.SHOWN) {
            SentryStandardTagsKt.emitSentryDistribution(METRIC_TIME_TO_RENDER_MS, result.getElapsedMs(), buildOpenedTags(result.getOpportunity().getFlowState(), context));
        }
    }

    public final void emitOverflow(SentryTagContext context) {
        context.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        SentryStandardTagsKt.putStandardSentryTags(mapBuilder, context);
        SentryStandardTagsKt.emitSentryCount(METRIC_OPPORTUNITY_OVERFLOW, mapBuilder.m14824b());
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleVisibilityOutcome.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleVisibilityOutcome;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "SHOWN", "KNOWN_NOT_SHOWN", "UNKNOWN", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleVisibilityOutcome {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BubbleVisibilityOutcome[] $VALUES;
    private final String tag;
    public static final BubbleVisibilityOutcome SHOWN = new BubbleVisibilityOutcome("SHOWN", 0, "shown");
    public static final BubbleVisibilityOutcome KNOWN_NOT_SHOWN = new BubbleVisibilityOutcome("KNOWN_NOT_SHOWN", 1, "known_not_shown");
    public static final BubbleVisibilityOutcome UNKNOWN = new BubbleVisibilityOutcome("UNKNOWN", 2, "unknown");

    private static final /* synthetic */ BubbleVisibilityOutcome[] $values() {
        return new BubbleVisibilityOutcome[]{SHOWN, KNOWN_NOT_SHOWN, UNKNOWN};
    }

    static {
        BubbleVisibilityOutcome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BubbleVisibilityOutcome(String str, int i, String str2) {
        this.tag = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BubbleVisibilityOutcome valueOf(String str) {
        return (BubbleVisibilityOutcome) Enum.valueOf(BubbleVisibilityOutcome.class, str);
    }

    public static BubbleVisibilityOutcome[] values() {
        return (BubbleVisibilityOutcome[]) $VALUES.clone();
    }

    public final String getTag() {
        return this.tag;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/BubbleWindowSnapshot.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import p000.AbstractC2387g;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/BubbleWindowSnapshot;", "", "attached", "", "windowAlpha", "", "hasOverlayPermission", "eligible", "snoozed", "<init>", "(ZFZZZ)V", "getAttached", "()Z", "getWindowAlpha", "()F", "getHasOverlayPermission", "getEligible", "getSnoozed", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class BubbleWindowSnapshot {
    public static final int $stable = 0;
    private final boolean attached;
    private final boolean eligible;
    private final boolean hasOverlayPermission;
    private final boolean snoozed;
    private final float windowAlpha;

    public BubbleWindowSnapshot(boolean z, float f, boolean z2, boolean z3, boolean z4) {
        this.attached = z;
        this.windowAlpha = f;
        this.hasOverlayPermission = z2;
        this.eligible = z3;
        this.snoozed = z4;
    }

    public static /* synthetic */ BubbleWindowSnapshot copy$default(BubbleWindowSnapshot bubbleWindowSnapshot, boolean z, float f, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = bubbleWindowSnapshot.attached;
        }
        if ((i & 2) != 0) {
            f = bubbleWindowSnapshot.windowAlpha;
        }
        if ((i & 4) != 0) {
            z2 = bubbleWindowSnapshot.hasOverlayPermission;
        }
        if ((i & 8) != 0) {
            z3 = bubbleWindowSnapshot.eligible;
        }
        if ((i & 16) != 0) {
            z4 = bubbleWindowSnapshot.snoozed;
        }
        boolean z5 = z4;
        boolean z6 = z2;
        return bubbleWindowSnapshot.copy(z, f, z6, z3, z5);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAttached() {
        return this.attached;
    }

    /* renamed from: component2, reason: from getter */
    public final float getWindowAlpha() {
        return this.windowAlpha;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getHasOverlayPermission() {
        return this.hasOverlayPermission;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getEligible() {
        return this.eligible;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getSnoozed() {
        return this.snoozed;
    }

    public final BubbleWindowSnapshot copy(boolean attached, float windowAlpha, boolean hasOverlayPermission, boolean eligible, boolean snoozed) {
        return new BubbleWindowSnapshot(attached, windowAlpha, hasOverlayPermission, eligible, snoozed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BubbleWindowSnapshot)) {
            return false;
        }
        BubbleWindowSnapshot bubbleWindowSnapshot = (BubbleWindowSnapshot) other;
        return this.attached == bubbleWindowSnapshot.attached && Float.compare(this.windowAlpha, bubbleWindowSnapshot.windowAlpha) == 0 && this.hasOverlayPermission == bubbleWindowSnapshot.hasOverlayPermission && this.eligible == bubbleWindowSnapshot.eligible && this.snoozed == bubbleWindowSnapshot.snoozed;
    }

    public final boolean getAttached() {
        return this.attached;
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    public final boolean getHasOverlayPermission() {
        return this.hasOverlayPermission;
    }

    public final boolean getSnoozed() {
        return this.snoozed;
    }

    public final float getWindowAlpha() {
        return this.windowAlpha;
    }

    public int hashCode() {
        return Boolean.hashCode(this.snoozed) + xp5.m20973e(xp5.m20973e(db0.m9151a(Boolean.hashCode(this.attached) * 31, 31, this.windowAlpha), 31, this.hasOverlayPermission), 31, this.eligible);
    }

    public String toString() {
        boolean z = this.attached;
        float f = this.windowAlpha;
        boolean z2 = this.hasOverlayPermission;
        boolean z3 = this.eligible;
        boolean z4 = this.snoozed;
        StringBuilder sb = new StringBuilder("BubbleWindowSnapshot(attached=");
        sb.append(z);
        sb.append(", windowAlpha=");
        sb.append(f);
        sb.append(", hasOverlayPermission=");
        db0.m9148B(sb, z2, ", eligible=", z3, ", snoozed=");
        return AbstractC2387g.m11489k(sb, z4, ")");
    }
}

// ===== FILE: com/wispr/flowapp/sentry/C1858a.java =====
package com.wispr.flowapp.sentry;

import kotlin.jvm.functions.Function0;

/* renamed from: com.wispr.flowapp.sentry.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1858a implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int invokeSuspend$lambda$0$0;
        invokeSuspend$lambda$0$0 = AppLivenessCoordinator$onFlagsLoaded$1.invokeSuspend$lambda$0$0();
        return Integer.valueOf(invokeSuspend$lambda$0$0);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/C1859b.java =====
package com.wispr.flowapp.sentry;

import java.util.function.UnaryOperator;

/* renamed from: com.wispr.flowapp.sentry.b */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1859b implements UnaryOperator {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        GhostIntegral onGhostEpisodeConfirmed$lambda$0;
        onGhostEpisodeConfirmed$lambda$0 = BubbleVisibilityDailyStore.onGhostEpisodeConfirmed$lambda$0((GhostIntegral) obj);
        return onGhostEpisodeConfirmed$lambda$0;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/C1860c.java =====
package com.wispr.flowapp.sentry;

import java.util.function.UnaryOperator;

/* renamed from: com.wispr.flowapp.sentry.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1860c implements UnaryOperator {

    /* renamed from: a */
    public final /* synthetic */ int f13794a;

    /* renamed from: b */
    public /* synthetic */ boolean f13795b;

    /* renamed from: c */
    public /* synthetic */ long f13796c;

    public /* synthetic */ C1860c(int i) {
        this.f13794a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        BoundIntegral sampleServiceBound$lambda$0;
        GhostIntegral sampleGhost$lambda$0;
        switch (this.f13794a) {
            case 0:
                sampleServiceBound$lambda$0 = BubbleVisibilityDailyStore.sampleServiceBound$lambda$0(this.f13795b, this.f13796c, (BoundIntegral) obj);
                return sampleServiceBound$lambda$0;
            default:
                sampleGhost$lambda$0 = BubbleVisibilityDailyStore.sampleGhost$lambda$0(this.f13795b, this.f13796c, (GhostIntegral) obj);
                return sampleGhost$lambda$0;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/C1861d.java =====
package com.wispr.flowapp.sentry;

import java.util.function.UnaryOperator;
import org.json.JSONObject;

/* renamed from: com.wispr.flowapp.sentry.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1861d implements UnaryOperator {

    /* renamed from: a */
    public /* synthetic */ JSONObject f13797a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        GhostIntegral restore$lambda$0;
        restore$lambda$0 = BubbleVisibilityDailyStore.restore$lambda$0(this.f13797a, (GhostIntegral) obj);
        return restore$lambda$0;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/C1862e.java =====
package com.wispr.flowapp.sentry;

import java.util.function.UnaryOperator;

/* renamed from: com.wispr.flowapp.sentry.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1862e implements UnaryOperator {

    /* renamed from: a */
    public /* synthetic */ long f13798a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        GhostIntegral foldGhost$lambda$0;
        foldGhost$lambda$0 = BubbleVisibilityDailyStore.foldGhost$lambda$0(this.f13798a, (GhostIntegral) obj);
        return foldGhost$lambda$0;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/CaptureGap.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/CaptureGap;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SHORT", "OK", "LONG", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class CaptureGap {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ CaptureGap[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final double MIN_GAP_FRACTION = 0.02d;
    private static final long MIN_GAP_MS = 200;
    private final String key;
    public static final CaptureGap SHORT = new CaptureGap("SHORT", 0, "short");

    /* renamed from: OK */
    public static final CaptureGap f13793OK = new CaptureGap("OK", 1, "ok");
    public static final CaptureGap LONG = new CaptureGap("LONG", 2, "long");

    private static final /* synthetic */ CaptureGap[] $values() {
        return new CaptureGap[]{SHORT, f13793OK, LONG};
    }

    static {
        CaptureGap[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
        INSTANCE = new Companion(null);
    }

    private CaptureGap(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static CaptureGap valueOf(String str) {
        return (CaptureGap) Enum.valueOf(CaptureGap.class, str);
    }

    public static CaptureGap[] values() {
        return (CaptureGap[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/CaptureGap$Companion;", "", "<init>", "()V", "MIN_GAP_MS", "", "MIN_GAP_FRACTION", "", "classify", "Lcom/wispr/flowapp/sentry/CaptureGap;", "captureWallMs", "recordedAudioMs", "isSignificant", "", "gapMs", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isSignificant(long gapMs, long captureWallMs) {
            return gapMs >= CaptureGap.MIN_GAP_MS && ((double) gapMs) >= ((double) captureWallMs) * CaptureGap.MIN_GAP_FRACTION;
        }

        public final CaptureGap classify(long captureWallMs, long recordedAudioMs) {
            long j = captureWallMs - recordedAudioMs;
            return (j <= 0 || !isSignificant(j, captureWallMs)) ? (j >= 0 || !isSignificant(-j, captureWallMs)) ? CaptureGap.f13793OK : CaptureGap.LONG : CaptureGap.SHORT;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DailySnapshot.java =====
package com.wispr.flowapp.sentry;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DailySnapshot;", "", "rows", "", "Lcom/wispr/flowapp/sentry/BubbleAppRow;", "device", "Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "<init>", "(Ljava/util/List;Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;)V", "getRows", "()Ljava/util/List;", "getDevice", "()Lcom/wispr/flowapp/sentry/BubbleDeviceCounters;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DailySnapshot {
    public static final int $stable = 8;
    private final BubbleDeviceCounters device;
    private final List<BubbleAppRow> rows;

    public DailySnapshot(List<BubbleAppRow> list, BubbleDeviceCounters bubbleDeviceCounters) {
        list.getClass();
        bubbleDeviceCounters.getClass();
        this.rows = list;
        this.device = bubbleDeviceCounters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailySnapshot copy$default(DailySnapshot dailySnapshot, List list, BubbleDeviceCounters bubbleDeviceCounters, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dailySnapshot.rows;
        }
        if ((i & 2) != 0) {
            bubbleDeviceCounters = dailySnapshot.device;
        }
        return dailySnapshot.copy(list, bubbleDeviceCounters);
    }

    public final List<BubbleAppRow> component1() {
        return this.rows;
    }

    /* renamed from: component2, reason: from getter */
    public final BubbleDeviceCounters getDevice() {
        return this.device;
    }

    public final DailySnapshot copy(List<BubbleAppRow> rows, BubbleDeviceCounters device) {
        rows.getClass();
        device.getClass();
        return new DailySnapshot(rows, device);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailySnapshot)) {
            return false;
        }
        DailySnapshot dailySnapshot = (DailySnapshot) other;
        return Intrinsics.m14858c(this.rows, dailySnapshot.rows) && Intrinsics.m14858c(this.device, dailySnapshot.device);
    }

    public final BubbleDeviceCounters getDevice() {
        return this.device;
    }

    public final List<BubbleAppRow> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return this.device.hashCode() + (this.rows.hashCode() * 31);
    }

    public String toString() {
        return "DailySnapshot(rows=" + this.rows + ", device=" + this.device + ")";
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DeviceStateProbe.java =====
package com.wispr.flowapp.sentry;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.provider.Settings;
import com.wispr.analytics.BatterySnapshot;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.u55;
import p000.xp5;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DeviceStateProbe;", "", "<init>", "()V", "captureRecoveryPower", "Lcom/wispr/flowapp/sentry/DeviceStateProbe$RecoveryPower;", "context", "Landroid/content/Context;", "capture", "Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;", "overlayPermissionGranted", "", "overlayOpAllowed", "defaultImePackage", "", "UNKNOWN", "RecoveryPower", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DeviceStateProbe {
    public static final int $stable = 0;
    public static final DeviceStateProbe INSTANCE = new DeviceStateProbe();
    private static final String UNKNOWN = "unknown";

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J'\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DeviceStateProbe$RecoveryPower;", "", "isDoze", "", "isPowerSaveMode", "batteryOptimisationExempt", "<init>", "(ZZZ)V", "()Z", "getBatteryOptimisationExempt", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class RecoveryPower {
        public static final int $stable = 0;
        private final boolean batteryOptimisationExempt;
        private final boolean isDoze;
        private final boolean isPowerSaveMode;

        public RecoveryPower(boolean z, boolean z2, boolean z3) {
            this.isDoze = z;
            this.isPowerSaveMode = z2;
            this.batteryOptimisationExempt = z3;
        }

        public static /* synthetic */ RecoveryPower copy$default(RecoveryPower recoveryPower, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = recoveryPower.isDoze;
            }
            if ((i & 2) != 0) {
                z2 = recoveryPower.isPowerSaveMode;
            }
            if ((i & 4) != 0) {
                z3 = recoveryPower.batteryOptimisationExempt;
            }
            return recoveryPower.copy(z, z2, z3);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsDoze() {
            return this.isDoze;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsPowerSaveMode() {
            return this.isPowerSaveMode;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getBatteryOptimisationExempt() {
            return this.batteryOptimisationExempt;
        }

        public final RecoveryPower copy(boolean isDoze, boolean isPowerSaveMode, boolean batteryOptimisationExempt) {
            return new RecoveryPower(isDoze, isPowerSaveMode, batteryOptimisationExempt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecoveryPower)) {
                return false;
            }
            RecoveryPower recoveryPower = (RecoveryPower) other;
            return this.isDoze == recoveryPower.isDoze && this.isPowerSaveMode == recoveryPower.isPowerSaveMode && this.batteryOptimisationExempt == recoveryPower.batteryOptimisationExempt;
        }

        public final boolean getBatteryOptimisationExempt() {
            return this.batteryOptimisationExempt;
        }

        public int hashCode() {
            return Boolean.hashCode(this.batteryOptimisationExempt) + xp5.m20973e(Boolean.hashCode(this.isDoze) * 31, 31, this.isPowerSaveMode);
        }

        public final boolean isDoze() {
            return this.isDoze;
        }

        public final boolean isPowerSaveMode() {
            return this.isPowerSaveMode;
        }

        public String toString() {
            boolean z = this.isDoze;
            boolean z2 = this.isPowerSaveMode;
            boolean z3 = this.batteryOptimisationExempt;
            StringBuilder sb = new StringBuilder("RecoveryPower(isDoze=");
            sb.append(z);
            sb.append(", isPowerSaveMode=");
            sb.append(z2);
            sb.append(", batteryOptimisationExempt=");
            return AbstractC2387g.m11489k(sb, z3, ")");
        }
    }

    private DeviceStateProbe() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r2 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String defaultImePackage(Context context) {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
            if (string != null) {
                String m15184c0 = StringsKt.m15184c0(string, '/');
                boolean m15169N = StringsKt.m15169N(m15184c0);
                m14747a = m15184c0;
                if (m15169N) {
                    m14747a = null;
                }
            }
            m14747a = "unknown";
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        return (String) (m14747a instanceof Result.Failure ? "unknown" : m14747a);
    }

    private final boolean overlayOpAllowed(Context context) {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            Object systemService = context.getSystemService("appops");
            systemService.getClass();
            m14747a = Boolean.valueOf(((AppOpsManager) systemService).unsafeCheckOpNoThrow("android:system_alert_window", Process.myUid(), context.getPackageName()) == 0);
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        return ((Boolean) m14747a).booleanValue();
    }

    private final boolean overlayPermissionGranted(Context context) {
        Object m14747a;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(Settings.canDrawOverlays(context));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        return ((Boolean) m14747a).booleanValue();
    }

    public final DeviceStateSnapshot capture(Context context) {
        Object m14747a;
        Object m14747a2;
        context.getClass();
        Map<String, Object> capture = BatterySnapshot.INSTANCE.capture(context);
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.MODEL;
        str2.getClass();
        int i = Build.VERSION.SDK_INT;
        DeviceProtectionManager deviceProtectionManager = DeviceProtectionManager.INSTANCE;
        String oemSkinVersion = deviceProtectionManager.getOemSkinVersion();
        String defaultImePackage = defaultImePackage(context);
        boolean overlayPermissionGranted = overlayPermissionGranted(context);
        boolean overlayOpAllowed = overlayOpAllowed(context);
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(deviceProtectionManager.isBatteryOptimizationExempt(context));
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        boolean booleanValue = ((Boolean) m14747a).booleanValue();
        Object obj2 = capture.get("is_power_save");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean booleanValue2 = bool != null ? bool.booleanValue() : false;
        Object obj3 = capture.get("is_doze");
        Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        boolean booleanValue3 = bool2 != null ? bool2.booleanValue() : false;
        try {
            m14747a2 = Boolean.valueOf(ContextExtensionKt.isAccessibilityServiceEnabled(context));
        } catch (Throwable th2) {
            u55 u55Var3 = Result.f27295e;
            m14747a2 = AbstractC3244b.m14747a(th2);
        }
        Object obj4 = Boolean.FALSE;
        if (m14747a2 instanceof Result.Failure) {
            m14747a2 = obj4;
        }
        return new DeviceStateSnapshot(str, str2, i, oemSkinVersion, defaultImePackage, overlayPermissionGranted, overlayOpAllowed, booleanValue, booleanValue2, booleanValue3, ((Boolean) m14747a2).booleanValue());
    }

    public final RecoveryPower captureRecoveryPower(Context context) {
        Object m14747a;
        Object m14747a2;
        Object m14747a3;
        context.getClass();
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        boolean z = false;
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Boolean.valueOf(powerManager != null && powerManager.isDeviceIdleMode());
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        Object obj = Boolean.FALSE;
        if (m14747a instanceof Result.Failure) {
            m14747a = obj;
        }
        boolean booleanValue = ((Boolean) m14747a).booleanValue();
        if (powerManager != null) {
            try {
                if (powerManager.isPowerSaveMode()) {
                    z = true;
                }
            } catch (Throwable th2) {
                u55 u55Var3 = Result.f27295e;
                m14747a2 = AbstractC3244b.m14747a(th2);
            }
        }
        m14747a2 = Boolean.valueOf(z);
        Object obj2 = Boolean.FALSE;
        if (m14747a2 instanceof Result.Failure) {
            m14747a2 = obj2;
        }
        boolean booleanValue2 = ((Boolean) m14747a2).booleanValue();
        try {
            m14747a3 = Boolean.valueOf(DeviceProtectionManager.INSTANCE.isBatteryOptimizationExempt(context));
        } catch (Throwable th3) {
            u55 u55Var4 = Result.f27295e;
            m14747a3 = AbstractC3244b.m14747a(th3);
        }
        Object obj3 = Boolean.FALSE;
        if (m14747a3 instanceof Result.Failure) {
            m14747a3 = obj3;
        }
        return new RecoveryPower(booleanValue, booleanValue2, ((Boolean) m14747a3).booleanValue());
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DeviceStateSnapshot.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001J\u0014\u0010*\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aÊ\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0002¨\u0006."}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DeviceStateSnapshot;", "", "deviceManufacturer", "", "model", "androidSdkInt", "", "oemSkinVersion", "imePackage", "overlayPermissionGranted", "", "overlayOpAllowed", "batteryOptimisationExempt", "isPowerSaveMode", "isDoze", "accessibilityEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZZZZZ)V", "getDeviceManufacturer", "()Ljava/lang/String;", "getModel", "getAndroidSdkInt", "()I", "getOemSkinVersion", "getImePackage", "getOverlayPermissionGranted", "()Z", "getOverlayOpAllowed", "getBatteryOptimisationExempt", "getAccessibilityEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DeviceStateSnapshot {
    public static final int $stable = 0;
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

    public DeviceStateSnapshot(String str, String str2, int i, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        AbstractC2387g.m11504z(str, str2, str3, str4);
        this.deviceManufacturer = str;
        this.model = str2;
        this.androidSdkInt = i;
        this.oemSkinVersion = str3;
        this.imePackage = str4;
        this.overlayPermissionGranted = z;
        this.overlayOpAllowed = z2;
        this.batteryOptimisationExempt = z3;
        this.isPowerSaveMode = z4;
        this.isDoze = z5;
        this.accessibilityEnabled = z6;
    }

    public static /* synthetic */ DeviceStateSnapshot copy$default(DeviceStateSnapshot deviceStateSnapshot, String str, String str2, int i, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceStateSnapshot.deviceManufacturer;
        }
        if ((i2 & 2) != 0) {
            str2 = deviceStateSnapshot.model;
        }
        if ((i2 & 4) != 0) {
            i = deviceStateSnapshot.androidSdkInt;
        }
        if ((i2 & 8) != 0) {
            str3 = deviceStateSnapshot.oemSkinVersion;
        }
        if ((i2 & 16) != 0) {
            str4 = deviceStateSnapshot.imePackage;
        }
        if ((i2 & 32) != 0) {
            z = deviceStateSnapshot.overlayPermissionGranted;
        }
        if ((i2 & 64) != 0) {
            z2 = deviceStateSnapshot.overlayOpAllowed;
        }
        if ((i2 & 128) != 0) {
            z3 = deviceStateSnapshot.batteryOptimisationExempt;
        }
        if ((i2 & y13.f42929j) != 0) {
            z4 = deviceStateSnapshot.isPowerSaveMode;
        }
        if ((i2 & 512) != 0) {
            z5 = deviceStateSnapshot.isDoze;
        }
        if ((i2 & 1024) != 0) {
            z6 = deviceStateSnapshot.accessibilityEnabled;
        }
        boolean z7 = z5;
        boolean z8 = z6;
        boolean z9 = z3;
        boolean z10 = z4;
        boolean z11 = z;
        boolean z12 = z2;
        String str5 = str4;
        int i3 = i;
        return deviceStateSnapshot.copy(str, str2, i3, str3, str5, z11, z12, z9, z10, z7, z8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsDoze() {
        return this.isDoze;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* renamed from: component3, reason: from getter */
    public final int getAndroidSdkInt() {
        return this.androidSdkInt;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOemSkinVersion() {
        return this.oemSkinVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final String getImePackage() {
        return this.imePackage;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getOverlayPermissionGranted() {
        return this.overlayPermissionGranted;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getOverlayOpAllowed() {
        return this.overlayOpAllowed;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getBatteryOptimisationExempt() {
        return this.batteryOptimisationExempt;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsPowerSaveMode() {
        return this.isPowerSaveMode;
    }

    public final DeviceStateSnapshot copy(String deviceManufacturer, String model, int androidSdkInt, String oemSkinVersion, String imePackage, boolean overlayPermissionGranted, boolean overlayOpAllowed, boolean batteryOptimisationExempt, boolean isPowerSaveMode, boolean isDoze, boolean accessibilityEnabled) {
        deviceManufacturer.getClass();
        model.getClass();
        oemSkinVersion.getClass();
        imePackage.getClass();
        return new DeviceStateSnapshot(deviceManufacturer, model, androidSdkInt, oemSkinVersion, imePackage, overlayPermissionGranted, overlayOpAllowed, batteryOptimisationExempt, isPowerSaveMode, isDoze, accessibilityEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceStateSnapshot)) {
            return false;
        }
        DeviceStateSnapshot deviceStateSnapshot = (DeviceStateSnapshot) other;
        return Intrinsics.m14858c(this.deviceManufacturer, deviceStateSnapshot.deviceManufacturer) && Intrinsics.m14858c(this.model, deviceStateSnapshot.model) && this.androidSdkInt == deviceStateSnapshot.androidSdkInt && Intrinsics.m14858c(this.oemSkinVersion, deviceStateSnapshot.oemSkinVersion) && Intrinsics.m14858c(this.imePackage, deviceStateSnapshot.imePackage) && this.overlayPermissionGranted == deviceStateSnapshot.overlayPermissionGranted && this.overlayOpAllowed == deviceStateSnapshot.overlayOpAllowed && this.batteryOptimisationExempt == deviceStateSnapshot.batteryOptimisationExempt && this.isPowerSaveMode == deviceStateSnapshot.isPowerSaveMode && this.isDoze == deviceStateSnapshot.isDoze && this.accessibilityEnabled == deviceStateSnapshot.accessibilityEnabled;
    }

    public final boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    public final int getAndroidSdkInt() {
        return this.androidSdkInt;
    }

    public final boolean getBatteryOptimisationExempt() {
        return this.batteryOptimisationExempt;
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getImePackage() {
        return this.imePackage;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOemSkinVersion() {
        return this.oemSkinVersion;
    }

    public final boolean getOverlayOpAllowed() {
        return this.overlayOpAllowed;
    }

    public final boolean getOverlayPermissionGranted() {
        return this.overlayPermissionGranted;
    }

    public int hashCode() {
        return Boolean.hashCode(this.accessibilityEnabled) + xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20974f(xp5.m20974f(sx2.m19169a(this.androidSdkInt, xp5.m20974f(this.deviceManufacturer.hashCode() * 31, this.model, 31), 31), this.oemSkinVersion, 31), this.imePackage, 31), 31, this.overlayPermissionGranted), 31, this.overlayOpAllowed), 31, this.batteryOptimisationExempt), 31, this.isPowerSaveMode), 31, this.isDoze);
    }

    public final boolean isDoze() {
        return this.isDoze;
    }

    public final boolean isPowerSaveMode() {
        return this.isPowerSaveMode;
    }

    public String toString() {
        String str = this.deviceManufacturer;
        String str2 = this.model;
        int i = this.androidSdkInt;
        String str3 = this.oemSkinVersion;
        String str4 = this.imePackage;
        boolean z = this.overlayPermissionGranted;
        boolean z2 = this.overlayOpAllowed;
        boolean z3 = this.batteryOptimisationExempt;
        boolean z4 = this.isPowerSaveMode;
        boolean z5 = this.isDoze;
        boolean z6 = this.accessibilityEnabled;
        StringBuilder m11491m = AbstractC2387g.m11491m("DeviceStateSnapshot(deviceManufacturer=", str, ", model=", str2, ", androidSdkInt=");
        sx2.m19165A(i, ", oemSkinVersion=", str3, ", imePackage=", m11491m);
        xp5.m20993y(m11491m, str4, ", overlayPermissionGranted=", z, ", overlayOpAllowed=");
        db0.m9148B(m11491m, z2, ", batteryOptimisationExempt=", z3, ", isPowerSaveMode=");
        db0.m9148B(m11491m, z4, ", isDoze=", z5, ", accessibilityEnabled=");
        return AbstractC2387g.m11489k(m11491m, z6, ")");
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationAttempt.java =====
package com.wispr.flowapp.sentry;

import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u00101\u001a\u00020\u000eJ1\u00102\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u00104\u001a\u00020\u00032\b\u00105\u001a\u0004\u0018\u00010\u00052\b\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u00107J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003092\b\u0010:\u001a\u0004\u0018\u00010\u0003J\u0010\u0010;\u001a\u00020\u000e2\b\u0010:\u001a\u0004\u0018\u00010\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010B\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010C\u001a\u00020\u000eHÆ\u0003J\t\u0010D\u001a\u00020\u000eHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u000eHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010K\u001a\u0004\u0018\u00010\u0017HÆ\u0003JÂ\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010MJ\u0014\u0010N\u001a\u00020\u000e2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010P\u001a\u00020QHÖ\u0081\u0004J\n\u0010R\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010#\u001a\u0004\b-\u0010\"R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010#\u001a\u0004\b.\u0010\"R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100Ê\u0001\f\bT\u0012\b\bU\u0012\u0004\b\u0003\u0010\u0000¨\u0006S"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationAttempt;", "", "attemptId", "", "generation", "", "gate", "Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;", "serverRegion", "startElapsedMs", "stopElapsedMs", "pendingFailureReason", "Lcom/wispr/flowapp/sentry/DictationFailureReason;", "terminalBooked", "", "sessionOpened", "transcriptionId", "isRetry", "instantStartArm", "captureGap", "captureWallMs", "captureAudioMs", "afterCommit", "Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "<init>", "(Ljava/lang/String;JLcom/wispr/flowapp/sentry/TelemetryGateSnapshot;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/wispr/flowapp/sentry/DictationFailureReason;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/wispr/flowapp/sentry/AudioAfterCommit;)V", "getAttemptId", "()Ljava/lang/String;", "getGeneration", "()J", "getGate", "()Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;", "getServerRegion", "getStartElapsedMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStopElapsedMs", "getPendingFailureReason", "()Lcom/wispr/flowapp/sentry/DictationFailureReason;", "getTerminalBooked", "()Z", "getSessionOpened", "getTranscriptionId", "getInstantStartArm", "getCaptureGap", "getCaptureWallMs", "getCaptureAudioMs", "getAfterCommit", "()Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "isUnendedSession", "withCapture", "forTranscriptionId", "gap", "wallMs", "audioMs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/wispr/flowapp/sentry/DictationAttempt;", "captureExtra", "", "terminalTranscriptionId", "owns", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;JLcom/wispr/flowapp/sentry/TelemetryGateSnapshot;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/wispr/flowapp/sentry/DictationFailureReason;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lcom/wispr/flowapp/sentry/AudioAfterCommit;)Lcom/wispr/flowapp/sentry/DictationAttempt;", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DictationAttempt {
    public static final int $stable = AudioAfterCommit.$stable | TelemetryGateSnapshot.$stable;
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

    public /* synthetic */ DictationAttempt(String str, long j, TelemetryGateSnapshot telemetryGateSnapshot, String str2, Long l, Long l2, DictationFailureReason dictationFailureReason, boolean z, boolean z2, String str3, boolean z3, String str4, String str5, Long l3, Long l4, AudioAfterCommit audioAfterCommit, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, telemetryGateSnapshot, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? null : dictationFailureReason, (i & 128) != 0 ? false : z, (i & y13.f42929j) != 0 ? false : z2, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : l3, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : l4, (i & 32768) != 0 ? null : audioAfterCommit);
    }

    public static /* synthetic */ DictationAttempt copy$default(DictationAttempt dictationAttempt, String str, long j, TelemetryGateSnapshot telemetryGateSnapshot, String str2, Long l, Long l2, DictationFailureReason dictationFailureReason, boolean z, boolean z2, String str3, boolean z3, String str4, String str5, Long l3, Long l4, AudioAfterCommit audioAfterCommit, int i, Object obj) {
        return dictationAttempt.copy((i & 1) != 0 ? dictationAttempt.attemptId : str, (i & 2) != 0 ? dictationAttempt.generation : j, (i & 4) != 0 ? dictationAttempt.gate : telemetryGateSnapshot, (i & 8) != 0 ? dictationAttempt.serverRegion : str2, (i & 16) != 0 ? dictationAttempt.startElapsedMs : l, (i & 32) != 0 ? dictationAttempt.stopElapsedMs : l2, (i & 64) != 0 ? dictationAttempt.pendingFailureReason : dictationFailureReason, (i & 128) != 0 ? dictationAttempt.terminalBooked : z, (i & y13.f42929j) != 0 ? dictationAttempt.sessionOpened : z2, (i & 512) != 0 ? dictationAttempt.transcriptionId : str3, (i & 1024) != 0 ? dictationAttempt.isRetry : z3, (i & 2048) != 0 ? dictationAttempt.instantStartArm : str4, (i & 4096) != 0 ? dictationAttempt.captureGap : str5, (i & 8192) != 0 ? dictationAttempt.captureWallMs : l3, (i & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? dictationAttempt.captureAudioMs : l4, (i & 32768) != 0 ? dictationAttempt.afterCommit : audioAfterCommit);
    }

    public final Map<String, String> captureExtra(String terminalTranscriptionId) {
        String str = this.captureGap;
        boolean z = terminalTranscriptionId != null && Intrinsics.m14858c(this.transcriptionId, terminalTranscriptionId);
        if (str == null || !z) {
            return C3248c.m14835c();
        }
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("capture_gap", str);
        Long l = this.captureWallMs;
        if (l != null) {
        }
        Long l2 = this.captureAudioMs;
        if (l2 != null) {
            mapBuilder.put("capture_audio_ms", String.valueOf(l2.longValue()));
        }
        return mapBuilder.m14824b();
    }

    /* renamed from: component1, reason: from getter */
    public final String getAttemptId() {
        return this.attemptId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTranscriptionId() {
        return this.transcriptionId;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsRetry() {
        return this.isRetry;
    }

    /* renamed from: component12, reason: from getter */
    public final String getInstantStartArm() {
        return this.instantStartArm;
    }

    /* renamed from: component13, reason: from getter */
    public final String getCaptureGap() {
        return this.captureGap;
    }

    /* renamed from: component14, reason: from getter */
    public final Long getCaptureWallMs() {
        return this.captureWallMs;
    }

    /* renamed from: component15, reason: from getter */
    public final Long getCaptureAudioMs() {
        return this.captureAudioMs;
    }

    /* renamed from: component16, reason: from getter */
    public final AudioAfterCommit getAfterCommit() {
        return this.afterCommit;
    }

    /* renamed from: component2, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    /* renamed from: component3, reason: from getter */
    public final TelemetryGateSnapshot getGate() {
        return this.gate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getServerRegion() {
        return this.serverRegion;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getStartElapsedMs() {
        return this.startElapsedMs;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getStopElapsedMs() {
        return this.stopElapsedMs;
    }

    /* renamed from: component7, reason: from getter */
    public final DictationFailureReason getPendingFailureReason() {
        return this.pendingFailureReason;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getTerminalBooked() {
        return this.terminalBooked;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getSessionOpened() {
        return this.sessionOpened;
    }

    public final DictationAttempt copy(String attemptId, long generation, TelemetryGateSnapshot gate, String serverRegion, Long startElapsedMs, Long stopElapsedMs, DictationFailureReason pendingFailureReason, boolean terminalBooked, boolean sessionOpened, String transcriptionId, boolean isRetry, String instantStartArm, String captureGap, Long captureWallMs, Long captureAudioMs, AudioAfterCommit afterCommit) {
        attemptId.getClass();
        gate.getClass();
        return new DictationAttempt(attemptId, generation, gate, serverRegion, startElapsedMs, stopElapsedMs, pendingFailureReason, terminalBooked, sessionOpened, transcriptionId, isRetry, instantStartArm, captureGap, captureWallMs, captureAudioMs, afterCommit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DictationAttempt)) {
            return false;
        }
        DictationAttempt dictationAttempt = (DictationAttempt) other;
        return Intrinsics.m14858c(this.attemptId, dictationAttempt.attemptId) && this.generation == dictationAttempt.generation && Intrinsics.m14858c(this.gate, dictationAttempt.gate) && Intrinsics.m14858c(this.serverRegion, dictationAttempt.serverRegion) && Intrinsics.m14858c(this.startElapsedMs, dictationAttempt.startElapsedMs) && Intrinsics.m14858c(this.stopElapsedMs, dictationAttempt.stopElapsedMs) && this.pendingFailureReason == dictationAttempt.pendingFailureReason && this.terminalBooked == dictationAttempt.terminalBooked && this.sessionOpened == dictationAttempt.sessionOpened && Intrinsics.m14858c(this.transcriptionId, dictationAttempt.transcriptionId) && this.isRetry == dictationAttempt.isRetry && Intrinsics.m14858c(this.instantStartArm, dictationAttempt.instantStartArm) && Intrinsics.m14858c(this.captureGap, dictationAttempt.captureGap) && Intrinsics.m14858c(this.captureWallMs, dictationAttempt.captureWallMs) && Intrinsics.m14858c(this.captureAudioMs, dictationAttempt.captureAudioMs) && Intrinsics.m14858c(this.afterCommit, dictationAttempt.afterCommit);
    }

    public final AudioAfterCommit getAfterCommit() {
        return this.afterCommit;
    }

    public final String getAttemptId() {
        return this.attemptId;
    }

    public final Long getCaptureAudioMs() {
        return this.captureAudioMs;
    }

    public final String getCaptureGap() {
        return this.captureGap;
    }

    public final Long getCaptureWallMs() {
        return this.captureWallMs;
    }

    public final TelemetryGateSnapshot getGate() {
        return this.gate;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public final String getInstantStartArm() {
        return this.instantStartArm;
    }

    public final DictationFailureReason getPendingFailureReason() {
        return this.pendingFailureReason;
    }

    public final String getServerRegion() {
        return this.serverRegion;
    }

    public final boolean getSessionOpened() {
        return this.sessionOpened;
    }

    public final Long getStartElapsedMs() {
        return this.startElapsedMs;
    }

    public final Long getStopElapsedMs() {
        return this.stopElapsedMs;
    }

    public final boolean getTerminalBooked() {
        return this.terminalBooked;
    }

    public final String getTranscriptionId() {
        return this.transcriptionId;
    }

    public int hashCode() {
        int hashCode = (this.gate.hashCode() + sx2.m19170b(this.attemptId.hashCode() * 31, 31, this.generation)) * 31;
        String str = this.serverRegion;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.startElapsedMs;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.stopElapsedMs;
        int hashCode4 = (hashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        DictationFailureReason dictationFailureReason = this.pendingFailureReason;
        int m20973e = xp5.m20973e(xp5.m20973e((hashCode4 + (dictationFailureReason == null ? 0 : dictationFailureReason.hashCode())) * 31, 31, this.terminalBooked), 31, this.sessionOpened);
        String str2 = this.transcriptionId;
        int m20973e2 = xp5.m20973e((m20973e + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isRetry);
        String str3 = this.instantStartArm;
        int hashCode5 = (m20973e2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.captureGap;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.captureWallMs;
        int hashCode7 = (hashCode6 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.captureAudioMs;
        int hashCode8 = (hashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        AudioAfterCommit audioAfterCommit = this.afterCommit;
        return hashCode8 + (audioAfterCommit != null ? audioAfterCommit.hashCode() : 0);
    }

    public final boolean isRetry() {
        return this.isRetry;
    }

    public final boolean isUnendedSession() {
        return this.sessionOpened && !this.terminalBooked && this.gate.getEnabled();
    }

    public final boolean owns(String terminalTranscriptionId) {
        if (terminalTranscriptionId == null) {
            return true;
        }
        String str = this.transcriptionId;
        return str != null ? Intrinsics.m14858c(str, terminalTranscriptionId) : this.isRetry;
    }

    public String toString() {
        return "DictationAttempt(attemptId=" + this.attemptId + ", generation=" + this.generation + ", gate=" + this.gate + ", serverRegion=" + this.serverRegion + ", startElapsedMs=" + this.startElapsedMs + ", stopElapsedMs=" + this.stopElapsedMs + ", pendingFailureReason=" + this.pendingFailureReason + ", terminalBooked=" + this.terminalBooked + ", sessionOpened=" + this.sessionOpened + ", transcriptionId=" + this.transcriptionId + ", isRetry=" + this.isRetry + ", instantStartArm=" + this.instantStartArm + ", captureGap=" + this.captureGap + ", captureWallMs=" + this.captureWallMs + ", captureAudioMs=" + this.captureAudioMs + ", afterCommit=" + this.afterCommit + ")";
    }

    public final DictationAttempt withCapture(String forTranscriptionId, String gap, Long wallMs, Long audioMs) {
        gap.getClass();
        return (forTranscriptionId == null || !Intrinsics.m14858c(this.transcriptionId, forTranscriptionId)) ? this : copy$default(this, null, 0L, null, null, null, null, null, false, false, null, false, null, gap, wallMs, audioMs, null, 36863, null);
    }

    public DictationAttempt(String str, long j, TelemetryGateSnapshot telemetryGateSnapshot, String str2, Long l, Long l2, DictationFailureReason dictationFailureReason, boolean z, boolean z2, String str3, boolean z3, String str4, String str5, Long l3, Long l4, AudioAfterCommit audioAfterCommit) {
        str.getClass();
        telemetryGateSnapshot.getClass();
        this.attemptId = str;
        this.generation = j;
        this.gate = telemetryGateSnapshot;
        this.serverRegion = str2;
        this.startElapsedMs = l;
        this.stopElapsedMs = l2;
        this.pendingFailureReason = dictationFailureReason;
        this.terminalBooked = z;
        this.sessionOpened = z2;
        this.transcriptionId = str3;
        this.isRetry = z3;
        this.instantStartArm = str4;
        this.captureGap = str5;
        this.captureWallMs = l3;
        this.captureAudioMs = l4;
        this.afterCommit = audioAfterCommit;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationAttemptRegistry.java =====
package com.wispr.flowapp.sentry;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.bw6;
import p000.qy0;

@Metadata(m14735d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0002*+B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J)\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u0004\u0018\u00010\tJ\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u001b\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001eJ\u0010\u0010\u001f\u001a\u00020 2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004J\r\u0010!\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\"J\r\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\"J\b\u0010$\u001a\u0004\u0018\u00010%J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0017J\u0006\u0010)\u001a\u00020'R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000¨\u0006,"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationAttemptRegistry;", "", "newAttemptId", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "current", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/flowapp/sentry/DictationAttempt;", "generations", "Ljava/util/concurrent/atomic/AtomicLong;", "lastBooked", "Lcom/wispr/flowapp/sentry/DictationAttemptRegistry$BookedTerminal;", "isDurableDuplicate", "", "transcriptionId", "begin", "Lcom/wispr/flowapp/sentry/DictationAttemptRegistry$Transition;", "gate", "Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;", "isRetry", "startElapsedMs", "", "(Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;ZLjava/lang/Long;)Lcom/wispr/flowapp/sentry/DictationAttemptRegistry$Transition;", "peek", "instantStartArmFor", "hasUnbookedAttempt", "update", "block", "Lkotlin/Function1;", "bookTerminal", "Lcom/wispr/flowapp/sentry/TerminalBooking;", "consumeStartStamp", "()Ljava/lang/Long;", "consumeStopStamp", "consumePendingFailureReason", "Lcom/wispr/flowapp/sentry/DictationFailureReason;", "markConcluded", "", "generation", "clear", "BookedTerminal", "Transition", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationAttemptRegistry {
    public static final int $stable = 8;
    private final AtomicReference<DictationAttempt> current;
    private final AtomicLong generations;
    private final AtomicReference<BookedTerminal> lastBooked;
    private final Function0<String> newAttemptId;

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationAttemptRegistry$BookedTerminal;", "", "transcriptionId", "", "generation", "", "<init>", "(Ljava/lang/String;J)V", "getTranscriptionId", "()Ljava/lang/String;", "getGeneration", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class BookedTerminal {
        private final long generation;
        private final String transcriptionId;

        public BookedTerminal(String str, long j) {
            str.getClass();
            this.transcriptionId = str;
            this.generation = j;
        }

        public static /* synthetic */ BookedTerminal copy$default(BookedTerminal bookedTerminal, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bookedTerminal.transcriptionId;
            }
            if ((i & 2) != 0) {
                j = bookedTerminal.generation;
            }
            return bookedTerminal.copy(str, j);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTranscriptionId() {
            return this.transcriptionId;
        }

        /* renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final BookedTerminal copy(String transcriptionId, long generation) {
            transcriptionId.getClass();
            return new BookedTerminal(transcriptionId, generation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookedTerminal)) {
                return false;
            }
            BookedTerminal bookedTerminal = (BookedTerminal) other;
            return Intrinsics.m14858c(this.transcriptionId, bookedTerminal.transcriptionId) && this.generation == bookedTerminal.generation;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final String getTranscriptionId() {
            return this.transcriptionId;
        }

        public int hashCode() {
            return Long.hashCode(this.generation) + (this.transcriptionId.hashCode() * 31);
        }

        public String toString() {
            return "BookedTerminal(transcriptionId=" + this.transcriptionId + ", generation=" + this.generation + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationAttemptRegistry$Transition;", "", bw6.ADOPT_FAILED_SUPERSEDED, "Lcom/wispr/flowapp/sentry/DictationAttempt;", "started", "<init>", "(Lcom/wispr/flowapp/sentry/DictationAttempt;Lcom/wispr/flowapp/sentry/DictationAttempt;)V", "getSuperseded", "()Lcom/wispr/flowapp/sentry/DictationAttempt;", "getStarted", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Transition {
        public static final int $stable;
        private final DictationAttempt started;
        private final DictationAttempt superseded;

        static {
            int i = AudioAfterCommit.$stable;
            int i2 = TelemetryGateSnapshot.$stable;
            $stable = i | i | i2 | i2;
        }

        public Transition(DictationAttempt dictationAttempt, DictationAttempt dictationAttempt2) {
            dictationAttempt2.getClass();
            this.superseded = dictationAttempt;
            this.started = dictationAttempt2;
        }

        public static /* synthetic */ Transition copy$default(Transition transition, DictationAttempt dictationAttempt, DictationAttempt dictationAttempt2, int i, Object obj) {
            if ((i & 1) != 0) {
                dictationAttempt = transition.superseded;
            }
            if ((i & 2) != 0) {
                dictationAttempt2 = transition.started;
            }
            return transition.copy(dictationAttempt, dictationAttempt2);
        }

        /* renamed from: component1, reason: from getter */
        public final DictationAttempt getSuperseded() {
            return this.superseded;
        }

        /* renamed from: component2, reason: from getter */
        public final DictationAttempt getStarted() {
            return this.started;
        }

        public final Transition copy(DictationAttempt superseded, DictationAttempt started) {
            started.getClass();
            return new Transition(superseded, started);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Transition)) {
                return false;
            }
            Transition transition = (Transition) other;
            return Intrinsics.m14858c(this.superseded, transition.superseded) && Intrinsics.m14858c(this.started, transition.started);
        }

        public final DictationAttempt getStarted() {
            return this.started;
        }

        public final DictationAttempt getSuperseded() {
            return this.superseded;
        }

        public int hashCode() {
            DictationAttempt dictationAttempt = this.superseded;
            return this.started.hashCode() + ((dictationAttempt == null ? 0 : dictationAttempt.hashCode()) * 31);
        }

        public String toString() {
            return "Transition(superseded=" + this.superseded + ", started=" + this.started + ")";
        }
    }

    public DictationAttemptRegistry(Function0<String> function0) {
        function0.getClass();
        this.newAttemptId = function0;
        this.current = new AtomicReference<>(null);
        this.generations = new AtomicLong(0L);
        this.lastBooked = new AtomicReference<>(null);
    }

    public static /* synthetic */ Transition begin$default(DictationAttemptRegistry dictationAttemptRegistry, TelemetryGateSnapshot telemetryGateSnapshot, boolean z, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return dictationAttemptRegistry.begin(telemetryGateSnapshot, z, l);
    }

    public static /* synthetic */ boolean hasUnbookedAttempt$default(DictationAttemptRegistry dictationAttemptRegistry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return dictationAttemptRegistry.hasUnbookedAttempt(str);
    }

    private final boolean isDurableDuplicate(String transcriptionId) {
        BookedTerminal bookedTerminal = this.lastBooked.get();
        if (bookedTerminal == null || !Intrinsics.m14858c(bookedTerminal.getTranscriptionId(), transcriptionId)) {
            return false;
        }
        DictationAttempt dictationAttempt = this.current.get();
        return dictationAttempt == null || !dictationAttempt.isRetry() || dictationAttempt.getGeneration() <= bookedTerminal.getGeneration();
    }

    public final Transition begin(TelemetryGateSnapshot gate, boolean isRetry, Long startElapsedMs) {
        gate.getClass();
        DictationAttempt dictationAttempt = new DictationAttempt((String) this.newAttemptId.invoke(), this.generations.incrementAndGet(), gate, null, startElapsedMs, null, null, false, false, null, isRetry, null, null, null, null, null, 64488, null);
        return new Transition(this.current.getAndSet(dictationAttempt), dictationAttempt);
    }

    public final TerminalBooking bookTerminal(String transcriptionId) {
        DictationAttempt dictationAttempt;
        if (transcriptionId != null && isDurableDuplicate(transcriptionId)) {
            return TerminalBooking.ALREADY_BOOKED;
        }
        do {
            dictationAttempt = this.current.get();
            if (dictationAttempt != null && dictationAttempt.owns(transcriptionId)) {
                if (dictationAttempt.getTerminalBooked()) {
                    return TerminalBooking.ALREADY_BOOKED;
                }
            }
            return TerminalBooking.NOT_OWNED;
        } while (!this.current.compareAndSet(dictationAttempt, DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, true, false, null, false, null, null, null, null, null, 65407, null)));
        if (transcriptionId != null) {
            this.lastBooked.set(new BookedTerminal(transcriptionId, dictationAttempt.getGeneration()));
        }
        return TerminalBooking.BOOKED;
    }

    public final void clear() {
        this.current.set(null);
    }

    public final DictationFailureReason consumePendingFailureReason() {
        DictationAttempt dictationAttempt;
        DictationFailureReason pendingFailureReason;
        do {
            dictationAttempt = this.current.get();
            if (dictationAttempt == null || (pendingFailureReason = dictationAttempt.getPendingFailureReason()) == null) {
                return null;
            }
        } while (!this.current.compareAndSet(dictationAttempt, DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, false, false, null, false, null, null, null, null, null, 65471, null)));
        return pendingFailureReason;
    }

    public final Long consumeStartStamp() {
        DictationAttempt dictationAttempt;
        Long startElapsedMs;
        do {
            dictationAttempt = this.current.get();
            if (dictationAttempt == null || (startElapsedMs = dictationAttempt.getStartElapsedMs()) == null) {
                return null;
            }
        } while (!this.current.compareAndSet(dictationAttempt, DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, false, false, null, false, null, null, null, null, null, 65519, null)));
        return startElapsedMs;
    }

    public final Long consumeStopStamp() {
        DictationAttempt dictationAttempt;
        Long stopElapsedMs;
        do {
            dictationAttempt = this.current.get();
            if (dictationAttempt == null || (stopElapsedMs = dictationAttempt.getStopElapsedMs()) == null) {
                return null;
            }
        } while (!this.current.compareAndSet(dictationAttempt, DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, false, false, null, false, null, null, null, null, null, 65503, null)));
        return stopElapsedMs;
    }

    public final boolean hasUnbookedAttempt(String transcriptionId) {
        DictationAttempt dictationAttempt = this.current.get();
        return (dictationAttempt == null || dictationAttempt.getTerminalBooked() || !dictationAttempt.owns(transcriptionId)) ? false : true;
    }

    public final String instantStartArmFor(String transcriptionId) {
        DictationAttempt dictationAttempt = this.current.get();
        if (dictationAttempt != null) {
            if (!dictationAttempt.owns(transcriptionId)) {
                dictationAttempt = null;
            }
            if (dictationAttempt != null) {
                return dictationAttempt.getInstantStartArm();
            }
        }
        return null;
    }

    public final void markConcluded(long generation) {
        DictationAttempt dictationAttempt;
        do {
            dictationAttempt = this.current.get();
            if (dictationAttempt == null || dictationAttempt.getGeneration() != generation) {
                return;
            }
        } while (!this.current.compareAndSet(dictationAttempt, DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, true, false, null, false, null, null, null, null, null, 65407, null)));
        String transcriptionId = dictationAttempt.getTranscriptionId();
        if (transcriptionId != null) {
            this.lastBooked.set(new BookedTerminal(transcriptionId, dictationAttempt.getGeneration()));
        }
    }

    public final DictationAttempt peek() {
        return this.current.get();
    }

    public final DictationAttempt update(Function1<? super DictationAttempt, DictationAttempt> block) {
        DictationAttempt dictationAttempt;
        DictationAttempt dictationAttempt2;
        block.getClass();
        do {
            dictationAttempt = this.current.get();
            if (dictationAttempt == null) {
                return null;
            }
            dictationAttempt2 = (DictationAttempt) block.invoke(dictationAttempt);
        } while (!this.current.compareAndSet(dictationAttempt, dictationAttempt2));
        return dictationAttempt2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DictationAttemptRegistry() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ DictationAttemptRegistry(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new qy0(14) : function0);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationCancellationReason.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationCancellationReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "USER_ACTION_STOP", "EMPTY_RECORDING", "LONG_INITIALIZATION", "OVERLAY_HIDDEN", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationCancellationReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DictationCancellationReason[] $VALUES;
    private final String key;
    public static final DictationCancellationReason USER_ACTION_STOP = new DictationCancellationReason("USER_ACTION_STOP", 0, "user_action_stop");
    public static final DictationCancellationReason EMPTY_RECORDING = new DictationCancellationReason("EMPTY_RECORDING", 1, "empty_recording");
    public static final DictationCancellationReason LONG_INITIALIZATION = new DictationCancellationReason("LONG_INITIALIZATION", 2, "long_initialization");
    public static final DictationCancellationReason OVERLAY_HIDDEN = new DictationCancellationReason("OVERLAY_HIDDEN", 3, "overlay_hidden");

    private static final /* synthetic */ DictationCancellationReason[] $values() {
        return new DictationCancellationReason[]{USER_ACTION_STOP, EMPTY_RECORDING, LONG_INITIALIZATION, OVERLAY_HIDDEN};
    }

    static {
        DictationCancellationReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DictationCancellationReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DictationCancellationReason valueOf(String str) {
        return (DictationCancellationReason) Enum.valueOf(DictationCancellationReason.class, str);
    }

    public static DictationCancellationReason[] values() {
        return (DictationCancellationReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationFailureReason.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationFailureReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "PROCESSING_TIMEOUT", "TRANSCRIPTION_ERROR", "SESSION_UNENDED", "SERVICE_DESTROYED", "START_ABORTED", "EXCESSIVE_DURATION_ERROR", "AUDIO_CAPTURE_ERROR", "NETWORK_ERROR", "CLIENT_STATE_ERROR", "INSERTION_ERROR", "TERMINAL_MISSING", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationFailureReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DictationFailureReason[] $VALUES;
    private final String key;
    public static final DictationFailureReason PROCESSING_TIMEOUT = new DictationFailureReason("PROCESSING_TIMEOUT", 0, "processing_timeout");
    public static final DictationFailureReason TRANSCRIPTION_ERROR = new DictationFailureReason("TRANSCRIPTION_ERROR", 1, "transcription_error");
    public static final DictationFailureReason SESSION_UNENDED = new DictationFailureReason("SESSION_UNENDED", 2, "session_unended");
    public static final DictationFailureReason SERVICE_DESTROYED = new DictationFailureReason("SERVICE_DESTROYED", 3, "service_destroyed");
    public static final DictationFailureReason START_ABORTED = new DictationFailureReason("START_ABORTED", 4, "start_aborted");
    public static final DictationFailureReason EXCESSIVE_DURATION_ERROR = new DictationFailureReason("EXCESSIVE_DURATION_ERROR", 5, "excessive_duration_error");
    public static final DictationFailureReason AUDIO_CAPTURE_ERROR = new DictationFailureReason("AUDIO_CAPTURE_ERROR", 6, "audio_capture_error");
    public static final DictationFailureReason NETWORK_ERROR = new DictationFailureReason("NETWORK_ERROR", 7, "network_error");
    public static final DictationFailureReason CLIENT_STATE_ERROR = new DictationFailureReason("CLIENT_STATE_ERROR", 8, "client_state_error");
    public static final DictationFailureReason INSERTION_ERROR = new DictationFailureReason("INSERTION_ERROR", 9, "insertion_error");
    public static final DictationFailureReason TERMINAL_MISSING = new DictationFailureReason("TERMINAL_MISSING", 10, "terminal_missing");

    private static final /* synthetic */ DictationFailureReason[] $values() {
        return new DictationFailureReason[]{PROCESSING_TIMEOUT, TRANSCRIPTION_ERROR, SESSION_UNENDED, SERVICE_DESTROYED, START_ABORTED, EXCESSIVE_DURATION_ERROR, AUDIO_CAPTURE_ERROR, NETWORK_ERROR, CLIENT_STATE_ERROR, INSERTION_ERROR, TERMINAL_MISSING};
    }

    static {
        DictationFailureReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DictationFailureReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DictationFailureReason valueOf(String str) {
        return (DictationFailureReason) Enum.valueOf(DictationFailureReason.class, str);
    }

    public static DictationFailureReason[] values() {
        return (DictationFailureReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationGestureSuppressionReason.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationGestureSuppressionReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DEBOUNCE_PTT", "DEBOUNCE_POPO", "RETRY_IN_FLIGHT", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationGestureSuppressionReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DictationGestureSuppressionReason[] $VALUES;
    private final String key;
    public static final DictationGestureSuppressionReason DEBOUNCE_PTT = new DictationGestureSuppressionReason("DEBOUNCE_PTT", 0, "debounce_ptt");
    public static final DictationGestureSuppressionReason DEBOUNCE_POPO = new DictationGestureSuppressionReason("DEBOUNCE_POPO", 1, "debounce_popo");
    public static final DictationGestureSuppressionReason RETRY_IN_FLIGHT = new DictationGestureSuppressionReason("RETRY_IN_FLIGHT", 2, "retry_in_flight");

    private static final /* synthetic */ DictationGestureSuppressionReason[] $values() {
        return new DictationGestureSuppressionReason[]{DEBOUNCE_PTT, DEBOUNCE_POPO, RETRY_IN_FLIGHT};
    }

    static {
        DictationGestureSuppressionReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DictationGestureSuppressionReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DictationGestureSuppressionReason valueOf(String str) {
        return (DictationGestureSuppressionReason) Enum.valueOf(DictationGestureSuppressionReason.class, str);
    }

    public static DictationGestureSuppressionReason[] values() {
        return (DictationGestureSuppressionReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationJourneyLog.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.supabase.EncryptedSupabaseSessionManager;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.AbstractC3159y3;
import io.sentry.C2599a4;
import io.sentry.C2810b4;
import io.sentry.SentryLogLevel;
import io.sentry.logger.C2957g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.Intrinsics;
import p000.bw6;
import p000.db0;
import p000.ok0;
import p000.qm1;
import p000.ra0;
import p000.um3;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0093\u0001\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005Jw\u0010\u001f\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationJourneyLog;", "", "<init>", "()V", "MESSAGE", "", "STORM_WINDOW_MS", "", "caps", "", "Lcom/wispr/flowapp/sentry/DictationJourneyLog$NodeGroup;", "Lcom/wispr/flowapp/sentry/TelemetryStormCap;", "groupOf", "node", "Lcom/wispr/flowapp/sentry/JourneyNode;", "buildAttributes", EncryptedSupabaseSessionManager.LEGACY_UNSCOPED_KEY, "Lcom/wispr/flowapp/sentry/SessionInfo;", "deviceManufacturer", "androidVersion", AuthSignalTelemetry.C1705a.OUTCOME, "reason", "context", "Lcom/wispr/flowapp/sentry/JourneyContext;", "latencyMs", "elapsedMs", "seq", "extra", "(Lcom/wispr/flowapp/sentry/JourneyNode;Lcom/wispr/flowapp/sentry/SessionInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flowapp/sentry/JourneyContext;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)Ljava/util/Map;", "levelFor", "Lio/sentry/SentryLogLevel;", "emit", "", "(Lcom/wispr/flowapp/sentry/JourneyNode;Lcom/wispr/flowapp/sentry/SessionInfo;Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flowapp/sentry/JourneyContext;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)V", "NodeGroup", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationJourneyLog {
    public static final int $stable = 0;
    public static final DictationJourneyLog INSTANCE = new DictationJourneyLog();
    private static final String MESSAGE = "flow_journey_node";
    private static final long STORM_WINDOW_MS = 60000;
    private static final Map<NodeGroup, TelemetryStormCap> caps;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationJourneyLog$NodeGroup;", "", "tag", "", "capPerWindow", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getTag", "()Ljava/lang/String;", "getCapPerWindow", "()I", "BUBBLE", "GESTURE", "TERMINAL", "AFTER_COMMIT", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class NodeGroup {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ NodeGroup[] $VALUES;
        private final int capPerWindow;
        private final String tag;
        public static final NodeGroup BUBBLE = new NodeGroup("BUBBLE", 0, "bubble", 120);
        public static final NodeGroup GESTURE = new NodeGroup("GESTURE", 1, "gesture", 60);
        public static final NodeGroup TERMINAL = new NodeGroup("TERMINAL", 2, bw6.TERMINAL, 60);
        public static final NodeGroup AFTER_COMMIT = new NodeGroup("AFTER_COMMIT", 3, "after_commit", 60);

        private static final /* synthetic */ NodeGroup[] $values() {
            return new NodeGroup[]{BUBBLE, GESTURE, TERMINAL, AFTER_COMMIT};
        }

        static {
            NodeGroup[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private NodeGroup(String str, int i, String str2, int i2) {
            this.tag = str2;
            this.capPerWindow = i2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static NodeGroup valueOf(String str) {
            return (NodeGroup) Enum.valueOf(NodeGroup.class, str);
        }

        public static NodeGroup[] values() {
            return (NodeGroup[]) $VALUES.clone();
        }

        public final int getCapPerWindow() {
            return this.capPerWindow;
        }

        public final String getTag() {
            return this.tag;
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JourneyNode.values().length];
            try {
                iArr[JourneyNode.BUBBLE_VISIBILITY_OUTCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JourneyNode.DICTATION_ATTEMPTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JourneyNode.DICTATION_REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JourneyNode.DICTATION_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[JourneyNode.DICTATION_STOPPED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[JourneyNode.AUDIO_AFTER_COMMIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[JourneyNode.DICTATION_TERMINAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[JourneyNode.TEXT_INSERTION_OUTCOME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        qm1 entries = NodeGroup.getEntries();
        int m19855a = um3.m19855a(ok0.m17613p(entries, 10));
        if (m19855a < 16) {
            m19855a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m19855a);
        for (Object obj : entries) {
            linkedHashMap.put(obj, new TelemetryStormCap(60000L, ((NodeGroup) obj).getCapPerWindow(), null, 4, null));
        }
        caps = linkedHashMap;
    }

    private DictationJourneyLog() {
    }

    private final NodeGroup groupOf(JourneyNode node) {
        switch (WhenMappings.$EnumSwitchMapping$0[node.ordinal()]) {
            case 1:
                return NodeGroup.BUBBLE;
            case 2:
            case 3:
            case 4:
            case 5:
                return NodeGroup.GESTURE;
            case 6:
                return NodeGroup.AFTER_COMMIT;
            case 7:
            case 8:
                return NodeGroup.TERMINAL;
            default:
                ra0.m18540d();
                return null;
        }
    }

    public final Map<String, String> buildAttributes(JourneyNode node, SessionInfo session, String deviceManufacturer, String androidVersion, String outcome, String reason, JourneyContext context, Long latencyMs, Long elapsedMs, Long seq, Map<String, String> extra) {
        node.getClass();
        session.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        context.getClass();
        extra.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("node", node.getKey());
        if (outcome != null) {
        }
        if (reason != null) {
        }
        String attemptId = context.getAttemptId();
        if (attemptId != null) {
        }
        String transcriptionId = context.getTranscriptionId();
        if (transcriptionId != null) {
        }
        String opportunityId = context.getOpportunityId();
        if (opportunityId != null) {
        }
        String packageName = context.getPackageName();
        if (packageName != null) {
        }
        String flowState = context.getFlowState();
        if (flowState != null) {
        }
        String serverRegion = context.getServerRegion();
        if (serverRegion != null) {
        }
        String repairState = context.getRepairState();
        if (repairState != null) {
        }
        if (latencyMs != null) {
        }
        if (elapsedMs != null) {
        }
        if (seq != null) {
        }
        String anonymizedUserId = session.getAnonymizedUserId();
        if (anonymizedUserId != null) {
        }
        mapBuilder.put("app_version", session.getAppVersion());
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("android_version", androidVersion);
        mapBuilder.put("is_internal_user", String.valueOf(session.isInternalUser()));
        for (Map.Entry<String, String> entry : extra.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!mapBuilder.containsKey(key)) {
                mapBuilder.put(key, value);
            }
        }
        return mapBuilder.m14824b();
    }

    public final void emit(JourneyNode node, SessionInfo session, String outcome, String reason, JourneyContext context, Long latencyMs, Long elapsedMs, Long seq, Map<String, String> extra) {
        node.getClass();
        session.getClass();
        context.getClass();
        extra.getClass();
        try {
            String str = Build.MANUFACTURER;
            String valueOf = String.valueOf(Build.VERSION.SDK_INT);
            NodeGroup groupOf = groupOf(node);
            if (!((TelemetryStormCap) C3248c.m14836d(caps, groupOf)).admit()) {
                DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
                String tag = groupOf.getTag();
                str.getClass();
                dictationMetrics.emitJourneyLogOverflow(tag, str, valueOf, session.getAppVersion(), session.isInternalUser());
                return;
            }
            str.getClass();
            Map<String, String> buildAttributes = buildAttributes(node, session, str, valueOf, outcome, reason, context, latencyMs, elapsedMs, seq, extra);
            ArrayList arrayList = new ArrayList(buildAttributes.size());
            for (Map.Entry<String, String> entry : buildAttributes.entrySet()) {
                arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
            }
            C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
            AbstractC3159y3.m13850k().mo13625e(levelFor(node, outcome), C2957g.m13635a(C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length))), MESSAGE, new Object[0]);
        } catch (Exception e) {
            db0.m9174x("journey log emit failed: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
        }
    }

    public final SentryLogLevel levelFor(JourneyNode node, String outcome) {
        node.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[node.ordinal()]) {
            case 1:
                return Intrinsics.m14858c(outcome, "shown") ? SentryLogLevel.INFO : SentryLogLevel.WARN;
            case 2:
            case 4:
            case 5:
                return SentryLogLevel.INFO;
            case 3:
                return SentryLogLevel.WARN;
            case 6:
                return SentryLogLevel.WARN;
            case 7:
            case 8:
                return Intrinsics.m14858c(outcome, "success") ? SentryLogLevel.INFO : SentryLogLevel.WARN;
            default:
                ra0.m18540d();
                return null;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationLifecycleEvent.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationLifecycleEvent;", "", "spanOperation", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSpanOperation", "()Ljava/lang/String;", "SERVICE_CREATED", "TEXT_FIELD_FOCUSED", "BUBBLE_VISIBILITY_OUTCOME", "FOCUS_CLEARED", "DICTATION_ATTEMPTED", "DICTATION_REJECTED", "DICTATION_CANCELLED", "DICTATION_FAILURE", "MIC_ACQUISITION", "AUDIO_SILENCE_DETECTED", "DICTATION_STARTED", "DICTATION_STOPPED", "TRANSCRIPTION_ERROR", "POST_SUBMISSION_ERROR", "INSERT_TEXT_ERROR", "PASTE_ERROR", "SERVICE_DESTROYED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationLifecycleEvent {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DictationLifecycleEvent[] $VALUES;
    private final String spanOperation;
    public static final DictationLifecycleEvent SERVICE_CREATED = new DictationLifecycleEvent("SERVICE_CREATED", 0, "service.created");
    public static final DictationLifecycleEvent TEXT_FIELD_FOCUSED = new DictationLifecycleEvent("TEXT_FIELD_FOCUSED", 1, "ui.text_field_focused");
    public static final DictationLifecycleEvent BUBBLE_VISIBILITY_OUTCOME = new DictationLifecycleEvent("BUBBLE_VISIBILITY_OUTCOME", 2, "ui.bubble_visibility_outcome");
    public static final DictationLifecycleEvent FOCUS_CLEARED = new DictationLifecycleEvent("FOCUS_CLEARED", 3, "ui.focus_cleared");
    public static final DictationLifecycleEvent DICTATION_ATTEMPTED = new DictationLifecycleEvent("DICTATION_ATTEMPTED", 4, "dictation.attempted");
    public static final DictationLifecycleEvent DICTATION_REJECTED = new DictationLifecycleEvent("DICTATION_REJECTED", 5, "dictation.rejected");
    public static final DictationLifecycleEvent DICTATION_CANCELLED = new DictationLifecycleEvent("DICTATION_CANCELLED", 6, "dictation.cancelled");
    public static final DictationLifecycleEvent DICTATION_FAILURE = new DictationLifecycleEvent("DICTATION_FAILURE", 7, "dictation.failure");
    public static final DictationLifecycleEvent MIC_ACQUISITION = new DictationLifecycleEvent("MIC_ACQUISITION", 8, "dictation.mic_acquisition");
    public static final DictationLifecycleEvent AUDIO_SILENCE_DETECTED = new DictationLifecycleEvent("AUDIO_SILENCE_DETECTED", 9, "dictation.audio_silence_detected");
    public static final DictationLifecycleEvent DICTATION_STARTED = new DictationLifecycleEvent("DICTATION_STARTED", 10, "dictation.started");
    public static final DictationLifecycleEvent DICTATION_STOPPED = new DictationLifecycleEvent("DICTATION_STOPPED", 11, "dictation.stopped");
    public static final DictationLifecycleEvent TRANSCRIPTION_ERROR = new DictationLifecycleEvent("TRANSCRIPTION_ERROR", 12, "dictation.transcription_error");
    public static final DictationLifecycleEvent POST_SUBMISSION_ERROR = new DictationLifecycleEvent("POST_SUBMISSION_ERROR", 13, "dictation.post_submission_error");
    public static final DictationLifecycleEvent INSERT_TEXT_ERROR = new DictationLifecycleEvent("INSERT_TEXT_ERROR", 14, "dictation.insert_text_error");
    public static final DictationLifecycleEvent PASTE_ERROR = new DictationLifecycleEvent("PASTE_ERROR", 15, "dictation.paste_error");
    public static final DictationLifecycleEvent SERVICE_DESTROYED = new DictationLifecycleEvent("SERVICE_DESTROYED", 16, "service.destroyed");

    private static final /* synthetic */ DictationLifecycleEvent[] $values() {
        return new DictationLifecycleEvent[]{SERVICE_CREATED, TEXT_FIELD_FOCUSED, BUBBLE_VISIBILITY_OUTCOME, FOCUS_CLEARED, DICTATION_ATTEMPTED, DICTATION_REJECTED, DICTATION_CANCELLED, DICTATION_FAILURE, MIC_ACQUISITION, AUDIO_SILENCE_DETECTED, DICTATION_STARTED, DICTATION_STOPPED, TRANSCRIPTION_ERROR, POST_SUBMISSION_ERROR, INSERT_TEXT_ERROR, PASTE_ERROR, SERVICE_DESTROYED};
    }

    static {
        DictationLifecycleEvent[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DictationLifecycleEvent(String str, int i, String str2) {
        this.spanOperation = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DictationLifecycleEvent valueOf(String str) {
        return (DictationLifecycleEvent) Enum.valueOf(DictationLifecycleEvent.class, str);
    }

    public static DictationLifecycleEvent[] values() {
        return (DictationLifecycleEvent[]) $VALUES.clone();
    }

    public final String getSpanOperation() {
        return this.spanOperation;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationMetrics.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AuthSignalTelemetry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J&\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J&\u0010'\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J.\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J2\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J&\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020.2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J2\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010-\u001a\u00020.2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J.\u00100\u001a\u00020 2\u0006\u0010-\u001a\u0002012\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J:\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010-\u001a\u0002012\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J&\u00104\u001a\u00020 2\u0006\u0010-\u001a\u0002052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J2\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010-\u001a\u0002052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J.\u00107\u001a\u00020 2\u0006\u0010-\u001a\u0002082\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J:\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010-\u001a\u0002082\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J>\u0010:\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010>\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005JB\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010>\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J.\u0010@\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010A\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J6\u0010B\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020%2\u0006\u00102\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J\u001e\u0010E\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J*\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J:\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020%2\u0006\u00102\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J&\u0010H\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010A\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J&\u0010I\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010A\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J2\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010A\u001a\u00020%2\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J\u0016\u0010K\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J\"\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J6\u0010M\u001a\u00020 2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J.\u0010P\u001a\u00020 2\u0006\u0010Q\u001a\u00020R2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J.\u0010S\u001a\u00020 2\u0006\u0010Q\u001a\u00020<2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J6\u0010T\u001a\u00020 2\u0006\u0010U\u001a\u00020V2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J.\u0010W\u001a\u00020 2\u0006\u0010X\u001a\u00020<2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J6\u0010Z\u001a\u00020 2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J6\u0010[\u001a\u00020 2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u00102\u001a\u00020\u0005J&\u0010\\\u001a\u00020 2\u0006\u0010-\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J2\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010-\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J\u001e\u0010^\u001a\u00020 2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J*\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J.\u0010`\u001a\u00020 2\u0006\u0010a\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%J4\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050+2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\bd\u0012\b\be\u0012\u0004\b\u0003\u0010\u0002¨\u0006c"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationMetrics;", "", "<init>", "()V", "METRIC_ATTEMPTED", "", "METRIC_STOPPED", "METRIC_SUCCESS", "METRIC_JOURNEY_LOG_OVERFLOW", "METRIC_REJECTED", "METRIC_CANCELLED", "METRIC_GESTURE_SUPPRESSED", "METRIC_FAILURE", "METRIC_LATENCY", "METRIC_MIC_ACQUISITION_LATENCY", "METRIC_TAP_TO_MIC_LATENCY", "METRIC_CONTEXT_CAPTURE_DROPPED", "METRIC_MIC_ACQUISITION_SUCCESS", "METRIC_MIC_ACQUISITION_FAILURE", "METRIC_AUDIO_SILENCE_DETECTED", "METRIC_SERVER_STATUS", "METRIC_AUDIO_TAIL_DROPPED_BYTES", "METRIC_AUDIO_UNSENT_BYTES", "METRIC_AUDIO_SENT_RATIO", "METRIC_HEAD_SILENCE_MS", "METRIC_EARLY_MIC_DISCARDED", "METRIC_SIGNIN_GATE_EVAL", "METRIC_STREAM_ABANDONED", "METRIC_STREAM_DEGRADED", "METRIC_HTTP_FALLBACK", "HTTP_FALLBACK_RESULT_DROPPED", "emitAttempted", "", "deviceManufacturer", "androidVersion", DeviceDimensionProvider.KEY_APP_VERSION, "isInternalUser", "", "emitStopped", "emitSuccess", "emitJourneyLogOverflow", "nodeGroup", "buildVersionedTags", "", "emitRejected", "reason", "Lcom/wispr/flowapp/sentry/DictationRejectionReason;", "buildRejectedTags", "emitCancelled", "Lcom/wispr/flowapp/sentry/DictationCancellationReason;", "instantStart", "buildCancelledTags", "emitGestureSuppressed", "Lcom/wispr/flowapp/sentry/DictationGestureSuppressionReason;", "buildGestureSuppressedTags", "emitFailure", "Lcom/wispr/flowapp/sentry/DictationFailureReason;", "buildFailureTags", "emitLatency", "latencyMs", "", "serverRegion", "isFallback", "buildLatencyTags", "emitMicAcquisitionLatency", "isBluetooth", "emitTapToMicLatency", "variant", "contextAwarenessEnabled", "emitContextCaptureDropped", "buildContextCaptureDroppedTags", "buildTapToMicTags", "emitMicAcquisitionSuccess", "emitMicAcquisitionFailure", "buildMicTags", "emitAudioSilenceDetected", "buildAudioSilenceTags", "emitServerStatus", "status", AuthSignalTelemetry.C1705a.ARM, "emitAudioTailDroppedBytes", "bytes", "", "emitAudioUnsentBytes", "emitAudioSentRatio", "ratio", "", "emitHeadSilenceMs", "headSilenceMs", "startLatencyVariant", "emitStreamAbandoned", "emitStreamDegraded", "emitEarlyMicDiscarded", "buildEarlyMicDiscardedTags", "emitSignInGateEval", "buildSignInGateEvalTags", "emitHttpFallbackOutcome", "result", "buildReliabilityTags", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationMetrics {
    public static final int $stable = 0;
    public static final String HTTP_FALLBACK_RESULT_DROPPED = "dropped";
    public static final DictationMetrics INSTANCE = new DictationMetrics();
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

    private DictationMetrics() {
    }

    private final Map<String, String> buildReliabilityTags(String arm, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put(AuthSignalTelemetry.C1705a.ARM, arm);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildAudioSilenceTags(String deviceManufacturer, boolean isInternalUser) {
        deviceManufacturer.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildCancelledTags(DictationCancellationReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        instantStart.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("cancellation_reason", reason.getKey());
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        mapBuilder.put("instant_start", instantStart);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildContextCaptureDroppedTags(String deviceManufacturer, String variant, boolean isInternalUser) {
        deviceManufacturer.getClass();
        variant.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("variant", variant);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildEarlyMicDiscardedTags(String reason, String instantStart, String deviceManufacturer, boolean isInternalUser) {
        reason.getClass();
        instantStart.getClass();
        deviceManufacturer.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("reason", reason);
        mapBuilder.put("instant_start", instantStart);
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildFailureTags(DictationFailureReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        instantStart.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("failure_reason", reason.getKey());
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        mapBuilder.put("instant_start", instantStart);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildGestureSuppressedTags(DictationGestureSuppressionReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("suppression_reason", reason.getKey());
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildLatencyTags(String deviceManufacturer, String serverRegion, String appVersion, boolean isInternalUser, boolean isFallback, String instantStart) {
        deviceManufacturer.getClass();
        serverRegion.getClass();
        appVersion.getClass();
        instantStart.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("server_region", serverRegion);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        mapBuilder.put("is_fallback", String.valueOf(isFallback));
        mapBuilder.put("instant_start", instantStart);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildMicTags(String deviceManufacturer, boolean isBluetooth, boolean isInternalUser, String instantStart) {
        deviceManufacturer.getClass();
        instantStart.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("is_bluetooth", String.valueOf(isBluetooth));
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        mapBuilder.put("instant_start", instantStart);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildRejectedTags(DictationRejectionReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("rejection_reason", reason.getKey());
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildSignInGateEvalTags(String arm, String deviceManufacturer, boolean isInternalUser) {
        arm.getClass();
        deviceManufacturer.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AuthSignalTelemetry.C1705a.ARM, arm);
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildTapToMicTags(String deviceManufacturer, String variant, boolean contextAwarenessEnabled, String instantStart, boolean isInternalUser) {
        deviceManufacturer.getClass();
        variant.getClass();
        instantStart.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("variant", variant);
        mapBuilder.put("context_awareness_enabled", String.valueOf(contextAwarenessEnabled));
        mapBuilder.put("instant_start", instantStart);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildVersionedTags(String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("android_version", androidVersion);
        mapBuilder.put("app_version", appVersion);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final void emitAttempted(String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        xp5.m20991w(deviceManufacturer, androidVersion, appVersion);
        SentryStandardTagsKt.emitSentryCount(METRIC_ATTEMPTED, buildVersionedTags(deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitAudioSentRatio(double ratio, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        AbstractC2387g.m11504z(arm, deviceManufacturer, appVersion, instantStart);
        SentryStandardTagsKt.emitSentryDistribution(METRIC_AUDIO_SENT_RATIO, ratio, C3248c.m14843k(new Pair("instant_start", instantStart), buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser)));
    }

    public final void emitAudioSilenceDetected(String deviceManufacturer, boolean isInternalUser) {
        deviceManufacturer.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_AUDIO_SILENCE_DETECTED, buildAudioSilenceTags(deviceManufacturer, isInternalUser));
    }

    public final void emitAudioTailDroppedBytes(int bytes, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        xp5.m20991w(arm, deviceManufacturer, appVersion);
        SentryStandardTagsKt.emitSentryDistribution(METRIC_AUDIO_TAIL_DROPPED_BYTES, bytes, buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser));
    }

    public final void emitAudioUnsentBytes(long bytes, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        xp5.m20991w(arm, deviceManufacturer, appVersion);
        SentryStandardTagsKt.emitSentryDistribution(METRIC_AUDIO_UNSENT_BYTES, bytes, buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser));
    }

    public final void emitCancelled(DictationCancellationReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        instantStart.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_CANCELLED, buildCancelledTags(reason, deviceManufacturer, appVersion, isInternalUser, instantStart));
    }

    public final void emitContextCaptureDropped(String deviceManufacturer, String variant, boolean isInternalUser) {
        deviceManufacturer.getClass();
        variant.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_CONTEXT_CAPTURE_DROPPED, buildContextCaptureDroppedTags(deviceManufacturer, variant, isInternalUser));
    }

    public final void emitEarlyMicDiscarded(String reason, String instantStart, String deviceManufacturer, boolean isInternalUser) {
        xp5.m20991w(reason, instantStart, deviceManufacturer);
        SentryStandardTagsKt.emitSentryCount(METRIC_EARLY_MIC_DISCARDED, buildEarlyMicDiscardedTags(reason, instantStart, deviceManufacturer, isInternalUser));
    }

    public final void emitFailure(DictationFailureReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        instantStart.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_FAILURE, buildFailureTags(reason, deviceManufacturer, appVersion, isInternalUser, instantStart));
    }

    public final void emitGestureSuppressed(DictationGestureSuppressionReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_GESTURE_SUPPRESSED, buildGestureSuppressedTags(reason, deviceManufacturer, appVersion, isInternalUser));
    }

    public final void emitHeadSilenceMs(long headSilenceMs, String startLatencyVariant, String deviceManufacturer, boolean isInternalUser, String instantStart) {
        xp5.m20991w(startLatencyVariant, deviceManufacturer, instantStart);
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("variant", startLatencyVariant);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        mapBuilder.put("instant_start", instantStart);
        SentryStandardTagsKt.emitSentryDistribution(METRIC_HEAD_SILENCE_MS, headSilenceMs, mapBuilder.m14824b());
    }

    public final void emitHttpFallbackOutcome(String result, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11504z(result, arm, deviceManufacturer, appVersion);
        SentryStandardTagsKt.emitSentryCount(METRIC_HTTP_FALLBACK, C3248c.m14843k(new Pair("result", result), buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser)));
    }

    public final void emitJourneyLogOverflow(String nodeGroup, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        nodeGroup.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("node_group", nodeGroup);
        mapBuilder.putAll(INSTANCE.buildVersionedTags(deviceManufacturer, androidVersion, appVersion, isInternalUser));
        SentryStandardTagsKt.emitSentryCount(METRIC_JOURNEY_LOG_OVERFLOW, mapBuilder.m14824b());
    }

    public final void emitLatency(long latencyMs, String deviceManufacturer, String serverRegion, String appVersion, boolean isInternalUser, boolean isFallback, String instantStart) {
        AbstractC2387g.m11504z(deviceManufacturer, serverRegion, appVersion, instantStart);
        SentryStandardTagsKt.emitSentryDistribution(METRIC_LATENCY, latencyMs, buildLatencyTags(deviceManufacturer, serverRegion, appVersion, isInternalUser, isFallback, instantStart));
    }

    public final void emitMicAcquisitionFailure(String deviceManufacturer, boolean isBluetooth, boolean isInternalUser, String instantStart) {
        deviceManufacturer.getClass();
        instantStart.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_MIC_ACQUISITION_FAILURE, buildMicTags(deviceManufacturer, isBluetooth, isInternalUser, instantStart));
    }

    public final void emitMicAcquisitionLatency(long latencyMs, String deviceManufacturer, boolean isBluetooth, boolean isInternalUser, String instantStart) {
        deviceManufacturer.getClass();
        instantStart.getClass();
        SentryStandardTagsKt.emitSentryDistribution(METRIC_MIC_ACQUISITION_LATENCY, latencyMs, buildMicTags(deviceManufacturer, isBluetooth, isInternalUser, instantStart));
    }

    public final void emitMicAcquisitionSuccess(String deviceManufacturer, boolean isBluetooth, boolean isInternalUser, String instantStart) {
        deviceManufacturer.getClass();
        instantStart.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_MIC_ACQUISITION_SUCCESS, buildMicTags(deviceManufacturer, isBluetooth, isInternalUser, instantStart));
    }

    public final void emitRejected(DictationRejectionReason reason, String deviceManufacturer, String appVersion, boolean isInternalUser) {
        reason.getClass();
        deviceManufacturer.getClass();
        appVersion.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_REJECTED, buildRejectedTags(reason, deviceManufacturer, appVersion, isInternalUser));
    }

    public final void emitServerStatus(String status, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        AbstractC2387g.m11475A(status, arm, deviceManufacturer, appVersion, instantStart);
        SentryStandardTagsKt.emitSentryCount(METRIC_SERVER_STATUS, C3248c.m14842j(buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser), C3248c.m14838f(new Pair("status", status), new Pair("instant_start", instantStart))));
    }

    public final void emitSignInGateEval(String arm, String deviceManufacturer, boolean isInternalUser) {
        arm.getClass();
        deviceManufacturer.getClass();
        SentryStandardTagsKt.emitSentryCount(METRIC_SIGNIN_GATE_EVAL, buildSignInGateEvalTags(arm, deviceManufacturer, isInternalUser));
    }

    public final void emitStopped(String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        xp5.m20991w(deviceManufacturer, androidVersion, appVersion);
        SentryStandardTagsKt.emitSentryCount(METRIC_STOPPED, buildVersionedTags(deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitStreamAbandoned(String reason, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        AbstractC2387g.m11475A(reason, arm, deviceManufacturer, appVersion, instantStart);
        SentryStandardTagsKt.emitSentryCount(METRIC_STREAM_ABANDONED, C3248c.m14842j(buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser), C3248c.m14838f(new Pair("reason", reason), new Pair("instant_start", instantStart))));
    }

    public final void emitStreamDegraded(String reason, String arm, String deviceManufacturer, String appVersion, boolean isInternalUser, String instantStart) {
        AbstractC2387g.m11475A(reason, arm, deviceManufacturer, appVersion, instantStart);
        SentryStandardTagsKt.emitSentryCount(METRIC_STREAM_DEGRADED, C3248c.m14842j(buildReliabilityTags(arm, deviceManufacturer, appVersion, isInternalUser), C3248c.m14838f(new Pair("reason", reason), new Pair("instant_start", instantStart))));
    }

    public final void emitSuccess(String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        xp5.m20991w(deviceManufacturer, androidVersion, appVersion);
        SentryStandardTagsKt.emitSentryCount(METRIC_SUCCESS, buildVersionedTags(deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitTapToMicLatency(long latencyMs, String deviceManufacturer, String variant, boolean contextAwarenessEnabled, String instantStart, boolean isInternalUser) {
        xp5.m20991w(deviceManufacturer, variant, instantStart);
        SentryStandardTagsKt.emitSentryDistribution(METRIC_TAP_TO_MIC_LATENCY, latencyMs, buildTapToMicTags(deviceManufacturer, variant, contextAwarenessEnabled, instantStart, isInternalUser));
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationRejectionReason.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationRejectionReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "WEEKLY_WORD_LIMIT", "WEEKLY_WORD_LIMIT_WARNING", "WEEKLY_WORD_LIMIT_SOFT", "NO_INTERNET", "NOT_SIGNED_IN", "IT_ADMIN_BLOCKED", "MIC_PERMISSION_DENIED", "OVERLAY_PERMISSION_DENIED", "ACCESSIBILITY_NOT_ENABLED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationRejectionReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ DictationRejectionReason[] $VALUES;
    private final String key;
    public static final DictationRejectionReason WEEKLY_WORD_LIMIT = new DictationRejectionReason("WEEKLY_WORD_LIMIT", 0, "weekly_word_limit");
    public static final DictationRejectionReason WEEKLY_WORD_LIMIT_WARNING = new DictationRejectionReason("WEEKLY_WORD_LIMIT_WARNING", 1, "weekly_word_limit_warning");
    public static final DictationRejectionReason WEEKLY_WORD_LIMIT_SOFT = new DictationRejectionReason("WEEKLY_WORD_LIMIT_SOFT", 2, "weekly_word_limit_soft");
    public static final DictationRejectionReason NO_INTERNET = new DictationRejectionReason("NO_INTERNET", 3, "no_internet");
    public static final DictationRejectionReason NOT_SIGNED_IN = new DictationRejectionReason("NOT_SIGNED_IN", 4, "not_signed_in");
    public static final DictationRejectionReason IT_ADMIN_BLOCKED = new DictationRejectionReason("IT_ADMIN_BLOCKED", 5, "it_admin_blocked");
    public static final DictationRejectionReason MIC_PERMISSION_DENIED = new DictationRejectionReason("MIC_PERMISSION_DENIED", 6, "mic_permission_denied");
    public static final DictationRejectionReason OVERLAY_PERMISSION_DENIED = new DictationRejectionReason("OVERLAY_PERMISSION_DENIED", 7, "overlay_permission_denied");
    public static final DictationRejectionReason ACCESSIBILITY_NOT_ENABLED = new DictationRejectionReason("ACCESSIBILITY_NOT_ENABLED", 8, "accessibility_not_enabled");

    private static final /* synthetic */ DictationRejectionReason[] $values() {
        return new DictationRejectionReason[]{WEEKLY_WORD_LIMIT, WEEKLY_WORD_LIMIT_WARNING, WEEKLY_WORD_LIMIT_SOFT, NO_INTERNET, NOT_SIGNED_IN, IT_ADMIN_BLOCKED, MIC_PERMISSION_DENIED, OVERLAY_PERMISSION_DENIED, ACCESSIBILITY_NOT_ENABLED};
    }

    static {
        DictationRejectionReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private DictationRejectionReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static DictationRejectionReason valueOf(String str) {
        return (DictationRejectionReason) Enum.valueOf(DictationRejectionReason.class, str);
    }

    public static DictationRejectionReason[] values() {
        return (DictationRejectionReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$finishDictationSession$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1639}, m19203m = "finishDictationSession", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$finishDictationSession$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$finishDictationSession$1(DictationTracer dictationTracer, nv0<? super DictationTracer$finishDictationSession$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object finishDictationSession;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        finishDictationSession = this.this$0.finishDictationSession(null, this);
        return finishDictationSession;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onBubbleVisibilityOutcome$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1717}, m19203m = "onBubbleVisibilityOutcome", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onBubbleVisibilityOutcome$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onBubbleVisibilityOutcome$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onBubbleVisibilityOutcome$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onBubbleVisibilityOutcome(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onDictationCancelled$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1717, 1278}, m19203m = "onDictationCancelled", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onDictationCancelled$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onDictationCancelled$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onDictationCancelled$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onDictationCancelled(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onDictationFailure$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1717, 1371}, m19203m = "onDictationFailure", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onDictationFailure$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onDictationFailure$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onDictationFailure$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onDictationFailure(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onDictationStarted$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718, 521, 524}, m19203m = "onDictationStarted", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onDictationStarted$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onDictationStarted$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onDictationStarted$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onDictationStarted(null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onDictationStopped$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718}, m19203m = "onDictationStopped", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onDictationStopped$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onDictationStopped$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onDictationStopped$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onDictationStopped(null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onDictationSuccess$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718, 1028}, m19203m = "onDictationSuccess", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onDictationSuccess$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onDictationSuccess$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onDictationSuccess$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onDictationSuccess(0, null, null, null, null, false, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onFocusCleared$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718}, m19203m = "onFocusCleared", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onFocusCleared$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onFocusCleared$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onFocusCleared$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onFocusCleared(null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onInsertTextError$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718}, m19203m = "onInsertTextError", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onInsertTextError$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onInsertTextError$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onInsertTextError$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onInsertTextError(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onPasteError$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718, 774}, m19203m = "onPasteError", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onPasteError$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onPasteError$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onPasteError$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onPasteError(0, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onPostSubmissionError$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718, 679}, m19203m = "onPostSubmissionError", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onPostSubmissionError$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onPostSubmissionError$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onPostSubmissionError$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onPostSubmissionError(null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onServiceCreated$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1717, 349}, m19203m = "onServiceCreated", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onServiceCreated$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onServiceCreated$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onServiceCreated$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onServiceCreated(this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onServiceDestroyed$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1717, 942, 952}, m19203m = "onServiceDestroyed", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onServiceDestroyed$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onServiceDestroyed$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onServiceDestroyed$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onServiceDestroyed(null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onTextFieldFocused$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718}, m19203m = "onTextFieldFocused", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onTextFieldFocused$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onTextFieldFocused$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onTextFieldFocused$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onTextFieldFocused(null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer$onTranscriptionError$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.DictationTracer", m19201f = "DictationTracer.kt", m19202l = {1718, 646}, m19203m = "onTranscriptionError", m19204v = 2)
/* loaded from: classes2.dex */
public final class DictationTracer$onTranscriptionError$1 extends ContinuationImpl {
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
    /* synthetic */ Object result;
    final /* synthetic */ DictationTracer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DictationTracer$onTranscriptionError$1(DictationTracer dictationTracer, nv0<? super DictationTracer$onTranscriptionError$1> nv0Var) {
        super(nv0Var);
        this.this$0 = dictationTracer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.onTranscriptionError(null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracer.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.revenuecat.purchases.common.Constants;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.flowapp.sentry.DictationAttemptRegistry;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.AbstractC3159y3;
import io.sentry.C2864f;
import io.sentry.InterfaceC2866f1;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.C0629b0;
import p000.C3507od;
import p000.C3889y;
import p000.b10;
import p000.c40;
import p000.db0;
import p000.dm3;
import p000.nv0;
import p000.qy0;
import p000.ra0;
import p000.sx2;
import p000.um3;
import p000.xp5;
import p000.y13;
import p000.y63;

@Metadata(m14735d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 Ø\u00012\u00020\u0001:\u0004Ù\u0001Ø\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b$\u0010%JD\u0010,\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u00102\b\u0010'\u001a\u0004\u0018\u00010\u00102\u0006\u0010(\u001a\u00020\u00102\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0086@¢\u0006\u0004\b,\u0010-J2\u00100\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00102\u0006\u0010/\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b0\u00101JH\u00102\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00102\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0086@¢\u0006\u0004\b2\u0010-J0\u00105\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010\u00102\b\u00103\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b5\u00106J$\u00108\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u00102\b\u00107\u001a\u0004\u0018\u00010*H\u0086@¢\u0006\u0004\b8\u00109J6\u0010>\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020:2\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b>\u0010?J.\u0010@\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b@\u0010AJ8\u0010D\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010C\u001a\u00020\u00102\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bD\u00101J8\u0010F\u001a\u00020\u00122\u0006\u00107\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010\u00102\b\u00103\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010IJ\u0015\u0010L\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u000b¢\u0006\u0004\bL\u0010\u001bJ\u001a\u0010M\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bM\u0010NJ\u0018\u0010O\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0010H\u0086@¢\u0006\u0004\bO\u0010NJ`\u0010U\u001a\u00020\u00122\u0006\u00107\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u00102\u0006\u0010P\u001a\u00020\u00102\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010S\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u00102\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bU\u0010VJG\u0010[\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u00102\u0006\u0010W\u001a\u00020\u00102\u0006\u0010X\u001a\u00020\u00102\b\u0010Y\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b[\u0010\\J\u0018\u0010^\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\rH\u0086@¢\u0006\u0004\b^\u0010_J0\u0010a\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020`2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\ba\u0010bJ8\u0010d\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020c2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00102\u0006\u0010T\u001a\u00020\u00102\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bd\u0010eJ\u0018\u0010g\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020fH\u0086@¢\u0006\u0004\bg\u0010hJ<\u0010i\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\bi\u0010jJ2\u0010m\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u000b2\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0004\bm\u0010nJ0\u0010r\u001a\u00020\u00122\u0006\u0010o\u001a\u00020\u000b2\u0006\u0010p\u001a\u00020\u00102\u0006\u0010q\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0004\br\u0010sJ(\u0010t\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0004\bt\u00106J!\u0010y\u001a\u00020\u00122\u0006\u0010v\u001a\u00020u2\b\u00103\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\bw\u0010xJ:\u0010~\u001a\u00020\u00122\u0006\u0010v\u001a\u00020u2\u0006\u0010\u0015\u001a\u00020\u00102\b\u00103\u001a\u0004\u0018\u00010\u00102\u0006\u0010z\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u0010H\u0080@¢\u0006\u0004\b|\u0010}J=\u0010\u0082\u0001\u001a\u00020\u00122\u0006\u0010\u007f\u001a\u00020*2\u0007\u0010\u0080\u0001\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J-\u0010\u0086\u0001\u001a\u00020\u00122\u0007\u0010\u0084\u0001\u001a\u00020\u000b2\u0007\u0010\u0085\u0001\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0019\u0010\u0088\u0001\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u0010¢\u0006\u0005\b\u0088\u0001\u0010\u0014J,\u0010\u008b\u0001\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020\u000b2\u0007\u0010\u008a\u0001\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J*\u0010\u008d\u0001\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0005\b\u008d\u0001\u00106J*\u0010\u008e\u0001\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0005\b\u008e\u0001\u00106J$\u0010\u0090\u0001\u001a\u00020\u00122\u0007\u0010\u008f\u0001\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J#\u0010\u0092\u0001\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u0010H\u0086@¢\u0006\u0006\b\u0092\u0001\u0010\u0091\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0005\b\u0093\u0001\u0010NJ\u001a\u0010\u0094\u0001\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u0010H\u0086@¢\u0006\u0005\b\u0094\u0001\u0010NJ\u0012\u0010\u0095\u0001\u001a\u00020\u0012H\u0086@¢\u0006\u0005\b\u0095\u0001\u0010%JD\u0010\u0098\u0001\u001a\u00030\u0097\u00012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00102\u000b\b\u0002\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J)\u0010\u009b\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u009a\u00012\b\u00103\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0013\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J4\u0010£\u0001\u001a\u00020\u00122\b\u0010¡\u0001\u001a\u00030 \u00012\u0016\b\u0002\u0010¢\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u009a\u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J=\u0010©\u0001\u001a\u00020\u00122\u0007\u0010¥\u0001\u001a\u00020\u00102\u001f\u0010¨\u0001\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120§\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010¦\u0001H\u0082H¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0011\u0010«\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b«\u0001\u0010IJ\u0011\u0010¬\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¬\u0001\u0010IJ\u001c\u0010®\u0001\u001a\u00020\u00122\u0007\u0010P\u001a\u00030\u00ad\u0001H\u0082@¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010°\u0001R\u0018\u0010²\u0001\u001a\u00030±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0018\u0010µ\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001b\u0010¼\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¸\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010»\u0001R\u0018\u0010¿\u0001\u001a\u00030¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R*\u0010Â\u0001\u001a\u00030Á\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010¸\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010¸\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R3\u0010Î\u0001\u001a\f\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R\u0016\u0010Õ\u0001\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010\u0018R\u0016\u0010×\u0001\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÖ\u0001\u0010\u0018¨\u0006Ú\u0001"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationTracer;", "", "Lcom/wispr/flowapp/sentry/SentryTransactionManager;", "transactionManager", "<init>", "(Lcom/wispr/flowapp/sentry/SentryTransactionManager;)V", "", "journeyEnabled$app", "()Z", "journeyEnabled", "isRetry", "", "startElapsedMs", "Lcom/wispr/flowapp/sentry/AttemptStamp;", "beginAttempt", "(ZLjava/lang/Long;)Lcom/wispr/flowapp/sentry/AttemptStamp;", "", "region", "", "recordServerRegion", "(Ljava/lang/String;)V", AuthSignalTelemetry.C1705a.ARM, "recordInstantStartArm", "attemptServerRegion", "()Ljava/lang/String;", "elapsedRealtimeMs", "recordDictationStop", "(J)V", "consumeStopStamp", "()Ljava/lang/Long;", "Lcom/wispr/flowapp/sentry/DictationFailureReason;", "reason", "recordFailureCause", "(Lcom/wispr/flowapp/sentry/DictationFailureReason;)V", "consumeFailureCause", "()Lcom/wispr/flowapp/sentry/DictationFailureReason;", "onServiceCreated", "(Lnv0;)Ljava/lang/Object;", "packageName", "viewClass", "confidence", "keyboardState", "", "accessibilityEventType", "onTextFieldFocused", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", AuthSignalTelemetry.C1705a.OUTCOME, "opportunityId", "onBubbleVisibilityOutcome", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "onFocusCleared", "transcriptionId", "bubbleOpportunityId", "onDictationStarted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "textLength", "onDictationStopped", "(Ljava/lang/String;Ljava/lang/Integer;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flowapp/sentry/FinalErrorReason;", "Lcom/wispr/flowapp/sentry/ErrorSource;", "source", "errorMessage", "onTranscriptionError", "(Lcom/wispr/flowapp/sentry/FinalErrorReason;Lcom/wispr/flowapp/sentry/ErrorSource;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "onPostSubmissionError", "(Lcom/wispr/flowapp/sentry/FinalErrorReason;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "failureReason", "insertMethod", "onInsertTextError", "httpFallbackResult", "onPasteError", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "onHostDestroyedSync", "()V", "detachHost", "generation", "markAttemptConcluded", "bookTerminalIfNone", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "onServiceDestroyed", "status", "latencyMs", "serverRegion", "isFallback", "instantStartArm", "onDictationSuccess", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "outcomeClass", "experimentVariant", "detectedLanguage", "bridgeReason", "onTextInsertionOutcome", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "stamp", "onDictationAttempted", "(Lcom/wispr/flowapp/sentry/AttemptStamp;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flowapp/sentry/DictationRejectionReason;", "onDictationRejected", "(Lcom/wispr/flowapp/sentry/DictationRejectionReason;Ljava/lang/String;Lcom/wispr/flowapp/sentry/AttemptStamp;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flowapp/sentry/DictationCancellationReason;", "onDictationCancelled", "(Lcom/wispr/flowapp/sentry/DictationCancellationReason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flowapp/sentry/DictationGestureSuppressionReason;", "onGestureSuppressed", "(Lcom/wispr/flowapp/sentry/DictationGestureSuppressionReason;Lnv0;)Ljava/lang/Object;", "onDictationFailure", "(Lcom/wispr/flowapp/sentry/DictationFailureReason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "success", "isBluetooth", "onMicAcquisitionOutcome", "(ZZLjava/lang/Long;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "micHotElapsedMs", "variant", "contextAwarenessEnabled", "onTapToMicLatency", "(JLjava/lang/String;ZLjava/lang/String;Lnv0;)Ljava/lang/Object;", "onServerStatus", "Lcom/wispr/flowapp/sentry/AudioAfterCommit;", "drop", "recordAudioAfterCommit$app", "(Lcom/wispr/flowapp/sentry/AudioAfterCommit;Ljava/lang/String;)V", "recordAudioAfterCommit", "journeyGate", "transport", "onAudioAfterCommit$app", "(Lcom/wispr/flowapp/sentry/AudioAfterCommit;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lnv0;)Ljava/lang/Object;", "onAudioAfterCommit", "tailDroppedBytes", "recordedBytes", "unsentBytes", "onAudioIntegrity", "(IJJLjava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "headSilenceMs", "startLatencyVariant", "onHeadSilence", "(JLjava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "onCaptureUnmeasured", "captureWallMs", "recordedAudioMs", "onCaptureTiming", "(JJLjava/lang/String;)V", "onStreamAbandoned", "onStreamDegraded", "result", "onHttpFallbackOutcome", "(Ljava/lang/String;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "onEarlyMicDiscarded", "onSignInGateEval", "onContextCaptureDropped", "onAudioSilenceDetected", "attemptGeneration", "Lcom/wispr/flowapp/sentry/JourneyContext;", "journeyContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/wispr/flowapp/sentry/JourneyContext;", "", "captureExtra", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/wispr/flowapp/sentry/SessionInfo;", "getSessionInfo", "()Lcom/wispr/flowapp/sentry/SessionInfo;", "Lcom/wispr/flowapp/sentry/DictationLifecycleEvent;", "event", "data", "addBreadcrumb", "(Lcom/wispr/flowapp/sentry/DictationLifecycleEvent;Ljava/util/Map;)V", "operation", "Lkotlin/Function1;", "Lnv0;", "block", "safeTrace", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lnv0;)Ljava/lang/Object;", "emitServiceDestroyed", "finishTransactionsNow", "Lio/sentry/SpanStatus;", "finishDictationSession", "(Lio/sentry/SpanStatus;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/flowapp/sentry/SentryTransactionManager;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Lcom/wispr/flowapp/sentry/EventDeduplicator;", "deduplicator", "Lcom/wispr/flowapp/sentry/EventDeduplicator;", "serviceTransactionId", "Ljava/lang/String;", "Lio/sentry/f1;", "serviceTransaction", "Lio/sentry/f1;", "dictationTransactionId", "dictationTransaction", "Lcom/wispr/flowapp/sentry/DictationAttemptRegistry;", "attempts", "Lcom/wispr/flowapp/sentry/DictationAttemptRegistry;", "Lcom/wispr/flowapp/sentry/TelemetryGate;", "telemetryGate", "Lcom/wispr/flowapp/sentry/TelemetryGate;", "getTelemetryGate$app", "()Lcom/wispr/flowapp/sentry/TelemetryGate;", "setTelemetryGate$app", "(Lcom/wispr/flowapp/sentry/TelemetryGate;)V", "currentBubbleOpportunityId", "currentSessionTranscriptionId", "Lcom/wispr/flowapp/sentry/DictationTracer$DictationCorrelation;", "lastStartedCorrelation", "Lcom/wispr/flowapp/sentry/DictationTracer$DictationCorrelation;", "Lkotlin/Function0;", "sessionInfoProvider", "Lkotlin/jvm/functions/Function0;", "getSessionInfoProvider", "()Lkotlin/jvm/functions/Function0;", "setSessionInfoProvider", "(Lkotlin/jvm/functions/Function0;)V", "getDeviceManufacturer", "deviceManufacturer", "getAndroidVersion", "androidVersion", "Companion", "DictationCorrelation", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationTracer {
    private final DictationAttemptRegistry attempts;
    private volatile String currentBubbleOpportunityId;
    private volatile String currentSessionTranscriptionId;
    private final EventDeduplicator deduplicator;
    private volatile InterfaceC2866f1 dictationTransaction;
    private volatile String dictationTransactionId;
    private volatile DictationCorrelation lastStartedCorrelation;
    private final Mutex mutex;
    private volatile InterfaceC2866f1 serviceTransaction;
    private volatile String serviceTransactionId;
    private Function0<SessionInfo> sessionInfoProvider;
    private volatile TelemetryGate telemetryGate;
    private final SentryTransactionManager transactionManager;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final y63 instance$delegate = C3243a.m14746b(new qy0(15));

    @Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationTracer$DictationCorrelation;", "", "transcriptionId", "", "bubbleOpportunityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTranscriptionId", "()Ljava/lang/String;", "getBubbleOpportunityId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class DictationCorrelation {
        private final String bubbleOpportunityId;
        private final String transcriptionId;

        public DictationCorrelation(String str, String str2) {
            this.transcriptionId = str;
            this.bubbleOpportunityId = str2;
        }

        public static /* synthetic */ DictationCorrelation copy$default(DictationCorrelation dictationCorrelation, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dictationCorrelation.transcriptionId;
            }
            if ((i & 2) != 0) {
                str2 = dictationCorrelation.bubbleOpportunityId;
            }
            return dictationCorrelation.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTranscriptionId() {
            return this.transcriptionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getBubbleOpportunityId() {
            return this.bubbleOpportunityId;
        }

        public final DictationCorrelation copy(String transcriptionId, String bubbleOpportunityId) {
            return new DictationCorrelation(transcriptionId, bubbleOpportunityId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DictationCorrelation)) {
                return false;
            }
            DictationCorrelation dictationCorrelation = (DictationCorrelation) other;
            return Intrinsics.m14858c(this.transcriptionId, dictationCorrelation.transcriptionId) && Intrinsics.m14858c(this.bubbleOpportunityId, dictationCorrelation.bubbleOpportunityId);
        }

        public final String getBubbleOpportunityId() {
            return this.bubbleOpportunityId;
        }

        public final String getTranscriptionId() {
            return this.transcriptionId;
        }

        public int hashCode() {
            String str = this.transcriptionId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bubbleOpportunityId;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return db0.m9161k("DictationCorrelation(transcriptionId=", this.transcriptionId, ", bubbleOpportunityId=", this.bubbleOpportunityId, ")");
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DictationLifecycleEvent.values().length];
            try {
                iArr[DictationLifecycleEvent.TRANSCRIPTION_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DictationLifecycleEvent.POST_SUBMISSION_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DictationLifecycleEvent.INSERT_TEXT_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DictationLifecycleEvent.PASTE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DictationLifecycleEvent.DICTATION_FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DictationTracer(SentryTransactionManager sentryTransactionManager) {
        sentryTransactionManager.getClass();
        this.transactionManager = sentryTransactionManager;
        this.mutex = new MutexImpl();
        this.deduplicator = new EventDeduplicator();
        this.attempts = new DictationAttemptRegistry(null, 1, 0 == true ? 1 : 0);
        this.telemetryGate = TelemetryGate.INSTANCE.getDENY_ALL();
    }

    private final void addBreadcrumb(DictationLifecycleEvent event, Map<String, ? extends Object> data) {
        C2864f c2864f = new C2864f();
        c2864f.f23938v = event.getSpanOperation();
        c2864f.f23931B = "dictation.lifecycle";
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        c2864f.f23933M = (i == 1 || i == 2 || i == 3 || i == 4 || i == 5) ? SentryLevel.ERROR : SentryLevel.INFO;
        String str = this.currentBubbleOpportunityId;
        if (str != null) {
            c2864f.m13489d(str, "bubble_opportunity_id");
        }
        for (Map.Entry<String, ? extends Object> entry : data.entrySet()) {
            c2864f.m13489d(entry.getValue().toString(), entry.getKey());
        }
        AbstractC3159y3.m13840a(c2864f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addBreadcrumb$default(DictationTracer dictationTracer, DictationLifecycleEvent dictationLifecycleEvent, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = C3248c.m14835c();
        }
        dictationTracer.addBreadcrumb(dictationLifecycleEvent, map);
    }

    public static /* synthetic */ AttemptStamp beginAttempt$default(DictationTracer dictationTracer, boolean z, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            l = null;
        }
        return dictationTracer.beginAttempt(z, l);
    }

    private final Map<String, String> captureExtra(String transcriptionId) {
        DictationAttempt peek = this.attempts.peek();
        return peek == null ? C3248c.m14835c() : C3248c.m14842j(peek.captureExtra(transcriptionId), AudioAfterCommitKt.afterCommitTerminalExtra(peek, transcriptionId));
    }

    private final void emitServiceDestroyed() {
        DictationAttempt peek = this.attempts.peek();
        if (peek != null) {
            if (peek.getTerminalBooked()) {
                peek = null;
            }
            if (peek == null) {
                return;
            }
            if (journeyEnabled$app()) {
                SessionInfo sessionInfo = getSessionInfo();
                DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
                DictationFailureReason dictationFailureReason = DictationFailureReason.SERVICE_DESTROYED;
                String deviceManufacturer = getDeviceManufacturer();
                String appVersion = sessionInfo.getAppVersion();
                boolean isInternalUser = sessionInfo.isInternalUser();
                String instantStartArm = peek.getInstantStartArm();
                if (instantStartArm == null) {
                    instantStartArm = DictationTracerKt.UNRESOLVED_ARM;
                }
                dictationMetrics.emitFailure(dictationFailureReason, deviceManufacturer, appVersion, isInternalUser, instantStartArm);
                DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_TERMINAL, sessionInfo, (r28 & 4) != 0 ? null : JourneyOutcome.FAILURE, (r28 & 8) != 0 ? null : dictationFailureReason.getKey(), (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : new JourneyContext(peek.getAttemptId(), peek.getTranscriptionId(), null, null, null, peek.getServerRegion(), null, 92, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
            }
            this.attempts.bookTerminal(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object finishDictationSession(SpanStatus spanStatus, nv0<? super Unit> nv0Var) {
        DictationTracer$finishDictationSession$1 dictationTracer$finishDictationSession$1;
        int i;
        if (nv0Var instanceof DictationTracer$finishDictationSession$1) {
            dictationTracer$finishDictationSession$1 = (DictationTracer$finishDictationSession$1) nv0Var;
            int i2 = dictationTracer$finishDictationSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dictationTracer$finishDictationSession$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dictationTracer$finishDictationSession$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = dictationTracer$finishDictationSession$1.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    String str = this.dictationTransactionId;
                    if (str != null) {
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "Sentry: finishing dictation.lifecycle transactionId=" + str + " status=" + spanStatus);
                        SentryTransactionManager sentryTransactionManager = this.transactionManager;
                        dictationTracer$finishDictationSession$1.L$0 = null;
                        dictationTracer$finishDictationSession$1.L$1 = null;
                        dictationTracer$finishDictationSession$1.label = 1;
                        if (sentryTransactionManager.finishTransaction(str, spanStatus, dictationTracer$finishDictationSession$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                this.dictationTransactionId = null;
                this.dictationTransaction = null;
                this.currentBubbleOpportunityId = null;
                this.currentSessionTranscriptionId = null;
                return Unit.f27308a;
            }
        }
        dictationTracer$finishDictationSession$1 = new DictationTracer$finishDictationSession$1(this, nv0Var);
        Object obj2 = dictationTracer$finishDictationSession$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$finishDictationSession$1.label;
        if (i != 0) {
        }
        this.dictationTransactionId = null;
        this.dictationTransaction = null;
        this.currentBubbleOpportunityId = null;
        this.currentSessionTranscriptionId = null;
        return Unit.f27308a;
    }

    private final void finishTransactionsNow() {
        String str = this.dictationTransactionId;
        if (str != null) {
            this.transactionManager.finishTransactionNow(str, SpanStatus.CANCELLED);
        }
        this.dictationTransactionId = null;
        this.dictationTransaction = null;
        this.currentBubbleOpportunityId = null;
        this.currentSessionTranscriptionId = null;
        String str2 = this.serviceTransactionId;
        if (str2 != null) {
            this.transactionManager.finishTransactionNow(str2, SpanStatus.OK);
        }
        this.serviceTransactionId = null;
        this.serviceTransaction = null;
    }

    private final String getAndroidVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    private final String getDeviceManufacturer() {
        String str = Build.MANUFACTURER;
        str.getClass();
        return str;
    }

    private final SessionInfo getSessionInfo() {
        SessionInfo sessionInfo;
        Function0<SessionInfo> function0 = this.sessionInfoProvider;
        return (function0 == null || (sessionInfo = (SessionInfo) function0.invoke()) == null) ? SentryIdentityHolderKt.processSessionInfo() : sessionInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DictationTracer instance_delegate$lambda$0() {
        return new DictationTracer(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0.getGeneration() == r15.longValue()) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final JourneyContext journeyContext(String transcriptionId, String opportunityId, String packageName, Long attemptGeneration) {
        boolean z;
        String serverRegion;
        DictationAttempt peek = this.attempts.peek();
        if (peek != null) {
            z = true;
            if (peek.owns(transcriptionId)) {
                if (attemptGeneration != null) {
                }
                if (peek != null || (r4 = peek.getAttemptId()) == null || !z) {
                    String str = null;
                }
                return new JourneyContext(str, transcriptionId, opportunityId, packageName, null, (peek == null && (serverRegion = peek.getServerRegion()) != null && z) ? serverRegion : null, null, 80, null);
            }
        }
        z = false;
        if (peek != null) {
        }
        String str2 = null;
        return new JourneyContext(str2, transcriptionId, opportunityId, packageName, null, (peek == null && (serverRegion = peek.getServerRegion()) != null && z) ? serverRegion : null, null, 80, null);
    }

    public static /* synthetic */ JourneyContext journeyContext$default(DictationTracer dictationTracer, String str, String str2, String str3, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        return dictationTracer.journeyContext(str, str2, str3, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt onCaptureTiming$lambda$0(String str, CaptureGap captureGap, long j, long j2, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return dictationAttempt.withCapture(str, captureGap.getKey(), Long.valueOf(j), Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt onCaptureUnmeasured$lambda$0(String str, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return dictationAttempt.withCapture(str, DictationTracingContractKt.CAPTURE_GAP_UNMEASURED, null, null);
    }

    public static /* synthetic */ Object onDictationCancelled$default(DictationTracer dictationTracer, DictationCancellationReason dictationCancellationReason, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return dictationTracer.onDictationCancelled(dictationCancellationReason, str, str2, str3, nv0Var);
    }

    public static /* synthetic */ Object onDictationFailure$default(DictationTracer dictationTracer, DictationFailureReason dictationFailureReason, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return dictationTracer.onDictationFailure(dictationFailureReason, str, str2, str3, nv0Var);
    }

    public static /* synthetic */ Object onDictationRejected$default(DictationTracer dictationTracer, DictationRejectionReason dictationRejectionReason, String str, AttemptStamp attemptStamp, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            attemptStamp = null;
        }
        return dictationTracer.onDictationRejected(dictationRejectionReason, str, attemptStamp, nv0Var);
    }

    public static /* synthetic */ Object onDictationStarted$default(DictationTracer dictationTracer, String str, String str2, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return dictationTracer.onDictationStarted(str, str2, str3, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt onDictationStarted$lambda$0$1$1(String str, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, false, true, str, false, null, null, null, null, null, 64767, null);
    }

    public static /* synthetic */ Object onDictationSuccess$default(DictationTracer dictationTracer, int i, String str, String str2, Long l, String str3, boolean z, String str4, String str5, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            l = null;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        if ((i2 & 128) != 0) {
            str5 = null;
        }
        return dictationTracer.onDictationSuccess(i, str, str2, l, str3, z, str4, str5, nv0Var);
    }

    public static /* synthetic */ Object onFocusCleared$default(DictationTracer dictationTracer, String str, String str2, String str3, String str4, Integer num, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        return dictationTracer.onFocusCleared(str, str2, str3, str4, num, nv0Var);
    }

    public static /* synthetic */ Object onInsertTextError$default(DictationTracer dictationTracer, String str, String str2, String str3, String str4, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "ime_commit_text";
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            str4 = null;
        }
        return dictationTracer.onInsertTextError(str, str2, str5, str4, nv0Var);
    }

    public static /* synthetic */ Object onPasteError$default(DictationTracer dictationTracer, int i, String str, String str2, String str3, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return dictationTracer.onPasteError(i, str, str2, str3, nv0Var);
    }

    public static /* synthetic */ Object onPostSubmissionError$default(DictationTracer dictationTracer, FinalErrorReason finalErrorReason, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return dictationTracer.onPostSubmissionError(finalErrorReason, str, str2, nv0Var);
    }

    public static /* synthetic */ Object onTextFieldFocused$default(DictationTracer dictationTracer, String str, String str2, String str3, String str4, Integer num, nv0 nv0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        return dictationTracer.onTextFieldFocused(str, str2, str3, str4, num, nv0Var);
    }

    public static /* synthetic */ void onTextInsertionOutcome$default(DictationTracer dictationTracer, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        dictationTracer.onTextInsertionOutcome(str, str2, str3, str4, str5, str6);
    }

    public static /* synthetic */ Object onTranscriptionError$default(DictationTracer dictationTracer, FinalErrorReason finalErrorReason, ErrorSource errorSource, String str, String str2, nv0 nv0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        return dictationTracer.onTranscriptionError(finalErrorReason, errorSource, str, str2, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt recordAudioAfterCommit$lambda$0(String str, AudioAfterCommit audioAfterCommit, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return Intrinsics.m14858c(dictationAttempt.getTranscriptionId(), str) ? DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, false, false, null, false, null, null, null, null, audioAfterCommit, 32767, null) : dictationAttempt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt recordDictationStop$lambda$0(long j, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, Long.valueOf(j), null, false, false, null, false, null, null, null, null, null, 65503, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt recordFailureCause$lambda$0(DictationFailureReason dictationFailureReason, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, dictationFailureReason, false, false, null, false, null, null, null, null, null, 65471, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt recordInstantStartArm$lambda$0(String str, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return DictationAttempt.copy$default(dictationAttempt, null, 0L, null, null, null, null, null, false, false, null, false, str, null, null, null, null, 63487, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DictationAttempt recordServerRegion$lambda$0(String str, DictationAttempt dictationAttempt) {
        dictationAttempt.getClass();
        return DictationAttempt.copy$default(dictationAttempt, null, 0L, null, str, null, null, null, false, false, null, false, null, null, null, null, null, 65527, null);
    }

    private final Object safeTrace(String str, Function1<? super nv0<? super Unit>, ? extends Object> function1, nv0<? super Unit> nv0Var) {
        try {
            function1.invoke(nv0Var);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.loge(KotlinExtensionKt.tag(this), sx2.m19184p("Tracing error in ", str, ": ", e2.getMessage()), (Throwable) e2);
        }
        return Unit.f27308a;
    }

    public final String attemptServerRegion() {
        DictationAttempt peek = this.attempts.peek();
        if (peek != null) {
            return peek.getServerRegion();
        }
        return null;
    }

    public final AttemptStamp beginAttempt(boolean isRetry, Long startElapsedMs) {
        TelemetryGateSnapshot disabled;
        try {
            disabled = TelemetryGateSnapshot.INSTANCE.m6617of(this.telemetryGate);
        } catch (Exception e) {
            db0.m9174x("telemetry gate read failed, defaulting to disabled: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
            disabled = TelemetryGateSnapshot.INSTANCE.getDISABLED();
        }
        DictationAttemptRegistry.Transition begin = this.attempts.begin(disabled, isRetry, startElapsedMs);
        try {
            DictationAttempt superseded = begin.getSuperseded();
            if (superseded != null) {
                if (!superseded.isUnendedSession()) {
                    superseded = null;
                }
                if (superseded != null) {
                    SessionInfo sessionInfo = getSessionInfo();
                    DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
                    DictationFailureReason dictationFailureReason = DictationFailureReason.SESSION_UNENDED;
                    String deviceManufacturer = getDeviceManufacturer();
                    String appVersion = sessionInfo.getAppVersion();
                    boolean isInternalUser = sessionInfo.isInternalUser();
                    String instantStartArm = superseded.getInstantStartArm();
                    if (instantStartArm == null) {
                        instantStartArm = DictationTracerKt.UNRESOLVED_ARM;
                    }
                    dictationMetrics.emitFailure(dictationFailureReason, deviceManufacturer, appVersion, isInternalUser, instantStartArm);
                    DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_TERMINAL, sessionInfo, (r28 & 4) != 0 ? null : JourneyOutcome.FAILURE, (r28 & 8) != 0 ? null : dictationFailureReason.getKey(), (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : new JourneyContext(superseded.getAttemptId(), superseded.getTranscriptionId(), null, null, null, superseded.getServerRegion(), null, 92, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
                }
            }
        } catch (Exception e2) {
            db0.m9174x("session_unended emit failed: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return new AttemptStamp(begin.getStarted().getGeneration(), begin.getStarted().getAttemptId());
    }

    public final Object bookTerminalIfNone(String str, nv0<? super Unit> nv0Var) {
        Object onDictationFailure$default;
        return (this.attempts.hasUnbookedAttempt(str) && (onDictationFailure$default = onDictationFailure$default(this, DictationFailureReason.TERMINAL_MISSING, str, null, null, nv0Var, 12, null)) == CoroutineSingletons.f27361d) ? onDictationFailure$default : Unit.f27308a;
    }

    public final DictationFailureReason consumeFailureCause() {
        return this.attempts.consumePendingFailureReason();
    }

    public final Long consumeStopStamp() {
        return this.attempts.consumeStopStamp();
    }

    public final void detachHost() {
        this.sessionInfoProvider = null;
        this.telemetryGate = TelemetryGate.INSTANCE.getDENY_ALL();
    }

    public final Function0<SessionInfo> getSessionInfoProvider() {
        return this.sessionInfoProvider;
    }

    /* renamed from: getTelemetryGate$app, reason: from getter */
    public final TelemetryGate getTelemetryGate() {
        return this.telemetryGate;
    }

    public final boolean journeyEnabled$app() {
        TelemetryGateSnapshot gate;
        DictationAttempt peek = this.attempts.peek();
        return (peek == null || (gate = peek.getGate()) == null) ? this.telemetryGate.journeyEnabled() : gate.getEnabled();
    }

    public final void markAttemptConcluded(long generation) {
        this.attempts.markConcluded(generation);
    }

    public final Object onAudioAfterCommit$app(AudioAfterCommit audioAfterCommit, String str, String str2, boolean z, String str3, nv0<? super Unit> nv0Var) {
        try {
            if (audioAfterCommit.warns(str3) && z) {
                DictationJourneyLog.INSTANCE.emit(JourneyNode.AUDIO_AFTER_COMMIT, getSessionInfo(), (r28 & 4) != 0 ? null : null, (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default(this, str2, null, null, null, 14, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : audioAfterCommit.journeyExtra(str, str3));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onAudioAfterCommit: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onAudioIntegrity(int i, long j, long j2, String str, String str2, nv0<? super Unit> nv0Var) {
        try {
            SessionInfo sessionInfo = getSessionInfo();
            DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
            dictationMetrics.emitAudioTailDroppedBytes(i, str, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
            dictationMetrics.emitAudioUnsentBytes(j2, str, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
            long j3 = i + j;
            long j4 = 0;
            if (j3 > 0) {
                long j5 = j - j2;
                if (j5 >= 0) {
                    j4 = j5;
                }
                dictationMetrics.emitAudioSentRatio(j4 / j3, str, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), str2);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onAudioIntegrity: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onAudioSilenceDetected(nv0<? super Unit> nv0Var) {
        try {
            if (journeyEnabled$app()) {
                DictationMetrics.INSTANCE.emitAudioSilenceDetected(getDeviceManufacturer(), getSessionInfo().isInternalUser());
            }
            addBreadcrumb$default(this, DictationLifecycleEvent.AUDIO_SILENCE_DETECTED, null, 2, null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onAudioSilenceDetected: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092 A[Catch: all -> 0x00be, TryCatch #3 {all -> 0x00be, blocks: (B:14:0x008e, B:16:0x0092, B:17:0x00a4, B:19:0x00aa, B:21:0x00c0), top: B:13:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9 A[Catch: Exception -> 0x0054, CancellationException -> 0x0123, LOOP:1: B:24:0x00e3->B:26:0x00e9, LOOP_END, TryCatch #1 {CancellationException -> 0x0123, blocks: (B:12:0x0050, B:23:0x00c5, B:24:0x00e3, B:26:0x00e9, B:28:0x0101, B:34:0x0105, B:35:0x0108, B:42:0x0062), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onBubbleVisibilityOutcome(String str, String str2, String str3, String str4, nv0<? super Unit> nv0Var) {
        DictationTracer$onBubbleVisibilityOutcome$1 dictationTracer$onBubbleVisibilityOutcome$1;
        int i;
        DictationTracer dictationTracer;
        Exception e;
        String str5;
        Map<String, Object> buildBubbleOutcomeAttributes$app;
        Mutex mutex;
        DictationLifecycleEvent dictationLifecycleEvent;
        InterfaceC2866f1 interfaceC2866f1;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onBubbleVisibilityOutcome$1) {
                    dictationTracer$onBubbleVisibilityOutcome$1 = (DictationTracer$onBubbleVisibilityOutcome$1) nv0Var;
                    int i2 = dictationTracer$onBubbleVisibilityOutcome$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onBubbleVisibilityOutcome$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = dictationTracer$onBubbleVisibilityOutcome$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onBubbleVisibilityOutcome$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            try {
                                DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.BUBBLE_VISIBILITY_OUTCOME;
                                buildBubbleOutcomeAttributes$app = INSTANCE.buildBubbleOutcomeAttributes$app(str, str2, str3, str4);
                                mutex = this.mutex;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$0 = null;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$1 = null;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$2 = null;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$3 = null;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$4 = this;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$5 = "onBubbleVisibilityOutcome";
                                dictationTracer$onBubbleVisibilityOutcome$1.L$6 = null;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$7 = dictationLifecycleEvent2;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$8 = buildBubbleOutcomeAttributes$app;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$9 = mutex;
                                dictationTracer$onBubbleVisibilityOutcome$1.L$10 = null;
                                dictationTracer$onBubbleVisibilityOutcome$1.label = 1;
                                if (mutex.mo15604g(dictationTracer$onBubbleVisibilityOutcome$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                dictationLifecycleEvent = dictationLifecycleEvent2;
                            } catch (Exception e2) {
                                dictationTracer = this;
                                e = e2;
                                str5 = "onBubbleVisibilityOutcome";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                        } else {
                            if (i != 1) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = (Mutex) dictationTracer$onBubbleVisibilityOutcome$1.L$9;
                            buildBubbleOutcomeAttributes$app = (Map) dictationTracer$onBubbleVisibilityOutcome$1.L$8;
                            dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onBubbleVisibilityOutcome$1.L$7;
                            str5 = (String) dictationTracer$onBubbleVisibilityOutcome$1.L$5;
                            dictationTracer = (DictationTracer) dictationTracer$onBubbleVisibilityOutcome$1.L$4;
                            try {
                                AbstractC3244b.m14748b(obj);
                            } catch (Exception e3) {
                                e = e3;
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                        }
                        interfaceC2866f1 = this.dictationTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Bubble visibility outcome");
                            for (Map.Entry<String, Object> entry : buildBubbleOutcomeAttributes$app.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.OK);
                        }
                        mutex.mo15605p(null);
                        C2864f c2864f = new C2864f();
                        c2864f.f23938v = dictationLifecycleEvent.getSpanOperation();
                        c2864f.f23931B = "bubble.visibility";
                        c2864f.f23933M = SentryLevel.INFO;
                        for (Map.Entry<String, Object> entry2 : buildBubbleOutcomeAttributes$app.entrySet()) {
                            c2864f.m13489d(entry2.getValue().toString(), entry2.getKey());
                        }
                        AbstractC3159y3.m13840a(c2864f);
                        return Unit.f27308a;
                    }
                }
                interfaceC2866f1 = this.dictationTransaction;
                if (interfaceC2866f1 != null) {
                }
                mutex.mo15605p(null);
                C2864f c2864f2 = new C2864f();
                c2864f2.f23938v = dictationLifecycleEvent.getSpanOperation();
                c2864f2.f23931B = "bubble.visibility";
                c2864f2.f23933M = SentryLevel.INFO;
                while (r7.hasNext()) {
                }
                AbstractC3159y3.m13840a(c2864f2);
                return Unit.f27308a;
            } finally {
                mutex.mo15605p(null);
            }
            if (i != 0) {
            }
        } catch (CancellationException e4) {
            throw e4;
        }
        dictationTracer$onBubbleVisibilityOutcome$1 = new DictationTracer$onBubbleVisibilityOutcome$1(this, nv0Var);
        Object obj2 = dictationTracer$onBubbleVisibilityOutcome$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onBubbleVisibilityOutcome$1.label;
    }

    public final void onCaptureTiming(long captureWallMs, long recordedAudioMs, String transcriptionId) {
        CaptureGap classify = CaptureGap.INSTANCE.classify(captureWallMs, recordedAudioMs);
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        c40 c40Var = new c40(1);
        c40Var.f8428v = transcriptionId;
        c40Var.f8429w = classify;
        c40Var.f8426e = captureWallMs;
        c40Var.f8427i = recordedAudioMs;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(c40Var);
    }

    public final void onCaptureUnmeasured(String transcriptionId) {
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        b10 b10Var = new b10(11);
        b10Var.f7369e = transcriptionId;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(b10Var);
    }

    public final Object onContextCaptureDropped(String str, nv0<? super Unit> nv0Var) {
        try {
            DictationMetrics.INSTANCE.emitContextCaptureDropped(getDeviceManufacturer(), str, getSessionInfo().isInternalUser());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onContextCaptureDropped: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onDictationAttempted(AttemptStamp attemptStamp, nv0<? super Unit> nv0Var) {
        DictationTracer dictationTracer;
        try {
            try {
                SessionInfo sessionInfo = getSessionInfo();
                if (journeyEnabled$app()) {
                    DictationMetrics.INSTANCE.emitAttempted(getDeviceManufacturer(), getAndroidVersion(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
                    DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_ATTEMPTED, sessionInfo, (r28 & 4) != 0 ? null : null, (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : JourneyContext.copy$default(journeyContext$default(this, null, null, null, new Long(attemptStamp.getGeneration()), 7, null), attemptStamp.getAttemptId(), null, null, null, null, null, null, 126, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
                }
                dictationTracer = this;
            } catch (Exception e) {
                e = e;
                dictationTracer = this;
            }
            try {
                addBreadcrumb$default(dictationTracer, DictationLifecycleEvent.DICTATION_ATTEMPTED, null, 2, null);
            } catch (Exception e2) {
                e = e2;
                db0.m9174x("Tracing error in onDictationAttempted: ", e.getMessage(), KotlinExtensionKt.tag(dictationTracer), e);
                return Unit.f27308a;
            }
            return Unit.f27308a;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(2:3|(13:5|6|7|8|(1:(1:(10:12|13|14|15|16|17|(1:19)|20|21|22)(2:38|39))(4:40|41|42|43))(7:64|65|66|(2:68|(1:70))|71|(1:73)|57)|(3:46|47|(5:49|(3:51|(1:53)|54)|55|(8:58|15|16|17|(0)|20|21|22)|57))|45|16|17|(0)|20|21|22))|8|(0)(0)|(0)|45|16|17|(0)|20|21|22|(2:(0)|(1:34))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01dc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x01dd, code lost:
    
        r1 = r6;
        r6 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01d8 A[Catch: Exception -> 0x01dc, CancellationException -> 0x01fa, TryCatch #0 {Exception -> 0x01dc, blocks: (B:17:0x01b9, B:19:0x01d8, B:20:0x01e0), top: B:16:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onDictationCancelled(DictationCancellationReason dictationCancellationReason, String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        DictationTracer$onDictationCancelled$1 dictationTracer$onDictationCancelled$1;
        int i;
        String str4;
        String spanOperation;
        Ref$ObjectRef ref$ObjectRef;
        DictationTracer dictationTracer;
        String str5;
        Mutex mutex;
        String str6;
        DictationCancellationReason dictationCancellationReason2;
        Mutex mutex2;
        Ref$ObjectRef ref$ObjectRef2;
        DictationTracer dictationTracer2;
        DictationCancellationReason dictationCancellationReason3;
        String str7;
        String str8;
        DictationTracer dictationTracer3 = this;
        try {
            if (nv0Var instanceof DictationTracer$onDictationCancelled$1) {
                dictationTracer$onDictationCancelled$1 = (DictationTracer$onDictationCancelled$1) nv0Var;
                int i2 = dictationTracer$onDictationCancelled$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictationTracer$onDictationCancelled$1.label = i2 - Integer.MIN_VALUE;
                    DictationTracer$onDictationCancelled$1 dictationTracer$onDictationCancelled$12 = dictationTracer$onDictationCancelled$1;
                    Object obj = dictationTracer$onDictationCancelled$12.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictationTracer$onDictationCancelled$12.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        try {
                            SessionInfo sessionInfo = dictationTracer3.getSessionInfo();
                            TerminalBooking bookTerminal = dictationTracer3.attempts.bookTerminal(str);
                            if (dictationTracer3.journeyEnabled$app()) {
                                DictationMetrics.INSTANCE.emitCancelled(dictationCancellationReason, dictationTracer3.getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), str2);
                                if (bookTerminal != TerminalBooking.ALREADY_BOOKED) {
                                    DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_TERMINAL, sessionInfo, (r28 & 4) != 0 ? null : "cancelled", (r28 & 8) != 0 ? null : dictationCancellationReason.getKey(), (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default(dictationTracer3, str, null, null, null, 14, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : C3248c.m14842j(dictationTracer3.captureExtra(str), INSTANCE.httpFallbackExtra$app(str3)));
                                }
                            }
                            spanOperation = DictationLifecycleEvent.DICTATION_CANCELLED.getSpanOperation();
                            ref$ObjectRef = new Ref$ObjectRef();
                            Mutex mutex3 = dictationTracer3.mutex;
                            dictationTracer$onDictationCancelled$12.L$0 = dictationCancellationReason;
                            dictationTracer$onDictationCancelled$12.L$1 = str;
                            dictationTracer$onDictationCancelled$12.L$2 = null;
                            dictationTracer$onDictationCancelled$12.L$3 = null;
                            dictationTracer$onDictationCancelled$12.L$4 = dictationTracer3;
                            dictationTracer$onDictationCancelled$12.L$5 = "onDictationCancelled";
                            dictationTracer$onDictationCancelled$12.L$6 = null;
                            dictationTracer$onDictationCancelled$12.L$7 = null;
                            dictationTracer$onDictationCancelled$12.L$8 = null;
                            dictationTracer$onDictationCancelled$12.L$9 = spanOperation;
                            dictationTracer$onDictationCancelled$12.L$10 = ref$ObjectRef;
                            dictationTracer$onDictationCancelled$12.L$11 = mutex3;
                            dictationTracer$onDictationCancelled$12.L$12 = null;
                            dictationTracer$onDictationCancelled$12.label = 1;
                            if (mutex3.mo15604g(dictationTracer$onDictationCancelled$12) != coroutineSingletons) {
                                dictationTracer = dictationTracer3;
                                str5 = str;
                                mutex = mutex3;
                                str6 = "onDictationCancelled";
                                dictationCancellationReason2 = dictationCancellationReason;
                            }
                            return coroutineSingletons;
                        } catch (Exception e) {
                            e = e;
                            str4 = "onDictationCancelled";
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex2 = (Mutex) dictationTracer$onDictationCancelled$12.L$11;
                        ref$ObjectRef2 = (Ref$ObjectRef) dictationTracer$onDictationCancelled$12.L$10;
                        str7 = (String) dictationTracer$onDictationCancelled$12.L$9;
                        str6 = (String) dictationTracer$onDictationCancelled$12.L$5;
                        dictationTracer2 = (DictationTracer) dictationTracer$onDictationCancelled$12.L$4;
                        dictationCancellationReason3 = (DictationCancellationReason) dictationTracer$onDictationCancelled$12.L$0;
                        try {
                            AbstractC3244b.m14748b(obj);
                            dictationCancellationReason2 = dictationCancellationReason3;
                            spanOperation = str7;
                            ref$ObjectRef = ref$ObjectRef2;
                            mutex = mutex2;
                            mutex.mo15605p(null);
                            C2864f c2864f = new C2864f();
                            c2864f.f23938v = spanOperation;
                            c2864f.f23931B = "dictation.lifecycle";
                            c2864f.f23933M = SentryLevel.INFO;
                            c2864f.m13489d(dictationCancellationReason2.getKey(), "cancellation_reason");
                            str8 = (String) ref$ObjectRef.f27388d;
                            if (str8 != null) {
                                c2864f.m13489d(str8, "bubble_opportunity_id");
                            }
                            AbstractC3159y3.m13840a(c2864f);
                            return Unit.f27308a;
                        } catch (Throwable th) {
                            th = th;
                            dictationTracer = dictationTracer2;
                            try {
                                mutex2.mo15605p(null);
                                throw th;
                            } catch (Exception e2) {
                                e = e2;
                                str4 = str6;
                                dictationTracer3 = dictationTracer;
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                        }
                    }
                    mutex = (Mutex) dictationTracer$onDictationCancelled$12.L$11;
                    ref$ObjectRef = (Ref$ObjectRef) dictationTracer$onDictationCancelled$12.L$10;
                    String str9 = (String) dictationTracer$onDictationCancelled$12.L$9;
                    str4 = (String) dictationTracer$onDictationCancelled$12.L$5;
                    dictationTracer = (DictationTracer) dictationTracer$onDictationCancelled$12.L$4;
                    str5 = (String) dictationTracer$onDictationCancelled$12.L$1;
                    dictationCancellationReason2 = (DictationCancellationReason) dictationTracer$onDictationCancelled$12.L$0;
                    try {
                        AbstractC3244b.m14748b(obj);
                        spanOperation = str9;
                        str6 = str4;
                    } catch (Exception e3) {
                        e = e3;
                        dictationTracer3 = dictationTracer;
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                        return Unit.f27308a;
                    }
                    if (str5 != null) {
                        try {
                            if (str5.equals(dictationTracer3.currentSessionTranscriptionId)) {
                                ref$ObjectRef.f27388d = dictationTracer3.currentBubbleOpportunityId;
                                InterfaceC2866f1 interfaceC2866f1 = dictationTracer3.dictationTransaction;
                                if (interfaceC2866f1 != null) {
                                    InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(spanOperation, "Dictation cancelled");
                                    mo13485y.mo13478r(dictationCancellationReason2.getKey(), "cancellation_reason");
                                    String str10 = (String) ref$ObjectRef.f27388d;
                                    if (str10 != null) {
                                        mo13485y.mo13478r(str10, "bubble_opportunity_id");
                                    }
                                    mo13485y.mo13475o(SpanStatus.CANCELLED);
                                }
                                SpanStatus spanStatus = SpanStatus.CANCELLED;
                                dictationTracer$onDictationCancelled$12.L$0 = dictationCancellationReason2;
                                dictationTracer$onDictationCancelled$12.L$1 = null;
                                dictationTracer$onDictationCancelled$12.L$2 = null;
                                dictationTracer$onDictationCancelled$12.L$3 = null;
                                dictationTracer$onDictationCancelled$12.L$4 = dictationTracer;
                                dictationTracer$onDictationCancelled$12.L$5 = str6;
                                dictationTracer$onDictationCancelled$12.L$6 = null;
                                dictationTracer$onDictationCancelled$12.L$7 = null;
                                dictationTracer$onDictationCancelled$12.L$8 = null;
                                dictationTracer$onDictationCancelled$12.L$9 = spanOperation;
                                dictationTracer$onDictationCancelled$12.L$10 = ref$ObjectRef;
                                dictationTracer$onDictationCancelled$12.L$11 = mutex;
                                dictationTracer$onDictationCancelled$12.L$12 = null;
                                dictationTracer$onDictationCancelled$12.label = 2;
                                if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onDictationCancelled$12) != coroutineSingletons) {
                                    mutex2 = mutex;
                                    ref$ObjectRef2 = ref$ObjectRef;
                                    dictationTracer2 = dictationTracer;
                                    dictationCancellationReason3 = dictationCancellationReason2;
                                    str7 = spanOperation;
                                    dictationCancellationReason2 = dictationCancellationReason3;
                                    spanOperation = str7;
                                    ref$ObjectRef = ref$ObjectRef2;
                                    mutex = mutex2;
                                    mutex.mo15605p(null);
                                    C2864f c2864f2 = new C2864f();
                                    c2864f2.f23938v = spanOperation;
                                    c2864f2.f23931B = "dictation.lifecycle";
                                    c2864f2.f23933M = SentryLevel.INFO;
                                    c2864f2.m13489d(dictationCancellationReason2.getKey(), "cancellation_reason");
                                    str8 = (String) ref$ObjectRef.f27388d;
                                    if (str8 != null) {
                                    }
                                    AbstractC3159y3.m13840a(c2864f2);
                                    return Unit.f27308a;
                                }
                                return coroutineSingletons;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2 = mutex;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    dictationTracer2 = dictationTracer;
                    mutex.mo15605p(null);
                    C2864f c2864f22 = new C2864f();
                    c2864f22.f23938v = spanOperation;
                    c2864f22.f23931B = "dictation.lifecycle";
                    c2864f22.f23933M = SentryLevel.INFO;
                    c2864f22.m13489d(dictationCancellationReason2.getKey(), "cancellation_reason");
                    str8 = (String) ref$ObjectRef.f27388d;
                    if (str8 != null) {
                    }
                    AbstractC3159y3.m13840a(c2864f22);
                    return Unit.f27308a;
                }
            }
            if (i != 0) {
            }
            if (str5 != null) {
            }
            dictationTracer2 = dictationTracer;
            mutex.mo15605p(null);
            C2864f c2864f222 = new C2864f();
            c2864f222.f23938v = spanOperation;
            c2864f222.f23931B = "dictation.lifecycle";
            c2864f222.f23933M = SentryLevel.INFO;
            c2864f222.m13489d(dictationCancellationReason2.getKey(), "cancellation_reason");
            str8 = (String) ref$ObjectRef.f27388d;
            if (str8 != null) {
            }
            AbstractC3159y3.m13840a(c2864f222);
            return Unit.f27308a;
        } catch (CancellationException e4) {
            throw e4;
        }
        dictationTracer$onDictationCancelled$1 = new DictationTracer$onDictationCancelled$1(dictationTracer3, nv0Var);
        DictationTracer$onDictationCancelled$1 dictationTracer$onDictationCancelled$122 = dictationTracer$onDictationCancelled$1;
        Object obj2 = dictationTracer$onDictationCancelled$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onDictationCancelled$122.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0232 A[Catch: Exception -> 0x00bf, CancellationException -> 0x0275, LOOP:0: B:18:0x022c->B:20:0x0232, LOOP_END, TryCatch #0 {Exception -> 0x00bf, blocks: (B:17:0x0212, B:18:0x022c, B:20:0x0232, B:22:0x024a, B:24:0x0250, B:25:0x0253, B:46:0x00b8), top: B:45:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0250 A[Catch: Exception -> 0x00bf, CancellationException -> 0x0275, TryCatch #0 {Exception -> 0x00bf, blocks: (B:17:0x0212, B:18:0x022c, B:20:0x0232, B:22:0x024a, B:24:0x0250, B:25:0x0253, B:46:0x00b8), top: B:45:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019a A[Catch: all -> 0x018e, TryCatch #4 {all -> 0x018e, blocks: (B:71:0x0185, B:61:0x01d5, B:63:0x01dd, B:49:0x0192, B:51:0x019a, B:52:0x01a8, B:54:0x01ae, B:56:0x01c5, B:58:0x01cb, B:59:0x01ce), top: B:70:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d5 A[Catch: all -> 0x018e, TryCatch #4 {all -> 0x018e, blocks: (B:71:0x0185, B:61:0x01d5, B:63:0x01dd, B:49:0x0192, B:51:0x019a, B:52:0x01a8, B:54:0x01ae, B:56:0x01c5, B:58:0x01cb, B:59:0x01ce), top: B:70:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onDictationFailure(DictationFailureReason dictationFailureReason, String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        DictationTracer$onDictationFailure$1 dictationTracer$onDictationFailure$1;
        int i;
        String str4;
        String str5;
        String spanOperation;
        String str6;
        Mutex mutex;
        String str7;
        Map map;
        Ref$ObjectRef ref$ObjectRef;
        DictationTracer dictationTracer;
        Mutex mutex2;
        SpanStatus spanStatus;
        Ref$ObjectRef ref$ObjectRef2;
        Map map2;
        DictationTracer dictationTracer2;
        String str8;
        InterfaceC2866f1 interfaceC2866f1;
        String str9;
        DictationTracer dictationTracer3 = this;
        try {
            if (nv0Var instanceof DictationTracer$onDictationFailure$1) {
                dictationTracer$onDictationFailure$1 = (DictationTracer$onDictationFailure$1) nv0Var;
                int i2 = dictationTracer$onDictationFailure$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictationTracer$onDictationFailure$1.label = i2 - Integer.MIN_VALUE;
                    DictationTracer$onDictationFailure$1 dictationTracer$onDictationFailure$12 = dictationTracer$onDictationFailure$1;
                    Object obj = dictationTracer$onDictationFailure$12.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictationTracer$onDictationFailure$12.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        try {
                            SessionInfo sessionInfo = dictationTracer3.getSessionInfo();
                            if (str2 == null) {
                                String instantStartArmFor = dictationTracer3.attempts.instantStartArmFor(str);
                                if (instantStartArmFor == null) {
                                    instantStartArmFor = DictationTracerKt.UNRESOLVED_ARM;
                                }
                                str5 = instantStartArmFor;
                            } else {
                                str5 = str2;
                            }
                            TerminalBooking bookTerminal = dictationTracer3.attempts.bookTerminal(str);
                            if (dictationTracer3.journeyEnabled$app()) {
                                DictationMetrics.INSTANCE.emitFailure(dictationFailureReason, dictationTracer3.getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), str5);
                                if (bookTerminal != TerminalBooking.ALREADY_BOOKED) {
                                    DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_TERMINAL, sessionInfo, (r28 & 4) != 0 ? null : JourneyOutcome.FAILURE, (r28 & 8) != 0 ? null : dictationFailureReason.getKey(), (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default(dictationTracer3, str, null, null, null, 14, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : C3248c.m14842j(dictationTracer3.captureExtra(str), INSTANCE.httpFallbackExtra$app(str3)));
                                }
                            }
                            spanOperation = DictationLifecycleEvent.DICTATION_FAILURE.getSpanOperation();
                            Map m19856b = um3.m19856b(new Pair("failure_reason", dictationFailureReason.getKey()));
                            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                            Mutex mutex3 = dictationTracer3.mutex;
                            dictationTracer$onDictationFailure$12.L$0 = null;
                            dictationTracer$onDictationFailure$12.L$1 = str;
                            dictationTracer$onDictationFailure$12.L$2 = null;
                            dictationTracer$onDictationFailure$12.L$3 = null;
                            dictationTracer$onDictationFailure$12.L$4 = dictationTracer3;
                            dictationTracer$onDictationFailure$12.L$5 = "onDictationFailure";
                            dictationTracer$onDictationFailure$12.L$6 = null;
                            dictationTracer$onDictationFailure$12.L$7 = null;
                            dictationTracer$onDictationFailure$12.L$8 = null;
                            dictationTracer$onDictationFailure$12.L$9 = null;
                            dictationTracer$onDictationFailure$12.L$10 = spanOperation;
                            dictationTracer$onDictationFailure$12.L$11 = m19856b;
                            dictationTracer$onDictationFailure$12.L$12 = ref$ObjectRef3;
                            dictationTracer$onDictationFailure$12.L$13 = mutex3;
                            dictationTracer$onDictationFailure$12.L$14 = null;
                            dictationTracer$onDictationFailure$12.label = 1;
                            if (mutex3.mo15604g(dictationTracer$onDictationFailure$12) != coroutineSingletons) {
                                str6 = str;
                                mutex = mutex3;
                                str7 = "onDictationFailure";
                                map = m19856b;
                                ref$ObjectRef = ref$ObjectRef3;
                                dictationTracer = dictationTracer3;
                            }
                            return coroutineSingletons;
                        } catch (Exception e) {
                            e = e;
                            str4 = "onDictationFailure";
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mutex2 = (Mutex) dictationTracer$onDictationFailure$12.L$13;
                        ref$ObjectRef2 = (Ref$ObjectRef) dictationTracer$onDictationFailure$12.L$12;
                        map2 = (Map) dictationTracer$onDictationFailure$12.L$11;
                        str8 = (String) dictationTracer$onDictationFailure$12.L$10;
                        str7 = (String) dictationTracer$onDictationFailure$12.L$5;
                        dictationTracer2 = (DictationTracer) dictationTracer$onDictationFailure$12.L$4;
                        try {
                            AbstractC3244b.m14748b(obj);
                            spanOperation = str8;
                            dictationTracer = dictationTracer2;
                            map = map2;
                            ref$ObjectRef = ref$ObjectRef2;
                            mutex = mutex2;
                            str4 = str7;
                            mutex.mo15605p(null);
                            C2864f c2864f = new C2864f();
                            c2864f.f23938v = spanOperation;
                            c2864f.f23931B = "dictation.lifecycle";
                            c2864f.f23933M = SentryLevel.ERROR;
                            for (Map.Entry entry : map.entrySet()) {
                                c2864f.m13489d(entry.getValue().toString(), (String) entry.getKey());
                            }
                            str9 = (String) ref$ObjectRef.f27388d;
                            if (str9 != null) {
                                c2864f.m13489d(str9, "bubble_opportunity_id");
                            }
                            AbstractC3159y3.m13840a(c2864f);
                            return Unit.f27308a;
                        } catch (Throwable th) {
                            th = th;
                            dictationTracer = dictationTracer2;
                            try {
                                mutex2.mo15605p(null);
                                throw th;
                            } catch (Exception e2) {
                                e = e2;
                                str4 = str7;
                                dictationTracer3 = dictationTracer;
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                        }
                    }
                    mutex = (Mutex) dictationTracer$onDictationFailure$12.L$13;
                    ref$ObjectRef = (Ref$ObjectRef) dictationTracer$onDictationFailure$12.L$12;
                    map = (Map) dictationTracer$onDictationFailure$12.L$11;
                    String str10 = (String) dictationTracer$onDictationFailure$12.L$10;
                    str4 = (String) dictationTracer$onDictationFailure$12.L$5;
                    dictationTracer = (DictationTracer) dictationTracer$onDictationFailure$12.L$4;
                    str6 = (String) dictationTracer$onDictationFailure$12.L$1;
                    try {
                        AbstractC3244b.m14748b(obj);
                        spanOperation = str10;
                        str7 = str4;
                    } catch (Exception e3) {
                        e = e3;
                        dictationTracer3 = dictationTracer;
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                        return Unit.f27308a;
                    }
                    if (str6 != null) {
                        try {
                            if (str6.equals(dictationTracer3.currentSessionTranscriptionId)) {
                            }
                            if (str6 != null && str6.equals(dictationTracer3.currentSessionTranscriptionId)) {
                                spanStatus = SpanStatus.INTERNAL_ERROR;
                                dictationTracer$onDictationFailure$12.L$0 = null;
                                dictationTracer$onDictationFailure$12.L$1 = null;
                                dictationTracer$onDictationFailure$12.L$2 = null;
                                dictationTracer$onDictationFailure$12.L$3 = null;
                                dictationTracer$onDictationFailure$12.L$4 = dictationTracer;
                                dictationTracer$onDictationFailure$12.L$5 = str7;
                                dictationTracer$onDictationFailure$12.L$6 = null;
                                dictationTracer$onDictationFailure$12.L$7 = null;
                                dictationTracer$onDictationFailure$12.L$8 = null;
                                dictationTracer$onDictationFailure$12.L$9 = null;
                                dictationTracer$onDictationFailure$12.L$10 = spanOperation;
                                dictationTracer$onDictationFailure$12.L$11 = map;
                                dictationTracer$onDictationFailure$12.L$12 = ref$ObjectRef;
                                dictationTracer$onDictationFailure$12.L$13 = mutex;
                                dictationTracer$onDictationFailure$12.L$14 = null;
                                dictationTracer$onDictationFailure$12.label = 2;
                                if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onDictationFailure$12) != coroutineSingletons) {
                                    mutex2 = mutex;
                                    ref$ObjectRef2 = ref$ObjectRef;
                                    map2 = map;
                                    dictationTracer2 = dictationTracer;
                                    str8 = spanOperation;
                                    spanOperation = str8;
                                    dictationTracer = dictationTracer2;
                                    map = map2;
                                    ref$ObjectRef = ref$ObjectRef2;
                                    mutex = mutex2;
                                }
                                return coroutineSingletons;
                            }
                            str4 = str7;
                            mutex.mo15605p(null);
                            C2864f c2864f2 = new C2864f();
                            c2864f2.f23938v = spanOperation;
                            c2864f2.f23931B = "dictation.lifecycle";
                            c2864f2.f23933M = SentryLevel.ERROR;
                            while (r1.hasNext()) {
                            }
                            str9 = (String) ref$ObjectRef.f27388d;
                            if (str9 != null) {
                            }
                            AbstractC3159y3.m13840a(c2864f2);
                            return Unit.f27308a;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2 = mutex;
                            mutex2.mo15605p(null);
                            throw th;
                        }
                    }
                    ref$ObjectRef.f27388d = dictationTracer3.currentBubbleOpportunityId;
                    interfaceC2866f1 = dictationTracer3.dictationTransaction;
                    if (interfaceC2866f1 != null) {
                        InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(spanOperation, "Dictation failure");
                        for (Map.Entry entry2 : map.entrySet()) {
                            mo13485y.mo13478r(entry2.getValue(), (String) entry2.getKey());
                        }
                        String str11 = (String) ref$ObjectRef.f27388d;
                        if (str11 != null) {
                            mo13485y.mo13478r(str11, "bubble_opportunity_id");
                        }
                        mo13485y.mo13475o(SpanStatus.INTERNAL_ERROR);
                    }
                    if (str6 != null) {
                        spanStatus = SpanStatus.INTERNAL_ERROR;
                        dictationTracer$onDictationFailure$12.L$0 = null;
                        dictationTracer$onDictationFailure$12.L$1 = null;
                        dictationTracer$onDictationFailure$12.L$2 = null;
                        dictationTracer$onDictationFailure$12.L$3 = null;
                        dictationTracer$onDictationFailure$12.L$4 = dictationTracer;
                        dictationTracer$onDictationFailure$12.L$5 = str7;
                        dictationTracer$onDictationFailure$12.L$6 = null;
                        dictationTracer$onDictationFailure$12.L$7 = null;
                        dictationTracer$onDictationFailure$12.L$8 = null;
                        dictationTracer$onDictationFailure$12.L$9 = null;
                        dictationTracer$onDictationFailure$12.L$10 = spanOperation;
                        dictationTracer$onDictationFailure$12.L$11 = map;
                        dictationTracer$onDictationFailure$12.L$12 = ref$ObjectRef;
                        dictationTracer$onDictationFailure$12.L$13 = mutex;
                        dictationTracer$onDictationFailure$12.L$14 = null;
                        dictationTracer$onDictationFailure$12.label = 2;
                        if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onDictationFailure$12) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    str4 = str7;
                    mutex.mo15605p(null);
                    C2864f c2864f22 = new C2864f();
                    c2864f22.f23938v = spanOperation;
                    c2864f22.f23931B = "dictation.lifecycle";
                    c2864f22.f23933M = SentryLevel.ERROR;
                    while (r1.hasNext()) {
                    }
                    str9 = (String) ref$ObjectRef.f27388d;
                    if (str9 != null) {
                    }
                    AbstractC3159y3.m13840a(c2864f22);
                    return Unit.f27308a;
                }
            }
            if (i != 0) {
            }
            if (str6 != null) {
            }
            ref$ObjectRef.f27388d = dictationTracer3.currentBubbleOpportunityId;
            interfaceC2866f1 = dictationTracer3.dictationTransaction;
            if (interfaceC2866f1 != null) {
            }
            if (str6 != null) {
            }
            str4 = str7;
            mutex.mo15605p(null);
            C2864f c2864f222 = new C2864f();
            c2864f222.f23938v = spanOperation;
            c2864f222.f23931B = "dictation.lifecycle";
            c2864f222.f23933M = SentryLevel.ERROR;
            while (r1.hasNext()) {
            }
            str9 = (String) ref$ObjectRef.f27388d;
            if (str9 != null) {
            }
            AbstractC3159y3.m13840a(c2864f222);
            return Unit.f27308a;
        } catch (CancellationException e4) {
            throw e4;
        }
        dictationTracer$onDictationFailure$1 = new DictationTracer$onDictationFailure$1(dictationTracer3, nv0Var);
        DictationTracer$onDictationFailure$1 dictationTracer$onDictationFailure$122 = dictationTracer$onDictationFailure$1;
        Object obj2 = dictationTracer$onDictationFailure$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onDictationFailure$122.label;
    }

    public final Object onDictationRejected(DictationRejectionReason dictationRejectionReason, String str, AttemptStamp attemptStamp, nv0<? super Unit> nv0Var) {
        DictationTracer dictationTracer;
        DictationRejectionReason dictationRejectionReason2;
        String str2;
        String str3;
        String attemptId;
        try {
            try {
                SessionInfo sessionInfo = getSessionInfo();
                if (journeyEnabled$app()) {
                    dictationRejectionReason2 = dictationRejectionReason;
                    DictationMetrics.INSTANCE.emitRejected(dictationRejectionReason2, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
                    DictationJourneyLog dictationJourneyLog = DictationJourneyLog.INSTANCE;
                    JourneyNode journeyNode = JourneyNode.DICTATION_REJECTED;
                    String key = dictationRejectionReason2.getKey();
                    try {
                        JourneyContext journeyContext$default = journeyContext$default(this, null, str, null, attemptStamp != null ? new Long(attemptStamp.getGeneration()) : null, 5, null);
                        if (attemptStamp != null) {
                            attemptId = attemptStamp.getAttemptId();
                            if (attemptId == null) {
                            }
                            str3 = attemptId;
                            JourneyContext copy$default = JourneyContext.copy$default(journeyContext$default, str3, null, null, null, null, null, DictationTracerKt.processRepairState(), 62, null);
                            dictationTracer = this;
                            str2 = str;
                            try {
                                dictationJourneyLog.emit(journeyNode, sessionInfo, (r28 & 4) != 0 ? null : "rejected", (r28 & 8) != 0 ? null : key, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : copy$default, (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
                            } catch (Exception e) {
                                e = e;
                                db0.m9174x("Tracing error in onDictationRejected: ", e.getMessage(), KotlinExtensionKt.tag(dictationTracer), e);
                                return Unit.f27308a;
                            }
                        }
                        DictationAttempt peek = this.attempts.peek();
                        if (peek != null) {
                            attemptId = peek.getAttemptId();
                            str3 = attemptId;
                            JourneyContext copy$default2 = JourneyContext.copy$default(journeyContext$default, str3, null, null, null, null, null, DictationTracerKt.processRepairState(), 62, null);
                            dictationTracer = this;
                            str2 = str;
                            dictationJourneyLog.emit(journeyNode, sessionInfo, (r28 & 4) != 0 ? null : "rejected", (r28 & 8) != 0 ? null : key, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : copy$default2, (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
                        } else {
                            str3 = null;
                            JourneyContext copy$default22 = JourneyContext.copy$default(journeyContext$default, str3, null, null, null, null, null, DictationTracerKt.processRepairState(), 62, null);
                            dictationTracer = this;
                            str2 = str;
                            dictationJourneyLog.emit(journeyNode, sessionInfo, (r28 & 4) != 0 ? null : "rejected", (r28 & 8) != 0 ? null : key, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : copy$default22, (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        dictationTracer = this;
                        db0.m9174x("Tracing error in onDictationRejected: ", e.getMessage(), KotlinExtensionKt.tag(dictationTracer), e);
                        return Unit.f27308a;
                    }
                } else {
                    dictationTracer = this;
                    dictationRejectionReason2 = dictationRejectionReason;
                    str2 = str;
                }
                DictationAttemptRegistry dictationAttemptRegistry = dictationTracer.attempts;
                if (attemptStamp != null) {
                    dictationAttemptRegistry.markConcluded(attemptStamp.getGeneration());
                } else {
                    dictationAttemptRegistry.bookTerminal(null);
                }
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put("rejection_reason", dictationRejectionReason2.getKey());
                if (str2 != null) {
                    mapBuilder.put("bubble_opportunity_id", str2);
                }
                dictationTracer.addBreadcrumb(DictationLifecycleEvent.DICTATION_REJECTED, mapBuilder.m14824b());
            } catch (Exception e3) {
                e = e3;
                dictationTracer = this;
            }
            return Unit.f27308a;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|8|(1:(5:(1:(15:13|14|15|16|17|18|(2:21|19)|22|23|25|26|(1:28)|29|30|31)(2:49|50))(18:51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|(12:69|17|18|(1:19)|22|23|25|26|(0)|29|30|31)|68)|48|39|40|41)(4:86|87|88|89))(6:113|114|115|(7:117|(1:119)|(1:121)|(1:123)|124|(1:126)|68)|30|31)|90|91|(7:94|95|96|97|98|(15:100|54|55|56|57|58|59|60|61|62|63|64|65|66|(0))|68)(15:93|55|56|57|58|59|60|61|62|63|64|65|66|(0)|68)))|132|6|7|8|(0)(0)|90|91|(0)(0)|(2:(0)|(1:42))) */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02d0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02d1, code lost:
    
        r2 = null;
        r9 = r10;
        r6 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0257 A[Catch: all -> 0x026b, LOOP:0: B:19:0x0251->B:21:0x0257, LOOP_END, TryCatch #5 {all -> 0x026b, blocks: (B:18:0x01fc, B:19:0x0251, B:21:0x0257, B:23:0x0270), top: B:17:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x027e A[Catch: Exception -> 0x02a5, CancellationException -> 0x02f4, TryCatch #6 {CancellationException -> 0x02f4, blocks: (B:26:0x0275, B:28:0x027e, B:29:0x02aa, B:40:0x02d7, B:41:0x02da, B:88:0x00e1, B:115:0x00f2, B:117:0x011a, B:119:0x0121, B:121:0x012c, B:123:0x0133, B:124:0x0138), top: B:8:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onDictationStarted(String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        DictationTracer$onDictationStarted$1 dictationTracer$onDictationStarted$1;
        int i;
        String str4;
        DictationLifecycleEvent dictationLifecycleEvent;
        String str5;
        Map<String, ? extends Object> map;
        String str6;
        Mutex mutex;
        String str7;
        DictationTracer dictationTracer;
        Object obj;
        DictationTracer dictationTracer2;
        String str8;
        SessionInfo sessionInfo;
        String str9;
        String str10;
        DictationLifecycleEvent dictationLifecycleEvent2;
        String str11;
        Map<String, ? extends Object> map2;
        Mutex mutex2;
        DictationLifecycleEvent dictationLifecycleEvent3;
        String str12;
        DictationTracer dictationTracer3;
        String str13;
        String str14;
        String str15;
        Mutex mutex3;
        String str16;
        DictationTracer dictationTracer4;
        Object startTransaction$default;
        String str17;
        DictationLifecycleEvent dictationLifecycleEvent4;
        Map<String, ? extends Object> map3;
        String str18;
        String str19;
        DictationTracer dictationTracer5 = this;
        try {
            if (nv0Var instanceof DictationTracer$onDictationStarted$1) {
                dictationTracer$onDictationStarted$1 = (DictationTracer$onDictationStarted$1) nv0Var;
                int i2 = dictationTracer$onDictationStarted$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictationTracer$onDictationStarted$1.label = i2 - Integer.MIN_VALUE;
                    DictationTracer$onDictationStarted$1 dictationTracer$onDictationStarted$12 = dictationTracer$onDictationStarted$1;
                    Object obj2 = dictationTracer$onDictationStarted$12.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictationTracer$onDictationStarted$12.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        str4 = "onDictationStarted";
                        try {
                            dictationLifecycleEvent = DictationLifecycleEvent.DICTATION_STARTED;
                            if (EventDeduplicator.shouldEmit$default(dictationTracer5.deduplicator, dictationLifecycleEvent.getSpanOperation() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str2, 0L, 2, null)) {
                                MapBuilder mapBuilder = new MapBuilder();
                                if (str != null) {
                                    mapBuilder.put("package_name", str);
                                }
                                if (str2 != null) {
                                    mapBuilder.put("transcription_id", str2);
                                }
                                if (str3 != null) {
                                    mapBuilder.put("bubble_opportunity_id", str3);
                                }
                                MapBuilder m14824b = mapBuilder.m14824b();
                                dictationTracer5.currentBubbleOpportunityId = str3;
                                Mutex mutex4 = dictationTracer5.mutex;
                                dictationTracer$onDictationStarted$12.L$0 = str;
                                dictationTracer$onDictationStarted$12.L$1 = str2;
                                dictationTracer$onDictationStarted$12.L$2 = str3;
                                dictationTracer$onDictationStarted$12.L$3 = dictationTracer5;
                                dictationTracer$onDictationStarted$12.L$4 = "onDictationStarted";
                                dictationTracer$onDictationStarted$12.L$5 = null;
                                dictationTracer$onDictationStarted$12.L$6 = dictationLifecycleEvent;
                                dictationTracer$onDictationStarted$12.L$7 = mutex4;
                                dictationTracer$onDictationStarted$12.L$8 = null;
                                dictationTracer$onDictationStarted$12.L$9 = m14824b;
                                dictationTracer$onDictationStarted$12.label = 1;
                                if (mutex4.mo15604g(dictationTracer$onDictationStarted$12) != coroutineSingletons) {
                                    str5 = str2;
                                    map = m14824b;
                                    str6 = str3;
                                    mutex = mutex4;
                                    str7 = str;
                                    dictationTracer = dictationTracer5;
                                }
                                return coroutineSingletons;
                            }
                        } catch (Exception e) {
                            e = e;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer5), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        return Unit.f27308a;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            sessionInfo = (SessionInfo) dictationTracer$onDictationStarted$12.L$10;
                            map = (Map) dictationTracer$onDictationStarted$12.L$9;
                            mutex = (Mutex) dictationTracer$onDictationStarted$12.L$7;
                            dictationLifecycleEvent2 = (DictationLifecycleEvent) dictationTracer$onDictationStarted$12.L$6;
                            str11 = (String) dictationTracer$onDictationStarted$12.L$4;
                            dictationTracer = (DictationTracer) dictationTracer$onDictationStarted$12.L$3;
                            str6 = (String) dictationTracer$onDictationStarted$12.L$2;
                            str5 = (String) dictationTracer$onDictationStarted$12.L$1;
                            str7 = (String) dictationTracer$onDictationStarted$12.L$0;
                            try {
                                AbstractC3244b.m14748b(obj2);
                                map2 = map;
                                mutex2 = mutex;
                                dictationLifecycleEvent3 = dictationLifecycleEvent2;
                                str12 = str11;
                                dictationTracer3 = dictationTracer;
                                str13 = str5;
                                str14 = str7;
                                SessionInfo sessionInfo2 = sessionInfo;
                                str15 = str6;
                                try {
                                    SentryTransactionManager sentryTransactionManager = dictationTracer5.transactionManager;
                                    dictationTracer$onDictationStarted$12.L$0 = str14;
                                    dictationTracer$onDictationStarted$12.L$1 = str13;
                                    dictationTracer$onDictationStarted$12.L$2 = str15;
                                    dictationTracer$onDictationStarted$12.L$3 = dictationTracer3;
                                    dictationTracer$onDictationStarted$12.L$4 = str12;
                                    str16 = str12;
                                    try {
                                        dictationTracer$onDictationStarted$12.L$5 = null;
                                        dictationTracer$onDictationStarted$12.L$6 = dictationLifecycleEvent3;
                                        dictationTracer$onDictationStarted$12.L$7 = mutex2;
                                        dictationTracer$onDictationStarted$12.L$8 = null;
                                        dictationTracer$onDictationStarted$12.L$9 = map2;
                                        dictationTracer$onDictationStarted$12.L$10 = null;
                                        dictationTracer$onDictationStarted$12.L$11 = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        mutex3 = mutex2;
                                        obj = null;
                                        dictationTracer4 = dictationTracer3;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    mutex3 = mutex2;
                                    str16 = str12;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str8 = str11;
                                dictationTracer2 = dictationTracer;
                            }
                            try {
                                dictationTracer$onDictationStarted$12.label = 3;
                                dictationTracer4 = dictationTracer3;
                                mutex3 = mutex2;
                                obj = null;
                                try {
                                    startTransaction$default = SentryTransactionManager.startTransaction$default(sentryTransactionManager, "dictation.lifecycle", "dictation.lifecycle", sessionInfo2, map2, null, dictationTracer$onDictationStarted$12, 16, null);
                                    if (startTransaction$default != coroutineSingletons) {
                                        str17 = str15;
                                        dictationLifecycleEvent4 = dictationLifecycleEvent3;
                                        dictationTracer2 = dictationTracer4;
                                        obj2 = startTransaction$default;
                                        map3 = map2;
                                        mutex = mutex3;
                                        str18 = str13;
                                        str19 = str14;
                                        TransactionHandle transactionHandle = (TransactionHandle) obj2;
                                        dictationTracer5.dictationTransactionId = transactionHandle.getTransactionId();
                                        dictationTracer5.dictationTransaction = transactionHandle.getSpan();
                                        dictationTracer5.currentSessionTranscriptionId = str18;
                                        dictationTracer5.lastStartedCorrelation = new DictationCorrelation(str18, str17);
                                        DictationAttemptRegistry dictationAttemptRegistry = dictationTracer5.attempts;
                                        b10 b10Var = new b10(12);
                                        b10Var.f7369e = str18;
                                        VarHandle.storeStoreFence();
                                        dictationAttemptRegistry.update(b10Var);
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer5), "Sentry: dictation.lifecycle transactionId=" + transactionHandle.getTransactionId());
                                        InterfaceC2866f1 mo13485y = transactionHandle.getSpan().mo13485y(dictationLifecycleEvent4.getSpanOperation(), "Dictation started");
                                        while (r5.hasNext()) {
                                        }
                                        mo13485y.mo13475o(SpanStatus.OK);
                                        mutex.mo15605p(obj);
                                        if (dictationTracer5.journeyEnabled$app()) {
                                        }
                                        dictationTracer5.addBreadcrumb(dictationLifecycleEvent4, map3);
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer5), "Sentry: dictation.lifecycle transaction started");
                                        return Unit.f27308a;
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th4) {
                                    th = th4;
                                    dictationTracer2 = dictationTracer4;
                                    str8 = str16;
                                    mutex = mutex3;
                                    mutex.mo15605p(obj);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                mutex3 = mutex2;
                                dictationTracer4 = dictationTracer3;
                                obj = null;
                                dictationTracer2 = dictationTracer4;
                                str8 = str16;
                                mutex = mutex3;
                                mutex.mo15605p(obj);
                                throw th;
                            }
                        }
                        if (i != 3) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        map3 = (Map) dictationTracer$onDictationStarted$12.L$9;
                        Mutex mutex5 = (Mutex) dictationTracer$onDictationStarted$12.L$7;
                        DictationLifecycleEvent dictationLifecycleEvent5 = (DictationLifecycleEvent) dictationTracer$onDictationStarted$12.L$6;
                        str8 = (String) dictationTracer$onDictationStarted$12.L$4;
                        DictationTracer dictationTracer6 = (DictationTracer) dictationTracer$onDictationStarted$12.L$3;
                        String str20 = (String) dictationTracer$onDictationStarted$12.L$2;
                        String str21 = (String) dictationTracer$onDictationStarted$12.L$1;
                        str19 = (String) dictationTracer$onDictationStarted$12.L$0;
                        try {
                            AbstractC3244b.m14748b(obj2);
                            dictationTracer2 = dictationTracer6;
                            str18 = str21;
                            str16 = str8;
                            str17 = str20;
                            dictationLifecycleEvent4 = dictationLifecycleEvent5;
                            mutex = mutex5;
                            obj = null;
                            try {
                                TransactionHandle transactionHandle2 = (TransactionHandle) obj2;
                                dictationTracer5.dictationTransactionId = transactionHandle2.getTransactionId();
                                dictationTracer5.dictationTransaction = transactionHandle2.getSpan();
                                dictationTracer5.currentSessionTranscriptionId = str18;
                                dictationTracer5.lastStartedCorrelation = new DictationCorrelation(str18, str17);
                                DictationAttemptRegistry dictationAttemptRegistry2 = dictationTracer5.attempts;
                                b10 b10Var2 = new b10(12);
                                b10Var2.f7369e = str18;
                                VarHandle.storeStoreFence();
                                dictationAttemptRegistry2.update(b10Var2);
                                FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer5), "Sentry: dictation.lifecycle transactionId=" + transactionHandle2.getTransactionId());
                                InterfaceC2866f1 mo13485y2 = transactionHandle2.getSpan().mo13485y(dictationLifecycleEvent4.getSpanOperation(), "Dictation started");
                                for (Map.Entry<String, ? extends Object> entry : map3.entrySet()) {
                                    mo13485y2.mo13478r(entry.getValue(), entry.getKey());
                                }
                                mo13485y2.mo13475o(SpanStatus.OK);
                                try {
                                    mutex.mo15605p(obj);
                                    if (dictationTracer5.journeyEnabled$app()) {
                                        DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_STARTED, dictationTracer5.getSessionInfo(), (r28 & 4) != 0 ? null : null, (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default(dictationTracer5, str18, str17, str19, null, 8, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : null);
                                    }
                                    dictationTracer5.addBreadcrumb(dictationLifecycleEvent4, map3);
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer5), "Sentry: dictation.lifecycle transaction started");
                                } catch (Exception e2) {
                                    e = e2;
                                    dictationTracer5 = dictationTracer2;
                                    str4 = str16;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer5), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                    return Unit.f27308a;
                                }
                                return Unit.f27308a;
                            } catch (Throwable th6) {
                                th = th6;
                                str8 = str16;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            mutex = mutex5;
                            dictationTracer2 = dictationTracer6;
                        }
                        obj = null;
                        try {
                            mutex.mo15605p(obj);
                            throw th;
                        } catch (Exception e3) {
                            e = e3;
                            str4 = str8;
                            dictationTracer5 = dictationTracer2;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer5), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                    }
                    Map<String, ? extends Object> map4 = (Map) dictationTracer$onDictationStarted$12.L$9;
                    Mutex mutex6 = (Mutex) dictationTracer$onDictationStarted$12.L$7;
                    DictationLifecycleEvent dictationLifecycleEvent6 = (DictationLifecycleEvent) dictationTracer$onDictationStarted$12.L$6;
                    str4 = (String) dictationTracer$onDictationStarted$12.L$4;
                    dictationTracer = (DictationTracer) dictationTracer$onDictationStarted$12.L$3;
                    str6 = (String) dictationTracer$onDictationStarted$12.L$2;
                    str5 = (String) dictationTracer$onDictationStarted$12.L$1;
                    str7 = (String) dictationTracer$onDictationStarted$12.L$0;
                    try {
                        AbstractC3244b.m14748b(obj2);
                        dictationLifecycleEvent = dictationLifecycleEvent6;
                        mutex = mutex6;
                        map = map4;
                    } catch (Exception e4) {
                        e = e4;
                        dictationTracer5 = dictationTracer;
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer5), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                        return Unit.f27308a;
                    }
                    sessionInfo = dictationTracer5.getSessionInfo();
                    str9 = dictationTracer5.dictationTransactionId;
                    if (str9 != null) {
                        map2 = map;
                        mutex2 = mutex;
                        dictationLifecycleEvent3 = dictationLifecycleEvent;
                        str12 = str4;
                        dictationTracer3 = dictationTracer;
                        str13 = str5;
                        str14 = str7;
                        SessionInfo sessionInfo22 = sessionInfo;
                        str15 = str6;
                        SentryTransactionManager sentryTransactionManager2 = dictationTracer5.transactionManager;
                        dictationTracer$onDictationStarted$12.L$0 = str14;
                        dictationTracer$onDictationStarted$12.L$1 = str13;
                        dictationTracer$onDictationStarted$12.L$2 = str15;
                        dictationTracer$onDictationStarted$12.L$3 = dictationTracer3;
                        dictationTracer$onDictationStarted$12.L$4 = str12;
                        str16 = str12;
                        dictationTracer$onDictationStarted$12.L$5 = null;
                        dictationTracer$onDictationStarted$12.L$6 = dictationLifecycleEvent3;
                        dictationTracer$onDictationStarted$12.L$7 = mutex2;
                        dictationTracer$onDictationStarted$12.L$8 = null;
                        dictationTracer$onDictationStarted$12.L$9 = map2;
                        dictationTracer$onDictationStarted$12.L$10 = null;
                        dictationTracer$onDictationStarted$12.L$11 = null;
                        dictationTracer$onDictationStarted$12.label = 3;
                        dictationTracer4 = dictationTracer3;
                        mutex3 = mutex2;
                        obj = null;
                        startTransaction$default = SentryTransactionManager.startTransaction$default(sentryTransactionManager2, "dictation.lifecycle", "dictation.lifecycle", sessionInfo22, map2, null, dictationTracer$onDictationStarted$12, 16, null);
                        if (startTransaction$default != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    try {
                        SentryTransactionManager sentryTransactionManager3 = dictationTracer5.transactionManager;
                        SpanStatus spanStatus = SpanStatus.CANCELLED;
                        dictationTracer$onDictationStarted$12.L$0 = str7;
                        dictationTracer$onDictationStarted$12.L$1 = str5;
                        dictationTracer$onDictationStarted$12.L$2 = str6;
                        dictationTracer$onDictationStarted$12.L$3 = dictationTracer;
                        dictationTracer$onDictationStarted$12.L$4 = str4;
                        str10 = str4;
                        try {
                            dictationTracer$onDictationStarted$12.L$5 = null;
                            dictationTracer$onDictationStarted$12.L$6 = dictationLifecycleEvent;
                            dictationTracer$onDictationStarted$12.L$7 = mutex;
                            dictationTracer$onDictationStarted$12.L$8 = null;
                            dictationTracer$onDictationStarted$12.L$9 = map;
                            dictationTracer$onDictationStarted$12.L$10 = sessionInfo;
                            dictationTracer$onDictationStarted$12.L$11 = null;
                            dictationTracer$onDictationStarted$12.label = 2;
                            if (sentryTransactionManager3.finishTransaction(str9, spanStatus, dictationTracer$onDictationStarted$12) != coroutineSingletons) {
                                dictationLifecycleEvent2 = dictationLifecycleEvent;
                                str11 = str10;
                                map2 = map;
                                mutex2 = mutex;
                                dictationLifecycleEvent3 = dictationLifecycleEvent2;
                                str12 = str11;
                                dictationTracer3 = dictationTracer;
                                str13 = str5;
                                str14 = str7;
                                SessionInfo sessionInfo222 = sessionInfo;
                                str15 = str6;
                                SentryTransactionManager sentryTransactionManager22 = dictationTracer5.transactionManager;
                                dictationTracer$onDictationStarted$12.L$0 = str14;
                                dictationTracer$onDictationStarted$12.L$1 = str13;
                                dictationTracer$onDictationStarted$12.L$2 = str15;
                                dictationTracer$onDictationStarted$12.L$3 = dictationTracer3;
                                dictationTracer$onDictationStarted$12.L$4 = str12;
                                str16 = str12;
                                dictationTracer$onDictationStarted$12.L$5 = null;
                                dictationTracer$onDictationStarted$12.L$6 = dictationLifecycleEvent3;
                                dictationTracer$onDictationStarted$12.L$7 = mutex2;
                                dictationTracer$onDictationStarted$12.L$8 = null;
                                dictationTracer$onDictationStarted$12.L$9 = map2;
                                dictationTracer$onDictationStarted$12.L$10 = null;
                                dictationTracer$onDictationStarted$12.L$11 = null;
                                dictationTracer$onDictationStarted$12.label = 3;
                                dictationTracer4 = dictationTracer3;
                                mutex3 = mutex2;
                                obj = null;
                                startTransaction$default = SentryTransactionManager.startTransaction$default(sentryTransactionManager22, "dictation.lifecycle", "dictation.lifecycle", sessionInfo222, map2, null, dictationTracer$onDictationStarted$12, 16, null);
                                if (startTransaction$default != coroutineSingletons) {
                                }
                            }
                            return coroutineSingletons;
                        } catch (Throwable th8) {
                            th = th8;
                            dictationTracer2 = dictationTracer;
                            str8 = str10;
                            obj = null;
                            mutex.mo15605p(obj);
                            throw th;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str10 = str4;
                    }
                }
            }
            if (i != 0) {
            }
            sessionInfo = dictationTracer5.getSessionInfo();
            str9 = dictationTracer5.dictationTransactionId;
            if (str9 != null) {
            }
        } catch (CancellationException e5) {
            throw e5;
        }
        dictationTracer$onDictationStarted$1 = new DictationTracer$onDictationStarted$1(dictationTracer5, nv0Var);
        DictationTracer$onDictationStarted$1 dictationTracer$onDictationStarted$122 = dictationTracer$onDictationStarted$1;
        Object obj22 = dictationTracer$onDictationStarted$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onDictationStarted$122.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013f A[Catch: all -> 0x016b, TryCatch #2 {all -> 0x016b, blocks: (B:15:0x013b, B:17:0x013f, B:18:0x0151, B:20:0x0157, B:22:0x016d), top: B:14:0x013b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onDictationStopped(String str, Integer num, nv0<? super Unit> nv0Var) {
        DictationTracer$onDictationStopped$1 dictationTracer$onDictationStopped$1;
        int i;
        String str2;
        Mutex mutex;
        DictationLifecycleEvent dictationLifecycleEvent;
        Map<String, ? extends Object> map;
        Map m14835c;
        InterfaceC2866f1 interfaceC2866f1;
        DictationTracer dictationTracer = this;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onDictationStopped$1) {
                    dictationTracer$onDictationStopped$1 = (DictationTracer$onDictationStopped$1) nv0Var;
                    int i2 = dictationTracer$onDictationStopped$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onDictationStopped$1.label = i2 - Integer.MIN_VALUE;
                        DictationTracer$onDictationStopped$1 dictationTracer$onDictationStopped$12 = dictationTracer$onDictationStopped$1;
                        Object obj = dictationTracer$onDictationStopped$12.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onDictationStopped$12.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            try {
                                DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.DICTATION_STOPPED;
                                if (EventDeduplicator.shouldEmit$default(dictationTracer.deduplicator, dictationLifecycleEvent2.getSpanOperation() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str, 0L, 2, null)) {
                                    MapBuilder mapBuilder = new MapBuilder();
                                    if (str != null) {
                                        mapBuilder.put("transcription_id", str);
                                    }
                                    if (num != null) {
                                        mapBuilder.put("text_length", new Integer(num.intValue()));
                                    }
                                    mapBuilder.put("submit", Boolean.TRUE);
                                    MapBuilder m14824b = mapBuilder.m14824b();
                                    SessionInfo sessionInfo = dictationTracer.getSessionInfo();
                                    if (dictationTracer.journeyEnabled$app()) {
                                        DictationMetrics.INSTANCE.emitStopped(dictationTracer.getDeviceManufacturer(), dictationTracer.getAndroidVersion(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
                                        DictationJourneyLog dictationJourneyLog = DictationJourneyLog.INSTANCE;
                                        JourneyNode journeyNode = JourneyNode.DICTATION_STOPPED;
                                        JourneyContext journeyContext$default = journeyContext$default(dictationTracer, str, null, null, null, 14, null);
                                        if (num != null) {
                                            m14835c = um3.m19856b(new Pair("text_length", String.valueOf(num.intValue())));
                                            if (m14835c == null) {
                                            }
                                            dictationJourneyLog.emit(journeyNode, sessionInfo, (r28 & 4) != 0 ? null : null, (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default, (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : m14835c);
                                        }
                                        m14835c = C3248c.m14835c();
                                        dictationJourneyLog.emit(journeyNode, sessionInfo, (r28 & 4) != 0 ? null : null, (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default, (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : m14835c);
                                    }
                                    mutex = dictationTracer.mutex;
                                    dictationTracer$onDictationStopped$12.L$0 = null;
                                    dictationTracer$onDictationStopped$12.L$1 = null;
                                    dictationTracer$onDictationStopped$12.L$2 = dictationTracer;
                                    dictationTracer$onDictationStopped$12.L$3 = "onDictationStopped";
                                    dictationTracer$onDictationStopped$12.L$4 = null;
                                    dictationTracer$onDictationStopped$12.L$5 = dictationLifecycleEvent2;
                                    dictationTracer$onDictationStopped$12.L$6 = null;
                                    dictationTracer$onDictationStopped$12.L$7 = mutex;
                                    dictationTracer$onDictationStopped$12.L$8 = null;
                                    dictationTracer$onDictationStopped$12.L$9 = m14824b;
                                    dictationTracer$onDictationStopped$12.label = 1;
                                    if (mutex.mo15604g(dictationTracer$onDictationStopped$12) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    dictationLifecycleEvent = dictationLifecycleEvent2;
                                    map = m14824b;
                                }
                            } catch (Exception e) {
                                e = e;
                                str2 = "onDictationStopped";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str2, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                            return Unit.f27308a;
                        }
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        map = (Map) dictationTracer$onDictationStopped$12.L$9;
                        mutex = (Mutex) dictationTracer$onDictationStopped$12.L$7;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onDictationStopped$12.L$5;
                        str2 = (String) dictationTracer$onDictationStopped$12.L$3;
                        DictationTracer dictationTracer2 = (DictationTracer) dictationTracer$onDictationStopped$12.L$2;
                        try {
                            AbstractC3244b.m14748b(obj);
                        } catch (Exception e2) {
                            e = e2;
                            dictationTracer = dictationTracer2;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str2, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        interfaceC2866f1 = dictationTracer.dictationTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Dictation stopped for transcription");
                            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.OK);
                        }
                        mutex.mo15605p(null);
                        dictationTracer.addBreadcrumb(dictationLifecycleEvent, map);
                        return Unit.f27308a;
                    }
                }
                interfaceC2866f1 = dictationTracer.dictationTransaction;
                if (interfaceC2866f1 != null) {
                }
                mutex.mo15605p(null);
                dictationTracer.addBreadcrumb(dictationLifecycleEvent, map);
                return Unit.f27308a;
            } catch (Throwable th) {
                mutex.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (CancellationException e3) {
            throw e3;
        }
        dictationTracer$onDictationStopped$1 = new DictationTracer$onDictationStopped$1(dictationTracer, nv0Var);
        DictationTracer$onDictationStopped$1 dictationTracer$onDictationStopped$122 = dictationTracer$onDictationStopped$1;
        Object obj2 = dictationTracer$onDictationStopped$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onDictationStopped$122.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02b5 A[Catch: Exception -> 0x00ce, CancellationException -> 0x02da, LOOP:0: B:18:0x02af->B:20:0x02b5, LOOP_END, TryCatch #0 {Exception -> 0x00ce, blocks: (B:17:0x0295, B:18:0x02af, B:20:0x02b5, B:22:0x02cd, B:24:0x02d3, B:25:0x02d6, B:46:0x00c3), top: B:45:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02d3 A[Catch: Exception -> 0x00ce, CancellationException -> 0x02da, TryCatch #0 {Exception -> 0x00ce, blocks: (B:17:0x0295, B:18:0x02af, B:20:0x02b5, B:22:0x02cd, B:24:0x02d3, B:25:0x02d6, B:46:0x00c3), top: B:45:0x00c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onDictationSuccess(int i, String str, String str2, Long l, String str3, boolean z, String str4, String str5, nv0<? super Unit> nv0Var) {
        DictationTracer$onDictationSuccess$1 dictationTracer$onDictationSuccess$1;
        int i2;
        String str6;
        String str7;
        MapBuilder mapBuilder;
        Mutex mutex;
        boolean z2;
        String str8;
        Mutex mutex2;
        Map map;
        DictationTracer dictationTracer;
        Ref$ObjectRef ref$ObjectRef;
        Mutex mutex3;
        String str9;
        Object obj;
        Map map2;
        Ref$ObjectRef ref$ObjectRef2;
        DictationTracer dictationTracer2;
        String str10;
        DictationTracer dictationTracer3 = this;
        int i3 = i;
        try {
            if (nv0Var instanceof DictationTracer$onDictationSuccess$1) {
                dictationTracer$onDictationSuccess$1 = (DictationTracer$onDictationSuccess$1) nv0Var;
                int i4 = dictationTracer$onDictationSuccess$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    dictationTracer$onDictationSuccess$1.label = i4 - Integer.MIN_VALUE;
                    DictationTracer$onDictationSuccess$1 dictationTracer$onDictationSuccess$12 = dictationTracer$onDictationSuccess$1;
                    Object obj2 = dictationTracer$onDictationSuccess$12.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i2 = dictationTracer$onDictationSuccess$12.label;
                    if (i2 != 0) {
                        AbstractC3244b.m14748b(obj2);
                        str6 = "onDictationSuccess";
                        try {
                            MapBuilder mapBuilder2 = new MapBuilder();
                            try {
                                mapBuilder2.put("text_length", new Integer(i3));
                                mapBuilder2.put("transcription_status", str2);
                                mapBuilder2.put("insert_status", "success");
                                if (str != null) {
                                    try {
                                        mapBuilder2.put("transcription_id", str);
                                    } catch (Exception e) {
                                        e = e;
                                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str6, ": ", e.getMessage()), (Throwable) e);
                                        return Unit.f27308a;
                                    }
                                }
                                MapBuilder m14824b = mapBuilder2.m14824b();
                                SessionInfo sessionInfo = dictationTracer3.getSessionInfo();
                                TerminalBooking bookTerminal = dictationTracer3.attempts.bookTerminal(str);
                                if (dictationTracer3.journeyEnabled$app()) {
                                    DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
                                    dictationMetrics.emitSuccess(dictationTracer3.getDeviceManufacturer(), dictationTracer3.getAndroidVersion(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
                                    if (l != null) {
                                        dictationMetrics.emitLatency(l.longValue(), dictationTracer3.getDeviceManufacturer(), str3 == null ? "unknown" : str3, sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), z, str4);
                                    }
                                    if (bookTerminal != TerminalBooking.ALREADY_BOOKED) {
                                        DictationJourneyLog dictationJourneyLog = DictationJourneyLog.INSTANCE;
                                        JourneyNode journeyNode = JourneyNode.DICTATION_TERMINAL;
                                        str7 = "onDictationSuccess";
                                        mapBuilder = m14824b;
                                        try {
                                            JourneyContext journeyContext$default = journeyContext$default(dictationTracer3, str, null, null, null, 14, null);
                                            if (str3 != null) {
                                                journeyContext$default = JourneyContext.copy$default(journeyContext$default, null, null, null, null, null, str3, null, 95, null);
                                            }
                                            dictationJourneyLog.emit(journeyNode, sessionInfo, (r28 & 4) != 0 ? null : "success", (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default, (r28 & 32) != 0 ? null : l, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : C3248c.m14842j(C3248c.m14842j(C3248c.m14838f(new Pair("is_fallback", String.valueOf(z)), new Pair("text_length", String.valueOf(i3))), dictationTracer3.captureExtra(str)), INSTANCE.httpFallbackExtra$app(str5)));
                                            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                                            mutex = dictationTracer3.mutex;
                                            dictationTracer$onDictationSuccess$12.L$0 = str;
                                            dictationTracer$onDictationSuccess$12.L$1 = null;
                                            dictationTracer$onDictationSuccess$12.L$2 = null;
                                            dictationTracer$onDictationSuccess$12.L$3 = null;
                                            dictationTracer$onDictationSuccess$12.L$4 = null;
                                            dictationTracer$onDictationSuccess$12.L$5 = null;
                                            dictationTracer$onDictationSuccess$12.L$6 = dictationTracer3;
                                            dictationTracer$onDictationSuccess$12.L$7 = str7;
                                            dictationTracer$onDictationSuccess$12.L$8 = null;
                                            dictationTracer$onDictationSuccess$12.L$9 = null;
                                            dictationTracer$onDictationSuccess$12.L$10 = null;
                                            dictationTracer$onDictationSuccess$12.L$11 = ref$ObjectRef3;
                                            dictationTracer$onDictationSuccess$12.L$12 = mutex;
                                            dictationTracer$onDictationSuccess$12.L$13 = mapBuilder;
                                            dictationTracer$onDictationSuccess$12.L$14 = null;
                                            dictationTracer$onDictationSuccess$12.I$0 = i3;
                                            z2 = z;
                                            dictationTracer$onDictationSuccess$12.Z$0 = z2;
                                            dictationTracer$onDictationSuccess$12.label = 1;
                                            if (mutex.mo15604g(dictationTracer$onDictationSuccess$12) != coroutineSingletons) {
                                                MapBuilder mapBuilder3 = mapBuilder;
                                                str8 = str;
                                                mutex2 = mutex;
                                                map = mapBuilder3;
                                                dictationTracer = dictationTracer3;
                                                ref$ObjectRef = ref$ObjectRef3;
                                                str6 = str7;
                                            }
                                            return coroutineSingletons;
                                        } catch (Exception e2) {
                                            e = e2;
                                            str6 = str7;
                                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str6, ": ", e.getMessage()), (Throwable) e);
                                            return Unit.f27308a;
                                        }
                                    }
                                }
                                mapBuilder = m14824b;
                                str7 = "onDictationSuccess";
                                Ref$ObjectRef ref$ObjectRef32 = new Ref$ObjectRef();
                                mutex = dictationTracer3.mutex;
                                dictationTracer$onDictationSuccess$12.L$0 = str;
                                dictationTracer$onDictationSuccess$12.L$1 = null;
                                dictationTracer$onDictationSuccess$12.L$2 = null;
                                dictationTracer$onDictationSuccess$12.L$3 = null;
                                dictationTracer$onDictationSuccess$12.L$4 = null;
                                dictationTracer$onDictationSuccess$12.L$5 = null;
                                dictationTracer$onDictationSuccess$12.L$6 = dictationTracer3;
                                dictationTracer$onDictationSuccess$12.L$7 = str7;
                                dictationTracer$onDictationSuccess$12.L$8 = null;
                                dictationTracer$onDictationSuccess$12.L$9 = null;
                                dictationTracer$onDictationSuccess$12.L$10 = null;
                                dictationTracer$onDictationSuccess$12.L$11 = ref$ObjectRef32;
                                dictationTracer$onDictationSuccess$12.L$12 = mutex;
                                dictationTracer$onDictationSuccess$12.L$13 = mapBuilder;
                                dictationTracer$onDictationSuccess$12.L$14 = null;
                                dictationTracer$onDictationSuccess$12.I$0 = i3;
                                z2 = z;
                                dictationTracer$onDictationSuccess$12.Z$0 = z2;
                                dictationTracer$onDictationSuccess$12.label = 1;
                                if (mutex.mo15604g(dictationTracer$onDictationSuccess$12) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            } catch (Exception e3) {
                                e = e3;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str7 = "onDictationSuccess";
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            map2 = (Map) dictationTracer$onDictationSuccess$12.L$13;
                            mutex3 = (Mutex) dictationTracer$onDictationSuccess$12.L$12;
                            ref$ObjectRef2 = (Ref$ObjectRef) dictationTracer$onDictationSuccess$12.L$11;
                            str9 = (String) dictationTracer$onDictationSuccess$12.L$7;
                            dictationTracer2 = (DictationTracer) dictationTracer$onDictationSuccess$12.L$6;
                            try {
                                AbstractC3244b.m14748b(obj2);
                                ref$ObjectRef = ref$ObjectRef2;
                                str6 = str9;
                                dictationTracer = dictationTracer2;
                                map = map2;
                                mutex2 = mutex3;
                                mutex2.mo15605p(null);
                                C2864f c2864f = new C2864f();
                                c2864f.f23938v = "dictation.completed";
                                c2864f.f23931B = "dictation.lifecycle";
                                c2864f.f23933M = SentryLevel.INFO;
                                for (Map.Entry entry : map.entrySet()) {
                                    c2864f.m13489d(entry.getValue().toString(), (String) entry.getKey());
                                }
                                str10 = (String) ref$ObjectRef.f27388d;
                                if (str10 != null) {
                                    c2864f.m13489d(str10, "bubble_opportunity_id");
                                }
                                AbstractC3159y3.m13840a(c2864f);
                                return Unit.f27308a;
                            } catch (Throwable th) {
                                th = th;
                                dictationTracer = dictationTracer2;
                                obj = null;
                                try {
                                    mutex3.mo15605p(obj);
                                    throw th;
                                } catch (Exception e5) {
                                    e = e5;
                                    str6 = str9;
                                    dictationTracer3 = dictationTracer;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str6, ": ", e.getMessage()), (Throwable) e);
                                    return Unit.f27308a;
                                }
                            }
                        }
                        boolean z3 = dictationTracer$onDictationSuccess$12.Z$0;
                        int i5 = dictationTracer$onDictationSuccess$12.I$0;
                        map = (Map) dictationTracer$onDictationSuccess$12.L$13;
                        Mutex mutex4 = (Mutex) dictationTracer$onDictationSuccess$12.L$12;
                        ref$ObjectRef = (Ref$ObjectRef) dictationTracer$onDictationSuccess$12.L$11;
                        str6 = (String) dictationTracer$onDictationSuccess$12.L$7;
                        dictationTracer = (DictationTracer) dictationTracer$onDictationSuccess$12.L$6;
                        str8 = (String) dictationTracer$onDictationSuccess$12.L$0;
                        try {
                            AbstractC3244b.m14748b(obj2);
                            z2 = z3;
                            i3 = i5;
                            mutex2 = mutex4;
                        } catch (Exception e6) {
                            e = e6;
                            dictationTracer3 = dictationTracer;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str6, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                    }
                    if (str8 != null) {
                        try {
                            if (str8.equals(dictationTracer3.currentSessionTranscriptionId)) {
                                ref$ObjectRef.f27388d = dictationTracer3.currentBubbleOpportunityId;
                                InterfaceC2866f1 interfaceC2866f1 = dictationTracer3.dictationTransaction;
                                if (interfaceC2866f1 != null) {
                                    InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y("dictation.completed", "Dictation completed successfully");
                                    for (Map.Entry entry2 : map.entrySet()) {
                                        mo13485y.mo13478r(entry2.getValue(), (String) entry2.getKey());
                                    }
                                    String str11 = (String) ref$ObjectRef.f27388d;
                                    if (str11 != null) {
                                        mo13485y.mo13478r(str11, "bubble_opportunity_id");
                                    }
                                    mo13485y.mo13475o(SpanStatus.OK);
                                }
                                SpanStatus spanStatus = SpanStatus.OK;
                                dictationTracer$onDictationSuccess$12.L$0 = null;
                                dictationTracer$onDictationSuccess$12.L$1 = null;
                                dictationTracer$onDictationSuccess$12.L$2 = null;
                                dictationTracer$onDictationSuccess$12.L$3 = null;
                                dictationTracer$onDictationSuccess$12.L$4 = null;
                                dictationTracer$onDictationSuccess$12.L$5 = null;
                                dictationTracer$onDictationSuccess$12.L$6 = dictationTracer;
                                dictationTracer$onDictationSuccess$12.L$7 = str6;
                                dictationTracer$onDictationSuccess$12.L$8 = null;
                                dictationTracer$onDictationSuccess$12.L$9 = null;
                                dictationTracer$onDictationSuccess$12.L$10 = null;
                                dictationTracer$onDictationSuccess$12.L$11 = ref$ObjectRef;
                                dictationTracer$onDictationSuccess$12.L$12 = mutex2;
                                dictationTracer$onDictationSuccess$12.L$13 = map;
                                dictationTracer$onDictationSuccess$12.L$14 = null;
                                dictationTracer$onDictationSuccess$12.I$0 = i3;
                                dictationTracer$onDictationSuccess$12.Z$0 = z2;
                                dictationTracer$onDictationSuccess$12.label = 2;
                                if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onDictationSuccess$12) != coroutineSingletons) {
                                    mutex3 = mutex2;
                                    map2 = map;
                                    ref$ObjectRef2 = ref$ObjectRef;
                                    str9 = str6;
                                    dictationTracer2 = dictationTracer;
                                    ref$ObjectRef = ref$ObjectRef2;
                                    str6 = str9;
                                    dictationTracer = dictationTracer2;
                                    map = map2;
                                    mutex2 = mutex3;
                                }
                                return coroutineSingletons;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mutex3 = mutex2;
                            str9 = str6;
                            obj = null;
                            mutex3.mo15605p(obj);
                            throw th;
                        }
                    }
                    mutex2.mo15605p(null);
                    C2864f c2864f2 = new C2864f();
                    c2864f2.f23938v = "dictation.completed";
                    c2864f2.f23931B = "dictation.lifecycle";
                    c2864f2.f23933M = SentryLevel.INFO;
                    while (r1.hasNext()) {
                    }
                    str10 = (String) ref$ObjectRef.f27388d;
                    if (str10 != null) {
                    }
                    AbstractC3159y3.m13840a(c2864f2);
                    return Unit.f27308a;
                }
            }
            if (i2 != 0) {
            }
            if (str8 != null) {
            }
            mutex2.mo15605p(null);
            C2864f c2864f22 = new C2864f();
            c2864f22.f23938v = "dictation.completed";
            c2864f22.f23931B = "dictation.lifecycle";
            c2864f22.f23933M = SentryLevel.INFO;
            while (r1.hasNext()) {
            }
            str10 = (String) ref$ObjectRef.f27388d;
            if (str10 != null) {
            }
            AbstractC3159y3.m13840a(c2864f22);
            return Unit.f27308a;
        } catch (CancellationException e7) {
            throw e7;
        }
        dictationTracer$onDictationSuccess$1 = new DictationTracer$onDictationSuccess$1(dictationTracer3, nv0Var);
        DictationTracer$onDictationSuccess$1 dictationTracer$onDictationSuccess$122 = dictationTracer$onDictationSuccess$1;
        Object obj22 = dictationTracer$onDictationSuccess$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = dictationTracer$onDictationSuccess$122.label;
    }

    public final Object onEarlyMicDiscarded(String str, String str2, nv0<? super Unit> nv0Var) {
        try {
            DictationMetrics.INSTANCE.emitEarlyMicDiscarded(str, str2, getDeviceManufacturer(), getSessionInfo().isInternalUser());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onEarlyMicDiscarded: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0104 A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:14:0x0100, B:16:0x0104, B:17:0x0116, B:19:0x011c, B:21:0x0132), top: B:13:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onFocusCleared(String str, String str2, String str3, String str4, Integer num, nv0<? super Unit> nv0Var) {
        DictationTracer$onFocusCleared$1 dictationTracer$onFocusCleared$1;
        int i;
        String str5;
        Map<String, ? extends Object> m14824b;
        Mutex mutex;
        DictationLifecycleEvent dictationLifecycleEvent;
        InterfaceC2866f1 interfaceC2866f1;
        DictationTracer dictationTracer = this;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onFocusCleared$1) {
                    dictationTracer$onFocusCleared$1 = (DictationTracer$onFocusCleared$1) nv0Var;
                    int i2 = dictationTracer$onFocusCleared$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onFocusCleared$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = dictationTracer$onFocusCleared$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onFocusCleared$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            try {
                                DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.FOCUS_CLEARED;
                                if (EventDeduplicator.shouldEmit$default(dictationTracer.deduplicator, dictationLifecycleEvent2.getSpanOperation() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str, 0L, 2, null)) {
                                    MapBuilder mapBuilder = new MapBuilder();
                                    mapBuilder.put("confidence", str);
                                    if (str2 != null) {
                                        mapBuilder.put("package_name", str2);
                                    }
                                    if (str3 != null) {
                                        mapBuilder.put("view_class", str3);
                                    }
                                    if (str4 != null) {
                                        mapBuilder.put("keyboard_state", str4);
                                    }
                                    if (num != null) {
                                        mapBuilder.put("accessibility_event_type", new Integer(num.intValue()));
                                    }
                                    m14824b = mapBuilder.m14824b();
                                    mutex = dictationTracer.mutex;
                                    dictationTracer$onFocusCleared$1.L$0 = null;
                                    dictationTracer$onFocusCleared$1.L$1 = null;
                                    dictationTracer$onFocusCleared$1.L$2 = null;
                                    dictationTracer$onFocusCleared$1.L$3 = null;
                                    dictationTracer$onFocusCleared$1.L$4 = null;
                                    dictationTracer$onFocusCleared$1.L$5 = dictationTracer;
                                    dictationTracer$onFocusCleared$1.L$6 = "onFocusCleared";
                                    dictationTracer$onFocusCleared$1.L$7 = null;
                                    dictationTracer$onFocusCleared$1.L$8 = dictationLifecycleEvent2;
                                    dictationTracer$onFocusCleared$1.L$9 = null;
                                    dictationTracer$onFocusCleared$1.L$10 = mutex;
                                    dictationTracer$onFocusCleared$1.L$11 = null;
                                    dictationTracer$onFocusCleared$1.L$12 = m14824b;
                                    dictationTracer$onFocusCleared$1.label = 1;
                                    if (mutex.mo15604g(dictationTracer$onFocusCleared$1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    dictationLifecycleEvent = dictationLifecycleEvent2;
                                }
                            } catch (Exception e) {
                                e = e;
                                str5 = "onFocusCleared";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                            return Unit.f27308a;
                        }
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m14824b = (Map) dictationTracer$onFocusCleared$1.L$12;
                        mutex = (Mutex) dictationTracer$onFocusCleared$1.L$10;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onFocusCleared$1.L$8;
                        str5 = (String) dictationTracer$onFocusCleared$1.L$6;
                        DictationTracer dictationTracer2 = (DictationTracer) dictationTracer$onFocusCleared$1.L$5;
                        try {
                            AbstractC3244b.m14748b(obj);
                        } catch (Exception e2) {
                            e = e2;
                            dictationTracer = dictationTracer2;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        interfaceC2866f1 = dictationTracer.serviceTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Focus cleared");
                            for (Map.Entry<String, ? extends Object> entry : m14824b.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.OK);
                        }
                        mutex.mo15605p(null);
                        dictationTracer.addBreadcrumb(dictationLifecycleEvent, m14824b);
                        return Unit.f27308a;
                    }
                }
                interfaceC2866f1 = dictationTracer.serviceTransaction;
                if (interfaceC2866f1 != null) {
                }
                mutex.mo15605p(null);
                dictationTracer.addBreadcrumb(dictationLifecycleEvent, m14824b);
                return Unit.f27308a;
            } catch (Throwable th) {
                mutex.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (CancellationException e3) {
            throw e3;
        }
        dictationTracer$onFocusCleared$1 = new DictationTracer$onFocusCleared$1(dictationTracer, nv0Var);
        Object obj2 = dictationTracer$onFocusCleared$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onFocusCleared$1.label;
    }

    public final Object onGestureSuppressed(DictationGestureSuppressionReason dictationGestureSuppressionReason, nv0<? super Unit> nv0Var) {
        try {
            SessionInfo sessionInfo = getSessionInfo();
            if (this.telemetryGate.journeyEnabled()) {
                DictationMetrics.INSTANCE.emitGestureSuppressed(dictationGestureSuppressionReason, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
            }
            C2864f c2864f = new C2864f();
            c2864f.f23938v = "dictation.gesture_suppressed";
            c2864f.f23931B = "dictation.lifecycle";
            c2864f.f23933M = SentryLevel.INFO;
            c2864f.m13489d(dictationGestureSuppressionReason.getKey(), "suppression_reason");
            AbstractC3159y3.m13840a(c2864f);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onGestureSuppressed: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onHeadSilence(long j, String str, String str2, nv0<? super Unit> nv0Var) {
        try {
            DictationMetrics.INSTANCE.emitHeadSilenceMs(j, str, getDeviceManufacturer(), getSessionInfo().isInternalUser(), str2);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onHeadSilence: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final void onHostDestroyedSync() {
        emitServiceDestroyed();
        finishTransactionsNow();
    }

    public final Object onHttpFallbackOutcome(String str, String str2, nv0<? super Unit> nv0Var) {
        try {
            SessionInfo sessionInfo = getSessionInfo();
            DictationMetrics.INSTANCE.emitHttpFallbackOutcome(str, str2, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onHttpFallbackOutcome: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00eb A[Catch: all -> 0x0117, TryCatch #3 {all -> 0x0117, blocks: (B:14:0x00e7, B:16:0x00eb, B:17:0x00fd, B:19:0x0103, B:21:0x0119), top: B:13:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onInsertTextError(String str, String str2, String str3, String str4, nv0<? super Unit> nv0Var) {
        DictationTracer$onInsertTextError$1 dictationTracer$onInsertTextError$1;
        int i;
        String str5;
        Map<String, ? extends Object> m14824b;
        Mutex mutex;
        DictationLifecycleEvent dictationLifecycleEvent;
        InterfaceC2866f1 interfaceC2866f1;
        DictationTracer dictationTracer = this;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onInsertTextError$1) {
                    dictationTracer$onInsertTextError$1 = (DictationTracer$onInsertTextError$1) nv0Var;
                    int i2 = dictationTracer$onInsertTextError$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onInsertTextError$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = dictationTracer$onInsertTextError$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onInsertTextError$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            try {
                                DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.INSERT_TEXT_ERROR;
                                if (EventDeduplicator.shouldEmit$default(dictationTracer.deduplicator, dictationLifecycleEvent2.getSpanOperation() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str, 0L, 2, null)) {
                                    MapBuilder mapBuilder = new MapBuilder();
                                    mapBuilder.put("failure_reason", str);
                                    mapBuilder.put("insert_method", str3);
                                    if (str2 != null) {
                                        mapBuilder.put("package_name", str2);
                                    }
                                    if (str4 != null) {
                                        mapBuilder.put("transcription_id", str4);
                                    }
                                    mapBuilder.put("insert_status", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);
                                    m14824b = mapBuilder.m14824b();
                                    mutex = dictationTracer.mutex;
                                    dictationTracer$onInsertTextError$1.L$0 = null;
                                    dictationTracer$onInsertTextError$1.L$1 = null;
                                    dictationTracer$onInsertTextError$1.L$2 = null;
                                    dictationTracer$onInsertTextError$1.L$3 = null;
                                    dictationTracer$onInsertTextError$1.L$4 = dictationTracer;
                                    dictationTracer$onInsertTextError$1.L$5 = "onInsertTextError";
                                    dictationTracer$onInsertTextError$1.L$6 = null;
                                    dictationTracer$onInsertTextError$1.L$7 = dictationLifecycleEvent2;
                                    dictationTracer$onInsertTextError$1.L$8 = mutex;
                                    dictationTracer$onInsertTextError$1.L$9 = null;
                                    dictationTracer$onInsertTextError$1.L$10 = m14824b;
                                    dictationTracer$onInsertTextError$1.label = 1;
                                    if (mutex.mo15604g(dictationTracer$onInsertTextError$1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    dictationLifecycleEvent = dictationLifecycleEvent2;
                                }
                            } catch (Exception e) {
                                e = e;
                                str5 = "onInsertTextError";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                            return Unit.f27308a;
                        }
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m14824b = (Map) dictationTracer$onInsertTextError$1.L$10;
                        mutex = (Mutex) dictationTracer$onInsertTextError$1.L$8;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onInsertTextError$1.L$7;
                        str5 = (String) dictationTracer$onInsertTextError$1.L$5;
                        DictationTracer dictationTracer2 = (DictationTracer) dictationTracer$onInsertTextError$1.L$4;
                        try {
                            AbstractC3244b.m14748b(obj);
                        } catch (Exception e2) {
                            e = e2;
                            dictationTracer = dictationTracer2;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        interfaceC2866f1 = dictationTracer.dictationTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Text insertion error");
                            for (Map.Entry<String, ? extends Object> entry : m14824b.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.INTERNAL_ERROR);
                        }
                        mutex.mo15605p(null);
                        dictationTracer.addBreadcrumb(dictationLifecycleEvent, m14824b);
                        return Unit.f27308a;
                    }
                }
                interfaceC2866f1 = dictationTracer.dictationTransaction;
                if (interfaceC2866f1 != null) {
                }
                mutex.mo15605p(null);
                dictationTracer.addBreadcrumb(dictationLifecycleEvent, m14824b);
                return Unit.f27308a;
            } catch (Throwable th) {
                mutex.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (CancellationException e3) {
            throw e3;
        }
        dictationTracer$onInsertTextError$1 = new DictationTracer$onInsertTextError$1(dictationTracer, nv0Var);
        Object obj2 = dictationTracer$onInsertTextError$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onInsertTextError$1.label;
    }

    public final Object onMicAcquisitionOutcome(boolean z, boolean z2, Long l, String str, nv0<? super Unit> nv0Var) {
        boolean isInternalUser;
        boolean z3;
        try {
            isInternalUser = getSessionInfo().isInternalUser();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onMicAcquisitionOutcome: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        if (journeyEnabled$app()) {
            if (z) {
                DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
                dictationMetrics.emitMicAcquisitionSuccess(getDeviceManufacturer(), z2, isInternalUser, str);
                if (l != null) {
                    z3 = z2;
                    dictationMetrics.emitMicAcquisitionLatency(l.longValue(), getDeviceManufacturer(), z3, isInternalUser, str);
                }
            } else {
                z3 = z2;
                DictationMetrics.INSTANCE.emitMicAcquisitionFailure(getDeviceManufacturer(), z3, isInternalUser, str);
            }
            DictationLifecycleEvent dictationLifecycleEvent = DictationLifecycleEvent.MIC_ACQUISITION;
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("success", Boolean.valueOf(z));
            mapBuilder.put("is_bluetooth", Boolean.valueOf(z3));
            addBreadcrumb(dictationLifecycleEvent, mapBuilder.m14824b());
            return Unit.f27308a;
        }
        z3 = z2;
        DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.MIC_ACQUISITION;
        MapBuilder mapBuilder2 = new MapBuilder();
        mapBuilder2.put("success", Boolean.valueOf(z));
        mapBuilder2.put("is_bluetooth", Boolean.valueOf(z3));
        addBreadcrumb(dictationLifecycleEvent2, mapBuilder2.m14824b());
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onPasteError(int i, String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        DictationTracer$onPasteError$1 dictationTracer$onPasteError$1;
        int i2;
        String str4;
        MapBuilder m14824b;
        DictationTracer dictationTracer;
        String str5;
        Mutex mutex;
        String str6;
        DictationLifecycleEvent dictationLifecycleEvent;
        DictationTracer dictationTracer2;
        MapBuilder mapBuilder;
        DictationTracer dictationTracer3 = this;
        int i3 = i;
        try {
            if (nv0Var instanceof DictationTracer$onPasteError$1) {
                dictationTracer$onPasteError$1 = (DictationTracer$onPasteError$1) nv0Var;
                int i4 = dictationTracer$onPasteError$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    dictationTracer$onPasteError$1.label = i4 - Integer.MIN_VALUE;
                    DictationTracer$onPasteError$1 dictationTracer$onPasteError$12 = dictationTracer$onPasteError$1;
                    Object obj = dictationTracer$onPasteError$12.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i2 = dictationTracer$onPasteError$12.label;
                    if (i2 != 0) {
                        AbstractC3244b.m14748b(obj);
                        try {
                            DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.PASTE_ERROR;
                            MapBuilder mapBuilder2 = new MapBuilder();
                            mapBuilder2.put("text_length", new Integer(i3));
                            if (str != null) {
                                mapBuilder2.put("package_name", str);
                            }
                            mapBuilder2.put("insert_status", TextInsertionMetrics.OUTCOME_CLIPBOARD_FALLBACK);
                            m14824b = mapBuilder2.m14824b();
                            SessionInfo sessionInfo = dictationTracer3.getSessionInfo();
                            TerminalBooking bookTerminal = dictationTracer3.attempts.bookTerminal(str2);
                            if (dictationTracer3.journeyEnabled$app()) {
                                DictationMetrics dictationMetrics = DictationMetrics.INSTANCE;
                                DictationFailureReason dictationFailureReason = DictationFailureReason.INSERTION_ERROR;
                                String deviceManufacturer = dictationTracer3.getDeviceManufacturer();
                                String appVersion = sessionInfo.getAppVersion();
                                boolean isInternalUser = sessionInfo.isInternalUser();
                                String instantStartArmFor = dictationTracer3.attempts.instantStartArmFor(str2);
                                if (instantStartArmFor == null) {
                                    instantStartArmFor = DictationTracerKt.UNRESOLVED_ARM;
                                }
                                dictationMetrics.emitFailure(dictationFailureReason, deviceManufacturer, appVersion, isInternalUser, instantStartArmFor);
                                if (bookTerminal != TerminalBooking.ALREADY_BOOKED) {
                                    DictationJourneyLog.INSTANCE.emit(JourneyNode.DICTATION_TERMINAL, sessionInfo, (r28 & 4) != 0 ? null : JourneyOutcome.FAILURE, (r28 & 8) != 0 ? null : dictationFailureReason.getKey(), (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : journeyContext$default(dictationTracer3, str2, null, str, null, 10, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : C3248c.m14842j(dictationTracer3.captureExtra(str2), INSTANCE.httpFallbackExtra$app(str3)));
                                }
                            }
                            Mutex mutex2 = dictationTracer3.mutex;
                            dictationTracer$onPasteError$12.L$0 = null;
                            dictationTracer$onPasteError$12.L$1 = str2;
                            dictationTracer$onPasteError$12.L$2 = null;
                            dictationTracer$onPasteError$12.L$3 = dictationTracer3;
                            dictationTracer$onPasteError$12.L$4 = "onPasteError";
                            dictationTracer$onPasteError$12.L$5 = null;
                            dictationTracer$onPasteError$12.L$6 = dictationLifecycleEvent2;
                            dictationTracer$onPasteError$12.L$7 = null;
                            dictationTracer$onPasteError$12.L$8 = null;
                            dictationTracer$onPasteError$12.L$9 = mutex2;
                            dictationTracer$onPasteError$12.L$10 = null;
                            dictationTracer$onPasteError$12.L$11 = m14824b;
                            dictationTracer$onPasteError$12.I$0 = i3;
                            dictationTracer$onPasteError$12.label = 1;
                            if (mutex2.mo15604g(dictationTracer$onPasteError$12) != coroutineSingletons) {
                                dictationTracer = dictationTracer3;
                                str5 = str2;
                                mutex = mutex2;
                                str6 = "onPasteError";
                                dictationLifecycleEvent = dictationLifecycleEvent2;
                            }
                            return coroutineSingletons;
                        } catch (Exception e) {
                            e = e;
                            str4 = "onPasteError";
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ?? r0 = (Map) dictationTracer$onPasteError$12.L$11;
                        mutex = (Mutex) dictationTracer$onPasteError$12.L$9;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onPasteError$12.L$6;
                        str6 = (String) dictationTracer$onPasteError$12.L$4;
                        dictationTracer2 = (DictationTracer) dictationTracer$onPasteError$12.L$3;
                        try {
                            AbstractC3244b.m14748b(obj);
                            mapBuilder = r0;
                            m14824b = mapBuilder;
                            dictationTracer = dictationTracer2;
                            str4 = str6;
                            mutex.mo15605p(null);
                            dictationTracer3.addBreadcrumb(dictationLifecycleEvent, m14824b);
                            return Unit.f27308a;
                        } catch (Throwable th) {
                            th = th;
                            dictationTracer = dictationTracer2;
                            try {
                                mutex.mo15605p(null);
                                throw th;
                            } catch (Exception e2) {
                                e = e2;
                                str4 = str6;
                                dictationTracer3 = dictationTracer;
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                        }
                    }
                    i3 = dictationTracer$onPasteError$12.I$0;
                    ?? r2 = (Map) dictationTracer$onPasteError$12.L$11;
                    Mutex mutex3 = (Mutex) dictationTracer$onPasteError$12.L$9;
                    DictationLifecycleEvent dictationLifecycleEvent3 = (DictationLifecycleEvent) dictationTracer$onPasteError$12.L$6;
                    str4 = (String) dictationTracer$onPasteError$12.L$4;
                    dictationTracer = (DictationTracer) dictationTracer$onPasteError$12.L$3;
                    str5 = (String) dictationTracer$onPasteError$12.L$1;
                    try {
                        AbstractC3244b.m14748b(obj);
                        m14824b = r2;
                        mutex = mutex3;
                        dictationLifecycleEvent = dictationLifecycleEvent3;
                        str6 = str4;
                    } catch (Exception e3) {
                        e = e3;
                        dictationTracer3 = dictationTracer;
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                        return Unit.f27308a;
                    }
                    if (str5 != null) {
                        try {
                            if (str5.equals(dictationTracer3.currentSessionTranscriptionId)) {
                                InterfaceC2866f1 interfaceC2866f1 = dictationTracer3.dictationTransaction;
                                if (interfaceC2866f1 != null) {
                                    InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Clipboard paste fallback");
                                    for (Map.Entry entry : m14824b.entrySet()) {
                                        mo13485y.mo13478r(entry.getValue(), (String) entry.getKey());
                                    }
                                    mo13485y.mo13475o(SpanStatus.INTERNAL_ERROR);
                                }
                                SpanStatus spanStatus = SpanStatus.INTERNAL_ERROR;
                                dictationTracer$onPasteError$12.L$0 = null;
                                dictationTracer$onPasteError$12.L$1 = null;
                                dictationTracer$onPasteError$12.L$2 = null;
                                dictationTracer$onPasteError$12.L$3 = dictationTracer;
                                dictationTracer$onPasteError$12.L$4 = str6;
                                dictationTracer$onPasteError$12.L$5 = null;
                                dictationTracer$onPasteError$12.L$6 = dictationLifecycleEvent;
                                dictationTracer$onPasteError$12.L$7 = null;
                                dictationTracer$onPasteError$12.L$8 = null;
                                dictationTracer$onPasteError$12.L$9 = mutex;
                                dictationTracer$onPasteError$12.L$10 = null;
                                dictationTracer$onPasteError$12.L$11 = m14824b;
                                dictationTracer$onPasteError$12.I$0 = i3;
                                dictationTracer$onPasteError$12.label = 2;
                                if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onPasteError$12) != coroutineSingletons) {
                                    dictationTracer2 = dictationTracer;
                                    mapBuilder = m14824b;
                                    m14824b = mapBuilder;
                                    dictationTracer = dictationTracer2;
                                }
                                return coroutineSingletons;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mutex.mo15605p(null);
                            throw th;
                        }
                    }
                    str4 = str6;
                    mutex.mo15605p(null);
                    dictationTracer3.addBreadcrumb(dictationLifecycleEvent, m14824b);
                    return Unit.f27308a;
                }
            }
            if (i2 != 0) {
            }
            if (str5 != null) {
            }
            str4 = str6;
            mutex.mo15605p(null);
            dictationTracer3.addBreadcrumb(dictationLifecycleEvent, m14824b);
            return Unit.f27308a;
        } catch (CancellationException e4) {
            throw e4;
        }
        dictationTracer$onPasteError$1 = new DictationTracer$onPasteError$1(dictationTracer3, nv0Var);
        DictationTracer$onPasteError$1 dictationTracer$onPasteError$122 = dictationTracer$onPasteError$1;
        Object obj2 = dictationTracer$onPasteError$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i2 = dictationTracer$onPasteError$122.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe A[Catch: all -> 0x012a, TryCatch #2 {all -> 0x012a, blocks: (B:40:0x00fa, B:42:0x00fe, B:43:0x0110, B:45:0x0116, B:47:0x012d, B:48:0x0132), top: B:39:0x00fa }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onPostSubmissionError(FinalErrorReason finalErrorReason, String str, String str2, nv0<? super Unit> nv0Var) {
        DictationTracer$onPostSubmissionError$1 dictationTracer$onPostSubmissionError$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str3;
        String str4;
        DictationLifecycleEvent dictationLifecycleEvent;
        Map<String, ? extends Object> m14824b;
        Mutex mutex;
        DictationTracer dictationTracer;
        String str5;
        InterfaceC2866f1 interfaceC2866f1;
        SpanStatus spanStatus;
        DictationLifecycleEvent dictationLifecycleEvent2;
        DictationTracer dictationTracer2;
        DictationTracer dictationTracer3 = this;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onPostSubmissionError$1) {
                    dictationTracer$onPostSubmissionError$1 = (DictationTracer$onPostSubmissionError$1) nv0Var;
                    int i2 = dictationTracer$onPostSubmissionError$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onPostSubmissionError$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = dictationTracer$onPostSubmissionError$1.result;
                        coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onPostSubmissionError$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            str3 = "onPostSubmissionError";
                            try {
                                dictationLifecycleEvent = DictationLifecycleEvent.POST_SUBMISSION_ERROR;
                                if (EventDeduplicator.shouldEmit$default(dictationTracer3.deduplicator, dictationLifecycleEvent.getSpanOperation(), 0L, 2, null)) {
                                    MapBuilder mapBuilder = new MapBuilder();
                                    mapBuilder.put("error_reason", finalErrorReason.getKey());
                                    if (str != null) {
                                        mapBuilder.put(DiagnosticsTracker.ERROR_MESSAGE_KEY, str);
                                    }
                                    if (str2 != null) {
                                        mapBuilder.put("transcription_id", str2);
                                    }
                                    mapBuilder.put("transcription_status", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);
                                    m14824b = mapBuilder.m14824b();
                                    mutex = dictationTracer3.mutex;
                                    dictationTracer$onPostSubmissionError$1.L$0 = null;
                                    dictationTracer$onPostSubmissionError$1.L$1 = null;
                                    dictationTracer$onPostSubmissionError$1.L$2 = null;
                                    dictationTracer$onPostSubmissionError$1.L$3 = dictationTracer3;
                                    dictationTracer$onPostSubmissionError$1.L$4 = "onPostSubmissionError";
                                    dictationTracer$onPostSubmissionError$1.L$5 = null;
                                    dictationTracer$onPostSubmissionError$1.L$6 = dictationLifecycleEvent;
                                    dictationTracer$onPostSubmissionError$1.L$7 = mutex;
                                    dictationTracer$onPostSubmissionError$1.L$8 = null;
                                    dictationTracer$onPostSubmissionError$1.L$9 = m14824b;
                                    dictationTracer$onPostSubmissionError$1.label = 1;
                                    if (mutex.mo15604g(dictationTracer$onPostSubmissionError$1) != coroutineSingletons) {
                                        dictationTracer = dictationTracer3;
                                    }
                                    return coroutineSingletons;
                                }
                            } catch (Exception e) {
                                e = e;
                                str4 = "onPostSubmissionError";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                            return Unit.f27308a;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            m14824b = (Map) dictationTracer$onPostSubmissionError$1.L$9;
                            mutex = (Mutex) dictationTracer$onPostSubmissionError$1.L$7;
                            dictationLifecycleEvent2 = (DictationLifecycleEvent) dictationTracer$onPostSubmissionError$1.L$6;
                            str5 = (String) dictationTracer$onPostSubmissionError$1.L$4;
                            dictationTracer2 = (DictationTracer) dictationTracer$onPostSubmissionError$1.L$3;
                            try {
                                AbstractC3244b.m14748b(obj);
                                try {
                                    mutex.mo15605p(null);
                                    dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, m14824b);
                                } catch (Exception e2) {
                                    e = e2;
                                    str4 = str5;
                                    dictationTracer3 = dictationTracer2;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                    return Unit.f27308a;
                                }
                                return Unit.f27308a;
                            } catch (Throwable th) {
                                th = th;
                                dictationTracer = dictationTracer2;
                                try {
                                    mutex.mo15605p(null);
                                    throw th;
                                } catch (Exception e3) {
                                    e = e3;
                                    str4 = str5;
                                    dictationTracer3 = dictationTracer;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                    return Unit.f27308a;
                                }
                            }
                        }
                        m14824b = (Map) dictationTracer$onPostSubmissionError$1.L$9;
                        mutex = (Mutex) dictationTracer$onPostSubmissionError$1.L$7;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onPostSubmissionError$1.L$6;
                        str4 = (String) dictationTracer$onPostSubmissionError$1.L$4;
                        dictationTracer = (DictationTracer) dictationTracer$onPostSubmissionError$1.L$3;
                        try {
                            AbstractC3244b.m14748b(obj);
                            str3 = str4;
                        } catch (Exception e4) {
                            e = e4;
                            dictationTracer3 = dictationTracer;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        interfaceC2866f1 = dictationTracer3.dictationTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Post-submission error");
                            for (Map.Entry<String, ? extends Object> entry : m14824b.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.INTERNAL_ERROR);
                        }
                        spanStatus = SpanStatus.INTERNAL_ERROR;
                        dictationTracer$onPostSubmissionError$1.L$0 = null;
                        dictationTracer$onPostSubmissionError$1.L$1 = null;
                        dictationTracer$onPostSubmissionError$1.L$2 = null;
                        dictationTracer$onPostSubmissionError$1.L$3 = dictationTracer;
                        dictationTracer$onPostSubmissionError$1.L$4 = str3;
                        dictationTracer$onPostSubmissionError$1.L$5 = null;
                        dictationTracer$onPostSubmissionError$1.L$6 = dictationLifecycleEvent;
                        dictationTracer$onPostSubmissionError$1.L$7 = mutex;
                        dictationTracer$onPostSubmissionError$1.L$8 = null;
                        dictationTracer$onPostSubmissionError$1.L$9 = m14824b;
                        dictationTracer$onPostSubmissionError$1.label = 2;
                        if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onPostSubmissionError$1) != coroutineSingletons) {
                            dictationLifecycleEvent2 = dictationLifecycleEvent;
                            dictationTracer2 = dictationTracer;
                            str5 = str3;
                            mutex.mo15605p(null);
                            dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, m14824b);
                            return Unit.f27308a;
                        }
                        return coroutineSingletons;
                    }
                }
                interfaceC2866f1 = dictationTracer3.dictationTransaction;
                if (interfaceC2866f1 != null) {
                }
                spanStatus = SpanStatus.INTERNAL_ERROR;
                dictationTracer$onPostSubmissionError$1.L$0 = null;
                dictationTracer$onPostSubmissionError$1.L$1 = null;
                dictationTracer$onPostSubmissionError$1.L$2 = null;
                dictationTracer$onPostSubmissionError$1.L$3 = dictationTracer;
                dictationTracer$onPostSubmissionError$1.L$4 = str3;
                dictationTracer$onPostSubmissionError$1.L$5 = null;
                dictationTracer$onPostSubmissionError$1.L$6 = dictationLifecycleEvent;
                dictationTracer$onPostSubmissionError$1.L$7 = mutex;
                dictationTracer$onPostSubmissionError$1.L$8 = null;
                dictationTracer$onPostSubmissionError$1.L$9 = m14824b;
                dictationTracer$onPostSubmissionError$1.label = 2;
                if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onPostSubmissionError$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
                str5 = str3;
                mutex.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (CancellationException e5) {
            throw e5;
        }
        dictationTracer$onPostSubmissionError$1 = new DictationTracer$onPostSubmissionError$1(dictationTracer3, nv0Var);
        Object obj2 = dictationTracer$onPostSubmissionError$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = dictationTracer$onPostSubmissionError$1.label;
    }

    public final Object onServerStatus(String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        try {
            SessionInfo sessionInfo = getSessionInfo();
            DictationMetrics.INSTANCE.emitServerStatus(str, str2, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), str3);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onServerStatus: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:8)|(5:(1:(1:(7:12|13|14|15|16|17|18)(2:24|25))(4:26|27|28|29))(6:49|50|51|(3:53|(1:55)|37)|17|18)|34|35|(5:38|15|16|17|18)|37)|30|31|32|33) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0134, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0135, code lost:
    
        r16 = r4;
        r17 = r5;
     */
    /* JADX WARN: Type inference failed for: r6v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onServiceCreated(nv0<? super Unit> nv0Var) {
        DictationTracer$onServiceCreated$1 dictationTracer$onServiceCreated$1;
        String str;
        DictationLifecycleEvent dictationLifecycleEvent;
        Mutex mutex;
        DictationTracer dictationTracer;
        Mutex mutex2;
        Mutex mutex3;
        SentryTransactionManager sentryTransactionManager;
        SessionInfo sessionInfo;
        DictationLifecycleEvent dictationLifecycleEvent2;
        int i;
        ?? r6;
        DictationTracer dictationTracer2 = this;
        if (!(nv0Var instanceof DictationTracer$onServiceCreated$1) || (r6 = (i = (dictationTracer$onServiceCreated$1 = (DictationTracer$onServiceCreated$1) nv0Var).label) & Integer.MIN_VALUE) == 0) {
            dictationTracer$onServiceCreated$1 = new DictationTracer$onServiceCreated$1(dictationTracer2, nv0Var);
        } else {
            dictationTracer$onServiceCreated$1.label = i - Integer.MIN_VALUE;
        }
        DictationTracer$onServiceCreated$1 dictationTracer$onServiceCreated$12 = dictationTracer$onServiceCreated$1;
        Object obj = dictationTracer$onServiceCreated$12.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i2 = dictationTracer$onServiceCreated$12.label;
        try {
            try {
            } catch (Exception e) {
                e = e;
                dictationTracer2 = r6;
                str = 1;
            }
            try {
                if (i2 == 0) {
                    AbstractC3244b.m14748b(obj);
                    str = "onServiceCreated";
                    try {
                        dictationLifecycleEvent = DictationLifecycleEvent.SERVICE_CREATED;
                        if (EventDeduplicator.shouldEmit$default(dictationTracer2.deduplicator, dictationLifecycleEvent.getSpanOperation(), 0L, 2, null)) {
                            mutex = dictationTracer2.mutex;
                            dictationTracer$onServiceCreated$12.L$0 = dictationTracer2;
                            dictationTracer$onServiceCreated$12.L$1 = "onServiceCreated";
                            dictationTracer$onServiceCreated$12.L$2 = null;
                            dictationTracer$onServiceCreated$12.L$3 = dictationLifecycleEvent;
                            dictationTracer$onServiceCreated$12.L$4 = mutex;
                            dictationTracer$onServiceCreated$12.L$5 = null;
                            dictationTracer$onServiceCreated$12.label = 1;
                            if (mutex.mo15604g(dictationTracer$onServiceCreated$12) != coroutineSingletons) {
                                dictationTracer = dictationTracer2;
                            }
                            return coroutineSingletons;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer2), sx2.m19184p("Tracing error in ", str, ": ", e.getMessage()), (Throwable) e);
                        return Unit.f27308a;
                    }
                    return Unit.f27308a;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex3 = (Mutex) dictationTracer$onServiceCreated$12.L$4;
                    dictationLifecycleEvent2 = (DictationLifecycleEvent) dictationTracer$onServiceCreated$12.L$3;
                    try {
                        AbstractC3244b.m14748b(obj);
                        TransactionHandle transactionHandle = (TransactionHandle) obj;
                        dictationTracer2.serviceTransactionId = transactionHandle.getTransactionId();
                        dictationTracer2.serviceTransaction = transactionHandle.getSpan();
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer2), "Sentry: service.lifecycle transactionId=" + transactionHandle.getTransactionId());
                        transactionHandle.getSpan().mo13485y(dictationLifecycleEvent2.getSpanOperation(), "FlowService created").mo13475o(SpanStatus.OK);
                        mutex3.mo15605p(null);
                        addBreadcrumb$default(dictationTracer2, dictationLifecycleEvent2, null, 2, null);
                        FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer2), "Sentry: service.lifecycle transaction started");
                        return Unit.f27308a;
                    } catch (Throwable th) {
                        th = th;
                        mutex3.mo15605p(null);
                        throw th;
                    }
                }
                mutex = (Mutex) dictationTracer$onServiceCreated$12.L$4;
                DictationLifecycleEvent dictationLifecycleEvent3 = (DictationLifecycleEvent) dictationTracer$onServiceCreated$12.L$3;
                str = (String) dictationTracer$onServiceCreated$12.L$1;
                DictationTracer dictationTracer3 = (DictationTracer) dictationTracer$onServiceCreated$12.L$0;
                try {
                    AbstractC3244b.m14748b(obj);
                    dictationLifecycleEvent = dictationLifecycleEvent3;
                    dictationTracer = dictationTracer3;
                } catch (Exception e3) {
                    e = e3;
                    dictationTracer2 = dictationTracer3;
                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer2), sx2.m19184p("Tracing error in ", str, ": ", e.getMessage()), (Throwable) e);
                    return Unit.f27308a;
                }
                Object startTransaction$default = SentryTransactionManager.startTransaction$default(sentryTransactionManager, "service.lifecycle", "accessibility.service", sessionInfo, null, null, dictationTracer$onServiceCreated$12, 24, null);
                if (startTransaction$default != coroutineSingletons) {
                    dictationLifecycleEvent2 = dictationLifecycleEvent;
                    obj = startTransaction$default;
                    mutex3 = mutex2;
                    TransactionHandle transactionHandle2 = (TransactionHandle) obj;
                    dictationTracer2.serviceTransactionId = transactionHandle2.getTransactionId();
                    dictationTracer2.serviceTransaction = transactionHandle2.getSpan();
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer2), "Sentry: service.lifecycle transactionId=" + transactionHandle2.getTransactionId());
                    transactionHandle2.getSpan().mo13485y(dictationLifecycleEvent2.getSpanOperation(), "FlowService created").mo13475o(SpanStatus.OK);
                    mutex3.mo15605p(null);
                    addBreadcrumb$default(dictationTracer2, dictationLifecycleEvent2, null, 2, null);
                    FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer2), "Sentry: service.lifecycle transaction started");
                    return Unit.f27308a;
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
                mutex3 = mutex2;
                mutex3.mo15605p(null);
                throw th;
            }
            mutex2 = mutex;
            String str2 = str;
            sentryTransactionManager = dictationTracer2.transactionManager;
            sessionInfo = dictationTracer2.getSessionInfo();
            dictationTracer$onServiceCreated$12.L$0 = dictationTracer;
            dictationTracer$onServiceCreated$12.L$1 = str2;
            dictationTracer$onServiceCreated$12.L$2 = null;
            dictationTracer$onServiceCreated$12.L$3 = dictationLifecycleEvent;
            dictationTracer$onServiceCreated$12.L$4 = mutex2;
            dictationTracer$onServiceCreated$12.L$5 = null;
            dictationTracer$onServiceCreated$12.label = 2;
            String str3 = str2;
            DictationTracer dictationTracer4 = dictationTracer;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(8:5|6|7|(1:(3:(1:(9:12|13|14|15|16|17|18|19|20)(2:30|31))(9:32|33|34|35|36|37|(4:39|(2:42|40)|43|44)|45|(3:47|(7:50|15|16|17|18|19|20)|49)(6:52|16|17|18|19|20))|25|26)(4:58|59|60|61))(6:73|74|75|(3:77|(1:79)|49)|19|20)|62|63|(6:65|36|37|(0)|45|(0)(0))|49))|7|(0)(0)|62|63|(0)|49) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01d0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d1, code lost:
    
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ca, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01cb, code lost:
    
        r1 = r2;
        r10 = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0126 A[Catch: all -> 0x0152, TryCatch #1 {all -> 0x0152, blocks: (B:37:0x0122, B:39:0x0126, B:40:0x0138, B:42:0x013e, B:44:0x0157, B:45:0x015c, B:47:0x0160), top: B:36:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160 A[Catch: all -> 0x0152, TRY_LEAVE, TryCatch #1 {all -> 0x0152, blocks: (B:37:0x0122, B:39:0x0126, B:40:0x0138, B:42:0x013e, B:44:0x0157, B:45:0x015c, B:47:0x0160), top: B:36:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onServiceDestroyed(String str, nv0<? super Unit> nv0Var) {
        DictationTracer$onServiceDestroyed$1 dictationTracer$onServiceDestroyed$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str2;
        Map m19856b;
        Mutex mutex;
        DictationLifecycleEvent dictationLifecycleEvent;
        DictationTracer dictationTracer;
        Mutex mutex2;
        SpanStatus spanStatus;
        String str3;
        Map map;
        Mutex mutex3;
        DictationLifecycleEvent dictationLifecycleEvent2;
        String str4;
        InterfaceC2866f1 interfaceC2866f1;
        String str5;
        DictationLifecycleEvent dictationLifecycleEvent3;
        String str6;
        DictationTracer dictationTracer2;
        DictationTracer dictationTracer3 = this;
        String str7 = str;
        try {
            if (nv0Var instanceof DictationTracer$onServiceDestroyed$1) {
                dictationTracer$onServiceDestroyed$1 = (DictationTracer$onServiceDestroyed$1) nv0Var;
                int i2 = dictationTracer$onServiceDestroyed$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dictationTracer$onServiceDestroyed$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dictationTracer$onServiceDestroyed$1.result;
                    coroutineSingletons = CoroutineSingletons.f27361d;
                    i = dictationTracer$onServiceDestroyed$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        str2 = "onServiceDestroyed";
                        try {
                            DictationLifecycleEvent dictationLifecycleEvent4 = DictationLifecycleEvent.SERVICE_DESTROYED;
                            if (EventDeduplicator.shouldEmit$default(dictationTracer3.deduplicator, dictationLifecycleEvent4.getSpanOperation(), 0L, 2, null)) {
                                str7.getClass();
                                m19856b = um3.m19856b(new Pair("destroy_reason", str7));
                                mutex = dictationTracer3.mutex;
                                dictationTracer$onServiceDestroyed$1.L$0 = str7;
                                dictationTracer$onServiceDestroyed$1.L$1 = dictationTracer3;
                                dictationTracer$onServiceDestroyed$1.L$2 = "onServiceDestroyed";
                                dictationTracer$onServiceDestroyed$1.L$3 = null;
                                dictationTracer$onServiceDestroyed$1.L$4 = dictationLifecycleEvent4;
                                dictationTracer$onServiceDestroyed$1.L$5 = m19856b;
                                dictationTracer$onServiceDestroyed$1.L$6 = mutex;
                                dictationTracer$onServiceDestroyed$1.L$7 = null;
                                dictationTracer$onServiceDestroyed$1.label = 1;
                                if (mutex.mo15604g(dictationTracer$onServiceDestroyed$1) != coroutineSingletons) {
                                    dictationLifecycleEvent = dictationLifecycleEvent4;
                                    dictationTracer = dictationTracer3;
                                }
                                return coroutineSingletons;
                            }
                        } catch (Exception e) {
                            e = e;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str2, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        return Unit.f27308a;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            mutex3 = (Mutex) dictationTracer$onServiceDestroyed$1.L$6;
                            map = (Map) dictationTracer$onServiceDestroyed$1.L$5;
                            dictationLifecycleEvent2 = (DictationLifecycleEvent) dictationTracer$onServiceDestroyed$1.L$4;
                            str4 = (String) dictationTracer$onServiceDestroyed$1.L$2;
                            DictationTracer dictationTracer4 = (DictationTracer) dictationTracer$onServiceDestroyed$1.L$1;
                            str3 = (String) dictationTracer$onServiceDestroyed$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                dictationTracer = dictationTracer4;
                                try {
                                    interfaceC2866f1 = dictationTracer3.serviceTransaction;
                                    if (interfaceC2866f1 != null) {
                                        InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent2.getSpanOperation(), "FlowService destroyed");
                                        for (Map.Entry entry : map.entrySet()) {
                                            mo13485y.mo13478r(entry.getValue(), (String) entry.getKey());
                                        }
                                        mo13485y.mo13475o(SpanStatus.OK);
                                    }
                                    str5 = dictationTracer3.serviceTransactionId;
                                    if (str5 != null) {
                                        mutex2 = mutex3;
                                        dictationTracer3.serviceTransactionId = null;
                                        dictationTracer3.serviceTransaction = null;
                                        mutex2.mo15605p(null);
                                        dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, map);
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer3), "Sentry: service.lifecycle transaction finished (reason=" + str3 + ")");
                                        return Unit.f27308a;
                                    }
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer3), "Sentry: finishing service.lifecycle transactionId=" + str5);
                                    SentryTransactionManager sentryTransactionManager = dictationTracer3.transactionManager;
                                    SpanStatus spanStatus2 = SpanStatus.OK;
                                    dictationTracer$onServiceDestroyed$1.L$0 = str3;
                                    dictationTracer$onServiceDestroyed$1.L$1 = dictationTracer;
                                    dictationTracer$onServiceDestroyed$1.L$2 = str4;
                                    dictationTracer$onServiceDestroyed$1.L$3 = null;
                                    dictationTracer$onServiceDestroyed$1.L$4 = dictationLifecycleEvent2;
                                    dictationTracer$onServiceDestroyed$1.L$5 = map;
                                    dictationTracer$onServiceDestroyed$1.L$6 = mutex3;
                                    dictationTracer$onServiceDestroyed$1.L$7 = null;
                                    dictationTracer$onServiceDestroyed$1.L$8 = null;
                                    dictationTracer$onServiceDestroyed$1.label = 3;
                                    if (sentryTransactionManager.finishTransaction(str5, spanStatus2, dictationTracer$onServiceDestroyed$1) != coroutineSingletons) {
                                        mutex2 = mutex3;
                                        dictationLifecycleEvent3 = dictationLifecycleEvent2;
                                        str6 = str3;
                                        dictationTracer2 = dictationTracer;
                                        str3 = str6;
                                        dictationLifecycleEvent2 = dictationLifecycleEvent3;
                                        dictationTracer3.serviceTransactionId = null;
                                        dictationTracer3.serviceTransaction = null;
                                        mutex2.mo15605p(null);
                                        dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, map);
                                        FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer3), "Sentry: service.lifecycle transaction finished (reason=" + str3 + ")");
                                        return Unit.f27308a;
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th) {
                                    th = th;
                                    mutex2 = mutex3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mutex2 = mutex3;
                            }
                        } else {
                            if (i != 3) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex2 = (Mutex) dictationTracer$onServiceDestroyed$1.L$6;
                            map = (Map) dictationTracer$onServiceDestroyed$1.L$5;
                            dictationLifecycleEvent3 = (DictationLifecycleEvent) dictationTracer$onServiceDestroyed$1.L$4;
                            dictationTracer2 = (DictationTracer) dictationTracer$onServiceDestroyed$1.L$1;
                            str6 = (String) dictationTracer$onServiceDestroyed$1.L$0;
                            try {
                                AbstractC3244b.m14748b(obj);
                                str3 = str6;
                                dictationLifecycleEvent2 = dictationLifecycleEvent3;
                                try {
                                    dictationTracer3.serviceTransactionId = null;
                                    dictationTracer3.serviceTransaction = null;
                                    mutex2.mo15605p(null);
                                    dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, map);
                                    FlowLoggerKt.logd(KotlinExtensionKt.tag(dictationTracer3), "Sentry: service.lifecycle transaction finished (reason=" + str3 + ")");
                                    return Unit.f27308a;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        mutex2.mo15605p(null);
                        throw th;
                    }
                    Mutex mutex4 = (Mutex) dictationTracer$onServiceDestroyed$1.L$6;
                    m19856b = (Map) dictationTracer$onServiceDestroyed$1.L$5;
                    dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onServiceDestroyed$1.L$4;
                    str2 = (String) dictationTracer$onServiceDestroyed$1.L$2;
                    DictationTracer dictationTracer5 = (DictationTracer) dictationTracer$onServiceDestroyed$1.L$1;
                    String str8 = (String) dictationTracer$onServiceDestroyed$1.L$0;
                    try {
                        AbstractC3244b.m14748b(obj);
                        dictationTracer = dictationTracer5;
                        mutex = mutex4;
                        str7 = str8;
                    } catch (Exception e2) {
                        e = e2;
                        dictationTracer3 = dictationTracer5;
                        FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str2, ": ", e.getMessage()), (Throwable) e);
                        return Unit.f27308a;
                    }
                    spanStatus = SpanStatus.CANCELLED;
                    dictationTracer$onServiceDestroyed$1.L$0 = str7;
                    dictationTracer$onServiceDestroyed$1.L$1 = dictationTracer;
                    dictationTracer$onServiceDestroyed$1.L$2 = str2;
                    dictationTracer$onServiceDestroyed$1.L$3 = null;
                    dictationTracer$onServiceDestroyed$1.L$4 = dictationLifecycleEvent;
                    dictationTracer$onServiceDestroyed$1.L$5 = m19856b;
                    dictationTracer$onServiceDestroyed$1.L$6 = mutex;
                    dictationTracer$onServiceDestroyed$1.L$7 = null;
                    dictationTracer$onServiceDestroyed$1.label = 2;
                    if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onServiceDestroyed$1) != coroutineSingletons) {
                        Mutex mutex5 = mutex;
                        str3 = str7;
                        map = m19856b;
                        mutex3 = mutex5;
                        dictationLifecycleEvent2 = dictationLifecycleEvent;
                        str4 = str2;
                        interfaceC2866f1 = dictationTracer3.serviceTransaction;
                        if (interfaceC2866f1 != null) {
                        }
                        str5 = dictationTracer3.serviceTransactionId;
                        if (str5 != null) {
                        }
                    }
                    return coroutineSingletons;
                }
            }
            if (i != 0) {
            }
            spanStatus = SpanStatus.CANCELLED;
            dictationTracer$onServiceDestroyed$1.L$0 = str7;
            dictationTracer$onServiceDestroyed$1.L$1 = dictationTracer;
            dictationTracer$onServiceDestroyed$1.L$2 = str2;
            dictationTracer$onServiceDestroyed$1.L$3 = null;
            dictationTracer$onServiceDestroyed$1.L$4 = dictationLifecycleEvent;
            dictationTracer$onServiceDestroyed$1.L$5 = m19856b;
            dictationTracer$onServiceDestroyed$1.L$6 = mutex;
            dictationTracer$onServiceDestroyed$1.L$7 = null;
            dictationTracer$onServiceDestroyed$1.label = 2;
            if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onServiceDestroyed$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (CancellationException e3) {
            throw e3;
        }
        dictationTracer$onServiceDestroyed$1 = new DictationTracer$onServiceDestroyed$1(dictationTracer3, nv0Var);
        Object obj2 = dictationTracer$onServiceDestroyed$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = dictationTracer$onServiceDestroyed$1.label;
    }

    public final Object onSignInGateEval(String str, nv0<? super Unit> nv0Var) {
        try {
            DictationMetrics.INSTANCE.emitSignInGateEval(str, getDeviceManufacturer(), getSessionInfo().isInternalUser());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onSignInGateEval: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onStreamAbandoned(String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        try {
            SessionInfo sessionInfo = getSessionInfo();
            DictationMetrics.INSTANCE.emitStreamAbandoned(str, str2, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), str3);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onStreamAbandoned: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onStreamDegraded(String str, String str2, String str3, nv0<? super Unit> nv0Var) {
        try {
            SessionInfo sessionInfo = getSessionInfo();
            DictationMetrics.INSTANCE.emitStreamDegraded(str, str2, getDeviceManufacturer(), sessionInfo.getAppVersion(), sessionInfo.isInternalUser(), str3);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onStreamDegraded: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    public final Object onTapToMicLatency(long j, String str, boolean z, String str2, nv0<? super Unit> nv0Var) {
        try {
            Long consumeStartStamp = this.attempts.consumeStartStamp();
            if (consumeStartStamp != null) {
                long longValue = j - consumeStartStamp.longValue();
                if (longValue >= 0) {
                    DictationMetrics.INSTANCE.emitTapToMicLatency(longValue, getDeviceManufacturer(), str, z, str2, getSessionInfo().isInternalUser());
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            db0.m9174x("Tracing error in onTapToMicLatency: ", e2.getMessage(), KotlinExtensionKt.tag(this), e2);
        }
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x010a A[Catch: all -> 0x0136, TryCatch #1 {all -> 0x0136, blocks: (B:14:0x0106, B:16:0x010a, B:17:0x011c, B:19:0x0122, B:21:0x0138), top: B:13:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onTextFieldFocused(String str, String str2, String str3, String str4, Integer num, nv0<? super Unit> nv0Var) {
        DictationTracer$onTextFieldFocused$1 dictationTracer$onTextFieldFocused$1;
        int i;
        String str5;
        Map<String, ? extends Object> m14824b;
        Mutex mutex;
        DictationLifecycleEvent dictationLifecycleEvent;
        InterfaceC2866f1 interfaceC2866f1;
        DictationTracer dictationTracer = this;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onTextFieldFocused$1) {
                    dictationTracer$onTextFieldFocused$1 = (DictationTracer$onTextFieldFocused$1) nv0Var;
                    int i2 = dictationTracer$onTextFieldFocused$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onTextFieldFocused$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = dictationTracer$onTextFieldFocused$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onTextFieldFocused$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            try {
                                DictationLifecycleEvent dictationLifecycleEvent2 = DictationLifecycleEvent.TEXT_FIELD_FOCUSED;
                                if (EventDeduplicator.shouldEmit$default(dictationTracer.deduplicator, dictationLifecycleEvent2.getSpanOperation() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + str3, 0L, 2, null)) {
                                    MapBuilder mapBuilder = new MapBuilder();
                                    if (str != null) {
                                        mapBuilder.put("package_name", str);
                                    }
                                    if (str2 != null) {
                                        mapBuilder.put("view_class", str2);
                                    }
                                    mapBuilder.put("confidence", str3);
                                    if (str4 != null) {
                                        mapBuilder.put("keyboard_state", str4);
                                    }
                                    if (num != null) {
                                        mapBuilder.put("accessibility_event_type", new Integer(num.intValue()));
                                    }
                                    m14824b = mapBuilder.m14824b();
                                    mutex = dictationTracer.mutex;
                                    dictationTracer$onTextFieldFocused$1.L$0 = null;
                                    dictationTracer$onTextFieldFocused$1.L$1 = null;
                                    dictationTracer$onTextFieldFocused$1.L$2 = null;
                                    dictationTracer$onTextFieldFocused$1.L$3 = null;
                                    dictationTracer$onTextFieldFocused$1.L$4 = null;
                                    dictationTracer$onTextFieldFocused$1.L$5 = dictationTracer;
                                    dictationTracer$onTextFieldFocused$1.L$6 = "onTextFieldFocused";
                                    dictationTracer$onTextFieldFocused$1.L$7 = null;
                                    dictationTracer$onTextFieldFocused$1.L$8 = dictationLifecycleEvent2;
                                    dictationTracer$onTextFieldFocused$1.L$9 = null;
                                    dictationTracer$onTextFieldFocused$1.L$10 = mutex;
                                    dictationTracer$onTextFieldFocused$1.L$11 = null;
                                    dictationTracer$onTextFieldFocused$1.L$12 = m14824b;
                                    dictationTracer$onTextFieldFocused$1.label = 1;
                                    if (mutex.mo15604g(dictationTracer$onTextFieldFocused$1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    dictationLifecycleEvent = dictationLifecycleEvent2;
                                }
                            } catch (Exception e) {
                                e = e;
                                str5 = "onTextFieldFocused";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                            return Unit.f27308a;
                        }
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m14824b = (Map) dictationTracer$onTextFieldFocused$1.L$12;
                        mutex = (Mutex) dictationTracer$onTextFieldFocused$1.L$10;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onTextFieldFocused$1.L$8;
                        str5 = (String) dictationTracer$onTextFieldFocused$1.L$6;
                        DictationTracer dictationTracer2 = (DictationTracer) dictationTracer$onTextFieldFocused$1.L$5;
                        try {
                            AbstractC3244b.m14748b(obj);
                        } catch (Exception e2) {
                            e = e2;
                            dictationTracer = dictationTracer2;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer), sx2.m19184p("Tracing error in ", str5, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        interfaceC2866f1 = dictationTracer.serviceTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Text field focused");
                            for (Map.Entry<String, ? extends Object> entry : m14824b.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.OK);
                        }
                        mutex.mo15605p(null);
                        dictationTracer.addBreadcrumb(dictationLifecycleEvent, m14824b);
                        return Unit.f27308a;
                    }
                }
                interfaceC2866f1 = dictationTracer.serviceTransaction;
                if (interfaceC2866f1 != null) {
                }
                mutex.mo15605p(null);
                dictationTracer.addBreadcrumb(dictationLifecycleEvent, m14824b);
                return Unit.f27308a;
            } catch (Throwable th) {
                mutex.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (CancellationException e3) {
            throw e3;
        }
        dictationTracer$onTextFieldFocused$1 = new DictationTracer$onTextFieldFocused$1(dictationTracer, nv0Var);
        Object obj2 = dictationTracer$onTextFieldFocused$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = dictationTracer$onTextFieldFocused$1.label;
    }

    public final void onTextInsertionOutcome(String transcriptionId, String outcomeClass, String experimentVariant, String detectedLanguage, String packageName, String bridgeReason) {
        outcomeClass.getClass();
        experimentVariant.getClass();
        try {
            DictationCorrelation dictationCorrelation = this.lastStartedCorrelation;
            String resolveCorrelatedBubbleId$app = INSTANCE.resolveCorrelatedBubbleId$app(transcriptionId, dictationCorrelation != null ? dictationCorrelation.getTranscriptionId() : null, dictationCorrelation != null ? dictationCorrelation.getBubbleOpportunityId() : null);
            SessionInfo sessionInfo = getSessionInfo();
            boolean journeyEnabled$app = journeyEnabled$app();
            if (journeyEnabled$app) {
                TextInsertionMetrics.INSTANCE.emitOutcome(outcomeClass, experimentVariant, getDeviceManufacturer(), sessionInfo.isInternalUser());
            }
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("experiment_variant", experimentVariant);
            if (bridgeReason != null) {
            }
            if (detectedLanguage != null) {
                mapBuilder.put("detected_language", detectedLanguage);
            }
            MapBuilder m14824b = mapBuilder.m14824b();
            SentryLevel sentryLevel = outcomeClass.equals("success") ? SentryLevel.INFO : SentryLevel.WARNING;
            C2864f c2864f = new C2864f();
            c2864f.f23938v = "text_insertion.outcome";
            c2864f.f23931B = "text_insertion";
            c2864f.f23933M = sentryLevel;
            Iterator it = ((dm3) m14824b.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c2864f.m13489d((String) entry.getValue(), (String) entry.getKey());
            }
            if (transcriptionId != null) {
                c2864f.m13489d(transcriptionId, "transcription_id");
            }
            if (resolveCorrelatedBubbleId$app != null) {
                c2864f.m13489d(resolveCorrelatedBubbleId$app, "bubble_opportunity_id");
            }
            AbstractC3159y3.m13840a(c2864f);
            if (journeyEnabled$app) {
                DictationJourneyLog.INSTANCE.emit(JourneyNode.TEXT_INSERTION_OUTCOME, sessionInfo, (r28 & 4) != 0 ? null : outcomeClass, (r28 & 8) != 0 ? null : null, (r28 & 16) != 0 ? new JourneyContext(null, null, null, null, null, null, null, 127, null) : JourneyContext.copy$default(journeyContext$default(this, transcriptionId, resolveCorrelatedBubbleId$app, packageName, null, 8, null), null, null, null, null, null, null, DictationTracerKt.processRepairState(), 63, null), (r28 & 32) != 0 ? null : null, (r28 & 64) != 0 ? null : null, (r28 & 128) != 0 ? null : null, (r28 & y13.f42929j) != 0 ? C3248c.m14835c() : m14824b);
            }
        } catch (Exception e) {
            db0.m9174x("Tracing error in onTextInsertionOutcome: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0112 A[Catch: all -> 0x013e, TryCatch #5 {all -> 0x013e, blocks: (B:40:0x010e, B:42:0x0112, B:43:0x0124, B:45:0x012a, B:47:0x0141, B:48:0x0146), top: B:39:0x010e }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onTranscriptionError(FinalErrorReason finalErrorReason, ErrorSource errorSource, String str, String str2, nv0<? super Unit> nv0Var) {
        DictationTracer$onTranscriptionError$1 dictationTracer$onTranscriptionError$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        String str3;
        String str4;
        DictationLifecycleEvent dictationLifecycleEvent;
        Map<String, ? extends Object> m14824b;
        Mutex mutex;
        DictationTracer dictationTracer;
        String str5;
        InterfaceC2866f1 interfaceC2866f1;
        SpanStatus spanStatus;
        DictationLifecycleEvent dictationLifecycleEvent2;
        DictationTracer dictationTracer2;
        DictationTracer dictationTracer3 = this;
        try {
            try {
                if (nv0Var instanceof DictationTracer$onTranscriptionError$1) {
                    dictationTracer$onTranscriptionError$1 = (DictationTracer$onTranscriptionError$1) nv0Var;
                    int i2 = dictationTracer$onTranscriptionError$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        dictationTracer$onTranscriptionError$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = dictationTracer$onTranscriptionError$1.result;
                        coroutineSingletons = CoroutineSingletons.f27361d;
                        i = dictationTracer$onTranscriptionError$1.label;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            str3 = "onTranscriptionError";
                            try {
                                dictationLifecycleEvent = DictationLifecycleEvent.TRANSCRIPTION_ERROR;
                                if (EventDeduplicator.shouldEmit$default(dictationTracer3.deduplicator, dictationLifecycleEvent.getSpanOperation(), 0L, 2, null)) {
                                    MapBuilder mapBuilder = new MapBuilder();
                                    mapBuilder.put("error_reason", finalErrorReason.getKey());
                                    mapBuilder.put("error_source", errorSource.getKey());
                                    if (str != null) {
                                        mapBuilder.put(DiagnosticsTracker.ERROR_MESSAGE_KEY, str);
                                    }
                                    if (str2 != null) {
                                        mapBuilder.put("transcription_id", str2);
                                    }
                                    mapBuilder.put("transcription_status", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT);
                                    m14824b = mapBuilder.m14824b();
                                    mutex = dictationTracer3.mutex;
                                    dictationTracer$onTranscriptionError$1.L$0 = null;
                                    dictationTracer$onTranscriptionError$1.L$1 = null;
                                    dictationTracer$onTranscriptionError$1.L$2 = null;
                                    dictationTracer$onTranscriptionError$1.L$3 = null;
                                    dictationTracer$onTranscriptionError$1.L$4 = dictationTracer3;
                                    dictationTracer$onTranscriptionError$1.L$5 = "onTranscriptionError";
                                    dictationTracer$onTranscriptionError$1.L$6 = null;
                                    dictationTracer$onTranscriptionError$1.L$7 = dictationLifecycleEvent;
                                    dictationTracer$onTranscriptionError$1.L$8 = mutex;
                                    dictationTracer$onTranscriptionError$1.L$9 = null;
                                    dictationTracer$onTranscriptionError$1.L$10 = m14824b;
                                    dictationTracer$onTranscriptionError$1.label = 1;
                                    if (mutex.mo15604g(dictationTracer$onTranscriptionError$1) != coroutineSingletons) {
                                        dictationTracer = dictationTracer3;
                                    }
                                    return coroutineSingletons;
                                }
                            } catch (Exception e) {
                                e = e;
                                str4 = "onTranscriptionError";
                                FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                return Unit.f27308a;
                            }
                            return Unit.f27308a;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            m14824b = (Map) dictationTracer$onTranscriptionError$1.L$10;
                            mutex = (Mutex) dictationTracer$onTranscriptionError$1.L$8;
                            dictationLifecycleEvent2 = (DictationLifecycleEvent) dictationTracer$onTranscriptionError$1.L$7;
                            str5 = (String) dictationTracer$onTranscriptionError$1.L$5;
                            dictationTracer2 = (DictationTracer) dictationTracer$onTranscriptionError$1.L$4;
                            try {
                                AbstractC3244b.m14748b(obj);
                                try {
                                    mutex.mo15605p(null);
                                    dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, m14824b);
                                } catch (Exception e2) {
                                    e = e2;
                                    str4 = str5;
                                    dictationTracer3 = dictationTracer2;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                    return Unit.f27308a;
                                }
                                return Unit.f27308a;
                            } catch (Throwable th) {
                                th = th;
                                dictationTracer = dictationTracer2;
                                try {
                                    mutex.mo15605p(null);
                                    throw th;
                                } catch (Exception e3) {
                                    e = e3;
                                    str4 = str5;
                                    dictationTracer3 = dictationTracer;
                                    FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                                    return Unit.f27308a;
                                }
                            }
                        }
                        m14824b = (Map) dictationTracer$onTranscriptionError$1.L$10;
                        mutex = (Mutex) dictationTracer$onTranscriptionError$1.L$8;
                        dictationLifecycleEvent = (DictationLifecycleEvent) dictationTracer$onTranscriptionError$1.L$7;
                        str4 = (String) dictationTracer$onTranscriptionError$1.L$5;
                        dictationTracer = (DictationTracer) dictationTracer$onTranscriptionError$1.L$4;
                        try {
                            AbstractC3244b.m14748b(obj);
                            str3 = str4;
                        } catch (Exception e4) {
                            e = e4;
                            dictationTracer3 = dictationTracer;
                            FlowLoggerKt.loge(KotlinExtensionKt.tag(dictationTracer3), sx2.m19184p("Tracing error in ", str4, ": ", e.getMessage()), (Throwable) e);
                            return Unit.f27308a;
                        }
                        interfaceC2866f1 = dictationTracer3.dictationTransaction;
                        if (interfaceC2866f1 != null) {
                            InterfaceC2866f1 mo13485y = interfaceC2866f1.mo13485y(dictationLifecycleEvent.getSpanOperation(), "Transcription error");
                            for (Map.Entry<String, ? extends Object> entry : m14824b.entrySet()) {
                                mo13485y.mo13478r(entry.getValue(), entry.getKey());
                            }
                            mo13485y.mo13475o(SpanStatus.INTERNAL_ERROR);
                        }
                        spanStatus = SpanStatus.INTERNAL_ERROR;
                        dictationTracer$onTranscriptionError$1.L$0 = null;
                        dictationTracer$onTranscriptionError$1.L$1 = null;
                        dictationTracer$onTranscriptionError$1.L$2 = null;
                        dictationTracer$onTranscriptionError$1.L$3 = null;
                        dictationTracer$onTranscriptionError$1.L$4 = dictationTracer;
                        dictationTracer$onTranscriptionError$1.L$5 = str3;
                        dictationTracer$onTranscriptionError$1.L$6 = null;
                        dictationTracer$onTranscriptionError$1.L$7 = dictationLifecycleEvent;
                        dictationTracer$onTranscriptionError$1.L$8 = mutex;
                        dictationTracer$onTranscriptionError$1.L$9 = null;
                        dictationTracer$onTranscriptionError$1.L$10 = m14824b;
                        dictationTracer$onTranscriptionError$1.label = 2;
                        if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onTranscriptionError$1) != coroutineSingletons) {
                            dictationLifecycleEvent2 = dictationLifecycleEvent;
                            dictationTracer2 = dictationTracer;
                            str5 = str3;
                            mutex.mo15605p(null);
                            dictationTracer3.addBreadcrumb(dictationLifecycleEvent2, m14824b);
                            return Unit.f27308a;
                        }
                        return coroutineSingletons;
                    }
                }
                interfaceC2866f1 = dictationTracer3.dictationTransaction;
                if (interfaceC2866f1 != null) {
                }
                spanStatus = SpanStatus.INTERNAL_ERROR;
                dictationTracer$onTranscriptionError$1.L$0 = null;
                dictationTracer$onTranscriptionError$1.L$1 = null;
                dictationTracer$onTranscriptionError$1.L$2 = null;
                dictationTracer$onTranscriptionError$1.L$3 = null;
                dictationTracer$onTranscriptionError$1.L$4 = dictationTracer;
                dictationTracer$onTranscriptionError$1.L$5 = str3;
                dictationTracer$onTranscriptionError$1.L$6 = null;
                dictationTracer$onTranscriptionError$1.L$7 = dictationLifecycleEvent;
                dictationTracer$onTranscriptionError$1.L$8 = mutex;
                dictationTracer$onTranscriptionError$1.L$9 = null;
                dictationTracer$onTranscriptionError$1.L$10 = m14824b;
                dictationTracer$onTranscriptionError$1.label = 2;
                if (dictationTracer3.finishDictationSession(spanStatus, dictationTracer$onTranscriptionError$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
                str5 = str3;
                mutex.mo15605p(null);
                throw th;
            }
            if (i != 0) {
            }
        } catch (CancellationException e5) {
            throw e5;
        }
        dictationTracer$onTranscriptionError$1 = new DictationTracer$onTranscriptionError$1(dictationTracer3, nv0Var);
        Object obj2 = dictationTracer$onTranscriptionError$1.result;
        coroutineSingletons = CoroutineSingletons.f27361d;
        i = dictationTracer$onTranscriptionError$1.label;
    }

    public final void recordAudioAfterCommit$app(AudioAfterCommit drop, String transcriptionId) {
        drop.getClass();
        if (transcriptionId == null) {
            return;
        }
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        C3889y c3889y = new C3889y(15);
        c3889y.f42851e = transcriptionId;
        c3889y.f42852i = drop;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(c3889y);
    }

    public final void recordDictationStop(long elapsedRealtimeMs) {
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        C3507od c3507od = new C3507od(3);
        c3507od.f33282e = elapsedRealtimeMs;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(c3507od);
    }

    public final void recordFailureCause(DictationFailureReason reason) {
        reason.getClass();
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        C0629b0 c0629b0 = new C0629b0(20);
        c0629b0.f7349e = reason;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(c0629b0);
    }

    public final void recordInstantStartArm(String arm) {
        arm.getClass();
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        b10 b10Var = new b10(9);
        b10Var.f7369e = arm;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(b10Var);
    }

    public final void recordServerRegion(String region) {
        region.getClass();
        DictationAttemptRegistry dictationAttemptRegistry = this.attempts;
        b10 b10Var = new b10(10);
        b10Var.f7369e = region;
        VarHandle.storeStoreFence();
        dictationAttemptRegistry.update(b10Var);
    }

    public final void setSessionInfoProvider(Function0<SessionInfo> function0) {
        this.sessionInfoProvider = function0;
    }

    public final void setTelemetryGate$app(TelemetryGate telemetryGate) {
        telemetryGate.getClass();
        this.telemetryGate = telemetryGate;
    }

    @Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DictationTracer$Companion;", "", "<init>", "()V", "", "transcriptionId", "snapshotTranscriptionId", "snapshotBubbleId", "resolveCorrelatedBubbleId$app", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "resolveCorrelatedBubbleId", "result", "", "httpFallbackExtra$app", "(Ljava/lang/String;)Ljava/util/Map;", "httpFallbackExtra", AuthSignalTelemetry.C1705a.OUTCOME, "reason", "packageName", "opportunityId", "buildBubbleOutcomeAttributes$app", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "buildBubbleOutcomeAttributes", "Lcom/wispr/flowapp/sentry/DictationTracer;", "instance$delegate", "Ly63;", "getInstance", "()Lcom/wispr/flowapp/sentry/DictationTracer;", "instance", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Map<String, Object> buildBubbleOutcomeAttributes$app(String outcome, String reason, String packageName, String opportunityId) {
            outcome.getClass();
            reason.getClass();
            opportunityId.getClass();
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome);
            if (!reason.equals("none")) {
                mapBuilder.put("reason", reason);
            }
            if (packageName != null) {
                mapBuilder.put("package_name", packageName);
            }
            mapBuilder.put("opportunity_id", opportunityId);
            return mapBuilder.m14824b();
        }

        public final DictationTracer getInstance() {
            return (DictationTracer) DictationTracer.instance$delegate.getF27288d();
        }

        public final Map<String, String> httpFallbackExtra$app(String result) {
            return result == null ? C3248c.m14835c() : xp5.m20985q("http_fallback_result", result);
        }

        public final String resolveCorrelatedBubbleId$app(String transcriptionId, String snapshotTranscriptionId, String snapshotBubbleId) {
            if (transcriptionId == null || !transcriptionId.equals(snapshotTranscriptionId)) {
                return null;
            }
            return snapshotBubbleId;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DictationTracer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ DictationTracer(SentryTransactionManager sentryTransactionManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SentryTransactionManager.INSTANCE.getInstance() : sentryTransactionManager);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracerKt.java =====
package com.wispr.flowapp.sentry;

import com.wispr.analytics.MultivariateArm;
import com.wispr.analytics.MultivariateArmResolverKt;
import com.wispr.data.flowbar.AccessibilityHealth;
import com.wispr.data.flowbar.AccessibilityHealthState;
import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\n\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m14736d2 = {"journeyKey", "", "Lcom/wispr/data/flowbar/AccessibilityHealth;", "processRepairState", "UNRESOLVED_ARM", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationTracerKt {
    private static final String UNRESOLVED_ARM = MultivariateArmResolverKt.getArmTag(MultivariateArm.Unresolved);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccessibilityHealth.values().length];
            try {
                iArr[AccessibilityHealth.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccessibilityHealth.Healthy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccessibilityHealth.Rebinding.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccessibilityHealth.ServiceUnresponsive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AccessibilityHealth.PermissionRevoked.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String journeyKey(AccessibilityHealth accessibilityHealth) {
        accessibilityHealth.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[accessibilityHealth.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return "healthy";
        }
        if (i == 3) {
            return "rebinding";
        }
        if (i == 4) {
            return "service_unresponsive";
        }
        if (i == 5) {
            return "permission_revoked";
        }
        ra0.m18540d();
        return null;
    }

    public static final String processRepairState() {
        return journeyKey((AccessibilityHealth) AccessibilityHealthState.INSTANCE.getHealth().getValue());
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DictationTracingContractKt.java =====
package com.wispr.flowapp.sentry;

import com.wispr.flowapp.navigation.AppNavViewModel;
import com.wispr.transcription.TranscribeGrpcInteractor;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14736d2 = {"connectFailureReason", "Lcom/wispr/flowapp/sentry/DictationFailureReason;", AppNavViewModel.LINKEDIN_ERROR_PATH_SEGMENT, "", "CAPTURE_GAP_UNMEASURED", "", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class DictationTracingContractKt {
    public static final String CAPTURE_GAP_UNMEASURED = "unmeasured";

    public static final DictationFailureReason connectFailureReason(Throwable th) {
        th.getClass();
        return th instanceof TranscribeGrpcInteractor.GrpcClientError ? DictationFailureReason.CLIENT_STATE_ERROR : DictationFailureReason.NETWORK_ERROR;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/DowntimeRecord.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.qm1;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001:\u0002)*B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u000bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bÊ\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002¨\u0006+"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DowntimeRecord;", "", "downtimeMs", "", "exitWallclock", "recoveredAtWallclock", "wasReboot", "", "shutdownKind", "Lcom/wispr/flowapp/sentry/DowntimeRecord$ShutdownKind;", "exitReason", "", "lastStateBeforeGap", "Lcom/wispr/flowapp/sentry/DowntimeRecord$LastState;", "<init>", "(JJJZLcom/wispr/flowapp/sentry/DowntimeRecord$ShutdownKind;Ljava/lang/String;Lcom/wispr/flowapp/sentry/DowntimeRecord$LastState;)V", "getDowntimeMs", "()J", "getExitWallclock", "getRecoveredAtWallclock", "getWasReboot", "()Z", "getShutdownKind", "()Lcom/wispr/flowapp/sentry/DowntimeRecord$ShutdownKind;", "getExitReason", "()Ljava/lang/String;", "getLastStateBeforeGap", "()Lcom/wispr/flowapp/sentry/DowntimeRecord$LastState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "ShutdownKind", "LastState", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DowntimeRecord {
    public static final int $stable = 0;
    private final long downtimeMs;
    private final String exitReason;
    private final long exitWallclock;
    private final LastState lastStateBeforeGap;
    private final long recoveredAtWallclock;
    private final ShutdownKind shutdownKind;
    private final boolean wasReboot;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DowntimeRecord$LastState;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "BOUND", "UNBOUND", "UNKNOWN", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class LastState {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ LastState[] $VALUES;
        public static final LastState BOUND = new LastState("BOUND", 0, LivenessSessionRecord.STATE_BOUND);
        public static final LastState UNBOUND = new LastState("UNBOUND", 1, LivenessSessionRecord.STATE_UNBOUND);
        public static final LastState UNKNOWN = new LastState("UNKNOWN", 2, "unknown");
        private final String key;

        private static final /* synthetic */ LastState[] $values() {
            return new LastState[]{BOUND, UNBOUND, UNKNOWN};
        }

        static {
            LastState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private LastState(String str, int i, String str2) {
            this.key = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static LastState valueOf(String str) {
            return (LastState) Enum.valueOf(LastState.class, str);
        }

        public static LastState[] values() {
            return (LastState[]) $VALUES.clone();
        }

        public final String getKey() {
            return this.key;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/DowntimeRecord$ShutdownKind;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CLEAN", "UNEXPECTED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class ShutdownKind {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ ShutdownKind[] $VALUES;
        public static final ShutdownKind CLEAN = new ShutdownKind("CLEAN", 0, "clean");
        public static final ShutdownKind UNEXPECTED = new ShutdownKind("UNEXPECTED", 1, "unexpected");
        private final String key;

        private static final /* synthetic */ ShutdownKind[] $values() {
            return new ShutdownKind[]{CLEAN, UNEXPECTED};
        }

        static {
            ShutdownKind[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private ShutdownKind(String str, int i, String str2) {
            this.key = str2;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static ShutdownKind valueOf(String str) {
            return (ShutdownKind) Enum.valueOf(ShutdownKind.class, str);
        }

        public static ShutdownKind[] values() {
            return (ShutdownKind[]) $VALUES.clone();
        }

        public final String getKey() {
            return this.key;
        }
    }

    public DowntimeRecord(long j, long j2, long j3, boolean z, ShutdownKind shutdownKind, String str, LastState lastState) {
        shutdownKind.getClass();
        str.getClass();
        lastState.getClass();
        this.downtimeMs = j;
        this.exitWallclock = j2;
        this.recoveredAtWallclock = j3;
        this.wasReboot = z;
        this.shutdownKind = shutdownKind;
        this.exitReason = str;
        this.lastStateBeforeGap = lastState;
    }

    public static /* synthetic */ DowntimeRecord copy$default(DowntimeRecord downtimeRecord, long j, long j2, long j3, boolean z, ShutdownKind shutdownKind, String str, LastState lastState, int i, Object obj) {
        if ((i & 1) != 0) {
            j = downtimeRecord.downtimeMs;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            j2 = downtimeRecord.exitWallclock;
        }
        return downtimeRecord.copy(j4, j2, (i & 4) != 0 ? downtimeRecord.recoveredAtWallclock : j3, (i & 8) != 0 ? downtimeRecord.wasReboot : z, (i & 16) != 0 ? downtimeRecord.shutdownKind : shutdownKind, (i & 32) != 0 ? downtimeRecord.exitReason : str, (i & 64) != 0 ? downtimeRecord.lastStateBeforeGap : lastState);
    }

    /* renamed from: component1, reason: from getter */
    public final long getDowntimeMs() {
        return this.downtimeMs;
    }

    /* renamed from: component2, reason: from getter */
    public final long getExitWallclock() {
        return this.exitWallclock;
    }

    /* renamed from: component3, reason: from getter */
    public final long getRecoveredAtWallclock() {
        return this.recoveredAtWallclock;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getWasReboot() {
        return this.wasReboot;
    }

    /* renamed from: component5, reason: from getter */
    public final ShutdownKind getShutdownKind() {
        return this.shutdownKind;
    }

    /* renamed from: component6, reason: from getter */
    public final String getExitReason() {
        return this.exitReason;
    }

    /* renamed from: component7, reason: from getter */
    public final LastState getLastStateBeforeGap() {
        return this.lastStateBeforeGap;
    }

    public final DowntimeRecord copy(long downtimeMs, long exitWallclock, long recoveredAtWallclock, boolean wasReboot, ShutdownKind shutdownKind, String exitReason, LastState lastStateBeforeGap) {
        shutdownKind.getClass();
        exitReason.getClass();
        lastStateBeforeGap.getClass();
        return new DowntimeRecord(downtimeMs, exitWallclock, recoveredAtWallclock, wasReboot, shutdownKind, exitReason, lastStateBeforeGap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DowntimeRecord)) {
            return false;
        }
        DowntimeRecord downtimeRecord = (DowntimeRecord) other;
        return this.downtimeMs == downtimeRecord.downtimeMs && this.exitWallclock == downtimeRecord.exitWallclock && this.recoveredAtWallclock == downtimeRecord.recoveredAtWallclock && this.wasReboot == downtimeRecord.wasReboot && this.shutdownKind == downtimeRecord.shutdownKind && Intrinsics.m14858c(this.exitReason, downtimeRecord.exitReason) && this.lastStateBeforeGap == downtimeRecord.lastStateBeforeGap;
    }

    public final long getDowntimeMs() {
        return this.downtimeMs;
    }

    public final String getExitReason() {
        return this.exitReason;
    }

    public final long getExitWallclock() {
        return this.exitWallclock;
    }

    public final LastState getLastStateBeforeGap() {
        return this.lastStateBeforeGap;
    }

    public final long getRecoveredAtWallclock() {
        return this.recoveredAtWallclock;
    }

    public final ShutdownKind getShutdownKind() {
        return this.shutdownKind;
    }

    public final boolean getWasReboot() {
        return this.wasReboot;
    }

    public int hashCode() {
        return this.lastStateBeforeGap.hashCode() + xp5.m20974f((this.shutdownKind.hashCode() + xp5.m20973e(sx2.m19170b(sx2.m19170b(Long.hashCode(this.downtimeMs) * 31, 31, this.exitWallclock), 31, this.recoveredAtWallclock), 31, this.wasReboot)) * 31, this.exitReason, 31);
    }

    public String toString() {
        long j = this.downtimeMs;
        long j2 = this.exitWallclock;
        long j3 = this.recoveredAtWallclock;
        boolean z = this.wasReboot;
        ShutdownKind shutdownKind = this.shutdownKind;
        String str = this.exitReason;
        LastState lastState = this.lastStateBeforeGap;
        StringBuilder m20984p = xp5.m20984p(j, "DowntimeRecord(downtimeMs=", ", exitWallclock=");
        m20984p.append(j2);
        AbstractC2387g.m11477C(m20984p, ", recoveredAtWallclock=", j3, ", wasReboot=");
        m20984p.append(z);
        m20984p.append(", shutdownKind=");
        m20984p.append(shutdownKind);
        m20984p.append(", exitReason=");
        m20984p.append(str);
        m20984p.append(", lastStateBeforeGap=");
        m20984p.append(lastState);
        m20984p.append(")");
        return m20984p.toString();
    }
}

// ===== FILE: com/wispr/flowapp/sentry/ErrorSource.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.C3958zu;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/ErrorSource;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AUDIO_ENGINE", "TRANSCRIPTION", "NETWORK", "MICROPHONE", "INSERTION", "OVERLAY", "ACCESSIBILITY_SERVICE", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ErrorSource {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ ErrorSource[] $VALUES;
    private final String key;
    public static final ErrorSource AUDIO_ENGINE = new ErrorSource("AUDIO_ENGINE", 0, "audio_engine");
    public static final ErrorSource TRANSCRIPTION = new ErrorSource("TRANSCRIPTION", 1, "transcription");
    public static final ErrorSource NETWORK = new ErrorSource("NETWORK", 2, C3958zu.f44764u);
    public static final ErrorSource MICROPHONE = new ErrorSource("MICROPHONE", 3, "microphone");
    public static final ErrorSource INSERTION = new ErrorSource("INSERTION", 4, "insertion");
    public static final ErrorSource OVERLAY = new ErrorSource("OVERLAY", 5, "overlay");
    public static final ErrorSource ACCESSIBILITY_SERVICE = new ErrorSource("ACCESSIBILITY_SERVICE", 6, "accessibility_service");

    private static final /* synthetic */ ErrorSource[] $values() {
        return new ErrorSource[]{AUDIO_ENGINE, TRANSCRIPTION, NETWORK, MICROPHONE, INSERTION, OVERLAY, ACCESSIBILITY_SERVICE};
    }

    static {
        ErrorSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private ErrorSource(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static ErrorSource valueOf(String str) {
        return (ErrorSource) Enum.valueOf(ErrorSource.class, str);
    }

    public static ErrorSource[] values() {
        return (ErrorSource[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/EventDeduplicator.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/EventDeduplicator;", "", "<init>", "()V", "lastEventKey", "", "lastEventTimeMs", "", "lock", "shouldEmit", "", "eventKey", "dedupeWindowMs", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class EventDeduplicator {
    public static final long DEFAULT_DEDUPE_WINDOW_MS = 100;
    private volatile String lastEventKey;
    private volatile long lastEventTimeMs;
    private final Object lock = new Object();
    public static final int $stable = 8;

    public static /* synthetic */ boolean shouldEmit$default(EventDeduplicator eventDeduplicator, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 100;
        }
        return eventDeduplicator.shouldEmit(str, j);
    }

    public final boolean shouldEmit(String eventKey, long dedupeWindowMs) {
        eventKey.getClass();
        synchronized (this.lock) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Intrinsics.m14858c(eventKey, this.lastEventKey) && currentTimeMillis - this.lastEventTimeMs < dedupeWindowMs) {
                return false;
            }
            this.lastEventKey = eventKey;
            this.lastEventTimeMs = currentTimeMillis;
            return true;
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/FileTranscribeMetrics.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.transcription.FileTranscribeTelemetry;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import p000.db0;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J*\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/FileTranscribeMetrics;", "Lcom/wispr/transcription/FileTranscribeTelemetry$Sink;", "<init>", "()V", "METRIC_FILE_TRANSCRIBE", "", "METRIC_FILE_TRANSCRIBE_DURATION", "onOutcome", "", "surface", "result", "durationMs", "", "buildOutcomeTags", "", DeviceDimensionProvider.KEY_APP_VERSION, "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FileTranscribeMetrics implements FileTranscribeTelemetry.Sink {
    public static final int $stable = 0;
    public static final FileTranscribeMetrics INSTANCE = new FileTranscribeMetrics();
    private static final String METRIC_FILE_TRANSCRIBE = "android.transcribe.file";
    private static final String METRIC_FILE_TRANSCRIBE_DURATION = "android.transcribe.file.duration_ms";

    private FileTranscribeMetrics() {
    }

    public final Map<String, String> buildOutcomeTags(String surface, String result, String appVersion) {
        surface.getClass();
        result.getClass();
        appVersion.getClass();
        return C3248c.m14838f(new Pair("surface", surface), new Pair("result", result), new Pair("app_version", appVersion));
    }

    @Override // com.wispr.transcription.FileTranscribeTelemetry.Sink
    public void onOutcome(String surface, String result, long durationMs) {
        surface.getClass();
        result.getClass();
        try {
            Map<String, String> buildOutcomeTags = buildOutcomeTags(surface, result, "2.8.7");
            SentryStandardTagsKt.emitSentryCount(METRIC_FILE_TRANSCRIBE, buildOutcomeTags);
            SentryStandardTagsKt.emitSentryDistribution(METRIC_FILE_TRANSCRIBE_DURATION, durationMs, buildOutcomeTags);
        } catch (Exception e) {
            db0.m9174x("file transcribe telemetry emit failed: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/FinalErrorReason.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/FinalErrorReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AUDIO_CAPTURE_ERROR", "EMPTY_AUDIO", "TRANSCRIPTION_ERROR", "NETWORK_ERROR", "EMPTY_RESPONSE", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class FinalErrorReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ FinalErrorReason[] $VALUES;
    private final String key;
    public static final FinalErrorReason AUDIO_CAPTURE_ERROR = new FinalErrorReason("AUDIO_CAPTURE_ERROR", 0, "audio_capture_error");
    public static final FinalErrorReason EMPTY_AUDIO = new FinalErrorReason("EMPTY_AUDIO", 1, "empty_audio");
    public static final FinalErrorReason TRANSCRIPTION_ERROR = new FinalErrorReason("TRANSCRIPTION_ERROR", 2, "transcription_error");
    public static final FinalErrorReason NETWORK_ERROR = new FinalErrorReason("NETWORK_ERROR", 3, "network_error");
    public static final FinalErrorReason EMPTY_RESPONSE = new FinalErrorReason("EMPTY_RESPONSE", 4, "empty_response");

    private static final /* synthetic */ FinalErrorReason[] $values() {
        return new FinalErrorReason[]{AUDIO_CAPTURE_ERROR, EMPTY_AUDIO, TRANSCRIPTION_ERROR, NETWORK_ERROR, EMPTY_RESPONSE};
    }

    static {
        FinalErrorReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private FinalErrorReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static FinalErrorReason valueOf(String str) {
        return (FinalErrorReason) Enum.valueOf(FinalErrorReason.class, str);
    }

    public static FinalErrorReason[] values() {
        return (FinalErrorReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/GhostEpisodePhase.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/GhostEpisodePhase;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "PROBED", "CONFIRMED", "RECOVERED", "EXHAUSTED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostEpisodePhase {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostEpisodePhase[] $VALUES;
    private final String tag;
    public static final GhostEpisodePhase PROBED = new GhostEpisodePhase("PROBED", 0, "probed");
    public static final GhostEpisodePhase CONFIRMED = new GhostEpisodePhase("CONFIRMED", 1, "confirmed");
    public static final GhostEpisodePhase RECOVERED = new GhostEpisodePhase("RECOVERED", 2, "recovered");
    public static final GhostEpisodePhase EXHAUSTED = new GhostEpisodePhase("EXHAUSTED", 3, "exhausted");

    private static final /* synthetic */ GhostEpisodePhase[] $values() {
        return new GhostEpisodePhase[]{PROBED, CONFIRMED, RECOVERED, EXHAUSTED};
    }

    static {
        GhostEpisodePhase[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private GhostEpisodePhase(String str, int i, String str2) {
        this.tag = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostEpisodePhase valueOf(String str) {
        return (GhostEpisodePhase) Enum.valueOf(GhostEpisodePhase.class, str);
    }

    public static GhostEpisodePhase[] values() {
        return (GhostEpisodePhase[]) $VALUES.clone();
    }

    public final String getTag() {
        return this.tag;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/GhostEpisodeTags.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fÊ\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/GhostEpisodeTags;", "", "phase", "Lcom/wispr/flowapp/sentry/GhostEpisodePhase;", "ghostKind", "", "probe", "attachResult", "recoveryPath", "variant", "<init>", "(Lcom/wispr/flowapp/sentry/GhostEpisodePhase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhase", "()Lcom/wispr/flowapp/sentry/GhostEpisodePhase;", "getGhostKind", "()Ljava/lang/String;", "getProbe", "getAttachResult", "getRecoveryPath", "getVariant", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class GhostEpisodeTags {
    public static final int $stable = 0;
    private final String attachResult;
    private final String ghostKind;
    private final GhostEpisodePhase phase;
    private final String probe;
    private final String recoveryPath;
    private final String variant;

    public GhostEpisodeTags(GhostEpisodePhase ghostEpisodePhase, String str, String str2, String str3, String str4, String str5) {
        ghostEpisodePhase.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.phase = ghostEpisodePhase;
        this.ghostKind = str;
        this.probe = str2;
        this.attachResult = str3;
        this.recoveryPath = str4;
        this.variant = str5;
    }

    public static /* synthetic */ GhostEpisodeTags copy$default(GhostEpisodeTags ghostEpisodeTags, GhostEpisodePhase ghostEpisodePhase, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            ghostEpisodePhase = ghostEpisodeTags.phase;
        }
        if ((i & 2) != 0) {
            str = ghostEpisodeTags.ghostKind;
        }
        if ((i & 4) != 0) {
            str2 = ghostEpisodeTags.probe;
        }
        if ((i & 8) != 0) {
            str3 = ghostEpisodeTags.attachResult;
        }
        if ((i & 16) != 0) {
            str4 = ghostEpisodeTags.recoveryPath;
        }
        if ((i & 32) != 0) {
            str5 = ghostEpisodeTags.variant;
        }
        String str6 = str4;
        String str7 = str5;
        return ghostEpisodeTags.copy(ghostEpisodePhase, str, str2, str3, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final GhostEpisodePhase getPhase() {
        return this.phase;
    }

    /* renamed from: component2, reason: from getter */
    public final String getGhostKind() {
        return this.ghostKind;
    }

    /* renamed from: component3, reason: from getter */
    public final String getProbe() {
        return this.probe;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAttachResult() {
        return this.attachResult;
    }

    /* renamed from: component5, reason: from getter */
    public final String getRecoveryPath() {
        return this.recoveryPath;
    }

    /* renamed from: component6, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    public final GhostEpisodeTags copy(GhostEpisodePhase phase, String ghostKind, String probe, String attachResult, String recoveryPath, String variant) {
        phase.getClass();
        ghostKind.getClass();
        probe.getClass();
        attachResult.getClass();
        recoveryPath.getClass();
        variant.getClass();
        return new GhostEpisodeTags(phase, ghostKind, probe, attachResult, recoveryPath, variant);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GhostEpisodeTags)) {
            return false;
        }
        GhostEpisodeTags ghostEpisodeTags = (GhostEpisodeTags) other;
        return this.phase == ghostEpisodeTags.phase && Intrinsics.m14858c(this.ghostKind, ghostEpisodeTags.ghostKind) && Intrinsics.m14858c(this.probe, ghostEpisodeTags.probe) && Intrinsics.m14858c(this.attachResult, ghostEpisodeTags.attachResult) && Intrinsics.m14858c(this.recoveryPath, ghostEpisodeTags.recoveryPath) && Intrinsics.m14858c(this.variant, ghostEpisodeTags.variant);
    }

    public final String getAttachResult() {
        return this.attachResult;
    }

    public final String getGhostKind() {
        return this.ghostKind;
    }

    public final GhostEpisodePhase getPhase() {
        return this.phase;
    }

    public final String getProbe() {
        return this.probe;
    }

    public final String getRecoveryPath() {
        return this.recoveryPath;
    }

    public final String getVariant() {
        return this.variant;
    }

    public int hashCode() {
        return this.variant.hashCode() + xp5.m20974f(xp5.m20974f(xp5.m20974f(xp5.m20974f(this.phase.hashCode() * 31, this.ghostKind, 31), this.probe, 31), this.attachResult, 31), this.recoveryPath, 31);
    }

    public String toString() {
        GhostEpisodePhase ghostEpisodePhase = this.phase;
        String str = this.ghostKind;
        String str2 = this.probe;
        String str3 = this.attachResult;
        String str4 = this.recoveryPath;
        String str5 = this.variant;
        StringBuilder sb = new StringBuilder("GhostEpisodeTags(phase=");
        sb.append(ghostEpisodePhase);
        sb.append(", ghostKind=");
        sb.append(str);
        sb.append(", probe=");
        xp5.m20992x(sb, str2, ", attachResult=", str3, ", recoveryPath=");
        return db0.m9166p(sb, str4, ", variant=", str5, ")");
    }
}

// ===== FILE: com/wispr/flowapp/sentry/GhostIntegral.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import p000.AbstractC2387g;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/GhostIntegral;", "", "ghost", "", "anchorElapsedMs", "", "ghostMs", "episodes", "<init>", "(ZJJJ)V", "getGhost", "()Z", "getAnchorElapsedMs", "()J", "getGhostMs", "getEpisodes", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final /* data */ class GhostIntegral {
    private final long anchorElapsedMs;
    private final long episodes;
    private final boolean ghost;
    private final long ghostMs;

    public GhostIntegral(boolean z, long j, long j2, long j3) {
        this.ghost = z;
        this.anchorElapsedMs = j;
        this.ghostMs = j2;
        this.episodes = j3;
    }

    public static /* synthetic */ GhostIntegral copy$default(GhostIntegral ghostIntegral, boolean z, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = ghostIntegral.ghost;
        }
        if ((i & 2) != 0) {
            j = ghostIntegral.anchorElapsedMs;
        }
        if ((i & 4) != 0) {
            j2 = ghostIntegral.ghostMs;
        }
        if ((i & 8) != 0) {
            j3 = ghostIntegral.episodes;
        }
        long j4 = j3;
        return ghostIntegral.copy(z, j, j2, j4);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getGhost() {
        return this.ghost;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAnchorElapsedMs() {
        return this.anchorElapsedMs;
    }

    /* renamed from: component3, reason: from getter */
    public final long getGhostMs() {
        return this.ghostMs;
    }

    /* renamed from: component4, reason: from getter */
    public final long getEpisodes() {
        return this.episodes;
    }

    public final GhostIntegral copy(boolean ghost, long anchorElapsedMs, long ghostMs, long episodes) {
        return new GhostIntegral(ghost, anchorElapsedMs, ghostMs, episodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GhostIntegral)) {
            return false;
        }
        GhostIntegral ghostIntegral = (GhostIntegral) other;
        return this.ghost == ghostIntegral.ghost && this.anchorElapsedMs == ghostIntegral.anchorElapsedMs && this.ghostMs == ghostIntegral.ghostMs && this.episodes == ghostIntegral.episodes;
    }

    public final long getAnchorElapsedMs() {
        return this.anchorElapsedMs;
    }

    public final long getEpisodes() {
        return this.episodes;
    }

    public final boolean getGhost() {
        return this.ghost;
    }

    public final long getGhostMs() {
        return this.ghostMs;
    }

    public int hashCode() {
        return Long.hashCode(this.episodes) + sx2.m19170b(sx2.m19170b(Boolean.hashCode(this.ghost) * 31, 31, this.anchorElapsedMs), 31, this.ghostMs);
    }

    public String toString() {
        boolean z = this.ghost;
        long j = this.anchorElapsedMs;
        long j2 = this.ghostMs;
        long j3 = this.episodes;
        StringBuilder sb = new StringBuilder("GhostIntegral(ghost=");
        sb.append(z);
        sb.append(", anchorElapsedMs=");
        sb.append(j);
        AbstractC2387g.m11477C(sb, ", ghostMs=", j2, ", episodes=");
        return sx2.m19180l(j3, ")", sb);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/JourneyContext.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, m14736d2 = {"Lcom/wispr/flowapp/sentry/JourneyContext;", "", "attemptId", "", "transcriptionId", "opportunityId", "packageName", "flowState", "serverRegion", "repairState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttemptId", "()Ljava/lang/String;", "getTranscriptionId", "getOpportunityId", "getPackageName", "getFlowState", "getServerRegion", "getRepairState", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class JourneyContext {
    public static final int $stable = 0;
    private final String attemptId;
    private final String flowState;
    private final String opportunityId;
    private final String packageName;
    private final String repairState;
    private final String serverRegion;
    private final String transcriptionId;

    public /* synthetic */ JourneyContext(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }

    public static /* synthetic */ JourneyContext copy$default(JourneyContext journeyContext, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = journeyContext.attemptId;
        }
        if ((i & 2) != 0) {
            str2 = journeyContext.transcriptionId;
        }
        if ((i & 4) != 0) {
            str3 = journeyContext.opportunityId;
        }
        if ((i & 8) != 0) {
            str4 = journeyContext.packageName;
        }
        if ((i & 16) != 0) {
            str5 = journeyContext.flowState;
        }
        if ((i & 32) != 0) {
            str6 = journeyContext.serverRegion;
        }
        if ((i & 64) != 0) {
            str7 = journeyContext.repairState;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return journeyContext.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAttemptId() {
        return this.attemptId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTranscriptionId() {
        return this.transcriptionId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOpportunityId() {
        return this.opportunityId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFlowState() {
        return this.flowState;
    }

    /* renamed from: component6, reason: from getter */
    public final String getServerRegion() {
        return this.serverRegion;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRepairState() {
        return this.repairState;
    }

    public final JourneyContext copy(String attemptId, String transcriptionId, String opportunityId, String packageName, String flowState, String serverRegion, String repairState) {
        return new JourneyContext(attemptId, transcriptionId, opportunityId, packageName, flowState, serverRegion, repairState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyContext)) {
            return false;
        }
        JourneyContext journeyContext = (JourneyContext) other;
        return Intrinsics.m14858c(this.attemptId, journeyContext.attemptId) && Intrinsics.m14858c(this.transcriptionId, journeyContext.transcriptionId) && Intrinsics.m14858c(this.opportunityId, journeyContext.opportunityId) && Intrinsics.m14858c(this.packageName, journeyContext.packageName) && Intrinsics.m14858c(this.flowState, journeyContext.flowState) && Intrinsics.m14858c(this.serverRegion, journeyContext.serverRegion) && Intrinsics.m14858c(this.repairState, journeyContext.repairState);
    }

    public final String getAttemptId() {
        return this.attemptId;
    }

    public final String getFlowState() {
        return this.flowState;
    }

    public final String getOpportunityId() {
        return this.opportunityId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getRepairState() {
        return this.repairState;
    }

    public final String getServerRegion() {
        return this.serverRegion;
    }

    public final String getTranscriptionId() {
        return this.transcriptionId;
    }

    public int hashCode() {
        String str = this.attemptId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.transcriptionId;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.opportunityId;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.packageName;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.flowState;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.serverRegion;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.repairState;
        return hashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        String str = this.attemptId;
        String str2 = this.transcriptionId;
        String str3 = this.opportunityId;
        String str4 = this.packageName;
        String str5 = this.flowState;
        String str6 = this.serverRegion;
        String str7 = this.repairState;
        StringBuilder m11491m = AbstractC2387g.m11491m("JourneyContext(attemptId=", str, ", transcriptionId=", str2, ", opportunityId=");
        xp5.m20992x(m11491m, str3, ", packageName=", str4, ", flowState=");
        xp5.m20992x(m11491m, str5, ", serverRegion=", str6, ", repairState=");
        return db0.m9165o(m11491m, str7, ")");
    }

    public JourneyContext(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.attemptId = str;
        this.transcriptionId = str2;
        this.opportunityId = str3;
        this.packageName = str4;
        this.flowState = str5;
        this.serverRegion = str6;
        this.repairState = str7;
    }

    public JourneyContext() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/JourneyNode.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/JourneyNode;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "AUDIO_AFTER_COMMIT", "BUBBLE_VISIBILITY_OUTCOME", "DICTATION_ATTEMPTED", "DICTATION_REJECTED", "DICTATION_STARTED", "DICTATION_STOPPED", "DICTATION_TERMINAL", "TEXT_INSERTION_OUTCOME", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class JourneyNode {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ JourneyNode[] $VALUES;
    public static final JourneyNode AUDIO_AFTER_COMMIT = new JourneyNode("AUDIO_AFTER_COMMIT", 0, "audio_after_commit");
    public static final JourneyNode BUBBLE_VISIBILITY_OUTCOME = new JourneyNode("BUBBLE_VISIBILITY_OUTCOME", 1, "bubble_visibility_outcome");
    public static final JourneyNode DICTATION_ATTEMPTED = new JourneyNode("DICTATION_ATTEMPTED", 2, "dictation_attempted");
    public static final JourneyNode DICTATION_REJECTED = new JourneyNode("DICTATION_REJECTED", 3, "dictation_rejected");
    public static final JourneyNode DICTATION_STARTED = new JourneyNode("DICTATION_STARTED", 4, "dictation_started");
    public static final JourneyNode DICTATION_STOPPED = new JourneyNode("DICTATION_STOPPED", 5, "dictation_stopped");
    public static final JourneyNode DICTATION_TERMINAL = new JourneyNode("DICTATION_TERMINAL", 6, "dictation_terminal");
    public static final JourneyNode TEXT_INSERTION_OUTCOME = new JourneyNode("TEXT_INSERTION_OUTCOME", 7, "text_insertion_outcome");
    private final String key;

    private static final /* synthetic */ JourneyNode[] $values() {
        return new JourneyNode[]{AUDIO_AFTER_COMMIT, BUBBLE_VISIBILITY_OUTCOME, DICTATION_ATTEMPTED, DICTATION_REJECTED, DICTATION_STARTED, DICTATION_STOPPED, DICTATION_TERMINAL, TEXT_INSERTION_OUTCOME};
    }

    static {
        JourneyNode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private JourneyNode(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static JourneyNode valueOf(String str) {
        return (JourneyNode) Enum.valueOf(JourneyNode.class, str);
    }

    public static JourneyNode[] values() {
        return (JourneyNode[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/JourneyOutcome.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/JourneyOutcome;", "", "<init>", "()V", "SUCCESS", "", "FAILURE", "CANCELLED", "REJECTED", "SHOWN", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class JourneyOutcome {
    public static final int $stable = 0;
    public static final String CANCELLED = "cancelled";
    public static final String FAILURE = "failure";
    public static final JourneyOutcome INSTANCE = new JourneyOutcome();
    public static final String REJECTED = "rejected";
    public static final String SHOWN = "shown";
    public static final String SUCCESS = "success";

    private JourneyOutcome() {
    }
}

// ===== FILE: com/wispr/flowapp/sentry/LivenessSessionRecord.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.sx2;
import p000.xp5;
import p000.y13;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 92\u00020\u0001:\u00019B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\u0095\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001J\u0014\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010#\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001fÊ\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0002¨\u0006:"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/LivenessSessionRecord;", "", "sessionStartWallclock", "", "lastAliveWallclock", "recoveredAtWallclock", "aliveObservedMs", "unobservedMs", "downtimeMs", "endedReason", "", "heartbeatIntervalMs", "isClockAnomaly", "", "lastStateBeforeGap", "isDozeAtRecovery", "isPowerSaveAtRecovery", "batteryOptExemptAtRecovery", "emittedVia", "<init>", "(JJJJJJLjava/lang/String;JZLjava/lang/String;ZZZLjava/lang/String;)V", "getSessionStartWallclock", "()J", "getLastAliveWallclock", "getRecoveredAtWallclock", "getAliveObservedMs", "getUnobservedMs", "getDowntimeMs", "getEndedReason", "()Ljava/lang/String;", "getHeartbeatIntervalMs", "()Z", "getLastStateBeforeGap", "getBatteryOptExemptAtRecovery", "getEmittedVia", "tilesExactly", "getTilesExactly", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LivenessSessionRecord {
    public static final int $stable = 0;
    private static final long CLOCK_ANOMALY_TOLERANCE_MS = 2000;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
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

    public /* synthetic */ LivenessSessionRecord(long j, long j2, long j3, long j4, long j5, long j6, String str, long j7, boolean z, String str2, boolean z2, boolean z3, boolean z4, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, str, j7, z, (i & 512) != 0 ? "unknown" : str2, (i & 1024) != 0 ? false : z2, (i & 2048) != 0 ? false : z3, (i & 4096) != 0 ? false : z4, (i & 8192) != 0 ? EMITTED_VIA_FRESH : str3);
    }

    public static /* synthetic */ LivenessSessionRecord copy$default(LivenessSessionRecord livenessSessionRecord, long j, long j2, long j3, long j4, long j5, long j6, String str, long j7, boolean z, String str2, boolean z2, boolean z3, boolean z4, String str3, int i, Object obj) {
        long j8;
        long j9;
        long j10 = (i & 1) != 0 ? livenessSessionRecord.sessionStartWallclock : j;
        long j11 = (i & 2) != 0 ? livenessSessionRecord.lastAliveWallclock : j2;
        long j12 = (i & 4) != 0 ? livenessSessionRecord.recoveredAtWallclock : j3;
        long j13 = (i & 8) != 0 ? livenessSessionRecord.aliveObservedMs : j4;
        long j14 = (i & 16) != 0 ? livenessSessionRecord.unobservedMs : j5;
        long j15 = (i & 32) != 0 ? livenessSessionRecord.downtimeMs : j6;
        String str4 = (i & 64) != 0 ? livenessSessionRecord.endedReason : str;
        if ((i & 128) != 0) {
            j8 = j10;
            j9 = livenessSessionRecord.heartbeatIntervalMs;
        } else {
            j8 = j10;
            j9 = j7;
        }
        return livenessSessionRecord.copy(j8, j11, j12, j13, j14, j15, str4, j9, (i & y13.f42929j) != 0 ? livenessSessionRecord.isClockAnomaly : z, (i & 512) != 0 ? livenessSessionRecord.lastStateBeforeGap : str2, (i & 1024) != 0 ? livenessSessionRecord.isDozeAtRecovery : z2, (i & 2048) != 0 ? livenessSessionRecord.isPowerSaveAtRecovery : z3, (i & 4096) != 0 ? livenessSessionRecord.batteryOptExemptAtRecovery : z4, (i & 8192) != 0 ? livenessSessionRecord.emittedVia : str3);
    }

    /* renamed from: component1, reason: from getter */
    public final long getSessionStartWallclock() {
        return this.sessionStartWallclock;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLastStateBeforeGap() {
        return this.lastStateBeforeGap;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getIsDozeAtRecovery() {
        return this.isDozeAtRecovery;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsPowerSaveAtRecovery() {
        return this.isPowerSaveAtRecovery;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getBatteryOptExemptAtRecovery() {
        return this.batteryOptExemptAtRecovery;
    }

    /* renamed from: component14, reason: from getter */
    public final String getEmittedVia() {
        return this.emittedVia;
    }

    /* renamed from: component2, reason: from getter */
    public final long getLastAliveWallclock() {
        return this.lastAliveWallclock;
    }

    /* renamed from: component3, reason: from getter */
    public final long getRecoveredAtWallclock() {
        return this.recoveredAtWallclock;
    }

    /* renamed from: component4, reason: from getter */
    public final long getAliveObservedMs() {
        return this.aliveObservedMs;
    }

    /* renamed from: component5, reason: from getter */
    public final long getUnobservedMs() {
        return this.unobservedMs;
    }

    /* renamed from: component6, reason: from getter */
    public final long getDowntimeMs() {
        return this.downtimeMs;
    }

    /* renamed from: component7, reason: from getter */
    public final String getEndedReason() {
        return this.endedReason;
    }

    /* renamed from: component8, reason: from getter */
    public final long getHeartbeatIntervalMs() {
        return this.heartbeatIntervalMs;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsClockAnomaly() {
        return this.isClockAnomaly;
    }

    public final LivenessSessionRecord copy(long sessionStartWallclock, long lastAliveWallclock, long recoveredAtWallclock, long aliveObservedMs, long unobservedMs, long downtimeMs, String endedReason, long heartbeatIntervalMs, boolean isClockAnomaly, String lastStateBeforeGap, boolean isDozeAtRecovery, boolean isPowerSaveAtRecovery, boolean batteryOptExemptAtRecovery, String emittedVia) {
        endedReason.getClass();
        lastStateBeforeGap.getClass();
        emittedVia.getClass();
        return new LivenessSessionRecord(sessionStartWallclock, lastAliveWallclock, recoveredAtWallclock, aliveObservedMs, unobservedMs, downtimeMs, endedReason, heartbeatIntervalMs, isClockAnomaly, lastStateBeforeGap, isDozeAtRecovery, isPowerSaveAtRecovery, batteryOptExemptAtRecovery, emittedVia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivenessSessionRecord)) {
            return false;
        }
        LivenessSessionRecord livenessSessionRecord = (LivenessSessionRecord) other;
        return this.sessionStartWallclock == livenessSessionRecord.sessionStartWallclock && this.lastAliveWallclock == livenessSessionRecord.lastAliveWallclock && this.recoveredAtWallclock == livenessSessionRecord.recoveredAtWallclock && this.aliveObservedMs == livenessSessionRecord.aliveObservedMs && this.unobservedMs == livenessSessionRecord.unobservedMs && this.downtimeMs == livenessSessionRecord.downtimeMs && Intrinsics.m14858c(this.endedReason, livenessSessionRecord.endedReason) && this.heartbeatIntervalMs == livenessSessionRecord.heartbeatIntervalMs && this.isClockAnomaly == livenessSessionRecord.isClockAnomaly && Intrinsics.m14858c(this.lastStateBeforeGap, livenessSessionRecord.lastStateBeforeGap) && this.isDozeAtRecovery == livenessSessionRecord.isDozeAtRecovery && this.isPowerSaveAtRecovery == livenessSessionRecord.isPowerSaveAtRecovery && this.batteryOptExemptAtRecovery == livenessSessionRecord.batteryOptExemptAtRecovery && Intrinsics.m14858c(this.emittedVia, livenessSessionRecord.emittedVia);
    }

    public final long getAliveObservedMs() {
        return this.aliveObservedMs;
    }

    public final boolean getBatteryOptExemptAtRecovery() {
        return this.batteryOptExemptAtRecovery;
    }

    public final long getDowntimeMs() {
        return this.downtimeMs;
    }

    public final String getEmittedVia() {
        return this.emittedVia;
    }

    public final String getEndedReason() {
        return this.endedReason;
    }

    public final long getHeartbeatIntervalMs() {
        return this.heartbeatIntervalMs;
    }

    public final long getLastAliveWallclock() {
        return this.lastAliveWallclock;
    }

    public final String getLastStateBeforeGap() {
        return this.lastStateBeforeGap;
    }

    public final long getRecoveredAtWallclock() {
        return this.recoveredAtWallclock;
    }

    public final long getSessionStartWallclock() {
        return this.sessionStartWallclock;
    }

    public final boolean getTilesExactly() {
        long j = this.sessionStartWallclock;
        if (j <= 0) {
            return false;
        }
        long j2 = this.aliveObservedMs;
        if (j2 < 0) {
            return false;
        }
        long j3 = this.unobservedMs;
        if (j3 < 0) {
            return false;
        }
        long j4 = this.downtimeMs;
        return j4 >= 0 && (j2 + j3) + j4 == this.recoveredAtWallclock - j;
    }

    public final long getUnobservedMs() {
        return this.unobservedMs;
    }

    public int hashCode() {
        return this.emittedVia.hashCode() + xp5.m20973e(xp5.m20973e(xp5.m20973e(xp5.m20974f(xp5.m20973e(sx2.m19170b(xp5.m20974f(sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(sx2.m19170b(Long.hashCode(this.sessionStartWallclock) * 31, 31, this.lastAliveWallclock), 31, this.recoveredAtWallclock), 31, this.aliveObservedMs), 31, this.unobservedMs), 31, this.downtimeMs), this.endedReason, 31), 31, this.heartbeatIntervalMs), 31, this.isClockAnomaly), this.lastStateBeforeGap, 31), 31, this.isDozeAtRecovery), 31, this.isPowerSaveAtRecovery), 31, this.batteryOptExemptAtRecovery);
    }

    public final boolean isClockAnomaly() {
        return this.isClockAnomaly;
    }

    public final boolean isDozeAtRecovery() {
        return this.isDozeAtRecovery;
    }

    public final boolean isPowerSaveAtRecovery() {
        return this.isPowerSaveAtRecovery;
    }

    public String toString() {
        long j = this.sessionStartWallclock;
        long j2 = this.lastAliveWallclock;
        long j3 = this.recoveredAtWallclock;
        long j4 = this.aliveObservedMs;
        long j5 = this.unobservedMs;
        long j6 = this.downtimeMs;
        String str = this.endedReason;
        long j7 = this.heartbeatIntervalMs;
        boolean z = this.isClockAnomaly;
        String str2 = this.lastStateBeforeGap;
        boolean z2 = this.isDozeAtRecovery;
        boolean z3 = this.isPowerSaveAtRecovery;
        boolean z4 = this.batteryOptExemptAtRecovery;
        String str3 = this.emittedVia;
        StringBuilder m20984p = xp5.m20984p(j, "LivenessSessionRecord(sessionStartWallclock=", ", lastAliveWallclock=");
        m20984p.append(j2);
        AbstractC2387g.m11477C(m20984p, ", recoveredAtWallclock=", j3, ", aliveObservedMs=");
        m20984p.append(j4);
        AbstractC2387g.m11477C(m20984p, ", unobservedMs=", j5, ", downtimeMs=");
        m20984p.append(j6);
        m20984p.append(", endedReason=");
        m20984p.append(str);
        AbstractC2387g.m11477C(m20984p, ", heartbeatIntervalMs=", j7, ", isClockAnomaly=");
        m20984p.append(z);
        m20984p.append(", lastStateBeforeGap=");
        m20984p.append(str2);
        m20984p.append(", isDozeAtRecovery=");
        db0.m9148B(m20984p, z2, ", isPowerSaveAtRecovery=", z3, ", batteryOptExemptAtRecovery=");
        m20984p.append(z4);
        m20984p.append(", emittedVia=");
        m20984p.append(str3);
        m20984p.append(")");
        return m20984p.toString();
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/LivenessSessionRecord$Companion;", "", "<init>", "()V", "EMITTED_VIA_FRESH", "", "EMITTED_VIA_REPLAYED", "STATE_BOUND", "STATE_UNBOUND", "STATE_UNKNOWN", "CLOCK_ANOMALY_TOLERANCE_MS", "", "reconstruct", "Lcom/wispr/flowapp/sentry/LivenessSessionRecord;", "sessionStart", "lastAlive", "now", "deathWallclock", "endedReason", "heartbeatIntervalMs", "sessionStartElapsed", "lastAliveElapsed", "(JJJLjava/lang/Long;Ljava/lang/String;JJJ)Lcom/wispr/flowapp/sentry/LivenessSessionRecord;", "isClockAnomaly", "", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isClockAnomaly(long sessionStart, long lastAlive, long sessionStartElapsed, long lastAliveElapsed) {
            return sessionStartElapsed > 0 && lastAliveElapsed >= sessionStartElapsed && Math.abs((lastAlive - sessionStart) - (lastAliveElapsed - sessionStartElapsed)) > 2000;
        }

        public final LivenessSessionRecord reconstruct(long sessionStart, long lastAlive, long now, Long deathWallclock, String endedReason, long heartbeatIntervalMs, long sessionStartElapsed, long lastAliveElapsed) {
            String str;
            long j;
            long j2;
            long j3;
            long j4;
            Companion companion;
            endedReason.getClass();
            Long l = null;
            if (sessionStart <= 0 || lastAlive < sessionStart || now < lastAlive) {
                return null;
            }
            if (deathWallclock != null) {
                long longValue = deathWallclock.longValue();
                if (lastAlive <= longValue && longValue <= now) {
                    l = deathWallclock;
                }
            }
            long j5 = lastAlive - sessionStart;
            long longValue2 = (l != null ? l.longValue() : now) - lastAlive;
            long longValue3 = l != null ? now - l.longValue() : 0L;
            if (l != null) {
                str = endedReason;
                companion = this;
                j = sessionStart;
                j2 = lastAlive;
                j3 = sessionStartElapsed;
                j4 = lastAliveElapsed;
            } else {
                str = "unknown";
                j = sessionStart;
                j2 = lastAlive;
                j3 = sessionStartElapsed;
                j4 = lastAliveElapsed;
                companion = this;
            }
            return new LivenessSessionRecord(sessionStart, lastAlive, now, j5, longValue2, longValue3, str, heartbeatIntervalMs, companion.isClockAnomaly(j, j2, j3, j4), null, false, false, false, null, 15872, null);
        }

        private Companion() {
        }
    }

    public LivenessSessionRecord(long j, long j2, long j3, long j4, long j5, long j6, String str, long j7, boolean z, String str2, boolean z2, boolean z3, boolean z4, String str3) {
        xp5.m20991w(str, str2, str3);
        this.sessionStartWallclock = j;
        this.lastAliveWallclock = j2;
        this.recoveredAtWallclock = j3;
        this.aliveObservedMs = j4;
        this.unobservedMs = j5;
        this.downtimeMs = j6;
        this.endedReason = str;
        this.heartbeatIntervalMs = j7;
        this.isClockAnomaly = z;
        this.lastStateBeforeGap = str2;
        this.isDozeAtRecovery = z2;
        this.isPowerSaveAtRecovery = z3;
        this.batteryOptExemptAtRecovery = z4;
        this.emittedVia = str3;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/MicPermissionSheetTelemetry.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.wispr.util.KotlinExtensionKt;
import io.sentry.SentryLogLevel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import p000.db0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/MicPermissionSheetTelemetry;", "", "<init>", "()V", "MESSAGE", "", "buildAttributes", "", "stage", "surface", "deviceManufacturer", "androidVersion", "emit", "", "Stage", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class MicPermissionSheetTelemetry {
    public static final int $stable = 0;
    public static final MicPermissionSheetTelemetry INSTANCE = new MicPermissionSheetTelemetry();
    private static final String MESSAGE = "mic_permission_sheet";

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0002¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/MicPermissionSheetTelemetry$Stage;", "", "<init>", "()V", "VIEWED", "", "CTA_TAPPED", "DISMISSED", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Stage {
        public static final int $stable = 0;
        public static final String CTA_TAPPED = "cta_tapped";
        public static final String DISMISSED = "dismissed";
        public static final Stage INSTANCE = new Stage();
        public static final String VIEWED = "viewed";

        private Stage() {
        }
    }

    private MicPermissionSheetTelemetry() {
    }

    public final Map<String, String> buildAttributes(String stage, String surface, String deviceManufacturer, String androidVersion) {
        stage.getClass();
        surface.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        return C3248c.m14838f(new Pair("stage", stage), new Pair("surface", surface), new Pair("device_manufacturer", deviceManufacturer), new Pair("android_version", androidVersion));
    }

    public final void emit(String stage, String surface) {
        stage.getClass();
        surface.getClass();
        try {
            SentryLogLevel sentryLogLevel = SentryLogLevel.INFO;
            String str = Build.MANUFACTURER;
            str.getClass();
            SentryStandardTagsKt.emitSentryLog(sentryLogLevel, MESSAGE, buildAttributes(stage, surface, str, String.valueOf(Build.VERSION.SDK_INT)));
        } catch (Exception e) {
            db0.m9174x("mic permission sheet telemetry emit failed: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/PasteTextMetrics.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.p010ui.accessibility.InputAccessibilityService;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import p000.AbstractC2387g;
import p000.C3916yp;

@Metadata(m14735d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005JP\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\\\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJH\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ.\u0010#\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ:\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ>\u0010%\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJJ\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJH\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJT\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJT\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001e2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ@\u0010,\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050-2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00052\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002¨\u00061"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/PasteTextMetrics;", "", "<init>", "()V", "METRIC_SYNC_OUTCOME", "", "METRIC_VERIFICATION_OUTCOME", "METRIC_TRANSCRIPTION_RECEIVED", "METRIC_BRIDGE_FAILURE", "METRIC_NODE_WRITE", "KNOWN_BRIDGE_FAILURE_REASONS", "", "normalizeBridgeReason", "reason", "isInternalUser", "", CustomerIoInteractor.TRAIT_EMAIL, "emitSyncOutcome", "", "succeeded", "attempt", "", "failureReason", "Lcom/wispr/ui/accessibility/InputAccessibilityService$InsertTextFailureReason;", "insertionArm", "packageName", "deviceManufacturer", "androidVersion", DeviceDimensionProvider.KEY_APP_VERSION, "buildSyncOutcomeTags", "", "emitVerificationOutcome", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/ui/accessibility/InputAccessibilityService$VerificationOutcome;", "inconclusiveReason", "emitTranscriptionReceived", "buildTranscriptionReceivedTags", "emitBridgeFailure", "buildBridgeFailureTags", "emitNodeWrite", "decision", "reacquireOutcome", "buildNodeWriteTags", "buildVerificationOutcomeTags", "putStandardTags", "", "emitCount", "metricName", "tags", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PasteTextMetrics {
    public static final int $stable = 0;
    public static final PasteTextMetrics INSTANCE = new PasteTextMetrics();
    private static final Set<String> KNOWN_BRIDGE_FAILURE_REASONS = C3916yp.m21332P(new String[]{"TIMEOUT", "CANCELLED", "IPC_FAILED"});
    private static final String METRIC_BRIDGE_FAILURE = "android.paste_text.bridge_failure";
    private static final String METRIC_NODE_WRITE = "android.paste_text.node_write";
    private static final String METRIC_SYNC_OUTCOME = "android.paste_text.sync_outcome";
    private static final String METRIC_TRANSCRIPTION_RECEIVED = "android.paste_text.transcription_received";
    private static final String METRIC_VERIFICATION_OUTCOME = "android.paste_text.verification_outcome";

    private PasteTextMetrics() {
    }

    private final void emitCount(String metricName, Map<String, String> tags) {
        SentryStandardTagsKt.emitSentryCount(metricName, tags);
    }

    private final void putStandardTags(Map<String, String> map, String str, String str2, String str3, String str4, boolean z) {
        SentryStandardTagsKt.putStandardSentryTags(map, str, str2, str3, str4, z);
    }

    public final Map<String, String> buildBridgeFailureTags(String reason, String insertionArm, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11475A(reason, insertionArm, packageName, deviceManufacturer, androidVersion);
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        PasteTextMetrics pasteTextMetrics = INSTANCE;
        mapBuilder.put("reason", pasteTextMetrics.normalizeBridgeReason(reason));
        mapBuilder.put("insertion_arm", insertionArm);
        pasteTextMetrics.putStandardTags(mapBuilder, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildNodeWriteTags(String decision, String insertionArm, String reacquireOutcome, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11475A(decision, insertionArm, packageName, deviceManufacturer, androidVersion);
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("decision", decision);
        mapBuilder.put("insertion_arm", insertionArm);
        if (reacquireOutcome != null) {
        }
        INSTANCE.putStandardTags(mapBuilder, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildSyncOutcomeTags(boolean succeeded, int attempt, InputAccessibilityService.InsertTextFailureReason failureReason, String insertionArm, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        String str;
        AbstractC2387g.m11475A(insertionArm, packageName, deviceManufacturer, androidVersion, appVersion);
        String str2 = (succeeded && attempt == 1) ? "first_attempt_success" : succeeded ? "retry_success" : JourneyOutcome.FAILURE;
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, str2);
        mapBuilder.put("insertion_arm", insertionArm);
        if (!succeeded) {
            if (failureReason == null || (str = failureReason.name()) == null) {
                str = "UNKNOWN";
            }
            mapBuilder.put("failure_reason", str);
        }
        INSTANCE.putStandardTags(mapBuilder, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildTranscriptionReceivedTags(String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        packageName.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        INSTANCE.putStandardTags(mapBuilder, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
        return mapBuilder.m14824b();
    }

    public final Map<String, String> buildVerificationOutcomeTags(InputAccessibilityService.VerificationOutcome outcome, String inconclusiveReason, String insertionArm, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        outcome.getClass();
        insertionArm.getClass();
        packageName.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AuthSignalTelemetry.C1705a.OUTCOME, outcome.getTag());
        mapBuilder.put("insertion_arm", insertionArm);
        if (inconclusiveReason != null) {
            mapBuilder.put("inconclusive_reason", inconclusiveReason);
        }
        INSTANCE.putStandardTags(mapBuilder, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
        return mapBuilder.m14824b();
    }

    public final void emitBridgeFailure(String reason, String insertionArm, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11475A(reason, insertionArm, packageName, deviceManufacturer, androidVersion);
        appVersion.getClass();
        emitCount(METRIC_BRIDGE_FAILURE, buildBridgeFailureTags(reason, insertionArm, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitNodeWrite(String decision, String insertionArm, String reacquireOutcome, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11475A(decision, insertionArm, packageName, deviceManufacturer, androidVersion);
        appVersion.getClass();
        emitCount(METRIC_NODE_WRITE, buildNodeWriteTags(decision, insertionArm, reacquireOutcome, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitSyncOutcome(boolean succeeded, int attempt, InputAccessibilityService.InsertTextFailureReason failureReason, String insertionArm, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11475A(insertionArm, packageName, deviceManufacturer, androidVersion, appVersion);
        emitCount(METRIC_SYNC_OUTCOME, buildSyncOutcomeTags(succeeded, attempt, failureReason, insertionArm, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitTranscriptionReceived(String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        AbstractC2387g.m11504z(packageName, deviceManufacturer, androidVersion, appVersion);
        emitCount(METRIC_TRANSCRIPTION_RECEIVED, buildTranscriptionReceivedTags(packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final void emitVerificationOutcome(InputAccessibilityService.VerificationOutcome outcome, String inconclusiveReason, String insertionArm, String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        outcome.getClass();
        insertionArm.getClass();
        packageName.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        emitCount(METRIC_VERIFICATION_OUTCOME, buildVerificationOutcomeTags(outcome, inconclusiveReason, insertionArm, packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser));
    }

    public final boolean isInternalUser(String email) {
        return SentryStandardTagsKt.isInternalWisprUser(email);
    }

    public final String normalizeBridgeReason(String reason) {
        reason.getClass();
        return KNOWN_BRIDGE_FAILURE_REASONS.contains(reason) ? reason : "REMOTE_EXCEPTION";
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryIdentity.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SentryIdentity;", "", "userId", "", "userEmail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getUserEmail", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SentryIdentity {
    public static final int $stable = 0;
    private final String userEmail;
    private final String userId;

    public SentryIdentity(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.userId = str;
        this.userEmail = str2;
    }

    public static /* synthetic */ SentryIdentity copy$default(SentryIdentity sentryIdentity, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sentryIdentity.userId;
        }
        if ((i & 2) != 0) {
            str2 = sentryIdentity.userEmail;
        }
        return sentryIdentity.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    public final SentryIdentity copy(String userId, String userEmail) {
        userId.getClass();
        userEmail.getClass();
        return new SentryIdentity(userId, userEmail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentryIdentity)) {
            return false;
        }
        SentryIdentity sentryIdentity = (SentryIdentity) other;
        return Intrinsics.m14858c(this.userId, sentryIdentity.userId) && Intrinsics.m14858c(this.userEmail, sentryIdentity.userEmail);
    }

    public final String getUserEmail() {
        return this.userEmail;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.userEmail.hashCode() + (this.userId.hashCode() * 31);
    }

    public String toString() {
        return db0.m9161k("SentryIdentity(userId=", this.userId, ", userEmail=", this.userEmail, ")");
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryIdentityHolder.java =====
package com.wispr.flowapp.sentry;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SentryIdentityHolder;", "", "<init>", "()V", "UNKNOWN", "", "identity", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/flowapp/sentry/SentryIdentity;", "kotlin.jvm.PlatformType", "update", "", "userId", "userEmail", "current", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SentryIdentityHolder {
    public static final int $stable = 0;
    private static final String UNKNOWN = "unknown";
    public static final SentryIdentityHolder INSTANCE = new SentryIdentityHolder();
    private static final AtomicReference<SentryIdentity> identity = new AtomicReference<>(new SentryIdentity("unknown", "unknown"));

    private SentryIdentityHolder() {
    }

    public final SentryIdentity current() {
        SentryIdentity sentryIdentity = identity.get();
        sentryIdentity.getClass();
        return sentryIdentity;
    }

    public final void update(String userId, String userEmail) {
        AtomicReference<SentryIdentity> atomicReference = identity;
        if (userId == null) {
            userId = "unknown";
        }
        if (userEmail == null) {
            userEmail = "unknown";
        }
        atomicReference.set(new SentryIdentity(userId, userEmail));
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryIdentityHolderKt.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, m14736d2 = {"processSessionInfo", "Lcom/wispr/flowapp/sentry/SessionInfo;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SentryIdentityHolderKt {
    public static final SessionInfo processSessionInfo() {
        SentryIdentity current = SentryIdentityHolder.INSTANCE.current();
        return new SessionInfo(null, current.getUserId(), "2.8.7", SentryStandardTagsKt.isInternalWisprUser(current.getUserEmail()));
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryStandardTagsKt.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.analytics.CustomerIoInteractor;
import io.sentry.AbstractC3159y3;
import io.sentry.C2599a4;
import io.sentry.C2810b4;
import io.sentry.SentryLogLevel;
import io.sentry.logger.C2957g;
import io.sentry.metrics.C2971f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.C3328d;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\f\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u000e\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\f\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\f\u0010\u0012\u001a+\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0014H\u0000¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\u00020\"2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0014H\u0002¢\u0006\u0004\b#\u0010$\u001a#\u0010&\u001a\u00020%2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0014H\u0002¢\u0006\u0004\b&\u0010'¨\u0006("}, m14736d2 = {"", CustomerIoInteractor.TRAIT_EMAIL, "", "isInternalWisprUser", "(Ljava/lang/String;)Z", "", "packageName", "deviceManufacturer", "androidVersion", DeviceDimensionProvider.KEY_APP_VERSION, "isInternalUser", "", "putStandardSentryTags", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "putSharedIdentityTags", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/wispr/flowapp/sentry/SentryTagContext;", "context", "(Ljava/util/Map;Lcom/wispr/flowapp/sentry/SentryTagContext;)V", "metricName", "", "tags", "emitSentryCount", "(Ljava/lang/String;Ljava/util/Map;)V", "", "value", "emitSentryDistribution", "(Ljava/lang/String;DLjava/util/Map;)V", "Lio/sentry/SentryLogLevel;", "level", "message", "attrs", "emitSentryLog", "(Lio/sentry/SentryLogLevel;Ljava/lang/String;Ljava/util/Map;)V", "Lio/sentry/metrics/f;", "metricsParams", "(Ljava/util/Map;)Lio/sentry/metrics/f;", "Lio/sentry/b4;", "sentryAttributes", "(Ljava/util/Map;)Lio/sentry/b4;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SentryStandardTagsKt {
    public static final void emitSentryCount(String str, Map<String, String> map) {
        str.getClass();
        map.getClass();
        AbstractC3159y3.m13844e().mo13521q().mo13631d(str, metricsParams(map));
    }

    public static final void emitSentryDistribution(String str, double d, Map<String, String> map) {
        str.getClass();
        map.getClass();
        AbstractC3159y3.m13844e().mo13521q().mo13632f(str, Double.valueOf(d), metricsParams(map));
    }

    public static final void emitSentryLog(SentryLogLevel sentryLogLevel, String str, Map<String, String> map) {
        sentryLogLevel.getClass();
        str.getClass();
        map.getClass();
        AbstractC3159y3.m13850k().mo13625e(sentryLogLevel, C2957g.m13635a(sentryAttributes(map)), str, new Object[0]);
    }

    public static final boolean isInternalWisprUser(String str) {
        return (str == null || str.length() == 0 || (!C3328d.m15206m(str, "@wispr.ai", false) && !C3328d.m15206m(str, "@wisprslam.com", false) && !C3328d.m15206m(str, "@wisprjam.com", false))) ? false : true;
    }

    private static final C2971f metricsParams(Map<String, String> map) {
        C2810b4 sentryAttributes = sentryAttributes(map);
        C2971f c2971f = new C2971f();
        c2971f.f24163a = sentryAttributes;
        return c2971f;
    }

    public static final void putSharedIdentityTags(Map<String, String> map, String str, String str2, String str3, boolean z) {
        map.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.put("device_manufacturer", str);
        map.put("android_version", str2);
        map.put("app_version", str3);
        map.put("is_internal_user", String.valueOf(z));
    }

    public static final void putStandardSentryTags(Map<String, String> map, SentryTagContext sentryTagContext) {
        map.getClass();
        sentryTagContext.getClass();
        putStandardSentryTags(map, sentryTagContext.getPackageName(), sentryTagContext.getDeviceManufacturer(), sentryTagContext.getAndroidVersion(), sentryTagContext.getAppVersion(), sentryTagContext.isInternalUser());
    }

    private static final C2810b4 sentryAttributes(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(C2599a4.m13031a(entry.getKey(), entry.getValue()));
        }
        C2599a4[] c2599a4Arr = (C2599a4[]) arrayList.toArray(new C2599a4[0]);
        return C2810b4.m13306a((C2599a4[]) Arrays.copyOf(c2599a4Arr, c2599a4Arr.length));
    }

    public static final void putStandardSentryTags(Map<String, String> map, String str, String str2, String str3, String str4, boolean z) {
        map.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        map.put("package_name", str);
        putSharedIdentityTags(map, str2, str3, str4, z);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryTagContext.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SentryTagContext;", "", "packageName", "", "deviceManufacturer", "androidVersion", DeviceDimensionProvider.KEY_APP_VERSION, "isInternalUser", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getPackageName", "()Ljava/lang/String;", "getDeviceManufacturer", "getAndroidVersion", "getAppVersion", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SentryTagContext {
    public static final int $stable = 0;
    private final String androidVersion;
    private final String appVersion;
    private final String deviceManufacturer;
    private final boolean isInternalUser;
    private final String packageName;

    public SentryTagContext(String str, String str2, String str3, String str4, boolean z) {
        AbstractC2387g.m11504z(str, str2, str3, str4);
        this.packageName = str;
        this.deviceManufacturer = str2;
        this.androidVersion = str3;
        this.appVersion = str4;
        this.isInternalUser = z;
    }

    public static /* synthetic */ SentryTagContext copy$default(SentryTagContext sentryTagContext, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sentryTagContext.packageName;
        }
        if ((i & 2) != 0) {
            str2 = sentryTagContext.deviceManufacturer;
        }
        if ((i & 4) != 0) {
            str3 = sentryTagContext.androidVersion;
        }
        if ((i & 8) != 0) {
            str4 = sentryTagContext.appVersion;
        }
        if ((i & 16) != 0) {
            z = sentryTagContext.isInternalUser;
        }
        boolean z2 = z;
        String str5 = str3;
        return sentryTagContext.copy(str, str2, str5, str4, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAndroidVersion() {
        return this.androidVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsInternalUser() {
        return this.isInternalUser;
    }

    public final SentryTagContext copy(String packageName, String deviceManufacturer, String androidVersion, String appVersion, boolean isInternalUser) {
        packageName.getClass();
        deviceManufacturer.getClass();
        androidVersion.getClass();
        appVersion.getClass();
        return new SentryTagContext(packageName, deviceManufacturer, androidVersion, appVersion, isInternalUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SentryTagContext)) {
            return false;
        }
        SentryTagContext sentryTagContext = (SentryTagContext) other;
        return Intrinsics.m14858c(this.packageName, sentryTagContext.packageName) && Intrinsics.m14858c(this.deviceManufacturer, sentryTagContext.deviceManufacturer) && Intrinsics.m14858c(this.androidVersion, sentryTagContext.androidVersion) && Intrinsics.m14858c(this.appVersion, sentryTagContext.appVersion) && this.isInternalUser == sentryTagContext.isInternalUser;
    }

    public final String getAndroidVersion() {
        return this.androidVersion;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isInternalUser) + xp5.m20974f(xp5.m20974f(xp5.m20974f(this.packageName.hashCode() * 31, this.deviceManufacturer, 31), this.androidVersion, 31), this.appVersion, 31);
    }

    public final boolean isInternalUser() {
        return this.isInternalUser;
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.deviceManufacturer;
        String str3 = this.androidVersion;
        String str4 = this.appVersion;
        boolean z = this.isInternalUser;
        StringBuilder m11491m = AbstractC2387g.m11491m("SentryTagContext(packageName=", str, ", deviceManufacturer=", str2, ", androidVersion=");
        xp5.m20992x(m11491m, str3, ", appVersion=", str4, ", isInternalUser=");
        return AbstractC2387g.m11489k(m11491m, z, ")");
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryTransactionManager$finishTransaction$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.SentryTransactionManager", m19201f = "SentryTransactionManager.kt", m19202l = {144}, m19203m = "finishTransaction", m19204v = 2)
/* loaded from: classes2.dex */
public final class SentryTransactionManager$finishTransaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SentryTransactionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SentryTransactionManager$finishTransaction$1(SentryTransactionManager sentryTransactionManager, nv0<? super SentryTransactionManager$finishTransaction$1> nv0Var) {
        super(nv0Var);
        this.this$0 = sentryTransactionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.finishTransaction(null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryTransactionManager$startTransaction$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.SentryTransactionManager", m19201f = "SentryTransactionManager.kt", m19202l = {144}, m19203m = "startTransaction", m19204v = 2)
/* loaded from: classes2.dex */
public final class SentryTransactionManager$startTransaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SentryTransactionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SentryTransactionManager$startTransaction$1(SentryTransactionManager sentryTransactionManager, nv0<? super SentryTransactionManager$startTransaction$1> nv0Var) {
        super(nv0Var);
        this.this$0 = sentryTransactionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.startTransaction(null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryTransactionManager$transaction$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.SentryTransactionManager", m19201f = "SentryTransactionManager.kt", m19202l = {144}, m19203m = "transaction", m19204v = 2)
/* loaded from: classes2.dex */
public final class SentryTransactionManager$transaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SentryTransactionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SentryTransactionManager$transaction$1(SentryTransactionManager sentryTransactionManager, nv0<? super SentryTransactionManager$transaction$1> nv0Var) {
        super(nv0Var);
        this.this$0 = sentryTransactionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.transaction(null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryTransactionManager.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.sentry.AbstractC3159y3;
import io.sentry.C2816c;
import io.sentry.C2942k6;
import io.sentry.C2979n6;
import io.sentry.C2987o6;
import io.sentry.C3002p6;
import io.sentry.InterfaceC2866f1;
import io.sentry.InterfaceC2885h1;
import io.sentry.ScopeBindingMode;
import io.sentry.SpanStatus;
import io.sentry.config.AbstractC2843a;
import io.sentry.protocol.C3038u;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C3328d;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import p000.c85;
import p000.nv0;
import p000.ra0;
import p000.y63;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJJ\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SentryTransactionManager;", "", "", "deviceManufacturer", "<init>", "(Ljava/lang/String;)V", "Lcom/wispr/flowapp/sentry/SessionInfo;", "sessionInfo", "", "standardAttributes", "(Lcom/wispr/flowapp/sentry/SessionInfo;)Ljava/util/Map;", "name", "operation", "attributes", "traceId", "Lcom/wispr/flowapp/sentry/TransactionHandle;", "startTransaction", "(Ljava/lang/String;Ljava/lang/String;Lcom/wispr/flowapp/sentry/SessionInfo;Ljava/util/Map;Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lio/sentry/f1;", "parent", "description", "startChildSpan", "(Lio/sentry/f1;Ljava/lang/String;Ljava/lang/String;)Lio/sentry/f1;", DiagnosticsEntry.ID_KEY, "Lio/sentry/h1;", "transaction", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lio/sentry/SpanStatus;", "status", "", "finishTransaction", "(Ljava/lang/String;Lio/sentry/SpanStatus;Lnv0;)Ljava/lang/Object;", "finishTransactionNow", "(Ljava/lang/String;Lio/sentry/SpanStatus;)V", "Ljava/lang/String;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/ConcurrentHashMap;", "activeTransactions", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SentryTransactionManager {
    private final ConcurrentHashMap<String, InterfaceC2885h1> activeTransactions;
    private final String deviceManufacturer;
    private final Mutex mutex;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final y63 instance$delegate = C3243a.m14746b(new c85(19));

    public SentryTransactionManager(String str) {
        str.getClass();
        this.deviceManufacturer = str;
        this.mutex = new MutexImpl();
        this.activeTransactions = new ConcurrentHashMap<>();
    }

    public static /* synthetic */ Object finishTransaction$default(SentryTransactionManager sentryTransactionManager, String str, SpanStatus spanStatus, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            spanStatus = SpanStatus.OK;
        }
        return sentryTransactionManager.finishTransaction(str, spanStatus, nv0Var);
    }

    public static /* synthetic */ void finishTransactionNow$default(SentryTransactionManager sentryTransactionManager, String str, SpanStatus spanStatus, int i, Object obj) {
        if ((i & 2) != 0) {
            spanStatus = SpanStatus.OK;
        }
        sentryTransactionManager.finishTransactionNow(str, spanStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final SentryTransactionManager instance_delegate$lambda$0() {
        return new SentryTransactionManager(null, 1, 0 == true ? 1 : 0);
    }

    private final Map<String, Object> standardAttributes(SessionInfo sessionInfo) {
        String sessionId = sessionInfo.getSessionId();
        if (sessionId == null) {
            sessionId = "unknown";
        }
        Pair pair = new Pair("flow.session_id", sessionId);
        String anonymizedUserId = sessionInfo.getAnonymizedUserId();
        return C3248c.m14838f(pair, new Pair("flow.user_id", anonymizedUserId != null ? anonymizedUserId : "unknown"), new Pair("flow.process", "accessibility_service"), new Pair("flow.app_version", sessionInfo.getAppVersion()), new Pair("flow.device_manufacturer", this.deviceManufacturer), new Pair("flow.platform", "android"));
    }

    public static /* synthetic */ InterfaceC2866f1 startChildSpan$default(SentryTransactionManager sentryTransactionManager, InterfaceC2866f1 interfaceC2866f1, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return sentryTransactionManager.startChildSpan(interfaceC2866f1, str, str2);
    }

    public static /* synthetic */ Object startTransaction$default(SentryTransactionManager sentryTransactionManager, String str, String str2, SessionInfo sessionInfo, Map map, String str3, nv0 nv0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            map = C3248c.m14835c();
        }
        Map map2 = map;
        if ((i & 16) != 0) {
            str3 = null;
        }
        return sentryTransactionManager.startTransaction(str, str2, sessionInfo, map2, str3, nv0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object finishTransaction(String str, SpanStatus spanStatus, nv0<? super Unit> nv0Var) {
        SentryTransactionManager$finishTransaction$1 sentryTransactionManager$finishTransaction$1;
        int i;
        Mutex mutex;
        try {
            if (nv0Var instanceof SentryTransactionManager$finishTransaction$1) {
                sentryTransactionManager$finishTransaction$1 = (SentryTransactionManager$finishTransaction$1) nv0Var;
                int i2 = sentryTransactionManager$finishTransaction$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sentryTransactionManager$finishTransaction$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = sentryTransactionManager$finishTransaction$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sentryTransactionManager$finishTransaction$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.mutex;
                        sentryTransactionManager$finishTransaction$1.L$0 = str;
                        sentryTransactionManager$finishTransaction$1.L$1 = spanStatus;
                        sentryTransactionManager$finishTransaction$1.L$2 = mutex;
                        sentryTransactionManager$finishTransaction$1.label = 1;
                        if (mutex.mo15604g(sentryTransactionManager$finishTransaction$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Mutex mutex2 = (Mutex) sentryTransactionManager$finishTransaction$1.L$2;
                        spanStatus = (SpanStatus) sentryTransactionManager$finishTransaction$1.L$1;
                        String str2 = (String) sentryTransactionManager$finishTransaction$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex2;
                        str = str2;
                    }
                    finishTransactionNow(str, spanStatus);
                    return Unit.f27308a;
                }
            }
            finishTransactionNow(str, spanStatus);
            return Unit.f27308a;
        } finally {
            mutex.mo15605p(null);
        }
        sentryTransactionManager$finishTransaction$1 = new SentryTransactionManager$finishTransaction$1(this, nv0Var);
        Object obj2 = sentryTransactionManager$finishTransaction$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sentryTransactionManager$finishTransaction$1.label;
        if (i != 0) {
        }
    }

    public final void finishTransactionNow(String id, SpanStatus status) {
        id.getClass();
        status.getClass();
        InterfaceC2885h1 remove = this.activeTransactions.remove(id);
        if (remove != null) {
            remove.mo13475o(status);
        }
    }

    public final InterfaceC2866f1 startChildSpan(InterfaceC2866f1 parent, String operation, String description) {
        parent.getClass();
        operation.getClass();
        description.getClass();
        return parent.mo13485y(operation, description);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:11:0x0065, B:13:0x0072, B:14:0x00a8, B:15:0x00c8, B:17:0x00ce, B:19:0x00e2, B:24:0x00a3), top: B:10:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ce A[Catch: all -> 0x00a1, LOOP:0: B:15:0x00c8->B:17:0x00ce, LOOP_END, TryCatch #0 {all -> 0x00a1, blocks: (B:11:0x0065, B:13:0x0072, B:14:0x00a8, B:15:0x00c8, B:17:0x00ce, B:19:0x00e2, B:24:0x00a3), top: B:10:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:11:0x0065, B:13:0x0072, B:14:0x00a8, B:15:0x00c8, B:17:0x00ce, B:19:0x00e2, B:24:0x00a3), top: B:10:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startTransaction(String str, String str2, SessionInfo sessionInfo, Map<String, ? extends Object> map, String str3, nv0<? super TransactionHandle> nv0Var) {
        SentryTransactionManager$startTransaction$1 sentryTransactionManager$startTransaction$1;
        int i;
        Mutex mutex;
        C2987o6 c2987o6;
        try {
            if (nv0Var instanceof SentryTransactionManager$startTransaction$1) {
                sentryTransactionManager$startTransaction$1 = (SentryTransactionManager$startTransaction$1) nv0Var;
                int i2 = sentryTransactionManager$startTransaction$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sentryTransactionManager$startTransaction$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = sentryTransactionManager$startTransaction$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sentryTransactionManager$startTransaction$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.mutex;
                        sentryTransactionManager$startTransaction$1.L$0 = str;
                        sentryTransactionManager$startTransaction$1.L$1 = str2;
                        sentryTransactionManager$startTransaction$1.L$2 = sessionInfo;
                        sentryTransactionManager$startTransaction$1.L$3 = map;
                        sentryTransactionManager$startTransaction$1.L$4 = str3;
                        sentryTransactionManager$startTransaction$1.L$5 = mutex;
                        sentryTransactionManager$startTransaction$1.label = 1;
                        if (mutex.mo15604g(sentryTransactionManager$startTransaction$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Mutex mutex2 = (Mutex) sentryTransactionManager$startTransaction$1.L$5;
                        str3 = (String) sentryTransactionManager$startTransaction$1.L$4;
                        map = (Map) sentryTransactionManager$startTransaction$1.L$3;
                        sessionInfo = (SessionInfo) sentryTransactionManager$startTransaction$1.L$2;
                        str2 = (String) sentryTransactionManager$startTransaction$1.L$1;
                        String str4 = (String) sentryTransactionManager$startTransaction$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex2;
                        str = str4;
                    }
                    String uuid = UUID.randomUUID().toString();
                    uuid.getClass();
                    if (str3 == null) {
                        String lowerCase = C3328d.m15211r(str3, "-", "").toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        c2987o6 = new C2987o6(new C3038u(lowerCase), new C2942k6(), (C2979n6) null, (C2816c) null);
                        AbstractC2843a.m13390P(str, "name is required");
                        c2987o6.f24217T = str;
                        AbstractC2843a.m13390P(str2, "operation is required");
                        c2987o6.f24017w = str2;
                    } else {
                        c2987o6 = new C2987o6(str, str2);
                    }
                    C3002p6 c3002p6 = new C3002p6();
                    c3002p6.f31920d = ScopeBindingMode.ON;
                    InterfaceC2885h1 m13854o = AbstractC3159y3.m13854o(c2987o6, c3002p6);
                    m13854o.getClass();
                    for (Map.Entry entry : C3248c.m14842j(standardAttributes(sessionInfo), map).entrySet()) {
                        m13854o.mo13478r(entry.getValue(), (String) entry.getKey());
                    }
                    this.activeTransactions.put(uuid, m13854o);
                    TransactionHandle transactionHandle = new TransactionHandle(uuid, m13854o);
                    mutex.mo15605p(null);
                    return transactionHandle;
                }
            }
            String uuid2 = UUID.randomUUID().toString();
            uuid2.getClass();
            if (str3 == null) {
            }
            C3002p6 c3002p62 = new C3002p6();
            c3002p62.f31920d = ScopeBindingMode.ON;
            InterfaceC2885h1 m13854o2 = AbstractC3159y3.m13854o(c2987o6, c3002p62);
            m13854o2.getClass();
            while (r7.hasNext()) {
            }
            this.activeTransactions.put(uuid2, m13854o2);
            TransactionHandle transactionHandle2 = new TransactionHandle(uuid2, m13854o2);
            mutex.mo15605p(null);
            return transactionHandle2;
        } catch (Throwable th) {
            mutex.mo15605p(null);
            throw th;
        }
        sentryTransactionManager$startTransaction$1 = new SentryTransactionManager$startTransaction$1(this, nv0Var);
        Object obj2 = sentryTransactionManager$startTransaction$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sentryTransactionManager$startTransaction$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transaction(String str, nv0<? super InterfaceC2885h1> nv0Var) {
        SentryTransactionManager$transaction$1 sentryTransactionManager$transaction$1;
        int i;
        Mutex mutex;
        try {
            if (nv0Var instanceof SentryTransactionManager$transaction$1) {
                sentryTransactionManager$transaction$1 = (SentryTransactionManager$transaction$1) nv0Var;
                int i2 = sentryTransactionManager$transaction$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    sentryTransactionManager$transaction$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = sentryTransactionManager$transaction$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = sentryTransactionManager$transaction$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        mutex = this.mutex;
                        sentryTransactionManager$transaction$1.L$0 = str;
                        sentryTransactionManager$transaction$1.L$1 = mutex;
                        sentryTransactionManager$transaction$1.label = 1;
                        if (mutex.mo15604g(sentryTransactionManager$transaction$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Mutex mutex2 = (Mutex) sentryTransactionManager$transaction$1.L$1;
                        String str2 = (String) sentryTransactionManager$transaction$1.L$0;
                        AbstractC3244b.m14748b(obj);
                        mutex = mutex2;
                        str = str2;
                    }
                    return this.activeTransactions.get(str);
                }
            }
            return this.activeTransactions.get(str);
        } finally {
            mutex.mo15605p(null);
        }
        sentryTransactionManager$transaction$1 = new SentryTransactionManager$transaction$1(this, nv0Var);
        Object obj2 = sentryTransactionManager$transaction$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = sentryTransactionManager$transaction$1.label;
        if (i != 0) {
        }
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SentryTransactionManager$Companion;", "", "<init>", "()V", "Lcom/wispr/flowapp/sentry/SentryTransactionManager;", "instance$delegate", "Ly63;", "getInstance", "()Lcom/wispr/flowapp/sentry/SentryTransactionManager;", "instance", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SentryTransactionManager getInstance() {
            return (SentryTransactionManager) SentryTransactionManager.instance$delegate.getF27288d();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SentryTransactionManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ SentryTransactionManager(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
        if ((i & 1) != 0) {
            str = Build.MANUFACTURER;
            str.getClass();
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryUserManager$start$1.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.auth.UserMetadata;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;
import p000.InterfaceC3808vu;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.sentry.SentryUserManager$start$1", m19201f = "SentryUserManager.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_SINHALA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class SentryUserManager$start$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ SentryUserManager this$0;

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m14736d2 = {"Lvu;", "authStatus", "Lcom/wispr/auth/UserMetadata;", "metadata", "Lkotlin/Pair;", "<anonymous>", "(Lvu;Lcom/wispr/auth/UserMetadata;)Lkotlin/Pair;"}, m14737k = 3, m14738mv = {2, 4, 0})
    @sz0(m19200c = "com.wispr.flowapp.sentry.SentryUserManager$start$1$1", m19201f = "SentryUserManager.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.flowapp.sentry.SentryUserManager$start$1$1 */
    public static final class C18551 extends SuspendLambda implements u52 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C18551(nv0<? super C18551> nv0Var) {
            super(3, nv0Var);
        }

        @Override // p000.u52
        public final Object invoke(InterfaceC3808vu interfaceC3808vu, UserMetadata userMetadata, nv0<? super Pair<? extends InterfaceC3808vu, UserMetadata>> nv0Var) {
            C18551 c18551 = new C18551(nv0Var);
            c18551.L$0 = interfaceC3808vu;
            c18551.L$1 = userMetadata;
            return c18551.invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) this.L$0;
            UserMetadata userMetadata = (UserMetadata) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            if (this.label == 0) {
                AbstractC3244b.m14748b(obj);
                return new Pair(interfaceC3808vu, userMetadata);
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SentryUserManager$start$1(SentryUserManager sentryUserManager, nv0<? super SentryUserManager$start$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = sentryUserManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SentryUserManager$start$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SentryUserManager$start$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticatorRepository authenticatorRepository;
        AuthenticatorRepository authenticatorRepository2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            authenticatorRepository = this.this$0.authenticatorRepository;
            StateFlow<InterfaceC3808vu> m5132g0 = authenticatorRepository.m5132g0();
            authenticatorRepository2 = this.this$0.authenticatorRepository;
            FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(m5132g0, authenticatorRepository2.m5145t0(), new C18551(null));
            final SentryUserManager sentryUserManager = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wispr.flowapp.sentry.SentryUserManager$start$1.2
                public final Object emit(Pair<? extends InterfaceC3808vu, UserMetadata> pair, nv0<? super Unit> nv0Var) {
                    AuthenticatorRepository authenticatorRepository3;
                    InterfaceC3808vu interfaceC3808vu = (InterfaceC3808vu) pair.f27293d;
                    UserMetadata userMetadata = (UserMetadata) pair.f27294e;
                    if (!(interfaceC3808vu instanceof InterfaceC3808vu.a) || userMetadata == null) {
                        SentryUserManager.this.clearUser();
                    } else {
                        SentryUserManager sentryUserManager2 = SentryUserManager.this;
                        authenticatorRepository3 = sentryUserManager2.authenticatorRepository;
                        sentryUserManager2.setUser(authenticatorRepository3.m5142q0());
                    }
                    return Unit.f27308a;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, nv0 nv0Var) {
                    return emit((Pair<? extends InterfaceC3808vu, UserMetadata>) obj2, (nv0<? super Unit>) nv0Var);
                }
            };
            this.label = 1;
            if (m15480w.collect(flowCollector, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryUserManager.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.AuthenticatorRepository;
import com.wispr.util.FlowLoggerKt;
import io.sentry.AbstractC3159y3;
import io.sentry.protocol.C3018f0;
import kotlin.Metadata;
import kotlin.coroutines.AbstractC3253e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0002\b\u0006¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\u0002\b\u0015Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SentryUserManager;", "", "authenticatorRepository", "Lcom/wispr/auth/AuthenticatorRepository;", "<init>", "(Lcom/wispr/auth/AuthenticatorRepository;)V", "Ljavax/inject/Inject;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "initialized", "", "isUserSet", "cachedUserId", "", "start", "", "setUser", "userId", "clearUser", "Companion", "app", "Ljavax/inject/Singleton;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SentryUserManager {
    private static final String TAG = "SentryUserManager";
    private final AuthenticatorRepository authenticatorRepository;
    private String cachedUserId;
    private volatile boolean initialized;
    private boolean isUserSet;
    private final CoroutineScope scope;
    public static final int $stable = 8;

    public SentryUserManager(AuthenticatorRepository authenticatorRepository) {
        authenticatorRepository.getClass();
        this.authenticatorRepository = authenticatorRepository;
        Job m15376b = SupervisorKt.m15376b();
        DefaultScheduler defaultScheduler = Dispatchers.f28594a;
        this.scope = CoroutineScopeKt.m15287a(AbstractC3253e.m14854c((JobSupport) m15376b, MainDispatcherLoader.f29212a.f28677w));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearUser() {
        if (this.isUserSet) {
            this.cachedUserId = null;
            this.isUserSet = false;
            AbstractC3159y3.m13853n(null);
            FlowLoggerKt.logd(TAG, "Sentry user cleared");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUser(String userId) {
        if (Intrinsics.m14858c(userId, this.cachedUserId)) {
            return;
        }
        this.cachedUserId = userId;
        this.isUserSet = true;
        C3018f0 c3018f0 = new C3018f0();
        c3018f0.f24377e = userId;
        AbstractC3159y3.m13853n(c3018f0);
        FlowLoggerKt.logd(TAG, "Sentry setUser: " + userId);
    }

    public final void start() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        BuildersKt.m15240d(this.scope, null, null, new SentryUserManager$start$1(this, null), 3);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SentryUserManager_Factory.java =====
package com.wispr.flowapp.sentry;

import com.wispr.auth.AuthenticatorRepository;
import p000.xw4;

/* loaded from: classes2.dex */
public final class SentryUserManager_Factory implements xw4 {
    private final xw4 authenticatorRepositoryProvider;

    private SentryUserManager_Factory(xw4 xw4Var) {
        this.authenticatorRepositoryProvider = xw4Var;
    }

    public static SentryUserManager_Factory create(xw4 xw4Var) {
        return new SentryUserManager_Factory(xw4Var);
    }

    public static SentryUserManager newInstance(AuthenticatorRepository authenticatorRepository) {
        return new SentryUserManager(authenticatorRepository);
    }

    @Override // p000.yw4
    public SentryUserManager get() {
        return newInstance((AuthenticatorRepository) this.authenticatorRepositoryProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SessionInfo.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import io.customer.messaginginapp.gist.data.NetworkUtilities;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/SessionInfo;", "", NetworkUtilities.SSE_SESSION_ID_PARAM, "", "anonymizedUserId", DeviceDimensionProvider.KEY_APP_VERSION, "isInternalUser", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getSessionId", "()Ljava/lang/String;", "getAnonymizedUserId", "getAppVersion", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class SessionInfo {
    public static final int $stable = 0;
    private final String anonymizedUserId;
    private final String appVersion;
    private final boolean isInternalUser;
    private final String sessionId;

    public SessionInfo(String str, String str2, String str3, boolean z) {
        str3.getClass();
        this.sessionId = str;
        this.anonymizedUserId = str2;
        this.appVersion = str3;
        this.isInternalUser = z;
    }

    public static /* synthetic */ SessionInfo copy$default(SessionInfo sessionInfo, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sessionInfo.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = sessionInfo.anonymizedUserId;
        }
        if ((i & 4) != 0) {
            str3 = sessionInfo.appVersion;
        }
        if ((i & 8) != 0) {
            z = sessionInfo.isInternalUser;
        }
        return sessionInfo.copy(str, str2, str3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAnonymizedUserId() {
        return this.anonymizedUserId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsInternalUser() {
        return this.isInternalUser;
    }

    public final SessionInfo copy(String sessionId, String anonymizedUserId, String appVersion, boolean isInternalUser) {
        appVersion.getClass();
        return new SessionInfo(sessionId, anonymizedUserId, appVersion, isInternalUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionInfo)) {
            return false;
        }
        SessionInfo sessionInfo = (SessionInfo) other;
        return Intrinsics.m14858c(this.sessionId, sessionInfo.sessionId) && Intrinsics.m14858c(this.anonymizedUserId, sessionInfo.anonymizedUserId) && Intrinsics.m14858c(this.appVersion, sessionInfo.appVersion) && this.isInternalUser == sessionInfo.isInternalUser;
    }

    public final String getAnonymizedUserId() {
        return this.anonymizedUserId;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        String str = this.sessionId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.anonymizedUserId;
        return Boolean.hashCode(this.isInternalUser) + xp5.m20974f((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31, this.appVersion, 31);
    }

    public final boolean isInternalUser() {
        return this.isInternalUser;
    }

    public String toString() {
        String str = this.sessionId;
        String str2 = this.anonymizedUserId;
        String str3 = this.appVersion;
        boolean z = this.isInternalUser;
        StringBuilder m11491m = AbstractC2387g.m11491m("SessionInfo(sessionId=", str, ", anonymizedUserId=", str2, ", appVersion=");
        m11491m.append(str3);
        m11491m.append(", isInternalUser=");
        m11491m.append(z);
        m11491m.append(")");
        return m11491m.toString();
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SpanExtensionsKt$withChildSpan$1.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.flowapp.sentry.SpanExtensionsKt", m19201f = "SpanExtensions.kt", m19202l = {26}, m19203m = "withChildSpan", m19204v = 2)
/* loaded from: classes2.dex */
public final class SpanExtensionsKt$withChildSpan$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    public SpanExtensionsKt$withChildSpan$1(nv0<? super SpanExtensionsKt$withChildSpan$1> nv0Var) {
        super(nv0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SpanExtensionsKt.withChildSpan(null, null, null, null, null, this);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/SpanExtensionsKt.java =====
package com.wispr.flowapp.sentry;

import io.sentry.InterfaceC2866f1;
import io.sentry.SpanStatus;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import p000.f35;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00052\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m14736d2 = {"T", "Lio/sentry/f1;", "", "operation", "description", "", "", "attributes", "Lkotlin/Function1;", "Lnv0;", "block", "withChildSpan", "(Lio/sentry/f1;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lnv0;)Ljava/lang/Object;", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SpanExtensionsKt {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object withChildSpan(InterfaceC2866f1 interfaceC2866f1, String str, String str2, Map<String, ? extends Object> map, Function1<? super nv0<? super T>, ? extends Object> function1, nv0<? super T> nv0Var) {
        SpanExtensionsKt$withChildSpan$1 spanExtensionsKt$withChildSpan$1;
        int i;
        try {
            if (nv0Var instanceof SpanExtensionsKt$withChildSpan$1) {
                spanExtensionsKt$withChildSpan$1 = (SpanExtensionsKt$withChildSpan$1) nv0Var;
                int i2 = spanExtensionsKt$withChildSpan$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    spanExtensionsKt$withChildSpan$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = spanExtensionsKt$withChildSpan$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = spanExtensionsKt$withChildSpan$1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        interfaceC2866f1 = interfaceC2866f1.mo13485y(str, str2);
                        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                            interfaceC2866f1.mo13478r(entry.getValue(), entry.getKey());
                        }
                        spanExtensionsKt$withChildSpan$1.L$0 = null;
                        spanExtensionsKt$withChildSpan$1.L$1 = null;
                        spanExtensionsKt$withChildSpan$1.L$2 = null;
                        spanExtensionsKt$withChildSpan$1.L$3 = null;
                        spanExtensionsKt$withChildSpan$1.L$4 = null;
                        spanExtensionsKt$withChildSpan$1.L$5 = interfaceC2866f1;
                        spanExtensionsKt$withChildSpan$1.label = 1;
                        obj = function1.invoke(spanExtensionsKt$withChildSpan$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        interfaceC2866f1 = (InterfaceC2866f1) spanExtensionsKt$withChildSpan$1.L$5;
                        AbstractC3244b.m14748b(obj);
                    }
                    interfaceC2866f1.mo13475o(SpanStatus.OK);
                    return obj;
                }
            }
            if (i != 0) {
            }
            interfaceC2866f1.mo13475o(SpanStatus.OK);
            return obj;
        } catch (Exception e) {
            String simpleName = f35.f17688a.getOrCreateKotlinClass(e.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "Unknown";
            }
            interfaceC2866f1.mo13478r(simpleName, "error.type");
            String message = e.getMessage();
            if (message == null) {
                message = "No message";
            }
            interfaceC2866f1.mo13478r(message, "error.message");
            interfaceC2866f1.mo13475o(SpanStatus.INTERNAL_ERROR);
            throw e;
        }
        spanExtensionsKt$withChildSpan$1 = new SpanExtensionsKt$withChildSpan$1(nv0Var);
        Object obj2 = spanExtensionsKt$withChildSpan$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = spanExtensionsKt$withChildSpan$1.label;
    }

    public static /* synthetic */ Object withChildSpan$default(InterfaceC2866f1 interfaceC2866f1, String str, String str2, Map map, Function1 function1, nv0 nv0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            map = C3248c.m14835c();
        }
        return withChildSpan(interfaceC2866f1, str, str3, map, function1, nv0Var);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TelemetryArms.java =====
package com.wispr.flowapp.sentry;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryArms;", "", "<init>", "()V", "journey", "", "getJourney", "()Z", "setJourney", "(Z)V", "evaluatedLoadCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "getEvaluatedLoadCount", "()Ljava/util/concurrent/atomic/AtomicInteger;", "revert", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TelemetryArms {
    public static final int $stable = 0;
    public static final TelemetryArms INSTANCE = new TelemetryArms();
    private static final AtomicInteger evaluatedLoadCount = new AtomicInteger(0);
    private static volatile boolean journey;

    private TelemetryArms() {
    }

    public final AtomicInteger getEvaluatedLoadCount() {
        return evaluatedLoadCount;
    }

    public final boolean getJourney() {
        return journey;
    }

    public final void revert() {
        journey = false;
        evaluatedLoadCount.set(0);
    }

    public final void setJourney(boolean z) {
        journey = z;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TelemetryGate.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryGate;", "", "journeyEnabled", "", "Companion", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface TelemetryGate {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryGate$Companion;", "", "<init>", "()V", "DENY_ALL", "Lcom/wispr/flowapp/sentry/TelemetryGate;", "getDENY_ALL", "()Lcom/wispr/flowapp/sentry/TelemetryGate;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final TelemetryGate DENY_ALL = new TelemetryGate() { // from class: com.wispr.flowapp.sentry.TelemetryGate$Companion$DENY_ALL$1
            @Override // com.wispr.flowapp.sentry.TelemetryGate
            public boolean journeyEnabled() {
                return false;
            }
        };

        private Companion() {
        }

        public final TelemetryGate getDENY_ALL() {
            return DENY_ALL;
        }
    }

    boolean journeyEnabled();
}

// ===== FILE: com/wispr/flowapp/sentry/TelemetryGateSnapshot.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;", "", "enabled", "", "<init>", "(Z)V", "getEnabled", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TelemetryGateSnapshot {
    public static final int $stable = 0;
    private final boolean enabled;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TelemetryGateSnapshot ENABLED = new TelemetryGateSnapshot(true);
    private static final TelemetryGateSnapshot DISABLED = new TelemetryGateSnapshot(false);

    public TelemetryGateSnapshot(boolean z) {
        this.enabled = z;
    }

    public static /* synthetic */ TelemetryGateSnapshot copy$default(TelemetryGateSnapshot telemetryGateSnapshot, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = telemetryGateSnapshot.enabled;
        }
        return telemetryGateSnapshot.copy(z);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final TelemetryGateSnapshot copy(boolean enabled) {
        return new TelemetryGateSnapshot(enabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TelemetryGateSnapshot) && this.enabled == ((TelemetryGateSnapshot) other).enabled;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enabled);
    }

    public String toString() {
        return sx2.m19185q("TelemetryGateSnapshot(enabled=", ")", this.enabled);
    }

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\r"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot$Companion;", "", "<init>", "()V", "ENABLED", "Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;", "getENABLED", "()Lcom/wispr/flowapp/sentry/TelemetryGateSnapshot;", "DISABLED", "getDISABLED", "of", "gate", "Lcom/wispr/flowapp/sentry/TelemetryGate;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TelemetryGateSnapshot getDISABLED() {
            return TelemetryGateSnapshot.DISABLED;
        }

        public final TelemetryGateSnapshot getENABLED() {
            return TelemetryGateSnapshot.ENABLED;
        }

        /* renamed from: of */
        public final TelemetryGateSnapshot m6617of(TelemetryGate gate) {
            gate.getClass();
            return new TelemetryGateSnapshot(gate.journeyEnabled());
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TelemetryStormCap.java =====
package com.wispr.flowapp.sentry;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryStormCap;", "", "windowMs", "", "capPerWindow", "", "now", "Lkotlin/Function0;", "<init>", "(JILkotlin/jvm/functions/Function0;)V", "window", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/wispr/flowapp/sentry/TelemetryStormCap$Window;", "kotlin.jvm.PlatformType", "admit", "", "Window", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TelemetryStormCap {
    public static final int $stable = 8;
    private final int capPerWindow;
    private final Function0<Long> now;
    private final AtomicReference<Window> window;
    private final long windowMs;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.flowapp.sentry.TelemetryStormCap$1 */
    public static final /* synthetic */ class C18571 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C18571 INSTANCE = new C18571();

        public C18571() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TelemetryStormCap$Window;", "", "startMs", "", "count", "", "<init>", "(JI)V", "getStartMs", "()J", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Window {
        private final int count;
        private final long startMs;

        public Window(long j, int i) {
            this.startMs = j;
            this.count = i;
        }

        public static /* synthetic */ Window copy$default(Window window, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = window.startMs;
            }
            if ((i2 & 2) != 0) {
                i = window.count;
            }
            return window.copy(j, i);
        }

        /* renamed from: component1, reason: from getter */
        public final long getStartMs() {
            return this.startMs;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final Window copy(long startMs, int count) {
            return new Window(startMs, count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Window)) {
                return false;
            }
            Window window = (Window) other;
            return this.startMs == window.startMs && this.count == window.count;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public int hashCode() {
            return Integer.hashCode(this.count) + (Long.hashCode(this.startMs) * 31);
        }

        public String toString() {
            return "Window(startMs=" + this.startMs + ", count=" + this.count + ")";
        }
    }

    public TelemetryStormCap(long j, int i, Function0<Long> function0) {
        function0.getClass();
        this.windowMs = j;
        this.capPerWindow = i;
        this.now = function0;
        this.window = new AtomicReference<>(new Window(0L, 0));
    }

    public final boolean admit() {
        Window window;
        Window window2;
        do {
            window = this.window.get();
            long longValue = ((Number) this.now.invoke()).longValue();
            window2 = (window.getCount() == 0 || longValue - window.getStartMs() >= this.windowMs) ? new Window(longValue, 1) : Window.copy$default(window, 0L, window.getCount() + 1, 1, null);
        } while (!this.window.compareAndSet(window, window2));
        return window2.getCount() <= this.capPerWindow;
    }

    public /* synthetic */ TelemetryStormCap(long j, int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, (i2 & 4) != 0 ? C18571.INSTANCE : function0);
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TemporaryErrorCardCounters.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TemporaryErrorCardCounters;", "", "<init>", "()V", "VERSION", "", "COUNTER_SERVICE_NOT_RUNNING_CTA_CLICK", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TemporaryErrorCardCounters {
    public static final int $stable = 0;
    public static final String COUNTER_SERVICE_NOT_RUNNING_CTA_CLICK = "android.error_card.service_not_running_cta_click";
    public static final TemporaryErrorCardCounters INSTANCE = new TemporaryErrorCardCounters();
    public static final String VERSION = "2026-03-21-error-card-monitoring";

    private TemporaryErrorCardCounters() {
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TemporaryInsertionCounters.java =====
package com.wispr.flowapp.sentry;

import com.wispr.p010ui.accessibility.InputAccessibilityService;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TemporaryInsertionCounters;", "", "<init>", "()V", "VERSION", "", "COUNTER_INPUT_NOT_SYSTEM_FOCUS", "COUNTER_RETRY_SUCCESS", "COUNTER_ALLOWED_ON_UNKNOWN_FOCUS", "COUNTER_BLOCKED_ON_CLEARED_FOCUS", "COUNTER_BLOCKED_ON_UNKNOWN_FOCUS", "COUNTER_COMMIT_TEXT_SILENT_FAILURE", "COUNTER_SILENT_FAILURE_RECOVERY", "COUNTER_DUPLICATE_INSERTION_PREVENTED", "counterNameForFailure", "reason", "Lcom/wispr/ui/accessibility/InputAccessibilityService$InsertTextFailureReason;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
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
    public static final TemporaryInsertionCounters INSTANCE = new TemporaryInsertionCounters();
    public static final String VERSION = "2026-02-18-second-dictation-monitoring";

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InputAccessibilityService.InsertTextFailureReason.values().length];
            try {
                iArr[InputAccessibilityService.InsertTextFailureReason.INPUT_NOT_SYSTEM_FOCUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputAccessibilityService.InsertTextFailureReason.COMMIT_TEXT_SILENT_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TemporaryInsertionCounters() {
    }

    public final String counterNameForFailure(InputAccessibilityService.InsertTextFailureReason reason) {
        reason.getClass();
        if (WhenMappings.$EnumSwitchMapping$0[reason.ordinal()] != 1) {
            return null;
        }
        return COUNTER_INPUT_NOT_SYSTEM_FOCUS;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TerminalBooking.java =====
package com.wispr.flowapp.sentry;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TerminalBooking;", "", "<init>", "(Ljava/lang/String;I)V", "BOOKED", "ALREADY_BOOKED", "NOT_OWNED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TerminalBooking {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ TerminalBooking[] $VALUES;
    public static final TerminalBooking BOOKED = new TerminalBooking("BOOKED", 0);
    public static final TerminalBooking ALREADY_BOOKED = new TerminalBooking("ALREADY_BOOKED", 1);
    public static final TerminalBooking NOT_OWNED = new TerminalBooking("NOT_OWNED", 2);

    private static final /* synthetic */ TerminalBooking[] $values() {
        return new TerminalBooking[]{BOOKED, ALREADY_BOOKED, NOT_OWNED};
    }

    static {
        TerminalBooking[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private TerminalBooking(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static TerminalBooking valueOf(String str) {
        return (TerminalBooking) Enum.valueOf(TerminalBooking.class, str);
    }

    public static TerminalBooking[] values() {
        return (TerminalBooking[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TextInsertionMetrics.java =====
package com.wispr.flowapp.sentry;

import com.wispr.flowapp.service.InsertionExperimentLatch;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.builders.MapBuilder;
import p000.C3916yp;
import p000.xp5;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J2\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00152\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TextInsertionMetrics;", "", "<init>", "()V", "METRIC_OUTCOME", "", "VARIANT_NONE", "KNOWN_VARIANTS", "", "VARIANT_OTHER", "OUTCOME_SUCCESS", "OUTCOME_CLIPBOARD_FALLBACK", "OUTCOME_BRIDGE_FAILURE", "emitOutcome", "", "outcomeClass", "experimentVariant", "deviceManufacturer", "isInternalUser", "", "buildOutcomeTags", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TextInsertionMetrics {
    public static final int $stable = 0;
    public static final TextInsertionMetrics INSTANCE = new TextInsertionMetrics();
    private static final Set<String> KNOWN_VARIANTS = C3916yp.m21332P(new String[]{"control", "none", InsertionExperimentLatch.VARIANT_KEEPALIVE_ONLY, "test", InsertionExperimentLatch.VARIANT_TEST_NULLSAFE, InsertionExperimentLatch.VARIANT_V3_ATTACK_MISS, InsertionExperimentLatch.VARIANT_V3_ATTACK_MISS_HINT_AWARE});
    private static final String METRIC_OUTCOME = "android.text_insertion.outcome";
    public static final String OUTCOME_BRIDGE_FAILURE = "bridge_failure";
    public static final String OUTCOME_CLIPBOARD_FALLBACK = "clipboard_fallback";
    public static final String OUTCOME_SUCCESS = "success";
    public static final String VARIANT_NONE = "none";
    private static final String VARIANT_OTHER = "other";

    private TextInsertionMetrics() {
    }

    public final Map<String, String> buildOutcomeTags(String outcomeClass, String experimentVariant, String deviceManufacturer, boolean isInternalUser) {
        outcomeClass.getClass();
        experimentVariant.getClass();
        deviceManufacturer.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("outcome_class", outcomeClass);
        if (!KNOWN_VARIANTS.contains(experimentVariant)) {
            experimentVariant = null;
        }
        if (experimentVariant == null) {
            experimentVariant = "other";
        }
        mapBuilder.put("experiment_variant", experimentVariant);
        mapBuilder.put("device_manufacturer", deviceManufacturer);
        mapBuilder.put("is_internal_user", String.valueOf(isInternalUser));
        return mapBuilder.m14824b();
    }

    public final void emitOutcome(String outcomeClass, String experimentVariant, String deviceManufacturer, boolean isInternalUser) {
        xp5.m20991w(outcomeClass, experimentVariant, deviceManufacturer);
        SentryStandardTagsKt.emitSentryCount(METRIC_OUTCOME, buildOutcomeTags(outcomeClass, experimentVariant, deviceManufacturer, isInternalUser));
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TlsMetrics.java =====
package com.wispr.flowapp.sentry;

import android.os.Build;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.util.KotlinExtensionKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import p000.AbstractC2387g;
import p000.db0;
import p000.r96;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJY\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TlsMetrics;", "Lr96$f;", "<init>", "()V", "", "transport", "hostClass", AuthSignalTelemetry.C1705a.OUTCOME, "issuer", "tlsVersion", "", "sampleRateBps", "", "onHandshake", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "androidSdkInt", DeviceDimensionProvider.KEY_APP_VERSION, "", "buildHandshakeTags", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Ljava/util/Map;", "METRIC_HANDSHAKE", "Ljava/lang/String;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TlsMetrics implements r96.InterfaceC3629f {
    public static final int $stable = 0;
    public static final TlsMetrics INSTANCE = new TlsMetrics();
    private static final String METRIC_HANDSHAKE = "android.tls.handshake";

    private TlsMetrics() {
    }

    public final Map<String, String> buildHandshakeTags(String transport, String hostClass, String outcome, String issuer, String tlsVersion, int sampleRateBps, int androidSdkInt, String appVersion) {
        AbstractC2387g.m11475A(transport, hostClass, outcome, issuer, tlsVersion);
        appVersion.getClass();
        return C3248c.m14838f(new Pair("transport", transport), new Pair("host_class", hostClass), new Pair(AuthSignalTelemetry.C1705a.OUTCOME, outcome), new Pair("issuer", issuer), new Pair("tls_version", tlsVersion), new Pair("sample_rate_bps", String.valueOf(sampleRateBps)), new Pair("android_version", String.valueOf(androidSdkInt)), new Pair("app_version", appVersion));
    }

    @Override // p000.r96.InterfaceC3629f
    public void onHandshake(String transport, String hostClass, String outcome, String issuer, String tlsVersion, int sampleRateBps) {
        AbstractC2387g.m11475A(transport, hostClass, outcome, issuer, tlsVersion);
        try {
            SentryStandardTagsKt.emitSentryCount(METRIC_HANDSHAKE, buildHandshakeTags(transport, hostClass, outcome, issuer, tlsVersion, sampleRateBps, Build.VERSION.SDK_INT, "2.8.7"));
        } catch (Exception e) {
            db0.m9174x("tls telemetry emit failed: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
        }
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TracingFallbackReason.java =====
package com.wispr.flowapp.sentry;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TracingFallbackReason;", "", SubscriberAttributeKt.JSON_NAME_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "HANDSHAKE_FAIL", "WEBSOCKET_ERROR", "PONG_TIMEOUT", "SERVER_ERROR", "AUTH_ERROR", "TIMEOUT", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class TracingFallbackReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ TracingFallbackReason[] $VALUES;
    private final String key;
    public static final TracingFallbackReason HANDSHAKE_FAIL = new TracingFallbackReason("HANDSHAKE_FAIL", 0, "handshake_fail");
    public static final TracingFallbackReason WEBSOCKET_ERROR = new TracingFallbackReason("WEBSOCKET_ERROR", 1, "websocket_error");
    public static final TracingFallbackReason PONG_TIMEOUT = new TracingFallbackReason("PONG_TIMEOUT", 2, "pong_timeout");
    public static final TracingFallbackReason SERVER_ERROR = new TracingFallbackReason("SERVER_ERROR", 3, "server_error");
    public static final TracingFallbackReason AUTH_ERROR = new TracingFallbackReason("AUTH_ERROR", 4, "auth_error");
    public static final TracingFallbackReason TIMEOUT = new TracingFallbackReason("TIMEOUT", 5, "timeout");

    private static final /* synthetic */ TracingFallbackReason[] $values() {
        return new TracingFallbackReason[]{HANDSHAKE_FAIL, WEBSOCKET_ERROR, PONG_TIMEOUT, SERVER_ERROR, AUTH_ERROR, TIMEOUT};
    }

    static {
        TracingFallbackReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private TracingFallbackReason(String str, int i, String str2) {
        this.key = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static TracingFallbackReason valueOf(String str) {
        return (TracingFallbackReason) Enum.valueOf(TracingFallbackReason.class, str);
    }

    public static TracingFallbackReason[] values() {
        return (TracingFallbackReason[]) $VALUES.clone();
    }

    public final String getKey() {
        return this.key;
    }
}

// ===== FILE: com/wispr/flowapp/sentry/TransactionHandle.java =====
package com.wispr.flowapp.sentry;

import io.sentry.InterfaceC2885h1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m14736d2 = {"Lcom/wispr/flowapp/sentry/TransactionHandle;", "", "", "transactionId", "Lio/sentry/h1;", "span", "<init>", "(Ljava/lang/String;Lio/sentry/h1;)V", "component1", "()Ljava/lang/String;", "component2", "()Lio/sentry/h1;", "copy", "(Ljava/lang/String;Lio/sentry/h1;)Lcom/wispr/flowapp/sentry/TransactionHandle;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTransactionId", "Lio/sentry/h1;", "getSpan", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TransactionHandle {
    public static final int $stable = 8;
    private final InterfaceC2885h1 span;
    private final String transactionId;

    public TransactionHandle(String str, InterfaceC2885h1 interfaceC2885h1) {
        str.getClass();
        interfaceC2885h1.getClass();
        this.transactionId = str;
        this.span = interfaceC2885h1;
    }

    public static /* synthetic */ TransactionHandle copy$default(TransactionHandle transactionHandle, String str, InterfaceC2885h1 interfaceC2885h1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transactionHandle.transactionId;
        }
        if ((i & 2) != 0) {
            interfaceC2885h1 = transactionHandle.span;
        }
        return transactionHandle.copy(str, interfaceC2885h1);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTransactionId() {
        return this.transactionId;
    }

    /* renamed from: component2, reason: from getter */
    public final InterfaceC2885h1 getSpan() {
        return this.span;
    }

    public final TransactionHandle copy(String transactionId, InterfaceC2885h1 span) {
        transactionId.getClass();
        span.getClass();
        return new TransactionHandle(transactionId, span);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionHandle)) {
            return false;
        }
        TransactionHandle transactionHandle = (TransactionHandle) other;
        return Intrinsics.m14858c(this.transactionId, transactionHandle.transactionId) && Intrinsics.m14858c(this.span, transactionHandle.span);
    }

    public final InterfaceC2885h1 getSpan() {
        return this.span;
    }

    public final String getTransactionId() {
        return this.transactionId;
    }

    public int hashCode() {
        return this.span.hashCode() + (this.transactionId.hashCode() * 31);
    }

    public String toString() {
        return "TransactionHandle(transactionId=" + this.transactionId + ", span=" + this.span + ")";
    }
}
