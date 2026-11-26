
// ===== FILE: com/wispr/data/flowbar/AccessibilityBindingState.java =====
package com.wispr.data.flowbar;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/data/flowbar/AccessibilityBindingState;", "", "enabledInSettings", "", "boundPerManager", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getEnabledInSettings", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBoundPerManager", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/wispr/data/flowbar/AccessibilityBindingState;", "equals", "other", "hashCode", "", "toString", "", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AccessibilityBindingState {
    private final Boolean boundPerManager;
    private final Boolean enabledInSettings;

    public AccessibilityBindingState(Boolean bool, Boolean bool2) {
        this.enabledInSettings = bool;
        this.boundPerManager = bool2;
    }

    public static /* synthetic */ AccessibilityBindingState copy$default(AccessibilityBindingState accessibilityBindingState, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = accessibilityBindingState.enabledInSettings;
        }
        if ((i & 2) != 0) {
            bool2 = accessibilityBindingState.boundPerManager;
        }
        return accessibilityBindingState.copy(bool, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final Boolean getEnabledInSettings() {
        return this.enabledInSettings;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getBoundPerManager() {
        return this.boundPerManager;
    }

    public final AccessibilityBindingState copy(Boolean enabledInSettings, Boolean boundPerManager) {
        return new AccessibilityBindingState(enabledInSettings, boundPerManager);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessibilityBindingState)) {
            return false;
        }
        AccessibilityBindingState accessibilityBindingState = (AccessibilityBindingState) other;
        return Intrinsics.m14858c(this.enabledInSettings, accessibilityBindingState.enabledInSettings) && Intrinsics.m14858c(this.boundPerManager, accessibilityBindingState.boundPerManager);
    }

    public final Boolean getBoundPerManager() {
        return this.boundPerManager;
    }

    public final Boolean getEnabledInSettings() {
        return this.enabledInSettings;
    }

    public int hashCode() {
        Boolean bool = this.enabledInSettings;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.boundPerManager;
        return hashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityBindingState(enabledInSettings=" + this.enabledInSettings + ", boundPerManager=" + this.boundPerManager + ")";
    }
}

// ===== FILE: com/wispr/data/flowbar/AccessibilityHealth.java =====
package com.wispr.data.flowbar;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/data/flowbar/AccessibilityHealth;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Healthy", "Rebinding", "ServiceUnresponsive", "PermissionRevoked", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityHealth {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ AccessibilityHealth[] $VALUES;
    public static final AccessibilityHealth Unknown = new AccessibilityHealth("Unknown", 0);
    public static final AccessibilityHealth Healthy = new AccessibilityHealth("Healthy", 1);
    public static final AccessibilityHealth Rebinding = new AccessibilityHealth("Rebinding", 2);
    public static final AccessibilityHealth ServiceUnresponsive = new AccessibilityHealth("ServiceUnresponsive", 3);
    public static final AccessibilityHealth PermissionRevoked = new AccessibilityHealth("PermissionRevoked", 4);

    private static final /* synthetic */ AccessibilityHealth[] $values() {
        return new AccessibilityHealth[]{Unknown, Healthy, Rebinding, ServiceUnresponsive, PermissionRevoked};
    }

    static {
        AccessibilityHealth[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private AccessibilityHealth(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static AccessibilityHealth valueOf(String str) {
        return (AccessibilityHealth) Enum.valueOf(AccessibilityHealth.class, str);
    }

    public static AccessibilityHealth[] values() {
        return (AccessibilityHealth[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/flowbar/AccessibilityHealthState.java =====
package com.wispr.data.flowbar;

import com.wispr.data.flowbar.AccessibilityServiceStateHolder;
import com.wispr.shared.flow.RepairKind;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\fJ\r\u0010\u001f\u001a\u00020\u001bH\u0000¢\u0006\u0002\b J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\u0006J\b\u0010#\u001a\u00020\u001bH\u0002J)\u0010$\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b,\u0010-R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\n¨\u0006."}, m14736d2 = {"Lcom/wispr/data/flowbar/AccessibilityHealthState;", "", "<init>", "()V", "_permissionEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "permissionEnabled", "Lkotlinx/coroutines/flow/StateFlow;", "getPermissionEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "_currentRepair", "Lcom/wispr/shared/flow/RepairKind;", "currentRepair", "getCurrentRepair", "_health", "Lcom/wispr/data/flowbar/AccessibilityHealth;", "health", "getHealth", "_ghostKind", "Lcom/wispr/data/flowbar/GhostKind;", "ghostKind", "getGhostKind", "_surfacedGhostKind", "surfacedGhostKind", "getSurfacedGhostKind", "updatePermission", "", "enabled", "setCurrentRepair", "kind", "onLivenessChanged", "onLivenessChanged$Flow_App_shared", "setGhostKind", "surfaced", "recompute", "gateGhostKind", "permission", "gateGhostKind$Flow_App_shared", "(Lcom/wispr/data/flowbar/GhostKind;Ljava/lang/Boolean;Lcom/wispr/data/flowbar/AccessibilityHealth;)Lcom/wispr/data/flowbar/GhostKind;", "derive", "unbindReason", "Lcom/wispr/data/flowbar/AccessibilityServiceStateHolder$UnbindReason;", "repair", "derive$Flow_App_shared", "(Ljava/lang/Boolean;Lcom/wispr/data/flowbar/AccessibilityServiceStateHolder$UnbindReason;Lcom/wispr/shared/flow/RepairKind;)Lcom/wispr/data/flowbar/AccessibilityHealth;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityHealthState {
    public static final AccessibilityHealthState INSTANCE = new AccessibilityHealthState();
    private static final MutableStateFlow<RepairKind> _currentRepair;
    private static final MutableStateFlow<GhostKind> _ghostKind;
    private static final MutableStateFlow<AccessibilityHealth> _health;
    private static final MutableStateFlow<Boolean> _permissionEnabled;
    private static final MutableStateFlow<GhostKind> _surfacedGhostKind;
    private static final StateFlow<RepairKind> currentRepair;
    private static final StateFlow<GhostKind> ghostKind;
    private static final StateFlow<AccessibilityHealth> health;
    private static final StateFlow<Boolean> permissionEnabled;
    private static final StateFlow<GhostKind> surfacedGhostKind;

    static {
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(null);
        _permissionEnabled = m15518a;
        permissionEnabled = FlowKt.m15459b(m15518a);
        MutableStateFlow<RepairKind> m15518a2 = StateFlowKt.m15518a(null);
        _currentRepair = m15518a2;
        currentRepair = FlowKt.m15459b(m15518a2);
        MutableStateFlow<AccessibilityHealth> m15518a3 = StateFlowKt.m15518a(AccessibilityHealth.Unknown);
        _health = m15518a3;
        health = FlowKt.m15459b(m15518a3);
        GhostKind ghostKind2 = GhostKind.None;
        MutableStateFlow<GhostKind> m15518a4 = StateFlowKt.m15518a(ghostKind2);
        _ghostKind = m15518a4;
        ghostKind = FlowKt.m15459b(m15518a4);
        MutableStateFlow<GhostKind> m15518a5 = StateFlowKt.m15518a(ghostKind2);
        _surfacedGhostKind = m15518a5;
        surfacedGhostKind = FlowKt.m15459b(m15518a5);
    }

    private AccessibilityHealthState() {
    }

    private final void recompute() {
        Object value;
        Object value2;
        Object value3;
        MutableStateFlow<AccessibilityHealth> mutableStateFlow = _health;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, INSTANCE.derive$Flow_App_shared((Boolean) _permissionEnabled.getValue(), AccessibilityServiceStateHolder.INSTANCE.getLastUnbindReason(), (RepairKind) _currentRepair.getValue())));
        MutableStateFlow<GhostKind> mutableStateFlow2 = _ghostKind;
        do {
            value2 = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.mo15491d(value2, INSTANCE.gateGhostKind$Flow_App_shared((GhostKind) value2, (Boolean) _permissionEnabled.getValue(), (AccessibilityHealth) _health.getValue())));
        MutableStateFlow<GhostKind> mutableStateFlow3 = _surfacedGhostKind;
        do {
            value3 = mutableStateFlow3.getValue();
        } while (!mutableStateFlow3.mo15491d(value3, INSTANCE.gateGhostKind$Flow_App_shared((GhostKind) value3, (Boolean) _permissionEnabled.getValue(), (AccessibilityHealth) _health.getValue())));
    }

    public static /* synthetic */ void setGhostKind$default(AccessibilityHealthState accessibilityHealthState, GhostKind ghostKind2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        accessibilityHealthState.setGhostKind(ghostKind2, z);
    }

    public final AccessibilityHealth derive$Flow_App_shared(Boolean permission, AccessibilityServiceStateHolder.UnbindReason unbindReason, RepairKind repair) {
        unbindReason.getClass();
        return permission == null ? AccessibilityHealth.Unknown : (permission.equals(Boolean.FALSE) || unbindReason == AccessibilityServiceStateHolder.UnbindReason.PERMISSION_REVOKED) ? AccessibilityHealth.PermissionRevoked : repair == RepairKind.Rebinding ? AccessibilityHealth.Rebinding : repair == RepairKind.ServiceUnresponsive ? AccessibilityHealth.ServiceUnresponsive : AccessibilityHealth.Healthy;
    }

    public final GhostKind gateGhostKind$Flow_App_shared(GhostKind kind, Boolean permission, AccessibilityHealth health2) {
        kind.getClass();
        health2.getClass();
        return (!Intrinsics.m14858c(permission, Boolean.TRUE) || health2 == AccessibilityHealth.Healthy) ? GhostKind.None : kind;
    }

    public final StateFlow<RepairKind> getCurrentRepair() {
        return currentRepair;
    }

    public final StateFlow<GhostKind> getGhostKind() {
        return ghostKind;
    }

    public final StateFlow<AccessibilityHealth> getHealth() {
        return health;
    }

    public final StateFlow<Boolean> getPermissionEnabled() {
        return permissionEnabled;
    }

    public final StateFlow<GhostKind> getSurfacedGhostKind() {
        return surfacedGhostKind;
    }

    public final void onLivenessChanged$Flow_App_shared() {
        recompute();
    }

    public final void setCurrentRepair(RepairKind kind) {
        _currentRepair.setValue(kind);
        recompute();
    }

    public final void setGhostKind(GhostKind kind, boolean surfaced) {
        Object value;
        Object value2;
        kind.getClass();
        MutableStateFlow<GhostKind> mutableStateFlow = _ghostKind;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.mo15491d(value, INSTANCE.gateGhostKind$Flow_App_shared(kind, (Boolean) _permissionEnabled.getValue(), (AccessibilityHealth) _health.getValue())));
        MutableStateFlow<GhostKind> mutableStateFlow2 = _surfacedGhostKind;
        do {
            value2 = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.mo15491d(value2, INSTANCE.gateGhostKind$Flow_App_shared(surfaced ? kind : GhostKind.None, (Boolean) _permissionEnabled.getValue(), (AccessibilityHealth) _health.getValue())));
    }

    public final void updatePermission(boolean enabled) {
        _permissionEnabled.setValue(Boolean.valueOf(enabled));
        recompute();
    }
}

// ===== FILE: com/wispr/data/flowbar/AccessibilityServiceStateHolder.java =====
package com.wispr.data.flowbar;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.qm1;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/data/flowbar/AccessibilityServiceStateHolder;", "", "<init>", "()V", "_isBound", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isBound", "()Z", "_lastUnbindReason", "Lcom/wispr/data/flowbar/AccessibilityServiceStateHolder$UnbindReason;", "lastUnbindReason", "getLastUnbindReason", "()Lcom/wispr/data/flowbar/AccessibilityServiceStateHolder$UnbindReason;", "_lastBoundElapsedMs", "", "lastBoundElapsedMs", "getLastBoundElapsedMs", "()J", "stateLock", "onBound", "", "elapsedRealtimeMs", "onUnboundIntentionally", "onUnboundUnexpectedly", "onPermissionRevoked", "UnbindReason", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityServiceStateHolder {
    public static final AccessibilityServiceStateHolder INSTANCE = new AccessibilityServiceStateHolder();
    private static final MutableStateFlow<Boolean> _isBound = StateFlowKt.m15518a(Boolean.FALSE);
    private static final MutableStateFlow<UnbindReason> _lastUnbindReason = StateFlowKt.m15518a(UnbindReason.NONE);
    private static final MutableStateFlow<Long> _lastBoundElapsedMs = StateFlowKt.m15518a(0L);
    private static final Object stateLock = new Object();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/data/flowbar/AccessibilityServiceStateHolder$UnbindReason;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "INTENTIONAL", "UNEXPECTED", "PERMISSION_REVOKED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UnbindReason {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ UnbindReason[] $VALUES;
        public static final UnbindReason NONE = new UnbindReason("NONE", 0);
        public static final UnbindReason INTENTIONAL = new UnbindReason("INTENTIONAL", 1);
        public static final UnbindReason UNEXPECTED = new UnbindReason("UNEXPECTED", 2);
        public static final UnbindReason PERMISSION_REVOKED = new UnbindReason("PERMISSION_REVOKED", 3);

        private static final /* synthetic */ UnbindReason[] $values() {
            return new UnbindReason[]{NONE, INTENTIONAL, UNEXPECTED, PERMISSION_REVOKED};
        }

        static {
            UnbindReason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private UnbindReason(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static UnbindReason valueOf(String str) {
            return (UnbindReason) Enum.valueOf(UnbindReason.class, str);
        }

        public static UnbindReason[] values() {
            return (UnbindReason[]) $VALUES.clone();
        }
    }

    private AccessibilityServiceStateHolder() {
    }

    public final long getLastBoundElapsedMs() {
        return ((Number) _lastBoundElapsedMs.getValue()).longValue();
    }

    public final UnbindReason getLastUnbindReason() {
        return (UnbindReason) _lastUnbindReason.getValue();
    }

    public final boolean isBound() {
        return ((Boolean) _isBound.getValue()).booleanValue();
    }

    public final void onBound(long elapsedRealtimeMs) {
        synchronized (stateLock) {
            _lastUnbindReason.setValue(UnbindReason.NONE);
            _lastBoundElapsedMs.setValue(Long.valueOf(elapsedRealtimeMs));
            _isBound.setValue(Boolean.TRUE);
        }
        AccessibilityHealthState.INSTANCE.onLivenessChanged$Flow_App_shared();
    }

    public final void onPermissionRevoked() {
        synchronized (stateLock) {
            _lastUnbindReason.setValue(UnbindReason.PERMISSION_REVOKED);
            _isBound.setValue(Boolean.FALSE);
        }
        AccessibilityHealthState.INSTANCE.onLivenessChanged$Flow_App_shared();
    }

    public final void onUnboundIntentionally() {
        synchronized (stateLock) {
            _lastUnbindReason.setValue(UnbindReason.INTENTIONAL);
            _isBound.setValue(Boolean.FALSE);
        }
        AccessibilityHealthState.INSTANCE.onLivenessChanged$Flow_App_shared();
    }

    public final void onUnboundUnexpectedly() {
        synchronized (stateLock) {
            try {
                MutableStateFlow<UnbindReason> mutableStateFlow = _lastUnbindReason;
                if (mutableStateFlow.getValue() != UnbindReason.PERMISSION_REVOKED) {
                    mutableStateFlow.setValue(UnbindReason.UNEXPECTED);
                }
                _isBound.setValue(Boolean.FALSE);
            } catch (Throwable th) {
                throw th;
            }
        }
        AccessibilityHealthState.INSTANCE.onLivenessChanged$Flow_App_shared();
    }
}

// ===== FILE: com/wispr/data/flowbar/BubbleEligibilityGate.java =====
package com.wispr.data.flowbar;

import com.wispr.data.privacy.AudioSharingTelemetry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006J\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u000eJ\u0017\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/data/flowbar/BubbleEligibilityGate;", "", "<init>", "()V", "lock", "persistedOnboardingComplete", "", "onboardingSessionActive", "_allowed", "Lkotlinx/coroutines/flow/MutableStateFlow;", AudioSharingTelemetry.Outcome.ALLOWED, "getAllowed", "()Z", "seedOnboardingComplete", "", "complete", "onOnboardingSessionStarted", "onOnboardingSessionEnded", "onOnboardingCompleted", "update", "block", "Lkotlin/Function0;", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BubbleEligibilityGate {
    private static boolean onboardingSessionActive;
    private static boolean persistedOnboardingComplete;
    public static final BubbleEligibilityGate INSTANCE = new BubbleEligibilityGate();
    private static final Object lock = new Object();
    private static final MutableStateFlow<Boolean> _allowed = StateFlowKt.m15518a(Boolean.FALSE);

    private BubbleEligibilityGate() {
    }

    private final void update(Function0<Unit> block) {
        synchronized (lock) {
            try {
                block.invoke();
                _allowed.setValue(Boolean.valueOf(persistedOnboardingComplete && !onboardingSessionActive));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean getAllowed() {
        return ((Boolean) _allowed.getValue()).booleanValue();
    }

    public final void onOnboardingCompleted() {
        synchronized (lock) {
            persistedOnboardingComplete = true;
            onboardingSessionActive = false;
            _allowed.setValue(true);
        }
    }

    public final void onOnboardingSessionEnded() {
        synchronized (lock) {
            onboardingSessionActive = false;
            _allowed.setValue(Boolean.valueOf(persistedOnboardingComplete));
        }
    }

    public final void onOnboardingSessionStarted() {
        synchronized (lock) {
            onboardingSessionActive = true;
            _allowed.setValue(false);
        }
    }

    public final void seedOnboardingComplete(boolean complete) {
        synchronized (lock) {
            try {
                persistedOnboardingComplete = complete;
                _allowed.setValue(Boolean.valueOf(complete && !onboardingSessionActive));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

// ===== FILE: com/wispr/data/flowbar/GhostKind.java =====
package com.wispr.data.flowbar;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/flowbar/GhostKind;", "", "<init>", "(Ljava/lang/String;I)V", "None", "RestartPending", "UserLocked", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostKind {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ GhostKind[] $VALUES;
    public static final GhostKind None = new GhostKind("None", 0);
    public static final GhostKind RestartPending = new GhostKind("RestartPending", 1);
    public static final GhostKind UserLocked = new GhostKind("UserLocked", 2);

    private static final /* synthetic */ GhostKind[] $values() {
        return new GhostKind[]{None, RestartPending, UserLocked};
    }

    static {
        GhostKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private GhostKind(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static GhostKind valueOf(String str) {
        return (GhostKind) Enum.valueOf(GhostKind.class, str);
    }

    public static GhostKind[] values() {
        return (GhostKind[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/data/flowbar/GhostProbe.java =====
package com.wispr.data.flowbar;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.shared.analytics.GhostProbeOutcome;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, m14736d2 = {"Lcom/wispr/data/flowbar/GhostProbe;", "", "<init>", "()V", "classify", "Lcom/wispr/shared/analytics/GhostProbeOutcome;", "binding", "Lcom/wispr/data/flowbar/AccessibilityBindingState;", "sawNullBinding", "", "foregroundUser", "isGhostCandidate", AuthSignalTelemetry.C1705a.f11505c, "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class GhostProbe {
    public static final GhostProbe INSTANCE = new GhostProbe();

    private GhostProbe() {
    }

    public final GhostProbeOutcome classify(AccessibilityBindingState binding, boolean sawNullBinding, boolean foregroundUser) {
        binding.getClass();
        Boolean enabledInSettings = binding.getEnabledInSettings();
        if (enabledInSettings == null) {
            return GhostProbeOutcome.ERROR;
        }
        boolean booleanValue = enabledInSettings.booleanValue();
        Boolean boundPerManager = binding.getBoundPerManager();
        if (boundPerManager != null) {
            return !foregroundUser ? GhostProbeOutcome.ERROR : boundPerManager.booleanValue() ? GhostProbeOutcome.BOUND : !booleanValue ? GhostProbeOutcome.DISABLED : sawNullBinding ? GhostProbeOutcome.ENABLED_NOT_BOUND : GhostProbeOutcome.BOUND;
        }
        return GhostProbeOutcome.ERROR;
    }

    public final boolean isGhostCandidate(GhostProbeOutcome outcome) {
        outcome.getClass();
        return outcome == GhostProbeOutcome.ENABLED_NOT_BOUND;
    }
}

// ===== FILE: com/wispr/data/flowbar/ServiceStateHolder.java =====
package com.wispr.data.flowbar;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.qm1;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m14736d2 = {"Lcom/wispr/data/flowbar/ServiceStateHolder;", "", "<init>", "()V", "ACTION_SHOW", "", "SERVICE_CLASS_NAME", "ACCESSIBILITY_SERVICE_CLASS_NAME", "EXTRA_SOURCE", "SOURCE_SERVICE_NOT_RUNNING_CTA", "SOURCE_FOREGROUND_RECOVERY", "SOURCE_ONBOARDING_COMPLETE", "SOURCE_RECOVERY_JOB", "_isRunning", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isRunning", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_lastStopReason", "Lcom/wispr/data/flowbar/ServiceStateHolder$StopReason;", "lastStopReason", "getLastStopReason", "stateLock", "onServiceCreated", "", "onServiceDestroyedIntentionally", "onServiceDestroyedUnexpectedly", "onAuthenticatedReset", "StopReason", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ServiceStateHolder {
    public static final String ACCESSIBILITY_SERVICE_CLASS_NAME = "com.wispr.flowapp.service.FlowAccessibilityService";
    public static final String ACTION_SHOW = "overlay.SHOW";
    public static final String EXTRA_SOURCE = "com.wispr.flowapp.extra.SOURCE";
    public static final ServiceStateHolder INSTANCE = new ServiceStateHolder();
    public static final String SERVICE_CLASS_NAME = "com.wispr.flowapp.service.FlowService";
    public static final String SOURCE_FOREGROUND_RECOVERY = "foreground_recovery";
    public static final String SOURCE_ONBOARDING_COMPLETE = "onboarding_complete";
    public static final String SOURCE_RECOVERY_JOB = "recovery_job";
    public static final String SOURCE_SERVICE_NOT_RUNNING_CTA = "service_not_running_cta";
    private static final MutableStateFlow<Boolean> _isRunning;
    private static final MutableStateFlow<StopReason> _lastStopReason;
    private static final StateFlow<Boolean> isRunning;
    private static final StateFlow<StopReason> lastStopReason;
    private static final Object stateLock;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/data/flowbar/ServiceStateHolder$StopReason;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "INTENTIONAL", "UNEXPECTED", "Flow App:shared"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class StopReason {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ StopReason[] $VALUES;
        public static final StopReason NONE = new StopReason("NONE", 0);
        public static final StopReason INTENTIONAL = new StopReason("INTENTIONAL", 1);
        public static final StopReason UNEXPECTED = new StopReason("UNEXPECTED", 2);

        private static final /* synthetic */ StopReason[] $values() {
            return new StopReason[]{NONE, INTENTIONAL, UNEXPECTED};
        }

        static {
            StopReason[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private StopReason(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static StopReason valueOf(String str) {
            return (StopReason) Enum.valueOf(StopReason.class, str);
        }

        public static StopReason[] values() {
            return (StopReason[]) $VALUES.clone();
        }
    }

    static {
        MutableStateFlow<Boolean> m15518a = StateFlowKt.m15518a(Boolean.FALSE);
        _isRunning = m15518a;
        isRunning = FlowKt.m15459b(m15518a);
        MutableStateFlow<StopReason> m15518a2 = StateFlowKt.m15518a(StopReason.NONE);
        _lastStopReason = m15518a2;
        lastStopReason = FlowKt.m15459b(m15518a2);
        stateLock = new Object();
    }

    private ServiceStateHolder() {
    }

    public final StateFlow<StopReason> getLastStopReason() {
        return lastStopReason;
    }

    public final StateFlow<Boolean> isRunning() {
        return isRunning;
    }

    public final void onAuthenticatedReset() {
        synchronized (stateLock) {
            try {
                if (((Boolean) _isRunning.getValue()).booleanValue()) {
                    _lastStopReason.setValue(StopReason.NONE);
                } else {
                    MutableStateFlow<StopReason> mutableStateFlow = _lastStopReason;
                    if (mutableStateFlow.getValue() == StopReason.INTENTIONAL) {
                        mutableStateFlow.setValue(StopReason.UNEXPECTED);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onServiceCreated() {
        synchronized (stateLock) {
            _lastStopReason.setValue(StopReason.NONE);
            _isRunning.setValue(Boolean.TRUE);
        }
    }

    public final void onServiceDestroyedIntentionally() {
        synchronized (stateLock) {
            _lastStopReason.setValue(StopReason.INTENTIONAL);
            _isRunning.setValue(Boolean.FALSE);
        }
    }

    public final void onServiceDestroyedUnexpectedly() {
        synchronized (stateLock) {
            _lastStopReason.setValue(StopReason.UNEXPECTED);
            _isRunning.setValue(Boolean.FALSE);
        }
    }
}
