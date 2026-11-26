// Package bundle: com.revenuecat.purchases.common.responses (9 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.CustomerInfoResponseJsonKeys
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class CustomerInfoResponseJsonKeys {
    public static final String ENTITLEMENTS = "entitlements";
    public static final String FIRST_SEEN = "first_seen";
    public static final CustomerInfoResponseJsonKeys INSTANCE = null;
    public static final String MANAGEMENT_URL = "management_url";
    public static final String NON_SUBSCRIPTIONS = "non_subscriptions";
    public static final String ORIGINAL_APPLICATION_VERSION = "original_application_version";
    public static final String ORIGINAL_APP_USER_ID = "original_app_user_id";
    public static final String ORIGINAL_PURCHASE_DATE = "original_purchase_date";
    public static final String PURCHASE_DATE = "purchase_date";
    public static final String REQUEST_DATE = "request_date";
    public static final String REQUEST_DATE_MS = "request_date_ms";
    public static final String SUBSCRIBER = "subscriber";
    public static final String SUBSCRIPTIONS = "subscriptions";

    static <clinit>() {
        new CustomerInfoResponseJsonKeys();
        INSTANCE = new CustomerInfoResponseJsonKeys(..);
        return;
    }

    private CustomerInfoResponseJsonKeys() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.EntitlementsResponseJsonKeys
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class EntitlementsResponseJsonKeys {
    public static final String EXPIRES_DATE = "expires_date";
    public static final EntitlementsResponseJsonKeys INSTANCE = null;
    public static final String PRODUCT_IDENTIFIER = "product_identifier";
    public static final String PRODUCT_PLAN_IDENTIFIER = "product_plan_identifier";
    public static final String PURCHASE_DATE = "purchase_date";

    static <clinit>() {
        new EntitlementsResponseJsonKeys();
        INSTANCE = new EntitlementsResponseJsonKeys(..);
        return;
    }

    private EntitlementsResponseJsonKeys() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.ProductResponseJsonKeys
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class ProductResponseJsonKeys {
    public static final String BILLING_ISSUES_DETECTED_AT = "billing_issues_detected_at";
    public static final String EXPIRES_DATE = "expires_date";
    public static final ProductResponseJsonKeys INSTANCE = null;
    public static final String IS_SANDBOX = "is_sandbox";
    public static final String MANAGEMENT_URL = "management_url";
    public static final String ORIGINAL_PURCHASE_DATE = "original_purchase_date";
    public static final String OWNERSHIP_TYPE = "ownership_type";
    public static final String PERIOD_TYPE = "period_type";
    public static final String PRODUCT_PLAN_IDENTIFIER = "product_plan_identifier";
    public static final String PURCHASE_DATE = "purchase_date";
    public static final String STORE = "store";
    public static final String UNSUBSCRIBE_DETECTED_AT = "unsubscribe_detected_at";

    static <clinit>() {
        new ProductResponseJsonKeys();
        INSTANCE = new ProductResponseJsonKeys(..);
        return;
    }

    private ProductResponseJsonKeys() {
        new Object();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.SubscriptionInfoResponse
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class SubscriptionInfoResponse {
    private static final KSerializer[] $childSerializers;
    public static final SubscriptionInfoResponse$Companion Companion;
    private final Date autoResumeDate;
    private final Date billingIssuesDetectedAt;
    private final String displayName;
    private final Date expiresDate;
    private final Date gracePeriodExpiresDate;
    private final boolean isSandbox;
    private final String managementURL;
    private final Date originalPurchaseDate;
    private final OwnershipType ownershipType;
    private final PeriodType periodType;
    private final SubscriptionInfoResponse$PriceResponse price;
    private final String productPlanIdentifier;
    private final Date purchaseDate;
    private final Date refundedAt;
    private final Store store;
    private final String storeTransactionId;
    private final Date unsubscribeDetectedAt;

    static <clinit>() {
        new SubscriptionInfoResponse$Companion(0);
        Companion = new SubscriptionInfoResponse$Companion(..);
        OwnershipType.Companion.serializer();
        PeriodType.Companion.serializer();
        $childSerializers = 17;
        return;
    }

    public SubscriptionInfoResponse(int p0, Date p1, Date p2, Date p3, Store p4, boolean p5, Date p6, Date p7, Date p8, OwnershipType p9, PeriodType p10, Date p11, String p12, Date p13, String p14, SubscriptionInfoResponse$PriceResponse p15, String p16, String p17, ih5 p18) {
        if (if-ne(537, v0)) goto L_99;
        new Object();
        purchaseDate = p1;
        if (if-nez(p1)) goto L_13;
        originalPurchaseDate = 0;
      L_13:
        originalPurchaseDate = p2;
      L_15:
        if (if-nez(p1)) goto L_1c;
        expiresDate = 0;
      L_1c:
        expiresDate = p3;
      L_1e:
        store = p4;
        isSandbox = p5;
        if (if-nez(p1)) goto L_29;
        unsubscribeDetectedAt = 0;
      L_29:
        unsubscribeDetectedAt = p6;
      L_2b:
        if (if-nez(p1)) goto L_32;
        billingIssuesDetectedAt = 0;
      L_32:
        billingIssuesDetectedAt = p7;
      L_34:
        if (if-nez(p1)) goto L_3b;
        gracePeriodExpiresDate = 0;
      L_3b:
        gracePeriodExpiresDate = p8;
      L_3d:
        if (if-nez(p1)) goto L_46;
        ownershipType = OwnershipType.UNKNOWN;
      L_46:
        ownershipType = p9;
      L_48:
        periodType = p10;
        if (if-nez(OwnershipType.UNKNOWN)) goto L_51;
        refundedAt = 0;
      L_51:
        refundedAt = p11;
      L_53:
        if (if-nez(OwnershipType.UNKNOWN)) goto L_5a;
        storeTransactionId = 0;
      L_5a:
        storeTransactionId = p12;
      L_5e:
        if (if-nez(p12)) goto L_65;
        autoResumeDate = 0;
      L_65:
        autoResumeDate = p13;
      L_69:
        if (if-nez(p13)) goto L_70;
        displayName = 0;
      L_70:
        displayName = p14;
      L_74:
        if (if-nez(p14)) goto L_7b;
        price = 0;
      L_7b:
        price = p15;
      L_7f:
        if (if-nez(32768)) goto L_88;
        productPlanIdentifier = 0;
      L_88:
        productPlanIdentifier = p16;
      L_8c:
        if (if-nez(p0)) goto L_94;
        managementURL = 0;
        return;
      L_94:
        managementURL = p17;
        return;
      L_99:
        SubscriptionInfoResponse$$serializer.getDescriptor();
        de4.H(p17, 537, SubscriptionInfoResponse$$serializer.getDescriptor(..));
        throw 0;
    }

    public SubscriptionInfoResponse(Date p0, Date p1, Date p2, Store p3, boolean p4, Date p5, Date p6, Date p7, OwnershipType p8, PeriodType p9, Date p10, String p11, Date p12, String p13, SubscriptionInfoResponse$PriceResponse p14, String p15, String p16) {
        p0.getClass();
        p3.getClass();
        p8.getClass();
        p9.getClass();
        new Object();
        purchaseDate = p0;
        originalPurchaseDate = p1;
        expiresDate = p2;
        store = p3;
        isSandbox = p4;
        unsubscribeDetectedAt = p5;
        billingIssuesDetectedAt = p6;
        gracePeriodExpiresDate = p7;
        ownershipType = p8;
        periodType = p9;
        refundedAt = p10;
        storeTransactionId = p11;
        autoResumeDate = p12;
        displayName = p13;
        price = p14;
        productPlanIdentifier = p15;
        managementURL = p16;
        return;
    }

    public SubscriptionInfoResponse(Date p0, Date p1, Date p2, Store p3, boolean p4, Date p5, Date p6, Date p7, OwnershipType p8, PeriodType p9, Date p10, String p11, Date p12, String p13, SubscriptionInfoResponse$PriceResponse p14, String p15, String p16, int p17, DefaultConstructorMarker p18) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_19;
      L_19:
      L_1b:
        if (if-eqz(v1)) goto L_21;
      L_21:
      L_23:
        if (if-eqz(v1)) goto L_29;
      L_29:
      L_2b:
        if (if-eqz(v1)) goto L_33;
      L_33:
      L_35:
        if (if-eqz(OwnershipType.UNKNOWN)) goto L_3b;
      L_3b:
      L_3d:
        if (if-eqz(OwnershipType.UNKNOWN)) goto L_43;
      L_43:
      L_45:
        if (if-eqz(OwnershipType.UNKNOWN)) goto L_4c;
      L_4c:
      L_4e:
        if (if-eqz(OwnershipType.UNKNOWN)) goto L_55;
      L_55:
      L_57:
        if (if-eqz(OwnershipType.UNKNOWN)) goto L_5e;
      L_5e:
      L_60:
        if (if-eqz(32768)) goto L_69;
      L_69:
      L_6b:
        if (if-eqz(p17)) goto L_7d;
      L_72:
      L_7d:
      L_80:
        new SubscriptionInfoResponse(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return SubscriptionInfoResponse.$childSerializers;
    }

    public static SubscriptionInfoResponse copy$default(SubscriptionInfoResponse p0, Date p1, Date p2, Date p3, Store p4, boolean p5, Date p6, Date p7, Date p8, OwnershipType p9, PeriodType p10, Date p11, String p12, Date p13, String p14, SubscriptionInfoResponse$PriceResponse p15, String p16, String p17, int p18, Object p19) {
        if (if-eqz(v2)) goto L_b;
      L_b:
      L_d:
        if (if-eqz(v3)) goto L_14;
      L_14:
      L_16:
        if (if-eqz(v4)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(v5)) goto L_26;
      L_26:
      L_28:
        if (if-eqz(v6)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v7)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v8)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v9)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v10)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v11)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v12)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v13)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v14)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(v15)) goto L_80;
      L_80:
      L_82:
        if (if-eqz(p1)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(32768)) goto L_97;
      L_97:
      L_99:
        if (if-eqz(0x10000)) goto L_c8;
      L_c8:
      L_ec:
        p0.copy(p0, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return SubscriptionInfoResponse.copy(..);
    }

    public static void getAutoResumeDate$annotations() {
        return;
    }

    public static void getBillingIssuesDetectedAt$annotations() {
        return;
    }

    public static void getDisplayName$annotations() {
        return;
    }

    public static void getExpiresDate$annotations() {
        return;
    }

    public static void getGracePeriodExpiresDate$annotations() {
        return;
    }

    public static void getManagementURL$annotations() {
        return;
    }

    public static void getOriginalPurchaseDate$annotations() {
        return;
    }

    public static void getOwnershipType$annotations() {
        return;
    }

    public static void getPeriodType$annotations() {
        return;
    }

    public static void getPrice$annotations() {
        return;
    }

    public static void getProductPlanIdentifier$annotations() {
        return;
    }

    public static void getPurchaseDate$annotations() {
        return;
    }

    public static void getRefundedAt$annotations() {
        return;
    }

    public static void getStore$annotations() {
        return;
    }

    public static void getStoreTransactionId$annotations() {
        return;
    }

    public static void getUnsubscribeDetectedAt$annotations() {
        return;
    }

    public static void isSandbox$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(SubscriptionInfoResponse p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, ISO8601DateSerializer.INSTANCE, purchaseDate);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_11;
      L_11:
        if (if-eqz(originalPurchaseDate)) goto L_1b;
      L_15:
        p1.A(p2, 1, ISO8601DateSerializer.INSTANCE, originalPurchaseDate);
      L_1b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(expiresDate)) goto L_2c;
      L_26:
        p1.A(p2, 2, ISO8601DateSerializer.INSTANCE, expiresDate);
      L_2c:
        p1.V(p2, 3, StoreSerializer.INSTANCE, store);
        p1.T(p2, 4, isSandbox);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_41;
      L_41:
        if (if-eqz(unsubscribeDetectedAt)) goto L_4b;
      L_45:
        p1.A(p2, 5, ISO8601DateSerializer.INSTANCE, unsubscribeDetectedAt);
      L_4b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_52;
      L_52:
        if (if-eqz(billingIssuesDetectedAt)) goto L_5c;
      L_56:
        p1.A(p2, 6, ISO8601DateSerializer.INSTANCE, billingIssuesDetectedAt);
      L_5c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_63;
      L_63:
        if (if-eqz(gracePeriodExpiresDate)) goto L_6d;
      L_67:
        p1.A(p2, 7, ISO8601DateSerializer.INSTANCE, gracePeriodExpiresDate);
      L_6d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_74;
      L_74:
        if (if-eq(ownershipType, OwnershipType.UNKNOWN)) goto L_85;
      L_7a:
        p1.V(p2, 8, OwnershipType.UNKNOWN, ownershipType);
      L_85:
        p1.V(p2, 9, SubscriptionInfoResponse.$childSerializers, periodType);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_97;
      L_97:
        if (if-eqz(refundedAt)) goto L_a2;
      L_9b:
        p1.A(p2, 10, ISO8601DateSerializer.INSTANCE, refundedAt);
      L_a2:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a9;
      L_a9:
        if (if-eqz(storeTransactionId)) goto L_b6;
      L_ad:
        p1.A(p2, 11, bw5.a, storeTransactionId);
      L_b6:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_bd;
      L_bd:
        if (if-eqz(autoResumeDate)) goto L_c8;
      L_c1:
        p1.A(p2, 12, ISO8601DateSerializer.INSTANCE, autoResumeDate);
      L_c8:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_cf;
      L_cf:
        if (if-eqz(displayName)) goto L_dc;
      L_d3:
        p1.A(p2, 13, bw5.a, displayName);
      L_dc:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_e3;
      L_e3:
        if (if-eqz(price)) goto L_f0;
      L_e7:
        p1.A(p2, 14, SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE, price);
      L_f0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f7;
      L_f7:
        if (if-eqz(productPlanIdentifier)) goto L_104;
      L_fb:
        p1.A(p2, 15, bw5.a, productPlanIdentifier);
      L_104:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_10b;
      L_10b:
        if (if-eqz(managementURL)) goto L_118;
      L_10f:
        p1.A(p2, 16, bw5.a, managementURL);
      L_118:
        return;
    }

    public final Date component1() {
        return purchaseDate;
    }

    public final PeriodType component10() {
        return periodType;
    }

    public final Date component11() {
        return refundedAt;
    }

    public final String component12() {
        return storeTransactionId;
    }

    public final Date component13() {
        return autoResumeDate;
    }

    public final String component14() {
        return displayName;
    }

    public final SubscriptionInfoResponse$PriceResponse component15() {
        return price;
    }

    public final String component16() {
        return productPlanIdentifier;
    }

    public final String component17() {
        return managementURL;
    }

    public final Date component2() {
        return originalPurchaseDate;
    }

    public final Date component3() {
        return expiresDate;
    }

    public final Store component4() {
        return store;
    }

    public final boolean component5() {
        return isSandbox;
    }

    public final Date component6() {
        return unsubscribeDetectedAt;
    }

    public final Date component7() {
        return billingIssuesDetectedAt;
    }

    public final Date component8() {
        return gracePeriodExpiresDate;
    }

    public final OwnershipType component9() {
        return ownershipType;
    }

    public final SubscriptionInfoResponse copy(Date p0, Date p1, Date p2, Store p3, boolean p4, Date p5, Date p6, Date p7, OwnershipType p8, PeriodType p9, Date p10, String p11, Date p12, String p13, SubscriptionInfoResponse$PriceResponse p14, String p15, String p16) {
        p0.getClass();
        p3.getClass();
        p8.getClass();
        p9.getClass();
        new SubscriptionInfoResponse(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new SubscriptionInfoResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(purchaseDate, purchaseDate);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(originalPurchaseDate, originalPurchaseDate);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(expiresDate, expiresDate);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        if (if-eq(store, store)) goto L_34;
        return 0;
      L_34:
        if (if-eq(isSandbox, isSandbox)) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(unsubscribeDetectedAt, unsubscribeDetectedAt);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        Intrinsics.c(billingIssuesDetectedAt, billingIssuesDetectedAt);
        if (if-nez(Intrinsics.c(..))) goto L_51;
        return 0;
      L_51:
        Intrinsics.c(gracePeriodExpiresDate, gracePeriodExpiresDate);
        if (if-nez(Intrinsics.c(..))) goto L_5c;
        return 0;
      L_5c:
        if (if-eq(ownershipType, ownershipType)) goto L_63;
        return 0;
      L_63:
        if (if-eq(periodType, periodType)) goto L_6a;
        return 0;
      L_6a:
        Intrinsics.c(refundedAt, refundedAt);
        if (if-nez(Intrinsics.c(..))) goto L_75;
        return 0;
      L_75:
        Intrinsics.c(storeTransactionId, storeTransactionId);
        if (if-nez(Intrinsics.c(..))) goto L_80;
        return 0;
      L_80:
        Intrinsics.c(autoResumeDate, autoResumeDate);
        if (if-nez(Intrinsics.c(..))) goto L_8b;
        return 0;
      L_8b:
        Intrinsics.c(displayName, displayName);
        if (if-nez(Intrinsics.c(..))) goto L_96;
        return 0;
      L_96:
        Intrinsics.c(price, price);
        if (if-nez(Intrinsics.c(..))) goto L_a1;
        return 0;
      L_a1:
        Intrinsics.c(productPlanIdentifier, productPlanIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_ac;
        return 0;
      L_ac:
        Intrinsics.c(managementURL, managementURL);
        if (if-nez(Intrinsics.c(..))) goto L_b7;
        return 0;
      L_b7:
        return 1;
    }

    public final Date getAutoResumeDate() {
        return autoResumeDate;
    }

    public final Date getBillingIssuesDetectedAt() {
        return billingIssuesDetectedAt;
    }

    public final String getDisplayName() {
        return displayName;
    }

    public final Date getExpiresDate() {
        return expiresDate;
    }

    public final Date getGracePeriodExpiresDate() {
        return gracePeriodExpiresDate;
    }

    public final String getManagementURL() {
        return managementURL;
    }

    public final Date getOriginalPurchaseDate() {
        return originalPurchaseDate;
    }

    public final OwnershipType getOwnershipType() {
        return ownershipType;
    }

    public final PeriodType getPeriodType() {
        return periodType;
    }

    public final SubscriptionInfoResponse$PriceResponse getPrice() {
        return price;
    }

    public final String getProductPlanIdentifier() {
        return productPlanIdentifier;
    }

    public final Date getPurchaseDate() {
        return purchaseDate;
    }

    public final Date getRefundedAt() {
        return refundedAt;
    }

    public final Store getStore() {
        return store;
    }

    public final String getStoreTransactionId() {
        return storeTransactionId;
    }

    public final Date getUnsubscribeDetectedAt() {
        return unsubscribeDetectedAt;
    }

    public int hashCode() {
        purchaseDate.hashCode();
        if (if-nez(originalPurchaseDate)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        if (if-nez(expiresDate)) goto L_1c;
      L_1c:
        0.hashCode();
      L_20:
        store.hashCode();
        xp5.e(Object.hashCode(..), 31, isSandbox);
        if (if-nez(unsubscribeDetectedAt)) goto L_36;
      L_36:
        0.hashCode();
      L_3a:
        if (if-nez(billingIssuesDetectedAt)) goto L_42;
      L_42:
        0.hashCode();
      L_46:
        if (if-nez(gracePeriodExpiresDate)) goto L_4e;
      L_4e:
        0.hashCode();
      L_52:
        ownershipType.hashCode();
        periodType.hashCode();
        if (if-nez(refundedAt)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(storeTransactionId)) goto L_76;
      L_76:
        0.hashCode();
      L_7a:
        if (if-nez(autoResumeDate)) goto L_82;
      L_82:
        0.hashCode();
      L_86:
        if (if-nez(displayName)) goto L_8e;
      L_8e:
        0.hashCode();
      L_92:
        if (if-nez(price)) goto L_9a;
      L_9a:
        0.hashCode();
      L_9e:
        if (if-nez(productPlanIdentifier)) goto L_a6;
      L_a6:
        0.hashCode();
      L_aa:
        if (if-nez(managementURL)) goto L_b1;
      L_b1:
        managementURL.hashCode();
      L_b5:
        return Object.hashCode(..);
    }

    public final boolean isSandbox() {
        return isSandbox;
    }

    public String toString() {
        new StringBuilder("SubscriptionInfoResponse(purchaseDate=");
        new StringBuilder(..).append(purchaseDate);
        new StringBuilder(..).append(", originalPurchaseDate=");
        new StringBuilder(..).append(originalPurchaseDate);
        new StringBuilder(..).append(", expiresDate=");
        new StringBuilder(..).append(expiresDate);
        new StringBuilder(..).append(", store=");
        new StringBuilder(..).append(store);
        new StringBuilder(..).append(", isSandbox=");
        new StringBuilder(..).append(isSandbox);
        new StringBuilder(..).append(", unsubscribeDetectedAt=");
        new StringBuilder(..).append(unsubscribeDetectedAt);
        new StringBuilder(..).append(", billingIssuesDetectedAt=");
        new StringBuilder(..).append(billingIssuesDetectedAt);
        new StringBuilder(..).append(", gracePeriodExpiresDate=");
        new StringBuilder(..).append(gracePeriodExpiresDate);
        new StringBuilder(..).append(", ownershipType=");
        new StringBuilder(..).append(ownershipType);
        new StringBuilder(..).append(", periodType=");
        new StringBuilder(..).append(periodType);
        new StringBuilder(..).append(", refundedAt=");
        new StringBuilder(..).append(refundedAt);
        new StringBuilder(..).append(", storeTransactionId=");
        new StringBuilder(..).append(storeTransactionId);
        new StringBuilder(..).append(", autoResumeDate=");
        new StringBuilder(..).append(autoResumeDate);
        new StringBuilder(..).append(", displayName=");
        new StringBuilder(..).append(displayName);
        new StringBuilder(..).append(", price=");
        new StringBuilder(..).append(price);
        new StringBuilder(..).append(", productPlanIdentifier=");
        new StringBuilder(..).append(productPlanIdentifier);
        new StringBuilder(..).append(", managementURL=");
        sx2.r(new StringBuilder(..), managementURL, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.SubscriptionInfoResponse$$serializer
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class SubscriptionInfoResponse$$serializer {
    public static final SubscriptionInfoResponse$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new SubscriptionInfoResponse$$serializer();
        INSTANCE = new SubscriptionInfoResponse$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.responses.SubscriptionInfoResponse", new SubscriptionInfoResponse$$serializer(..), 17);
        PluginGeneratedSerialDescriptor.j("purchase_date", 0);
        PluginGeneratedSerialDescriptor.j("original_purchase_date", 1);
        PluginGeneratedSerialDescriptor.j("expires_date", 1);
        PluginGeneratedSerialDescriptor.j("store", 0);
        PluginGeneratedSerialDescriptor.j("is_sandbox", 0);
        PluginGeneratedSerialDescriptor.j("unsubscribe_detected_at", 1);
        PluginGeneratedSerialDescriptor.j("billing_issues_detected_at", 1);
        PluginGeneratedSerialDescriptor.j("grace_period_expires_date", 1);
        PluginGeneratedSerialDescriptor.j("ownership_type", 1);
        PluginGeneratedSerialDescriptor.j("period_type", 0);
        PluginGeneratedSerialDescriptor.j("refunded_at", 1);
        PluginGeneratedSerialDescriptor.j("store_transaction_id", 1);
        PluginGeneratedSerialDescriptor.j("auto_resume_date", 1);
        PluginGeneratedSerialDescriptor.j("display_name", 1);
        PluginGeneratedSerialDescriptor.j("price", 1);
        PluginGeneratedSerialDescriptor.j("product_plan_identifier", 1);
        PluginGeneratedSerialDescriptor.j("management_url", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private SubscriptionInfoResponse$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        SubscriptionInfoResponse.access$get$childSerializers$cp();
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(ISO8601DateSerializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 17;
    }

    public SubscriptionInfoResponse deserialize(Decoder p0) {
        p0.getClass();
        SubscriptionInfoResponse$$serializer.getDescriptor();
        p0.a(SubscriptionInfoResponse$$serializer.getDescriptor(..));
        SubscriptionInfoResponse.access$get$childSerializers$cp();
      L_2d:
        if (if-eqz(1)) goto L_1ae;
        Decoder.a(..).u(SubscriptionInfoResponse$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 16, bw5.a, 0);
      L_4a:
      L_4b:
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 15, bw5.a, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 14, SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 13, bw5.a, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 12, ISO8601DateSerializer.INSTANCE, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 11, bw5.a, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 10, ISO8601DateSerializer.INSTANCE, 0);
        Decoder.a(..).c0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 9, 10, 0);
        Decoder.a(..).c0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 8, 10, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 7, ISO8601DateSerializer.INSTANCE, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 6, ISO8601DateSerializer.INSTANCE, 0);
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 5, ISO8601DateSerializer.INSTANCE, 6);
      L_116:
      L_118:
        Decoder.a(..).W(SubscriptionInfoResponse$$serializer.getDescriptor(..), 4);
        Decoder.a(..).c0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 3, StoreSerializer.INSTANCE, 4);
      L_13e:
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 2, ISO8601DateSerializer.INSTANCE, 0);
      L_157:
        Decoder.a(..).a0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 1, ISO8601DateSerializer.INSTANCE, 0);
        Decoder.a(..).c0(SubscriptionInfoResponse$$serializer.getDescriptor(..), 0, ISO8601DateSerializer.INSTANCE, 0);
      L_194:
      L_1ae:
        Decoder.a(..).b(SubscriptionInfoResponse$$serializer.getDescriptor(..));
        new SubscriptionInfoResponse(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.W(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..));
        return new SubscriptionInfoResponse(..);
    }

    public Object deserialize(Decoder p0) {
        SubscriptionInfoResponse$$serializer.deserialize(p0);
        return SubscriptionInfoResponse$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return SubscriptionInfoResponse$$serializer.descriptor;
    }

    public void serialize(Encoder p0, SubscriptionInfoResponse p1) {
        p0.getClass();
        p1.getClass();
        SubscriptionInfoResponse$$serializer.getDescriptor();
        p0.a(SubscriptionInfoResponse$$serializer.getDescriptor(..));
        SubscriptionInfoResponse.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), SubscriptionInfoResponse$$serializer.getDescriptor(..));
        Encoder.a(..).b(SubscriptionInfoResponse$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        SubscriptionInfoResponse$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.SubscriptionInfoResponse$Companion
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class SubscriptionInfoResponse$Companion {
    private SubscriptionInfoResponse$Companion() {
        new Object();
        return;
    }

    public SubscriptionInfoResponse$Companion(DefaultConstructorMarker p0) {
        new SubscriptionInfoResponse$Companion();
        return;
    }

    public final KSerializer serializer() {
        return SubscriptionInfoResponse$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.SubscriptionInfoResponse$PriceResponse
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class SubscriptionInfoResponse$PriceResponse {
    public static final SubscriptionInfoResponse$PriceResponse$Companion Companion;
    private final double amount;
    private final String currencyCode;

    static <clinit>() {
        new SubscriptionInfoResponse$PriceResponse$Companion(0);
        Companion = new SubscriptionInfoResponse$PriceResponse$Companion(..);
        return;
    }

    public SubscriptionInfoResponse$PriceResponse(double p0, String p1) {
        p1.getClass();
        new Object();
        amount = p0;
        currencyCode = p1;
        return;
    }

    public SubscriptionInfoResponse$PriceResponse(int p0, double p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        amount = p1;
        currencyCode = p2;
        return;
      L_d:
        SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor();
        de4.H(p0, 3, SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
        throw 0;
    }

    public static SubscriptionInfoResponse$PriceResponse copy$default(SubscriptionInfoResponse$PriceResponse p0, double p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(amount, v2, currencyCode);
        return SubscriptionInfoResponse$PriceResponse.copy(..);
    }

    public static void getAmount$annotations() {
        return;
    }

    public static void getCurrencyCode$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(SubscriptionInfoResponse$PriceResponse p0, lp0 p1, SerialDescriptor p2) {
        p1.d0(p2, 0, amount, v2);
        p1.U(p2, 1, currencyCode);
        return;
    }

    public final double component1() {
        return amount;
    }

    public final String component2() {
        return currencyCode;
    }

    public final SubscriptionInfoResponse$PriceResponse copy(double p0, String p1) {
        p1.getClass();
        new SubscriptionInfoResponse$PriceResponse(p0, v2, p1);
        return new SubscriptionInfoResponse$PriceResponse(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Double.compare(amount, v4, amount, v6);
        if (if-eqz(Double.compare(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(currencyCode, currencyCode);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final double getAmount() {
        return amount;
    }

    public final String getCurrencyCode() {
        return currencyCode;
    }

    public int hashCode() {
        Double.hashCode(amount, v1);
        currencyCode.hashCode();
        return String.hashCode(..);
    }

    public final Price toPrice(Locale p0) {
        p0.getClass();
        NumberFormat.getCurrencyInstance(p0);
        Currency.getInstance(currencyCode);
        NumberFormat.getCurrencyInstance(..).setCurrency(Currency.getInstance(..));
        NumberFormat.getCurrencyInstance(..).format(amount, v1);
        NumberFormat.format(..).getClass();
        new Price(NumberFormat.format(..), amount, v2, currencyCode);
        return new Price(..);
    }

    public String toString() {
        new StringBuilder("PriceResponse(amount=");
        new StringBuilder(..).append(amount, v2);
        new StringBuilder(..).append(", currencyCode=");
        sx2.r(new StringBuilder(..), currencyCode, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.SubscriptionInfoResponse$PriceResponse$$serializer
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class SubscriptionInfoResponse$PriceResponse$$serializer {
    public static final SubscriptionInfoResponse$PriceResponse$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new SubscriptionInfoResponse$PriceResponse$$serializer();
        INSTANCE = new SubscriptionInfoResponse$PriceResponse$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.responses.SubscriptionInfoResponse.PriceResponse", new SubscriptionInfoResponse$PriceResponse$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("amount", 0);
        PluginGeneratedSerialDescriptor.j("currency", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private SubscriptionInfoResponse$PriceResponse$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public SubscriptionInfoResponse$PriceResponse deserialize(Decoder p0) {
        p0.getClass();
        SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor();
        p0.a(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
      L_14:
        if (if-eqz(1)) goto L_35;
        Decoder.a(..).u(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_33;
        if (if-eqz(kp0.u(..))) goto L_2c;
        if (if-ne(kp0.u(..), 1)) goto L_28;
        Decoder.a(..).r(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..), 1);
      L_28:
        l61.f(kp0.u(..));
        return 0;
      L_2c:
        Decoder.a(..).b0(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..), 0);
      L_33:
      L_35:
        Decoder.a(..).b(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
        new SubscriptionInfoResponse$PriceResponse(0, kp0.b0(..), v8, kp0.r(..), 0);
        return new SubscriptionInfoResponse$PriceResponse(..);
    }

    public Object deserialize(Decoder p0) {
        SubscriptionInfoResponse$PriceResponse$$serializer.deserialize(p0);
        return SubscriptionInfoResponse$PriceResponse$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return SubscriptionInfoResponse$PriceResponse$$serializer.descriptor;
    }

    public void serialize(Encoder p0, SubscriptionInfoResponse$PriceResponse p1) {
        p0.getClass();
        p1.getClass();
        SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor();
        p0.a(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
        SubscriptionInfoResponse$PriceResponse.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
        Encoder.a(..).b(SubscriptionInfoResponse$PriceResponse$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        SubscriptionInfoResponse$PriceResponse$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.responses.SubscriptionInfoResponse$PriceResponse$Companion
// ============================================================
package com.revenuecat.purchases.common.responses;

public final class SubscriptionInfoResponse$PriceResponse$Companion {
    private SubscriptionInfoResponse$PriceResponse$Companion() {
        new Object();
        return;
    }

    public SubscriptionInfoResponse$PriceResponse$Companion(DefaultConstructorMarker p0) {
        new SubscriptionInfoResponse$PriceResponse$Companion();
        return;
    }

    public final KSerializer serializer() {
        return SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE;
    }

}

