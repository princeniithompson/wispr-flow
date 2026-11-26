
// ===== FILE: com/wispr/p010ui/splash/SplashScreenKt.java =====
package com.wispr.p010ui.splash;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DpSize;
import com.wispr.p010ui.view.AppLogoKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.aq5;
import p000.av3;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.np3;
import p000.nx3;
import p000.qa7;
import p000.qn3;
import p000.t05;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, m14736d2 = {"", "SplashScreen", "(Lyo0;I)V", "SplashScreenPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SplashScreenKt {
    public static final void SplashScreen(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(395124451);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 m17272q = nx3.m17272q(AbstractC0119b.f2069c, wk0.f41513f, np3.f32564O);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m17272q);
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
            DpSize dpSize = DpSize.INSTANCE;
            AppLogoKt.m22889AppLogouFdPcIQ(qa7.m18207Q(xu3.f42743d, dpSize.m22710getLargeD9Ej5fM() - dpSize.m22715getSmallD9Ej5fM()), 160.0f, f95.m10457b(80.0f), gp0Var, 48, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(3);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SplashScreen$lambda$1(int i, yo0 yo0Var, int i2) {
        SplashScreen(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SplashScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1738360669);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            SplashScreen(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(4);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SplashScreenPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        SplashScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
