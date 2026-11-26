// Package bundle: com.revenuecat.purchases.paywalls.events (35 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.BackendPaywallComponentFields
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class BackendPaywallComponentFields {
    private final String componentName;
    private final String componentType;
    private final String componentUrl;
    private final String componentValue;
    private final String currentPackageIdentifier;
    private final String currentProductIdentifier;
    private final Integer defaultIndex;
    private final String defaultPackageIdentifier;
    private final String defaultProductIdentifier;
    private final String destinationContextName;
    private final Integer destinationIndex;
    private final String destinationPackageIdentifier;
    private final String destinationProductIdentifier;
    private final String originContextName;
    private final Integer originIndex;
    private final String originPackageIdentifier;
    private final String originProductIdentifier;
    private final String resultingPackageIdentifier;
    private final String resultingProductIdentifier;

    public BackendPaywallComponentFields() {
        new BackendPaywallComponentFields(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public BackendPaywallComponentFields(String p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18) {
        new Object();
        componentType = p0;
        componentName = p1;
        componentValue = p2;
        componentUrl = p3;
        originIndex = p4;
        destinationIndex = p5;
        originContextName = p6;
        destinationContextName = p7;
        defaultIndex = p8;
        originPackageIdentifier = p9;
        destinationPackageIdentifier = p10;
        defaultPackageIdentifier = p11;
        originProductIdentifier = p12;
        destinationProductIdentifier = p13;
        defaultProductIdentifier = p14;
        currentPackageIdentifier = p15;
        resultingPackageIdentifier = p16;
        currentProductIdentifier = p17;
        resultingProductIdentifier = p18;
        return;
    }

    public BackendPaywallComponentFields(String p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, int p19, DefaultConstructorMarker p20) {
        if (if-eqz(v1)) goto L_8;
      L_8:
      L_a:
        if (if-eqz(v3)) goto L_10;
      L_10:
      L_12:
        if (if-eqz(v4)) goto L_18;
      L_18:
      L_1a:
        if (if-eqz(v5)) goto L_20;
      L_20:
      L_22:
        if (if-eqz(v6)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v7)) goto L_30;
      L_30:
      L_32:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_40;
      L_40:
      L_42:
        if (if-eqz(v10)) goto L_48;
      L_48:
      L_4a:
        if (if-eqz(v11)) goto L_50;
      L_50:
      L_52:
        if (if-eqz(v12)) goto L_58;
      L_58:
      L_5a:
        if (if-eqz(v13)) goto L_60;
      L_60:
      L_62:
        if (if-eqz(v14)) goto L_68;
      L_68:
      L_6a:
        if (if-eqz(v15)) goto L_70;
      L_70:
      L_72:
        if (if-eqz(v2)) goto L_78;
      L_78:
      L_7a:
        if (if-eqz(32768)) goto L_84;
      L_84:
      L_86:
        if (if-eqz(0x10000)) goto L_8f;
      L_8f:
      L_91:
        if (if-eqz(0x20000)) goto L_9a;
      L_9a:
      L_9c:
        if (if-eqz(p19)) goto L_cb;
      L_a4:
      L_cb:
      L_ce:
        new BackendPaywallComponentFields(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static BackendPaywallComponentFields copy$default(BackendPaywallComponentFields p0, String p1, String p2, String p3, String p4, Integer p5, Integer p6, String p7, String p8, Integer p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, int p20, Object p21) {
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
        if (if-eqz(0x10000)) goto L_a4;
      L_a4:
      L_a6:
        if (if-eqz(0x20000)) goto L_b1;
      L_b1:
      L_b3:
        if (if-eqz(0x40000)) goto L_e6;
      L_c1:
      L_e6:
      L_eb:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return BackendPaywallComponentFields.copy(..);
    }

    public final String component1() {
        return componentType;
    }

    public final String component10() {
        return originPackageIdentifier;
    }

    public final String component11() {
        return destinationPackageIdentifier;
    }

    public final String component12() {
        return defaultPackageIdentifier;
    }

    public final String component13() {
        return originProductIdentifier;
    }

    public final String component14() {
        return destinationProductIdentifier;
    }

    public final String component15() {
        return defaultProductIdentifier;
    }

    public final String component16() {
        return currentPackageIdentifier;
    }

    public final String component17() {
        return resultingPackageIdentifier;
    }

    public final String component18() {
        return currentProductIdentifier;
    }

    public final String component19() {
        return resultingProductIdentifier;
    }

    public final String component2() {
        return componentName;
    }

    public final String component3() {
        return componentValue;
    }

    public final String component4() {
        return componentUrl;
    }

    public final Integer component5() {
        return originIndex;
    }

    public final Integer component6() {
        return destinationIndex;
    }

    public final String component7() {
        return originContextName;
    }

    public final String component8() {
        return destinationContextName;
    }

    public final Integer component9() {
        return defaultIndex;
    }

    public final BackendPaywallComponentFields copy(String p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18) {
        new BackendPaywallComponentFields(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new BackendPaywallComponentFields(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(componentType, componentType);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(componentValue, componentValue);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(componentUrl, componentUrl);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(originIndex, originIndex);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(destinationIndex, destinationIndex);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(originContextName, originContextName);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(destinationContextName, destinationContextName);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(defaultIndex, defaultIndex);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(originPackageIdentifier, originPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(destinationPackageIdentifier, destinationPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        Intrinsics.c(defaultPackageIdentifier, defaultPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_90;
        return 0;
      L_90:
        Intrinsics.c(originProductIdentifier, originProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_9b;
        return 0;
      L_9b:
        Intrinsics.c(destinationProductIdentifier, destinationProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_a6;
        return 0;
      L_a6:
        Intrinsics.c(defaultProductIdentifier, defaultProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_b1;
        return 0;
      L_b1:
        Intrinsics.c(currentPackageIdentifier, currentPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_bc;
        return 0;
      L_bc:
        Intrinsics.c(resultingPackageIdentifier, resultingPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_c7;
        return 0;
      L_c7:
        Intrinsics.c(currentProductIdentifier, currentProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_d2;
        return 0;
      L_d2:
        Intrinsics.c(resultingProductIdentifier, resultingProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_dd;
        return 0;
      L_dd:
        return 1;
    }

    public final String getComponentName() {
        return componentName;
    }

    public final String getComponentType() {
        return componentType;
    }

    public final String getComponentUrl() {
        return componentUrl;
    }

    public final String getComponentValue() {
        return componentValue;
    }

    public final String getCurrentPackageIdentifier() {
        return currentPackageIdentifier;
    }

    public final String getCurrentProductIdentifier() {
        return currentProductIdentifier;
    }

    public final Integer getDefaultIndex() {
        return defaultIndex;
    }

    public final String getDefaultPackageIdentifier() {
        return defaultPackageIdentifier;
    }

    public final String getDefaultProductIdentifier() {
        return defaultProductIdentifier;
    }

    public final String getDestinationContextName() {
        return destinationContextName;
    }

    public final Integer getDestinationIndex() {
        return destinationIndex;
    }

    public final String getDestinationPackageIdentifier() {
        return destinationPackageIdentifier;
    }

    public final String getDestinationProductIdentifier() {
        return destinationProductIdentifier;
    }

    public final String getOriginContextName() {
        return originContextName;
    }

    public final Integer getOriginIndex() {
        return originIndex;
    }

    public final String getOriginPackageIdentifier() {
        return originPackageIdentifier;
    }

    public final String getOriginProductIdentifier() {
        return originProductIdentifier;
    }

    public final String getResultingPackageIdentifier() {
        return resultingPackageIdentifier;
    }

    public final String getResultingProductIdentifier() {
        return resultingProductIdentifier;
    }

    public int hashCode() {
        if (if-nez(componentType)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(componentName)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(componentValue)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(componentUrl)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(originIndex)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(destinationIndex)) goto L_47;
      L_47:
        0.hashCode();
      L_4b:
        if (if-nez(originContextName)) goto L_54;
      L_54:
        0.hashCode();
      L_58:
        if (if-nez(destinationContextName)) goto L_61;
      L_61:
        0.hashCode();
      L_65:
        if (if-nez(defaultIndex)) goto L_6e;
      L_6e:
        0.hashCode();
      L_72:
        if (if-nez(originPackageIdentifier)) goto L_7b;
      L_7b:
        0.hashCode();
      L_7f:
        if (if-nez(destinationPackageIdentifier)) goto L_88;
      L_88:
        0.hashCode();
      L_8c:
        if (if-nez(defaultPackageIdentifier)) goto L_95;
      L_95:
        0.hashCode();
      L_99:
        if (if-nez(originProductIdentifier)) goto L_a2;
      L_a2:
        0.hashCode();
      L_a6:
        if (if-nez(destinationProductIdentifier)) goto L_af;
      L_af:
        0.hashCode();
      L_b3:
        if (if-nez(defaultProductIdentifier)) goto L_bc;
      L_bc:
        0.hashCode();
      L_c0:
        if (if-nez(currentPackageIdentifier)) goto L_c9;
      L_c9:
        0.hashCode();
      L_cd:
        if (if-nez(resultingPackageIdentifier)) goto L_d6;
      L_d6:
        0.hashCode();
      L_da:
        if (if-nez(currentProductIdentifier)) goto L_e3;
      L_e3:
        0.hashCode();
      L_e7:
        if (if-nez(resultingProductIdentifier)) goto L_ef;
      L_ef:
        resultingProductIdentifier.hashCode();
      L_f3:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BackendPaywallComponentFields(componentType=");
        new StringBuilder(..).append(componentType);
        new StringBuilder(..).append(", componentName=");
        new StringBuilder(..).append(componentName);
        new StringBuilder(..).append(", componentValue=");
        new StringBuilder(..).append(componentValue);
        new StringBuilder(..).append(", componentUrl=");
        new StringBuilder(..).append(componentUrl);
        new StringBuilder(..).append(", originIndex=");
        new StringBuilder(..).append(originIndex);
        new StringBuilder(..).append(", destinationIndex=");
        new StringBuilder(..).append(destinationIndex);
        new StringBuilder(..).append(", originContextName=");
        new StringBuilder(..).append(originContextName);
        new StringBuilder(..).append(", destinationContextName=");
        new StringBuilder(..).append(destinationContextName);
        new StringBuilder(..).append(", defaultIndex=");
        new StringBuilder(..).append(defaultIndex);
        new StringBuilder(..).append(", originPackageIdentifier=");
        new StringBuilder(..).append(originPackageIdentifier);
        new StringBuilder(..).append(", destinationPackageIdentifier=");
        new StringBuilder(..).append(destinationPackageIdentifier);
        new StringBuilder(..).append(", defaultPackageIdentifier=");
        new StringBuilder(..).append(defaultPackageIdentifier);
        new StringBuilder(..).append(", originProductIdentifier=");
        new StringBuilder(..).append(originProductIdentifier);
        new StringBuilder(..).append(", destinationProductIdentifier=");
        new StringBuilder(..).append(destinationProductIdentifier);
        new StringBuilder(..).append(", defaultProductIdentifier=");
        new StringBuilder(..).append(defaultProductIdentifier);
        new StringBuilder(..).append(", currentPackageIdentifier=");
        new StringBuilder(..).append(currentPackageIdentifier);
        new StringBuilder(..).append(", resultingPackageIdentifier=");
        new StringBuilder(..).append(resultingPackageIdentifier);
        new StringBuilder(..).append(", currentProductIdentifier=");
        new StringBuilder(..).append(currentProductIdentifier);
        new StringBuilder(..).append(", resultingProductIdentifier=");
        sx2.r(new StringBuilder(..), resultingProductIdentifier, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.CustomPaywallEvent
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public abstract class CustomPaywallEvent {
    private CustomPaywallEvent() {
        new Object();
        return;
    }

    public CustomPaywallEvent(DefaultConstructorMarker p0) {
        new CustomPaywallEvent();
        return;
    }

    public boolean isPriorityEvent() {
        return 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.CustomPaywallImpressionParams
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class CustomPaywallImpressionParams {
    private final String offeringId;
    private final String paywallId;
    private final PresentedOfferingContext presentedOfferingContext;

    public CustomPaywallImpressionParams() {
        new CustomPaywallImpressionParams(0, 1, 0);
        return;
    }

    public CustomPaywallImpressionParams(Offering p0) {
        p0.getClass();
        new CustomPaywallImpressionParams(0, p0, 1, 0);
        return;
    }

    public CustomPaywallImpressionParams(String p0) {
        new CustomPaywallImpressionParams(p0, 0, 0);
        return;
    }

    public CustomPaywallImpressionParams(String p0, int p1, DefaultConstructorMarker p2) {
        if (if-eqz(p1)) goto L_5;
      L_5:
        new CustomPaywallImpressionParams(0);
        return;
    }

    public CustomPaywallImpressionParams(String p0, Offering p1) {
        p1.getClass();
        p1.getIdentifier();
        p1.getPresentedOfferingContext();
        new CustomPaywallImpressionParams(p0, Offering.getIdentifier(..), Offering.getPresentedOfferingContext(..));
        return;
    }

    public CustomPaywallImpressionParams(String p0, Offering p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new CustomPaywallImpressionParams(0, p1);
        return;
    }

    public CustomPaywallImpressionParams(String p0, String p1) {
        new CustomPaywallImpressionParams(p0, p1, 0);
        return;
    }

    public CustomPaywallImpressionParams(String p0, String p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_5;
      L_5:
        new CustomPaywallImpressionParams(0, p1);
        return;
    }

    public CustomPaywallImpressionParams(String p0, String p1, PresentedOfferingContext p2) {
        new Object();
        paywallId = p0;
        offeringId = p1;
        presentedOfferingContext = p2;
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(paywallId, paywallId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final String getPaywallId() {
        return paywallId;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public int hashCode() {
        if (if-nez(paywallId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(offeringId)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(presentedOfferingContext)) goto L_1f;
      L_1f:
        presentedOfferingContext.hashCode();
      L_23:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomPaywallImpressionParams(paywallId=");
        new StringBuilder(..).append(paywallId);
        new StringBuilder(..).append(", offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.ExitOfferType
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class ExitOfferType extends Enum {
    private static final ExitOfferType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final ExitOfferType$Companion Companion;
    public static final ExitOfferType DISMISS;
    private final String value;

    private static final ExitOfferType[] $values() {
        return v0;
    }

    static <clinit>() {
        new ExitOfferType("DISMISS", 0, "dismiss");
        DISMISS = new ExitOfferType(..);
        ExitOfferType.$values();
        $VALUES = ExitOfferType.$values(..);
        new ExitOfferType$Companion(0);
        Companion = new ExitOfferType$Companion(..);
        a.a(LazyThreadSafetyMode.e, ExitOfferType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private ExitOfferType(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return ExitOfferType.$cachedSerializer$delegate;
    }

    public static ExitOfferType valueOf(String p0) {
        Enum.valueOf(ExitOfferType.class, p0);
        return Enum.valueOf(..);
    }

    public static ExitOfferType[] values() {
        ExitOfferType.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallComponentInteractionData
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallComponentInteractionData {
    private static final KSerializer[] $childSerializers;
    public static final PaywallComponentInteractionData$Companion Companion;
    private final String componentName;
    private final PaywallComponentType componentType;
    private final String componentUrl;
    private final String componentValue;
    private final String currentPackageIdentifier;
    private final String currentProductIdentifier;
    private final Integer defaultIndex;
    private final String defaultPackageIdentifier;
    private final String defaultProductIdentifier;
    private final String destinationContextName;
    private final Integer destinationIndex;
    private final String destinationPackageIdentifier;
    private final String destinationProductIdentifier;
    private final String originContextName;
    private final Integer originIndex;
    private final String originPackageIdentifier;
    private final String originProductIdentifier;
    private final String resultingPackageIdentifier;
    private final String resultingProductIdentifier;

    static <clinit>() {
        new PaywallComponentInteractionData$Companion(0);
        Companion = new PaywallComponentInteractionData$Companion(..);
        PaywallComponentType.Companion.serializer();
        $childSerializers = 19;
        return;
    }

    public PaywallComponentInteractionData(int p0, PaywallComponentType p1, String p2, String p3, String p4, Integer p5, Integer p6, String p7, String p8, Integer p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, ih5 p20) {
        if (if-ne(5, v0)) goto L_bc;
        new Object();
        componentType = p1;
        if (if-nez(p1)) goto L_12;
        componentName = 0;
      L_12:
        componentName = p2;
      L_14:
        componentValue = p3;
        if (if-nez(p1)) goto L_1d;
        componentUrl = 0;
      L_1d:
        componentUrl = p4;
      L_1f:
        if (if-nez(p1)) goto L_26;
        originIndex = 0;
      L_26:
        originIndex = p5;
      L_28:
        if (if-nez(p1)) goto L_2f;
        destinationIndex = 0;
      L_2f:
        destinationIndex = p6;
      L_31:
        if (if-nez(p1)) goto L_38;
        originContextName = 0;
      L_38:
        originContextName = p7;
      L_3a:
        if (if-nez(p1)) goto L_41;
        destinationContextName = 0;
      L_41:
        destinationContextName = p8;
      L_43:
        if (if-nez(p1)) goto L_4a;
        defaultIndex = 0;
      L_4a:
        defaultIndex = p9;
      L_4c:
        if (if-nez(p1)) goto L_53;
        originPackageIdentifier = 0;
      L_53:
        originPackageIdentifier = p10;
      L_55:
        if (if-nez(p1)) goto L_5c;
        destinationPackageIdentifier = 0;
      L_5c:
        destinationPackageIdentifier = p11;
      L_5e:
        if (if-nez(p1)) goto L_65;
        defaultPackageIdentifier = 0;
      L_65:
        defaultPackageIdentifier = p12;
      L_69:
        if (if-nez(p12)) goto L_70;
        originProductIdentifier = 0;
      L_70:
        originProductIdentifier = p13;
      L_74:
        if (if-nez(p13)) goto L_7b;
        destinationProductIdentifier = 0;
      L_7b:
        destinationProductIdentifier = p14;
      L_7f:
        if (if-nez(p14)) goto L_86;
        defaultProductIdentifier = 0;
      L_86:
        defaultProductIdentifier = p15;
      L_8a:
        if (if-nez(32768)) goto L_93;
        currentPackageIdentifier = 0;
      L_93:
        currentPackageIdentifier = p16;
      L_97:
        if (if-nez(0x10000)) goto L_9f;
        resultingPackageIdentifier = 0;
      L_9f:
        resultingPackageIdentifier = p17;
      L_a3:
        if (if-nez(0x20000)) goto L_ab;
        currentProductIdentifier = 0;
      L_ab:
        currentProductIdentifier = p18;
      L_af:
        if (if-nez(p0)) goto L_b7;
        resultingProductIdentifier = 0;
        return;
      L_b7:
        resultingProductIdentifier = p19;
        return;
      L_bc:
        PaywallComponentInteractionData$$serializer.getDescriptor();
        de4.H(p19, 5, PaywallComponentInteractionData$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallComponentInteractionData(PaywallComponentType p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18) {
        p0.getClass();
        p2.getClass();
        new Object();
        componentType = p0;
        componentName = p1;
        componentValue = p2;
        componentUrl = p3;
        originIndex = p4;
        destinationIndex = p5;
        originContextName = p6;
        destinationContextName = p7;
        defaultIndex = p8;
        originPackageIdentifier = p9;
        destinationPackageIdentifier = p10;
        defaultPackageIdentifier = p11;
        originProductIdentifier = p12;
        destinationProductIdentifier = p13;
        defaultProductIdentifier = p14;
        currentPackageIdentifier = p15;
        resultingPackageIdentifier = p16;
        currentProductIdentifier = p17;
        resultingProductIdentifier = p18;
        return;
    }

    public PaywallComponentInteractionData(PaywallComponentType p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, int p19, DefaultConstructorMarker p20) {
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
        if (if-eqz(v1)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(v1)) goto L_39;
      L_39:
      L_3b:
        if (if-eqz(v1)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v1)) goto L_49;
      L_49:
      L_4b:
        if (if-eqz(v1)) goto L_51;
      L_51:
      L_53:
        if (if-eqz(v1)) goto L_5a;
      L_5a:
      L_5c:
        if (if-eqz(v1)) goto L_63;
      L_63:
      L_65:
        if (if-eqz(v1)) goto L_6c;
      L_6c:
      L_6e:
        if (if-eqz(32768)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(0x10000)) goto L_81;
      L_81:
      L_83:
        if (if-eqz(0x20000)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(p19)) goto L_9b;
      L_94:
      L_9b:
      L_9e:
        new PaywallComponentInteractionData(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallComponentInteractionData.$childSerializers;
    }

    public static PaywallComponentInteractionData copy$default(PaywallComponentInteractionData p0, PaywallComponentType p1, String p2, String p3, String p4, Integer p5, Integer p6, String p7, String p8, Integer p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, int p20, Object p21) {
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
        if (if-eqz(0x10000)) goto L_a4;
      L_a4:
      L_a6:
        if (if-eqz(0x20000)) goto L_b1;
      L_b1:
      L_b3:
        if (if-eqz(0x40000)) goto L_e6;
      L_c1:
      L_e6:
      L_eb:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return PaywallComponentInteractionData.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallComponentInteractionData p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PaywallComponentInteractionData.$childSerializers, componentType);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(componentName)) goto L_1f;
      L_17:
        p1.A(p2, 1, bw5.a, componentName);
      L_1f:
        p1.U(p2, 2, componentValue);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2c;
      L_2c:
        if (if-eqz(componentUrl)) goto L_38;
      L_30:
        p1.A(p2, 3, bw5.a, componentUrl);
      L_38:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3f;
      L_3f:
        if (if-eqz(originIndex)) goto L_4b;
      L_43:
        p1.A(p2, 4, cq2.a, originIndex);
      L_4b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_52;
      L_52:
        if (if-eqz(destinationIndex)) goto L_5e;
      L_56:
        p1.A(p2, 5, cq2.a, destinationIndex);
      L_5e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_65;
      L_65:
        if (if-eqz(originContextName)) goto L_71;
      L_69:
        p1.A(p2, 6, bw5.a, originContextName);
      L_71:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_78;
      L_78:
        if (if-eqz(destinationContextName)) goto L_84;
      L_7c:
        p1.A(p2, 7, bw5.a, destinationContextName);
      L_84:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_8b;
      L_8b:
        if (if-eqz(defaultIndex)) goto L_98;
      L_8f:
        p1.A(p2, 8, cq2.a, defaultIndex);
      L_98:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_9f;
      L_9f:
        if (if-eqz(originPackageIdentifier)) goto L_ac;
      L_a3:
        p1.A(p2, 9, bw5.a, originPackageIdentifier);
      L_ac:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b3;
      L_b3:
        if (if-eqz(destinationPackageIdentifier)) goto L_c0;
      L_b7:
        p1.A(p2, 10, bw5.a, destinationPackageIdentifier);
      L_c0:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c7;
      L_c7:
        if (if-eqz(defaultPackageIdentifier)) goto L_d4;
      L_cb:
        p1.A(p2, 11, bw5.a, defaultPackageIdentifier);
      L_d4:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_db;
      L_db:
        if (if-eqz(originProductIdentifier)) goto L_e8;
      L_df:
        p1.A(p2, 12, bw5.a, originProductIdentifier);
      L_e8:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ef;
      L_ef:
        if (if-eqz(destinationProductIdentifier)) goto L_fc;
      L_f3:
        p1.A(p2, 13, bw5.a, destinationProductIdentifier);
      L_fc:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_103;
      L_103:
        if (if-eqz(defaultProductIdentifier)) goto L_110;
      L_107:
        p1.A(p2, 14, bw5.a, defaultProductIdentifier);
      L_110:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_117;
      L_117:
        if (if-eqz(currentPackageIdentifier)) goto L_124;
      L_11b:
        p1.A(p2, 15, bw5.a, currentPackageIdentifier);
      L_124:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_12b;
      L_12b:
        if (if-eqz(resultingPackageIdentifier)) goto L_138;
      L_12f:
        p1.A(p2, 16, bw5.a, resultingPackageIdentifier);
      L_138:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13f;
      L_13f:
        if (if-eqz(currentProductIdentifier)) goto L_14c;
      L_143:
        p1.A(p2, 17, bw5.a, currentProductIdentifier);
      L_14c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_153;
      L_153:
        if (if-eqz(resultingProductIdentifier)) goto L_160;
      L_157:
        p1.A(p2, 18, bw5.a, resultingProductIdentifier);
      L_160:
        return;
    }

    public final PaywallComponentType component1() {
        return componentType;
    }

    public final String component10() {
        return originPackageIdentifier;
    }

    public final String component11() {
        return destinationPackageIdentifier;
    }

    public final String component12() {
        return defaultPackageIdentifier;
    }

    public final String component13() {
        return originProductIdentifier;
    }

    public final String component14() {
        return destinationProductIdentifier;
    }

    public final String component15() {
        return defaultProductIdentifier;
    }

    public final String component16() {
        return currentPackageIdentifier;
    }

    public final String component17() {
        return resultingPackageIdentifier;
    }

    public final String component18() {
        return currentProductIdentifier;
    }

    public final String component19() {
        return resultingProductIdentifier;
    }

    public final String component2() {
        return componentName;
    }

    public final String component3() {
        return componentValue;
    }

    public final String component4() {
        return componentUrl;
    }

    public final Integer component5() {
        return originIndex;
    }

    public final Integer component6() {
        return destinationIndex;
    }

    public final String component7() {
        return originContextName;
    }

    public final String component8() {
        return destinationContextName;
    }

    public final Integer component9() {
        return defaultIndex;
    }

    public final PaywallComponentInteractionData copy(PaywallComponentType p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18) {
        p0.getClass();
        p2.getClass();
        new PaywallComponentInteractionData(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new PaywallComponentInteractionData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        if (if-eq(componentType, componentType)) goto L_13;
        return 0;
      L_13:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(componentValue, componentValue);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(componentUrl, componentUrl);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(originIndex, originIndex);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(destinationIndex, destinationIndex);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(originContextName, originContextName);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        Intrinsics.c(destinationContextName, destinationContextName);
        if (if-nez(Intrinsics.c(..))) goto L_60;
        return 0;
      L_60:
        Intrinsics.c(defaultIndex, defaultIndex);
        if (if-nez(Intrinsics.c(..))) goto L_6b;
        return 0;
      L_6b:
        Intrinsics.c(originPackageIdentifier, originPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_76;
        return 0;
      L_76:
        Intrinsics.c(destinationPackageIdentifier, destinationPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_81;
        return 0;
      L_81:
        Intrinsics.c(defaultPackageIdentifier, defaultPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_8c;
        return 0;
      L_8c:
        Intrinsics.c(originProductIdentifier, originProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_97;
        return 0;
      L_97:
        Intrinsics.c(destinationProductIdentifier, destinationProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_a2;
        return 0;
      L_a2:
        Intrinsics.c(defaultProductIdentifier, defaultProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_ad;
        return 0;
      L_ad:
        Intrinsics.c(currentPackageIdentifier, currentPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_b8;
        return 0;
      L_b8:
        Intrinsics.c(resultingPackageIdentifier, resultingPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_c3;
        return 0;
      L_c3:
        Intrinsics.c(currentProductIdentifier, currentProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_ce;
        return 0;
      L_ce:
        Intrinsics.c(resultingProductIdentifier, resultingProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_d9;
        return 0;
      L_d9:
        return 1;
    }

    public final String getComponentName() {
        return componentName;
    }

    public final PaywallComponentType getComponentType() {
        return componentType;
    }

    public final String getComponentUrl() {
        return componentUrl;
    }

    public final String getComponentValue() {
        return componentValue;
    }

    public final String getCurrentPackageIdentifier() {
        return currentPackageIdentifier;
    }

    public final String getCurrentProductIdentifier() {
        return currentProductIdentifier;
    }

    public final Integer getDefaultIndex() {
        return defaultIndex;
    }

    public final String getDefaultPackageIdentifier() {
        return defaultPackageIdentifier;
    }

    public final String getDefaultProductIdentifier() {
        return defaultProductIdentifier;
    }

    public final String getDestinationContextName() {
        return destinationContextName;
    }

    public final Integer getDestinationIndex() {
        return destinationIndex;
    }

    public final String getDestinationPackageIdentifier() {
        return destinationPackageIdentifier;
    }

    public final String getDestinationProductIdentifier() {
        return destinationProductIdentifier;
    }

    public final String getOriginContextName() {
        return originContextName;
    }

    public final Integer getOriginIndex() {
        return originIndex;
    }

    public final String getOriginPackageIdentifier() {
        return originPackageIdentifier;
    }

    public final String getOriginProductIdentifier() {
        return originProductIdentifier;
    }

    public final String getResultingPackageIdentifier() {
        return resultingPackageIdentifier;
    }

    public final String getResultingProductIdentifier() {
        return resultingProductIdentifier;
    }

    public int hashCode() {
        componentType.hashCode();
        if (if-nez(componentName)) goto L_10;
      L_10:
        0.hashCode();
      L_14:
        xp5.f(Object.hashCode(..), componentValue, 31);
        if (if-nez(componentUrl)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(originIndex)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(destinationIndex)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(originContextName)) goto L_46;
      L_46:
        0.hashCode();
      L_4a:
        if (if-nez(destinationContextName)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        if (if-nez(defaultIndex)) goto L_5e;
      L_5e:
        0.hashCode();
      L_62:
        if (if-nez(originPackageIdentifier)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(destinationPackageIdentifier)) goto L_76;
      L_76:
        0.hashCode();
      L_7a:
        if (if-nez(defaultPackageIdentifier)) goto L_82;
      L_82:
        0.hashCode();
      L_86:
        if (if-nez(originProductIdentifier)) goto L_8e;
      L_8e:
        0.hashCode();
      L_92:
        if (if-nez(destinationProductIdentifier)) goto L_9a;
      L_9a:
        0.hashCode();
      L_9e:
        if (if-nez(defaultProductIdentifier)) goto L_a6;
      L_a6:
        0.hashCode();
      L_aa:
        if (if-nez(currentPackageIdentifier)) goto L_b2;
      L_b2:
        0.hashCode();
      L_b6:
        if (if-nez(resultingPackageIdentifier)) goto L_be;
      L_be:
        0.hashCode();
      L_c2:
        if (if-nez(currentProductIdentifier)) goto L_ca;
      L_ca:
        0.hashCode();
      L_ce:
        if (if-nez(resultingProductIdentifier)) goto L_d5;
      L_d5:
        resultingProductIdentifier.hashCode();
      L_d9:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("PaywallComponentInteractionData(componentType=");
        new StringBuilder(..).append(componentType);
        new StringBuilder(..).append(", componentName=");
        new StringBuilder(..).append(componentName);
        new StringBuilder(..).append(", componentValue=");
        new StringBuilder(..).append(componentValue);
        new StringBuilder(..).append(", componentUrl=");
        new StringBuilder(..).append(componentUrl);
        new StringBuilder(..).append(", originIndex=");
        new StringBuilder(..).append(originIndex);
        new StringBuilder(..).append(", destinationIndex=");
        new StringBuilder(..).append(destinationIndex);
        new StringBuilder(..).append(", originContextName=");
        new StringBuilder(..).append(originContextName);
        new StringBuilder(..).append(", destinationContextName=");
        new StringBuilder(..).append(destinationContextName);
        new StringBuilder(..).append(", defaultIndex=");
        new StringBuilder(..).append(defaultIndex);
        new StringBuilder(..).append(", originPackageIdentifier=");
        new StringBuilder(..).append(originPackageIdentifier);
        new StringBuilder(..).append(", destinationPackageIdentifier=");
        new StringBuilder(..).append(destinationPackageIdentifier);
        new StringBuilder(..).append(", defaultPackageIdentifier=");
        new StringBuilder(..).append(defaultPackageIdentifier);
        new StringBuilder(..).append(", originProductIdentifier=");
        new StringBuilder(..).append(originProductIdentifier);
        new StringBuilder(..).append(", destinationProductIdentifier=");
        new StringBuilder(..).append(destinationProductIdentifier);
        new StringBuilder(..).append(", defaultProductIdentifier=");
        new StringBuilder(..).append(defaultProductIdentifier);
        new StringBuilder(..).append(", currentPackageIdentifier=");
        new StringBuilder(..).append(currentPackageIdentifier);
        new StringBuilder(..).append(", resultingPackageIdentifier=");
        new StringBuilder(..).append(resultingPackageIdentifier);
        new StringBuilder(..).append(", currentProductIdentifier=");
        new StringBuilder(..).append(currentProductIdentifier);
        new StringBuilder(..).append(", resultingProductIdentifier=");
        sx2.r(new StringBuilder(..), resultingProductIdentifier, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallComponentType
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallComponentType extends Enum {
    private static final PaywallComponentType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final PaywallComponentType BUTTON;
    public static final PaywallComponentType CAROUSEL;
    public static final PaywallComponentType$Companion Companion;
    public static final PaywallComponentType PACKAGE;
    public static final PaywallComponentType PACKAGE_SELECTION_SHEET;
    public static final PaywallComponentType PURCHASE_BUTTON;
    public static final PaywallComponentType SWITCH;
    public static final PaywallComponentType TAB;
    public static final PaywallComponentType TEXT;

    private static final PaywallComponentType[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallComponentType("TAB", 0);
        TAB = new PaywallComponentType(..);
        new PaywallComponentType("SWITCH", 1);
        SWITCH = new PaywallComponentType(..);
        new PaywallComponentType("CAROUSEL", 2);
        CAROUSEL = new PaywallComponentType(..);
        new PaywallComponentType("BUTTON", 3);
        BUTTON = new PaywallComponentType(..);
        new PaywallComponentType("TEXT", 4);
        TEXT = new PaywallComponentType(..);
        new PaywallComponentType("PACKAGE", 5);
        PACKAGE = new PaywallComponentType(..);
        new PaywallComponentType("PACKAGE_SELECTION_SHEET", 6);
        PACKAGE_SELECTION_SHEET = new PaywallComponentType(..);
        new PaywallComponentType("PURCHASE_BUTTON", 7);
        PURCHASE_BUTTON = new PaywallComponentType(..);
        PaywallComponentType.$values();
        $VALUES = PaywallComponentType.$values(..);
        new PaywallComponentType$Companion(0);
        Companion = new PaywallComponentType$Companion(..);
        a.a(LazyThreadSafetyMode.e, PaywallComponentType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private PaywallComponentType(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return PaywallComponentType.$cachedSerializer$delegate;
    }

    public static PaywallComponentType valueOf(String p0) {
        Enum.valueOf(PaywallComponentType.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallComponentType[] values() {
        PaywallComponentType.$VALUES.clone();
        return Object.clone(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent {
    private static final KSerializer[] $childSerializers;
    public static final PaywallEvent$Companion Companion;
    private final PaywallComponentInteractionData componentInteraction;
    private final PaywallEvent$CreationData creationData;
    private final PaywallEvent$Data data;
    private final PaywallEventType type;

    static <clinit>() {
        new PaywallEvent$Companion(0);
        Companion = new PaywallEvent$Companion(..);
        PaywallEventType.Companion.serializer();
        $childSerializers = 4;
        return;
    }

    public PaywallEvent(int p0, PaywallEvent$CreationData p1, PaywallEvent$Data p2, PaywallEventType p3, PaywallComponentInteractionData p4, ih5 p5) {
        if (if-ne(7, p5)) goto L_19;
        new Object();
        creationData = p1;
        data = p2;
        type = p3;
        if (if-nez(p0)) goto L_16;
        componentInteraction = 0;
        return;
      L_16:
        componentInteraction = p4;
        return;
      L_19:
        PaywallEvent$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 7, PaywallEvent$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallEvent(PaywallEvent$CreationData p0, PaywallEvent$Data p1, PaywallEventType p2, PaywallComponentInteractionData p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new Object();
        creationData = p0;
        data = p1;
        type = p2;
        componentInteraction = p3;
        return;
    }

    public PaywallEvent(PaywallEvent$CreationData p0, PaywallEvent$Data p1, PaywallEventType p2, PaywallComponentInteractionData p3, int p4, DefaultConstructorMarker p5) {
        if (if-eqz(p4)) goto L_5;
      L_5:
        new PaywallEvent(p0, p1, p2, 0);
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return PaywallEvent.$childSerializers;
    }

    public static PaywallEvent copy$default(PaywallEvent p0, PaywallEvent$CreationData p1, PaywallEvent$Data p2, PaywallEventType p3, PaywallComponentInteractionData p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_c;
      L_c:
        if (if-eqz(p6)) goto L_12;
      L_12:
        if (if-eqz(p5)) goto L_18;
      L_18:
        p0.copy(creationData, data, type, componentInteraction);
        return PaywallEvent.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallEvent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PaywallEvent$CreationData$$serializer.INSTANCE, creationData);
        p1.V(p2, 1, PaywallEventDataSerializer.INSTANCE, data);
        p1.V(p2, 2, PaywallEvent.$childSerializers, type);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_23;
      L_23:
        if (if-eqz(componentInteraction)) goto L_2f;
      L_27:
        p1.A(p2, 3, PaywallComponentInteractionData$$serializer.INSTANCE, componentInteraction);
      L_2f:
        return;
    }

    public final PaywallEvent$CreationData component1() {
        return creationData;
    }

    public final PaywallEvent$Data component2() {
        return data;
    }

    public final PaywallEventType component3() {
        return type;
    }

    public final PaywallComponentInteractionData component4() {
        return componentInteraction;
    }

    public final PaywallEvent copy(PaywallEvent$CreationData p0, PaywallEvent$Data p1, PaywallEventType p2, PaywallComponentInteractionData p3) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        new PaywallEvent(p0, p1, p2, p3);
        return new PaywallEvent(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(type, type)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(componentInteraction, componentInteraction);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        return 1;
    }

    public final PaywallComponentInteractionData getComponentInteraction() {
        return componentInteraction;
    }

    public final PaywallEvent$CreationData getCreationData() {
        return creationData;
    }

    public final PaywallEvent$Data getData() {
        return data;
    }

    public final PaywallEventType getType() {
        return type;
    }

    public int hashCode() {
        creationData.hashCode();
        data.hashCode();
        type.hashCode();
        if (if-nez(componentInteraction)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        return Object.hashCode(..);
    }

    public boolean isPriorityEvent() {
        if (if-ne(type, PaywallEventType.IMPRESSION)) goto L_8;
        return 1;
      L_8:
        return 0;
    }

    public final PaywallPostReceiptData toPaywallPostReceiptData$purchases_defaultsRelease() {
        data.getPaywallIdentifier();
        data.getSessionIdentifier();
        UUID.toString();
        UUID.toString(..).getClass();
        data.getPaywallRevision();
        data.getDisplayMode();
        data.getDarkMode();
        data.getLocaleIdentifier();
        data.getPresentedOfferingContext();
        PresentedOfferingContext.getOfferingIdentifier();
        data.getTraceId();
        new PaywallPostReceiptData(PaywallEvent$Data.getPaywallIdentifier(..), UUID.toString(..), PaywallEvent$Data.getPaywallRevision(..), PaywallEvent$Data.getDisplayMode(..), PaywallEvent$Data.getDarkMode(..), PaywallEvent$Data.getLocaleIdentifier(..), PresentedOfferingContext.getOfferingIdentifier(..), PaywallEvent$Data.getTraceId(..));
        return new PaywallPostReceiptData(..);
    }

    public String toString() {
        new StringBuilder("PaywallEvent(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", componentInteraction=");
        new StringBuilder(..).append(componentInteraction);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEventDataSerializer
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEventDataSerializer {
    private static final int DARK_MODE_INDEX = 6;
    private static final int DISPLAY_MODE_INDEX = 4;
    private static final int ERROR_CODE_INDEX = 11;
    private static final int ERROR_MESSAGE_INDEX = 12;
    private static final int EXIT_OFFERING_IDENTIFIER_INDEX = 8;
    private static final int EXIT_OFFER_TYPE_INDEX = 7;
    public static final PaywallEventDataSerializer INSTANCE = null;
    private static final int LOCALE_IDENTIFIER_INDEX = 5;
    private static final int PACKAGE_IDENTIFIER_INDEX = 9;
    private static final int PAYWALL_IDENTIFIER_INDEX = 0;
    private static final int PAYWALL_REVISION_INDEX = 2;
    private static final int PRESENTED_OFFERING_CONTEXT_INDEX = 1;
    private static final int PRODUCT_IDENTIFIER_INDEX = 10;
    private static final int SESSION_IDENTIFIER_INDEX = 3;
    private static final int STEP_ID_INDEX = 15;
    private static final int TRACE_ID_INDEX = 16;
    private static final int WORKFLOW_ID_INDEX = 14;
    private static final SerialDescriptor descriptor;
    private static final KSerializer nullableExitOfferTypeSerializer;
    private static final KSerializer nullableIntSerializer;
    private static final KSerializer nullableStringSerializer;

    static <clinit>() {
        new PaywallEventDataSerializer();
        INSTANCE = new PaywallEventDataSerializer(..);
        np3.H0(yv5.a);
        np3.H(bw5.a);
        nullableStringSerializer = np3.H(..);
        np3.G0(op2.a);
        np3.H(cq2.a);
        nullableIntSerializer = np3.H(..);
        ExitOfferType.Companion.serializer();
        np3.H(ExitOfferType$Companion.serializer(..));
        nullableExitOfferTypeSerializer = np3.H(..);
        vb4.j("PaywallEvent.Data", 0, PaywallEventDataSerializer$descriptor$1.INSTANCE);
        descriptor = vb4.j(..);
        return;
    }

    private PaywallEventDataSerializer() {
        new Object();
        return;
    }

    public static final KSerializer access$getNullableExitOfferTypeSerializer$p() {
        return PaywallEventDataSerializer.nullableExitOfferTypeSerializer;
    }

    public static final KSerializer access$getNullableIntSerializer$p() {
        return PaywallEventDataSerializer.nullableIntSerializer;
    }

    public static final KSerializer access$getNullableStringSerializer$p() {
        return PaywallEventDataSerializer.nullableStringSerializer;
    }

    public PaywallEvent$Data deserialize(Decoder p0) {
        p0.getClass();
        if (if-eqz(v1)) goto L_1f0;
        p0.k();
        vv2.h(qv2.k(..));
        c.containsKey("presentedOfferingContext");
        if (if-eqz(c.containsKey(..))) goto L_32;
        p0.d();
        c.get("presentedOfferingContext");
        c.get(..).getClass();
        qv2.d(..).a(PresentedOfferingContextSerializer.INSTANCE, c.get(..));
      L_32:
        c.containsKey("offeringIdentifier");
        if (if-eqz(c.containsKey(..))) goto L_1e8;
        c.get("offeringIdentifier");
        c.get(..).getClass();
        vv2.i(c.get(..));
        d.a();
        new PresentedOfferingContext(d.a(..));
      L_51:
        c.get("paywallIdentifier");
        if (if-eqz(c.get(..))) goto L_6e;
        p0.d();
        np3.H0(yv5.a);
        qv2.d(..).a(bw5.a, c.get(..));
      L_6e:
      L_6f:
        p0.d();
        np3.G0(op2.a);
        c.get("paywallRevision");
        c.get(..).getClass();
        qv2.d(..).a(cq2.a, c.get(..));
        xu2.a(..).intValue();
        p0.d();
        c.get("sessionIdentifier");
        c.get(..).getClass();
        qv2.d(..).a(UUIDSerializer.INSTANCE, c.get(..));
        p0.d();
        np3.H0(yv5.a);
        c.get("displayMode");
        c.get(..).getClass();
        qv2.d(..).a(bw5.a, c.get(..));
        p0.d();
        c.get("localeIdentifier");
        c.get(..).getClass();
        qv2.d(..).a(bw5.a, c.get(..));
        p0.d();
        y30.a.getClass();
        c.get("darkMode");
        c.get(..).getClass();
        qv2.d(..).a(z30.a, c.get(..));
        xu2.a(..).booleanValue();
        c.get("exitOfferType");
        if (if-eqz(c.get(..))) goto L_115;
        p0.d();
        ExitOfferType.Companion.serializer();
        qv2.d(..).a(ExitOfferType$Companion.serializer(..), c.get(..));
      L_115:
      L_116:
        c.get("exitOfferingIdentifier");
        if (if-eqz(c.get(..))) goto L_12b;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_12b:
      L_12c:
        c.get("packageIdentifier");
        if (if-eqz(c.get(..))) goto L_141;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_141:
      L_142:
        c.get("productIdentifier");
        if (if-eqz(c.get(..))) goto L_158;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_158:
      L_159:
        c.get("errorCode");
        if (if-eqz(c.get(..))) goto L_17a;
        p0.d();
        qv2.d(..).a(cq2.a, c.get(..));
        xu2.a(..).intValue();
        Integer.valueOf(Number.intValue(..));
      L_17a:
      L_17c:
        c.get("errorMessage");
        if (if-eqz(c.get(..))) goto L_193;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_193:
      L_195:
        c.get("workflowId");
        if (if-eqz(c.get(..))) goto L_1ac;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_1ac:
      L_1ae:
        c.get("stepId");
        if (if-eqz(c.get(..))) goto L_1c5;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_1c5:
      L_1c7:
        c.get("traceId");
        if (if-eqz(c.get(..))) goto L_1df;
        p0.d();
        qv2.d(..).a(bw5.a, c.get(..));
      L_1df:
      L_1e1:
        new PaywallEvent$Data(0, new PresentedOfferingContext(..), Number.intValue(..), xu2.a(..), xu2.a(..), xu2.a(..), Boolean.booleanValue(..), 0, 0, 0, 0, 0, 0, 0, 0);
        return new PaywallEvent$Data(..);
      L_1e8:
        new IllegalArgumentException("Missing offering context information");
        throw new IllegalArgumentException(..);
      L_1f0:
        new IllegalArgumentException("PaywallEvent.Data only supports JSON deserialization");
        throw new IllegalArgumentException(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallEventDataSerializer.deserialize(p0);
        return PaywallEventDataSerializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallEventDataSerializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallEvent$Data p1) {
        p0.getClass();
        p1.getClass();
        PaywallEventDataSerializer.getDescriptor();
        p0.a(PaywallEventDataSerializer.getDescriptor(..));
        p1.getPaywallIdentifier();
        if (if-eqz(PaywallEvent$Data.getPaywallIdentifier(..))) goto L_1e;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 0, PaywallEvent$Data.getPaywallIdentifier(..));
      L_1e:
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        p1.getPresentedOfferingContext();
        Encoder.a(..).V(PaywallEventDataSerializer.getDescriptor(..), 1, PresentedOfferingContextSerializer.INSTANCE, PaywallEvent$Data.getPresentedOfferingContext(..));
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        p1.getPaywallRevision();
        Encoder.a(..).N(2, PaywallEvent$Data.getPaywallRevision(..), PaywallEventDataSerializer.getDescriptor(..));
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        p1.getSessionIdentifier();
        Encoder.a(..).V(PaywallEventDataSerializer.getDescriptor(..), 3, UUIDSerializer.INSTANCE, PaywallEvent$Data.getSessionIdentifier(..));
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        p1.getDisplayMode();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 4, PaywallEvent$Data.getDisplayMode(..));
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        p1.getLocaleIdentifier();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 5, PaywallEvent$Data.getLocaleIdentifier(..));
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        p1.getDarkMode();
        Encoder.a(..).T(PaywallEventDataSerializer.getDescriptor(..), 6, PaywallEvent$Data.getDarkMode(..));
        p1.getExitOfferType();
        if (if-eqz(PaywallEvent$Data.getExitOfferType(..))) goto L_82;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        ExitOfferType.Companion.serializer();
        Encoder.a(..).V(PaywallEventDataSerializer.getDescriptor(..), 7, ExitOfferType$Companion.serializer(..), PaywallEvent$Data.getExitOfferType(..));
      L_82:
        p1.getExitOfferingIdentifier();
        if (if-eqz(PaywallEvent$Data.getExitOfferingIdentifier(..))) goto L_91;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 8, PaywallEvent$Data.getExitOfferingIdentifier(..));
      L_91:
        p1.getPackageIdentifier();
        if (if-eqz(PaywallEvent$Data.getPackageIdentifier(..))) goto L_a0;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 9, PaywallEvent$Data.getPackageIdentifier(..));
      L_a0:
        p1.getProductIdentifier();
        if (if-eqz(PaywallEvent$Data.getProductIdentifier(..))) goto L_af;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 10, PaywallEvent$Data.getProductIdentifier(..));
      L_af:
        p1.getErrorCode();
        if (if-eqz(PaywallEvent$Data.getErrorCode(..))) goto L_c2;
        PaywallEvent$Data.getErrorCode(..).intValue();
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).N(11, Number.intValue(..), PaywallEventDataSerializer.getDescriptor(..));
      L_c2:
        p1.getErrorMessage();
        if (if-eqz(PaywallEvent$Data.getErrorMessage(..))) goto L_d1;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 12, PaywallEvent$Data.getErrorMessage(..));
      L_d1:
        p1.getWorkflowId();
        if (if-eqz(PaywallEvent$Data.getWorkflowId(..))) goto L_e0;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 14, PaywallEvent$Data.getWorkflowId(..));
      L_e0:
        p1.getStepId();
        if (if-eqz(PaywallEvent$Data.getStepId(..))) goto L_ef;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 15, PaywallEvent$Data.getStepId(..));
      L_ef:
        p1.getTraceId();
        if (if-eqz(PaywallEvent$Data.getTraceId(..))) goto L_fe;
        PaywallEventDataSerializer.INSTANCE.getDescriptor();
        Encoder.a(..).U(PaywallEventDataSerializer.getDescriptor(..), 16, PaywallEvent$Data.getTraceId(..));
      L_fe:
        Encoder.a(..).b(PaywallEventDataSerializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallEventDataSerializer.serialize(p0, p1);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEventKt
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEventKt {
    public static final BackendPaywallComponentFields toBackendComponentFields(PaywallComponentInteractionData p0) {
        if (if-nez(p0)) goto L_24;
        new BackendPaywallComponentFields(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return new BackendPaywallComponentFields(..);
      L_24:
        PaywallComponentType.Companion.serializer();
        kh5.getDescriptor();
        p0.getComponentType();
        Enum.ordinal();
        kh5.getDescriptor(..).e(Enum.ordinal(..));
        p0.getComponentName();
        p0.getComponentValue();
        p0.getComponentUrl();
        p0.getOriginIndex();
        p0.getDestinationIndex();
        p0.getOriginContextName();
        p0.getDestinationContextName();
        p0.getDefaultIndex();
        p0.getOriginPackageIdentifier();
        p0.getDestinationPackageIdentifier();
        p0.getDefaultPackageIdentifier();
        p0.getOriginProductIdentifier();
        p0.getDestinationProductIdentifier();
        p0.getDefaultProductIdentifier();
        p0.getCurrentPackageIdentifier();
        p0.getResultingPackageIdentifier();
        p0.getCurrentProductIdentifier();
        p0.getResultingProductIdentifier();
        new BackendPaywallComponentFields(SerialDescriptor.e(..), PaywallComponentInteractionData.getComponentName(..), PaywallComponentInteractionData.getComponentValue(..), PaywallComponentInteractionData.getComponentUrl(..), PaywallComponentInteractionData.getOriginIndex(..), PaywallComponentInteractionData.getDestinationIndex(..), PaywallComponentInteractionData.getOriginContextName(..), PaywallComponentInteractionData.getDestinationContextName(..), PaywallComponentInteractionData.getDefaultIndex(..), PaywallComponentInteractionData.getOriginPackageIdentifier(..), PaywallComponentInteractionData.getDestinationPackageIdentifier(..), PaywallComponentInteractionData.getDefaultPackageIdentifier(..), PaywallComponentInteractionData.getOriginProductIdentifier(..), PaywallComponentInteractionData.getDestinationProductIdentifier(..), PaywallComponentInteractionData.getDefaultProductIdentifier(..));
        return new BackendPaywallComponentFields(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEventType
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEventType extends Enum {
    private static final PaywallEventType[] $VALUES;
    private static final y63 $cachedSerializer$delegate;
    public static final PaywallEventType CANCEL;
    public static final PaywallEventType CLOSE;
    public static final PaywallEventType COMPONENT_INTERACTION;
    public static final PaywallEventType$Companion Companion;
    public static final PaywallEventType EXIT_OFFER;
    public static final PaywallEventType IMPRESSION;
    public static final PaywallEventType PURCHASE_ERROR;
    public static final PaywallEventType PURCHASE_INITIATED;
    private final String value;

    private static final PaywallEventType[] $values() {
        return v0;
    }

    static <clinit>() {
        new PaywallEventType("IMPRESSION", 0, "paywall_impression");
        IMPRESSION = new PaywallEventType(..);
        new PaywallEventType("CANCEL", 1, "paywall_cancel");
        CANCEL = new PaywallEventType(..);
        new PaywallEventType("CLOSE", 2, "paywall_close");
        CLOSE = new PaywallEventType(..);
        new PaywallEventType("PURCHASE_INITIATED", 3, "paywall_purchase_initiated");
        PURCHASE_INITIATED = new PaywallEventType(..);
        new PaywallEventType("PURCHASE_ERROR", 4, "paywall_purchase_error");
        PURCHASE_ERROR = new PaywallEventType(..);
        new PaywallEventType("EXIT_OFFER", 5, "paywall_exit_offer");
        EXIT_OFFER = new PaywallEventType(..);
        new PaywallEventType("COMPONENT_INTERACTION", 6, "paywall_component_interacted");
        COMPONENT_INTERACTION = new PaywallEventType(..);
        PaywallEventType.$values();
        $VALUES = PaywallEventType.$values(..);
        new PaywallEventType$Companion(0);
        Companion = new PaywallEventType$Companion(..);
        a.a(LazyThreadSafetyMode.e, PaywallEventType$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private PaywallEventType(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return PaywallEventType.$cachedSerializer$delegate;
    }

    public static PaywallEventType valueOf(String p0) {
        Enum.valueOf(PaywallEventType.class, p0);
        return Enum.valueOf(..);
    }

    public static PaywallEventType[] values() {
        PaywallEventType.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallPostReceiptData {
    public static final PaywallPostReceiptData$Companion Companion;
    private static final wu2 json;
    private final boolean darkMode;
    private final String displayMode;
    private final String localeIdentifier;
    private final String offeringId;
    private final String paywallID;
    private final int revision;
    private final String sessionID;
    private final String traceId;

    static <clinit>() {
        new PaywallPostReceiptData$Companion(0);
        Companion = new PaywallPostReceiptData$Companion(..);
        json = xu2.d;
        return;
    }

    public PaywallPostReceiptData(int p0, String p1, String p2, int p3, String p4, boolean p5, String p6, String p7, String p8, ih5 p9) {
        if (if-ne(127, p9)) goto L_22;
        new Object();
        paywallID = p1;
        sessionID = p2;
        revision = p3;
        displayMode = p4;
        darkMode = p5;
        localeIdentifier = p6;
        offeringId = p7;
        if (if-nez(p0)) goto L_1f;
        traceId = 0;
        return;
      L_1f:
        traceId = p8;
        return;
      L_22:
        PaywallPostReceiptData$$serializer.getDescriptor();
        de4.H(p0, 127, PaywallPostReceiptData$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallPostReceiptData(String p0, String p1, int p2, String p3, boolean p4, String p5, String p6, String p7) {
        g.z(p1, p3, p5, p6);
        new Object();
        paywallID = p0;
        sessionID = p1;
        revision = p2;
        displayMode = p3;
        darkMode = p4;
        localeIdentifier = p5;
        offeringId = p6;
        traceId = p7;
        return;
    }

    public PaywallPostReceiptData(String p0, String p1, int p2, String p3, boolean p4, String p5, String p6, String p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(p8)) goto L_13;
      L_8:
      L_13:
      L_16:
        new PaywallPostReceiptData(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final wu2 access$getJson$cp() {
        return PaywallPostReceiptData.json;
    }

    public static PaywallPostReceiptData copy$default(PaywallPostReceiptData p0, String p1, String p2, int p3, String p4, boolean p5, String p6, String p7, String p8, int p9, Object p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_c;
      L_c:
        if (if-eqz(p10)) goto L_12;
      L_12:
        if (if-eqz(p10)) goto L_18;
      L_18:
        if (if-eqz(p10)) goto L_1e;
      L_1e:
        if (if-eqz(p10)) goto L_24;
      L_24:
        if (if-eqz(p10)) goto L_2a;
      L_2a:
        if (if-eqz(p9)) goto L_30;
      L_30:
        p0.copy(paywallID, sessionID, revision, displayMode, darkMode, localeIdentifier, offeringId, traceId);
        return PaywallPostReceiptData.copy(..);
    }

    public static void getDarkMode$annotations() {
        return;
    }

    public static void getDisplayMode$annotations() {
        return;
    }

    public static void getLocaleIdentifier$annotations() {
        return;
    }

    public static void getOfferingId$annotations() {
        return;
    }

    public static void getPaywallID$annotations() {
        return;
    }

    public static void getRevision$annotations() {
        return;
    }

    public static void getSessionID$annotations() {
        return;
    }

    public static void getTraceId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallPostReceiptData p0, lp0 p1, SerialDescriptor p2) {
        p1.A(p2, 0, bw5.a, paywallID);
        p1.U(p2, 1, sessionID);
        p1.N(2, revision, p2);
        p1.U(p2, 3, displayMode);
        p1.T(p2, 4, darkMode);
        p1.U(p2, 5, localeIdentifier);
        p1.U(p2, 6, offeringId);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_33;
      L_33:
        if (if-eqz(traceId)) goto L_3d;
      L_37:
        p1.A(p2, 7, bw5.a, traceId);
      L_3d:
        return;
    }

    public final String component1() {
        return paywallID;
    }

    public final String component2() {
        return sessionID;
    }

    public final int component3() {
        return revision;
    }

    public final String component4() {
        return displayMode;
    }

    public final boolean component5() {
        return darkMode;
    }

    public final String component6() {
        return localeIdentifier;
    }

    public final String component7() {
        return offeringId;
    }

    public final String component8() {
        return traceId;
    }

    public final PaywallPostReceiptData copy(String p0, String p1, int p2, String p3, boolean p4, String p5, String p6, String p7) {
        p1.getClass();
        p3.getClass();
        p5.getClass();
        p6.getClass();
        new PaywallPostReceiptData(p0, p1, p2, p3, p4, p5, p6, p7);
        return new PaywallPostReceiptData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(paywallID, paywallID);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(sessionID, sessionID);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(revision, revision)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(displayMode, displayMode);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        if (if-eq(darkMode, darkMode)) goto L_3b;
        return 0;
      L_3b:
        Intrinsics.c(localeIdentifier, localeIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_46;
        return 0;
      L_46:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_51;
        return 0;
      L_51:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_5c;
        return 0;
      L_5c:
        return 1;
    }

    public final boolean getDarkMode() {
        return darkMode;
    }

    public final String getDisplayMode() {
        return displayMode;
    }

    public final String getLocaleIdentifier() {
        return localeIdentifier;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final String getPaywallID() {
        return paywallID;
    }

    public final int getRevision() {
        return revision;
    }

    public final String getSessionID() {
        return sessionID;
    }

    public final String getTraceId() {
        return traceId;
    }

    public int hashCode() {
        if (if-nez(paywallID)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        xp5.f(String.hashCode(..), sessionID, 31);
        sx2.a(revision, xp5.f(..), 31);
        xp5.f(sx2.a(..), displayMode, 31);
        xp5.e(xp5.f(..), 31, darkMode);
        xp5.f(xp5.e(..), localeIdentifier, 31);
        xp5.f(xp5.f(..), offeringId, 31);
        if (if-nez(traceId)) goto L_37;
      L_37:
        traceId.hashCode();
      L_3b:
        return xp5.f(..);
    }

    public final Map toMap() {
        PaywallPostReceiptData.json.getClass();
        PaywallPostReceiptData.Companion.serializer();
        PaywallPostReceiptData.json.c(PaywallPostReceiptData$Companion.serializer(..), this);
        JsonElementExtensionsKt.asMap(xu2.c(..));
        if (if-nez(JsonElementExtensionsKt.asMap(..))) goto L_19;
        return 0;
      L_19:
        MapExtensionsKt.filterNotNullValues(0);
        return MapExtensionsKt.filterNotNullValues(..);
    }

    public String toString() {
        new StringBuilder("PaywallPostReceiptData(paywallID=");
        new StringBuilder(..).append(paywallID);
        new StringBuilder(..).append(", sessionID=");
        new StringBuilder(..).append(sessionID);
        new StringBuilder(..).append(", revision=");
        new StringBuilder(..).append(revision);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(", darkMode=");
        new StringBuilder(..).append(darkMode);
        new StringBuilder(..).append(", localeIdentifier=");
        new StringBuilder(..).append(localeIdentifier);
        new StringBuilder(..).append(", offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", traceId=");
        sx2.r(new StringBuilder(..), traceId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallStoredEvent
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallStoredEvent {
    public static final PaywallStoredEvent$Companion Companion;
    private static final wu2 json;
    private final PaywallEvent event;
    private final String userID;

    static <clinit>() {
        new PaywallStoredEvent$Companion(0);
        Companion = new PaywallStoredEvent$Companion(..);
        json = xu2.d;
        return;
    }

    public PaywallStoredEvent(int p0, PaywallEvent p1, String p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        event = p1;
        userID = p2;
        return;
      L_d:
        PaywallStoredEvent$$serializer.getDescriptor();
        de4.H(p0, 3, PaywallStoredEvent$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallStoredEvent(PaywallEvent p0, String p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        event = p0;
        userID = p1;
        return;
    }

    public static final wu2 access$getJson$cp() {
        return PaywallStoredEvent.json;
    }

    public static PaywallStoredEvent copy$default(PaywallStoredEvent p0, PaywallEvent p1, String p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(event, userID);
        return PaywallStoredEvent.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallStoredEvent p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, PaywallEvent$$serializer.INSTANCE, event);
        p1.U(p2, 1, userID);
        return;
    }

    public final PaywallEvent component1() {
        return event;
    }

    public final String component2() {
        return userID;
    }

    public final PaywallStoredEvent copy(PaywallEvent p0, String p1) {
        p0.getClass();
        p1.getClass();
        new PaywallStoredEvent(p0, p1);
        return new PaywallStoredEvent(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(event, event);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(userID, userID);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final PaywallEvent getEvent() {
        return event;
    }

    public final String getUserID() {
        return userID;
    }

    public int hashCode() {
        event.hashCode();
        userID.hashCode();
        return String.hashCode(..);
    }

    public final BackendEvent$Paywalls toBackendEvent() {
        event.getComponentInteraction();
        PaywallEventKt.toBackendComponentFields(PaywallEvent.getComponentInteraction(..));
        event.getCreationData();
        PaywallEvent.getCreationData(..).getId();
        PaywallEvent$CreationData.getId(..).toString();
        UUID.toString(..).getClass();
        event.getType();
        PaywallEvent.getType(..).getValue();
        event.getData();
        PaywallEvent.getData(..).getSessionIdentifier();
        UUID.toString();
        UUID.toString(..).getClass();
        event.getData();
        PaywallEvent.getData(..).getPresentedOfferingContext();
        PresentedOfferingContext.getOfferingIdentifier();
        event.getData();
        PaywallEvent.getData(..).getPaywallIdentifier();
        event.getData();
        PaywallEvent.getData(..).getPaywallRevision();
        event.getCreationData();
        PaywallEvent.getCreationData(..).getDate();
        Date.getTime();
        event.getData();
        PaywallEvent.getData(..).getDisplayMode();
        event.getData();
        PaywallEvent.getData(..).getDarkMode();
        event.getData();
        PaywallEvent.getData(..).getLocaleIdentifier();
        event.getData();
        PaywallEvent.getData(..).getWorkflowId();
        event.getData();
        PaywallEvent.getData(..).getPresentedOfferingContext();
        event.getData();
        PaywallEvent.getData(..).getPaywallIdentifier();
        event.getData();
        PaywallEvent.getData(..).getWorkflowId();
        event.getData();
        PaywallEvent.getData(..).getTraceId();
        BackendEvent$PresentedOfferingContextData$Companion.fromContext(PaywallEvent$Data.getPresentedOfferingContext(..), PaywallEvent$Data.getPaywallIdentifier(..), PaywallEvent$Data.getWorkflowId(..), PaywallEvent$Data.getTraceId(..));
        event.getData();
        PaywallEvent.getData(..).getExitOfferType();
        if (if-eqz(PaywallEvent$Data.getExitOfferType(..))) goto L_db;
        ExitOfferType.getValue();
      L_db:
      L_dc:
        event.getData();
        PaywallEvent.getData(..).getExitOfferingIdentifier();
        event.getData();
        PaywallEvent.getData(..).getPackageIdentifier();
        event.getData();
        PaywallEvent.getData(..).getProductIdentifier();
        event.getData();
        PaywallEvent.getData(..).getErrorCode();
        event.getData();
        PaywallEvent.getData(..).getErrorMessage();
        BackendPaywallComponentFields.getComponentType();
        BackendPaywallComponentFields.getComponentName();
        BackendPaywallComponentFields.getComponentValue();
        BackendPaywallComponentFields.getComponentUrl();
        BackendPaywallComponentFields.getOriginIndex();
        BackendPaywallComponentFields.getDestinationIndex();
        BackendPaywallComponentFields.getOriginContextName();
        BackendPaywallComponentFields.getDestinationContextName();
        BackendPaywallComponentFields.getDefaultIndex();
        BackendPaywallComponentFields.getOriginPackageIdentifier();
        BackendPaywallComponentFields.getDestinationPackageIdentifier();
        BackendPaywallComponentFields.getDefaultPackageIdentifier();
        BackendPaywallComponentFields.getOriginProductIdentifier();
        BackendPaywallComponentFields.getDestinationProductIdentifier();
        BackendPaywallComponentFields.getDefaultProductIdentifier();
        BackendPaywallComponentFields.getCurrentPackageIdentifier();
        BackendPaywallComponentFields.getResultingPackageIdentifier();
        BackendPaywallComponentFields.getCurrentProductIdentifier();
        BackendPaywallComponentFields.getResultingProductIdentifier();
        new BackendEvent$Paywalls(UUID.toString(..), 1, PaywallEventType.getValue(..), userID, UUID.toString(..), PresentedOfferingContext.getOfferingIdentifier(..), PaywallEvent$Data.getPaywallIdentifier(..), PaywallEvent$Data.getPaywallRevision(..), Date.getTime(..), v12, PaywallEvent$Data.getDisplayMode(..), PaywallEvent$Data.getDarkMode(..), PaywallEvent$Data.getLocaleIdentifier(..), PaywallEvent$Data.getWorkflowId(..), BackendEvent$PresentedOfferingContextData$Companion.fromContext(..));
        return new BackendEvent$Paywalls(..);
    }

    public String toString() {
        PaywallStoredEvent.json.getClass();
        PaywallStoredEvent.Companion.serializer();
        PaywallStoredEvent.json.d(PaywallStoredEvent$Companion.serializer(..), this);
        return xu2.d(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.CustomPaywallEvent$Impression
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class CustomPaywallEvent$Impression extends CustomPaywallEvent {
    private final CustomPaywallEvent$Impression$CreationData creationData;
    private final CustomPaywallEvent$Impression$Data data;

    public CustomPaywallEvent$Impression(CustomPaywallEvent$Impression$CreationData p0, CustomPaywallEvent$Impression$Data p1) {
        p0.getClass();
        p1.getClass();
        new CustomPaywallEvent(0);
        creationData = p0;
        data = p1;
        return;
    }

    public CustomPaywallEvent$Impression(CustomPaywallEvent$Impression$CreationData p0, CustomPaywallEvent$Impression$Data p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p2)) goto L_b;
        new CustomPaywallEvent$Impression$CreationData(0, 0, 3, 0);
      L_b:
        new CustomPaywallEvent$Impression(new CustomPaywallEvent$Impression$CreationData(..), p1);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(creationData, creationData);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(data, data);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final CustomPaywallEvent$Impression$CreationData getCreationData() {
        return creationData;
    }

    public final CustomPaywallEvent$Impression$Data getData() {
        return data;
    }

    public int hashCode() {
        creationData.hashCode();
        data.hashCode();
        return CustomPaywallEvent$Impression$Data.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Impression(creationData=");
        new StringBuilder(..).append(creationData);
        new StringBuilder(..).append(", data=");
        new StringBuilder(..).append(data);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.CustomPaywallEvent$Impression$CreationData
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class CustomPaywallEvent$Impression$CreationData {
    private final Date date;
    private final UUID id;

    public CustomPaywallEvent$Impression$CreationData() {
        new CustomPaywallEvent$Impression$CreationData(0, 0, 3, 0);
        return;
    }

    public CustomPaywallEvent$Impression$CreationData(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        date = p1;
        return;
    }

    public CustomPaywallEvent$Impression$CreationData(UUID p0, Date p1, int p2, DefaultConstructorMarker p3) {
        if (if-eqz(p3)) goto L_b;
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
      L_b:
        if (if-eqz(p2)) goto L_14;
        new Date();
      L_14:
        new CustomPaywallEvent$Impression$CreationData(UUID.randomUUID(..), new Date(..));
        return;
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
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getDate() {
        return date;
    }

    public final UUID getId() {
        return id;
    }

    public int hashCode() {
        id.hashCode();
        date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreationData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.CustomPaywallEvent$Impression$Data
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class CustomPaywallEvent$Impression$Data {
    private final String offeringId;
    private final String paywallId;
    private final String placementIdentifier;
    private final Integer targetingRevision;
    private final String targetingRuleId;

    public CustomPaywallEvent$Impression$Data(String p0, String p1, String p2, Integer p3, String p4) {
        new Object();
        paywallId = p0;
        offeringId = p1;
        placementIdentifier = p2;
        targetingRevision = p3;
        targetingRuleId = p4;
        return;
    }

    public CustomPaywallEvent$Impression$Data(String p0, String p1, String p2, Integer p3, String p4, int p5, DefaultConstructorMarker p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p6)) goto L_10;
      L_10:
        if (if-eqz(p5)) goto L_15;
      L_15:
        new CustomPaywallEvent$Impression$Data(p0, 0, 0, 0, 0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(paywallId, paywallId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(offeringId, offeringId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(placementIdentifier, placementIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(targetingRevision, targetingRevision);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(targetingRuleId, targetingRuleId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final String getOfferingId() {
        return offeringId;
    }

    public final String getPaywallId() {
        return paywallId;
    }

    public final String getPlacementIdentifier() {
        return placementIdentifier;
    }

    public final Integer getTargetingRevision() {
        return targetingRevision;
    }

    public final String getTargetingRuleId() {
        return targetingRuleId;
    }

    public int hashCode() {
        if (if-nez(paywallId)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(offeringId)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(placementIdentifier)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(targetingRevision)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(targetingRuleId)) goto L_39;
      L_39:
        targetingRuleId.hashCode();
      L_3d:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Data(paywallId=");
        new StringBuilder(..).append(paywallId);
        new StringBuilder(..).append(", offeringId=");
        new StringBuilder(..).append(offeringId);
        new StringBuilder(..).append(", placementIdentifier=");
        new StringBuilder(..).append(placementIdentifier);
        new StringBuilder(..).append(", targetingRevision=");
        new StringBuilder(..).append(targetingRevision);
        new StringBuilder(..).append(", targetingRuleId=");
        sx2.r(new StringBuilder(..), targetingRuleId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.ExitOfferType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class ExitOfferType$Companion {
    private ExitOfferType$Companion() {
        new Object();
        return;
    }

    public ExitOfferType$Companion(DefaultConstructorMarker p0) {
        new ExitOfferType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        ExitOfferType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        ExitOfferType$Companion.get$cachedSerializer();
        return ExitOfferType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.ExitOfferType$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.events;

final class ExitOfferType$Companion$1 extends Lambda {
    public static final ExitOfferType$Companion$1 INSTANCE;

    static <clinit>() {
        new ExitOfferType$Companion$1();
        INSTANCE = new ExitOfferType$Companion$1(..);
        return;
    }

    public ExitOfferType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        ExitOfferType$Companion$1.invoke();
        return ExitOfferType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        ExitOfferType.values();
        ExitOfferType.values(..).getClass();
        new wm1("com.revenuecat.purchases.paywalls.events.ExitOfferType", ExitOfferType.values(..));
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallComponentInteractionData$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallComponentInteractionData$$serializer {
    public static final PaywallComponentInteractionData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallComponentInteractionData$$serializer();
        INSTANCE = new PaywallComponentInteractionData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.events.PaywallComponentInteractionData", new PaywallComponentInteractionData$$serializer(..), 19);
        PluginGeneratedSerialDescriptor.j("componentType", 0);
        PluginGeneratedSerialDescriptor.j("componentName", 1);
        PluginGeneratedSerialDescriptor.j("componentValue", 0);
        PluginGeneratedSerialDescriptor.j("componentUrl", 1);
        PluginGeneratedSerialDescriptor.j("originIndex", 1);
        PluginGeneratedSerialDescriptor.j("destinationIndex", 1);
        PluginGeneratedSerialDescriptor.j("originContextName", 1);
        PluginGeneratedSerialDescriptor.j("destinationContextName", 1);
        PluginGeneratedSerialDescriptor.j("defaultIndex", 1);
        PluginGeneratedSerialDescriptor.j("originPackageIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("destinationPackageIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("defaultPackageIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("originProductIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("destinationProductIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("defaultProductIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("currentPackageIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("resultingPackageIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("currentProductIdentifier", 1);
        PluginGeneratedSerialDescriptor.j("resultingProductIdentifier", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallComponentInteractionData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallComponentInteractionData.access$get$childSerializers$cp();
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(cq2.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 19;
    }

    public PaywallComponentInteractionData deserialize(Decoder p0) {
        p0.getClass();
        PaywallComponentInteractionData$$serializer.getDescriptor();
        p0.a(PaywallComponentInteractionData$$serializer.getDescriptor(..));
        PaywallComponentInteractionData.access$get$childSerializers$cp();
      L_33:
        if (if-eqz(1)) goto L_1f0;
        Decoder.a(..).u(PaywallComponentInteractionData$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 18, bw5.a, 0);
      L_51:
      L_52:
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 17, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 16, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 15, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 14, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 13, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 12, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 11, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 10, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 9, bw5.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 8, cq2.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 7, bw5.a, cq2.a);
      L_121:
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 6, bw5.a, 8);
      L_13a:
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 5, cq2.a, 0);
      L_153:
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 4, cq2.a, 0);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 3, bw5.a, 0);
        Decoder.a(..).r(PaywallComponentInteractionData$$serializer.getDescriptor(..), 2);
        Decoder.a(..).a0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 1, bw5.a, 0);
        Decoder.a(..).c0(PaywallComponentInteractionData$$serializer.getDescriptor(..), 0, kp0.a0(..), 0);
      L_1d5:
      L_1f0:
        Decoder.a(..).b(PaywallComponentInteractionData$$serializer.getDescriptor(..));
        new PaywallComponentInteractionData(0, kp0.a0(..), kp0.a0(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.c0(..), kp0.a0(..), kp0.a0(..));
        return new PaywallComponentInteractionData(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallComponentInteractionData$$serializer.deserialize(p0);
        return PaywallComponentInteractionData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallComponentInteractionData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallComponentInteractionData p1) {
        p0.getClass();
        p1.getClass();
        PaywallComponentInteractionData$$serializer.getDescriptor();
        p0.a(PaywallComponentInteractionData$$serializer.getDescriptor(..));
        PaywallComponentInteractionData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallComponentInteractionData$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallComponentInteractionData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallComponentInteractionData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallComponentInteractionData$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallComponentInteractionData$Companion {
    private PaywallComponentInteractionData$Companion() {
        new Object();
        return;
    }

    public PaywallComponentInteractionData$Companion(DefaultConstructorMarker p0) {
        new PaywallComponentInteractionData$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallComponentInteractionData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallComponentType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallComponentType$Companion {
    private PaywallComponentType$Companion() {
        new Object();
        return;
    }

    public PaywallComponentType$Companion(DefaultConstructorMarker p0) {
        new PaywallComponentType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        PaywallComponentType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        PaywallComponentType$Companion.get$cachedSerializer();
        return PaywallComponentType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallComponentType$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.events;

final class PaywallComponentType$Companion$1 extends Lambda {
    public static final PaywallComponentType$Companion$1 INSTANCE;

    static <clinit>() {
        new PaywallComponentType$Companion$1();
        INSTANCE = new PaywallComponentType$Companion$1(..);
        return;
    }

    public PaywallComponentType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallComponentType$Companion$1.invoke();
        return PaywallComponentType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        PaywallComponentType.values();
        db7.s("com.revenuecat.purchases.paywalls.events.PaywallComponentType", PaywallComponentType.values(..), v0, v1);
        return db7.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$$serializer {
    public static final PaywallEvent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallEvent$$serializer();
        INSTANCE = new PaywallEvent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.events.PaywallEvent", new PaywallEvent$$serializer(..), 4);
        PluginGeneratedSerialDescriptor.j("creationData", 0);
        PluginGeneratedSerialDescriptor.j("data", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("componentInteraction", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallEvent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        PaywallEvent.access$get$childSerializers$cp();
        np3.H(PaywallComponentInteractionData$$serializer.INSTANCE);
        return 4;
    }

    public PaywallEvent deserialize(Decoder p0) {
        p0.getClass();
        PaywallEvent$$serializer.getDescriptor();
        p0.a(PaywallEvent$$serializer.getDescriptor(..));
        PaywallEvent.access$get$childSerializers$cp();
      L_18:
        if (if-eqz(1)) goto L_63;
        Decoder.a(..).u(PaywallEvent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_61;
        if (if-eqz(kp0.u(..))) goto L_55;
        if (if-eq(kp0.u(..), 1)) goto L_49;
        if (if-eq(kp0.u(..), 2)) goto L_3b;
        if (if-ne(kp0.u(..), 3)) goto L_37;
        Decoder.a(..).a0(PaywallEvent$$serializer.getDescriptor(..), 3, PaywallComponentInteractionData$$serializer.INSTANCE, 0);
      L_37:
        l61.f(kp0.a0(..));
        return 0;
      L_3b:
        Decoder.a(..).c0(PaywallEvent$$serializer.getDescriptor(..), 3, kp0.a0(..), 0);
      L_49:
        Decoder.a(..).c0(PaywallEvent$$serializer.getDescriptor(..), 1, PaywallEventDataSerializer.INSTANCE, 0);
      L_55:
        Decoder.a(..).c0(PaywallEvent$$serializer.getDescriptor(..), 0, PaywallEvent$CreationData$$serializer.INSTANCE, 0);
      L_61:
      L_63:
        Decoder.a(..).b(PaywallEvent$$serializer.getDescriptor(..));
        new PaywallEvent(0, kp0.c0(..), kp0.c0(..), kp0.c0(..), kp0.a0(..), 0);
        return new PaywallEvent(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallEvent$$serializer.deserialize(p0);
        return PaywallEvent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallEvent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallEvent p1) {
        p0.getClass();
        p1.getClass();
        PaywallEvent$$serializer.getDescriptor();
        p0.a(PaywallEvent$$serializer.getDescriptor(..));
        PaywallEvent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallEvent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallEvent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallEvent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$Companion {
    private PaywallEvent$Companion() {
        new Object();
        return;
    }

    public PaywallEvent$Companion(DefaultConstructorMarker p0) {
        new PaywallEvent$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallEvent$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$CreationData
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$CreationData {
    public static final PaywallEvent$CreationData$Companion Companion;
    private final Date date;
    private final UUID id;

    static <clinit>() {
        new PaywallEvent$CreationData$Companion(0);
        Companion = new PaywallEvent$CreationData$Companion(..);
        return;
    }

    public PaywallEvent$CreationData(int p0, UUID p1, Date p2, ih5 p3) {
        if (if-ne(3, p3)) goto L_d;
        new Object();
        id = p1;
        date = p2;
        return;
      L_d:
        PaywallEvent$CreationData$$serializer.getDescriptor();
        de4.H(p0, 3, PaywallEvent$CreationData$$serializer.getDescriptor(..));
        throw 0;
    }

    public PaywallEvent$CreationData(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new Object();
        id = p0;
        date = p1;
        return;
    }

    public static PaywallEvent$CreationData copy$default(PaywallEvent$CreationData p0, UUID p1, Date p2, int p3, Object p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p3)) goto L_c;
      L_c:
        p0.copy(id, date);
        return PaywallEvent$CreationData.copy(..);
    }

    public static void getDate$annotations() {
        return;
    }

    public static void getId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(PaywallEvent$CreationData p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, UUIDSerializer.INSTANCE, id);
        p1.V(p2, 1, DateSerializer.INSTANCE, date);
        return;
    }

    public final UUID component1() {
        return id;
    }

    public final Date component2() {
        return date;
    }

    public final PaywallEvent$CreationData copy(UUID p0, Date p1) {
        p0.getClass();
        p1.getClass();
        new PaywallEvent$CreationData(p0, p1);
        return new PaywallEvent$CreationData(..);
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
        Intrinsics.c(date, date);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        return 1;
    }

    public final Date getDate() {
        return date;
    }

    public final UUID getId() {
        return id;
    }

    public int hashCode() {
        id.hashCode();
        date.hashCode();
        return Date.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CreationData(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", date=");
        new StringBuilder(..).append(date);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$CreationData$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$CreationData$$serializer {
    public static final PaywallEvent$CreationData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallEvent$CreationData$$serializer();
        INSTANCE = new PaywallEvent$CreationData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.events.PaywallEvent.CreationData", new PaywallEvent$CreationData$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("date", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallEvent$CreationData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public PaywallEvent$CreationData deserialize(Decoder p0) {
        p0.getClass();
        PaywallEvent$CreationData$$serializer.getDescriptor();
        p0.a(PaywallEvent$CreationData$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_3b;
        Decoder.a(..).u(PaywallEvent$CreationData$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_39;
        if (if-eqz(kp0.u(..))) goto L_2e;
        if (if-ne(kp0.u(..), 1)) goto L_2a;
        Decoder.a(..).c0(PaywallEvent$CreationData$$serializer.getDescriptor(..), 1, DateSerializer.INSTANCE, 0);
      L_2a:
        l61.f(DateSerializer.INSTANCE);
        return 0;
      L_2e:
        Decoder.a(..).c0(PaywallEvent$CreationData$$serializer.getDescriptor(..), 0, UUIDSerializer.INSTANCE, 0);
      L_39:
      L_3b:
        Decoder.a(..).b(PaywallEvent$CreationData$$serializer.getDescriptor(..));
        new PaywallEvent$CreationData(0, kp0.c0(..), kp0.c0(..), 0);
        return new PaywallEvent$CreationData(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallEvent$CreationData$$serializer.deserialize(p0);
        return PaywallEvent$CreationData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallEvent$CreationData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallEvent$CreationData p1) {
        p0.getClass();
        p1.getClass();
        PaywallEvent$CreationData$$serializer.getDescriptor();
        p0.a(PaywallEvent$CreationData$$serializer.getDescriptor(..));
        PaywallEvent$CreationData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallEvent$CreationData$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallEvent$CreationData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallEvent$CreationData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$CreationData$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$CreationData$Companion {
    private PaywallEvent$CreationData$Companion() {
        new Object();
        return;
    }

    public PaywallEvent$CreationData$Companion(DefaultConstructorMarker p0) {
        new PaywallEvent$CreationData$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallEvent$CreationData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$Data
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$Data {
    public static final PaywallEvent$Data$Companion Companion;
    private final boolean darkMode;
    private final String displayMode;
    private final Integer errorCode;
    private final String errorMessage;
    private final ExitOfferType exitOfferType;
    private final String exitOfferingIdentifier;
    private final String localeIdentifier;
    private final String packageIdentifier;
    private final String paywallIdentifier;
    private final int paywallRevision;
    private final PresentedOfferingContext presentedOfferingContext;
    private final String productIdentifier;
    private final UUID sessionIdentifier;
    private final String stepId;
    private final String traceId;
    private final String workflowId;

    static <clinit>() {
        new PaywallEvent$Data$Companion(0);
        Companion = new PaywallEvent$Data$Companion(..);
        return;
    }

    public PaywallEvent$Data(String p0, PresentedOfferingContext p1, int p2, UUID p3, String p4, String p5, boolean p6, ExitOfferType p7, String p8, String p9, String p10, Integer p11, String p12, String p13, String p14, String p15) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new Object();
        paywallIdentifier = p0;
        presentedOfferingContext = p1;
        paywallRevision = p2;
        sessionIdentifier = p3;
        displayMode = p4;
        localeIdentifier = p5;
        darkMode = p6;
        exitOfferType = p7;
        exitOfferingIdentifier = p8;
        packageIdentifier = p9;
        productIdentifier = p10;
        errorCode = p11;
        errorMessage = p12;
        workflowId = p13;
        stepId = p14;
        traceId = p15;
        return;
    }

    public PaywallEvent$Data(String p0, PresentedOfferingContext p1, int p2, UUID p3, String p4, String p5, boolean p6, ExitOfferType p7, String p8, String p9, String p10, Integer p11, String p12, String p13, String p14, String p15, int p16, DefaultConstructorMarker p17) {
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
        if (if-eqz(v1)) goto L_32;
      L_32:
      L_34:
        if (if-eqz(v1)) goto L_3b;
      L_3b:
      L_3d:
        if (if-eqz(v1)) goto L_44;
      L_44:
      L_46:
        if (if-eqz(p16)) goto L_5f;
      L_4e:
      L_5f:
      L_62:
        new PaywallEvent$Data(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return;
    }

    public static PaywallEvent$Data copy$default(PaywallEvent$Data p0, String p1, PresentedOfferingContext p2, int p3, UUID p4, String p5, String p6, boolean p7, ExitOfferType p8, String p9, String p10, String p11, Integer p12, String p13, String p14, String p15, String p16, int p17, Object p18) {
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
        if (if-eqz(p17)) goto L_b9;
      L_98:
      L_b9:
      L_bc:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
        return PaywallEvent$Data.copy(..);
    }

    public static void getSessionIdentifier$annotations() {
        return;
    }

    public final String component1() {
        return paywallIdentifier;
    }

    public final String component10() {
        return packageIdentifier;
    }

    public final String component11() {
        return productIdentifier;
    }

    public final Integer component12() {
        return errorCode;
    }

    public final String component13() {
        return errorMessage;
    }

    public final String component14() {
        return workflowId;
    }

    public final String component15() {
        return stepId;
    }

    public final String component16() {
        return traceId;
    }

    public final PresentedOfferingContext component2() {
        return presentedOfferingContext;
    }

    public final int component3() {
        return paywallRevision;
    }

    public final UUID component4() {
        return sessionIdentifier;
    }

    public final String component5() {
        return displayMode;
    }

    public final String component6() {
        return localeIdentifier;
    }

    public final boolean component7() {
        return darkMode;
    }

    public final ExitOfferType component8() {
        return exitOfferType;
    }

    public final String component9() {
        return exitOfferingIdentifier;
    }

    public final PaywallEvent$Data copy(String p0, PresentedOfferingContext p1, int p2, UUID p3, String p4, String p5, boolean p6, ExitOfferType p7, String p8, String p9, String p10, Integer p11, String p12, String p13, String p14, String p15) {
        p1.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new PaywallEvent$Data(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return new PaywallEvent$Data(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(paywallIdentifier, paywallIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        if (if-eq(paywallRevision, paywallRevision)) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(sessionIdentifier, sessionIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(displayMode, displayMode);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(localeIdentifier, localeIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        if (if-eq(darkMode, darkMode)) goto L_51;
        return 0;
      L_51:
        if (if-eq(exitOfferType, exitOfferType)) goto L_58;
        return 0;
      L_58:
        Intrinsics.c(exitOfferingIdentifier, exitOfferingIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_63;
        return 0;
      L_63:
        Intrinsics.c(packageIdentifier, packageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_6e;
        return 0;
      L_6e:
        Intrinsics.c(productIdentifier, productIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_79;
        return 0;
      L_79:
        Intrinsics.c(errorCode, errorCode);
        if (if-nez(Intrinsics.c(..))) goto L_84;
        return 0;
      L_84:
        Intrinsics.c(errorMessage, errorMessage);
        if (if-nez(Intrinsics.c(..))) goto L_8f;
        return 0;
      L_8f:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_9a;
        return 0;
      L_9a:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_a5;
        return 0;
      L_a5:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_b0;
        return 0;
      L_b0:
        return 1;
    }

    public final boolean getDarkMode() {
        return darkMode;
    }

    public final String getDisplayMode() {
        return displayMode;
    }

    public final Integer getErrorCode() {
        return errorCode;
    }

    public final String getErrorMessage() {
        return errorMessage;
    }

    public final ExitOfferType getExitOfferType() {
        return exitOfferType;
    }

    public final String getExitOfferingIdentifier() {
        return exitOfferingIdentifier;
    }

    public final String getLocaleIdentifier() {
        return localeIdentifier;
    }

    public final String getPackageIdentifier() {
        return packageIdentifier;
    }

    public final String getPaywallIdentifier() {
        return paywallIdentifier;
    }

    public final int getPaywallRevision() {
        return paywallRevision;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final String getProductIdentifier() {
        return productIdentifier;
    }

    public final UUID getSessionIdentifier() {
        return sessionIdentifier;
    }

    public final String getStepId() {
        return stepId;
    }

    public final String getTraceId() {
        return traceId;
    }

    public final String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        if (if-nez(paywallIdentifier)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        presentedOfferingContext.hashCode();
        sx2.a(paywallRevision, PresentedOfferingContext.hashCode(..), 31);
        db0.b(sessionIdentifier, sx2.a(..), 31);
        xp5.f(db0.b(..), displayMode, 31);
        xp5.f(xp5.f(..), localeIdentifier, 31);
        xp5.e(xp5.f(..), 31, darkMode);
        if (if-nez(exitOfferType)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(exitOfferingIdentifier)) goto L_46;
      L_46:
        0.hashCode();
      L_4a:
        if (if-nez(packageIdentifier)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        if (if-nez(productIdentifier)) goto L_5e;
      L_5e:
        0.hashCode();
      L_62:
        if (if-nez(errorCode)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(errorMessage)) goto L_76;
      L_76:
        0.hashCode();
      L_7a:
        if (if-nez(workflowId)) goto L_82;
      L_82:
        0.hashCode();
      L_86:
        if (if-nez(stepId)) goto L_8e;
      L_8e:
        0.hashCode();
      L_92:
        if (if-nez(traceId)) goto L_99;
      L_99:
        traceId.hashCode();
      L_9d:
        return xp5.e(..);
    }

    public String toString() {
        new StringBuilder("Data(paywallIdentifier=");
        new StringBuilder(..).append(paywallIdentifier);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", paywallRevision=");
        new StringBuilder(..).append(paywallRevision);
        new StringBuilder(..).append(", sessionIdentifier=");
        new StringBuilder(..).append(sessionIdentifier);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(", localeIdentifier=");
        new StringBuilder(..).append(localeIdentifier);
        new StringBuilder(..).append(", darkMode=");
        new StringBuilder(..).append(darkMode);
        new StringBuilder(..).append(", exitOfferType=");
        new StringBuilder(..).append(exitOfferType);
        new StringBuilder(..).append(", exitOfferingIdentifier=");
        new StringBuilder(..).append(exitOfferingIdentifier);
        new StringBuilder(..).append(", packageIdentifier=");
        new StringBuilder(..).append(packageIdentifier);
        new StringBuilder(..).append(", productIdentifier=");
        new StringBuilder(..).append(productIdentifier);
        new StringBuilder(..).append(", errorCode=");
        new StringBuilder(..).append(errorCode);
        new StringBuilder(..).append(", errorMessage=");
        new StringBuilder(..).append(errorMessage);
        new StringBuilder(..).append(", workflowId=");
        new StringBuilder(..).append(workflowId);
        new StringBuilder(..).append(", stepId=");
        new StringBuilder(..).append(stepId);
        new StringBuilder(..).append(", traceId=");
        sx2.r(new StringBuilder(..), traceId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEvent$Data$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEvent$Data$Companion {
    private PaywallEvent$Data$Companion() {
        new Object();
        return;
    }

    public PaywallEvent$Data$Companion(DefaultConstructorMarker p0) {
        new PaywallEvent$Data$Companion();
        return;
    }

    public final KSerializer serializer() {
        return PaywallEventDataSerializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEventDataSerializer$descriptor$1
// ============================================================
package com.revenuecat.purchases.paywalls.events;

final class PaywallEventDataSerializer$descriptor$1 extends Lambda {
    public static final PaywallEventDataSerializer$descriptor$1 INSTANCE;

    static <clinit>() {
        new PaywallEventDataSerializer$descriptor$1();
        INSTANCE = new PaywallEventDataSerializer$descriptor$1(..);
        return;
    }

    public PaywallEventDataSerializer$descriptor$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        PaywallEventDataSerializer$descriptor$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(uh0 p0) {
        p0.getClass();
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("paywallIdentifier", kh5.getDescriptor(..), EmptyList.d);
        PresentedOfferingContextSerializer.getDescriptor();
        p0.a("presentedOfferingContext", PresentedOfferingContextSerializer.getDescriptor(..), EmptyList.d);
        np3.G0(op2.a);
        p0.a("paywallRevision", cq2.b, EmptyList.d);
        UUIDSerializer.INSTANCE.getDescriptor();
        p0.a("sessionIdentifier", UUIDSerializer.getDescriptor(..), EmptyList.d);
        np3.H0(yv5.a);
        p0.a("displayMode", bw5.b, EmptyList.d);
        p0.a("localeIdentifier", bw5.b, EmptyList.d);
        y30.a.getClass();
        p0.a("darkMode", z30.b, EmptyList.d);
        PaywallEventDataSerializer.access$getNullableExitOfferTypeSerializer$p();
        kh5.getDescriptor();
        p0.a("exitOfferType", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("exitOfferingIdentifier", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("packageIdentifier", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("productIdentifier", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableIntSerializer$p();
        kh5.getDescriptor();
        p0.a("errorCode", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("errorMessage", kh5.getDescriptor(..), EmptyList.d);
        p0.a("offeringIdentifier", bw5.b, EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("workflowId", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("stepId", kh5.getDescriptor(..), EmptyList.d);
        PaywallEventDataSerializer.access$getNullableStringSerializer$p();
        kh5.getDescriptor();
        p0.a("traceId", kh5.getDescriptor(..), EmptyList.d);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEventType$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallEventType$Companion {
    private PaywallEventType$Companion() {
        new Object();
        return;
    }

    public PaywallEventType$Companion(DefaultConstructorMarker p0) {
        new PaywallEventType$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        PaywallEventType.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        PaywallEventType$Companion.get$cachedSerializer();
        return PaywallEventType$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallEventType$Companion$1
// ============================================================
package com.revenuecat.purchases.paywalls.events;

final class PaywallEventType$Companion$1 extends Lambda {
    public static final PaywallEventType$Companion$1 INSTANCE;

    static <clinit>() {
        new PaywallEventType$Companion$1();
        INSTANCE = new PaywallEventType$Companion$1(..);
        return;
    }

    public PaywallEventType$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        PaywallEventType$Companion$1.invoke();
        return PaywallEventType$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        PaywallEventType.values();
        PaywallEventType.values(..).getClass();
        new wm1("com.revenuecat.purchases.paywalls.events.PaywallEventType", PaywallEventType.values(..));
        return new wm1(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallPostReceiptData$$serializer {
    public static final PaywallPostReceiptData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallPostReceiptData$$serializer();
        INSTANCE = new PaywallPostReceiptData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData", new PaywallPostReceiptData$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("paywall_id", 0);
        PluginGeneratedSerialDescriptor.j("session_id", 0);
        PluginGeneratedSerialDescriptor.j("revision", 0);
        PluginGeneratedSerialDescriptor.j("display_mode", 0);
        PluginGeneratedSerialDescriptor.j("dark_mode", 0);
        PluginGeneratedSerialDescriptor.j("locale", 0);
        PluginGeneratedSerialDescriptor.j("offering_id", 0);
        PluginGeneratedSerialDescriptor.j("trace_id", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallPostReceiptData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 8;
    }

    public PaywallPostReceiptData deserialize(Decoder p0) {
        p0.getClass();
        PaywallPostReceiptData$$serializer.getDescriptor();
        p0.a(PaywallPostReceiptData$$serializer.getDescriptor(..));
      L_1a:
        if (if-eqz(1)) goto L_72;
        Decoder.a(..).u(PaywallPostReceiptData$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(PaywallPostReceiptData$$serializer.getDescriptor(..), 7, bw5.a, 0);
      L_33:
        Decoder.a(..).r(PaywallPostReceiptData$$serializer.getDescriptor(..), 6);
        Decoder.a(..).r(PaywallPostReceiptData$$serializer.getDescriptor(..), 5);
        Decoder.a(..).W(PaywallPostReceiptData$$serializer.getDescriptor(..), 4);
        Decoder.a(..).r(PaywallPostReceiptData$$serializer.getDescriptor(..), 3);
        Decoder.a(..).n(PaywallPostReceiptData$$serializer.getDescriptor(..), 2);
        Decoder.a(..).r(PaywallPostReceiptData$$serializer.getDescriptor(..), 1);
        Decoder.a(..).a0(PaywallPostReceiptData$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_72:
        Decoder.a(..).b(PaywallPostReceiptData$$serializer.getDescriptor(..));
        new PaywallPostReceiptData(0, kp0.a0(..), kp0.r(..), kp0.n(..), kp0.r(..), kp0.W(..), kp0.r(..), kp0.r(..), kp0.a0(..), 0);
        return new PaywallPostReceiptData(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallPostReceiptData$$serializer.deserialize(p0);
        return PaywallPostReceiptData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallPostReceiptData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallPostReceiptData p1) {
        p0.getClass();
        p1.getClass();
        PaywallPostReceiptData$$serializer.getDescriptor();
        p0.a(PaywallPostReceiptData$$serializer.getDescriptor(..));
        PaywallPostReceiptData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallPostReceiptData$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallPostReceiptData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallPostReceiptData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallPostReceiptData$Companion {
    private PaywallPostReceiptData$Companion() {
        new Object();
        return;
    }

    public PaywallPostReceiptData$Companion(DefaultConstructorMarker p0) {
        new PaywallPostReceiptData$Companion();
        return;
    }

    public final wu2 getJson() {
        PaywallPostReceiptData.access$getJson$cp();
        return PaywallPostReceiptData.access$getJson$cp(..);
    }

    public final KSerializer serializer() {
        return PaywallPostReceiptData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallStoredEvent$$serializer
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallStoredEvent$$serializer {
    public static final PaywallStoredEvent$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new PaywallStoredEvent$$serializer();
        INSTANCE = new PaywallStoredEvent$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.paywalls.events.PaywallStoredEvent", new PaywallStoredEvent$$serializer(..), 2);
        PluginGeneratedSerialDescriptor.j("event", 0);
        PluginGeneratedSerialDescriptor.j("userID", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private PaywallStoredEvent$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 2;
    }

    public PaywallStoredEvent deserialize(Decoder p0) {
        p0.getClass();
        PaywallStoredEvent$$serializer.getDescriptor();
        p0.a(PaywallStoredEvent$$serializer.getDescriptor(..));
      L_12:
        if (if-eqz(1)) goto L_37;
        Decoder.a(..).u(PaywallStoredEvent$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_35;
        if (if-eqz(kp0.u(..))) goto L_2a;
        if (if-ne(kp0.u(..), 1)) goto L_26;
        Decoder.a(..).r(PaywallStoredEvent$$serializer.getDescriptor(..), 1);
      L_26:
        l61.f(kp0.u(..));
        return 0;
      L_2a:
        Decoder.a(..).c0(PaywallStoredEvent$$serializer.getDescriptor(..), 0, PaywallEvent$$serializer.INSTANCE, 0);
      L_35:
      L_37:
        Decoder.a(..).b(PaywallStoredEvent$$serializer.getDescriptor(..));
        new PaywallStoredEvent(0, kp0.c0(..), kp0.r(..), 0);
        return new PaywallStoredEvent(..);
    }

    public Object deserialize(Decoder p0) {
        PaywallStoredEvent$$serializer.deserialize(p0);
        return PaywallStoredEvent$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return PaywallStoredEvent$$serializer.descriptor;
    }

    public void serialize(Encoder p0, PaywallStoredEvent p1) {
        p0.getClass();
        p1.getClass();
        PaywallStoredEvent$$serializer.getDescriptor();
        p0.a(PaywallStoredEvent$$serializer.getDescriptor(..));
        PaywallStoredEvent.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), PaywallStoredEvent$$serializer.getDescriptor(..));
        Encoder.a(..).b(PaywallStoredEvent$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        PaywallStoredEvent$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.paywalls.events.PaywallStoredEvent$Companion
// ============================================================
package com.revenuecat.purchases.paywalls.events;

public final class PaywallStoredEvent$Companion {
    private PaywallStoredEvent$Companion() {
        new Object();
        return;
    }

    public PaywallStoredEvent$Companion(DefaultConstructorMarker p0) {
        new PaywallStoredEvent$Companion();
        return;
    }

    public final PaywallStoredEvent fromString(String p0) {
        p0.getClass();
        PaywallStoredEvent$Companion.getJson();
        Object.getClass();
        PaywallStoredEvent.Companion.serializer();
        xu2.b(p0, PaywallStoredEvent$Companion.serializer(..));
        return xu2.b(..);
    }

    public final wu2 getJson() {
        PaywallStoredEvent.access$getJson$cp();
        return PaywallStoredEvent.access$getJson$cp(..);
    }

    public final KSerializer serializer() {
        return PaywallStoredEvent$$serializer.INSTANCE;
    }

}

