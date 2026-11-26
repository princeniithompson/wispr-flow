
// ===== FILE: com/wispr/design/extension/BrushExtensionKt.java =====
package com.wispr.design.extension;

import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Pair;
import p000.gp0;
import p000.r50;
import p000.s50;
import p000.t50;
import p000.tf6;
import p000.wk0;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m14736d2 = {"Landroidx/compose/foundation/lazy/c;", "listState", "Ls50;", "defaultFadingEdgeBrush", "(Landroidx/compose/foundation/lazy/c;Lyo0;I)Ls50;", "", "isOnTopOfList", "isOnBottomOfList", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class BrushExtensionKt {
    public static final s50 defaultFadingEdgeBrush(C0125c c0125c, yo0 yo0Var, int i) {
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.85f);
        Float valueOf3 = Float.valueOf(0.15f);
        Float valueOf4 = Float.valueOf(0.0f);
        c0125c.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        Object m11815Q = gp0Var.m11815Q();
        tf6 tf6Var = xo0.f42596a;
        if (m11815Q == tf6Var) {
            t50 t50Var = new t50(0);
            t50Var.f38289e = c0125c;
            VarHandle.storeStoreFence();
            m11815Q = AbstractC0302h.m983e(t50Var);
            gp0Var.m11851o0(m11815Q);
        }
        zt5 zt5Var = (zt5) m11815Q;
        Object m11815Q2 = gp0Var.m11815Q();
        if (m11815Q2 == tf6Var) {
            t50 t50Var2 = new t50(1);
            t50Var2.f38289e = c0125c;
            VarHandle.storeStoreFence();
            m11815Q2 = AbstractC0302h.m983e(t50Var2);
            gp0Var.m11851o0(m11815Q2);
        }
        zt5 zt5Var2 = (zt5) m11815Q2;
        r50 r50Var = s50.Companion;
        long j = wk0.f41519l;
        return defaultFadingEdgeBrush$lambda$1(zt5Var) ? r50.m18494b(r50Var, new Pair[]{new Pair(valueOf2, wk0.m20549a(ColorKt.getVast())), new Pair(valueOf, wk0.m20549a(j))}) : defaultFadingEdgeBrush$lambda$3(zt5Var2) ? r50.m18494b(r50Var, new Pair[]{new Pair(valueOf4, wk0.m20549a(j)), new Pair(valueOf3, wk0.m20549a(ColorKt.getVast()))}) : r50.m18494b(r50Var, new Pair[]{new Pair(valueOf4, wk0.m20549a(j)), new Pair(valueOf3, wk0.m20549a(ColorKt.getVast())), new Pair(valueOf2, wk0.m20549a(ColorKt.getVast())), new Pair(valueOf, wk0.m20549a(j))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean defaultFadingEdgeBrush$lambda$0$0(C0125c c0125c) {
        return c0125c.f2101e.f37280b.m19465k() == 0 && c0125c.f2101e.f37281c.m19465k() == 0;
    }

    private static final boolean defaultFadingEdgeBrush$lambda$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean defaultFadingEdgeBrush$lambda$2$0(C0125c c0125c) {
        return !c0125c.mo658d();
    }

    private static final boolean defaultFadingEdgeBrush$lambda$3(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }
}

// ===== FILE: com/wispr/design/extension/ModifierExtensionKt.java =====
package com.wispr.design.extension;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import p000.au0;
import p000.av3;
import p000.bv3;
import p000.h63;
import p000.lg1;
import p000.qa7;
import p000.s50;
import p000.wu1;
import p000.y02;
import p000.yd5;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14736d2 = {"Lav3;", "Ls50;", "brush", "fadingEdge", "(Lav3;Ls50;)Lav3;", "Lyd5;", "scrollState", "Lwk0;", "color", "Lbf1;", "thickness", "verticalScrollbar-1gnV_Wk", "(Lav3;Lyd5;JF)Lav3;", "verticalScrollbar", "maxWidth360dp", "(Lav3;)Lav3;", "design"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes2.dex */
public final class ModifierExtensionKt {
    public static final av3 fadingEdge(av3 av3Var, s50 s50Var) {
        av3Var.getClass();
        s50Var.getClass();
        av3 m1098d = AbstractC0329d.m1098d(av3Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 458751);
        y02 y02Var = new y02(23);
        y02Var.f42858e = s50Var;
        VarHandle.storeStoreFence();
        return qa7.m18239y(m1098d, y02Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fadingEdge$lambda$0(s50 s50Var, au0 au0Var) {
        au0Var.getClass();
        h63 h63Var = (h63) au0Var;
        h63Var.m12037a();
        lg1.m16086B0(h63Var, s50Var, 0L, 0L, 0.0f, null, 62);
        return Unit.f27308a;
    }

    public static final av3 maxWidth360dp(av3 av3Var) {
        av3Var.getClass();
        return AbstractC0119b.m626e(AbstractC0119b.m641t(av3Var, 0.0f, 360.0f, 1), 1.0f);
    }

    /* renamed from: verticalScrollbar-1gnV_Wk, reason: not valid java name */
    public static final av3 m22760verticalScrollbar1gnV_Wk(av3 av3Var, yd5 yd5Var, long j, float f) {
        av3Var.getClass();
        yd5Var.getClass();
        bv3 bv3Var = new bv3();
        bv3Var.f8196d = yd5Var;
        bv3Var.f8197e = f;
        bv3Var.f8198i = j;
        VarHandle.storeStoreFence();
        return qa7.m18239y(av3Var, bv3Var);
    }

    /* renamed from: verticalScrollbar-1gnV_Wk$default, reason: not valid java name */
    public static /* synthetic */ av3 m22761verticalScrollbar1gnV_Wk$default(av3 av3Var, yd5 yd5Var, long j, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            j = ColorKt.getIndicatorInactive();
        }
        if ((i & 4) != 0) {
            f = DimenKt.getScrollbarThickness();
        }
        return m22760verticalScrollbar1gnV_Wk(av3Var, yd5Var, j, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit verticalScrollbar_1gnV_Wk$lambda$0(yd5 yd5Var, float f, long j, au0 au0Var) {
        au0Var.getClass();
        h63 h63Var = (h63) au0Var;
        h63Var.m12037a();
        float intBitsToFloat = Float.intBitsToFloat((int) (h63Var.f20208d.mo12038b() & 4294967295L));
        float m19465k = yd5Var.f43333e.m19465k() + intBitsToFloat;
        if (yd5Var.f43333e.m19465k() <= 0 || m19465k <= 0.0f) {
            return Unit.f27308a;
        }
        float f2 = (intBitsToFloat * intBitsToFloat) / m19465k;
        float mo571k0 = h63Var.mo571k0(DimenKt.getScrollbarMinThumbHeight());
        if (f2 < mo571k0) {
            f2 = mo571k0;
        }
        if (f2 > intBitsToFloat) {
            f2 = intBitsToFloat;
        }
        float m19465k2 = (yd5Var.f43329a.m19465k() / r6.m19465k()) * (intBitsToFloat - f2);
        float mo571k02 = h63Var.mo571k0(f);
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(mo571k02) << 32);
        h63Var.mo12043i0(j, (r24 & 2) != 0 ? 0L : (Float.floatToRawIntBits((Float.intBitsToFloat((int) (r1.mo12038b() >> 32)) - mo571k02) - h63Var.mo571k0(DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM())) << 32) | (Float.floatToRawIntBits(m19465k2) & 4294967295L), floatToRawIntBits, (Float.floatToRawIntBits(r13) & 4294967295L) | (Float.floatToRawIntBits(mo571k02 / 2.0f) << 32), (r24 & 16) != 0 ? wu1.f41774a : null, (r24 & 32) != 0 ? 1.0f : 0.0f);
        return Unit.f27308a;
    }
}
