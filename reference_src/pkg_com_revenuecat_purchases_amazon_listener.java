// Package bundle: com.revenuecat.purchases.amazon.listener (8 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.ProductDataResponseListener
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public abstract class ProductDataResponseListener {
    public static void access$onPurchaseResponse$jd(ProductDataResponseListener p0, PurchaseResponse p1) {
        p0.onPurchaseResponse(p1);
        return;
    }

    public static void access$onPurchaseUpdatesResponse$jd(ProductDataResponseListener p0, PurchaseUpdatesResponse p1) {
        p0.onPurchaseUpdatesResponse(p1);
        return;
    }

    public static void access$onUserDataResponse$jd(ProductDataResponseListener p0, UserDataResponse p1) {
        p0.onUserDataResponse(p1);
        return;
    }

    public abstract void getProductData(Set p0, String p1, Function1 p2, Function1 p3) {
        // native or abstract
    }

    public void onPurchaseResponse(PurchaseResponse p0) {
        p0.getClass();
        return;
    }

    public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse p0) {
        p0.getClass();
        return;
    }

    public void onUserDataResponse(UserDataResponse p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.PurchaseResponseListener
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public abstract class PurchaseResponseListener {
    public static void access$onProductDataResponse$jd(PurchaseResponseListener p0, ProductDataResponse p1) {
        p0.onProductDataResponse(p1);
        return;
    }

    public static void access$onPurchaseUpdatesResponse$jd(PurchaseResponseListener p0, PurchaseUpdatesResponse p1) {
        p0.onPurchaseUpdatesResponse(p1);
        return;
    }

    public static void access$onUserDataResponse$jd(PurchaseResponseListener p0, UserDataResponse p1) {
        p0.onUserDataResponse(p1);
        return;
    }

    public void onProductDataResponse(ProductDataResponse p0) {
        p0.getClass();
        return;
    }

    public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse p0) {
        p0.getClass();
        return;
    }

    public void onUserDataResponse(UserDataResponse p0) {
        p0.getClass();
        return;
    }

    public abstract void purchase(Handler p0, Activity p1, String p2, StoreProduct p3, Function2 p4, Function1 p5) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.PurchaseUpdatesResponseListener
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public abstract class PurchaseUpdatesResponseListener {
    public static void access$onProductDataResponse$jd(PurchaseUpdatesResponseListener p0, ProductDataResponse p1) {
        p0.onProductDataResponse(p1);
        return;
    }

    public static void access$onPurchaseResponse$jd(PurchaseUpdatesResponseListener p0, PurchaseResponse p1) {
        p0.onPurchaseResponse(p1);
        return;
    }

    public static void access$onUserDataResponse$jd(PurchaseUpdatesResponseListener p0, UserDataResponse p1) {
        p0.onUserDataResponse(p1);
        return;
    }

    public void onProductDataResponse(ProductDataResponse p0) {
        p0.getClass();
        return;
    }

    public void onPurchaseResponse(PurchaseResponse p0) {
        p0.getClass();
        return;
    }

    public void onUserDataResponse(UserDataResponse p0) {
        p0.getClass();
        return;
    }

    public abstract void queryPurchases(Function2 p0, Function1 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.UserDataResponseListener
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public abstract class UserDataResponseListener {
    public static void access$onProductDataResponse$jd(UserDataResponseListener p0, ProductDataResponse p1) {
        p0.onProductDataResponse(p1);
        return;
    }

    public static void access$onPurchaseResponse$jd(UserDataResponseListener p0, PurchaseResponse p1) {
        p0.onPurchaseResponse(p1);
        return;
    }

    public static void access$onPurchaseUpdatesResponse$jd(UserDataResponseListener p0, PurchaseUpdatesResponse p1) {
        p0.onPurchaseUpdatesResponse(p1);
        return;
    }

    public abstract void getUserData(Function1 p0, Function1 p1) {
        // native or abstract
    }

    public void onProductDataResponse(ProductDataResponse p0) {
        p0.getClass();
        return;
    }

    public void onPurchaseResponse(PurchaseResponse p0) {
        p0.getClass();
        return;
    }

    public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.ProductDataResponseListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public final class ProductDataResponseListener$DefaultImpls {
    public static void onPurchaseResponse(ProductDataResponseListener p0, PurchaseResponse p1) {
        p1.getClass();
        ProductDataResponseListener.access$onPurchaseResponse$jd(p0, p1);
        return;
    }

    public static void onPurchaseUpdatesResponse(ProductDataResponseListener p0, PurchaseUpdatesResponse p1) {
        p1.getClass();
        ProductDataResponseListener.access$onPurchaseUpdatesResponse$jd(p0, p1);
        return;
    }

    public static void onUserDataResponse(ProductDataResponseListener p0, UserDataResponse p1) {
        p1.getClass();
        ProductDataResponseListener.access$onUserDataResponse$jd(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.PurchaseResponseListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public final class PurchaseResponseListener$DefaultImpls {
    public static void onProductDataResponse(PurchaseResponseListener p0, ProductDataResponse p1) {
        p1.getClass();
        PurchaseResponseListener.access$onProductDataResponse$jd(p0, p1);
        return;
    }

    public static void onPurchaseUpdatesResponse(PurchaseResponseListener p0, PurchaseUpdatesResponse p1) {
        p1.getClass();
        PurchaseResponseListener.access$onPurchaseUpdatesResponse$jd(p0, p1);
        return;
    }

    public static void onUserDataResponse(PurchaseResponseListener p0, UserDataResponse p1) {
        p1.getClass();
        PurchaseResponseListener.access$onUserDataResponse$jd(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.PurchaseUpdatesResponseListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public final class PurchaseUpdatesResponseListener$DefaultImpls {
    public static void onProductDataResponse(PurchaseUpdatesResponseListener p0, ProductDataResponse p1) {
        p1.getClass();
        PurchaseUpdatesResponseListener.access$onProductDataResponse$jd(p0, p1);
        return;
    }

    public static void onPurchaseResponse(PurchaseUpdatesResponseListener p0, PurchaseResponse p1) {
        p1.getClass();
        PurchaseUpdatesResponseListener.access$onPurchaseResponse$jd(p0, p1);
        return;
    }

    public static void onUserDataResponse(PurchaseUpdatesResponseListener p0, UserDataResponse p1) {
        p1.getClass();
        PurchaseUpdatesResponseListener.access$onUserDataResponse$jd(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.listener.UserDataResponseListener$DefaultImpls
// ============================================================
package com.revenuecat.purchases.amazon.listener;

public final class UserDataResponseListener$DefaultImpls {
    public static void onProductDataResponse(UserDataResponseListener p0, ProductDataResponse p1) {
        p1.getClass();
        UserDataResponseListener.access$onProductDataResponse$jd(p0, p1);
        return;
    }

    public static void onPurchaseResponse(UserDataResponseListener p0, PurchaseResponse p1) {
        p1.getClass();
        UserDataResponseListener.access$onPurchaseResponse$jd(p0, p1);
        return;
    }

    public static void onPurchaseUpdatesResponse(UserDataResponseListener p0, PurchaseUpdatesResponse p1) {
        p1.getClass();
        UserDataResponseListener.access$onPurchaseUpdatesResponse$jd(p0, p1);
        return;
    }

}

