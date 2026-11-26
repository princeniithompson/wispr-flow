// Package bundle: io.customer.messaginginapp.ui.controller (7 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.InAppMessageViewController
// ============================================================
package io.customer.messaginginapp.ui.controller;

public abstract class InAppMessageViewController extends ThreadSafeController {
    static final t03[] $$delegatedProperties;
    private InlineMessageActionListener actionListener;
    private final dz4 currentMessage$delegate;
    private final dz4 currentRoute$delegate;
    private final dz4 engineWebViewDelegate$delegate;
    private final InAppMessagingManager inAppMessagingManager;
    private final Logger logger;
    private final InAppPlatformDelegate platformDelegate;
    private boolean shouldDispatchDisplayEvent;
    private final String type;
    private final dz4 viewCallback$delegate;
    private final InAppHostViewDelegate viewDelegate;

    static <clinit>() {
        new MutablePropertyReference1Impl(InAppMessageViewController.class, "engineWebViewDelegate", "getEngineWebViewDelegate()Lio/customer/messaginginapp/ui/bridge/EngineWebViewDelegate;", 0);
        f35.a.mutableProperty1(new MutablePropertyReference1Impl(..));
        sx2.c(InAppMessageViewController.class, "currentMessage", "getCurrentMessage()Lio/customer/messaginginapp/gist/data/model/Message;", 0, f35.a);
        sx2.c(InAppMessageViewController.class, "currentRoute", "getCurrentRoute()Ljava/lang/String;", 0, f35.a);
        sx2.c(InAppMessageViewController.class, "viewCallback", "getViewCallback()Lio/customer/messaginginapp/ui/bridge/InAppMessageViewCallback;", 0, f35.a);
        $$delegatedProperties = 4;
        return;
    }

    public InAppMessageViewController(String p0, InAppPlatformDelegate p1, InAppHostViewDelegate p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new ThreadSafeController();
        type = p0;
        platformDelegate = p1;
        viewDelegate = p2;
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        DIGraphMessagingInAppKt.getInAppMessagingManager(SDKComponent.INSTANCE);
        inAppMessagingManager = DIGraphMessagingInAppKt.getInAppMessagingManager(..);
        shouldDispatchDisplayEvent = 1;
        ThreadSafeController.threadSafe$default(new ThreadSafeController(..), 0, 1, 0);
        engineWebViewDelegate$delegate = ThreadSafeController.threadSafe$default(..);
        ThreadSafeController.threadSafe$default(new ThreadSafeController(..), 0, 1, 0);
        currentMessage$delegate = ThreadSafeController.threadSafe$default(..);
        ThreadSafeController.threadSafe$default(new ThreadSafeController(..), 0, 1, 0);
        currentRoute$delegate = ThreadSafeController.threadSafe$default(..);
        ThreadSafeController.threadSafe$default(new ThreadSafeController(..), 0, 1, 0);
        viewCallback$delegate = ThreadSafeController.threadSafe$default(..);
        return;
    }

    public static void getCurrentMessage$annotations() {
        return;
    }

    public static void getCurrentRoute$annotations() {
        return;
    }

    public static void getEngineWebViewDelegate$annotations() {
        return;
    }

    private final void handleTap(String p0, String p1, boolean p2) {
        InAppMessageViewController.getCurrentMessage();
        if (if-nez(InAppMessageViewController.getCurrentMessage(..))) goto L_a;
      L_a:
        InAppMessageViewController.getCurrentRoute();
        if (if-nez(InAppMessageViewController.getCurrentRoute(..))) goto L_12;
      L_12:
        new InAppMessagingAction$EngineAction$Tap(InAppMessageViewController.getCurrentMessage(..), InAppMessageViewController.getCurrentRoute(..), p0, p1);
        inAppMessagingManager.dispatch(new InAppMessagingAction$EngineAction$Tap(..));
        if (if-eqz(actionListener)) goto L_42;
        InAppMessage.Companion.getFromGistMessage$messaginginapp_release(InAppMessageViewController.getCurrentMessage(..));
        new StringBuilder("Listener handling action: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(", name: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        actionListener.onActionClick(InAppMessage$Companion.getFromGistMessage$messaginginapp_release(..), p1, p0);
      L_42:
        d.t(p1, "gist://", 0);
        if (if-eqz(d.t(..))) goto L_113;
        platformDelegate.parseJavaURI(p1);
        platformDelegate.sanitizeUrlQuery(p1);
        URI.getHost();
        if (if-eqz(URI.getHost(..))) goto L_109;
        URI.getHost(..).hashCode();
        if (if-eq(String.hashCode(..), 94756344)) goto L_e9;
        if (if-eq(String.hashCode(..), 1343084106)) goto L_9a;
        if (if-eq(String.hashCode(..), 1845475477)) goto L_72;
      L_72:
        URI.getHost(..).equals("loadPage");
        if (if-nez(String.equals(..))) goto L_7c;
      L_7c:
        UrlQuerySanitizerWrapper.getValue("url");
        new StringBuilder("Opening URL: ");
        new StringBuilder(..).append(UrlQuerySanitizerWrapper.getValue(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        platformDelegate.openUrl(UrlQuerySanitizerWrapper.getValue(..), 0);
      L_9a:
        String.equals("showMessage");
        if (if-nez(String.equals(..))) goto L_a3;
      L_a3:
        new InAppMessagingAction$DismissMessage(1845475477, 0, 0, 4, 0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
        platformDelegate.getValue("messageId");
        platformDelegate.getValue("properties");
        platformDelegate.parsePropertiesFromJson(UrlQuerySanitizerWrapper.getValue(..));
        new StringBuilder("Showing message: ");
        new StringBuilder(..).append(UrlQuerySanitizerWrapper.getValue(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        new Message(UrlQuerySanitizerWrapper.getValue(..), 0, 0, InAppPlatformDelegate.parsePropertiesFromJson(..), 6, 0);
        new InAppMessagingAction$LoadMessage(new Message(..), 0, 2, 0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$LoadMessage(..));
      L_e9:
        inAppMessagingManager.equals("close");
        if (if-eqz(String.equals(..))) goto L_109;
        "Dismissing from action: ".concat(p1);
        InAppMessageViewController.logViewEvent(String.concat(..));
        new InAppMessagingAction$DismissMessage(2, 0, 1, 2, 0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
        return;
      L_109:
        "Action unhandled: ".concat(p1);
        inAppMessagingManager.logViewEvent(String.concat(..));
        return;
      L_113:
        if (if-eqz("close")) goto L_13b;
        new Message(..).concat(p1);
        inAppMessagingManager.logViewEvent(String.concat(..));
        platformDelegate.openUrl(p1, 1);
        new InAppMessagingAction$DismissMessage(2, 0, 0, 4, 0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
        "System action not handled: ".concat(p1);
        inAppMessagingManager.logViewEvent(String.concat(..));
      L_13a:
        return;
      L_13b:
        "Action selected: ".concat(p1);
        inAppMessagingManager.logViewEvent(String.concat(..));
        return;
    }

    public boolean attachEngineWebView$messaginginapp_release() {
        InAppMessageViewController.logViewEvent("Attaching EngineWebView");
        InAppMessageViewController.getEngineWebViewDelegate();
        if (if-eqz(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_12;
        InAppMessageViewController.logViewEvent("EngineWebView already attached, skipping");
        return 0;
      L_12:
        InAppHostViewDelegate.createEngineWebViewInstance();
        EngineWebViewDelegate.setAlpha(0);
        EngineWebViewDelegate.setListener(0);
        InAppHostViewDelegate.addView(InAppHostViewDelegate.createEngineWebViewInstance(..));
        0.setEngineWebViewDelegate(InAppHostViewDelegate.createEngineWebViewInstance(..));
        return 1;
    }

    public void bootstrapped() {
        InAppMessageViewController.logViewEvent("Engine bootstrapped");
        return;
    }

    public boolean detachEngineWebView$messaginginapp_release() {
        InAppMessageViewController.logViewEvent("Detaching EngineWebView");
        InAppMessageViewController.getEngineWebViewDelegate();
        if (if-nez(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_12;
        InAppMessageViewController.logViewEvent("EngineWebView already detached, skipping");
        return 0;
      L_12:
        0.setEngineWebViewDelegate(0);
        EngineWebViewDelegate.setListener(0);
        InAppHostViewDelegate.removeView("EngineWebView already detached, skipping");
        return 1;
    }

    public void error() {
        InAppMessageViewController.getCurrentMessage();
        if (if-eqz(InAppMessageViewController.getCurrentMessage(..))) goto L_b;
        Message.getMessageId();
      L_b:
      L_c:
        InAppMessageViewController.getCurrentRoute();
        new StringBuilder("Error loading engine for message: ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(" on route: ");
        new StringBuilder(..).append(InAppMessageViewController.getCurrentRoute(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.getCurrentMessage();
        if (if-eqz(InAppMessageViewController.getCurrentMessage(..))) goto L_39;
        new InAppMessagingAction$EngineAction$MessageLoadingFailed(InAppMessageViewController.getCurrentMessage(..));
        inAppMessagingManager.dispatch(new InAppMessagingAction$EngineAction$MessageLoadingFailed(..));
      L_39:
        return;
    }

    public final InlineMessageActionListener getActionListener() {
        return actionListener;
    }

    public final Message getCurrentMessage() {
        currentMessage$delegate.getValue(this, InAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final String getCurrentRoute() {
        currentRoute$delegate.getValue(this, InAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final EngineWebViewDelegate getEngineWebViewDelegate() {
        engineWebViewDelegate$delegate.getValue(this, InAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final InAppMessagingManager getInAppMessagingManager() {
        return inAppMessagingManager;
    }

    public final InAppPlatformDelegate getPlatformDelegate() {
        return platformDelegate;
    }

    public final boolean getShouldDispatchDisplayEvent() {
        return shouldDispatchDisplayEvent;
    }

    public final String getType() {
        return type;
    }

    public final InAppMessageViewCallback getViewCallback() {
        az4.getValue(this, InAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final InAppHostViewDelegate getViewDelegate() {
        return viewDelegate;
    }

    public final void loadMessage$messaginginapp_release(Message p0) {
        p0.getClass();
        inAppMessagingManager.getCurrentState();
        InAppMessagingState.getSiteId();
        InAppMessagingState.getDataCenter();
        p0.getMessageId();
        p0.getInstanceId();
        InAppMessagingState.getEnvironment();
        GistEnvironmentEndpoints.getEngineApiUrl();
        p0.getProperties();
        DIGraphMessagingInAppKt.getGistCustomAttributes(SDKComponent.INSTANCE);
        c.p(DIGraphMessagingInAppKt.getGistCustomAttributes(..));
        new EngineWebConfiguration(InAppMessagingState.getSiteId(..), InAppMessagingState.getDataCenter(..), Message.getMessageId(..), Message.getInstanceId(..), GistEnvironmentEndpoints.getEngineApiUrl(..), 0, Message.getProperties(..), c.p(..), 32, 0);
        InAppMessageViewController.setCurrentMessage(p0);
        InAppMessageViewController.getEngineWebViewDelegate();
        if (if-eqz(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_44;
        EngineWebViewDelegate.setup(new EngineWebConfiguration(..));
      L_44:
        return;
    }

    public final void logViewEvent(String p0) {
        p0.getClass();
        sx2.p("[InApp][", type, "] ", p0);
        Logger$DefaultImpls.debug$default(logger, sx2.p(..), 0, 2, 0);
        return;
    }

    public void onRouteLoaded(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        new InAppMessagingAction$DisplayMessage(p0);
        inAppMessagingManager.dispatch(new InAppMessagingAction$DisplayMessage(..));
        return;
    }

    public void onWebViewSizeUpdated(double p0, double p1) {
        platformDelegate.dpToPx(p0, v3);
        platformDelegate.dpToPx(p1, v5);
        InAppMessageViewController.getViewCallback();
        if (if-eqz(InAppMessageViewController.getViewCallback(..))) goto L_15;
        InAppMessageViewCallback.onViewSizeChanged(InAppPlatformDelegate.dpToPx(..), InAppPlatformDelegate.dpToPx(..));
      L_15:
        return;
    }

    public void routeChanged(String p0) {
        p0.getClass();
        new StringBuilder("Route changed: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        return;
    }

    public void routeError(String p0) {
        p0.getClass();
        new StringBuilder("Route error: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.getCurrentMessage();
        if (if-eqz(InAppMessageViewController.getCurrentMessage(..))) goto L_24;
        new InAppMessagingAction$EngineAction$MessageLoadingFailed(InAppMessageViewController.getCurrentMessage(..));
        inAppMessagingManager.dispatch(new InAppMessagingAction$EngineAction$MessageLoadingFailed(..));
      L_24:
        return;
    }

    public final void routeLoaded(String p0) {
        p0.getClass();
        new StringBuilder("Route loaded: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.setCurrentRoute(p0);
        InAppMessageViewController.getCurrentMessage();
        if (if-nez(InAppMessageViewController.getCurrentMessage(..))) goto L_1e;
      L_1e:
        if (if-nez(shouldDispatchDisplayEvent)) goto L_23;
      L_22:
        return;
      L_23:
        shouldDispatchDisplayEvent = 0;
        InAppMessageViewController.onRouteLoaded(InAppMessageViewController.getCurrentMessage(..), p0);
        return;
    }

    public final void setActionListener(InlineMessageActionListener p0) {
        actionListener = p0;
        return;
    }

    public final void setCurrentMessage(Message p0) {
        currentMessage$delegate.setValue(this, InAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public final void setCurrentRoute(String p0) {
        currentRoute$delegate.setValue(this, InAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public final void setEngineWebViewDelegate(EngineWebViewDelegate p0) {
        engineWebViewDelegate$delegate.setValue(this, InAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public final void setShouldDispatchDisplayEvent(boolean p0) {
        shouldDispatchDisplayEvent = p0;
        return;
    }

    public final void setViewCallback(InAppMessageViewCallback p0) {
        dz4.setValue(this, InAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public void sizeChanged(double p0, double p1) {
        new StringBuilder("Size changed: ");
        new StringBuilder(..).append(p0, v4);
        new StringBuilder(..).append(" x ");
        new StringBuilder(..).append(p1, v6);
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.onWebViewSizeUpdated(p0, v4, p1, v6);
        return;
    }

    public final void stopEngineWebViewLoading() {
        InAppMessageViewController.getEngineWebViewDelegate();
        if (if-eqz(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_9;
        EngineWebViewDelegate.stopLoading();
      L_9:
        return;
    }

    public final void stopLoading$messaginginapp_release() {
        InAppMessageViewController.logViewEvent("Stopping EngineWebView loading");
        InAppMessageViewController.stopEngineWebViewLoading();
        return;
    }

    public void tap(String p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        InAppMessageViewController.handleTap(p0, p1, p2);
        return;
        p0.getMessage();
        new StringBuilder("Error handling tap: ");
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.InlineInAppMessageViewController
// ============================================================
package io.customer.messaginginapp.ui.controller;

public final class InlineInAppMessageViewController extends InAppMessageViewController {
    static final t03[] $$delegatedProperties;
    private final dz4 contentHeightInDp$delegate;
    private final dz4 contentWidthInDp$delegate;
    private final ElapsedTimer elapsedTimer;
    private final dz4 elementId$delegate;
    private Job stateSubscriptionJob;

    static <clinit>() {
        new MutablePropertyReference1Impl(InlineInAppMessageViewController.class, "elementId", "getElementId$messaginginapp_release()Ljava/lang/String;", 0);
        f35.a.mutableProperty1(new MutablePropertyReference1Impl(..));
        sx2.c(InlineInAppMessageViewController.class, "contentWidthInDp", "getContentWidthInDp$messaginginapp_release()Ljava/lang/Double;", 0, f35.a);
        sx2.c(InlineInAppMessageViewController.class, "contentHeightInDp", "getContentHeightInDp$messaginginapp_release()Ljava/lang/Double;", 0, f35.a);
        $$delegatedProperties = 3;
        return;
    }

    public InlineInAppMessageViewController(InAppHostViewDelegate p0, InAppPlatformDelegate p1) {
        p0.getClass();
        p1.getClass();
        new ElapsedTimer();
        new InlineInAppMessageViewController(p0, p1, new ElapsedTimer(..));
        return;
    }

    public InlineInAppMessageViewController(InAppHostViewDelegate p0, InAppPlatformDelegate p1, ElapsedTimer p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new InAppMessageViewController("Inline", p1, p0);
        elapsedTimer = p2;
        new vn2(0);
        e = new InAppMessageViewController(..);
        VarHandle.storeStoreFence();
        ThreadSafeController.threadSafeWithNotification$default(new InAppMessageViewController(..), 0, new vn2(..), 1, 0);
        elementId$delegate = ThreadSafeController.threadSafeWithNotification$default(..);
        ThreadSafeController.threadSafe$default(new InAppMessageViewController(..), 0, 1, 0);
        contentWidthInDp$delegate = ThreadSafeController.threadSafe$default(..);
        ThreadSafeController.threadSafe$default(new InAppMessageViewController(..), 0, 1, 0);
        contentHeightInDp$delegate = ThreadSafeController.threadSafe$default(..);
        p0.setVisible(0);
        return;
    }

    public static Unit a(InlineInAppMessageViewController p0, Function0 p1) {
        InlineInAppMessageViewController.dismissMessage$lambda$8(p0, p1);
        return InlineInAppMessageViewController.dismissMessage$lambda$8(..);
    }

    public static Unit b(InlineInAppMessageViewController p0, InAppMessagingState p1) {
        InlineInAppMessageViewController.onElementIdChanged$lambda$4(p0, p1);
        return InlineInAppMessageViewController.onElementIdChanged$lambda$4(..);
    }

    public static Unit c(InlineInAppMessageViewController p0, Function0 p1) {
        InlineInAppMessageViewController.dismissMessage$lambda$8$lambda$7(p0, p1);
        return InlineInAppMessageViewController.dismissMessage$lambda$8$lambda$7(..);
    }

    public static Unit d(InlineInAppMessageViewController p0, double p1, double p2) {
        InlineInAppMessageViewController.onWebViewSizeUpdated$lambda$11(p0, p1, v2, p2, v4);
        return InlineInAppMessageViewController.onWebViewSizeUpdated$lambda$11(..);
    }

    private final void detachAndCleanupEngineWebView() {
        InAppMessageViewController.logViewEvent("Detaching and cleaning up EngineWebView");
        InAppMessageViewController.getEngineWebViewDelegate();
        InAppMessageViewController.detachEngineWebView$messaginginapp_release();
        if (if-eqz(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_11;
        EngineWebViewDelegate.releaseResources();
      L_11:
        return;
    }

    private final void dismissMessage(Message p0, Function0 p1) {
        p0.getMessageId();
        new StringBuilder("Dismissing inline message: ");
        new StringBuilder(..).append(Message.getMessageId(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.stopEngineWebViewLoading();
        InAppMessageViewController.getViewDelegate();
        new un2(1);
        e = this;
        i = p1;
        VarHandle.storeStoreFence();
        InAppHostViewDelegate.post(new un2(..));
        return;
    }

    private static final Unit dismissMessage$lambda$8(InlineInAppMessageViewController p0, Function0 p1) {
        p0.getPlatformDelegate();
        Double.valueOf(0L, v2);
        new un2(0);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        InAppPlatformDelegate$DefaultImpls.animateViewSize$default(InAppMessageViewController.getPlatformDelegate(..), 0, Double.valueOf(..), 0, 0, new un2(..), 13, 0);
        return Unit.a;
    }

    private static final Unit dismissMessage$lambda$8$lambda$7(InlineInAppMessageViewController p0, Function0 p1) {
        p0.setCurrentMessage(0);
        p0.getViewDelegate();
        InAppHostViewDelegate.setVisible(0);
        p0.setContentWidthInDp$messaginginapp_release(0);
        p0.setContentHeightInDp$messaginginapp_release(0);
        p0.setShouldDispatchDisplayEvent(1);
        p0.detachAndCleanupEngineWebView();
        p0.getViewCallback();
        if (if-eqz(InAppMessageViewController.getViewCallback(..))) goto L_24;
        InlineInAppMessageViewCallback.onNoMessageToDisplay();
      L_24:
        p1.invoke();
        return Unit.a;
    }

    private final void displayMessage(Message p0) {
        p0.getMessageId();
        new StringBuilder("Displaying inline message: ");
        new StringBuilder(..).append(Message.getMessageId(..));
        new StringBuilder(..).toString();
        elapsedTimer.start(StringBuilder.toString(..));
        InAppMessageViewController.getViewCallback();
        if (if-eqz(InAppMessageViewController.getViewCallback(..))) goto L_22;
        InlineInAppMessageViewCallback.onLoadingStarted();
      L_22:
        InAppMessageViewController.attachEngineWebView$messaginginapp_release();
        InAppMessageViewController.getViewDelegate();
        InAppHostViewDelegate.setVisible(1);
        InAppMessageViewController.loadMessage$messaginginapp_release(p0);
        return;
    }

    public static boolean e(InlineInAppMessageViewController p0, InAppMessagingState p1, InAppMessagingState p2) {
        InlineInAppMessageViewController.subscribeToStore$lambda$1(p0, p1, p2);
        return InlineInAppMessageViewController.subscribeToStore$lambda$1(..);
    }

    private static final Unit elementId_delegate$lambda$0(InlineInAppMessageViewController p0, String p1, String p2) {
        Intrinsics.c(p1, p2);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        new StringBuilder("Element ID changed from ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(" to ");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).toString();
        p0.logViewEvent(StringBuilder.toString(..));
        p0.onElementIdChanged();
      L_22:
        return Unit.a;
    }

    private final void embedMessage(Message p0) {
        p0.getMessageId();
        new StringBuilder("Loading inline message: ");
        new StringBuilder(..).append(Message.getMessageId(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.getCurrentMessage();
        if (if-nez(InAppMessageViewController.getCurrentMessage(..))) goto L_1f;
        InlineInAppMessageViewController.displayMessage(p0);
        return;
      L_1f:
        new p02(6);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        InlineInAppMessageViewController.dismissMessage(InAppMessageViewController.getCurrentMessage(..), new p02(..));
        return;
    }

    private static final Unit embedMessage$lambda$6(InlineInAppMessageViewController p0, Message p1) {
        p0.displayMessage(p1);
        return Unit.a;
    }

    public static Unit f(InlineInAppMessageViewController p0, InAppMessagingState p1) {
        InlineInAppMessageViewController.subscribeToStore$lambda$3$lambda$2(p0, p1);
        return InlineInAppMessageViewController.subscribeToStore$lambda$3$lambda$2(..);
    }

    public static Unit g(InlineInAppMessageViewController p0) {
        InlineInAppMessageViewController.onWebViewSizeUpdated$lambda$11$lambda$10(p0);
        return InlineInAppMessageViewController.onWebViewSizeUpdated$lambda$11$lambda$10(..);
    }

    public static void getContentHeightInDp$messaginginapp_release$annotations() {
        return;
    }

    public static void getContentWidthInDp$messaginginapp_release$annotations() {
        return;
    }

    public static void getElementId$messaginginapp_release$annotations() {
        return;
    }

    public static Unit h(InlineInAppMessageViewController p0, Message p1) {
        InlineInAppMessageViewController.embedMessage$lambda$6(p0, p1);
        return InlineInAppMessageViewController.embedMessage$lambda$6(..);
    }

    public static Unit i() {
        InlineInAppMessageViewController.refreshViewState$lambda$5();
        return InlineInAppMessageViewController.refreshViewState$lambda$5(..);
    }

    public static Unit j(InlineInAppMessageViewController p0, InAppMessagingState p1) {
        InlineInAppMessageViewController.subscribeToStore$lambda$3(p0, p1);
        return InlineInAppMessageViewController.subscribeToStore$lambda$3(..);
    }

    public static Unit k(InlineInAppMessageViewController p0, String p1, String p2) {
        InlineInAppMessageViewController.elementId_delegate$lambda$0(p0, p1, p2);
        return InlineInAppMessageViewController.elementId_delegate$lambda$0(..);
    }

    private final void onElementIdChanged() {
        InAppMessageViewController.getInAppMessagingManager();
        InAppMessagingManager.getCurrentState();
        InAppMessageViewController.getViewDelegate();
        new tn2(1);
        e = this;
        i = InAppMessagingManager.getCurrentState(..);
        VarHandle.storeStoreFence();
        InAppHostViewDelegate.post(new tn2(..));
        return;
    }

    private static final Unit onElementIdChanged$lambda$4(InlineInAppMessageViewController p0, InAppMessagingState p1) {
        p0.refreshViewState(p1);
        return Unit.a;
    }

    private static final Unit onWebViewSizeUpdated$lambda$11(InlineInAppMessageViewController p0, double p1, double p2) {
        p0.getPlatformDelegate();
        Double.valueOf(p1, v8);
        Double.valueOf(p2, v10);
        new cd2(7);
        e = p0;
        VarHandle.storeStoreFence();
        InAppPlatformDelegate.animateViewSize(Double.valueOf(..), Double.valueOf(..), 0, new cd2(..), 0);
        return Unit.a;
    }

    private static final Unit onWebViewSizeUpdated$lambda$11$lambda$10(InlineInAppMessageViewController p0) {
        p0.getEngineWebViewDelegate();
        if (if-eqz(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_e;
        EngineWebViewDelegate.setAlpha(1.0f);
        EngineWebViewDelegate.bringToFront();
      L_e:
        p0.getViewCallback();
        if (if-eqz(InAppMessageViewController.getViewCallback(..))) goto L_19;
        InlineInAppMessageViewCallback.onLoadingFinished();
      L_19:
        return Unit.a;
    }

    private final void refreshViewState(InAppMessagingState p0) {
        InlineInAppMessageViewController.getElementId$messaginginapp_release();
        if (if-nez(InlineInAppMessageViewController.getElementId$messaginginapp_release(..))) goto L_8;
      L_8:
        p0.getQueuedInlineMessagesState();
        QueuedInlineMessagesState.getMessage(InlineInAppMessageViewController.getElementId$messaginginapp_release(..));
        if (if-nez(QueuedInlineMessagesState.getMessage(..))) goto L_13;
      L_13:
        if (if-eqz(InlineInAppMessageViewController.getElementId$messaginginapp_release(..))) goto L_49;
        InAppMessageViewController.getCurrentMessage();
        InlineMessageState$ReadyToEmbed.getMessage();
        Intrinsics.c(InAppMessageViewController.getCurrentMessage(..), InlineMessageState$ReadyToEmbed.getMessage(..));
        if (if-eqz(Intrinsics.c(..))) goto L_41;
        InlineMessageState$ReadyToEmbed.getMessage();
        Message.getMessageId();
        new StringBuilder("Current message is the same as new message, no need to embed again: ");
        new StringBuilder(..).append(Message.getMessageId(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        return;
      L_41:
        StringBuilder.toString(..).getMessage();
        InlineInAppMessageViewController.embedMessage(InlineMessageState$ReadyToEmbed.getMessage(..));
        return;
      L_49:
        if (if-eqz(new StringBuilder(..))) goto L_5e;
        InlineMessageState$Dismissed.getMessage();
        new zx1(29);
        InlineInAppMessageViewController.dismissMessage(InlineMessageState$Dismissed.getMessage(..), new zx1(..));
        return;
      L_5e:
        if (if-eqz(new zx1(..))) goto L_8b;
        InAppMessageViewController.getCurrentMessage();
        if (if-nez(InAppMessageViewController.getCurrentMessage(..))) goto L_8a;
        InlineMessageState$Embedded.getMessage();
        Message.getMessageId();
        new StringBuilder("View recreated, embedding inline message again: ");
        new StringBuilder(..).append(Message.getMessageId(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InlineMessageState$Embedded.getMessage();
        InlineInAppMessageViewController.embedMessage(InlineMessageState$Embedded.getMessage(..));
      L_8a:
        return;
      L_8b:
        ra0.d();
        return;
    }

    private static final Unit refreshViewState$lambda$5() {
        return Unit.a;
    }

    private final void subscribeToStore() {
        InAppMessageViewController.getInAppMessagingManager();
        new vn2(1);
        e = this;
        VarHandle.storeStoreFence();
        new y02(9);
        e = this;
        VarHandle.storeStoreFence();
        InAppMessagingManager.subscribeToState(new vn2(..), new y02(..));
        stateSubscriptionJob = InAppMessagingManager.subscribeToState(..);
        return;
    }

    private static final boolean subscribeToStore$lambda$1(InlineInAppMessageViewController p0, InAppMessagingState p1, InAppMessagingState p2) {
        p1.getClass();
        p2.getClass();
        p0.getElementId$messaginginapp_release();
        if (if-nez(InlineInAppMessageViewController.getElementId$messaginginapp_release(..))) goto L_e;
        return 1;
      L_e:
        p1.getQueuedInlineMessagesState();
        QueuedInlineMessagesState.getMessage(1);
        p2.getQueuedInlineMessagesState();
        QueuedInlineMessagesState.getMessage(1);
        Intrinsics.c(QueuedInlineMessagesState.getMessage(..), QueuedInlineMessagesState.getMessage(..));
        return Intrinsics.c(..);
    }

    private static final Unit subscribeToStore$lambda$3(InlineInAppMessageViewController p0, InAppMessagingState p1) {
        p1.getClass();
        p0.getViewDelegate();
        new tn2(0);
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        InAppHostViewDelegate.post(new tn2(..));
        return Unit.a;
    }

    private static final Unit subscribeToStore$lambda$3$lambda$2(InlineInAppMessageViewController p0, InAppMessagingState p1) {
        p0.refreshViewState(p1);
        return Unit.a;
    }

    private final void unsubscribeFromStore() {
        if (if-eqz(stateSubscriptionJob)) goto L_8;
        stateSubscriptionJob.e(0);
      L_8:
        stateSubscriptionJob = 0;
        return;
    }

    public final Double getContentHeightInDp$messaginginapp_release() {
        contentHeightInDp$delegate.getValue(this, InlineInAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final Double getContentWidthInDp$messaginginapp_release() {
        contentWidthInDp$delegate.getValue(this, InlineInAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final String getElementId$messaginginapp_release() {
        elementId$delegate.getValue(this, InlineInAppMessageViewController.$$delegatedProperties);
        return az4.getValue(..);
    }

    public final void onViewOwnerCreated$messaginginapp_release() {
        InlineInAppMessageViewController.unsubscribeFromStore();
        InlineInAppMessageViewController.subscribeToStore();
        return;
    }

    public final void onViewOwnerDestroyed$messaginginapp_release() {
        InAppMessageViewController.getCurrentMessage();
        if (if-eqz(InAppMessageViewController.getCurrentMessage(..))) goto L_32;
        InAppMessageViewController.getPlatformDelegate();
        InAppPlatformDelegate.shouldDestroyWithOwner();
        if (if-eqz(InAppPlatformDelegate.shouldDestroyWithOwner(..))) goto L_32;
        InlineInAppMessageViewController.getElementId$messaginginapp_release();
        new StringBuilder("View owner destroyed, dismissing inline message view for elementId=");
        new StringBuilder(..).append(InlineInAppMessageViewController.getElementId$messaginginapp_release(..));
        new StringBuilder(..).toString();
        InAppMessageViewController.logViewEvent(StringBuilder.toString(..));
        InAppMessageViewController.getInAppMessagingManager();
        new InAppMessagingAction$DismissMessage(InAppMessageViewController.getCurrentMessage(..), 0, 0);
        InAppMessagingManager.dispatch(new InAppMessagingAction$DismissMessage(..));
      L_32:
        InlineInAppMessageViewController.unsubscribeFromStore();
        return;
    }

    public void onWebViewSizeUpdated(double p0, double p1) {
        InAppMessageViewController.onWebViewSizeUpdated(p0, v4, p1, v6);
        InAppMessageViewController.getViewDelegate();
        new Object();
        d = this;
        e = p0;
        i = p1;
        VarHandle.storeStoreFence();
        InAppHostViewDelegate.post(new Object(..));
        return;
    }

    public final void setContentHeightInDp$messaginginapp_release(Double p0) {
        contentHeightInDp$delegate.setValue(this, InlineInAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public final void setContentWidthInDp$messaginginapp_release(Double p0) {
        contentWidthInDp$delegate.setValue(this, InlineInAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public final void setElementId$messaginginapp_release(String p0) {
        elementId$delegate.setValue(this, InlineInAppMessageViewController.$$delegatedProperties, p0);
        return;
    }

    public void sizeChanged(double p0, double p1) {
        InAppMessageViewController.getCurrentMessage();
        if (if-eqz(InAppMessageViewController.getCurrentMessage(..))) goto L_39;
        InlineInAppMessageViewController.getContentWidthInDp$messaginginapp_release();
        if (if-eqz(InlineInAppMessageViewController.getContentWidthInDp$messaginginapp_release(..))) goto L_23;
        Double.doubleValue();
        if (if-nez(Double.doubleValue(..))) goto L_23;
        InlineInAppMessageViewController.getContentHeightInDp$messaginginapp_release();
        if (if-eqz(InlineInAppMessageViewController.getContentHeightInDp$messaginginapp_release(..))) goto L_23;
        Double.doubleValue();
        if (if-nez(Double.doubleValue(..))) goto L_23;
        return;
      L_23:
        Double.valueOf(p0, v4);
        InlineInAppMessageViewController.setContentWidthInDp$messaginginapp_release(Double.valueOf(..));
        Double.valueOf(p1, v6);
        InlineInAppMessageViewController.setContentHeightInDp$messaginginapp_release(Double.valueOf(..));
        InAppMessageViewController.sizeChanged(p0, v4, p1, v6);
        elapsedTimer.end();
      L_39:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.ModalInAppMessageViewController
// ============================================================
package io.customer.messaginginapp.ui.controller;

public final class ModalInAppMessageViewController extends InAppMessageViewController {
    public ModalInAppMessageViewController(InAppHostViewDelegate p0, InAppPlatformDelegate p1) {
        p0.getClass();
        p1.getClass();
        new InAppMessageViewController("Modal", p1, p0);
        new InAppMessageViewController(..).attachEngineWebView$messaginginapp_release();
        return;
    }

    private final void clearResourcesIfMessageIdEmpty() {
        InAppMessageViewController.getCurrentMessage();
        if (if-nez(InAppMessageViewController.getCurrentMessage(..))) goto L_7;
      L_7:
        Message.getMessageId();
        StringsKt.N(Message.getMessageId(..));
        if (if-nez(StringsKt.N(..))) goto L_12;
      L_11:
        return;
      L_12:
        InAppMessageViewController.logViewEvent("Clearing resources for empty messageId");
        ModalInAppMessageViewController.detachEngineWebView$messaginginapp_release();
        InAppMessageViewController.setCurrentMessage(0);
        return;
    }

    public void bootstrapped() {
        InAppMessageViewController.bootstrapped();
        ModalInAppMessageViewController.clearResourcesIfMessageIdEmpty();
        return;
    }

    public boolean detachEngineWebView$messaginginapp_release() {
        InAppMessageViewController.detachEngineWebView$messaginginapp_release();
        if (if-eqz(InAppMessageViewController.detachEngineWebView$messaginginapp_release(..))) goto L_a;
        InAppMessageViewController.setViewCallback(0);
      L_a:
        return InAppMessageViewController.detachEngineWebView$messaginginapp_release(..);
    }

    public void onRouteLoaded(Message p0, String p1) {
        p0.getClass();
        p1.getClass();
        InAppMessageViewController.getEngineWebViewDelegate();
        if (if-eqz(InAppMessageViewController.getEngineWebViewDelegate(..))) goto L_11;
        EngineWebViewDelegate.setAlpha(1.0f);
      L_11:
        InAppMessageViewController.onRouteLoaded(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.ThreadSafeController
// ============================================================
package io.customer.messaginginapp.ui.controller;

public abstract class ThreadSafeController {
    public ThreadSafeController() {
        new Object();
        return;
    }

    public static dz4 threadSafe$default(ThreadSafeController p0, Object p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_c;
        if (if-eqz(p2)) goto L_7;
      L_7:
        p0.threadSafe(0);
        return ThreadSafeController.threadSafe(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: threadSafe");
        return 0;
    }

    public static dz4 threadSafeWithNotification$default(ThreadSafeController p0, Object p1, Function2 p2, int p3, Object p4) {
        if (if-nez(p4)) goto L_c;
        if (if-eqz(p3)) goto L_7;
      L_7:
        p0.threadSafeWithNotification(0, p2);
        return ThreadSafeController.threadSafeWithNotification(..);
      L_c:
        ts3.m("Super calls with default arguments not supported in this target, function: threadSafeWithNotification");
        return 0;
    }

    public final dz4 threadSafe(Object p0) {
        new VolatileProperty(p0);
        return new VolatileProperty(..);
    }

    public final dz4 threadSafeWithNotification(Object p0, Function2 p1) {
        p1.getClass();
        new VolatilePropertyWithNotification(p0, p1);
        return new VolatilePropertyWithNotification(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.ThreadSafeProperty
// ============================================================
package io.customer.messaginginapp.ui.controller;

public abstract class ThreadSafeProperty {
    public abstract String reason() {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.VolatileProperty
// ============================================================
package io.customer.messaginginapp.ui.controller;

final class VolatileProperty {
    private Object value;

    public VolatileProperty(Object p0) {
        new Object();
        value = p0;
        return;
    }

    public Object getValue(Object p0, t03 p1) {
        p1.getClass();
        return value;
    }

    public void setValue(Object p0, t03 p1, Object p2) {
        p1.getClass();
        value = p2;
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.ui.controller.VolatilePropertyWithNotification
// ============================================================
package io.customer.messaginginapp.ui.controller;

final class VolatilePropertyWithNotification {
    private final Function2 onChange;
    private Object value;

    public VolatilePropertyWithNotification(Object p0, Function2 p1) {
        p1.getClass();
        new Object();
        onChange = p1;
        value = p0;
        return;
    }

    public Object getValue(Object p0, t03 p1) {
        p1.getClass();
        return value;
    }

    public void setValue(Object p0, t03 p1, Object p2) {
        p1.getClass();
        value = p2;
        onChange.invoke(value, p2);
        return;
    }

}

