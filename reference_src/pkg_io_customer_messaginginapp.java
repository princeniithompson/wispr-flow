// Package bundle: io.customer.messaginginapp (7 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.MessagingInAppModuleConfig
// ============================================================
package io.customer.messaginginapp;

public final class MessagingInAppModuleConfig {
    private final InAppEventListener eventListener;
    private final Region region;
    private final String siteId;

    private MessagingInAppModuleConfig(String p0, Region p1, InAppEventListener p2) {
        new Object();
        siteId = p0;
        region = p1;
        eventListener = p2;
        return;
    }

    public MessagingInAppModuleConfig(String p0, Region p1, InAppEventListener p2, DefaultConstructorMarker p3) {
        new MessagingInAppModuleConfig(p0, p1, p2);
        return;
    }

    public final InAppEventListener getEventListener() {
        return eventListener;
    }

    public final Region getRegion() {
        return region;
    }

    public final String getSiteId() {
        return siteId;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ModuleMessagingInApp
// ============================================================
package io.customer.messaginginapp;

public final class ModuleMessagingInApp {
    public static final ModuleMessagingInApp$Companion Companion = null;
    public static final String MODULE_NAME = "MessagingInApp";
    private final EventBus eventBus;
    private final Logger logger;
    private final MessagingInAppModuleConfig moduleConfig;
    private final String moduleName;

    static <clinit>() {
        new ModuleMessagingInApp$Companion(0);
        Companion = new ModuleMessagingInApp$Companion(..);
        return;
    }

    public ModuleMessagingInApp(MessagingInAppModuleConfig p0) {
        p0.getClass();
        new Object();
        moduleName = "MessagingInApp";
        moduleConfig = p0;
        SDKComponent.INSTANCE.getEventBus();
        eventBus = SDKComponent.getEventBus(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        return;
    }

    public static Unit a(ModuleMessagingInApp p0, Event$ScreenViewedEvent p1) {
        ModuleMessagingInApp.setupHooks$lambda$0(p0, p1);
        return ModuleMessagingInApp.setupHooks$lambda$0(..);
    }

    public static Unit b(ModuleMessagingInApp p0, Event$UserChangedEvent p1) {
        ModuleMessagingInApp.setupHooks$lambda$1(p0, p1);
        return ModuleMessagingInApp.setupHooks$lambda$1(..);
    }

    public static Unit c(ModuleMessagingInApp p0, Event$ResetEvent p1) {
        ModuleMessagingInApp.setupHooks$lambda$2(p0, p1);
        return ModuleMessagingInApp.setupHooks$lambda$2(..);
    }

    private final void clearCustomAttributes() {
        DIGraphMessagingInAppKt.getGistCustomAttributes(SDKComponent.INSTANCE);
        ConcurrentHashMap.clear();
        return;
    }

    private final GistProvider getGistProvider() {
        DIGraphMessagingInAppKt.getGistProvider(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getGistProvider(..);
    }

    public static final ModuleMessagingInApp instance() {
        ModuleMessagingInApp.Companion.instance();
        return ModuleMessagingInApp$Companion.instance(..);
    }

    private final void removeCustomAttribute(String p0) {
        DIGraphMessagingInAppKt.getGistCustomAttributes(SDKComponent.INSTANCE);
        ConcurrentHashMap.remove(p0);
        return;
    }

    private final void setCustomAttribute(String p0, Object p1) {
        DIGraphMessagingInAppKt.getGistCustomAttributes(SDKComponent.INSTANCE);
        Map.put(p0, p1);
        return;
    }

    private final void setupHooks() {
        new jv3(0);
        e = this;
        VarHandle.storeStoreFence();
        f35.a.getOrCreateKotlinClass(Event$ScreenViewedEvent.class);
        new ModuleMessagingInApp$setupHooks$$inlined$subscribe$1(new jv3(..));
        eventBus.subscribe(g35.getOrCreateKotlinClass(..), new ModuleMessagingInApp$setupHooks$$inlined$subscribe$1(..));
        new jv3(1);
        e = this;
        VarHandle.storeStoreFence();
        f35.a.getOrCreateKotlinClass(Event$UserChangedEvent.class);
        new ModuleMessagingInApp$setupHooks$$inlined$subscribe$2(new jv3(..));
        eventBus.subscribe(g35.getOrCreateKotlinClass(..), new ModuleMessagingInApp$setupHooks$$inlined$subscribe$2(..));
        new jv3(2);
        e = this;
        VarHandle.storeStoreFence();
        f35.a.getOrCreateKotlinClass(Event$ResetEvent.class);
        new ModuleMessagingInApp$setupHooks$$inlined$subscribe$3(new jv3(..));
        eventBus.subscribe(g35.getOrCreateKotlinClass(..), new ModuleMessagingInApp$setupHooks$$inlined$subscribe$3(..));
        return;
    }

    private static final Unit setupHooks$lambda$0(ModuleMessagingInApp p0, Event$ScreenViewedEvent p1) {
        p1.getClass();
        p0.getGistProvider();
        p1.getName();
        GistProvider.setCurrentRoute(Event$ScreenViewedEvent.getName(..));
        return Unit.a;
    }

    private static final Unit setupHooks$lambda$1(ModuleMessagingInApp p0, Event$UserChangedEvent p1) {
        p1.getClass();
        p1.getUserId();
        p1.getAnonymousId();
        sx2.p("User changed: userId=", Event$UserChangedEvent.getUserId(..), ", anonymousId=", Event$UserChangedEvent.getAnonymousId(..));
        Logger$DefaultImpls.debug$default(logger, sx2.p(..), 0, 2, 0);
        p0.getGistProvider();
        p1.getAnonymousId();
        GistProvider.setAnonymousId(Event$UserChangedEvent.getAnonymousId(..));
        p1.getAnonymousId();
        p0.setCustomAttribute("cio_anonymous_id", Event$UserChangedEvent.getAnonymousId(..));
        if (if-eqz(Event$UserChangedEvent.getUserId(..))) goto L_37;
        p0.getGistProvider();
        GistProvider.setUserId(Event$UserChangedEvent.getUserId(..));
      L_37:
        p0.getGistProvider();
        GistProvider.fetchInAppMessages();
        return Unit.a;
    }

    private static final Unit setupHooks$lambda$2(ModuleMessagingInApp p0, Event$ResetEvent p1) {
        p1.getClass();
        Logger$DefaultImpls.debug$default(logger, "Resetting user token", 0, 2, 0);
        p0.getGistProvider();
        GistProvider.reset();
        p0.clearCustomAttributes();
        return Unit.a;
    }

    public final void dismissMessage() {
        ModuleMessagingInApp.getGistProvider();
        GistProvider.dismissMessage();
        return;
    }

    public void embedMessage(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        return;
    }

    public MessagingInAppModuleConfig getModuleConfig() {
        return moduleConfig;
    }

    public CustomerIOModuleConfig getModuleConfig() {
        ModuleMessagingInApp.getModuleConfig();
        return ModuleMessagingInApp.getModuleConfig(..);
    }

    public String getModuleName() {
        return moduleName;
    }

    public final NotificationInbox inbox() {
        DIGraphMessagingInAppKt.getNotificationInbox(SDKComponent.INSTANCE);
        return DIGraphMessagingInAppKt.getNotificationInbox(..);
    }

    public void initialize() {
        ModuleMessagingInApp.setupHooks();
        return;
    }

    public void onAction(Message p0, String p1, String p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        ModuleMessagingInApp.getModuleConfig();
        MessagingInAppModuleConfig.getEventListener();
        if (if-eqz(MessagingInAppModuleConfig.getEventListener(..))) goto L_1f;
        InAppMessage.Companion.getFromGistMessage$messaginginapp_release(p0);
        InAppEventListener.messageActionTaken(InAppMessage$Companion.getFromGistMessage$messaginginapp_release(..), p2, p3);
      L_1f:
        p0.getGistProperties();
        Message.getGistProperties(..).getCampaignId();
        if (if-eqz(GistProperties.getCampaignId(..))) goto L_6b;
        g.m("In-app message clicked with deliveryId: ", GistProperties.getCampaignId(..), " with action: ", p2, " and name: ");
        g.m(..).append(p3);
        g.m(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        Intrinsics.c(p2, "gist://close");
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        new Pair("actionName", p3);
        new Pair("actionValue", p2);
        c.f(Pair.<init>(..));
        new Event$TrackInAppMetricEvent(GistProperties.getCampaignId(..), Metric.Clicked, c.f(..));
        eventBus.publish(new Event$TrackInAppMetricEvent(..));
      L_6b:
        return;
    }

    public void onError(Message p0) {
        p0.getClass();
        new StringBuilder("Error occurred on message: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger$DefaultImpls.error$default(logger, StringBuilder.toString(..), 0, 0, 6, 0);
        ModuleMessagingInApp.getModuleConfig();
        MessagingInAppModuleConfig.getEventListener();
        if (if-eqz(MessagingInAppModuleConfig.getEventListener(..))) goto L_2d;
        InAppMessage.Companion.getFromGistMessage$messaginginapp_release(p0);
        InAppEventListener.errorWithMessage(InAppMessage$Companion.getFromGistMessage$messaginginapp_release(..));
      L_2d:
        return;
    }

    public void onMessageCancelled(Message p0) {
        p0.getClass();
        return;
    }

    public void onMessageDismissed(Message p0) {
        p0.getClass();
        ModuleMessagingInApp.getModuleConfig();
        MessagingInAppModuleConfig.getEventListener();
        if (if-eqz(MessagingInAppModuleConfig.getEventListener(..))) goto L_16;
        InAppMessage.Companion.getFromGistMessage$messaginginapp_release(p0);
        InAppEventListener.messageDismissed(InAppMessage$Companion.getFromGistMessage$messaginginapp_release(..));
      L_16:
        return;
    }

    public void onMessageShown(Message p0) {
        p0.getClass();
        ModuleMessagingInApp.getModuleConfig();
        MessagingInAppModuleConfig.getEventListener();
        if (if-eqz(MessagingInAppModuleConfig.getEventListener(..))) goto L_16;
        InAppMessage.Companion.getFromGistMessage$messaginginapp_release(p0);
        InAppEventListener.messageShown(InAppMessage$Companion.getFromGistMessage$messaginginapp_release(..));
      L_16:
        p0.getGistProperties();
        Message.getGistProperties(..).getCampaignId();
        if (if-eqz(GistProperties.getCampaignId(..))) goto L_3b;
        String.concat(GistProperties.getCampaignId(..));
        Logger$DefaultImpls.debug$default(logger, String.concat(..), 0, 2, 0);
        new Event$TrackInAppMetricEvent(GistProperties.getCampaignId(..), Metric.Opened, 0, 4, 0);
        eventBus.publish(new Event$TrackInAppMetricEvent(..));
      L_3b:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.MessagingInAppModuleConfig$Builder
// ============================================================
package io.customer.messaginginapp;

public final class MessagingInAppModuleConfig$Builder {
    private InAppEventListener eventListener;
    private final Region region;
    private final String siteId;

    public MessagingInAppModuleConfig$Builder(String p0, Region p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        siteId = p0;
        region = p1;
        return;
    }

    public MessagingInAppModuleConfig build() {
        new MessagingInAppModuleConfig(siteId, region, eventListener, 0);
        return new MessagingInAppModuleConfig(..);
    }

    public CustomerIOModuleConfig build() {
        MessagingInAppModuleConfig$Builder.build();
        return MessagingInAppModuleConfig$Builder.build(..);
    }

    public final MessagingInAppModuleConfig$Builder setEventListener(InAppEventListener p0) {
        p0.getClass();
        eventListener = p0;
        return this;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ModuleMessagingInApp$Companion
// ============================================================
package io.customer.messaginginapp;

public final class ModuleMessagingInApp$Companion {
    private ModuleMessagingInApp$Companion() {
        new Object();
        return;
    }

    public ModuleMessagingInApp$Companion(DefaultConstructorMarker p0) {
        new ModuleMessagingInApp$Companion();
        return;
    }

    public final ModuleMessagingInApp instance() {
        SDKComponent.INSTANCE.getModules();
        SDKComponent.getModules(..).get("MessagingInApp");
        if (if-eqz("MessagingInApp")) goto L_14;
      L_14:
      L_15:
        if (if-eqz(0)) goto L_18;
        return 0;
      L_18:
        ra0.p("ModuleMessagingInApp not initialized");
        return 0;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ModuleMessagingInApp$setupHooks$$inlined$subscribe$1
// ============================================================
package io.customer.messaginginapp;

public final class ModuleMessagingInApp$setupHooks$$inlined$subscribe$1 extends FunctionReferenceImpl {
    public ModuleMessagingInApp$setupHooks$$inlined$subscribe$1(Object p0) {
        new FunctionReference(2, p0, ls2.class, "suspendConversion0", "subscribe$suspendConversion0(Lkotlin/jvm/functions/Function1;Lio/customer/sdk/communication/Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        return;
    }

    public final Object invoke(Event p0, nv0 p1) {
        EventBusKt.access$subscribe$suspendConversion0(receiver, p0, p1);
        return EventBusKt.access$subscribe$suspendConversion0(..);
    }

    public Object invoke(Object p0, Object p1) {
        ModuleMessagingInApp$setupHooks$$inlined$subscribe$1.invoke(p0, p1);
        return ModuleMessagingInApp$setupHooks$$inlined$subscribe$1.invoke(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ModuleMessagingInApp$setupHooks$$inlined$subscribe$2
// ============================================================
package io.customer.messaginginapp;

public final class ModuleMessagingInApp$setupHooks$$inlined$subscribe$2 extends FunctionReferenceImpl {
    public ModuleMessagingInApp$setupHooks$$inlined$subscribe$2(Object p0) {
        new FunctionReference(2, p0, ls2.class, "suspendConversion0", "subscribe$suspendConversion0(Lkotlin/jvm/functions/Function1;Lio/customer/sdk/communication/Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        return;
    }

    public final Object invoke(Event p0, nv0 p1) {
        EventBusKt.access$subscribe$suspendConversion0(receiver, p0, p1);
        return EventBusKt.access$subscribe$suspendConversion0(..);
    }

    public Object invoke(Object p0, Object p1) {
        ModuleMessagingInApp$setupHooks$$inlined$subscribe$2.invoke(p0, p1);
        return ModuleMessagingInApp$setupHooks$$inlined$subscribe$2.invoke(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ModuleMessagingInApp$setupHooks$$inlined$subscribe$3
// ============================================================
package io.customer.messaginginapp;

public final class ModuleMessagingInApp$setupHooks$$inlined$subscribe$3 extends FunctionReferenceImpl {
    public ModuleMessagingInApp$setupHooks$$inlined$subscribe$3(Object p0) {
        new FunctionReference(2, p0, ls2.class, "suspendConversion0", "subscribe$suspendConversion0(Lkotlin/jvm/functions/Function1;Lio/customer/sdk/communication/Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        return;
    }

    public final Object invoke(Event p0, nv0 p1) {
        EventBusKt.access$subscribe$suspendConversion0(receiver, p0, p1);
        return EventBusKt.access$subscribe$suspendConversion0(..);
    }

    public Object invoke(Object p0, Object p1) {
        ModuleMessagingInApp$setupHooks$$inlined$subscribe$3.invoke(p0, p1);
        return ModuleMessagingInApp$setupHooks$$inlined$subscribe$3.invoke(..);
    }

}

