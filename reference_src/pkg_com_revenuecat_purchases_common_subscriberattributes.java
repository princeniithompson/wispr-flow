// Package bundle: com.revenuecat.purchases.common.subscriberattributes (42 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.DeviceIdentifiersFetcher
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public abstract class DeviceIdentifiersFetcher {
    public abstract void getDeviceIdentifiers(Application p0, Function1 p1) {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.ReservedSubscriberAttribute
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class ReservedSubscriberAttribute extends Enum {
    private static final ReservedSubscriberAttribute[] $VALUES;
    public static final ReservedSubscriberAttribute AD;
    public static final ReservedSubscriberAttribute ADJUST_ID;
    public static final ReservedSubscriberAttribute AD_GROUP;
    public static final ReservedSubscriberAttribute AIRBRIDGE_DEVICE_ID;
    public static final ReservedSubscriberAttribute AIRSHIP_CHANNEL_ID;
    public static final ReservedSubscriberAttribute AMAZON_AD_ID;
    public static final ReservedSubscriberAttribute APPSFLYER_ID;
    public static final ReservedSubscriberAttribute APPSTACK_ID;
    public static final ReservedSubscriberAttribute CAMPAIGN;
    public static final ReservedSubscriberAttribute CLEVER_TAP_ID;
    public static final ReservedSubscriberAttribute CREATIVE;
    public static final ReservedSubscriberAttribute DEVICE_VERSION;
    public static final ReservedSubscriberAttribute DISPLAY_NAME;
    public static final ReservedSubscriberAttribute EMAIL;
    public static final ReservedSubscriberAttribute FB_ANON_ID;
    public static final ReservedSubscriberAttribute FCM_TOKENS;
    public static final ReservedSubscriberAttribute FIREBASE_APP_INSTANCE_ID;
    public static final ReservedSubscriberAttribute GPS_AD_ID;
    public static final ReservedSubscriberAttribute IDFA;
    public static final ReservedSubscriberAttribute IDFV;
    public static final ReservedSubscriberAttribute IP;
    public static final ReservedSubscriberAttribute KEYWORD;
    public static final ReservedSubscriberAttribute KOCHAVA_DEVICE_ID;
    public static final ReservedSubscriberAttribute MEDIA_SOURCE;
    public static final ReservedSubscriberAttribute MIXPANEL_DISTINCT_ID;
    public static final ReservedSubscriberAttribute MPARTICLE_ID;
    public static final ReservedSubscriberAttribute ONESIGNAL_ID;
    public static final ReservedSubscriberAttribute ONESIGNAL_USER_ID;
    public static final ReservedSubscriberAttribute PHONE_NUMBER;
    public static final ReservedSubscriberAttribute POSTHOG_USER_ID;
    public static final ReservedSubscriberAttribute SINGULAR_DEVICE_ID;
    public static final ReservedSubscriberAttribute SOLAR_ENGINE_ACCOUNT_ID;
    public static final ReservedSubscriberAttribute SOLAR_ENGINE_DISTINCT_ID;
    public static final ReservedSubscriberAttribute SOLAR_ENGINE_VISITOR_ID;
    public static final ReservedSubscriberAttribute TENJIN_ANALYTICS_INSTALLATION_ID;
    private final String value;

    private static final ReservedSubscriberAttribute[] $values() {
        return v0;
    }

    static <clinit>() {
        new ReservedSubscriberAttribute("EMAIL", 0, "$email");
        EMAIL = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("DISPLAY_NAME", 1, "$displayName");
        DISPLAY_NAME = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("PHONE_NUMBER", 2, "$phoneNumber");
        PHONE_NUMBER = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("FCM_TOKENS", 3, "$fcmTokens");
        FCM_TOKENS = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("IDFA", 4, "$idfa");
        IDFA = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("IDFV", 5, "$idfv");
        IDFV = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("IP", 6, "$ip");
        IP = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("DEVICE_VERSION", 7, "$deviceVersion");
        DEVICE_VERSION = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("GPS_AD_ID", 8, "$gpsAdId");
        GPS_AD_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("AMAZON_AD_ID", 9, "$amazonAdId");
        AMAZON_AD_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("ADJUST_ID", 10, "$adjustId");
        ADJUST_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("APPSFLYER_ID", 11, "$appsflyerId");
        APPSFLYER_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("APPSTACK_ID", 12, "$appstackId");
        APPSTACK_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("FB_ANON_ID", 13, "$fbAnonId");
        FB_ANON_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("MPARTICLE_ID", 14, "$mparticleId");
        MPARTICLE_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("ONESIGNAL_ID", 15, "$onesignalId");
        ONESIGNAL_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("ONESIGNAL_USER_ID", 16, "$onesignalUserId");
        ONESIGNAL_USER_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("AIRSHIP_CHANNEL_ID", 17, "$airshipChannelId");
        AIRSHIP_CHANNEL_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("CLEVER_TAP_ID", 18, "$clevertapId");
        CLEVER_TAP_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("KOCHAVA_DEVICE_ID", 19, "$kochavaDeviceId");
        KOCHAVA_DEVICE_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("AIRBRIDGE_DEVICE_ID", 20, "$airbridgeDeviceId");
        AIRBRIDGE_DEVICE_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("SOLAR_ENGINE_DISTINCT_ID", 21, "$solarEngineDistinctId");
        SOLAR_ENGINE_DISTINCT_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("SOLAR_ENGINE_ACCOUNT_ID", 22, "$solarEngineAccountId");
        SOLAR_ENGINE_ACCOUNT_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("SOLAR_ENGINE_VISITOR_ID", 23, "$solarEngineVisitorId");
        SOLAR_ENGINE_VISITOR_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("SINGULAR_DEVICE_ID", 24, "$singularDeviceId");
        SINGULAR_DEVICE_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("MIXPANEL_DISTINCT_ID", 25, "$mixpanelDistinctId");
        MIXPANEL_DISTINCT_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("FIREBASE_APP_INSTANCE_ID", 26, "$firebaseAppInstanceId");
        FIREBASE_APP_INSTANCE_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("TENJIN_ANALYTICS_INSTALLATION_ID", 27, "$tenjinId");
        TENJIN_ANALYTICS_INSTALLATION_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("POSTHOG_USER_ID", 28, "$posthogUserId");
        POSTHOG_USER_ID = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("MEDIA_SOURCE", 29, "$mediaSource");
        MEDIA_SOURCE = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("CAMPAIGN", 30, "$campaign");
        CAMPAIGN = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("AD_GROUP", 31, "$adGroup");
        AD_GROUP = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("AD", 32, "$ad");
        AD = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("KEYWORD", 33, "$keyword");
        KEYWORD = new ReservedSubscriberAttribute(..);
        new ReservedSubscriberAttribute("CREATIVE", 34, "$creative");
        CREATIVE = new ReservedSubscriberAttribute(..);
        ReservedSubscriberAttribute.$values();
        $VALUES = ReservedSubscriberAttribute.$values(..);
        return;
    }

    private ReservedSubscriberAttribute(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static ReservedSubscriberAttribute valueOf(String p0) {
        Enum.valueOf(ReservedSubscriberAttribute.class, p0);
        return Enum.valueOf(..);
    }

    public static ReservedSubscriberAttribute[] values() {
        ReservedSubscriberAttribute.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SpecialSubscriberAttributesKt
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SpecialSubscriberAttributesKt {
    public static final SubscriberAttributeKey getSubscriberAttributeKey(String p0) {
        p0.getClass();
        ReservedSubscriberAttribute.EMAIL.getValue();
        Intrinsics.c(p0, ReservedSubscriberAttribute.getValue(..));
        if (if-eqz(Intrinsics.c(..))) goto L_12;
        return SubscriberAttributeKey$Email.INSTANCE;
      L_12:
        ReservedSubscriberAttribute.getValue();
        Intrinsics.c(SubscriberAttributeKey$Email.INSTANCE, ReservedSubscriberAttribute.getValue(..));
        if (if-eqz(Intrinsics.c(..))) goto L_21;
        return SubscriberAttributeKey$DisplayName.INSTANCE;
      L_21:
        ReservedSubscriberAttribute.getValue();
        Intrinsics.c(SubscriberAttributeKey$DisplayName.INSTANCE, ReservedSubscriberAttribute.getValue(..));
        if (if-eqz(Intrinsics.c(..))) goto L_30;
        return SubscriberAttributeKey$PhoneNumber.INSTANCE;
      L_30:
        ReservedSubscriberAttribute.getValue();
        Intrinsics.c(SubscriberAttributeKey$PhoneNumber.INSTANCE, ReservedSubscriberAttribute.getValue(..));
        if (if-eqz(Intrinsics.c(..))) goto L_3f;
        return SubscriberAttributeKey$FCMTokens.INSTANCE;
      L_3f:
        new SubscriberAttributeKey$Custom(SubscriberAttributeKey$FCMTokens.INSTANCE);
        return new SubscriberAttributeKey$Custom(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public abstract class SubscriberAttributeKey {
    private final String backendKey;

    private SubscriberAttributeKey(String p0) {
        new Object();
        backendKey = p0;
        return;
    }

    public SubscriberAttributeKey(String p0, DefaultConstructorMarker p1) {
        new SubscriberAttributeKey(p0);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        Object.getClass();
        if (if-eqz(p0)) goto L_f;
        p0.getClass();
      L_f:
      L_10:
        Object.getClass(..).equals(0);
        if (if-nez(Object.equals(..))) goto L_18;
        return 0;
      L_18:
        p0.getClass();
        Intrinsics.c(backendKey, backendKey);
        if (if-nez(Intrinsics.c(..))) goto L_28;
        return 0;
      L_28:
        return 1;
    }

    public final String getBackendKey() {
        return backendKey;
    }

    public int hashCode() {
        backendKey.hashCode();
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("SubscriberAttributeKey('");
        db0.o(new StringBuilder(..), backendKey, "')");
        return db0.o(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public abstract class SubscriberAttributeKey$AttributionIds extends SubscriberAttributeKey {
    private SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute p0) {
        p0.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

    public SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute p0, DefaultConstructorMarker p1) {
        new SubscriberAttributeKey$AttributionIds(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Adjust
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Adjust extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Adjust INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Adjust();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Adjust(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Adjust() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.ADJUST_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Airbridge
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Airbridge extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Airbridge INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Airbridge();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Airbridge(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Airbridge() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.AIRBRIDGE_DEVICE_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$AppsFlyer
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$AppsFlyer extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$AppsFlyer INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$AppsFlyer();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$AppsFlyer(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$AppsFlyer() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.APPSFLYER_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Appstack
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Appstack extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Appstack INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Appstack();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Appstack(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Appstack() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.APPSTACK_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$CleverTap
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$CleverTap extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$CleverTap INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$CleverTap();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$CleverTap(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$CleverTap() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.CLEVER_TAP_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Facebook
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Facebook extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Facebook INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Facebook();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Facebook(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Facebook() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.FB_ANON_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Kochava
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Kochava extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Kochava INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Kochava();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Kochava(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Kochava() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.KOCHAVA_DEVICE_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Mparticle
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Mparticle extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Mparticle INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Mparticle();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Mparticle(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Mparticle() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.MPARTICLE_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$Singular
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$Singular extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$Singular INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$Singular();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$Singular(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$Singular() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.SINGULAR_DEVICE_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$SolarEngineAccountId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$SolarEngineAccountId extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$SolarEngineAccountId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$SolarEngineAccountId();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$SolarEngineAccountId(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$SolarEngineAccountId() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.SOLAR_ENGINE_ACCOUNT_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$SolarEngineDistinctId() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.SOLAR_ENGINE_DISTINCT_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId extends SubscriberAttributeKey$AttributionIds {
    public static final SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId();
        INSTANCE = new SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId(..);
        return;
    }

    private SubscriberAttributeKey$AttributionIds$SolarEngineVisitorId() {
        new SubscriberAttributeKey$AttributionIds(ReservedSubscriberAttribute.SOLAR_ENGINE_VISITOR_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public abstract class SubscriberAttributeKey$CampaignParameters extends SubscriberAttributeKey {
    private SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute p0) {
        p0.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

    public SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute p0, DefaultConstructorMarker p1) {
        new SubscriberAttributeKey$CampaignParameters(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters$Ad
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$CampaignParameters$Ad extends SubscriberAttributeKey$CampaignParameters {
    public static final SubscriberAttributeKey$CampaignParameters$Ad INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$CampaignParameters$Ad();
        INSTANCE = new SubscriberAttributeKey$CampaignParameters$Ad(..);
        return;
    }

    private SubscriberAttributeKey$CampaignParameters$Ad() {
        new SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute.AD, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters$AdGroup
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$CampaignParameters$AdGroup extends SubscriberAttributeKey$CampaignParameters {
    public static final SubscriberAttributeKey$CampaignParameters$AdGroup INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$CampaignParameters$AdGroup();
        INSTANCE = new SubscriberAttributeKey$CampaignParameters$AdGroup(..);
        return;
    }

    private SubscriberAttributeKey$CampaignParameters$AdGroup() {
        new SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute.AD_GROUP, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters$Campaign
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$CampaignParameters$Campaign extends SubscriberAttributeKey$CampaignParameters {
    public static final SubscriberAttributeKey$CampaignParameters$Campaign INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$CampaignParameters$Campaign();
        INSTANCE = new SubscriberAttributeKey$CampaignParameters$Campaign(..);
        return;
    }

    private SubscriberAttributeKey$CampaignParameters$Campaign() {
        new SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute.CAMPAIGN, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters$Creative
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$CampaignParameters$Creative extends SubscriberAttributeKey$CampaignParameters {
    public static final SubscriberAttributeKey$CampaignParameters$Creative INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$CampaignParameters$Creative();
        INSTANCE = new SubscriberAttributeKey$CampaignParameters$Creative(..);
        return;
    }

    private SubscriberAttributeKey$CampaignParameters$Creative() {
        new SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute.CREATIVE, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters$Keyword
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$CampaignParameters$Keyword extends SubscriberAttributeKey$CampaignParameters {
    public static final SubscriberAttributeKey$CampaignParameters$Keyword INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$CampaignParameters$Keyword();
        INSTANCE = new SubscriberAttributeKey$CampaignParameters$Keyword(..);
        return;
    }

    private SubscriberAttributeKey$CampaignParameters$Keyword() {
        new SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute.KEYWORD, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$CampaignParameters$MediaSource
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$CampaignParameters$MediaSource extends SubscriberAttributeKey$CampaignParameters {
    public static final SubscriberAttributeKey$CampaignParameters$MediaSource INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$CampaignParameters$MediaSource();
        INSTANCE = new SubscriberAttributeKey$CampaignParameters$MediaSource(..);
        return;
    }

    private SubscriberAttributeKey$CampaignParameters$MediaSource() {
        new SubscriberAttributeKey$CampaignParameters(ReservedSubscriberAttribute.MEDIA_SOURCE, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$Custom
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$Custom extends SubscriberAttributeKey {
    public SubscriberAttributeKey$Custom(String p0) {
        p0.getClass();
        new SubscriberAttributeKey(p0, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$DeviceIdentifiers
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public abstract class SubscriberAttributeKey$DeviceIdentifiers {
    private SubscriberAttributeKey$DeviceIdentifiers() {
        new Object();
        return;
    }

    public SubscriberAttributeKey$DeviceIdentifiers(DefaultConstructorMarker p0) {
        new SubscriberAttributeKey$DeviceIdentifiers();
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID();
        INSTANCE = new SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID(..);
        return;
    }

    private SubscriberAttributeKey$DeviceIdentifiers$AmazonAdID() {
        ReservedSubscriberAttribute.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion();
        INSTANCE = new SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion(..);
        return;
    }

    private SubscriberAttributeKey$DeviceIdentifiers$DeviceVersion() {
        ReservedSubscriberAttribute.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$DeviceIdentifiers$GPSAdID
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$DeviceIdentifiers$GPSAdID extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$DeviceIdentifiers$GPSAdID INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$DeviceIdentifiers$GPSAdID();
        INSTANCE = new SubscriberAttributeKey$DeviceIdentifiers$GPSAdID(..);
        return;
    }

    private SubscriberAttributeKey$DeviceIdentifiers$GPSAdID() {
        ReservedSubscriberAttribute.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$DeviceIdentifiers$IP
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$DeviceIdentifiers$IP extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$DeviceIdentifiers$IP INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$DeviceIdentifiers$IP();
        INSTANCE = new SubscriberAttributeKey$DeviceIdentifiers$IP(..);
        return;
    }

    private SubscriberAttributeKey$DeviceIdentifiers$IP() {
        ReservedSubscriberAttribute.IP.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$DisplayName
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$DisplayName extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$DisplayName INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$DisplayName();
        INSTANCE = new SubscriberAttributeKey$DisplayName(..);
        return;
    }

    private SubscriberAttributeKey$DisplayName() {
        ReservedSubscriberAttribute.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$Email
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$Email extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$Email INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$Email();
        INSTANCE = new SubscriberAttributeKey$Email(..);
        return;
    }

    private SubscriberAttributeKey$Email() {
        ReservedSubscriberAttribute.EMAIL.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$FCMTokens
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$FCMTokens extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$FCMTokens INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$FCMTokens();
        INSTANCE = new SubscriberAttributeKey$FCMTokens(..);
        return;
    }

    private SubscriberAttributeKey$FCMTokens() {
        ReservedSubscriberAttribute.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public abstract class SubscriberAttributeKey$IntegrationIds extends SubscriberAttributeKey {
    private SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute p0) {
        p0.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

    public SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute p0, DefaultConstructorMarker p1) {
        new SubscriberAttributeKey$IntegrationIds(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$Airship
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$Airship extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$Airship INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$Airship();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$Airship(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$Airship() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.AIRSHIP_CHANNEL_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$FirebaseAppInstanceId() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.FIREBASE_APP_INSTANCE_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$MixpanelDistinctId() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.MIXPANEL_DISTINCT_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$OneSignal
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$OneSignal extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$OneSignal INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$OneSignal();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$OneSignal(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$OneSignal() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.ONESIGNAL_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$OneSignalUserId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$OneSignalUserId extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$OneSignalUserId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$OneSignalUserId();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$OneSignalUserId(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$OneSignalUserId() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.ONESIGNAL_USER_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$PostHogUserId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$PostHogUserId extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$PostHogUserId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$PostHogUserId();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$PostHogUserId(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$PostHogUserId() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.POSTHOG_USER_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId extends SubscriberAttributeKey$IntegrationIds {
    public static final SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId();
        INSTANCE = new SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId(..);
        return;
    }

    private SubscriberAttributeKey$IntegrationIds$TenjinAnalyticsInstallationId() {
        new SubscriberAttributeKey$IntegrationIds(ReservedSubscriberAttribute.TENJIN_ANALYTICS_INSTALLATION_ID, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.subscriberattributes.SubscriberAttributeKey$PhoneNumber
// ============================================================
package com.revenuecat.purchases.common.subscriberattributes;

public final class SubscriberAttributeKey$PhoneNumber extends SubscriberAttributeKey {
    public static final SubscriberAttributeKey$PhoneNumber INSTANCE;

    static <clinit>() {
        new SubscriberAttributeKey$PhoneNumber();
        INSTANCE = new SubscriberAttributeKey$PhoneNumber(..);
        return;
    }

    private SubscriberAttributeKey$PhoneNumber() {
        ReservedSubscriberAttribute.getValue();
        new SubscriberAttributeKey(ReservedSubscriberAttribute.getValue(..), 0);
        return;
    }

}

