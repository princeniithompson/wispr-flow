// Package bundle: com.revenuecat.purchases.google (92 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingClientParamBuildersKt
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingClientParamBuildersKt {
    public static final ux4 buildQueryProductDetailsParams(String p0, Set p1) {
        p0.getClass();
        p1.getClass();
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_17:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4a;
        Iterable.iterator(..).next();
        "first_party".equals(p0);
        if (if-nez(String.equals(..))) goto L_44;
        if (if-eqz(Iterator.next(..))) goto L_3e;
        new Object();
        a = Iterator.next(..);
        b = p0;
        VarHandle.storeStoreFence();
        new ArrayList(..).add(new Object(..));
      L_3e:
        ra0.j("Product id must be provided.");
        return new Object(..);
      L_44:
        ra0.j("Serialized doc id must be provided for first party products.");
        return new Object(..);
      L_4a:
        new ArrayList(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_9f;
        new HashSet();
        new ArrayList(..).iterator();
      L_59:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_75;
        ArrayList.iterator(..).next();
        "play_pass_subs".equals(b);
        if (if-nez(String.equals(..))) goto L_59;
        new HashSet(..).add(b);
      L_75:
        new HashSet(..).size();
        if (if-gt(HashSet.size(..), 1)) goto L_97;
        zzbw.k(new ArrayList(..));
        if (if-eqz(zzbw.k(..))) goto L_8d;
        new Object();
        a = zzbw.k(..);
        VarHandle.storeStoreFence();
        return new Object(..);
      L_8d:
        new IllegalArgumentException("Product list must be set to a non empty list.");
        throw new IllegalArgumentException(..);
      L_97:
        new IllegalArgumentException("All products should be of the same product type.");
        throw new IllegalArgumentException(..);
      L_9f:
        new IllegalArgumentException("Product list cannot be empty.");
        throw new IllegalArgumentException(..);
      L_a7:
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Error while building QueryProductDetailsParams in Billing client: ");
        new IllegalArgumentException(..).getMessage();
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).append(". Caused by: ");
        new IllegalArgumentException(..).getCause();
        if (if-eqz(Throwable.getCause(..))) goto L_c8;
        Throwable.getCause(..).getMessage();
      L_c8:
        new StringBuilder(..).append(Throwable.getMessage(..));
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), new IllegalArgumentException(..));
        new IllegalArgumentException(..).getCause();
        new QueryProductDetailsParamsBuilderException("Error while building QueryProductDetailsParams in Billing client", Throwable.getCause(..));
        throw new QueryProductDetailsParamsBuilderException(..);
    }

    public static final xx4 buildQueryPurchaseHistoryParams(String p0) {
        p0.getClass();
        Intrinsics.c(p0, "inapp");
        if (if-eqz(Intrinsics.c(..))) goto L_d;
      L_d:
        Intrinsics.c(p0, "subs");
      L_13:
        if (if-eqz(Intrinsics.c(..))) goto L_24;
        if (if-eqz(p0)) goto L_1d;
        new Object();
        return new Object(..);
      L_1d:
        ra0.j("Product type must be set");
        return 0;
      L_24:
        return 0;
    }

    public static final yx4 buildQueryPurchasesParams(String p0) {
        p0.getClass();
        p0.equals("inapp");
        if (if-eqz(Object.equals(..))) goto L_d;
      L_d:
        p0.equals("subs");
      L_13:
        if (if-eqz(Object.equals(..))) goto L_20;
        new Object();
        a = p0;
        VarHandle.storeStoreFence();
        return new Object(..);
      L_20:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingFlowParamsExtensionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingFlowParamsExtensionsKt {
    public static final void setUpgradeInfo(b20 p0, ReplaceProductInfo p1) {
        p0.getClass();
        p1.getClass();
        p1.getOldPurchase();
        StoreTransaction.getPurchaseToken();
        p1.getReplacementMode();
        StoreReplacementModeConversionsKt.toStoreReplacementModeOrNull(ReplaceProductInfo.getReplacementMode(..));
        if (if-eqz(StoreReplacementModeConversionsKt.toStoreReplacementModeOrNull(..))) goto L_1f;
        StoreReplacementModeConversionsKt.toPlayBillingClientMode(StoreReplacementModeConversionsKt.toStoreReplacementModeOrNull(..));
      L_1f:
        ReplaceProductInfo.getReplacementMode();
        if (if-eqz(ReplaceProductInfo.getReplacementMode(..))) goto L_30;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Got unidentified replacement mode", 0);
      L_30:
      L_31:
        TextUtils.isEmpty(StoreTransaction.getPurchaseToken(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_3e;
        TextUtils.isEmpty(0);
        if (if-nez(TextUtils.isEmpty(..))) goto L_3f;
      L_3e:
      L_3f:
        TextUtils.isEmpty(0);
        if (if-eqz(1)) goto L_4e;
        if (if-eqz(TextUtils.isEmpty(..))) goto L_48;
      L_48:
        ra0.j("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
        return;
      L_4e:
        if (if-nez(1)) goto L_59;
        if (if-nez(TextUtils.isEmpty(..))) goto L_53;
      L_53:
        ra0.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        return;
      L_59:
        new q47(1);
        i = StoreTransaction.getPurchaseToken(..);
        e = 0;
        new Object();
        c = i;
        b = e;
        d = new Object(..);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse
// ============================================================
package com.revenuecat.purchases.google;

public abstract class BillingResponse {
    public static final BillingResponse$Companion Companion;

    static <clinit>() {
        new BillingResponse$Companion(0);
        Companion = new BillingResponse$Companion(..);
        return;
    }

    private BillingResponse() {
        new Object();
        return;
    }

    public BillingResponse(DefaultConstructorMarker p0) {
        new BillingResponse();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResultExtensionsBillingIndependentKt
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResultExtensionsBillingIndependentKt {
    private static final String getOnPurchasesUpdatedSubResponseCodeName(int p0) {
        if (if-eqz(p0)) goto L_17;
        if (if-eq(p0, 1)) goto L_14;
        if (if-eq(p0, 2)) goto L_11;
        sx2.n("UNKNOWN_SUB_RESPONSE_CODE (", p0, 41);
        return sx2.n(..);
      L_11:
        return "USER_INELIGIBLE";
      L_14:
        return "PAYMENT_DECLINED_DUE_TO_INSUFFICIENT_FUNDS";
      L_17:
        return "NO_APPLICABLE_SUB_RESPONSE_CODE";
    }

    public static final String toHumanReadableDescription(h20 p0) {
        p0.getClass();
        new StringBuilder("DebugMessage: ");
        new StringBuilder(..).append(c);
        new StringBuilder(..).append(". ErrorCode: ");
        ErrorsKt.getBillingResponseCodeName(a);
        new StringBuilder(..).append(ErrorsKt.getBillingResponseCodeName(..));
        new StringBuilder(..).append(". SubResponseCode: ");
        BillingResultExtensionsBillingIndependentKt.getOnPurchasesUpdatedSubResponseCodeName(b);
        sx2.r(new StringBuilder(..), BillingResultExtensionsBillingIndependentKt.getOnPurchasesUpdatedSubResponseCodeName(..), 46);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResultExtensionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResultExtensionsKt {
    public static final boolean isSuccessful(h20 p0) {
        p0.getClass();
        if (if-nez(a)) goto L_9;
        return 1;
      L_9:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper extends BillingAbstract {
    private static final BillingWrapper$Companion Companion = null;
    private static final int MAX_PENDING_REQUEST_COUNT_REPORTED = 100;
    private final boolean applyObfuscatedAccountIdToSubscriptionChanges;
    private final Handler backgroundHandler;
    private x10 billingClient;
    private final BillingWrapper$ClientFactory clientFactory;
    private final DateProvider dateProvider;
    private final DeviceCache deviceCache;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final Handler mainHandler;
    private final HandlerThread ownedBackgroundThread;
    private final Map purchaseContext;
    private long reconnectMilliseconds;
    private boolean reconnectionAlreadyScheduled;
    private final ConcurrentLinkedQueue serviceRequests;

    static <clinit>() {
        new BillingWrapper$Companion(0);
        Companion = new BillingWrapper$Companion(..);
        return;
    }

    public BillingWrapper(BillingWrapper$ClientFactory p0, Handler p1, Handler p2, DeviceCache p3, DiagnosticsTracker p4, PurchasesStateProvider p5, boolean p6, DateProvider p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p5.getClass();
        p7.getClass();
        new BillingAbstract(p5);
        clientFactory = p0;
        mainHandler = p1;
        deviceCache = p3;
        diagnosticsTrackerIfEnabled = p4;
        applyObfuscatedAccountIdToSubscriptionChanges = p6;
        dateProvider = p7;
        if (if-nez(p2)) goto L_2b;
        new HandlerThread("revenuecat-billing");
        new HandlerThread(..).start();
      L_2b:
      L_2c:
        ownedBackgroundThread = 0;
        if (if-nez(p2)) goto L_3c;
        0.getClass();
        0.getLooper();
        new Handler(HandlerThread.getLooper(..));
      L_3c:
        backgroundHandler = new Handler(..);
        new LinkedHashMap();
        purchaseContext = new LinkedHashMap(..);
        new ConcurrentLinkedQueue();
        serviceRequests = new ConcurrentLinkedQueue(..);
        reconnectMilliseconds = 1000L;
        return;
    }

    public BillingWrapper(BillingWrapper$ClientFactory p0, Handler p1, Handler p2, DeviceCache p3, DiagnosticsTracker p4, PurchasesStateProvider p5, boolean p6, DateProvider p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v1)) goto L_7;
      L_7:
        if (if-eqz(0)) goto L_f;
      L_f:
      L_11:
        if (if-eqz(0)) goto L_22;
        new DefaultDateProvider();
      L_1b:
      L_22:
      L_25:
        new BillingWrapper(p0, p1, 0, p3, p4, p5, p6, p7);
        return;
    }

    public static void a(BillingWrapper p0) {
        BillingWrapper.endConnection$lambda$16(p0);
        return;
    }

    public static final Result access$buildPurchaseParams(BillingWrapper p0, GooglePurchasingData p1, ReplaceProductInfo p2, String p3, Boolean p4) {
        p0.buildPurchaseParams(p1, p2, p3, p4);
        return BillingWrapper.buildPurchaseParams(..);
    }

    public static final void access$executeRequestOnUIThread(BillingWrapper p0, Long p1, Function1 p2) {
        p0.executeRequestOnUIThread(p1, p2);
        return;
    }

    public static final DeviceCache access$getDeviceCache$p(BillingWrapper p0) {
        return deviceCache;
    }

    public static final long access$getReconnectMilliseconds$p(BillingWrapper p0) {
        return reconnectMilliseconds;
    }

    public static final String access$getStackTrace(BillingWrapper p0) {
        p0.getStackTrace();
        return BillingWrapper.getStackTrace(..);
    }

    public static final void access$launchBillingFlow(BillingWrapper p0, Activity p1, d20 p2) {
        p0.launchBillingFlow(p1, p2);
        return;
    }

    public static final void access$queryPurchaseType(BillingWrapper p0, String p1, String p2, Function1 p3, Function1 p4) {
        p0.queryPurchaseType(p1, p2, p3, p4);
        return;
    }

    public static final void access$trackPurchaseStartIfNeeded(BillingWrapper p0, GooglePurchasingData p1, String p2) {
        p0.trackPurchaseStartIfNeeded(p1, p2);
        return;
    }

    public static final void access$withConnectedClient(BillingWrapper p0, Function1 p1) {
        p0.withConnectedClient(p1);
        return;
    }

    public static void b(Function1 p0) {
        BillingWrapper.executePendingRequests$lambda$4$lambda$3$lambda$2(p0);
        return;
    }

    private final Result buildOneTimePurchaseParams(GooglePurchasingData$InAppProduct p0, String p1, Boolean p2) {
        p0.getProductDetails();
        xt4.a();
        if (if-eqz(xt4.a(..))) goto L_1a;
        xt4.a();
        xt4.a(..).getClass();
        xt4.a();
        if (if-eqz(d)) goto L_1a;
      L_1a:
      L_1b:
        new Object();
        a = GooglePurchasingData$InAppProduct.getProductDetails(..);
        b = 0;
        VarHandle.storeStoreFence();
        new Object();
        new Object();
        b = 0;
        a = 1;
        d = new Object(..);
        a.c(new Object(..));
        new ArrayList(a.c(..));
        b = new ArrayList(..);
        UtilsKt.sha256(p1);
        a = UtilsKt.sha256(..);
        if (if-eqz(p2)) goto L_52;
        p2.booleanValue();
        c = Boolean.booleanValue(..);
      L_52:
        new Object(..).a();
        new Result$Success(b20.a(..));
        return new Result$Success(..);
        new NoCoreLibraryDesugaringException(b20.a(..));
        throw new NoCoreLibraryDesugaringException(..);
    }

    private final Result buildPurchaseParams(GooglePurchasingData p0, ReplaceProductInfo p1, String p2, Boolean p3) {
        if (if-eqz(v0)) goto L_b;
        BillingWrapper.buildOneTimePurchaseParams(p0, p2, p3);
        return BillingWrapper.buildOneTimePurchaseParams(..);
      L_b:
        if (if-eqz(v0)) goto L_16;
        BillingWrapper.buildSubscriptionPurchaseParams(p0, p1, p2, p3);
        return BillingWrapper.buildSubscriptionPurchaseParams(..);
      L_16:
        ra0.d();
        return 0;
    }

    private final List buildSubscriptionProductDetailsParams(GooglePurchasingData$Subscription p0) {
        new ArrayList();
        BillingWrapper.buildSubscriptionProductDetailsParams$buildProductDetailParams(p0);
        new ArrayList(..).add(BillingWrapper.buildSubscriptionProductDetailsParams$buildProductDetailParams(..));
        p0.getAddOnProducts();
        if (if-eqz(GooglePurchasingData$Subscription.getAddOnProducts(..))) goto L_53;
        new ArrayList();
        Iterable.iterator();
      L_1b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2d;
        Iterable.iterator(..).next();
        if (if-eqz(v2)) goto L_1b;
        new ArrayList(..).add(Iterator.next(..));
      L_2d:
        ok0.p(new ArrayList(..), 10);
        new ArrayList(ok0.p(..));
        new ArrayList(..).iterator();
      L_3c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_50;
        Iterable.iterator(..).next();
        BillingWrapper.buildSubscriptionProductDetailsParams$buildProductDetailParams(Iterator.next(..));
        new ArrayList(..).add(BillingWrapper.buildSubscriptionProductDetailsParams$buildProductDetailParams(..));
      L_50:
        new ArrayList(..).addAll(new ArrayList(..));
      L_53:
        return new ArrayList(..);
    }

    private static final c20 buildSubscriptionProductDetailsParams$buildProductDetailParams(GooglePurchasingData$Subscription p0) {
        p0.getToken();
        TextUtils.isEmpty(GooglePurchasingData$Subscription.getToken(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_31;
        p0.getProductDetails();
        xt4.a();
        if (if-eqz(xt4.a(..))) goto L_24;
        xt4.a();
        xt4.a(..).getClass();
        xt4.a();
        if (if-eqz(d)) goto L_24;
      L_24:
        new Object();
        a = GooglePurchasingData$Subscription.getProductDetails(..);
        b = d;
        VarHandle.storeStoreFence();
        return new Object(..);
      L_31:
        ra0.j("offerToken can not be empty");
        return 0;
    }

    private final Result buildSubscriptionPurchaseParams(GooglePurchasingData$Subscription p0, ReplaceProductInfo p1, String p2, Boolean p3) {
        BillingWrapper.buildSubscriptionProductDetailsParams(p0);
        new Object();
        new Object();
        b = 0;
        a = 1;
        d = new Object(..);
        new ArrayList(BillingWrapper.buildSubscriptionProductDetailsParams(..));
        b = new ArrayList(..);
        if (if-eqz(p1)) goto L_2d;
        BillingFlowParamsExtensionsKt.setUpgradeInfo(new Object(..), p1);
        if (if-eqz(applyObfuscatedAccountIdToSubscriptionChanges)) goto L_33;
        UtilsKt.sha256(p2);
        a = UtilsKt.sha256(..);
      L_2d:
        UtilsKt.sha256(p2);
        a = UtilsKt.sha256(..);
      L_33:
        if (if-eqz(p3)) goto L_3b;
        p3.booleanValue();
        c = Boolean.booleanValue(..);
      L_3b:
        new Object(..).a();
        new Result$Success(b20.a(..));
        return new Result$Success(..);
        new NoCoreLibraryDesugaringException(b20.a(..));
        throw new NoCoreLibraryDesugaringException(..);
    }

    public static void c(Function1 p0) {
        BillingWrapper.executePendingRequests$lambda$4$lambda$3$lambda$1(p0);
        return;
    }

    public static void d(h20 p0, BillingWrapper p1) {
        BillingWrapper.onBillingSetupFinished$lambda$42(p0, p1);
        return;
    }

    public static void e(Function1 p0, PurchasesError p1) {
        BillingWrapper.sendErrorsToAllPendingRequests$lambda$69$lambda$68(p0, p1);
        return;
    }

    private static final void endConnection$lambda$16(BillingWrapper p0) {
        if (if-eqz(billingClient)) goto L_22e;
        new BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1(LogIntent.DEBUG, billingClient);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_102:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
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
        if (if-gtz(Enum.compareTo(..))) goto L_22b;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_22b:
        billingClient.c();
      L_22e:
        billingClient = 0;
        return;
      L_232:
        throw StringBuilder.toString(..);
    }

    private final void executePendingRequests() {
      L_1:
        if (if-eqz(billingClient)) goto L_47;
        billingClient.F();
        if (if-ne(y10.F(..), 1)) goto L_47;
        serviceRequests.poll();
        if (if-eqz(ConcurrentLinkedQueue.poll(..))) goto L_47;
        if (if-eqz(e)) goto L_38;
        new db(1);
        e = d;
        VarHandle.storeStoreFence();
        e.longValue();
        mainHandler.postDelayed(new db(..), Long.longValue(..), 1);
      L_38:
        new db(2);
        e = d;
        VarHandle.storeStoreFence();
        mainHandler.post(new db(..));
      L_47:
        return;
      L_49:
        throw new db(..);
    }

    private static final void executePendingRequests$lambda$4$lambda$3$lambda$1(Function1 p0) {
        p0.invoke(0);
        return;
    }

    private static final void executePendingRequests$lambda$4$lambda$3$lambda$2(Function1 p0) {
        p0.invoke(0);
        return;
    }

    private final void executeRequestOnUIThread(Long p0, Function1 p1) {
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_2b;
        new Pair(p1, p0);
        serviceRequests.add(new Pair(..));
        if (if-eqz(billingClient)) goto L_27;
        billingClient.F();
        if (if-nez(y10.F(..))) goto L_27;
        BillingAbstract.startConnection$default(this, 0L, new Pair(..), 1, 0);
      L_27:
        BillingWrapper.executePendingRequests();
      L_2b:
        new PurchasesError(PurchasesErrorCode.UnknownError, "BillingWrapper is not attached to a listener");
        0.invoke(new PurchasesError(..));
      L_37:
        return;
      L_39:
        throw new PurchasesError(..);
    }

    public static void executeRequestOnUIThread$default(BillingWrapper p0, Long p1, Function1 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_5;
      L_5:
        p0.executeRequestOnUIThread(0, p2);
        return;
    }

    public static void f(BillingWrapper p0) {
        BillingWrapper.startConnection$lambda$5(p0);
        return;
    }

    public static void g(Throwable p0) {
        BillingWrapper.performStartConnection$lambda$12(p0);
        return;
    }

    public static void getOwnedBackgroundThread$purchases_defaultsRelease$annotations() {
        return;
    }

    public static void getPurchaseContext$purchases_defaultsRelease$annotations() {
        return;
    }

    private final String getStackTrace() {
        new StringWriter();
        new PrintWriter(new StringWriter(..));
        new Throwable();
        new Throwable(..).printStackTrace(new PrintWriter(..));
        new StringWriter(..).toString();
        StringWriter.toString(..).getClass();
        return StringWriter.toString(..);
    }

    private final void getStoreTransaction(Purchase p0, Function1 p1) {
        new BillingWrapper$getStoreTransaction$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d2:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1dc:
        PurchaseExtensionsKt.getFirstProductId(p0);
        purchaseContext.get(PurchaseExtensionsKt.getFirstProductId(..));
        if (if-eqz(Map.get(..))) goto L_1fc;
        Map.get(..).getProductType();
        if (if-eqz(PurchaseContext.getProductType(..))) goto L_1fc;
        StoreTransactionConversionsKt.toStoreTransaction(p0, Map.get(..));
        p1.invoke(StoreTransactionConversionsKt.toStoreTransaction(..));
        return;
      L_1fc:
        Purchase.b();
        Purchase.b(..).getClass();
        new BillingWrapper$getStoreTransaction$2$2(p1, StoreTransactionConversionsKt.toStoreTransaction(..));
        BillingWrapper.getPurchaseType$purchases_defaultsRelease(Purchase.b(..), new BillingWrapper$getStoreTransaction$2$2(..));
        return;
      L_20d:
        throw StoreTransactionConversionsKt.toStoreTransaction(..);
    }

    private final void launchBillingFlow(Activity p0, d20 p1) {
        p0.getIntent();
        if (if-nez(Activity.getIntent(..))) goto L_1c9;
        new BillingWrapper$launchBillingFlow$$inlined$log$1(LogIntent.WARNING);
        LogIntent.WARNING.ordinal();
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
        new BillingWrapper$launchBillingFlow$2(p0, p1);
        BillingWrapper.withConnectedClient(new BillingWrapper$launchBillingFlow$2(..));
        return;
    }

    private static final void onBillingSetupFinished$lambda$42(h20 p0, BillingWrapper p1) {
        if (if-eq(a, 6)) goto L_3ed;
        if (if-eq(a, 7)) goto L_22f;
        if (if-eq(a, 8)) goto L_22f;
        if (if-eq(a, 12)) goto L_3ed;
        new BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1(LogIntent.DEBUG, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_df:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d8:
        p1.getStateListener();
        if (if-eqz(BillingAbstract.getStateListener(..))) goto L_1e1;
        BillingAbstract.getStateListener(..).onConnected();
      L_1e1:
        p1.executePendingRequests();
        reconnectMilliseconds = 1000L;
        p1.trackProductDetailsNotSupportedIfNeeded();
        return;
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(BillingAbstract.getStateListener(..));
        Intrinsics.c(c, "Google Play In-app Billing API version is less than 3");
        if (if-eqz(Intrinsics.c(..))) goto L_214;
        Arrays.copyOf(v5, 1);
        String.format("Billing is not available in this device. Make sure there's an account configured in Play Store. Reopen the Play Store or clean its caches if this keeps happening. Original error message: %s", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.StoreProblemError, String.format(..));
        LogUtilsKt.errorLog(new PurchasesError(..));
      L_214:
        Arrays.copyOf(LogUtilsKt.errorLog(..), 1);
        String.format("Billing is not available in this device. %s", Arrays.copyOf(..));
        ErrorsKt.billingResponseToPurchasesError(a, String.format(..));
        LogUtilsKt.errorLog(ErrorsKt.billingResponseToPurchasesError(..));
      L_22b:
        p1.sendErrorsToAllPendingRequests(ErrorsKt.billingResponseToPurchasesError(..));
        return;
      L_22f:
        new BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3(LogIntent.GOOGLE_WARNING, a);
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(1, Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(1, Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(1, Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(1, Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_3ec;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_3ec:
        return;
      L_3ed:
        new BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2(LogIntent.GOOGLE_WARNING, db0.g(..));
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(1, Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(new StringBuilder(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_5b4;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_5b4:
        BillingWrapper.retryBillingServiceConnectionWithExponentialBackoff();
        return;
    }

    private final void performStartConnection() {
        if (if-nez(billingClient)) goto L_29;
        clientFactory.buildClient(this);
        billingClient = BillingWrapper$ClientFactory.buildClient(..);
      L_29:
        reconnectionAlreadyScheduled = 0;
        if (if-eqz(billingClient)) goto L_39;
        billingClient.F();
        if (if-nez(y10.F(..))) goto L_39;
      L_39:
      L_3a:
        if (if-nez(0)) goto L_3f;
      L_3f:
        new BillingWrapper$performStartConnection$$inlined$log$1(LogIntent.DEBUG, 0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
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
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.w(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
      L_12d:
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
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
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder("[Purchases] - ");
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder(Function0.invoke(..));
        LogLevel.INFO.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.i(StringBuilder.toString(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_256;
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
        if (if-gtz(Enum.compareTo(..))) goto L_256;
        new StringBuilder(LogWrapperKt.getCurrentLogHandler(..));
        LogLevel.DEBUG.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        Function0.invoke();
        LogHandler.d(StringBuilder.toString(..), Function0.invoke(..));
      L_256:
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_25d;
        diagnosticsTrackerIfEnabled.trackGoogleBillingStartConnection();
      L_25d:
        0.i(this);
        return;
      L_261:
        throw diagnosticsTrackerIfEnabled;
      L_263:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Unexpected error while starting the billing connection", diagnosticsTrackerIfEnabled);
        new j20(0);
        e = diagnosticsTrackerIfEnabled;
        VarHandle.storeStoreFence();
        mainHandler.post(new j20(..));
      L_27f:
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "There was a SecurityException when connecting to BillingClient. This has been reported to occur on some devices in unknown circumstances. See issuetracker: https://issuetracker.google.com/issues/457463701", diagnosticsTrackerIfEnabled);
        diagnosticsTrackerIfEnabled.getMessage();
        new PurchasesError(PurchasesErrorCode.StoreProblemError, Throwable.getMessage(..));
        mainHandler.sendErrorsToAllPendingRequests(new PurchasesError(..));
      L_29a:
        new BillingWrapper$performStartConnection$$inlined$log$2(LogIntent.GOOGLE_ERROR, Throwable.getMessage(..));
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_47d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_47d:
        Throwable.getMessage(..).getMessage();
        new PurchasesError(PurchasesErrorCode.StoreProblemError, Throwable.getMessage(..));
        mainHandler.sendErrorsToAllPendingRequests(new PurchasesError(..));
      L_48b:
        return;
    }

    private static final void performStartConnection$lambda$12(Throwable p0) {
        throw p0;
    }

    private final void queryPurchaseType(String p0, String p1, Function1 p2, Function1 p3) {
        BillingWrapper.getAppInBackground();
        new QueryPurchasesByTypeUseCaseParams(dateProvider, diagnosticsTrackerIfEnabled, BillingWrapper.getAppInBackground(..), p0);
        new BillingWrapper$queryPurchaseType$1(p3, p1);
        new BillingWrapper$queryPurchaseType$2(p2);
        new BillingWrapper$queryPurchaseType$3(this);
        new BillingWrapper$queryPurchaseType$4(this);
        new QueryPurchasesByTypeUseCase(new QueryPurchasesByTypeUseCaseParams(..), new BillingWrapper$queryPurchaseType$1(..), new BillingWrapper$queryPurchaseType$2(..), new BillingWrapper$queryPurchaseType$3(..), new BillingWrapper$queryPurchaseType$4(..));
        BillingClientUseCase.run$default(new QueryPurchasesByTypeUseCase(..), 0L, p2, 1, 0);
        return;
    }

    private final void retryBillingServiceConnectionWithExponentialBackoff() {
        if (if-eqz(reconnectionAlreadyScheduled)) goto L_1c7;
        new BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1(LogIntent.WARNING);
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1c6;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1c6:
        return;
      L_1c7:
        new BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2(LogIntent.WARNING, db0.g(..));
        LogIntent.WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_38e;
        new StringBuilder(Function0.invoke(..));
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_38e:
        reconnectionAlreadyScheduled = 1;
        db0.g(..).startConnection(reconnectMilliseconds, LogWrapperKt.getCurrentLogHandler(..));
        Math.min(reconnectMilliseconds, LogWrapperKt.getCurrentLogHandler(..), 900000L, Function0.invoke(..));
        reconnectMilliseconds = Math.min(..);
        return;
    }

    private final void sendErrorsToAllPendingRequests(PurchasesError p0) {
      L_1:
        serviceRequests.poll();
        if (if-eqz(ConcurrentLinkedQueue.poll(..))) goto L_25;
        new st4(9);
        i = d;
        e = p0;
        VarHandle.storeStoreFence();
        mainHandler.post(new st4(..));
      L_25:
        return;
      L_27:
        throw p0;
    }

    private static final void sendErrorsToAllPendingRequests$lambda$69$lambda$68(Function1 p0, PurchasesError p1) {
        p0.invoke(p1);
        return;
    }

    private static final void startConnection$lambda$5(BillingWrapper p0) {
        p0.performStartConnection();
        return;
    }

    private final void trackProductDetailsNotSupportedIfNeeded() {
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_5;
      L_5:
        if (if-eqz(billingClient)) goto L_10;
        billingClient.d("fff");
      L_10:
      L_11:
        if (if-eqz(0)) goto L_22;
        if (if-ne(a, -2)) goto L_22;
        c.getClass();
        diagnosticsTrackerIfEnabled.trackProductDetailsNotSupported(a, c);
      L_22:
        return;
    }

    private final void trackPurchaseStartIfNeeded(GooglePurchasingData p0, String p1) {
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_5;
        return;
      L_5:
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_e;
      L_e:
      L_f:
        if (if-eqz(0)) goto L_44;
        0.getProductDetails();
        if (if-eqz(GooglePurchasingData$Subscription.getProductDetails(..))) goto L_44;
        if (if-eqz(j)) goto L_44;
        j.iterator();
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3e;
        Iterable.iterator(..).next();
        0.getToken();
        Intrinsics.c(c, GooglePurchasingData$Subscription.getToken(..));
        if (if-eqz(Intrinsics.c(..))) goto L_1f;
        if (if-eqz(d)) goto L_44;
      L_3e:
        ag5.m("Collection contains no element matching the predicate.");
        return;
      L_44:
      L_45:
        if (if-eqz(0)) goto L_6f;
        0.isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_53;
      L_51:
      L_53:
        0.iterator();
      L_57:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_51;
        Iterable.iterator(..).next();
        if (if-nez(b)) goto L_57;
      L_6a:
        Boolean.valueOf(1);
      L_6f:
      L_70:
        if (if-eqz(0)) goto L_9a;
        CollectionsKt.J(1, 0);
        if (if-eqz(CollectionsKt.J(..))) goto L_9a;
        CollectionsKt.J(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_80;
      L_7e:
      L_80:
        CollectionsKt.J(..).iterator();
      L_84:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_7e;
        Iterable.iterator(..).next();
        if (if-lez(Iterator.next(..))) goto L_84;
      L_96:
        Boolean.valueOf(0);
      L_9a:
        p0.getProductId();
        diagnosticsTrackerIfEnabled.trackGooglePurchaseStarted(PurchasingData.getProductId(..), p1, 0, Boolean.valueOf(..));
        return;
    }

    private final void trackPurchaseUpdateReceivedIfNeeded(h20 p0, List p1) {
        if (if-nez(diagnosticsTrackerIfEnabled)) goto L_5;
        return;
      L_5:
        if (if-eqz(p1)) goto L_25;
        new ArrayList();
        p1.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_26;
        Iterable.iterator(..).next();
        Iterator.next(..).a();
        sk0.t(Purchase.a(..), new ArrayList(..));
      L_25:
      L_26:
        if (if-eqz(p1)) goto L_5d;
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_37:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5d;
        Iterable.iterator(..).next();
        c.optInt("purchaseState", 1);
        if (if-eq(JSONObject.optInt(..), 4)) goto L_50;
      L_50:
      L_51:
        PurchaseStateConversionsKt.toRevenueCatPurchaseState(2);
        Enum.name();
        new ArrayList(..).add(Enum.name(..));
      L_5d:
        c.getClass();
        diagnosticsTrackerIfEnabled.trackGooglePurchaseUpdateReceived(0, new ArrayList(..), a, c);
        return;
    }

    private final void withConnectedClient(Function1 p0) {
        if (if-eqz(billingClient)) goto L_18;
        billingClient.F();
        if (if-eqz(y10.F(..))) goto L_f;
      L_f:
      L_10:
        if (if-eqz(0)) goto L_18;
        p0.invoke(0);
      L_18:
      L_19:
        if (if-nez(0)) goto L_1dc;
        new BillingWrapper$withConnectedClient$$inlined$log$1(LogIntent.GOOGLE_WARNING, this);
        LogIntent.GOOGLE_WARNING.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1dc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1dc:
        return;
    }

    public final void acknowledge$purchases_defaultsRelease(String p0, PostReceiptInitiationSource p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new BillingWrapper$acknowledge$$inlined$log$1(LogIntent.PURCHASE, p0);
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cc:
        BillingWrapper.getAppInBackground();
        new AcknowledgePurchaseUseCaseParams(p0, p1, BillingWrapper.getAppInBackground(..));
        new BillingWrapper$acknowledge$3(this);
        new BillingWrapper$acknowledge$4(this);
        new AcknowledgePurchaseUseCase(new AcknowledgePurchaseUseCaseParams(..), p2, BillingWrapper$acknowledge$2.INSTANCE, new BillingWrapper$acknowledge$3(..), new BillingWrapper$acknowledge$4(..));
        BillingClientUseCase.run$default(new AcknowledgePurchaseUseCase(..), 0L, p0, 1, 0);
        return;
    }

    public void close() {
        BillingAbstract.close();
        if (if-eqz(ownedBackgroundThread)) goto L_a;
        ownedBackgroundThread.quitSafely();
      L_a:
        return;
    }

    public void consumeAndSave(boolean p0, StoreTransaction p1, boolean p2, PostReceiptInitiationSource p3) {
        p1.getClass();
        p3.getClass();
        p1.getType();
        if (if-eq(StoreTransaction.getType(..), ProductType.UNKNOWN)) goto L_230;
        p1.getPurchaseState();
        if (if-ne(StoreTransaction.getPurchaseState(..), PurchaseState.PENDING)) goto L_18;
      L_18:
        StoreTransactionConversionsKt.getOriginalGooglePurchase(p1);
        if (if-eqz(StoreTransactionConversionsKt.getOriginalGooglePurchase(..))) goto L_29;
        c.optBoolean("acknowledged", 1);
      L_29:
      L_2a:
        p1.getType();
        if (if-ne(StoreTransaction.getType(..), ProductType.INAPP)) goto L_33;
      L_33:
        new BillingWrapper$consumeAndSave$addToken$1(this, p1);
        if (if-eqz(1)) goto L_21d;
        if (if-eqz(p0)) goto L_46;
        if (if-eqz(p2)) goto L_46;
        p1.getPurchaseToken();
        BillingWrapper.consumePurchase$purchases_defaultsRelease(StoreTransaction.getPurchaseToken(..), p3, new BillingWrapper$consumeAndSave$addToken$1(..));
        return;
      L_46:
        if (if-eqz(StoreTransaction.getPurchaseToken(..))) goto L_215;
        if (if-nez(0)) goto L_215;
        new BillingWrapper$consumeAndSave$$inlined$log$1(LogIntent.PURCHASE);
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_114:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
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
        if (if-gtz(Enum.compareTo(..))) goto L_20d;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_20d:
        p1.getPurchaseToken();
        BillingWrapper.acknowledge$purchases_defaultsRelease(StoreTransaction.getPurchaseToken(..), p3, new BillingWrapper$consumeAndSave$addToken$1(..));
        return;
      L_215:
        p1.getPurchaseToken();
        Function1.invoke(StoreTransaction.getPurchaseToken(..));
        return;
      L_21d:
        if (if-eqz(StoreTransaction.getPurchaseToken(..))) goto L_229;
        if (if-nez(LogWrapperKt.getCurrentLogHandler(..))) goto L_229;
        p1.getPurchaseToken();
        BillingWrapper.acknowledge$purchases_defaultsRelease(StoreTransaction.getPurchaseToken(..), p3, new BillingWrapper$consumeAndSave$addToken$1(..));
        return;
      L_229:
        p1.getPurchaseToken();
        Function1.invoke(StoreTransaction.getPurchaseToken(..));
      L_230:
        return;
    }

    public final void consumePurchase$purchases_defaultsRelease(String p0, PostReceiptInitiationSource p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new BillingWrapper$consumePurchase$$inlined$log$1(LogIntent.PURCHASE, p0);
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cc:
        BillingWrapper.getAppInBackground();
        new ConsumePurchaseUseCaseParams(p0, p1, BillingWrapper.getAppInBackground(..));
        new BillingWrapper$consumePurchase$3(this);
        new BillingWrapper$consumePurchase$4(this);
        new ConsumePurchaseUseCase(new ConsumePurchaseUseCaseParams(..), p2, BillingWrapper$consumePurchase$2.INSTANCE, new BillingWrapper$consumePurchase$3(..), new BillingWrapper$consumePurchase$4(..));
        BillingClientUseCase.run$default(new ConsumePurchaseUseCase(..), 0L, p0, 1, 0);
        return;
    }

    public void endConnection() {
        new i20(1);
        e = this;
        VarHandle.storeStoreFence();
        backgroundHandler.post(new i20(..));
        return;
    }

    public void findPurchaseInPurchaseHistory(String p0, ProductType p1, String p2, Function1 p3, Function1 p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1(LogIntent.DEBUG, p2, p1);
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d2;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1d2:
        ProductTypeConversionsKt.toGoogleProductType(p1);
        if (if-eqz(ProductTypeConversionsKt.toGoogleProductType(..))) goto L_203;
        BillingWrapper.getAppInBackground();
        new QueryPurchaseHistoryUseCaseParams(dateProvider, diagnosticsTrackerIfEnabled, ProductTypeConversionsKt.toGoogleProductType(..), BillingWrapper.getAppInBackground(..));
        new BillingWrapper$findPurchaseInPurchaseHistory$2$1(p3, p2, p4);
        new BillingWrapper$findPurchaseInPurchaseHistory$2$2(this);
        new BillingWrapper$findPurchaseInPurchaseHistory$2$3(this);
        new QueryPurchaseHistoryUseCase(new QueryPurchaseHistoryUseCaseParams(..), new BillingWrapper$findPurchaseInPurchaseHistory$2$1(..), p4, new BillingWrapper$findPurchaseInPurchaseHistory$2$2(..), new BillingWrapper$findPurchaseInPurchaseHistory$2$3(..));
        BillingClientUseCase.run$default(new QueryPurchaseHistoryUseCase(..), 0L, ProductTypeConversionsKt.toGoogleProductType(..), 1, 0);
      L_203:
      L_204:
        if (if-nez(Unit.a)) goto L_212;
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "Type of product not recognized.");
        p4.invoke(new PurchasesError(..));
      L_212:
        return;
    }

    public final boolean getAppInBackground() {
        BillingAbstract.getPurchasesStateProvider();
        PurchasesStateProvider.getPurchasesState();
        PurchasesState.getAppInBackground();
        return PurchasesState.getAppInBackground(..);
    }

    public final x10 getBillingClient() {
        return billingClient;
        throw billingClient;
    }

    public final HandlerThread getOwnedBackgroundThread$purchases_defaultsRelease() {
        return ownedBackgroundThread;
    }

    public final Map getPurchaseContext$purchases_defaultsRelease() {
        return purchaseContext;
    }

    public final void getPurchaseType$purchases_defaultsRelease(String p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        new BillingWrapper$getPurchaseType$1(p1, this, p0);
        BillingWrapper.queryPurchaseType("subs", p0, p1, new BillingWrapper$getPurchaseType$1(..));
        return;
    }

    public void getStorefront(Function1 p0, Function1 p1) {
        p0.getClass();
        p1.getClass();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_2f;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Billing client: Initiating getting country code.");
      L_2f:
        BillingWrapper.getAppInBackground();
        new GetBillingConfigUseCaseParams(BillingWrapper.getAppInBackground(..));
        new BillingWrapper$getStorefront$2(p0);
        new BillingWrapper$getStorefront$3(this);
        new BillingWrapper$getStorefront$4(this);
        new GetBillingConfigUseCase(new GetBillingConfigUseCaseParams(..), deviceCache, new BillingWrapper$getStorefront$2(..), p1, new BillingWrapper$getStorefront$3(..), new BillingWrapper$getStorefront$4(..));
        BillingClientUseCase.run$default(new GetBillingConfigUseCase(..), 0L, LogWrapperKt.getCurrentLogHandler(..), 1, 0);
        return;
    }

    public boolean isConnected() {
        if (if-eqz(billingClient)) goto L_b;
        billingClient.F();
        return y10.F(..);
      L_b:
        return 0;
    }

    public void makePurchaseAsync(Activity p0, String p1, PurchasingData p2, ReplaceProductInfo p3, PresentedOfferingContext p4, Boolean p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(v0)) goto L_17;
      L_17:
      L_18:
        if (if-nez(0)) goto L_41;
        Arrays.copyOf(Object.getClass(..), 2);
        String.format("Purchase for a %s purchase must be a %s.", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.UnknownError, String.format(..));
        LogUtilsKt.errorLog(new PurchasesError(..));
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_40;
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(new PurchasesError(..));
      L_40:
        return;
      L_41:
        if (if-eqz(new PurchasesError(..))) goto L_47;
      L_47:
        if (if-eqz(new PurchasesError(..))) goto L_4d7;
        0.getOptionId();
      L_53:
        if (if-eqz(Arrays.copyOf(..))) goto L_233;
        new BillingWrapper$makePurchaseAsync$$inlined$log$1(LogIntent.PURCHASE, Arrays.copyOf(..), 0);
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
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
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_126:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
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
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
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
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_233:
        new BillingWrapper$makePurchaseAsync$$inlined$log$2(LogIntent.PURCHASE, 0);
        LogIntent.PURCHASE.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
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
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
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
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_416;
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
        if (if-gtz(Enum.compareTo(..))) goto L_416;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_416:
        if (if-eqz(Arrays.copyOf(..))) goto L_421;
        Arrays.copyOf(..).getReplacementMode();
      L_421:
      L_422:
        Intrinsics.c(0, StoreReplacementMode.DEFERRED);
        if (if-nez(Intrinsics.c(..))) goto L_43c;
        if (if-eqz(Arrays.copyOf(..))) goto L_431;
        Arrays.copyOf(..).getReplacementMode();
      L_431:
      L_432:
        if (if-ne(0, GoogleReplacementMode.DEFERRED)) goto L_437;
      L_437:
        0.getProductId();
      L_43c:
        Arrays.copyOf(..).getOldPurchase();
        StoreTransaction.getProductIds();
        CollectionsKt.N(StoreTransaction.getProductIds(..));
      L_44a:
        new MapBuilder();
        if (if-eqz(GooglePurchasingData$Subscription.getOptionId(..))) goto L_45b;
        0.getProductId();
        new MapBuilder(..).put(PurchasingData.getProductId(..), GooglePurchasingData$Subscription.getOptionId(..));
      L_45b:
        if (if-eqz(MapBuilder.put(..))) goto L_463;
      L_463:
      L_464:
        if (if-eqz(0)) goto L_4a3;
        0.getAddOnProducts();
        if (if-eqz(GooglePurchasingData$Subscription.getAddOnProducts(..))) goto L_4a3;
        new ArrayList();
        Iterable.iterator();
      L_475:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_487;
        Iterable.iterator(..).next();
        if (if-eqz(v9)) goto L_475;
        new ArrayList(..).add(Iterator.next(..));
      L_487:
        new ArrayList(..).iterator();
      L_48b:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4a3;
        ArrayList.iterator(..).next();
        Iterator.next(..).getProductId();
        Iterator.next(..).getOptionId();
        new MapBuilder(..).put(GooglePurchasingData$Subscription.getProductId(..), GooglePurchasingData$Subscription.getOptionId(..));
      L_4a3:
        new MapBuilder(..).b();
        0.getProductType();
        if (if-eqz(Arrays.copyOf(..))) goto L_4b6;
        Arrays.copyOf(..).getReplacementMode();
      L_4b6:
      L_4b7:
        StoreReplacementModeConversionsKt.toStoreReplacementModeOrNull(0);
        new PurchaseContext(GooglePurchasingData.getProductType(..), p4, GooglePurchasingData$Subscription.getOptionId(..), StoreReplacementModeConversionsKt.toStoreReplacementModeOrNull(..), MapBuilder.b(..));
        purchaseContext.put(CollectionsKt.N(..), new PurchaseContext(..));
        new BillingWrapper$makePurchaseAsync$4(BillingAbstract.getPurchasesUpdatedListener(..), String.format(..), Arrays.copyOf(..), p1, p5, 0, p0);
        BillingWrapper.executeRequestOnUIThread$default(BillingAbstract.getPurchasesUpdatedListener(..), 0, new BillingWrapper$makePurchaseAsync$4(..), 1, 0);
        return;
      L_4d5:
        throw new BillingWrapper$makePurchaseAsync$4(..);
      L_4d7:
        ra0.d();
        return;
    }

    public void onBillingServiceDisconnected() {
        new BillingWrapper$onBillingServiceDisconnected$$inlined$log$1(LogIntent.WARNING, this);
        LogIntent.WARNING.ordinal();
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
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
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), new StringBuilder(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1c3;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1c3:
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_1ca;
        diagnosticsTrackerIfEnabled.trackGoogleBillingServiceDisconnected();
      L_1ca:
        return;
    }

    public void onBillingSetupFinished(h20 p0) {
        p0.getClass();
        if (if-eqz(diagnosticsTrackerIfEnabled)) goto L_21;
        c.getClass();
        CollectionsKt.F(serviceRequests);
        a.s(CollectionsKt.F(..), 100);
        a.h(a.s(..));
        diagnosticsTrackerIfEnabled.trackGoogleBillingSetupFinished(a, c, a.h(..));
      L_21:
        new st4(8);
        i = p0;
        e = this;
        VarHandle.storeStoreFence();
        mainHandler.post(new st4(..));
        return;
    }

    public void onPurchasesUpdated(h20 p0, List p1) {
        p0.getClass();
        BillingWrapper.trackPurchaseUpdateReceivedIfNeeded(p0, p1);
        if (if-nez(p1)) goto L_b;
      L_b:
      L_c:
        if (if-nez(a)) goto L_34;
        p1.isEmpty();
        if (if-nez(Collection.isEmpty(..))) goto L_34;
        new ArrayList();
        p1.iterator();
      L_1f:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_222;
        Iterable.iterator(..).next();
        new BillingWrapper$onPurchasesUpdated$1$1(new ArrayList(..), p1, this);
        BillingWrapper.getStoreTransaction(Iterator.next(..), new BillingWrapper$onPurchasesUpdated$1$1(..));
      L_34:
        new BillingWrapper$onPurchasesUpdated$$inlined$log$1(LogIntent.GOOGLE_ERROR, new ArrayList(..), p1);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_fe:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1f7;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1f7:
        new StringBuilder("Error updating purchases. ");
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(new ArrayList(..));
        new StringBuilder(..).append(BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription(..));
        new StringBuilder(..).toString();
        if (if-nez(Iterable.iterator(..))) goto L_212;
        if (if-nez(a)) goto L_212;
      L_212:
        ErrorsKt.billingResponseToPurchasesError(6, "Error: onPurchasesUpdated received an OK BillingResult with a Null purchases list.");
        LogUtilsKt.errorLog(ErrorsKt.billingResponseToPurchasesError(..));
        BillingAbstract.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_222;
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(ErrorsKt.billingResponseToPurchasesError(..));
      L_222:
        return;
    }

    public void queryAllPurchases(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new BillingWrapper$queryAllPurchases$1(this, p2, p1);
        BillingWrapper.queryPurchaseHistoryAsync("subs", new BillingWrapper$queryAllPurchases$1(..), p2);
        return;
    }

    public void queryProductDetailsAsync(ProductType p0, Set p1, Function1 p2, Function1 p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new BillingWrapper$queryProductDetailsAsync$$inlined$log$1(LogIntent.DEBUG, p1);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d6:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cf;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cf:
        BillingWrapper.getAppInBackground();
        new QueryProductDetailsUseCaseParams(dateProvider, diagnosticsTrackerIfEnabled, p1, p0, BillingWrapper.getAppInBackground(..));
        new BillingWrapper$queryProductDetailsAsync$useCase$1(this);
        new BillingWrapper$queryProductDetailsAsync$useCase$2(this);
        new QueryProductDetailsUseCase(new QueryProductDetailsUseCaseParams(..), p2, p3, new BillingWrapper$queryProductDetailsAsync$useCase$1(..), new BillingWrapper$queryProductDetailsAsync$useCase$2(..));
        BillingClientUseCase.run$default(new QueryProductDetailsUseCase(..), 0L, p0, 1, 0);
        return;
    }

    public final void queryPurchaseHistoryAsync(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1(LogIntent.DEBUG, p0);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cc:
        BillingWrapper.getAppInBackground();
        new QueryPurchaseHistoryUseCaseParams(dateProvider, diagnosticsTrackerIfEnabled, p0, BillingWrapper.getAppInBackground(..));
        new BillingWrapper$queryPurchaseHistoryAsync$2(this);
        new BillingWrapper$queryPurchaseHistoryAsync$3(this);
        new QueryPurchaseHistoryUseCase(new QueryPurchaseHistoryUseCaseParams(..), p1, p2, new BillingWrapper$queryPurchaseHistoryAsync$2(..), new BillingWrapper$queryPurchaseHistoryAsync$3(..));
        BillingClientUseCase.run$default(new QueryPurchaseHistoryUseCase(..), 0L, p0, 1, 0);
        return;
    }

    public void queryPurchases(String p0, Function1 p1, Function1 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new BillingWrapper$queryPurchases$$inlined$log$1(LogIntent.DEBUG);
        LogIntent.DEBUG.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_d3:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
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
        if (if-gtz(Enum.compareTo(..))) goto L_1cc;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_1cc:
        BillingWrapper.getAppInBackground();
        new QueryPurchasesUseCaseParams(dateProvider, diagnosticsTrackerIfEnabled, BillingWrapper.getAppInBackground(..));
        new BillingWrapper$queryPurchases$2(this);
        new BillingWrapper$queryPurchases$3(this);
        new QueryPurchasesUseCase(new QueryPurchasesUseCaseParams(..), p1, p2, new BillingWrapper$queryPurchases$2(..), new BillingWrapper$queryPurchases$3(..));
        BillingClientUseCase.run$default(new QueryPurchasesUseCase(..), 0L, dateProvider, 1, 0);
        return;
    }

    public final void setBillingClient(x10 p0) {
        billingClient = p0;
        return;
        throw p0;
    }

    public void showInAppMessagesIfNeeded(Activity p0, List p1, Function0 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_1c;
        LogWrapperKt.getCurrentLogHandler();
        LogHandler.e("[Purchases] - ERROR", "Tried to show in-app messages without specifying any types. Please add what types of in-app message you want to display.", 0);
        return;
      L_1c:
        new HashSet();
        List.iterator();
      L_25:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        List.iterator(..).next();
        Iterator.next(..).getInAppMessageCategoryId$purchases_defaultsRelease();
        Integer.valueOf(InAppMessageType.getInAppMessageCategoryId$purchases_defaultsRelease(..));
        new HashSet(..).add(Integer.valueOf(..));
      L_3d:
        new Object();
        new ArrayList(new HashSet(..));
        Collections.unmodifiableList(new ArrayList(..));
        new ArrayList(Collections.unmodifiableList(..));
        a = new ArrayList(..);
        VarHandle.storeStoreFence();
        new WeakReference("[Purchases] - ERROR");
        new BillingWrapper$showInAppMessagesIfNeeded$2(LogWrapperKt.getCurrentLogHandler(..), new WeakReference(..), new Object(..), p2);
        BillingWrapper.executeRequestOnUIThread$default(LogWrapperKt.getCurrentLogHandler(..), 0, new BillingWrapper$showInAppMessagesIfNeeded$2(..), 1, 0);
        return;
    }

    public void startConnection(long p0) {
        new i20(0);
        e = this;
        VarHandle.storeStoreFence();
        backgroundHandler.postDelayed(new i20(..), p0, v5);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapperKt
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapperKt {
    private static final long RECONNECT_TIMER_MAX_TIME_MILLISECONDS = 900000L;
    private static final long RECONNECT_TIMER_START_MILLISECONDS = 1000L;

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.ErrorsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class ErrorsKt {
    public static final String IN_APP_BILLING_LESS_THAN_3_ERROR_MESSAGE = "Google Play In-app Billing API version is less than 3";

    public static final PurchasesError billingResponseToPurchasesError(int p0, String p1) {
        p1.getClass();
        if (if-eq(p0, 12)) goto L_22;
      L_22:
      L_24:
        new PurchasesError(PurchasesErrorCode.NetworkError, p1);
        return new PurchasesError(..);
    }

    public static final String getBillingResponseCodeName(int p0) {
        if (if-eq(p0, 12)) goto L_34;
        sx2.n("UNKNOWN_BILLING_RESPONSE_CODE (", p0, 41);
        return sx2.n(..);
        return "ITEM_NOT_OWNED";
        return "ITEM_ALREADY_OWNED";
        return "ERROR";
        return "DEVELOPER_ERROR";
        return "ITEM_UNAVAILABLE";
        return "BILLING_UNAVAILABLE";
        return "SERVICE_UNAVAILABLE";
        return "USER_CANCELED";
        return "OK";
        return "SERVICE_DISCONNECTED";
        return "FEATURE_NOT_SUPPORTED";
        return "SERVICE_TIMEOUT";
      L_34:
        return "NETWORK_ERROR";
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.PricingPhaseConversionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class PricingPhaseConversionsKt {
    public static final PricingPhase toRevenueCatPricingPhase(vt4 p0) {
        p0.getClass();
        d.getClass();
        Period.Factory.create(d);
        Integer.valueOf(f);
        RecurrenceModeKt.toRecurrenceMode(Integer.valueOf(..));
        Integer.valueOf(e);
        a.getClass();
        c.getClass();
        new Price(a, b, v7, c);
        new PricingPhase(Period$Factory.create(..), RecurrenceModeKt.toRecurrenceMode(..), Integer.valueOf(..), new Price(..));
        return new PricingPhase(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.ProductTypeConversionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class ProductTypeConversionsKt {
    public static final String toGoogleProductType(ProductType p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_16;
        if (if-eq(Enum.ordinal(..), 2)) goto L_13;
        return 0;
      L_13:
        return "subs";
      L_16:
        return "inapp";
    }

    public static final ProductType toRevenueCatProductType(String p0) {
        Intrinsics.c(p0, "inapp");
        if (if-eqz(Intrinsics.c(..))) goto L_b;
        return ProductType.INAPP;
      L_b:
        Intrinsics.c(ProductType.INAPP, "subs");
        if (if-eqz(Intrinsics.c(..))) goto L_16;
        return ProductType.SUBS;
      L_16:
        return ProductType.UNKNOWN;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.PurchaseContext
// ============================================================
package com.revenuecat.purchases.google;

public final class PurchaseContext {
    private final PresentedOfferingContext presentedOfferingContext;
    private final ProductType productType;
    private final StoreReplacementMode replacementMode;
    private final String selectedSubscriptionOptionId;
    private final Map subscriptionOptionIdForProductIDs;

    public PurchaseContext(ProductType p0, PresentedOfferingContext p1, String p2, StoreReplacementMode p3, Map p4) {
        p0.getClass();
        new Object();
        productType = p0;
        presentedOfferingContext = p1;
        selectedSubscriptionOptionId = p2;
        replacementMode = p3;
        subscriptionOptionIdForProductIDs = p4;
        return;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final ProductType getProductType() {
        return productType;
    }

    public final StoreReplacementMode getReplacementMode() {
        return replacementMode;
    }

    public final String getSelectedSubscriptionOptionId() {
        return selectedSubscriptionOptionId;
    }

    public final Map getSubscriptionOptionIdForProductIDs() {
        return subscriptionOptionIdForProductIDs;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.PurchaseStateConversionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class PurchaseStateConversionsKt {
    public static final int toGooglePurchaseState(PurchaseState p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_1a;
        if (if-ne(Enum.ordinal(..), 3)) goto L_15;
        return 2;
      L_15:
        ra0.d();
        return 0;
      L_1a:
        return 3;
      L_1b:
        return 0;
    }

    public static final PurchaseState toRevenueCatPurchaseState(int p0) {
        if (if-eqz(p0)) goto L_11;
        if (if-eq(p0, 1)) goto L_e;
        if (if-eq(p0, 2)) goto L_b;
        return PurchaseState.UNSPECIFIED_STATE;
      L_b:
        return PurchaseState.PENDING;
      L_e:
        return PurchaseState.PURCHASED;
      L_11:
        return PurchaseState.UNSPECIFIED_STATE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.QueryProductDetailsParamsBuilderException
// ============================================================
package com.revenuecat.purchases.google;

public final class QueryProductDetailsParamsBuilderException extends Exception {
    public QueryProductDetailsParamsBuilderException(String p0, Throwable p1) {
        new Exception(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.StoreProductConversionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class StoreProductConversionsKt {
    private static final Price createOneTimeProductPrice(xt4 p0) {
        ProductTypeConversionsKt.toRevenueCatProductType(d);
        if (if-ne(ProductTypeConversionsKt.toRevenueCatProductType(..), ProductType.INAPP)) goto L_23;
        p0.a();
        if (if-eqz(xt4.a(..))) goto L_23;
        a.getClass();
        c.getClass();
        new Price(a, b, v3, c);
        return new Price(..);
      L_23:
        return b;
    }

    public static final StoreProduct toInAppStoreProduct(xt4 p0) {
        p0.getClass();
        StoreProductConversionsKt.toStoreProduct(p0, EmptyList.d);
        return StoreProductConversionsKt.toStoreProduct(..);
    }

    public static final GoogleStoreProduct toStoreProduct(xt4 p0, List p1) {
        p0.getClass();
        p1.getClass();
        ProductTypeConversionsKt.toRevenueCatProductType(d);
        if (if-ne(ProductTypeConversionsKt.toRevenueCatProductType(..), ProductType.SUBS)) goto L_40;
        ok0.p(p1, 10);
        new ArrayList(ok0.p(..));
        p1.iterator();
      L_20:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        Iterable.iterator(..).next();
        c.getClass();
        SubscriptionOptionConversionsKt.toSubscriptionOption(Iterator.next(..), c, p0);
        new ArrayList(..).add(SubscriptionOptionConversionsKt.toSubscriptionOption(..));
      L_39:
        new SubscriptionOptions(new ArrayList(..));
      L_40:
      L_41:
        if (if-eqz(0)) goto L_48;
        0.getBasePlan();
      L_48:
      L_49:
        if (if-eqz(0)) goto L_56;
        0.getFullPricePhase();
        if (if-eqz(SubscriptionOption.getFullPricePhase(..))) goto L_56;
        PricingPhase.getPrice();
      L_56:
      L_57:
        StoreProductConversionsKt.createOneTimeProductPrice(p0);
        if (if-nez(StoreProductConversionsKt.createOneTimeProductPrice(..))) goto L_63;
        if (if-nez(0)) goto L_60;
        return 0;
      L_60:
      L_61:
      L_63:
      L_65:
        c.getClass();
        if (if-eqz(0)) goto L_74;
        0.getId();
      L_74:
      L_75:
        ProductTypeConversionsKt.toRevenueCatProductType(d);
        f.getClass();
        e.getClass();
        g.getClass();
        if (if-eqz(0)) goto L_96;
        0.getBillingPeriod();
      L_96:
      L_97:
        if (if-eqz(0)) goto L_9d;
        0.getDefaultOffer();
      L_9d:
        new GoogleStoreProduct(c, 0, ProductTypeConversionsKt.toRevenueCatProductType(..), StoreProductConversionsKt.createOneTimeProductPrice(..), f, e, g, 0, 0, SubscriptionOptions.getDefaultOffer(..), p0, 0);
        return new GoogleStoreProduct(..);
    }

    public static final List toStoreProducts(List p0) {
        db0.t(p0);
        p0.iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43a;
        Iterable.iterator(..).next();
        if (if-eqz(j)) goto L_3b;
        new ArrayList();
        j.iterator();
      L_21:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3d;
        Iterable.iterator(..).next();
        Iterator.next(..).getClass();
        SubscriptionOptionConversionsKt.isBasePlan(Iterator.next(..));
        if (if-eqz(SubscriptionOptionConversionsKt.isBasePlan(..))) goto L_21;
        new ArrayList(..).add(Iterator.next(..));
      L_3b:
      L_3d:
        if (if-eqz(j)) goto L_6d;
        new LinkedHashMap();
        j.iterator();
      L_4a:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        Iterable.iterator(..).next();
        new LinkedHashMap(..).get(a);
        if (if-nez(LinkedHashMap.get(..))) goto L_67;
        new ArrayList();
        new LinkedHashMap(..).put(a, new ArrayList(..));
      L_67:
        new ArrayList(..).add(Iterator.next(..));
      L_6d:
        c.c();
      L_71:
        EmptyList.d.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_79;
      L_79:
      L_7a:
        if (if-eqz(0)) goto L_263;
        0.iterator();
      L_84:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8;
        Iterable.iterator(..).next();
        c.c(..).get(a);
        if (if-nez(Map.get(..))) goto L_9c;
      L_9c:
        StoreProductConversionsKt.toStoreProduct(Iterator.next(..), EmptyList.d);
        if (if-eqz(StoreProductConversionsKt.toStoreProduct(..))) goto L_a6;
        db0.t(..).add(StoreProductConversionsKt.toStoreProduct(..));
      L_a6:
        new StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1(LogIntent.RC_ERROR, Iterator.next(..));
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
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
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_167:
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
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
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_84;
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
        if (if-gtz(Enum.compareTo(..))) goto L_84;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
      L_263:
        StoreProductConversionsKt.toInAppStoreProduct(Iterator.next(..));
        if (if-eqz(StoreProductConversionsKt.toInAppStoreProduct(..))) goto L_26e;
        db0.t(..).add(StoreProductConversionsKt.toInAppStoreProduct(..));
      L_26e:
        new StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1(LogIntent.RC_ERROR, Iterator.next(..));
        LogIntent.RC_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), 0);
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_8;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_43a:
        return db0.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.StoreTransactionConversionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class StoreTransactionConversionsKt {
    public static final Purchase getOriginalGooglePurchase(StoreTransaction p0) {
        p0.getClass();
        p0.getSignature();
        if (if-eqz(StoreTransaction.getSignature(..))) goto L_23;
        p0.getPurchaseType();
        if (if-ne(StoreTransaction.getPurchaseType(..), PurchaseType.GOOGLE_PURCHASE)) goto L_13;
      L_13:
      L_14:
        if (if-eqz(0)) goto L_23;
        p0.getOriginalJson();
        StoreTransaction.getOriginalJson(..).toString();
        new Purchase(JSONObject.toString(..), 0);
      L_23:
        return new Purchase(..);
    }

    public static final StoreTransaction toStoreTransaction(Purchase p0, ProductType p1, PresentedOfferingContext p2, String p3, Map p4, StoreReplacementMode p5) {
        p0.getClass();
        p1.getClass();
        c.optString("orderId");
        TextUtils.isEmpty(JSONObject.optString(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_19;
      L_19:
        p0.a();
        c.optLong("purchaseTime");
        p0.b();
        Purchase.b(..).getClass();
        c.optInt("purchaseState", 1);
        if (if-eq(JSONObject.optInt(..), 4)) goto L_37;
      L_37:
      L_38:
        PurchaseStateConversionsKt.toRevenueCatPurchaseState(2);
        c.optBoolean("autoRenewing");
        Boolean.valueOf(JSONObject.optBoolean(..));
        new JSONObject(a);
        new StoreTransaction(0, Purchase.a(..), p1, JSONObject.optLong(..), JSONObject.optLong(..), Purchase.b(..), PurchaseStateConversionsKt.toRevenueCatPurchaseState(..), Boolean.valueOf(..), b, new JSONObject(..), p2, 0, PurchaseType.GOOGLE_PURCHASE, 0, p3);
        return new StoreTransaction(..);
    }

    public static final StoreTransaction toStoreTransaction(Purchase p0, PurchaseContext p1) {
        p0.getClass();
        p1.getClass();
        p1.getProductType();
        p1.getPresentedOfferingContext();
        p1.getSelectedSubscriptionOptionId();
        p1.getSubscriptionOptionIdForProductIDs();
        p1.getReplacementMode();
        StoreTransactionConversionsKt.toStoreTransaction(p0, PurchaseContext.getProductType(..), PurchaseContext.getPresentedOfferingContext(..), PurchaseContext.getSelectedSubscriptionOptionId(..), PurchaseContext.getSubscriptionOptionIdForProductIDs(..), PurchaseContext.getReplacementMode(..));
        return StoreTransactionConversionsKt.toStoreTransaction(..);
    }

    public static StoreTransaction toStoreTransaction$default(Purchase p0, ProductType p1, PresentedOfferingContext p2, String p3, Map p4, StoreReplacementMode p5, int p6, Object p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p6)) goto L_15;
      L_15:
        StoreTransactionConversionsKt.toStoreTransaction(p0, p1, 0, 0, 0, 0);
        return StoreTransactionConversionsKt.toStoreTransaction(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.SubscriptionOptionConversionsKt
// ============================================================
package com.revenuecat.purchases.google;

public final class SubscriptionOptionConversionsKt {
    private static final GoogleInstallmentsInfo getInstallmentsInfo(tt4 p0) {
        new GoogleInstallmentsInfo(a, b);
        return new GoogleInstallmentsInfo(..);
    }

    public static final String getSubscriptionBillingPeriod(wt4 p0) {
        p0.getClass();
        a.getClass();
        CollectionsKt.V(a);
        if (if-eqz(CollectionsKt.V(..))) goto L_15;
        return d;
      L_15:
        return 0;
    }

    public static final boolean isBasePlan(wt4 p0) {
        p0.getClass();
        a.size();
        if (if-ne(ArrayList.size(..), 1)) goto L_f;
        return 1;
      L_f:
        return 0;
    }

    public static final GoogleSubscriptionOption toSubscriptionOption(wt4 p0, String p1, xt4 p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        a.getClass();
        ok0.p(a, 10);
        new ArrayList(ok0.p(..));
        a.iterator();
      L_1f:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_36;
        ArrayList.iterator(..).next();
        Iterator.next(..).getClass();
        PricingPhaseConversionsKt.toRevenueCatPricingPhase(Iterator.next(..));
        new ArrayList(..).add(PricingPhaseConversionsKt.toRevenueCatPricingPhase(..));
      L_36:
        a.getClass();
        e.getClass();
        c.getClass();
        if (if-eqz(f)) goto L_53;
        SubscriptionOptionConversionsKt.getInstallmentsInfo(f);
      L_51:
      L_53:
      L_55:
        new GoogleSubscriptionOption(p1, a, b, new ArrayList(..), e, p2, c, 0, SubscriptionOptionConversionsKt.getInstallmentsInfo(..));
        return new GoogleSubscriptionOption(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.AppClass_007 (orig: a)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.google.AppClass_007
package com.revenuecat.purchases.google;

public final class AppClass_007 /* orig: a */ {
    public Function0 a;

    public final void a(dm2 p0) {
        BillingWrapper$showInAppMessagesIfNeeded$2$2.a(a, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$BillingUnavailable
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$BillingUnavailable extends BillingResponse {
    public static final BillingResponse$BillingUnavailable INSTANCE;

    static <clinit>() {
        new BillingResponse$BillingUnavailable();
        INSTANCE = new BillingResponse$BillingUnavailable(..);
        return;
    }

    private BillingResponse$BillingUnavailable() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$Companion
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$Companion {
    private BillingResponse$Companion() {
        new Object();
        return;
    }

    public BillingResponse$Companion(DefaultConstructorMarker p0) {
        new BillingResponse$Companion();
        return;
    }

    public final BillingResponse fromCode(int p0) {
        if (if-eq(p0, 12)) goto L_2e;
        return BillingResponse$Unknown.INSTANCE;
        return BillingResponse$ItemNotOwned.INSTANCE;
        return BillingResponse$ItemAlreadyOwned.INSTANCE;
        return BillingResponse$Error.INSTANCE;
        return BillingResponse$DeveloperError.INSTANCE;
        return BillingResponse$ItemUnavailable.INSTANCE;
        return BillingResponse$BillingUnavailable.INSTANCE;
        return BillingResponse$ServiceUnavailable.INSTANCE;
        return BillingResponse$UserCanceled.INSTANCE;
        return BillingResponse$OK.INSTANCE;
        return BillingResponse$ServiceDisconnected.INSTANCE;
        return BillingResponse$FeatureNotSupported.INSTANCE;
        return BillingResponse$ServiceUnavailable.INSTANCE;
      L_2e:
        return BillingResponse$NetworkError.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$DeveloperError
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$DeveloperError extends BillingResponse {
    public static final BillingResponse$DeveloperError INSTANCE;

    static <clinit>() {
        new BillingResponse$DeveloperError();
        INSTANCE = new BillingResponse$DeveloperError(..);
        return;
    }

    private BillingResponse$DeveloperError() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$Error
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$Error extends BillingResponse {
    public static final BillingResponse$Error INSTANCE;

    static <clinit>() {
        new BillingResponse$Error();
        INSTANCE = new BillingResponse$Error(..);
        return;
    }

    private BillingResponse$Error() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$FeatureNotSupported
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$FeatureNotSupported extends BillingResponse {
    public static final BillingResponse$FeatureNotSupported INSTANCE;

    static <clinit>() {
        new BillingResponse$FeatureNotSupported();
        INSTANCE = new BillingResponse$FeatureNotSupported(..);
        return;
    }

    private BillingResponse$FeatureNotSupported() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$ItemAlreadyOwned
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$ItemAlreadyOwned extends BillingResponse {
    public static final BillingResponse$ItemAlreadyOwned INSTANCE;

    static <clinit>() {
        new BillingResponse$ItemAlreadyOwned();
        INSTANCE = new BillingResponse$ItemAlreadyOwned(..);
        return;
    }

    private BillingResponse$ItemAlreadyOwned() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$ItemNotOwned
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$ItemNotOwned extends BillingResponse {
    public static final BillingResponse$ItemNotOwned INSTANCE;

    static <clinit>() {
        new BillingResponse$ItemNotOwned();
        INSTANCE = new BillingResponse$ItemNotOwned(..);
        return;
    }

    private BillingResponse$ItemNotOwned() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$ItemUnavailable
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$ItemUnavailable extends BillingResponse {
    public static final BillingResponse$ItemUnavailable INSTANCE;

    static <clinit>() {
        new BillingResponse$ItemUnavailable();
        INSTANCE = new BillingResponse$ItemUnavailable(..);
        return;
    }

    private BillingResponse$ItemUnavailable() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$NetworkError
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$NetworkError extends BillingResponse {
    public static final BillingResponse$NetworkError INSTANCE;

    static <clinit>() {
        new BillingResponse$NetworkError();
        INSTANCE = new BillingResponse$NetworkError(..);
        return;
    }

    private BillingResponse$NetworkError() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.AppClass_008 (orig: BillingResponse$OK)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.google.AppClass_008
package com.revenuecat.purchases.google;

public final class AppClass_008 /* orig: BillingResponse$OK */ extends BillingResponse {
    public static final BillingResponse$OK INSTANCE;

    static <clinit>() {
        new BillingResponse$OK();
        INSTANCE = new BillingResponse$OK(..);
        return;
    }

    private BillingResponse$OK() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$ServiceDisconnected
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$ServiceDisconnected extends BillingResponse {
    public static final BillingResponse$ServiceDisconnected INSTANCE;

    static <clinit>() {
        new BillingResponse$ServiceDisconnected();
        INSTANCE = new BillingResponse$ServiceDisconnected(..);
        return;
    }

    private BillingResponse$ServiceDisconnected() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$ServiceUnavailable
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$ServiceUnavailable extends BillingResponse {
    public static final BillingResponse$ServiceUnavailable INSTANCE;

    static <clinit>() {
        new BillingResponse$ServiceUnavailable();
        INSTANCE = new BillingResponse$ServiceUnavailable(..);
        return;
    }

    private BillingResponse$ServiceUnavailable() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$Unknown
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$Unknown extends BillingResponse {
    public static final BillingResponse$Unknown INSTANCE;

    static <clinit>() {
        new BillingResponse$Unknown();
        INSTANCE = new BillingResponse$Unknown(..);
        return;
    }

    private BillingResponse$Unknown() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingResponse$UserCanceled
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingResponse$UserCanceled extends BillingResponse {
    public static final BillingResponse$UserCanceled INSTANCE;

    static <clinit>() {
        new BillingResponse$UserCanceled();
        INSTANCE = new BillingResponse$UserCanceled(..);
        return;
    }

    private BillingResponse$UserCanceled() {
        new BillingResponse(0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$ClientFactory
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$ClientFactory {
    private final Context context;
    private final boolean pendingTransactionsForPrepaidPlansEnabled;

    public BillingWrapper$ClientFactory(Context p0, boolean p1) {
        p0.getClass();
        new Object();
        context = p0;
        pendingTransactionsForPrepaidPlansEnabled = p1;
        return;
    }

    public final x10 buildClient(kx4 p0) {
        p0.getClass();
        new Object();
        a = pendingTransactionsForPrepaidPlansEnabled;
        VarHandle.storeStoreFence();
        new Object();
        a = context;
        VarHandle.storeStoreFence();
        b = new Object(..);
        c = p0;
        new Object(..).a();
        return w10.a(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$Companion
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$Companion {
    private BillingWrapper$Companion() {
        new Object();
        return;
    }

    public BillingWrapper$Companion(DefaultConstructorMarker p0) {
        new BillingWrapper$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$acknowledge$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$acknowledge$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $token$inlined;

    public BillingWrapper$acknowledge$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $token$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$acknowledge$$inlined$log$1.invoke();
        return BillingWrapper$acknowledge$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Acknowledging purchase with token %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$acknowledge$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$acknowledge$2 extends Lambda {
    public static final BillingWrapper$acknowledge$2 INSTANCE;

    static <clinit>() {
        new BillingWrapper$acknowledge$2();
        INSTANCE = new BillingWrapper$acknowledge$2(..);
        return;
    }

    public BillingWrapper$acknowledge$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$acknowledge$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$acknowledge$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$acknowledge$3 extends FunctionReferenceImpl {
    public BillingWrapper$acknowledge$3(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$acknowledge$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$acknowledge$4
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$acknowledge$4 extends FunctionReferenceImpl {
    public BillingWrapper$acknowledge$4(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$acknowledge$4.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$consumeAndSave$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$consumeAndSave$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public BillingWrapper$consumeAndSave$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$consumeAndSave$$inlined$log$1.invoke();
        return BillingWrapper$consumeAndSave$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Not consuming in-app purchase according to server configuration. This is expected for non-consumable products. The user won't be able to purchase this product again.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$consumeAndSave$addToken$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$consumeAndSave$addToken$1 extends Lambda {
    final StoreTransaction $purchase;
    final BillingWrapper this$0;

    public BillingWrapper$consumeAndSave$addToken$1(BillingWrapper p0, StoreTransaction p1) {
        this$0 = p0;
        $purchase = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$consumeAndSave$addToken$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(String p0) {
        p0.getClass();
        BillingWrapper.access$getDeviceCache$p(this$0);
        $purchase.isAutoRenewing();
        DeviceCache.addSuccessfullyPostedToken(p0, StoreTransaction.isAutoRenewing(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$consumePurchase$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$consumePurchase$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $token$inlined;

    public BillingWrapper$consumePurchase$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $token$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$consumePurchase$$inlined$log$1.invoke();
        return BillingWrapper$consumePurchase$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Consuming purchase with token %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$consumePurchase$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$consumePurchase$2 extends Lambda {
    public static final BillingWrapper$consumePurchase$2 INSTANCE;

    static <clinit>() {
        new BillingWrapper$consumePurchase$2();
        INSTANCE = new BillingWrapper$consumePurchase$2(..);
        return;
    }

    public BillingWrapper$consumePurchase$2() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$consumePurchase$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$consumePurchase$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$consumePurchase$3 extends FunctionReferenceImpl {
    public BillingWrapper$consumePurchase$3(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$consumePurchase$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$consumePurchase$4
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$consumePurchase$4 extends FunctionReferenceImpl {
    public BillingWrapper$consumePurchase$4(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$consumePurchase$4.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final x10 $it$inlined;

    public BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1(LogIntent p0, x10 p1) {
        $intent = p0;
        $it$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1.invoke();
        return BillingWrapper$endConnection$lambda$16$lambda$15$lambda$14$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Ending connection for %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $productId$inlined;
    final ProductType $productType$inlined;

    public BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1(LogIntent p0, String p1, ProductType p2) {
        $intent = p0;
        $productId$inlined = p1;
        $productType$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1.invoke();
        return BillingWrapper$findPurchaseInPurchaseHistory$$inlined$log$1.invoke(..);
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
// CLASS: com.revenuecat.purchases.google.BillingWrapper$findPurchaseInPurchaseHistory$2$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$findPurchaseInPurchaseHistory$2$1 extends Lambda {
    final Function1 $onCompletion;
    final Function1 $onError;
    final String $productId;

    public BillingWrapper$findPurchaseInPurchaseHistory$2$1(Function1 p0, String p1, Function1 p2) {
        $onCompletion = p0;
        $productId = p1;
        $onError = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$findPurchaseInPurchaseHistory$2$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_21;
        Iterable.iterator(..).next();
        Iterator.next(..).getProductIds();
        StoreTransaction.getProductIds(..).contains($productId);
        if (if-eqz(List.contains(..))) goto L_9;
      L_21:
      L_22:
        if (if-eqz(0)) goto L_2c;
        $onCompletion.invoke(0);
        return;
      L_2c:
        Arrays.copyOf(Function1.invoke(..), 1);
        String.format("Couldn't find existing purchase for SKU: %s", Arrays.copyOf(..));
        new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, String.format(..));
        $onError.invoke(new PurchasesError(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$findPurchaseInPurchaseHistory$2$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$findPurchaseInPurchaseHistory$2$2 extends FunctionReferenceImpl {
    public BillingWrapper$findPurchaseInPurchaseHistory$2$2(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$findPurchaseInPurchaseHistory$2$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$findPurchaseInPurchaseHistory$2$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$findPurchaseInPurchaseHistory$2$3 extends FunctionReferenceImpl {
    public BillingWrapper$findPurchaseInPurchaseHistory$2$3(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$findPurchaseInPurchaseHistory$2$3.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getPurchaseType$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$getPurchaseType$1 extends Lambda {
    final Function1 $listener;
    final String $purchaseToken;
    final BillingWrapper this$0;

    public BillingWrapper$getPurchaseType$1(Function1 p0, BillingWrapper p1, String p2) {
        $listener = p0;
        this$0 = p1;
        $purchaseToken = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        BillingWrapper$getPurchaseType$1.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        if (if-eqz(p0)) goto L_a;
        $listener.invoke(ProductType.SUBS);
        return;
      L_a:
        new BillingWrapper$getPurchaseType$1$1($listener);
        BillingWrapper.access$queryPurchaseType(this$0, "inapp", $purchaseToken, $listener, new BillingWrapper$getPurchaseType$1$1(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getPurchaseType$1$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$getPurchaseType$1$1 extends Lambda {
    final Function1 $listener;

    public BillingWrapper$getPurchaseType$1$1(Function1 p0) {
        $listener = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        p0.booleanValue();
        BillingWrapper$getPurchaseType$1$1.invoke(Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(boolean p0) {
        if (if-eqz(p0)) goto L_a;
        $listener.invoke(ProductType.INAPP);
        return;
      L_a:
        $listener.invoke(ProductType.UNKNOWN);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getStoreTransaction$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$getStoreTransaction$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Purchase $purchase$inlined;

    public BillingWrapper$getStoreTransaction$$inlined$log$1(LogIntent p0, Purchase p1) {
        $intent = p0;
        $purchase$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$getStoreTransaction$$inlined$log$1.invoke();
        return BillingWrapper$getStoreTransaction$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        PurchaseExtensionsKt.toHumanReadableDescription($purchase$inlined);
        sx2.t(v8, 1, "BillingWrapper purchases updated: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getStoreTransaction$2$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$getStoreTransaction$2$2 extends Lambda {
    final Function1 $completion;
    final Purchase $purchase;

    public BillingWrapper$getStoreTransaction$2$2(Function1 p0, Purchase p1) {
        $completion = p0;
        $purchase = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$getStoreTransaction$2$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(ProductType p0) {
        p0.getClass();
        StoreTransactionConversionsKt.toStoreTransaction$default($purchase, p0, 0, 0, 0, 0, 30, 0);
        $completion.invoke(StoreTransactionConversionsKt.toStoreTransaction$default(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getStorefront$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$getStorefront$2 extends Lambda {
    final Function1 $onSuccess;

    public BillingWrapper$getStorefront$2(Function1 p0) {
        $onSuccess = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$getStorefront$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(a20 p0) {
        p0.getClass();
        a.getClass();
        $onSuccess.invoke(a);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getStorefront$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$getStorefront$3 extends FunctionReferenceImpl {
    public BillingWrapper$getStorefront$3(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$getStorefront$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$getStorefront$4
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$getStorefront$4 extends FunctionReferenceImpl {
    public BillingWrapper$getStorefront$4(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$getStorefront$4.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$launchBillingFlow$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$launchBillingFlow$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public BillingWrapper$launchBillingFlow$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$launchBillingFlow$$inlined$log$1.invoke();
        return BillingWrapper$launchBillingFlow$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Activity passed into launchBillingFlow has a null intent, which may cause a crash. See https://github.com/RevenueCat/purchases-android/issues/381 for more information.");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$launchBillingFlow$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$launchBillingFlow$2 extends Lambda {
    final Activity $activity;
    final d20 $params;

    public BillingWrapper$launchBillingFlow$2(Activity p0, d20 p1) {
        $activity = p0;
        $params = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$launchBillingFlow$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        p0.e($activity, $params);
        if (if-eqz(a)) goto L_11;
      L_11:
      L_12:
        if (if-eqz(0)) goto L_1d5;
        new BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1(LogIntent.GOOGLE_ERROR, 0);
        LogIntent.GOOGLE_ERROR.ordinal();
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke();
        LogHandler.e("[Purchases] - ERROR", Function0.invoke(..), 0);
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.INFO);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.INFO, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.i(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.WARN, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.w(db0.g(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Function0.invoke(..).invoke();
        LogHandler.e(LogWrapperKt.getCurrentLogHandler(..), Function0.invoke(..), Function0.invoke(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_1d5;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        Function0.invoke(..).invoke();
        LogHandler.d(db0.g(..), Function0.invoke(..));
      L_1d5:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;

    public BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1(LogIntent p0, h20 p1) {
        $intent = p0;
        $billingResult$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1.invoke();
        return BillingWrapper$launchBillingFlow$2$invoke$lambda$2$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $billingResult$inlined.getClass();
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription($billingResult$inlined);
        sx2.t(v8, 1, "Failed to launch billing intent. %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$makePurchaseAsync$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$makePurchaseAsync$$inlined$log$1 extends Lambda {
    final GooglePurchasingData $googlePurchasingData$inlined;
    final LogIntent $intent;
    final ReplaceProductInfo $replaceProductInfo$inlined;

    public BillingWrapper$makePurchaseAsync$$inlined$log$1(LogIntent p0, ReplaceProductInfo p1, GooglePurchasingData p2) {
        $intent = p0;
        $replaceProductInfo$inlined = p1;
        $googlePurchasingData$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$makePurchaseAsync$$inlined$log$1.invoke();
        return BillingWrapper$makePurchaseAsync$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $replaceProductInfo$inlined.getOldPurchase();
        StoreTransaction.getProductIds();
        StoreTransaction.getProductIds(..).get(0);
        $googlePurchasingData$inlined.getProductId();
        sx2.t(v8, 2, "Moving from old SKU %s to sku %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$makePurchaseAsync$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$makePurchaseAsync$$inlined$log$2 extends Lambda {
    final GooglePurchasingData $googlePurchasingData$inlined;
    final LogIntent $intent;

    public BillingWrapper$makePurchaseAsync$$inlined$log$2(LogIntent p0, GooglePurchasingData p1) {
        $intent = p0;
        $googlePurchasingData$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$makePurchaseAsync$$inlined$log$2.invoke();
        return BillingWrapper$makePurchaseAsync$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        $googlePurchasingData$inlined.getProductId();
        sx2.t(v8, 1, "Purchasing product: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$makePurchaseAsync$4
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$makePurchaseAsync$4 extends Lambda {
    final Activity $activity;
    final String $appUserID;
    final GooglePurchasingData $googlePurchasingData;
    final Boolean $isPersonalizedPrice;
    final PurchasingData $purchasingData;
    final ReplaceProductInfo $replaceProductInfo;
    final BillingWrapper this$0;

    public BillingWrapper$makePurchaseAsync$4(BillingWrapper p0, PurchasingData p1, ReplaceProductInfo p2, String p3, Boolean p4, GooglePurchasingData p5, Activity p6) {
        this$0 = p0;
        $purchasingData = p1;
        $replaceProductInfo = p2;
        $appUserID = p3;
        $isPersonalizedPrice = p4;
        $googlePurchasingData = p5;
        $activity = p6;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$makePurchaseAsync$4.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        BillingWrapper.access$buildPurchaseParams(this$0, $purchasingData, $replaceProductInfo, $appUserID, $isPersonalizedPrice);
        if (if-eqz($purchasingData)) goto L_43;
        if (if-eqz($replaceProductInfo)) goto L_2f;
        $replaceProductInfo.getOldPurchase();
        if (if-eqz(ReplaceProductInfo.getOldPurchase(..))) goto L_2f;
        StoreTransaction.getProductIds();
        if (if-eqz(StoreTransaction.getProductIds(..))) goto L_2f;
        CollectionsKt.firstOrNull(StoreTransaction.getProductIds(..));
      L_2f:
      L_30:
        BillingWrapper.access$trackPurchaseStartIfNeeded(this$0, $googlePurchasingData, 0);
        Result$Success.getValue();
        BillingWrapper.access$launchBillingFlow(this$0, $activity, Result$Success.getValue(..));
        return;
      L_43:
        if (if-eqz(this$0)) goto L_5a;
        this$0.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_5a;
        Result$Success.getValue(..).getValue();
        BillingAbstract$PurchasesUpdatedListener.onPurchasesFailedToUpdate(Result$Error.getValue(..));
      L_5a:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onBillingServiceDisconnected$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$onBillingServiceDisconnected$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final BillingWrapper this$0;

    public BillingWrapper$onBillingServiceDisconnected$$inlined$log$1(LogIntent p0, BillingWrapper p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$onBillingServiceDisconnected$$inlined$log$1.invoke();
        return BillingWrapper$onBillingServiceDisconnected$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        this$0.getBillingClient();
        if (if-eqz(BillingWrapper.getBillingClient(..))) goto L_2b;
        BillingWrapper.getBillingClient(..).toString();
      L_2b:
      L_2c:
        sx2.t(v8, 1, "Billing Service disconnected for %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final BillingWrapper this$0;

    public BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1(LogIntent p0, BillingWrapper p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1.invoke();
        return BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        this$0.getBillingClient();
        if (if-eqz(BillingWrapper.getBillingClient(..))) goto L_2b;
        BillingWrapper.getBillingClient(..).toString();
      L_2b:
      L_2c:
        sx2.t(v8, 1, "Billing Service Setup finished for %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;

    public BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2(LogIntent p0, h20 p1) {
        $intent = p0;
        $billingResult$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2.invoke();
        return BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription($billingResult$inlined);
        sx2.t(v8, 1, "Billing Service Setup finished with error code: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;

    public BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3(LogIntent p0, h20 p1) {
        $intent = p0;
        $billingResult$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3.invoke();
        return BillingWrapper$onBillingSetupFinished$lambda$42$$inlined$log$3.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription($billingResult$inlined);
        sx2.t(v8, 1, "Billing Service Setup finished with error code: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onPurchasesUpdated$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$onPurchasesUpdated$$inlined$log$1 extends Lambda {
    final h20 $billingResult$inlined;
    final LogIntent $intent;
    final List $notNullPurchasesList$inlined;

    public BillingWrapper$onPurchasesUpdated$$inlined$log$1(LogIntent p0, h20 p1, List p2) {
        $intent = p0;
        $billingResult$inlined = p1;
        $notNullPurchasesList$inlined = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$onPurchasesUpdated$$inlined$log$1.invoke();
        return BillingWrapper$onPurchasesUpdated$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingResultExtensionsBillingIndependentKt.toHumanReadableDescription($billingResult$inlined);
        Arrays.copyOf(v1, 1);
        String.format("BillingWrapper purchases failed to update: %s", Arrays.copyOf(..));
        $notNullPurchasesList$inlined.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_3d;
      L_3b:
      L_3d:
      L_3f:
        if (if-eqz($notNullPurchasesList$inlined)) goto L_54;
        CollectionsKt.S($notNullPurchasesList$inlined, ", ", 0, 0, BillingWrapper$onPurchasesUpdated$2$2$1.INSTANCE, 30);
        " Purchases:".concat(CollectionsKt.S(..));
      L_54:
      L_56:
        String.format(..).concat(" No purchases received");
        new StringBuilder(..).append(String.concat(..));
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onPurchasesUpdated$1$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$onPurchasesUpdated$1$1 extends Lambda {
    final List $notNullPurchasesList;
    final List $storeTransactions;
    final BillingWrapper this$0;

    public BillingWrapper$onPurchasesUpdated$1$1(List p0, List p1, BillingWrapper p2) {
        $storeTransactions = p0;
        $notNullPurchasesList = p1;
        this$0 = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$onPurchasesUpdated$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(StoreTransaction p0) {
        p0.getClass();
        $storeTransactions.add(p0);
        $storeTransactions.size();
        $notNullPurchasesList.size();
        if (if-ne(List.size(..), List.size(..))) goto L_23;
        this$0.getPurchasesUpdatedListener();
        if (if-eqz(BillingAbstract.getPurchasesUpdatedListener(..))) goto L_23;
        BillingAbstract$PurchasesUpdatedListener.onPurchasesUpdated($storeTransactions);
      L_23:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$onPurchasesUpdated$2$2$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$onPurchasesUpdated$2$2$1 extends Lambda {
    public static final BillingWrapper$onPurchasesUpdated$2$2$1 INSTANCE;

    static <clinit>() {
        new BillingWrapper$onPurchasesUpdated$2$2$1();
        INSTANCE = new BillingWrapper$onPurchasesUpdated$2$2$1(..);
        return;
    }

    public BillingWrapper$onPurchasesUpdated$2$2$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(Purchase p0) {
        p0.getClass();
        PurchaseExtensionsKt.toHumanReadableDescription(p0);
        return PurchaseExtensionsKt.toHumanReadableDescription(..);
    }

    public Object invoke(Object p0) {
        BillingWrapper$onPurchasesUpdated$2$2$1.invoke(p0);
        return BillingWrapper$onPurchasesUpdated$2$2$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$performStartConnection$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$performStartConnection$$inlined$log$1 extends Lambda {
    final x10 $clientToStart$inlined;
    final LogIntent $intent;

    public BillingWrapper$performStartConnection$$inlined$log$1(LogIntent p0, x10 p1) {
        $intent = p0;
        $clientToStart$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$performStartConnection$$inlined$log$1.invoke();
        return BillingWrapper$performStartConnection$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Starting connection for %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$performStartConnection$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$performStartConnection$$inlined$log$2 extends Lambda {
    final IllegalStateException $e$inlined;
    final LogIntent $intent;

    public BillingWrapper$performStartConnection$$inlined$log$2(LogIntent p0, IllegalStateException p1) {
        $intent = p0;
        $e$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$performStartConnection$$inlined$log$2.invoke();
        return BillingWrapper$performStartConnection$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "There was an IllegalStateException when connecting to BillingClient. This has been reported to occur on Samsung devices in unknown circumstances.\nException: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryAllPurchases$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryAllPurchases$1 extends Lambda {
    final Function1 $onReceivePurchaseHistory;
    final Function1 $onReceivePurchaseHistoryError;
    final BillingWrapper this$0;

    public BillingWrapper$queryAllPurchases$1(BillingWrapper p0, Function1 p1, Function1 p2) {
        this$0 = p0;
        $onReceivePurchaseHistoryError = p1;
        $onReceivePurchaseHistory = p2;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryAllPurchases$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        new BillingWrapper$queryAllPurchases$1$1($onReceivePurchaseHistory, p0);
        this$0.queryPurchaseHistoryAsync("inapp", new BillingWrapper$queryAllPurchases$1$1(..), $onReceivePurchaseHistoryError);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryAllPurchases$1$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryAllPurchases$1$1 extends Lambda {
    final Function1 $onReceivePurchaseHistory;
    final List $subsPurchasesList;

    public BillingWrapper$queryAllPurchases$1$1(Function1 p0, List p1) {
        $onReceivePurchaseHistory = p0;
        $subsPurchasesList = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryAllPurchases$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(List p0) {
        p0.getClass();
        CollectionsKt.Z(p0, $subsPurchasesList);
        $onReceivePurchaseHistory.invoke(CollectionsKt.Z(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryProductDetailsAsync$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$queryProductDetailsAsync$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final Set $productIds$inlined;

    public BillingWrapper$queryProductDetailsAsync$$inlined$log$1(LogIntent p0, Set p1) {
        $intent = p0;
        $productIds$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$queryProductDetailsAsync$$inlined$log$1.invoke();
        return BillingWrapper$queryProductDetailsAsync$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        CollectionsKt.S($productIds$inlined, 0, 0, 0, 0, 63);
        sx2.t(v8, 1, "Requesting products from the store with identifiers: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryProductDetailsAsync$useCase$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryProductDetailsAsync$useCase$1 extends FunctionReferenceImpl {
    public BillingWrapper$queryProductDetailsAsync$useCase$1(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryProductDetailsAsync$useCase$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryProductDetailsAsync$useCase$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryProductDetailsAsync$useCase$2 extends FunctionReferenceImpl {
    public BillingWrapper$queryProductDetailsAsync$useCase$2(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$queryProductDetailsAsync$useCase$2.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final String $productType$inlined;

    public BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1(LogIntent p0, String p1) {
        $intent = p0;
        $productType$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1.invoke();
        return BillingWrapper$queryPurchaseHistoryAsync$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Querying purchase history for type %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseHistoryAsync$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchaseHistoryAsync$2 extends FunctionReferenceImpl {
    public BillingWrapper$queryPurchaseHistoryAsync$2(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryPurchaseHistoryAsync$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseHistoryAsync$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchaseHistoryAsync$3 extends FunctionReferenceImpl {
    public BillingWrapper$queryPurchaseHistoryAsync$3(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$queryPurchaseHistoryAsync$3.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseType$1
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchaseType$1 extends Lambda {
    final String $purchaseToken;
    final Function1 $resultHandler;

    public BillingWrapper$queryPurchaseType$1(Function1 p0, String p1) {
        $resultHandler = p0;
        $purchaseToken = p1;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryPurchaseType$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Map p0) {
        p0.getClass();
        p0.values();
        if (if-eqz(v1)) goto L_1c;
        Map.values(..).isEmpty();
        if (if-eqz(Collection.isEmpty(..))) goto L_1c;
      L_1c:
        Map.values(..).iterator();
      L_20:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_37;
        Iterable.iterator(..).next();
        Iterator.next(..).getPurchaseToken();
        Intrinsics.c(StoreTransaction.getPurchaseToken(..), $purchaseToken);
        if (if-eqz(Intrinsics.c(..))) goto L_20;
      L_37:
        Boolean.valueOf(1);
        $resultHandler.invoke(Boolean.valueOf(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseType$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchaseType$2 extends Lambda {
    final Function1 $listener;

    public BillingWrapper$queryPurchaseType$2(Function1 p0) {
        $listener = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryPurchaseType$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        p0.getClass();
        LogUtilsKt.errorLog(p0);
        $listener.invoke(ProductType.UNKNOWN);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseType$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchaseType$3 extends FunctionReferenceImpl {
    public BillingWrapper$queryPurchaseType$3(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryPurchaseType$3.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchaseType$4
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchaseType$4 extends FunctionReferenceImpl {
    public BillingWrapper$queryPurchaseType$4(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$queryPurchaseType$4.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchases$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$queryPurchases$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public BillingWrapper$queryPurchases$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$queryPurchases$$inlined$log$1.invoke();
        return BillingWrapper$queryPurchases$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" Querying purchases");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchases$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchases$2 extends FunctionReferenceImpl {
    public BillingWrapper$queryPurchases$2(Object p0) {
        new FunctionReference(1, p0, BillingWrapper.class, "withConnectedClient", "withConnectedClient(Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$queryPurchases$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Function1 p0) {
        p0.getClass();
        BillingWrapper.access$withConnectedClient(receiver, p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$queryPurchases$3
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$queryPurchases$3 extends FunctionReferenceImpl {
    public BillingWrapper$queryPurchases$3(Object p0) {
        new FunctionReference(2, p0, BillingWrapper.class, "executeRequestOnUIThread", "executeRequestOnUIThread(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", 0);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        BillingWrapper$queryPurchases$3.invoke(p0, p1);
        return Unit.a;
    }

    public final void invoke(Long p0, Function1 p1) {
        p1.getClass();
        BillingWrapper.access$executeRequestOnUIThread(receiver, p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1 extends Lambda {
    final LogIntent $intent;

    public BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1(LogIntent p0) {
        $intent = p0;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1.invoke();
        return BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        CollectionsKt.S(..).concat(" BillingClient connection retry already scheduled. Ignoring");
        return String.concat(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2 extends Lambda {
    final LogIntent $intent;
    final BillingWrapper this$0;

    public BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2(LogIntent p0, BillingWrapper p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2.invoke();
        return BillingWrapper$retryBillingServiceConnectionWithExponentialBackoff$$inlined$log$2.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingWrapper.access$getReconnectMilliseconds$p(this$0);
        Long.valueOf(BillingWrapper.access$getReconnectMilliseconds$p(..), LogIntent.getEmojiList(..));
        sx2.t(v8, 1, "Retrying BillingClient connection after backoff of %s milliseconds.", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$showInAppMessagesIfNeeded$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$showInAppMessagesIfNeeded$2 extends Lambda {
    final cm2 $inAppMessageParams;
    final Function0 $subscriptionStatusChange;
    final WeakReference $weakActivity;
    final BillingWrapper this$0;

    public BillingWrapper$showInAppMessagesIfNeeded$2(BillingWrapper p0, WeakReference p1, cm2 p2, Function0 p3) {
        this$0 = p0;
        $weakActivity = p1;
        $inAppMessageParams = p2;
        $subscriptionStatusChange = p3;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$showInAppMessagesIfNeeded$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(PurchasesError p0) {
        if (if-eqz(p0)) goto L_1c;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v4, 1);
        String.format("Error connecting to billing client to display in-app messages: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return;
      L_1c:
        new BillingWrapper$showInAppMessagesIfNeeded$2$2($weakActivity, $inAppMessageParams, $subscriptionStatusChange);
        BillingWrapper.access$withConnectedClient(this$0, new BillingWrapper$showInAppMessagesIfNeeded$2$2(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$showInAppMessagesIfNeeded$2$2
// ============================================================
package com.revenuecat.purchases.google;

final class BillingWrapper$showInAppMessagesIfNeeded$2$2 extends Lambda {
    final cm2 $inAppMessageParams;
    final Function0 $subscriptionStatusChange;
    final WeakReference $weakActivity;

    public BillingWrapper$showInAppMessagesIfNeeded$2$2(WeakReference p0, cm2 p1, Function0 p2) {
        $weakActivity = p0;
        $inAppMessageParams = p1;
        $subscriptionStatusChange = p2;
        new Lambda(1);
        return;
    }

    public static void a(Function0 p0, dm2 p1) {
        BillingWrapper$showInAppMessagesIfNeeded$2$2.invoke$lambda$8(p0, p1);
        return;
    }

    private static final void invoke$lambda$8(Function0 p0, dm2 p1) {
        p1.getClass();
        if (if-eqz(a)) goto L_49;
        if (if-eq(a, 1)) goto L_29;
        LogWrapperKt.getCurrentLogHandler();
        Integer.valueOf(a);
        Arrays.copyOf(v4, 1);
        String.format("Unexpected billing code: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), 0);
        return;
      L_29:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_45;
        new StringBuilder("[Purchases] - ERROR");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Subscription status was updated from in-app message.");
      L_45:
        Function0.invoke();
        return;
      L_49:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_70;
        new StringBuilder("Subscription status was updated from in-app message.");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "No Google Play in-app message was available.");
      L_70:
        return;
    }

    public Object invoke(Object p0) {
        BillingWrapper$showInAppMessagesIfNeeded$2$2.invoke(p0);
        return Unit.a;
    }

    public final void invoke(x10 p0) {
        p0.getClass();
        $weakActivity.get();
        if (if-nez(Reference.get(..))) goto L_2c;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_a2;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Activity is null, not showing Google Play in-app message.");
        return;
      L_2c:
        new StringBuilder(..).isFinishing();
        if (if-eqz(Activity.isFinishing(..))) goto L_4f;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_a2;
        new StringBuilder("Activity is null, not showing Google Play in-app message.");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Activity is finishing, not showing Google Play in-app message.");
        return;
      L_4f:
        new StringBuilder(..).isDestroyed();
        if (if-eqz(Activity.isDestroyed(..))) goto L_72;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_a2;
        new StringBuilder("Activity is finishing, not showing Google Play in-app message.");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Activity is destroyed, not showing Google Play in-app message.");
        return;
      L_72:
        new StringBuilder(..).getWindow();
        if (if-eqz(Activity.getWindow(..))) goto L_83;
        Activity.getWindow(..).peekDecorView();
        if (if-eqz(Window.peekDecorView(..))) goto L_83;
        Window.peekDecorView(..).getWindowToken();
      L_83:
      L_84:
        if (if-nez(0)) goto L_a3;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_a2;
        new StringBuilder("Activity is destroyed, not showing Google Play in-app message.");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Activity is not attached to a window, not showing Google Play in-app message.");
      L_a2:
        return;
      L_a3:
        new Object();
        a = $subscriptionStatusChange;
        VarHandle.storeStoreFence();
        x10.h(new StringBuilder(..), $inAppMessageParams, new Object(..));
        return;
        LogWrapperKt.getCurrentLogHandler();
        Arrays.copyOf(v1, 1);
        String.format("Error showing Google Play in-app message: %s", Arrays.copyOf(..));
        LogHandler.e("[Purchases] - ERROR", String.format(..), $subscriptionStatusChange);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.BillingWrapper$withConnectedClient$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class BillingWrapper$withConnectedClient$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final BillingWrapper this$0;

    public BillingWrapper$withConnectedClient$$inlined$log$1(LogIntent p0, BillingWrapper p1) {
        $intent = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BillingWrapper$withConnectedClient$$inlined$log$1.invoke();
        return BillingWrapper$withConnectedClient$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        BillingWrapper.access$getStackTrace(this$0);
        sx2.t(v8, 1, "Billing is disconnected and purchase methods won't work. Stacktrace: %s", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final xt4 $productDetails$inlined;

    public StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1(LogIntent p0, xt4 p1) {
        $intent = p0;
        $productDetails$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1.invoke();
        return StoreProductConversionsKt$toStoreProducts$lambda$10$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Error finding a price for %s.", new StringBuilder(..));
        return sx2.t(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.google.StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1
// ============================================================
package com.revenuecat.purchases.google;

public final class StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1 extends Lambda {
    final LogIntent $intent;
    final xt4 $productDetails$inlined;

    public StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1(LogIntent p0, xt4 p1) {
        $intent = p0;
        $productDetails$inlined = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1.invoke();
        return StoreProductConversionsKt$toStoreProducts$lambda$10$lambda$7$$inlined$log$1.invoke(..);
    }

    public final String invoke() {
        new StringBuilder();
        $intent.getEmojiList();
        CollectionsKt.S(LogIntent.getEmojiList(..), "", 0, 0, 0, 62);
        new StringBuilder(..).append(CollectionsKt.S(..));
        new StringBuilder(..).append(32);
        sx2.t(StringBuilder.append(..), 1, "Error finding a price for %s.", new StringBuilder(..));
        return sx2.t(..);
    }

}

