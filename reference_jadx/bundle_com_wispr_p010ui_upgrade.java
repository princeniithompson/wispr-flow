
// ===== FILE: com/wispr/p010ui/upgrade/UpgradeScreenKt.java =====
package com.wispr.p010ui.upgrade;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.compose.p001ui.platform.AbstractC0415g;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.wispr.p010ui.extension.ContextExtensionKt;
import com.wispr.p010ui.upgrade.composable.UpgradeComposableKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C3665s4;
import p000.al4;
import p000.av3;
import p000.ec4;
import p000.gp0;
import p000.nc6;
import p000.t05;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lav3;", "modifier", "", DeviceDimensionProvider.KEY_APP_VERSION, "", "UpgradeScreen", "(Lav3;Ljava/lang/String;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UpgradeScreenKt {
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r2 == p000.xo0.f42596a) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UpgradeScreen(av3 av3Var, String str, yo0 yo0Var, int i, int i2) {
        int i3;
        String str2;
        Object obj;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1037882086);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            boolean m11836h = gp0Var.m11836h(context);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11836h) {
                obj = m11815Q;
            }
            C3665s4 c3665s4 = new C3665s4(14);
            c3665s4.f37142e = context;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3665s4);
            obj = c3665s4;
            str2 = str;
            UpgradeComposableKt.UpgradeComposable(av3Var, str2, (Function0) obj, gp0Var, i3 & 126, 0);
        } else {
            str2 = str;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            al4 al4Var = new al4(3);
            al4Var.f606i = av3Var;
            al4Var.f605e = str2;
            al4Var.f607v = i;
            al4Var.f608w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = al4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeScreen$lambda$0$0(Context context) {
        ContextExtensionKt.openInBrowser(context, "https://play.google.com/store/apps/details?id=com.wispr.flowapp", new nc6(8));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeScreen$lambda$0$0$0(ActivityNotFoundException activityNotFoundException) {
        activityNotFoundException.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeScreen$lambda$1(av3 av3Var, String str, int i, int i2, yo0 yo0Var, int i3) {
        UpgradeScreen(av3Var, str, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}
