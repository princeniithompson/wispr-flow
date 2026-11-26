
// ===== FILE: com/wispr/p010ui/settings/BubbleOpacityScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.material3.AbstractC0247d0;
import androidx.compose.material3.C0240a0;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.bubble.composable.BubbleComposableKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.shared.preferences.PreferenceKeys;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C0015ae;
import p000.C3423m6;
import p000.C3583q6;
import p000.C3693st;
import p000.C3950zm;
import p000.a60;
import p000.av3;
import p000.b60;
import p000.ba4;
import p000.bc3;
import p000.c60;
import p000.cd4;
import p000.d60;
import p000.db0;
import p000.e60;
import p000.ec4;
import p000.ek0;
import p000.f35;
import p000.f60;
import p000.fc3;
import p000.g26;
import p000.g60;
import p000.gc3;
import p000.gj4;
import p000.gn3;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.i40;
import p000.ib2;
import p000.ls2;
import p000.m95;
import p000.mn5;
import p000.mp6;
import p000.my4;
import p000.n95;
import p000.ny4;
import p000.o95;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.v63;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\r\u0010\u000e\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/settings/SettingsViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "BubbleOpacityScreen", "(Lcom/wispr/ui/settings/SettingsViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", PreferenceKeys.KEY_BUBBLE_OPACITY, "Lkotlin/Function1;", "onBubbleOpacityChanged", "BubbleOpacityComposable", "(FLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "BubbleOpacityScreenPreview", "(Lyo0;I)V", "", "BUBBLE_OPACITY_STEPS", "Ljava/util/List;", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleOpacityScreenKt {
    private static final List<Float> BUBBLE_OPACITY_STEPS = C3246b.m14801j(Float.valueOf(0.2f), Float.valueOf(0.4f), Float.valueOf(0.6f), Float.valueOf(0.8f), Float.valueOf(1.0f));

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BubbleOpacityComposable(float f, Function1<? super Float, Unit> function1, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        float f2;
        int i3;
        Function1<? super Float, Unit> function12;
        int i4;
        t05 m11860u;
        Function1<? super Float, Unit> function13;
        float f3;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1007081307);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            f2 = f;
        } else if ((i & 6) == 0) {
            f2 = f;
            i3 = (gp0Var.m11826c(f2) ? 4 : 2) | i;
        } else {
            f2 = f;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function12 = function1;
            i3 |= gp0Var.m11836h(function12) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
            }
            int i7 = 0;
            if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
                i4 = 2;
                gp0Var.m11820Y();
            } else {
                float f4 = i5 != 0 ? 0.8f : f2;
                tf6 tf6Var = xo0.f42596a;
                if (i6 != 0) {
                    Object m11815Q = gp0Var.m11815Q();
                    if (m11815Q == tf6Var) {
                        m11815Q = new C3693st(28);
                        gp0Var.m11851o0(m11815Q);
                    }
                    function13 = (Function1) m11815Q;
                } else {
                    function13 = function12;
                }
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11815Q2 == tf6Var) {
                    f3 = 0.8f;
                    m11815Q2 = new ug4(0L);
                    gp0Var.m11851o0(m11815Q2);
                } else {
                    f3 = 0.8f;
                }
                gy3 gy3Var = (gy3) m11815Q2;
                boolean z = (i3 & 14) == 4;
                Object m11815Q3 = gp0Var.m11815Q();
                if (z || m11815Q3 == tf6Var) {
                    List<Float> list = BUBBLE_OPACITY_STEPS;
                    int indexOf = list.indexOf(Float.valueOf(f4));
                    Integer valueOf = Integer.valueOf(indexOf);
                    if (indexOf < 0) {
                        valueOf = null;
                    }
                    m11815Q3 = Integer.valueOf(valueOf != null ? valueOf.intValue() : list.indexOf(Float.valueOf(f3)));
                    gp0Var.m11851o0(m11815Q3);
                }
                int intValue = ((Number) m11815Q3).intValue();
                d60 d60Var = new d60(i7);
                d60Var.f15666e = function0;
                d60Var.f15667i = gy3Var;
                d60Var.f15668v = function13;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(1812210529, d60Var, gp0Var);
                long j = wk0.f41513f;
                e60 e60Var = new e60();
                e60Var.f16708d = f4;
                e60Var.f16709e = intValue;
                e60Var.f16710i = function13;
                VarHandle.storeStoreFence();
                i4 = 2;
                ec4.m9965a(null, m12497E, null, null, null, 0, j, 0L, null, i13.m12497E(-1616836298, e60Var, gp0Var), gp0Var, 806879280, 445);
                f2 = f4;
                function12 = function13;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3950zm c3950zm = new C3950zm(i4);
                c3950zm.f44564e = f2;
                c3950zm.f44567w = function12;
                c3950zm.f44562A = function0;
                c3950zm.f44565i = i;
                c3950zm.f44566v = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3950zm;
                return;
            }
            return;
        }
        function12 = function1;
        if ((i & 384) == 0) {
        }
        int i72 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityComposable$lambda$0$0(float f) {
        return Unit.f27308a;
    }

    private static final long BubbleOpacityComposable$lambda$2(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void BubbleOpacityComposable$lambda$3(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityComposable$lambda$5(Function0 function0, gy3 gy3Var, Function1 function1, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22874getLambda$332296868$ui = ComposableSingletons$BubbleOpacityScreenKt.INSTANCE.m22874getLambda$332296868$ui();
            C3423m6 c3423m6 = new C3423m6(4);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1191465754, c3423m6, gp0Var);
            b60 b60Var = new b60(i2);
            b60Var.f7485e = function1;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(-616563375, b60Var, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m834a(m22874getLambda$332296868$ui, null, m12497E, m12497E2, 0.0f, null, ua6.m19769c(wk0.f41513f, 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 3462, 178);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r0 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit BubbleOpacityComposable$lambda$5$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long BubbleOpacityComposable$lambda$2 = BubbleOpacityComposable$lambda$2(gy3Var);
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
            TopBarBackNavIconKt.TopBarBackNavIcon(BubbleOpacityComposable$lambda$2, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityComposable$lambda$5$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        BubbleOpacityComposable$lambda$3(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r12 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit BubbleOpacityComposable$lambda$5$1(Function1 function1, o95 o95Var, yo0 yo0Var, int i) {
        Object obj;
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C0015ae c0015ae = new C0015ae(4);
            c0015ae.f388e = function1;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c0015ae);
            obj = c0015ae;
            AbstractC0242b.m855i((Function0) obj, null, false, null, null, qa7.m18216b(DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), ComposableSingletons$BubbleOpacityScreenKt.INSTANCE.getLambda$1020877006$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 382);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityComposable$lambda$5$1$0$0(Function1 function1) {
        function1.invoke(Float.valueOf(0.8f));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01e0, code lost:
    
        if (r8 == p000.xo0.f42596a) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit BubbleOpacityComposable$lambda$6(float f, int i, Function1 function1, cd4 cd4Var, yo0 yo0Var, int i2) {
        int i3;
        Object obj;
        cd4Var.getClass();
        if ((i2 & 6) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            av3 m18206P = qa7.m18206P(AbstractC0119b.f2069c, cd4Var);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18206P);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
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
            xu3 xu3Var = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), 200.0f);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m628g);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function12);
            ha4.m12129z(gp0Var, m1010d2, function24);
            BubbleComposableKt.BubbleComposable(zx6.m21732g(xu3Var, f), true, false, false, false, null, gp0Var, 432, 56);
            gp0Var.m11854q(true);
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m626e, dpSize.m22710getLargeD9Ej5fM(), 0.0f, 2);
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22712getMediumD9Ej5fM()), g26.f18684R, gp0Var, 48);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18209S);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m16404a, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function12);
            ha4.m12129z(gp0Var, m1010d3, function24);
            List<Float> list = BUBBLE_OPACITY_STEPS;
            h76.m12055d(gn3.m11743b(((Number) CollectionsKt.m14757N(list)).floatValue() * 100.0f) + "%", null, ColorKt.getNeutral500(), null, ba4.m2351j(14), null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 24576, 0, 262122);
            float f2 = (float) i;
            ek0 m16718b = my4.m16718b(0.0f, (float) (list.size() - 1));
            int size = list.size() + (-2);
            v63 v63Var = new v63(1.0f, true);
            C0240a0 c0240a0 = C0240a0.f3303a;
            mn5 m841d = C0240a0.m841d(ColorKt.getPrimary800(), ColorKt.getPrimary800(), ColorKt.getPrimary800(), wk0.m20551c(0.3f, ColorKt.getNeutral500()), wk0.m20551c(0.5f, ColorKt.getNeutral500()), gp0Var);
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            a60 a60Var = new a60(0);
            a60Var.f162e = function1;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(a60Var);
            obj = a60Var;
            AbstractC0247d0.m860a(f2, (Function1) obj, v63Var, false, m16718b, size, m841d, null, gp0Var, 0);
            h76.m12055d(gn3.m11743b(((Number) CollectionsKt.m14764U(list)).floatValue() * 100.0f) + "%", null, ColorKt.getNeutral500(), null, ba4.m2351j(14), null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 24576, 0, 262122);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityComposable$lambda$6$0$1$0$0(Function1 function1, float f) {
        int m11743b = gn3.m11743b(f);
        List<Float> list = BUBBLE_OPACITY_STEPS;
        function1.invoke(list.get(ny4.m17294f(m11743b, 0, C3246b.m14800i(list))));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityComposable$lambda$7(float f, Function1 function1, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BubbleOpacityComposable(f, function1, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final void BubbleOpacityScreen(SettingsViewModel settingsViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function02;
        gp0 gp0Var;
        gp0 gp0Var2;
        boolean z;
        boolean z2;
        int i4;
        function0.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(671013806);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var3.m11832f(settingsViewModel) : gp0Var3.m11836h(settingsViewModel)) {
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
            i3 |= gp0Var3.m11836h(function0) ? 32 : 16;
        }
        int i5 = 0;
        int i6 = 1;
        if (gp0Var3.m11817V(i3 & 1, (i3 & 19) != 18)) {
            gp0Var3.m11823a0();
            if ((i & 1) != 0 && !gp0Var3.m11801C()) {
                gp0Var3.m11820Y();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                mp6 m19815a = uh3.m19815a(gp0Var3);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                gp0 gp0Var4 = gp0Var3;
                settingsViewModel = (SettingsViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(SettingsViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                i3 &= -15;
                gp0Var2 = gp0Var4;
                gp0Var2.m11856r();
                uy3 m1665b = AbstractC0498a.m1665b(settingsViewModel.getBubbleOpacityStateFlow(), gp0Var2, 0);
                Unit unit = Unit.f27308a;
                int i7 = (i3 & 14) ^ 6;
                z = (i7 <= 4 && gp0Var2.m11836h(settingsViewModel)) || (i3 & 6) == 4;
                Object m11815Q = gp0Var2.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj = m11815Q;
                if (!z || m11815Q == tf6Var) {
                    f60 f60Var = new f60(i5);
                    f60Var.f17772e = settingsViewModel;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var);
                    obj = f60Var;
                }
                bc3.m2418a(unit, null, (Function1) obj, gp0Var2, 6);
                float BubbleOpacityScreen$lambda$0 = BubbleOpacityScreen$lambda$0(m1665b);
                z2 = (i7 <= 4 && gp0Var2.m11836h(settingsViewModel)) || (i3 & 6) == 4;
                Object m11815Q2 = gp0Var2.m11815Q();
                Object obj2 = m11815Q2;
                if (!z2 || m11815Q2 == tf6Var) {
                    f60 f60Var2 = new f60(i6);
                    f60Var2.f17772e = settingsViewModel;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var2);
                    obj2 = f60Var2;
                }
                gp0 gp0Var5 = gp0Var2;
                function02 = function0;
                BubbleOpacityComposable(BubbleOpacityScreen$lambda$0, (Function1) obj2, function02, gp0Var5, (i3 << 3) & 896, 0);
                gp0Var = gp0Var5;
            }
            gp0Var2 = gp0Var3;
            gp0Var2.m11856r();
            uy3 m1665b2 = AbstractC0498a.m1665b(settingsViewModel.getBubbleOpacityStateFlow(), gp0Var2, 0);
            Unit unit2 = Unit.f27308a;
            int i72 = (i3 & 14) ^ 6;
            if (i72 <= 4) {
            }
            Object m11815Q3 = gp0Var2.m11815Q();
            tf6 tf6Var2 = xo0.f42596a;
            Object obj3 = m11815Q3;
            if (!z) {
            }
            f60 f60Var3 = new f60(i5);
            f60Var3.f17772e = settingsViewModel;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(f60Var3);
            obj3 = f60Var3;
            bc3.m2418a(unit2, null, (Function1) obj3, gp0Var2, 6);
            float BubbleOpacityScreen$lambda$02 = BubbleOpacityScreen$lambda$0(m1665b2);
            if (i72 <= 4) {
            }
            Object m11815Q22 = gp0Var2.m11815Q();
            Object obj22 = m11815Q22;
            if (!z2) {
            }
            f60 f60Var22 = new f60(i6);
            f60Var22.f17772e = settingsViewModel;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(f60Var22);
            obj22 = f60Var22;
            gp0 gp0Var52 = gp0Var2;
            function02 = function0;
            BubbleOpacityComposable(BubbleOpacityScreen$lambda$02, (Function1) obj22, function02, gp0Var52, (i3 << 3) & 896, 0);
            gp0Var = gp0Var52;
        } else {
            function02 = function0;
            gp0Var = gp0Var3;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            g60 g60Var = new g60(i5);
            g60Var.f18816e = settingsViewModel;
            g60Var.f18817i = function02;
            g60Var.f18818v = i;
            g60Var.f18819w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = g60Var;
        }
    }

    private static final float BubbleOpacityScreen$lambda$0(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc3 BubbleOpacityScreen$lambda$1$0(SettingsViewModel settingsViewModel, final gc3 gc3Var) {
        gc3Var.getClass();
        settingsViewModel.loadScopedSettings();
        return new fc3() { // from class: com.wispr.ui.settings.BubbleOpacityScreenKt$BubbleOpacityScreen$lambda$1$0$$inlined$onPauseOrDispose$1
            @Override // p000.fc3
            public void runPauseOrOnDisposeEffect() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityScreen$lambda$2$0(SettingsViewModel settingsViewModel, float f) {
        settingsViewModel.setBubbleOpacity(f);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityScreen$lambda$3(SettingsViewModel settingsViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BubbleOpacityScreen(settingsViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BubbleOpacityScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-239343245);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(i2);
                gp0Var.m11851o0(m11815Q);
            }
            BubbleOpacityComposable(0.0f, null, (Function0) m11815Q, gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            i40 i40Var = new i40(16);
            i40Var.f21202e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = i40Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleOpacityScreenPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        BubbleOpacityScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/BubbleSizeScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.material3.AbstractC0247d0;
import androidx.compose.material3.C0240a0;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.SwitchColorsKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.shared.preferences.PreferenceKeys;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C0015ae;
import p000.C3423m6;
import p000.C3583q6;
import p000.a60;
import p000.av3;
import p000.b60;
import p000.ba4;
import p000.bc3;
import p000.c60;
import p000.c81;
import p000.cd4;
import p000.d60;
import p000.db0;
import p000.ec4;
import p000.ek0;
import p000.f35;
import p000.f60;
import p000.fc3;
import p000.g26;
import p000.g60;
import p000.gc3;
import p000.gj4;
import p000.gn3;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.i60;
import p000.ib2;
import p000.j60;
import p000.k60;
import p000.l60;
import p000.ls2;
import p000.m06;
import p000.m60;
import p000.m95;
import p000.mn5;
import p000.mp6;
import p000.mu5;
import p000.my4;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.ny4;
import p000.o40;
import p000.o95;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.v63;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u009d\u0001\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u0018\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/settings/SettingsViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "BubbleSizeScreen", "(Lcom/wispr/ui/settings/SettingsViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "bubbleMultiplier", "Lkotlin/Function1;", "onBubbleMultiplierChanged", "", PreferenceKeys.KEY_SHRINK_BUBBLE, "onShrinkBubbleChanged", PreferenceKeys.KEY_SHRINK_BUBBLE_TO_DOT, "onShrinkBubbleToDotChanged", PreferenceKeys.KEY_SHRINK_BUBBLE_IN_SEARCH, "onShrinkBubbleInSearchChanged", "BubbleSizeComposable", "(FLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "label", "checked", "onCheckedChange", "enabled", "ShrinkSettingRow", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;ZLyo0;II)V", "BubbleSizeScreenPreview", "(Lyo0;I)V", "", "BUBBLE_SIZE_STEPS", "Ljava/util/List;", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BubbleSizeScreenKt {
    private static final List<Float> BUBBLE_SIZE_STEPS = C3246b.m14801j(Float.valueOf(0.7f), Float.valueOf(0.85f), Float.valueOf(1.0f), Float.valueOf(1.15f));

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BubbleSizeComposable(float f, Function1<? super Float, Unit> function1, boolean z, Function1<? super Boolean, Unit> function12, boolean z2, Function1<? super Boolean, Unit> function13, boolean z3, Function1<? super Boolean, Unit> function14, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        float f2;
        int i3;
        Function1<? super Float, Unit> function15;
        int i4;
        boolean z4;
        int i5;
        Function1<? super Boolean, Unit> function16;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z5;
        Function1<? super Boolean, Unit> function17;
        boolean z6;
        Function1<? super Boolean, Unit> function18;
        t05 m11860u;
        Function1<? super Float, Unit> function19;
        Function1<? super Boolean, Unit> function110;
        Function1<? super Boolean, Unit> function111;
        Function1<? super Boolean, Unit> function112;
        Function1<? super Float, Unit> function113;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1289104746);
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
            f2 = f;
        } else if ((i & 6) == 0) {
            f2 = f;
            i3 = (gp0Var.m11826c(f2) ? 4 : 2) | i;
        } else {
            f2 = f;
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function15 = function1;
            i3 |= gp0Var.m11836h(function15) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z4 = z;
                i3 |= gp0Var.m11834g(z4) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function16 = function12;
                    i3 |= gp0Var.m11836h(function16) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= gp0Var.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= 196608;
                        } else if ((i & 196608) == 0) {
                            i3 |= gp0Var.m11836h(function13) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i9 = i12;
                            i3 |= gp0Var.m11834g(z3) ? 1048576 : 524288;
                            i10 = i2 & 128;
                            if (i10 == 0) {
                                i3 |= 12582912;
                            } else if ((i & 12582912) == 0) {
                                i11 = i10;
                                i3 |= gp0Var.m11836h(function14) ? 8388608 : 4194304;
                                if ((i & 100663296) == 0) {
                                    i3 |= gp0Var.m11836h(function0) ? 67108864 : 33554432;
                                }
                                int i14 = 1;
                                if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
                                    float f3 = i9 != 0 ? 1.0f : f2;
                                    tf6 tf6Var = xo0.f42596a;
                                    if (i13 != 0) {
                                        Object m11815Q = gp0Var.m11815Q();
                                        if (m11815Q == tf6Var) {
                                            m11815Q = new i60(4);
                                            gp0Var.m11851o0(m11815Q);
                                        }
                                        function19 = (Function1) m11815Q;
                                    } else {
                                        function19 = function15;
                                    }
                                    boolean z7 = i4 != 0 ? false : z4;
                                    if (i5 != 0) {
                                        Object m11815Q2 = gp0Var.m11815Q();
                                        if (m11815Q2 == tf6Var) {
                                            m11815Q2 = new i60(i14);
                                            gp0Var.m11851o0(m11815Q2);
                                        }
                                        function110 = (Function1) m11815Q2;
                                    } else {
                                        function110 = function16;
                                    }
                                    boolean z8 = i6 != 0 ? false : z2;
                                    if (i7 != 0) {
                                        Object m11815Q3 = gp0Var.m11815Q();
                                        if (m11815Q3 == tf6Var) {
                                            m11815Q3 = new i60(2);
                                            gp0Var.m11851o0(m11815Q3);
                                        }
                                        function111 = (Function1) m11815Q3;
                                    } else {
                                        function111 = function13;
                                    }
                                    boolean z9 = i8 != 0 ? false : z3;
                                    if (i11 != 0) {
                                        Object m11815Q4 = gp0Var.m11815Q();
                                        if (m11815Q4 == tf6Var) {
                                            m11815Q4 = new i60(3);
                                            gp0Var.m11851o0(m11815Q4);
                                        }
                                        function112 = (Function1) m11815Q4;
                                    } else {
                                        function112 = function14;
                                    }
                                    Object m11815Q5 = gp0Var.m11815Q();
                                    if (m11815Q5 == tf6Var) {
                                        function113 = function19;
                                        m11815Q5 = new ug4(0L);
                                        gp0Var.m11851o0(m11815Q5);
                                    } else {
                                        function113 = function19;
                                    }
                                    gy3 gy3Var = (gy3) m11815Q5;
                                    boolean z10 = (i3 & 14) == 4;
                                    Object m11815Q6 = gp0Var.m11815Q();
                                    if (z10 || m11815Q6 == tf6Var) {
                                        Iterator<Float> it = BUBBLE_SIZE_STEPS.iterator();
                                        int i15 = 0;
                                        while (true) {
                                            if (!it.hasNext()) {
                                                i15 = -1;
                                                break;
                                            } else if (it.next().floatValue() == f3) {
                                                break;
                                            } else {
                                                i15++;
                                            }
                                        }
                                        m11815Q6 = Integer.valueOf(i15 >= 0 ? i15 : 0);
                                        gp0Var.m11851o0(m11815Q6);
                                    }
                                    int intValue = ((Number) m11815Q6).intValue();
                                    d60 d60Var = new d60(1);
                                    d60Var.f15666e = function0;
                                    d60Var.f15667i = gy3Var;
                                    Function1<? super Float, Unit> function114 = function113;
                                    d60Var.f15668v = function114;
                                    VarHandle.storeStoreFence();
                                    C0303a m12497E = i13.m12497E(38944806, d60Var, gp0Var);
                                    long j = wk0.f41513f;
                                    l60 l60Var = new l60();
                                    l60Var.f29881d = f3;
                                    l60Var.f29882e = z7;
                                    l60Var.f29883i = function110;
                                    l60Var.f29884v = z8;
                                    l60Var.f29885w = function111;
                                    l60Var.f29877A = z9;
                                    l60Var.f29878B = function112;
                                    l60Var.f29879L = intValue;
                                    l60Var.f29880M = function114;
                                    VarHandle.storeStoreFence();
                                    Function1<? super Boolean, Unit> function115 = function111;
                                    Function1<? super Boolean, Unit> function116 = function112;
                                    ec4.m9965a(null, m12497E, null, null, null, 0, j, 0L, null, i13.m12497E(-1037154309, l60Var, gp0Var), gp0Var, 806879280, 445);
                                    function16 = function110;
                                    function15 = function114;
                                    f2 = f3;
                                    z5 = z8;
                                    z4 = z7;
                                    function17 = function115;
                                    z6 = z9;
                                    function18 = function116;
                                } else {
                                    gp0Var.m11820Y();
                                    z5 = z2;
                                    function17 = function13;
                                    z6 = z3;
                                    function18 = function14;
                                }
                                m11860u = gp0Var.m11860u();
                                if (m11860u != null) {
                                    m60 m60Var = new m60();
                                    m60Var.f30982d = f2;
                                    m60Var.f30983e = function15;
                                    m60Var.f30984i = z4;
                                    m60Var.f30985v = function16;
                                    m60Var.f30986w = z5;
                                    m60Var.f30976A = function17;
                                    m60Var.f30977B = z6;
                                    m60Var.f30978L = function18;
                                    m60Var.f30979M = function0;
                                    m60Var.f30980N = i;
                                    m60Var.f30981O = i2;
                                    VarHandle.storeStoreFence();
                                    m11860u.f38135d = m60Var;
                                    return;
                                }
                                return;
                            }
                            i11 = i10;
                            if ((i & 100663296) == 0) {
                            }
                            int i142 = 1;
                            if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u != null) {
                            }
                        }
                        i9 = i12;
                        i10 = i2 & 128;
                        if (i10 == 0) {
                        }
                        i11 = i10;
                        if ((i & 100663296) == 0) {
                        }
                        int i1422 = 1;
                        if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                        }
                    }
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    i9 = i12;
                    i10 = i2 & 128;
                    if (i10 == 0) {
                    }
                    i11 = i10;
                    if ((i & 100663296) == 0) {
                    }
                    int i14222 = 1;
                    if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                function16 = function12;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                i9 = i12;
                i10 = i2 & 128;
                if (i10 == 0) {
                }
                i11 = i10;
                if ((i & 100663296) == 0) {
                }
                int i142222 = 1;
                if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            z4 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function16 = function12;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            i9 = i12;
            i10 = i2 & 128;
            if (i10 == 0) {
            }
            i11 = i10;
            if ((i & 100663296) == 0) {
            }
            int i1422222 = 1;
            if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        function15 = function1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z4 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function16 = function12;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        i9 = i12;
        i10 = i2 & 128;
        if (i10 == 0) {
        }
        i11 = i10;
        if ((i & 100663296) == 0) {
        }
        int i14222222 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 38347923) != 38347922)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$0$0(float f) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$1$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$10(float f, Function1 function1, boolean z, Function1 function12, boolean z2, Function1 function13, boolean z3, Function1 function14, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BubbleSizeComposable(f, function1, z, function12, z2, function13, z3, function14, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$2$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$3$0(boolean z) {
        return Unit.f27308a;
    }

    private static final long BubbleSizeComposable$lambda$5(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void BubbleSizeComposable$lambda$6(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$8(Function0 function0, gy3 gy3Var, Function1 function1, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22875getLambda$1869371359$ui = ComposableSingletons$BubbleSizeScreenKt.INSTANCE.m22875getLambda$1869371359$ui();
            C3423m6 c3423m6 = new C3423m6(5);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-888620577, c3423m6, gp0Var);
            b60 b60Var = new b60(i2);
            b60Var.f7485e = function1;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(605583894, b60Var, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m834a(m22875getLambda$1869371359$ui, null, m12497E, m12497E2, 0.0f, null, ua6.m19769c(wk0.f41513f, 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 3462, 178);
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
    public static final Unit BubbleSizeComposable$lambda$8$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long BubbleSizeComposable$lambda$5 = BubbleSizeComposable$lambda$5(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(3);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(BubbleSizeComposable$lambda$5, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$8$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        BubbleSizeComposable$lambda$6(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r12 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit BubbleSizeComposable$lambda$8$1(Function1 function1, o95 o95Var, yo0 yo0Var, int i) {
        Object obj;
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C0015ae c0015ae = new C0015ae(5);
            c0015ae.f388e = function1;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c0015ae);
            obj = c0015ae;
            AbstractC0242b.m855i((Function0) obj, null, false, null, null, qa7.m18216b(DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2), ComposableSingletons$BubbleSizeScreenKt.INSTANCE.getLambda$1067452307$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 382);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$8$1$0$0(Function1 function1) {
        function1.invoke(Float.valueOf(0.85f));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$9(float f, boolean z, Function1 function1, boolean z2, Function1 function12, boolean z3, Function1 function13, int i, Function1 function14, cd4 cd4Var, yo0 yo0Var, int i2) {
        int i3;
        cd4Var.getClass();
        if ((i2 & 6) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            av3 m18206P = qa7.m18206P(AbstractC0119b.f2069c, cd4Var);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18206P);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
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
            Function1 function15 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function15);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            mu5 mu5Var = AbstractC0421m.f4870h;
            c81 c81Var = (c81) gp0Var.m11840j(mu5Var);
            boolean m11832f = gp0Var.m11832f(c81Var) | gp0Var.m11826c(f);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                m11815Q = o40.m17395a(c81Var.getDensity() * f, c81Var.mo567f0());
                gp0Var.m11851o0(m11815Q);
            }
            c81 c81Var2 = (c81) m11815Q;
            xu3 xu3Var = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), 200.0f);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m628g);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function15);
            ha4.m12129z(gp0Var, m1010d2, function24);
            nx3.m17255f(mu5Var.mo16702a(c81Var2), ComposableSingletons$BubbleSizeScreenKt.INSTANCE.getLambda$1813961527$ui(), gp0Var, 56);
            gp0Var.m11854q(true);
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m626e, dpSize.m22710getLargeD9Ej5fM(), 0.0f, 2);
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22712getMediumD9Ej5fM()), g26.f18684R, gp0Var, 48);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18209S);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m16404a, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function15);
            ha4.m12129z(gp0Var, m1010d3, function24);
            h76.m12055d("A", null, ColorKt.getNeutral500(), null, ba4.m2351j(14), null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 24582, 0, 262122);
            float f2 = i;
            List<Float> list = BUBBLE_SIZE_STEPS;
            ek0 m16718b = my4.m16718b(0.0f, list.size() - 1);
            int size = list.size() - 2;
            v63 v63Var = new v63(1.0f, true);
            C0240a0 c0240a0 = C0240a0.f3303a;
            mn5 m841d = C0240a0.m841d(ColorKt.getPrimary800(), ColorKt.getPrimary800(), ColorKt.getPrimary800(), wk0.m20551c(0.3f, ColorKt.getNeutral500()), wk0.m20551c(0.5f, ColorKt.getNeutral500()), gp0Var);
            boolean m11832f2 = gp0Var.m11832f(function14);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj = m11815Q2;
            if (m11832f2 || m11815Q2 == tf6Var) {
                a60 a60Var = new a60(1);
                a60Var.f162e = function14;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(a60Var);
                obj = a60Var;
            }
            AbstractC0247d0.m860a(f2, (Function1) obj, v63Var, false, m16718b, size, m841d, null, gp0Var, 0);
            h76.m12055d("A", null, ColorKt.getNeutral500(), null, ba4.m2351j(24), null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 24582, 0, 262122);
            gp0Var.m11854q(true);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            ShrinkSettingRow("Shrink the bubble when not in use", z, function1, false, gp0Var, 6, 8);
            ShrinkSettingRow("Shrink to a dot", z2, function12, z, gp0Var, 6, 0);
            ShrinkSettingRow("Shrink the bubble in search fields", z3, function13, z, gp0Var, 6, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeComposable$lambda$9$0$2$0$0(Function1 function1, float f) {
        int m11743b = gn3.m11743b(f);
        List<Float> list = BUBBLE_SIZE_STEPS;
        function1.invoke(list.get(ny4.m17294f(m11743b, 0, C3246b.m14800i(list))));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if ((r21 & 1) != 0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BubbleSizeScreen(SettingsViewModel settingsViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        SettingsViewModel settingsViewModel2;
        gp0 gp0Var;
        int i4;
        SettingsViewModel settingsViewModel3 = settingsViewModel;
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1746080250);
        int i5 = 2;
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var2.m11832f(settingsViewModel3) : gp0Var2.m11836h(settingsViewModel3)) {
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
            i3 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        int i6 = i3;
        if (gp0Var2.m11817V(i6 & 1, (i6 & 19) != 18)) {
            gp0Var2.m11823a0();
            if ((i & 1) == 0 || gp0Var2.m11801C()) {
                if ((i2 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var2);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        settingsViewModel3 = (SettingsViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(SettingsViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var2), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                        i6 &= -15;
                    }
                }
                settingsViewModel2 = settingsViewModel3;
                gp0Var2.m11856r();
                uy3 m1665b = AbstractC0498a.m1665b(settingsViewModel2.getBubbleSizeStateFlow(), gp0Var2, 0);
                uy3 m1665b2 = AbstractC0498a.m1665b(settingsViewModel2.getShrinkBubbleStateFlow(), gp0Var2, 0);
                uy3 m1665b3 = AbstractC0498a.m1665b(settingsViewModel2.getShrinkBubbleToDotStateFlow(), gp0Var2, 0);
                uy3 m1665b4 = AbstractC0498a.m1665b(settingsViewModel2.getShrinkBubbleInSearchStateFlow(), gp0Var2, 0);
                Unit unit = Unit.f27308a;
                int i7 = (i6 & 14) ^ 6;
                boolean z = (i7 > 4 && gp0Var2.m11836h(settingsViewModel2)) || (i6 & 6) == 4;
                Object m11815Q = gp0Var2.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj = m11815Q;
                if (z || m11815Q == tf6Var) {
                    f60 f60Var = new f60(i5);
                    f60Var.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var);
                    obj = f60Var;
                }
                bc3.m2418a(unit, null, (Function1) obj, gp0Var2, 6);
                float BubbleSizeScreen$lambda$0 = BubbleSizeScreen$lambda$0(m1665b);
                boolean z2 = (i7 > 4 && gp0Var2.m11836h(settingsViewModel2)) || (i6 & 6) == 4;
                Object m11815Q2 = gp0Var2.m11815Q();
                Object obj2 = m11815Q2;
                if (z2 || m11815Q2 == tf6Var) {
                    f60 f60Var2 = new f60(3);
                    f60Var2.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var2);
                    obj2 = f60Var2;
                }
                Function1 function1 = (Function1) obj2;
                boolean BubbleSizeScreen$lambda$1 = BubbleSizeScreen$lambda$1(m1665b2);
                int i8 = 4;
                boolean z3 = (i7 > 4 && gp0Var2.m11836h(settingsViewModel2)) || (i6 & 6) == 4;
                Object m11815Q3 = gp0Var2.m11815Q();
                Object obj3 = m11815Q3;
                if (z3 || m11815Q3 == tf6Var) {
                    f60 f60Var3 = new f60(i8);
                    f60Var3.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var3);
                    obj3 = f60Var3;
                }
                Function1 function12 = (Function1) obj3;
                boolean BubbleSizeScreen$lambda$2 = BubbleSizeScreen$lambda$2(m1665b3);
                boolean z4 = (i7 > 4 && gp0Var2.m11836h(settingsViewModel2)) || (i6 & 6) == 4;
                Object m11815Q4 = gp0Var2.m11815Q();
                Object obj4 = m11815Q4;
                if (z4 || m11815Q4 == tf6Var) {
                    f60 f60Var4 = new f60(5);
                    f60Var4.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var4);
                    obj4 = f60Var4;
                }
                Function1 function13 = (Function1) obj4;
                boolean BubbleSizeScreen$lambda$3 = BubbleSizeScreen$lambda$3(m1665b4);
                boolean z5 = (i7 > 4 && gp0Var2.m11836h(settingsViewModel2)) || (i6 & 6) == 4;
                Object m11815Q5 = gp0Var2.m11815Q();
                Object obj5 = m11815Q5;
                if (z5 || m11815Q5 == tf6Var) {
                    f60 f60Var5 = new f60(6);
                    f60Var5.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var5);
                    obj5 = f60Var5;
                }
                BubbleSizeComposable(BubbleSizeScreen$lambda$0, function1, BubbleSizeScreen$lambda$1, function12, BubbleSizeScreen$lambda$2, function13, BubbleSizeScreen$lambda$3, (Function1) obj5, function0, gp0Var2, (i6 << 21) & 234881024, 0);
                gp0Var = gp0Var2;
            } else {
                gp0Var2.m11820Y();
            }
        } else {
            gp0Var2.m11820Y();
            settingsViewModel2 = settingsViewModel3;
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            g60 g60Var = new g60(1);
            g60Var.f18816e = settingsViewModel2;
            g60Var.f18817i = function0;
            g60Var.f18818v = i;
            g60Var.f18819w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = g60Var;
        }
    }

    private static final float BubbleSizeScreen$lambda$0(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final boolean BubbleSizeScreen$lambda$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final boolean BubbleSizeScreen$lambda$2(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final boolean BubbleSizeScreen$lambda$3(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc3 BubbleSizeScreen$lambda$4$0(SettingsViewModel settingsViewModel, final gc3 gc3Var) {
        gc3Var.getClass();
        settingsViewModel.loadScopedSettings();
        return new fc3() { // from class: com.wispr.ui.settings.BubbleSizeScreenKt$BubbleSizeScreen$lambda$4$0$$inlined$onPauseOrDispose$1
            @Override // p000.fc3
            public void runPauseOrOnDisposeEffect() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeScreen$lambda$5$0(SettingsViewModel settingsViewModel, float f) {
        settingsViewModel.setBubbleSize(f);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeScreen$lambda$6$0(SettingsViewModel settingsViewModel, boolean z) {
        settingsViewModel.toggleShrinkBubble(z);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeScreen$lambda$7$0(SettingsViewModel settingsViewModel, boolean z) {
        settingsViewModel.toggleShrinkBubbleToDot(z);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeScreen$lambda$8$0(SettingsViewModel settingsViewModel, boolean z) {
        settingsViewModel.toggleShrinkBubbleInSearch(z);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleSizeScreen$lambda$9(SettingsViewModel settingsViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        BubbleSizeScreen(settingsViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BubbleSizeScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-439838879);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c60(22);
                gp0Var.m11851o0(m11815Q);
            }
            BubbleSizeComposable(0.0f, null, false, null, false, null, false, null, (Function0) m11815Q, gp0Var, 100663296, ColorExtractionConstants.COLOR_COMPONENT_MASK);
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
    public static final Unit BubbleSizeScreenPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        BubbleSizeScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void ShrinkSettingRow(String str, boolean z, Function1<? super Boolean, Unit> function1, boolean z2, yo0 yo0Var, int i, int i2) {
        int i3;
        boolean z3;
        String str2;
        boolean z4;
        Function1<? super Boolean, Unit> function12;
        boolean z5;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1991878199);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function1) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z3 = z2;
            i3 |= gp0Var.m11834g(z3) ? 2048 : 1024;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                str2 = str;
                z4 = z;
                function12 = function1;
                gp0Var.m11820Y();
                z5 = z3;
            } else {
                boolean z6 = i4 != 0 ? true : z3;
                av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 1.0f);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18208R = qa7.m18208R(m626e, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM());
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41615g, g26.f18684R, gp0Var, 54);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18208R);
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
                int i5 = i3;
                h76.m12055d(str, new v63(1.0f, true), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getMenuItemTitleStyle(), gp0Var, i3 & 14, 0, 131068);
                str2 = str;
                gp0Var = gp0Var;
                z4 = z;
                function12 = function1;
                z5 = z6;
                m06.m16352a(z4, function12, null, z5, SwitchColorsKt.flowSwitchColors(gp0Var, 0), gp0Var, ((i5 >> 3) & 126) | (57344 & (i5 << 3)), 76);
                gp0Var.m11854q(true);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                k60 k60Var = new k60();
                k60Var.f26699d = str2;
                k60Var.f26700e = z4;
                k60Var.f26701i = function12;
                k60Var.f26702v = z5;
                k60Var.f26703w = i;
                k60Var.f26698A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = k60Var;
                return;
            }
            return;
        }
        z3 = z2;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShrinkSettingRow$lambda$1(String str, boolean z, Function1 function1, boolean z2, int i, int i2, yo0 yo0Var, int i3) {
        ShrinkSettingRow(str, z, function1, z2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/ComposableSingletons$BubbleOpacityScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3582q5;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.o95;
import p000.u52;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$BubbleOpacityScreenKt {
    public static final ComposableSingletons$BubbleOpacityScreenKt INSTANCE = new ComposableSingletons$BubbleOpacityScreenKt();

    /* renamed from: lambda$-332296868, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45040lambda$332296868 = new C0303a(false, -332296868, new C3601qo(27));
    private static u52 lambda$1020877006 = new C0303a(false, 1020877006, new C3582q5(8));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1020877006$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Reset", null, ColorKt.getPrimary800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__332296868$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Flow Bubble Opacity", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-332296868$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22874getLambda$332296868$ui() {
        return f45040lambda$332296868;
    }

    public final u52 getLambda$1020877006$ui() {
        return lambda$1020877006;
    }
}

// ===== FILE: com/wispr/p010ui/settings/ComposableSingletons$BubbleSizeScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.bubble.composable.BubbleComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3582q5;
import p000.C3601qo;
import p000.gp0;
import p000.h76;
import p000.o95;
import p000.u52;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$BubbleSizeScreenKt {
    public static final ComposableSingletons$BubbleSizeScreenKt INSTANCE = new ComposableSingletons$BubbleSizeScreenKt();

    /* renamed from: lambda$-1869371359, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45041lambda$1869371359 = new C0303a(false, -1869371359, new C3601qo(28));
    private static u52 lambda$1067452307 = new C0303a(false, 1067452307, new C3582q5(9));
    private static Function2<yo0, Integer, Unit> lambda$1813961527 = new C0303a(false, 1813961527, new C3601qo(29));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1067452307$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Reset", null, ColorKt.getPrimary800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1813961527$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            BubbleComposableKt.BubbleComposable(null, true, false, false, false, null, gp0Var, 432, 57);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1869371359$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Flow Bubble Size", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1869371359$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22875getLambda$1869371359$ui() {
        return f45041lambda$1869371359;
    }

    public final u52 getLambda$1067452307$ui() {
        return lambda$1067452307;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1813961527$ui() {
        return lambda$1813961527;
    }
}

// ===== FILE: com/wispr/p010ui/settings/ComposableSingletons$SettingsScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.a36;
import p000.c86;
import p000.do0;
import p000.gp0;
import p000.h76;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$SettingsScreenKt {
    public static final ComposableSingletons$SettingsScreenKt INSTANCE = new ComposableSingletons$SettingsScreenKt();

    /* renamed from: lambda$-1388797704, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45042lambda$1388797704 = new C0303a(false, -1388797704, new do0(24));
    private static Function2<yo0, Integer, Unit> lambda$1524609247 = new C0303a(false, 1524609247, new do0(25));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1524609247$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("This will disable cross-device sync for Scratchpad on Desktop and iOS. Transcripts will not be stored on Wispr's servers.", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 130046);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1388797704$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Settings", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1388797704$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22876getLambda$1388797704$ui() {
        return f45042lambda$1388797704;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1524609247$ui() {
        return lambda$1524609247;
    }
}

// ===== FILE: com/wispr/p010ui/settings/LanguagesScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.composable.LanguageSelectorComposableKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.shared.language.Language;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C0015ae;
import p000.C2303f4;
import p000.C3498o4;
import p000.C3638rf;
import p000.a50;
import p000.av3;
import p000.b60;
import p000.bc3;
import p000.bp2;
import p000.cd4;
import p000.ch2;
import p000.db0;
import p000.ec4;
import p000.eg0;
import p000.f20;
import p000.f35;
import p000.f60;
import p000.fc3;
import p000.g26;
import p000.g60;
import p000.gc3;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.i53;
import p000.ib2;
import p000.j53;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.ol0;
import p000.p02;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.sj2;
import p000.t05;
import p000.tf6;
import p000.u26;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.vc2;
import p000.vo0;
import p000.vw0;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aw\u0010\u0011\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0019²\u0006\u0012\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/settings/SettingsViewModel;", "viewModel", "Lkotlin/Function0;", "", "onBackPressed", "LanguagesScreen", "(Lcom/wispr/ui/settings/SettingsViewModel;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "Lcom/wispr/shared/language/Language;", "allLanguages", "selectedLanguages", "", "isEditMode", "Lkotlin/Function1;", "onEditModeChange", "onLanguageToggle", "onSavePressed", "LanguagesComposable", "(Ljava/util/List;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "LanguagesComposableViewModePreview", "(Lyo0;I)V", "LanguagesComposableEditModePreview", "draftLanguages", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LanguagesScreenKt {
    public static final void LanguagesComposable(List<Language> list, List<Language> list2, boolean z, Function1<? super Boolean, Unit> function1, Function1<? super Language, Unit> function12, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        list.getClass();
        list2.getClass();
        function1.getClass();
        function12.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-574118936);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? gp0Var2.m11832f(list2) : gp0Var2.m11836h(list2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11834g(z) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var2.m11836h(function12) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i2 |= gp0Var2.m11836h(function02) ? 1048576 : 524288;
        }
        int i4 = 0;
        if (gp0Var2.m11817V(i2 & 1, (599187 & i2) != 599186)) {
            Object m11815Q = gp0Var2.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new ug4(0L);
                gp0Var2.m11851o0(m11815Q);
            }
            i53 i53Var = new i53(i4);
            i53Var.f21246e = z;
            i53Var.f21247i = function1;
            i53Var.f21248v = function0;
            i53Var.f21249w = (gy3) m11815Q;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-964875612, i53Var, gp0Var2);
            long j = wk0.f41513f;
            j53 j53Var = new j53();
            j53Var.f25402d = list;
            j53Var.f25403e = list2;
            j53Var.f25404i = z;
            j53Var.f25405v = function12;
            j53Var.f25406w = function1;
            j53Var.f25401A = function02;
            VarHandle.storeStoreFence();
            gp0Var = gp0Var2;
            i3 = 2;
            ec4.m9965a(null, m12497E, null, null, null, 0, j, 0L, null, i13.m12497E(388702585, j53Var, gp0Var2), gp0Var, 806879280, 445);
        } else {
            gp0Var = gp0Var2;
            i3 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            eg0 eg0Var = new eg0(i3);
            eg0Var.f16972v = list;
            eg0Var.f16965A = list2;
            eg0Var.f16970e = z;
            eg0Var.f16966B = function1;
            eg0Var.f16967L = function12;
            eg0Var.f16973w = function0;
            eg0Var.f16968M = function02;
            eg0Var.f16971i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = eg0Var;
        }
    }

    private static final long LanguagesComposable$lambda$1(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void LanguagesComposable$lambda$2(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$3(boolean z, Function1 function1, Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            int i3 = z ? C1966R.string.language_selector_edit_title : C1966R.string.language_selector_title;
            sj2 sj2Var = new sj2(14);
            sj2Var.f37617e = i3;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(983241631, sj2Var, gp0Var);
            i53 i53Var = new i53(i2);
            i53Var.f21246e = z;
            i53Var.f21247i = function1;
            i53Var.f21248v = function0;
            i53Var.f21249w = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(109576029, i53Var, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m834a(m12497E, null, m12497E2, null, 0.0f, null, ua6.m19769c(wk0.f41513f, 0L, 0L, 0L, 0L, 0L, gp0Var, 62), gp0Var, 390, 186);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$3$0(int i, yo0 yo0Var, int i2) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            h76.m12055d(xe4.m20884w(gp0Var, i), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getScreenTitleStyle(), gp0Var, 0, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (r0 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit LanguagesComposable$lambda$3$1(boolean z, Function1 function1, Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long LanguagesComposable$lambda$1 = LanguagesComposable$lambda$1(gy3Var);
            boolean m11834g = gp0Var.m11834g(z) | gp0Var.m11832f(function1) | gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11834g) {
                obj = m11815Q;
            }
            C3638rf c3638rf = new C3638rf(i2);
            c3638rf.f36462e = z;
            c3638rf.f36464v = function1;
            c3638rf.f36463i = function0;
            c3638rf.f36465w = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3638rf);
            obj = c3638rf;
            TopBarBackNavIconKt.TopBarBackNavIcon(LanguagesComposable$lambda$1, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$3$1$0$0(boolean z, Function1 function1, Function0 function0, gy3 gy3Var, long j) {
        LanguagesComposable$lambda$2(gy3Var, j);
        if (z) {
            function1.invoke(Boolean.FALSE);
        } else {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$4(List list, List list2, boolean z, Function1 function1, Function1 function12, Function0 function0, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        cd4Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            av3 m18206P = qa7.m18206P(AbstractC0119b.f2069c, cd4Var);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18206P);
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
            av3 m621c = ColumnScopeInstance.f2043a.m621c(xu3.f42743d, 1.0f, true);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m621c);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function13);
            ha4.m12129z(gp0Var, m1010d2, function24);
            int i3 = 3;
            f20 f20Var = new f20(i3);
            f20Var.f17640e = function12;
            f20Var.f17641i = list2;
            f20Var.f17642v = function0;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-1874447837, f20Var, gp0Var);
            b60 b60Var = new b60(i3);
            b60Var.f7485e = function12;
            VarHandle.storeStoreFence();
            LanguageSelectorComposableKt.m22827LanguageSelectorComposableeKw1uXw(null, list, list2, z, function1, null, m12497E, i13.m12497E(227380708, b60Var, gp0Var), DimenKt.getLanguageSelectorEditModeBottomPadding(), gp0Var, 14155776, 33);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$4$0$0$0(Function1 function1, List list, Function0 function0, a50 a50Var, yo0 yo0Var, int i) {
        a50Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(m626e, 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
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
            av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.language_selector_add_more);
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                C0015ae c0015ae = new C0015ae(11);
                c0015ae.f388e = function1;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c0015ae);
                obj = c0015ae;
            }
            ButtonComponentsKt.OnboardingSecondaryButton(m18209S, false, m20884w, (Function0) obj, gp0Var, 0, 2);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            av3 m18209S2 = qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.language_selector_save);
            boolean z = !list.isEmpty();
            boolean m11832f2 = gp0Var.m11832f(function0);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11832f2 || m11815Q2 == tf6Var) {
                C3498o4 c3498o4 = new C3498o4(9);
                c3498o4.f32947e = function0;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3498o4);
                obj2 = c3498o4;
            }
            ButtonComponentsKt.OnboardingButton(m18209S2, z, m20884w2, (Function0) obj2, gp0Var, 0, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$4$0$0$0$0$0$0(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$4$0$0$0$0$1$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006a, code lost:
    
        if (r2 == p000.xo0.f42596a) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit LanguagesComposable$lambda$4$0$0$1(Function1 function1, a50 a50Var, yo0 yo0Var, int i) {
        int i2;
        Object obj;
        a50Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(a50Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            av3 m626e = AbstractC0119b.m626e(a50Var.mo85a(xu3.f42743d, g26.f18678L), 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(qa7.m18209S(m626e, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.language_selector_done);
            boolean m11832f = gp0Var.m11832f(function1);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C0015ae c0015ae = new C0015ae(10);
            c0015ae.f388e = function1;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c0015ae);
            obj = c0015ae;
            ButtonComponentsKt.OnboardingButton(m18211U, false, m20884w, (Function0) obj, gp0Var, 0, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$4$0$0$1$0$0(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposable$lambda$5(List list, List list2, boolean z, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        LanguagesComposable(list, list2, z, function1, function12, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LanguagesComposableEditModePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1564818349);
        int i2 = 15;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<Language> allLanguages = Language.INSTANCE.getAllLanguages();
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new ch2(26);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new ch2(27);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new bp2(i2);
                gp0Var.m11851o0(m11815Q3);
            }
            Function0 function0 = (Function0) m11815Q3;
            Object m11815Q4 = gp0Var.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new bp2(16);
                gp0Var.m11851o0(m11815Q4);
            }
            LanguagesComposable(allLanguages, m14794c, true, function1, function12, function0, (Function0) m11815Q4, gp0Var, 1797504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(i2);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposableEditModePreview$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposableEditModePreview$lambda$1$0(Language language) {
        language.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposableEditModePreview$lambda$4(int i, yo0 yo0Var, int i2) {
        LanguagesComposableEditModePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LanguagesComposableViewModePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1617838798);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<Language> allLanguages = Language.INSTANCE.getAllLanguages();
            List m14801j = C3246b.m14801j(new Language("en", "English"), new Language("es", "Spanish"));
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new ch2(25);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new ch2(28);
                gp0Var.m11851o0(m11815Q2);
            }
            Function1 function12 = (Function1) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new bp2(17);
                gp0Var.m11851o0(m11815Q3);
            }
            Function0 function0 = (Function0) m11815Q3;
            Object m11815Q4 = gp0Var.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new bp2(18);
                gp0Var.m11851o0(m11815Q4);
            }
            LanguagesComposable(allLanguages, m14801j, false, function1, function12, function0, (Function0) m11815Q4, gp0Var, 1797504);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(16);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposableViewModePreview$lambda$0$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposableViewModePreview$lambda$1$0(Language language) {
        language.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesComposableViewModePreview$lambda$4(int i, yo0 yo0Var, int i2) {
        LanguagesComposableViewModePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LanguagesScreen(SettingsViewModel settingsViewModel, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var;
        int i4;
        SettingsViewModel settingsViewModel2;
        int i5;
        int i6;
        gp0 gp0Var2;
        int i7;
        boolean m11832f;
        boolean z;
        boolean z2;
        boolean z3;
        int i8;
        SettingsViewModel settingsViewModel3 = settingsViewModel;
        function0.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-1985724874);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var3.m11832f(settingsViewModel3) : gp0Var3.m11836h(settingsViewModel3)) {
                    i8 = 4;
                    i3 = i8 | i;
                }
            }
            i8 = 2;
            i3 = i8 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var3.m11817V(i3 & 1, (i3 & 19) != 18)) {
            gp0Var3.m11823a0();
            if ((i & 1) != 0 && !gp0Var3.m11801C()) {
                gp0Var3.m11820Y();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                mp6 m19815a = uh3.m19815a(gp0Var3);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                vc2 m16230n = ls2.m16230n(m19815a, gp0Var3);
                i5 = 1;
                i6 = 0;
                gp0Var2 = gp0Var3;
                settingsViewModel3 = (SettingsViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(SettingsViewModel.class), m19815a, null, m16230n, m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var3);
                i3 &= -15;
                settingsViewModel2 = settingsViewModel3;
                gp0Var2.m11856r();
                uy3 m1665b = AbstractC0498a.m1665b(settingsViewModel2.getDraftLanguagesStateFlow(), gp0Var2, i6);
                uy3 m1665b2 = AbstractC0498a.m1665b(settingsViewModel2.isLanguageEditMode(), gp0Var2, i6);
                Unit unit = Unit.f27308a;
                int i9 = (i3 & 14) ^ 6;
                i7 = ((i9 > 4 || !gp0Var2.m11836h(settingsViewModel2)) && (i3 & 6) != 4) ? i6 : i5;
                Object m11815Q = gp0Var2.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj = m11815Q;
                if (i7 == 0 || m11815Q == tf6Var) {
                    f60 f60Var = new f60(7);
                    f60Var.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var);
                    obj = f60Var;
                }
                bc3.m2418a(unit, null, (Function1) obj, gp0Var2, 6);
                int i10 = i3 & 112;
                m11832f = gp0Var2.m11832f(m1665b2) | ((i9 <= 4 && gp0Var2.m11836h(settingsViewModel2)) || (i3 & 6) == 4) | (i10 != 32);
                Object m11815Q2 = gp0Var2.m11815Q();
                Object obj2 = m11815Q2;
                if (!m11832f || m11815Q2 == tf6Var) {
                    C2303f4 c2303f4 = new C2303f4(20);
                    c2303f4.f17708i = settingsViewModel2;
                    c2303f4.f17707e = function0;
                    c2303f4.f17709v = m1665b2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c2303f4);
                    obj2 = c2303f4;
                }
                u26.m19698a(false, 0, (Function0) obj2, gp0Var2, 1);
                List<Language> allLanguages = settingsViewModel2.getAllLanguages();
                List<Language> LanguagesScreen$lambda$0 = LanguagesScreen$lambda$0(m1665b);
                boolean LanguagesScreen$lambda$1 = LanguagesScreen$lambda$1(m1665b2);
                z = (i9 <= 4 && gp0Var2.m11836h(settingsViewModel2)) || (i3 & 6) == 4;
                Object m11815Q3 = gp0Var2.m11815Q();
                int i11 = 8;
                Object obj3 = m11815Q3;
                if (!z || m11815Q3 == tf6Var) {
                    f60 f60Var2 = new f60(i11);
                    f60Var2.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var2);
                    obj3 = f60Var2;
                }
                Function1 function1 = (Function1) obj3;
                z2 = (i9 <= 4 && gp0Var2.m11836h(settingsViewModel2)) || (i3 & 6) == 4;
                Object m11815Q4 = gp0Var2.m11815Q();
                Object obj4 = m11815Q4;
                if (!z2 || m11815Q4 == tf6Var) {
                    f60 f60Var3 = new f60(9);
                    f60Var3.f17772e = settingsViewModel2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(f60Var3);
                    obj4 = f60Var3;
                }
                Function1 function12 = (Function1) obj4;
                z3 = ((i9 <= 4 && gp0Var2.m11836h(settingsViewModel2)) || (i3 & 6) == 4) | (i10 != 32);
                Object m11815Q5 = gp0Var2.m11815Q();
                Object obj5 = m11815Q5;
                if (!z3 || m11815Q5 == tf6Var) {
                    p02 p02Var = new p02(8);
                    p02Var.f34144e = settingsViewModel2;
                    p02Var.f34145i = function0;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(p02Var);
                    obj5 = p02Var;
                }
                gp0 gp0Var4 = gp0Var2;
                i4 = 2;
                LanguagesComposable(allLanguages, LanguagesScreen$lambda$0, LanguagesScreen$lambda$1, function1, function12, function0, (Function0) obj5, gp0Var4, (i3 << 12) & 458752);
                gp0Var = gp0Var4;
            }
            gp0Var2 = gp0Var3;
            i6 = 0;
            i5 = 1;
            settingsViewModel2 = settingsViewModel3;
            gp0Var2.m11856r();
            uy3 m1665b3 = AbstractC0498a.m1665b(settingsViewModel2.getDraftLanguagesStateFlow(), gp0Var2, i6);
            uy3 m1665b22 = AbstractC0498a.m1665b(settingsViewModel2.isLanguageEditMode(), gp0Var2, i6);
            Unit unit2 = Unit.f27308a;
            int i92 = (i3 & 14) ^ 6;
            if (i92 > 4) {
            }
            Object m11815Q6 = gp0Var2.m11815Q();
            tf6 tf6Var2 = xo0.f42596a;
            Object obj6 = m11815Q6;
            if (i7 == 0) {
            }
            f60 f60Var4 = new f60(7);
            f60Var4.f17772e = settingsViewModel2;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(f60Var4);
            obj6 = f60Var4;
            bc3.m2418a(unit2, null, (Function1) obj6, gp0Var2, 6);
            int i102 = i3 & 112;
            m11832f = gp0Var2.m11832f(m1665b22) | ((i92 <= 4 && gp0Var2.m11836h(settingsViewModel2)) || (i3 & 6) == 4) | (i102 != 32);
            Object m11815Q22 = gp0Var2.m11815Q();
            Object obj22 = m11815Q22;
            if (!m11832f) {
            }
            C2303f4 c2303f42 = new C2303f4(20);
            c2303f42.f17708i = settingsViewModel2;
            c2303f42.f17707e = function0;
            c2303f42.f17709v = m1665b22;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(c2303f42);
            obj22 = c2303f42;
            u26.m19698a(false, 0, (Function0) obj22, gp0Var2, 1);
            List<Language> allLanguages2 = settingsViewModel2.getAllLanguages();
            List<Language> LanguagesScreen$lambda$02 = LanguagesScreen$lambda$0(m1665b3);
            boolean LanguagesScreen$lambda$12 = LanguagesScreen$lambda$1(m1665b22);
            if (i92 <= 4) {
            }
            Object m11815Q32 = gp0Var2.m11815Q();
            int i112 = 8;
            Object obj32 = m11815Q32;
            if (!z) {
            }
            f60 f60Var22 = new f60(i112);
            f60Var22.f17772e = settingsViewModel2;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(f60Var22);
            obj32 = f60Var22;
            Function1 function13 = (Function1) obj32;
            if (i92 <= 4) {
            }
            Object m11815Q42 = gp0Var2.m11815Q();
            Object obj42 = m11815Q42;
            if (!z2) {
            }
            f60 f60Var32 = new f60(9);
            f60Var32.f17772e = settingsViewModel2;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(f60Var32);
            obj42 = f60Var32;
            Function1 function122 = (Function1) obj42;
            z3 = ((i92 <= 4 && gp0Var2.m11836h(settingsViewModel2)) || (i3 & 6) == 4) | (i102 != 32);
            Object m11815Q52 = gp0Var2.m11815Q();
            Object obj52 = m11815Q52;
            if (!z3) {
            }
            p02 p02Var2 = new p02(8);
            p02Var2.f34144e = settingsViewModel2;
            p02Var2.f34145i = function0;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(p02Var2);
            obj52 = p02Var2;
            gp0 gp0Var42 = gp0Var2;
            i4 = 2;
            LanguagesComposable(allLanguages2, LanguagesScreen$lambda$02, LanguagesScreen$lambda$12, function13, function122, function0, (Function0) obj52, gp0Var42, (i3 << 12) & 458752);
            gp0Var = gp0Var42;
        } else {
            gp0Var = gp0Var3;
            i4 = 2;
            gp0Var.m11820Y();
            settingsViewModel2 = settingsViewModel3;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            g60 g60Var = new g60(i4);
            g60Var.f18816e = settingsViewModel2;
            g60Var.f18817i = function0;
            g60Var.f18818v = i;
            g60Var.f18819w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = g60Var;
        }
    }

    private static final List<Language> LanguagesScreen$lambda$0(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    private static final boolean LanguagesScreen$lambda$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc3 LanguagesScreen$lambda$2$0(SettingsViewModel settingsViewModel, final gc3 gc3Var) {
        gc3Var.getClass();
        settingsViewModel.loadSelectedLanguages();
        return new fc3() { // from class: com.wispr.ui.settings.LanguagesScreenKt$LanguagesScreen$lambda$2$0$$inlined$onPauseOrDispose$1
            @Override // p000.fc3
            public void runPauseOrOnDisposeEffect() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesScreen$lambda$3$0(SettingsViewModel settingsViewModel, Function0 function0, zt5 zt5Var) {
        if (LanguagesScreen$lambda$1(zt5Var)) {
            settingsViewModel.setLanguageEditMode(false);
        } else {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesScreen$lambda$4$0(SettingsViewModel settingsViewModel, boolean z) {
        settingsViewModel.setLanguageEditMode(z);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesScreen$lambda$5$0(SettingsViewModel settingsViewModel, Language language) {
        language.getClass();
        settingsViewModel.toggleDraftLanguage(language);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesScreen$lambda$6$0(SettingsViewModel settingsViewModel, Function0 function0) {
        settingsViewModel.saveLanguageDraft();
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguagesScreen$lambda$7(SettingsViewModel settingsViewModel, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        LanguagesScreen(settingsViewModel, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/LocalDataStorageSettingKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.window.AbstractC0467b;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.ConfirmationDialogKt;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C3504oa;
import p000.C3555pf;
import p000.C3581q4;
import p000.C3685so;
import p000.C3793vf;
import p000.a36;
import p000.av3;
import p000.c86;
import p000.db0;
import p000.e20;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.fh3;
import p000.fl0;
import p000.g26;
import p000.gj4;
import p000.gl0;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.lh3;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nh3;
import p000.nx3;
import p000.ol0;
import p000.p02;
import p000.qa4;
import p000.qa7;
import p000.ql0;
import p000.qm1;
import p000.ra0;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.u73;
import p000.vo0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.xz5;
import p000.y13;
import p000.yo0;
import p000.z75;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a5\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aG\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001f\u0010\u001e\u001a\u000f\u0010 \u001a\u00020\tH\u0003¢\u0006\u0004\b \u0010\u001e\u001a\u000f\u0010!\u001a\u00020\tH\u0003¢\u0006\u0004\b!\u0010\u001e\u001a\u000f\u0010\"\u001a\u00020\tH\u0003¢\u0006\u0004\b\"\u0010\u001e\u001a\u000f\u0010#\u001a\u00020\tH\u0003¢\u0006\u0004\b#\u0010\u001e\u001a\u000f\u0010$\u001a\u00020\tH\u0003¢\u0006\u0004\b$\u0010\u001e\u001a\u000f\u0010%\u001a\u00020\tH\u0003¢\u0006\u0004\b%\u0010\u001e\"\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010'\"\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010'\"\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006+"}, m14736d2 = {"Lcom/wispr/data/retention/LocalDataPolicy;", "policy", "", "localDataStorageLabel", "(Lcom/wispr/data/retention/LocalDataPolicy;)Ljava/lang/String;", "", "isOrgLocked", "isResolved", "Lkotlin/Function0;", "", "onClick", "LocalDataStorageRow", "(Lcom/wispr/data/retention/LocalDataPolicy;ZZLkotlin/jvm/functions/Function0;Lyo0;I)V", "current", "", "available", "onDismiss", "Lkotlin/Function1;", "onSelect", "LocalDataStorageOptionsDialog", "(Lcom/wispr/data/retention/LocalDataPolicy;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;I)V", "label", "selected", "LocalDataStorageOptionRow", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lyo0;I)V", "target", "onConfirm", "LocalDataRetentionConfirmationDialog", "(Lcom/wispr/data/retention/LocalDataPolicy;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "LocalDataStorageRowStorePreview", "(Lyo0;I)V", "LocalDataStorageRow24hPreview", "LocalDataStorageRowOrgLockedPreview", "LocalDataStorageRowLoadingPreview", "LocalDataStorageOptionsDialogPreview", "LocalDataStorageOptionsDialogFlooredPreview", "LocalDataRetentionConfirmNeverPreview", "LocalDataRetentionConfirm24hPreview", "ROW_TITLE", "Ljava/lang/String;", "MANAGED_BY_ORG", "ORG_RESTRICTS_NOTE", "APPLIES_ALL_DEVICES", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LocalDataStorageSettingKt {
    private static final String APPLIES_ALL_DEVICES = "This applies to every device where you use Wispr Flow.";
    private static final String MANAGED_BY_ORG = "Managed by your organization";
    private static final String ORG_RESTRICTS_NOTE = "Some options are managed by your organization.";
    private static final String ROW_TITLE = "Local data storage";

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocalDataPolicy.values().length];
            try {
                iArr[LocalDataPolicy.StoreNormally.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocalDataPolicy.DeleteAfter24h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocalDataPolicy.NeverStore.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void LocalDataRetentionConfirm24hPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-52370700);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.DeleteAfter24h;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new lh3(10);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new lh3(2);
                gp0Var.m11851o0(m11815Q2);
            }
            LocalDataRetentionConfirmationDialog(localDataPolicy, function0, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(11);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataRetentionConfirm24hPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LocalDataRetentionConfirm24hPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataRetentionConfirmNeverPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(291557870);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.NeverStore;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new lh3(6);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new lh3(7);
                gp0Var.m11851o0(m11815Q2);
            }
            LocalDataRetentionConfirmationDialog(localDataPolicy, function0, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(16);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataRetentionConfirmNeverPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LocalDataRetentionConfirmNeverPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void LocalDataRetentionConfirmationDialog(LocalDataPolicy localDataPolicy, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        String str;
        String str2;
        String str3;
        localDataPolicy.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1955806694);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(localDataPolicy.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function02) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            if (WhenMappings.$EnumSwitchMapping$0[localDataPolicy.ordinal()] == 3) {
                str = "Never store data on your devices?";
                str2 = "This deletes all transcripts and audio stored on every device where you use Wispr Flow, and stops storing new transcripts or audio on any device.";
                str3 = "Delete all data";
            } else {
                str = "Auto-delete data after 24 hours?";
                str2 = "This deletes transcripts and audio older than 24 hours on every device where you use Wispr Flow.";
                str3 = "Turn on auto-delete";
            }
            C3581q4 c3581q4 = new C3581q4(i3);
            c3581q4.f35182e = str2;
            VarHandle.storeStoreFence();
            function03 = function0;
            function04 = function02;
            ConfirmationDialogKt.ConfirmationDialog(str, i13.m12497E(130315473, c3581q4, gp0Var), str3, "Cancel", function04, function03, gp0Var, (57344 & (i2 << 6)) | 3120 | ((i2 << 12) & 458752), 0);
        } else {
            function03 = function0;
            function04 = function02;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(13);
            c3793vf.f40340v = localDataPolicy;
            c3793vf.f40341w = function03;
            c3793vf.f40338e = function04;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataRetentionConfirmationDialog$lambda$0(String str, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 0, 0, 130046);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataRetentionConfirmationDialog$lambda$1(LocalDataPolicy localDataPolicy, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        LocalDataRetentionConfirmationDialog(localDataPolicy, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageOptionRow(String str, boolean z, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-648994079);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i3 = i2;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 147) != 146)) {
            av3 m17250c0 = nx3.m17250c0(AbstractC0119b.m626e(xu3.f42743d, 1.0f), z, false, z75.m21521a(3), function0, 10);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m17250c0, 0.0f, dpSize.m22715getSmallD9Ej5fM(), 1);
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM()), g26.f18684R, gp0Var2, 48);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18209S);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            qa4.m18171a(z, null, false, null, gp0Var2, ((i3 >> 3) & 14) | 48);
            h76.m12055d(str, null, ((fl0) gp0Var2.m11840j(gl0.f19464a)).f18190q, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var2, i3 & 14, 0, 131066);
            gp0Var = gp0Var2;
            gp0Var.m11854q(true);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3555pf c3555pf = new C3555pf(2);
            c3555pf.f34576w = str;
            c3555pf.f34573e = z;
            c3555pf.f34574i = function0;
            c3555pf.f34575v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3555pf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionRow$lambda$1(String str, boolean z, Function0 function0, int i, yo0 yo0Var, int i2) {
        LocalDataStorageOptionRow(str, z, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void LocalDataStorageOptionsDialog(LocalDataPolicy localDataPolicy, List<? extends LocalDataPolicy> list, Function0<Unit> function0, Function1<? super LocalDataPolicy, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        localDataPolicy.getClass();
        list.getClass();
        function0.getClass();
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1958168831);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(localDataPolicy.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 2048 : 1024;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            nh3 nh3Var = new nh3(i3);
            nh3Var.f32385e = list;
            nh3Var.f32386i = function0;
            nh3Var.f32387v = localDataPolicy;
            nh3Var.f32388w = function1;
            VarHandle.storeStoreFence();
            function02 = function0;
            AbstractC0467b.m1565a(function02, null, i13.m12497E(1724036374, nh3Var, gp0Var), gp0Var, ((i2 >> 6) & 14) | 384, 2);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(7);
            c3504oa.f33177w = localDataPolicy;
            c3504oa.f33172A = list;
            c3504oa.f33176v = function02;
            c3504oa.f33174e = function1;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialog$lambda$0(List list, Function0 function0, LocalDataPolicy localDataPolicy, Function1 function1, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            DpSize dpSize = DpSize.INSTANCE;
            e95 m10457b = f95.m10457b(dpSize.m22712getMediumD9Ej5fM());
            long j = ((fl0) gp0Var.m11840j(gl0.f19464a)).f18189p;
            float m22707getExtraSmallD9Ej5fM = dpSize.m22707getExtraSmallD9Ej5fM();
            nh3 nh3Var = new nh3(i2);
            nh3Var.f32385e = list;
            nh3Var.f32386i = function0;
            nh3Var.f32387v = localDataPolicy;
            nh3Var.f32388w = function1;
            VarHandle.storeStoreFence();
            xz5.m21081a(null, m10457b, j, 0L, m22707getExtraSmallD9Ej5fM, 0.0f, null, i13.m12497E(-2108078799, nh3Var, gp0Var), gp0Var, 12582912, LanguageOuterClass.Language.LANGUAGE_ENGLISH_CA_VALUE);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [gp0, yo0] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, p02] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static final Unit LocalDataStorageOptionsDialog$lambda$0$0(List list, Function0 function0, LocalDataPolicy localDataPolicy, Function1 function1, yo0 yo0Var, int i) {
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i & 1, (i & 3) != 2)) {
            DpSize dpSize = DpSize.INSTANCE;
            float m22710getLargeD9Ej5fM = dpSize.m22710getLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m18207Q = qa7.m18207Q(xu3Var, m22710getLargeD9Ej5fM);
            t10 t10Var = g26.f18686T;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var2, 0);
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
            h76.m12055d(ROW_TITLE, null, ((fl0) gp0Var2.m11840j(gl0.f19464a)).f18190q, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getH2MobileStyle(), gp0Var2, 6, 0, 131066);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            h76.m12055d(APPLIES_ALL_DEVICES, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var2, 6, 0, 131070);
            ?? r12 = gp0Var2;
            nf4.m16947b(r12, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            av3 m16965t = nf4.m16965t(xu3Var);
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, r12, 0);
            int hashCode2 = Long.hashCode(r12.f19555T);
            gj4 m11844l2 = r12.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(r12, m16965t);
            r12.m11839i0();
            if (r12.f19554S) {
                r12.m11842k(function02);
            } else {
                r12.m11857r0();
            }
            ha4.m12129z(r12, m17638a2, function2);
            ha4.m12129z(r12, m11844l2, function22);
            db0.m9173w(hashCode2, r12, function23, r12, function12);
            ha4.m12129z(r12, m1010d2, function24);
            r12.m11831e0(-544897356);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LocalDataPolicy localDataPolicy2 = (LocalDataPolicy) it.next();
                String localDataStorageLabel = localDataStorageLabel(localDataPolicy2);
                boolean z = localDataPolicy2 == localDataPolicy;
                boolean m11832f = r12.m11832f(function1) | r12.m11828d(localDataPolicy2.ordinal());
                ?? m11815Q = r12.m11815Q();
                if (m11832f || m11815Q == xo0.f42596a) {
                    m11815Q = new p02(14);
                    m11815Q.f34144e = function1;
                    m11815Q.f34145i = localDataPolicy2;
                    VarHandle.storeStoreFence();
                    r12.m11851o0(m11815Q);
                }
                LocalDataStorageOptionRow(localDataStorageLabel, z, (Function0) m11815Q, r12, 0);
            }
            r12.m11854q(false);
            r12.m11854q(true);
            if (list.size() < LocalDataPolicy.getEntries().size()) {
                r12.m11831e0(171015745);
                nf4.m16947b(r12, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
                h76.m12055d(ORG_RESTRICTS_NOTE, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), r12, 6, 0, 131070);
                gp0 gp0Var3 = r12;
                gp0Var3.m11854q(false);
                gp0Var = gp0Var3;
            } else {
                r12.m11831e0(171267527);
                r12.m11854q(false);
                gp0Var = r12;
            }
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM()));
            ButtonComponentsKt.m22737SecondaryButtonKgUXRuw(AbstractC0119b.m626e(xu3Var, 1.0f), false, "Cancel", 0L, null, function0, gp0Var, 390, 26);
            gp0Var.m11854q(true);
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialog$lambda$0$0$0$0$0$0$0(Function1 function1, LocalDataPolicy localDataPolicy) {
        function1.invoke(localDataPolicy);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialog$lambda$1(LocalDataPolicy localDataPolicy, List list, Function0 function0, Function1 function1, int i, yo0 yo0Var, int i2) {
        LocalDataStorageOptionsDialog(localDataPolicy, list, function0, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageOptionsDialogFlooredPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1380733576);
        int i2 = 15;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.DeleteAfter24h;
            List m14801j = C3246b.m14801j(localDataPolicy, LocalDataPolicy.NeverStore);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new lh3(5);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new u73(i2);
                gp0Var.m11851o0(m11815Q2);
            }
            LocalDataStorageOptionsDialog(localDataPolicy, m14801j, function0, (Function1) m11815Q2, gp0Var, 3510);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(i2);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialogFlooredPreview$lambda$1$0(LocalDataPolicy localDataPolicy) {
        localDataPolicy.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialogFlooredPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LocalDataStorageOptionsDialogFlooredPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageOptionsDialogPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(950229055);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.StoreNormally;
            qm1 entries = LocalDataPolicy.getEntries();
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new lh3(4);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new u73(14);
                gp0Var.m11851o0(m11815Q2);
            }
            LocalDataStorageOptionsDialog(localDataPolicy, entries, function0, (Function1) m11815Q2, gp0Var, 3462);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(13);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialogPreview$lambda$1$0(LocalDataPolicy localDataPolicy) {
        localDataPolicy.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageOptionsDialogPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LocalDataStorageOptionsDialogPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void LocalDataStorageRow(LocalDataPolicy localDataPolicy, boolean z, boolean z2, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        localDataPolicy.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-286646136);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(localDataPolicy.ordinal()) ? 4 : 2) | i;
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
            i2 |= gp0Var.m11836h(function0) ? 2048 : 1024;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            function02 = function0;
            SettingsItemKt.SettingsItem(ROW_TITLE, function02, null, !z2 ? "Loading…" : z ? xp5.m20980l(localDataStorageLabel(localDataPolicy), " · Managed by your organization") : localDataStorageLabel(localDataPolicy), z2 && !z, gp0Var, ((i2 >> 6) & 112) | 6, 4);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            e20 e20Var = new e20(i3);
            e20Var.f16525w = localDataPolicy;
            e20Var.f16522e = z;
            e20Var.f16523i = z2;
            e20Var.f16520A = function02;
            e20Var.f16524v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = e20Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageRow$lambda$0(LocalDataPolicy localDataPolicy, boolean z, boolean z2, Function0 function0, int i, yo0 yo0Var, int i2) {
        LocalDataStorageRow(localDataPolicy, z, z2, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageRow24hPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2045187183);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.DeleteAfter24h;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lh3(i2);
                gp0Var.m11851o0(m11815Q);
            }
            LocalDataStorageRow(localDataPolicy, false, true, (Function0) m11815Q, gp0Var, 3510);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(14);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageRow24hPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LocalDataStorageRow24hPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageRowLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-907896549);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.StoreNormally;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lh3(9);
                gp0Var.m11851o0(m11815Q);
            }
            LocalDataStorageRow(localDataPolicy, false, false, (Function0) m11815Q, gp0Var, 3510);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(18);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageRowLoadingPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LocalDataStorageRowLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageRowOrgLockedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-478218871);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.NeverStore;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lh3(3);
                gp0Var.m11851o0(m11815Q);
            }
            LocalDataStorageRow(localDataPolicy, true, true, (Function0) m11815Q, gp0Var, 3510);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(12);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageRowOrgLockedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LocalDataStorageRowOrgLockedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LocalDataStorageRowStorePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1125795670);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LocalDataPolicy localDataPolicy = LocalDataPolicy.StoreNormally;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new lh3(8);
                gp0Var.m11851o0(m11815Q);
            }
            LocalDataStorageRow(localDataPolicy, false, true, (Function0) m11815Q, gp0Var, 3510);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            fh3 fh3Var = new fh3(17);
            fh3Var.f18073e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = fh3Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocalDataStorageRowStorePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LocalDataStorageRowStorePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final String localDataStorageLabel(LocalDataPolicy localDataPolicy) {
        localDataPolicy.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[localDataPolicy.ordinal()];
        if (i == 1) {
            return "Keep stored";
        }
        if (i == 2) {
            return "Auto-delete after 24 hours";
        }
        if (i == 3) {
            return "Never store";
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsItemKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.av3;
import p000.c85;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.of5;
import p000.ol0;
import p000.ow2;
import p000.qa7;
import p000.qj2;
import p000.ql0;
import p000.t05;
import p000.uf5;
import p000.v63;
import p000.vo0;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000e\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14736d2 = {"", CustomerIOPushNotificationHandler.TITLE_KEY, "Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "description", "", "enabled", "SettingsItem", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lav3;Ljava/lang/String;ZLyo0;II)V", "SettingsItemPreview", "(Lyo0;I)V", "SettingsItemTitleOnlyPreview", "", "DISABLED_CONTENT_ALPHA", "F", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SettingsItemKt {
    private static final float DISABLED_CONTENT_ALPHA = 0.5f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x005a  */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SettingsItem(String str, Function0<Unit> function0, av3 av3Var, String str2, boolean z, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        String str3;
        int i5;
        boolean z2;
        int i6;
        int i7;
        String str4;
        gp0 gp0Var;
        t05 m11860u;
        xu3 xu3Var;
        ?? r13;
        gp0 gp0Var2;
        String str5 = str;
        str5.getClass();
        function0.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-1659616876);
        if ((i & 6) == 0) {
            i3 = (gp0Var3.m11832f(str5) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11836h(function0) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var3.m11832f(av3Var2) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str3 = str2;
                i3 |= gp0Var3.m11832f(str3) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    z2 = z;
                    i3 |= gp0Var3.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                    i6 = i3;
                    if (gp0Var3.m11817V(i6 & 1, (i6 & 9363) == 9362)) {
                        gp0 gp0Var4 = gp0Var3;
                        i7 = 1;
                        gp0Var4.m11820Y();
                        str4 = str3;
                        gp0Var = gp0Var4;
                    } else {
                        xu3 xu3Var2 = xu3.f42743d;
                        av3 av3Var3 = i8 != 0 ? xu3Var2 : av3Var2;
                        String str6 = i4 != 0 ? null : str3;
                        boolean z3 = i5 != 0 ? true : z2;
                        av3 then = nx3.m17272q(zx6.m21732g(AbstractC0119b.m626e(av3Var3, 1.0f), z3 ? 1.0f : 0.5f), wk0.f41513f, ThemeKt.getDefaultMediumRoundedCornerShape()).then(z3 ? AbstractC0074e.m482d(xu3Var2, false, null, null, function0, 15) : xu3Var2);
                        DpSize dpSize = DpSize.INSTANCE;
                        av3 m18207Q = qa7.m18207Q(then, dpSize.m22712getMediumD9Ej5fM());
                        n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var3, 48);
                        int hashCode = Long.hashCode(gp0Var3.f19555T);
                        gj4 m11844l = gp0Var3.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var3, m18207Q);
                        vo0.f40536a.getClass();
                        Function0 function02 = C0370d.f4407b;
                        gp0Var3.m11839i0();
                        if (gp0Var3.f19554S) {
                            gp0Var3.m11842k(function02);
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
                        v63 v63Var = new v63(1.0f, true);
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var3, 0);
                        int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                        gj4 m11844l2 = gp0Var3.m11844l();
                        av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, v63Var);
                        gp0Var3.m11839i0();
                        if (gp0Var3.f19554S) {
                            gp0Var3.m11842k(function02);
                        } else {
                            gp0Var3.m11857r0();
                        }
                        ha4.m12129z(gp0Var3, m17638a, function2);
                        ha4.m12129z(gp0Var3, m11844l2, function22);
                        db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
                        ha4.m12129z(gp0Var3, m1010d2, function24);
                        av3 av3Var4 = av3Var3;
                        h76.m12055d(str5, null, 0L, ow2.m17766b0(TypeKt.getMenuItemTitleStyle().f8530a.f25029b), 0L, null, 0L, null, 0L, 2, false, 1, 0, null, TypeKt.getMenuItemTitleStyle(), gp0Var3, i6 & 14, 24960, 110582);
                        gp0 gp0Var5 = gp0Var3;
                        if (str6 != null) {
                            gp0Var5.m11831e0(151896645);
                            nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var2, dpSize.m22707getExtraSmallD9Ej5fM()));
                            String str7 = str6;
                            xu3Var = xu3Var2;
                            h76.m12055d(str7, null, 0L, null, 0L, null, 0L, null, 0L, 2, false, 2, 0, null, TypeKt.getMenuItemSubtitleStyle(), gp0Var5, (i6 >> 9) & 14, 24960, 110590);
                            str4 = str7;
                            gp0 gp0Var6 = gp0Var5;
                            r13 = 0;
                            gp0Var6.m11854q(false);
                            gp0Var2 = gp0Var6;
                        } else {
                            str4 = str6;
                            xu3Var = xu3Var2;
                            r13 = 0;
                            gp0Var5.m11831e0(152187828);
                            gp0Var5.m11854q(false);
                            gp0Var2 = gp0Var5;
                        }
                        i7 = 1;
                        gp0Var2.m11854q(true);
                        if (z3) {
                            gp0Var2.m11831e0(-792792426);
                            xu3 xu3Var3 = xu3Var;
                            nf4.m16947b(gp0Var2, AbstractC0119b.m640s(xu3Var3, dpSize.m22712getMediumD9Ej5fM()));
                            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_chevron_right, gp0Var2, r13), str, AbstractC0119b.m636o(xu3Var3, dpSize.m22710getLargeD9Ej5fM()), 0L, gp0Var2, 8 | ((i6 << 3) & 112), 8);
                            str5 = str;
                            gp0Var2.m11854q(r13);
                        } else {
                            str5 = str;
                            gp0Var2.m11831e0(-792527190);
                            gp0Var2.m11854q(r13);
                        }
                        gp0Var2.m11854q(true);
                        z2 = z3;
                        av3Var2 = av3Var4;
                        gp0Var = gp0Var2;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        uf5 uf5Var = new uf5(i7);
                        uf5Var.f39513e = str5;
                        uf5Var.f39514i = function0;
                        uf5Var.f39515v = av3Var2;
                        uf5Var.f39516w = str4;
                        uf5Var.f39509A = z2;
                        uf5Var.f39510B = i;
                        uf5Var.f39511L = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = uf5Var;
                        return;
                    }
                    return;
                }
                z2 = z;
                i6 = i3;
                if (gp0Var3.m11817V(i6 & 1, (i6 & 9363) == 9362)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            str3 = str2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z2 = z;
            i6 = i3;
            if (gp0Var3.m11817V(i6 & 1, (i6 & 9363) == 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        av3Var2 = av3Var;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str3 = str2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z2 = z;
        i6 = i3;
        if (gp0Var3.m11817V(i6 & 1, (i6 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsItem$lambda$1(String str, Function0 function0, av3 av3Var, String str2, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        SettingsItem(str, function0, av3Var, str2, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void SettingsItemPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1620222655);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c85(24);
                gp0Var.m11851o0(m11815Q);
            }
            SettingsItem("Languages", (Function0) m11815Q, null, "English, Spanish, French", false, gp0Var, 3126, 20);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(21);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsItemPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        SettingsItemPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SettingsItemTitleOnlyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-619752771);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new c85(23);
                gp0Var.m11851o0(m11815Q);
            }
            SettingsItem("Flow Bubble Size", (Function0) m11815Q, null, null, false, gp0Var, 54, 28);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(20);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsItemTitleOnlyPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        SettingsItemTitleOnlyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$NotetakerPromoCard$1$1.java =====
package com.wispr.p010ui.settings;

import com.wispr.shared.devices.NotetakerBannerVariant;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.settings.SettingsScreenKt$NotetakerPromoCard$1$1", m19201f = "SettingsScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsScreenKt$NotetakerPromoCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ Function1 f14839d;

    /* renamed from: e */
    public final /* synthetic */ NotetakerBannerVariant f14840e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsScreenKt$NotetakerPromoCard$1$1(Function1 function1, NotetakerBannerVariant notetakerBannerVariant, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14839d = function1;
        this.f14840e = notetakerBannerVariant;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SettingsScreenKt$NotetakerPromoCard$1$1(this.f14839d, this.f14840e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsScreenKt$NotetakerPromoCard$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14839d.invoke(this.f14840e);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$10$1.java =====
package com.wispr.p010ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class SettingsScreenKt$SettingsScreen$10$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SettingsViewModel) this.receiver).toggleContextAwareness(((Boolean) obj).booleanValue());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$11$1.java =====
package com.wispr.p010ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class SettingsScreenKt$SettingsScreen$11$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SettingsViewModel) this.receiver).toggleShowBubbleWithoutKeyboard(((Boolean) obj).booleanValue());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$12$1.java =====
package com.wispr.p010ui.settings;

import com.wispr.shared.devices.NotetakerBannerVariant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class SettingsScreenKt$SettingsScreen$12$1 extends FunctionReferenceImpl implements Function1<NotetakerBannerVariant, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotetakerBannerVariant notetakerBannerVariant = (NotetakerBannerVariant) obj;
        notetakerBannerVariant.getClass();
        ((SettingsViewModel) this.receiver).onNotetakerBannerShown(notetakerBannerVariant);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$13$1.java =====
package com.wispr.p010ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class SettingsScreenKt$SettingsScreen$13$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((SettingsViewModel) this.receiver).dismissNotetakerBanner();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$14$1.java =====
package com.wispr.p010ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class SettingsScreenKt$SettingsScreen$14$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((SettingsViewModel) this.receiver).disconnectLinkedIn();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$5$1.java =====
package com.wispr.p010ui.settings;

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
@sz0(m19200c = "com.wispr.ui.settings.SettingsScreenKt$SettingsScreen$5$1", m19201f = "SettingsScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsScreenKt$SettingsScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ SettingsViewModel f14841d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsScreenKt$SettingsScreen$5$1(SettingsViewModel settingsViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14841d = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SettingsScreenKt$SettingsScreen$5$1(this.f14841d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsScreenKt$SettingsScreen$5$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14841d.onLinkedInRowExposed();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$6$1.java =====
package com.wispr.p010ui.settings;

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
@sz0(m19200c = "com.wispr.ui.settings.SettingsScreenKt$SettingsScreen$6$1", m19201f = "SettingsScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsScreenKt$SettingsScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ SettingsViewModel f14842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsScreenKt$SettingsScreen$6$1(SettingsViewModel settingsViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14842d = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SettingsScreenKt$SettingsScreen$6$1(this.f14842d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsScreenKt$SettingsScreen$6$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14842d.onLocalDataStorageExposed();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt$SettingsScreen$9$1.java =====
package com.wispr.p010ui.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
/* loaded from: classes3.dex */
public final /* synthetic */ class SettingsScreenKt$SettingsScreen$9$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((SettingsViewModel) this.receiver).toggleImproveModel(((Boolean) obj).booleanValue());
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsScreenKt.java =====
package com.wispr.p010ui.settings;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0239a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.localrules.DeviceDimensionProvider;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.data.retention.LocalDataPolicyResolution;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ConfirmationDialogKt;
import com.wispr.design.components.LockReason;
import com.wispr.design.components.SettingsToggleRowKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.linkedin.LinkedInConnectionState;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.payment.internaltools.BillingPlanOverrideInternalSettingsItemKt;
import com.wispr.p010ui.payment.internaltools.WeeklyLimitOverrideInternalSettingsItemKt;
import com.wispr.p010ui.payment.monetization.UpgradeToProSettingsItemKt;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.PromoCardKt;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.shared.devices.NotetakerBannerVariant;
import com.wispr.shared.language.Language;
import com.wispr.shared.preferences.PreferenceKeys;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C0006a5;
import p000.C2243dh;
import p000.C3423m6;
import p000.C3583q6;
import p000.C3620r6;
import p000.C3685so;
import p000.C3793vf;
import p000.av3;
import p000.bc3;
import p000.c85;
import p000.cd4;
import p000.db0;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.f60;
import p000.f95;
import p000.fc3;
import p000.g26;
import p000.gc3;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.lf5;
import p000.ls2;
import p000.mp6;
import p000.nf4;
import p000.nx3;
import p000.oe2;
import p000.of5;
import p000.ol0;
import p000.q74;
import p000.qa7;
import p000.qc4;
import p000.qi5;
import p000.qj5;
import p000.ql0;
import p000.ra0;
import p000.rj5;
import p000.sj5;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.tj1;
import p000.tj5;
import p000.u26;
import p000.ua6;
import p000.ug4;
import p000.uh3;
import p000.uy3;
import p000.vd3;
import p000.vo0;
import p000.vw0;
import p000.vz2;
import p000.wk0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z94;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\u001a¯\u0001\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aÍ\u0003\u0010/\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0016\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00042\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020%2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070'2\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070'2\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070'2\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070'2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00070'2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b/\u00100\u001a3\u00104\u001a\u00020\u00072\u0006\u00101\u001a\u00020%2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b4\u00105\u001a\u000f\u00106\u001a\u00020\u0007H\u0003¢\u0006\u0004\b6\u00107\u001a\u000f\u00108\u001a\u00020\u0007H\u0003¢\u0006\u0004\b8\u00107\u001a\u000f\u00109\u001a\u00020\u0007H\u0003¢\u0006\u0004\b9\u00107\u001a9\u0010=\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\"2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00070'H\u0003¢\u0006\u0004\b=\u0010>\u001a\u000f\u0010?\u001a\u00020\u0007H\u0003¢\u0006\u0004\b?\u00107\u001a\u000f\u0010@\u001a\u00020\u0007H\u0003¢\u0006\u0004\b@\u00107\u001a\u0017\u0010B\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0002H\u0003¢\u0006\u0004\bB\u0010C\u001a+\u0010E\u001a\u00020\u00072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\bE\u0010F\u001a\u000f\u0010G\u001a\u00020\u0007H\u0003¢\u0006\u0004\bG\u00107\u001a\u000f\u0010H\u001a\u00020\u0007H\u0003¢\u0006\u0004\bH\u00107\u001a\u000f\u0010I\u001a\u00020\u0007H\u0003¢\u0006\u0004\bI\u00107\u001a\u000f\u0010J\u001a\u00020\u0007H\u0003¢\u0006\u0004\bJ\u00107\"\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M\"\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010M\"\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q\"\u0014\u0010R\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bR\u0010S\"\u0014\u0010T\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bT\u0010S\"\u0014\u0010U\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010S\"\u0014\u0010V\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bV\u0010S¨\u0006a²\u0006\u000e\u0010#\u001a\u0004\u0018\u00010\"8\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010&\u001a\u00020%8\nX\u008a\u0084\u0002²\u0006\u000e\u0010W\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010Y\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010Z\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010[\u001a\u0004\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010\\\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010]\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010^\u001a\u0004\u0018\u00010\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010`\u001a\u00020_8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/settings/SettingsViewModel;", "viewModel", "", DeviceDimensionProvider.KEY_APP_VERSION, "", "isWisprFlowUser", "Lkotlin/Function0;", "", "onBackPressed", "onLanguagesClick", "onBubbleSizeClick", "onBubbleOpacityClick", "onRestartOnboarding", "onLinkedInConnectClick", "onUpgradeToProClick", "onBillingPlanOverrideClick", "onWeeklyLimitOverrideClick", "SettingsScreen", "(Lcom/wispr/ui/settings/SettingsViewModel;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;III)V", "", "Lcom/wispr/shared/language/Language;", "selectedLanguages", "improveModelOn", "Lcom/wispr/design/components/LockReason;", "improveModelLockReason", "cloudSyncOn", "localDataRetentionEnabled", "Lcom/wispr/data/retention/LocalDataPolicy;", PreferenceKeys.KEY_LOCAL_DATA_POLICY, "isLocalDataPolicyOrgLocked", "isLocalDataFloorResolved", "onLocalDataStorageClick", "contextAwarenessOn", PreferenceKeys.KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD, "Lcom/wispr/shared/devices/NotetakerBannerVariant;", "notetakerBannerVariant", "linkedInEnabled", "Lcom/wispr/linkedin/LinkedInConnectionState;", "linkedInConnectionState", "Lkotlin/Function1;", "onImproveModelToggled", "onCloudSyncToggled", "onContextAwarenessToggled", "onShowBubbleWithoutKeyboardToggled", "onNotetakerBannerShown", "onNotetakerBannerDismissed", "onLinkedInDisconnectClick", "SettingsComposable", "(Ljava/util/List;ZLcom/wispr/design/components/LockReason;ZZLcom/wispr/data/retention/LocalDataPolicy;ZZLkotlin/jvm/functions/Function0;ZZLcom/wispr/shared/devices/NotetakerBannerVariant;Ljava/lang/String;ZZLcom/wispr/linkedin/LinkedInConnectionState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;IIIIII)V", "connectionState", "onConnectClick", "onDisconnectClick", "LinkedInSettingsItem", "(Lcom/wispr/linkedin/LinkedInConnectionState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "LinkedInSettingsItemNotConnectedPreview", "(Lyo0;I)V", "LinkedInSettingsItemConnectedPreview", "LinkedInSettingsItemFailedPreview", "variant", "onDismiss", "onShown", "NotetakerPromoCard", "(Lcom/wispr/shared/devices/NotetakerBannerVariant;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;I)V", "NotetakerPromoCardInfoPreview", "NotetakerPromoCardTryDesktopPreview", CustomerIOPushNotificationHandler.TITLE_KEY, "SectionHeader", "(Ljava/lang/String;Lyo0;I)V", "onConfirm", "CloudSyncOffConfirmationDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "CloudSyncOffConfirmationDialogPreview", "SettingsComposablePreview", "SettingsComposableComplianceLockedPreview", "SettingsComposableLockedPreview", "Lwk0;", "ScreenBackground", "J", "CardBackground", "Le95;", "CardShape", "Le95;", "IMPROVE_MODEL_SUBTITLE", "Ljava/lang/String;", "IMPROVE_MODEL_LOCKED_SUBTITLE", "IMPROVE_MODEL_COMPLIANCE_LOCKED_SUBTITLE", "CLOUD_STORAGE_SUBTITLE", "linkedInVariant", "availableLocalDataPolicies", "localDataPolicyOrgLocked", "localDataFloorResolved", "localDataRetentionVariant", "showCloudSyncOffDialog", "showLocalDataOptions", "pendingRetentionConfirm", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SettingsScreenKt {
    private static final String CLOUD_STORAGE_SUBTITLE = "Stores transcription data on Wispr servers to enable features that require cross-device access to your data";
    private static final String IMPROVE_MODEL_COMPLIANCE_LOCKED_SUBTITLE = "Turned off while a signed HIPAA agreement is in effect";
    private static final String IMPROVE_MODEL_LOCKED_SUBTITLE = "Your organization does not allow data to be used for model training";
    private static final String IMPROVE_MODEL_SUBTITLE = "When on, your audio, transcripts, and edits may be used to improve or train AI models by Wispr or any third party";
    private static final long ScreenBackground = dd0.m9307f(4294309365L);
    private static final long CardBackground = wk0.f41513f;
    private static final e95 CardShape = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LockReason.values().length];
            try {
                iArr[LockReason.Compliance.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LockReason.Organization.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NotetakerBannerVariant.values().length];
            try {
                iArr2[NotetakerBannerVariant.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NotetakerBannerVariant.TRY_DESKTOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final void CloudSyncOffConfirmationDialog(Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1172638102);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            int i4 = i2 << 12;
            function03 = function0;
            function04 = function02;
            ConfirmationDialogKt.ConfirmationDialog("Turn off dictation cloud storage?", ComposableSingletons$SettingsScreenKt.INSTANCE.getLambda$1524609247$ui(), "Turn off dictation cloud storage", "Cancel", function03, function04, gp0Var, (57344 & i4) | 3510 | (i4 & 458752), 0);
        } else {
            function03 = function0;
            function04 = function02;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3620r6 c3620r6 = new C3620r6(i3);
            c3620r6.f36140e = function03;
            c3620r6.f36141i = function04;
            c3620r6.f36142v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3620r6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloudSyncOffConfirmationDialog$lambda$0(Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        CloudSyncOffConfirmationDialog(function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void CloudSyncOffConfirmationDialogPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-387472562);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(25);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(26);
                gp0Var.m11851o0(m11815Q2);
            }
            CloudSyncOffConfirmationDialog(function0, (Function0) m11815Q2, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(22);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloudSyncOffConfirmationDialogPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        CloudSyncOffConfirmationDialogPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInSettingsItem(LinkedInConnectionState linkedInConnectionState, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(389916459);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(linkedInConnectionState) : gp0Var.m11836h(linkedInConnectionState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function02) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            boolean z = linkedInConnectionState instanceof LinkedInConnectionState.Connected;
            if (z) {
                i3 = C1966R.string.linkedin_settings_description_connected;
            } else if (Intrinsics.m14858c(linkedInConnectionState, LinkedInConnectionState.Failed.INSTANCE)) {
                i3 = C1966R.string.linkedin_settings_description_failed;
            } else {
                if (!Intrinsics.m14858c(linkedInConnectionState, LinkedInConnectionState.Unknown.INSTANCE) && !Intrinsics.m14858c(linkedInConnectionState, LinkedInConnectionState.NotConnected.INSTANCE) && !(linkedInConnectionState instanceof LinkedInConnectionState.Connecting)) {
                    ra0.m18540d();
                    return;
                }
                i3 = C1966R.string.linkedin_settings_description_not_connected;
            }
            SettingsItemKt.SettingsItem(xe4.m20884w(gp0Var, C1966R.string.linkedin_settings_title), z ? function02 : function0, null, xe4.m20884w(gp0Var, i3), false, gp0Var, 0, 20);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(20);
            c3793vf.f40340v = linkedInConnectionState;
            c3793vf.f40341w = function0;
            c3793vf.f40338e = function02;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInSettingsItem$lambda$0(LinkedInConnectionState linkedInConnectionState, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        LinkedInSettingsItem(linkedInConnectionState, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInSettingsItemConnectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1914401109);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectionState.Connected connected = new LinkedInConnectionState.Connected(true);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(10);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(11);
                gp0Var.m11851o0(m11815Q2);
            }
            LinkedInSettingsItem(connected, function0, (Function0) m11815Q2, gp0Var, 432);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(28);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInSettingsItemConnectedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LinkedInSettingsItemConnectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInSettingsItemFailedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(196577763);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectionState.Failed failed = LinkedInConnectionState.Failed.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(3);
                gp0Var.m11851o0(m11815Q2);
            }
            LinkedInSettingsItem(failed, function0, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(24);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInSettingsItemFailedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LinkedInSettingsItemFailedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LinkedInSettingsItemNotConnectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-712844324);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            LinkedInConnectionState.NotConnected notConnected = LinkedInConnectionState.NotConnected.INSTANCE;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(7);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(8);
                gp0Var.m11851o0(m11815Q2);
            }
            LinkedInSettingsItem(notConnected, function0, (Function0) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(26);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkedInSettingsItemNotConnectedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LinkedInSettingsItemNotConnectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NotetakerPromoCard(NotetakerBannerVariant notetakerBannerVariant, Function0<Unit> function0, Function1<? super NotetakerBannerVariant, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        Pair pair;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-70972303);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11828d(notetakerBannerVariant.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 256 : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object m11815Q = gp0Var.m11815Q();
            if (z || m11815Q == xo0.f42596a) {
                m11815Q = new SettingsScreenKt$NotetakerPromoCard$1$1(function1, notetakerBannerVariant, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, notetakerBannerVariant, (Function2) m11815Q);
            int i3 = WhenMappings.$EnumSwitchMapping$1[notetakerBannerVariant.ordinal()];
            if (i3 == 1) {
                pair = new Pair(Integer.valueOf(C1966R.string.notetaker_banner_info_title), Integer.valueOf(C1966R.string.notetaker_banner_info_body));
            } else {
                if (i3 != 2) {
                    ra0.m18540d();
                    return;
                }
                pair = new Pair(Integer.valueOf(C1966R.string.notetaker_banner_try_desktop_title), Integer.valueOf(C1966R.string.notetaker_banner_try_desktop_body));
            }
            function02 = function0;
            PromoCardKt.PromoCard(xe4.m20884w(gp0Var, ((Number) pair.f27293d).intValue()), xe4.m20884w(gp0Var, ((Number) pair.f27294e).intValue()), xe4.m20884w(gp0Var, C1966R.string.dismiss_content_description), function02, null, gp0Var, (i2 << 6) & 7168, 16);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(19);
            c3793vf.f40340v = notetakerBannerVariant;
            c3793vf.f40341w = function02;
            c3793vf.f40338e = function1;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotetakerPromoCard$lambda$1(NotetakerBannerVariant notetakerBannerVariant, Function0 function0, Function1 function1, int i, yo0 yo0Var, int i2) {
        NotetakerPromoCard(notetakerBannerVariant, function0, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NotetakerPromoCardInfoPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1019134810);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            NotetakerBannerVariant notetakerBannerVariant = NotetakerBannerVariant.INFO;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(9);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new lf5(17);
                gp0Var.m11851o0(m11815Q2);
            }
            NotetakerPromoCard(notetakerBannerVariant, function0, (Function1) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(27);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotetakerPromoCardInfoPreview$lambda$1$0(NotetakerBannerVariant notetakerBannerVariant) {
        notetakerBannerVariant.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotetakerPromoCardInfoPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        NotetakerPromoCardInfoPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void NotetakerPromoCardTryDesktopPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-703170663);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            NotetakerBannerVariant notetakerBannerVariant = NotetakerBannerVariant.TRY_DESKTOP;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new lf5(13);
                gp0Var.m11851o0(m11815Q2);
            }
            NotetakerPromoCard(notetakerBannerVariant, function0, (Function1) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(23);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotetakerPromoCardTryDesktopPreview$lambda$1$0(NotetakerBannerVariant notetakerBannerVariant) {
        notetakerBannerVariant.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotetakerPromoCardTryDesktopPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        NotetakerPromoCardTryDesktopPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SectionHeader(String str, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1349199417);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (gp0Var2.m11817V(i2 & 1, (i2 & 3) != 2)) {
            DpSize dpSize = DpSize.INSTANCE;
            gp0Var = gp0Var2;
            h76.m12055d(str, qa7.m18211U(xu3.f42743d, dpSize.m22707getExtraSmallD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), 0.0f, dpSize.m22714getMediumSmallD9Ej5fM(), 4), CardBackground, null, CardBackground, null, CardBackground, null, CardBackground, 0, false, 0, 0, null, TypeKt.getSettingsSectionHeaderStyle(), gp0Var, i2 & 14, 0, 131068);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C0006a5 c0006a5 = new C0006a5(3);
            c0006a5.f147e = str;
            c0006a5.f148i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c0006a5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionHeader$lambda$0(String str, int i, yo0 yo0Var, int i2) {
        SectionHeader(str, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SettingsComposable(List<Language> list, boolean z, LockReason lockReason, boolean z2, boolean z3, LocalDataPolicy localDataPolicy, boolean z4, boolean z5, Function0<Unit> function0, boolean z6, boolean z7, NotetakerBannerVariant notetakerBannerVariant, String str, boolean z8, boolean z9, LinkedInConnectionState linkedInConnectionState, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function1<? super Boolean, Unit> function1, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13, Function1<? super Boolean, Unit> function14, Function0<Unit> function06, Function1<? super NotetakerBannerVariant, Unit> function15, Function0<Unit> function07, Function0<Unit> function08, Function0<Unit> function09, Function0<Unit> function010, Function0<Unit> function011, Function0<Unit> function012, yo0 yo0Var, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        boolean z10;
        boolean z11;
        gp0 gp0Var;
        String str2;
        LockReason lockReason2;
        boolean z12;
        boolean z13;
        LocalDataPolicy localDataPolicy2;
        boolean z14;
        boolean z15;
        Function0<Unit> function013;
        boolean z16;
        boolean z17;
        NotetakerBannerVariant notetakerBannerVariant2;
        boolean z18;
        LinkedInConnectionState linkedInConnectionState2;
        Function0<Unit> function014;
        Function0<Unit> function015;
        Function1<? super Boolean, Unit> function16;
        Function1<? super Boolean, Unit> function17;
        Function1<? super Boolean, Unit> function18;
        Function1<? super NotetakerBannerVariant, Unit> function19;
        Function0<Unit> function016;
        Function0<Unit> function017;
        Function0<Unit> function018;
        Function0<Unit> function019;
        Function0<Unit> function020;
        Function0<Unit> function021;
        t05 m11860u;
        Function0<Unit> function022;
        Function0<Unit> function023;
        Function0<Unit> function024;
        Function0<Unit> function025;
        boolean z19;
        Function1<? super Boolean, Unit> function110;
        Function1<? super Boolean, Unit> function111;
        Function1<? super Boolean, Unit> function112;
        Function1<? super Boolean, Unit> function113;
        Function1<? super Boolean, Unit> function114;
        Function1<? super Boolean, Unit> function115;
        Function1<? super NotetakerBannerVariant, Unit> function116;
        boolean z20;
        Function0<Unit> function026;
        LocalDataPolicy localDataPolicy3;
        Function0<Unit> function027;
        boolean z21;
        Function0<Unit> function028;
        LockReason lockReason3;
        Function0<Unit> function029;
        Function0<Unit> function030;
        Function0<Unit> function031;
        Function0<Unit> function032;
        Function0<Unit> function033;
        Function0<Unit> function034;
        Function0<Unit> function035;
        list.getClass();
        str.getClass();
        function02.getClass();
        function03.getClass();
        function1.getClass();
        function06.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(788458433);
        if ((i & 6) == 0) {
            i7 = ((i & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i;
        } else {
            i7 = i;
        }
        int i44 = i7;
        if ((i & 48) == 0) {
            i8 = i44 | (gp0Var2.m11834g(z) ? 32 : 16);
        } else {
            i8 = i44;
        }
        int i45 = i5 & 4;
        if (i45 != 0) {
            i9 = i8 | 384;
        } else {
            int i46 = i8;
            if ((i & 384) == 0) {
                i9 = i46 | (gp0Var2.m11828d(lockReason == null ? -1 : lockReason.ordinal()) ? 256 : 128);
            } else {
                i9 = i46;
            }
        }
        int i47 = i5 & 8;
        if (i47 != 0) {
            i10 = i9 | 3072;
        } else {
            int i48 = i9;
            if ((i & 3072) == 0) {
                i48 |= gp0Var2.m11834g(z2) ? 2048 : 1024;
            }
            i10 = i48;
        }
        int i49 = i5 & 16;
        if (i49 != 0) {
            i11 = i10 | 24576;
        } else {
            int i50 = i10;
            if ((i & 24576) == 0) {
                i11 = i50 | (gp0Var2.m11834g(z3) ? 16384 : 8192);
            } else {
                i11 = i50;
            }
        }
        int i51 = i5 & 32;
        int i52 = ETagPayloadStore.CHUNK_CHARS;
        if (i51 != 0) {
            i11 |= 196608;
        } else if ((i & 196608) == 0) {
            i11 |= gp0Var2.m11828d(localDataPolicy == null ? -1 : localDataPolicy.ordinal()) ? 131072 : 65536;
        }
        int i53 = i5 & 64;
        if (i53 != 0) {
            i11 |= 1572864;
            i12 = i53;
        } else {
            i12 = i53;
            if ((i & 1572864) == 0) {
                i11 |= gp0Var2.m11834g(z4) ? 1048576 : 524288;
            }
        }
        int i54 = i5 & 128;
        if (i54 != 0) {
            i11 |= 12582912;
        } else if ((i & 12582912) == 0) {
            i13 = i54;
            i11 |= gp0Var2.m11834g(z5) ? 8388608 : 4194304;
            i14 = i5 & y13.f42929j;
            if (i14 == 0) {
                i11 |= 100663296;
            } else if ((i & 100663296) == 0) {
                i15 = i14;
                i11 |= gp0Var2.m11836h(function0) ? 67108864 : 33554432;
                i16 = i5 & 512;
                int i55 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                if (i16 != 0) {
                    i11 |= WordLimitSheetLaunch.FLAGS;
                } else if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                    i17 = i16;
                    i11 |= gp0Var2.m11834g(z6) ? 536870912 : 268435456;
                    i18 = i5 & 1024;
                    if (i18 == 0) {
                        i20 = i2 | 6;
                        i19 = i18;
                    } else if ((i2 & 6) == 0) {
                        i19 = i18;
                        i20 = i2 | (gp0Var2.m11834g(z7) ? 4 : 2);
                    } else {
                        i19 = i18;
                        i20 = i2;
                    }
                    i21 = i5 & 2048;
                    if (i21 == 0) {
                        i20 |= 48;
                    } else if ((i2 & 48) == 0) {
                        i22 = i21;
                        i20 |= gp0Var2.m11828d(notetakerBannerVariant != null ? notetakerBannerVariant.ordinal() : -1) ? 32 : 16;
                        if ((i2 & 384) == 0) {
                            i20 |= gp0Var2.m11832f(str) ? 256 : 128;
                        }
                        if ((i2 & 3072) == 0) {
                            i20 |= gp0Var2.m11834g(z8) ? 2048 : 1024;
                        }
                        i23 = i20;
                        i24 = i5 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                        if (i24 != 0) {
                            i23 |= 24576;
                            i25 = i24;
                        } else {
                            i25 = i24;
                            if ((i2 & 24576) == 0) {
                                i23 |= gp0Var2.m11834g(z9) ? 16384 : 8192;
                                i26 = i5 & 32768;
                                if (i26 == 0) {
                                    i23 |= 196608;
                                } else if ((i2 & 196608) == 0) {
                                    i23 |= (i2 & ETagPayloadStore.WRITE_BUFFER_BYTES) == 0 ? gp0Var2.m11832f(linkedInConnectionState) : gp0Var2.m11836h(linkedInConnectionState) ? 131072 : 65536;
                                }
                                if ((i2 & 1572864) == 0) {
                                    i23 |= gp0Var2.m11836h(function02) ? 1048576 : 524288;
                                }
                                if ((i2 & 12582912) == 0) {
                                    i23 |= gp0Var2.m11836h(function03) ? 8388608 : 4194304;
                                }
                                i27 = i5 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                                if (i27 == 0) {
                                    i23 |= 100663296;
                                } else if ((i2 & 100663296) == 0) {
                                    i23 |= gp0Var2.m11836h(function04) ? 67108864 : 33554432;
                                }
                                i28 = i5 & 524288;
                                if (i28 == 0) {
                                    i23 |= WordLimitSheetLaunch.FLAGS;
                                } else if ((i2 & WordLimitSheetLaunch.FLAGS) == 0) {
                                    i23 |= gp0Var2.m11836h(function05) ? 536870912 : 268435456;
                                }
                                if ((i3 & 6) != 0) {
                                    i29 = i3 | (gp0Var2.m11836h(function1) ? 4 : 2);
                                } else {
                                    i29 = i3;
                                }
                                i30 = i5 & 2097152;
                                if (i30 == 0) {
                                    i29 |= 48;
                                } else if ((i3 & 48) == 0) {
                                    i29 |= gp0Var2.m11836h(function12) ? 32 : 16;
                                }
                                int i56 = i29;
                                i31 = i5 & 4194304;
                                if (i31 == 0) {
                                    i32 = i56 | 384;
                                } else if ((i3 & 384) == 0) {
                                    i32 = i56 | (gp0Var2.m11836h(function13) ? 256 : 128);
                                } else {
                                    i32 = i56;
                                }
                                i33 = i5 & 8388608;
                                if (i33 == 0) {
                                    i34 = i32 | 3072;
                                } else {
                                    i34 = i32;
                                    if ((i3 & 3072) == 0) {
                                        i34 |= gp0Var2.m11836h(function14) ? 2048 : 1024;
                                        if ((i3 & 24576) == 0) {
                                            i34 |= gp0Var2.m11836h(function06) ? 16384 : 8192;
                                        }
                                        i35 = i5 & 33554432;
                                        if (i35 != 0) {
                                            i34 |= 196608;
                                        } else if ((i3 & 196608) == 0) {
                                            i36 = i35;
                                            if (gp0Var2.m11836h(function15)) {
                                                i52 = 131072;
                                            }
                                            i34 |= i52;
                                            i37 = i5 & 67108864;
                                            if (i37 == 0) {
                                                i34 |= 1572864;
                                            } else if ((i3 & 1572864) == 0) {
                                                i34 |= gp0Var2.m11836h(function07) ? 1048576 : 524288;
                                            }
                                            i38 = i5 & 134217728;
                                            if (i38 == 0) {
                                                i34 |= 12582912;
                                            } else if ((i3 & 12582912) == 0) {
                                                i34 |= gp0Var2.m11836h(function08) ? 8388608 : 4194304;
                                            }
                                            i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                                            if (i39 == 0) {
                                                i34 |= 100663296;
                                            } else if ((i3 & 100663296) == 0) {
                                                i34 |= gp0Var2.m11836h(function09) ? 67108864 : 33554432;
                                            }
                                            i40 = i5 & 536870912;
                                            if (i40 == 0) {
                                                i34 |= WordLimitSheetLaunch.FLAGS;
                                            } else if ((i3 & WordLimitSheetLaunch.FLAGS) == 0) {
                                                if (gp0Var2.m11836h(function010)) {
                                                    i55 = 536870912;
                                                }
                                                i34 |= i55;
                                            }
                                            i41 = i5 & 1073741824;
                                            if (i41 == 0) {
                                                i42 = i4 | 6;
                                            } else if ((i4 & 6) == 0) {
                                                i42 = i4 | (gp0Var2.m11836h(function011) ? 4 : 2);
                                            } else {
                                                i42 = i4;
                                            }
                                            i43 = i6 & 1;
                                            if (i43 == 0) {
                                                i42 |= 48;
                                            } else if ((i4 & 48) == 0) {
                                                i42 |= gp0Var2.m11836h(function012) ? 32 : 16;
                                            }
                                            int i57 = 19;
                                            if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
                                                z10 = z;
                                                z11 = z8;
                                                gp0Var = gp0Var2;
                                                str2 = str;
                                                gp0Var.m11820Y();
                                                lockReason2 = lockReason;
                                                z12 = z2;
                                                z13 = z3;
                                                localDataPolicy2 = localDataPolicy;
                                                z14 = z4;
                                                z15 = z5;
                                                function013 = function0;
                                                z16 = z6;
                                                z17 = z7;
                                                notetakerBannerVariant2 = notetakerBannerVariant;
                                                z18 = z9;
                                                linkedInConnectionState2 = linkedInConnectionState;
                                                function014 = function04;
                                                function015 = function05;
                                                function16 = function12;
                                                function17 = function13;
                                                function18 = function14;
                                                function19 = function15;
                                                function016 = function07;
                                                function017 = function08;
                                                function018 = function09;
                                                function019 = function010;
                                                function020 = function011;
                                                function021 = function012;
                                            } else {
                                                LockReason lockReason4 = i45 != 0 ? null : lockReason;
                                                boolean z22 = i47 != 0 ? true : z2;
                                                boolean z23 = i49 != 0 ? false : z3;
                                                LocalDataPolicy localDataPolicy4 = i51 != 0 ? LocalDataPolicy.StoreNormally : localDataPolicy;
                                                boolean z24 = i12 != 0 ? false : z4;
                                                boolean z25 = i13 != 0 ? true : z5;
                                                Object obj = xo0.f42596a;
                                                boolean z26 = z22;
                                                if (i15 != 0) {
                                                    Object m11815Q = gp0Var2.m11815Q();
                                                    if (m11815Q == obj) {
                                                        m11815Q = new qj5(15);
                                                        gp0Var2.m11851o0(m11815Q);
                                                    }
                                                    function022 = (Function0) m11815Q;
                                                } else {
                                                    function022 = function0;
                                                }
                                                boolean z27 = i17 != 0 ? true : z6;
                                                boolean z28 = i19 != 0 ? false : z7;
                                                boolean z29 = z27;
                                                NotetakerBannerVariant notetakerBannerVariant3 = i22 != 0 ? null : notetakerBannerVariant;
                                                boolean z30 = i25 != 0 ? false : z9;
                                                LinkedInConnectionState linkedInConnectionState3 = i26 != 0 ? LinkedInConnectionState.Unknown.INSTANCE : linkedInConnectionState;
                                                if (i27 != 0) {
                                                    Object m11815Q2 = gp0Var2.m11815Q();
                                                    if (m11815Q2 == obj) {
                                                        m11815Q2 = new qj5(i57);
                                                        gp0Var2.m11851o0(m11815Q2);
                                                    }
                                                    function023 = (Function0) m11815Q2;
                                                } else {
                                                    function023 = function04;
                                                }
                                                if (i28 != 0) {
                                                    Object m11815Q3 = gp0Var2.m11815Q();
                                                    if (m11815Q3 == obj) {
                                                        function024 = function022;
                                                        m11815Q3 = new qj5(20);
                                                        gp0Var2.m11851o0(m11815Q3);
                                                    } else {
                                                        function024 = function022;
                                                    }
                                                    function025 = (Function0) m11815Q3;
                                                } else {
                                                    function024 = function022;
                                                    function025 = function05;
                                                }
                                                if (i30 != 0) {
                                                    Object m11815Q4 = gp0Var2.m11815Q();
                                                    if (m11815Q4 == obj) {
                                                        z19 = z25;
                                                        m11815Q4 = new lf5(23);
                                                        gp0Var2.m11851o0(m11815Q4);
                                                    } else {
                                                        z19 = z25;
                                                    }
                                                    function110 = (Function1) m11815Q4;
                                                } else {
                                                    z19 = z25;
                                                    function110 = function12;
                                                }
                                                if (i31 != 0) {
                                                    Object m11815Q5 = gp0Var2.m11815Q();
                                                    if (m11815Q5 == obj) {
                                                        function111 = function110;
                                                        m11815Q5 = new lf5(24);
                                                        gp0Var2.m11851o0(m11815Q5);
                                                    } else {
                                                        function111 = function110;
                                                    }
                                                    function112 = (Function1) m11815Q5;
                                                } else {
                                                    function111 = function110;
                                                    function112 = function13;
                                                }
                                                if (i33 != 0) {
                                                    Object m11815Q6 = gp0Var2.m11815Q();
                                                    if (m11815Q6 == obj) {
                                                        function113 = function112;
                                                        m11815Q6 = new lf5(25);
                                                        gp0Var2.m11851o0(m11815Q6);
                                                    } else {
                                                        function113 = function112;
                                                    }
                                                    function114 = (Function1) m11815Q6;
                                                } else {
                                                    function113 = function112;
                                                    function114 = function14;
                                                }
                                                if (i36 != 0) {
                                                    Object m11815Q7 = gp0Var2.m11815Q();
                                                    if (m11815Q7 == obj) {
                                                        function115 = function114;
                                                        m11815Q7 = new lf5(26);
                                                        gp0Var2.m11851o0(m11815Q7);
                                                    } else {
                                                        function115 = function114;
                                                    }
                                                    function116 = (Function1) m11815Q7;
                                                } else {
                                                    function115 = function114;
                                                    function116 = function15;
                                                }
                                                if (i37 != 0) {
                                                    Object m11815Q8 = gp0Var2.m11815Q();
                                                    if (m11815Q8 == obj) {
                                                        z20 = z24;
                                                        m11815Q8 = new qj5(22);
                                                        gp0Var2.m11851o0(m11815Q8);
                                                    } else {
                                                        z20 = z24;
                                                    }
                                                    function026 = (Function0) m11815Q8;
                                                } else {
                                                    z20 = z24;
                                                    function026 = function07;
                                                }
                                                if (i38 != 0) {
                                                    Object m11815Q9 = gp0Var2.m11815Q();
                                                    if (m11815Q9 == obj) {
                                                        localDataPolicy3 = localDataPolicy4;
                                                        m11815Q9 = new qj5(23);
                                                        gp0Var2.m11851o0(m11815Q9);
                                                    } else {
                                                        localDataPolicy3 = localDataPolicy4;
                                                    }
                                                    function027 = (Function0) m11815Q9;
                                                } else {
                                                    localDataPolicy3 = localDataPolicy4;
                                                    function027 = function08;
                                                }
                                                if (i39 != 0) {
                                                    Object m11815Q10 = gp0Var2.m11815Q();
                                                    if (m11815Q10 == obj) {
                                                        z21 = z23;
                                                        m11815Q10 = new qj5(24);
                                                        gp0Var2.m11851o0(m11815Q10);
                                                    } else {
                                                        z21 = z23;
                                                    }
                                                    function028 = (Function0) m11815Q10;
                                                } else {
                                                    z21 = z23;
                                                    function028 = function09;
                                                }
                                                if (i40 != 0) {
                                                    Object m11815Q11 = gp0Var2.m11815Q();
                                                    if (m11815Q11 == obj) {
                                                        lockReason3 = lockReason4;
                                                        m11815Q11 = new qj5(16);
                                                        gp0Var2.m11851o0(m11815Q11);
                                                    } else {
                                                        lockReason3 = lockReason4;
                                                    }
                                                    function029 = (Function0) m11815Q11;
                                                } else {
                                                    lockReason3 = lockReason4;
                                                    function029 = function010;
                                                }
                                                if (i41 != 0) {
                                                    Object m11815Q12 = gp0Var2.m11815Q();
                                                    if (m11815Q12 == obj) {
                                                        function030 = function029;
                                                        m11815Q12 = new qj5(17);
                                                        gp0Var2.m11851o0(m11815Q12);
                                                    } else {
                                                        function030 = function029;
                                                    }
                                                    function031 = (Function0) m11815Q12;
                                                } else {
                                                    function030 = function029;
                                                    function031 = function011;
                                                }
                                                if (i43 != 0) {
                                                    Object m11815Q13 = gp0Var2.m11815Q();
                                                    if (m11815Q13 == obj) {
                                                        function032 = function031;
                                                        m11815Q13 = new qj5(18);
                                                        gp0Var2.m11851o0(m11815Q13);
                                                    } else {
                                                        function032 = function031;
                                                    }
                                                    function033 = (Function0) m11815Q13;
                                                } else {
                                                    function032 = function031;
                                                    function033 = function012;
                                                }
                                                Object m11815Q14 = gp0Var2.m11815Q();
                                                if (m11815Q14 == obj) {
                                                    function034 = function027;
                                                    function035 = function033;
                                                    m11815Q14 = new ug4(CardBackground);
                                                    gp0Var2.m11851o0(m11815Q14);
                                                } else {
                                                    function034 = function027;
                                                    function035 = function033;
                                                }
                                                C3423m6 c3423m6 = new C3423m6(13);
                                                c3423m6.f30974e = function02;
                                                c3423m6.f30975i = (gy3) m11815Q14;
                                                VarHandle.storeStoreFence();
                                                C0303a m12497E = i13.m12497E(-389760899, c3423m6, gp0Var2);
                                                long j = ScreenBackground;
                                                rj5 rj5Var = new rj5();
                                                rj5Var.f36584d = notetakerBannerVariant3;
                                                rj5Var.f36586e = function026;
                                                rj5Var.f36591i = function116;
                                                rj5Var.f36593v = list;
                                                rj5Var.f36594w = function03;
                                                rj5Var.f36564A = function023;
                                                rj5Var.f36565B = function025;
                                                rj5Var.f36566L = z30;
                                                rj5Var.f36567M = linkedInConnectionState3;
                                                rj5Var.f36568N = function034;
                                                rj5Var.f36569O = function028;
                                                Function0<Unit> function036 = function030;
                                                rj5Var.f36570P = function036;
                                                lockReason2 = lockReason3;
                                                rj5Var.f36571Q = lockReason2;
                                                boolean z31 = z30;
                                                rj5Var.f36572R = z21;
                                                rj5Var.f36573S = localDataPolicy3;
                                                rj5Var.f36574T = z20;
                                                rj5Var.f36575U = z19;
                                                rj5Var.f36576V = function024;
                                                z11 = z8;
                                                rj5Var.f36577W = z11;
                                                rj5Var.f36578X = function06;
                                                Function0<Unit> function037 = function023;
                                                rj5Var.f36579Y = function032;
                                                rj5Var.f36580Z = function035;
                                                str2 = str;
                                                rj5Var.f36581a0 = str2;
                                                Function0<Unit> function038 = function028;
                                                z10 = z;
                                                rj5Var.f36582b0 = z10;
                                                Function0<Unit> function039 = function025;
                                                rj5Var.f36583c0 = function1;
                                                Function1<? super NotetakerBannerVariant, Unit> function117 = function116;
                                                rj5Var.f36585d0 = z26;
                                                rj5Var.f36587e0 = function111;
                                                rj5Var.f36588f0 = z29;
                                                rj5Var.f36589g0 = function113;
                                                boolean z32 = z28;
                                                rj5Var.f36590h0 = z32;
                                                rj5Var.f36592i0 = function115;
                                                VarHandle.storeStoreFence();
                                                gp0Var = gp0Var2;
                                                ec4.m9965a(null, m12497E, null, null, null, 0, j, CardBackground, null, i13.m12497E(-1054771246, rj5Var, gp0Var2), gp0Var, 806879280, 445);
                                                function017 = function034;
                                                function016 = function026;
                                                function019 = function036;
                                                notetakerBannerVariant2 = notetakerBannerVariant3;
                                                z12 = z26;
                                                z16 = z29;
                                                z18 = z31;
                                                linkedInConnectionState2 = linkedInConnectionState3;
                                                function021 = function035;
                                                function013 = function024;
                                                z15 = z19;
                                                function16 = function111;
                                                function17 = function113;
                                                function18 = function115;
                                                z14 = z20;
                                                localDataPolicy2 = localDataPolicy3;
                                                z13 = z21;
                                                function020 = function032;
                                                function014 = function037;
                                                function018 = function038;
                                                function015 = function039;
                                                function19 = function117;
                                                z17 = z32;
                                            }
                                            m11860u = gp0Var.m11860u();
                                            if (m11860u == null) {
                                                sj5 sj5Var = new sj5();
                                                sj5Var.f37646d = list;
                                                sj5Var.f37648e = z10;
                                                sj5Var.f37653i = lockReason2;
                                                sj5Var.f37662v = z12;
                                                sj5Var.f37663w = z13;
                                                sj5Var.f37626A = localDataPolicy2;
                                                sj5Var.f37627B = z14;
                                                sj5Var.f37628L = z15;
                                                sj5Var.f37629M = function013;
                                                sj5Var.f37630N = z16;
                                                sj5Var.f37631O = z17;
                                                sj5Var.f37632P = notetakerBannerVariant2;
                                                sj5Var.f37633Q = str2;
                                                sj5Var.f37634R = z11;
                                                sj5Var.f37635S = z18;
                                                sj5Var.f37636T = linkedInConnectionState2;
                                                sj5Var.f37637U = function02;
                                                sj5Var.f37638V = function03;
                                                sj5Var.f37639W = function014;
                                                sj5Var.f37640X = function015;
                                                sj5Var.f37641Y = function1;
                                                sj5Var.f37642Z = function16;
                                                sj5Var.f37643a0 = function17;
                                                sj5Var.f37644b0 = function18;
                                                sj5Var.f37645c0 = function06;
                                                sj5Var.f37647d0 = function19;
                                                sj5Var.f37649e0 = function016;
                                                sj5Var.f37650f0 = function017;
                                                sj5Var.f37651g0 = function018;
                                                sj5Var.f37652h0 = function019;
                                                sj5Var.f37654i0 = function020;
                                                sj5Var.f37655j0 = function021;
                                                sj5Var.f37656k0 = i;
                                                sj5Var.f37657l0 = i2;
                                                sj5Var.f37658m0 = i3;
                                                sj5Var.f37659n0 = i4;
                                                sj5Var.f37660o0 = i5;
                                                sj5Var.f37661p0 = i6;
                                                VarHandle.storeStoreFence();
                                                m11860u.f38135d = sj5Var;
                                                return;
                                            }
                                            return;
                                        }
                                        i36 = i35;
                                        i37 = i5 & 67108864;
                                        if (i37 == 0) {
                                        }
                                        i38 = i5 & 134217728;
                                        if (i38 == 0) {
                                        }
                                        i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                                        if (i39 == 0) {
                                        }
                                        i40 = i5 & 536870912;
                                        if (i40 == 0) {
                                        }
                                        i41 = i5 & 1073741824;
                                        if (i41 == 0) {
                                        }
                                        i43 = i6 & 1;
                                        if (i43 == 0) {
                                        }
                                        int i572 = 19;
                                        if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
                                        }
                                        m11860u = gp0Var.m11860u();
                                        if (m11860u == null) {
                                        }
                                    }
                                }
                                if ((i3 & 24576) == 0) {
                                }
                                i35 = i5 & 33554432;
                                if (i35 != 0) {
                                }
                                i36 = i35;
                                i37 = i5 & 67108864;
                                if (i37 == 0) {
                                }
                                i38 = i5 & 134217728;
                                if (i38 == 0) {
                                }
                                i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                                if (i39 == 0) {
                                }
                                i40 = i5 & 536870912;
                                if (i40 == 0) {
                                }
                                i41 = i5 & 1073741824;
                                if (i41 == 0) {
                                }
                                i43 = i6 & 1;
                                if (i43 == 0) {
                                }
                                int i5722 = 19;
                                if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
                                }
                                m11860u = gp0Var.m11860u();
                                if (m11860u == null) {
                                }
                            }
                        }
                        i26 = i5 & 32768;
                        if (i26 == 0) {
                        }
                        if ((i2 & 1572864) == 0) {
                        }
                        if ((i2 & 12582912) == 0) {
                        }
                        i27 = i5 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                        if (i27 == 0) {
                        }
                        i28 = i5 & 524288;
                        if (i28 == 0) {
                        }
                        if ((i3 & 6) != 0) {
                        }
                        i30 = i5 & 2097152;
                        if (i30 == 0) {
                        }
                        int i562 = i29;
                        i31 = i5 & 4194304;
                        if (i31 == 0) {
                        }
                        i33 = i5 & 8388608;
                        if (i33 == 0) {
                        }
                        if ((i3 & 24576) == 0) {
                        }
                        i35 = i5 & 33554432;
                        if (i35 != 0) {
                        }
                        i36 = i35;
                        i37 = i5 & 67108864;
                        if (i37 == 0) {
                        }
                        i38 = i5 & 134217728;
                        if (i38 == 0) {
                        }
                        i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                        if (i39 == 0) {
                        }
                        i40 = i5 & 536870912;
                        if (i40 == 0) {
                        }
                        i41 = i5 & 1073741824;
                        if (i41 == 0) {
                        }
                        i43 = i6 & 1;
                        if (i43 == 0) {
                        }
                        int i57222 = 19;
                        if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u == null) {
                        }
                    }
                    i22 = i21;
                    if ((i2 & 384) == 0) {
                    }
                    if ((i2 & 3072) == 0) {
                    }
                    i23 = i20;
                    i24 = i5 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                    if (i24 != 0) {
                    }
                    i26 = i5 & 32768;
                    if (i26 == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    i27 = i5 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                    if (i27 == 0) {
                    }
                    i28 = i5 & 524288;
                    if (i28 == 0) {
                    }
                    if ((i3 & 6) != 0) {
                    }
                    i30 = i5 & 2097152;
                    if (i30 == 0) {
                    }
                    int i5622 = i29;
                    i31 = i5 & 4194304;
                    if (i31 == 0) {
                    }
                    i33 = i5 & 8388608;
                    if (i33 == 0) {
                    }
                    if ((i3 & 24576) == 0) {
                    }
                    i35 = i5 & 33554432;
                    if (i35 != 0) {
                    }
                    i36 = i35;
                    i37 = i5 & 67108864;
                    if (i37 == 0) {
                    }
                    i38 = i5 & 134217728;
                    if (i38 == 0) {
                    }
                    i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                    if (i39 == 0) {
                    }
                    i40 = i5 & 536870912;
                    if (i40 == 0) {
                    }
                    i41 = i5 & 1073741824;
                    if (i41 == 0) {
                    }
                    i43 = i6 & 1;
                    if (i43 == 0) {
                    }
                    int i572222 = 19;
                    if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                    }
                }
                i17 = i16;
                i18 = i5 & 1024;
                if (i18 == 0) {
                }
                i21 = i5 & 2048;
                if (i21 == 0) {
                }
                i22 = i21;
                if ((i2 & 384) == 0) {
                }
                if ((i2 & 3072) == 0) {
                }
                i23 = i20;
                i24 = i5 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
                if (i24 != 0) {
                }
                i26 = i5 & 32768;
                if (i26 == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                i27 = i5 & ETagPayloadStore.WRITE_BUFFER_BYTES;
                if (i27 == 0) {
                }
                i28 = i5 & 524288;
                if (i28 == 0) {
                }
                if ((i3 & 6) != 0) {
                }
                i30 = i5 & 2097152;
                if (i30 == 0) {
                }
                int i56222 = i29;
                i31 = i5 & 4194304;
                if (i31 == 0) {
                }
                i33 = i5 & 8388608;
                if (i33 == 0) {
                }
                if ((i3 & 24576) == 0) {
                }
                i35 = i5 & 33554432;
                if (i35 != 0) {
                }
                i36 = i35;
                i37 = i5 & 67108864;
                if (i37 == 0) {
                }
                i38 = i5 & 134217728;
                if (i38 == 0) {
                }
                i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                if (i39 == 0) {
                }
                i40 = i5 & 536870912;
                if (i40 == 0) {
                }
                i41 = i5 & 1073741824;
                if (i41 == 0) {
                }
                i43 = i6 & 1;
                if (i43 == 0) {
                }
                int i5722222 = 19;
                if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            i15 = i14;
            i16 = i5 & 512;
            int i552 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
            if (i16 != 0) {
            }
            i17 = i16;
            i18 = i5 & 1024;
            if (i18 == 0) {
            }
            i21 = i5 & 2048;
            if (i21 == 0) {
            }
            i22 = i21;
            if ((i2 & 384) == 0) {
            }
            if ((i2 & 3072) == 0) {
            }
            i23 = i20;
            i24 = i5 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
            if (i24 != 0) {
            }
            i26 = i5 & 32768;
            if (i26 == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            i27 = i5 & ETagPayloadStore.WRITE_BUFFER_BYTES;
            if (i27 == 0) {
            }
            i28 = i5 & 524288;
            if (i28 == 0) {
            }
            if ((i3 & 6) != 0) {
            }
            i30 = i5 & 2097152;
            if (i30 == 0) {
            }
            int i562222 = i29;
            i31 = i5 & 4194304;
            if (i31 == 0) {
            }
            i33 = i5 & 8388608;
            if (i33 == 0) {
            }
            if ((i3 & 24576) == 0) {
            }
            i35 = i5 & 33554432;
            if (i35 != 0) {
            }
            i36 = i35;
            i37 = i5 & 67108864;
            if (i37 == 0) {
            }
            i38 = i5 & 134217728;
            if (i38 == 0) {
            }
            i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
            if (i39 == 0) {
            }
            i40 = i5 & 536870912;
            if (i40 == 0) {
            }
            i41 = i5 & 1073741824;
            if (i41 == 0) {
            }
            i43 = i6 & 1;
            if (i43 == 0) {
            }
            int i57222222 = 19;
            if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        i13 = i54;
        i14 = i5 & y13.f42929j;
        if (i14 == 0) {
        }
        i15 = i14;
        i16 = i5 & 512;
        int i5522 = BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
        if (i16 != 0) {
        }
        i17 = i16;
        i18 = i5 & 1024;
        if (i18 == 0) {
        }
        i21 = i5 & 2048;
        if (i21 == 0) {
        }
        i22 = i21;
        if ((i2 & 384) == 0) {
        }
        if ((i2 & 3072) == 0) {
        }
        i23 = i20;
        i24 = i5 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED;
        if (i24 != 0) {
        }
        i26 = i5 & 32768;
        if (i26 == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        i27 = i5 & ETagPayloadStore.WRITE_BUFFER_BYTES;
        if (i27 == 0) {
        }
        i28 = i5 & 524288;
        if (i28 == 0) {
        }
        if ((i3 & 6) != 0) {
        }
        i30 = i5 & 2097152;
        if (i30 == 0) {
        }
        int i5622222 = i29;
        i31 = i5 & 4194304;
        if (i31 == 0) {
        }
        i33 = i5 & 8388608;
        if (i33 == 0) {
        }
        if ((i3 & 24576) == 0) {
        }
        i35 = i5 & 33554432;
        if (i35 != 0) {
        }
        i36 = i35;
        i37 = i5 & 67108864;
        if (i37 == 0) {
        }
        i38 = i5 & 134217728;
        if (i38 == 0) {
        }
        i39 = i5 & BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
        if (i39 == 0) {
        }
        i40 = i5 & 536870912;
        if (i40 == 0) {
        }
        i41 = i5 & 1073741824;
        if (i41 == 0) {
        }
        i43 = i6 & 1;
        if (i43 == 0) {
        }
        int i572222222 = 19;
        if (gp0Var2.m11817V(i11 & 1, ((i11 & 306783379) != 306783378 && (i23 & 306783379) == 306783378 && (i34 & 306783379) == 306783378 && (i42 & 19) == 18) ? false : true)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final long SettingsComposable$lambda$14(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void SettingsComposable$lambda$15(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$16(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Function2<yo0, Integer, Unit> m22876getLambda$1388797704$ui = ComposableSingletons$SettingsScreenKt.INSTANCE.m22876getLambda$1388797704$ui();
            C3423m6 c3423m6 = new C3423m6(12);
            c3423m6.f30974e = function0;
            c3423m6.f30975i = gy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-318234698, c3423m6, gp0Var);
            float f = ua6.f39355a;
            AbstractC0239a.m834a(m22876getLambda$1388797704$ui, null, m12497E, null, 0.0f, null, ua6.m19769c(ScreenBackground, CardBackground, CardBackground, CardBackground, CardBackground, CardBackground, gp0Var, 62), gp0Var, 390, 186);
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
    public static final Unit SettingsComposable$lambda$16$0(Function0 function0, gy3 gy3Var, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            long SettingsComposable$lambda$14 = SettingsComposable$lambda$14(gy3Var);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3583q6 c3583q6 = new C3583q6(9);
            c3583q6.f35237e = function0;
            c3583q6.f35238i = gy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3583q6);
            obj = c3583q6;
            TopBarBackNavIconKt.TopBarBackNavIcon(SettingsComposable$lambda$14, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$16$0$0$0(Function0 function0, gy3 gy3Var, long j) {
        SettingsComposable$lambda$15(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$17(NotetakerBannerVariant notetakerBannerVariant, Function0 function0, Function1 function1, List list, Function0 function02, Function0 function03, Function0 function04, boolean z, LinkedInConnectionState linkedInConnectionState, Function0 function05, Function0 function06, Function0 function07, LockReason lockReason, boolean z2, LocalDataPolicy localDataPolicy, boolean z3, boolean z4, Function0 function08, boolean z5, Function0 function09, Function0 function010, Function0 function011, String str, boolean z6, Function1 function12, boolean z7, Function1 function13, boolean z8, Function1 function14, boolean z9, Function1 function15, cd4 cd4Var, yo0 yo0Var, int i) {
        int i2;
        String str2;
        cd4Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(cd4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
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
            Function0 function012 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function012);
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
            Function1 function16 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function16);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            xu3 xu3Var = xu3.f42743d;
            if (notetakerBannerVariant != null) {
                gp0Var.m11831e0(-67802740);
                NotetakerPromoCard(notetakerBannerVariant, function0, function1, gp0Var, 0);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-67512518);
                gp0Var.m11854q(false);
            }
            SectionHeader("GENERAL", gp0Var, 6);
            boolean m11832f = gp0Var.m11832f(list);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                m11815Q = list.isEmpty() ? "No languages selected" : CollectionsKt.m14762S(list, " · ", null, null, new lf5(21), 30);
                gp0Var.m11851o0(m11815Q);
            }
            SettingsItemKt.SettingsItem("Languages", function02, null, (String) m11815Q, false, gp0Var, 6, 20);
            AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var);
            SettingsItemKt.SettingsItem("Flow Bubble Size", function03, null, null, false, gp0Var, 6, 28);
            AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var);
            SettingsItemKt.SettingsItem("Flow Bubble Opacity", function04, null, null, false, gp0Var, 6, 28);
            if (z) {
                gp0Var.m11831e0(-66546093);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                LinkedInSettingsItem(linkedInConnectionState, function05, function06, gp0Var, 0);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-66231846);
                gp0Var.m11854q(false);
            }
            UpgradeToProSettingsItemKt.UpgradeToProSettingsItem(function07, null, gp0Var, 0, 2);
            SectionHeader("DATA & PRIVACY", gp0Var, 6);
            boolean m11828d = gp0Var.m11828d(lockReason == null ? -1 : lockReason.ordinal());
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11828d || m11815Q2 == tf6Var) {
                int i3 = lockReason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[lockReason.ordinal()];
                if (i3 == -1) {
                    str2 = IMPROVE_MODEL_SUBTITLE;
                } else if (i3 == 1) {
                    str2 = IMPROVE_MODEL_COMPLIANCE_LOCKED_SUBTITLE;
                } else {
                    if (i3 != 2) {
                        ra0.m18540d();
                        return null;
                    }
                    str2 = IMPROVE_MODEL_LOCKED_SUBTITLE;
                }
                m11815Q2 = str2;
                gp0Var.m11851o0(m11815Q2);
            }
            String str3 = (String) m11815Q2;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            long j = CardBackground;
            e95 e95Var = CardShape;
            av3 m17278w = nx3.m17278w(nx3.m17272q(m626e, j, e95Var), e95Var);
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17278w);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function012);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a2, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function16);
            ha4.m12129z(gp0Var, m1010d2, function24);
            SettingsToggleRowKt.SettingsToggleRow("Improve the model for everyone", str3, z6, function12, null, false, false, lockReason, gp0Var, 6, 112);
            SettingsToggleRowKt.SettingsToggleRow("Dictation cloud storage", CLOUD_STORAGE_SUBTITLE, z7, function13, null, false, false, null, gp0Var, 54, 240);
            gp0Var.m11854q(true);
            if (z2) {
                gp0Var.m11831e0(-64052267);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                LocalDataStorageSettingKt.LocalDataStorageRow(localDataPolicy, z3, z4, function08, gp0Var, 0);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-63709190);
                gp0Var.m11854q(false);
            }
            if (z5) {
                gp0Var.m11831e0(-63567799);
                SectionHeader("INTERNAL", gp0Var, 6);
                av3 m17278w2 = nx3.m17278w(nx3.m17272q(AbstractC0119b.m626e(xu3Var, 1.0f), j, e95Var), e95Var);
                ql0 m17638a3 = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
                int hashCode3 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l3 = gp0Var.m11844l();
                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m17278w2);
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function012);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m17638a3, function2);
                ha4.m12129z(gp0Var, m11844l3, function22);
                db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function16);
                ha4.m12129z(gp0Var, m1010d3, function24);
                SettingsToggleRowKt.SettingsToggleRow("Context awareness", "Allow Flow to use limited, relevant text content from the app you're dictating in to spell names correctly and better understand you.", z8, function14, null, false, false, null, gp0Var, 6, 240);
                SettingsToggleRowKt.SettingsToggleRow("Show bubble without keyboard", "Show Flow bubble when focused on a text field even if the keyboard is not visible", z9, function15, null, false, false, null, gp0Var, 54, 240);
                gp0Var.m11854q(true);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                SettingsItemKt.SettingsItem("Restart onboarding", function09, null, "Reset for testing", false, gp0Var, 3078, 20);
                BillingPlanOverrideInternalSettingsItemKt.BillingPlanOverrideInternalSettingsItem(function010, null, gp0Var, 0, 2);
                WeeklyLimitOverrideInternalSettingsItemKt.WeeklyLimitOverrideInternalSettingsItem(function011, null, gp0Var, 0, 2);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-62044614);
                gp0Var.m11854q(false);
            }
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
            h76.m12055d(str, qa7.m18211U(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14), CardBackground, null, CardBackground, null, CardBackground, null, CardBackground, 0, false, 0, 0, null, TypeKt.getSettingsSectionHeaderStyle(), gp0Var, 0, 0, 131068);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence SettingsComposable$lambda$17$0$0$0(Language language) {
        language.getClass();
        return language.getDisplayName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$18(List list, boolean z, LockReason lockReason, boolean z2, boolean z3, LocalDataPolicy localDataPolicy, boolean z4, boolean z5, Function0 function0, boolean z6, boolean z7, NotetakerBannerVariant notetakerBannerVariant, String str, boolean z8, boolean z9, LinkedInConnectionState linkedInConnectionState, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function0 function06, Function1 function15, Function0 function07, Function0 function08, Function0 function09, Function0 function010, Function0 function011, Function0 function012, int i, int i2, int i3, int i4, int i5, int i6, yo0 yo0Var, int i7) {
        SettingsComposable(list, z, lockReason, z2, z3, localDataPolicy, z4, z5, function0, z6, z7, notetakerBannerVariant, str, z8, z9, linkedInConnectionState, function02, function03, function04, function05, function1, function12, function13, function14, function06, function15, function07, function08, function09, function010, function011, function012, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), ec4.m9957S(i3), ec4.m9957S(i4), i5, i6);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$3$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$4$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$5$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposable$lambda$6$0(NotetakerBannerVariant notetakerBannerVariant) {
        notetakerBannerVariant.getClass();
        return Unit.f27308a;
    }

    private static final void SettingsComposableComplianceLockedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(98036263);
        if (gp0Var2.m11817V(i & 1, i != 0)) {
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            LockReason lockReason = LockReason.Compliance;
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(4);
                gp0Var2.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(5);
                gp0Var2.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new lf5(14);
                gp0Var2.m11851o0(m11815Q3);
            }
            Function1 function1 = (Function1) m11815Q3;
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new lf5(15);
                gp0Var2.m11851o0(m11815Q4);
            }
            Function1 function12 = (Function1) m11815Q4;
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = new qj5(6);
                gp0Var2.m11851o0(m11815Q5);
            }
            gp0Var = gp0Var2;
            SettingsComposable(m14794c, false, lockReason, false, false, null, false, false, null, false, false, null, "APP VERSION 0.0.0", false, false, null, function0, function02, null, null, function1, function12, null, null, (Function0) m11815Q5, null, null, null, null, null, null, null, gp0Var, 3504, 14159232, 24630, 0, 2127351792, 1);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(25);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposableComplianceLockedPreview$lambda$2$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposableComplianceLockedPreview$lambda$3$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposableComplianceLockedPreview$lambda$5(int i, yo0 yo0Var, int i2) {
        SettingsComposableComplianceLockedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SettingsComposableLockedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-111091476);
        if (gp0Var2.m11817V(i & 1, i != 0)) {
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            LockReason lockReason = LockReason.Organization;
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qj5(12);
                gp0Var2.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(13);
                gp0Var2.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new lf5(19);
                gp0Var2.m11851o0(m11815Q3);
            }
            Function1 function1 = (Function1) m11815Q3;
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new lf5(20);
                gp0Var2.m11851o0(m11815Q4);
            }
            Function1 function12 = (Function1) m11815Q4;
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = new qj5(14);
                gp0Var2.m11851o0(m11815Q5);
            }
            gp0Var = gp0Var2;
            SettingsComposable(m14794c, false, lockReason, false, false, null, false, false, null, false, false, null, "APP VERSION 0.0.0", false, false, null, function0, function02, null, null, function1, function12, null, null, (Function0) m11815Q5, null, null, null, null, null, null, null, gp0Var, 3504, 14159232, 24630, 0, 2127351792, 1);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            of5 of5Var = new of5(29);
            of5Var.f33419e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = of5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposableLockedPreview$lambda$2$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposableLockedPreview$lambda$3$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposableLockedPreview$lambda$5(int i, yo0 yo0Var, int i2) {
        SettingsComposableLockedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void SettingsComposablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var;
        int i2;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1365505474);
        if (gp0Var2.m11817V(i & 1, i != 0)) {
            List m14801j = C3246b.m14801j(new Language("en", "English"), new Language("es", "Spanish"), new Language("fr", "French"));
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new c85(29);
                gp0Var2.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qj5(2);
                gp0Var2.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new lf5(16);
                gp0Var2.m11851o0(m11815Q3);
            }
            Function1 function1 = (Function1) m11815Q3;
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new lf5(18);
                gp0Var2.m11851o0(m11815Q4);
            }
            Function1 function12 = (Function1) m11815Q4;
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11815Q5 == tf6Var) {
                m11815Q5 = new lf5(22);
                gp0Var2.m11851o0(m11815Q5);
            }
            Function1 function13 = (Function1) m11815Q5;
            Object m11815Q6 = gp0Var2.m11815Q();
            if (m11815Q6 == tf6Var) {
                m11815Q6 = new qj5(21);
                gp0Var2.m11851o0(m11815Q6);
            }
            gp0Var = gp0Var2;
            i2 = 0;
            SettingsComposable(m14801j, true, null, true, false, null, false, false, null, true, false, null, "APP VERSION 0.0.0", true, false, null, function0, function02, null, null, function1, function12, function13, null, (Function0) m11815Q6, null, null, null, null, null, null, null, gp0Var, 805309488, 14159232, 25014, 0, 2123156980, 1);
        } else {
            gp0Var = gp0Var2;
            i2 = 0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            tj5 tj5Var = new tj5(i2);
            tj5Var.f38652e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = tj5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposablePreview$lambda$2$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposablePreview$lambda$3$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposablePreview$lambda$4$0(boolean z) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsComposablePreview$lambda$6(int i, yo0 yo0Var, int i2) {
        SettingsComposablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04ce A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0506 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x053e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0576 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x041c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SettingsScreen(SettingsViewModel settingsViewModel, String str, boolean z, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06, Function0<Unit> function07, Function0<Unit> function08, Function0<Unit> function09, yo0 yo0Var, int i, int i2, int i3) {
        int i4;
        Function0<Unit> function010;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function011;
        Function0<Unit> function012;
        Function0<Unit> function013;
        SettingsViewModel settingsViewModel2;
        Function0<Unit> function014;
        Function0<Unit> function015;
        Function0<Unit> function016;
        gp0 gp0Var;
        int i9;
        Object obj;
        gp0 gp0Var2;
        SettingsViewModel settingsViewModel3;
        Function0<Unit> function017;
        Function0<Unit> function018;
        Function0<Unit> function019;
        int i10;
        Function0<Unit> function020;
        Function0<Unit> function021;
        Object obj2;
        Function0<Unit> function022;
        gp0 gp0Var3;
        int i11;
        boolean z2;
        boolean z3;
        Object m11815Q;
        uy3 uy3Var;
        boolean z4;
        Object m11815Q2;
        uy3 uy3Var2;
        Object m11815Q3;
        boolean z5;
        Object m11815Q4;
        List list;
        Object obj3;
        uy3 uy3Var3;
        boolean z6;
        Object m11815Q5;
        Function1 function1;
        Function1 function12;
        boolean z7;
        Object m11815Q6;
        Function1 function13;
        Function1 function14;
        boolean z8;
        Object m11815Q7;
        Function1 function15;
        Function1 function16;
        boolean z9;
        Object m11815Q8;
        Function1 function17;
        Function1 function18;
        boolean z10;
        Object m11815Q9;
        int i12;
        boolean z11;
        Object m11815Q10;
        SettingsViewModel settingsViewModel4;
        SettingsViewModel settingsViewModel5;
        int i13;
        Object obj4;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        int i16;
        boolean z15;
        uy3 uy3Var4;
        LocalDataPolicy SettingsScreen$lambda$24;
        uy3 uy3Var5;
        Object obj5;
        uy3 uy3Var6;
        Object obj6;
        Function0 function023;
        boolean z16;
        boolean z17;
        uy3 uy3Var7;
        Object obj7;
        uy3 uy3Var8;
        Object obj8;
        Object obj9;
        gp0 gp0Var4;
        int i17;
        str.getClass();
        function0.getClass();
        function02.getClass();
        function03.getClass();
        function04.getClass();
        function05.getClass();
        gp0 gp0Var5 = (gp0) yo0Var;
        gp0Var5.m11835g0(215675187);
        if ((i & 6) == 0) {
            if ((i3 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var5.m11832f(settingsViewModel) : gp0Var5.m11836h(settingsViewModel)) {
                    i17 = 4;
                    i4 = i17 | i;
                }
            }
            i17 = 2;
            i4 = i17 | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= gp0Var5.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= gp0Var5.m11834g(z) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= gp0Var5.m11836h(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= gp0Var5.m11836h(function02) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= gp0Var5.m11836h(function03) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i4 |= gp0Var5.m11836h(function04) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= gp0Var5.m11836h(function05) ? 8388608 : 4194304;
        }
        int i18 = i3 & y13.f42929j;
        if (i18 != 0) {
            i4 |= 100663296;
            function010 = function06;
        } else {
            function010 = function06;
            if ((i & 100663296) == 0) {
                i4 |= gp0Var5.m11836h(function010) ? 67108864 : 33554432;
            }
        }
        int i19 = i3 & 512;
        if (i19 != 0) {
            i4 |= WordLimitSheetLaunch.FLAGS;
        } else if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
            i4 |= gp0Var5.m11836h(function07) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
        }
        int i20 = i3 & 1024;
        if (i20 != 0) {
            i6 = i2 | 6;
            i5 = i20;
        } else {
            i5 = i20;
            if ((i2 & 6) == 0) {
                i6 = i2 | (gp0Var5.m11836h(function08) ? 4 : 2);
            } else {
                i6 = i2;
            }
        }
        int i21 = i3 & 2048;
        if (i21 != 0) {
            i7 = i21;
            i8 = i6 | 48;
        } else {
            i7 = i21;
            if ((i2 & 48) == 0) {
                i6 |= gp0Var5.m11836h(function09) ? 32 : 16;
            }
            i8 = i6;
        }
        if (gp0Var5.m11817V(i4 & 1, ((306783379 & i4) == 306783378 && (i8 & 19) == 18) ? false : true)) {
            gp0Var5.m11823a0();
            int i22 = i & 1;
            Object obj10 = xo0.f42596a;
            if (i22 == 0 || gp0Var5.m11801C()) {
                if ((i3 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var5);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    obj = obj10;
                    i9 = i18;
                    gp0Var2 = gp0Var5;
                    settingsViewModel3 = (SettingsViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(SettingsViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var5), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var5);
                    i4 &= -15;
                } else {
                    i9 = i18;
                    obj = obj10;
                    gp0Var2 = gp0Var5;
                    settingsViewModel3 = settingsViewModel;
                }
                if (i9 != 0) {
                    Object m11815Q11 = gp0Var2.m11815Q();
                    Object obj11 = m11815Q11;
                    if (m11815Q11 == obj) {
                        Object c85Var = new c85(25);
                        gp0Var2.m11851o0(c85Var);
                        obj11 = c85Var;
                    }
                    function017 = (Function0) obj11;
                } else {
                    function017 = function010;
                }
                if (i19 != 0) {
                    Object m11815Q12 = gp0Var2.m11815Q();
                    Object obj12 = m11815Q12;
                    if (m11815Q12 == obj) {
                        Object c85Var2 = new c85(26);
                        gp0Var2.m11851o0(c85Var2);
                        obj12 = c85Var2;
                    }
                    function018 = (Function0) obj12;
                } else {
                    function018 = function07;
                }
                if (i5 != 0) {
                    Object m11815Q13 = gp0Var2.m11815Q();
                    Object obj13 = m11815Q13;
                    if (m11815Q13 == obj) {
                        Object c85Var3 = new c85(27);
                        gp0Var2.m11851o0(c85Var3);
                        obj13 = c85Var3;
                    }
                    function019 = (Function0) obj13;
                } else {
                    function019 = function08;
                }
                if (i7 != 0) {
                    Object m11815Q14 = gp0Var2.m11815Q();
                    if (m11815Q14 == obj) {
                        function021 = function017;
                        Object c85Var4 = new c85(28);
                        gp0Var2.m11851o0(c85Var4);
                        obj2 = c85Var4;
                    } else {
                        function021 = function017;
                        obj2 = m11815Q14;
                    }
                    i10 = i4;
                    function022 = (Function0) obj2;
                    function020 = function018;
                    function010 = function021;
                    gp0Var3 = gp0Var2;
                    gp0Var3.m11856r();
                    Function0<Unit> function024 = function020;
                    uy3 m1665b = AbstractC0498a.m1665b(settingsViewModel3.getSelectedLanguagesStateFlow(), gp0Var3, 0);
                    uy3 m1665b2 = AbstractC0498a.m1665b(settingsViewModel3.getImproveModelStateFlow(), gp0Var3, 0);
                    uy3 m1665b3 = AbstractC0498a.m1665b(settingsViewModel3.getContextAwarenessStateFlow(), gp0Var3, 0);
                    uy3 m1665b4 = AbstractC0498a.m1665b(settingsViewModel3.getShowBubbleWithoutKeyboardStateFlow(), gp0Var3, 0);
                    uy3 m1665b5 = AbstractC0498a.m1665b(settingsViewModel3.getNotetakerBannerVariant(), gp0Var3, 0);
                    uy3 m1665b6 = AbstractC0498a.m1665b(settingsViewModel3.getImproveModelLockReasonStateFlow(), gp0Var3, 0);
                    uy3 m1665b7 = AbstractC0498a.m1665b(settingsViewModel3.getCloudSyncStateFlow(), gp0Var3, 0);
                    uy3 m1665b8 = AbstractC0498a.m1665b(settingsViewModel3.getLinkedInEnabledStateFlow(), gp0Var3, 0);
                    uy3 m1665b9 = AbstractC0498a.m1665b(settingsViewModel3.getLinkedInConnectionStateFlow(), gp0Var3, 0);
                    uy3 m1665b10 = AbstractC0498a.m1665b(settingsViewModel3.getLinkedInExposureVariantFlow(), gp0Var3, 0);
                    uy3 m1665b11 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataRetentionEnabledStateFlow(), gp0Var3, 0);
                    uy3 m1665b12 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataPolicyStateFlow(), gp0Var3, 0);
                    uy3 m1665b13 = AbstractC0498a.m1665b(settingsViewModel3.getAvailableLocalDataPoliciesStateFlow(), gp0Var3, 0);
                    uy3 m1665b14 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataPolicyOrgLockedStateFlow(), gp0Var3, 0);
                    uy3 m1665b15 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataFloorResolvedStateFlow(), gp0Var3, 0);
                    uy3 m1665b16 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataRetentionVariantStateFlow(), gp0Var3, 0);
                    String SettingsScreen$lambda$7 = SettingsScreen$lambda$7(m1665b10);
                    i11 = (i10 & 14) ^ 6;
                    z2 = (i11 <= 4 && gp0Var3.m11836h(settingsViewModel3)) || (i10 & 6) == 4;
                    Object m11815Q15 = gp0Var3.m11815Q();
                    Object obj14 = m11815Q15;
                    if (!z2 || m11815Q15 == obj) {
                        Object settingsScreenKt$SettingsScreen$5$1 = new SettingsScreenKt$SettingsScreen$5$1(settingsViewModel3, null);
                        gp0Var3.m11851o0(settingsScreenKt$SettingsScreen$5$1);
                        obj14 = settingsScreenKt$SettingsScreen$5$1;
                    }
                    tj1.m19490d(gp0Var3, SettingsScreen$lambda$7, (Function2) obj14);
                    String SettingsScreen$lambda$13 = SettingsScreen$lambda$13(m1665b16);
                    z3 = (i11 <= 4 && gp0Var3.m11836h(settingsViewModel3)) || (i10 & 6) == 4;
                    Object m11815Q16 = gp0Var3.m11815Q();
                    Object obj15 = m11815Q16;
                    if (!z3 || m11815Q16 == obj) {
                        Object settingsScreenKt$SettingsScreen$6$1 = new SettingsScreenKt$SettingsScreen$6$1(settingsViewModel3, null);
                        gp0Var3.m11851o0(settingsScreenKt$SettingsScreen$6$1);
                        obj15 = settingsScreenKt$SettingsScreen$6$1;
                    }
                    tj1.m19490d(gp0Var3, SettingsScreen$lambda$13, (Function2) obj15);
                    m11815Q = gp0Var3.m11815Q();
                    Object obj16 = m11815Q;
                    if (m11815Q == obj) {
                        Object m985g = AbstractC0302h.m985g(Boolean.FALSE);
                        gp0Var3.m11851o0(m985g);
                        obj16 = m985g;
                    }
                    uy3Var = (uy3) obj16;
                    z4 = (i11 <= 4 && gp0Var3.m11832f(settingsViewModel3)) || (i10 & 6) == 4;
                    Object m11815Q17 = gp0Var3.m11815Q();
                    Object obj17 = m11815Q17;
                    if (!z4 || m11815Q17 == obj) {
                        vd3 vd3Var = new vd3(23);
                        vd3Var.f40299e = settingsViewModel3;
                        vd3Var.f40300i = uy3Var;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(vd3Var);
                        obj17 = vd3Var;
                    }
                    Function1 function19 = (Function1) obj17;
                    m11815Q2 = gp0Var3.m11815Q();
                    Object obj18 = m11815Q2;
                    if (m11815Q2 == obj) {
                        Object m985g2 = AbstractC0302h.m985g(Boolean.FALSE);
                        gp0Var3.m11851o0(m985g2);
                        obj18 = m985g2;
                    }
                    uy3Var2 = (uy3) obj18;
                    m11815Q3 = gp0Var3.m11815Q();
                    Object obj19 = m11815Q3;
                    if (m11815Q3 == obj) {
                        Object m985g3 = AbstractC0302h.m985g(null);
                        gp0Var3.m11851o0(m985g3);
                        obj19 = m985g3;
                    }
                    uy3 uy3Var9 = (uy3) obj19;
                    Unit unit = Unit.f27308a;
                    boolean z18 = (i11 <= 4 && gp0Var3.m11836h(settingsViewModel3)) || (i10 & 6) == 4;
                    Object m11815Q18 = gp0Var3.m11815Q();
                    z5 = z18;
                    int i23 = 10;
                    Object obj20 = m11815Q18;
                    if (!z5 || m11815Q18 == obj) {
                        f60 f60Var = new f60(i23);
                        f60Var.f17772e = settingsViewModel3;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(f60Var);
                        obj20 = f60Var;
                    }
                    bc3.m2418a(unit, null, (Function1) obj20, gp0Var3, 6);
                    List list2 = (List) m1665b.getValue();
                    boolean booleanValue = ((Boolean) m1665b2.getValue()).booleanValue();
                    LockReason lockReason = (LockReason) m1665b6.getValue();
                    boolean booleanValue2 = ((Boolean) m1665b7.getValue()).booleanValue();
                    boolean SettingsScreen$lambda$8 = SettingsScreen$lambda$8(m1665b11);
                    LocalDataPolicy SettingsScreen$lambda$9 = SettingsScreen$lambda$9(m1665b12);
                    boolean SettingsScreen$lambda$11 = SettingsScreen$lambda$11(m1665b14);
                    boolean SettingsScreen$lambda$12 = SettingsScreen$lambda$12(m1665b15);
                    m11815Q4 = gp0Var3.m11815Q();
                    if (m11815Q4 != obj) {
                        list = list2;
                        q74 q74Var = new q74(7);
                        q74Var.f35274e = uy3Var2;
                        VarHandle.storeStoreFence();
                        gp0Var3.m11851o0(q74Var);
                        obj3 = q74Var;
                    } else {
                        list = list2;
                        obj3 = m11815Q4;
                    }
                    Function0 function025 = (Function0) obj3;
                    boolean booleanValue3 = ((Boolean) m1665b3.getValue()).booleanValue();
                    boolean booleanValue4 = ((Boolean) m1665b4.getValue()).booleanValue();
                    NotetakerBannerVariant SettingsScreen$lambda$4 = SettingsScreen$lambda$4(m1665b5);
                    boolean SettingsScreen$lambda$5 = SettingsScreen$lambda$5(m1665b8);
                    LinkedInConnectionState SettingsScreen$lambda$6 = SettingsScreen$lambda$6(m1665b9);
                    if (i11 > 4 || !gp0Var3.m11836h(settingsViewModel3)) {
                        uy3Var3 = uy3Var2;
                        if ((i10 & 6) != 4) {
                            z6 = false;
                            m11815Q5 = gp0Var3.m11815Q();
                            if (!z6 || m11815Q5 == obj) {
                                m11815Q5 = new SettingsScreenKt$SettingsScreen$9$1(1, settingsViewModel3, SettingsViewModel.class, "toggleImproveModel", "toggleImproveModel(Z)V", 0);
                                gp0Var3.m11851o0(m11815Q5);
                            }
                            function1 = (Function1) ((vz2) m11815Q5);
                            if (i11 > 4 || !gp0Var3.m11836h(settingsViewModel3)) {
                                function12 = function1;
                                if ((i10 & 6) != 4) {
                                    z7 = false;
                                    m11815Q6 = gp0Var3.m11815Q();
                                    if (!z7 || m11815Q6 == obj) {
                                        m11815Q6 = new SettingsScreenKt$SettingsScreen$10$1(1, settingsViewModel3, SettingsViewModel.class, "toggleContextAwareness", "toggleContextAwareness(Z)V", 0);
                                        gp0Var3.m11851o0(m11815Q6);
                                    }
                                    function13 = (Function1) ((vz2) m11815Q6);
                                    if (i11 > 4 || !gp0Var3.m11836h(settingsViewModel3)) {
                                        function14 = function13;
                                        if ((i10 & 6) != 4) {
                                            z8 = false;
                                            m11815Q7 = gp0Var3.m11815Q();
                                            if (!z8 || m11815Q7 == obj) {
                                                m11815Q7 = new SettingsScreenKt$SettingsScreen$11$1(1, settingsViewModel3, SettingsViewModel.class, "toggleShowBubbleWithoutKeyboard", "toggleShowBubbleWithoutKeyboard(Z)V", 0);
                                                gp0Var3.m11851o0(m11815Q7);
                                            }
                                            function15 = (Function1) ((vz2) m11815Q7);
                                            if (i11 > 4 || !gp0Var3.m11836h(settingsViewModel3)) {
                                                function16 = function15;
                                                if ((i10 & 6) != 4) {
                                                    z9 = false;
                                                    m11815Q8 = gp0Var3.m11815Q();
                                                    if (!z9 || m11815Q8 == obj) {
                                                        m11815Q8 = new SettingsScreenKt$SettingsScreen$12$1(1, settingsViewModel3, SettingsViewModel.class, "onNotetakerBannerShown", "onNotetakerBannerShown(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", 0);
                                                        gp0Var3.m11851o0(m11815Q8);
                                                    }
                                                    function17 = (Function1) ((vz2) m11815Q8);
                                                    if (i11 > 4 || !gp0Var3.m11836h(settingsViewModel3)) {
                                                        function18 = function17;
                                                        if ((i10 & 6) != 4) {
                                                            z10 = false;
                                                            m11815Q9 = gp0Var3.m11815Q();
                                                            if (!z10 || m11815Q9 == obj) {
                                                                m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
                                                                gp0Var3.m11851o0(m11815Q9);
                                                            }
                                                            Function0 function026 = (Function0) ((vz2) m11815Q9);
                                                            if (i11 > 4 || !gp0Var3.m11836h(settingsViewModel3)) {
                                                                i12 = i11;
                                                                if ((i10 & 6) != 4) {
                                                                    z11 = false;
                                                                    m11815Q10 = gp0Var3.m11815Q();
                                                                    if (!z11 || m11815Q10 == obj) {
                                                                        settingsViewModel4 = settingsViewModel3;
                                                                        m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                                                                        gp0Var3.m11851o0(m11815Q10);
                                                                    } else {
                                                                        settingsViewModel4 = settingsViewModel3;
                                                                    }
                                                                    int i24 = i10 << 9;
                                                                    SettingsViewModel settingsViewModel6 = settingsViewModel4;
                                                                    Function0<Unit> function027 = function010;
                                                                    Object obj21 = obj;
                                                                    Function0<Unit> function028 = function022;
                                                                    Function0<Unit> function029 = function019;
                                                                    gp0 gp0Var6 = gp0Var3;
                                                                    int i25 = i12;
                                                                    SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function026, function027, (Function0) ((vz2) m11815Q10), function024, function029, function028, gp0Var6, 100663296, ((i10 << 3) & 8064) | (3670016 & i24) | (i24 & 29360128) | (i24 & 234881024) | (i24 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                                                                    function011 = function0;
                                                                    function012 = function02;
                                                                    function013 = function03;
                                                                    gp0 gp0Var7 = gp0Var6;
                                                                    if (SettingsScreen$lambda$17(uy3Var)) {
                                                                        settingsViewModel5 = settingsViewModel6;
                                                                        i13 = i25;
                                                                        obj4 = obj21;
                                                                        z12 = false;
                                                                        i14 = 6;
                                                                        z13 = true;
                                                                        i15 = 4;
                                                                        gp0Var7.m11831e0(-85691377);
                                                                        gp0Var7.m11854q(false);
                                                                    } else {
                                                                        gp0Var7.m11831e0(-85934510);
                                                                        Object m11815Q19 = gp0Var7.m11815Q();
                                                                        obj4 = obj21;
                                                                        if (m11815Q19 == obj4) {
                                                                            q74 q74Var2 = new q74(8);
                                                                            uy3Var8 = uy3Var;
                                                                            q74Var2.f35274e = uy3Var8;
                                                                            VarHandle.storeStoreFence();
                                                                            gp0Var7.m11851o0(q74Var2);
                                                                            obj8 = q74Var2;
                                                                        } else {
                                                                            uy3Var8 = uy3Var;
                                                                            obj8 = m11815Q19;
                                                                        }
                                                                        Function0 function030 = (Function0) obj8;
                                                                        i13 = i25;
                                                                        i15 = 4;
                                                                        settingsViewModel5 = settingsViewModel6;
                                                                        boolean z19 = (i13 > 4 && gp0Var7.m11836h(settingsViewModel5)) || (i10 & 6) == 4;
                                                                        Object m11815Q20 = gp0Var7.m11815Q();
                                                                        if (z19 || m11815Q20 == obj4) {
                                                                            z13 = true;
                                                                            qi5 qi5Var = new qi5(true ? 1 : 0);
                                                                            qi5Var.f35608e = settingsViewModel5;
                                                                            qi5Var.f35609i = uy3Var8;
                                                                            VarHandle.storeStoreFence();
                                                                            gp0Var7.m11851o0(qi5Var);
                                                                            obj9 = qi5Var;
                                                                        } else {
                                                                            z13 = true;
                                                                            obj9 = m11815Q20;
                                                                        }
                                                                        i14 = 6;
                                                                        CloudSyncOffConfirmationDialog(function030, (Function0) obj9, gp0Var7, 6);
                                                                        z12 = false;
                                                                        gp0Var7.m11854q(false);
                                                                    }
                                                                    if (SettingsScreen$lambda$21(uy3Var3)) {
                                                                        z14 = z12;
                                                                        i16 = i14;
                                                                        settingsViewModel2 = settingsViewModel5;
                                                                        z15 = z13;
                                                                        uy3Var4 = uy3Var9;
                                                                        gp0Var7.m11831e0(-84959281);
                                                                        gp0Var7.m11854q(z14);
                                                                    } else {
                                                                        gp0Var7.m11831e0(-85637747);
                                                                        boolean z20 = z12;
                                                                        LocalDataPolicy SettingsScreen$lambda$92 = SettingsScreen$lambda$9(m1665b12);
                                                                        List<LocalDataPolicy> SettingsScreen$lambda$10 = SettingsScreen$lambda$10(m1665b13);
                                                                        Object m11815Q21 = gp0Var7.m11815Q();
                                                                        if (m11815Q21 == obj4) {
                                                                            q74 q74Var3 = new q74(9);
                                                                            uy3Var6 = uy3Var3;
                                                                            q74Var3.f35274e = uy3Var6;
                                                                            VarHandle.storeStoreFence();
                                                                            gp0Var7.m11851o0(q74Var3);
                                                                            obj6 = q74Var3;
                                                                        } else {
                                                                            uy3Var6 = uy3Var3;
                                                                            obj6 = m11815Q21;
                                                                        }
                                                                        Function0 function031 = (Function0) obj6;
                                                                        boolean m11832f = gp0Var7.m11832f(m1665b12);
                                                                        if (i13 <= i15 || !gp0Var7.m11836h(settingsViewModel5)) {
                                                                            function023 = function031;
                                                                            if ((i10 & 6) != i15) {
                                                                                z16 = z20;
                                                                                z17 = m11832f | z16;
                                                                                Object m11815Q22 = gp0Var7.m11815Q();
                                                                                if (!z17 || m11815Q22 == obj4) {
                                                                                    C2243dh c2243dh = new C2243dh(10);
                                                                                    c2243dh.f16050e = settingsViewModel5;
                                                                                    c2243dh.f16051i = uy3Var6;
                                                                                    c2243dh.f16052v = m1665b12;
                                                                                    uy3Var7 = uy3Var9;
                                                                                    c2243dh.f16053w = uy3Var7;
                                                                                    VarHandle.storeStoreFence();
                                                                                    gp0Var7.m11851o0(c2243dh);
                                                                                    obj7 = c2243dh;
                                                                                } else {
                                                                                    uy3Var7 = uy3Var9;
                                                                                    obj7 = m11815Q22;
                                                                                }
                                                                                Function1 function110 = (Function1) obj7;
                                                                                uy3Var4 = uy3Var7;
                                                                                settingsViewModel2 = settingsViewModel5;
                                                                                z14 = z20;
                                                                                i16 = 6;
                                                                                z15 = true;
                                                                                LocalDataStorageSettingKt.LocalDataStorageOptionsDialog(SettingsScreen$lambda$92, SettingsScreen$lambda$10, function023, function110, gp0Var7, 384);
                                                                                gp0Var7.m11854q(z14);
                                                                            }
                                                                        } else {
                                                                            function023 = function031;
                                                                        }
                                                                        z16 = true;
                                                                        z17 = m11832f | z16;
                                                                        Object m11815Q222 = gp0Var7.m11815Q();
                                                                        if (z17) {
                                                                        }
                                                                        C2243dh c2243dh2 = new C2243dh(10);
                                                                        c2243dh2.f16050e = settingsViewModel5;
                                                                        c2243dh2.f16051i = uy3Var6;
                                                                        c2243dh2.f16052v = m1665b12;
                                                                        uy3Var7 = uy3Var9;
                                                                        c2243dh2.f16053w = uy3Var7;
                                                                        VarHandle.storeStoreFence();
                                                                        gp0Var7.m11851o0(c2243dh2);
                                                                        obj7 = c2243dh2;
                                                                        Function1 function1102 = (Function1) obj7;
                                                                        uy3Var4 = uy3Var7;
                                                                        settingsViewModel2 = settingsViewModel5;
                                                                        z14 = z20;
                                                                        i16 = 6;
                                                                        z15 = true;
                                                                        LocalDataStorageSettingKt.LocalDataStorageOptionsDialog(SettingsScreen$lambda$92, SettingsScreen$lambda$10, function023, function1102, gp0Var7, 384);
                                                                        gp0Var7.m11854q(z14);
                                                                    }
                                                                    SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                                                                    if (SettingsScreen$lambda$24 != null) {
                                                                        gp0Var7.m11831e0(-84919013);
                                                                        gp0Var7.m11854q(z14);
                                                                    } else {
                                                                        gp0Var7.m11831e0(-84919012);
                                                                        boolean m11828d = (((i13 <= 4 || !gp0Var7.m11836h(settingsViewModel2)) && (i10 & 6) != 4) ? z14 : z15) | gp0Var7.m11828d(SettingsScreen$lambda$24.ordinal());
                                                                        Object m11815Q23 = gp0Var7.m11815Q();
                                                                        if (m11828d || m11815Q23 == obj4) {
                                                                            z94 z94Var = new z94(i16);
                                                                            z94Var.f44217e = settingsViewModel2;
                                                                            z94Var.f44218i = SettingsScreen$lambda$24;
                                                                            uy3Var5 = uy3Var4;
                                                                            z94Var.f44219v = uy3Var5;
                                                                            VarHandle.storeStoreFence();
                                                                            gp0Var7.m11851o0(z94Var);
                                                                            obj5 = z94Var;
                                                                        } else {
                                                                            uy3Var5 = uy3Var4;
                                                                            obj5 = m11815Q23;
                                                                        }
                                                                        Function0 function032 = (Function0) obj5;
                                                                        Object m11815Q24 = gp0Var7.m11815Q();
                                                                        Object obj22 = m11815Q24;
                                                                        if (m11815Q24 == obj4) {
                                                                            q74 q74Var4 = new q74(i16);
                                                                            q74Var4.f35274e = uy3Var5;
                                                                            VarHandle.storeStoreFence();
                                                                            gp0Var7.m11851o0(q74Var4);
                                                                            obj22 = q74Var4;
                                                                        }
                                                                        LocalDataStorageSettingKt.LocalDataRetentionConfirmationDialog(SettingsScreen$lambda$24, function032, (Function0) obj22, gp0Var7, 384);
                                                                        gp0Var7.m11854q(z14);
                                                                    }
                                                                    function010 = function027;
                                                                    function014 = function024;
                                                                    function015 = function029;
                                                                    function016 = function028;
                                                                    gp0Var = gp0Var7;
                                                                }
                                                            } else {
                                                                i12 = i11;
                                                            }
                                                            z11 = true;
                                                            m11815Q10 = gp0Var3.m11815Q();
                                                            if (z11) {
                                                            }
                                                            settingsViewModel4 = settingsViewModel3;
                                                            m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                                                            gp0Var3.m11851o0(m11815Q10);
                                                            int i242 = i10 << 9;
                                                            SettingsViewModel settingsViewModel62 = settingsViewModel4;
                                                            Function0<Unit> function0272 = function010;
                                                            Object obj212 = obj;
                                                            Function0<Unit> function0282 = function022;
                                                            Function0<Unit> function0292 = function019;
                                                            gp0 gp0Var62 = gp0Var3;
                                                            int i252 = i12;
                                                            SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function026, function0272, (Function0) ((vz2) m11815Q10), function024, function0292, function0282, gp0Var62, 100663296, ((i10 << 3) & 8064) | (3670016 & i242) | (i242 & 29360128) | (i242 & 234881024) | (i242 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                                                            function011 = function0;
                                                            function012 = function02;
                                                            function013 = function03;
                                                            gp0 gp0Var72 = gp0Var62;
                                                            if (SettingsScreen$lambda$17(uy3Var)) {
                                                            }
                                                            if (SettingsScreen$lambda$21(uy3Var3)) {
                                                            }
                                                            SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                                                            if (SettingsScreen$lambda$24 != null) {
                                                            }
                                                            function010 = function0272;
                                                            function014 = function024;
                                                            function015 = function0292;
                                                            function016 = function0282;
                                                            gp0Var = gp0Var72;
                                                        }
                                                    } else {
                                                        function18 = function17;
                                                    }
                                                    z10 = true;
                                                    m11815Q9 = gp0Var3.m11815Q();
                                                    if (!z10) {
                                                    }
                                                    m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
                                                    gp0Var3.m11851o0(m11815Q9);
                                                    Function0 function0262 = (Function0) ((vz2) m11815Q9);
                                                    if (i11 > 4) {
                                                    }
                                                    i12 = i11;
                                                    if ((i10 & 6) != 4) {
                                                    }
                                                    z11 = true;
                                                    m11815Q10 = gp0Var3.m11815Q();
                                                    if (z11) {
                                                    }
                                                    settingsViewModel4 = settingsViewModel3;
                                                    m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                                                    gp0Var3.m11851o0(m11815Q10);
                                                    int i2422 = i10 << 9;
                                                    SettingsViewModel settingsViewModel622 = settingsViewModel4;
                                                    Function0<Unit> function02722 = function010;
                                                    Object obj2122 = obj;
                                                    Function0<Unit> function02822 = function022;
                                                    Function0<Unit> function02922 = function019;
                                                    gp0 gp0Var622 = gp0Var3;
                                                    int i2522 = i12;
                                                    SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function0262, function02722, (Function0) ((vz2) m11815Q10), function024, function02922, function02822, gp0Var622, 100663296, ((i10 << 3) & 8064) | (3670016 & i2422) | (i2422 & 29360128) | (i2422 & 234881024) | (i2422 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                                                    function011 = function0;
                                                    function012 = function02;
                                                    function013 = function03;
                                                    gp0 gp0Var722 = gp0Var622;
                                                    if (SettingsScreen$lambda$17(uy3Var)) {
                                                    }
                                                    if (SettingsScreen$lambda$21(uy3Var3)) {
                                                    }
                                                    SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                                                    if (SettingsScreen$lambda$24 != null) {
                                                    }
                                                    function010 = function02722;
                                                    function014 = function024;
                                                    function015 = function02922;
                                                    function016 = function02822;
                                                    gp0Var = gp0Var722;
                                                }
                                            } else {
                                                function16 = function15;
                                            }
                                            z9 = true;
                                            m11815Q8 = gp0Var3.m11815Q();
                                            if (!z9) {
                                            }
                                            m11815Q8 = new SettingsScreenKt$SettingsScreen$12$1(1, settingsViewModel3, SettingsViewModel.class, "onNotetakerBannerShown", "onNotetakerBannerShown(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", 0);
                                            gp0Var3.m11851o0(m11815Q8);
                                            function17 = (Function1) ((vz2) m11815Q8);
                                            if (i11 > 4) {
                                            }
                                            function18 = function17;
                                            if ((i10 & 6) != 4) {
                                            }
                                            z10 = true;
                                            m11815Q9 = gp0Var3.m11815Q();
                                            if (!z10) {
                                            }
                                            m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
                                            gp0Var3.m11851o0(m11815Q9);
                                            Function0 function02622 = (Function0) ((vz2) m11815Q9);
                                            if (i11 > 4) {
                                            }
                                            i12 = i11;
                                            if ((i10 & 6) != 4) {
                                            }
                                            z11 = true;
                                            m11815Q10 = gp0Var3.m11815Q();
                                            if (z11) {
                                            }
                                            settingsViewModel4 = settingsViewModel3;
                                            m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                                            gp0Var3.m11851o0(m11815Q10);
                                            int i24222 = i10 << 9;
                                            SettingsViewModel settingsViewModel6222 = settingsViewModel4;
                                            Function0<Unit> function027222 = function010;
                                            Object obj21222 = obj;
                                            Function0<Unit> function028222 = function022;
                                            Function0<Unit> function029222 = function019;
                                            gp0 gp0Var6222 = gp0Var3;
                                            int i25222 = i12;
                                            SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function02622, function027222, (Function0) ((vz2) m11815Q10), function024, function029222, function028222, gp0Var6222, 100663296, ((i10 << 3) & 8064) | (3670016 & i24222) | (i24222 & 29360128) | (i24222 & 234881024) | (i24222 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                                            function011 = function0;
                                            function012 = function02;
                                            function013 = function03;
                                            gp0 gp0Var7222 = gp0Var6222;
                                            if (SettingsScreen$lambda$17(uy3Var)) {
                                            }
                                            if (SettingsScreen$lambda$21(uy3Var3)) {
                                            }
                                            SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                                            if (SettingsScreen$lambda$24 != null) {
                                            }
                                            function010 = function027222;
                                            function014 = function024;
                                            function015 = function029222;
                                            function016 = function028222;
                                            gp0Var = gp0Var7222;
                                        }
                                    } else {
                                        function14 = function13;
                                    }
                                    z8 = true;
                                    m11815Q7 = gp0Var3.m11815Q();
                                    if (!z8) {
                                    }
                                    m11815Q7 = new SettingsScreenKt$SettingsScreen$11$1(1, settingsViewModel3, SettingsViewModel.class, "toggleShowBubbleWithoutKeyboard", "toggleShowBubbleWithoutKeyboard(Z)V", 0);
                                    gp0Var3.m11851o0(m11815Q7);
                                    function15 = (Function1) ((vz2) m11815Q7);
                                    if (i11 > 4) {
                                    }
                                    function16 = function15;
                                    if ((i10 & 6) != 4) {
                                    }
                                    z9 = true;
                                    m11815Q8 = gp0Var3.m11815Q();
                                    if (!z9) {
                                    }
                                    m11815Q8 = new SettingsScreenKt$SettingsScreen$12$1(1, settingsViewModel3, SettingsViewModel.class, "onNotetakerBannerShown", "onNotetakerBannerShown(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", 0);
                                    gp0Var3.m11851o0(m11815Q8);
                                    function17 = (Function1) ((vz2) m11815Q8);
                                    if (i11 > 4) {
                                    }
                                    function18 = function17;
                                    if ((i10 & 6) != 4) {
                                    }
                                    z10 = true;
                                    m11815Q9 = gp0Var3.m11815Q();
                                    if (!z10) {
                                    }
                                    m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
                                    gp0Var3.m11851o0(m11815Q9);
                                    Function0 function026222 = (Function0) ((vz2) m11815Q9);
                                    if (i11 > 4) {
                                    }
                                    i12 = i11;
                                    if ((i10 & 6) != 4) {
                                    }
                                    z11 = true;
                                    m11815Q10 = gp0Var3.m11815Q();
                                    if (z11) {
                                    }
                                    settingsViewModel4 = settingsViewModel3;
                                    m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                                    gp0Var3.m11851o0(m11815Q10);
                                    int i242222 = i10 << 9;
                                    SettingsViewModel settingsViewModel62222 = settingsViewModel4;
                                    Function0<Unit> function0272222 = function010;
                                    Object obj212222 = obj;
                                    Function0<Unit> function0282222 = function022;
                                    Function0<Unit> function0292222 = function019;
                                    gp0 gp0Var62222 = gp0Var3;
                                    int i252222 = i12;
                                    SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function026222, function0272222, (Function0) ((vz2) m11815Q10), function024, function0292222, function0282222, gp0Var62222, 100663296, ((i10 << 3) & 8064) | (3670016 & i242222) | (i242222 & 29360128) | (i242222 & 234881024) | (i242222 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                                    function011 = function0;
                                    function012 = function02;
                                    function013 = function03;
                                    gp0 gp0Var72222 = gp0Var62222;
                                    if (SettingsScreen$lambda$17(uy3Var)) {
                                    }
                                    if (SettingsScreen$lambda$21(uy3Var3)) {
                                    }
                                    SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                                    if (SettingsScreen$lambda$24 != null) {
                                    }
                                    function010 = function0272222;
                                    function014 = function024;
                                    function015 = function0292222;
                                    function016 = function0282222;
                                    gp0Var = gp0Var72222;
                                }
                            } else {
                                function12 = function1;
                            }
                            z7 = true;
                            m11815Q6 = gp0Var3.m11815Q();
                            if (!z7) {
                            }
                            m11815Q6 = new SettingsScreenKt$SettingsScreen$10$1(1, settingsViewModel3, SettingsViewModel.class, "toggleContextAwareness", "toggleContextAwareness(Z)V", 0);
                            gp0Var3.m11851o0(m11815Q6);
                            function13 = (Function1) ((vz2) m11815Q6);
                            if (i11 > 4) {
                            }
                            function14 = function13;
                            if ((i10 & 6) != 4) {
                            }
                            z8 = true;
                            m11815Q7 = gp0Var3.m11815Q();
                            if (!z8) {
                            }
                            m11815Q7 = new SettingsScreenKt$SettingsScreen$11$1(1, settingsViewModel3, SettingsViewModel.class, "toggleShowBubbleWithoutKeyboard", "toggleShowBubbleWithoutKeyboard(Z)V", 0);
                            gp0Var3.m11851o0(m11815Q7);
                            function15 = (Function1) ((vz2) m11815Q7);
                            if (i11 > 4) {
                            }
                            function16 = function15;
                            if ((i10 & 6) != 4) {
                            }
                            z9 = true;
                            m11815Q8 = gp0Var3.m11815Q();
                            if (!z9) {
                            }
                            m11815Q8 = new SettingsScreenKt$SettingsScreen$12$1(1, settingsViewModel3, SettingsViewModel.class, "onNotetakerBannerShown", "onNotetakerBannerShown(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", 0);
                            gp0Var3.m11851o0(m11815Q8);
                            function17 = (Function1) ((vz2) m11815Q8);
                            if (i11 > 4) {
                            }
                            function18 = function17;
                            if ((i10 & 6) != 4) {
                            }
                            z10 = true;
                            m11815Q9 = gp0Var3.m11815Q();
                            if (!z10) {
                            }
                            m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
                            gp0Var3.m11851o0(m11815Q9);
                            Function0 function0262222 = (Function0) ((vz2) m11815Q9);
                            if (i11 > 4) {
                            }
                            i12 = i11;
                            if ((i10 & 6) != 4) {
                            }
                            z11 = true;
                            m11815Q10 = gp0Var3.m11815Q();
                            if (z11) {
                            }
                            settingsViewModel4 = settingsViewModel3;
                            m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                            gp0Var3.m11851o0(m11815Q10);
                            int i2422222 = i10 << 9;
                            SettingsViewModel settingsViewModel622222 = settingsViewModel4;
                            Function0<Unit> function02722222 = function010;
                            Object obj2122222 = obj;
                            Function0<Unit> function02822222 = function022;
                            Function0<Unit> function02922222 = function019;
                            gp0 gp0Var622222 = gp0Var3;
                            int i2522222 = i12;
                            SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function0262222, function02722222, (Function0) ((vz2) m11815Q10), function024, function02922222, function02822222, gp0Var622222, 100663296, ((i10 << 3) & 8064) | (3670016 & i2422222) | (i2422222 & 29360128) | (i2422222 & 234881024) | (i2422222 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                            function011 = function0;
                            function012 = function02;
                            function013 = function03;
                            gp0 gp0Var722222 = gp0Var622222;
                            if (SettingsScreen$lambda$17(uy3Var)) {
                            }
                            if (SettingsScreen$lambda$21(uy3Var3)) {
                            }
                            SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                            if (SettingsScreen$lambda$24 != null) {
                            }
                            function010 = function02722222;
                            function014 = function024;
                            function015 = function02922222;
                            function016 = function02822222;
                            gp0Var = gp0Var722222;
                        }
                    } else {
                        uy3Var3 = uy3Var2;
                    }
                    z6 = true;
                    m11815Q5 = gp0Var3.m11815Q();
                    if (!z6) {
                    }
                    m11815Q5 = new SettingsScreenKt$SettingsScreen$9$1(1, settingsViewModel3, SettingsViewModel.class, "toggleImproveModel", "toggleImproveModel(Z)V", 0);
                    gp0Var3.m11851o0(m11815Q5);
                    function1 = (Function1) ((vz2) m11815Q5);
                    if (i11 > 4) {
                    }
                    function12 = function1;
                    if ((i10 & 6) != 4) {
                    }
                    z7 = true;
                    m11815Q6 = gp0Var3.m11815Q();
                    if (!z7) {
                    }
                    m11815Q6 = new SettingsScreenKt$SettingsScreen$10$1(1, settingsViewModel3, SettingsViewModel.class, "toggleContextAwareness", "toggleContextAwareness(Z)V", 0);
                    gp0Var3.m11851o0(m11815Q6);
                    function13 = (Function1) ((vz2) m11815Q6);
                    if (i11 > 4) {
                    }
                    function14 = function13;
                    if ((i10 & 6) != 4) {
                    }
                    z8 = true;
                    m11815Q7 = gp0Var3.m11815Q();
                    if (!z8) {
                    }
                    m11815Q7 = new SettingsScreenKt$SettingsScreen$11$1(1, settingsViewModel3, SettingsViewModel.class, "toggleShowBubbleWithoutKeyboard", "toggleShowBubbleWithoutKeyboard(Z)V", 0);
                    gp0Var3.m11851o0(m11815Q7);
                    function15 = (Function1) ((vz2) m11815Q7);
                    if (i11 > 4) {
                    }
                    function16 = function15;
                    if ((i10 & 6) != 4) {
                    }
                    z9 = true;
                    m11815Q8 = gp0Var3.m11815Q();
                    if (!z9) {
                    }
                    m11815Q8 = new SettingsScreenKt$SettingsScreen$12$1(1, settingsViewModel3, SettingsViewModel.class, "onNotetakerBannerShown", "onNotetakerBannerShown(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", 0);
                    gp0Var3.m11851o0(m11815Q8);
                    function17 = (Function1) ((vz2) m11815Q8);
                    if (i11 > 4) {
                    }
                    function18 = function17;
                    if ((i10 & 6) != 4) {
                    }
                    z10 = true;
                    m11815Q9 = gp0Var3.m11815Q();
                    if (!z10) {
                    }
                    m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
                    gp0Var3.m11851o0(m11815Q9);
                    Function0 function02622222 = (Function0) ((vz2) m11815Q9);
                    if (i11 > 4) {
                    }
                    i12 = i11;
                    if ((i10 & 6) != 4) {
                    }
                    z11 = true;
                    m11815Q10 = gp0Var3.m11815Q();
                    if (z11) {
                    }
                    settingsViewModel4 = settingsViewModel3;
                    m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
                    gp0Var3.m11851o0(m11815Q10);
                    int i24222222 = i10 << 9;
                    SettingsViewModel settingsViewModel6222222 = settingsViewModel4;
                    Function0<Unit> function027222222 = function010;
                    Object obj21222222 = obj;
                    Function0<Unit> function028222222 = function022;
                    Function0<Unit> function029222222 = function019;
                    gp0 gp0Var6222222 = gp0Var3;
                    int i25222222 = i12;
                    SettingsComposable(list, booleanValue, lockReason, booleanValue2, SettingsScreen$lambda$8, SettingsScreen$lambda$9, SettingsScreen$lambda$11, SettingsScreen$lambda$12, function025, booleanValue3, booleanValue4, SettingsScreen$lambda$4, str, z, SettingsScreen$lambda$5, SettingsScreen$lambda$6, function0, function02, function03, function04, function12, function19, function14, function16, function05, function18, function02622222, function027222222, (Function0) ((vz2) m11815Q10), function024, function029222222, function028222222, gp0Var6222222, 100663296, ((i10 << 3) & 8064) | (3670016 & i24222222) | (i24222222 & 29360128) | (i24222222 & 234881024) | (i24222222 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
                    function011 = function0;
                    function012 = function02;
                    function013 = function03;
                    gp0 gp0Var7222222 = gp0Var6222222;
                    if (SettingsScreen$lambda$17(uy3Var)) {
                    }
                    if (SettingsScreen$lambda$21(uy3Var3)) {
                    }
                    SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
                    if (SettingsScreen$lambda$24 != null) {
                    }
                    function010 = function027222222;
                    function014 = function024;
                    function015 = function029222222;
                    function016 = function028222222;
                    gp0Var = gp0Var7222222;
                } else {
                    Function0<Unit> function033 = function017;
                    i10 = i4;
                    function020 = function018;
                    function010 = function033;
                    gp0Var4 = gp0Var2;
                }
            } else {
                gp0Var5.m11820Y();
                if ((i3 & 1) != 0) {
                    i4 &= -15;
                }
                function020 = function07;
                function019 = function08;
                gp0Var4 = gp0Var5;
                i10 = i4;
                obj = obj10;
                settingsViewModel3 = settingsViewModel;
            }
            function022 = function09;
            gp0Var3 = gp0Var4;
            gp0Var3.m11856r();
            Function0<Unit> function0242 = function020;
            uy3 m1665b17 = AbstractC0498a.m1665b(settingsViewModel3.getSelectedLanguagesStateFlow(), gp0Var3, 0);
            uy3 m1665b22 = AbstractC0498a.m1665b(settingsViewModel3.getImproveModelStateFlow(), gp0Var3, 0);
            uy3 m1665b32 = AbstractC0498a.m1665b(settingsViewModel3.getContextAwarenessStateFlow(), gp0Var3, 0);
            uy3 m1665b42 = AbstractC0498a.m1665b(settingsViewModel3.getShowBubbleWithoutKeyboardStateFlow(), gp0Var3, 0);
            uy3 m1665b52 = AbstractC0498a.m1665b(settingsViewModel3.getNotetakerBannerVariant(), gp0Var3, 0);
            uy3 m1665b62 = AbstractC0498a.m1665b(settingsViewModel3.getImproveModelLockReasonStateFlow(), gp0Var3, 0);
            uy3 m1665b72 = AbstractC0498a.m1665b(settingsViewModel3.getCloudSyncStateFlow(), gp0Var3, 0);
            uy3 m1665b82 = AbstractC0498a.m1665b(settingsViewModel3.getLinkedInEnabledStateFlow(), gp0Var3, 0);
            uy3 m1665b92 = AbstractC0498a.m1665b(settingsViewModel3.getLinkedInConnectionStateFlow(), gp0Var3, 0);
            uy3 m1665b102 = AbstractC0498a.m1665b(settingsViewModel3.getLinkedInExposureVariantFlow(), gp0Var3, 0);
            uy3 m1665b112 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataRetentionEnabledStateFlow(), gp0Var3, 0);
            uy3 m1665b122 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataPolicyStateFlow(), gp0Var3, 0);
            uy3 m1665b132 = AbstractC0498a.m1665b(settingsViewModel3.getAvailableLocalDataPoliciesStateFlow(), gp0Var3, 0);
            uy3 m1665b142 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataPolicyOrgLockedStateFlow(), gp0Var3, 0);
            uy3 m1665b152 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataFloorResolvedStateFlow(), gp0Var3, 0);
            uy3 m1665b162 = AbstractC0498a.m1665b(settingsViewModel3.getLocalDataRetentionVariantStateFlow(), gp0Var3, 0);
            String SettingsScreen$lambda$72 = SettingsScreen$lambda$7(m1665b102);
            i11 = (i10 & 14) ^ 6;
            if (i11 <= 4) {
            }
            Object m11815Q152 = gp0Var3.m11815Q();
            Object obj142 = m11815Q152;
            if (!z2) {
            }
            Object settingsScreenKt$SettingsScreen$5$12 = new SettingsScreenKt$SettingsScreen$5$1(settingsViewModel3, null);
            gp0Var3.m11851o0(settingsScreenKt$SettingsScreen$5$12);
            obj142 = settingsScreenKt$SettingsScreen$5$12;
            tj1.m19490d(gp0Var3, SettingsScreen$lambda$72, (Function2) obj142);
            String SettingsScreen$lambda$132 = SettingsScreen$lambda$13(m1665b162);
            if (i11 <= 4) {
            }
            Object m11815Q162 = gp0Var3.m11815Q();
            Object obj152 = m11815Q162;
            if (!z3) {
            }
            Object settingsScreenKt$SettingsScreen$6$12 = new SettingsScreenKt$SettingsScreen$6$1(settingsViewModel3, null);
            gp0Var3.m11851o0(settingsScreenKt$SettingsScreen$6$12);
            obj152 = settingsScreenKt$SettingsScreen$6$12;
            tj1.m19490d(gp0Var3, SettingsScreen$lambda$132, (Function2) obj152);
            m11815Q = gp0Var3.m11815Q();
            Object obj162 = m11815Q;
            if (m11815Q == obj) {
            }
            uy3Var = (uy3) obj162;
            if (i11 <= 4) {
            }
            Object m11815Q172 = gp0Var3.m11815Q();
            Object obj172 = m11815Q172;
            if (!z4) {
            }
            vd3 vd3Var2 = new vd3(23);
            vd3Var2.f40299e = settingsViewModel3;
            vd3Var2.f40300i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var3.m11851o0(vd3Var2);
            obj172 = vd3Var2;
            Function1 function192 = (Function1) obj172;
            m11815Q2 = gp0Var3.m11815Q();
            Object obj182 = m11815Q2;
            if (m11815Q2 == obj) {
            }
            uy3Var2 = (uy3) obj182;
            m11815Q3 = gp0Var3.m11815Q();
            Object obj192 = m11815Q3;
            if (m11815Q3 == obj) {
            }
            uy3 uy3Var92 = (uy3) obj192;
            Unit unit2 = Unit.f27308a;
            if (i11 <= 4) {
            }
            Object m11815Q182 = gp0Var3.m11815Q();
            z5 = z18;
            int i232 = 10;
            Object obj202 = m11815Q182;
            if (!z5) {
            }
            f60 f60Var2 = new f60(i232);
            f60Var2.f17772e = settingsViewModel3;
            VarHandle.storeStoreFence();
            gp0Var3.m11851o0(f60Var2);
            obj202 = f60Var2;
            bc3.m2418a(unit2, null, (Function1) obj202, gp0Var3, 6);
            List list22 = (List) m1665b17.getValue();
            boolean booleanValue5 = ((Boolean) m1665b22.getValue()).booleanValue();
            LockReason lockReason2 = (LockReason) m1665b62.getValue();
            boolean booleanValue22 = ((Boolean) m1665b72.getValue()).booleanValue();
            boolean SettingsScreen$lambda$82 = SettingsScreen$lambda$8(m1665b112);
            LocalDataPolicy SettingsScreen$lambda$93 = SettingsScreen$lambda$9(m1665b122);
            boolean SettingsScreen$lambda$112 = SettingsScreen$lambda$11(m1665b142);
            boolean SettingsScreen$lambda$122 = SettingsScreen$lambda$12(m1665b152);
            m11815Q4 = gp0Var3.m11815Q();
            if (m11815Q4 != obj) {
            }
            Function0 function0252 = (Function0) obj3;
            boolean booleanValue32 = ((Boolean) m1665b32.getValue()).booleanValue();
            boolean booleanValue42 = ((Boolean) m1665b42.getValue()).booleanValue();
            NotetakerBannerVariant SettingsScreen$lambda$42 = SettingsScreen$lambda$4(m1665b52);
            boolean SettingsScreen$lambda$52 = SettingsScreen$lambda$5(m1665b82);
            LinkedInConnectionState SettingsScreen$lambda$62 = SettingsScreen$lambda$6(m1665b92);
            if (i11 > 4) {
            }
            uy3Var3 = uy3Var2;
            if ((i10 & 6) != 4) {
            }
            z6 = true;
            m11815Q5 = gp0Var3.m11815Q();
            if (!z6) {
            }
            m11815Q5 = new SettingsScreenKt$SettingsScreen$9$1(1, settingsViewModel3, SettingsViewModel.class, "toggleImproveModel", "toggleImproveModel(Z)V", 0);
            gp0Var3.m11851o0(m11815Q5);
            function1 = (Function1) ((vz2) m11815Q5);
            if (i11 > 4) {
            }
            function12 = function1;
            if ((i10 & 6) != 4) {
            }
            z7 = true;
            m11815Q6 = gp0Var3.m11815Q();
            if (!z7) {
            }
            m11815Q6 = new SettingsScreenKt$SettingsScreen$10$1(1, settingsViewModel3, SettingsViewModel.class, "toggleContextAwareness", "toggleContextAwareness(Z)V", 0);
            gp0Var3.m11851o0(m11815Q6);
            function13 = (Function1) ((vz2) m11815Q6);
            if (i11 > 4) {
            }
            function14 = function13;
            if ((i10 & 6) != 4) {
            }
            z8 = true;
            m11815Q7 = gp0Var3.m11815Q();
            if (!z8) {
            }
            m11815Q7 = new SettingsScreenKt$SettingsScreen$11$1(1, settingsViewModel3, SettingsViewModel.class, "toggleShowBubbleWithoutKeyboard", "toggleShowBubbleWithoutKeyboard(Z)V", 0);
            gp0Var3.m11851o0(m11815Q7);
            function15 = (Function1) ((vz2) m11815Q7);
            if (i11 > 4) {
            }
            function16 = function15;
            if ((i10 & 6) != 4) {
            }
            z9 = true;
            m11815Q8 = gp0Var3.m11815Q();
            if (!z9) {
            }
            m11815Q8 = new SettingsScreenKt$SettingsScreen$12$1(1, settingsViewModel3, SettingsViewModel.class, "onNotetakerBannerShown", "onNotetakerBannerShown(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", 0);
            gp0Var3.m11851o0(m11815Q8);
            function17 = (Function1) ((vz2) m11815Q8);
            if (i11 > 4) {
            }
            function18 = function17;
            if ((i10 & 6) != 4) {
            }
            z10 = true;
            m11815Q9 = gp0Var3.m11815Q();
            if (!z10) {
            }
            m11815Q9 = new SettingsScreenKt$SettingsScreen$13$1(0, settingsViewModel3, SettingsViewModel.class, "dismissNotetakerBanner", "dismissNotetakerBanner()V", 0);
            gp0Var3.m11851o0(m11815Q9);
            Function0 function026222222 = (Function0) ((vz2) m11815Q9);
            if (i11 > 4) {
            }
            i12 = i11;
            if ((i10 & 6) != 4) {
            }
            z11 = true;
            m11815Q10 = gp0Var3.m11815Q();
            if (z11) {
            }
            settingsViewModel4 = settingsViewModel3;
            m11815Q10 = new SettingsScreenKt$SettingsScreen$14$1(0, settingsViewModel4, SettingsViewModel.class, "disconnectLinkedIn", "disconnectLinkedIn()V", 0);
            gp0Var3.m11851o0(m11815Q10);
            int i242222222 = i10 << 9;
            SettingsViewModel settingsViewModel62222222 = settingsViewModel4;
            Function0<Unit> function0272222222 = function010;
            Object obj212222222 = obj;
            Function0<Unit> function0282222222 = function022;
            Function0<Unit> function0292222222 = function019;
            gp0 gp0Var62222222 = gp0Var3;
            int i252222222 = i12;
            SettingsComposable(list, booleanValue5, lockReason2, booleanValue22, SettingsScreen$lambda$82, SettingsScreen$lambda$93, SettingsScreen$lambda$112, SettingsScreen$lambda$122, function0252, booleanValue32, booleanValue42, SettingsScreen$lambda$42, str, z, SettingsScreen$lambda$52, SettingsScreen$lambda$62, function0, function02, function03, function04, function12, function192, function14, function16, function05, function18, function026222222, function0272222222, (Function0) ((vz2) m11815Q10), function0242, function0292222222, function0282222222, gp0Var62222222, 100663296, ((i10 << 3) & 8064) | (3670016 & i242222222) | (i242222222 & 29360128) | (i242222222 & 234881024) | (i242222222 & 1879048192), ((i10 >> 9) & 57344) | ((i10 >> 3) & 29360128) | (i10 & 1879048192), i8 & 126, 0, 0);
            function011 = function0;
            function012 = function02;
            function013 = function03;
            gp0 gp0Var72222222 = gp0Var62222222;
            if (SettingsScreen$lambda$17(uy3Var)) {
            }
            if (SettingsScreen$lambda$21(uy3Var3)) {
            }
            SettingsScreen$lambda$24 = SettingsScreen$lambda$24(uy3Var4);
            if (SettingsScreen$lambda$24 != null) {
            }
            function010 = function0272222222;
            function014 = function0242;
            function015 = function0292222222;
            function016 = function0282222222;
            gp0Var = gp0Var72222222;
        } else {
            function011 = function0;
            function012 = function02;
            gp0 gp0Var8 = gp0Var5;
            function013 = function03;
            gp0Var8.m11820Y();
            settingsViewModel2 = settingsViewModel;
            function014 = function07;
            function015 = function08;
            function016 = function09;
            gp0Var = gp0Var8;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            oe2 oe2Var = new oe2();
            oe2Var.f33329e = settingsViewModel2;
            oe2Var.f33330i = str;
            oe2Var.f33320M = z;
            oe2Var.f33332w = function011;
            oe2Var.f33317A = function012;
            oe2Var.f33318B = function013;
            oe2Var.f33319L = function04;
            oe2Var.f33321N = function05;
            oe2Var.f33323P = function010;
            oe2Var.f33324Q = function014;
            oe2Var.f33331v = function015;
            oe2Var.f33322O = function016;
            oe2Var.f33325R = i;
            oe2Var.f33326S = i2;
            oe2Var.f33327T = i3;
            VarHandle.storeStoreFence();
            m11860u.f38135d = oe2Var;
        }
    }

    private static final List<LocalDataPolicy> SettingsScreen$lambda$10(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    private static final boolean SettingsScreen$lambda$11(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final boolean SettingsScreen$lambda$12(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final String SettingsScreen$lambda$13(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final boolean SettingsScreen$lambda$17(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void SettingsScreen$lambda$18(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$19$0(SettingsViewModel settingsViewModel, uy3 uy3Var, boolean z) {
        if (z) {
            settingsViewModel.toggleCloudSync(true);
        } else {
            SettingsScreen$lambda$18(uy3Var, true);
        }
        return Unit.f27308a;
    }

    private static final boolean SettingsScreen$lambda$21(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void SettingsScreen$lambda$22(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final LocalDataPolicy SettingsScreen$lambda$24(uy3 uy3Var) {
        return (LocalDataPolicy) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc3 SettingsScreen$lambda$26$0(SettingsViewModel settingsViewModel, final gc3 gc3Var) {
        gc3Var.getClass();
        settingsViewModel.loadScopedSettings();
        settingsViewModel.syncDataPrivacyPreferences();
        settingsViewModel.refreshLinkedInStatus();
        return new fc3() { // from class: com.wispr.ui.settings.SettingsScreenKt$SettingsScreen$lambda$26$0$$inlined$onPauseOrDispose$1
            @Override // p000.fc3
            public void runPauseOrOnDisposeEffect() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$27$0(uy3 uy3Var) {
        SettingsScreen$lambda$22(uy3Var, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$34$0(uy3 uy3Var) {
        SettingsScreen$lambda$18(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$35$0(SettingsViewModel settingsViewModel, uy3 uy3Var) {
        SettingsScreen$lambda$18(uy3Var, false);
        settingsViewModel.toggleCloudSync(false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$36$0(uy3 uy3Var) {
        SettingsScreen$lambda$22(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$37$0(SettingsViewModel settingsViewModel, uy3 uy3Var, zt5 zt5Var, uy3 uy3Var2, LocalDataPolicy localDataPolicy) {
        localDataPolicy.getClass();
        SettingsScreen$lambda$22(uy3Var, false);
        if (localDataPolicy != SettingsScreen$lambda$9(zt5Var)) {
            if (LocalDataPolicyResolution.INSTANCE.isMoreRestrictive(localDataPolicy, SettingsScreen$lambda$9(zt5Var))) {
                uy3Var2.setValue(localDataPolicy);
            } else {
                settingsViewModel.setLocalDataPolicy(localDataPolicy);
            }
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$38$0$0(SettingsViewModel settingsViewModel, LocalDataPolicy localDataPolicy, uy3 uy3Var) {
        settingsViewModel.setLocalDataPolicy(localDataPolicy);
        uy3Var.setValue(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$38$1$0(uy3 uy3Var) {
        uy3Var.setValue(null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$39(SettingsViewModel settingsViewModel, String str, boolean z, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, Function0 function09, int i, int i2, int i3, yo0 yo0Var, int i4) {
        SettingsScreen(settingsViewModel, str, z, function0, function02, function03, function04, function05, function06, function07, function08, function09, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    private static final NotetakerBannerVariant SettingsScreen$lambda$4(zt5 zt5Var) {
        return (NotetakerBannerVariant) zt5Var.getValue();
    }

    private static final boolean SettingsScreen$lambda$5(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final LinkedInConnectionState SettingsScreen$lambda$6(zt5 zt5Var) {
        return (LinkedInConnectionState) zt5Var.getValue();
    }

    private static final String SettingsScreen$lambda$7(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final boolean SettingsScreen$lambda$8(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    private static final LocalDataPolicy SettingsScreen$lambda$9(zt5 zt5Var) {
        return (LocalDataPolicy) zt5Var.getValue();
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel$improveModelLockReasonStateFlow$1.java =====
package com.wispr.p010ui.settings;

import com.wispr.design.components.LockReason;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/design/components/LockReason;", "orgLocked", "", "hipaaSigned"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$improveModelLockReasonStateFlow$1", m19201f = "SettingsViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsViewModel$improveModelLockReasonStateFlow$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ boolean f14849d;

    /* renamed from: e */
    public /* synthetic */ boolean f14850e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean booleanValue2 = ((Boolean) obj2).booleanValue();
        SettingsViewModel$improveModelLockReasonStateFlow$1 settingsViewModel$improveModelLockReasonStateFlow$1 = new SettingsViewModel$improveModelLockReasonStateFlow$1(3, (nv0) obj3);
        settingsViewModel$improveModelLockReasonStateFlow$1.f14849d = booleanValue;
        settingsViewModel$improveModelLockReasonStateFlow$1.f14850e = booleanValue2;
        return settingsViewModel$improveModelLockReasonStateFlow$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f14849d;
        boolean z2 = this.f14850e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (z2) {
            return LockReason.Compliance;
        }
        if (z) {
            return LockReason.Organization;
        }
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel$notetakerBannerVariant$1.java =====
package com.wispr.p010ui.settings;

import com.wispr.flowapp.sentry.MicPermissionSheetTelemetry;
import com.wispr.shared.devices.NotetakerBannerResolverKt;
import com.wispr.shared.devices.RegisteredDevicesKt;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.v52;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/shared/devices/NotetakerBannerVariant;", "flagEnabled", "", "devices", "", "", MicPermissionSheetTelemetry.Stage.DISMISSED}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$notetakerBannerVariant$1", m19201f = "SettingsViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsViewModel$notetakerBannerVariant$1 extends SuspendLambda implements v52 {

    /* renamed from: d */
    public /* synthetic */ boolean f14851d;

    /* renamed from: e */
    public /* synthetic */ List f14852e;

    /* renamed from: i */
    public /* synthetic */ boolean f14853i;

    @Override // p000.v52
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean booleanValue2 = ((Boolean) obj3).booleanValue();
        SettingsViewModel$notetakerBannerVariant$1 settingsViewModel$notetakerBannerVariant$1 = new SettingsViewModel$notetakerBannerVariant$1(4, (nv0) obj4);
        settingsViewModel$notetakerBannerVariant$1.f14851d = booleanValue;
        settingsViewModel$notetakerBannerVariant$1.f14852e = (List) obj2;
        settingsViewModel$notetakerBannerVariant$1.f14853i = booleanValue2;
        return settingsViewModel$notetakerBannerVariant$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f14851d;
        List list = this.f14852e;
        boolean z2 = this.f14853i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        boolean z3 = false;
        boolean z4 = list != null;
        if (list != null && RegisteredDevicesKt.hasFlowOnMac(list)) {
            z3 = true;
        }
        return NotetakerBannerResolverKt.resolveNotetakerBanner(z, z4, z3, z2);
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel$refreshHipaaSignedState$1.java =====
package com.wispr.p010ui.settings;

import com.wispr.data.privacy.HipaaBaaRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$refreshHipaaSignedState$1", m19201f = "SettingsViewModel.kt", m19202l = {338}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsViewModel$refreshHipaaSignedState$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public MutableStateFlow f14854d;

    /* renamed from: e */
    public int f14855e;

    /* renamed from: i */
    public final /* synthetic */ SettingsViewModel f14856i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$refreshHipaaSignedState$1(SettingsViewModel settingsViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14856i = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SettingsViewModel$refreshHipaaSignedState$1(this.f14856i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsViewModel$refreshHipaaSignedState$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        HipaaBaaRepository hipaaBaaRepository;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14855e;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SettingsViewModel settingsViewModel = this.f14856i;
            mutableStateFlow = settingsViewModel._hipaaSignedStateFlow;
            hipaaBaaRepository = settingsViewModel.hipaaBaaRepository;
            this.f14854d = mutableStateFlow;
            this.f14855e = 1;
            obj = hipaaBaaRepository.resolvePersonalHipaaBaaSigned(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            mutableStateFlow2 = mutableStateFlow;
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutableStateFlow2 = this.f14854d;
            AbstractC3244b.m14748b(obj);
        }
        Boolean bool = (Boolean) obj;
        mutableStateFlow2.setValue(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel$special$$inlined$map$1.java =====
package com.wispr.p010ui.settings;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lnv0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SettingsViewModel$special$$inlined$map$1 implements Flow<Boolean> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    @sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$special$$inlined$map$1", m19201f = "SettingsViewModel.kt", m19202l = {109}, m19203m = "collect", m19204v = 2)
    /* renamed from: com.wispr.ui.settings.SettingsViewModel$special$$inlined$map$1$1 */
    public static final class C21761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C21761(nv0 nv0Var) {
            super(nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsViewModel$special$$inlined$map$1.this.collect(null, this);
        }
    }

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
    /* renamed from: com.wispr.ui.settings.SettingsViewModel$special$$inlined$map$1$2 */
    public static final class C21772<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
        @sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$special$$inlined$map$1$2", m19201f = "SettingsViewModel.kt", m19202l = {50}, m19203m = "emit", m19204v = 2)
        /* renamed from: com.wispr.ui.settings.SettingsViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(nv0 nv0Var) {
                super(nv0Var);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C21772.this.emit(null, this);
            }
        }

        public C21772(FlowCollector flowCollector) {
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, nv0 nv0Var) {
            AnonymousClass1 anonymousClass1;
            int i;
            if (nv0Var instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) nv0Var;
                int i2 = anonymousClass1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = anonymousClass1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                    i = anonymousClass1.label;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Boolean valueOf = Boolean.valueOf(!((Boolean) obj).booleanValue());
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(valueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC3244b.m14748b(obj2);
                    }
                    return Unit.f27308a;
                }
            }
            anonymousClass1 = new AnonymousClass1(nv0Var);
            Object obj22 = anonymousClass1.result;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
            i = anonymousClass1.label;
            if (i != 0) {
            }
            return Unit.f27308a;
        }
    }

    public SettingsViewModel$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, nv0 nv0Var) {
        C21761 c21761;
        int i;
        if (nv0Var instanceof C21761) {
            c21761 = (C21761) nv0Var;
            int i2 = c21761.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c21761.label = i2 - Integer.MIN_VALUE;
                Object obj = c21761.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = c21761.label;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Flow flow = this.$this_unsafeTransform$inlined;
                    C21772 c21772 = new C21772(flowCollector);
                    c21761.L$0 = null;
                    c21761.L$1 = null;
                    c21761.L$2 = null;
                    c21761.label = 1;
                    if (flow.collect(c21772, c21761) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC3244b.m14748b(obj);
                }
                return Unit.f27308a;
            }
        }
        c21761 = new C21761(nv0Var);
        Object obj2 = c21761.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = c21761.label;
        if (i != 0) {
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel$syncDataPrivacyPreferences$1.java =====
package com.wispr.p010ui.settings;

import com.wispr.data.preferences.UserPreferencesRepository;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$syncDataPrivacyPreferences$1", m19201f = "SettingsViewModel.kt", m19202l = {354}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class SettingsViewModel$syncDataPrivacyPreferences$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14857d;

    /* renamed from: e */
    public final /* synthetic */ SettingsViewModel f14858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$syncDataPrivacyPreferences$1(SettingsViewModel settingsViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14858e = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new SettingsViewModel$syncDataPrivacyPreferences$1(this.f14858e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsViewModel$syncDataPrivacyPreferences$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserPreferencesRepository userPreferencesRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14857d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            userPreferencesRepository = this.f14858e.userPreferencesRepository;
            this.f14857d = 1;
            if (userPreferencesRepository.m22685syncOnOpenIoAF18A(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
            ((Result) obj).getClass();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel.java =====
package com.wispr.p010ui.settings;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.data.devices.RegisteredDevicesRepository;
import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.data.privacy.HipaaBaaRepository;
import com.wispr.data.retention.LocalDataPolicy;
import com.wispr.data.retention.LocalDataRetentionRepository;
import com.wispr.design.components.LockReason;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.LinkedInConnectSource;
import com.wispr.linkedin.LinkedInConnectionState;
import com.wispr.linkedin.LinkedInFeatureGate;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.analytics.RemoteConfigKeys;
import com.wispr.shared.devices.NotetakerBannerVariant;
import com.wispr.shared.language.Language;
import com.wispr.shared.language.LanguageToggleKt;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.transcription.TranscribeRepository;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.C3327c;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dk0;
import p000.dp6;
import p000.fp6;
import p000.l61;
import p000.nv0;
import p000.ok0;
import p000.ra0;
import p000.sz0;
import p000.um3;
import p000.wj5;
import p000.xp5;
import p000.yj5;

@Metadata(m14735d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b@\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001cJ\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001cJ\r\u0010!\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u001a¢\u0006\u0004\b&\u0010\u001cJ\u0015\u0010)\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b,\u0010*J\u0015\u0010-\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b-\u0010*J\u0015\u0010.\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b.\u0010*J\r\u0010/\u001a\u00020\u001a¢\u0006\u0004\b/\u0010\u001cJ\u0015\u00102\u001a\u00020\u001a2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b4\u0010*J\u0015\u00105\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b5\u0010*J\u0015\u00108\u001a\u00020\u001a2\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b:\u0010*J\u0015\u0010;\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b;\u0010*J\u0015\u0010<\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020'¢\u0006\u0004\b<\u0010*J\u0015\u0010>\u001a\u00020\u001a2\u0006\u0010=\u001a\u000206¢\u0006\u0004\b>\u00109J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020'¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u001a¢\u0006\u0004\bH\u0010\u001cJ\u000f\u0010I\u001a\u00020\u001aH\u0002¢\u0006\u0004\bI\u0010\u001cJ\u001d\u0010L\u001a\u00020\u001a2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\"0JH\u0002¢\u0006\u0004\bL\u0010MJ-\u0010R\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020?2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020'0O2\u0006\u0010Q\u001a\u00020'H\u0002¢\u0006\u0004\bR\u0010SJ\u0011\u0010U\u001a\u0004\u0018\u00010TH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010W\u001a\u00020\u001a2\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020\"0JH\u0002¢\u0006\u0004\bW\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010XR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010[R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010_R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010`R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010aR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010bR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020h0c8\u0006¢\u0006\f\n\u0004\bi\u0010e\u001a\u0004\bj\u0010gR\u001f\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0c8\u0006¢\u0006\f\n\u0004\bk\u0010e\u001a\u0004\bl\u0010gR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\"0J8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR \u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0J0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR#\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0J0c8\u0006¢\u0006\f\n\u0004\bs\u0010e\u001a\u0004\bt\u0010gR \u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0J0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010rR#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0J0c8\u0006¢\u0006\f\n\u0004\bv\u0010e\u001a\u0004\bw\u0010gR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010rR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\f\n\u0004\by\u0010e\u001a\u0004\by\u0010gR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\f\n\u0004\bz\u0010e\u001a\u0004\b{\u0010gR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\f\n\u0004\b|\u0010e\u001a\u0004\b}\u0010gR\u001d\u0010~\u001a\b\u0012\u0004\u0012\u0002000c8\u0006¢\u0006\f\n\u0004\b~\u0010e\u001a\u0004\b\u007f\u0010gR&\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000J0c8\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010e\u001a\u0005\b\u0081\u0001\u0010gR \u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010e\u001a\u0005\b\u0083\u0001\u0010gR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010e\u001a\u0005\b\u0085\u0001\u0010gR\"\u0010\u0086\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0c8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010e\u001a\u0005\b\u0087\u0001\u0010gR\u001c\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010rR\"\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0c8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010e\u001a\u0005\b\u008a\u0001\u0010gR \u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010e\u001a\u0005\b\u008c\u0001\u0010gR\u001c\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010rR\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010eR\"\u0010\u008f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0c8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010e\u001a\u0005\b\u0090\u0001\u0010gR\u0019\u0010\u0091\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010rR \u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010e\u001a\u0005\b\u0095\u0001\u0010gR\u001c\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010rR \u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010e\u001a\u0005\b\u0098\u0001\u0010gR\u001c\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u0002060O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010rR \u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u0002060c8\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010e\u001a\u0005\b\u009b\u0001\u0010gR\u001c\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u0002060O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010rR \u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u0002060c8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010e\u001a\u0005\b\u009e\u0001\u0010gR\u001c\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010rR \u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b \u0001\u0010e\u001a\u0005\b¡\u0001\u0010gR\u001c\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010rR \u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010e\u001a\u0005\b¤\u0001\u0010gR\u001c\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020'0O8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010rR \u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020'0c8\u0006¢\u0006\u000e\n\u0005\b¦\u0001\u0010e\u001a\u0005\b§\u0001\u0010g¨\u0006¨\u0001"}, m14736d2 = {"Lcom/wispr/ui/settings/SettingsViewModel;", "Ldp6;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/transcription/TranscribeRepository;", "transcribeRepository", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "userPreferencesRepository", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "enterpriseRepository", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "localDataRetentionRepository", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "featureFlagStateHolder", "Lcom/wispr/data/devices/RegisteredDevicesRepository;", "registeredDevicesRepository", "Lcom/wispr/data/privacy/HipaaBaaRepository;", "hipaaBaaRepository", "Lcom/wispr/linkedin/LinkedInFeatureGate;", "linkedInFeatureGate", "Lcom/wispr/linkedin/LinkedInConnectManager;", "linkedInConnectManager", "<init>", "(Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/transcription/TranscribeRepository;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/data/preferences/UserPreferencesRepository;Lcom/wispr/data/enterprise/EnterpriseRepository;Lcom/wispr/data/retention/LocalDataRetentionRepository;Lcom/wispr/analytics/FeatureFlagStateHolder;Lcom/wispr/data/devices/RegisteredDevicesRepository;Lcom/wispr/data/privacy/HipaaBaaRepository;Lcom/wispr/linkedin/LinkedInFeatureGate;Lcom/wispr/linkedin/LinkedInConnectManager;)V", "", "refreshLinkedInStatus", "()V", "disconnectLinkedIn", "onLinkedInRowExposed", "loadSelectedLanguages", "loadScopedSettings", "syncDataPrivacyPreferences", "Lcom/wispr/shared/language/Language;", "language", "toggleDraftLanguage", "(Lcom/wispr/shared/language/Language;)V", "saveLanguageDraft", "", "editMode", "setLanguageEditMode", "(Z)V", "enabled", "toggleImproveModel", "togglePrivacyMode", "toggleCloudSync", "onLocalDataStorageExposed", "Lcom/wispr/data/retention/LocalDataPolicy;", "policy", "setLocalDataPolicy", "(Lcom/wispr/data/retention/LocalDataPolicy;)V", "toggleContextAwareness", "toggleShowBubbleWithoutKeyboard", "", "multiplier", "setBubbleSize", "(F)V", "toggleShrinkBubble", "toggleShrinkBubbleToDot", "toggleShrinkBubbleInSearch", "opacity", "setBubbleOpacity", "", "getSelectedLanguagesDisplayString", "()Ljava/lang/String;", "isWisprFlowUser", "()Z", "Lcom/wispr/shared/devices/NotetakerBannerVariant;", "variant", "onNotetakerBannerShown", "(Lcom/wispr/shared/devices/NotetakerBannerVariant;)V", "dismissNotetakerBanner", "refreshHipaaSignedState", "", "languages", "updateSelectedLanguages", "(Ljava/util/List;)V", SubscriberAttributeKt.JSON_NAME_KEY, "Lkotlinx/coroutines/flow/MutableStateFlow;", "flow", "value", "setBooleanPref", "(Ljava/lang/String;Lkotlinx/coroutines/flow/MutableStateFlow;Z)V", "Lcom/wispr/design/components/LockReason;", "currentLockReason", "()Lcom/wispr/design/components/LockReason;", "saveSelectedLanguages", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/transcription/TranscribeRepository;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/data/preferences/UserPreferencesRepository;", "Lcom/wispr/data/enterprise/EnterpriseRepository;", "Lcom/wispr/data/retention/LocalDataRetentionRepository;", "Lcom/wispr/analytics/FeatureFlagStateHolder;", "Lcom/wispr/data/devices/RegisteredDevicesRepository;", "Lcom/wispr/data/privacy/HipaaBaaRepository;", "Lcom/wispr/linkedin/LinkedInFeatureGate;", "Lcom/wispr/linkedin/LinkedInConnectManager;", "Lkotlinx/coroutines/flow/StateFlow;", "linkedInEnabledStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLinkedInEnabledStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/linkedin/LinkedInConnectionState;", "linkedInConnectionStateFlow", "getLinkedInConnectionStateFlow", "linkedInExposureVariantFlow", "getLinkedInExposureVariantFlow", "allLanguages", "Ljava/util/List;", "getAllLanguages", "()Ljava/util/List;", "_selectedLanguagesStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedLanguagesStateFlow", "getSelectedLanguagesStateFlow", "_draftLanguagesStateFlow", "draftLanguagesStateFlow", "getDraftLanguagesStateFlow", "_isLanguageEditMode", "isLanguageEditMode", "cloudSyncStateFlow", "getCloudSyncStateFlow", "localDataRetentionEnabledStateFlow", "getLocalDataRetentionEnabledStateFlow", "localDataPolicyStateFlow", "getLocalDataPolicyStateFlow", "availableLocalDataPoliciesStateFlow", "getAvailableLocalDataPoliciesStateFlow", "localDataPolicyOrgLockedStateFlow", "getLocalDataPolicyOrgLockedStateFlow", "localDataFloorResolvedStateFlow", "getLocalDataFloorResolvedStateFlow", "localDataRetentionVariantStateFlow", "getLocalDataRetentionVariantStateFlow", "_hipaaSignedStateFlow", "improveModelLockReasonStateFlow", "getImproveModelLockReasonStateFlow", "improveModelStateFlow", "getImproveModelStateFlow", "_notetakerBannerDismissedStateFlow", "notetakerBannerFlagFlow", "notetakerBannerVariant", "getNotetakerBannerVariant", "bannerShownThisOpen", "Z", "_contextAwarenessStateFlow", "contextAwarenessStateFlow", "getContextAwarenessStateFlow", "_showBubbleWithoutKeyboardStateFlow", "showBubbleWithoutKeyboardStateFlow", "getShowBubbleWithoutKeyboardStateFlow", "_bubbleSizeStateFlow", "bubbleSizeStateFlow", "getBubbleSizeStateFlow", "_bubbleOpacityStateFlow", "bubbleOpacityStateFlow", "getBubbleOpacityStateFlow", "_shrinkBubbleStateFlow", "shrinkBubbleStateFlow", "getShrinkBubbleStateFlow", "_shrinkBubbleToDotStateFlow", "shrinkBubbleToDotStateFlow", "getShrinkBubbleToDotStateFlow", "_shrinkBubbleInSearchStateFlow", "shrinkBubbleInSearchStateFlow", "getShrinkBubbleInSearchStateFlow", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SettingsViewModel extends dp6 {
    public static final int $stable = 8;
    private final MutableStateFlow<Float> _bubbleOpacityStateFlow;
    private final MutableStateFlow<Float> _bubbleSizeStateFlow;
    private final MutableStateFlow<Boolean> _contextAwarenessStateFlow;
    private final MutableStateFlow<List<Language>> _draftLanguagesStateFlow;
    private final MutableStateFlow<Boolean> _hipaaSignedStateFlow;
    private final MutableStateFlow<Boolean> _isLanguageEditMode;
    private final MutableStateFlow<Boolean> _notetakerBannerDismissedStateFlow;
    private final MutableStateFlow<List<Language>> _selectedLanguagesStateFlow;
    private final MutableStateFlow<Boolean> _showBubbleWithoutKeyboardStateFlow;
    private final MutableStateFlow<Boolean> _shrinkBubbleInSearchStateFlow;
    private final MutableStateFlow<Boolean> _shrinkBubbleStateFlow;
    private final MutableStateFlow<Boolean> _shrinkBubbleToDotStateFlow;
    private final List<Language> allLanguages;
    private final AnalyticsInteractor analyticsInteractor;
    private final StateFlow<List<LocalDataPolicy>> availableLocalDataPoliciesStateFlow;
    private boolean bannerShownThisOpen;
    private final StateFlow<Float> bubbleOpacityStateFlow;
    private final StateFlow<Float> bubbleSizeStateFlow;
    private final StateFlow<Boolean> cloudSyncStateFlow;
    private final StateFlow<Boolean> contextAwarenessStateFlow;
    private final StateFlow<List<Language>> draftLanguagesStateFlow;
    private final EnterpriseRepository enterpriseRepository;
    private final FeatureFlagStateHolder featureFlagStateHolder;
    private final HipaaBaaRepository hipaaBaaRepository;
    private final StateFlow<LockReason> improveModelLockReasonStateFlow;
    private final StateFlow<Boolean> improveModelStateFlow;
    private final StateFlow<Boolean> isLanguageEditMode;
    private final LinkedInConnectManager linkedInConnectManager;
    private final StateFlow<LinkedInConnectionState> linkedInConnectionStateFlow;
    private final StateFlow<Boolean> linkedInEnabledStateFlow;
    private final StateFlow<String> linkedInExposureVariantFlow;
    private final LinkedInFeatureGate linkedInFeatureGate;
    private final StateFlow<Boolean> localDataFloorResolvedStateFlow;
    private final StateFlow<Boolean> localDataPolicyOrgLockedStateFlow;
    private final StateFlow<LocalDataPolicy> localDataPolicyStateFlow;
    private final StateFlow<Boolean> localDataRetentionEnabledStateFlow;
    private final LocalDataRetentionRepository localDataRetentionRepository;
    private final StateFlow<String> localDataRetentionVariantStateFlow;
    private final StateFlow<Boolean> notetakerBannerFlagFlow;
    private final StateFlow<NotetakerBannerVariant> notetakerBannerVariant;
    private final RegisteredDevicesRepository registeredDevicesRepository;
    private final StateFlow<List<Language>> selectedLanguagesStateFlow;
    private final SharedPrefsManager sharedPrefsManager;
    private final StateFlow<Boolean> showBubbleWithoutKeyboardStateFlow;
    private final StateFlow<Boolean> shrinkBubbleInSearchStateFlow;
    private final StateFlow<Boolean> shrinkBubbleStateFlow;
    private final StateFlow<Boolean> shrinkBubbleToDotStateFlow;
    private final TranscribeRepository transcribeRepository;
    private final UserPreferencesRepository userPreferencesRepository;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$1", m19201f = "SettingsViewModel.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_FAROESE_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.settings.SettingsViewModel$1 */
    public static final class C21781 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14843d;

        public C21781(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return SettingsViewModel.this.new C21781(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C21781) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14843d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                StateFlow<Boolean> isEnabledFlow = settingsViewModel.linkedInFeatureGate.isEnabledFlow();
                yj5 yj5Var = new yj5(0);
                yj5Var.f43468e = settingsViewModel;
                VarHandle.storeStoreFence();
                this.f14843d = 1;
                if (isEnabledFlow.collect(yj5Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$2", m19201f = "SettingsViewModel.kt", m19202l = {221}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.settings.SettingsViewModel$2 */
    public static final class C21792 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14845d;

        public C21792(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return SettingsViewModel.this.new C21792(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C21792) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14845d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                StateFlow stateFlow = settingsViewModel.notetakerBannerFlagFlow;
                yj5 yj5Var = new yj5(i2);
                yj5Var.f43468e = settingsViewModel;
                VarHandle.storeStoreFence();
                this.f14845d = 1;
                if (stateFlow.collect(yj5Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.settings.SettingsViewModel$3", m19201f = "SettingsViewModel.kt", m19202l = {233}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.settings.SettingsViewModel$3 */
    public static final class C21803 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14847d;

        public C21803(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return SettingsViewModel.this.new C21803(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C21803) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14847d;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                SettingsViewModel settingsViewModel = SettingsViewModel.this;
                StateFlow<List<String>> devices = settingsViewModel.registeredDevicesRepository.getDevices();
                yj5 yj5Var = new yj5(2);
                yj5Var.f43468e = settingsViewModel;
                VarHandle.storeStoreFence();
                this.f14847d = 1;
                if (devices.collect(yj5Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
            }
            l61.m15835b();
            return null;
        }
    }

    public SettingsViewModel(SharedPrefsManager sharedPrefsManager, TranscribeRepository transcribeRepository, AnalyticsInteractor analyticsInteractor, UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository, LocalDataRetentionRepository localDataRetentionRepository, FeatureFlagStateHolder featureFlagStateHolder, RegisteredDevicesRepository registeredDevicesRepository, HipaaBaaRepository hipaaBaaRepository, LinkedInFeatureGate linkedInFeatureGate, LinkedInConnectManager linkedInConnectManager) {
        Float m15201g;
        Float m15201g2;
        sharedPrefsManager.getClass();
        transcribeRepository.getClass();
        analyticsInteractor.getClass();
        userPreferencesRepository.getClass();
        enterpriseRepository.getClass();
        localDataRetentionRepository.getClass();
        featureFlagStateHolder.getClass();
        registeredDevicesRepository.getClass();
        hipaaBaaRepository.getClass();
        linkedInFeatureGate.getClass();
        linkedInConnectManager.getClass();
        this.sharedPrefsManager = sharedPrefsManager;
        this.transcribeRepository = transcribeRepository;
        this.analyticsInteractor = analyticsInteractor;
        this.userPreferencesRepository = userPreferencesRepository;
        this.enterpriseRepository = enterpriseRepository;
        this.localDataRetentionRepository = localDataRetentionRepository;
        this.featureFlagStateHolder = featureFlagStateHolder;
        this.registeredDevicesRepository = registeredDevicesRepository;
        this.hipaaBaaRepository = hipaaBaaRepository;
        this.linkedInFeatureGate = linkedInFeatureGate;
        this.linkedInConnectManager = linkedInConnectManager;
        this.linkedInEnabledStateFlow = linkedInFeatureGate.isEnabledFlow();
        this.linkedInConnectionStateFlow = linkedInConnectManager.getConnectionState();
        this.linkedInExposureVariantFlow = linkedInFeatureGate.getExposureVariantFlow();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21781(null), 3);
        this.allLanguages = Language.INSTANCE.getAllLanguages();
        EmptyList emptyList = EmptyList.f27311d;
        MutableStateFlow<List<Language>> m15518a = StateFlowKt.m15518a(emptyList);
        this._selectedLanguagesStateFlow = m15518a;
        this.selectedLanguagesStateFlow = FlowKt.m15459b(m15518a);
        MutableStateFlow<List<Language>> m15518a2 = StateFlowKt.m15518a(emptyList);
        this._draftLanguagesStateFlow = m15518a2;
        this.draftLanguagesStateFlow = FlowKt.m15459b(m15518a2);
        Boolean bool = Boolean.FALSE;
        MutableStateFlow<Boolean> m15518a3 = StateFlowKt.m15518a(bool);
        this._isLanguageEditMode = m15518a3;
        this.isLanguageEditMode = FlowKt.m15459b(m15518a3);
        this.cloudSyncStateFlow = userPreferencesRepository.getCloudSync();
        this.localDataRetentionEnabledStateFlow = localDataRetentionRepository.isEnabledFlow();
        this.localDataPolicyStateFlow = localDataRetentionRepository.getEffectivePolicyFlow();
        this.availableLocalDataPoliciesStateFlow = localDataRetentionRepository.getAvailablePoliciesFlow();
        this.localDataPolicyOrgLockedStateFlow = localDataRetentionRepository.isOrgLockedFlow();
        this.localDataFloorResolvedStateFlow = localDataRetentionRepository.getFloorResolvedFlow();
        this.localDataRetentionVariantStateFlow = localDataRetentionRepository.getVariantFlow();
        MutableStateFlow<Boolean> m15518a4 = StateFlowKt.m15518a(bool);
        this._hipaaSignedStateFlow = m15518a4;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(enterpriseRepository.isPrivacyModeLockedFlow(), m15518a4, new SettingsViewModel$improveModelLockReasonStateFlow$1(3, null));
        dk0 m11349a = fp6.m11349a(this);
        SharingStarted sharingStarted = SharingStarted.Companion.f29043a;
        this.improveModelLockReasonStateFlow = FlowKt.m15455G(m15480w, m11349a, sharingStarted, null);
        this.improveModelStateFlow = FlowKt.m15455G(new SettingsViewModel$special$$inlined$map$1(userPreferencesRepository.getPrivacyMode()), fp6.m11349a(this), sharingStarted, Boolean.valueOf(!((Boolean) userPreferencesRepository.getPrivacyMode().getValue()).booleanValue()));
        MutableStateFlow<Boolean> m15518a5 = StateFlowKt.m15518a(Boolean.valueOf(SharedPrefsManager.getBoolean$default(sharedPrefsManager, PreferenceKeys.KEY_NOTETAKER_BANNER_DISMISSED, false, 2, null)));
        this._notetakerBannerDismissedStateFlow = m15518a5;
        StateFlow<Boolean> flagFlow = featureFlagStateHolder.flagFlow(RemoteConfigKeys.AndroidNotetakerAwarenessBanner.getKey(), false);
        this.notetakerBannerFlagFlow = flagFlow;
        this.notetakerBannerVariant = FlowKt.m15455G(FlowKt.m15464g(flagFlow, registeredDevicesRepository.getDevices(), m15518a5, new SettingsViewModel$notetakerBannerVariant$1(4, null)), fp6.m11349a(this), sharingStarted, null);
        refreshHipaaSignedState();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21792(null), 3);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21803(null), 3);
        MutableStateFlow<Boolean> m15518a6 = StateFlowKt.m15518a(Boolean.valueOf(sharedPrefsManager.getBoolean(PreferenceKeys.KEY_CONTEXT_AWARENESS_ON, true)));
        this._contextAwarenessStateFlow = m15518a6;
        this.contextAwarenessStateFlow = FlowKt.m15459b(m15518a6);
        MutableStateFlow<Boolean> m15518a7 = StateFlowKt.m15518a(Boolean.valueOf(SharedPrefsManager.getBoolean$default(sharedPrefsManager, PreferenceKeys.KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD, false, 2, null)));
        this._showBubbleWithoutKeyboardStateFlow = m15518a7;
        this.showBubbleWithoutKeyboardStateFlow = FlowKt.m15459b(m15518a7);
        String string$default = SharedPrefsManager.getString$default(sharedPrefsManager, PreferenceKeys.KEY_BUBBLE_SIZE, null, 2, null);
        MutableStateFlow<Float> m15518a8 = StateFlowKt.m15518a(Float.valueOf((string$default == null || (m15201g2 = C3327c.m15201g(string$default)) == null) ? 0.85f : m15201g2.floatValue()));
        this._bubbleSizeStateFlow = m15518a8;
        this.bubbleSizeStateFlow = FlowKt.m15459b(m15518a8);
        String string$default2 = SharedPrefsManager.getString$default(sharedPrefsManager, PreferenceKeys.KEY_BUBBLE_OPACITY, null, 2, null);
        MutableStateFlow<Float> m15518a9 = StateFlowKt.m15518a(Float.valueOf((string$default2 == null || (m15201g = C3327c.m15201g(string$default2)) == null) ? 0.8f : m15201g.floatValue()));
        this._bubbleOpacityStateFlow = m15518a9;
        this.bubbleOpacityStateFlow = FlowKt.m15459b(m15518a9);
        MutableStateFlow<Boolean> m15518a10 = StateFlowKt.m15518a(Boolean.valueOf(SharedPrefsManager.getBoolean$default(sharedPrefsManager, PreferenceKeys.KEY_SHRINK_BUBBLE, false, 2, null)));
        this._shrinkBubbleStateFlow = m15518a10;
        this.shrinkBubbleStateFlow = FlowKt.m15459b(m15518a10);
        MutableStateFlow<Boolean> m15518a11 = StateFlowKt.m15518a(Boolean.valueOf(SharedPrefsManager.getBoolean$default(sharedPrefsManager, PreferenceKeys.KEY_SHRINK_BUBBLE_TO_DOT, false, 2, null)));
        this._shrinkBubbleToDotStateFlow = m15518a11;
        this.shrinkBubbleToDotStateFlow = FlowKt.m15459b(m15518a11);
        MutableStateFlow<Boolean> m15518a12 = StateFlowKt.m15518a(Boolean.valueOf(SharedPrefsManager.getBoolean$default(sharedPrefsManager, PreferenceKeys.KEY_SHRINK_BUBBLE_IN_SEARCH, false, 2, null)));
        this._shrinkBubbleInSearchStateFlow = m15518a12;
        this.shrinkBubbleInSearchStateFlow = FlowKt.m15459b(m15518a12);
        loadSelectedLanguages();
    }

    private final LockReason currentLockReason() {
        if (((Boolean) this._hipaaSignedStateFlow.getValue()).booleanValue()) {
            return LockReason.Compliance;
        }
        if (((Boolean) this.enterpriseRepository.isPrivacyModeLockedFlow().getValue()).booleanValue()) {
            return LockReason.Organization;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getSelectedLanguagesDisplayString$lambda$0(Language language) {
        language.getClass();
        return language.getDisplayName();
    }

    private final void refreshHipaaSignedState() {
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new SettingsViewModel$refreshHipaaSignedState$1(this, null), 3);
    }

    private final void saveSelectedLanguages(List<Language> languages) {
        ArrayList arrayList = new ArrayList(ok0.m17613p(languages, 10));
        Iterator<T> it = languages.iterator();
        while (it.hasNext()) {
            arrayList.add(((Language) it.next()).getCode());
        }
        Set<String> m14786q0 = CollectionsKt.m14786q0(arrayList);
        this.sharedPrefsManager.putStringSet(PreferenceKeys.KEY_PREFERRED_LANGUAGES, m14786q0);
        this.transcribeRepository.updatePreferredLanguages(m14786q0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void saveSelectedLanguages$default(SettingsViewModel settingsViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = (List) settingsViewModel._selectedLanguagesStateFlow.getValue();
        }
        settingsViewModel.saveSelectedLanguages(list);
    }

    private final void setBooleanPref(String key, MutableStateFlow<Boolean> flow, boolean value) {
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, key, value, false, 4, null);
        flow.setValue(Boolean.valueOf(value));
    }

    private final void updateSelectedLanguages(List<Language> languages) {
        this._selectedLanguagesStateFlow.setValue(languages);
        saveSelectedLanguages(languages);
    }

    public final void disconnectLinkedIn() {
        this.linkedInConnectManager.disconnect(LinkedInConnectSource.SETTINGS);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x002c, code lost:
    
        if (r11 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dismissNotetakerBanner() {
        Map m14835c;
        String analyticsString;
        NotetakerBannerVariant notetakerBannerVariant = (NotetakerBannerVariant) this.notetakerBannerVariant.getValue();
        SharedPrefsManager.putBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_NOTETAKER_BANNER_DISMISSED, true, false, 4, null);
        this._notetakerBannerDismissedStateFlow.setValue(Boolean.TRUE);
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        if (notetakerBannerVariant != null) {
            String key = AnalyticsEvent.Property.VARIANT.getKey();
            analyticsString = SettingsViewModelKt.toAnalyticsString(notetakerBannerVariant);
            m14835c = xp5.m20985q(key, analyticsString);
        }
        m14835c = C3248c.m14835c();
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.NotetakerBannerDismissed(m14835c), null, null, null, null, 30, null);
    }

    public final List<Language> getAllLanguages() {
        return this.allLanguages;
    }

    public final StateFlow<List<LocalDataPolicy>> getAvailableLocalDataPoliciesStateFlow() {
        return this.availableLocalDataPoliciesStateFlow;
    }

    public final StateFlow<Float> getBubbleOpacityStateFlow() {
        return this.bubbleOpacityStateFlow;
    }

    public final StateFlow<Float> getBubbleSizeStateFlow() {
        return this.bubbleSizeStateFlow;
    }

    public final StateFlow<Boolean> getCloudSyncStateFlow() {
        return this.cloudSyncStateFlow;
    }

    public final StateFlow<Boolean> getContextAwarenessStateFlow() {
        return this.contextAwarenessStateFlow;
    }

    public final StateFlow<List<Language>> getDraftLanguagesStateFlow() {
        return this.draftLanguagesStateFlow;
    }

    public final StateFlow<LockReason> getImproveModelLockReasonStateFlow() {
        return this.improveModelLockReasonStateFlow;
    }

    public final StateFlow<Boolean> getImproveModelStateFlow() {
        return this.improveModelStateFlow;
    }

    public final StateFlow<LinkedInConnectionState> getLinkedInConnectionStateFlow() {
        return this.linkedInConnectionStateFlow;
    }

    public final StateFlow<Boolean> getLinkedInEnabledStateFlow() {
        return this.linkedInEnabledStateFlow;
    }

    public final StateFlow<String> getLinkedInExposureVariantFlow() {
        return this.linkedInExposureVariantFlow;
    }

    public final StateFlow<Boolean> getLocalDataFloorResolvedStateFlow() {
        return this.localDataFloorResolvedStateFlow;
    }

    public final StateFlow<Boolean> getLocalDataPolicyOrgLockedStateFlow() {
        return this.localDataPolicyOrgLockedStateFlow;
    }

    public final StateFlow<LocalDataPolicy> getLocalDataPolicyStateFlow() {
        return this.localDataPolicyStateFlow;
    }

    public final StateFlow<Boolean> getLocalDataRetentionEnabledStateFlow() {
        return this.localDataRetentionEnabledStateFlow;
    }

    public final StateFlow<String> getLocalDataRetentionVariantStateFlow() {
        return this.localDataRetentionVariantStateFlow;
    }

    public final StateFlow<NotetakerBannerVariant> getNotetakerBannerVariant() {
        return this.notetakerBannerVariant;
    }

    public final String getSelectedLanguagesDisplayString() {
        return CollectionsKt.m14762S((Iterable) this._selectedLanguagesStateFlow.getValue(), ", ", null, null, new wj5(15), 30);
    }

    public final StateFlow<List<Language>> getSelectedLanguagesStateFlow() {
        return this.selectedLanguagesStateFlow;
    }

    public final StateFlow<Boolean> getShowBubbleWithoutKeyboardStateFlow() {
        return this.showBubbleWithoutKeyboardStateFlow;
    }

    public final StateFlow<Boolean> getShrinkBubbleInSearchStateFlow() {
        return this.shrinkBubbleInSearchStateFlow;
    }

    public final StateFlow<Boolean> getShrinkBubbleStateFlow() {
        return this.shrinkBubbleStateFlow;
    }

    public final StateFlow<Boolean> getShrinkBubbleToDotStateFlow() {
        return this.shrinkBubbleToDotStateFlow;
    }

    public final StateFlow<Boolean> isLanguageEditMode() {
        return this.isLanguageEditMode;
    }

    public final boolean isWisprFlowUser() {
        return this.analyticsInteractor.isWisprFlowUser();
    }

    public final void loadScopedSettings() {
        Float m15201g;
        Float m15201g2;
        refreshHipaaSignedState();
        loadSelectedLanguages();
        this._contextAwarenessStateFlow.setValue(Boolean.valueOf(this.sharedPrefsManager.getBoolean(PreferenceKeys.KEY_CONTEXT_AWARENESS_ON, true)));
        this._showBubbleWithoutKeyboardStateFlow.setValue(Boolean.valueOf(SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD, false, 2, null)));
        MutableStateFlow<Float> mutableStateFlow = this._bubbleSizeStateFlow;
        String string$default = SharedPrefsManager.getString$default(this.sharedPrefsManager, PreferenceKeys.KEY_BUBBLE_SIZE, null, 2, null);
        mutableStateFlow.setValue(Float.valueOf((string$default == null || (m15201g2 = C3327c.m15201g(string$default)) == null) ? 0.85f : m15201g2.floatValue()));
        MutableStateFlow<Float> mutableStateFlow2 = this._bubbleOpacityStateFlow;
        String string$default2 = SharedPrefsManager.getString$default(this.sharedPrefsManager, PreferenceKeys.KEY_BUBBLE_OPACITY, null, 2, null);
        mutableStateFlow2.setValue(Float.valueOf((string$default2 == null || (m15201g = C3327c.m15201g(string$default2)) == null) ? 0.8f : m15201g.floatValue()));
        this._shrinkBubbleStateFlow.setValue(Boolean.valueOf(SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_SHRINK_BUBBLE, false, 2, null)));
        this._shrinkBubbleToDotStateFlow.setValue(Boolean.valueOf(SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_SHRINK_BUBBLE_TO_DOT, false, 2, null)));
        this._shrinkBubbleInSearchStateFlow.setValue(Boolean.valueOf(SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_SHRINK_BUBBLE_IN_SEARCH, false, 2, null)));
        this._notetakerBannerDismissedStateFlow.setValue(Boolean.valueOf(SharedPrefsManager.getBoolean$default(this.sharedPrefsManager, PreferenceKeys.KEY_NOTETAKER_BANNER_DISMISSED, false, 2, null)));
    }

    public final void loadSelectedLanguages() {
        Set<String> stringSet = this.sharedPrefsManager.getStringSet(PreferenceKeys.KEY_PREFERRED_LANGUAGES, EmptySet.f27313d);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = stringSet.iterator();
        while (it.hasNext()) {
            Language fromCode = Language.INSTANCE.fromCode((String) it.next());
            if (fromCode != null) {
                arrayList.add(fromCode);
            }
        }
        this._selectedLanguagesStateFlow.setValue(arrayList);
        this._draftLanguagesStateFlow.setValue(arrayList);
        this._isLanguageEditMode.setValue(Boolean.FALSE);
    }

    public final void onLinkedInRowExposed() {
        String claimExposure = this.linkedInFeatureGate.claimExposure();
        if (claimExposure == null) {
            return;
        }
        this.analyticsInteractor.captureFeatureFlagExposure(RemoteConfigKeys.AndroidLinkedInApps.getKey(), claimExposure);
    }

    public final void onLocalDataStorageExposed() {
        this.localDataRetentionRepository.exposeOnSettingsShown();
    }

    public final void onNotetakerBannerShown(NotetakerBannerVariant variant) {
        String analyticsString;
        variant.getClass();
        if (this.bannerShownThisOpen) {
            return;
        }
        this.bannerShownThisOpen = true;
        AnalyticsInteractor analyticsInteractor = this.analyticsInteractor;
        String key = AnalyticsEvent.Property.VARIANT.getKey();
        analyticsString = SettingsViewModelKt.toAnalyticsString(variant);
        AnalyticsInteractor.capture$default(analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.NotetakerBannerShown(xp5.m20985q(key, analyticsString)), null, null, null, null, 30, null);
    }

    public final void refreshLinkedInStatus() {
        if (((Boolean) this.linkedInFeatureGate.isEnabledFlow().getValue()).booleanValue()) {
            this.linkedInConnectManager.refreshStatus();
        }
    }

    public final void saveLanguageDraft() {
        updateSelectedLanguages((List) this._draftLanguagesStateFlow.getValue());
    }

    public final void setBubbleOpacity(float opacity) {
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_BUBBLE_OPACITY, String.valueOf(opacity), false, 4, null);
        this._bubbleOpacityStateFlow.setValue(Float.valueOf(opacity));
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.BubbleOpacityChanged(um3.m19856b(new Pair(AnalyticsEvent.Property.VALUE.getKey(), Float.valueOf(opacity)))), null, null, null, null, 30, null);
    }

    public final void setBubbleSize(float multiplier) {
        SharedPrefsManager.putString$default(this.sharedPrefsManager, PreferenceKeys.KEY_BUBBLE_SIZE, String.valueOf(multiplier), false, 4, null);
        this._bubbleSizeStateFlow.setValue(Float.valueOf(multiplier));
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.BubbleSizeChanged(um3.m19856b(new Pair(AnalyticsEvent.Property.VALUE.getKey(), Float.valueOf(multiplier)))), null, null, null, null, 30, null);
    }

    public final void setLanguageEditMode(boolean editMode) {
        this._isLanguageEditMode.setValue(Boolean.valueOf(editMode));
    }

    public final void setLocalDataPolicy(LocalDataPolicy policy) {
        policy.getClass();
        this.localDataRetentionRepository.setUserPolicy(policy);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.LocalDataPolicyChanged(xp5.m20985q(AnalyticsEvent.Property.VALUE.getKey(), policy.getWireValue())), null, null, null, null, 30, null);
    }

    public final void syncDataPrivacyPreferences() {
        this.analyticsInteractor.reloadFeatureFlags();
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new SettingsViewModel$syncDataPrivacyPreferences$1(this, null), 3);
    }

    public final void toggleCloudSync(boolean enabled) {
        this.userPreferencesRepository.setCloudSync(enabled);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.CloudSyncChanged(um3.m19856b(new Pair(AnalyticsEvent.Property.VALUE.getKey(), Boolean.valueOf(enabled)))), null, null, null, null, 30, null);
    }

    public final void toggleContextAwareness(boolean enabled) {
        setBooleanPref(PreferenceKeys.KEY_CONTEXT_AWARENESS_ON, this._contextAwarenessStateFlow, enabled);
    }

    public final void toggleDraftLanguage(Language language) {
        language.getClass();
        MutableStateFlow<List<Language>> mutableStateFlow = this._draftLanguagesStateFlow;
        mutableStateFlow.setValue(LanguageToggleKt.toggleLanguage((List) mutableStateFlow.getValue(), language));
    }

    public final void toggleImproveModel(boolean enabled) {
        togglePrivacyMode(!enabled);
    }

    public final void togglePrivacyMode(boolean enabled) {
        if (currentLockReason() != null) {
            return;
        }
        this.userPreferencesRepository.setPrivacyMode(enabled);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.SettingsAnalyticsEvent.PrivacyModeChanged(um3.m19856b(new Pair(AnalyticsEvent.Property.VALUE.getKey(), Boolean.valueOf(enabled)))), null, null, null, null, 30, null);
    }

    public final void toggleShowBubbleWithoutKeyboard(boolean enabled) {
        setBooleanPref(PreferenceKeys.KEY_SHOW_BUBBLE_WITHOUT_KEYBOARD, this._showBubbleWithoutKeyboardStateFlow, enabled);
    }

    public final void toggleShrinkBubble(boolean enabled) {
        setBooleanPref(PreferenceKeys.KEY_SHRINK_BUBBLE, this._shrinkBubbleStateFlow, enabled);
    }

    public final void toggleShrinkBubbleInSearch(boolean enabled) {
        setBooleanPref(PreferenceKeys.KEY_SHRINK_BUBBLE_IN_SEARCH, this._shrinkBubbleInSearchStateFlow, enabled);
    }

    public final void toggleShrinkBubbleToDot(boolean enabled) {
        setBooleanPref(PreferenceKeys.KEY_SHRINK_BUBBLE_TO_DOT, this._shrinkBubbleToDotStateFlow, enabled);
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModelKt.java =====
package com.wispr.p010ui.settings;

import com.wispr.shared.devices.NotetakerBannerVariant;
import kotlin.Metadata;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, m14736d2 = {"toAnalyticsString", "", "Lcom/wispr/shared/devices/NotetakerBannerVariant;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class SettingsViewModelKt {

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NotetakerBannerVariant.values().length];
            try {
                iArr[NotetakerBannerVariant.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotetakerBannerVariant.TRY_DESKTOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toAnalyticsString(NotetakerBannerVariant notetakerBannerVariant) {
        int i = WhenMappings.$EnumSwitchMapping$0[notetakerBannerVariant.ordinal()];
        if (i == 1) {
            return "info";
        }
        if (i == 2) {
            return "try_desktop";
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel_Factory.java =====
package com.wispr.p010ui.settings;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.FeatureFlagStateHolder;
import com.wispr.data.devices.RegisteredDevicesRepository;
import com.wispr.data.enterprise.EnterpriseRepository;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.data.preferences.UserPreferencesRepository;
import com.wispr.data.privacy.HipaaBaaRepository;
import com.wispr.data.retention.LocalDataRetentionRepository;
import com.wispr.linkedin.LinkedInConnectManager;
import com.wispr.linkedin.LinkedInFeatureGate;
import com.wispr.transcription.TranscribeRepository;
import p000.xw4;

/* loaded from: classes3.dex */
public final class SettingsViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 enterpriseRepositoryProvider;
    private final xw4 featureFlagStateHolderProvider;
    private final xw4 hipaaBaaRepositoryProvider;
    private final xw4 linkedInConnectManagerProvider;
    private final xw4 linkedInFeatureGateProvider;
    private final xw4 localDataRetentionRepositoryProvider;
    private final xw4 registeredDevicesRepositoryProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 transcribeRepositoryProvider;
    private final xw4 userPreferencesRepositoryProvider;

    private SettingsViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11) {
        this.sharedPrefsManagerProvider = xw4Var;
        this.transcribeRepositoryProvider = xw4Var2;
        this.analyticsInteractorProvider = xw4Var3;
        this.userPreferencesRepositoryProvider = xw4Var4;
        this.enterpriseRepositoryProvider = xw4Var5;
        this.localDataRetentionRepositoryProvider = xw4Var6;
        this.featureFlagStateHolderProvider = xw4Var7;
        this.registeredDevicesRepositoryProvider = xw4Var8;
        this.hipaaBaaRepositoryProvider = xw4Var9;
        this.linkedInFeatureGateProvider = xw4Var10;
        this.linkedInConnectManagerProvider = xw4Var11;
    }

    public static SettingsViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7, xw4 xw4Var8, xw4 xw4Var9, xw4 xw4Var10, xw4 xw4Var11) {
        return new SettingsViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7, xw4Var8, xw4Var9, xw4Var10, xw4Var11);
    }

    public static SettingsViewModel newInstance(SharedPrefsManager sharedPrefsManager, TranscribeRepository transcribeRepository, AnalyticsInteractor analyticsInteractor, UserPreferencesRepository userPreferencesRepository, EnterpriseRepository enterpriseRepository, LocalDataRetentionRepository localDataRetentionRepository, FeatureFlagStateHolder featureFlagStateHolder, RegisteredDevicesRepository registeredDevicesRepository, HipaaBaaRepository hipaaBaaRepository, LinkedInFeatureGate linkedInFeatureGate, LinkedInConnectManager linkedInConnectManager) {
        return new SettingsViewModel(sharedPrefsManager, transcribeRepository, analyticsInteractor, userPreferencesRepository, enterpriseRepository, localDataRetentionRepository, featureFlagStateHolder, registeredDevicesRepository, hipaaBaaRepository, linkedInFeatureGate, linkedInConnectManager);
    }

    @Override // p000.yw4
    public SettingsViewModel get() {
        return newInstance((SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (TranscribeRepository) this.transcribeRepositoryProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (UserPreferencesRepository) this.userPreferencesRepositoryProvider.get(), (EnterpriseRepository) this.enterpriseRepositoryProvider.get(), (LocalDataRetentionRepository) this.localDataRetentionRepositoryProvider.get(), (FeatureFlagStateHolder) this.featureFlagStateHolderProvider.get(), (RegisteredDevicesRepository) this.registeredDevicesRepositoryProvider.get(), (HipaaBaaRepository) this.hipaaBaaRepositoryProvider.get(), (LinkedInFeatureGate) this.linkedInFeatureGateProvider.get(), (LinkedInConnectManager) this.linkedInConnectManagerProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel_HiltModules.java =====
package com.wispr.p010ui.settings;

import p000.dp6;

/* loaded from: classes3.dex */
public final class SettingsViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(SettingsViewModel settingsViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private SettingsViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.settings;

/* loaded from: classes3.dex */
public final class SettingsViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static SettingsViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.settings.SettingsViewModel";
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.settings;

import com.wispr.p010ui.settings.SettingsViewModel_HiltModules;
import p000.xw4;
import p000.zj5;

/* loaded from: classes3.dex */
public final class SettingsViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static SettingsViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return zj5.f44507a;
    }

    public static boolean provide() {
        return SettingsViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/settings/SettingsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.settings;

/* loaded from: classes3.dex */
public final class SettingsViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static SettingsViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.settings.SettingsViewModel";
}
