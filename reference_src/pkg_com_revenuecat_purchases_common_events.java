// Package bundle: com.revenuecat.purchases.common.events (83 classes)

// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent
// ============================================================
package com.revenuecat.purchases.common.events;

public abstract class BackendEvent {
    private static final y63 $cachedSerializer$delegate = null;
    public static final int AD_EVENT_SCHEMA_VERSION = 1;
    public static final int CHECKPOINT_EVENT_SCHEMA_VERSION = 1;
    public static final String CHECKPOINT_EVENT_TYPE = "checkpoint_hit";
    public static final int CUSTOMER_CENTER_EVENT_SCHEMA_VERSION = 1;
    public static final int CUSTOM_PAYWALL_EVENT_SCHEMA_VERSION = 1;
    public static final BackendEvent$Companion Companion = null;
    public static final int PAYWALL_EVENT_SCHEMA_VERSION = 1;
    public static final int WORKFLOW_EVENT_SCHEMA_VERSION = 1;
    public static final String WORKFLOW_EVENT_TYPE = "workflows";

    static <clinit>() {
        new BackendEvent$Companion(0);
        Companion = new BackendEvent$Companion(..);
        a.a(LazyThreadSafetyMode.e, BackendEvent$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private BackendEvent() {
        new Object();
        return;
    }

    public BackendEvent(int p0, ih5 p1) {
        new Object();
        return;
    }

    public BackendEvent(DefaultConstructorMarker p0) {
        new BackendEvent();
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return BackendEvent.$cachedSerializer$delegate;
    }

    public static final void write$Self(BackendEvent p0, lp0 p1, SerialDescriptor p2) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent
// ============================================================
package com.revenuecat.purchases.common.events;

public abstract class BackendStoredEvent {
    private static final y63 $cachedSerializer$delegate;
    public static final BackendStoredEvent$Companion Companion;

    static <clinit>() {
        new BackendStoredEvent$Companion(0);
        Companion = new BackendStoredEvent$Companion(..);
        a.a(LazyThreadSafetyMode.e, BackendStoredEvent$Companion$1.INSTANCE);
        $cachedSerializer$delegate = a.a(..);
        return;
    }

    private BackendStoredEvent() {
        new Object();
        return;
    }

    public BackendStoredEvent(int p0, ih5 p1) {
        new Object();
        return;
    }

    public BackendStoredEvent(DefaultConstructorMarker p0) {
        new BackendStoredEvent();
        return;
    }

    public static final y63 access$get$cachedSerializer$delegate$cp() {
        return BackendStoredEvent.$cachedSerializer$delegate;
    }

    public static final void write$Self(BackendStoredEvent p0, lp0 p1, SerialDescriptor p2) {
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEventKt
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEventKt {
    private static final String getWireEntitlementId(VerifiedReward p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        if (if-eqz(0)) goto L_10;
        0.getIdentifier();
        return VerifiedReward$Entitlement.getIdentifier(..);
      L_10:
        return 0;
    }

    private static void getWireEntitlementId$annotations(VerifiedReward p0) {
        return;
    }

    private static final String getWireType(VerifiedReward p0) {
        if (if-eqz(v0)) goto L_7;
        return "virtual_currency";
      L_7:
        if (if-eqz(v0)) goto L_e;
        return "entitlement";
      L_e:
        Intrinsics.c("entitlement", VerifiedReward$NoReward.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_19;
        return "no_reward";
      L_19:
        Intrinsics.c("no_reward", VerifiedReward$UnsupportedReward.INSTANCE);
        if (if-eqz(Intrinsics.c(..))) goto L_24;
        return "unsupported_reward";
      L_24:
        ra0.d();
        return 0;
    }

    private static void getWireType$annotations(VerifiedReward p0) {
        return;
    }

    private static final Integer getWireVirtualCurrencyAmount(VerifiedReward p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        if (if-eqz(0)) goto L_14;
        0.getAmount();
        Integer.valueOf(VerifiedReward$VirtualCurrency.getAmount(..));
        return Integer.valueOf(..);
      L_14:
        return 0;
    }

    private static void getWireVirtualCurrencyAmount$annotations(VerifiedReward p0) {
        return;
    }

    private static final String getWireVirtualCurrencyCode(VerifiedReward p0) {
        if (if-eqz(v0)) goto L_8;
      L_8:
      L_9:
        if (if-eqz(0)) goto L_10;
        0.getCode();
        return VerifiedReward$VirtualCurrency.getCode(..);
      L_10:
        return 0;
    }

    private static void getWireVirtualCurrencyCode$annotations(VerifiedReward p0) {
        return;
    }

    public static final BackendEvent toBackendEvent(BackendStoredEvent p0) {
        p0.getClass();
        if (if-eqz(v0)) goto L_e;
        p0.getEvent();
        return BackendStoredEvent$Paywalls.getEvent(..);
      L_e:
        if (if-eqz(v0)) goto L_19;
        BackendStoredEvent$CustomerCenter.getEvent();
        return BackendStoredEvent$CustomerCenter.getEvent(..);
      L_19:
        if (if-eqz(v0)) goto L_24;
        BackendStoredEvent$Ad.getEvent();
        return BackendStoredEvent$Ad.getEvent(..);
      L_24:
        if (if-eqz(v0)) goto L_2f;
        BackendStoredEvent$Ad.getEvent(..).getEvent();
        return BackendStoredEvent$CustomPaywall.getEvent(..);
      L_2f:
        if (if-eqz(v0)) goto L_3a;
        BackendStoredEvent$Checkpoint.getEvent();
        return BackendStoredEvent$Checkpoint.getEvent(..);
      L_3a:
        if (if-eqz(v0)) goto L_45;
        BackendStoredEvent$Workflows.getEvent();
        return BackendStoredEvent$Workflows.getEvent(..);
      L_45:
        ra0.d();
        return 0;
    }

    public static final BackendStoredEvent$Checkpoint toBackendStoredEvent(CheckpointEvent p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        CheckpointEvent.getId(..).toString();
        UUID.toString(..).getClass();
        p0.getIdentifier();
        p0.getTimestamp();
        CheckpointEvent.getTimestamp(..).getTime();
        new BackendEvent$Checkpoint(UUID.toString(..), 1, "checkpoint_hit", CheckpointEvent.getIdentifier(..), p1, p2, Date.getTime(..), v9);
        new BackendStoredEvent$Checkpoint(new BackendEvent$Checkpoint(..));
        return new BackendStoredEvent$Checkpoint(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$Displayed p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$Displayed.getType(..).getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdCaptureMethod.getValue();
        new BackendEvent$Ad(AdEvent$Displayed.getId(..), AdEvent$Displayed.getEventVersion(..), AdEventType.getValue(..), AdEvent$Displayed.getTimestamp(..), v6, AdEvent$Displayed.getNetworkName(..), AdEvent$Displayed.getMediatorName-GyoM_N4(..), AdEvent$Displayed.getAdFormat-y0COY5Q(..), AdEvent$Displayed.getPlacement(..), AdEvent$Displayed.getAdUnitId(..), AdEvent$Displayed.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$FailedToLoad p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$FailedToLoad.getType(..).getValue();
        p0.getTimestamp();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdCaptureMethod.getValue();
        p0.getMediatorErrorCode();
        new BackendEvent$Ad(AdEvent$FailedToLoad.getId(..), AdEvent$FailedToLoad.getEventVersion(..), AdEventType.getValue(..), AdEvent$FailedToLoad.getTimestamp(..), v6, 0, AdEvent$FailedToLoad.getMediatorName-GyoM_N4(..), AdEvent$FailedToLoad.getAdFormat-y0COY5Q(..), AdEvent$FailedToLoad.getPlacement(..), AdEvent$FailedToLoad.getAdUnitId(..), AdEvent$FailedToLoad.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$Loaded p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$Loaded.getType(..).getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdEvent$Loaded.getCaptureMethod(..).getValue();
        new BackendEvent$Ad(AdEvent$Loaded.getId(..), AdEvent$Loaded.getEventVersion(..), AdEventType.getValue(..), AdEvent$Loaded.getTimestamp(..), v6, AdEvent$Loaded.getNetworkName(..), AdEvent$Loaded.getMediatorName-GyoM_N4(..), AdEvent$Loaded.getAdFormat-y0COY5Q(..), AdEvent$Loaded.getPlacement(..), AdEvent$Loaded.getAdUnitId(..), AdEvent$Loaded.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$Open p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$Open.getType(..).getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdEvent$Open.getCaptureMethod(..).getValue();
        new BackendEvent$Ad(AdEvent$Open.getId(..), AdEvent$Open.getEventVersion(..), AdEventType.getValue(..), AdEvent$Open.getTimestamp(..), v6, AdEvent$Open.getNetworkName(..), AdEvent$Open.getMediatorName-GyoM_N4(..), AdEvent$Open.getAdFormat-y0COY5Q(..), AdEvent$Open.getPlacement(..), AdEvent$Open.getAdUnitId(..), AdEvent$Open.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$Revenue p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$Revenue.getType(..).getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdEvent$Revenue.getCaptureMethod(..).getValue();
        p0.getRevenueMicros();
        Long.valueOf(AdEvent$Revenue.getRevenueMicros(..), v14);
        p0.getCurrency();
        p0.getPrecision-rAcPn4k();
        new BackendEvent$Ad(AdEvent$Revenue.getId(..), AdEvent$Revenue.getEventVersion(..), AdEventType.getValue(..), AdEvent$Revenue.getTimestamp(..), v6, AdEvent$Revenue.getNetworkName(..), AdEvent$Revenue.getMediatorName-GyoM_N4(..), AdEvent$Revenue.getAdFormat-y0COY5Q(..), AdEvent$Revenue.getPlacement(..), AdEvent$Revenue.getAdUnitId(..), AdEvent$Revenue.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), Long.valueOf(..));
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$RewardEarnedUnverified p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEventType.getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdCaptureMethod.getValue();
        p0.getRewardVerificationEnabled();
        Boolean.valueOf(AdEvent$RewardEarnedUnverified.getRewardVerificationEnabled(..));
        new BackendEvent$Ad(AdEvent$RewardEarnedUnverified.getId(..), AdEvent$RewardEarnedUnverified.getEventVersion(..), AdEventType.getValue(..), AdEvent$RewardEarnedUnverified.getTimestamp(..), v6, AdEvent$RewardEarnedUnverified.getNetworkName(..), AdEvent$RewardEarnedUnverified.getMediatorName-GyoM_N4(..), AdEvent$RewardEarnedUnverified.getAdFormat-y0COY5Q(..), AdEvent$RewardEarnedUnverified.getPlacement(..), AdEvent$RewardEarnedUnverified.getAdUnitId(..), AdEvent$RewardEarnedUnverified.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$RewardFailedToVerify p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEventType.getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdCaptureMethod.getValue();
        p0.getFailureReason();
        AdRewardFailureReason.getValue$purchases_defaultsRelease();
        new BackendEvent$Ad(AdEvent$RewardFailedToVerify.getId(..), AdEvent$RewardFailedToVerify.getEventVersion(..), AdEventType.getValue(..), AdEvent$RewardFailedToVerify.getTimestamp(..), v6, AdEvent$RewardFailedToVerify.getNetworkName(..), AdEvent$RewardFailedToVerify.getMediatorName-GyoM_N4(..), AdEvent$RewardFailedToVerify.getAdFormat-y0COY5Q(..), AdEvent$RewardFailedToVerify.getPlacement(..), AdEvent$RewardFailedToVerify.getAdUnitId(..), AdEvent$RewardFailedToVerify.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$RewardGranted p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$RewardGranted.getType(..).getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdCaptureMethod.getValue();
        p0.getReward();
        BackendStoredEventKt.getWireType(AdEvent$RewardGranted.getReward(..));
        p0.getReward();
        BackendStoredEventKt.getWireVirtualCurrencyCode(AdEvent$RewardGranted.getReward(..));
        p0.getReward();
        BackendStoredEventKt.getWireVirtualCurrencyAmount(AdEvent$RewardGranted.getReward(..));
        p0.getReward();
        BackendStoredEventKt.getWireEntitlementId(AdEvent$RewardGranted.getReward(..));
        new BackendEvent$Ad(AdEvent$RewardGranted.getId(..), AdEvent$RewardGranted.getEventVersion(..), AdEventType.getValue(..), AdEvent$RewardGranted.getTimestamp(..), v6, AdEvent$RewardGranted.getNetworkName(..), AdEvent$RewardGranted.getMediatorName-GyoM_N4(..), AdEvent$RewardGranted.getAdFormat-y0COY5Q(..), AdEvent$RewardGranted.getPlacement(..), AdEvent$RewardGranted.getAdUnitId(..), AdEvent$RewardGranted.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent$RewardVerified p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getId();
        p0.getEventVersion();
        p0.getType();
        AdEvent$RewardVerified.getType(..).getValue();
        p0.getTimestamp();
        p0.getNetworkName();
        p0.getMediatorName-GyoM_N4();
        p0.getAdFormat-y0COY5Q();
        p0.getPlacement();
        p0.getAdUnitId();
        p0.getImpressionId();
        p0.getCaptureMethod();
        AdCaptureMethod.getValue();
        new BackendEvent$Ad(AdEvent$RewardVerified.getId(..), AdEvent$RewardVerified.getEventVersion(..), AdEventType.getValue(..), AdEvent$RewardVerified.getTimestamp(..), v6, AdEvent$RewardVerified.getNetworkName(..), AdEvent$RewardVerified.getMediatorName-GyoM_N4(..), AdEvent$RewardVerified.getAdFormat-y0COY5Q(..), AdEvent$RewardVerified.getPlacement(..), AdEvent$RewardVerified.getAdUnitId(..), AdEvent$RewardVerified.getImpressionId(..), p1, p2, AdCaptureMethod.getValue(..), 0);
        new BackendStoredEvent$Ad(new BackendEvent$Ad(..));
        return new BackendStoredEvent$Ad(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(AdEvent p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        if (if-eqz(v0)) goto L_14;
        BackendStoredEventKt.toBackendStoredEvent(p0, p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_14:
        if (if-eqz(v0)) goto L_1f;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_1f:
        if (if-eqz(v0)) goto L_2a;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_2a:
        if (if-eqz(v0)) goto L_35;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_35:
        if (if-eqz(v0)) goto L_40;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_40:
        if (if-eqz(v0)) goto L_4b;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_4b:
        if (if-eqz(v0)) goto L_56;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_56:
        if (if-eqz(v0)) goto L_61;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_61:
        if (if-eqz(v0)) goto L_6c;
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), p1, p2);
        return BackendStoredEventKt.toBackendStoredEvent(..);
      L_6c:
        ra0.d();
        return 0;
    }

    public static final BackendStoredEvent toBackendStoredEvent(WorkflowEvent p0, String p1) {
        p0.getClass();
        p1.getClass();
        if (if-eqz(v1)) goto L_11;
      L_f:
      L_11:
        if (if-eqz("workflow_step_started")) goto L_18;
      L_18:
        if (if-eqz("workflow_step_completed")) goto L_e4;
      L_1f:
        if (if-eqz(v1)) goto L_52;
        p0.getWorkflowId();
        p0.getStepId();
        p0.getTraceId();
        p0.getFromStepId();
        p0.getEntryReason();
        p0.isFirstStep();
        p0.isLastStep();
        new BackendEvent$Workflows$Properties(WorkflowEvent.getWorkflowId(..), WorkflowEvent.getStepId(..), WorkflowEvent.getTraceId(..), WorkflowEvent$StepStarted.getFromStepId(..), 0, WorkflowEvent$StepStarted.getEntryReason(..), WorkflowEvent$StepStarted.isFirstStep(..), WorkflowEvent$StepStarted.isLastStep(..), 0, 0, 0, 1808, 0);
      L_50:
      L_52:
        if (if-eqz(p0)) goto L_83;
        p0.getWorkflowId();
        p0.getStepId();
        p0.getTraceId();
        p0.getToStepId();
        p0.isFirstStep();
        p0.isLastStep();
        new BackendEvent$Workflows$Properties(WorkflowEvent.getWorkflowId(..), WorkflowEvent.getStepId(..), WorkflowEvent.getTraceId(..), 0, WorkflowEvent$StepCompleted.getToStepId(..), 0, WorkflowEvent$StepCompleted.isFirstStep(..), WorkflowEvent$StepCompleted.isLastStep(..), 0, 0, 0, 1832, 0);
      L_83:
        if (if-eqz(p0)) goto L_e0;
        p0.getWorkflowId();
        p0.getStepId();
        p0.getTraceId();
        p0.isFirstStep();
        p0.isLastStep();
        new BackendEvent$Workflows$Properties(WorkflowEvent.getWorkflowId(..), WorkflowEvent.getStepId(..), WorkflowEvent.getTraceId(..), 0, 0, 0, WorkflowEvent$Close.isFirstStep(..), WorkflowEvent$Close.isLastStep(..), 0, 0, 0, 1848, 0);
      L_b1:
        p0.getCreationData();
        WorkflowEvent.getCreationData(..).getId();
        WorkflowEvent$CreationData.getId(..).toString();
        UUID.toString(..).getClass();
        p0.getCreationData();
        WorkflowEvent.getCreationData(..).getDate();
        Date.getTime();
        new BackendEvent$Workflows(UUID.toString(..), 1, "workflows", "workflow_step_started", Date.getTime(..), WorkflowEvent.getWorkflowId(..), p1, 0, 0, 64, 0);
        new BackendStoredEvent$Workflows(new BackendEvent$Workflows(..));
        return new BackendStoredEvent$Workflows(..);
      L_e0:
        ra0.d();
        return WorkflowEvent$CreationData.getId(..);
      L_e4:
        ra0.d();
        return WorkflowEvent$CreationData.getId(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(CustomerCenterImpressionEvent p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getCreationData();
        CustomerCenterImpressionEvent$CreationData.getId();
        UUID.toString();
        UUID.toString(..).getClass();
        p0.getData();
        CustomerCenterImpressionEvent$Data.getRevisionID();
        p0.getData();
        CustomerCenterImpressionEvent$Data.getType();
        p0.getData();
        CustomerCenterImpressionEvent$Data.getTimestamp();
        Date.getTime();
        p0.getData();
        CustomerCenterImpressionEvent$Data.getDarkMode();
        p0.getData();
        CustomerCenterImpressionEvent$Data.getLocale();
        p0.getData();
        CustomerCenterImpressionEvent$Data.getDisplayMode();
        new BackendEvent$CustomerCenter(UUID.toString(..), CustomerCenterImpressionEvent$Data.getRevisionID(..), CustomerCenterImpressionEvent$Data.getType(..), p1, p2, Date.getTime(..), v8, CustomerCenterImpressionEvent$Data.getDarkMode(..), CustomerCenterImpressionEvent$Data.getLocale(..), CustomerCenterImpressionEvent$Data.getDisplayMode(..), 0, 0, 0);
        new BackendStoredEvent$CustomerCenter(new BackendEvent$CustomerCenter(..));
        return new BackendStoredEvent$CustomerCenter(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(CustomerCenterSurveyOptionChosenEvent p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getCreationData();
        CustomerCenterSurveyOptionChosenEvent$CreationData.getId();
        UUID.toString();
        UUID.toString(..).getClass();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getRevisionID();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getType();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getTimestamp();
        Date.getTime();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getDarkMode();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getLocale();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getDisplayMode();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getPath();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getUrl();
        p0.getData();
        CustomerCenterSurveyOptionChosenEvent$Data.getSurveyOptionID();
        new BackendEvent$CustomerCenter(UUID.toString(..), CustomerCenterSurveyOptionChosenEvent$Data.getRevisionID(..), CustomerCenterSurveyOptionChosenEvent$Data.getType(..), p1, p2, Date.getTime(..), v8, CustomerCenterSurveyOptionChosenEvent$Data.getDarkMode(..), CustomerCenterSurveyOptionChosenEvent$Data.getLocale(..), CustomerCenterSurveyOptionChosenEvent$Data.getDisplayMode(..), CustomerCenterSurveyOptionChosenEvent$Data.getPath(..), CustomerCenterSurveyOptionChosenEvent$Data.getUrl(..), CustomerCenterSurveyOptionChosenEvent$Data.getSurveyOptionID(..));
        new BackendStoredEvent$CustomerCenter(new BackendEvent$CustomerCenter(..));
        return new BackendStoredEvent$CustomerCenter(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(CustomPaywallEvent$Impression p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        p2.getClass();
        p0.getCreationData();
        CustomPaywallEvent$Impression$CreationData.getId();
        UUID.toString();
        UUID.toString(..).getClass();
        p0.getCreationData();
        CustomPaywallEvent$Impression$CreationData.getDate();
        Date.getTime();
        p0.getData();
        CustomPaywallEvent$Impression$Data.getPaywallId();
        p0.getData();
        CustomPaywallEvent$Impression$Data.getOfferingId();
        p0.getData();
        CustomPaywallEvent$Impression$Data.getPlacementIdentifier();
        p0.getData();
        CustomPaywallEvent$Impression$Data.getTargetingRevision();
        p0.getData();
        CustomPaywallEvent$Impression$Data.getTargetingRuleId();
        BackendEvent$CustomPaywallPresentedOfferingContextData$Companion.from(CustomPaywallEvent$Impression$Data.getPlacementIdentifier(..), CustomPaywallEvent$Impression$Data.getTargetingRevision(..), CustomPaywallEvent$Impression$Data.getTargetingRuleId(..));
        new BackendEvent$CustomPaywall(UUID.toString(..), 1, "custom_paywall_impression", p1, p2, Date.getTime(..), v8, CustomPaywallEvent$Impression$Data.getPaywallId(..), CustomPaywallEvent$Impression$Data.getOfferingId(..), BackendEvent$CustomPaywallPresentedOfferingContextData$Companion.from(..));
        new BackendStoredEvent$CustomPaywall(new BackendEvent$CustomPaywall(..));
        return new BackendStoredEvent$CustomPaywall(..);
    }

    public static final BackendStoredEvent toBackendStoredEvent(PaywallEvent p0, String p1) {
        p0.getClass();
        p1.getClass();
        p0.getType();
        if (if-eq(PaywallEvent.getType(..), PaywallEventType.PURCHASE_INITIATED)) goto L_16;
        p0.getType();
        if (if-ne(PaywallEvent.getType(..), PaywallEventType.PURCHASE_ERROR)) goto L_1a;
      L_16:
      L_1a:
        p0.getComponentInteraction();
        PaywallEventKt.toBackendComponentFields(PaywallEvent.getComponentInteraction(..));
        p0.getCreationData();
        PaywallEvent.getCreationData(..).getId();
        PaywallEvent$CreationData.getId(..).toString();
        UUID.toString(..).getClass();
        p0.getType();
        PaywallEvent.getType(..).getValue();
        p0.getData();
        PaywallEvent.getData(..).getSessionIdentifier();
        UUID.toString();
        UUID.toString(..).getClass();
        p0.getData();
        PaywallEvent.getData(..).getPresentedOfferingContext();
        PresentedOfferingContext.getOfferingIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getPaywallIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getPaywallRevision();
        p0.getCreationData();
        PaywallEvent.getCreationData(..).getDate();
        Date.getTime();
        p0.getData();
        PaywallEvent.getData(..).getDisplayMode();
        p0.getData();
        PaywallEvent.getData(..).getDarkMode();
        p0.getData();
        PaywallEvent.getData(..).getLocaleIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getWorkflowId();
        p0.getData();
        PaywallEvent.getData(..).getPresentedOfferingContext();
        p0.getData();
        PaywallEvent.getData(..).getPaywallIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getWorkflowId();
        p0.getData();
        PaywallEvent.getData(..).getTraceId();
        BackendEvent$PresentedOfferingContextData$Companion.fromContext(PaywallEvent$Data.getPresentedOfferingContext(..), PaywallEvent$Data.getPaywallIdentifier(..), PaywallEvent$Data.getWorkflowId(..), PaywallEvent$Data.getTraceId(..));
        p0.getData();
        PaywallEvent.getData(..).getExitOfferType();
        if (if-eqz(PaywallEvent$Data.getExitOfferType(..))) goto L_d0;
        ExitOfferType.getValue();
      L_d0:
        p0.getData();
        PaywallEvent.getData(..).getExitOfferingIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getPackageIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getProductIdentifier();
        p0.getData();
        PaywallEvent.getData(..).getErrorCode();
        p0.getData();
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
        new BackendEvent$Paywalls(UUID.toString(..), 1, PaywallEventType.getValue(..), p1, UUID.toString(..), PresentedOfferingContext.getOfferingIdentifier(..), PaywallEvent$Data.getPaywallIdentifier(..), PaywallEvent$Data.getPaywallRevision(..), Date.getTime(..), v13, PaywallEvent$Data.getDisplayMode(..), PaywallEvent$Data.getDarkMode(..), PaywallEvent$Data.getLocaleIdentifier(..), PaywallEvent$Data.getWorkflowId(..), BackendEvent$PresentedOfferingContextData$Companion.fromContext(..));
        new BackendStoredEvent$Paywalls(new BackendEvent$Paywalls(..));
        return new BackendStoredEvent$Paywalls(..);
      L_154:
        return ExitOfferType.getValue(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager
// ============================================================
package com.revenuecat.purchases.common.events;

public final class EventsManager {
    public static final String AD_EVENTS_FILE_PATH = "RevenueCat/event_store/ad_event_store.jsonl";
    public static final EventsManager$Companion Companion = null;
    public static final String EVENTS_FILE_PATH_NEW = "RevenueCat/event_store/event_store.jsonl";
    public static final int EVENTS_TO_CLEAR_ON_LIMIT = 50;
    public static final double FILE_SIZE_LIMIT_KB = 2048.0;
    private static final int FLUSH_COUNT = 50;
    private static final int MAX_FLUSH_BATCHES = 10;
    private static final String PAYWALL_EVENTS_FILE_PATH = "RevenueCat/paywall_event_store/paywall_event_store.jsonl";
    private static final UUID appSessionID;
    private static final xu2 json;
    private final UUID appSessionID$1;
    private DebugEventListener debugEventListener;
    private final Dispatcher eventsDispatcher;
    private final EventsFileHelper fileHelper;
    private AtomicBoolean flushInProgress;
    private final IdentityManager identityManager;
    private final EventsFileHelper legacyEventsFileHelper;
    private boolean legacyFlushTriggered;
    private boolean pendingPriorityFlush;
    private final v52 postEvents;
    private final RateLimiter priorityFlushRateLimiter;

    static <clinit>() {
        new EventsManager$Companion(0);
        Companion = new EventsManager$Companion(..);
        UUID.randomUUID();
        UUID.randomUUID(..).getClass();
        appSessionID = UUID.randomUUID(..);
        db7.a(EventsManager$Companion$json$1.INSTANCE);
        json = db7.a(..);
        return;
    }

    public EventsManager(UUID p0, EventsFileHelper p1, EventsFileHelper p2, IdentityManager p3, Dispatcher p4, v52 p5, RateLimiter p6) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        new Object();
        appSessionID$1 = p0;
        legacyEventsFileHelper = p1;
        fileHelper = p2;
        identityManager = p3;
        eventsDispatcher = p4;
        postEvents = p5;
        priorityFlushRateLimiter = p6;
        new AtomicBoolean(0);
        flushInProgress = new AtomicBoolean(..);
        return;
    }

    public EventsManager(UUID p0, EventsFileHelper p1, EventsFileHelper p2, IdentityManager p3, Dispatcher p4, v52 p5, RateLimiter p6, int p7, DefaultConstructorMarker p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_1b;
        dd0.k0(60, DurationUnit.v);
        new RateLimiter(5, dd0.k0(..), DurationUnit.v, 0);
      L_1b:
        new EventsManager(EventsManager.appSessionID, p1, p2, p3, p4, p5, new RateLimiter(..));
        return;
    }

    public static void a(Function0 p0) {
        EventsManager.enqueue$lambda$10(p0);
        return;
    }

    public static final void access$checkFileSizeAndClearIfNeeded(EventsManager p0) {
        p0.checkFileSizeAndClearIfNeeded();
        return;
    }

    public static final void access$flushLegacyEvents(EventsManager p0) {
        p0.flushLegacyEvents();
        return;
    }

    public static final void access$flushNextBatch(EventsManager p0, int p1, Delay p2) {
        p0.flushNextBatch(p1, p2);
        return;
    }

    public static final UUID access$getAppSessionID$cp() {
        return EventsManager.appSessionID;
    }

    public static final UUID access$getAppSessionID$p(EventsManager p0) {
        return appSessionID$1;
    }

    public static final EventsFileHelper access$getFileHelper$p(EventsManager p0) {
        return fileHelper;
    }

    public static final AtomicBoolean access$getFlushInProgress$p(EventsManager p0) {
        return flushInProgress;
    }

    public static final IdentityManager access$getIdentityManager$p(EventsManager p0) {
        return identityManager;
    }

    public static final xu2 access$getJson$cp() {
        return EventsManager.json;
    }

    public static final boolean access$getLegacyFlushTriggered$p(EventsManager p0) {
        return legacyFlushTriggered;
    }

    public static final List access$getLegacyPaywallsStoredEvents(EventsManager p0) {
        p0.getLegacyPaywallsStoredEvents();
        return EventsManager.getLegacyPaywallsStoredEvents(..);
    }

    public static final v52 access$getPostEvents$p(EventsManager p0) {
        return postEvents;
    }

    public static final void access$onFlushComplete(EventsManager p0) {
        p0.onFlushComplete();
        return;
    }

    public static final void access$performPriorityFlush(EventsManager p0) {
        p0.performPriorityFlush();
        return;
    }

    public static final void access$setLegacyFlushTriggered$p(EventsManager p0, boolean p1) {
        legacyFlushTriggered = p1;
        return;
    }

    private final void checkFileSizeAndClearIfNeeded() {
        fileHelper.fileSizeInKB();
        if (if-ltz(EventsFileHelper.fileSizeInKB(..))) goto L_4c;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.WARN);
        if (if-gtz(Enum.compareTo(..))) goto L_35;
        new StringBuilder("[Purchases] - ");
        LogLevel.WARN.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.w(StringBuilder.toString(..), "Event store size limit reached. Clearing oldest events to free up space.");
      L_35:
        fileHelper.clear(50);
        if (if-eqz(debugEventListener)) goto L_4c;
        new DebugEvent(DebugEventName.FILE_SIZE_LIMIT_REACHED, 0, 2, 0);
        debugEventListener.onDebugEventReceived(new DebugEvent(..));
      L_4c:
        return;
    }

    private final void enqueue(Delay p0, Function0 p1) {
        new c9(10);
        e = p1;
        VarHandle.storeStoreFence();
        eventsDispatcher.enqueue(new c9(..), p0);
        return;
    }

    public static void enqueue$default(EventsManager p0, Delay p1, Function0 p2, int p3, Object p4) {
        if (if-eqz(p3)) goto L_6;
      L_6:
        p0.enqueue(Delay.NONE, p2);
        return;
    }

    private static final void enqueue$lambda$10(Function0 p0) {
        p0.invoke();
        return;
    }

    public static void flushEvents$default(EventsManager p0, Delay p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.flushEvents(Delay.DEFAULT);
        return;
    }

    private final void flushLegacyEvents() {
        if (if-nez(legacyEventsFileHelper)) goto L_5;
        return;
      L_5:
        new EventsManager$flushLegacyEvents$1(this, legacyEventsFileHelper);
        EventsManager.enqueue$default(this, 0, new EventsManager$flushLegacyEvents$1(..), 1, 0);
        return;
    }

    private final void flushNextBatch(int p0, Delay p1) {
        if (if-le(p0, 10)) goto L_31;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_2d;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Reached maximum number of flush batches (10). Stopping flush.");
      L_2d:
        EventsManager.onFlushComplete();
        return;
      L_31:
        System.currentTimeMillis();
        EventsManager.getStoredEvents();
        CollectionsKt.L(EventsManager.getStoredEvents(..));
        CollectionsKt.L(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_81;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_6a;
        new StringBuilder("Reached maximum number of flush batches (10). Stopping flush.");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "No new events to sync.");
      L_6a:
        if (if-ne(StringBuilder.toString(..), 1)) goto L_7d;
        if (if-eqz(debugEventListener)) goto L_7d;
        new DebugEvent(DebugEventName.FLUSH_SKIPPED_NO_EVENTS, 0, 2, 0);
        debugEventListener.onDebugEventReceived(new DebugEvent(..));
      L_7d:
        EventsManager.onFlushComplete();
        return;
      L_81:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_b7;
        new StringBuilder(DebugEventName.FLUSH_SKIPPED_NO_EVENTS);
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        sx2.u(debugEventListener, "New event flush (batch ", "): posting ");
        0.size();
        sx2.u(..).append(ArrayList.size(..));
        sx2.u(..).append(" events.");
        sx2.u(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_b7:
        ok0.p(0, 2);
        new ArrayList(ok0.p(..));
        0.iterator();
      L_c6:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_da;
        ArrayList.iterator(..).next();
        BackendStoredEventKt.toBackendEvent(Iterator.next(..));
        new ArrayList(..).add(BackendStoredEventKt.toBackendEvent(..));
      L_da:
        new EventsRequest(new ArrayList(..));
        new EventsManager$flushNextBatch$5(this, debugEventListener, System.currentTimeMillis(..), v5, EventsManager.getStoredEvents(..), new DebugEvent(..));
        new EventsManager$flushNextBatch$6(this, debugEventListener, EventsManager.getStoredEvents(..));
        postEvents.invoke(new EventsRequest(..), new DebugEvent(..), new EventsManager$flushNextBatch$5(..), new EventsManager$flushNextBatch$6(..));
        return;
    }

    private final List getLegacyPaywallsStoredEvents() {
        new Object();
        d = EmptyList.d;
        if (if-eqz(legacyEventsFileHelper)) goto L_15;
        new EventsManager$getLegacyPaywallsStoredEvents$1(new Object(..));
        legacyEventsFileHelper.readFile(new EventsManager$getLegacyPaywallsStoredEvents$1(..));
      L_15:
        return d;
    }

    private final List getStoredEvents() {
        new Object();
        d = EmptyList.d;
        new EventsManager$getStoredEvents$1(new Object(..));
        fileHelper.readFile(new EventsManager$getStoredEvents$1(..));
        return d;
    }

    private final void onFlushComplete() {
        flushInProgress.set(0);
        EventsManager.startPendingPriorityFlushIfNeeded();
        return;
    }

    private final void performPriorityFlush() {
        pendingPriorityFlush = 1;
        flushInProgress.get();
        if (if-eqz(AtomicBoolean.get(..))) goto L_2a;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Flush in progress. Queuing priority flush.");
      L_29:
        return;
      L_2a:
        LogLevel.DEBUG.startPendingPriorityFlushIfNeeded();
        return;
    }

    private final void startPendingPriorityFlushIfNeeded() {
        if (if-nez(pendingPriorityFlush)) goto L_5;
      L_5:
        pendingPriorityFlush = 0;
        priorityFlushRateLimiter.shouldProceed();
        if (if-nez(RateLimiter.shouldProceed(..))) goto L_2f;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_2e;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Priority flush rate limited. Skipping.");
      L_2e:
        return;
      L_2f:
        flushInProgress.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_57;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_54;
        new StringBuilder("Priority flush rate limited. Skipping.");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Flush in progress. Queuing priority flush.");
      L_54:
        pendingPriorityFlush = 1;
        return;
      L_57:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_73;
        new StringBuilder("Flush in progress. Queuing priority flush.");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Starting priority flush.");
      L_73:
        LogLevel.DEBUG.flushNextBatch(1, Delay.NONE);
        return;
    }

    public final void flushEvents(Delay p0) {
        p0.getClass();
        new EventsManager$flushEvents$1(this, p0);
        EventsManager.enqueue$default(this, 0, new EventsManager$flushEvents$1(..), 1, 0);
        return;
        throw 1;
    }

    public final DebugEventListener getDebugEventListener() {
        return debugEventListener;
        throw debugEventListener;
    }

    public final void setDebugEventListener(DebugEventListener p0) {
        debugEventListener = p0;
        if (if-eqz(p0)) goto L_d;
        new EventsManager$debugEventListener$callback$1$1(p0);
      L_d:
      L_e:
        fileHelper.setDebugEventCallback(0);
        return;
      L_15:
        throw fileHelper;
    }

    public final void track(FeatureEvent p0) {
        p0.getClass();
        new EventsManager$track$1(p0, this);
        EventsManager.enqueue$default(this, 0, new EventsManager$track$1(..), 1, 0);
        return;
        throw 1;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsRequest
// ============================================================
package com.revenuecat.purchases.common.events;

public final class EventsRequest {
    private static final KSerializer[] $childSerializers;
    public static final EventsRequest$Companion Companion;
    private final List events;

    static <clinit>() {
        new EventsRequest$Companion(0);
        Companion = new EventsRequest$Companion(..);
        BackendEvent.Companion.serializer();
        new ep(BackendEvent$Companion.serializer(..), 0);
        $childSerializers = 1;
        return;
    }

    public EventsRequest(int p0, List p1, ih5 p2) {
        if (if-ne(1, p2)) goto L_b;
        new Object();
        events = p1;
        return;
      L_b:
        EventsRequest$$serializer.INSTANCE.getDescriptor();
        de4.H(p0, 1, EventsRequest$$serializer.getDescriptor(..));
        throw 0;
    }

    public EventsRequest(List p0) {
        p0.getClass();
        new Object();
        events = p0;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return EventsRequest.$childSerializers;
    }

    public static final void write$Self$purchases_defaultsRelease(EventsRequest p0, lp0 p1, SerialDescriptor p2) {
        p1.V(p2, 0, EventsRequest.$childSerializers, events);
        return;
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(events, events);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        return 1;
    }

    public final List getCacheKey() {
        ok0.p(events, 10);
        new ArrayList(ok0.p(..));
        events.iterator();
      L_11:
        Iterable.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_29;
        Iterable.iterator(..).next();
        Iterator.next(..).hashCode();
        String.valueOf(Object.hashCode(..));
        new ArrayList(..).add(String.valueOf(..));
      L_29:
        return new ArrayList(..);
    }

    public final List getEvents$purchases_defaultsRelease() {
        return events;
    }

    public int hashCode() {
        events.hashCode();
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("EventsRequest(events=");
        db0.q(new StringBuilder(..), events, 41);
        return db0.q(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.FeatureEvent
// ============================================================
package com.revenuecat.purchases.common.events;

public abstract class FeatureEvent {
    public static boolean access$isPriorityEvent$jd(FeatureEvent p0) {
        p0.isPriorityEvent();
        return FeatureEvent.isPriorityEvent(..);
    }

    public boolean isPriorityEvent() {
        return 0;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.AppClass_003 (orig: BackendEvent$Ad)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.common.events.AppClass_003
package com.revenuecat.purchases.common.events;

public final class AppClass_003 /* orig: BackendEvent$Ad */ extends BackendEvent {
    public static final BackendEvent$Ad$Companion Companion;
    private final String adFormat;
    private final String adUnitId;
    private final String appSessionID;
    private final String appUserID;
    private final String captureMethod;
    private final String currency;
    private final String id;
    private final String impressionId;
    private final Integer mediatorErrorCode;
    private final String mediatorName;
    private final String networkName;
    private final String placement;
    private final String precision;
    private final Long revenueMicros;
    private final String rewardEntitlementId;
    private final String rewardFailureReason;
    private final String rewardType;
    private final Boolean rewardVerificationEnabled;
    private final Integer rewardVirtualCurrencyAmount;
    private final String rewardVirtualCurrencyCode;
    private final long timestamp;
    private final String type;
    private final int version;

    static <clinit>() {
        new BackendEvent$Ad$Companion(0);
        Companion = new BackendEvent$Ad$Companion(..);
        return;
    }

    public BackendEvent$Ad(int p0, String p1, int p2, String p3, long p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, Long p14, String p15, String p16, Integer p17, Boolean p18, String p19, String p20, Integer p21, String p22, String p23, ih5 p24) {
        if (if-ne(4015, v0)) goto L_b9;
        new BackendEvent(p0, p24);
        id = p1;
        version = p2;
        type = p3;
        timestamp = p4;
        if (if-nez(p1)) goto L_1b;
        networkName = 0;
      L_1b:
        networkName = p5;
      L_1d:
        mediatorName = p6;
        if (if-nez(p1)) goto L_26;
        adFormat = 0;
      L_26:
        adFormat = p7;
      L_28:
        placement = p8;
        adUnitId = p9;
        impressionId = p10;
        appUserID = p11;
        appSessionID = p12;
        if (if-nez(p12)) goto L_3d;
        captureMethod = 0;
      L_3d:
        captureMethod = p13;
      L_41:
        if (if-nez(p13)) goto L_48;
        revenueMicros = 0;
      L_48:
        revenueMicros = p14;
      L_4c:
        if (if-nez(p14)) goto L_53;
        currency = 0;
      L_53:
        currency = p15;
      L_57:
        if (if-nez(32768)) goto L_60;
        precision = 0;
      L_60:
        precision = p16;
      L_64:
        if (if-nez(0x10000)) goto L_6c;
        mediatorErrorCode = 0;
      L_6c:
        mediatorErrorCode = p17;
      L_70:
        if (if-nez(0x20000)) goto L_78;
        rewardVerificationEnabled = 0;
      L_78:
        rewardVerificationEnabled = p18;
      L_7c:
        if (if-nez(0x40000)) goto L_84;
        rewardType = 0;
      L_84:
        rewardType = p19;
      L_88:
        if (if-nez(0x80000)) goto L_90;
        rewardVirtualCurrencyCode = 0;
      L_90:
        rewardVirtualCurrencyCode = p20;
      L_94:
        if (if-nez(0x100000)) goto L_9c;
        rewardVirtualCurrencyAmount = 0;
      L_9c:
        rewardVirtualCurrencyAmount = p21;
      L_a0:
        if (if-nez(0x200000)) goto L_a8;
        rewardEntitlementId = 0;
      L_a8:
        rewardEntitlementId = p22;
      L_ac:
        if (if-nez(p0)) goto L_b4;
        rewardFailureReason = 0;
        return;
      L_b4:
        rewardFailureReason = p23;
        return;
      L_b9:
        BackendEvent$Ad$$serializer.INSTANCE.getDescriptor();
        de4.H(p23, 4015, BackendEvent$Ad$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendEvent$Ad(String p0, int p1, String p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, Long p13, String p14, String p15, Integer p16, Boolean p17, String p18, String p19, Integer p20, String p21, String p22) {
        g.A(p0, p2, p5, p8, p10);
        p11.getClass();
        new BackendEvent(0);
        id = p0;
        version = p1;
        type = p2;
        timestamp = p3;
        networkName = p4;
        mediatorName = p5;
        adFormat = p6;
        placement = p7;
        adUnitId = p8;
        impressionId = p9;
        appUserID = p10;
        appSessionID = p11;
        captureMethod = p12;
        revenueMicros = p13;
        currency = p14;
        precision = p15;
        mediatorErrorCode = p16;
        rewardVerificationEnabled = p17;
        rewardType = p18;
        rewardVirtualCurrencyCode = p19;
        rewardVirtualCurrencyAmount = p20;
        rewardEntitlementId = p21;
        rewardFailureReason = p22;
        return;
    }

    public BackendEvent$Ad(String p0, int p1, String p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, Long p13, String p14, String p15, Integer p16, Boolean p17, String p18, String p19, Integer p20, String p21, String p22, int p23, DefaultConstructorMarker p24) {
        if (if-eqz(v1)) goto L_9;
      L_9:
      L_b:
        if (if-eqz(v1)) goto L_11;
      L_11:
      L_13:
        if (if-eqz(v1)) goto L_1a;
      L_1a:
      L_1c:
        if (if-eqz(v1)) goto L_23;
      L_23:
      L_25:
        if (if-eqz(v1)) goto L_2c;
      L_2c:
      L_2e:
        if (if-eqz(32768)) goto L_37;
      L_37:
      L_39:
        if (if-eqz(0x10000)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(0x20000)) goto L_4b;
      L_4b:
      L_4d:
        if (if-eqz(0x40000)) goto L_55;
      L_55:
      L_57:
        if (if-eqz(0x80000)) goto L_5f;
      L_5f:
      L_61:
        if (if-eqz(0x100000)) goto L_69;
      L_69:
      L_6b:
        if (if-eqz(0x200000)) goto L_73;
      L_73:
      L_75:
        if (if-eqz(p23)) goto L_93;
      L_7c:
      L_93:
      L_96:
        new BackendEvent$Ad(p0, p1, p2, p3, v8, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static BackendEvent$Ad copy$default(BackendEvent$Ad p0, String p1, int p2, String p3, long p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, Long p14, String p15, String p16, Integer p17, Boolean p18, String p19, String p20, Integer p21, String p22, String p23, int p24, Object p25) {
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
        if (if-eqz(v7)) goto L_2f;
      L_2f:
      L_31:
        if (if-eqz(v8)) goto L_38;
      L_38:
      L_3a:
        if (if-eqz(v9)) goto L_41;
      L_41:
      L_43:
        if (if-eqz(v10)) goto L_4a;
      L_4a:
      L_4c:
        if (if-eqz(v11)) goto L_53;
      L_53:
      L_55:
        if (if-eqz(v12)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v13)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v14)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v15)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(p1)) goto L_82;
      L_82:
      L_84:
        if (if-eqz(p14)) goto L_8d;
      L_8d:
      L_8f:
        if (if-eqz(32768)) goto L_99;
      L_99:
      L_9b:
        if (if-eqz(0x10000)) goto L_a6;
      L_a6:
      L_a8:
        if (if-eqz(0x20000)) goto L_b3;
      L_b3:
      L_b5:
        if (if-eqz(0x40000)) goto L_c0;
      L_c0:
      L_c2:
        if (if-eqz(0x80000)) goto L_cd;
      L_cd:
      L_cf:
        if (if-eqz(0x100000)) goto L_da;
      L_da:
      L_dc:
        if (if-eqz(0x200000)) goto L_e7;
      L_e7:
      L_e9:
        if (if-eqz(0x400000)) goto L_124;
      L_f7:
      L_124:
      L_129:
        p0.copy(p1, p2, p3, p4, p19, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
        return BackendEvent$Ad.copy(..);
    }

    public static void getAdFormat$annotations() {
        return;
    }

    public static void getAdUnitId$annotations() {
        return;
    }

    public static void getAppSessionID$annotations() {
        return;
    }

    public static void getAppUserID$annotations() {
        return;
    }

    public static void getCaptureMethod$annotations() {
        return;
    }

    public static void getImpressionId$annotations() {
        return;
    }

    public static void getMediatorErrorCode$annotations() {
        return;
    }

    public static void getMediatorName$annotations() {
        return;
    }

    public static void getNetworkName$annotations() {
        return;
    }

    public static void getRevenueMicros$annotations() {
        return;
    }

    public static void getRewardEntitlementId$annotations() {
        return;
    }

    public static void getRewardFailureReason$annotations() {
        return;
    }

    public static void getRewardType$annotations() {
        return;
    }

    public static void getRewardVerificationEnabled$annotations() {
        return;
    }

    public static void getRewardVirtualCurrencyAmount$annotations() {
        return;
    }

    public static void getRewardVirtualCurrencyCode$annotations() {
        return;
    }

    public static void getTimestamp$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$Ad p0, lp0 p1, SerialDescriptor p2) {
        BackendEvent.write$Self(p0, p1, p2);
        p1.U(p2, 0, id);
        p1.N(1, version, p2);
        p1.U(p2, 2, type);
        p1.f0(p2, 3, timestamp, v2);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(networkName)) goto L_2e;
      L_26:
        p1.A(p2, 4, bw5.a, networkName);
      L_2e:
        p1.U(p2, 5, mediatorName);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3b;
      L_3b:
        if (if-eqz(adFormat)) goto L_47;
      L_3f:
        p1.A(p2, 6, bw5.a, adFormat);
      L_47:
        p1.A(p2, 7, bw5.a, placement);
        p1.U(p2, 8, adUnitId);
        p1.A(p2, 9, bw5.a, impressionId);
        p1.U(p2, 10, appUserID);
        p1.U(p2, 11, appSessionID);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_72;
      L_72:
        if (if-eqz(captureMethod)) goto L_7d;
      L_76:
        p1.A(p2, 12, bw5.a, captureMethod);
      L_7d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_84;
      L_84:
        if (if-eqz(revenueMicros)) goto L_91;
      L_88:
        p1.A(p2, 13, uj3.a, revenueMicros);
      L_91:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_98;
      L_98:
        if (if-eqz(currency)) goto L_a3;
      L_9c:
        p1.A(p2, 14, bw5.a, currency);
      L_a3:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_aa;
      L_aa:
        if (if-eqz(precision)) goto L_b5;
      L_ae:
        p1.A(p2, 15, bw5.a, precision);
      L_b5:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_bc;
      L_bc:
        if (if-eqz(mediatorErrorCode)) goto L_c9;
      L_c0:
        p1.A(p2, 16, cq2.a, mediatorErrorCode);
      L_c9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_d0;
      L_d0:
        if (if-eqz(rewardVerificationEnabled)) goto L_dd;
      L_d4:
        p1.A(p2, 17, z30.a, rewardVerificationEnabled);
      L_dd:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_e4;
      L_e4:
        if (if-eqz(rewardType)) goto L_ef;
      L_e8:
        p1.A(p2, 18, bw5.a, rewardType);
      L_ef:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_f6;
      L_f6:
        if (if-eqz(rewardVirtualCurrencyCode)) goto L_101;
      L_fa:
        p1.A(p2, 19, bw5.a, rewardVirtualCurrencyCode);
      L_101:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_108;
      L_108:
        if (if-eqz(rewardVirtualCurrencyAmount)) goto L_115;
      L_10c:
        p1.A(p2, 20, cq2.a, rewardVirtualCurrencyAmount);
      L_115:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_11c;
      L_11c:
        if (if-eqz(rewardEntitlementId)) goto L_127;
      L_120:
        p1.A(p2, 21, bw5.a, rewardEntitlementId);
      L_127:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_12e;
      L_12e:
        if (if-eqz(rewardFailureReason)) goto L_139;
      L_132:
        p1.A(p2, 22, bw5.a, rewardFailureReason);
      L_139:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component10() {
        return impressionId;
    }

    public final String component11() {
        return appUserID;
    }

    public final String component12() {
        return appSessionID;
    }

    public final String component13() {
        return captureMethod;
    }

    public final Long component14() {
        return revenueMicros;
    }

    public final String component15() {
        return currency;
    }

    public final String component16() {
        return precision;
    }

    public final Integer component17() {
        return mediatorErrorCode;
    }

    public final Boolean component18() {
        return rewardVerificationEnabled;
    }

    public final String component19() {
        return rewardType;
    }

    public final int component2() {
        return version;
    }

    public final String component20() {
        return rewardVirtualCurrencyCode;
    }

    public final Integer component21() {
        return rewardVirtualCurrencyAmount;
    }

    public final String component22() {
        return rewardEntitlementId;
    }

    public final String component23() {
        return rewardFailureReason;
    }

    public final String component3() {
        return type;
    }

    public final long component4() {
        return timestamp;
    }

    public final String component5() {
        return networkName;
    }

    public final String component6() {
        return mediatorName;
    }

    public final String component7() {
        return adFormat;
    }

    public final String component8() {
        return placement;
    }

    public final String component9() {
        return adUnitId;
    }

    public final BackendEvent$Ad copy(String p0, int p1, String p2, long p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, Long p13, String p14, String p15, Integer p16, Boolean p17, String p18, String p19, Integer p20, String p21, String p22) {
        g.A(p0, p2, p5, p8, p10);
        p11.getClass();
        new BackendEvent$Ad(p0, p1, p2, p3, v5, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return new BackendEvent$Ad(..);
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
        if (if-eq(version, version)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        if (if-eqz(Intrinsics.c(..))) goto L_32;
        return 0;
      L_32:
        Intrinsics.c(networkName, networkName);
        if (if-nez(Intrinsics.c(..))) goto L_3d;
        return 0;
      L_3d:
        Intrinsics.c(mediatorName, mediatorName);
        if (if-nez(Intrinsics.c(..))) goto L_48;
        return 0;
      L_48:
        Intrinsics.c(adFormat, adFormat);
        if (if-nez(Intrinsics.c(..))) goto L_53;
        return 0;
      L_53:
        Intrinsics.c(placement, placement);
        if (if-nez(Intrinsics.c(..))) goto L_5e;
        return 0;
      L_5e:
        Intrinsics.c(adUnitId, adUnitId);
        if (if-nez(Intrinsics.c(..))) goto L_69;
        return 0;
      L_69:
        Intrinsics.c(impressionId, impressionId);
        if (if-nez(Intrinsics.c(..))) goto L_74;
        return 0;
      L_74:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_7f;
        return 0;
      L_7f:
        Intrinsics.c(appSessionID, appSessionID);
        if (if-nez(Intrinsics.c(..))) goto L_8a;
        return 0;
      L_8a:
        Intrinsics.c(captureMethod, captureMethod);
        if (if-nez(Intrinsics.c(..))) goto L_95;
        return 0;
      L_95:
        Intrinsics.c(revenueMicros, revenueMicros);
        if (if-nez(Intrinsics.c(..))) goto L_a0;
        return 0;
      L_a0:
        Intrinsics.c(currency, currency);
        if (if-nez(Intrinsics.c(..))) goto L_ab;
        return 0;
      L_ab:
        Intrinsics.c(precision, precision);
        if (if-nez(Intrinsics.c(..))) goto L_b6;
        return 0;
      L_b6:
        Intrinsics.c(mediatorErrorCode, mediatorErrorCode);
        if (if-nez(Intrinsics.c(..))) goto L_c1;
        return 0;
      L_c1:
        Intrinsics.c(rewardVerificationEnabled, rewardVerificationEnabled);
        if (if-nez(Intrinsics.c(..))) goto L_cc;
        return 0;
      L_cc:
        Intrinsics.c(rewardType, rewardType);
        if (if-nez(Intrinsics.c(..))) goto L_d7;
        return 0;
      L_d7:
        Intrinsics.c(rewardVirtualCurrencyCode, rewardVirtualCurrencyCode);
        if (if-nez(Intrinsics.c(..))) goto L_e2;
        return 0;
      L_e2:
        Intrinsics.c(rewardVirtualCurrencyAmount, rewardVirtualCurrencyAmount);
        if (if-nez(Intrinsics.c(..))) goto L_ed;
        return 0;
      L_ed:
        Intrinsics.c(rewardEntitlementId, rewardEntitlementId);
        if (if-nez(Intrinsics.c(..))) goto L_f8;
        return 0;
      L_f8:
        Intrinsics.c(rewardFailureReason, rewardFailureReason);
        if (if-nez(Intrinsics.c(..))) goto L_103;
        return 0;
      L_103:
        return 1;
    }

    public final String getAdFormat() {
        return adFormat;
    }

    public final String getAdUnitId() {
        return adUnitId;
    }

    public final String getAppSessionID() {
        return appSessionID;
    }

    public final String getAppUserID() {
        return appUserID;
    }

    public final String getCaptureMethod() {
        return captureMethod;
    }

    public final String getCurrency() {
        return currency;
    }

    public final String getId() {
        return id;
    }

    public final String getImpressionId() {
        return impressionId;
    }

    public final Integer getMediatorErrorCode() {
        return mediatorErrorCode;
    }

    public final String getMediatorName() {
        return mediatorName;
    }

    public final String getNetworkName() {
        return networkName;
    }

    public final String getPlacement() {
        return placement;
    }

    public final String getPrecision() {
        return precision;
    }

    public final Long getRevenueMicros() {
        return revenueMicros;
    }

    public final String getRewardEntitlementId() {
        return rewardEntitlementId;
    }

    public final String getRewardFailureReason() {
        return rewardFailureReason;
    }

    public final String getRewardType() {
        return rewardType;
    }

    public final Boolean getRewardVerificationEnabled() {
        return rewardVerificationEnabled;
    }

    public final Integer getRewardVirtualCurrencyAmount() {
        return rewardVirtualCurrencyAmount;
    }

    public final String getRewardVirtualCurrencyCode() {
        return rewardVirtualCurrencyCode;
    }

    public final long getTimestamp() {
        return timestamp;
    }

    public final String getType() {
        return type;
    }

    public final int getVersion() {
        return version;
    }

    public int hashCode() {
        id.hashCode();
        sx2.a(version, String.hashCode(..), 31);
        xp5.f(sx2.a(..), type, 31);
        sx2.b(xp5.f(..), 31, timestamp, v3);
        if (if-nez(networkName)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        xp5.f(sx2.b(..), mediatorName, 31);
        if (if-nez(adFormat)) goto L_34;
      L_34:
        0.hashCode();
      L_38:
        if (if-nez(placement)) goto L_40;
      L_40:
        0.hashCode();
      L_44:
        xp5.f(xp5.f(..), adUnitId, 31);
        if (if-nez(impressionId)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        xp5.f(xp5.f(..), appUserID, 31);
        xp5.f(xp5.f(..), appSessionID, 31);
        if (if-nez(captureMethod)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(revenueMicros)) goto L_76;
      L_76:
        0.hashCode();
      L_7a:
        if (if-nez(currency)) goto L_82;
      L_82:
        0.hashCode();
      L_86:
        if (if-nez(precision)) goto L_8e;
      L_8e:
        0.hashCode();
      L_92:
        if (if-nez(mediatorErrorCode)) goto L_9a;
      L_9a:
        0.hashCode();
      L_9e:
        if (if-nez(rewardVerificationEnabled)) goto L_a6;
      L_a6:
        0.hashCode();
      L_aa:
        if (if-nez(rewardType)) goto L_b2;
      L_b2:
        0.hashCode();
      L_b6:
        if (if-nez(rewardVirtualCurrencyCode)) goto L_be;
      L_be:
        0.hashCode();
      L_c2:
        if (if-nez(rewardVirtualCurrencyAmount)) goto L_ca;
      L_ca:
        0.hashCode();
      L_ce:
        if (if-nez(rewardEntitlementId)) goto L_d6;
      L_d6:
        0.hashCode();
      L_da:
        if (if-nez(rewardFailureReason)) goto L_e1;
      L_e1:
        rewardFailureReason.hashCode();
      L_e5:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("Ad(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(timestamp, v2);
        new StringBuilder(..).append(", networkName=");
        new StringBuilder(..).append(networkName);
        new StringBuilder(..).append(", mediatorName=");
        new StringBuilder(..).append(mediatorName);
        new StringBuilder(..).append(", adFormat=");
        new StringBuilder(..).append(adFormat);
        new StringBuilder(..).append(", placement=");
        new StringBuilder(..).append(placement);
        new StringBuilder(..).append(", adUnitId=");
        new StringBuilder(..).append(adUnitId);
        new StringBuilder(..).append(", impressionId=");
        new StringBuilder(..).append(impressionId);
        new StringBuilder(..).append(", appUserID=");
        new StringBuilder(..).append(appUserID);
        new StringBuilder(..).append(", appSessionID=");
        new StringBuilder(..).append(appSessionID);
        new StringBuilder(..).append(", captureMethod=");
        new StringBuilder(..).append(captureMethod);
        new StringBuilder(..).append(", revenueMicros=");
        new StringBuilder(..).append(revenueMicros);
        new StringBuilder(..).append(", currency=");
        new StringBuilder(..).append(currency);
        new StringBuilder(..).append(", precision=");
        new StringBuilder(..).append(precision);
        new StringBuilder(..).append(", mediatorErrorCode=");
        new StringBuilder(..).append(mediatorErrorCode);
        new StringBuilder(..).append(", rewardVerificationEnabled=");
        new StringBuilder(..).append(rewardVerificationEnabled);
        new StringBuilder(..).append(", rewardType=");
        new StringBuilder(..).append(rewardType);
        new StringBuilder(..).append(", rewardVirtualCurrencyCode=");
        new StringBuilder(..).append(rewardVirtualCurrencyCode);
        new StringBuilder(..).append(", rewardVirtualCurrencyAmount=");
        new StringBuilder(..).append(rewardVirtualCurrencyAmount);
        new StringBuilder(..).append(", rewardEntitlementId=");
        new StringBuilder(..).append(rewardEntitlementId);
        new StringBuilder(..).append(", rewardFailureReason=");
        sx2.r(new StringBuilder(..), rewardFailureReason, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Ad$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Ad$$serializer {
    public static final BackendEvent$Ad$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$Ad$$serializer();
        INSTANCE = new BackendEvent$Ad$$serializer(..);
        new PluginGeneratedSerialDescriptor("ad", new BackendEvent$Ad$$serializer(..), 23);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("version", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("timestamp_ms", 0);
        PluginGeneratedSerialDescriptor.j("network_name", 1);
        PluginGeneratedSerialDescriptor.j("mediator_name", 0);
        PluginGeneratedSerialDescriptor.j("ad_format", 1);
        PluginGeneratedSerialDescriptor.j("placement", 0);
        PluginGeneratedSerialDescriptor.j("ad_unit_id", 0);
        PluginGeneratedSerialDescriptor.j("impression_id", 0);
        PluginGeneratedSerialDescriptor.j("app_user_id", 0);
        PluginGeneratedSerialDescriptor.j("app_session_id", 0);
        PluginGeneratedSerialDescriptor.j("capture_method", 1);
        PluginGeneratedSerialDescriptor.j("revenue_micros", 1);
        PluginGeneratedSerialDescriptor.j("currency", 1);
        PluginGeneratedSerialDescriptor.j("precision", 1);
        PluginGeneratedSerialDescriptor.j("mediator_error_code", 1);
        PluginGeneratedSerialDescriptor.j("reward_verification_enabled", 1);
        PluginGeneratedSerialDescriptor.j("reward_type", 1);
        PluginGeneratedSerialDescriptor.j("reward_virtual_currency_code", 1);
        PluginGeneratedSerialDescriptor.j("reward_virtual_currency_amount", 1);
        PluginGeneratedSerialDescriptor.j("reward_entitlement_id", 1);
        PluginGeneratedSerialDescriptor.j("reward_failure_reason", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$Ad$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(uj3.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(z30.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 23;
    }

    public BackendEvent$Ad deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$Ad$$serializer.getDescriptor();
        p0.a(BackendEvent$Ad$$serializer.getDescriptor(..));
      L_35:
        if (if-eqz(1)) goto L_1fd;
        Decoder.a(..).u(BackendEvent$Ad$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 22, bw5.a, 0);
      L_53:
      L_54:
      L_56:
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 21, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 20, cq2.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 19, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 18, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 17, z30.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 16, cq2.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 15, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 14, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 13, uj3.a, 0);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 12, bw5.a, 0);
        Decoder.a(..).r(BackendEvent$Ad$$serializer.getDescriptor(..), 11);
        Decoder.a(..).r(BackendEvent$Ad$$serializer.getDescriptor(..), 10);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 9, bw5.a, 10);
      L_141:
      L_143:
        Decoder.a(..).r(BackendEvent$Ad$$serializer.getDescriptor(..), 8);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 7, bw5.a, 12);
      L_16b:
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 6, bw5.a, 0);
      L_184:
        Decoder.a(..).r(BackendEvent$Ad$$serializer.getDescriptor(..), 5);
        Decoder.a(..).a0(BackendEvent$Ad$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).i(BackendEvent$Ad$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(BackendEvent$Ad$$serializer.getDescriptor(..), 2);
        Decoder.a(..).n(BackendEvent$Ad$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$Ad$$serializer.getDescriptor(..), 0);
      L_1fd:
        Decoder.a(..).b(BackendEvent$Ad$$serializer.getDescriptor(..));
        new BackendEvent$Ad(0, kp0.r(..), kp0.n(..), kp0.r(..), kp0.i(..), kp0.a0(..), kp0.a0(..), kp0.r(..), kp0.a0(..), 0, kp0.r(..), 1, kp0.r(..), kp0.r(..), kp0.a0(..));
        return new BackendEvent$Ad(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$Ad$$serializer.deserialize(p0);
        return BackendEvent$Ad$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$Ad$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$Ad p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$Ad$$serializer.getDescriptor();
        p0.a(BackendEvent$Ad$$serializer.getDescriptor(..));
        BackendEvent$Ad.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$Ad$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$Ad$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$Ad$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Ad$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Ad$Companion {
    private BackendEvent$Ad$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Ad$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Ad$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$Ad$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Checkpoint
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Checkpoint extends BackendEvent {
    public static final BackendEvent$Checkpoint$Companion Companion;
    private final String appSessionID;
    private final String appUserID;
    private final String id;
    private final String identifier;
    private final long timestamp;
    private final String type;
    private final int version;

    static <clinit>() {
        new BackendEvent$Checkpoint$Companion(0);
        Companion = new BackendEvent$Checkpoint$Companion(..);
        return;
    }

    public BackendEvent$Checkpoint(int p0, String p1, int p2, String p3, String p4, String p5, String p6, long p7, ih5 p8) {
        if (if-ne(127, v0)) goto L_18;
        new BackendEvent(p0, p8);
        id = p1;
        version = p2;
        type = p3;
        identifier = p4;
        appUserID = p5;
        appSessionID = p6;
        timestamp = p7;
        return;
      L_18:
        BackendEvent$Checkpoint$$serializer.getDescriptor();
        de4.H(p0, 127, BackendEvent$Checkpoint$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendEvent$Checkpoint(String p0, int p1, String p2, String p3, String p4, String p5, long p6) {
        g.A(p0, p2, p3, p4, p5);
        new BackendEvent(0);
        id = p0;
        version = p1;
        type = p2;
        identifier = p3;
        appUserID = p4;
        appSessionID = p5;
        timestamp = p6;
        return;
    }

    public static BackendEvent$Checkpoint copy$default(BackendEvent$Checkpoint p0, String p1, int p2, String p3, String p4, String p5, String p6, long p7, int p8, Object p9) {
        if (if-eqz(p9)) goto L_6;
      L_6:
        if (if-eqz(p9)) goto L_c;
      L_c:
        if (if-eqz(p9)) goto L_12;
      L_12:
        if (if-eqz(p9)) goto L_18;
      L_18:
        if (if-eqz(p9)) goto L_1e;
      L_1e:
        if (if-eqz(p9)) goto L_24;
      L_24:
        if (if-eqz(p8)) goto L_2a;
      L_2a:
        p0.copy(id, version, type, identifier, appUserID, appSessionID, timestamp, p9);
        return BackendEvent$Checkpoint.copy(..);
    }

    public static void getAppSessionID$annotations() {
        return;
    }

    public static void getAppUserID$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$Checkpoint p0, lp0 p1, SerialDescriptor p2) {
        BackendEvent.write$Self(p0, p1, p2);
        p1.U(p2, 0, id);
        p1.N(1, version, p2);
        p1.U(p2, 2, type);
        p1.U(p2, 3, identifier);
        p1.U(p2, 4, appUserID);
        p1.U(p2, 5, appSessionID);
        p1.f0(p2, 6, timestamp, v2);
        return;
    }

    public final String component1() {
        return id;
    }

    public final int component2() {
        return version;
    }

    public final String component3() {
        return type;
    }

    public final String component4() {
        return identifier;
    }

    public final String component5() {
        return appUserID;
    }

    public final String component6() {
        return appSessionID;
    }

    public final long component7() {
        return timestamp;
    }

    public final BackendEvent$Checkpoint copy(String p0, int p1, String p2, String p3, String p4, String p5, long p6) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        new BackendEvent$Checkpoint(p0, p1, p2, p3, p4, p5, p6, v8);
        return new BackendEvent$Checkpoint(..);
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
        if (if-eq(version, version)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(identifier, identifier);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(appSessionID, appSessionID);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        if (if-eqz(timestamp)) goto L_53;
        return 0;
      L_53:
        return 1;
    }

    public final String getAppSessionID() {
        return appSessionID;
    }

    public final String getAppUserID() {
        return appUserID;
    }

    public final String getId() {
        return id;
    }

    public final String getIdentifier() {
        return identifier;
    }

    public final long getTimestamp() {
        return timestamp;
    }

    public final String getType() {
        return type;
    }

    public final int getVersion() {
        return version;
    }

    public int hashCode() {
        id.hashCode();
        sx2.a(version, String.hashCode(..), 31);
        xp5.f(sx2.a(..), type, 31);
        xp5.f(xp5.f(..), identifier, 31);
        xp5.f(xp5.f(..), appUserID, 31);
        xp5.f(xp5.f(..), appSessionID, 31);
        Long.hashCode(timestamp, appSessionID);
        return Long.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Checkpoint(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", identifier=");
        new StringBuilder(..).append(identifier);
        new StringBuilder(..).append(", appUserID=");
        new StringBuilder(..).append(appUserID);
        new StringBuilder(..).append(", appSessionID=");
        new StringBuilder(..).append(appSessionID);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(timestamp, v2);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Checkpoint$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Checkpoint$$serializer {
    public static final BackendEvent$Checkpoint$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$Checkpoint$$serializer();
        INSTANCE = new BackendEvent$Checkpoint$$serializer(..);
        new PluginGeneratedSerialDescriptor("checkpoint", new BackendEvent$Checkpoint$$serializer(..), 7);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("version", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("identifier", 0);
        PluginGeneratedSerialDescriptor.j("app_user_id", 0);
        PluginGeneratedSerialDescriptor.j("app_session_id", 0);
        PluginGeneratedSerialDescriptor.j("timestamp", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$Checkpoint$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 7;
    }

    public BackendEvent$Checkpoint deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$Checkpoint$$serializer.getDescriptor();
        p0.a(BackendEvent$Checkpoint$$serializer.getDescriptor(..));
      L_1b:
        if (if-eqz(1)) goto L_60;
        Decoder.a(..).u(BackendEvent$Checkpoint$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).i(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 6);
        Decoder.a(..).r(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 5);
        Decoder.a(..).r(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 4);
        Decoder.a(..).r(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 2);
        Decoder.a(..).n(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$Checkpoint$$serializer.getDescriptor(..), 0);
      L_60:
        Decoder.a(..).b(BackendEvent$Checkpoint$$serializer.getDescriptor(..));
        new BackendEvent$Checkpoint(0, kp0.r(..), kp0.n(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.i(..), v16, 0);
        return new BackendEvent$Checkpoint(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$Checkpoint$$serializer.deserialize(p0);
        return BackendEvent$Checkpoint$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$Checkpoint$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$Checkpoint p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$Checkpoint$$serializer.getDescriptor();
        p0.a(BackendEvent$Checkpoint$$serializer.getDescriptor(..));
        BackendEvent$Checkpoint.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$Checkpoint$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$Checkpoint$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$Checkpoint$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Checkpoint$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Checkpoint$Companion {
    private BackendEvent$Checkpoint$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Checkpoint$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Checkpoint$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$Checkpoint$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Companion {
    private BackendEvent$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        BackendEvent.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        BackendEvent$Companion.get$cachedSerializer();
        return BackendEvent$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Companion$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class BackendEvent$Companion$1 extends Lambda {
    public static final BackendEvent$Companion$1 INSTANCE;

    static <clinit>() {
        new BackendEvent$Companion$1();
        INSTANCE = new BackendEvent$Companion$1(..);
        return;
    }

    public BackendEvent$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BackendEvent$Companion$1.invoke();
        return BackendEvent$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        f35.a.getOrCreateKotlinClass(BackendEvent.class);
        f35.a.getOrCreateKotlinClass(BackendEvent$Ad.class);
        f35.a.getOrCreateKotlinClass(BackendEvent$Checkpoint.class);
        f35.a.getOrCreateKotlinClass(BackendEvent$CustomPaywall.class);
        f35.a.getOrCreateKotlinClass(BackendEvent$CustomerCenter.class);
        f35.a.getOrCreateKotlinClass(BackendEvent$Paywalls.class);
        f35.a.getOrCreateKotlinClass(BackendEvent$Workflows.class);
        new ke5("com.revenuecat.purchases.common.events.BackendEvent", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 4);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomPaywall
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomPaywall extends BackendEvent {
    public static final BackendEvent$CustomPaywall$Companion Companion;
    private final String appSessionID;
    private final String appUserID;
    private final String id;
    private final String offeringID;
    private final String paywallID;
    private final BackendEvent$CustomPaywallPresentedOfferingContextData presentedOfferingContext;
    private final long timestamp;
    private final String type;
    private final int version;

    static <clinit>() {
        new BackendEvent$CustomPaywall$Companion(0);
        Companion = new BackendEvent$CustomPaywall$Companion(..);
        return;
    }

    public BackendEvent$CustomPaywall(int p0, String p1, int p2, String p3, String p4, String p5, long p6, String p7, String p8, BackendEvent$CustomPaywallPresentedOfferingContextData p9, ih5 p10) {
        if (if-ne(47, v0)) goto L_39;
        new BackendEvent(p0, p10);
        id = p1;
        version = p2;
        type = p3;
        appUserID = p4;
        if (if-nez(p1)) goto L_19;
        appSessionID = 0;
      L_19:
        appSessionID = p5;
      L_1b:
        timestamp = p6;
        if (if-nez(p1)) goto L_24;
        paywallID = 0;
      L_24:
        paywallID = p7;
      L_26:
        if (if-nez(p1)) goto L_2d;
        offeringID = 0;
      L_2d:
        offeringID = p8;
      L_2f:
        if (if-nez(p0)) goto L_36;
        presentedOfferingContext = 0;
        return;
      L_36:
        presentedOfferingContext = p9;
        return;
      L_39:
        BackendEvent$CustomPaywall$$serializer.getDescriptor();
        de4.H(p0, 47, BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendEvent$CustomPaywall(String p0, int p1, String p2, String p3, String p4, long p5, String p6, String p7, BackendEvent$CustomPaywallPresentedOfferingContextData p8) {
        xp5.w(p0, p2, p3);
        new BackendEvent(0);
        id = p0;
        version = p1;
        type = p2;
        appUserID = p3;
        appSessionID = p4;
        timestamp = p5;
        paywallID = p6;
        offeringID = p7;
        presentedOfferingContext = p8;
        return;
    }

    public BackendEvent$CustomPaywall(String p0, int p1, String p2, String p3, String p4, long p5, String p6, String p7, BackendEvent$CustomPaywallPresentedOfferingContextData p8, int p9, DefaultConstructorMarker p10) {
        if (if-eqz(p10)) goto L_6;
      L_6:
        if (if-eqz(p10)) goto L_b;
      L_b:
        if (if-eqz(p10)) goto L_10;
      L_10:
        if (if-eqz(p9)) goto L_15;
      L_15:
        new BackendEvent$CustomPaywall(p0, p1, p2, p3, 0, p5, v8, 0, 0, 0);
        return;
    }

    public static BackendEvent$CustomPaywall copy$default(BackendEvent$CustomPaywall p0, String p1, int p2, String p3, String p4, String p5, long p6, String p7, String p8, BackendEvent$CustomPaywallPresentedOfferingContextData p9, int p10, Object p11) {
        if (if-eqz(p11)) goto L_6;
      L_6:
        if (if-eqz(p11)) goto L_c;
      L_c:
        if (if-eqz(p11)) goto L_12;
      L_12:
        if (if-eqz(p11)) goto L_18;
      L_18:
        if (if-eqz(p11)) goto L_1e;
      L_1e:
        if (if-eqz(p11)) goto L_24;
      L_24:
        if (if-eqz(p11)) goto L_2a;
      L_2a:
        if (if-eqz(p11)) goto L_30;
      L_30:
        if (if-eqz(p10)) goto L_36;
      L_36:
        p0.copy(id, version, type, appUserID, appSessionID, timestamp, offeringID, paywallID, offeringID, presentedOfferingContext);
        return BackendEvent$CustomPaywall.copy(..);
    }

    public static void getAppSessionID$annotations() {
        return;
    }

    public static void getAppUserID$annotations() {
        return;
    }

    public static void getOfferingID$annotations() {
        return;
    }

    public static void getPaywallID$annotations() {
        return;
    }

    public static void getPresentedOfferingContext$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$CustomPaywall p0, lp0 p1, SerialDescriptor p2) {
        BackendEvent.write$Self(p0, p1, p2);
        p1.U(p2, 0, id);
        p1.N(1, version, p2);
        p1.U(p2, 2, type);
        p1.U(p2, 3, appUserID);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_22;
      L_22:
        if (if-eqz(appSessionID)) goto L_2e;
      L_26:
        p1.A(p2, 4, bw5.a, appSessionID);
      L_2e:
        p1.f0(p2, 5, timestamp, 4);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_3b;
      L_3b:
        if (if-eqz(paywallID)) goto L_47;
      L_3f:
        p1.A(p2, 6, bw5.a, paywallID);
      L_47:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4e;
      L_4e:
        if (if-eqz(offeringID)) goto L_5a;
      L_52:
        p1.A(p2, 7, bw5.a, offeringID);
      L_5a:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_61;
      L_61:
        if (if-eqz(presentedOfferingContext)) goto L_6e;
      L_65:
        p1.A(p2, 8, BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.INSTANCE, presentedOfferingContext);
      L_6e:
        return;
    }

    public final String component1() {
        return id;
    }

    public final int component2() {
        return version;
    }

    public final String component3() {
        return type;
    }

    public final String component4() {
        return appUserID;
    }

    public final String component5() {
        return appSessionID;
    }

    public final long component6() {
        return timestamp;
    }

    public final String component7() {
        return paywallID;
    }

    public final String component8() {
        return offeringID;
    }

    public final BackendEvent$CustomPaywallPresentedOfferingContextData component9() {
        return presentedOfferingContext;
    }

    public final BackendEvent$CustomPaywall copy(String p0, int p1, String p2, String p3, String p4, long p5, String p6, String p7, BackendEvent$CustomPaywallPresentedOfferingContextData p8) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        new BackendEvent$CustomPaywall(p0, p1, p2, p3, p4, p5, v7, p6, p7, p8);
        return new BackendEvent$CustomPaywall(..);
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
        if (if-eq(version, version)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(appSessionID, appSessionID);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        if (if-eqz(Intrinsics.c(..))) goto L_48;
        return 0;
      L_48:
        Intrinsics.c(paywallID, paywallID);
        if (if-nez(Intrinsics.c(..))) goto L_53;
        return 0;
      L_53:
        Intrinsics.c(offeringID, offeringID);
        if (if-nez(Intrinsics.c(..))) goto L_5e;
        return 0;
      L_5e:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_69;
        return 0;
      L_69:
        return 1;
    }

    public final String getAppSessionID() {
        return appSessionID;
    }

    public final String getAppUserID() {
        return appUserID;
    }

    public final String getId() {
        return id;
    }

    public final String getOfferingID() {
        return offeringID;
    }

    public final String getPaywallID() {
        return paywallID;
    }

    public final BackendEvent$CustomPaywallPresentedOfferingContextData getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final long getTimestamp() {
        return timestamp;
    }

    public final String getType() {
        return type;
    }

    public final int getVersion() {
        return version;
    }

    public int hashCode() {
        id.hashCode();
        sx2.a(version, String.hashCode(..), 31);
        xp5.f(sx2.a(..), type, 31);
        xp5.f(xp5.f(..), appUserID, 31);
        if (if-nez(appSessionID)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        sx2.b(xp5.f(..), 31, timestamp, v5);
        if (if-nez(paywallID)) goto L_34;
      L_34:
        0.hashCode();
      L_38:
        if (if-nez(offeringID)) goto L_40;
      L_40:
        0.hashCode();
      L_44:
        if (if-nez(presentedOfferingContext)) goto L_4b;
      L_4b:
        presentedOfferingContext.hashCode();
      L_4f:
        return sx2.b(..);
    }

    public String toString() {
        new StringBuilder("CustomPaywall(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", appUserID=");
        new StringBuilder(..).append(appUserID);
        new StringBuilder(..).append(", appSessionID=");
        new StringBuilder(..).append(appSessionID);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(timestamp, v2);
        new StringBuilder(..).append(", paywallID=");
        new StringBuilder(..).append(paywallID);
        new StringBuilder(..).append(", offeringID=");
        new StringBuilder(..).append(offeringID);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomPaywall$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomPaywall$$serializer {
    public static final BackendEvent$CustomPaywall$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$CustomPaywall$$serializer();
        INSTANCE = new BackendEvent$CustomPaywall$$serializer(..);
        new PluginGeneratedSerialDescriptor("custom_paywall_event", new BackendEvent$CustomPaywall$$serializer(..), 9);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("version", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("app_user_id", 0);
        PluginGeneratedSerialDescriptor.j("app_session_id", 1);
        PluginGeneratedSerialDescriptor.j("timestamp", 0);
        PluginGeneratedSerialDescriptor.j("paywall_id", 1);
        PluginGeneratedSerialDescriptor.j("offering_id", 1);
        PluginGeneratedSerialDescriptor.j("presented_offering_context", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$CustomPaywall$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.INSTANCE);
        return 9;
    }

    public BackendEvent$CustomPaywall deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$CustomPaywall$$serializer.getDescriptor();
        p0.a(BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
      L_1c:
        if (if-eqz(1)) goto L_8b;
        Decoder.a(..).u(BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 8, BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 7, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 6, bw5.a, 0);
        Decoder.a(..).i(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 5);
        Decoder.a(..).a0(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).r(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 2);
        Decoder.a(..).n(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$CustomPaywall$$serializer.getDescriptor(..), 0);
      L_8b:
        Decoder.a(..).b(BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
        new BackendEvent$CustomPaywall(0, kp0.r(..), kp0.n(..), kp0.r(..), kp0.r(..), kp0.a0(..), kp0.i(..), v15, kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new BackendEvent$CustomPaywall(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$CustomPaywall$$serializer.deserialize(p0);
        return BackendEvent$CustomPaywall$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$CustomPaywall$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$CustomPaywall p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$CustomPaywall$$serializer.getDescriptor();
        p0.a(BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
        BackendEvent$CustomPaywall.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$CustomPaywall$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$CustomPaywall$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomPaywall$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomPaywall$Companion {
    private BackendEvent$CustomPaywall$Companion() {
        new Object();
        return;
    }

    public BackendEvent$CustomPaywall$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$CustomPaywall$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$CustomPaywall$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomPaywallPresentedOfferingContextData
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomPaywallPresentedOfferingContextData {
    public static final BackendEvent$CustomPaywallPresentedOfferingContextData$Companion Companion;
    private final String placementIdentifier;
    private final Integer targetingRevision;
    private final String targetingRuleId;

    static <clinit>() {
        new BackendEvent$CustomPaywallPresentedOfferingContextData$Companion(0);
        Companion = new BackendEvent$CustomPaywallPresentedOfferingContextData$Companion(..);
        return;
    }

    public BackendEvent$CustomPaywallPresentedOfferingContextData() {
        new BackendEvent$CustomPaywallPresentedOfferingContextData(0, 0, 0, 7, 0);
        return;
    }

    public BackendEvent$CustomPaywallPresentedOfferingContextData(int p0, String p1, Integer p2, String p3, ih5 p4) {
        new Object();
        if (if-nez(p4)) goto L_b;
        placementIdentifier = 0;
      L_b:
        placementIdentifier = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        targetingRevision = 0;
      L_14:
        targetingRevision = p2;
      L_16:
        if (if-nez(p0)) goto L_1d;
        targetingRuleId = 0;
        return;
      L_1d:
        targetingRuleId = p3;
        return;
    }

    public BackendEvent$CustomPaywallPresentedOfferingContextData(String p0, Integer p1, String p2) {
        new Object();
        placementIdentifier = p0;
        targetingRevision = p1;
        targetingRuleId = p2;
        return;
    }

    public BackendEvent$CustomPaywallPresentedOfferingContextData(String p0, Integer p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_b;
      L_b:
        if (if-eqz(p3)) goto L_10;
      L_10:
        new BackendEvent$CustomPaywallPresentedOfferingContextData(0, 0, 0);
        return;
    }

    public static BackendEvent$CustomPaywallPresentedOfferingContextData copy$default(BackendEvent$CustomPaywallPresentedOfferingContextData p0, String p1, Integer p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(placementIdentifier, targetingRevision, targetingRuleId);
        return BackendEvent$CustomPaywallPresentedOfferingContextData.copy(..);
    }

    public static void getPlacementIdentifier$annotations() {
        return;
    }

    public static void getTargetingRevision$annotations() {
        return;
    }

    public static void getTargetingRuleId$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$CustomPaywallPresentedOfferingContextData p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(placementIdentifier)) goto L_13;
      L_b:
        p1.A(p2, 0, bw5.a, placementIdentifier);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(targetingRevision)) goto L_26;
      L_1e:
        p1.A(p2, 1, cq2.a, targetingRevision);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(targetingRuleId)) goto L_39;
      L_31:
        p1.A(p2, 2, bw5.a, targetingRuleId);
      L_39:
        return;
    }

    public final String component1() {
        return placementIdentifier;
    }

    public final Integer component2() {
        return targetingRevision;
    }

    public final String component3() {
        return targetingRuleId;
    }

    public final BackendEvent$CustomPaywallPresentedOfferingContextData copy(String p0, Integer p1, String p2) {
        new BackendEvent$CustomPaywallPresentedOfferingContextData(p0, p1, p2);
        return new BackendEvent$CustomPaywallPresentedOfferingContextData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(placementIdentifier, placementIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(targetingRevision, targetingRevision);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(targetingRuleId, targetingRuleId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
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
        if (if-nez(placementIdentifier)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(targetingRevision)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(targetingRuleId)) goto L_1f;
      L_1f:
        targetingRuleId.hashCode();
      L_23:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomPaywallPresentedOfferingContextData(placementIdentifier=");
        new StringBuilder(..).append(placementIdentifier);
        new StringBuilder(..).append(", targetingRevision=");
        new StringBuilder(..).append(targetingRevision);
        new StringBuilder(..).append(", targetingRuleId=");
        sx2.r(new StringBuilder(..), targetingRuleId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer {
    public static final BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer();
        INSTANCE = new BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.events.BackendEvent.CustomPaywallPresentedOfferingContextData", new BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("placement_identifier", 1);
        PluginGeneratedSerialDescriptor.j("targeting_revision", 1);
        PluginGeneratedSerialDescriptor.j("targeting_rule_id", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(bw5.a);
        return 3;
    }

    public BackendEvent$CustomPaywallPresentedOfferingContextData deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor();
        p0.a(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_4d;
        Decoder.a(..).u(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_4b;
        if (if-eqz(kp0.u(..))) goto L_3f;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..), 2, bw5.a, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).a0(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..), 1, cq2.a, 0);
      L_3f:
        Decoder.a(..).a0(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_4b:
      L_4d:
        Decoder.a(..).b(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..));
        new BackendEvent$CustomPaywallPresentedOfferingContextData(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new BackendEvent$CustomPaywallPresentedOfferingContextData(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.deserialize(p0);
        return BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$CustomPaywallPresentedOfferingContextData p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor();
        p0.a(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..));
        BackendEvent$CustomPaywallPresentedOfferingContextData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomPaywallPresentedOfferingContextData$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomPaywallPresentedOfferingContextData$Companion {
    private BackendEvent$CustomPaywallPresentedOfferingContextData$Companion() {
        new Object();
        return;
    }

    public BackendEvent$CustomPaywallPresentedOfferingContextData$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$CustomPaywallPresentedOfferingContextData$Companion();
        return;
    }

    public final BackendEvent$CustomPaywallPresentedOfferingContextData from(String p0, Integer p1, String p2) {
        if (if-nez(p0)) goto L_8;
        if (if-nez(p1)) goto L_8;
        if (if-nez(p2)) goto L_8;
        return 0;
      L_8:
        new BackendEvent$CustomPaywallPresentedOfferingContextData(p0, p1, p2);
        return new BackendEvent$CustomPaywallPresentedOfferingContextData(..);
    }

    public final KSerializer serializer() {
        return BackendEvent$CustomPaywallPresentedOfferingContextData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomerCenter
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomerCenter extends BackendEvent {
    private static final KSerializer[] $childSerializers;
    public static final BackendEvent$CustomerCenter$Companion Companion;
    private final String appSessionID;
    private final String appUserID;
    private final boolean darkMode;
    private final CustomerCenterDisplayMode displayMode;
    private final String id;
    private final String locale;
    private final CustomerCenterConfigData$HelpPath$PathType path;
    private final int revisionID;
    private final String surveyOptionID;
    private final long timestamp;
    private final CustomerCenterEventType type;
    private final String url;

    static <clinit>() {
        new BackendEvent$CustomerCenter$Companion(0);
        Companion = new BackendEvent$CustomerCenter$Companion(..);
        CustomerCenterEventType.Companion.serializer();
        CustomerCenterDisplayMode.Companion.serializer();
        CustomerCenterConfigData$HelpPath$PathType$Companion.serializer();
        $childSerializers = 12;
        return;
    }

    public BackendEvent$CustomerCenter(int p0, String p1, int p2, CustomerCenterEventType p3, String p4, String p5, long p6, boolean p7, String p8, CustomerCenterDisplayMode p9, CustomerCenterConfigData$HelpPath$PathType p10, String p11, String p12, ih5 p13) {
        if (if-ne(4095, v0)) goto L_26;
        new BackendEvent(p0, p13);
        id = p1;
        revisionID = p2;
        type = p3;
        appUserID = p4;
        appSessionID = p5;
        timestamp = p6;
        darkMode = p7;
        locale = p8;
        displayMode = p9;
        path = p10;
        url = p11;
        surveyOptionID = p12;
        return;
      L_26:
        BackendEvent$CustomerCenter$$serializer.getDescriptor();
        de4.H(p12, 4095, BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendEvent$CustomerCenter(String p0, int p1, CustomerCenterEventType p2, String p3, String p4, long p5, boolean p6, String p7, CustomerCenterDisplayMode p8, CustomerCenterConfigData$HelpPath$PathType p9, String p10, String p11) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p7.getClass();
        p8.getClass();
        new BackendEvent(0);
        id = p0;
        revisionID = p1;
        type = p2;
        appUserID = p3;
        appSessionID = p4;
        timestamp = p5;
        darkMode = p6;
        locale = p7;
        displayMode = p8;
        path = p9;
        url = p10;
        surveyOptionID = p11;
        return;
    }

    public static final KSerializer[] access$get$childSerializers$cp() {
        return BackendEvent$CustomerCenter.$childSerializers;
    }

    public static BackendEvent$CustomerCenter copy$default(BackendEvent$CustomerCenter p0, String p1, int p2, CustomerCenterEventType p3, String p4, String p5, long p6, boolean p7, String p8, CustomerCenterDisplayMode p9, CustomerCenterConfigData$HelpPath$PathType p10, String p11, String p12, int p13, Object p14) {
        if (if-eqz(v1)) goto L_8;
      L_8:
        if (if-eqz(v1)) goto L_f;
      L_f:
      L_10:
        if (if-eqz(v2)) goto L_17;
      L_17:
      L_18:
        if (if-eqz(v3)) goto L_1f;
      L_1f:
      L_21:
        if (if-eqz(v4)) goto L_28;
      L_28:
      L_2a:
        if (if-eqz(v5)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(v7)) goto L_3a;
      L_3a:
      L_3c:
        if (if-eqz(v8)) goto L_43;
      L_43:
      L_45:
        if (if-eqz(v9)) goto L_4c;
      L_4c:
      L_4e:
        if (if-eqz(v10)) goto L_55;
      L_55:
      L_57:
        if (if-eqz(v11)) goto L_5e;
      L_5e:
      L_60:
        if (if-eqz(p13)) goto L_7f;
      L_68:
      L_7f:
      L_82:
        p0.copy(id, p2, p3, p4, p5, p6, p8, p7, p8, p9, p10, p11, p10);
        return BackendEvent$CustomerCenter.copy(..);
    }

    public static void getAppSessionID$annotations() {
        return;
    }

    public static void getAppUserID$annotations() {
        return;
    }

    public static void getDarkMode$annotations() {
        return;
    }

    public static void getDisplayMode$annotations() {
        return;
    }

    public static void getRevisionID$annotations() {
        return;
    }

    public static void getSurveyOptionID$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$CustomerCenter p0, lp0 p1, SerialDescriptor p2) {
        BackendEvent.write$Self(p0, p1, p2);
        p1.U(p2, 0, id);
        p1.N(1, revisionID, p2);
        p1.V(p2, 2, revisionID, type);
        p1.U(p2, 3, appUserID);
        p1.U(p2, 4, appSessionID);
        p1.f0(p2, 5, timestamp, type);
        p1.T(p2, 6, darkMode);
        p1.U(p2, 7, locale);
        p1.V(p2, 8, locale, displayMode);
        p1.A(p2, 9, BackendEvent$CustomerCenter.$childSerializers, path);
        p1.A(p2, 10, bw5.a, url);
        p1.A(p2, 11, bw5.a, surveyOptionID);
        return;
    }

    public final String component1() {
        return id;
    }

    public final CustomerCenterConfigData$HelpPath$PathType component10() {
        return path;
    }

    public final String component11() {
        return url;
    }

    public final String component12() {
        return surveyOptionID;
    }

    public final int component2() {
        return revisionID;
    }

    public final CustomerCenterEventType component3() {
        return type;
    }

    public final String component4() {
        return appUserID;
    }

    public final String component5() {
        return appSessionID;
    }

    public final long component6() {
        return timestamp;
    }

    public final boolean component7() {
        return darkMode;
    }

    public final String component8() {
        return locale;
    }

    public final CustomerCenterDisplayMode component9() {
        return displayMode;
    }

    public final BackendEvent$CustomerCenter copy(String p0, int p1, CustomerCenterEventType p2, String p3, String p4, long p5, boolean p6, String p7, CustomerCenterDisplayMode p8, CustomerCenterConfigData$HelpPath$PathType p9, String p10, String p11) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p7.getClass();
        p8.getClass();
        new BackendEvent$CustomerCenter(p0, p1, p2, p3, p4, p5, v7, p6, p7, p8, p9, p10, p11);
        return new BackendEvent$CustomerCenter(..);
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
        if (if-eq(revisionID, revisionID)) goto L_1e;
        return 0;
      L_1e:
        if (if-eq(type, type)) goto L_25;
        return 0;
      L_25:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_30;
        return 0;
      L_30:
        Intrinsics.c(appSessionID, appSessionID);
        if (if-nez(Intrinsics.c(..))) goto L_3b;
        return 0;
      L_3b:
        if (if-eqz(Intrinsics.c(..))) goto L_44;
        return 0;
      L_44:
        if (if-eq(darkMode, darkMode)) goto L_4b;
        return 0;
      L_4b:
        Intrinsics.c(locale, locale);
        if (if-nez(Intrinsics.c(..))) goto L_56;
        return 0;
      L_56:
        if (if-eq(displayMode, displayMode)) goto L_5d;
        return 0;
      L_5d:
        if (if-eq(path, path)) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(url, url);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(surveyOptionID, surveyOptionID);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        return 1;
    }

    public final String getAppSessionID() {
        return appSessionID;
    }

    public final String getAppUserID() {
        return appUserID;
    }

    public final boolean getDarkMode() {
        return darkMode;
    }

    public final CustomerCenterDisplayMode getDisplayMode() {
        return displayMode;
    }

    public final String getId() {
        return id;
    }

    public final String getLocale() {
        return locale;
    }

    public final CustomerCenterConfigData$HelpPath$PathType getPath() {
        return path;
    }

    public final int getRevisionID() {
        return revisionID;
    }

    public final String getSurveyOptionID() {
        return surveyOptionID;
    }

    public final long getTimestamp() {
        return timestamp;
    }

    public final CustomerCenterEventType getType() {
        return type;
    }

    public final String getUrl() {
        return url;
    }

    public int hashCode() {
        id.hashCode();
        sx2.a(revisionID, String.hashCode(..), 31);
        type.hashCode();
        xp5.f(Object.hashCode(..), appUserID, 31);
        xp5.f(xp5.f(..), appSessionID, 31);
        sx2.b(xp5.f(..), 31, timestamp, v3);
        xp5.e(sx2.b(..), 31, darkMode);
        xp5.f(xp5.e(..), locale, 31);
        displayMode.hashCode();
        if (if-nez(path)) goto L_44;
      L_44:
        0.hashCode();
      L_48:
        if (if-nez(url)) goto L_50;
      L_50:
        0.hashCode();
      L_54:
        if (if-nez(surveyOptionID)) goto L_5b;
      L_5b:
        surveyOptionID.hashCode();
      L_5f:
        return Object.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenter(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", revisionID=");
        new StringBuilder(..).append(revisionID);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", appUserID=");
        new StringBuilder(..).append(appUserID);
        new StringBuilder(..).append(", appSessionID=");
        new StringBuilder(..).append(appSessionID);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(timestamp, v2);
        new StringBuilder(..).append(", darkMode=");
        new StringBuilder(..).append(darkMode);
        new StringBuilder(..).append(", locale=");
        new StringBuilder(..).append(locale);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(", path=");
        new StringBuilder(..).append(path);
        new StringBuilder(..).append(", url=");
        new StringBuilder(..).append(url);
        new StringBuilder(..).append(", surveyOptionID=");
        sx2.r(new StringBuilder(..), surveyOptionID, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomerCenter$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomerCenter$$serializer {
    public static final BackendEvent$CustomerCenter$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$CustomerCenter$$serializer();
        INSTANCE = new BackendEvent$CustomerCenter$$serializer(..);
        new PluginGeneratedSerialDescriptor("customer_center", new BackendEvent$CustomerCenter$$serializer(..), 12);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("revision_id", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("app_user_id", 0);
        PluginGeneratedSerialDescriptor.j("app_session_id", 0);
        PluginGeneratedSerialDescriptor.j("timestamp", 0);
        PluginGeneratedSerialDescriptor.j("dark_mode", 0);
        PluginGeneratedSerialDescriptor.j("locale", 0);
        PluginGeneratedSerialDescriptor.j("display_mode", 0);
        PluginGeneratedSerialDescriptor.j("path", 0);
        PluginGeneratedSerialDescriptor.j("url", 0);
        PluginGeneratedSerialDescriptor.j("survey_option_id", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$CustomerCenter$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        BackendEvent$CustomerCenter.access$get$childSerializers$cp();
        np3.H(BackendEvent$CustomerCenter.access$get$childSerializers$cp(..));
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 12;
    }

    public BackendEvent$CustomerCenter deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$CustomerCenter$$serializer.getDescriptor();
        p0.a(BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        BackendEvent$CustomerCenter.access$get$childSerializers$cp();
      L_25:
        if (if-eqz(1)) goto L_d9;
        Decoder.a(..).u(BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 11, bw5.a, 0);
      L_41:
        Decoder.a(..).a0(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 10, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 9, 10, 0);
        Decoder.a(..).c0(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 8, 10, 0);
        Decoder.a(..).r(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 7);
        Decoder.a(..).W(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 6);
        Decoder.a(..).i(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 5);
        Decoder.a(..).r(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 4);
        Decoder.a(..).r(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 3);
        Decoder.a(..).c0(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 2, 10, 0);
        Decoder.a(..).n(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$CustomerCenter$$serializer.getDescriptor(..), 0);
      L_d9:
        Decoder.a(..).b(BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        new BackendEvent$CustomerCenter(0, kp0.r(..), kp0.n(..), kp0.c0(..), kp0.r(..), kp0.r(..), kp0.i(..), v16, kp0.W(..), kp0.r(..), kp0.c0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new BackendEvent$CustomerCenter(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$CustomerCenter$$serializer.deserialize(p0);
        return BackendEvent$CustomerCenter$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$CustomerCenter$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$CustomerCenter p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$CustomerCenter$$serializer.getDescriptor();
        p0.a(BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        BackendEvent$CustomerCenter.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$CustomerCenter$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$CustomerCenter$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$CustomerCenter$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$CustomerCenter$Companion {
    private BackendEvent$CustomerCenter$Companion() {
        new Object();
        return;
    }

    public BackendEvent$CustomerCenter$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$CustomerCenter$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$CustomerCenter$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Paywalls
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Paywalls extends BackendEvent {
    public static final BackendEvent$Paywalls$Companion Companion;
    private final String appUserID;
    private final String componentName;
    private final String componentType;
    private final String componentUrl;
    private final String componentValue;
    private final String currentPackageIdentifier;
    private final String currentProductIdentifier;
    private final boolean darkMode;
    private final Integer defaultIndex;
    private final String defaultPackageIdentifier;
    private final String defaultProductIdentifier;
    private final String destinationContextName;
    private final Integer destinationIndex;
    private final String destinationPackageIdentifier;
    private final String destinationProductIdentifier;
    private final String displayMode;
    private final Integer errorCode;
    private final String errorMessage;
    private final String exitOfferType;
    private final String exitOfferingID;
    private final String id;
    private final String localeIdentifier;
    private final String offeringID;
    private final String originContextName;
    private final Integer originIndex;
    private final String originPackageIdentifier;
    private final String originProductIdentifier;
    private final String packageID;
    private final String paywallID;
    private final int paywallRevision;
    private final BackendEvent$PresentedOfferingContextData presentedOfferingContext;
    private final String productID;
    private final String resultingPackageIdentifier;
    private final String resultingProductIdentifier;
    private final String sessionID;
    private final long timestamp;
    private final String type;
    private final int version;
    private final String workflowID;

    static <clinit>() {
        new BackendEvent$Paywalls$Companion(0);
        Companion = new BackendEvent$Paywalls$Companion(..);
        return;
    }

    public BackendEvent$Paywalls(int p0, int p1, String p2, int p3, String p4, String p5, String p6, String p7, String p8, int p9, long p10, String p11, boolean p12, String p13, String p14, BackendEvent$PresentedOfferingContextData p15, String p16, String p17, String p18, String p19, Integer p20, String p21, String p22, String p23, String p24, String p25, Integer p26, Integer p27, String p28, String p29, Integer p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, ih5 p41) {
        if (if-eq(4095, v0)) goto L_4e;
        BackendEvent$Paywalls$$serializer.getDescriptor();
        Object.getClass();
        new ArrayList();
      L_1e:
        if (if-ge(0, 2)) goto L_44;
        if (if-eqz(2)) goto L_41;
      L_2a:
        if (if-ge(0, 32)) goto L_41;
        if (if-eqz(32)) goto L_3c;
        SerialDescriptor.e(32);
        new ArrayList(..).add(SerialDescriptor.e(..));
      L_3c:
      L_41:
      L_44:
        SerialDescriptor.h();
        new MissingFieldException(SerialDescriptor.h(..), new ArrayList(..));
        throw new MissingFieldException(..);
      L_4e:
        new BackendEvent(SerialDescriptor.h(..), p41);
        id = BackendEvent$Paywalls$$serializer.getDescriptor(..);
        version = new ArrayList(..);
        type = 0;
        appUserID = 2;
        sessionID = p6;
        offeringID = p7;
        paywallID = p8;
        paywallRevision = p9;
        timestamp = p10;
        displayMode = p11;
        darkMode = p12;
        localeIdentifier = p13;
        if (if-nez(p13)) goto L_77;
        workflowID = 0;
      L_77:
        workflowID = p14;
      L_7b:
        if (if-nez(p14)) goto L_82;
        presentedOfferingContext = 0;
      L_82:
        presentedOfferingContext = p15;
      L_86:
        if (if-nez(p15)) goto L_8d;
        exitOfferType = 0;
      L_8d:
        exitOfferType = p16;
      L_91:
        if (if-nez(32768)) goto L_9a;
        exitOfferingID = 0;
      L_9a:
        exitOfferingID = p17;
      L_9e:
        if (if-nez(0x10000)) goto L_a6;
        packageID = 0;
      L_a6:
        packageID = p18;
      L_aa:
        if (if-nez(0x20000)) goto L_b2;
        productID = 0;
      L_b2:
        productID = p19;
      L_b6:
        if (if-nez(0x40000)) goto L_be;
        errorCode = 0;
      L_be:
        errorCode = p20;
      L_c2:
        if (if-nez(0x80000)) goto L_ca;
        errorMessage = 0;
      L_ca:
        errorMessage = p21;
      L_ce:
        if (if-nez(0x100000)) goto L_d6;
        componentType = 0;
      L_d6:
        componentType = p22;
      L_da:
        if (if-nez(0x200000)) goto L_e2;
        componentName = 0;
      L_e2:
        componentName = p23;
      L_e6:
        if (if-nez(0x400000)) goto L_ee;
        componentValue = 0;
      L_ee:
        componentValue = p24;
      L_f2:
        if (if-nez(0x800000)) goto L_fa;
        componentUrl = 0;
      L_fa:
        componentUrl = p25;
      L_fe:
        if (if-nez(0x1000000)) goto L_106;
        originIndex = 0;
      L_106:
        originIndex = p26;
      L_10a:
        if (if-nez(0x2000000)) goto L_112;
        destinationIndex = 0;
      L_112:
        destinationIndex = p27;
      L_116:
        if (if-nez(0x4000000)) goto L_11e;
        originContextName = 0;
      L_11e:
        originContextName = p28;
      L_122:
        if (if-nez(0x8000000)) goto L_12a;
        destinationContextName = 0;
      L_12a:
        destinationContextName = p29;
      L_12e:
        if (if-nez(0x10000000)) goto L_136;
        defaultIndex = 0;
      L_136:
        defaultIndex = p30;
      L_13a:
        if (if-nez(0x20000000)) goto L_142;
        originPackageIdentifier = 0;
      L_142:
        originPackageIdentifier = p31;
      L_146:
        if (if-nez(2.0f)) goto L_14e;
        destinationPackageIdentifier = 0;
      L_14e:
        destinationPackageIdentifier = p32;
      L_152:
        if (if-nez(SerialDescriptor.h(..))) goto L_15a;
        defaultPackageIdentifier = 0;
      L_15a:
        defaultPackageIdentifier = p33;
      L_15e:
        if (if-nez(p33)) goto L_165;
        originProductIdentifier = 0;
      L_165:
        originProductIdentifier = p34;
      L_169:
        if (if-nez(p34)) goto L_170;
        destinationProductIdentifier = 0;
      L_170:
        destinationProductIdentifier = p35;
      L_174:
        if (if-nez(p35)) goto L_17b;
        defaultProductIdentifier = 0;
      L_17b:
        defaultProductIdentifier = p36;
      L_17f:
        if (if-nez(p36)) goto L_186;
        currentPackageIdentifier = 0;
      L_186:
        currentPackageIdentifier = p37;
      L_18a:
        if (if-nez(p37)) goto L_191;
        resultingPackageIdentifier = 0;
      L_191:
        resultingPackageIdentifier = p38;
      L_195:
        if (if-nez(p38)) goto L_19c;
        currentProductIdentifier = 0;
      L_19c:
        currentProductIdentifier = p39;
      L_1a0:
        if (if-nez(p39)) goto L_1a7;
        resultingProductIdentifier = 0;
        return;
      L_1a7:
        resultingProductIdentifier = p40;
        return;
    }

    public BackendEvent$Paywalls(String p0, int p1, String p2, String p3, String p4, String p5, String p6, int p7, long p8, String p9, boolean p10, String p11, String p12, BackendEvent$PresentedOfferingContextData p13, String p14, String p15, String p16, String p17, Integer p18, String p19, String p20, String p21, String p22, String p23, Integer p24, Integer p25, String p26, String p27, Integer p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38) {
        g.A(p0, p2, p3, p4, p5);
        p9.getClass();
        p11.getClass();
        new BackendEvent(0);
        id = p0;
        version = p1;
        type = p2;
        appUserID = p3;
        sessionID = p4;
        offeringID = p5;
        paywallID = p6;
        paywallRevision = p7;
        timestamp = p8;
        displayMode = p9;
        darkMode = p10;
        localeIdentifier = p11;
        workflowID = p12;
        presentedOfferingContext = p13;
        exitOfferType = p14;
        exitOfferingID = p15;
        packageID = p16;
        productID = p17;
        errorCode = p18;
        errorMessage = p19;
        componentType = p20;
        componentName = p21;
        componentValue = p22;
        componentUrl = p23;
        originIndex = p24;
        destinationIndex = p25;
        originContextName = p26;
        destinationContextName = p27;
        defaultIndex = p28;
        originPackageIdentifier = p29;
        destinationPackageIdentifier = p30;
        defaultPackageIdentifier = p31;
        originProductIdentifier = p32;
        destinationProductIdentifier = p33;
        defaultProductIdentifier = p34;
        currentPackageIdentifier = p35;
        resultingPackageIdentifier = p36;
        currentProductIdentifier = p37;
        resultingProductIdentifier = p38;
        return;
    }

    public BackendEvent$Paywalls(String p0, int p1, String p2, String p3, String p4, String p5, String p6, int p7, long p8, String p9, boolean p10, String p11, String p12, BackendEvent$PresentedOfferingContextData p13, String p14, String p15, String p16, String p17, Integer p18, String p19, String p20, String p21, String p22, String p23, Integer p24, Integer p25, String p26, String p27, Integer p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, int p39, int p40, DefaultConstructorMarker p41) {
        if (if-eqz(v1)) goto L_a;
      L_a:
      L_c:
        if (if-eqz(v1)) goto L_13;
      L_13:
      L_15:
        if (if-eqz(v1)) goto L_1c;
      L_1c:
      L_1e:
        if (if-eqz(32768)) goto L_27;
      L_27:
      L_29:
        if (if-eqz(0x10000)) goto L_31;
      L_31:
      L_33:
        if (if-eqz(0x20000)) goto L_3b;
      L_3b:
      L_3d:
        if (if-eqz(0x40000)) goto L_45;
      L_45:
      L_47:
        if (if-eqz(0x80000)) goto L_4f;
      L_4f:
      L_51:
        if (if-eqz(0x100000)) goto L_59;
      L_59:
      L_5b:
        if (if-eqz(0x200000)) goto L_63;
      L_63:
      L_65:
        if (if-eqz(0x400000)) goto L_6d;
      L_6d:
      L_6f:
        if (if-eqz(0x800000)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(0x1000000)) goto L_81;
      L_81:
      L_83:
        if (if-eqz(0x2000000)) goto L_8b;
      L_8b:
      L_8d:
        if (if-eqz(0x4000000)) goto L_95;
      L_95:
      L_97:
        if (if-eqz(0x8000000)) goto L_9f;
      L_9f:
      L_a1:
        if (if-eqz(0x10000000)) goto L_a9;
      L_a9:
      L_ab:
        if (if-eqz(0x20000000)) goto L_b3;
      L_b3:
      L_b5:
        if (if-eqz(2.0f)) goto L_bd;
      L_bd:
      L_bf:
        if (if-eqz(p39)) goto L_c7;
      L_c7:
      L_c9:
        if (if-eqz(p39)) goto L_d0;
      L_d0:
      L_d2:
        if (if-eqz(p39)) goto L_d9;
      L_d9:
      L_db:
        if (if-eqz(p39)) goto L_e2;
      L_e2:
      L_e4:
        if (if-eqz(p39)) goto L_eb;
      L_eb:
      L_ed:
        if (if-eqz(p39)) goto L_f4;
      L_f4:
      L_f6:
        if (if-eqz(p39)) goto L_fd;
      L_fd:
      L_ff:
        if (if-eqz(p39)) goto L_120;
      L_105:
      L_120:
      L_123:
        new BackendEvent$Paywalls(p0, p1, p2, p3, p4, p5, p6, p7, p8, v13, p9, p10, p11, p12, p13);
        return;
    }

    public static BackendEvent$Paywalls copy$default(BackendEvent$Paywalls p0, String p1, int p2, String p3, String p4, String p5, String p6, String p7, int p8, long p9, String p10, boolean p11, String p12, String p13, BackendEvent$PresentedOfferingContextData p14, String p15, String p16, String p17, String p18, Integer p19, String p20, String p21, String p22, String p23, String p24, Integer p25, Integer p26, String p27, String p28, Integer p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, int p40, int p41, Object p42) {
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
        if (if-eqz(v12)) goto L_5c;
      L_5c:
      L_5e:
        if (if-eqz(v13)) goto L_65;
      L_65:
      L_67:
        if (if-eqz(v14)) goto L_6e;
      L_6e:
      L_70:
        if (if-eqz(v15)) goto L_77;
      L_77:
      L_79:
        if (if-eqz(p1)) goto L_82;
      L_82:
      L_84:
        if (if-eqz(p14)) goto L_8d;
      L_8d:
      L_8f:
        if (if-eqz(32768)) goto L_99;
      L_99:
      L_9b:
        if (if-eqz(0x10000)) goto L_a6;
      L_a6:
      L_a8:
        if (if-eqz(0x20000)) goto L_b3;
      L_b3:
      L_b5:
        if (if-eqz(0x40000)) goto L_c0;
      L_c0:
      L_c2:
        if (if-eqz(0x80000)) goto L_cd;
      L_cd:
      L_cf:
        if (if-eqz(0x100000)) goto L_da;
      L_da:
      L_dc:
        if (if-eqz(0x200000)) goto L_e7;
      L_e7:
      L_e9:
        if (if-eqz(0x400000)) goto L_f4;
      L_f4:
      L_f6:
        if (if-eqz(0x800000)) goto L_101;
      L_101:
      L_103:
        if (if-eqz(0x1000000)) goto L_10e;
      L_10e:
      L_110:
        if (if-eqz(0x2000000)) goto L_11b;
      L_11b:
      L_11d:
        if (if-eqz(0x4000000)) goto L_128;
      L_128:
      L_12a:
        if (if-eqz(0x8000000)) goto L_135;
      L_135:
      L_137:
        if (if-eqz(0x10000000)) goto L_142;
      L_142:
      L_144:
        if (if-eqz(0x20000000)) goto L_14f;
      L_14f:
      L_151:
        if (if-eqz(2.0f)) goto L_15c;
      L_15c:
      L_15e:
        if (if-eqz(0x80000000)) goto L_169;
      L_169:
      L_16b:
        if (if-eqz(0x80000000)) goto L_174;
      L_174:
      L_176:
        if (if-eqz(0x80000000)) goto L_17f;
      L_17f:
      L_181:
        if (if-eqz(0x80000000)) goto L_18a;
      L_18a:
      L_18c:
        if (if-eqz(0x80000000)) goto L_195;
      L_195:
      L_197:
        if (if-eqz(0x80000000)) goto L_1a0;
      L_1a0:
      L_1a2:
        if (if-eqz(0x80000000)) goto L_1ab;
      L_1ab:
      L_1ad:
        if (if-eqz(0x80000000)) goto L_206;
      L_201:
      L_206:
      L_253:
        p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p24, p10, p11, p12, p13, p1);
        return BackendEvent$Paywalls.copy(..);
    }

    public static void getAppUserID$annotations() {
        return;
    }

    public static void getComponentName$annotations() {
        return;
    }

    public static void getComponentType$annotations() {
        return;
    }

    public static void getComponentUrl$annotations() {
        return;
    }

    public static void getComponentValue$annotations() {
        return;
    }

    public static void getCurrentPackageIdentifier$annotations() {
        return;
    }

    public static void getCurrentProductIdentifier$annotations() {
        return;
    }

    public static void getDarkMode$annotations() {
        return;
    }

    public static void getDefaultIndex$annotations() {
        return;
    }

    public static void getDefaultPackageIdentifier$annotations() {
        return;
    }

    public static void getDefaultProductIdentifier$annotations() {
        return;
    }

    public static void getDestinationContextName$annotations() {
        return;
    }

    public static void getDestinationIndex$annotations() {
        return;
    }

    public static void getDestinationPackageIdentifier$annotations() {
        return;
    }

    public static void getDestinationProductIdentifier$annotations() {
        return;
    }

    public static void getDisplayMode$annotations() {
        return;
    }

    public static void getErrorCode$annotations() {
        return;
    }

    public static void getErrorMessage$annotations() {
        return;
    }

    public static void getExitOfferType$annotations() {
        return;
    }

    public static void getExitOfferingID$annotations() {
        return;
    }

    public static void getLocaleIdentifier$annotations() {
        return;
    }

    public static void getOfferingID$annotations() {
        return;
    }

    public static void getOriginContextName$annotations() {
        return;
    }

    public static void getOriginIndex$annotations() {
        return;
    }

    public static void getOriginPackageIdentifier$annotations() {
        return;
    }

    public static void getOriginProductIdentifier$annotations() {
        return;
    }

    public static void getPackageID$annotations() {
        return;
    }

    public static void getPaywallID$annotations() {
        return;
    }

    public static void getPaywallRevision$annotations() {
        return;
    }

    public static void getPresentedOfferingContext$annotations() {
        return;
    }

    public static void getProductID$annotations() {
        return;
    }

    public static void getResultingPackageIdentifier$annotations() {
        return;
    }

    public static void getResultingProductIdentifier$annotations() {
        return;
    }

    public static void getSessionID$annotations() {
        return;
    }

    public static void getWorkflowID$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$Paywalls p0, lp0 p1, SerialDescriptor p2) {
        BackendEvent.write$Self(p0, p1, p2);
        p1.U(p2, 0, id);
        p1.N(1, version, p2);
        p1.U(p2, 2, type);
        p1.U(p2, 3, appUserID);
        p1.U(p2, 4, sessionID);
        p1.U(p2, 5, offeringID);
        p1.A(p2, 6, bw5.a, paywallID);
        p1.N(7, paywallRevision, p2);
        p1.f0(p2, 8, timestamp, v3);
        p1.U(p2, 9, displayMode);
        p1.T(p2, 10, darkMode);
        p1.U(p2, 11, localeIdentifier);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_58;
      L_58:
        if (if-eqz(workflowID)) goto L_63;
      L_5c:
        p1.A(p2, 12, bw5.a, workflowID);
      L_63:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_6a;
      L_6a:
        if (if-eqz(presentedOfferingContext)) goto L_77;
      L_6e:
        p1.A(p2, 13, BackendEvent$PresentedOfferingContextData$$serializer.INSTANCE, presentedOfferingContext);
      L_77:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7e;
      L_7e:
        if (if-eqz(exitOfferType)) goto L_89;
      L_82:
        p1.A(p2, 14, bw5.a, exitOfferType);
      L_89:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_90;
      L_90:
        if (if-eqz(exitOfferingID)) goto L_9b;
      L_94:
        p1.A(p2, 15, bw5.a, exitOfferingID);
      L_9b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_a2;
      L_a2:
        if (if-eqz(packageID)) goto L_ad;
      L_a6:
        p1.A(p2, 16, bw5.a, packageID);
      L_ad:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_b4;
      L_b4:
        if (if-eqz(productID)) goto L_bf;
      L_b8:
        p1.A(p2, 17, bw5.a, productID);
      L_bf:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_c6;
      L_c6:
        if (if-eqz(errorCode)) goto L_d3;
      L_ca:
        p1.A(p2, 18, cq2.a, errorCode);
      L_d3:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_da;
      L_da:
        if (if-eqz(errorMessage)) goto L_e5;
      L_de:
        p1.A(p2, 19, bw5.a, errorMessage);
      L_e5:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ec;
      L_ec:
        if (if-eqz(componentType)) goto L_f7;
      L_f0:
        p1.A(p2, 20, bw5.a, componentType);
      L_f7:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_fe;
      L_fe:
        if (if-eqz(componentName)) goto L_109;
      L_102:
        p1.A(p2, 21, bw5.a, componentName);
      L_109:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_110;
      L_110:
        if (if-eqz(componentValue)) goto L_11b;
      L_114:
        p1.A(p2, 22, bw5.a, componentValue);
      L_11b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_122;
      L_122:
        if (if-eqz(componentUrl)) goto L_12d;
      L_126:
        p1.A(p2, 23, bw5.a, componentUrl);
      L_12d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_134;
      L_134:
        if (if-eqz(originIndex)) goto L_141;
      L_138:
        p1.A(p2, 24, cq2.a, originIndex);
      L_141:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_148;
      L_148:
        if (if-eqz(destinationIndex)) goto L_155;
      L_14c:
        p1.A(p2, 25, cq2.a, destinationIndex);
      L_155:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_15c;
      L_15c:
        if (if-eqz(originContextName)) goto L_167;
      L_160:
        p1.A(p2, 26, bw5.a, originContextName);
      L_167:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_16e;
      L_16e:
        if (if-eqz(destinationContextName)) goto L_179;
      L_172:
        p1.A(p2, 27, bw5.a, destinationContextName);
      L_179:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_180;
      L_180:
        if (if-eqz(defaultIndex)) goto L_18d;
      L_184:
        p1.A(p2, 28, cq2.a, defaultIndex);
      L_18d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_194;
      L_194:
        if (if-eqz(originPackageIdentifier)) goto L_19f;
      L_198:
        p1.A(p2, 29, bw5.a, originPackageIdentifier);
      L_19f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a6;
      L_1a6:
        if (if-eqz(destinationPackageIdentifier)) goto L_1b1;
      L_1aa:
        p1.A(p2, 30, bw5.a, destinationPackageIdentifier);
      L_1b1:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1b8;
      L_1b8:
        if (if-eqz(defaultPackageIdentifier)) goto L_1c3;
      L_1bc:
        p1.A(p2, 31, bw5.a, defaultPackageIdentifier);
      L_1c3:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1ca;
      L_1ca:
        if (if-eqz(originProductIdentifier)) goto L_1d5;
      L_1ce:
        p1.A(p2, 32, bw5.a, originProductIdentifier);
      L_1d5:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1dc;
      L_1dc:
        if (if-eqz(destinationProductIdentifier)) goto L_1e7;
      L_1e0:
        p1.A(p2, 33, bw5.a, destinationProductIdentifier);
      L_1e7:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1ee;
      L_1ee:
        if (if-eqz(defaultProductIdentifier)) goto L_1f9;
      L_1f2:
        p1.A(p2, 34, bw5.a, defaultProductIdentifier);
      L_1f9:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_200;
      L_200:
        if (if-eqz(currentPackageIdentifier)) goto L_20b;
      L_204:
        p1.A(p2, 35, bw5.a, currentPackageIdentifier);
      L_20b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_212;
      L_212:
        if (if-eqz(resultingPackageIdentifier)) goto L_21d;
      L_216:
        p1.A(p2, 36, bw5.a, resultingPackageIdentifier);
      L_21d:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_224;
      L_224:
        if (if-eqz(currentProductIdentifier)) goto L_22f;
      L_228:
        p1.A(p2, 37, bw5.a, currentProductIdentifier);
      L_22f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_236;
      L_236:
        if (if-eqz(resultingProductIdentifier)) goto L_241;
      L_23a:
        p1.A(p2, 38, bw5.a, resultingProductIdentifier);
      L_241:
        return;
    }

    public final String component1() {
        return id;
    }

    public final String component10() {
        return displayMode;
    }

    public final boolean component11() {
        return darkMode;
    }

    public final String component12() {
        return localeIdentifier;
    }

    public final String component13() {
        return workflowID;
    }

    public final BackendEvent$PresentedOfferingContextData component14() {
        return presentedOfferingContext;
    }

    public final String component15() {
        return exitOfferType;
    }

    public final String component16() {
        return exitOfferingID;
    }

    public final String component17() {
        return packageID;
    }

    public final String component18() {
        return productID;
    }

    public final Integer component19() {
        return errorCode;
    }

    public final int component2() {
        return version;
    }

    public final String component20() {
        return errorMessage;
    }

    public final String component21() {
        return componentType;
    }

    public final String component22() {
        return componentName;
    }

    public final String component23() {
        return componentValue;
    }

    public final String component24() {
        return componentUrl;
    }

    public final Integer component25() {
        return originIndex;
    }

    public final Integer component26() {
        return destinationIndex;
    }

    public final String component27() {
        return originContextName;
    }

    public final String component28() {
        return destinationContextName;
    }

    public final Integer component29() {
        return defaultIndex;
    }

    public final String component3() {
        return type;
    }

    public final String component30() {
        return originPackageIdentifier;
    }

    public final String component31() {
        return destinationPackageIdentifier;
    }

    public final String component32() {
        return defaultPackageIdentifier;
    }

    public final String component33() {
        return originProductIdentifier;
    }

    public final String component34() {
        return destinationProductIdentifier;
    }

    public final String component35() {
        return defaultProductIdentifier;
    }

    public final String component36() {
        return currentPackageIdentifier;
    }

    public final String component37() {
        return resultingPackageIdentifier;
    }

    public final String component38() {
        return currentProductIdentifier;
    }

    public final String component39() {
        return resultingProductIdentifier;
    }

    public final String component4() {
        return appUserID;
    }

    public final String component5() {
        return sessionID;
    }

    public final String component6() {
        return offeringID;
    }

    public final String component7() {
        return paywallID;
    }

    public final int component8() {
        return paywallRevision;
    }

    public final long component9() {
        return timestamp;
    }

    public final BackendEvent$Paywalls copy(String p0, int p1, String p2, String p3, String p4, String p5, String p6, int p7, long p8, String p9, boolean p10, String p11, String p12, BackendEvent$PresentedOfferingContextData p13, String p14, String p15, String p16, String p17, Integer p18, String p19, String p20, String p21, String p22, String p23, Integer p24, Integer p25, String p26, String p27, Integer p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38) {
        g.A(p0, p2, p3, p4, p5);
        p9.getClass();
        p11.getClass();
        new BackendEvent$Paywalls(p0, p1, p2, p3, p4, p5, p6, p7, p8, v10, p9, p10, p11, p12, p13);
        return new BackendEvent$Paywalls(..);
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
        if (if-eq(version, version)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        Intrinsics.c(sessionID, sessionID);
        if (if-nez(Intrinsics.c(..))) goto L_3f;
        return 0;
      L_3f:
        Intrinsics.c(offeringID, offeringID);
        if (if-nez(Intrinsics.c(..))) goto L_4a;
        return 0;
      L_4a:
        Intrinsics.c(paywallID, paywallID);
        if (if-nez(Intrinsics.c(..))) goto L_55;
        return 0;
      L_55:
        if (if-eq(paywallRevision, paywallRevision)) goto L_5c;
        return 0;
      L_5c:
        if (if-eqz(paywallRevision)) goto L_65;
        return 0;
      L_65:
        Intrinsics.c(displayMode, displayMode);
        if (if-nez(Intrinsics.c(..))) goto L_70;
        return 0;
      L_70:
        if (if-eq(darkMode, darkMode)) goto L_77;
        return 0;
      L_77:
        Intrinsics.c(localeIdentifier, localeIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_82;
        return 0;
      L_82:
        Intrinsics.c(workflowID, workflowID);
        if (if-nez(Intrinsics.c(..))) goto L_8d;
        return 0;
      L_8d:
        Intrinsics.c(presentedOfferingContext, presentedOfferingContext);
        if (if-nez(Intrinsics.c(..))) goto L_98;
        return 0;
      L_98:
        Intrinsics.c(exitOfferType, exitOfferType);
        if (if-nez(Intrinsics.c(..))) goto L_a3;
        return 0;
      L_a3:
        Intrinsics.c(exitOfferingID, exitOfferingID);
        if (if-nez(Intrinsics.c(..))) goto L_ae;
        return 0;
      L_ae:
        Intrinsics.c(packageID, packageID);
        if (if-nez(Intrinsics.c(..))) goto L_b9;
        return 0;
      L_b9:
        Intrinsics.c(productID, productID);
        if (if-nez(Intrinsics.c(..))) goto L_c4;
        return 0;
      L_c4:
        Intrinsics.c(errorCode, errorCode);
        if (if-nez(Intrinsics.c(..))) goto L_cf;
        return 0;
      L_cf:
        Intrinsics.c(errorMessage, errorMessage);
        if (if-nez(Intrinsics.c(..))) goto L_da;
        return 0;
      L_da:
        Intrinsics.c(componentType, componentType);
        if (if-nez(Intrinsics.c(..))) goto L_e5;
        return 0;
      L_e5:
        Intrinsics.c(componentName, componentName);
        if (if-nez(Intrinsics.c(..))) goto L_f0;
        return 0;
      L_f0:
        Intrinsics.c(componentValue, componentValue);
        if (if-nez(Intrinsics.c(..))) goto L_fb;
        return 0;
      L_fb:
        Intrinsics.c(componentUrl, componentUrl);
        if (if-nez(Intrinsics.c(..))) goto L_106;
        return 0;
      L_106:
        Intrinsics.c(originIndex, originIndex);
        if (if-nez(Intrinsics.c(..))) goto L_111;
        return 0;
      L_111:
        Intrinsics.c(destinationIndex, destinationIndex);
        if (if-nez(Intrinsics.c(..))) goto L_11c;
        return 0;
      L_11c:
        Intrinsics.c(originContextName, originContextName);
        if (if-nez(Intrinsics.c(..))) goto L_127;
        return 0;
      L_127:
        Intrinsics.c(destinationContextName, destinationContextName);
        if (if-nez(Intrinsics.c(..))) goto L_132;
        return 0;
      L_132:
        Intrinsics.c(defaultIndex, defaultIndex);
        if (if-nez(Intrinsics.c(..))) goto L_13d;
        return 0;
      L_13d:
        Intrinsics.c(originPackageIdentifier, originPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_148;
        return 0;
      L_148:
        Intrinsics.c(destinationPackageIdentifier, destinationPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_153;
        return 0;
      L_153:
        Intrinsics.c(defaultPackageIdentifier, defaultPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_15e;
        return 0;
      L_15e:
        Intrinsics.c(originProductIdentifier, originProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_169;
        return 0;
      L_169:
        Intrinsics.c(destinationProductIdentifier, destinationProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_174;
        return 0;
      L_174:
        Intrinsics.c(defaultProductIdentifier, defaultProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17f;
        return 0;
      L_17f:
        Intrinsics.c(currentPackageIdentifier, currentPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_18a;
        return 0;
      L_18a:
        Intrinsics.c(resultingPackageIdentifier, resultingPackageIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_195;
        return 0;
      L_195:
        Intrinsics.c(currentProductIdentifier, currentProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_1a0;
        return 0;
      L_1a0:
        Intrinsics.c(resultingProductIdentifier, resultingProductIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_1ab;
        return 0;
      L_1ab:
        return 1;
    }

    public final String getAppUserID() {
        return appUserID;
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

    public final boolean getDarkMode() {
        return darkMode;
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

    public final String getDisplayMode() {
        return displayMode;
    }

    public final Integer getErrorCode() {
        return errorCode;
    }

    public final String getErrorMessage() {
        return errorMessage;
    }

    public final String getExitOfferType() {
        return exitOfferType;
    }

    public final String getExitOfferingID() {
        return exitOfferingID;
    }

    public final String getId() {
        return id;
    }

    public final String getLocaleIdentifier() {
        return localeIdentifier;
    }

    public final String getOfferingID() {
        return offeringID;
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

    public final String getPackageID() {
        return packageID;
    }

    public final String getPaywallID() {
        return paywallID;
    }

    public final int getPaywallRevision() {
        return paywallRevision;
    }

    public final BackendEvent$PresentedOfferingContextData getPresentedOfferingContext() {
        return presentedOfferingContext;
    }

    public final String getProductID() {
        return productID;
    }

    public final String getResultingPackageIdentifier() {
        return resultingPackageIdentifier;
    }

    public final String getResultingProductIdentifier() {
        return resultingProductIdentifier;
    }

    public final String getSessionID() {
        return sessionID;
    }

    public final long getTimestamp() {
        return timestamp;
    }

    public final String getType() {
        return type;
    }

    public final int getVersion() {
        return version;
    }

    public final String getWorkflowID() {
        return workflowID;
    }

    public int hashCode() {
        id.hashCode();
        sx2.a(version, String.hashCode(..), 31);
        xp5.f(sx2.a(..), type, 31);
        xp5.f(xp5.f(..), appUserID, 31);
        xp5.f(xp5.f(..), sessionID, 31);
        xp5.f(xp5.f(..), offeringID, 31);
        if (if-nez(paywallID)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        sx2.a(paywallRevision, xp5.f(..), 31);
        sx2.b(sx2.a(..), 31, timestamp, v5);
        xp5.f(sx2.b(..), displayMode, 31);
        xp5.e(xp5.f(..), 31, darkMode);
        xp5.f(xp5.e(..), localeIdentifier, 31);
        if (if-nez(workflowID)) goto L_58;
      L_58:
        0.hashCode();
      L_5c:
        if (if-nez(presentedOfferingContext)) goto L_64;
      L_64:
        0.hashCode();
      L_68:
        if (if-nez(exitOfferType)) goto L_70;
      L_70:
        0.hashCode();
      L_74:
        if (if-nez(exitOfferingID)) goto L_7c;
      L_7c:
        0.hashCode();
      L_80:
        if (if-nez(packageID)) goto L_88;
      L_88:
        0.hashCode();
      L_8c:
        if (if-nez(productID)) goto L_94;
      L_94:
        0.hashCode();
      L_98:
        if (if-nez(errorCode)) goto L_a0;
      L_a0:
        0.hashCode();
      L_a4:
        if (if-nez(errorMessage)) goto L_ac;
      L_ac:
        0.hashCode();
      L_b0:
        if (if-nez(componentType)) goto L_b8;
      L_b8:
        0.hashCode();
      L_bc:
        if (if-nez(componentName)) goto L_c4;
      L_c4:
        0.hashCode();
      L_c8:
        if (if-nez(componentValue)) goto L_d0;
      L_d0:
        0.hashCode();
      L_d4:
        if (if-nez(componentUrl)) goto L_dc;
      L_dc:
        0.hashCode();
      L_e0:
        if (if-nez(originIndex)) goto L_e8;
      L_e8:
        0.hashCode();
      L_ec:
        if (if-nez(destinationIndex)) goto L_f4;
      L_f4:
        0.hashCode();
      L_f8:
        if (if-nez(originContextName)) goto L_100;
      L_100:
        0.hashCode();
      L_104:
        if (if-nez(destinationContextName)) goto L_10c;
      L_10c:
        0.hashCode();
      L_110:
        if (if-nez(defaultIndex)) goto L_118;
      L_118:
        0.hashCode();
      L_11c:
        if (if-nez(originPackageIdentifier)) goto L_124;
      L_124:
        0.hashCode();
      L_128:
        if (if-nez(destinationPackageIdentifier)) goto L_130;
      L_130:
        0.hashCode();
      L_134:
        if (if-nez(defaultPackageIdentifier)) goto L_13c;
      L_13c:
        0.hashCode();
      L_140:
        if (if-nez(originProductIdentifier)) goto L_148;
      L_148:
        0.hashCode();
      L_14c:
        if (if-nez(destinationProductIdentifier)) goto L_154;
      L_154:
        0.hashCode();
      L_158:
        if (if-nez(defaultProductIdentifier)) goto L_160;
      L_160:
        0.hashCode();
      L_164:
        if (if-nez(currentPackageIdentifier)) goto L_16c;
      L_16c:
        0.hashCode();
      L_170:
        if (if-nez(resultingPackageIdentifier)) goto L_178;
      L_178:
        0.hashCode();
      L_17c:
        if (if-nez(currentProductIdentifier)) goto L_184;
      L_184:
        0.hashCode();
      L_188:
        if (if-nez(resultingProductIdentifier)) goto L_18f;
      L_18f:
        resultingProductIdentifier.hashCode();
      L_193:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("Paywalls(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", appUserID=");
        new StringBuilder(..).append(appUserID);
        new StringBuilder(..).append(", sessionID=");
        new StringBuilder(..).append(sessionID);
        new StringBuilder(..).append(", offeringID=");
        new StringBuilder(..).append(offeringID);
        new StringBuilder(..).append(", paywallID=");
        new StringBuilder(..).append(paywallID);
        new StringBuilder(..).append(", paywallRevision=");
        new StringBuilder(..).append(paywallRevision);
        new StringBuilder(..).append(", timestamp=");
        new StringBuilder(..).append(timestamp, v2);
        new StringBuilder(..).append(", displayMode=");
        new StringBuilder(..).append(displayMode);
        new StringBuilder(..).append(", darkMode=");
        new StringBuilder(..).append(darkMode);
        new StringBuilder(..).append(", localeIdentifier=");
        new StringBuilder(..).append(localeIdentifier);
        new StringBuilder(..).append(", workflowID=");
        new StringBuilder(..).append(workflowID);
        new StringBuilder(..).append(", presentedOfferingContext=");
        new StringBuilder(..).append(presentedOfferingContext);
        new StringBuilder(..).append(", exitOfferType=");
        new StringBuilder(..).append(exitOfferType);
        new StringBuilder(..).append(", exitOfferingID=");
        new StringBuilder(..).append(exitOfferingID);
        new StringBuilder(..).append(", packageID=");
        new StringBuilder(..).append(packageID);
        new StringBuilder(..).append(", productID=");
        new StringBuilder(..).append(productID);
        new StringBuilder(..).append(", errorCode=");
        new StringBuilder(..).append(errorCode);
        new StringBuilder(..).append(", errorMessage=");
        new StringBuilder(..).append(errorMessage);
        new StringBuilder(..).append(", componentType=");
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
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Paywalls$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Paywalls$$serializer {
    public static final BackendEvent$Paywalls$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$Paywalls$$serializer();
        INSTANCE = new BackendEvent$Paywalls$$serializer(..);
        new PluginGeneratedSerialDescriptor("paywalls", new BackendEvent$Paywalls$$serializer(..), 39);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("version", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("app_user_id", 0);
        PluginGeneratedSerialDescriptor.j("session_id", 0);
        PluginGeneratedSerialDescriptor.j("offering_id", 0);
        PluginGeneratedSerialDescriptor.j("paywall_id", 0);
        PluginGeneratedSerialDescriptor.j("paywall_revision", 0);
        PluginGeneratedSerialDescriptor.j("timestamp", 0);
        PluginGeneratedSerialDescriptor.j("display_mode", 0);
        PluginGeneratedSerialDescriptor.j("dark_mode", 0);
        PluginGeneratedSerialDescriptor.j("locale", 0);
        PluginGeneratedSerialDescriptor.j("workflow_id", 1);
        PluginGeneratedSerialDescriptor.j("presented_offering_context", 1);
        PluginGeneratedSerialDescriptor.j("exit_offer_type", 1);
        PluginGeneratedSerialDescriptor.j("exit_offering_id", 1);
        PluginGeneratedSerialDescriptor.j("package_id", 1);
        PluginGeneratedSerialDescriptor.j("product_id", 1);
        PluginGeneratedSerialDescriptor.j("error_code", 1);
        PluginGeneratedSerialDescriptor.j("error_message", 1);
        PluginGeneratedSerialDescriptor.j("component_type", 1);
        PluginGeneratedSerialDescriptor.j("component_name", 1);
        PluginGeneratedSerialDescriptor.j("component_value", 1);
        PluginGeneratedSerialDescriptor.j("component_url", 1);
        PluginGeneratedSerialDescriptor.j("origin_index", 1);
        PluginGeneratedSerialDescriptor.j("destination_index", 1);
        PluginGeneratedSerialDescriptor.j("origin_context_name", 1);
        PluginGeneratedSerialDescriptor.j("destination_context_name", 1);
        PluginGeneratedSerialDescriptor.j("default_index", 1);
        PluginGeneratedSerialDescriptor.j("origin_package_id", 1);
        PluginGeneratedSerialDescriptor.j("destination_package_id", 1);
        PluginGeneratedSerialDescriptor.j("default_package_id", 1);
        PluginGeneratedSerialDescriptor.j("origin_product_id", 1);
        PluginGeneratedSerialDescriptor.j("destination_product_id", 1);
        PluginGeneratedSerialDescriptor.j("default_product_id", 1);
        PluginGeneratedSerialDescriptor.j("current_package_id", 1);
        PluginGeneratedSerialDescriptor.j("resulting_package_id", 1);
        PluginGeneratedSerialDescriptor.j("current_product_id", 1);
        PluginGeneratedSerialDescriptor.j("resulting_product_id", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$Paywalls$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(BackendEvent$PresentedOfferingContextData$$serializer.INSTANCE);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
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
        return 39;
    }

    public BackendEvent$Paywalls deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$Paywalls$$serializer.getDescriptor();
        p0.a(BackendEvent$Paywalls$$serializer.getDescriptor(..));
      L_57:
        if (if-eqz(1)) goto L_45d;
        Decoder.a(..).u(BackendEvent$Paywalls$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 38, bw5.a, 0);
      L_75:
      L_79:
      L_7b:
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 37, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 36, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 35, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 34, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 33, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 32, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 31, bw5.a, 0);
      L_fc:
      L_100:
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 30, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 29, bw5.a, 1);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 28, cq2.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 27, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 26, bw5.a, 0x8000000);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 25, cq2.a, bw5.a);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 24, cq2.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 23, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 22, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 21, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 20, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 19, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 18, cq2.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 17, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 16, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 15, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 14, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 13, BackendEvent$PresentedOfferingContextData$$serializer.INSTANCE, 0);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 12, bw5.a, 0);
      L_2fe:
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 11);
        Decoder.a(..).W(BackendEvent$Paywalls$$serializer.getDescriptor(..), 10);
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 9);
        Decoder.a(..).i(BackendEvent$Paywalls$$serializer.getDescriptor(..), 8);
        Decoder.a(..).n(BackendEvent$Paywalls$$serializer.getDescriptor(..), 7);
        Decoder.a(..).a0(BackendEvent$Paywalls$$serializer.getDescriptor(..), 6, bw5.a, 0);
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 5);
      L_3ba:
      L_3bd:
      L_3be:
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 4);
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 2);
        Decoder.a(..).n(BackendEvent$Paywalls$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$Paywalls$$serializer.getDescriptor(..), 0);
      L_440:
      L_457:
      L_45d:
        Decoder.a(..).b(BackendEvent$Paywalls$$serializer.getDescriptor(..));
        new BackendEvent$Paywalls(kp0.a0(..), kp0.a0(..), kp0.r(..), kp0.n(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.r(..), kp0.a0(..), kp0.n(..), kp0.i(..), v19, kp0.r(..), kp0.W(..), kp0.r(..));
        return new BackendEvent$Paywalls(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$Paywalls$$serializer.deserialize(p0);
        return BackendEvent$Paywalls$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$Paywalls$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$Paywalls p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$Paywalls$$serializer.getDescriptor();
        p0.a(BackendEvent$Paywalls$$serializer.getDescriptor(..));
        BackendEvent$Paywalls.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$Paywalls$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$Paywalls$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$Paywalls$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Paywalls$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Paywalls$Companion {
    private BackendEvent$Paywalls$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Paywalls$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Paywalls$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$Paywalls$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$PresentedOfferingContextData
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$PresentedOfferingContextData {
    public static final BackendEvent$PresentedOfferingContextData$Companion Companion;
    private final String paywallID;
    private final String placementIdentifier;
    private final Integer targetingRevision;
    private final String targetingRuleId;
    private final String traceId;
    private final String workflowID;

    static <clinit>() {
        new BackendEvent$PresentedOfferingContextData$Companion(0);
        Companion = new BackendEvent$PresentedOfferingContextData$Companion(..);
        return;
    }

    public BackendEvent$PresentedOfferingContextData() {
        new BackendEvent$PresentedOfferingContextData(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public BackendEvent$PresentedOfferingContextData(int p0, String p1, Integer p2, String p3, String p4, String p5, String p6, ih5 p7) {
        new Object();
        if (if-nez(p7)) goto L_b;
        placementIdentifier = 0;
      L_b:
        placementIdentifier = p1;
      L_d:
        if (if-nez(p1)) goto L_14;
        targetingRevision = 0;
      L_14:
        targetingRevision = p2;
      L_16:
        if (if-nez(p1)) goto L_1d;
        targetingRuleId = 0;
      L_1d:
        targetingRuleId = p3;
      L_1f:
        if (if-nez(p1)) goto L_26;
        paywallID = 0;
      L_26:
        paywallID = p4;
      L_28:
        if (if-nez(p1)) goto L_2f;
        workflowID = 0;
      L_2f:
        workflowID = p5;
      L_31:
        if (if-nez(p0)) goto L_38;
        traceId = 0;
        return;
      L_38:
        traceId = p6;
        return;
    }

    public BackendEvent$PresentedOfferingContextData(String p0, Integer p1, String p2, String p3, String p4, String p5) {
        new Object();
        placementIdentifier = p0;
        targetingRevision = p1;
        targetingRuleId = p2;
        paywallID = p3;
        workflowID = p4;
        traceId = p5;
        return;
    }

    public BackendEvent$PresentedOfferingContextData(String p0, Integer p1, String p2, String p3, String p4, String p5, int p6, DefaultConstructorMarker p7) {
        if (if-eqz(p7)) goto L_6;
      L_6:
        if (if-eqz(p7)) goto L_b;
      L_b:
        if (if-eqz(p7)) goto L_10;
      L_10:
        if (if-eqz(p7)) goto L_15;
      L_15:
        if (if-eqz(p7)) goto L_1a;
      L_1a:
        if (if-eqz(p6)) goto L_1f;
      L_1f:
        new BackendEvent$PresentedOfferingContextData(0, 0, 0, 0, 0, 0);
        return;
    }

    public static BackendEvent$PresentedOfferingContextData copy$default(BackendEvent$PresentedOfferingContextData p0, String p1, Integer p2, String p3, String p4, String p5, String p6, int p7, Object p8) {
        if (if-eqz(p8)) goto L_6;
      L_6:
        if (if-eqz(p8)) goto L_c;
      L_c:
        if (if-eqz(p8)) goto L_12;
      L_12:
        if (if-eqz(p8)) goto L_18;
      L_18:
        if (if-eqz(p8)) goto L_1e;
      L_1e:
        if (if-eqz(p7)) goto L_24;
      L_24:
        p0.copy(placementIdentifier, targetingRevision, targetingRuleId, paywallID, workflowID, traceId);
        return BackendEvent$PresentedOfferingContextData.copy(..);
    }

    public static void getPaywallID$annotations() {
        return;
    }

    public static void getPlacementIdentifier$annotations() {
        return;
    }

    public static void getTargetingRevision$annotations() {
        return;
    }

    public static void getTargetingRuleId$annotations() {
        return;
    }

    public static void getTraceId$annotations() {
        return;
    }

    public static void getWorkflowID$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$PresentedOfferingContextData p0, lp0 p1, SerialDescriptor p2) {
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_7;
      L_7:
        if (if-eqz(placementIdentifier)) goto L_13;
      L_b:
        p1.A(p2, 0, bw5.a, placementIdentifier);
      L_13:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_1a;
      L_1a:
        if (if-eqz(targetingRevision)) goto L_26;
      L_1e:
        p1.A(p2, 1, cq2.a, targetingRevision);
      L_26:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_2d;
      L_2d:
        if (if-eqz(targetingRuleId)) goto L_39;
      L_31:
        p1.A(p2, 2, bw5.a, targetingRuleId);
      L_39:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_40;
      L_40:
        if (if-eqz(paywallID)) goto L_4c;
      L_44:
        p1.A(p2, 3, bw5.a, paywallID);
      L_4c:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_53;
      L_53:
        if (if-eqz(workflowID)) goto L_5f;
      L_57:
        p1.A(p2, 4, bw5.a, workflowID);
      L_5f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_66;
      L_66:
        if (if-eqz(traceId)) goto L_72;
      L_6a:
        p1.A(p2, 5, bw5.a, traceId);
      L_72:
        return;
    }

    public final String component1() {
        return placementIdentifier;
    }

    public final Integer component2() {
        return targetingRevision;
    }

    public final String component3() {
        return targetingRuleId;
    }

    public final String component4() {
        return paywallID;
    }

    public final String component5() {
        return workflowID;
    }

    public final String component6() {
        return traceId;
    }

    public final BackendEvent$PresentedOfferingContextData copy(String p0, Integer p1, String p2, String p3, String p4, String p5) {
        new BackendEvent$PresentedOfferingContextData(p0, p1, p2, p3, p4, p5);
        return new BackendEvent$PresentedOfferingContextData(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(placementIdentifier, placementIdentifier);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(targetingRevision, targetingRevision);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(targetingRuleId, targetingRuleId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(paywallID, paywallID);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(workflowID, workflowID);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        return 1;
    }

    public final String getPaywallID() {
        return paywallID;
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

    public final String getTraceId() {
        return traceId;
    }

    public final String getWorkflowID() {
        return workflowID;
    }

    public int hashCode() {
        if (if-nez(placementIdentifier)) goto L_7;
      L_7:
        0.hashCode();
      L_b:
        if (if-nez(targetingRevision)) goto L_13;
      L_13:
        0.hashCode();
      L_17:
        if (if-nez(targetingRuleId)) goto L_20;
      L_20:
        0.hashCode();
      L_24:
        if (if-nez(paywallID)) goto L_2d;
      L_2d:
        0.hashCode();
      L_31:
        if (if-nez(workflowID)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(traceId)) goto L_46;
      L_46:
        traceId.hashCode();
      L_4a:
        return String.hashCode(..);
    }

    public String toString() {
        new StringBuilder("PresentedOfferingContextData(placementIdentifier=");
        new StringBuilder(..).append(placementIdentifier);
        new StringBuilder(..).append(", targetingRevision=");
        new StringBuilder(..).append(targetingRevision);
        new StringBuilder(..).append(", targetingRuleId=");
        new StringBuilder(..).append(targetingRuleId);
        new StringBuilder(..).append(", paywallID=");
        new StringBuilder(..).append(paywallID);
        new StringBuilder(..).append(", workflowID=");
        new StringBuilder(..).append(workflowID);
        new StringBuilder(..).append(", traceId=");
        sx2.r(new StringBuilder(..), traceId, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$PresentedOfferingContextData$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$PresentedOfferingContextData$$serializer {
    public static final BackendEvent$PresentedOfferingContextData$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$PresentedOfferingContextData$$serializer();
        INSTANCE = new BackendEvent$PresentedOfferingContextData$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.events.BackendEvent.PresentedOfferingContextData", new BackendEvent$PresentedOfferingContextData$$serializer(..), 6);
        PluginGeneratedSerialDescriptor.j("placement_identifier", 1);
        PluginGeneratedSerialDescriptor.j("targeting_revision", 1);
        PluginGeneratedSerialDescriptor.j("targeting_rule_id", 1);
        PluginGeneratedSerialDescriptor.j("paywall_id", 1);
        PluginGeneratedSerialDescriptor.j("workflow_id", 1);
        PluginGeneratedSerialDescriptor.j("trace_id", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$PresentedOfferingContextData$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(cq2.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        return 6;
    }

    public BackendEvent$PresentedOfferingContextData deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor();
        p0.a(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..));
      L_16:
        if (if-eqz(1)) goto L_71;
        Decoder.a(..).u(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..), 5, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..), 3, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..), 2, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..), 1, cq2.a, 0);
        Decoder.a(..).a0(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..), 0, bw5.a, 0);
      L_71:
        Decoder.a(..).b(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..));
        new BackendEvent$PresentedOfferingContextData(0, kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new BackendEvent$PresentedOfferingContextData(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$PresentedOfferingContextData$$serializer.deserialize(p0);
        return BackendEvent$PresentedOfferingContextData$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$PresentedOfferingContextData$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$PresentedOfferingContextData p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor();
        p0.a(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..));
        BackendEvent$PresentedOfferingContextData.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$PresentedOfferingContextData$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$PresentedOfferingContextData$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$PresentedOfferingContextData$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$PresentedOfferingContextData$Companion {
    private BackendEvent$PresentedOfferingContextData$Companion() {
        new Object();
        return;
    }

    public BackendEvent$PresentedOfferingContextData$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$PresentedOfferingContextData$Companion();
        return;
    }

    public static BackendEvent$PresentedOfferingContextData fromContext$default(BackendEvent$PresentedOfferingContextData$Companion p0, PresentedOfferingContext p1, String p2, String p3, String p4, int p5, Object p6) {
        if (if-eqz(p6)) goto L_6;
      L_6:
        if (if-eqz(p6)) goto L_b;
      L_b:
        if (if-eqz(p5)) goto L_10;
      L_10:
        p0.fromContext(p1, 0, 0, 0);
        return BackendEvent$PresentedOfferingContextData$Companion.fromContext(..);
    }

    public final BackendEvent$PresentedOfferingContextData fromContext(PresentedOfferingContext p0, String p1, String p2, String p3) {
        p0.getClass();
        p0.getPlacementIdentifier();
        if (if-nez(PresentedOfferingContext.getPlacementIdentifier(..))) goto L_14;
        p0.getTargetingContext();
        if (if-eqz(PresentedOfferingContext.getTargetingContext(..))) goto L_12;
      L_12:
      L_14:
      L_15:
        if (if-nez(p1)) goto L_1d;
        if (if-nez(p2)) goto L_1d;
        if (if-eqz(p3)) goto L_1c;
      L_1c:
      L_1d:
        if (if-nez(1)) goto L_23;
        if (if-nez(0)) goto L_23;
        return 0;
      L_23:
        p0.getPlacementIdentifier();
        p0.getTargetingContext();
        if (if-eqz(PresentedOfferingContext.getTargetingContext(..))) goto L_39;
        PresentedOfferingContext$TargetingContext.getRevision();
        Integer.valueOf(PresentedOfferingContext$TargetingContext.getRevision(..));
      L_39:
      L_3a:
        p0.getTargetingContext();
        if (if-eqz(PresentedOfferingContext.getTargetingContext(..))) goto L_44;
        PresentedOfferingContext$TargetingContext.getRuleId();
      L_44:
        new BackendEvent$PresentedOfferingContextData(PresentedOfferingContext.getPlacementIdentifier(..), 0, PresentedOfferingContext$TargetingContext.getRuleId(..), p1, p2, p3);
        return new BackendEvent$PresentedOfferingContextData(..);
    }

    public final KSerializer serializer() {
        return BackendEvent$PresentedOfferingContextData$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows extends BackendEvent {
    public static final BackendEvent$Workflows$Companion Companion;
    private final String appUserID;
    private final BackendEvent$Workflows$Context context;
    private final String eventName;
    private final String id;
    private final BackendEvent$Workflows$Properties properties;
    private final long timestampMs;
    private final String type;
    private final int version;

    static <clinit>() {
        new BackendEvent$Workflows$Companion(0);
        Companion = new BackendEvent$Workflows$Companion(..);
        return;
    }

    public BackendEvent$Workflows(int p0, String p1, int p2, String p3, String p4, long p5, String p6, BackendEvent$Workflows$Context p7, BackendEvent$Workflows$Properties p8, ih5 p9) {
        if (if-ne(191, v0)) goto L_2b;
        new BackendEvent(p0, p9);
        id = p1;
        version = p2;
        type = p3;
        eventName = p4;
        timestampMs = p5;
        appUserID = p6;
        if (if-nez(p0)) goto L_26;
        new BackendEvent$Workflows$Context(0, 0, 0, 7, 0);
        context = new BackendEvent$Workflows$Context(..);
      L_26:
        context = p7;
      L_28:
        properties = p8;
        return;
      L_2b:
        BackendEvent$Workflows$$serializer.getDescriptor();
        de4.H(p0, 191, BackendEvent$Workflows$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendEvent$Workflows(String p0, int p1, String p2, String p3, long p4, String p5, BackendEvent$Workflows$Context p6, BackendEvent$Workflows$Properties p7) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new BackendEvent(0);
        id = p0;
        version = p1;
        type = p2;
        eventName = p3;
        timestampMs = p4;
        appUserID = p5;
        context = p6;
        properties = p7;
        return;
    }

    public BackendEvent$Workflows(String p0, int p1, String p2, String p3, long p4, String p5, BackendEvent$Workflows$Context p6, BackendEvent$Workflows$Properties p7, int p8, DefaultConstructorMarker p9) {
        if (if-eqz(v0)) goto L_1c;
        new BackendEvent$Workflows$Context(0, 0, 0, 7, 0);
      L_f:
      L_1c:
      L_1f:
        new BackendEvent$Workflows(p0, p1, p2, p3, p4, v8, p5, p6, p7);
        return;
    }

    public static BackendEvent$Workflows copy$default(BackendEvent$Workflows p0, String p1, int p2, String p3, String p4, long p5, String p6, BackendEvent$Workflows$Context p7, BackendEvent$Workflows$Properties p8, int p9, Object p10) {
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
        p0.copy(id, version, type, eventName, timestampMs, context, appUserID, context, properties);
        return BackendEvent$Workflows.copy(..);
    }

    public static void getAppUserID$annotations() {
        return;
    }

    public static void getContext$annotations() {
        return;
    }

    public static void getEventName$annotations() {
        return;
    }

    public static void getTimestampMs$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$Workflows p0, lp0 p1, SerialDescriptor p2) {
        BackendEvent.write$Self(p0, p1, p2);
        p1.U(p2, 0, id);
        p1.N(1, version, p2);
        p1.U(p2, 2, type);
        p1.U(p2, 3, eventName);
        p1.f0(p2, 4, timestampMs, v2);
        p1.U(p2, 5, appUserID);
        p1.V(p2, 6, BackendEvent$Workflows$Context$$serializer.INSTANCE, context);
        p1.V(p2, 7, BackendEvent$Workflows$Properties$$serializer.INSTANCE, properties);
        return;
    }

    public final String component1() {
        return id;
    }

    public final int component2() {
        return version;
    }

    public final String component3() {
        return type;
    }

    public final String component4() {
        return eventName;
    }

    public final long component5() {
        return timestampMs;
    }

    public final String component6() {
        return appUserID;
    }

    public final BackendEvent$Workflows$Context component7() {
        return context;
    }

    public final BackendEvent$Workflows$Properties component8() {
        return properties;
    }

    public final BackendEvent$Workflows copy(String p0, int p1, String p2, String p3, long p4, String p5, BackendEvent$Workflows$Context p6, BackendEvent$Workflows$Properties p7) {
        p0.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        p6.getClass();
        p7.getClass();
        new BackendEvent$Workflows(p0, p1, p2, p3, p4, v6, p5, p6, p7);
        return new BackendEvent$Workflows(..);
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
        if (if-eq(version, version)) goto L_1e;
        return 0;
      L_1e:
        Intrinsics.c(type, type);
        if (if-nez(Intrinsics.c(..))) goto L_29;
        return 0;
      L_29:
        Intrinsics.c(eventName, eventName);
        if (if-nez(Intrinsics.c(..))) goto L_34;
        return 0;
      L_34:
        if (if-eqz(Intrinsics.c(..))) goto L_3d;
        return 0;
      L_3d:
        Intrinsics.c(appUserID, appUserID);
        if (if-nez(Intrinsics.c(..))) goto L_48;
        return 0;
      L_48:
        Intrinsics.c(context, context);
        if (if-nez(Intrinsics.c(..))) goto L_53;
        return 0;
      L_53:
        Intrinsics.c(properties, properties);
        if (if-nez(Intrinsics.c(..))) goto L_5e;
        return 0;
      L_5e:
        return 1;
    }

    public final String getAppUserID() {
        return appUserID;
    }

    public final BackendEvent$Workflows$Context getContext() {
        return context;
    }

    public final String getEventName() {
        return eventName;
    }

    public final String getId() {
        return id;
    }

    public final BackendEvent$Workflows$Properties getProperties() {
        return properties;
    }

    public final long getTimestampMs() {
        return timestampMs;
    }

    public final String getType() {
        return type;
    }

    public final int getVersion() {
        return version;
    }

    public int hashCode() {
        id.hashCode();
        sx2.a(version, String.hashCode(..), 31);
        xp5.f(sx2.a(..), type, 31);
        xp5.f(xp5.f(..), eventName, 31);
        sx2.b(xp5.f(..), 31, timestampMs, v3);
        xp5.f(sx2.b(..), appUserID, 31);
        context.hashCode();
        properties.hashCode();
        return BackendEvent$Workflows$Properties.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Workflows(id=");
        new StringBuilder(..).append(id);
        new StringBuilder(..).append(", version=");
        new StringBuilder(..).append(version);
        new StringBuilder(..).append(", type=");
        new StringBuilder(..).append(type);
        new StringBuilder(..).append(", eventName=");
        new StringBuilder(..).append(eventName);
        new StringBuilder(..).append(", timestampMs=");
        new StringBuilder(..).append(timestampMs, v2);
        new StringBuilder(..).append(", appUserID=");
        new StringBuilder(..).append(appUserID);
        new StringBuilder(..).append(", context=");
        new StringBuilder(..).append(context);
        new StringBuilder(..).append(", properties=");
        new StringBuilder(..).append(properties);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$$serializer {
    public static final BackendEvent$Workflows$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$Workflows$$serializer();
        INSTANCE = new BackendEvent$Workflows$$serializer(..);
        new PluginGeneratedSerialDescriptor("workflows", new BackendEvent$Workflows$$serializer(..), 8);
        PluginGeneratedSerialDescriptor.j("id", 0);
        PluginGeneratedSerialDescriptor.j("version", 0);
        PluginGeneratedSerialDescriptor.j("type", 0);
        PluginGeneratedSerialDescriptor.j("event_name", 0);
        PluginGeneratedSerialDescriptor.j("timestamp_ms", 0);
        PluginGeneratedSerialDescriptor.j("app_user_id", 0);
        PluginGeneratedSerialDescriptor.j("context", 1);
        PluginGeneratedSerialDescriptor.j("properties", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$Workflows$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 8;
    }

    public BackendEvent$Workflows deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$Workflows$$serializer.getDescriptor();
        p0.a(BackendEvent$Workflows$$serializer.getDescriptor(..));
      L_1b:
        if (if-eqz(1)) goto L_75;
        Decoder.a(..).u(BackendEvent$Workflows$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).c0(BackendEvent$Workflows$$serializer.getDescriptor(..), 7, BackendEvent$Workflows$Properties$$serializer.INSTANCE, 0);
      L_34:
        Decoder.a(..).c0(BackendEvent$Workflows$$serializer.getDescriptor(..), 6, BackendEvent$Workflows$Context$$serializer.INSTANCE, 0);
        Decoder.a(..).r(BackendEvent$Workflows$$serializer.getDescriptor(..), 5);
        Decoder.a(..).i(BackendEvent$Workflows$$serializer.getDescriptor(..), 4);
        Decoder.a(..).r(BackendEvent$Workflows$$serializer.getDescriptor(..), 3);
        Decoder.a(..).r(BackendEvent$Workflows$$serializer.getDescriptor(..), 2);
        Decoder.a(..).n(BackendEvent$Workflows$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$Workflows$$serializer.getDescriptor(..), 0);
      L_75:
        Decoder.a(..).b(BackendEvent$Workflows$$serializer.getDescriptor(..));
        new BackendEvent$Workflows(0, kp0.r(..), kp0.n(..), kp0.r(..), kp0.r(..), kp0.i(..), v14, kp0.r(..), kp0.c0(..), kp0.c0(..), 0);
        return new BackendEvent$Workflows(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$Workflows$$serializer.deserialize(p0);
        return BackendEvent$Workflows$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$Workflows$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$Workflows p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$Workflows$$serializer.getDescriptor();
        p0.a(BackendEvent$Workflows$$serializer.getDescriptor(..));
        BackendEvent$Workflows.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$Workflows$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$Workflows$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$Workflows$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$Companion {
    private BackendEvent$Workflows$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Workflows$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Workflows$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$Workflows$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Context
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$Context {
    private static final BackendEvent$Workflows$Context$Companion Companion = null;
    public static final String WORKFLOW_CONTEXT_PLATFORM = "android";
    private final String locale;
    private final String platform;
    private final String sdkVersion;

    static <clinit>() {
        new BackendEvent$Workflows$Context$Companion(0);
        Companion = new BackendEvent$Workflows$Context$Companion(..);
        return;
    }

    public BackendEvent$Workflows$Context() {
        new BackendEvent$Workflows$Context(0, 0, 0, 7, 0);
        return;
    }

    public BackendEvent$Workflows$Context(int p0, String p1, String p2, String p3, ih5 p4) {
        new Object();
        if (if-nez(p4)) goto L_9;
      L_9:
        platform = "android";
        if (if-nez("android")) goto L_14;
        sdkVersion = "10.19.1";
      L_14:
        sdkVersion = p2;
      L_16:
        if (if-nez(p0)) goto L_1e;
        locale = 0;
        return;
      L_1e:
        locale = p3;
        return;
    }

    public BackendEvent$Workflows$Context(String p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        new Object();
        platform = p0;
        sdkVersion = p1;
        locale = p2;
        return;
    }

    public BackendEvent$Workflows$Context(String p0, String p1, String p2, int p3, DefaultConstructorMarker p4) {
        if (if-eqz(p4)) goto L_6;
      L_6:
        if (if-eqz(p4)) goto L_c;
      L_c:
        if (if-eqz(p3)) goto L_11;
      L_11:
        new BackendEvent$Workflows$Context("android", "10.19.1", 0);
        return;
    }

    public static BackendEvent$Workflows$Context copy$default(BackendEvent$Workflows$Context p0, String p1, String p2, String p3, int p4, Object p5) {
        if (if-eqz(p5)) goto L_6;
      L_6:
        if (if-eqz(p5)) goto L_c;
      L_c:
        if (if-eqz(p4)) goto L_12;
      L_12:
        p0.copy(platform, sdkVersion, locale);
        return BackendEvent$Workflows$Context.copy(..);
    }

    public static void getPlatform$annotations() {
        return;
    }

    public static void getSdkVersion$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$Workflows$Context p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, platform);
        p1.U(p2, 1, sdkVersion);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(locale)) goto L_1f;
      L_17:
        p1.A(p2, 2, bw5.a, locale);
      L_1f:
        return;
    }

    public final String component1() {
        return platform;
    }

    public final String component2() {
        return sdkVersion;
    }

    public final String component3() {
        return locale;
    }

    public final BackendEvent$Workflows$Context copy(String p0, String p1, String p2) {
        p0.getClass();
        p1.getClass();
        new BackendEvent$Workflows$Context(p0, p1, p2);
        return new BackendEvent$Workflows$Context(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(platform, platform);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(sdkVersion, sdkVersion);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(locale, locale);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        return 1;
    }

    public final String getLocale() {
        return locale;
    }

    public final String getPlatform() {
        return platform;
    }

    public final String getSdkVersion() {
        return sdkVersion;
    }

    public int hashCode() {
        platform.hashCode();
        xp5.f(String.hashCode(..), sdkVersion, 31);
        if (if-nez(locale)) goto L_15;
      L_15:
        0.hashCode();
      L_19:
        return xp5.f(..);
    }

    public String toString() {
        new StringBuilder("Context(platform=");
        new StringBuilder(..).append(platform);
        new StringBuilder(..).append(", sdkVersion=");
        new StringBuilder(..).append(sdkVersion);
        new StringBuilder(..).append(", locale=");
        sx2.r(new StringBuilder(..), locale, 41);
        return sx2.r(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Context$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$Context$$serializer {
    public static final BackendEvent$Workflows$Context$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$Workflows$Context$$serializer();
        INSTANCE = new BackendEvent$Workflows$Context$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.events.BackendEvent.Workflows.Context", new BackendEvent$Workflows$Context$$serializer(..), 3);
        PluginGeneratedSerialDescriptor.j("platform", 1);
        PluginGeneratedSerialDescriptor.j("sdk_version", 1);
        PluginGeneratedSerialDescriptor.j("locale", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$Workflows$Context$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        return 3;
    }

    public BackendEvent$Workflows$Context deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$Workflows$Context$$serializer.getDescriptor();
        p0.a(BackendEvent$Workflows$Context$$serializer.getDescriptor(..));
      L_13:
        if (if-eqz(1)) goto L_43;
        Decoder.a(..).u(BackendEvent$Workflows$Context$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_41;
        if (if-eqz(kp0.u(..))) goto L_3a;
        if (if-eq(kp0.u(..), 1)) goto L_33;
        if (if-ne(kp0.u(..), 2)) goto L_2f;
        Decoder.a(..).a0(BackendEvent$Workflows$Context$$serializer.getDescriptor(..), 2, bw5.a, 0);
      L_2f:
        l61.f(kp0.a0(..));
        return 0;
      L_33:
        Decoder.a(..).r(BackendEvent$Workflows$Context$$serializer.getDescriptor(..), 1);
      L_3a:
        Decoder.a(..).r(BackendEvent$Workflows$Context$$serializer.getDescriptor(..), 0);
      L_41:
      L_43:
        Decoder.a(..).b(BackendEvent$Workflows$Context$$serializer.getDescriptor(..));
        new BackendEvent$Workflows$Context(0, kp0.r(..), kp0.r(..), kp0.a0(..), 0);
        return new BackendEvent$Workflows$Context(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$Workflows$Context$$serializer.deserialize(p0);
        return BackendEvent$Workflows$Context$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$Workflows$Context$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$Workflows$Context p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$Workflows$Context$$serializer.getDescriptor();
        p0.a(BackendEvent$Workflows$Context$$serializer.getDescriptor(..));
        BackendEvent$Workflows$Context.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$Workflows$Context$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$Workflows$Context$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$Workflows$Context$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Context$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

final class BackendEvent$Workflows$Context$Companion {
    private BackendEvent$Workflows$Context$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Workflows$Context$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Workflows$Context$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$Workflows$Context$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Properties
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$Properties {
    public static final BackendEvent$Workflows$Properties$Companion Companion;
    private final String entryReason;
    private final String experimentId;
    private final String experimentVariant;
    private final String fromStepId;
    private final Boolean isFirstStep;
    private final Boolean isLastStep;
    private final Boolean isLastVariantStep;
    private final String stepId;
    private final String toStepId;
    private final String traceId;
    private final String workflowId;

    static <clinit>() {
        new BackendEvent$Workflows$Properties$Companion(0);
        Companion = new BackendEvent$Workflows$Properties$Companion(..);
        return;
    }

    public BackendEvent$Workflows$Properties(int p0, String p1, String p2, String p3, String p4, String p5, String p6, Boolean p7, Boolean p8, String p9, String p10, Boolean p11, ih5 p12) {
        if (if-ne(3, p12)) goto L_5f;
        new Object();
        workflowId = p1;
        stepId = p2;
        if (if-nez(p1)) goto L_14;
        traceId = 0;
      L_14:
        traceId = p3;
      L_16:
        if (if-nez(p1)) goto L_1d;
        fromStepId = 0;
      L_1d:
        fromStepId = p4;
      L_1f:
        if (if-nez(p1)) goto L_26;
        toStepId = 0;
      L_26:
        toStepId = p5;
      L_28:
        if (if-nez(p1)) goto L_2f;
        entryReason = 0;
      L_2f:
        entryReason = p6;
      L_31:
        if (if-nez(p1)) goto L_38;
        isFirstStep = 0;
      L_38:
        isFirstStep = p7;
      L_3a:
        if (if-nez(p1)) goto L_41;
        isLastStep = 0;
      L_41:
        isLastStep = p8;
      L_43:
        if (if-nez(p1)) goto L_4a;
        experimentId = 0;
      L_4a:
        experimentId = p9;
      L_4c:
        if (if-nez(p1)) goto L_53;
        experimentVariant = 0;
      L_53:
        experimentVariant = p10;
      L_55:
        if (if-nez(p0)) goto L_5c;
        isLastVariantStep = 0;
        return;
      L_5c:
        isLastVariantStep = p11;
        return;
      L_5f:
        BackendEvent$Workflows$Properties$$serializer.getDescriptor();
        de4.H(p0, 3, BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendEvent$Workflows$Properties(String p0, String p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7, String p8, String p9, Boolean p10) {
        p0.getClass();
        p1.getClass();
        new Object();
        workflowId = p0;
        stepId = p1;
        traceId = p2;
        fromStepId = p3;
        toStepId = p4;
        entryReason = p5;
        isFirstStep = p6;
        isLastStep = p7;
        experimentId = p8;
        experimentVariant = p9;
        isLastVariantStep = p10;
        return;
    }

    public BackendEvent$Workflows$Properties(String p0, String p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7, String p8, String p9, Boolean p10, int p11, DefaultConstructorMarker p12) {
        if (if-eqz(p12)) goto L_6;
      L_6:
        if (if-eqz(p12)) goto L_b;
      L_b:
        if (if-eqz(p12)) goto L_10;
      L_10:
        if (if-eqz(p12)) goto L_15;
      L_15:
        if (if-eqz(p12)) goto L_1a;
      L_1a:
        if (if-eqz(p12)) goto L_1f;
      L_1f:
        if (if-eqz(p12)) goto L_24;
      L_24:
        if (if-eqz(p12)) goto L_29;
      L_29:
        if (if-eqz(p11)) goto L_2e;
      L_2e:
        new BackendEvent$Workflows$Properties(p0, p1, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        return;
    }

    public static BackendEvent$Workflows$Properties copy$default(BackendEvent$Workflows$Properties p0, String p1, String p2, String p3, String p4, String p5, String p6, Boolean p7, Boolean p8, String p9, String p10, Boolean p11, int p12, Object p13) {
        if (if-eqz(p13)) goto L_6;
      L_6:
        if (if-eqz(p13)) goto L_c;
      L_c:
        if (if-eqz(p13)) goto L_12;
      L_12:
        if (if-eqz(p13)) goto L_18;
      L_18:
        if (if-eqz(p13)) goto L_1e;
      L_1e:
        if (if-eqz(p13)) goto L_24;
      L_24:
        if (if-eqz(p13)) goto L_2a;
      L_2a:
        if (if-eqz(p13)) goto L_30;
      L_30:
        if (if-eqz(p13)) goto L_36;
      L_36:
        if (if-eqz(p13)) goto L_3c;
      L_3c:
        if (if-eqz(p12)) goto L_42;
      L_42:
        p0.copy(workflowId, stepId, traceId, fromStepId, toStepId, entryReason, isFirstStep, isLastStep, experimentId, experimentVariant, isLastVariantStep);
        return BackendEvent$Workflows$Properties.copy(..);
    }

    public static void getEntryReason$annotations() {
        return;
    }

    public static void getExperimentId$annotations() {
        return;
    }

    public static void getExperimentVariant$annotations() {
        return;
    }

    public static void getFromStepId$annotations() {
        return;
    }

    public static void getStepId$annotations() {
        return;
    }

    public static void getToStepId$annotations() {
        return;
    }

    public static void getTraceId$annotations() {
        return;
    }

    public static void getWorkflowId$annotations() {
        return;
    }

    public static void isFirstStep$annotations() {
        return;
    }

    public static void isLastStep$annotations() {
        return;
    }

    public static void isLastVariantStep$annotations() {
        return;
    }

    public static final void write$Self$purchases_defaultsRelease(BackendEvent$Workflows$Properties p0, lp0 p1, SerialDescriptor p2) {
        p1.U(p2, 0, workflowId);
        p1.U(p2, 1, stepId);
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_13;
      L_13:
        if (if-eqz(traceId)) goto L_1f;
      L_17:
        p1.A(p2, 2, bw5.a, traceId);
      L_1f:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_26;
      L_26:
        if (if-eqz(fromStepId)) goto L_32;
      L_2a:
        p1.A(p2, 3, bw5.a, fromStepId);
      L_32:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_39;
      L_39:
        if (if-eqz(toStepId)) goto L_45;
      L_3d:
        p1.A(p2, 4, bw5.a, toStepId);
      L_45:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_4c;
      L_4c:
        if (if-eqz(entryReason)) goto L_58;
      L_50:
        p1.A(p2, 5, bw5.a, entryReason);
      L_58:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_5f;
      L_5f:
        if (if-eqz(isFirstStep)) goto L_6b;
      L_63:
        p1.A(p2, 6, z30.a, isFirstStep);
      L_6b:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_72;
      L_72:
        if (if-eqz(isLastStep)) goto L_7e;
      L_76:
        p1.A(p2, 7, z30.a, isLastStep);
      L_7e:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_85;
      L_85:
        if (if-eqz(experimentId)) goto L_92;
      L_89:
        p1.A(p2, 8, bw5.a, experimentId);
      L_92:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_99;
      L_99:
        if (if-eqz(experimentVariant)) goto L_a6;
      L_9d:
        p1.A(p2, 9, bw5.a, experimentVariant);
      L_a6:
        p1.E(p2);
        if (if-eqz(lp0.E(..))) goto L_ad;
      L_ad:
        if (if-eqz(isLastVariantStep)) goto L_ba;
      L_b1:
        p1.A(p2, 10, z30.a, isLastVariantStep);
      L_ba:
        return;
    }

    public final String component1() {
        return workflowId;
    }

    public final String component10() {
        return experimentVariant;
    }

    public final Boolean component11() {
        return isLastVariantStep;
    }

    public final String component2() {
        return stepId;
    }

    public final String component3() {
        return traceId;
    }

    public final String component4() {
        return fromStepId;
    }

    public final String component5() {
        return toStepId;
    }

    public final String component6() {
        return entryReason;
    }

    public final Boolean component7() {
        return isFirstStep;
    }

    public final Boolean component8() {
        return isLastStep;
    }

    public final String component9() {
        return experimentId;
    }

    public final BackendEvent$Workflows$Properties copy(String p0, String p1, String p2, String p3, String p4, String p5, Boolean p6, Boolean p7, String p8, String p9, Boolean p10) {
        p0.getClass();
        p1.getClass();
        new BackendEvent$Workflows$Properties(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return new BackendEvent$Workflows$Properties(..);
    }

    public boolean equals(Object p0) {
        if (if-ne(this, p0)) goto L_4;
        return 1;
      L_4:
        if (if-nez(v1)) goto L_a;
        return 0;
      L_a:
        Intrinsics.c(workflowId, workflowId);
        if (if-nez(Intrinsics.c(..))) goto L_17;
        return 0;
      L_17:
        Intrinsics.c(stepId, stepId);
        if (if-nez(Intrinsics.c(..))) goto L_22;
        return 0;
      L_22:
        Intrinsics.c(traceId, traceId);
        if (if-nez(Intrinsics.c(..))) goto L_2d;
        return 0;
      L_2d:
        Intrinsics.c(fromStepId, fromStepId);
        if (if-nez(Intrinsics.c(..))) goto L_38;
        return 0;
      L_38:
        Intrinsics.c(toStepId, toStepId);
        if (if-nez(Intrinsics.c(..))) goto L_43;
        return 0;
      L_43:
        Intrinsics.c(entryReason, entryReason);
        if (if-nez(Intrinsics.c(..))) goto L_4e;
        return 0;
      L_4e:
        Intrinsics.c(isFirstStep, isFirstStep);
        if (if-nez(Intrinsics.c(..))) goto L_59;
        return 0;
      L_59:
        Intrinsics.c(isLastStep, isLastStep);
        if (if-nez(Intrinsics.c(..))) goto L_64;
        return 0;
      L_64:
        Intrinsics.c(experimentId, experimentId);
        if (if-nez(Intrinsics.c(..))) goto L_6f;
        return 0;
      L_6f:
        Intrinsics.c(experimentVariant, experimentVariant);
        if (if-nez(Intrinsics.c(..))) goto L_7a;
        return 0;
      L_7a:
        Intrinsics.c(isLastVariantStep, isLastVariantStep);
        if (if-nez(Intrinsics.c(..))) goto L_85;
        return 0;
      L_85:
        return 1;
    }

    public final String getEntryReason() {
        return entryReason;
    }

    public final String getExperimentId() {
        return experimentId;
    }

    public final String getExperimentVariant() {
        return experimentVariant;
    }

    public final String getFromStepId() {
        return fromStepId;
    }

    public final String getStepId() {
        return stepId;
    }

    public final String getToStepId() {
        return toStepId;
    }

    public final String getTraceId() {
        return traceId;
    }

    public final String getWorkflowId() {
        return workflowId;
    }

    public int hashCode() {
        workflowId.hashCode();
        xp5.f(String.hashCode(..), stepId, 31);
        if (if-nez(traceId)) goto L_16;
      L_16:
        0.hashCode();
      L_1a:
        if (if-nez(fromStepId)) goto L_22;
      L_22:
        0.hashCode();
      L_26:
        if (if-nez(toStepId)) goto L_2e;
      L_2e:
        0.hashCode();
      L_32:
        if (if-nez(entryReason)) goto L_3a;
      L_3a:
        0.hashCode();
      L_3e:
        if (if-nez(isFirstStep)) goto L_46;
      L_46:
        0.hashCode();
      L_4a:
        if (if-nez(isLastStep)) goto L_52;
      L_52:
        0.hashCode();
      L_56:
        if (if-nez(experimentId)) goto L_5e;
      L_5e:
        0.hashCode();
      L_62:
        if (if-nez(experimentVariant)) goto L_6a;
      L_6a:
        0.hashCode();
      L_6e:
        if (if-nez(isLastVariantStep)) goto L_75;
      L_75:
        isLastVariantStep.hashCode();
      L_79:
        return xp5.f(..);
    }

    public final Boolean isFirstStep() {
        return isFirstStep;
    }

    public final Boolean isLastStep() {
        return isLastStep;
    }

    public final Boolean isLastVariantStep() {
        return isLastVariantStep;
    }

    public String toString() {
        new StringBuilder("Properties(workflowId=");
        new StringBuilder(..).append(workflowId);
        new StringBuilder(..).append(", stepId=");
        new StringBuilder(..).append(stepId);
        new StringBuilder(..).append(", traceId=");
        new StringBuilder(..).append(traceId);
        new StringBuilder(..).append(", fromStepId=");
        new StringBuilder(..).append(fromStepId);
        new StringBuilder(..).append(", toStepId=");
        new StringBuilder(..).append(toStepId);
        new StringBuilder(..).append(", entryReason=");
        new StringBuilder(..).append(entryReason);
        new StringBuilder(..).append(", isFirstStep=");
        new StringBuilder(..).append(isFirstStep);
        new StringBuilder(..).append(", isLastStep=");
        new StringBuilder(..).append(isLastStep);
        new StringBuilder(..).append(", experimentId=");
        new StringBuilder(..).append(experimentId);
        new StringBuilder(..).append(", experimentVariant=");
        new StringBuilder(..).append(experimentVariant);
        new StringBuilder(..).append(", isLastVariantStep=");
        new StringBuilder(..).append(isLastVariantStep);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Properties$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$Properties$$serializer {
    public static final BackendEvent$Workflows$Properties$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendEvent$Workflows$Properties$$serializer();
        INSTANCE = new BackendEvent$Workflows$Properties$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.events.BackendEvent.Workflows.Properties", new BackendEvent$Workflows$Properties$$serializer(..), 11);
        PluginGeneratedSerialDescriptor.j("workflow_id", 0);
        PluginGeneratedSerialDescriptor.j("step_id", 0);
        PluginGeneratedSerialDescriptor.j("trace_id", 1);
        PluginGeneratedSerialDescriptor.j("from_step_id", 1);
        PluginGeneratedSerialDescriptor.j("to_step_id", 1);
        PluginGeneratedSerialDescriptor.j("entry_reason", 1);
        PluginGeneratedSerialDescriptor.j("is_first_step", 1);
        PluginGeneratedSerialDescriptor.j("is_last_step", 1);
        PluginGeneratedSerialDescriptor.j("experiment_id", 1);
        PluginGeneratedSerialDescriptor.j("experiment_variant", 1);
        PluginGeneratedSerialDescriptor.j("is_last_variant_step", 1);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendEvent$Workflows$Properties$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(z30.a);
        np3.H(z30.a);
        np3.H(bw5.a);
        np3.H(bw5.a);
        np3.H(z30.a);
        return 11;
    }

    public BackendEvent$Workflows$Properties deserialize(Decoder p0) {
        p0.getClass();
        BackendEvent$Workflows$Properties$$serializer.getDescriptor();
        p0.a(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
      L_1c:
        if (if-eqz(1)) goto L_d0;
        Decoder.a(..).u(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
        l61.f(kp0.u(..));
        return 0;
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 10, z30.a, 0);
      L_38:
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 9, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 8, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 7, z30.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 6, z30.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 5, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 4, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 3, bw5.a, 0);
        Decoder.a(..).a0(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 2, bw5.a, 0);
        Decoder.a(..).r(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 1);
        Decoder.a(..).r(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..), 0);
      L_d0:
        Decoder.a(..).b(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
        new BackendEvent$Workflows$Properties(0, kp0.r(..), kp0.r(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), kp0.a0(..), 0);
        return new BackendEvent$Workflows$Properties(..);
    }

    public Object deserialize(Decoder p0) {
        BackendEvent$Workflows$Properties$$serializer.deserialize(p0);
        return BackendEvent$Workflows$Properties$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendEvent$Workflows$Properties$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendEvent$Workflows$Properties p1) {
        p0.getClass();
        p1.getClass();
        BackendEvent$Workflows$Properties$$serializer.getDescriptor();
        p0.a(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
        BackendEvent$Workflows$Properties.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendEvent$Workflows$Properties$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendEvent$Workflows$Properties$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendEvent$Workflows$Properties$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendEvent$Workflows$Properties$Companion {
    private BackendEvent$Workflows$Properties$Companion() {
        new Object();
        return;
    }

    public BackendEvent$Workflows$Properties$Companion(DefaultConstructorMarker p0) {
        new BackendEvent$Workflows$Properties$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendEvent$Workflows$Properties$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.AppClass_004 (orig: BackendStoredEvent$Ad)
// ============================================================
// Original DEX symbol: com.revenuecat.purchases.common.events.AppClass_004
package com.revenuecat.purchases.common.events;

public final class AppClass_004 /* orig: BackendStoredEvent$Ad */ extends BackendStoredEvent {
    public static final BackendStoredEvent$Ad$Companion Companion;
    private final BackendEvent$Ad event;

    static <clinit>() {
        new BackendStoredEvent$Ad$Companion(0);
        Companion = new BackendStoredEvent$Ad$Companion(..);
        return;
    }

    public BackendStoredEvent$Ad(int p0, BackendEvent$Ad p1, ih5 p2) {
        if (if-ne(1, v0)) goto L_b;
        new BackendStoredEvent(p0, p2);
        event = p1;
        return;
      L_b:
        BackendStoredEvent$Ad$$serializer.getDescriptor();
        de4.H(p0, 1, BackendStoredEvent$Ad$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendStoredEvent$Ad(BackendEvent$Ad p0) {
        p0.getClass();
        new BackendStoredEvent(0);
        event = p0;
        return;
    }

    public static BackendStoredEvent$Ad copy$default(BackendStoredEvent$Ad p0, BackendEvent$Ad p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(event);
        return BackendStoredEvent$Ad.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(BackendStoredEvent$Ad p0, lp0 p1, SerialDescriptor p2) {
        BackendStoredEvent.write$Self(p0, p1, p2);
        p1.V(p2, 0, BackendEvent$Ad$$serializer.INSTANCE, event);
        return;
    }

    public final BackendEvent$Ad component1() {
        return event;
    }

    public final BackendStoredEvent$Ad copy(BackendEvent$Ad p0) {
        p0.getClass();
        new BackendStoredEvent$Ad(p0);
        return new BackendStoredEvent$Ad(..);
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
        return 1;
    }

    public final BackendEvent$Ad getEvent() {
        return event;
    }

    public int hashCode() {
        event.hashCode();
        return BackendEvent$Ad.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Ad(event=");
        new StringBuilder(..).append(event);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Ad$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Ad$$serializer {
    public static final BackendStoredEvent$Ad$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendStoredEvent$Ad$$serializer();
        INSTANCE = new BackendStoredEvent$Ad$$serializer(..);
        new PluginGeneratedSerialDescriptor("ad", new BackendStoredEvent$Ad$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("event", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendStoredEvent$Ad$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public BackendStoredEvent$Ad deserialize(Decoder p0) {
        p0.getClass();
        BackendStoredEvent$Ad$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Ad$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(BackendStoredEvent$Ad$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(BackendStoredEvent$Ad$$serializer.getDescriptor(..), 0, BackendEvent$Ad$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(BackendStoredEvent$Ad$$serializer.getDescriptor(..));
        new BackendStoredEvent$Ad(1, kp0.c0(..), 0);
        return new BackendStoredEvent$Ad(..);
    }

    public Object deserialize(Decoder p0) {
        BackendStoredEvent$Ad$$serializer.deserialize(p0);
        return BackendStoredEvent$Ad$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendStoredEvent$Ad$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendStoredEvent$Ad p1) {
        p0.getClass();
        p1.getClass();
        BackendStoredEvent$Ad$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Ad$$serializer.getDescriptor(..));
        BackendStoredEvent$Ad.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendStoredEvent$Ad$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendStoredEvent$Ad$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendStoredEvent$Ad$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Ad$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Ad$Companion {
    private BackendStoredEvent$Ad$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$Ad$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$Ad$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendStoredEvent$Ad$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Checkpoint
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Checkpoint extends BackendStoredEvent {
    public static final BackendStoredEvent$Checkpoint$Companion Companion;
    private final BackendEvent$Checkpoint event;

    static <clinit>() {
        new BackendStoredEvent$Checkpoint$Companion(0);
        Companion = new BackendStoredEvent$Checkpoint$Companion(..);
        return;
    }

    public BackendStoredEvent$Checkpoint(int p0, BackendEvent$Checkpoint p1, ih5 p2) {
        if (if-ne(1, v0)) goto L_b;
        new BackendStoredEvent(p0, p2);
        event = p1;
        return;
      L_b:
        BackendStoredEvent$Checkpoint$$serializer.getDescriptor();
        de4.H(p0, 1, BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendStoredEvent$Checkpoint(BackendEvent$Checkpoint p0) {
        p0.getClass();
        new BackendStoredEvent(0);
        event = p0;
        return;
    }

    public static BackendStoredEvent$Checkpoint copy$default(BackendStoredEvent$Checkpoint p0, BackendEvent$Checkpoint p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(event);
        return BackendStoredEvent$Checkpoint.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(BackendStoredEvent$Checkpoint p0, lp0 p1, SerialDescriptor p2) {
        BackendStoredEvent.write$Self(p0, p1, p2);
        p1.V(p2, 0, BackendEvent$Checkpoint$$serializer.INSTANCE, event);
        return;
    }

    public final BackendEvent$Checkpoint component1() {
        return event;
    }

    public final BackendStoredEvent$Checkpoint copy(BackendEvent$Checkpoint p0) {
        p0.getClass();
        new BackendStoredEvent$Checkpoint(p0);
        return new BackendStoredEvent$Checkpoint(..);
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
        return 1;
    }

    public final BackendEvent$Checkpoint getEvent() {
        return event;
    }

    public int hashCode() {
        event.hashCode();
        return BackendEvent$Checkpoint.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Checkpoint(event=");
        new StringBuilder(..).append(event);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Checkpoint$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Checkpoint$$serializer {
    public static final BackendStoredEvent$Checkpoint$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendStoredEvent$Checkpoint$$serializer();
        INSTANCE = new BackendStoredEvent$Checkpoint$$serializer(..);
        new PluginGeneratedSerialDescriptor("checkpoint", new BackendStoredEvent$Checkpoint$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("event", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendStoredEvent$Checkpoint$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public BackendStoredEvent$Checkpoint deserialize(Decoder p0) {
        p0.getClass();
        BackendStoredEvent$Checkpoint$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..), 0, BackendEvent$Checkpoint$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
        new BackendStoredEvent$Checkpoint(1, kp0.c0(..), 0);
        return new BackendStoredEvent$Checkpoint(..);
    }

    public Object deserialize(Decoder p0) {
        BackendStoredEvent$Checkpoint$$serializer.deserialize(p0);
        return BackendStoredEvent$Checkpoint$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendStoredEvent$Checkpoint$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendStoredEvent$Checkpoint p1) {
        p0.getClass();
        p1.getClass();
        BackendStoredEvent$Checkpoint$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
        BackendStoredEvent$Checkpoint.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendStoredEvent$Checkpoint$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendStoredEvent$Checkpoint$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Checkpoint$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Checkpoint$Companion {
    private BackendStoredEvent$Checkpoint$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$Checkpoint$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$Checkpoint$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendStoredEvent$Checkpoint$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Companion {
    private BackendStoredEvent$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$Companion();
        return;
    }

    private final KSerializer get$cachedSerializer() {
        BackendStoredEvent.access$get$cachedSerializer$delegate$cp();
        y63.getValue();
        return y63.getValue(..);
    }

    public final KSerializer serializer() {
        BackendStoredEvent$Companion.get$cachedSerializer();
        return BackendStoredEvent$Companion.get$cachedSerializer(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Companion$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class BackendStoredEvent$Companion$1 extends Lambda {
    public static final BackendStoredEvent$Companion$1 INSTANCE;

    static <clinit>() {
        new BackendStoredEvent$Companion$1();
        INSTANCE = new BackendStoredEvent$Companion$1(..);
        return;
    }

    public BackendStoredEvent$Companion$1() {
        new Lambda(0);
        return;
    }

    public Object invoke() {
        BackendStoredEvent$Companion$1.invoke();
        return BackendStoredEvent$Companion$1.invoke(..);
    }

    public final KSerializer invoke() {
        f35.a.getOrCreateKotlinClass(BackendStoredEvent.class);
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Ad.class);
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Checkpoint.class);
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$CustomPaywall.class);
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$CustomerCenter.class);
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Paywalls.class);
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Workflows.class);
        new ke5("com.revenuecat.purchases.common.events.BackendStoredEvent", g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), g35.getOrCreateKotlinClass(..), 4);
        return new ke5(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$CustomPaywall
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$CustomPaywall extends BackendStoredEvent {
    public static final BackendStoredEvent$CustomPaywall$Companion Companion;
    private final BackendEvent$CustomPaywall event;

    static <clinit>() {
        new BackendStoredEvent$CustomPaywall$Companion(0);
        Companion = new BackendStoredEvent$CustomPaywall$Companion(..);
        return;
    }

    public BackendStoredEvent$CustomPaywall(int p0, BackendEvent$CustomPaywall p1, ih5 p2) {
        if (if-ne(1, v0)) goto L_b;
        new BackendStoredEvent(p0, p2);
        event = p1;
        return;
      L_b:
        BackendStoredEvent$CustomPaywall$$serializer.getDescriptor();
        de4.H(p0, 1, BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendStoredEvent$CustomPaywall(BackendEvent$CustomPaywall p0) {
        p0.getClass();
        new BackendStoredEvent(0);
        event = p0;
        return;
    }

    public static BackendStoredEvent$CustomPaywall copy$default(BackendStoredEvent$CustomPaywall p0, BackendEvent$CustomPaywall p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(event);
        return BackendStoredEvent$CustomPaywall.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(BackendStoredEvent$CustomPaywall p0, lp0 p1, SerialDescriptor p2) {
        BackendStoredEvent.write$Self(p0, p1, p2);
        p1.V(p2, 0, BackendEvent$CustomPaywall$$serializer.INSTANCE, event);
        return;
    }

    public final BackendEvent$CustomPaywall component1() {
        return event;
    }

    public final BackendStoredEvent$CustomPaywall copy(BackendEvent$CustomPaywall p0) {
        p0.getClass();
        new BackendStoredEvent$CustomPaywall(p0);
        return new BackendStoredEvent$CustomPaywall(..);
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
        return 1;
    }

    public final BackendEvent$CustomPaywall getEvent() {
        return event;
    }

    public int hashCode() {
        event.hashCode();
        return BackendEvent$CustomPaywall.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomPaywall(event=");
        new StringBuilder(..).append(event);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$CustomPaywall$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$CustomPaywall$$serializer {
    public static final BackendStoredEvent$CustomPaywall$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendStoredEvent$CustomPaywall$$serializer();
        INSTANCE = new BackendStoredEvent$CustomPaywall$$serializer(..);
        new PluginGeneratedSerialDescriptor("custom_paywall_event", new BackendStoredEvent$CustomPaywall$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("event", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendStoredEvent$CustomPaywall$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public BackendStoredEvent$CustomPaywall deserialize(Decoder p0) {
        p0.getClass();
        BackendStoredEvent$CustomPaywall$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..), 0, BackendEvent$CustomPaywall$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
        new BackendStoredEvent$CustomPaywall(1, kp0.c0(..), 0);
        return new BackendStoredEvent$CustomPaywall(..);
    }

    public Object deserialize(Decoder p0) {
        BackendStoredEvent$CustomPaywall$$serializer.deserialize(p0);
        return BackendStoredEvent$CustomPaywall$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendStoredEvent$CustomPaywall$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendStoredEvent$CustomPaywall p1) {
        p0.getClass();
        p1.getClass();
        BackendStoredEvent$CustomPaywall$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
        BackendStoredEvent$CustomPaywall.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendStoredEvent$CustomPaywall$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendStoredEvent$CustomPaywall$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$CustomPaywall$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$CustomPaywall$Companion {
    private BackendStoredEvent$CustomPaywall$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$CustomPaywall$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$CustomPaywall$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendStoredEvent$CustomPaywall$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$CustomerCenter
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$CustomerCenter extends BackendStoredEvent {
    public static final BackendStoredEvent$CustomerCenter$Companion Companion;
    private final BackendEvent$CustomerCenter event;

    static <clinit>() {
        new BackendStoredEvent$CustomerCenter$Companion(0);
        Companion = new BackendStoredEvent$CustomerCenter$Companion(..);
        return;
    }

    public BackendStoredEvent$CustomerCenter(int p0, BackendEvent$CustomerCenter p1, ih5 p2) {
        if (if-ne(1, v0)) goto L_b;
        new BackendStoredEvent(p0, p2);
        event = p1;
        return;
      L_b:
        BackendStoredEvent$CustomerCenter$$serializer.getDescriptor();
        de4.H(p0, 1, BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendStoredEvent$CustomerCenter(BackendEvent$CustomerCenter p0) {
        p0.getClass();
        new BackendStoredEvent(0);
        event = p0;
        return;
    }

    public static BackendStoredEvent$CustomerCenter copy$default(BackendStoredEvent$CustomerCenter p0, BackendEvent$CustomerCenter p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(event);
        return BackendStoredEvent$CustomerCenter.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(BackendStoredEvent$CustomerCenter p0, lp0 p1, SerialDescriptor p2) {
        BackendStoredEvent.write$Self(p0, p1, p2);
        p1.V(p2, 0, BackendEvent$CustomerCenter$$serializer.INSTANCE, event);
        return;
    }

    public final BackendEvent$CustomerCenter component1() {
        return event;
    }

    public final BackendStoredEvent$CustomerCenter copy(BackendEvent$CustomerCenter p0) {
        p0.getClass();
        new BackendStoredEvent$CustomerCenter(p0);
        return new BackendStoredEvent$CustomerCenter(..);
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
        return 1;
    }

    public final BackendEvent$CustomerCenter getEvent() {
        return event;
    }

    public int hashCode() {
        event.hashCode();
        return BackendEvent$CustomerCenter.hashCode(..);
    }

    public String toString() {
        new StringBuilder("CustomerCenter(event=");
        new StringBuilder(..).append(event);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$CustomerCenter$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$CustomerCenter$$serializer {
    public static final BackendStoredEvent$CustomerCenter$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendStoredEvent$CustomerCenter$$serializer();
        INSTANCE = new BackendStoredEvent$CustomerCenter$$serializer(..);
        new PluginGeneratedSerialDescriptor("customer_center", new BackendStoredEvent$CustomerCenter$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("event", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendStoredEvent$CustomerCenter$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public BackendStoredEvent$CustomerCenter deserialize(Decoder p0) {
        p0.getClass();
        BackendStoredEvent$CustomerCenter$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..), 0, BackendEvent$CustomerCenter$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
        new BackendStoredEvent$CustomerCenter(1, kp0.c0(..), 0);
        return new BackendStoredEvent$CustomerCenter(..);
    }

    public Object deserialize(Decoder p0) {
        BackendStoredEvent$CustomerCenter$$serializer.deserialize(p0);
        return BackendStoredEvent$CustomerCenter$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendStoredEvent$CustomerCenter$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendStoredEvent$CustomerCenter p1) {
        p0.getClass();
        p1.getClass();
        BackendStoredEvent$CustomerCenter$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
        BackendStoredEvent$CustomerCenter.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendStoredEvent$CustomerCenter$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendStoredEvent$CustomerCenter$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$CustomerCenter$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$CustomerCenter$Companion {
    private BackendStoredEvent$CustomerCenter$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$CustomerCenter$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$CustomerCenter$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendStoredEvent$CustomerCenter$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Paywalls
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Paywalls extends BackendStoredEvent {
    public static final BackendStoredEvent$Paywalls$Companion Companion;
    private final BackendEvent$Paywalls event;

    static <clinit>() {
        new BackendStoredEvent$Paywalls$Companion(0);
        Companion = new BackendStoredEvent$Paywalls$Companion(..);
        return;
    }

    public BackendStoredEvent$Paywalls(int p0, BackendEvent$Paywalls p1, ih5 p2) {
        if (if-ne(1, v0)) goto L_b;
        new BackendStoredEvent(p0, p2);
        event = p1;
        return;
      L_b:
        BackendStoredEvent$Paywalls$$serializer.getDescriptor();
        de4.H(p0, 1, BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendStoredEvent$Paywalls(BackendEvent$Paywalls p0) {
        p0.getClass();
        new BackendStoredEvent(0);
        event = p0;
        return;
    }

    public static BackendStoredEvent$Paywalls copy$default(BackendStoredEvent$Paywalls p0, BackendEvent$Paywalls p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(event);
        return BackendStoredEvent$Paywalls.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(BackendStoredEvent$Paywalls p0, lp0 p1, SerialDescriptor p2) {
        BackendStoredEvent.write$Self(p0, p1, p2);
        p1.V(p2, 0, BackendEvent$Paywalls$$serializer.INSTANCE, event);
        return;
    }

    public final BackendEvent$Paywalls component1() {
        return event;
    }

    public final BackendStoredEvent$Paywalls copy(BackendEvent$Paywalls p0) {
        p0.getClass();
        new BackendStoredEvent$Paywalls(p0);
        return new BackendStoredEvent$Paywalls(..);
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
        return 1;
    }

    public final BackendEvent$Paywalls getEvent() {
        return event;
    }

    public int hashCode() {
        event.hashCode();
        return BackendEvent$Paywalls.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Paywalls(event=");
        new StringBuilder(..).append(event);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Paywalls$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Paywalls$$serializer {
    public static final BackendStoredEvent$Paywalls$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendStoredEvent$Paywalls$$serializer();
        INSTANCE = new BackendStoredEvent$Paywalls$$serializer(..);
        new PluginGeneratedSerialDescriptor("paywalls", new BackendStoredEvent$Paywalls$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("event", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendStoredEvent$Paywalls$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public BackendStoredEvent$Paywalls deserialize(Decoder p0) {
        p0.getClass();
        BackendStoredEvent$Paywalls$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(BackendStoredEvent$Paywalls$$serializer.getDescriptor(..), 0, BackendEvent$Paywalls$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
        new BackendStoredEvent$Paywalls(1, kp0.c0(..), 0);
        return new BackendStoredEvent$Paywalls(..);
    }

    public Object deserialize(Decoder p0) {
        BackendStoredEvent$Paywalls$$serializer.deserialize(p0);
        return BackendStoredEvent$Paywalls$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendStoredEvent$Paywalls$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendStoredEvent$Paywalls p1) {
        p0.getClass();
        p1.getClass();
        BackendStoredEvent$Paywalls$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
        BackendStoredEvent$Paywalls.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendStoredEvent$Paywalls$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendStoredEvent$Paywalls$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Paywalls$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Paywalls$Companion {
    private BackendStoredEvent$Paywalls$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$Paywalls$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$Paywalls$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendStoredEvent$Paywalls$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Workflows
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Workflows extends BackendStoredEvent {
    public static final BackendStoredEvent$Workflows$Companion Companion;
    private final BackendEvent$Workflows event;

    static <clinit>() {
        new BackendStoredEvent$Workflows$Companion(0);
        Companion = new BackendStoredEvent$Workflows$Companion(..);
        return;
    }

    public BackendStoredEvent$Workflows(int p0, BackendEvent$Workflows p1, ih5 p2) {
        if (if-ne(1, v0)) goto L_b;
        new BackendStoredEvent(p0, p2);
        event = p1;
        return;
      L_b:
        BackendStoredEvent$Workflows$$serializer.getDescriptor();
        de4.H(p0, 1, BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
        throw 0;
    }

    public BackendStoredEvent$Workflows(BackendEvent$Workflows p0) {
        p0.getClass();
        new BackendStoredEvent(0);
        event = p0;
        return;
    }

    public static BackendStoredEvent$Workflows copy$default(BackendStoredEvent$Workflows p0, BackendEvent$Workflows p1, int p2, Object p3) {
        if (if-eqz(p2)) goto L_6;
      L_6:
        p0.copy(event);
        return BackendStoredEvent$Workflows.copy(..);
    }

    public static final void write$Self$purchases_defaultsRelease(BackendStoredEvent$Workflows p0, lp0 p1, SerialDescriptor p2) {
        BackendStoredEvent.write$Self(p0, p1, p2);
        p1.V(p2, 0, BackendEvent$Workflows$$serializer.INSTANCE, event);
        return;
    }

    public final BackendEvent$Workflows component1() {
        return event;
    }

    public final BackendStoredEvent$Workflows copy(BackendEvent$Workflows p0) {
        p0.getClass();
        new BackendStoredEvent$Workflows(p0);
        return new BackendStoredEvent$Workflows(..);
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
        return 1;
    }

    public final BackendEvent$Workflows getEvent() {
        return event;
    }

    public int hashCode() {
        event.hashCode();
        return BackendEvent$Workflows.hashCode(..);
    }

    public String toString() {
        new StringBuilder("Workflows(event=");
        new StringBuilder(..).append(event);
        new StringBuilder(..).append(41);
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Workflows$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Workflows$$serializer {
    public static final BackendStoredEvent$Workflows$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new BackendStoredEvent$Workflows$$serializer();
        INSTANCE = new BackendStoredEvent$Workflows$$serializer(..);
        new PluginGeneratedSerialDescriptor("workflows", new BackendStoredEvent$Workflows$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("event", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private BackendStoredEvent$Workflows$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        return 1;
    }

    public BackendStoredEvent$Workflows deserialize(Decoder p0) {
        p0.getClass();
        BackendStoredEvent$Workflows$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
      L_11:
        if (if-eqz(1)) goto L_2d;
        Decoder.a(..).u(BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_2b;
        if (if-nez(kp0.u(..))) goto L_27;
        Decoder.a(..).c0(BackendStoredEvent$Workflows$$serializer.getDescriptor(..), 0, BackendEvent$Workflows$$serializer.INSTANCE, 0);
      L_27:
        l61.f(kp0.u(..));
        return 0;
      L_2b:
      L_2d:
        Decoder.a(..).b(BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
        new BackendStoredEvent$Workflows(1, kp0.c0(..), 0);
        return new BackendStoredEvent$Workflows(..);
    }

    public Object deserialize(Decoder p0) {
        BackendStoredEvent$Workflows$$serializer.deserialize(p0);
        return BackendStoredEvent$Workflows$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return BackendStoredEvent$Workflows$$serializer.descriptor;
    }

    public void serialize(Encoder p0, BackendStoredEvent$Workflows p1) {
        p0.getClass();
        p1.getClass();
        BackendStoredEvent$Workflows$$serializer.getDescriptor();
        p0.a(BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
        BackendStoredEvent$Workflows.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
        Encoder.a(..).b(BackendStoredEvent$Workflows$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        BackendStoredEvent$Workflows$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.BackendStoredEvent$Workflows$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class BackendStoredEvent$Workflows$Companion {
    private BackendStoredEvent$Workflows$Companion() {
        new Object();
        return;
    }

    public BackendStoredEvent$Workflows$Companion(DefaultConstructorMarker p0) {
        new BackendStoredEvent$Workflows$Companion();
        return;
    }

    public final KSerializer serializer() {
        return BackendStoredEvent$Workflows$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class EventsManager$Companion {
    private EventsManager$Companion() {
        new Object();
        return;
    }

    public EventsManager$Companion(DefaultConstructorMarker p0) {
        new EventsManager$Companion();
        return;
    }

    public static void getEVENTS_TO_CLEAR_ON_LIMIT$annotations() {
        return;
    }

    public static void getFILE_SIZE_LIMIT_KB$annotations() {
        return;
    }

    private static void getJson$annotations() {
        return;
    }

    public final EventsFileHelper adEvents(FileHelper p0) {
        p0.getClass();
        new EventsFileHelper(p0, "RevenueCat/event_store/ad_event_store.jsonl", EventsManager$Companion$adEvents$1.INSTANCE, EventsManager$Companion$adEvents$2.INSTANCE);
        return new EventsFileHelper(..);
    }

    public final EventsFileHelper backendEvents(FileHelper p0) {
        p0.getClass();
        new EventsFileHelper(p0, "RevenueCat/event_store/event_store.jsonl", EventsManager$Companion$backendEvents$1.INSTANCE, EventsManager$Companion$backendEvents$2.INSTANCE);
        return new EventsFileHelper(..);
    }

    public final UUID getAppSessionID$purchases_defaultsRelease() {
        EventsManager.access$getAppSessionID$cp();
        return EventsManager.access$getAppSessionID$cp(..);
    }

    public final EventsFileHelper paywalls(FileHelper p0) {
        p0.getClass();
        new EventsManager$Companion$paywalls$2(PaywallStoredEvent.Companion);
        new EventsFileHelper(p0, "RevenueCat/paywall_event_store/paywall_event_store.jsonl", EventsManager$Companion$paywalls$1.INSTANCE, new EventsManager$Companion$paywalls$2(..));
        return new EventsFileHelper(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$adEvents$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$adEvents$1 extends Lambda {
    public static final EventsManager$Companion$adEvents$1 INSTANCE;

    static <clinit>() {
        new EventsManager$Companion$adEvents$1();
        INSTANCE = new EventsManager$Companion$adEvents$1(..);
        return;
    }

    public EventsManager$Companion$adEvents$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$adEvents$1.invoke(p0);
        return EventsManager$Companion$adEvents$1.invoke(..);
    }

    public final String invoke(BackendStoredEvent p0) {
        p0.getClass();
        EventsManager.access$getJson$cp();
        BackendStoredEvent.Companion.serializer();
        EventsManager.access$getJson$cp(..).d(BackendStoredEvent$Companion.serializer(..), p0);
        return xu2.d(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$adEvents$2
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$adEvents$2 extends Lambda {
    public static final EventsManager$Companion$adEvents$2 INSTANCE;

    static <clinit>() {
        new EventsManager$Companion$adEvents$2();
        INSTANCE = new EventsManager$Companion$adEvents$2(..);
        return;
    }

    public EventsManager$Companion$adEvents$2() {
        new Lambda(1);
        return;
    }

    public final BackendStoredEvent invoke(String p0) {
        p0.getClass();
        EventsManager.access$getJson$cp();
        BackendStoredEvent.Companion.serializer();
        EventsManager.access$getJson$cp(..).b(p0, BackendStoredEvent$Companion.serializer(..));
        return xu2.b(..);
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$adEvents$2.invoke(p0);
        return EventsManager$Companion$adEvents$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$backendEvents$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$backendEvents$1 extends Lambda {
    public static final EventsManager$Companion$backendEvents$1 INSTANCE;

    static <clinit>() {
        new EventsManager$Companion$backendEvents$1();
        INSTANCE = new EventsManager$Companion$backendEvents$1(..);
        return;
    }

    public EventsManager$Companion$backendEvents$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$backendEvents$1.invoke(p0);
        return EventsManager$Companion$backendEvents$1.invoke(..);
    }

    public final String invoke(BackendStoredEvent p0) {
        p0.getClass();
        EventsManager.access$getJson$cp();
        BackendStoredEvent.Companion.serializer();
        EventsManager.access$getJson$cp(..).d(BackendStoredEvent$Companion.serializer(..), p0);
        return xu2.d(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$backendEvents$2
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$backendEvents$2 extends Lambda {
    public static final EventsManager$Companion$backendEvents$2 INSTANCE;

    static <clinit>() {
        new EventsManager$Companion$backendEvents$2();
        INSTANCE = new EventsManager$Companion$backendEvents$2(..);
        return;
    }

    public EventsManager$Companion$backendEvents$2() {
        new Lambda(1);
        return;
    }

    public final BackendStoredEvent invoke(String p0) {
        p0.getClass();
        EventsManager.access$getJson$cp();
        BackendStoredEvent.Companion.serializer();
        EventsManager.access$getJson$cp(..).b(p0, BackendStoredEvent$Companion.serializer(..));
        return xu2.b(..);
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$backendEvents$2.invoke(p0);
        return EventsManager$Companion$backendEvents$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$json$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$json$1 extends Lambda {
    public static final EventsManager$Companion$json$1 INSTANCE;

    static <clinit>() {
        new EventsManager$Companion$json$1();
        INSTANCE = new EventsManager$Companion$json$1(..);
        return;
    }

    public EventsManager$Companion$json$1() {
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$json$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(gv2 p0) {
        p0.getClass();
        new a();
        f35.a.getOrCreateKotlinClass(BackendStoredEvent.class);
        new l81(g35.getOrCreateKotlinClass(..));
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$CustomerCenter.class);
        BackendStoredEvent$CustomerCenter$Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendStoredEvent$CustomerCenter$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Paywalls.class);
        BackendStoredEvent$Paywalls$Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendStoredEvent$Paywalls$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Ad.class);
        BackendStoredEvent$Ad.Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendStoredEvent$Ad$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$CustomPaywall.class);
        BackendStoredEvent$CustomPaywall$Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendStoredEvent$CustomPaywall$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Checkpoint.class);
        BackendStoredEvent$Checkpoint$Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendStoredEvent$Checkpoint$Companion.serializer(..));
        f35.a.getOrCreateKotlinClass(BackendStoredEvent$Workflows.class);
        BackendStoredEvent$Workflows$Companion.serializer();
        new l81(..).N(g35.getOrCreateKotlinClass(..), BackendStoredEvent$Workflows$Companion.serializer(..));
        new l81(..).x(new a(..));
        new a(..).f();
        h = a.f(..);
        b = 0;
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$paywalls$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$paywalls$1 extends FunctionReferenceImpl {
    public static final EventsManager$Companion$paywalls$1 INSTANCE;

    static <clinit>() {
        new EventsManager$Companion$paywalls$1();
        INSTANCE = new EventsManager$Companion$paywalls$1(..);
        return;
    }

    public EventsManager$Companion$paywalls$1() {
        new FunctionReferenceImpl(1, PaywallStoredEvent.class, "toString", "toString()Ljava/lang/String;", 0);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$paywalls$1.invoke(p0);
        return EventsManager$Companion$paywalls$1.invoke(..);
    }

    public final String invoke(PaywallStoredEvent p0) {
        p0.getClass();
        p0.toString();
        return PaywallStoredEvent.toString(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$Companion$paywalls$2
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$Companion$paywalls$2 extends FunctionReferenceImpl {
    public EventsManager$Companion$paywalls$2(Object p0) {
        new FunctionReference(1, p0, PaywallStoredEvent$Companion.class, "fromString", "fromString(Ljava/lang/String;)Lcom/revenuecat/purchases/paywalls/events/PaywallStoredEvent;", 0);
        return;
    }

    public final PaywallStoredEvent invoke(String p0) {
        p0.getClass();
        receiver.fromString(p0);
        return PaywallStoredEvent$Companion.fromString(..);
    }

    public Object invoke(Object p0) {
        EventsManager$Companion$paywalls$2.invoke(p0);
        return EventsManager$Companion$paywalls$2.invoke(..);
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$debugEventListener$callback$1$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$debugEventListener$callback$1$1 extends Lambda {
    final DebugEventListener $listener;

    public EventsManager$debugEventListener$callback$1$1(DebugEventListener p0) {
        $listener = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$debugEventListener$callback$1$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(DebugEvent p0) {
        p0.getClass();
        $listener.onDebugEventReceived(p0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushEvents$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushEvents$1 extends Lambda {
    final Delay $delay;
    final EventsManager this$0;

    public EventsManager$flushEvents$1(EventsManager p0, Delay p1) {
        this$0 = p0;
        $delay = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushEvents$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        EventsManager.access$getFlushInProgress$p(this$0);
        AtomicBoolean.getAndSet(1);
        if (if-eqz(AtomicBoolean.getAndSet(..))) goto L_2c;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_59;
        new StringBuilder("[Purchases] - ");
        g.v(LogLevel.DEBUG, new StringBuilder(..), LogWrapperKt.getCurrentLogHandler(..), "Flush already in progress.");
        return;
      L_2c:
        this$0.getDebugEventListener();
        if (if-eqz(EventsManager.getDebugEventListener(..))) goto L_40;
        new DebugEvent(DebugEventName.FLUSH_STARTED, 0, 2, 0);
        DebugEventListener.onDebugEventReceived(new DebugEvent(..));
      L_40:
        EventsManager.access$flushNextBatch(this$0, new StringBuilder(..), $delay);
        EventsManager.access$getLegacyFlushTriggered$p(this$0);
        if (if-nez(EventsManager.access$getLegacyFlushTriggered$p(..))) goto L_59;
        EventsManager.access$setLegacyFlushTriggered$p(this$0, new StringBuilder(..));
        EventsManager.access$flushLegacyEvents(this$0);
      L_59:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushLegacyEvents$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushLegacyEvents$1 extends Lambda {
    final EventsFileHelper $legacyEventsFileHelper;
    final EventsManager this$0;

    public EventsManager$flushLegacyEvents$1(EventsManager p0, EventsFileHelper p1) {
        this$0 = p0;
        $legacyEventsFileHelper = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushLegacyEvents$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        EventsManager.access$getLegacyPaywallsStoredEvents(this$0);
        CollectionsKt.L(EventsManager.access$getLegacyPaywallsStoredEvents(..));
        ok0.p(CollectionsKt.L(..), 10);
        new ArrayList(ok0.p(..));
        CollectionsKt.L(..).iterator();
      L_19:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_32;
        ArrayList.iterator(..).next();
        Iterator.next(..).toBackendEvent();
        new BackendStoredEvent$Paywalls(PaywallStoredEvent.toBackendEvent(..));
        new ArrayList(..).add(new BackendStoredEvent$Paywalls(..));
      L_32:
        CollectionsKt.L(..).isEmpty();
        if (if-eqz(ArrayList.isEmpty(..))) goto L_62;
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_61;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "No legacy events to sync. Skipping legacy flush.");
      L_61:
        return;
      L_62:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_97;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("Legacy event flush: posting ");
        new ArrayList(..).size();
        new StringBuilder(..).append(ArrayList.size(..));
        new StringBuilder(..).append(" events.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_97:
        EventsManager.access$getPostEvents$p(this$0);
        ok0.p(new ArrayList(..), 10);
        new ArrayList(ok0.p(..));
        new ArrayList(..).iterator();
      L_aa:
        ArrayList.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_be;
        ArrayList.iterator(..).next();
        BackendStoredEventKt.toBackendEvent(Iterator.next(..));
        new ArrayList(..).add(BackendStoredEventKt.toBackendEvent(..));
      L_be:
        new EventsRequest(new ArrayList(..));
        new EventsManager$flushLegacyEvents$1$4(this$0, $legacyEventsFileHelper, LogWrapperKt.getCurrentLogHandler(..));
        new EventsManager$flushLegacyEvents$1$5(this$0, $legacyEventsFileHelper, LogWrapperKt.getCurrentLogHandler(..));
        v52.invoke(new EventsRequest(..), Delay.LONG, new EventsManager$flushLegacyEvents$1$4(..), new EventsManager$flushLegacyEvents$1$5(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushLegacyEvents$1$4
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushLegacyEvents$1$4 extends Lambda {
    final EventsFileHelper $legacyEventsFileHelper;
    final List $storedLegacyEventsWithNullValues;
    final EventsManager this$0;

    public EventsManager$flushLegacyEvents$1$4(EventsManager p0, EventsFileHelper p1, List p2) {
        this$0 = p0;
        $legacyEventsFileHelper = p1;
        $storedLegacyEventsWithNullValues = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushLegacyEvents$1$4.invoke();
        return Unit.a;
    }

    public final void invoke() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_29;
        new StringBuilder("[Purchases] - ");
        LogLevel.VERBOSE.name();
        new StringBuilder(..).append(Enum.name(..));
        new StringBuilder(..).toString();
        LogHandler.v(StringBuilder.toString(..), "Legacy event flush: success.");
      L_29:
        new EventsManager$flushLegacyEvents$1$4$2($legacyEventsFileHelper, $storedLegacyEventsWithNullValues);
        EventsManager.enqueue$default(this$0, 0, new EventsManager$flushLegacyEvents$1$4$2(..), 1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushLegacyEvents$1$4$2
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushLegacyEvents$1$4$2 extends Lambda {
    final EventsFileHelper $legacyEventsFileHelper;
    final List $storedLegacyEventsWithNullValues;

    public EventsManager$flushLegacyEvents$1$4$2(EventsFileHelper p0, List p1) {
        $legacyEventsFileHelper = p0;
        $storedLegacyEventsWithNullValues = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushLegacyEvents$1$4$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        $storedLegacyEventsWithNullValues.size();
        $legacyEventsFileHelper.clear(List.size(..));
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushLegacyEvents$1$5
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushLegacyEvents$1$5 extends Lambda {
    final EventsFileHelper $legacyEventsFileHelper;
    final List $storedLegacyEventsWithNullValues;
    final EventsManager this$0;

    public EventsManager$flushLegacyEvents$1$5(EventsManager p0, EventsFileHelper p1, List p2) {
        this$0 = p0;
        $legacyEventsFileHelper = p1;
        $storedLegacyEventsWithNullValues = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.booleanValue();
        EventsManager$flushLegacyEvents$1$5.invoke(p0, Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, boolean p1) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("Legacy event flush error: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        new EventsManager$flushLegacyEvents$1$5$2(p1, $legacyEventsFileHelper, $storedLegacyEventsWithNullValues);
        EventsManager.enqueue$default(this$0, 0, new EventsManager$flushLegacyEvents$1$5$2(..), 1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushLegacyEvents$1$5$2
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushLegacyEvents$1$5$2 extends Lambda {
    final EventsFileHelper $legacyEventsFileHelper;
    final boolean $shouldMarkAsSynced;
    final List $storedLegacyEventsWithNullValues;

    public EventsManager$flushLegacyEvents$1$5$2(boolean p0, EventsFileHelper p1, List p2) {
        $shouldMarkAsSynced = p0;
        $legacyEventsFileHelper = p1;
        $storedLegacyEventsWithNullValues = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushLegacyEvents$1$5$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($shouldMarkAsSynced)) goto L_f;
        $storedLegacyEventsWithNullValues.size();
        $legacyEventsFileHelper.clear(List.size(..));
      L_f:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushNextBatch$5
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushNextBatch$5 extends Lambda {
    final int $batchNumber;
    final long $batchStartTimeMillis;
    final Delay $delay;
    final List $storedEventsWithNullValues;
    final EventsManager this$0;

    public EventsManager$flushNextBatch$5(EventsManager p0, int p1, long p2, List p3, Delay p4) {
        this$0 = p0;
        $batchNumber = p1;
        $batchStartTimeMillis = p2;
        $storedEventsWithNullValues = p3;
        $delay = p4;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushNextBatch$5.invoke();
        return Unit.a;
    }

    public final void invoke() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.VERBOSE);
        if (if-gtz(Enum.compareTo(..))) goto L_35;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.VERBOSE, new StringBuilder(..));
        new StringBuilder("New event flush (batch ");
        new StringBuilder(..).append($batchNumber);
        new StringBuilder(..).append("): success.");
        new StringBuilder(..).toString();
        LogHandler.v(db0.g(..), StringBuilder.toString(..));
      L_35:
        this$0.getDebugEventListener();
        if (if-eqz(EventsManager.getDebugEventListener(..))) goto L_6e;
        String.valueOf($batchNumber);
        new Pair("batch_number", String.valueOf(..));
        System.currentTimeMillis();
        String.valueOf(System.currentTimeMillis(..), v6);
        new Pair("elapsed_millis", String.valueOf(..));
        c.f(Pair.<init>(..));
        new DebugEvent(DebugEventName.FLUSH_COMPLETED, c.f(..));
        DebugEventListener.onDebugEventReceived(new DebugEvent(..));
      L_6e:
        new EventsManager$flushNextBatch$5$2(this$0, $storedEventsWithNullValues, $batchNumber, $delay);
        EventsManager.enqueue$default(this$0, 0, new EventsManager$flushNextBatch$5$2(..), 1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushNextBatch$5$2
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushNextBatch$5$2 extends Lambda {
    final int $batchNumber;
    final Delay $delay;
    final List $storedEventsWithNullValues;
    final EventsManager this$0;

    public EventsManager$flushNextBatch$5$2(EventsManager p0, List p1, int p2, Delay p3) {
        this$0 = p0;
        $storedEventsWithNullValues = p1;
        $batchNumber = p2;
        $delay = p3;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushNextBatch$5$2.invoke();
        return Unit.a;
    }

    public final void invoke() {
        EventsManager.access$getFileHelper$p(this$0);
        $storedEventsWithNullValues.size();
        EventsFileHelper.clear(List.size(..));
        EventsManager.access$flushNextBatch(this$0, $batchNumber, $delay);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushNextBatch$6
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushNextBatch$6 extends Lambda {
    final int $batchNumber;
    final List $storedEventsWithNullValues;
    final EventsManager this$0;

    public EventsManager$flushNextBatch$6(EventsManager p0, int p1, List p2) {
        this$0 = p0;
        $batchNumber = p1;
        $storedEventsWithNullValues = p2;
        new Lambda(2);
        return;
    }

    public Object invoke(Object p0, Object p1) {
        p1.booleanValue();
        EventsManager$flushNextBatch$6.invoke(p0, Boolean.booleanValue(..));
        return Unit.a;
    }

    public final void invoke(PurchasesError p0, boolean p1) {
        p0.getClass();
        LogWrapperKt.getCurrentLogHandler();
        new StringBuilder("New event flush (batch ");
        new StringBuilder(..).append($batchNumber);
        new StringBuilder(..).append(") error: ");
        new StringBuilder(..).append(p0);
        new StringBuilder(..).append(46);
        new StringBuilder(..).toString();
        LogHandler.e("[Purchases] - ERROR", StringBuilder.toString(..), 0);
        this$0.getDebugEventListener();
        if (if-eqz(EventsManager.getDebugEventListener(..))) goto L_63;
        new MapBuilder();
        p0.getCode();
        PurchasesError.getCode(..).name();
        new MapBuilder(..).put("errorCode", Enum.name(..));
        p0.getUnderlyingErrorMessage();
        if (if-eqz(PurchasesError.getUnderlyingErrorMessage(..))) goto L_57;
        pw5.D(80, PurchasesError.getUnderlyingErrorMessage(..));
        new MapBuilder(..).put("underlyingErrorMessage", pw5.D(..));
      L_57:
        new MapBuilder(..).b();
        new DebugEvent(DebugEventName.FLUSH_ERROR, MapBuilder.b(..));
        DebugEventListener.onDebugEventReceived(new DebugEvent(..));
      L_63:
        new EventsManager$flushNextBatch$6$3(p1, this$0, $storedEventsWithNullValues);
        EventsManager.enqueue$default(this$0, 0, new EventsManager$flushNextBatch$6$3(..), 1, 0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$flushNextBatch$6$3
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$flushNextBatch$6$3 extends Lambda {
    final boolean $shouldMarkAsSynced;
    final List $storedEventsWithNullValues;
    final EventsManager this$0;

    public EventsManager$flushNextBatch$6$3(boolean p0, EventsManager p1, List p2) {
        $shouldMarkAsSynced = p0;
        this$0 = p1;
        $storedEventsWithNullValues = p2;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$flushNextBatch$6$3.invoke();
        return Unit.a;
    }

    public final void invoke() {
        if (if-eqz($shouldMarkAsSynced)) goto L_13;
        EventsManager.access$getFileHelper$p(this$0);
        $storedEventsWithNullValues.size();
        EventsFileHelper.clear(List.size(..));
      L_13:
        EventsManager.access$onFlushComplete(this$0);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$getLegacyPaywallsStoredEvents$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$getLegacyPaywallsStoredEvents$1 extends Lambda {
    final Ref$ObjectRef $events;

    public EventsManager$getLegacyPaywallsStoredEvents$1(Ref$ObjectRef p0) {
        $events = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$getLegacyPaywallsStoredEvents$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Sequence p0) {
        p0.getClass();
        a.s(p0, 50);
        a.t(a.s(..));
        d = a.t(..);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$getStoredEvents$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$getStoredEvents$1 extends Lambda {
    final Ref$ObjectRef $events;

    public EventsManager$getStoredEvents$1(Ref$ObjectRef p0) {
        $events = p0;
        new Lambda(1);
        return;
    }

    public Object invoke(Object p0) {
        EventsManager$getStoredEvents$1.invoke(p0);
        return Unit.a;
    }

    public final void invoke(Sequence p0) {
        p0.getClass();
        a.s(p0, 50);
        a.t(a.s(..));
        d = a.t(..);
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsManager$track$1
// ============================================================
package com.revenuecat.purchases.common.events;

final class EventsManager$track$1 extends Lambda {
    final FeatureEvent $event;
    final EventsManager this$0;

    public EventsManager$track$1(FeatureEvent p0, EventsManager p1) {
        $event = p0;
        this$0 = p1;
        new Lambda(0);
        return;
    }

    public Object invoke() {
        EventsManager$track$1.invoke();
        return Unit.a;
    }

    public final void invoke() {
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(LogLevel.DEBUG);
        if (if-gtz(Enum.compareTo(..))) goto L_30;
        new StringBuilder("[Purchases] - ");
        db0.g(LogLevel.DEBUG, new StringBuilder(..));
        new StringBuilder("Tracking event: ");
        new StringBuilder(..).append($event);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_30:
        if (if-eqz(LogWrapperKt.getCurrentLogHandler(..))) goto L_48;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        BackendStoredEventKt.toBackendStoredEvent($event, IdentityManager.getCurrentAppUserID(..));
      L_48:
        if (if-eqz(IdentityManager.getCurrentAppUserID(..))) goto L_6b;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        EventsManager.access$getAppSessionID$p(this$0);
        UUID.toString();
        UUID.toString(..).getClass();
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), IdentityManager.getCurrentAppUserID(..), UUID.toString(..));
      L_6b:
        if (if-eqz(IdentityManager.getCurrentAppUserID(..))) goto L_8e;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        EventsManager.access$getAppSessionID$p(this$0);
        UUID.toString();
        UUID.toString(..).getClass();
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), IdentityManager.getCurrentAppUserID(..), UUID.toString(..));
      L_8e:
        if (if-eqz(IdentityManager.getCurrentAppUserID(..))) goto L_b0;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        EventsManager.access$getAppSessionID$p(this$0);
        UUID.toString();
        UUID.toString(..).getClass();
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), IdentityManager.getCurrentAppUserID(..), UUID.toString(..));
      L_b0:
        if (if-eqz(IdentityManager.getCurrentAppUserID(..))) goto L_d2;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        EventsManager.access$getAppSessionID$p(this$0);
        UUID.toString();
        UUID.toString(..).getClass();
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), IdentityManager.getCurrentAppUserID(..), UUID.toString(..));
      L_d2:
        if (if-eqz(IdentityManager.getCurrentAppUserID(..))) goto L_f4;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        EventsManager.access$getAppSessionID$p(this$0);
        UUID.toString();
        UUID.toString(..).getClass();
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), IdentityManager.getCurrentAppUserID(..), UUID.toString(..));
      L_f4:
        if (if-eqz(IdentityManager.getCurrentAppUserID(..))) goto L_109;
        EventsManager.access$getIdentityManager$p(this$0);
        IdentityManager.getCurrentAppUserID();
        BackendStoredEventKt.toBackendStoredEvent(BackendStoredEventKt.toBackendStoredEvent(..), IdentityManager.getCurrentAppUserID(..));
      L_109:
      L_10a:
        if (if-eqz(0)) goto L_128;
        EventsManager.access$checkFileSizeAndClearIfNeeded(this$0);
        EventsManager.access$getFileHelper$p(this$0);
        EventsFileHelper.appendEvent(0);
        $event.isPriorityEvent();
        if (if-eqz(FeatureEvent.isPriorityEvent(..))) goto L_152;
        EventsManager.access$performPriorityFlush(this$0);
        return;
      L_128:
        LogWrapperKt.getCurrentLogHandler();
        Config.INSTANCE.getLogLevel();
        Config.getLogLevel(..).compareTo(EventsManager.access$getFileHelper$p(..));
        if (if-gtz(Enum.compareTo(..))) goto L_152;
        new StringBuilder("[Purchases] - ");
        db0.g(EventsManager.access$getFileHelper$p(..), new StringBuilder(..));
        new StringBuilder("Backend event not implemented for: ");
        new StringBuilder(..).append($event);
        new StringBuilder(..).toString();
        LogHandler.d(db0.g(..), StringBuilder.toString(..));
      L_152:
        return;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsRequest$$serializer
// ============================================================
package com.revenuecat.purchases.common.events;

public final class EventsRequest$$serializer {
    public static final EventsRequest$$serializer INSTANCE;
    private static final PluginGeneratedSerialDescriptor descriptor;

    static <clinit>() {
        new EventsRequest$$serializer();
        INSTANCE = new EventsRequest$$serializer(..);
        new PluginGeneratedSerialDescriptor("com.revenuecat.purchases.common.events.EventsRequest", new EventsRequest$$serializer(..), 1);
        PluginGeneratedSerialDescriptor.j("events", 0);
        descriptor = new PluginGeneratedSerialDescriptor(..);
        return;
    }

    private EventsRequest$$serializer() {
        new Object();
        return;
    }

    public KSerializer[] childSerializers() {
        EventsRequest.access$get$childSerializers$cp();
        return 1;
    }

    public EventsRequest deserialize(Decoder p0) {
        p0.getClass();
        EventsRequest$$serializer.getDescriptor();
        p0.a(EventsRequest$$serializer.getDescriptor(..));
        EventsRequest.access$get$childSerializers$cp();
      L_15:
        if (if-eqz(1)) goto L_33;
        Decoder.a(..).u(EventsRequest$$serializer.getDescriptor(..));
        if (if-eq(kp0.u(..), -1)) goto L_31;
        if (if-nez(kp0.u(..))) goto L_2d;
        Decoder.a(..).c0(EventsRequest$$serializer.getDescriptor(..), 0, 0, 0);
      L_2d:
        l61.f(kp0.u(..));
        return 0;
      L_31:
      L_33:
        Decoder.a(..).b(EventsRequest$$serializer.getDescriptor(..));
        new EventsRequest(1, kp0.c0(..), 0);
        return new EventsRequest(..);
    }

    public Object deserialize(Decoder p0) {
        EventsRequest$$serializer.deserialize(p0);
        return EventsRequest$$serializer.deserialize(..);
    }

    public SerialDescriptor getDescriptor() {
        return EventsRequest$$serializer.descriptor;
    }

    public void serialize(Encoder p0, EventsRequest p1) {
        p0.getClass();
        p1.getClass();
        EventsRequest$$serializer.getDescriptor();
        p0.a(EventsRequest$$serializer.getDescriptor(..));
        EventsRequest.write$Self$purchases_defaultsRelease(p1, Encoder.a(..), EventsRequest$$serializer.getDescriptor(..));
        Encoder.a(..).b(EventsRequest$$serializer.getDescriptor(..));
        return;
    }

    public void serialize(Encoder p0, Object p1) {
        EventsRequest$$serializer.serialize(p0, p1);
        return;
    }

    public KSerializer[] typeParametersSerializers() {
        return vr0.d;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.EventsRequest$Companion
// ============================================================
package com.revenuecat.purchases.common.events;

public final class EventsRequest$Companion {
    private EventsRequest$Companion() {
        new Object();
        return;
    }

    public EventsRequest$Companion(DefaultConstructorMarker p0) {
        new EventsRequest$Companion();
        return;
    }

    public final KSerializer serializer() {
        return EventsRequest$$serializer.INSTANCE;
    }

}


// ============================================================
// CLASS: com.revenuecat.purchases.common.events.FeatureEvent$DefaultImpls
// ============================================================
package com.revenuecat.purchases.common.events;

public final class FeatureEvent$DefaultImpls {
    public static boolean isPriorityEvent(FeatureEvent p0) {
        FeatureEvent.access$isPriorityEvent$jd(p0);
        return FeatureEvent.access$isPriorityEvent$jd(..);
    }

}

