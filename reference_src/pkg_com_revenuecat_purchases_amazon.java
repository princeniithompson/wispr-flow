// Package bundle: com.revenuecat.purchases.amazon (62 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBackend
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBackend {
    private final BackendHelper backendHelper;
    private Map postAmazonReceiptCallbacks;

    public AmazonBackend(BackendHelper p0) {
        p0.getClass();
        new Object();
        backendHelper = p0;
        new LinkedHashMap();
        postAmazonReceiptCallbacks = new LinkedHashMap(..);
        return;
    }

    public static final BackendHelper access$getBackendHelper$p(AmazonBackend p0) {
        return backendHelper;
    }

    public final void getAmazonReceiptData(String p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        yp.v(Object.getClass(..));
        new AmazonBackend$getAmazonReceiptData$call$1(this, p1, p0, yp.v(..));
        new Pair(p2, p3);
        postAmazonReceiptCallbacks.containsKey(yp.v(..));
        if (if-nez(Map.containsKey(..))) goto L_3a;
        b.l(v3);
        postAmazonReceiptCallbacks.put(yp.v(..), b.l(..));
        Function0.invoke();
      L_3a:
        postAmazonReceiptCallbacks.get(yp.v(..));
        Map.get(..).getClass();
        Map.get(..).add(b.l(..));
      L_46:
        return;
      L_48:
        throw b.l(..);
    }

    public final Map getPostAmazonReceiptCallbacks() {
        return postAmazonReceiptCallbacks;
        throw postAmazonReceiptCallbacks;
    }

    public final void setPostAmazonReceiptCallbacks(Map p0) {
        p0.getClass();
        postAmazonReceiptCallbacks = p0;
        return;
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBackendKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBackendKt {
}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling extends BillingAbstract {
    private final AmazonBackend amazonBackend;
    private final Context applicationContext;
    private final AmazonCache cache;
    private boolean connected;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final boolean finishTransactions;
    private final Handler mainHandler;
    private final ProductDataResponseListener productDataHandler;
    private final PurchaseResponseListener purchaseHandler;
    private final PurchaseUpdatesResponseListener purchaseUpdatesHandler;
    private final PurchasingServiceProvider purchasingServiceProvider;
    private final ConcurrentLinkedQueue serviceRequests;
    private final UserDataResponseListener userDataHandler;

    public AmazonBilling(Context p0, AmazonBackend p1, AmazonCache p2, boolean p3, Handler p4, PurchasesStateProvider p5, DiagnosticsTracker p6, PurchasingServiceProvider p7, ProductDataResponseListener p8, PurchaseResponseListener p9, PurchaseUpdatesResponseListener p10, UserDataResponseListener p11, DateProvider p12) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        p12.getClass();
        new BillingAbstract(p5);
        applicationContext = p0;
        amazonBackend = p1;
        cache = p2;
        finishTransactions = p3;
        mainHandler = p4;
        diagnosticsTrackerIfEnabled = p6;
        purchasingServiceProvider = p7;
        productDataHandler = p8;
        purchaseHandler = p9;
        purchaseUpdatesHandler = p10;
        userDataHandler = p11;
        dateProvider = p12;
        new ConcurrentLinkedQueue();
        serviceRequests = new ConcurrentLinkedQueue(..);
        return;
    }

    public AmazonBilling(Context p0, AmazonBackend p1, AmazonCache p2, boolean p3, Handler p4, PurchasesStateProvider p5, DiagnosticsTracker p6, PurchasingServiceProvider p7, ProductDataResponseListener p8, PurchaseResponseListener p9, PurchaseUpdatesResponseListener p10, UserDataResponseListener p11, DateProvider p12, int p13, DefaultConstructorMarker p14) {
        if (if-eqz(v1)) goto L_d;
        new DefaultPurchasingServiceProvider();
      L_d:
      L_f:
        if (if-eqz(new DefaultPurchasingServiceProvider(..))) goto L_1c;
        new ProductDataHandler(p7, p4);
      L_1c:
      L_20:
        if (if-eqz(new ProductDataHandler(..))) goto L_33;
        new PurchaseHandler(p7, p0, p6, 0, 8, 0);
      L_33:
      L_35:
        if (if-eqz(new ProductDataHandler(..))) goto L_40;
        new PurchaseUpdatesHandler(p7);
      L_40:
      L_42:
        if (if-eqz(new PurchaseUpdatesHandler(..))) goto L_51;
        new UserDataHandler(p7, p4, 0, 4, 0);
      L_51:
      L_53:
        if (if-eqz(p13)) goto L_6f;
        new DefaultDateProvider();
      L_5d:
      L_6f:
      L_72:
        new AmazonBilling(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public AmazonBilling(Context p0, DeviceCache p1, boolean p2, Handler p3, BackendHelper p4, PurchasesStateProvider p5, DiagnosticsTracker p6) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new AmazonBackend(p4);
        new AmazonCache(p1);
        new AmazonBilling(p0, new AmazonBackend(..), new AmazonCache(..), p2, p3, p5, p6, 0, 0, 0, 0, 0, 0, 8064, 0);
        return;
    }

    public static void a(AmazonBilling p0) {
        AmazonBilling.startConnection$lambda$0(p0);
        return;
    }

    public static final AmazonCache access$getCache$p(AmazonBilling p0) {
        return cache;
    }

    public static final DateProvider access$getDateProvider$p(AmazonBilling p0) {
        return dateProvider;
    }

    public static final Handler access$getMainHandler$p(AmazonBilling p0) {
        return mainHandler;
    }

    public static final void access$getMissingSkusForReceipts(AmazonBilling p0, String p1, List p2, Function2 p3) {
        p0.getMissingSkusForReceipts(p1, p2, p3);
        return;
    }

    public static final ProductDataResponseListener access$getProductDataHandler$p(AmazonBilling p0) {
        return productDataHandler;
    }

    public static final PurchaseResponseListener access$getPurchaseHandler$p(AmazonBilling p0) {
        return purchaseHandler;
    }

    public static final PurchaseUpdatesResponseListener access$getPurchaseUpdatesHandler$p(AmazonBilling p0) {
        return purchaseUpdatesHandler;
    }

    public static final PurchasingServiceProvider access$getPurchasingServiceProvider$p(AmazonBilling p0) {
        return purchasingServiceProvider;
    }

    public static final String access$getTermSkuFromJSON(AmazonBilling p0, JSONObject p1) {
        p0.getTermSkuFromJSON(p1);
        return AmazonBilling.getTermSkuFromJSON(..);
    }

    public static final UserDataResponseListener access$getUserDataHandler$p(AmazonBilling p0) {
        return userDataHandler;
    }

    public static final void access$handleReceipt(AmazonBilling p0, Receipt p1, UserData p2, StoreProduct p3, PresentedOfferingContext p4) {
        p0.handleReceipt(p1, p2, p3, p4);
        return;
    }

    public static final void access$logErrorsIfAny(AmazonBilling p0, Map p1) {
        p0.logErrorsIfAny(p1);
        return;
    }

    public static final void access$onPurchaseError(AmazonBilling p0, PurchasesError p1) {
        p0.onPurchaseError(p1);
        return;
    }

    public static final Map access$toMapOfReceiptHashesToRestoredPurchases(AmazonBilling p0, List p1, Map p2, UserData p3) {
        p0.toMapOfReceiptHashesToRestoredPurchases(p1, p2, p3);
        return AmazonBilling.toMapOfReceiptHashesToRestoredPurchases(..);
    }

    public static final void access$trackAmazonQueryProductDetailsRequestIfNeeded(AmazonBilling p0, boolean p1, Date p2, Set p3) {
        p0.trackAmazonQueryProductDetailsRequestIfNeeded(p1, p2, p3);
        return;
    }

    public static final void access$trackAmazonQueryPurchasesRequestIfNeeded(AmazonBilling p0, boolean p1, Date p2, List p3) {
        p0.trackAmazonQueryPurchasesRequestIfNeeded(p1, p2, p3);
        return;
    }

    public static void b(Function1 p0) {
        AmazonBilling.executePendingRequests$lambda$14$lambda$13(p0);
        return;
    }

    private final void executePendingRequests() {
      L_1:
        AmazonBilling.isConnected();
        if (if-eqz(AmazonBilling.isConnected(..))) goto L_28;
        serviceRequests.isEmpty();
        if (if-nez(ConcurrentLinkedQueue.isEmpty(..))) goto L_28;
        serviceRequests.remove();
        new db(0);
        e = AbstractQueue.remove(..);
        VarHandle.storeStoreFence();
        AmazonBilling.runOnUIThread(new db(..));
      L_28:
        return;
      L_2a:
        throw AbstractQueue.remove(..);
    }

    private static final void executePendingRequests$lambda$14$lambda$13(Function1 p0) {
        p0.invoke(0);
        return;
    }

    private final void executeRequestOnUIThread(Function1 p0) {
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_1f;
        serviceRequests.add(p0);
        AmazonBilling.isConnected();
        if (if-nez(AmazonBilling.isConnected(..))) goto L_1c;
        BillingAbstract.startConnection$default(this, 0L, v2, 1, 0);
      L_1c:
        AmazonBilling.executePendingRequests();
      L_1f:
        return;
      L_21:
        throw 1;
    }

    private final void getMissingSkusForReceipts(String p0, List p1, Function2 p2) {
        cache.getReceiptSkus();
        c.r(AmazonCache.getReceiptSkus(..));
        new LinkedHashMap();
        new ArrayList();
        p1.iterator();
      L_18:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductType();
        if (if-ne(Receipt.getProductType(..), ProductType.SUBSCRIPTION)) goto L_2e;
      L_2e:
        new ArrayList(..).add(Iterator.next(..));
      L_32:
        ok0.p(new ArrayList(..), 10);
        new ArrayList(ok0.p(..));
        new ArrayList(..).iterator();
      L_41:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5e;
        ArrayList.iterator(..).next();
        Iterator.next(..).getReceiptId();
        Iterator.next(..).getSku();
        new Pair(Receipt.getReceiptId(..), Receipt.getSku(..));
        new ArrayList(..).add(new Pair(..));
      L_5e:
        c.m(c.r(..), new ArrayList(..));
        new ArrayList();
        p1.iterator();
      L_6a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_83;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductType();
        if (if-ne(Receipt.getProductType(..), ProductType.SUBSCRIPTION)) goto L_6a;
        new ArrayList(..).add(Iterator.next(..));
      L_83:
        new ArrayList();
        new ArrayList(..).iterator();
      L_8c:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a7;
        ArrayList.iterator(..).next();
        Iterator.next(..).getReceiptId();
        AmazonCache.getReceiptSkus(..).containsKey(Receipt.getReceiptId(..));
        if (if-nez(Map.containsKey(..))) goto L_8c;
        new ArrayList(..).add(Iterator.next(..));
      L_a7:
        new ArrayList(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_b1;
        p2.invoke(c.r(..), new LinkedHashMap(..));
        return;
      L_b1:
        new Object();
        new ArrayList(..).size();
        d = ArrayList.size(..);
        new ArrayList(..).iterator();
      L_c0:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_ec;
        ArrayList.iterator(..).next();
        Iterator.next(..).getReceiptId();
        Receipt.getReceiptId(..).getClass();
        new AmazonBilling$getMissingSkusForReceipts$1$1(c.r(..), Iterator.next(..), new Object(..), this, p2, new LinkedHashMap(..));
        new AmazonBilling$getMissingSkusForReceipts$1$2(new LinkedHashMap(..), Iterator.next(..), new Object(..), p2, c.r(..));
        amazonBackend.getAmazonReceiptData(Receipt.getReceiptId(..), p0, new AmazonBilling$getMissingSkusForReceipts$1$1(..), new AmazonBilling$getMissingSkusForReceipts$1$2(..));
      L_ec:
        return;
    }

    private final String getTermSkuFromJSON(JSONObject p0) {
        p0.getString("termSku");
        return JSONObject.getString(..);
        return 0;
    }

    private final void handleReceipt(Receipt p0, UserData p1, StoreProduct p2, PresentedOfferingContext p3) {
        p0.getProductType();
        if (if-eq(Receipt.getProductType(..), ProductType.SUBSCRIPTION)) goto L_20;
        p2.getId();
        StoreTransactionConversionsKt.toStoreTransaction(p0, StoreProduct.getId(..), p3, PurchaseState.PURCHASED, p1);
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_1f;
        a.c(StoreTransactionConversionsKt.toStoreTransaction(..));
        BillingAbstract$PurchasesUpdatedListener.onPurchasesUpdated(a.c(..));
      L_1f:
        return;
      L_20:
        a.c(..).getReceiptId();
        Receipt.getReceiptId(..).getClass();
        p1.getUserId();
        UserData.getUserId(..).getClass();
        new AmazonBilling$handleReceipt$1(a.c(..), p3, p1, BillingAbstract.getPurchasesUpdatedListener(..));
        new AmazonBilling$handleReceipt$2(BillingAbstract.getPurchasesUpdatedListener(..));
        amazonBackend.getAmazonReceiptData(Receipt.getReceiptId(..), UserData.getUserId(..), new AmazonBilling$handleReceipt$1(..), new AmazonBilling$handleReceipt$2(..));
        return;
    }

    private final void logErrorsIfAny(Map p0) {
        p0.isEmpty();
        if (if-nez(Map.isEmpty(..))) goto L_1da;
        p0.keySet();
        CollectionsKt.S(Map.keySet(..), "\n", 0, 0, 0, 62);
        new AmazonBilling$logErrorsIfAny$$inlined$log$1(LogIntent.AMAZON_ERROR, CollectionsKt.S(..));
        LogIntent.AMAZON_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1da;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1da:
        return;
    }

    private final void onPurchaseError(PurchasesError p0) {
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_9;
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(p0);
      L_9:
        return;
    }

    private final void performStartConnection() {
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_7;
        return;
      L_7:
        purchasingServiceProvider.registerListener(applicationContext, this);
        connected = 1;
        BillingAbstract.getStateListener();
        if (if-eqz(BillingAbstract.getStateListener(..))) goto L_1d;
        BillingAbstract.getStateListener(..).onConnected();
      L_1d:
        AmazonBilling.executePendingRequests();
        return;
    }

    private final void queryPurchases(boolean p0, Function1 p1, Function1 p2) {
        new AmazonBilling$queryPurchases$1(this, p2, p0, p1);
        AmazonBilling.executeRequestOnUIThread(new AmazonBilling$queryPurchases$1(..));
        return;
    }

    private final void runOnUIThread(Runnable p0) {
        Looper.getMainLooper();
        Looper.getMainLooper(..).getThread();
        Thread.currentThread();
        Intrinsics.c(Looper.getThread(..), Thread.currentThread(..));
        if (if-eqz(Intrinsics.c(..))) goto L_16;
        p0.run();
        return;
      L_16:
        mainHandler.post(p0);
        return;
    }

    private final boolean shouldFinishTransactions() {
        if (if-eqz(finishTransactions)) goto L_6;
        return 1;
      L_6:
        new AmazonBilling$shouldFinishTransactions$$inlined$log$1(LogIntent.AMAZON_WARNING);
        LogIntent.AMAZON_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d0:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c9;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c9:
        return 0;
    }

    private static final void startConnection$lambda$0(AmazonBilling p0) {
        p0.performStartConnection();
        return;
    }

    private final Map toMapOfReceiptHashesToRestoredPurchases(List p0, Map p1, UserData p2) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_201;
        Iterable.iterator(..).next();
        Iterator.next(..).getReceiptId();
        p1.get(Receipt.getReceiptId(..));
        if (if-nez(Map.get(..))) goto L_1e4;
        new AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1(LogIntent.AMAZON_ERROR);
        LogIntent.AMAZON_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_eb:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1fa;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1e4:
        StoreTransactionConversionsKt.toStoreTransaction(db0.g(..), Function0.invoke(..), 0, PurchaseState.UNSPECIFIED_STATE, p2);
        db0.g(..).getReceiptId();
        Receipt.getReceiptId(..).getClass();
        UtilsKt.sha1(Receipt.getReceiptId(..));
        new Pair(UtilsKt.sha1(..), StoreTransactionConversionsKt.toStoreTransaction(..));
      L_1fa:
        if (if-eqz(new Pair(..))) goto L_9;
        new ArrayList(..).add(new Pair(..));
      L_201:
        c.o(new ArrayList(..));
        return c.o(..);
    }

    private final void trackAmazonQueryProductDetailsRequestIfNeeded(boolean p0, Date p1, Set p2) {
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_13;
        dateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p1, DateProvider.getNow(..));
        diagnosticsTrackerIfEnabled.trackAmazonQueryProductDetailsRequest-KLykuaI(DurationExtensionsKt.between(..), v2, p0, p2);
      L_13:
        return;
    }

    private final void trackAmazonQueryPurchasesRequestIfNeeded(boolean p0, Date p1, List p2) {
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_39;
        dateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, p1, DateProvider.getNow(..));
        if (if-eqz(p2)) goto L_35;
        ok0.p(p2, 10);
        new ArrayList(ok0.p(..));
        p2.iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_36;
        Iterable.iterator(..).next();
        Iterator.next(..).getSku();
        new ArrayList(..).add(Receipt.getSku(..));
      L_35:
      L_36:
        diagnosticsTrackerIfEnabled.trackAmazonQueryPurchasesRequest-KLykuaI(DurationExtensionsKt.between(..), v2, p0, 0);
      L_39:
        return;
    }

    public void consumeAndSave(boolean p0, StoreTransaction p1, boolean p2, PostReceiptInitiationSource p3) {
        p1.getClass();
        p3.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-eqz(AmazonBilling.shouldFinishTransactions(..))) goto L_35;
        p1.getType();
        if (if-ne(StoreTransaction.getType(..), ProductType.UNKNOWN)) goto L_15;
      L_15:
        p1.getPurchaseState();
        if (if-ne(StoreTransaction.getPurchaseState(..), PurchaseState.PENDING)) goto L_1e;
      L_1e:
        if (if-eqz(p0)) goto L_28;
        new AmazonBilling$consumeAndSave$1(this, p1);
        AmazonBilling.executeRequestOnUIThread(new AmazonBilling$consumeAndSave$1(..));
      L_28:
        p1.getPurchaseToken();
        p1.isAutoRenewing();
        cache.addSuccessfullyPostedToken(StoreTransaction.getPurchaseToken(..), StoreTransaction.isAutoRenewing(..));
      L_35:
        return;
    }

    public void endConnection() {
        return;
    }

    public void findPurchaseInPurchaseHistory(String p0, ProductType p1, String p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1(LogIntent.DEBUG, p2, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d9:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d2:
        new AmazonBilling$findPurchaseInPurchaseHistory$2(p3, p2, p4);
        AmazonBilling.queryAllPurchases(p0, new AmazonBilling$findPurchaseInPurchaseHistory$2(..), p4);
        return;
    }

    public void getAmazonLWAConsentStatus(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new AmazonBilling$getAmazonLWAConsentStatus$1(this, p1, p0);
        AmazonBilling.executeRequestOnUIThread(new AmazonBilling$getAmazonLWAConsentStatus$1(..));
        return;
    }

    public void getProductData(Set p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        productDataHandler.getProductData(p0, p1, p2, p3);
        return;
    }

    public void getStorefront(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new AmazonBilling$getStorefront$1(this, p1, p0);
        AmazonBilling.executeRequestOnUIThread(new AmazonBilling$getStorefront$1(..));
        return;
    }

    public void getUserData(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        userDataHandler.getUserData(p0, p1);
        return;
    }

    public boolean isConnected() {
        return connected;
    }

    public void makePurchaseAsync(Activity p0, String p1, PurchasingData p2, ReplaceProductInfo p3, PresentedOfferingContext p4, Boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(p5)) goto L_11;
      L_11:
      L_12:
        if (if-nez(0)) goto L_3b;
        Arrays.copyOf(Object.getClass(..), 2);
        String.format("Purchase for a %s purchase must be a %s.", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.UnknownError, String.format(..));
        LogUtilsKt.errorLog(new PurchasesError(..));
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_20a;
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(new PurchasesError(..));
        return;
      L_3b:
        String.format(..).getStoreProduct();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_47;
      L_47:
        if (if-eqz("Purchase for a %s purchase must be a %s.")) goto L_20b;
        new AmazonBilling$makePurchaseAsync$$inlined$log$1(LogIntent.AMAZON_WARNING);
        LogIntent.AMAZON_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_20a:
        return;
      L_20b:
        new AmazonBilling$makePurchaseAsync$2(db0.g(..), Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..), AmazonPurchasingData$Product.getStoreProduct(..), p4);
        db0.g(..).executeRequestOnUIThread(new AmazonBilling$makePurchaseAsync$2(..));
        return;
    }

    public void normalizePurchaseData(String p0, String p1, String p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        cache.getReceiptSkus();
        AmazonCache.getReceiptSkus(..).get(p1);
        if (if-eqz(Map.get(..))) goto L_21;
        p3.invoke(Map.get(..));
        return;
      L_21:
        new AmazonBilling$normalizePurchaseData$2(this, p4, p1, p3);
        new AmazonBilling$normalizePurchaseData$3(p4);
        amazonBackend.getAmazonReceiptData(p1, p2, new AmazonBilling$normalizePurchaseData$2(..), new AmazonBilling$normalizePurchaseData$3(..));
        return;
    }

    public void onProductDataResponse(ProductDataResponse p0) {
        p0.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_a;
        return;
      L_a:
        productDataHandler.onProductDataResponse(p0);
        return;
    }

    public void onPurchaseResponse(PurchaseResponse p0) {
        p0.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_a;
        return;
      L_a:
        purchaseHandler.onPurchaseResponse(p0);
        return;
    }

    public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse p0) {
        p0.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_a;
        return;
      L_a:
        purchaseUpdatesHandler.onPurchaseUpdatesResponse(p0);
        return;
    }

    public void onUserDataResponse(UserDataResponse p0) {
        p0.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_a;
        return;
      L_a:
        userDataHandler.onUserDataResponse(p0);
        return;
    }

    public void purchase(Handler p0, Activity p1, String p2, StoreProduct p3, Function2 p4, Function1 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        purchaseHandler.purchase(p0, p1, p2, p3, p4, p5);
        return;
    }

    public void queryAllPurchases(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new AmazonBilling$queryAllPurchases$1(p1);
        AmazonBilling.queryPurchases(0, new AmazonBilling$queryAllPurchases$1(..), p2);
        return;
    }

    public void queryProductDetailsAsync(ProductType p0, Set p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_13;
        return;
      L_13:
        new AmazonBilling$queryProductDetailsAsync$1(this, p3, p1, p2);
        AmazonBilling.executeRequestOnUIThread(new AmazonBilling$queryProductDetailsAsync$1(..));
        return;
    }

    public void queryPurchases(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        AmazonBilling.shouldFinishTransactions();
        if (if-nez(AmazonBilling.shouldFinishTransactions(..))) goto L_10;
        return;
      L_10:
        AmazonBilling.queryPurchases(1, p1, p2);
        return;
    }

    public void queryPurchases(Function2 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        purchaseUpdatesHandler.queryPurchases(p0, p1);
        return;
    }

    public void showInAppMessagesIfNeeded(Activity p0, List p1, Function0 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        return;
    }

    public void startConnection(long p0) {
        new l3(1);
        e = this;
        VarHandle.storeStoreFence();
        AmazonBilling.runOnUIThread(new l3(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBillingKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBillingKt {
    private static final String TERM_SKU_JSON_KEY = "termSku";

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonCache
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonCache {
    private final y63 amazonPostedTokensKey$delegate;
    private final DeviceCache deviceCache;

    public AmazonCache(DeviceCache p0) {
        p0.getClass();
        new Object();
        deviceCache = p0;
        new AmazonCache$amazonPostedTokensKey$2(new Object(..));
        a.b(new AmazonCache$amazonPostedTokensKey$2(..));
        amazonPostedTokensKey$delegate = a.b(..);
        return;
    }

    public static final DeviceCache access$getDeviceCache$p(AmazonCache p0) {
        return deviceCache;
    }

    public static void addSuccessfullyPostedToken$default(AmazonCache p0, String p1, Boolean p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.addSuccessfullyPostedToken(p1, 0);
        return;
    }

    public final void addSuccessfullyPostedToken(String p0, Boolean p1) {
        p0.getClass();
        deviceCache.addSuccessfullyPostedToken(p0, p1);
        return;
        throw p0;
    }

    public final void cacheSkusByToken(Map p0) {
        p0.getClass();
        new AmazonCache$cacheSkusByToken$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_101:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22a;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_22a:
        AmazonCache.getReceiptSkus();
        c.j(AmazonCache.getReceiptSkus(..), p0);
        new JSONObject(c.j(..));
        new JSONObject();
        new JSONObject(..).put("receiptsToSkus", new JSONObject(..));
        AmazonCache.getAmazonPostedTokensKey$purchases_defaultsRelease();
        new JSONObject(..).toString();
        JSONObject.toString(..).getClass();
        deviceCache.putString$purchases_defaultsRelease(AmazonCache.getAmazonPostedTokensKey$purchases_defaultsRelease(..), JSONObject.toString(..));
        return;
      L_253:
        throw JSONObject.toString(..);
    }

    public final String getAmazonPostedTokensKey$purchases_defaultsRelease() {
        amazonPostedTokensKey$delegate.getValue();
        return y63.getValue(..);
    }

    public final Map getReceiptSkus() {
        AmazonCache.getAmazonPostedTokensKey$purchases_defaultsRelease();
        deviceCache.getJSONObjectOrNull$purchases_defaultsRelease(AmazonCache.getAmazonPostedTokensKey$purchases_defaultsRelease(..));
        if (if-eqz(DeviceCache.getJSONObjectOrNull$purchases_defaultsRelease(..))) goto L_17;
        JSONObject.getJSONObject("receiptsToSkus");
      L_17:
      L_18:
        if (if-eqz(0)) goto L_22;
        JSONObjectExtensionsKt.toMap$default(0, 0, 1, 0);
        if (if-nez(JSONObjectExtensionsKt.toMap$default(..))) goto L_26;
      L_22:
        c.c();
      L_26:
        return c.c(..);
      L_28:
        throw c.c(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonCacheKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonCacheKt {
    private static final String RECEIPTS_TO_SKUS_KEY = "receiptsToSkus";

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonOfferingParser
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonOfferingParser extends OfferingParser {
    public AmazonOfferingParser() {
        new AmazonOfferingParser(0, 1, 0);
        return;
    }

    public AmazonOfferingParser(Function0 p0) {
        p0.getClass();
        new OfferingParser(p0);
        return;
    }

    public AmazonOfferingParser(Function0 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new AmazonOfferingParser(AmazonOfferingParser$1.INSTANCE);
        return;
    }

    public StoreProduct findMatchingProduct(Map p0, JSONObject p1) {
        p0.getClass();
        p1.getClass();
        p1.getString("platform_product_identifier");
        p0.get(JSONObject.getString(..));
        if (if-eqz(Map.get(..))) goto L_1b;
        CollectionsKt.firstOrNull(Map.get(..));
        return CollectionsKt.firstOrNull(..);
      L_1b:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonPurchasingData
// ============================================================
package com.revenuecat.purchases.amazon;

public abstract class AmazonPurchasingData {
    private AmazonPurchasingData() {
        new Object();
        return;
    }

    public AmazonPurchasingData(DefaultConstructorMarker p0) {
        new AmazonPurchasingData();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonStoreProduct
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonStoreProduct {
    private final SubscriptionOption defaultOption;
    private final String description;
    private final Period freeTrialPeriod;
    private final String iconUrl;
    private final String id;
    private final String name;
    private final JSONObject originalProductJSON;
    private final Period period;
    private final PresentedOfferingContext presentedOfferingContext;
    private final Price price;
    private final SubscriptionOptions subscriptionOptions;
    private final String title;
    private final ProductType type;

    public AmazonStoreProduct(String p0, ProductType p1, String p2, String p3, Period p4, Price p5, SubscriptionOptions p6, SubscriptionOption p7, String p8, Period p9, JSONObject p10, String p11) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        p10.getClass();
        if (if-eqz(p11)) goto L_20;
        new PresentedOfferingContext(p11);
      L_1e:
      L_20:
      L_22:
        new AmazonStoreProduct(p0, p1, p2, p2, p3, p4, p5, p6, p7, p8, p9, p10, new PresentedOfferingContext(..));
        return;
    }

    public AmazonStoreProduct(String p0, ProductType p1, String p2, String p3, Period p4, Price p5, SubscriptionOptions p6, SubscriptionOption p7, String p8, Period p9, JSONObject p10, String p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(p12)) goto L_1f;
      L_8:
      L_1f:
      L_22:
        new AmazonStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public AmazonStoreProduct(String p0, ProductType p1, String p2, String p3, String p4, Period p5, Price p6, SubscriptionOptions p7, SubscriptionOption p8, String p9, Period p10, JSONObject p11) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        p9.getClass();
        p11.getClass();
        new AmazonStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, 0, 4096, 0);
        return;
    }

    public AmazonStoreProduct(String p0, ProductType p1, String p2, String p3, String p4, Period p5, Price p6, SubscriptionOptions p7, SubscriptionOption p8, String p9, Period p10, JSONObject p11, PresentedOfferingContext p12) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        p9.getClass();
        p11.getClass();
        new Object();
        id = p0;
        type = p1;
        name = p2;
        title = p3;
        description = p4;
        period = p5;
        price = p6;
        subscriptionOptions = p7;
        defaultOption = p8;
        iconUrl = p9;
        freeTrialPeriod = p10;
        originalProductJSON = p11;
        presentedOfferingContext = p12;
        return;
    }

    public AmazonStoreProduct(String p0, ProductType p1, String p2, String p3, String p4, Period p5, Price p6, SubscriptionOptions p7, SubscriptionOption p8, String p9, Period p10, JSONObject p11, PresentedOfferingContext p12, int p13, DefaultConstructorMarker p14) {
        if (if-eqz(p13)) goto L_22;
      L_8:
      L_22:
      L_25:
        new AmazonStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public AmazonStoreProduct(String p0, ProductType p1, String p2, String p3, String p4, Period p5, Price p6, SubscriptionOptions p7, SubscriptionOption p8, String p9, Period p10, JSONObject p11, String p12) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        p9.getClass();
        p11.getClass();
        p12.getClass();
        new PresentedOfferingContext(p12);
        new AmazonStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, new PresentedOfferingContext(..));
        return;
    }

    public static void getPresentedOfferingIdentifier$annotations() {
        return;
    }

    public static void getSku$annotations() {
        return;
    }

    public StoreProduct copyWithOfferingId(String p0) {
        p0.getClass();
        AmazonStoreProduct.getPresentedOfferingContext();
        if (if-eqz(AmazonStoreProduct.getPresentedOfferingContext(..))) goto L_15;
        PresentedOfferingContext.copy$default(AmazonStoreProduct.getPresentedOfferingContext(..), p0, 0, 0, 6, 0);
        if (if-nez(PresentedOfferingContext.copy$default(..))) goto L_1b;
      L_15:
      L_16:
        new PresentedOfferingContext(PresentedOfferingContext.copy$default(..));
      L_1b:
        AmazonStoreProduct.copyWithPresentedOfferingContext(new PresentedOfferingContext(..));
        return AmazonStoreProduct.copyWithPresentedOfferingContext(..);
    }

    public StoreProduct copyWithPresentedOfferingContext(PresentedOfferingContext p0) {
        AmazonStoreProduct.getId();
        AmazonStoreProduct.getType();
        AmazonStoreProduct.getName();
        AmazonStoreProduct.getTitle();
        AmazonStoreProduct.getDescription();
        AmazonStoreProduct.getPeriod();
        AmazonStoreProduct.getPrice();
        AmazonStoreProduct.getSubscriptionOptions();
        AmazonStoreProduct.getDefaultOption();
        new AmazonStoreProduct(AmazonStoreProduct.getId(..), AmazonStoreProduct.getType(..), AmazonStoreProduct.getName(..), AmazonStoreProduct.getTitle(..), AmazonStoreProduct.getDescription(..), AmazonStoreProduct.getPeriod(..), AmazonStoreProduct.getPrice(..), AmazonStoreProduct.getSubscriptionOptions(..), AmazonStoreProduct.getDefaultOption(..), iconUrl, freeTrialPeriod, originalProductJSON, p0);
        return new AmazonStoreProduct(..);
    }

    public boolean equals(Object p0) {
        if (if-eqz(v0)) goto L_18;
        new ComparableData(this);
        new ComparableData(p0);
        new ComparableData(..).equals(new ComparableData(..));
        if (if-eqz(ComparableData.equals(..))) goto L_18;
        return 1;
      L_18:
        return 0;
    }

    public SubscriptionOption getDefaultOption() {
        return defaultOption;
    }

    public String getDescription() {
        return description;
    }

    public final Period getFreeTrialPeriod() {
        return freeTrialPeriod;
    }

    public final String getIconUrl() {
        return iconUrl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public final JSONObject getOriginalProductJSON() {
        return originalProductJSON;
    }

    public Period getPeriod() {
        return period;
    }

    public PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public String getPresentedOfferingIdentifier() {
        AmazonStoreProduct.getPresentedOfferingContext();
        if (if-eqz(AmazonStoreProduct.getPresentedOfferingContext(..))) goto L_b;
        PresentedOfferingContext.getOfferingIdentifier();
        return PresentedOfferingContext.getOfferingIdentifier(..);
      L_b:
        return 0;
    }

    public Price getPrice() {
        return price;
    }

    public AmazonPurchasingData getPurchasingData() {
        new AmazonPurchasingData$Product(this);
        return new AmazonPurchasingData$Product(..);
    }

    public PurchasingData getPurchasingData() {
        AmazonStoreProduct.getPurchasingData();
        return AmazonStoreProduct.getPurchasingData(..);
    }

    public String getSku() {
        AmazonStoreProduct.getId();
        return AmazonStoreProduct.getId(..);
    }

    public SubscriptionOptions getSubscriptionOptions() {
        return subscriptionOptions;
    }

    public String getTitle() {
        return title;
    }

    public ProductType getType() {
        return type;
    }

    public int hashCode() {
        new ComparableData(this);
        new ComparableData(..).hashCode();
        return ComparableData.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AmazonStoreProduct(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", period=");
        new StringBuilder(..).append(period);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", subscriptionOptions=");
        new StringBuilder(..).append(subscriptionOptions);
        new StringBuilder(..).append(", defaultOption=");
        new StringBuilder(..).append(defaultOption);
        new StringBuilder(..).append(", iconUrl=");
        new StringBuilder(..).append(iconUrl);
        new StringBuilder(..).append(", freeTrialPeriod=");
        new StringBuilder(..).append(freeTrialPeriod);
        new StringBuilder(..).append(", originalProductJSON=");
        new StringBuilder(..).append(originalProductJSON);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonStoreProductKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonStoreProductKt {
    public static final AmazonStoreProduct getAmazonProduct(StoreProduct p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_a;
        return p0;
      L_a:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonStrings
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonStrings {
    public static final String CACHING_RECEIPT_TERM_SKUS = "Caching term skus for receipts: \n %s";
    public static final String ERROR_FAILED_PURCHASES_UPDATES = "Failed to get purchase updates.";
    public static final String ERROR_FAILED_USER_DATA = "Failed to get user data. Make sure sandbox mode is enabled if using App Tester. https://rev.cat/enter-amazon-sandbox";
    public static final String ERROR_FETCHING_PURCHASE_HISTORY_ALL_RECEIPTS_INVALID = "Error fetching purchase history. All receipts are invalid.";
    public static final String ERROR_FETCHING_RECEIPTS = "Couldn't fetch information for the following receipts: \n %s";
    public static final String ERROR_FETCHING_RECEIPT_INFO = "There was an error fetching receipt information: %s";
    public static final String ERROR_FINDING_RECEIPT_SKU = "Couldn't find sku for token %s";
    public static final String ERROR_PURCHASES_UPDATES_STORE_PROBLEM = "Failed to get purchase updates. There was an Amazon store problem.";
    public static final String ERROR_PURCHASE_ALREADY_OWNED = "Failed to make purchase. User already owns SKU.";
    public static final String ERROR_PURCHASE_FAILED = "Failed to make purchase. This error normally means that the purchase was cancelled";
    public static final String ERROR_PURCHASE_INVALID_PROXY_ACTIVITY_ARGUMENTS = "Failed to make purchase. Arguments are invalid. \n Intent: %s";
    public static final String ERROR_PURCHASE_INVALID_SKU = "Failed to make purchase. SKU is invalid";
    public static final String ERROR_PURCHASE_NOT_SUPPORTED = "Failed to make purchase. Call is not supported";
    public static final String ERROR_PURCHASE_UNKNOWN = "Failed to make purchase. There was an Amazon store problem.";
    public static final String ERROR_TIMEOUT_GETTING_PRODUCT_DATA = "Timeout error trying to get Amazon product data for SKUs: %s. Please check that the SKUs are correct.";
    public static final String ERROR_TIMEOUT_GETTING_USER_DATA = "Timeout error trying to get Amazon user data.";
    public static final String ERROR_UNSUPPORTED_PURCHASES_UPDATES = "Failed to get purchase updates. Call is not supported.";
    public static final String ERROR_UNSUPPORTED_USER_DATA = "Failed to get user data. Call is not supported.";
    public static final String ERROR_USER_DATA_LWA_CONSENT_STATUS_NULL_STORE_PROBLEM = "Failed to get LWA Consent Status from user data. It was null.";
    public static final String ERROR_USER_DATA_MARKETPLACE_NULL_STORE_PROBLEM = "Failed to get marketplace from user data. It was null.";
    public static final String ERROR_USER_DATA_STORE_PROBLEM = "Failed to get user data. There was an Amazon store problem.";
    public static final AmazonStrings INSTANCE = null;
    public static final String PRODUCTS_REQUEST_FINISHED = "Products request finished with result %s";
    public static final String PRODUCTS_REQUEST_UNAVAILABLE = "Unavailable products: %s";
    public static final String PRODUCT_CHANGES_NOT_SUPPORTED = "Amazon doesn't support product changes";
    public static final String PRODUCT_PRICE_MISSING = "Product %s is missing a price. This is common if you're trying to load a product SKU instead of a subscription term SKU. Make sure you configure the subscription term SKUs in the RevenueCat dashboard.";
    public static final String PURCHASE_REQUEST_FINISHED = "Purchase request finished: \n %s";
    public static final String RECEIPT_DATA_RECEIVED = "Received receipt data: \n %s";
    public static final String REQUESTING_PRODUCTS = "Requesting Amazon products with identifiers: %s";
    public static final String RETRIEVED_PRODUCT_DATA = "Retrieved productData: %s";
    public static final String RETRIEVED_PRODUCT_DATA_EMPTY = "Product data is empty";
    public static final String USER_DATA_REQUEST_FINISHED = "User data request finished with result %s";
    public static final String USER_DATA_REQUEST_FROM_CACHE = "Getting User data from cache";
    public static final String WARNING_AMAZON_NOT_FINISHING_TRANSACTIONS = "Attempting to interact with the Amazon App Store while RevenueCat is configured not to complete purchases won't do anything. (See AmazonConfiguration.Builder.purchasesAreCompletedBy().) Please use syncAmazonPurchase to send purchases to RevenueCat instead.";

    static <clinit>() {
        new AmazonStrings();
        INSTANCE = new AmazonStrings(..);
        return;
    }

    private AmazonStrings() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.ComparableData
// ============================================================
package com.revenuecat.purchases.amazon;

final class ComparableData {
    private final SubscriptionOption defaultOption;
    private final String description;
    private final Period freeTrialPeriod;
    private final String iconUrl;
    private final String id;
    private final Period period;
    private final PresentedOfferingContext presentedOfferingContext;
    private final Price price;
    private final SubscriptionOptions subscriptionOptions;
    private final String title;
    private final ProductType type;

    public ComparableData(AmazonStoreProduct p0) {
        p0.getClass();
        p0.getId();
        p0.getType();
        p0.getTitle();
        p0.getDescription();
        p0.getPeriod();
        p0.getPrice();
        p0.getSubscriptionOptions();
        p0.getDefaultOption();
        p0.getIconUrl();
        p0.getFreeTrialPeriod();
        p0.getPresentedOfferingContext();
        new ComparableData(AmazonStoreProduct.getId(..), AmazonStoreProduct.getType(..), AmazonStoreProduct.getTitle(..), AmazonStoreProduct.getDescription(..), AmazonStoreProduct.getPeriod(..), AmazonStoreProduct.getPrice(..), AmazonStoreProduct.getSubscriptionOptions(..), AmazonStoreProduct.getDefaultOption(..), AmazonStoreProduct.getIconUrl(..), AmazonStoreProduct.getFreeTrialPeriod(..), AmazonStoreProduct.getPresentedOfferingContext(..));
        return;
    }

    public ComparableData(String p0, ProductType p1, String p2, String p3, Period p4, Price p5, SubscriptionOptions p6, SubscriptionOption p7, String p8, Period p9, PresentedOfferingContext p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        new Object();
        id = p0;
        type = p1;
        title = p2;
        description = p3;
        period = p4;
        price = p5;
        subscriptionOptions = p6;
        defaultOption = p7;
        iconUrl = p8;
        freeTrialPeriod = p9;
        presentedOfferingContext = p10;
        return;
    }

    public static ComparableData copy$default(ComparableData p0, String p1, ProductType p2, String p3, String p4, Period p5, Price p6, SubscriptionOptions p7, SubscriptionOption p8, String p9, Period p10, PresentedOfferingContext p11, int p12, Object p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_c;
      L_c:
        if (if-eqz(p13)) goto L_12;
      L_12:
        if (if-eqz(p13)) goto L_18;
      L_18:
        if (if-eqz(p13)) goto L_1e;
      L_1e:
        if (if-eqz(p13)) goto L_24;
      L_24:
        if (if-eqz(p13)) goto L_2a;
      L_2a:
        if (if-eqz(p13)) goto L_30;
      L_30:
        if (if-eqz(p13)) goto L_36;
      L_36:
        if (if-eqz(p13)) goto L_3c;
      L_3c:
        if (if-eqz(p12)) goto L_42;
      L_42:
        p0.copy(id, type, title, description, period, price, subscriptionOptions, defaultOption, iconUrl, freeTrialPeriod, presentedOfferingContext);
        return ComparableData.copy(..);
    }

    public final String component1() {
        return id;
    }

    public final Period component10() {
        return freeTrialPeriod;
    }

    public final PresentedOfferingContext component11() {
        return presentedOfferingContext;
    }

    public final ProductType component2() {
        return type;
    }

    public final String component3() {
        return title;
    }

    public final String component4() {
        return description;
    }

    public final Period component5() {
        return period;
    }

    public final Price component6() {
        return price;
    }

    public final SubscriptionOptions component7() {
        return subscriptionOptions;
    }

    public final SubscriptionOption component8() {
        return defaultOption;
    }

    public final String component9() {
        return iconUrl;
    }

    public final ComparableData copy(String p0, ProductType p1, String p2, String p3, Period p4, Price p5, SubscriptionOptions p6, SubscriptionOption p7, String p8, Period p9, PresentedOfferingContext p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p8.getClass();
        new ComparableData(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return new ComparableData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(id, id);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(type, type)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(period, period);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(subscriptionOptions, subscriptionOptions);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(defaultOption, defaultOption);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(iconUrl, iconUrl);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(freeTrialPeriod, freeTrialPeriod);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        return 1;
    }

    public final SubscriptionOption getDefaultOption() {
        return defaultOption;
    }

    public final String getDescription() {
        return description;
    }

    public final Period getFreeTrialPeriod() {
        return freeTrialPeriod;
    }

    public final String getIconUrl() {
        return iconUrl;
    }

    public final String getId() {
        return id;
    }

    public final Period getPeriod() {
        return period;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final Price getPrice() {
        return price;
    }

    public final SubscriptionOptions getSubscriptionOptions() {
        return subscriptionOptions;
    }

    public final String getTitle() {
        return title;
    }

    public final ProductType getType() {
        return type;
    }

    public int hashCode() {
        id.hashCode();
        type.hashCode();
        xp5.f(Object.hashCode(..), title, 31);
        xp5.f(xp5.f(..), description, 31);
        if (if-nez(period)) goto L_24;
      L_24:
        0.hashCode();
      L_28:
        price.hashCode();
        if (if-nez(subscriptionOptions)) goto L_38;
      L_38:
        0.hashCode();
      L_3c:
        if (if-nez(defaultOption)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        xp5.f(Price.hashCode(..), iconUrl, 31);
        if (if-nez(freeTrialPeriod)) goto L_56;
      L_56:
        0.hashCode();
      L_5a:
        if (if-nez(presentedOfferingContext)) goto L_61;
      L_61:
        presentedOfferingContext.hashCode();
      L_65:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("ComparableData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", period=");
        new StringBuilder(..).append(period);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", subscriptionOptions=");
        new StringBuilder(..).append(subscriptionOptions);
        new StringBuilder(..).append(", defaultOption=");
        new StringBuilder(..).append(defaultOption);
        new StringBuilder(..).append(", iconUrl=");
        new StringBuilder(..).append(iconUrl);
        new StringBuilder(..).append(", freeTrialPeriod=");
        new StringBuilder(..).append(freeTrialPeriod);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.DefaultPurchasingServiceProvider
// ============================================================
package com.revenuecat.purchases.amazon;

public final class DefaultPurchasingServiceProvider {
    public static final Parcelable$Creator CREATOR;

    static <clinit>() {
        new DefaultPurchasingServiceProvider$Creator();
        CREATOR = new DefaultPurchasingServiceProvider$Creator(..);
        return;
    }

    public DefaultPurchasingServiceProvider() {
        new Object();
        return;
    }

    public int describeContents() {
        return 0;
    }

    public RequestId getProductData(Set p0) {
        p0.getClass();
        PurchasingService.getProductData(p0);
        PurchasingService.getProductData(..).getClass();
        return PurchasingService.getProductData(..);
    }

    public RequestId getPurchaseUpdates(boolean p0) {
        PurchasingService.getPurchaseUpdates(p0);
        Object.getClass();
        return PurchasingService.getPurchaseUpdates(..);
    }

    public RequestId getUserData() {
        UserDataRequest.newBuilder();
        UserDataRequest.newBuilder(..).setFetchLWAConsentStatus(1);
        UserDataRequest$Builder.build();
        PurchasingService.getUserData(UserDataRequest$Builder.build(..));
        PurchasingService.getUserData(..).getClass();
        return PurchasingService.getUserData(..);
    }

    public void notifyFulfillment(String p0, FulfillmentResult p1) {
        p0.getClass();
        p1.getClass();
        PurchasingService.notifyFulfillment(p0, p1);
        return;
    }

    public RequestId purchase(String p0) {
        p0.getClass();
        PurchasingService.purchase(p0);
        PurchasingService.purchase(..).getClass();
        return PurchasingService.purchase(..);
    }

    public void registerListener(Context p0, PurchasingListener p1) {
        p0.getClass();
        p1.getClass();
        PurchasingService.registerListener(p0, p1);
        return;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.ErrorsKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class ErrorsKt {
    public static final PurchasesError errorGettingReceiptInfo(PurchasesError p0) {
        p0.getClass();
        new StringBuilder("Couldn't get Amazon receipt data from RevenueCat backend. Error: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.InvalidReceiptError, StringBuilder.toString(..));
        return new PurchasesError(..);
    }

    public static final PurchasesError missingTermSkuError(JSONObject p0) {
        p0.getClass();
        new StringBuilder("Amazon receipt data response is missing termSku. Response:\n");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.UnexpectedBackendResponseError, StringBuilder.toString(..));
        return new PurchasesError(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.ISO3166Alpha2ToISO42170Converter
// ============================================================
package com.revenuecat.purchases.amazon;

public final class ISO3166Alpha2ToISO42170Converter {
    public static final ISO3166Alpha2ToISO42170Converter INSTANCE;
    private static final Map conversions;

    static <clinit>() {
        new ISO3166Alpha2ToISO42170Converter();
        INSTANCE = new ISO3166Alpha2ToISO42170Converter(..);
        new Pair("AF", "AFN");
        new Pair("AL", "ALL");
        new Pair("DZ", "DZD");
        new Pair("AS", "USD");
        new Pair("AD", "EUR");
        new Pair("AO", "AOA");
        new Pair("AI", "XCD");
        new Pair("AG", "XCD");
        new Pair("AR", "ARS");
        new Pair("AM", "AMD");
        new Pair("AW", "AWG");
        new Pair("AU", "AUD");
        new Pair("AT", "EUR");
        new Pair("AZ", "AZN");
        new Pair("BS", "BSD");
        new Pair("BH", "BHD");
        new Pair("BD", "BDT");
        new Pair("BB", "BBD");
        new Pair("BY", "BYR");
        new Pair("BE", "EUR");
        new Pair("BZ", "BZD");
        new Pair("BJ", "XOF");
        new Pair("BM", "BMD");
        new Pair("BT", "INR");
        new Pair("BO", "BOB");
        new Pair("BQ", "USD");
        new Pair("BA", "BAM");
        new Pair("BW", "BWP");
        new Pair("BV", "NOK");
        new Pair("BR", "BRL");
        new Pair("IO", "USD");
        new Pair("BN", "BND");
        new Pair("BG", "BGN");
        new Pair("BF", "XOF");
        new Pair("BI", "BIF");
        new Pair("KH", "KHR");
        new Pair("CM", "XAF");
        new Pair("CA", "CAD");
        new Pair("CV", "CVE");
        new Pair("KY", "KYD");
        new Pair("CF", "XAF");
        new Pair("TD", "XAF");
        new Pair("CL", "CLP");
        new Pair("CN", "CNY");
        new Pair("CX", "AUD");
        new Pair("CC", "AUD");
        new Pair("CO", "COP");
        new Pair("KM", "KMF");
        new Pair("CG", "XAF");
        new Pair("CK", "NZD");
        new Pair("CR", "CRC");
        new Pair("HR", "HRK");
        new Pair("CU", "CUP");
        new Pair("CW", "ANG");
        new Pair("CY", "EUR");
        new Pair("CZ", "CZK");
        new Pair("CI", "XOF");
        new Pair("DK", "DKK");
        new Pair("DJ", "DJF");
        new Pair("DM", "XCD");
        new Pair("DO", "DOP");
        new Pair("EC", "USD");
        new Pair("EG", "EGP");
        new Pair("SV", "USD");
        new Pair("GQ", "XAF");
        new Pair("ER", "ERN");
        new Pair("EE", "EUR");
        new Pair("ET", "ETB");
        new Pair("FK", "FKP");
        new Pair("FO", "DKK");
        new Pair("FJ", "FJD");
        new Pair("FI", "EUR");
        new Pair("FR", "EUR");
        new Pair("GF", "EUR");
        new Pair("PF", "XPF");
        new Pair("TF", "EUR");
        new Pair("GA", "XAF");
        new Pair("GM", "GMD");
        new Pair("GE", "GEL");
        new Pair("DE", "EUR");
        new Pair("GH", "GHS");
        new Pair("GI", "GIP");
        new Pair("GR", "EUR");
        new Pair("GL", "DKK");
        new Pair("GD", "XCD");
        new Pair("GP", "EUR");
        new Pair("GU", "USD");
        new Pair("GT", "GTQ");
        new Pair("GG", "GBP");
        new Pair("GN", "GNF");
        new Pair("GW", "XOF");
        new Pair("GY", "GYD");
        new Pair("HT", "USD");
        new Pair("HM", "AUD");
        new Pair("VA", "EUR");
        new Pair("HN", "HNL");
        new Pair("HK", "HKD");
        new Pair("HU", "HUF");
        new Pair("IS", "ISK");
        new Pair("IN", "INR");
        new Pair("ID", "IDR");
        new Pair("IR", "IRR");
        new Pair("IQ", "IQD");
        new Pair("IE", "EUR");
        new Pair("IM", "GBP");
        new Pair("IL", "ILS");
        new Pair("IT", "EUR");
        new Pair("JM", "JMD");
        new Pair("JP", "JPY");
        new Pair("JE", "GBP");
        new Pair("JO", "JOD");
        new Pair("KZ", "KZT");
        new Pair("KE", "KES");
        new Pair("KI", "AUD");
        new Pair("KP", "KPW");
        new Pair("KR", "KRW");
        new Pair("KW", "KWD");
        new Pair("KG", "KGS");
        new Pair("LA", "LAK");
        new Pair("LV", "EUR");
        new Pair("LB", "LBP");
        new Pair("LS", "ZAR");
        new Pair("LR", "LRD");
        new Pair("LY", "LYD");
        new Pair("LI", "CHF");
        new Pair("LT", "EUR");
        new Pair("LU", "EUR");
        new Pair("MO", "MOP");
        new Pair("MK", "MKD");
        new Pair("MG", "MGA");
        new Pair("MW", "MWK");
        new Pair("MY", "MYR");
        new Pair("MV", "MVR");
        new Pair("ML", "XOF");
        new Pair("MT", "EUR");
        new Pair("MH", "USD");
        new Pair("MQ", "EUR");
        new Pair("MR", "MRO");
        new Pair("MU", "MUR");
        new Pair("YT", "EUR");
        new Pair("MX", "MXN");
        new Pair("FM", "USD");
        new Pair("MD", "MDL");
        new Pair("MC", "EUR");
        new Pair("MN", "MNT");
        new Pair("ME", "EUR");
        new Pair("MS", "XCD");
        new Pair("MA", "MAD");
        new Pair("MZ", "MZN");
        new Pair("MM", "MMK");
        new Pair("NA", "ZAR");
        new Pair("NR", "AUD");
        new Pair("NP", "NPR");
        new Pair("NL", "EUR");
        new Pair("NC", "XPF");
        new Pair("NZ", "NZD");
        new Pair("NI", "NIO");
        new Pair("NE", "XOF");
        new Pair("NG", "NGN");
        new Pair("NU", "NZD");
        new Pair("NF", "AUD");
        new Pair("MP", "USD");
        new Pair("NO", "NOK");
        new Pair("OM", "OMR");
        new Pair("PK", "PKR");
        new Pair("PW", "USD");
        new Pair("PA", "USD");
        new Pair("PG", "PGK");
        new Pair("PY", "PYG");
        new Pair("PE", "PEN");
        new Pair("PH", "PHP");
        new Pair("PN", "NZD");
        new Pair("PL", "PLN");
        new Pair("PT", "EUR");
        new Pair("PR", "USD");
        new Pair("QA", "QAR");
        new Pair("RO", "RON");
        new Pair("RU", "RUB");
        new Pair("RW", "RWF");
        new Pair("RE", "EUR");
        new Pair("BL", "EUR");
        new Pair("SH", "SHP");
        new Pair("KN", "XCD");
        new Pair("LC", "XCD");
        new Pair("MF", "EUR");
        new Pair("PM", "EUR");
        new Pair("VC", "XCD");
        new Pair("WS", "WST");
        new Pair("SM", "EUR");
        new Pair("ST", "STD");
        new Pair("SA", "SAR");
        new Pair("SN", "XOF");
        new Pair("RS", "RSD");
        new Pair("SC", "SCR");
        new Pair("SL", "SLL");
        new Pair("SG", "SGD");
        new Pair("SX", "ANG");
        new Pair("SK", "EUR");
        new Pair("SI", "EUR");
        new Pair("SB", "SBD");
        new Pair("SO", "SOS");
        new Pair("ZA", "ZAR");
        new Pair("SS", "SSP");
        new Pair("ES", "EUR");
        new Pair("LK", "LKR");
        new Pair("SD", "SDG");
        new Pair("SR", "SRD");
        new Pair("SJ", "NOK");
        new Pair("SZ", "SZL");
        new Pair("SE", "SEK");
        new Pair("CH", "CHF");
        new Pair("SY", "SYP");
        new Pair("TW", "TWD");
        new Pair("TJ", "TJS");
        new Pair("TZ", "TZS");
        new Pair("TH", "THB");
        new Pair("TL", "USD");
        new Pair("TG", "XOF");
        new Pair("TK", "NZD");
        new Pair("TO", "TOP");
        new Pair("TT", "TTD");
        new Pair("TN", "TND");
        new Pair("TR", "TRY");
        new Pair("TM", "TMT");
        new Pair("TC", "USD");
        new Pair("TV", "AUD");
        new Pair("UG", "UGX");
        new Pair("UA", "UAH");
        new Pair("AE", "AED");
        new Pair("GB", "GBP");
        new Pair("US", "USD");
        new Pair("UM", "USD");
        new Pair("UY", "UYU");
        new Pair("UZ", "UZS");
        new Pair("VU", "VUV");
        new Pair("VE", "VEF");
        new Pair("VN", "VND");
        new Pair("VG", "USD");
        new Pair("VI", "USD");
        new Pair("WF", "XPF");
        new Pair("EH", "MAD");
        new Pair("YE", "YER");
        new Pair("ZM", "ZMW");
        new Pair("ZW", "ZWL");
        new Pair("AX", "EUR");
        c.f(245);
        conversions = c.f(..);
        return;
    }

    private ISO3166Alpha2ToISO42170Converter() {
        new Object();
        return;
    }

    public final String convertOrEmpty(String p0) {
        p0.getClass();
        Map.get(p0);
        if (if-nez(Map.get(..))) goto L_f;
      L_f:
        return "";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.ProductTypeConversionsKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class ProductTypeConversionsKt {
    public static final ProductType toRevenueCatProductType(ProductType p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(ProductType.ordinal(..), 1)) goto L_1f;
        if (if-eq(ProductType.ordinal(..), 2)) goto L_1c;
        if (if-ne(ProductType.ordinal(..), 3)) goto L_17;
        return ProductType.SUBS;
      L_17:
        ra0.d();
        return 0;
      L_1c:
        return ProductType.INAPP;
      L_1f:
        return ProductType.INAPP;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.PurchasingServiceProvider
// ============================================================
package com.revenuecat.purchases.amazon;

public abstract class PurchasingServiceProvider {
    public abstract RequestId getProductData(Set p0) {
        // native or abstract
    }

    public abstract RequestId getPurchaseUpdates(boolean p0) {
        // native or abstract
    }

    public abstract RequestId getUserData() {
        // native or abstract
    }

    public abstract void notifyFulfillment(String p0, FulfillmentResult p1) {
        // native or abstract
    }

    public abstract RequestId purchase(String p0) {
        // native or abstract
    }

    public abstract void registerListener(Context p0, PurchasingListener p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.StoreProductConversionsKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class StoreProductConversionsKt {
    private static final Pattern pattern;

    static <clinit>() {
        Pattern.compile("(\\d+[[\\.,\\s]\\d+]*)");
        Pattern.compile(..).getClass();
        pattern = Pattern.compile(..);
        return;
    }

    public static final Period createPeriod(String p0) {
        p0.getClass();
        p0.hashCode();
        p0.equals("Annual");
        if (if-nez(String.equals(..))) goto L_66;
        p0.equals("Quarterly");
        if (if-nez(String.equals(..))) goto L_23;
      L_23:
        new Period(3, Period$Unit.MONTH, "P3M");
        return new Period(..);
        new Period(..).equals("SemiAnnual");
        if (if-nez(String.equals(..))) goto L_53;
        new Period(..).equals("BiWeekly");
        if (if-nez(String.equals(..))) goto L_40;
      L_40:
        new Period(3, Period$Unit.WEEK, "P2W");
        return new Period(..);
        new Period(..).equals("SemiAnnually");
        if (if-nez(String.equals(..))) goto L_53;
      L_53:
        new Period("P2W", Period$Unit.MONTH, "P6M");
        return new Period(..);
        new Period(..).equals("Annually");
        if (if-nez(String.equals(..))) goto L_66;
      L_66:
        new Period(1, Period$Unit.YEAR, "P1Y");
        return new Period(..);
        new Period(..).equals("Monthly");
        if (if-nez(String.equals(..))) goto L_79;
      L_79:
        new Period(1, Period$Unit.MONTH, "P1M");
        return new Period(..);
        new Period(..).equals("Weekly");
        if (if-nez(String.equals(..))) goto L_8c;
      L_8c:
        new Period(1, Period$Unit.WEEK, "P1W");
        return new Period(..);
        new Period(..).equals("BiMonthly");
        if (if-nez(String.equals(..))) goto L_f9;
      L_9e:
        StringsKt.V(new Period(..), v0, 0, "P1W");
        StringsKt.V(..).size();
        if (if-ne(List.size(..), "P6M")) goto L_b1;
      L_b1:
      L_b2:
        if (if-eqz(0)) goto L_f8;
        CollectionsKt.firstOrNull(0);
        if (if-eqz(CollectionsKt.firstOrNull(..))) goto L_f8;
        StringsKt.toIntOrNull(CollectionsKt.firstOrNull(..));
        if (if-eqz(StringsKt.toIntOrNull(..))) goto L_f8;
        StringsKt.toIntOrNull(..).intValue();
        0.get(1);
        pw5.B(List.get(..));
        String.valueOf(pw5.B(..));
        String.valueOf(..).getClass();
        String.valueOf(..).toUpperCase(Locale.ROOT);
        String.toUpperCase(..).getClass();
        new StringBuilder("P");
        new StringBuilder(..).append(Number.intValue(..));
        new StringBuilder(..).append(String.toUpperCase(..));
        new StringBuilder(..).toString();
        Period.Factory.create(StringBuilder.toString(..));
        return Period$Factory.create(..);
      L_f8:
        return new StringBuilder(..);
      L_f9:
        new Period("P", Period$Unit.MONTH, "P2M");
        return new Period(..);
    }

    public static final Price createPrice(String p0, String p1) {
        p0.getClass();
        p1.getClass();
        StoreProductConversionsKt.parsePriceUsingRegex(p0);
        if (if-nez(StoreProductConversionsKt.parsePriceUsingRegex(..))) goto L_e;
      L_e:
        BigDecimal.ZERO.getClass();
        new BigDecimal(Color(0x412E8480), v3);
        BigDecimal.ZERO.multiply(new BigDecimal(..));
        BigDecimal.multiply(..).getClass();
        BigDecimal.multiply(..).longValue();
        ISO3166Alpha2ToISO42170Converter.convertOrEmpty(p1);
        new Price(p0, BigDecimal.longValue(..), new BigDecimal(..), ISO3166Alpha2ToISO42170Converter.convertOrEmpty(..));
        return new Price(..);
    }

    public static final BigDecimal parsePriceUsingRegex(String p0) {
        p0.getClass();
        StoreProductConversionsKt.pattern.matcher(p0);
        Pattern.matcher(..).find();
        if (if-eqz(Matcher.find(..))) goto L_12;
      L_12:
      L_13:
        if (if-eqz(0)) goto L_98;
        Pattern.matcher(..).group();
        Matcher.group(..).getClass();
        d.r(Matcher.group(..), " ", "");
        d.r(d.r(..), " ", "");
        d.r(d.r(..), " ", "");
        StringsKt.h0(d.r(..));
        StringsKt.h0(..).toString();
        StringsKt.V(Object.toString(..), v3, 0, 6);
        StringsKt.V(..).size();
        if (if-eq(List.size(..), 1)) goto L_8a;
        CollectionsKt.U(StringsKt.V(..));
        CollectionsKt.U(..).length();
        if (if-ne(String.length(..), 3)) goto L_61;
        d.r(Object.toString(..), ".", "");
        d.r(d.r(..), ",", "");
      L_61:
        CollectionsKt.J(1, StringsKt.V(..));
        CollectionsKt.S(CollectionsKt.J(..), "", 0, 0, 0, 62);
        new StringBuilder();
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(46);
        CollectionsKt.U(StringsKt.V(..));
        new StringBuilder(..).append(CollectionsKt.U(..));
        new StringBuilder(..).toString();
      L_8a:
        StringsKt.h0(StringBuilder.toString(..));
        StringsKt.h0(..).toString();
        new BigDecimal(Object.toString(..));
        return new BigDecimal(..);
      L_98:
        return "";
    }

    public static final StoreProduct toStoreProduct(Product p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getPrice();
        if (if-nez(Product.getPrice(..))) goto L_1d2;
        new StoreProductConversionsKt$toStoreProduct$$inlined$log$1(LogIntent.AMAZON_ERROR, p0);
        LogIntent.AMAZON_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d8:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d1;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d1:
        return 0;
      L_1d2:
        p0.getPrice();
        Product.getPrice(..).getClass();
        StoreProductConversionsKt.createPrice(Product.getPrice(..), p1);
        p0.getSku();
        Product.getSku(..).getClass();
        p0.getProductType();
        Product.getProductType(..).getClass();
        ProductTypeConversionsKt.toRevenueCatProductType(Product.getProductType(..));
        p0.getTitle();
        Product.getTitle(..).getClass();
        p0.getTitle();
        Product.getTitle(..).getClass();
        p0.getDescription();
        Product.getDescription(..).getClass();
        p0.getSubscriptionPeriod();
        if (if-eqz(Product.getSubscriptionPeriod(..))) goto L_216;
        StoreProductConversionsKt.createPeriod(Product.getSubscriptionPeriod(..));
      L_216:
      L_217:
        p0.getSmallIconUrl();
        Product.getSmallIconUrl(..).getClass();
        p0.getFreeTrialPeriod();
        if (if-eqz(Product.getFreeTrialPeriod(..))) goto L_228;
        StoreProductConversionsKt.createPeriod(Product.getFreeTrialPeriod(..));
      L_228:
        p0.toJSON();
        Product.toJSON(..).getClass();
        new AmazonStoreProduct(Product.getSku(..), ProductTypeConversionsKt.toRevenueCatProductType(..), Product.getTitle(..), Product.getTitle(..), Product.getDescription(..), 0, StoreProductConversionsKt.createPrice(..), 0, 0, Product.getSmallIconUrl(..), StoreProductConversionsKt.createPeriod(..), Product.toJSON(..), 0);
        return new AmazonStoreProduct(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.StoreTransactionConversionsKt
// ============================================================
package com.revenuecat.purchases.amazon;

public final class StoreTransactionConversionsKt {
    public static final StoreTransaction toStoreTransaction(Receipt p0, String p1, PresentedOfferingContext p2, PurchaseState p3, UserData p4) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p0.getProductType();
        Receipt.getProductType(..).getClass();
        ProductTypeConversionsKt.toRevenueCatProductType(Receipt.getProductType(..));
        a.c(p1);
        p0.getPurchaseDate();
        Receipt.getPurchaseDate(..).getTime();
        p0.getReceiptId();
        Receipt.getReceiptId(..).getClass();
        if (if-ne(ProductTypeConversionsKt.toRevenueCatProductType(..), ProductType.SUBS)) goto L_38;
        p0.isCanceled();
        if (if-nez(Receipt.isCanceled(..))) goto L_38;
      L_38:
        Boolean.valueOf(1);
        p0.toJSON();
        Receipt.toJSON(..).getClass();
        p4.getUserId();
        p4.getMarketplace();
        new StoreTransaction(0, a.c(..), ProductTypeConversionsKt.toRevenueCatProductType(..), Date.getTime(..), v6, Receipt.getReceiptId(..), p3, Boolean.valueOf(..), 0, Receipt.toJSON(..), p2, UserData.getUserId(..), PurchaseType.AMAZON_PURCHASE, UserData.getMarketplace(..), 0);
        return new StoreTransaction(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBackend$getAmazonReceiptData$call$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBackend$getAmazonReceiptData$call$1 extends Lambda {
    final List $cacheKey;
    final String $receiptId;
    final String $storeUserID;
    final AmazonBackend this$0;

    public AmazonBackend$getAmazonReceiptData$call$1(AmazonBackend p0, String p1, String p2, List p3) {
        this$0 = p0;
        $storeUserID = p1;
        $receiptId = p2;
        $cacheKey = p3;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBackend$getAmazonReceiptData$call$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        AmazonBackend.access$getBackendHelper$p(this$0);
        new Endpoint$GetAmazonReceipt($storeUserID, $receiptId);
        new AmazonBackend$getAmazonReceiptData$call$1$1(this$0, $cacheKey);
        new AmazonBackend$getAmazonReceiptData$call$1$2(this$0, $cacheKey);
        BackendHelper.performRequest(new Endpoint$GetAmazonReceipt(..), 0, 0, Delay.NONE, new AmazonBackend$getAmazonReceiptData$call$1$1(..), new AmazonBackend$getAmazonReceiptData$call$1$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBackend$getAmazonReceiptData$call$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBackend$getAmazonReceiptData$call$1$1 extends Lambda {
    final List $cacheKey;
    final AmazonBackend this$0;

    public AmazonBackend$getAmazonReceiptData$call$1$1(AmazonBackend p0, List p1) {
        this$0 = p0;
        $cacheKey = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBackend$getAmazonReceiptData$call$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        this$0.getPostAmazonReceiptCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_2d;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2d:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBackend$getAmazonReceiptData$call$1$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBackend$getAmazonReceiptData$call$1$2 extends Lambda {
    final List $cacheKey;
    final AmazonBackend this$0;

    public AmazonBackend$getAmazonReceiptData$call$1$2(AmazonBackend p0, List p1) {
        this$0 = p0;
        $cacheKey = p1;
        new Lambda(3);
        return;
    }

    public Object invoke(Object p0, Object p1, Object p2) {
        p1.intValue();
        AmazonBackend$getAmazonReceiptData$call$1$2.invoke(p0, Number.intValue(..), p2);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, int p1, JSONObject p2) {
        p2.getClass();
        this$0.getPostAmazonReceiptCallbacks();
        Map.remove($cacheKey);
        if (if-eqz(Map.remove(..))) goto L_37;
        Map.remove(..).iterator();
      L_19:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Iterable.iterator(..).next();
        if (if-eqz(p0)) goto L_33;
        e.invoke(p0);
      L_33:
        d.invoke(p2);
      L_37:
        return;
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$consumeAndSave$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$consumeAndSave$1 extends Lambda {
    final StoreTransaction $purchase;
    final AmazonBilling this$0;

    public AmazonBilling$consumeAndSave$1(AmazonBilling p0, StoreTransaction p1) {
        this$0 = p0;
        $purchase = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$consumeAndSave$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_14;
        AmazonBilling.access$getPurchasingServiceProvider$p(this$0);
        $purchase.getPurchaseToken();
        PurchasingServiceProvider.notifyFulfillment(StoreTransaction.getPurchaseToken(..), FulfillmentResult.FULFILLED);
        return;
      L_14:
        LogUtilsKt.errorLog(AmazonBilling.access$getPurchasingServiceProvider$p(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $productId$inlined;
    final ProductType $productType$inlined;

    public AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1(LogIntent p0, String p1, ProductType p2) {
        $intent = p0;
        $productId$inlined = p1;
        $productType$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1.invoke();
        return AmazonBilling$findPurchaseInPurchaseHistory$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $productType$inlined.name();
        sx2.t(v8, 2, "Querying Purchase with %s and type %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$findPurchaseInPurchaseHistory$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$findPurchaseInPurchaseHistory$2 extends Lambda {
    final Function1 $onCompletion;
    final Function1 $onError;
    final String $productId;

    public AmazonBilling$findPurchaseInPurchaseHistory$2(Function1 p0, String p1, Function1 p2) {
        $onCompletion = p0;
        $productId = p1;
        $onError = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$findPurchaseInPurchaseHistory$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIds();
        StoreTransaction.getProductIds(..).get(0);
        Intrinsics.c($productId, List.get(..));
        if (if-eqz(Intrinsics.c(..))) goto L_9;
      L_26:
      L_27:
        if (if-eqz(0)) goto L_31;
        $onCompletion.invoke(0);
        return;
      L_31:
        Arrays.copyOf(Function1.invoke(..), 1);
        String.format("Couldn't find existing purchase for SKU: %s", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, String.format(..));
        $onError.invoke(new PurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getAmazonLWAConsentStatus$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getAmazonLWAConsentStatus$1 extends Lambda {
    final Function1 $onError;
    final Function1 $onSuccess;
    final AmazonBilling this$0;

    public AmazonBilling$getAmazonLWAConsentStatus$1(AmazonBilling p0, Function1 p1, Function1 p2) {
        this$0 = p0;
        $onError = p1;
        $onSuccess = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getAmazonLWAConsentStatus$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_1e;
        AmazonBilling.access$getUserDataHandler$p(this$0);
        new AmazonBilling$getAmazonLWAConsentStatus$1$1(this$0, $onSuccess, $onError);
        new AmazonBilling$getAmazonLWAConsentStatus$1$2($onError);
        UserDataResponseListener.getUserData(new AmazonBilling$getAmazonLWAConsentStatus$1$1(..), new AmazonBilling$getAmazonLWAConsentStatus$1$2(..));
        return;
      L_1e:
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error connecting to billing client to get LWA consent status: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        $onError.invoke(AmazonBilling.access$getUserDataHandler$p(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getAmazonLWAConsentStatus$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getAmazonLWAConsentStatus$1$1 extends Lambda {
    final Function1 $onError;
    final Function1 $onSuccess;
    final AmazonBilling this$0;

    public AmazonBilling$getAmazonLWAConsentStatus$1$1(AmazonBilling p0, Function1 p1, Function1 p2) {
        this$0 = p0;
        $onSuccess = p1;
        $onError = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getAmazonLWAConsentStatus$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(UserData p0) {
        p0.getClass();
        p0.getLWAConsentStatus();
        if (if-nez(UserData.getLWAConsentStatus(..))) goto L_18;
        new PurchasesError(PurchasesErrorCode.StoreProblemError, "Failed to get LWA Consent Status from user data. It was null.");
        $onError.invoke(new PurchasesError(..));
        return;
      L_18:
        new PurchasesError(..).ordinal();
        if (if-eq(LWAConsentStatus.ordinal(..), 1)) goto L_2f;
        if (if-ne(LWAConsentStatus.ordinal(..), 2)) goto L_2b;
      L_2b:
        ra0.d();
        return;
      L_2f:
      L_31:
        $onSuccess.invoke(AmazonLWAConsentStatus.CONSENTED);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getAmazonLWAConsentStatus$1$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getAmazonLWAConsentStatus$1$2 extends Lambda {
    final Function1 $onError;

    public AmazonBilling$getAmazonLWAConsentStatus$1$2(Function1 p0) {
        $onError = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getAmazonLWAConsentStatus$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error obtaining LWA Consent Status in Amazon: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getMissingSkusForReceipts$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getMissingSkusForReceipts$1$1 extends Lambda {
    final Map $errorMap;
    final Function2 $onCompletion;
    final Receipt $receipt;
    final Ref$IntRef $receiptsLeft;
    final Map $successMap;
    final AmazonBilling this$0;

    public AmazonBilling$getMissingSkusForReceipts$1$1(Map p0, Receipt p1, Ref$IntRef p2, AmazonBilling p3, Function2 p4, Map p5) {
        $successMap = p0;
        $receipt = p1;
        $receiptsLeft = p2;
        this$0 = p3;
        $onCompletion = p4;
        $errorMap = p5;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getMissingSkusForReceipts$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(JSONObject p0) {
        p0.getClass();
        new AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_cd:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c6:
        $receipt.getReceiptId();
        Receipt.getReceiptId(..).getClass();
        p0.get("termSku");
        JSONObject.get(..).getClass();
        $successMap.put(Receipt.getReceiptId(..), JSONObject.get(..));
        d = d;
        if (if-nez(d)) goto L_1fd;
        AmazonBilling.access$getCache$p(this$0);
        AmazonBilling.access$getCache$p(..).cacheSkusByToken($successMap);
        $onCompletion.invoke($successMap, $errorMap);
      L_1fd:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final JSONObject $response$inlined;

    public AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1(LogIntent p0, JSONObject p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1.invoke();
        return AmazonBilling$getMissingSkusForReceipts$1$1$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $response$inlined.toString();
        sx2.t(v8, 1, "Received receipt data: \n %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getMissingSkusForReceipts$1$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getMissingSkusForReceipts$1$2 extends Lambda {
    final Map $errorMap;
    final Function2 $onCompletion;
    final Receipt $receipt;
    final Ref$IntRef $receiptsLeft;
    final Map $successMap;

    public AmazonBilling$getMissingSkusForReceipts$1$2(Map p0, Receipt p1, Ref$IntRef p2, Function2 p3, Map p4) {
        $errorMap = p0;
        $receipt = p1;
        $receiptsLeft = p2;
        $onCompletion = p3;
        $successMap = p4;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getMissingSkusForReceipts$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        new AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1(LogIntent.AMAZON_ERROR, p0);
        LogIntent.AMAZON_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_cd:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c6:
        $receipt.getReceiptId();
        Receipt.getReceiptId(..).getClass();
        $errorMap.put(Receipt.getReceiptId(..), p0);
        d = d;
        if (if-nez(d)) goto L_1e7;
        $onCompletion.invoke($successMap, $errorMap);
      L_1e7:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1 extends Lambda {
    final PurchasesError $error$inlined;
    final LogIntent $intent;

    public AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1(LogIntent p0, PurchasesError p1) {
        $intent = p0;
        $error$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1.invoke();
        return AmazonBilling$getMissingSkusForReceipts$1$2$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "There was an error fetching receipt information: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getStorefront$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getStorefront$1 extends Lambda {
    final Function1 $onError;
    final Function1 $onSuccess;
    final AmazonBilling this$0;

    public AmazonBilling$getStorefront$1(AmazonBilling p0, Function1 p1, Function1 p2) {
        this$0 = p0;
        $onError = p1;
        $onSuccess = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getStorefront$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_1e;
        AmazonBilling.access$getUserDataHandler$p(this$0);
        new AmazonBilling$getStorefront$1$1(this$0, $onSuccess, $onError);
        new AmazonBilling$getStorefront$1$2($onError);
        UserDataResponseListener.getUserData(new AmazonBilling$getStorefront$1$1(..), new AmazonBilling$getStorefront$1$2(..));
        return;
      L_1e:
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error connecting to billing client to get store country: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        $onError.invoke(AmazonBilling.access$getUserDataHandler$p(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getStorefront$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getStorefront$1$1 extends Lambda {
    final Function1 $onError;
    final Function1 $onSuccess;
    final AmazonBilling this$0;

    public AmazonBilling$getStorefront$1$1(AmazonBilling p0, Function1 p1, Function1 p2) {
        this$0 = p0;
        $onSuccess = p1;
        $onError = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getStorefront$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(UserData p0) {
        p0.getClass();
        p0.getMarketplace();
        if (if-nez(UserData.getMarketplace(..))) goto L_18;
        new PurchasesError(PurchasesErrorCode.StoreProblemError, "Failed to get marketplace from user data. It was null.");
        $onError.invoke(new PurchasesError(..));
        return;
      L_18:
        $onSuccess.invoke(new PurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$getStorefront$1$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$getStorefront$1$2 extends Lambda {
    final Function1 $onError;

    public AmazonBilling$getStorefront$1$2(Function1 p0) {
        $onError = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$getStorefront$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error obtaining storefront in Amazon: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$handleReceipt$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$handleReceipt$1 extends Lambda {
    final PresentedOfferingContext $presentedOfferingContext;
    final Receipt $receipt;
    final UserData $userData;
    final AmazonBilling this$0;

    public AmazonBilling$handleReceipt$1(Receipt p0, PresentedOfferingContext p1, UserData p2, AmazonBilling p3) {
        $receipt = p0;
        $presentedOfferingContext = p1;
        $userData = p2;
        this$0 = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$handleReceipt$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(JSONObject p0) {
        p0.getClass();
        p0.get("termSku");
        JSONObject.get(..).getClass();
        StoreTransactionConversionsKt.toStoreTransaction($receipt, JSONObject.get(..), $presentedOfferingContext, PurchaseState.PURCHASED, $userData);
        this$0.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_29;
        a.c(StoreTransactionConversionsKt.toStoreTransaction(..));
        BillingAbstract$PurchasesUpdatedListener.onPurchasesUpdated(a.c(..));
      L_29:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$handleReceipt$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$handleReceipt$2 extends FunctionReferenceImpl {
    public AmazonBilling$handleReceipt$2(Object p0) {
        new FunctionReference(1, p0, AmazonBilling.class, "onPurchaseError", "onPurchaseError(Lcom/revenuecat/purchases/PurchasesError;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$handleReceipt$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        AmazonBilling.access$onPurchaseError(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$logErrorsIfAny$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$logErrorsIfAny$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $receiptsWithErrors$inlined;

    public AmazonBilling$logErrorsIfAny$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $receiptsWithErrors$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$logErrorsIfAny$$inlined$log$1.invoke();
        return AmazonBilling$logErrorsIfAny$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Couldn't fetch information for the following receipts: \n %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$makePurchaseAsync$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$makePurchaseAsync$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public AmazonBilling$makePurchaseAsync$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$makePurchaseAsync$$inlined$log$1.invoke();
        return AmazonBilling$makePurchaseAsync$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Amazon doesn't support product changes");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$makePurchaseAsync$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$makePurchaseAsync$2 extends Lambda {
    final Activity $activity;
    final String $appUserID;
    final PresentedOfferingContext $presentedOfferingContext;
    final AmazonStoreProduct $storeProduct;
    final AmazonBilling this$0;

    public AmazonBilling$makePurchaseAsync$2(AmazonBilling p0, Activity p1, String p2, AmazonStoreProduct p3, PresentedOfferingContext p4) {
        this$0 = p0;
        $activity = p1;
        $appUserID = p2;
        $storeProduct = p3;
        $presentedOfferingContext = p4;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$makePurchaseAsync$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_28;
        AmazonBilling.access$getPurchaseHandler$p(this$0);
        AmazonBilling.access$getMainHandler$p(this$0);
        new AmazonBilling$makePurchaseAsync$2$1(this$0, $storeProduct, $presentedOfferingContext);
        new AmazonBilling$makePurchaseAsync$2$2(this$0);
        PurchaseResponseListener.purchase(AmazonBilling.access$getMainHandler$p(..), $activity, $appUserID, $storeProduct, new AmazonBilling$makePurchaseAsync$2$1(..), new AmazonBilling$makePurchaseAsync$2$2(..));
        return;
      L_28:
        AmazonBilling.access$onPurchaseError($presentedOfferingContext, this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$makePurchaseAsync$2$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$makePurchaseAsync$2$1 extends Lambda {
    final PresentedOfferingContext $presentedOfferingContext;
    final AmazonStoreProduct $storeProduct;
    final AmazonBilling this$0;

    public AmazonBilling$makePurchaseAsync$2$1(AmazonBilling p0, AmazonStoreProduct p1, PresentedOfferingContext p2) {
        this$0 = p0;
        $storeProduct = p1;
        $presentedOfferingContext = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        AmazonBilling$makePurchaseAsync$2$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Receipt p0, UserData p1) {
        p0.getClass();
        p1.getClass();
        AmazonBilling.access$handleReceipt(this$0, p0, p1, $storeProduct, $presentedOfferingContext);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$makePurchaseAsync$2$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$makePurchaseAsync$2$2 extends Lambda {
    final AmazonBilling this$0;

    public AmazonBilling$makePurchaseAsync$2$2(AmazonBilling p0) {
        this$0 = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$makePurchaseAsync$2$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        AmazonBilling.access$onPurchaseError(this$0, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$normalizePurchaseData$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$normalizePurchaseData$2 extends Lambda {
    final Function1 $onError;
    final Function1 $onSuccess;
    final String $purchaseToken;
    final AmazonBilling this$0;

    public AmazonBilling$normalizePurchaseData$2(AmazonBilling p0, Function1 p1, String p2, Function1 p3) {
        this$0 = p0;
        $onError = p1;
        $purchaseToken = p2;
        $onSuccess = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$normalizePurchaseData$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(JSONObject p0) {
        p0.getClass();
        new AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_cd:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c6:
        AmazonBilling.access$getTermSkuFromJSON(this$0, p0);
        if (if-nez(AmazonBilling.access$getTermSkuFromJSON(..))) goto L_1d8;
        ErrorsKt.missingTermSkuError(p0);
        $onError.invoke(ErrorsKt.missingTermSkuError(..));
        return;
      L_1d8:
        AmazonBilling.access$getCache$p(this$0);
        new Pair($purchaseToken, AmazonBilling.access$getTermSkuFromJSON(..));
        um3.b(new Pair(..));
        AmazonBilling.access$getCache$p(..).cacheSkusByToken(um3.b(..));
        $onSuccess.invoke(AmazonBilling.access$getTermSkuFromJSON(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final JSONObject $response$inlined;

    public AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1(LogIntent p0, JSONObject p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1.invoke();
        return AmazonBilling$normalizePurchaseData$2$invoke$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $response$inlined.toString();
        sx2.t(v8, 1, "Received receipt data: \n %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$normalizePurchaseData$3
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$normalizePurchaseData$3 extends Lambda {
    final Function1 $onError;

    public AmazonBilling$normalizePurchaseData$3(Function1 p0) {
        $onError = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$normalizePurchaseData$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        ErrorsKt.errorGettingReceiptInfo(p0);
        $onError.invoke(ErrorsKt.errorGettingReceiptInfo(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryAllPurchases$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryAllPurchases$1 extends Lambda {
    final Function1 $onReceivePurchaseHistory;

    public AmazonBilling$queryAllPurchases$1(Function1 p0) {
        $onReceivePurchaseHistory = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryAllPurchases$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        p0.values();
        CollectionsKt.n0(Map.values(..));
        $onReceivePurchaseHistory.invoke(CollectionsKt.n0(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryProductDetailsAsync$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryProductDetailsAsync$1 extends Lambda {
    final Function1 $onError;
    final Function1 $onReceive;
    final Set $productIds;
    final AmazonBilling this$0;

    public AmazonBilling$queryProductDetailsAsync$1(AmazonBilling p0, Function1 p1, Set p2, Function1 p3) {
        this$0 = p0;
        $onError = p1;
        $productIds = p2;
        $onReceive = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryProductDetailsAsync$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_1b;
        AmazonBilling.access$getUserDataHandler$p(this$0);
        new AmazonBilling$queryProductDetailsAsync$1$1(this$0, $productIds, $onReceive, $onError);
        UserDataResponseListener.getUserData(new AmazonBilling$queryProductDetailsAsync$1$1(..), $onError);
        return;
      L_1b:
        $onError.invoke(AmazonBilling.access$getUserDataHandler$p(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryProductDetailsAsync$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryProductDetailsAsync$1$1 extends Lambda {
    final Function1 $onError;
    final Function1 $onReceive;
    final Set $productIds;
    final AmazonBilling this$0;

    public AmazonBilling$queryProductDetailsAsync$1$1(AmazonBilling p0, Set p1, Function1 p2, Function1 p3) {
        this$0 = p0;
        $productIds = p1;
        $onReceive = p2;
        $onError = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryProductDetailsAsync$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(UserData p0) {
        p0.getClass();
        AmazonBilling.access$getDateProvider$p(this$0);
        DateProvider.getNow();
        AmazonBilling.access$getProductDataHandler$p(this$0);
        p0.getMarketplace();
        UserData.getMarketplace(..).getClass();
        new AmazonBilling$queryProductDetailsAsync$1$1$1(this$0, DateProvider.getNow(..), $productIds, $onReceive);
        new AmazonBilling$queryProductDetailsAsync$1$1$2(this$0, DateProvider.getNow(..), $productIds, $onError);
        ProductDataResponseListener.getProductData($productIds, UserData.getMarketplace(..), new AmazonBilling$queryProductDetailsAsync$1$1$1(..), new AmazonBilling$queryProductDetailsAsync$1$1$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryProductDetailsAsync$1$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryProductDetailsAsync$1$1$1 extends Lambda {
    final Function1 $onReceive;
    final Set $productIds;
    final Date $requestStartTime;
    final AmazonBilling this$0;

    public AmazonBilling$queryProductDetailsAsync$1$1$1(AmazonBilling p0, Date p1, Set p2, Function1 p3) {
        this$0 = p0;
        $requestStartTime = p1;
        $productIds = p2;
        $onReceive = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryProductDetailsAsync$1$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        AmazonBilling.access$trackAmazonQueryProductDetailsRequestIfNeeded(this$0, 1, $requestStartTime, $productIds);
        $onReceive.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryProductDetailsAsync$1$1$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryProductDetailsAsync$1$1$2 extends Lambda {
    final Function1 $onError;
    final Set $productIds;
    final Date $requestStartTime;
    final AmazonBilling this$0;

    public AmazonBilling$queryProductDetailsAsync$1$1$2(AmazonBilling p0, Date p1, Set p2, Function1 p3) {
        this$0 = p0;
        $requestStartTime = p1;
        $productIds = p2;
        $onError = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryProductDetailsAsync$1$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        AmazonBilling.access$trackAmazonQueryProductDetailsRequestIfNeeded(this$0, 0, $requestStartTime, $productIds);
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryPurchases$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryPurchases$1 extends Lambda {
    final boolean $filterOnlyActivePurchases;
    final Function1 $onError;
    final Function1 $onSuccess;
    final AmazonBilling this$0;

    public AmazonBilling$queryPurchases$1(AmazonBilling p0, Function1 p1, boolean p2, Function1 p3) {
        this$0 = p0;
        $onError = p1;
        $filterOnlyActivePurchases = p2;
        $onSuccess = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryPurchases$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-nez(p0)) goto L_2c;
        AmazonBilling.access$getDateProvider$p(this$0);
        DateProvider.getNow();
        AmazonBilling.access$getPurchaseUpdatesHandler$p(this$0);
        new AmazonBilling$queryPurchases$1$1(this$0, DateProvider.getNow(..), $filterOnlyActivePurchases, $onSuccess, $onError);
        new AmazonBilling$queryPurchases$1$2(this$0, DateProvider.getNow(..), $onError);
        PurchaseUpdatesResponseListener.queryPurchases(new AmazonBilling$queryPurchases$1$1(..), new AmazonBilling$queryPurchases$1$2(..));
        return;
      L_2c:
        $onError.invoke(AmazonBilling.access$getPurchaseUpdatesHandler$p(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryPurchases$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryPurchases$1$1 extends Lambda {
    final boolean $filterOnlyActivePurchases;
    final Function1 $onError;
    final Function1 $onSuccess;
    final Date $requestStartTime;
    final AmazonBilling this$0;

    public AmazonBilling$queryPurchases$1$1(AmazonBilling p0, Date p1, boolean p2, Function1 p3, Function1 p4) {
        this$0 = p0;
        $requestStartTime = p1;
        $filterOnlyActivePurchases = p2;
        $onSuccess = p3;
        $onError = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        AmazonBilling$queryPurchases$1$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(List p0, UserData p1) {
        p0.getClass();
        p1.getClass();
        AmazonBilling.access$trackAmazonQueryPurchasesRequestIfNeeded(this$0, 1, $requestStartTime, p0);
        if (if-eqz($filterOnlyActivePurchases)) goto L_48;
        new ArrayList();
        p0.iterator();
      L_1d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_46;
        Iterable.iterator(..).next();
        Iterator.next(..).getCancelDate();
        if (if-eqz(Receipt.getCancelDate(..))) goto L_42;
        Iterator.next(..).getCancelDate();
        AmazonBilling.access$getDateProvider$p(this$0);
        DateProvider.getNow();
        Receipt.getCancelDate(..).compareTo(DateProvider.getNow(..));
        if (if-lez(Date.compareTo(..))) goto L_1d;
      L_42:
        new ArrayList(..).add(Iterator.next(..));
      L_46:
      L_48:
      L_49:
        Iterable.iterator(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_59;
        c.c();
        $onSuccess.invoke(c.c(..));
        return;
      L_59:
        p1.getUserId();
        UserData.getUserId(..).getClass();
        new AmazonBilling$queryPurchases$1$1$1(this$0, $onError, Iterable.iterator(..), p1, $onSuccess);
        AmazonBilling.access$getMissingSkusForReceipts(this$0, UserData.getUserId(..), Iterable.iterator(..), new AmazonBilling$queryPurchases$1$1$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryPurchases$1$1$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryPurchases$1$1$1 extends Lambda {
    final List $filteredReceipts;
    final Function1 $onError;
    final Function1 $onSuccess;
    final UserData $userData;
    final AmazonBilling this$0;

    public AmazonBilling$queryPurchases$1$1$1(AmazonBilling p0, Function1 p1, List p2, UserData p3, Function1 p4) {
        this$0 = p0;
        $onError = p1;
        $filteredReceipts = p2;
        $userData = p3;
        $onSuccess = p4;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        AmazonBilling$queryPurchases$1$1$1.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Map p0, Map p1) {
        p0.getClass();
        p1.getClass();
        AmazonBilling.access$logErrorsIfAny(this$0, p1);
        p0.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_20;
        new PurchasesError(PurchasesErrorCode.InvalidReceiptError, "Error fetching purchase history. All receipts are invalid.");
        $onError.invoke(new PurchasesError(..));
        return;
      L_20:
        AmazonBilling.access$toMapOfReceiptHashesToRestoredPurchases(this$0, $filteredReceipts, new PurchasesError(..), $userData);
        $onSuccess.invoke(AmazonBilling.access$toMapOfReceiptHashesToRestoredPurchases(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$queryPurchases$1$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonBilling$queryPurchases$1$2 extends Lambda {
    final Function1 $onError;
    final Date $requestStartTime;
    final AmazonBilling this$0;

    public AmazonBilling$queryPurchases$1$2(AmazonBilling p0, Date p1, Function1 p2) {
        this$0 = p0;
        $requestStartTime = p1;
        $onError = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        AmazonBilling$queryPurchases$1$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        AmazonBilling.access$trackAmazonQueryPurchasesRequestIfNeeded(this$0, 0, $requestStartTime, 0);
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$shouldFinishTransactions$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$shouldFinishTransactions$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public AmazonBilling$shouldFinishTransactions$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$shouldFinishTransactions$$inlined$log$1.invoke();
        return AmazonBilling$shouldFinishTransactions$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Attempting to interact with the Amazon App Store while RevenueCat is configured not to complete purchases won't do anything. (See AmazonConfiguration.Builder.purchasesAreCompletedBy().) Please use syncAmazonPurchase to send purchases to RevenueCat instead.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1.invoke();
        return AmazonBilling$toMapOfReceiptHashesToRestoredPurchases$lambda$5$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Couldn't find sku for token %s");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonCache$amazonPostedTokensKey$2
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonCache$amazonPostedTokensKey$2 extends Lambda {
    final AmazonCache this$0;

    public AmazonCache$amazonPostedTokensKey$2(AmazonCache p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonCache$amazonPostedTokensKey$2.invoke();
        return AmazonCache$amazonPostedTokensKey$2.invoke(..);
    }

    public final String invoke() {
        AmazonCache.access$getDeviceCache$p(this$0);
        DeviceCache.newKey$purchases_defaultsRelease("amazon.tokens");
        return DeviceCache.newKey$purchases_defaultsRelease(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonCache$cacheSkusByToken$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonCache$cacheSkusByToken$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Map $receiptsToSkus$inlined;

    public AmazonCache$cacheSkusByToken$$inlined$log$1(LogIntent p0, Map p1) {
        $intent = p0;
        $receiptsToSkus$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        AmazonCache$cacheSkusByToken$$inlined$log$1.invoke();
        return AmazonCache$cacheSkusByToken$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Caching term skus for receipts: \n %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonOfferingParser$1
// ============================================================
package com.revenuecat.purchases.amazon;

final class AmazonOfferingParser$1 extends Lambda {
    public static final AmazonOfferingParser$1 INSTANCE;

    static <clinit>() {
        new AmazonOfferingParser$1();
        INSTANCE = new AmazonOfferingParser$1(..);
        return;
    }

    public AmazonOfferingParser$1() {
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        return Boolean.TRUE;
    }

    public Object invoke() {
        AmazonOfferingParser$1.invoke();
        return AmazonOfferingParser$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.AmazonPurchasingData$Product
// ============================================================
package com.revenuecat.purchases.amazon;

public final class AmazonPurchasingData$Product extends AmazonPurchasingData {
    private final AmazonStoreProduct storeProduct;

    public AmazonPurchasingData$Product(AmazonStoreProduct p0) {
        p0.getClass();
        new AmazonPurchasingData(0);
        storeProduct = p0;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(storeProduct, storeProduct);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getProductId() {
        storeProduct.getId();
        return AmazonStoreProduct.getId(..);
    }

    public ProductType getProductType() {
        storeProduct.getType();
        return AmazonStoreProduct.getType(..);
    }

    public final AmazonStoreProduct getStoreProduct() {
        return storeProduct;
    }

    public int hashCode() {
        storeProduct.hashCode();
        return AmazonStoreProduct.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Product(storeProduct=");
        new StringBuilder(..).append(storeProduct);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.DefaultPurchasingServiceProvider$Creator
// ============================================================
package com.revenuecat.purchases.amazon;

public final class DefaultPurchasingServiceProvider$Creator {
    public DefaultPurchasingServiceProvider$Creator() {
        new Object();
        return;
    }

    public final DefaultPurchasingServiceProvider createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        new DefaultPurchasingServiceProvider();
        return new DefaultPurchasingServiceProvider(..);
    }

    public Object createFromParcel(Parcel p0) {
        DefaultPurchasingServiceProvider$Creator.createFromParcel(p0);
        return DefaultPurchasingServiceProvider$Creator.createFromParcel(..);
    }

    public final DefaultPurchasingServiceProvider[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        DefaultPurchasingServiceProvider$Creator.newArray(p0);
        return DefaultPurchasingServiceProvider$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.StoreProductConversionsKt$toStoreProduct$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon;

public final class StoreProductConversionsKt$toStoreProduct$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Product $this_toStoreProduct$inlined;

    public StoreProductConversionsKt$toStoreProduct$$inlined$log$1(LogIntent p0, Product p1) {
        $intent = p0;
        $this_toStoreProduct$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StoreProductConversionsKt$toStoreProduct$$inlined$log$1.invoke();
        return StoreProductConversionsKt$toStoreProduct$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $this_toStoreProduct$inlined.getSku();
        sx2.t(v8, 1, "Product %s is missing a price. This is common if you're trying to load a product SKU instead of a subscription term SKU. Make sure you configure the subscription term SKUs in the RevenueCat dashboard.", new StringBuilder(..));
        return sx2.t(..);
    }

}

