
// ===== FILE: com/wispr/p010ui/bubble/composable/BubbleComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import android.graphics.BlendModeColorFilter;
import androidx.compose.animation.core.AbstractC0055b;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2256dv;
import p000.av3;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i40;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.qa7;
import p000.qn3;
import p000.si1;
import p000.t05;
import p000.te6;
import p000.tf4;
import p000.v27;
import p000.vo0;
import p000.w50;
import p000.x40;
import p000.x50;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aM\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u000f\u0010\u0017\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u000f\u0010\u0018\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0018\u0010\u0014\u001a\u000f\u0010\u0019\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0019\u0010\u0014\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 ²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "isReady", "isOffline", "showCopyButton", "isDockedRight", "Lkotlin/Function0;", "", "onCopyClick", "BubbleComposable", "(Lav3;ZZZZLkotlin/jvm/functions/Function0;Lyo0;II)V", "Lwk0;", "backgroundColor", "Le95;", "roundedCornerShape", "CopyButton-3J-VO9M", "(JLe95;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "CopyButton", "BubbleComposableOnlinePreview", "(Lyo0;I)V", "BubbleComposableOfflinePreview", "BubbleComposableIdlePreview", "BubbleComposableIdleOfflinePreview", "BubbleComposableWithCopyButtonPreview", "BubbleComposableWithCopyButtonDockedLeftPreview", "", "BUBBLE_VISIBILITY_DURATION_MS", "I", "", "bubbleAlpha", "bubbleScale", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleComposableKt {
    private static final int BUBBLE_VISIBILITY_DURATION_MS = 100;

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BubbleComposable(av3 av3Var, boolean z, boolean z2, boolean z3, boolean z4, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z5;
        int i4;
        int i5;
        Function0<Unit> function02;
        int i6;
        boolean z6;
        t05 m11860u;
        zt5 zt5Var;
        e95 e95Var;
        e30 e30Var;
        Function0<Unit> function03;
        int i7;
        Function2 function2;
        Function2 function22;
        long j;
        xu3 xu3Var;
        boolean z7;
        e95 e95Var2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1365793272);
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11834g(z2) ? y13.f42929j : 128;
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z5 = z3;
            i3 |= gp0Var.m11834g(z5) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= gp0Var.m11834g(z4) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    function02 = function0;
                    i3 |= gp0Var.m11836h(function02) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                    i6 = i3;
                    if (gp0Var.m11817V(i6 & 1, (74899 & i6) == 74898)) {
                        gp0Var.m11820Y();
                        z6 = z4;
                    } else {
                        xu3 xu3Var2 = xu3.f42743d;
                        av3 av3Var3 = i8 != 0 ? xu3Var2 : av3Var2;
                        boolean z8 = i9 != 0 ? false : z5;
                        boolean z9 = i4 != 0 ? true : z4;
                        if (i5 != 0) {
                            Object m11815Q = gp0Var.m11815Q();
                            if (m11815Q == xo0.f42596a) {
                                m11815Q = new C2256dv(24);
                                gp0Var.m11851o0(m11815Q);
                            }
                            function02 = (Function0) m11815Q;
                        }
                        boolean z10 = z || z8;
                        te6 m21727d0 = z10 ? zx6.m21727d0(100, 0, si1.f37592b, 2) : zx6.m21727d0(0, 0, null, 6);
                        xu3 xu3Var3 = xu3Var2;
                        zt5 m398b = AbstractC0055b.m398b(z10 ? 1.0f : 0.0f, m21727d0, "bubbleAlpha", gp0Var, 3072, 20);
                        zt5 m398b2 = AbstractC0055b.m398b(z10 ? 1.0f : 0.0f, m21727d0, "bubbleScale", gp0Var, 3072, 20);
                        DpSize dpSize = DpSize.INSTANCE;
                        e95 m10457b = f95.m10457b(dpSize.m22712getMediumD9Ej5fM());
                        long neutral500 = z2 ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
                        if (z2) {
                            long neutral400 = ColorKt.getNeutral400();
                            zt5Var = m398b2;
                            e95Var = m10457b;
                            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(neutral400), v27.m19943X(5));
                            e30 e30Var2 = new e30();
                            e30Var2.f43479a = blendModeColorFilter;
                            e30Var2.f16547b = neutral400;
                            e30Var2.f16548c = 5;
                            VarHandle.storeStoreFence();
                            xu3Var3 = xu3Var3;
                            e30Var = e30Var2;
                        } else {
                            zt5Var = m398b2;
                            e95Var = m10457b;
                            e30Var = null;
                        }
                        av3 av3Var4 = av3Var3;
                        av3 m644w = AbstractC0119b.m644w(AbstractC0329d.m1098d(av3Var3, BubbleComposable$lambda$2(zt5Var), BubbleComposable$lambda$2(zt5Var), BubbleComposable$lambda$1(m398b), 0.0f, 0.0f, null, 524280), null, 3);
                        n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
                        int hashCode = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l = gp0Var.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var, m644w);
                        vo0.f40536a.getClass();
                        Function0 function04 = C0370d.f4407b;
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11842k(function04);
                        } else {
                            gp0Var.m11857r0();
                        }
                        Function2 function23 = C0370d.f4412g;
                        ha4.m12129z(gp0Var, m16404a, function23);
                        Function2 function24 = C0370d.f4411f;
                        ha4.m12129z(gp0Var, m11844l, function24);
                        Integer valueOf = Integer.valueOf(hashCode);
                        e30 e30Var3 = e30Var;
                        Function2 function25 = C0370d.f4415j;
                        ha4.m12122s(gp0Var, valueOf, function25);
                        Function1 function1 = C0370d.f4416k;
                        ha4.m12126w(gp0Var, function1);
                        xu3 xu3Var4 = xu3Var3;
                        Function2 function26 = C0370d.f4409d;
                        ha4.m12129z(gp0Var, m1010d, function26);
                        if (z9 && z8) {
                            gp0Var.m11831e0(1855938219);
                            int i10 = (i6 >> 9) & 896;
                            i7 = i6;
                            function2 = function24;
                            e95 e95Var3 = e95Var;
                            j = neutral500;
                            Function0<Unit> function05 = function02;
                            function22 = function23;
                            m22819CopyButton3JVO9M(j, e95Var3, function05, gp0Var, i10);
                            function03 = function05;
                            gp0Var = gp0Var;
                            xu3Var = xu3Var4;
                            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                            z7 = false;
                            gp0Var.m11854q(false);
                            e95Var2 = e95Var3;
                        } else {
                            function03 = function02;
                            i7 = i6;
                            function2 = function24;
                            function22 = function23;
                            j = neutral500;
                            xu3Var = xu3Var4;
                            z7 = false;
                            e95Var2 = e95Var;
                            gp0Var.m11831e0(1856187118);
                            gp0Var.m11854q(false);
                        }
                        xu3 xu3Var5 = xu3Var;
                        e95 e95Var4 = e95Var2;
                        av3 m17272q = nx3.m17272q(nx3.m17278w(tf4.m19418I(xu3Var5, DimenKt.getFlowBubbleShadowElevation(), e95Var2, 0L, 0L, 24), e95Var4), j, e95Var4);
                        long j2 = j;
                        qn3 m20769d = x40.m20769d(g26.f18716v, z7);
                        int hashCode2 = Long.hashCode(gp0Var.f19555T);
                        gj4 m11844l2 = gp0Var.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17272q);
                        gp0Var.m11839i0();
                        if (gp0Var.f19554S) {
                            gp0Var.m11842k(function04);
                        } else {
                            gp0Var.m11857r0();
                        }
                        ha4.m12129z(gp0Var, m20769d, function22);
                        ha4.m12129z(gp0Var, m11844l2, function2);
                        db0.m9173w(hashCode2, gp0Var, function25, gp0Var, function1);
                        ha4.m12129z(gp0Var, m1010d2, function26);
                        gp0 gp0Var2 = gp0Var;
                        o40.m17399e(nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var, 0), "Dictate", qa7.m18207Q(AbstractC0119b.m636o(xu3Var5, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, e30Var3, gp0Var2, 56, 56);
                        gp0Var = gp0Var2;
                        gp0Var.m11854q(true);
                        if (z9 || !z8) {
                            gp0Var.m11831e0(1857190030);
                            gp0Var.m11854q(false);
                        } else {
                            gp0Var.m11831e0(1856941131);
                            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var5, dpSize.m22715getSmallD9Ej5fM()));
                            m22819CopyButton3JVO9M(j2, e95Var4, function03, gp0Var, (i7 >> 9) & 896);
                            gp0Var = gp0Var;
                            gp0Var.m11854q(false);
                        }
                        gp0Var.m11854q(true);
                        av3Var2 = av3Var4;
                        z5 = z8;
                        z6 = z9;
                        function02 = function03;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        w50 w50Var = new w50();
                        w50Var.f40995d = av3Var2;
                        w50Var.f40996e = z;
                        w50Var.f40997i = z2;
                        w50Var.f40998v = z5;
                        w50Var.f40999w = z6;
                        w50Var.f40992A = function02;
                        w50Var.f40993B = i;
                        w50Var.f40994L = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = w50Var;
                        return;
                    }
                    return;
                }
                function02 = function0;
                i6 = i3;
                if (gp0Var.m11817V(i6 & 1, (74899 & i6) == 74898)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            function02 = function0;
            i6 = i3;
            if (gp0Var.m11817V(i6 & 1, (74899 & i6) == 74898)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        z5 = z3;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        function02 = function0;
        i6 = i3;
        if (gp0Var.m11817V(i6 & 1, (74899 & i6) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final float BubbleComposable$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final float BubbleComposable$lambda$2(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposable$lambda$4(av3 av3Var, boolean z, boolean z2, boolean z3, boolean z4, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BubbleComposable(av3Var, z, z2, z3, z4, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BubbleComposableIdleOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1725393156);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleComposable(null, false, true, false, false, null, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(6);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposableIdleOfflinePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleComposableIdleOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleComposableIdlePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1626547183);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleComposable(null, false, false, false, false, null, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(8);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposableIdlePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleComposableIdlePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleComposableOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(621856912);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleComposable(null, true, true, false, false, null, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(4);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposableOfflinePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleComposableOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleComposableOnlinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-49894862);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleComposable(null, true, false, false, false, null, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(7);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposableOnlinePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleComposableOnlinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleComposableWithCopyButtonDockedLeftPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-961017825);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleComposable(null, false, false, true, false, null, gp0Var, 28080, 33);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(3);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposableWithCopyButtonDockedLeftPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleComposableWithCopyButtonDockedLeftPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleComposableWithCopyButtonPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-814325672);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleComposable(null, false, false, true, true, null, gp0Var, 28080, 33);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(5);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleComposableWithCopyButtonPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleComposableWithCopyButtonPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* renamed from: CopyButton-3J-VO9M, reason: not valid java name */
    private static final void m22819CopyButton3JVO9M(long j, e95 e95Var, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        e95 e95Var2;
        gp0 gp0Var;
        int i3;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1853411077);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11830e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11832f(e95Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 147) != 146)) {
            float flowBubbleShadowElevation = DimenKt.getFlowBubbleShadowElevation();
            xu3 xu3Var = xu3.f42743d;
            e95Var2 = e95Var;
            av3 m482d = AbstractC0074e.m482d(nx3.m17272q(nx3.m17278w(tf4.m19418I(xu3Var, flowBubbleShadowElevation, e95Var, 0L, 0L, 24), e95Var2), j, e95Var2), false, null, null, function0, 15);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m482d);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            i3 = 0;
            o40.m17399e(nf4.m16963r(C1966R.drawable.ic_copy, gp0Var2, 0), "Copy to clipboard", qa7.m18207Q(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, null, gp0Var2, 56, 120);
            gp0Var = gp0Var2;
            gp0Var.m11854q(true);
        } else {
            e95Var2 = e95Var;
            gp0Var = gp0Var2;
            i3 = 0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            x50 x50Var = new x50(i3);
            x50Var.f42068e = j;
            x50Var.f42071w = e95Var2;
            x50Var.f42069i = function0;
            x50Var.f42070v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = x50Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CopyButton_3J_VO9M$lambda$1(long j, e95 e95Var, Function0 function0, int i, yo0 yo0Var, int i2) {
        m22819CopyButton3JVO9M(j, e95Var, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubbleErrorComposableKt$BubbleErrorComposable$2$1.java =====
package com.wispr.p010ui.bubble.composable;

import android.content.Context;
import android.widget.Toast;
import com.wispr.shared.flow.FlowErrorType;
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
@sz0(m19200c = "com.wispr.ui.bubble.composable.BubbleErrorComposableKt$BubbleErrorComposable$2$1", m19201f = "BubbleErrorComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class BubbleErrorComposableKt$BubbleErrorComposable$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ FlowErrorType $errorType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BubbleErrorComposableKt$BubbleErrorComposable$2$1(FlowErrorType flowErrorType, Context context, nv0<? super BubbleErrorComposableKt$BubbleErrorComposable$2$1> nv0Var) {
        super(2, nv0Var);
        this.$errorType = flowErrorType;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new BubbleErrorComposableKt$BubbleErrorComposable$2$1(this.$errorType, this.$context, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((BubbleErrorComposableKt$BubbleErrorComposable$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        if (this.$errorType instanceof FlowErrorType.FailedToTranscribe) {
            Toast.makeText(this.$context, "Failed to transcribe. Saved in the app.", 1).show();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubbleErrorComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import android.content.Context;
import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0421m;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.component.FlowBubleActionButtonKt;
import com.wispr.shared.flow.FlowErrorType;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2256dv;
import p000.av3;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.fb2;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i40;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.qa7;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tf4;
import p000.tj1;
import p000.v27;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.y50;
import p000.yo0;
import p000.z50;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001aG\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\r\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/shared/flow/FlowErrorType;", "errorType", "", "isOffline", "Lkotlin/Function0;", "", "onClickActionButton", "onClickWisprIcon", "BubbleErrorComposable", "(Lav3;Lcom/wispr/shared/flow/FlowErrorType;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "BubblePasteErrorPreview", "(Lyo0;I)V", "BubbleRetryErrorPreview", "BubblePasteErrorOfflinePreview", "BubbleRetryErrorOfflinePreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleErrorComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:118:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BubbleErrorComposable(av3 av3Var, FlowErrorType flowErrorType, boolean z, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function03;
        int i4;
        gp0 gp0Var;
        t05 m11860u;
        Function0<Unit> function04;
        e30 e30Var;
        String str;
        Function2 function2;
        Object obj;
        Function2 function22;
        int i5;
        Function2 function23;
        Function2 function24;
        Function0 function05;
        av3 av3Var3;
        Function0<Unit> function06;
        fb2 fb2Var;
        Function1 function1;
        gp0 gp0Var2;
        boolean z2;
        Object obj2;
        boolean z3 = z;
        flowErrorType.getClass();
        function0.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(1693066176);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11832f(flowErrorType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var3.m11834g(z3) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var3.m11836h(function0) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function03 = function02;
            i3 |= gp0Var3.m11836h(function03) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            if (gp0Var3.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                i4 = 0;
                gp0Var3.m11820Y();
                gp0Var = gp0Var3;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var4 = i6 != 0 ? xu3Var : av3Var2;
                Object obj3 = xo0.f42596a;
                if (i7 != 0) {
                    Object m11815Q = gp0Var3.m11815Q();
                    Object obj4 = m11815Q;
                    if (m11815Q == obj3) {
                        Object c2256dv = new C2256dv(28);
                        gp0Var3.m11851o0(c2256dv);
                        obj4 = c2256dv;
                    }
                    function04 = (Function0) obj4;
                } else {
                    function04 = function03;
                }
                Context context = (Context) gp0Var3.m11840j(AbstractC0415g.f4837b);
                fb2 fb2Var2 = (fb2) gp0Var3.m11840j(AbstractC0421m.f4874l);
                DpSize dpSize = DpSize.INSTANCE;
                e95 m10457b = f95.m10457b(dpSize.m22712getMediumD9Ej5fM());
                boolean m11836h = ((i3 & 112) == 32) | gp0Var3.m11836h(context);
                Object m11815Q2 = gp0Var3.m11815Q();
                Object obj5 = m11815Q2;
                if (m11836h || m11815Q2 == obj3) {
                    Object bubbleErrorComposableKt$BubbleErrorComposable$2$1 = new BubbleErrorComposableKt$BubbleErrorComposable$2$1(flowErrorType, context, null);
                    gp0Var3.m11851o0(bubbleErrorComposableKt$BubbleErrorComposable$2$1);
                    obj5 = bubbleErrorComposableKt$BubbleErrorComposable$2$1;
                }
                tj1.m19490d(gp0Var3, flowErrorType, (Function2) obj5);
                long neutral500 = z3 ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
                if (z3) {
                    long neutral400 = ColorKt.getNeutral400();
                    BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(neutral400), v27.m19943X(5));
                    e30 e30Var2 = new e30();
                    e30Var2.f43479a = blendModeColorFilter;
                    e30Var2.f16547b = neutral400;
                    e30Var2.f16548c = 5;
                    VarHandle.storeStoreFence();
                    e30Var = e30Var2;
                } else {
                    e30Var = null;
                }
                Objects.checkIndex(0, 3);
                boolean z4 = flowErrorType instanceof FlowErrorType.FailedToTranscribe;
                if (z4) {
                    str = "Start new dictation";
                } else {
                    if (!(flowErrorType instanceof FlowErrorType.FailedToPaste)) {
                        ra0.m18540d();
                        return;
                    }
                    str = "Dismiss error";
                }
                String str2 = str;
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18683Q, gp0Var3, 0);
                Function0<Unit> function07 = function04;
                int hashCode = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l = gp0Var3.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var3, av3Var4);
                vo0.f40536a.getClass();
                Function0 function08 = C0370d.f4407b;
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function08);
                } else {
                    gp0Var3.m11857r0();
                }
                Function2 function25 = C0370d.f4412g;
                ha4.m12129z(gp0Var3, m16404a, function25);
                Function2 function26 = C0370d.f4411f;
                ha4.m12129z(gp0Var3, m11844l, function26);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function27 = C0370d.f4415j;
                ha4.m12122s(gp0Var3, valueOf, function27);
                Function1 function12 = C0370d.f4416k;
                ha4.m12126w(gp0Var3, function12);
                Function2 function28 = C0370d.f4409d;
                ha4.m12129z(gp0Var3, m1010d, function28);
                av3 av3Var5 = av3Var4;
                Objects.checkIndex(0, 3);
                if (flowErrorType instanceof FlowErrorType.FailedToPaste) {
                    gp0Var3.m11831e0(2053661013);
                    String actionLabel = ((FlowErrorType.FailedToPaste) flowErrorType).getActionLabel();
                    int i8 = C1803R.drawable.ic_check;
                    boolean m11836h2 = ((i3 & 7168) == 2048) | gp0Var3.m11836h(fb2Var2);
                    Object m11815Q3 = gp0Var3.m11815Q();
                    if (m11836h2 || m11815Q3 == obj3) {
                        z2 = false;
                        y50 y50Var = new y50(false ? 1 : 0);
                        y50Var.f43035e = fb2Var2;
                        y50Var.f43036i = function0;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(y50Var);
                        obj2 = y50Var;
                    } else {
                        z2 = false;
                        obj2 = m11815Q3;
                    }
                    function23 = function28;
                    function2 = function26;
                    FlowBubleActionButtonKt.FlowBubleActionButton(actionLabel, i8, false, (Function0) obj2, gp0Var3, 384);
                    gp0Var3.m11854q(z2);
                    function06 = function07;
                    obj = obj3;
                    fb2Var = fb2Var2;
                    function22 = function27;
                    i5 = i3;
                    function24 = function25;
                    gp0Var2 = gp0Var3;
                    function05 = function08;
                    av3Var3 = av3Var5;
                    function1 = function12;
                    z3 = z;
                } else {
                    function2 = function26;
                    int i9 = 1;
                    if (!z4) {
                        throw xp5.m20986r(-349396393, gp0Var3, false);
                    }
                    gp0Var3.m11831e0(2054234203);
                    String actionLabel2 = ((FlowErrorType.FailedToTranscribe) flowErrorType).getActionLabel();
                    int i10 = C1966R.drawable.ic_retry;
                    boolean m11836h3 = gp0Var3.m11836h(fb2Var2) | ((i3 & 7168) == 2048);
                    Object m11815Q4 = gp0Var3.m11815Q();
                    Object obj6 = m11815Q4;
                    if (m11836h3 || m11815Q4 == obj3) {
                        y50 y50Var2 = new y50(i9);
                        y50Var2.f43035e = fb2Var2;
                        y50Var2.f43036i = function0;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(y50Var2);
                        obj6 = y50Var2;
                    }
                    Function0 function09 = (Function0) obj6;
                    int i11 = i3 & 896;
                    obj = obj3;
                    function22 = function27;
                    i5 = i3;
                    function23 = function28;
                    function24 = function25;
                    gp0 gp0Var4 = gp0Var3;
                    function05 = function08;
                    av3Var3 = av3Var5;
                    function06 = function07;
                    fb2Var = fb2Var2;
                    function1 = function12;
                    z3 = z;
                    FlowBubleActionButtonKt.FlowBubleActionButton(actionLabel2, i10, z3, function09, gp0Var4, i11);
                    gp0Var4.m11854q(false);
                    gp0Var2 = gp0Var4;
                }
                nf4.m16947b(gp0Var2, AbstractC0119b.m640s(av3Var3, DimenKt.getFlowBubbleElementSpacing()));
                Function2 function29 = function2;
                av3 m17272q = nx3.m17272q(nx3.m17278w(tf4.m19418I(xu3Var, DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b), neutral500, m10457b);
                boolean m11836h4 = gp0Var2.m11836h(fb2Var) | ((i5 & 57344) == 16384);
                Object m11815Q5 = gp0Var2.m11815Q();
                Object obj7 = m11815Q5;
                if (m11836h4 || m11815Q5 == obj) {
                    y50 y50Var3 = new y50(2);
                    y50Var3.f43035e = fb2Var;
                    y50Var3.f43036i = function06;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(y50Var3);
                    obj7 = y50Var3;
                }
                av3 m482d = AbstractC0074e.m482d(m17272q, false, str2, null, (Function0) obj7, 13);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l2 = gp0Var2.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m482d);
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function05);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m20769d, function24);
                ha4.m12129z(gp0Var2, m11844l2, function29);
                db0.m9173w(hashCode2, gp0Var2, function22, gp0Var2, function1);
                ha4.m12129z(gp0Var2, m1010d2, function23);
                gp0 gp0Var5 = gp0Var2;
                o40.m17399e(nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var2, 0), null, nx3.m17272q(tf4.m19418I(qa7.m18207Q(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleIconPadding()), 0.0f, null, 0L, 0L, 30), wk0.f41519l, f95.m10457b(dpSize.m22712getMediumD9Ej5fM())), null, null, 0.0f, e30Var, gp0Var5, 56, 56);
                gp0 gp0Var6 = gp0Var5;
                gp0Var6.m11854q(true);
                gp0Var6.m11854q(true);
                function03 = function06;
                av3Var2 = av3Var3;
                i4 = 0;
                gp0Var = gp0Var6;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                z50 z50Var = new z50(i4);
                z50Var.f44062e = av3Var2;
                z50Var.f44060L = flowErrorType;
                z50Var.f44063i = z3;
                z50Var.f44064v = function0;
                z50Var.f44065w = function03;
                z50Var.f44058A = i;
                z50Var.f44059B = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = z50Var;
                return;
            }
            return;
        }
        function03 = function02;
        if (gp0Var3.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleErrorComposable$lambda$2$0$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(16);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleErrorComposable$lambda$2$1$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(16);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleErrorComposable$lambda$2$2$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(16);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleErrorComposable$lambda$3(av3 av3Var, FlowErrorType flowErrorType, boolean z, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        BubbleErrorComposable(av3Var, flowErrorType, z, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BubblePasteErrorOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(876456116);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowErrorType.FailedToPaste failedToPaste = new FlowErrorType.FailedToPaste("Failed text for preview", null, 2, 0 == true ? 1 : 0);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(26);
                gp0Var.m11851o0(m11815Q);
            }
            BubbleErrorComposable(null, failedToPaste, true, (Function0) m11815Q, null, gp0Var, 3456, 17);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(10);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePasteErrorOfflinePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        BubblePasteErrorOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BubblePasteErrorPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-169214545);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowErrorType.FailedToPaste failedToPaste = new FlowErrorType.FailedToPaste("Failed text for preview", null, 2, 0 == true ? 1 : 0);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(29);
                gp0Var.m11851o0(m11815Q);
            }
            BubbleErrorComposable(null, failedToPaste, false, (Function0) m11815Q, null, gp0Var, 3456, 17);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(9);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePasteErrorPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        BubblePasteErrorPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BubbleRetryErrorOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(645653641);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowErrorType.FailedToTranscribe failedToTranscribe = new FlowErrorType.FailedToTranscribe(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(27);
                gp0Var.m11851o0(m11815Q);
            }
            BubbleErrorComposable(null, failedToTranscribe, true, (Function0) m11815Q, null, gp0Var, 3456, 17);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(12);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRetryErrorOfflinePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        BubbleRetryErrorOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void BubbleRetryErrorPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-361220230);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowErrorType.FailedToTranscribe failedToTranscribe = new FlowErrorType.FailedToTranscribe(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C2256dv(25);
                gp0Var.m11851o0(m11815Q);
            }
            BubbleErrorComposable(null, failedToTranscribe, false, (Function0) m11815Q, null, gp0Var, 3456, 17);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(11);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRetryErrorPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        BubbleRetryErrorPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubbleErrorRetryingComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.p010ui.bubble.component.FlowBubbleActingButtonKt;
import com.wispr.shared.flow.FlowErrorType;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C3780v3;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i40;
import p000.m95;
import p000.n95;
import p000.t05;
import p000.vo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/shared/flow/FlowErrorType;", "errorType", "", "isOffline", "", "BubbleErrorRetryingComposable", "(Lav3;Lcom/wispr/shared/flow/FlowErrorType;ZLyo0;II)V", "BubblePasteErrorRetryingPreview", "(Lyo0;I)V", "BubbleRetryErrorRetryingPreview", "BubbleRetryErrorRetryingOfflinePreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleErrorRetryingComposableKt {
    public static final void BubbleErrorRetryingComposable(av3 av3Var, FlowErrorType flowErrorType, boolean z, yo0 yo0Var, int i, int i2) {
        int i3;
        flowErrorType.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1269320692);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(flowErrorType) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11834g(z) ? y13.f42929j : 128;
        }
        int i5 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18683Q, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            Objects.checkIndex(0, 3);
            if (flowErrorType instanceof FlowErrorType.FailedToPaste) {
                gp0Var.m11831e0(1297449644);
                FlowBubbleActingButtonKt.FlowBubbleActingButton(" Pasting... ", z, gp0Var, ((i3 >> 3) & 112) | 6);
                gp0Var.m11854q(false);
            } else {
                if (!(flowErrorType instanceof FlowErrorType.FailedToTranscribe)) {
                    throw xp5.m20986r(-235243280, gp0Var, false);
                }
                gp0Var.m11831e0(1297664567);
                FlowBubbleActingButtonKt.FlowBubbleActingButton("Retrying...", z, gp0Var, ((i3 >> 3) & 112) | 6);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3780v3 c3780v3 = new C3780v3(i5);
            c3780v3.f40074e = av3Var;
            c3780v3.f40072A = flowErrorType;
            c3780v3.f40075i = z;
            c3780v3.f40076v = i;
            c3780v3.f40077w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3780v3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleErrorRetryingComposable$lambda$1(av3 av3Var, FlowErrorType flowErrorType, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        BubbleErrorRetryingComposable(av3Var, flowErrorType, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void BubblePasteErrorRetryingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1912896623);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleErrorRetryingComposable(null, new FlowErrorType.FailedToPaste("My dictation", null, 2, 0 == true ? 1 : 0), false, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(13);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePasteErrorRetryingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubblePasteErrorRetryingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void BubbleRetryErrorRetryingOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1181038763);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleErrorRetryingComposable(null, new FlowErrorType.FailedToTranscribe(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), true, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(15);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRetryErrorRetryingOfflinePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleRetryErrorRetryingOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void BubbleRetryErrorRetryingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1404289082);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            BubbleErrorRetryingComposable(null, new FlowErrorType.FailedToTranscribe(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), false, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(14);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRetryErrorRetryingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleRetryErrorRetryingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubblePOPOComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.BubbleSizeKt;
import com.wispr.p010ui.bubble.DictationPhase;
import com.wispr.p010ui.bubble.component.AnimatedSpinningLoaderKt;
import com.wispr.p010ui.bubble.component.Representation;
import com.wispr.p010ui.bubble.component.WaveformKt;
import com.wispr.shared.flow.FlowBubbleStyle;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.av3;
import p000.c60;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.fb2;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i40;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.t05;
import p000.t10;
import p000.tf4;
import p000.tf6;
import p000.v27;
import p000.vo0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.y50;
import p000.yo0;
import p000.z50;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/bubble/DictationPhase;", "phase", "", "isOffline", "Lkotlin/Function0;", "", "onClickCancel", "onClickStop", "BubblePOPOComposable", "(Lav3;Lcom/wispr/ui/bubble/DictationPhase;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "PopoDictatingPreview", "(Lyo0;I)V", "PopoTranscribingPreview", "PopoDictatingOfflinePreview", "PopoTranscribingOfflinePreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubblePOPOComposableKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void BubblePOPOComposable(av3 av3Var, DictationPhase dictationPhase, boolean z, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        gp0 gp0Var;
        e30 e30Var;
        boolean z2;
        gp0 gp0Var2;
        Function2 function2;
        t10 t10Var;
        Function2 function22;
        tf6 tf6Var;
        Function2 function23;
        Function0 function03;
        e30 e30Var2;
        Object obj;
        Function0<Unit> function04;
        Object obj2;
        boolean z3 = z;
        Object obj3 = function02;
        gf2 gf2Var = np3.f32564O;
        t10 t10Var2 = g26.f18686T;
        dictationPhase.getClass();
        function0.getClass();
        obj3.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(1836353068);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? gp0Var3.m11832f(dictationPhase) : gp0Var3.m11836h(dictationPhase) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var3.m11834g(z3) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var3.m11836h(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var3.m11836h(obj3) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var3.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM());
            fb2 fb2Var = (fb2) gp0Var3.m11840j(AbstractC0421m.f4874l);
            long neutral500 = z3 ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
            if (z3) {
                long neutral400 = ColorKt.getNeutral400();
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(neutral400), v27.m19943X(5));
                e30Var = new e30();
                e30Var.f43479a = blendModeColorFilter;
                e30Var.f16547b = neutral400;
                e30Var.f16548c = 5;
                VarHandle.storeStoreFence();
            } else {
                e30Var = null;
            }
            av3 m635n = AbstractC0119b.m635n(av3Var3, BubbleSizeKt.getFlowBubblePopoTotalWidth());
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18683Q, gp0Var3, 0);
            int hashCode = Long.hashCode(gp0Var3.f19555T);
            gj4 m11844l = gp0Var3.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var3, m635n);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var3.m11839i0();
            e30 e30Var3 = e30Var;
            if (gp0Var3.f19554S) {
                gp0Var3.m11842k(function05);
            } else {
                gp0Var3.m11857r0();
            }
            Function2 function24 = C0370d.f4412g;
            ha4.m12129z(gp0Var3, m16404a, function24);
            Function2 function25 = C0370d.f4411f;
            ha4.m12129z(gp0Var3, m11844l, function25);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function26 = C0370d.f4415j;
            ha4.m12122s(gp0Var3, valueOf, function26);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var3, function1);
            av3 av3Var4 = av3Var3;
            Function2 function27 = C0370d.f4409d;
            ha4.m12129z(gp0Var3, m1010d, function27);
            Objects.checkIndex(0, 3);
            boolean z4 = dictationPhase instanceof DictationPhase.Dictating;
            tf6 tf6Var2 = AbstractC3839wo.f41613e;
            Object obj4 = xo0.f42596a;
            if (z4) {
                gp0Var3.m11831e0(-2092365376);
                long neutral5002 = z ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
                long neutral4002 = z ? ColorKt.getNeutral400() : ColorKt.getVast();
                long neutral5003 = z ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleDarkColor();
                if (z) {
                    t10Var = t10Var2;
                    function22 = function24;
                    long neutral4003 = ColorKt.getNeutral400();
                    function2 = function26;
                    function23 = function25;
                    function03 = function05;
                    tf6Var = tf6Var2;
                    BlendModeColorFilter blendModeColorFilter2 = new BlendModeColorFilter(dd0.m9314i0(neutral4003), v27.m19943X(5));
                    e30Var2 = new e30();
                    e30Var2.f43479a = blendModeColorFilter2;
                    e30Var2.f16547b = neutral4003;
                    e30Var2.f16548c = 5;
                    VarHandle.storeStoreFence();
                } else {
                    function2 = function26;
                    t10Var = t10Var2;
                    function22 = function24;
                    tf6Var = tf6Var2;
                    function23 = function25;
                    function03 = function05;
                    e30Var2 = null;
                }
                av3 m17278w = nx3.m17278w(tf4.m19418I(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b);
                boolean m11836h = gp0Var3.m11836h(fb2Var) | ((i3 & 7168) == 2048);
                Object m11815Q = gp0Var3.m11815Q();
                if (m11836h || m11815Q == obj4) {
                    y50 y50Var = new y50(3);
                    y50Var.f43035e = fb2Var;
                    y50Var.f43036i = function0;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(y50Var);
                    obj = y50Var;
                } else {
                    obj = m11815Q;
                }
                int i6 = i3;
                z2 = 1;
                o40.m17399e(nf4.m16963r(C1966R.drawable.ic_close, gp0Var3, 0), "Cancel", qa7.m18207Q(nx3.m17272q(AbstractC0074e.m482d(m17278w, false, "Cancel", null, (Function0) obj, 13), neutral500, gf2Var), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, e30Var3, gp0Var3, 56, 56);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubbleElementSpacing()));
                av3 m18208R = qa7.m18208R(nx3.m17272q(tf4.m19418I(AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePopoWaveformContainerWidth()), DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), neutral5002, m10457b), DimenKt.getFlowBubbleWaveformHorizontalPadding(), DimenKt.getFlowBubbleWaveformVerticalPadding());
                ql0 m17638a = ol0.m17638a(tf6Var, t10Var, gp0Var3, 6);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18208R);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function03);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a, function22);
                ha4.m12129z(gp0Var3, m11844l2, function23);
                db0.m9173w(hashCode2, gp0Var3, function2, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d2, function27);
                WaveformKt.m22817WaveformComposablehYmLsZ8(null, ((DictationPhase.Dictating) dictationPhase).getAudioLevel(), Representation.Dictation.INSTANCE, neutral4002, FlowBubbleStyle.MaterialG3Style.INSTANCE, 0, 0, gp0Var3, 24960, 97);
                gp0Var3.m11854q(true);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubbleElementSpacing()));
                av3 m17278w2 = nx3.m17278w(tf4.m19418I(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b);
                boolean m11836h2 = gp0Var3.m11836h(fb2Var) | ((i6 & 57344) == 16384);
                Object m11815Q2 = gp0Var3.m11815Q();
                if (m11836h2 || m11815Q2 == obj4) {
                    y50 y50Var2 = new y50(4);
                    y50Var2.f43035e = fb2Var;
                    function04 = function02;
                    y50Var2.f43036i = function04;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(y50Var2);
                    obj2 = y50Var2;
                } else {
                    function04 = function02;
                    obj2 = m11815Q2;
                }
                o40.m17399e(nf4.m16963r(C1803R.drawable.ic_check, gp0Var3, 0), "Done", qa7.m18207Q(nx3.m17272q(AbstractC0074e.m482d(m17278w2, false, "Done", null, (Function0) obj2, 13), neutral5003, gf2Var), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, e30Var2, gp0Var3, 56, 56);
                gp0Var3.m11854q(false);
                z3 = z;
                obj3 = function04;
                gp0Var2 = gp0Var3;
            } else {
                int i7 = i3;
                if (!(dictationPhase instanceof DictationPhase.Transcribing)) {
                    throw xp5.m20986r(-760230820, gp0Var3, false);
                }
                gp0Var3.m11831e0(-2088417588);
                long neutral5004 = z ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
                long neutral4004 = z ? ColorKt.getNeutral400() : ColorKt.getSecondaryContainer();
                av3 m17278w3 = nx3.m17278w(tf4.m19418I(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b);
                boolean m11836h3 = gp0Var3.m11836h(fb2Var) | ((i7 & 7168) == 2048);
                Object m11815Q3 = gp0Var3.m11815Q();
                Object obj5 = m11815Q3;
                if (m11836h3 || m11815Q3 == obj4) {
                    y50 y50Var3 = new y50(5);
                    y50Var3.f43035e = fb2Var;
                    y50Var3.f43036i = function0;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(y50Var3);
                    obj5 = y50Var3;
                }
                o40.m17399e(nf4.m16963r(C1966R.drawable.ic_close, gp0Var3, 0), "Back to Idle", qa7.m18207Q(nx3.m17272q(AbstractC0074e.m482d(m17278w3, true, "Cancel", null, (Function0) obj5, 12), neutral500, gf2Var), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, e30Var3, gp0Var3, 56, 56);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubbleElementSpacing()));
                av3 m18210T = qa7.m18210T(nx3.m17272q(tf4.m19418I(AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePopoWaveformContainerWidth()), DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), neutral5004, m10457b), DimenKt.getFlowBubbleWaveformHorizontalPadding(), DimenKt.getFlowBubbleWaveformVerticalPadding(), DimenKt.getFlowBubbleWaveformHorizontalPadding(), DimenKt.getFlowBubbleWaveformVerticalPadding());
                ql0 m17638a2 = ol0.m17638a(tf6Var2, t10Var2, gp0Var3, 6);
                int hashCode3 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l3 = gp0Var3.m11844l();
                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, m18210T);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function05);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a2, function24);
                ha4.m12129z(gp0Var3, m11844l3, function25);
                db0.m9173w(hashCode3, gp0Var3, function26, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d3, function27);
                WaveformKt.m22817WaveformComposablehYmLsZ8(null, 0.0f, Representation.FrozenTranscription.INSTANCE, neutral4004, FlowBubbleStyle.MaterialG3Style.INSTANCE, 0, 0, gp0Var3, 25008, 97);
                gp0Var3.m11854q(true);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubbleElementSpacing()));
                av3 m17272q = nx3.m17272q(tf4.m19418I(AbstractC0119b.m628g(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), neutral5004, m10457b);
                ql0 m17638a3 = ol0.m17638a(tf6Var2, t10Var2, gp0Var3, 6);
                int hashCode4 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l4 = gp0Var3.m11844l();
                av3 m1010d4 = AbstractC0308b.m1010d(gp0Var3, m17272q);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function05);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a3, function24);
                ha4.m12129z(gp0Var3, m11844l4, function25);
                db0.m9173w(hashCode4, gp0Var3, function26, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d4, function27);
                z3 = z;
                obj3 = function02;
                gp0 gp0Var4 = gp0Var3;
                AnimatedSpinningLoaderKt.m22816AnimatedSpinningLoaderuFdPcIQ(m10457b, 0.0f, z3, gp0Var4, i7 & 896, 2);
                z2 = 1;
                gp0Var4.m11854q(true);
                gp0Var4.m11854q(false);
                gp0Var2 = gp0Var4;
            }
            gp0Var2.m11854q(z2);
            av3Var2 = av3Var4;
            gp0Var = gp0Var2;
            i4 = z2;
        } else {
            i4 = 1;
            gp0Var3.m11820Y();
            gp0Var = gp0Var3;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            z50 z50Var = new z50(i4);
            z50Var.f44062e = av3Var2;
            z50Var.f44060L = dictationPhase;
            z50Var.f44063i = z3;
            z50Var.f44064v = function0;
            z50Var.f44065w = obj3;
            z50Var.f44058A = i;
            z50Var.f44059B = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = z50Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePOPOComposable$lambda$0$0$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(17);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePOPOComposable$lambda$0$2$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(16);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePOPOComposable$lambda$0$3$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(17);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePOPOComposable$lambda$1(av3 av3Var, DictationPhase dictationPhase, boolean z, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        BubblePOPOComposable(av3Var, dictationPhase, z, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PopoDictatingOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(405137400);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Dictating dictating = new DictationPhase.Dictating(0.5f);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(5);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(6);
                gp0Var.m11851o0(m11815Q2);
            }
            BubblePOPOComposable(null, dictating, true, function0, (Function0) m11815Q2, gp0Var, (DictationPhase.Dictating.$stable << 3) | 28032, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(19);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopoDictatingOfflinePreview$lambda$2(int i, yo0 yo0Var, int i2) {
        PopoDictatingOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PopoDictatingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(189651425);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Dictating dictating = new DictationPhase.Dictating(0.5f);
            Object m11815Q = gp0Var.m11815Q();
            int i2 = 3;
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(4);
                gp0Var.m11851o0(m11815Q2);
            }
            BubblePOPOComposable(null, dictating, false, function0, (Function0) m11815Q2, gp0Var, (DictationPhase.Dictating.$stable << 3) | 28032, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(18);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopoDictatingPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        PopoDictatingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PopoTranscribingOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-553603415);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Transcribing transcribing = DictationPhase.Transcribing.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(7);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(8);
                gp0Var.m11851o0(m11815Q2);
            }
            BubblePOPOComposable(null, transcribing, true, function0, (Function0) m11815Q2, gp0Var, 28080, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(20);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopoTranscribingOfflinePreview$lambda$2(int i, yo0 yo0Var, int i2) {
        PopoTranscribingOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PopoTranscribingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1173211216);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Transcribing transcribing = DictationPhase.Transcribing.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(2);
                gp0Var.m11851o0(m11815Q2);
            }
            BubblePOPOComposable(null, transcribing, false, function0, (Function0) m11815Q2, gp0Var, 28080, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(17);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopoTranscribingPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        PopoTranscribingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubblePTTComposableKt$BubblePTTComposable$1$1.java =====
package com.wispr.p010ui.bubble.composable;

import com.wispr.p010ui.bubble.DictationPhase;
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
@sz0(m19200c = "com.wispr.ui.bubble.composable.BubblePTTComposableKt$BubblePTTComposable$1$1", m19201f = "BubblePTTComposable.kt", m19202l = {129}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class BubblePTTComposableKt$BubblePTTComposable$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ DictationPhase $phase;
    final /* synthetic */ uy3 $showCancel$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BubblePTTComposableKt$BubblePTTComposable$1$1(DictationPhase dictationPhase, uy3 uy3Var, nv0<? super BubblePTTComposableKt$BubblePTTComposable$1$1> nv0Var) {
        super(2, nv0Var);
        this.$phase = dictationPhase;
        this.$showCancel$delegate = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new BubblePTTComposableKt$BubblePTTComposable$1$1(this.$phase, this.$showCancel$delegate, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((BubblePTTComposableKt$BubblePTTComposable$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            boolean z = this.$phase instanceof DictationPhase.Transcribing;
            uy3 uy3Var = this.$showCancel$delegate;
            if (!z) {
                BubblePTTComposableKt.BubblePTTComposable$lambda$4(uy3Var, false);
                return Unit.f27308a;
            }
            BubblePTTComposableKt.BubblePTTComposable$lambda$4(uy3Var, false);
            this.label = 1;
            if (DelayKt.m15300b(3000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        BubblePTTComposableKt.BubblePTTComposable$lambda$4(this.$showCancel$delegate, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubblePTTComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import android.graphics.BlendModeColorFilter;
import androidx.compose.animation.core.C0056c;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.DictationPhase;
import com.wispr.p010ui.bubble.IconHorizontalPos;
import com.wispr.p010ui.bubble.component.AnimatedSpinningLoaderKt;
import com.wispr.p010ui.bubble.component.Representation;
import com.wispr.p010ui.bubble.component.WaveformKt;
import com.wispr.shared.flow.FlowBubbleStyle;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2394g6;
import p000.C3693st;
import p000.av3;
import p000.c60;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.en2;
import p000.f75;
import p000.f95;
import p000.fb2;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h60;
import p000.h92;
import p000.ha4;
import p000.i40;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.ra0;
import p000.si1;
import p000.t05;
import p000.t10;
import p000.tf4;
import p000.tf6;
import p000.tj1;
import p000.uy3;
import p000.v27;
import p000.vo0;
import p000.vy4;
import p000.w13;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.y50;
import p000.yo0;
import p000.z50;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a?\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\tH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u000f\u0010\u0011\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0011\u0010\u000e\u001a\u000f\u0010\u0012\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0012\u0010\u000e\u001a\u000f\u0010\u0013\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0013\u0010\u000e\u001a\u000f\u0010\u0014\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0014\u0010\u000e\u001a7\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/bubble/DictationPhase;", "phase", "", "isOffline", "Lcom/wispr/ui/bubble/IconHorizontalPos;", "iconHorizontalPos", "Lkotlin/Function0;", "", "onTapCancel", "BubblePTTComposable", "(Lav3;Lcom/wispr/ui/bubble/DictationPhase;ZLcom/wispr/ui/bubble/IconHorizontalPos;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "PttDictatingLeftPreview", "(Lyo0;I)V", "PttDictatingRightPreview", "PttTranscribingLeftPreview", "PttTranscribingRightPreview", "PttDictatingOfflinePreview", "PttTranscribingWithCancelRightPreview", "PttTranscribingWithCancelLeftPreview", "PttTranscribingPhase2Content", "(Lav3;ZLcom/wispr/ui/bubble/IconHorizontalPos;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "PTT_CANCEL_DELAY_MS", "J", "", "recordingIconAlpha", "showCancel", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubblePTTComposableKt {
    private static final long PTT_CANCEL_DELAY_MS = 3000;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IconHorizontalPos.values().length];
            try {
                iArr[IconHorizontalPos.Right.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IconHorizontalPos.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void BubblePTTComposable(av3 av3Var, DictationPhase dictationPhase, boolean z, IconHorizontalPos iconHorizontalPos, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function02;
        gp0 gp0Var;
        long flowBubbleColor;
        long secondaryContainer;
        boolean z2;
        boolean z3;
        gp0 gp0Var2;
        gp0 gp0Var3;
        gp0 gp0Var4;
        int i4;
        Object obj;
        boolean z4;
        gp0 gp0Var5;
        boolean z5 = z;
        t10 t10Var = g26.f18686T;
        dictationPhase.getClass();
        iconHorizontalPos.getClass();
        function0.getClass();
        gp0 gp0Var6 = (gp0) yo0Var;
        gp0Var6.m11835g0(774809463);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var6.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? gp0Var6.m11832f(dictationPhase) : gp0Var6.m11836h(dictationPhase) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var6.m11834g(z5) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var6.m11828d(iconHorizontalPos.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var6.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var6.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
            DpSize dpSize = DpSize.INSTANCE;
            e95 m10457b = f95.m10457b(dpSize.m22706getExtraLargeD9Ej5fM());
            if (z5) {
                flowBubbleColor = ColorKt.getNeutral500();
            } else if (dictationPhase instanceof DictationPhase.Dictating) {
                flowBubbleColor = ColorKt.getFlowBubbleDarkColor();
            } else {
                if (!dictationPhase.equals(DictationPhase.Transcribing.INSTANCE)) {
                    ra0.m18540d();
                    return;
                }
                flowBubbleColor = ColorKt.getFlowBubbleColor();
            }
            long j = flowBubbleColor;
            if (z5) {
                secondaryContainer = ColorKt.getNeutral400();
            } else if (dictationPhase instanceof DictationPhase.Dictating) {
                secondaryContainer = ColorKt.getFlowBubbleColor();
            } else {
                if (!dictationPhase.equals(DictationPhase.Transcribing.INSTANCE)) {
                    ra0.m18540d();
                    return;
                }
                secondaryContainer = ColorKt.getSecondaryContainer();
            }
            int i6 = i3;
            long j2 = secondaryContainer;
            C0056c m20326x = vy4.m20326x(gp0Var6);
            Object m11815Q = gp0Var6.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C3693st(29);
                gp0Var6.m11851o0(m11815Q);
            }
            gp0 gp0Var7 = gp0Var6;
            en2 m20308f = vy4.m20308f(m20326x, 1.0f, 0.6f, zx6.m21702H(zx6.m21706L((Function1) m11815Q), RepeatMode.f1155e, 4), gp0Var7, 29112);
            Object m11815Q2 = gp0Var7.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var7.m11851o0(m11815Q2);
            }
            uy3 uy3Var = (uy3) m11815Q2;
            boolean z6 = (i6 & 112) == 32 || ((i6 & 64) != 0 && gp0Var7.m11836h(dictationPhase));
            Object m11815Q3 = gp0Var7.m11815Q();
            if (z6 || m11815Q3 == tf6Var) {
                m11815Q3 = new BubblePTTComposableKt$BubblePTTComposable$1$1(dictationPhase, uy3Var, null);
                gp0Var7.m11851o0(m11815Q3);
            }
            int i7 = i6 >> 3;
            tj1.m19490d(gp0Var7, dictationPhase, (Function2) m11815Q3);
            av3 m17272q = nx3.m17272q(tf4.m19418I(AbstractC0119b.m628g(AbstractC0119b.m635n(av3Var3, DimenKt.getFlowBubblePttContainerWidth()), DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), j, m10457b);
            av3 av3Var4 = av3Var3;
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var7, 48);
            int hashCode = Long.hashCode(gp0Var7.f19555T);
            gj4 m11844l = gp0Var7.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var7, m17272q);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var7.m11839i0();
            if (gp0Var7.f19554S) {
                gp0Var7.m11842k(function03);
            } else {
                gp0Var7.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var7, m16404a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var7, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var7, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var7, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var7, m1010d, function24);
            Objects.checkIndex(0, 3);
            if (dictationPhase instanceof DictationPhase.Dictating) {
                gp0Var7.m11831e0(2045544967);
                int i8 = WhenMappings.$EnumSwitchMapping$0[iconHorizontalPos.ordinal()];
                if (i8 == 1) {
                    gp0Var7.m11831e0(2045582477);
                    nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttWaveformLeadingPadding()));
                    WaveformKt.m22817WaveformComposablehYmLsZ8(null, ((DictationPhase.Dictating) dictationPhase).getAudioLevel(), Representation.Dictation.INSTANCE, j2, FlowBubbleStyle.MaterialG3Style.INSTANCE, 0, 0, gp0Var7, 24960, 97);
                    nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                    av3 m636o = AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM());
                    boolean m11832f = gp0Var7.m11832f(m20308f);
                    Object m11815Q4 = gp0Var7.m11815Q();
                    if (m11832f || m11815Q4 == tf6Var) {
                        i4 = 0;
                        h60 h60Var = new h60(i4);
                        h60Var.f20201e = m20308f;
                        VarHandle.storeStoreFence();
                        gp0Var7.m11851o0(h60Var);
                        obj = h60Var;
                    } else {
                        i4 = 0;
                        obj = m11815Q4;
                    }
                    o40.m17399e(nf4.m16963r(C1966R.drawable.ic_bar_recording, gp0Var7, i4), "Recording", AbstractC0329d.m1095a(m636o, (Function1) obj), null, null, 0.0f, null, gp0Var7, 56, 120);
                    gp0 gp0Var8 = gp0Var7;
                    nf4.m16947b(gp0Var8, AbstractC0119b.m640s(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                    z4 = false;
                    gp0Var8.m11854q(false);
                    gp0Var5 = gp0Var8;
                } else {
                    if (i8 != 2) {
                        throw xp5.m20986r(1728553307, gp0Var7, false);
                    }
                    gp0Var7.m11831e0(2046639949);
                    nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                    av3 m636o2 = AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM());
                    boolean m11832f2 = gp0Var7.m11832f(m20308f);
                    Object m11815Q5 = gp0Var7.m11815Q();
                    Object obj2 = m11815Q5;
                    if (m11832f2 || m11815Q5 == tf6Var) {
                        h60 h60Var2 = new h60(1);
                        h60Var2.f20201e = m20308f;
                        VarHandle.storeStoreFence();
                        gp0Var7.m11851o0(h60Var2);
                        obj2 = h60Var2;
                    }
                    o40.m17399e(nf4.m16963r(C1966R.drawable.ic_bar_recording, gp0Var7, 0), "Recording", AbstractC0329d.m1095a(m636o2, (Function1) obj2), null, null, 0.0f, null, gp0Var7, 56, 120);
                    nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                    WaveformKt.m22817WaveformComposablehYmLsZ8(null, ((DictationPhase.Dictating) dictationPhase).getAudioLevel(), Representation.Dictation.INSTANCE, j2, FlowBubbleStyle.MaterialG3Style.INSTANCE, 0, 0, gp0Var7, 24960, 97);
                    gp0 gp0Var9 = gp0Var7;
                    nf4.m16947b(gp0Var9, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttWaveformLeadingPadding()));
                    z4 = false;
                    gp0Var9.m11854q(false);
                    gp0Var5 = gp0Var9;
                }
                gp0Var5.m11854q(z4);
                z5 = z;
                function02 = function0;
                z2 = true;
                gp0Var4 = gp0Var5;
            } else {
                if (!(dictationPhase instanceof DictationPhase.Transcribing)) {
                    throw xp5.m20986r(1728553686, gp0Var7, false);
                }
                gp0Var7.m11831e0(2047780160);
                if (BubblePTTComposable$lambda$3(uy3Var)) {
                    z2 = true;
                    gp0Var7.m11831e0(2050040959);
                    function02 = function0;
                    PttTranscribingPhase2Content(av3Var4, z, iconHorizontalPos, function02, gp0Var7, (i6 & 14) | (i7 & 112) | (i7 & 896) | (i7 & 7168), 0);
                    z5 = z;
                    z3 = false;
                    gp0Var7.m11854q(false);
                    gp0Var2 = gp0Var7;
                } else {
                    gp0Var7.m11831e0(2047914917);
                    int i9 = WhenMappings.$EnumSwitchMapping$0[iconHorizontalPos.ordinal()];
                    tf6 tf6Var2 = AbstractC3839wo.f41613e;
                    if (i9 == 1) {
                        gp0Var7.m11831e0(2047956178);
                        nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttWaveformLeadingPadding()));
                        av3 m18209S = qa7.m18209S(xu3Var, 0.0f, DimenKt.getFlowBubbleWaveformVerticalPadding(), 1);
                        ql0 m17638a = ol0.m17638a(tf6Var2, t10Var, gp0Var7, 6);
                        int hashCode2 = Long.hashCode(gp0Var7.f19555T);
                        gj4 m11844l2 = gp0Var7.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var7, m18209S);
                        gp0Var7.m11839i0();
                        if (gp0Var7.f19554S) {
                            gp0Var7.m11842k(function03);
                        } else {
                            gp0Var7.m11857r0();
                        }
                        ha4.m12129z(gp0Var7, m17638a, function2);
                        ha4.m12129z(gp0Var7, m11844l2, function22);
                        db0.m9173w(hashCode2, gp0Var7, function23, gp0Var7, function1);
                        ha4.m12129z(gp0Var7, m1010d2, function24);
                        WaveformKt.m22817WaveformComposablehYmLsZ8(null, 0.0f, Representation.FrozenTranscription.INSTANCE, j2, FlowBubbleStyle.MaterialG3Style.INSTANCE, 0, 0, gp0Var7, 25008, 97);
                        gp0 gp0Var10 = gp0Var7;
                        z2 = true;
                        gp0Var10.m11854q(true);
                        nf4.m16947b(gp0Var10, AbstractC0119b.m640s(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                        AnimatedSpinningLoaderKt.m22816AnimatedSpinningLoaderuFdPcIQ(m10457b, 0.0f, z, gp0Var10, i6 & 896, 2);
                        z3 = false;
                        gp0Var10.m11854q(false);
                        gp0Var3 = gp0Var10;
                    } else {
                        if (i9 != 2) {
                            throw xp5.m20986r(1728629757, gp0Var7, false);
                        }
                        gp0Var7.m11831e0(2049012658);
                        AnimatedSpinningLoaderKt.m22816AnimatedSpinningLoaderuFdPcIQ(m10457b, 0.0f, z, gp0Var7, i6 & 896, 2);
                        nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                        av3 m18209S2 = qa7.m18209S(xu3Var, 0.0f, DimenKt.getFlowBubbleWaveformVerticalPadding(), 1);
                        ql0 m17638a2 = ol0.m17638a(tf6Var2, t10Var, gp0Var7, 6);
                        int hashCode3 = Long.hashCode(gp0Var7.f19555T);
                        gj4 m11844l3 = gp0Var7.m11844l();
                        av3 m1010d3 = AbstractC0308b.m1010d(gp0Var7, m18209S2);
                        gp0Var7.m11839i0();
                        if (gp0Var7.f19554S) {
                            gp0Var7.m11842k(function03);
                        } else {
                            gp0Var7.m11857r0();
                        }
                        ha4.m12129z(gp0Var7, m17638a2, function2);
                        ha4.m12129z(gp0Var7, m11844l3, function22);
                        db0.m9173w(hashCode3, gp0Var7, function23, gp0Var7, function1);
                        ha4.m12129z(gp0Var7, m1010d3, function24);
                        WaveformKt.m22817WaveformComposablehYmLsZ8(null, 0.0f, Representation.FrozenTranscription.INSTANCE, j2, FlowBubbleStyle.MaterialG3Style.INSTANCE, 0, 0, gp0Var7, 25008, 97);
                        gp0Var7.m11854q(true);
                        nf4.m16947b(gp0Var7, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttWaveformLeadingPadding()));
                        gp0Var7.m11854q(false);
                        gp0Var3 = gp0Var7;
                        z3 = false;
                        z2 = true;
                    }
                    gp0Var3.m11854q(z3);
                    z5 = z;
                    function02 = function0;
                    gp0Var2 = gp0Var3;
                }
                gp0Var2.m11854q(z3);
                gp0Var4 = gp0Var2;
            }
            gp0Var4.m11854q(z2);
            av3Var2 = av3Var4;
            gp0Var = gp0Var4;
        } else {
            gp0 gp0Var11 = gp0Var6;
            function02 = function0;
            gp0Var11.m11820Y();
            gp0Var = gp0Var11;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            z50 z50Var = new z50(2);
            z50Var.f44062e = av3Var2;
            z50Var.f44060L = dictationPhase;
            z50Var.f44063i = z5;
            z50Var.f44065w = iconHorizontalPos;
            z50Var.f44064v = function02;
            z50Var.f44058A = i;
            z50Var.f44059B = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = z50Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePTTComposable$lambda$0$0(w13 w13Var) {
        w13Var.getClass();
        w13Var.f40898a = WorkOsSessionDelegate.f12623z;
        Float valueOf = Float.valueOf(1.0f);
        w13Var.m20340a(valueOf, 0);
        w13Var.m20340a(valueOf, RCHTTPStatusCodes.BAD_REQUEST);
        w13Var.m20340a(Float.valueOf(0.6f), WorkOsSessionDelegate.f12623z).f40001b = si1.f37591a;
        return Unit.f27308a;
    }

    private static final float BubblePTTComposable$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final boolean BubblePTTComposable$lambda$3(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BubblePTTComposable$lambda$4(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePTTComposable$lambda$6$0$0(zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(BubblePTTComposable$lambda$1(zt5Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePTTComposable$lambda$6$1$0(zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(BubblePTTComposable$lambda$1(zt5Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubblePTTComposable$lambda$7(av3 av3Var, DictationPhase dictationPhase, boolean z, IconHorizontalPos iconHorizontalPos, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BubblePTTComposable(av3Var, dictationPhase, z, iconHorizontalPos, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PttDictatingLeftPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1928459542);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Dictating dictating = new DictationPhase.Dictating(0.5f);
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Left;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(15);
                gp0Var.m11851o0(m11815Q);
            }
            BubblePTTComposable(null, dictating, false, iconHorizontalPos, (Function0) m11815Q, gp0Var, (DictationPhase.Dictating.$stable << 3) | 28032, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(21);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttDictatingLeftPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttDictatingLeftPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PttDictatingOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1326635420);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Dictating dictating = new DictationPhase.Dictating(0.5f);
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Left;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(12);
                gp0Var.m11851o0(m11815Q);
            }
            BubblePTTComposable(null, dictating, true, iconHorizontalPos, (Function0) m11815Q, gp0Var, (DictationPhase.Dictating.$stable << 3) | 28032, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(25);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttDictatingOfflinePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttDictatingOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PttDictatingRightPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1567116451);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Dictating dictating = new DictationPhase.Dictating(0.5f);
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Right;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(9);
                gp0Var.m11851o0(m11815Q);
            }
            BubblePTTComposable(null, dictating, false, iconHorizontalPos, (Function0) m11815Q, gp0Var, (DictationPhase.Dictating.$stable << 3) | 28032, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(24);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttDictatingRightPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttDictatingRightPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PttTranscribingLeftPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2094777779);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Transcribing transcribing = DictationPhase.Transcribing.INSTANCE;
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Left;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(10);
                gp0Var.m11851o0(m11815Q);
            }
            BubblePTTComposable(null, transcribing, false, iconHorizontalPos, (Function0) m11815Q, gp0Var, 28080, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(22);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingLeftPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttTranscribingLeftPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PttTranscribingPhase2Content(av3 av3Var, boolean z, IconHorizontalPos iconHorizontalPos, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        e30 e30Var;
        av3 av3Var3;
        boolean z2;
        gp0 gp0Var2;
        Function0<Unit> function02;
        Object obj;
        boolean z3 = z;
        Function0<Unit> function03 = function0;
        t10 t10Var = g26.f18686T;
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(1617985564);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11834g(z3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var3.m11828d(iconHorizontalPos.ordinal()) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var3.m11836h(function03) ? 2048 : 1024;
        }
        int i5 = i3;
        if (gp0Var3.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var4 = i4 != 0 ? xu3Var : av3Var2;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM());
            long neutral500 = z3 ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
            long neutral400 = z3 ? ColorKt.getNeutral400() : ColorKt.getSecondaryContainer();
            if (z3) {
                long neutral4002 = ColorKt.getNeutral400();
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(neutral4002), v27.m19943X(5));
                e30Var = new e30();
                e30Var.f43479a = blendModeColorFilter;
                e30Var.f16547b = neutral4002;
                e30Var.f16548c = 5;
                VarHandle.storeStoreFence();
            } else {
                e30Var = null;
            }
            e30 e30Var2 = e30Var;
            fb2 fb2Var = (fb2) gp0Var3.m11840j(AbstractC0421m.f4874l);
            av3 m17272q = nx3.m17272q(tf4.m19418I(AbstractC0119b.m628g(av3Var4, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), neutral500, m10457b);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var3, 48);
            int hashCode = Long.hashCode(gp0Var3.f19555T);
            gj4 m11844l = gp0Var3.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var3, m17272q);
            vo0.f40536a.getClass();
            Function0 function04 = C0370d.f4407b;
            gp0Var3.m11839i0();
            if (gp0Var3.f19554S) {
                gp0Var3.m11842k(function04);
            } else {
                gp0Var3.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var3, m16404a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var3, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var3, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var3, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var3, m1010d, function24);
            int i6 = WhenMappings.$EnumSwitchMapping$0[iconHorizontalPos.ordinal()];
            tf6 tf6Var = AbstractC3839wo.f41613e;
            tf6 tf6Var2 = xo0.f42596a;
            if (i6 == 1) {
                av3Var3 = av3Var4;
                gp0Var3.m11831e0(-603285414);
                av3 m18207Q = qa7.m18207Q(nx3.m17278w(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), m10457b), DimenKt.getFlowBubbleIconPadding());
                boolean m11836h = gp0Var3.m11836h(fb2Var) | ((i5 & 7168) == 2048);
                Object m11815Q = gp0Var3.m11815Q();
                Object obj2 = m11815Q;
                if (m11836h || m11815Q == tf6Var2) {
                    y50 y50Var = new y50(6);
                    y50Var.f43035e = fb2Var;
                    y50Var.f43036i = function03;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(y50Var);
                    obj2 = y50Var;
                }
                o40.m17399e(nf4.m16963r(C1966R.drawable.ic_close, gp0Var3, 0), "Back to Idle", AbstractC0074e.m482d(m18207Q, true, "Cancel", null, (Function0) obj2, 12), null, null, 0.0f, e30Var2, gp0Var3, 56, 56);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttCancelSpacing()));
                av3 m18209S = qa7.m18209S(xu3Var, 0.0f, DimenKt.getFlowBubbleWaveformVerticalPadding(), 1);
                ql0 m17638a = ol0.m17638a(tf6Var, t10Var, gp0Var3, 6);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function04);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a, function2);
                ha4.m12129z(gp0Var3, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d2, function24);
                gp0 gp0Var4 = gp0Var3;
                z2 = true;
                WaveformKt.m22817WaveformComposablehYmLsZ8(null, 0.0f, Representation.FrozenTranscription.INSTANCE, neutral400, FlowBubbleStyle.MaterialG3Style.INSTANCE, 6, 2, gp0Var4, 1794480, 1);
                gp0Var4.m11854q(true);
                nf4.m16947b(gp0Var4, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttCancelSpacing()));
                z3 = z;
                AnimatedSpinningLoaderKt.m22816AnimatedSpinningLoaderuFdPcIQ(m10457b, 0.0f, z3, gp0Var4, (i5 << 3) & 896, 2);
                gp0Var4.m11854q(false);
                gp0Var2 = gp0Var4;
            } else {
                if (i6 != 2) {
                    throw xp5.m20986r(-158008444, gp0Var3, false);
                }
                gp0Var3.m11831e0(-601555366);
                av3Var3 = av3Var4;
                AnimatedSpinningLoaderKt.m22816AnimatedSpinningLoaderuFdPcIQ(m10457b, 0.0f, z3, gp0Var3, (i5 << 3) & 896, 2);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttCancelSpacing()));
                av3 m18209S2 = qa7.m18209S(xu3Var, 0.0f, DimenKt.getFlowBubbleWaveformVerticalPadding(), 1);
                ql0 m17638a2 = ol0.m17638a(tf6Var, t10Var, gp0Var3, 6);
                int hashCode3 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l3 = gp0Var3.m11844l();
                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, m18209S2);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function04);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m17638a2, function2);
                ha4.m12129z(gp0Var3, m11844l3, function22);
                db0.m9173w(hashCode3, gp0Var3, function23, gp0Var3, function1);
                ha4.m12129z(gp0Var3, m1010d3, function24);
                z2 = true;
                WaveformKt.m22817WaveformComposablehYmLsZ8(null, 0.0f, Representation.FrozenTranscription.INSTANCE, neutral400, FlowBubbleStyle.MaterialG3Style.INSTANCE, 6, 2, gp0Var3, 1794480, 1);
                gp0Var3.m11854q(true);
                nf4.m16947b(gp0Var3, AbstractC0119b.m640s(xu3Var, DimenKt.getFlowBubblePttCancelSpacing()));
                av3 m18207Q2 = qa7.m18207Q(nx3.m17278w(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), m10457b), DimenKt.getFlowBubbleIconPadding());
                boolean m11836h2 = gp0Var3.m11836h(fb2Var) | ((i5 & 7168) == 2048);
                Object m11815Q2 = gp0Var3.m11815Q();
                if (m11836h2 || m11815Q2 == tf6Var2) {
                    y50 y50Var2 = new y50(7);
                    y50Var2.f43035e = fb2Var;
                    function02 = function0;
                    y50Var2.f43036i = function02;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(y50Var2);
                    obj = y50Var2;
                } else {
                    function02 = function0;
                    obj = m11815Q2;
                }
                o40.m17399e(nf4.m16963r(C1966R.drawable.ic_close, gp0Var3, 0), "Back to Idle", AbstractC0074e.m482d(m18207Q2, true, "Cancel", null, (Function0) obj, 12), null, null, 0.0f, e30Var2, gp0Var3, 56, 56);
                gp0Var3.m11854q(false);
                z3 = z;
                function03 = function02;
                gp0Var2 = gp0Var3;
            }
            gp0Var2.m11854q(z2);
            av3Var2 = av3Var3;
            gp0Var = gp0Var2;
        } else {
            gp0Var3.m11820Y();
            gp0Var = gp0Var3;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2394g6 c2394g6 = new C2394g6(2);
            c2394g6.f18811e = av3Var2;
            c2394g6.f18812i = z3;
            c2394g6.f18808A = iconHorizontalPos;
            c2394g6.f18809B = function03;
            c2394g6.f18813v = i;
            c2394g6.f18814w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2394g6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingPhase2Content$lambda$0$0$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(17);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingPhase2Content$lambda$0$3$0(fb2 fb2Var, Function0 function0) {
        fb2Var.mo22815performHapticFeedbackCdsT49E(17);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingPhase2Content$lambda$1(av3 av3Var, boolean z, IconHorizontalPos iconHorizontalPos, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        PttTranscribingPhase2Content(av3Var, z, iconHorizontalPos, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PttTranscribingRightPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-706218400);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DictationPhase.Transcribing transcribing = DictationPhase.Transcribing.INSTANCE;
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Right;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(13);
                gp0Var.m11851o0(m11815Q);
            }
            BubblePTTComposable(null, transcribing, false, iconHorizontalPos, (Function0) m11815Q, gp0Var, 28080, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(26);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingRightPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttTranscribingRightPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PttTranscribingWithCancelLeftPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(22034355);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Left;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(11);
                gp0Var.m11851o0(m11815Q);
            }
            PttTranscribingPhase2Content(null, false, iconHorizontalPos, (Function0) m11815Q, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(23);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingWithCancelLeftPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttTranscribingWithCancelLeftPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PttTranscribingWithCancelRightPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-536755104);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            IconHorizontalPos iconHorizontalPos = IconHorizontalPos.Right;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(14);
                gp0Var.m11851o0(m11815Q);
            }
            PttTranscribingPhase2Content(null, false, iconHorizontalPos, (Function0) m11815Q, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(27);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PttTranscribingWithCancelRightPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        PttTranscribingWithCancelRightPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/BubbleRepairComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import androidx.compose.animation.core.C0056c;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import com.wispr.shared.flow.RepairKind;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.C2429h4;
import p000.C3223k5;
import p000.C3895y4;
import p000.av3;
import p000.b10;
import p000.c60;
import p000.e95;
import p000.ec4;
import p000.en2;
import p000.f75;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h60;
import p000.h92;
import p000.ha4;
import p000.i40;
import p000.i60;
import p000.j60;
import p000.ku4;
import p000.lg5;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.qa7;
import p000.qn3;
import p000.rg5;
import p000.si1;
import p000.t05;
import p000.tf4;
import p000.tf6;
import p000.vo0;
import p000.vy4;
import p000.w13;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a=\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\r\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0016²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/shared/flow/RepairKind;", "kind", "Lkotlin/Function0;", "", "onTapPermissionRepair", "onTapServiceUnresponsive", "BubbleRepairComposable", "(Lav3;Lcom/wispr/shared/flow/RepairKind;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "onTap", "RepairPermissionBubble", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "RepairServiceUnresponsiveBubble", "RepairRebindingBubble", "(Lav3;Lyo0;II)V", "BubbleRepairPermissionRevokedPreview", "(Lyo0;I)V", "BubbleRepairServiceUnresponsivePreview", "BubbleRepairRebindingPreview", "", "pulseAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleRepairComposableKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RepairKind.values().length];
            try {
                iArr[RepairKind.PermissionRevoked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RepairKind.ServiceUnresponsive.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RepairKind.Rebinding.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void BubbleRepairComposable(av3 av3Var, RepairKind repairKind, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        int i3;
        repairKind.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-382651963);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11828d(repairKind.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11836h(function02) ? 2048 : 1024;
        }
        int i5 = 3;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            int i6 = WhenMappings.$EnumSwitchMapping$0[repairKind.ordinal()];
            if (i6 == 1) {
                gp0Var.m11831e0(1638658418);
                RepairPermissionBubble(av3Var, function0, gp0Var, (i3 & 14) | ((i3 >> 3) & 112), 0);
                gp0Var.m11854q(false);
            } else if (i6 == 2) {
                gp0Var.m11831e0(1638663294);
                RepairServiceUnresponsiveBubble(av3Var, function02, gp0Var, (i3 & 14) | ((i3 >> 6) & 112), 0);
                gp0Var.m11854q(false);
            } else {
                if (i6 != 3) {
                    throw xp5.m20986r(1638656989, gp0Var, false);
                }
                gp0Var.m11831e0(1638668143);
                RepairRebindingBubble(av3Var, gp0Var, i3 & 14, 0);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2429h4 c2429h4 = new C2429h4(i5);
            c2429h4.f20123v = av3Var;
            c2429h4.f20119B = repairKind;
            c2429h4.f20124w = function0;
            c2429h4.f20118A = function02;
            c2429h4.f20121e = i;
            c2429h4.f20122i = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2429h4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRepairComposable$lambda$0(av3 av3Var, RepairKind repairKind, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        BubbleRepairComposable(av3Var, repairKind, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BubbleRepairPermissionRevokedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-954105129);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            RepairKind repairKind = RepairKind.PermissionRevoked;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(20);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(21);
                gp0Var.m11851o0(m11815Q2);
            }
            BubbleRepairComposable(null, repairKind, function0, (Function0) m11815Q2, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(28);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRepairPermissionRevokedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BubbleRepairPermissionRevokedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleRepairRebindingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-963808172);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            RepairKind repairKind = RepairKind.Rebinding;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(18);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(19);
                gp0Var.m11851o0(m11815Q2);
            }
            BubbleRepairComposable(null, repairKind, function0, (Function0) m11815Q2, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            j60 j60Var = new j60(i2);
            j60Var.f25431e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = j60Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRepairRebindingPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BubbleRepairRebindingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void BubbleRepairServiceUnresponsivePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(503455268);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            RepairKind repairKind = RepairKind.ServiceUnresponsive;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c60(16);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c60(17);
                gp0Var.m11851o0(m11815Q2);
            }
            BubbleRepairComposable(null, repairKind, function0, (Function0) m11815Q2, gp0Var, 3504, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(29);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleRepairServiceUnresponsivePreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BubbleRepairServiceUnresponsivePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
    
        if (r13 == p000.xo0.f42596a) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RepairPermissionBubble(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1024186186);
        int i5 = i2 & 1;
        int i6 = 2;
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
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.accessibility_repair_permission_description);
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.accessibility_repair_permission_action_label);
            av3 m17272q = nx3.m17272q(nx3.m17278w(tf4.m19418I(AbstractC0119b.m636o(av3Var3, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b), ColorKt.getFlowBubbleColor(), m10457b);
            boolean m11832f = gp0Var.m11832f(m20884w);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            b10 b10Var = new b10(i6);
            b10Var.f7369e = m20884w;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(b10Var);
            obj = b10Var;
            av3 m482d = AbstractC0074e.m482d(lg5.m16097c(m17272q, false, (Function1) obj), false, m20884w2, null, function0, 13);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m482d);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            i4 = 4;
            o40.m17399e(nf4.m16963r(C1966R.drawable.ic_alert_triangle, gp0Var, 0), null, qa7.m18207Q(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, null, gp0Var, 56, 120);
            gp0Var.m11854q(true);
            av3Var2 = av3Var3;
        } else {
            i4 = 4;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(i4);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairPermissionBubble$lambda$0$0(String str, rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1526f(str, rg5Var);
        AbstractC0443f.m1529i(rg5Var, 0);
        AbstractC0443f.m1531k(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairPermissionBubble$lambda$2(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        RepairPermissionBubble(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void RepairRebindingBubble(av3 av3Var, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1495752163);
        int i4 = i2 & 1;
        int i5 = 2;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var2.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        int i6 = 0;
        int i7 = 1;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            DpSize dpSize = DpSize.INSTANCE;
            e95 m10457b = f95.m10457b(dpSize.m22712getMediumD9Ej5fM());
            C0056c m20326x = vy4.m20326x(gp0Var2);
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new i60(i6);
                gp0Var2.m11851o0(m11815Q);
            }
            en2 m20308f = vy4.m20308f(m20326x, 1.0f, 0.55f, zx6.m21702H(zx6.m21706L((Function1) m11815Q), RepeatMode.f1155e, 4), gp0Var2, 29112);
            String m20884w = xe4.m20884w(gp0Var2, C1966R.string.accessibility_repair_rebinding_description);
            av3 m17272q = nx3.m17272q(nx3.m17278w(tf4.m19418I(AbstractC0119b.m636o(av3Var3, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b), ColorKt.getFlowBubbleColor(), m10457b);
            boolean m11832f = gp0Var2.m11832f(m20308f);
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj = m11815Q2;
            if (m11832f || m11815Q2 == tf6Var) {
                h60 h60Var = new h60(i5);
                h60Var.f20201e = m20308f;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(h60Var);
                obj = h60Var;
            }
            av3 m1095a = AbstractC0329d.m1095a(m17272q, (Function1) obj);
            boolean m11832f2 = gp0Var2.m11832f(m20884w);
            Object m11815Q3 = gp0Var2.m11815Q();
            Object obj2 = m11815Q3;
            if (m11832f2 || m11815Q3 == tf6Var) {
                b10 b10Var = new b10(i7);
                b10Var.f7369e = m20884w;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(b10Var);
                obj2 = b10Var;
            }
            av3 m16097c = lg5.m16097c(m1095a, false, (Function1) obj2);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m16097c);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            ku4.m15726a(AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), ColorKt.getVividPurple(), dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getPrimary800(), 0, 0.0f, gp0Var2, 0, 48);
            gp0 gp0Var3 = gp0Var2;
            gp0Var3.m11854q(true);
            gp0Var = gp0Var3;
        } else {
            gp0Var2.m11820Y();
            av3Var3 = av3Var2;
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(i7);
            c3223k5.f26662e = av3Var3;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairRebindingBubble$lambda$0$0(w13 w13Var) {
        w13Var.getClass();
        w13Var.f40898a = 1200;
        Float valueOf = Float.valueOf(1.0f);
        w13Var.m20340a(valueOf, 0);
        w13Var.m20340a(valueOf, RCHTTPStatusCodes.BAD_REQUEST);
        w13Var.m20340a(Float.valueOf(0.55f), 1200).f40001b = si1.f37591a;
        return Unit.f27308a;
    }

    private static final float RepairRebindingBubble$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairRebindingBubble$lambda$2$0(zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(RepairRebindingBubble$lambda$1(zt5Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairRebindingBubble$lambda$3$0(String str, rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1526f(str, rg5Var);
        AbstractC0443f.m1529i(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairRebindingBubble$lambda$5(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        RepairRebindingBubble(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009d, code lost:
    
        if (r5 == p000.xo0.f42596a) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RepairServiceUnresponsiveBubble(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(903048199);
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
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            e95 m10457b = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.accessibility_repair_unresponsive_description);
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.accessibility_repair_unresponsive_action_label);
            av3 m17272q = nx3.m17272q(nx3.m17278w(tf4.m19418I(AbstractC0119b.m636o(av3Var3, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b), ColorKt.getFlowBubbleColor(), m10457b);
            boolean m11832f = gp0Var.m11832f(m20884w);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            b10 b10Var = new b10(3);
            b10Var.f7369e = m20884w;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(b10Var);
            obj = b10Var;
            av3 m482d = AbstractC0074e.m482d(lg5.m16097c(m17272q, false, (Function1) obj), false, m20884w2, null, function0, 13);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m482d);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            av3Var2 = av3Var3;
            o40.m17399e(nf4.m16963r(C1966R.drawable.ic_retry, gp0Var, 0), null, qa7.m18207Q(AbstractC0119b.m636o(xu3Var, DimenKt.getFlowBubbleHeight()), DimenKt.getFlowBubbleIconPadding()), null, null, 0.0f, null, gp0Var, 56, 120);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(5);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairServiceUnresponsiveBubble$lambda$0$0(String str, rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1526f(str, rg5Var);
        AbstractC0443f.m1529i(rg5Var, 0);
        AbstractC0443f.m1531k(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairServiceUnresponsiveBubble$lambda$2(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        RepairServiceUnresponsiveBubble(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1.java =====
package com.wispr.p010ui.bubble.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.fb2;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.composable.SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1", m19201f = "SnoozeBubbleComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ fb2 $hapticFeedback;
    final /* synthetic */ boolean $isNearby;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1(boolean z, fb2 fb2Var, nv0<? super SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1> nv0Var) {
        super(2, nv0Var);
        this.$isNearby = z;
        this.$hapticFeedback = fb2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1(this.$isNearby, this.$hapticFeedback, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        if (this.$isNearby) {
            this.$hapticFeedback.mo22815performHapticFeedbackCdsT49E(16);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1.java =====
package com.wispr.p010ui.bubble.composable;

import androidx.compose.animation.core.C0054a;
import com.wispr.p010ui.bubble.SnoozeConstants;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.qs5;
import p000.ra0;
import p000.si1;
import p000.sz0;
import p000.te6;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.composable.SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1", m19201f = "SnoozeBubbleComposable.kt", m19202l = {72, LanguageOuterClass.Language.LANGUAGE_SINDHI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ boolean $isVisible;
    final /* synthetic */ float $slidePx;
    final /* synthetic */ C0054a $translationY;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1(boolean z, C0054a c0054a, float f, nv0<? super SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1> nv0Var) {
        super(2, nv0Var);
        this.$isVisible = z;
        this.$translationY = c0054a;
        this.$slidePx = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1(this.$isVisible, this.$translationY, this.$slidePx, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r12 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            boolean z = this.$isVisible;
            C0054a c0054a = this.$translationY;
            if (z) {
                Float f = new Float(0.0f);
                qs5 m21723b0 = zx6.m21723b0(0.55f, 400.0f, null, 4);
                this.label = 1;
                obj = C0054a.m393c(c0054a, f, m21723b0, null, this, 12);
            } else {
                Float f2 = new Float(this.$slidePx);
                te6 m21727d0 = zx6.m21727d0(SnoozeConstants.EXIT_DURATION_MS, 0, si1.f37592b, 2);
                this.label = 2;
                obj = C0054a.m393c(c0054a, f2, m21727d0, null, this, 12);
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            AbstractC3244b.m14748b(obj);
        } else {
            if (i != 2) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/composable/SnoozeBubbleComposableKt.java =====
package com.wispr.p010ui.bubble.composable;

import android.graphics.BlendModeColorFilter;
import androidx.compose.animation.core.AbstractC0055b;
import androidx.compose.animation.core.C0054a;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.aq5;
import p000.av3;
import p000.bf1;
import p000.c81;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.fb2;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.iq5;
import p000.ls2;
import p000.mf4;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.qn3;
import p000.t05;
import p000.t40;
import p000.tf6;
import p000.tj1;
import p000.v10;
import p000.v27;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aA\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\bH\u0003¢\u0006\u0004\b\r\u0010\f\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u001a²\u0006\f\u0010\u0018\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "isVisible", "isNearby", "", "gravityOffsetX", "gravityOffsetY", "", "SnoozeBubbleComposable", "(Lav3;ZZFFLyo0;II)V", "SnoozeBubblePreview", "(Lyo0;I)V", "SnoozeBubbleExpandedPreview", "Lbf1;", "SNOOZE_CIRCLE_DEFAULT", "F", "SNOOZE_CIRCLE_EXPANDED", "SNOOZE_BORDER_WIDTH", "SNOOZE_ICON_SIZE", "Lwk0;", "snoozeBorderColor", "J", "snoozeIconTint", "circleSize", "bgAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SnoozeBubbleComposableKt {
    private static final float SNOOZE_CIRCLE_DEFAULT = 60.0f;
    private static final float SNOOZE_CIRCLE_EXPANDED = 86.0f;
    private static final long snoozeBorderColor;
    private static final long snoozeIconTint;
    private static final float SNOOZE_BORDER_WIDTH = DpSize.INSTANCE.m22717getXxSmallD9Ej5fM();
    private static final float SNOOZE_ICON_SIZE = 28.0f;

    static {
        int i = wk0.f41521n;
        long j = wk0.f41513f;
        snoozeBorderColor = j;
        snoozeIconTint = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SnoozeBubbleComposable(av3 av3Var, boolean z, boolean z2, float f, float f2, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        float f3;
        int i6;
        float f4;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1804477916);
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
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z3 = z;
            i3 |= gp0Var.m11834g(z3) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z4 = z2;
                i3 |= gp0Var.m11834g(z4) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    f3 = f;
                    i3 |= gp0Var.m11826c(f3) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        f4 = f2;
                        i3 |= gp0Var.m11826c(f4) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                            xu3 xu3Var = xu3.f42743d;
                            av3 av3Var3 = i7 != 0 ? xu3Var : av3Var2;
                            boolean z5 = i8 != 0 ? true : z3;
                            if (i4 != 0) {
                                z4 = false;
                            }
                            float f5 = i5 != 0 ? 0.0f : f3;
                            float f6 = i6 != 0 ? 0.0f : f4;
                            c81 c81Var = (c81) gp0Var.m11840j(AbstractC0421m.f4870h);
                            fb2 fb2Var = (fb2) gp0Var.m11840j(AbstractC0421m.f4874l);
                            float f7 = SNOOZE_CIRCLE_EXPANDED;
                            float mo571k0 = c81Var.mo571k0(f7) * 2.0f;
                            Object m11815Q = gp0Var.m11815Q();
                            tf6 tf6Var = xo0.f42596a;
                            if (m11815Q == tf6Var) {
                                m11815Q = ls2.m16219a(mo571k0);
                                gp0Var.m11851o0(m11815Q);
                            }
                            C0054a c0054a = (C0054a) m11815Q;
                            Boolean valueOf = Boolean.valueOf(z4);
                            boolean m11836h = ((i3 & 896) == 256) | gp0Var.m11836h(fb2Var);
                            Object m11815Q2 = gp0Var.m11815Q();
                            if (m11836h || m11815Q2 == tf6Var) {
                                m11815Q2 = new SnoozeBubbleComposableKt$SnoozeBubbleComposable$1$1(z4, fb2Var, null);
                                gp0Var.m11851o0(m11815Q2);
                            }
                            tj1.m19490d(gp0Var, valueOf, (Function2) m11815Q2);
                            Boolean valueOf2 = Boolean.valueOf(z5);
                            boolean m11836h2 = ((i3 & 112) == 32) | gp0Var.m11836h(c0054a) | gp0Var.m11826c(mo571k0);
                            Object m11815Q3 = gp0Var.m11815Q();
                            if (m11836h2 || m11815Q3 == tf6Var) {
                                m11815Q3 = new SnoozeBubbleComposableKt$SnoozeBubbleComposable$2$1(z5, c0054a, mo571k0, null);
                                gp0Var.m11851o0(m11815Q3);
                            }
                            tj1.m19490d(gp0Var, valueOf2, (Function2) m11815Q3);
                            zt5 m397a = AbstractC0055b.m397a(z4 ? f7 : SNOOZE_CIRCLE_DEFAULT, zx6.m21723b0(0.7f, 500.0f, null, 4), "snoozeCircleSize", gp0Var, 432, 8);
                            zt5 m398b = AbstractC0055b.m398b(z4 ? 0.8f : 0.6f, zx6.m21723b0(0.7f, 500.0f, null, 4), "snoozeBgAlpha", gp0Var, 3120, 20);
                            av3 m636o = AbstractC0119b.m636o(AbstractC0329d.m1098d(av3Var3, SNOOZE_BORDER_WIDTH, SNOOZE_BORDER_WIDTH, SNOOZE_BORDER_WIDTH, f5, ((Number) c0054a.m394d()).floatValue() + f6, null, 524263), f7);
                            v10 v10Var = g26.f18678L;
                            qn3 m20769d = x40.m20769d(v10Var, false);
                            int hashCode = Long.hashCode(gp0Var.f19555T);
                            gj4 m11844l = gp0Var.m11844l();
                            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m636o);
                            vo0.f40536a.getClass();
                            Function0 function0 = C0370d.f4407b;
                            gp0Var.m11839i0();
                            if (gp0Var.f19554S) {
                                gp0Var.m11842k(function0);
                            } else {
                                gp0Var.m11857r0();
                            }
                            Function2 function2 = C0370d.f4412g;
                            ha4.m12129z(gp0Var, m20769d, function2);
                            Function2 function22 = C0370d.f4411f;
                            ha4.m12129z(gp0Var, m11844l, function22);
                            Integer valueOf3 = Integer.valueOf(hashCode);
                            Function2 function23 = C0370d.f4415j;
                            ha4.m12122s(gp0Var, valueOf3, function23);
                            Function1 function1 = C0370d.f4416k;
                            ha4.m12126w(gp0Var, function1);
                            Function2 function24 = C0370d.f4409d;
                            ha4.m12129z(gp0Var, m1010d, function24);
                            av3 m636o2 = AbstractC0119b.m636o(xu3Var, SnoozeBubbleComposable$lambda$4(m397a));
                            e95 e95Var = f95.f17898a;
                            boolean z6 = z4;
                            float f8 = f6;
                            boolean z7 = z5;
                            av3 m19341j = t40.m19341j(nx3.m17272q(nx3.m17278w(m636o2, e95Var), wk0.m20551c(SnoozeBubbleComposable$lambda$5(m398b), wk0.f41509b), np3.f32564O), SNOOZE_BORDER_WIDTH, snoozeBorderColor, e95Var);
                            qn3 m20769d2 = x40.m20769d(v10Var, false);
                            int hashCode2 = Long.hashCode(gp0Var.f19555T);
                            gj4 m11844l2 = gp0Var.m11844l();
                            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m19341j);
                            gp0Var.m11839i0();
                            if (gp0Var.f19554S) {
                                gp0Var.m11842k(function0);
                            } else {
                                gp0Var.m11857r0();
                            }
                            ha4.m12129z(gp0Var, m20769d2, function2);
                            ha4.m12129z(gp0Var, m11844l2, function22);
                            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
                            ha4.m12129z(gp0Var, m1010d2, function24);
                            mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_snooze, gp0Var, 0);
                            av3 m636o3 = AbstractC0119b.m636o(xu3Var, SNOOZE_ICON_SIZE);
                            long j = snoozeIconTint;
                            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(j), v27.m19943X(5));
                            e30 e30Var = new e30();
                            e30Var.f43479a = blendModeColorFilter;
                            e30Var.f16547b = j;
                            e30Var.f16548c = 5;
                            VarHandle.storeStoreFence();
                            o40.m17399e(m16963r, "Snooze", m636o3, null, null, SNOOZE_BORDER_WIDTH, e30Var, gp0Var, 1573304, 56);
                            gp0Var.m11854q(true);
                            gp0Var.m11854q(true);
                            f4 = f8;
                            z3 = z7;
                            av3Var2 = av3Var3;
                            f3 = f5;
                            z4 = z6;
                        } else {
                            gp0Var.m11820Y();
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                            iq5 iq5Var = new iq5();
                            iq5Var.f24986d = av3Var2;
                            iq5Var.f24987e = z3;
                            iq5Var.f24988i = z4;
                            iq5Var.f24989v = f3;
                            iq5Var.f24990w = f4;
                            iq5Var.f24984A = i;
                            iq5Var.f24985B = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = iq5Var;
                            return;
                        }
                        return;
                    }
                    f4 = f2;
                    if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                f3 = f;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                f4 = f2;
                if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            z4 = z2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            f3 = f;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            f4 = f2;
            if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z3 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z4 = z2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        f3 = f;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        f4 = f2;
        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    private static final float SnoozeBubbleComposable$lambda$4(zt5 zt5Var) {
        return ((bf1) zt5Var.getValue()).f7694d;
    }

    private static final float SnoozeBubbleComposable$lambda$5(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnoozeBubbleComposable$lambda$7(av3 av3Var, boolean z, boolean z2, float f, float f2, int i, int i2, yo0 yo0Var, int i3) {
        SnoozeBubbleComposable(av3Var, z, z2, f, f2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void SnoozeBubbleExpandedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1353307021);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            SnoozeBubbleComposable(null, true, true, SNOOZE_BORDER_WIDTH, SNOOZE_BORDER_WIDTH, gp0Var, 432, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(2);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnoozeBubbleExpandedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        SnoozeBubbleExpandedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SnoozeBubblePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-789526138);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            SnoozeBubbleComposable(null, true, false, SNOOZE_BORDER_WIDTH, SNOOZE_BORDER_WIDTH, gp0Var, 432, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(i2);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnoozeBubblePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        SnoozeBubblePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}
