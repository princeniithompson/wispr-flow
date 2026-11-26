
// ===== FILE: com/wispr/p010ui/onboarding/repository/OnboardingRepository$nextStep$1.java =====
package com.wispr.p010ui.onboarding.repository;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.onboarding.repository.OnboardingRepository", m19201f = "OnboardingRepository.kt", m19202l = {144}, m19203m = "nextStep", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingRepository$nextStep$1 extends ContinuationImpl {

    /* renamed from: d */
    public OnboardingStep f14628d;

    /* renamed from: e */
    public /* synthetic */ Object f14629e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingRepository f14630i;

    /* renamed from: v */
    public int f14631v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingRepository$nextStep$1(OnboardingRepository onboardingRepository, nv0 nv0Var) {
        super(nv0Var);
        this.f14630i = onboardingRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14629e = obj;
        this.f14631v |= Integer.MIN_VALUE;
        return this.f14630i.nextStep(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/repository/OnboardingRepository.java =====
package com.wispr.p010ui.onboarding.repository;

import com.wispr.data.flowbar.BubbleEligibilityGate;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.order.OnboardingStepOrder;
import com.wispr.shared.preferences.PreferenceKeys;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.f35;
import p000.nv0;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\nJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\nJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0019¨\u00061"}, m14736d2 = {"Lcom/wispr/ui/onboarding/repository/OnboardingRepository;", "", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "onboardingStepOrder", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;)V", "", "resetOnboardingScaffolding", "()V", "Lcom/wispr/ui/onboarding/OnboardingStep;", "defaultFirstStep", "()Lcom/wispr/ui/onboarding/OnboardingStep;", "loadSavedStep", "step", "saveStepIfCheckpoint", "(Lcom/wispr/ui/onboarding/OnboardingStep;)V", "", "stepName", "parseOnboardingStep", "(Ljava/lang/String;)Lcom/wispr/ui/onboarding/OnboardingStep;", "clearSavedStep", "", PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, "()Z", "setOnboardingCompleted", "resetForSignOut", "testResetOnboarding", "reseedForActiveOrder", "enabled", "setHelpUsImproveOn", "(Z)V", "nextStep", "(Lcom/wispr/ui/onboarding/OnboardingStep;Lnv0;)Ljava/lang/Object;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/ui/onboarding/order/OnboardingStepOrder;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_onboardingStepStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "onboardingStepStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getOnboardingStepStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "hasUserAdvancedStep", "Z", "getHasUserAdvancedStep", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingRepository {
    public static final int $stable = 8;
    private final MutableStateFlow<OnboardingStep> _onboardingStepStateFlow;
    private volatile boolean hasUserAdvancedStep;
    private final OnboardingStepOrder onboardingStepOrder;
    private final StateFlow<OnboardingStep> onboardingStepStateFlow;
    private final SharedPrefsManager sharedPrefsManager;

    public OnboardingRepository(SharedPrefsManager sharedPrefsManager, OnboardingStepOrder onboardingStepOrder) {
        sharedPrefsManager.getClass();
        onboardingStepOrder.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.onboardingStepOrder = onboardingStepOrder;
        MutableStateFlow<OnboardingStep> m15518a = StateFlowKt.m15518a(loadSavedStep());
        this._onboardingStepStateFlow = m15518a;
        this.onboardingStepStateFlow = FlowKt.m15459b(m15518a);
    }

    private final void clearSavedStep() {
        SharedPrefsManager.remove$default(this.sharedPrefsManager, PreferenceKeys.KEY_CURRENT_ONBOARDING_STEP, false, 2, null);
        SharedPrefsManager.remove$default(this.sharedPrefsManager, PreferenceKeys.KEY_CURRENT_ONBOARDING_STEP_ORDER, false, 2, null);
    }

    private final OnboardingStep defaultFirstStep() {
        return this.onboardingStepOrder.getFirstStep();
    }

    private final OnboardingStep loadSavedStep() {
        String string;
        if (!isOnboardingCompleted() && (string = this.sharedPrefsManager.getString(PreferenceKeys.KEY_CURRENT_ONBOARDING_STEP, null)) != null) {
            String string2 = this.sharedPrefsManager.getString(PreferenceKeys.KEY_CURRENT_ONBOARDING_STEP_ORDER, null);
            if (string2 == null) {
                string2 = "default";
            }
            if (!string2.equals(this.onboardingStepOrder.getIdentity())) {
                return defaultFirstStep();
            }
            OnboardingStep parseOnboardingStep = parseOnboardingStep(string);
            return this.onboardingStepOrder.isReachable(parseOnboardingStep) ? parseOnboardingStep : defaultFirstStep();
        }
        return defaultFirstStep();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r3.equals("PreRequestPrivacyNoticeStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0079, code lost:
    
        return com.wispr.ui.onboarding.OnboardingStep.PreRequestPrivacyNoticeStep.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r3.equals("EducateBubbleIntroStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        return defaultFirstStep();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        if (r3.equals("EducateVisibilityStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        if (r3.equals("EducateWhatIsFlowStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        if (r3.equals("PreOnScreenPermissionNoticeStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        if (r3.equals("PushToTalkTutorialCompletedStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r3.equals("PrePushToTalkTutorialNoticeStep") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00a9, code lost:
    
        return com.wispr.ui.onboarding.OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r3.equals("TryItYourselfCompletedStep") == false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final OnboardingStep parseOnboardingStep(String stepName) {
        switch (stepName.hashCode()) {
            case -1511536740:
                if (stepName.equals("OptInNotificationsStep")) {
                    return new OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep(false, 1, null);
                }
                return defaultFirstStep();
            case -1489645096:
                break;
            case -1299625485:
                if (stepName.equals("EmailTapStep")) {
                    return OnboardingStep.TiyValueRepStep.EmailTapStep.INSTANCE;
                }
                return defaultFirstStep();
            case -1195959114:
                if (stepName.equals("RequestBackgroundExecutionPermissionStep")) {
                    return OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep.INSTANCE;
                }
                return defaultFirstStep();
            case -920952018:
                if (stepName.equals("NotesTapStep")) {
                    return OnboardingStep.TiyValueRepStep.NotesTapStep.INSTANCE;
                }
                return defaultFirstStep();
            case -693070623:
                break;
            case -405985907:
                break;
            case -256360879:
                if (stepName.equals("LanguageSetupStep")) {
                    return OnboardingStep.LanguageSetupStep.INSTANCE;
                }
                return defaultFirstStep();
            case -17142717:
                break;
            case 476255623:
                break;
            case 1161528847:
                if (stepName.equals("AttributionPrimaryStep")) {
                    return OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep.INSTANCE;
                }
                return defaultFirstStep();
            case 1399592360:
                if (stepName.equals("EducateAboutPermissionsStep")) {
                    return OnboardingStep.EducateAboutPermissionsStep.INSTANCE;
                }
                return defaultFirstStep();
            case 1619508800:
                break;
            case 1730279282:
                break;
            case 1783704390:
                break;
            default:
                return defaultFirstStep();
        }
    }

    private final void resetOnboardingScaffolding() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_EDUCATE_WHAT_IS_FLOW_COMPLETED, false, false, 4, null);
        this.sharedPrefsManager.putInt(PreferenceKeys.KEY_MIC_REQ_COUNT, 0);
        clearSavedStep();
        this._onboardingStepStateFlow.setValue(defaultFirstStep());
        this.hasUserAdvancedStep = false;
    }

    private final void saveStepIfCheckpoint(OnboardingStep step) {
        Objects.checkIndex(0, 11);
        if (step == null) {
            return;
        }
        if ((step instanceof OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep) || (step instanceof OnboardingStep.LanguageSetupStep) || (step instanceof OnboardingStep.OnboardingIntroStep.EducateVisibilityStep) || (step instanceof OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep) || (step instanceof OnboardingStep.EducateAboutPermissionsStep) || (step instanceof OnboardingStep.PreRequestPrivacyNoticeStep) || (step instanceof OnboardingStep.RequestBackgroundExecutionStep.RequestBackgroundExecutionPermissionStep) || (step instanceof OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep) || (step instanceof OnboardingStep.TiyValueRepStep.EmailTapStep) || (step instanceof OnboardingStep.TiyValueRepStep.NotesTapStep)) {
            SharedPrefsManager sharedPrefsManager = this.sharedPrefsManager;
            String simpleName = f35.f17688a.getOrCreateKotlinClass(step.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            SharedPrefsManager.putString$default(sharedPrefsManager, PreferenceKeys.KEY_CURRENT_ONBOARDING_STEP, simpleName, false, 4, null);
            SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_CURRENT_ONBOARDING_STEP_ORDER, this.onboardingStepOrder.getIdentity(), false, 4, null);
        }
    }

    public final boolean getHasUserAdvancedStep() {
        return this.hasUserAdvancedStep;
    }

    public final StateFlow<OnboardingStep> getOnboardingStepStateFlow() {
        return this.onboardingStepStateFlow;
    }

    public final boolean isOnboardingCompleted() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object nextStep(OnboardingStep onboardingStep, nv0<? super Boolean> nv0Var) {
        OnboardingRepository$nextStep$1 onboardingRepository$nextStep$1;
        int i;
        if (nv0Var instanceof OnboardingRepository$nextStep$1) {
            onboardingRepository$nextStep$1 = (OnboardingRepository$nextStep$1) nv0Var;
            int i2 = onboardingRepository$nextStep$1.f14631v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onboardingRepository$nextStep$1.f14631v = i2 - Integer.MIN_VALUE;
                Object obj = onboardingRepository$nextStep$1.f14629e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = onboardingRepository$nextStep$1.f14631v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    boolean z = this._onboardingStepStateFlow.getValue() instanceof OnboardingStep.PushToTalkTutorialStep;
                    boolean z2 = this._onboardingStepStateFlow.getValue() instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep;
                    boolean z3 = onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep;
                    if ((z || z2) && z3) {
                        return Boolean.FALSE;
                    }
                    this.hasUserAdvancedStep = true;
                    MutableStateFlow<OnboardingStep> mutableStateFlow = this._onboardingStepStateFlow;
                    onboardingRepository$nextStep$1.f14628d = onboardingStep;
                    onboardingRepository$nextStep$1.f14631v = 1;
                    if (mutableStateFlow.emit(onboardingStep, onboardingRepository$nextStep$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    onboardingStep = onboardingRepository$nextStep$1.f14628d;
                    AbstractC3244b.m14748b(obj);
                }
                saveStepIfCheckpoint(onboardingStep);
                return Boolean.TRUE;
            }
        }
        onboardingRepository$nextStep$1 = new OnboardingRepository$nextStep$1(this, nv0Var);
        Object obj2 = onboardingRepository$nextStep$1.f14629e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = onboardingRepository$nextStep$1.f14631v;
        if (i != 0) {
        }
        saveStepIfCheckpoint(onboardingStep);
        return Boolean.TRUE;
    }

    public final void reseedForActiveOrder() {
        this._onboardingStepStateFlow.setValue(loadSavedStep());
    }

    public final void resetForSignOut() {
        resetOnboardingScaffolding();
    }

    public final void setHelpUsImproveOn(boolean enabled) {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_HELP_US_IMPROVE_ON, enabled, false, 4, null);
    }

    public final void setOnboardingCompleted() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, true, false, 4, null);
        BubbleEligibilityGate.INSTANCE.onOnboardingCompleted();
        clearSavedStep();
    }

    public final void testResetOnboarding() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_IS_ONBOARDING_COMPLETED, false, false, 4, null);
        BubbleEligibilityGate bubbleEligibilityGate = BubbleEligibilityGate.INSTANCE;
        bubbleEligibilityGate.seedOnboardingComplete(false);
        bubbleEligibilityGate.onOnboardingSessionEnded();
        resetOnboardingScaffolding();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/repository/OnboardingRepository_Factory.java =====
package com.wispr.p010ui.onboarding.repository;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.p010ui.onboarding.order.OnboardingStepOrder;
import p000.xw4;

/* loaded from: classes3.dex */
public final class OnboardingRepository_Factory implements xw4 {
    private final xw4 onboardingStepOrderProvider;
    private final xw4 sharedPrefsManagerProvider;

    private OnboardingRepository_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.onboardingStepOrderProvider = xw4Var2;
    }

    public static OnboardingRepository_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new OnboardingRepository_Factory(xw4Var, xw4Var2);
    }

    public static OnboardingRepository newInstance(SharedPrefsManager sharedPrefsManager, OnboardingStepOrder onboardingStepOrder) {
        return new OnboardingRepository(sharedPrefsManager, onboardingStepOrder);
    }

    @Override // p000.yw4
    public OnboardingRepository get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (OnboardingStepOrder) this.onboardingStepOrderProvider.get());
    }
}
