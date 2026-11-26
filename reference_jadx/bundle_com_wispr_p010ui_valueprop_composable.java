
// ===== FILE: com/wispr/p010ui/valueprop/composable/ValuePropComposableKt$VideoPlayer$1$1.java =====
package com.wispr.p010ui.valueprop.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.cq1;
import p000.nv0;
import p000.pp1;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.valueprop.composable.ValuePropComposableKt$VideoPlayer$1$1", m19201f = "ValuePropComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class ValuePropComposableKt$VideoPlayer$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ pp1 f14999d;

    /* renamed from: e */
    public final /* synthetic */ boolean f15000e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValuePropComposableKt$VideoPlayer$1$1(pp1 pp1Var, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14999d = pp1Var;
        this.f15000e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new ValuePropComposableKt$VideoPlayer$1$1(this.f14999d, this.f15000e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ValuePropComposableKt$VideoPlayer$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        pp1 pp1Var = this.f14999d;
        if (pp1Var == null) {
            return Unit.f27308a;
        }
        if (this.f15000e) {
            ((cq1) pp1Var).m8855G(true);
        } else {
            ((cq1) pp1Var).m8855G(false);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/valueprop/composable/ValuePropComposableKt.java =====
package com.wispr.p010ui.valueprop.composable;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.pager.AbstractC0142e;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.viewinterop.AbstractC0458c;
import androidx.media3.p002ui.PlayerView;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.view.LifecycleAwareExoPlayerKt;
import com.wispr.p010ui.view.PageIndicatorKt;
import flow_api.p014v1.LanguageOuterClass;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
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
import p000.C2432h7;
import p000.C3198ji;
import p000.C3793vf;
import p000.C3895y4;
import p000.a36;
import p000.a50;
import p000.av3;
import p000.b50;
import p000.bf1;
import p000.bp3;
import p000.c50;
import p000.ce4;
import p000.cq1;
import p000.d50;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hc6;
import p000.i13;
import p000.ic6;
import p000.iy1;
import p000.je4;
import p000.km6;
import p000.ku0;
import p000.lm6;
import p000.mf4;
import p000.nc6;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.op1;
import p000.pp1;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.re0;
import p000.se4;
import p000.t05;
import p000.tf6;
import p000.tg4;
import p000.tj1;
import p000.uc0;
import p000.v10;
import p000.vk0;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z31;

@Metadata(m14735d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0010\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0015\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0019\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006!"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "ValuePropComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "videoResId", "", "shouldPlay", "VideoPlayer", "(Lav3;IZLyo0;II)V", "Lpp1;", "player", "resizeMode", "PlayerSurface", "(Lpp1;Lav3;ILyo0;I)V", "La50;", "Landroidx/compose/foundation/pager/e;", "pagerState", "BottomControls", "(La50;Landroidx/compose/foundation/pager/e;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "", CustomerIOPushNotificationHandler.TITLE_KEY, "TextOverlayItem", "(La50;Ljava/lang/String;Lyo0;I)V", "ValuePropPreview", "(Lyo0;I)V", "", "VALUE_PROP_VIDEOS", "Ljava/util/List;", "VALUE_PROP_TEXT_OVERLAYS", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ValuePropComposableKt {
    private static final List<Integer> VALUE_PROP_VIDEOS = C3246b.m14801j(Integer.valueOf(C1966R.raw.vid_value_prop_1), Integer.valueOf(C1966R.raw.vid_value_prop_2), Integer.valueOf(C1966R.raw.vid_value_prop_3));
    private static final List<String> VALUE_PROP_TEXT_OVERLAYS = C3246b.m14801j("4x faster than typing", "100+ languages", "Works in any app");

    private static final void BottomControls(a50 a50Var, AbstractC0142e abstractC0142e, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        AbstractC0142e abstractC0142e2;
        gp0 gp0Var;
        Function0<Unit> function02;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(706478004);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(a50Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11832f(abstractC0142e) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i3 = i2;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 147) != 146)) {
            v10 v10Var = g26.f18681O;
            xu3 xu3Var = xu3.f42743d;
            av3 m18211U = qa7.m18211U(a50Var.mo85a(xu3Var, v10Var), 0.0f, 0.0f, 0.0f, OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var2, 48);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18211U);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function03);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            PageIndicatorKt.m22895PageIndicatoreaDK9VM(abstractC0142e, AbstractC0119b.m626e(xu3Var, 1.0f), 0L, 0L, gp0Var2, ((i3 >> 3) & 14) | 48, 12);
            abstractC0142e2 = abstractC0142e;
            DpSize dpSize = DpSize.INSTANCE;
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            function02 = function0;
            ButtonComponentsKt.OnboardingButton(ModifierExtensionKt.maxWidth360dp(qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2)), false, "Get started", function02, gp0Var2, ((i3 << 3) & 7168) | 384, 2);
            gp0Var = gp0Var2;
            gp0Var.m11854q(true);
        } else {
            abstractC0142e2 = abstractC0142e;
            gp0Var = gp0Var2;
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(23);
            c3793vf.f40340v = a50Var;
            c3793vf.f40341w = abstractC0142e2;
            c3793vf.f40338e = function02;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomControls$lambda$1(a50 a50Var, AbstractC0142e abstractC0142e, Function0 function0, int i, yo0 yo0Var, int i2) {
        BottomControls(a50Var, abstractC0142e, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlayerSurface(pp1 pp1Var, av3 av3Var, int i, yo0 yo0Var, int i2) {
        int i3;
        t05 m11860u;
        km6 km6Var;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1424750389);
        if ((i2 & 6) == 0) {
            i3 = (gp0Var.m11836h(pp1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= gp0Var.m11828d(i) ? 256 : 128;
        }
        int i4 = 0;
        if (!gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            gp0Var.m11820Y();
        } else {
            if (pp1Var == null) {
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    km6Var = new km6(r5);
                    km6Var.f27181e = pp1Var;
                    km6Var.f27182i = av3Var;
                    km6Var.f27183v = i;
                    km6Var.f27184w = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = km6Var;
                }
                return;
            }
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11815Q == tf6Var) {
                nc6 nc6Var = new nc6(12);
                gp0Var.m11851o0(nc6Var);
                obj = nc6Var;
            }
            Function1 function1 = (Function1) obj;
            int i5 = (gp0Var.m11836h(pp1Var) ? 1 : 0) | ((i3 & 896) != 256 ? 0 : 1);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (i5 != 0 || m11815Q2 == tf6Var) {
                iy1 iy1Var = new iy1(3);
                iy1Var.f25225i = pp1Var;
                iy1Var.f25224e = i;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(iy1Var);
                obj2 = iy1Var;
            }
            AbstractC0458c.m1562a(function1, av3Var, (Function1) obj2, gp0Var, (i3 & 112) | 6);
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            km6Var = new km6(i4);
            km6Var.f27181e = pp1Var;
            km6Var.f27182i = av3Var;
            km6Var.f27183v = i;
            km6Var.f27184w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = km6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayerSurface$lambda$0(pp1 pp1Var, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        PlayerSurface(pp1Var, av3Var, i, yo0Var, ec4.m9957S(i2 | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerView PlayerSurface$lambda$1$0(Context context) {
        context.getClass();
        PlayerView playerView = new PlayerView(context);
        playerView.setUseController(false);
        return playerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayerSurface$lambda$2$0(pp1 pp1Var, int i, PlayerView playerView) {
        playerView.getClass();
        if (playerView.getPlayer() != pp1Var) {
            playerView.setPlayer(pp1Var);
        }
        playerView.setResizeMode(i);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayerSurface$lambda$3(pp1 pp1Var, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        PlayerSurface(pp1Var, av3Var, i, yo0Var, ec4.m9957S(i2 | 1));
        return Unit.f27308a;
    }

    private static final void TextOverlayItem(a50 a50Var, String str, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1060871132);
        if ((i & 48) == 0) {
            i2 = i | (gp0Var.m11832f(str) ? 32 : 16);
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 17) != 16)) {
            av3 m18211U = qa7.m18211U(AbstractC0119b.f2069c, 0.0f, 96.0f, 0.0f, 0.0f, 13);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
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
            xu3 xu3Var = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(xu3Var, 36.0f);
            mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_wispr_logo_text, gp0Var, 0);
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, "Wispr Flow", m628g, null, g26.f18700g0, 0.0f, null, gp0Var, 25016, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
            h76.m12055d(str, qa7.m18211U(xu3Var, 0.0f, DpSize.INSTANCE.m22710getLargeD9Ej5fM(), 0.0f, 0.0f, 13), ColorKt.getLumen(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var, (i2 >> 3) & 14, 0, 130040);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(22);
            c3198ji.f25784i = a50Var;
            c3198ji.f25785v = str;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextOverlayItem$lambda$1(a50 a50Var, String str, int i, yo0 yo0Var, int i2) {
        TextOverlayItem(a50Var, str, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void ValuePropComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1272623366);
        int i4 = i2 & 1;
        int i5 = 4;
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
        int i6 = i3;
        if (gp0Var.m11817V(i6 & 1, (i6 & 19) != 18)) {
            av3 av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(21);
                gp0Var.m11851o0(m11815Q);
            }
            z31 m19021b = se4.m19021b(0, (Function0) m11815Q, gp0Var, 384, 3);
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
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
            C2432h7 c2432h7 = new C2432h7(i5);
            c2432h7.f20217e = m19021b;
            VarHandle.storeStoreFence();
            ce4.m3038a(m19021b, null, null, null, 1, 0.0f, null, null, false, null, null, null, null, i13.m12497E(174860749, c2432h7, gp0Var), gp0Var, 24576, 24576, 16366);
            gp0Var = gp0Var;
            BottomControls(b50.f7459a, m19021b, function0, gp0Var, ((i6 << 3) & 896) | 6);
            gp0Var.m11854q(true);
            av3Var2 = av3Var3;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(17);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ValuePropComposable$lambda$0$0() {
        return VALUE_PROP_VIDEOS.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValuePropComposable$lambda$1$0(AbstractC0142e abstractC0142e, je4 je4Var, int i, yo0 yo0Var, int i2) {
        je4Var.getClass();
        if ((i2 & 48) == 0) {
            i2 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 145) != 144)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            av3 m17272q = nx3.m17272q(fillElement, ColorKt.getVast(), np3.f32564O);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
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
            VideoPlayer(fillElement, VALUE_PROP_VIDEOS.get(i).intValue(), ((tg4) abstractC0142e.f2290d.f30163i).m19465k() == i, gp0Var, 6, 0);
            String str = (String) CollectionsKt.m14759P(i, VALUE_PROP_TEXT_OVERLAYS);
            if (str == null) {
                gp0Var.m11831e0(1905926461);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1905926462);
                TextOverlayItem(b50.f7459a, str, gp0Var, 6);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValuePropComposable$lambda$2(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        ValuePropComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void ValuePropPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2143141656);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(20);
                gp0Var.m11851o0(m11815Q);
            }
            ValuePropComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(11);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValuePropPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        ValuePropPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void VideoPlayer(av3 av3Var, int i, boolean z, yo0 yo0Var, int i2, int i3) {
        int i4;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-536780850);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = 16;
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11834g(z) ? 256 : 128;
        }
        if (gp0Var.m11817V(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                av3Var = xu3.f42743d;
            }
            Integer valueOf = Integer.valueOf(i);
            boolean z2 = (i4 & 112) == 32;
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (z2 || m11815Q == tf6Var) {
                vk0 vk0Var = new vk0(i6);
                vk0Var.f40457e = i;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(vk0Var);
                obj = vk0Var;
            }
            pp1 pp1Var = (pp1) LifecycleAwareExoPlayerKt.rememberLifecycleAwareExoPlayer(valueOf, (Function1) obj, gp0Var, (i4 >> 3) & 14).getValue();
            Boolean valueOf2 = Boolean.valueOf(z);
            boolean m11836h = gp0Var.m11836h(pp1Var) | ((i4 & 896) == 256);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11836h || m11815Q2 == tf6Var) {
                m11815Q2 = new ValuePropComposableKt$VideoPlayer$1$1(pp1Var, z, null);
                gp0Var.m11851o0(m11815Q2);
            }
            tj1.m19492f(pp1Var, valueOf2, (Function2) m11815Q2, gp0Var);
            uc0 uc0Var = new uc0(25);
            uc0Var.f39393e = pp1Var;
            VarHandle.storeStoreFence();
            re0.m18655b(av3Var, null, false, i13.m12497E(373474724, uc0Var, gp0Var), gp0Var, (i4 & 14) | 3072, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            lm6 lm6Var = new lm6();
            lm6Var.f30356d = av3Var;
            lm6Var.f30357e = i;
            lm6Var.f30358i = z;
            lm6Var.f30359v = i2;
            lm6Var.f30360w = i3;
            VarHandle.storeStoreFence();
            m11860u.f38135d = lm6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pp1 VideoPlayer$lambda$0$0(int i, Context context) {
        context.getClass();
        cq1 m17702a = new op1(context).m17702a();
        m17702a.m8853E(bp3.m2654a("android.resource://" + context.getPackageName() + "/" + i));
        m17702a.m8885w();
        m17702a.m8856H(1);
        m17702a.m8863O();
        m17702a.f15195V = 2;
        m17702a.m8852D(2, 4, 2);
        return m17702a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayer$lambda$2(pp1 pp1Var, c50 c50Var, yo0 yo0Var, int i) {
        c50Var.getClass();
        if ((i & 6) == 0) {
            i |= ((gp0) yo0Var).m11832f(c50Var) ? 4 : 2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 19) != 18)) {
            PlayerSurface(pp1Var, AbstractC0119b.f2069c, bf1.m2459c(((d50) c50Var).m9076d(), 600.0f) < 0 ? 3 : 4, gp0Var, 48);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayer$lambda$3(av3 av3Var, int i, boolean z, int i2, int i3, yo0 yo0Var, int i4) {
        VideoPlayer(av3Var, i, z, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }
}
