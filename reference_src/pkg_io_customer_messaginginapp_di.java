// Package bundle: io.customer.messaginginapp.di (1 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.di.DIGraphMessagingInAppKt
// ============================================================
package io.customer.messaginginapp.di;

public final class DIGraphMessagingInAppKt {
    public static final AnonymousMessageManager getAnonymousMessageManager(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        AnonymousMessageManager.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_45;
        p0.getSingletons();
        AnonymousMessageManager.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_3f;
        new AnonymousMessageManagerImpl();
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new AnonymousMessageManagerImpl(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3b;
      L_3b:
      L_3f:
        return ConcurrentMap.putIfAbsent(..);
      L_43:
        throw ConcurrentMap.putIfAbsent(..);
      L_45:
        return DiGraph.getSingletons(..);
    }

    public static final ConcurrentHashMap getGistCustomAttributes(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        ConcurrentHashMap.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_45;
        p0.getSingletons();
        ConcurrentHashMap.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_3f;
        new ConcurrentHashMap();
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new ConcurrentHashMap(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3b;
      L_3b:
      L_3f:
        return ConcurrentMap.putIfAbsent(..);
      L_43:
        throw ConcurrentMap.putIfAbsent(..);
      L_45:
        return DiGraph.getSingletons(..);
    }

    public static final GistProvider getGistProvider(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        GistProvider.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_5e;
        p0.getSingletons();
        GistProvider.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_58;
        DIGraphMessagingInAppKt.getInAppModuleConfig(p0);
        MessagingInAppModuleConfig.getSiteId();
        DIGraphMessagingInAppKt.getInAppModuleConfig(p0);
        MessagingInAppModuleConfig.getRegion();
        Region.getCode();
        new GistSdk(MessagingInAppModuleConfig.getSiteId(..), Region.getCode(..), 0, 4, 0);
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new GistSdk(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_53;
      L_53:
      L_58:
        return ConcurrentMap.putIfAbsent(..);
      L_5c:
        throw Class.getName(..);
      L_5e:
        return Class.getName(..);
    }

    public static final GistQueue getGistQueue(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        GistQueue.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_45;
        p0.getSingletons();
        GistQueue.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_3f;
        new Queue();
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new Queue(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3b;
      L_3b:
      L_3f:
        return ConcurrentMap.putIfAbsent(..);
      L_43:
        throw ConcurrentMap.putIfAbsent(..);
      L_45:
        return DiGraph.getSingletons(..);
    }

    public static final GistSdk getGistSdk(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        GistSdk.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_5e;
        p0.getSingletons();
        GistSdk.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_58;
        DIGraphMessagingInAppKt.getInAppModuleConfig(p0);
        MessagingInAppModuleConfig.getSiteId();
        DIGraphMessagingInAppKt.getInAppModuleConfig(p0);
        MessagingInAppModuleConfig.getRegion();
        Region.getCode();
        new GistSdk(MessagingInAppModuleConfig.getSiteId(..), Region.getCode(..), 0, 4, 0);
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new GistSdk(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_53;
      L_53:
      L_58:
        return ConcurrentMap.putIfAbsent(..);
      L_5c:
        throw Class.getName(..);
      L_5e:
        return Class.getName(..);
    }

    public static final HeartbeatTimer getHeartbeatTimer(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        HeartbeatTimer.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_51;
        p0.getSingletons();
        HeartbeatTimer.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_4b;
        DIGraphMessagingInAppKt.getInAppSseLogger(p0);
        p0.getScopeProvider();
        SDKComponent.getScopeProvider(..).getInAppLifecycleScope();
        new HeartbeatTimer(DIGraphMessagingInAppKt.getInAppSseLogger(..), ScopeProvider.getInAppLifecycleScope(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new HeartbeatTimer(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_47;
      L_47:
      L_4b:
        return ConcurrentMap.putIfAbsent(..);
      L_4f:
        throw ConcurrentMap.putIfAbsent(..);
      L_51:
        return DiGraph.getSingletons(..);
    }

    public static final ModuleMessagingInApp getInAppMessaging(SDKComponent p0) {
        p0.getClass();
        ModuleMessagingInApp.Companion.instance();
        return ModuleMessagingInApp$Companion.instance(..);
    }

    public static final InAppMessagingManager getInAppMessagingManager(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        InAppMessagingManager.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_49;
        p0.getSingletons();
        InAppMessagingManager.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_43;
        DIGraphMessagingInAppKt.getInAppMessaging(p0);
        new InAppMessagingManager(DIGraphMessagingInAppKt.getInAppMessaging(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new InAppMessagingManager(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3f;
      L_3f:
      L_43:
        return ConcurrentMap.putIfAbsent(..);
      L_47:
        throw ConcurrentMap.putIfAbsent(..);
      L_49:
        return DiGraph.getSingletons(..);
    }

    public static final MessagingInAppModuleConfig getInAppModuleConfig(SDKComponent p0) {
        p0.getClass();
        DIGraphMessagingInAppKt.getInAppMessaging(p0);
        ModuleMessagingInApp.getModuleConfig();
        return ModuleMessagingInApp.getModuleConfig(..);
    }

    public static final InAppPreferenceStore getInAppPreferenceStore(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        InAppPreferenceStore.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_4d;
        p0.getSingletons();
        InAppPreferenceStore.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_47;
        p0.android();
        SDKComponent.android(..).getApplicationContext();
        new InAppPreferenceStoreImpl(AndroidSDKComponent.getApplicationContext(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new InAppPreferenceStoreImpl(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_43;
      L_43:
      L_47:
        return ConcurrentMap.putIfAbsent(..);
      L_4b:
        throw ConcurrentMap.putIfAbsent(..);
      L_4d:
        return DiGraph.getSingletons(..);
    }

    public static final InAppSseLogger getInAppSseLogger(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        InAppSseLogger.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_49;
        p0.getSingletons();
        InAppSseLogger.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_43;
        p0.getLogger();
        new InAppSseLogger(SDKComponent.getLogger(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new InAppSseLogger(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_3f;
      L_3f:
      L_43:
        return ConcurrentMap.putIfAbsent(..);
      L_47:
        throw ConcurrentMap.putIfAbsent(..);
      L_49:
        return DiGraph.getSingletons(..);
    }

    public static final ModalMessageParser getModalMessageParser(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        ModalMessageParser.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_57;
        p0.getSingletons();
        ModalMessageParser.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_51;
        p0.getLogger();
        p0.getDispatchersProvider();
        new a();
        new ModalMessageGsonParser(new a(..));
        new ModalMessageParserDefault(SDKComponent.getLogger(..), SDKComponent.getDispatchersProvider(..), new ModalMessageGsonParser(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new ModalMessageParserDefault(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_4d;
      L_4d:
      L_51:
        return ConcurrentMap.putIfAbsent(..);
      L_55:
        throw ConcurrentMap.putIfAbsent(..);
      L_57:
        return DiGraph.getSingletons(..);
    }

    public static final NotificationInbox getNotificationInbox(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        NotificationInbox.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_59;
        p0.getSingletons();
        NotificationInbox.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_53;
        p0.getLogger();
        p0.getScopeProvider();
        SDKComponent.getScopeProvider(..).getInAppLifecycleScope();
        p0.getDispatchersProvider();
        DIGraphMessagingInAppKt.getInAppMessagingManager(p0);
        new NotificationInbox(SDKComponent.getLogger(..), ScopeProvider.getInAppLifecycleScope(..), SDKComponent.getDispatchersProvider(..), DIGraphMessagingInAppKt.getInAppMessagingManager(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new NotificationInbox(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_4f;
      L_4f:
      L_53:
        return ConcurrentMap.putIfAbsent(..);
      L_57:
        throw ConcurrentMap.putIfAbsent(..);
      L_59:
        return DiGraph.getSingletons(..);
    }

    public static final SseConnectionManager getSseConnectionManager(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        SseConnectionManager.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_67;
        p0.getSingletons();
        SseConnectionManager.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_61;
        DIGraphMessagingInAppKt.getInAppSseLogger(p0);
        DIGraphMessagingInAppKt.getSseService(p0);
        DIGraphMessagingInAppKt.getSseDataParser(p0);
        DIGraphMessagingInAppKt.getInAppMessagingManager(p0);
        DIGraphMessagingInAppKt.getHeartbeatTimer(p0);
        DIGraphMessagingInAppKt.getSseRetryHelper(p0);
        p0.getScopeProvider();
        SDKComponent.getScopeProvider(..).getInAppLifecycleScope();
        new SseConnectionManager(DIGraphMessagingInAppKt.getInAppSseLogger(..), DIGraphMessagingInAppKt.getSseService(..), DIGraphMessagingInAppKt.getSseDataParser(..), DIGraphMessagingInAppKt.getInAppMessagingManager(..), DIGraphMessagingInAppKt.getHeartbeatTimer(..), DIGraphMessagingInAppKt.getSseRetryHelper(..), ScopeProvider.getInAppLifecycleScope(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new SseConnectionManager(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_5c;
      L_5c:
      L_61:
        return ConcurrentMap.putIfAbsent(..);
      L_65:
        throw Class.getName(..);
      L_67:
        return Class.getName(..);
    }

    public static final SseDataParser getSseDataParser(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        SseDataParser.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_4e;
        p0.getSingletons();
        SseDataParser.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_48;
        DIGraphMessagingInAppKt.getInAppSseLogger(p0);
        new a();
        new SseDataParser(DIGraphMessagingInAppKt.getInAppSseLogger(..), new a(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new SseDataParser(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_44;
      L_44:
      L_48:
        return ConcurrentMap.putIfAbsent(..);
      L_4c:
        throw ConcurrentMap.putIfAbsent(..);
      L_4e:
        return DiGraph.getSingletons(..);
    }

    public static final SseLifecycleManager getSseLifecycleManager(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        SseLifecycleManager.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_5f;
        p0.getSingletons();
        SseLifecycleManager.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_59;
        DIGraphMessagingInAppKt.getInAppMessagingManager(p0);
        DIGraphMessagingInAppKt.getSseConnectionManager(p0);
        DIGraphMessagingInAppKt.getInAppSseLogger(p0);
        DIGraphMessagingInAppKt.getGistQueue(p0);
        new SseLifecycleManager(DIGraphMessagingInAppKt.getInAppMessagingManager(..), ProcessLifecycleOwner.L, DIGraphMessagingInAppKt.getSseConnectionManager(..), DIGraphMessagingInAppKt.getInAppSseLogger(..), DIGraphMessagingInAppKt.getGistQueue(..), 0, 32, 0);
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new SseLifecycleManager(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_54;
      L_54:
      L_59:
        return ConcurrentMap.putIfAbsent(..);
      L_5d:
        throw Class.getName(..);
      L_5f:
        return Class.getName(..);
    }

    public static final SseRetryHelper getSseRetryHelper(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        SseRetryHelper.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_51;
        p0.getSingletons();
        SseRetryHelper.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_4b;
        DIGraphMessagingInAppKt.getInAppSseLogger(p0);
        p0.getScopeProvider();
        SDKComponent.getScopeProvider(..).getInAppLifecycleScope();
        new SseRetryHelper(DIGraphMessagingInAppKt.getInAppSseLogger(..), ScopeProvider.getInAppLifecycleScope(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new SseRetryHelper(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_47;
      L_47:
      L_4b:
        return ConcurrentMap.putIfAbsent(..);
      L_4f:
        throw ConcurrentMap.putIfAbsent(..);
      L_51:
        return DiGraph.getSingletons(..);
    }

    public static final SseService getSseService(SDKComponent p0) {
        p0.getClass();
        p0.getOverrides();
        SseService.class.getName();
        DiGraph.getOverrides(..).get(Class.getName(..));
        if (if-nez(Class.getName(..))) goto L_16;
      L_16:
        if (if-nez(0)) goto L_4d;
        p0.getSingletons();
        SseService.class.getName();
        p0.getSingletons();
        DiGraph.getSingletons(..).get(Class.getName(..));
        if (if-nez(Map.get(..))) goto L_47;
        DIGraphMessagingInAppKt.getInAppSseLogger(p0);
        DIGraphMessagingInAppKt.getInAppMessagingManager(p0);
        new SseService(DIGraphMessagingInAppKt.getInAppSseLogger(..), DIGraphMessagingInAppKt.getInAppMessagingManager(..));
        DiGraph.getSingletons(..).putIfAbsent(Class.getName(..), new SseService(..));
        if (if-nez(ConcurrentMap.putIfAbsent(..))) goto L_43;
      L_43:
      L_47:
        return ConcurrentMap.putIfAbsent(..);
      L_4b:
        throw ConcurrentMap.putIfAbsent(..);
      L_4d:
        return DiGraph.getSingletons(..);
    }

    public static final ModuleMessagingInApp inAppMessaging(CustomerIOInstance p0) {
        p0.getClass();
        DIGraphMessagingInAppKt.getInAppMessaging(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getInAppMessaging(..);
    }

}

