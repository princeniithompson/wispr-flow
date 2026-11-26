// Package bundle: com.revenuecat.purchases.ads.events (14 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdCaptureMethod
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdCaptureMethod extends Enum {
    private static final AdCaptureMethod[] $VALUES;
    public static final AdCaptureMethod ADAPTER;
    public static final AdCaptureMethod MANUAL;
    private final String value;

    private static final AdCaptureMethod[] $values() {
        return v0;
    }

    static <clinit>() {
        new AdCaptureMethod("ADAPTER", 0, "adapter");
        ADAPTER = new AdCaptureMethod(..);
        new AdCaptureMethod("MANUAL", 1, "manual");
        MANUAL = new AdCaptureMethod(..);
        AdCaptureMethod.$values();
        $VALUES = AdCaptureMethod.$values(..);
        return;
    }

    private AdCaptureMethod(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static AdCaptureMethod valueOf(String p0) {
        Enum.valueOf(AdCaptureMethod.class, p0);
        return Enum.valueOf(..);
    }

    public static AdCaptureMethod[] values() {
        AdCaptureMethod.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent
// ============================================================
package com.revenuecat.purchases.ads.events;

public abstract class AdEvent {
    public static boolean access$isPriorityEvent$jd(AdEvent p0) {
        p0.isPriorityEvent();
        return FeatureEvent.isPriorityEvent(..);
    }

    public abstract String getAdFormat-y0COY5Q() {
        // native or abstract
    }

    public abstract String getAdUnitId() {
        // native or abstract
    }

    public abstract AdCaptureMethod getCaptureMethod() {
        // native or abstract
    }

    public abstract int getEventVersion() {
        // native or abstract
    }

    public abstract String getId() {
        // native or abstract
    }

    public abstract String getImpressionId() {
        // native or abstract
    }

    public abstract String getMediatorName-GyoM_N4() {
        // native or abstract
    }

    public abstract String getNetworkName() {
        // native or abstract
    }

    public abstract String getPlacement() {
        // native or abstract
    }

    public abstract long getTimestamp() {
        // native or abstract
    }

    public abstract AdEventType getType() {
        // native or abstract
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEventType
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEventType extends Enum {
    private static final AdEventType[] $VALUES;
    public static final AdEventType DISPLAYED;
    public static final AdEventType FAILED_TO_LOAD;
    public static final AdEventType LOADED;
    public static final AdEventType OPENED;
    public static final AdEventType REVENUE;
    public static final AdEventType REWARD_EARNED_UNVERIFIED;
    public static final AdEventType REWARD_FAILED_TO_VERIFY;
    public static final AdEventType REWARD_GRANTED;
    public static final AdEventType REWARD_VERIFIED;
    private final String value;

    private static final AdEventType[] $values() {
        return v0;
    }

    static <clinit>() {
        new AdEventType("DISPLAYED", 0, "rc_ads_ad_displayed");
        DISPLAYED = new AdEventType(..);
        new AdEventType("OPENED", 1, "rc_ads_ad_opened");
        OPENED = new AdEventType(..);
        new AdEventType("REVENUE", 2, "rc_ads_ad_revenue");
        REVENUE = new AdEventType(..);
        new AdEventType("LOADED", 3, "rc_ads_ad_loaded");
        LOADED = new AdEventType(..);
        new AdEventType("FAILED_TO_LOAD", 4, "rc_ads_ad_failed_to_load");
        FAILED_TO_LOAD = new AdEventType(..);
        new AdEventType("REWARD_EARNED_UNVERIFIED", 5, "rc_ads_ad_reward_sdk_earned");
        REWARD_EARNED_UNVERIFIED = new AdEventType(..);
        new AdEventType("REWARD_VERIFIED", 6, "rc_ads_ad_reward_sdk_verified");
        REWARD_VERIFIED = new AdEventType(..);
        new AdEventType("REWARD_GRANTED", 7, "rc_ads_ad_reward_sdk_granted");
        REWARD_GRANTED = new AdEventType(..);
        new AdEventType("REWARD_FAILED_TO_VERIFY", 8, "rc_ads_ad_reward_sdk_failed_to_verify");
        REWARD_FAILED_TO_VERIFY = new AdEventType(..);
        AdEventType.$values();
        $VALUES = AdEventType.$values(..);
        return;
    }

    private AdEventType(String p0, int p1, String p2) {
        new Enum(p0, p1);
        value = p2;
        return;
    }

    public static AdEventType valueOf(String p0) {
        Enum.valueOf(AdEventType.class, p0);
        return Enum.valueOf(..);
    }

    public static AdEventType[] values() {
        AdEventType.$VALUES.clone();
        return Object.clone(..);
    }

    public final String getValue() {
        return value;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdTracker
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdTracker {
    private final EventsManager eventsManager;

    public AdTracker(EventsManager p0) {
        p0.getClass();
        new Object();
        eventsManager = p0;
        return;
    }

    public final void trackAdDisplayed(AdDisplayedData p0) {
        p0.getClass();
        AdTracker.trackAdDisplayed(p0, AdCaptureMethod.MANUAL);
        return;
    }

    public final void trackAdDisplayed(AdDisplayedData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        new AdEvent$Displayed(0, 0, 0, 0L, v6, AdDisplayedData.getNetworkName(..), AdDisplayedData.getMediatorName-GyoM_N4(..), AdDisplayedData.getAdFormat-y0COY5Q(..), AdDisplayedData.getPlacement(..), AdDisplayedData.getAdUnitId(..), AdDisplayedData.getImpressionId(..), p1, 15, 0);
        eventsManager.track(new AdEvent$Displayed(..));
        return;
    }

    public final void trackAdFailedToLoad(AdFailedToLoadData p0) {
        p0.getClass();
        AdTracker.trackAdFailedToLoad(p0, AdCaptureMethod.MANUAL);
        return;
    }

    public final void trackAdFailedToLoad(AdFailedToLoadData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getMediatorErrorCode();
        new AdEvent$FailedToLoad(0, 0, 0, 0L, v6, AdFailedToLoadData.getMediatorName-GyoM_N4(..), AdFailedToLoadData.getAdFormat-y0COY5Q(..), AdFailedToLoadData.getPlacement(..), AdFailedToLoadData.getAdUnitId(..), 0, p1, AdFailedToLoadData.getMediatorErrorCode(..), 15, 0);
        eventsManager.track(new AdEvent$FailedToLoad(..));
        return;
    }

    public final void trackAdLoaded(AdLoadedData p0) {
        p0.getClass();
        AdTracker.trackAdLoaded(p0, AdCaptureMethod.MANUAL);
        return;
    }

    public final void trackAdLoaded(AdLoadedData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        new AdEvent$Loaded(0, 0, 0, 0L, v6, AdLoadedData.getNetworkName(..), AdLoadedData.getMediatorName-GyoM_N4(..), AdLoadedData.getAdFormat-y0COY5Q(..), AdLoadedData.getPlacement(..), AdLoadedData.getAdUnitId(..), AdLoadedData.getImpressionId(..), p1, 15, 0);
        eventsManager.track(new AdEvent$Loaded(..));
        return;
    }

    public final void trackAdOpened(AdOpenedData p0) {
        p0.getClass();
        AdTracker.trackAdOpened(p0, AdCaptureMethod.MANUAL);
        return;
    }

    public final void trackAdOpened(AdOpenedData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        new AdEvent$Open(0, 0, 0, 0L, v6, AdOpenedData.getNetworkName(..), AdOpenedData.getMediatorName-GyoM_N4(..), AdOpenedData.getAdFormat-y0COY5Q(..), AdOpenedData.getPlacement(..), AdOpenedData.getAdUnitId(..), AdOpenedData.getImpressionId(..), p1, 15, 0);
        eventsManager.track(new AdEvent$Open(..));
        return;
    }

    public final void trackAdRevenue(AdRevenueData p0) {
        p0.getClass();
        AdTracker.trackAdRevenue(p0, AdCaptureMethod.MANUAL);
        return;
    }

    public final void trackAdRevenue(AdRevenueData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getRevenueMicros();
        p0.getCurrency();
        p0.getPrecision-rAcPn4k();
        new AdEvent$Revenue(0, 0, 0, 0L, v6, AdRevenueData.getNetworkName(..), AdRevenueData.getMediatorName-GyoM_N4(..), AdRevenueData.getAdFormat-y0COY5Q(..), AdRevenueData.getPlacement(..), AdRevenueData.getAdUnitId(..), AdRevenueData.getImpressionId(..), p1, AdRevenueData.getRevenueMicros(..), v15, AdRevenueData.getCurrency(..));
        eventsManager.track(new AdEvent$Revenue(..));
        return;
    }

    public final void trackAdRewardEarnedUnverified(AdRewardEarnedUnverifiedData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getRewardVerificationEnabled();
        new AdEvent$RewardEarnedUnverified(0, 0, 0, 0L, v6, AdRewardEarnedUnverifiedData.getNetworkName(..), AdRewardEarnedUnverifiedData.getMediatorName-GyoM_N4(..), AdRewardEarnedUnverifiedData.getAdFormat-y0COY5Q(..), AdRewardEarnedUnverifiedData.getPlacement(..), AdRewardEarnedUnverifiedData.getAdUnitId(..), AdRewardEarnedUnverifiedData.getImpressionId(..), p1, AdRewardEarnedUnverifiedData.getRewardVerificationEnabled(..), 15, 0);
        eventsManager.track(new AdEvent$RewardEarnedUnverified(..));
        return;
    }

    public final void trackAdRewardFailedToVerify(AdRewardFailedToVerifyData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getFailureReason();
        new AdEvent$RewardFailedToVerify(0, 0, 0, 0L, v6, AdRewardFailedToVerifyData.getNetworkName(..), AdRewardFailedToVerifyData.getMediatorName-GyoM_N4(..), AdRewardFailedToVerifyData.getAdFormat-y0COY5Q(..), AdRewardFailedToVerifyData.getPlacement(..), AdRewardFailedToVerifyData.getAdUnitId(..), AdRewardFailedToVerifyData.getImpressionId(..), p1, AdRewardFailedToVerifyData.getFailureReason(..), 15, 0);
        eventsManager.track(new AdEvent$RewardFailedToVerify(..));
        return;
    }

    public final void trackAdRewardGranted(AdRewardGrantedData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getReward();
        new AdEvent$RewardGranted(0, 0, 0, 0L, v6, AdRewardGrantedData.getNetworkName(..), AdRewardGrantedData.getMediatorName-GyoM_N4(..), AdRewardGrantedData.getAdFormat-y0COY5Q(..), AdRewardGrantedData.getPlacement(..), AdRewardGrantedData.getAdUnitId(..), AdRewardGrantedData.getImpressionId(..), p1, AdRewardGrantedData.getReward(..), 15, 0);
        eventsManager.track(new AdEvent$RewardGranted(..));
        return;
    }

    public final void trackAdRewardVerified(AdRewardVerifiedData p0, AdCaptureMethod p1) {
        p0.getClass();
        p1.getClass();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        new AdEvent$RewardVerified(0, 0, 0, 0L, v6, AdRewardVerifiedData.getNetworkName(..), AdRewardVerifiedData.getMediatorName-GyoM_N4(..), AdRewardVerifiedData.getAdFormat-y0COY5Q(..), AdRewardVerifiedData.getPlacement(..), AdRewardVerifiedData.getAdUnitId(..), AdRewardVerifiedData.getImpressionId(..), p1, 15, 0);
        eventsManager.track(new AdEvent$RewardVerified(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$DefaultImpls
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$DefaultImpls {
    public static boolean isPriorityEvent(AdEvent p0) {
        AdEvent.access$isPriorityEvent$jd(p0);
        return AdEvent.access$isPriorityEvent$jd(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$Displayed
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$Displayed {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$Displayed(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        return;
    }

    public AdEvent$Displayed(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.DISPLAYED)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$Displayed(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, 0);
        return;
    }

    public AdEvent$Displayed(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, DefaultConstructorMarker p11) {
        new AdEvent$Displayed(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$FailedToLoad
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$FailedToLoad {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final Integer mediatorErrorCode;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$FailedToLoad(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, AdCaptureMethod p9, Integer p10) {
        p0.getClass();
        p2.getClass();
        p4.getClass();
        p5.getClass();
        p7.getClass();
        p9.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        mediatorName = p4;
        adFormat = p5;
        placement = p6;
        adUnitId = p7;
        impressionId = p8;
        captureMethod = p9;
        mediatorErrorCode = p10;
        return;
    }

    public AdEvent$FailedToLoad(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, AdCaptureMethod p9, Integer p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v1)) goto L_c;
        db0.f();
      L_c:
      L_e:
        if (if-eqz(db0.f(..))) goto L_15;
      L_15:
      L_17:
        if (if-eqz(1)) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(AdEventType.FAILED_TO_LOAD)) goto L_2b;
        System.currentTimeMillis();
      L_2b:
      L_2d:
        if (if-eqz(p11)) goto L_34;
      L_34:
      L_36:
        new AdEvent$FailedToLoad(p0, p1, p2, p3, v7, p4, p5, p6, p7, p8, p9, p10, 0);
        return;
    }

    public AdEvent$FailedToLoad(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, AdCaptureMethod p9, Integer p10, DefaultConstructorMarker p11) {
        new AdEvent$FailedToLoad(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public final Integer getMediatorErrorCode() {
        return mediatorErrorCode;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$Loaded
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$Loaded {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$Loaded(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        return;
    }

    public AdEvent$Loaded(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.LOADED)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$Loaded(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, 0);
        return;
    }

    public AdEvent$Loaded(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, DefaultConstructorMarker p11) {
        new AdEvent$Loaded(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$Open
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$Open {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$Open(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        return;
    }

    public AdEvent$Open(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.OPENED)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$Open(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, 0);
        return;
    }

    public AdEvent$Open(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, DefaultConstructorMarker p11) {
        new AdEvent$Open(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$Revenue
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$Revenue {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final String currency;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final String precision;
    private final long revenueMicros;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$Revenue(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, long p11, String p12, String p13) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p12.getClass();
        p13.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        revenueMicros = p11;
        currency = p12;
        precision = p13;
        return;
    }

    public AdEvent$Revenue(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, long p11, String p12, String p13, int p14, DefaultConstructorMarker p15) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.REVENUE)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$Revenue(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, p11, v15, p12);
        return;
    }

    public AdEvent$Revenue(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, long p11, String p12, String p13, DefaultConstructorMarker p14) {
        new AdEvent$Revenue(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11, v14, p12);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public final String getCurrency() {
        return currency;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public final String getPrecision-rAcPn4k() {
        return precision;
    }

    public final long getRevenueMicros() {
        return revenueMicros;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$RewardEarnedUnverified
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$RewardEarnedUnverified {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final boolean rewardVerificationEnabled;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$RewardEarnedUnverified(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, boolean p11) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        rewardVerificationEnabled = p11;
        return;
    }

    public AdEvent$RewardEarnedUnverified(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, boolean p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.REWARD_EARNED_UNVERIFIED)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$RewardEarnedUnverified(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, p11, 0);
        return;
    }

    public AdEvent$RewardEarnedUnverified(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, boolean p11, DefaultConstructorMarker p12) {
        new AdEvent$RewardEarnedUnverified(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public final boolean getRewardVerificationEnabled() {
        return rewardVerificationEnabled;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$RewardFailedToVerify
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$RewardFailedToVerify {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final AdRewardFailureReason failureReason;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$RewardFailedToVerify(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, AdRewardFailureReason p11) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        failureReason = p11;
        return;
    }

    public AdEvent$RewardFailedToVerify(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, AdRewardFailureReason p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.REWARD_FAILED_TO_VERIFY)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$RewardFailedToVerify(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, p11, 0);
        return;
    }

    public AdEvent$RewardFailedToVerify(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, AdRewardFailureReason p11, DefaultConstructorMarker p12) {
        new AdEvent$RewardFailedToVerify(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public final AdRewardFailureReason getFailureReason() {
        return failureReason;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$RewardGranted
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$RewardGranted {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final VerifiedReward reward;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$RewardGranted(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, VerifiedReward p11) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        p11.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        reward = p11;
        return;
    }

    public AdEvent$RewardGranted(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, VerifiedReward p11, int p12, DefaultConstructorMarker p13) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.REWARD_GRANTED)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$RewardGranted(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, p11, 0);
        return;
    }

    public AdEvent$RewardGranted(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, VerifiedReward p11, DefaultConstructorMarker p12) {
        new AdEvent$RewardGranted(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public final VerifiedReward getReward() {
        return reward;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.ads.events.AdEvent$RewardVerified
// ============================================================
package com.revenuecat.purchases.ads.events;

public final class AdEvent$RewardVerified {
    private final String adFormat;
    private final String adUnitId;
    private final AdCaptureMethod captureMethod;
    private final int eventVersion;
    private final String id;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final long timestamp;
    private final AdEventType type;

    private AdEvent$RewardVerified(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10) {
        p0.getClass();
        p2.getClass();
        p5.getClass();
        p6.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        new Object();
        id = p0;
        eventVersion = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        captureMethod = p10;
        return;
    }

    public AdEvent$RewardVerified(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(v0)) goto L_a;
        db0.f();
      L_a:
      L_c:
        if (if-eqz(db0.f(..))) goto L_13;
      L_13:
      L_15:
        if (if-eqz(1)) goto L_1d;
      L_1d:
      L_1f:
        if (if-eqz(AdEventType.REWARD_VERIFIED)) goto L_29;
        System.currentTimeMillis();
      L_29:
      L_2b:
        new AdEvent$RewardVerified(p0, p1, p2, p3, v6, p4, p5, p6, p7, p8, p9, p10, 0);
        return;
    }

    public AdEvent$RewardVerified(String p0, int p1, AdEventType p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, AdCaptureMethod p10, DefaultConstructorMarker p11) {
        new AdEvent$RewardVerified(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public String getAdFormat-y0COY5Q() {
        return adFormat;
    }

    public String getAdUnitId() {
        return adUnitId;
    }

    public AdCaptureMethod getCaptureMethod() {
        return captureMethod;
    }

    public int getEventVersion() {
        return eventVersion;
    }

    public String getId() {
        return id;
    }

    public String getImpressionId() {
        return impressionId;
    }

    public String getMediatorName-GyoM_N4() {
        return mediatorName;
    }

    public String getNetworkName() {
        return networkName;
    }

    public String getPlacement() {
        return placement;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public AdEventType getType() {
        return type;
    }

}

