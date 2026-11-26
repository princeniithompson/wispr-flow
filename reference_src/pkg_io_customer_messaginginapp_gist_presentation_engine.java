// Package bundle: io.customer.messaginginapp.gist.presentation.engine (10 classes)

// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebEvent
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebEvent {
    private final String instanceId;
    private final String method;
    private final Map parameters;

    public EngineWebEvent(String p0, String p1, Map p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        instanceId = p0;
        method = p1;
        parameters = p2;
        return;
    }

    public EngineWebEvent(String p0, String p1, Map p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        new EngineWebEvent(p0, p1, 0);
        return;
    }

    public static EngineWebEvent copy$default(EngineWebEvent p0, String p1, String p2, Map p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(instanceId, method, parameters);
        return EngineWebEvent.copy(..);
    }

    public final String component1() {
        return instanceId;
    }

    public final String component2() {
        return method;
    }

    public final Map component3() {
        return parameters;
    }

    public final EngineWebEvent copy(String p0, String p1, Map p2) {
        p0.getClass();
        p1.getClass();
        new EngineWebEvent(p0, p1, p2);
        return new EngineWebEvent(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(instanceId, instanceId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(method, method);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(parameters, parameters);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getInstanceId() {
        return instanceId;
    }

    public final String getMethod() {
        return method;
    }

    public final Map getParameters() {
        return parameters;
    }

    public int hashCode() {
        instanceId.hashCode();
        xp5.f(String.hashCode(..), method, 31);
        if (if-nez(parameters)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        return xp5.f(..);
    }

    public String toString() {
        g.m("EngineWebEvent(instanceId=", instanceId, ", method=", method, ", parameters=");
        g.m(..).append(parameters);
        g.m(..).append(")");
        g.m(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebMessage
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebMessage {
    private final EngineWebEvent gist;

    public EngineWebMessage(EngineWebEvent p0) {
        p0.getClass();
        new Object();
        gist = p0;
        return;
    }

    public static EngineWebMessage copy$default(EngineWebMessage p0, EngineWebEvent p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(gist);
        return EngineWebMessage.copy(..);
    }

    public final EngineWebEvent component1() {
        return gist;
    }

    public final EngineWebMessage copy(EngineWebEvent p0) {
        p0.getClass();
        new EngineWebMessage(p0);
        return new EngineWebMessage(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(gist, gist);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final EngineWebEvent getGist() {
        return gist;
    }

    public int hashCode() {
        gist.hashCode();
        return EngineWebEvent.hashCode(..);
    }

    public String toString() {
        new StringBuilder("EngineWebMessage(gist=");
        new StringBuilder(..).append(gist);
        new StringBuilder(..).append(")");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebView
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebView extends FrameLayout {
    public static final EngineWebView$Companion Companion = null;
    private static final long TIMEOUT_DURATION = 5000L;
    private ElapsedTimer elapsedTimer;
    private final EngineWebViewInterface engineWebViewInterface;
    private final InAppMessagingManager inAppMessagingManager;
    private EngineWebViewListener listener;
    private final Logger logger;
    private Timer timer;
    private TimerTask timerTask;
    private WebView webView;

    static <clinit>() {
        new EngineWebView$Companion(0);
        Companion = new EngineWebView$Companion(..);
        return;
    }

    public EngineWebView(Context p0) {
        p0.getClass();
        new EngineWebView(p0, 0, 2, 0);
        return;
    }

    public EngineWebView(Context p0, AttributeSet p1) {
        p0.getClass();
        new FrameLayout(p0, p1);
        new ElapsedTimer();
        elapsedTimer = new ElapsedTimer(..);
        new EngineWebViewInterface(new FrameLayout(..));
        engineWebViewInterface = new EngineWebViewInterface(..);
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        DIGraphMessagingInAppKt.getInAppMessagingManager(SDKComponent.INSTANCE);
        inAppMessagingManager = DIGraphMessagingInAppKt.getInAppMessagingManager(..);
        new WebView(p0);
        webView = new WebView(..);
        new FrameLayout(..).addView(new WebView(..));
        Logger$DefaultImpls.debug$default(SDKComponent.getLogger(..), "EngineWebView created", 0, 2, 0);
        return;
        SDKComponent.getLogger(..).getMessage();
        db0.i("Error while creating EngineWebView: ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(logger, db0.i(..), 0, 0, 6, 0);
        return;
    }

    public EngineWebView(Context p0, AttributeSet p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new EngineWebView(p0, 0);
        return;
    }

    public static final void access$cleanupTimer(EngineWebView p0) {
        p0.cleanupTimer();
        return;
    }

    public static final Logger access$getLogger$p(EngineWebView p0) {
        return logger;
    }

    public static final Timer access$getTimer$p(EngineWebView p0) {
        return timer;
    }

    private final void cleanupTimer() {
        if (if-eqz(timerTask)) goto L_7;
        timerTask.cancel();
      L_7:
        timerTask = 0;
        if (if-eqz(timer)) goto L_11;
        timer.cancel();
      L_11:
        if (if-eqz(timer)) goto L_18;
        timer.purge();
      L_18:
        timer = 0;
        return;
    }

    private final InAppMessagingState getState() {
        inAppMessagingManager.getCurrentState();
        return InAppMessagingManager.getCurrentState(..);
    }

    private final Lifecycle getViewLifecycleOwner() {
        ce4.l(this);
        if (if-eqz(ce4.l(..))) goto L_b;
        ce4.l(..).getLifecycle();
        return ec3.getLifecycle(..);
      L_b:
        return 0;
    }

    private final void pauseTimer() {
        if (if-nez(timer)) goto L_5;
        return;
      L_5:
        Logger$DefaultImpls.debug$default(logger, "Pausing timeout timer", 0, 2, 0);
        if (if-eqz(timer)) goto L_15;
        timer.cancel();
      L_15:
        if (if-eqz(timer)) goto L_1c;
        timer.purge();
      L_1c:
        timer = 0;
        return;
    }

    private final void setupTimeout() {
        new EngineWebView$setupTimeout$1(this);
        timerTask = new EngineWebView$setupTimeout$1(..);
        new Timer();
        timer = new Timer(..);
        new Timer(..).schedule(timerTask, 5000L, v2);
        return;
    }

    public void bootstrapped() {
        EngineWebView.cleanupTimer();
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_c;
        EngineWebView.getListener(..).bootstrapped();
      L_c:
        return;
    }

    public void error() {
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_9;
        EngineWebView.getListener(..).error();
      L_9:
        return;
    }

    public EngineWebViewListener getListener() {
        return listener;
    }

    public View getView() {
        EngineWebView.getView();
        return EngineWebView.getView(..);
    }

    public EngineWebView getView() {
        return this;
    }

    public final void onLifecyclePaused() {
        Logger$DefaultImpls.info$default(logger, "EngineWebView onLifecyclePaused", 0, 2, 0);
        if (if-eqz(webView)) goto L_12;
        engineWebViewInterface.detach$messaginginapp_release(webView);
      L_12:
        EngineWebView.pauseTimer();
        return;
    }

    public final void onLifecycleResumed() {
        Logger$DefaultImpls.info$default(logger, "EngineWebView onLifecycleResumed", 0, 2, 0);
        if (if-eqz(webView)) goto L_12;
        engineWebViewInterface.attach$messaginginapp_release(webView);
      L_12:
        if (if-eqz(timerTask)) goto L_24;
        if (if-nez(timer)) goto L_24;
        Logger$DefaultImpls.debug$default(logger, "Resuming timeout timer after lifecycle resume", 0, 2, 0);
        EngineWebView.setupTimeout();
      L_24:
        return;
    }

    public void onPause(ec3 p0) {
        p0.getClass();
        DefaultLifecycleObserver.onPause(p0);
        EngineWebView.onLifecyclePaused();
        return;
    }

    public void onResume(ec3 p0) {
        p0.getClass();
        DefaultLifecycleObserver.onResume(p0);
        EngineWebView.onLifecycleResumed();
        return;
    }

    public void releaseResources() {
        if (if-nez(webView)) goto L_5;
        return;
      L_5:
        Logger$DefaultImpls.debug$default(logger, "Cleaning up EngineWebView", 0, 2, 0);
        View.getParent();
        if (if-eqz(View.getParent(..))) goto L_1e;
        Logger$DefaultImpls.debug$default(logger, "EngineWebView is still attached to parent, skipping cleanup", 0, 2, 0);
        return;
      L_1e:
        webView = 0;
        logger.getParent();
        if (if-eqz(View.getParent(..))) goto L_30;
        Logger$DefaultImpls.debug$default(logger, "Removing WebView from parent before cleanup", 0, 2, 0);
        ViewGroup.removeView(logger);
      L_30:
        Logger$DefaultImpls.debug$default(logger, "Detaching JavaScript interface from EngineWebView", 0, 2, 0);
        engineWebViewInterface.detach$messaginginapp_release(logger);
        Logger$DefaultImpls.debug$default(logger, "Stopping EngineWebView loading", 0, 2, 0);
        logger.stopLoading();
        logger.destroy();
        return;
      L_4a:
        logger.getMessage();
        db0.i("Error while releasing resources: ", Throwable.getMessage(..));
        Logger$DefaultImpls.error$default(logger, db0.i(..), 0, 0, 6, 0);
        return;
    }

    public void routeChanged(String p0) {
        p0.getClass();
        new StringBuilder("Engine render for message: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        elapsedTimer.start(StringBuilder.toString(..));
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_1f;
        EngineWebView.getListener(..).routeChanged(p0);
      L_1f:
        return;
    }

    public void routeError(String p0) {
        p0.getClass();
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_c;
        EngineWebView.getListener(..).routeError(p0);
      L_c:
        return;
    }

    public void routeLoaded(String p0) {
        p0.getClass();
        elapsedTimer.end();
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_11;
        EngineWebView.getListener(..).routeLoaded(p0);
      L_11:
        return;
    }

    public void setListener(EngineWebViewListener p0) {
        listener = p0;
        return;
    }

    public void setup(EngineWebConfiguration p0) {
        p0.getClass();
        EngineWebView.setupTimeout();
        p0.getMessageId();
        new StringBuilder("Engine render for message: ");
        new StringBuilder(..).append(EngineWebConfiguration.getMessageId(..));
        new StringBuilder(..).toString();
        elapsedTimer.start(StringBuilder.toString(..));
        new Pair("options", p0);
        um3.b(new Pair(..));
        new a();
        new a(..).h(um3.b(..));
        EngineWebView.getState();
        EngineWebView.getState(..).getEnvironment();
        GistEnvironmentEndpoints.getGistRendererUrl();
        xp5.l(GistEnvironmentEndpoints.getGistRendererUrl(..), "/index.html");
        "Rendering message with URL: ".concat(xp5.l(..));
        Logger$DefaultImpls.debug$default(logger, String.concat(..), 0, 2, 0);
        if (if-eqz(webView)) goto L_a1;
        webView.getSettings();
        WebView.getSettings(..).setJavaScriptEnabled(1);
        webView.getSettings();
        WebView.getSettings(..).setAllowFileAccess(1);
        webView.getSettings();
        WebView.getSettings(..).setAllowContentAccess(1);
        webView.getSettings();
        WebView.getSettings(..).setDomStorageEnabled(1);
        webView.getSettings();
        WebView.getSettings(..).setTextZoom(100);
        webView.setBackgroundColor(0);
        EngineWebView.getViewLifecycleOwner();
        if (if-eqz(EngineWebView.getViewLifecycleOwner(..))) goto L_88;
        Lifecycle.addObserver(this);
      L_88:
        Logger$DefaultImpls.error$default(logger, "Lifecycle owner not found, attaching interface to WebView manually", 0, 0, 6, 0);
        EngineWebView.onLifecycleResumed();
      L_96:
        new EngineWebView$setup$1$2(a.h(..), this);
        webView.setWebViewClient(new EngineWebView$setup$1$2(..));
        webView.loadUrl(xp5.l(..));
      L_a1:
        return;
    }

    public void sizeChanged(double p0, double p1) {
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_9;
        EngineWebView.getListener(..).sizeChanged(p0, v2, p1, v4);
      L_9:
        return;
    }

    public void stopLoading() {
        if (if-eqz(webView)) goto L_7;
        webView.stopLoading();
      L_7:
        EngineWebView.onLifecyclePaused();
        EngineWebView.getViewLifecycleOwner();
        if (if-eqz(EngineWebView.getViewLifecycleOwner(..))) goto L_13;
        Lifecycle.removeObserver(this);
      L_13:
        EngineWebView.bootstrapped();
        return;
    }

    public void tap(String p0, String p1, boolean p2) {
        p0.getClass();
        p1.getClass();
        EngineWebView.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_f;
        EngineWebView.getListener(..).tap(p0, p1, p2);
      L_f:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebViewClientInterceptor
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public abstract class EngineWebViewClientInterceptor {
    public abstract void onPageFinished(WebView p0, String p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebViewInterface
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebViewInterface {
    public static final EngineWebViewInterface$Companion Companion = null;
    public static final String JAVASCRIPT_INTERFACE_NAME = "appInterface";
    private boolean isAttachedToWebView;
    private final EngineWebViewListener listener;
    private final Logger logger;

    static <clinit>() {
        new EngineWebViewInterface$Companion(0);
        Companion = new EngineWebViewInterface$Companion(..);
        return;
    }

    public EngineWebViewInterface(EngineWebViewListener p0) {
        p0.getClass();
        new Object();
        listener = p0;
        SDKComponent.INSTANCE.getLogger();
        logger = SDKComponent.getLogger(..);
        return;
    }

    public final void attach$messaginginapp_release(WebView p0) {
        p0.getClass();
        isAttachedToWebView = 1;
        p0.addJavascriptInterface(this, "appInterface");
        return;
    }

    public final void detach$messaginginapp_release(WebView p0) {
        p0.getClass();
        isAttachedToWebView = 0;
        p0.removeJavascriptInterface("appInterface");
        return;
    }

    public final void postMessage(String p0) {
        p0.getClass();
        if (if-nez(isAttachedToWebView)) goto L_9;
      L_9:
        new a();
        new a(..).d(EngineWebMessage.class, p0);
        new StringBuilder("Received event from WebView: ");
        new StringBuilder(..).append(a.d(..));
        new StringBuilder(..).toString();
        Logger$DefaultImpls.debug$default(logger, StringBuilder.toString(..), 0, 2, 0);
        a.d(..).getGist();
        EngineWebMessage.getGist(..).getParameters();
        if (if-eqz(EngineWebEvent.getParameters(..))) goto L_111;
        a.d(..).getGist();
        EngineWebMessage.getGist(..).getMethod();
        EngineWebEvent.getMethod(..).hashCode();
        EngineWebEvent.getMethod(..).equals("routeLoaded");
        if (if-nez(String.equals(..))) goto L_52;
      L_52:
        EngineWebEvent.getParameters(..).get("route");
        Map.get(..).getClass();
        listener.routeLoaded(Map.get(..));
        return;
        Map.get(..).equals("routeChanged");
        if (if-nez(String.equals(..))) goto L_6b;
      L_6b:
        EngineWebEvent.getParameters(..).get("route");
        Map.get(..).getClass();
        listener.routeChanged(Map.get(..));
        return;
        Map.get(..).equals("sizeChanged");
        if (if-nez(String.equals(..))) goto L_84;
      L_84:
        EngineWebEvent.getParameters(..).get("width");
        Map.get(..).getClass();
        Map.get(..).doubleValue();
        EngineWebEvent.getParameters(..).get("height");
        Map.get(..).getClass();
        Map.get(..).doubleValue();
        listener.sizeChanged(Number.doubleValue(..), "route", Number.doubleValue(..), v4);
        return;
        Map.get(..).equals("routeError");
        if (if-nez(String.equals(..))) goto L_b1;
      L_b1:
        EngineWebEvent.getParameters(..).get("route");
        Map.get(..).getClass();
        listener.routeError(Map.get(..));
        return;
        Map.get(..).equals("bootstrapped");
        if (if-nez(String.equals(..))) goto L_c9;
      L_c9:
        listener.bootstrapped();
        return;
        String.equals(..).equals("error");
        if (if-nez(String.equals(..))) goto L_d8;
      L_d8:
        listener.error();
        return;
        String.equals(..).equals("tap");
        if (if-nez(String.equals(..))) goto L_e7;
      L_e7:
        "error".get("action");
        Map.get(..).getClass();
        "error".get("name");
        Map.get(..).getClass();
        "error".get("system");
        Map.get(..).getClass();
        Map.get(..).booleanValue();
        listener.tap(Map.get(..), Map.get(..), Boolean.booleanValue(..));
      L_111:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebViewListener
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public abstract class EngineWebViewListener {
    public abstract void bootstrapped() {
        // native or abstract
    }

    public abstract void error() {
        // native or abstract
    }

    public abstract void routeChanged(String p0) {
        // native or abstract
    }

    public abstract void routeError(String p0) {
        // native or abstract
    }

    public abstract void routeLoaded(String p0) {
        // native or abstract
    }

    public abstract void sizeChanged(double p0, double p1) {
        // native or abstract
    }

    public abstract void tap(String p0, String p1, boolean p2) {
        // native or abstract
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebView$Companion
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebView$Companion {
    private EngineWebView$Companion() {
        new Object();
        return;
    }

    public EngineWebView$Companion(DefaultConstructorMarker p0) {
        new EngineWebView$Companion();
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebView$setup$1$2
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebView$setup$1$2 extends WebViewClient {
    final String $jsonString;
    final EngineWebView this$0;

    public EngineWebView$setup$1$2(String p0, EngineWebView p1) {
        $jsonString = p0;
        this$0 = p1;
        new WebViewClient();
        return;
    }

    public static void a(EngineWebView p0, String p1) {
        EngineWebView$setup$1$2.onPageFinished$lambda$0(p0, p1);
        return;
    }

    private static final void onPageFinished$lambda$0(EngineWebView p0, String p1) {
        EngineWebView.access$getLogger$p(p0);
        db0.i("JavaScript execution result: ", p1);
        Logger$DefaultImpls.debug$default(EngineWebView.access$getLogger$p(..), db0.i(..), 0, 2, 0);
        return;
    }

    public void onPageFinished(WebView p0, String p1) {
        p0.getClass();
        new StringBuilder("\n                        // Post the JSON message to the current frame's listeners\n                        // Ensures internal JavaScript communication via window.addEventListener('message') remains functional\n                        window.postMessage(");
        new StringBuilder(..).append($jsonString);
        new StringBuilder(..).append(", '*');\n                        \n                        // Override window.parent.postMessage to route messages to the native Android interface\n                        // This is necessary only for legacy message because WebView can only attach one native interface \n                        // and we have already added it as appInterface.\n                        window.parent.postMessage = function(message) {\n                            window.appInterface.postMessage(JSON.stringify(message));\n                        }\n                    ");
        new StringBuilder(..).toString();
        StringsKt.h0(StringBuilder.toString(..));
        StringsKt.h0(..).toString();
        new Object();
        a = this$0;
        VarHandle.storeStoreFence();
        p0.evaluateJavascript(Object.toString(..), new Object(..));
        return;
    }

    public void onReceivedError(WebView p0, int p1, String p2, String p3) {
        p2.getClass();
        this$0.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_e;
        EngineWebView.getListener(..).error();
      L_e:
        return;
    }

    public void onReceivedError(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        this$0.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_b;
        EngineWebView.getListener(..).error();
      L_b:
        return;
    }

    public void onReceivedHttpError(WebView p0, WebResourceRequest p1, WebResourceResponse p2) {
        this$0.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_b;
        EngineWebView.getListener(..).error();
      L_b:
        return;
    }

    public void onReceivedSslError(WebView p0, SslErrorHandler p1, SslError p2) {
        this$0.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_b;
        EngineWebView.getListener(..).error();
      L_b:
        return;
    }

    public boolean shouldOverrideUrlLoading(WebView p0, String p1) {
        p0.getClass();
        p1.getClass();
        d.t(p1, "https://code.gist.build", 0);
        return d.t(..);
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebView$setupTimeout$1
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebView$setupTimeout$1 extends TimerTask {
    final EngineWebView this$0;

    public EngineWebView$setupTimeout$1(EngineWebView p0) {
        this$0 = p0;
        new TimerTask();
        return;
    }

    public void run() {
        EngineWebView.access$getTimer$p(this$0);
        if (if-eqz(EngineWebView.access$getTimer$p(..))) goto L_25;
        EngineWebView.access$getLogger$p(this$0);
        Logger$DefaultImpls.debug$default(EngineWebView.access$getLogger$p(..), "Message global timeout, cancelling display.", 0, 2, 0);
        this$0.getListener();
        if (if-eqz(EngineWebView.getListener(..))) goto L_20;
        EngineWebView.getListener(..).error();
      L_20:
        EngineWebView.access$cleanupTimer(this$0);
      L_25:
        return;
    }

}


// ============================================================
// CLASS: io.customer.messaginginapp.gist.presentation.engine.EngineWebViewInterface$Companion
// ============================================================
package io.customer.messaginginapp.gist.presentation.engine;

public final class EngineWebViewInterface$Companion {
    private EngineWebViewInterface$Companion() {
        new Object();
        return;
    }

    public EngineWebViewInterface$Companion(DefaultConstructorMarker p0) {
        new EngineWebViewInterface$Companion();
        return;
    }

}

