// Package bundle: com.revenuecat.purchases.common.offlineentitlements (15 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineCustomerInfoCalculator
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class OfflineCustomerInfoCalculator {
    private final AppConfig appConfig;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTracker;
    private final PurchasedProductsFetcher purchasedProductsFetcher;

    public OfflineCustomerInfoCalculator(PurchasedProductsFetcher p0, AppConfig p1, DiagnosticsTracker p2, DateProvider p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Object();
        purchasedProductsFetcher = p0;
        appConfig = p1;
        diagnosticsTracker = p2;
        dateProvider = p3;
        return;
    }

    public OfflineCustomerInfoCalculator(PurchasedProductsFetcher p0, AppConfig p1, DiagnosticsTracker p2, DateProvider p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new OfflineCustomerInfoCalculator(p0, p1, p2, new DefaultDateProvider(..));
        return;
    }

    public static final CustomerInfo access$buildCustomerInfoUsingListOfPurchases(OfflineCustomerInfoCalculator p0, String p1, List p2) {
        p0.buildCustomerInfoUsingListOfPurchases(p1, p2);
        return OfflineCustomerInfoCalculator.buildCustomerInfoUsingListOfPurchases(..);
    }

    public static final DiagnosticsTracker access$getDiagnosticsTracker$p(OfflineCustomerInfoCalculator p0) {
        return diagnosticsTracker;
    }

    private final CustomerInfo buildCustomerInfoUsingListOfPurchases(String p0, List p1) {
        new JSONObject();
        dateProvider.getNow();
        Iso8601Utils.format(DateProvider.getNow(..));
        new JSONObject(..).put("request_date", Iso8601Utils.format(..));
        DateProvider.getNow(..).getTime();
        new JSONObject(..).put("request_date_ms", Date.getTime(..), v5);
        new JSONObject();
        new JSONObject(..).put("original_app_user_id", p0);
        new JSONObject(..).put("original_application_version", "1.0");
        OfflineCustomerInfoCalculator.generateEntitlementsResponse(p1);
        new JSONObject(..).put("entitlements", OfflineCustomerInfoCalculator.generateEntitlementsResponse(..));
        new JSONObject(..).put("first_seen", Iso8601Utils.format(..));
        OfflineCustomerInfoCalculator.calculateOriginalPurchaseDate(p1);
        new JSONObject(..).put("original_purchase_date", OfflineCustomerInfoCalculator.calculateOriginalPurchaseDate(..));
        new JSONObject();
        new JSONObject(..).put("non_subscriptions", new JSONObject(..));
        OfflineCustomerInfoCalculator.generateSubscriptions(p1);
        new JSONObject(..).put("subscriptions", OfflineCustomerInfoCalculator.generateSubscriptions(..));
        OfflineCustomerInfoCalculator.determineManagementURL();
        new JSONObject(..).put("management_url", OfflineCustomerInfoCalculator.determineManagementURL(..));
        new JSONObject(..).put("subscriber", new JSONObject(..));
        CustomerInfoFactory.INSTANCE.buildCustomerInfo(new JSONObject(..), DateProvider.getNow(..), VerificationResult.VERIFIED_ON_DEVICE, CustomerInfoOriginalSource.OFFLINE_ENTITLEMENTS, 0);
        return CustomerInfoFactory.buildCustomerInfo(..);
    }

    private final String calculateOriginalPurchaseDate(List p0) {
        p0.iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_d;
      L_d:
        Iterable.iterator(..).next();
        Iterator.next(..).getStoreTransaction();
        StoreTransaction.getPurchaseTime();
        Long.valueOf(StoreTransaction.getPurchaseTime(..), v2);
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Iterable.iterator(..).next();
        Iterator.next(..).getStoreTransaction();
        StoreTransaction.getPurchaseTime();
        Long.valueOf(StoreTransaction.getPurchaseTime(..), v2);
        Long.valueOf(..).compareTo(Long.valueOf(..));
        if (if-lez(Comparable.compareTo(..))) goto L_1f;
      L_3f:
        if (if-eqz(Long.valueOf(..))) goto L_52;
        Long.valueOf(..).longValue();
        new Date(Long.longValue(..), Long.valueOf(..));
        nj2.b(new Date(..), 0, nj2.a);
        return nj2.b(..);
      L_52:
        return nj2.a;
    }

    private final Object determineManagementURL() {
        appConfig.getStore();
        AppConfig.getStore(..).getManagementUrl$purchases_defaultsRelease();
        if (if-nez(Store.getManagementUrl$purchases_defaultsRelease(..))) goto L_11;
        JSONObject.NULL.getClass();
      L_11:
        return JSONObject.NULL;
    }

    private final JSONObject generateEntitlementsResponse(List p0) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_41;
        Iterable.iterator(..).next();
        Iterator.next(..).getEntitlements();
        ok0.p(PurchasedProduct.getEntitlements(..), 10);
        new ArrayList(ok0.p(..));
        PurchasedProduct.getEntitlements(..).iterator();
      L_28:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        new Pair(Iterator.next(..), Iterator.next(..));
        new ArrayList(..).add(new Pair(..));
      L_3d:
        sk0.t(new ArrayList(..), new ArrayList(..));
      L_41:
        new LinkedHashMap();
        new ArrayList(..).iterator();
      L_4a:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_72;
        ArrayList.iterator(..).next();
        new LinkedHashMap(..).get(d);
        if (if-nez(LinkedHashMap.get(..))) goto L_68;
        new ArrayList();
        new LinkedHashMap(..).put(d, new ArrayList(..));
      L_68:
        new ArrayList(..).add(e);
      L_72:
        new LinkedHashMap(..).size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        new LinkedHashMap(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_89:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_f8;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        Map$Entry.getValue(..).iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_ab;
      L_ab:
        Iterable.iterator(..).next();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_b6;
      L_b6:
        Iterator.next(..).getExpiresDate();
        if (if-eqz(PurchasedProduct.getExpiresDate(..))) goto L_c9;
        PurchasedProduct.getExpiresDate(..).getTime();
      L_c9:
      L_ca:
        Iterable.iterator(..).next();
        Iterator.next(..).getExpiresDate();
        if (if-eqz(PurchasedProduct.getExpiresDate(..))) goto L_dc;
        PurchasedProduct.getExpiresDate(..).getTime();
      L_dc:
      L_dd:
        if (if-gez(v11)) goto L_e3;
      L_e3:
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_ca;
      L_e9:
        if (if-nez(Iterator.next(..))) goto L_f4;
        CollectionsKt.N(Map$Entry.getValue(..));
      L_f4:
        new LinkedHashMap(..).put(Map$Entry.getKey(..), CollectionsKt.N(..));
      L_f8:
        new JSONObject();
        new LinkedHashMap(..).entrySet();
        LinkedHashMap.entrySet(..).iterator();
      L_105:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_161;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new JSONObject();
        Map$Entry.getValue(..).getExpiresDate();
        if (if-eqz(PurchasedProduct.getExpiresDate(..))) goto L_12d;
        Iso8601Utils.format(PurchasedProduct.getExpiresDate(..));
      L_12d:
      L_12e:
        new JSONObject(..).put("expires_date", CollectionsKt.N(..));
        Map$Entry.getValue(..).getProductIdentifier();
        new JSONObject(..).put("product_identifier", PurchasedProduct.getProductIdentifier(..));
        Map$Entry.getValue(..).getStoreTransaction();
        StoreTransaction.getPurchaseTime();
        new Date(StoreTransaction.getPurchaseTime(..), v6);
        Iso8601Utils.format(new Date(..));
        new JSONObject(..).put("purchase_date", Iso8601Utils.format(..));
        Map$Entry.getValue(..).getBasePlanId();
        if (if-eqz(PurchasedProduct.getBasePlanId(..))) goto L_15d;
        new JSONObject(..).put("product_plan_identifier", PurchasedProduct.getBasePlanId(..));
      L_15d:
        new JSONObject(..).put(Map$Entry.getKey(..), new JSONObject(..));
      L_161:
        return new JSONObject(..);
    }

    private final JSONObject generateSubscriptions(List p0) {
        new JSONObject();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_9f;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIdentifier();
        new JSONObject();
        new JSONObject(..).put("billing_issues_detected_at", JSONObject.NULL);
        new JSONObject(..).put("is_sandbox", 0);
        Iterator.next(..).getStoreTransaction();
        StoreTransaction.getPurchaseTime();
        new Date(StoreTransaction.getPurchaseTime(..), v7);
        Iso8601Utils.format(new Date(..));
        new JSONObject(..).put("original_purchase_date", Iso8601Utils.format(..));
        Iso8601Utils.format(new Date(..));
        new JSONObject(..).put("purchase_date", Iso8601Utils.format(..));
        appConfig.getStore();
        AppConfig.getStore(..).name();
        Enum.name(..).toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new JSONObject(..).put("store", String.toLowerCase(..));
        new JSONObject(..).put("unsubscribe_detected_at", JSONObject.NULL);
        Iterator.next(..).getBasePlanId();
        new JSONObject(..).put("product_plan_identifier", PurchasedProduct.getBasePlanId(..));
        Iterator.next(..).getExpiresDate();
        if (if-eqz(PurchasedProduct.getExpiresDate(..))) goto L_7e;
        Iso8601Utils.format(PurchasedProduct.getExpiresDate(..));
        if (if-nez(Iso8601Utils.format(..))) goto L_7d;
      L_7d:
      L_7e:
        new JSONObject(..).put("expires_date", Iso8601Utils.format(..));
        OfflineCustomerInfoCalculator.determineManagementURL();
        new JSONObject(..).put("management_url", OfflineCustomerInfoCalculator.determineManagementURL(..));
        "NORMAL".toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        new JSONObject(..).put("period_type", String.toLowerCase(..));
        new JSONObject(..).put(PurchasedProduct.getProductIdentifier(..), new JSONObject(..));
      L_9f:
        return new JSONObject(..);
    }

    public final void computeOfflineCustomerInfo(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1(this, p2, p0, p1);
        new OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2(this, p2);
        purchasedProductsFetcher.queryActiveProducts(p0, new OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1(..), new OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineEntitlementsManager
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class OfflineEntitlementsManager {
    private CustomerInfo _offlineCustomerInfo;
    private final AppConfig appConfig;
    private final Backend backend;
    private final DeviceCache deviceCache;
    private final DiagnosticsTracker diagnosticsTracker;
    private final OfflineCustomerInfoCalculator offlineCustomerInfoCalculator;
    private final Map offlineCustomerInfoCallbackCache;

    public OfflineEntitlementsManager(Backend p0, OfflineCustomerInfoCalculator p1, DeviceCache p2, AppConfig p3, DiagnosticsTracker p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        backend = p0;
        offlineCustomerInfoCalculator = p1;
        deviceCache = p2;
        appConfig = p3;
        diagnosticsTracker = p4;
        new LinkedHashMap();
        offlineCustomerInfoCallbackCache = new LinkedHashMap(..);
        return;
    }

    public static final DeviceCache access$getDeviceCache$p(OfflineEntitlementsManager p0) {
        return deviceCache;
    }

    public static final DiagnosticsTracker access$getDiagnosticsTracker$p(OfflineEntitlementsManager p0) {
        return diagnosticsTracker;
    }

    public static final Map access$getOfflineCustomerInfoCallbackCache$p(OfflineEntitlementsManager p0) {
        return offlineCustomerInfoCallbackCache;
    }

    public static final void access$set_offlineCustomerInfo$p(OfflineEntitlementsManager p0, CustomerInfo p1) {
        _offlineCustomerInfo = p1;
        return;
    }

    private final boolean isOfflineEntitlementsEnabled() {
        appConfig.getFinishTransactions();
        if (if-eqz(AppConfig.getFinishTransactions(..))) goto L_24;
        appConfig.getEnableOfflineEntitlements();
        if (if-eqz(AppConfig.getEnableOfflineEntitlements(..))) goto L_24;
        appConfig.getCustomEntitlementComputation();
        if (if-nez(AppConfig.getCustomEntitlementComputation(..))) goto L_24;
        appConfig.getStore();
        if (if-eq(AppConfig.getStore(..), Store.TEST_STORE)) goto L_24;
        return 1;
      L_24:
        return 0;
    }

    public static void updateProductEntitlementMappingCacheIfStale$default(OfflineEntitlementsManager p0, Function1 p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        p0.updateProductEntitlementMappingCacheIfStale(0);
        return;
    }

    public final void calculateAndCacheOfflineCustomerInfo(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        appConfig.getEnableOfflineEntitlements();
        if (if-nez(AppConfig.getEnableOfflineEntitlements(..))) goto L_20;
        new PurchasesError(PurchasesErrorCode.UnsupportedError, "Offline entitlements not enabled in this version.");
        p2.invoke(new PurchasesError(..));
        return;
      L_20:
        offlineCustomerInfoCallbackCache.containsKey(PurchasesErrorCode.UnsupportedError);
        offlineCustomerInfoCallbackCache.get(PurchasesErrorCode.UnsupportedError);
        if (if-nez(Map.get(..))) goto L_36;
      L_36:
        new Pair("Offline entitlements not enabled in this version.", p2);
        a.c(new Pair(..));
        CollectionsKt.Z(a.c(..), EmptyList.d);
        offlineCustomerInfoCallbackCache.put(PurchasesErrorCode.UnsupportedError, CollectionsKt.Z(..));
        if (if-eqz(Map.containsKey(..))) goto L_80;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_7e;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Arrays.copyOf(v6, 1);
        String.format("Already calculating offline customer info for %s.", Arrays.copyOf(..));
        LogHandler.d(StringBuilder.toString(..), String.format(..));
      L_7e:
        return;
      L_80:
        new OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2(new PurchasesError(..), String.format(..));
        new OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3(new PurchasesError(..), String.format(..));
        offlineCustomerInfoCalculator.computeOfflineCustomerInfo(String.format(..), new OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2(..), new OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3(..));
        return;
      L_91:
        throw String.format(..);
    }

    public final CustomerInfo getOfflineCustomerInfo() {
        return _offlineCustomerInfo;
    }

    public final void resetOfflineCustomerInfoCache() {
        if (if-eqz(_offlineCustomerInfo)) goto L_34;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_31;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.d(StringBuilder.toString(..), "Resetting offline customer info cache.");
      L_31:
        _offlineCustomerInfo = 0;
      L_34:
        return;
      L_36:
        throw 0;
    }

    public final boolean shouldCalculateOfflineCustomerInfoInGetCustomerInfoRequest(boolean p0, String p1) {
        p1.getClass();
        if (if-eqz(p0)) goto L_15;
        OfflineEntitlementsManager.isOfflineEntitlementsEnabled();
        if (if-eqz(OfflineEntitlementsManager.isOfflineEntitlementsEnabled(..))) goto L_15;
        deviceCache.getCachedCustomerInfo$purchases_defaultsRelease(p1);
        if (if-nez(DeviceCache.getCachedCustomerInfo$purchases_defaultsRelease(..))) goto L_15;
        return 1;
      L_15:
        return 0;
    }

    public final boolean shouldCalculateOfflineCustomerInfoInPostReceipt(boolean p0) {
        if (if-eqz(p0)) goto L_a;
        OfflineEntitlementsManager.isOfflineEntitlementsEnabled();
        if (if-eqz(OfflineEntitlementsManager.isOfflineEntitlementsEnabled(..))) goto L_a;
        return 1;
      L_a:
        return 0;
    }

    public final void updateProductEntitlementMappingCacheIfStale(Function1 p0) {
        OfflineEntitlementsManager.isOfflineEntitlementsEnabled();
        if (if-eqz(OfflineEntitlementsManager.isOfflineEntitlementsEnabled(..))) goto L_3c;
        deviceCache.isProductEntitlementMappingCacheStale$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.isProductEntitlementMappingCacheStale$purchases_defaultsRelease(..))) goto L_3c;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2c;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Product entitlement mappings are stale. Updating.");
      L_2c:
        new OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2(this, p0);
        new OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3(p0);
        backend.getProductEntitlementMapping(new OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2(..), new OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3(..));
        return;
      L_3c:
        if (if-eqz(p0)) goto L_42;
        p0.invoke(0);
      L_42:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineEntitlementsManagerKt
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class OfflineEntitlementsManagerKt {
}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.ProductEntitlementMapping
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class ProductEntitlementMapping {
    private static final String BASE_PLAN_ID_KEY = "base_plan_id";
    public static final ProductEntitlementMapping$Companion Companion = null;
    private static final String ENTITLEMENTS_KEY = "entitlements";
    private static final String PRODUCT_ENTITLEMENT_MAPPING_KEY = "product_entitlement_mapping";
    private static final String PRODUCT_ID_KEY = "product_identifier";
    private final boolean loadedFromCache;
    private final Map mappings;
    private final HTTPResponseOriginalSource originalSource;

    static <clinit>() {
        new ProductEntitlementMapping$Companion(0);
        Companion = new ProductEntitlementMapping$Companion(..);
        return;
    }

    public ProductEntitlementMapping(Map p0, HTTPResponseOriginalSource p1, boolean p2) {
        p0.getClass();
        new Object();
        mappings = p0;
        originalSource = p1;
        loadedFromCache = p2;
        return;
    }

    public ProductEntitlementMapping(Map p0, HTTPResponseOriginalSource p1, boolean p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        if (if-eqz(p3)) goto L_a;
      L_a:
        new ProductEntitlementMapping(p0, 0, 0);
        return;
    }

    public static ProductEntitlementMapping copy$default(ProductEntitlementMapping p0, Map p1, HTTPResponseOriginalSource p2, boolean p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(mappings, originalSource, loadedFromCache);
        return ProductEntitlementMapping.copy(..);
    }

    public final Map component1() {
        return mappings;
    }

    public final HTTPResponseOriginalSource component2() {
        return originalSource;
    }

    public final boolean component3() {
        return loadedFromCache;
    }

    public final ProductEntitlementMapping copy(Map p0, HTTPResponseOriginalSource p1, boolean p2) {
        p0.getClass();
        new ProductEntitlementMapping(p0, p1, p2);
        return new ProductEntitlementMapping(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(mappings, mappings);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(originalSource, originalSource)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(loadedFromCache, loadedFromCache)) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final boolean getLoadedFromCache() {
        return loadedFromCache;
    }

    public final Map getMappings() {
        return mappings;
    }

    public final HTTPResponseOriginalSource getOriginalSource() {
        return originalSource;
    }

    public int hashCode() {
        mappings.hashCode();
        if (if-nez(originalSource)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        Boolean.hashCode(loadedFromCache);
        return Boolean.hashCode(..);
    }

    public final JSONObject toJson$purchases_defaultsRelease() {
        new JSONObject();
        mappings.size();
        um3.a(Map.size(..));
        new LinkedHashMap(um3.a(..));
        mappings.entrySet();
        Map.entrySet(..).iterator();
      L_1e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5f;
        Iterable.iterator(..).next();
        Iterator.next(..).getKey();
        Iterator.next(..).getValue();
        new JSONObject();
        Map$Entry.getValue(..).getProductIdentifier();
        new JSONObject(..).put("product_identifier", ProductEntitlementMapping$Mapping.getProductIdentifier(..));
        Map$Entry.getValue(..).getBasePlanId();
        if (if-eqz(ProductEntitlementMapping$Mapping.getBasePlanId(..))) goto L_4d;
        new JSONObject(..).put("base_plan_id", ProductEntitlementMapping$Mapping.getBasePlanId(..));
      L_4d:
        Map$Entry.getValue(..).getEntitlements();
        new JSONArray(ProductEntitlementMapping$Mapping.getEntitlements(..));
        new JSONObject(..).put("entitlements", new JSONArray(..));
        new LinkedHashMap(..).put(Map$Entry.getKey(..), new JSONObject(..));
      L_5f:
        new JSONObject(new LinkedHashMap(..));
        new JSONObject(..).put("product_entitlement_mapping", new JSONObject(..));
        return new JSONObject(..);
    }

    public String toString() {
        new StringBuilder("ProductEntitlementMapping(mappings=");
        new StringBuilder(..).append(mappings);
        new StringBuilder(..).append(", originalSource=");
        new StringBuilder(..).append(originalSource);
        new StringBuilder(..).append(", loadedFromCache=");
        sx2.s(new StringBuilder(..), loadedFromCache, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.PurchasedProduct
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class PurchasedProduct {
    private final String basePlanId;
    private final List entitlements;
    private final Date expiresDate;
    private final String productIdentifier;
    private final StoreTransaction storeTransaction;

    public PurchasedProduct(String p0, String p1, StoreTransaction p2, List p3, Date p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new Object();
        productIdentifier = p0;
        basePlanId = p1;
        storeTransaction = p2;
        entitlements = p3;
        expiresDate = p4;
        return;
    }

    public static PurchasedProduct copy$default(PurchasedProduct p0, String p1, String p2, StoreTransaction p3, List p4, Date p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_c;
      L_c:
        if (if-eqz(p7)) goto L_12;
      L_12:
        if (if-eqz(p7)) goto L_18;
      L_18:
        if (if-eqz(p6)) goto L_1e;
      L_1e:
        p0.copy(productIdentifier, basePlanId, storeTransaction, entitlements, expiresDate);
        return PurchasedProduct.copy(..);
    }

    public final String component1() {
        return productIdentifier;
    }

    public final String component2() {
        return basePlanId;
    }

    public final StoreTransaction component3() {
        return storeTransaction;
    }

    public final List component4() {
        return entitlements;
    }

    public final Date component5() {
        return expiresDate;
    }

    public final PurchasedProduct copy(String p0, String p1, StoreTransaction p2, List p3, Date p4) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new PurchasedProduct(p0, p1, p2, p3, p4);
        return new PurchasedProduct(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productIdentifier, productIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(basePlanId, basePlanId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(storeTransaction, storeTransaction);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(entitlements, entitlements);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(expiresDate, expiresDate);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final String getBasePlanId() {
        return basePlanId;
    }

    public final List getEntitlements() {
        return entitlements;
    }

    public final Date getExpiresDate() {
        return expiresDate;
    }

    public final String getProductIdentifier() {
        return productIdentifier;
    }

    public final StoreTransaction getStoreTransaction() {
        return storeTransaction;
    }

    public int hashCode() {
        productIdentifier.hashCode();
        if (if-nez(basePlanId)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        storeTransaction.hashCode();
        xp5.d(StoreTransaction.hashCode(..), 31, entitlements);
        if (if-nez(expiresDate)) goto L_29;
      L_29:
        expiresDate.hashCode();
      L_2d:
        return xp5.d(..);
    }

    public String toString() {
        new StringBuilder("PurchasedProduct(productIdentifier=");
        new StringBuilder(..).append(productIdentifier);
        new StringBuilder(..).append(", basePlanId=");
        new StringBuilder(..).append(basePlanId);
        new StringBuilder(..).append(", storeTransaction=");
        new StringBuilder(..).append(storeTransaction);
        new StringBuilder(..).append(", entitlements=");
        new StringBuilder(..).append(entitlements);
        new StringBuilder(..).append(", expiresDate=");
        new StringBuilder(..).append(expiresDate);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.PurchasedProductsFetcher
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class PurchasedProductsFetcher {
    private final BillingAbstract billing;
    private final DateProvider dateProvider;
    private final DeviceCache deviceCache;

    public PurchasedProductsFetcher(DeviceCache p0, BillingAbstract p1, DateProvider p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        deviceCache = p0;
        billing = p1;
        dateProvider = p2;
        return;
    }

    public PurchasedProductsFetcher(DeviceCache p0, BillingAbstract p1, DateProvider p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_9;
        new DefaultDateProvider();
      L_9:
        new PurchasedProductsFetcher(p0, p1, new DefaultDateProvider(..));
        return;
    }

    public static final List access$createPurchasedProducts(PurchasedProductsFetcher p0, StoreTransaction p1, ProductEntitlementMapping p2) {
        p0.createPurchasedProducts(p1, p2);
        return PurchasedProductsFetcher.createPurchasedProducts(..);
    }

    private final List createPurchasedProducts(StoreTransaction p0, ProductEntitlementMapping p1) {
        PurchasedProductsFetcher.getExpirationDate(p0);
        p0.getProductIds();
        ok0.p(StoreTransaction.getProductIds(..), 10);
        new ArrayList(ok0.p(..));
        StoreTransaction.getProductIds(..).iterator();
      L_17:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        p1.getMappings();
        Map.get(Iterator.next(..));
        if (if-eqz(Map.get(..))) goto L_38;
        Map.get(..).getBasePlanId();
      L_38:
      L_39:
        if (if-eqz(Map.get(..))) goto L_46;
        Map.get(..).getEntitlements();
        if (if-nez(ProductEntitlementMapping$Mapping.getEntitlements(..))) goto L_42;
      L_42:
      L_46:
      L_49:
        new PurchasedProduct(Iterator.next(..), EmptyList.d, p0, ProductEntitlementMapping$Mapping.getEntitlements(..), PurchasedProductsFetcher.getExpirationDate(..));
        new ArrayList(..).add(new PurchasedProduct(..));
      L_51:
        return new ArrayList(..);
    }

    private final Date getExpirationDate(StoreTransaction p0) {
        p0.getType();
        StoreTransaction.getType(..).ordinal();
        if (if-ne(Enum.ordinal(..), 1)) goto L_23;
        dateProvider.getNow();
        DateProvider.getNow(..).getTime();
        new Date(Date.getTime(..), v1);
        return new Date(..);
      L_23:
        return 0;
    }

    public final void queryActiveProducts(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        deviceCache.getProductEntitlementMapping$purchases_defaultsRelease();
        if (if-nez(DeviceCache.getProductEntitlementMapping$purchases_defaultsRelease(..))) goto L_1e;
        new PurchasesError(PurchasesErrorCode.CustomerInfoError, "Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation.");
        p2.invoke(new PurchasesError(..));
        return;
      L_1e:
        new PurchasedProductsFetcher$queryActiveProducts$1("Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation.", new PurchasesError(..), DeviceCache.getProductEntitlementMapping$purchases_defaultsRelease(..));
        billing.queryPurchases(PurchasesErrorCode.CustomerInfoError, new PurchasedProductsFetcher$queryActiveProducts$1(..), p2);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1 extends Lambda {
    final String $appUserID;
    final Function1 $onError;
    final Function1 $onSuccess;
    final OfflineCustomerInfoCalculator this$0;

    public OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1(OfflineCustomerInfoCalculator p0, Function1 p1, String p2, Function1 p3) {
        this$0 = p0;
        $onError = p1;
        $appUserID = p2;
        $onSuccess = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        if (if-eqz(p0)) goto L_c;
        p0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_c;
      L_c:
        p0.iterator();
      L_10:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5b;
        Iterable.iterator(..).next();
        Iterator.next(..).getStoreTransaction();
        StoreTransaction.getType();
        if (if-ne(StoreTransaction.getType(..), ProductType.INAPP)) goto L_10;
        new PurchasesError(PurchasesErrorCode.UnsupportedError, "Offline entitlements are not supported for one time purchases. Found one time purchases. See for more info: https://rev.cat/offline-entitlements");
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error computing offline CustomerInfo. Will return original error. Creation error: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        OfflineCustomerInfoCalculator.access$getDiagnosticsTracker$p(this$0);
        if (if-eqz(OfflineCustomerInfoCalculator.access$getDiagnosticsTracker$p(..))) goto L_55;
        DiagnosticsTracker.trackErrorEnteringOfflineEntitlementsMode(new PurchasesError(..));
      L_55:
        $onError.invoke(new PurchasesError(..));
        return;
      L_5b:
        OfflineCustomerInfoCalculator.access$buildCustomerInfoUsingListOfPurchases(this$0, $appUserID, new PurchasesError(..));
        $onSuccess.invoke(OfflineCustomerInfoCalculator.access$buildCustomerInfoUsingListOfPurchases(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2 extends Lambda {
    final Function1 $onError;
    final OfflineCustomerInfoCalculator this$0;

    public OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2(OfflineCustomerInfoCalculator p0, Function1 p1) {
        this$0 = p0;
        $onError = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfflineCustomerInfoCalculator$computeOfflineCustomerInfo$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error computing offline CustomerInfo. Will return original error. Creation error: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        OfflineCustomerInfoCalculator.access$getDiagnosticsTracker$p(this$0);
        if (if-eqz(OfflineCustomerInfoCalculator.access$getDiagnosticsTracker$p(..))) goto L_27;
        DiagnosticsTracker.trackErrorEnteringOfflineEntitlementsMode(p0);
      L_27:
        $onError.invoke(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2 extends Lambda {
    final String $appUserId;
    final OfflineEntitlementsManager this$0;

    public OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2(OfflineEntitlementsManager p0, String p1) {
        this$0 = p0;
        $appUserId = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(CustomerInfo p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_34;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Using offline computed customer info. In this state EntitlementInfo's isSandbox will always be false. Additionally, the expiration date may be inaccurate. Once the transactions are synced with our backend, these values will be automatically corrected.");
      L_34:
        OfflineEntitlementsManager.access$getDiagnosticsTracker$p(this$0);
        if (if-eqz(OfflineEntitlementsManager.access$getDiagnosticsTracker$p(..))) goto L_3d;
        DiagnosticsTracker.trackEnteredOfflineEntitlementsMode();
      L_3d:
        OfflineEntitlementsManager.access$set_offlineCustomerInfo$p(this$0, p0);
        OfflineEntitlementsManager.access$getDeviceCache$p(this$0);
        DeviceCache.getCachedAppUserID$purchases_defaultsRelease();
        if (if-eqz(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..))) goto L_51;
        OfflineEntitlementsManager.access$getDeviceCache$p(this$0);
        DeviceCache.clearCustomerInfoCache$purchases_defaultsRelease(DeviceCache.getCachedAppUserID$purchases_defaultsRelease(..));
      L_51:
        OfflineEntitlementsManager.access$getOfflineCustomerInfoCallbackCache$p(this$0);
        Map.remove($appUserId);
        if (if-eqz(Map.remove(..))) goto L_75;
        Map.remove(..).iterator();
      L_61:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_75;
        Iterable.iterator(..).next();
        d.invoke(p0);
      L_75:
        return;
      L_77:
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3 extends Lambda {
    final String $appUserId;
    final OfflineEntitlementsManager this$0;

    public OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3(OfflineEntitlementsManager p0, String p1) {
        this$0 = p0;
        $appUserId = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfflineEntitlementsManager$calculateAndCacheOfflineCustomerInfo$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        OfflineEntitlementsManager.access$getOfflineCustomerInfoCallbackCache$p(this$0);
        Map.remove($appUserId);
        if (if-eqz(Map.remove(..))) goto L_2e;
        Map.remove(..).iterator();
      L_18:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Iterable.iterator(..).next();
        e.invoke(p0);
      L_2e:
        return;
      L_30:
        throw Iterable.iterator(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2 extends Lambda {
    final Function1 $completion;
    final OfflineEntitlementsManager this$0;

    public OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2(OfflineEntitlementsManager p0, Function1 p1) {
        this$0 = p0;
        $completion = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(ProductEntitlementMapping p0) {
        p0.getClass();
        OfflineEntitlementsManager.access$getDeviceCache$p(this$0);
        DeviceCache.cacheProductEntitlementMapping$purchases_defaultsRelease(p0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2a;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Successfully updated product entitlement mappings.");
      L_2a:
        if (if-eqz($completion)) goto L_32;
        $completion.invoke(0);
      L_32:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3 extends Lambda {
    final Function1 $completion;

    public OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3(Function1 p0) {
        $completion = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        OfflineEntitlementsManager$updateProductEntitlementMappingCacheIfStale$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v2, 1);
        String.format("Error updating product entitlement mappings. Error: %s.", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        if (if-eqz($completion)) goto L_23;
        $completion.invoke(p0);
      L_23:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.ProductEntitlementMapping$Companion
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class ProductEntitlementMapping$Companion {
    private ProductEntitlementMapping$Companion() {
        new Object();
        return;
    }

    public ProductEntitlementMapping$Companion(DefaultConstructorMarker p0) {
        new ProductEntitlementMapping$Companion();
        return;
    }

    public static ProductEntitlementMapping fromJson$purchases_defaultsRelease$default(ProductEntitlementMapping$Companion p0, JSONObject p1, boolean p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.fromJson$purchases_defaultsRelease(p1, 0);
        return ProductEntitlementMapping$Companion.fromJson$purchases_defaultsRelease(..);
    }

    public final ProductEntitlementMapping fromJson$purchases_defaultsRelease(JSONObject p0, boolean p1) {
        p0.getClass();
        p0.getJSONObject("product_entitlement_mapping");
        new LinkedHashMap();
        JSONObject.getJSONObject(..).keys();
        JSONObject.keys(..).getClass();
      L_15:
        JSONObject.keys(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5f;
        JSONObject.keys(..).next();
        JSONObject.getJSONObject(..).getJSONObject(Iterator.next(..));
        JSONObject.getJSONObject(..).getString("product_identifier");
        JSONObjectExtensionsKt.optNullableString(JSONObject.getJSONObject(..), "base_plan_id");
        JSONObject.getJSONObject(..).getJSONArray("entitlements");
        new ArrayList();
        JSONObject.getJSONArray(..).length();
      L_41:
        if (if-ge(0, JSONArray.length(..))) goto L_50;
        JSONObject.getJSONArray(..).getString(0);
        JSONArray.getString(..).getClass();
        new ArrayList(..).add(JSONArray.getString(..));
      L_50:
        Iterator.next(..).getClass();
        JSONObject.getString(..).getClass();
        new ProductEntitlementMapping$Mapping(JSONObject.getString(..), JSONObjectExtensionsKt.optNullableString(..), new ArrayList(..));
        new LinkedHashMap(..).put(Iterator.next(..), new ProductEntitlementMapping$Mapping(..));
      L_5f:
        new ProductEntitlementMapping(new LinkedHashMap(..), 0, p1, 2, 0);
        return new ProductEntitlementMapping(..);
    }

    public final ProductEntitlementMapping fromNetwork$purchases_defaultsRelease(JSONObject p0, HTTPResult p1) {
        p0.getClass();
        p1.getClass();
        ProductEntitlementMapping$Companion.fromJson$purchases_defaultsRelease(p0, 0);
        HTTPResponseOriginalSourceKt.getOriginalDataSource(p1);
        ProductEntitlementMapping.copy$default(ProductEntitlementMapping$Companion.fromJson$purchases_defaultsRelease(..), 0, HTTPResponseOriginalSourceKt.getOriginalDataSource(..), 0, 5, 0);
        return ProductEntitlementMapping.copy$default(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.ProductEntitlementMapping$Mapping
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

public final class ProductEntitlementMapping$Mapping {
    private final String basePlanId;
    private final List entitlements;
    private final String productIdentifier;

    public ProductEntitlementMapping$Mapping(String p0, String p1, List p2) {
        p0.getClass();
        p2.getClass();
        new Object();
        productIdentifier = p0;
        basePlanId = p1;
        entitlements = p2;
        return;
    }

    public static ProductEntitlementMapping$Mapping copy$default(ProductEntitlementMapping$Mapping p0, String p1, String p2, List p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(productIdentifier, basePlanId, entitlements);
        return ProductEntitlementMapping$Mapping.copy(..);
    }

    public final String component1() {
        return productIdentifier;
    }

    public final String component2() {
        return basePlanId;
    }

    public final List component3() {
        return entitlements;
    }

    public final ProductEntitlementMapping$Mapping copy(String p0, String p1, List p2) {
        p0.getClass();
        p2.getClass();
        new ProductEntitlementMapping$Mapping(p0, p1, p2);
        return new ProductEntitlementMapping$Mapping(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(productIdentifier, productIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(basePlanId, basePlanId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(entitlements, entitlements);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getBasePlanId() {
        return basePlanId;
    }

    public final List getEntitlements() {
        return entitlements;
    }

    public final String getProductIdentifier() {
        return productIdentifier;
    }

    public int hashCode() {
        productIdentifier.hashCode();
        if (if-nez(basePlanId)) goto L_e;
      L_e:
        0.hashCode();
      L_12:
        entitlements.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Mapping(productIdentifier=");
        new StringBuilder(..).append(productIdentifier);
        new StringBuilder(..).append(", basePlanId=");
        new StringBuilder(..).append(basePlanId);
        new StringBuilder(..).append(", entitlements=");
        db0.q(new StringBuilder(..), entitlements, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.offlineentitlements.PurchasedProductsFetcher$queryActiveProducts$1
// ============================================================
package com.revenuecat.purchases.common.offlineentitlements;

final class PurchasedProductsFetcher$queryActiveProducts$1 extends Lambda {
    final Function1 $onSuccess;
    final ProductEntitlementMapping $productEntitlementMapping;
    final PurchasedProductsFetcher this$0;

    public PurchasedProductsFetcher$queryActiveProducts$1(Function1 p0, PurchasedProductsFetcher p1, ProductEntitlementMapping p2) {
        $onSuccess = p0;
        this$0 = p1;
        $productEntitlementMapping = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PurchasedProductsFetcher$queryActiveProducts$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        p0.values();
        new ArrayList();
        Map.values(..).iterator();
      L_12:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2b;
        Iterable.iterator(..).next();
        Iterator.next(..).getPurchaseState();
        if (if-eq(StoreTransaction.getPurchaseState(..), PurchaseState.PENDING)) goto L_12;
        new ArrayList(..).add(Iterator.next(..));
      L_2b:
        new ArrayList();
        new ArrayList(..).iterator();
      L_38:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4c;
        ArrayList.iterator(..).next();
        PurchasedProductsFetcher.access$createPurchasedProducts(this$0, Iterator.next(..), $productEntitlementMapping);
        sk0.t(PurchasedProductsFetcher.access$createPurchasedProducts(..), new ArrayList(..));
      L_4c:
        $onSuccess.invoke(new ArrayList(..));
        return;
    }

}

