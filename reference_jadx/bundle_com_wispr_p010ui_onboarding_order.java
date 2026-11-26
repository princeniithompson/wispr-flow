
// ===== FILE: com/wispr/p010ui/onboarding/order/DefaultOnboardingStepOrder.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.util.FlowLoggerKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function1;
import p000.db0;
import p000.f35;
import p000.sb2;
import p000.w31;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR.\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f\u0012\u0004\u0012\u00020\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/DefaultOnboardingStepOrder;", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "<init>", "()V", "Ljavax/inject/Inject;", "firstStep", "Lcom/wispr/ui/onboarding/OnboardingStep;", "getFirstStep", "()Lcom/wispr/ui/onboarding/OnboardingStep;", "identity", "", "getIdentity", "()Ljava/lang/String;", "transitions", "", "Ljava/lang/Class;", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "progressMap", "", "getNextStep", "currentStep", "context", "getProgress", "step", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "isReachable", "", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DefaultOnboardingStepOrder implements OnboardingStepOrder {
    public static final int $stable = 0;
    public static final String IDENTITY = "default";
    private static final String TAG = "DefaultOnboardingStepOrder";
    private final OnboardingStep firstStep = OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.INSTANCE;
    private final String identity = "default";
    private final Map<Class<? extends OnboardingStep>, Float> progressMap;
    private final Map<Class<? extends OnboardingStep>, Function1<OnboardingStepContext, OnboardingStep>> transitions;

    public DefaultOnboardingStepOrder() {
        sb2 sb2Var = new sb2(14);
        sb2Var.m18999a(new Pair(OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.class, new w31(4)));
        sb2Var.m18999a(new Pair(OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.class, new w31(8)));
        sb2Var.m18999a(new Pair(OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.class, new w31(9)));
        sb2Var.m18999a(new Pair(OnboardingStep.LanguageSetupStep.class, new w31(10)));
        sb2Var.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.class, new w31(11)));
        sb2Var.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.class, new w31(12)));
        sb2Var.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.class, new w31(0)));
        sb2Var.m18999a(new Pair(OnboardingStep.EducateAboutPermissionsStep.class, new w31(1)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.class, new w31(2)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.class, new w31(3)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.class, new w31(5)));
        sb2Var.m18999a(new Pair(OnboardingStep.PreRequestPrivacyNoticeStep.class, new w31(6)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.class, new w31(7)));
        WrapUpStepOrder wrapUpStepOrder = WrapUpStepOrder.INSTANCE;
        sb2Var.m19006h(wrapUpStepOrder.getTransitions());
        ArrayList arrayList = sb2Var.f37412a;
        this.transitions = C3248c.m14837e((Pair[]) arrayList.toArray(new Pair[arrayList.size()]));
        sb2 sb2Var2 = new sb2(27);
        Float m9154d = db0.m9154d(OnboardingStep.LanguageSetupStep.class, db0.m9154d(OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.class, db0.m9154d(OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.class, db0.m9154d(OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.class, Float.valueOf(0.025f), sb2Var2, 0.05f), sb2Var2, 0.075f), sb2Var2, 0.1f), sb2Var2, 0.15f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.MicRequestDeniedStep.class, m9154d));
        Float valueOf = Float.valueOf(0.175f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep.class, valueOf));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep.class, valueOf));
        Float m9154d2 = db0.m9154d(OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep.class, valueOf, sb2Var2, 0.2f), sb2Var2, 0.25f), sb2Var2, 0.3f);
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingStep.class, m9154d2));
        Float m9154d3 = db0.m9154d(OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.class, db0.m9154d(OnboardingStep.EducateAboutPermissionsStep.class, db0.m9154d(OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.class, db0.m9154d(OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.class, db0.m9154d(OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingFailedStep.class, m9154d2, sb2Var2, 0.35f), sb2Var2, 0.4f), sb2Var2, 0.5f), sb2Var2, 0.55f), sb2Var2, 0.65f);
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.class, m9154d3));
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.class, m9154d3));
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.class, db0.m9154d(OnboardingStep.PreRequestPrivacyNoticeStep.class, Float.valueOf(0.7f), sb2Var2, 0.75f)));
        sb2Var2.m19006h(wrapUpStepOrder.getProgress());
        ArrayList arrayList2 = sb2Var2.f37412a;
        this.progressMap = C3248c.m14837e((Pair[]) arrayList2.toArray(new Pair[arrayList2.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$0(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$1(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$10(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PreRequestPrivacyNoticeStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$11(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$12(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return new OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$2(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.LanguageSetupStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final OnboardingStep transitions$lambda$3(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return new OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$4(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$5(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$6(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.EducateAboutPermissionsStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$7(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$8(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$9(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getFirstStep() {
        return this.firstStep;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public String getIdentity() {
        return this.identity;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getNextStep(OnboardingStep currentStep, OnboardingStepContext context) {
        currentStep.getClass();
        context.getClass();
        Function1<OnboardingStepContext, OnboardingStep> function1 = this.transitions.get(currentStep.getClass());
        if (function1 != null) {
            return (OnboardingStep) function1.invoke(context);
        }
        return null;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public float getProgress(OnboardingStep step, float fallback) {
        step.getClass();
        Float f = this.progressMap.get(step.getClass());
        if (f != null) {
            return f.floatValue();
        }
        FlowLoggerKt.logw$default(TAG, "#onboarding getProgress() has no mapping for " + f35.f17688a.getOrCreateKotlinClass(step.getClass()).getSimpleName() + "; using fallback " + fallback, (Throwable) null, 4, (Object) null);
        return fallback;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public boolean isReachable(OnboardingStep step) {
        step.getClass();
        return this.progressMap.containsKey(step.getClass());
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/DefaultOnboardingStepOrder_Factory.java =====
package com.wispr.p010ui.onboarding.order;

import p000.x31;
import p000.xw4;

/* loaded from: classes3.dex */
public final class DefaultOnboardingStepOrder_Factory implements xw4 {
    public static DefaultOnboardingStepOrder_Factory create() {
        return x31.f42030a;
    }

    public static DefaultOnboardingStepOrder newInstance() {
        return new DefaultOnboardingStepOrder();
    }

    @Override // p000.yw4
    public DefaultOnboardingStepOrder get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/LatchingOnboardingStepOrder.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagsState;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.k53;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/LatchingOnboardingStepOrder;", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "active", "()Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "fallbackOrder", "", "latchArm", "()Z", "", "resetLatch", "()V", "Lcom/wispr/ui/onboarding/OnboardingStep;", "step", "isReachable", "(Lcom/wispr/ui/onboarding/OnboardingStep;)Z", "currentStep", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "context", "getNextStep", "(Lcom/wispr/ui/onboarding/OnboardingStep;Lcom/wispr/ui/onboarding/order/OnboardingStepContext;)Lcom/wispr/ui/onboarding/OnboardingStep;", "", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "getProgress", "(Lcom/wispr/ui/onboarding/OnboardingStep;F)F", "Lcom/wispr/analytics/AnalyticsInteractor;", "cached", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "", "cachedLoadCount", "I", "cachedFallback", "latched", "Z", "getFirstStep", "()Lcom/wispr/ui/onboarding/OnboardingStep;", "firstStep", "", "getIdentity", "()Ljava/lang/String;", "identity", "Companion", "k53", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LatchingOnboardingStepOrder implements OnboardingStepOrder {
    public static final int $stable = 8;
    private static final k53 Companion = new k53();

    @Deprecated
    public static final String VARIANT_TEST = "test";
    private final AnalyticsInteractor analyticsInteractor;
    private OnboardingStepOrder cached;
    private OnboardingStepOrder cachedFallback;
    private int cachedLoadCount;
    private boolean latched;

    public LatchingOnboardingStepOrder(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.cachedLoadCount = -1;
    }

    private final synchronized OnboardingStepOrder active() {
        OnboardingStepOrder onboardingStepOrder = this.cached;
        if (onboardingStepOrder != null && (this.latched || FeatureFlagsState.INSTANCE.getLoadCount() == this.cachedLoadCount)) {
            return onboardingStepOrder;
        }
        OnboardingStepOrder onboardingTiyPttRevampStepOrder = Intrinsics.m14858c(this.analyticsInteractor.onboardingTiyPttRevampVariantName(), "test") ? new OnboardingTiyPttRevampStepOrder() : fallbackOrder();
        this.cached = onboardingTiyPttRevampStepOrder;
        this.cachedLoadCount = FeatureFlagsState.INSTANCE.getLoadCount();
        return onboardingTiyPttRevampStepOrder;
    }

    private final OnboardingStepOrder fallbackOrder() {
        OnboardingStepOrder onboardingStepOrder = this.cachedFallback;
        if (onboardingStepOrder == null) {
            onboardingStepOrder = this.analyticsInteractor.isOnboardingIntroPreLoginEnabled() ? new OnboardingIntroPreLoginStepOrder() : new DefaultOnboardingStepOrder();
            this.cachedFallback = onboardingStepOrder;
        }
        return onboardingStepOrder;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getFirstStep() {
        return active().getFirstStep();
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public String getIdentity() {
        return active().getIdentity();
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getNextStep(OnboardingStep currentStep, OnboardingStepContext context) {
        currentStep.getClass();
        context.getClass();
        return active().getNextStep(currentStep, context);
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public float getProgress(OnboardingStep step, float fallback) {
        step.getClass();
        return active().getProgress(step, fallback);
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public boolean isReachable(OnboardingStep step) {
        step.getClass();
        return active().isReachable(step);
    }

    public final synchronized boolean latchArm() {
        if (this.latched) {
            return false;
        }
        active();
        this.latched = true;
        return true;
    }

    public final synchronized void resetLatch() {
        this.latched = false;
        this.cached = null;
        this.cachedLoadCount = -1;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/LatchingOnboardingStepOrder_Factory.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class LatchingOnboardingStepOrder_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private LatchingOnboardingStepOrder_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static LatchingOnboardingStepOrder_Factory create(xw4 xw4Var) {
        return new LatchingOnboardingStepOrder_Factory(xw4Var);
    }

    public static LatchingOnboardingStepOrder newInstance(AnalyticsInteractor analyticsInteractor) {
        return new LatchingOnboardingStepOrder(analyticsInteractor);
    }

    @Override // p000.yw4
    public LatchingOnboardingStepOrder get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingIntroPreLoginStepOrder.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.util.FlowLoggerKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function1;
import p000.d04;
import p000.db0;
import p000.f35;
import p000.sb2;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR.\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f\u0012\u0004\u0012\u00020\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/OnboardingIntroPreLoginStepOrder;", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "<init>", "()V", "Ljavax/inject/Inject;", "firstStep", "Lcom/wispr/ui/onboarding/OnboardingStep;", "getFirstStep", "()Lcom/wispr/ui/onboarding/OnboardingStep;", "identity", "", "getIdentity", "()Ljava/lang/String;", "transitions", "", "Ljava/lang/Class;", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "progressMap", "", "getNextStep", "currentStep", "context", "getProgress", "step", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "isReachable", "", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingIntroPreLoginStepOrder implements OnboardingStepOrder {
    public static final int $stable = 0;
    public static final String IDENTITY = "intro_pre_login";
    private static final String TAG = "OnboardingIntroPreLoginStepOrder";
    private final OnboardingStep firstStep = OnboardingStep.LanguageSetupStep.INSTANCE;
    private final String identity = IDENTITY;
    private final Map<Class<? extends OnboardingStep>, Float> progressMap;
    private final Map<Class<? extends OnboardingStep>, Function1<OnboardingStepContext, OnboardingStep>> transitions;

    public OnboardingIntroPreLoginStepOrder() {
        sb2 sb2Var = new sb2(11);
        sb2Var.m18999a(new Pair(OnboardingStep.LanguageSetupStep.class, new d04(14)));
        sb2Var.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.class, new d04(15)));
        sb2Var.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.class, new d04(16)));
        sb2Var.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.class, new d04(17)));
        sb2Var.m18999a(new Pair(OnboardingStep.EducateAboutPermissionsStep.class, new d04(18)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.class, new d04(19)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.class, new d04(20)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.class, new d04(21)));
        sb2Var.m18999a(new Pair(OnboardingStep.PreRequestPrivacyNoticeStep.class, new d04(22)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.class, new d04(23)));
        WrapUpStepOrder wrapUpStepOrder = WrapUpStepOrder.INSTANCE;
        sb2Var.m19006h(wrapUpStepOrder.getTransitions());
        ArrayList arrayList = sb2Var.f37412a;
        this.transitions = C3248c.m14837e((Pair[]) arrayList.toArray(new Pair[arrayList.size()]));
        sb2 sb2Var2 = new sb2(24);
        Float m9154d = db0.m9154d(OnboardingStep.LanguageSetupStep.class, Float.valueOf(0.025f), sb2Var2, 0.1f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.MicRequestDeniedStep.class, m9154d));
        Float valueOf = Float.valueOf(0.125f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep.class, valueOf));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep.class, valueOf));
        Float m9154d2 = db0.m9154d(OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep.class, valueOf, sb2Var2, 0.15f), sb2Var2, 0.25f), sb2Var2, 0.3f);
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingStep.class, m9154d2));
        Float m9154d3 = db0.m9154d(OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.class, db0.m9154d(OnboardingStep.EducateAboutPermissionsStep.class, db0.m9154d(OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.class, db0.m9154d(OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.class, db0.m9154d(OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingFailedStep.class, m9154d2, sb2Var2, 0.35f), sb2Var2, 0.4f), sb2Var2, 0.5f), sb2Var2, 0.55f), sb2Var2, 0.65f);
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.class, m9154d3));
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.class, m9154d3));
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.class, db0.m9154d(OnboardingStep.PreRequestPrivacyNoticeStep.class, Float.valueOf(0.7f), sb2Var2, 0.75f)));
        sb2Var2.m19006h(wrapUpStepOrder.getProgress());
        ArrayList arrayList2 = sb2Var2.f37412a;
        this.progressMap = C3248c.m14837e((Pair[]) arrayList2.toArray(new Pair[arrayList2.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final OnboardingStep transitions$lambda$0(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return new OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$1(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$2(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$3(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.EducateAboutPermissionsStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$4(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$5(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$6(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$7(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PreRequestPrivacyNoticeStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$8(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$9(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return new OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep(false, 1, null);
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getFirstStep() {
        return this.firstStep;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public String getIdentity() {
        return this.identity;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getNextStep(OnboardingStep currentStep, OnboardingStepContext context) {
        currentStep.getClass();
        context.getClass();
        Function1<OnboardingStepContext, OnboardingStep> function1 = this.transitions.get(currentStep.getClass());
        if (function1 != null) {
            return (OnboardingStep) function1.invoke(context);
        }
        return null;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public float getProgress(OnboardingStep step, float fallback) {
        step.getClass();
        Float f = this.progressMap.get(step.getClass());
        if (f != null) {
            return f.floatValue();
        }
        FlowLoggerKt.logw$default(TAG, "#onboarding getProgress() has no mapping for " + f35.f17688a.getOrCreateKotlinClass(step.getClass()).getSimpleName() + "; using fallback " + fallback, (Throwable) null, 4, (Object) null);
        return fallback;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public boolean isReachable(OnboardingStep step) {
        step.getClass();
        return this.progressMap.containsKey(step.getClass());
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingIntroPreLoginStepOrder_Factory.java =====
package com.wispr.p010ui.onboarding.order;

import p000.o74;
import p000.xw4;

/* loaded from: classes3.dex */
public final class OnboardingIntroPreLoginStepOrder_Factory implements xw4 {
    public static OnboardingIntroPreLoginStepOrder_Factory create() {
        return o74.f33097a;
    }

    public static OnboardingIntroPreLoginStepOrder newInstance() {
        return new OnboardingIntroPreLoginStepOrder();
    }

    @Override // p000.yw4
    public OnboardingIntroPreLoginStepOrder get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingOrderModule.java =====
package com.wispr.p010ui.onboarding.order;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\bÊ\u0001\u0002\b\nÊ\u0001\u0010\b\u000b\u0012\f\b\f\u0012\b\b\fJ\u0004\b\t0\rÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\t"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/OnboardingOrderModule;", "", "<init>", "()V", "provideOnboardingStepOrder", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "latching", "Lcom/wispr/ui/onboarding/order/LatchingOnboardingStepOrder;", "Ldagger/Provides;", "ui", "Ldagger/Module;", "Ldagger/hilt/InstallIn;", "value", "Ldagger/hilt/components/SingletonComponent;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingOrderModule {
    public static final int $stable = 0;
    public static final OnboardingOrderModule INSTANCE = new OnboardingOrderModule();

    private OnboardingOrderModule() {
    }

    public final OnboardingStepOrder provideOnboardingStepOrder(LatchingOnboardingStepOrder latching) {
        latching.getClass();
        return latching;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingOrderModule_ProvideOnboardingStepOrderFactory.java =====
package com.wispr.p010ui.onboarding.order;

import p000.xw4;
import p000.yd4;

/* loaded from: classes3.dex */
public final class OnboardingOrderModule_ProvideOnboardingStepOrderFactory implements xw4 {
    private final xw4 latchingProvider;

    private OnboardingOrderModule_ProvideOnboardingStepOrderFactory(xw4 xw4Var) {
        this.latchingProvider = xw4Var;
    }

    public static OnboardingOrderModule_ProvideOnboardingStepOrderFactory create(xw4 xw4Var) {
        return new OnboardingOrderModule_ProvideOnboardingStepOrderFactory(xw4Var);
    }

    public static OnboardingStepOrder provideOnboardingStepOrder(LatchingOnboardingStepOrder latchingOnboardingStepOrder) {
        OnboardingStepOrder provideOnboardingStepOrder = OnboardingOrderModule.INSTANCE.provideOnboardingStepOrder(latchingOnboardingStepOrder);
        yd4.m21231f(provideOnboardingStepOrder);
        return provideOnboardingStepOrder;
    }

    @Override // p000.yw4
    public OnboardingStepOrder get() {
        return provideOnboardingStepOrder((LatchingOnboardingStepOrder) this.latchingProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingStepContext.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.work.PendingWorkQuestions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "", "hasAttributionItems", "", "workQuestions", "Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "<init>", "(ZLcom/wispr/ui/onboarding/work/PendingWorkQuestions;)V", "getHasAttributionItems", "()Z", "getWorkQuestions", "()Lcom/wispr/ui/onboarding/work/PendingWorkQuestions;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OnboardingStepContext {
    public static final int $stable = PendingWorkQuestions.$stable;
    private final boolean hasAttributionItems;
    private final PendingWorkQuestions workQuestions;

    public /* synthetic */ OnboardingStepContext(boolean z, PendingWorkQuestions pendingWorkQuestions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? PendingWorkQuestions.INSTANCE.getNONE() : pendingWorkQuestions);
    }

    public static /* synthetic */ OnboardingStepContext copy$default(OnboardingStepContext onboardingStepContext, boolean z, PendingWorkQuestions pendingWorkQuestions, int i, Object obj) {
        if ((i & 1) != 0) {
            z = onboardingStepContext.hasAttributionItems;
        }
        if ((i & 2) != 0) {
            pendingWorkQuestions = onboardingStepContext.workQuestions;
        }
        return onboardingStepContext.copy(z, pendingWorkQuestions);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getHasAttributionItems() {
        return this.hasAttributionItems;
    }

    /* renamed from: component2, reason: from getter */
    public final PendingWorkQuestions getWorkQuestions() {
        return this.workQuestions;
    }

    public final OnboardingStepContext copy(boolean hasAttributionItems, PendingWorkQuestions workQuestions) {
        workQuestions.getClass();
        return new OnboardingStepContext(hasAttributionItems, workQuestions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingStepContext)) {
            return false;
        }
        OnboardingStepContext onboardingStepContext = (OnboardingStepContext) other;
        return this.hasAttributionItems == onboardingStepContext.hasAttributionItems && Intrinsics.m14858c(this.workQuestions, onboardingStepContext.workQuestions);
    }

    public final boolean getHasAttributionItems() {
        return this.hasAttributionItems;
    }

    public final PendingWorkQuestions getWorkQuestions() {
        return this.workQuestions;
    }

    public int hashCode() {
        return this.workQuestions.hashCode() + (Boolean.hashCode(this.hasAttributionItems) * 31);
    }

    public String toString() {
        return "OnboardingStepContext(hasAttributionItems=" + this.hasAttributionItems + ", workQuestions=" + this.workQuestions + ")";
    }

    public OnboardingStepContext(boolean z, PendingWorkQuestions pendingWorkQuestions) {
        pendingWorkQuestions.getClass();
        this.hasAttributionItems = z;
        this.workQuestions = pendingWorkQuestions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnboardingStepContext() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingStepOrder.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H&J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0014À\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "", "firstStep", "Lcom/wispr/ui/onboarding/OnboardingStep;", "getFirstStep", "()Lcom/wispr/ui/onboarding/OnboardingStep;", "identity", "", "getIdentity", "()Ljava/lang/String;", "isReachable", "", "step", "getNextStep", "currentStep", "context", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "getProgress", "", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface OnboardingStepOrder {
    OnboardingStep getFirstStep();

    String getIdentity();

    OnboardingStep getNextStep(OnboardingStep currentStep, OnboardingStepContext context);

    float getProgress(OnboardingStep step, float fallback);

    boolean isReachable(OnboardingStep step);
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingTiyPttRevampStepOrder.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.util.FlowLoggerKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;
import p000.f35;
import p000.r74;
import p000.sb2;

@Metadata(m14735d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\b\u0007\u001a\u0002\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR.\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000f\u0012\u0004\u0012\u00020\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/OnboardingTiyPttRevampStepOrder;", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "<init>", "()V", "Ljavax/inject/Inject;", "firstStep", "Lcom/wispr/ui/onboarding/OnboardingStep;", "getFirstStep", "()Lcom/wispr/ui/onboarding/OnboardingStep;", "identity", "", "getIdentity", "()Ljava/lang/String;", "transitions", "", "Ljava/lang/Class;", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "progressMap", "", "getNextStep", "currentStep", "context", "getProgress", "step", WeeklyWordLimitsSnapshot.SOURCE_FALLBACK, "isReachable", "", "Companion", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingTiyPttRevampStepOrder implements OnboardingStepOrder {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String IDENTITY = "tiy_ptt_revamp";
    private static final String TAG = "OnboardingTiyPttRevampStepOrder";
    private final OnboardingStep firstStep = OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.INSTANCE;
    private final String identity = IDENTITY;
    private final Map<Class<? extends OnboardingStep>, Float> progressMap;
    private final Map<Class<? extends OnboardingStep>, Function1<OnboardingStepContext, OnboardingStep>> transitions;

    public OnboardingTiyPttRevampStepOrder() {
        sb2 sb2Var = new sb2(17);
        sb2Var.m18999a(new Pair(OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.class, new r74(3)));
        sb2Var.m18999a(new Pair(OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.class, new r74(16)));
        sb2Var.m18999a(new Pair(OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.class, new r74(17)));
        sb2Var.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep.class, new r74(18)));
        sb2Var.m18999a(new Pair(OnboardingStep.TiyValueRepStep.EmailCompletedStep.class, new r74(4)));
        sb2Var.m18999a(new Pair(OnboardingStep.TiyValueRepStep.EmailSkippedStep.class, new r74(5)));
        sb2Var.m18999a(new Pair(OnboardingStep.TiyValueRepStep.NotesCompletedStep.class, new r74(6)));
        sb2Var.m18999a(new Pair(OnboardingStep.TiyValueRepStep.NotesSkippedStep.class, new r74(7)));
        sb2Var.m18999a(new Pair(OnboardingStep.TiyAllSetStep.class, new r74(8)));
        sb2Var.m18999a(new Pair(OnboardingStep.LanguageSetupStep.class, new r74(9)));
        sb2Var.m18999a(new Pair(OnboardingStep.EducateAboutPermissionsStep.class, new r74(10)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.class, new r74(11)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.class, new r74(12)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.class, new r74(13)));
        sb2Var.m18999a(new Pair(OnboardingStep.PreRequestPrivacyNoticeStep.class, new r74(14)));
        sb2Var.m18999a(new Pair(OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.class, new r74(15)));
        WrapUpStepOrder wrapUpStepOrder = WrapUpStepOrder.INSTANCE;
        sb2Var.m19006h(wrapUpStepOrder.getTransitions());
        ArrayList arrayList = sb2Var.f37412a;
        this.transitions = C3248c.m14837e((Pair[]) arrayList.toArray(new Pair[arrayList.size()]));
        sb2 sb2Var2 = new sb2(33);
        Float m9154d = db0.m9154d(OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep.class, db0.m9154d(OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.class, db0.m9154d(OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.class, db0.m9154d(OnboardingStep.OnboardingIntroStep.EducateVisibilityStep.class, Float.valueOf(0.025f), sb2Var2, 0.05f), sb2Var2, 0.075f), sb2Var2, 0.1f), sb2Var2, 0.1125f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep.class, m9154d));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep.class, m9154d));
        Float m9154d2 = db0.m9154d(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.MicRequestDeniedStep.class, m9154d, sb2Var2, 0.125f), sb2Var2, 0.1375f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep.class, m9154d2));
        sb2Var2.m18999a(new Pair(OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep.class, m9154d2));
        Float m9154d3 = db0.m9154d(OnboardingStep.TiyValueRepStep.EmailRecordingStep.class, db0.m9154d(OnboardingStep.TiyValueRepStep.EmailTapStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep.class, db0.m9154d(OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep.class, Float.valueOf(0.15f), sb2Var2, 0.175f), sb2Var2, 0.2f), sb2Var2, 0.225f), sb2Var2, 0.25f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TiyValueRepStep.EmailProcessingStep.class, m9154d3));
        sb2Var2.m18999a(new Pair(OnboardingStep.TiyValueRepStep.EmailFailedStep.class, m9154d3));
        Float valueOf = Float.valueOf(0.275f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TiyValueRepStep.EmailCompletedStep.class, valueOf));
        sb2Var2.m18999a(new Pair(OnboardingStep.TiyValueRepStep.EmailSkippedStep.class, valueOf));
        Float m9154d4 = db0.m9154d(OnboardingStep.TiyValueRepStep.NotesRecordingStep.class, db0.m9154d(OnboardingStep.TiyValueRepStep.NotesTapStep.class, Float.valueOf(0.3f), sb2Var2, 0.325f), sb2Var2, 0.35f);
        sb2Var2.m18999a(new Pair(OnboardingStep.TiyValueRepStep.NotesProcessingStep.class, m9154d4));
        sb2Var2.m18999a(new Pair(OnboardingStep.TiyValueRepStep.NotesFailedStep.class, m9154d4));
        sb2Var2.m18999a(new Pair(OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.class, db0.m9154d(OnboardingStep.PreRequestPrivacyNoticeStep.class, db0.m9154d(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.class, db0.m9154d(OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.class, db0.m9154d(OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.class, db0.m9154d(OnboardingStep.EducateAboutPermissionsStep.class, db0.m9154d(OnboardingStep.LanguageSetupStep.class, db0.m9154d(OnboardingStep.TiyAllSetStep.class, db0.m9154d(OnboardingStep.TiyValueRepStep.NotesSkippedStep.class, db0.m9154d(OnboardingStep.TiyValueRepStep.NotesCompletedStep.class, Float.valueOf(0.375f), sb2Var2, 0.375f), sb2Var2, 0.4f), sb2Var2, 0.45f), sb2Var2, 0.5f), sb2Var2, 0.55f), sb2Var2, 0.65f), sb2Var2, 0.65f), sb2Var2, 0.7f), sb2Var2, 0.75f)));
        sb2Var2.m19006h(wrapUpStepOrder.getProgress());
        this.progressMap = C3248c.m14837e((Pair[]) sb2Var2.f37412a.toArray(new Pair[sb2Var2.f37412a.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$0(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.OnboardingIntroStep.EducateBubbleIntroStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$1(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.OnboardingIntroStep.EducateWhatIsFlowStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$10(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestDisplayOnScreenPermissionStep.RequestOnScreenPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$11(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$12(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$13(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.PreRequestPrivacyNoticeStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$14(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$15(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return new OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final OnboardingStep transitions$lambda$2(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return new OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$3(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.TiyValueRepStep.EmailTapStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$4(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.TiyValueRepStep.NotesTapStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$5(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.TiyValueRepStep.NotesTapStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$6(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.TiyAllSetStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$7(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.TiyAllSetStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$8(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.LanguageSetupStep.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$9(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.EducateAboutPermissionsStep.INSTANCE;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getFirstStep() {
        return this.firstStep;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public String getIdentity() {
        return this.identity;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public OnboardingStep getNextStep(OnboardingStep currentStep, OnboardingStepContext context) {
        currentStep.getClass();
        context.getClass();
        Function1<OnboardingStepContext, OnboardingStep> function1 = this.transitions.get(currentStep.getClass());
        if (function1 != null) {
            return (OnboardingStep) function1.invoke(context);
        }
        return null;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public float getProgress(OnboardingStep step, float fallback) {
        step.getClass();
        Float f = this.progressMap.get(step.getClass());
        if (f != null) {
            return f.floatValue();
        }
        FlowLoggerKt.logw$default(TAG, "#onboarding getProgress() has no mapping for " + f35.f17688a.getOrCreateKotlinClass(step.getClass()).getSimpleName() + "; using fallback " + fallback, (Throwable) null, 4, (Object) null);
        return fallback;
    }

    @Override // com.wispr.p010ui.onboarding.order.OnboardingStepOrder
    public boolean isReachable(OnboardingStep step) {
        step.getClass();
        return this.progressMap.containsKey(step.getClass());
    }

    @Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/OnboardingTiyPttRevampStepOrder$Companion;", "", "<init>", "()V", "TAG", "", "IDENTITY", "isBeforeLanguageSetup", "", "step", "Lcom/wispr/ui/onboarding/OnboardingStep;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isBeforeLanguageSetup(OnboardingStep step) {
            step.getClass();
            return (step instanceof OnboardingStep.OnboardingIntroStep) || (step instanceof OnboardingStep.TIYOnboardingStep) || Intrinsics.m14858c(step, OnboardingStep.TiyAllSetStep.INSTANCE);
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/OnboardingTiyPttRevampStepOrder_Factory.java =====
package com.wispr.p010ui.onboarding.order;

import p000.b84;
import p000.xw4;

/* loaded from: classes3.dex */
public final class OnboardingTiyPttRevampStepOrder_Factory implements xw4 {
    public static OnboardingTiyPttRevampStepOrder_Factory create() {
        return b84.f7516a;
    }

    public static OnboardingTiyPttRevampStepOrder newInstance() {
        return new OnboardingTiyPttRevampStepOrder();
    }

    @Override // p000.yw4
    public OnboardingTiyPttRevampStepOrder get() {
        return newInstance();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/WrapUpStepOrder$transitions$1.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class WrapUpStepOrder$transitions$1 extends FunctionReferenceImpl implements Function1<OnboardingStepContext, OnboardingStep> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnboardingStep afterNotifications;
        OnboardingStepContext onboardingStepContext = (OnboardingStepContext) obj;
        onboardingStepContext.getClass();
        afterNotifications = ((WrapUpStepOrder) this.receiver).afterNotifications(onboardingStepContext);
        return afterNotifications;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/WrapUpStepOrder$transitions$2.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class WrapUpStepOrder$transitions$2 extends FunctionReferenceImpl implements Function1<OnboardingStepContext, OnboardingStep> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnboardingStep afterAboutYourself;
        OnboardingStepContext onboardingStepContext = (OnboardingStepContext) obj;
        onboardingStepContext.getClass();
        afterAboutYourself = ((WrapUpStepOrder) this.receiver).afterAboutYourself(onboardingStepContext);
        return afterAboutYourself;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/WrapUpStepOrder$transitions$3.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class WrapUpStepOrder$transitions$3 extends FunctionReferenceImpl implements Function1<OnboardingStepContext, OnboardingStep> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OnboardingStep attributionOrCompleted;
        OnboardingStepContext onboardingStepContext = (OnboardingStepContext) obj;
        onboardingStepContext.getClass();
        attributionOrCompleted = ((WrapUpStepOrder) this.receiver).attributionOrCompleted(onboardingStepContext);
        return attributionOrCompleted;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/WrapUpStepOrder.java =====
package com.wispr.p010ui.onboarding.order;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.kv6;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0002J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0002RA\u0010\u0004\u001a0\u0012,\u0012*\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\tj\u0002`\u000b0\u0006j\u0002`\f0\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR-\u0010\u0010\u001a\u001c\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\u00110\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, m14736d2 = {"Lcom/wispr/ui/onboarding/order/WrapUpStepOrder;", "", "<init>", "()V", "transitions", "", "Lkotlin/Pair;", "Ljava/lang/Class;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "Lcom/wispr/ui/onboarding/order/StepFactory;", "Lcom/wispr/ui/onboarding/order/Transition;", "getTransitions", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "progress", "", "getProgress", "afterNotifications", "ctx", "afterAboutYourself", "attributionOrCompleted", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WrapUpStepOrder {
    public static final int $stable = 0;
    public static final WrapUpStepOrder INSTANCE;
    private static final Pair<Class<? extends OnboardingStep>, Float>[] progress;
    private static final Pair<Class<? extends OnboardingStep>, Function1<OnboardingStepContext, OnboardingStep>>[] transitions;

    static {
        WrapUpStepOrder wrapUpStepOrder = new WrapUpStepOrder();
        INSTANCE = wrapUpStepOrder;
        transitions = new Pair[]{new Pair(OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep.class, new WrapUpStepOrder$transitions$1(1, wrapUpStepOrder, WrapUpStepOrder.class, "afterNotifications", "afterNotifications(Lcom/wispr/ui/onboarding/order/OnboardingStepContext;)Lcom/wispr/ui/onboarding/OnboardingStep;", 0)), new Pair(OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.class, new WrapUpStepOrder$transitions$2(1, wrapUpStepOrder, WrapUpStepOrder.class, "afterAboutYourself", "afterAboutYourself(Lcom/wispr/ui/onboarding/order/OnboardingStepContext;)Lcom/wispr/ui/onboarding/OnboardingStep;", 0)), new Pair(OnboardingStep.OnboardingWrapUpStep.WorkEnvironmentStep.class, new WrapUpStepOrder$transitions$3(1, wrapUpStepOrder, WrapUpStepOrder.class, "attributionOrCompleted", "attributionOrCompleted(Lcom/wispr/ui/onboarding/order/OnboardingStepContext;)Lcom/wispr/ui/onboarding/OnboardingStep;", 0)), new Pair(OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep.class, new kv6(1)), new Pair(OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep.class, new kv6(2))};
        progress = new Pair[]{new Pair(OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep.class, Float.valueOf(0.85f)), new Pair(OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.class, Float.valueOf(0.87f)), new Pair(OnboardingStep.OnboardingWrapUpStep.WorkEnvironmentStep.class, Float.valueOf(0.88f)), new Pair(OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep.class, Float.valueOf(0.9f)), new Pair(OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep.class, Float.valueOf(0.95f)), new Pair(OnboardingStep.OnboardingWrapUpStep.OnboardingCompletedNotice.class, Float.valueOf(1.0f))};
    }

    private WrapUpStepOrder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnboardingStep afterAboutYourself(OnboardingStepContext ctx) {
        return ctx.getWorkQuestions().getAskWorkEnvironment() ? OnboardingStep.OnboardingWrapUpStep.WorkEnvironmentStep.INSTANCE : attributionOrCompleted(ctx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnboardingStep afterNotifications(OnboardingStepContext ctx) {
        return ctx.getWorkQuestions().getAskRole() ? OnboardingStep.OnboardingWrapUpStep.AboutYourselfStep.INSTANCE : ctx.getWorkQuestions().getAskWorkEnvironment() ? OnboardingStep.OnboardingWrapUpStep.WorkEnvironmentStep.INSTANCE : attributionOrCompleted(ctx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnboardingStep attributionOrCompleted(OnboardingStepContext ctx) {
        return ctx.getHasAttributionItems() ? OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep.INSTANCE : OnboardingStep.OnboardingWrapUpStep.OnboardingCompletedNotice.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep.OnboardingWrapUpStep.OnboardingCompletedNotice transitions$lambda$0(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.OnboardingWrapUpStep.OnboardingCompletedNotice.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep transitions$lambda$1(OnboardingStepContext onboardingStepContext) {
        onboardingStepContext.getClass();
        return OnboardingStep.OnboardingWrapUpStep.OnboardingCompletedNotice.INSTANCE;
    }

    public final Pair<Class<? extends OnboardingStep>, Float>[] getProgress() {
        return progress;
    }

    public final Pair<Class<? extends OnboardingStep>, Function1<OnboardingStepContext, OnboardingStep>>[] getTransitions() {
        return transitions;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/order/WrapUpStepOrderKt.java =====
package com.wispr.p010ui.onboarding.order;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*$\b\u0002\u0010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*D\b\u0002\u0010\u0004\"\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0006\u0012\u0004\u0012\u0002`\u00070\u00052&\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00070\u0005¨\u0006\b"}, m14736d2 = {"StepFactory", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/order/OnboardingStepContext;", "Lcom/wispr/ui/onboarding/OnboardingStep;", "Transition", "Lkotlin/Pair;", "Ljava/lang/Class;", "Lcom/wispr/ui/onboarding/order/StepFactory;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WrapUpStepOrderKt {
}
