
// ===== FILE: com/wispr/p010ui/upgrade/composable/UpgradeComposableKt.java =====
package com.wispr.p010ui.upgrade.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.view.AppLogoKt;
import com.wispr.shared.SharedBuildConfig;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C3685so;
import p000.av3;
import p000.c86;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hc6;
import p000.ic6;
import p000.mx4;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.t05;
import p000.t10;
import p000.u26;
import p000.vo0;
import p000.wk0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yd5;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14736d2 = {"Lav3;", "modifier", "", DeviceDimensionProvider.KEY_APP_VERSION, "Lkotlin/Function0;", "", "onUpgradeClicked", "UpgradeComposable", "(Lav3;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "UpgradeComposablePreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UpgradeComposableKt {
    public static final void UpgradeComposable(av3 av3Var, String str, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        gp0 gp0Var;
        String str2 = str;
        str2.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-2112574711);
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
            i3 |= gp0Var2.m11832f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i6 = i3;
        if (gp0Var2.m11817V(i6 & 1, (i6 & 147) != 146)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
            yd5 m19690P = u26.m19690P(gp0Var2);
            av3 then = nx3.m17272q(av3Var3, wk0.f41513f, np3.f32564O).then(AbstractC0119b.f2069c);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m19692R = u26.m19692R(qa7.m18211U(qa7.m18209S(then, dpSize.m22706getExtraLargeD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, 0.0f, dpSize.m22710getLargeD9Ej5fM(), 7), m19690P, true, true);
            t10 t10Var = g26.f18687U;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var2, 54);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m19692R);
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
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            av3 av3Var4 = av3Var3;
            av3 m621c = columnScopeInstance.m621c(xu3Var, 2.0f, true);
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var2, 48);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m621c);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a2, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22709getHugeD9Ej5fM()));
            AppLogoKt.m22889AppLogouFdPcIQ(null, 0.0f, null, gp0Var2, 0, 7);
            xp5.m20989u(dpSize, xu3Var, gp0Var2);
            h76.m12055d("Update Required", AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 300.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getLargeTextStyle(), 0L, 0L, null, null, 0L, 0L, null, 16744447), gp0Var2, 54, 0, 131068);
            gp0Var2.m11854q(true);
            av3 m621c2 = columnScopeInstance.m621c(xu3Var, 3.0f, true);
            ql0 m17638a3 = ol0.m17638a(c3685so, t10Var, gp0Var2, 48);
            int hashCode3 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l3 = gp0Var2.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var2, m621c2);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a3, function2);
            ha4.m12129z(gp0Var2, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var2, function23, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d3, function24);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            h76.m12055d("A new version of Wispr Flow is available. Please update to continue using the app.", AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), 0L, 0L, null, null, 0L, 0L, null, 16744447), gp0Var2, 54, 0, 131068);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
            ButtonComponentsKt.m22732AuthButtonNikODws(xu3Var, false, "Update Now", 0L, 0L, 0L, 0L, null, function0, gp0Var2, ((i6 << 18) & 234881024) | 390, 250);
            xp5.m20989u(dpSize, xu3Var, gp0Var2);
            str2 = str;
            h76.m12055d("Current version: ".concat(str), AbstractC0119b.m639r(xu3Var, 0.0f, 0.0f, 320.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getSmallTextStyle(), ColorKt.getNeutral900(), 0L, null, null, 0L, 0L, null, 16744446), gp0Var2, 48, 0, 131068);
            gp0Var = gp0Var2;
            i4 = 1;
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            i4 = 1;
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            mx4 mx4Var = new mx4(i4);
            mx4Var.f31715e = av3Var2;
            mx4Var.f31716i = str2;
            mx4Var.f31717v = function0;
            mx4Var.f31718w = i;
            mx4Var.f31713A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = mx4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeComposable$lambda$1(av3 av3Var, String str, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        UpgradeComposable(av3Var, str, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void UpgradeComposablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(701058931);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            String versionName = SharedBuildConfig.INSTANCE.getVersionName();
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(14);
                gp0Var.m11851o0(m11815Q);
            }
            UpgradeComposable(null, versionName, (Function0) m11815Q, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(7);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeComposablePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        UpgradeComposablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
