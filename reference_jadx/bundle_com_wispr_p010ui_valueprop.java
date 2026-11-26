
// ===== FILE: com/wispr/p010ui/valueprop/ValuePropInteractor.java =====
package com.wispr.p010ui.valueprop;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0002\b\b¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, m14736d2 = {"Lcom/wispr/ui/valueprop/ValuePropInteractor;", "", "analyticsInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "sharedPrefsManager", "Lcom/wispr/data/preferences/SharedPrefsManager;", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/data/preferences/SharedPrefsManager;)V", "Ljavax/inject/Inject;", "onValuePropRead", "", "didReadValueProp", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ValuePropInteractor {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final SharedPrefsManager sharedPrefsManager;

    public ValuePropInteractor(AnalyticsInteractor analyticsInteractor, SharedPrefsManager sharedPrefsManager) {
        analyticsInteractor.getClass();
        sharedPrefsManager.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.sharedPrefsManager = sharedPrefsManager;
    }

    public final boolean didReadValueProp() {
        return this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_VALUE_PROP_READ, false);
    }

    public final void onValuePropRead() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_VALUE_PROP_READ, true, false, 4, null);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingStart.INSTANCE, null, null, null, null, 30, null);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingValuePropComplete.INSTANCE, null, null, null, null, 30, null);
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropInteractor_Factory.java =====
package com.wispr.p010ui.valueprop;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class ValuePropInteractor_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 sharedPrefsManagerProvider;

    private ValuePropInteractor_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.analyticsInteractorProvider = xw4Var;
        this.sharedPrefsManagerProvider = xw4Var2;
    }

    public static ValuePropInteractor_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new ValuePropInteractor_Factory(xw4Var, xw4Var2);
    }

    public static ValuePropInteractor newInstance(AnalyticsInteractor analyticsInteractor, SharedPrefsManager sharedPrefsManager) {
        return new ValuePropInteractor(analyticsInteractor, sharedPrefsManager);
    }

    @Override // p000.yw4
    public ValuePropInteractor get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropScreenKt$ValuePropScreen$1$1.java =====
package com.wispr.p010ui.valueprop;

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
@sz0(m19200c = "com.wispr.ui.valueprop.ValuePropScreenKt$ValuePropScreen$1$1", m19201f = "ValuePropScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ValuePropScreenKt$ValuePropScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ ValuePropViewModel f14998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValuePropScreenKt$ValuePropScreen$1$1(ValuePropViewModel valuePropViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14998d = valuePropViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ValuePropScreenKt$ValuePropScreen$1$1(this.f14998d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ValuePropScreenKt$ValuePropScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14998d.onValuePropViewed();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropScreenKt.java =====
package com.wispr.p010ui.valueprop;

import com.wispr.p010ui.valueprop.composable.ValuePropComposableKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.C2268e6;
import p000.av3;
import p000.ec4;
import p000.f35;
import p000.gp0;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.qc4;
import p000.qi5;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uh3;
import p000.vw0;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/valueprop/ValuePropViewModel;", "valuePropViewModel", "Lkotlin/Function0;", "", "onValuePropRead", "ValuePropScreen", "(Lav3;Lcom/wispr/ui/valueprop/ValuePropViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ValuePropScreenKt {
    public static final void ValuePropScreen(av3 av3Var, ValuePropViewModel valuePropViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        int i4;
        ValuePropViewModel valuePropViewModel2 = valuePropViewModel;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(936068425);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var.m11832f(valuePropViewModel2) : gp0Var.m11836h(valuePropViewModel2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            }
            i4 = 16;
            i3 |= i4;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 256 : 128;
        }
        int i6 = i3;
        if (gp0Var.m11817V(i6 & 1, (i6 & 147) != 146)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
                if ((i2 & 2) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        valuePropViewModel2 = (ValuePropViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(ValuePropViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        i6 &= -113;
                    }
                }
            } else {
                gp0Var.m11820Y();
                if ((i2 & 2) != 0) {
                    i6 &= -113;
                }
                av3Var3 = av3Var2;
            }
            gp0Var.m11856r();
            Unit unit = Unit.f27308a;
            int i7 = (i6 & 112) ^ 48;
            boolean z = (i7 > 32 && gp0Var.m11836h(valuePropViewModel2)) || (i6 & 48) == 32;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (z || m11815Q == tf6Var) {
                m11815Q = new ValuePropScreenKt$ValuePropScreen$1$1(valuePropViewModel2, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q);
            boolean z2 = ((i7 > 32 && gp0Var.m11836h(valuePropViewModel2)) || (i6 & 48) == 32) | ((i6 & 896) == 256);
            Object m11815Q2 = gp0Var.m11815Q();
            int i8 = 14;
            Object obj = m11815Q2;
            if (z2 || m11815Q2 == tf6Var) {
                qi5 qi5Var = new qi5(i8);
                qi5Var.f35608e = valuePropViewModel2;
                qi5Var.f35609i = function0;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(qi5Var);
                obj = qi5Var;
            }
            ValuePropComposableKt.ValuePropComposable(av3Var3, (Function0) obj, gp0Var, i6 & 14, 0);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2268e6 c2268e6 = new C2268e6(10);
            c2268e6.f16704e = av3Var3;
            c2268e6.f16707w = valuePropViewModel2;
            c2268e6.f16702A = function0;
            c2268e6.f16705i = i;
            c2268e6.f16706v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2268e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValuePropScreen$lambda$1$0(ValuePropViewModel valuePropViewModel, Function0 function0) {
        valuePropViewModel.onGetStartedTapped();
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValuePropScreen$lambda$2(av3 av3Var, ValuePropViewModel valuePropViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        ValuePropScreen(av3Var, valuePropViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropViewModel.java =====
package com.wispr.p010ui.valueprop;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.shared.analytics.AnalyticsEvent;
import kotlin.Metadata;
import p000.dp6;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lcom/wispr/ui/valueprop/ValuePropViewModel;", "Ldp6;", "Lcom/wispr/ui/valueprop/ValuePropInteractor;", "valuePropInteractor", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lcom/wispr/ui/valueprop/ValuePropInteractor;Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "onValuePropViewed", "()V", "onGetStartedTapped", "Lcom/wispr/ui/valueprop/ValuePropInteractor;", "Lcom/wispr/analytics/AnalyticsInteractor;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ValuePropViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final ValuePropInteractor valuePropInteractor;

    public ValuePropViewModel(ValuePropInteractor valuePropInteractor, AnalyticsInteractor analyticsInteractor) {
        valuePropInteractor.getClass();
        analyticsInteractor.getClass();
        this.valuePropInteractor = valuePropInteractor;
        this.analyticsInteractor = analyticsInteractor;
    }

    public final void onGetStartedTapped() {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.OnboardingAnalyticsEvent.GetStartedTapped.INSTANCE, null, null, null, null, 30, null);
        this.valuePropInteractor.onValuePropRead();
    }

    public final void onValuePropViewed() {
        AnalyticsInteractor.capture$default(this.analyticsInteractor, AnalyticsEvent.OnboardingAnalyticsEvent.ValuePropViewed.INSTANCE, null, null, null, null, 30, null);
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropViewModel_Factory.java =====
package com.wispr.p010ui.valueprop;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class ValuePropViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 valuePropInteractorProvider;

    private ValuePropViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.valuePropInteractorProvider = xw4Var;
        this.analyticsInteractorProvider = xw4Var2;
    }

    public static ValuePropViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new ValuePropViewModel_Factory(xw4Var, xw4Var2);
    }

    public static ValuePropViewModel newInstance(ValuePropInteractor valuePropInteractor, AnalyticsInteractor analyticsInteractor) {
        return new ValuePropViewModel(valuePropInteractor, analyticsInteractor);
    }

    @Override // p000.yw4
    public ValuePropViewModel get() {
        return newInstance((ValuePropInteractor) this.valuePropInteractorProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropViewModel_HiltModules.java =====
package com.wispr.p010ui.valueprop;

import p000.dp6;

/* loaded from: classes3.dex */
public final class ValuePropViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(ValuePropViewModel valuePropViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private ValuePropViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.valueprop;

/* loaded from: classes3.dex */
public final class ValuePropViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static ValuePropViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.valueprop.ValuePropViewModel";
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.valueprop;

import com.wispr.p010ui.valueprop.ValuePropViewModel_HiltModules;
import p000.mm6;
import p000.xw4;

/* loaded from: classes3.dex */
public final class ValuePropViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static ValuePropViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return mm6.f31386a;
    }

    public static boolean provide() {
        return ValuePropViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/ValuePropViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.valueprop;

/* loaded from: classes3.dex */
public final class ValuePropViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static ValuePropViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.valueprop.ValuePropViewModel";
}
