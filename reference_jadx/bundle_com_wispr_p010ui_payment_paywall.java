
// ===== FILE: com/wispr/p010ui/payment/paywall/PaywallHostKt$PaywallHost$2$1.java =====
package com.wispr.p010ui.payment.paywall;

import android.content.Context;
import android.widget.Toast;
import com.revenuecat.purchases.Offering;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.util.FlowLoggerKt;
import flow_api.p014v1.LanguageOuterClass;
import java.util.concurrent.CancellationException;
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
@sz0(m19200c = "com.wispr.ui.payment.paywall.PaywallHostKt$PaywallHost$2$1", m19201f = "PaywallHost.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_GALICIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PaywallHostKt$PaywallHost$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14803d;

    /* renamed from: e */
    public final /* synthetic */ MonetizationViewModel f14804e;

    /* renamed from: i */
    public final /* synthetic */ Context f14805i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallHostKt$PaywallHost$2$1(MonetizationViewModel monetizationViewModel, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14804e = monetizationViewModel;
        this.f14805i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PaywallHostKt$PaywallHost$2$1(this.f14804e, this.f14805i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PaywallHostKt$PaywallHost$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14803d;
        Offering offering = null;
        MonetizationViewModel monetizationViewModel = this.f14804e;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                this.f14803d = 1;
                obj = monetizationViewModel.ensurePaywallOffering(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            offering = (Offering) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FlowLoggerKt.loge("PaywallHost", "Paywall offering resolution failed", (Throwable) e2);
        }
        if (offering == null) {
            Toast.makeText(this.f14805i, C1966R.string.paywall_unavailable_toast, 0).show();
            monetizationViewModel.onPaywallUnavailable();
        } else {
            monetizationViewModel.onPaywallShown();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/paywall/PaywallHostKt$PaywallHost$3$1.java =====
package com.wispr.p010ui.payment.paywall;

import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class PaywallHostKt$PaywallHost$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((MonetizationViewModel) this.receiver).onPaywallDismissed();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/paywall/PaywallHostKt$PaywallHost$4$1$1.java =====
package com.wispr.p010ui.payment.paywall;

import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class PaywallHostKt$PaywallHost$4$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((MonetizationViewModel) this.receiver).onPaywallDismissed();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/paywall/PaywallHostKt.java =====
package com.wispr.p010ui.payment.paywall;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.window.AbstractC0467b;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.checkpoints.CheckpointWorkflowResolverImpl;
import com.revenuecat.purchases.p006ui.revenuecatui.PaywallKt;
import com.revenuecat.purchases.p006ui.revenuecatui.PaywallOptions;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.extension.WindowGuardsKt;
import com.wispr.p010ui.payment.monetization.MonetizationViewModel;
import com.wispr.p010ui.payment.monetization.PaywallRequest;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.C2441hg;
import p000.C3198ji;
import p000.ae1;
import p000.av3;
import p000.bc1;
import p000.be1;
import p000.cu2;
import p000.df3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gu6;
import p000.h43;
import p000.ha4;
import p000.i13;
import p000.li4;
import p000.mi4;
import p000.ni4;
import p000.p02;
import p000.qn3;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uy3;
import p000.vo0;
import p000.vz2;
import p000.x40;
import p000.xo0;
import p000.yo0;
import p000.yw6;
import p000.zb1;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\b\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0011²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/MonetizationViewModel;", "viewModel", "", PaywallHostKt.TAG, "(Lcom/wispr/ui/payment/monetization/MonetizationViewModel;Lyo0;I)V", "Lkotlin/Function0;", "onDismissRequest", "content", "FullScreenDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lyo0;I)V", "", "TAG", "Ljava/lang/String;", "Lcom/wispr/ui/payment/monetization/PaywallRequest;", "request", "Lcom/revenuecat/purchases/Offering;", CheckpointWorkflowResolverImpl.OFFERING_STEP_TYPE, "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PaywallHostKt {
    private static final String TAG = "PaywallHost";

    private static final void FullScreenDialog(Function0<Unit> function0, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(515351594);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function2) ? 32 : 16;
        }
        boolean z = false;
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            zb1 zb1Var = new zb1(39, z, z);
            df3 df3Var = new df3(i3);
            df3Var.f15999e = function2;
            VarHandle.storeStoreFence();
            function02 = function0;
            AbstractC0467b.m1565a(function02, zb1Var, i13.m12497E(1881903283, df3Var, gp0Var), gp0Var, (i2 & 14) | 432, 0);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(17);
            c3198ji.f25784i = function02;
            c3198ji.f25785v = function2;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r4 == p000.xo0.f42596a) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit FullScreenDialog$lambda$0(Function2 function2, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            View view = (View) gp0Var.m11840j(AbstractC0415g.f4841f);
            Activity findActivity = ContextExtensionKt.findActivity((Context) gp0Var.m11840j(AbstractC0415g.f4837b));
            Window window = findActivity != null ? findActivity.getWindow() : null;
            boolean m11836h = gp0Var.m11836h(view) | gp0Var.m11836h(window);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            p02 p02Var = new p02(23);
            p02Var.f34144e = view;
            p02Var.f34145i = window;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(p02Var);
            obj = p02Var;
            tj1.m19494h((Function0) obj, gp0Var);
            FillElement fillElement = AbstractC0119b.f2069c;
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, fillElement);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            AbstractC2387g.m11498t(0, function2, gp0Var, true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenDialog$lambda$0$0$0(View view, Window window) {
        Window window2;
        ViewParent parent = view.getParent();
        bc1 bc1Var = parent instanceof bc1 ? (bc1) parent : null;
        if (bc1Var == null || (window2 = bc1Var.getWindow()) == null) {
            return Unit.f27308a;
        }
        if (window != null) {
            new h43(window.getDecorView());
            yw6 gu6Var = Build.VERSION.SDK_INT >= 35 ? new gu6(window) : new yw6(window);
            cu2 cu2Var = new cu2(view, window2);
            cu2Var.m8943C(gu6Var.mo11906W0());
            cu2Var.m8942B(gu6Var.mo11905V0());
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenDialog$lambda$1(Function0 function0, Function2 function2, int i, yo0 yo0Var, int i2) {
        FullScreenDialog(function0, function2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void PaywallHost(MonetizationViewModel monetizationViewModel, yo0 yo0Var, int i) {
        int i2;
        t05 m11860u;
        mi4 mi4Var;
        monetizationViewModel.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-712246231);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(monetizationViewModel) : gp0Var.m11836h(monetizationViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = 0;
        int i5 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            uy3 m1665b = AbstractC0498a.m1665b(monetizationViewModel.getPaywall(), gp0Var, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(monetizationViewModel.getPaywallOffering(), gp0Var, 0);
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            Unit unit = Unit.f27308a;
            int i6 = i2 & 14;
            boolean m11836h = gp0Var.m11836h(context) | (i6 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(monetizationViewModel)));
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                li4 li4Var = new li4(i4);
                li4Var.f30288e = context;
                li4Var.f30289i = monetizationViewModel;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(li4Var);
                obj = li4Var;
            }
            tj1.m19488b(unit, (Function1) obj, gp0Var);
            PaywallRequest PaywallHost$lambda$0 = PaywallHost$lambda$0(m1665b);
            if (PaywallHost$lambda$0 == null) {
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                    return;
                } else {
                    mi4Var = new mi4(i4);
                }
            } else {
                boolean m11836h2 = (i6 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(monetizationViewModel))) | gp0Var.m11836h(context);
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11836h2 || m11815Q2 == tf6Var) {
                    m11815Q2 = new PaywallHostKt$PaywallHost$2$1(monetizationViewModel, context, null);
                    gp0Var.m11851o0(m11815Q2);
                }
                tj1.m19490d(gp0Var, PaywallHost$lambda$0, (Function2) m11815Q2);
                Offering PaywallHost$lambda$1 = PaywallHost$lambda$1(m1665b2);
                if (PaywallHost$lambda$1 == null) {
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        return;
                    } else {
                        mi4Var = new mi4(i5);
                    }
                } else {
                    boolean z = i6 == 4 || ((i2 & 8) != 0 && gp0Var.m11832f(monetizationViewModel));
                    Object m11815Q3 = gp0Var.m11815Q();
                    Object obj2 = m11815Q3;
                    if (z || m11815Q3 == tf6Var) {
                        ni4 ni4Var = new ni4();
                        ni4Var.f32420a = monetizationViewModel;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(ni4Var);
                        obj2 = ni4Var;
                    }
                    ni4 ni4Var2 = (ni4) obj2;
                    if (i6 == 4 || ((i2 & 8) != 0 && gp0Var.m11836h(monetizationViewModel))) {
                        i4 = 1;
                    }
                    Object m11815Q4 = gp0Var.m11815Q();
                    if (i4 != 0 || m11815Q4 == tf6Var) {
                        m11815Q4 = new PaywallHostKt$PaywallHost$3$1(0, monetizationViewModel, MonetizationViewModel.class, "onPaywallDismissed", "onPaywallDismissed()V", 0);
                        gp0Var.m11851o0(m11815Q4);
                    }
                    C2441hg c2441hg = new C2441hg(11);
                    c2441hg.f20535e = monetizationViewModel;
                    c2441hg.f20537v = PaywallHost$lambda$1;
                    c2441hg.f20536i = ni4Var2;
                    VarHandle.storeStoreFence();
                    FullScreenDialog((Function0) ((vz2) m11815Q4), i13.m12497E(671771130, c2441hg, gp0Var), gp0Var, 48);
                }
            }
            mi4Var.f31337e = monetizationViewModel;
            mi4Var.f31338i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = mi4Var;
        }
        gp0Var.m11820Y();
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            mi4Var = new mi4(i3);
            mi4Var.f31337e = monetizationViewModel;
            mi4Var.f31338i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = mi4Var;
        }
    }

    private static final PaywallRequest PaywallHost$lambda$0(zt5 zt5Var) {
        return (PaywallRequest) zt5Var.getValue();
    }

    private static final Offering PaywallHost$lambda$1(zt5 zt5Var) {
        return (Offering) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 PaywallHost$lambda$2$0(final Context context, final MonetizationViewModel monetizationViewModel, be1 be1Var) {
        be1Var.getClass();
        return new ae1() { // from class: com.wispr.ui.payment.paywall.PaywallHostKt$PaywallHost$lambda$2$0$$inlined$onDispose$1
            @Override // p000.ae1
            public void dispose() {
                Activity findActivity = ContextExtensionKt.findActivity(context);
                if (findActivity == null || !findActivity.isChangingConfigurations()) {
                    monetizationViewModel.onPaywallHostDetached();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaywallHost$lambda$3(MonetizationViewModel monetizationViewModel, int i, yo0 yo0Var, int i2) {
        PaywallHost(monetizationViewModel, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaywallHost$lambda$5(MonetizationViewModel monetizationViewModel, int i, yo0 yo0Var, int i2) {
        PaywallHost(monetizationViewModel, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaywallHost$lambda$8(MonetizationViewModel monetizationViewModel, Offering offering, ni4 ni4Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            WindowGuardsKt.ObscuredTouchFilter(gp0Var, 0);
            boolean m11836h = gp0Var.m11836h(monetizationViewModel);
            Object m11815Q = gp0Var.m11815Q();
            if (m11836h || m11815Q == xo0.f42596a) {
                PaywallHostKt$PaywallHost$4$1$1 paywallHostKt$PaywallHost$4$1$1 = new PaywallHostKt$PaywallHost$4$1$1(0, monetizationViewModel, MonetizationViewModel.class, "onPaywallDismissed", "onPaywallDismissed()V", 0);
                gp0Var.m11851o0(paywallHostKt$PaywallHost$4$1$1);
                m11815Q = paywallHostKt$PaywallHost$4$1$1;
            }
            PaywallKt.Paywall(new PaywallOptions.Builder((Function0) ((vz2) m11815Q)).setOffering(offering).setShouldDisplayDismissButton(true).setListener(ni4Var).build(), gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaywallHost$lambda$9(MonetizationViewModel monetizationViewModel, int i, yo0 yo0Var, int i2) {
        PaywallHost(monetizationViewModel, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
