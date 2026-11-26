// Package bundle: com.revenuecat.purchases.simulatedstore (9 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreBillingWrapper
// ============================================================
package com.revenuecat.purchases.simulatedstore;

public final class SimulatedStoreBillingWrapper extends BillingAbstract {
    private final Backend backend;
    private boolean connected;
    private final DeviceCache deviceCache;
    private final AlertDialogHelper dialogHelper;
    private final Handler mainHandler;

    public SimulatedStoreBillingWrapper(DeviceCache p0, Handler p1, PurchasesStateProvider p2, Backend p3, AlertDialogHelper p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingAbstract(p2);
        deviceCache = p0;
        mainHandler = p1;
        backend = p3;
        dialogHelper = p4;
        return;
    }

    public SimulatedStoreBillingWrapper(DeviceCache p0, Handler p1, PurchasesStateProvider p2, Backend p3, AlertDialogHelper p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p5)) goto L_9;
        new DefaultAlertDialogHelper();
      L_9:
        new SimulatedStoreBillingWrapper(p0, p1, p2, p3, new DefaultAlertDialogHelper(..));
        return;
    }

    public static void a(SimulatedStoreBillingWrapper p0) {
        SimulatedStoreBillingWrapper.startConnection$lambda$0(p0);
        return;
    }

    public static final void access$completePurchase(SimulatedStoreBillingWrapper p0, StoreProduct p1, PresentedOfferingContext p2) {
        p0.completePurchase(p1, p2);
        return;
    }

    private final void completePurchase(StoreProduct p0, PresentedOfferingContext p1) {
        new Date();
        new Date(..).getTime();
        new StringBuilder("test_");
        new StringBuilder(..).append(Date.getTime(..), v6);
        new StringBuilder(..).append(95);
        UUID.randomUUID();
        new StringBuilder(..).append(UUID.randomUUID(..));
        new StringBuilder(..).toString();
        p0.getId();
        a.c(StoreProduct.getId(..));
        p0.getType();
        p0.getType();
        if (if-ne(StoreProduct.getType(..), ProductType.SUBS)) goto L_3b;
      L_3b:
      L_3c:
        Boolean.valueOf(0);
        new JSONObject();
        new JSONObject(..).put("orderId", StringBuilder.toString(..));
        p0.getId();
        new JSONObject(..).put("productId", StoreProduct.getId(..));
        new JSONObject(..).put("purchaseTime", Date.getTime(..), v6);
        new JSONObject(..).put("purchaseToken", StringBuilder.toString(..));
        PurchaseState.PURCHASED.ordinal();
        new JSONObject(..).put("purchaseState", Enum.ordinal(..));
        p0.getDefaultOption();
        if (if-eqz(StoreProduct.getDefaultOption(..))) goto L_75;
        StoreProduct.getDefaultOption(..).getId();
      L_72:
      L_75:
      L_77:
        p0.getDefaultOption();
        if (if-eqz(StoreProduct.getDefaultOption(..))) goto L_91;
        StoreProduct.getDefaultOption(..).getId();
        if (if-eqz(SubscriptionOption.getId(..))) goto L_91;
        p0.getId();
        xp5.q(StoreProduct.getId(..), SubscriptionOption.getId(..));
        if (if-nez(xp5.q(..))) goto L_8e;
      L_8e:
      L_91:
        c.c();
      L_96:
        new StoreTransaction(StringBuilder.toString(..), a.c(..), StoreProduct.getType(..), Date.getTime(..), v6, StringBuilder.toString(..), PurchaseState.PURCHASED, Boolean.valueOf(..), 0, new JSONObject(..), p1, 0, PurchaseType.GOOGLE_PURCHASE, 0, SubscriptionOption.getId(..));
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_b0;
        a.c(new StoreTransaction(..));
        BillingAbstract$PurchasesUpdatedListener.onPurchasesUpdated(a.c(..));
      L_b0:
        return;
    }

    private final void showPurchaseDialog(Activity p0, StoreProduct p1, PresentedOfferingContext p2) {
        new StringBuilder("This is a test purchase and should only be used during development. In production, use a Google/Amazon API key from RevenueCat.\n\n");
        new StringBuilder("Product: ");
        p1.getId();
        new StringBuilder(..).append(StoreProduct.getId(..));
        new StringBuilder(..).append(10);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        new StringBuilder("Price: ");
        p1.getPrice();
        StoreProduct.getPrice(..).getFormatted();
        new StringBuilder(..).append(Price.getFormatted(..));
        new StringBuilder(..).append(10);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
        p1.getDefaultOption();
        if (if-eqz(StoreProduct.getDefaultOption(..))) goto L_84;
        StoreProduct.getDefaultOption(..).getPricingPhases();
        Iterable.iterator();
      L_4b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_84;
        Iterable.iterator(..).next();
        new StringBuilder("Phase: ");
        Iterator.next(..).getPrice();
        PricingPhase.getPrice(..).getFormatted();
        new StringBuilder(..).append(Price.getFormatted(..));
        new StringBuilder(..).append(" for ");
        Iterator.next(..).getBillingPeriod();
        PricingPhase.getBillingPeriod(..).getIso8601();
        new StringBuilder(..).append(Period.getIso8601(..));
        new StringBuilder(..).append(10);
        new StringBuilder(..).toString();
        new StringBuilder(..).append(StringBuilder.toString(..));
      L_84:
        new StringBuilder(..).toString();
        new SimulatedStoreBillingWrapper$showPurchaseDialog$1(this, p1, p2);
        new SimulatedStoreBillingWrapper$showPurchaseDialog$2(this);
        new SimulatedStoreBillingWrapper$showPurchaseDialog$3(this);
        dialogHelper.showDialog(p0, "Test Store Purchase", StringBuilder.toString(..), "Test valid purchase", "Test failed purchase", "Cancel", new SimulatedStoreBillingWrapper$showPurchaseDialog$1(..), new SimulatedStoreBillingWrapper$showPurchaseDialog$2(..), new SimulatedStoreBillingWrapper$showPurchaseDialog$3(..));
        return;
    }

    private static final void startConnection$lambda$0(SimulatedStoreBillingWrapper p0) {
        p0.performStartConnection$purchases_defaultsRelease();
        return;
    }

    public void consumeAndSave(boolean p0, StoreTransaction p1, boolean p2, PostReceiptInitiationSource p3) {
        p1.getClass();
        p3.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_24;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: consumeAndSave - no-op for test store");
      L_24:
        return;
    }

    public void endConnection() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: Ending connection");
      L_1e:
        connected = 0;
        return;
    }

    public void findPurchaseInPurchaseHistory(String p0, ProductType p1, String p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_42;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("SimulatedStoreBillingAbstract: findPurchaseInPurchaseHistory for product: ");
        new StringBuilder(..).append(p2);
        new StringBuilder(..).append(" will always fail");
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_42:
        db0.i("No active purchase found for product: ", p2);
        new PurchasesError(PurchasesErrorCode.PurchaseNotAllowedError, db0.i(..));
        p4.invoke(new PurchasesError(..));
        return;
    }

    public void getStorefront(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_24;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: getStorefront - returning US by default");
      L_24:
        p0.invoke("US");
        return;
    }

    public boolean isConnected() {
        return connected;
    }

    public void makePurchaseAsync(Activity p0, String p1, PurchasingData p2, ReplaceProductInfo p3, PresentedOfferingContext p4, Boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3b;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("SimulatedStoreBillingAbstract: makePurchaseAsync for product: ");
        p2.getProductId();
        new StringBuilder(..).append(PurchasingData.getProductId(..));
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_3b:
        if (if-eqz(db0.g(..))) goto L_43;
      L_43:
      L_44:
        if (if-eqz(0)) goto L_4e;
        0.getStoreProduct();
        SimulatedStoreBillingWrapper.showPurchaseDialog(p0, SimulatedStorePurchasingData.getStoreProduct(..), p4);
        return;
      L_4e:
        new StringBuilder("Purchasing data is not a valid SimulatedStorePurchasingData: ");
        p2.getProductId();
        new StringBuilder(..).append(PurchasingData.getProductId(..));
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.ProductNotAvailableForPurchaseError, StringBuilder.toString(..));
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
    }

    public final void performStartConnection$purchases_defaultsRelease() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: Starting connection");
      L_1e:
        connected = 1;
        BillingAbstract.getStateListener();
        if (if-eqz(BillingAbstract.getStateListener(..))) goto L_2a;
        BillingAbstract.getStateListener(..).onConnected();
      L_2a:
        return;
    }

    public void queryAllPurchases(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_27;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: queryAllPurchases - returning empty list");
      L_27:
        p1.invoke(EmptyList.d);
        return;
    }

    public void queryProductDetailsAsync(ProductType p0, Set p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3a;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("SimulatedStoreBillingAbstract: queryProductDetailsAsync for products: ");
        new StringBuilder(..).append(p1);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_3a:
        deviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-nez(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_46;
      L_46:
        new SimulatedStoreBillingWrapper$queryProductDetailsAsync$2(p2, p3);
        backend.getWebBillingProducts("", p1, new SimulatedStoreBillingWrapper$queryProductDetailsAsync$2(..), p3);
        return;
    }

    public void queryPurchases(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_27;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: queryPurchases - returning empty map");
      L_27:
        c.c();
        p1.invoke(c.c(..));
        return;
    }

    public void showInAppMessagesIfNeeded(Activity p0, List p1, Function0 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_27;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "SimulatedStoreBillingAbstract: showInAppMessagesIfNeeded - no-op for test store");
      L_27:
        return;
    }

    public void startConnection(long p0) {
        new l3(28);
        e = this;
        VarHandle.storeStoreFence();
        mainHandler.postDelayed(new l3(..), p0, v5);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreOfferingParser
// ============================================================
package com.revenuecat.purchases.simulatedstore;

public final class SimulatedStoreOfferingParser extends OfferingParser {
    public SimulatedStoreOfferingParser() {
        new SimulatedStoreOfferingParser(0, 1, 0);
        return;
    }

    public SimulatedStoreOfferingParser(Function0 p0) {
        p0.getClass();
        new OfferingParser(p0);
        return;
    }

    public SimulatedStoreOfferingParser(Function0 p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_6;
      L_6:
        new SimulatedStoreOfferingParser(SimulatedStoreOfferingParser$1.INSTANCE);
        return;
    }

    public StoreProduct findMatchingProduct(Map p0, JSONObject p1) {
        p0.getClass();
        p1.getClass();
        p1.getString("platform_product_identifier");
        p0.get(JSONObject.getString(..));
        if (if-eqz(Map.get(..))) goto L_1b;
        CollectionsKt.N(Map.get(..));
        return CollectionsKt.N(..);
      L_1b:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreProductConverter
// ============================================================
package com.revenuecat.purchases.simulatedstore;

public final class SimulatedStoreProductConverter {
    public static final SimulatedStoreProductConverter INSTANCE;

    static <clinit>() {
        new SimulatedStoreProductConverter();
        INSTANCE = new SimulatedStoreProductConverter(..);
        return;
    }

    private SimulatedStoreProductConverter() {
        new Object();
        return;
    }

    public static TestStoreProduct convertToStoreProduct$default(SimulatedStoreProductConverter p0, WebBillingProductResponse p1, Locale p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        p0.convertToStoreProduct(p1, Locale.getDefault(..));
        return SimulatedStoreProductConverter.convertToStoreProduct(..);
    }

    public final TestStoreProduct convertToStoreProduct(WebBillingProductResponse p0, Locale p1) {
        p0.getClass();
        p1.getClass();
        p0.getDefaultPurchaseOptionId();
        p0.getPurchaseOptions();
        if (if-nez(WebBillingProductResponse.getDefaultPurchaseOptionId(..))) goto L_1e;
        Map.keySet();
        CollectionsKt.M(Map.keySet(..));
      L_1e:
        Map.get(CollectionsKt.M(..));
        if (if-eqz(Map.get(..))) goto L_125;
        Map.get(..).getBasePrice();
        if (if-eqz(WebBillingPurchaseOption.getBasePrice(..))) goto L_48;
        Map.get(..).getBasePrice();
        WebBillingPrice.getAmountMicros();
        WebBillingPrice.getCurrency();
        PriceFactory.INSTANCE.createPrice$purchases_defaultsRelease(WebBillingPrice.getAmountMicros(..), v5, WebBillingPrice.getCurrency(..), p1);
      L_48:
        WebBillingPrice.getCurrency(..).getBase();
        if (if-eqz(WebBillingPurchaseOption.getBase(..))) goto L_53;
        WebBillingPurchaseOption.getBase(..).getPrice();
      L_53:
      L_54:
        if (if-eqz(0)) goto L_116;
        WebBillingPurchaseOption.getBase(..).getPrice();
        WebBillingPhase.getPrice(..).getAmountMicros();
        WebBillingPhase.getPrice(..).getCurrency();
        PriceFactory.INSTANCE.createPrice$purchases_defaultsRelease(WebBillingPrice.getAmountMicros(..), v7, WebBillingPrice.getCurrency(..), PriceFactory.createPrice$purchases_defaultsRelease(..));
        WebBillingPurchaseOption.getBase(..).getPeriodDuration();
        if (if-eqz(WebBillingPhase.getPeriodDuration(..))) goto L_79;
        WebBillingPurchaseOption.getBase(..).getPeriodDuration();
        Period.Factory.create(WebBillingPhase.getPeriodDuration(..));
      L_79:
      L_7a:
        WebBillingPrice.getCurrency(..).getTrial();
        if (if-eqz(WebBillingPurchaseOption.getTrial(..))) goto L_85;
        WebBillingPhase.getPeriodDuration();
      L_85:
      L_86:
        if (if-eqz(0)) goto L_b0;
        WebBillingPhase.getPeriodDuration();
        Period.Factory.create(WebBillingPhase.getPeriodDuration(..));
        WebBillingPhase.getCycleCount();
        Integer.valueOf(WebBillingPhase.getCycleCount(..));
        WebBillingPurchaseOption.getBase(..).getPrice();
        WebBillingPhase.getPrice(..).getCurrency();
        PriceFactory.INSTANCE.createPrice$purchases_defaultsRelease(0L, v12, WebBillingPrice.getCurrency(..), PriceFactory.createPrice$purchases_defaultsRelease(..));
        new PricingPhase(Period$Factory.create(..), RecurrenceMode.FINITE_RECURRING, Integer.valueOf(..), PriceFactory.createPrice$purchases_defaultsRelease(..));
      L_b0:
      L_b1:
        WebBillingPrice.getCurrency(..).getIntroPrice();
        if (if-eqz(WebBillingPurchaseOption.getIntroPrice(..))) goto L_bc;
        WebBillingPhase.getPrice();
      L_bc:
      L_bd:
        if (if-eqz(0)) goto L_ee;
        WebBillingPhase.getPeriodDuration();
        if (if-eqz(WebBillingPhase.getPeriodDuration(..))) goto L_ee;
        WebBillingPhase.getPrice();
        WebBillingPhase.getPeriodDuration();
        Period.Factory.create(WebBillingPhase.getPeriodDuration(..));
        WebBillingPhase.getCycleCount();
        Integer.valueOf(WebBillingPhase.getCycleCount(..));
        WebBillingPhase.getPrice(..).getAmountMicros();
        WebBillingPhase.getPrice(..).getCurrency();
        PriceFactory.INSTANCE.createPrice$purchases_defaultsRelease(WebBillingPrice.getAmountMicros(..), 0L, WebBillingPrice.getCurrency(..), PriceFactory.createPrice$purchases_defaultsRelease(..));
        new PricingPhase(Period$Factory.create(..), RecurrenceMode.FINITE_RECURRING, Integer.valueOf(..), PriceFactory.createPrice$purchases_defaultsRelease(..));
      L_ee:
      L_f5:
        p0.getIdentifier();
        p0.getTitle();
        p0.getTitle();
        p0.getDescription();
        if (if-nez(WebBillingProductResponse.getDescription(..))) goto L_10b;
      L_10b:
        new TestStoreProduct(WebBillingProductResponse.getIdentifier(..), WebBillingProductResponse.getTitle(..), WebBillingProductResponse.getTitle(..), "", PriceFactory.createPrice$purchases_defaultsRelease(..), 0, 0, new PricingPhase(..), 0, 256, 0);
        return new TestStoreProduct(..);
      L_116:
        new PurchasesError(PurchasesErrorCode.ProductNotAvailableForPurchaseError, "Base price is required for test subscription products");
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
      L_125:
        new StringBuilder("No purchase option found for product ");
        p0.getIdentifier();
        new StringBuilder(..).append(WebBillingProductResponse.getIdentifier(..));
        new StringBuilder(..).toString();
        new PurchasesError(PurchasesErrorCode.ProductNotAvailableForPurchaseError, StringBuilder.toString(..));
        new PurchasesException(new PurchasesError(..));
        throw new PurchasesException(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStorePurchasingData
// ============================================================
package com.revenuecat.purchases.simulatedstore;

public final class SimulatedStorePurchasingData {
    private final String productId;
    private final ProductType productType;
    private final StoreProduct storeProduct;

    public SimulatedStorePurchasingData(String p0, ProductType p1, StoreProduct p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        productId = p0;
        productType = p1;
        storeProduct = p2;
        return;
    }

    public static SimulatedStorePurchasingData copy$default(SimulatedStorePurchasingData p0, String p1, ProductType p2, StoreProduct p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(productId, productType, storeProduct);
        return SimulatedStorePurchasingData.copy(..);
    }

    public final String component1() {
        return productId;
    }

    public final ProductType component2() {
        return productType;
    }

    public final StoreProduct component3() {
        return storeProduct;
    }

    public final SimulatedStorePurchasingData copy(String p0, ProductType p1, StoreProduct p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new SimulatedStorePurchasingData(p0, p1, p2);
        return new SimulatedStorePurchasingData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productId, productId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(productType, productType)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(storeProduct, storeProduct);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        return 1;
    }

    public String getProductId() {
        return productId;
    }

    public ProductType getProductType() {
        return productType;
    }

    public final StoreProduct getStoreProduct() {
        return storeProduct;
    }

    public int hashCode() {
        productId.hashCode();
        productType.hashCode();
        storeProduct.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SimulatedStorePurchasingData(productId=");
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(", productType=");
        new StringBuilder(..).append(productType);
        new StringBuilder(..).append(", storeProduct=");
        new StringBuilder(..).append(storeProduct);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreBillingWrapper$queryProductDetailsAsync$2
// ============================================================
package com.revenuecat.purchases.simulatedstore;

final class SimulatedStoreBillingWrapper$queryProductDetailsAsync$2 extends Lambda {
    final Function1 $onError;
    final Function1 $onReceive;

    public SimulatedStoreBillingWrapper$queryProductDetailsAsync$2(Function1 p0, Function1 p1) {
        $onReceive = p0;
        $onError = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        SimulatedStoreBillingWrapper$queryProductDetailsAsync$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(WebBillingProductsResponse p0) {
        p0.getClass();
        p0.getProductDetails();
        ok0.p(WebBillingProductsResponse.getProductDetails(..), 10);
        new ArrayList(ok0.p(..));
        Iterable.iterator();
      L_16:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_30;
        Iterable.iterator(..).next();
        SimulatedStoreProductConverter.convertToStoreProduct$default(SimulatedStoreProductConverter.INSTANCE, Iterator.next(..), 0, 2, 0);
        new ArrayList(..).add(SimulatedStoreProductConverter.convertToStoreProduct$default(..));
      L_30:
        $onReceive.invoke(new ArrayList(..));
        return;
      L_36:
        $onReceive.getError();
        $onError.invoke(PurchasesException.getError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreBillingWrapper$showPurchaseDialog$1
// ============================================================
package com.revenuecat.purchases.simulatedstore;

final class SimulatedStoreBillingWrapper$showPurchaseDialog$1 extends Lambda {
    final PresentedOfferingContext $presentedOfferingContext;
    final StoreProduct $product;
    final SimulatedStoreBillingWrapper this$0;

    public SimulatedStoreBillingWrapper$showPurchaseDialog$1(SimulatedStoreBillingWrapper p0, StoreProduct p1, PresentedOfferingContext p2) {
        this$0 = p0;
        $product = p1;
        $presentedOfferingContext = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SimulatedStoreBillingWrapper$showPurchaseDialog$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "[Test store] Performing test purchase. This purchase won't appear in production.");
      L_1e:
        SimulatedStoreBillingWrapper.access$completePurchase(this$0, $product, $presentedOfferingContext);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreBillingWrapper$showPurchaseDialog$2
// ============================================================
package com.revenuecat.purchases.simulatedstore;

final class SimulatedStoreBillingWrapper$showPurchaseDialog$2 extends Lambda {
    final SimulatedStoreBillingWrapper this$0;

    public SimulatedStoreBillingWrapper$showPurchaseDialog$2(SimulatedStoreBillingWrapper p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SimulatedStoreBillingWrapper$showPurchaseDialog$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "[Test store] Purchase failure simulated successfully in Test Store.");
      L_1e:
        this$0.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_32;
        new PurchasesError(PurchasesErrorCode.TestStoreSimulatedPurchaseError, "Simulated error successfully.");
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(new PurchasesError(..));
      L_32:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreBillingWrapper$showPurchaseDialog$3
// ============================================================
package com.revenuecat.purchases.simulatedstore;

final class SimulatedStoreBillingWrapper$showPurchaseDialog$3 extends Lambda {
    final SimulatedStoreBillingWrapper this$0;

    public SimulatedStoreBillingWrapper$showPurchaseDialog$3(SimulatedStoreBillingWrapper p0) {
        this$0 = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        SimulatedStoreBillingWrapper$showPurchaseDialog$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        this$0.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_14;
        new PurchasesError(PurchasesErrorCode.PurchaseCancelledError, "Purchase cancelled by user");
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(new PurchasesError(..));
      L_14:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.simulatedstore.SimulatedStoreOfferingParser$1
// ============================================================
package com.revenuecat.purchases.simulatedstore;

final class SimulatedStoreOfferingParser$1 extends Lambda {
    public static final SimulatedStoreOfferingParser$1 INSTANCE;

    static <clinit>() {
        new SimulatedStoreOfferingParser$1();
        INSTANCE = new SimulatedStoreOfferingParser$1(..);
        return;
    }

    public SimulatedStoreOfferingParser$1() {
        new Lambda(0);
        return;
    }

    public final Boolean invoke() {
        return Boolean.TRUE;
    }

    public Object invoke() {
        SimulatedStoreOfferingParser$1.invoke();
        return SimulatedStoreOfferingParser$1.invoke(..);
    }

}

