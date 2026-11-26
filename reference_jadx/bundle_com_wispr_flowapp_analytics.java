
// ===== FILE: com/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry.java =====
package com.wispr.flowapp.analytics;

import android.net.Uri;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.flowapp.sentry.AccessibilityServiceLifecycleDiagnostics;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000.db0;
import p000.u55;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004)*+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\"\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bJ\u001d\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0002\u0010\u0010J5\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J*\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0012J*\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\bJ*\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u0005J\u0019\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010'\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b(Ê\u0001\f\b.\u0012\b\b/\u0012\u0004\b\u0003\u0010\u0002¨\u0006-"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry;", "", "<init>", "()V", "updateContextForObservedPackage", "Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$LastAppContext;", "currentContext", "observedPackageName", "", "updateContextForFreshUrl", "packageName", "freshUrl", "shouldCaptureDisabledTransition", "", "previousState", "currentState", "(Ljava/lang/Boolean;Z)Z", "permissionChangeForStateTransition", "Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$PermissionChange;", "recentExitReason", "Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$RecentExitReason;", "nowMs", "", "(Ljava/lang/Boolean;ZLcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$RecentExitReason;J)Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$PermissionChange;", "disabledPermissionChange", "terminatedByForExitReason", "reason", "", "buildDisabledEventProperties", "", "lastAppContext", "detectionSource", "permissionChange", "buildPermissionChangeEventProperties", "buildUnexpectedTerminationProperties", "report", "Lcom/wispr/flowapp/sentry/AccessibilityServiceLifecycleDiagnostics$UnexpectedTermination;", "batteryOptIgnored", "scrubUrl", "raw", "scrubUrl$app", "Prefs", "LastAppContext", "PermissionChange", "RecentExitReason", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityServiceTerminationTelemetry {
    public static final int $stable = 0;
    public static final AccessibilityServiceTerminationTelemetry INSTANCE = new AccessibilityServiceTerminationTelemetry();

    @Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$PermissionChange;", "", "granted", "", "reason", "", "changedBy", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getGranted", "()Z", "getReason", "()Ljava/lang/String;", "getChangedBy", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class PermissionChange {
        public static final int $stable = 0;
        private final String changedBy;
        private final boolean granted;
        private final String reason;

        public PermissionChange(boolean z, String str, String str2) {
            str.getClass();
            str2.getClass();
            this.granted = z;
            this.reason = str;
            this.changedBy = str2;
        }

        public static /* synthetic */ PermissionChange copy$default(PermissionChange permissionChange, boolean z, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = permissionChange.granted;
            }
            if ((i & 2) != 0) {
                str = permissionChange.reason;
            }
            if ((i & 4) != 0) {
                str2 = permissionChange.changedBy;
            }
            return permissionChange.copy(z, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getGranted() {
            return this.granted;
        }

        /* renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* renamed from: component3, reason: from getter */
        public final String getChangedBy() {
            return this.changedBy;
        }

        public final PermissionChange copy(boolean granted, String reason, String changedBy) {
            reason.getClass();
            changedBy.getClass();
            return new PermissionChange(granted, reason, changedBy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermissionChange)) {
                return false;
            }
            PermissionChange permissionChange = (PermissionChange) other;
            return this.granted == permissionChange.granted && Intrinsics.m14858c(this.reason, permissionChange.reason) && Intrinsics.m14858c(this.changedBy, permissionChange.changedBy);
        }

        public final String getChangedBy() {
            return this.changedBy;
        }

        public final boolean getGranted() {
            return this.granted;
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.changedBy.hashCode() + xp5.m20974f(Boolean.hashCode(this.granted) * 31, this.reason, 31);
        }

        public String toString() {
            boolean z = this.granted;
            String str = this.reason;
            String str2 = this.changedBy;
            StringBuilder sb = new StringBuilder("PermissionChange(granted=");
            sb.append(z);
            sb.append(", reason=");
            sb.append(str);
            sb.append(", changedBy=");
            return db0.m9165o(sb, str2, ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$Prefs;", "", "<init>", "()V", "LAST_FOCUSED_APP_PACKAGE", "", "LAST_FOCUSED_APP_URL", "LAST_KNOWN_SERVICE_ENABLED", "LAST_EXIT_REASON_CODE", "LAST_EXIT_REASON_TIMESTAMP", "RECENT_EXIT_REASON_WINDOW_MS", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Prefs {
        public static final int $stable = 0;
        public static final Prefs INSTANCE = new Prefs();
        public static final String LAST_EXIT_REASON_CODE = "accessibility_last_exit_reason_code";
        public static final String LAST_EXIT_REASON_TIMESTAMP = "accessibility_last_exit_reason_timestamp";
        public static final String LAST_FOCUSED_APP_PACKAGE = "accessibility_last_focused_app_package";
        public static final String LAST_FOCUSED_APP_URL = "accessibility_last_focused_app_url";
        public static final String LAST_KNOWN_SERVICE_ENABLED = "accessibility_last_known_service_enabled";
        public static final long RECENT_EXIT_REASON_WINDOW_MS = 600000;

        private Prefs() {
        }
    }

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$RecentExitReason;", "", "reasonCode", "", "timestampMs", "", "<init>", "(IJ)V", "getReasonCode", "()I", "getTimestampMs", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class RecentExitReason {
        public static final int $stable = 0;
        private final int reasonCode;
        private final long timestampMs;

        public RecentExitReason(int i, long j) {
            this.reasonCode = i;
            this.timestampMs = j;
        }

        public static /* synthetic */ RecentExitReason copy$default(RecentExitReason recentExitReason, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = recentExitReason.reasonCode;
            }
            if ((i2 & 2) != 0) {
                j = recentExitReason.timestampMs;
            }
            return recentExitReason.copy(i, j);
        }

        /* renamed from: component1, reason: from getter */
        public final int getReasonCode() {
            return this.reasonCode;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final RecentExitReason copy(int reasonCode, long timestampMs) {
            return new RecentExitReason(reasonCode, timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecentExitReason)) {
                return false;
            }
            RecentExitReason recentExitReason = (RecentExitReason) other;
            return this.reasonCode == recentExitReason.reasonCode && this.timestampMs == recentExitReason.timestampMs;
        }

        public final int getReasonCode() {
            return this.reasonCode;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return Long.hashCode(this.timestampMs) + (Integer.hashCode(this.reasonCode) * 31);
        }

        public String toString() {
            return "RecentExitReason(reasonCode=" + this.reasonCode + ", timestampMs=" + this.timestampMs + ")";
        }
    }

    private AccessibilityServiceTerminationTelemetry() {
    }

    private final PermissionChange disabledPermissionChange(RecentExitReason recentExitReason, long nowMs) {
        PermissionChange permissionChange = new PermissionChange(false, "accessibility_service_disabled", "unknown");
        if (recentExitReason != null && nowMs - recentExitReason.getTimestampMs() <= 600000) {
            String terminatedByForExitReason = terminatedByForExitReason(recentExitReason.getReasonCode());
            if (!Intrinsics.m14858c(terminatedByForExitReason, "unknown")) {
                return new PermissionChange(false, AccessibilityServiceLifecycleDiagnostics.INSTANCE.reasonName(recentExitReason.getReasonCode()), terminatedByForExitReason);
            }
        }
        return permissionChange;
    }

    public static /* synthetic */ PermissionChange permissionChangeForStateTransition$default(AccessibilityServiceTerminationTelemetry accessibilityServiceTerminationTelemetry, Boolean bool, boolean z, RecentExitReason recentExitReason, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            recentExitReason = null;
        }
        RecentExitReason recentExitReason2 = recentExitReason;
        if ((i & 8) != 0) {
            j = System.currentTimeMillis();
        }
        return accessibilityServiceTerminationTelemetry.permissionChangeForStateTransition(bool, z, recentExitReason2, j);
    }

    private final String terminatedByForExitReason(int reason) {
        switch (reason) {
            case 1:
                return "app";
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                return "system";
            case 10:
            case 11:
                return "user";
            default:
                return "unknown";
        }
    }

    public final Map<String, Object> buildDisabledEventProperties(LastAppContext lastAppContext, String detectionSource, PermissionChange permissionChange) {
        lastAppContext.getClass();
        detectionSource.getClass();
        permissionChange.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.TERMINATED_BY.getKey(), permissionChange.getChangedBy());
        mapBuilder.put(AnalyticsEvent.Property.TERMINATION_REASON.getKey(), permissionChange.getReason());
        mapBuilder.put(AnalyticsEvent.Property.TERMINATION_SOURCE.getKey(), detectionSource);
        mapBuilder.put(AnalyticsEvent.Property.SERVICE_ENABLED.getKey(), Boolean.FALSE);
        String packageName = lastAppContext.getPackageName();
        if (packageName != null) {
            if (StringsKt.m15169N(packageName)) {
                packageName = null;
            }
            if (packageName != null) {
                mapBuilder.put(AnalyticsEvent.Property.APP_PACKAGE.getKey(), packageName);
            }
        }
        String scrubUrl$app = INSTANCE.scrubUrl$app(lastAppContext.getUrl());
        if (scrubUrl$app != null) {
            mapBuilder.put(AnalyticsEvent.Property.URL.getKey(), scrubUrl$app);
        }
        return mapBuilder.m14824b();
    }

    public final Map<String, Object> buildPermissionChangeEventProperties(LastAppContext lastAppContext, PermissionChange permissionChange, String detectionSource) {
        lastAppContext.getClass();
        permissionChange.getClass();
        detectionSource.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(AnalyticsEvent.Property.GRANTED.getKey(), Boolean.valueOf(permissionChange.getGranted()));
        mapBuilder.put(AnalyticsEvent.Property.SERVICE_ENABLED.getKey(), Boolean.valueOf(permissionChange.getGranted()));
        mapBuilder.put(AnalyticsEvent.Property.SOURCE.getKey(), detectionSource);
        mapBuilder.put(AnalyticsEvent.Property.PERMISSION_CHANGE_REASON.getKey(), permissionChange.getReason());
        mapBuilder.put(AnalyticsEvent.Property.PERMISSION_CHANGED_BY.getKey(), permissionChange.getChangedBy());
        String packageName = lastAppContext.getPackageName();
        if (packageName != null) {
            if (StringsKt.m15169N(packageName)) {
                packageName = null;
            }
            if (packageName != null) {
                mapBuilder.put(AnalyticsEvent.Property.APP_PACKAGE.getKey(), packageName);
            }
        }
        String scrubUrl$app = INSTANCE.scrubUrl$app(lastAppContext.getUrl());
        if (scrubUrl$app != null) {
            mapBuilder.put(AnalyticsEvent.Property.URL.getKey(), scrubUrl$app);
        }
        return mapBuilder.m14824b();
    }

    public final Map<String, Object> buildUnexpectedTerminationProperties(AccessibilityServiceLifecycleDiagnostics.UnexpectedTermination report, boolean batteryOptIgnored, LastAppContext lastAppContext) {
        report.getClass();
        lastAppContext.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        String key = AnalyticsEvent.Property.TERMINATED_BY.getKey();
        AccessibilityServiceTerminationTelemetry accessibilityServiceTerminationTelemetry = INSTANCE;
        mapBuilder.put(key, accessibilityServiceTerminationTelemetry.terminatedByForExitReason(report.getReasonCode()));
        mapBuilder.put(AnalyticsEvent.Property.TERMINATION_REASON.getKey(), report.getReasonName());
        mapBuilder.put(AnalyticsEvent.Property.TERMINATION_SOURCE.getKey(), "historical_exit_reason");
        mapBuilder.put(AnalyticsEvent.Property.SERVICE_ENABLED.getKey(), Boolean.TRUE);
        mapBuilder.put(AnalyticsEvent.Property.DEATH_REASON.getKey(), Integer.valueOf(report.getReasonCode()));
        mapBuilder.put(AnalyticsEvent.Property.DEATH_REASON_NAME.getKey(), report.getReasonName());
        mapBuilder.put(AnalyticsEvent.Property.DEATH_IMPORTANCE.getKey(), Integer.valueOf(report.getImportance()));
        mapBuilder.put(AnalyticsEvent.Property.WAS_SERVING.getKey(), Boolean.valueOf(AccessibilityServiceLifecycleDiagnostics.INSTANCE.wasServing(report.getImportance())));
        mapBuilder.put(AnalyticsEvent.Property.DEATH_PSS_KB.getKey(), Long.valueOf(report.getPssKb()));
        mapBuilder.put(AnalyticsEvent.Property.DEATH_RSS_KB.getKey(), Long.valueOf(report.getRssKb()));
        mapBuilder.put(AnalyticsEvent.Property.DEATH_TIMESTAMP.getKey(), Long.valueOf(report.getExitTimestampMs()));
        mapBuilder.put(AnalyticsEvent.Property.TIME_SINCE_DEATH_MS.getKey(), Long.valueOf(report.getTimeSinceExitMs()));
        mapBuilder.put(AnalyticsEvent.Property.BATTERY_OPT_IGNORED.getKey(), Boolean.valueOf(batteryOptIgnored));
        mapBuilder.put(AnalyticsEvent.Property.CLEAN_SHUTDOWN.getKey(), Boolean.FALSE);
        mapBuilder.put(AnalyticsEvent.Property.SERVICE_RUNTIME_MS.getKey(), Long.valueOf(report.getDurationMs()));
        String packageName = lastAppContext.getPackageName();
        if (packageName != null) {
            if (StringsKt.m15169N(packageName)) {
                packageName = null;
            }
            if (packageName != null) {
                mapBuilder.put(AnalyticsEvent.Property.APP_PACKAGE.getKey(), packageName);
            }
        }
        String scrubUrl$app = accessibilityServiceTerminationTelemetry.scrubUrl$app(lastAppContext.getUrl());
        if (scrubUrl$app != null) {
            mapBuilder.put(AnalyticsEvent.Property.URL.getKey(), scrubUrl$app);
        }
        String description = report.getDescription();
        if (description != null) {
            String str = StringsKt.m15169N(description) ? null : description;
            if (str != null) {
                mapBuilder.put(AnalyticsEvent.Property.DEATH_DESCRIPTION.getKey(), str);
            }
        }
        return mapBuilder.m14824b();
    }

    public final PermissionChange permissionChangeForStateTransition(Boolean previousState, boolean currentState, RecentExitReason recentExitReason, long nowMs) {
        if (previousState == null || previousState.equals(Boolean.valueOf(currentState))) {
            return null;
        }
        return currentState ? new PermissionChange(true, "accessibility_service_enabled", "user") : disabledPermissionChange(recentExitReason, nowMs);
    }

    public final String scrubUrl$app(String raw) {
        String obj;
        Object m14747a;
        Object m14747a2;
        if (raw == null || (obj = StringsKt.m15189h0(raw).toString()) == null) {
            return null;
        }
        if (StringsKt.m15169N(obj)) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        try {
            u55 u55Var = Result.f27295e;
            m14747a = Uri.parse(obj).getHost();
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            m14747a = AbstractC3244b.m14747a(th);
        }
        if (m14747a instanceof Result.Failure) {
            m14747a = null;
        }
        String str = (String) m14747a;
        if (str != null) {
            if (StringsKt.m15169N(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        try {
            m14747a2 = Uri.parse("https://".concat(obj)).getHost();
        } catch (Throwable th2) {
            u55 u55Var3 = Result.f27295e;
            m14747a2 = AbstractC3244b.m14747a(th2);
        }
        if (m14747a2 instanceof Result.Failure) {
            m14747a2 = null;
        }
        String str2 = (String) m14747a2;
        if (str2 == null || StringsKt.m15169N(str2)) {
            return null;
        }
        return str2;
    }

    public final boolean shouldCaptureDisabledTransition(Boolean previousState, boolean currentState) {
        return Intrinsics.m14858c(previousState, Boolean.TRUE) && !currentState;
    }

    public final LastAppContext updateContextForFreshUrl(LastAppContext currentContext, String packageName, String freshUrl) {
        currentContext.getClass();
        if (packageName == null) {
            return currentContext;
        }
        if (StringsKt.m15169N(packageName)) {
            packageName = null;
        }
        return packageName == null ? currentContext : new LastAppContext(packageName, scrubUrl$app(freshUrl));
    }

    public final LastAppContext updateContextForObservedPackage(LastAppContext currentContext, String observedPackageName) {
        currentContext.getClass();
        if (observedPackageName != null) {
            if (StringsKt.m15169N(observedPackageName)) {
                observedPackageName = null;
            }
            return (observedPackageName == null || observedPackageName.equals(currentContext.getPackageName())) ? currentContext : new LastAppContext(observedPackageName, null);
        }
        return currentContext;
    }

    @Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$LastAppContext;", "", "packageName", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class LastAppContext {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String packageName;
        private final String url;

        public LastAppContext(String str, String str2) {
            this.packageName = str;
            this.url = str2;
        }

        public static /* synthetic */ LastAppContext copy$default(LastAppContext lastAppContext, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lastAppContext.packageName;
            }
            if ((i & 2) != 0) {
                str2 = lastAppContext.url;
            }
            return lastAppContext.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final LastAppContext copy(String packageName, String url) {
            return new LastAppContext(packageName, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LastAppContext)) {
                return false;
            }
            LastAppContext lastAppContext = (LastAppContext) other;
            return Intrinsics.m14858c(this.packageName, lastAppContext.packageName) && Intrinsics.m14858c(this.url, lastAppContext.url);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.packageName;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.url;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return db0.m9161k("LastAppContext(packageName=", this.packageName, ", url=", this.url, ")");
        }

        @Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$LastAppContext$Companion;", "", "<init>", "()V", "loadFromPrefs", "Lcom/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetry$LastAppContext;", "prefs", "Lcom/wispr/data/preferences/SharedPrefsManager;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final LastAppContext loadFromPrefs(SharedPrefsManager prefs) {
                prefs.getClass();
                return new LastAppContext(SharedPrefsManager.getString$default(prefs, Prefs.LAST_FOCUSED_APP_PACKAGE, null, 2, null), SharedPrefsManager.getString$default(prefs, Prefs.LAST_FOCUSED_APP_URL, null, 2, null));
            }

            private Companion() {
            }
        }
    }
}

// ===== FILE: com/wispr/flowapp/analytics/AccessibilityServiceTerminationTelemetryKt.java =====
package com.wispr.flowapp.analytics;

import android.os.Build;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¨\u0006\u0005"}, m14736d2 = {"addDeviceProperties", "", "", "", "", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityServiceTerminationTelemetryKt {
    public static final void addDeviceProperties(Map<String, Object> map) {
        map.getClass();
        map.put(AnalyticsEvent.Property.PLATFORM.getKey(), "android");
        map.put(AnalyticsEvent.Property.DEVICE_MANUFACTURER.getKey(), Build.MANUFACTURER);
    }
}

// ===== FILE: com/wispr/flowapp/analytics/InstallSourceTelemetry.java =====
package com.wispr.flowapp.analytics;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0015\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/InstallSourceTelemetry;", "", "<init>", "()V", "PLAY_STORE_PACKAGE", "", "UNKNOWN", DiagnosticsEntry.PROPERTIES_KEY, "", "context", "Landroid/content/Context;", "packageSourceValue", "packageSource", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "installerValue", "installingPackageName", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InstallSourceTelemetry {
    public static final int $stable = 0;
    public static final InstallSourceTelemetry INSTANCE = new InstallSourceTelemetry();
    private static final String PLAY_STORE_PACKAGE = "com.android.vending";
    private static final String UNKNOWN = "unknown";

    private InstallSourceTelemetry() {
    }

    public final String installerValue(String installingPackageName) {
        return installingPackageName == null ? "none" : installingPackageName.equals("com.android.vending") ? "play" : "other";
    }

    public final String packageSourceValue(Integer packageSource) {
        return (packageSource != null && packageSource.intValue() == 2) ? ProductResponseJsonKeys.STORE : (packageSource != null && packageSource.intValue() == 3) ? "local_file" : (packageSource != null && packageSource.intValue() == 4) ? "downloaded_file" : (packageSource != null && packageSource.intValue() == 1) ? "other" : (packageSource != null && packageSource.intValue() == 0) ? "unspecified" : "unknown";
    }

    public final Map<String, Object> properties(Context context) {
        InstallSourceInfo installSourceInfo;
        context.getClass();
        try {
            installSourceInfo = context.getPackageManager().getInstallSourceInfo(context.getPackageName());
        } catch (Exception unused) {
            installSourceInfo = null;
        }
        return C3248c.m14838f(new Pair(AnalyticsEvent.Property.PACKAGE_SOURCE.getKey(), packageSourceValue(installSourceInfo != null ? Integer.valueOf(installSourceInfo.getPackageSource()) : null)), new Pair(AnalyticsEvent.Property.INSTALLER.getKey(), installSourceInfo == null ? "unknown" : installerValue(installSourceInfo.getInstallingPackageName())));
    }
}

// ===== FILE: com/wispr/flowapp/analytics/RecentPaymentAppTracker.java =====
package com.wispr.flowapp.analytics;

import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import p000.um3;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004J\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0011R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/RecentPaymentAppTracker;", "", "isPaymentApp", "Lkotlin/Function1;", "", "", "elapsedRealtimeMs", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "lastSeenAtMs", "Ljava/util/concurrent/atomic/AtomicLong;", "onPackageObserved", "", "packageName", "consumeSwitchOffProperties", "", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class RecentPaymentAppTracker {
    private static final long NEVER = Long.MIN_VALUE;
    public static final long WINDOW_MS = 600000;
    private final Function0<Long> elapsedRealtimeMs;
    private final Function1<String, Boolean> isPaymentApp;
    private final AtomicLong lastSeenAtMs;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public RecentPaymentAppTracker(Function1<? super String, Boolean> function1, Function0<Long> function0) {
        function1.getClass();
        function0.getClass();
        this.isPaymentApp = function1;
        this.elapsedRealtimeMs = function0;
        this.lastSeenAtMs = new AtomicLong(NEVER);
    }

    public final Map<String, Object> consumeSwitchOffProperties() {
        long andSet = this.lastSeenAtMs.getAndSet(NEVER);
        String recencyBucket = andSet == NEVER ? null : INSTANCE.recencyBucket(((Number) this.elapsedRealtimeMs.invoke()).longValue() - andSet);
        return recencyBucket == null ? um3.m19856b(new Pair(AnalyticsEvent.Property.PAYMENT_APP_RECENT.getKey(), Boolean.FALSE)) : C3248c.m14838f(new Pair(AnalyticsEvent.Property.PAYMENT_APP_RECENT.getKey(), Boolean.TRUE), new Pair(AnalyticsEvent.Property.PAYMENT_APP_RECENCY.getKey(), recencyBucket));
    }

    public final void onPackageObserved(String packageName) {
        packageName.getClass();
        if (StringsKt.m15169N(packageName) || !((Boolean) this.isPaymentApp.invoke(packageName)).booleanValue()) {
            return;
        }
        this.lastSeenAtMs.set(((Number) this.elapsedRealtimeMs.invoke()).longValue());
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/RecentPaymentAppTracker$Companion;", "", "<init>", "()V", "WINDOW_MS", "", "NEVER", "recencyBucket", "", "ageMs", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String recencyBucket(long ageMs) {
            if (ageMs < 0) {
                return null;
            }
            if (ageMs < 60000) {
                return "lt_1m";
            }
            if (ageMs < 300000) {
                return "1_5m";
            }
            if (ageMs < 600000) {
                return "5_10m";
            }
            return null;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/analytics/SwitchOffContext.java =====
package com.wispr.flowapp.analytics;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.data.flowbar.AccessibilityHealth;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function0;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u000bÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/analytics/SwitchOffContext;", "", "<init>", "()V", DiagnosticsEntry.PROPERTIES_KEY, "", "", "from", "Lcom/wispr/data/flowbar/AccessibilityHealth;", "to", "isPaymentAppContextEnabled", "Lkotlin/Function0;", "", "recentPaymentApps", "Lcom/wispr/flowapp/analytics/RecentPaymentAppTracker;", "installSourceProps", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class SwitchOffContext {
    public static final int $stable = 0;
    public static final SwitchOffContext INSTANCE = new SwitchOffContext();

    private SwitchOffContext() {
    }

    public final Map<String, Object> properties(AccessibilityHealth from, AccessibilityHealth to, Function0<Boolean> isPaymentAppContextEnabled, RecentPaymentAppTracker recentPaymentApps, Function0<? extends Map<String, ? extends Object>> installSourceProps) {
        from.getClass();
        to.getClass();
        isPaymentAppContextEnabled.getClass();
        recentPaymentApps.getClass();
        installSourceProps.getClass();
        if (to != AccessibilityHealth.PermissionRevoked || from == AccessibilityHealth.Unknown) {
            return C3248c.m14835c();
        }
        return C3248c.m14842j(((Boolean) isPaymentAppContextEnabled.invoke()).booleanValue() ? recentPaymentApps.consumeSwitchOffProperties() : C3248c.m14835c(), (Map) installSourceProps.invoke());
    }
}
