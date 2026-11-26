// Package bundle: io.customer.messagingpush.di (1 classes)

// ============================================================
// CLASS: io.customer.messagingpush.di.DiGraphMessagingPushKt
// ============================================================
package io.customer.messagingpush.di;

public final class DiGraphMessagingPushKt {
    private static final s82 _get_fcmTokenProvider_$lambda$2$lambda$0() {
        return s82.d;
    }

    private static final FirebaseMessaging _get_fcmTokenProvider_$lambda$2$lambda$1() {
        nv1.b();
        FirebaseMessaging.getInstance(nv1.b(..));
        return FirebaseMessaging.getInstance(..);
        throw FirebaseMessaging.getInstance(..);
    }

    public static s82 a() {
        DiGraphMessagingPushKt._get_fcmTokenProvider_$lambda$2$lambda$0();
        return DiGraphMessagingPushKt._get_fcmTokenProvider_$lambda$2$lambda$0(..);
    }

    public static FirebaseMessaging b() {
        DiGraphMessagingPushKt._get_fcmTokenProvider_$lambda$2$lambda$1();
        return DiGraphMessagingPushKt._get_fcmTokenProvider_$lambda$2$lambda$1(..);
    }

    public static final AsyncPushDeliveryTracker getAsyncPushDeliveryTracker(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        AsyncPushDeliveryTracker.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_49;
        p0.getSingletons();
        AsyncPushDeliveryTracker.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_43;
        DiGraphMessagingPushKt.getPushDeliveryTracker(p0);
        new AsyncPushDeliveryTracker(DiGraphMessagingPushKt.getPushDeliveryTracker(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new AsyncPushDeliveryTracker(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3f;
      L_3f:
      L_43:
        return ConcurrentMap.putIfAbsent(..);
      L_47:
        throw ConcurrentMap.putIfAbsent(..);
      L_49:
        return DiGraph.getSingletons(..);
    }

    public static final DeepLinkUtil getDeepLinkUtil(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        DeepLinkUtil.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_27;
        p0.getLogger();
        DiGraphMessagingPushKt.getPushModuleConfig(p0);
        new DeepLinkUtilImpl(SDKComponent.getLogger(..), DiGraphMessagingPushKt.getPushModuleConfig(..));
      L_27:
        return new DeepLinkUtilImpl(..);
    }

    public static final PushDeliveryMetricsBackgroundScheduler getDeliveryMetricsScheduler(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        Class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_4d;
        p0.getSingletons();
        Class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_47;
        SDKComponentExtKt.getWorkManagerProvider(p0);
        DiGraphMessagingPushKt.getAsyncPushDeliveryTracker(p0);
        new PushDeliveryMetricsBackgroundScheduler(SDKComponentExtKt.getWorkManagerProvider(..), DiGraphMessagingPushKt.getAsyncPushDeliveryTracker(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new PushDeliveryMetricsBackgroundScheduler(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_43;
      L_43:
      L_47:
        return ConcurrentMap.putIfAbsent(..);
      L_4b:
        throw ConcurrentMap.putIfAbsent(..);
      L_4d:
        return DiGraph.getSingletons(..);
    }

    public static final DeviceTokenProvider getFcmTokenProvider(AndroidSDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        DeviceTokenProvider.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_35;
        p0.getApplicationContext();
        new tb1(0);
        new tb1(1);
        DiGraphMessagingPushKt.getPushLogger(SDKComponent.INSTANCE);
        new FCMTokenProviderImpl(AndroidSDKComponent.getApplicationContext(..), new tb1(..), new tb1(..), DiGraphMessagingPushKt.getPushLogger(..));
      L_35:
        return new FCMTokenProviderImpl(..);
    }

    public static final PushDeliveryTracker getPushDeliveryTracker(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        PushDeliveryTracker.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_45;
        p0.getSingletons();
        PushDeliveryTracker.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_3f;
        new PushDeliveryTrackerImpl();
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new PushDeliveryTrackerImpl(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3b;
      L_3b:
      L_3f:
        return ConcurrentMap.putIfAbsent(..);
      L_43:
        throw ConcurrentMap.putIfAbsent(..);
      L_45:
        return DiGraph.getSingletons(..);
    }

    public static final PushNotificationLogger getPushLogger(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        PushNotificationLogger.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_49;
        p0.getSingletons();
        PushNotificationLogger.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_43;
        p0.getLogger();
        new PushNotificationLogger(SDKComponent.getLogger(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new PushNotificationLogger(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3f;
      L_3f:
      L_43:
        return ConcurrentMap.putIfAbsent(..);
      L_47:
        throw ConcurrentMap.putIfAbsent(..);
      L_49:
        return DiGraph.getSingletons(..);
    }

    public static final PushMessageProcessor getPushMessageProcessor(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        PushMessageProcessor.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_55;
        p0.getSingletons();
        PushMessageProcessor.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_4f;
        DiGraphMessagingPushKt.getPushLogger(p0);
        DiGraphMessagingPushKt.getPushModuleConfig(p0);
        DiGraphMessagingPushKt.getDeepLinkUtil(p0);
        DiGraphMessagingPushKt.getDeliveryMetricsScheduler(p0);
        new PushMessageProcessorImpl(DiGraphMessagingPushKt.getPushLogger(..), DiGraphMessagingPushKt.getPushModuleConfig(..), DiGraphMessagingPushKt.getDeepLinkUtil(..), DiGraphMessagingPushKt.getDeliveryMetricsScheduler(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new PushMessageProcessorImpl(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_4b;
      L_4b:
      L_4f:
        return ConcurrentMap.putIfAbsent(..);
      L_53:
        throw ConcurrentMap.putIfAbsent(..);
      L_55:
        return DiGraph.getSingletons(..);
    }

    public static final MessagingPushModuleConfig getPushModuleConfig(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        MessagingPushModuleConfig.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_17;
      L_17:
        if (if-nez(0)) goto L_40;
        p0.getModules();
        SDKComponent.getModules(..).get("MessagingPushFCM");
        if (if-eqz(Map.get(..))) goto L_2e;
        Map.get(..).getModuleConfig();
      L_2e:
      L_2f:
        if (if-eqz("MessagingPushFCM")) goto L_36;
      L_36:
        if (if-nez(0)) goto L_3f;
        MessagingPushModuleConfig.Companion.default$messagingpush_release();
        return MessagingPushModuleConfig$Companion.default$messagingpush_release(..);
      L_3f:
        return 0;
      L_40:
        return "MessagingPushFCM";
    }

    public static final PushTrackingUtil getPushTrackingUtil(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        PushTrackingUtil.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_1f;
        new PushTrackingUtilImpl();
      L_1f:
        return new PushTrackingUtilImpl(..);
    }

    public static void getPushTrackingUtil$annotations(SDKComponent p0) {
        return;
    }

}

