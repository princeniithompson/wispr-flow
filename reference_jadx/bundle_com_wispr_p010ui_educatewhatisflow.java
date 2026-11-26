
// ===== FILE: com/wispr/p010ui/educatewhatisflow/C2022x3a17c03a.java =====
package com.wispr.p010ui.educatewhatisflow;

/* renamed from: com.wispr.ui.educatewhatisflow.EducateWhatIsFlowViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2022x3a17c03a {
    static EducateWhatIsFlowViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.educatewhatisflow.EducateWhatIsFlowViewModel";
}

// ===== FILE: com/wispr/p010ui/educatewhatisflow/C2023x9920f6e6.java =====
package com.wispr.p010ui.educatewhatisflow;

/* renamed from: com.wispr.ui.educatewhatisflow.EducateWhatIsFlowViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2023x9920f6e6 {
    static EducateWhatIsFlowViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.educatewhatisflow.EducateWhatIsFlowViewModel";
}

// ===== FILE: com/wispr/p010ui/educatewhatisflow/EducateWhatIsFlowScreenKt.java =====
package com.wispr.p010ui.educatewhatisflow;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DpSize;
import com.wispr.p010ui.onboarding.composable.OnboardingStartedComposableKt;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C2268e6;
import p000.C2317fi;
import p000.C2392g4;
import p000.C3775uz;
import p000.C3895y4;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.ck5;
import p000.d46;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ib2;
import p000.ir5;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qy0;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.u26;
import p000.uh3;
import p000.uy0;
import p000.v12;
import p000.vo0;
import p000.vw0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/educatewhatisflow/EducateWhatIsFlowViewModel;", "viewModel", "Lkotlin/Function0;", "", "onContinue", "EducateWhatIsFlowScreen", "(Lav3;Lcom/wispr/ui/educatewhatisflow/EducateWhatIsFlowViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "onContinueClicked", "EducateWhatIsFlowComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "EducateWhatIsFlowPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EducateWhatIsFlowScreenKt {
    private static final void EducateWhatIsFlowComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(986185017);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(qa7.m18209S(then, dpSize.m22715getSmallD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, 0.0f, OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18211U);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22709getHugeD9Ej5fM()));
            C2317fi c2317fi = new C2317fi();
            c2317fi.m10549c("Voice-to-text that works ");
            int m10554h = c2317fi.m10554h(new ir5(0L, 0L, (b22) null, v12.m19911a(1), (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65527));
            try {
                c2317fi.m10549c("everywhere");
                c2317fi.m10551e(m10554h);
                OnboardingStartedComposableKt.m22864OnboardingStartedComposableWIh9qBc(null, c2317fi.m10555i(), a36.m68a(3), "Continue", function0, gp0Var, ((i3 << 9) & 57344) | 3072, 1);
                gp0Var.m11854q(true);
            } catch (Throwable th) {
                c2317fi.m10551e(m10554h);
                throw th;
            }
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(7);
            c3895y4.f42990i = av3Var3;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducateWhatIsFlowComposable$lambda$1(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        EducateWhatIsFlowComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void EducateWhatIsFlowPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1569230049);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new qy0(26);
                gp0Var.m11851o0(m11815Q);
            }
            EducateWhatIsFlowComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(24);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducateWhatIsFlowPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        EducateWhatIsFlowPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void EducateWhatIsFlowScreen(av3 av3Var, EducateWhatIsFlowViewModel educateWhatIsFlowViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        int i4;
        EducateWhatIsFlowViewModel educateWhatIsFlowViewModel2 = educateWhatIsFlowViewModel;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1772609289);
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
                if ((i & 64) == 0 ? gp0Var.m11832f(educateWhatIsFlowViewModel2) : gp0Var.m11836h(educateWhatIsFlowViewModel2)) {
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
        int i7 = 1;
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
                        educateWhatIsFlowViewModel2 = (EducateWhatIsFlowViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(EducateWhatIsFlowViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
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
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qy0(27);
                gp0Var.m11851o0(m11815Q);
            }
            u26.m19698a(false, 48, (Function0) m11815Q, gp0Var, 1);
            boolean z = ((((i6 & 112) ^ 48) > 32 && gp0Var.m11836h(educateWhatIsFlowViewModel2)) || (i6 & 48) == 32) | ((i6 & 896) == 256);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (z || m11815Q2 == tf6Var) {
                C2392g4 c2392g4 = new C2392g4(24);
                c2392g4.f18749e = educateWhatIsFlowViewModel2;
                c2392g4.f18750i = function0;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c2392g4);
                obj = c2392g4;
            }
            EducateWhatIsFlowComposable(av3Var3, (Function0) obj, gp0Var, i6 & 14, 0);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2268e6 c2268e6 = new C2268e6(i7);
            c2268e6.f16704e = av3Var3;
            c2268e6.f16707w = educateWhatIsFlowViewModel2;
            c2268e6.f16702A = function0;
            c2268e6.f16705i = i;
            c2268e6.f16706v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2268e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducateWhatIsFlowScreen$lambda$1$0(EducateWhatIsFlowViewModel educateWhatIsFlowViewModel, Function0 function0) {
        educateWhatIsFlowViewModel.onContinueClicked();
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducateWhatIsFlowScreen$lambda$2(av3 av3Var, EducateWhatIsFlowViewModel educateWhatIsFlowViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        EducateWhatIsFlowScreen(av3Var, educateWhatIsFlowViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/educatewhatisflow/EducateWhatIsFlowViewModel.java =====
package com.wispr.p010ui.educatewhatisflow;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;
import p000.dp6;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m14736d2 = {"Lcom/wispr/ui/educatewhatisflow/EducateWhatIsFlowViewModel;", "Ldp6;", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/data/preferences/SharedPrefsManager;)V", "", "onContinueClicked", "()V", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EducateWhatIsFlowViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;
    private final SharedPrefsManager sharedPrefsManager;

    public EducateWhatIsFlowViewModel(AnalyticsInteractor analyticsInteractor, SharedPrefsManager sharedPrefsManager) {
        analyticsInteractor.getClass();
        sharedPrefsManager.getClass();
        this.analyticsInteractor = analyticsInteractor;
        this.sharedPrefsManager = sharedPrefsManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onContinueClicked() {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_EDUCATE_WHAT_IS_FLOW_COMPLETED, true, false, 4, null);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.OnboardingAnalyticsEvent.OnboardingTIYIntroVideoComplete(null, 1, 0 == true ? 1 : 0), null, null, null, null, 30, null);
    }
}

// ===== FILE: com/wispr/p010ui/educatewhatisflow/EducateWhatIsFlowViewModel_Factory.java =====
package com.wispr.p010ui.educatewhatisflow;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import p000.xw4;

/* loaded from: classes3.dex */
public final class EducateWhatIsFlowViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 sharedPrefsManagerProvider;

    private EducateWhatIsFlowViewModel_Factory(xw4 xw4Var, xw4 xw4Var2) {
        this.analyticsInteractorProvider = xw4Var;
        this.sharedPrefsManagerProvider = xw4Var2;
    }

    public static EducateWhatIsFlowViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2) {
        return new EducateWhatIsFlowViewModel_Factory(xw4Var, xw4Var2);
    }

    public static EducateWhatIsFlowViewModel newInstance(AnalyticsInteractor analyticsInteractor, SharedPrefsManager sharedPrefsManager) {
        return new EducateWhatIsFlowViewModel(analyticsInteractor, sharedPrefsManager);
    }

    @Override // p000.yw4
    public EducateWhatIsFlowViewModel get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/educatewhatisflow/EducateWhatIsFlowViewModel_HiltModules.java =====
package com.wispr.p010ui.educatewhatisflow;

import p000.dp6;

/* loaded from: classes3.dex */
public final class EducateWhatIsFlowViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(EducateWhatIsFlowViewModel educateWhatIsFlowViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private EducateWhatIsFlowViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/educatewhatisflow/EducateWhatIsFlowViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.educatewhatisflow;

import com.wispr.p010ui.educatewhatisflow.EducateWhatIsFlowViewModel_HiltModules;
import p000.mj1;
import p000.xw4;

/* loaded from: classes3.dex */
public final class EducateWhatIsFlowViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static EducateWhatIsFlowViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return mj1.f31341a;
    }

    public static boolean provide() {
        return EducateWhatIsFlowViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
