// Package bundle: com.revenuecat.purchases.amazon.purchasing (5 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity
// ============================================================
package com.revenuecat.purchases.amazon.purchasing;

public final class ProxyAmazonBillingActivity extends Activity {
    public static final ProxyAmazonBillingActivity$Companion Companion = null;
    public static final String EXTRAS_PURCHASING_SERVICE_PROVIDER = "purchasing_service_provider";
    public static final String EXTRAS_REQUEST_ID = "request_id";
    public static final String EXTRAS_RESULT_RECEIVER = "result_receiver";
    public static final String EXTRAS_SKU = "sku";
    private ProxyAmazonBillingDelegate proxyAmazonBillingDelegate;

    static <clinit>() {
        new ProxyAmazonBillingActivity$Companion(0);
        Companion = new ProxyAmazonBillingActivity$Companion(..);
        return;
    }

    public ProxyAmazonBillingActivity() {
        new Activity();
        return;
    }

    public static void getProxyAmazonBillingDelegate$purchases_defaultsRelease$annotations() {
        return;
    }

    public final ProxyAmazonBillingDelegate getProxyAmazonBillingDelegate$purchases_defaultsRelease() {
        return proxyAmazonBillingDelegate;
    }

    public void onCreate(Bundle p0) {
        Context.setTheme(R$style.ProxyAmazonBillingActivityTheme);
        Activity.onCreate(p0);
        new ProxyAmazonBillingDelegate();
        proxyAmazonBillingDelegate = new ProxyAmazonBillingDelegate(..);
        new ProxyAmazonBillingDelegate(..).onCreate(this, p0);
        return;
    }

    public void onDestroy() {
        Activity.onDestroy();
        if (if-eqz(proxyAmazonBillingDelegate)) goto L_a;
        proxyAmazonBillingDelegate.onDestroy(this);
      L_a:
        proxyAmazonBillingDelegate = 0;
        return;
    }

    public final void setProxyAmazonBillingDelegate$purchases_defaultsRelease(ProxyAmazonBillingDelegate p0) {
        proxyAmazonBillingDelegate = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivityBroadcastReceiver
// ============================================================
package com.revenuecat.purchases.amazon.purchasing;

public final class ProxyAmazonBillingActivityBroadcastReceiver extends BroadcastReceiver {
    public static final ProxyAmazonBillingActivityBroadcastReceiver$Companion Companion = null;
    public static final String PURCHASE_FINISHED_ACTION = "com.revenuecat.purchases.purchase_finished";
    private final WeakReference activity;
    private boolean onReceiveCalled;

    static <clinit>() {
        new ProxyAmazonBillingActivityBroadcastReceiver$Companion(0);
        Companion = new ProxyAmazonBillingActivityBroadcastReceiver$Companion(..);
        return;
    }

    public ProxyAmazonBillingActivityBroadcastReceiver(Activity p0) {
        p0.getClass();
        new BroadcastReceiver();
        new WeakReference(p0);
        activity = new WeakReference(..);
        return;
    }

    public static void getOnReceiveCalled$annotations() {
        return;
    }

    public final boolean getOnReceiveCalled() {
        return onReceiveCalled;
    }

    public void onReceive(Context p0, Intent p1) {
        p0.getClass();
        p1.getClass();
        onReceiveCalled = 1;
        activity.get();
        if (if-eqz(Reference.get(..))) goto L_16;
        Reference.get(..).finish();
      L_16:
        return;
    }

    public final void setOnReceiveCalled(boolean p0) {
        onReceiveCalled = p0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingDelegate
// ============================================================
package com.revenuecat.purchases.amazon.purchasing;

public final class ProxyAmazonBillingDelegate {
    private ProxyAmazonBillingActivityBroadcastReceiver broadcastReceiver;
    private final IntentFilter filter;

    public ProxyAmazonBillingDelegate() {
        new Object();
        ProxyAmazonBillingActivityBroadcastReceiver$Companion.newPurchaseFinishedIntentFilter();
        filter = ProxyAmazonBillingActivityBroadcastReceiver$Companion.newPurchaseFinishedIntentFilter(..);
        return;
    }

    public static void getBroadcastReceiver$purchases_defaultsRelease$annotations() {
        return;
    }

    public final ProxyAmazonBillingActivityBroadcastReceiver getBroadcastReceiver$purchases_defaultsRelease() {
        return broadcastReceiver;
    }

    public final void onCreate(Activity p0, Bundle p1) {
        p0.getClass();
        new ProxyAmazonBillingActivityBroadcastReceiver(p0);
        broadcastReceiver = new ProxyAmazonBillingActivityBroadcastReceiver(..);
        p0.registerReceiver(new ProxyAmazonBillingActivityBroadcastReceiver(..), filter, 2);
        if (if-nez(p1)) goto L_22;
        p0.getIntent();
        Activity.getIntent(..).getClass();
        ProxyAmazonBillingDelegate.startAmazonPurchase$purchases_defaultsRelease(Activity.getIntent(..));
        if (if-nez(ProxyAmazonBillingDelegate.startAmazonPurchase$purchases_defaultsRelease(..))) goto L_22;
        p0.finish();
      L_22:
        return;
    }

    public final void onDestroy(Activity p0) {
        p0.getClass();
        p0.unregisterReceiver(broadcastReceiver);
        broadcastReceiver = 0;
        return;
    }

    public final void setBroadcastReceiver$purchases_defaultsRelease(ProxyAmazonBillingActivityBroadcastReceiver p0) {
        broadcastReceiver = p0;
        return;
    }

    public final RequestId startAmazonPurchase$purchases_defaultsRelease(Intent p0) {
        p0.getClass();
        p0.getStringExtra("sku");
        p0.getParcelableExtra("result_receiver");
        p0.getParcelableExtra("purchasing_service_provider");
        if (if-eqz(Intent.getStringExtra(..))) goto L_36;
        if (if-eqz(Intent.getParcelableExtra(..))) goto L_36;
        if (if-nez(Intent.getParcelableExtra(..))) goto L_21;
      L_21:
        Intent.getParcelableExtra(..).purchase(Intent.getStringExtra(..));
        new Bundle();
        new Bundle(..).putParcelable("request_id", PurchasingServiceProvider.purchase(..));
        Intent.getParcelableExtra(..).send(0, new Bundle(..));
        return PurchasingServiceProvider.purchase(..);
      L_36:
        new Bundle(..).toUri(0);
        Arrays.copyOf(v5, 1);
        String.format("Failed to make purchase. Arguments are invalid. \n Intent: %s", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, String.format(..));
        LogUtilsKt.errorLog(new PurchasesError(..));
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity$Companion
// ============================================================
package com.revenuecat.purchases.amazon.purchasing;

public final class ProxyAmazonBillingActivity$Companion {
    private ProxyAmazonBillingActivity$Companion() {
        new Object();
        return;
    }

    public ProxyAmazonBillingActivity$Companion(DefaultConstructorMarker p0) {
        new ProxyAmazonBillingActivity$Companion();
        return;
    }

    public final Intent newStartIntent(Context p0, ResultReceiver p1, String p2, PurchasingServiceProvider p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Intent(p0, ProxyAmazonBillingActivity.class);
        new Intent(..).putExtra("result_receiver", p1);
        new Intent(..).putExtra("sku", p2);
        new Intent(..).putExtra("purchasing_service_provider", p3);
        return new Intent(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivityBroadcastReceiver$Companion
// ============================================================
package com.revenuecat.purchases.amazon.purchasing;

public final class ProxyAmazonBillingActivityBroadcastReceiver$Companion {
    private ProxyAmazonBillingActivityBroadcastReceiver$Companion() {
        new Object();
        return;
    }

    public ProxyAmazonBillingActivityBroadcastReceiver$Companion(DefaultConstructorMarker p0) {
        new ProxyAmazonBillingActivityBroadcastReceiver$Companion();
        return;
    }

    public final Intent newPurchaseFinishedIntent(String p0) {
        p0.getClass();
        new Intent("com.revenuecat.purchases.purchase_finished");
        new Intent(..).setPackage(p0);
        return new Intent(..);
    }

    public final IntentFilter newPurchaseFinishedIntentFilter() {
        new IntentFilter("com.revenuecat.purchases.purchase_finished");
        return new IntentFilter(..);
    }

}

