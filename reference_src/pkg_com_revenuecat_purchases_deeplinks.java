// Package bundle: com.revenuecat.purchases.deeplinks (4 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.deeplinks.DeepLinkParser
// ============================================================
package com.revenuecat.purchases.deeplinks;

public final class DeepLinkParser {
    public static final DeepLinkParser INSTANCE = null;
    private static final String REDEEM_WEB_PURCHASE_HOST = "redeem_web_purchase";

    static <clinit>() {
        new DeepLinkParser();
        INSTANCE = new DeepLinkParser(..);
        return;
    }

    private DeepLinkParser() {
        new Object();
        return;
    }

    public final WebPurchaseRedemption parseWebPurchaseRedemption(Uri p0) {
        p0.getClass();
        p0.getHost();
        Intrinsics.c(Uri.getHost(..), "redeem_web_purchase");
        if (if-eqz(Intrinsics.c(..))) goto L_44;
        p0.getQueryParameter("redemption_token");
        if (if-eqz(Uri.getQueryParameter(..))) goto L_27;
        StringsKt.N(Uri.getQueryParameter(..));
        if (if-eqz(StringsKt.N(..))) goto L_21;
      L_21:
        new WebPurchaseRedemption(Uri.getQueryParameter(..));
        return new WebPurchaseRedemption(..);
      L_27:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_43;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Redemption token is missing web redemption deep link. Ignoring.");
      L_43:
        return 0;
      L_44:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_79;
        new StringBuilder("Redemption token is missing web redemption deep link. Ignoring.");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Unrecognized deep link host: ");
        Uri.getHost();
        new StringBuilder(..).append(Uri.getHost(..));
        new StringBuilder(..).append(". Ignoring");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_79:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.deeplinks.WebPurchaseRedemptionHelper
// ============================================================
package com.revenuecat.purchases.deeplinks;

public final class WebPurchaseRedemptionHelper {
    private final Backend backend;
    private final CustomerInfoUpdateHandler customerInfoUpdateHandler;
    private final IdentityManager identityManager;
    private final Handler mainHandler;
    private final OfflineEntitlementsManager offlineEntitlementsManager;

    public WebPurchaseRedemptionHelper(Backend p0, IdentityManager p1, OfflineEntitlementsManager p2, CustomerInfoUpdateHandler p3, Handler p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        backend = p0;
        identityManager = p1;
        offlineEntitlementsManager = p2;
        customerInfoUpdateHandler = p3;
        mainHandler = p4;
        return;
    }

    public WebPurchaseRedemptionHelper(Backend p0, IdentityManager p1, OfflineEntitlementsManager p2, CustomerInfoUpdateHandler p3, Handler p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_d;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
      L_d:
        new WebPurchaseRedemptionHelper(p0, p1, p2, p3, new Handler(..));
        return;
    }

    public static void a(Function0 p0) {
        WebPurchaseRedemptionHelper.dispatch$lambda$1(p0);
        return;
    }

    public static final void access$dispatchResult(WebPurchaseRedemptionHelper p0, RedeemWebPurchaseListener p1, RedeemWebPurchaseListener$Result p2) {
        p0.dispatchResult(p1, p2);
        return;
    }

    public static final CustomerInfoUpdateHandler access$getCustomerInfoUpdateHandler$p(WebPurchaseRedemptionHelper p0) {
        return customerInfoUpdateHandler;
    }

    public static final OfflineEntitlementsManager access$getOfflineEntitlementsManager$p(WebPurchaseRedemptionHelper p0) {
        return offlineEntitlementsManager;
    }

    private final void dispatch(Function0 p0) {
        Thread.currentThread();
        Looper.getMainLooper();
        Looper.getMainLooper(..).getThread();
        Intrinsics.c(Thread.currentThread(..), Looper.getThread(..));
        if (if-nez(Intrinsics.c(..))) goto L_2f;
        if (if-nez(mainHandler)) goto L_1f;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
      L_1f:
        new c9(19);
        e = p0;
        VarHandle.storeStoreFence();
        new Handler(..).post(new c9(..));
        return;
      L_2f:
        p0.invoke();
        return;
    }

    private static final void dispatch$lambda$1(Function0 p0) {
        p0.invoke();
        return;
    }

    private final void dispatchResult(RedeemWebPurchaseListener p0, RedeemWebPurchaseListener$Result p1) {
        new WebPurchaseRedemptionHelper$dispatchResult$1(p0, p1);
        WebPurchaseRedemptionHelper.dispatch(new WebPurchaseRedemptionHelper$dispatchResult$1(..));
        return;
    }

    public final void handleRedeemWebPurchase(WebPurchaseRedemption p0, RedeemWebPurchaseListener p1) {
        p0.getClass();
        p1.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_24;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Starting web purchase redemption.");
      L_24:
        identityManager.getCurrentAppUserID();
        p0.getRedemptionToken$purchases_defaultsRelease();
        new WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2(this, p1);
        backend.postRedeemWebPurchase(IdentityManager.getCurrentAppUserID(..), WebPurchaseRedemption.getRedemptionToken$purchases_defaultsRelease(..), new WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.deeplinks.WebPurchaseRedemptionHelper$dispatchResult$1
// ============================================================
package com.revenuecat.purchases.deeplinks;

final class WebPurchaseRedemptionHelper$dispatchResult$1 extends Lambda {
    final RedeemWebPurchaseListener$Result $result;
    final RedeemWebPurchaseListener $resultListener;

    public WebPurchaseRedemptionHelper$dispatchResult$1(RedeemWebPurchaseListener p0, RedeemWebPurchaseListener$Result p1) {
        $resultListener = p0;
        $result = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        WebPurchaseRedemptionHelper$dispatchResult$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $resultListener.handleResult($result);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.deeplinks.WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2
// ============================================================
package com.revenuecat.purchases.deeplinks;

final class WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2 extends Lambda {
    final RedeemWebPurchaseListener $listener;
    final WebPurchaseRedemptionHelper this$0;

    public WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2(WebPurchaseRedemptionHelper p0, RedeemWebPurchaseListener p1) {
        this$0 = p0;
        $listener = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        WebPurchaseRedemptionHelper$handleRedeemWebPurchase$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(RedeemWebPurchaseListener$Result p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_46;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_25;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Successfully redeemed web purchase. Updating customer info.");
      L_25:
        WebPurchaseRedemptionHelper.access$getOfflineEntitlementsManager$p(this$0);
        OfflineEntitlementsManager.resetOfflineCustomerInfoCache();
        WebPurchaseRedemptionHelper.access$getCustomerInfoUpdateHandler$p(this$0);
        p0.getCustomerInfo();
        CustomerInfoUpdateHandler.cacheAndNotifyListeners(RedeemWebPurchaseListener$Result$Success.getCustomerInfo(..));
        WebPurchaseRedemptionHelper.access$dispatchResult(this$0, $listener, p0);
        return;
      L_46:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Error redeeming web purchase: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        WebPurchaseRedemptionHelper.access$dispatchResult(this$0, $listener, p0);
        return;
    }

}

