
// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/BatteryScreenVariant.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/onboarding/viewmodel/BatteryScreenVariant;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "Test", "Control", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryScreenVariant {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ BatteryScreenVariant[] $VALUES;
    private final String rawValue;
    public static final BatteryScreenVariant Test = new BatteryScreenVariant("Test", 0, "test");
    public static final BatteryScreenVariant Control = new BatteryScreenVariant("Control", 1, "control");

    private static final /* synthetic */ BatteryScreenVariant[] $values() {
        return new BatteryScreenVariant[]{Test, Control};
    }

    static {
        BatteryScreenVariant[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private BatteryScreenVariant(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static BatteryScreenVariant valueOf(String str) {
        return (BatteryScreenVariant) Enum.valueOf(BatteryScreenVariant.class, str);
    }

    public static BatteryScreenVariant[] values() {
        return (BatteryScreenVariant[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/BatteryScreenVariantKt.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000¨\u0006\u0004"}, m14736d2 = {"batteryScreenVariantFrom", "Lcom/wispr/ui/onboarding/viewmodel/BatteryScreenVariant;", "raw", "", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryScreenVariantKt {
    public static final BatteryScreenVariant batteryScreenVariantFrom(String str) {
        if (Intrinsics.m14858c(str, "test")) {
            return BatteryScreenVariant.Test;
        }
        if (Intrinsics.m14858c(str, "control")) {
            return BatteryScreenVariant.Control;
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$6$invokeSuspend$$inlined$filter$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$6$invokeSuspend$$inlined$filter$1 implements Flow<OnboardingStep> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6$invokeSuspend$$inlined$filter$1", m19201f = "OnboardingViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6$invokeSuspend$$inlined$filter$1$1 */
    public static final class C21471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21471(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnboardingViewModel$6$invokeSuspend$$inlined$filter$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6$invokeSuspend$$inlined$filter$1$2 */
    public static final class C21482<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6$invokeSuspend$$inlined$filter$1$2", m19201f = "OnboardingViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C21482.this.emit(null, this);
            }
        }

        public C21482(FlowCollector flowCollector) {
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (((OnboardingStep) obj) instanceof OnboardingStep.OnboardingWrapUpStep.OptInNotificationsStep) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public OnboardingViewModel$6$invokeSuspend$$inlined$filter$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C21471 c21471;
        int i;
        if (nv0Var instanceof C21471) {
            c21471 = (C21471) nv0Var;
            int i2 = c21471.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c21471.label = i2 - Integer.MIN_VALUE;
                Object obj = c21471.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c21471.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C21482 c21482 = new C21482(flowCollector);
                    c21471.L$0 = null;
                    c21471.L$1 = null;
                    c21471.L$2 = null;
                    c21471.label = 1;
                    if (flow.collect(c21482, c21471) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Unit.f27308a;
            }
        }
        c21471 = new C21471(nv0Var);
        Object obj2 = c21471.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c21471.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$completeAttribution$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$completeAttribution$1", m19201f = "OnboardingViewModel.kt", m19202l = {766}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$completeAttribution$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14642d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14643e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$completeAttribution$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14643e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$completeAttribution$1(this.f14643e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$completeAttribution$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14642d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14643e;
            onboardingViewModel.captureAttributionComplete();
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            this.f14642d = 1;
            if (OnboardingInteractor.nextStep$default(onboardingInteractor, null, null, null, this, 7, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$consumeRepMicRecovery$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$consumeRepMicRecovery$1", m19201f = "OnboardingViewModel.kt", m19202l = {574}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$consumeRepMicRecovery$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14644d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14645e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14646i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$consumeRepMicRecovery$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14645e = onboardingViewModel;
        this.f14646i = tiyRep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$consumeRepMicRecovery$1(this.f14645e, this.f14646i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$consumeRepMicRecovery$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingStep.TiyValueRepStep repTapStep;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14644d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14645e;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            repTapStep = onboardingViewModel.repTapStep(this.f14646i);
            this.f14644d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, repTapStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$micPermissionGrantedAfterDenials$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.dj4;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$micPermissionGrantedAfterDenials$1", m19201f = "OnboardingViewModel.kt", m19202l = {387}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$micPermissionGrantedAfterDenials$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14647d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14648e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14649i;

    /* renamed from: v */
    public final /* synthetic */ dj4 f14650v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$micPermissionGrantedAfterDenials$1(OnboardingViewModel onboardingViewModel, boolean z, dj4 dj4Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14648e = onboardingViewModel;
        this.f14649i = z;
        this.f14650v = dj4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$micPermissionGrantedAfterDenials$1(this.f14648e, this.f14649i, this.f14650v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$micPermissionGrantedAfterDenials$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        SharedPrefsManager sharedPrefsManager;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14647d;
        OnboardingViewModel onboardingViewModel = this.f14648e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            onboardingViewModel.onTextFieldFocused(this.f14649i, this.f14650v);
            mutableStateFlow = onboardingViewModel._micRequestCountStateFlow;
            Integer num = new Integer(0);
            this.f14647d = 1;
            if (mutableStateFlow.emit(num, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        sharedPrefsManager = onboardingViewModel.sharedPrefsManager;
        sharedPrefsManager.putInt(PreferenceKeys.KEY_MIC_REQ_COUNT, 0);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$nextStep$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.interactor.LanguageStepResult;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$nextStep$1", m19201f = "OnboardingViewModel.kt", m19202l = {873}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$nextStep$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14651d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14652e;

    /* renamed from: i */
    public final /* synthetic */ List f14653i;

    /* renamed from: v */
    public final /* synthetic */ LanguageStepResult f14654v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$nextStep$1(OnboardingViewModel onboardingViewModel, List list, LanguageStepResult languageStepResult, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14652e = onboardingViewModel;
        this.f14653i = list;
        this.f14654v = languageStepResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$nextStep$1(this.f14652e, this.f14653i, this.f14654v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$nextStep$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14651d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14652e.onboardingInteractor;
            this.f14651d = 1;
            if (OnboardingInteractor.nextStep$default(onboardingInteractor, this.f14653i, null, this.f14654v, this, 2, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAboutYourselfNext$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.attribution.AttributionItem;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14736d2 = {"<anonymous>", "", "answers", "", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAboutYourselfNext$1", m19201f = "OnboardingViewModel.kt", m19202l = {921}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAboutYourselfNext$1 extends SuspendLambda implements Function2<Map<String, ? extends String>, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14655d;

    /* renamed from: e */
    public /* synthetic */ Object f14656e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14657i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAboutYourselfNext$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14657i = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        OnboardingViewModel$onAboutYourselfNext$1 onboardingViewModel$onAboutYourselfNext$1 = new OnboardingViewModel$onAboutYourselfNext$1(this.f14657i, nv0Var);
        onboardingViewModel$onAboutYourselfNext$1.f14656e = obj;
        return onboardingViewModel$onAboutYourselfNext$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAboutYourselfNext$1) create((Map) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        Map<String, ? extends Object> map2 = (Map) this.f14656e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14655d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14657i;
            map = onboardingViewModel.lastCapturedAboutYourself;
            if (!Intrinsics.m14858c(map2, map)) {
                onboardingViewModel.onboardingInteractor.captureAboutYourselfComplete(map2);
                onboardingViewModel.lastCapturedAboutYourself = map2;
            }
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            List<AttributionItem> attributionItems = onboardingViewModel.getAttributionItems();
            Boolean valueOf = Boolean.valueOf(!(attributionItems == null || attributionItems.isEmpty()));
            this.f14656e = null;
            this.f14655d = 1;
            if (OnboardingInteractor.nextStep$default(onboardingInteractor, null, valueOf, null, this, 5, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAccessibilityLegalDisagree$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAccessibilityLegalDisagree$1", m19201f = "OnboardingViewModel.kt", m19202l = {417}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAccessibilityLegalDisagree$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14658d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14659e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAccessibilityLegalDisagree$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14659e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onAccessibilityLegalDisagree$1(this.f14659e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAccessibilityLegalDisagree$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14658d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14659e;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep requestAccessibilityPermissionStep = OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.RequestAccessibilityPermissionStep.INSTANCE;
            list = onboardingViewModel.recordedNotificationCTAs;
            this.f14658d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, requestAccessibilityPermissionStep, list, false, this, 4, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAccessibilityShortcutError$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAccessibilityShortcutError$1", m19201f = "OnboardingViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAccessibilityShortcutError$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingViewModel f14660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAccessibilityShortcutError$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14660d = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onAccessibilityShortcutError$1(this.f14660d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAccessibilityShortcutError$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14660d.onboardingInteractor.trackAccessibilityShortcutError();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAttributionBack$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAttributionBack$1", m19201f = "OnboardingViewModel.kt", m19202l = {776}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAttributionBack$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14661d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAttributionBack$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14662e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onAttributionBack$1(this.f14662e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAttributionBack$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14661d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14662e.onboardingInteractor;
            OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep attributionPrimaryStep = OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionPrimaryStep.INSTANCE;
            this.f14661d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, attributionPrimaryStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAttributionPrimaryNext$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.attribution.SecondaryType;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAttributionPrimaryNext$1", m19201f = "OnboardingViewModel.kt", m19202l = {718, 724}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAttributionPrimaryNext$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14663d;

    /* renamed from: e */
    public final /* synthetic */ AttributionItem f14664e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14665i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAttributionPrimaryNext$1(nv0 nv0Var, AttributionItem attributionItem, OnboardingViewModel onboardingViewModel) {
        super(2, nv0Var);
        this.f14664e = attributionItem;
        this.f14665i = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onAttributionPrimaryNext$1(nv0Var, this.f14664e, this.f14665i);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAttributionPrimaryNext$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.nextStep$default(r7, null, null, null, r14, 7, null) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r1, r2, null, false, r14, 6, null) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14663d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AttributionItem attributionItem = this.f14664e;
            SecondaryType secondaryAttributes = attributionItem.getSecondaryAttributes();
            boolean z = secondaryAttributes instanceof SecondaryType.Options;
            OnboardingViewModel onboardingViewModel = this.f14665i;
            if (z || Intrinsics.m14858c(secondaryAttributes, SecondaryType.FreeText.INSTANCE)) {
                OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
                OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep attributionSecondaryStep = new OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep(attributionItem.getId());
                this.f14663d = 1;
            } else {
                if (!Intrinsics.m14858c(secondaryAttributes, SecondaryType.None.INSTANCE)) {
                    ra0.m18540d();
                    return null;
                }
                onboardingViewModel.captureAttributionComplete();
                OnboardingInteractor onboardingInteractor2 = onboardingViewModel.onboardingInteractor;
                this.f14663d = 2;
            }
        } else {
            if (i != 1 && i != 2) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAttributionPrimaryNext$2.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.attribution.AttributionItem;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAttributionPrimaryNext$2", m19201f = "OnboardingViewModel.kt", m19202l = {733}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAttributionPrimaryNext$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14666d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14667e;

    /* renamed from: i */
    public final /* synthetic */ AttributionItem f14668i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAttributionPrimaryNext$2(nv0 nv0Var, AttributionItem attributionItem, OnboardingViewModel onboardingViewModel) {
        super(2, nv0Var);
        this.f14667e = onboardingViewModel;
        this.f14668i = attributionItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onAttributionPrimaryNext$2(nv0Var, this.f14668i, this.f14667e);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAttributionPrimaryNext$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14666d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14667e.onboardingInteractor;
            OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep attributionSecondaryStep = new OnboardingStep.OnboardingWrapUpStep.AttributionStep.AttributionSecondaryStep(this.f14668i.getId());
            this.f14666d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, attributionSecondaryStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onAttributionSecondaryNext$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onAttributionSecondaryNext$1", m19201f = "OnboardingViewModel.kt", m19202l = {755}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onAttributionSecondaryNext$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14669d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onAttributionSecondaryNext$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14670e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onAttributionSecondaryNext$1(this.f14670e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onAttributionSecondaryNext$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14669d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14670e;
            onboardingViewModel.captureAttributionComplete();
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            this.f14669d = 1;
            if (OnboardingInteractor.nextStep$default(onboardingInteractor, null, null, null, this, 7, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onBasicTutorialTranscribeCompleted$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onBasicTutorialTranscribeCompleted$1", m19201f = "OnboardingViewModel.kt", m19202l = {430, 431}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onBasicTutorialTranscribeCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14671d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14672e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onBasicTutorialTranscribeCompleted$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14672e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onBasicTutorialTranscribeCompleted$1(this.f14672e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onBasicTutorialTranscribeCompleted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r5, r6, null, false, r12, 6, null) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002c, code lost:
    
        if (r13.onUIEvent(r1, r12) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14671d;
        OnboardingViewModel onboardingViewModel = this.f14672e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14671d = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
        OnboardingStep onboardingStep = onboardingViewModel.onboardingInteractor.isTiyPttRevampArm() ? OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep.INSTANCE : OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.INSTANCE;
        this.f14671d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onDictationCompleted$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onDictationCompleted$1", m19201f = "OnboardingViewModel.kt", m19202l = {316}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onDictationCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14673d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14674e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14675i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onDictationCompleted$1(OnboardingViewModel onboardingViewModel, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14674e = onboardingViewModel;
        this.f14675i = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onDictationCompleted$1(this.f14674e, this.f14675i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onDictationCompleted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14673d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14674e.onboardingInteractor;
            OnboardingStep tutorialFlowBarProcessingStep = this.f14675i ? OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingStep.INSTANCE : new OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep(false);
            this.f14673d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, tutorialFlowBarProcessingStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onMicPermissionRequested$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.C2317fi;
import p000.dj4;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onMicPermissionRequested$1", m19201f = "OnboardingViewModel.kt", m19202l = {349, 351}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onMicPermissionRequested$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14676d;

    /* renamed from: e */
    public int f14677e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14678i;

    /* renamed from: v */
    public final /* synthetic */ boolean f14679v;

    /* renamed from: w */
    public final /* synthetic */ dj4 f14680w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onMicPermissionRequested$1(OnboardingViewModel onboardingViewModel, boolean z, dj4 dj4Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14678i = onboardingViewModel;
        this.f14679v = z;
        this.f14680w = dj4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onMicPermissionRequested$1(this.f14678i, this.f14679v, this.f14680w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onMicPermissionRequested$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009f, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r5, r6, null, false, r12, 6, null) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r13.emit(r5, r12) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int intValue;
        MutableStateFlow mutableStateFlow;
        SharedPrefsManager sharedPrefsManager;
        OnboardingStep requestMicPermissionStep;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14677e;
        OnboardingViewModel onboardingViewModel = this.f14678i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            intValue = ((Number) onboardingViewModel.getMicRequestCount().getValue()).intValue() + 1;
            mutableStateFlow = onboardingViewModel._micRequestCountStateFlow;
            Integer num = new Integer(intValue);
            this.f14676d = intValue;
            this.f14677e = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            intValue = this.f14676d;
            AbstractC3244b.m14748b(obj);
        }
        sharedPrefsManager = onboardingViewModel.sharedPrefsManager;
        sharedPrefsManager.putInt(PreferenceKeys.KEY_MIC_REQ_COUNT, intValue);
        OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
        if (this.f14679v) {
            C2317fi c2317fi = new C2317fi();
            c2317fi.m10554h(TypeKt.getH1MobilePurpleStyle());
            c2317fi.m10549c("Press and hold");
            c2317fi.m10550d();
            c2317fi.m10549c(" to speak");
            requestMicPermissionStep = new OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep(c2317fi.m10555i());
        } else {
            mutableStateFlow2 = onboardingViewModel._micRequestCountStateFlow;
            requestMicPermissionStep = new OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep(((Number) mutableStateFlow2.getValue()).intValue(), this.f14680w);
        }
        OnboardingStep onboardingStep = requestMicPermissionStep;
        this.f14676d = intValue;
        this.f14677e = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onNoAudioTextError$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onNoAudioTextError$1", m19201f = "OnboardingViewModel.kt", m19202l = {668, 670, 674}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onNoAudioTextError$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14681d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14682e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14683i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onNoAudioTextError$1(OnboardingViewModel onboardingViewModel, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14682e = onboardingViewModel;
        this.f14683i = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onNoAudioTextError$1(this.f14682e, this.f14683i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onNoAudioTextError$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r7, r8, null, false, r14, 6, null) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r1, r2, null, false, r14, 6, null) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0030, code lost:
    
        if (r15.onUIEvent(r1, r14) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14681d;
        OnboardingViewModel onboardingViewModel = this.f14682e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14681d = 1;
        } else {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        if (this.f14683i) {
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep pushToTalkErrorStep = new OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep(null, 1, null);
            this.f14681d = 2;
        } else {
            OnboardingInteractor onboardingInteractor2 = onboardingViewModel.onboardingInteractor;
            OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep tutorialTranscribeFailedStep = new OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep(null, 1, null);
            this.f14681d = 3;
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onNotificationsPermissionResolved$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.attribution.AttributionItem;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onNotificationsPermissionResolved$1", m19201f = "OnboardingViewModel.kt", m19202l = {338}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onNotificationsPermissionResolved$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14684d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14685e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onNotificationsPermissionResolved$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14685e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onNotificationsPermissionResolved$1(this.f14685e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onNotificationsPermissionResolved$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14684d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14685e;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            list = onboardingViewModel.recordedNotificationCTAs;
            List<AttributionItem> attributionItems = onboardingViewModel.getAttributionItems();
            Boolean valueOf = Boolean.valueOf(!(attributionItems == null || attributionItems.isEmpty()));
            this.f14684d = 1;
            if (OnboardingInteractor.nextStep$default(onboardingInteractor, list, valueOf, null, this, 4, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onPTTLongPressFailed$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onPTTLongPressFailed$1", m19201f = "OnboardingViewModel.kt", m19202l = {291}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onPTTLongPressFailed$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14686d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onPTTLongPressFailed$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14687e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onPTTLongPressFailed$1(this.f14687e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onPTTLongPressFailed$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14686d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14687e.onboardingInteractor;
            OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep pushToTalkRecordingStep = new OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep(false);
            this.f14686d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, pushToTalkRecordingStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onPTTTranscribeCompleted$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onPTTTranscribeCompleted$1", m19201f = "OnboardingViewModel.kt", m19202l = {656}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onPTTTranscribeCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14688d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onPTTTranscribeCompleted$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14689e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onPTTTranscribeCompleted$1(this.f14689e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onPTTTranscribeCompleted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14688d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14689e.onboardingInteractor;
            OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep pushToTalkTutorialCompletedStep = OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.INSTANCE;
            this.f14688d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, pushToTalkTutorialCompletedStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onPrePTTNoticeAcknowledged$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.dj4;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onPrePTTNoticeAcknowledged$1", m19201f = "OnboardingViewModel.kt", m19202l = {279}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onPrePTTNoticeAcknowledged$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14690d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14691e;

    /* renamed from: i */
    public final /* synthetic */ dj4 f14692i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onPrePTTNoticeAcknowledged$1(OnboardingViewModel onboardingViewModel, dj4 dj4Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14691e = onboardingViewModel;
        this.f14692i = dj4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onPrePTTNoticeAcknowledged$1(this.f14691e, this.f14692i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onPrePTTNoticeAcknowledged$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14690d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14691e;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            mutableStateFlow = onboardingViewModel._micRequestCountStateFlow;
            OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep pushToTalkBarReadyStep = new OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep(((Number) mutableStateFlow.getValue()).intValue(), this.f14692i, true);
            this.f14690d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, pushToTalkBarReadyStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onReadyFlowBarPressedError$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.dj4;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onReadyFlowBarPressedError$1", m19201f = "OnboardingViewModel.kt", m19202l = {683}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onReadyFlowBarPressedError$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14693d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14694e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14695i;

    /* renamed from: v */
    public final /* synthetic */ dj4 f14696v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onReadyFlowBarPressedError$1(OnboardingViewModel onboardingViewModel, boolean z, dj4 dj4Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14694e = onboardingViewModel;
        this.f14695i = z;
        this.f14696v = dj4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onReadyFlowBarPressedError$1(this.f14694e, this.f14695i, this.f14696v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onReadyFlowBarPressedError$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingStep tutorialFlowBarReadyStep;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14693d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14694e;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            boolean z = this.f14695i;
            dj4 dj4Var = this.f14696v;
            if (z) {
                mutableStateFlow2 = onboardingViewModel._micRequestCountStateFlow;
                tutorialFlowBarReadyStep = new OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep(((Number) mutableStateFlow2.getValue()).intValue(), dj4Var, false);
            } else {
                mutableStateFlow = onboardingViewModel._micRequestCountStateFlow;
                tutorialFlowBarReadyStep = new OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep(((Number) mutableStateFlow.getValue()).intValue(), dj4Var, true);
            }
            OnboardingStep onboardingStep = tutorialFlowBarReadyStep;
            this.f14693d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, onboardingStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onRepDictationCancelled$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onRepDictationCancelled$1", m19201f = "OnboardingViewModel.kt", m19202l = {550, 551}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onRepDictationCancelled$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14697d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14698e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14699i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onRepDictationCancelled$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14698e = onboardingViewModel;
        this.f14699i = tiyRep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onRepDictationCancelled$1(this.f14698e, this.f14699i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onRepDictationCancelled$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r5, r6, null, false, r12, 6, null) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r13.onUIEvent(r1, r12) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnboardingStep.TiyValueRepStep repTapStep;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14697d;
        OnboardingViewModel onboardingViewModel = this.f14698e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14697d = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
        repTapStep = onboardingViewModel.repTapStep(this.f14699i);
        this.f14697d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onRepDictationCompleted$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onRepDictationCompleted$1", m19201f = "OnboardingViewModel.kt", m19202l = {492}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onRepDictationCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14700d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14701e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14702i;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onRepDictationCompleted$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14701e = onboardingViewModel;
        this.f14702i = tiyRep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onRepDictationCompleted$1(this.f14701e, this.f14702i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onRepDictationCompleted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingStep onboardingStep;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14700d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14701e.onboardingInteractor;
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.f14702i.ordinal()];
            if (i2 == 1) {
                onboardingStep = OnboardingStep.TiyValueRepStep.EmailProcessingStep.INSTANCE;
            } else {
                if (i2 != 2) {
                    ra0.m18540d();
                    return null;
                }
                onboardingStep = OnboardingStep.TiyValueRepStep.NotesProcessingStep.INSTANCE;
            }
            OnboardingStep onboardingStep2 = onboardingStep;
            this.f14700d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, onboardingStep2, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onRepDictationStarted$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onRepDictationStarted$1", m19201f = "OnboardingViewModel.kt", m19202l = {481}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onRepDictationStarted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14703d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14704e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14705i;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onRepDictationStarted$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14704e = onboardingViewModel;
        this.f14705i = tiyRep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onRepDictationStarted$1(this.f14704e, this.f14705i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onRepDictationStarted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingStep onboardingStep;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14703d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14704e.onboardingInteractor;
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.f14705i.ordinal()];
            if (i2 == 1) {
                onboardingStep = OnboardingStep.TiyValueRepStep.EmailRecordingStep.INSTANCE;
            } else {
                if (i2 != 2) {
                    ra0.m18540d();
                    return null;
                }
                onboardingStep = OnboardingStep.TiyValueRepStep.NotesRecordingStep.INSTANCE;
            }
            OnboardingStep onboardingStep2 = onboardingStep;
            this.f14703d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, onboardingStep2, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onRepTranscribeCompleted$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onRepTranscribeCompleted$1", m19201f = "OnboardingViewModel.kt", m19202l = {503, 504}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onRepTranscribeCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14706d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14707e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14708i;

    /* renamed from: v */
    public final /* synthetic */ boolean f14709v;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onRepTranscribeCompleted$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14707e = onboardingViewModel;
        this.f14708i = tiyRep;
        this.f14709v = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onRepTranscribeCompleted$1(this.f14707e, this.f14708i, this.f14709v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onRepTranscribeCompleted$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r6, r7, null, false, r13, 6, null) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        if (r14.onUIEvent(r1, r13) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnboardingStep emailCompletedStep;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14706d;
        OnboardingViewModel onboardingViewModel = this.f14707e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14706d = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.f14708i.ordinal()];
        boolean z = this.f14709v;
        if (i2 == 1) {
            emailCompletedStep = new OnboardingStep.TiyValueRepStep.EmailCompletedStep(z);
        } else {
            if (i2 != 2) {
                ra0.m18540d();
                return null;
            }
            emailCompletedStep = new OnboardingStep.TiyValueRepStep.NotesCompletedStep(z);
        }
        OnboardingStep onboardingStep = emailCompletedStep;
        this.f14706d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onRepTranscribeFailed$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onRepTranscribeFailed$1", m19201f = "OnboardingViewModel.kt", m19202l = {515, 516}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onRepTranscribeFailed$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14710d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14711e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14712i;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onRepTranscribeFailed$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14711e = onboardingViewModel;
        this.f14712i = tiyRep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onRepTranscribeFailed$1(this.f14711e, this.f14712i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onRepTranscribeFailed$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r6, r7, null, false, r13, 6, null) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        if (r14.onUIEvent(r1, r13) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnboardingStep onboardingStep;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14710d;
        OnboardingViewModel onboardingViewModel = this.f14711e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14710d = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.f14712i.ordinal()];
        if (i2 == 1) {
            onboardingStep = OnboardingStep.TiyValueRepStep.EmailFailedStep.INSTANCE;
        } else {
            if (i2 != 2) {
                ra0.m18540d();
                return null;
            }
            onboardingStep = OnboardingStep.TiyValueRepStep.NotesFailedStep.INSTANCE;
        }
        OnboardingStep onboardingStep2 = onboardingStep;
        this.f14710d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onRequestAccessibilityOpenSettings$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onRequestAccessibilityOpenSettings$1", m19201f = "OnboardingViewModel.kt", m19202l = {402}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onRequestAccessibilityOpenSettings$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14713d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14714e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onRequestAccessibilityOpenSettings$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14714e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onRequestAccessibilityOpenSettings$1(this.f14714e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onRequestAccessibilityOpenSettings$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14713d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14714e.onboardingInteractor;
            OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep legalAccessibilityNoticeStep = OnboardingStep.RequestAccessibilityPermissionForTextInsertStep.LegalAccessibilityNoticeStep.INSTANCE;
            this.f14713d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, legalAccessibilityNoticeStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onTextFieldFocused$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.dj4;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onTextFieldFocused$1", m19201f = "OnboardingViewModel.kt", m19202l = {587, 588}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onTextFieldFocused$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14715d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14716e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14717i;

    /* renamed from: v */
    public final /* synthetic */ dj4 f14718v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onTextFieldFocused$1(OnboardingViewModel onboardingViewModel, boolean z, dj4 dj4Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14716e = onboardingViewModel;
        this.f14717i = z;
        this.f14718v = dj4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onTextFieldFocused$1(this.f14716e, this.f14717i, this.f14718v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onTextFieldFocused$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0071, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r5, r6, null, false, r12, 6, null) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
    
        if (r13.onUIEvent(r1, r12) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnboardingStep tutorialFlowBarReadyStep;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14715d;
        OnboardingViewModel onboardingViewModel = this.f14716e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14715d = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
        if (this.f14717i) {
            mutableStateFlow2 = onboardingViewModel._micRequestCountStateFlow;
            tutorialFlowBarReadyStep = new OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep(((Number) mutableStateFlow2.getValue()).intValue(), this.f14718v, true);
        } else {
            mutableStateFlow = onboardingViewModel._micRequestCountStateFlow;
            tutorialFlowBarReadyStep = new OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep(((Number) mutableStateFlow.getValue()).intValue(), this.f14718v, false, 4, null);
        }
        this.f14715d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onTextFieldUnfocused$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onTextFieldUnfocused$1", m19201f = "OnboardingViewModel.kt", m19202l = {610}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onTextFieldUnfocused$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14719d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onTextFieldUnfocused$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14720e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onTextFieldUnfocused$1(this.f14720e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onTextFieldUnfocused$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14719d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14720e.onboardingInteractor;
            OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep tiyPopoDisappearsStep = OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep.INSTANCE;
            this.f14719d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, tiyPopoDisappearsStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onTextFieldUnfocused$2.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onTextFieldUnfocused$2", m19201f = "OnboardingViewModel.kt", m19202l = {628}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onTextFieldUnfocused$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14721d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14722e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onTextFieldUnfocused$2(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14722e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$onTextFieldUnfocused$2(this.f14722e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onTextFieldUnfocused$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14721d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14722e.onboardingInteractor;
            OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep tutorialRequestFocusStep = new OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep(null, 1, null);
            this.f14721d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, tutorialRequestFocusStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onWorkEnvironmentNext$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.attribution.AttributionItem;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14736d2 = {"<anonymous>", "", "answers", "", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onWorkEnvironmentNext$1", m19201f = "OnboardingViewModel.kt", m19202l = {929}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onWorkEnvironmentNext$1 extends SuspendLambda implements Function2<Map<String, ? extends String>, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14723d;

    /* renamed from: e */
    public /* synthetic */ Object f14724e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14725i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onWorkEnvironmentNext$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14725i = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        OnboardingViewModel$onWorkEnvironmentNext$1 onboardingViewModel$onWorkEnvironmentNext$1 = new OnboardingViewModel$onWorkEnvironmentNext$1(this.f14725i, nv0Var);
        onboardingViewModel$onWorkEnvironmentNext$1.f14724e = obj;
        return onboardingViewModel$onWorkEnvironmentNext$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$onWorkEnvironmentNext$1) create((Map) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        Map<String, ? extends Object> map2 = (Map) this.f14724e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14723d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14725i;
            map = onboardingViewModel.lastCapturedWorkEnvironment;
            if (!Intrinsics.m14858c(map2, map)) {
                onboardingViewModel.onboardingInteractor.captureWorkEnvironmentComplete(map2);
                onboardingViewModel.lastCapturedWorkEnvironment = map2;
            }
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            List<AttributionItem> attributionItems = onboardingViewModel.getAttributionItems();
            Boolean valueOf = Boolean.valueOf(!(attributionItems == null || attributionItems.isEmpty()));
            this.f14724e = null;
            this.f14723d = 1;
            if (OnboardingInteractor.nextStep$default(onboardingInteractor, null, valueOf, null, this, 5, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$onboardingProgressStateFlow$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "", "currentProgress", "step", "Lcom/wispr/ui/onboarding/OnboardingStep;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$onboardingProgressStateFlow$1", m19201f = "OnboardingViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$onboardingProgressStateFlow$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ float f14726d;

    /* renamed from: e */
    public /* synthetic */ OnboardingStep f14727e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14728i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$onboardingProgressStateFlow$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(3, nv0Var);
        this.f14728i = onboardingViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj).floatValue();
        OnboardingViewModel$onboardingProgressStateFlow$1 onboardingViewModel$onboardingProgressStateFlow$1 = new OnboardingViewModel$onboardingProgressStateFlow$1(this.f14728i, (nv0) obj3);
        onboardingViewModel$onboardingProgressStateFlow$1.f14726d = floatValue;
        onboardingViewModel$onboardingProgressStateFlow$1.f14727e = (OnboardingStep) obj2;
        return onboardingViewModel$onboardingProgressStateFlow$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.f14726d;
        OnboardingStep onboardingStep = this.f14727e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return new Float(this.f14728i.onboardingInteractor.getProgressForStep(onboardingStep, f));
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$resetMicRequestCount$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$resetMicRequestCount$1", m19201f = "OnboardingViewModel.kt", m19202l = {373}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$resetMicRequestCount$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14729d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14730e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$resetMicRequestCount$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14730e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$resetMicRequestCount$1(this.f14730e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$resetMicRequestCount$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        SharedPrefsManager sharedPrefsManager;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14729d;
        OnboardingViewModel onboardingViewModel = this.f14730e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            mutableStateFlow = onboardingViewModel._micRequestCountStateFlow;
            Integer num = new Integer(0);
            this.f14729d = 1;
            if (mutableStateFlow.emit(num, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        sharedPrefsManager = onboardingViewModel.sharedPrefsManager;
        sharedPrefsManager.putInt(PreferenceKeys.KEY_MIC_REQ_COUNT, 0);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$resetWorkQuestions$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$resetWorkQuestions$1", m19201f = "OnboardingViewModel.kt", m19202l = {937}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$resetWorkQuestions$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14731d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14732e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$resetWorkQuestions$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14732e = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$resetWorkQuestions$1(this.f14732e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$resetWorkQuestions$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14731d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14732e.onboardingInteractor;
            this.f14731d = 1;
            if (onboardingInteractor.prefetchSavedWorkAnswers(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$seedLanguageSuggestionsArm$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$seedLanguageSuggestionsArm$1", m19201f = "OnboardingViewModel.kt", m19202l = {828}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$seedLanguageSuggestionsArm$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public MutableStateFlow f14733d;

    /* renamed from: e */
    public int f14734e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14735i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$seedLanguageSuggestionsArm$1(OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14735i = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$seedLanguageSuggestionsArm$1(this.f14735i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$seedLanguageSuggestionsArm$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14734e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14735i;
            mutableStateFlow = onboardingViewModel.languageSuggestionsArmState;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            this.f14733d = mutableStateFlow;
            this.f14734e = 1;
            obj = onboardingInteractor.awaitLanguageSuggestionsArm(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutableStateFlow2 = mutableStateFlow;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutableStateFlow2 = this.f14733d;
            AbstractC3244b.m14748b(obj);
        }
        mutableStateFlow2.setValue(obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$skipRep$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$skipRep$1", m19201f = "OnboardingViewModel.kt", m19202l = {467, 468, 475}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$skipRep$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14736d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14737e;

    /* renamed from: i */
    public final /* synthetic */ TiyRep f14738i;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$skipRep$1(OnboardingViewModel onboardingViewModel, TiyRep tiyRep, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14737e = onboardingViewModel;
        this.f14738i = tiyRep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$skipRep$1(this.f14737e, this.f14738i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$skipRep$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.nextStep$default(r5, null, null, null, r9, 7, null) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0074, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (com.wispr.p010ui.onboarding.interactor.OnboardingInteractor.goToStep$default(r7, r8, null, false, r14, 2, null) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        if (r15.onUIEvent(r1, r14) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        OnboardingStep onboardingStep;
        OnboardingViewModel$skipRep$1 onboardingViewModel$skipRep$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14736d;
        OnboardingViewModel onboardingViewModel = this.f14737e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14736d = 1;
        } else if (i == 1) {
            AbstractC3244b.m14748b(obj);
        } else {
            if (i != 2) {
                if (i == 3) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            onboardingViewModel$skipRep$1 = this;
            OnboardingInteractor onboardingInteractor = onboardingViewModel.onboardingInteractor;
            onboardingViewModel$skipRep$1.f14736d = 3;
        }
        OnboardingInteractor onboardingInteractor2 = onboardingViewModel.onboardingInteractor;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.f14738i.ordinal()];
        if (i2 == 1) {
            onboardingStep = OnboardingStep.TiyValueRepStep.EmailSkippedStep.INSTANCE;
        } else {
            if (i2 != 2) {
                ra0.m18540d();
                return null;
            }
            onboardingStep = OnboardingStep.TiyValueRepStep.NotesSkippedStep.INSTANCE;
        }
        OnboardingStep onboardingStep2 = onboardingStep;
        this.f14736d = 2;
        onboardingViewModel$skipRep$1 = this;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$startDictation$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$startDictation$1", m19201f = "OnboardingViewModel.kt", m19202l = {636}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingViewModel$startDictation$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14739d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14740e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14741i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel$startDictation$1(OnboardingViewModel onboardingViewModel, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14740e = onboardingViewModel;
        this.f14741i = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingViewModel$startDictation$1(this.f14740e, this.f14741i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingViewModel$startDictation$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14739d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingInteractor onboardingInteractor = this.f14740e.onboardingInteractor;
            OnboardingStep pushToTalkRecordingStep = this.f14741i ? new OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep(true) : new OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep(false);
            this.f14739d = 1;
            if (OnboardingInteractor.goToStep$default(onboardingInteractor, pushToTalkRecordingStep, null, false, this, 6, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel$workAnswers$1.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p000.a06;
import p000.nv0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class OnboardingViewModel$workAnswers$1 extends FunctionReferenceImpl implements Function2<Map<String, ? extends String>, nv0<? super Boolean>, Object>, a06 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingInteractor) this.receiver).submitWorkAnswers((Map) obj, (nv0) obj2);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.wispr.analytics.MultivariateArm;
import com.wispr.auth.AuthSignalTelemetry;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.attribution.SecondaryType;
import com.wispr.data.onboarding.OnboardingAnswerKeys;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.DpSize;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.interactor.LanguageStepResult;
import com.wispr.p010ui.onboarding.interactor.LanguageStepSubmission;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import com.wispr.p010ui.onboarding.work.AboutYourselfUiState;
import com.wispr.p010ui.onboarding.work.OnboardingRole;
import com.wispr.p010ui.onboarding.work.OnboardingRoleType;
import com.wispr.p010ui.onboarding.work.WorkAnswersStateHolder;
import com.wispr.p010ui.onboarding.work.WorkEnvironment;
import com.wispr.p010ui.onboarding.work.WorkEnvironmentUiState;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.language.Language;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.DictationStateManager;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.transcription.TranscriptionHistoryLimitProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC3244b;
import kotlin.C3243a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dj4;
import p000.dp6;
import p000.fp6;
import p000.i84;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.s74;
import p000.sz0;
import p000.y63;

@Metadata(m14735d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ú\u00012\u00020\u0001:\u0002ú\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010$\u001a\u00020\u00122\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b*\u0010(J\r\u0010+\u001a\u00020\u0012¢\u0006\u0004\b+\u0010 J\r\u0010,\u001a\u00020\u0012¢\u0006\u0004\b,\u0010 J\r\u0010-\u001a\u00020\u0012¢\u0006\u0004\b-\u0010 J\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010 J\r\u00103\u001a\u00020\u0012¢\u0006\u0004\b3\u0010 J\r\u00104\u001a\u00020\u0012¢\u0006\u0004\b4\u0010 J\r\u00105\u001a\u00020\u0012¢\u0006\u0004\b5\u0010 J\u0015\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0012¢\u0006\u0004\b:\u0010 J\r\u0010;\u001a\u00020\u0012¢\u0006\u0004\b;\u0010 J\r\u0010<\u001a\u00020\u0012¢\u0006\u0004\b<\u0010 J\u001d\u0010>\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010=\u001a\u00020.¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0012¢\u0006\u0004\b@\u0010 J\u001d\u0010A\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bA\u0010?J\u001d\u0010D\u001a\u00020\u00122\u0006\u0010B\u001a\u0002062\u0006\u0010C\u001a\u000206¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0012¢\u0006\u0004\bF\u0010 J\r\u0010G\u001a\u00020\u0012¢\u0006\u0004\bG\u0010 J\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u0010 J\r\u0010I\u001a\u00020\u0012¢\u0006\u0004\bI\u0010 J\r\u0010J\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010 J\r\u0010K\u001a\u00020\u0012¢\u0006\u0004\bK\u0010 J\r\u0010L\u001a\u00020\u0012¢\u0006\u0004\bL\u0010 J\r\u0010M\u001a\u00020\u0012¢\u0006\u0004\bM\u0010 J\u0015\u0010P\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bR\u0010QJ\u0015\u0010S\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bS\u0010QJ\u001d\u0010U\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N2\u0006\u0010T\u001a\u000206¢\u0006\u0004\bU\u0010VJ\u0015\u0010W\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bW\u0010QJ\u0015\u0010X\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bX\u0010QJ\u0015\u0010Y\u001a\u0002062\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N¢\u0006\u0004\b[\u0010QJ\u001d\u0010\\\u001a\u00020\u00122\u0006\u0010O\u001a\u00020N2\u0006\u0010=\u001a\u00020.¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u000206¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b`\u0010?J\u0015\u0010a\u001a\u00020\u00122\u0006\u00107\u001a\u000206¢\u0006\u0004\ba\u00109J\u0015\u0010b\u001a\u00020\u00122\u0006\u00107\u001a\u000206¢\u0006\u0004\bb\u00109J\r\u0010c\u001a\u00020\u0012¢\u0006\u0004\bc\u0010 J\r\u0010d\u001a\u00020\u0012¢\u0006\u0004\bd\u0010 J\r\u0010e\u001a\u00020\u0012¢\u0006\u0004\be\u0010 J\u0015\u0010g\u001a\u00020\u00122\u0006\u0010f\u001a\u00020\u0010¢\u0006\u0004\bg\u0010\u0014J\u0015\u0010h\u001a\u00020\u00122\u0006\u00107\u001a\u000206¢\u0006\u0004\bh\u00109J\u001d\u0010i\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bi\u0010?J\u0015\u0010l\u001a\u00020\u00122\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u0012¢\u0006\u0004\bn\u0010 J\u0015\u0010p\u001a\u00020\u00122\u0006\u0010o\u001a\u00020\u0010¢\u0006\u0004\bp\u0010\u0014J\u0015\u0010r\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u0010¢\u0006\u0004\br\u0010\u0014J\r\u0010s\u001a\u00020\u0012¢\u0006\u0004\bs\u0010 J\r\u0010t\u001a\u00020\u0012¢\u0006\u0004\bt\u0010 J\u0015\u0010w\u001a\u00020\u00122\u0006\u0010v\u001a\u00020u¢\u0006\u0004\bw\u0010xJ/\u0010}\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\"2\u0006\u0010y\u001a\u0002062\u0006\u0010{\u001a\u00020z2\b\u0010|\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b}\u0010~J#\u0010\u0081\u0001\u001a\u00020\u00122\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\b\u0010|\u001a\u0004\u0018\u00010\u0010¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u000f\u0010\u0083\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0083\u0001\u0010 J\u001a\u0010\u0086\u0001\u001a\u00020\u00122\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u008a\u0001\u001a\u00020\u00122\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0017\u0010\u008c\u0001\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u0010¢\u0006\u0005\b\u008c\u0001\u0010\u0014J\u001a\u0010\u008f\u0001\u001a\u00020\u00122\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0091\u0001\u0010 J\u000f\u0010\u0092\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0092\u0001\u0010 J\u001b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0096\u0001\u0010 J\u0011\u0010\u0097\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0097\u0001\u0010 J\u0011\u0010\u0098\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0098\u0001\u0010 J\u0011\u0010\u0099\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0099\u0001\u0010 J3\u0010\u009d\u0001\u001a\u00020\u00122\u0011\b\u0002\u0010\u009a\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010!2\f\b\u0002\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u009f\u0001\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010£\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010¤\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010¥\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010¦\u0001R\u001a\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000f\n\u0005\b\r\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u001f\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R$\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010®\u00018\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010´\u0001R\u0019\u0010µ\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R)\u0010¸\u0001\u001a\u0002062\u0007\u0010·\u0001\u001a\u0002068\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¸\u0001\u0010¶\u0001\u001a\u0005\b¹\u0001\u0010_R\u001e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u0002060ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u00ad\u0001R#\u0010»\u0001\u001a\t\u0012\u0004\u0012\u0002060®\u00018\u0006¢\u0006\u0010\n\u0006\b»\u0001\u0010°\u0001\u001a\u0006\b¼\u0001\u0010²\u0001R\u0018\u0010¾\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001f\u0010À\u0001\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010´\u0001R \u0010Å\u0001\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R(\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010!8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Â\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R \u0010Ê\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010j0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010\u00ad\u0001R%\u0010Ë\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010j0®\u00018\u0006¢\u0006\u0010\n\u0006\bË\u0001\u0010°\u0001\u001a\u0006\bÌ\u0001\u0010²\u0001R \u0010Í\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010\u00ad\u0001R%\u0010Î\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100®\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010°\u0001\u001a\u0006\bÏ\u0001\u0010²\u0001R\u001e\u0010Ð\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010\u00ad\u0001R#\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100®\u00018\u0006¢\u0006\u0010\n\u0006\bÑ\u0001\u0010°\u0001\u001a\u0006\bÒ\u0001\u0010²\u0001R\u0018\u0010Ó\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010¿\u0001R$\u0010Õ\u0001\u001a\n\u0012\u0005\u0012\u00030Ô\u00010®\u00018\u0006¢\u0006\u0010\n\u0006\bÕ\u0001\u0010°\u0001\u001a\u0006\bÖ\u0001\u0010²\u0001R\"\u0010×\u0001\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006¢\u0006\u0010\n\u0006\b×\u0001\u0010´\u0001\u001a\u0006\bØ\u0001\u0010È\u0001R$\u0010Ù\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010\u00ad\u0001R)\u0010Ú\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0®\u00018\u0006¢\u0006\u0010\n\u0006\bÚ\u0001\u0010°\u0001\u001a\u0006\bÛ\u0001\u0010²\u0001R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001b\u0010Þ\u0001\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010Ý\u0001R\u0019\u0010ß\u0001\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010¶\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001e\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020u0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010\u00ad\u0001R\u0018\u0010å\u0001\u001a\u00030ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R$\u0010è\u0001\u001a\n\u0012\u0005\u0012\u00030ç\u00010®\u00018\u0006¢\u0006\u0010\n\u0006\bè\u0001\u0010°\u0001\u001a\u0006\bé\u0001\u0010²\u0001R#\u0010ê\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100®\u00018\u0006¢\u0006\u0010\n\u0006\bê\u0001\u0010°\u0001\u001a\u0006\bë\u0001\u0010²\u0001R$\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030ì\u00010®\u00018\u0006¢\u0006\u0010\n\u0006\bí\u0001\u0010°\u0001\u001a\u0006\bî\u0001\u0010²\u0001R(\u0010ð\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R(\u0010ò\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ñ\u0001R\u0013\u0010ó\u0001\u001a\u0002068F¢\u0006\u0007\u001a\u0005\bó\u0001\u0010_R\u001c\u0010ö\u0001\u001a\n\u0012\u0005\u0012\u00030ô\u00010®\u00018F¢\u0006\b\u001a\u0006\bõ\u0001\u0010²\u0001R\u0013\u0010÷\u0001\u001a\u0002068F¢\u0006\u0007\u001a\u0005\b÷\u0001\u0010_R\u001b\u0010ù\u0001\u001a\t\u0012\u0004\u0012\u00020u0®\u00018F¢\u0006\b\u001a\u0006\bø\u0001\u0010²\u0001¨\u0006û\u0001"}, m14736d2 = {"Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel;", "Ldp6;", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;", "flowBubbleUseCase", "Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor;", "onboardingInteractor", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/transcription/DictationStateManager;", "dictationStateManager", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "historyLimitProvider", "<init>", "(Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/transcription/DictationStateManager;Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;)V", "", "manufacturer", "", "onBatteryMonitorStarted", "(Ljava/lang/String;)V", "reason", "onBatteryMonitorStopped", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/wispr/ui/onboarding/viewmodel/BatteryScreenVariant;", "batteryScreenVariantForRender", "()Lcom/wispr/ui/onboarding/viewmodel/BatteryScreenVariant;", "variant", "brand", "captureBatteryScreenVariantAssignedOnce", "(Lcom/wispr/ui/onboarding/viewmodel/BatteryScreenVariant;Ljava/lang/String;Ljava/lang/String;)V", "onAttributionShown", "()V", "", "Lcom/wispr/shared/language/Language;", "languages", "updateSelectedLanguages", "(Ljava/util/List;)V", "language", "addSelectedLanguage", "(Lcom/wispr/shared/language/Language;)V", "removeSelectedLanguage", "toggleLanguageSelection", "finishBasicTutorial", "finishPTTTutorial", "finishBothTutorials", "Ldj4;", "permissionStatus", "onPrePTTNoticeAcknowledged", "(Ldj4;)V", "onPTTLongPressFailed", "onAccessibilityPermissionGranted", "onBackgroundPermissionResolved", "onAccessibilityShortcutError", "", "isPTTTutorial", "onDictationCompleted", "(Z)V", "onDisplayPermissionGranted", "onEducateWhatIsFlowCompleted", "onNotificationsPermissionResolved", "micPermissionStatus", "onMicPermissionRequested", "(ZLdj4;)V", "resetMicRequestCount", "micPermissionGrantedAfterDenials", PreferenceKeys.KEY_HELP_US_IMPROVE_ON, PreferenceKeys.KEY_PRIVACY_MODE_ON, "onPrivacyNoticeAcknowledged", "(ZZ)V", "onRequestAccessibilityOpenSettings", "onAccessibilityLegalAgree", "onAccessibilityLegalDisagree", "onEducationAboutPermissionsCompleted", "onBasicTutorialTranscribeCompleted", "finishTeachLane", "finishRep", "finishAllSet", "Lcom/wispr/ui/onboarding/TiyRep;", "rep", "skipRep", "(Lcom/wispr/ui/onboarding/TiyRep;)V", "onRepDictationStarted", "onRepDictationCompleted", "matched", "onRepTranscribeCompleted", "(Lcom/wispr/ui/onboarding/TiyRep;Z)V", "onRepTranscribeFailed", "markRepDictationInFlight", "consumeRepDictationResult", "(Lcom/wispr/ui/onboarding/TiyRep;)Z", "onRepDictationCancelled", "onRepMicPermissionRequested", "(Lcom/wispr/ui/onboarding/TiyRep;Ldj4;)V", "consumeRepMicRecovery", "()Z", "onTextFieldFocused", "onTextFieldUnfocused", "startDictation", "onEducateVisibilityCompleted", "onEducateBubbleIntroCompleted", "onPTTTranscribeCompleted", "buttonPressed", "recordNotificationCTA", "onNoAudioTextError", "onReadyFlowBarPressedError", "Lcom/wispr/data/attribution/AttributionItem;", "item", "onAttributionPrimarySelected", "(Lcom/wispr/data/attribution/AttributionItem;)V", "onAttributionPrimaryNext", DiagnosticsEntry.ID_KEY, "onAttributionSecondarySelected", AudioSharingTelemetry.Content.TEXT, "onAttributionSecondaryFreeTextChanged", "onAttributionSecondaryNext", "onAttributionBack", "Lcom/wispr/analytics/MultivariateArm;", AuthSignalTelemetry.C1705a.ARM, "exposeLanguageSuggestionsArm", "(Lcom/wispr/analytics/MultivariateArm;)V", "isSelected", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;", "source", "osCountryCode", "onLanguageSelectionChanged", "(Lcom/wispr/shared/language/Language;ZLcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;Ljava/lang/String;)V", "Lcom/wispr/ui/onboarding/interactor/LanguageStepSubmission;", "submission", "onLanguageSetupComplete", "(Lcom/wispr/ui/onboarding/interactor/LanguageStepSubmission;Ljava/lang/String;)V", "onWorkQuestionShown", "Lcom/wispr/ui/onboarding/work/OnboardingRole;", OnboardingAnswerKeys.ROLE, "onRoleSelected", "(Lcom/wispr/ui/onboarding/work/OnboardingRole;)V", "Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "roleType", "onRoleTypeSelected", "(Lcom/wispr/ui/onboarding/work/OnboardingRoleType;)V", "onOtherRoleTextChanged", "Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "environment", "onWorkEnvironmentSelected", "(Lcom/wispr/ui/onboarding/work/WorkEnvironment;)V", "onAboutYourselfNext", "onWorkEnvironmentNext", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "repTapStep", "(Lcom/wispr/ui/onboarding/TiyRep;)Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "completeAttribution", "captureAttributionComplete", "seedLanguageSuggestionsArm", "reopenLanguageSuggestionsArm", "recordedNotificationCTAs", "Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;", "languageSelection", "nextStep", "(Ljava/util/List;Lcom/wispr/ui/onboarding/interactor/LanguageStepResult;)V", "resetWorkQuestions", "Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;", "getFlowBubbleUseCase", "()Lcom/wispr/ui/bubble/usecase/FlowBubbleUseCaseImpl;", "Lcom/wispr/ui/onboarding/interactor/OnboardingInteractor;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/transcription/DictationStateManager;", "Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "getHistoryLimitProvider", "()Lcom/wispr/transcription/TranscriptionHistoryLimitProvider;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_micRequestCountStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "micRequestCount", "Lkotlinx/coroutines/flow/StateFlow;", "getMicRequestCount", "()Lkotlinx/coroutines/flow/StateFlow;", "", "Ljava/util/List;", "hasTrackedAccessibilityShortcutError", "Z", "value", "hasAgreedToAccessibilityLegal", "getHasAgreedToAccessibilityLegal", "_hasStartedBatteryMonitor", "hasStartedBatteryMonitor", "getHasStartedBatteryMonitor", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasCapturedBatteryScreenVariant", "Ljava/util/concurrent/atomic/AtomicBoolean;", "controlAttributionItems", "attributionInlineOtherArm$delegate", "Ly63;", "getAttributionInlineOtherArm", "()Lcom/wispr/analytics/MultivariateArm;", "attributionInlineOtherArm", "attributionItems$delegate", "getAttributionItems", "()Ljava/util/List;", "attributionItems", "_selectedPrimaryItem", "selectedPrimaryItem", "getSelectedPrimaryItem", "_selectedSecondaryId", "selectedSecondaryId", "getSelectedSecondaryId", "_secondaryFreeText", "secondaryFreeText", "getSecondaryFreeText", "hasCompletedAttribution", "", "onboardingProgressStateFlow", "getOnboardingProgressStateFlow", "allLanguages", "getAllLanguages", "_selectedLanguagesStateFlow", "selectedLanguagesStateFlow", "getSelectedLanguagesStateFlow", "inFlightRepDictation", "Lcom/wispr/ui/onboarding/TiyRep;", "repMicRecoveryTarget", "languageSuggestionsArmDecided", "Lkotlinx/coroutines/Job;", "languageSuggestionsArmRefine", "Lkotlinx/coroutines/Job;", "languageSuggestionsArmState", "Lcom/wispr/ui/onboarding/work/WorkAnswersStateHolder;", "workAnswers", "Lcom/wispr/ui/onboarding/work/WorkAnswersStateHolder;", "Lcom/wispr/ui/onboarding/work/AboutYourselfUiState;", "aboutYourselfState", "getAboutYourselfState", "otherRoleText", "getOtherRoleText", "Lcom/wispr/ui/onboarding/work/WorkEnvironmentUiState;", "workEnvironmentState", "getWorkEnvironmentState", "", "lastCapturedAboutYourself", "Ljava/util/Map;", "lastCapturedWorkEnvironment", "isAttributionInlineOtherEnabled", "Lcom/wispr/ui/onboarding/OnboardingStep;", "getOnboardingStepStateFlow", "onboardingStepStateFlow", "isTiyPttRevampArm", "getLanguageSuggestionsArm", "languageSuggestionsArm", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingViewModel extends dp6 {
    private static final float onboardingBottomPadding;
    private final MutableStateFlow<Boolean> _hasStartedBatteryMonitor;
    private final MutableStateFlow<Integer> _micRequestCountStateFlow;
    private final MutableStateFlow<String> _secondaryFreeText;
    private final MutableStateFlow<List<Language>> _selectedLanguagesStateFlow;
    private final MutableStateFlow<AttributionItem> _selectedPrimaryItem;
    private final MutableStateFlow<String> _selectedSecondaryId;
    private final StateFlow<AboutYourselfUiState> aboutYourselfState;
    private final List<Language> allLanguages;

    /* renamed from: attributionInlineOtherArm$delegate, reason: from kotlin metadata */
    private final y63 attributionInlineOtherArm;

    /* renamed from: attributionItems$delegate, reason: from kotlin metadata */
    private final y63 attributionItems;
    private final List<AttributionItem> controlAttributionItems;
    private final DictationStateManager dictationStateManager;
    private final FlowBubbleUseCaseImpl flowBubbleUseCase;
    private boolean hasAgreedToAccessibilityLegal;
    private final AtomicBoolean hasCapturedBatteryScreenVariant;
    private final AtomicBoolean hasCompletedAttribution;
    private final StateFlow<Boolean> hasStartedBatteryMonitor;
    private boolean hasTrackedAccessibilityShortcutError;
    private final TranscriptionHistoryLimitProvider historyLimitProvider;
    private TiyRep inFlightRepDictation;
    private boolean languageSuggestionsArmDecided;
    private Job languageSuggestionsArmRefine;
    private final MutableStateFlow<MultivariateArm> languageSuggestionsArmState;
    private Map<String, String> lastCapturedAboutYourself;
    private Map<String, String> lastCapturedWorkEnvironment;
    private final StateFlow<Integer> micRequestCount;
    private final OnboardingInteractor onboardingInteractor;
    private final StateFlow<Float> onboardingProgressStateFlow;
    private final StateFlow<String> otherRoleText;
    private final List<String> recordedNotificationCTAs;
    private TiyRep repMicRecoveryTarget;
    private final StateFlow<String> secondaryFreeText;
    private final StateFlow<List<Language>> selectedLanguagesStateFlow;
    private final StateFlow<AttributionItem> selectedPrimaryItem;
    private final StateFlow<String> selectedSecondaryId;
    private final SharedPrefsManager sharedPrefsManager;
    private final TranscribeRepository transcribeRepository;
    private final WorkAnswersStateHolder workAnswers;
    private final StateFlow<WorkEnvironmentUiState> workEnvironmentState;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$1", m19201f = "OnboardingViewModel.kt", m19202l = {145}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$1 */
    public static final class C21491 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14632d;

        public C21491(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return OnboardingViewModel.this.new C21491(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21491) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14632d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                OnboardingInteractor onboardingInteractor = OnboardingViewModel.this.onboardingInteractor;
                this.f14632d = 1;
                if (onboardingInteractor.onOnboardingEntered(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$2", m19201f = "OnboardingViewModel.kt", m19202l = {158}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$2 */
    public static final class C21502 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14634d;

        public C21502(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return OnboardingViewModel.this.new C21502(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21502) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14634d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                DictationStateManager dictationStateManager = OnboardingViewModel.this.dictationStateManager;
                this.f14634d = 1;
                if (dictationStateManager.forceReset(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$4", m19201f = "OnboardingViewModel.kt", m19202l = {816}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$4 */
    public static final class C21514 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14636d;

        public C21514(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return OnboardingViewModel.this.new C21514(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21514) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14636d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                OnboardingViewModel onboardingViewModel = OnboardingViewModel.this;
                FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 m15471n = FlowKt.m15471n(onboardingViewModel.onboardingInteractor.getSignedInAccounts(), 1);
                i84 i84Var = new i84(0);
                i84Var.f21324e = onboardingViewModel;
                VarHandle.storeStoreFence();
                this.f14636d = 1;
                if (m15471n.collect(i84Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$5", m19201f = "OnboardingViewModel.kt", m19202l = {890}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$5 */
    public static final class C21525 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14638d;

        public C21525(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return OnboardingViewModel.this.new C21525(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21525) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14638d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                OnboardingInteractor onboardingInteractor = OnboardingViewModel.this.onboardingInteractor;
                this.f14638d = 1;
                if (onboardingInteractor.prefetchSavedWorkAnswers(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6", m19201f = "OnboardingViewModel.kt", m19202l = {894}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.viewmodel.OnboardingViewModel$6 */
    public static final class C21536 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14640d;

        public C21536(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return OnboardingViewModel.this.new C21536(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21536) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14640d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                OnboardingViewModel onboardingViewModel = OnboardingViewModel.this;
                OnboardingViewModel$6$invokeSuspend$$inlined$filter$1 onboardingViewModel$6$invokeSuspend$$inlined$filter$1 = new OnboardingViewModel$6$invokeSuspend$$inlined$filter$1(onboardingViewModel.onboardingInteractor.getOnboardingStepStateFlow());
                i84 i84Var = new i84(i2);
                i84Var.f21324e = onboardingViewModel;
                VarHandle.storeStoreFence();
                this.f14640d = 1;
                if (onboardingViewModel$6$invokeSuspend$$inlined$filter$1.collect(i84Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        DpSize dpSize = DpSize.INSTANCE;
        onboardingBottomPadding = dpSize.m22715getSmallD9Ej5fM() + dpSize.m22718getXxxLargeD9Ej5fM();
    }

    public OnboardingViewModel(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, OnboardingInteractor onboardingInteractor, SharedPrefsManager sharedPrefsManager, TranscribeRepository transcribeRepository, DictationStateManager dictationStateManager, TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider) {
        flowBubbleUseCaseImpl.getClass();
        onboardingInteractor.getClass();
        sharedPrefsManager.getClass();
        transcribeRepository.getClass();
        dictationStateManager.getClass();
        transcriptionHistoryLimitProvider.getClass();
        this.flowBubbleUseCase = flowBubbleUseCaseImpl;
        this.onboardingInteractor = onboardingInteractor;
        this.sharedPrefsManager = sharedPrefsManager;
        this.transcribeRepository = transcribeRepository;
        this.dictationStateManager = dictationStateManager;
        this.historyLimitProvider = transcriptionHistoryLimitProvider;
        MutableStateFlow<Integer> m15518a = StateFlowKt.m15518a(Integer.valueOf(sharedPrefsManager.getInt(PreferenceKeys.KEY_MIC_REQ_COUNT, 0)));
        this._micRequestCountStateFlow = m15518a;
        this.micRequestCount = FlowKt.m15459b(m15518a);
        this.recordedNotificationCTAs = new ArrayList();
        MutableStateFlow<Boolean> m15518a2 = StateFlowKt.m15518a(Boolean.FALSE);
        this._hasStartedBatteryMonitor = m15518a2;
        this.hasStartedBatteryMonitor = FlowKt.m15459b(m15518a2);
        this.hasCapturedBatteryScreenVariant = new AtomicBoolean(false);
        this.controlAttributionItems = onboardingInteractor.getAttributionItems();
        s74 s74Var = new s74(17);
        s74Var.f37286e = this;
        VarHandle.storeStoreFence();
        this.attributionInlineOtherArm = C3243a.m14746b(s74Var);
        s74 s74Var2 = new s74(18);
        s74Var2.f37286e = this;
        VarHandle.storeStoreFence();
        this.attributionItems = C3243a.m14746b(s74Var2);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21491(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21502(null), 3);
        MutableStateFlow<AttributionItem> m15518a3 = StateFlowKt.m15518a(null);
        this._selectedPrimaryItem = m15518a3;
        this.selectedPrimaryItem = FlowKt.m15459b(m15518a3);
        MutableStateFlow<String> m15518a4 = StateFlowKt.m15518a(null);
        this._selectedSecondaryId = m15518a4;
        this.selectedSecondaryId = FlowKt.m15459b(m15518a4);
        MutableStateFlow<String> m15518a5 = StateFlowKt.m15518a("");
        this._secondaryFreeText = m15518a5;
        this.secondaryFreeText = FlowKt.m15459b(m15518a5);
        this.hasCompletedAttribution = new AtomicBoolean(false);
        StateFlow<OnboardingStep> onboardingStepStateFlow = onboardingInteractor.getOnboardingStepStateFlow();
        Float valueOf = Float.valueOf(0.0f);
        OnboardingViewModel$onboardingProgressStateFlow$1 onboardingViewModel$onboardingProgressStateFlow$1 = new OnboardingViewModel$onboardingProgressStateFlow$1(this, null);
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1();
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f28961d = valueOf;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f28962e = onboardingStepStateFlow;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f28963i = onboardingViewModel$onboardingProgressStateFlow$1;
        VarHandle.storeStoreFence();
        this.onboardingProgressStateFlow = FlowKt.m15455G(flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1, fp6.m11349a(this), SharingStarted.Companion.m15515a(2), valueOf);
        this.allLanguages = Language.INSTANCE.getAllLanguages();
        MutableStateFlow<List<Language>> m15518a6 = StateFlowKt.m15518a(EmptyList.f27311d);
        this._selectedLanguagesStateFlow = m15518a6;
        this.selectedLanguagesStateFlow = FlowKt.m15459b(m15518a6);
        Set<String> stringSet = sharedPrefsManager.getStringSet(PreferenceKeys.KEY_PREFERRED_LANGUAGES, EmptySet.f27313d);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stringSet.iterator();
        while (it.hasNext()) {
            Language fromCode = Language.INSTANCE.fromCode((String) it.next());
            if (fromCode != null) {
                arrayList.add(fromCode);
            }
        }
        m15518a6.setValue(arrayList);
        this.languageSuggestionsArmState = StateFlowKt.m15518a(MultivariateArm.Unresolved);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21514(null), 3);
        WorkAnswersStateHolder workAnswersStateHolder = new WorkAnswersStateHolder(fp6.m11349a(this), new OnboardingViewModel$workAnswers$1(2, this.onboardingInteractor, OnboardingInteractor.class, "submitWorkAnswers", "submitWorkAnswers(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), null, 0L, 12, null);
        this.workAnswers = workAnswersStateHolder;
        this.aboutYourselfState = workAnswersStateHolder.getAboutYourself();
        this.otherRoleText = workAnswersStateHolder.getOtherRoleText();
        this.workEnvironmentState = workAnswersStateHolder.getWorkEnvironment();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21525(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21536(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultivariateArm attributionInlineOtherArm_delegate$lambda$0(OnboardingViewModel onboardingViewModel) {
        return onboardingViewModel.onboardingInteractor.attributionInlineOtherArm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List attributionItems_delegate$lambda$0(OnboardingViewModel onboardingViewModel) {
        return onboardingViewModel.isAttributionInlineOtherEnabled() ? onboardingViewModel.onboardingInteractor.getInlineAttributionItems() : onboardingViewModel.controlAttributionItems;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void captureAttributionComplete() {
        String id;
        AttributionItem attributionItem = (AttributionItem) this._selectedPrimaryItem.getValue();
        if (attributionItem == null || (id = attributionItem.getId()) == null) {
            return;
        }
        LinkedHashMap m14840h = C3248c.m14840h(new Pair(AnalyticsEvent.Property.ATTRIBUTION.getKey(), id));
        String str = (String) this._selectedSecondaryId.getValue();
        if (str != null) {
            m14840h.put(AnalyticsEvent.Property.SECONDARY_ATTRIBUTION.getKey(), str);
        }
        boolean isAttributionInlineOtherEnabled = isAttributionInlineOtherEnabled();
        MutableStateFlow<String> mutableStateFlow = this._secondaryFreeText;
        String obj = isAttributionInlineOtherEnabled ? StringsKt.m15189h0((String) mutableStateFlow.getValue()).toString() : (String) mutableStateFlow.getValue();
        if (StringsKt.m15169N(obj)) {
            obj = null;
        }
        if (obj != null) {
            m14840h.put(AnalyticsEvent.Property.SECONDARY_ATTRIBUTION.getKey(), obj);
        }
        this.onboardingInteractor.captureAttributionComplete(m14840h);
    }

    private final void completeAttribution() {
        if (this._selectedPrimaryItem.getValue() == null || !this.hasCompletedAttribution.compareAndSet(false, true)) {
            return;
        }
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$completeAttribution$1(this, null), 3);
    }

    private final MultivariateArm getAttributionInlineOtherArm() {
        return (MultivariateArm) this.attributionInlineOtherArm.getF27288d();
    }

    private final void nextStep(List<String> recordedNotificationCTAs, LanguageStepResult languageSelection) {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$nextStep$1(this, recordedNotificationCTAs, languageSelection, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void nextStep$default(OnboardingViewModel onboardingViewModel, List list, LanguageStepResult languageStepResult, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            languageStepResult = null;
        }
        onboardingViewModel.nextStep(list, languageStepResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reopenLanguageSuggestionsArm() {
        Job job = this.languageSuggestionsArmRefine;
        if (job != null) {
            job.mo15328e(null);
        }
        this.languageSuggestionsArmDecided = false;
        this.languageSuggestionsArmState.setValue(MultivariateArm.Unresolved);
        this.onboardingInteractor.resetLanguageSuggestionsExposure();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnboardingStep.TiyValueRepStep repTapStep(TiyRep rep) {
        int i = WhenMappings.$EnumSwitchMapping$0[rep.ordinal()];
        if (i == 1) {
            return OnboardingStep.TiyValueRepStep.EmailTapStep.INSTANCE;
        }
        if (i == 2) {
            return OnboardingStep.TiyValueRepStep.NotesTapStep.INSTANCE;
        }
        ra0.m18540d();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetWorkQuestions() {
        this.onboardingInteractor.resetWorkQuestions();
        WorkAnswersStateHolder.reset$default(this.workAnswers, null, 1, null);
        this.lastCapturedAboutYourself = null;
        this.lastCapturedWorkEnvironment = null;
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$resetWorkQuestions$1(this, null), 3);
    }

    private final void seedLanguageSuggestionsArm() {
        this.languageSuggestionsArmDecided = true;
        this.languageSuggestionsArmState.setValue(this.onboardingInteractor.languageSuggestionsArmForRender());
        if (this.languageSuggestionsArmState.getValue() == MultivariateArm.Unresolved) {
            this.languageSuggestionsArmRefine = BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$seedLanguageSuggestionsArm$1(this, null), 3);
        }
    }

    public final void addSelectedLanguage(Language language) {
        language.getClass();
        ArrayList m14784o0 = CollectionsKt.m14784o0((Collection) this._selectedLanguagesStateFlow.getValue());
        if (m14784o0.contains(language)) {
            return;
        }
        m14784o0.add(language);
        this._selectedLanguagesStateFlow.setValue(m14784o0);
    }

    public final BatteryScreenVariant batteryScreenVariantForRender() {
        return BatteryScreenVariantKt.batteryScreenVariantFrom(this.onboardingInteractor.batteryScreenVariantForRender());
    }

    public final void captureBatteryScreenVariantAssignedOnce(BatteryScreenVariant variant, String manufacturer, String brand) {
        String rawValue;
        manufacturer.getClass();
        brand.getClass();
        if (variant == null || (rawValue = variant.getRawValue()) == null || !this.hasCapturedBatteryScreenVariant.compareAndSet(false, true)) {
            return;
        }
        this.onboardingInteractor.exposeBatteryScreenVariant(rawValue);
        this.onboardingInteractor.captureBatteryScreenVariantAssigned(rawValue, manufacturer, brand);
    }

    public final boolean consumeRepDictationResult(TiyRep rep) {
        rep.getClass();
        if (this.inFlightRepDictation != rep) {
            return false;
        }
        this.inFlightRepDictation = null;
        return true;
    }

    public final boolean consumeRepMicRecovery() {
        TiyRep tiyRep = this.repMicRecoveryTarget;
        if (tiyRep == null) {
            return false;
        }
        this.repMicRecoveryTarget = null;
        resetMicRequestCount();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$consumeRepMicRecovery$1(this, tiyRep, null), 3);
        return true;
    }

    public final void exposeLanguageSuggestionsArm(MultivariateArm arm) {
        arm.getClass();
        this.onboardingInteractor.exposeLanguageSuggestionsArm(arm);
    }

    public final void finishAllSet() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void finishBasicTutorial() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void finishBothTutorials() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void finishPTTTutorial() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void finishRep() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void finishTeachLane() {
        nextStep$default(this, null, null, 3, null);
    }

    public final StateFlow<AboutYourselfUiState> getAboutYourselfState() {
        return this.aboutYourselfState;
    }

    public final List<Language> getAllLanguages() {
        return this.allLanguages;
    }

    public final List<AttributionItem> getAttributionItems() {
        return (List) this.attributionItems.getF27288d();
    }

    public final FlowBubbleUseCaseImpl getFlowBubbleUseCase() {
        return this.flowBubbleUseCase;
    }

    public final boolean getHasAgreedToAccessibilityLegal() {
        return this.hasAgreedToAccessibilityLegal;
    }

    public final StateFlow<Boolean> getHasStartedBatteryMonitor() {
        return this.hasStartedBatteryMonitor;
    }

    public final TranscriptionHistoryLimitProvider getHistoryLimitProvider() {
        return this.historyLimitProvider;
    }

    public final StateFlow<MultivariateArm> getLanguageSuggestionsArm() {
        if (!this.languageSuggestionsArmDecided) {
            seedLanguageSuggestionsArm();
        }
        return this.languageSuggestionsArmState;
    }

    public final StateFlow<Integer> getMicRequestCount() {
        return this.micRequestCount;
    }

    public final StateFlow<Float> getOnboardingProgressStateFlow() {
        return this.onboardingProgressStateFlow;
    }

    public final StateFlow<OnboardingStep> getOnboardingStepStateFlow() {
        return this.onboardingInteractor.getOnboardingStepStateFlow();
    }

    public final StateFlow<String> getOtherRoleText() {
        return this.otherRoleText;
    }

    public final StateFlow<String> getSecondaryFreeText() {
        return this.secondaryFreeText;
    }

    public final StateFlow<List<Language>> getSelectedLanguagesStateFlow() {
        return this.selectedLanguagesStateFlow;
    }

    public final StateFlow<AttributionItem> getSelectedPrimaryItem() {
        return this.selectedPrimaryItem;
    }

    public final StateFlow<String> getSelectedSecondaryId() {
        return this.selectedSecondaryId;
    }

    public final StateFlow<WorkEnvironmentUiState> getWorkEnvironmentState() {
        return this.workEnvironmentState;
    }

    public final boolean isAttributionInlineOtherEnabled() {
        return getAttributionInlineOtherArm().isTest();
    }

    public final boolean isTiyPttRevampArm() {
        return this.onboardingInteractor.isTiyPttRevampArm();
    }

    public final void markRepDictationInFlight(TiyRep rep) {
        rep.getClass();
        this.inFlightRepDictation = rep;
    }

    public final void micPermissionGrantedAfterDenials(boolean isPTTTutorial, dj4 permissionStatus) {
        permissionStatus.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$micPermissionGrantedAfterDenials$1(this, isPTTTutorial, permissionStatus, null), 3);
    }

    public final void onAboutYourselfNext() {
        this.workAnswers.submitAboutYourself(new OnboardingViewModel$onAboutYourselfNext$1(this, null));
    }

    public final void onAccessibilityLegalAgree() {
        this.recordedNotificationCTAs.add("agree");
        this.hasAgreedToAccessibilityLegal = true;
        nextStep$default(this, this.recordedNotificationCTAs, null, 2, null);
    }

    public final void onAccessibilityLegalDisagree() {
        this.recordedNotificationCTAs.add("Not now");
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onAccessibilityLegalDisagree$1(this, null), 3);
    }

    public final void onAccessibilityPermissionGranted() {
        nextStep$default(this, this.recordedNotificationCTAs, null, 2, null);
    }

    public final void onAccessibilityShortcutError() {
        if (this.hasTrackedAccessibilityShortcutError) {
            return;
        }
        this.hasTrackedAccessibilityShortcutError = true;
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onAccessibilityShortcutError$1(this, null), 3);
    }

    public final void onAttributionBack() {
        if (isAttributionInlineOtherEnabled()) {
            this.hasCompletedAttribution.set(false);
        }
        this._selectedPrimaryItem.setValue(null);
        this._selectedSecondaryId.setValue(null);
        this._secondaryFreeText.setValue("");
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onAttributionBack$1(this, null), 3);
    }

    public final void onAttributionPrimaryNext() {
        AttributionItem attributionItem = (AttributionItem) this._selectedPrimaryItem.getValue();
        if (attributionItem == null) {
            return;
        }
        if (!isAttributionInlineOtherEnabled()) {
            BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onAttributionPrimaryNext$1(null, attributionItem, this), 3);
            return;
        }
        SecondaryType secondaryAttributes = attributionItem.getSecondaryAttributes();
        if ((secondaryAttributes instanceof SecondaryType.Options) || Intrinsics.m14858c(secondaryAttributes, SecondaryType.FreeText.INSTANCE)) {
            BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onAttributionPrimaryNext$2(null, attributionItem, this), 3);
        } else if (Intrinsics.m14858c(secondaryAttributes, SecondaryType.None.INSTANCE)) {
            completeAttribution();
        } else {
            ra0.m18540d();
        }
    }

    public final void onAttributionPrimarySelected(AttributionItem item) {
        item.getClass();
        if (isAttributionInlineOtherEnabled()) {
            this.hasCompletedAttribution.set(false);
        }
        this._selectedPrimaryItem.setValue(item);
        this._selectedSecondaryId.setValue(null);
        this._secondaryFreeText.setValue("");
    }

    public final void onAttributionSecondaryFreeTextChanged(String text) {
        text.getClass();
        this._secondaryFreeText.setValue(text);
    }

    public final void onAttributionSecondaryNext() {
        if (isAttributionInlineOtherEnabled()) {
            completeAttribution();
        } else {
            BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onAttributionSecondaryNext$1(this, null), 3);
        }
    }

    public final void onAttributionSecondarySelected(String id) {
        id.getClass();
        this._selectedSecondaryId.setValue(id);
        if (!isAttributionInlineOtherEnabled() || Intrinsics.m14858c(id, "other")) {
            return;
        }
        this._secondaryFreeText.setValue("");
    }

    public final void onAttributionShown() {
        this.onboardingInteractor.exposeAttributionInlineOther(getAttributionInlineOtherArm());
    }

    public final void onBackgroundPermissionResolved() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void onBasicTutorialTranscribeCompleted() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onBasicTutorialTranscribeCompleted$1(this, null), 3);
    }

    public final void onBatteryMonitorStarted(String manufacturer) {
        manufacturer.getClass();
        this._hasStartedBatteryMonitor.setValue(Boolean.TRUE);
        this.onboardingInteractor.captureBatteryMonitorStarted(manufacturer);
    }

    public final void onBatteryMonitorStopped(String manufacturer, String reason) {
        manufacturer.getClass();
        reason.getClass();
        if (((Boolean) this._hasStartedBatteryMonitor.getValue()).booleanValue()) {
            this._hasStartedBatteryMonitor.setValue(Boolean.FALSE);
            this.onboardingInteractor.captureBatteryMonitorStopped(manufacturer, reason);
        }
    }

    public final void onDictationCompleted(boolean isPTTTutorial) {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onDictationCompleted$1(this, isPTTTutorial, null), 3);
    }

    public final void onDisplayPermissionGranted() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void onEducateBubbleIntroCompleted() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void onEducateVisibilityCompleted() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void onEducateWhatIsFlowCompleted() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void onEducationAboutPermissionsCompleted() {
        nextStep$default(this, null, null, 3, null);
    }

    public final void onLanguageSelectionChanged(Language language, boolean isSelected, AnalyticsEvent.LanguageAnalyticsEvent.Source source, String osCountryCode) {
        language.getClass();
        source.getClass();
        this.onboardingInteractor.captureLanguageSelectionChanged(language.getCode(), isSelected, source, osCountryCode);
    }

    public final void onLanguageSetupComplete(LanguageStepSubmission submission, String osCountryCode) {
        submission.getClass();
        List<Language> selectedLanguages = submission.getSelectedLanguages();
        ArrayList arrayList = new ArrayList(ok0.m17613p(selectedLanguages, 10));
        Iterator<T> it = selectedLanguages.iterator();
        while (it.hasNext()) {
            arrayList.add(((Language) it.next()).getCode());
        }
        this.sharedPrefsManager.putStringSet(PreferenceKeys.KEY_PREFERRED_LANGUAGES, CollectionsKt.m14786q0(arrayList));
        this.transcribeRepository.updatePreferredLanguages(CollectionsKt.m14786q0(arrayList));
        nextStep$default(this, null, new LanguageStepResult(arrayList, submission.getSuggestedLanguageCodes(), osCountryCode, submission.getSuggestionAddedCount(), (MultivariateArm) getLanguageSuggestionsArm().getValue()), 1, null);
    }

    public final void onMicPermissionRequested(boolean isPTTTutorial, dj4 micPermissionStatus) {
        micPermissionStatus.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onMicPermissionRequested$1(this, isPTTTutorial, micPermissionStatus, null), 3);
    }

    public final void onNoAudioTextError(boolean isPTTTutorial) {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onNoAudioTextError$1(this, isPTTTutorial, null), 3);
    }

    public final void onNotificationsPermissionResolved() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onNotificationsPermissionResolved$1(this, null), 3);
    }

    public final void onOtherRoleTextChanged(String text) {
        text.getClass();
        this.workAnswers.onOtherRoleTextChanged(text);
    }

    public final void onPTTLongPressFailed() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onPTTLongPressFailed$1(this, null), 3);
    }

    public final void onPTTTranscribeCompleted() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onPTTTranscribeCompleted$1(this, null), 3);
    }

    public final void onPrePTTNoticeAcknowledged(dj4 permissionStatus) {
        permissionStatus.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onPrePTTNoticeAcknowledged$1(this, permissionStatus, null), 3);
    }

    public final void onPrivacyNoticeAcknowledged(boolean isHelpUsImproveOn, boolean isPrivacyModeOn) {
        this.onboardingInteractor.setPrivacyPreferences(isHelpUsImproveOn, isPrivacyModeOn);
        nextStep$default(this, null, null, 3, null);
    }

    public final void onReadyFlowBarPressedError(boolean isPTTTutorial, dj4 permissionStatus) {
        permissionStatus.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onReadyFlowBarPressedError$1(this, isPTTTutorial, permissionStatus, null), 3);
    }

    public final void onRepDictationCancelled(TiyRep rep) {
        rep.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onRepDictationCancelled$1(this, rep, null), 3);
    }

    public final void onRepDictationCompleted(TiyRep rep) {
        rep.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onRepDictationCompleted$1(this, rep, null), 3);
    }

    public final void onRepDictationStarted(TiyRep rep) {
        rep.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onRepDictationStarted$1(this, rep, null), 3);
    }

    public final void onRepMicPermissionRequested(TiyRep rep, dj4 micPermissionStatus) {
        rep.getClass();
        micPermissionStatus.getClass();
        this.repMicRecoveryTarget = rep;
        onMicPermissionRequested(false, micPermissionStatus);
    }

    public final void onRepTranscribeCompleted(TiyRep rep, boolean matched) {
        rep.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onRepTranscribeCompleted$1(this, rep, matched, null), 3);
    }

    public final void onRepTranscribeFailed(TiyRep rep) {
        rep.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onRepTranscribeFailed$1(this, rep, null), 3);
    }

    public final void onRequestAccessibilityOpenSettings() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onRequestAccessibilityOpenSettings$1(this, null), 3);
    }

    public final void onRoleSelected(OnboardingRole role) {
        role.getClass();
        this.workAnswers.onRoleSelected(role);
    }

    public final void onRoleTypeSelected(OnboardingRoleType roleType) {
        roleType.getClass();
        this.workAnswers.onRoleTypeSelected(roleType);
    }

    public final void onTextFieldFocused(boolean isPTTTutorial, dj4 permissionStatus) {
        permissionStatus.getClass();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onTextFieldFocused$1(this, isPTTTutorial, permissionStatus, null), 3);
    }

    public final void onTextFieldUnfocused(boolean isPTTTutorial) {
        OnboardingStep onboardingStep = (OnboardingStep) this.onboardingInteractor.getOnboardingStepStateFlow().getValue();
        if (!isPTTTutorial && (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep)) {
            BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onTextFieldUnfocused$1(this, null), 3);
            return;
        }
        if (isPTTTutorial || !(onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep)) {
            if (isPTTTutorial || !(onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep)) {
                if (isPTTTutorial && ((onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep) || (onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep))) {
                    return;
                }
                BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$onTextFieldUnfocused$2(this, null), 3);
            }
        }
    }

    public final void onWorkEnvironmentNext() {
        this.workAnswers.submitWorkEnvironment(new OnboardingViewModel$onWorkEnvironmentNext$1(this, null));
    }

    public final void onWorkEnvironmentSelected(WorkEnvironment environment) {
        environment.getClass();
        this.workAnswers.onWorkEnvironmentSelected(environment);
    }

    public final void onWorkQuestionShown() {
        this.workAnswers.seedFromSaved(this.onboardingInteractor.savedWorkAnswers());
    }

    public final void recordNotificationCTA(String buttonPressed) {
        buttonPressed.getClass();
        this.recordedNotificationCTAs.add(buttonPressed);
    }

    public final void removeSelectedLanguage(Language language) {
        language.getClass();
        ArrayList m14784o0 = CollectionsKt.m14784o0((Collection) this._selectedLanguagesStateFlow.getValue());
        m14784o0.remove(language);
        this._selectedLanguagesStateFlow.setValue(m14784o0);
    }

    public final void resetMicRequestCount() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$resetMicRequestCount$1(this, null), 3);
    }

    public final void skipRep(TiyRep rep) {
        rep.getClass();
        this.inFlightRepDictation = null;
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$skipRep$1(this, rep, null), 3);
    }

    public final void startDictation(boolean isPTTTutorial) {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new OnboardingViewModel$startDictation$1(this, isPTTTutorial, null), 3);
    }

    public final void toggleLanguageSelection(Language language) {
        language.getClass();
        ArrayList m14784o0 = CollectionsKt.m14784o0((Collection) this._selectedLanguagesStateFlow.getValue());
        if (m14784o0.contains(language)) {
            m14784o0.remove(language);
        } else {
            m14784o0.add(language);
        }
        this._selectedLanguagesStateFlow.setValue(m14784o0);
    }

    public final void updateSelectedLanguages(List<Language> languages) {
        languages.getClass();
        this._selectedLanguagesStateFlow.setValue(languages);
    }

    @Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel$Companion;", "", "<init>", "()V", "Lbf1;", "onboardingBottomPadding", "F", "getOnboardingBottomPadding-D9Ej5fM", "()F", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: getOnboardingBottomPadding-D9Ej5fM, reason: not valid java name */
        public final float m22870getOnboardingBottomPaddingD9Ej5fM() {
            return OnboardingViewModel.onboardingBottomPadding;
        }

        private Companion() {
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel_Factory.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.interactor.OnboardingInteractor;
import com.wispr.transcription.DictationStateManager;
import com.wispr.transcription.TranscribeRepository;
import com.wispr.transcription.TranscriptionHistoryLimitProvider;
import p000.xw4;

/* loaded from: classes3.dex */
public final class OnboardingViewModel_Factory implements xw4 {
    private final xw4 dictationStateManagerProvider;
    private final xw4 flowBubbleUseCaseProvider;
    private final xw4 historyLimitProvider;
    private final xw4 onboardingInteractorProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 transcribeRepositoryProvider;

    private OnboardingViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6) {
        this.flowBubbleUseCaseProvider = xw4Var;
        this.onboardingInteractorProvider = xw4Var2;
        this.sharedPrefsManagerProvider = xw4Var3;
        this.transcribeRepositoryProvider = xw4Var4;
        this.dictationStateManagerProvider = xw4Var5;
        this.historyLimitProvider = xw4Var6;
    }

    public static OnboardingViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6) {
        return new OnboardingViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6);
    }

    public static OnboardingViewModel newInstance(FlowBubbleUseCaseImpl flowBubbleUseCaseImpl, OnboardingInteractor onboardingInteractor, SharedPrefsManager sharedPrefsManager, TranscribeRepository transcribeRepository, DictationStateManager dictationStateManager, TranscriptionHistoryLimitProvider transcriptionHistoryLimitProvider) {
        return new OnboardingViewModel(flowBubbleUseCaseImpl, onboardingInteractor, sharedPrefsManager, transcribeRepository, dictationStateManager, transcriptionHistoryLimitProvider);
    }

    @Override // p000.yw4
    public OnboardingViewModel get() {
        return newInstance((FlowBubbleUseCaseImpl) this.flowBubbleUseCaseProvider.get(), (OnboardingInteractor) this.onboardingInteractorProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (DictationStateManager) this.dictationStateManagerProvider.get(), (TranscriptionHistoryLimitProvider) this.historyLimitProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel_HiltModules.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import p000.dp6;

/* loaded from: classes3.dex */
public final class OnboardingViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(OnboardingViewModel onboardingViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private OnboardingViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.onboarding.viewmodel;

/* loaded from: classes3.dex */
public final class OnboardingViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static OnboardingViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel";
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.onboarding.viewmodel;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel_HiltModules;
import p000.j84;
import p000.xw4;

/* loaded from: classes3.dex */
public final class OnboardingViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static OnboardingViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return j84.f25529a;
    }

    public static boolean provide() {
        return OnboardingViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/viewmodel/OnboardingViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.onboarding.viewmodel;

/* loaded from: classes3.dex */
public final class OnboardingViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static OnboardingViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.onboarding.viewmodel.OnboardingViewModel";
}
