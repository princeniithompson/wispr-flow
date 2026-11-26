// Package bundle: com.revenuecat.purchases.ui.revenuecatui.components.webview (69 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.ConfiguredPaywallWebView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class ConfiguredPaywallWebView {
    public static final int $stable = 8;
    private final WebViewJavaScriptBridge bridge;
    private final PaywallWebView webView;

    public ConfiguredPaywallWebView(PaywallWebView p0, WebViewJavaScriptBridge p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        webView = p0;
        bridge = p1;
        return;
    }

    public final WebViewJavaScriptBridge getBridge() {
        return bridge;
    }

    public final PaywallWebView getWebView() {
        return webView;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebView
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebView extends WebView {
    public static final int $stable = 8;
    private final Function1 canScrollHorizontallyReference;
    private final Function1 canScrollVerticallyReference;
    private boolean claimedForWebView;
    private float downX;
    private float downY;
    private boolean gestureActive;
    private float lastTotalDx;
    private float lastTotalDy;
    private final int touchSlop;
    private int trackedPointerId;
    private Boolean webContentWantsGesture;

    public PaywallWebView(Context p0) {
        p0.getClass();
        new WebView(p0);
        ViewConfiguration.get(p0);
        ViewConfiguration.get(..).getScaledTouchSlop();
        touchSlop = ViewConfiguration.getScaledTouchSlop(..);
        new PaywallWebView$canScrollHorizontallyReference$1(new WebView(..));
        canScrollHorizontallyReference = new PaywallWebView$canScrollHorizontallyReference$1(..);
        new PaywallWebView$canScrollVerticallyReference$1(new WebView(..));
        canScrollVerticallyReference = new PaywallWebView$canScrollVerticallyReference$1(..);
        trackedPointerId = -1;
        return;
    }

    public static void a(PaywallWebView p0, boolean p1) {
        PaywallWebView.onContentGestureVerdict$lambda$0(p0, p1);
        return;
    }

    private final void claimForWebViewIfNeeded() {
        if (if-eqz(claimedForWebView)) goto L_5;
      L_5:
        PaywallWebViewKt.shouldWebViewOwnGesture(lastTotalDx, lastTotalDy, touchSlop, webContentWantsGesture, canScrollHorizontallyReference, canScrollVerticallyReference);
        if (if-eqz(PaywallWebViewKt.shouldWebViewOwnGesture(..))) goto L_23;
        claimedForWebView = 1;
        View.getParent();
        if (if-eqz(View.getParent(..))) goto L_23;
        View.getParent(..).requestDisallowInterceptTouchEvent(1);
      L_23:
        return;
    }

    private static final void onContentGestureVerdict$lambda$0(PaywallWebView p0, boolean p1) {
        p0.onContentGestureVerdict(p1);
        return;
    }

    public final void onContentGestureVerdict(boolean p0) {
        Looper.myLooper();
        Looper.getMainLooper();
        Intrinsics.c(Looper.myLooper(..), Looper.getMainLooper(..));
        if (if-nez(Intrinsics.c(..))) goto L_1f;
        new ct(1);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        View.post(new ct(..));
        return;
      L_1f:
        if (if-nez(gestureActive)) goto L_24;
        return;
      L_24:
        Boolean.valueOf(p0);
        webContentWantsGesture = Boolean.valueOf(..);
        PaywallWebView.claimForWebViewIfNeeded();
        return;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        p0.getClass();
        p0.getActionMasked();
        if (if-eqz(MotionEvent.getActionMasked(..))) goto L_40;
        if (if-eq(MotionEvent.getActionMasked(..), 1)) goto L_3d;
        if (if-eq(MotionEvent.getActionMasked(..), 2)) goto L_14;
        if (if-eq(MotionEvent.getActionMasked(..), 3)) goto L_3d;
      L_14:
        PaywallWebViewKt.trackedPointerDelta(p0, trackedPointerId, downX, downY);
        if (if-nez(PaywallWebViewKt.trackedPointerDelta(..))) goto L_25;
        WebView.onTouchEvent(p0);
        return WebView.onTouchEvent(..);
      L_25:
        d.floatValue();
        lastTotalDx = Number.floatValue(..);
        e.floatValue();
        lastTotalDy = Number.floatValue(..);
        WebView.onTouchEvent(..).claimForWebViewIfNeeded();
      L_3d:
        gestureActive = downY;
      L_40:
        p0.getX();
        downX = MotionEvent.getX(..);
        p0.getY();
        downY = MotionEvent.getY(..);
        p0.getPointerId(downY);
        trackedPointerId = MotionEvent.getPointerId(..);
        lastTotalDx = 0;
        lastTotalDy = 0;
        webContentWantsGesture = 0;
        claimedForWebView = downY;
        gestureActive = Number.floatValue(..);
      L_5e:
        WebView.onTouchEvent(..).onTouchEvent(p0);
        return WebView.onTouchEvent(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewClient
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewClient extends WebViewClient {
    public static final int $stable = 8;
    private final String expectedOrigin;
    private boolean failed;
    private boolean finished;
    private final Function0 onMainFrameLoadFailed;
    private final Function0 onMainFrameLoadFinished;
    private final Function0 onMainFrameNavigationStarted;

    public PaywallWebViewClient(String p0, Function0 p1, Function0 p2, Function0 p3) {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new WebViewClient();
        expectedOrigin = p0;
        onMainFrameNavigationStarted = p1;
        onMainFrameLoadFailed = p2;
        onMainFrameLoadFinished = p3;
        return;
    }

    private final void markFailed(String p0) {
        if (if-eqz(failed)) goto L_5;
        return;
      L_5:
        failed = 1;
        new StringBuilder("Paywalls V2 web_view load failed terminally, removing the component: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        onMainFrameLoadFailed.invoke();
        return;
    }

    public void onPageFinished(WebView p0, String p1) {
        p0.getClass();
        WebViewClient.onPageFinished(p0, p1);
        if (if-nez(failed)) goto L_22;
        if (if-eqz(finished)) goto L_f;
      L_f:
        if (if-eqz(p1)) goto L_16;
        WebViewOriginsKt.toOriginOrNull(p1);
      L_16:
      L_17:
        if (if-nez(0)) goto L_1a;
      L_1a:
        finished = 1;
        onMainFrameLoadFinished.invoke();
      L_22:
        return;
    }

    public void onPageStarted(WebView p0, String p1, Bitmap p2) {
        p0.getClass();
        WebViewClient.onPageStarted(p0, p1, p2);
        if (if-eqz(failed)) goto L_b;
      L_b:
        if (if-eqz(p1)) goto L_12;
        WebViewOriginsKt.toOriginOrNull(p1);
      L_12:
      L_13:
        if (if-nez(0)) goto L_16;
      L_15:
        return;
      L_16:
        WebViewOriginsKt.shouldBlockWebViewNavigation(p1, 1, expectedOrigin);
        if (if-eqz(WebViewOriginsKt.shouldBlockWebViewNavigation(..))) goto L_3d;
        p0.stopLoading();
        new StringBuilder("blocked main-frame navigation to '");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("' (expectedOrigin=");
        sx2.r(new StringBuilder(..), expectedOrigin, 41);
        PaywallWebViewClient.markFailed(sx2.r(..));
        return;
      L_3d:
        onMainFrameNavigationStarted.invoke();
        return;
    }

    public void onReceivedError(WebView p0, WebResourceRequest p1, WebResourceError p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.isForMainFrame();
        if (if-eqz(WebResourceRequest.isForMainFrame(..))) goto L_35;
        new StringBuilder("resource error code=");
        p2.getErrorCode();
        new StringBuilder(..).append(WebResourceError.getErrorCode(..));
        new StringBuilder(..).append(" '");
        p2.getDescription();
        new StringBuilder(..).append(WebResourceError.getDescription(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        PaywallWebViewClient.markFailed(StringBuilder.toString(..));
      L_35:
        return;
    }

    public void onReceivedHttpError(WebView p0, WebResourceRequest p1, WebResourceResponse p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.isForMainFrame();
        if (if-eqz(WebResourceRequest.isForMainFrame(..))) goto L_24;
        new StringBuilder("HTTP error status=");
        p2.getStatusCode();
        new StringBuilder(..).append(WebResourceResponse.getStatusCode(..));
        new StringBuilder(..).toString();
        PaywallWebViewClient.markFailed(StringBuilder.toString(..));
      L_24:
        return;
    }

    public void onReceivedSslError(WebView p0, SslErrorHandler p1, SslError p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.cancel();
        new StringBuilder("SSL error: ");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).toString();
        PaywallWebViewClient.markFailed(StringBuilder.toString(..));
        return;
    }

    public boolean onRenderProcessGone(WebView p0, RenderProcessGoneDetail p1) {
        p0.getClass();
        p1.getClass();
        new StringBuilder("render process gone (didCrash=");
        p1.didCrash();
        new StringBuilder(..).append(RenderProcessGoneDetail.didCrash(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        PaywallWebViewClient.markFailed(StringBuilder.toString(..));
        return 1;
    }

    public boolean shouldOverrideUrlLoading(WebView p0, WebResourceRequest p1) {
        p0.getClass();
        p1.getClass();
        p1.getUrl();
        if (if-eqz(WebResourceRequest.getUrl(..))) goto L_11;
        WebResourceRequest.getUrl(..).toString();
      L_11:
      L_12:
        p1.isForMainFrame();
        WebViewOriginsKt.shouldBlockWebViewNavigation(0, WebResourceRequest.isForMainFrame(..), expectedOrigin);
        return WebViewOriginsKt.shouldBlockWebViewNavigation(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewKt {
    public static final boolean shouldWebViewOwnGesture(float p0, float p1, int p2, Boolean p3, Function1 p4, Function1 p5) {
        p4.getClass();
        p5.getClass();
        Intrinsics.c(p3, Boolean.TRUE);
        if (if-eqz(Intrinsics.c(..))) goto L_10;
        return 1;
      L_10:
        if (if-ge(p2, 1)) goto L_15;
      L_15:
        Math.abs(p0);
        if (if-gez(Math.abs(..))) goto L_28;
        Math.abs(p1);
        if (if-gez(1)) goto L_28;
        return 0;
      L_28:
        Math.abs(p1);
        Math.abs(0);
        if (if-ltz(Math.abs(..))) goto L_4b;
        if (if-gez(0)) goto L_3b;
      L_3b:
      L_3c:
        Integer.valueOf(-1);
        p5.invoke(Integer.valueOf(..));
        Function1.invoke(..).booleanValue();
        return Boolean.booleanValue(..);
      L_4b:
        if (if-gez(Boolean.booleanValue(..))) goto L_50;
      L_50:
      L_51:
        Integer.valueOf(-1);
        p4.invoke(Integer.valueOf(..));
        Function1.invoke(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public static final Pair trackedPointerDelta(MotionEvent p0, int p1, float p2, float p3) {
        p0.getClass();
        p0.findPointerIndex(p1);
        if (if-ne(MotionEvent.findPointerIndex(..), -1)) goto L_c;
        return 0;
      L_c:
        0.getX(MotionEvent.findPointerIndex(..));
        Float.valueOf(MotionEvent.getX(..));
        0.getY(MotionEvent.findPointerIndex(..));
        Float.valueOf(MotionEvent.getY(..));
        new Pair(Float.valueOf(..), Float.valueOf(..));
        return new Pair(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewPrewarmer {
    public static final int $stable = 0;
    public static final PaywallWebViewPrewarmer$Companion Companion = null;
    public static final int MAX_CONCURRENT_WARMS = 2;
    public static final long SETTLE_GRACE_MS = 250L;
    public static final long WARM_STALL_TIMEOUT_MS = 3000L;
    private static final PaywallWebViewPrewarmer shared;
    private Context applicationContext;
    private int displayedComponents;
    private final LinkedHashMap inFlight;
    private final Handler mainHandler;
    private final int maxConcurrentWarms;
    private final cp queue;
    private final PaywallWebViewPrewarmer$trimCallbacks$1 trimCallbacks;
    private final Set warmedUrls;

    static <clinit>() {
        new PaywallWebViewPrewarmer$Companion(0);
        Companion = new PaywallWebViewPrewarmer$Companion(..);
        $stable = 8;
        new PaywallWebViewPrewarmer(0, 1, 0);
        shared = new PaywallWebViewPrewarmer(..);
        return;
    }

    public PaywallWebViewPrewarmer() {
        new PaywallWebViewPrewarmer(0, 1, 0);
        return;
    }

    public PaywallWebViewPrewarmer(int p0) {
        new Object();
        maxConcurrentWarms = p0;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        mainHandler = new Handler(..);
        new cp();
        queue = new cp(..);
        new LinkedHashMap();
        inFlight = new LinkedHashMap(..);
        new LinkedHashSet();
        warmedUrls = new LinkedHashSet(..);
        new PaywallWebViewPrewarmer$trimCallbacks$1(new Object(..));
        trimCallbacks = new PaywallWebViewPrewarmer$trimCallbacks$1(..);
        return;
    }

    public PaywallWebViewPrewarmer(int p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new PaywallWebViewPrewarmer(2);
        return;
    }

    public static void a(PaywallWebViewPrewarmer p0) {
        p0.startAvailable();
        return;
    }

    public static final void access$finishWarm(PaywallWebViewPrewarmer p0, String p1) {
        p0.finishWarm(p1);
        return;
    }

    public static final LinkedHashMap access$getInFlight$p(PaywallWebViewPrewarmer p0) {
        return inFlight;
    }

    public static final Handler access$getMainHandler$p(PaywallWebViewPrewarmer p0) {
        return mainHandler;
    }

    public static final cp access$getQueue$p(PaywallWebViewPrewarmer p0) {
        return queue;
    }

    public static final PaywallWebViewPrewarmer access$getShared$cp() {
        return PaywallWebViewPrewarmer.shared;
    }

    public static final Set access$getWarmedUrls$p(PaywallWebViewPrewarmer p0) {
        return warmedUrls;
    }

    public static final void access$releaseInFlight(PaywallWebViewPrewarmer p0) {
        p0.releaseInFlight();
        return;
    }

    public static final void access$settle(PaywallWebViewPrewarmer p0, String p1) {
        p0.settle(p1);
        return;
    }

    private final boolean alreadyCovered(String p0) {
        warmedUrls.contains(p0);
        if (if-nez(Set.contains(..))) goto L_1b;
        inFlight.containsKey(p0);
        if (if-nez(Map.containsKey(..))) goto L_1b;
        queue.contains(p0);
        if (if-eqz(cp.contains(..))) goto L_19;
      L_19:
        return 0;
      L_1b:
        return 1;
    }

    public static void b(PaywallWebViewPrewarmer p0) {
        PaywallWebViewPrewarmer.begin$lambda$2(p0);
        return;
    }

    private final boolean begin(Context p0, String p1) {
        new pi4(0);
        e = this;
        i = p1;
        VarHandle.storeStoreFence();
        new PaywallWebViewPrewarmer$begin$view$1(this, p1);
        new PaywallWebViewPrewarmer$begin$view$2(this, p1);
        WebViewComponentViewKt.createWarmingWebView(p0, p1, new PaywallWebViewPrewarmer$begin$view$1(..), new PaywallWebViewPrewarmer$begin$view$2(..));
        new PaywallWebViewPrewarmer$InFlightWarm(WebViewComponentViewKt.createWarmingWebView(..), new pi4(..));
        inFlight.put(p1, new PaywallWebViewPrewarmer$InFlightWarm(..));
        WebView.loadUrl(p1);
        mainHandler.postDelayed(new pi4(..), 3000L, new PaywallWebViewPrewarmer$InFlightWarm(..));
        new StringBuilder("Paywalls V2 web_view warming the http cache for '");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return 1;
        new StringBuilder("Paywalls V2 web_view could not be prewarmed: ");
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        Logger.INSTANCE.release("'.");
        new oi4(1);
        e = Logger.INSTANCE;
        VarHandle.storeStoreFence();
        mainHandler.post(new oi4(..));
        return 0;
    }

    private static final void begin$lambda$1(PaywallWebViewPrewarmer p0, String p1) {
        Logger.INSTANCE.d("Paywalls V2 web_view cache warm stalled; moving on to the next URL.");
        p0.finishWarm(p1);
        return;
    }

    private static final void begin$lambda$2(PaywallWebViewPrewarmer p0) {
        p0.startAvailable();
        return;
    }

    public static void c(PaywallWebViewPrewarmer p0, String p1) {
        PaywallWebViewPrewarmer.begin$lambda$1(p0, p1);
        return;
    }

    public static void d(PaywallWebViewPrewarmer p0, String p1) {
        PaywallWebViewPrewarmer.settle$lambda$3(p0, p1);
        return;
    }

    public static void e(PaywallWebViewPrewarmer p0) {
        p0.releaseInFlight();
        return;
    }

    private final void finishWarm(String p0) {
        PaywallWebViewPrewarmer.release(p0);
        if (if-eqz(PaywallWebViewPrewarmer.release(..))) goto L_9;
        PaywallWebViewPrewarmer.startAvailable();
      L_9:
        return;
    }

    private final boolean release(String p0) {
        inFlight.remove(p0);
        if (if-nez(AbstractMap.remove(..))) goto L_c;
        return 0;
      L_c:
        AbstractMap.remove(..).getScheduledTeardown();
        mainHandler.removeCallbacks(PaywallWebViewPrewarmer$InFlightWarm.getScheduledTeardown(..));
        AbstractMap.remove(..).getView();
        WebViewComponentViewKt.destroyPaywallWebView(PaywallWebViewPrewarmer$InFlightWarm.getView(..));
        return 1;
    }

    private final void releaseInFlight() {
        inFlight.keySet();
        LinkedHashMap.keySet(..).getClass();
        CollectionsKt.n0(LinkedHashMap.keySet(..));
        CollectionsKt.n0(..).iterator();
      L_13:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_23;
        Iterable.iterator(..).next();
        PaywallWebViewPrewarmer.release(Iterator.next(..));
      L_23:
        return;
    }

    private final void settle(String p0) {
        inFlight.get(p0);
        if (if-nez(LinkedHashMap.get(..))) goto L_b;
        return;
      L_b:
        warmedUrls.add(p0);
        LinkedHashMap.get(..).getScheduledTeardown();
        mainHandler.removeCallbacks(PaywallWebViewPrewarmer$InFlightWarm.getScheduledTeardown(..));
        new pi4(1);
        e = this;
        i = p0;
        VarHandle.storeStoreFence();
        LinkedHashMap.get(..).setScheduledTeardown(new pi4(..));
        LinkedHashMap.get(..).getScheduledTeardown();
        mainHandler.postDelayed(PaywallWebViewPrewarmer$InFlightWarm.getScheduledTeardown(..), 250L, new pi4(..));
        return;
    }

    private static final void settle$lambda$3(PaywallWebViewPrewarmer p0, String p1) {
        p0.finishWarm(p1);
        return;
    }

    private final void startAvailable() {
        if (if-lez(displayedComponents)) goto L_5;
      L_5:
        if (if-nez(applicationContext)) goto L_a;
      L_a:
        new PaywallWebViewPrewarmer$startAvailable$1(this);
        sk0.x(queue, new PaywallWebViewPrewarmer$startAvailable$1(..));
      L_14:
        inFlight.size();
        if (if-ge(AbstractMap.size(..), maxConcurrentWarms)) goto L_36;
        queue.isEmpty();
        if (if-eqz(cp.isEmpty(..))) goto L_28;
      L_28:
        0.removeFirst();
      L_2c:
        if (if-eqz(cp.removeFirst(..))) goto L_36;
        PaywallWebViewPrewarmer.begin(applicationContext, cp.removeFirst(..));
        if (if-nez(PaywallWebViewPrewarmer.begin(..))) goto L_14;
      L_36:
        return;
    }

    public final int getQueuedCount$revenuecatui_defaultsRelease() {
        queue.a();
        return cp.a(..);
    }

    public final int getWarmingCount$revenuecatui_defaultsRelease() {
        inFlight.size();
        return AbstractMap.size(..);
    }

    public final void markWarmed(String p0) {
        p0.getClass();
        warmedUrls.add(p0);
        return;
    }

    public final void onDisplayEnded() {
        if (if-nez(displayedComponents)) goto L_5;
      L_5:
        displayedComponents = displayedComponents;
        if (if-nez(displayedComponents)) goto L_1b;
        new oi4(2);
        e = this;
        VarHandle.storeStoreFence();
        mainHandler.post(new oi4(..));
      L_1b:
        return;
    }

    public final void onDisplayStarted(String p0) {
        p0.getClass();
        queue.remove(p0);
        displayedComponents = displayedComponents;
        if (if-le(displayedComponents, 1)) goto L_11;
        return;
      L_11:
        inFlight.keySet();
        LinkedHashMap.keySet(..).getClass();
        new ArrayList();
        LinkedHashMap.keySet(..).iterator();
      L_27:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        Iterable.iterator(..).next();
        warmedUrls.contains(Iterator.next(..));
        if (if-nez(Set.contains(..))) goto L_27;
        Intrinsics.c(Iterator.next(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_43;
      L_43:
        new ArrayList(..).add(Iterator.next(..));
      L_47:
        queue.addAll(0, new ArrayList(..));
        new oi4(0);
        e = this;
        VarHandle.storeStoreFence();
        mainHandler.post(new oi4(..));
        return;
    }

    public final void prewarm(Context p0, String p1) {
        p0.getClass();
        p1.getClass();
        WebViewUrlResolver.INSTANCE.resolve(p1);
        if (if-nez(WebViewUrlResolver.resolve(..))) goto L_27;
        new StringBuilder("Paywalls V2 web_view not prewarmed: URL must be https with no '{{' markers: '");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return;
      L_27:
        StringBuilder.toString(..).getApplicationContext();
        if (if-nez(applicationContext)) goto L_34;
        Context.getApplicationContext(..).registerComponentCallbacks(trimCallbacks);
      L_34:
        applicationContext = Context.getApplicationContext(..);
        Logger.INSTANCE.alreadyCovered("Paywalls V2 web_view not prewarmed: URL must be https with no '{{' markers: '");
        if (if-eqz(PaywallWebViewPrewarmer.alreadyCovered(..))) goto L_44;
        Logger.INSTANCE.d("Paywalls V2 web_view already warmed or warming this URL; skipping.");
      L_44:
        queue.addLast("Paywalls V2 web_view not prewarmed: URL must be https with no '{{' markers: '");
      L_49:
        Logger.INSTANCE.startAvailable();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewStartUp
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewStartUp {
    public static final int $stable;
    public static final PaywallWebViewStartUp INSTANCE;
    private static final Executor startUpExecutor;
    private static final AtomicBoolean started;

    static <clinit>() {
        new PaywallWebViewStartUp();
        INSTANCE = new PaywallWebViewStartUp(..);
        new AtomicBoolean(0);
        started = new AtomicBoolean(..);
        ExecutorsKt.a(DefaultIoScheduler.e);
        new PaywallWebViewStartUp(..).guarded$revenuecatui_defaultsRelease(ExecutorsKt.a(..));
        startUpExecutor = PaywallWebViewStartUp.guarded$revenuecatui_defaultsRelease(..);
        $stable = 8;
        return;
    }

    private PaywallWebViewStartUp() {
        new Object();
        return;
    }

    public static void a(Runnable p0) {
        PaywallWebViewStartUp.guarded$lambda$1$lambda$0(p0);
        return;
    }

    public static void b(Runnable p0, Executor p1) {
        PaywallWebViewStartUp.guarded$lambda$1(p1, p0);
        return;
    }

    public static void c(Context p0, Executor p1) {
        PaywallWebViewStartUp.startUp$lambda$2(p0, p1);
        return;
    }

    private static final void guarded$lambda$1(Executor p0, Runnable p1) {
        new l3(18);
        e = p1;
        VarHandle.storeStoreFence();
        p0.execute(new l3(..));
        return;
    }

    private static final void guarded$lambda$1$lambda$0(Runnable p0) {
        p0.run();
        return;
        new StringBuilder("Paywalls V2 WebView startup failed: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    private final void requestStartUp(Context p0, Executor p1) {
        xe4.o("MULTI_PROFILE");
        if (if-eqz(xe4.o(..))) goto L_b;
      L_b:
      L_d:
        mj5.b("Default");
        new HashSet(mj5.b(..));
        new Object();
        a = p1;
        b = new HashSet(..);
        VarHandle.storeStoreFence();
        new PaywallWebViewStartUp$requestStartUp$1();
        new p3(19);
        e = new Object(..);
        i = new PaywallWebViewStartUp$requestStartUp$1(..);
        v = p0;
        VarHandle.storeStoreFence();
        p1.execute(new p3(..));
        return;
        PaywallWebViewStartUp.started.set(0);
        new StringBuilder("Paywalls V2 WebView startup could not be triggered: ");
        new StringBuilder(..).append(new Object(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    public static void startUp$default(PaywallWebViewStartUp p0, Context p1, Executor p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.startUp(p1, PaywallWebViewStartUp.startUpExecutor);
        return;
    }

    private static final void startUp$lambda$2(Context p0, Executor p1) {
        p0.getClass();
        PaywallWebViewStartUp.INSTANCE.requestStartUp(p0, p1);
        return;
    }

    public final Executor guarded$revenuecatui_defaultsRelease(Executor p0) {
        p0.getClass();
        new qi4(0);
        e = p0;
        VarHandle.storeStoreFence();
        return new qi4(..);
    }

    public final void resetForTesting$revenuecatui_defaultsRelease() {
        PaywallWebViewStartUp.started.set(0);
        return;
    }

    public final void startUp(Context p0, Executor p1) {
        p0.getClass();
        p1.getClass();
        PaywallWebViewStartUp.started.compareAndSet(0, 1);
        if (if-nez(AtomicBoolean.compareAndSet(..))) goto L_11;
        return;
      L_11:
        p0.getApplicationContext();
        new lk2(5);
        e = Context.getApplicationContext(..);
        i = p1;
        VarHandle.storeStoreFence();
        p1.execute(new lk2(..));
        return;
        PaywallWebViewStartUp.started.set(0);
        new StringBuilder("Paywalls V2 WebView startup could not be triggered: ");
        new StringBuilder(..).append(Context.getApplicationContext(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewBridgeHolder
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewBridgeHolder {
    public static final int $stable = 8;
    private WebViewJavaScriptBridge bridge;

    public WebViewBridgeHolder() {
        new Object();
        return;
    }

    public final WebViewJavaScriptBridge getBridge() {
        return bridge;
    }

    public final void setBridge(WebViewJavaScriptBridge p0) {
        bridge = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentState
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewComponentState {
    public static final int $stable;
    private final Function0 customVariablesProvider;
    private final PackageAwareDelegate packageAwareDelegate;
    private final zt5 presentedPartial$delegate;
    private final Function0 selectedOfferEligibilityProvider;
    private final Function0 selectedPackageInfoProvider;
    private final Function0 selectedTabIndexProvider;
    private final Function0 stateStoreProvider;
    private final WebViewComponentStyle style;
    private final zt5 visible$delegate;
    private final uy3 windowSize$delegate;

    public WebViewComponentState(xu6 p0, WebViewComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        style = p1;
        selectedPackageInfoProvider = p2;
        selectedTabIndexProvider = p3;
        selectedOfferEligibilityProvider = p4;
        customVariablesProvider = p5;
        stateStoreProvider = p6;
        h.g(p0);
        windowSize$delegate = h.g(..);
        new PackageAwareDelegate(p1, p2, p3, p4);
        packageAwareDelegate = new PackageAwareDelegate(..);
        new WebViewComponentState$presentedPartial$2(new Object(..));
        h.e(new WebViewComponentState$presentedPartial$2(..));
        presentedPartial$delegate = h.e(..);
        new WebViewComponentState$visible$2(new Object(..));
        h.e(new WebViewComponentState$visible$2(..));
        visible$delegate = h.e(..);
        return;
    }

    public WebViewComponentState(xu6 p0, WebViewComponentStyle p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, Function0 p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(v0)) goto L_6;
      L_6:
        if (if-eqz(WebViewComponentState$1.INSTANCE)) goto L_15;
      L_e:
      L_15:
      L_17:
        new WebViewComponentState(p0, p1, p2, p3, p4, WebViewComponentState$1.INSTANCE, p6);
        return;
    }

    public static final Function0 access$getCustomVariablesProvider$p(WebViewComponentState p0) {
        return customVariablesProvider;
    }

    public static final PackageAwareDelegate access$getPackageAwareDelegate$p(WebViewComponentState p0) {
        return packageAwareDelegate;
    }

    public static final PresentedWebViewPartial access$getPresentedPartial(WebViewComponentState p0) {
        p0.getPresentedPartial();
        return WebViewComponentState.getPresentedPartial(..);
    }

    public static final Function0 access$getSelectedPackageInfoProvider$p(WebViewComponentState p0) {
        return selectedPackageInfoProvider;
    }

    public static final Function0 access$getStateStoreProvider$p(WebViewComponentState p0) {
        return stateStoreProvider;
    }

    public static final WebViewComponentStyle access$getStyle$p(WebViewComponentState p0) {
        return style;
    }

    public static final xu6 access$getWindowSize(WebViewComponentState p0) {
        p0.getWindowSize();
        return WebViewComponentState.getWindowSize(..);
    }

    private final PresentedWebViewPartial getPresentedPartial() {
        presentedPartial$delegate.getValue();
        return zt5.getValue(..);
    }

    private final xu6 getWindowSize() {
        windowSize$delegate.getValue();
        return zt5.getValue(..);
    }

    private final void setWindowSize(xu6 p0) {
        windowSize$delegate.setValue(p0);
        return;
    }

    public static void update$default(WebViewComponentState p0, xu6 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.update(0);
        return;
    }

    public final boolean getVisible() {
        zt5.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public final void update(xu6 p0) {
        if (if-eqz(p0)) goto L_5;
        WebViewComponentState.setWindowSize(p0);
      L_5:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentStateKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewComponentStateKt {
    public static final WebViewComponentState rememberUpdatedWebViewComponentState(WebViewComponentStyle p0, PaywallState$Loaded$Components p1, yo0 p2, int p3) {
        p0.getClass();
        p1.getClass();
        p2.e0(-2108781574);
        p2.e0(-201002809);
        if (if-le(-201002809, 32)) goto L_25;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_29;
      L_25:
        if (if-ne(gp0.f(..), 32)) goto L_2b;
      L_29:
      L_2b:
      L_2c:
        p2.Q();
        if (if-nez(0)) goto L_36;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_3e;
      L_36:
        new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1(p1);
        p2.o0(new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1(..));
      L_3e:
        p2.q(0);
        p2.e0(-201000604);
        if (if-le(-201002809, 32)) goto L_51;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_55;
      L_51:
        if (if-ne(gp0.f(..), 32)) goto L_57;
      L_55:
      L_57:
      L_58:
        p2.Q();
        if (if-nez(0)) goto L_60;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_68;
      L_60:
        new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1(p1);
        p2.o0(new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1(..));
      L_68:
        p2.q(0);
        p2.e0(-200998228);
        if (if-le(-201002809, 32)) goto L_7c;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_80;
      L_7c:
        if (if-ne(gp0.f(..), 32)) goto L_82;
      L_80:
      L_82:
      L_83:
        p2.Q();
        if (if-nez(0)) goto L_8b;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_93;
      L_8b:
        new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1(p1);
        p2.o0(new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1(..));
      L_93:
        p2.q(0);
        p2.e0(-200995895);
        if (if-le(-201002809, 32)) goto L_a6;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_aa;
      L_a6:
        if (if-ne(gp0.f(..), 32)) goto L_ac;
      L_aa:
      L_ac:
      L_ad:
        p2.Q();
        if (if-nez(0)) goto L_b5;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bd;
      L_b5:
        new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1(p1);
        p2.o0(new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1(..));
      L_bd:
        p2.q(0);
        p2.e0(-200993826);
        if (if-le(-201002809, 32)) goto L_d0;
        p2.f(p1);
        if (if-nez(gp0.f(..))) goto L_d6;
      L_d0:
        if (if-ne(gp0.f(..), 32)) goto L_d5;
      L_d5:
      L_d6:
        p2.Q();
        if (if-nez(0)) goto L_de;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_e6;
      L_de:
        new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1(p1);
        p2.o0(new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1(..));
      L_e6:
        p2.q(0);
        WebViewComponentStateKt.rememberUpdatedWebViewComponentState(p0, new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1(..), new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1(..), new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1(..), new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1(..), new WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1(..), p2, p1);
        p2.q(0);
        return WebViewComponentStateKt.rememberUpdatedWebViewComponentState(..);
    }

    private static final WebViewComponentState rememberUpdatedWebViewComponentState(WebViewComponentStyle p0, Function0 p1, Function0 p2, Function0 p3, Function0 p4, Function0 p5, yo0 p6, int p7) {
        p6.e0(-562085384);
        nf4.j(0, p6);
        a.a();
        p6.e0(-200973577);
        if (if-le(-200973577, 4)) goto L_28;
        p6.f(p0);
        if (if-nez(gp0.f(..))) goto L_2c;
      L_28:
        if (if-ne(gp0.f(..), 4)) goto L_2e;
      L_2c:
      L_2e:
      L_2f:
        p6.Q();
        if (if-nez(0)) goto L_39;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_48;
      L_39:
        new WebViewComponentState(wu6.a(..), p0, p1, p2, p3, p4, p5);
        p6.o0(new WebViewComponentState(..));
      L_48:
        p6.q(0);
        new WebViewComponentState(..).update(wu6.a(..));
        p6.q(0);
        return new WebViewComponentState(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewComponentViewKt {
    private static final int AUTOPLAY_REVEAL_FALLBACK_MS = 5000;
    public static final int FIT_PLACEHOLDER_HEIGHT = 100;
    public static final int FIT_PLACEHOLDER_WIDTH = 300;
    public static final String PAYWALL_PROFILE_NAME = "com.revenuecat.paywall";

    public static final void WebViewComponentView(WebViewComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, yo0 p3, int p4, int p5) {
        p0.getClass();
        p1.getClass();
        p3.g0(-860685470);
        if (if-eqz(-860685470)) goto L_1e;
      L_1e:
        if (if-nez(-860685470)) goto L_2d;
        p3.f(p0);
        if (if-eqz(gp0.f(..))) goto L_2a;
      L_2a:
      L_2b:
      L_2d:
      L_2e:
        if (if-eqz(v6)) goto L_35;
      L_35:
        if (if-nez(v6)) goto L_45;
        p3.f(p1);
        if (if-eqz(gp0.f(..))) goto L_42;
      L_42:
      L_44:
      L_45:
        if (if-eqz(16)) goto L_4e;
      L_4b:
      L_4e:
        if (if-nez(p2)) goto L_4b;
        p3.f(p2);
        if (if-eqz(gp0.f(..))) goto L_5d;
      L_5d:
      L_5f:
      L_60:
        if (if-ne(128, 146)) goto L_74;
        p3.F();
        if (if-nez(gp0.F(..))) goto L_6d;
      L_6d:
        p3.Y();
      L_71:
      L_74:
        if (if-eqz(16)) goto L_79;
      L_79:
      L_7a:
        WebViewComponentStateKt.rememberUpdatedWebViewComponentState(p0, p1, p3, p2);
        WebViewComponentState.getVisible();
        if (if-nez(WebViewComponentState.getVisible(..))) goto L_99;
        p3.u();
        if (if-eqz(gp0.u(..))) goto L_30a;
        new WebViewComponentViewKt$WebViewComponentView$1(p0, p1, p2, p3, p5);
        d = new WebViewComponentViewKt$WebViewComponentView$1(..);
        return;
      L_99:
        p0.getUrl();
        gp0.e0(-1124707722);
        gp0.f(WebViewComponentStyle.getUrl(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_b2;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_bf;
      L_b2:
        p0.getUrl();
        WebViewUrlResolver.INSTANCE.resolve(WebViewComponentStyle.getUrl(..));
        gp0.o0(WebViewUrlResolver.resolve(..));
      L_bf:
        gp0.q(0);
        p0.getComponentId();
        p0.getUrl();
        gp0.e0(-1124702432);
        gp0.f(WebViewUrlResolver.resolve(..));
        if (if-ne(gp0.u(..), p5)) goto L_dc;
      L_dc:
      L_dd:
        gp0.f(WebViewComponentStyle.getComponentId(..));
        gp0.Q();
        if (if-nez(0)) goto L_eb;
        if (if-ne(gp0.Q(..), xo0.a)) goto L_f4;
      L_eb:
        new WebViewComponentViewKt$WebViewComponentView$2$1(WebViewUrlResolver.resolve(..), p0, WebViewComponentStyle.getComponentId(..), 0);
        gp0.o0(new WebViewComponentViewKt$WebViewComponentView$2$1(..));
      L_f4:
        gp0.q(0);
        tj1.f(WebViewComponentStyle.getUrl(..), WebViewComponentStyle.getComponentId(..), new WebViewComponentViewKt$WebViewComponentView$2$1(..), new WebViewComponentViewKt$WebViewComponentView$1(..));
        if (if-nez(WebViewUrlResolver.resolve(..))) goto L_112;
        gp0.u();
        if (if-eqz(gp0.u(..))) goto L_30a;
        new WebViewComponentViewKt$WebViewComponentView$3(p0, p1, p2, p4, p5);
        d = new WebViewComponentViewKt$WebViewComponentView$3(..);
        return;
      L_112:
        StringsKt.N(p1);
        if (if-eqz(StringsKt.N(..))) goto L_12e;
        gp0.u();
        if (if-eqz(gp0.u(..))) goto L_30a;
        new WebViewComponentViewKt$WebViewComponentView$4(p0, p1, p2, p4, p5);
        d = new WebViewComponentViewKt$WebViewComponentView$4(..);
        return;
      L_12e:
        p0.getSize();
        WebViewComponentStyle.getSize(..).getWidth();
        p0.getSize();
        WebViewComponentStyle.getSize(..).getHeight();
        new WebViewIdentity(WebViewUrlResolver.resolve(..), p1, Size.getWidth(..), Size.getHeight(..));
        gp0.c0(-1124667004, new WebViewIdentity(..));
        gp0.e0(-1124670674);
        gp0.Q();
        if (if-ne(gp0.Q(..), gp0.u(..))) goto L_162;
        new tg4(0);
        gp0.o0(new tg4(..));
      L_162:
        sx2.g(-1124668498, new WebViewComponentViewKt$WebViewComponentView$4(..), 0);
        if (if-ne(sx2.g(..), gp0.u(..))) goto L_176;
        new tg4(0);
        gp0.o0(new tg4(..));
      L_176:
        sx2.g(-1124666577, new WebViewComponentViewKt$WebViewComponentView$4(..), 0);
        if (if-ne(sx2.g(..), gp0.u(..))) goto L_18b;
        h.g(Boolean.FALSE);
        gp0.o0(h.g(..));
      L_18b:
        sx2.g(-1124661265, new WebViewComponentViewKt$WebViewComponentView$4(..), 0);
        if (if-ne(sx2.g(..), gp0.u(..))) goto L_19f;
        new WebViewBridgeHolder();
        gp0.o0(new WebViewBridgeHolder(..));
      L_19f:
        sx2.g(-1124642897, new WebViewComponentViewKt$WebViewComponentView$4(..), 0);
        if (if-ne(sx2.g(..), gp0.u(..))) goto L_1b4;
        h.g(Boolean.FALSE);
        gp0.o0(h.g(..));
      L_1b4:
        sx2.g(-1124640529, new WebViewComponentViewKt$WebViewComponentView$4(..), 0);
        if (if-ne(sx2.g(..), gp0.u(..))) goto L_1c8;
        h.g(Boolean.FALSE);
        gp0.o0(h.g(..));
      L_1c8:
        gp0.q(0);
        h.g(..).getValue();
        zt5.getValue(..).booleanValue();
        h.g(..).getValue();
        zt5.getValue(..).booleanValue();
        p0.getSize();
        WebViewComponentViewKt.WebViewComponentView$lambda$3(new tg4(..));
        WebViewComponentViewKt.WebViewComponentView$lambda$6(new tg4(..));
        gp0.e0(-1124633917);
        gp0.f(WebViewComponentStyle.getSize(..));
        gp0.d(WebViewComponentViewKt.WebViewComponentView$lambda$3(..));
        gp0.d(WebViewComponentViewKt.WebViewComponentView$lambda$6(..));
        gp0.g(Boolean.booleanValue(..));
        gp0.g(Boolean.booleanValue(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_215;
        if (if-ne(gp0.Q(..), gp0.u(..))) goto L_228;
      L_215:
        p0.getSize();
        WebViewComponentViewKt.WebViewComponentView$lambda$3(new tg4(..));
        WebViewComponentViewKt.WebViewComponentView$lambda$6(new tg4(..));
        WebViewComponentViewKt.webViewEffectiveSize(WebViewComponentStyle.getSize(..), WebViewComponentViewKt.WebViewComponentView$lambda$3(..), WebViewComponentViewKt.WebViewComponentView$lambda$6(..), Boolean.booleanValue(..), Boolean.booleanValue(..));
        gp0.o0(WebViewComponentViewKt.webViewEffectiveSize(..));
      L_228:
        gp0.q(0);
        WebViewComponentViewKt.WebViewComponentView$lambda$9(h.g(..));
        if (if-nez(WebViewComponentViewKt.WebViewComponentView$lambda$9(..))) goto L_2ee;
        p0.getSize();
        WebViewComponentStyle.getSize(..).getWidth();
        gp0.e0(-1124520270);
        gp0.Q();
        if (if-ne(gp0.Q(..), gp0.u(..))) goto L_254;
        new WebViewComponentViewKt$WebViewComponentView$5$1(h.g(..));
        gp0.o0(new WebViewComponentViewKt$WebViewComponentView$5$1(..));
      L_254:
        gp0.q(0);
        ModifierExtensionsKt.conditional(p2, Size.getWidth(..), new WebViewComponentViewKt$WebViewComponentView$5$1(..));
        p0.getSize();
        WebViewComponentStyle.getSize(..).getHeight();
        gp0.e0(-1124514060);
        gp0.Q();
        if (if-ne(gp0.Q(..), gp0.u(..))) goto L_27c;
        new WebViewComponentViewKt$WebViewComponentView$6$1(h.g(..));
        gp0.o0(new WebViewComponentViewKt$WebViewComponentView$6$1(..));
      L_27c:
        gp0.q(0);
        ModifierExtensionsKt.conditional(ModifierExtensionsKt.conditional(..), Size.getHeight(..), new WebViewComponentViewKt$WebViewComponentView$6$1(..));
        SizeKt.size$default(ModifierExtensionsKt.conditional(..), WebViewComponentViewKt.webViewEffectiveSize(..), 0, 0, 6, 0);
        nx3.x(SizeKt.size$default(..));
        gp0.e0(-1124613547);
        gp0.f(WebViewUrlResolver.resolve(..));
        gp0.f(new WebViewIdentity(..));
        gp0.h(new WebViewBridgeHolder(..));
        gp0.Q();
        if (if-nez(gp0.f(..))) goto L_2b2;
        if (if-ne(gp0.Q(..), gp0.u(..))) goto L_2bd;
      L_2b2:
        new WebViewComponentViewKt$WebViewComponentView$7$1(WebViewUrlResolver.resolve(..), new WebViewIdentity(..), new WebViewBridgeHolder(..), new tg4(..), new tg4(..), h.g(..));
        gp0.o0(new WebViewComponentViewKt$WebViewComponentView$7$1(..));
      L_2bd:
        gp0.q(0);
        gp0.e0(-1124542503);
        gp0.h(new WebViewBridgeHolder(..));
        gp0.Q();
        if (if-nez(gp0.h(..))) goto L_2d5;
        if (if-ne(gp0.Q(..), gp0.u(..))) goto L_2dd;
      L_2d5:
        new WebViewComponentViewKt$WebViewComponentView$8$1(new WebViewBridgeHolder(..));
        gp0.o0(new WebViewComponentViewKt$WebViewComponentView$8$1(..));
      L_2dd:
        gp0.q(0);
        c.b(new WebViewComponentViewKt$WebViewComponentView$7$1(..), nx3.x(..), new WebViewComponentViewKt$WebViewComponentView$8$1(..), 0, new WebViewComponentViewKt$WebViewComponentView$4(..), 0, 20);
      L_2ee:
      L_2f0:
        gp0.q(0);
      L_2f5:
        gp0.u();
        if (if-eqz(gp0.u(..))) goto L_30a;
        new WebViewComponentViewKt$WebViewComponentView$9(p0, p1, 0, p4, p5);
        d = new WebViewComponentViewKt$WebViewComponentView$9(..);
      L_30a:
        return;
    }

    private static final void WebViewComponentView$lambda$10(uy3 p0, boolean p1) {
        Boolean.valueOf(p1);
        p0.setValue(Boolean.valueOf(..));
        return;
    }

    private static final int WebViewComponentView$lambda$3(zx3 p0) {
        p0.k();
        return tg4.k(..);
    }

    private static final void WebViewComponentView$lambda$4(zx3 p0, int p1) {
        p0.l(p1);
        return;
    }

    private static final int WebViewComponentView$lambda$6(zx3 p0) {
        p0.k();
        return tg4.k(..);
    }

    private static final void WebViewComponentView$lambda$7(zx3 p0, int p1) {
        p0.l(p1);
        return;
    }

    private static final boolean WebViewComponentView$lambda$9(uy3 p0) {
        p0.getValue();
        zt5.getValue(..).booleanValue();
        return Boolean.booleanValue(..);
    }

    public static final void access$WebViewComponentView$lambda$10(uy3 p0, boolean p1) {
        WebViewComponentViewKt.WebViewComponentView$lambda$10(p0, p1);
        return;
    }

    public static final void access$WebViewComponentView$lambda$4(zx3 p0, int p1) {
        WebViewComponentViewKt.WebViewComponentView$lambda$4(p0, p1);
        return;
    }

    public static final void access$WebViewComponentView$lambda$7(zx3 p0, int p1) {
        WebViewComponentViewKt.WebViewComponentView$lambda$7(p0, p1);
        return;
    }

    public static final void applyFullSizeLayoutParams(WebView p0) {
        p0.getClass();
        new ViewGroup$LayoutParams(-1, -1);
        p0.setLayoutParams(new ViewGroup$LayoutParams(..));
        return;
    }

    public static final void applyPaywallProfile(WebView p0) {
        p0.getClass();
        xe4.o("MULTI_PROFILE");
        if (if-nez(xe4.o(..))) goto L_e;
        return;
      L_e:
        nr6.e.a();
        if (if-eqz(mr6.a(..))) goto L_67;
        if (if-nez(h43.i)) goto L_2e;
        or6.a.getProfileStore();
        new h43(10);
        e = rr6.getProfileStore(..);
        VarHandle.storeStoreFence();
        i = new h43(..);
      L_2e:
        h43.i.getClass();
        nr6.e.a();
        if (if-eqz(mr6.a(..))) goto L_62;
        e.getOrCreateProfile("com.revenuecat.paywall");
        t40.q(ProfileBoundaryInterface.class, ProfileStoreBoundaryInterface.getOrCreateProfile(..));
        nr6.e.a();
        if (if-eqz(mr6.a(..))) goto L_5b;
        lr6.c(p0);
        a.setProfile("com.revenuecat.paywall");
        return;
      L_5b:
        nr6.a();
        throw nr6.a(..);
      L_62:
        nr6.a();
        throw nr6.a(..);
      L_67:
        nr6.a();
        throw nr6.a(..);
      L_6c:
        new StringBuilder("Paywalls V2 web_view could not use an isolated profile; using the default. ");
        new StringBuilder(..).append(nr6.a(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    private static final void configure(WebView p0, String p1, boolean p2, Function0 p3, Function0 p4, Function0 p5) {
        p0.setBackgroundColor(0);
        p0.setVerticalScrollBarEnabled(0);
        p0.setHorizontalScrollBarEnabled(0);
        p0.setOverScrollMode(2);
        p0.getSettings();
        WebView.getSettings(..).setAllowContentAccess(0);
        p0.getSettings();
        WebView.getSettings(..).setAllowFileAccess(0);
        p0.getSettings();
        WebView.getSettings(..).setCacheMode(-1);
        p0.getSettings();
        WebView.getSettings(..).setDomStorageEnabled(1);
        p0.getSettings();
        WebView.getSettings(..).setJavaScriptEnabled(1);
        p0.getSettings();
        WebView.getSettings(..).setMixedContentMode(1);
        p0.getSettings();
        WebView.getSettings(..).setGeolocationEnabled(0);
        p0.getSettings();
        WebView.getSettings(..).setSupportZoom(0);
        p0.getSettings();
        WebView.getSettings(..).setBuiltInZoomControls(0);
        p0.getSettings();
        WebView.getSettings(..).setDisplayZoomControls(0);
        p0.getSettings();
        WebView.getSettings(..).setMediaPlaybackRequiresUserGesture(p2);
        new PaywallWebViewClient(p1, p3, p4, p5);
        p0.setWebViewClient(new PaywallWebViewClient(..));
        Purchases.Companion.getLogLevel();
        Purchases$Companion.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_7c;
        new WebViewComponentViewKt$configure$1();
        p0.setWebChromeClient(new WebViewComponentViewKt$configure$1(..));
      L_7c:
        return;
    }

    public static final ConfiguredPaywallWebView createPaywallWebView(Context p0, WebViewIdentity p1, Function2 p2, Function0 p3, Function0 p4, Function0 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        p1.getResolvedUrl();
        WebViewOriginsKt.toOriginOrNull(WebViewIdentity.getResolvedUrl(..));
        WebViewComponentViewKt.newPaywallWebView(p0);
        p1.getComponentId();
        p1.getResolvedUrl();
        p1.getSizeToContentWidth();
        p1.getSizeToContentHeight();
        new WebViewComponentViewKt$createPaywallWebView$4$bridge$1(new Object(..), p4);
        new WebViewJavaScriptBridge(WebViewComponentViewKt.newPaywallWebView(..), WebViewIdentity.getComponentId(..), WebViewIdentity.getResolvedUrl(..), WebViewIdentity.getSizeToContentWidth(..), WebViewIdentity.getSizeToContentHeight(..), p2, p3, new WebViewComponentViewKt$createPaywallWebView$4$bridge$1(..));
        new WebViewJavaScriptBridge(..).attach();
        if (if-eqz(d)) goto L_54;
        WebViewComponentViewKt.releasePaywallWebView(WebViewComponentViewKt.newPaywallWebView(..), new WebViewJavaScriptBridge(..));
        return 0;
      L_52:
      L_54:
        new WebViewComponentViewKt$createPaywallWebView$4$1(new WebViewJavaScriptBridge(..));
        WebViewComponentViewKt.configure(WebViewComponentViewKt.newPaywallWebView(..), WebViewOriginsKt.toOriginOrNull(..), 1, new WebViewComponentViewKt$createPaywallWebView$4$1(..), new Object(..), p5);
        new WebViewComponentViewKt$createPaywallWebView$4$2(WebViewComponentViewKt.newPaywallWebView(..));
        WebViewGestureOwnershipProbeKt.installGestureOwnershipProbe(WebViewComponentViewKt.newPaywallWebView(..), WebViewOriginsKt.toOriginOrNull(..), new WebViewComponentViewKt$createPaywallWebView$4$2(..));
        WebViewComponentViewKt.disableTapHighlight(WebViewComponentViewKt.newPaywallWebView(..), WebViewOriginsKt.toOriginOrNull(..));
        WebViewComponentViewKt.hideAutoplayVideoUntilPlaying(WebViewComponentViewKt.newPaywallWebView(..), WebViewOriginsKt.toOriginOrNull(..));
        new ConfiguredPaywallWebView(WebViewComponentViewKt.newPaywallWebView(..), new WebViewJavaScriptBridge(..));
        return new ConfiguredPaywallWebView(..);
      L_77:
        WebViewComponentViewKt.destroyPaywallWebView(new WebViewComponentViewKt$createPaywallWebView$4$1(..));
        throw new ConfiguredPaywallWebView(..);
    }

    public static ConfiguredPaywallWebView createPaywallWebView$default(Context p0, WebViewIdentity p1, Function2 p2, Function0 p3, Function0 p4, Function0 p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(WebViewComponentViewKt$createPaywallWebView$1.INSTANCE)) goto L_d;
      L_d:
        if (if-eqz(WebViewComponentViewKt$createPaywallWebView$1.INSTANCE)) goto L_14;
      L_14:
        WebViewComponentViewKt.createPaywallWebView(p0, p1, WebViewComponentViewKt$createPaywallWebView$1.INSTANCE, WebViewComponentViewKt$createPaywallWebView$2.INSTANCE, p4, WebViewComponentViewKt$createPaywallWebView$3.INSTANCE);
        return WebViewComponentViewKt.createPaywallWebView(..);
    }

    public static final PaywallWebView createWarmingWebView(Context p0, String p1, Function0 p2, Function0 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        WebViewComponentViewKt.newPaywallWebView(p0);
        WebViewOriginsKt.toOriginOrNull(p1);
        WebViewComponentViewKt.configure(WebViewComponentViewKt.newPaywallWebView(..), WebViewOriginsKt.toOriginOrNull(..), 0, WebViewComponentViewKt$createWarmingWebView$1$1.INSTANCE, p2, p3);
        return WebViewComponentViewKt.newPaywallWebView(..);
        WebViewComponentViewKt.destroyPaywallWebView(WebViewComponentViewKt.newPaywallWebView(..));
        throw v0;
    }

    public static final void destroyPaywallWebView(WebView p0) {
        p0.getClass();
        p0.stopLoading();
        new WebViewClient();
        p0.setWebViewClient(new WebViewClient(..));
        p0.destroy();
        return;
    }

    private static final Object destroyingOnFailure(PaywallWebView p0, Function1 p1) {
        p1.invoke(p0);
        return Function1.invoke(..);
        WebViewComponentViewKt.destroyPaywallWebView(Function1.invoke(..));
        throw p1;
    }

    public static final void disableTapHighlight(WebView p0, String p1) {
        p0.getClass();
        xe4.o("DOCUMENT_START_SCRIPT");
        if (if-nez(xe4.o(..))) goto L_c;
      L_c:
        if (if-nez(p1)) goto L_f;
      L_e:
        return;
      L_f:
        mj5.b(p1);
        lr6.a(p0, "document.documentElement.style.webkitTapHighlightColor = 'transparent';", mj5.b(..));
        return;
        new StringBuilder("Failed to disable webkit tap highlight: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    public static final void hideAutoplayVideoUntilPlaying(WebView p0, String p1) {
        p0.getClass();
        xe4.o("DOCUMENT_START_SCRIPT");
        if (if-nez(xe4.o(..))) goto L_c;
        return;
      L_c:
        if (if-nez(p1)) goto L_12;
      L_12:
        mj5.b("*");
        lr6.a(p0, "(function () {\n  var style = document.createElement('style');\n  style.textContent = 'video[autoplay]:not([data-rc-playing]){opacity:0!important}';\n  document.documentElement.appendChild(style);\n  function reveal(video) { video.setAttribute('data-rc-playing', ''); }\n  document.addEventListener('playing', function (event) { reveal(event.target); }, true);\n  // Armed per element on `loadstart` so videos added after load are covered too.\n  document.addEventListener('loadstart', function (event) {\n    var video = event.target;\n    setTimeout(function () { reveal(video); }, 5000);\n  }, true);\n})();", mj5.b(..));
        return;
        new StringBuilder("Failed to install web_view autoplay video reveal: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    public static final FrameLayout hostedInFrameLayout(WebView p0) {
        p0.getClass();
        p0.getContext();
        new FrameLayout(View.getContext(..));
        new ViewGroup$LayoutParams(-1, -1);
        new FrameLayout(..).setLayoutParams(new ViewGroup$LayoutParams(..));
        new FrameLayout(..).addView(p0);
        return new FrameLayout(..);
    }

    private static final PaywallWebView newPaywallWebView(Context p0) {
        new PaywallWebView(p0);
        WebViewComponentViewKt.applyFullSizeLayoutParams(new PaywallWebView(..));
        WebViewComponentViewKt.applyPaywallProfile(new PaywallWebView(..));
        return new PaywallWebView(..);
        WebViewComponentViewKt.destroyPaywallWebView(new PaywallWebView(..));
        throw p0;
    }

    public static final void releasePaywallWebView(WebView p0, WebViewJavaScriptBridge p1) {
        p0.getClass();
        if (if-eqz(p1)) goto L_8;
        p1.release();
      L_8:
        WebViewGestureOwnershipProbeKt.removeGestureOwnershipProbe(p0);
        WebViewComponentViewKt.destroyPaywallWebView(p0);
        return;
    }

    public static final SizeConstraint resolveAxis-BzPDsQc(SizeConstraint p0, int p1, int p2, boolean p3) {
        p0.getClass();
        if (if-eqz(v0)) goto L_1f;
        if (if-lez(p1)) goto L_f;
      L_f:
        uh6.e.getDefault-0hXNFcg();
        if (if-eqz(SizeConstraint$Fit.getDefault-0hXNFcg(..))) goto L_1a;
      L_1a:
      L_1b:
        new SizeConstraint$Fixed(p2, 0);
        return new SizeConstraint$Fixed(..);
      L_1f:
        if (if-eqz(v0)) goto L_31;
        if (if-eqz(new SizeConstraint$Fixed(..))) goto L_30;
        if (if-lez(p2)) goto L_2c;
      L_2c:
      L_2d:
        new SizeConstraint$Fixed(uh6.e, 0);
      L_30:
        return new SizeConstraint$Fixed(..);
      L_31:
        if (if-eqz(uh6.e)) goto L_36;
        return new SizeConstraint$Fixed(..);
      L_36:
        ra0.d();
        return 0;
    }

    public static final Size webViewEffectiveSize(Size p0, int p1, int p2, boolean p3, boolean p4) {
        p0.getClass();
        p0.getWidth();
        WebViewComponentViewKt.resolveAxis-BzPDsQc(Size.getWidth(..), p1, 300, p3);
        p0.getHeight();
        WebViewComponentViewKt.resolveAxis-BzPDsQc(Size.getHeight(..), p2, 100, p4);
        new Size(WebViewComponentViewKt.resolveAxis-BzPDsQc(..), WebViewComponentViewKt.resolveAxis-BzPDsQc(..));
        return new Size(..);
    }

    public static Size webViewEffectiveSize$default(Size p0, int p1, int p2, boolean p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_b;
      L_b:
        WebViewComponentViewKt.webViewEffectiveSize(p0, p1, p2, 0, 0);
        return WebViewComponentViewKt.webViewEffectiveSize(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewEnvelope {
    private static final KSerializer[] $childSerializers = null;
    public static final int $stable = 0;
    public static final String CHANNEL = "rc-web-components";
    public static final WebViewEnvelope$Companion Companion = null;
    public static final int DEFAULT_PROTOCOL_VERSION = 1;
    public static final String NATIVE_OBJECT_NAME = "rcWebComponents";
    public static final String RECEIVE_FUNCTION = "__rcWebComponentsReceive";
    private static final xu2 json;
    private final String channel;
    private final String componentId;
    private final String error;
    private final String id;
    private final WebViewEnvelope$Kind kind;
    private final c payload;
    private final int protocolVersion;
    private final String type;

    static <clinit>() {
        new WebViewEnvelope$Companion(0);
        Companion = new WebViewEnvelope$Companion(..);
        $stable = 8;
        WebViewEnvelope$Kind.Companion.serializer();
        $childSerializers = 8;
        db7.a(WebViewEnvelope$Companion$json$1.INSTANCE);
        json = db7.a(..);
        return;
    }

    public WebViewEnvelope(int p0, String p1, int p2, WebViewEnvelope$Kind p3, String p4, String p5, String p6, c p7, String p8, ih5 p9) {
        if (if-ne(15, p9)) goto L_37;
        new Object();
        channel = p1;
        protocolVersion = p2;
        kind = p3;
        componentId = p4;
        if (if-nez(p1)) goto L_19;
        type = 0;
      L_19:
        type = p5;
      L_1b:
        if (if-nez(p1)) goto L_22;
        id = 0;
      L_22:
        id = p6;
      L_24:
        if (if-nez(p1)) goto L_2b;
        payload = 0;
      L_2b:
        payload = p7;
      L_2d:
        if (if-nez(p0)) goto L_34;
        error = 0;
        return;
      L_34:
        error = p8;
        return;
      L_37:
        WebViewEnvelope$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 15, WebViewEnvelope$$serializer.getDescriptor(..));
        throw 0;
    }

    public WebViewEnvelope(String p0, int p1, WebViewEnvelope$Kind p2, String p3, String p4, String p5, c p6, String p7) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        channel = p0;
        protocolVersion = p1;
        kind = p2;
        componentId = p3;
        type = p4;
        id = p5;
        payload = p6;
        error = p7;
        return;
    }

    public WebViewEnvelope(String p0, int p1, WebViewEnvelope$Kind p2, String p3, String p4, String p5, c p6, String p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_11;
      L_11:
        if (if-eqz(p9)) goto L_16;
      L_16:
        if (if-eqz(p8)) goto L_24;
      L_24:
      L_2d:
        new WebViewEnvelope("rc-web-components", this, "rc-web-components", p1, p2, p3, 0, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return WebViewEnvelope.$childSerializers;
    }

    public static final xu2 access$getJson$cp() {
        return WebViewEnvelope.json;
    }

    public static WebViewEnvelope copy$default(WebViewEnvelope p0, String p1, int p2, WebViewEnvelope$Kind p3, String p4, String p5, String p6, c p7, String p8, int p9, Object p10) {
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
        p0.copy(channel, protocolVersion, kind, componentId, type, id, payload, error);
        return WebViewEnvelope.copy(..);
    }

    public static void getChannel$annotations() {
        return;
    }

    public static void getComponentId$annotations() {
        return;
    }

    public static void getProtocolVersion$annotations() {
        return;
    }

    public static final void write$Self$revenuecatui_defaultsRelease(WebViewEnvelope p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, channel);
        p1.N(1, protocolVersion, p2);
        p1.V(p2, 2, WebViewEnvelope.$childSerializers, kind);
        p1.U(p2, 3, componentId);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_25;
      L_25:
        if (if-eqz(type)) goto L_31;
      L_29:
        p1.A(p2, 4, bw5.a, type);
      L_31:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_38;
      L_38:
        if (if-eqz(id)) goto L_44;
      L_3c:
        p1.A(p2, 5, bw5.a, id);
      L_44:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4b;
      L_4b:
        if (if-eqz(payload)) goto L_57;
      L_4f:
        p1.A(p2, 6, mw2.a, payload);
      L_57:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5e;
      L_5e:
        if (if-eqz(error)) goto L_6a;
      L_62:
        p1.A(p2, 7, bw5.a, error);
      L_6a:
        return;
    }

    public final String component1() {
        return channel;
    }

    public final int component2() {
        return protocolVersion;
    }

    public final WebViewEnvelope$Kind component3() {
        return kind;
    }

    public final String component4() {
        return componentId;
    }

    public final String component5() {
        return type;
    }

    public final String component6() {
        return id;
    }

    public final c component7() {
        return payload;
    }

    public final String component8() {
        return error;
    }

    public final WebViewEnvelope copy(String p0, int p1, WebViewEnvelope$Kind p2, String p3, String p4, String p5, c p6, String p7) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new WebViewEnvelope(p0, p1, p2, p3, p4, p5, p6, p7);
        return new WebViewEnvelope(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(channel, channel);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(protocolVersion, protocolVersion)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(kind, kind)) goto L_25;
        return 0;
      L_25:
        Intrinsics.c(componentId, componentId);
        if (if-nez(Intrinsics.c(..))) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        Intrinsics.c(payload, payload);
        if (if-nez(Intrinsics.c(..))) goto L_51;
        return 0;
      L_51:
        Intrinsics.c(error, error);
        if (if-nez(Intrinsics.c(..))) goto L_5c;
        return 0;
      L_5c:
        return 1;
    }

    public final String getChannel() {
        return channel;
    }

    public final String getComponentId() {
        return componentId;
    }

    public final String getError() {
        return error;
    }

    public final String getId() {
        return id;
    }

    public final WebViewEnvelope$Kind getKind() {
        return kind;
    }

    public final c getPayload() {
        return payload;
    }

    public final int getProtocolVersion() {
        return protocolVersion;
    }

    public final String getType() {
        return type;
    }

    public int hashCode() {
        channel.hashCode();
        sx2.a(protocolVersion, String.hashCode(..), 31);
        kind.hashCode();
        xp5.f(Object.hashCode(..), componentId, 31);
        if (if-nez(type)) goto L_24;
      L_24:
        0.hashCode();
      L_28:
        if (if-nez(id)) goto L_30;
      L_30:
        0.hashCode();
      L_34:
        if (if-nez(payload)) goto L_3c;
      L_3c:
        d.hashCode();
      L_42:
        if (if-nez(error)) goto L_49;
      L_49:
        error.hashCode();
      L_4d:
        return xp5.f(..);
    }

    public final String toJsonString() {
        WebViewEnvelope.Companion.serializer();
        WebViewEnvelope.json.d(WebViewEnvelope$Companion.serializer(..), this);
        return xu2.d(..);
    }

    public String toString() {
        new StringBuilder("WebViewEnvelope(channel=");
        new StringBuilder(..).append(channel);
        new StringBuilder(..).append(", protocolVersion=");
        new StringBuilder(..).append(protocolVersion);
        new StringBuilder(..).append(", kind=");
        new StringBuilder(..).append(kind);
        new StringBuilder(..).append(", componentId=");
        new StringBuilder(..).append(componentId);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", payload=");
        new StringBuilder(..).append(payload);
        new StringBuilder(..).append(", error=");
        sx2.r(new StringBuilder(..), error, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewGestureOwnershipProbeKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewGestureOwnershipProbeKt {
    private static final String GESTURE_PROBE_OBJECT_NAME = "rcPaywallGestureProbe";
    private static final String GESTURE_PROBE_SCRIPT = "(function () {\n  var name = 'rcPaywallGestureProbe';\n  var ELEMENT_NODE = Node.ELEMENT_NODE;\n  function isRootScroller(n) {\n    return n === document.scrollingElement || n === document.documentElement || n === document.body;\n  }\n  function consumesGesture(el) {\n    var node = el && el.nodeType === ELEMENT_NODE ? el : (el ? el.parentElement : null);\n    for (var n = node; n && n.nodeType === ELEMENT_NODE; n = n.parentElement) {\n      var s = getComputedStyle(n);\n      // Only `none` means the browser won't pan this element at all (JS owns every axis). `pan-x`/\n      // `pan-y` sti...";
    private static final String VERDICT_OWN = "own";

    public static void a(Function1 p0, WebView p1, gr6 p2, Uri p3, boolean p4, au2 p5) {
        WebViewGestureOwnershipProbeKt.installGestureOwnershipProbe$lambda$0(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final void installGestureOwnershipProbe(WebView p0, String p1, Function1 p2) {
        p0.getClass();
        p2.getClass();
        xe4.o("WEB_MESSAGE_LISTENER");
        if (if-nez(xe4.o(..))) goto L_f;
      L_f:
        xe4.o("DOCUMENT_START_SCRIPT");
        if (if-nez(xe4.o(..))) goto L_18;
      L_18:
        if (if-nez(p1)) goto L_1b;
      L_1a:
        return;
      L_1b:
        mj5.b(p1);
        new ms5(8);
        e = p2;
        VarHandle.storeStoreFence();
        lr6.b(p0, "rcPaywallGestureProbe", mj5.b(..), new ms5(..));
        lr6.a(p0, WebViewGestureOwnershipProbeKt.GESTURE_PROBE_SCRIPT, mj5.b(..));
        return;
        new StringBuilder("Paywalls V2 web_view could not install the gesture-ownership probe; drag arbitration will use native scrollability only. ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    private static final void installGestureOwnershipProbe$lambda$0(Function1 p0, WebView p1, gr6 p2, Uri p3, boolean p4, au2 p5) {
        if (if-eqz(p4)) goto L_13;
        p2.a();
        Intrinsics.c(gr6.a(..), "own");
        Boolean.valueOf(Intrinsics.c(..));
        p0.invoke(Boolean.valueOf(..));
      L_13:
        return;
    }

    public static final void removeGestureOwnershipProbe(WebView p0) {
        p0.getClass();
        xe4.o("WEB_MESSAGE_LISTENER");
        if (if-nez(xe4.o(..))) goto L_c;
        return;
      L_c:
        nr6.c.a();
        if (if-eqz(uj.a(..))) goto L_22;
        lr6.c(p0);
        a.removeWebMessageListener("rcPaywallGestureProbe");
        return;
      L_22:
        nr6.a();
        throw nr6.a(..);
        new StringBuilder("Paywalls V2 web_view gesture probe listener already removed. ");
        new StringBuilder(..).append(nr6.a(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewIdentity
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewIdentity {
    public static final int $stable;
    private final String componentId;
    private final String resolvedUrl;
    private final boolean sizeToContentHeight;
    private final boolean sizeToContentWidth;

    public WebViewIdentity(String p0, String p1, boolean p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        new Object();
        resolvedUrl = p0;
        componentId = p1;
        sizeToContentWidth = p2;
        sizeToContentHeight = p3;
        return;
    }

    public static WebViewIdentity copy$default(WebViewIdentity p0, String p1, String p2, boolean p3, boolean p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(resolvedUrl, componentId, sizeToContentWidth, sizeToContentHeight);
        return WebViewIdentity.copy(..);
    }

    public final String component1() {
        return resolvedUrl;
    }

    public final String component2() {
        return componentId;
    }

    public final boolean component3() {
        return sizeToContentWidth;
    }

    public final boolean component4() {
        return sizeToContentHeight;
    }

    public final WebViewIdentity copy(String p0, String p1, boolean p2, boolean p3) {
        p0.getClass();
        p1.getClass();
        new WebViewIdentity(p0, p1, p2, p3);
        return new WebViewIdentity(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(resolvedUrl, resolvedUrl);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(componentId, componentId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(sizeToContentWidth, sizeToContentWidth)) goto L_29;
        return 0;
      L_29:
        if (if-eq(sizeToContentHeight, sizeToContentHeight)) goto L_30;
        return 0;
      L_30:
        return 1;
    }

    public final String getComponentId() {
        return componentId;
    }

    public final String getResolvedUrl() {
        return resolvedUrl;
    }

    public final boolean getSizeToContentHeight() {
        return sizeToContentHeight;
    }

    public final boolean getSizeToContentWidth() {
        return sizeToContentWidth;
    }

    public int hashCode() {
        resolvedUrl.hashCode();
        xp5.f(String.hashCode(..), componentId, 31);
        xp5.e(xp5.f(..), 31, sizeToContentWidth);
        Boolean.hashCode(sizeToContentHeight);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("WebViewIdentity(resolvedUrl=");
        new StringBuilder(..).append(resolvedUrl);
        new StringBuilder(..).append(", componentId=");
        new StringBuilder(..).append(componentId);
        new StringBuilder(..).append(", sizeToContentWidth=");
        new StringBuilder(..).append(sizeToContentWidth);
        new StringBuilder(..).append(", sizeToContentHeight=");
        sx2.s(new StringBuilder(..), sizeToContentHeight, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewJavaScriptBridge
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewJavaScriptBridge {
    public static final int $stable = 0;
    private static final WebViewJavaScriptBridge$Companion Companion = null;
    private static final double MAX_RESIZE_CSS_PX = 10000.0;
    private static final int RESIZE_APPLY_THRESHOLD_CSS_PX = 1;
    private boolean channelOpen;
    private final String componentId;
    private CoroutineScope documentScope;
    private final String expectedOrigin;
    private Integer lastAppliedHeightCssPx;
    private Integer lastAppliedWidthCssPx;
    private boolean messageListenerInstalled;
    private final Function2 onContentResize;
    private final Function0 onDocumentReset;
    private final Function0 onSecureMessagingUnsupported;
    private final int protocolVersion;
    private boolean released;
    private final boolean sizeToContentHeight;
    private final boolean sizeToContentWidth;
    private final kr6 webMessageListener;
    private final WeakReference webViewRef;

    static <clinit>() {
        new WebViewJavaScriptBridge$Companion(0);
        Companion = new WebViewJavaScriptBridge$Companion(..);
        $stable = 8;
        return;
    }

    public WebViewJavaScriptBridge(WebView p0, String p1, String p2, boolean p3, boolean p4, Function2 p5, Function0 p6, Function0 p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new Object();
        componentId = p1;
        sizeToContentWidth = p3;
        sizeToContentHeight = p4;
        onContentResize = p5;
        onDocumentReset = p6;
        onSecureMessagingUnsupported = p7;
        new WeakReference(p0);
        webViewRef = new WeakReference(..);
        WebViewOriginsKt.toOriginOrNull(p2);
        expectedOrigin = WebViewOriginsKt.toOriginOrNull(..);
        protocolVersion = 1;
        new Object(..).newDocumentScope();
        documentScope = WebViewJavaScriptBridge.newDocumentScope(..);
        new ms5(9);
        e = new Object(..);
        VarHandle.storeStoreFence();
        webMessageListener = new ms5(..);
        return;
    }

    public WebViewJavaScriptBridge(WebView p0, String p1, String p2, boolean p3, boolean p4, Function2 p5, Function0 p6, Function0 p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p9)) goto L_11;
      L_11:
        if (if-eqz(p9)) goto L_17;
      L_17:
        if (if-eqz(p8)) goto L_1d;
      L_1d:
        new WebViewJavaScriptBridge(p0, p1, p2, 0, 0, WebViewJavaScriptBridge$1.INSTANCE, WebViewJavaScriptBridge$2.INSTANCE, WebViewJavaScriptBridge$3.INSTANCE);
        return;
    }

    public static void a(WebViewJavaScriptBridge p0, WebView p1, gr6 p2, Uri p3, boolean p4, au2 p5) {
        WebViewJavaScriptBridge.webMessageListener$lambda$0(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final void access$handleInboundMessage(WebViewJavaScriptBridge p0, String p1, Uri p2, boolean p3) {
        p0.handleInboundMessage(p1, p2, p3);
        return;
    }

    private final Integer applyResize(Integer p0, Integer p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        if (if-eqz(p1)) goto L_17;
        p0.intValue();
        p1.intValue();
        Math.abs(Integer.intValue(..));
        if (if-ge(Math.abs(..), 1)) goto L_17;
        return 0;
      L_17:
        return p0;
    }

    private final boolean deliverEnvelopeNow(WebViewEnvelope p0, boolean p1) {
        webViewRef.get();
        if (if-nez(Reference.get(..))) goto L_c;
        return 0;
      L_c:
        WebViewJavaScriptBridge.isCurrentUrlTrusted(Reference.get(..), p1);
        if (if-nez(WebViewJavaScriptBridge.isCurrentUrlTrusted(..))) goto L_1a;
        Logger.INSTANCE.w("Dropping outbound web view message: current origin does not match the resolved component origin.");
        return 0;
      L_1a:
        WebViewEnvelope.toJsonString();
        WebViewJavaScriptBridge.Companion.escapeForJavaScript(WebViewEnvelope.toJsonString(..));
        new StringBuilder("if (typeof window.__rcWebComponentsReceive === 'function') { window.__rcWebComponentsReceive(");
        new StringBuilder(..).append(WebViewJavaScriptBridge$Companion.escapeForJavaScript(..));
        new StringBuilder(..).append("); }");
        new StringBuilder(..).toString();
        Reference.get(..).evaluateJavascript(StringBuilder.toString(..), 0);
        return 1;
    }

    public static void getWebMessageListener$revenuecatui_defaultsRelease$annotations() {
        return;
    }

    private final void handleAppFrame(WebViewEnvelope p0) {
        if (if-nez(channelOpen)) goto L_c;
        Logger.INSTANCE.w("Dropping inbound web view message: channel is not open.");
        return;
      L_c:
        WebViewEnvelope.getKind();
        if (if-ne(WebViewEnvelope.getKind(..), WebViewEnvelope$Kind.REQUEST)) goto L_22;
        WebViewEnvelope.getId();
        if (if-nez(WebViewEnvelope.getId(..))) goto L_22;
        Logger.INSTANCE.w("Dropping inbound web view message: request frame is missing an id.");
        return;
      L_22:
        WebViewEnvelope.getType();
        Intrinsics.c(WebViewEnvelope.getType(..), "resize");
        if (if-eqz(Intrinsics.c(..))) goto L_32;
        Logger.INSTANCE.handleResize("Dropping inbound web view message: request frame is missing an id.");
        return;
      L_32:
        new StringBuilder("Dropping inbound web view message: unsupported message type '");
        WebViewEnvelope.getType();
        new StringBuilder(..).append(WebViewEnvelope.getType(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    private final void handleConnect(WebViewEnvelope p0) {
        if (if-nez(channelOpen)) goto L_79;
        if (if-eqz(released)) goto L_9;
      L_9:
        p0.getProtocolVersion();
        if (if-eq(WebViewEnvelope.getProtocolVersion(..), protocolVersion)) goto L_42;
        new StringBuilder("Unsupported protocol_version ");
        p0.getProtocolVersion();
        new StringBuilder(..).append(WebViewEnvelope.getProtocolVersion(..));
        new StringBuilder(..).append("; native host supports ");
        new StringBuilder(..).append(protocolVersion);
        new StringBuilder(..).toString();
        new WebViewEnvelope(0, protocolVersion, WebViewEnvelope$Kind.REJECT, "", 0, 0, 0, StringBuilder.toString(..), 113, 0);
        WebViewJavaScriptBridge.deliverEnvelopeNow(new WebViewEnvelope(..), 1);
        return;
      L_42:
        new WebViewEnvelope(0, protocolVersion, WebViewEnvelope$Kind.INIT, componentId, 0, 0, 0, 0, 241, 0);
        WebViewJavaScriptBridge.deliverEnvelopeNow(new WebViewEnvelope(..), 1);
        if (if-nez(WebViewJavaScriptBridge.deliverEnvelopeNow(..))) goto L_5a;
      L_5a:
        channelOpen = 1;
        new StringBuilder("Paywalls V2 web_view handshake complete, channel open (componentId='");
        new StringBuilder(..).append(componentId);
        new StringBuilder(..).append("').");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        WebViewJavaScriptBridge.sendFitIfNeeded();
      L_79:
        return;
    }

    private final void handleInboundMessage(String p0, Uri p1, boolean p2) {
        if (if-eqz(released)) goto L_5;
        return;
      L_5:
        WebViewJavaScriptBridge.isSourceTrusted(p1, p2);
        if (if-nez(WebViewJavaScriptBridge.isSourceTrusted(..))) goto L_13;
        Logger.INSTANCE.w("Dropping inbound web view message: source origin is not the resolved component origin or the frame is not the main frame.");
        return;
      L_13:
        WebViewEnvelope.Companion.parse("Dropping inbound web view message: source origin is not the resolved component origin or the frame is not the main frame.");
        if (if-nez(WebViewEnvelope$Companion.parse(..))) goto L_23;
        Logger.INSTANCE.w("Dropping inbound web view message: not a valid transport envelope.");
        return;
      L_23:
        WebViewEnvelope.getKind();
        WebViewEnvelope.getKind(..).ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_59;
        if (if-eq(Enum.ordinal(..), 2)) goto L_55;
        if (if-eq(Enum.ordinal(..), 3)) goto L_55;
        new StringBuilder("Dropping inbound web view message: unexpected envelope kind '");
        WebViewEnvelope.getKind();
        new StringBuilder(..).append(WebViewEnvelope.getKind(..));
        new StringBuilder(..).append("'.");
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
      L_55:
        Logger.INSTANCE.handleAppFrame(StringBuilder.toString(..));
        return;
      L_59:
        Logger.INSTANCE.handleConnect(StringBuilder.toString(..));
        return;
    }

    private final void handleResize(WebViewEnvelope p0) {
        p0.getComponentId();
        Intrinsics.c(WebViewEnvelope.getComponentId(..), componentId);
        if (if-nez(Intrinsics.c(..))) goto L_14;
        Logger.INSTANCE.w("Dropping inbound web view message: resize component id does not match.");
        return;
      L_14:
        WebViewEnvelope.getPayload();
        if (if-nez(WebViewEnvelope.getPayload(..))) goto L_1b;
      L_1b:
        WebViewJavaScriptBridge.Companion.resizeDimension(WebViewEnvelope.getPayload(..), "width");
        if (if-eqz(sizeToContentWidth)) goto L_29;
      L_29:
      L_2a:
        Logger.INSTANCE.applyResize(0, lastAppliedWidthCssPx);
        if (if-eqz(WebViewJavaScriptBridge.applyResize(..))) goto L_3d;
        Number.intValue();
        Integer.valueOf(Number.intValue(..));
        lastAppliedWidthCssPx = Integer.valueOf(..);
      L_3d:
      L_3e:
        WebViewJavaScriptBridge.Companion.resizeDimension(WebViewEnvelope.getPayload(..), "height");
        if (if-eqz(sizeToContentHeight)) goto L_49;
      L_49:
      L_4a:
        Logger.INSTANCE.applyResize(0, lastAppliedHeightCssPx);
        if (if-eqz(WebViewJavaScriptBridge.applyResize(..))) goto L_5d;
        Number.intValue();
        Integer.valueOf(Number.intValue(..));
        lastAppliedHeightCssPx = Integer.valueOf(..);
      L_5d:
        if (if-nez(0)) goto L_63;
        if (if-eqz(WebViewJavaScriptBridge.applyResize(..))) goto L_62;
      L_62:
        return;
      L_63:
        onContentResize.invoke(0, WebViewJavaScriptBridge.applyResize(..));
        return;
    }

    private final boolean isCurrentUrlTrusted(WebView p0, boolean p1) {
        if (if-nez(expectedOrigin)) goto L_6;
        return 0;
      L_6:
        p0.getUrl();
        if (if-eqz(WebView.getUrl(..))) goto L_11;
        WebViewOriginsKt.toOriginOrNull(WebView.getUrl(..));
      L_11:
      L_12:
        if (if-nez(0)) goto L_15;
        return p1;
      L_15:
        0.equals(expectedOrigin);
        return Object.equals(..);
    }

    private final boolean isSourceTrusted(Uri p0, boolean p1) {
        if (if-nez(p1)) goto L_4;
        return 0;
      L_4:
        if (if-nez(expectedOrigin)) goto L_9;
        return 0;
      L_9:
        if (if-eqz(p0)) goto L_19;
        WebViewOriginsKt.toOriginOrNull(p0);
        if (if-nez(WebViewOriginsKt.toOriginOrNull(..))) goto L_12;
      L_12:
        WebViewOriginsKt.toOriginOrNull(..).equals(expectedOrigin);
        return Object.equals(..);
      L_19:
        return 0;
    }

    private final CoroutineScope newDocumentScope() {
        SupervisorKt.b();
        e.c(SupervisorKt.b(..), w);
        CoroutineScopeKt.a(e.c(..));
        return CoroutineScopeKt.a(..);
    }

    private final void sendFitIfNeeded() {
        if (if-nez(sizeToContentWidth)) goto L_9;
        if (if-nez(sizeToContentHeight)) goto L_9;
        return;
      L_9:
        new LinkedHashMap();
        if (if-eqz(sizeToContentWidth)) goto L_23;
        vv2.a(Boolean.TRUE);
        Object.getClass();
        new LinkedHashMap(..).put("width", vv2.a(..));
      L_23:
        if (if-eqz(sizeToContentHeight)) goto L_38;
        vv2.a(Boolean.TRUE);
        Object.getClass();
        new LinkedHashMap(..).put("height", vv2.a(..));
      L_38:
        new c(new LinkedHashMap(..));
        new WebViewEnvelope(0, protocolVersion, WebViewEnvelope$Kind.MESSAGE, componentId, "fit", 0, new c(..), 0, 161, 0);
        WebViewJavaScriptBridge.deliverEnvelopeNow(new WebViewEnvelope(..), 1);
        return;
    }

    private static final void webMessageListener$lambda$0(WebViewJavaScriptBridge p0, WebView p1, gr6 p2, Uri p3, boolean p4, au2 p5) {
        p2.a();
        if (if-nez(gr6.a(..))) goto L_7;
        return;
      L_7:
        new WebViewJavaScriptBridge$webMessageListener$1$1(p0, gr6.a(..), p3, p4, 0);
        BuildersKt.d(documentScope, 0, 0, new WebViewJavaScriptBridge$webMessageListener$1$1(..), 3);
        return;
    }

    public final void attach() {
        if (if-eqz(messageListenerInstalled)) goto L_5;
      L_5:
        webViewRef.get();
        if (if-nez(Reference.get(..))) goto L_10;
      L_f:
        return;
      L_10:
        if (if-nez(expectedOrigin)) goto L_21;
        Logger.INSTANCE.w("Paywalls V2 web_view expected origin is not a valid origin; the bridge cannot verify message provenance and will reject all messages.");
        onSecureMessagingUnsupported.invoke();
        return;
      L_21:
        xe4.o("WEB_MESSAGE_LISTENER");
        if (if-nez(xe4.o(..))) goto L_36;
        Logger.INSTANCE.d("Paywalls V2 web_view secure messaging is unsupported on this System WebView (missing WEB_MESSAGE_LISTENER); falling back.");
        onSecureMessagingUnsupported.invoke();
        return;
      L_36:
        mj5.b("Paywalls V2 web_view secure messaging is unsupported on this System WebView (missing WEB_MESSAGE_LISTENER); falling back.");
        lr6.b(Logger.INSTANCE, "rcWebComponents", mj5.b(..), webMessageListener);
        messageListenerInstalled = 1;
        return;
        new StringBuilder("Paywalls V2 web_view could not install the secure message listener; falling back. ");
        new StringBuilder(..).append(1);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        onSecureMessagingUnsupported.invoke();
        return;
    }

    public final kr6 getWebMessageListener$revenuecatui_defaultsRelease() {
        return webMessageListener;
    }

    public final void onMainFrameNavigationStarted() {
        if (if-eqz(released)) goto L_5;
        return;
      L_5:
        CoroutineScopeKt.b(documentScope, 0);
        WebViewJavaScriptBridge.newDocumentScope();
        documentScope = WebViewJavaScriptBridge.newDocumentScope(..);
        channelOpen = 0;
        lastAppliedWidthCssPx = 0;
        lastAppliedHeightCssPx = 0;
        onDocumentReset.invoke();
        return;
    }

    public final void release() {
        released = 1;
        channelOpen = 0;
        CoroutineScopeKt.b(documentScope, 0);
        webViewRef.get();
        if (if-eqz(messageListenerInstalled)) goto L_37;
        if (if-eqz(Reference.get(..))) goto L_37;
        nr6.c.a();
        if (if-eqz(uj.a(..))) goto L_32;
        lr6.c(Reference.get(..));
        a.removeWebMessageListener("rcWebComponents");
        messageListenerInstalled = 0;
        return;
      L_32:
        nr6.a();
        throw nr6.a(..);
      L_37:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewMessageType
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewMessageType {
    public static final int $stable = 0;
    public static final String FIT = "fit";
    public static final WebViewMessageType INSTANCE = null;
    public static final String RESIZE = "resize";

    static <clinit>() {
        new WebViewMessageType();
        INSTANCE = new WebViewMessageType(..);
        return;
    }

    private WebViewMessageType() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewOriginsKt
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewOriginsKt {
    public static final boolean shouldBlockWebViewNavigation(String p0, boolean p1, String p2) {
        if (if-eqz(p0)) goto L_25;
        WebViewOriginsKt.toOriginOrNull(p0);
        if (if-nez(WebViewOriginsKt.toOriginOrNull(..))) goto L_9;
      L_9:
        d.t(WebViewOriginsKt.toOriginOrNull(..), "https://", 0);
        if (if-nez(d.t(..))) goto L_13;
      L_13:
        if (if-eqz(p2)) goto L_1a;
        WebViewOriginsKt.toOriginOrNull(p2);
      L_1a:
      L_1b:
        if (if-eqz(p1)) goto L_24;
        WebViewOriginsKt.toOriginOrNull(..).equals(0);
        if (if-nez(Object.equals(..))) goto L_24;
      L_24:
        return 0;
      L_25:
        return 1;
    }

    public static final String toOriginOrNull(Uri p0) {
        p0.getClass();
        p0.getScheme();
        if (if-eqz(Uri.getScheme(..))) goto L_8d;
        Locale.US.getClass();
        Uri.getScheme(..).toLowerCase(Locale.US);
        String.toLowerCase(..).getClass();
        if (if-nez(String.toLowerCase(..))) goto L_1a;
      L_1a:
        p0.getHost();
        if (if-eqz(Uri.getHost(..))) goto L_8d;
        StringsKt.N(Uri.getHost(..));
        if (if-nez(StringsKt.N(..))) goto L_27;
      L_27:
      L_28:
        if (if-eqz(0)) goto L_8d;
        Locale.US.getClass();
        0.toLowerCase(Locale.US);
        String.toLowerCase(..).getClass();
        if (if-nez(String.toLowerCase(..))) goto L_37;
      L_37:
        p0.getPort();
        if (if-ne(Uri.getPort(..), -1)) goto L_41;
      L_41:
        String.toLowerCase(..).equals("https");
        if (if-eqz(Object.equals(..))) goto L_52;
        p0.getPort();
        if (if-ne(Uri.getPort(..), 443)) goto L_52;
      L_52:
        String.toLowerCase(..).equals("http");
        if (if-eqz(Object.equals(..))) goto L_63;
        p0.getPort();
        if (if-ne(Uri.getPort(..), 80)) goto L_63;
      L_63:
        new StringBuilder(":");
        p0.getPort();
        new StringBuilder(..).append(Uri.getPort(..));
        new StringBuilder(..).toString();
      L_75:
        new StringBuilder();
        new StringBuilder(..).append(String.toLowerCase(..));
        new StringBuilder(..).append("://");
        new StringBuilder(..).append(String.toLowerCase(..));
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_8d:
        return new StringBuilder(..);
    }

    public static final String toOriginOrNull(String p0) {
        p0.getClass();
        Uri.parse(p0);
        Uri.parse(..).getClass();
        WebViewOriginsKt.toOriginOrNull(Uri.parse(..));
        return WebViewOriginsKt.toOriginOrNull(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewUrlResolver
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewUrlResolver {
    public static final int $stable = 0;
    private static final String HTTPS_SCHEME = "https";
    public static final WebViewUrlResolver INSTANCE;

    static <clinit>() {
        new WebViewUrlResolver();
        INSTANCE = new WebViewUrlResolver(..);
        return;
    }

    private WebViewUrlResolver() {
        new Object();
        return;
    }

    public final String resolve(String p0) {
        p0.getClass();
        StringsKt.F(p0, "{{", 0);
        if (if-eqz(StringsKt.F(..))) goto L_d;
      L_d:
        Uri.parse(p0);
        Uri.parse(..).getScheme();
        d.n(Uri.getScheme(..), "https", 1);
        if (if-eqz(d.n(..))) goto L_2c;
        Uri.parse(..).getHost();
        if (if-eqz(Uri.getHost(..))) goto L_2c;
        StringsKt.N(Uri.getHost(..));
        if (if-eqz(StringsKt.N(..))) goto L_2b;
      L_2b:
        return p0;
      L_2c:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.AppClass_609 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.ui.revenuecatui.components.webview.AppClass_609
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class AppClass_609 /* orig: a */ {
    public final int d;
    public PaywallWebViewPrewarmer e;
    public String i;

    public a(int p0) {
        d = p0;
        new Object();
        return;
    }

    public final void run() {
        PaywallWebViewPrewarmer$begin$view$2.a(e, i);
        return;
        PaywallWebViewPrewarmer$begin$view$1.a(e, i);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebView$canScrollHorizontallyReference$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class PaywallWebView$canScrollHorizontallyReference$1 extends FunctionReferenceImpl {
    public PaywallWebView$canScrollHorizontallyReference$1(Object p0) {
        new FunctionReference(1, p0, PaywallWebView.class, "canScrollHorizontally", "canScrollHorizontally(I)Z", 0);
        return;
    }

    public final Boolean invoke(int p0) {
        receiver.canScrollHorizontally(p0);
        Boolean.valueOf(View.canScrollHorizontally(..));
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        PaywallWebView$canScrollHorizontallyReference$1.invoke(Number.intValue(..));
        return PaywallWebView$canScrollHorizontallyReference$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebView$canScrollVerticallyReference$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class PaywallWebView$canScrollVerticallyReference$1 extends FunctionReferenceImpl {
    public PaywallWebView$canScrollVerticallyReference$1(Object p0) {
        new FunctionReference(1, p0, PaywallWebView.class, "canScrollVertically", "canScrollVertically(I)Z", 0);
        return;
    }

    public final Boolean invoke(int p0) {
        receiver.canScrollVertically(p0);
        Boolean.valueOf(View.canScrollVertically(..));
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        p0.intValue();
        PaywallWebView$canScrollVerticallyReference$1.invoke(Number.intValue(..));
        return PaywallWebView$canScrollVerticallyReference$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewPrewarmer$Companion {
    private PaywallWebViewPrewarmer$Companion() {
        new Object();
        return;
    }

    public PaywallWebViewPrewarmer$Companion(DefaultConstructorMarker p0) {
        new PaywallWebViewPrewarmer$Companion();
        return;
    }

    public static void getMAX_CONCURRENT_WARMS$revenuecatui_defaultsRelease$annotations() {
        return;
    }

    public static void getSETTLE_GRACE_MS$revenuecatui_defaultsRelease$annotations() {
        return;
    }

    public static void getWARM_STALL_TIMEOUT_MS$revenuecatui_defaultsRelease$annotations() {
        return;
    }

    public final PaywallWebViewPrewarmer getShared() {
        PaywallWebViewPrewarmer.access$getShared$cp();
        return PaywallWebViewPrewarmer.access$getShared$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer$InFlightWarm
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class PaywallWebViewPrewarmer$InFlightWarm {
    private Runnable scheduledTeardown;
    private final PaywallWebView view;

    public PaywallWebViewPrewarmer$InFlightWarm(PaywallWebView p0, Runnable p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        view = p0;
        scheduledTeardown = p1;
        return;
    }

    public final Runnable getScheduledTeardown() {
        return scheduledTeardown;
    }

    public final PaywallWebView getView() {
        return view;
    }

    public final void setScheduledTeardown(Runnable p0) {
        p0.getClass();
        scheduledTeardown = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer$begin$view$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class PaywallWebViewPrewarmer$begin$view$1 extends Lambda {
    final String $url;
    final PaywallWebViewPrewarmer this$0;

    public PaywallWebViewPrewarmer$begin$view$1(PaywallWebViewPrewarmer p0, String p1) {
        this$0 = p0;
        $url = p1;
        new Lambda(0);
        return;
    }

    public static void a(PaywallWebViewPrewarmer p0, String p1) {
        PaywallWebViewPrewarmer$begin$view$1.invoke$lambda$0(p0, p1);
        return;
    }

    private static final void invoke$lambda$0(PaywallWebViewPrewarmer p0, String p1) {
        PaywallWebViewPrewarmer.access$finishWarm(p0, p1);
        return;
    }

    public Object invoke() {
        PaywallWebViewPrewarmer$begin$view$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        PaywallWebViewPrewarmer.access$getMainHandler$p(this$0);
        new a(0);
        e = this$0;
        i = $url;
        VarHandle.storeStoreFence();
        Handler.post(new a(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer$begin$view$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class PaywallWebViewPrewarmer$begin$view$2 extends Lambda {
    final String $url;
    final PaywallWebViewPrewarmer this$0;

    public PaywallWebViewPrewarmer$begin$view$2(PaywallWebViewPrewarmer p0, String p1) {
        this$0 = p0;
        $url = p1;
        new Lambda(0);
        return;
    }

    public static void a(PaywallWebViewPrewarmer p0, String p1) {
        PaywallWebViewPrewarmer$begin$view$2.invoke$lambda$0(p0, p1);
        return;
    }

    private static final void invoke$lambda$0(PaywallWebViewPrewarmer p0, String p1) {
        PaywallWebViewPrewarmer.access$settle(p0, p1);
        return;
    }

    public Object invoke() {
        PaywallWebViewPrewarmer$begin$view$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        PaywallWebViewPrewarmer.access$getMainHandler$p(this$0);
        new a(1);
        e = this$0;
        i = $url;
        VarHandle.storeStoreFence();
        Handler.post(new a(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer$startAvailable$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class PaywallWebViewPrewarmer$startAvailable$1 extends Lambda {
    final PaywallWebViewPrewarmer this$0;

    public PaywallWebViewPrewarmer$startAvailable$1(PaywallWebViewPrewarmer p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public final Boolean invoke(String p0) {
        p0.getClass();
        PaywallWebViewPrewarmer.access$getWarmedUrls$p(this$0);
        Set.contains(p0);
        Boolean.valueOf(Set.contains(..));
        return Boolean.valueOf(..);
    }

    public Object invoke(Object p0) {
        PaywallWebViewPrewarmer$startAvailable$1.invoke(p0);
        return PaywallWebViewPrewarmer$startAvailable$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewPrewarmer$trimCallbacks$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewPrewarmer$trimCallbacks$1 {
    final PaywallWebViewPrewarmer this$0;

    public PaywallWebViewPrewarmer$trimCallbacks$1(PaywallWebViewPrewarmer p0) {
        this$0 = p0;
        new Object();
        return;
    }

    public void onConfigurationChanged(Configuration p0) {
        p0.getClass();
        return;
    }

    public void onLowMemory() {
        return;
    }

    public void onTrimMemory(int p0) {
        Integer.valueOf(20);
        Integer.valueOf(5);
        b.j(v0);
        Integer.valueOf(p0);
        b.j(..).contains(Integer.valueOf(..));
        if (if-eqz(List.contains(..))) goto L_1e;
      L_1e:
        PaywallWebViewPrewarmer.access$getInFlight$p(this$0);
        AbstractMap.isEmpty();
        if (if-eqz(AbstractMap.isEmpty(..))) goto L_37;
        PaywallWebViewPrewarmer.access$getQueue$p(this$0);
        cp.isEmpty();
        if (if-eqz(cp.isEmpty(..))) goto L_37;
      L_36:
        return;
      L_37:
        new StringBuilder("Paywalls V2 web_view cache warming released on trim (level ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(").");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        PaywallWebViewPrewarmer.access$getQueue$p(this$0);
        PaywallWebViewPrewarmer.access$getInFlight$p(this$0);
        LinkedHashMap.keySet();
        LinkedHashMap.keySet(..).getClass();
        new ArrayList();
        LinkedHashMap.keySet(..).iterator();
      L_6f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8a;
        Iterable.iterator(..).next();
        PaywallWebViewPrewarmer.access$getWarmedUrls$p(this$0);
        Set.contains(Iterator.next(..));
        if (if-nez(Set.contains(..))) goto L_6f;
        new ArrayList(..).add(Iterator.next(..));
      L_8a:
        cp.addAll(0, new ArrayList(..));
        PaywallWebViewPrewarmer.access$releaseInFlight(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.PaywallWebViewStartUp$requestStartUp$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class PaywallWebViewStartUp$requestStartUp$1 {
    public PaywallWebViewStartUp$requestStartUp$1() {
        new Object();
        return;
    }

    public void onError(WebViewStartupException p0) {
        p0.getClass();
        new StringBuilder("Paywalls V2 WebView startup failed: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        return;
    }

    public void onError(Throwable p0) {
        PaywallWebViewStartUp$requestStartUp$1.onError(p0);
        return;
    }

    public void onResult(Object p0) {
        PaywallWebViewStartUp$requestStartUp$1.onResult(p0);
        return;
    }

    public void onResult(vr6 p0) {
        p0.getClass();
        p0.getTotalTimeInUiThreadMillis();
        if (if-eqz(vr6.getTotalTimeInUiThreadMillis(..))) goto L_1f;
        Number.longValue();
        new StringBuilder();
        new StringBuilder(..).append(Number.longValue(..), p0);
        new StringBuilder(..).append(" ms");
        new StringBuilder(..).toString();
      L_1f:
      L_21:
        new StringBuilder("Paywalls V2 WebView startup complete (UI thread time: ");
        new StringBuilder(..).append("not reported");
        new StringBuilder(..).append(").");
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentState$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentState$1 extends Lambda {
    public static final WebViewComponentState$1 INSTANCE;

    static <clinit>() {
        new WebViewComponentState$1();
        INSTANCE = new WebViewComponentState$1(..);
        return;
    }

    public WebViewComponentState$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentState$1.invoke();
        return WebViewComponentState$1.invoke(..);
    }

    public final Map invoke() {
        c.c();
        return c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentState$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentState$2 extends Lambda {
    public static final WebViewComponentState$2 INSTANCE;

    static <clinit>() {
        new WebViewComponentState$2();
        INSTANCE = new WebViewComponentState$2(..);
        return;
    }

    public WebViewComponentState$2() {
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        c.c();
        new PaywallStateStore(c.c(..));
        return new PaywallStateStore(..);
    }

    public Object invoke() {
        WebViewComponentState$2.invoke();
        return WebViewComponentState$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentState$presentedPartial$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentState$presentedPartial$2 extends Lambda {
    final WebViewComponentState this$0;

    public WebViewComponentState$presentedPartial$2(WebViewComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final PresentedWebViewPartial invoke() {
        WebViewComponentState.access$getWindowSize(this$0);
        ScreenCondition.Companion.from(WebViewComponentState.access$getWindowSize(..));
        WebViewComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.isSelected();
        if (if-eqz(PackageAwareDelegate.isSelected(..))) goto L_1b;
      L_1b:
      L_1d:
        WebViewComponentState.access$getStyle$p(this$0);
        WebViewComponentStyle.getOverrides();
        WebViewComponentState.access$getPackageAwareDelegate$p(this$0);
        PackageAwareDelegate.getOfferEligibility();
        WebViewComponentState.access$getSelectedPackageInfoProvider$p(this$0);
        Function0.invoke();
        if (if-eqz(Function0.invoke(..))) goto L_4c;
        Function0.invoke(..).getRcPackage();
        if (if-eqz(PaywallState$Loaded$Components$SelectedPackageInfo.getRcPackage(..))) goto L_4c;
        Package.getIdentifier();
      L_4c:
      L_4d:
        WebViewComponentState.access$getCustomVariablesProvider$p(this$0);
        Function0.invoke();
        WebViewComponentState.access$getStateStoreProvider$p(this$0);
        Function0.invoke();
        new WebViewComponentState$presentedPartial$2$1(Function0.invoke(..));
        new ConditionContext(0, Function0.invoke(..), new WebViewComponentState$presentedPartial$2$1(..));
        PresentedPartialKt.buildPresentedPartial(WebViewComponentStyle.getOverrides(..), ScreenCondition$Companion.from(..), PackageAwareDelegate.getOfferEligibility(..), ComponentViewState.DEFAULT, new ConditionContext(..));
        return PresentedPartialKt.buildPresentedPartial(..);
    }

    public Object invoke() {
        WebViewComponentState$presentedPartial$2.invoke();
        return WebViewComponentState$presentedPartial$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentState$presentedPartial$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentState$presentedPartial$2$1 extends FunctionReferenceImpl {
    public WebViewComponentState$presentedPartial$2$1(Object p0) {
        new FunctionReference(1, p0, PaywallStateStore.class, "currentValueOrDefault", "currentValueOrDefault(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", 0);
        return;
    }

    public Object invoke(Object p0) {
        WebViewComponentState$presentedPartial$2$1.invoke(p0);
        return WebViewComponentState$presentedPartial$2$1.invoke(..);
    }

    public final d invoke(String p0) {
        p0.getClass();
        receiver.currentValueOrDefault(p0);
        return PaywallStateStore.currentValueOrDefault(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentState$visible$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentState$visible$2 extends Lambda {
    final WebViewComponentState this$0;

    public WebViewComponentState$visible$2(WebViewComponentState p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        WebViewComponentState.access$getPresentedPartial(this$0);
        if (if-eqz(WebViewComponentState.access$getPresentedPartial(..))) goto L_19;
        PresentedWebViewPartial.getPartial();
        if (if-eqz(PresentedWebViewPartial.getPartial(..))) goto L_19;
        PartialWebViewComponent.getVisible();
        if (if-eqz(PartialWebViewComponent.getVisible(..))) goto L_19;
        Boolean.booleanValue();
      L_19:
        WebViewComponentState.access$getStyle$p(this$0);
        WebViewComponentStyle.getVisible();
      L_23:
        Boolean.valueOf(WebViewComponentStyle.getVisible(..));
        return Boolean.valueOf(..);
    }

    public Object invoke() {
        WebViewComponentState$visible$2.invoke();
        return WebViewComponentState$visible$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallState$Loaded$Components$SelectedPackageInfo invoke() {
        $paywallState.getSelectedPackageInfo();
        return PaywallState$Loaded$Components.getSelectedPackageInfo(..);
    }

    public Object invoke() {
        WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1.invoke();
        return WebViewComponentStateKt$rememberUpdatedWebViewComponentState$1$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final Integer invoke() {
        $paywallState.getSelectedTabIndex();
        Integer.valueOf(PaywallState$Loaded$Components.getSelectedTabIndex(..));
        return Integer.valueOf(..);
    }

    public Object invoke() {
        WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1.invoke();
        return WebViewComponentStateKt$rememberUpdatedWebViewComponentState$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final OfferEligibility invoke() {
        $paywallState.getSelectedOfferEligibility();
        return PaywallState$Loaded$Components.getSelectedOfferEligibility(..);
    }

    public Object invoke() {
        WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1.invoke();
        return WebViewComponentStateKt$rememberUpdatedWebViewComponentState$3$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1.invoke();
        return WebViewComponentStateKt$rememberUpdatedWebViewComponentState$4$1.invoke(..);
    }

    public final Map invoke() {
        $paywallState.getMergedCustomVariables();
        return PaywallState$Loaded$Components.getMergedCustomVariables(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1 extends Lambda {
    final PaywallState$Loaded$Components $paywallState;

    public WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1(PaywallState$Loaded$Components p0) {
        $paywallState = p0;
        new Lambda(0);
        return;
    }

    public final PaywallStateStore invoke() {
        $paywallState.getStateStore();
        return PaywallState$Loaded$Components.getStateStore(..);
    }

    public Object invoke() {
        WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1.invoke();
        return WebViewComponentStateKt$rememberUpdatedWebViewComponentState$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$1 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final WebViewComponentStyle $style;

    public WebViewComponentViewKt$WebViewComponentView$1(WebViewComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        WebViewComponentViewKt$WebViewComponentView$1.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        WebViewComponentViewKt.WebViewComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$2$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$2$1 extends SuspendLambda {
    final String $componentId;
    final String $resolvedUrl;
    final WebViewComponentStyle $style;
    int label;

    public WebViewComponentViewKt$WebViewComponentView$2$1(String p0, WebViewComponentStyle p1, String p2, nv0 p3) {
        $resolvedUrl = p0;
        $style = p1;
        $componentId = p2;
        new SuspendLambda(2, p3);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WebViewComponentViewKt$WebViewComponentView$2$1($resolvedUrl, $style, $componentId, p1);
        return new WebViewComponentViewKt$WebViewComponentView$2$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WebViewComponentViewKt$WebViewComponentView$2$1.invoke(p0, p1);
        return WebViewComponentViewKt$WebViewComponentView$2$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WebViewComponentViewKt$WebViewComponentView$2$1.create(p0, p1);
        WebViewComponentViewKt$WebViewComponentView$2$1.invokeSuspend(Unit.a);
        return WebViewComponentViewKt$WebViewComponentView$2$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_3e;
        b.b(p0);
        if (if-nez($resolvedUrl)) goto L_2c;
        new StringBuilder("Paywalls V2 web_view not rendered: URL must be https with no '{{' markers: '");
        $style.getUrl();
        new StringBuilder(..).append(WebViewComponentStyle.getUrl(..));
        new StringBuilder(..).append(39);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
      L_2c:
        StringsKt.N($componentId);
        if (if-eqz(StringsKt.N(..))) goto L_3b;
        Logger.INSTANCE.w("Paywalls V2 web_view not rendered: componentId is blank.");
      L_3b:
        return Unit.a;
      L_3e:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$3 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final WebViewComponentStyle $style;

    public WebViewComponentViewKt$WebViewComponentView$3(WebViewComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        WebViewComponentViewKt$WebViewComponentView$3.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        WebViewComponentViewKt.WebViewComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$4
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$4 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final WebViewComponentStyle $style;

    public WebViewComponentViewKt$WebViewComponentView$4(WebViewComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        WebViewComponentViewKt$WebViewComponentView$4.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        WebViewComponentViewKt.WebViewComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$5$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$5$1 extends Lambda {
    final uy3 $widthAxisUnboundedState;

    public WebViewComponentViewKt$WebViewComponentView$5$1(uy3 p0) {
        $widthAxisUnboundedState = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        ModifierExtensionsKt.trackMainAxisUnbounded(p0, 1, $widthAxisUnboundedState);
        return ModifierExtensionsKt.trackMainAxisUnbounded(..);
    }

    public Object invoke(Object p0) {
        WebViewComponentViewKt$WebViewComponentView$5$1.invoke(p0);
        return WebViewComponentViewKt$WebViewComponentView$5$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$6$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$6$1 extends Lambda {
    final uy3 $heightAxisUnboundedState;

    public WebViewComponentViewKt$WebViewComponentView$6$1(uy3 p0) {
        $heightAxisUnboundedState = p0;
        new Lambda(1);
        return;
    }

    public final av3 invoke(av3 p0) {
        p0.getClass();
        ModifierExtensionsKt.trackMainAxisUnbounded(p0, 0, $heightAxisUnboundedState);
        return ModifierExtensionsKt.trackMainAxisUnbounded(..);
    }

    public Object invoke(Object p0) {
        WebViewComponentViewKt$WebViewComponentView$6$1.invoke(p0);
        return WebViewComponentViewKt$WebViewComponentView$6$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$7$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$7$1 extends Lambda {
    final WebViewBridgeHolder $bridgeHolder;
    final zx3 $contentHeightCssPx$delegate;
    final zx3 $contentWidthCssPx$delegate;
    final WebViewIdentity $identity;
    final uy3 $loadFailed$delegate;
    final String $resolvedUrl;

    public WebViewComponentViewKt$WebViewComponentView$7$1(String p0, WebViewIdentity p1, WebViewBridgeHolder p2, zx3 p3, zx3 p4, uy3 p5) {
        $resolvedUrl = p0;
        $identity = p1;
        $bridgeHolder = p2;
        $contentWidthCssPx$delegate = p3;
        $contentHeightCssPx$delegate = p4;
        $loadFailed$delegate = p5;
        new Lambda(1);
        return;
    }

    public final FrameLayout invoke(Context p0) {
        p0.getClass();
        new WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1($contentWidthCssPx$delegate, $contentHeightCssPx$delegate);
        new WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1($contentWidthCssPx$delegate, $contentHeightCssPx$delegate);
        new WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1($loadFailed$delegate);
        PaywallWebViewPrewarmer.Companion.getShared();
        PaywallWebViewPrewarmer.onDisplayStarted($resolvedUrl);
        new WebViewComponentViewKt$WebViewComponentView$7$1$configured$1($resolvedUrl);
        WebViewComponentViewKt.createPaywallWebView(p0, $identity, new WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1(..), new WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1(..), new WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1(..), new WebViewComponentViewKt$WebViewComponentView$7$1$configured$1(..));
      L_39:
      L_3e:
        new StringBuilder("Paywalls V2 web_view could not be created: ");
        new StringBuilder(..).append($resolvedUrl);
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        WebViewComponentViewKt.access$WebViewComponentView$lambda$10($loadFailed$delegate, 1);
      L_57:
        if (if-eqz(0)) goto L_60;
        0.getBridge();
      L_60:
      L_61:
        $bridgeHolder.setBridge(0);
        if (if-nez(0)) goto L_6c;
        new FrameLayout($resolvedUrl);
      L_6c:
        0.getWebView();
        WebView.loadUrl($resolvedUrl);
        0.getWebView();
        WebViewComponentViewKt.hostedInFrameLayout(ConfiguredPaywallWebView.getWebView(..));
        new StringBuilder("Paywalls V2 web_view could not start its load: ");
        new StringBuilder(..).append(ConfiguredPaywallWebView.getWebView(..));
        new StringBuilder(..).toString();
        Logger.INSTANCE.w(StringBuilder.toString(..));
        $bridgeHolder.setBridge(0);
        0.getWebView();
        0.getBridge();
        WebViewComponentViewKt.releasePaywallWebView(ConfiguredPaywallWebView.getWebView(..), ConfiguredPaywallWebView.getBridge(..));
        WebViewComponentViewKt.access$WebViewComponentView$lambda$10($loadFailed$delegate, 1);
        new FrameLayout($resolvedUrl);
      L_ac:
        return new FrameLayout(..);
    }

    public Object invoke(Object p0) {
        WebViewComponentViewKt$WebViewComponentView$7$1.invoke(p0);
        return WebViewComponentViewKt$WebViewComponentView$7$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$7$1$configured$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$7$1$configured$1 extends Lambda {
    final String $resolvedUrl;

    public WebViewComponentViewKt$WebViewComponentView$7$1$configured$1(String p0) {
        $resolvedUrl = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$WebViewComponentView$7$1$configured$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        PaywallWebViewPrewarmer.Companion.getShared();
        PaywallWebViewPrewarmer.markWarmed($resolvedUrl);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1 extends Lambda {
    final zx3 $contentHeightCssPx$delegate;
    final zx3 $contentWidthCssPx$delegate;

    public WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1(zx3 p0, zx3 p1) {
        $contentWidthCssPx$delegate = p0;
        $contentHeightCssPx$delegate = p1;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        WebViewComponentViewKt$WebViewComponentView$7$1$onContentResize$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Integer p0, Integer p1) {
        if (if-eqz(p0)) goto L_16;
        p0.intValue();
        if (if-lez(Number.intValue(..))) goto L_a;
      L_a:
      L_b:
        if (if-eqz(0)) goto L_16;
        0.intValue();
        WebViewComponentViewKt.access$WebViewComponentView$lambda$4($contentWidthCssPx$delegate, Number.intValue(..));
      L_16:
        if (if-eqz(p1)) goto L_2b;
        p1.intValue();
        if (if-lez(Number.intValue(..))) goto L_1f;
      L_1f:
      L_20:
        if (if-eqz(0)) goto L_2b;
        0.intValue();
        WebViewComponentViewKt.access$WebViewComponentView$lambda$7($contentHeightCssPx$delegate, Number.intValue(..));
      L_2b:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1 extends Lambda {
    final zx3 $contentHeightCssPx$delegate;
    final zx3 $contentWidthCssPx$delegate;

    public WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1(zx3 p0, zx3 p1) {
        $contentWidthCssPx$delegate = p0;
        $contentHeightCssPx$delegate = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$WebViewComponentView$7$1$onDocumentReset$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        WebViewComponentViewKt.access$WebViewComponentView$lambda$4($contentWidthCssPx$delegate, 0);
        WebViewComponentViewKt.access$WebViewComponentView$lambda$7($contentHeightCssPx$delegate, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1 extends Lambda {
    final uy3 $loadFailed$delegate;

    public WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1(uy3 p0) {
        $loadFailed$delegate = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$WebViewComponentView$7$1$onLoadFailed$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        WebViewComponentViewKt.access$WebViewComponentView$lambda$10($loadFailed$delegate, 1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$8$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$8$1 extends Lambda {
    final WebViewBridgeHolder $bridgeHolder;

    public WebViewComponentViewKt$WebViewComponentView$8$1(WebViewBridgeHolder p0) {
        $bridgeHolder = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        WebViewComponentViewKt$WebViewComponentView$8$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(FrameLayout p0) {
        p0.getClass();
        PaywallWebViewPrewarmer.Companion.getShared();
        PaywallWebViewPrewarmer.onDisplayEnded();
        $bridgeHolder.getBridge();
        $bridgeHolder.setBridge(0);
        p0.getChildAt(0);
        if (if-eqz(p0)) goto L_24;
      L_24:
        if (if-eqz(ViewGroup.getChildAt(..))) goto L_29;
        WebViewComponentViewKt.releasePaywallWebView(ViewGroup.getChildAt(..), WebViewBridgeHolder.getBridge(..));
      L_29:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$WebViewComponentView$9
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$WebViewComponentView$9 extends Lambda {
    final int $$changed;
    final int $$default;
    final av3 $modifier;
    final PaywallState$Loaded$Components $state;
    final WebViewComponentStyle $style;

    public WebViewComponentViewKt$WebViewComponentView$9(WebViewComponentStyle p0, PaywallState$Loaded$Components p1, av3 p2, int p3, int p4) {
        $style = p0;
        $state = p1;
        $modifier = p2;
        $$changed = p3;
        $$default = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.intValue();
        WebViewComponentViewKt$WebViewComponentView$9.invoke(p0, Number.intValue(..));
        return Unit.a;
    }

    public final void invoke(yo0 p0, int p1) {
        ec4.S($$changed);
        WebViewComponentViewKt.WebViewComponentView($style, $state, $modifier, p0, ec4.S(..), $$default);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$configure$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewComponentViewKt$configure$1 extends WebChromeClient {
    public WebViewComponentViewKt$configure$1() {
        new WebChromeClient();
        return;
    }

    public boolean onConsoleMessage(ConsoleMessage p0) {
        p0.getClass();
        new StringBuilder("Paywalls V2 web_view console [");
        p0.messageLevel();
        new StringBuilder(..).append(ConsoleMessage.messageLevel(..));
        new StringBuilder(..).append("] ");
        p0.message();
        new StringBuilder(..).append(ConsoleMessage.message(..));
        new StringBuilder(..).append(" (");
        p0.sourceId();
        new StringBuilder(..).append(ConsoleMessage.sourceId(..));
        new StringBuilder(..).append(58);
        p0.lineNumber();
        new StringBuilder(..).append(ConsoleMessage.lineNumber(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        Logger.INSTANCE.d(StringBuilder.toString(..));
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createPaywallWebView$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createPaywallWebView$1 extends Lambda {
    public static final WebViewComponentViewKt$createPaywallWebView$1 INSTANCE;

    static <clinit>() {
        new WebViewComponentViewKt$createPaywallWebView$1();
        INSTANCE = new WebViewComponentViewKt$createPaywallWebView$1(..);
        return;
    }

    public WebViewComponentViewKt$createPaywallWebView$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        WebViewComponentViewKt$createPaywallWebView$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Integer p0, Integer p1) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createPaywallWebView$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createPaywallWebView$2 extends Lambda {
    public static final WebViewComponentViewKt$createPaywallWebView$2 INSTANCE;

    static <clinit>() {
        new WebViewComponentViewKt$createPaywallWebView$2();
        INSTANCE = new WebViewComponentViewKt$createPaywallWebView$2(..);
        return;
    }

    public WebViewComponentViewKt$createPaywallWebView$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$createPaywallWebView$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createPaywallWebView$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createPaywallWebView$3 extends Lambda {
    public static final WebViewComponentViewKt$createPaywallWebView$3 INSTANCE;

    static <clinit>() {
        new WebViewComponentViewKt$createPaywallWebView$3();
        INSTANCE = new WebViewComponentViewKt$createPaywallWebView$3(..);
        return;
    }

    public WebViewComponentViewKt$createPaywallWebView$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$createPaywallWebView$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createPaywallWebView$4$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createPaywallWebView$4$1 extends FunctionReferenceImpl {
    public WebViewComponentViewKt$createPaywallWebView$4$1(Object p0) {
        new FunctionReference(0, p0, WebViewJavaScriptBridge.class, "onMainFrameNavigationStarted", "onMainFrameNavigationStarted()V", 0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$createPaywallWebView$4$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        receiver.onMainFrameNavigationStarted();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createPaywallWebView$4$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createPaywallWebView$4$2 extends FunctionReferenceImpl {
    public WebViewComponentViewKt$createPaywallWebView$4$2(Object p0) {
        new FunctionReference(1, p0, PaywallWebView.class, "onContentGestureVerdict", "onContentGestureVerdict(Z)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        WebViewComponentViewKt$createPaywallWebView$4$2.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        receiver.onContentGestureVerdict(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createPaywallWebView$4$bridge$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createPaywallWebView$4$bridge$1 extends Lambda {
    final Function0 $onLoadFailed;
    final Ref$BooleanRef $terminalFailure;

    public WebViewComponentViewKt$createPaywallWebView$4$bridge$1(Ref$BooleanRef p0, Function0 p1) {
        $terminalFailure = p0;
        $onLoadFailed = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$createPaywallWebView$4$bridge$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        d = 1;
        $onLoadFailed.invoke();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewComponentViewKt$createWarmingWebView$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewComponentViewKt$createWarmingWebView$1$1 extends Lambda {
    public static final WebViewComponentViewKt$createWarmingWebView$1$1 INSTANCE;

    static <clinit>() {
        new WebViewComponentViewKt$createWarmingWebView$1$1();
        INSTANCE = new WebViewComponentViewKt$createWarmingWebView$1$1(..);
        return;
    }

    public WebViewComponentViewKt$createWarmingWebView$1$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewComponentViewKt$createWarmingWebView$1$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope$$serializer
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewEnvelope$$serializer {
    public static final int $stable;
    public static final WebViewEnvelope$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new WebViewEnvelope$$serializer();
        INSTANCE = new WebViewEnvelope$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope", new WebViewEnvelope$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("channel", 0);
        PluginGeneratedSerialDescriptor.j("protocol_version", 0);
        PluginGeneratedSerialDescriptor.j("kind", 0);
        PluginGeneratedSerialDescriptor.j("component_id", 0);
        PluginGeneratedSerialDescriptor.j("type", 1);
        PluginGeneratedSerialDescriptor.j("id", 1);
        PluginGeneratedSerialDescriptor.j("payload", 1);
        PluginGeneratedSerialDescriptor.j("error", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private WebViewEnvelope$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        WebViewEnvelope.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(mw2.a);
        np3.H(bw5.a);
        return 8;
    }

    public WebViewEnvelope deserialize(Decoder p0) {
        p0.getClass();
        WebViewEnvelope$$serializer.getDescriptor();
        p0.a(WebViewEnvelope$$serializer.getDescriptor(..));
        WebViewEnvelope.access$get$childSerializers$cp();
      L_1d:
        if (if-eqz(1)) goto L_88;
        Decoder.a(..).u(WebViewEnvelope$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(WebViewEnvelope$$serializer.getDescriptor(..), 7, bw5.a, 0);
      L_36:
        Decoder.a(..).a0(WebViewEnvelope$$serializer.getDescriptor(..), 6, mw2.a, 0);
        Decoder.a(..).a0(WebViewEnvelope$$serializer.getDescriptor(..), 5, bw5.a, 0);
        Decoder.a(..).a0(WebViewEnvelope$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).r(WebViewEnvelope$$serializer.getDescriptor(..), 3);
        Decoder.a(..).c0(WebViewEnvelope$$serializer.getDescriptor(..), 2, 4, 0);
        Decoder.a(..).n(WebViewEnvelope$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(WebViewEnvelope$$serializer.getDescriptor(..), 0);
      L_88:
        Decoder.a(..).b(WebViewEnvelope$$serializer.getDescriptor(..));
        new WebViewEnvelope(0, kp0.r(..), kp0.n(..), kp0.c0(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new WebViewEnvelope(..);
    }

    public Object deserialize(Decoder p0) {
        WebViewEnvelope$$serializer.deserialize(p0);
        return WebViewEnvelope$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return WebViewEnvelope$$serializer.descriptor;
    }

    public void serialize(Encoder p0, WebViewEnvelope p1) {
        p0.getClass();
        p1.getClass();
        WebViewEnvelope$$serializer.getDescriptor();
        p0.a(WebViewEnvelope$$serializer.getDescriptor(..));
        WebViewEnvelope.write$Self$revenuecatui_defaultsRelease(p1, Encoder.a(..), WebViewEnvelope$$serializer.getDescriptor(..));
        Encoder.a(..).b(WebViewEnvelope$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        WebViewEnvelope$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewEnvelope$Companion {
    private WebViewEnvelope$Companion() {
        new Object();
        return;
    }

    public WebViewEnvelope$Companion(DefaultConstructorMarker p0) {
        new WebViewEnvelope$Companion();
        return;
    }

    public final WebViewEnvelope parse(String p0) {
        p0.getClass();
        WebViewEnvelope.access$getJson$cp();
        WebViewEnvelope$Companion.serializer();
        xu2.b(p0, WebViewEnvelope$Companion.serializer(..));
        xu2.b(..).getChannel();
        Intrinsics.c(WebViewEnvelope.getChannel(..), "rc-web-components");
        if (if-eqz(Intrinsics.c(..))) goto L_22;
      L_22:
      L_23:
        return 0;
        return 0;
    }

    public final KSerializer serializer() {
        return WebViewEnvelope$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope$Companion$json$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewEnvelope$Companion$json$1 extends Lambda {
    public static final WebViewEnvelope$Companion$json$1 INSTANCE;

    static <clinit>() {
        new WebViewEnvelope$Companion$json$1();
        INSTANCE = new WebViewEnvelope$Companion$json$1(..);
        return;
    }

    public WebViewEnvelope$Companion$json$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        WebViewEnvelope$Companion$json$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(gv2 p0) {
        p0.getClass();
        c = 1;
        b = 0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope$Kind
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewEnvelope$Kind extends Enum {
    private static final WebViewEnvelope$Kind[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final WebViewEnvelope$Kind CONNECT;
    public static final WebViewEnvelope$Kind$Companion Companion;
    public static final WebViewEnvelope$Kind ERROR;
    public static final WebViewEnvelope$Kind INIT;
    public static final WebViewEnvelope$Kind MESSAGE;
    public static final WebViewEnvelope$Kind REJECT;
    public static final WebViewEnvelope$Kind REQUEST;
    public static final WebViewEnvelope$Kind RESPONSE;

    private static final WebViewEnvelope$Kind[] $values() {
        return v0;
    }

    static <clinit>() {
        new WebViewEnvelope$Kind("CONNECT", 0);
        CONNECT = new WebViewEnvelope$Kind(..);
        new WebViewEnvelope$Kind("INIT", 1);
        INIT = new WebViewEnvelope$Kind(..);
        new WebViewEnvelope$Kind("REJECT", 2);
        REJECT = new WebViewEnvelope$Kind(..);
        new WebViewEnvelope$Kind("MESSAGE", 3);
        MESSAGE = new WebViewEnvelope$Kind(..);
        new WebViewEnvelope$Kind("REQUEST", 4);
        REQUEST = new WebViewEnvelope$Kind(..);
        new WebViewEnvelope$Kind("RESPONSE", 5);
        RESPONSE = new WebViewEnvelope$Kind(..);
        new WebViewEnvelope$Kind("ERROR", 6);
        ERROR = new WebViewEnvelope$Kind(..);
        WebViewEnvelope$Kind.$values();
        $VALUES = WebViewEnvelope$Kind.$values(..);
        new WebViewEnvelope$Kind$Companion(0);
        Companion = new WebViewEnvelope$Kind$Companion(..);
        a.a(LazyThreadSafetyMode.e, WebViewEnvelope$Kind$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private WebViewEnvelope$Kind(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return WebViewEnvelope$Kind.$cachedSerializer$delegate;
    }

    public static WebViewEnvelope$Kind valueOf(String p0) {
        Enum.valueOf(WebViewEnvelope$Kind.class, p0);
        return Enum.valueOf(..);
    }

    public static WebViewEnvelope$Kind[] values() {
        WebViewEnvelope$Kind.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope$Kind$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

public final class WebViewEnvelope$Kind$Companion {
    private WebViewEnvelope$Kind$Companion() {
        new Object();
        return;
    }

    public WebViewEnvelope$Kind$Companion(DefaultConstructorMarker p0) {
        new WebViewEnvelope$Kind$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        WebViewEnvelope$Kind.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        WebViewEnvelope$Kind$Companion.get$cachedSerializer();
        return WebViewEnvelope$Kind$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope$Kind$Companion$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewEnvelope$Kind$Companion$1 extends Lambda {
    public static final WebViewEnvelope$Kind$Companion$1 INSTANCE;

    static <clinit>() {
        new WebViewEnvelope$Kind$Companion$1();
        INSTANCE = new WebViewEnvelope$Kind$Companion$1(..);
        return;
    }

    public WebViewEnvelope$Kind$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewEnvelope$Kind$Companion$1.invoke();
        return WebViewEnvelope$Kind$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        WebViewEnvelope$Kind.values();
        db7.s("com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewEnvelope.Kind", WebViewEnvelope$Kind.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewJavaScriptBridge$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewJavaScriptBridge$1 extends Lambda {
    public static final WebViewJavaScriptBridge$1 INSTANCE;

    static <clinit>() {
        new WebViewJavaScriptBridge$1();
        INSTANCE = new WebViewJavaScriptBridge$1(..);
        return;
    }

    public WebViewJavaScriptBridge$1() {
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        WebViewJavaScriptBridge$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Integer p0, Integer p1) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewJavaScriptBridge$2
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewJavaScriptBridge$2 extends Lambda {
    public static final WebViewJavaScriptBridge$2 INSTANCE;

    static <clinit>() {
        new WebViewJavaScriptBridge$2();
        INSTANCE = new WebViewJavaScriptBridge$2(..);
        return;
    }

    public WebViewJavaScriptBridge$2() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewJavaScriptBridge$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewJavaScriptBridge$3
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewJavaScriptBridge$3 extends Lambda {
    public static final WebViewJavaScriptBridge$3 INSTANCE;

    static <clinit>() {
        new WebViewJavaScriptBridge$3();
        INSTANCE = new WebViewJavaScriptBridge$3(..);
        return;
    }

    public WebViewJavaScriptBridge$3() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebViewJavaScriptBridge$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewJavaScriptBridge$Companion
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewJavaScriptBridge$Companion {
    private WebViewJavaScriptBridge$Companion() {
        new Object();
        return;
    }

    public WebViewJavaScriptBridge$Companion(DefaultConstructorMarker p0) {
        new WebViewJavaScriptBridge$Companion();
        return;
    }

    public final String escapeForJavaScript(String p0) {
        p0.getClass();
        d.r(p0, " ", "\\u2028");
        d.r(d.r(..), " ", "\\u2029");
        return d.r(..);
    }

    public final Integer resizeDimension(c p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.get(p1);
        if (if-eqz(p0)) goto L_12;
      L_12:
      L_13:
        if (if-nez(0)) goto L_16;
      L_16:
        0.b();
        if (if-eqz(d.b(..))) goto L_1d;
      L_1d:
        0.a();
        c.f(d.a(..));
        if (if-eqz(c.f(..))) goto L_51;
        c.f(..).doubleValue();
        Math.abs(Double.doubleValue(..), vv2.a);
        if (if-gtz(Math.abs(..))) goto L_51;
        if (if-gtz(0L)) goto L_41;
      L_41:
        if (if-lez(0)) goto L_4b;
      L_4b:
        Integer.valueOf(Color(0x40C38800));
        return Integer.valueOf(..);
      L_51:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.components.webview.WebViewJavaScriptBridge$webMessageListener$1$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.components.webview;

final class WebViewJavaScriptBridge$webMessageListener$1$1 extends SuspendLambda {
    final String $data;
    final boolean $isMainFrame;
    final Uri $sourceOrigin;
    int label;
    final WebViewJavaScriptBridge this$0;

    public WebViewJavaScriptBridge$webMessageListener$1$1(WebViewJavaScriptBridge p0, String p1, Uri p2, boolean p3, nv0 p4) {
        this$0 = p0;
        $data = p1;
        $sourceOrigin = p2;
        $isMainFrame = p3;
        new SuspendLambda(2, p4);
        return;
    }

    public final nv0 create(Object p0, nv0 p1) {
        new WebViewJavaScriptBridge$webMessageListener$1$1(this$0, $data, $sourceOrigin, $isMainFrame, p1);
        return new WebViewJavaScriptBridge$webMessageListener$1$1(..);
    }

    public Object invoke(Object p0, Object p1) {
        WebViewJavaScriptBridge$webMessageListener$1$1.invoke(p0, p1);
        return WebViewJavaScriptBridge$webMessageListener$1$1.invoke(..);
    }

    public final Object invoke(CoroutineScope p0, nv0 p1) {
        WebViewJavaScriptBridge$webMessageListener$1$1.create(p0, p1);
        WebViewJavaScriptBridge$webMessageListener$1$1.invokeSuspend(Unit.a);
        return WebViewJavaScriptBridge$webMessageListener$1$1.invokeSuspend(..);
    }

    public final Object invokeSuspend(Object p0) {
        if (if-nez(label)) goto L_17;
        b.b(p0);
        WebViewJavaScriptBridge.access$handleInboundMessage(this$0, $data, $sourceOrigin, $isMainFrame);
        return Unit.a;
      L_17:
        ra0.p("call to 'resume' before 'invoke' with coroutine");
        return 0;
    }

}

