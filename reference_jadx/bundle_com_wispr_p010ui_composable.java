
// ===== FILE: com/wispr/p010ui/composable/AccountPlanLabelComposableKt.java =====
package com.wispr.p010ui.composable;

import com.wispr.design.components.AccountPlanLabelsKt;
import com.wispr.design.components.PlanLabelSize;
import com.wispr.p010ui.C1966R;
import com.wispr.payment.repository.PlanState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import p000.C2232d6;
import p000.av3;
import p000.ec4;
import p000.gp0;
import p000.t05;
import p000.xe4;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/payment/repository/PlanState;", "planState", "Lav3;", "modifier", "Lcom/wispr/design/components/PlanLabelSize;", "size", "", "AccountPlanLabelComposable", "(Lcom/wispr/payment/repository/PlanState;Lav3;Lcom/wispr/design/components/PlanLabelSize;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccountPlanLabelComposableKt {
    public static final void AccountPlanLabelComposable(PlanState planState, av3 av3Var, PlanLabelSize planLabelSize, yo0 yo0Var, int i, int i2) {
        int i3;
        String message;
        planState.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(347928904);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(planState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= gp0Var.m11828d(planLabelSize == null ? -1 : planLabelSize.ordinal()) ? y13.f42929j : 128;
        }
        int i6 = 1;
        int i7 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            av3 av3Var2 = av3Var;
            if (i5 != 0) {
                planLabelSize = PlanLabelSize.Regular;
            }
            PlanLabelSize planLabelSize2 = planLabelSize;
            PlanLabelVisibility planLabelVisibility = PlanLabelVisibility.INSTANCE;
            if (!planLabelVisibility.shows(planState)) {
                t05 m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2232d6 c2232d6 = new C2232d6(i7);
                    c2232d6.f15661e = planState;
                    c2232d6.f15662i = av3Var2;
                    c2232d6.f15663v = planLabelSize2;
                    c2232d6.f15664w = i;
                    c2232d6.f15659A = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2232d6;
                    return;
                }
                return;
            }
            if (planState instanceof PlanState.PlanError) {
                gp0Var.m11831e0(1394161379);
                if (planLabelSize2 == PlanLabelSize.Compact) {
                    gp0Var.m11831e0(1394345953);
                    message = xe4.m20884w(gp0Var, C1966R.string.plan_label_error_compact);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(1394439201);
                    gp0Var.m11854q(false);
                    message = ((PlanState.PlanError) planState).getMessage();
                }
                AccountPlanLabelsKt.AccountPlanError(message, av3Var2, planLabelSize2, gp0Var, i3 & 1008, 0);
                av3Var2 = av3Var2;
                gp0Var.m11854q(false);
            } else if (planState instanceof PlanState.PlanLoaded) {
                gp0Var.m11831e0(1394626100);
                PlanState.PlanLoaded planLoaded = (PlanState.PlanLoaded) planState;
                AccountPlanLabelsKt.AccountPlanLoaded(av3Var2, planLoaded.getPlan(), planLabelVisibility.isFilled(planLoaded), planLabelSize2, gp0Var, ((i3 >> 3) & 14) | ((i3 << 3) & 7168), 0);
                planLabelSize2 = planLabelSize2;
                gp0Var = gp0Var;
                gp0Var.m11854q(false);
            } else {
                if (!planState.equals(PlanState.PlanLoading.INSTANCE) && !planState.equals(PlanState.PlanHidden.INSTANCE)) {
                    throw xp5.m20986r(-647765024, gp0Var, false);
                }
                gp0Var.m11831e0(-647739796);
                gp0Var.m11854q(false);
            }
            av3Var = av3Var2;
            planLabelSize = planLabelSize2;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u2 = gp0Var.m11860u();
        if (m11860u2 != null) {
            C2232d6 c2232d62 = new C2232d6(i6);
            c2232d62.f15661e = planState;
            c2232d62.f15662i = av3Var;
            c2232d62.f15663v = planLabelSize;
            c2232d62.f15664w = i;
            c2232d62.f15659A = i2;
            VarHandle.storeStoreFence();
            m11860u2.f38135d = c2232d62;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountPlanLabelComposable$lambda$0(PlanState planState, av3 av3Var, PlanLabelSize planLabelSize, int i, int i2, yo0 yo0Var, int i3) {
        AccountPlanLabelComposable(planState, av3Var, planLabelSize, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountPlanLabelComposable$lambda$1(PlanState planState, av3 av3Var, PlanLabelSize planLabelSize, int i, int i2, yo0 yo0Var, int i3) {
        AccountPlanLabelComposable(planState, av3Var, planLabelSize, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/composable/AppInfoComposableKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C3950zm;
import p000.av3;
import p000.ba4;
import p000.c86;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.rl0;
import p000.t05;
import p000.vo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lrl0;", "", DeviceDimensionProvider.KEY_APP_VERSION, "", "containerWeight", "", "AppInfoComposable", "(Lrl0;Ljava/lang/String;FLyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AppInfoComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AppInfoComposable(rl0 rl0Var, String str, float f, yo0 yo0Var, int i, int i2) {
        int i3;
        float f2;
        t05 m11860u;
        av3 m621c;
        rl0Var.getClass();
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1891829026);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(rl0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            f2 = f;
            i3 |= gp0Var.m11826c(f2) ? y13.f42929j : 128;
            if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
                gp0Var.m11820Y();
            } else {
                float f3 = i4 != 0 ? 2.0f : f2;
                xu3 xu3Var = xu3.f42743d;
                m621c = ((ColumnScopeInstance) rl0Var).m621c(xu3Var, f3, true);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18211U = qa7.m18211U(m621c, 0.0f, 0.0f, 0.0f, dpSize.m22710getLargeD9Ej5fM(), 7);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41612d, g26.f18687U, gp0Var, 54);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18211U);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function0);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var, C0370d.f4416k);
                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                av3 m636o = AbstractC0119b.m636o(xu3Var, 72.0f);
                mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var, 0);
                ku0.f29498a.getClass();
                o40.m17399e(m16963r, "Back to Idle", m636o, null, g26.f18701h0, 0.0f, null, gp0Var, 25016, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
                xp5.m20989u(dpSize, xu3Var, gp0Var);
                h76.m12055d("Wispr Flow\n".concat(str), AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 220.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, new c86(0L, ba4.m2351j(20), null, null, 0L, 3, 0, 0L, 16744445), gp0Var, 48, 0, 131068);
                gp0Var = gp0Var;
                gp0Var.m11854q(true);
                f2 = f3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3950zm c3950zm = new C3950zm(0);
                c3950zm.f44567w = rl0Var;
                c3950zm.f44562A = str;
                c3950zm.f44564e = f2;
                c3950zm.f44565i = i;
                c3950zm.f44566v = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3950zm;
                return;
            }
            return;
        }
        f2 = f;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppInfoComposable$lambda$1(rl0 rl0Var, String str, float f, int i, int i2, yo0 yo0Var, int i3) {
        AppInfoComposable(rl0Var, str, f, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/composable/ComposableSingletons$LanguageSelectorComposableKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import p000.C3582q5;
import p000.a50;
import p000.gp0;
import p000.rl0;
import p000.u52;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$LanguageSelectorComposableKt {
    public static final ComposableSingletons$LanguageSelectorComposableKt INSTANCE = new ComposableSingletons$LanguageSelectorComposableKt();

    /* renamed from: lambda$-414434376, reason: not valid java name */
    private static u52 f45006lambda$414434376 = new C0303a(false, -414434376, new C3582q5(20));
    private static u52 lambda$1539682884 = new C0303a(false, 1539682884, new C3582q5(21));

    /* renamed from: lambda$-1675742365, reason: not valid java name */
    private static u52 f45004lambda$1675742365 = new C0303a(false, -1675742365, new C3582q5(22));

    /* renamed from: lambda$-332390432, reason: not valid java name */
    private static u52 f45005lambda$332390432 = new C0303a(false, -332390432, new C3582q5(23));
    private static u52 lambda$2020398399 = new C0303a(false, 2020398399, new C3582q5(24));
    private static u52 lambda$1740559273 = new C0303a(false, 1740559273, new C3582q5(25));

    /* renamed from: lambda$-1474865976, reason: not valid java name */
    private static u52 f45003lambda$1474865976 = new C0303a(false, -1474865976, new C3582q5(26));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1539682884$lambda$0(a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1740559273$lambda$0(a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2020398399$lambda$0(a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1474865976$lambda$0(a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1675742365$lambda$0(a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__332390432$lambda$0(a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__414434376$lambda$0(rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1474865976$ui, reason: not valid java name */
    public final u52 m22821getLambda$1474865976$ui() {
        return f45003lambda$1474865976;
    }

    /* renamed from: getLambda$-1675742365$ui, reason: not valid java name */
    public final u52 m22822getLambda$1675742365$ui() {
        return f45004lambda$1675742365;
    }

    /* renamed from: getLambda$-332390432$ui, reason: not valid java name */
    public final u52 m22823getLambda$332390432$ui() {
        return f45005lambda$332390432;
    }

    /* renamed from: getLambda$-414434376$ui, reason: not valid java name */
    public final u52 m22824getLambda$414434376$ui() {
        return f45006lambda$414434376;
    }

    public final u52 getLambda$1539682884$ui() {
        return lambda$1539682884;
    }

    public final u52 getLambda$1740559273$ui() {
        return lambda$1740559273;
    }

    public final u52 getLambda$2020398399$ui() {
        return lambda$2020398399;
    }
}

// ===== FILE: com/wispr/p010ui/composable/ComposableSingletons$ListScreenComponentsKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import kotlin.Metadata;
import kotlin.Unit;
import p000.AbstractC2387g;
import p000.C3582q5;
import p000.f84;
import p000.gp0;
import p000.nf4;
import p000.u52;
import p000.xu3;
import p000.y73;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$ListScreenComponentsKt {
    public static final ComposableSingletons$ListScreenComponentsKt INSTANCE = new ComposableSingletons$ListScreenComponentsKt();

    /* renamed from: lambda$-1705658134, reason: not valid java name */
    private static u52 f45007lambda$1705658134 = new C0303a(false, -1705658134, new C3582q5(28));
    private static u52 lambda$41962515 = new C0303a(false, 41962515, new f84(1));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_41962515$lambda$0(y73 y73Var, yo0 yo0Var, int i) {
        float f;
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            xu3 xu3Var = xu3.f42743d;
            f = ListScreenComponentsKt.listEndFabClearance;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, f));
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1705658134$lambda$0(y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3.f42743d, gp0Var);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1705658134$ui, reason: not valid java name */
    public final u52 m22825getLambda$1705658134$ui() {
        return f45007lambda$1705658134;
    }

    public final u52 getLambda$41962515$ui() {
        return lambda$41962515;
    }
}

// ===== FILE: com/wispr/p010ui/composable/LanguageSelectorComposableKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.animation.AbstractC0046a;
import androidx.compose.animation.AbstractC0067i;
import androidx.compose.animation.C0065g;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.SearchComponentsKt;
import com.wispr.design.components.SelectableComponentsKt;
import com.wispr.design.extension.BrushExtensionKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.shared.language.Language;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C3220k2;
import p000.C3385l5;
import p000.C3504oa;
import p000.C3763uo;
import p000.InterfaceC2316fh;
import p000.InterfaceC2442hh;
import p000.av3;
import p000.b50;
import p000.c53;
import p000.ch2;
import p000.d53;
import p000.db0;
import p000.db7;
import p000.e53;
import p000.ec4;
import p000.f53;
import p000.g26;
import p000.g53;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ja3;
import p000.nf4;
import p000.ol0;
import p000.q66;
import p000.qa3;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.sa3;
import p000.sj2;
import p000.t05;
import p000.t10;
import p000.u26;
import p000.u52;
import p000.v10;
import p000.v52;
import p000.vo0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.y73;
import p000.yd5;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u001aª\u0001\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\f2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\f2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001ac\u0010\u0019\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\f2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a`\u0010\u001e\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\f2\u0006\u0010\u001b\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001f\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\tH\u0003¢\u0006\u0004\b!\u0010 \u001a\u000f\u0010\"\u001a\u00020\tH\u0003¢\u0006\u0004\b\"\u0010 ¨\u0006$²\u0006\u0012\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "Lcom/wispr/shared/language/Language;", "allLanguages", "selectedLanguages", "", "isEditMode", "Lkotlin/Function1;", "", "onLanguageToggle", "Lrl0;", "Lrq1;", "viewModeExtraContent", "La50;", "viewModeBottomContent", "editModeBottomContent", "Lbf1;", "editModeBottomPadding", "LanguageSelectorComposable-eKw1uXw", "(Lav3;Ljava/util/List;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lu52;Lu52;Lu52;FLyo0;II)V", "LanguageSelectorComposable", "onLanguageDeselect", "extraContent", "bottomContent", "SelectedLanguageContent", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lu52;Lu52;Lyo0;I)V", "bottomPadding", "EditLanguageContent-3xixttE", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lu52;FLyo0;I)V", "EditLanguageContent", "LanguageSelectorViewModePreview", "(Lyo0;I)V", "LanguageSelectorEmptyStatePreview", "LanguageSelectorEditModePreview", "filteredLanguages", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LanguageSelectorComposableKt {
    /* JADX WARN: Code restructure failed: missing block: B:80:0x023e, code lost:
    
        if (r7 == r12) goto L99;
     */
    /* renamed from: EditLanguageContent-3xixttE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m22826EditLanguageContent3xixttE(List<Language> list, List<Language> list2, Function1<? super Language, Unit> function1, u52 u52Var, float f, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        u52 u52Var2;
        Object obj;
        u52 u52Var3 = u52Var;
        float f2 = f;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1183603651);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? gp0Var2.m11832f(list2) : gp0Var2.m11836h(list2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11836h(u52Var3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var2.m11826c(f2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i3 = 0;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 9363) != 9362)) {
            Object m11815Q = gp0Var2.m11815Q();
            Object obj2 = xo0.f42596a;
            if (m11815Q == obj2) {
                m11815Q = new q66(3);
                gp0Var2.m11851o0(m11815Q);
            }
            q66 q66Var = (q66) m11815Q;
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && gp0Var2.m11832f(list));
            Object m11815Q2 = gp0Var2.m11815Q();
            if (z || m11815Q2 == obj2) {
                c53 c53Var = new c53(i3);
                c53Var.f8459i = q66Var;
                c53Var.f8458e = list;
                VarHandle.storeStoreFence();
                m11815Q2 = AbstractC0302h.m983e(c53Var);
                gp0Var2.m11851o0(m11815Q2);
            }
            Object obj3 = (zt5) m11815Q2;
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && gp0Var2.m11832f(list2));
            Object m11815Q3 = gp0Var2.m11815Q();
            Object obj4 = m11815Q3;
            if (z2 || m11815Q3 == obj2) {
                HashSet hashSet = new HashSet();
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    hashSet.add(((Language) it.next()).getCode());
                }
                gp0Var2.m11851o0(hashSet);
                obj4 = hashSet;
            }
            Object obj5 = (HashSet) obj4;
            FillElement fillElement = AbstractC0119b.f2069c;
            v10 v10Var = g26.f18716v;
            qn3 m20769d = x40.m20769d(v10Var, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, fillElement);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            int i4 = i2;
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var2, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var2, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var2, valueOf, function23);
            Function1 function12 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function12);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            t10 t10Var = g26.f18687U;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var2, 48);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, fillElement);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function12);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            SearchComponentsKt.SearchBox(qa7.m18209S(qa7.m18209S(m626e, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 0.0f, dpSize.m22715getSmallD9Ej5fM(), 1), q66Var, xe4.m20884w(gp0Var2, C1966R.string.language_selector_search_hint), gp0Var2, 48, 0);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            C0125c m18994a = sa3.m18994a(gp0Var2);
            f2 = f;
            av3 fadingEdge = ModifierExtensionKt.fadingEdge(qa7.m18211U(db7.m9192H(ColumnScopeInstance.f2043a.m621c(AbstractC0119b.m626e(xu3Var, 1.0f), 1.0f, true)), 0.0f, 0.0f, 0.0f, f2, 7), BrushExtensionKt.defaultFadingEdgeBrush(m18994a, gp0Var2, 0));
            C3763uo m20583g = AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM());
            boolean m11832f = gp0Var2.m11832f(obj3) | gp0Var2.m11836h(obj5) | ((i4 & 896) == 256);
            Object m11815Q4 = gp0Var2.m11815Q();
            if (!m11832f) {
                obj = m11815Q4;
            }
            C3385l5 c3385l5 = new C3385l5(19);
            c3385l5.f29830e = obj3;
            c3385l5.f29831i = obj5;
            c3385l5.f29832v = function1;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(c3385l5);
            obj = c3385l5;
            zx6.m21722b(fadingEdge, m18994a, null, m20583g, t10Var, null, false, null, (Function1) obj, gp0Var2, 196608, 460);
            gp0 gp0Var3 = gp0Var2;
            gp0Var3.m11854q(true);
            av3 m626e2 = AbstractC0119b.m626e(xu3Var, 1.0f);
            v10 v10Var2 = g26.f18681O;
            b50 b50Var = b50.f7459a;
            av3 m9192H = db7.m9192H(b50Var.mo85a(m626e2, v10Var2));
            qn3 m20769d2 = x40.m20769d(v10Var, false);
            int hashCode3 = Long.hashCode(gp0Var3.f19555T);
            gj4 m11844l3 = gp0Var3.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, m9192H);
            gp0Var3.m11839i0();
            if (gp0Var3.f19554S) {
                gp0Var3.m11842k(function0);
            } else {
                gp0Var3.m11857r0();
            }
            ha4.m12129z(gp0Var3, m20769d2, function2);
            ha4.m12129z(gp0Var3, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var3, function23, gp0Var3, function12);
            ha4.m12129z(gp0Var3, m1010d3, function24);
            u52 u52Var4 = u52Var;
            u52Var4.invoke(b50Var, gp0Var3, Integer.valueOf(6 | ((i4 >> 6) & 112)));
            gp0Var3.m11854q(true);
            gp0Var3.m11854q(true);
            u52Var2 = u52Var4;
            gp0Var = gp0Var3;
        } else {
            gp0Var2.m11820Y();
            u52Var2 = u52Var3;
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            f53 f53Var = new f53();
            f53Var.f17737d = list;
            f53Var.f17738e = list2;
            f53Var.f17739i = function1;
            f53Var.f17740v = u52Var2;
            f53Var.f17741w = f2;
            f53Var.f17736A = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = f53Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List EditLanguageContent_3xixttE$lambda$1$0(q66 q66Var, List list) {
        String obj = q66Var.m18146c().f29821i.toString();
        if (StringsKt.m15169N(obj)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (StringsKt.m15161F(((Language) obj2).getDisplayName(), obj, true)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    private static final List<Language> EditLanguageContent_3xixttE$lambda$2(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditLanguageContent_3xixttE$lambda$4$0$0$0(zt5 zt5Var, final HashSet hashSet, final Function1 function1, qa3 qa3Var) {
        qa3Var.getClass();
        final List<Language> EditLanguageContent_3xixttE$lambda$2 = EditLanguageContent_3xixttE$lambda$2(zt5Var);
        final ch2 ch2Var = new ch2(21);
        final C1998x37084964 c1998x37084964 = new Function1() { // from class: com.wispr.ui.composable.LanguageSelectorComposableKt$EditLanguageContent_3xixttE$lambda$4$0$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((Language) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Language language) {
                return null;
            }
        };
        ((ja3) qa3Var).m14137a0(EditLanguageContent_3xixttE$lambda$2.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.composable.LanguageSelectorComposableKt$EditLanguageContent_3xixttE$lambda$4$0$0$0$$inlined$items$default$2
            public final Object invoke(int i) {
                return Function1.this.invoke(EditLanguageContent_3xixttE$lambda$2.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.composable.LanguageSelectorComposableKt$EditLanguageContent_3xixttE$lambda$4$0$0$0$$inlined$items$default$3
            public final Object invoke(int i) {
                return Function1.this.invoke(EditLanguageContent_3xixttE$lambda$2.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.composable.LanguageSelectorComposableKt$EditLanguageContent_3xixttE$lambda$4$0$0$0$$inlined$items$default$4
            /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
            
                if (r3 == p000.xo0.f42596a) goto L27;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                int i3;
                Object obj;
                if ((i2 & 6) == 0) {
                    i3 = i2 | (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                int i4 = 16;
                if ((i2 & 48) == 0) {
                    i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
                }
                gp0 gp0Var = (gp0) yo0Var;
                if (!gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
                    gp0Var.m11820Y();
                    return;
                }
                Language language = (Language) EditLanguageContent_3xixttE$lambda$2.get(i);
                gp0Var.m11831e0(-413350790);
                av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(xu3.f42743d, 1.0f), DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2);
                String displayName = language.getDisplayName();
                boolean contains = hashSet.contains(language.getCode());
                boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11836h(language);
                Object m11815Q = gp0Var.m11815Q();
                if (!m11832f) {
                    obj = m11815Q;
                }
                Function1 function12 = function1;
                C3220k2 c3220k2 = new C3220k2(i4);
                c3220k2.f26563e = function12;
                c3220k2.f26564i = language;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3220k2);
                obj = c3220k2;
                SelectableComponentsKt.PrimarySelector(m18209S, displayName, null, false, contains, (Function0) obj, gp0Var, 0, 12);
                gp0Var.m11854q(false);
            }

            @Override // p000.v52
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((y73) obj, ((Number) obj2).intValue(), (yo0) obj3, ((Number) obj4).intValue());
                return Unit.f27308a;
            }
        }));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object EditLanguageContent_3xixttE$lambda$4$0$0$0$0(Language language) {
        language.getClass();
        return language.getCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditLanguageContent_3xixttE$lambda$5(List list, List list2, Function1 function1, u52 u52Var, float f, int i, yo0 yo0Var, int i2) {
        m22826EditLanguageContent3xixttE(list, list2, function1, u52Var, f, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: LanguageSelectorComposable-eKw1uXw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22827LanguageSelectorComposableeKw1uXw(av3 av3Var, List<Language> list, List<Language> list2, boolean z, Function1<? super Language, Unit> function1, u52 u52Var, u52 u52Var2, u52 u52Var3, float f, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        u52 u52Var4;
        float f2;
        List<Language> list3;
        t05 m11860u;
        List<Language> list4;
        u52 m22824getLambda$414434376$ui;
        int i4;
        float languageSelectorEditModeBottomPadding;
        Object m11815Q;
        int i5;
        int i6;
        list2.getClass();
        function1.getClass();
        u52Var2.getClass();
        u52Var3.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1714741465);
        int i7 = i2 & 1;
        if (i7 != 0) {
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
                if ((i & 64) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list)) {
                    i6 = 32;
                    i3 |= i6;
                }
            }
            i6 = 16;
            i3 |= i6;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var.m11832f(list2) : gp0Var.m11836h(list2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11834g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11836h(function1) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
        } else if ((196608 & i) == 0) {
            u52Var4 = u52Var;
            i3 |= gp0Var.m11836h(u52Var4) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            if ((1572864 & i) == 0) {
                i3 |= gp0Var.m11836h(u52Var2) ? 1048576 : 524288;
            }
            if ((12582912 & i) == 0) {
                i3 |= gp0Var.m11836h(u52Var3) ? 8388608 : 4194304;
            }
            if ((100663296 & i) != 0) {
                if ((i2 & y13.f42929j) == 0) {
                    f2 = f;
                    if (gp0Var.m11826c(f2)) {
                        i5 = 67108864;
                        i3 |= i5;
                    }
                } else {
                    f2 = f;
                }
                i5 = 33554432;
                i3 |= i5;
            } else {
                f2 = f;
            }
            if (gp0Var.m11817V(i3 & 1, (38347923 & i3) == 38347922)) {
                gp0Var.m11820Y();
                list3 = list;
            } else {
                gp0Var.m11823a0();
                if ((i & 1) == 0 || gp0Var.m11801C()) {
                    if (i7 != 0) {
                        av3Var2 = xu3.f42743d;
                    }
                    if ((i2 & 2) != 0) {
                        list4 = Language.INSTANCE.getAllLanguages();
                        i3 &= -113;
                    } else {
                        list4 = list;
                    }
                    m22824getLambda$414434376$ui = i8 != 0 ? ComposableSingletons$LanguageSelectorComposableKt.INSTANCE.m22824getLambda$414434376$ui() : u52Var4;
                    if ((i2 & y13.f42929j) != 0) {
                        i4 = i3 & (-234881025);
                        languageSelectorEditModeBottomPadding = DimenKt.getLanguageSelectorEditModeBottomPadding();
                        gp0Var.m11856r();
                        Boolean valueOf = Boolean.valueOf(z);
                        m11815Q = gp0Var.m11815Q();
                        if (m11815Q == xo0.f42596a) {
                            m11815Q = new ch2(20);
                            gp0Var.m11851o0(m11815Q);
                        }
                        d53 d53Var = new d53();
                        d53Var.f15648d = list4;
                        d53Var.f15649e = list2;
                        d53Var.f15650i = function1;
                        d53Var.f15651v = u52Var3;
                        d53Var.f15652w = languageSelectorEditModeBottomPadding;
                        d53Var.f15646A = m22824getLambda$414434376$ui;
                        d53Var.f15647B = u52Var2;
                        VarHandle.storeStoreFence();
                        AbstractC0046a.m383b(valueOf, av3Var2, (Function1) m11815Q, null, "LanguageSelectorTransition", null, i13.m12497E(-1630648636, d53Var, gp0Var), gp0Var, ((i4 >> 9) & 14) | 1597824 | ((i4 << 3) & 112), 40);
                        u52Var4 = m22824getLambda$414434376$ui;
                        f2 = languageSelectorEditModeBottomPadding;
                        list3 = list4;
                    } else {
                        i4 = i3;
                    }
                } else {
                    gp0Var.m11820Y();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & y13.f42929j) != 0) {
                        i3 &= -234881025;
                    }
                    list4 = list;
                    i4 = i3;
                    m22824getLambda$414434376$ui = u52Var4;
                }
                languageSelectorEditModeBottomPadding = f2;
                gp0Var.m11856r();
                Boolean valueOf2 = Boolean.valueOf(z);
                m11815Q = gp0Var.m11815Q();
                if (m11815Q == xo0.f42596a) {
                }
                d53 d53Var2 = new d53();
                d53Var2.f15648d = list4;
                d53Var2.f15649e = list2;
                d53Var2.f15650i = function1;
                d53Var2.f15651v = u52Var3;
                d53Var2.f15652w = languageSelectorEditModeBottomPadding;
                d53Var2.f15646A = m22824getLambda$414434376$ui;
                d53Var2.f15647B = u52Var2;
                VarHandle.storeStoreFence();
                AbstractC0046a.m383b(valueOf2, av3Var2, (Function1) m11815Q, null, "LanguageSelectorTransition", null, i13.m12497E(-1630648636, d53Var2, gp0Var), gp0Var, ((i4 >> 9) & 14) | 1597824 | ((i4 << 3) & 112), 40);
                u52Var4 = m22824getLambda$414434376$ui;
                f2 = languageSelectorEditModeBottomPadding;
                list3 = list4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                e53 e53Var = new e53();
                e53Var.f16683d = av3Var2;
                e53Var.f16684e = list3;
                e53Var.f16685i = list2;
                e53Var.f16686v = z;
                e53Var.f16687w = function1;
                e53Var.f16677A = u52Var4;
                e53Var.f16678B = u52Var2;
                e53Var.f16679L = u52Var3;
                e53Var.f16680M = f2;
                e53Var.f16681N = i;
                e53Var.f16682O = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = e53Var;
                return;
            }
            return;
        }
        u52Var4 = u52Var;
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        if ((100663296 & i) != 0) {
        }
        if (gp0Var.m11817V(i3 & 1, (38347923 & i3) == 38347922)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0065g LanguageSelectorComposable_eKw1uXw$lambda$0$0(InterfaceC2442hh interfaceC2442hh) {
        interfaceC2442hh.getClass();
        return new C0065g(AbstractC0067i.m437d(null, 3), AbstractC0067i.m438e(null, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorComposable_eKw1uXw$lambda$1(List list, List list2, Function1 function1, u52 u52Var, float f, u52 u52Var2, u52 u52Var3, InterfaceC2316fh interfaceC2316fh, boolean z, yo0 yo0Var, int i) {
        interfaceC2316fh.getClass();
        if ((i & 48) == 0) {
            i |= ((gp0) yo0Var).m11834g(z) ? 32 : 16;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 145) != 144)) {
            gp0Var.m11820Y();
        } else if (z) {
            gp0Var.m11831e0(1721615614);
            m22826EditLanguageContent3xixttE(list, list2, function1, u52Var, f, gp0Var, 0);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(1721937735);
            SelectedLanguageContent(list2, function1, u52Var2, u52Var3, gp0Var, 0);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorComposable_eKw1uXw$lambda$2(av3 av3Var, List list, List list2, boolean z, Function1 function1, u52 u52Var, u52 u52Var2, u52 u52Var3, float f, int i, int i2, yo0 yo0Var, int i3) {
        m22827LanguageSelectorComposableeKw1uXw(av3Var, list, list2, z, function1, u52Var, u52Var2, u52Var3, f, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void LanguageSelectorEditModePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1812369815);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<Language> allLanguages = Language.INSTANCE.getAllLanguages();
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new ch2(22);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            ComposableSingletons$LanguageSelectorComposableKt composableSingletons$LanguageSelectorComposableKt = ComposableSingletons$LanguageSelectorComposableKt.INSTANCE;
            m22827LanguageSelectorComposableeKw1uXw(null, allLanguages, m14794c, true, function1, null, composableSingletons$LanguageSelectorComposableKt.getLambda$1740559273$ui(), composableSingletons$LanguageSelectorComposableKt.m22821getLambda$1474865976$ui(), 0.0f, gp0Var, 14183424, 289);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(11);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorEditModePreview$lambda$0$0(Language language) {
        language.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorEditModePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LanguageSelectorEditModePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LanguageSelectorEmptyStatePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-41936306);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<Language> allLanguages = Language.INSTANCE.getAllLanguages();
            EmptyList emptyList = EmptyList.f27311d;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new ch2(19);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            ComposableSingletons$LanguageSelectorComposableKt composableSingletons$LanguageSelectorComposableKt = ComposableSingletons$LanguageSelectorComposableKt.INSTANCE;
            m22827LanguageSelectorComposableeKw1uXw(null, allLanguages, emptyList, false, function1, null, composableSingletons$LanguageSelectorComposableKt.m22823getLambda$332390432$ui(), composableSingletons$LanguageSelectorComposableKt.getLambda$2020398399$ui(), 0.0f, gp0Var, 14183808, 289);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(10);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorEmptyStatePreview$lambda$0$0(Language language) {
        language.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorEmptyStatePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LanguageSelectorEmptyStatePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LanguageSelectorViewModePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1611493426);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<Language> allLanguages = Language.INSTANCE.getAllLanguages();
            List m14801j = C3246b.m14801j(new Language("en", "English"), new Language("es", "Spanish"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new ch2(23);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            ComposableSingletons$LanguageSelectorComposableKt composableSingletons$LanguageSelectorComposableKt = ComposableSingletons$LanguageSelectorComposableKt.INSTANCE;
            m22827LanguageSelectorComposableeKw1uXw(null, allLanguages, m14801j, false, function1, null, composableSingletons$LanguageSelectorComposableKt.getLambda$1539682884$ui(), composableSingletons$LanguageSelectorComposableKt.m22822getLambda$1675742365$ui(), 0.0f, gp0Var, 14183424, 289);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(12);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorViewModePreview$lambda$0$0(Language language) {
        language.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectorViewModePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LanguageSelectorViewModePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [gp0, java.lang.Object, yo0] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14, types: [u52] */
    /* JADX WARN: Type inference failed for: r7v12, types: [u52] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [g53, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    private static final void SelectedLanguageContent(List<Language> list, Function1<? super Language, Unit> function1, u52 u52Var, u52 u52Var2, yo0 yo0Var, int i) {
        u52 u52Var3;
        u52 u52Var4;
        gp0 gp0Var;
        xu3 xu3Var;
        int i2;
        ?? r2;
        float f;
        ?? r10;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1793249312);
        int i3 = (i & 6) == 0 ? ((i & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(u52Var) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var2.m11836h(u52Var2) ? 2048 : 1024;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            yd5 m19690P = u26.m19690P(gp0Var2);
            FillElement fillElement = AbstractC0119b.f2069c;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, fillElement);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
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
            xu3 xu3Var2 = xu3.f42743d;
            int i4 = i3;
            av3 m626e = AbstractC0119b.m626e(xu3Var2, 1.0f);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            av3 m19692R = u26.m19692R(ModifierExtensionKt.m22761verticalScrollbar1gnV_Wk$default(columnScopeInstance.m621c(m626e, 1.0f, true), m19690P, 0L, 0.0f, 6, null), m19690P, true, true);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(m19692R, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 0.0f, dpSize.m22715getSmallD9Ej5fM(), 5);
            ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM()), g26.f18687U, gp0Var2, 48);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18211U);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a2, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function12);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            if (list.isEmpty()) {
                gp0Var2.m11831e0(1540086663);
                i2 = i4;
                xu3Var = xu3Var2;
                f = 1.0f;
                r2 = 0;
                h76.m12055d(xe4.m20884w(gp0Var2, C1966R.string.language_selector_empty_state), qa7.m18208R(xu3Var2, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22706getExtraLargeD9Ej5fM()), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getFadedDefaultTextStyle(), gp0Var2, 0, 0, 131068);
                gp0 gp0Var3 = gp0Var2;
                gp0Var3.m11854q(false);
                r10 = gp0Var3;
            } else {
                xu3Var = xu3Var2;
                i2 = i4;
                r2 = 0;
                f = 1.0f;
                gp0Var2.m11831e0(1540353294);
                gp0Var2.m11854q(false);
                r10 = gp0Var2;
            }
            r10.m11831e0(188237514);
            for (Language language : list) {
                r10.m11827c0(-799074625, language.getCode());
                av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(xu3Var, f), DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2);
                String displayName = language.getDisplayName();
                boolean m11836h = r10.m11836h(language) | ((i2 & 112) == 32 ? true : r2);
                ?? m11815Q = r10.m11815Q();
                if (m11836h || m11815Q == xo0.f42596a) {
                    m11815Q = new g53(r2);
                    m11815Q.f18778e = function1;
                    m11815Q.f18779i = language;
                    VarHandle.storeStoreFence();
                    r10.m11851o0(m11815Q);
                }
                SelectableComponentsKt.PrimarySelectorSelection(m18209S, displayName, null, false, (Function0) m11815Q, r10, 0, 12);
                r10.m11854q(r2);
            }
            r10.m11854q(r2);
            ?? r7 = u52Var;
            r7.invoke(columnScopeInstance, r10, Integer.valueOf(((i2 >> 3) & 112) | 6));
            r10.m11854q(true);
            av3 m642u = AbstractC0119b.m642u(AbstractC0119b.m626e(xu3Var, f), g26.f18685S, true);
            qn3 m20769d = x40.m20769d(g26.f18716v, r2);
            int hashCode3 = Long.hashCode(r10.f19555T);
            gj4 m11844l3 = r10.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(r10, m642u);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            r10.m11839i0();
            if (r10.f19554S) {
                r10.m11842k(function02);
            } else {
                r10.m11857r0();
            }
            ha4.m12129z(r10, m20769d, C0370d.f4412g);
            ha4.m12129z(r10, m11844l3, C0370d.f4411f);
            ha4.m12122s(r10, Integer.valueOf(hashCode3), C0370d.f4415j);
            ha4.m12126w(r10, C0370d.f4416k);
            ha4.m12129z(r10, m1010d3, C0370d.f4409d);
            ?? r4 = u52Var2;
            r4.invoke(b50.f7459a, r10, Integer.valueOf(((i2 >> 6) & 112) | 6));
            r10.m11854q(true);
            r10.m11854q(true);
            u52Var4 = r4;
            u52Var3 = r7;
            gp0Var = r10;
        } else {
            u52Var3 = u52Var;
            u52Var4 = u52Var2;
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(5);
            c3504oa.f33176v = list;
            c3504oa.f33177w = function1;
            c3504oa.f33172A = u52Var3;
            c3504oa.f33174e = u52Var4;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectedLanguageContent$lambda$0$0$0$0$0(Function1 function1, Language language) {
        function1.invoke(language);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectedLanguageContent$lambda$1(List list, Function1 function1, u52 u52Var, u52 u52Var2, int i, yo0 yo0Var, int i2) {
        SelectedLanguageContent(list, function1, u52Var, u52Var2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/composable/LegacyPlanPillKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import com.wispr.design.DpSize;
import com.wispr.payment.repository.PlanState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import p000.ec4;
import p000.gp0;
import p000.lb3;
import p000.nf4;
import p000.t05;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14736d2 = {"Lcom/wispr/payment/repository/PlanState;", "planState", "legacyPlanState", "Lbf1;", "spacing", "", "LegacyPlanPill-6a0pyJM", "(Lcom/wispr/payment/repository/PlanState;Lcom/wispr/payment/repository/PlanState;FLyo0;II)V", "LegacyPlanPill", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LegacyPlanPillKt {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if ((r12 & 4) != 0) goto L39;
     */
    /* renamed from: LegacyPlanPill-6a0pyJM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22828LegacyPlanPill6a0pyJM(PlanState planState, PlanState planState2, float f, yo0 yo0Var, int i, int i2) {
        int i3;
        PlanState planState3;
        planState.getClass();
        planState2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1416339455);
        int i4 = 2;
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(planState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(planState2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && gp0Var.m11826c(f)) ? y13.f42929j : 128;
        }
        int i5 = 0;
        int i6 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                if ((i2 & 4) != 0) {
                    f = DpSize.INSTANCE.m22712getMediumD9Ej5fM();
                    i3 &= -897;
                }
                gp0Var.m11856r();
                if (!PlanHeaderVisibility.INSTANCE.showsLegacy(planState, planState2)) {
                    t05 m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                        lb3 lb3Var = new lb3(i5);
                        lb3Var.f30058e = planState;
                        lb3Var.f30059i = planState2;
                        lb3Var.f30060v = f;
                        lb3Var.f30061w = i;
                        lb3Var.f30056A = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = lb3Var;
                        return;
                    }
                    return;
                }
                if (!PlanLabelVisibility.INSTANCE.shows(planState2)) {
                    t05 m11860u2 = gp0Var.m11860u();
                    if (m11860u2 != null) {
                        lb3 lb3Var2 = new lb3(i6);
                        lb3Var2.f30058e = planState;
                        lb3Var2.f30059i = planState2;
                        lb3Var2.f30060v = f;
                        lb3Var2.f30061w = i;
                        lb3Var2.f30056A = i2;
                        VarHandle.storeStoreFence();
                        m11860u2.f38135d = lb3Var2;
                        return;
                    }
                    return;
                }
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3.f42743d, f));
                planState3 = planState2;
                AccountPlanLabelComposableKt.AccountPlanLabelComposable(planState3, null, null, gp0Var, (i3 >> 3) & 14, 6);
            } else {
                gp0Var.m11820Y();
            }
        } else {
            planState3 = planState2;
            gp0Var.m11820Y();
        }
        t05 m11860u3 = gp0Var.m11860u();
        if (m11860u3 != null) {
            lb3 lb3Var3 = new lb3(i4);
            lb3Var3.f30058e = planState;
            lb3Var3.f30059i = planState3;
            lb3Var3.f30060v = f;
            lb3Var3.f30061w = i;
            lb3Var3.f30056A = i2;
            VarHandle.storeStoreFence();
            m11860u3.f38135d = lb3Var3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegacyPlanPill_6a0pyJM$lambda$0(PlanState planState, PlanState planState2, float f, int i, int i2, yo0 yo0Var, int i3) {
        m22828LegacyPlanPill6a0pyJM(planState, planState2, f, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegacyPlanPill_6a0pyJM$lambda$1(PlanState planState, PlanState planState2, float f, int i, int i2, yo0 yo0Var, int i3) {
        m22828LegacyPlanPill6a0pyJM(planState, planState2, f, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LegacyPlanPill_6a0pyJM$lambda$2(PlanState planState, PlanState planState2, float f, int i, int i2, yo0 yo0Var, int i3) {
        m22828LegacyPlanPill6a0pyJM(planState, planState2, f, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/composable/ListScreenComponentsKt$SwipeableListContent$2$1.java =====
package com.wispr.p010ui.composable;

import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.composable.ListScreenComponentsKt$SwipeableListContent$2$1", m19201f = "ListScreenComponents.kt", m19202l = {264}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ListScreenComponentsKt$SwipeableListContent$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14036d;

    /* renamed from: e */
    public final /* synthetic */ List f14037e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14038i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListScreenComponentsKt$SwipeableListContent$2$1(List list, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14037e = list;
        this.f14038i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ListScreenComponentsKt$SwipeableListContent$2$1(this.f14037e, this.f14038i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ListScreenComponentsKt$SwipeableListContent$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean SwipeableListContent$lambda$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14036d;
        uy3 uy3Var = this.f14038i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SwipeableListContent$lambda$2 = ListScreenComponentsKt.SwipeableListContent$lambda$2(uy3Var);
            if (SwipeableListContent$lambda$2 || this.f14037e.isEmpty()) {
                return Unit.f27308a;
            }
            this.f14036d = 1;
            if (DelayKt.m15300b(250L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        ListScreenComponentsKt.SwipeableListContent$lambda$3(uy3Var, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/composable/ListScreenComponentsKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.animation.AbstractC0069k;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.extension.BrushExtensionKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C0006a5;
import p000.C3203jn;
import p000.C3443mq;
import p000.C3485nt;
import p000.C3581q4;
import p000.C3793vf;
import p000.C3829we;
import p000.C3882xt;
import p000.a36;
import p000.av3;
import p000.b44;
import p000.b85;
import p000.c81;
import p000.c86;
import p000.dz0;
import p000.e95;
import p000.ec4;
import p000.ef3;
import p000.ek5;
import p000.en2;
import p000.f95;
import p000.fc5;
import p000.ff3;
import p000.g26;
import p000.gf3;
import p000.gi4;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hf3;
import p000.i13;
import p000.ic5;
import p000.if3;
import p000.j06;
import p000.ja3;
import p000.jc1;
import p000.jf3;
import p000.kl2;
import p000.ll2;
import p000.ls4;
import p000.mh4;
import p000.mu5;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o95;
import p000.ol0;
import p000.pq5;
import p000.q93;
import p000.qa3;
import p000.qa4;
import p000.qa7;
import p000.qj2;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.sa3;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u73;
import p000.uc0;
import p000.um6;
import p000.uy3;
import p000.v10;
import p000.v52;
import p000.vo0;
import p000.vy4;
import p000.w52;
import p000.wd3;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000h\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001aC\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a[\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a¡\u0001\u0010&\u001a\u00020\u0002\"\b\b\u0000\u0010\u001c*\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001b0\u001f2\b\b\u0002\u0010!\u001a\u00020\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u001f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\"2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a9\u0010,\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020(2\u001e\u0010%\u001a\u001a\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020*H\u0007¢\u0006\u0004\b,\u0010-\"\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00067²\u0006\u0012\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\nX\u008a\u0084\u0002²\u0006\u0012\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u0002038\nX\u008a\u0084\u0002²\u0006\u000e\u00105\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\f\u00106\u001a\u00020+8\nX\u008a\u0084\u0002"}, m14736d2 = {"", "message", "", "CenteredMessage", "(Ljava/lang/String;Lyo0;I)V", "Lkotlin/Function0;", "onRetry", "retryText", "ListErrorState", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lyo0;I)V", "confirmText", "dismissText", "onDismiss", "onConfirmDelete", "DeleteConfirmDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "Lav3;", "modifier", "Lek5;", "shape", "onEdit", "onDelete", "deleteContentDescription", "editContentDescription", "content", "SwipeToDismissListItem", "(Lav3;Lek5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lyo0;II)V", "", "T", "", "items", "Lkotlin/Function1;", "itemKey", "contentType", "", "enableFadingEdge", "Lkotlin/Function2;", "itemContent", "SwipeableListContent", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;ZLv52;Lyo0;II)V", "", "count", "Lkotlin/Function3;", "", "ShimmerLoadingState", "(ILw52;Lyo0;II)V", "Lbf1;", "listEndFabClearance", "F", "currentOnEdit", "currentOnDelete", "Lwk0;", "backgroundColor", "enableItemAnimations", "alpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ListScreenComponentsKt {
    private static final float listEndFabClearance;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SwipeToDismissBoxValue.values().length];
            try {
                SwipeToDismissBoxValue swipeToDismissBoxValue = SwipeToDismissBoxValue.f3273d;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                SwipeToDismissBoxValue swipeToDismissBoxValue2 = SwipeToDismissBoxValue.f3273d;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                SwipeToDismissBoxValue swipeToDismissBoxValue3 = SwipeToDismissBoxValue.f3273d;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        DpSize dpSize = DpSize.INSTANCE;
        listEndFabClearance = dpSize.m22712getMediumD9Ej5fM() + dpSize.m22709getHugeD9Ej5fM();
    }

    public static final void CenteredMessage(String str, yo0 yo0Var, int i) {
        int i2;
        int i3;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1151452157);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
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
            h76.m12055d(str, qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, i2 & 14, 0, 130040);
            gp0Var = gp0Var;
            i3 = 1;
            gp0Var.m11854q(true);
        } else {
            i3 = 1;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C0006a5 c0006a5 = new C0006a5(i3);
            c0006a5.f147e = str;
            c0006a5.f148i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c0006a5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CenteredMessage$lambda$1(String str, int i, yo0 yo0Var, int i2) {
        CenteredMessage(str, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void DeleteConfirmDialog(String str, String str2, String str3, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-862950485);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11832f(str3) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var2.m11836h(function02) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i4 = 0;
        int i5 = 1;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 9363) != 9362)) {
            long j = wk0.f41513f;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            hf3 hf3Var = new hf3(i4);
            hf3Var.f20516e = function02;
            hf3Var.f20517i = str2;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1209764339, hf3Var, gp0Var2);
            hf3 hf3Var2 = new hf3(i5);
            hf3Var2.f20516e = function0;
            hf3Var2.f20517i = str3;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(-1188223499, hf3Var2, gp0Var2);
            C3581q4 c3581q4 = new C3581q4(3);
            c3581q4.f35182e = str;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            i3 = 4;
            nx3.m17245a(function0, m12497E, null, m12497E2, null, null, i13.m12497E(1657245688, c3581q4, gp0Var2), m10457b, j, 0L, 0L, 0L, null, gp0Var, ((i2 >> 9) & 14) | 102239280, 15924);
        } else {
            gp0Var = gp0Var2;
            i3 = 4;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3443mq c3443mq = new C3443mq(i3);
            c3443mq.f31449i = str;
            c3443mq.f31450v = str2;
            c3443mq.f31451w = str3;
            c3443mq.f31445A = function0;
            c3443mq.f31446B = function02;
            c3443mq.f31448e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3443mq;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConfirmDialog$lambda$0(Function0 function0, String str, yo0 yo0Var, int i) {
        int i2 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ef3 ef3Var = new ef3(i2);
            ef3Var.f16953e = str;
            VarHandle.storeStoreFence();
            AbstractC0242b.m855i(function0, null, false, null, null, null, i13.m12497E(-203771024, ef3Var, gp0Var), gp0Var, WordLimitSheetLaunch.FLAGS, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConfirmDialog$lambda$0$0(String str, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(str, null, ColorKt.getDeleteActionColor(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConfirmDialog$lambda$1(Function0 function0, String str, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ef3 ef3Var = new ef3(i2);
            ef3Var.f16953e = str;
            VarHandle.storeStoreFence();
            AbstractC0242b.m855i(function0, null, false, null, null, null, i13.m12497E(1693208434, ef3Var, gp0Var), gp0Var, WordLimitSheetLaunch.FLAGS, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConfirmDialog$lambda$1$0(String str, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(str, null, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConfirmDialog$lambda$2(String str, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getTranscriptBodyStyle(), ColorKt.getNeutral800(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeleteConfirmDialog$lambda$3(String str, String str2, String str3, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        DeleteConfirmDialog(str, str2, str3, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void ListErrorState(String str, Function0<Unit> function0, String str2, yo0 yo0Var, int i) {
        int i2;
        String str3;
        Function0<Unit> function02;
        String str4;
        str.getClass();
        function0.getClass();
        str2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1243440822);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11832f(str2) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(fillElement, dpSize.m22706getExtraLargeD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var, 54);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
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
            h76.m12055d(str, null, ColorKt.getNeutral500(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, i2 & 14, 0, 130042);
            str3 = str;
            gp0Var = gp0Var;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3.f42743d, dpSize.m22712getMediumD9Ej5fM()));
            ef3 ef3Var = new ef3(1);
            str4 = str2;
            ef3Var.f16953e = str4;
            VarHandle.storeStoreFence();
            function02 = function0;
            AbstractC0242b.m855i(function02, null, false, null, null, null, i13.m12497E(1615703715, ef3Var, gp0Var), gp0Var, ((i2 >> 3) & 14) | WordLimitSheetLaunch.FLAGS, 510);
            gp0Var.m11854q(true);
        } else {
            str3 = str;
            function02 = function0;
            str4 = str2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(12);
            c3793vf.f40340v = str3;
            c3793vf.f40341w = function02;
            c3793vf.f40338e = str4;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListErrorState$lambda$0$0(String str, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(str, null, ColorKt.getPrimary800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, 0, 0, 131066);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListErrorState$lambda$1(String str, Function0 function0, String str2, int i, yo0 yo0Var, int i2) {
        ListErrorState(str, function0, str2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [gp0, java.lang.Object, yo0] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Object, r52, w52] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    public static final void ShimmerLoadingState(int i, w52 w52Var, yo0 yo0Var, int i2, int i3) {
        int i4;
        int i5;
        ?? r2;
        int i6;
        int i7;
        boolean z;
        w52Var.getClass();
        ?? r12 = (gp0) yo0Var;
        r12.m11835g0(-660730150);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i5 = i2 | 6;
            i4 = i;
        } else if ((i2 & 6) == 0) {
            i4 = i;
            i5 = (r12.m11828d(i4) ? 4 : 2) | i2;
        } else {
            i4 = i;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= r12.m11836h(w52Var) ? 32 : 16;
        }
        int i9 = i5;
        boolean z2 = false;
        if (r12.m11817V(i9 & 1, (i9 & 19) != 18)) {
            int i10 = i8 != 0 ? 3 : i4;
            int i11 = 1;
            en2 m20308f = vy4.m20308f(vy4.m20326x(r12), 0.3f, 1.0f, zx6.m21702H(zx6.m21727d0(800, 0, null, 6), RepeatMode.f1155e, 4), r12, 29112);
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(fillElement, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, r12, 0);
            int hashCode = Long.hashCode(r12.f19555T);
            gj4 m11844l = r12.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(r12, m18209S);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            r12.m11839i0();
            if (r12.f19554S) {
                r12.m11842k(function0);
            } else {
                r12.m11857r0();
            }
            ha4.m12129z(r12, m17638a, C0370d.f4412g);
            ha4.m12129z(r12, m11844l, C0370d.f4411f);
            ha4.m12122s(r12, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(r12, C0370d.f4416k);
            ha4.m12129z(r12, m1010d, C0370d.f4409d);
            nf4.m16947b(r12, AbstractC0119b.m628g(xu3.f42743d, dpSize.m22715getSmallD9Ej5fM()));
            r12.m11831e0(-1906100353);
            int i12 = 0;
            while (i12 < i10) {
                int i13 = i10;
                int i14 = i11;
                w52Var.invoke(Integer.valueOf(i12), Float.valueOf(ShimmerLoadingState$lambda$0(m20308f)), i10 == i11 ? ThemeKt.getDefaultLargeRoundedCornerShape() : i12 == 0 ? ThemeKt.getTopRoundedShape() : i12 == i10 + (-1) ? ThemeKt.getBottomRoundedShape() : np3.f32564O, r12, Integer.valueOf((i9 << 6) & 7168));
                if (i12 < i13 - 1) {
                    r12.m11831e0(1634761760);
                    z = z2;
                    i6 = i12;
                    i7 = i14;
                    zx6.m21720a(null, DpSize.INSTANCE.m22708getHairlineD9Ej5fM(), ColorKt.getNeutral300(), r12, 0, 1);
                    r12.m11854q(z);
                } else {
                    i6 = i12;
                    i7 = i14;
                    z = z2;
                    r12.m11831e0(1634839074);
                    r12.m11854q(z);
                }
                i12 = i6 + 1;
                z2 = z;
                i11 = i7;
                i10 = i13;
            }
            int i15 = i10;
            ?? r1 = i11;
            boolean z3 = z2;
            r12.m11854q(z3);
            r12.m11854q(r1);
            i4 = i15;
            r2 = z3;
        } else {
            r2 = 0;
            r12.m11820Y();
        }
        t05 m11860u = r12.m11860u();
        if (m11860u != null) {
            ff3 ff3Var = new ff3(r2);
            ff3Var.f18038e = i4;
            ff3Var.f18041w = w52Var;
            ff3Var.f18039i = i2;
            ff3Var.f18040v = i3;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ff3Var;
        }
    }

    private static final float ShimmerLoadingState$lambda$0(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShimmerLoadingState$lambda$2(int i, w52 w52Var, int i2, int i3, yo0 yo0Var, int i4) {
        ShimmerLoadingState(i, w52Var, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    public static final void SwipeToDismissListItem(av3 av3Var, ek5 ek5Var, Function0<Unit> function0, Function0<Unit> function02, String str, String str2, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        int i4;
        av3 av3Var3;
        int i5;
        Object obj;
        ek5Var.getClass();
        function0.getClass();
        function02.getClass();
        str.getClass();
        str2.getClass();
        function2.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1519228000);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11832f(ek5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var2.m11832f(str) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var2.m11832f(str2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i3 |= gp0Var2.m11836h(function2) ? 1048576 : 524288;
        }
        if (gp0Var2.m11817V(i3 & 1, (599187 & i3) != 599186)) {
            av3 av3Var4 = i6 != 0 ? xu3.f42743d : av3Var2;
            uy3 m989k = AbstractC0302h.m989k(function0, gp0Var2);
            uy3 m989k2 = AbstractC0302h.m989k(function02, gp0Var2);
            boolean m11832f = gp0Var2.m11832f(m989k2) | gp0Var2.m11832f(m989k);
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj2 = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                jc1 jc1Var = new jc1(1);
                jc1Var.f25657e = m989k2;
                jc1Var.f25658i = m989k;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(jc1Var);
                obj2 = jc1Var;
            }
            Function1 function1 = (Function1) obj2;
            SwipeToDismissBoxValue swipeToDismissBoxValue = SwipeToDismissBoxValue.f3275i;
            gp0Var2.m11831e0(-485754360);
            mu5 mu5Var = AbstractC0421m.f4870h;
            c81 c81Var = (c81) gp0Var2.m11840j(mu5Var);
            boolean m11832f2 = gp0Var2.m11832f(c81Var);
            av3 av3Var5 = av3Var4;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11832f2 || m11815Q2 == tf6Var) {
                i5 = i3;
                b44 b44Var = new b44(21);
                b44Var.f7449e = c81Var;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(b44Var);
                obj = b44Var;
            } else {
                i5 = i3;
                obj = m11815Q2;
            }
            Function1 function12 = (Function1) obj;
            gp0Var2.m11854q(false);
            c81 c81Var2 = (c81) gp0Var2.m11840j(mu5Var);
            Object[] objArr = new Object[0];
            ic5 ic5Var = new ic5(18);
            b85 b85Var = new b85(4);
            b85Var.f7518e = c81Var2;
            b85Var.f7520v = function1;
            b85Var.f7519i = function12;
            VarHandle.storeStoreFence();
            ls4 m10490a = fc5.m10490a(ic5Var, b85Var);
            boolean m11828d = gp0Var2.m11828d(2) | gp0Var2.m11832f(c81Var2) | gp0Var2.m11832f(function1) | gp0Var2.m11832f(function12);
            Object m11815Q3 = gp0Var2.m11815Q();
            Object obj3 = m11815Q3;
            if (m11828d || m11815Q3 == tf6Var) {
                C3203jn c3203jn = new C3203jn(13);
                c3203jn.f25945w = swipeToDismissBoxValue;
                c3203jn.f25942e = c81Var2;
                c3203jn.f25944v = function1;
                c3203jn.f25943i = function12;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3203jn);
                obj3 = c3203jn;
            }
            j06 j06Var = (j06) qa4.m18190u(objArr, m10490a, (Function0) obj3, gp0Var2, 0);
            q93 q93Var = new q93(3);
            q93Var.f35326e = j06Var;
            q93Var.f35327i = ek5Var;
            q93Var.f35328v = str;
            q93Var.f35329w = str2;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-965674238, q93Var, gp0Var2);
            uc0 uc0Var = new uc0(8);
            uc0Var.f39393e = function2;
            VarHandle.storeStoreFence();
            av3Var3 = av3Var5;
            gp0Var = gp0Var2;
            i4 = 4;
            AbstractC0242b.m854h(j06Var, m12497E, av3Var3, false, false, false, null, i13.m12497E(-715107652, uc0Var, gp0Var2), gp0Var, 12582968 | ((i5 << 6) & 896));
        } else {
            gp0Var = gp0Var2;
            i4 = 4;
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3882xt c3882xt = new C3882xt(i4);
            c3882xt.f42697e = av3Var3;
            c3882xt.f42699v = ek5Var;
            c3882xt.f42700w = function0;
            c3882xt.f42691A = function02;
            c3882xt.f42698i = str;
            c3882xt.f42692B = str2;
            c3882xt.f42695N = function2;
            c3882xt.f42693L = i;
            c3882xt.f42694M = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3882xt;
        }
    }

    private static final Function0<Unit> SwipeToDismissListItem$lambda$0(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    private static final Function0<Unit> SwipeToDismissListItem$lambda$1(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SwipeToDismissListItem$lambda$2$0(zt5 zt5Var, zt5 zt5Var2, SwipeToDismissBoxValue swipeToDismissBoxValue) {
        swipeToDismissBoxValue.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[swipeToDismissBoxValue.ordinal()];
        if (i == 1) {
            SwipeToDismissListItem$lambda$1(zt5Var).invoke();
            return false;
        }
        if (i == 2) {
            SwipeToDismissListItem$lambda$0(zt5Var2).invoke();
            return false;
        }
        if (i == 3) {
            return false;
        }
        ra0.m18540d();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToDismissListItem$lambda$3(j06 j06Var, ek5 ek5Var, String str, String str2, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            SwipeToDismissBoxValue m14037a = j06Var.m14037a();
            int ordinal = m14037a.ordinal();
            zt5 m449a = AbstractC0069k.m449a(ordinal != 0 ? ordinal != 1 ? wk0.f41519l : ColorKt.getDeleteActionColor() : ColorKt.getPrimary800(), null, "swipe_bg", gp0Var, 384, 10);
            int ordinal2 = m14037a.ordinal();
            v10 v10Var = ordinal2 != 0 ? ordinal2 != 1 ? g26.f18678L : g26.f18679M : g26.f18675B;
            av3 m17272q = nx3.m17272q(nx3.m17278w(AbstractC0119b.f2069c, ek5Var), SwipeToDismissListItem$lambda$3$0(m449a), np3.f32564O);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m17272q, dpSize.m22710getLargeD9Ej5fM(), 0.0f, 2);
            qn3 m20769d = x40.m20769d(v10Var, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18209S);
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
            int ordinal3 = m14037a.ordinal();
            xu3 xu3Var = xu3.f42743d;
            if (ordinal3 == 0) {
                gp0Var.m11831e0(-2116408107);
                ll2 ll2Var = dz0.f16433r;
                if (ll2Var == null) {
                    kl2 kl2Var = new kl2("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    EmptyList emptyList = um6.f39695a;
                    pq5 pq5Var = new pq5(wk0.f41509b);
                    mh4 mh4Var = new mh4(0);
                    ArrayList arrayList = mh4Var.f31328a;
                    mh4Var.m16607p(3.0f, 17.25f);
                    arrayList.add(new gi4(21.0f));
                    mh4Var.m16604m(3.75f);
                    mh4Var.m16605n(17.81f, 9.94f);
                    mh4Var.m16606o(-3.75f, -3.75f);
                    mh4Var.m16605n(3.0f, 17.25f);
                    mh4Var.m16597f();
                    mh4Var.m16607p(20.71f, 7.04f);
                    mh4Var.m16599h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                    mh4Var.m16606o(-2.34f, -2.34f);
                    mh4Var.m16599h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                    mh4Var.m16606o(-1.83f, 1.83f);
                    mh4Var.m16606o(3.75f, 3.75f);
                    mh4Var.m16606o(1.83f, -1.83f);
                    mh4Var.m16597f();
                    kl2Var.m14700a(arrayList, 0, "", pq5Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                    ll2Var = kl2Var.m14701d();
                    dz0.f16433r = ll2Var;
                }
                qj2.m18300a(ll2Var, str2, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), wk0.f41513f, gp0Var, 3072, 0);
                gp0Var.m11854q(false);
            } else if (ordinal3 != 1) {
                gp0Var.m11831e0(-2116128456);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-2116740892);
                qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_delete, gp0Var, 0), str, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), wk0.f41513f, gp0Var, 3080, 0);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    private static final long SwipeToDismissListItem$lambda$3$0(zt5 zt5Var) {
        return ((wk0) zt5Var.getValue()).f41522a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToDismissListItem$lambda$4(Function2 function2, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            function2.invoke(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeToDismissListItem$lambda$5(av3 av3Var, ek5 ek5Var, Function0 function0, Function0 function02, String str, String str2, Function2 function2, int i, int i2, yo0 yo0Var, int i3) {
        SwipeToDismissListItem(av3Var, ek5Var, function0, function02, str, str2, function2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void SwipeableListContent(List<? extends T> list, Function1<? super T, ? extends Object> function1, String str, Function1<? super T, Unit> function12, Function1<? super T, Unit> function13, String str2, String str3, boolean z, v52 v52Var, yo0 yo0Var, int i, int i2) {
        String str4;
        int i3;
        boolean z2;
        gp0 gp0Var;
        t05 m11860u;
        Object obj;
        v52 v52Var2 = v52Var;
        list.getClass();
        function1.getClass();
        function12.getClass();
        function13.getClass();
        str2.getClass();
        str3.getClass();
        v52Var2.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-923399265);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= gp0Var2.m11836h(function1) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            str4 = str;
            i4 |= gp0Var2.m11832f(str4) ? y13.f42929j : 128;
            if ((i & 3072) == 0) {
                i4 |= gp0Var2.m11836h(function12) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i4 |= gp0Var2.m11836h(function13) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            }
            if ((196608 & i) == 0) {
                i4 |= gp0Var2.m11832f(str2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            }
            if ((1572864 & i) == 0) {
                i4 |= gp0Var2.m11832f(str3) ? 1048576 : 524288;
            }
            i3 = i2 & 128;
            if (i3 == 0) {
                i4 |= 12582912;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 12582912) == 0) {
                    i4 |= gp0Var2.m11834g(z2) ? 8388608 : 4194304;
                }
            }
            if ((i & 100663296) == 0) {
                i4 |= gp0Var2.m11836h(v52Var2) ? 67108864 : 33554432;
            }
            if (gp0Var2.m11817V(i4 & 1, (i4 & 38347923) == 38347922)) {
                gp0Var = gp0Var2;
                gp0Var.m11820Y();
            } else {
                String str5 = i5 != 0 ? "list_item" : str4;
                boolean z3 = i3 != 0 ? false : z2;
                boolean z4 = (i4 & 14) == 4 || ((i4 & 8) != 0 && gp0Var2.m11832f(list));
                Object m11815Q = gp0Var2.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                if (z4 || m11815Q == tf6Var) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (T t : list) {
                        if (hashSet.add(function1.invoke(t))) {
                            arrayList.add(t);
                        }
                    }
                    Pair pair = new Pair(arrayList, KotlinExtensionKt.ensureUniqueKeys(arrayList, function1, new u73(12)));
                    gp0Var2.m11851o0(pair);
                    m11815Q = pair;
                }
                Pair pair2 = (Pair) m11815Q;
                List list2 = (List) pair2.f27293d;
                List list3 = (List) pair2.f27294e;
                C0125c m18994a = sa3.m18994a(gp0Var2);
                Object[] objArr = new Object[0];
                Object m11815Q2 = gp0Var2.m11815Q();
                if (m11815Q2 == tf6Var) {
                    m11815Q2 = new wd3(16);
                    gp0Var2.m11851o0(m11815Q2);
                }
                uy3 uy3Var = (uy3) qa4.m18191v(objArr, (Function0) m11815Q2, gp0Var2);
                Integer valueOf = Integer.valueOf(list2.size());
                boolean m11832f = gp0Var2.m11832f(uy3Var) | gp0Var2.m11836h(list2);
                Object m11815Q3 = gp0Var2.m11815Q();
                if (m11832f || m11815Q3 == tf6Var) {
                    m11815Q3 = new ListScreenComponentsKt$SwipeableListContent$2$1(list2, uy3Var, null);
                    gp0Var2.m11851o0(m11815Q3);
                }
                tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q3);
                av3 av3Var = xu3.f42743d;
                if (z3) {
                    gp0Var2.m11831e0(279756881);
                    av3Var = ModifierExtensionKt.fadingEdge(av3Var, BrushExtensionKt.defaultFadingEdgeBrush(m18994a, gp0Var2, 0));
                    gp0Var2.m11854q(false);
                } else {
                    gp0Var2.m11831e0(279842379);
                    gp0Var2.m11854q(false);
                }
                av3 then = qa7.m18209S(AbstractC0119b.f2069c, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2).then(av3Var);
                boolean m11836h = gp0Var2.m11836h(list2) | gp0Var2.m11836h(list3) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | gp0Var2.m11832f(uy3Var) | ((458752 & i4) == 131072) | ((3670016 & i4) == 1048576) | ((234881024 & i4) == 67108864);
                Object m11815Q4 = gp0Var2.m11815Q();
                if (m11836h || m11815Q4 == tf6Var) {
                    gf3 gf3Var = new gf3();
                    gf3Var.f19110d = list2;
                    gf3Var.f19111e = list3;
                    gf3Var.f19112i = str5;
                    gf3Var.f19113v = str2;
                    gf3Var.f19114w = str3;
                    gf3Var.f19106A = function12;
                    gf3Var.f19107B = function13;
                    gf3Var.f19108L = uy3Var;
                    v52Var2 = v52Var;
                    gf3Var.f19109M = v52Var2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(gf3Var);
                    obj = gf3Var;
                } else {
                    v52Var2 = v52Var;
                    obj = m11815Q4;
                }
                gp0Var = gp0Var2;
                zx6.m21722b(then, m18994a, null, null, null, null, false, null, (Function1) obj, gp0Var, 0, 508);
                str4 = str5;
                z2 = z3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3485nt c3485nt = new C3485nt(3);
                c3485nt.f32669i = list;
                c3485nt.f32668e = function1;
                c3485nt.f32661B = str4;
                c3485nt.f32663M = function12;
                c3485nt.f32664N = function13;
                c3485nt.f32662L = str2;
                c3485nt.f32665O = str3;
                c3485nt.f32670v = z2;
                c3485nt.f32666P = v52Var2;
                c3485nt.f32671w = i;
                c3485nt.f32660A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3485nt;
                return;
            }
            return;
        }
        str4 = str;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i3 = i2 & 128;
        if (i3 == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if (gp0Var2.m11817V(i4 & 1, (i4 & 38347923) == 38347922)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeableListContent$lambda$0$1(Object obj) {
        obj.getClass();
        FlowLoggerKt.loge$default("SwipeableListContent", "Duplicate LazyList key slipped past upstream dedup: " + obj, (Throwable) null, 4, (Object) null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 SwipeableListContent$lambda$1$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SwipeableListContent$lambda$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SwipeableListContent$lambda$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeableListContent$lambda$5$0(final List list, List list2, final String str, final String str2, final String str3, final Function1 function1, final Function1 function12, final uy3 uy3Var, final v52 v52Var, qa3 qa3Var) {
        qa3Var.getClass();
        ComposableSingletons$ListScreenComponentsKt composableSingletons$ListScreenComponentsKt = ComposableSingletons$ListScreenComponentsKt.INSTANCE;
        ja3 ja3Var = (ja3) qa3Var;
        ja3Var.m14136Z("top_spacer", "spacer", composableSingletons$ListScreenComponentsKt.m22825getLambda$1705658134$ui());
        final C3829we c3829we = new C3829we(14);
        c3829we.f41383e = list2;
        VarHandle.storeStoreFence();
        ja3Var.m14137a0(list.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.composable.ListScreenComponentsKt$SwipeableListContent$lambda$5$0$$inlined$itemsIndexed$1
            public final Object invoke(int i) {
                return Function2.this.invoke(Integer.valueOf(i), list.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.composable.ListScreenComponentsKt$SwipeableListContent$lambda$5$0$$inlined$itemsIndexed$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return str;
            }
        }, new C0303a(true, 2039820996, new v52() { // from class: com.wispr.ui.composable.ListScreenComponentsKt$SwipeableListContent$lambda$5$0$$inlined$itemsIndexed$3
            public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                int i3;
                boolean SwipeableListContent$lambda$2;
                if ((i2 & 6) == 0) {
                    i3 = i2 | (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
                }
                int i4 = 0;
                gp0 gp0Var = (gp0) yo0Var;
                if (!gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
                    gp0Var.m11820Y();
                    return;
                }
                Object obj = list.get(i);
                gp0Var.m11831e0(265245069);
                boolean z = i == 0;
                boolean z2 = i == C3246b.m14800i(list);
                ek5 defaultLargeRoundedCornerShape = list.size() == 1 ? ThemeKt.getDefaultLargeRoundedCornerShape() : z ? ThemeKt.getTopRoundedShape() : z2 ? ThemeKt.getBottomRoundedShape() : np3.f32564O;
                boolean m11832f = gp0Var.m11832f(obj);
                Object m11815Q = gp0Var.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj2 = m11815Q;
                if (m11832f || m11815Q == tf6Var) {
                    Function1 function13 = function1;
                    jf3 jf3Var = new jf3(1);
                    jf3Var.f25734e = function13;
                    jf3Var.f25735i = obj;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(jf3Var);
                    obj2 = jf3Var;
                }
                Function0 function0 = (Function0) obj2;
                boolean m11832f2 = gp0Var.m11832f(obj);
                Object m11815Q2 = gp0Var.m11815Q();
                Object obj3 = m11815Q2;
                if (m11832f2 || m11815Q2 == tf6Var) {
                    Function1 function14 = function12;
                    jf3 jf3Var2 = new jf3(0);
                    jf3Var2.f25734e = function14;
                    jf3Var2.f25735i = obj;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(jf3Var2);
                    obj3 = jf3Var2;
                }
                Function0 function02 = (Function0) obj3;
                SwipeableListContent$lambda$2 = ListScreenComponentsKt.SwipeableListContent$lambda$2(uy3Var);
                av3 av3Var = xu3.f42743d;
                if (SwipeableListContent$lambda$2) {
                    av3Var = y73.m21176a(y73Var, av3Var, zx6.m21716W(), 5);
                }
                String str4 = str2;
                String str5 = str3;
                v52 v52Var2 = v52Var;
                if3 if3Var = new if3(i4);
                if3Var.f21535e = v52Var2;
                if3Var.f21536i = obj;
                if3Var.f21537v = defaultLargeRoundedCornerShape;
                VarHandle.storeStoreFence();
                ListScreenComponentsKt.SwipeToDismissListItem(av3Var, defaultLargeRoundedCornerShape, function0, function02, str4, str5, i13.m12497E(1350891523, if3Var, gp0Var), gp0Var, 1572864, 0);
                if (z2) {
                    gp0Var.m11831e0(266302168);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(266224854);
                    zx6.m21720a(null, DpSize.INSTANCE.m22708getHairlineD9Ej5fM(), ColorKt.getNeutral300(), gp0Var, 0, 1);
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(false);
            }

            @Override // p000.v52
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((y73) obj, ((Number) obj2).intValue(), (yo0) obj3, ((Number) obj4).intValue());
                return Unit.f27308a;
            }
        }));
        ja3Var.m14136Z("bottom_spacer", "spacer", composableSingletons$ListScreenComponentsKt.getLambda$41962515$ui());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object SwipeableListContent$lambda$5$0$0(List list, int i, Object obj) {
        obj.getClass();
        return list.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeableListContent$lambda$6(List list, Function1 function1, String str, Function1 function12, Function1 function13, String str2, String str3, boolean z, v52 v52Var, int i, int i2, yo0 yo0Var, int i3) {
        SwipeableListContent(list, function1, str, function12, function13, str2, str3, z, v52Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/composable/PlanHeaderVisibility.java =====
package com.wispr.p010ui.composable;

import com.wispr.payment.repository.PlanState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/composable/PlanHeaderVisibility;", "", "<init>", "()V", "showsMonetized", "", "planState", "Lcom/wispr/payment/repository/PlanState;", "legacyPlanState", "showsLegacy", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanHeaderVisibility {
    public static final int $stable = 0;
    public static final PlanHeaderVisibility INSTANCE = new PlanHeaderVisibility();

    private PlanHeaderVisibility() {
    }

    public final boolean showsLegacy(PlanState planState, PlanState legacyPlanState) {
        planState.getClass();
        legacyPlanState.getClass();
        PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
        return Intrinsics.m14858c(planState, planHidden) && !Intrinsics.m14858c(legacyPlanState, planHidden);
    }

    public final boolean showsMonetized(PlanState planState, PlanState legacyPlanState) {
        planState.getClass();
        legacyPlanState.getClass();
        PlanState.PlanHidden planHidden = PlanState.PlanHidden.INSTANCE;
        return !Intrinsics.m14858c(planState, planHidden) && Intrinsics.m14858c(legacyPlanState, planHidden);
    }
}

// ===== FILE: com/wispr/p010ui/composable/PlanLabelVisibility.java =====
package com.wispr.p010ui.composable;

import com.wispr.payment.repository.PlanState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\tÊ\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/composable/PlanLabelVisibility;", "", "<init>", "()V", "shows", "", "planState", "Lcom/wispr/payment/repository/PlanState;", "isFilled", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlanLabelVisibility {
    public static final int $stable = 0;
    public static final PlanLabelVisibility INSTANCE = new PlanLabelVisibility();

    private PlanLabelVisibility() {
    }

    public final boolean isFilled(PlanState.PlanLoaded planState) {
        planState.getClass();
        return planState.isEnterprise() || planState.isPro();
    }

    public final boolean shows(PlanState planState) {
        planState.getClass();
        if (planState instanceof PlanState.PlanLoaded) {
            return !((PlanState.PlanLoaded) planState).isBasic();
        }
        if (planState instanceof PlanState.PlanError) {
            return true;
        }
        if (!Intrinsics.m14858c(planState, PlanState.PlanLoading.INSTANCE) && !Intrinsics.m14858c(planState, PlanState.PlanHidden.INSTANCE)) {
            ra0.m18540d();
        }
        return false;
    }
}

// ===== FILE: com/wispr/p010ui/composable/SettingItemComposableKt.java =====
package com.wispr.p010ui.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.AbstractC3839wo;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.lf5;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.of5;
import p000.re0;
import p000.t05;
import p000.tf6;
import p000.uy3;
import p000.vo0;
import p000.vr0;
import p000.w70;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z50;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aI\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f²\u0006\u000e\u0010\u0003\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "isChecked", "", "checkedLabel", "uncheckedLabel", "Lkotlin/Function1;", "", "onCheckedChange", "SettingItemComposable", "(Lav3;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lyo0;II)V", "SettingItemPreview", "(Lyo0;I)V", "SettingItemUncheckedPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SettingItemComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SettingItemComposable(av3 av3Var, boolean z, String str, String str2, Function1<? super Boolean, Unit> function1, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        String str3;
        Function1<? super Boolean, Unit> function12;
        gp0 gp0Var;
        t05 m11860u;
        av3 av3Var3;
        String str4;
        int i4;
        str.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1905162543);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11832f(str) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                str3 = str2;
                if (gp0Var2.m11832f(str3)) {
                    i4 = 2048;
                    i3 |= i4;
                }
            } else {
                str3 = str2;
            }
            i4 = 1024;
            i3 |= i4;
        } else {
            str3 = str2;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function12 = function1;
            i3 |= gp0Var2.m11836h(function12) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                gp0 gp0Var3 = gp0Var2;
                gp0Var3.m11820Y();
                gp0Var = gp0Var3;
            } else {
                gp0Var2.m11823a0();
                int i7 = i & 1;
                xu3 xu3Var = xu3.f42743d;
                tf6 tf6Var = xo0.f42596a;
                if (i7 == 0 || gp0Var2.m11801C()) {
                    if (i5 != 0) {
                        av3Var2 = xu3Var;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        str3 = str;
                    }
                    if (i6 != 0) {
                        Object m11815Q = gp0Var2.m11815Q();
                        if (m11815Q == tf6Var) {
                            m11815Q = new lf5(12);
                            gp0Var2.m11851o0(m11815Q);
                        }
                        function12 = (Function1) m11815Q;
                    }
                } else {
                    gp0Var2.m11820Y();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                }
                av3 av3Var4 = av3Var2;
                int i8 = i3;
                String str5 = str3;
                gp0Var2.m11856r();
                Object m11815Q2 = gp0Var2.m11815Q();
                if (m11815Q2 == tf6Var) {
                    m11815Q2 = AbstractC0302h.m985g(Boolean.valueOf(z));
                    gp0Var2.m11851o0(m11815Q2);
                }
                uy3 uy3Var = (uy3) m11815Q2;
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var2, 48);
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, av3Var4);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function0);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m16404a, C0370d.f4412g);
                ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var2, C0370d.f4416k);
                ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                if (SettingItemComposable$lambda$2(uy3Var)) {
                    av3Var3 = av3Var4;
                    str4 = str;
                } else {
                    av3Var3 = av3Var4;
                    str4 = str5;
                }
                av3 av3Var5 = av3Var3;
                Function1<? super Boolean, Unit> function13 = function12;
                h76.m12055d(str4, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var2, 0, 0, 262142);
                gp0 gp0Var4 = gp0Var2;
                nf4.m16947b(gp0Var4, AbstractC0119b.m640s(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
                boolean SettingItemComposable$lambda$2 = SettingItemComposable$lambda$2(uy3Var);
                boolean z2 = (i8 & 57344) == 16384;
                Object m11815Q3 = gp0Var4.m11815Q();
                Object obj = m11815Q3;
                if (z2 || m11815Q3 == tf6Var) {
                    w70 w70Var = new w70(3);
                    w70Var.f41036e = function13;
                    w70Var.f41037i = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(w70Var);
                    obj = w70Var;
                }
                vr0.m20215b(SettingItemComposable$lambda$2, (Function1) obj, null, false, re0.m18673l(ColorKt.getPrimary800(), ColorKt.getNeutral400(), wk0.f41513f, wk0.m20551c(0.38f, ColorKt.getPrimary800()), wk0.m20551c(0.38f, ColorKt.getNeutral400()), gp0Var4), gp0Var4, 0, 44);
                gp0Var4.m11854q(true);
                function12 = function13;
                str3 = str5;
                av3Var2 = av3Var5;
                gp0Var = gp0Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                z50 z50Var = new z50(5);
                z50Var.f44062e = av3Var2;
                z50Var.f44063i = z;
                z50Var.f44060L = str;
                z50Var.f44064v = str3;
                z50Var.f44065w = function12;
                z50Var.f44058A = i;
                z50Var.f44059B = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = z50Var;
                return;
            }
            return;
        }
        function12 = function1;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemComposable$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    private static final boolean SettingItemComposable$lambda$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void SettingItemComposable$lambda$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemComposable$lambda$4$0$0(Function1 function1, uy3 uy3Var, boolean z) {
        SettingItemComposable$lambda$3(uy3Var, z);
        function1.invoke(Boolean.valueOf(z));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemComposable$lambda$5(av3 av3Var, boolean z, String str, String str2, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        SettingItemComposable(av3Var, z, str, str2, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final void SettingItemPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1282210144);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lf5(11);
                gp0Var.m11851o0(m11815Q);
            }
            SettingItemComposable(null, true, "Checked", "Unchecked", (Function1) m11815Q, gp0Var, 28080, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(19);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemPreview$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        SettingItemPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void SettingItemUncheckedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1390807396);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lf5(10);
                gp0Var.m11851o0(m11815Q);
            }
            SettingItemComposable(null, false, "Checked", "Unchecked", (Function1) m11815Q, gp0Var, 28080, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(18);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemUncheckedPreview$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingItemUncheckedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        SettingItemUncheckedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
