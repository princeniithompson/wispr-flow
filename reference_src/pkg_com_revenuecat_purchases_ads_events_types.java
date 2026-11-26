// Package bundle: com.revenuecat.purchases.ads.events.types (21 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdDisplayedData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdDisplayedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    private AdDisplayedData(String p0, String p1, String p2, String p3, String p4, String p5) {
        g.z(p1, p2, p4, p5);
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        return;
    }

    public AdDisplayedData(String p0, String p1, String p2, String p3, String p4, String p5, DefaultConstructorMarker p6) {
        new AdDisplayedData(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        impressionId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdDisplayedData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        sx2.r(new StringBuilder(..), impressionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdFailedToLoadData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdFailedToLoadData {
    private final String adFormat;
    private final String adUnitId;
    private final Integer mediatorErrorCode;
    private final String mediatorName;
    private final String placement;

    private AdFailedToLoadData(String p0, String p1, String p2, String p3, Integer p4) {
        xp5.w(p0, p1, p3);
        new Object();
        mediatorName = p0;
        adFormat = p1;
        placement = p2;
        adUnitId = p3;
        mediatorErrorCode = p4;
        return;
    }

    public AdFailedToLoadData(String p0, String p1, String p2, String p3, Integer p4, DefaultConstructorMarker p5) {
        new AdFailedToLoadData(p0, p1, p2, p3, p4);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_17;
        return 0;
      L_17:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(mediatorErrorCode, mediatorErrorCode);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final Integer getMediatorErrorCode() {
        return mediatorErrorCode;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_18;
      L_18:
        0.hashCode();
      L_1c:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        if (if-nez(mediatorErrorCode)) goto L_29;
      L_29:
        mediatorErrorCode.hashCode();
      L_2d:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("AdFailedToLoadData(mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", mediatorErrorCode=");
        new StringBuilder(..).append(mediatorErrorCode);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdFormat
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdFormat {
    private static final String APP_OPEN;
    private static final String BANNER;
    public static final AdFormat$Companion Companion;
    private static final String INTERSTITIAL;
    private static final String NATIVE;
    private static final String OTHER;
    private static final String REWARDED;
    private static final String REWARDED_INTERSTITIAL;
    private final String value;

    static <clinit>() {
        new AdFormat$Companion(0);
        Companion = new AdFormat$Companion(..);
        AdFormat.constructor-impl("other");
        OTHER = AdFormat.constructor-impl(..);
        AdFormat.constructor-impl("banner");
        BANNER = AdFormat.constructor-impl(..);
        AdFormat.constructor-impl("interstitial");
        INTERSTITIAL = AdFormat.constructor-impl(..);
        AdFormat.constructor-impl("rewarded");
        REWARDED = AdFormat.constructor-impl(..);
        AdFormat.constructor-impl("rewarded_interstitial");
        REWARDED_INTERSTITIAL = AdFormat.constructor-impl(..);
        AdFormat.constructor-impl("native");
        NATIVE = AdFormat.constructor-impl(..);
        AdFormat.constructor-impl("app_open");
        APP_OPEN = AdFormat.constructor-impl(..);
        return;
    }

    private AdFormat(String p0) {
        new Object();
        value = p0;
        return;
    }

    public static final String access$getAPP_OPEN$cp() {
        return AdFormat.APP_OPEN;
    }

    public static final String access$getBANNER$cp() {
        return AdFormat.BANNER;
    }

    public static final String access$getINTERSTITIAL$cp() {
        return AdFormat.INTERSTITIAL;
    }

    public static final String access$getNATIVE$cp() {
        return AdFormat.NATIVE;
    }

    public static final String access$getOTHER$cp() {
        return AdFormat.OTHER;
    }

    public static final String access$getREWARDED$cp() {
        return AdFormat.REWARDED;
    }

    public static final String access$getREWARDED_INTERSTITIAL$cp() {
        return AdFormat.REWARDED_INTERSTITIAL;
    }

    public static final AdFormat box-impl(String p0) {
        new AdFormat(p0);
        return new AdFormat(..);
    }

    public static String constructor-impl(String p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(String p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, AdFormat.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(String p0, String p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

    public static String toString-impl(String p0) {
        xp5.i(41, "AdFormat(value=", p0);
        return xp5.i(..);
    }

    public boolean equals(Object p0) {
        AdFormat.equals-impl(value, p0);
        return AdFormat.equals-impl(..);
    }

    public int hashCode() {
        AdFormat.hashCode-impl(value);
        return AdFormat.hashCode-impl(..);
    }

    public String toString() {
        AdFormat.toString-impl(value);
        return AdFormat.toString-impl(..);
    }

    public final String unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdLoadedData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdLoadedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    private AdLoadedData(String p0, String p1, String p2, String p3, String p4, String p5) {
        g.z(p1, p2, p4, p5);
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        return;
    }

    public AdLoadedData(String p0, String p1, String p2, String p3, String p4, String p5, DefaultConstructorMarker p6) {
        new AdLoadedData(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        impressionId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdLoadedData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        sx2.r(new StringBuilder(..), impressionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdMediatorName
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdMediatorName {
    private static final String AD_MOB;
    private static final String APP_LOVIN;
    public static final AdMediatorName$Companion Companion;
    private final String value;

    static <clinit>() {
        new AdMediatorName$Companion(0);
        Companion = new AdMediatorName$Companion(..);
        AdMediatorName.constructor-impl("AdMob");
        AD_MOB = AdMediatorName.constructor-impl(..);
        AdMediatorName.constructor-impl("AppLovin");
        APP_LOVIN = AdMediatorName.constructor-impl(..);
        return;
    }

    private AdMediatorName(String p0) {
        new Object();
        value = p0;
        return;
    }

    public static final String access$getAD_MOB$cp() {
        return AdMediatorName.AD_MOB;
    }

    public static final String access$getAPP_LOVIN$cp() {
        return AdMediatorName.APP_LOVIN;
    }

    public static final AdMediatorName box-impl(String p0) {
        new AdMediatorName(p0);
        return new AdMediatorName(..);
    }

    public static String constructor-impl(String p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(String p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, AdMediatorName.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(String p0, String p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

    public static String toString-impl(String p0) {
        xp5.i(41, "AdMediatorName(value=", p0);
        return xp5.i(..);
    }

    public boolean equals(Object p0) {
        AdMediatorName.equals-impl(value, p0);
        return AdMediatorName.equals-impl(..);
    }

    public int hashCode() {
        AdMediatorName.hashCode-impl(value);
        return AdMediatorName.hashCode-impl(..);
    }

    public String toString() {
        AdMediatorName.toString-impl(value);
        return AdMediatorName.toString-impl(..);
    }

    public final String unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdOpenedData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdOpenedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    private AdOpenedData(String p0, String p1, String p2, String p3, String p4, String p5) {
        g.z(p1, p2, p4, p5);
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        return;
    }

    public AdOpenedData(String p0, String p1, String p2, String p3, String p4, String p5, DefaultConstructorMarker p6) {
        new AdOpenedData(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        impressionId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdOpenedData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        sx2.r(new StringBuilder(..), impressionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRevenueData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRevenueData {
    private final String adFormat;
    private final String adUnitId;
    private final String currency;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final String precision;
    private final long revenueMicros;

    private AdRevenueData(String p0, String p1, String p2, String p3, String p4, String p5, long p6, String p7, String p8) {
        g.A(p1, p2, p4, p5, p7);
        p8.getClass();
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        revenueMicros = p6;
        currency = p7;
        precision = p8;
        return;
    }

    public AdRevenueData(String p0, String p1, String p2, String p3, String p4, String p5, long p6, String p7, String p8, DefaultConstructorMarker p9) {
        new AdRevenueData(p0, p1, p2, p3, p4, p5, p6, v8, p7, p8);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eqz(Intrinsics.c(..))) goto L_57;
        return 0;
      L_57:
        Intrinsics.c(currency, currency);
        if (if-nez(Intrinsics.c(..))) goto L_62;
        return 0;
      L_62:
        AdRevenuePrecision.equals-impl0(precision, precision);
        if (if-nez(AdRevenuePrecision.equals-impl0(..))) goto L_6d;
        return 0;
      L_6d:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getCurrency() {
        return currency;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public final String getPrecision-rAcPn4k() {
        return precision;
    }

    public final long getRevenueMicros() {
        return revenueMicros;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        xp5.f(xp5.f(..), impressionId, 31);
        sx2.b(xp5.f(..), 31, revenueMicros, v4);
        xp5.f(sx2.b(..), currency, 31);
        AdRevenuePrecision.hashCode-impl(precision);
        return AdRevenuePrecision.hashCode-impl(..);
    }

    public String toString() {
        new StringBuilder("AdRevenueData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        new StringBuilder(..).append(impressionId);
        new StringBuilder(..).append(", revenueMicros=");
        new StringBuilder(..).append(revenueMicros, v2);
        new StringBuilder(..).append(", currency=");
        new StringBuilder(..).append(currency);
        new StringBuilder(..).append(", precision=");
        AdRevenuePrecision.toString-impl(precision);
        new StringBuilder(..).append(AdRevenuePrecision.toString-impl(..));
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRevenuePrecision
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRevenuePrecision {
    public static final AdRevenuePrecision$Companion Companion;
    private static final String ESTIMATED;
    private static final String EXACT;
    private static final String PUBLISHER_DEFINED;
    private static final String UNKNOWN;
    private final String value;

    static <clinit>() {
        new AdRevenuePrecision$Companion(0);
        Companion = new AdRevenuePrecision$Companion(..);
        AdRevenuePrecision.constructor-impl("exact");
        EXACT = AdRevenuePrecision.constructor-impl(..);
        AdRevenuePrecision.constructor-impl("publisher_defined");
        PUBLISHER_DEFINED = AdRevenuePrecision.constructor-impl(..);
        AdRevenuePrecision.constructor-impl("estimated");
        ESTIMATED = AdRevenuePrecision.constructor-impl(..);
        AdRevenuePrecision.constructor-impl("unknown");
        UNKNOWN = AdRevenuePrecision.constructor-impl(..);
        return;
    }

    private AdRevenuePrecision(String p0) {
        new Object();
        value = p0;
        return;
    }

    public static final String access$getESTIMATED$cp() {
        return AdRevenuePrecision.ESTIMATED;
    }

    public static final String access$getEXACT$cp() {
        return AdRevenuePrecision.EXACT;
    }

    public static final String access$getPUBLISHER_DEFINED$cp() {
        return AdRevenuePrecision.PUBLISHER_DEFINED;
    }

    public static final String access$getUNKNOWN$cp() {
        return AdRevenuePrecision.UNKNOWN;
    }

    public static final AdRevenuePrecision box-impl(String p0) {
        new AdRevenuePrecision(p0);
        return new AdRevenuePrecision(..);
    }

    public static String constructor-impl(String p0) {
        p0.getClass();
        return p0;
    }

    public static boolean equals-impl(String p0, Object p1) {
        if (if-nez(v0)) goto L_6;
        return 0;
      L_6:
        p1.unbox-impl();
        Intrinsics.c(p0, AdRevenuePrecision.unbox-impl(..));
        if (if-nez(Intrinsics.c(..))) goto L_13;
        return 0;
      L_13:
        return 1;
    }

    public static final boolean equals-impl0(String p0, String p1) {
        Intrinsics.c(p0, p1);
        return Intrinsics.c(..);
    }

    public static int hashCode-impl(String p0) {
        p0.hashCode();
        return String.hashCode(..);
    }

    public static String toString-impl(String p0) {
        xp5.i(41, "AdRevenuePrecision(value=", p0);
        return xp5.i(..);
    }

    public boolean equals(Object p0) {
        AdRevenuePrecision.equals-impl(value, p0);
        return AdRevenuePrecision.equals-impl(..);
    }

    public int hashCode() {
        AdRevenuePrecision.hashCode-impl(value);
        return AdRevenuePrecision.hashCode-impl(..);
    }

    public String toString() {
        AdRevenuePrecision.toString-impl(value);
        return AdRevenuePrecision.toString-impl(..);
    }

    public final String unbox-impl() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardEarnedUnverifiedData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardEarnedUnverifiedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final boolean rewardVerificationEnabled;

    private AdRewardEarnedUnverifiedData(String p0, String p1, String p2, String p3, String p4, String p5, boolean p6) {
        g.z(p1, p2, p4, p5);
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        rewardVerificationEnabled = p6;
        return;
    }

    public AdRewardEarnedUnverifiedData(String p0, String p1, String p2, String p3, String p4, String p5, boolean p6, DefaultConstructorMarker p7) {
        new AdRewardEarnedUnverifiedData(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        if (if-eq(rewardVerificationEnabled, rewardVerificationEnabled)) goto L_55;
        return 0;
      L_55:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public final boolean getRewardVerificationEnabled() {
        return rewardVerificationEnabled;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        xp5.f(xp5.f(..), impressionId, 31);
        Boolean.hashCode(rewardVerificationEnabled);
        return Boolean.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdRewardEarnedUnverifiedData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        new StringBuilder(..).append(impressionId);
        new StringBuilder(..).append(", rewardVerificationEnabled=");
        sx2.s(new StringBuilder(..), rewardVerificationEnabled, 41);
        return sx2.s(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailedToVerifyData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardFailedToVerifyData {
    private final String adFormat;
    private final String adUnitId;
    private final AdRewardFailureReason failureReason;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    private AdRewardFailedToVerifyData(String p0, String p1, String p2, String p3, String p4, String p5, AdRewardFailureReason p6) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        failureReason = p6;
        return;
    }

    public AdRewardFailedToVerifyData(String p0, String p1, String p2, String p3, String p4, String p5, AdRewardFailureReason p6, DefaultConstructorMarker p7) {
        new AdRewardFailedToVerifyData(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(failureReason, failureReason);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final AdRewardFailureReason getFailureReason() {
        return failureReason;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        xp5.f(xp5.f(..), impressionId, 31);
        failureReason.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdRewardFailedToVerifyData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        new StringBuilder(..).append(impressionId);
        new StringBuilder(..).append(", failureReason=");
        new StringBuilder(..).append(failureReason);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailureReason
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public abstract class AdRewardFailureReason {
    private final String value;

    public AdRewardFailureReason(String p0) {
        p0.getClass();
        new Object();
        value = p0;
        return;
    }

    public final String getValue$purchases_defaultsRelease() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardGrantedData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardGrantedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final VerifiedReward reward;

    private AdRewardGrantedData(String p0, String p1, String p2, String p3, String p4, String p5, VerifiedReward p6) {
        p1.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        reward = p6;
        return;
    }

    public AdRewardGrantedData(String p0, String p1, String p2, String p3, String p4, String p5, VerifiedReward p6, DefaultConstructorMarker p7) {
        new AdRewardGrantedData(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(reward, reward);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public final VerifiedReward getReward() {
        return reward;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        xp5.f(xp5.f(..), impressionId, 31);
        reward.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdRewardGrantedData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        new StringBuilder(..).append(impressionId);
        new StringBuilder(..).append(", reward=");
        new StringBuilder(..).append(reward);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardVerifiedData
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardVerifiedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    private AdRewardVerifiedData(String p0, String p1, String p2, String p3, String p4, String p5) {
        g.z(p1, p2, p4, p5);
        new Object();
        networkName = p0;
        mediatorName = p1;
        adFormat = p2;
        placement = p3;
        adUnitId = p4;
        impressionId = p5;
        return;
    }

    public AdRewardVerifiedData(String p0, String p1, String p2, String p3, String p4, String p5, DefaultConstructorMarker p6) {
        new AdRewardVerifiedData(p0, p1, p2, p3, p4, p5);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        AdMediatorName.equals-impl0(mediatorName, mediatorName);
        if (if-nez(AdMediatorName.equals-impl0(..))) goto L_22;
        return 0;
      L_22:
        AdFormat.equals-impl0(adFormat, adFormat);
        if (if-nez(AdFormat.equals-impl0(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public int hashCode() {
        if (if-nez(networkName)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        AdMediatorName.hashCode-impl(mediatorName);
        AdFormat.hashCode-impl(adFormat);
        if (if-nez(placement)) goto L_23;
      L_23:
        placement.hashCode();
      L_27:
        xp5.f(AdFormat.hashCode-impl(..), adUnitId, 31);
        impressionId.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("AdRewardVerifiedData(networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        AdMediatorName.toString-impl(mediatorName);
        new StringBuilder(..).append(AdMediatorName.toString-impl(..));
        new StringBuilder(..).append(", adFormat=");
        AdFormat.toString-impl(adFormat);
        new StringBuilder(..).append(AdFormat.toString-impl(..));
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        sx2.r(new StringBuilder(..), impressionId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdFormat$Companion
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdFormat$Companion {
    private AdFormat$Companion() {
        new Object();
        return;
    }

    public AdFormat$Companion(DefaultConstructorMarker p0) {
        new AdFormat$Companion();
        return;
    }

    public final String fromString-XxFlno4(String p0) {
        p0.getClass();
        StringsKt.h0(p0);
        StringsKt.h0(..).toString();
        Object.toString(..).hashCode();
        Object.toString(..).equals("rewarded_interstitial");
        if (if-nez(String.equals(..))) goto L_1c;
      L_1c:
        AdFormat$Companion.getREWARDED_INTERSTITIAL-y0COY5Q();
        return AdFormat$Companion.getREWARDED_INTERSTITIAL-y0COY5Q(..);
        String.equals(..).equals("app_open");
        if (if-nez(String.equals(..))) goto L_2a;
      L_2a:
        AdFormat$Companion.getAPP_OPEN-y0COY5Q();
        return AdFormat$Companion.getAPP_OPEN-y0COY5Q(..);
        String.equals(..).equals("interstitial");
        if (if-nez(String.equals(..))) goto L_38;
      L_38:
        AdFormat$Companion.getINTERSTITIAL-y0COY5Q();
        return AdFormat$Companion.getINTERSTITIAL-y0COY5Q(..);
        String.equals(..).equals("other");
        if (if-nez(String.equals(..))) goto L_46;
      L_46:
        AdFormat$Companion.getOTHER-y0COY5Q();
        return AdFormat$Companion.getOTHER-y0COY5Q(..);
        String.equals(..).equals("rewarded");
        if (if-nez(String.equals(..))) goto L_54;
      L_54:
        AdFormat$Companion.getREWARDED-y0COY5Q();
        return AdFormat$Companion.getREWARDED-y0COY5Q(..);
        String.equals(..).equals("native");
        if (if-nez(String.equals(..))) goto L_62;
      L_62:
        AdFormat$Companion.getNATIVE-y0COY5Q();
        return AdFormat$Companion.getNATIVE-y0COY5Q(..);
        String.equals(..).equals("banner");
        if (if-nez(String.equals(..))) goto L_74;
      L_6f:
        AdFormat.constructor-impl(p0);
        return AdFormat.constructor-impl(..);
      L_74:
        AdFormat.constructor-impl(..).getBANNER-y0COY5Q();
        return AdFormat$Companion.getBANNER-y0COY5Q(..);
    }

    public final String getAPP_OPEN-y0COY5Q() {
        AdFormat.access$getAPP_OPEN$cp();
        return AdFormat.access$getAPP_OPEN$cp(..);
    }

    public final String getBANNER-y0COY5Q() {
        AdFormat.access$getBANNER$cp();
        return AdFormat.access$getBANNER$cp(..);
    }

    public final String getINTERSTITIAL-y0COY5Q() {
        AdFormat.access$getINTERSTITIAL$cp();
        return AdFormat.access$getINTERSTITIAL$cp(..);
    }

    public final String getNATIVE-y0COY5Q() {
        AdFormat.access$getNATIVE$cp();
        return AdFormat.access$getNATIVE$cp(..);
    }

    public final String getOTHER-y0COY5Q() {
        AdFormat.access$getOTHER$cp();
        return AdFormat.access$getOTHER$cp(..);
    }

    public final String getREWARDED-y0COY5Q() {
        AdFormat.access$getREWARDED$cp();
        return AdFormat.access$getREWARDED$cp(..);
    }

    public final String getREWARDED_INTERSTITIAL-y0COY5Q() {
        AdFormat.access$getREWARDED_INTERSTITIAL$cp();
        return AdFormat.access$getREWARDED_INTERSTITIAL$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdMediatorName$Companion
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdMediatorName$Companion {
    private AdMediatorName$Companion() {
        new Object();
        return;
    }

    public AdMediatorName$Companion(DefaultConstructorMarker p0) {
        new AdMediatorName$Companion();
        return;
    }

    public final String fromString-CJOXPJU(String p0) {
        p0.getClass();
        StringsKt.h0(p0);
        StringsKt.h0(..).toString();
        Intrinsics.c(Object.toString(..), "AdMob");
        if (if-eqz(Intrinsics.c(..))) goto L_18;
        AdMediatorName$Companion.getAD_MOB-GyoM_N4();
        return AdMediatorName$Companion.getAD_MOB-GyoM_N4(..);
      L_18:
        Intrinsics.c(Object.toString(..), "AppLovin");
        if (if-eqz(Intrinsics.c(..))) goto L_25;
        AdMediatorName$Companion.getAPP_LOVIN-GyoM_N4();
        return AdMediatorName$Companion.getAPP_LOVIN-GyoM_N4(..);
      L_25:
        AdMediatorName.constructor-impl(p0);
        return AdMediatorName.constructor-impl(..);
    }

    public final String getAD_MOB-GyoM_N4() {
        AdMediatorName.access$getAD_MOB$cp();
        return AdMediatorName.access$getAD_MOB$cp(..);
    }

    public final String getAPP_LOVIN-GyoM_N4() {
        AdMediatorName.access$getAPP_LOVIN$cp();
        return AdMediatorName.access$getAPP_LOVIN$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRevenuePrecision$Companion
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRevenuePrecision$Companion {
    private AdRevenuePrecision$Companion() {
        new Object();
        return;
    }

    public AdRevenuePrecision$Companion(DefaultConstructorMarker p0) {
        new AdRevenuePrecision$Companion();
        return;
    }

    public final String fromString-QAIqrgA(String p0) {
        p0.getClass();
        p0.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).getClass();
        StringsKt.h0(String.toLowerCase(..));
        StringsKt.h0(..).toString();
        Object.toString(..).hashCode();
        Object.toString(..).equals("publisher_defined");
        if (if-nez(String.equals(..))) goto L_25;
      L_25:
        AdRevenuePrecision$Companion.getPUBLISHER_DEFINED-rAcPn4k();
        return AdRevenuePrecision$Companion.getPUBLISHER_DEFINED-rAcPn4k(..);
        String.equals(..).equals("exact");
        if (if-nez(String.equals(..))) goto L_33;
      L_33:
        AdRevenuePrecision$Companion.getEXACT-rAcPn4k();
        return AdRevenuePrecision$Companion.getEXACT-rAcPn4k(..);
        String.equals(..).equals("unknown");
        if (if-nez(String.equals(..))) goto L_41;
      L_41:
        AdRevenuePrecision$Companion.getUNKNOWN-rAcPn4k();
        return AdRevenuePrecision$Companion.getUNKNOWN-rAcPn4k(..);
        String.equals(..).equals("estimated");
        if (if-nez(String.equals(..))) goto L_53;
      L_4e:
        AdRevenuePrecision.constructor-impl(p0);
        return AdRevenuePrecision.constructor-impl(..);
      L_53:
        AdRevenuePrecision$Companion.getESTIMATED-rAcPn4k();
        return AdRevenuePrecision$Companion.getESTIMATED-rAcPn4k(..);
    }

    public final String getESTIMATED-rAcPn4k() {
        AdRevenuePrecision.access$getESTIMATED$cp();
        return AdRevenuePrecision.access$getESTIMATED$cp(..);
    }

    public final String getEXACT-rAcPn4k() {
        AdRevenuePrecision.access$getEXACT$cp();
        return AdRevenuePrecision.access$getEXACT$cp(..);
    }

    public final String getPUBLISHER_DEFINED-rAcPn4k() {
        AdRevenuePrecision.access$getPUBLISHER_DEFINED$cp();
        return AdRevenuePrecision.access$getPUBLISHER_DEFINED$cp(..);
    }

    public final String getUNKNOWN-rAcPn4k() {
        AdRevenuePrecision.access$getUNKNOWN$cp();
        return AdRevenuePrecision.access$getUNKNOWN$cp(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailureReason$BackendError
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardFailureReason$BackendError extends AdRewardFailureReason {
    private final String reason;

    public AdRewardFailureReason$BackendError(String p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
      L_6:
        new AdRewardFailureReason(p0);
        reason = p0;
        return;
    }

    public static AdRewardFailureReason$BackendError copy$default(AdRewardFailureReason$BackendError p0, String p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(reason);
        return AdRewardFailureReason$BackendError.copy(..);
    }

    public final String component1() {
        return reason;
    }

    public final AdRewardFailureReason$BackendError copy(String p0) {
        new AdRewardFailureReason$BackendError(p0);
        return new AdRewardFailureReason$BackendError(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(reason, reason);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final String getReason() {
        return reason;
    }

    public int hashCode() {
        if (if-nez(reason)) goto L_6;
        return 0;
      L_6:
        0.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("BackendError(reason=");
        sx2.r(new StringBuilder(..), reason, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailureReason$Cancelled
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardFailureReason$Cancelled extends AdRewardFailureReason {
    public static final AdRewardFailureReason$Cancelled INSTANCE;

    static <clinit>() {
        new AdRewardFailureReason$Cancelled();
        INSTANCE = new AdRewardFailureReason$Cancelled(..);
        return;
    }

    private AdRewardFailureReason$Cancelled() {
        new AdRewardFailureReason("cancelled");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailureReason$NetworkError
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardFailureReason$NetworkError extends AdRewardFailureReason {
    public static final AdRewardFailureReason$NetworkError INSTANCE;

    static <clinit>() {
        new AdRewardFailureReason$NetworkError();
        INSTANCE = new AdRewardFailureReason$NetworkError(..);
        return;
    }

    private AdRewardFailureReason$NetworkError() {
        new AdRewardFailureReason("network_error");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailureReason$Timeout
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardFailureReason$Timeout extends AdRewardFailureReason {
    public static final AdRewardFailureReason$Timeout INSTANCE;

    static <clinit>() {
        new AdRewardFailureReason$Timeout();
        INSTANCE = new AdRewardFailureReason$Timeout(..);
        return;
    }

    private AdRewardFailureReason$Timeout() {
        new AdRewardFailureReason("timeout");
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.types.AdRewardFailureReason$Unknown
// ============================================================
package com.revenuecat.purchases.ads.events.types;

public final class AdRewardFailureReason$Unknown extends AdRewardFailureReason {
    public static final AdRewardFailureReason$Unknown INSTANCE;

    static <clinit>() {
        new AdRewardFailureReason$Unknown();
        INSTANCE = new AdRewardFailureReason$Unknown(..);
        return;
    }

    private AdRewardFailureReason$Unknown() {
        new AdRewardFailureReason("unknown");
        return;
    }

}

