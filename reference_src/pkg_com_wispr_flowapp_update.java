// Package bundle: com.wispr.flowapp.update (15 classes)

// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateGate
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateGate {
    public static final int $stable = 8;
    private final MutableStateFlow _state;
    private final AtomicBoolean checkInFlight;
    private final Context context;
    private InstallStateUpdatedListener installListener;
    private final y63 manager$delegate;
    private final PostUpdateDetector postUpdateDetector;
    private final AtomicBoolean startInFlight;
    private final StateFlow state;

    public InAppUpdateGate(Context p0, PostUpdateDetector p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        context = p0;
        postUpdateDetector = p1;
        StateFlowKt.a(InAppUpdateState$Unknown.INSTANCE);
        _state = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        state = FlowKt.b(..);
        new AtomicBoolean(0);
        checkInFlight = new AtomicBoolean(..);
        new AtomicBoolean(0);
        startInFlight = new AtomicBoolean(..);
        new cd2(4);
        e = new Object(..);
        VarHandle.storeStoreFence();
        a.b(new cd2(..));
        manager$delegate = a.b(..);
        return;
    }

    public static AppUpdateManager a(InAppUpdateGate p0) {
        InAppUpdateGate.manager_delegate$lambda$0(p0);
        return InAppUpdateGate.manager_delegate$lambda$0(..);
    }

    public static void b(InAppUpdateGate p0, l8 p1, Task p2) {
        InAppUpdateGate.startFlexibleFlow$lambda$0(p0, p1, p2);
        return;
    }

    public static void c(InAppUpdateGate p0, int p1, InstallState p2) {
        InAppUpdateGate.registerInstallListener$lambda$0(p0, p1, p2);
        return;
    }

    public static boolean check$default(InAppUpdateGate p0, MultiArmFlagReader$Resolved p1, boolean p2, Function1 p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.check(p1, p2, 0);
        return InAppUpdateGate.check(..);
    }

    private static final void check$lambda$0(InAppUpdateGate p0, Function1 p1, Task p2) {
        p2.getClass();
        checkInFlight.set(0);
        p2.isSuccessful();
        if (if-eqz(Task.isSuccessful(..))) goto L_1a;
        p2.getResult();
        p0.classify(Task.getResult(..));
      L_1a:
        InAppUpdateGate.classify(..).getException();
        p0.failure(Task.getException(..));
      L_22:
        p0.publish(InAppUpdateGate.failure(..));
        if (if-eqz(p1)) goto L_2a;
        p1.invoke(InAppUpdateGate.failure(..));
      L_2a:
        return;
    }

    private final InAppUpdateState classify(AppUpdateInfo p0) {
        if (if-nez(p0)) goto L_e;
        InAppUpdateGate.now();
        new InAppUpdateState$Unavailable(InAppUpdateGate.now(..), v1, UnavailableReason.ERROR);
        return new InAppUpdateState$Unavailable(..);
      L_e:
        new InAppUpdateState$Unavailable(..).availableVersionCode();
        new InAppUpdateState$Unavailable(..).installStatus();
        if (if-ne(AppUpdateInfo.installStatus(..), 11)) goto L_20;
        new InAppUpdateState$Downloaded(AppUpdateInfo.availableVersionCode(..));
        return new InAppUpdateState$Downloaded(..);
      L_20:
        if (if-eq(AppUpdateInfo.installStatus(..), 2)) goto L_56;
        if (if-ne(AppUpdateInfo.installStatus(..), 1)) goto L_27;
      L_27:
        new InAppUpdateState$Unavailable(..).updateAvailability();
        if (if-eq(AppUpdateInfo.updateAvailability(..), 2)) goto L_39;
        new InAppUpdateState$Downloaded(..).now();
        new InAppUpdateState$Unavailable(InAppUpdateGate.now(..), AppUpdateInfo.updateAvailability(..), UnavailableReason.NO_UPDATE);
        return new InAppUpdateState$Unavailable(..);
      L_39:
        new InAppUpdateState$Unavailable(..).isUpdateTypeAllowed(0);
        if (if-nez(AppUpdateInfo.isUpdateTypeAllowed(..))) goto L_4c;
        UnavailableReason.NO_UPDATE.now();
        new InAppUpdateState$Unavailable(InAppUpdateGate.now(..), 0, UnavailableReason.NOT_FLEXIBLE);
        return new InAppUpdateState$Unavailable(..);
      L_4c:
        UnavailableReason.NOT_FLEXIBLE.now();
        new InAppUpdateState$Available(InAppUpdateGate.now(..), 2, InAppUpdateGate.now(..));
        return new InAppUpdateState$Available(..);
      L_56:
        new InAppUpdateState$Downloading(InAppUpdateGate.now(..));
        return new InAppUpdateState$Downloading(..);
    }

    private static final void completeUpdate$lambda$0(InAppUpdateGate p0, int p1, Exception p2) {
        p2.getClass();
        FlowLoggerKt.logw("InAppUpdateGate", "completeUpdate failed", p2);
        p0.onCompleteRefused(p1);
        return;
    }

    public static void d(InAppUpdateGate p0, int p1, Exception p2) {
        InAppUpdateGate.completeUpdate$lambda$0(p0, p1, p2);
        return;
    }

    public static void e(InAppUpdateGate p0, Function1 p1, Task p2) {
        InAppUpdateGate.check$lambda$0(p0, p1, p2);
        return;
    }

    private final InAppUpdateState failure(Exception p0) {
        if (if-eqz(v0)) goto L_7;
      L_7:
      L_9:
        new StringBuilder("appUpdateInfo failed: reason=");
        new StringBuilder(..).append(UnavailableReason.ERROR);
        new StringBuilder(..).toString();
        FlowLoggerKt.logw("InAppUpdateGate", StringBuilder.toString(..), p0);
        InAppUpdateGate.now();
        new InAppUpdateState$Unavailable(InAppUpdateGate.now(..), "InAppUpdateGate", UnavailableReason.ERROR);
        return new InAppUpdateState$Unavailable(..);
    }

    private final AppUpdateManager getManager() {
        manager$delegate.getValue();
        y63.getValue(..).getClass();
        return y63.getValue(..);
    }

    private static final AppUpdateManager manager_delegate$lambda$0(InAppUpdateGate p0) {
        AppUpdateManagerFactory.create(context);
        return AppUpdateManagerFactory.create(..);
    }

    private final long now() {
        SystemClock.elapsedRealtime();
        return SystemClock.elapsedRealtime(..);
    }

    private final void onCompleteRefused(int p0) {
        postUpdateDetector.clearInAppUpdateMarker();
        InAppUpdateGate.now();
        new InAppUpdateState$Failed(InAppUpdateGate.now(..), v2, p0);
        InAppUpdateGate.publish(new InAppUpdateState$Failed(..));
        return;
    }

    private final void publish(InAppUpdateState p0) {
        _state.setValue(p0);
        if (if-eqz(_state)) goto L_13;
        p0.getVersionCode();
        InAppUpdateGate.registerInstallListener(InAppUpdateState$Downloading.getVersionCode(..));
        return;
      L_13:
        InAppUpdateGate.unregisterInstallListener();
        return;
    }

    private final void registerInstallListener(int p0) {
        if (if-eqz(installListener)) goto L_5;
        return;
      L_5:
        new Object();
        a = this;
        b = p0;
        VarHandle.storeStoreFence();
        installListener = new Object(..);
        InAppUpdateGate.getManager();
        InAppUpdateGate.getManager(..).registerListener(new Object(..));
        return;
        installListener = 0;
        FlowLoggerKt.logw("InAppUpdateGate", "registerListener threw", InAppUpdateGate.getManager(..));
        return;
    }

    private static final void registerInstallListener$lambda$0(InAppUpdateGate p0, int p1, InstallState p2) {
        p2.getClass();
        p2.installStatus();
        if (if-eq(InstallState.installStatus(..), 4)) goto L_3d;
        if (if-eq(InstallState.installStatus(..), 5)) goto L_30;
        if (if-eq(InstallState.installStatus(..), 6)) goto L_23;
        if (if-eq(InstallState.installStatus(..), 11)) goto L_15;
        return;
      L_15:
        postUpdateDetector.recordInAppUpdateDownloaded(p1);
        new InAppUpdateState$Downloaded(p1);
        p0.publish(new InAppUpdateState$Downloaded(..));
        return;
      L_23:
        p0.now();
        new InAppUpdateState$Available(InAppUpdateGate.now(..), v1, p1);
        p0.publish(new InAppUpdateState$Available(..));
        return;
      L_30:
        p0.now();
        new InAppUpdateState$Failed(InAppUpdateGate.now(..), v1, p1);
        p0.publish(new InAppUpdateState$Failed(..));
        return;
      L_3d:
        p0.unregisterInstallListener();
        return;
    }

    private static final void startFlexibleFlow$lambda$0(InAppUpdateGate p0, l8 p1, Task p2) {
        p2.getClass();
        startInFlight.set(0);
        p2.isSuccessful();
        if (if-eqz(Task.isSuccessful(..))) goto L_12;
      L_12:
      L_13:
        if (if-eqz(0)) goto L_1c;
        0.getResult();
      L_1c:
        if (if-nez(Task.getResult(..))) goto L_27;
        p2.getException();
        p0.failure(Task.getException(..));
      L_27:
        p0.classify(Task.getResult(..));
      L_2b:
        if (if-eqz(Task.getResult(..))) goto L_6c;
        if (if-nez(Task.getResult(..))) goto L_32;
      L_32:
        InAppUpdateGate.classify(..).getVersionCode();
        new InAppUpdateState$Downloading(InAppUpdateState$Available.getVersionCode(..));
        p0.publish(new InAppUpdateState$Downloading(..));
        p0.getManager();
        AppUpdateOptions.newBuilder(0);
        AppUpdateOptions.newBuilder(..).build();
        InAppUpdateGate.getManager(..).startUpdateFlowForResult(Task.getResult(..), p1, AppUpdateOptions$Builder.build(..));
        FlowLoggerKt.logw("InAppUpdateGate", "startUpdateFlowForResult threw", p1);
      L_59:
        if (if-nez(AppUpdateManager.startUpdateFlowForResult(..))) goto L_6b;
        p0.now();
        InAppUpdateGate.classify(..).getVersionCode();
        new InAppUpdateState$Failed(InAppUpdateGate.now(..), AppUpdateManager.startUpdateFlowForResult(..), InAppUpdateState$Available.getVersionCode(..));
        p0.publish(new InAppUpdateState$Failed(..));
      L_6b:
        return;
      L_6c:
        p0.publish(InAppUpdateState$Available.getVersionCode(..));
        return;
    }

    private final void unregisterInstallListener() {
        if (if-nez(installListener)) goto L_5;
        return;
      L_5:
        installListener = 0;
        InAppUpdateGate.getManager();
        InAppUpdateGate.getManager(..).unregisterListener(installListener);
        return;
        FlowLoggerKt.logw("InAppUpdateGate", "unregisterListener threw", InAppUpdateGate.getManager(..));
        return;
    }

    public final boolean check(MultiArmFlagReader$Resolved p0, boolean p1, Function1 p2) {
        p0.getClass();
        p0.getVariant();
        GhostUpdateArm.Companion.fromVariant(MultiArmFlagReader$Resolved.getVariant(..));
        p0.getPayload();
        GhostRecoveryConfigKt.parseGhostUpdateConfig(MultiArmFlagReader$Resolved.getPayload(..));
        GhostUpdateConfig.getCheckTtlHours();
        _state.getValue();
        InAppUpdateGate.now();
        checkInFlight.get();
        UpdateGateDecision.INSTANCE.shouldCheck(GhostUpdateArm$Companion.fromVariant(..), p1, MutableStateFlow.getValue(..), InAppUpdateGate.now(..), v7, v8, v9, AtomicBoolean.get(..));
        if (if-eq(UpdateGateDecision.shouldCheck(..), UpdateGateDecision$Check.CHECK)) goto L_51;
        new StringBuilder("check skipped: ");
        new StringBuilder(..).append(UpdateGateDecision.shouldCheck(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("InAppUpdateGate", StringBuilder.toString(..));
        return 0;
      L_51:
        checkInFlight.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_5b;
        return 0;
      L_5b:
        StringBuilder.toString(..).getManager();
        InAppUpdateGate.getManager(..).getAppUpdateInfo();
        Object.getClass();
        new ln0(8);
        e = StringBuilder.toString(..);
        i = p2;
        VarHandle.storeStoreFence();
        Task.addOnCompleteListener(new ln0(..));
        return 1;
        checkInFlight.set(0);
        FlowLoggerKt.logw(8, "appUpdateInfo threw", new ln0(..));
        StringBuilder.toString(..).now();
        new InAppUpdateState$Unavailable(InAppUpdateGate.now(..), p2, UnavailableReason.NO_PLAY);
        StringBuilder.toString(..).publish(new InAppUpdateState$Unavailable(..));
        return 0;
    }

    public final UpdateGateDecision$Completion completeUpdate(boolean p0) {
        _state.getValue();
        UpdateGateDecision.INSTANCE.completion(MutableStateFlow.getValue(..), p0);
        if (if-eq(UpdateGateDecision.completion(..), UpdateGateDecision$Completion.COMPLETE)) goto L_13;
        return UpdateGateDecision.completion(..);
      L_13:
        _state.getValue();
        MutableStateFlow.getValue(..).getClass();
        MutableStateFlow.getValue(..).getVersionCode();
        postUpdateDetector.recordInAppUpdateDownloaded(InAppUpdateState$Downloaded.getVersionCode(..));
        InAppUpdateGate.getManager();
        InAppUpdateGate.getManager(..).completeUpdate();
        FlowLoggerKt.logw("InAppUpdateGate", "completeUpdate threw", AppUpdateManager.completeUpdate(..));
      L_39:
        if (if-nez(0)) goto L_3f;
        InAppUpdateGate.onCompleteRefused(InAppUpdateState$Downloaded.getVersionCode(..));
        return UpdateGateDecision.completion(..);
      L_3f:
        new Object();
        e = this;
        d = InAppUpdateState$Downloaded.getVersionCode(..);
        VarHandle.storeStoreFence();
        0.addOnFailureListener(new Object(..));
        return UpdateGateDecision.completion(..);
    }

    public final StateFlow getState() {
        return state;
    }

    public final void onFlowResult(int p0) {
        _state.getValue();
        if (if-ne(p0, -1)) goto L_11;
      L_11:
      L_12:
        if (if-ne(p0, 1)) goto L_15;
      L_15:
        InAppUpdateGate.now();
        UpdateGateDecision.INSTANCE.afterFlowResult(MutableStateFlow.getValue(..), 0, 1, InAppUpdateGate.now(..), v5);
        InAppUpdateGate.publish(UpdateGateDecision.afterFlowResult(..));
        return;
    }

    public final void startFlexibleFlow(l8 p0) {
        p0.getClass();
        startInFlight.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_e;
        return;
      L_e:
        InAppUpdateGate.getManager();
        InAppUpdateGate.getManager(..).getAppUpdateInfo();
        Object.getClass();
        new ln0(7);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        Task.addOnCompleteListener(new ln0(..));
        return;
        startInFlight.set(7);
        FlowLoggerKt.logw("InAppUpdateGate", "appUpdateInfo threw before start", p0);
        InAppUpdateGate.now();
        new InAppUpdateState$Unavailable(InAppUpdateGate.now(..), "appUpdateInfo threw before start", UnavailableReason.NO_PLAY);
        InAppUpdateGate.publish(new InAppUpdateState$Unavailable(..));
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateGateKt
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateGateKt {
    private static final long HOUR_MS = 3600000L;
    private static final String TAG = "InAppUpdateGate";

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateGate_Factory
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateGate_Factory {
    private final xw4 contextProvider;
    private final xw4 postUpdateDetectorProvider;

    private InAppUpdateGate_Factory(xw4 p0, xw4 p1) {
        new Object();
        contextProvider = p0;
        postUpdateDetectorProvider = p1;
        return;
    }

    public static InAppUpdateGate_Factory create(xw4 p0, xw4 p1) {
        new InAppUpdateGate_Factory(p0, p1);
        return new InAppUpdateGate_Factory(..);
    }

    public static InAppUpdateGate newInstance(Context p0, PostUpdateDetector p1) {
        new InAppUpdateGate(p0, p1);
        return new InAppUpdateGate(..);
    }

    public InAppUpdateGate get() {
        contextProvider.get();
        postUpdateDetectorProvider.get();
        InAppUpdateGate_Factory.newInstance(yw4.get(..), yw4.get(..));
        return InAppUpdateGate_Factory.newInstance(..);
    }

    public Object get() {
        InAppUpdateGate_Factory.get();
        return InAppUpdateGate_Factory.get(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState
// ============================================================
package com.wispr.flowapp.update;

public abstract class InAppUpdateState {
    public static Long access$getCheckedAtMs$jd(InAppUpdateState p0) {
        p0.getCheckedAtMs();
        return InAppUpdateState.getCheckedAtMs(..);
    }

    public static boolean access$isActionable$jd(InAppUpdateState p0) {
        p0.isActionable();
        return InAppUpdateState.isActionable(..);
    }

    public Long getCheckedAtMs() {
        return 0;
    }

    public boolean isActionable() {
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.UnavailableReason
// ============================================================
package com.wispr.flowapp.update;

public final class UnavailableReason extends Enum {
    private static final qm1 $ENTRIES;
    private static final UnavailableReason[] $VALUES;
    public static final UnavailableReason ERROR;
    public static final UnavailableReason NOT_FLEXIBLE;
    public static final UnavailableReason NO_PLAY;
    public static final UnavailableReason NO_UPDATE;

    private static final UnavailableReason[] $values() {
        return v0;
    }

    static <clinit>() {
        new UnavailableReason("NO_UPDATE", 0);
        NO_UPDATE = new UnavailableReason(..);
        new UnavailableReason("NOT_FLEXIBLE", 1);
        NOT_FLEXIBLE = new UnavailableReason(..);
        new UnavailableReason("NO_PLAY", 2);
        NO_PLAY = new UnavailableReason(..);
        new UnavailableReason("ERROR", 3);
        ERROR = new UnavailableReason(..);
        UnavailableReason.$values();
        $VALUES = UnavailableReason.$values(..);
        a.a(UnavailableReason.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private UnavailableReason(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return UnavailableReason.$ENTRIES;
    }

    public static UnavailableReason valueOf(String p0) {
        Enum.valueOf(UnavailableReason.class, p0);
        return Enum.valueOf(..);
    }

    public static UnavailableReason[] values() {
        UnavailableReason.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.UpdateGateDecision
// ============================================================
package com.wispr.flowapp.update;

public final class UpdateGateDecision {
    public static final int $stable;
    public static final UpdateGateDecision INSTANCE;

    static <clinit>() {
        new UpdateGateDecision();
        INSTANCE = new UpdateGateDecision(..);
        return;
    }

    private UpdateGateDecision() {
        new Object();
        return;
    }

    public final InAppUpdateState afterFlowResult(InAppUpdateState p0, boolean p1, boolean p2, long p3) {
        p0.getClass();
        Objects.checkIndex(0, 3);
        if (if-nez(p0)) goto L_b;
        return p0;
      L_b:
        if (if-eqz(0)) goto L_16;
        p0.getVersionCode();
      L_16:
        if (if-eqz(InAppUpdateState$Downloading.getVersionCode(..))) goto L_35;
        p0.getVersionCode();
      L_20:
        if (if-eqz(p2)) goto L_28;
        new InAppUpdateState$Failed(p3, v6, InAppUpdateState$Available.getVersionCode(..));
        return new InAppUpdateState$Failed(..);
      L_28:
        if (if-eqz(p1)) goto L_30;
        new InAppUpdateState$Downloading(InAppUpdateState$Available.getVersionCode(..));
        return new InAppUpdateState$Downloading(..);
      L_30:
        new InAppUpdateState$Available(p3, v6, InAppUpdateState$Available.getVersionCode(..));
      L_35:
        return new InAppUpdateState$Available(..);
    }

    public final boolean allowsStart(GhostUpdateArm p0, boolean p1, InAppUpdateState p2) {
        p0.getClass();
        p2.getClass();
        UpdateGateDecision.offersCard(p0, p1, p2);
        return UpdateGateDecision.offersCard(..);
    }

    public final UpdateGateDecision$Completion completion(InAppUpdateState p0, boolean p1) {
        p0.getClass();
        if (if-nez(this)) goto L_a;
        return UpdateGateDecision$Completion.NOT_DOWNLOADED;
      L_a:
        if (if-eqz(p1)) goto L_f;
        return UpdateGateDecision$Completion.DEFER_DICTATION;
      L_f:
        return UpdateGateDecision$Completion.COMPLETE;
    }

    public final boolean offersCard(GhostUpdateArm p0, boolean p1, InAppUpdateState p2) {
        p0.getClass();
        p2.getClass();
        p0.getShowsCard();
        if (if-eqz(GhostUpdateArm.getShowsCard(..))) goto L_16;
        if (if-eqz(p1)) goto L_16;
        p2.isActionable();
        if (if-eqz(InAppUpdateState.isActionable(..))) goto L_16;
        return 1;
      L_16:
        return 0;
    }

    public final boolean offersNotificationAction(GhostUpdateArm p0, boolean p1, InAppUpdateState p2) {
        p0.getClass();
        p2.getClass();
        p0.getShowsNotificationAction();
        if (if-eqz(GhostUpdateArm.getShowsNotificationAction(..))) goto L_16;
        if (if-eqz(p1)) goto L_16;
        p2.isActionable();
        if (if-eqz(InAppUpdateState.isActionable(..))) goto L_16;
        return 1;
      L_16:
        return 0;
    }

    public final UpdateGateDecision$Check shouldCheck(GhostUpdateArm p0, boolean p1, InAppUpdateState p2, long p3, long p4, boolean p5) {
        p0.getClass();
        p2.getClass();
        if (if-ne(p0, GhostUpdateArm.OFF)) goto L_d;
        return UpdateGateDecision$Check.SKIP_ARM_OFF;
      L_d:
        if (if-nez(p1)) goto L_12;
        return UpdateGateDecision$Check.SKIP_NOT_GHOST;
      L_12:
        if (if-eqz(p5)) goto L_17;
        return UpdateGateDecision$Check.SKIP_IN_FLIGHT;
      L_17:
        if (if-nez(UpdateGateDecision$Check.SKIP_IN_FLIGHT)) goto L_47;
        if (if-eqz(UpdateGateDecision$Check.SKIP_IN_FLIGHT)) goto L_20;
      L_20:
        if (if-eqz(UpdateGateDecision$Check.SKIP_IN_FLIGHT)) goto L_32;
        p2.getReason();
        if (if-ne(InAppUpdateState$Unavailable.getReason(..), UnavailableReason.NO_PLAY)) goto L_32;
        return UpdateGateDecision$Check.SKIP_NO_PLAY;
      L_32:
        p2.getCheckedAtMs();
        if (if-eqz(InAppUpdateState.getCheckedAtMs(..))) goto L_44;
        InAppUpdateState.getCheckedAtMs(..).longValue();
        if (if-gez(Number.longValue(..))) goto L_44;
        return UpdateGateDecision$Check.SKIP_FRESH;
      L_44:
        return UpdateGateDecision$Check.CHECK;
      L_47:
        return UpdateGateDecision$Check.SKIP_FLOW_ACTIVE;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$Available
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$Available {
    public static final int $stable;
    private final long checkedAtMs;
    private final int versionCode;

    public InAppUpdateState$Available(long p0, int p1) {
        new Object();
        checkedAtMs = p0;
        versionCode = p1;
        return;
    }

    public static InAppUpdateState$Available copy$default(InAppUpdateState$Available p0, long p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(checkedAtMs, v2, versionCode);
        return InAppUpdateState$Available.copy(..);
    }

    public final long component1() {
        return checkedAtMs;
    }

    public final int component2() {
        return versionCode;
    }

    public final InAppUpdateState$Available copy(long p0, int p1) {
        new InAppUpdateState$Available(p0, v2, p1);
        return new InAppUpdateState$Available(..);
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
        if (if-eq(versionCode, versionCode)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public Long getCheckedAtMs() {
        Long.valueOf(checkedAtMs, v1);
        return Long.valueOf(..);
    }

    public final int getVersionCode() {
        return versionCode;
    }

    public int hashCode() {
        Long.hashCode(checkedAtMs, v1);
        Integer.hashCode(versionCode);
        return Integer.hashCode(..);
    }

    public boolean isActionable() {
        return 1;
    }

    public String toString() {
        new StringBuilder("Available(checkedAtMs=");
        new StringBuilder(..).append(checkedAtMs, v1);
        new StringBuilder(..).append(", versionCode=");
        new StringBuilder(..).append(versionCode);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$DefaultImpls
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$DefaultImpls {
    public static Long getCheckedAtMs(InAppUpdateState p0) {
        InAppUpdateState.access$getCheckedAtMs$jd(p0);
        return InAppUpdateState.access$getCheckedAtMs$jd(..);
    }

    public static boolean isActionable(InAppUpdateState p0) {
        InAppUpdateState.access$isActionable$jd(p0);
        return InAppUpdateState.access$isActionable$jd(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$Downloaded
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$Downloaded {
    public static final int $stable;
    private final int versionCode;

    public InAppUpdateState$Downloaded(int p0) {
        new Object();
        versionCode = p0;
        return;
    }

    public static InAppUpdateState$Downloaded copy$default(InAppUpdateState$Downloaded p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(versionCode);
        return InAppUpdateState$Downloaded.copy(..);
    }

    public final int component1() {
        return versionCode;
    }

    public final InAppUpdateState$Downloaded copy(int p0) {
        new InAppUpdateState$Downloaded(p0);
        return new InAppUpdateState$Downloaded(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(versionCode, versionCode)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public Long getCheckedAtMs() {
        InAppUpdateState.getCheckedAtMs();
        return InAppUpdateState.getCheckedAtMs(..);
    }

    public final int getVersionCode() {
        return versionCode;
    }

    public int hashCode() {
        Integer.hashCode(versionCode);
        return Integer.hashCode(..);
    }

    public boolean isActionable() {
        return 1;
    }

    public String toString() {
        sx2.i(versionCode, "Downloaded(versionCode=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$Downloading
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$Downloading {
    public static final int $stable;
    private final int versionCode;

    public InAppUpdateState$Downloading(int p0) {
        new Object();
        versionCode = p0;
        return;
    }

    public static InAppUpdateState$Downloading copy$default(InAppUpdateState$Downloading p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(versionCode);
        return InAppUpdateState$Downloading.copy(..);
    }

    public final int component1() {
        return versionCode;
    }

    public final InAppUpdateState$Downloading copy(int p0) {
        new InAppUpdateState$Downloading(p0);
        return new InAppUpdateState$Downloading(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(versionCode, versionCode)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public Long getCheckedAtMs() {
        InAppUpdateState.getCheckedAtMs();
        return InAppUpdateState.getCheckedAtMs(..);
    }

    public final int getVersionCode() {
        return versionCode;
    }

    public int hashCode() {
        Integer.hashCode(versionCode);
        return Integer.hashCode(..);
    }

    public boolean isActionable() {
        return 1;
    }

    public String toString() {
        sx2.i(versionCode, "Downloading(versionCode=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$Failed
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$Failed {
    public static final int $stable;
    private final long checkedAtMs;
    private final int versionCode;

    public InAppUpdateState$Failed(long p0, int p1) {
        new Object();
        checkedAtMs = p0;
        versionCode = p1;
        return;
    }

    public static InAppUpdateState$Failed copy$default(InAppUpdateState$Failed p0, long p1, int p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(checkedAtMs, v2, versionCode);
        return InAppUpdateState$Failed.copy(..);
    }

    public final long component1() {
        return checkedAtMs;
    }

    public final int component2() {
        return versionCode;
    }

    public final InAppUpdateState$Failed copy(long p0, int p1) {
        new InAppUpdateState$Failed(p0, v2, p1);
        return new InAppUpdateState$Failed(..);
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
        if (if-eq(versionCode, versionCode)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public Long getCheckedAtMs() {
        Long.valueOf(checkedAtMs, v1);
        return Long.valueOf(..);
    }

    public final int getVersionCode() {
        return versionCode;
    }

    public int hashCode() {
        Long.hashCode(checkedAtMs, v1);
        Integer.hashCode(versionCode);
        return Integer.hashCode(..);
    }

    public boolean isActionable() {
        InAppUpdateState.isActionable();
        return InAppUpdateState.isActionable(..);
    }

    public String toString() {
        new StringBuilder("Failed(checkedAtMs=");
        new StringBuilder(..).append(checkedAtMs, v1);
        new StringBuilder(..).append(", versionCode=");
        new StringBuilder(..).append(versionCode);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$Unavailable
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$Unavailable {
    public static final int $stable;
    private final long checkedAtMs;
    private final UnavailableReason reason;

    public InAppUpdateState$Unavailable(long p0, UnavailableReason p1) {
        p1.getClass();
        new Object();
        checkedAtMs = p0;
        reason = p1;
        return;
    }

    public static InAppUpdateState$Unavailable copy$default(InAppUpdateState$Unavailable p0, long p1, UnavailableReason p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(checkedAtMs, v2, reason);
        return InAppUpdateState$Unavailable.copy(..);
    }

    public final long component1() {
        return checkedAtMs;
    }

    public final UnavailableReason component2() {
        return reason;
    }

    public final InAppUpdateState$Unavailable copy(long p0, UnavailableReason p1) {
        p1.getClass();
        new InAppUpdateState$Unavailable(p0, v2, p1);
        return new InAppUpdateState$Unavailable(..);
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
        if (if-eq(reason, reason)) goto L_1c;
        return 0;
      L_1c:
        return 1;
    }

    public Long getCheckedAtMs() {
        Long.valueOf(checkedAtMs, v1);
        return Long.valueOf(..);
    }

    public final UnavailableReason getReason() {
        return reason;
    }

    public int hashCode() {
        Long.hashCode(checkedAtMs, v1);
        reason.hashCode();
        return Object.hashCode(..);
    }

    public boolean isActionable() {
        InAppUpdateState.isActionable();
        return InAppUpdateState.isActionable(..);
    }

    public String toString() {
        new StringBuilder("Unavailable(checkedAtMs=");
        new StringBuilder(..).append(checkedAtMs, v1);
        new StringBuilder(..).append(", reason=");
        new StringBuilder(..).append(reason);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.InAppUpdateState$Unknown
// ============================================================
package com.wispr.flowapp.update;

public final class InAppUpdateState$Unknown {
    public static final int $stable;
    public static final InAppUpdateState$Unknown INSTANCE;

    static <clinit>() {
        new InAppUpdateState$Unknown();
        INSTANCE = new InAppUpdateState$Unknown(..);
        return;
    }

    private InAppUpdateState$Unknown() {
        new Object();
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(this)) goto L_a;
        return 0;
      L_a:
        return 1;
    }

    public Long getCheckedAtMs() {
        InAppUpdateState.getCheckedAtMs();
        return InAppUpdateState.getCheckedAtMs(..);
    }

    public int hashCode() {
        return 1855474714;
    }

    public boolean isActionable() {
        InAppUpdateState.isActionable();
        return InAppUpdateState.isActionable(..);
    }

    public String toString() {
        return "Unknown";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.UpdateGateDecision$Check
// ============================================================
package com.wispr.flowapp.update;

public final class UpdateGateDecision$Check extends Enum {
    private static final qm1 $ENTRIES;
    private static final UpdateGateDecision$Check[] $VALUES;
    public static final UpdateGateDecision$Check CHECK;
    public static final UpdateGateDecision$Check SKIP_ARM_OFF;
    public static final UpdateGateDecision$Check SKIP_FLOW_ACTIVE;
    public static final UpdateGateDecision$Check SKIP_FRESH;
    public static final UpdateGateDecision$Check SKIP_IN_FLIGHT;
    public static final UpdateGateDecision$Check SKIP_NOT_GHOST;
    public static final UpdateGateDecision$Check SKIP_NO_PLAY;

    private static final UpdateGateDecision$Check[] $values() {
        return v0;
    }

    static <clinit>() {
        new UpdateGateDecision$Check("CHECK", 0);
        CHECK = new UpdateGateDecision$Check(..);
        new UpdateGateDecision$Check("SKIP_ARM_OFF", 1);
        SKIP_ARM_OFF = new UpdateGateDecision$Check(..);
        new UpdateGateDecision$Check("SKIP_NOT_GHOST", 2);
        SKIP_NOT_GHOST = new UpdateGateDecision$Check(..);
        new UpdateGateDecision$Check("SKIP_IN_FLIGHT", 3);
        SKIP_IN_FLIGHT = new UpdateGateDecision$Check(..);
        new UpdateGateDecision$Check("SKIP_FLOW_ACTIVE", 4);
        SKIP_FLOW_ACTIVE = new UpdateGateDecision$Check(..);
        new UpdateGateDecision$Check("SKIP_NO_PLAY", 5);
        SKIP_NO_PLAY = new UpdateGateDecision$Check(..);
        new UpdateGateDecision$Check("SKIP_FRESH", 6);
        SKIP_FRESH = new UpdateGateDecision$Check(..);
        UpdateGateDecision$Check.$values();
        $VALUES = UpdateGateDecision$Check.$values(..);
        a.a(UpdateGateDecision$Check.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private UpdateGateDecision$Check(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return UpdateGateDecision$Check.$ENTRIES;
    }

    public static UpdateGateDecision$Check valueOf(String p0) {
        Enum.valueOf(UpdateGateDecision$Check.class, p0);
        return Enum.valueOf(..);
    }

    public static UpdateGateDecision$Check[] values() {
        UpdateGateDecision$Check.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.update.UpdateGateDecision$Completion
// ============================================================
package com.wispr.flowapp.update;

public final class UpdateGateDecision$Completion extends Enum {
    private static final qm1 $ENTRIES;
    private static final UpdateGateDecision$Completion[] $VALUES;
    public static final UpdateGateDecision$Completion COMPLETE;
    public static final UpdateGateDecision$Completion DEFER_DICTATION;
    public static final UpdateGateDecision$Completion NOT_DOWNLOADED;

    private static final UpdateGateDecision$Completion[] $values() {
        return v0;
    }

    static <clinit>() {
        new UpdateGateDecision$Completion("COMPLETE", 0);
        COMPLETE = new UpdateGateDecision$Completion(..);
        new UpdateGateDecision$Completion("DEFER_DICTATION", 1);
        DEFER_DICTATION = new UpdateGateDecision$Completion(..);
        new UpdateGateDecision$Completion("NOT_DOWNLOADED", 2);
        NOT_DOWNLOADED = new UpdateGateDecision$Completion(..);
        UpdateGateDecision$Completion.$values();
        $VALUES = UpdateGateDecision$Completion.$values(..);
        a.a(UpdateGateDecision$Completion.$values(..));
        $ENTRIES = a.a(..);
        return;
    }

    private UpdateGateDecision$Completion(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static qm1 getEntries() {
        return UpdateGateDecision$Completion.$ENTRIES;
    }

    public static UpdateGateDecision$Completion valueOf(String p0) {
        Enum.valueOf(UpdateGateDecision$Completion.class, p0);
        return Enum.valueOf(..);
    }

    public static UpdateGateDecision$Completion[] values() {
        Object.clone();
        return Object.clone(..);
    }

}

