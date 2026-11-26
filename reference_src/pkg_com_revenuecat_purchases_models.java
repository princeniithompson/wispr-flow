// Package bundle: com.revenuecat.purchases.models (66 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.models.BillingFeature
// ============================================================
package com.revenuecat.purchases.models;

public final class BillingFeature extends Enum {
    private static final BillingFeature[] $VALUES;
    public static final BillingFeature PRICE_CHANGE_CONFIRMATION;
    public static final BillingFeature SUBSCRIPTIONS;
    public static final BillingFeature SUBSCRIPTIONS_UPDATE;
    private final String playBillingClientName;

    private static final BillingFeature[] $values() {
        return v0;
    }

    static <clinit>() {
        new BillingFeature("SUBSCRIPTIONS", 0, "subscriptions");
        SUBSCRIPTIONS = new BillingFeature(..);
        new BillingFeature("SUBSCRIPTIONS_UPDATE", 1, "subscriptionsUpdate");
        SUBSCRIPTIONS_UPDATE = new BillingFeature(..);
        new BillingFeature("PRICE_CHANGE_CONFIRMATION", 2, "priceChangeConfirmation");
        PRICE_CHANGE_CONFIRMATION = new BillingFeature(..);
        BillingFeature.$values();
        $VALUES = BillingFeature.$values(..);
        return;
    }

    private BillingFeature(String p0, int p1, String p2) {
        new Enum(p0, p1);
        playBillingClientName = p2;
        return;
    }

    public static BillingFeature valueOf(String p0) {
        Enum.valueOf(BillingFeature.class, p0);
        return Enum.valueOf(..);
    }

    public static BillingFeature[] values() {
        BillingFeature.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getPlayBillingClientName() {
        return playBillingClientName;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum
// ============================================================
package com.revenuecat.purchases.models;

public final class Checksum {
    private static final KSerializer[] $childSerializers;
    public static final Checksum$Companion Companion;
    private final Checksum$Algorithm algorithm;
    private final String value;

    static <clinit>() {
        new Checksum$Companion(0);
        Companion = new Checksum$Companion(..);
        Checksum$Algorithm.Companion.serializer();
        $childSerializers = 2;
        return;
    }

    public Checksum(int p0, Checksum$Algorithm p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        algorithm = p1;
        value = p2;
        return;
      L_d:
        Checksum$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 3, Checksum$$serializer.getDescriptor(..));
        throw 0;
    }

    public Checksum(Checksum$Algorithm p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        algorithm = p0;
        value = p1;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return Checksum.$childSerializers;
    }

    public static Checksum copy$default(Checksum p0, Checksum$Algorithm p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(algorithm, value);
        return Checksum.copy(..);
    }

    public static void getAlgorithm$annotations() {
        return;
    }

    public static void getValue$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(Checksum p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, Checksum.$childSerializers, algorithm);
        p1.U(p2, 1, value);
        return;
    }

    public final Checksum$Algorithm component1() {
        return algorithm;
    }

    public final String component2() {
        return value;
    }

    public final Checksum copy(Checksum$Algorithm p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Checksum(p0, p1);
        return new Checksum(..);
    }

    public boolean equals(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        String.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        db0.C(value, Locale.ROOT, String.toLowerCase(..));
        if (if-eqz(db0.C(..))) goto L_24;
        if (if-eq(algorithm, algorithm)) goto L_22;
      L_22:
        return 1;
      L_24:
        return 0;
    }

    public final Checksum$Algorithm getAlgorithm() {
        return algorithm;
    }

    public final String getValue() {
        return value;
    }

    public int hashCode() {
        algorithm.hashCode();
        String.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Checksum(algorithm=");
        new StringBuilder(..).append(algorithm);
        new StringBuilder(..).append(", value=");
        sx2.r(new StringBuilder(..), value, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.ChecksumKt
// ============================================================
package com.revenuecat.purchases.models;

public final class ChecksumKt {
    public static final String toHexString(byte[] p0) {
        p0.getClass();
        yp.E(p0, ChecksumKt$toHexString$1.INSTANCE);
        return yp.E(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.ComparableData
// ============================================================
package com.revenuecat.purchases.models;

final class ComparableData {
    private final Boolean isAutoRenewing;
    private final String marketplace;
    private final String orderId;
    private final PresentedOfferingContext presentedOfferingContext;
    private final List productIds;
    private final PurchaseState purchaseState;
    private final long purchaseTime;
    private final String purchaseToken;
    private final PurchaseType purchaseType;
    private final String signature;
    private final String storeUserID;
    private final String subscriptionOptionId;
    private final ProductType type;

    public ComparableData(StoreTransaction p0) {
        p0.getClass();
        p0.getOrderId();
        p0.getProductIds();
        p0.getType();
        p0.getPurchaseTime();
        p0.getPurchaseToken();
        p0.getPurchaseState();
        p0.isAutoRenewing();
        p0.getSignature();
        p0.getPresentedOfferingContext();
        p0.getStoreUserID();
        p0.getPurchaseType();
        p0.getMarketplace();
        p0.getSubscriptionOptionId();
        new ComparableData(StoreTransaction.getOrderId(..), StoreTransaction.getProductIds(..), StoreTransaction.getType(..), StoreTransaction.getPurchaseTime(..), v5, StoreTransaction.getPurchaseToken(..), StoreTransaction.getPurchaseState(..), StoreTransaction.isAutoRenewing(..), StoreTransaction.getSignature(..), StoreTransaction.getPresentedOfferingContext(..), StoreTransaction.getStoreUserID(..), StoreTransaction.getPurchaseType(..), StoreTransaction.getMarketplace(..), StoreTransaction.getSubscriptionOptionId(..));
        return;
    }

    public ComparableData(String p0, List p1, ProductType p2, long p3, String p4, PurchaseState p5, Boolean p6, String p7, PresentedOfferingContext p8, String p9, PurchaseType p10, String p11, String p12) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p10.getClass();
        new Object();
        orderId = p0;
        productIds = p1;
        type = p2;
        purchaseTime = p3;
        purchaseToken = p4;
        purchaseState = p5;
        isAutoRenewing = p6;
        signature = p7;
        presentedOfferingContext = p8;
        storeUserID = p9;
        purchaseType = p10;
        marketplace = p11;
        subscriptionOptionId = p12;
        return;
    }

    public static ComparableData copy$default(ComparableData p0, String p1, List p2, ProductType p3, long p4, String p5, PurchaseState p6, Boolean p7, String p8, PresentedOfferingContext p9, String p10, PurchaseType p11, String p12, String p13, int p14, Object p15) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_a:
        if (if-eqz(v2)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v3)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(v4)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(v6)) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(v7)) goto L_35;
      L_35:
      L_37:
        if (if-eqz(v8)) goto L_3e;
      L_3e:
      L_40:
        if (if-eqz(v9)) goto L_47;
      L_47:
      L_49:
        if (if-eqz(v10)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v11)) goto L_59;
      L_59:
      L_5b:
        if (if-eqz(v12)) goto L_62;
      L_62:
      L_64:
        if (if-eqz(v13)) goto L_6b;
      L_6b:
      L_6d:
        if (if-eqz(p14)) goto L_8f;
      L_75:
      L_8f:
      L_92:
        p0.copy(p1, p2, p3, p4, p5, p5, p6, p7, p8, p9, p10, p11, p12, p12);
        return ComparableData.copy(..);
    }

    public final String component1() {
        return orderId;
    }

    public final String component10() {
        return storeUserID;
    }

    public final PurchaseType component11() {
        return purchaseType;
    }

    public final String component12() {
        return marketplace;
    }

    public final String component13() {
        return subscriptionOptionId;
    }

    public final List component2() {
        return productIds;
    }

    public final ProductType component3() {
        return type;
    }

    public final long component4() {
        return purchaseTime;
    }

    public final String component5() {
        return purchaseToken;
    }

    public final PurchaseState component6() {
        return purchaseState;
    }

    public final Boolean component7() {
        return isAutoRenewing;
    }

    public final String component8() {
        return signature;
    }

    public final PresentedOfferingContext component9() {
        return presentedOfferingContext;
    }

    public final ComparableData copy(String p0, List p1, ProductType p2, long p3, String p4, PurchaseState p5, Boolean p6, String p7, PresentedOfferingContext p8, String p9, PurchaseType p10, String p11, String p12) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p10.getClass();
        new ComparableData(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return new ComparableData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(orderId, orderId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(productIds, productIds);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(type, type)) goto L_29;
        return 0;
      L_29:
        if (if-eqz(type)) goto L_32;
        return 0;
      L_32:
        Intrinsics.c(purchaseToken, purchaseToken);
        if (if-nez(Intrinsics.c(..))) goto L_3d;
        return 0;
      L_3d:
        if (if-eq(purchaseState, purchaseState)) goto L_44;
        return 0;
      L_44:
        Intrinsics.c(isAutoRenewing, isAutoRenewing);
        if (if-nez(Intrinsics.c(..))) goto L_4f;
        return 0;
      L_4f:
        Intrinsics.c(signature, signature);
        if (if-nez(Intrinsics.c(..))) goto L_5a;
        return 0;
      L_5a:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_65;
        return 0;
      L_65:
        Intrinsics.c(storeUserID, storeUserID);
        if (if-nez(Intrinsics.c(..))) goto L_70;
        return 0;
      L_70:
        if (if-eq(purchaseType, purchaseType)) goto L_77;
        return 0;
      L_77:
        Intrinsics.c(marketplace, marketplace);
        if (if-nez(Intrinsics.c(..))) goto L_82;
        return 0;
      L_82:
        Intrinsics.c(subscriptionOptionId, subscriptionOptionId);
        if (if-nez(Intrinsics.c(..))) goto L_8d;
        return 0;
      L_8d:
        return 1;
    }

    public final String getMarketplace() {
        return marketplace;
    }

    public final String getOrderId() {
        return orderId;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final List getProductIds() {
        return productIds;
    }

    public final PurchaseState getPurchaseState() {
        return purchaseState;
    }

    public final long getPurchaseTime() {
        return purchaseTime;
    }

    public final String getPurchaseToken() {
        return purchaseToken;
    }

    public final PurchaseType getPurchaseType() {
        return purchaseType;
    }

    public final String getSignature() {
        return signature;
    }

    public final String getStoreUserID() {
        return storeUserID;
    }

    public final String getSubscriptionOptionId() {
        return subscriptionOptionId;
    }

    public final ProductType getType() {
        return type;
    }

    public int hashCode() {
        if (if-nez(orderId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        xp5.d(String.hashCode(..), 31, productIds);
        type.hashCode();
        sx2.b(Object.hashCode(..), 31, purchaseTime, v5);
        xp5.f(sx2.b(..), purchaseToken, 31);
        purchaseState.hashCode();
        if (if-nez(isAutoRenewing)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(signature)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(presentedOfferingContext)) goto L_4e;
      L_4e:
        0.hashCode();
      L_52:
        if (if-nez(storeUserID)) goto L_5a;
      L_5a:
        0.hashCode();
      L_5e:
        purchaseType.hashCode();
        if (if-nez(marketplace)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(subscriptionOptionId)) goto L_79;
      L_79:
        subscriptionOptionId.hashCode();
      L_7d:
        return Object.hashCode(..);
    }

    public final Boolean isAutoRenewing() {
        return isAutoRenewing;
    }

    public String toString() {
        new StringBuilder("ComparableData(orderId=");
        new StringBuilder(..).append(orderId);
        new StringBuilder(..).append(", productIds=");
        new StringBuilder(..).append(productIds);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", purchaseTime=");
        new StringBuilder(..).append(purchaseTime, v2);
        new StringBuilder(..).append(", purchaseToken=");
        new StringBuilder(..).append(purchaseToken);
        new StringBuilder(..).append(", purchaseState=");
        new StringBuilder(..).append(purchaseState);
        new StringBuilder(..).append(", isAutoRenewing=");
        new StringBuilder(..).append(isAutoRenewing);
        new StringBuilder(..).append(", signature=");
        new StringBuilder(..).append(signature);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", storeUserID=");
        new StringBuilder(..).append(storeUserID);
        new StringBuilder(..).append(", purchaseType=");
        new StringBuilder(..).append(purchaseType);
        new StringBuilder(..).append(", marketplace=");
        new StringBuilder(..).append(marketplace);
        new StringBuilder(..).append(", subscriptionOptionId=");
        sx2.r(new StringBuilder(..), subscriptionOptionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GoogleInstallmentsInfo
// ============================================================
package com.revenuecat.purchases.models;

public final class GoogleInstallmentsInfo {
    private final int commitmentPaymentsCount;
    private final int renewalCommitmentPaymentsCount;

    public GoogleInstallmentsInfo(int p0, int p1) {
        new Object();
        commitmentPaymentsCount = p0;
        renewalCommitmentPaymentsCount = p1;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(commitmentPaymentsCount, commitmentPaymentsCount)) goto L_13;
        return 0;
      L_13:
        if (if-eq(renewalCommitmentPaymentsCount, renewalCommitmentPaymentsCount)) goto L_1a;
        return 0;
      L_1a:
        return 1;
    }

    public int getCommitmentPaymentsCount() {
        return commitmentPaymentsCount;
    }

    public int getRenewalCommitmentPaymentsCount() {
        return renewalCommitmentPaymentsCount;
    }

    public int hashCode() {
        return commitmentPaymentsCount;
    }

    public String toString() {
        new StringBuilder("GoogleInstallmentsInfo(commitmentPaymentsCount=");
        new StringBuilder(..).append(commitmentPaymentsCount);
        new StringBuilder(..).append(", renewalCommitmentPaymentsCount=");
        db0.l(new StringBuilder(..), renewalCommitmentPaymentsCount, 41);
        return db0.l(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GooglePurchasingData
// ============================================================
package com.revenuecat.purchases.models;

public abstract class GooglePurchasingData {
    private GooglePurchasingData() {
        new Object();
        return;
    }

    public GooglePurchasingData(DefaultConstructorMarker p0) {
        new GooglePurchasingData();
        return;
    }

    public ProductType getProductType() {
        if (if-eqz(v0)) goto L_7;
        return ProductType.INAPP;
      L_7:
        if (if-eqz(ProductType.INAPP)) goto L_e;
        return ProductType.SUBS;
      L_e:
        ra0.d();
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GoogleReplacementMode
// ============================================================
package com.revenuecat.purchases.models;

public final class GoogleReplacementMode extends Enum {
    private static final GoogleReplacementMode[] $VALUES;
    public static final GoogleReplacementMode CHARGE_FULL_PRICE;
    public static final GoogleReplacementMode CHARGE_PRORATED_PRICE;
    public static final GoogleReplacementMode$CREATOR CREATOR;
    public static final GoogleReplacementMode DEFERRED;
    public static final GoogleReplacementMode WITHOUT_PRORATION;
    public static final GoogleReplacementMode WITH_TIME_PRORATION;
    private final int playBillingClientMode;

    private static final GoogleReplacementMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new GoogleReplacementMode("WITHOUT_PRORATION", 0, 3);
        WITHOUT_PRORATION = new GoogleReplacementMode(..);
        new GoogleReplacementMode("WITH_TIME_PRORATION", 1, 1);
        WITH_TIME_PRORATION = new GoogleReplacementMode(..);
        new GoogleReplacementMode("CHARGE_FULL_PRICE", 2, 5);
        CHARGE_FULL_PRICE = new GoogleReplacementMode(..);
        new GoogleReplacementMode("CHARGE_PRORATED_PRICE", 3, 2);
        CHARGE_PRORATED_PRICE = new GoogleReplacementMode(..);
        new GoogleReplacementMode("DEFERRED", 4, 6);
        DEFERRED = new GoogleReplacementMode(..);
        GoogleReplacementMode.$values();
        $VALUES = GoogleReplacementMode.$values(..);
        new GoogleReplacementMode$CREATOR(0);
        CREATOR = new GoogleReplacementMode$CREATOR(..);
        return;
    }

    private GoogleReplacementMode(String p0, int p1, int p2) {
        new Enum(p0, p1);
        playBillingClientMode = p2;
        return;
    }

    public static GoogleReplacementMode valueOf(String p0) {
        Enum.valueOf(GoogleReplacementMode.class, p0);
        return Enum.valueOf(..);
    }

    public static GoogleReplacementMode[] values() {
        GoogleReplacementMode.$VALUES.clone();
        return Object.clone(..);
    }

    public int describeContents() {
        return 0;
    }

    public String getName() {
        Enum.name();
        return Enum.name(..);
    }

    public final int getPlayBillingClientMode() {
        return playBillingClientMode;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        Enum.name();
        p0.writeString(Enum.name(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GoogleStoreProduct
// ============================================================
package com.revenuecat.purchases.models;

public final class GoogleStoreProduct {
    private final String basePlanId;
    private final SubscriptionOption defaultOption;
    private final String description;
    private final String name;
    private final Period period;
    private final PresentedOfferingContext presentedOfferingContext;
    private final String presentedOfferingIdentifier;
    private final Price price;
    private final xt4 productDetails;
    private final String productId;
    private final SubscriptionOptions subscriptionOptions;
    private final String title;
    private final ProductType type;

    private GoogleStoreProduct(GoogleStoreProduct p0, SubscriptionOption p1, SubscriptionOptions p2, PresentedOfferingContext p3) {
        p0.getType();
        p0.getPrice();
        p0.getName();
        p0.getTitle();
        p0.getDescription();
        p0.getPeriod();
        new GoogleStoreProduct(productId, basePlanId, GoogleStoreProduct.getType(..), GoogleStoreProduct.getPrice(..), GoogleStoreProduct.getName(..), GoogleStoreProduct.getTitle(..), GoogleStoreProduct.getDescription(..), GoogleStoreProduct.getPeriod(..), p2, p1, productDetails, p3);
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, Period p6, SubscriptionOptions p7, SubscriptionOption p8, xt4 p9, String p10) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p9.getClass();
        if (if-eqz(p10)) goto L_1d;
        new PresentedOfferingContext(p10);
      L_1b:
      L_1d:
      L_1f:
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p4, p5, p6, p7, p8, p9, new PresentedOfferingContext(..));
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, Period p6, SubscriptionOptions p7, SubscriptionOption p8, xt4 p9, String p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(p11)) goto L_1c;
      L_8:
      L_1c:
      L_1f:
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, String p6, Period p7, SubscriptionOptions p8, SubscriptionOption p9, xt4 p10) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p10.getClass();
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, 0, 0, 6144, 0);
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, String p6, Period p7, SubscriptionOptions p8, SubscriptionOption p9, xt4 p10, PresentedOfferingContext p11) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p10.getClass();
        if (if-eqz(p11)) goto L_36;
        p11.getOfferingIdentifier();
      L_1b:
      L_36:
      L_38:
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, PresentedOfferingContext.getOfferingIdentifier(..), p11);
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, String p6, Period p7, SubscriptionOptions p8, SubscriptionOption p9, xt4 p10, PresentedOfferingContext p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(p12)) goto L_1f;
      L_8:
      L_1f:
      L_22:
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, String p6, Period p7, SubscriptionOptions p8, SubscriptionOption p9, xt4 p10, String p11) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p10.getClass();
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, 0, 4096, 0);
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, String p6, Period p7, SubscriptionOptions p8, SubscriptionOption p9, xt4 p10, String p11, PresentedOfferingContext p12) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p10.getClass();
        new Object();
        productId = p0;
        basePlanId = p1;
        type = p2;
        price = p3;
        name = p4;
        title = p5;
        description = p6;
        period = p7;
        subscriptionOptions = p8;
        defaultOption = p9;
        productDetails = p10;
        presentedOfferingIdentifier = p11;
        presentedOfferingContext = p12;
        return;
    }

    public GoogleStoreProduct(String p0, String p1, ProductType p2, Price p3, String p4, String p5, String p6, Period p7, SubscriptionOptions p8, SubscriptionOption p9, xt4 p10, String p11, PresentedOfferingContext p12, int p13, DefaultConstructorMarker p14) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(p13)) goto L_2a;
      L_11:
      L_2a:
      L_2d:
        new GoogleStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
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
        GoogleStoreProduct.getPresentedOfferingContext();
        if (if-eqz(GoogleStoreProduct.getPresentedOfferingContext(..))) goto L_15;
        PresentedOfferingContext.copy$default(GoogleStoreProduct.getPresentedOfferingContext(..), p0, 0, 0, 6, 0);
        if (if-nez(PresentedOfferingContext.copy$default(..))) goto L_1b;
      L_15:
      L_16:
        new PresentedOfferingContext(PresentedOfferingContext.copy$default(..));
      L_1b:
        GoogleStoreProduct.copyWithPresentedOfferingContext(new PresentedOfferingContext(..));
        return GoogleStoreProduct.copyWithPresentedOfferingContext(..);
    }

    public StoreProduct copyWithPresentedOfferingContext(PresentedOfferingContext p0) {
        GoogleStoreProduct.getSubscriptionOptions();
        if (if-eqz(GoogleStoreProduct.getSubscriptionOptions(..))) goto L_33;
        new ArrayList();
        Iterable.iterator();
      L_10:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        Iterable.iterator(..).next();
        if (if-eqz(v4)) goto L_23;
      L_23:
      L_24:
        if (if-eqz(0)) goto L_2c;
        new GoogleSubscriptionOption(0, p0);
      L_2c:
      L_2d:
        if (if-eqz(0)) goto L_10;
        new ArrayList(..).add(0);
      L_33:
      L_34:
        GoogleStoreProduct.getDefaultOption();
        if (if-eqz(0)) goto L_3f;
      L_3f:
      L_40:
        if (if-eqz(0)) goto L_48;
        new GoogleSubscriptionOption(0, p0);
      L_48:
      L_49:
        if (if-eqz(0)) goto L_50;
        new SubscriptionOptions(0);
      L_50:
        new GoogleStoreProduct(this, 0, new SubscriptionOptions(..), p0);
        return new GoogleStoreProduct(..);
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
        Intrinsics.c(basePlanId, basePlanId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(type, type)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(period, period);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(subscriptionOptions, subscriptionOptions);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(defaultOption, defaultOption);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(productDetails, productDetails);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(presentedOfferingIdentifier, presentedOfferingIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        return 1;
    }

    public String formattedPricePerMonth(Locale p0) {
        p0.getClass();
        GoogleStoreProduct.getSubscriptionOptions();
        if (if-eqz(GoogleStoreProduct.getSubscriptionOptions(..))) goto L_22;
        SubscriptionOptions.getBasePlan();
        if (if-eqz(SubscriptionOptions.getBasePlan(..))) goto L_22;
        SubscriptionOptions.getBasePlan(..).getPricingPhases();
        if (if-eqz(SubscriptionOption.getPricingPhases(..))) goto L_22;
        CollectionsKt.U(SubscriptionOption.getPricingPhases(..));
        if (if-eqz(CollectionsKt.U(..))) goto L_22;
        CollectionsKt.U(..).formattedPriceInMonths(p0);
        return PricingPhase.formattedPriceInMonths(..);
      L_22:
        return 0;
    }

    public final String getBasePlanId() {
        return basePlanId;
    }

    public SubscriptionOption getDefaultOption() {
        return defaultOption;
    }

    public String getDescription() {
        return description;
    }

    public String getId() {
        if (if-eqz(basePlanId)) goto L_1d;
        new StringBuilder();
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(58);
        new StringBuilder(..).append(basePlanId);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
      L_1d:
        return 58;
    }

    public String getName() {
        return name;
    }

    public Period getPeriod() {
        return period;
    }

    public PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public String getPresentedOfferingIdentifier() {
        return presentedOfferingIdentifier;
    }

    public Price getPrice() {
        return price;
    }

    public final xt4 getProductDetails() {
        return productDetails;
    }

    public final String getProductId() {
        return productId;
    }

    public PurchasingData getPurchasingData() {
        GoogleStoreProduct.getType();
        if (if-ne(GoogleStoreProduct.getType(..), ProductType.SUBS)) goto L_17;
        GoogleStoreProduct.getDefaultOption();
        if (if-eqz(GoogleStoreProduct.getDefaultOption(..))) goto L_17;
        GoogleStoreProduct.getDefaultOption();
        SubscriptionOption.getPurchasingData();
        return SubscriptionOption.getPurchasingData(..);
      L_17:
        GoogleStoreProduct.getId();
        new GooglePurchasingData$InAppProduct(GoogleStoreProduct.getId(..), productDetails);
        return new GooglePurchasingData$InAppProduct(..);
    }

    public String getSku() {
        return productId;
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
        productId.hashCode();
        if (if-nez(basePlanId)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        type.hashCode();
        price.hashCode();
        xp5.f(Price.hashCode(..), name, 31);
        xp5.f(xp5.f(..), title, 31);
        xp5.f(xp5.f(..), description, 31);
        if (if-nez(period)) goto L_3e;
      L_3e:
        0.hashCode();
      L_42:
        if (if-nez(subscriptionOptions)) goto L_4a;
      L_4a:
        0.hashCode();
      L_4e:
        if (if-nez(defaultOption)) goto L_56;
      L_56:
        0.hashCode();
      L_5a:
        xp5.f(xp5.f(..), a, 31);
        if (if-nez(presentedOfferingIdentifier)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(presentedOfferingContext)) goto L_75;
      L_75:
        presentedOfferingContext.hashCode();
      L_79:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("GoogleStoreProduct(productId=");
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(", basePlanId=");
        new StringBuilder(..).append(basePlanId);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", period=");
        new StringBuilder(..).append(period);
        new StringBuilder(..).append(", subscriptionOptions=");
        new StringBuilder(..).append(subscriptionOptions);
        new StringBuilder(..).append(", defaultOption=");
        new StringBuilder(..).append(defaultOption);
        new StringBuilder(..).append(", productDetails=");
        new StringBuilder(..).append(productDetails);
        new StringBuilder(..).append(", presentedOfferingIdentifier=");
        new StringBuilder(..).append(presentedOfferingIdentifier);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GoogleStoreProductKt
// ============================================================
package com.revenuecat.purchases.models;

public final class GoogleStoreProductKt {
    public static final GoogleStoreProduct getGoogleProduct(StoreProduct p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_a;
        return p0;
      L_a:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GoogleSubscriptionOption
// ============================================================
package com.revenuecat.purchases.models;

public final class GoogleSubscriptionOption {
    private final String basePlanId;
    private final GoogleInstallmentsInfo installmentsInfo;
    private final String offerId;
    private final String offerToken;
    private final PresentedOfferingContext presentedOfferingContext;
    private final List pricingPhases;
    private final xt4 productDetails;
    private final String productId;
    private final List tags;

    public GoogleSubscriptionOption(GoogleSubscriptionOption p0, PresentedOfferingContext p1) {
        p0.getClass();
        p0.getPricingPhases();
        p0.getTags();
        p0.getInstallmentsInfo();
        new GoogleSubscriptionOption(productId, basePlanId, offerId, GoogleSubscriptionOption.getPricingPhases(..), GoogleSubscriptionOption.getTags(..), productDetails, offerToken, p1, GoogleSubscriptionOption.getInstallmentsInfo(..));
        return;
    }

    public GoogleSubscriptionOption(String p0, String p1, String p2, List p3, List p4, xt4 p5, String p6) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new GoogleSubscriptionOption(p0, p1, p2, p3, p4, p5, p6, 0, 0, 384, 0);
        return;
    }

    public GoogleSubscriptionOption(String p0, String p1, String p2, List p3, List p4, xt4 p5, String p6, PresentedOfferingContext p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new GoogleSubscriptionOption(p0, p1, p2, p3, p4, p5, p6, p7, 0, 256, 0);
        return;
    }

    public GoogleSubscriptionOption(String p0, String p1, String p2, List p3, List p4, xt4 p5, String p6, PresentedOfferingContext p7, GoogleInstallmentsInfo p8) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        productId = p0;
        basePlanId = p1;
        offerId = p2;
        pricingPhases = p3;
        tags = p4;
        productDetails = p5;
        offerToken = p6;
        presentedOfferingContext = p7;
        installmentsInfo = p8;
        return;
    }

    public GoogleSubscriptionOption(String p0, String p1, String p2, List p3, List p4, xt4 p5, String p6, PresentedOfferingContext p7, GoogleInstallmentsInfo p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        new GoogleSubscriptionOption(p0, p1, p2, p3, p4, p5, p6, 0, 0);
        return;
    }

    public GoogleSubscriptionOption(String p0, String p1, String p2, List p3, List p4, xt4 p5, String p6, String p7) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new PresentedOfferingContext(p7);
        new GoogleSubscriptionOption(p0, p1, p2, p3, p4, p5, p6, new PresentedOfferingContext(..), 0, 256, 0);
        return;
    }

    public static void getPresentedOfferingIdentifier$annotations() {
        return;
    }

    private final PricingPhase getPrimaryPricingPhase() {
        GoogleSubscriptionOption.getPricingPhases();
        Iterable.iterator();
      L_8:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1e;
        Iterable.iterator(..).next();
        Iterator.next(..).getRecurrenceMode();
        if (if-ne(PricingPhase.getRecurrenceMode(..), RecurrenceMode.INFINITE_RECURRING)) goto L_8;
      L_1e:
      L_1f:
        if (if-nez(0)) goto L_2e;
        GoogleSubscriptionOption.getPricingPhases();
        CollectionsKt.V(GoogleSubscriptionOption.getPricingPhases(..));
        return CollectionsKt.V(..);
      L_2e:
        return 0;
    }

    public static void getPurchasingData$annotations() {
        return;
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
        Intrinsics.c(basePlanId, basePlanId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(offerId, offerId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(pricingPhases, pricingPhases);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(tags, tags);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(productDetails, productDetails);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(offerToken, offerToken);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(installmentsInfo, installmentsInfo);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        return 1;
    }

    public final String getBasePlanId() {
        return basePlanId;
    }

    public String getId() {
        new StringBuilder();
        new StringBuilder(..).append(basePlanId);
        if (if-eqz(offerId)) goto L_26;
        StringsKt.N(offerId);
        if (if-eqz(StringsKt.N(..))) goto L_15;
      L_15:
        new StringBuilder(":");
        new StringBuilder(..).append(offerId);
        new StringBuilder(..).toString();
      L_26:
      L_28:
        new StringBuilder(..).append("");
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public GoogleInstallmentsInfo getInstallmentsInfo() {
        return installmentsInfo;
    }

    public InstallmentsInfo getInstallmentsInfo() {
        GoogleSubscriptionOption.getInstallmentsInfo();
        return GoogleSubscriptionOption.getInstallmentsInfo(..);
    }

    public final String getOfferId() {
        return offerId;
    }

    public final String getOfferToken() {
        return offerToken;
    }

    public PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public String getPresentedOfferingIdentifier() {
        GoogleSubscriptionOption.getPresentedOfferingContext();
        if (if-eqz(GoogleSubscriptionOption.getPresentedOfferingContext(..))) goto L_b;
        PresentedOfferingContext.getOfferingIdentifier();
        return PresentedOfferingContext.getOfferingIdentifier(..);
      L_b:
        return 0;
    }

    public List getPricingPhases() {
        return pricingPhases;
    }

    public final xt4 getProductDetails() {
        return productDetails;
    }

    public final String getProductId() {
        return productId;
    }

    public PurchasingData getPurchasingData() {
        GoogleSubscriptionOption.getId();
        GoogleSubscriptionOption.getPrimaryPricingPhase();
        if (if-eqz(GoogleSubscriptionOption.getPrimaryPricingPhase(..))) goto L_18;
        PricingPhase.getBillingPeriod();
      L_16:
      L_18:
      L_1a:
        new GooglePurchasingData$Subscription(productId, GoogleSubscriptionOption.getId(..), productDetails, offerToken, PricingPhase.getBillingPeriod(..), EmptyList.d);
        return new GooglePurchasingData$Subscription(..);
    }

    public List getTags() {
        return tags;
    }

    public int hashCode() {
        productId.hashCode();
        xp5.f(String.hashCode(..), basePlanId, 31);
        if (if-nez(offerId)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        xp5.d(xp5.f(..), 31, pricingPhases);
        xp5.d(xp5.d(..), 31, tags);
        xp5.f(xp5.d(..), a, 31);
        xp5.f(xp5.f(..), offerToken, 31);
        if (if-nez(presentedOfferingContext)) goto L_3c;
      L_3c:
        0.hashCode();
      L_40:
        if (if-nez(installmentsInfo)) goto L_47;
      L_47:
        installmentsInfo.hashCode();
      L_4b:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("GoogleSubscriptionOption(productId=");
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(", basePlanId=");
        new StringBuilder(..).append(basePlanId);
        new StringBuilder(..).append(", offerId=");
        new StringBuilder(..).append(offerId);
        new StringBuilder(..).append(", pricingPhases=");
        new StringBuilder(..).append(pricingPhases);
        new StringBuilder(..).append(", tags=");
        new StringBuilder(..).append(tags);
        new StringBuilder(..).append(", productDetails=");
        new StringBuilder(..).append(productDetails);
        new StringBuilder(..).append(", offerToken=");
        new StringBuilder(..).append(offerToken);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", installmentsInfo=");
        new StringBuilder(..).append(installmentsInfo);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.InAppMessageType
// ============================================================
package com.revenuecat.purchases.models;

public final class InAppMessageType extends Enum {
    private static final InAppMessageType[] $VALUES;
    public static final InAppMessageType BILLING_ISSUES;
    private final int inAppMessageCategoryId;

    private static final InAppMessageType[] $values() {
        return v0;
    }

    static <clinit>() {
        new InAppMessageType("BILLING_ISSUES", 0, 2);
        BILLING_ISSUES = new InAppMessageType(..);
        InAppMessageType.$values();
        $VALUES = InAppMessageType.$values(..);
        return;
    }

    private InAppMessageType(String p0, int p1, int p2) {
        new Enum(p0, p1);
        inAppMessageCategoryId = p2;
        return;
    }

    public static InAppMessageType valueOf(String p0) {
        Enum.valueOf(InAppMessageType.class, p0);
        return Enum.valueOf(..);
    }

    public static InAppMessageType[] values() {
        InAppMessageType.$VALUES.clone();
        return Object.clone(..);
    }

    public final int getInAppMessageCategoryId$purchases_defaultsRelease() {
        return inAppMessageCategoryId;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.InstallmentsInfo
// ============================================================
package com.revenuecat.purchases.models;

public abstract class InstallmentsInfo {
    public abstract int getCommitmentPaymentsCount() {
        // native or abstract
    }

    public abstract int getRenewalCommitmentPaymentsCount() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.OfferPaymentMode
// ============================================================
package com.revenuecat.purchases.models;

public final class OfferPaymentMode extends Enum {
    private static final OfferPaymentMode[] $VALUES;
    public static final OfferPaymentMode DISCOUNTED_RECURRING_PAYMENT;
    public static final OfferPaymentMode FREE_TRIAL;
    public static final OfferPaymentMode SINGLE_PAYMENT;

    private static final OfferPaymentMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new OfferPaymentMode("FREE_TRIAL", 0);
        FREE_TRIAL = new OfferPaymentMode(..);
        new OfferPaymentMode("SINGLE_PAYMENT", 1);
        SINGLE_PAYMENT = new OfferPaymentMode(..);
        new OfferPaymentMode("DISCOUNTED_RECURRING_PAYMENT", 2);
        DISCOUNTED_RECURRING_PAYMENT = new OfferPaymentMode(..);
        OfferPaymentMode.$values();
        $VALUES = OfferPaymentMode.$values(..);
        return;
    }

    private OfferPaymentMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static OfferPaymentMode valueOf(String p0) {
        Enum.valueOf(OfferPaymentMode.class, p0);
        return Enum.valueOf(..);
    }

    public static OfferPaymentMode[] values() {
        OfferPaymentMode.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Period
// ============================================================
package com.revenuecat.purchases.models;

public final class Period {
    public static final Parcelable$Creator CREATOR;
    public static final Period$Factory Factory;
    private final String iso8601;
    private final Period$Unit unit;
    private final int value;

    static <clinit>() {
        new Period$Factory(0);
        Factory = new Period$Factory(..);
        new Period$Creator();
        CREATOR = new Period$Creator(..);
        return;
    }

    public Period(int p0, Period$Unit p1, String p2) {
        p1.getClass();
        p2.getClass();
        new Object();
        value = p0;
        unit = p1;
        iso8601 = p2;
        return;
    }

    public static void getValueInDays$annotations() {
        return;
    }

    public static void getValueInWeeks$annotations() {
        return;
    }

    public static void getValueInYears$annotations() {
        return;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(value, value)) goto L_13;
        return 0;
      L_13:
        if (if-eq(unit, unit)) goto L_1a;
        return 0;
      L_1a:
        Intrinsics.c(iso8601, iso8601);
        if (if-nez(Intrinsics.c(..))) goto L_25;
        return 0;
      L_25:
        return 1;
    }

    public final String getIso8601() {
        return iso8601;
    }

    public final Period$Unit getUnit() {
        return unit;
    }

    public final int getValue() {
        return value;
    }

    public final double getValueInDays() {
        unit.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_52;
        if (if-eq(Enum.ordinal(..), 2)) goto L_4b;
        if (if-eq(Enum.ordinal(..), 3)) goto L_44;
        if (if-eq(Enum.ordinal(..), 4)) goto L_3a;
        if (if-ne(Enum.ordinal(..), 5)) goto L_36;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Unknown period unit trying to get value in days: ");
        new StringBuilder(..).append(unit);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return 0L;
      L_36:
        ra0.d();
        return 0L;
      L_3a:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_44:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_4b:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_52:
        return LogWrapperKt.getCurrentLogHandler(..);
    }

    public final double getValueInMonths() {
        unit.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_4f;
        if (if-eq(Enum.ordinal(..), 2)) goto L_45;
        if (if-eq(Enum.ordinal(..), 3)) goto L_41;
        if (if-eq(Enum.ordinal(..), 4)) goto L_3a;
        if (if-ne(Enum.ordinal(..), 5)) goto L_36;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Unknown period unit trying to get value in months: ");
        new StringBuilder(..).append(unit);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return 0L;
      L_36:
        ra0.d();
        return 0L;
      L_3a:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_41:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_45:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_4f:
        return LogWrapperKt.getCurrentLogHandler(..);
    }

    public final double getValueInWeeks() {
        unit.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_52;
        if (if-eq(Enum.ordinal(..), 2)) goto L_4e;
        if (if-eq(Enum.ordinal(..), 3)) goto L_44;
        if (if-eq(Enum.ordinal(..), 4)) goto L_3a;
        if (if-ne(Enum.ordinal(..), 5)) goto L_36;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Unknown period unit trying to get value in weeks: ");
        new StringBuilder(..).append(unit);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return 0L;
      L_36:
        ra0.d();
        return 0L;
      L_3a:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_44:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_4e:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_52:
        return LogWrapperKt.getCurrentLogHandler(..);
    }

    public final double getValueInYears() {
        unit.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_4f;
        if (if-eq(Enum.ordinal(..), 2)) goto L_45;
        if (if-eq(Enum.ordinal(..), 3)) goto L_3e;
        if (if-eq(Enum.ordinal(..), 4)) goto L_3a;
        if (if-ne(Enum.ordinal(..), 5)) goto L_36;
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Unknown period unit trying to get value in years: ");
        new StringBuilder(..).append(unit);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        return 0L;
      L_36:
        ra0.d();
        return 0L;
      L_3a:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_3e:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_45:
        return LogWrapperKt.getCurrentLogHandler(..);
      L_4f:
        return LogWrapperKt.getCurrentLogHandler(..);
    }

    public int hashCode() {
        unit.hashCode();
        iso8601.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Period(value=");
        new StringBuilder(..).append(value);
        new StringBuilder(..).append(", unit=");
        new StringBuilder(..).append(unit);
        new StringBuilder(..).append(", iso8601=");
        sx2.r(new StringBuilder(..), iso8601, 41);
        return sx2.r(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeInt(value);
        unit.name();
        p0.writeString(Enum.name(..));
        p0.writeString(iso8601);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PeriodConstants
// ============================================================
package com.revenuecat.purchases.models;

final class PeriodConstants {
    public static final double DAYS_PER_MONTH = 30.0;
    public static final double DAYS_PER_WEEK = 7.0;
    public static final double DAYS_PER_YEAR = 365.0;
    public static final PeriodConstants INSTANCE = null;
    public static final double MONTHS_PER_YEAR = 12.0;
    public static final double WEEKS_PER_MONTH = 4.345238095238096;
    public static final double WEEKS_PER_YEAR = 52.142857142857146;

    static <clinit>() {
        new PeriodConstants();
        INSTANCE = new PeriodConstants(..);
        return;
    }

    private PeriodConstants() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PeriodKt
// ============================================================
package com.revenuecat.purchases.models;

public final class PeriodKt {
    public static final Pair access$toPeriod(String p0) {
        PeriodKt.toPeriod(p0);
        return PeriodKt.toPeriod(..);
    }

    private static final Pair toPeriod(String p0) {
        new Regex("^P(?!$)(\\d+(?:\\.\\d+)?Y)?(\\d+(?:\\.\\d+)?M)?(\\d+(?:\\.\\d+)?W)?(\\d+(?:\\.\\d+)?D)?$");
        new Regex(..).d(p0);
        if (if-eqz(Regex.d(..))) goto L_df;
        Regex.d(..).a();
        d.b();
        cn3.b(..).get(1);
        d.b();
        cn3.b(..).get(2);
        d.b();
        cn3.b(..).get(3);
        d.b();
        cn3.b(..).get(4);
        PeriodKt$toPeriod$1$toInt$1.INSTANCE.invoke(bn3.get(..));
        Function1.invoke(..).intValue();
        PeriodKt$toPeriod$1$toInt$1.INSTANCE.invoke(bn3.get(..));
        Function1.invoke(..).intValue();
        PeriodKt$toPeriod$1$toInt$1.INSTANCE.invoke(bn3.get(..));
        Function1.invoke(..).intValue();
        PeriodKt$toPeriod$1$toInt$1.INSTANCE.invoke(bn3.get(..));
        Function1.invoke(..).intValue();
        if (if-lez(Number.intValue(..))) goto L_78;
      L_78:
        if (if-lez(Number.intValue(..))) goto L_7d;
      L_7d:
        if (if-lez(Number.intValue(..))) goto L_82;
      L_82:
        if (if-lez(Number.intValue(..))) goto L_87;
      L_87:
      L_89:
        Period$Unit.UNKNOWN.ordinal();
        if (if-eq(PeriodKt$WhenMappings.$EnumSwitchMapping$0, 1)) goto L_d0;
        if (if-eq(PeriodKt$WhenMappings.$EnumSwitchMapping$0, 2)) goto L_ca;
        if (if-eq(PeriodKt$WhenMappings.$EnumSwitchMapping$0, 3)) goto L_b8;
        if (if-eq(PeriodKt$WhenMappings.$EnumSwitchMapping$0, 4)) goto L_a4;
        if (if-ne(PeriodKt$WhenMappings.$EnumSwitchMapping$0, 5)) goto L_9f;
      L_9f:
        ra0.d();
        return 0;
      L_a4:
      L_b6:
      L_b8:
      L_ca:
      L_d0:
      L_d1:
        gn3.a(0L, 1);
        Integer.valueOf(gn3.a(..));
        new Pair(Integer.valueOf(..), Period$Unit.UNKNOWN);
        return new Pair(..);
      L_df:
        Integer.valueOf(0);
        new Pair(Integer.valueOf(..), Period$Unit.UNKNOWN);
        return new Pair(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PeriodSerializer
// ============================================================
package com.revenuecat.purchases.models;

public final class PeriodSerializer {
    public static final PeriodSerializer INSTANCE = null;
    private static final int ISO8601_INDEX = 2;
    private static final int UNIT_INDEX = 1;
    private static final int VALUE_INDEX;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new PeriodSerializer();
        INSTANCE = new PeriodSerializer(..);
        vb4.j("Period", 0, PeriodSerializer$descriptor$1.INSTANCE);
        descriptor = vb4.j(..);
        return;
    }

    private PeriodSerializer() {
        new Object();
        return;
    }

    public Period deserialize(Decoder p0) {
        p0.getClass();
        PeriodSerializer.getDescriptor();
        p0.a(PeriodSerializer.getDescriptor(..));
      L_11:
        PeriodSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).u(PeriodSerializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4c;
        if (if-eqz(kp0.u(..))) goto L_43;
        if (if-eq(kp0.u(..), 1)) goto L_36;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        PeriodSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).r(PeriodSerializer.getDescriptor(..), 2);
      L_2f:
        ts3.h(kp0.u(..), "Unexpected index: ");
        return 0;
      L_36:
        PeriodSerializer.getDescriptor(..).getDescriptor();
        Decoder.a(..).r(PeriodSerializer.getDescriptor(..), 1);
        Period$Unit.valueOf(kp0.r(..));
      L_43:
        PeriodSerializer.getDescriptor(..).getDescriptor();
        Decoder.a(..).n(PeriodSerializer.getDescriptor(..), 0);
      L_4c:
        new Period(kp0.n(..), Period$Unit.valueOf(..), kp0.r(..));
        Decoder.a(..).b(0);
        return new Period(..);
    }

    public Object deserialize(Decoder p0) {
        PeriodSerializer.deserialize(p0);
        return PeriodSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PeriodSerializer.descriptor;
    }

    public void serialize(Encoder p0, Period p1) {
        p0.getClass();
        p1.getClass();
        PeriodSerializer.getDescriptor();
        p0.a(PeriodSerializer.getDescriptor(..));
        PeriodSerializer.INSTANCE.getDescriptor();
        p1.getValue();
        Encoder.a(..).N(0, Period.getValue(..), PeriodSerializer.getDescriptor(..));
        PeriodSerializer.INSTANCE.getDescriptor();
        p1.getUnit();
        Period.getUnit(..).name();
        Encoder.a(..).U(PeriodSerializer.getDescriptor(..), 1, Enum.name(..));
        PeriodSerializer.INSTANCE.getDescriptor();
        p1.getIso8601();
        Encoder.a(..).U(PeriodSerializer.getDescriptor(..), 2, Period.getIso8601(..));
        Encoder.a(..).b(PeriodSerializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PeriodSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Price
// ============================================================
package com.revenuecat.purchases.models;

public final class Price {
    public static final Parcelable$Creator CREATOR;
    private final long amountMicros;
    private final String currencyCode;
    private final String formatted;

    static <clinit>() {
        new Price$Creator();
        CREATOR = new Price$Creator(..);
        return;
    }

    public Price(String p0, long p1, String p2) {
        p0.getClass();
        p2.getClass();
        new Object();
        formatted = p0;
        amountMicros = p1;
        currencyCode = p2;
        return;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(formatted, formatted);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eqz(Intrinsics.c(..))) goto L_20;
        return 0;
      L_20:
        Intrinsics.c(currencyCode, currencyCode);
        if (if-nez(Intrinsics.c(..))) goto L_2b;
        return 0;
      L_2b:
        return 1;
    }

    public final long getAmountMicros() {
        return amountMicros;
    }

    public final String getCurrencyCode() {
        return currencyCode;
    }

    public final String getFormatted() {
        return formatted;
    }

    public int hashCode() {
        formatted.hashCode();
        sx2.b(String.hashCode(..), 31, amountMicros, v3);
        currencyCode.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Price(formatted=");
        new StringBuilder(..).append(formatted);
        new StringBuilder(..).append(", amountMicros=");
        new StringBuilder(..).append(amountMicros, v2);
        new StringBuilder(..).append(", currencyCode=");
        sx2.r(new StringBuilder(..), currencyCode, 41);
        return sx2.r(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(formatted);
        p0.writeLong(amountMicros, v1);
        p0.writeString(currencyCode);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PriceSerializer
// ============================================================
package com.revenuecat.purchases.models;

public final class PriceSerializer {
    private static final int AMOUNT_MICROS_INDEX = 1;
    private static final int CURRENCY_CODE_INDEX = 2;
    private static final int FORMATTED_INDEX;
    public static final PriceSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new PriceSerializer();
        INSTANCE = new PriceSerializer(..);
        vb4.j("Price", 0, PriceSerializer$descriptor$1.INSTANCE);
        descriptor = vb4.j(..);
        return;
    }

    private PriceSerializer() {
        new Object();
        return;
    }

    public Price deserialize(Decoder p0) {
        p0.getClass();
        PriceSerializer.getDescriptor();
        p0.a(PriceSerializer.getDescriptor(..));
      L_11:
        PriceSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).u(PriceSerializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_49;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_36;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        PriceSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).r(PriceSerializer.getDescriptor(..), 2);
      L_2f:
        ts3.h(kp0.u(..), "Unexpected index: ");
        return 0;
      L_36:
        PriceSerializer.getDescriptor(..).getDescriptor();
        Decoder.a(..).i(PriceSerializer.getDescriptor(..), 1);
      L_3f:
        PriceSerializer.getDescriptor(..).getDescriptor();
        Decoder.a(..).r(PriceSerializer.getDescriptor(..), 0);
      L_49:
        new Price(kp0.r(..), kp0.i(..), v3, kp0.r(..));
        Decoder.a(..).b(0);
        return new Price(..);
    }

    public Object deserialize(Decoder p0) {
        PriceSerializer.deserialize(p0);
        return PriceSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PriceSerializer.descriptor;
    }

    public void serialize(Encoder p0, Price p1) {
        p0.getClass();
        p1.getClass();
        PriceSerializer.getDescriptor();
        p0.a(PriceSerializer.getDescriptor(..));
        PriceSerializer.INSTANCE.getDescriptor();
        p1.getFormatted();
        Encoder.a(..).U(PriceSerializer.getDescriptor(..), 0, Price.getFormatted(..));
        PriceSerializer.INSTANCE.getDescriptor();
        p1.getAmountMicros();
        Encoder.a(..).f0(PriceSerializer.getDescriptor(..), 1, Price.getAmountMicros(..), v4);
        PriceSerializer.INSTANCE.getDescriptor();
        p1.getCurrencyCode();
        Encoder.a(..).U(PriceSerializer.getDescriptor(..), 2, Price.getCurrencyCode(..));
        Encoder.a(..).b(PriceSerializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PriceSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PricingPhase
// ============================================================
package com.revenuecat.purchases.models;

public final class PricingPhase {
    public static final Parcelable$Creator CREATOR;
    private final Integer billingCycleCount;
    private final Period billingPeriod;
    private final Price price;
    private final RecurrenceMode recurrenceMode;

    static <clinit>() {
        new PricingPhase$Creator();
        CREATOR = new PricingPhase$Creator(..);
        return;
    }

    public PricingPhase(Period p0, RecurrenceMode p1, Integer p2, Price p3) {
        p0.getClass();
        p1.getClass();
        p3.getClass();
        new Object();
        billingPeriod = p0;
        recurrenceMode = p1;
        billingCycleCount = p2;
        price = p3;
        return;
    }

    public static String formattedPriceInMonths$default(PricingPhase p0, Locale p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        p0.formattedPriceInMonths(Locale.getDefault(..));
        return PricingPhase.formattedPriceInMonths(..);
    }

    public static Price pricePerDay$default(PricingPhase p0, Locale p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        p0.pricePerDay(Locale.getDefault(..));
        return PricingPhase.pricePerDay(..);
    }

    public static Price pricePerMonth$default(PricingPhase p0, Locale p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        p0.pricePerMonth(Locale.getDefault(..));
        return PricingPhase.pricePerMonth(..);
    }

    public static Price pricePerWeek$default(PricingPhase p0, Locale p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        p0.pricePerWeek(Locale.getDefault(..));
        return PricingPhase.pricePerWeek(..);
    }

    public static Price pricePerYear$default(PricingPhase p0, Locale p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        p0.pricePerYear(Locale.getDefault(..));
        return PricingPhase.pricePerYear(..);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(billingPeriod, billingPeriod);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        if (if-eq(recurrenceMode, recurrenceMode)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(billingCycleCount, billingCycleCount);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final String formattedPriceInMonths() {
        PricingPhase.formattedPriceInMonths$default(this, 0, 1, 0);
        return PricingPhase.formattedPriceInMonths$default(..);
    }

    public final String formattedPriceInMonths(Locale p0) {
        p0.getClass();
        PricingPhase.pricePerMonth(p0);
        PricingPhase.pricePerMonth(..).getFormatted();
        return Price.getFormatted(..);
    }

    public final Integer getBillingCycleCount() {
        return billingCycleCount;
    }

    public final Period getBillingPeriod() {
        return billingPeriod;
    }

    public final OfferPaymentMode getOfferPaymentMode() {
        if (if-eq(recurrenceMode, RecurrenceMode.FINITE_RECURRING)) goto L_8;
        return 0;
      L_8:
        price.getAmountMicros();
        if (if-nez(Price.getAmountMicros(..))) goto L_17;
        return OfferPaymentMode.FREE_TRIAL;
      L_17:
        if (if-nez(billingCycleCount)) goto L_1d;
      L_1d:
        billingCycleCount.intValue();
        if (if-ne(Integer.intValue(..), 1)) goto L_26;
        return OfferPaymentMode.SINGLE_PAYMENT;
      L_26:
        if (if-eqz(billingCycleCount)) goto L_33;
        billingCycleCount.intValue();
        if (if-le(Integer.intValue(..), 1)) goto L_33;
        return OfferPaymentMode.DISCOUNTED_RECURRING_PAYMENT;
      L_33:
        return 0;
    }

    public final Price getPrice() {
        return price;
    }

    public final RecurrenceMode getRecurrenceMode() {
        return recurrenceMode;
    }

    public int hashCode() {
        billingPeriod.hashCode();
        recurrenceMode.hashCode();
        if (if-nez(billingCycleCount)) goto L_17;
      L_17:
        0.hashCode();
      L_1b:
        price.hashCode();
        return Price.hashCode(..);
    }

    public final Price pricePerDay() {
        PricingPhase.pricePerDay$default(this, 0, 1, 0);
        return PricingPhase.pricePerDay$default(..);
    }

    public final Price pricePerDay(Locale p0) {
        p0.getClass();
        PriceExtensionsKt.pricePerDay(price, billingPeriod, p0);
        return PriceExtensionsKt.pricePerDay(..);
    }

    public final Price pricePerMonth() {
        PricingPhase.pricePerMonth$default(this, 0, 1, 0);
        return PricingPhase.pricePerMonth$default(..);
    }

    public final Price pricePerMonth(Locale p0) {
        p0.getClass();
        PriceExtensionsKt.pricePerMonth(price, billingPeriod, p0);
        return PriceExtensionsKt.pricePerMonth(..);
    }

    public final Price pricePerWeek() {
        PricingPhase.pricePerWeek$default(this, 0, 1, 0);
        return PricingPhase.pricePerWeek$default(..);
    }

    public final Price pricePerWeek(Locale p0) {
        p0.getClass();
        PriceExtensionsKt.pricePerWeek(price, billingPeriod, p0);
        return PriceExtensionsKt.pricePerWeek(..);
    }

    public final Price pricePerYear() {
        PricingPhase.pricePerYear$default(this, 0, 1, 0);
        return PricingPhase.pricePerYear$default(..);
    }

    public final Price pricePerYear(Locale p0) {
        p0.getClass();
        PriceExtensionsKt.pricePerYear(price, billingPeriod, p0);
        return PriceExtensionsKt.pricePerYear(..);
    }

    public String toString() {
        new StringBuilder("PricingPhase(billingPeriod=");
        new StringBuilder(..).append(billingPeriod);
        new StringBuilder(..).append(", recurrenceMode=");
        new StringBuilder(..).append(recurrenceMode);
        new StringBuilder(..).append(", billingCycleCount=");
        new StringBuilder(..).append(billingCycleCount);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        billingPeriod.writeToParcel(p0, p1);
        recurrenceMode.name();
        p0.writeString(Enum.name(..));
        if (if-nez(billingCycleCount)) goto L_1a;
      L_16:
        p0.writeInt(0);
      L_1a:
        p0.writeInt(1);
        0.intValue();
      L_23:
        price.writeToParcel(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PricingPhaseSerializer
// ============================================================
package com.revenuecat.purchases.models;

public final class PricingPhaseSerializer {
    private static final int BILLING_CYCLE_COUNT_INDEX = 2;
    private static final int BILLING_PERIOD_INDEX = 0;
    public static final PricingPhaseSerializer INSTANCE = null;
    private static final int PRICE_INDEX = 3;
    private static final int RECURRENCE_MODE_INDEX = 1;
    private static final SerialDescriptor descriptor;
    private static final KSerializer nullableIntSerializer;

    static <clinit>() {
        new PricingPhaseSerializer();
        INSTANCE = new PricingPhaseSerializer(..);
        np3.G0(op2.a);
        np3.H(cq2.a);
        nullableIntSerializer = np3.H(..);
        vb4.j("PricingPhase", 0, PricingPhaseSerializer$descriptor$1.INSTANCE);
        descriptor = vb4.j(..);
        return;
    }

    private PricingPhaseSerializer() {
        new Object();
        return;
    }

    public static final KSerializer access$getNullableIntSerializer$p() {
        return PricingPhaseSerializer.nullableIntSerializer;
    }

    public PricingPhase deserialize(Decoder p0) {
        p0.getClass();
        PricingPhaseSerializer.getDescriptor();
        p0.a(PricingPhaseSerializer.getDescriptor(..));
      L_10:
        PricingPhaseSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).u(PricingPhaseSerializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_67;
        if (if-eqz(kp0.u(..))) goto L_59;
        if (if-eq(kp0.u(..), 1)) goto L_4c;
        if (if-eq(kp0.u(..), 2)) goto L_3b;
        if (if-ne(kp0.u(..), 3)) goto L_35;
        PricingPhaseSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).c0(PricingPhaseSerializer.getDescriptor(..), 3, PriceSerializer.INSTANCE, 0);
      L_35:
        ts3.h(PriceSerializer.INSTANCE, "Unexpected index: ");
        return 0;
      L_3b:
        PricingPhaseSerializer.getDescriptor();
        PricingPhaseSerializer.access$getNullableIntSerializer$p();
        Decoder.a(..).c0(PricingPhaseSerializer.getDescriptor(..), 2, PricingPhaseSerializer.access$getNullableIntSerializer$p(..), 0);
      L_4c:
        PricingPhaseSerializer.getDescriptor();
        Decoder.a(..).c0(PricingPhaseSerializer.getDescriptor(..), 2, RecurrenceModeSerializer.INSTANCE, 0);
      L_59:
        RecurrenceModeSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).c0(PricingPhaseSerializer.getDescriptor(..), 0, PeriodSerializer.INSTANCE, 0);
      L_67:
        kp0.c0(..).getClass();
        kp0.c0(..).getClass();
        kp0.c0(..).getClass();
        new PricingPhase(kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.c0(..));
        Decoder.a(..).b("Unexpected index: ");
        return new PricingPhase(..);
    }

    public Object deserialize(Decoder p0) {
        PricingPhaseSerializer.deserialize(p0);
        return PricingPhaseSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PricingPhaseSerializer.descriptor;
    }

    public void serialize(Encoder p0, PricingPhase p1) {
        p0.getClass();
        p1.getClass();
        PricingPhaseSerializer.getDescriptor();
        p0.a(PricingPhaseSerializer.getDescriptor(..));
        PricingPhaseSerializer.INSTANCE.getDescriptor();
        p1.getBillingPeriod();
        Encoder.a(..).V(PricingPhaseSerializer.getDescriptor(..), 0, PeriodSerializer.INSTANCE, PricingPhase.getBillingPeriod(..));
        PricingPhaseSerializer.INSTANCE.getDescriptor();
        p1.getRecurrenceMode();
        Encoder.a(..).V(PricingPhaseSerializer.getDescriptor(..), 1, RecurrenceModeSerializer.INSTANCE, PricingPhase.getRecurrenceMode(..));
        PricingPhaseSerializer.INSTANCE.getDescriptor();
        PricingPhaseSerializer.access$getNullableIntSerializer$p();
        p1.getBillingCycleCount();
        Encoder.a(..).V(PricingPhaseSerializer.getDescriptor(..), 2, PricingPhaseSerializer.access$getNullableIntSerializer$p(..), PricingPhase.getBillingCycleCount(..));
        PricingPhaseSerializer.INSTANCE.getDescriptor();
        p1.getPrice();
        Encoder.a(..).V(PricingPhaseSerializer.getDescriptor(..), 3, PriceSerializer.INSTANCE, PricingPhase.getPrice(..));
        Encoder.a(..).b(PricingPhaseSerializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PricingPhaseSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PurchaseState
// ============================================================
package com.revenuecat.purchases.models;

public final class PurchaseState extends Enum {
    private static final PurchaseState[] $VALUES;
    public static final PurchaseState PENDING;
    public static final PurchaseState PURCHASED;
    public static final PurchaseState UNSPECIFIED_STATE;

    private static final PurchaseState[] $values() {
        return v0;
    }

    static <clinit>() {
        new PurchaseState("UNSPECIFIED_STATE", 0);
        UNSPECIFIED_STATE = new PurchaseState(..);
        new PurchaseState("PURCHASED", 1);
        PURCHASED = new PurchaseState(..);
        new PurchaseState("PENDING", 2);
        PENDING = new PurchaseState(..);
        PurchaseState.$values();
        $VALUES = PurchaseState.$values(..);
        return;
    }

    private PurchaseState(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PurchaseState valueOf(String p0) {
        Enum.valueOf(PurchaseState.class, p0);
        return Enum.valueOf(..);
    }

    public static PurchaseState[] values() {
        PurchaseState.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PurchaseType
// ============================================================
package com.revenuecat.purchases.models;

public final class PurchaseType extends Enum {
    private static final PurchaseType[] $VALUES;
    public static final PurchaseType AMAZON_PURCHASE;
    public static final PurchaseType GALAXY_PURCHASE;
    public static final PurchaseType GOOGLE_PURCHASE;
    public static final PurchaseType GOOGLE_RESTORED_PURCHASE;

    private static final PurchaseType[] $values() {
        return v0;
    }

    static <clinit>() {
        new PurchaseType("GOOGLE_PURCHASE", 0);
        GOOGLE_PURCHASE = new PurchaseType(..);
        new PurchaseType("GOOGLE_RESTORED_PURCHASE", 1);
        GOOGLE_RESTORED_PURCHASE = new PurchaseType(..);
        new PurchaseType("AMAZON_PURCHASE", 2);
        AMAZON_PURCHASE = new PurchaseType(..);
        new PurchaseType("GALAXY_PURCHASE", 3);
        GALAXY_PURCHASE = new PurchaseType(..);
        PurchaseType.$values();
        $VALUES = PurchaseType.$values(..);
        return;
    }

    private PurchaseType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PurchaseType valueOf(String p0) {
        Enum.valueOf(PurchaseType.class, p0);
        return Enum.valueOf(..);
    }

    public static PurchaseType[] values() {
        PurchaseType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PurchasingData
// ============================================================
package com.revenuecat.purchases.models;

public abstract class PurchasingData {
    public abstract String getProductId() {
        // native or abstract
    }

    public abstract ProductType getProductType() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.RawDataContainer
// ============================================================
package com.revenuecat.purchases.models;

public abstract class RawDataContainer {
    public abstract Object getRawData() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.RecurrenceMode
// ============================================================
package com.revenuecat.purchases.models;

public final class RecurrenceMode extends Enum {
    private static final RecurrenceMode[] $VALUES;
    public static final RecurrenceMode FINITE_RECURRING;
    public static final RecurrenceMode INFINITE_RECURRING;
    public static final RecurrenceMode NON_RECURRING;
    public static final RecurrenceMode UNKNOWN;
    private final Integer identifier;

    private static final RecurrenceMode[] $values() {
        return v0;
    }

    static <clinit>() {
        Integer.valueOf(1);
        new RecurrenceMode("INFINITE_RECURRING", 0, Integer.valueOf(..));
        INFINITE_RECURRING = new RecurrenceMode(..);
        Integer.valueOf(2);
        new RecurrenceMode("FINITE_RECURRING", 1, Integer.valueOf(..));
        FINITE_RECURRING = new RecurrenceMode(..);
        Integer.valueOf(3);
        new RecurrenceMode("NON_RECURRING", 2, Integer.valueOf(..));
        NON_RECURRING = new RecurrenceMode(..);
        new RecurrenceMode("UNKNOWN", 3, 0);
        UNKNOWN = new RecurrenceMode(..);
        RecurrenceMode.$values();
        $VALUES = RecurrenceMode.$values(..);
        return;
    }

    private RecurrenceMode(String p0, int p1, Integer p2) {
        new Enum(p0, p1);
        identifier = p2;
        return;
    }

    public static RecurrenceMode valueOf(String p0) {
        Enum.valueOf(RecurrenceMode.class, p0);
        return Enum.valueOf(..);
    }

    public static RecurrenceMode[] values() {
        RecurrenceMode.$VALUES.clone();
        return Object.clone(..);
    }

    public final Integer getIdentifier() {
        return identifier;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.RecurrenceModeKt
// ============================================================
package com.revenuecat.purchases.models;

public final class RecurrenceModeKt {
    public static final RecurrenceMode toRecurrenceMode(Integer p0) {
        RecurrenceMode.values();
      L_6:
        if (if-ge(0, v1)) goto L_18;
        RecurrenceMode.getIdentifier();
        Intrinsics.c(RecurrenceMode.getIdentifier(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_15;
      L_15:
      L_18:
      L_19:
        if (if-nez(0)) goto L_1e;
        return RecurrenceMode.UNKNOWN;
      L_1e:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.RecurrenceModeSerializer
// ============================================================
package com.revenuecat.purchases.models;

public final class RecurrenceModeSerializer {
    public static final RecurrenceModeSerializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static <clinit>() {
        new RecurrenceModeSerializer();
        INSTANCE = new RecurrenceModeSerializer(..);
        vb4.j("RecurrenceMode", 0, RecurrenceModeSerializer$descriptor$1.INSTANCE);
        descriptor = vb4.j(..);
        return;
    }

    private RecurrenceModeSerializer() {
        new Object();
        return;
    }

    public RecurrenceMode deserialize(Decoder p0) {
        p0.getClass();
        RecurrenceModeSerializer.getDescriptor();
        p0.a(RecurrenceModeSerializer.getDescriptor(..));
      L_d:
        RecurrenceModeSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).u(RecurrenceModeSerializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2d;
        if (if-nez(kp0.u(..))) goto L_26;
        RecurrenceModeSerializer.INSTANCE.getDescriptor();
        Decoder.a(..).r(RecurrenceModeSerializer.getDescriptor(..), 0);
      L_26:
        ts3.h(kp0.u(..), "Unexpected index: ");
        return 0;
      L_2d:
        RecurrenceMode.valueOf(kp0.r(..));
        Decoder.a(..).b(0);
        return RecurrenceMode.valueOf(..);
    }

    public Object deserialize(Decoder p0) {
        RecurrenceModeSerializer.deserialize(p0);
        return RecurrenceModeSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return RecurrenceModeSerializer.descriptor;
    }

    public void serialize(Encoder p0, RecurrenceMode p1) {
        p0.getClass();
        p1.getClass();
        RecurrenceModeSerializer.getDescriptor();
        p0.a(RecurrenceModeSerializer.getDescriptor(..));
        RecurrenceModeSerializer.INSTANCE.getDescriptor();
        p1.name();
        Encoder.a(..).U(RecurrenceModeSerializer.getDescriptor(..), 0, Enum.name(..));
        Encoder.a(..).b(RecurrenceModeSerializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        RecurrenceModeSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreProduct
// ============================================================
package com.revenuecat.purchases.models;

public abstract class StoreProduct {
    public static String access$formattedPricePerMonth$jd(StoreProduct p0, Locale p1) {
        p0.formattedPricePerMonth(p1);
        return StoreProduct.formattedPricePerMonth(..);
    }

    public static Price access$pricePerDay$jd(StoreProduct p0, Locale p1) {
        p0.pricePerDay(p1);
        return StoreProduct.pricePerDay(..);
    }

    public static Price access$pricePerMonth$jd(StoreProduct p0, Locale p1) {
        p0.pricePerMonth(p1);
        return StoreProduct.pricePerMonth(..);
    }

    public static Price access$pricePerWeek$jd(StoreProduct p0, Locale p1) {
        p0.pricePerWeek(p1);
        return StoreProduct.pricePerWeek(..);
    }

    public static Price access$pricePerYear$jd(StoreProduct p0, Locale p1) {
        p0.pricePerYear(p1);
        return StoreProduct.pricePerYear(..);
    }

    public static String formattedPricePerMonth$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_12;
        if (if-eqz(p2)) goto L_d;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_d:
        p0.formattedPricePerMonth(Locale.getDefault(..));
        return StoreProduct.formattedPricePerMonth(..);
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: formattedPricePerMonth");
        return 0;
    }

    public static Price pricePerDay$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_12;
        if (if-eqz(p2)) goto L_d;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_d:
        p0.pricePerDay(Locale.getDefault(..));
        return StoreProduct.pricePerDay(..);
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: pricePerDay");
        return 0;
    }

    public static Price pricePerMonth$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_12;
        if (if-eqz(p2)) goto L_d;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_d:
        p0.pricePerMonth(Locale.getDefault(..));
        return StoreProduct.pricePerMonth(..);
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: pricePerMonth");
        return 0;
    }

    public static Price pricePerWeek$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_12;
        if (if-eqz(p2)) goto L_d;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_d:
        p0.pricePerWeek(Locale.getDefault(..));
        return StoreProduct.pricePerWeek(..);
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: pricePerWeek");
        return 0;
    }

    public static Price pricePerYear$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        if (if-nez(p3)) goto L_12;
        if (if-eqz(p2)) goto L_d;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_d:
        p0.pricePerYear(Locale.getDefault(..));
        return StoreProduct.pricePerYear(..);
      L_12:
        ts3.m("Super calls with default arguments not supported in this target, function: pricePerYear");
        return 0;
    }

    public abstract StoreProduct copyWithOfferingId(String p0) {
        // native or abstract
    }

    public abstract StoreProduct copyWithPresentedOfferingContext(PresentedOfferingContext p0) {
        // native or abstract
    }

    public String formattedPricePerMonth(Locale p0) {
        p0.getClass();
        StoreProduct.pricePerMonth(p0);
        if (if-eqz(StoreProduct.pricePerMonth(..))) goto L_e;
        StoreProduct.pricePerMonth(..).getFormatted();
        return Price.getFormatted(..);
      L_e:
        return 0;
    }

    public abstract SubscriptionOption getDefaultOption() {
        // native or abstract
    }

    public abstract String getDescription() {
        // native or abstract
    }

    public abstract String getId() {
        // native or abstract
    }

    public abstract String getName() {
        // native or abstract
    }

    public abstract Period getPeriod() {
        // native or abstract
    }

    public abstract PresentedOfferingContext getPresentedOfferingContext() {
        // native or abstract
    }

    public abstract String getPresentedOfferingIdentifier() {
        // native or abstract
    }

    public abstract Price getPrice() {
        // native or abstract
    }

    public abstract PurchasingData getPurchasingData() {
        // native or abstract
    }

    public abstract String getSku() {
        // native or abstract
    }

    public abstract SubscriptionOptions getSubscriptionOptions() {
        // native or abstract
    }

    public abstract String getTitle() {
        // native or abstract
    }

    public abstract ProductType getType() {
        // native or abstract
    }

    public Price pricePerDay(Locale p0) {
        p0.getClass();
        StoreProduct.getPeriod();
        if (if-eqz(StoreProduct.getPeriod(..))) goto L_12;
        StoreProduct.getPrice();
        PriceExtensionsKt.pricePerDay(StoreProduct.getPrice(..), StoreProduct.getPeriod(..), p0);
        return PriceExtensionsKt.pricePerDay(..);
      L_12:
        return 0;
    }

    public Price pricePerMonth(Locale p0) {
        p0.getClass();
        StoreProduct.getPeriod();
        if (if-eqz(StoreProduct.getPeriod(..))) goto L_12;
        StoreProduct.getPrice();
        PriceExtensionsKt.pricePerMonth(StoreProduct.getPrice(..), StoreProduct.getPeriod(..), p0);
        return PriceExtensionsKt.pricePerMonth(..);
      L_12:
        return 0;
    }

    public Price pricePerWeek(Locale p0) {
        p0.getClass();
        StoreProduct.getPeriod();
        if (if-eqz(StoreProduct.getPeriod(..))) goto L_12;
        StoreProduct.getPrice();
        PriceExtensionsKt.pricePerWeek(StoreProduct.getPrice(..), StoreProduct.getPeriod(..), p0);
        return PriceExtensionsKt.pricePerWeek(..);
      L_12:
        return 0;
    }

    public Price pricePerYear(Locale p0) {
        p0.getClass();
        StoreProduct.getPeriod();
        if (if-eqz(StoreProduct.getPeriod(..))) goto L_12;
        StoreProduct.getPrice();
        PriceExtensionsKt.pricePerYear(StoreProduct.getPrice(..), StoreProduct.getPeriod(..), p0);
        return PriceExtensionsKt.pricePerYear(..);
      L_12:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreReplacementMode
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreReplacementMode {
    public static final StoreReplacementMode CHARGE_FULL_PRICE;
    public static final StoreReplacementMode CHARGE_PRORATED_PRICE;
    public static final Parcelable$Creator CREATOR;
    public static final StoreReplacementMode$Companion Companion;
    public static final StoreReplacementMode DEFERRED;
    public static final StoreReplacementMode WITHOUT_PRORATION;
    public static final StoreReplacementMode WITH_TIME_PRORATION;
    private static final List allModes;
    private final String name;

    static <clinit>() {
        new StoreReplacementMode$Companion(0);
        Companion = new StoreReplacementMode$Companion(..);
        new StoreReplacementMode$Creator();
        CREATOR = new StoreReplacementMode$Creator(..);
        new StoreReplacementMode("WITHOUT_PRORATION");
        WITHOUT_PRORATION = new StoreReplacementMode(..);
        new StoreReplacementMode("WITH_TIME_PRORATION");
        WITH_TIME_PRORATION = new StoreReplacementMode(..);
        new StoreReplacementMode("CHARGE_FULL_PRICE");
        CHARGE_FULL_PRICE = new StoreReplacementMode(..);
        new StoreReplacementMode("CHARGE_PRORATED_PRICE");
        CHARGE_PRORATED_PRICE = new StoreReplacementMode(..);
        new StoreReplacementMode("DEFERRED");
        DEFERRED = new StoreReplacementMode(..);
        b.j(StoreReplacementMode.<init>(..));
        allModes = b.j(..);
        return;
    }

    public StoreReplacementMode(String p0) {
        p0.getClass();
        new Object();
        name = p0;
        return;
    }

    public static final List access$getAllModes$cp() {
        return StoreReplacementMode.allModes;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public String getName() {
        return name;
    }

    public int hashCode() {
        name.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        StoreReplacementMode.getName();
        return StoreReplacementMode.getName(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(name);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreReplacementModeConversionsKt
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreReplacementModeConversionsKt {
    private static final Map storeReplacementModeMappings;

    static <clinit>() {
        new StoreReplacementModeMapping(3, "IMMEDIATE_WITHOUT_PRORATION", "INSTANT_NO_PRORATION", GoogleReplacementMode.WITHOUT_PRORATION);
        new Pair(StoreReplacementMode.WITHOUT_PRORATION, new StoreReplacementModeMapping(..));
        new StoreReplacementModeMapping(1, "IMMEDIATE_WITH_TIME_PRORATION", "INSTANT_PRORATED_DATE", GoogleReplacementMode.WITH_TIME_PRORATION);
        new Pair(StoreReplacementMode.WITH_TIME_PRORATION, new StoreReplacementModeMapping(..));
        new StoreReplacementModeMapping(5, "IMMEDIATE_AND_CHARGE_FULL_PRICE", 0, GoogleReplacementMode.CHARGE_FULL_PRICE);
        new Pair(StoreReplacementMode.CHARGE_FULL_PRICE, new StoreReplacementModeMapping(..));
        new StoreReplacementModeMapping(2, "IMMEDIATE_AND_CHARGE_PRORATED_PRICE", "INSTANT_PRORATED_CHARGE", GoogleReplacementMode.CHARGE_PRORATED_PRICE);
        new Pair(StoreReplacementMode.CHARGE_PRORATED_PRICE, new StoreReplacementModeMapping(..));
        new StoreReplacementModeMapping(6, "DEFERRED", "DEFERRED", GoogleReplacementMode.DEFERRED);
        new Pair(StoreReplacementMode.DEFERRED, new StoreReplacementModeMapping(..));
        c.f(Pair.<init>(..));
        storeReplacementModeMappings = c.f(..);
        return;
    }

    private static final StoreReplacementModeMapping getMapping(StoreReplacementMode p0) {
        c.d(StoreReplacementModeConversionsKt.storeReplacementModeMappings, p0);
        return c.d(..);
    }

    public static final String legacyPlayBackendName(StoreReplacementMode p0) {
        p0.getClass();
        StoreReplacementModeConversionsKt.getMapping(p0);
        StoreReplacementModeMapping.getLegacyPlayBackendName();
        return StoreReplacementModeMapping.getLegacyPlayBackendName(..);
    }

    public static final String storeBackendName(StoreReplacementMode p0, Store p1) {
        p0.getClass();
        p1.getClass();
        p1.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_1f;
        if (if-eq(Enum.ordinal(..), 2)) goto L_16;
        return 0;
      L_16:
        StoreReplacementModeConversionsKt.getMapping(0);
        StoreReplacementModeMapping.getGalaxyBackendName();
        return StoreReplacementModeMapping.getGalaxyBackendName(..);
      L_1f:
        StoreReplacementModeConversionsKt.legacyPlayBackendName(StoreReplacementModeMapping.getGalaxyBackendName(..));
        return StoreReplacementModeConversionsKt.legacyPlayBackendName(..);
    }

    public static final GoogleReplacementMode toGoogleReplacementMode(StoreReplacementMode p0) {
        p0.getClass();
        StoreReplacementModeConversionsKt.getMapping(p0);
        StoreReplacementModeMapping.getGoogleReplacementMode();
        return StoreReplacementModeMapping.getGoogleReplacementMode(..);
    }

    public static final int toPlayBillingClientMode(StoreReplacementMode p0) {
        p0.getClass();
        StoreReplacementModeConversionsKt.getMapping(p0);
        StoreReplacementModeMapping.getPlayBillingClientMode();
        return StoreReplacementModeMapping.getPlayBillingClientMode(..);
    }

    public static final StoreReplacementMode toStoreReplacementMode(GoogleReplacementMode p0) {
        p0.getClass();
        p0.ordinal();
        if (if-eq(Enum.ordinal(..), 1)) goto L_2b;
        if (if-eq(Enum.ordinal(..), 2)) goto L_28;
        if (if-eq(Enum.ordinal(..), 3)) goto L_25;
        if (if-eq(Enum.ordinal(..), 4)) goto L_22;
        if (if-ne(Enum.ordinal(..), 5)) goto L_1d;
        return StoreReplacementMode.DEFERRED;
      L_1d:
        ra0.d();
        return 0;
      L_22:
        return StoreReplacementMode.CHARGE_PRORATED_PRICE;
      L_25:
        return StoreReplacementMode.CHARGE_FULL_PRICE;
      L_28:
        return StoreReplacementMode.WITH_TIME_PRORATION;
      L_2b:
        return StoreReplacementMode.WITHOUT_PRORATION;
    }

    public static final StoreReplacementMode toStoreReplacementModeOrNull(ReplacementMode p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        if (if-eqz(v1)) goto L_b;
        return p0;
      L_b:
        if (if-eqz(v1)) goto L_16;
        StoreReplacementModeConversionsKt.toStoreReplacementMode(p0);
        return StoreReplacementModeConversionsKt.toStoreReplacementMode(..);
      L_16:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreReplacementModeMapping
// ============================================================
package com.revenuecat.purchases.models;

final class StoreReplacementModeMapping {
    private final String galaxyBackendName;
    private final GoogleReplacementMode googleReplacementMode;
    private final String legacyPlayBackendName;
    private final int playBillingClientMode;

    public StoreReplacementModeMapping(int p0, String p1, String p2, GoogleReplacementMode p3) {
        p1.getClass();
        p3.getClass();
        new Object();
        playBillingClientMode = p0;
        legacyPlayBackendName = p1;
        galaxyBackendName = p2;
        googleReplacementMode = p3;
        return;
    }

    public static StoreReplacementModeMapping copy$default(StoreReplacementModeMapping p0, int p1, String p2, String p3, GoogleReplacementMode p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(playBillingClientMode, legacyPlayBackendName, galaxyBackendName, googleReplacementMode);
        return StoreReplacementModeMapping.copy(..);
    }

    public final int component1() {
        return playBillingClientMode;
    }

    public final String component2() {
        return legacyPlayBackendName;
    }

    public final String component3() {
        return galaxyBackendName;
    }

    public final GoogleReplacementMode component4() {
        return googleReplacementMode;
    }

    public final StoreReplacementModeMapping copy(int p0, String p1, String p2, GoogleReplacementMode p3) {
        p1.getClass();
        p3.getClass();
        new StoreReplacementModeMapping(p0, p1, p2, p3);
        return new StoreReplacementModeMapping(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(playBillingClientMode, playBillingClientMode)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(legacyPlayBackendName, legacyPlayBackendName);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(galaxyBackendName, galaxyBackendName);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eq(googleReplacementMode, googleReplacementMode)) goto L_30;
        return 0;
      L_30:
        return 1;
    }

    public final String getGalaxyBackendName() {
        return galaxyBackendName;
    }

    public final GoogleReplacementMode getGoogleReplacementMode() {
        return googleReplacementMode;
    }

    public final String getLegacyPlayBackendName() {
        return legacyPlayBackendName;
    }

    public final int getPlayBillingClientMode() {
        return playBillingClientMode;
    }

    public int hashCode() {
        Integer.hashCode(playBillingClientMode);
        xp5.f(Integer.hashCode(..), legacyPlayBackendName, 31);
        if (if-nez(galaxyBackendName)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        googleReplacementMode.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("StoreReplacementModeMapping(playBillingClientMode=");
        new StringBuilder(..).append(playBillingClientMode);
        new StringBuilder(..).append(", legacyPlayBackendName=");
        new StringBuilder(..).append(legacyPlayBackendName);
        new StringBuilder(..).append(", galaxyBackendName=");
        new StringBuilder(..).append(galaxyBackendName);
        new StringBuilder(..).append(", googleReplacementMode=");
        new StringBuilder(..).append(googleReplacementMode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreTransaction
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreTransaction {
    public static final Parcelable$Creator CREATOR;
    private final Boolean isAutoRenewing;
    private final String marketplace;
    private final String orderId;
    private final JSONObject originalJson;
    private final PresentedOfferingContext presentedOfferingContext;
    private final List productIds;
    private final PurchaseState purchaseState;
    private final long purchaseTime;
    private final String purchaseToken;
    private final PurchaseType purchaseType;
    private final ReplacementMode replacementMode;
    private final String signature;
    private final String storeUserID;
    private final String subscriptionOptionId;
    private final Map subscriptionOptionIdForProductIDs;
    private final ProductType type;

    static <clinit>() {
        new StoreTransaction$Creator();
        CREATOR = new StoreTransaction$Creator(..);
        return;
    }

    public StoreTransaction(String p0, List p1, ProductType p2, long p3, String p4, PurchaseState p5, Boolean p6, String p7, JSONObject p8, PresentedOfferingContext p9, String p10, PurchaseType p11, String p12, String p13, ReplacementMode p14) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p8.getClass();
        p11.getClass();
        c.c();
        new StoreTransaction(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public StoreTransaction(String p0, List p1, ProductType p2, long p3, String p4, PurchaseState p5, Boolean p6, String p7, JSONObject p8, PresentedOfferingContext p9, String p10, PurchaseType p11, String p12, String p13, Map p14, ReplacementMode p15) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p8.getClass();
        p11.getClass();
        new Object();
        orderId = p0;
        productIds = p1;
        type = p2;
        purchaseTime = p3;
        purchaseToken = p4;
        purchaseState = p5;
        isAutoRenewing = p6;
        signature = p7;
        originalJson = p8;
        presentedOfferingContext = p9;
        storeUserID = p10;
        purchaseType = p11;
        marketplace = p12;
        subscriptionOptionId = p13;
        subscriptionOptionIdForProductIDs = p14;
        replacementMode = p15;
        return;
    }

    public StoreTransaction(String p0, List p1, ProductType p2, long p3, String p4, PurchaseState p5, Boolean p6, String p7, JSONObject p8, String p9, String p10, PurchaseType p11, String p12, String p13, ReplacementMode p14) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p8.getClass();
        p11.getClass();
        if (if-eqz(p9)) goto L_1d;
        new PresentedOfferingContext(p9);
      L_1b:
      L_1d:
      L_1f:
        c.c();
        new StoreTransaction(p0, p1, p2, p3, v7, p4, p5, p6, p7, p8, new PresentedOfferingContext(..), p10, p11, p12, p13);
        return;
    }

    public static void getPresentedOfferingIdentifier$annotations() {
        return;
    }

    public static void getSkus$annotations() {
        return;
    }

    public static void getSubscriptionOptionIdForProductIDs$annotations() {
        return;
    }

    public int describeContents() {
        return 0;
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

    public final String getMarketplace() {
        return marketplace;
    }

    public final String getOrderId() {
        return orderId;
    }

    public final JSONObject getOriginalJson() {
        return originalJson;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final String getPresentedOfferingIdentifier() {
        if (if-eqz(presentedOfferingContext)) goto L_9;
        presentedOfferingContext.getOfferingIdentifier();
        return PresentedOfferingContext.getOfferingIdentifier(..);
      L_9:
        return 0;
    }

    public final List getProductIds() {
        return productIds;
    }

    public final PurchaseState getPurchaseState() {
        return purchaseState;
    }

    public final long getPurchaseTime() {
        return purchaseTime;
    }

    public final String getPurchaseToken() {
        return purchaseToken;
    }

    public final PurchaseType getPurchaseType() {
        return purchaseType;
    }

    public final ReplacementMode getReplacementMode() {
        return replacementMode;
    }

    public final String getSignature() {
        return signature;
    }

    public final List getSkus() {
        return productIds;
    }

    public final String getStoreUserID() {
        return storeUserID;
    }

    public final String getSubscriptionOptionId() {
        return subscriptionOptionId;
    }

    public final Map getSubscriptionOptionIdForProductIDs() {
        return subscriptionOptionIdForProductIDs;
    }

    public final ProductType getType() {
        return type;
    }

    public int hashCode() {
        new ComparableData(this);
        new ComparableData(..).hashCode();
        return ComparableData.hashCode(..);
    }

    public final Boolean isAutoRenewing() {
        return isAutoRenewing;
    }

    public String toString() {
        new StringBuilder("StoreTransaction(orderId=");
        new StringBuilder(..).append(orderId);
        new StringBuilder(..).append(", productIds=");
        new StringBuilder(..).append(productIds);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", purchaseTime=");
        new StringBuilder(..).append(purchaseTime, v2);
        new StringBuilder(..).append(", purchaseToken=");
        new StringBuilder(..).append(purchaseToken);
        new StringBuilder(..).append(", purchaseState=");
        new StringBuilder(..).append(purchaseState);
        new StringBuilder(..).append(", isAutoRenewing=");
        new StringBuilder(..).append(isAutoRenewing);
        new StringBuilder(..).append(", signature=");
        new StringBuilder(..).append(signature);
        new StringBuilder(..).append(", originalJson=");
        new StringBuilder(..).append(originalJson);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", storeUserID=");
        new StringBuilder(..).append(storeUserID);
        new StringBuilder(..).append(", purchaseType=");
        new StringBuilder(..).append(purchaseType);
        new StringBuilder(..).append(", marketplace=");
        new StringBuilder(..).append(marketplace);
        new StringBuilder(..).append(", subscriptionOptionId=");
        new StringBuilder(..).append(subscriptionOptionId);
        new StringBuilder(..).append(", subscriptionOptionIdForProductIDs=");
        new StringBuilder(..).append(subscriptionOptionIdForProductIDs);
        new StringBuilder(..).append(", replacementMode=");
        new StringBuilder(..).append(replacementMode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(orderId);
        p0.writeStringList(productIds);
        type.name();
        p0.writeString(Enum.name(..));
        p0.writeLong(purchaseTime, v1);
        p0.writeString(purchaseToken);
        purchaseState.name();
        p0.writeString(Enum.name(..));
        if (if-nez(isAutoRenewing)) goto L_33;
        p0.writeInt(0);
      L_33:
        p0.writeInt(1);
        isAutoRenewing.booleanValue();
        p0.writeInt(Boolean.booleanValue(..));
      L_3d:
        p0.writeString(signature);
        JSONObjectParceler.INSTANCE.write(originalJson, p0, p1);
        if (if-nez(presentedOfferingContext)) goto L_51;
        p0.writeInt(0);
      L_51:
        p0.writeInt(1);
        presentedOfferingContext.writeToParcel(p0, p1);
      L_57:
        p0.writeString(storeUserID);
        purchaseType.name();
        p0.writeString(Enum.name(..));
        p0.writeString(marketplace);
        p0.writeString(subscriptionOptionId);
        if (if-nez(subscriptionOptionIdForProductIDs)) goto L_77;
        p0.writeInt(0);
      L_77:
        p0.writeInt(1);
        subscriptionOptionIdForProductIDs.size();
        p0.writeInt(Map.size(..));
        subscriptionOptionIdForProductIDs.entrySet();
        Map.entrySet(..).iterator();
      L_89:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a8;
        Set.iterator(..).next();
        Iterator.next(..).getKey();
        p0.writeString(Map$Entry.getKey(..));
        Iterator.next(..).getValue();
        p0.writeString(Map$Entry.getValue(..));
      L_a8:
        p0.writeParcelable(replacementMode, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.SubscriptionOption
// ============================================================
package com.revenuecat.purchases.models;

public abstract class SubscriptionOption {
    public static Period access$getBillingPeriod$jd(SubscriptionOption p0) {
        p0.getBillingPeriod();
        return SubscriptionOption.getBillingPeriod(..);
    }

    public static PricingPhase access$getFreePhase$jd(SubscriptionOption p0) {
        p0.getFreePhase();
        return SubscriptionOption.getFreePhase(..);
    }

    public static PricingPhase access$getFullPricePhase$jd(SubscriptionOption p0) {
        p0.getFullPricePhase();
        return SubscriptionOption.getFullPricePhase(..);
    }

    public static PricingPhase access$getIntroPhase$jd(SubscriptionOption p0) {
        p0.getIntroPhase();
        return SubscriptionOption.getIntroPhase(..);
    }

    public static boolean access$isBasePlan$jd(SubscriptionOption p0) {
        p0.isBasePlan();
        return SubscriptionOption.isBasePlan(..);
    }

    public static boolean access$isPrepaid$jd(SubscriptionOption p0) {
        p0.isPrepaid();
        return SubscriptionOption.isPrepaid(..);
    }

    public Period getBillingPeriod() {
        SubscriptionOption.getFullPricePhase();
        if (if-eqz(SubscriptionOption.getFullPricePhase(..))) goto L_b;
        PricingPhase.getBillingPeriod();
        return PricingPhase.getBillingPeriod(..);
      L_b:
        return 0;
    }

    public PricingPhase getFreePhase() {
        SubscriptionOption.getPricingPhases();
        CollectionsKt.J(1, SubscriptionOption.getPricingPhases(..));
        CollectionsKt.J(..).iterator();
      L_d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        Iterable.iterator(..).next();
        Iterator.next(..).getPrice();
        PricingPhase.getPrice(..).getAmountMicros();
        if (if-nez(Price.getAmountMicros(..))) goto L_d;
      L_29:
      L_2a:
        return 0;
    }

    public PricingPhase getFullPricePhase() {
        SubscriptionOption.getPricingPhases();
        CollectionsKt.V(SubscriptionOption.getPricingPhases(..));
        return CollectionsKt.V(..);
    }

    public abstract String getId() {
        // native or abstract
    }

    public abstract InstallmentsInfo getInstallmentsInfo() {
        // native or abstract
    }

    public PricingPhase getIntroPhase() {
        SubscriptionOption.getPricingPhases();
        CollectionsKt.J(1, SubscriptionOption.getPricingPhases(..));
        CollectionsKt.J(..).iterator();
      L_d:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        Iterable.iterator(..).next();
        Iterator.next(..).getPrice();
        PricingPhase.getPrice(..).getAmountMicros();
        if (if-lez(Price.getAmountMicros(..))) goto L_d;
      L_29:
      L_2a:
        return 0;
    }

    public abstract PresentedOfferingContext getPresentedOfferingContext() {
        // native or abstract
    }

    public abstract String getPresentedOfferingIdentifier() {
        // native or abstract
    }

    public abstract List getPricingPhases() {
        // native or abstract
    }

    public abstract PurchasingData getPurchasingData() {
        // native or abstract
    }

    public abstract List getTags() {
        // native or abstract
    }

    public boolean isBasePlan() {
        SubscriptionOption.getPricingPhases();
        List.size();
        if (if-ne(List.size(..), 1)) goto L_c;
        return 1;
      L_c:
        return 0;
    }

    public boolean isPrepaid() {
        SubscriptionOption.getFullPricePhase();
        if (if-eqz(SubscriptionOption.getFullPricePhase(..))) goto L_b;
        PricingPhase.getRecurrenceMode();
      L_b:
      L_c:
        if (if-ne(0, RecurrenceMode.NON_RECURRING)) goto L_12;
        return 1;
      L_12:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.SubscriptionOptions
// ============================================================
package com.revenuecat.purchases.models;

public final class SubscriptionOptions {
    private static final SubscriptionOptions$Companion Companion = null;
    public static final String RC_IGNORE_OFFER_TAG = "rc-ignore-offer";
    private final List subscriptionOptions;

    static <clinit>() {
        new SubscriptionOptions$Companion(0);
        Companion = new SubscriptionOptions$Companion(..);
        return;
    }

    public SubscriptionOptions(List p0) {
        p0.getClass();
        new Object();
        subscriptionOptions = p0;
        return;
    }

    private final SubscriptionOption findLongestFreeTrial(List p0) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Iterable.iterator(..).next();
        Iterator.next(..).getFreePhase();
        if (if-eqz(SubscriptionOption.getFreePhase(..))) goto L_2d;
        SubscriptionOption.getFreePhase(..).getBillingPeriod();
        SubscriptionOptions.billingPeriodToDays$purchases_defaultsRelease(PricingPhase.getBillingPeriod(..));
        Integer.valueOf(SubscriptionOptions.billingPeriodToDays$purchases_defaultsRelease(..));
        new Pair(Iterator.next(..), Integer.valueOf(..));
      L_2d:
        if (if-eqz(new Pair(..))) goto L_9;
        new ArrayList(..).add(new Pair(..));
      L_33:
        new ArrayList(..).iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_3f;
      L_3f:
        Iterable.iterator(..).next();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_4a;
      L_4a:
        e.intValue();
      L_55:
        Iterable.iterator(..).next();
        e.intValue();
        if (if-ge(Number.intValue(..), Number.intValue(..))) goto L_68;
      L_68:
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_55;
      L_6e:
        if (if-eqz(Iterator.next(..))) goto L_77;
        return d;
      L_77:
        return new Pair(..);
    }

    private final SubscriptionOption findLowestNonFreeOffer(List p0) {
        new ArrayList();
        p0.iterator();
      L_9:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_33;
        Iterable.iterator(..).next();
        Iterator.next(..).getIntroPhase();
        if (if-eqz(SubscriptionOption.getIntroPhase(..))) goto L_2d;
        SubscriptionOption.getIntroPhase(..).getPrice();
        PricingPhase.getPrice(..).getAmountMicros();
        Long.valueOf(Price.getAmountMicros(..), v3);
        new Pair(Iterator.next(..), Long.valueOf(..));
      L_2d:
        if (if-eqz(new Pair(..))) goto L_9;
        new ArrayList(..).add(new Pair(..));
      L_33:
        new ArrayList(..).iterator();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_3f;
      L_3f:
        Iterable.iterator(..).next();
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_4a;
      L_4a:
        e.longValue();
      L_55:
        Iterable.iterator(..).next();
        e.longValue();
        if (if-lez(v6)) goto L_6a;
      L_6a:
        Iterable.iterator(..).hasNext();
        if (if-nez(Iterator.hasNext(..))) goto L_55;
      L_70:
        if (if-eqz(Iterator.next(..))) goto L_79;
        return d;
      L_79:
        return new Pair(..);
    }

    public static void getDefaultOffer$annotations() {
        return;
    }

    public void add(int p0, SubscriptionOption p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void add(int p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean add(SubscriptionOption p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean add(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean addAll(int p0, Collection p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean addAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void addFirst(SubscriptionOption p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void addFirst(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void addLast(SubscriptionOption p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void addLast(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final int billingPeriodToDays$purchases_defaultsRelease(Period p0) {
        p0.getClass();
        SubscriptionOptionsKt.access$getDAYS_IN_UNIT$p();
        p0.getUnit();
        Map.get(Period.getUnit(..));
        if (if-eqz(Map.get(..))) goto L_18;
        Map.get(..).intValue();
      L_18:
      L_19:
        p0.getValue();
        return Period.getValue(..);
    }

    public void clear() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean contains(SubscriptionOption p0) {
        p0.getClass();
        subscriptionOptions.contains(p0);
        return List.contains(..);
    }

    public final boolean contains(Object p0) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        0.contains(p0);
        return SubscriptionOptions.contains(..);
    }

    public boolean containsAll(Collection p0) {
        p0.getClass();
        subscriptionOptions.containsAll(p0);
        return List.containsAll(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-eqz(p0)) goto L_c;
        p0.getClass();
      L_c:
      L_d:
        SubscriptionOptions.class.equals(0);
        if (if-nez(Object.equals(..))) goto L_17;
        return 0;
      L_17:
        if (if-eqz(Object.equals(..))) goto L_1e;
      L_1e:
        if (if-eqz(p0)) goto L_36;
        a.c(subscriptionOptions);
        a.c(subscriptionOptions);
        Intrinsics.c(a.c(..), a.c(..));
        if (if-nez(Intrinsics.c(..))) goto L_35;
        return 0;
      L_35:
        return 1;
      L_36:
        return 0;
    }

    public SubscriptionOption get(int p0) {
        subscriptionOptions.get(p0);
        return List.get(..);
    }

    public Object get(int p0) {
        SubscriptionOptions.get(p0);
        return SubscriptionOptions.get(..);
    }

    public final SubscriptionOption getBasePlan() {
        Iterable.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_18;
        Iterable.iterator(..).next();
        Iterator.next(..).isBasePlan();
        if (if-eqz(SubscriptionOption.isBasePlan(..))) goto L_4;
      L_18:
      L_19:
        return 0;
    }

    public final SubscriptionOption getDefaultOffer() {
        Iterable.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_19;
        Iterable.iterator(..).next();
        Iterator.next(..).isBasePlan();
        if (if-eqz(SubscriptionOption.isBasePlan(..))) goto L_4;
      L_19:
      L_1a:
        if (if-nez(0)) goto L_1f;
        return 0;
      L_1f:
        new ArrayList();
        Iterable.iterator();
      L_28:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_3f;
        Iterable.iterator(..).next();
        Iterator.next(..).isBasePlan();
        if (if-nez(SubscriptionOption.isBasePlan(..))) goto L_28;
        new ArrayList(..).add(Iterator.next(..));
      L_3f:
        new ArrayList();
        new ArrayList(..).iterator();
      L_48:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_65;
        Iterable.iterator(..).next();
        Iterator.next(..).getTags();
        SubscriptionOption.getTags(..).contains("rc-ignore-offer");
        if (if-nez(List.contains(..))) goto L_48;
        new ArrayList(..).add(Iterator.next(..));
      L_65:
        new ArrayList();
        new ArrayList(..).iterator();
      L_6e:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_8b;
        Iterable.iterator(..).next();
        Iterator.next(..).getTags();
        SubscriptionOption.getTags(..).contains("rc-customer-center");
        if (if-nez(List.contains(..))) goto L_6e;
        new ArrayList(..).add(Iterator.next(..));
      L_8b:
        SubscriptionOptions.findLongestFreeTrial(new ArrayList(..));
        if (if-nez(SubscriptionOptions.findLongestFreeTrial(..))) goto L_99;
        SubscriptionOptions.findLowestNonFreeOffer(new ArrayList(..));
        if (if-nez(SubscriptionOptions.findLowestNonFreeOffer(..))) goto L_98;
        return 0;
      L_98:
        return SubscriptionOptions.findLowestNonFreeOffer(..);
      L_99:
        return SubscriptionOptions.findLongestFreeTrial(..);
    }

    public final SubscriptionOption getFreeTrial() {
        Iterable.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_18;
        Iterable.iterator(..).next();
        Iterator.next(..).getFreePhase();
        if (if-eqz(SubscriptionOption.getFreePhase(..))) goto L_4;
      L_18:
      L_19:
        return 0;
    }

    public final SubscriptionOption getIntroOffer() {
        Iterable.iterator();
      L_4:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_18;
        Iterable.iterator(..).next();
        Iterator.next(..).getIntroPhase();
        if (if-eqz(SubscriptionOption.getIntroPhase(..))) goto L_4;
      L_18:
      L_19:
        return 0;
    }

    public int getSize() {
        subscriptionOptions.size();
        return List.size(..);
    }

    public int hashCode() {
        a.c(subscriptionOptions);
        a.c(..).hashCode();
        return Object.hashCode(..);
    }

    public int indexOf(SubscriptionOption p0) {
        p0.getClass();
        subscriptionOptions.indexOf(p0);
        return List.indexOf(..);
    }

    public final int indexOf(Object p0) {
        if (if-nez(v0)) goto L_6;
        return -1;
      L_6:
        -1.indexOf(p0);
        return SubscriptionOptions.indexOf(..);
    }

    public boolean isEmpty() {
        subscriptionOptions.isEmpty();
        return List.isEmpty(..);
    }

    public Iterator iterator() {
        subscriptionOptions.iterator();
        return List.iterator(..);
    }

    public int lastIndexOf(SubscriptionOption p0) {
        p0.getClass();
        subscriptionOptions.lastIndexOf(p0);
        return List.lastIndexOf(..);
    }

    public final int lastIndexOf(Object p0) {
        if (if-nez(v0)) goto L_6;
        return -1;
      L_6:
        -1.lastIndexOf(p0);
        return SubscriptionOptions.lastIndexOf(..);
    }

    public ListIterator listIterator() {
        subscriptionOptions.listIterator();
        return List.listIterator(..);
    }

    public ListIterator listIterator(int p0) {
        subscriptionOptions.listIterator(p0);
        return List.listIterator(..);
    }

    public SubscriptionOption remove(int p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object remove(int p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean remove(Object p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean removeAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public SubscriptionOption removeFirst() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object removeFirst() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public SubscriptionOption removeLast() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object removeLast() {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public void replaceAll(UnaryOperator p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public boolean retainAll(Collection p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public SubscriptionOption set(int p0, SubscriptionOption p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public Object set(int p0, Object p1) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public final int size() {
        SubscriptionOptions.getSize();
        return SubscriptionOptions.getSize(..);
    }

    public void sort(Comparator p0) {
        new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw new UnsupportedOperationException(..);
    }

    public List subList(int p0, int p1) {
        subscriptionOptions.subList(p0, p1);
        return List.subList(..);
    }

    public Object[] toArray() {
        t40.T(this);
        return t40.T(..);
    }

    public Object[] toArray(Object[] p0) {
        p0.getClass();
        t40.U(this, p0);
        return t40.U(..);
    }

    public final List withTag(String p0) {
        p0.getClass();
        new ArrayList();
        Iterable.iterator();
      L_c:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_27;
        Iterable.iterator(..).next();
        Iterator.next(..).getTags();
        SubscriptionOption.getTags(..).contains(p0);
        if (if-eqz(List.contains(..))) goto L_c;
        new ArrayList(..).add(Iterator.next(..));
      L_27:
        return new ArrayList(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.SubscriptionOptionsKt
// ============================================================
package com.revenuecat.purchases.models;

public final class SubscriptionOptionsKt {
    private static final int DAYS_IN_DAY = 1;
    private static final int DAYS_IN_MONTH = 30;
    private static final Map DAYS_IN_UNIT = null;
    private static final int DAYS_IN_WEEK = 7;
    private static final int DAYS_IN_YEAR = 365;

    static <clinit>() {
        Integer.valueOf(1);
        new Pair(Period$Unit.DAY, Integer.valueOf(..));
        Integer.valueOf(7);
        new Pair(Period$Unit.WEEK, Integer.valueOf(..));
        Integer.valueOf(30);
        new Pair(Period$Unit.MONTH, Integer.valueOf(..));
        Integer.valueOf(365);
        new Pair(Period$Unit.YEAR, Integer.valueOf(..));
        c.f(Pair.<init>(..));
        DAYS_IN_UNIT = c.f(..);
        return;
    }

    public static final Map access$getDAYS_IN_UNIT$p() {
        return SubscriptionOptionsKt.DAYS_IN_UNIT;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.TestStoreProduct
// ============================================================
package com.revenuecat.purchases.models;

public final class TestStoreProduct {
    private final String description;
    private final PricingPhase freeTrialPricingPhase;
    private final String id;
    private final PricingPhase introPricePricingPhase;
    private final String name;
    private final Period period;
    private final PresentedOfferingContext presentedOfferingContext;
    private final Price price;
    private final PurchasingData purchasingData;
    private final String title;

    public TestStoreProduct(String p0, String p1, String p2, Price p3, Period p4, Period p5, Price p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new TestStoreProduct(p0, p1, p1, p2, p3, p4, p5, p6);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, Price p3, Period p4, Period p5, Price p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        new TestStoreProduct(p0, p1, p2, p3, p4, 0, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new TestStoreProduct(p0, p1, p2, p3, p4, 0, 0, 0, 0, 480, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new TestStoreProduct(p0, p1, p2, p3, p4, p5, 0, 0, 0, 448, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5, Period p6, Price p7) {
        Integer.valueOf(1);
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        if (if-eqz(p6)) goto L_32;
        p4.getCurrencyCode();
        new Price("Free", 0L, v11, Price.getCurrencyCode(..));
        new PricingPhase(p6, RecurrenceMode.FINITE_RECURRING, Integer.valueOf(..), new Price(..));
      L_32:
      L_34:
        if (if-eqz(p7)) goto L_46;
        new Period(1, Period$Unit.MONTH, "P1M");
        new PricingPhase(new Period(..), RecurrenceMode.FINITE_RECURRING, Integer.valueOf(..), p7);
      L_46:
        new TestStoreProduct(p0, p1, p2, p3, p4, p5, 0, new PricingPhase(..), 0, 256, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5, Period p6, Price p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_b;
      L_b:
        if (if-eqz(p8)) goto L_10;
      L_10:
        new TestStoreProduct(p0, p1, p2, p3, p4, 0, 0, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5, PricingPhase p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new TestStoreProduct(p0, p1, p2, p3, p4, p5, p6, 0, 0, 384, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5, PricingPhase p6, PricingPhase p7) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new TestStoreProduct(p0, p1, p2, p3, p4, p5, p6, p7, 0, 256, 0);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5, PricingPhase p6, PricingPhase p7, PresentedOfferingContext p8) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        new Object();
        id = p0;
        name = p1;
        title = p2;
        description = p3;
        price = p4;
        period = p5;
        freeTrialPricingPhase = p6;
        introPricePricingPhase = p7;
        presentedOfferingContext = p8;
        new Object(..).getId();
        new Object(..).getType();
        new SimulatedStorePurchasingData(TestStoreProduct.getId(..), TestStoreProduct.getType(..), new Object(..));
        purchasingData = new SimulatedStorePurchasingData(..);
        return;
    }

    public TestStoreProduct(String p0, String p1, String p2, String p3, Price p4, Period p5, PricingPhase p6, PricingPhase p7, PresentedOfferingContext p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        if (if-eqz(p10)) goto L_10;
      L_10:
        if (if-eqz(p9)) goto L_15;
      L_15:
        new TestStoreProduct(p0, p1, p2, p3, p4, 0, 0, 0, 0);
        return;
    }

    private final SubscriptionOptions buildSubscriptionOptions() {
        TestStoreProduct.getPeriod();
        if (if-nez(TestStoreProduct.getPeriod(..))) goto L_8;
        return 0;
      L_8:
        TestStoreProduct.getPeriod();
        TestStoreProduct.getPrice();
        new PricingPhase(TestStoreProduct.getPeriod(..), RecurrenceMode.INFINITE_RECURRING, 0, TestStoreProduct.getPrice(..));
        yp.v(PricingPhase.<init>(..));
        TestStoreProduct.getPurchasingData();
        new TestSubscriptionOption(yp.v(..), 0, 0, 0, 0, TestStoreProduct.getPurchasingData(..), 30, 0);
        if (if-nez(freeTrialPricingPhase)) goto L_3b;
        if (if-eqz(introPricePricingPhase)) goto L_3c;
      L_3b:
      L_3c:
        a.c(new PricingPhase(..));
        TestStoreProduct.getPurchasingData();
        new TestSubscriptionOption(a.c(..), 0, 0, 0, 0, TestStoreProduct.getPurchasingData(..), 30, 0);
        yp.v(TestSubscriptionOption.<init>(..));
        new SubscriptionOptions(yp.v(..));
        return new SubscriptionOptions(..);
    }

    public static void getPresentedOfferingIdentifier$annotations() {
        return;
    }

    public StoreProduct copyWithOfferingId(String p0) {
        p0.getClass();
        new PresentedOfferingContext(p0);
        TestStoreProduct.copyWithPresentedOfferingContext(new PresentedOfferingContext(..));
        return TestStoreProduct.copyWithPresentedOfferingContext(..);
    }

    public StoreProduct copyWithPresentedOfferingContext(PresentedOfferingContext p0) {
        TestStoreProduct.getId();
        TestStoreProduct.getName();
        TestStoreProduct.getTitle();
        TestStoreProduct.getDescription();
        TestStoreProduct.getPrice();
        TestStoreProduct.getPeriod();
        new TestStoreProduct(TestStoreProduct.getId(..), TestStoreProduct.getName(..), TestStoreProduct.getTitle(..), TestStoreProduct.getDescription(..), TestStoreProduct.getPrice(..), TestStoreProduct.getPeriod(..), freeTrialPricingPhase, introPricePricingPhase, p0);
        return new TestStoreProduct(..);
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
        Intrinsics.c(name, name);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(title, title);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(description, description);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(period, period);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(freeTrialPricingPhase, freeTrialPricingPhase);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(introPricePricingPhase, introPricePricingPhase);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        return 1;
    }

    public SubscriptionOption getDefaultOption() {
        TestStoreProduct.getSubscriptionOptions();
        if (if-eqz(TestStoreProduct.getSubscriptionOptions(..))) goto L_b;
        SubscriptionOptions.getDefaultOffer();
        return SubscriptionOptions.getDefaultOffer(..);
      L_b:
        return 0;
    }

    public String getDescription() {
        return description;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Period getPeriod() {
        return period;
    }

    public PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public String getPresentedOfferingIdentifier() {
        TestStoreProduct.getPresentedOfferingContext();
        if (if-eqz(TestStoreProduct.getPresentedOfferingContext(..))) goto L_b;
        PresentedOfferingContext.getOfferingIdentifier();
        return PresentedOfferingContext.getOfferingIdentifier(..);
      L_b:
        return 0;
    }

    public Price getPrice() {
        return price;
    }

    public PurchasingData getPurchasingData() {
        return purchasingData;
    }

    public String getSku() {
        TestStoreProduct.getId();
        return TestStoreProduct.getId(..);
    }

    public SubscriptionOptions getSubscriptionOptions() {
        TestStoreProduct.buildSubscriptionOptions();
        return TestStoreProduct.buildSubscriptionOptions(..);
    }

    public String getTitle() {
        return title;
    }

    public ProductType getType() {
        TestStoreProduct.getPeriod();
        if (if-nez(TestStoreProduct.getPeriod(..))) goto L_9;
        return ProductType.INAPP;
      L_9:
        return ProductType.SUBS;
    }

    public int hashCode() {
        id.hashCode();
        xp5.f(String.hashCode(..), name, 31);
        xp5.f(xp5.f(..), title, 31);
        xp5.f(xp5.f(..), description, 31);
        price.hashCode();
        if (if-nez(period)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        if (if-nez(freeTrialPricingPhase)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(introPricePricingPhase)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(presentedOfferingContext)) goto L_4d;
      L_4d:
        presentedOfferingContext.hashCode();
      L_51:
        return Price.hashCode(..);
    }

    public String toString() {
        new StringBuilder("TestStoreProduct(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", name=");
        new StringBuilder(..).append(name);
        new StringBuilder(..).append(", title=");
        new StringBuilder(..).append(title);
        new StringBuilder(..).append(", description=");
        new StringBuilder(..).append(description);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", period=");
        new StringBuilder(..).append(period);
        new StringBuilder(..).append(", freeTrialPricingPhase=");
        new StringBuilder(..).append(freeTrialPricingPhase);
        new StringBuilder(..).append(", introPricePricingPhase=");
        new StringBuilder(..).append(introPricePricingPhase);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.TestSubscriptionOption
// ============================================================
package com.revenuecat.purchases.models;

final class TestSubscriptionOption {
    private final String basePlanId;
    private final InstallmentsInfo installmentsInfo;
    private final PresentedOfferingContext presentedOfferingContext;
    private final List pricingPhases;
    private final PurchasingData purchasingData;
    private final List tags;

    public TestSubscriptionOption(List p0, String p1, List p2, PresentedOfferingContext p3, InstallmentsInfo p4, PurchasingData p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        new Object();
        pricingPhases = p0;
        basePlanId = p1;
        tags = p2;
        presentedOfferingContext = p3;
        installmentsInfo = p4;
        purchasingData = p5;
        return;
    }

    public TestSubscriptionOption(List p0, String p1, List p2, PresentedOfferingContext p3, InstallmentsInfo p4, PurchasingData p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz("testBasePlanId")) goto L_d;
      L_d:
        if (if-eqz("testBasePlanId")) goto L_19;
        new PresentedOfferingContext("offering");
      L_19:
        if (if-eqz("offering")) goto L_1f;
      L_1f:
        new TestSubscriptionOption(p0, "testBasePlanId", EmptyList.d, new PresentedOfferingContext(..), 0, p5);
        return;
    }

    public final String getBasePlanId() {
        return basePlanId;
    }

    public String getId() {
        TestSubscriptionOption.getPricingPhases();
        List.size();
        if (if-ne(List.size(..), 1)) goto L_e;
        return basePlanId;
      L_e:
        xp5.l(basePlanId, ":testOfferId");
        return xp5.l(..);
    }

    public InstallmentsInfo getInstallmentsInfo() {
        return installmentsInfo;
    }

    public PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public String getPresentedOfferingIdentifier() {
        TestSubscriptionOption.getPresentedOfferingContext();
        PresentedOfferingContext.getOfferingIdentifier();
        return PresentedOfferingContext.getOfferingIdentifier(..);
    }

    public List getPricingPhases() {
        return pricingPhases;
    }

    public PurchasingData getPurchasingData() {
        return purchasingData;
    }

    public List getTags() {
        return tags;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Transaction
// ============================================================
package com.revenuecat.purchases.models;

public final class Transaction {
    public static final Parcelable$Creator CREATOR;
    private final String displayName;
    private final boolean isSandbox;
    private final Date originalPurchaseDate;
    private final Price price;
    private final String productId;
    private final String productIdentifier;
    private final Date purchaseDate;
    private final String revenuecatId;
    private final Store store;
    private final String storeTransactionId;
    private final String transactionIdentifier;

    static <clinit>() {
        new Transaction$Creator();
        CREATOR = new Transaction$Creator(..);
        return;
    }

    public Transaction(String p0, String p1, String p2, String p3, Date p4, String p5, Store p6) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        new Transaction(p0, p1, p2, p3, p4, p5, p6, 0, 0, 0, 0);
        return;
    }

    public Transaction(String p0, String p1, String p2, String p3, Date p4, String p5, Store p6, String p7, boolean p8, Date p9, Price p10) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p6.getClass();
        new Object();
        transactionIdentifier = p0;
        revenuecatId = p1;
        productIdentifier = p2;
        productId = p3;
        purchaseDate = p4;
        storeTransactionId = p5;
        store = p6;
        displayName = p7;
        isSandbox = p8;
        originalPurchaseDate = p9;
        price = p10;
        return;
    }

    public Transaction(String p0, String p1, String p2, String p3, Date p4, String p5, Store p6, String p7, boolean p8, Date p9, Price p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(p11)) goto L_1c;
      L_8:
      L_1c:
      L_1f:
        new Transaction(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public Transaction(String p0, JSONObject p1, Locale p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p1.getString("id");
        JSONObject.getString(..).getClass();
        p1.getString("id");
        JSONObject.getString(..).getClass();
        JSONObjectExtensionsKt.getDate(p1, "purchase_date");
        p1.optString("store_transaction_id");
        JSONObject.optString(..).getClass();
        StringsKt.N(JSONObject.optString(..));
        if (if-nez(StringsKt.N(..))) goto L_33;
      L_33:
      L_34:
        p1.getString("store");
        JSONObject.getString(..).getClass();
        Store.Companion.fromString(JSONObject.getString(..));
        p1.optString("display_name");
        JSONObject.optString(..).getClass();
        StringsKt.N(JSONObject.optString(..));
        if (if-nez(StringsKt.N(..))) goto L_54;
      L_54:
      L_55:
        p1.optBoolean("is_sandbox", 0);
        JSONObjectExtensionsKt.optDate(p1, "original_purchase_date");
        p1.optJSONObject("price");
        if (if-eqz(JSONObject.optJSONObject(..))) goto L_8d;
        JSONObject.optJSONObject(..).toString();
        if (if-eqz(JSONObject.toString(..))) goto L_8d;
        JsonTools.INSTANCE.getJson();
        JsonTools.getJson(..).getClass();
        SubscriptionInfoResponse$PriceResponse$Companion.serializer();
        JsonTools.getJson(..).b(JSONObject.toString(..), SubscriptionInfoResponse$PriceResponse$Companion.serializer(..));
        xu2.b(..).toPrice(p2);
      L_8d:
        new Transaction(JSONObject.getString(..), JSONObject.getString(..), p0, p0, JSONObjectExtensionsKt.getDate(..), 0, Store$Companion.fromString(..), 0, JSONObject.optBoolean(..), JSONObjectExtensionsKt.optDate(..), SubscriptionInfoResponse$PriceResponse.toPrice(..));
        return;
    }

    public Transaction(String p0, JSONObject p1, Locale p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p3)) goto L_b;
        Locale.getDefault();
        Locale.getDefault(..).getClass();
      L_b:
        new Transaction(p0, p1, Locale.getDefault(..));
        return;
    }

    public static void getProductId$annotations() {
        return;
    }

    public static void getRevenuecatId$annotations() {
        return;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(transactionIdentifier, transactionIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(revenuecatId, revenuecatId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(productIdentifier, productIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(productId, productId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(purchaseDate, purchaseDate);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(storeTransactionId, storeTransactionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eq(store, store)) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(displayName, displayName);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        if (if-eq(isSandbox, isSandbox)) goto L_67;
        return 0;
      L_67:
        Intrinsics.c(originalPurchaseDate, originalPurchaseDate);
        if (if-nez(Intrinsics.c(..))) goto L_72;
        return 0;
      L_72:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_7d;
        return 0;
      L_7d:
        return 1;
    }

    public final String getDisplayName() {
        return displayName;
    }

    public final Date getOriginalPurchaseDate() {
        return originalPurchaseDate;
    }

    public final Price getPrice() {
        return price;
    }

    public final String getProductId() {
        return productId;
    }

    public final String getProductIdentifier() {
        return productIdentifier;
    }

    public final Date getPurchaseDate() {
        return purchaseDate;
    }

    public final String getRevenuecatId() {
        return revenuecatId;
    }

    public final Store getStore() {
        return store;
    }

    public final String getStoreTransactionId() {
        return storeTransactionId;
    }

    public final String getTransactionIdentifier() {
        return transactionIdentifier;
    }

    public int hashCode() {
        transactionIdentifier.hashCode();
        xp5.f(String.hashCode(..), revenuecatId, 31);
        xp5.f(xp5.f(..), productIdentifier, 31);
        xp5.f(xp5.f(..), productId, 31);
        purchaseDate.hashCode();
        if (if-nez(storeTransactionId)) goto L_2a;
      L_2a:
        0.hashCode();
      L_2e:
        store.hashCode();
        if (if-nez(displayName)) goto L_3e;
      L_3e:
        0.hashCode();
      L_42:
        xp5.e(Object.hashCode(..), 31, isSandbox);
        if (if-nez(originalPurchaseDate)) goto L_50;
      L_50:
        0.hashCode();
      L_54:
        if (if-nez(price)) goto L_5b;
      L_5b:
        price.hashCode();
      L_5f:
        return xp5.e(..);
    }

    public final boolean isSandbox() {
        return isSandbox;
    }

    public String toString() {
        new StringBuilder("Transaction(transactionIdentifier=");
        new StringBuilder(..).append(transactionIdentifier);
        new StringBuilder(..).append(", revenuecatId=");
        new StringBuilder(..).append(revenuecatId);
        new StringBuilder(..).append(", productIdentifier=");
        new StringBuilder(..).append(productIdentifier);
        new StringBuilder(..).append(", productId=");
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(", purchaseDate=");
        new StringBuilder(..).append(purchaseDate);
        new StringBuilder(..).append(", storeTransactionId=");
        new StringBuilder(..).append(storeTransactionId);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", displayName=");
        new StringBuilder(..).append(displayName);
        new StringBuilder(..).append(", isSandbox=");
        new StringBuilder(..).append(isSandbox);
        new StringBuilder(..).append(", originalPurchaseDate=");
        new StringBuilder(..).append(originalPurchaseDate);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.getClass();
        p0.writeString(transactionIdentifier);
        p0.writeString(revenuecatId);
        p0.writeString(productIdentifier);
        p0.writeString(productId);
        p0.writeSerializable(purchaseDate);
        p0.writeString(storeTransactionId);
        store.name();
        p0.writeString(Enum.name(..));
        p0.writeString(displayName);
        p0.writeInt(isSandbox);
        p0.writeSerializable(originalPurchaseDate);
        if (if-nez(price)) goto L_42;
        p0.writeInt(0);
        return;
      L_42:
        p0.writeInt(1);
        0.writeToParcel(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum$$serializer
// ============================================================
package com.revenuecat.purchases.models;

public final class Checksum$$serializer {
    public static final Checksum$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new Checksum$$serializer();
        INSTANCE = new Checksum$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.models.Checksum", new Checksum$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("algo", 0);
        PluginGeneratedSerialDescriptor.j("value", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private Checksum$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        Checksum.access$get$childSerializers$cp();
        return 2;
    }

    public Checksum deserialize(Decoder p0) {
        p0.getClass();
        Checksum$$serializer.getDescriptor();
        p0.a(Checksum$$serializer.getDescriptor(..));
        Checksum.access$get$childSerializers$cp();
      L_16:
        if (if-eqz(1)) goto L_3d;
        Decoder.a(..).u(Checksum$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_3b;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).r(Checksum$$serializer.getDescriptor(..), 1);
      L_2a:
        l61.f(kp0.u(..));
        return 0;
      L_2e:
        Decoder.a(..).c0(Checksum$$serializer.getDescriptor(..), 0, kp0.u(..), 0);
      L_3b:
      L_3d:
        Decoder.a(..).b(Checksum$$serializer.getDescriptor(..));
        new Checksum(0, kp0.c0(..), kp0.r(..), 0);
        return new Checksum(..);
    }

    public Object deserialize(Decoder p0) {
        Checksum$$serializer.deserialize(p0);
        return Checksum$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return Checksum$$serializer.descriptor;
    }

    public void serialize(Encoder p0, Checksum p1) {
        p0.getClass();
        p1.getClass();
        Checksum$$serializer.getDescriptor();
        p0.a(Checksum$$serializer.getDescriptor(..));
        Checksum.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), Checksum$$serializer.getDescriptor(..));
        Encoder.a(..).b(Checksum$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        Checksum$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum$Algorithm
// ============================================================
package com.revenuecat.purchases.models;

public final class Checksum$Algorithm extends Enum {
    private static final Checksum$Algorithm[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final Checksum$Algorithm$Companion Companion;
    public static final Checksum$Algorithm MD5;
    public static final Checksum$Algorithm SHA256;
    public static final Checksum$Algorithm SHA384;
    public static final Checksum$Algorithm SHA512;
    private final String algorithmName;

    private static final Checksum$Algorithm[] $values() {
        return v0;
    }

    static <clinit>() {
        new Checksum$Algorithm("SHA256", 0, "SHA-256");
        SHA256 = new Checksum$Algorithm(..);
        new Checksum$Algorithm("SHA384", 1, "SHA-384");
        SHA384 = new Checksum$Algorithm(..);
        new Checksum$Algorithm("SHA512", 2, "SHA-512");
        SHA512 = new Checksum$Algorithm(..);
        new Checksum$Algorithm("MD5", 3, "MD5");
        MD5 = new Checksum$Algorithm(..);
        Checksum$Algorithm.$values();
        $VALUES = Checksum$Algorithm.$values(..);
        new Checksum$Algorithm$Companion(0);
        Companion = new Checksum$Algorithm$Companion(..);
        a.a(LazyThreadSafetyMode.e, Checksum$Algorithm$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private Checksum$Algorithm(String p0, int p1, String p2) {
        new Enum(p0, p1);
        algorithmName = p2;
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return Checksum$Algorithm.$cachedSerializer$delegate;
    }

    public static Checksum$Algorithm valueOf(String p0) {
        Enum.valueOf(Checksum$Algorithm.class, p0);
        return Enum.valueOf(..);
    }

    public static Checksum$Algorithm[] values() {
        Checksum$Algorithm.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getAlgorithmName() {
        return algorithmName;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum$Algorithm$Companion
// ============================================================
package com.revenuecat.purchases.models;

public final class Checksum$Algorithm$Companion {
    private Checksum$Algorithm$Companion() {
        new Object();
        return;
    }

    public Checksum$Algorithm$Companion(DefaultConstructorMarker p0) {
        new Checksum$Algorithm$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        Checksum$Algorithm.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final Checksum$Algorithm fromString(String p0) {
        p0.getClass();
        p0.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        String.toLowerCase(..).hashCode();
        String.toLowerCase(..).equals("md5");
        if (if-nez(String.equals(..))) goto L_1d;
      L_1d:
        return Checksum$Algorithm.MD5;
        Checksum$Algorithm.MD5.equals("sha512");
        if (if-nez(String.equals(..))) goto L_29;
      L_29:
        return Checksum$Algorithm.SHA512;
        Checksum$Algorithm.SHA512.equals("sha384");
        if (if-nez(String.equals(..))) goto L_35;
      L_35:
        return Checksum$Algorithm.SHA384;
        Checksum$Algorithm.SHA384.equals("sha256");
        if (if-nez(String.equals(..))) goto L_42;
      L_40:
        return 0;
      L_42:
        return Checksum$Algorithm.SHA256;
    }

    public final KSerializer serializer() {
        Checksum$Algorithm$Companion.get$cachedSerializer();
        return Checksum$Algorithm$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum$Algorithm$Companion$1
// ============================================================
package com.revenuecat.purchases.models;

final class Checksum$Algorithm$Companion$1 extends Lambda {
    public static final Checksum$Algorithm$Companion$1 INSTANCE;

    static <clinit>() {
        new Checksum$Algorithm$Companion$1();
        INSTANCE = new Checksum$Algorithm$Companion$1(..);
        return;
    }

    public Checksum$Algorithm$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        Checksum$Algorithm$Companion$1.invoke();
        return Checksum$Algorithm$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        Checksum$Algorithm.values();
        db7.s("com.revenuecat.purchases.models.Checksum.Algorithm", Checksum$Algorithm.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum$ChecksumValidationException
// ============================================================
package com.revenuecat.purchases.models;

public final class Checksum$ChecksumValidationException extends Exception {
    public Checksum$ChecksumValidationException() {
        new Exception();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Checksum$Companion
// ============================================================
package com.revenuecat.purchases.models;

public final class Checksum$Companion {
    private Checksum$Companion() {
        new Object();
        return;
    }

    public Checksum$Companion(DefaultConstructorMarker p0) {
        new Checksum$Companion();
        return;
    }

    public final Checksum generate(byte[] p0, Checksum$Algorithm p1) {
        p0.getClass();
        p1.getClass();
        p1.getAlgorithmName();
        MessageDigest.getInstance(Checksum$Algorithm.getAlgorithmName(..));
        MessageDigest.getInstance(..).digest(p0);
        MessageDigest.digest(..).getClass();
        ChecksumKt.toHexString(MessageDigest.digest(..));
        new Checksum(p1, ChecksumKt.toHexString(..));
        return new Checksum(..);
    }

    public final KSerializer serializer() {
        return Checksum$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.ChecksumKt$toHexString$1
// ============================================================
package com.revenuecat.purchases.models;

final class ChecksumKt$toHexString$1 extends Lambda {
    public static final ChecksumKt$toHexString$1 INSTANCE;

    static <clinit>() {
        new ChecksumKt$toHexString$1();
        INSTANCE = new ChecksumKt$toHexString$1(..);
        return;
    }

    public ChecksumKt$toHexString$1() {
        new Lambda(1);
        return;
    }

    public final CharSequence invoke(byte p0) {
        Byte.valueOf(p0);
        Arrays.copyOf(v0, 1);
        String.format("%02x", Arrays.copyOf(..));
        return String.format(..);
    }

    public Object invoke(Object p0) {
        p0.byteValue();
        ChecksumKt$toHexString$1.invoke(Number.byteValue(..));
        return ChecksumKt$toHexString$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GooglePurchasingData$InAppProduct
// ============================================================
package com.revenuecat.purchases.models;

public final class GooglePurchasingData$InAppProduct extends GooglePurchasingData {
    private final xt4 productDetails;
    private final String productId;

    public GooglePurchasingData$InAppProduct(String p0, xt4 p1) {
        p0.getClass();
        p1.getClass();
        new GooglePurchasingData(0);
        productId = p0;
        productDetails = p1;
        return;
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
        Intrinsics.c(productDetails, productDetails);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final xt4 getProductDetails() {
        return productDetails;
    }

    public String getProductId() {
        return productId;
    }

    public int hashCode() {
        productId.hashCode();
        a.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("InAppProduct(productId=");
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(", productDetails=");
        new StringBuilder(..).append(productDetails);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GooglePurchasingData$Subscription
// ============================================================
package com.revenuecat.purchases.models;

public final class GooglePurchasingData$Subscription extends GooglePurchasingData {
    private final List addOnProducts;
    private final Period billingPeriod;
    private final String optionId;
    private final xt4 productDetails;
    private final String productId;
    private final String token;

    public GooglePurchasingData$Subscription(String p0, String p1, xt4 p2, String p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new GooglePurchasingData$Subscription(p0, p1, p2, p3, 0, 0);
        return;
    }

    public GooglePurchasingData$Subscription(String p0, String p1, xt4 p2, String p3, Period p4, List p5) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p3.getClass();
        new GooglePurchasingData(0);
        productId = p0;
        optionId = p1;
        productDetails = p2;
        token = p3;
        billingPeriod = p4;
        addOnProducts = p5;
        return;
    }

    public GooglePurchasingData$Subscription(String p0, String p1, xt4 p2, String p3, Period p4, List p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        new GooglePurchasingData$Subscription(p0, p1, p2, p3, 0, 0);
        return;
    }

    public static void getAddOnProducts$annotations() {
        return;
    }

    public static void getBillingPeriod$annotations() {
        return;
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
        Intrinsics.c(optionId, optionId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(productDetails, productDetails);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(token, token);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(billingPeriod, billingPeriod);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(addOnProducts, addOnProducts);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final List getAddOnProducts() {
        return addOnProducts;
    }

    public final Period getBillingPeriod() {
        return billingPeriod;
    }

    public final String getOptionId() {
        return optionId;
    }

    public final xt4 getProductDetails() {
        return productDetails;
    }

    public String getProductId() {
        return productId;
    }

    public final String getToken() {
        return token;
    }

    public int hashCode() {
        productId.hashCode();
        xp5.f(String.hashCode(..), optionId, 31);
        xp5.f(xp5.f(..), a, 31);
        xp5.f(xp5.f(..), token, 31);
        if (if-nez(billingPeriod)) goto L_24;
      L_24:
        0.hashCode();
      L_28:
        if (if-nez(addOnProducts)) goto L_2f;
      L_2f:
        addOnProducts.hashCode();
      L_33:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("Subscription(productId=");
        new StringBuilder(..).append(productId);
        new StringBuilder(..).append(", optionId=");
        new StringBuilder(..).append(optionId);
        new StringBuilder(..).append(", productDetails=");
        new StringBuilder(..).append(productDetails);
        new StringBuilder(..).append(", token=");
        new StringBuilder(..).append(token);
        new StringBuilder(..).append(", billingPeriod=");
        new StringBuilder(..).append(billingPeriod);
        new StringBuilder(..).append(", addOnProducts=");
        db0.q(new StringBuilder(..), addOnProducts, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.GoogleReplacementMode$CREATOR
// ============================================================
package com.revenuecat.purchases.models;

public final class GoogleReplacementMode$CREATOR {
    private GoogleReplacementMode$CREATOR() {
        new Object();
        return;
    }

    public GoogleReplacementMode$CREATOR(DefaultConstructorMarker p0) {
        new GoogleReplacementMode$CREATOR();
        return;
    }

    public GoogleReplacementMode createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        if (if-eqz(Parcel.readString(..))) goto L_e;
        GoogleReplacementMode.valueOf(Parcel.readString(..));
        return GoogleReplacementMode.valueOf(..);
      L_e:
        return 0;
    }

    public Object createFromParcel(Parcel p0) {
        GoogleReplacementMode$CREATOR.createFromParcel(p0);
        return GoogleReplacementMode$CREATOR.createFromParcel(..);
    }

    public final GoogleReplacementMode fromPlayBillingClientMode(Integer p0) {
        if (if-eqz(p0)) goto L_20;
        GoogleReplacementMode.values();
      L_9:
        if (if-ge(0, v1)) goto L_1b;
        GoogleReplacementMode.getPlayBillingClientMode();
        p0.intValue();
        if (if-ne(Integer.intValue(..), GoogleReplacementMode.getPlayBillingClientMode(..))) goto L_18;
        return v3;
      L_18:
      L_1b:
        ag5.m("Array contains no element matching the predicate.");
      L_20:
        return 0;
    }

    public GoogleReplacementMode[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        GoogleReplacementMode$CREATOR.newArray(p0);
        return GoogleReplacementMode$CREATOR.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Period$Creator
// ============================================================
package com.revenuecat.purchases.models;

public final class Period$Creator {
    public Period$Creator() {
        new Object();
        return;
    }

    public final Period createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readInt();
        p0.readString();
        Period$Unit.valueOf(Parcel.readString(..));
        p0.readString();
        new Period(Parcel.readInt(..), Period$Unit.valueOf(..), Parcel.readString(..));
        return new Period(..);
    }

    public Object createFromParcel(Parcel p0) {
        Period$Creator.createFromParcel(p0);
        return Period$Creator.createFromParcel(..);
    }

    public final Period[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        Period$Creator.newArray(p0);
        return Period$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Period$Factory
// ============================================================
package com.revenuecat.purchases.models;

public final class Period$Factory {
    private Period$Factory() {
        new Object();
        return;
    }

    public Period$Factory(DefaultConstructorMarker p0) {
        new Period$Factory();
        return;
    }

    public final Period create(String p0) {
        p0.getClass();
        PeriodKt.access$toPeriod(p0);
        d.intValue();
        new Period(Number.intValue(..), e, p0);
        return new Period(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Period$Unit
// ============================================================
package com.revenuecat.purchases.models;

public final class Period$Unit extends Enum {
    private static final Period$Unit[] $VALUES;
    public static final Period$Unit DAY;
    public static final Period$Unit MONTH;
    public static final Period$Unit UNKNOWN;
    public static final Period$Unit WEEK;
    public static final Period$Unit YEAR;

    private static final Period$Unit[] $values() {
        return v0;
    }

    static <clinit>() {
        new Period$Unit("DAY", 0);
        DAY = new Period$Unit(..);
        new Period$Unit("WEEK", 1);
        WEEK = new Period$Unit(..);
        new Period$Unit("MONTH", 2);
        MONTH = new Period$Unit(..);
        new Period$Unit("YEAR", 3);
        YEAR = new Period$Unit(..);
        new Period$Unit("UNKNOWN", 4);
        UNKNOWN = new Period$Unit(..);
        Period$Unit.$values();
        $VALUES = Period$Unit.$values(..);
        return;
    }

    private Period$Unit(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static Period$Unit valueOf(String p0) {
        Enum.valueOf(Period$Unit.class, p0);
        return Enum.valueOf(..);
    }

    public static Period$Unit[] values() {
        Period$Unit.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PeriodKt$toPeriod$1$toInt$1
// ============================================================
package com.revenuecat.purchases.models;

final class PeriodKt$toPeriod$1$toInt$1 extends Lambda {
    public static final PeriodKt$toPeriod$1$toInt$1 INSTANCE;

    static <clinit>() {
        new PeriodKt$toPeriod$1$toInt$1();
        INSTANCE = new PeriodKt$toPeriod$1$toInt$1(..);
        return;
    }

    public PeriodKt$toPeriod$1$toInt$1() {
        new Lambda(1);
        return;
    }

    public final Integer invoke(String p0) {
        p0.getClass();
        p0.getClass();
        p0.length();
        if (if-gez(String.length(..))) goto L_10;
      L_10:
        pw5.D(0, p0);
        StringsKt.toIntOrNull(pw5.D(..));
        if (if-eqz(StringsKt.toIntOrNull(..))) goto L_1e;
        StringsKt.toIntOrNull(..).intValue();
      L_1e:
        Integer.valueOf(Integer.intValue(..));
        return Integer.valueOf(..);
    }

    public Object invoke(Object p0) {
        PeriodKt$toPeriod$1$toInt$1.invoke(p0);
        return PeriodKt$toPeriod$1$toInt$1.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PeriodSerializer$descriptor$1
// ============================================================
package com.revenuecat.purchases.models;

final class PeriodSerializer$descriptor$1 extends Lambda {
    public static final PeriodSerializer$descriptor$1 INSTANCE;

    static <clinit>() {
        new PeriodSerializer$descriptor$1();
        INSTANCE = new PeriodSerializer$descriptor$1(..);
        return;
    }

    public PeriodSerializer$descriptor$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PeriodSerializer$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        np3.G0(op2.a);
        p0.a("value", cq2.b, EmptyList.d);
        np3.H0(yv5.a);
        p0.a("unit", bw5.b, EmptyList.d);
        p0.a("iso8601", bw5.b, EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Price$Creator
// ============================================================
package com.revenuecat.purchases.models;

public final class Price$Creator {
    public Price$Creator() {
        new Object();
        return;
    }

    public final Price createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readLong();
        p0.readString();
        new Price(Parcel.readString(..), Parcel.readLong(..), v2, Parcel.readString(..));
        return new Price(..);
    }

    public Object createFromParcel(Parcel p0) {
        Price$Creator.createFromParcel(p0);
        return Price$Creator.createFromParcel(..);
    }

    public final Price[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        Price$Creator.newArray(p0);
        return Price$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PriceSerializer$descriptor$1
// ============================================================
package com.revenuecat.purchases.models;

final class PriceSerializer$descriptor$1 extends Lambda {
    public static final PriceSerializer$descriptor$1 INSTANCE;

    static <clinit>() {
        new PriceSerializer$descriptor$1();
        INSTANCE = new PriceSerializer$descriptor$1(..);
        return;
    }

    public PriceSerializer$descriptor$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PriceSerializer$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        np3.H0(yv5.a);
        p0.a("formatted", bw5.b, EmptyList.d);
        cj3.a.getClass();
        p0.a("amount_micros", uj3.b, EmptyList.d);
        p0.a("currency_code", bw5.b, EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PricingPhase$Creator
// ============================================================
package com.revenuecat.purchases.models;

public final class PricingPhase$Creator {
    public PricingPhase$Creator() {
        new Object();
        return;
    }

    public final PricingPhase createFromParcel(Parcel p0) {
        p0.getClass();
        Period.CREATOR.createFromParcel(p0);
        p0.readString();
        RecurrenceMode.valueOf(Parcel.readString(..));
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_1d;
      L_1d:
        p0.readInt();
        Integer.valueOf(Parcel.readInt(..));
      L_25:
        Price.CREATOR.createFromParcel(p0);
        new PricingPhase(Parcelable$Creator.createFromParcel(..), RecurrenceMode.valueOf(..), Integer.valueOf(..), Parcelable$Creator.createFromParcel(..));
        return new PricingPhase(..);
    }

    public Object createFromParcel(Parcel p0) {
        PricingPhase$Creator.createFromParcel(p0);
        return PricingPhase$Creator.createFromParcel(..);
    }

    public final PricingPhase[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        PricingPhase$Creator.newArray(p0);
        return PricingPhase$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.PricingPhaseSerializer$descriptor$1
// ============================================================
package com.revenuecat.purchases.models;

final class PricingPhaseSerializer$descriptor$1 extends Lambda {
    public static final PricingPhaseSerializer$descriptor$1 INSTANCE;

    static <clinit>() {
        new PricingPhaseSerializer$descriptor$1();
        INSTANCE = new PricingPhaseSerializer$descriptor$1(..);
        return;
    }

    public PricingPhaseSerializer$descriptor$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PricingPhaseSerializer$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        PeriodSerializer.INSTANCE.getDescriptor();
        p0.a("billing_period", PeriodSerializer.getDescriptor(..), EmptyList.d);
        RecurrenceModeSerializer.INSTANCE.getDescriptor();
        p0.a("recurrence_mode", RecurrenceModeSerializer.getDescriptor(..), EmptyList.d);
        PricingPhaseSerializer.access$getNullableIntSerializer$p();
        kh5.getDescriptor();
        p0.a("billing_cycle_count", kh5.getDescriptor(..), EmptyList.d);
        PriceSerializer.INSTANCE.getDescriptor();
        p0.a("price", PriceSerializer.getDescriptor(..), EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.RecurrenceModeSerializer$descriptor$1
// ============================================================
package com.revenuecat.purchases.models;

final class RecurrenceModeSerializer$descriptor$1 extends Lambda {
    public static final RecurrenceModeSerializer$descriptor$1 INSTANCE;

    static <clinit>() {
        new RecurrenceModeSerializer$descriptor$1();
        INSTANCE = new RecurrenceModeSerializer$descriptor$1(..);
        return;
    }

    public RecurrenceModeSerializer$descriptor$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        RecurrenceModeSerializer$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        np3.H0(yv5.a);
        p0.a("name", bw5.b, EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreProduct$DefaultImpls
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreProduct$DefaultImpls {
    public static String formattedPricePerMonth(StoreProduct p0, Locale p1) {
        p1.getClass();
        StoreProduct.access$formattedPricePerMonth$jd(p0, p1);
        return StoreProduct.access$formattedPricePerMonth$jd(..);
    }

    public static String formattedPricePerMonth$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        StoreProduct.formattedPricePerMonth$default(p0, p1, p2, p3);
        return StoreProduct.formattedPricePerMonth$default(..);
    }

    public static void getPresentedOfferingIdentifier$annotations() {
        return;
    }

    public static void getSku$annotations() {
        return;
    }

    public static Price pricePerDay(StoreProduct p0, Locale p1) {
        p1.getClass();
        StoreProduct.access$pricePerDay$jd(p0, p1);
        return StoreProduct.access$pricePerDay$jd(..);
    }

    public static Price pricePerDay$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        StoreProduct.pricePerDay$default(p0, p1, p2, p3);
        return StoreProduct.pricePerDay$default(..);
    }

    public static Price pricePerMonth(StoreProduct p0, Locale p1) {
        p1.getClass();
        StoreProduct.access$pricePerMonth$jd(p0, p1);
        return StoreProduct.access$pricePerMonth$jd(..);
    }

    public static Price pricePerMonth$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        StoreProduct.pricePerMonth$default(p0, p1, p2, p3);
        return StoreProduct.pricePerMonth$default(..);
    }

    public static Price pricePerWeek(StoreProduct p0, Locale p1) {
        p1.getClass();
        StoreProduct.access$pricePerWeek$jd(p0, p1);
        return StoreProduct.access$pricePerWeek$jd(..);
    }

    public static Price pricePerWeek$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        StoreProduct.pricePerWeek$default(p0, p1, p2, p3);
        return StoreProduct.pricePerWeek$default(..);
    }

    public static Price pricePerYear(StoreProduct p0, Locale p1) {
        p1.getClass();
        StoreProduct.access$pricePerYear$jd(p0, p1);
        return StoreProduct.access$pricePerYear$jd(..);
    }

    public static Price pricePerYear$default(StoreProduct p0, Locale p1, int p2, Object p3) {
        StoreProduct.pricePerYear$default(p0, p1, p2, p3);
        return StoreProduct.pricePerYear$default(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreReplacementMode$Companion
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreReplacementMode$Companion {
    private StoreReplacementMode$Companion() {
        new Object();
        return;
    }

    public StoreReplacementMode$Companion(DefaultConstructorMarker p0) {
        new StoreReplacementMode$Companion();
        return;
    }

    public final StoreReplacementMode fromName$purchases_defaultsRelease(String p0) {
        p0.getClass();
        StoreReplacementMode.access$getAllModes$cp();
        Iterable.iterator();
      L_b:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_23;
        Iterable.iterator(..).next();
        Iterator.next(..).getName();
        Intrinsics.c(StoreReplacementMode.getName(..), p0);
        if (if-eqz(Intrinsics.c(..))) goto L_b;
      L_23:
      L_24:
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreReplacementMode$Creator
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreReplacementMode$Creator {
    public StoreReplacementMode$Creator() {
        new Object();
        return;
    }

    public final StoreReplacementMode createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        new StoreReplacementMode(Parcel.readString(..));
        return new StoreReplacementMode(..);
    }

    public Object createFromParcel(Parcel p0) {
        StoreReplacementMode$Creator.createFromParcel(p0);
        return StoreReplacementMode$Creator.createFromParcel(..);
    }

    public final StoreReplacementMode[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        StoreReplacementMode$Creator.newArray(p0);
        return StoreReplacementMode$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.StoreTransaction$Creator
// ============================================================
package com.revenuecat.purchases.models;

public final class StoreTransaction$Creator {
    public StoreTransaction$Creator() {
        new Object();
        return;
    }

    public final StoreTransaction createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.createStringArrayList();
        p0.readString();
        ProductType.valueOf(Parcel.readString(..));
        p0.readLong();
        p0.readString();
        p0.readString();
        PurchaseState.valueOf(Parcel.readString(..));
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_30;
      L_2e:
      L_30:
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_38;
      L_38:
      L_39:
        Boolean.valueOf(0);
      L_3e:
        p0.readString();
        JSONObjectParceler.INSTANCE.create(p0);
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_50;
      L_50:
        PresentedOfferingContext.CREATOR.createFromParcel(p0);
      L_56:
        p0.readString();
        p0.readString();
        PurchaseType.valueOf(Parcel.readString(..));
        p0.readString();
        p0.readString();
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_85;
      L_85:
        p0.readInt();
        new LinkedHashMap(Parcel.readInt(..));
      L_96:
        if (if-eq(0, Parcel.readInt(..))) goto L_ac;
        p0.readString();
        p0.readString();
        new LinkedHashMap(..).put(Parcel.readString(..), Parcel.readString(..));
      L_ac:
        StoreTransaction.class.getClassLoader();
        p0.readParcelable(Class.getClassLoader(..));
        new StoreTransaction(Parcel.readString(..), 0, ProductType.valueOf(..), Parcel.readLong(..), v5, Parcel.readString(..), PurchaseState.valueOf(..), Boolean.valueOf(..), Parcel.readString(..), JSONObjectParceler.create(..), Parcelable$Creator.createFromParcel(..), Parcel.readString(..), PurchaseType.valueOf(..), Parcel.readString(..), Parcel.readString(..));
        return new StoreTransaction(..);
    }

    public Object createFromParcel(Parcel p0) {
        StoreTransaction$Creator.createFromParcel(p0);
        return StoreTransaction$Creator.createFromParcel(..);
    }

    public final StoreTransaction[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        StoreTransaction$Creator.newArray(p0);
        return StoreTransaction$Creator.newArray(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.SubscriptionOption$DefaultImpls
// ============================================================
package com.revenuecat.purchases.models;

public final class SubscriptionOption$DefaultImpls {
    public static Period getBillingPeriod(SubscriptionOption p0) {
        SubscriptionOption.access$getBillingPeriod$jd(p0);
        return SubscriptionOption.access$getBillingPeriod$jd(..);
    }

    public static PricingPhase getFreePhase(SubscriptionOption p0) {
        SubscriptionOption.access$getFreePhase$jd(p0);
        return SubscriptionOption.access$getFreePhase$jd(..);
    }

    public static PricingPhase getFullPricePhase(SubscriptionOption p0) {
        SubscriptionOption.access$getFullPricePhase$jd(p0);
        return SubscriptionOption.access$getFullPricePhase$jd(..);
    }

    public static PricingPhase getIntroPhase(SubscriptionOption p0) {
        SubscriptionOption.access$getIntroPhase$jd(p0);
        return SubscriptionOption.access$getIntroPhase$jd(..);
    }

    public static void getPresentedOfferingIdentifier$annotations() {
        return;
    }

    public static boolean isBasePlan(SubscriptionOption p0) {
        SubscriptionOption.access$isBasePlan$jd(p0);
        return SubscriptionOption.access$isBasePlan$jd(..);
    }

    public static boolean isPrepaid(SubscriptionOption p0) {
        SubscriptionOption.access$isPrepaid$jd(p0);
        return SubscriptionOption.access$isPrepaid$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.SubscriptionOptions$Companion
// ============================================================
package com.revenuecat.purchases.models;

final class SubscriptionOptions$Companion {
    private SubscriptionOptions$Companion() {
        new Object();
        return;
    }

    public SubscriptionOptions$Companion(DefaultConstructorMarker p0) {
        new SubscriptionOptions$Companion();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.models.Transaction$Creator
// ============================================================
package com.revenuecat.purchases.models;

public final class Transaction$Creator {
    public Transaction$Creator() {
        new Object();
        return;
    }

    public final Transaction createFromParcel(Parcel p0) {
        p0.getClass();
        p0.readString();
        p0.readString();
        p0.readString();
        p0.readString();
        p0.readSerializable();
        p0.readString();
        p0.readString();
        Store.valueOf(Parcel.readString(..));
        p0.readString();
        p0.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_35;
      L_33:
      L_35:
      L_37:
        p0.readSerializable();
        p0.readInt();
        if (if-nez(Parcel.readInt(..))) goto L_46;
      L_46:
        Price.CREATOR.createFromParcel(p0);
      L_4c:
        new Transaction(Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readString(..), Parcel.readSerializable(..), Parcel.readString(..), Store.valueOf(..), Parcel.readString(..), 1, Parcel.readSerializable(..), Parcelable$Creator.createFromParcel(..));
        return new Transaction(..);
    }

    public Object createFromParcel(Parcel p0) {
        Transaction$Creator.createFromParcel(p0);
        return Transaction$Creator.createFromParcel(..);
    }

    public final Transaction[] newArray(int p0) {
        return this;
    }

    public Object[] newArray(int p0) {
        Transaction$Creator.newArray(p0);
        return Transaction$Creator.newArray(..);
    }

}

