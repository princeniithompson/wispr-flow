// Package bundle: com.revenuecat.purchases.ui.revenuecatui.paywalls (3 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.paywalls.PaywallAssetWarmerImpl
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.paywalls;

public final class PaywallAssetWarmerImpl {
    public static final int $stable;

    public PaywallAssetWarmerImpl() {
        new Object();
        return;
    }

    public void prebootWebView(Context p0) {
        p0.getClass();
        PaywallWebViewStartUp.startUp$default(PaywallWebViewStartUp.INSTANCE, p0, 0, 2, 0);
        return;
    }

    public void warmImages(Context p0, List p1) {
        p0.getClass();
        p1.getClass();
        PaywallImageLoader.INSTANCE.get(p0);
        p1.iterator();
      L_10:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Iterable.iterator(..).next();
        new wk2(p0);
        c = Iterator.next(..);
        new wk2(..).a();
        PaywallImageLoader.get(..).b(wk2.a(..));
      L_2e:
        return;
    }

    public void warmWebViewUrls(Context p0, List p1) {
        p0.getClass();
        p1.getClass();
        p1.iterator();
      L_a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_20;
        Iterable.iterator(..).next();
        PaywallWebViewPrewarmer.Companion.getShared();
        PaywallWebViewPrewarmer.prewarm(p0, Iterator.next(..));
      L_20:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.paywalls.PaywallImageLoader
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.paywalls;

public final class PaywallImageLoader {
    public static final int $stable = 0;
    private static final String CACHE_FOLDER = "revenuecatui_cache";
    public static final PaywallImageLoader INSTANCE = null;
    private static final long MAX_CACHE_SIZE_BYTES = 26214400L;
    private static pk2 cached;

    static <clinit>() {
        new PaywallImageLoader();
        INSTANCE = new PaywallImageLoader(..);
        $stable = 8;
        return;
    }

    private PaywallImageLoader() {
        new Object();
        return;
    }

    public final pk2 get(Context p0) {
        p0.getClass();
        if (if-nez(PaywallImageLoader.cached)) goto L_21;
        new a(p0);
        new PaywallImageLoader$get$1(p0);
        a.b(new PaywallImageLoader$get$1(..));
        c = a.b(..);
        new a(..).a();
        cached = a.a(..);
      L_21:
        return a.a(..);
      L_23:
        throw a.b(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ui.revenuecatui.paywalls.PaywallImageLoader$get$1
// ============================================================
package com.revenuecat.purchases.ui.revenuecatui.paywalls;

final class PaywallImageLoader$get$1 extends Lambda {
    final Context $context;

    public PaywallImageLoader$get$1(Context p0) {
        $context = p0;
        new Lambda(0);
        return;
    }

    public final fd1 invoke() {
        new ed1();
        $context.getCacheDir();
        Context.getCacheDir(..).getClass();
        vu1.g(Context.getCacheDir(..), "revenuecatui_cache");
        a82.z(vu1.g(..));
        a = a82.z(..);
        c = 0L;
        f = 26214400L;
        new ed1(..).a();
        return ed1.a(..);
    }

    public Object invoke() {
        PaywallImageLoader$get$1.invoke();
        return PaywallImageLoader$get$1.invoke(..);
    }

}

