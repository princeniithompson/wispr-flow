// Package bundle: com.wispr.flowapp.ipc (61 classes)

// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAnalyticsEventType
// ============================================================
package com.wispr.flowapp.ipc;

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
    public static final AccessibilityAnalyticsEventType INSTANCE = null;
    public static final String KEYBOARD_STATE_CHANGED = "keyboard_state_changed";
    public static final String PASTE_TEXT_OUTCOME = "paste_text_outcome";
    public static final String SERVICE_FLAGS_APPLICATION_FAILED = "service_flags_application_failed";
    public static final String SERVICE_INFO_WRITE_FAILED = "service_info_write_failed";
    public static final String SILENT_FAILURE_RECOVERY_ATTEMPTED = "silent_failure_recovery_attempted";

    static <clinit>() {
        new AccessibilityAnalyticsEventType();
        INSTANCE = new AccessibilityAnalyticsEventType(..);
        return;
    }

    private AccessibilityAnalyticsEventType() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAttachHold
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityAttachHold {
    public static final int $stable;
    private static final AccessibilityAttachHold$Companion Companion;
    private IAccessibilityAttachBridge attachStub;
    private final AccessibilityAttachHold$Callbacks callbacks;
    private final AccessibilityAttachHold$connection$1 connection;
    private final Context context;
    private int generation;
    private boolean holding;
    private IAccessibilityAttachListener listener;
    private final Function1 listenerFactory;
    private int pid;
    private final MainScheduler scheduler;
    private final Runnable timeout;

    static <clinit>() {
        new AccessibilityAttachHold$Companion(0);
        Companion = new AccessibilityAttachHold$Companion(..);
        $stable = 8;
        return;
    }

    public AccessibilityAttachHold(Context p0, AccessibilityAttachHold$Callbacks p1, MainScheduler p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        context = p0;
        callbacks = p1;
        scheduler = p2;
        listenerFactory = p3;
        new l3(0);
        e = new Object(..);
        VarHandle.storeStoreFence();
        timeout = new l3(..);
        new AccessibilityAttachHold$connection$1(new Object(..));
        connection = new AccessibilityAttachHold$connection$1(..);
        return;
    }

    public AccessibilityAttachHold(Context p0, AccessibilityAttachHold$Callbacks p1, MainScheduler p2, Function1 p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p5)) goto L_c;
        MainScheduler$Companion.handler$default(MainScheduler.Companion, 0, 1, 0);
      L_c:
        if (if-eqz(p4)) goto L_17;
        new AccessibilityAttachHold$1(AccessibilityAttachHold.Companion);
      L_17:
        new AccessibilityAttachHold(p0, p1, MainScheduler$Companion.handler$default(..), new AccessibilityAttachHold$1(..));
        return;
    }

    public static Unit a(AccessibilityAttachHold p0, int p1) {
        AccessibilityAttachHold.listenerForGeneration$lambda$0(p0, p1);
        return AccessibilityAttachHold.listenerForGeneration$lambda$0(..);
    }

    public static final AccessibilityAttachHold$Callbacks access$getCallbacks$p(AccessibilityAttachHold p0) {
        return callbacks;
    }

    public static final boolean access$getHolding$p(AccessibilityAttachHold p0) {
        return holding;
    }

    public static final IAccessibilityAttachListener access$getListener$p(AccessibilityAttachHold p0) {
        return listener;
    }

    public static final void access$setAttachStub$p(AccessibilityAttachHold p0, IAccessibilityAttachBridge p1) {
        attachStub = p1;
        return;
    }

    public static final void access$setPid$p(AccessibilityAttachHold p0, int p1) {
        pid = p1;
        return;
    }

    public static void b(AccessibilityAttachHold p0) {
        AccessibilityAttachHold.timeout$lambda$0(p0);
        return;
    }

    public static void c(AccessibilityAttachHold p0, int p1) {
        AccessibilityAttachHold.listenerForGeneration$lambda$0$0(p0, p1);
        return;
    }

    private final IAccessibilityAttachListener listenerForGeneration(int p0) {
        new k3(0);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        listenerFactory.invoke(new k3(..));
        return Function1.invoke(..);
    }

    private static final Unit listenerForGeneration$lambda$0(AccessibilityAttachHold p0, int p1) {
        new j3(0);
        i = p0;
        e = p1;
        VarHandle.storeStoreFence();
        scheduler.post(new j3(..));
        return Unit.a;
    }

    private static final void listenerForGeneration$lambda$0$0(AccessibilityAttachHold p0, int p1) {
        if (if-eqz(holding)) goto L_d;
        if (if-ne(p1, generation)) goto L_d;
        callbacks.onAttached();
      L_d:
        return;
    }

    private static final void timeout$lambda$0(AccessibilityAttachHold p0) {
        if (if-nez(holding)) goto L_5;
        return;
      L_5:
        p0.release();
        callbacks.onTimeout();
        return;
    }

    public final boolean bindHold(long p0) {
        if (if-eqz(holding)) goto L_6;
        return 0;
      L_6:
        generation = generation;
        pid = 0;
        AccessibilityAttachHold.listenerForGeneration(generation);
        listener = AccessibilityAttachHold.listenerForGeneration(..);
        new Intent(context, AccessibilityBridgeService.class);
        new Intent(..).setAction("com.wispr.flowapp.action.ATTACH_HOLD");
        Intent.setAction(..).getClass();
        context.bindService(Intent.setAction(..), connection, 1);
        if (if-nez(Context.bindService(..))) goto L_4c;
        context.unbindService(connection);
        KotlinExtensionKt.tag(this);
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), "hold: bindService returned false", 0, 4, 0);
        callbacks.onBindFailed(GhostAttachResult.BIND_FALSE);
        return 0;
      L_4c:
        holding = 0;
        scheduler.postDelayed(timeout, GhostAttachResult.BIND_FALSE, "hold: bindService returned false");
        KotlinExtensionKt.tag(callbacks);
        new StringBuilder("hold: bound for ");
        new StringBuilder(..).append(GhostAttachResult.BIND_FALSE, "hold: bindService returned false");
        new StringBuilder(..).append("ms");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd(KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        return 0;
        KotlinExtensionKt.tag(KotlinExtensionKt.tag(..));
        StringBuilder.toString(..).getMessage();
        db0.x("hold: bindService threw: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), StringBuilder.toString(..));
        callbacks.onBindFailed(GhostAttachResult.BIND_THREW);
        return "hold: bound for ";
    }

    public final int getPid() {
        return pid;
    }

    public final boolean isHolding() {
        return holding;
    }

    public final Boolean isServiceAttached() {
        if (if-eqz(attachStub)) goto L_26;
        attachStub.getAccessibilityService();
        if (if-eqz(IAccessibilityAttachBridge.getAccessibilityService(..))) goto L_d;
      L_d:
      L_e:
        Boolean.valueOf(0);
        KotlinExtensionKt.tag(this);
        0.getMessage();
        db0.i("hold: isServiceAttached read failed: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), db0.i(..), Boolean.valueOf(..), 4, Boolean.valueOf(..));
      L_26:
        return Boolean.valueOf(..);
    }

    public final void release() {
        if (if-nez(holding)) goto L_5;
      L_5:
        holding = 0;
        generation = generation;
        scheduler.remove(timeout);
        if (if-eqz(attachStub)) goto L_1c;
        attachStub.clearAttachListener();
      L_1c:
        attachStub = 0;
        listener = 0;
        context.unbindService(connection);
        KotlinExtensionKt.tag(this);
        context.getMessage();
        db0.i("hold: unbindService failed: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default(KotlinExtensionKt.tag(..), db0.i(..), 0, 4, 0);
      L_3c:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityCallbackDispatcher
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityCallbackDispatcher extends IAccessibilityCallback$Stub {
    public static final int $stable = 8;
    private AccessibilityCallbackDispatcher$Listener listener;
    private final Function1 poster;

    public AccessibilityCallbackDispatcher() {
        new AccessibilityCallbackDispatcher(0, 1, 0);
        return;
    }

    public AccessibilityCallbackDispatcher(Function1 p0) {
        new IAccessibilityCallback$Stub();
        if (if-nez(p0)) goto L_1a;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        new b0(3);
        e = new Handler(..);
        VarHandle.storeStoreFence();
      L_1a:
        poster = new b0(..);
        return;
    }

    public AccessibilityCallbackDispatcher(Function1 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new AccessibilityCallbackDispatcher(0);
        return;
    }

    public static void G(AccessibilityCallbackDispatcher p0, String p1) {
        AccessibilityCallbackDispatcher.onInsertionFailedCopyToClipboard$lambda$0(p0, p1);
        return;
    }

    public static void H(AccessibilityCallbackDispatcher p0) {
        AccessibilityCallbackDispatcher.onShakeTriggered$lambda$0(p0);
        return;
    }

    public static void I(AccessibilityCallbackDispatcher p0) {
        AccessibilityCallbackDispatcher.onTypingDetected$lambda$0(p0);
        return;
    }

    public static void J(AccessibilityCallbackDispatcher p0, int p1, int p2, String p3, String p4, String p5, int p6, boolean p7) {
        AccessibilityCallbackDispatcher.onFocusStateChanged$lambda$0(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static void K(AccessibilityCallbackDispatcher p0, IBinder p1) {
        AccessibilityCallbackDispatcher.onAccessibilityServiceDestroyed$lambda$0(p0, p1);
        return;
    }

    public static void b(AccessibilityCallbackDispatcher p0, String p1, String p2) {
        AccessibilityCallbackDispatcher.onAnalyticsEvent$lambda$0(p0, p1, p2);
        return;
    }

    public static Unit c(Handler p0, Runnable p1) {
        AccessibilityCallbackDispatcher.poster$lambda$0$0(p0, p1);
        return AccessibilityCallbackDispatcher.poster$lambda$0$0(..);
    }

    private static final void onAccessibilityServiceDestroyed$lambda$0(AccessibilityCallbackDispatcher p0, IBinder p1) {
        if (if-eqz(listener)) goto L_7;
        listener.onAccessibilityServiceDestroyed(p1);
      L_7:
        return;
    }

    private static final void onAnalyticsEvent$lambda$0(AccessibilityCallbackDispatcher p0, String p1, String p2) {
        if (if-eqz(listener)) goto L_7;
        listener.onAnalyticsEvent(p1, p2);
      L_7:
        return;
    }

    private static final void onFocusStateChanged$lambda$0(AccessibilityCallbackDispatcher p0, int p1, int p2, String p3, String p4, String p5, int p6, boolean p7) {
        if (if-eqz(listener)) goto L_7;
        listener.onFocusStateChanged(p1, p2, p3, p4, p5, p6, p7);
      L_7:
        return;
    }

    private static final void onInsertionFailedCopyToClipboard$lambda$0(AccessibilityCallbackDispatcher p0, String p1) {
        if (if-eqz(listener)) goto L_7;
        listener.onInsertionFailedCopyToClipboard(p1);
      L_7:
        return;
    }

    private static final void onShakeTriggered$lambda$0(AccessibilityCallbackDispatcher p0) {
        if (if-eqz(listener)) goto L_7;
        listener.onShakeTriggered();
      L_7:
        return;
    }

    private static final void onTypingDetected$lambda$0(AccessibilityCallbackDispatcher p0) {
        if (if-eqz(listener)) goto L_7;
        listener.onTypingDetected();
      L_7:
        return;
    }

    private static final Unit poster$lambda$0$0(Handler p0, Runnable p1) {
        p1.getClass();
        p0.post(p1);
        return Unit.a;
    }

    public final AccessibilityCallbackDispatcher$Listener getListener() {
        return listener;
    }

    public void onAccessibilityServiceDestroyed(IBinder p0) {
        new st4(2);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        poster.invoke(new st4(..));
        return;
    }

    public void onAnalyticsEvent(String p0, String p1) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        new p3(0);
        e = this;
        i = p0;
        v = p1;
        VarHandle.storeStoreFence();
        poster.invoke(new p3(..));
        return;
    }

    public void onFocusStateChanged(int p0, int p1, String p2, String p3, String p4, int p5, boolean p6) {
        new Object();
        d = this;
        e = p0;
        i = p1;
        v = p2;
        w = p3;
        A = p4;
        B = p5;
        L = p6;
        VarHandle.storeStoreFence();
        poster.invoke(new Object(..));
        return;
    }

    public void onInsertionFailedCopyToClipboard(String p0) {
        new st4(3);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        poster.invoke(new st4(..));
        return;
    }

    public void onShakeTriggered() {
        new n3(1);
        e = this;
        VarHandle.storeStoreFence();
        poster.invoke(new n3(..));
        return;
    }

    public void onTypingDetected() {
        new n3(0);
        e = this;
        VarHandle.storeStoreFence();
        poster.invoke(new n3(..));
        return;
    }

    public final void setListener(AccessibilityCallbackDispatcher$Listener p0) {
        listener = p0;
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityServiceBridge {
    public static final int $stable = 0;
    public static final AccessibilityServiceBridge$Companion Companion = null;
    private static final long HEALTH_CHECK_INTERVAL_MS = 30000L;
    private static final long INITIAL_BACKOFF_MS = 1000L;
    private static final long IPC_LATENCY_FLUSH_INTERVAL_MS = 300000L;
    private static final String IPC_METHOD_EXTRACT_NEAREST_TEXTS = "extract_nearest_texts";
    private static final String IPC_METHOD_GET_STATE_SNAPSHOT = "get_state_snapshot";
    private static final String IPC_METHOD_INSERT_TEXT = "insert_text";
    private static final String IPC_METHOD_INSERT_TEXT_V3 = "insert_text_v3";
    private static final long MAX_BACKOFF_MS = 30000L;
    private static final long PING_TIMEOUT_MS = 1000L;
    private static final long SHORT_MAX_BACKOFF_MS = 10000L;
    private static final String TAG = "AccessibilityServiceBridge";
    private final MutableStateFlow _connectionState;
    private IFlowAccessibilityService aidlService;
    private final AtomicBoolean backoffCapEventEmitted;
    private final CoroutineScope bridgeScope;
    private IAccessibilityCallback callback;
    private final StateFlow connectionState;
    private final Context context;
    private long currentBackoffMs;
    private final IBinder$DeathRecipient deathRecipient;
    private final AtomicBoolean deathRecipientLinked;
    private Job healthCheckJob;
    private final IpcLatencyTracker ipcLatencyTracker;
    private final AtomicBoolean isBound;
    private final Function0 isParkingEnabled;
    private final AtomicBoolean isReconnecting;
    private final AtomicBoolean isShuttingDown;
    private Job latencyFlushJob;
    private final AtomicInteger nullBindingCount;
    private final AtomicBoolean nullBindingSeen;
    private final Function1 onAnalytics;
    private final AtomicBoolean parkLogged;
    private final Object pauseLock;
    private final Function0 readBindingState;
    private int reconnectAttempt;
    private Job reconnectJob;
    private boolean reconnectPaused;
    private final AccessibilityServiceBridge$serviceConnection$1 serviceConnection;
    private boolean shortBackoffActive;

    static <clinit>() {
        new AccessibilityServiceBridge$Companion(0);
        Companion = new AccessibilityServiceBridge$Companion(..);
        $stable = 8;
        return;
    }

    public AccessibilityServiceBridge(Context p0, CoroutineDispatcher p1, Function1 p2, Function0 p3, Function0 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        context = p0;
        onAnalytics = p2;
        isParkingEnabled = p3;
        readBindingState = p4;
        StateFlowKt.a(AccessibilityServiceBridge$ConnectionState$Disconnected.INSTANCE);
        _connectionState = StateFlowKt.a(..);
        FlowKt.b(StateFlowKt.a(..));
        connectionState = FlowKt.b(..);
        new AtomicBoolean(0);
        isBound = new AtomicBoolean(..);
        new AtomicBoolean(0);
        isReconnecting = new AtomicBoolean(..);
        new AtomicBoolean(0);
        isShuttingDown = new AtomicBoolean(..);
        currentBackoffMs = 1000L;
        new Object();
        pauseLock = new Object(..);
        new AtomicBoolean(0);
        nullBindingSeen = new AtomicBoolean(..);
        new AtomicInteger(0);
        nullBindingCount = new AtomicInteger(..);
        new AtomicBoolean(0);
        parkLogged = new AtomicBoolean(..);
        new AtomicBoolean(0);
        deathRecipientLinked = new AtomicBoolean(..);
        SupervisorKt.b();
        p1.plus(SupervisorKt.b(..));
        CoroutineScopeKt.a(a.plus(..));
        bridgeScope = CoroutineScopeKt.a(..);
        new IpcLatencyTracker();
        ipcLatencyTracker = new IpcLatencyTracker(..);
        new AtomicBoolean(0);
        backoffCapEventEmitted = new AtomicBoolean(..);
        new m3(1);
        b = new Object(..);
        VarHandle.storeStoreFence();
        deathRecipient = new m3(..);
        new AccessibilityServiceBridge$serviceConnection$1(new Object(..));
        serviceConnection = new AccessibilityServiceBridge$serviceConnection$1(..);
        return;
    }

    public AccessibilityServiceBridge(Context p0, CoroutineDispatcher p1, Function1 p2, Function0 p3, Function0 p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(Dispatchers.a)) goto L_11;
        new m4(3);
      L_11:
        if (if-eqz(3)) goto L_1d;
        new f3(26);
      L_1d:
        if (if-eqz(26)) goto L_29;
        new f3(27);
      L_29:
        new AccessibilityServiceBridge(p0, Dispatchers.a, new m4(..), new f3(..), new f3(..));
        return;
    }

    private static final Unit _init_$lambda$0(AnalyticsEvent$DiagnosticsEvent p0) {
        p0.getClass();
        return Unit.a;
    }

    private static final boolean _init_$lambda$1() {
        return 0;
    }

    private static final AccessibilityBindingState _init_$lambda$2() {
        return 0;
    }

    public static AccessibilityBindingState a() {
        AccessibilityServiceBridge._init_$lambda$2();
        return AccessibilityServiceBridge._init_$lambda$2(..);
    }

    public static final void access$emitAnalytics(AccessibilityServiceBridge p0, AnalyticsEvent$DiagnosticsEvent p1) {
        p0.emitAnalytics(p1);
        return;
    }

    public static final void access$emitLatencyBatch(AccessibilityServiceBridge p0) {
        p0.emitLatencyBatch();
        return;
    }

    public static final IFlowAccessibilityService access$getAidlService$p(AccessibilityServiceBridge p0) {
        return aidlService;
    }

    public static final IAccessibilityCallback access$getCallback$p(AccessibilityServiceBridge p0) {
        return callback;
    }

    public static final long access$getCurrentBackoffMs$p(AccessibilityServiceBridge p0) {
        return currentBackoffMs;
    }

    public static final IBinder$DeathRecipient access$getDeathRecipient$p(AccessibilityServiceBridge p0) {
        return deathRecipient;
    }

    public static final AtomicBoolean access$getDeathRecipientLinked$p(AccessibilityServiceBridge p0) {
        return deathRecipientLinked;
    }

    public static final IpcLatencyTracker access$getIpcLatencyTracker$p(AccessibilityServiceBridge p0) {
        return ipcLatencyTracker;
    }

    public static final AtomicInteger access$getNullBindingCount$p(AccessibilityServiceBridge p0) {
        return nullBindingCount;
    }

    public static final AtomicBoolean access$getNullBindingSeen$p(AccessibilityServiceBridge p0) {
        return nullBindingSeen;
    }

    public static final AtomicBoolean access$getParkLogged$p(AccessibilityServiceBridge p0) {
        return parkLogged;
    }

    public static final Object access$getPauseLock$p(AccessibilityServiceBridge p0) {
        return pauseLock;
    }

    public static final int access$getReconnectAttempt$p(AccessibilityServiceBridge p0) {
        return reconnectAttempt;
    }

    public static final boolean access$getReconnectPaused$p(AccessibilityServiceBridge p0) {
        return reconnectPaused;
    }

    public static final boolean access$getShortBackoffActive$p(AccessibilityServiceBridge p0) {
        return shortBackoffActive;
    }

    public static final MutableStateFlow access$get_connectionState$p(AccessibilityServiceBridge p0) {
        return _connectionState;
    }

    public static final Object access$ipcCall(AccessibilityServiceBridge p0, String p1, Object p2, String p3, Function1 p4, nv0 p5) {
        p0.ipcCall(p1, p2, p3, p4, p5);
        return AccessibilityServiceBridge.ipcCall(..);
    }

    public static final AtomicBoolean access$isBound$p(AccessibilityServiceBridge p0) {
        return isBound;
    }

    public static final AtomicBoolean access$isReconnecting$p(AccessibilityServiceBridge p0) {
        return isReconnecting;
    }

    public static final void access$markUnexpectedlyDisconnected(AccessibilityServiceBridge p0) {
        p0.markUnexpectedlyDisconnected();
        return;
    }

    public static final long access$reconnectDelayMs(AccessibilityServiceBridge p0) {
        p0.reconnectDelayMs();
        return AccessibilityServiceBridge.reconnectDelayMs(..);
    }

    public static final void access$scheduleReconnect(AccessibilityServiceBridge p0) {
        p0.scheduleReconnect();
        return;
    }

    public static final void access$setAidlService$p(AccessibilityServiceBridge p0, IFlowAccessibilityService p1) {
        aidlService = p1;
        return;
    }

    public static final void access$setCurrentBackoffMs$p(AccessibilityServiceBridge p0, long p1) {
        currentBackoffMs = p1;
        return;
    }

    public static final void access$setReconnectAttempt$p(AccessibilityServiceBridge p0, int p1) {
        reconnectAttempt = p1;
        return;
    }

    public static final void access$startHealthChecks(AccessibilityServiceBridge p0) {
        p0.startHealthChecks();
        return;
    }

    public static final void access$teardownAndReconnect(AccessibilityServiceBridge p0) {
        p0.teardownAndReconnect();
        return;
    }

    public static NearestTextResult b(boolean p0, String p1, IFlowAccessibilityService p2) {
        AccessibilityServiceBridge.extractNearestTexts$lambda$0(p0, p1, p2);
        return AccessibilityServiceBridge.extractNearestTexts$lambda$0(..);
    }

    public static Unit c(AnalyticsEvent$DiagnosticsEvent p0) {
        AccessibilityServiceBridge._init_$lambda$0(p0);
        return AccessibilityServiceBridge._init_$lambda$0(..);
    }

    public static Object captureFieldSnapshot$default(AccessibilityServiceBridge p0, boolean p1, nv0 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.captureFieldSnapshot(1, p2);
        return AccessibilityServiceBridge.captureFieldSnapshot(..);
    }

    private static final FieldSnapshotResult captureFieldSnapshot$lambda$0(boolean p0, IFlowAccessibilityService p1) {
        p1.getClass();
        p1.captureFieldSnapshot(p0);
        Object.getClass();
        return IFlowAccessibilityService.captureFieldSnapshot(..);
    }

    public static boolean d() {
        AccessibilityServiceBridge._init_$lambda$1();
        return AccessibilityServiceBridge._init_$lambda$1(..);
    }

    private static final void deathRecipient$lambda$0(AccessibilityServiceBridge p0) {
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "Accessibility process died (DeathRecipient)", 0, 4, 0);
        deathRecipientLinked.set(0);
        p0.markUnexpectedlyDisconnected();
        p0.scheduleReconnect();
        return;
    }

    public static InsertTextResult e(String p0, InsertionArm p1, IFlowAccessibilityService p2) {
        AccessibilityServiceBridge.insertText$lambda$0(p0, p1, p2);
        return AccessibilityServiceBridge.insertText$lambda$0(..);
    }

    private final void emitAnalytics(AnalyticsEvent$DiagnosticsEvent p0) {
        onAnalytics.invoke(p0);
        return;
        onAnalytics.getMessage();
        db0.i("analytics emit failed: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", db0.i(..), 0, 4, 0);
        return;
    }

    private final void emitLatencyBatch() {
        ipcLatencyTracker.snapshotAndReset();
        Map.entrySet();
        Map.entrySet(..).iterator();
      L_e:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7a;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new Pair("method", Map$Entry.getKey(..));
        Map$Entry.getValue(..).getTotalCount();
        Integer.valueOf(IpcLatencyTracker$Snapshot.getTotalCount(..));
        new Pair("sample_count", Integer.valueOf(..));
        Map$Entry.getValue(..).getP50Ms();
        Long.valueOf(IpcLatencyTracker$Snapshot.getP50Ms(..), v7);
        new Pair("p50_ms", Long.valueOf(..));
        Map$Entry.getValue(..).getP95Ms();
        Long.valueOf(IpcLatencyTracker$Snapshot.getP95Ms(..), v8);
        new Pair("p95_ms", Long.valueOf(..));
        Map$Entry.getValue(..).getMaxMs();
        Long.valueOf(IpcLatencyTracker$Snapshot.getMaxMs(..), Long.valueOf(..));
        new Pair("max_ms", Long.valueOf(..));
        c.f(Pair.<init>(..));
        new AnalyticsEvent$DiagnosticsEvent$BridgeIpcLatency(c.f(..));
        AccessibilityServiceBridge.emitAnalytics(new AnalyticsEvent$DiagnosticsEvent$BridgeIpcLatency(..));
      L_7a:
        return;
    }

    private static final NearestTextResult extractNearestTexts$lambda$0(boolean p0, String p1, IFlowAccessibilityService p2) {
        p2.getClass();
        p2.extractNearestTexts(p0, p1);
        Object.getClass();
        return IFlowAccessibilityService.extractNearestTexts(..);
    }

    public static void f(AccessibilityServiceBridge p0) {
        AccessibilityServiceBridge.deathRecipient$lambda$0(p0);
        return;
    }

    public static FieldSnapshotResult g(boolean p0, IFlowAccessibilityService p1) {
        AccessibilityServiceBridge.captureFieldSnapshot$lambda$0(p0, p1);
        return AccessibilityServiceBridge.captureFieldSnapshot$lambda$0(..);
    }

    private static final InsertTextResult insertText$lambda$0(String p0, InsertionArm p1, IFlowAccessibilityService p2) {
        p2.getClass();
        p1.getWire();
        p2.insertText(p0, InsertionArm.getWire(..));
        Object.getClass();
        return IFlowAccessibilityService.insertText(..);
    }

    private final Object ipcCall(String p0, Object p1, String p2, Function1 p3, nv0 p4) {
        new AccessibilityServiceBridge$ipcCall$2(this, p0, p1, p2, p3, 0);
        BuildersKt.g(Dispatchers.a, new AccessibilityServiceBridge$ipcCall$2(..), p4);
        return BuildersKt.g(..);
    }

    public static Object ipcCall$default(AccessibilityServiceBridge p0, String p1, Object p2, String p3, Function1 p4, nv0 p5, int p6, Object p7) {
        if (if-eqz(p6)) goto L_5;
      L_5:
        p0.ipcCall(p1, p2, 0, p4, p5);
        return AccessibilityServiceBridge.ipcCall(..);
    }

    private final void markUnexpectedlyDisconnected() {
        if (if-nez(aidlService)) goto L_5;
        return;
      L_5:
        aidlService = 0;
        _connectionState.setValue(AccessibilityServiceBridge$ConnectionState$Disconnected.INSTANCE);
        AccessibilityServiceStateHolder.onUnboundUnexpectedly();
        return;
    }

    private final long reconnectDelayMs() {
        nullBindingCount.get();
        if (if-lt(AtomicInteger.get(..), 3)) goto L_7d;
        isParkingEnabled.invoke();
        Function0.invoke(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_1f;
      L_1f:
        readBindingState.invoke();
        BridgeReconnectPolicy.INSTANCE.nextDelayMs(1, AtomicInteger.get(..), Function0.invoke(..), currentBackoffMs, v7);
        if (if-lez(v9)) goto L_7c;
        parkLogged.compareAndSet(0, 1);
        if (if-eqz(AtomicBoolean.compareAndSet(..))) goto L_7c;
        if (if-eqz(Function0.invoke(..))) goto L_47;
        Function0.invoke(..).getEnabledInSettings();
      L_47:
      L_48:
        if (if-eqz(Function0.invoke(..))) goto L_4f;
        Function0.invoke(..).getBoundPerManager();
      L_4f:
      L_50:
        new StringBuilder("Parking reconnect for ");
        new StringBuilder(..).append(BridgeReconnectPolicy.nextDelayMs(..), 1);
        new StringBuilder(..).append("ms after ");
        new StringBuilder(..).append(AtomicInteger.get(..));
        new StringBuilder(..).append(" null bindings (enabledInSettings=");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(", bound=");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        FlowLoggerKt.logi("AccessibilityServiceBridge", StringBuilder.toString(..));
      L_7c:
        return BridgeReconnectPolicy.nextDelayMs(..);
      L_7d:
        return currentBackoffMs;
      L_7e:
        StringBuilder.toString(..).getMessage();
        db0.i("reconnect policy read failed; using backoff: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", db0.i(..), 0, 4, 0);
        return currentBackoffMs;
    }

    private final Object safeIpc(Object p0, Function1 p1) {
        if (if-eqz(aidlService)) goto L_c;
        p1.invoke(aidlService);
        if (if-nez(Function1.invoke(..))) goto L_b;
      L_b:
        return Function1.invoke(..);
      L_c:
        return p0;
    }

    private final void safeIpc(Function1 p0) {
        if (if-eqz(aidlService)) goto L_7;
        p0.invoke(aidlService);
      L_7:
        return;
    }

    private final Object safeIpcTimed(Object p0, String p1, Function1 p2) {
        if (if-nez(aidlService)) goto L_5;
      L_5:
        SystemClock.elapsedRealtime();
        p2.invoke(aidlService);
        SystemClock.elapsedRealtime();
        ipcLatencyTracker.record(p1, SystemClock.elapsedRealtime(..), v4);
        return Function1.invoke(..);
      L_18:
        return p0;
    }

    private final void scheduleReconnect() {
        isShuttingDown.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_9;
        return;
      L_9:
        if (if-eqz(reconnectPaused)) goto L_12;
        return;
      L_12:
        isReconnecting.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1d;
        return;
      L_1d:
        reconnectAttempt = reconnectAttempt;
        new AccessibilityServiceBridge$ConnectionState$Reconnecting(reconnectAttempt);
        _connectionState.setValue(new AccessibilityServiceBridge$ConnectionState$Reconnecting(..));
        new AccessibilityServiceBridge$scheduleReconnect$1$1(this, 0);
        BuildersKt.d(bridgeScope, 0, 0, new AccessibilityServiceBridge$scheduleReconnect$1$1(..), 3);
        reconnectJob = BuildersKt.d(..);
        return;
        throw this;
    }

    private final void startHealthChecks() {
        if (if-eqz(healthCheckJob)) goto L_8;
        healthCheckJob.e(0);
      L_8:
        new AccessibilityServiceBridge$startHealthChecks$1(this, 0);
        BuildersKt.d(bridgeScope, 0, 0, new AccessibilityServiceBridge$startHealthChecks$1(..), 3);
        healthCheckJob = BuildersKt.d(..);
        return;
    }

    private final void startLatencyFlushIfNeeded() {
        if (if-eqz(latencyFlushJob)) goto L_c;
        latencyFlushJob.isActive();
        if (if-ne(Job.isActive(..), 1)) goto L_c;
        return;
      L_c:
        new AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(this, 0);
        BuildersKt.d(bridgeScope, 0, 0, new AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(..), 3);
        latencyFlushJob = BuildersKt.d(..);
        return;
    }

    private final void teardownAndReconnect() {
        if (if-eqz(aidlService)) goto L_9;
        aidlService.asBinder();
      L_9:
      L_a:
        AccessibilityServiceBridge.markUnexpectedlyDisconnected();
        if (if-eqz(0)) goto L_1d;
        deathRecipientLinked.getAndSet(0);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1d;
        0.unlinkToDeath(deathRecipient, 0);
      L_1d:
        context.unbindService(serviceConnection);
        isBound.set(0);
        AccessibilityServiceBridge.scheduleReconnect();
        return;
    }

    public final void bind() {
        isShuttingDown.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_d;
      L_d:
        AccessibilityServiceBridge.startLatencyFlushIfNeeded();
        isBound.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_1a;
      L_19:
        return;
      L_1a:
        new Intent(context, AccessibilityBridgeService.class);
        context.bindService(new Intent(..), serviceConnection, 1);
        if (if-eqz(Context.bindService(..))) goto L_36;
        FlowLoggerKt.logd("AccessibilityServiceBridge", "Binding to AccessibilityBridgeService");
        return;
      L_36:
        new StringBuilder("Binding to AccessibilityBridgeService");
        new StringBuilder(..).append(new Intent(..));
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        FlowLoggerKt.loge$default("AccessibilityServiceBridge", StringBuilder.toString(..), 0, 4, 0);
        isBound.set(0);
        AccessibilityServiceBridge.scheduleReconnect();
        return;
      L_55:
        isBound.getMessage();
        db0.x("Failed to bind: ", Throwable.getMessage(..), "AccessibilityServiceBridge", isBound);
        isBound.set(0);
        AccessibilityServiceBridge.scheduleReconnect();
        return;
    }

    public final void cancelPendingVerification() {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.cancelPendingVerification();
      L_7:
        return;
    }

    public final Object captureFieldSnapshot(boolean p0, nv0 p1) {
        FieldSnapshotResult.Companion.getNULL();
        new Object();
        d = p0;
        VarHandle.storeStoreFence();
        AccessibilityServiceBridge.ipcCall$default(this, "captureFieldSnapshot", FieldSnapshotResult$Companion.getNULL(..), 0, new Object(..), p1, 4, 0);
        return AccessibilityServiceBridge.ipcCall$default(..);
    }

    public final void clearDictationStartSnapshot() {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.clearDictationStartSnapshot();
      L_7:
        return;
    }

    public final Object extractNearestTexts(boolean p0, String p1, nv0 p2) {
        NearestTextResult.Companion.getNULL();
        new f5(0);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        AccessibilityServiceBridge.ipcCall("extractNearestTexts", NearestTextResult$Companion.getNULL(..), "extract_nearest_texts", new f5(..), p2);
        return AccessibilityServiceBridge.ipcCall(..);
    }

    public final StateFlow getConnectionState() {
        return connectionState;
    }

    public final String getCurrentBrowserUrl() {
        if (if-eqz(aidlService)) goto L_c;
        aidlService.getCurrentBrowserUrl();
        if (if-nez(IFlowAccessibilityService.getCurrentBrowserUrl(..))) goto L_b;
      L_b:
        return IFlowAccessibilityService.getCurrentBrowserUrl(..);
      L_c:
        return 0;
    }

    public final String getCurrentPackageName() {
        if (if-eqz(aidlService)) goto L_c;
        aidlService.getCurrentPackageName();
        if (if-nez(IFlowAccessibilityService.getCurrentPackageName(..))) goto L_b;
      L_b:
        return IFlowAccessibilityService.getCurrentPackageName(..);
      L_c:
        return 0;
    }

    public final AccessibilityStateSnapshot getStateSnapshot() {
        AccessibilityStateSnapshot.Companion.getUNAVAILABLE();
        if (if-nez(aidlService)) goto L_d;
        return AccessibilityStateSnapshot$Companion.getUNAVAILABLE(..);
      L_d:
        SystemClock.elapsedRealtime();
        aidlService.getStateSnapshot();
        Object.getClass();
        SystemClock.elapsedRealtime();
        ipcLatencyTracker.record("get_state_snapshot", SystemClock.elapsedRealtime(..), v6);
        return IFlowAccessibilityService.getStateSnapshot(..);
    }

    public final Object insertText(String p0, InsertionArm p1, nv0 p2) {
        new InsertTextResult(0, "IPC_FAILED");
        p1.ordinal();
        if (if-eq(AccessibilityServiceBridge$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_1f;
        if (if-ne(AccessibilityServiceBridge$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_1a;
      L_18:
      L_1a:
        ra0.d();
        return 0;
      L_1f:
      L_22:
        new y(1);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        0.ipcCall("insertText", new InsertTextResult(..), "insert_text_v3", new y(..), p2);
        return AccessibilityServiceBridge.ipcCall(..);
    }

    public final boolean isCurrentAppRestrictedBankingApp() {
        if (if-eqz(aidlService)) goto L_9;
        aidlService.isCurrentAppRestrictedBankingApp();
        return IFlowAccessibilityService.isCurrentAppRestrictedBankingApp(..);
      L_9:
        return 0;
    }

    public final boolean isKeyboardVisible() {
        if (if-eqz(aidlService)) goto L_9;
        aidlService.isKeyboardVisible();
        return IFlowAccessibilityService.isKeyboardVisible(..);
      L_9:
        return 0;
    }

    public final boolean isStaleCallback(IBinder p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        if (if-eqz(aidlService)) goto L_16;
        aidlService.asBinder();
        if (if-nez(IInterface.asBinder(..))) goto L_f;
      L_f:
        p0.equals(IInterface.asBinder(..));
        return Object.equals(..);
      L_16:
        return 0;
    }

    public final void onRemoteServiceDestroyed(IBinder p0) {
        Looper.myLooper();
        Looper.getMainLooper();
        Intrinsics.c(Looper.myLooper(..), Looper.getMainLooper(..));
        if (if-eqz(Intrinsics.c(..))) goto L_3d;
        isShuttingDown.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_17;
      L_17:
        if (if-eqz(aidlService)) goto L_3c;
        aidlService.asBinder();
        if (if-nez(IInterface.asBinder(..))) goto L_22;
      L_22:
        if (if-eqz(p0)) goto L_32;
        p0.equals(IInterface.asBinder(..));
        if (if-nez(Object.equals(..))) goto L_32;
        FlowLoggerKt.logd("AccessibilityServiceBridge", "Stale onAccessibilityServiceDestroyed — bridge has rebound to a fresh service; ignoring");
        return;
      L_32:
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "FlowAccessibilityService destroyed (callback) — unbinding and reconnecting", 0, 4, 0);
        AccessibilityServiceBridge.teardownAndReconnect();
      L_3c:
        return;
      L_3d:
        ra0.p("onRemoteServiceDestroyed must be called on the Main thread");
        return;
    }

    public final void reconnectNow() {
        isShuttingDown.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_9;
      L_9:
        if (if-eqz(aidlService)) goto L_e;
      L_d:
        return;
      L_e:
        if (if-eqz(reconnectJob)) goto L_16;
        reconnectJob.e(0);
      L_16:
        currentBackoffMs = 1000L;
        reconnectAttempt = 0;
        nullBindingCount.set(0);
        parkLogged.set(0);
        new AccessibilityServiceBridge$reconnectNow$1(this, 0);
        BuildersKt.d(bridgeScope, 0, 0, new AccessibilityServiceBridge$reconnectNow$1(..), 3);
        reconnectJob = BuildersKt.d(..);
        return;
    }

    public final void refreshBrowserUrl() {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.refreshBrowserUrl();
      L_7:
        return;
    }

    public final void requestFocusReEvaluation() {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.requestFocusReEvaluation();
      L_7:
        return;
    }

    public final boolean sawNullBinding() {
        nullBindingSeen.get();
        return AtomicBoolean.get(..);
    }

    public final void setAxInsertionVerificationEnabled(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setAxInsertionVerificationEnabled(p0);
      L_7:
        return;
    }

    public final void setCallback(IAccessibilityCallback p0) {
        p0.getClass();
        callback = p0;
        if (if-eqz(aidlService)) goto L_c;
        aidlService.registerCallback(p0);
      L_c:
        return;
        aidlService.getMessage();
        db0.i("Failed to register callback: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", db0.i(..), 0, 4, 0);
        return;
    }

    public final void setContextAwarenessEnabled(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setContextAwarenessEnabled(p0);
      L_7:
        return;
    }

    public final void setCurrentTranscriptionId(String p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setCurrentTranscriptionId(p0);
      L_7:
        return;
    }

    public final void setDictationActive(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setDictationActive(p0);
      L_7:
        return;
    }

    public final void setDictationStartSnapshot(FieldSnapshotResult p0) {
        p0.getClass();
        if (if-eqz(aidlService)) goto L_a;
        aidlService.setDictationStartSnapshot(p0);
      L_a:
        return;
    }

    public final void setGenericActionSetTextFallbackEnabled(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setGenericActionSetTextFallbackEnabled(p0);
      L_7:
        return;
    }

    public final void setImeReacquireInCallUiEnabled(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setImeReacquireInCallUiEnabled(p0);
      L_7:
        return;
    }

    public final void setImeReacquireSystemSurfacesEnabled(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setImeReacquireSystemSurfacesEnabled(p0);
      L_7:
        return;
    }

    public final void setInsertionExperimentVariant(String p0) {
        p0.getClass();
        if (if-eqz(aidlService)) goto L_a;
        aidlService.setInsertionExperimentVariant(p0);
      L_a:
        return;
    }

    public final void setReconnectPaused(boolean p0) {
        if (if-ne(reconnectPaused, p0)) goto L_9;
        return;
      L_9:
        reconnectPaused = p0;
        if (if-eqz(p0)) goto L_20;
        if (if-eqz(reconnectJob)) goto L_19;
        reconnectJob.e(0);
      L_19:
        isReconnecting.set(0);
        return;
      L_20:
        isShuttingDown.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_35;
        if (if-nez(aidlService)) goto L_35;
        isBound.set(0);
        isReconnecting.scheduleReconnect();
      L_35:
        return;
      L_36:
        throw isReconnecting;
    }

    public final void setShortBackoffActive(boolean p0) {
        if (if-ne(shortBackoffActive, p0)) goto L_5;
      L_5:
        shortBackoffActive = p0;
        if (if-eqz(p0)) goto L_56;
        backoffCapEventEmitted.compareAndSet(0, 1);
        if (if-eqz(AtomicBoolean.compareAndSet(..))) goto L_4d;
        Long.valueOf(currentBackoffMs, v5);
        new Pair("previous_backoff_ms", Long.valueOf(..));
        Long.valueOf(10000L, v3);
        new Pair("clamped_to_ms", Long.valueOf(..));
        if (if-lez(currentBackoffMs)) goto L_34;
      L_34:
        Boolean.valueOf(1);
        new Pair("was_above_cap", Boolean.valueOf(..));
        c.f(Pair.<init>(..));
        new AnalyticsEvent$DiagnosticsEvent$BridgeReconnectBackoffCapped(c.f(..));
        AccessibilityServiceBridge.emitAnalytics(new AnalyticsEvent$DiagnosticsEvent$BridgeReconnectBackoffCapped(..));
      L_4d:
        if (if-lez(c.f(..))) goto L_55;
        currentBackoffMs = 10000L;
      L_55:
        return;
      L_56:
        currentBackoffMs.set(new Pair(..));
        return;
    }

    public final void setSurroundingTextNullFallbackEnabled(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setSurroundingTextNullFallbackEnabled(p0);
      L_7:
        return;
    }

    public final void setTickTimeNudgeReadOnly(boolean p0) {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.setTickTimeNudgeReadOnly(p0);
      L_7:
        return;
    }

    public final void startShakeDetection() {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.startShakeDetection();
      L_7:
        return;
    }

    public final void stopShakeDetection() {
        if (if-eqz(aidlService)) goto L_7;
        aidlService.stopShakeDetection();
      L_7:
        return;
    }

    public final void unbind() {
        isShuttingDown.set(1);
        AccessibilityServiceStateHolder.onUnboundIntentionally();
        AccessibilityServiceBridge.emitLatencyBatch();
        CoroutineScopeKt.b(bridgeScope, 0);
        latencyFlushJob = 0;
        if (if-eqz(callback)) goto L_21;
        if (if-eqz(aidlService)) goto L_21;
        aidlService.unregisterCallback(callback);
      L_21:
        aidlService = 0;
        isBound.getAndSet(0);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_45;
        context.unbindService(serviceConnection);
        context.getMessage();
        db0.i("Error during unbind: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", db0.i(..), 0, 4, 0);
      L_45:
        _connectionState.setValue(AccessibilityServiceBridge$ConnectionState$Disconnected.INSTANCE);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityStateSnapshot
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityStateSnapshot {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    public static final AccessibilityStateSnapshot$Companion Companion;
    private static final AccessibilityStateSnapshot UNAVAILABLE;
    private final String currentBrowserUrl;
    private final String currentPackageName;
    private final boolean isKeyboardVisible;
    private final boolean isRestrictedBankingApp;

    static <clinit>() {
        new AccessibilityStateSnapshot$Companion(0);
        Companion = new AccessibilityStateSnapshot$Companion(..);
        new AccessibilityStateSnapshot$Creator();
        CREATOR = new AccessibilityStateSnapshot$Creator(..);
        new AccessibilityStateSnapshot(0, 0, 0, 0);
        UNAVAILABLE = new AccessibilityStateSnapshot(..);
        return;
    }

    public AccessibilityStateSnapshot(boolean p0, String p1, String p2, boolean p3) {
        new Object();
        isKeyboardVisible = p0;
        currentPackageName = p1;
        currentBrowserUrl = p2;
        isRestrictedBankingApp = p3;
        return;
    }

    public static final AccessibilityStateSnapshot access$getUNAVAILABLE$cp() {
        return AccessibilityStateSnapshot.UNAVAILABLE;
    }

    public static AccessibilityStateSnapshot copy$default(AccessibilityStateSnapshot p0, boolean p1, String p2, String p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(isKeyboardVisible, currentPackageName, currentBrowserUrl, isRestrictedBankingApp);
        return AccessibilityStateSnapshot.copy(..);
    }

    public final boolean component1() {
        return isKeyboardVisible;
    }

    public final String component2() {
        return currentPackageName;
    }

    public final String component3() {
        return currentBrowserUrl;
    }

    public final boolean component4() {
        return isRestrictedBankingApp;
    }

    public final AccessibilityStateSnapshot copy(boolean p0, String p1, String p2, boolean p3) {
        new AccessibilityStateSnapshot(p0, p1, p2, p3);
        return new AccessibilityStateSnapshot(..);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(isKeyboardVisible, isKeyboardVisible)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(currentPackageName, currentPackageName);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(currentBrowserUrl, currentBrowserUrl);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(isRestrictedBankingApp, isRestrictedBankingApp)) goto L_30;
        return 0;
      L_30:
        return 1;
    }

    public final String getCurrentBrowserUrl() {
        return currentBrowserUrl;
    }

    public final String getCurrentPackageName() {
        return currentPackageName;
    }

    public int hashCode() {
        Boolean.hashCode(isKeyboardVisible);
        if (if-nez(currentPackageName)) goto L_f;
      L_f:
        0.hashCode();
      L_13:
        if (if-nez(currentBrowserUrl)) goto L_1b;
      L_1b:
        currentBrowserUrl.hashCode();
      L_1f:
        Boolean.hashCode(isRestrictedBankingApp);
        return Boolean.hashCode(..);
    }

    public final boolean isKeyboardVisible() {
        return isKeyboardVisible;
    }

    public final boolean isRestrictedBankingApp() {
        return isRestrictedBankingApp;
    }

    public String toString() {
        new StringBuilder("AccessibilityStateSnapshot(isKeyboardVisible=");
        new StringBuilder(..).append(isKeyboardVisible);
        new StringBuilder(..).append(", currentPackageName=");
        new StringBuilder(..).append(currentPackageName);
        new StringBuilder(..).append(", currentBrowserUrl=");
        new StringBuilder(..).append(currentBrowserUrl);
        new StringBuilder(..).append(", isRestrictedBankingApp=");
        new StringBuilder(..).append(isRestrictedBankingApp);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(isKeyboardVisible);
        p0.writeString(currentPackageName);
        p0.writeString(currentBrowserUrl);
        p0.writeInt(isRestrictedBankingApp);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.BridgeReconnectPolicy
// ============================================================
package com.wispr.flowapp.ipc;

public final class BridgeReconnectPolicy {
    public static final int $stable = 0;
    public static final long DISABLED_BACKSTOP_MS = 900000L;
    public static final long GHOST_BACKSTOP_MS = 300000L;
    public static final BridgeReconnectPolicy INSTANCE = null;
    public static final int QUICK_NULL_BINDINGS = 3;

    static <clinit>() {
        new BridgeReconnectPolicy();
        INSTANCE = new BridgeReconnectPolicy(..);
        return;
    }

    private BridgeReconnectPolicy() {
        new Object();
        return;
    }

    public final long nextDelayMs(boolean p0, int p1, AccessibilityBindingState p2, long p3) {
        if (if-eqz(p0)) goto L_2b;
        if (if-ge(p1, 3)) goto L_6;
      L_6:
        if (if-eqz(p2)) goto L_2b;
        p2.getBoundPerManager();
        Intrinsics.c(AccessibilityBindingState.getBoundPerManager(..), Boolean.FALSE);
        if (if-nez(Intrinsics.c(..))) goto L_15;
      L_15:
        p2.getEnabledInSettings();
        Intrinsics.c(AccessibilityBindingState.getEnabledInSettings(..), Boolean.FALSE);
        if (if-eqz(Intrinsics.c(..))) goto L_23;
      L_23:
      L_26:
        Math.max(p3, v5, 300000L, Boolean.FALSE);
        return Math.max(..);
      L_2b:
        return p3;
    }

    public final boolean shouldReconnectOnServicesChange(AccessibilityBindingState p0, boolean p1) {
        p0.getClass();
        p0.getBoundPerManager();
        if (if-eqz(AccessibilityBindingState.getBoundPerManager(..))) goto L_21;
        Boolean.booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_21;
        if (if-eqz(p1)) goto L_1f;
        p0.getEnabledInSettings();
        Intrinsics.c(AccessibilityBindingState.getEnabledInSettings(..), Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_1f;
      L_1f:
        return 0;
      L_21:
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.FieldSnapshotResult
// ============================================================
package com.wispr.flowapp.ipc;

public final class FieldSnapshotResult {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    public static final FieldSnapshotResult$Companion Companion;
    private static final FieldSnapshotResult NULL;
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

    static <clinit>() {
        new FieldSnapshotResult$Companion(0);
        Companion = new FieldSnapshotResult$Companion(..);
        new FieldSnapshotResult$Creator();
        CREATOR = new FieldSnapshotResult$Creator(..);
        new FieldSnapshotResult(0, 0, 0, 0, 0, 0, 0L, v9, 0L, v11, 0L, v13, 1, 0, 0);
        NULL = new FieldSnapshotResult(..);
        return;
    }

    public FieldSnapshotResult(String p0, String p1, String p2, String p3, String p4, String p5, long p6, long p7, long p8, boolean p9, String p10, String p11) {
        new Object();
        packageName = p0;
        className = p1;
        viewIdResourceName = p2;
        textBeforeCursor = p3;
        textAfterCursor = p4;
        selectedText = p5;
        capturedAtMs = p6;
        nodeIdentityHash = p7;
        boundsIndependentHash = p8;
        isNull = p9;
        hintText = p10;
        contentDescription = p11;
        return;
    }

    public FieldSnapshotResult(String p0, String p1, String p2, String p3, String p4, String p5, long p6, long p7, long p8, boolean p9, String p10, String p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(0)) goto L_13;
      L_13:
      L_15:
        if (if-eqz(p12)) goto L_30;
      L_30:
      L_46:
        new FieldSnapshotResult(p0, p1, p2, p3, p4, p5, p6, v10, p7, v12, p8, v14, p9, p10, p11);
        return;
    }

    public static final FieldSnapshotResult access$getNULL$cp() {
        return FieldSnapshotResult.NULL;
    }

    public static FieldSnapshotResult copy$default(FieldSnapshotResult p0, String p1, String p2, String p3, String p4, String p5, String p6, long p7, long p8, long p9, boolean p10, String p11, String p12, int p13, Object p14) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v6)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v7)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v8)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v10)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v12)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v14)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v15)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(p13)) goto L_88;
      L_6f:
      L_88:
      L_8b:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p8, p9, p9, p10, p10, p11, p11);
        return FieldSnapshotResult.copy(..);
    }

    public final String component1() {
        return packageName;
    }

    public final boolean component10() {
        return isNull;
    }

    public final String component11() {
        return hintText;
    }

    public final String component12() {
        return contentDescription;
    }

    public final String component2() {
        return className;
    }

    public final String component3() {
        return viewIdResourceName;
    }

    public final String component4() {
        return textBeforeCursor;
    }

    public final String component5() {
        return textAfterCursor;
    }

    public final String component6() {
        return selectedText;
    }

    public final long component7() {
        return capturedAtMs;
    }

    public final long component8() {
        return nodeIdentityHash;
    }

    public final long component9() {
        return boundsIndependentHash;
    }

    public final FieldSnapshotResult copy(String p0, String p1, String p2, String p3, String p4, String p5, long p6, long p7, long p8, boolean p9, String p10, String p11) {
        new FieldSnapshotResult(p0, p1, p2, p3, p4, p5, p6, v8, p7, v10, p8, v12, p9, p10, p11);
        return new FieldSnapshotResult(..);
    }

    public final int describeContents() {
        return 0;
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
        Intrinsics.c(className, className);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(viewIdResourceName, viewIdResourceName);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(textBeforeCursor, textBeforeCursor);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(textAfterCursor, textAfterCursor);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(selectedText, selectedText);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eqz(Intrinsics.c(..))) goto L_57;
        return 0;
      L_57:
        if (if-eqz(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        if (if-eqz(Intrinsics.c(..))) goto L_69;
        return 0;
      L_69:
        if (if-eq(isNull, isNull)) goto L_70;
        return 0;
      L_70:
        Intrinsics.c(hintText, hintText);
        if (if-nez(Intrinsics.c(..))) goto L_7b;
        return 0;
      L_7b:
        Intrinsics.c(contentDescription, contentDescription);
        if (if-nez(Intrinsics.c(..))) goto L_86;
        return 0;
      L_86:
        return 1;
    }

    public final long getBoundsIndependentHash() {
        return boundsIndependentHash;
    }

    public final long getCapturedAtMs() {
        return capturedAtMs;
    }

    public final String getClassName() {
        return className;
    }

    public final String getContentDescription() {
        return contentDescription;
    }

    public final String getHintText() {
        return hintText;
    }

    public final long getNodeIdentityHash() {
        return nodeIdentityHash;
    }

    public final String getPackageName() {
        return packageName;
    }

    public final String getSelectedText() {
        return selectedText;
    }

    public final String getTextAfterCursor() {
        return textAfterCursor;
    }

    public final String getTextBeforeCursor() {
        return textBeforeCursor;
    }

    public final String getViewIdResourceName() {
        return viewIdResourceName;
    }

    public int hashCode() {
        if (if-nez(packageName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(className)) goto L_14;
      L_14:
        0.hashCode();
      L_18:
        if (if-nez(viewIdResourceName)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(textBeforeCursor)) goto L_2c;
      L_2c:
        0.hashCode();
      L_30:
        if (if-nez(textAfterCursor)) goto L_38;
      L_38:
        0.hashCode();
      L_3c:
        if (if-nez(selectedText)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        sx2.b(String.hashCode(..), 31, capturedAtMs, v4);
        sx2.b(sx2.b(..), 31, nodeIdentityHash, v4);
        sx2.b(sx2.b(..), 31, boundsIndependentHash, v4);
        xp5.e(sx2.b(..), 31, isNull);
        if (if-nez(hintText)) goto L_68;
      L_68:
        0.hashCode();
      L_6c:
        if (if-nez(contentDescription)) goto L_73;
      L_73:
        contentDescription.hashCode();
      L_77:
        return xp5.e(..);
    }

    public final boolean isNull() {
        return isNull;
    }

    public String toString() {
        g.m("FieldSnapshotResult(packageName=", packageName, ", className=", className, ", viewIdResourceName=");
        xp5.x(g.m(..), viewIdResourceName, ", textBeforeCursor=", textBeforeCursor, ", textAfterCursor=");
        xp5.x(g.m(..), textAfterCursor, ", selectedText=", selectedText, ", capturedAtMs=");
        g.m(..).append(capturedAtMs, v8);
        g.C(g.m(..), ", nodeIdentityHash=", nodeIdentityHash, v10, ", boundsIndependentHash=");
        g.m(..).append(boundsIndependentHash, v12);
        g.m(..).append(", isNull=");
        g.m(..).append(isNull);
        xp5.x(g.m(..), ", hintText=", hintText, ", contentDescription=", contentDescription);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

    public final void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(packageName);
        p0.writeString(className);
        p0.writeString(viewIdResourceName);
        p0.writeString(textBeforeCursor);
        p0.writeString(textAfterCursor);
        p0.writeString(selectedText);
        p0.writeLong(capturedAtMs, v1);
        p0.writeLong(nodeIdentityHash, v1);
        p0.writeLong(boundsIndependentHash, v1);
        p0.writeInt(isNull);
        p0.writeString(hintText);
        p0.writeString(contentDescription);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachBridge
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IAccessibilityAttachBridge {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IAccessibilityAttachBridge";

    public abstract void clearAttachListener() {
        // native or abstract
    }

    public abstract IBinder getAccessibilityService() {
        // native or abstract
    }

    public abstract int getPid() {
        // native or abstract
    }

    public abstract void setAttachListener(IAccessibilityAttachListener p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachListener
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IAccessibilityAttachListener {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IAccessibilityAttachListener";

    public abstract void onAttached() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityCallback
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IAccessibilityCallback {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IAccessibilityCallback";

    public abstract void onAccessibilityServiceDestroyed(IBinder p0) {
        // native or abstract
    }

    public abstract void onAnalyticsEvent(String p0, String p1) {
        // native or abstract
    }

    public abstract void onFocusStateChanged(int p0, int p1, String p2, String p3, String p4, int p5, boolean p6) {
        // native or abstract
    }

    public abstract void onInsertionFailedCopyToClipboard(String p0) {
        // native or abstract
    }

    public abstract void onShakeTriggered() {
        // native or abstract
    }

    public abstract void onTypingDetected() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IFlowAccessibilityService
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IFlowAccessibilityService {
    public static final String DESCRIPTOR = "com.wispr.flowapp.ipc.IFlowAccessibilityService";

    public abstract void cancelPendingVerification() {
        // native or abstract
    }

    public abstract FieldSnapshotResult captureFieldSnapshot(boolean p0) {
        // native or abstract
    }

    public abstract void clearDictationStartSnapshot() {
        // native or abstract
    }

    public abstract NearestTextResult extractNearestTexts(boolean p0, String p1) {
        // native or abstract
    }

    public abstract String getCurrentBrowserUrl() {
        // native or abstract
    }

    public abstract String getCurrentPackageName() {
        // native or abstract
    }

    public abstract AccessibilityStateSnapshot getStateSnapshot() {
        // native or abstract
    }

    public abstract InsertTextResult insertText(String p0, String p1) {
        // native or abstract
    }

    public abstract boolean isCurrentAppRestrictedBankingApp() {
        // native or abstract
    }

    public abstract boolean isKeyboardVisible() {
        // native or abstract
    }

    public abstract boolean ping() {
        // native or abstract
    }

    public abstract void refreshBrowserUrl() {
        // native or abstract
    }

    public abstract void registerCallback(IAccessibilityCallback p0) {
        // native or abstract
    }

    public abstract void requestFocusReEvaluation() {
        // native or abstract
    }

    public abstract void setAxInsertionVerificationEnabled(boolean p0) {
        // native or abstract
    }

    public abstract void setContextAwarenessEnabled(boolean p0) {
        // native or abstract
    }

    public abstract void setCurrentTranscriptionId(String p0) {
        // native or abstract
    }

    public abstract void setDictationActive(boolean p0) {
        // native or abstract
    }

    public abstract void setDictationStartSnapshot(FieldSnapshotResult p0) {
        // native or abstract
    }

    public abstract void setGenericActionSetTextFallbackEnabled(boolean p0) {
        // native or abstract
    }

    public abstract void setImeReacquireInCallUiEnabled(boolean p0) {
        // native or abstract
    }

    public abstract void setImeReacquireSystemSurfacesEnabled(boolean p0) {
        // native or abstract
    }

    public abstract void setInsertionExperimentVariant(String p0) {
        // native or abstract
    }

    public abstract void setSurroundingTextNullFallbackEnabled(boolean p0) {
        // native or abstract
    }

    public abstract void setTickTimeNudgeReadOnly(boolean p0) {
        // native or abstract
    }

    public abstract void startShakeDetection() {
        // native or abstract
    }

    public abstract void stopShakeDetection() {
        // native or abstract
    }

    public abstract void unregisterCallback(IAccessibilityCallback p0) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.InsertTextResult
// ============================================================
package com.wispr.flowapp.ipc;

public final class InsertTextResult {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    private final String failureReason;
    private final boolean succeeded;

    static <clinit>() {
        new InsertTextResult$Creator();
        CREATOR = new InsertTextResult$Creator(..);
        return;
    }

    public InsertTextResult(boolean p0, String p1) {
        new Object();
        succeeded = p0;
        failureReason = p1;
        return;
    }

    public InsertTextResult(boolean p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new InsertTextResult(p0, 0);
        return;
    }

    public static InsertTextResult copy$default(InsertTextResult p0, boolean p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(succeeded, failureReason);
        return InsertTextResult.copy(..);
    }

    public final boolean component1() {
        return succeeded;
    }

    public final String component2() {
        return failureReason;
    }

    public final InsertTextResult copy(boolean p0, String p1) {
        new InsertTextResult(p0, p1);
        return new InsertTextResult(..);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(succeeded, succeeded)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(failureReason, failureReason);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        return 1;
    }

    public final String getFailureReason() {
        return failureReason;
    }

    public final boolean getSucceeded() {
        return succeeded;
    }

    public int hashCode() {
        Boolean.hashCode(succeeded);
        if (if-nez(failureReason)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InsertTextResult(succeeded=");
        new StringBuilder(..).append(succeeded);
        new StringBuilder(..).append(", failureReason=");
        new StringBuilder(..).append(failureReason);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(succeeded);
        p0.writeString(failureReason);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.InsertionFlagPusher
// ============================================================
package com.wispr.flowapp.ipc;

public final class InsertionFlagPusher {
    public static final int $stable;
    public static final InsertionFlagPusher INSTANCE;

    static <clinit>() {
        new InsertionFlagPusher();
        INSTANCE = new InsertionFlagPusher(..);
        return;
    }

    private InsertionFlagPusher() {
        new Object();
        return;
    }

    public final void push(AccessibilityServiceBridge p0, InsertionFlagSnapshot p1) {
        p0.getClass();
        p1.getClass();
        p1.getContextAwarenessEnabled();
        p0.setContextAwarenessEnabled(InsertionFlagSnapshot.getContextAwarenessEnabled(..));
        b.a(InsertionFlagSnapshot.getContextAwarenessEnabled(..));
      L_16:
        p1.getAxInsertionVerificationEnabled();
        p0.setAxInsertionVerificationEnabled(InsertionFlagSnapshot.getAxInsertionVerificationEnabled(..));
        b.a(InsertionFlagSnapshot.getAxInsertionVerificationEnabled(..));
      L_24:
        p1.getSurroundingTextNullFallbackEnabled();
        p0.setSurroundingTextNullFallbackEnabled(InsertionFlagSnapshot.getSurroundingTextNullFallbackEnabled(..));
        b.a(InsertionFlagSnapshot.getSurroundingTextNullFallbackEnabled(..));
      L_32:
        p1.getGenericActionSetTextFallbackEnabled();
        p0.setGenericActionSetTextFallbackEnabled(InsertionFlagSnapshot.getGenericActionSetTextFallbackEnabled(..));
        b.a(InsertionFlagSnapshot.getGenericActionSetTextFallbackEnabled(..));
      L_40:
        p1.getInsertionExperimentVariant();
        p0.setInsertionExperimentVariant(InsertionFlagSnapshot.getInsertionExperimentVariant(..));
        b.a(InsertionFlagSnapshot.getInsertionExperimentVariant(..));
      L_4e:
        p1.getImeReacquireSystemSurfacesEnabled();
        p0.setImeReacquireSystemSurfacesEnabled(InsertionFlagSnapshot.getImeReacquireSystemSurfacesEnabled(..));
        b.a(InsertionFlagSnapshot.getImeReacquireSystemSurfacesEnabled(..));
      L_5c:
        p1.getImeReacquireInCallUiEnabled();
        p0.setImeReacquireInCallUiEnabled(InsertionFlagSnapshot.getImeReacquireInCallUiEnabled(..));
        b.a(InsertionFlagSnapshot.getImeReacquireInCallUiEnabled(..));
      L_6a:
        p1.getTickTimeNudgeReadOnly();
        p0.setTickTimeNudgeReadOnly(InsertionFlagSnapshot.getTickTimeNudgeReadOnly(..));
        b.a(InsertionFlagSnapshot.getTickTimeNudgeReadOnly(..));
      L_78:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.InsertionFlagSnapshot
// ============================================================
package com.wispr.flowapp.ipc;

public final class InsertionFlagSnapshot {
    public static final int $stable;
    private final boolean axInsertionVerificationEnabled;
    private final boolean contextAwarenessEnabled;
    private final boolean genericActionSetTextFallbackEnabled;
    private final boolean imeReacquireInCallUiEnabled;
    private final boolean imeReacquireSystemSurfacesEnabled;
    private final String insertionExperimentVariant;
    private final boolean surroundingTextNullFallbackEnabled;
    private final boolean tickTimeNudgeReadOnly;

    public InsertionFlagSnapshot(boolean p0, boolean p1, boolean p2, boolean p3, String p4, boolean p5, boolean p6, boolean p7) {
        p4.getClass();
        new Object();
        contextAwarenessEnabled = p0;
        axInsertionVerificationEnabled = p1;
        surroundingTextNullFallbackEnabled = p2;
        genericActionSetTextFallbackEnabled = p3;
        insertionExperimentVariant = p4;
        imeReacquireSystemSurfacesEnabled = p5;
        imeReacquireInCallUiEnabled = p6;
        tickTimeNudgeReadOnly = p7;
        return;
    }

    public static InsertionFlagSnapshot copy$default(InsertionFlagSnapshot p0, boolean p1, boolean p2, boolean p3, boolean p4, String p5, boolean p6, boolean p7, boolean p8, int p9, Object p10) {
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
        p0.copy(contextAwarenessEnabled, axInsertionVerificationEnabled, surroundingTextNullFallbackEnabled, genericActionSetTextFallbackEnabled, insertionExperimentVariant, imeReacquireSystemSurfacesEnabled, imeReacquireInCallUiEnabled, tickTimeNudgeReadOnly);
        return InsertionFlagSnapshot.copy(..);
    }

    public final boolean component1() {
        return contextAwarenessEnabled;
    }

    public final boolean component2() {
        return axInsertionVerificationEnabled;
    }

    public final boolean component3() {
        return surroundingTextNullFallbackEnabled;
    }

    public final boolean component4() {
        return genericActionSetTextFallbackEnabled;
    }

    public final String component5() {
        return insertionExperimentVariant;
    }

    public final boolean component6() {
        return imeReacquireSystemSurfacesEnabled;
    }

    public final boolean component7() {
        return imeReacquireInCallUiEnabled;
    }

    public final boolean component8() {
        return tickTimeNudgeReadOnly;
    }

    public final InsertionFlagSnapshot copy(boolean p0, boolean p1, boolean p2, boolean p3, String p4, boolean p5, boolean p6, boolean p7) {
        p4.getClass();
        new InsertionFlagSnapshot(p0, p1, p2, p3, p4, p5, p6, p7);
        return new InsertionFlagSnapshot(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(contextAwarenessEnabled, contextAwarenessEnabled)) goto L_13;
        return 0;
      L_13:
        if (if-eq(axInsertionVerificationEnabled, axInsertionVerificationEnabled)) goto L_1a;
        return 0;
      L_1a:
        if (if-eq(surroundingTextNullFallbackEnabled, surroundingTextNullFallbackEnabled)) goto L_21;
        return 0;
      L_21:
        if (if-eq(genericActionSetTextFallbackEnabled, genericActionSetTextFallbackEnabled)) goto L_28;
        return 0;
      L_28:
        Intrinsics.c(insertionExperimentVariant, insertionExperimentVariant);
        if (if-nez(Intrinsics.c(..))) goto L_33;
        return 0;
      L_33:
        if (if-eq(imeReacquireSystemSurfacesEnabled, imeReacquireSystemSurfacesEnabled)) goto L_3a;
        return 0;
      L_3a:
        if (if-eq(imeReacquireInCallUiEnabled, imeReacquireInCallUiEnabled)) goto L_41;
        return 0;
      L_41:
        if (if-eq(tickTimeNudgeReadOnly, tickTimeNudgeReadOnly)) goto L_48;
        return 0;
      L_48:
        return 1;
    }

    public final boolean getAxInsertionVerificationEnabled() {
        return axInsertionVerificationEnabled;
    }

    public final boolean getContextAwarenessEnabled() {
        return contextAwarenessEnabled;
    }

    public final boolean getGenericActionSetTextFallbackEnabled() {
        return genericActionSetTextFallbackEnabled;
    }

    public final boolean getImeReacquireInCallUiEnabled() {
        return imeReacquireInCallUiEnabled;
    }

    public final boolean getImeReacquireSystemSurfacesEnabled() {
        return imeReacquireSystemSurfacesEnabled;
    }

    public final String getInsertionExperimentVariant() {
        return insertionExperimentVariant;
    }

    public final boolean getSurroundingTextNullFallbackEnabled() {
        return surroundingTextNullFallbackEnabled;
    }

    public final boolean getTickTimeNudgeReadOnly() {
        return tickTimeNudgeReadOnly;
    }

    public int hashCode() {
        Boolean.hashCode(contextAwarenessEnabled);
        xp5.e(Boolean.hashCode(..), 31, axInsertionVerificationEnabled);
        xp5.e(xp5.e(..), 31, surroundingTextNullFallbackEnabled);
        xp5.e(xp5.e(..), 31, genericActionSetTextFallbackEnabled);
        xp5.f(xp5.e(..), insertionExperimentVariant, 31);
        xp5.e(xp5.f(..), 31, imeReacquireSystemSurfacesEnabled);
        xp5.e(xp5.e(..), 31, imeReacquireInCallUiEnabled);
        Boolean.hashCode(tickTimeNudgeReadOnly);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InsertionFlagSnapshot(contextAwarenessEnabled=");
        new StringBuilder(..).append(contextAwarenessEnabled);
        new StringBuilder(..).append(", axInsertionVerificationEnabled=");
        new StringBuilder(..).append(axInsertionVerificationEnabled);
        new StringBuilder(..).append(", surroundingTextNullFallbackEnabled=");
        db0.B(new StringBuilder(..), surroundingTextNullFallbackEnabled, ", genericActionSetTextFallbackEnabled=", genericActionSetTextFallbackEnabled, ", insertionExperimentVariant=");
        xp5.y(new StringBuilder(..), insertionExperimentVariant, ", imeReacquireSystemSurfacesEnabled=", imeReacquireSystemSurfacesEnabled, ", imeReacquireInCallUiEnabled=");
        new StringBuilder(..).append(imeReacquireInCallUiEnabled);
        new StringBuilder(..).append(", tickTimeNudgeReadOnly=");
        new StringBuilder(..).append(tickTimeNudgeReadOnly);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IpcLatencyTracker
// ============================================================
package com.wispr.flowapp.ipc;

final class IpcLatencyTracker {
    public static final IpcLatencyTracker$Companion Companion = null;
    private static final int LATENCY_RESERVOIR_SIZE = 256;
    private final ConcurrentHashMap perMethod;

    static <clinit>() {
        new IpcLatencyTracker$Companion(0);
        Companion = new IpcLatencyTracker$Companion(..);
        return;
    }

    public IpcLatencyTracker() {
        new Object();
        new ConcurrentHashMap();
        perMethod = new ConcurrentHashMap(..);
        return;
    }

    public static IpcLatencyTracker$MethodState a(String p0) {
        IpcLatencyTracker.record$lambda$0(p0);
        return IpcLatencyTracker.record$lambda$0(..);
    }

    public static IpcLatencyTracker$MethodState b(a p0, Object p1) {
        IpcLatencyTracker.record$lambda$1(p0, p1);
        return IpcLatencyTracker.record$lambda$1(..);
    }

    private static final IpcLatencyTracker$MethodState record$lambda$0(String p0) {
        p0.getClass();
        new IpcLatencyTracker$MethodState();
        return new IpcLatencyTracker$MethodState(..);
    }

    private static final IpcLatencyTracker$MethodState record$lambda$1(Function1 p0, Object p1) {
        p0.invoke(p1);
        return Function1.invoke(..);
    }

    public final void record(String p0, long p1) {
        p0.getClass();
        if (if-gez(0L)) goto L_a;
        return;
      L_a:
        new Object();
        new Object();
        a = new Object(..);
        VarHandle.storeStoreFence();
        perMethod.computeIfAbsent(p0, new Object(..));
        Object.getClass();
        IpcLatencyTracker$MethodState.record(p1, v5);
        return;
    }

    public final Map snapshotAndReset() {
        perMethod.isEmpty();
        if (if-eqz(ConcurrentHashMap.isEmpty(..))) goto L_d;
        c.c();
        return c.c(..);
      L_d:
        perMethod.size();
        new LinkedHashMap(ConcurrentHashMap.size(..));
        perMethod.entrySet();
        Map.entrySet(..).iterator();
      L_22:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_44;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).snapshotAndReset();
        if (if-eqz(IpcLatencyTracker$MethodState.snapshotAndReset(..))) goto L_22;
        new LinkedHashMap(..).put(Map$Entry.getKey(..), IpcLatencyTracker$MethodState.snapshotAndReset(..));
      L_44:
        return new LinkedHashMap(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.NearestTextResult
// ============================================================
package com.wispr.flowapp.ipc;

public final class NearestTextResult {
    public static final int $stable;
    public static final Parcelable$Creator CREATOR;
    public static final NearestTextResult$Companion Companion;
    private static final NearestTextResult NULL;
    private final int charCount;
    private final long elapsedMs;
    private final boolean isNull;
    private final String nearestTexts;

    static <clinit>() {
        new NearestTextResult$Companion(0);
        Companion = new NearestTextResult$Companion(..);
        new NearestTextResult$Creator();
        CREATOR = new NearestTextResult$Creator(..);
        new NearestTextResult("", 0L, v4, 0, 1);
        NULL = new NearestTextResult(..);
        return;
    }

    public NearestTextResult(String p0, long p1, int p2, boolean p3) {
        p0.getClass();
        new Object();
        nearestTexts = p0;
        elapsedMs = p1;
        charCount = p2;
        isNull = p3;
        return;
    }

    public NearestTextResult(String p0, long p1, int p2, boolean p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new NearestTextResult(p0, p1, v3, p2, 0);
        return;
    }

    public static final NearestTextResult access$getNULL$cp() {
        return NearestTextResult.NULL;
    }

    public static NearestTextResult copy$default(NearestTextResult p0, String p1, long p2, int p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(nearestTexts, elapsedMs, isNull, charCount, isNull);
        return NearestTextResult.copy(..);
    }

    public final String component1() {
        return nearestTexts;
    }

    public final long component2() {
        return elapsedMs;
    }

    public final int component3() {
        return charCount;
    }

    public final boolean component4() {
        return isNull;
    }

    public final NearestTextResult copy(String p0, long p1, int p2, boolean p3) {
        p0.getClass();
        new NearestTextResult(p0, p1, v3, p2, p3);
        return new NearestTextResult(..);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(nearestTexts, nearestTexts);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        if (if-eq(charCount, charCount)) goto L_27;
        return 0;
      L_27:
        if (if-eq(isNull, isNull)) goto L_2e;
        return 0;
      L_2e:
        return 1;
    }

    public final int getCharCount() {
        return charCount;
    }

    public final long getElapsedMs() {
        return elapsedMs;
    }

    public final String getNearestTexts() {
        return nearestTexts;
    }

    public int hashCode() {
        nearestTexts.hashCode();
        sx2.b(String.hashCode(..), 31, elapsedMs, v3);
        sx2.a(charCount, sx2.b(..), 31);
        Boolean.hashCode(isNull);
        return Boolean.hashCode(..);
    }

    public final boolean isNull() {
        return isNull;
    }

    public String toString() {
        new StringBuilder("NearestTextResult(nearestTexts=");
        new StringBuilder(..).append(nearestTexts);
        new StringBuilder(..).append(", elapsedMs=");
        new StringBuilder(..).append(elapsedMs, v2);
        new StringBuilder(..).append(", charCount=");
        new StringBuilder(..).append(charCount);
        new StringBuilder(..).append(", isNull=");
        new StringBuilder(..).append(isNull);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public final void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(nearestTexts);
        p0.writeLong(elapsedMs, v1);
        p0.writeInt(charCount);
        p0.writeInt(isNull);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.PasteTextOutcomeWire
// ============================================================
package com.wispr.flowapp.ipc;

public final class PasteTextOutcomeWire {
    public static final int $stable = 0;
    private static final String COMMIT_TEXT_OUTCOME_MISSING = "UNKNOWN";
    private static final Set DEGRADED_SUCCESS_KINDS = null;
    private static final Set FALLBACK_SUCCESS_OUTCOMES = null;
    public static final PasteTextOutcomeWire INSTANCE = null;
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
    private static final Set KNOWN_COMMIT_OUTCOMES = null;
    private static final String SUCCESS_KIND_FALLBACK = "fallback";
    private static final String SUCCESS_KIND_NOT_SUCCESS = "not_success";
    private static final String SUCCESS_KIND_TRUSTED = "trusted";
    private static final String SUCCESS_KIND_UNRECOGNIZED = "unrecognized";
    private static final String SUCCESS_KIND_VERIFIED = "verified";
    private static final String TRANSCRIPTION_ID_MISSING = "not_found";
    private static final Set TRUSTED_SUCCESS_OUTCOMES = null;
    private static final String VERIFIED_SUCCESS_OUTCOME = "SUCCESS_TEXT_FOUND";
    private static final Set knownUnwiredFields;

    static <clinit>() {
        new PasteTextOutcomeWire();
        INSTANCE = new PasteTextOutcomeWire(..);
        InputAccessibilityService$CommitTextAttemptOutcome.getEntries();
        new HashSet();
        Iterable.iterator();
      L_14:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        Iterable.iterator(..).next();
        Iterator.next(..).name();
        new HashSet(..).add(Enum.name(..));
      L_28:
        KNOWN_COMMIT_OUTCOMES = new HashSet(..);
        yp.P(HashSet.add(..));
        FALLBACK_SUCCESS_OUTCOMES = yp.P(..);
        mj5.b("SUCCESS_NULL_SURROUNDING_TRUSTED_COMMIT");
        TRUSTED_SUCCESS_OUTCOMES = mj5.b(..);
        yp.P(v0);
        DEGRADED_SUCCESS_KINDS = yp.P(..);
        knownUnwiredFields = EmptySet.d;
        return;
    }

    private PasteTextOutcomeWire() {
        new Object();
        return;
    }

    private final List splitWireList(String p0) {
        p0.length();
        if (if-nez(String.length(..))) goto L_9;
        return EmptyList.d;
      L_9:
        StringsKt.V(p0, v2, 0, 6);
        new ArrayList();
        StringsKt.V(..).iterator();
      L_1e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_35;
        Iterable.iterator(..).next();
        Iterator.next(..).length();
        if (if-lez(String.length(..))) goto L_1e;
        new ArrayList(..).add(Iterator.next(..));
      L_35:
        return new ArrayList(..);
    }

    public final Set getKnownUnwiredFields() {
        return PasteTextOutcomeWire.knownUnwiredFields;
    }

    public final String matchedDetectedLanguage(Pair p0, String p1) {
        if (if-eqz(p0)) goto L_15;
        if (if-eqz(p1)) goto L_e;
        Intrinsics.c(d, p1);
        if (if-eqz(Intrinsics.c(..))) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_15;
      L_15:
        return e;
    }

    public final Map parseToProperties(JSONObject p0) {
        p0.getClass();
        new LinkedHashMap();
        p0.optString("commit_text_outcome");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_19;
      L_19:
      L_1a:
        if (if-nez(0)) goto L_1e;
      L_1e:
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), "UNKNOWN");
        PasteTextOutcomeWire.successKindOf("UNKNOWN");
        AnalyticsEvent$Property.SUCCESS_KIND.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), PasteTextOutcomeWire.successKindOf(..));
        AnalyticsEvent$Property.getKey();
        Set.contains(PasteTextOutcomeWire.successKindOf(..));
        Boolean.valueOf(Set.contains(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
        AnalyticsEvent$Property.getKey();
        p0.optString("commit_text_outcome_per_attempt");
        JSONObject.optString(..).getClass();
        PasteTextOutcomeWire.splitWireList(JSONObject.optString(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), PasteTextOutcomeWire.splitWireList(..));
        AnalyticsEvent$Property.getKey();
        p0.optString("transcription_id");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_7b;
        JSONObject.optString(..).equals("null");
        if (if-nez(Object.equals(..))) goto L_7b;
      L_7b:
      L_7c:
        if (if-nez(0)) goto L_80;
      L_80:
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), "not_found");
        AnalyticsEvent$Property.getKey();
        p0.optLong("paste_text_at", 0L, v6);
        Long.valueOf(JSONObject.optLong(..), Object.equals(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
        AnalyticsEvent$Property.getKey();
        p0.optInt("text_length", 0);
        Integer.valueOf(JSONObject.optInt(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
        p0.optString("commit_text_outcome_ax");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_c2;
        JSONObject.optString(..).equals("null");
        if (if-nez(Object.equals(..))) goto L_c2;
      L_c2:
      L_c3:
        if (if-eqz(0)) goto L_ce;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_ce:
        p0.optString("surrounding_text_probe_source");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_e4;
        JSONObject.optString(..).equals("null");
        if (if-nez(Object.equals(..))) goto L_e4;
      L_e4:
      L_e5:
        if (if-eqz(0)) goto L_f0;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_f0:
        p0.has("editor_info_input_type");
        if (if-eqz(JSONObject.has(..))) goto L_109;
        AnalyticsEvent$Property.getKey();
        p0.optInt("editor_info_input_type");
        Integer.valueOf(JSONObject.optInt(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
      L_109:
        p0.optString("get_surrounding_text_call_durations_ms");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_119;
      L_119:
      L_11a:
        if (if-eqz(0)) goto L_14a;
        AnalyticsEvent$Property.getKey();
        PasteTextOutcomeWire.INSTANCE.splitWireList(0);
        new ArrayList();
        Iterable.iterator();
      L_131:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_147;
        Iterable.iterator(..).next();
        StringsKt.g0(Iterator.next(..));
        if (if-eqz(StringsKt.g0(..))) goto L_131;
        new ArrayList(..).add(StringsKt.g0(..));
      L_147:
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), new ArrayList(..));
      L_14a:
        p0.has("keyboard_is_visible");
        if (if-eqz(JSONObject.has(..))) goto L_163;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("keyboard_is_visible");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_163:
        p0.optString("focused_class_name");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_173;
      L_173:
      L_174:
        if (if-eqz(0)) goto L_17f;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_17f:
        AnalyticsEvent$Property.getKey();
        p0.optString("insertion_arm");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_195;
      L_195:
      L_196:
        if (if-nez(0)) goto L_19e;
        InsertionArm.LEGACY.getWire();
      L_19e:
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), InsertionArm.getWire(..));
        p0.optString("verify_source");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_1b1;
      L_1b1:
      L_1b2:
        if (if-eqz(0)) goto L_1bd;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_1bd:
        p0.optString("insertion_steps");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_1cd;
      L_1cd:
      L_1ce:
        if (if-eqz(0)) goto L_1df;
        AnalyticsEvent$Property.getKey();
        PasteTextOutcomeWire.INSTANCE.splitWireList(0);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), PasteTextOutcomeWire.splitWireList(..));
      L_1df:
        p0.optString("insertion_session_state");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_1ef;
      L_1ef:
      L_1f0:
        if (if-eqz(0)) goto L_1fb;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_1fb:
        p0.has("insertion_reply_context");
        if (if-eqz(JSONObject.has(..))) goto L_214;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("insertion_reply_context");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_214:
        p0.has("insertion_arm_cache_cold");
        if (if-eqz(JSONObject.has(..))) goto L_22d;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("insertion_arm_cache_cold");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_22d:
        p0.has("insertion_mutex_wait_ms");
        if (if-eqz(JSONObject.has(..))) goto L_246;
        AnalyticsEvent$Property.getKey();
        p0.optLong("insertion_mutex_wait_ms");
        Long.valueOf(JSONObject.optLong(..), 0L);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
      L_246:
        p0.has("insertion_gate_wait_ms");
        if (if-eqz(JSONObject.has(..))) goto L_25f;
        AnalyticsEvent$Property.getKey();
        p0.optLong("insertion_gate_wait_ms");
        Long.valueOf(JSONObject.optLong(..), 0L);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
      L_25f:
        p0.has("insertion_signal_wait_ms");
        if (if-eqz(JSONObject.has(..))) goto L_278;
        AnalyticsEvent$Property.getKey();
        p0.optLong("insertion_signal_wait_ms");
        Long.valueOf(JSONObject.optLong(..), 0L);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
      L_278:
        p0.has("insertion_surrounding_read_ms");
        if (if-eqz(JSONObject.has(..))) goto L_291;
        AnalyticsEvent$Property.getKey();
        p0.optLong("insertion_surrounding_read_ms");
        Long.valueOf(JSONObject.optLong(..), 0L);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
      L_291:
        p0.has("insertion_total_ms");
        if (if-eqz(JSONObject.has(..))) goto L_2aa;
        AnalyticsEvent$Property.getKey();
        p0.optLong("insertion_total_ms");
        Long.valueOf(JSONObject.optLong(..), 0L);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
      L_2aa:
        p0.has("insertion_keepalive_probe_age_ms");
        if (if-eqz(JSONObject.has(..))) goto L_2c3;
        AnalyticsEvent$Property.getKey();
        p0.optLong("insertion_keepalive_probe_age_ms");
        Long.valueOf(JSONObject.optLong(..), 0L);
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Long.valueOf(..));
      L_2c3:
        p0.has("insertion_keepalive_ticks_ok");
        if (if-eqz(JSONObject.has(..))) goto L_2dc;
        AnalyticsEvent$Property.getKey();
        p0.optInt("insertion_keepalive_ticks_ok");
        Integer.valueOf(JSONObject.optInt(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
      L_2dc:
        p0.has("insertion_keepalive_ticks");
        if (if-eqz(JSONObject.has(..))) goto L_2f1;
        AnalyticsEvent$Property.getKey();
        p0.optString("insertion_keepalive_ticks");
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), JSONObject.optString(..));
      L_2f1:
        p0.has("insertion_keepalive_armed");
        if (if-eqz(JSONObject.has(..))) goto L_30a;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("insertion_keepalive_armed");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_30a:
        p0.has("insertion_keepalive_nudges");
        if (if-eqz(JSONObject.has(..))) goto L_323;
        AnalyticsEvent$Property.getKey();
        p0.optInt("insertion_keepalive_nudges");
        Integer.valueOf(JSONObject.optInt(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
      L_323:
        p0.has("insertion_keepalive_nudge_recovered");
        if (if-eqz(JSONObject.has(..))) goto L_33c;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("insertion_keepalive_nudge_recovered");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_33c:
        p0.optString("node_write_decision");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_34c;
      L_34c:
      L_34d:
        if (if-eqz(0)) goto L_358;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_358:
        p0.optString("node_phantom_evidence");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_368;
      L_368:
      L_369:
        if (if-eqz(0)) goto L_374;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_374:
        p0.optString("node_caret_class");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_384;
      L_384:
      L_385:
        if (if-eqz(0)) goto L_390;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_390:
        p0.has("node_spliced_prefix_len");
        if (if-eqz(JSONObject.has(..))) goto L_3a9;
        AnalyticsEvent$Property.getKey();
        p0.optInt("node_spliced_prefix_len");
        Integer.valueOf(JSONObject.optInt(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Integer.valueOf(..));
      L_3a9:
        p0.has("node_bytes_stable");
        if (if-eqz(JSONObject.has(..))) goto L_3c2;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("node_bytes_stable");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_3c2:
        p0.has("node_caret_end_at_risk");
        if (if-eqz(JSONObject.has(..))) goto L_3db;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("node_caret_end_at_risk");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_3db:
        p0.has("transcript_hint_overlap");
        if (if-eqz(JSONObject.has(..))) goto L_3f4;
        AnalyticsEvent$Property.getKey();
        p0.optBoolean("transcript_hint_overlap");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), Boolean.valueOf(..));
      L_3f4:
        p0.optString("node_fix_mode");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_404;
      L_404:
      L_405:
        if (if-eqz(0)) goto L_410;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_410:
        p0.optString("node_reacquire_outcome");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_420;
      L_420:
      L_421:
        if (if-eqz(0)) goto L_42c;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_42c:
        p0.optString("node_verify_rescue");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_43c;
      L_43c:
      L_43d:
        if (if-eqz(0)) goto L_448;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_448:
        p0.optString("node_refusal_evidence");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_458;
      L_458:
      L_459:
        if (if-eqz(0)) goto L_464;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_464:
        p0.optString("precommit_probe");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_474;
      L_474:
      L_475:
        if (if-eqz(0)) goto L_480;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_480:
        p0.optString("verify_miss_source");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_490;
      L_490:
      L_491:
        if (if-eqz(0)) goto L_49c;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), 0);
      L_49c:
        p0.optString("node_placeholder_source");
        JSONObject.optString(..).getClass();
        JSONObject.optString(..).length();
        if (if-lez(CharSequence.length(..))) goto L_4ac;
      L_4ac:
        if (if-eqz(JSONObject.optString(..))) goto L_4b7;
        AnalyticsEvent$Property.getKey();
        new LinkedHashMap(..).put(AnalyticsEvent$Property.getKey(..), JSONObject.optString(..));
      L_4b7:
        return new LinkedHashMap(..);
    }

    public final Map payloadOf(InputAccessibilityService$PasteTextOutcomeData p0, int p1) {
        p0.getClass();
        new MapBuilder();
        p0.getCommitTextOutcome();
        new MapBuilder(..).put("commit_text_outcome", InputAccessibilityService$PasteTextOutcomeData.getCommitTextOutcome(..));
        p0.getPasteTextAt();
        Long.valueOf(InputAccessibilityService$PasteTextOutcomeData.getPasteTextAt(..), InputAccessibilityService$PasteTextOutcomeData.getCommitTextOutcome(..));
        new MapBuilder(..).put("paste_text_at", Long.valueOf(..));
        p0.getTranscriptionId();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getTranscriptionId(..))) goto L_29;
        new MapBuilder(..).put("transcription_id", InputAccessibilityService$PasteTextOutcomeData.getTranscriptionId(..));
      L_29:
        p0.getCommitTextOutcomePerAttempt();
        CollectionsKt.S(InputAccessibilityService$PasteTextOutcomeData.getCommitTextOutcomePerAttempt(..), ",", 0, 0, 0, 62);
        new MapBuilder(..).put("commit_text_outcome_per_attempt", CollectionsKt.S(..));
        p0.getCommitTextOutcomeAx();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getCommitTextOutcomeAx(..))) goto L_48;
        new MapBuilder(..).put("commit_text_outcome_ax", InputAccessibilityService$PasteTextOutcomeData.getCommitTextOutcomeAx(..));
      L_48:
        p0.getSurroundingTextProbeSource();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getSurroundingTextProbeSource(..))) goto L_53;
        new MapBuilder(..).put("surrounding_text_probe_source", InputAccessibilityService$PasteTextOutcomeData.getSurroundingTextProbeSource(..));
      L_53:
        Integer.valueOf(p1);
        new MapBuilder(..).put("text_length", Integer.valueOf(..));
        p0.getEditorInfoInputType();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getEditorInfoInputType(..))) goto L_6f;
        Number.intValue();
        Integer.valueOf(Number.intValue(..));
        new MapBuilder(..).put("editor_info_input_type", Integer.valueOf(..));
      L_6f:
        p0.getGetSurroundingTextCallDurations();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_8d;
        p0.getGetSurroundingTextCallDurations();
        CollectionsKt.S(InputAccessibilityService$PasteTextOutcomeData.getGetSurroundingTextCallDurations(..), ",", 0, 0, 0, 62);
        new MapBuilder(..).put("get_surrounding_text_call_durations_ms", CollectionsKt.S(..));
      L_8d:
        p0.getKeyboardIsVisible();
        Boolean.valueOf(InputAccessibilityService$PasteTextOutcomeData.getKeyboardIsVisible(..));
        new MapBuilder(..).put("keyboard_is_visible", Boolean.valueOf(..));
        p0.getFocusedNodeInfo();
        PastedTextFocusNodeInfo.toAnalyticsString();
        new MapBuilder(..).put("focused_class_name", PastedTextFocusNodeInfo.toAnalyticsString(..));
        p0.getInsertionArm();
        new MapBuilder(..).put("insertion_arm", InputAccessibilityService$PasteTextOutcomeData.getInsertionArm(..));
        p0.getVerifySource();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getVerifySource(..))) goto L_bb;
        new MapBuilder(..).put("verify_source", InputAccessibilityService$PasteTextOutcomeData.getVerifySource(..));
      L_bb:
        p0.getInsertionSteps();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_d9;
        p0.getInsertionSteps();
        CollectionsKt.S(InputAccessibilityService$PasteTextOutcomeData.getInsertionSteps(..), ",", 0, 0, 0, 62);
        new MapBuilder(..).put("insertion_steps", CollectionsKt.S(..));
      L_d9:
        p0.getSessionStateAtEntry();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getSessionStateAtEntry(..))) goto L_e4;
        new MapBuilder(..).put("insertion_session_state", InputAccessibilityService$PasteTextOutcomeData.getSessionStateAtEntry(..));
      L_e4:
        p0.getNotificationReplyContext();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNotificationReplyContext(..))) goto L_ef;
        new MapBuilder(..).put("insertion_reply_context", InputAccessibilityService$PasteTextOutcomeData.getNotificationReplyContext(..));
      L_ef:
        p0.getArmCacheWasCold();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getArmCacheWasCold(..))) goto L_fa;
        new MapBuilder(..).put("insertion_arm_cache_cold", InputAccessibilityService$PasteTextOutcomeData.getArmCacheWasCold(..));
      L_fa:
        p0.getMutexWaitMs();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getMutexWaitMs(..))) goto L_10d;
        Number.longValue();
        Long.valueOf(Number.longValue(..), ",");
        new MapBuilder(..).put("insertion_mutex_wait_ms", Long.valueOf(..));
      L_10d:
        p0.getGateWaitMs();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getGateWaitMs(..))) goto L_120;
        Number.longValue();
        Long.valueOf(Number.longValue(..), ",");
        new MapBuilder(..).put("insertion_gate_wait_ms", Long.valueOf(..));
      L_120:
        p0.getSignalWaitMs();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getSignalWaitMs(..))) goto L_133;
        Number.longValue();
        Long.valueOf(Number.longValue(..), ",");
        new MapBuilder(..).put("insertion_signal_wait_ms", Long.valueOf(..));
      L_133:
        p0.getSurroundingReadMs();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getSurroundingReadMs(..))) goto L_146;
        Number.longValue();
        Long.valueOf(Number.longValue(..), ",");
        new MapBuilder(..).put("insertion_surrounding_read_ms", Long.valueOf(..));
      L_146:
        p0.getTotalMs();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getTotalMs(..))) goto L_159;
        Number.longValue();
        Long.valueOf(Number.longValue(..), ",");
        new MapBuilder(..).put("insertion_total_ms", Long.valueOf(..));
      L_159:
        p0.getKeepaliveProbeAgeMs();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getKeepaliveProbeAgeMs(..))) goto L_16c;
        Number.longValue();
        Long.valueOf(Number.longValue(..), ",");
        new MapBuilder(..).put("insertion_keepalive_probe_age_ms", Long.valueOf(..));
      L_16c:
        p0.getKeepaliveTicksOk();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getKeepaliveTicksOk(..))) goto L_17f;
        Number.intValue();
        Integer.valueOf(Number.intValue(..));
        new MapBuilder(..).put("insertion_keepalive_ticks_ok", Integer.valueOf(..));
      L_17f:
        p0.getKeepaliveTicks();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getKeepaliveTicks(..))) goto L_18a;
        new MapBuilder(..).put("insertion_keepalive_ticks", InputAccessibilityService$PasteTextOutcomeData.getKeepaliveTicks(..));
      L_18a:
        p0.getKeepaliveArmedAtInsertion();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getKeepaliveArmedAtInsertion(..))) goto L_195;
        new MapBuilder(..).put("insertion_keepalive_armed", InputAccessibilityService$PasteTextOutcomeData.getKeepaliveArmedAtInsertion(..));
      L_195:
        p0.getKeepaliveNudges();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getKeepaliveNudges(..))) goto L_1a8;
        Number.intValue();
        Integer.valueOf(Number.intValue(..));
        new MapBuilder(..).put("insertion_keepalive_nudges", Integer.valueOf(..));
      L_1a8:
        p0.getKeepaliveNudgeRecovered();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getKeepaliveNudgeRecovered(..))) goto L_1b3;
        new MapBuilder(..).put("insertion_keepalive_nudge_recovered", InputAccessibilityService$PasteTextOutcomeData.getKeepaliveNudgeRecovered(..));
      L_1b3:
        p0.getNodeWriteDecision();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeWriteDecision(..))) goto L_1be;
        new MapBuilder(..).put("node_write_decision", InputAccessibilityService$PasteTextOutcomeData.getNodeWriteDecision(..));
      L_1be:
        p0.getNodePhantomEvidence();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodePhantomEvidence(..))) goto L_1c9;
        new MapBuilder(..).put("node_phantom_evidence", InputAccessibilityService$PasteTextOutcomeData.getNodePhantomEvidence(..));
      L_1c9:
        p0.getNodeCaretClass();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeCaretClass(..))) goto L_1d4;
        new MapBuilder(..).put("node_caret_class", InputAccessibilityService$PasteTextOutcomeData.getNodeCaretClass(..));
      L_1d4:
        p0.getNodeSplicedPrefixLen();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeSplicedPrefixLen(..))) goto L_1e7;
        Number.intValue();
        Integer.valueOf(Number.intValue(..));
        new MapBuilder(..).put("node_spliced_prefix_len", Integer.valueOf(..));
      L_1e7:
        p0.getNodeBytesStable();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeBytesStable(..))) goto L_1f2;
        new MapBuilder(..).put("node_bytes_stable", InputAccessibilityService$PasteTextOutcomeData.getNodeBytesStable(..));
      L_1f2:
        p0.getNodeCaretEndAtRisk();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeCaretEndAtRisk(..))) goto L_1fd;
        new MapBuilder(..).put("node_caret_end_at_risk", InputAccessibilityService$PasteTextOutcomeData.getNodeCaretEndAtRisk(..));
      L_1fd:
        p0.getTranscriptHintOverlap();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getTranscriptHintOverlap(..))) goto L_208;
        new MapBuilder(..).put("transcript_hint_overlap", InputAccessibilityService$PasteTextOutcomeData.getTranscriptHintOverlap(..));
      L_208:
        p0.getNodeFixMode();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeFixMode(..))) goto L_213;
        new MapBuilder(..).put("node_fix_mode", InputAccessibilityService$PasteTextOutcomeData.getNodeFixMode(..));
      L_213:
        p0.getNodeVerifyRescue();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeVerifyRescue(..))) goto L_21e;
        new MapBuilder(..).put("node_verify_rescue", InputAccessibilityService$PasteTextOutcomeData.getNodeVerifyRescue(..));
      L_21e:
        p0.getNodeReacquireOutcome();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeReacquireOutcome(..))) goto L_229;
        new MapBuilder(..).put("node_reacquire_outcome", InputAccessibilityService$PasteTextOutcomeData.getNodeReacquireOutcome(..));
      L_229:
        p0.getNodeRefusalEvidence();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodeRefusalEvidence(..))) goto L_234;
        new MapBuilder(..).put("node_refusal_evidence", InputAccessibilityService$PasteTextOutcomeData.getNodeRefusalEvidence(..));
      L_234:
        p0.getPrecommitProbe();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getPrecommitProbe(..))) goto L_23f;
        new MapBuilder(..).put("precommit_probe", InputAccessibilityService$PasteTextOutcomeData.getPrecommitProbe(..));
      L_23f:
        p0.getVerifyMissSource();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getVerifyMissSource(..))) goto L_24a;
        new MapBuilder(..).put("verify_miss_source", InputAccessibilityService$PasteTextOutcomeData.getVerifyMissSource(..));
      L_24a:
        p0.getNodePlaceholderSource();
        if (if-eqz(InputAccessibilityService$PasteTextOutcomeData.getNodePlaceholderSource(..))) goto L_255;
        new MapBuilder(..).put("node_placeholder_source", InputAccessibilityService$PasteTextOutcomeData.getNodePlaceholderSource(..));
      L_255:
        new MapBuilder(..).b();
        return MapBuilder.b(..);
    }

    public final String successKindOf(String p0) {
        p0.getClass();
        Intrinsics.c(p0, "SUCCESS_TEXT_FOUND");
        if (if-eqz(Intrinsics.c(..))) goto L_e;
        return "verified";
      L_e:
        Set.contains(p0);
        if (if-eqz(Set.contains(..))) goto L_19;
        return "fallback";
      L_19:
        Set.contains(p0);
        if (if-eqz(Set.contains(..))) goto L_24;
        return "trusted";
      L_24:
        Set.contains(p0);
        if (if-eqz(Set.contains(..))) goto L_2f;
        return "not_success";
      L_2f:
        return "unrecognized";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.PendingCallbackReport
// ============================================================
package com.wispr.flowapp.ipc;

public final class PendingCallbackReport {
    public static final int $stable = 8;
    private final Function0 canDeliver;
    private final Function1 deliver;
    private final AtomicReference pending;

    public PendingCallbackReport(Function0 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        canDeliver = p0;
        deliver = p1;
        new AtomicReference(0);
        pending = new AtomicReference(..);
        return;
    }

    public final void flush() {
        canDeliver.invoke();
        Function0.invoke(..).booleanValue();
        if (if-nez(Boolean.booleanValue(..))) goto L_f;
      L_f:
        pending.getAndSet(0);
        if (if-eqz(AtomicReference.getAndSet(..))) goto L_1d;
        deliver.invoke(AtomicReference.getAndSet(..));
      L_1d:
        return;
    }

    public final void offer(Object p0) {
        p0.getClass();
        pending.set(p0);
        PendingCallbackReport.flush();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AppClass_016 (orig: a)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.ipc.AppClass_016
package com.wispr.flowapp.ipc;

public final class AppClass_016 /* orig: a */ {
    public final Object invoke(Object p0) {
        IpcLatencyTracker.a(p0);
        return IpcLatencyTracker.a(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AppClass_017 (orig: b)
// ============================================================
// Original DEX symbol: com.wispr.flowapp.ipc.AppClass_017
package com.wispr.flowapp.ipc;

public final class AppClass_017 /* orig: b */ {
    public a a;

    public final Object apply(Object p0) {
        IpcLatencyTracker.b(a, p0);
        return IpcLatencyTracker.b(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAttachHold$1
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityAttachHold$1 extends FunctionReferenceImpl {
    public AccessibilityAttachHold$1(Object p0) {
        new FunctionReference(1, p0, AccessibilityAttachHold$Companion.class, "stubListener", "stubListener(Lkotlin/jvm/functions/Function0;)Lcom/wispr/flowapp/ipc/IAccessibilityAttachListener;", 0);
        return;
    }

    public final IAccessibilityAttachListener invoke(Function0 p0) {
        p0.getClass();
        receiver.stubListener(p0);
        return AccessibilityAttachHold$Companion.stubListener(..);
    }

    public Object invoke(Object p0) {
        AccessibilityAttachHold$1.invoke(p0);
        return AccessibilityAttachHold$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAttachHold$Callbacks
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class AccessibilityAttachHold$Callbacks {
    public abstract void onAttached() {
        // native or abstract
    }

    public abstract void onBindFailed(GhostAttachResult p0) {
        // native or abstract
    }

    public abstract void onHeld(boolean p0) {
        // native or abstract
    }

    public abstract void onLost() {
        // native or abstract
    }

    public abstract void onTimeout() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAttachHold$Companion
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityAttachHold$Companion {
    private AccessibilityAttachHold$Companion() {
        new Object();
        return;
    }

    public AccessibilityAttachHold$Companion(DefaultConstructorMarker p0) {
        new AccessibilityAttachHold$Companion();
        return;
    }

    public final IAccessibilityAttachListener stubListener(Function0 p0) {
        p0.getClass();
        new AccessibilityAttachHold$Companion$stubListener$1(p0);
        return new AccessibilityAttachHold$Companion$stubListener$1(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAttachHold$Companion$stubListener$1
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityAttachHold$Companion$stubListener$1 extends IAccessibilityAttachListener$Stub {
    final Function0 $onAttached;

    public AccessibilityAttachHold$Companion$stubListener$1(Function0 p0) {
        $onAttached = p0;
        new IAccessibilityAttachListener$Stub();
        return;
    }

    public void onAttached() {
        $onAttached.invoke();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityAttachHold$connection$1
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityAttachHold$connection$1 {
    final AccessibilityAttachHold this$0;

    public AccessibilityAttachHold$connection$1(AccessibilityAttachHold p0) {
        this$0 = p0;
        new Object();
        return;
    }

    private final void lost() {
        AccessibilityAttachHold.access$getHolding$p(this$0);
        if (if-nez(AccessibilityAttachHold.access$getHolding$p(..))) goto L_9;
        return;
      L_9:
        this$0.release();
        AccessibilityAttachHold.access$getCallbacks$p(this$0);
        AccessibilityAttachHold$Callbacks.onLost();
        return;
    }

    public void onBindingDied(ComponentName p0) {
        AccessibilityAttachHold$connection$1.lost();
        return;
    }

    public void onNullBinding(ComponentName p0) {
        AccessibilityAttachHold.access$getHolding$p(this$0);
        if (if-nez(AccessibilityAttachHold.access$getHolding$p(..))) goto L_9;
        return;
      L_9:
        this$0.release();
        AccessibilityAttachHold.access$getCallbacks$p(this$0);
        AccessibilityAttachHold$Callbacks.onBindFailed(GhostAttachResult.BIND_FALSE);
        return;
    }

    public void onServiceConnected(ComponentName p0, IBinder p1) {
        AccessibilityAttachHold.access$getHolding$p(this$0);
        if (if-nez(AccessibilityAttachHold.access$getHolding$p(..))) goto L_9;
        return;
      L_9:
        if (if-nez(p1)) goto L_1c;
        this$0.release();
        AccessibilityAttachHold.access$getCallbacks$p(this$0);
        AccessibilityAttachHold$Callbacks.onBindFailed(GhostAttachResult.BIND_FALSE);
        return;
      L_1c:
        IAccessibilityAttachBridge$Stub.asInterface(p1);
        AccessibilityAttachHold.access$setAttachStub$p(this$0, IAccessibilityAttachBridge$Stub.asInterface(..));
        AccessibilityAttachHold.access$getListener$p(this$0);
        IAccessibilityAttachBridge.setAttachListener(AccessibilityAttachHold.access$getListener$p(..));
        IAccessibilityAttachBridge.getPid();
        AccessibilityAttachHold.access$setPid$p(this$0, IAccessibilityAttachBridge.getPid(..));
        IAccessibilityAttachBridge.getAccessibilityService();
        if (if-eqz(IAccessibilityAttachBridge.getAccessibilityService(..))) goto L_4e;
        KotlinExtensionKt.tag(AccessibilityAttachHold.access$getCallbacks$p(..));
        Throwable.getMessage();
        db0.x("hold: attach stub read failed: ", Throwable.getMessage(..), KotlinExtensionKt.tag(..), IAccessibilityAttachBridge.getAccessibilityService(..));
      L_4e:
        AccessibilityAttachHold.access$getCallbacks$p(this$0);
        AccessibilityAttachHold$Callbacks.onHeld(1);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        AccessibilityAttachHold$connection$1.lost();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityCallbackDispatcher$Listener
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class AccessibilityCallbackDispatcher$Listener {
    public abstract void onAccessibilityServiceDestroyed(IBinder p0) {
        // native or abstract
    }

    public abstract void onAnalyticsEvent(String p0, String p1) {
        // native or abstract
    }

    public abstract void onFocusStateChanged(int p0, int p1, String p2, String p3, String p4, int p5, boolean p6) {
        // native or abstract
    }

    public abstract void onInsertionFailedCopyToClipboard(String p0) {
        // native or abstract
    }

    public abstract void onShakeTriggered() {
        // native or abstract
    }

    public abstract void onTypingDetected() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$Companion
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityServiceBridge$Companion {
    private AccessibilityServiceBridge$Companion() {
        new Object();
        return;
    }

    public AccessibilityServiceBridge$Companion(DefaultConstructorMarker p0) {
        new AccessibilityServiceBridge$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$ConnectionState
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class AccessibilityServiceBridge$ConnectionState {
}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$ConnectionState$Connected
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityServiceBridge$ConnectionState$Connected {
    public static final int $stable;
    public static final AccessibilityServiceBridge$ConnectionState$Connected INSTANCE;

    static <clinit>() {
        new AccessibilityServiceBridge$ConnectionState$Connected();
        INSTANCE = new AccessibilityServiceBridge$ConnectionState$Connected(..);
        return;
    }

    private AccessibilityServiceBridge$ConnectionState$Connected() {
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

    public int hashCode() {
        return -799635339;
    }

    public String toString() {
        return "Connected";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$ConnectionState$Disconnected
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityServiceBridge$ConnectionState$Disconnected {
    public static final int $stable;
    public static final AccessibilityServiceBridge$ConnectionState$Disconnected INSTANCE;

    static <clinit>() {
        new AccessibilityServiceBridge$ConnectionState$Disconnected();
        INSTANCE = new AccessibilityServiceBridge$ConnectionState$Disconnected(..);
        return;
    }

    private AccessibilityServiceBridge$ConnectionState$Disconnected() {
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

    public int hashCode() {
        return -1053159089;
    }

    public String toString() {
        return "Disconnected";
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$ConnectionState$Reconnecting
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityServiceBridge$ConnectionState$Reconnecting {
    public static final int $stable;
    private final int attempt;

    public AccessibilityServiceBridge$ConnectionState$Reconnecting(int p0) {
        new Object();
        attempt = p0;
        return;
    }

    public static AccessibilityServiceBridge$ConnectionState$Reconnecting copy$default(AccessibilityServiceBridge$ConnectionState$Reconnecting p0, int p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(attempt);
        return AccessibilityServiceBridge$ConnectionState$Reconnecting.copy(..);
    }

    public final int component1() {
        return attempt;
    }

    public final AccessibilityServiceBridge$ConnectionState$Reconnecting copy(int p0) {
        new AccessibilityServiceBridge$ConnectionState$Reconnecting(p0);
        return new AccessibilityServiceBridge$ConnectionState$Reconnecting(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(attempt, attempt)) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public final int getAttempt() {
        return attempt;
    }

    public int hashCode() {
        Integer.hashCode(attempt);
        return Integer.hashCode(..);
    }

    public String toString() {
        sx2.i(attempt, "Reconnecting(attempt=", ")");
        return sx2.i(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$ipcCall$2
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityServiceBridge$ipcCall$2 extends SuspendLambda {
    final Function1 $block;
    final Object $fallback;
    final String $latencyMethodName;
    final String $tag;
    int label;
    final AccessibilityServiceBridge this$0;

    public AccessibilityServiceBridge$ipcCall$2(AccessibilityServiceBridge p0, String p1, Object p2, String p3, Function1 p4, nv0 p5) {
        this$0 = p0;
        $tag = p1;
        $fallback = p2;
        $latencyMethodName = p3;
        $block = p4;
        new SuspendLambda(2, p5);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AccessibilityServiceBridge$ipcCall$2(this$0, $tag, $fallback, $latencyMethodName, $block, p1);
        return new AccessibilityServiceBridge$ipcCall$2(..);
    }

    public Object invoke(Object p0, Object p1) {
        AccessibilityServiceBridge$ipcCall$2.invoke(p0, p1);
        return AccessibilityServiceBridge$ipcCall$2.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AccessibilityServiceBridge$ipcCall$2.create(p0, p1);
        AccessibilityServiceBridge$ipcCall$2.invokeSuspend(Unit.a);
        return AccessibilityServiceBridge$ipcCall$2.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_6c;
        b.b(p0);
        AccessibilityServiceBridge.access$getAidlService$p(this$0);
        if (if-nez(AccessibilityServiceBridge.access$getAidlService$p(..))) goto L_23;
        xp5.l($tag, ": not connected");
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", xp5.l(..), 0, 4, 0);
        return $fallback;
      L_23:
        if (if-eqz($latencyMethodName)) goto L_2c;
        SystemClock.elapsedRealtime();
      L_2c:
      L_2e:
        $block.invoke(xp5.l(..));
        if (if-eqz($latencyMethodName)) goto L_4b;
        AccessibilityServiceBridge.access$getIpcLatencyTracker$p(this$0);
        SystemClock.elapsedRealtime();
        IpcLatencyTracker.record($latencyMethodName, SystemClock.elapsedRealtime(..), v6);
        return Function1.invoke(..);
      L_4b:
        return Function1.invoke(..);
      L_4c:
        Function1.invoke(..).getMessage();
        new StringBuilder();
        new StringBuilder(..).append($tag);
        new StringBuilder(..).append(" IPC failed: ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        FlowLoggerKt.loge("AccessibilityServiceBridge", StringBuilder.toString(..), Function1.invoke(..));
        return $fallback;
      L_6c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$reconnectNow$1
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityServiceBridge$reconnectNow$1 extends SuspendLambda {
    int label;
    final AccessibilityServiceBridge this$0;

    public AccessibilityServiceBridge$reconnectNow$1(AccessibilityServiceBridge p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AccessibilityServiceBridge$reconnectNow$1(this$0, p1);
        return new AccessibilityServiceBridge$reconnectNow$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AccessibilityServiceBridge$reconnectNow$1.invoke(p0, p1);
        return AccessibilityServiceBridge$reconnectNow$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AccessibilityServiceBridge$reconnectNow$1.create(p0, p1);
        AccessibilityServiceBridge$reconnectNow$1.invokeSuspend(Unit.a);
        return AccessibilityServiceBridge$reconnectNow$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_24;
        b.b(p0);
        AccessibilityServiceBridge.access$isReconnecting$p(this$0);
        AtomicBoolean.set(0);
        AccessibilityServiceBridge.access$isBound$p(this$0);
        AtomicBoolean.set(0);
        this$0.bind();
        return Unit.a;
      L_24:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$scheduleReconnect$1$1
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityServiceBridge$scheduleReconnect$1$1 extends SuspendLambda {
    long J$0;
    int label;
    final AccessibilityServiceBridge this$0;

    public AccessibilityServiceBridge$scheduleReconnect$1$1(AccessibilityServiceBridge p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AccessibilityServiceBridge$scheduleReconnect$1$1(this$0, p1);
        return new AccessibilityServiceBridge$scheduleReconnect$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AccessibilityServiceBridge$scheduleReconnect$1$1.invoke(p0, p1);
        return AccessibilityServiceBridge$scheduleReconnect$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AccessibilityServiceBridge$scheduleReconnect$1$1.create(p0, p1);
        AccessibilityServiceBridge$scheduleReconnect$1$1.invokeSuspend(Unit.a);
        return AccessibilityServiceBridge$scheduleReconnect$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
        AccessibilityServiceBridge.access$reconnectDelayMs(this$0);
        AccessibilityServiceBridge.access$getReconnectAttempt$p(this$0);
        new StringBuilder("Scheduling reconnect attempt ");
        new StringBuilder(..).append(AccessibilityServiceBridge.access$getReconnectAttempt$p(..));
        new StringBuilder(..).append(" in ");
        new StringBuilder(..).append(AccessibilityServiceBridge.access$reconnectDelayMs(..), v4);
        new StringBuilder(..).append("ms");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("AccessibilityServiceBridge", StringBuilder.toString(..));
        J$0 = AccessibilityServiceBridge.access$reconnectDelayMs(..);
        label = 1;
        DelayKt.b(AccessibilityServiceBridge.access$reconnectDelayMs(..), v4, 0);
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_4e;
        return CoroutineSingletons.d;
      L_4e:
        AccessibilityServiceBridge.access$getShortBackoffActive$p(this$0);
        if (if-eqz(AccessibilityServiceBridge.access$getShortBackoffActive$p(..))) goto L_59;
      L_59:
      L_5b:
        AccessibilityServiceBridge.access$getCurrentBackoffMs$p(this$0);
        if (if-lez(2L)) goto L_69;
      L_69:
      L_6a:
        AccessibilityServiceBridge.access$setCurrentBackoffMs$p(this$0, AccessibilityServiceBridge.access$getCurrentBackoffMs$p(..), StringBuilder.toString(..));
        AccessibilityServiceBridge.access$getPauseLock$p(this$0);
        AccessibilityServiceBridge.access$isReconnecting$p(this$0);
        AtomicBoolean.set(0);
        AccessibilityServiceBridge.access$getReconnectPaused$p(this$0);
        if (if-eqz(AccessibilityServiceBridge.access$getReconnectPaused$p(..))) goto L_8a;
        return Unit.a;
      L_8a:
        AccessibilityServiceBridge.access$isBound$p(Unit.a);
        AtomicBoolean.set(0);
        Unit.a.bind();
        return Unit.a;
      L_98:
        throw Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$serviceConnection$1
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityServiceBridge$serviceConnection$1 {
    final AccessibilityServiceBridge this$0;

    public AccessibilityServiceBridge$serviceConnection$1(AccessibilityServiceBridge p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onBindingDied(ComponentName p0) {
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onBindingDied — rebinding", 0, 4, 0);
        AccessibilityServiceBridge.access$teardownAndReconnect(this$0);
        return;
    }

    public void onNullBinding(ComponentName p0) {
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onNullBinding — accessibility service not yet connected, retrying", 0, 4, 0);
        AccessibilityServiceBridge.access$getNullBindingSeen$p(this$0);
        AtomicBoolean.set(1);
        AccessibilityServiceBridge.access$getNullBindingCount$p(this$0);
        AtomicInteger.incrementAndGet();
        AccessibilityServiceBridge.access$teardownAndReconnect(this$0);
        return;
    }

    public void onServiceConnected(ComponentName p0, IBinder p1) {
        if (if-nez(p1)) goto L_11;
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onServiceConnected with null binder — accessibility service not ready", 0, 4, 0);
        AccessibilityServiceBridge.access$scheduleReconnect(this$0);
        return;
      L_11:
        AccessibilityServiceBridge.access$getDeathRecipient$p(this$0);
        IBinder.linkToDeath(AccessibilityServiceBridge.access$getDeathRecipient$p(..), 0);
        1.getMessage();
        db0.x("Failed to link DeathRecipient: ", Throwable.getMessage(..), "AccessibilityServiceBridge", 1);
      L_28:
        AccessibilityServiceBridge.access$getDeathRecipientLinked$p(this$0);
        AtomicBoolean.set(0);
        IFlowAccessibilityService$Stub.asInterface("onServiceConnected with null binder — accessibility service not ready");
        AccessibilityServiceBridge.access$setAidlService$p(this$0, IFlowAccessibilityService$Stub.asInterface(..));
        AccessibilityServiceBridge.access$getNullBindingSeen$p(this$0);
        AtomicBoolean.set(0);
        AccessibilityServiceBridge.access$getNullBindingCount$p(this$0);
        AtomicInteger.set(0);
        AccessibilityServiceBridge.access$getParkLogged$p(this$0);
        AtomicBoolean.set(0);
        AccessibilityServiceBridge.access$get_connectionState$p(this$0);
        MutableStateFlow.setValue(AccessibilityServiceBridge$ConnectionState$Connected.INSTANCE);
        AccessibilityServiceBridge.access$setCurrentBackoffMs$p(this$0, 1000L, "Failed to link DeathRecipient: ");
        AccessibilityServiceBridge.access$setReconnectAttempt$p(this$0, 0);
        AccessibilityServiceBridge.access$isReconnecting$p(this$0);
        AtomicBoolean.set(0);
        SystemClock.elapsedRealtime();
        AccessibilityServiceStateHolder.onBound(SystemClock.elapsedRealtime(..), "Failed to link DeathRecipient: ");
        new StringBuilder("Connected to accessibility process (deathLinked=");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        FlowLoggerKt.logd("AccessibilityServiceBridge", StringBuilder.toString(..));
        AccessibilityServiceBridge.access$getCallback$p(this$0);
        if (if-eqz(AccessibilityServiceBridge.access$getCallback$p(..))) goto L_b2;
        AccessibilityServiceBridge.access$getAidlService$p(this$0);
        if (if-eqz(AccessibilityServiceBridge.access$getAidlService$p(..))) goto L_b2;
        IFlowAccessibilityService.registerCallback(AccessibilityServiceBridge.access$getCallback$p(..));
        Throwable.getMessage();
        db0.x("Failed to register callback on connect: ", Throwable.getMessage(..), "AccessibilityServiceBridge", AccessibilityServiceBridge.access$getCallback$p(..));
      L_b2:
        AccessibilityServiceBridge.access$startHealthChecks(this$0);
        return;
    }

    public void onServiceDisconnected(ComponentName p0) {
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onServiceDisconnected — accessibility process died", 0, 4, 0);
        AccessibilityServiceBridge.access$markUnexpectedlyDisconnected(this$0);
        AccessibilityServiceBridge.access$getDeathRecipientLinked$p(this$0);
        AtomicBoolean.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_24;
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "onServiceDisconnected: no DeathRecipient — handling reconnect here", 0, 4, 0);
        AccessibilityServiceBridge.access$scheduleReconnect(this$0);
      L_24:
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$startHealthChecks$1
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityServiceBridge$startHealthChecks$1 extends SuspendLambda {
    Object L$0;
    Object L$1;
    int label;
    final AccessibilityServiceBridge this$0;

    public AccessibilityServiceBridge$startHealthChecks$1(AccessibilityServiceBridge p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AccessibilityServiceBridge$startHealthChecks$1(this$0, p1);
        return new AccessibilityServiceBridge$startHealthChecks$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AccessibilityServiceBridge$startHealthChecks$1.invoke(p0, p1);
        return AccessibilityServiceBridge$startHealthChecks$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AccessibilityServiceBridge$startHealthChecks$1.create(p0, p1);
        AccessibilityServiceBridge$startHealthChecks$1.invokeSuspend(Unit.a);
        return AccessibilityServiceBridge$startHealthChecks$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_2d;
        if (if-eq(label, 1)) goto L_29;
        if (if-ne(label, 2)) goto L_23;
        b.b(p0);
      L_23:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_29:
        b.b(p0);
      L_2d:
        b.b(p0);
      L_30:
        L$0 = 0;
        L$1 = 0;
        label = 1;
        DelayKt.b(30000L, v10, "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_3f;
      L_3f:
        AccessibilityServiceBridge.access$getAidlService$p(this$0);
        if (if-nez(AccessibilityServiceBridge.access$getAidlService$p(..))) goto L_49;
      L_49:
        IInterface.asBinder();
        new AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(AccessibilityServiceBridge.access$getAidlService$p(..), 0);
        L$0 = 0;
        L$1 = IInterface.asBinder(..);
        label = 2;
        TimeoutKt.c(1000L, v11, new AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(TimeoutKt.c(..), CoroutineSingletons.d)) goto L_61;
      L_60:
        return CoroutineSingletons.d;
      L_61:
        if (if-nez(TimeoutKt.c(..))) goto L_30;
        AccessibilityServiceBridge.access$getAidlService$p(this$0);
        if (if-eqz(AccessibilityServiceBridge.access$getAidlService$p(..))) goto L_72;
        IInterface.asBinder();
      L_72:
      L_73:
        Intrinsics.c(0, IInterface.asBinder(..));
        new Pair("failure_mode", "timeout");
        Boolean.valueOf(CoroutineSingletons.d);
        new Pair("is_stale_binder", Boolean.valueOf(..));
        c.f(Pair.<init>(..));
        new AnalyticsEvent$DiagnosticsEvent$HealthCheckPingFailed(c.f(..));
        AccessibilityServiceBridge.access$emitAnalytics(this$0, new AnalyticsEvent$DiagnosticsEvent$HealthCheckPingFailed(..));
        if (if-eqz(Intrinsics.c(..))) goto L_ad;
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", "Health check ping timed out after 1000ms", 0, 4, 0);
        AccessibilityServiceBridge.access$markUnexpectedlyDisconnected(this$0);
        AccessibilityServiceBridge.access$scheduleReconnect(this$0);
      L_ad:
        FlowLoggerKt.logd("AccessibilityServiceBridge", "Health check ping timed out but bridge has rebound; ignoring");
      L_b3:
        AccessibilityServiceBridge.access$getAidlService$p(this$0);
        if (if-eqz(AccessibilityServiceBridge.access$getAidlService$p(..))) goto L_c0;
        IInterface.asBinder();
      L_c0:
      L_c1:
        Intrinsics.c(0, IInterface.asBinder(..));
        new Pair("failure_mode", "exception");
        Boolean.valueOf(IInterface.asBinder(..));
        new Pair("is_stale_binder", Boolean.valueOf(..));
        Object.getClass();
        Object.getClass(..).getSimpleName();
        new Pair("exception_class", Class.getSimpleName(..));
        c.f(Pair.<init>(..));
        new AnalyticsEvent$DiagnosticsEvent$HealthCheckPingFailed(c.f(..));
        AccessibilityServiceBridge.access$emitAnalytics(this$0, new AnalyticsEvent$DiagnosticsEvent$HealthCheckPingFailed(..));
        if (if-eqz(Intrinsics.c(..))) goto L_112;
        Throwable.getMessage();
        db0.i("Health check failed: ", Throwable.getMessage(..));
        FlowLoggerKt.logw$default("AccessibilityServiceBridge", db0.i(..), 0, 4, 0);
        AccessibilityServiceBridge.access$markUnexpectedlyDisconnected(this$0);
        AccessibilityServiceBridge.access$scheduleReconnect(this$0);
      L_112:
        this$0.getMessage();
        g.y("Health check failed but bridge has rebound; ignoring: ", Throwable.getMessage(..), "AccessibilityServiceBridge");
      L_11b:
        return Unit.a;
        throw Unit.a;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$startHealthChecks$1$pingResult$1
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityServiceBridge$startHealthChecks$1$pingResult$1 extends SuspendLambda {
    final IFlowAccessibilityService $service;
    int label;

    public AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(IFlowAccessibilityService p0, nv0 p1) {
        $service = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AccessibilityServiceBridge$startHealthChecks$1$pingResult$1($service, p1);
        return new AccessibilityServiceBridge$startHealthChecks$1$pingResult$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AccessibilityServiceBridge$startHealthChecks$1$pingResult$1.invoke(p0, p1);
        return AccessibilityServiceBridge$startHealthChecks$1$pingResult$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AccessibilityServiceBridge$startHealthChecks$1$pingResult$1.create(p0, p1);
        AccessibilityServiceBridge$startHealthChecks$1$pingResult$1.invokeSuspend(Unit.a);
        return AccessibilityServiceBridge$startHealthChecks$1$pingResult$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_14;
        b.b(p0);
        $service.ping();
        Boolean.valueOf(IFlowAccessibilityService.ping(..));
        return Boolean.valueOf(..);
      L_14:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityServiceBridge$startLatencyFlushIfNeeded$1
// ============================================================
package com.wispr.flowapp.ipc;

final class AccessibilityServiceBridge$startLatencyFlushIfNeeded$1 extends SuspendLambda {
    int label;
    final AccessibilityServiceBridge this$0;

    public AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(AccessibilityServiceBridge p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(this$0, p1);
        return new AccessibilityServiceBridge$startLatencyFlushIfNeeded$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.invoke(p0, p1);
        return AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.create(p0, p1);
        AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.invokeSuspend(Unit.a);
        return AccessibilityServiceBridge$startLatencyFlushIfNeeded$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_14;
        if (if-ne(label, 1)) goto L_d;
        b.b(p0);
      L_d:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_14:
        b.b(p0);
      L_17:
        label = 1;
        DelayKt.b(300000L, v4, 0);
        if (if-ne(DelayKt.b(..), CoroutineSingletons.d)) goto L_23;
        return CoroutineSingletons.d;
      L_23:
        AccessibilityServiceBridge.access$emitLatencyBatch(this$0);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityStateSnapshot$Companion
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityStateSnapshot$Companion {
    private AccessibilityStateSnapshot$Companion() {
        new Object();
        return;
    }

    public AccessibilityStateSnapshot$Companion(DefaultConstructorMarker p0) {
        new AccessibilityStateSnapshot$Companion();
        return;
    }

    public final AccessibilityStateSnapshot getUNAVAILABLE() {
        AccessibilityStateSnapshot.access$getUNAVAILABLE$cp();
        return AccessibilityStateSnapshot.access$getUNAVAILABLE$cp(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.AccessibilityStateSnapshot$Creator
// ============================================================
package com.wispr.flowapp.ipc;

public final class AccessibilityStateSnapshot$Creator {
    public AccessibilityStateSnapshot$Creator() {
        new Object();
        return;
    }

    public final AccessibilityStateSnapshot createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_f;
      L_f:
      L_10:
        p0.readString();
        p0.readString();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_1f;
      L_1f:
        new AccessibilityStateSnapshot(0, Parcel.readString(..), Parcel.readString(..), 1);
        return new AccessibilityStateSnapshot(..);
    }

    public Object createFromParcel(Parcel p0) {
        AccessibilityStateSnapshot$Creator.createFromParcel(p0);
        return AccessibilityStateSnapshot$Creator.createFromParcel(..);
    }

    public final AccessibilityStateSnapshot[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        AccessibilityStateSnapshot$Creator.newArray(p0);
        return AccessibilityStateSnapshot$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.FieldSnapshotResult$Companion
// ============================================================
package com.wispr.flowapp.ipc;

public final class FieldSnapshotResult$Companion {
    private FieldSnapshotResult$Companion() {
        new Object();
        return;
    }

    public FieldSnapshotResult$Companion(DefaultConstructorMarker p0) {
        new FieldSnapshotResult$Companion();
        return;
    }

    public final FieldSnapshotResult getNULL() {
        FieldSnapshotResult.access$getNULL$cp();
        return FieldSnapshotResult.access$getNULL$cp(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.FieldSnapshotResult$Creator
// ============================================================
package com.wispr.flowapp.ipc;

public final class FieldSnapshotResult$Creator {
    public FieldSnapshotResult$Creator() {
        new Object();
        return;
    }

    public final FieldSnapshotResult createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readString();
        p0.readString();
        p0.readString();
        p0.readString();
        p0.readString();
        p0.readLong();
        p0.readLong();
        p0.readLong();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_31;
      L_31:
      L_32:
        p0.readString();
        p0.readString();
        new FieldSnapshotResult(Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readLong(..), v8, Parcel.readLong(..), v10, Parcel.readLong(..), v12, 0, Parcel.readString(..), Parcel.readString(..));
        return new FieldSnapshotResult(..);
    }

    public Object createFromParcel(Parcel p0) {
        FieldSnapshotResult$Creator.createFromParcel(p0);
        return FieldSnapshotResult$Creator.createFromParcel(..);
    }

    public final FieldSnapshotResult[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        FieldSnapshotResult$Creator.newArray(p0);
        return FieldSnapshotResult$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachBridge$Default
// ============================================================
package com.wispr.flowapp.ipc;

public class IAccessibilityAttachBridge$Default {
    public IAccessibilityAttachBridge$Default() {
        new Object();
        return;
    }

    public IBinder asBinder() {
        return 0;
    }

    public void clearAttachListener() {
        return;
    }

    public IBinder getAccessibilityService() {
        return 0;
    }

    public int getPid() {
        return 0;
    }

    public void setAttachListener(IAccessibilityAttachListener p0) {
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachBridge$Stub
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IAccessibilityAttachBridge$Stub extends Binder {
    static final int TRANSACTION_clearAttachListener = 4;
    static final int TRANSACTION_getAccessibilityService = 1;
    static final int TRANSACTION_getPid = 2;
    static final int TRANSACTION_setAttachListener = 3;

    public IAccessibilityAttachBridge$Stub() {
        new Binder();
        new Binder(..).attachInterface(new Binder(..), "com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        return;
    }

    public static IAccessibilityAttachBridge asInterface(IBinder p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.queryLocalInterface("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        if (if-eqz(IBinder.queryLocalInterface(..))) goto L_13;
        if (if-eqz(v1)) goto L_13;
        return IBinder.queryLocalInterface(..);
      L_13:
        new IAccessibilityAttachBridge$Stub$Proxy(0);
        return new IAccessibilityAttachBridge$Stub$Proxy(..);
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_d;
        if (if-gt(p0, 16777215)) goto L_d;
        p1.enforceInterface("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
      L_d:
        if (if-ne(p0, 1598968902)) goto L_16;
        p2.writeString("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        return 1;
      L_16:
        if (if-eq(p0, 1)) goto L_47;
        if (if-eq(p0, 2)) goto L_3c;
        if (if-eq(p0, 3)) goto L_2d;
        if (if-eq(p0, 4)) goto L_26;
        Binder.onTransact(p0, p1, p2, p3);
        return Binder.onTransact(..);
      L_26:
        Binder.onTransact(..).clearAttachListener();
        p2.writeNoException();
      L_2d:
        p1.readStrongBinder();
        IAccessibilityAttachListener$Stub.asInterface(Parcel.readStrongBinder(..));
        Binder.onTransact(..).setAttachListener(IAccessibilityAttachListener$Stub.asInterface(..));
        p2.writeNoException();
      L_3c:
        Binder.onTransact(..).getPid();
        p2.writeNoException();
        p2.writeInt(IAccessibilityAttachBridge.getPid(..));
      L_47:
        IAccessibilityAttachBridge.getAccessibilityService();
        p2.writeNoException();
        p2.writeStrongBinder(IAccessibilityAttachBridge.getAccessibilityService(..));
      L_51:
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachBridge$Stub$Proxy
// ============================================================
package com.wispr.flowapp.ipc;

class IAccessibilityAttachBridge$Stub$Proxy {
    private IBinder mRemote;

    public IAccessibilityAttachBridge$Stub$Proxy(IBinder p0) {
        new Object();
        mRemote = p0;
        return;
    }

    public IBinder asBinder() {
        return mRemote;
    }

    public void clearAttachListener() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        mRemote.transact(4, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public IBinder getAccessibilityService() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        mRemote.transact(1, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readStrongBinder();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return Parcel.readStrongBinder(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readStrongBinder(..);
    }

    public String getInterfaceDescriptor() {
        return "com.wispr.flowapp.ipc.IAccessibilityAttachBridge";
    }

    public int getPid() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        mRemote.transact(2, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readInt();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return Parcel.readInt(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readInt(..);
    }

    public void setAttachListener(IAccessibilityAttachListener p0) {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityAttachBridge");
        Parcel.obtain(..).writeStrongInterface(p0);
        mRemote.transact(3, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachListener$Default
// ============================================================
package com.wispr.flowapp.ipc;

public class IAccessibilityAttachListener$Default {
    public IAccessibilityAttachListener$Default() {
        new Object();
        return;
    }

    public IBinder asBinder() {
        return 0;
    }

    public void onAttached() {
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachListener$Stub
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IAccessibilityAttachListener$Stub extends Binder {
    static final int TRANSACTION_onAttached = 1;

    public IAccessibilityAttachListener$Stub() {
        new Binder();
        new Binder(..).attachInterface(new Binder(..), "com.wispr.flowapp.ipc.IAccessibilityAttachListener");
        return;
    }

    public static IAccessibilityAttachListener asInterface(IBinder p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.queryLocalInterface("com.wispr.flowapp.ipc.IAccessibilityAttachListener");
        if (if-eqz(IBinder.queryLocalInterface(..))) goto L_13;
        if (if-eqz(v1)) goto L_13;
        return IBinder.queryLocalInterface(..);
      L_13:
        new IAccessibilityAttachListener$Stub$Proxy(0);
        return new IAccessibilityAttachListener$Stub$Proxy(..);
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_d;
        if (if-gt(p0, 16777215)) goto L_d;
        p1.enforceInterface("com.wispr.flowapp.ipc.IAccessibilityAttachListener");
      L_d:
        if (if-ne(p0, 1598968902)) goto L_16;
        p2.writeString("com.wispr.flowapp.ipc.IAccessibilityAttachListener");
        return 1;
      L_16:
        if (if-eq(p0, 1)) goto L_1d;
        Binder.onTransact(p0, p1, p2, p3);
        return Binder.onTransact(..);
      L_1d:
        Binder.onTransact(..).onAttached();
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityAttachListener$Stub$Proxy
// ============================================================
package com.wispr.flowapp.ipc;

class IAccessibilityAttachListener$Stub$Proxy {
    private IBinder mRemote;

    public IAccessibilityAttachListener$Stub$Proxy(IBinder p0) {
        new Object();
        mRemote = p0;
        return;
    }

    public IBinder asBinder() {
        return mRemote;
    }

    public String getInterfaceDescriptor() {
        return "com.wispr.flowapp.ipc.IAccessibilityAttachListener";
    }

    public void onAttached() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityAttachListener");
        mRemote.transact(1, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityCallback$Default
// ============================================================
package com.wispr.flowapp.ipc;

public class IAccessibilityCallback$Default {
    public IAccessibilityCallback$Default() {
        new Object();
        return;
    }

    public IBinder asBinder() {
        return 0;
    }

    public void onAccessibilityServiceDestroyed(IBinder p0) {
        return;
    }

    public void onAnalyticsEvent(String p0, String p1) {
        return;
    }

    public void onFocusStateChanged(int p0, int p1, String p2, String p3, String p4, int p5, boolean p6) {
        return;
    }

    public void onInsertionFailedCopyToClipboard(String p0) {
        return;
    }

    public void onShakeTriggered() {
        return;
    }

    public void onTypingDetected() {
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityCallback$Stub
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IAccessibilityCallback$Stub extends Binder {
    static final int TRANSACTION_onAccessibilityServiceDestroyed = 6;
    static final int TRANSACTION_onAnalyticsEvent = 5;
    static final int TRANSACTION_onFocusStateChanged = 1;
    static final int TRANSACTION_onInsertionFailedCopyToClipboard = 4;
    static final int TRANSACTION_onShakeTriggered = 3;
    static final int TRANSACTION_onTypingDetected = 2;

    public IAccessibilityCallback$Stub() {
        new Binder();
        new Binder(..).attachInterface(new Binder(..), "com.wispr.flowapp.ipc.IAccessibilityCallback");
        return;
    }

    public static IAccessibilityCallback asInterface(IBinder p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.queryLocalInterface("com.wispr.flowapp.ipc.IAccessibilityCallback");
        if (if-eqz(IBinder.queryLocalInterface(..))) goto L_13;
        if (if-eqz(v1)) goto L_13;
        return IBinder.queryLocalInterface(..);
      L_13:
        new IAccessibilityCallback$Stub$Proxy(0);
        return new IAccessibilityCallback$Stub$Proxy(..);
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_d;
        if (if-gt(p0, 16777215)) goto L_d;
        p1.enforceInterface("com.wispr.flowapp.ipc.IAccessibilityCallback");
      L_d:
        if (if-ne(p0, 1598968902)) goto L_16;
        p2.writeString("com.wispr.flowapp.ipc.IAccessibilityCallback");
        return 1;
      L_16:
        Binder.onTransact(p0, p1, p2, p3);
        return Binder.onTransact(..);
        p1.readStrongBinder();
        Binder.onTransact(..).onAccessibilityServiceDestroyed(Parcel.readStrongBinder(..));
        p1.readString();
        p1.readString();
        Binder.onTransact(..).onAnalyticsEvent(Parcel.readString(..), Parcel.readString(..));
        Parcel.readString(..).readString();
        Binder.onTransact(..).onInsertionFailedCopyToClipboard(Parcel.readString(..));
        Binder.onTransact(..).onShakeTriggered();
        Binder.onTransact(..).onTypingDetected();
        Parcel.readString(..).readInt();
        Parcel.readString(..).readInt();
        Parcel.readString(..).readString();
        Parcel.readString(..).readString();
        Parcel.readString(..).readString();
        Parcel.readString(..).readInt();
        Parcel.readString(..).readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_63;
      L_61:
      L_63:
      L_66:
        Binder.onTransact(..).onFocusStateChanged(Parcel.readInt(..), Parcel.readInt(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readInt(..), 0);
      L_69:
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IAccessibilityCallback$Stub$Proxy
// ============================================================
package com.wispr.flowapp.ipc;

class IAccessibilityCallback$Stub$Proxy {
    private IBinder mRemote;

    public IAccessibilityCallback$Stub$Proxy(IBinder p0) {
        new Object();
        mRemote = p0;
        return;
    }

    public IBinder asBinder() {
        return mRemote;
    }

    public String getInterfaceDescriptor() {
        return "com.wispr.flowapp.ipc.IAccessibilityCallback";
    }

    public void onAccessibilityServiceDestroyed(IBinder p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityCallback");
        Parcel.obtain(..).writeStrongBinder(p0);
        mRemote.transact(6, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void onAnalyticsEvent(String p0, String p1) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityCallback");
        Parcel.obtain(..).writeString(p0);
        Parcel.obtain(..).writeString(p1);
        mRemote.transact(5, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void onFocusStateChanged(int p0, int p1, String p2, String p3, String p4, int p5, boolean p6) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityCallback");
        Parcel.obtain(..).writeInt(p0);
        Parcel.obtain(..).writeInt(p1);
        Parcel.obtain(..).writeString(p2);
        Parcel.obtain(..).writeString(p3);
        Parcel.obtain(..).writeString(p4);
        Parcel.obtain(..).writeInt(p5);
        Parcel.obtain(..).writeInt(p6);
        mRemote.transact(1, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void onInsertionFailedCopyToClipboard(String p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityCallback");
        Parcel.obtain(..).writeString(p0);
        mRemote.transact(4, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void onShakeTriggered() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityCallback");
        mRemote.transact(3, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void onTypingDetected() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IAccessibilityCallback");
        mRemote.transact(2, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IFlowAccessibilityService$Default
// ============================================================
package com.wispr.flowapp.ipc;

public class IFlowAccessibilityService$Default {
    public IFlowAccessibilityService$Default() {
        new Object();
        return;
    }

    public IBinder asBinder() {
        return 0;
    }

    public void cancelPendingVerification() {
        return;
    }

    public FieldSnapshotResult captureFieldSnapshot(boolean p0) {
        return 0;
    }

    public void clearDictationStartSnapshot() {
        return;
    }

    public NearestTextResult extractNearestTexts(boolean p0, String p1) {
        return 0;
    }

    public String getCurrentBrowserUrl() {
        return 0;
    }

    public String getCurrentPackageName() {
        return 0;
    }

    public AccessibilityStateSnapshot getStateSnapshot() {
        return 0;
    }

    public InsertTextResult insertText(String p0, String p1) {
        return 0;
    }

    public boolean isCurrentAppRestrictedBankingApp() {
        return 0;
    }

    public boolean isKeyboardVisible() {
        return 0;
    }

    public boolean ping() {
        return 0;
    }

    public void refreshBrowserUrl() {
        return;
    }

    public void registerCallback(IAccessibilityCallback p0) {
        return;
    }

    public void requestFocusReEvaluation() {
        return;
    }

    public void setAxInsertionVerificationEnabled(boolean p0) {
        return;
    }

    public void setContextAwarenessEnabled(boolean p0) {
        return;
    }

    public void setCurrentTranscriptionId(String p0) {
        return;
    }

    public void setDictationActive(boolean p0) {
        return;
    }

    public void setDictationStartSnapshot(FieldSnapshotResult p0) {
        return;
    }

    public void setGenericActionSetTextFallbackEnabled(boolean p0) {
        return;
    }

    public void setImeReacquireInCallUiEnabled(boolean p0) {
        return;
    }

    public void setImeReacquireSystemSurfacesEnabled(boolean p0) {
        return;
    }

    public void setInsertionExperimentVariant(String p0) {
        return;
    }

    public void setSurroundingTextNullFallbackEnabled(boolean p0) {
        return;
    }

    public void setTickTimeNudgeReadOnly(boolean p0) {
        return;
    }

    public void startShakeDetection() {
        return;
    }

    public void stopShakeDetection() {
        return;
    }

    public void unregisterCallback(IAccessibilityCallback p0) {
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IFlowAccessibilityService$Stub
// ============================================================
package com.wispr.flowapp.ipc;

public abstract class IFlowAccessibilityService$Stub extends Binder {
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

    public IFlowAccessibilityService$Stub() {
        new Binder();
        new Binder(..).attachInterface(new Binder(..), "com.wispr.flowapp.ipc.IFlowAccessibilityService");
        return;
    }

    public static IFlowAccessibilityService asInterface(IBinder p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.queryLocalInterface("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        if (if-eqz(IBinder.queryLocalInterface(..))) goto L_13;
        if (if-eqz(v1)) goto L_13;
        return IBinder.queryLocalInterface(..);
      L_13:
        new IFlowAccessibilityService$Stub$Proxy(0);
        return new IFlowAccessibilityService$Stub$Proxy(..);
    }

    public IBinder asBinder() {
        return this;
    }

    public boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_d;
        if (if-gt(p0, 16777215)) goto L_d;
        p1.enforceInterface("com.wispr.flowapp.ipc.IFlowAccessibilityService");
      L_d:
        if (if-ne(p0, 1598968902)) goto L_16;
        p2.writeString("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        return 1;
      L_16:
        Binder.onTransact(p0, p1, p2, p3);
        return Binder.onTransact(..);
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_26;
      L_26:
        Binder.onTransact(..).setTickTimeNudgeReadOnly(1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_31;
      L_31:
        Binder.onTransact(..).setImeReacquireInCallUiEnabled(1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_3c;
      L_3c:
        Binder.onTransact(..).setImeReacquireSystemSurfacesEnabled(1);
        return 1;
        Binder.onTransact(..).stopShakeDetection();
        return 1;
        Binder.onTransact(..).startShakeDetection();
        return 1;
        Binder.onTransact(..).requestFocusReEvaluation();
        return 1;
        Binder.onTransact(..).ping();
        p2.writeNoException();
        p2.writeInt(IFlowAccessibilityService.ping(..));
        return 1;
        p1.readStrongBinder();
        IAccessibilityCallback$Stub.asInterface(Parcel.readStrongBinder(..));
        IFlowAccessibilityService.ping(..).unregisterCallback(IAccessibilityCallback$Stub.asInterface(..));
        p2.writeNoException();
        return 1;
        p1.readStrongBinder();
        IAccessibilityCallback$Stub.asInterface(Parcel.readStrongBinder(..));
        IFlowAccessibilityService.ping(..).registerCallback(IAccessibilityCallback$Stub.asInterface(..));
        p2.writeNoException();
        return 1;
        p1.readString();
        IFlowAccessibilityService.ping(..).setCurrentTranscriptionId(Parcel.readString(..));
        return 1;
        p1.readString();
        IFlowAccessibilityService.ping(..).setInsertionExperimentVariant(Parcel.readString(..));
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_8c;
      L_8c:
        IFlowAccessibilityService.ping(..).setGenericActionSetTextFallbackEnabled(1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_97;
      L_97:
        IFlowAccessibilityService.ping(..).setSurroundingTextNullFallbackEnabled(1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_a2;
      L_a2:
        IFlowAccessibilityService.ping(..).setAxInsertionVerificationEnabled(1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_ad;
      L_ad:
        IFlowAccessibilityService.ping(..).setContextAwarenessEnabled(1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_b8;
      L_b8:
        IFlowAccessibilityService.ping(..).setDictationActive(1);
        return 1;
        IFlowAccessibilityService$_Parcel.a(p1, FieldSnapshotResult.CREATOR);
        IFlowAccessibilityService.ping(..).setDictationStartSnapshot(IFlowAccessibilityService$_Parcel.a(..));
        return 1;
        IFlowAccessibilityService.ping(..).clearDictationStartSnapshot();
        return 1;
        IFlowAccessibilityService.ping(..).cancelPendingVerification();
        return 1;
        IFlowAccessibilityService.ping(..).refreshBrowserUrl();
        return 1;
        IFlowAccessibilityService.ping(..).getStateSnapshot();
        p2.writeNoException();
        IFlowAccessibilityService$_Parcel.b(p2, IFlowAccessibilityService.getStateSnapshot(..), 1);
        return 1;
        IFlowAccessibilityService.isCurrentAppRestrictedBankingApp();
        p2.writeNoException();
        p2.writeInt(IFlowAccessibilityService.isCurrentAppRestrictedBankingApp(..));
        return 1;
        IFlowAccessibilityService.getCurrentBrowserUrl();
        p2.writeNoException();
        p2.writeString(IFlowAccessibilityService.getCurrentBrowserUrl(..));
        return 1;
        IFlowAccessibilityService.getCurrentPackageName();
        p2.writeNoException();
        p2.writeString(IFlowAccessibilityService.getCurrentPackageName(..));
        return 1;
        IFlowAccessibilityService.isKeyboardVisible();
        p2.writeNoException();
        p2.writeInt(IFlowAccessibilityService.isKeyboardVisible(..));
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_112;
      L_112:
        p1.readString();
        IFlowAccessibilityService.extractNearestTexts(1, Parcel.readString(..));
        p2.writeNoException();
        IFlowAccessibilityService$_Parcel.b(p2, IFlowAccessibilityService.extractNearestTexts(..), 1);
        return 1;
        p1.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_128;
      L_128:
        IFlowAccessibilityService.captureFieldSnapshot(1);
        p2.writeNoException();
        IFlowAccessibilityService$_Parcel.b(p2, IFlowAccessibilityService.captureFieldSnapshot(..), 1);
        return 1;
        p1.readString();
        p1.readString();
        IFlowAccessibilityService.insertText(Parcel.readString(..), Parcel.readString(..));
        p2.writeNoException();
        IFlowAccessibilityService$_Parcel.b(p2, IFlowAccessibilityService.insertText(..), 1);
        return 1;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IFlowAccessibilityService$Stub$Proxy
// ============================================================
package com.wispr.flowapp.ipc;

class IFlowAccessibilityService$Stub$Proxy {
    private IBinder mRemote;

    public IFlowAccessibilityService$Stub$Proxy(IBinder p0) {
        new Object();
        mRemote = p0;
        return;
    }

    public IBinder asBinder() {
        return mRemote;
    }

    public void cancelPendingVerification() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(10, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public FieldSnapshotResult captureFieldSnapshot(boolean p0) {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(2, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        IFlowAccessibilityService$_Parcel.a(Parcel.obtain(..), FieldSnapshotResult.CREATOR);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return IFlowAccessibilityService$_Parcel.a(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw IFlowAccessibilityService$_Parcel.a(..);
    }

    public void clearDictationStartSnapshot() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(11, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public NearestTextResult extractNearestTexts(boolean p0, String p1) {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        Parcel.obtain(..).writeString(p1);
        mRemote.transact(3, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        IFlowAccessibilityService$_Parcel.a(Parcel.obtain(..), NearestTextResult.CREATOR);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return IFlowAccessibilityService$_Parcel.a(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw IFlowAccessibilityService$_Parcel.a(..);
    }

    public String getCurrentBrowserUrl() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(6, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readString();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return Parcel.readString(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readString(..);
    }

    public String getCurrentPackageName() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(5, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readString();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return Parcel.readString(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readString(..);
    }

    public String getInterfaceDescriptor() {
        return "com.wispr.flowapp.ipc.IFlowAccessibilityService";
    }

    public AccessibilityStateSnapshot getStateSnapshot() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(8, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        IFlowAccessibilityService$_Parcel.a(Parcel.obtain(..), AccessibilityStateSnapshot.CREATOR);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return IFlowAccessibilityService$_Parcel.a(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw IFlowAccessibilityService$_Parcel.a(..);
    }

    public InsertTextResult insertText(String p0, String p1) {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeString(p0);
        Parcel.obtain(..).writeString(p1);
        mRemote.transact(1, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        IFlowAccessibilityService$_Parcel.a(Parcel.obtain(..), InsertTextResult.CREATOR);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return IFlowAccessibilityService$_Parcel.a(..);
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw IFlowAccessibilityService$_Parcel.a(..);
    }

    public boolean isCurrentAppRestrictedBankingApp() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(7, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_1e;
      L_1e:
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return 1;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readInt(..);
    }

    public boolean isKeyboardVisible() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(4, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_1e;
      L_1e:
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return 1;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readInt(..);
    }

    public boolean ping() {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(22, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_1f;
      L_1f:
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return 1;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw Parcel.readInt(..);
    }

    public void refreshBrowserUrl() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(9, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void registerCallback(IAccessibilityCallback p0) {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeStrongInterface(p0);
        mRemote.transact(20, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void requestFocusReEvaluation() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(23, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setAxInsertionVerificationEnabled(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(15, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setContextAwarenessEnabled(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(14, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setCurrentTranscriptionId(String p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeString(p0);
        mRemote.transact(19, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setDictationActive(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(13, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setDictationStartSnapshot(FieldSnapshotResult p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        IFlowAccessibilityService$_Parcel.b(Parcel.obtain(..), p0, 0);
        mRemote.transact(12, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setGenericActionSetTextFallbackEnabled(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(17, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setImeReacquireInCallUiEnabled(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(27, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setImeReacquireSystemSurfacesEnabled(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(26, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setInsertionExperimentVariant(String p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeString(p0);
        mRemote.transact(18, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setSurroundingTextNullFallbackEnabled(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(16, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void setTickTimeNudgeReadOnly(boolean p0) {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeInt(p0);
        mRemote.transact(28, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void startShakeDetection() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(24, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void stopShakeDetection() {
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        mRemote.transact(25, Parcel.obtain(..), 0, 1);
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

    public void unregisterCallback(IAccessibilityCallback p0) {
        Parcel.obtain();
        Parcel.obtain();
        Parcel.obtain(..).writeInterfaceToken("com.wispr.flowapp.ipc.IFlowAccessibilityService");
        Parcel.obtain(..).writeStrongInterface(p0);
        mRemote.transact(21, Parcel.obtain(..), Parcel.obtain(..), 0);
        Parcel.obtain(..).readException();
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        return;
        Parcel.obtain(..).recycle();
        Parcel.obtain(..).recycle();
        throw mRemote;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IFlowAccessibilityService$_Parcel
// ============================================================
package com.wispr.flowapp.ipc;

public class IFlowAccessibilityService$_Parcel {
    public IFlowAccessibilityService$_Parcel() {
        new Object();
        return;
    }

    public static Object a(Parcel p0, Parcelable$Creator p1) {
        IFlowAccessibilityService$_Parcel.readTypedObject(p0, p1);
        return IFlowAccessibilityService$_Parcel.readTypedObject(..);
    }

    public static void b(Parcel p0, Parcelable p1, int p2) {
        IFlowAccessibilityService$_Parcel.writeTypedObject(p0, p1, p2);
        return;
    }

    private static Object readTypedObject(Parcel p0, Parcelable$Creator p1) {
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_b;
        p1.createFromParcel(p0);
        return Parcelable$Creator.createFromParcel(..);
      L_b:
        return 0;
    }

    private static void writeTypedObject(Parcel p0, Parcelable p1, int p2) {
        if (if-eqz(p1)) goto L_a;
        p0.writeInt(1);
        p1.writeToParcel(p0, p2);
        return;
      L_a:
        p0.writeInt(0);
        return;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.InsertTextResult$Creator
// ============================================================
package com.wispr.flowapp.ipc;

public final class InsertTextResult$Creator {
    public InsertTextResult$Creator() {
        new Object();
        return;
    }

    public final InsertTextResult createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_d;
      L_d:
      L_e:
        p0.readString();
        new InsertTextResult(0, Parcel.readString(..));
        return new InsertTextResult(..);
    }

    public Object createFromParcel(Parcel p0) {
        InsertTextResult$Creator.createFromParcel(p0);
        return InsertTextResult$Creator.createFromParcel(..);
    }

    public final InsertTextResult[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        InsertTextResult$Creator.newArray(p0);
        return InsertTextResult$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IpcLatencyTracker$Companion
// ============================================================
package com.wispr.flowapp.ipc;

public final class IpcLatencyTracker$Companion {
    private IpcLatencyTracker$Companion() {
        new Object();
        return;
    }

    public IpcLatencyTracker$Companion(DefaultConstructorMarker p0) {
        new IpcLatencyTracker$Companion();
        return;
    }

    public final int nearestRankIndex(double p0, int p1) {
        Math.ceil(p0, v4);
        return Math.ceil(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IpcLatencyTracker$MethodState
// ============================================================
package com.wispr.flowapp.ipc;

final class IpcLatencyTracker$MethodState {
    private final long[] buffer;
    private int liveSize;
    private final Object lock;
    private int totalCount;
    private int writeIndex;

    public IpcLatencyTracker$MethodState() {
        new Object();
        new Object();
        lock = new Object(..);
        buffer = 256;
        return;
    }

    public final void record(long p0) {
        writeIndex = writeIndex;
        if (if-ge(liveSize, v5)) goto L_1b;
        liveSize = liveSize;
      L_1b:
        totalCount = totalCount;
        return;
      L_23:
        throw this;
    }

    public final IpcLatencyTracker$Snapshot snapshotAndReset() {
        if (if-nez(totalCount)) goto L_a;
        return 0;
      L_a:
        System.arraycopy(buffer, 0, v2, 0, liveSize);
        writeIndex = 0;
        liveSize = 0;
        totalCount = 0;
        if (if-le(liveSize, 1)) goto L_23;
        Arrays.sort(v2);
      L_23:
        IpcLatencyTracker.Companion.nearestRankIndex(Color(0x3FE00000), v8, liveSize);
        ny4.f(IpcLatencyTracker$Companion.nearestRankIndex(..), 0, 1);
        IpcLatencyTracker.Companion.nearestRankIndex(0.95, v10, liveSize);
        ny4.f(IpcLatencyTracker$Companion.nearestRankIndex(..), 0, 1);
        new IpcLatencyTracker$Snapshot(totalCount, Color(0x3FE00000), v8, 0.95, v10, v11, v12);
        return new IpcLatencyTracker$Snapshot(..);
        throw ny4.f(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.IpcLatencyTracker$Snapshot
// ============================================================
package com.wispr.flowapp.ipc;

public final class IpcLatencyTracker$Snapshot {
    public static final int $stable;
    private final long maxMs;
    private final long p50Ms;
    private final long p95Ms;
    private final int totalCount;

    public IpcLatencyTracker$Snapshot(int p0, long p1, long p2, long p3) {
        new Object();
        totalCount = p0;
        p50Ms = p1;
        p95Ms = p2;
        maxMs = p3;
        return;
    }

    public final long getMaxMs() {
        return maxMs;
    }

    public final long getP50Ms() {
        return p50Ms;
    }

    public final long getP95Ms() {
        return p95Ms;
    }

    public final int getTotalCount() {
        return totalCount;
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.NearestTextResult$Companion
// ============================================================
package com.wispr.flowapp.ipc;

public final class NearestTextResult$Companion {
    private NearestTextResult$Companion() {
        new Object();
        return;
    }

    public NearestTextResult$Companion(DefaultConstructorMarker p0) {
        new NearestTextResult$Companion();
        return;
    }

    public final NearestTextResult getNULL() {
        NearestTextResult.access$getNULL$cp();
        return NearestTextResult.access$getNULL$cp(..);
    }

}


// ============================================================
// CLASS: com.wispr.flowapp.ipc.NearestTextResult$Creator
// ============================================================
package com.wispr.flowapp.ipc;

public final class NearestTextResult$Creator {
    public NearestTextResult$Creator() {
        new Object();
        return;
    }

    public final NearestTextResult createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readLong();
        p0.readInt();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_1a;
      L_18:
      L_1a:
      L_1c:
        new NearestTextResult(Parcel.readString(..), Parcel.readLong(..), v3, Parcel.readInt(..), 1);
        return new NearestTextResult(..);
    }

    public Object createFromParcel(Parcel p0) {
        NearestTextResult$Creator.createFromParcel(p0);
        return NearestTextResult$Creator.createFromParcel(..);
    }

    public final NearestTextResult[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        NearestTextResult$Creator.newArray(p0);
        return NearestTextResult$Creator.newArray(..);
    }

}

