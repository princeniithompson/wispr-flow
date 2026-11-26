// Package bundle: io.customer.messagingpush (22 classes)

// ============================================================
// CLASS: io.customer.messagingpush.AsyncPushDeliveryTracker
// ============================================================
package io.customer.messagingpush;

public final class AsyncPushDeliveryTracker {
    private final PushDeliveryTracker deliveryTracker;

    public AsyncPushDeliveryTracker(PushDeliveryTracker p0) {
        p0.getClass();
        new Object();
        deliveryTracker = p0;
        return;
    }

    public static final PushDeliveryTracker access$getDeliveryTracker$p(AsyncPushDeliveryTracker p0) {
        return deliveryTracker;
    }

    private final DispatchersProvider getDispatcher() {
        SDKComponent.INSTANCE.getDispatchersProvider();
        return SDKComponent.getDispatchersProvider(..);
    }

    public final void trackMetric(String p0, String p1, String p2) {
        xp5.w(p0, p1, p2);
        AsyncPushDeliveryTracker.getDispatcher();
        DispatchersProvider.getBackground();
        CoroutineScopeKt.a(DispatchersProvider.getBackground(..));
        new AsyncPushDeliveryTracker$trackMetric$1(this, p0, p1, p2, 0);
        BuildersKt.d(CoroutineScopeKt.a(..), 0, 0, new AsyncPushDeliveryTracker$trackMetric$1(..), 3);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOCloudMessagingReceiver
// ============================================================
package io.customer.messagingpush;

public final class CustomerIOCloudMessagingReceiver extends BroadcastReceiver {
    public CustomerIOCloudMessagingReceiver() {
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        p0.getClass();
        p1.getClass();
        p1.getExtras();
        if (if-eqz(Intent.getExtras(..))) goto L_1f;
        Intent.getExtras(..).isEmpty();
        if (if-eqz(BaseBundle.isEmpty(..))) goto L_13;
      L_13:
        SDKComponentExtKt.setupAndroidComponent(SDKComponent.INSTANCE, p0);
        DiGraphMessagingPushKt.getPushMessageProcessor(SDKComponent.INSTANCE);
        PushMessageProcessor.processGCMMessageIntent(p1);
      L_1f:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOFirebaseMessagingService
// ============================================================
package io.customer.messagingpush;

public class CustomerIOFirebaseMessagingService extends FirebaseMessagingService {
    public static final CustomerIOFirebaseMessagingService$Companion Companion;
    private static final EventBus eventBus;

    static <clinit>() {
        new CustomerIOFirebaseMessagingService$Companion(0);
        Companion = new CustomerIOFirebaseMessagingService$Companion(..);
        SDKComponent.INSTANCE.getEventBus();
        eventBus = SDKComponent.getEventBus(..);
        return;
    }

    public CustomerIOFirebaseMessagingService() {
        new FirebaseMessagingService();
        return;
    }

    public static final EventBus access$getEventBus$cp() {
        return CustomerIOFirebaseMessagingService.eventBus;
    }

    public static final boolean onMessageReceived(Context p0, d45 p1) {
        CustomerIOFirebaseMessagingService$Companion.onMessageReceived(p0, p1);
        return CustomerIOFirebaseMessagingService$Companion.onMessageReceived(..);
    }

    public static final boolean onMessageReceived(Context p0, d45 p1, boolean p2) {
        CustomerIOFirebaseMessagingService$Companion.onMessageReceived(p0, p1, p2);
        return CustomerIOFirebaseMessagingService$Companion.onMessageReceived(..);
    }

    public static final void onNewToken(Context p0, String p1) {
        CustomerIOFirebaseMessagingService$Companion.onNewToken(p0, p1);
        return;
    }

    public void onMessageReceived(d45 p0) {
        p0.getClass();
        CustomerIOFirebaseMessagingService$Companion.handleMessageReceived$default(CustomerIOFirebaseMessagingService.Companion, this, p0, 0, 4, 0);
        return;
    }

    public void onNewToken(String p0) {
        p0.getClass();
        CustomerIOFirebaseMessagingService$Companion.access$handleNewToken(CustomerIOFirebaseMessagingService.Companion, this, p0);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOPushNotificationHandler
// ============================================================
package io.customer.messagingpush;

public final class CustomerIOPushNotificationHandler {
    public static final String BODY_KEY = "body";
    public static final CustomerIOPushNotificationHandler$Companion Companion = null;
    public static final String DEEP_LINK_KEY = "link";
    private static final String FCM_METADATA_DEFAULT_NOTIFICATION_COLOR = "com.google.firebase.messaging.default_notification_color";
    private static final String FCM_METADATA_DEFAULT_NOTIFICATION_ICON = "com.google.firebase.messaging.default_notification_icon";
    public static final String IMAGE_KEY = "image";
    public static final String NOTIFICATION_REQUEST_CODE = "requestCode";
    public static final String TITLE_KEY = "title";
    private final y63 bundle$delegate;
    private final SDKComponent diGraph;
    private final NotificationChannelCreator notificationChannelCreator;
    private final PushNotificationLogger pushLogger;
    private final PushMessageProcessor pushMessageProcessor;
    private final d45 remoteMessage;

    static <clinit>() {
        new CustomerIOPushNotificationHandler$Companion(0);
        Companion = new CustomerIOPushNotificationHandler$Companion(..);
        return;
    }

    public CustomerIOPushNotificationHandler(PushMessageProcessor p0, d45 p1, NotificationChannelCreator p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        pushMessageProcessor = p0;
        remoteMessage = p1;
        notificationChannelCreator = p2;
        diGraph = SDKComponent.INSTANCE;
        DiGraphMessagingPushKt.getPushLogger(SDKComponent.INSTANCE);
        pushLogger = DiGraphMessagingPushKt.getPushLogger(..);
        new i5(21);
        e = new Object(..);
        VarHandle.storeStoreFence();
        a.b(new i5(..));
        bundle$delegate = a.b(..);
        return;
    }

    public static Bundle a(CustomerIOPushNotificationHandler p0) {
        CustomerIOPushNotificationHandler.bundle_delegate$lambda$1(p0);
        return CustomerIOPushNotificationHandler.bundle_delegate$lambda$1(..);
    }

    private final z34 addImage(String p0, z34 p1, String p2, Bitmap p3) {
        new CustomerIOPushNotificationHandler$addImage$1(p3, p2, p0, p1, 0);
        BuildersKt.e(EmptyCoroutineContext.d, new CustomerIOPushNotificationHandler$addImage$1(..));
        return BuildersKt.e(..);
    }

    public static z34 addImage$default(CustomerIOPushNotificationHandler p0, String p1, z34 p2, String p3, Bitmap p4, int p5, Object p6) {
        if (if-eqz(p5)) goto L_5;
      L_5:
        p0.addImage(p1, p2, p3, 0);
        return CustomerIOPushNotificationHandler.addImage(..);
    }

    private static final Bundle bundle_delegate$lambda$1(CustomerIOPushNotificationHandler p0) {
        new Bundle();
        remoteMessage.a();
        d45.a(..).getClass();
        d45.a(..).entrySet();
        lp.entrySet(..).iterator();
      L_18:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new Bundle(..).putString(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_34:
        return new Bundle(..);
    }

    private final Bundle getBundle() {
        bundle$delegate.getValue();
        return y63.getValue(..);
    }

    private final MessagingPushModuleConfig getModuleConfig() {
        DiGraphMessagingPushKt.getPushModuleConfig(diGraph);
        return DiGraphMessagingPushKt.getPushModuleConfig(..);
    }

    public static boolean handleMessage$default(CustomerIOPushNotificationHandler p0, Context p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.handleMessage(p1, 1);
        return CustomerIOPushNotificationHandler.handleMessage(..);
    }

    private final void handleNotification(Context p0, String p1, String p2) {
        pushLogger.logShowingPushNotification(remoteMessage);
        p0.getApplicationInfo();
        p0.getPackageManager();
        Context.getApplicationInfo(..).loadLabel(Context.getPackageManager(..));
        PackageItemInfo.loadLabel(..).toString();
        System.currentTimeMillis();
        Math.abs(System.currentTimeMillis(..));
        CustomerIOPushNotificationHandler.getBundle();
        BaseBundle.putInt("requestCode", Math.abs(..));
        ContextExtensionsKt.applicationMetaData(p0);
        remoteMessage.c();
        if (if-eqz(d45.c(..))) goto L_4b;
        if (if-eqz(v)) goto L_4b;
        ContextExtensionsKt.getDrawableByName(p0, v);
        if (if-eqz(ContextExtensionsKt.getDrawableByName(..))) goto L_4b;
      L_46:
        Integer.intValue();
      L_4b:
        if (if-eqz(ContextExtensionsKt.applicationMetaData(..))) goto L_54;
        ApplicationInfoExtensionsKt.getMetaDataResource(ContextExtensionsKt.applicationMetaData(..), "com.google.firebase.messaging.default_notification_icon");
      L_54:
      L_55:
        if (if-eqz(0)) goto L_58;
      L_58:
        p0.getApplicationInfo();
      L_5e:
        remoteMessage.c();
        if (if-eqz(d45.c(..))) goto L_72;
        if (if-eqz(A)) goto L_72;
        StringExtensionsKt.toColorOrNull(A);
        if (if-nez(StringExtensionsKt.toColorOrNull(..))) goto L_98;
      L_72:
        if (if-eqz(ContextExtensionsKt.applicationMetaData(..))) goto L_85;
        ApplicationInfoExtensionsKt.getMetaDataResource(ContextExtensionsKt.applicationMetaData(..), "com.google.firebase.messaging.default_notification_color");
        if (if-eqz(ApplicationInfoExtensionsKt.getMetaDataResource(..))) goto L_85;
        Number.intValue();
        ContextExtensionsKt.getColorOrNull(p0, Number.intValue(..));
      L_85:
      L_86:
        if (if-nez(0)) goto L_97;
        if (if-eqz(ContextExtensionsKt.applicationMetaData(..))) goto L_95;
        ApplicationInfoExtensionsKt.getMetaDataString(ContextExtensionsKt.applicationMetaData(..), "com.google.firebase.messaging.default_notification_color");
        if (if-eqz(ApplicationInfoExtensionsKt.getMetaDataString(..))) goto L_95;
        StringExtensionsKt.toColorOrNull(ApplicationInfoExtensionsKt.getMetaDataString(..));
      L_95:
      L_97:
      L_98:
        CustomerIOPushNotificationHandler.getBundle();
        BaseBundle.getString("title");
        if (if-nez(BaseBundle.getString(..))) goto L_b8;
        remoteMessage.c();
        if (if-eqz(d45.c(..))) goto L_b3;
      L_b3:
      L_b4:
        if (if-nez(0)) goto L_b8;
      L_b8:
      L_b9:
        CustomerIOPushNotificationHandler.getBundle();
        BaseBundle.getString("body");
        if (if-nez(BaseBundle.getString(..))) goto L_d8;
        remoteMessage.c();
        if (if-eqz(d45.c(..))) goto L_d2;
      L_d2:
      L_d3:
        if (if-nez(0)) goto L_d8;
      L_d8:
      L_da:
        p0.getSystemService("notification");
        Context.getSystemService(..).getClass();
        notificationChannelCreator.createNotificationChannelIfNeededAndReturnChannelId(p0, Object.toString(..), ContextExtensionsKt.applicationMetaData(..), Context.getSystemService(..));
        RingtoneManager.getDefaultUri(2);
        new z34(p0, NotificationChannelCreator.createNotificationChannelIfNeededAndReturnChannelId(..));
        icon = icon;
        z34.c(0);
        e = z34.c(..);
        z34.c(0);
        f = z34.c(..);
        new z34(..).d(16, 1);
        sound = RingtoneManager.getDefaultUri(..);
        audioStreamType = -1;
        y34.b();
        y34.c(y34.b(..), 4);
        y34.d(y34.c(..), 5);
        y34.a(y34.d(..));
        audioAttributes = y34.a(..);
        z34.c(Object.toString(..));
        tickerText = z34.c(..);
        new a44();
        z34.c(0);
        d = z34.c(..);
        new z34(..).e(new a44(..));
        if (if-eqz(0)) goto L_141;
        0.intValue();
        p = Number.intValue(..);
      L_141:
        CustomerIOPushNotificationHandler.getBundle();
        BaseBundle.getString("image");
        if (if-nez(BaseBundle.getString(..))) goto L_16c;
        remoteMessage.c();
        if (if-eqz(d45.c(..))) goto L_167;
        if (if-eqz(w)) goto L_160;
        Uri.parse(w);
      L_160:
      L_161:
        if (if-eqz(0)) goto L_167;
        0.toString();
      L_167:
      L_16c:
      L_16d:
        if (if-eqz(0)) goto L_17f;
        CustomerIOPushNotificationHandler.addImage$default(this, 0, new z34(..), 0, 0, 8, 0);
      L_179:
      L_17f:
      L_181:
        0.printStackTrace();
      L_185:
        CustomerIOPushNotificationHandler.getBundle();
        new Bundle(CustomerIOPushNotificationHandler.getBundle(..));
        CustomerIOPushNotificationHandler.getBundle();
        BaseBundle.getString("link");
        new CustomerIOParsedPushPayload(new Bundle(..), BaseBundle.getString(..), p1, p2, 0, 0);
        CustomerIOPushNotificationHandler.getModuleConfig();
        MessagingPushModuleConfig.getNotificationCallback();
        if (if-eqz(MessagingPushModuleConfig.getNotificationCallback(..))) goto L_1ae;
        CustomerIOPushNotificationCallback.onNotificationComposed(new CustomerIOParsedPushPayload(..), 0);
      L_1ae:
        CustomerIOPushNotificationHandler.createIntentForNotificationClick(p0, Math.abs(..), new CustomerIOParsedPushPayload(..));
        g = CustomerIOPushNotificationHandler.createIntentForNotificationClick(..);
        0.b();
        z34.b(..).getClass();
        Context.getSystemService(..).notify(Math.abs(..), z34.b(..));
        return;
    }

    public final PendingIntent createIntentForNotificationClick(Context p0, int p1, CustomerIOParsedPushPayload p2) {
        p0.getClass();
        p2.getClass();
        new Intent(p0, NotificationClickReceiverActivity.class);
        new Intent(..).putExtra("CIO_NotificationPayloadExtras", p2);
        PendingIntent.getActivity(p0, p1, new Intent(..), 0xc000000);
        PendingIntent.getActivity(..).getClass();
        return PendingIntent.getActivity(..);
    }

    public final boolean handleMessage(Context p0, boolean p1) {
        p0.getClass();
        pushLogger.logReceivedPushMessage(remoteMessage, p1);
        CustomerIOPushNotificationHandler.getBundle();
        BaseBundle.isEmpty();
        if (if-eqz(BaseBundle.isEmpty(..))) goto L_1b;
        pushLogger.logReceivedEmptyPushMessage();
        return 0;
      L_1b:
        pushLogger.getBundle();
        BaseBundle.getString("CIO-Delivery-ID");
        pushLogger.getBundle();
        BaseBundle.getString("CIO-Delivery-Token");
        if (if-eqz(BaseBundle.getString(..))) goto L_44;
        if (if-eqz(BaseBundle.getString(..))) goto L_44;
        pushLogger.logReceivedCioPushMessage();
        pushMessageProcessor.processRemoteMessageDeliveredMetrics(BaseBundle.getString(..), BaseBundle.getString(..));
        if (if-eqz(p1)) goto L_42;
        pushLogger.handleNotification(p0, BaseBundle.getString(..), BaseBundle.getString(..));
      L_42:
        return 1;
      L_44:
        pushLogger.logReceivedNonCioPushMessage();
        return pushMessageProcessor;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.MessagingPushModuleConfig
// ============================================================
package io.customer.messagingpush;

public final class MessagingPushModuleConfig {
    public static final MessagingPushModuleConfig$Companion Companion;
    private final boolean autoTrackPushEvents;
    private final CustomerIOPushNotificationCallback notificationCallback;
    private final PushClickBehavior pushClickBehavior;

    static <clinit>() {
        new MessagingPushModuleConfig$Companion(0);
        Companion = new MessagingPushModuleConfig$Companion(..);
        return;
    }

    private MessagingPushModuleConfig(boolean p0, CustomerIOPushNotificationCallback p1, PushClickBehavior p2) {
        new Object();
        autoTrackPushEvents = p0;
        notificationCallback = p1;
        pushClickBehavior = p2;
        return;
    }

    public MessagingPushModuleConfig(boolean p0, CustomerIOPushNotificationCallback p1, PushClickBehavior p2, DefaultConstructorMarker p3) {
        new MessagingPushModuleConfig(p0, p1, p2);
        return;
    }

    public final boolean getAutoTrackPushEvents() {
        return autoTrackPushEvents;
    }

    public final CustomerIOPushNotificationCallback getNotificationCallback() {
        return notificationCallback;
    }

    public final PushClickBehavior getPushClickBehavior() {
        return pushClickBehavior;
    }

    public String toString() {
        new StringBuilder("MessagingPushModuleConfig(autoTrackPushEvents=");
        new StringBuilder(..).append(autoTrackPushEvents);
        new StringBuilder(..).append(", notificationCallback=");
        new StringBuilder(..).append(notificationCallback);
        new StringBuilder(..).append(", pushClickBehavior=");
        new StringBuilder(..).append(pushClickBehavior);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM
// ============================================================
package io.customer.messagingpush;

public final class ModuleMessagingPushFCM {
    public static final ModuleMessagingPushFCM$Companion Companion = null;
    public static final String MODULE_NAME = "MessagingPushFCM";
    private final CustomerIOActivityLifecycleCallbacks activityLifecycleCallbacks;
    private final MessagingPushModuleConfig moduleConfig;
    private final PushTrackingUtil pushTrackingUtil;

    static <clinit>() {
        new ModuleMessagingPushFCM$Companion(0);
        Companion = new ModuleMessagingPushFCM$Companion(..);
        return;
    }

    public ModuleMessagingPushFCM() {
        new ModuleMessagingPushFCM(0, 1, 0);
        return;
    }

    public ModuleMessagingPushFCM(MessagingPushModuleConfig p0) {
        p0.getClass();
        new Object();
        moduleConfig = p0;
        DiGraphMessagingPushKt.getPushTrackingUtil(SDKComponent.INSTANCE);
        pushTrackingUtil = DiGraphMessagingPushKt.getPushTrackingUtil(..);
        SDKComponent.INSTANCE.getActivityLifecycleCallbacks();
        activityLifecycleCallbacks = SDKComponent.getActivityLifecycleCallbacks(..);
        return;
    }

    public ModuleMessagingPushFCM(MessagingPushModuleConfig p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_a;
        MessagingPushModuleConfig.Companion.default$messagingpush_release();
      L_a:
        new ModuleMessagingPushFCM(MessagingPushModuleConfig$Companion.default$messagingpush_release(..));
        return;
    }

    public static Unit a(String p0) {
        ModuleMessagingPushFCM.getCurrentFcmToken$lambda$1(p0);
        return ModuleMessagingPushFCM.getCurrentFcmToken$lambda$1(..);
    }

    public static final PushTrackingUtil access$getPushTrackingUtil$p(ModuleMessagingPushFCM p0) {
        return pushTrackingUtil;
    }

    private final void getCurrentFcmToken() {
        ModuleMessagingPushFCM.getFcmTokenProvider();
        new u73(23);
        DeviceTokenProvider.getCurrentToken(new u73(..));
        return;
    }

    private static final Unit getCurrentFcmToken$lambda$1(String p0) {
        if (if-eqz(p0)) goto L_10;
        SDKComponent.INSTANCE.getEventBus();
        new Event$RegisterDeviceTokenEvent(p0);
        SDKComponent.getEventBus(..).publish(new Event$RegisterDeviceTokenEvent(..));
      L_10:
        return Unit.a;
    }

    private final DeviceTokenProvider getFcmTokenProvider() {
        SDKComponent.INSTANCE.android();
        DiGraphMessagingPushKt.getFcmTokenProvider(SDKComponent.android(..));
        return DiGraphMessagingPushKt.getFcmTokenProvider(..);
    }

    private final void subscribeToLifecycleEvents() {
        new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1(this, 0);
        activityLifecycleCallbacks.subscribe(new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1(..));
        return;
    }

    public MessagingPushModuleConfig getModuleConfig() {
        return moduleConfig;
    }

    public CustomerIOModuleConfig getModuleConfig() {
        ModuleMessagingPushFCM.getModuleConfig();
        return ModuleMessagingPushFCM.getModuleConfig(..);
    }

    public String getModuleName() {
        return "MessagingPushFCM";
    }

    public void initialize() {
        ModuleMessagingPushFCM.getCurrentFcmToken();
        ModuleMessagingPushFCM.subscribeToLifecycleEvents();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.PushDeliveryTracker
// ============================================================
package io.customer.messagingpush;

public abstract class PushDeliveryTracker {
    public abstract Object trackMetric-BWLJW6A(String p0, String p1, String p2, nv0 p3) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.PushDeliveryTrackerImpl
// ============================================================
package io.customer.messagingpush;

public final class PushDeliveryTrackerImpl {
    public PushDeliveryTrackerImpl() {
        new Object();
        return;
    }

    private final CustomerIOHttpClient getHttpClient() {
        SDKComponentExtKt.getHttpClient(SDKComponent.INSTANCE);
        return SDKComponentExtKt.getHttpClient(..);
    }

    public Object trackMetric-BWLJW6A(String p0, String p1, String p2, nv0 p3) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new PushDeliveryTrackerImpl$trackMetric$1(this, p3);
      L_18:
        if (if-eqz(label)) goto L_32;
        if (if-ne(label, 1)) goto L_2b;
        b.b(result);
      L_2b:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_32:
        b.b(result);
        new JSONObject();
        new JSONObject(..).put("recipient", p0);
        p1.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new JSONObject(..).put("metric", String.toLowerCase(..));
        new JSONObject(..).put("deliveryId", p2);
        new JSONObject();
        new JSONObject(..).put("anonymousId", p2);
        new JSONObject(..).put("properties", new JSONObject(..));
        new JSONObject(..).put("event", "Report Delivery Event");
        xp5.q("Content-Type", "application/json; charset=utf-8");
        new JSONObject(..).toString();
        new HttpRequestParams("/track", xp5.q(..), JSONObject.toString(..));
        0.getHttpClient();
        label = 1;
        CustomerIOHttpClient.request-gIAlu-s(new HttpRequestParams(..), new PushDeliveryTrackerImpl$trackMetric$1(..));
        if (if-ne(CustomerIOHttpClient.request-gIAlu-s(..), CoroutineSingletons.d)) goto L_88;
        return CoroutineSingletons.d;
      L_88:
        if (if-nez(Result.e)) goto L_92;
      L_92:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.AsyncPushDeliveryTracker$trackMetric$1
// ============================================================
package io.customer.messagingpush;

final class AsyncPushDeliveryTracker$trackMetric$1 extends SuspendLambda {
    final String $deliveryId;
    final String $event;
    final String $token;
    int label;
    final AsyncPushDeliveryTracker this$0;

    public AsyncPushDeliveryTracker$trackMetric$1(AsyncPushDeliveryTracker p0, String p1, String p2, String p3, nv0 p4) {
        this$0 = p0;
        $token = p1;
        $event = p2;
        $deliveryId = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new AsyncPushDeliveryTracker$trackMetric$1(this$0, $token, $event, $deliveryId, p1);
        return new AsyncPushDeliveryTracker$trackMetric$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        AsyncPushDeliveryTracker$trackMetric$1.invoke(p0, p1);
        return AsyncPushDeliveryTracker$trackMetric$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        AsyncPushDeliveryTracker$trackMetric$1.create(p0, p1);
        AsyncPushDeliveryTracker$trackMetric$1.invokeSuspend(Unit.a);
        return AsyncPushDeliveryTracker$trackMetric$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_19;
        if (if-ne(label, 1)) goto L_12;
        b.b(p0);
        p0.getClass();
      L_12:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_19:
        b.b(p0);
        AsyncPushDeliveryTracker.access$getDeliveryTracker$p(this$0);
        label = 1;
        PushDeliveryTracker.trackMetric-BWLJW6A($token, $event, $deliveryId, 0);
        if (if-ne(PushDeliveryTracker.trackMetric-BWLJW6A(..), CoroutineSingletons.d)) goto L_31;
        return CoroutineSingletons.d;
      L_31:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOFirebaseMessagingService$Companion
// ============================================================
package io.customer.messagingpush;

public final class CustomerIOFirebaseMessagingService$Companion {
    private CustomerIOFirebaseMessagingService$Companion() {
        new Object();
        return;
    }

    public CustomerIOFirebaseMessagingService$Companion(DefaultConstructorMarker p0) {
        new CustomerIOFirebaseMessagingService$Companion();
        return;
    }

    public static final void access$handleNewToken(CustomerIOFirebaseMessagingService$Companion p0, Context p1, String p2) {
        p0.handleNewToken(p1, p2);
        return;
    }

    private final boolean handleMessageReceived(Context p0, d45 p1, boolean p2) {
        SDKComponentExtKt.setupAndroidComponent(SDKComponent.INSTANCE, p0);
        DiGraphMessagingPushKt.getPushMessageProcessor(SDKComponent.INSTANCE);
        new NotificationChannelCreator(0, 0, 3, 0);
        new CustomerIOPushNotificationHandler(DiGraphMessagingPushKt.getPushMessageProcessor(..), p1, new NotificationChannelCreator(..));
        CustomerIOPushNotificationHandler.handleMessage(p0, p2);
        return CustomerIOPushNotificationHandler.handleMessage(..);
    }

    public static boolean handleMessageReceived$default(CustomerIOFirebaseMessagingService$Companion p0, Context p1, d45 p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.handleMessageReceived(p1, p2, 1);
        return CustomerIOFirebaseMessagingService$Companion.handleMessageReceived(..);
    }

    private final void handleNewToken(Context p0, String p1) {
        SDKComponentExtKt.setupAndroidComponent(SDKComponent.INSTANCE, p0);
        CustomerIOFirebaseMessagingService.access$getEventBus$cp();
        new Event$RegisterDeviceTokenEvent(p1);
        EventBus.publish(new Event$RegisterDeviceTokenEvent(..));
        return;
    }

    public static boolean onMessageReceived$default(CustomerIOFirebaseMessagingService$Companion p0, Context p1, d45 p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        p0.onMessageReceived(p1, p2, 1);
        return CustomerIOFirebaseMessagingService$Companion.onMessageReceived(..);
    }

    public final boolean onMessageReceived(Context p0, d45 p1) {
        p0.getClass();
        p1.getClass();
        CustomerIOFirebaseMessagingService$Companion.onMessageReceived$default(this, p0, p1, 0, 4, 0);
        return CustomerIOFirebaseMessagingService$Companion.onMessageReceived$default(..);
    }

    public final boolean onMessageReceived(Context p0, d45 p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        CustomerIOFirebaseMessagingService$Companion.handleMessageReceived(p0, p1, p2);
        return CustomerIOFirebaseMessagingService$Companion.handleMessageReceived(..);
    }

    public final void onNewToken(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        CustomerIOFirebaseMessagingService$Companion.handleNewToken(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOPushNotificationHandler$Companion
// ============================================================
package io.customer.messagingpush;

public final class CustomerIOPushNotificationHandler$Companion {
    private CustomerIOPushNotificationHandler$Companion() {
        new Object();
        return;
    }

    public CustomerIOPushNotificationHandler$Companion(DefaultConstructorMarker p0) {
        new CustomerIOPushNotificationHandler$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOPushNotificationHandler$addImage$1
// ============================================================
package io.customer.messagingpush;

final class CustomerIOPushNotificationHandler$addImage$1 extends SuspendLambda {
    final String $body;
    final z34 $builder;
    final Bitmap $defaultLargeIcon;
    final String $imageUrl;
    Object L$0;
    int label;

    public CustomerIOPushNotificationHandler$addImage$1(Bitmap p0, String p1, String p2, z34 p3, nv0 p4) {
        $defaultLargeIcon = p0;
        $body = p1;
        $imageUrl = p2;
        $builder = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerIOPushNotificationHandler$addImage$1($defaultLargeIcon, $body, $imageUrl, $builder, p1);
        return new CustomerIOPushNotificationHandler$addImage$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerIOPushNotificationHandler$addImage$1.invoke(p0, p1);
        return CustomerIOPushNotificationHandler$addImage$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CustomerIOPushNotificationHandler$addImage$1.create(p0, p1);
        CustomerIOPushNotificationHandler$addImage$1.invokeSuspend(Unit.a);
        return CustomerIOPushNotificationHandler$addImage$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-eqz(label)) goto L_18;
        if (if-ne(label, 1)) goto L_12;
        b.b(p0);
      L_12:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_18:
        b.b(p0);
        new a44();
        if (if-nez($defaultLargeIcon)) goto L_26;
      L_26:
        new IconCompat(1);
        b = $defaultLargeIcon;
      L_2d:
        e = new IconCompat(..);
        f = 1;
        z34.c($body);
        b = z34.c(..);
        c = 1;
        new URL($imageUrl);
        new CustomerIOPushNotificationHandler$addImage$1$1(new URL(..), 0);
        L$0 = new a44(..);
        label = 1;
        BuildersKt.g(DefaultIoScheduler.e, new CustomerIOPushNotificationHandler$addImage$1$1(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(BuildersKt.g(..), L$0)) goto L_56;
        return L$0;
      L_56:
      L_58:
        if (if-eqz(BuildersKt.g(..))) goto L_7a;
        new a44(..).getClass();
        new IconCompat(1);
        b = BuildersKt.g(..);
        d = new IconCompat(..);
        $builder.getClass();
        new IconCompat(1);
        b = BuildersKt.g(..);
        h = new IconCompat(..);
        $builder.e(new a44(..));
        return $builder;
      L_7a:
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.CustomerIOPushNotificationHandler$addImage$1$1
// ============================================================
package io.customer.messagingpush;

final class CustomerIOPushNotificationHandler$addImage$1$1 extends SuspendLambda {
    final URL $url;
    int label;

    public CustomerIOPushNotificationHandler$addImage$1$1(URL p0, nv0 p1) {
        $url = p0;
        new SuspendLambda(2, p1);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new CustomerIOPushNotificationHandler$addImage$1$1($url, p1);
        return new CustomerIOPushNotificationHandler$addImage$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        CustomerIOPushNotificationHandler$addImage$1$1.invoke(p0, p1);
        return CustomerIOPushNotificationHandler$addImage$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        CustomerIOPushNotificationHandler$addImage$1$1.create(p0, p1);
        CustomerIOPushNotificationHandler$addImage$1$1.invokeSuspend(Unit.a);
        return CustomerIOPushNotificationHandler$addImage$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_16;
        b.b(p0);
        $url.openStream();
        BitmapFactory.decodeStream(URL.openStream(..));
        return BitmapFactory.decodeStream(..);
        return 0;
      L_16:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.MessagingPushModuleConfig$Builder
// ============================================================
package io.customer.messagingpush;

public final class MessagingPushModuleConfig$Builder {
    private boolean autoTrackPushEvents;
    private CustomerIOPushNotificationCallback notificationCallback;
    private PushClickBehavior pushClickBehavior;

    public MessagingPushModuleConfig$Builder() {
        new Object();
        autoTrackPushEvents = 1;
        pushClickBehavior = PushClickBehavior.ACTIVITY_PREVENT_RESTART;
        return;
    }

    public MessagingPushModuleConfig build() {
        new MessagingPushModuleConfig(autoTrackPushEvents, notificationCallback, pushClickBehavior, 0);
        return new MessagingPushModuleConfig(..);
    }

    public CustomerIOModuleConfig build() {
        MessagingPushModuleConfig$Builder.build();
        return MessagingPushModuleConfig$Builder.build(..);
    }

    public final MessagingPushModuleConfig$Builder setAutoTrackPushEvents(boolean p0) {
        autoTrackPushEvents = p0;
        return this;
    }

    public final MessagingPushModuleConfig$Builder setNotificationCallback(CustomerIOPushNotificationCallback p0) {
        p0.getClass();
        notificationCallback = p0;
        return this;
    }

    public final MessagingPushModuleConfig$Builder setPushClickBehavior(PushClickBehavior p0) {
        p0.getClass();
        pushClickBehavior = p0;
        return this;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.MessagingPushModuleConfig$Companion
// ============================================================
package io.customer.messagingpush;

public final class MessagingPushModuleConfig$Companion {
    private MessagingPushModuleConfig$Companion() {
        new Object();
        return;
    }

    public MessagingPushModuleConfig$Companion(DefaultConstructorMarker p0) {
        new MessagingPushModuleConfig$Companion();
        return;
    }

    public final MessagingPushModuleConfig default$messagingpush_release() {
        new MessagingPushModuleConfig$Builder();
        MessagingPushModuleConfig$Builder.build();
        return MessagingPushModuleConfig$Builder.build(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM$Companion
// ============================================================
package io.customer.messagingpush;

public final class ModuleMessagingPushFCM$Companion {
    private ModuleMessagingPushFCM$Companion() {
        new Object();
        return;
    }

    public ModuleMessagingPushFCM$Companion(DefaultConstructorMarker p0) {
        new ModuleMessagingPushFCM$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM$subscribeToLifecycleEvents$1
// ============================================================
package io.customer.messagingpush;

final class ModuleMessagingPushFCM$subscribeToLifecycleEvents$1 extends SuspendLambda {
    private Object L$0;
    Object L$1;
    int label;
    final ModuleMessagingPushFCM this$0;

    public ModuleMessagingPushFCM$subscribeToLifecycleEvents$1(ModuleMessagingPushFCM p0, nv0 p1) {
        this$0 = p0;
        new SuspendLambda(3, p1);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        ModuleMessagingPushFCM$subscribeToLifecycleEvents$1.invoke(p0, p1, p2);
        return ModuleMessagingPushFCM$subscribeToLifecycleEvents$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, SharedFlow p1, nv0 p2) {
        new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1(this$0, p2);
        L$0 = p0;
        L$1 = p1;
        ModuleMessagingPushFCM$subscribeToLifecycleEvents$1.invokeSuspend(Unit.a);
        return ModuleMessagingPushFCM$subscribeToLifecycleEvents$1.invokeSuspend(..);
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
        new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1(L$1);
        new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2(L$0, this$0);
        L$0 = 0;
        label = 1;
        Flow.collect(new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2(..), "call to 'resume' before 'invoke' with coroutine");
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_36;
        return CoroutineSingletons.d;
      L_36:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2
// ============================================================
package io.customer.messagingpush;

final class ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2 {
    final CoroutineScope $$this$subscribe;
    final ModuleMessagingPushFCM this$0;

    public ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2(CoroutineScope p0, ModuleMessagingPushFCM p1) {
        $$this$subscribe = p0;
        this$0 = p1;
        new Object();
        return;
    }

    public final Object emit(LifecycleStateChange p0, nv0 p1) {
        p0.getEvent();
        LifecycleStateChange.getEvent(..).ordinal();
        if (if-ne(Enum.ordinal(..), 1)) goto L_4d;
        p0.getActivity();
        LifecycleStateChange.getActivity(..).get();
        if (if-eqz(Reference.get(..))) goto L_40;
        Reference.get(..).getIntent();
        if (if-eqz(Activity.getIntent(..))) goto L_40;
        Activity.getIntent(..).getExtras();
        if (if-nez(Intent.getExtras(..))) goto L_2c;
      L_2c:
        this$0.getModuleConfig();
        MessagingPushModuleConfig.getAutoTrackPushEvents();
        if (if-eqz(MessagingPushModuleConfig.getAutoTrackPushEvents(..))) goto L_3d;
        ModuleMessagingPushFCM.access$getPushTrackingUtil$p(this$0);
        PushTrackingUtil.parseLaunchedActivityForTracking(Intent.getExtras(..));
      L_3d:
      L_40:
        return Unit.a;
        b.a(Unit.a);
      L_4a:
        Result.a(b.a(..));
      L_4d:
        return Unit.a;
    }

    public Object emit(Object p0, nv0 p1) {
        ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2.emit(p0, p1);
        return ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$2.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1
// ============================================================
package io.customer.messagingpush;

public final class ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1 {
    final Flow $this_unsafeTransform$inlined;

    public ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1(Flow p0) {
        $this_unsafeTransform$inlined = p0;
        new Object();
        return;
    }

    public Object collect(FlowCollector p0, nv0 p1) {
        new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2(p0);
        $this_unsafeTransform$inlined.collect(new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2(..), p1);
        if (if-ne(Flow.collect(..), CoroutineSingletons.d)) goto L_10;
        return Flow.collect(..);
      L_10:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2
// ============================================================
package io.customer.messagingpush;

public final class ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2 {
    final FlowCollector $this_unsafeFlow;

    public ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2(FlowCollector p0) {
        $this_unsafeFlow = p0;
        new Object();
        return;
    }

    public final Object emit(Object p0, nv0 p1) {
        if (if-eqz(v0)) goto L_13;
        if (if-eqz(v3)) goto L_13;
        label = label;
      L_13:
        new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2$1(this, p1);
      L_18:
        if (if-eqz(label)) goto L_2e;
        if (if-ne(label, 1)) goto L_27;
        b.b(result);
      L_27:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
      L_2e:
        b.b(result);
        p0.getEvent();
        if (if-ne(LifecycleStateChange.getEvent(..), Lifecycle$Event.ON_CREATE)) goto L_47;
        label = 1;
        $this_unsafeFlow.emit(p0, new ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2$1(..));
        if (if-ne(FlowCollector.emit(..), CoroutineSingletons.d)) goto L_47;
        return CoroutineSingletons.d;
      L_47:
        return Unit.a;
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2$1
// ============================================================
package io.customer.messagingpush;

public final class ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2 this$0;

    public ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2$1(ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2 p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.emit(0, this);
        return ModuleMessagingPushFCM$subscribeToLifecycleEvents$1$invokeSuspend$$inlined$filter$1$2.emit(..);
    }

}


// ============================================================
// CLASS: io.customer.messagingpush.PushDeliveryTrackerImpl$trackMetric$1
// ============================================================
package io.customer.messagingpush;

final class PushDeliveryTrackerImpl$trackMetric$1 extends ContinuationImpl {
    int label;
    Object result;
    final PushDeliveryTrackerImpl this$0;

    public PushDeliveryTrackerImpl$trackMetric$1(PushDeliveryTrackerImpl p0, nv0 p1) {
        this$0 = p0;
        new ContinuationImpl(p1);
        return;
    }

    public final Object invokeSuspend(Object p0) {
        result = p0;
        label = label;
        this$0.trackMetric-BWLJW6A(0, 0, 0, this);
        if (if-ne(PushDeliveryTrackerImpl.trackMetric-BWLJW6A(..), CoroutineSingletons.d)) goto L_15;
        return PushDeliveryTrackerImpl.trackMetric-BWLJW6A(..);
      L_15:
        Result.a(PushDeliveryTrackerImpl.trackMetric-BWLJW6A(..));
        return Result.a(..);
    }

}

