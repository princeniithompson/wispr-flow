
// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideInternalScreenKt.java =====
package com.wispr.p010ui.payment.internaltools;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.SettingsSelectableRowKt;
import com.wispr.design.components.WarningCalloutKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.payment.internaltools.SimulatedPlanPreset;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C0015ae;
import p000.C2256dv;
import p000.C2392g4;
import p000.C3423m6;
import p000.C3460n5;
import p000.C3583q6;
import p000.C3685so;
import p000.C3693st;
import p000.C3793vf;
import p000.C3883xu;
import p000.av3;
import p000.cd4;
import p000.db0;
import p000.e20;
import p000.e95;
import p000.ec4;
import p000.f20;
import p000.f35;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.ra0;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.u26;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u000f\u0010\u0017\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u000f\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0015\u001a\u000f\u0010\u0019\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0019\u0010\u0015\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001f\"\u0014\u0010!\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001f\"\u0014\u0010#\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001f¨\u0006&²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideInternalViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "BillingPlanOverrideInternalScreen", "(Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideInternalViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideUiState;", "state", "Lkotlin/Function1;", "Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "onSelect", "BillingPlanOverrideInternalComposable", "(Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "preset", "", "selected", "enabled", "PresetRow", "(Lcom/wispr/payment/internaltools/SimulatedPlanPreset;ZZLkotlin/jvm/functions/Function1;Lyo0;I)V", "BillingPlanOverrideRealPlanPreview", "(Lyo0;I)V", "BillingPlanOverrideSelectedPreview", "BillingPlanOverrideEntitlementPreview", "BillingPlanOverrideDisabledPreview", "BillingPlanOverrideLargeFontPreview", "Le95;", "CardShape", "Le95;", "", "REAL_PLAN_TITLE", "Ljava/lang/String;", "CALLOUT_ENABLED", "CALLOUT_ENTITLEMENT", "CALLOUT_DISABLED", "NOTIFICATIONS_NOTE", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BillingPlanOverrideInternalScreenKt {
    private static final String CALLOUT_DISABLED = "Simulation is off: android_internal_billing_plans_test is disabled for this account. Showing your real plan.";
    private static final String CALLOUT_ENABLED = "Internal testing only. This device renders the selected plan everywhere in the app. Your real subscription and billing are unchanged, and any purchase you make while simulating is real. \"Explore plan\" checks your real plan with the backend before it opens the paywall.";
    private static final String CALLOUT_ENTITLEMENT = "A Play entitlement is active on this device: upsells and word limits keep treating you as Pro. The Plan page shows it as your plan unless the simulated plan is a paid one (Stripe, Growth, Enterprise) — those outrank it, as a real backend plan would.";
    private static final e95 CardShape = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
    private static final String NOTIFICATIONS_NOTE = "The warning and soft-limit notices fire once per week each, the hard-cap alert on every held press; switching plans does not reset the weekly ones.";
    private static final String REAL_PLAN_TITLE = "Use my real plan";

    private static final void BillingPlanOverrideDisabledPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-502318635);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BillingPlanOverrideUiState billingPlanOverrideUiState = new BillingPlanOverrideUiState(false, SimulatedPlanPreset.UnknownSku, false);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(22);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(23);
                gp0Var.m11851o0(m11815Q2);
            }
            BillingPlanOverrideInternalComposable(billingPlanOverrideUiState, function1, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(26);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideDisabledPreview$lambda$0$0(SimulatedPlanPreset simulatedPlanPreset) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideDisabledPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BillingPlanOverrideDisabledPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BillingPlanOverrideEntitlementPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1092510402);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BillingPlanOverrideUiState billingPlanOverrideUiState = new BillingPlanOverrideUiState(true, SimulatedPlanPreset.Basic, true);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(18);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(21);
                gp0Var.m11851o0(m11815Q2);
            }
            BillingPlanOverrideInternalComposable(billingPlanOverrideUiState, function1, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(25);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideEntitlementPreview$lambda$0$0(SimulatedPlanPreset simulatedPlanPreset) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideEntitlementPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BillingPlanOverrideEntitlementPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void BillingPlanOverrideInternalComposable(BillingPlanOverrideUiState billingPlanOverrideUiState, Function1<? super SimulatedPlanPreset, Unit> function1, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        billingPlanOverrideUiState.getClass();
        function1.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-792159463);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(billingPlanOverrideUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i4 = 0;
        int i5 = 3;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 147) != 146)) {
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new ug4(0L);
                gp0Var2.m11851o0(m11815Q);
            }
            gy3 gy3Var = (gy3) m11815Q;
            boolean z = (i2 & 112) == 32;
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj = m11815Q2;
            if (z || m11815Q2 == tf6Var) {
                C0015ae c0015ae = new C0015ae(i5);
                c0015ae.f388e = function1;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c0015ae);
                obj = c0015ae;
            }
            C3423m6 c3423m6 = new C3423m6(i5);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-1478544171, c3423m6, gp0Var2);
            long surfaceLight = ColorKt.getSurfaceLight();
            f20 f20Var = new f20(i4);
            f20Var.f17641i = billingPlanOverrideUiState;
            f20Var.f17642v = (Function0) obj;
            f20Var.f17640e = function1;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            i3 = 3;
            ec4.m9965a(null, m12497E, null, null, null, 0, surfaceLight, 0L, null, i13.m12497E(976380906, f20Var, gp0Var2), gp0Var, 805306416, 445);
        } else {
            gp0Var = gp0Var2;
            i3 = 3;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(i3);
            c3793vf.f40340v = billingPlanOverrideUiState;
            c3793vf.f40341w = function1;
            c3793vf.f40338e = function0;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    private static final long BillingPlanOverrideInternalComposable$lambda$1(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void BillingPlanOverrideInternalComposable$lambda$2(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalComposable$lambda$3$0(Function1 function1) {
        function1.invoke(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalComposable$lambda$4(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        int i2 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> lambda$306284944$ui = ComposableSingletons$BillingPlanOverrideInternalScreenKt.INSTANCE.getLambda$306284944$ui();
            C3423m6 c3423m6 = new C3423m6(i2);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-1629636914, c3423m6, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m834a(lambda$306284944$ui, null, m12497E, null, 0.0f, null, ua6.m19769c(ColorKt.getSurfaceLight(), 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 390, 186);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r4 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit BillingPlanOverrideInternalComposable$lambda$4$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long BillingPlanOverrideInternalComposable$lambda$1 = BillingPlanOverrideInternalComposable$lambda$1(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(i2);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(BillingPlanOverrideInternalComposable$lambda$1, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalComposable$lambda$4$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        BillingPlanOverrideInternalComposable$lambda$2(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalComposable$lambda$5(BillingPlanOverrideUiState billingPlanOverrideUiState, Function0 function0, Function1 function1, cd4 cd4Var, yo0 yo0Var, int i) {
        cd4Var.getClass();
        int i2 = (i & 6) == 0 ? i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2) : i;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            av3 m18206P = qa7.m18206P(AbstractC0119b.f2069c, cd4Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m19692R = u26.m19692R(qa7.m18209S(m18206P, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), u26.m19690P(gp0Var), true, true);
            t10 t10Var = g26.f18686T;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m19692R);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m17638a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function12 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function12);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            float m22715getSmallD9Ej5fM = dpSize.m22715getSmallD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, m22715getSmallD9Ej5fM));
            WarningCalloutKt.m22757WarningCallouteaDK9VM(billingPlanOverrideUiState.getEnabled() ? CALLOUT_ENABLED : CALLOUT_DISABLED, null, 0L, 0L, gp0Var, 0, 14);
            if (billingPlanOverrideUiState.getEnabled() && billingPlanOverrideUiState.getStoreEntitlementActive()) {
                gp0Var.m11831e0(2019652919);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                WarningCalloutKt.m22757WarningCallouteaDK9VM(CALLOUT_ENTITLEMENT, null, 0L, 0L, gp0Var, 6, 14);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(2019786498);
                gp0Var.m11854q(false);
            }
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            long j = wk0.f41513f;
            e95 e95Var = CardShape;
            av3 m16965t = nf4.m16965t(nx3.m17278w(nx3.m17272q(m626e, j, e95Var), e95Var));
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m16965t);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a2, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function12);
            ha4.m12129z(gp0Var, m1010d2, function24);
            SettingsSelectableRowKt.SettingsSelectableRow(REAL_PLAN_TITLE, billingPlanOverrideUiState.getSelected() == null, function0, null, null, false, gp0Var, 6, 56);
            gp0Var.m11831e0(-854486261);
            for (SimulatedPlanPreset simulatedPlanPreset : SimulatedPlanPreset.getEntries()) {
                gp0 gp0Var2 = gp0Var;
                zx6.m21720a(null, DpSize.INSTANCE.m22708getHairlineD9Ej5fM(), ColorKt.getNeutral300(), gp0Var2, 0, 1);
                gp0Var = gp0Var2;
                PresetRow(simulatedPlanPreset, billingPlanOverrideUiState.getSelected() == simulatedPlanPreset, billingPlanOverrideUiState.getEnabled(), function1, gp0Var, 0);
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
            DpSize dpSize2 = DpSize.INSTANCE;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize2.m22712getMediumD9Ej5fM()));
            gp0 gp0Var3 = gp0Var;
            h76.m12055d(NOTIFICATIONS_NOTE, qa7.m18209S(xu3Var, dpSize2.m22707getExtraSmallD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemSubtitleStyle(), gp0Var3, 6, 0, 131068);
            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize2.m22710getLargeD9Ej5fM()));
            gp0Var3.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalComposable$lambda$6(BillingPlanOverrideUiState billingPlanOverrideUiState, Function1 function1, Function0 function0, int i, yo0 yo0Var, int i2) {
        BillingPlanOverrideInternalComposable(billingPlanOverrideUiState, function1, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if ((r25 & 1) != 0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BillingPlanOverrideInternalScreen(BillingPlanOverrideInternalViewModel billingPlanOverrideInternalViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        BillingPlanOverrideInternalViewModel billingPlanOverrideInternalViewModel2;
        int i4;
        BillingPlanOverrideInternalViewModel billingPlanOverrideInternalViewModel3 = billingPlanOverrideInternalViewModel;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(631326263);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var.m11832f(billingPlanOverrideInternalViewModel3) : gp0Var.m11836h(billingPlanOverrideInternalViewModel3)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        int i5 = i3;
        int i6 = 1;
        if (gp0Var.m11817V(i5 & 1, (i5 & 19) != 18)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                if ((i2 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        billingPlanOverrideInternalViewModel3 = (BillingPlanOverrideInternalViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(BillingPlanOverrideInternalViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        i5 &= -15;
                    }
                }
                gp0Var.m11856r();
                BillingPlanOverrideUiState BillingPlanOverrideInternalScreen$lambda$0 = BillingPlanOverrideInternalScreen$lambda$0(AbstractC0498a.m1665b(billingPlanOverrideInternalViewModel3.getUiState(), gp0Var, 0));
                boolean z = (((i5 & 14) ^ 6) > 4 && gp0Var.m11836h(billingPlanOverrideInternalViewModel3)) || (i5 & 6) == 4;
                Object m11815Q = gp0Var.m11815Q();
                if (z || m11815Q == xo0.f42596a) {
                    billingPlanOverrideInternalViewModel2 = billingPlanOverrideInternalViewModel3;
                    C2156x9929ecf1 c2156x9929ecf1 = new C2156x9929ecf1(1, billingPlanOverrideInternalViewModel2, BillingPlanOverrideInternalViewModel.class, "select", "select(Lcom/wispr/payment/internaltools/SimulatedPlanPreset;)V", 0);
                    gp0Var.m11851o0(c2156x9929ecf1);
                    m11815Q = c2156x9929ecf1;
                } else {
                    billingPlanOverrideInternalViewModel2 = billingPlanOverrideInternalViewModel3;
                }
                BillingPlanOverrideInternalComposable(BillingPlanOverrideInternalScreen$lambda$0, (Function1) ((vz2) m11815Q), function0, gp0Var, (i5 << 3) & 896);
                billingPlanOverrideInternalViewModel3 = billingPlanOverrideInternalViewModel2;
            } else {
                gp0Var.m11820Y();
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(i6);
            c3460n5.f31914w = billingPlanOverrideInternalViewModel3;
            c3460n5.f31911e = function0;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    private static final BillingPlanOverrideUiState BillingPlanOverrideInternalScreen$lambda$0(zt5 zt5Var) {
        return (BillingPlanOverrideUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalScreen$lambda$2(BillingPlanOverrideInternalViewModel billingPlanOverrideInternalViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BillingPlanOverrideInternalScreen(billingPlanOverrideInternalViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BillingPlanOverrideLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1321149825);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BillingPlanOverrideUiState billingPlanOverrideUiState = new BillingPlanOverrideUiState(true, SimulatedPlanPreset.ProTrial, false);
            Object m11815Q = gp0Var.m11815Q();
            int i2 = 20;
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(i2);
                gp0Var.m11851o0(m11815Q2);
            }
            BillingPlanOverrideInternalComposable(billingPlanOverrideUiState, function1, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(23);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideLargeFontPreview$lambda$0$0(SimulatedPlanPreset simulatedPlanPreset) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideLargeFontPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BillingPlanOverrideLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BillingPlanOverrideRealPlanPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-628689920);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BillingPlanOverrideUiState billingPlanOverrideUiState = new BillingPlanOverrideUiState(true, null, false);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(21);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(22);
                gp0Var.m11851o0(m11815Q2);
            }
            BillingPlanOverrideInternalComposable(billingPlanOverrideUiState, function1, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(24);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideRealPlanPreview$lambda$0$0(SimulatedPlanPreset simulatedPlanPreset) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideRealPlanPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BillingPlanOverrideRealPlanPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BillingPlanOverrideSelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-279004748);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BillingPlanOverrideUiState billingPlanOverrideUiState = new BillingPlanOverrideUiState(true, SimulatedPlanPreset.Growth, false);
            Object m11815Q = gp0Var.m11815Q();
            int i2 = 19;
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(i2);
                gp0Var.m11851o0(m11815Q2);
            }
            BillingPlanOverrideInternalComposable(billingPlanOverrideUiState, function1, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(22);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideSelectedPreview$lambda$0$0(SimulatedPlanPreset simulatedPlanPreset) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideSelectedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BillingPlanOverrideSelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        if (r2 == p000.xo0.f42596a) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void PresetRow(SimulatedPlanPreset simulatedPlanPreset, boolean z, boolean z2, Function1<? super SimulatedPlanPreset, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        boolean z3;
        boolean z4;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(739643657);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(simulatedPlanPreset.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11834g(z2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 2048 : 1024;
        }
        int i3 = 0;
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            String label = simulatedPlanPreset.getLabel();
            boolean z5 = true;
            String detail = simulatedPlanPreset.getDetail();
            boolean z6 = (i2 & 7168) == 2048;
            if ((i2 & 14) != 4) {
                z5 = false;
            }
            boolean z7 = z6 | z5;
            Object m11815Q = gp0Var.m11815Q();
            if (!z7) {
                obj = m11815Q;
            }
            C2392g4 c2392g4 = new C2392g4(17);
            c2392g4.f18749e = function1;
            c2392g4.f18750i = simulatedPlanPreset;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2392g4);
            obj = c2392g4;
            z3 = z;
            z4 = z2;
            SettingsSelectableRowKt.SettingsSelectableRow(label, z3, (Function0) obj, null, detail, z4, gp0Var, (i2 & 112) | ((i2 << 9) & 458752), 8);
        } else {
            z3 = z;
            z4 = z2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            e20 e20Var = new e20(i3);
            e20Var.f16525w = simulatedPlanPreset;
            e20Var.f16522e = z3;
            e20Var.f16523i = z4;
            e20Var.f16520A = function1;
            e20Var.f16524v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = e20Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetRow$lambda$0$0(Function1 function1, SimulatedPlanPreset simulatedPlanPreset) {
        function1.invoke(simulatedPlanPreset);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetRow$lambda$1(SimulatedPlanPreset simulatedPlanPreset, boolean z, boolean z2, Function1 function1, int i, yo0 yo0Var, int i2) {
        PresetRow(simulatedPlanPreset, z, z2, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideInternalSettingsItemKt.java =====
package com.wispr.p010ui.payment.internaltools;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0425q;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.DpSize;
import com.wispr.p010ui.settings.SettingsItemKt;
import com.wispr.payment.internaltools.SimulatedPlanPreset;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C3895y4;
import p000.av3;
import p000.db0;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.ol0;
import p000.qc4;
import p000.ql0;
import p000.ra0;
import p000.t05;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "BillingPlanOverrideInternalSettingsItem", "(Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "", "SIMULATE_PLAN_TITLE", "Ljava/lang/String;", "REAL_PLAN_DESCRIPTION", "Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideUiState;", "state", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BillingPlanOverrideInternalSettingsItemKt {
    private static final String REAL_PLAN_DESCRIPTION = "Using your real plan";
    public static final String SIMULATE_PLAN_TITLE = "Simulate billing plan";

    public static final void BillingPlanOverrideInternalSettingsItem(Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function02;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-125517397);
        int i4 = 2;
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        int i6 = 1;
        int i7 = 3;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            if (i5 != 0) {
                av3Var = xu3Var;
            }
            if (((Boolean) gp0Var.m11840j(AbstractC0425q.f4909a)).booleanValue()) {
                t05 m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C3895y4 c3895y4 = new C3895y4(i6);
                    c3895y4.f42989e = function0;
                    c3895y4.f42990i = av3Var;
                    c3895y4.f42991v = i;
                    c3895y4.f42992w = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c3895y4;
                    return;
                }
                return;
            }
            mp6 m19815a = uh3.m19815a(gp0Var);
            if (m19815a == null) {
                ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            uy3 m1665b = AbstractC0498a.m1665b(((BillingPlanOverrideInternalViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(BillingPlanOverrideInternalViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var)).getUiState(), gp0Var, 0);
            if (!BillingPlanOverrideInternalSettingsItem$lambda$1(m1665b).getEnabled()) {
                t05 m11860u2 = gp0Var.m11860u();
                if (m11860u2 != null) {
                    C3895y4 c3895y42 = new C3895y4(i4);
                    c3895y42.f42989e = function0;
                    c3895y42.f42990i = av3Var;
                    c3895y42.f42991v = i;
                    c3895y42.f42992w = i2;
                    VarHandle.storeStoreFence();
                    m11860u2.f38135d = c3895y42;
                    return;
                }
                return;
            }
            SimulatedPlanPreset selected = BillingPlanOverrideInternalSettingsItem$lambda$1(m1665b).getSelected();
            boolean m11828d = gp0Var.m11828d(selected == null ? -1 : selected.ordinal());
            Object m11815Q = gp0Var.m11815Q();
            if (m11828d || m11815Q == xo0.f42596a) {
                SimulatedPlanPreset selected2 = BillingPlanOverrideInternalSettingsItem$lambda$1(m1665b).getSelected();
                m11815Q = selected2 != null ? db0.m9159i("Simulating: ", selected2.getLabel()) : REAL_PLAN_DESCRIPTION;
                gp0Var.m11851o0(m11815Q);
            }
            String str = (String) m11815Q;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
            function02 = function0;
            SettingsItemKt.SettingsItem(SIMULATE_PLAN_TITLE, function02, null, str, false, gp0Var, ((i3 << 3) & 112) | 6, 20);
            gp0Var.m11854q(true);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u3 = gp0Var.m11860u();
        if (m11860u3 != null) {
            C3895y4 c3895y43 = new C3895y4(i7);
            c3895y43.f42989e = function02;
            c3895y43.f42990i = av3Var;
            c3895y43.f42991v = i;
            c3895y43.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u3.f38135d = c3895y43;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalSettingsItem$lambda$0(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        BillingPlanOverrideInternalSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final BillingPlanOverrideUiState BillingPlanOverrideInternalSettingsItem$lambda$1(zt5 zt5Var) {
        return (BillingPlanOverrideUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalSettingsItem$lambda$2(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        BillingPlanOverrideInternalSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillingPlanOverrideInternalSettingsItem$lambda$5(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        BillingPlanOverrideInternalSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideInternalViewModel$uiState$1.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.internaltools.SimulatedPlanPreset;
import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideUiState;", "enabled", "", "selected", "Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalViewModel$uiState$1", m19201f = "BillingPlanOverrideInternalViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class BillingPlanOverrideInternalViewModel$uiState$1 extends SuspendLambda implements v52 {

    /* renamed from: d */
    public /* synthetic */ boolean f14764d;

    /* renamed from: e */
    public /* synthetic */ SimulatedPlanPreset f14765e;

    /* renamed from: i */
    public /* synthetic */ StoreEntitlement f14766i;

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        BillingPlanOverrideInternalViewModel$uiState$1 billingPlanOverrideInternalViewModel$uiState$1 = new BillingPlanOverrideInternalViewModel$uiState$1(4, (nv0) obj4);
        billingPlanOverrideInternalViewModel$uiState$1.f14764d = booleanValue;
        billingPlanOverrideInternalViewModel$uiState$1.f14765e = (SimulatedPlanPreset) obj2;
        billingPlanOverrideInternalViewModel$uiState$1.f14766i = (StoreEntitlement) obj3;
        return billingPlanOverrideInternalViewModel$uiState$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f14764d;
        SimulatedPlanPreset simulatedPlanPreset = this.f14765e;
        StoreEntitlement storeEntitlement = this.f14766i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        boolean z2 = false;
        if (storeEntitlement != null && storeEntitlement.isProActive()) {
            z2 = true;
        }
        return new BillingPlanOverrideUiState(z, simulatedPlanPreset, z2);
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideInternalViewModel.java =====
package com.wispr.p010ui.payment.internaltools;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.internaltools.InternalPlanOverrideGate;
import com.wispr.payment.internaltools.InternalPlanOverrideStore;
import com.wispr.payment.internaltools.SimulatedPlanPreset;
import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import p000.dk0;
import p000.dp6;
import p000.fp6;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideInternalViewModel;", "Ldp6;", "Lcom/wispr/payment/internaltools/InternalPlanOverrideStore;", ProductResponseJsonKeys.STORE, "Lcom/wispr/payment/internaltools/InternalPlanOverrideGate;", "gate", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "purchaseInteractor", "<init>", "(Lcom/wispr/payment/internaltools/InternalPlanOverrideStore;Lcom/wispr/payment/internaltools/InternalPlanOverrideGate;Lcom/wispr/payment/interactor/PurchaseInteractor;)V", "Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "preset", "", "select", "(Lcom/wispr/payment/internaltools/SimulatedPlanPreset;)V", "Lcom/wispr/payment/internaltools/InternalPlanOverrideStore;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BillingPlanOverrideInternalViewModel extends dp6 {
    public static final int $stable = 8;
    private final InternalPlanOverrideStore store;
    private final StateFlow<BillingPlanOverrideUiState> uiState;

    public BillingPlanOverrideInternalViewModel(InternalPlanOverrideStore internalPlanOverrideStore, InternalPlanOverrideGate internalPlanOverrideGate, PurchaseInteractor purchaseInteractor) {
        internalPlanOverrideStore.getClass();
        internalPlanOverrideGate.getClass();
        purchaseInteractor.getClass();
        this.store = internalPlanOverrideStore;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 m15464g = FlowKt.m15464g(internalPlanOverrideGate.isEnabledFlow(), internalPlanOverrideStore.getSelectedPreset(), purchaseInteractor.getStoreEntitlement(), new BillingPlanOverrideInternalViewModel$uiState$1(4, null));
        dk0 m11349a = fp6.m11349a(this);
        SharingStarted m15515a = SharingStarted.Companion.m15515a(2);
        boolean isEnabled = internalPlanOverrideGate.isEnabled();
        SimulatedPlanPreset simulatedPlanPreset = (SimulatedPlanPreset) internalPlanOverrideStore.getSelectedPreset().getValue();
        StoreEntitlement storeEntitlement = (StoreEntitlement) purchaseInteractor.getStoreEntitlement().getValue();
        boolean z = false;
        if (storeEntitlement != null && storeEntitlement.isProActive()) {
            z = true;
        }
        this.uiState = FlowKt.m15455G(m15464g, m11349a, m15515a, new BillingPlanOverrideUiState(isEnabled, simulatedPlanPreset, z));
    }

    public final StateFlow<BillingPlanOverrideUiState> getUiState() {
        return this.uiState;
    }

    public final void select(SimulatedPlanPreset preset) {
        this.store.select(preset);
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideInternalViewModel_Factory.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.internaltools.InternalPlanOverrideGate;
import com.wispr.payment.internaltools.InternalPlanOverrideStore;
import p000.xw4;

/* loaded from: classes3.dex */
public final class BillingPlanOverrideInternalViewModel_Factory implements xw4 {
    private final xw4 gateProvider;
    private final xw4 purchaseInteractorProvider;
    private final xw4 storeProvider;

    private BillingPlanOverrideInternalViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        this.storeProvider = xw4Var;
        this.gateProvider = xw4Var2;
        this.purchaseInteractorProvider = xw4Var3;
    }

    public static BillingPlanOverrideInternalViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3) {
        return new BillingPlanOverrideInternalViewModel_Factory(xw4Var, xw4Var2, xw4Var3);
    }

    public static BillingPlanOverrideInternalViewModel newInstance(InternalPlanOverrideStore internalPlanOverrideStore, InternalPlanOverrideGate internalPlanOverrideGate, PurchaseInteractor purchaseInteractor) {
        return new BillingPlanOverrideInternalViewModel(internalPlanOverrideStore, internalPlanOverrideGate, purchaseInteractor);
    }

    @Override // p000.yw4
    public BillingPlanOverrideInternalViewModel get() {
        return newInstance((InternalPlanOverrideStore) this.storeProvider.get(), (InternalPlanOverrideGate) this.gateProvider.get(), (PurchaseInteractor) this.purchaseInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideInternalViewModel_HiltModules.java =====
package com.wispr.p010ui.payment.internaltools;

import p000.dp6;

/* loaded from: classes3.dex */
public final class BillingPlanOverrideInternalViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(BillingPlanOverrideInternalViewModel billingPlanOverrideInternalViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private BillingPlanOverrideInternalViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/BillingPlanOverrideUiState.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.internaltools.SimulatedPlanPreset;
import kotlin.Metadata;
import p000.AbstractC2387g;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\u0002\b\u0019¨\u0006\u0018"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/BillingPlanOverrideUiState;", "", "enabled", "", "selected", "Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "storeEntitlementActive", "<init>", "(ZLcom/wispr/payment/internaltools/SimulatedPlanPreset;Z)V", "getEnabled", "()Z", "getSelected", "()Lcom/wispr/payment/internaltools/SimulatedPlanPreset;", "getStoreEntitlementActive", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BillingPlanOverrideUiState {
    public static final int $stable = 0;
    private final boolean enabled;
    private final SimulatedPlanPreset selected;
    private final boolean storeEntitlementActive;

    public BillingPlanOverrideUiState(boolean z, SimulatedPlanPreset simulatedPlanPreset, boolean z2) {
        this.enabled = z;
        this.selected = simulatedPlanPreset;
        this.storeEntitlementActive = z2;
    }

    public static /* synthetic */ BillingPlanOverrideUiState copy$default(BillingPlanOverrideUiState billingPlanOverrideUiState, boolean z, SimulatedPlanPreset simulatedPlanPreset, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = billingPlanOverrideUiState.enabled;
        }
        if ((i & 2) != 0) {
            simulatedPlanPreset = billingPlanOverrideUiState.selected;
        }
        if ((i & 4) != 0) {
            z2 = billingPlanOverrideUiState.storeEntitlementActive;
        }
        return billingPlanOverrideUiState.copy(z, simulatedPlanPreset, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component2, reason: from getter */
    public final SimulatedPlanPreset getSelected() {
        return this.selected;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getStoreEntitlementActive() {
        return this.storeEntitlementActive;
    }

    public final BillingPlanOverrideUiState copy(boolean enabled, SimulatedPlanPreset selected, boolean storeEntitlementActive) {
        return new BillingPlanOverrideUiState(enabled, selected, storeEntitlementActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillingPlanOverrideUiState)) {
            return false;
        }
        BillingPlanOverrideUiState billingPlanOverrideUiState = (BillingPlanOverrideUiState) other;
        return this.enabled == billingPlanOverrideUiState.enabled && this.selected == billingPlanOverrideUiState.selected && this.storeEntitlementActive == billingPlanOverrideUiState.storeEntitlementActive;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final SimulatedPlanPreset getSelected() {
        return this.selected;
    }

    public final boolean getStoreEntitlementActive() {
        return this.storeEntitlementActive;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.enabled) * 31;
        SimulatedPlanPreset simulatedPlanPreset = this.selected;
        return Boolean.hashCode(this.storeEntitlementActive) + ((hashCode + (simulatedPlanPreset == null ? 0 : simulatedPlanPreset.hashCode())) * 31);
    }

    public String toString() {
        boolean z = this.enabled;
        SimulatedPlanPreset simulatedPlanPreset = this.selected;
        boolean z2 = this.storeEntitlementActive;
        StringBuilder sb = new StringBuilder("BillingPlanOverrideUiState(enabled=");
        sb.append(z);
        sb.append(", selected=");
        sb.append(simulatedPlanPreset);
        sb.append(", storeEntitlementActive=");
        return AbstractC2387g.m11489k(sb, z2, ")");
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2156x9929ecf1.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.internaltools.SimulatedPlanPreset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* renamed from: com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalScreenKt$BillingPlanOverrideInternalScreen$1$1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2156x9929ecf1 extends FunctionReferenceImpl implements Function1<SimulatedPlanPreset, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((BillingPlanOverrideInternalViewModel) this.receiver).select((SimulatedPlanPreset) obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2157x3973dd06.java =====
package com.wispr.p010ui.payment.internaltools;

/* renamed from: com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2157x3973dd06 {
    static BillingPlanOverrideInternalViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2158x1647bce6.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.p010ui.payment.internaltools.BillingPlanOverrideInternalViewModel_HiltModules;
import p000.g20;
import p000.xw4;

/* renamed from: com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes3.dex */
public final class C2158x1647bce6 implements xw4 {
    public static C2158x1647bce6 create() {
        return g20.f18666a;
    }

    public static boolean provide() {
        return BillingPlanOverrideInternalViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2159x987d13b2.java =====
package com.wispr.p010ui.payment.internaltools;

/* renamed from: com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2159x987d13b2 {
    static BillingPlanOverrideInternalViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.internaltools.BillingPlanOverrideInternalViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2160x1f58c9dd.java =====
package com.wispr.p010ui.payment.internaltools;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* renamed from: com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalScreenKt$WeeklyLimitOverrideInternalScreen$1$1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2160x1f58c9dd extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((WeeklyLimitOverrideInternalViewModel) this.receiver).select((Integer) obj);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2161x1f58cd9e.java =====
package com.wispr.p010ui.payment.internaltools;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* renamed from: com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalScreenKt$WeeklyLimitOverrideInternalScreen$2$1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2161x1f58cd9e extends FunctionReferenceImpl implements Function1<CharSequence, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        charSequence.getClass();
        ((WeeklyLimitOverrideInternalViewModel) this.receiver).setCustom(charSequence);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2162x3fc4befc.java =====
package com.wispr.p010ui.payment.internaltools;

/* renamed from: com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel_HiltModules_BindsModule_Binds_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2162x3fc4befc {
    static WeeklyLimitOverrideInternalViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2163xa61409dc.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.p010ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel_HiltModules;
import p000.ps6;
import p000.xw4;

/* renamed from: com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes3.dex */
public final class C2163xa61409dc implements xw4 {
    public static C2163xa61409dc create() {
        return ps6.f34915a;
    }

    public static boolean provide() {
        return WeeklyLimitOverrideInternalViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/C2164x9ecdf5a8.java =====
package com.wispr.p010ui.payment.internaltools;

/* renamed from: com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel_HiltModules_KeyModule_Provide_LazyMapKey */
/* loaded from: classes3.dex */
public final class C2164x9ecdf5a8 {
    static WeeklyLimitOverrideInternalViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/ComposableSingletons$BillingPlanOverrideInternalScreenKt.java =====
package com.wispr.p010ui.payment.internaltools;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$BillingPlanOverrideInternalScreenKt {
    public static final ComposableSingletons$BillingPlanOverrideInternalScreenKt INSTANCE = new ComposableSingletons$BillingPlanOverrideInternalScreenKt();
    private static Function2<yo0, Integer, Unit> lambda$306284944 = new C0303a(false, 306284944, new C3601qo(26));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_306284944$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(BillingPlanOverrideInternalSettingsItemKt.SIMULATE_PLAN_TITLE, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$306284944$ui() {
        return lambda$306284944;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/ComposableSingletons$WeeklyLimitOverrideInternalScreenKt.java =====
package com.wispr.p010ui.payment.internaltools;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.h76;
import p000.io0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$WeeklyLimitOverrideInternalScreenKt {
    public static final ComposableSingletons$WeeklyLimitOverrideInternalScreenKt INSTANCE = new ComposableSingletons$WeeklyLimitOverrideInternalScreenKt();

    /* renamed from: lambda$-1622932165, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45037lambda$1622932165 = new C0303a(false, -1622932165, new io0(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1622932165$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(WeeklyLimitOverrideInternalSettingsItemKt.SIMULATE_WEEKLY_LIMIT_TITLE, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1622932165$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22871getLambda$1622932165$ui() {
        return f45037lambda$1622932165;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitInput.java =====
package com.wispr.p010ui.payment.internaltools;

import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.StringsKt;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/WeeklyLimitInput;", "", "<init>", "()V", "MAX_DIGITS", "", "parse", "raw", "", "(Ljava/lang/CharSequence;)Ljava/lang/Integer;", "formatWords", "", "count", DeviceDimensionProvider.KEY_LOCALE, "Ljava/util/Locale;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WeeklyLimitInput {
    public static final int $stable = 0;
    public static final WeeklyLimitInput INSTANCE = new WeeklyLimitInput();
    public static final int MAX_DIGITS = 6;

    private WeeklyLimitInput() {
    }

    public static /* synthetic */ String formatWords$default(WeeklyLimitInput weeklyLimitInput, int i, Locale locale, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            locale = Locale.getDefault();
            locale.getClass();
        }
        return weeklyLimitInput.formatWords(i, locale);
    }

    public final String formatWords(int count, Locale locale) {
        locale.getClass();
        return String.format(locale, "%,d words", Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1));
    }

    public final Integer parse(CharSequence raw) {
        raw.getClass();
        CharSequence m15189h0 = StringsKt.m15189h0(raw);
        if (m15189h0.length() != 0 && m15189h0.length() <= 6) {
            int i = 0;
            while (true) {
                if (i >= m15189h0.length()) {
                    Integer valueOf = Integer.valueOf(Integer.parseInt(m15189h0.toString()));
                    if (valueOf.intValue() <= 999999) {
                        return valueOf;
                    }
                } else {
                    if (!Character.isDigit(m15189h0.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalScreenKt.java =====
package com.wispr.p010ui.payment.internaltools;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.AccentButtonKt;
import com.wispr.design.components.NumericInputFieldKt;
import com.wispr.design.components.SettingsSelectableRowKt;
import com.wispr.design.components.WarningCalloutKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.payment.internaltools.SimulatedWeeklyLimitPreset;
import com.wispr.payment.wordlimit.WeeklyWordLimitExperiment;
import com.wispr.payment.wordlimit.WeeklyWordLimits;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitState;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C0015ae;
import p000.C2231d5;
import p000.C3198ji;
import p000.C3423m6;
import p000.C3460n5;
import p000.C3504oa;
import p000.C3583q6;
import p000.C3685so;
import p000.C3707t6;
import p000.av3;
import p000.cd4;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.hc6;
import p000.i13;
import p000.ib2;
import p000.ic6;
import p000.ls2;
import p000.m95;
import p000.mp6;
import p000.ms6;
import p000.n95;
import p000.nc1;
import p000.nf4;
import p000.ns6;
import p000.nx3;
import p000.ol0;
import p000.q66;
import p000.q93;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qm6;
import p000.ra0;
import p000.sx2;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.u26;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.us1;
import p000.v63;
import p000.vb4;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z94;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aO\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0013\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0019*\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010$\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0004\b$\u0010%\u001a=\u0010'\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020 2\u0006\u0010#\u001a\u00020!2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0004\b'\u0010(\u001aQ\u0010+\u001a\u00020\u00072\b\b\u0002\u0010#\u001a\u00020!2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010)\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010*\u001a\u00020!H\u0002¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u0003H\u0003¢\u0006\u0004\b-\u0010.\u001a\u000f\u0010/\u001a\u00020\u0003H\u0003¢\u0006\u0004\b/\u0010.\u001a\u000f\u00100\u001a\u00020\u0003H\u0003¢\u0006\u0004\b0\u0010.\u001a\u000f\u00101\u001a\u00020\u0003H\u0003¢\u0006\u0004\b1\u0010.\u001a\u000f\u00102\u001a\u00020\u0003H\u0003¢\u0006\u0004\b2\u0010.\u001a\u000f\u00103\u001a\u00020\u0003H\u0003¢\u0006\u0004\b3\u0010.\u001a\u000f\u00104\u001a\u00020\u0003H\u0003¢\u0006\u0004\b4\u0010.\"\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00108\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010:\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u00109\"\u0014\u0010;\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u00109\"\u0014\u0010<\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u00109\"\u0014\u0010=\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u00109\"\u0014\u0010>\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u00109\"\u0014\u0010?\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u00109\"\u0014\u0010@\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u00109\"\u0014\u0010A\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u00109\"\u0014\u0010B\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u00109\"\u0014\u0010C\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\bC\u00109¨\u0006G²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010E\u001a\u00020D8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u00020!8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "WeeklyLimitOverrideInternalScreen", "(Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "state", "Lkotlin/Function1;", "", "onSelect", "", "onSetCustom", "WeeklyLimitOverrideInternalComposable", "(Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "liveWordsUsed", "Lcom/wispr/payment/wordlimit/WordLimitState;", "liveState", "EngineStatus", "(Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WordLimitState;Lyo0;I)V", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "limits", "LimitsStatus", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;Lyo0;I)V", "", "describe", "(Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;)Ljava/lang/String;", "label", "(Lcom/wispr/payment/wordlimit/WordLimitState;)Ljava/lang/String;", "Lcom/wispr/payment/internaltools/SimulatedWeeklyLimitPreset;", "preset", "Lcom/wispr/payment/wordlimit/WeeklyWordLimits;", "", "selected", "enabled", "PresetRow", "(Lcom/wispr/payment/internaltools/SimulatedWeeklyLimitPreset;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;ZZLkotlin/jvm/functions/Function1;Lyo0;I)V", "selection", "CustomCountCard", "(Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WeeklyWordLimits;ZLkotlin/jvm/functions/Function1;Lyo0;I)V", "effectivePlanIsBasic", "storeEntitlementActive", "previewState", "(ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WordLimitState;Ljava/lang/Boolean;Z)Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "WeeklyLimitOverrideRealCountPreview", "(Lyo0;I)V", "WeeklyLimitOverridePresetSelectedPreview", "WeeklyLimitOverrideCustomValuePreview", "WeeklyLimitOverrideNotBasicPreview", "WeeklyLimitOverrideEntitlementPreview", "WeeklyLimitOverrideDisabledPreview", "WeeklyLimitOverrideLargeFontPreview", "Le95;", "CardShape", "Le95;", "REAL_COUNT_TITLE", "Ljava/lang/String;", "CUSTOM_TITLE", "CUSTOM_SUBTITLE", "CUSTOM_PLACEHOLDER", "SET_LABEL", "NO_COUNT_YET", "CALLOUT_ENABLED", "CALLOUT_NOT_BASIC", "CALLOUT_ENTITLEMENT", "CALLOUT_DISABLED", "RESET_NOTE", "", "lastClickTime", "parseable", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalScreenKt {
    private static final String CALLOUT_DISABLED = "Simulation is off: android_weekly_limit_simulation is disabled for this account. Showing your real count.";
    private static final String CALLOUT_ENABLED = "Internal testing only. This device treats the selected number as your mobile words this week. Your real usage is unchanged.";
    private static final String CALLOUT_ENTITLEMENT = "A Play entitlement is active on this device: word limits keep treating you as Pro.";
    private static final String CALLOUT_NOT_BASIC = "Your effective plan is not Basic, so word limits will not render. Use Simulate billing plan → Basic to see them.";
    private static final String CUSTOM_PLACEHOLDER = "e.g. 950";
    private static final String CUSTOM_SUBTITLE = "Any number of words; the presets above are the policy thresholds.";
    private static final String CUSTOM_TITLE = "Custom count";
    private static final String NO_COUNT_YET = "no count yet";
    private static final String REAL_COUNT_TITLE = "Use my real count";
    private static final String SET_LABEL = "Set";
    private static final e95 CardShape = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
    private static final String RESET_NOTE = "Cards, the drawer and the bubble's press gate follow the simulated count at once, before any sync; at the hard cap every press is blocked until you clear the simulation. Selecting a lower count re-arms the once-per-week press notices (warning, soft limit) and the dismissed cards, like the weekly reset. The count stands in for the server's mobile words this week, the pool shared with iOS.";

    private static final void CustomCountCard(Integer num, WeeklyWordLimits weeklyWordLimits, boolean z, Function1<? super CharSequence, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        int i3;
        gp0 gp0Var;
        Object obj;
        boolean z2 = z;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1429506482);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(weeklyWordLimits) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11834g(z2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? 2048 : 1024;
        }
        int i4 = 1;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            q66 m20011E = vb4.m20011E(null, gp0Var2, 0, 3);
            Object m11815Q = gp0Var2.m11815Q();
            Object obj2 = xo0.f42596a;
            if (m11815Q == obj2) {
                nc1 nc1Var = new nc1(9);
                nc1Var.f32206e = m20011E;
                VarHandle.storeStoreFence();
                m11815Q = AbstractC0302h.m983e(nc1Var);
                gp0Var2.m11851o0(m11815Q);
            }
            zt5 zt5Var = (zt5) m11815Q;
            boolean z3 = (i2 & 7168) == 2048;
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj3 = m11815Q2;
            if (z3 || m11815Q2 == obj2) {
                us1 us1Var = new us1(i4);
                us1Var.f39775e = function1;
                us1Var.f39776i = m20011E;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(us1Var);
                obj3 = us1Var;
            }
            Function0 function0 = (Function0) obj3;
            boolean m11832f = ((i2 & 14) == 4) | gp0Var2.m11832f(weeklyWordLimits);
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11832f || m11815Q3 == obj2) {
                if (num != null) {
                    Integer num2 = SimulatedWeeklyLimitPreset.INSTANCE.forCount(Integer.valueOf(num.intValue()), weeklyWordLimits) == null ? num : null;
                    if (num2 != null) {
                        obj = db0.m9159i("Simulating: ", WeeklyLimitInput.formatWords$default(WeeklyLimitInput.INSTANCE, num2.intValue(), null, 2, null));
                        m11815Q3 = obj;
                        gp0Var2.m11851o0(m11815Q3);
                    }
                }
                obj = CUSTOM_SUBTITLE;
                m11815Q3 = obj;
                gp0Var2.m11851o0(m11815Q3);
            }
            String str = (String) m11815Q3;
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            long j = wk0.f41513f;
            e95 e95Var = CardShape;
            av3 m17278w = nx3.m17278w(nx3.m17272q(m626e, j, e95Var), e95Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(m17278w, dpSize.m22712getMediumD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18207Q);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var2, m17638a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var2, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var2, valueOf, function23);
            Function1 function12 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function12);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            h76.m12055d(CUSTOM_TITLE, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemTitleStyle(), gp0Var2, 6, 0, 131070);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemSubtitleStyle(), gp0Var2, 0, 0, 131070);
            AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var2);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var2, 48);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, xu3Var);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m16404a, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function12);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            z2 = z;
            i3 = 2;
            NumericInputFieldKt.NumericInputField(m20011E, new v63(1.0f, true), z2, CUSTOM_PLACEHOLDER, 6, gp0Var2, (i2 & 896) | 27648, 0);
            nf4.m16947b(gp0Var2, AbstractC0119b.m640s(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            AccentButtonKt.AccentButton(SET_LABEL, function0, null, null, z2 && CustomCountCard$lambda$1(zt5Var), null, gp0Var2, 6, 44);
            gp0Var = gp0Var2;
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            i3 = 2;
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2231d5 c2231d5 = new C2231d5(i3);
            c2231d5.f15638i = num;
            c2231d5.f15639v = weeklyWordLimits;
            c2231d5.f15637e = z2;
            c2231d5.f15635A = function1;
            c2231d5.f15640w = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2231d5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CustomCountCard$lambda$0$0(q66 q66Var) {
        return WeeklyLimitInput.INSTANCE.parse(q66Var.m18146c().f29821i) != null;
    }

    private static final boolean CustomCountCard$lambda$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomCountCard$lambda$2$0(Function1 function1, q66 q66Var) {
        function1.invoke(q66Var.m18146c().f29821i);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomCountCard$lambda$5(Integer num, WeeklyWordLimits weeklyWordLimits, boolean z, Function1 function1, int i, yo0 yo0Var, int i2) {
        CustomCountCard(num, weeklyWordLimits, z, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void EngineStatus(Integer num, WordLimitState wordLimitState, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        String str;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-929398076);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11832f(wordLimitState) ? 32 : 16;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 19) != 18)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object m11815Q = gp0Var2.m11815Q();
            if (z || m11815Q == xo0.f42596a) {
                if (num == null || (str = WeeklyLimitInput.formatWords$default(WeeklyLimitInput.INSTANCE, num.intValue(), null, 2, null)) == null) {
                    str = NO_COUNT_YET;
                }
                m11815Q = "Engine reports: " + str + " · " + label(wordLimitState);
                gp0Var2.m11851o0(m11815Q);
            }
            gp0Var = gp0Var2;
            h76.m12055d((String) m11815Q, qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemSubtitleStyle(), gp0Var, 0, 0, 131068);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(23);
            c3198ji.f25784i = num;
            c3198ji.f25785v = wordLimitState;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EngineStatus$lambda$1(Integer num, WordLimitState wordLimitState, int i, yo0 yo0Var, int i2) {
        EngineStatus(num, wordLimitState, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LimitsStatus(WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(972873976);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11836h(weeklyWordLimitsSnapshot) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 3) != 2)) {
            boolean m11832f = gp0Var2.m11832f(weeklyWordLimitsSnapshot);
            Object m11815Q = gp0Var2.m11815Q();
            if (m11832f || m11815Q == xo0.f42596a) {
                m11815Q = describe(weeklyWordLimitsSnapshot);
                gp0Var2.m11851o0(m11815Q);
            }
            gp0Var = gp0Var2;
            h76.m12055d((String) m11815Q, qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemSubtitleStyle(), gp0Var, 0, 0, 131068);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(11);
            c3707t6.f38298i = weeklyWordLimitsSnapshot;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LimitsStatus$lambda$1(WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot, int i, yo0 yo0Var, int i2) {
        LimitsStatus(weeklyWordLimitsSnapshot, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PresetRow(SimulatedWeeklyLimitPreset simulatedWeeklyLimitPreset, WeeklyWordLimits weeklyWordLimits, boolean z, boolean z2, Function1<? super Integer, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1094724287);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(simulatedWeeklyLimitPreset.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(weeklyWordLimits) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11834g(z) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11834g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 16384 : 8192;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 14;
            boolean m11832f = (i3 == 4) | gp0Var.m11832f(weeklyWordLimits);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                m11815Q = simulatedWeeklyLimitPreset.detail(weeklyWordLimits);
                gp0Var.m11851o0(m11815Q);
            }
            String str = (String) m11815Q;
            int i4 = i2;
            String label = simulatedWeeklyLimitPreset.getLabel();
            boolean m11836h = ((i4 & 57344) == 16384) | (i3 == 4) | gp0Var.m11836h(weeklyWordLimits);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (m11836h || m11815Q2 == tf6Var) {
                z94 z94Var = new z94(7);
                z94Var.f44217e = function1;
                z94Var.f44218i = simulatedWeeklyLimitPreset;
                z94Var.f44219v = weeklyWordLimits;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(z94Var);
                obj = z94Var;
            }
            SettingsSelectableRowKt.SettingsSelectableRow(label, z, (Function0) obj, null, str, z2, gp0Var, ((i4 >> 3) & 112) | (458752 & (i4 << 6)), 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ms6 ms6Var = new ms6();
            ms6Var.f31534d = simulatedWeeklyLimitPreset;
            ms6Var.f31535e = weeklyWordLimits;
            ms6Var.f31536i = z;
            ms6Var.f31537v = z2;
            ms6Var.f31538w = function1;
            ms6Var.f31533A = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ms6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetRow$lambda$1$0(Function1 function1, SimulatedWeeklyLimitPreset simulatedWeeklyLimitPreset, WeeklyWordLimits weeklyWordLimits) {
        function1.invoke(Integer.valueOf(simulatedWeeklyLimitPreset.wordsUsed(weeklyWordLimits)));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetRow$lambda$2(SimulatedWeeklyLimitPreset simulatedWeeklyLimitPreset, WeeklyWordLimits weeklyWordLimits, boolean z, boolean z2, Function1 function1, int i, yo0 yo0Var, int i2) {
        PresetRow(simulatedWeeklyLimitPreset, weeklyWordLimits, z, z2, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverrideCustomValuePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(311051113);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, 1234, null, new WordLimitState.Exhausted(1234, 0L), null, false, 53, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(3);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(4);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(23);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(25);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideCustomValuePreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideCustomValuePreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideCustomValuePreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideCustomValuePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverrideDisabledPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1854006251);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, 1500, 40, null, null, false, 56, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(11);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(12);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(27);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(29);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideDisabledPreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideDisabledPreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideDisabledPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideDisabledPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverrideEntitlementPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1317304490);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, Integer.valueOf(WorkOsSessionDelegate.f12623z), null, null, null, true, 29, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(13);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(14);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(28);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ns6 ns6Var = new ns6(i2);
            ns6Var.f32659e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ns6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideEntitlementPreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideEntitlementPreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideEntitlementPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideEntitlementPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void WeeklyLimitOverrideInternalComposable(WeeklyLimitOverrideUiState weeklyLimitOverrideUiState, Function1<? super Integer, Unit> function1, Function1<? super CharSequence, Unit> function12, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        weeklyLimitOverrideUiState.getClass();
        function1.getClass();
        function12.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-11698300);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(weeklyLimitOverrideUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11836h(function12) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 2048 : 1024;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new ug4(0L);
                gp0Var2.m11851o0(m11815Q);
            }
            gy3 gy3Var = (gy3) m11815Q;
            boolean z = (i2 & 112) == 32;
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj = m11815Q2;
            if (z || m11815Q2 == tf6Var) {
                C0015ae c0015ae = new C0015ae(14);
                c0015ae.f388e = function1;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c0015ae);
                obj = c0015ae;
            }
            C3423m6 c3423m6 = new C3423m6(15);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(2041323072, c3423m6, gp0Var2);
            long surfaceLight = ColorKt.getSurfaceLight();
            q93 q93Var = new q93(5);
            q93Var.f35326e = weeklyLimitOverrideUiState;
            q93Var.f35327i = function12;
            q93Var.f35328v = (Function0) obj;
            q93Var.f35329w = function1;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            ec4.m9965a(null, m12497E, null, null, null, 0, surfaceLight, 0L, null, i13.m12497E(-1278003435, q93Var, gp0Var2), gp0Var, 805306416, 445);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(11);
            c3504oa.f33177w = weeklyLimitOverrideUiState;
            c3504oa.f33172A = function1;
            c3504oa.f33174e = function12;
            c3504oa.f33176v = function0;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    private static final long WeeklyLimitOverrideInternalComposable$lambda$1(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void WeeklyLimitOverrideInternalComposable$lambda$2(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalComposable$lambda$3$0(Function1 function1) {
        function1.invoke(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalComposable$lambda$4(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22871getLambda$1622932165$ui = ComposableSingletons$WeeklyLimitOverrideInternalScreenKt.INSTANCE.m22871getLambda$1622932165$ui();
            C3423m6 c3423m6 = new C3423m6(14);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1538211065, c3423m6, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m834a(m22871getLambda$1622932165$ui, null, m12497E, null, 0.0f, null, ua6.m19769c(ColorKt.getSurfaceLight(), 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 390, 186);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit WeeklyLimitOverrideInternalComposable$lambda$4$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long WeeklyLimitOverrideInternalComposable$lambda$1 = WeeklyLimitOverrideInternalComposable$lambda$1(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(10);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(WeeklyLimitOverrideInternalComposable$lambda$1, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalComposable$lambda$4$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        WeeklyLimitOverrideInternalComposable$lambda$2(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalComposable$lambda$5(WeeklyLimitOverrideUiState weeklyLimitOverrideUiState, Function1 function1, Function0 function0, Function1 function12, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        cd4Var.getClass();
        int i3 = (i & 6) == 0 ? i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2) : i;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            av3 m18206P = qa7.m18206P(AbstractC0119b.f2069c, cd4Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m19692R = u26.m19692R(qa7.m18209S(m18206P, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), u26.m19690P(gp0Var), true, true);
            t10 t10Var = g26.f18686T;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m19692R);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m17638a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function13 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function13);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            float m22715getSmallD9Ej5fM = dpSize.m22715getSmallD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, m22715getSmallD9Ej5fM));
            WarningCalloutKt.m22757WarningCallouteaDK9VM(weeklyLimitOverrideUiState.getEnabled() ? CALLOUT_ENABLED : CALLOUT_DISABLED, null, 0L, 0L, gp0Var, 0, 14);
            if (weeklyLimitOverrideUiState.getEnabled() && Intrinsics.m14858c(weeklyLimitOverrideUiState.getEffectivePlanIsBasic(), Boolean.FALSE)) {
                gp0Var.m11831e0(-2055818098);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                WarningCalloutKt.m22757WarningCallouteaDK9VM(CALLOUT_NOT_BASIC, null, 0L, 0L, gp0Var, 6, 14);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-2055686441);
                gp0Var.m11854q(false);
            }
            if (weeklyLimitOverrideUiState.getEnabled() && weeklyLimitOverrideUiState.getStoreEntitlementActive()) {
                gp0Var.m11831e0(-2055618644);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                WarningCalloutKt.m22757WarningCallouteaDK9VM(CALLOUT_ENTITLEMENT, null, 0L, 0L, gp0Var, 6, 14);
                i2 = 0;
                gp0Var.m11854q(false);
            } else {
                i2 = 0;
                gp0Var.m11831e0(-2055485065);
                gp0Var.m11854q(false);
            }
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            EngineStatus(weeklyLimitOverrideUiState.getLiveWordsUsed(), weeklyLimitOverrideUiState.getLiveState(), gp0Var, i2);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            LimitsStatus(weeklyLimitOverrideUiState.getLimits(), gp0Var, i2);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            long j = wk0.f41513f;
            e95 e95Var = CardShape;
            av3 m16965t = nf4.m16965t(nx3.m17278w(nx3.m17272q(m626e, j, e95Var), e95Var));
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var, i2);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m16965t);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a2, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function13);
            ha4.m12129z(gp0Var, m1010d2, function24);
            SettingsSelectableRowKt.SettingsSelectableRow(REAL_COUNT_TITLE, weeklyLimitOverrideUiState.getSelection() == null, function0, null, null, false, gp0Var, 6, 56);
            gp0Var.m11831e0(917214380);
            for (SimulatedWeeklyLimitPreset simulatedWeeklyLimitPreset : SimulatedWeeklyLimitPreset.INSTANCE.visible(weeklyLimitOverrideUiState.getLimits().getLimits())) {
                gp0 gp0Var2 = gp0Var;
                zx6.m21720a(null, DpSize.INSTANCE.m22708getHairlineD9Ej5fM(), ColorKt.getNeutral300(), gp0Var2, 0, 1);
                WeeklyWordLimits limits = weeklyLimitOverrideUiState.getLimits().getLimits();
                Integer selection = weeklyLimitOverrideUiState.getSelection();
                PresetRow(simulatedWeeklyLimitPreset, limits, selection != null && selection.intValue() == simulatedWeeklyLimitPreset.wordsUsed(weeklyLimitOverrideUiState.getLimits().getLimits()), weeklyLimitOverrideUiState.getEnabled(), function12, gp0Var2, 0);
                gp0Var = gp0Var2;
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
            DpSize dpSize2 = DpSize.INSTANCE;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize2.m22712getMediumD9Ej5fM()));
            CustomCountCard(weeklyLimitOverrideUiState.getSelection(), weeklyLimitOverrideUiState.getLimits().getLimits(), weeklyLimitOverrideUiState.getEnabled(), function1, gp0Var, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize2.m22712getMediumD9Ej5fM()));
            gp0 gp0Var3 = gp0Var;
            h76.m12055d(RESET_NOTE, qa7.m18209S(xu3Var, dpSize2.m22707getExtraSmallD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemSubtitleStyle(), gp0Var3, 6, 0, 131068);
            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize2.m22710getLargeD9Ej5fM()));
            gp0Var3.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalComposable$lambda$6(WeeklyLimitOverrideUiState weeklyLimitOverrideUiState, Function1 function1, Function1 function12, Function0 function0, int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideInternalComposable(weeklyLimitOverrideUiState, function1, function12, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if ((r27 & 1) != 0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void WeeklyLimitOverrideInternalScreen(WeeklyLimitOverrideInternalViewModel weeklyLimitOverrideInternalViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        WeeklyLimitOverrideInternalViewModel weeklyLimitOverrideInternalViewModel2;
        int i4;
        WeeklyLimitOverrideInternalViewModel weeklyLimitOverrideInternalViewModel3 = weeklyLimitOverrideInternalViewModel;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-742109291);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var.m11832f(weeklyLimitOverrideInternalViewModel3) : gp0Var.m11836h(weeklyLimitOverrideInternalViewModel3)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                if ((i2 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        weeklyLimitOverrideInternalViewModel3 = (WeeklyLimitOverrideInternalViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(WeeklyLimitOverrideInternalViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        i3 &= -15;
                    }
                }
                gp0Var.m11856r();
                WeeklyLimitOverrideUiState WeeklyLimitOverrideInternalScreen$lambda$0 = WeeklyLimitOverrideInternalScreen$lambda$0(AbstractC0498a.m1665b(weeklyLimitOverrideInternalViewModel3.getUiState(), gp0Var, 0));
                int i5 = (i3 & 14) ^ 6;
                boolean z = (i5 > 4 && gp0Var.m11836h(weeklyLimitOverrideInternalViewModel3)) || (i3 & 6) == 4;
                Object m11815Q = gp0Var.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                if (z || m11815Q == tf6Var) {
                    m11815Q = new C2160x1f58c9dd(1, weeklyLimitOverrideInternalViewModel3, WeeklyLimitOverrideInternalViewModel.class, "select", "select(Ljava/lang/Integer;)V", 0);
                    gp0Var.m11851o0(m11815Q);
                }
                Function1 function1 = (Function1) ((vz2) m11815Q);
                boolean z2 = (i5 > 4 && gp0Var.m11836h(weeklyLimitOverrideInternalViewModel3)) || (i3 & 6) == 4;
                Object m11815Q2 = gp0Var.m11815Q();
                if (z2 || m11815Q2 == tf6Var) {
                    weeklyLimitOverrideInternalViewModel2 = weeklyLimitOverrideInternalViewModel3;
                    C2161x1f58cd9e c2161x1f58cd9e = new C2161x1f58cd9e(1, weeklyLimitOverrideInternalViewModel2, WeeklyLimitOverrideInternalViewModel.class, "setCustom", "setCustom(Ljava/lang/CharSequence;)V", 0);
                    gp0Var.m11851o0(c2161x1f58cd9e);
                    m11815Q2 = c2161x1f58cd9e;
                } else {
                    weeklyLimitOverrideInternalViewModel2 = weeklyLimitOverrideInternalViewModel3;
                }
                WeeklyLimitOverrideInternalComposable(WeeklyLimitOverrideInternalScreen$lambda$0, function1, (Function1) ((vz2) m11815Q2), function0, gp0Var, (i3 << 6) & 7168);
                weeklyLimitOverrideInternalViewModel3 = weeklyLimitOverrideInternalViewModel2;
            } else {
                gp0Var.m11820Y();
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(12);
            c3460n5.f31914w = weeklyLimitOverrideInternalViewModel3;
            c3460n5.f31911e = function0;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    private static final WeeklyLimitOverrideUiState WeeklyLimitOverrideInternalScreen$lambda$0(zt5 zt5Var) {
        return (WeeklyLimitOverrideUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalScreen$lambda$3(WeeklyLimitOverrideInternalViewModel weeklyLimitOverrideInternalViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        WeeklyLimitOverrideInternalScreen(weeklyLimitOverrideInternalViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverrideLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-117683821);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, 800, null, new WordLimitState.Warning(800, 200), null, false, 53, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(9);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(10);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(26);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(28);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideLargeFontPreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideLargeFontPreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideLargeFontPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverrideNotBasicPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1543720564);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, 800, null, null, Boolean.FALSE, false, 45, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(15);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(16);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(29);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(24);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideNotBasicPreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideNotBasicPreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideNotBasicPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideNotBasicPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverridePresetSelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-341823053);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, Integer.valueOf(WorkOsSessionDelegate.f12623z), null, new WordLimitState.Exhausted(WorkOsSessionDelegate.f12623z, 0L), null, false, 53, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(7);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(8);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(25);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(27);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverridePresetSelectedPreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverridePresetSelectedPreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverridePresetSelectedPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverridePresetSelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WeeklyLimitOverrideRealCountPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1342060346);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WeeklyLimitOverrideUiState previewState$default = previewState$default(false, null, 312, null, null, false, 59, null);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qm6(5);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qm6(6);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new hc6(24);
                gp0Var.m11851o0(m11815Q3);
            }
            WeeklyLimitOverrideInternalComposable(previewState$default, function1, function12, (Function0) m11815Q3, gp0Var, 3504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(26);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideRealCountPreview$lambda$0$0(Integer num) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideRealCountPreview$lambda$1$0(CharSequence charSequence) {
        charSequence.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideRealCountPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        WeeklyLimitOverrideRealCountPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final String describe(WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot) {
        String str;
        String str2;
        WeeklyLimitInput weeklyLimitInput = WeeklyLimitInput.INSTANCE;
        String str3 = null;
        String str4 = WeeklyLimitInput.formatWords$default(weeklyLimitInput, weeklyWordLimitsSnapshot.getLimits().getSoft(), null, 2, null) + " soft / " + WeeklyLimitInput.formatWords$default(weeklyLimitInput, weeklyWordLimitsSnapshot.getLimits().getHard(), null, 2, null) + " hard";
        if (weeklyWordLimitsSnapshot.getObserved()) {
            str = weeklyWordLimitsSnapshot.getSource();
            if (str == null) {
                str = "served";
            }
        } else {
            str = "compiled, none served yet";
        }
        WeeklyWordLimitExperiment experiment = weeklyWordLimitsSnapshot.getExperiment();
        String m19184p = experiment != null ? sx2.m19184p(" · ", experiment.getFlagKey(), " = ", experiment.getVariant()) : null;
        if (m19184p == null) {
            m19184p = "";
        }
        WeeklyWordLimits pending = weeklyWordLimitsSnapshot.getPending();
        if (pending != null) {
            Long pendingEffectiveFromMillis = weeklyWordLimitsSnapshot.getPendingEffectiveFromMillis();
            if (pendingEffectiveFromMillis != null) {
                str2 = " from " + Instant.ofEpochMilli(pendingEffectiveFromMillis.longValue());
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            str3 = db0.m9161k(" · pending ", WeeklyLimitInput.formatWords$default(weeklyLimitInput, pending.getSoft(), null, 2, null), " / ", WeeklyLimitInput.formatWords$default(weeklyLimitInput, pending.getHard(), null, 2, null), str2);
        }
        return db0.m9165o(AbstractC2387g.m11491m("Limits: ", str4, " (", str, ")"), m19184p, str3 != null ? str3 : "");
    }

    private static final String label(WordLimitState wordLimitState) {
        if (Intrinsics.m14858c(wordLimitState, WordLimitState.Unknown.INSTANCE)) {
            return "plan unresolved";
        }
        if (Intrinsics.m14858c(wordLimitState, WordLimitState.None.INSTANCE)) {
            return "no limit";
        }
        if (wordLimitState instanceof WordLimitState.Warning) {
            return "warning";
        }
        if (wordLimitState instanceof WordLimitState.Exhausted) {
            return "soft limit";
        }
        if (wordLimitState instanceof WordLimitState.HardCapped) {
            return "hard cap";
        }
        ra0.m18540d();
        return null;
    }

    private static final WeeklyLimitOverrideUiState previewState(boolean z, Integer num, Integer num2, WordLimitState wordLimitState, Boolean bool, boolean z2) {
        return new WeeklyLimitOverrideUiState(z, num, num2, wordLimitState, WeeklyWordLimitsSnapshot.INSTANCE.getUNOBSERVED(), bool, z2);
    }

    public static /* synthetic */ WeeklyLimitOverrideUiState previewState$default(boolean z, Integer num, Integer num2, WordLimitState wordLimitState, Boolean bool, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = num;
        }
        if ((i & 8) != 0) {
            wordLimitState = WordLimitState.None.INSTANCE;
        }
        if ((i & 16) != 0) {
            bool = Boolean.TRUE;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        Boolean bool2 = bool;
        WordLimitState wordLimitState2 = wordLimitState;
        Integer num3 = num2;
        return previewState(z, num, num3, wordLimitState2, bool2, z3);
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalSettingsItemKt.java =====
package com.wispr.p010ui.payment.internaltools;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0425q;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.DpSize;
import com.wispr.p010ui.settings.SettingsItemKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C3895y4;
import p000.av3;
import p000.db0;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.ol0;
import p000.qc4;
import p000.ql0;
import p000.ra0;
import p000.t05;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "WeeklyLimitOverrideInternalSettingsItem", "(Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "", "SIMULATE_WEEKLY_LIMIT_TITLE", "Ljava/lang/String;", "REAL_COUNT_DESCRIPTION", "Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "state", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalSettingsItemKt {
    private static final String REAL_COUNT_DESCRIPTION = "Using your real count";
    public static final String SIMULATE_WEEKLY_LIMIT_TITLE = "Simulate weekly limit";

    public static final void WeeklyLimitOverrideInternalSettingsItem(Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function02;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1621139905);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        int i5 = 18;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            if (i4 != 0) {
                av3Var = xu3Var;
            }
            if (((Boolean) gp0Var.m11840j(AbstractC0425q.f4909a)).booleanValue()) {
                t05 m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C3895y4 c3895y4 = new C3895y4(i5);
                    c3895y4.f42989e = function0;
                    c3895y4.f42990i = av3Var;
                    c3895y4.f42991v = i;
                    c3895y4.f42992w = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c3895y4;
                    return;
                }
                return;
            }
            mp6 m19815a = uh3.m19815a(gp0Var);
            if (m19815a == null) {
                ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            uy3 m1665b = AbstractC0498a.m1665b(((WeeklyLimitOverrideInternalViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(WeeklyLimitOverrideInternalViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var)).getUiState(), gp0Var, 0);
            if (!WeeklyLimitOverrideInternalSettingsItem$lambda$1(m1665b).getEnabled()) {
                t05 m11860u2 = gp0Var.m11860u();
                if (m11860u2 != null) {
                    C3895y4 c3895y42 = new C3895y4(19);
                    c3895y42.f42989e = function0;
                    c3895y42.f42990i = av3Var;
                    c3895y42.f42991v = i;
                    c3895y42.f42992w = i2;
                    VarHandle.storeStoreFence();
                    m11860u2.f38135d = c3895y42;
                    return;
                }
                return;
            }
            boolean m11832f = gp0Var.m11832f(WeeklyLimitOverrideInternalSettingsItem$lambda$1(m1665b).getSelection());
            Object m11815Q = gp0Var.m11815Q();
            if (m11832f || m11815Q == xo0.f42596a) {
                Integer selection = WeeklyLimitOverrideInternalSettingsItem$lambda$1(m1665b).getSelection();
                m11815Q = selection != null ? db0.m9159i("Simulating: ", WeeklyLimitInput.formatWords$default(WeeklyLimitInput.INSTANCE, selection.intValue(), null, 2, null)) : REAL_COUNT_DESCRIPTION;
                gp0Var.m11851o0(m11815Q);
            }
            String str = (String) m11815Q;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
            function02 = function0;
            SettingsItemKt.SettingsItem(SIMULATE_WEEKLY_LIMIT_TITLE, function02, null, str, false, gp0Var, ((i3 << 3) & 112) | 6, 20);
            gp0Var.m11854q(true);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u3 = gp0Var.m11860u();
        if (m11860u3 != null) {
            C3895y4 c3895y43 = new C3895y4(20);
            c3895y43.f42989e = function02;
            c3895y43.f42990i = av3Var;
            c3895y43.f42991v = i;
            c3895y43.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u3.f38135d = c3895y43;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalSettingsItem$lambda$0(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        WeeklyLimitOverrideInternalSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final WeeklyLimitOverrideUiState WeeklyLimitOverrideInternalSettingsItem$lambda$1(zt5 zt5Var) {
        return (WeeklyLimitOverrideUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalSettingsItem$lambda$2(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        WeeklyLimitOverrideInternalSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WeeklyLimitOverrideInternalSettingsItem$lambda$5(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        WeeklyLimitOverrideInternalSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel$engine$1.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitState;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.os6;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m14736d2 = {"", "wordsUsed", "Lcom/wispr/payment/wordlimit/WordLimitState;", "state", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "limits", "Los6;", "<anonymous>", "(ILcom/wispr/payment/wordlimit/WordLimitState;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;)Los6;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel$engine$1", m19201f = "WeeklyLimitOverrideInternalViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalViewModel$engine$1 extends SuspendLambda implements v52 {

    /* renamed from: d */
    public /* synthetic */ Integer f14767d;

    /* renamed from: e */
    public /* synthetic */ WordLimitState f14768e;

    /* renamed from: i */
    public /* synthetic */ WeeklyWordLimitsSnapshot f14769i;

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        WeeklyLimitOverrideInternalViewModel$engine$1 weeklyLimitOverrideInternalViewModel$engine$1 = new WeeklyLimitOverrideInternalViewModel$engine$1(4, (nv0) obj4);
        weeklyLimitOverrideInternalViewModel$engine$1.f14767d = (Integer) obj;
        weeklyLimitOverrideInternalViewModel$engine$1.f14768e = (WordLimitState) obj2;
        weeklyLimitOverrideInternalViewModel$engine$1.f14769i = (WeeklyWordLimitsSnapshot) obj3;
        return weeklyLimitOverrideInternalViewModel$engine$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num = this.f14767d;
        WordLimitState wordLimitState = this.f14768e;
        WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot = this.f14769i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        wordLimitState.getClass();
        weeklyWordLimitsSnapshot.getClass();
        os6 os6Var = new os6();
        os6Var.f33927a = num;
        os6Var.f33928b = wordLimitState;
        os6Var.f33929c = weeklyWordLimitsSnapshot;
        VarHandle.storeStoreFence();
        return os6Var;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel$simulation$1.java =====
package com.wispr.p010ui.payment.internaltools;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\n"}, m14736d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "enabled", "selection"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel$simulation$1", m19201f = "WeeklyLimitOverrideInternalViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalViewModel$simulation$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ boolean f14770d;

    /* renamed from: e */
    public /* synthetic */ Integer f14771e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        WeeklyLimitOverrideInternalViewModel$simulation$1 weeklyLimitOverrideInternalViewModel$simulation$1 = new WeeklyLimitOverrideInternalViewModel$simulation$1(3, (nv0) obj3);
        weeklyLimitOverrideInternalViewModel$simulation$1.f14770d = booleanValue;
        weeklyLimitOverrideInternalViewModel$simulation$1.f14771e = (Integer) obj2;
        return weeklyLimitOverrideInternalViewModel$simulation$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f14770d;
        Integer num = this.f14771e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return new Pair(Boolean.valueOf(z), num);
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel$uiState$1.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.os6;
import p000.sz0;
import p000.w52;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, m14736d2 = {"Lkotlin/Pair;", "", "", "<destruct>", "Los6;", "engine", "Lcom/wispr/payment/repository/PlanState;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/subscription/StoreEntitlement;", "entitlement", "Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "<anonymous>", "(Lkotlin/Pair;Los6;Lcom/wispr/payment/repository/PlanState;Lcom/wispr/payment/subscription/StoreEntitlement;)Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;"}, m14737k = 3, m14738mv = {2, 4, 0})
@sz0(m19200c = "com.wispr.ui.payment.internaltools.WeeklyLimitOverrideInternalViewModel$uiState$1", m19201f = "WeeklyLimitOverrideInternalViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalViewModel$uiState$1 extends SuspendLambda implements w52 {

    /* renamed from: d */
    public /* synthetic */ Pair f14772d;

    /* renamed from: e */
    public /* synthetic */ os6 f14773e;

    /* renamed from: i */
    public /* synthetic */ PlanState f14774i;

    /* renamed from: v */
    public /* synthetic */ StoreEntitlement f14775v;

    /* renamed from: w */
    public final /* synthetic */ WeeklyLimitOverrideInternalViewModel f14776w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyLimitOverrideInternalViewModel$uiState$1(WeeklyLimitOverrideInternalViewModel weeklyLimitOverrideInternalViewModel, nv0 nv0Var) {
        super(5, nv0Var);
        this.f14776w = weeklyLimitOverrideInternalViewModel;
    }

    @Override // p000.w52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        WeeklyLimitOverrideInternalViewModel$uiState$1 weeklyLimitOverrideInternalViewModel$uiState$1 = new WeeklyLimitOverrideInternalViewModel$uiState$1(this.f14776w, (nv0) obj5);
        weeklyLimitOverrideInternalViewModel$uiState$1.f14772d = (Pair) obj;
        weeklyLimitOverrideInternalViewModel$uiState$1.f14773e = (os6) obj2;
        weeklyLimitOverrideInternalViewModel$uiState$1.f14774i = (PlanState) obj3;
        weeklyLimitOverrideInternalViewModel$uiState$1.f14775v = (StoreEntitlement) obj4;
        return weeklyLimitOverrideInternalViewModel$uiState$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WeeklyLimitOverrideUiState buildState;
        Pair pair = this.f14772d;
        os6 os6Var = this.f14773e;
        PlanState planState = this.f14774i;
        StoreEntitlement storeEntitlement = this.f14775v;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        buildState = this.f14776w.buildState(((Boolean) pair.f27293d).booleanValue(), (Integer) pair.f27294e, os6Var.f33927a, os6Var.f33928b, os6Var.f33929c, planState, storeEntitlement);
        return buildState;
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel.java =====
package com.wispr.p010ui.payment.internaltools;

import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.internaltools.InternalWeeklyLimitGate;
import com.wispr.payment.internaltools.InternalWeeklyLimitOverrideStore;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import p000.dp6;
import p000.fp6;
import p000.os6;

@Metadata(m14735d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001+B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJM\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R(\u0010)\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel;", "Ldp6;", "Lcom/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore;", ProductResponseJsonKeys.STORE, "Lcom/wispr/payment/internaltools/InternalWeeklyLimitGate;", "gate", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "wordLimitEngine", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "purchaseInteractor", "<init>", "(Lcom/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore;Lcom/wispr/payment/internaltools/InternalWeeklyLimitGate;Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/payment/interactor/PurchaseInteractor;)V", "", "enabled", "", "selection", "wordsUsed", "Lcom/wispr/payment/wordlimit/WordLimitState;", "state", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "limits", "Lcom/wispr/payment/repository/PlanState;", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/subscription/StoreEntitlement;", "entitlement", "Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "buildState", "(ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WordLimitState;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;Lcom/wispr/payment/repository/PlanState;Lcom/wispr/payment/subscription/StoreEntitlement;)Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "count", "", "select", "(Ljava/lang/Integer;)V", "", "raw", "setCustom", "(Ljava/lang/CharSequence;)V", "Lcom/wispr/payment/internaltools/InternalWeeklyLimitOverrideStore;", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Pair;", "simulation", "Lkotlinx/coroutines/flow/Flow;", "Los6;", "engine", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalViewModel extends dp6 {
    public static final int $stable = 8;
    private final Flow<os6> engine;
    private final Flow<Pair<Boolean, Integer>> simulation;
    private final InternalWeeklyLimitOverrideStore store;
    private final StateFlow<WeeklyLimitOverrideUiState> uiState;

    public WeeklyLimitOverrideInternalViewModel(InternalWeeklyLimitOverrideStore internalWeeklyLimitOverrideStore, InternalWeeklyLimitGate internalWeeklyLimitGate, WordLimitEngine wordLimitEngine, PaymentRepository paymentRepository, PurchaseInteractor purchaseInteractor) {
        internalWeeklyLimitOverrideStore.getClass();
        internalWeeklyLimitGate.getClass();
        wordLimitEngine.getClass();
        paymentRepository.getClass();
        purchaseInteractor.getClass();
        this.store = internalWeeklyLimitOverrideStore;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(internalWeeklyLimitGate.isEnabledFlow(), internalWeeklyLimitOverrideStore.getSelection(), new WeeklyLimitOverrideInternalViewModel$simulation$1(3, null));
        this.simulation = m15480w;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 m15464g = FlowKt.m15464g(wordLimitEngine.getWordsUsedStateFlow(), wordLimitEngine.getWordLimitStateFlow(), wordLimitEngine.getWeeklyWordLimitsStateFlow(), new WeeklyLimitOverrideInternalViewModel$engine$1(4, null));
        this.engine = m15464g;
        this.uiState = FlowKt.m15455G(FlowKt.m15465h(m15480w, m15464g, paymentRepository.getUserPlanStateFlow(), purchaseInteractor.getStoreEntitlement(), new WeeklyLimitOverrideInternalViewModel$uiState$1(this, null)), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), buildState(internalWeeklyLimitGate.isEnabled(), (Integer) internalWeeklyLimitOverrideStore.getSelection().getValue(), (Integer) wordLimitEngine.getWordsUsedStateFlow().getValue(), (WordLimitState) wordLimitEngine.getWordLimitStateFlow().getValue(), (WeeklyWordLimitsSnapshot) wordLimitEngine.getWeeklyWordLimitsStateFlow().getValue(), (PlanState) paymentRepository.getUserPlanStateFlow().getValue(), (StoreEntitlement) purchaseInteractor.getStoreEntitlement().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeeklyLimitOverrideUiState buildState(boolean enabled, Integer selection, Integer wordsUsed, WordLimitState state, WeeklyWordLimitsSnapshot limits, PlanState plan, StoreEntitlement entitlement) {
        PlanState.PlanLoaded planLoaded = plan instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) plan : null;
        return new WeeklyLimitOverrideUiState(enabled, selection, wordsUsed, state, limits, planLoaded != null ? Boolean.valueOf(planLoaded.isBasic()) : null, entitlement != null && entitlement.isProActive());
    }

    public final StateFlow<WeeklyLimitOverrideUiState> getUiState() {
        return this.uiState;
    }

    public final void select(Integer count) {
        this.store.select(count);
    }

    public final void setCustom(CharSequence raw) {
        raw.getClass();
        Integer parse = WeeklyLimitInput.INSTANCE.parse(raw);
        if (parse != null) {
            this.store.select(parse);
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel_Factory.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.internaltools.InternalWeeklyLimitGate;
import com.wispr.payment.internaltools.InternalWeeklyLimitOverrideStore;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.wordlimit.WordLimitEngine;
import p000.xw4;

/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalViewModel_Factory implements xw4 {
    private final xw4 gateProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 purchaseInteractorProvider;
    private final xw4 storeProvider;
    private final xw4 wordLimitEngineProvider;

    private WeeklyLimitOverrideInternalViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        this.storeProvider = xw4Var;
        this.gateProvider = xw4Var2;
        this.wordLimitEngineProvider = xw4Var3;
        this.paymentRepositoryProvider = xw4Var4;
        this.purchaseInteractorProvider = xw4Var5;
    }

    public static WeeklyLimitOverrideInternalViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5) {
        return new WeeklyLimitOverrideInternalViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5);
    }

    public static WeeklyLimitOverrideInternalViewModel newInstance(InternalWeeklyLimitOverrideStore internalWeeklyLimitOverrideStore, InternalWeeklyLimitGate internalWeeklyLimitGate, WordLimitEngine wordLimitEngine, PaymentRepository paymentRepository, PurchaseInteractor purchaseInteractor) {
        return new WeeklyLimitOverrideInternalViewModel(internalWeeklyLimitOverrideStore, internalWeeklyLimitGate, wordLimitEngine, paymentRepository, purchaseInteractor);
    }

    @Override // p000.yw4
    public WeeklyLimitOverrideInternalViewModel get() {
        return newInstance((InternalWeeklyLimitOverrideStore) this.storeProvider.get(), (InternalWeeklyLimitGate) this.gateProvider.get(), (WordLimitEngine) this.wordLimitEngineProvider.get(), (PaymentRepository) this.paymentRepositoryProvider.get(), (PurchaseInteractor) this.purchaseInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideInternalViewModel_HiltModules.java =====
package com.wispr.p010ui.payment.internaltools;

import p000.dp6;

/* loaded from: classes3.dex */
public final class WeeklyLimitOverrideInternalViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(WeeklyLimitOverrideInternalViewModel weeklyLimitOverrideInternalViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private WeeklyLimitOverrideInternalViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/payment/internaltools/WeeklyLimitOverrideUiState.java =====
package com.wispr.p010ui.payment.internaltools;

import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010#\u001a\u00020\u0003HÆ\u0003JZ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010Ê\u0001\u0002\b,¨\u0006+"}, m14736d2 = {"Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "", "enabled", "", "selection", "", "liveWordsUsed", "liveState", "Lcom/wispr/payment/wordlimit/WordLimitState;", "limits", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "effectivePlanIsBasic", "storeEntitlementActive", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WordLimitState;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;Ljava/lang/Boolean;Z)V", "getEnabled", "()Z", "getSelection", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLiveWordsUsed", "getLiveState", "()Lcom/wispr/payment/wordlimit/WordLimitState;", "getLimits", "()Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "getEffectivePlanIsBasic", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStoreEntitlementActive", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/wispr/payment/wordlimit/WordLimitState;Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;Ljava/lang/Boolean;Z)Lcom/wispr/ui/payment/internaltools/WeeklyLimitOverrideUiState;", "equals", "other", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/Immutable;"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WeeklyLimitOverrideUiState {
    public static final int $stable = 0;
    private final Boolean effectivePlanIsBasic;
    private final boolean enabled;
    private final WeeklyWordLimitsSnapshot limits;
    private final WordLimitState liveState;
    private final Integer liveWordsUsed;
    private final Integer selection;
    private final boolean storeEntitlementActive;

    public WeeklyLimitOverrideUiState(boolean z, Integer num, Integer num2, WordLimitState wordLimitState, WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot, Boolean bool, boolean z2) {
        wordLimitState.getClass();
        weeklyWordLimitsSnapshot.getClass();
        this.enabled = z;
        this.selection = num;
        this.liveWordsUsed = num2;
        this.liveState = wordLimitState;
        this.limits = weeklyWordLimitsSnapshot;
        this.effectivePlanIsBasic = bool;
        this.storeEntitlementActive = z2;
    }

    public static /* synthetic */ WeeklyLimitOverrideUiState copy$default(WeeklyLimitOverrideUiState weeklyLimitOverrideUiState, boolean z, Integer num, Integer num2, WordLimitState wordLimitState, WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot, Boolean bool, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = weeklyLimitOverrideUiState.enabled;
        }
        if ((i & 2) != 0) {
            num = weeklyLimitOverrideUiState.selection;
        }
        if ((i & 4) != 0) {
            num2 = weeklyLimitOverrideUiState.liveWordsUsed;
        }
        if ((i & 8) != 0) {
            wordLimitState = weeklyLimitOverrideUiState.liveState;
        }
        if ((i & 16) != 0) {
            weeklyWordLimitsSnapshot = weeklyLimitOverrideUiState.limits;
        }
        if ((i & 32) != 0) {
            bool = weeklyLimitOverrideUiState.effectivePlanIsBasic;
        }
        if ((i & 64) != 0) {
            z2 = weeklyLimitOverrideUiState.storeEntitlementActive;
        }
        Boolean bool2 = bool;
        boolean z3 = z2;
        WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot2 = weeklyWordLimitsSnapshot;
        Integer num3 = num2;
        return weeklyLimitOverrideUiState.copy(z, num, num3, wordLimitState, weeklyWordLimitsSnapshot2, bool2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getSelection() {
        return this.selection;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getLiveWordsUsed() {
        return this.liveWordsUsed;
    }

    /* renamed from: component4, reason: from getter */
    public final WordLimitState getLiveState() {
        return this.liveState;
    }

    /* renamed from: component5, reason: from getter */
    public final WeeklyWordLimitsSnapshot getLimits() {
        return this.limits;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getEffectivePlanIsBasic() {
        return this.effectivePlanIsBasic;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getStoreEntitlementActive() {
        return this.storeEntitlementActive;
    }

    public final WeeklyLimitOverrideUiState copy(boolean enabled, Integer selection, Integer liveWordsUsed, WordLimitState liveState, WeeklyWordLimitsSnapshot limits, Boolean effectivePlanIsBasic, boolean storeEntitlementActive) {
        liveState.getClass();
        limits.getClass();
        return new WeeklyLimitOverrideUiState(enabled, selection, liveWordsUsed, liveState, limits, effectivePlanIsBasic, storeEntitlementActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeeklyLimitOverrideUiState)) {
            return false;
        }
        WeeklyLimitOverrideUiState weeklyLimitOverrideUiState = (WeeklyLimitOverrideUiState) other;
        return this.enabled == weeklyLimitOverrideUiState.enabled && Intrinsics.m14858c(this.selection, weeklyLimitOverrideUiState.selection) && Intrinsics.m14858c(this.liveWordsUsed, weeklyLimitOverrideUiState.liveWordsUsed) && Intrinsics.m14858c(this.liveState, weeklyLimitOverrideUiState.liveState) && Intrinsics.m14858c(this.limits, weeklyLimitOverrideUiState.limits) && Intrinsics.m14858c(this.effectivePlanIsBasic, weeklyLimitOverrideUiState.effectivePlanIsBasic) && this.storeEntitlementActive == weeklyLimitOverrideUiState.storeEntitlementActive;
    }

    public final Boolean getEffectivePlanIsBasic() {
        return this.effectivePlanIsBasic;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final WeeklyWordLimitsSnapshot getLimits() {
        return this.limits;
    }

    public final WordLimitState getLiveState() {
        return this.liveState;
    }

    public final Integer getLiveWordsUsed() {
        return this.liveWordsUsed;
    }

    public final Integer getSelection() {
        return this.selection;
    }

    public final boolean getStoreEntitlementActive() {
        return this.storeEntitlementActive;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.enabled) * 31;
        Integer num = this.selection;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.liveWordsUsed;
        int hashCode3 = (this.limits.hashCode() + ((this.liveState.hashCode() + ((hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31)) * 31;
        Boolean bool = this.effectivePlanIsBasic;
        return Boolean.hashCode(this.storeEntitlementActive) + ((hashCode3 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public String toString() {
        boolean z = this.enabled;
        Integer num = this.selection;
        Integer num2 = this.liveWordsUsed;
        WordLimitState wordLimitState = this.liveState;
        WeeklyWordLimitsSnapshot weeklyWordLimitsSnapshot = this.limits;
        Boolean bool = this.effectivePlanIsBasic;
        boolean z2 = this.storeEntitlementActive;
        StringBuilder sb = new StringBuilder("WeeklyLimitOverrideUiState(enabled=");
        sb.append(z);
        sb.append(", selection=");
        sb.append(num);
        sb.append(", liveWordsUsed=");
        sb.append(num2);
        sb.append(", liveState=");
        sb.append(wordLimitState);
        sb.append(", limits=");
        sb.append(weeklyWordLimitsSnapshot);
        sb.append(", effectivePlanIsBasic=");
        sb.append(bool);
        sb.append(", storeEntitlementActive=");
        return AbstractC2387g.m11489k(sb, z2, ")");
    }
}
