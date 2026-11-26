// Package bundle: com.revenuecat.purchases.amazon.handler (21 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler {
    public static final ProductDataHandler$Companion Companion = null;
    private static final long GET_PRODUCT_DATA_TIMEOUT_MILLIS = 10000L;
    private final Handler mainHandler;
    private final Map productDataCache;
    private final Map productDataRequests;
    private final PurchasingServiceProvider purchasingServiceProvider;

    static <clinit>() {
        new ProductDataHandler$Companion(0);
        Companion = new ProductDataHandler$Companion(..);
        return;
    }

    public ProductDataHandler(PurchasingServiceProvider p0, Handler p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        purchasingServiceProvider = p0;
        mainHandler = p1;
        new LinkedHashMap();
        productDataRequests = new LinkedHashMap(..);
        new LinkedHashMap();
        productDataCache = new LinkedHashMap(..);
        return;
    }

    public static void a(ProductDataHandler p0, RequestId p1) {
        ProductDataHandler.addTimeoutToProductDataRequest$lambda$12(p0, p1);
        return;
    }

    private final void addTimeoutToProductDataRequest(RequestId p0) {
        new st4(0);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        mainHandler.postDelayed(new st4(..), 10000L, p0);
        return;
    }

    private static final void addTimeoutToProductDataRequest$lambda$12(ProductDataHandler p0, RequestId p1) {
        p0.getRequest(p1);
        if (if-nez(ProductDataHandler.getRequest(..))) goto L_7;
        return;
      L_7:
        ProductDataHandler.getRequest(..).getSkuList();
        Object.toString();
        Arrays.copyOf(v1, 1);
        String.format("Timeout error trying to get Amazon product data for SKUs: %s. Please check that the SKUs are correct.", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.UnknownError, String.format(..));
        ProductDataHandler.getRequest(..).getOnError();
        Function1.invoke(new PurchasesError(..));
        return;
    }

    private final ProductDataHandler$Request getRequest(RequestId p0) {
        productDataRequests.remove(p0);
        return Map.remove(..);
        throw Map.remove(..);
    }

    private final void handleSuccessfulProductDataResponse(Map p0, String p1, Function1 p2) {
        new ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_ca:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c3:
        p0.isEmpty();
        if (if-eqz(Map.isEmpty(..))) goto L_38c;
        new ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38c;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_38c:
        p0.values();
        new ArrayList();
        Map.values(..).iterator();
      L_39b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3b1;
        Iterable.iterator(..).next();
        StoreProductConversionsKt.toStoreProduct(Iterator.next(..), p1);
        if (if-eqz(StoreProductConversionsKt.toStoreProduct(..))) goto L_39b;
        new ArrayList(..).add(StoreProductConversionsKt.toStoreProduct(..));
      L_3b1:
        p2.invoke(new ArrayList(..));
        return;
    }

    private final void handleUnsuccessfulProductDataResponse(ProductDataResponse p0, Function1 p1) {
        p0.getRequestStatus();
        if (if-ne(ProductDataResponse.getRequestStatus(..), ProductDataResponse$RequestStatus.NOT_SUPPORTED)) goto L_b;
      L_b:
      L_d:
        new PurchasesError(PurchasesErrorCode.StoreProblemError, "Error when fetching product data.");
        p1.invoke(new PurchasesError(..));
        return;
    }

    public void getProductData(Set p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new ProductDataHandler$getProductData$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_de:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1e8:
        c.p(productDataCache);
        c.p(..).keySet();
        Map.keySet(..).containsAll(p0);
        if (if-eqz(Set.containsAll(..))) goto L_232;
        new LinkedHashMap();
        c.p(..).entrySet();
        Map.entrySet(..).iterator();
      L_20a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_22e;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        p0.contains(Map$Entry.getKey(..));
        if (if-eqz(Set.contains(..))) goto L_20a;
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new LinkedHashMap(..).put(Map$Entry.getKey(..), Map$Entry.getValue(..));
      L_22e:
        ProductDataHandler.handleSuccessfulProductDataResponse(new LinkedHashMap(..), p1, p2);
        return;
      L_232:
        purchasingServiceProvider.getProductData(p0);
        CollectionsKt.n0(p0);
        new ProductDataHandler$Request(CollectionsKt.n0(..), p1, p2, new LinkedHashMap(..));
        productDataRequests.put(PurchasingServiceProvider.getProductData(..), new ProductDataHandler$Request(..));
        ProductDataHandler.addTimeoutToProductDataRequest(PurchasingServiceProvider.getProductData(..));
        return;
        throw productDataRequests;
        throw productDataRequests;
    }

    public final Map getProductDataCache$purchases_defaultsRelease() {
        return productDataCache;
        throw productDataCache;
    }

    public void onProductDataResponse(ProductDataResponse p0) {
        p0.getClass();
        new ProductDataHandler$onProductDataResponse$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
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
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder(Function0.invoke(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_127:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder(StringBuilder.toString(..));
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
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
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
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_253;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_253:
        p0.getUnavailableSkus();
        Object.getClass();
        Collection.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_483;
        new ProductDataHandler$onProductDataResponse$$inlined$log$2(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_483;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke(..).invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_483:
        p0.getRequestId();
        ProductDataResponse.getRequestId(..).getClass();
        ProductDataHandler.getRequest(ProductDataResponse.getRequestId(..));
        if (if-nez(ProductDataHandler.getRequest(..))) goto L_491;
        return;
      L_491:
        p0.getRequestStatus();
        if (if-ne(ProductDataResponse.getRequestStatus(..), ProductDataResponse$RequestStatus.SUCCESSFUL)) goto L_4bd;
        p0.getProductData();
        Object.getClass();
        productDataCache.putAll(ProductDataResponse.getProductData(..));
        p0.getProductData();
        Object.getClass();
        ProductDataHandler.getRequest(..).getMarketplace();
        ProductDataHandler.getRequest(..).getOnReceive();
        ProductDataHandler.handleSuccessfulProductDataResponse(ProductDataResponse.getProductData(..), ProductDataHandler$Request.getMarketplace(..), ProductDataHandler$Request.getOnReceive(..));
        return;
        throw ProductDataResponse.getProductData(..);
      L_4bd:
        ProductDataHandler$Request.getOnError();
        ProductDataHandler.handleUnsuccessfulProductDataResponse(ProductDataResponse.getProductData(..), ProductDataHandler$Request.getOnError(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Exception in onProductDataResponse", ProductDataResponse.getProductData(..));
        throw ProductDataResponse.getProductData(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseHandler
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseHandler {
    private final Context applicationContext;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final Map productTypes;
    private final Map purchaseCallbacks;
    private final PurchasingServiceProvider purchasingServiceProvider;

    public PurchaseHandler(PurchasingServiceProvider p0, Context p1, DiagnosticsTracker p2, DateProvider p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Object();
        purchasingServiceProvider = p0;
        applicationContext = p1;
        diagnosticsTrackerIfEnabled = p2;
        dateProvider = p3;
        new LinkedHashMap();
        productTypes = new LinkedHashMap(..);
        new LinkedHashMap();
        purchaseCallbacks = new LinkedHashMap(..);
        return;
    }

    public PurchaseHandler(PurchasingServiceProvider p0, Context p1, DiagnosticsTracker p2, DateProvider p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new PurchaseHandler(p0, p1, p2, new DefaultDateProvider(..));
        return;
    }

    public static final DateProvider access$getDateProvider$p(PurchaseHandler p0) {
        return dateProvider;
    }

    public static final Map access$getProductTypes$p(PurchaseHandler p0) {
        return productTypes;
    }

    public static final Map access$getPurchaseCallbacks$p(PurchaseHandler p0) {
        return purchaseCallbacks;
    }

    private final PurchaseHandler$createRequestIdResultReceiver$1 createRequestIdResultReceiver(Handler p0, StoreProduct p1, Function2 p2, Function1 p3) {
        new PurchaseHandler$createRequestIdResultReceiver$1(p0, this, p1, p2, p3);
        return new PurchaseHandler$createRequestIdResultReceiver$1(..);
    }

    private final void startProxyActivity(Handler p0, Activity p1, StoreProduct p2, Function2 p3, Function1 p4) {
        PurchaseHandler.createRequestIdResultReceiver(p0, p2, p3, p4);
        p2.getId();
        ProxyAmazonBillingActivity.Companion.newStartIntent(p1, PurchaseHandler.createRequestIdResultReceiver(..), StoreProduct.getId(..), purchasingServiceProvider);
        p1.startActivity(ProxyAmazonBillingActivity$Companion.newStartIntent(..));
        return;
    }

    public void onPurchaseResponse(PurchaseResponse p0) {
        p0.getClass();
        new PurchaseHandler$onPurchaseResponse$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_fd:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_226:
        applicationContext.getPackageName();
        Context.getPackageName(..).getClass();
        ProxyAmazonBillingActivityBroadcastReceiver$Companion.newPurchaseFinishedIntent(Context.getPackageName(..));
        applicationContext.sendBroadcast(ProxyAmazonBillingActivityBroadcastReceiver$Companion.newPurchaseFinishedIntent(..));
        p0.getRequestId();
        purchaseCallbacks.remove(PurchaseResponse.getRequestId(..));
        if (if-eqz(Map.remove(..))) goto L_2fc;
        Map.remove(..).component1();
        Map.remove(..).component2();
        Map.remove(..).component3();
        Map.remove(..).component4();
        p0.getRequestStatus();
        if (if-nez(PurchaseResponse.getRequestStatus(..))) goto L_262;
      L_262:
        -1.ordinal();
      L_26a:
        if (if-eq(PurchaseResponse$RequestStatus.ordinal(..), 1)) goto L_2ab;
        if (if-eq(PurchaseResponse$RequestStatus.ordinal(..), 2)) goto L_2a1;
        if (if-eq(PurchaseResponse$RequestStatus.ordinal(..), 3)) goto L_297;
        if (if-eq(PurchaseResponse$RequestStatus.ordinal(..), 4)) goto L_28d;
        if (if-eq(PurchaseResponse$RequestStatus.ordinal(..), 5)) goto L_283;
        new PurchasesError(PurchasesErrorCode.StoreProblemError, "Failed to make purchase. There was an Amazon store problem.");
      L_283:
        new PurchasesError(PurchasesErrorCode.StoreProblemError, "Failed to make purchase. Call is not supported");
      L_28d:
        new PurchasesError(PurchasesErrorCode.ProductAlreadyPurchasedError, "Failed to make purchase. User already owns SKU.");
      L_297:
        new PurchasesError(PurchasesErrorCode.ProductNotAvailableForPurchaseError, "Failed to make purchase. SKU is invalid");
      L_2a1:
        new PurchasesError(PurchasesErrorCode.PurchaseCancelledError, "Failed to make purchase. This error normally means that the purchase was cancelled");
      L_2ab:
      L_2ac:
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_2e5;
        StoreProduct.getId();
        p0.getRequestStatus();
        PurchaseResponse$RequestStatus.name();
        if (if-eqz(0)) goto L_2ce;
        0.getCode();
        if (if-eqz(PurchasesError.getCode(..))) goto L_2ce;
        PurchasesError.getCode(..).getCode();
        Integer.valueOf(PurchasesErrorCode.getCode(..));
      L_2ce:
      L_2cf:
        if (if-eqz(0)) goto L_2d5;
        0.getMessage();
      L_2d5:
        dateProvider.getNow();
        DurationExtensionsKt.between(xh1.e, PurchaseHandler$PurchaseRequest.component2(..), DateProvider.getNow(..));
        diagnosticsTrackerIfEnabled.trackAmazonPurchaseAttempt-9VgGkz4(StoreProduct.getId(..), PurchaseResponse$RequestStatus.name(..), 0, PurchasesError.getMessage(..), DurationExtensionsKt.between(..), new PurchaseHandler$onPurchaseResponse$$inlined$log$1(..));
      L_2e5:
        if (if-nez(0)) goto L_2f9;
        p0.getReceipt();
        PurchaseResponse.getReceipt(..).getClass();
        p0.getUserData();
        PurchaseResponse.getUserData(..).getClass();
        Function2.invoke(PurchaseResponse.getReceipt(..), PurchaseResponse.getUserData(..));
        return;
      L_2f9:
        Function1.invoke(0);
      L_2fc:
        return;
        throw PurchaseHandler$PurchaseRequest.component4(..);
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Exception in onPurchaseResponse", PurchaseHandler$PurchaseRequest.component4(..));
        throw PurchaseHandler$PurchaseRequest.component4(..);
    }

    public void purchase(Handler p0, Activity p1, String p2, StoreProduct p3, Function2 p4, Function1 p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new PurchaseHandler$purchase$$inlined$log$1(LogIntent.PURCHASE, p3);
        LogIntent.PURCHASE.ordinal();
      L_29:
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), this);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_de:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder(p0);
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1da:
        new StringBuilder(..).startProxyActivity(p0, p1, p3, p4, p5);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseUpdatesHandler
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseUpdatesHandler {
    private final PurchasingServiceProvider purchasingServiceProvider;
    private final Map requests;

    public PurchaseUpdatesHandler(PurchasingServiceProvider p0) {
        p0.getClass();
        new Object();
        purchasingServiceProvider = p0;
        new LinkedHashMap();
        requests = new LinkedHashMap(..);
        return;
    }

    private final void invokeWithStoreProblem(Function1 p0, String p1) {
        new PurchasesError(PurchasesErrorCode.StoreProblemError, p1);
        p0.invoke(new PurchasesError(..));
        return;
    }

    public void onPurchaseUpdatesResponse(PurchaseUpdatesResponse p0) {
        p0.getClass();
        new PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_fd:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_226:
        p0.getRequestId();
        requests.remove(PurchaseUpdatesResponse.getRequestId(..));
        if (if-eqz(Map.remove(..))) goto L_27e;
        p0.getRequestStatus();
        if (if-nez(PurchaseUpdatesResponse.getRequestStatus(..))) goto L_247;
      L_247:
        -1.ordinal();
      L_24f:
        if (if-eq(PurchaseUpdatesResponse$RequestStatus.ordinal(..), -1)) goto L_279;
        if (if-eq(PurchaseUpdatesResponse$RequestStatus.ordinal(..), 1)) goto L_267;
        if (if-eq(PurchaseUpdatesResponse$RequestStatus.ordinal(..), 2)) goto L_261;
        if (if-eq(PurchaseUpdatesResponse$RequestStatus.ordinal(..), 3)) goto L_25b;
      L_25b:
        PurchaseUpdatesHandler.invokeWithStoreProblem(e, "Failed to get purchase updates. Call is not supported.");
        return;
      L_261:
        PurchaseUpdatesHandler.invokeWithStoreProblem(e, "Failed to get purchase updates.");
        return;
      L_267:
        "Failed to get purchase updates.".getReceipts();
        Object.getClass();
        "Failed to get purchase updates.".getUserData();
        Object.getClass();
        d.invoke(PurchaseUpdatesResponse.getReceipts(..), PurchaseUpdatesResponse.getUserData(..));
        return;
      L_279:
        PurchaseUpdatesHandler.invokeWithStoreProblem(e, "Failed to get purchase updates. There was an Amazon store problem.");
      L_27e:
        return;
        throw "Failed to get purchase updates. There was an Amazon store problem.";
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Exception in onPurchaseUpdatesResponse", PurchaseUpdatesResponse.getReceipts(..));
        throw PurchaseUpdatesResponse.getReceipts(..);
    }

    public void queryPurchases(Function2 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        purchasingServiceProvider.getPurchaseUpdates(1);
        new Pair(p0, p1);
        requests.put(PurchasingServiceProvider.getPurchaseUpdates(..), new Pair(..));
        return;
        throw p0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseUpdatesHandlerKt
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseUpdatesHandlerKt {
}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.UserDataHandler
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class UserDataHandler {
    private static final long CACHE_EXPIRATION_TIME_MILLIS = 300000L;
    public static final UserDataHandler$Companion Companion = null;
    private static final long GET_USER_DATA_TIMEOUT_MILLIS = 10000L;
    private Long lastUserDataRequestTimestamp;
    private final Handler mainHandler;
    private final PurchasingServiceProvider purchasingServiceProvider;
    private final Map requests;
    private final TimestampProvider timestampProvider;
    private UserData userDataCache;

    static <clinit>() {
        new UserDataHandler$Companion(0);
        Companion = new UserDataHandler$Companion(..);
        return;
    }

    public UserDataHandler(PurchasingServiceProvider p0, Handler p1, TimestampProvider p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        purchasingServiceProvider = p0;
        mainHandler = p1;
        timestampProvider = p2;
        new LinkedHashMap();
        requests = new LinkedHashMap(..);
        return;
    }

    public UserDataHandler(PurchasingServiceProvider p0, Handler p1, TimestampProvider p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_9;
        new DefaultTimestampProvider();
      L_9:
        new UserDataHandler(p0, p1, new DefaultTimestampProvider(..));
        return;
    }

    public static void a(UserDataHandler p0, RequestId p1) {
        UserDataHandler.addTimeoutToUserDataRequest$lambda$8(p0, p1);
        return;
    }

    private final void addTimeoutToUserDataRequest(RequestId p0) {
        new st4(1);
        i = this;
        e = p0;
        VarHandle.storeStoreFence();
        mainHandler.postDelayed(new st4(..), 10000L, p0);
        return;
    }

    private static final void addTimeoutToUserDataRequest$lambda$8(UserDataHandler p0, RequestId p1) {
        p0.getRequest(p1);
        if (if-nez(UserDataHandler.getRequest(..))) goto L_7;
        return;
      L_7:
        new PurchasesError(PurchasesErrorCode.UnknownError, "Timeout error trying to get Amazon user data.");
        UserDataHandler.getRequest(..).getOnError();
        Function1.invoke(new PurchasesError(..));
        return;
    }

    private final UserData getCachedUserDataIfAvailable() {
        if (if-eqz(userDataCache)) goto L_1f;
        if (if-eqz(lastUserDataRequestTimestamp)) goto L_1f;
        lastUserDataRequestTimestamp.longValue();
        timestampProvider.getCurrentTimeMillis();
        if (if-gez(300000L)) goto L_1f;
        return userDataCache;
      L_1f:
        return 0;
      L_22:
        throw userDataCache;
    }

    private final UserDataHandler$Request getRequest(RequestId p0) {
        requests.remove(p0);
        return Map.remove(..);
        throw Map.remove(..);
    }

    private final void invokeWithStoreProblem(Function1 p0, String p1) {
        new PurchasesError(PurchasesErrorCode.StoreProblemError, p1);
        p0.invoke(new PurchasesError(..));
        return;
    }

    public void getUserData(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        UserDataHandler.getCachedUserDataIfAvailable();
        if (if-eqz(UserDataHandler.getCachedUserDataIfAvailable(..))) goto L_1ec;
        new UserDataHandler$getUserData$lambda$4$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_de:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), LogWrapperKt.getCurrentLogHandler(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1e8:
        p0.invoke(UserDataHandler.getCachedUserDataIfAvailable(..));
        return;
      L_1ec:
        purchasingServiceProvider.getUserData();
        new UserDataHandler$Request(p0, Function0.invoke(..));
        requests.put(PurchasingServiceProvider.getUserData(..), new UserDataHandler$Request(..));
        db0.g(..).addTimeoutToUserDataRequest(PurchasingServiceProvider.getUserData(..));
        return;
        throw requests;
    }

    public void onUserDataResponse(UserDataResponse p0) {
        p0.getClass();
        new UserDataHandler$onUserDataResponse$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_fd:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_226;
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
        if (if-gtz(Enum.compareTo(..))) goto L_226;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_226:
        p0.getRequestId();
        UserDataResponse.getRequestId(..).getClass();
        UserDataHandler.getRequest(UserDataResponse.getRequestId(..));
        if (if-nez(UserDataHandler.getRequest(..))) goto L_234;
        return;
      L_234:
        p0.getRequestStatus();
        if (if-nez(UserDataResponse.getRequestStatus(..))) goto L_23c;
      L_23c:
        -1.ordinal();
      L_244:
        if (if-eq(UserDataResponse$RequestStatus.ordinal(..), 1)) goto L_26b;
        if (if-eq(UserDataResponse$RequestStatus.ordinal(..), 2)) goto L_261;
        if (if-eq(UserDataResponse$RequestStatus.ordinal(..), 3)) goto L_257;
        UserDataHandler.getRequest(..).getOnError();
        UserDataHandler.invokeWithStoreProblem(UserDataHandler$Request.getOnError(..), "Failed to get user data. There was an Amazon store problem.");
        return;
      L_257:
        UserDataHandler$Request.getOnError();
        UserDataHandler.invokeWithStoreProblem(UserDataHandler$Request.getOnError(..), "Failed to get user data. Call is not supported.");
        return;
      L_261:
        UserDataHandler$Request.getOnError();
        UserDataHandler.invokeWithStoreProblem(UserDataHandler$Request.getOnError(..), "Failed to get user data. Make sure sandbox mode is enabled if using App Tester. https://rev.cat/enter-amazon-sandbox");
        return;
      L_26b:
        timestampProvider.getCurrentTimeMillis();
        Long.valueOf(TimestampProvider.getCurrentTimeMillis(..), 1);
        lastUserDataRequestTimestamp = Long.valueOf(..);
        UserDataResponse.getUserData();
        userDataCache = UserDataResponse.getUserData(..);
        UserDataHandler$Request.getOnReceive();
        UserDataResponse.getUserData();
        UserDataResponse.getUserData(..).getClass();
        Function1.invoke(UserDataResponse.getUserData(..));
        return;
        throw UserDataResponse.getUserData(..);
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Exception in onUserDataResponse", UserDataHandler$Request.getOnReceive(..));
        throw UserDataHandler$Request.getOnReceive(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$Companion
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler$Companion {
    private ProductDataHandler$Companion() {
        new Object();
        return;
    }

    public ProductDataHandler$Companion(DefaultConstructorMarker p0) {
        new ProductDataHandler$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$Request
// ============================================================
package com.revenuecat.purchases.amazon.handler;

final class ProductDataHandler$Request {
    private final String marketplace;
    private final Function1 onError;
    private final Function1 onReceive;
    private final List skuList;

    public ProductDataHandler$Request(List p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        skuList = p0;
        marketplace = p1;
        onReceive = p2;
        onError = p3;
        return;
    }

    public static ProductDataHandler$Request copy$default(ProductDataHandler$Request p0, List p1, String p2, Function1 p3, Function1 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(skuList, marketplace, onReceive, onError);
        return ProductDataHandler$Request.copy(..);
    }

    public final List component1() {
        return skuList;
    }

    public final String component2() {
        return marketplace;
    }

    public final Function1 component3() {
        return onReceive;
    }

    public final Function1 component4() {
        return onError;
    }

    public final ProductDataHandler$Request copy(List p0, String p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new ProductDataHandler$Request(p0, p1, p2, p3);
        return new ProductDataHandler$Request(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(skuList, skuList);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(marketplace, marketplace);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(onReceive, onReceive);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(onError, onError);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final String getMarketplace() {
        return marketplace;
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public final List getSkuList() {
        return skuList;
    }

    public int hashCode() {
        skuList.hashCode();
        xp5.f(Object.hashCode(..), marketplace, 31);
        onReceive.hashCode();
        onError.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Request(skuList=");
        new StringBuilder(..).append(skuList);
        new StringBuilder(..).append(", marketplace=");
        new StringBuilder(..).append(marketplace);
        new StringBuilder(..).append(", onReceive=");
        new StringBuilder(..).append(onReceive);
        new StringBuilder(..).append(", onError=");
        new StringBuilder(..).append(onError);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$getProductData$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler$getProductData$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Set $skus$inlined;

    public ProductDataHandler$getProductData$$inlined$log$1(LogIntent p0, Set p1) {
        $intent = p0;
        $skus$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ProductDataHandler$getProductData$$inlined$log$1.invoke();
        return ProductDataHandler$getProductData$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        CollectionsKt.S($skus$inlined, 0, 0, 0, 0, 63);
        sx2.t(v8, 1, "Requesting Amazon products with identifiers: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Map $productData$inlined;

    public ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1(LogIntent p0, Map p1) {
        $intent = p0;
        $productData$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1.invoke();
        return ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Retrieved productData: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2 extends Lambda {
    final LogIntent $intent;

    public ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2.invoke();
        return ProductDataHandler$handleSuccessfulProductDataResponse$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Product data is empty");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$onProductDataResponse$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler$onProductDataResponse$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final ProductDataResponse $response$inlined;

    public ProductDataHandler$onProductDataResponse$$inlined$log$1(LogIntent p0, ProductDataResponse p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ProductDataHandler$onProductDataResponse$$inlined$log$1.invoke();
        return ProductDataHandler$onProductDataResponse$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $response$inlined.getRequestStatus();
        ProductDataResponse$RequestStatus.name();
        sx2.t(v8, 1, "Products request finished with result %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.ProductDataHandler$onProductDataResponse$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class ProductDataHandler$onProductDataResponse$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final ProductDataResponse $response$inlined;

    public ProductDataHandler$onProductDataResponse$$inlined$log$2(LogIntent p0, ProductDataResponse p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ProductDataHandler$onProductDataResponse$$inlined$log$2.invoke();
        return ProductDataHandler$onProductDataResponse$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $response$inlined.getUnavailableSkus();
        sx2.t(v8, 1, "Unavailable products: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseHandler$PurchaseRequest
// ============================================================
package com.revenuecat.purchases.amazon.handler;

final class PurchaseHandler$PurchaseRequest {
    private final Function1 onError;
    private final Function2 onSuccess;
    private final Date startTime;
    private final StoreProduct storeProduct;

    public PurchaseHandler$PurchaseRequest(StoreProduct p0, Date p1, Function2 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        storeProduct = p0;
        startTime = p1;
        onSuccess = p2;
        onError = p3;
        return;
    }

    public static PurchaseHandler$PurchaseRequest copy$default(PurchaseHandler$PurchaseRequest p0, StoreProduct p1, Date p2, Function2 p3, Function1 p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(storeProduct, startTime, onSuccess, onError);
        return PurchaseHandler$PurchaseRequest.copy(..);
    }

    public final StoreProduct component1() {
        return storeProduct;
    }

    public final Date component2() {
        return startTime;
    }

    public final Function2 component3() {
        return onSuccess;
    }

    public final Function1 component4() {
        return onError;
    }

    public final PurchaseHandler$PurchaseRequest copy(StoreProduct p0, Date p1, Function2 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new PurchaseHandler$PurchaseRequest(p0, p1, p2, p3);
        return new PurchaseHandler$PurchaseRequest(..);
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
        Intrinsics.c(startTime, startTime);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(onSuccess, onSuccess);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(onError, onError);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        return 1;
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function2 getOnSuccess() {
        return onSuccess;
    }

    public final Date getStartTime() {
        return startTime;
    }

    public final StoreProduct getStoreProduct() {
        return storeProduct;
    }

    public int hashCode() {
        storeProduct.hashCode();
        startTime.hashCode();
        onSuccess.hashCode();
        onError.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PurchaseRequest(storeProduct=");
        new StringBuilder(..).append(storeProduct);
        new StringBuilder(..).append(", startTime=");
        new StringBuilder(..).append(startTime);
        new StringBuilder(..).append(", onSuccess=");
        new StringBuilder(..).append(onSuccess);
        new StringBuilder(..).append(", onError=");
        new StringBuilder(..).append(onError);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseHandler$createRequestIdResultReceiver$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseHandler$createRequestIdResultReceiver$1 extends ResultReceiver {
    final Function1 $onError;
    final Function2 $onSuccess;
    final StoreProduct $storeProduct;
    final PurchaseHandler this$0;

    public PurchaseHandler$createRequestIdResultReceiver$1(Handler p0, PurchaseHandler p1, StoreProduct p2, Function2 p3, Function1 p4) {
        this$0 = p1;
        $storeProduct = p2;
        $onSuccess = p3;
        $onError = p4;
        new ResultReceiver(p0);
        return;
    }

    public void onReceiveResult(int p0, Bundle p1) {
        if (if-eqz(p1)) goto L_15;
        p1.get("request_id");
      L_15:
      L_16:
        if (if-eqz("request_id")) goto L_1d;
      L_1d:
      L_1e:
        if (if-eqz(0)) goto L_44;
        PurchaseHandler.access$getPurchaseCallbacks$p(this$0);
        PurchaseHandler.access$getDateProvider$p(this$0);
        DateProvider.getNow();
        new PurchaseHandler$PurchaseRequest($storeProduct, DateProvider.getNow(..), $onSuccess, $onError);
        Map.put(0, new PurchaseHandler$PurchaseRequest(..));
        PurchaseHandler.access$getProductTypes$p(this$0);
        $storeProduct.getId();
        $storeProduct.getType();
        Map.put(StoreProduct.getId(..), StoreProduct.getType(..));
      L_44:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "No RequestId coming from ProxyAmazonBillingActivity", PurchaseHandler.access$getPurchaseCallbacks$p(..));
      L_4f:
        return;
      L_51:
        throw LogWrapperKt.getCurrentLogHandler(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseHandler$onPurchaseResponse$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseHandler$onPurchaseResponse$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final PurchaseResponse $response$inlined;

    public PurchaseHandler$onPurchaseResponse$$inlined$log$1(LogIntent p0, PurchaseResponse p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseHandler$onPurchaseResponse$$inlined$log$1.invoke();
        return PurchaseHandler$onPurchaseResponse$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $response$inlined.toJSON();
        PurchaseResponse.toJSON(..).toString(1);
        sx2.t(v8, 1, "Purchase request finished: \n %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseHandler$purchase$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseHandler$purchase$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final StoreProduct $storeProduct$inlined;

    public PurchaseHandler$purchase$$inlined$log$1(LogIntent p0, StoreProduct p1) {
        $intent = p0;
        $storeProduct$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseHandler$purchase$$inlined$log$1.invoke();
        return PurchaseHandler$purchase$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $storeProduct$inlined.getId();
        sx2.t(v8, 1, "Purchasing product: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final PurchaseUpdatesResponse $response$inlined;

    public PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1(LogIntent p0, PurchaseUpdatesResponse p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1.invoke();
        return PurchaseUpdatesHandler$onPurchaseUpdatesResponse$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Retrieved productData: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.UserDataHandler$Companion
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class UserDataHandler$Companion {
    private UserDataHandler$Companion() {
        new Object();
        return;
    }

    public UserDataHandler$Companion(DefaultConstructorMarker p0) {
        new UserDataHandler$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.UserDataHandler$Request
// ============================================================
package com.revenuecat.purchases.amazon.handler;

final class UserDataHandler$Request {
    private final Function1 onError;
    private final Function1 onReceive;

    public UserDataHandler$Request(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        onReceive = p0;
        onError = p1;
        return;
    }

    public static UserDataHandler$Request copy$default(UserDataHandler$Request p0, Function1 p1, Function1 p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(onReceive, onError);
        return UserDataHandler$Request.copy(..);
    }

    public final Function1 component1() {
        return onReceive;
    }

    public final Function1 component2() {
        return onError;
    }

    public final UserDataHandler$Request copy(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new UserDataHandler$Request(p0, p1);
        return new UserDataHandler$Request(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(onReceive, onReceive);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(onError, onError);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Function1 getOnError() {
        return onError;
    }

    public final Function1 getOnReceive() {
        return onReceive;
    }

    public int hashCode() {
        onReceive.hashCode();
        onError.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Request(onReceive=");
        new StringBuilder(..).append(onReceive);
        new StringBuilder(..).append(", onError=");
        new StringBuilder(..).append(onError);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.UserDataHandler$getUserData$lambda$4$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class UserDataHandler$getUserData$lambda$4$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public UserDataHandler$getUserData$lambda$4$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        UserDataHandler$getUserData$lambda$4$$inlined$log$1.invoke();
        return UserDataHandler$getUserData$lambda$4$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Getting User data from cache");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.amazon.handler.UserDataHandler$onUserDataResponse$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.amazon.handler;

public final class UserDataHandler$onUserDataResponse$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final UserDataResponse $response$inlined;

    public UserDataHandler$onUserDataResponse$$inlined$log$1(LogIntent p0, UserDataResponse p1) {
        $intent = p0;
        $response$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        UserDataHandler$onUserDataResponse$$inlined$log$1.invoke();
        return UserDataHandler$onUserDataResponse$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $response$inlined.getRequestStatus();
        UserDataResponse$RequestStatus.name();
        sx2.t(v8, 1, "User data request finished with result %s", new StringBuilder(..));
        return sx2.t(..);
    }

}

