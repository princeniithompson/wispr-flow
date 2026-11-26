// Package bundle: io.customer.messagingpush.processor (8 classes)

// ============================================================
// CLASS: io.customer.messagingpush.processor.PushDeliveryMetricsBackgroundScheduler
// ============================================================
package io.customer.messagingpush.processor;

public final class PushDeliveryMetricsBackgroundScheduler {
    public static final PushDeliveryMetricsBackgroundScheduler$Companion Companion = null;
    private static final String WORK_MANAGER_TAG_CIO = "cio-requests";
    private static final String WORK_MANAGER_TAG_PUSH_DELIVERY = "cio-push-delivery";
    private final AsyncPushDeliveryTracker asyncPushDeliveryTracker;
    private final CustomerIOWorkManagerProvider workManagerProvider;

    static <clinit>() {
        new PushDeliveryMetricsBackgroundScheduler$Companion(0);
        Companion = new PushDeliveryMetricsBackgroundScheduler$Companion(..);
        return;
    }

    public PushDeliveryMetricsBackgroundScheduler(CustomerIOWorkManagerProvider p0, AsyncPushDeliveryTracker p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        workManagerProvider = p0;
        asyncPushDeliveryTracker = p1;
        return;
    }

    public final void scheduleDeliveredPushMetricsReceipt(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        new LinkedHashMap();
        new LinkedHashMap(..).put("delivery-id", p0);
        new LinkedHashMap(..).put("delivery-token", p1);
        new a(new LinkedHashMap(..));
        i13.H(new a(..));
        new hg3(PushDeliveryMetricsWorker.class);
        new LinkedHashSet();
        new b24(0);
        CollectionsKt.q0(new LinkedHashSet(..));
        new et0(new b24(..), NetworkType.e, 0, 0, 0, 0, -1L, v14, -1L, v16, CollectionsKt.q0(..));
        j = new et0(..);
        e = new a(..);
        Set.add("cio-requests");
        Set.add("cio-push-delivery");
        new hg3(..).I();
        workManagerProvider.getWorkManager();
        if (if-eqz(CustomerIOWorkManagerProvider.getWorkManager(..))) goto L_7a;
        a.c(hg3.I(..));
        new mv6(CustomerIOWorkManagerProvider.getWorkManager(..), p0, a.c(..));
        new mv6(..).a();
        return;
      L_7a:
        asyncPushDeliveryTracker.trackMetric(new mv6(..), "Delivered", p0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushDeliveryMetricsBackgroundSchedulerKt
// ============================================================
package io.customer.messagingpush.processor;

public final class PushDeliveryMetricsBackgroundSchedulerKt {
    private static final String DELIVERY_ID = "delivery-id";
    private static final String DELIVERY_TOKEN = "delivery-token";

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushDeliveryMetricsWorker
// ============================================================
package io.customer.messagingpush.processor;

public final class PushDeliveryMetricsWorker extends CoroutineWorker {
    public PushDeliveryMetricsWorker(Context p0, WorkerParameters p1) {
        p0.getClass();
        p1.getClass();
        new CoroutineWorker(p0, p1);
        return;
    }

    public Object doWork(nv0 p0) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new PushDeliveryMetricsWorker$doWork$1(this, p0);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2c;
        b.b(result);
      L_2c:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        vf3.getInputData();
        a.get("delivery-id");
        if (if-eqz("delivery-id")) goto L_48;
      L_48:
      L_49:
        vf3.getInputData();
        a.get("delivery-token");
        if (if-eqz("delivery-token")) goto L_5c;
      L_5c:
        if (if-eqz(0)) goto L_a6;
        0.length();
        if (if-nez(String.length(..))) goto L_65;
      L_65:
        if (if-eqz(HashMap.get(..))) goto L_a6;
        HashMap.get(..).length();
        if (if-nez(String.length(..))) goto L_6e;
      L_6e:
        DiGraphMessagingPushKt.getPushDeliveryTracker(SDKComponent.INSTANCE);
        label = 1;
        PushDeliveryTracker.trackMetric-BWLJW6A(HashMap.get(..), "Delivered", 0, new PushDeliveryMetricsWorker$doWork$1(..));
        if (if-ne(PushDeliveryTracker.trackMetric-BWLJW6A(..), CoroutineSingletons.d)) goto L_7f;
        return CoroutineSingletons.d;
      L_7f:
        if (if-nez(Result.e)) goto L_92;
        new Object();
        a = a.b;
        VarHandle.storeStoreFence();
        return new Object(..);
      L_92:
        Result.b(new Object(..));
        if (if-eqz(Result.b(..))) goto L_a0;
        new Object();
        return new Object(..);
      L_a0:
        new rf3();
        return new rf3(..);
      L_a6:
        new rf3();
        return new rf3(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushMessageProcessor
// ============================================================
package io.customer.messagingpush.processor;

public abstract class PushMessageProcessor {
    public static final PushMessageProcessor$Companion Companion = null;
    public static final int RECENT_MESSAGES_MAX_SIZE = 10;

    static <clinit>() {
        Companion = PushMessageProcessor$Companion.$$INSTANCE;
        return;
    }

    public abstract void processGCMMessageIntent(Intent p0) {
        // native or abstract
    }

    public abstract void processNotificationClick(Context p0, Intent p1) {
        // native or abstract
    }

    public abstract void processRemoteMessageDeliveredMetrics(String p0, String p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushMessageProcessorImpl
// ============================================================
package io.customer.messagingpush.processor;

public final class PushMessageProcessorImpl {
    private final DeepLinkUtil deepLinkUtil;
    private final PushDeliveryMetricsBackgroundScheduler deliveryMetricsScheduler;
    private final MessagingPushModuleConfig moduleConfig;
    private final PushNotificationLogger pushLogger;

    public PushMessageProcessorImpl(PushNotificationLogger p0, MessagingPushModuleConfig p1, DeepLinkUtil p2, PushDeliveryMetricsBackgroundScheduler p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        pushLogger = p0;
        moduleConfig = p1;
        deepLinkUtil = p2;
        deliveryMetricsScheduler = p3;
        return;
    }

    private final void handleNotificationClickIntent(Context p0, CustomerIOParsedPushPayload p1) {
        PushMessageProcessorImpl.trackNotificationClickMetrics(p1);
        PushMessageProcessorImpl.handleNotificationDeepLink(p0, p1);
        return;
    }

    private final void handleNotificationDeepLink(Context p0, CustomerIOParsedPushPayload p1) {
        moduleConfig.getPushClickBehavior();
        pushLogger.logHandlingNotificationDeepLink(p1, MessagingPushModuleConfig.getPushClickBehavior(..));
        p1.getDeepLink();
        if (if-eqz(CustomerIOParsedPushPayload.getDeepLink(..))) goto L_19;
        StringsKt.N(CustomerIOParsedPushPayload.getDeepLink(..));
        if (if-nez(StringsKt.N(..))) goto L_19;
      L_19:
      L_1a:
        moduleConfig.getNotificationCallback();
        if (if-eqz(MessagingPushModuleConfig.getNotificationCallback(..))) goto L_27;
        CustomerIOPushNotificationCallback.onNotificationClicked(p1, p0);
      L_27:
      L_28:
        if (if-eqz(0)) goto L_30;
        pushLogger.logDeepLinkHandledByCallback();
        return;
      L_30:
        if (if-eqz(0)) goto L_39;
        deepLinkUtil.createDeepLinkHostAppIntent(p0, 0);
      L_39:
      L_3a:
        if (if-nez(0)) goto L_4f;
        if (if-eqz(0)) goto L_44;
        deepLinkUtil.createDeepLinkExternalIntent(p0, 0);
      L_44:
        if (if-eqz(DeepLinkUtil.createDeepLinkExternalIntent(..))) goto L_4f;
        pushLogger.logDeepLinkHandledExternally();
        p0.startActivity(DeepLinkUtil.createDeepLinkExternalIntent(..));
        return;
      L_4f:
        deepLinkUtil.createDefaultHostAppIntent(p0);
        if (if-eqz(0)) goto L_60;
        pushLogger.logDeepLinkHandledByHostApp();
        pushLogger.startActivityForIntent(p0, 0, p1);
        return;
      L_60:
        if (if-eqz(pushLogger)) goto L_6b;
        pushLogger.logDeepLinkHandledDefaultHostAppLauncher();
        pushLogger.startActivityForIntent(p0, pushLogger, p1);
        return;
      L_6b:
        pushLogger.logDeepLinkWasNotHandled();
        return;
    }

    private final void startActivityForIntent(Context p0, Intent p1, CustomerIOParsedPushPayload p2) {
        p1.putExtra("CIO_NotificationPayloadExtras", p2);
        moduleConfig.getPushClickBehavior();
        Enum.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2d;
        if (if-eq(Enum.ordinal(..), 2)) goto L_24;
        if (if-ne(Enum.ordinal(..), 3)) goto L_20;
        p0.startActivity(p1);
        return;
      L_20:
        ra0.d();
        return;
      L_24:
        p1.setFlags(0x30000000);
        p0.startActivity(p1);
        return;
      L_2d:
        new Object();
        new ArrayList();
        d = new ArrayList(..);
        e = p0;
        VarHandle.storeStoreFence();
        p1.getComponent();
        if (if-nez(Intent.getComponent(..))) goto L_4c;
        p0.getPackageManager();
        p1.resolveActivity(Context.getPackageManager(..));
      L_4c:
        if (if-eqz(Intent.resolveActivity(..))) goto L_51;
        new Object(..).a(Intent.resolveActivity(..));
      L_51:
        new ArrayList(..).add(p1);
        new Object(..).b();
        return;
    }

    private final void trackDeliveredMetrics(String p0, String p1) {
        moduleConfig.getAutoTrackPushEvents();
        if (if-eqz(MessagingPushModuleConfig.getAutoTrackPushEvents(..))) goto L_23;
        pushLogger.logTrackingPushMessageDelivered(p0);
        deliveryMetricsScheduler.scheduleDeliveredPushMetricsReceipt(p0, p1);
        SDKComponent.INSTANCE.getEventBus();
        new Event$TrackPushMetricEvent(p0, Metric.Delivered, p1);
        SDKComponent.getEventBus(..).publish(new Event$TrackPushMetricEvent(..));
        return;
      L_23:
        new Event$TrackPushMetricEvent(..).logPushMetricsAutoTrackingDisabled();
        return;
    }

    private final void trackNotificationClickMetrics(CustomerIOParsedPushPayload p0) {
        moduleConfig.getAutoTrackPushEvents();
        if (if-eqz(MessagingPushModuleConfig.getAutoTrackPushEvents(..))) goto L_26;
        pushLogger.logTrackingPushMessageOpened(p0);
        SDKComponent.INSTANCE.getEventBus();
        p0.getCioDeliveryId();
        p0.getCioDeliveryToken();
        new Event$TrackPushMetricEvent(CustomerIOParsedPushPayload.getCioDeliveryId(..), Metric.Opened, CustomerIOParsedPushPayload.getCioDeliveryToken(..));
        SDKComponent.getEventBus(..).publish(new Event$TrackPushMetricEvent(..));
        return;
      L_26:
        SDKComponent.getEventBus(..).logPushMetricsAutoTrackingDisabled();
        return;
    }

    public final boolean getOrUpdateMessageAlreadyProcessed$messagingpush_release(String p0) {
        if (if-eqz(p0)) goto L_42;
        StringsKt.N(p0);
        if (if-eqz(StringsKt.N(..))) goto L_b;
      L_b:
        PushMessageProcessor.Companion.getRecentMessagesQueue();
        LinkedBlockingDeque.contains(p0);
        if (if-eqz(LinkedBlockingDeque.contains(..))) goto L_20;
        pushLogger.logReceivedDuplicatePushMessageDeliveryId(p0);
        return 1;
      L_20:
        pushLogger.getRecentMessagesQueue();
        LinkedBlockingDeque.size();
        if (if-lt(LinkedBlockingDeque.size(..), 10)) goto L_33;
        pushLogger.getRecentMessagesQueue();
        LinkedBlockingDeque.removeLast();
      L_33:
        pushLogger.getRecentMessagesQueue();
        LinkedBlockingDeque.addFirst(p0);
        pushLogger.logReceivedNewMessageWithDeliveryId(p0);
        return 0;
      L_42:
        pushLogger.logReceivedPushMessageWithEmptyDeliveryId();
        return pushLogger;
      L_49:
        throw pushLogger;
    }

    public void processGCMMessageIntent(Intent p0) {
        p0.getClass();
        p0.getExtras();
        if (if-eqz(Intent.getExtras(..))) goto L_11;
        Intent.getExtras(..).getString("CIO-Delivery-ID");
      L_11:
      L_12:
        if (if-eqz(Intent.getExtras(..))) goto L_1a;
        Intent.getExtras(..).getString("CIO-Delivery-Token");
      L_1a:
        if (if-eqz(0)) goto L_28;
        if (if-nez(BaseBundle.getString(..))) goto L_1f;
      L_1f:
        PushMessageProcessorImpl.getOrUpdateMessageAlreadyProcessed$messagingpush_release(0);
        if (if-nez(PushMessageProcessorImpl.getOrUpdateMessageAlreadyProcessed$messagingpush_release(..))) goto L_28;
        PushMessageProcessorImpl.trackDeliveredMetrics(0, BaseBundle.getString(..));
      L_28:
        return;
    }

    public void processNotificationClick(Context p0, Intent p1) {
        p0.getClass();
        p1.getClass();
        p1.getExtras();
        if (if-eqz(Intent.getExtras(..))) goto L_32;
        if (if-le(Build$VERSION.SDK_INT, 33)) goto L_22;
        Intent.getExtras(..).getParcelable("CIO_NotificationPayloadExtras", CustomerIOParsedPushPayload.class);
      L_22:
        Bundle.getParcelable(..).getParcelable("CIO_NotificationPayloadExtras");
        if (if-nez("CIO_NotificationPayloadExtras")) goto L_2b;
      L_2b:
      L_2c:
      L_2f:
      L_32:
        if (if-nez(Bundle.getParcelable(..))) goto L_41;
        new IllegalArgumentException("Payload is null, cannot handle notification intent");
        pushLogger.logFailedToHandlePushClick(new IllegalArgumentException(..));
      L_41:
        PushMessageProcessorImpl.handleNotificationClickIntent(pushLogger, "Payload is null, cannot handle notification intent");
      L_44:
      L_47:
        b.a(Unit.a);
      L_4d:
        Result.b(b.a(..));
        if (if-eqz(Result.b(..))) goto L_58;
        pushLogger.logFailedToHandlePushClick(Result.b(..));
      L_58:
        return;
    }

    public void processRemoteMessageDeliveredMetrics(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        PushMessageProcessorImpl.getOrUpdateMessageAlreadyProcessed$messagingpush_release(p0);
        if (if-nez(PushMessageProcessorImpl.getOrUpdateMessageAlreadyProcessed$messagingpush_release(..))) goto L_f;
        PushMessageProcessorImpl.trackDeliveredMetrics(p0, p1);
      L_f:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushDeliveryMetricsBackgroundScheduler$Companion
// ============================================================
package io.customer.messagingpush.processor;

public final class PushDeliveryMetricsBackgroundScheduler$Companion {
    private PushDeliveryMetricsBackgroundScheduler$Companion() {
        new Object();
        return;
    }

    public PushDeliveryMetricsBackgroundScheduler$Companion(DefaultConstructorMarker p0) {
        new PushDeliveryMetricsBackgroundScheduler$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushDeliveryMetricsWorker$doWork$1
// ============================================================
package io.customer.messagingpush.processor;

final class PushDeliveryMetricsWorker$doWork$1 extends ContinuationImpl {
    int label;
    Object result;
    final PushDeliveryMetricsWorker this$0;

    public PushDeliveryMetricsWorker$doWork$1(PushDeliveryMetricsWorker p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.doWork(this);
        return PushDeliveryMetricsWorker.doWork(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.processor.PushMessageProcessor$Companion
// ============================================================
package io.customer.messagingpush.processor;

public final class PushMessageProcessor$Companion {
    static final PushMessageProcessor$Companion $$INSTANCE = null;
    public static final int RECENT_MESSAGES_MAX_SIZE = 10;
    private static final LinkedBlockingDeque recentMessagesQueue;

    static <clinit>() {
        new PushMessageProcessor$Companion();
        $$INSTANCE = new PushMessageProcessor$Companion(..);
        new LinkedBlockingDeque(10);
        recentMessagesQueue = new LinkedBlockingDeque(..);
        return;
    }

    private PushMessageProcessor$Companion() {
        new Object();
        return;
    }

    public final LinkedBlockingDeque getRecentMessagesQueue() {
        return PushMessageProcessor$Companion.recentMessagesQueue;
    }

}

