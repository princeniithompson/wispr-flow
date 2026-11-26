
// ===== FILE: com/wispr/flowapp/ipc/AccessibilityAnalyticsEventType.java =====
package com.wispr.flowapp.ipc;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityAnalyticsEventType;", "", "<init>", "()V", "INSERT_TEXT_FAILED", "", "INSERT_TEXT_RETRY_SUCCEEDED", "INSERT_TEXT_SYNC_OUTCOME", "INSERT_TEXT_VERIFICATION_OUTCOME", "INSERT_TEXT_VERIFICATION_FAILED", "COMMIT_TEXT_SILENT_FAILURE", "SILENT_FAILURE_RECOVERY_ATTEMPTED", "DUPLICATE_INSERTION_PREVENTED", "INSERT_ALLOWED_ON_UNKNOWN_FOCUS", "INSERT_BLOCKED_ON_CLEARED_FOCUS", "INSERT_BLOCKED_ON_UNKNOWN_FOCUS", "PASTE_TEXT_OUTCOME", "KEYBOARD_STATE_CHANGED", "FRAMEWORK_CRASH_SUPPRESSED", "SERVICE_FLAGS_APPLICATION_FAILED", "SERVICE_INFO_WRITE_FAILED", "FOCUSED_APP_PACKAGE_OBSERVED", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityAnalyticsEventType {
    public static final int $stable = 0;
    public static final String COMMIT_TEXT_SILENT_FAILURE = "commit_text_silent_failure";
    public static final String DUPLICATE_INSERTION_PREVENTED = "duplicate_insertion_prevented";
    public static final String FOCUSED_APP_PACKAGE_OBSERVED = "focused_app_package_observed";
    public static final String FRAMEWORK_CRASH_SUPPRESSED = "framework_crash_suppressed";
    public static final String INSERT_ALLOWED_ON_UNKNOWN_FOCUS = "insert_allowed_on_unknown_focus";
    public static final String INSERT_BLOCKED_ON_CLEARED_FOCUS = "insert_blocked_on_cleared_focus";
    public static final String INSERT_BLOCKED_ON_UNKNOWN_FOCUS = "insert_blocked_on_unknown_focus";
    public static final String INSERT_TEXT_FAILED = "insert_text_failed";
    public static final String INSERT_TEXT_RETRY_SUCCEEDED = "insert_text_retry_succeeded";
    public static final String INSERT_TEXT_SYNC_OUTCOME = "insert_text_sync_outcome";
    public static final String INSERT_TEXT_VERIFICATION_FAILED = "insert_text_verification_failed";
    public static final String INSERT_TEXT_VERIFICATION_OUTCOME = "insert_text_verification_outcome";
    public static final AccessibilityAnalyticsEventType INSTANCE = new AccessibilityAnalyticsEventType();
    public static final String KEYBOARD_STATE_CHANGED = "keyboard_state_changed";
    public static final String PASTE_TEXT_OUTCOME = "paste_text_outcome";
    public static final String SERVICE_FLAGS_APPLICATION_FAILED = "service_flags_application_failed";
    public static final String SERVICE_INFO_WRITE_FAILED = "service_info_write_failed";
    public static final String SILENT_FAILURE_RECOVERY_ATTEMPTED = "silent_failure_recovery_attempted";

    private AccessibilityAnalyticsEventType() {
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityAttachHold.java =====
package com.wispr.flowapp.ipc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.wispr.flowapp.ipc.AccessibilityAttachHold;
import com.wispr.flowapp.ipc.IAccessibilityAttachBridge;
import com.wispr.flowapp.ipc.IAccessibilityAttachListener;
import com.wispr.flowapp.service.AccessibilityBridgeService;
import com.wispr.flowapp.util.MainScheduler;
import com.wispr.shared.analytics.GhostAttachResult;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.C3221k3;
import p000.RunnableC3183j3;
import p000.RunnableC3383l3;
import p000.db0;

@Metadata(m14735d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000*\u0001\u001d\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001f\u001a\u00020\u0012J\r\u0010 \u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u000bJ\u0010\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eÊ\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0000¨\u0006*"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityAttachHold;", "", "context", "Landroid/content/Context;", "callbacks", "Lcom/wispr/flowapp/ipc/AccessibilityAttachHold$Callbacks;", "scheduler", "Lcom/wispr/flowapp/util/MainScheduler;", "listenerFactory", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lcom/wispr/flowapp/ipc/IAccessibilityAttachListener;", "<init>", "(Landroid/content/Context;Lcom/wispr/flowapp/ipc/AccessibilityAttachHold$Callbacks;Lcom/wispr/flowapp/util/MainScheduler;Lkotlin/jvm/functions/Function1;)V", "generation", "", "holding", "", "attachStub", "Lcom/wispr/flowapp/ipc/IAccessibilityAttachBridge;", "listener", "value", "pid", "getPid", "()I", "timeout", "Ljava/lang/Runnable;", "connection", "com/wispr/flowapp/ipc/AccessibilityAttachHold$connection$1", "Lcom/wispr/flowapp/ipc/AccessibilityAttachHold$connection$1;", "isHolding", "isServiceAttached", "()Ljava/lang/Boolean;", "bindHold", "holdMs", "", "release", "listenerForGeneration", "expected", "Callbacks", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityAttachHold {
    private IAccessibilityAttachBridge attachStub;
    private final Callbacks callbacks;
    private final AccessibilityAttachHold$connection$1 connection;
    private final Context context;
    private volatile int generation;
    private boolean holding;
    private IAccessibilityAttachListener listener;
    private final Function1<Function0<Unit>, IAccessibilityAttachListener> listenerFactory;
    private int pid;
    private final MainScheduler scheduler;
    private final Runnable timeout;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    /* renamed from: com.wispr.flowapp.ipc.AccessibilityAttachHold$1 */
    public static final /* synthetic */ class C18321 extends FunctionReferenceImpl implements Function1<Function0<? extends Unit>, IAccessibilityAttachListener> {
        public C18321(Object obj) {
            super(1, obj, Companion.class, "stubListener", "stubListener(Lkotlin/jvm/functions/Function0;)Lcom/wispr/flowapp/ipc/IAccessibilityAttachListener;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final IAccessibilityAttachListener invoke(Function0<Unit> function0) {
            function0.getClass();
            return ((Companion) this.receiver).stubListener(function0);
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityAttachHold$Callbacks;", "", "onHeld", "", "serviceAttached", "", "onAttached", "onTimeout", "onLost", "onBindFailed", "result", "Lcom/wispr/shared/analytics/GhostAttachResult;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Callbacks {
        void onAttached();

        void onBindFailed(GhostAttachResult result);

        void onHeld(boolean serviceAttached);

        void onLost();

        void onTimeout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.wispr.flowapp.ipc.AccessibilityAttachHold$connection$1] */
    public AccessibilityAttachHold(Context context, Callbacks callbacks, MainScheduler mainScheduler, Function1<? super Function0<Unit>, ? extends IAccessibilityAttachListener> function1) {
        context.getClass();
        callbacks.getClass();
        mainScheduler.getClass();
        function1.getClass();
        this.context = context;
        this.callbacks = callbacks;
        this.scheduler = mainScheduler;
        this.listenerFactory = function1;
        RunnableC3383l3 runnableC3383l3 = new RunnableC3383l3(0);
        runnableC3383l3.f29770e = this;
        VarHandle.storeStoreFence();
        this.timeout = runnableC3383l3;
        this.connection = new ServiceConnection() { // from class: com.wispr.flowapp.ipc.AccessibilityAttachHold$connection$1
            private final void lost() {
                boolean z;
                AccessibilityAttachHold.Callbacks callbacks2;
                z = AccessibilityAttachHold.this.holding;
                if (z) {
                    AccessibilityAttachHold.this.release();
                    callbacks2 = AccessibilityAttachHold.this.callbacks;
                    callbacks2.onLost();
                }
            }

            @Override // android.content.ServiceConnection
            public void onBindingDied(ComponentName name) {
                lost();
            }

            @Override // android.content.ServiceConnection
            public void onNullBinding(ComponentName name) {
                boolean z;
                AccessibilityAttachHold.Callbacks callbacks2;
                z = AccessibilityAttachHold.this.holding;
                if (z) {
                    AccessibilityAttachHold.this.release();
                    callbacks2 = AccessibilityAttachHold.this.callbacks;
                    callbacks2.onBindFailed(GhostAttachResult.BIND_FALSE);
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder binder) {
                boolean z;
                AccessibilityAttachHold.Callbacks callbacks2;
                IAccessibilityAttachListener iAccessibilityAttachListener;
                AccessibilityAttachHold.Callbacks callbacks3;
                z = AccessibilityAttachHold.this.holding;
                if (z) {
                    if (binder == null) {
                        AccessibilityAttachHold.this.release();
                        callbacks3 = AccessibilityAttachHold.this.callbacks;
                        callbacks3.onBindFailed(GhostAttachResult.BIND_FALSE);
                        return;
                    }
                    IAccessibilityAttachBridge asInterface = IAccessibilityAttachBridge.Stub.asInterface(binder);
                    AccessibilityAttachHold.this.attachStub = asInterface;
                    boolean z2 = false;
                    try {
                        iAccessibilityAttachListener = AccessibilityAttachHold.this.listener;
                        asInterface.setAttachListener(iAccessibilityAttachListener);
                        AccessibilityAttachHold.this.pid = asInterface.getPid();
                        if (asInterface.getAccessibilityService() != null) {
                            z2 = true;
                        }
                    } catch (Exception e) {
                        db0.m9174x("hold: attach stub read failed: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
                    }
                    callbacks2 = AccessibilityAttachHold.this.callbacks;
                    callbacks2.onHeld(z2);
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                lost();
            }
        };
    }

    private final IAccessibilityAttachListener listenerForGeneration(int expected) {
        Function1<Function0<Unit>, IAccessibilityAttachListener> function1 = this.listenerFactory;
        C3221k3 c3221k3 = new C3221k3(0);
        c3221k3.f26584i = this;
        c3221k3.f26583e = expected;
        VarHandle.storeStoreFence();
        return (IAccessibilityAttachListener) function1.invoke(c3221k3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listenerForGeneration$lambda$0(AccessibilityAttachHold accessibilityAttachHold, int i) {
        MainScheduler mainScheduler = accessibilityAttachHold.scheduler;
        RunnableC3183j3 runnableC3183j3 = new RunnableC3183j3(0);
        runnableC3183j3.f25344i = accessibilityAttachHold;
        runnableC3183j3.f25343e = i;
        VarHandle.storeStoreFence();
        mainScheduler.post(runnableC3183j3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenerForGeneration$lambda$0$0(AccessibilityAttachHold accessibilityAttachHold, int i) {
        if (accessibilityAttachHold.holding && i == accessibilityAttachHold.generation) {
            accessibilityAttachHold.callbacks.onAttached();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeout$lambda$0(AccessibilityAttachHold accessibilityAttachHold) {
        if (accessibilityAttachHold.holding) {
            accessibilityAttachHold.release();
            accessibilityAttachHold.callbacks.onTimeout();
        }
    }

    public final boolean bindHold(long holdMs) {
        if (this.holding) {
            return false;
        }
        this.generation++;
        this.pid = 0;
        this.listener = listenerForGeneration(this.generation);
        Intent action = new Intent(this.context, (Class<?>) AccessibilityBridgeService.class).setAction(AccessibilityBridgeService.ACTION_ATTACH_HOLD);
        action.getClass();
        try {
            if (!this.context.bindService(action, this.connection, 1)) {
                try {
                    this.context.unbindService(this.connection);
                } catch (Exception unused) {
                }
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), "hold: bindService returned false", (Throwable) null, 4, (Object) null);
                this.callbacks.onBindFailed(GhostAttachResult.BIND_FALSE);
                return false;
            }
            this.holding = true;
            this.scheduler.postDelayed(this.timeout, holdMs);
            FlowLoggerKt.logd(KotlinExtensionKt.tag(this), "hold: bound for " + holdMs + "ms");
            return true;
        } catch (Exception e) {
            db0.m9174x("hold: bindService threw: ", e.getMessage(), KotlinExtensionKt.tag(this), e);
            this.callbacks.onBindFailed(GhostAttachResult.BIND_THREW);
            return false;
        }
    }

    public final int getPid() {
        return this.pid;
    }

    /* renamed from: isHolding, reason: from getter */
    public final boolean getHolding() {
        return this.holding;
    }

    public final Boolean isServiceAttached() {
        IAccessibilityAttachBridge iAccessibilityAttachBridge = this.attachStub;
        if (iAccessibilityAttachBridge == null) {
            return null;
        }
        try {
            return Boolean.valueOf(iAccessibilityAttachBridge.getAccessibilityService() != null);
        } catch (Exception e) {
            FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("hold: isServiceAttached read failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return null;
        }
    }

    public final void release() {
        if (this.holding) {
            this.holding = false;
            this.generation++;
            this.scheduler.remove(this.timeout);
            try {
                IAccessibilityAttachBridge iAccessibilityAttachBridge = this.attachStub;
                if (iAccessibilityAttachBridge != null) {
                    iAccessibilityAttachBridge.clearAttachListener();
                }
            } catch (Exception unused) {
            }
            this.attachStub = null;
            this.listener = null;
            try {
                this.context.unbindService(this.connection);
            } catch (Exception e) {
                FlowLoggerKt.logw$default(KotlinExtensionKt.tag(this), db0.m9159i("hold: unbindService failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityAttachHold$Companion;", "", "<init>", "()V", "stubListener", "Lcom/wispr/flowapp/ipc/IAccessibilityAttachListener;", "onAttached", "Lkotlin/Function0;", "", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IAccessibilityAttachListener stubListener(final Function0<Unit> onAttached) {
            onAttached.getClass();
            return new IAccessibilityAttachListener.Stub() { // from class: com.wispr.flowapp.ipc.AccessibilityAttachHold$Companion$stubListener$1
                @Override // com.wispr.flowapp.ipc.IAccessibilityAttachListener
                public void onAttached() {
                    onAttached.invoke();
                }
            };
        }

        private Companion() {
        }
    }

    public /* synthetic */ AccessibilityAttachHold(Context context, Callbacks callbacks, MainScheduler mainScheduler, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, callbacks, (i & 4) != 0 ? MainScheduler.Companion.handler$default(MainScheduler.INSTANCE, null, 1, null) : mainScheduler, (i & 8) != 0 ? new C18321(Companion) : function1);
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityCallbackDispatcher.java =====
package com.wispr.flowapp.ipc;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.flowapp.ipc.IAccessibilityCallback;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C0629b0;
import p000.RunnableC3458n3;
import p000.RunnableC3496o3;
import p000.RunnableC3543p3;
import p000.st4;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0016J\u001c\u0010\u001d\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rÊ\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0000¨\u0006#"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityCallbackDispatcher;", "Lcom/wispr/flowapp/ipc/IAccessibilityCallback$Stub;", "poster", "Lkotlin/Function1;", "Ljava/lang/Runnable;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "listener", "Lcom/wispr/flowapp/ipc/AccessibilityCallbackDispatcher$Listener;", "getListener", "()Lcom/wispr/flowapp/ipc/AccessibilityCallbackDispatcher$Listener;", "setListener", "(Lcom/wispr/flowapp/ipc/AccessibilityCallbackDispatcher$Listener;)V", "onFocusStateChanged", "eventType", "", "confidence", "packageName", "", "viewClass", "keyboardState", "accessibilityEventType", "isSearchField", "", "onTypingDetected", "onShakeTriggered", "onInsertionFailedCopyToClipboard", AudioSharingTelemetry.Content.TEXT, "onAnalyticsEvent", "payloadJson", "onAccessibilityServiceDestroyed", "serviceBinder", "Landroid/os/IBinder;", "Listener", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityCallbackDispatcher extends IAccessibilityCallback.Stub {
    public static final int $stable = 8;
    private volatile Listener listener;
    private final Function1<Runnable, Unit> poster;

    @Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\bH&J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&¨\u0006\u0017À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityCallbackDispatcher$Listener;", "", "onFocusStateChanged", "", "eventType", "", "confidence", "packageName", "", "viewClass", "keyboardState", "accessibilityEventType", "isSearchField", "", "onTypingDetected", "onShakeTriggered", "onInsertionFailedCopyToClipboard", AudioSharingTelemetry.Content.TEXT, "onAnalyticsEvent", "payloadJson", "onAccessibilityServiceDestroyed", "serviceBinder", "Landroid/os/IBinder;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface Listener {
        void onAccessibilityServiceDestroyed(IBinder serviceBinder);

        void onAnalyticsEvent(String eventType, String payloadJson);

        void onFocusStateChanged(int eventType, int confidence, String packageName, String viewClass, String keyboardState, int accessibilityEventType, boolean isSearchField);

        void onInsertionFailedCopyToClipboard(String text);

        void onShakeTriggered();

        void onTypingDetected();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccessibilityCallbackDispatcher(Function1<? super Runnable, Unit> function1) {
        Function1 function12 = function1;
        if (function1 == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            C0629b0 c0629b0 = new C0629b0(3);
            c0629b0.f7349e = handler;
            VarHandle.storeStoreFence();
            function12 = c0629b0;
        }
        this.poster = function12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAccessibilityServiceDestroyed$lambda$0(AccessibilityCallbackDispatcher accessibilityCallbackDispatcher, IBinder iBinder) {
        Listener listener = accessibilityCallbackDispatcher.listener;
        if (listener != null) {
            listener.onAccessibilityServiceDestroyed(iBinder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnalyticsEvent$lambda$0(AccessibilityCallbackDispatcher accessibilityCallbackDispatcher, String str, String str2) {
        Listener listener = accessibilityCallbackDispatcher.listener;
        if (listener != null) {
            listener.onAnalyticsEvent(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFocusStateChanged$lambda$0(AccessibilityCallbackDispatcher accessibilityCallbackDispatcher, int i, int i2, String str, String str2, String str3, int i3, boolean z) {
        Listener listener = accessibilityCallbackDispatcher.listener;
        if (listener != null) {
            listener.onFocusStateChanged(i, i2, str, str2, str3, i3, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInsertionFailedCopyToClipboard$lambda$0(AccessibilityCallbackDispatcher accessibilityCallbackDispatcher, String str) {
        Listener listener = accessibilityCallbackDispatcher.listener;
        if (listener != null) {
            listener.onInsertionFailedCopyToClipboard(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onShakeTriggered$lambda$0(AccessibilityCallbackDispatcher accessibilityCallbackDispatcher) {
        Listener listener = accessibilityCallbackDispatcher.listener;
        if (listener != null) {
            listener.onShakeTriggered();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTypingDetected$lambda$0(AccessibilityCallbackDispatcher accessibilityCallbackDispatcher) {
        Listener listener = accessibilityCallbackDispatcher.listener;
        if (listener != null) {
            listener.onTypingDetected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit poster$lambda$0$0(Handler handler, Runnable runnable) {
        runnable.getClass();
        handler.post(runnable);
        return Unit.f27308a;
    }

    public final Listener getListener() {
        return this.listener;
    }

    @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
    public void onAccessibilityServiceDestroyed(IBinder serviceBinder) {
        Function1<Runnable, Unit> function1 = this.poster;
        st4 st4Var = new st4(2);
        st4Var.f37922i = this;
        st4Var.f37921e = serviceBinder;
        VarHandle.storeStoreFence();
        function1.invoke(st4Var);
    }

    @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
    public void onAnalyticsEvent(String eventType, String payloadJson) {
        if (eventType == null) {
            return;
        }
        Function1<Runnable, Unit> function1 = this.poster;
        RunnableC3543p3 runnableC3543p3 = new RunnableC3543p3(0);
        runnableC3543p3.f34210e = this;
        runnableC3543p3.f34211i = eventType;
        runnableC3543p3.f34212v = payloadJson;
        VarHandle.storeStoreFence();
        function1.invoke(runnableC3543p3);
    }

    @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
    public void onFocusStateChanged(int eventType, int confidence, String packageName, String viewClass, String keyboardState, int accessibilityEventType, boolean isSearchField) {
        Function1<Runnable, Unit> function1 = this.poster;
        RunnableC3496o3 runnableC3496o3 = new RunnableC3496o3();
        runnableC3496o3.f32914d = this;
        runnableC3496o3.f32915e = eventType;
        runnableC3496o3.f32916i = confidence;
        runnableC3496o3.f32917v = packageName;
        runnableC3496o3.f32918w = viewClass;
        runnableC3496o3.f32911A = keyboardState;
        runnableC3496o3.f32912B = accessibilityEventType;
        runnableC3496o3.f32913L = isSearchField;
        VarHandle.storeStoreFence();
        function1.invoke(runnableC3496o3);
    }

    @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
    public void onInsertionFailedCopyToClipboard(String text) {
        Function1<Runnable, Unit> function1 = this.poster;
        st4 st4Var = new st4(3);
        st4Var.f37922i = this;
        st4Var.f37921e = text;
        VarHandle.storeStoreFence();
        function1.invoke(st4Var);
    }

    @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
    public void onShakeTriggered() {
        Function1<Runnable, Unit> function1 = this.poster;
        RunnableC3458n3 runnableC3458n3 = new RunnableC3458n3(1);
        runnableC3458n3.f31869e = this;
        VarHandle.storeStoreFence();
        function1.invoke(runnableC3458n3);
    }

    @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
    public void onTypingDetected() {
        Function1<Runnable, Unit> function1 = this.poster;
        RunnableC3458n3 runnableC3458n3 = new RunnableC3458n3(0);
        runnableC3458n3.f31869e = this;
        VarHandle.storeStoreFence();
        function1.invoke(runnableC3458n3);
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccessibilityCallbackDispatcher() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ AccessibilityCallbackDispatcher(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge$ipcCall$2.java =====
package com.wispr.flowapp.ipc;

import android.os.SystemClock;
import com.wispr.util.FlowLoggerKt;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.xp5;

/* JADX INFO: Add missing generic type declarations: [T] */
@Metadata(m14735d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.ipc.AccessibilityServiceBridge$ipcCall$2", m19201f = "AccessibilityServiceBridge.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge$ipcCall$2<T> extends SuspendLambda implements Function2<CoroutineScope, nv0<? super T>, Object> {
    final /* synthetic */ Function1<IFlowAccessibilityService, T> $block;
    final /* synthetic */ T $fallback;
    final /* synthetic */ String $latencyMethodName;
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ AccessibilityServiceBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AccessibilityServiceBridge$ipcCall$2(AccessibilityServiceBridge accessibilityServiceBridge, String str, T t, String str2, Function1<? super IFlowAccessibilityService, ? extends T> function1, nv0<? super AccessibilityServiceBridge$ipcCall$2> nv0Var) {
        super(2, nv0Var);
        this.this$0 = accessibilityServiceBridge;
        this.$tag = str;
        this.$fallback = t;
        this.$latencyMethodName = str2;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AccessibilityServiceBridge$ipcCall$2(this.this$0, this.$tag, this.$fallback, this.$latencyMethodName, this.$block, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super T> nv0Var) {
        return ((AccessibilityServiceBridge$ipcCall$2) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IFlowAccessibilityService iFlowAccessibilityService;
        IpcLatencyTracker ipcLatencyTracker;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        iFlowAccessibilityService = this.this$0.aidlService;
        if (iFlowAccessibilityService == null) {
            FlowLoggerKt.logw$default("AccessibilityServiceBridge", xp5.m20980l(this.$tag, ": not connected"), (Throwable) null, 4, (Object) null);
            return this.$fallback;
        }
        long elapsedRealtime = this.$latencyMethodName != null ? SystemClock.elapsedRealtime() : 0L;
        try {
            Object invoke = this.$block.invoke(iFlowAccessibilityService);
            if (this.$latencyMethodName == null) {
                return invoke;
            }
            ipcLatencyTracker = this.this$0.ipcLatencyTracker;
            ipcLatencyTracker.record(this.$latencyMethodName, SystemClock.elapsedRealtime() - elapsedRealtime);
            return invoke;
        } catch (Exception e) {
            FlowLoggerKt.loge("AccessibilityServiceBridge", this.$tag + " IPC failed: " + e.getMessage(), (Throwable) e);
            return this.$fallback;
        }
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge$reconnectNow$1.java =====
package com.wispr.flowapp.ipc;

import java.util.concurrent.atomic.AtomicBoolean;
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
@sz0(m19200c = "com.wispr.flowapp.ipc.AccessibilityServiceBridge$reconnectNow$1", m19201f = "AccessibilityServiceBridge.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge$reconnectNow$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ AccessibilityServiceBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityServiceBridge$reconnectNow$1(AccessibilityServiceBridge accessibilityServiceBridge, nv0<? super AccessibilityServiceBridge$reconnectNow$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = accessibilityServiceBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AccessibilityServiceBridge$reconnectNow$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AccessibilityServiceBridge$reconnectNow$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        atomicBoolean = this.this$0.isReconnecting;
        atomicBoolean.set(false);
        atomicBoolean2 = this.this$0.isBound;
        atomicBoolean2.set(false);
        this.this$0.bind();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge$scheduleReconnect$1$1.java =====
package com.wispr.flowapp.ipc;

import com.wispr.util.FlowLoggerKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.ipc.AccessibilityServiceBridge$scheduleReconnect$1$1", m19201f = "AccessibilityServiceBridge.kt", m19202l = {892}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge$scheduleReconnect$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    long J$0;
    int label;
    final /* synthetic */ AccessibilityServiceBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityServiceBridge$scheduleReconnect$1$1(AccessibilityServiceBridge accessibilityServiceBridge, nv0<? super AccessibilityServiceBridge$scheduleReconnect$1$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = accessibilityServiceBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AccessibilityServiceBridge$scheduleReconnect$1$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AccessibilityServiceBridge$scheduleReconnect$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long reconnectDelayMs;
        int i;
        boolean z;
        long j;
        Object obj2;
        AtomicBoolean atomicBoolean;
        boolean z2;
        AtomicBoolean atomicBoolean2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i2 = this.label;
        if (i2 == 0) {
            AbstractC3244b.m14748b(obj);
            reconnectDelayMs = this.this$0.reconnectDelayMs();
            i = this.this$0.reconnectAttempt;
            FlowLoggerKt.logd("AccessibilityServiceBridge", "Scheduling reconnect attempt " + i + " in " + reconnectDelayMs + "ms");
            this.J$0 = reconnectDelayMs;
            this.label = 1;
            if (DelayKt.m15300b(reconnectDelayMs, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        z = this.this$0.shortBackoffActive;
        long j2 = z ? 10000L : 30000L;
        AccessibilityServiceBridge accessibilityServiceBridge = this.this$0;
        j = accessibilityServiceBridge.currentBackoffMs;
        long j3 = j * 2;
        if (j3 <= j2) {
            j2 = j3;
        }
        accessibilityServiceBridge.currentBackoffMs = j2;
        obj2 = this.this$0.pauseLock;
        AccessibilityServiceBridge accessibilityServiceBridge2 = this.this$0;
        synchronized (obj2) {
            atomicBoolean = accessibilityServiceBridge2.isReconnecting;
            atomicBoolean.set(false);
            z2 = accessibilityServiceBridge2.reconnectPaused;
            if (z2) {
                return Unit.f27308a;
            }
            atomicBoolean2 = accessibilityServiceBridge2.isBound;
            atomicBoolean2.set(false);
            accessibilityServiceBridge2.bind();
            return Unit.f27308a;
        }
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge$startHealthChecks$1$pingResult$1.java =====
package com.wispr.flowapp.ipc;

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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.ipc.AccessibilityServiceBridge$startHealthChecks$1$pingResult$1", m19201f = "AccessibilityServiceBridge.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge$startHealthChecks$1$pingResult$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Boolean>, Object> {
    final /* synthetic */ IFlowAccessibilityService $service;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(IFlowAccessibilityService iFlowAccessibilityService, nv0<? super AccessibilityServiceBridge$startHealthChecks$1$pingResult$1> nv0Var) {
        super(2, nv0Var);
        this.$service = iFlowAccessibilityService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(this.$service, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Boolean> nv0Var) {
        return ((AccessibilityServiceBridge$startHealthChecks$1$pingResult$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label == 0) {
            AbstractC3244b.m14748b(obj);
            return Boolean.valueOf(this.$service.ping());
        }
        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge$startHealthChecks$1.java =====
package com.wispr.flowapp.ipc;

import android.os.IBinder;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import p000.AbstractC2387g;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.ipc.AccessibilityServiceBridge$startHealthChecks$1", m19201f = "AccessibilityServiceBridge.kt", m19202l = {1009, 1038}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge$startHealthChecks$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AccessibilityServiceBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityServiceBridge$startHealthChecks$1(AccessibilityServiceBridge accessibilityServiceBridge, nv0<? super AccessibilityServiceBridge$startHealthChecks$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = accessibilityServiceBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AccessibilityServiceBridge$startHealthChecks$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AccessibilityServiceBridge$startHealthChecks$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(30000, r12) != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (r13 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005e -> B:8:0x0061). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IFlowAccessibilityService iFlowAccessibilityService;
        IBinder asBinder;
        IFlowAccessibilityService iFlowAccessibilityService2;
        IFlowAccessibilityService iFlowAccessibilityService3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
        } else {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                iFlowAccessibilityService = this.this$0.aidlService;
                if (iFlowAccessibilityService != null) {
                    asBinder = iFlowAccessibilityService.asBinder();
                    AccessibilityServiceBridge$startHealthChecks$1$pingResult$1 accessibilityServiceBridge$startHealthChecks$1$pingResult$1 = new AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(iFlowAccessibilityService, null);
                    this.L$0 = null;
                    this.L$1 = asBinder;
                    this.label = 2;
                    obj = TimeoutKt.m15383c(1000L, accessibilityServiceBridge$startHealthChecks$1$pingResult$1, this);
                }
                return Unit.f27308a;
            }
            if (i != 2) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            asBinder = (IBinder) this.L$1;
            try {
                AbstractC3244b.m14748b(obj);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                iFlowAccessibilityService3 = this.this$0.aidlService;
                boolean m14858c = Intrinsics.m14858c(iFlowAccessibilityService3 != null ? iFlowAccessibilityService3.asBinder() : null, asBinder);
                this.this$0.emitAnalytics(new AnalyticsEvent.DiagnosticsEvent.HealthCheckPingFailed(C3248c.m14838f(new Pair("failure_mode", "exception"), new Pair("is_stale_binder", Boolean.valueOf(!m14858c)), new Pair("exception_class", e2.getClass().getSimpleName()))));
                if (m14858c) {
                    FlowLoggerKt.logw$default("AccessibilityServiceBridge", db0.m9159i("Health check failed: ", e2.getMessage()), (Throwable) null, 4, (Object) null);
                    this.this$0.markUnexpectedlyDisconnected();
                    this.this$0.scheduleReconnect();
                } else {
                    AbstractC2387g.m11503y("Health check failed but bridge has rebound; ignoring: ", e2.getMessage(), "AccessibilityServiceBridge");
                }
            }
            if (((Boolean) obj) == null) {
                iFlowAccessibilityService2 = this.this$0.aidlService;
                boolean m14858c2 = Intrinsics.m14858c(iFlowAccessibilityService2 != null ? iFlowAccessibilityService2.asBinder() : null, asBinder);
                this.this$0.emitAnalytics(new AnalyticsEvent.DiagnosticsEvent.HealthCheckPingFailed(C3248c.m14838f(new Pair("failure_mode", "timeout"), new Pair("is_stale_binder", Boolean.valueOf(!m14858c2)))));
                if (m14858c2) {
                    FlowLoggerKt.logw$default("AccessibilityServiceBridge", "Health check ping timed out after 1000ms", (Throwable) null, 4, (Object) null);
                    this.this$0.markUnexpectedlyDisconnected();
                    this.this$0.scheduleReconnect();
                } else {
                    FlowLoggerKt.logd("AccessibilityServiceBridge", "Health check ping timed out but bridge has rebound; ignoring");
                }
                return Unit.f27308a;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
        }
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.java =====
package com.wispr.flowapp.ipc;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.flowapp.ipc.AccessibilityServiceBridge$startLatencyFlushIfNeeded$1", m19201f = "AccessibilityServiceBridge.kt", m19202l = {950}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge$startLatencyFlushIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    int label;
    final /* synthetic */ AccessibilityServiceBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(AccessibilityServiceBridge accessibilityServiceBridge, nv0<? super AccessibilityServiceBridge$startLatencyFlushIfNeeded$1> nv0Var) {
        super(2, nv0Var);
        this.this$0 = accessibilityServiceBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(this.this$0, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((AccessibilityServiceBridge$startLatencyFlushIfNeeded$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0020 -> B:5:0x0023). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.f27361d
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L14
            if (r1 != r2) goto Ld
            kotlin.AbstractC3244b.m14748b(r6)
            goto L23
        Ld:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.ra0.m18551p(r5)
            r5 = 0
            return r5
        L14:
            kotlin.AbstractC3244b.m14748b(r6)
        L17:
            r5.label = r2
            r3 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.m15300b(r3, r5)
            if (r6 != r0) goto L23
            return r0
        L23:
            com.wispr.flowapp.ipc.AccessibilityServiceBridge r6 = r5.this$0
            com.wispr.flowapp.ipc.AccessibilityServiceBridge.access$emitLatencyBatch(r6)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.flowapp.ipc.AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityServiceBridge.java =====
package com.wispr.flowapp.ipc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import com.wispr.data.flowbar.AccessibilityBindingState;
import com.wispr.data.flowbar.AccessibilityServiceStateHolder;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.flowapp.ipc.AccessibilityServiceBridge;
import com.wispr.flowapp.ipc.IFlowAccessibilityService;
import com.wispr.flowapp.ipc.IpcLatencyTracker;
import com.wispr.flowapp.service.AccessibilityBridgeService;
import com.wispr.p010ui.accessibility.InsertionArm;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.C2302f3;
import p000.C2304f5;
import p000.C2393g5;
import p000.C3420m3;
import p000.C3421m4;
import p000.C3889y;
import p000.db0;
import p000.nv0;
import p000.ra0;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0002¤\u0001\b\u0007\u0018\u0000 §\u00012\u00020\u0001:\u0004§\u0001¨\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0012J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0012J\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J \u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\b\u0002\u0010-\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b/\u00100J\"\u00104\u001a\u0002032\u0006\u00101\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010&H\u0086@¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000b¢\u0006\u0004\b6\u0010\u001cJ\u000f\u00107\u001a\u0004\u0018\u00010&¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u0004\u0018\u00010&¢\u0006\u0004\b9\u00108J\r\u0010:\u001a\u00020\u000b¢\u0006\u0004\b:\u0010\u001cJ\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\b¢\u0006\u0004\b>\u0010\u0012J\r\u0010?\u001a\u00020\b¢\u0006\u0004\b?\u0010\u0012J\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u0010\u0012J\r\u0010A\u001a\u00020\b¢\u0006\u0004\bA\u0010\u0012J\r\u0010B\u001a\u00020\b¢\u0006\u0004\bB\u0010\u0012J\r\u0010C\u001a\u00020\b¢\u0006\u0004\bC\u0010\u0012J\u0015\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020.¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\bG\u0010\u001fJ\u0015\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u000b¢\u0006\u0004\bI\u0010\u001fJ\u0015\u0010J\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u000b¢\u0006\u0004\bJ\u0010\u001fJ\u0015\u0010K\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u000b¢\u0006\u0004\bK\u0010\u001fJ\u0015\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020&¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u000b¢\u0006\u0004\bO\u0010\u001fJ\u0015\u0010P\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u000b¢\u0006\u0004\bP\u0010\u001fJ\u0015\u0010Q\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u000b¢\u0006\u0004\bQ\u0010\u001fJ\u0015\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u000b¢\u0006\u0004\bS\u0010\u001fJ\u0017\u0010U\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010&¢\u0006\u0004\bU\u0010NJ\u000f\u0010V\u001a\u00020\bH\u0002¢\u0006\u0004\bV\u0010\u0012J\u000f\u0010W\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010\u0012J)\u0010[\u001a\u00020\b2\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\bYH\u0082\b¢\u0006\u0004\b[\u0010\\J7\u0010[\u001a\u00028\u0000\"\u0004\b\u0000\u0010]2\u0006\u0010^\u001a\u00028\u00002\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\bYH\u0082\b¢\u0006\u0004\b[\u0010_J?\u0010a\u001a\u00028\u0000\"\u0004\b\u0000\u0010]2\u0006\u0010^\u001a\u00028\u00002\u0006\u0010`\u001a\u00020&2\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\bYH\u0082\b¢\u0006\u0004\ba\u0010bJK\u0010d\u001a\u00028\u0000\"\u0004\b\u0000\u0010]2\u0006\u0010c\u001a\u00020&2\u0006\u0010^\u001a\u00028\u00002\n\b\u0002\u0010`\u001a\u0004\u0018\u00010&2\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\bYH\u0082@¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\bH\u0002¢\u0006\u0004\bf\u0010\u0012J\u000f\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\bH\u0002¢\u0006\u0004\bj\u0010\u0012J\u000f\u0010k\u001a\u00020\bH\u0002¢\u0006\u0004\bk\u0010\u0012J\u0017\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u0007H\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\bH\u0002¢\u0006\u0004\bo\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010pR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010qR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010rR\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010rR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020t0w8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u007f\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0080\u0001R\u0017\u0010\u0082\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u0019\u0010\u0083\u0001\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0089\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008d\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0080\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0091\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0080\u0001R\u0017\u0010\u0092\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0080\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009c\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0080\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009b\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009b\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001¨\u0006©\u0001"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge;", "", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineDispatcher;", "bridgeDispatcher", "Lkotlin/Function1;", "Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;", "", "onAnalytics", "Lkotlin/Function0;", "", "isParkingEnabled", "Lcom/wispr/data/flowbar/AccessibilityBindingState;", "readBindingState", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "bind", "()V", "Landroid/os/IBinder;", "reportedBinder", "isStaleCallback", "(Landroid/os/IBinder;)Z", "onRemoteServiceDestroyed", "(Landroid/os/IBinder;)V", "unbind", "reconnectNow", "sawNullBinding", "()Z", "paused", "setReconnectPaused", "(Z)V", "active", "setShortBackoffActive", "Lcom/wispr/flowapp/ipc/IAccessibilityCallback;", "cb", "setCallback", "(Lcom/wispr/flowapp/ipc/IAccessibilityCallback;)V", "", AudioSharingTelemetry.Content.TEXT, "Lcom/wispr/ui/accessibility/InsertionArm;", "insertionArm", "Lcom/wispr/flowapp/ipc/InsertTextResult;", "insertText", "(Ljava/lang/String;Lcom/wispr/ui/accessibility/InsertionArm;Lnv0;)Ljava/lang/Object;", "allowTreeWalk", "Lcom/wispr/flowapp/ipc/FieldSnapshotResult;", "captureFieldSnapshot", "(ZLnv0;)Ljava/lang/Object;", "isSoftKeyboardVisible", "packageName", "Lcom/wispr/flowapp/ipc/NearestTextResult;", "extractNearestTexts", "(ZLjava/lang/String;Lnv0;)Ljava/lang/Object;", "isKeyboardVisible", "getCurrentPackageName", "()Ljava/lang/String;", "getCurrentBrowserUrl", "isCurrentAppRestrictedBankingApp", "Lcom/wispr/flowapp/ipc/AccessibilityStateSnapshot;", "getStateSnapshot", "()Lcom/wispr/flowapp/ipc/AccessibilityStateSnapshot;", "refreshBrowserUrl", "cancelPendingVerification", "requestFocusReEvaluation", "startShakeDetection", "stopShakeDetection", "clearDictationStartSnapshot", "snapshot", "setDictationStartSnapshot", "(Lcom/wispr/flowapp/ipc/FieldSnapshotResult;)V", "setDictationActive", "enabled", "setContextAwarenessEnabled", "setAxInsertionVerificationEnabled", "setSurroundingTextNullFallbackEnabled", "variant", "setInsertionExperimentVariant", "(Ljava/lang/String;)V", "setGenericActionSetTextFallbackEnabled", "setImeReacquireSystemSurfacesEnabled", "setImeReacquireInCallUiEnabled", "readOnly", "setTickTimeNudgeReadOnly", "transcriptionId", "setCurrentTranscriptionId", "markUnexpectedlyDisconnected", "teardownAndReconnect", "Lcom/wispr/flowapp/ipc/IFlowAccessibilityService;", "Lrq1;", "block", "safeIpc", "(Lkotlin/jvm/functions/Function1;)V", "T", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "latencyMethodName", "safeIpcTimed", "(Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tag", "ipcCall", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lnv0;)Ljava/lang/Object;", "scheduleReconnect", "", "reconnectDelayMs", "()J", "startLatencyFlushIfNeeded", "emitLatencyBatch", "event", "emitAnalytics", "(Lcom/wispr/shared/analytics/AnalyticsEvent$DiagnosticsEvent;)V", "startHealthChecks", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState;", "_connectionState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "connectionState", "Lkotlinx/coroutines/flow/StateFlow;", "getConnectionState", "()Lkotlinx/coroutines/flow/StateFlow;", "aidlService", "Lcom/wispr/flowapp/ipc/IFlowAccessibilityService;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isBound", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isReconnecting", "isShuttingDown", "currentBackoffMs", "J", "", "reconnectAttempt", "I", "shortBackoffActive", "Z", "reconnectPaused", "pauseLock", "Ljava/lang/Object;", "nullBindingSeen", "Ljava/util/concurrent/atomic/AtomicInteger;", "nullBindingCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "parkLogged", "deathRecipientLinked", "Lkotlinx/coroutines/CoroutineScope;", "bridgeScope", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/wispr/flowapp/ipc/IpcLatencyTracker;", "ipcLatencyTracker", "Lcom/wispr/flowapp/ipc/IpcLatencyTracker;", "Lkotlinx/coroutines/Job;", "latencyFlushJob", "Lkotlinx/coroutines/Job;", "backoffCapEventEmitted", "healthCheckJob", "reconnectJob", "callback", "Lcom/wispr/flowapp/ipc/IAccessibilityCallback;", "Landroid/os/IBinder$DeathRecipient;", "deathRecipient", "Landroid/os/IBinder$DeathRecipient;", "com/wispr/flowapp/ipc/AccessibilityServiceBridge$serviceConnection$1", "serviceConnection", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$serviceConnection$1;", "Companion", "ConnectionState", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class AccessibilityServiceBridge {
    private static final long HEALTH_CHECK_INTERVAL_MS = 30000;
    private static final long INITIAL_BACKOFF_MS = 1000;
    private static final long IPC_LATENCY_FLUSH_INTERVAL_MS = 300000;
    private static final String IPC_METHOD_EXTRACT_NEAREST_TEXTS = "extract_nearest_texts";
    private static final String IPC_METHOD_GET_STATE_SNAPSHOT = "get_state_snapshot";
    private static final String IPC_METHOD_INSERT_TEXT = "insert_text";
    private static final String IPC_METHOD_INSERT_TEXT_V3 = "insert_text_v3";
    private static final long MAX_BACKOFF_MS = 30000;
    private static final long PING_TIMEOUT_MS = 1000;
    private static final long SHORT_MAX_BACKOFF_MS = 10000;
    private static final String TAG = "AccessibilityServiceBridge";
    private final MutableStateFlow<ConnectionState> _connectionState;
    private volatile IFlowAccessibilityService aidlService;
    private final AtomicBoolean backoffCapEventEmitted;
    private final CoroutineScope bridgeScope;
    private volatile IAccessibilityCallback callback;
    private final StateFlow<ConnectionState> connectionState;
    private final Context context;
    private volatile long currentBackoffMs;
    private final IBinder.DeathRecipient deathRecipient;
    private final AtomicBoolean deathRecipientLinked;
    private Job healthCheckJob;
    private final IpcLatencyTracker ipcLatencyTracker;
    private final AtomicBoolean isBound;
    private final Function0<Boolean> isParkingEnabled;
    private final AtomicBoolean isReconnecting;
    private final AtomicBoolean isShuttingDown;
    private Job latencyFlushJob;
    private final AtomicInteger nullBindingCount;
    private final AtomicBoolean nullBindingSeen;
    private final Function1<AnalyticsEvent.DiagnosticsEvent, Unit> onAnalytics;
    private final AtomicBoolean parkLogged;
    private final Object pauseLock;
    private final Function0<AccessibilityBindingState> readBindingState;
    private volatile int reconnectAttempt;
    private volatile Job reconnectJob;
    private volatile boolean reconnectPaused;
    private final AccessibilityServiceBridge$serviceConnection$1 serviceConnection;
    private volatile boolean shortBackoffActive;
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState;", "", "Connected", "Disconnected", "Reconnecting", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState$Connected;", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState$Disconnected;", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState$Reconnecting;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public interface ConnectionState {

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState$Connected;", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Connected implements ConnectionState {
            public static final int $stable = 0;
            public static final Connected INSTANCE = new Connected();

            private Connected() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Connected);
            }

            public int hashCode() {
                return -799635339;
            }

            public String toString() {
                return "Connected";
            }
        }

        @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState$Disconnected;", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Disconnected implements ConnectionState {
            public static final int $stable = 0;
            public static final Disconnected INSTANCE = new Disconnected();

            private Disconnected() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Disconnected);
            }

            public int hashCode() {
                return -1053159089;
            }

            public String toString() {
                return "Disconnected";
            }
        }

        @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState$Reconnecting;", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge$ConnectionState;", "attempt", "", "<init>", "(I)V", "getAttempt", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
        public static final /* data */ class Reconnecting implements ConnectionState {
            public static final int $stable = 0;
            private final int attempt;

            public Reconnecting(int i) {
                this.attempt = i;
            }

            public static /* synthetic */ Reconnecting copy$default(Reconnecting reconnecting, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = reconnecting.attempt;
                }
                return reconnecting.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getAttempt() {
                return this.attempt;
            }

            public final Reconnecting copy(int attempt) {
                return new Reconnecting(attempt);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Reconnecting) && this.attempt == ((Reconnecting) other).attempt;
            }

            public final int getAttempt() {
                return this.attempt;
            }

            public int hashCode() {
                return Integer.hashCode(this.attempt);
            }

            public String toString() {
                return sx2.m19177i(this.attempt, "Reconnecting(attempt=", ")");
            }
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InsertionArm.values().length];
            try {
                iArr[InsertionArm.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InsertionArm.f13846V3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.wispr.flowapp.ipc.AccessibilityServiceBridge$serviceConnection$1] */
    public AccessibilityServiceBridge(Context context, CoroutineDispatcher coroutineDispatcher, Function1<? super AnalyticsEvent.DiagnosticsEvent, Unit> function1, Function0<Boolean> function0, Function0<AccessibilityBindingState> function02) {
        context.getClass();
        coroutineDispatcher.getClass();
        function1.getClass();
        function0.getClass();
        function02.getClass();
        this.context = context;
        this.onAnalytics = function1;
        this.isParkingEnabled = function0;
        this.readBindingState = function02;
        MutableStateFlow<ConnectionState> m15518a = StateFlowKt.m15518a(ConnectionState.Disconnected.INSTANCE);
        this._connectionState = m15518a;
        this.connectionState = FlowKt.m15459b(m15518a);
        this.isBound = new AtomicBoolean(false);
        this.isReconnecting = new AtomicBoolean(false);
        this.isShuttingDown = new AtomicBoolean(false);
        this.currentBackoffMs = 1000L;
        this.pauseLock = new Object();
        this.nullBindingSeen = new AtomicBoolean(false);
        this.nullBindingCount = new AtomicInteger(0);
        this.parkLogged = new AtomicBoolean(false);
        this.deathRecipientLinked = new AtomicBoolean(false);
        this.bridgeScope = CoroutineScopeKt.m15287a(coroutineDispatcher.plus(SupervisorKt.m15376b()));
        this.ipcLatencyTracker = new IpcLatencyTracker();
        this.backoffCapEventEmitted = new AtomicBoolean(false);
        C3420m3 c3420m3 = new C3420m3(1);
        c3420m3.f30852b = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = c3420m3;
        this.serviceConnection = new ServiceConnection() { // from class: com.wispr.flowapp.ipc.AccessibilityServiceBridge$serviceConnection$1
            @Override // android.content.ServiceConnection
            public void onBindingDied(ComponentName name) {
                FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onBindingDied — rebinding", (Throwable) null, 4, (Object) null);
                AccessibilityServiceBridge.this.teardownAndReconnect();
            }

            @Override // android.content.ServiceConnection
            public void onNullBinding(ComponentName name) {
                AtomicBoolean atomicBoolean;
                AtomicInteger atomicInteger;
                FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onNullBinding — accessibility service not yet connected, retrying", (Throwable) null, 4, (Object) null);
                atomicBoolean = AccessibilityServiceBridge.this.nullBindingSeen;
                atomicBoolean.set(true);
                atomicInteger = AccessibilityServiceBridge.this.nullBindingCount;
                atomicInteger.incrementAndGet();
                AccessibilityServiceBridge.this.teardownAndReconnect();
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder binder) {
                boolean z;
                AtomicBoolean atomicBoolean;
                AtomicBoolean atomicBoolean2;
                AtomicInteger atomicInteger;
                AtomicBoolean atomicBoolean3;
                MutableStateFlow mutableStateFlow;
                AtomicBoolean atomicBoolean4;
                IAccessibilityCallback iAccessibilityCallback;
                IFlowAccessibilityService iFlowAccessibilityService;
                IBinder.DeathRecipient deathRecipient;
                if (binder == null) {
                    FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onServiceConnected with null binder — accessibility service not ready", (Throwable) null, 4, (Object) null);
                    AccessibilityServiceBridge.this.scheduleReconnect();
                    return;
                }
                try {
                    deathRecipient = AccessibilityServiceBridge.this.deathRecipient;
                    binder.linkToDeath(deathRecipient, 0);
                    z = true;
                } catch (Exception e) {
                    db0.m9174x("Failed to link DeathRecipient: ", e.getMessage(), "AccessibilityServiceBridge", e);
                    z = false;
                }
                atomicBoolean = AccessibilityServiceBridge.this.deathRecipientLinked;
                atomicBoolean.set(z);
                AccessibilityServiceBridge.this.aidlService = IFlowAccessibilityService.Stub.asInterface(binder);
                atomicBoolean2 = AccessibilityServiceBridge.this.nullBindingSeen;
                atomicBoolean2.set(false);
                atomicInteger = AccessibilityServiceBridge.this.nullBindingCount;
                atomicInteger.set(0);
                atomicBoolean3 = AccessibilityServiceBridge.this.parkLogged;
                atomicBoolean3.set(false);
                mutableStateFlow = AccessibilityServiceBridge.this._connectionState;
                mutableStateFlow.setValue(AccessibilityServiceBridge.ConnectionState.Connected.INSTANCE);
                AccessibilityServiceBridge.this.currentBackoffMs = 1000L;
                AccessibilityServiceBridge.this.reconnectAttempt = 0;
                atomicBoolean4 = AccessibilityServiceBridge.this.isReconnecting;
                atomicBoolean4.set(false);
                AccessibilityServiceStateHolder.INSTANCE.onBound(SystemClock.elapsedRealtime());
                FlowLoggerKt.logd("AccessibilityServiceBridge", "Connected to accessibility process (deathLinked=" + z + ")");
                iAccessibilityCallback = AccessibilityServiceBridge.this.callback;
                if (iAccessibilityCallback != null) {
                    try {
                        iFlowAccessibilityService = AccessibilityServiceBridge.this.aidlService;
                        if (iFlowAccessibilityService != null) {
                            iFlowAccessibilityService.registerCallback(iAccessibilityCallback);
                        }
                    } catch (Exception e2) {
                        db0.m9174x("Failed to register callback on connect: ", e2.getMessage(), "AccessibilityServiceBridge", e2);
                    }
                }
                AccessibilityServiceBridge.this.startHealthChecks();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                AtomicBoolean atomicBoolean;
                FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onServiceDisconnected — accessibility process died", (Throwable) null, 4, (Object) null);
                AccessibilityServiceBridge.this.markUnexpectedlyDisconnected();
                atomicBoolean = AccessibilityServiceBridge.this.deathRecipientLinked;
                if (atomicBoolean.get()) {
                    return;
                }
                FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onServiceDisconnected: no DeathRecipient — handling reconnect here", (Throwable) null, 4, (Object) null);
                AccessibilityServiceBridge.this.scheduleReconnect();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AnalyticsEvent.DiagnosticsEvent diagnosticsEvent) {
        diagnosticsEvent.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccessibilityBindingState _init_$lambda$2() {
        return null;
    }

    public static /* synthetic */ Object captureFieldSnapshot$default(AccessibilityServiceBridge accessibilityServiceBridge, boolean z, nv0 nv0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return accessibilityServiceBridge.captureFieldSnapshot(z, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FieldSnapshotResult captureFieldSnapshot$lambda$0(boolean z, IFlowAccessibilityService iFlowAccessibilityService) {
        iFlowAccessibilityService.getClass();
        FieldSnapshotResult captureFieldSnapshot = iFlowAccessibilityService.captureFieldSnapshot(z);
        captureFieldSnapshot.getClass();
        return captureFieldSnapshot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deathRecipient$lambda$0(AccessibilityServiceBridge accessibilityServiceBridge) {
        FlowLoggerKt.logw$default(TAG, "Accessibility process died (DeathRecipient)", (Throwable) null, 4, (Object) null);
        accessibilityServiceBridge.deathRecipientLinked.set(false);
        accessibilityServiceBridge.markUnexpectedlyDisconnected();
        accessibilityServiceBridge.scheduleReconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitAnalytics(AnalyticsEvent.DiagnosticsEvent event) {
        try {
            this.onAnalytics.invoke(event);
        } catch (Exception e) {
            FlowLoggerKt.logw$default(TAG, db0.m9159i("analytics emit failed: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitLatencyBatch() {
        for (Map.Entry<String, IpcLatencyTracker.Snapshot> entry : this.ipcLatencyTracker.snapshotAndReset().entrySet()) {
            String key = entry.getKey();
            IpcLatencyTracker.Snapshot value = entry.getValue();
            emitAnalytics(new AnalyticsEvent.DiagnosticsEvent.BridgeIpcLatency(C3248c.m14838f(new Pair("method", key), new Pair("sample_count", Integer.valueOf(value.getTotalCount())), new Pair("p50_ms", Long.valueOf(value.getP50Ms())), new Pair("p95_ms", Long.valueOf(value.getP95Ms())), new Pair("max_ms", Long.valueOf(value.getMaxMs())))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NearestTextResult extractNearestTexts$lambda$0(boolean z, String str, IFlowAccessibilityService iFlowAccessibilityService) {
        iFlowAccessibilityService.getClass();
        NearestTextResult extractNearestTexts = iFlowAccessibilityService.extractNearestTexts(z, str);
        extractNearestTexts.getClass();
        return extractNearestTexts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InsertTextResult insertText$lambda$0(String str, InsertionArm insertionArm, IFlowAccessibilityService iFlowAccessibilityService) {
        iFlowAccessibilityService.getClass();
        InsertTextResult insertText = iFlowAccessibilityService.insertText(str, insertionArm.getWire());
        insertText.getClass();
        return insertText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object ipcCall(String str, T t, String str2, Function1<? super IFlowAccessibilityService, ? extends T> function1, nv0<? super T> nv0Var) {
        return BuildersKt.m15243g(Dispatchers.f28594a, new AccessibilityServiceBridge$ipcCall$2(this, str, t, str2, function1, null), nv0Var);
    }

    public static /* synthetic */ Object ipcCall$default(AccessibilityServiceBridge accessibilityServiceBridge, String str, Object obj, String str2, Function1 function1, nv0 nv0Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return accessibilityServiceBridge.ipcCall(str, obj, str2, function1, nv0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markUnexpectedlyDisconnected() {
        if (this.aidlService == null) {
            return;
        }
        this.aidlService = null;
        this._connectionState.setValue(ConnectionState.Disconnected.INSTANCE);
        AccessibilityServiceStateHolder.INSTANCE.onUnboundUnexpectedly();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long reconnectDelayMs() {
        long j = this.currentBackoffMs;
        try {
            int i = this.nullBindingCount.get();
            if (i >= 3 && ((Boolean) this.isParkingEnabled.invoke()).booleanValue()) {
                AccessibilityBindingState accessibilityBindingState = (AccessibilityBindingState) this.readBindingState.invoke();
                long nextDelayMs = BridgeReconnectPolicy.INSTANCE.nextDelayMs(true, i, accessibilityBindingState, j);
                if (nextDelayMs > j && this.parkLogged.compareAndSet(false, true)) {
                    FlowLoggerKt.logi(TAG, "Parking reconnect for " + nextDelayMs + "ms after " + i + " null bindings (enabledInSettings=" + (accessibilityBindingState != null ? accessibilityBindingState.getEnabledInSettings() : null) + ", bound=" + (accessibilityBindingState != null ? accessibilityBindingState.getBoundPerManager() : null) + ")");
                }
                return nextDelayMs;
            }
            return j;
        } catch (Exception e) {
            FlowLoggerKt.logw$default(TAG, db0.m9159i("reconnect policy read failed; using backoff: ", e.getMessage()), (Throwable) null, 4, (Object) null);
            return j;
        }
    }

    private final <T> T safeIpc(T fallback, Function1<? super IFlowAccessibilityService, ? extends T> block) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                T t = (T) block.invoke(iFlowAccessibilityService);
                if (t != null) {
                    return t;
                }
            }
        } catch (Exception unused) {
        }
        return fallback;
    }

    private final <T> T safeIpcTimed(T fallback, String latencyMethodName, Function1<? super IFlowAccessibilityService, ? extends T> block) {
        IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
        if (iFlowAccessibilityService != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                T t = (T) block.invoke(iFlowAccessibilityService);
                this.ipcLatencyTracker.record(latencyMethodName, SystemClock.elapsedRealtime() - elapsedRealtime);
                return t;
            } catch (Exception unused) {
            }
        }
        return fallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleReconnect() {
        if (this.isShuttingDown.get()) {
            return;
        }
        synchronized (this.pauseLock) {
            if (this.reconnectPaused) {
                return;
            }
            if (this.isReconnecting.getAndSet(true)) {
                return;
            }
            this.reconnectAttempt++;
            this._connectionState.setValue(new ConnectionState.Reconnecting(this.reconnectAttempt));
            this.reconnectJob = BuildersKt.m15240d(this.bridgeScope, null, null, new AccessibilityServiceBridge$scheduleReconnect$1$1(this, null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startHealthChecks() {
        Job job = this.healthCheckJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.healthCheckJob = BuildersKt.m15240d(this.bridgeScope, null, null, new AccessibilityServiceBridge$startHealthChecks$1(this, null), 3);
    }

    private final void startLatencyFlushIfNeeded() {
        Job job = this.latencyFlushJob;
        if (job == null || !job.isActive()) {
            this.latencyFlushJob = BuildersKt.m15240d(this.bridgeScope, null, null, new AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(this, null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void teardownAndReconnect() {
        IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
        IBinder asBinder = iFlowAccessibilityService != null ? iFlowAccessibilityService.asBinder() : null;
        markUnexpectedlyDisconnected();
        if (asBinder != null && this.deathRecipientLinked.getAndSet(false)) {
            try {
                asBinder.unlinkToDeath(this.deathRecipient, 0);
            } catch (NoSuchElementException unused) {
            }
        }
        try {
            this.context.unbindService(this.serviceConnection);
        } catch (Exception unused2) {
        }
        this.isBound.set(false);
        scheduleReconnect();
    }

    public final void bind() {
        if (this.isShuttingDown.get()) {
            return;
        }
        startLatencyFlushIfNeeded();
        if (this.isBound.getAndSet(true)) {
            return;
        }
        Intent intent = new Intent(this.context, (Class<?>) AccessibilityBridgeService.class);
        try {
            if (this.context.bindService(intent, this.serviceConnection, 1)) {
                FlowLoggerKt.logd(TAG, "Binding to AccessibilityBridgeService");
                return;
            }
            FlowLoggerKt.loge$default(TAG, "bindService returned false for AccessibilityBridgeService (" + intent + ")", (Throwable) null, 4, (Object) null);
            this.isBound.set(false);
            scheduleReconnect();
        } catch (Exception e) {
            db0.m9174x("Failed to bind: ", e.getMessage(), TAG, e);
            this.isBound.set(false);
            scheduleReconnect();
        }
    }

    public final void cancelPendingVerification() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.cancelPendingVerification();
            }
        } catch (Exception unused) {
        }
    }

    public final Object captureFieldSnapshot(boolean z, nv0<? super FieldSnapshotResult> nv0Var) {
        FieldSnapshotResult fieldSnapshotResult = FieldSnapshotResult.INSTANCE.getNULL();
        C2393g5 c2393g5 = new C2393g5();
        c2393g5.f18769d = z;
        VarHandle.storeStoreFence();
        return ipcCall$default(this, "captureFieldSnapshot", fieldSnapshotResult, null, c2393g5, nv0Var, 4, null);
    }

    public final void clearDictationStartSnapshot() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.clearDictationStartSnapshot();
            }
        } catch (Exception unused) {
        }
    }

    public final Object extractNearestTexts(boolean z, String str, nv0<? super NearestTextResult> nv0Var) {
        NearestTextResult nearestTextResult = NearestTextResult.INSTANCE.getNULL();
        C2304f5 c2304f5 = new C2304f5(0);
        c2304f5.f17732e = z;
        c2304f5.f17733i = str;
        VarHandle.storeStoreFence();
        return ipcCall("extractNearestTexts", nearestTextResult, IPC_METHOD_EXTRACT_NEAREST_TEXTS, c2304f5, nv0Var);
    }

    public final StateFlow<ConnectionState> getConnectionState() {
        return this.connectionState;
    }

    public final String getCurrentBrowserUrl() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService == null) {
                return null;
            }
            String currentBrowserUrl = iFlowAccessibilityService.getCurrentBrowserUrl();
            if (currentBrowserUrl == null) {
                return null;
            }
            return currentBrowserUrl;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getCurrentPackageName() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService == null) {
                return null;
            }
            String currentPackageName = iFlowAccessibilityService.getCurrentPackageName();
            if (currentPackageName == null) {
                return null;
            }
            return currentPackageName;
        } catch (Exception unused) {
            return null;
        }
    }

    public final AccessibilityStateSnapshot getStateSnapshot() {
        AccessibilityStateSnapshot unavailable = AccessibilityStateSnapshot.INSTANCE.getUNAVAILABLE();
        IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
        if (iFlowAccessibilityService == null) {
            return unavailable;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            AccessibilityStateSnapshot stateSnapshot = iFlowAccessibilityService.getStateSnapshot();
            stateSnapshot.getClass();
            this.ipcLatencyTracker.record(IPC_METHOD_GET_STATE_SNAPSHOT, SystemClock.elapsedRealtime() - elapsedRealtime);
            return stateSnapshot;
        } catch (Exception unused) {
            return unavailable;
        }
    }

    public final Object insertText(String str, InsertionArm insertionArm, nv0<? super InsertTextResult> nv0Var) {
        String str2;
        InsertTextResult insertTextResult = new InsertTextResult(false, "IPC_FAILED");
        int i = WhenMappings.$EnumSwitchMapping$0[insertionArm.ordinal()];
        int i2 = 1;
        if (i == 1) {
            str2 = IPC_METHOD_INSERT_TEXT;
        } else {
            if (i != 2) {
                ra0.m18540d();
                return null;
            }
            str2 = IPC_METHOD_INSERT_TEXT_V3;
        }
        String str3 = str2;
        C3889y c3889y = new C3889y(i2);
        c3889y.f42851e = str;
        c3889y.f42852i = insertionArm;
        VarHandle.storeStoreFence();
        return ipcCall("insertText", insertTextResult, str3, c3889y, nv0Var);
    }

    public final boolean isCurrentAppRestrictedBankingApp() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                return iFlowAccessibilityService.isCurrentAppRestrictedBankingApp();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isKeyboardVisible() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                return iFlowAccessibilityService.isKeyboardVisible();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isStaleCallback(IBinder reportedBinder) {
        IFlowAccessibilityService iFlowAccessibilityService;
        IBinder asBinder;
        if (reportedBinder == null || (iFlowAccessibilityService = this.aidlService) == null || (asBinder = iFlowAccessibilityService.asBinder()) == null) {
            return false;
        }
        return !reportedBinder.equals(asBinder);
    }

    public final void onRemoteServiceDestroyed(IBinder reportedBinder) {
        IFlowAccessibilityService iFlowAccessibilityService;
        IBinder asBinder;
        if (!Intrinsics.m14858c(Looper.myLooper(), Looper.getMainLooper())) {
            ra0.m18551p("onRemoteServiceDestroyed must be called on the Main thread");
            return;
        }
        if (this.isShuttingDown.get() || (iFlowAccessibilityService = this.aidlService) == null || (asBinder = iFlowAccessibilityService.asBinder()) == null) {
            return;
        }
        if (reportedBinder != null && !reportedBinder.equals(asBinder)) {
            FlowLoggerKt.logd(TAG, "Stale onAccessibilityServiceDestroyed — bridge has rebound to a fresh service; ignoring");
        } else {
            FlowLoggerKt.logw$default(TAG, "FlowAccessibilityService destroyed (callback) — unbinding and reconnecting", (Throwable) null, 4, (Object) null);
            teardownAndReconnect();
        }
    }

    public final void reconnectNow() {
        if (!this.isShuttingDown.get() && this.aidlService == null) {
            Job job = this.reconnectJob;
            if (job != null) {
                job.mo15328e(null);
            }
            this.currentBackoffMs = 1000L;
            this.reconnectAttempt = 0;
            this.nullBindingCount.set(0);
            this.parkLogged.set(false);
            this.reconnectJob = BuildersKt.m15240d(this.bridgeScope, null, null, new AccessibilityServiceBridge$reconnectNow$1(this, null), 3);
        }
    }

    public final void refreshBrowserUrl() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.refreshBrowserUrl();
            }
        } catch (Exception unused) {
        }
    }

    public final void requestFocusReEvaluation() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.requestFocusReEvaluation();
            }
        } catch (Exception unused) {
        }
    }

    public final boolean sawNullBinding() {
        return this.nullBindingSeen.get();
    }

    public final void setAxInsertionVerificationEnabled(boolean enabled) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setAxInsertionVerificationEnabled(enabled);
            }
        } catch (Exception unused) {
        }
    }

    public final void setCallback(IAccessibilityCallback cb) {
        cb.getClass();
        this.callback = cb;
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.registerCallback(cb);
            }
        } catch (Exception e) {
            FlowLoggerKt.logw$default(TAG, db0.m9159i("Failed to register callback: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
    }

    public final void setContextAwarenessEnabled(boolean enabled) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setContextAwarenessEnabled(enabled);
            }
        } catch (Exception unused) {
        }
    }

    public final void setCurrentTranscriptionId(String transcriptionId) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setCurrentTranscriptionId(transcriptionId);
            }
        } catch (Exception unused) {
        }
    }

    public final void setDictationActive(boolean active) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setDictationActive(active);
            }
        } catch (Exception unused) {
        }
    }

    public final void setDictationStartSnapshot(FieldSnapshotResult snapshot) {
        snapshot.getClass();
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setDictationStartSnapshot(snapshot);
            }
        } catch (Exception unused) {
        }
    }

    public final void setGenericActionSetTextFallbackEnabled(boolean enabled) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setGenericActionSetTextFallbackEnabled(enabled);
            }
        } catch (Exception unused) {
        }
    }

    public final void setImeReacquireInCallUiEnabled(boolean enabled) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setImeReacquireInCallUiEnabled(enabled);
            }
        } catch (Exception unused) {
        }
    }

    public final void setImeReacquireSystemSurfacesEnabled(boolean enabled) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setImeReacquireSystemSurfacesEnabled(enabled);
            }
        } catch (Exception unused) {
        }
    }

    public final void setInsertionExperimentVariant(String variant) {
        variant.getClass();
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setInsertionExperimentVariant(variant);
            }
        } catch (Exception unused) {
        }
    }

    public final void setReconnectPaused(boolean paused) {
        synchronized (this.pauseLock) {
            try {
                if (this.reconnectPaused == paused) {
                    return;
                }
                this.reconnectPaused = paused;
                if (paused) {
                    Job job = this.reconnectJob;
                    if (job != null) {
                        job.mo15328e(null);
                    }
                    this.isReconnecting.set(false);
                    return;
                }
                if (this.isShuttingDown.get() || this.aidlService != null) {
                    return;
                }
                this.isBound.set(false);
                scheduleReconnect();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setShortBackoffActive(boolean active) {
        if (this.shortBackoffActive == active) {
            return;
        }
        this.shortBackoffActive = active;
        AtomicBoolean atomicBoolean = this.backoffCapEventEmitted;
        if (!active) {
            atomicBoolean.set(false);
            return;
        }
        if (atomicBoolean.compareAndSet(false, true)) {
            long j = this.currentBackoffMs;
            emitAnalytics(new AnalyticsEvent.DiagnosticsEvent.BridgeReconnectBackoffCapped(C3248c.m14838f(new Pair("previous_backoff_ms", Long.valueOf(j)), new Pair("clamped_to_ms", 10000L), new Pair("was_above_cap", Boolean.valueOf(j > 10000)))));
        }
        if (this.currentBackoffMs > 10000) {
            this.currentBackoffMs = 10000L;
        }
    }

    public final void setSurroundingTextNullFallbackEnabled(boolean enabled) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setSurroundingTextNullFallbackEnabled(enabled);
            }
        } catch (Exception unused) {
        }
    }

    public final void setTickTimeNudgeReadOnly(boolean readOnly) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.setTickTimeNudgeReadOnly(readOnly);
            }
        } catch (Exception unused) {
        }
    }

    public final void startShakeDetection() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.startShakeDetection();
            }
        } catch (Exception unused) {
        }
    }

    public final void stopShakeDetection() {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                iFlowAccessibilityService.stopShakeDetection();
            }
        } catch (Exception unused) {
        }
    }

    public final void unbind() {
        this.isShuttingDown.set(true);
        AccessibilityServiceStateHolder.INSTANCE.onUnboundIntentionally();
        emitLatencyBatch();
        CoroutineScopeKt.m15288b(this.bridgeScope, null);
        this.latencyFlushJob = null;
        try {
            IAccessibilityCallback iAccessibilityCallback = this.callback;
            if (iAccessibilityCallback != null) {
                try {
                    IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
                    if (iFlowAccessibilityService != null) {
                        iFlowAccessibilityService.unregisterCallback(iAccessibilityCallback);
                    }
                } catch (Exception unused) {
                }
            }
            this.aidlService = null;
            if (this.isBound.getAndSet(false)) {
                this.context.unbindService(this.serviceConnection);
            }
        } catch (Exception e) {
            FlowLoggerKt.logw$default(TAG, db0.m9159i("Error during unbind: ", e.getMessage()), (Throwable) null, 4, (Object) null);
        }
        this._connectionState.setValue(ConnectionState.Disconnected.INSTANCE);
    }

    private final void safeIpc(Function1<? super IFlowAccessibilityService, Unit> block) {
        try {
            IFlowAccessibilityService iFlowAccessibilityService = this.aidlService;
            if (iFlowAccessibilityService != null) {
                block.invoke(iFlowAccessibilityService);
            }
        } catch (Exception unused) {
        }
    }

    public AccessibilityServiceBridge(Context context, CoroutineDispatcher coroutineDispatcher, Function1 function1, Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? Dispatchers.f28594a : coroutineDispatcher, (i & 4) != 0 ? new C3421m4(3) : function1, (i & 8) != 0 ? new C2302f3(26) : function0, (i & 16) != 0 ? new C2302f3(27) : function02);
    }
}

// ===== FILE: com/wispr/flowapp/ipc/AccessibilityStateSnapshot.java =====
package com.wispr.flowapp.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\nÊ\u0001\u0002\b!Ê\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityStateSnapshot;", "Landroid/os/Parcelable;", "isKeyboardVisible", "", "currentPackageName", "", "currentBrowserUrl", "isRestrictedBankingApp", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Z)V", "()Z", "getCurrentPackageName", "()Ljava/lang/String;", "getCurrentBrowserUrl", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app", "Lkotlinx/parcelize/Parcelize;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AccessibilityStateSnapshot implements Parcelable {
    public static final int $stable = 0;
    private final String currentBrowserUrl;
    private final String currentPackageName;
    private final boolean isKeyboardVisible;
    private final boolean isRestrictedBankingApp;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<AccessibilityStateSnapshot> CREATOR = new Creator();
    private static final AccessibilityStateSnapshot UNAVAILABLE = new AccessibilityStateSnapshot(false, null, null, false);

    public AccessibilityStateSnapshot(boolean z, String str, String str2, boolean z2) {
        this.isKeyboardVisible = z;
        this.currentPackageName = str;
        this.currentBrowserUrl = str2;
        this.isRestrictedBankingApp = z2;
    }

    public static /* synthetic */ AccessibilityStateSnapshot copy$default(AccessibilityStateSnapshot accessibilityStateSnapshot, boolean z, String str, String str2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = accessibilityStateSnapshot.isKeyboardVisible;
        }
        if ((i & 2) != 0) {
            str = accessibilityStateSnapshot.currentPackageName;
        }
        if ((i & 4) != 0) {
            str2 = accessibilityStateSnapshot.currentBrowserUrl;
        }
        if ((i & 8) != 0) {
            z2 = accessibilityStateSnapshot.isRestrictedBankingApp;
        }
        return accessibilityStateSnapshot.copy(z, str, str2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsKeyboardVisible() {
        return this.isKeyboardVisible;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCurrentPackageName() {
        return this.currentPackageName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCurrentBrowserUrl() {
        return this.currentBrowserUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsRestrictedBankingApp() {
        return this.isRestrictedBankingApp;
    }

    public final AccessibilityStateSnapshot copy(boolean isKeyboardVisible, String currentPackageName, String currentBrowserUrl, boolean isRestrictedBankingApp) {
        return new AccessibilityStateSnapshot(isKeyboardVisible, currentPackageName, currentBrowserUrl, isRestrictedBankingApp);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessibilityStateSnapshot)) {
            return false;
        }
        AccessibilityStateSnapshot accessibilityStateSnapshot = (AccessibilityStateSnapshot) other;
        return this.isKeyboardVisible == accessibilityStateSnapshot.isKeyboardVisible && Intrinsics.m14858c(this.currentPackageName, accessibilityStateSnapshot.currentPackageName) && Intrinsics.m14858c(this.currentBrowserUrl, accessibilityStateSnapshot.currentBrowserUrl) && this.isRestrictedBankingApp == accessibilityStateSnapshot.isRestrictedBankingApp;
    }

    public final String getCurrentBrowserUrl() {
        return this.currentBrowserUrl;
    }

    public final String getCurrentPackageName() {
        return this.currentPackageName;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isKeyboardVisible) * 31;
        String str = this.currentPackageName;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currentBrowserUrl;
        return Boolean.hashCode(this.isRestrictedBankingApp) + ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isKeyboardVisible() {
        return this.isKeyboardVisible;
    }

    public final boolean isRestrictedBankingApp() {
        return this.isRestrictedBankingApp;
    }

    public String toString() {
        return "AccessibilityStateSnapshot(isKeyboardVisible=" + this.isKeyboardVisible + ", currentPackageName=" + this.currentPackageName + ", currentBrowserUrl=" + this.currentBrowserUrl + ", isRestrictedBankingApp=" + this.isRestrictedBankingApp + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.isKeyboardVisible ? 1 : 0);
        dest.writeString(this.currentPackageName);
        dest.writeString(this.currentBrowserUrl);
        dest.writeInt(this.isRestrictedBankingApp ? 1 : 0);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/AccessibilityStateSnapshot$Companion;", "", "<init>", "()V", "UNAVAILABLE", "Lcom/wispr/flowapp/ipc/AccessibilityStateSnapshot;", "getUNAVAILABLE", "()Lcom/wispr/flowapp/ipc/AccessibilityStateSnapshot;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessibilityStateSnapshot getUNAVAILABLE() {
            return AccessibilityStateSnapshot.UNAVAILABLE;
        }

        private Companion() {
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final class Creator implements Parcelable.Creator<AccessibilityStateSnapshot> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccessibilityStateSnapshot createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AccessibilityStateSnapshot(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AccessibilityStateSnapshot[] newArray(int i) {
            return new AccessibilityStateSnapshot[i];
        }
    }
}

// ===== FILE: com/wispr/flowapp/ipc/BridgeReconnectPolicy.java =====
package com.wispr.flowapp.ipc;

import com.wispr.data.flowbar.AccessibilityBindingState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0007J\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/BridgeReconnectPolicy;", "", "<init>", "()V", "QUICK_NULL_BINDINGS", "", "GHOST_BACKSTOP_MS", "", "DISABLED_BACKSTOP_MS", "nextDelayMs", "parkingEnabled", "", "nullBindings", "binding", "Lcom/wispr/data/flowbar/AccessibilityBindingState;", "backoffMs", "shouldReconnectOnServicesChange", "wasRevoked", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BridgeReconnectPolicy {
    public static final int $stable = 0;
    public static final long DISABLED_BACKSTOP_MS = 900000;
    public static final long GHOST_BACKSTOP_MS = 300000;
    public static final BridgeReconnectPolicy INSTANCE = new BridgeReconnectPolicy();
    public static final int QUICK_NULL_BINDINGS = 3;

    private BridgeReconnectPolicy() {
    }

    public final long nextDelayMs(boolean parkingEnabled, int nullBindings, AccessibilityBindingState binding, long backoffMs) {
        if (parkingEnabled && nullBindings >= 3 && binding != null) {
            Boolean boundPerManager = binding.getBoundPerManager();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.m14858c(boundPerManager, bool)) {
                return Math.max(backoffMs, Intrinsics.m14858c(binding.getEnabledInSettings(), bool) ? 900000L : 300000L);
            }
        }
        return backoffMs;
    }

    public final boolean shouldReconnectOnServicesChange(AccessibilityBindingState binding, boolean wasRevoked) {
        binding.getClass();
        Boolean boundPerManager = binding.getBoundPerManager();
        return boundPerManager == null || boundPerManager.booleanValue() || (wasRevoked && Intrinsics.m14858c(binding.getEnabledInSettings(), Boolean.TRUE));
    }
}

// ===== FILE: com/wispr/flowapp/ipc/C1833a.java =====
package com.wispr.flowapp.ipc;

import com.wispr.flowapp.ipc.IpcLatencyTracker;
import kotlin.jvm.functions.Function1;

/* renamed from: com.wispr.flowapp.ipc.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1833a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        IpcLatencyTracker.MethodState record$lambda$0;
        record$lambda$0 = IpcLatencyTracker.record$lambda$0((String) obj);
        return record$lambda$0;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/C1834b.java =====
package com.wispr.flowapp.ipc;

import com.wispr.flowapp.ipc.IpcLatencyTracker;
import java.util.function.Function;

/* renamed from: com.wispr.flowapp.ipc.b */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1834b implements Function {

    /* renamed from: a */
    public /* synthetic */ C1833a f13791a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        IpcLatencyTracker.MethodState record$lambda$1;
        record$lambda$1 = IpcLatencyTracker.record$lambda$1(this.f13791a, obj);
        return record$lambda$1;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/FieldSnapshotResult.java =====
package com.wispr.flowapp.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.sx2;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0001:B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0091\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010.\u001a\u00020/J\u0014\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020/HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020/R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014Ê\u0001\u0002\b<Ê\u0001\f\b=\u0012\b\b>\u0012\u0004\b\u0003\u0010\u0002¨\u0006;"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/FieldSnapshotResult;", "Landroid/os/Parcelable;", "packageName", "", "className", "viewIdResourceName", "textBeforeCursor", "textAfterCursor", "selectedText", "capturedAtMs", "", "nodeIdentityHash", "boundsIndependentHash", "isNull", "", "hintText", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJZLjava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getClassName", "getViewIdResourceName", "getTextBeforeCursor", "getTextAfterCursor", "getSelectedText", "getCapturedAtMs", "()J", "getNodeIdentityHash", "getBoundsIndependentHash", "()Z", "getHintText", "getContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app", "Lkotlinx/parcelize/Parcelize;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FieldSnapshotResult implements Parcelable {
    public static final int $stable = 0;
    private final long boundsIndependentHash;
    private final long capturedAtMs;
    private final String className;
    private final String contentDescription;
    private final String hintText;
    private final boolean isNull;
    private final long nodeIdentityHash;
    private final String packageName;
    private final String selectedText;
    private final String textAfterCursor;
    private final String textBeforeCursor;
    private final String viewIdResourceName;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<FieldSnapshotResult> CREATOR = new Creator();
    private static final FieldSnapshotResult NULL = new FieldSnapshotResult(null, null, null, null, null, null, 0, 0, 0, true, null, null, 3072, null);

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ FieldSnapshotResult(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, long r25, long r27, long r29, boolean r31, java.lang.String r32, java.lang.String r33, int r34, kotlin.jvm.internal.DefaultConstructorMarker r35) {
        /*
            r18 = this;
            r0 = r34
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L9
            r1 = 0
            r15 = r1
            goto Lb
        L9:
            r15 = r31
        Lb:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r2 = 0
            if (r1 == 0) goto L13
            r16 = r2
            goto L15
        L13:
            r16 = r32
        L15:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L30
            r17 = r2
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r11 = r27
            r13 = r29
            r2 = r18
            goto L46
        L30:
            r17 = r33
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r11 = r27
            r13 = r29
        L46:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.flowapp.ipc.FieldSnapshotResult.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, long, boolean, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsNull() {
        return this.isNull;
    }

    /* renamed from: component11, reason: from getter */
    public final String getHintText() {
        return this.hintText;
    }

    /* renamed from: component12, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component2, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* renamed from: component3, reason: from getter */
    public final String getViewIdResourceName() {
        return this.viewIdResourceName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTextBeforeCursor() {
        return this.textBeforeCursor;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTextAfterCursor() {
        return this.textAfterCursor;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSelectedText() {
        return this.selectedText;
    }

    /* renamed from: component7, reason: from getter */
    public final long getCapturedAtMs() {
        return this.capturedAtMs;
    }

    /* renamed from: component8, reason: from getter */
    public final long getNodeIdentityHash() {
        return this.nodeIdentityHash;
    }

    /* renamed from: component9, reason: from getter */
    public final long getBoundsIndependentHash() {
        return this.boundsIndependentHash;
    }

    public final FieldSnapshotResult copy(String packageName, String className, String viewIdResourceName, String textBeforeCursor, String textAfterCursor, String selectedText, long capturedAtMs, long nodeIdentityHash, long boundsIndependentHash, boolean isNull, String hintText, String contentDescription) {
        return new FieldSnapshotResult(packageName, className, viewIdResourceName, textBeforeCursor, textAfterCursor, selectedText, capturedAtMs, nodeIdentityHash, boundsIndependentHash, isNull, hintText, contentDescription);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FieldSnapshotResult)) {
            return false;
        }
        FieldSnapshotResult fieldSnapshotResult = (FieldSnapshotResult) other;
        return Intrinsics.m14858c(this.packageName, fieldSnapshotResult.packageName) && Intrinsics.m14858c(this.className, fieldSnapshotResult.className) && Intrinsics.m14858c(this.viewIdResourceName, fieldSnapshotResult.viewIdResourceName) && Intrinsics.m14858c(this.textBeforeCursor, fieldSnapshotResult.textBeforeCursor) && Intrinsics.m14858c(this.textAfterCursor, fieldSnapshotResult.textAfterCursor) && Intrinsics.m14858c(this.selectedText, fieldSnapshotResult.selectedText) && this.capturedAtMs == fieldSnapshotResult.capturedAtMs && this.nodeIdentityHash == fieldSnapshotResult.nodeIdentityHash && this.boundsIndependentHash == fieldSnapshotResult.boundsIndependentHash && this.isNull == fieldSnapshotResult.isNull && Intrinsics.m14858c(this.hintText, fieldSnapshotResult.hintText) && Intrinsics.m14858c(this.contentDescription, fieldSnapshotResult.contentDescription);
    }

    public final long getBoundsIndependentHash() {
        return this.boundsIndependentHash;
    }

    public final long getCapturedAtMs() {
        return this.capturedAtMs;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final long getNodeIdentityHash() {
        return this.nodeIdentityHash;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSelectedText() {
        return this.selectedText;
    }

    public final String getTextAfterCursor() {
        return this.textAfterCursor;
    }

    public final String getTextBeforeCursor() {
        return this.textBeforeCursor;
    }

    public final String getViewIdResourceName() {
        return this.viewIdResourceName;
    }

    public int hashCode() {
        String str = this.packageName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.className;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.viewIdResourceName;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textBeforeCursor;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textAfterCursor;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectedText;
        int m20973e = xp5.m20973e(sx2.m19170b(sx2.m19170b(sx2.m19170b((hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.capturedAtMs), 31, this.nodeIdentityHash), 31, this.boundsIndependentHash), 31, this.isNull);
        String str7 = this.hintText;
        int hashCode6 = (m20973e + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.contentDescription;
        return hashCode6 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isNull() {
        return this.isNull;
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.className;
        String str3 = this.viewIdResourceName;
        String str4 = this.textBeforeCursor;
        String str5 = this.textAfterCursor;
        String str6 = this.selectedText;
        long j = this.capturedAtMs;
        long j2 = this.nodeIdentityHash;
        long j3 = this.boundsIndependentHash;
        boolean z = this.isNull;
        String str7 = this.hintText;
        String str8 = this.contentDescription;
        StringBuilder m11491m = AbstractC2387g.m11491m("FieldSnapshotResult(packageName=", str, ", className=", str2, ", viewIdResourceName=");
        xp5.m20992x(m11491m, str3, ", textBeforeCursor=", str4, ", textAfterCursor=");
        xp5.m20992x(m11491m, str5, ", selectedText=", str6, ", capturedAtMs=");
        m11491m.append(j);
        AbstractC2387g.m11477C(m11491m, ", nodeIdentityHash=", j2, ", boundsIndependentHash=");
        m11491m.append(j3);
        m11491m.append(", isNull=");
        m11491m.append(z);
        xp5.m20992x(m11491m, ", hintText=", str7, ", contentDescription=", str8);
        m11491m.append(")");
        return m11491m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.packageName);
        dest.writeString(this.className);
        dest.writeString(this.viewIdResourceName);
        dest.writeString(this.textBeforeCursor);
        dest.writeString(this.textAfterCursor);
        dest.writeString(this.selectedText);
        dest.writeLong(this.capturedAtMs);
        dest.writeLong(this.nodeIdentityHash);
        dest.writeLong(this.boundsIndependentHash);
        dest.writeInt(this.isNull ? 1 : 0);
        dest.writeString(this.hintText);
        dest.writeString(this.contentDescription);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/FieldSnapshotResult$Companion;", "", "<init>", "()V", "NULL", "Lcom/wispr/flowapp/ipc/FieldSnapshotResult;", "getNULL", "()Lcom/wispr/flowapp/ipc/FieldSnapshotResult;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FieldSnapshotResult getNULL() {
            return FieldSnapshotResult.NULL;
        }

        private Companion() {
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final class Creator implements Parcelable.Creator<FieldSnapshotResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FieldSnapshotResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new FieldSnapshotResult(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FieldSnapshotResult[] newArray(int i) {
            return new FieldSnapshotResult[i];
        }
    }

    public FieldSnapshotResult(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, long j3, boolean z, String str7, String str8) {
        this.packageName = str;
        this.className = str2;
        this.viewIdResourceName = str3;
        this.textBeforeCursor = str4;
        this.textAfterCursor = str5;
        this.selectedText = str6;
        this.capturedAtMs = j;
        this.nodeIdentityHash = j2;
        this.boundsIndependentHash = j3;
        this.isNull = z;
        this.hintText = str7;
        this.contentDescription = str8;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/IAccessibilityAttachBridge.java =====
package com.wispr.flowapp.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.wispr.flowapp.ipc.IAccessibilityAttachListener;

/* loaded from: classes2.dex */
public interface IAccessibilityAttachBridge extends IInterface {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IAccessibilityAttachBridge";

    public static class Default implements IAccessibilityAttachBridge {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
        public void clearAttachListener() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
        public IBinder getAccessibilityService() throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
        public int getPid() throws RemoteException {
            return 0;
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
        public void setAttachListener(IAccessibilityAttachListener iAccessibilityAttachListener) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAccessibilityAttachBridge {
        static final int TRANSACTION_clearAttachListener = 4;
        static final int TRANSACTION_getAccessibilityService = 1;
        static final int TRANSACTION_getPid = 2;
        static final int TRANSACTION_setAttachListener = 3;

        public static class Proxy implements IAccessibilityAttachBridge {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
            public void clearAttachListener() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityAttachBridge.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
            public IBinder getAccessibilityService() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityAttachBridge.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IAccessibilityAttachBridge.DESCRIPTOR;
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
            public int getPid() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityAttachBridge.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityAttachBridge
            public void setAttachListener(IAccessibilityAttachListener iAccessibilityAttachListener) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityAttachBridge.DESCRIPTOR);
                    obtain.writeStrongInterface(iAccessibilityAttachListener);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAccessibilityAttachBridge.DESCRIPTOR);
        }

        public static IAccessibilityAttachBridge asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAccessibilityAttachBridge.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAccessibilityAttachBridge)) ? new Proxy(iBinder) : (IAccessibilityAttachBridge) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAccessibilityAttachBridge.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAccessibilityAttachBridge.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                IBinder accessibilityService = getAccessibilityService();
                parcel2.writeNoException();
                parcel2.writeStrongBinder(accessibilityService);
            } else if (i == 2) {
                int pid = getPid();
                parcel2.writeNoException();
                parcel2.writeInt(pid);
            } else if (i == 3) {
                setAttachListener(IAccessibilityAttachListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                clearAttachListener();
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void clearAttachListener() throws RemoteException;

    IBinder getAccessibilityService() throws RemoteException;

    int getPid() throws RemoteException;

    void setAttachListener(IAccessibilityAttachListener iAccessibilityAttachListener) throws RemoteException;
}

// ===== FILE: com/wispr/flowapp/ipc/IAccessibilityAttachListener.java =====
package com.wispr.flowapp.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IAccessibilityAttachListener extends IInterface {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IAccessibilityAttachListener";

    public static class Default implements IAccessibilityAttachListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityAttachListener
        public void onAttached() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAccessibilityAttachListener {
        static final int TRANSACTION_onAttached = 1;

        public static class Proxy implements IAccessibilityAttachListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAccessibilityAttachListener.DESCRIPTOR;
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityAttachListener
            public void onAttached() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityAttachListener.DESCRIPTOR);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAccessibilityAttachListener.DESCRIPTOR);
        }

        public static IAccessibilityAttachListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAccessibilityAttachListener.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAccessibilityAttachListener)) ? new Proxy(iBinder) : (IAccessibilityAttachListener) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAccessibilityAttachListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAccessibilityAttachListener.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onAttached();
            return true;
        }
    }

    void onAttached() throws RemoteException;
}

// ===== FILE: com/wispr/flowapp/ipc/IAccessibilityCallback.java =====
package com.wispr.flowapp.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IAccessibilityCallback extends IInterface {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IAccessibilityCallback";

    public static class Default implements IAccessibilityCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
        public void onAccessibilityServiceDestroyed(IBinder iBinder) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
        public void onAnalyticsEvent(String str, String str2) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
        public void onFocusStateChanged(int i, int i2, String str, String str2, String str3, int i3, boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
        public void onInsertionFailedCopyToClipboard(String str) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
        public void onShakeTriggered() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
        public void onTypingDetected() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAccessibilityCallback {
        static final int TRANSACTION_onAccessibilityServiceDestroyed = 6;
        static final int TRANSACTION_onAnalyticsEvent = 5;
        static final int TRANSACTION_onFocusStateChanged = 1;
        static final int TRANSACTION_onInsertionFailedCopyToClipboard = 4;
        static final int TRANSACTION_onShakeTriggered = 3;
        static final int TRANSACTION_onTypingDetected = 2;

        public static class Proxy implements IAccessibilityCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAccessibilityCallback.DESCRIPTOR;
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
            public void onAccessibilityServiceDestroyed(IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityCallback.DESCRIPTOR);
                    obtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(6, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
            public void onAnalyticsEvent(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityCallback.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
            public void onFocusStateChanged(int i, int i2, String str, String str2, String str3, int i3, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i3);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
            public void onInsertionFailedCopyToClipboard(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityCallback.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
            public void onShakeTriggered() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityCallback.DESCRIPTOR);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IAccessibilityCallback
            public void onTypingDetected() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IAccessibilityCallback.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IAccessibilityCallback.DESCRIPTOR);
        }

        public static IAccessibilityCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IAccessibilityCallback.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAccessibilityCallback)) ? new Proxy(iBinder) : (IAccessibilityCallback) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAccessibilityCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAccessibilityCallback.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    onFocusStateChanged(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 2:
                    onTypingDetected();
                    return true;
                case 3:
                    onShakeTriggered();
                    return true;
                case 4:
                    onInsertionFailedCopyToClipboard(parcel.readString());
                    return true;
                case 5:
                    onAnalyticsEvent(parcel.readString(), parcel.readString());
                    return true;
                case 6:
                    onAccessibilityServiceDestroyed(parcel.readStrongBinder());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onAccessibilityServiceDestroyed(IBinder iBinder) throws RemoteException;

    void onAnalyticsEvent(String str, String str2) throws RemoteException;

    void onFocusStateChanged(int i, int i2, String str, String str2, String str3, int i3, boolean z) throws RemoteException;

    void onInsertionFailedCopyToClipboard(String str) throws RemoteException;

    void onShakeTriggered() throws RemoteException;

    void onTypingDetected() throws RemoteException;
}

// ===== FILE: com/wispr/flowapp/ipc/IFlowAccessibilityService.java =====
package com.wispr.flowapp.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.wispr.flowapp.ipc.IAccessibilityCallback;

/* loaded from: classes2.dex */
public interface IFlowAccessibilityService extends IInterface {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IFlowAccessibilityService";

    public static class Default implements IFlowAccessibilityService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void cancelPendingVerification() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public FieldSnapshotResult captureFieldSnapshot(boolean z) throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void clearDictationStartSnapshot() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public NearestTextResult extractNearestTexts(boolean z, String str) throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public String getCurrentBrowserUrl() throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public String getCurrentPackageName() throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public AccessibilityStateSnapshot getStateSnapshot() throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public InsertTextResult insertText(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public boolean isCurrentAppRestrictedBankingApp() throws RemoteException {
            return false;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public boolean isKeyboardVisible() throws RemoteException {
            return false;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public boolean ping() throws RemoteException {
            return false;
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void refreshBrowserUrl() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void registerCallback(IAccessibilityCallback iAccessibilityCallback) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void requestFocusReEvaluation() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setAxInsertionVerificationEnabled(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setContextAwarenessEnabled(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setCurrentTranscriptionId(String str) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setDictationActive(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setDictationStartSnapshot(FieldSnapshotResult fieldSnapshotResult) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setGenericActionSetTextFallbackEnabled(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setImeReacquireInCallUiEnabled(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setImeReacquireSystemSurfacesEnabled(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setInsertionExperimentVariant(String str) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setSurroundingTextNullFallbackEnabled(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void setTickTimeNudgeReadOnly(boolean z) throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void startShakeDetection() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void stopShakeDetection() throws RemoteException {
        }

        @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
        public void unregisterCallback(IAccessibilityCallback iAccessibilityCallback) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IFlowAccessibilityService {
        static final int TRANSACTION_cancelPendingVerification = 10;
        static final int TRANSACTION_captureFieldSnapshot = 2;
        static final int TRANSACTION_clearDictationStartSnapshot = 11;
        static final int TRANSACTION_extractNearestTexts = 3;
        static final int TRANSACTION_getCurrentBrowserUrl = 6;
        static final int TRANSACTION_getCurrentPackageName = 5;
        static final int TRANSACTION_getStateSnapshot = 8;
        static final int TRANSACTION_insertText = 1;
        static final int TRANSACTION_isCurrentAppRestrictedBankingApp = 7;
        static final int TRANSACTION_isKeyboardVisible = 4;
        static final int TRANSACTION_ping = 22;
        static final int TRANSACTION_refreshBrowserUrl = 9;
        static final int TRANSACTION_registerCallback = 20;
        static final int TRANSACTION_requestFocusReEvaluation = 23;
        static final int TRANSACTION_setAxInsertionVerificationEnabled = 15;
        static final int TRANSACTION_setContextAwarenessEnabled = 14;
        static final int TRANSACTION_setCurrentTranscriptionId = 19;
        static final int TRANSACTION_setDictationActive = 13;
        static final int TRANSACTION_setDictationStartSnapshot = 12;
        static final int TRANSACTION_setGenericActionSetTextFallbackEnabled = 17;
        static final int TRANSACTION_setImeReacquireInCallUiEnabled = 27;
        static final int TRANSACTION_setImeReacquireSystemSurfacesEnabled = 26;
        static final int TRANSACTION_setInsertionExperimentVariant = 18;
        static final int TRANSACTION_setSurroundingTextNullFallbackEnabled = 16;
        static final int TRANSACTION_setTickTimeNudgeReadOnly = 28;
        static final int TRANSACTION_startShakeDetection = 24;
        static final int TRANSACTION_stopShakeDetection = 25;
        static final int TRANSACTION_unregisterCallback = 21;

        public static class Proxy implements IFlowAccessibilityService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void cancelPendingVerification() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(10, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public FieldSnapshotResult captureFieldSnapshot(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return (FieldSnapshotResult) _Parcel.readTypedObject(obtain2, FieldSnapshotResult.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void clearDictationStartSnapshot() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(11, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public NearestTextResult extractNearestTexts(boolean z, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeString(str);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return (NearestTextResult) _Parcel.readTypedObject(obtain2, NearestTextResult.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public String getCurrentBrowserUrl() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public String getCurrentPackageName() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IFlowAccessibilityService.DESCRIPTOR;
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public AccessibilityStateSnapshot getStateSnapshot() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return (AccessibilityStateSnapshot) _Parcel.readTypedObject(obtain2, AccessibilityStateSnapshot.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public InsertTextResult insertText(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return (InsertTextResult) _Parcel.readTypedObject(obtain2, InsertTextResult.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public boolean isCurrentAppRestrictedBankingApp() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public boolean isKeyboardVisible() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public boolean ping() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void refreshBrowserUrl() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(9, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void registerCallback(IAccessibilityCallback iAccessibilityCallback) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeStrongInterface(iAccessibilityCallback);
                    this.mRemote.transact(20, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void requestFocusReEvaluation() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(23, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setAxInsertionVerificationEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(15, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setContextAwarenessEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(14, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setCurrentTranscriptionId(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(19, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setDictationActive(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(13, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setDictationStartSnapshot(FieldSnapshotResult fieldSnapshotResult) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    _Parcel.writeTypedObject(obtain, fieldSnapshotResult, 0);
                    this.mRemote.transact(12, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setGenericActionSetTextFallbackEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(17, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setImeReacquireInCallUiEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(27, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setImeReacquireSystemSurfacesEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(26, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setInsertionExperimentVariant(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeString(str);
                    this.mRemote.transact(18, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setSurroundingTextNullFallbackEnabled(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(16, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void setTickTimeNudgeReadOnly(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(28, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void startShakeDetection() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(24, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void stopShakeDetection() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    this.mRemote.transact(25, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.wispr.flowapp.ipc.IFlowAccessibilityService
            public void unregisterCallback(IAccessibilityCallback iAccessibilityCallback) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IFlowAccessibilityService.DESCRIPTOR);
                    obtain.writeStrongInterface(iAccessibilityCallback);
                    this.mRemote.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IFlowAccessibilityService.DESCRIPTOR);
        }

        public static IFlowAccessibilityService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IFlowAccessibilityService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IFlowAccessibilityService)) ? new Proxy(iBinder) : (IFlowAccessibilityService) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IFlowAccessibilityService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IFlowAccessibilityService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    InsertTextResult insertText = insertText(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, insertText, 1);
                    return true;
                case 2:
                    FieldSnapshotResult captureFieldSnapshot = captureFieldSnapshot(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, captureFieldSnapshot, 1);
                    return true;
                case 3:
                    NearestTextResult extractNearestTexts = extractNearestTexts(parcel.readInt() != 0, parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, extractNearestTexts, 1);
                    return true;
                case 4:
                    boolean isKeyboardVisible = isKeyboardVisible();
                    parcel2.writeNoException();
                    parcel2.writeInt(isKeyboardVisible ? 1 : 0);
                    return true;
                case 5:
                    String currentPackageName = getCurrentPackageName();
                    parcel2.writeNoException();
                    parcel2.writeString(currentPackageName);
                    return true;
                case 6:
                    String currentBrowserUrl = getCurrentBrowserUrl();
                    parcel2.writeNoException();
                    parcel2.writeString(currentBrowserUrl);
                    return true;
                case 7:
                    boolean isCurrentAppRestrictedBankingApp = isCurrentAppRestrictedBankingApp();
                    parcel2.writeNoException();
                    parcel2.writeInt(isCurrentAppRestrictedBankingApp ? 1 : 0);
                    return true;
                case 8:
                    AccessibilityStateSnapshot stateSnapshot = getStateSnapshot();
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, stateSnapshot, 1);
                    return true;
                case 9:
                    refreshBrowserUrl();
                    return true;
                case 10:
                    cancelPendingVerification();
                    return true;
                case 11:
                    clearDictationStartSnapshot();
                    return true;
                case 12:
                    setDictationStartSnapshot((FieldSnapshotResult) _Parcel.readTypedObject(parcel, FieldSnapshotResult.CREATOR));
                    return true;
                case 13:
                    setDictationActive(parcel.readInt() != 0);
                    return true;
                case 14:
                    setContextAwarenessEnabled(parcel.readInt() != 0);
                    return true;
                case 15:
                    setAxInsertionVerificationEnabled(parcel.readInt() != 0);
                    return true;
                case 16:
                    setSurroundingTextNullFallbackEnabled(parcel.readInt() != 0);
                    return true;
                case 17:
                    setGenericActionSetTextFallbackEnabled(parcel.readInt() != 0);
                    return true;
                case 18:
                    setInsertionExperimentVariant(parcel.readString());
                    return true;
                case 19:
                    setCurrentTranscriptionId(parcel.readString());
                    return true;
                case 20:
                    registerCallback(IAccessibilityCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    unregisterCallback(IAccessibilityCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    boolean ping = ping();
                    parcel2.writeNoException();
                    parcel2.writeInt(ping ? 1 : 0);
                    return true;
                case 23:
                    requestFocusReEvaluation();
                    return true;
                case 24:
                    startShakeDetection();
                    return true;
                case 25:
                    stopShakeDetection();
                    return true;
                case 26:
                    setImeReacquireSystemSurfacesEnabled(parcel.readInt() != 0);
                    return true;
                case 27:
                    setImeReacquireInCallUiEnabled(parcel.readInt() != 0);
                    return true;
                case 28:
                    setTickTimeNudgeReadOnly(parcel.readInt() != 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void cancelPendingVerification() throws RemoteException;

    FieldSnapshotResult captureFieldSnapshot(boolean z) throws RemoteException;

    void clearDictationStartSnapshot() throws RemoteException;

    NearestTextResult extractNearestTexts(boolean z, String str) throws RemoteException;

    String getCurrentBrowserUrl() throws RemoteException;

    String getCurrentPackageName() throws RemoteException;

    AccessibilityStateSnapshot getStateSnapshot() throws RemoteException;

    InsertTextResult insertText(String str, String str2) throws RemoteException;

    boolean isCurrentAppRestrictedBankingApp() throws RemoteException;

    boolean isKeyboardVisible() throws RemoteException;

    boolean ping() throws RemoteException;

    void refreshBrowserUrl() throws RemoteException;

    void registerCallback(IAccessibilityCallback iAccessibilityCallback) throws RemoteException;

    void requestFocusReEvaluation() throws RemoteException;

    void setAxInsertionVerificationEnabled(boolean z) throws RemoteException;

    void setContextAwarenessEnabled(boolean z) throws RemoteException;

    void setCurrentTranscriptionId(String str) throws RemoteException;

    void setDictationActive(boolean z) throws RemoteException;

    void setDictationStartSnapshot(FieldSnapshotResult fieldSnapshotResult) throws RemoteException;

    void setGenericActionSetTextFallbackEnabled(boolean z) throws RemoteException;

    void setImeReacquireInCallUiEnabled(boolean z) throws RemoteException;

    void setImeReacquireSystemSurfacesEnabled(boolean z) throws RemoteException;

    void setInsertionExperimentVariant(String str) throws RemoteException;

    void setSurroundingTextNullFallbackEnabled(boolean z) throws RemoteException;

    void setTickTimeNudgeReadOnly(boolean z) throws RemoteException;

    void startShakeDetection() throws RemoteException;

    void stopShakeDetection() throws RemoteException;

    void unregisterCallback(IAccessibilityCallback iAccessibilityCallback) throws RemoteException;
}

// ===== FILE: com/wispr/flowapp/ipc/InsertTextResult.java =====
package com.wispr.flowapp.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\u0002\b\u001cÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/InsertTextResult;", "Landroid/os/Parcelable;", "succeeded", "", "failureReason", "", "<init>", "(ZLjava/lang/String;)V", "getSucceeded", "()Z", "getFailureReason", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app", "Lkotlinx/parcelize/Parcelize;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class InsertTextResult implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<InsertTextResult> CREATOR = new Creator();
    private final String failureReason;
    private final boolean succeeded;

    public /* synthetic */ InsertTextResult(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str);
    }

    public static /* synthetic */ InsertTextResult copy$default(InsertTextResult insertTextResult, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = insertTextResult.succeeded;
        }
        if ((i & 2) != 0) {
            str = insertTextResult.failureReason;
        }
        return insertTextResult.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSucceeded() {
        return this.succeeded;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    public final InsertTextResult copy(boolean succeeded, String failureReason) {
        return new InsertTextResult(succeeded, failureReason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsertTextResult)) {
            return false;
        }
        InsertTextResult insertTextResult = (InsertTextResult) other;
        return this.succeeded == insertTextResult.succeeded && Intrinsics.m14858c(this.failureReason, insertTextResult.failureReason);
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public final boolean getSucceeded() {
        return this.succeeded;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.succeeded) * 31;
        String str = this.failureReason;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "InsertTextResult(succeeded=" + this.succeeded + ", failureReason=" + this.failureReason + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.succeeded ? 1 : 0);
        dest.writeString(this.failureReason);
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final class Creator implements Parcelable.Creator<InsertTextResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InsertTextResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InsertTextResult(parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InsertTextResult[] newArray(int i) {
            return new InsertTextResult[i];
        }
    }

    public InsertTextResult(boolean z, String str) {
        this.succeeded = z;
        this.failureReason = str;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/InsertionFlagPusher.java =====
package com.wispr.flowapp.ipc;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import p000.u55;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tÊ\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/InsertionFlagPusher;", "", "<init>", "()V", "push", "", "bridge", "Lcom/wispr/flowapp/ipc/AccessibilityServiceBridge;", "snapshot", "Lcom/wispr/flowapp/ipc/InsertionFlagSnapshot;", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class InsertionFlagPusher {
    public static final int $stable = 0;
    public static final InsertionFlagPusher INSTANCE = new InsertionFlagPusher();

    private InsertionFlagPusher() {
    }

    public final void push(AccessibilityServiceBridge bridge, InsertionFlagSnapshot snapshot) {
        bridge.getClass();
        snapshot.getClass();
        try {
            u55 u55Var = Result.f27295e;
            bridge.setContextAwarenessEnabled(snapshot.getContextAwarenessEnabled());
        } catch (Throwable th) {
            u55 u55Var2 = Result.f27295e;
            AbstractC3244b.m14747a(th);
        }
        try {
            bridge.setAxInsertionVerificationEnabled(snapshot.getAxInsertionVerificationEnabled());
        } catch (Throwable th2) {
            u55 u55Var3 = Result.f27295e;
            AbstractC3244b.m14747a(th2);
        }
        try {
            bridge.setSurroundingTextNullFallbackEnabled(snapshot.getSurroundingTextNullFallbackEnabled());
        } catch (Throwable th3) {
            u55 u55Var4 = Result.f27295e;
            AbstractC3244b.m14747a(th3);
        }
        try {
            bridge.setGenericActionSetTextFallbackEnabled(snapshot.getGenericActionSetTextFallbackEnabled());
        } catch (Throwable th4) {
            u55 u55Var5 = Result.f27295e;
            AbstractC3244b.m14747a(th4);
        }
        try {
            bridge.setInsertionExperimentVariant(snapshot.getInsertionExperimentVariant());
        } catch (Throwable th5) {
            u55 u55Var6 = Result.f27295e;
            AbstractC3244b.m14747a(th5);
        }
        try {
            bridge.setImeReacquireSystemSurfacesEnabled(snapshot.getImeReacquireSystemSurfacesEnabled());
        } catch (Throwable th6) {
            u55 u55Var7 = Result.f27295e;
            AbstractC3244b.m14747a(th6);
        }
        try {
            bridge.setImeReacquireInCallUiEnabled(snapshot.getImeReacquireInCallUiEnabled());
        } catch (Throwable th7) {
            u55 u55Var8 = Result.f27295e;
            AbstractC3244b.m14747a(th7);
        }
        try {
            bridge.setTickTimeNudgeReadOnly(snapshot.getTickTimeNudgeReadOnly());
        } catch (Throwable th8) {
            u55 u55Var9 = Result.f27295e;
            AbstractC3244b.m14747a(th8);
        }
    }
}

// ===== FILE: com/wispr/flowapp/ipc/InsertionFlagSnapshot.java =====
package com.wispr.flowapp.ipc;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fÊ\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/InsertionFlagSnapshot;", "", "contextAwarenessEnabled", "", "axInsertionVerificationEnabled", "surroundingTextNullFallbackEnabled", "genericActionSetTextFallbackEnabled", "insertionExperimentVariant", "", "imeReacquireSystemSurfacesEnabled", "imeReacquireInCallUiEnabled", "tickTimeNudgeReadOnly", "<init>", "(ZZZZLjava/lang/String;ZZZ)V", "getContextAwarenessEnabled", "()Z", "getAxInsertionVerificationEnabled", "getSurroundingTextNullFallbackEnabled", "getGenericActionSetTextFallbackEnabled", "getInsertionExperimentVariant", "()Ljava/lang/String;", "getImeReacquireSystemSurfacesEnabled", "getImeReacquireInCallUiEnabled", "getTickTimeNudgeReadOnly", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class InsertionFlagSnapshot {
    public static final int $stable = 0;
    private final boolean axInsertionVerificationEnabled;
    private final boolean contextAwarenessEnabled;
    private final boolean genericActionSetTextFallbackEnabled;
    private final boolean imeReacquireInCallUiEnabled;
    private final boolean imeReacquireSystemSurfacesEnabled;
    private final String insertionExperimentVariant;
    private final boolean surroundingTextNullFallbackEnabled;
    private final boolean tickTimeNudgeReadOnly;

    public InsertionFlagSnapshot(boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.contextAwarenessEnabled = z;
        this.axInsertionVerificationEnabled = z2;
        this.surroundingTextNullFallbackEnabled = z3;
        this.genericActionSetTextFallbackEnabled = z4;
        this.insertionExperimentVariant = str;
        this.imeReacquireSystemSurfacesEnabled = z5;
        this.imeReacquireInCallUiEnabled = z6;
        this.tickTimeNudgeReadOnly = z7;
    }

    public static /* synthetic */ InsertionFlagSnapshot copy$default(InsertionFlagSnapshot insertionFlagSnapshot, boolean z, boolean z2, boolean z3, boolean z4, String str, boolean z5, boolean z6, boolean z7, int i, Object obj) {
        if ((i & 1) != 0) {
            z = insertionFlagSnapshot.contextAwarenessEnabled;
        }
        if ((i & 2) != 0) {
            z2 = insertionFlagSnapshot.axInsertionVerificationEnabled;
        }
        if ((i & 4) != 0) {
            z3 = insertionFlagSnapshot.surroundingTextNullFallbackEnabled;
        }
        if ((i & 8) != 0) {
            z4 = insertionFlagSnapshot.genericActionSetTextFallbackEnabled;
        }
        if ((i & 16) != 0) {
            str = insertionFlagSnapshot.insertionExperimentVariant;
        }
        if ((i & 32) != 0) {
            z5 = insertionFlagSnapshot.imeReacquireSystemSurfacesEnabled;
        }
        if ((i & 64) != 0) {
            z6 = insertionFlagSnapshot.imeReacquireInCallUiEnabled;
        }
        if ((i & 128) != 0) {
            z7 = insertionFlagSnapshot.tickTimeNudgeReadOnly;
        }
        boolean z8 = z6;
        boolean z9 = z7;
        String str2 = str;
        boolean z10 = z5;
        return insertionFlagSnapshot.copy(z, z2, z3, z4, str2, z10, z8, z9);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getContextAwarenessEnabled() {
        return this.contextAwarenessEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAxInsertionVerificationEnabled() {
        return this.axInsertionVerificationEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getSurroundingTextNullFallbackEnabled() {
        return this.surroundingTextNullFallbackEnabled;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getGenericActionSetTextFallbackEnabled() {
        return this.genericActionSetTextFallbackEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final String getInsertionExperimentVariant() {
        return this.insertionExperimentVariant;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getImeReacquireSystemSurfacesEnabled() {
        return this.imeReacquireSystemSurfacesEnabled;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getImeReacquireInCallUiEnabled() {
        return this.imeReacquireInCallUiEnabled;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getTickTimeNudgeReadOnly() {
        return this.tickTimeNudgeReadOnly;
    }

    public final InsertionFlagSnapshot copy(boolean contextAwarenessEnabled, boolean axInsertionVerificationEnabled, boolean surroundingTextNullFallbackEnabled, boolean genericActionSetTextFallbackEnabled, String insertionExperimentVariant, boolean imeReacquireSystemSurfacesEnabled, boolean imeReacquireInCallUiEnabled, boolean tickTimeNudgeReadOnly) {
        insertionExperimentVariant.getClass();
        return new InsertionFlagSnapshot(contextAwarenessEnabled, axInsertionVerificationEnabled, surroundingTextNullFallbackEnabled, genericActionSetTextFallbackEnabled, insertionExperimentVariant, imeReacquireSystemSurfacesEnabled, imeReacquireInCallUiEnabled, tickTimeNudgeReadOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsertionFlagSnapshot)) {
            return false;
        }
        InsertionFlagSnapshot insertionFlagSnapshot = (InsertionFlagSnapshot) other;
        return this.contextAwarenessEnabled == insertionFlagSnapshot.contextAwarenessEnabled && this.axInsertionVerificationEnabled == insertionFlagSnapshot.axInsertionVerificationEnabled && this.surroundingTextNullFallbackEnabled == insertionFlagSnapshot.surroundingTextNullFallbackEnabled && this.genericActionSetTextFallbackEnabled == insertionFlagSnapshot.genericActionSetTextFallbackEnabled && Intrinsics.m14858c(this.insertionExperimentVariant, insertionFlagSnapshot.insertionExperimentVariant) && this.imeReacquireSystemSurfacesEnabled == insertionFlagSnapshot.imeReacquireSystemSurfacesEnabled && this.imeReacquireInCallUiEnabled == insertionFlagSnapshot.imeReacquireInCallUiEnabled && this.tickTimeNudgeReadOnly == insertionFlagSnapshot.tickTimeNudgeReadOnly;
    }

    public final boolean getAxInsertionVerificationEnabled() {
        return this.axInsertionVerificationEnabled;
    }

    public final boolean getContextAwarenessEnabled() {
        return this.contextAwarenessEnabled;
    }

    public final boolean getGenericActionSetTextFallbackEnabled() {
        return this.genericActionSetTextFallbackEnabled;
    }

    public final boolean getImeReacquireInCallUiEnabled() {
        return this.imeReacquireInCallUiEnabled;
    }

    public final boolean getImeReacquireSystemSurfacesEnabled() {
        return this.imeReacquireSystemSurfacesEnabled;
    }

    public final String getInsertionExperimentVariant() {
        return this.insertionExperimentVariant;
    }

    public final boolean getSurroundingTextNullFallbackEnabled() {
        return this.surroundingTextNullFallbackEnabled;
    }

    public final boolean getTickTimeNudgeReadOnly() {
        return this.tickTimeNudgeReadOnly;
    }

    public int hashCode() {
        return Boolean.hashCode(this.tickTimeNudgeReadOnly) + xp5.m20973e(xp5.m20973e(xp5.m20974f(xp5.m20973e(xp5.m20973e(xp5.m20973e(Boolean.hashCode(this.contextAwarenessEnabled) * 31, 31, this.axInsertionVerificationEnabled), 31, this.surroundingTextNullFallbackEnabled), 31, this.genericActionSetTextFallbackEnabled), this.insertionExperimentVariant, 31), 31, this.imeReacquireSystemSurfacesEnabled), 31, this.imeReacquireInCallUiEnabled);
    }

    public String toString() {
        boolean z = this.contextAwarenessEnabled;
        boolean z2 = this.axInsertionVerificationEnabled;
        boolean z3 = this.surroundingTextNullFallbackEnabled;
        boolean z4 = this.genericActionSetTextFallbackEnabled;
        String str = this.insertionExperimentVariant;
        boolean z5 = this.imeReacquireSystemSurfacesEnabled;
        boolean z6 = this.imeReacquireInCallUiEnabled;
        boolean z7 = this.tickTimeNudgeReadOnly;
        StringBuilder sb = new StringBuilder("InsertionFlagSnapshot(contextAwarenessEnabled=");
        sb.append(z);
        sb.append(", axInsertionVerificationEnabled=");
        sb.append(z2);
        sb.append(", surroundingTextNullFallbackEnabled=");
        db0.m9148B(sb, z3, ", genericActionSetTextFallbackEnabled=", z4, ", insertionExperimentVariant=");
        xp5.m20993y(sb, str, ", imeReacquireSystemSurfacesEnabled=", z5, ", imeReacquireInCallUiEnabled=");
        sb.append(z6);
        sb.append(", tickTimeNudgeReadOnly=");
        sb.append(z7);
        sb.append(")");
        return sb.toString();
    }
}

// ===== FILE: com/wispr/flowapp/ipc/IpcLatencyTracker.java =====
package com.wispr.flowapp.ipc;

import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.ny4;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0003\u0010\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000eR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/IpcLatencyTracker;", "", "<init>", "()V", "perMethod", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/wispr/flowapp/ipc/IpcLatencyTracker$MethodState;", "record", "", "method", "durationMs", "", "snapshotAndReset", "", "Lcom/wispr/flowapp/ipc/IpcLatencyTracker$Snapshot;", "Companion", "Snapshot", "MethodState", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
final class IpcLatencyTracker {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int LATENCY_RESERVOIR_SIZE = 256;
    private final ConcurrentHashMap<String, MethodState> perMethod = new ConcurrentHashMap<>();

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/IpcLatencyTracker$MethodState;", "", "<init>", "()V", "lock", "buffer", "", "writeIndex", "", "liveSize", "totalCount", "record", "", "durationMs", "", "snapshotAndReset", "Lcom/wispr/flowapp/ipc/IpcLatencyTracker$Snapshot;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class MethodState {
        private int liveSize;
        private int totalCount;
        private int writeIndex;
        private final Object lock = new Object();
        private final long[] buffer = new long[256];

        public final void record(long durationMs) {
            synchronized (this.lock) {
                try {
                    long[] jArr = this.buffer;
                    int i = this.writeIndex;
                    jArr[i] = durationMs;
                    this.writeIndex = (i + 1) % jArr.length;
                    int i2 = this.liveSize;
                    if (i2 < jArr.length) {
                        this.liveSize = i2 + 1;
                    }
                    this.totalCount++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Snapshot snapshotAndReset() {
            synchronized (this.lock) {
                if (this.totalCount == 0) {
                    return null;
                }
                int i = this.liveSize;
                long[] jArr = new long[i];
                System.arraycopy(this.buffer, 0, jArr, 0, i);
                int i2 = this.totalCount;
                this.writeIndex = 0;
                this.liveSize = 0;
                this.totalCount = 0;
                if (i > 1) {
                    Arrays.sort(jArr);
                }
                int i3 = i - 1;
                Companion companion = IpcLatencyTracker.INSTANCE;
                return new Snapshot(i2, jArr[ny4.m17294f(companion.nearestRankIndex(0.5d, i), 0, i3)], jArr[ny4.m17294f(companion.nearestRankIndex(0.95d, i), 0, i3)], jArr[i3]);
            }
        }
    }

    @Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/IpcLatencyTracker$Snapshot;", "", "totalCount", "", "p50Ms", "", "p95Ms", "maxMs", "<init>", "(IJJJ)V", "getTotalCount", "()I", "getP50Ms", "()J", "getP95Ms", "getMaxMs", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Snapshot {
        public static final int $stable = 0;
        private final long maxMs;
        private final long p50Ms;
        private final long p95Ms;
        private final int totalCount;

        public Snapshot(int i, long j, long j2, long j3) {
            this.totalCount = i;
            this.p50Ms = j;
            this.p95Ms = j2;
            this.maxMs = j3;
        }

        public final long getMaxMs() {
            return this.maxMs;
        }

        public final long getP50Ms() {
            return this.p50Ms;
        }

        public final long getP95Ms() {
            return this.p95Ms;
        }

        public final int getTotalCount() {
            return this.totalCount;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MethodState record$lambda$0(String str) {
        str.getClass();
        return new MethodState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MethodState record$lambda$1(Function1 function1, Object obj) {
        return (MethodState) function1.invoke(obj);
    }

    public final void record(String method, long durationMs) {
        method.getClass();
        if (durationMs < 0) {
            return;
        }
        ConcurrentHashMap<String, MethodState> concurrentHashMap = this.perMethod;
        C1833a c1833a = new C1833a();
        C1834b c1834b = new C1834b();
        c1834b.f13791a = c1833a;
        VarHandle.storeStoreFence();
        MethodState computeIfAbsent = concurrentHashMap.computeIfAbsent(method, c1834b);
        computeIfAbsent.getClass();
        computeIfAbsent.record(durationMs);
    }

    public final Map<String, Snapshot> snapshotAndReset() {
        if (this.perMethod.isEmpty()) {
            return C3248c.m14835c();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.perMethod.size());
        for (Map.Entry<String, MethodState> entry : this.perMethod.entrySet()) {
            String key = entry.getKey();
            Snapshot snapshotAndReset = entry.getValue().snapshotAndReset();
            if (snapshotAndReset != null) {
                linkedHashMap.put(key, snapshotAndReset);
            }
        }
        return linkedHashMap;
    }

    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/IpcLatencyTracker$Companion;", "", "<init>", "()V", "LATENCY_RESERVOIR_SIZE", "", "nearestRankIndex", "p", "", "n", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int nearestRankIndex(double p, int n) {
            return ((int) Math.ceil(p * n)) - 1;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/flowapp/ipc/NearestTextResult.java =====
package com.wispr.flowapp.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.sx2;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0007J\u0014\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012Ê\u0001\u0002\b%Ê\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/NearestTextResult;", "Landroid/os/Parcelable;", "nearestTexts", "", "elapsedMs", "", "charCount", "", "isNull", "", "<init>", "(Ljava/lang/String;JIZ)V", "getNearestTexts", "()Ljava/lang/String;", "getElapsedMs", "()J", "getCharCount", "()I", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app", "Lkotlinx/parcelize/Parcelize;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class NearestTextResult implements Parcelable {
    public static final int $stable = 0;
    private final int charCount;
    private final long elapsedMs;
    private final boolean isNull;
    private final String nearestTexts;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<NearestTextResult> CREATOR = new Creator();
    private static final NearestTextResult NULL = new NearestTextResult("", 0, 0, true);

    public NearestTextResult(String str, long j, int i, boolean z) {
        str.getClass();
        this.nearestTexts = str;
        this.elapsedMs = j;
        this.charCount = i;
        this.isNull = z;
    }

    public static /* synthetic */ NearestTextResult copy$default(NearestTextResult nearestTextResult, String str, long j, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nearestTextResult.nearestTexts;
        }
        if ((i2 & 2) != 0) {
            j = nearestTextResult.elapsedMs;
        }
        if ((i2 & 4) != 0) {
            i = nearestTextResult.charCount;
        }
        if ((i2 & 8) != 0) {
            z = nearestTextResult.isNull;
        }
        return nearestTextResult.copy(str, j, i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNearestTexts() {
        return this.nearestTexts;
    }

    /* renamed from: component2, reason: from getter */
    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCharCount() {
        return this.charCount;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsNull() {
        return this.isNull;
    }

    public final NearestTextResult copy(String nearestTexts, long elapsedMs, int charCount, boolean isNull) {
        nearestTexts.getClass();
        return new NearestTextResult(nearestTexts, elapsedMs, charCount, isNull);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NearestTextResult)) {
            return false;
        }
        NearestTextResult nearestTextResult = (NearestTextResult) other;
        return Intrinsics.m14858c(this.nearestTexts, nearestTextResult.nearestTexts) && this.elapsedMs == nearestTextResult.elapsedMs && this.charCount == nearestTextResult.charCount && this.isNull == nearestTextResult.isNull;
    }

    public final int getCharCount() {
        return this.charCount;
    }

    public final long getElapsedMs() {
        return this.elapsedMs;
    }

    public final String getNearestTexts() {
        return this.nearestTexts;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isNull) + sx2.m19169a(this.charCount, sx2.m19170b(this.nearestTexts.hashCode() * 31, 31, this.elapsedMs), 31);
    }

    public final boolean isNull() {
        return this.isNull;
    }

    public String toString() {
        return "NearestTextResult(nearestTexts=" + this.nearestTexts + ", elapsedMs=" + this.elapsedMs + ", charCount=" + this.charCount + ", isNull=" + this.isNull + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.nearestTexts);
        dest.writeLong(this.elapsedMs);
        dest.writeInt(this.charCount);
        dest.writeInt(this.isNull ? 1 : 0);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/NearestTextResult$Companion;", "", "<init>", "()V", "NULL", "Lcom/wispr/flowapp/ipc/NearestTextResult;", "getNULL", "()Lcom/wispr/flowapp/ipc/NearestTextResult;", "app"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NearestTextResult getNULL() {
            return NearestTextResult.NULL;
        }

        private Companion() {
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final class Creator implements Parcelable.Creator<NearestTextResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NearestTextResult createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new NearestTextResult(parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final NearestTextResult[] newArray(int i) {
            return new NearestTextResult[i];
        }
    }

    public /* synthetic */ NearestTextResult(String str, long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, i, (i2 & 8) != 0 ? false : z);
    }
}

// ===== FILE: com/wispr/flowapp/ipc/PasteTextOutcomeWire.java =====
package com.wispr.flowapp.ipc;

import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.p010ui.accessibility.InputAccessibilityService;
import com.wispr.p010ui.accessibility.InsertionArm;
import com.wispr.p010ui.accessibility.KeepAliveFirstTextInserter;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import p000.C3916yp;
import p000.mj5;
import p000.qm1;

@Metadata(m14735d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DJ\u001a\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010F2\u0006\u0010G\u001a\u00020HJ\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050J2\u0006\u0010K\u001a\u00020\u0005H\u0002J\u000e\u0010L\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u0005J(\u0010N\u001a\u0004\u0018\u00010\u00052\u0014\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010P2\b\u0010Q\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u000507X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u000507X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u000507X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000507X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000507¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>Ê\u0001\f\bS\u0012\b\bT\u0012\u0004\b\u0003\u0010\u0002¨\u0006R"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/PasteTextOutcomeWire;", "", "<init>", "()V", "KEY_COMMIT_TEXT_OUTCOME", "", "KEY_PASTE_TEXT_AT", "KEY_TRANSCRIPTION_ID", "KEY_PER_ATTEMPT", "KEY_COMMIT_TEXT_OUTCOME_AX", "KEY_PROBE_SOURCE", "KEY_TEXT_LENGTH", "KEY_EDITOR_INFO_INPUT_TYPE", "KEY_SURROUNDING_TEXT_DURATIONS", "KEY_KEYBOARD_IS_VISIBLE", "KEY_FOCUSED_CLASS_NAME", "KEY_INSERTION_ARM", "KEY_VERIFY_SOURCE", "KEY_INSERTION_STEPS", "KEY_SESSION_STATE", "KEY_REPLY_CONTEXT", "KEY_ARM_CACHE_COLD", "KEY_MUTEX_WAIT_MS", "KEY_GATE_WAIT_MS", "KEY_SIGNAL_WAIT_MS", "KEY_SURROUNDING_READ_MS", "KEY_TOTAL_MS", "KEY_KEEPALIVE_PROBE_AGE_MS", "KEY_KEEPALIVE_TICKS_OK", "KEY_KEEPALIVE_ARMED", "KEY_KEEPALIVE_TICKS", "KEY_KEEPALIVE_NUDGES", "KEY_KEEPALIVE_NUDGE_RECOVERED", "KEY_NODE_WRITE_DECISION", "KEY_NODE_PHANTOM_EVIDENCE", "KEY_NODE_CARET_CLASS", "KEY_NODE_SPLICED_PREFIX_LEN", "KEY_NODE_BYTES_STABLE", "KEY_NODE_CARET_END_AT_RISK", "KEY_TRANSCRIPT_HINT_OVERLAP", "KEY_NODE_FIX_MODE", "KEY_NODE_VERIFY_RESCUE", "KEY_NODE_REACQUIRE_OUTCOME", "KEY_NODE_REFUSAL_EVIDENCE", "KEY_PRECOMMIT_PROBE", "KEY_VERIFY_MISS_SOURCE", "KEY_NODE_PLACEHOLDER_SOURCE", "TRANSCRIPTION_ID_MISSING", "COMMIT_TEXT_OUTCOME_MISSING", "SUCCESS_KIND_VERIFIED", "SUCCESS_KIND_FALLBACK", "SUCCESS_KIND_TRUSTED", "SUCCESS_KIND_NOT_SUCCESS", "SUCCESS_KIND_UNRECOGNIZED", "KNOWN_COMMIT_OUTCOMES", "", "FALLBACK_SUCCESS_OUTCOMES", "TRUSTED_SUCCESS_OUTCOMES", "DEGRADED_SUCCESS_KINDS", "VERIFIED_SUCCESS_OUTCOME", "knownUnwiredFields", "getKnownUnwiredFields", "()Ljava/util/Set;", "payloadOf", "", AuthSignalTelemetry.C1705a.OUTCOME, "Lcom/wispr/ui/accessibility/InputAccessibilityService$PasteTextOutcomeData;", "textLength", "", "parseToProperties", "", "json", "Lorg/json/JSONObject;", "splitWireList", "", "raw", "successKindOf", "commitTextOutcome", "matchedDetectedLanguage", "cached", "Lkotlin/Pair;", "transcriptionId", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PasteTextOutcomeWire {
    public static final int $stable = 0;
    private static final String COMMIT_TEXT_OUTCOME_MISSING = "UNKNOWN";
    private static final Set<String> DEGRADED_SUCCESS_KINDS;
    private static final Set<String> FALLBACK_SUCCESS_OUTCOMES;
    public static final PasteTextOutcomeWire INSTANCE = new PasteTextOutcomeWire();
    private static final String KEY_ARM_CACHE_COLD = "insertion_arm_cache_cold";
    private static final String KEY_COMMIT_TEXT_OUTCOME = "commit_text_outcome";
    private static final String KEY_COMMIT_TEXT_OUTCOME_AX = "commit_text_outcome_ax";
    private static final String KEY_EDITOR_INFO_INPUT_TYPE = "editor_info_input_type";
    private static final String KEY_FOCUSED_CLASS_NAME = "focused_class_name";
    private static final String KEY_GATE_WAIT_MS = "insertion_gate_wait_ms";
    private static final String KEY_INSERTION_ARM = "insertion_arm";
    private static final String KEY_INSERTION_STEPS = "insertion_steps";
    private static final String KEY_KEEPALIVE_ARMED = "insertion_keepalive_armed";
    private static final String KEY_KEEPALIVE_NUDGES = "insertion_keepalive_nudges";
    private static final String KEY_KEEPALIVE_NUDGE_RECOVERED = "insertion_keepalive_nudge_recovered";
    private static final String KEY_KEEPALIVE_PROBE_AGE_MS = "insertion_keepalive_probe_age_ms";
    private static final String KEY_KEEPALIVE_TICKS = "insertion_keepalive_ticks";
    private static final String KEY_KEEPALIVE_TICKS_OK = "insertion_keepalive_ticks_ok";
    private static final String KEY_KEYBOARD_IS_VISIBLE = "keyboard_is_visible";
    private static final String KEY_MUTEX_WAIT_MS = "insertion_mutex_wait_ms";
    private static final String KEY_NODE_BYTES_STABLE = "node_bytes_stable";
    private static final String KEY_NODE_CARET_CLASS = "node_caret_class";
    private static final String KEY_NODE_CARET_END_AT_RISK = "node_caret_end_at_risk";
    private static final String KEY_NODE_FIX_MODE = "node_fix_mode";
    private static final String KEY_NODE_PHANTOM_EVIDENCE = "node_phantom_evidence";
    private static final String KEY_NODE_PLACEHOLDER_SOURCE = "node_placeholder_source";
    private static final String KEY_NODE_REACQUIRE_OUTCOME = "node_reacquire_outcome";
    private static final String KEY_NODE_REFUSAL_EVIDENCE = "node_refusal_evidence";
    private static final String KEY_NODE_SPLICED_PREFIX_LEN = "node_spliced_prefix_len";
    private static final String KEY_NODE_VERIFY_RESCUE = "node_verify_rescue";
    private static final String KEY_NODE_WRITE_DECISION = "node_write_decision";
    private static final String KEY_PASTE_TEXT_AT = "paste_text_at";
    private static final String KEY_PER_ATTEMPT = "commit_text_outcome_per_attempt";
    private static final String KEY_PRECOMMIT_PROBE = "precommit_probe";
    private static final String KEY_PROBE_SOURCE = "surrounding_text_probe_source";
    private static final String KEY_REPLY_CONTEXT = "insertion_reply_context";
    private static final String KEY_SESSION_STATE = "insertion_session_state";
    private static final String KEY_SIGNAL_WAIT_MS = "insertion_signal_wait_ms";
    private static final String KEY_SURROUNDING_READ_MS = "insertion_surrounding_read_ms";
    private static final String KEY_SURROUNDING_TEXT_DURATIONS = "get_surrounding_text_call_durations_ms";
    private static final String KEY_TEXT_LENGTH = "text_length";
    private static final String KEY_TOTAL_MS = "insertion_total_ms";
    private static final String KEY_TRANSCRIPTION_ID = "transcription_id";
    private static final String KEY_TRANSCRIPT_HINT_OVERLAP = "transcript_hint_overlap";
    private static final String KEY_VERIFY_MISS_SOURCE = "verify_miss_source";
    private static final String KEY_VERIFY_SOURCE = "verify_source";
    private static final Set<String> KNOWN_COMMIT_OUTCOMES;
    private static final String SUCCESS_KIND_FALLBACK = "fallback";
    private static final String SUCCESS_KIND_NOT_SUCCESS = "not_success";
    private static final String SUCCESS_KIND_TRUSTED = "trusted";
    private static final String SUCCESS_KIND_UNRECOGNIZED = "unrecognized";
    private static final String SUCCESS_KIND_VERIFIED = "verified";
    private static final String TRANSCRIPTION_ID_MISSING = "not_found";
    private static final Set<String> TRUSTED_SUCCESS_OUTCOMES;
    private static final String VERIFIED_SUCCESS_OUTCOME = "SUCCESS_TEXT_FOUND";
    private static final Set<String> knownUnwiredFields;

    static {
        qm1 entries = InputAccessibilityService.CommitTextAttemptOutcome.getEntries();
        HashSet hashSet = new HashSet();
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            hashSet.add(((InputAccessibilityService.CommitTextAttemptOutcome) it.next()).name());
        }
        KNOWN_COMMIT_OUTCOMES = hashSet;
        FALLBACK_SUCCESS_OUTCOMES = C3916yp.m21332P(new String[]{"SUCCESS_TEXT_FOUND_VIA_FALLBACK", "SUCCESS_VIA_ACTION_SET_TEXT"});
        TRUSTED_SUCCESS_OUTCOMES = mj5.m16622b("SUCCESS_NULL_SURROUNDING_TRUSTED_COMMIT");
        DEGRADED_SUCCESS_KINDS = C3916yp.m21332P(new String[]{"fallback", SUCCESS_KIND_TRUSTED});
        knownUnwiredFields = EmptySet.f27313d;
    }

    private PasteTextOutcomeWire() {
    }

    private final List<String> splitWireList(String raw) {
        List split$default;
        if (raw.length() == 0) {
            return EmptyList.f27311d;
        }
        split$default = StringsKt__StringsKt.split$default(raw, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Set<String> getKnownUnwiredFields() {
        return knownUnwiredFields;
    }

    public final String matchedDetectedLanguage(Pair<String, String> cached, String transcriptionId) {
        if (cached == null) {
            return null;
        }
        if (transcriptionId == null || !Intrinsics.m14858c(cached.f27293d, transcriptionId)) {
            cached = null;
        }
        if (cached != null) {
            return (String) cached.f27294e;
        }
        return null;
    }

    public final Map<String, Object> parseToProperties(JSONObject json) {
        json.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String optString = json.optString(KEY_COMMIT_TEXT_OUTCOME);
        optString.getClass();
        if (optString.length() <= 0) {
            optString = null;
        }
        if (optString == null) {
            optString = COMMIT_TEXT_OUTCOME_MISSING;
        }
        linkedHashMap.put(AnalyticsEvent.Property.COMMIT_TEXT_OUTCOME.getKey(), optString);
        String successKindOf = successKindOf(optString);
        linkedHashMap.put(AnalyticsEvent.Property.SUCCESS_KIND.getKey(), successKindOf);
        linkedHashMap.put(AnalyticsEvent.Property.SUCCESS_DEGRADED.getKey(), Boolean.valueOf(DEGRADED_SUCCESS_KINDS.contains(successKindOf)));
        String key = AnalyticsEvent.Property.COMMIT_TEXT_OUTCOME_BY_ATTEMPT.getKey();
        String optString2 = json.optString(KEY_PER_ATTEMPT);
        optString2.getClass();
        linkedHashMap.put(key, splitWireList(optString2));
        String key2 = AnalyticsEvent.Property.TRANSCRIPT_ENTITY_ID.getKey();
        String optString3 = json.optString(KEY_TRANSCRIPTION_ID);
        optString3.getClass();
        if (optString3.length() <= 0 || optString3.equals(KeepAliveFirstTextInserter.PROBE_NULL)) {
            optString3 = null;
        }
        if (optString3 == null) {
            optString3 = TRANSCRIPTION_ID_MISSING;
        }
        linkedHashMap.put(key2, optString3);
        linkedHashMap.put(AnalyticsEvent.Property.PASTE_TEXT_AT.getKey(), Long.valueOf(json.optLong(KEY_PASTE_TEXT_AT, 0L)));
        linkedHashMap.put(AnalyticsEvent.Property.CHARACTER_COUNT.getKey(), Integer.valueOf(json.optInt(KEY_TEXT_LENGTH, 0)));
        String optString4 = json.optString(KEY_COMMIT_TEXT_OUTCOME_AX);
        optString4.getClass();
        if (optString4.length() <= 0 || optString4.equals(KeepAliveFirstTextInserter.PROBE_NULL)) {
            optString4 = null;
        }
        if (optString4 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.COMMIT_TEXT_OUTCOME_AX.getKey(), optString4);
        }
        String optString5 = json.optString(KEY_PROBE_SOURCE);
        optString5.getClass();
        if (optString5.length() <= 0 || optString5.equals(KeepAliveFirstTextInserter.PROBE_NULL)) {
            optString5 = null;
        }
        if (optString5 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.SURROUNDING_TEXT_PROBE_SOURCE.getKey(), optString5);
        }
        if (json.has(KEY_EDITOR_INFO_INPUT_TYPE)) {
            linkedHashMap.put(AnalyticsEvent.Property.EDITOR_INFO_INPUT_TYPE.getKey(), Integer.valueOf(json.optInt(KEY_EDITOR_INFO_INPUT_TYPE)));
        }
        String optString6 = json.optString(KEY_SURROUNDING_TEXT_DURATIONS);
        optString6.getClass();
        if (optString6.length() <= 0) {
            optString6 = null;
        }
        if (optString6 != null) {
            String key3 = AnalyticsEvent.Property.GET_SURROUNDING_TEXT_CALL_DURATIONS_MS.getKey();
            List<String> splitWireList = INSTANCE.splitWireList(optString6);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = splitWireList.iterator();
            while (it.hasNext()) {
                Long m15188g0 = StringsKt.m15188g0((String) it.next());
                if (m15188g0 != null) {
                    arrayList.add(m15188g0);
                }
            }
            linkedHashMap.put(key3, arrayList);
        }
        if (json.has(KEY_KEYBOARD_IS_VISIBLE)) {
            linkedHashMap.put(AnalyticsEvent.Property.KEYBOARD_IS_VISIBLE.getKey(), Boolean.valueOf(json.optBoolean(KEY_KEYBOARD_IS_VISIBLE)));
        }
        String optString7 = json.optString(KEY_FOCUSED_CLASS_NAME);
        optString7.getClass();
        if (optString7.length() <= 0) {
            optString7 = null;
        }
        if (optString7 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.FOCUSED_CLASS_NAME.getKey(), optString7);
        }
        String key4 = AnalyticsEvent.Property.INSERTION_ARM.getKey();
        String optString8 = json.optString(KEY_INSERTION_ARM);
        optString8.getClass();
        if (optString8.length() <= 0) {
            optString8 = null;
        }
        if (optString8 == null) {
            optString8 = InsertionArm.LEGACY.getWire();
        }
        linkedHashMap.put(key4, optString8);
        String optString9 = json.optString(KEY_VERIFY_SOURCE);
        optString9.getClass();
        if (optString9.length() <= 0) {
            optString9 = null;
        }
        if (optString9 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_VERIFY_SOURCE.getKey(), optString9);
        }
        String optString10 = json.optString(KEY_INSERTION_STEPS);
        optString10.getClass();
        if (optString10.length() <= 0) {
            optString10 = null;
        }
        if (optString10 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_STEPS.getKey(), INSTANCE.splitWireList(optString10));
        }
        String optString11 = json.optString(KEY_SESSION_STATE);
        optString11.getClass();
        if (optString11.length() <= 0) {
            optString11 = null;
        }
        if (optString11 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_SESSION_STATE.getKey(), optString11);
        }
        if (json.has(KEY_REPLY_CONTEXT)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_REPLY_CONTEXT.getKey(), Boolean.valueOf(json.optBoolean(KEY_REPLY_CONTEXT)));
        }
        if (json.has(KEY_ARM_CACHE_COLD)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_ARM_CACHE_COLD.getKey(), Boolean.valueOf(json.optBoolean(KEY_ARM_CACHE_COLD)));
        }
        if (json.has(KEY_MUTEX_WAIT_MS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_MUTEX_WAIT_MS.getKey(), Long.valueOf(json.optLong(KEY_MUTEX_WAIT_MS)));
        }
        if (json.has(KEY_GATE_WAIT_MS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_GATE_WAIT_MS.getKey(), Long.valueOf(json.optLong(KEY_GATE_WAIT_MS)));
        }
        if (json.has(KEY_SIGNAL_WAIT_MS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_SIGNAL_WAIT_MS.getKey(), Long.valueOf(json.optLong(KEY_SIGNAL_WAIT_MS)));
        }
        if (json.has(KEY_SURROUNDING_READ_MS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_SURROUNDING_READ_MS.getKey(), Long.valueOf(json.optLong(KEY_SURROUNDING_READ_MS)));
        }
        if (json.has(KEY_TOTAL_MS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_TOTAL_MS.getKey(), Long.valueOf(json.optLong(KEY_TOTAL_MS)));
        }
        if (json.has(KEY_KEEPALIVE_PROBE_AGE_MS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_KEEPALIVE_PROBE_AGE_MS.getKey(), Long.valueOf(json.optLong(KEY_KEEPALIVE_PROBE_AGE_MS)));
        }
        if (json.has(KEY_KEEPALIVE_TICKS_OK)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_KEEPALIVE_TICKS_OK.getKey(), Integer.valueOf(json.optInt(KEY_KEEPALIVE_TICKS_OK)));
        }
        if (json.has(KEY_KEEPALIVE_TICKS)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_KEEPALIVE_TICKS.getKey(), json.optString(KEY_KEEPALIVE_TICKS));
        }
        if (json.has(KEY_KEEPALIVE_ARMED)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_KEEPALIVE_ARMED.getKey(), Boolean.valueOf(json.optBoolean(KEY_KEEPALIVE_ARMED)));
        }
        if (json.has(KEY_KEEPALIVE_NUDGES)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_KEEPALIVE_NUDGES.getKey(), Integer.valueOf(json.optInt(KEY_KEEPALIVE_NUDGES)));
        }
        if (json.has(KEY_KEEPALIVE_NUDGE_RECOVERED)) {
            linkedHashMap.put(AnalyticsEvent.Property.INSERTION_KEEPALIVE_NUDGE_RECOVERED.getKey(), Boolean.valueOf(json.optBoolean(KEY_KEEPALIVE_NUDGE_RECOVERED)));
        }
        String optString12 = json.optString(KEY_NODE_WRITE_DECISION);
        optString12.getClass();
        if (optString12.length() <= 0) {
            optString12 = null;
        }
        if (optString12 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_WRITE_DECISION.getKey(), optString12);
        }
        String optString13 = json.optString(KEY_NODE_PHANTOM_EVIDENCE);
        optString13.getClass();
        if (optString13.length() <= 0) {
            optString13 = null;
        }
        if (optString13 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_PHANTOM_EVIDENCE.getKey(), optString13);
        }
        String optString14 = json.optString(KEY_NODE_CARET_CLASS);
        optString14.getClass();
        if (optString14.length() <= 0) {
            optString14 = null;
        }
        if (optString14 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_CARET_CLASS.getKey(), optString14);
        }
        if (json.has(KEY_NODE_SPLICED_PREFIX_LEN)) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_SPLICED_PREFIX_LEN.getKey(), Integer.valueOf(json.optInt(KEY_NODE_SPLICED_PREFIX_LEN)));
        }
        if (json.has(KEY_NODE_BYTES_STABLE)) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_BYTES_STABLE.getKey(), Boolean.valueOf(json.optBoolean(KEY_NODE_BYTES_STABLE)));
        }
        if (json.has(KEY_NODE_CARET_END_AT_RISK)) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_CARET_END_AT_RISK.getKey(), Boolean.valueOf(json.optBoolean(KEY_NODE_CARET_END_AT_RISK)));
        }
        if (json.has(KEY_TRANSCRIPT_HINT_OVERLAP)) {
            linkedHashMap.put(AnalyticsEvent.Property.TRANSCRIPT_HINT_OVERLAP.getKey(), Boolean.valueOf(json.optBoolean(KEY_TRANSCRIPT_HINT_OVERLAP)));
        }
        String optString15 = json.optString(KEY_NODE_FIX_MODE);
        optString15.getClass();
        if (optString15.length() <= 0) {
            optString15 = null;
        }
        if (optString15 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_FIX_MODE.getKey(), optString15);
        }
        String optString16 = json.optString(KEY_NODE_REACQUIRE_OUTCOME);
        optString16.getClass();
        if (optString16.length() <= 0) {
            optString16 = null;
        }
        if (optString16 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_REACQUIRE_OUTCOME.getKey(), optString16);
        }
        String optString17 = json.optString(KEY_NODE_VERIFY_RESCUE);
        optString17.getClass();
        if (optString17.length() <= 0) {
            optString17 = null;
        }
        if (optString17 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_VERIFY_RESCUE.getKey(), optString17);
        }
        String optString18 = json.optString(KEY_NODE_REFUSAL_EVIDENCE);
        optString18.getClass();
        if (optString18.length() <= 0) {
            optString18 = null;
        }
        if (optString18 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_REFUSAL_EVIDENCE.getKey(), optString18);
        }
        String optString19 = json.optString(KEY_PRECOMMIT_PROBE);
        optString19.getClass();
        if (optString19.length() <= 0) {
            optString19 = null;
        }
        if (optString19 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.PRECOMMIT_PROBE.getKey(), optString19);
        }
        String optString20 = json.optString(KEY_VERIFY_MISS_SOURCE);
        optString20.getClass();
        if (optString20.length() <= 0) {
            optString20 = null;
        }
        if (optString20 != null) {
            linkedHashMap.put(AnalyticsEvent.Property.VERIFY_MISS_SOURCE.getKey(), optString20);
        }
        String optString21 = json.optString(KEY_NODE_PLACEHOLDER_SOURCE);
        optString21.getClass();
        String str = optString21.length() > 0 ? optString21 : null;
        if (str != null) {
            linkedHashMap.put(AnalyticsEvent.Property.NODE_PLACEHOLDER_SOURCE.getKey(), str);
        }
        return linkedHashMap;
    }

    public final Map<String, Object> payloadOf(InputAccessibilityService.PasteTextOutcomeData outcome, int textLength) {
        outcome.getClass();
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put(KEY_COMMIT_TEXT_OUTCOME, outcome.getCommitTextOutcome());
        mapBuilder.put(KEY_PASTE_TEXT_AT, Long.valueOf(outcome.getPasteTextAt()));
        String transcriptionId = outcome.getTranscriptionId();
        if (transcriptionId != null) {
            mapBuilder.put(KEY_TRANSCRIPTION_ID, transcriptionId);
        }
        mapBuilder.put(KEY_PER_ATTEMPT, CollectionsKt.m14762S(outcome.getCommitTextOutcomePerAttempt(), ",", null, null, null, 62));
        String commitTextOutcomeAx = outcome.getCommitTextOutcomeAx();
        if (commitTextOutcomeAx != null) {
            mapBuilder.put(KEY_COMMIT_TEXT_OUTCOME_AX, commitTextOutcomeAx);
        }
        String surroundingTextProbeSource = outcome.getSurroundingTextProbeSource();
        if (surroundingTextProbeSource != null) {
            mapBuilder.put(KEY_PROBE_SOURCE, surroundingTextProbeSource);
        }
        mapBuilder.put(KEY_TEXT_LENGTH, Integer.valueOf(textLength));
        Integer editorInfoInputType = outcome.getEditorInfoInputType();
        if (editorInfoInputType != null) {
            mapBuilder.put(KEY_EDITOR_INFO_INPUT_TYPE, Integer.valueOf(editorInfoInputType.intValue()));
        }
        if (!outcome.getGetSurroundingTextCallDurations().isEmpty()) {
            mapBuilder.put(KEY_SURROUNDING_TEXT_DURATIONS, CollectionsKt.m14762S(outcome.getGetSurroundingTextCallDurations(), ",", null, null, null, 62));
        }
        mapBuilder.put(KEY_KEYBOARD_IS_VISIBLE, Boolean.valueOf(outcome.getKeyboardIsVisible()));
        mapBuilder.put(KEY_FOCUSED_CLASS_NAME, outcome.getFocusedNodeInfo().toAnalyticsString());
        mapBuilder.put(KEY_INSERTION_ARM, outcome.getInsertionArm());
        String verifySource = outcome.getVerifySource();
        if (verifySource != null) {
            mapBuilder.put(KEY_VERIFY_SOURCE, verifySource);
        }
        if (!outcome.getInsertionSteps().isEmpty()) {
            mapBuilder.put(KEY_INSERTION_STEPS, CollectionsKt.m14762S(outcome.getInsertionSteps(), ",", null, null, null, 62));
        }
        String sessionStateAtEntry = outcome.getSessionStateAtEntry();
        if (sessionStateAtEntry != null) {
            mapBuilder.put(KEY_SESSION_STATE, sessionStateAtEntry);
        }
        Boolean notificationReplyContext = outcome.getNotificationReplyContext();
        if (notificationReplyContext != null) {
            mapBuilder.put(KEY_REPLY_CONTEXT, notificationReplyContext);
        }
        Boolean armCacheWasCold = outcome.getArmCacheWasCold();
        if (armCacheWasCold != null) {
            mapBuilder.put(KEY_ARM_CACHE_COLD, armCacheWasCold);
        }
        Long mutexWaitMs = outcome.getMutexWaitMs();
        if (mutexWaitMs != null) {
            mapBuilder.put(KEY_MUTEX_WAIT_MS, Long.valueOf(mutexWaitMs.longValue()));
        }
        Long gateWaitMs = outcome.getGateWaitMs();
        if (gateWaitMs != null) {
            mapBuilder.put(KEY_GATE_WAIT_MS, Long.valueOf(gateWaitMs.longValue()));
        }
        Long signalWaitMs = outcome.getSignalWaitMs();
        if (signalWaitMs != null) {
            mapBuilder.put(KEY_SIGNAL_WAIT_MS, Long.valueOf(signalWaitMs.longValue()));
        }
        Long surroundingReadMs = outcome.getSurroundingReadMs();
        if (surroundingReadMs != null) {
            mapBuilder.put(KEY_SURROUNDING_READ_MS, Long.valueOf(surroundingReadMs.longValue()));
        }
        Long totalMs = outcome.getTotalMs();
        if (totalMs != null) {
            mapBuilder.put(KEY_TOTAL_MS, Long.valueOf(totalMs.longValue()));
        }
        Long keepaliveProbeAgeMs = outcome.getKeepaliveProbeAgeMs();
        if (keepaliveProbeAgeMs != null) {
            mapBuilder.put(KEY_KEEPALIVE_PROBE_AGE_MS, Long.valueOf(keepaliveProbeAgeMs.longValue()));
        }
        Integer keepaliveTicksOk = outcome.getKeepaliveTicksOk();
        if (keepaliveTicksOk != null) {
            mapBuilder.put(KEY_KEEPALIVE_TICKS_OK, Integer.valueOf(keepaliveTicksOk.intValue()));
        }
        String keepaliveTicks = outcome.getKeepaliveTicks();
        if (keepaliveTicks != null) {
            mapBuilder.put(KEY_KEEPALIVE_TICKS, keepaliveTicks);
        }
        Boolean keepaliveArmedAtInsertion = outcome.getKeepaliveArmedAtInsertion();
        if (keepaliveArmedAtInsertion != null) {
            mapBuilder.put(KEY_KEEPALIVE_ARMED, keepaliveArmedAtInsertion);
        }
        Integer keepaliveNudges = outcome.getKeepaliveNudges();
        if (keepaliveNudges != null) {
            mapBuilder.put(KEY_KEEPALIVE_NUDGES, Integer.valueOf(keepaliveNudges.intValue()));
        }
        Boolean keepaliveNudgeRecovered = outcome.getKeepaliveNudgeRecovered();
        if (keepaliveNudgeRecovered != null) {
            mapBuilder.put(KEY_KEEPALIVE_NUDGE_RECOVERED, keepaliveNudgeRecovered);
        }
        String nodeWriteDecision = outcome.getNodeWriteDecision();
        if (nodeWriteDecision != null) {
            mapBuilder.put(KEY_NODE_WRITE_DECISION, nodeWriteDecision);
        }
        String nodePhantomEvidence = outcome.getNodePhantomEvidence();
        if (nodePhantomEvidence != null) {
            mapBuilder.put(KEY_NODE_PHANTOM_EVIDENCE, nodePhantomEvidence);
        }
        String nodeCaretClass = outcome.getNodeCaretClass();
        if (nodeCaretClass != null) {
            mapBuilder.put(KEY_NODE_CARET_CLASS, nodeCaretClass);
        }
        Integer nodeSplicedPrefixLen = outcome.getNodeSplicedPrefixLen();
        if (nodeSplicedPrefixLen != null) {
            mapBuilder.put(KEY_NODE_SPLICED_PREFIX_LEN, Integer.valueOf(nodeSplicedPrefixLen.intValue()));
        }
        Boolean nodeBytesStable = outcome.getNodeBytesStable();
        if (nodeBytesStable != null) {
            mapBuilder.put(KEY_NODE_BYTES_STABLE, nodeBytesStable);
        }
        Boolean nodeCaretEndAtRisk = outcome.getNodeCaretEndAtRisk();
        if (nodeCaretEndAtRisk != null) {
            mapBuilder.put(KEY_NODE_CARET_END_AT_RISK, nodeCaretEndAtRisk);
        }
        Boolean transcriptHintOverlap = outcome.getTranscriptHintOverlap();
        if (transcriptHintOverlap != null) {
            mapBuilder.put(KEY_TRANSCRIPT_HINT_OVERLAP, transcriptHintOverlap);
        }
        String nodeFixMode = outcome.getNodeFixMode();
        if (nodeFixMode != null) {
            mapBuilder.put(KEY_NODE_FIX_MODE, nodeFixMode);
        }
        String nodeVerifyRescue = outcome.getNodeVerifyRescue();
        if (nodeVerifyRescue != null) {
            mapBuilder.put(KEY_NODE_VERIFY_RESCUE, nodeVerifyRescue);
        }
        String nodeReacquireOutcome = outcome.getNodeReacquireOutcome();
        if (nodeReacquireOutcome != null) {
            mapBuilder.put(KEY_NODE_REACQUIRE_OUTCOME, nodeReacquireOutcome);
        }
        String nodeRefusalEvidence = outcome.getNodeRefusalEvidence();
        if (nodeRefusalEvidence != null) {
            mapBuilder.put(KEY_NODE_REFUSAL_EVIDENCE, nodeRefusalEvidence);
        }
        String precommitProbe = outcome.getPrecommitProbe();
        if (precommitProbe != null) {
            mapBuilder.put(KEY_PRECOMMIT_PROBE, precommitProbe);
        }
        String verifyMissSource = outcome.getVerifyMissSource();
        if (verifyMissSource != null) {
            mapBuilder.put(KEY_VERIFY_MISS_SOURCE, verifyMissSource);
        }
        String nodePlaceholderSource = outcome.getNodePlaceholderSource();
        if (nodePlaceholderSource != null) {
            mapBuilder.put(KEY_NODE_PLACEHOLDER_SOURCE, nodePlaceholderSource);
        }
        return mapBuilder.m14824b();
    }

    public final String successKindOf(String commitTextOutcome) {
        commitTextOutcome.getClass();
        return Intrinsics.m14858c(commitTextOutcome, VERIFIED_SUCCESS_OUTCOME) ? SUCCESS_KIND_VERIFIED : FALLBACK_SUCCESS_OUTCOMES.contains(commitTextOutcome) ? "fallback" : TRUSTED_SUCCESS_OUTCOMES.contains(commitTextOutcome) ? SUCCESS_KIND_TRUSTED : KNOWN_COMMIT_OUTCOMES.contains(commitTextOutcome) ? SUCCESS_KIND_NOT_SUCCESS : SUCCESS_KIND_UNRECOGNIZED;
    }
}

// ===== FILE: com/wispr/flowapp/ipc/PendingCallbackReport.java =====
package com.wispr.flowapp.ipc;

import com.wispr.flowapp.sentry.AudioAfterCommit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\fX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/flowapp/ipc/PendingCallbackReport;", "T", "", "canDeliver", "Lkotlin/Function0;", "", "deliver", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", AudioAfterCommit.SPLIT_PENDING, "Ljava/util/concurrent/atomic/AtomicReference;", "offer", "report", "(Ljava/lang/Object;)V", "flush", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class PendingCallbackReport<T> {
    public static final int $stable = 8;
    private final Function0<Boolean> canDeliver;
    private final Function1<T, Unit> deliver;
    private final AtomicReference<T> pending;

    /* JADX WARN: Multi-variable type inference failed */
    public PendingCallbackReport(Function0<Boolean> function0, Function1<? super T, Unit> function1) {
        function0.getClass();
        function1.getClass();
        this.canDeliver = function0;
        this.deliver = function1;
        this.pending = new AtomicReference<>(null);
    }

    public final void flush() {
        T andSet;
        if (((Boolean) this.canDeliver.invoke()).booleanValue() && (andSet = this.pending.getAndSet(null)) != null) {
            this.deliver.invoke(andSet);
        }
    }

    public final void offer(T report) {
        report.getClass();
        this.pending.set(report);
        flush();
    }
}
