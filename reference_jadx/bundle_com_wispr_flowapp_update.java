
// ===== FILE: com/wispr/flowapp/update/InAppUpdateGate.java =====
package com.wispr.flowapp.update;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.appupdate.AppUpdateOptions;
import com.google.android.play.core.install.InstallException;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.wispr.analytics.MultiArmFlagReader;
import com.wispr.data.experiment.GhostRecoveryConfigKt;
import com.wispr.data.experiment.GhostUpdateArm;
import com.wispr.data.update.PostUpdateDetector;
import com.wispr.flowapp.sentry.JourneyOutcome;
import com.wispr.flowapp.update.InAppUpdateState;
import com.wispr.flowapp.update.UpdateGateDecision;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.AbstractC3388l8;
import p000.cd2;
import p000.fm2;
import p000.ln0;
import p000.sp1;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\r2\u000e\u0010\u001a\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010$H\u0007¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\bH\u0007¢\u0006\u0004\b.\u0010\fJ\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\"H\u0007¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\r058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\r088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006J"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateGate;", "", "Landroid/content/Context;", "context", "Lcom/wispr/data/update/PostUpdateDetector;", "postUpdateDetector", "<init>", "(Landroid/content/Context;Lcom/wispr/data/update/PostUpdateDetector;)V", "", "versionCode", "", "onCompleteRefused", "(I)V", "Lcom/wispr/flowapp/update/InAppUpdateState;", "next", "publish", "(Lcom/wispr/flowapp/update/InAppUpdateState;)V", "registerInstallListener", "unregisterInstallListener", "()V", "Lcom/google/android/play/core/appupdate/AppUpdateInfo;", "info", "classify", "(Lcom/google/android/play/core/appupdate/AppUpdateInfo;)Lcom/wispr/flowapp/update/InAppUpdateState;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", JourneyOutcome.FAILURE, "(Ljava/lang/Exception;)Lcom/wispr/flowapp/update/InAppUpdateState;", "", "now", "()J", "Lcom/wispr/analytics/MultiArmFlagReader$Resolved;", "resolved", "", "ghost", "Lkotlin/Function1;", "onResult", "check", "(Lcom/wispr/analytics/MultiArmFlagReader$Resolved;ZLkotlin/jvm/functions/Function1;)Z", "Ll8;", "Ljq2;", "launcher", "startFlexibleFlow", "(Ll8;)V", "resultCode", "onFlowResult", "dictationActive", "Lcom/wispr/flowapp/update/UpdateGateDecision$Completion;", "completeUpdate", "(Z)Lcom/wispr/flowapp/update/UpdateGateDecision$Completion;", "Landroid/content/Context;", "Lcom/wispr/data/update/PostUpdateDetector;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "checkInFlight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "startInFlight", "Lcom/google/android/play/core/appupdate/AppUpdateManager;", "manager$delegate", "Ly63;", "getManager", "()Lcom/google/android/play/core/appupdate/AppUpdateManager;", "manager", "Lcom/google/android/play/core/install/InstallStateUpdatedListener;", "installListener", "Lcom/google/android/play/core/install/InstallStateUpdatedListener;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InAppUpdateGate {
    public static final int $stable = 8;
    private final MutableStateFlow<InAppUpdateState> _state;
    private final AtomicBoolean checkInFlight;
    private final Context context;
    private InstallStateUpdatedListener installListener;

    /* renamed from: manager$delegate, reason: from kotlin metadata */
    private final y63 manager;
    private final PostUpdateDetector postUpdateDetector;
    private final AtomicBoolean startInFlight;
    private final StateFlow<InAppUpdateState> state;

    public InAppUpdateGate(Context context, PostUpdateDetector postUpdateDetector) {
        context.getClass();
        postUpdateDetector.getClass();
        this.context = context;
        this.postUpdateDetector = postUpdateDetector;
        MutableStateFlow<InAppUpdateState> m15518a = StateFlowKt.m15518a(InAppUpdateState.Unknown.INSTANCE);
        this._state = m15518a;
        this.state = FlowKt.m15459b(m15518a);
        this.checkInFlight = new AtomicBoolean(false);
        this.startInFlight = new AtomicBoolean(false);
        cd2 cd2Var = new cd2(4);
        cd2Var.f8606e = this;
        VarHandle.storeStoreFence();
        this.manager = C3243a.m14746b(cd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean check$default(InAppUpdateGate inAppUpdateGate, MultiArmFlagReader.Resolved resolved, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return inAppUpdateGate.check(resolved, z, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void check$lambda$0(InAppUpdateGate inAppUpdateGate, Function1 function1, Task task) {
        task.getClass();
        inAppUpdateGate.checkInFlight.set(false);
        InAppUpdateState classify = task.isSuccessful() ? inAppUpdateGate.classify((AppUpdateInfo) task.getResult()) : inAppUpdateGate.failure(task.getException());
        inAppUpdateGate.publish(classify);
        if (function1 != null) {
            function1.invoke(classify);
        }
    }

    private final InAppUpdateState classify(AppUpdateInfo info) {
        if (info == null) {
            return new InAppUpdateState.Unavailable(now(), UnavailableReason.ERROR);
        }
        int availableVersionCode = info.availableVersionCode();
        int installStatus = info.installStatus();
        return installStatus == 11 ? new InAppUpdateState.Downloaded(availableVersionCode) : (installStatus == 2 || installStatus == 1) ? new InAppUpdateState.Downloading(availableVersionCode) : info.updateAvailability() != 2 ? new InAppUpdateState.Unavailable(now(), UnavailableReason.NO_UPDATE) : !info.isUpdateTypeAllowed(0) ? new InAppUpdateState.Unavailable(now(), UnavailableReason.NOT_FLEXIBLE) : new InAppUpdateState.Available(now(), availableVersionCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void completeUpdate$lambda$0(InAppUpdateGate inAppUpdateGate, int i, Exception exc) {
        exc.getClass();
        FlowLoggerKt.logw("InAppUpdateGate", "completeUpdate failed", (Throwable) exc);
        inAppUpdateGate.onCompleteRefused(i);
    }

    private final InAppUpdateState failure(Exception e) {
        UnavailableReason unavailableReason = e instanceof InstallException ? UnavailableReason.NO_PLAY : UnavailableReason.ERROR;
        FlowLoggerKt.logw("InAppUpdateGate", "appUpdateInfo failed: reason=" + unavailableReason, (Throwable) e);
        return new InAppUpdateState.Unavailable(now(), unavailableReason);
    }

    private final AppUpdateManager getManager() {
        Object f27288d = this.manager.getF27288d();
        f27288d.getClass();
        return (AppUpdateManager) f27288d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppUpdateManager manager_delegate$lambda$0(InAppUpdateGate inAppUpdateGate) {
        return AppUpdateManagerFactory.create(inAppUpdateGate.context);
    }

    private final long now() {
        return SystemClock.elapsedRealtime();
    }

    private final void onCompleteRefused(int versionCode) {
        this.postUpdateDetector.clearInAppUpdateMarker();
        publish(new InAppUpdateState.Failed(now(), versionCode));
    }

    private final void publish(InAppUpdateState next) {
        this._state.setValue(next);
        if (next instanceof InAppUpdateState.Downloading) {
            registerInstallListener(((InAppUpdateState.Downloading) next).getVersionCode());
        } else {
            unregisterInstallListener();
        }
    }

    private final void registerInstallListener(int versionCode) {
        if (this.installListener != null) {
            return;
        }
        fm2 fm2Var = new fm2();
        fm2Var.f18235a = this;
        fm2Var.f18236b = versionCode;
        VarHandle.storeStoreFence();
        this.installListener = fm2Var;
        try {
            getManager().registerListener(fm2Var);
        } catch (Throwable th) {
            this.installListener = null;
            FlowLoggerKt.logw("InAppUpdateGate", "registerListener threw", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerInstallListener$lambda$0(InAppUpdateGate inAppUpdateGate, int i, InstallState installState) {
        installState.getClass();
        int installStatus = installState.installStatus();
        if (installStatus == 4) {
            inAppUpdateGate.unregisterInstallListener();
            return;
        }
        if (installStatus == 5) {
            inAppUpdateGate.publish(new InAppUpdateState.Failed(inAppUpdateGate.now(), i));
            return;
        }
        if (installStatus == 6) {
            inAppUpdateGate.publish(new InAppUpdateState.Available(inAppUpdateGate.now(), i));
        } else {
            if (installStatus != 11) {
                return;
            }
            inAppUpdateGate.postUpdateDetector.recordInAppUpdateDownloaded(i);
            inAppUpdateGate.publish(new InAppUpdateState.Downloaded(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startFlexibleFlow$lambda$0(InAppUpdateGate inAppUpdateGate, AbstractC3388l8 abstractC3388l8, Task task) {
        task.getClass();
        boolean z = false;
        inAppUpdateGate.startInFlight.set(false);
        Task task2 = task.isSuccessful() ? task : null;
        AppUpdateInfo appUpdateInfo = task2 != null ? (AppUpdateInfo) task2.getResult() : null;
        InAppUpdateState failure = appUpdateInfo == null ? inAppUpdateGate.failure(task.getException()) : inAppUpdateGate.classify(appUpdateInfo);
        if (appUpdateInfo == null || !(failure instanceof InAppUpdateState.Available)) {
            inAppUpdateGate.publish(failure);
            return;
        }
        InAppUpdateState.Available available = (InAppUpdateState.Available) failure;
        inAppUpdateGate.publish(new InAppUpdateState.Downloading(available.getVersionCode()));
        try {
            z = inAppUpdateGate.getManager().startUpdateFlowForResult(appUpdateInfo, abstractC3388l8, AppUpdateOptions.newBuilder(0).build());
        } catch (Throwable th) {
            FlowLoggerKt.logw("InAppUpdateGate", "startUpdateFlowForResult threw", th);
        }
        if (z) {
            return;
        }
        inAppUpdateGate.publish(new InAppUpdateState.Failed(inAppUpdateGate.now(), available.getVersionCode()));
    }

    private final void unregisterInstallListener() {
        InstallStateUpdatedListener installStateUpdatedListener = this.installListener;
        if (installStateUpdatedListener == null) {
            return;
        }
        this.installListener = null;
        try {
            getManager().unregisterListener(installStateUpdatedListener);
        } catch (Throwable th) {
            FlowLoggerKt.logw("InAppUpdateGate", "unregisterListener threw", th);
        }
    }

    public final boolean check(MultiArmFlagReader.Resolved resolved, boolean ghost, Function1<? super InAppUpdateState, Unit> onResult) {
        resolved.getClass();
        UpdateGateDecision.Check shouldCheck = UpdateGateDecision.INSTANCE.shouldCheck(GhostUpdateArm.INSTANCE.fromVariant(resolved.getVariant()), ghost, (InAppUpdateState) this._state.getValue(), now(), GhostRecoveryConfigKt.parseGhostUpdateConfig(resolved.getPayload()).getCheckTtlHours() * 3600000, this.checkInFlight.get());
        if (shouldCheck != UpdateGateDecision.Check.CHECK) {
            FlowLoggerKt.logd("InAppUpdateGate", "check skipped: " + shouldCheck);
            return false;
        }
        if (!this.checkInFlight.compareAndSet(false, true)) {
            return false;
        }
        try {
            Task<AppUpdateInfo> appUpdateInfo = getManager().getAppUpdateInfo();
            appUpdateInfo.getClass();
            ln0 ln0Var = new ln0(8);
            ln0Var.f30364e = this;
            ln0Var.f30365i = onResult;
            VarHandle.storeStoreFence();
            appUpdateInfo.addOnCompleteListener(ln0Var);
            return true;
        } catch (Throwable th) {
            this.checkInFlight.set(false);
            FlowLoggerKt.logw("InAppUpdateGate", "appUpdateInfo threw", th);
            publish(new InAppUpdateState.Unavailable(now(), UnavailableReason.NO_PLAY));
            return false;
        }
    }

    public final UpdateGateDecision.Completion completeUpdate(boolean dictationActive) {
        Task<Void> task;
        UpdateGateDecision.Completion completion = UpdateGateDecision.INSTANCE.completion((InAppUpdateState) this._state.getValue(), dictationActive);
        if (completion != UpdateGateDecision.Completion.COMPLETE) {
            return completion;
        }
        Object value = this._state.getValue();
        value.getClass();
        int versionCode = ((InAppUpdateState.Downloaded) value).getVersionCode();
        this.postUpdateDetector.recordInAppUpdateDownloaded(versionCode);
        try {
            task = getManager().completeUpdate();
        } catch (Throwable th) {
            FlowLoggerKt.logw("InAppUpdateGate", "completeUpdate threw", th);
            task = null;
        }
        if (task == null) {
            onCompleteRefused(versionCode);
            return completion;
        }
        sp1 sp1Var = new sp1();
        sp1Var.f37814e = this;
        sp1Var.f37813d = versionCode;
        VarHandle.storeStoreFence();
        task.addOnFailureListener(sp1Var);
        return completion;
    }

    public final StateFlow<InAppUpdateState> getState() {
        return this.state;
    }

    public final void onFlowResult(int resultCode) {
        publish(UpdateGateDecision.INSTANCE.afterFlowResult((InAppUpdateState) this._state.getValue(), resultCode == -1, resultCode == 1, now()));
    }

    public final void startFlexibleFlow(AbstractC3388l8 launcher) {
        launcher.getClass();
        if (this.startInFlight.compareAndSet(false, true)) {
            try {
                Task<AppUpdateInfo> appUpdateInfo = getManager().getAppUpdateInfo();
                appUpdateInfo.getClass();
                ln0 ln0Var = new ln0(7);
                ln0Var.f30364e = this;
                ln0Var.f30365i = launcher;
                VarHandle.storeStoreFence();
                appUpdateInfo.addOnCompleteListener(ln0Var);
            } catch (Throwable th) {
                this.startInFlight.set(false);
                FlowLoggerKt.logw("InAppUpdateGate", "appUpdateInfo threw before start", th);
                publish(new InAppUpdateState.Unavailable(now(), UnavailableReason.NO_PLAY));
            }
        }
    }
}

// ===== FILE: com/wispr/flowapp/update/InAppUpdateGateKt.java =====
package com.wispr.flowapp.update;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m14736d2 = {"TAG", "", "HOUR_MS", "", "app"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InAppUpdateGateKt {
    private static final long HOUR_MS = 3600000;
    private static final String TAG = "InAppUpdateGate";
}

// ===== FILE: com/wispr/flowapp/update/InAppUpdateGate_Factory.java =====
package com.wispr.flowapp.update;

import android.content.Context;
import com.wispr.data.update.PostUpdateDetector;
import p000.xw4;

/* loaded from: classes2.dex */
public final class InAppUpdateGate_Factory implements xw4 {
    private final xw4 contextProvider;
    private final xw4 postUpdateDetectorProvider;

    private InAppUpdateGate_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.contextProvider = xw4Var;
        this.postUpdateDetectorProvider = xw4Var2;
    }

    public static InAppUpdateGate_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new InAppUpdateGate_Factory(xw4Var, xw4Var2);
    }

    public static InAppUpdateGate newInstance(Context context, PostUpdateDetector postUpdateDetector) {
        return new InAppUpdateGate(context, postUpdateDetector);
    }

    @Override // p000.yw4
    public InAppUpdateGate get() {
        return newInstance((Context) this.contextProvider.get(), (PostUpdateDetector) this.postUpdateDetectorProvider.get());
    }
}

// ===== FILE: com/wispr/flowapp/update/InAppUpdateState.java =====
package com.wispr.flowapp.update;

import kotlin.Metadata;
import p000.sx2;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\t\n\u000b\f\r\u000eR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState;", "", "checkedAtMs", "", "getCheckedAtMs", "()Ljava/lang/Long;", "isActionable", "", "()Z", "Unknown", "Unavailable", "Available", "Downloading", "Downloaded", "Failed", "Lcom/wispr/flowapp/update/InAppUpdateState$Available;", "Lcom/wispr/flowapp/update/InAppUpdateState$Downloaded;", "Lcom/wispr/flowapp/update/InAppUpdateState$Downloading;", "Lcom/wispr/flowapp/update/InAppUpdateState$Failed;", "Lcom/wispr/flowapp/update/InAppUpdateState$Unavailable;", "Lcom/wispr/flowapp/update/InAppUpdateState$Unknown;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public interface InAppUpdateState {

    @Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState$Available;", "Lcom/wispr/flowapp/update/InAppUpdateState;", "checkedAtMs", "", "versionCode", "", "<init>", "(JI)V", "getCheckedAtMs", "()Ljava/lang/Long;", "getVersionCode", "()I", "isActionable", "", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Available implements InAppUpdateState {
        public static final int $stable = 0;
        private final long checkedAtMs;
        private final int versionCode;

        public Available(long j, int i) {
            this.checkedAtMs = j;
            this.versionCode = i;
        }

        public static /* synthetic */ Available copy$default(Available available, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = available.checkedAtMs;
            }
            if ((i2 & 2) != 0) {
                i = available.versionCode;
            }
            return available.copy(j, i);
        }

        /* renamed from: component1, reason: from getter */
        public final long getCheckedAtMs() {
            return this.checkedAtMs;
        }

        /* renamed from: component2, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        public final Available copy(long checkedAtMs, int versionCode) {
            return new Available(checkedAtMs, versionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Available)) {
                return false;
            }
            Available available = (Available) other;
            return this.checkedAtMs == available.checkedAtMs && this.versionCode == available.versionCode;
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public Long getCheckedAtMs() {
            return Long.valueOf(this.checkedAtMs);
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.versionCode) + (Long.hashCode(this.checkedAtMs) * 31);
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public boolean isActionable() {
            return true;
        }

        public String toString() {
            return "Available(checkedAtMs=" + this.checkedAtMs + ", versionCode=" + this.versionCode + ")";
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        public static Long getCheckedAtMs(InAppUpdateState inAppUpdateState) {
            return InAppUpdateState.super.getCheckedAtMs();
        }

        @Deprecated
        public static boolean isActionable(InAppUpdateState inAppUpdateState) {
            return InAppUpdateState.super.isActionable();
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState$Downloaded;", "Lcom/wispr/flowapp/update/InAppUpdateState;", "versionCode", "", "<init>", "(I)V", "getVersionCode", "()I", "isActionable", "", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Downloaded implements InAppUpdateState {
        public static final int $stable = 0;
        private final int versionCode;

        public Downloaded(int i) {
            this.versionCode = i;
        }

        public static /* synthetic */ Downloaded copy$default(Downloaded downloaded, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = downloaded.versionCode;
            }
            return downloaded.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        public final Downloaded copy(int versionCode) {
            return new Downloaded(versionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Downloaded) && this.versionCode == ((Downloaded) other).versionCode;
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public /* bridge */ Long getCheckedAtMs() {
            return super.getCheckedAtMs();
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.versionCode);
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public boolean isActionable() {
            return true;
        }

        public String toString() {
            return sx2.m19177i(this.versionCode, "Downloaded(versionCode=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState$Downloading;", "Lcom/wispr/flowapp/update/InAppUpdateState;", "versionCode", "", "<init>", "(I)V", "getVersionCode", "()I", "isActionable", "", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Downloading implements InAppUpdateState {
        public static final int $stable = 0;
        private final int versionCode;

        public Downloading(int i) {
            this.versionCode = i;
        }

        public static /* synthetic */ Downloading copy$default(Downloading downloading, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = downloading.versionCode;
            }
            return downloading.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        public final Downloading copy(int versionCode) {
            return new Downloading(versionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Downloading) && this.versionCode == ((Downloading) other).versionCode;
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public /* bridge */ Long getCheckedAtMs() {
            return super.getCheckedAtMs();
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.versionCode);
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public boolean isActionable() {
            return true;
        }

        public String toString() {
            return sx2.m19177i(this.versionCode, "Downloading(versionCode=", ")");
        }
    }

    @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState$Failed;", "Lcom/wispr/flowapp/update/InAppUpdateState;", "checkedAtMs", "", "versionCode", "", "<init>", "(JI)V", "getCheckedAtMs", "()Ljava/lang/Long;", "getVersionCode", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Failed implements InAppUpdateState {
        public static final int $stable = 0;
        private final long checkedAtMs;
        private final int versionCode;

        public Failed(long j, int i) {
            this.checkedAtMs = j;
            this.versionCode = i;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = failed.checkedAtMs;
            }
            if ((i2 & 2) != 0) {
                i = failed.versionCode;
            }
            return failed.copy(j, i);
        }

        /* renamed from: component1, reason: from getter */
        public final long getCheckedAtMs() {
            return this.checkedAtMs;
        }

        /* renamed from: component2, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        public final Failed copy(long checkedAtMs, int versionCode) {
            return new Failed(checkedAtMs, versionCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.checkedAtMs == failed.checkedAtMs && this.versionCode == failed.versionCode;
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public Long getCheckedAtMs() {
            return Long.valueOf(this.checkedAtMs);
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public int hashCode() {
            return Integer.hashCode(this.versionCode) + (Long.hashCode(this.checkedAtMs) * 31);
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public /* bridge */ boolean isActionable() {
            return super.isActionable();
        }

        public String toString() {
            return "Failed(checkedAtMs=" + this.checkedAtMs + ", versionCode=" + this.versionCode + ")";
        }
    }

    @Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState$Unavailable;", "Lcom/wispr/flowapp/update/InAppUpdateState;", "checkedAtMs", "", "reason", "Lcom/wispr/flowapp/update/UnavailableReason;", "<init>", "(JLcom/wispr/flowapp/update/UnavailableReason;)V", "getCheckedAtMs", "()Ljava/lang/Long;", "getReason", "()Lcom/wispr/flowapp/update/UnavailableReason;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unavailable implements InAppUpdateState {
        public static final int $stable = 0;
        private final long checkedAtMs;
        private final UnavailableReason reason;

        public Unavailable(long j, UnavailableReason unavailableReason) {
            unavailableReason.getClass();
            this.checkedAtMs = j;
            this.reason = unavailableReason;
        }

        public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, long j, UnavailableReason unavailableReason, int i, Object obj) {
            if ((i & 1) != 0) {
                j = unavailable.checkedAtMs;
            }
            if ((i & 2) != 0) {
                unavailableReason = unavailable.reason;
            }
            return unavailable.copy(j, unavailableReason);
        }

        /* renamed from: component1, reason: from getter */
        public final long getCheckedAtMs() {
            return this.checkedAtMs;
        }

        /* renamed from: component2, reason: from getter */
        public final UnavailableReason getReason() {
            return this.reason;
        }

        public final Unavailable copy(long checkedAtMs, UnavailableReason reason) {
            reason.getClass();
            return new Unavailable(checkedAtMs, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unavailable)) {
                return false;
            }
            Unavailable unavailable = (Unavailable) other;
            return this.checkedAtMs == unavailable.checkedAtMs && this.reason == unavailable.reason;
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public Long getCheckedAtMs() {
            return Long.valueOf(this.checkedAtMs);
        }

        public final UnavailableReason getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode() + (Long.hashCode(this.checkedAtMs) * 31);
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public /* bridge */ boolean isActionable() {
            return super.isActionable();
        }

        public String toString() {
            return "Unavailable(checkedAtMs=" + this.checkedAtMs + ", reason=" + this.reason + ")";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/update/InAppUpdateState$Unknown;", "Lcom/wispr/flowapp/update/InAppUpdateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unknown implements InAppUpdateState {
        public static final int $stable = 0;
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unknown);
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public /* bridge */ Long getCheckedAtMs() {
            return super.getCheckedAtMs();
        }

        public int hashCode() {
            return 1855474714;
        }

        @Override // com.wispr.flowapp.update.InAppUpdateState
        public /* bridge */ boolean isActionable() {
            return super.isActionable();
        }

        public String toString() {
            return "Unknown";
        }
    }

    default Long getCheckedAtMs() {
        return null;
    }

    default boolean isActionable() {
        return false;
    }
}

// ===== FILE: com/wispr/flowapp/update/UnavailableReason.java =====
package com.wispr.flowapp.update;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/update/UnavailableReason;", "", "<init>", "(Ljava/lang/String;I)V", "NO_UPDATE", "NOT_FLEXIBLE", "NO_PLAY", "ERROR", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class UnavailableReason {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ UnavailableReason[] $VALUES;
    public static final UnavailableReason NO_UPDATE = new UnavailableReason("NO_UPDATE", 0);
    public static final UnavailableReason NOT_FLEXIBLE = new UnavailableReason("NOT_FLEXIBLE", 1);
    public static final UnavailableReason NO_PLAY = new UnavailableReason("NO_PLAY", 2);
    public static final UnavailableReason ERROR = new UnavailableReason("ERROR", 3);

    private static final /* synthetic */ UnavailableReason[] $values() {
        return new UnavailableReason[]{NO_UPDATE, NOT_FLEXIBLE, NO_PLAY, ERROR};
    }

    static {
        UnavailableReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private UnavailableReason(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static UnavailableReason valueOf(String str) {
        return (UnavailableReason) Enum.valueOf(UnavailableReason.class, str);
    }

    public static UnavailableReason[] values() {
        return (UnavailableReason[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/flowapp/update/UpdateGateDecision.java =====
package com.wispr.flowapp.update;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.experiment.GhostUpdateArm;
import com.wispr.flowapp.update.InAppUpdateState;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

@Metadata(m14735d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tJ\u001e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tJ&\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/update/UpdateGateDecision;", "", "<init>", "()V", "shouldCheck", "Lcom/wispr/flowapp/update/UpdateGateDecision$Check;", AuthSignalTelemetry.C1705a.f11507e, "Lcom/wispr/data/experiment/GhostUpdateArm;", "ghost", "", "state", "Lcom/wispr/flowapp/update/InAppUpdateState;", "nowMs", "", "ttlMs", "inFlight", "offersCard", "offersNotificationAction", "allowsStart", "completion", "Lcom/wispr/flowapp/update/UpdateGateDecision$Completion;", "dictationActive", "afterFlowResult", "accepted", "failed", "Check", "Completion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class UpdateGateDecision {
    public static final int $stable = 0;
    public static final UpdateGateDecision INSTANCE = new UpdateGateDecision();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/flowapp/update/UpdateGateDecision$Check;", "", "<init>", "(Ljava/lang/String;I)V", "CHECK", "SKIP_ARM_OFF", "SKIP_NOT_GHOST", "SKIP_IN_FLIGHT", "SKIP_FLOW_ACTIVE", "SKIP_NO_PLAY", "SKIP_FRESH", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Check {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Check[] $VALUES;
        public static final Check CHECK = new Check("CHECK", 0);
        public static final Check SKIP_ARM_OFF = new Check("SKIP_ARM_OFF", 1);
        public static final Check SKIP_NOT_GHOST = new Check("SKIP_NOT_GHOST", 2);
        public static final Check SKIP_IN_FLIGHT = new Check("SKIP_IN_FLIGHT", 3);
        public static final Check SKIP_FLOW_ACTIVE = new Check("SKIP_FLOW_ACTIVE", 4);
        public static final Check SKIP_NO_PLAY = new Check("SKIP_NO_PLAY", 5);
        public static final Check SKIP_FRESH = new Check("SKIP_FRESH", 6);

        private static final /* synthetic */ Check[] $values() {
            return new Check[]{CHECK, SKIP_ARM_OFF, SKIP_NOT_GHOST, SKIP_IN_FLIGHT, SKIP_FLOW_ACTIVE, SKIP_NO_PLAY, SKIP_FRESH};
        }

        static {
            Check[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Check(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Check valueOf(String str) {
            return (Check) Enum.valueOf(Check.class, str);
        }

        public static Check[] values() {
            return (Check[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/flowapp/update/UpdateGateDecision$Completion;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETE", "DEFER_DICTATION", "NOT_DOWNLOADED", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Completion {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ Completion[] $VALUES;
        public static final Completion COMPLETE = new Completion("COMPLETE", 0);
        public static final Completion DEFER_DICTATION = new Completion("DEFER_DICTATION", 1);
        public static final Completion NOT_DOWNLOADED = new Completion("NOT_DOWNLOADED", 2);

        private static final /* synthetic */ Completion[] $values() {
            return new Completion[]{COMPLETE, DEFER_DICTATION, NOT_DOWNLOADED};
        }

        static {
            Completion[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private Completion(String str, int i) {
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static Completion valueOf(String str) {
            return (Completion) Enum.valueOf(Completion.class, str);
        }

        public static Completion[] values() {
            return (Completion[]) $VALUES.clone();
        }
    }

    private UpdateGateDecision() {
    }

    public final InAppUpdateState afterFlowResult(InAppUpdateState state, boolean accepted, boolean failed, long nowMs) {
        int versionCode;
        state.getClass();
        Objects.checkIndex(0, 3);
        if (state == null) {
            return state;
        }
        if (state instanceof InAppUpdateState.Downloading) {
            versionCode = ((InAppUpdateState.Downloading) state).getVersionCode();
        } else {
            if (!(state instanceof InAppUpdateState.Available)) {
                return state;
            }
            versionCode = ((InAppUpdateState.Available) state).getVersionCode();
        }
        return failed ? new InAppUpdateState.Failed(nowMs, versionCode) : accepted ? new InAppUpdateState.Downloading(versionCode) : new InAppUpdateState.Available(nowMs, versionCode);
    }

    public final boolean allowsStart(GhostUpdateArm arm, boolean ghost, InAppUpdateState state) {
        arm.getClass();
        state.getClass();
        return offersCard(arm, ghost, state);
    }

    public final Completion completion(InAppUpdateState state, boolean dictationActive) {
        state.getClass();
        return !(state instanceof InAppUpdateState.Downloaded) ? Completion.NOT_DOWNLOADED : dictationActive ? Completion.DEFER_DICTATION : Completion.COMPLETE;
    }

    public final boolean offersCard(GhostUpdateArm arm, boolean ghost, InAppUpdateState state) {
        arm.getClass();
        state.getClass();
        return arm.getShowsCard() && ghost && state.isActionable();
    }

    public final boolean offersNotificationAction(GhostUpdateArm arm, boolean ghost, InAppUpdateState state) {
        arm.getClass();
        state.getClass();
        return arm.getShowsNotificationAction() && ghost && state.isActionable();
    }

    public final Check shouldCheck(GhostUpdateArm arm, boolean ghost, InAppUpdateState state, long nowMs, long ttlMs, boolean inFlight) {
        arm.getClass();
        state.getClass();
        if (arm == GhostUpdateArm.OFF) {
            return Check.SKIP_ARM_OFF;
        }
        if (!ghost) {
            return Check.SKIP_NOT_GHOST;
        }
        if (inFlight) {
            return Check.SKIP_IN_FLIGHT;
        }
        if ((state instanceof InAppUpdateState.Downloading) || (state instanceof InAppUpdateState.Downloaded)) {
            return Check.SKIP_FLOW_ACTIVE;
        }
        if ((state instanceof InAppUpdateState.Unavailable) && ((InAppUpdateState.Unavailable) state).getReason() == UnavailableReason.NO_PLAY) {
            return Check.SKIP_NO_PLAY;
        }
        Long checkedAtMs = state.getCheckedAtMs();
        return (checkedAtMs == null || nowMs - checkedAtMs.longValue() >= ttlMs) ? Check.CHECK : Check.SKIP_FRESH;
    }
}
