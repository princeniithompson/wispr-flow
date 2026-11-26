
// ===== FILE: com/wispr/p010ui/bubble/component/AnimatedSpinningLoaderKt.java =====
package com.wispr.p010ui.bubble.component;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C3434mh;
import p000.av3;
import p000.ec4;
import p000.ek5;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ku4;
import p000.np3;
import p000.nx3;
import p000.qn3;
import p000.t05;
import p000.vo0;
import p000.x40;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m14736d2 = {"Lek5;", "buttonRoundedShape", "Lbf1;", "imageSize", "", "isOffline", "", "AnimatedSpinningLoader-uFdPcIQ", "(Lek5;FZLyo0;II)V", "AnimatedSpinningLoader", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AnimatedSpinningLoaderKt {
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* renamed from: AnimatedSpinningLoader-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22816AnimatedSpinningLoaderuFdPcIQ(ek5 ek5Var, float f, boolean z, yo0 yo0Var, int i, int i2) {
        ek5 ek5Var2;
        int i3;
        float f2;
        ek5 ek5Var3;
        float f3;
        float flowBubbleHeight;
        int i4;
        int i5;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1009976208);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                ek5Var2 = ek5Var;
                if (gp0Var.m11832f(ek5Var2)) {
                    i5 = 4;
                    i3 = i5 | i;
                }
            } else {
                ek5Var2 = ek5Var;
            }
            i5 = 2;
            i3 = i5 | i;
        } else {
            ek5Var2 = ek5Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                f2 = f;
                if (gp0Var.m11826c(f2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                f2 = f;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11834g(z) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                if ((i2 & 1) != 0) {
                    ek5Var2 = f95.m10457b(DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM());
                }
                if ((i2 & 2) != 0) {
                    ek5Var3 = ek5Var2;
                    flowBubbleHeight = DimenKt.getFlowBubbleHeight();
                    gp0Var.m11856r();
                    long neutral500 = !z ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
                    long neutral50 = !z ? ColorKt.getNeutral50() : ColorKt.getVast();
                    long neutral400 = !z ? ColorKt.getNeutral400() : ColorKt.getSecondaryContainer();
                    xu3 xu3Var = xu3.f42743d;
                    av3 m17272q = nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(xu3Var, flowBubbleHeight), ek5Var3), neutral500, np3.f32564O);
                    qn3 m20769d = x40.m20769d(g26.f18678L, false);
                    int hashCode = Long.hashCode(gp0Var.f19555T);
                    gj4 m11844l = gp0Var.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var, m17272q);
                    vo0.f40536a.getClass();
                    Function0 function0 = C0370d.f4407b;
                    gp0Var.m11839i0();
                    float f4 = flowBubbleHeight;
                    if (gp0Var.f19554S) {
                        gp0Var.m11857r0();
                    } else {
                        gp0Var.m11842k(function0);
                    }
                    ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
                    ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                    ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                    ha4.m12126w(gp0Var, C0370d.f4416k);
                    ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                    f3 = f4;
                    ku4.m15726a(AbstractC0119b.m636o(xu3Var, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), neutral50, 3.0f, neutral400, 0, 0.0f, gp0Var, 384, 48);
                    gp0Var.m11854q(true);
                }
            } else {
                gp0Var.m11820Y();
            }
            ek5Var3 = ek5Var2;
            flowBubbleHeight = f2;
            gp0Var.m11856r();
            if (!z) {
            }
            if (!z) {
            }
            if (!z) {
            }
            xu3 xu3Var2 = xu3.f42743d;
            av3 m17272q2 = nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(xu3Var2, flowBubbleHeight), ek5Var3), neutral500, np3.f32564O);
            qn3 m20769d2 = x40.m20769d(g26.f18678L, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17272q2);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            float f42 = flowBubbleHeight;
            if (gp0Var.f19554S) {
            }
            ha4.m12129z(gp0Var, m20769d2, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l2, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode2), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d2, C0370d.f4409d);
            f3 = f42;
            ku4.m15726a(AbstractC0119b.m636o(xu3Var2, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), neutral50, 3.0f, neutral400, 0, 0.0f, gp0Var, 384, 48);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
            ek5Var3 = ek5Var2;
            f3 = f2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3434mh c3434mh = new C3434mh();
            c3434mh.f31319d = ek5Var3;
            c3434mh.f31320e = f3;
            c3434mh.f31321i = z;
            c3434mh.f31322v = i;
            c3434mh.f31323w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3434mh;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedSpinningLoader_uFdPcIQ$lambda$1(ek5 ek5Var, float f, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        m22816AnimatedSpinningLoaderuFdPcIQ(ek5Var, f, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/C1991a.java =====
package com.wispr.p010ui.bubble.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p000.ux3;
import p000.uy3;
import p000.zt5;

/* renamed from: com.wispr.ui.bubble.component.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1991a implements Function1 {

    /* renamed from: A */
    public /* synthetic */ float f14028A;

    /* renamed from: B */
    public /* synthetic */ long f14029B;

    /* renamed from: d */
    public /* synthetic */ Representation f14030d;

    /* renamed from: e */
    public /* synthetic */ uy3 f14031e;

    /* renamed from: i */
    public /* synthetic */ zt5 f14032i;

    /* renamed from: v */
    public /* synthetic */ ux3 f14033v;

    /* renamed from: w */
    public /* synthetic */ float f14034w;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit invokeSuspend$lambda$0;
        invokeSuspend$lambda$0 = WaveformKt$WaveformViewHorizontal$2$1.invokeSuspend$lambda$0(this.f14030d, this.f14031e, this.f14032i, this.f14033v, this.f14034w, this.f14028A, this.f14029B, ((Long) obj).longValue());
        return invokeSuspend$lambda$0;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/Constants.java =====
package com.wispr.p010ui.bubble.component;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C3246b;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/Constants;", "", "<init>", "()V", "numBars", "", "animationDuration", "", "barTimeOffset", "smoothingFactor", "", "barScales", "", "getBarScales", "()[F", "listeningViewOpacity", "processingViewOpacity", "keyframes", "", "Lkotlin/Pair;", "getKeyframes", "()Ljava/util/List;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
final class Constants {
    public static final double animationDuration = 1.0d;
    public static final double barTimeOffset = 0.1d;
    private static final List<Pair<Double, Float>> keyframes;
    public static final float listeningViewOpacity = 1.0f;
    public static final int numBars = 10;
    public static final float processingViewOpacity = 0.33f;
    public static final float smoothingFactor = 0.15f;
    public static final Constants INSTANCE = new Constants();
    private static final float[] barScales = {0.25f, 0.47f, 0.69f, 0.875f, 1.0f, 1.0f, 0.875f, 0.69f, 0.47f, 0.25f};

    static {
        Double valueOf = Double.valueOf(0.0d);
        Float valueOf2 = Float.valueOf(0.57f);
        keyframes = C3246b.m14801j(new Pair(valueOf, valueOf2), new Pair(Double.valueOf(0.2d), Float.valueOf(0.74f)), new Pair(Double.valueOf(0.4d), Float.valueOf(1.0f)), new Pair(Double.valueOf(0.8d), Float.valueOf(0.66f)), new Pair(Double.valueOf(0.9d), Float.valueOf(0.83f)), new Pair(Double.valueOf(1.0d), valueOf2));
    }

    private Constants() {
    }

    public final float[] getBarScales() {
        return barScales;
    }

    public final List<Pair<Double, Float>> getKeyframes() {
        return keyframes;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/FlowBubbleActingButtonKt.java =====
package com.wispr.p010ui.bubble.component;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.av3;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gn1;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.qa7;
import p000.t05;
import p000.tf4;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m14736d2 = {"", "label", "", "isOffline", "", "FlowBubbleActingButton", "(Ljava/lang/String;ZLyo0;I)V", "FlowBubbleActingButtonPreview", "(Lyo0;I)V", "FlowBubbleActingButton2Preview", "FlowBubbleActingButtonOfflinePreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowBubbleActingButtonKt {
    public static final void FlowBubbleActingButton(String str, boolean z, yo0 yo0Var, int i) {
        int i2;
        String str2;
        int i3;
        boolean z2 = z;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1846466646);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11834g(z2) ? 32 : 16;
        }
        int i4 = i2;
        if (gp0Var.m11817V(i4 & 1, (i4 & 19) != 18)) {
            long neutral500 = z2 ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleColor();
            long neutral400 = z2 ? ColorKt.getNeutral400() : ColorKt.getNeutral500();
            e95 m10457b = f95.m10457b(DimenKt.getFlowBubbleHeight() / 2.0f);
            float flowBubbleHeight = DimenKt.getFlowBubbleHeight();
            xu3 xu3Var = xu3.f42743d;
            av3 m17272q = nx3.m17272q(tf4.m19418I(AbstractC0119b.m628g(xu3Var, flowBubbleHeight), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), neutral500, m10457b);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            DpSize dpSize = DpSize.INSTANCE;
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            h76.m12055d(str, qa7.m18211U(xu3Var, dpSize.m22715getSmallD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14), neutral400, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getFlowBubbleButtonLabelStyle(), gp0Var, i4 & 14, 0, 131064);
            str2 = str;
            gp0Var = gp0Var;
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            AnimatedSpinningLoaderKt.m22816AnimatedSpinningLoaderuFdPcIQ(f95.m10457b(dpSize.m22706getExtraLargeD9Ej5fM()), 0.0f, z, gp0Var, (i4 << 3) & 896, 2);
            z2 = z;
            i3 = 1;
            gp0Var.m11854q(true);
        } else {
            str2 = str;
            i3 = 1;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            gn1 gn1Var = new gn1(i3);
            gn1Var.f19486e = str2;
            gn1Var.f19487i = z2;
            gn1Var.f19488v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = gn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubbleActingButton$lambda$1(String str, boolean z, int i, yo0 yo0Var, int i2) {
        FlowBubbleActingButton(str, z, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void FlowBubbleActingButton2Preview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1136506471);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowBubbleActingButton("Retrying...", false, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(18);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubbleActingButton2Preview$lambda$0(int i, yo0 yo0Var, int i2) {
        FlowBubbleActingButton2Preview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FlowBubbleActingButtonOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-460201544);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowBubbleActingButton("Retrying...", true, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(20);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubbleActingButtonOfflinePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        FlowBubbleActingButtonOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void FlowBubbleActingButtonPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1630377353);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FlowBubbleActingButton("Pasting...", false, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(19);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubbleActingButtonPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        FlowBubbleActingButtonPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/FlowBubleActionButtonKt.java =====
package com.wispr.p010ui.bubble.component;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.C3780v3;
import p000.av3;
import p000.dd0;
import p000.e30;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.m95;
import p000.mf4;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.qa7;
import p000.t05;
import p000.tf4;
import p000.v27;
import p000.vo0;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zx1;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\r\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m14736d2 = {"", "label", "", "iconResId", "", "isOffline", "Lkotlin/Function0;", "", "onActionButtonClick", "FlowBubleActionButton", "(Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Lyo0;I)V", "FlowBubleActionButtonPreview", "(Lyo0;I)V", "FlowBubleActionButton2Preview", "FlowBubleActionButtonOfflinePreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FlowBubleActionButtonKt {
    public static final void FlowBubleActionButton(String str, int i, boolean z, Function0<Unit> function0, yo0 yo0Var, int i2) {
        int i3;
        int i4;
        gp0 gp0Var;
        String str2 = str;
        str2.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1607037505);
        if ((i2 & 6) == 0) {
            i3 = (gp0Var2.m11832f(str2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= gp0Var2.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= gp0Var2.m11834g(z) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? 2048 : 1024;
        }
        int i5 = i3;
        if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
            long neutral500 = z ? ColorKt.getNeutral500() : ColorKt.getFlowBubbleDarkColor();
            long neutral400 = z ? ColorKt.getNeutral400() : wk0.f41513f;
            e95 m10457b = f95.m10457b(DimenKt.getFlowBubbleHeight() / 2.0f);
            float flowBubbleHeight = DimenKt.getFlowBubbleHeight();
            xu3 xu3Var = xu3.f42743d;
            av3 m482d = AbstractC0074e.m482d(nx3.m17272q(nx3.m17278w(tf4.m19418I(AbstractC0119b.m628g(xu3Var, flowBubbleHeight), DimenKt.getFlowBubbleShadowElevation(), m10457b, 0L, 0L, 24), m10457b), neutral500, m10457b), true, str, null, function0, 12);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var2, 48);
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
            ha4.m12129z(gp0Var2, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            DpSize dpSize = DpSize.INSTANCE;
            nf4.m16947b(gp0Var2, AbstractC0119b.m640s(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            h76.m12055d(str, qa7.m18211U(xu3Var, dpSize.m22715getSmallD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14), neutral400, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getFlowBubbleButtonLabelStyle(), gp0Var2, i5 & 14, 0, 131064);
            gp0Var = gp0Var2;
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            av3 m17272q = nx3.m17272q(qa7.m18207Q(AbstractC0119b.m636o(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()), dpSize.m22715getSmallD9Ej5fM()), neutral500, np3.f32564O);
            int i6 = (i5 >> 3) & 14;
            i4 = i;
            mf4 m16963r = nf4.m16963r(i4, gp0Var, i6);
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(neutral400), v27.m19943X(5));
            e30 e30Var = new e30();
            e30Var.f43479a = blendModeColorFilter;
            e30Var.f16547b = neutral400;
            e30Var.f16548c = 5;
            VarHandle.storeStoreFence();
            o40.m17399e(m16963r, str, m17272q, null, null, 0.0f, e30Var, gp0Var, 8 | ((i5 << 3) & 112), 56);
            str2 = str;
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            gp0Var.m11854q(true);
        } else {
            i4 = i;
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3780v3 c3780v3 = new C3780v3(2);
            c3780v3.f40072A = str2;
            c3780v3.f40076v = i4;
            c3780v3.f40075i = z;
            c3780v3.f40074e = function0;
            c3780v3.f40077w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3780v3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubleActionButton$lambda$1(String str, int i, boolean z, Function0 function0, int i2, yo0 yo0Var, int i3) {
        FlowBubleActionButton(str, i, z, function0, yo0Var, ec4.m9957S(i2 | 1));
        return Unit.f27308a;
    }

    public static final void FlowBubleActionButton2Preview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1019781171);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i2 = C1803R.drawable.ic_retry_bubble;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new zx1(3);
                gp0Var.m11851o0(m11815Q);
            }
            FlowBubleActionButton("Retry", i2, false, (Function0) m11815Q, gp0Var, 3462);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(23);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubleActionButton2Preview$lambda$1(int i, yo0 yo0Var, int i2) {
        FlowBubleActionButton2Preview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void FlowBubleActionButtonOfflinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-141072574);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i2 = C1803R.drawable.ic_retry_bubble;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new zx1(2);
                gp0Var.m11851o0(m11815Q);
            }
            FlowBubleActionButton("Retry", i2, true, (Function0) m11815Q, gp0Var, 3462);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(22);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubleActionButtonOfflinePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FlowBubleActionButtonOfflinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void FlowBubleActionButtonPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-526943491);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i3 = C1803R.drawable.ic_check;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new zx1(i2);
                gp0Var.m11851o0(m11815Q);
            }
            FlowBubleActionButton("Paste", i3, false, (Function0) m11815Q, gp0Var, 3462);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(21);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlowBubleActionButtonPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FlowBubleActionButtonPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/Representation.java =====
package com.wispr.p010ui.bubble.component;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/Representation;", "", "Dictation", "Transcription", "FrozenTranscription", "Erroring", "Lcom/wispr/ui/bubble/component/Representation$Dictation;", "Lcom/wispr/ui/bubble/component/Representation$Erroring;", "Lcom/wispr/ui/bubble/component/Representation$FrozenTranscription;", "Lcom/wispr/ui/bubble/component/Representation$Transcription;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface Representation {

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/Representation$Dictation;", "Lcom/wispr/ui/bubble/component/Representation;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Dictation implements Representation {
        public static final int $stable = 0;
        public static final Dictation INSTANCE = new Dictation();

        private Dictation() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Dictation);
        }

        public int hashCode() {
            return -1133013329;
        }

        public String toString() {
            return "Dictation";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/Representation$Erroring;", "Lcom/wispr/ui/bubble/component/Representation;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Erroring implements Representation {
        public static final int $stable = 0;
        public static final Erroring INSTANCE = new Erroring();

        private Erroring() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Erroring);
        }

        public int hashCode() {
            return 1113533738;
        }

        public String toString() {
            return "Erroring";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/Representation$FrozenTranscription;", "Lcom/wispr/ui/bubble/component/Representation;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class FrozenTranscription implements Representation {
        public static final int $stable = 0;
        public static final FrozenTranscription INSTANCE = new FrozenTranscription();

        private FrozenTranscription() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FrozenTranscription);
        }

        public int hashCode() {
            return 1275692930;
        }

        public String toString() {
            return "FrozenTranscription";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/Representation$Transcription;", "Lcom/wispr/ui/bubble/component/Representation;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Transcription implements Representation {
        public static final int $stable = 0;
        public static final Transcription INSTANCE = new Transcription();

        private Transcription() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Transcription);
        }

        public int hashCode() {
            return -1756026302;
        }

        public String toString() {
            return "Transcription";
        }
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/WaveformKt$WaveformViewHorizontal$1$1.java =====
package com.wispr.p010ui.bubble.component;

import com.wispr.p010ui.bubble.component.Representation;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.component.WaveformKt$WaveformViewHorizontal$1$1", m19201f = "Waveform.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class WaveformKt$WaveformViewHorizontal$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ Representation $representation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformKt$WaveformViewHorizontal$1$1(Representation representation, nv0<? super WaveformKt$WaveformViewHorizontal$1$1> nv0Var) {
        super(2, nv0Var);
        this.$representation = representation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WaveformKt$WaveformViewHorizontal$1$1(this.$representation, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WaveformKt$WaveformViewHorizontal$1$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        if (this.label != 0) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        if (Intrinsics.m14858c(this.$representation, Representation.Dictation.INSTANCE)) {
            WaveformState.INSTANCE.clearFrozenHeights();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/WaveformKt$WaveformViewHorizontal$2$1.java =====
package com.wispr.p010ui.bubble.component;

import com.wispr.p010ui.bubble.component.Representation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import p000.ls2;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.ux3;
import p000.uy3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.bubble.component.WaveformKt$WaveformViewHorizontal$2$1", m19201f = "Waveform.kt", m19202l = {139}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class WaveformKt$WaveformViewHorizontal$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {
    final /* synthetic */ float $barBaseHeightPx;
    final /* synthetic */ float $barHeightMinimumPx;
    final /* synthetic */ uy3 $currentBarHeights;
    final /* synthetic */ Representation $representation;
    final /* synthetic */ ux3 $smoothedAudioLevel$delegate;
    final /* synthetic */ long $startTime;
    final /* synthetic */ zt5 $updatedAudioLevel$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformKt$WaveformViewHorizontal$2$1(Representation representation, uy3 uy3Var, zt5 zt5Var, ux3 ux3Var, float f, float f2, long j, nv0<? super WaveformKt$WaveformViewHorizontal$2$1> nv0Var) {
        super(2, nv0Var);
        this.$representation = representation;
        this.$currentBarHeights = uy3Var;
        this.$updatedAudioLevel$delegate = zt5Var;
        this.$smoothedAudioLevel$delegate = ux3Var;
        this.$barBaseHeightPx = f;
        this.$barHeightMinimumPx = f2;
        this.$startTime = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Representation representation, uy3 uy3Var, zt5 zt5Var, ux3 ux3Var, float f, float f2, long j, long j2) {
        float WaveformViewHorizontal_fWhpE4E$lambda$8;
        float WaveformViewHorizontal_fWhpE4E$lambda$5;
        float calculateBarHeight;
        float WaveformViewHorizontal_fWhpE4E$lambda$52;
        float WaveformViewHorizontal_fWhpE4E$lambda$53;
        WaveformViewHorizontal_fWhpE4E$lambda$8 = WaveformKt.WaveformViewHorizontal_fWhpE4E$lambda$8(zt5Var);
        if (WaveformViewHorizontal_fWhpE4E$lambda$8 > 0.0f) {
            WaveformViewHorizontal_fWhpE4E$lambda$52 = WaveformKt.WaveformViewHorizontal_fWhpE4E$lambda$5(ux3Var);
            WaveformViewHorizontal_fWhpE4E$lambda$53 = WaveformKt.WaveformViewHorizontal_fWhpE4E$lambda$5(ux3Var);
            WaveformKt.WaveformViewHorizontal_fWhpE4E$lambda$6(ux3Var, ((WaveformViewHorizontal_fWhpE4E$lambda$8 - WaveformViewHorizontal_fWhpE4E$lambda$53) * 0.15f) + WaveformViewHorizontal_fWhpE4E$lambda$52);
        }
        if (Intrinsics.m14858c(representation, Representation.Dictation.INSTANCE)) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            while (i < 10) {
                WaveformViewHorizontal_fWhpE4E$lambda$5 = WaveformKt.WaveformViewHorizontal_fWhpE4E$lambda$5(ux3Var);
                float f3 = f;
                calculateBarHeight = WaveformKt.calculateBarHeight(WaveformViewHorizontal_fWhpE4E$lambda$5, f3, f2, i, j);
                arrayList.add(Float.valueOf(calculateBarHeight));
                i++;
                f = f3;
            }
            uy3Var.setValue(arrayList);
            if (WaveformViewHorizontal_fWhpE4E$lambda$8 > 0.0f) {
                WaveformState.INSTANCE.setFrozenHeights(arrayList);
            }
        }
        return Unit.f27308a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0<Unit> create(Object obj, nv0<?> nv0Var) {
        return new WaveformKt$WaveformViewHorizontal$2$1(this.$representation, this.$currentBarHeights, this.$updatedAudioLevel$delegate, this.$smoothedAudioLevel$delegate, this.$barBaseHeightPx, this.$barHeightMinimumPx, this.$startTime, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, nv0<? super Unit> nv0Var) {
        return ((WaveformKt$WaveformViewHorizontal$2$1) create(coroutineScope, nv0Var)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1991a c1991a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.label;
        if (i != 0 && i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        do {
            Representation representation = this.$representation;
            uy3 uy3Var = this.$currentBarHeights;
            zt5 zt5Var = this.$updatedAudioLevel$delegate;
            ux3 ux3Var = this.$smoothedAudioLevel$delegate;
            float f = this.$barBaseHeightPx;
            float f2 = this.$barHeightMinimumPx;
            long j = this.$startTime;
            c1991a = new C1991a();
            c1991a.f14030d = representation;
            c1991a.f14031e = uy3Var;
            c1991a.f14032i = zt5Var;
            c1991a.f14033v = ux3Var;
            c1991a.f14034w = f;
            c1991a.f14028A = f2;
            c1991a.f14029B = j;
            VarHandle.storeStoreFence();
            this.label = 1;
        } while (ls2.m16239w(getF29170e()).mo928P(c1991a, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/WaveformKt.java =====
package com.wispr.p010ui.bubble.component;

import androidx.compose.animation.core.AbstractC0055b;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.component.Representation;
import com.wispr.shared.flow.FlowBubbleStyle;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p000.av3;
import p000.br6;
import p000.c81;
import p000.cr6;
import p000.dr6;
import p000.ec4;
import p000.gp0;
import p000.i13;
import p000.ic6;
import p000.lg1;
import p000.ny4;
import p000.sg4;
import p000.t05;
import p000.tj1;
import p000.ux3;
import p000.uy3;
import p000.wk0;
import p000.wu1;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\u001aO\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aE\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\rH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\rH\u0003¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006!²\u0006\u000e\u0010\u001e\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "audioLevel", "Lcom/wispr/ui/bubble/component/Representation;", "representation", "Lwk0;", "barColor", "Lcom/wispr/shared/flow/FlowBubbleStyle;", "flowBubbleStyle", "", "numBars", "startIndex", "", "WaveformComposable-hYmLsZ8", "(Lav3;FLcom/wispr/ui/bubble/component/Representation;JLcom/wispr/shared/flow/FlowBubbleStyle;IILyo0;II)V", "WaveformComposable", "WaveformViewHorizontal-fWhpE4E", "(Lav3;Lcom/wispr/ui/bubble/component/Representation;FJIILyo0;II)V", "WaveformViewHorizontal", "barMaxHeightPx", "barHeightMinInPx", "index", "", "startTimeNanos", "calculateBarHeight", "(FFFIJ)F", "WaveformHorizontalPreview", "(Lyo0;I)V", "WaveformHorizontalFrozenPreview", "smoothedAudioLevel", "updatedAudioLevel", "animatedOpacity", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WaveformKt {
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* renamed from: WaveformComposable-hYmLsZ8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22817WaveformComposablehYmLsZ8(av3 av3Var, float f, Representation representation, long j, FlowBubbleStyle flowBubbleStyle, int i, int i2, yo0 yo0Var, int i3, int i4) {
        av3 av3Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        Representation representation2;
        av3 av3Var3;
        int i9;
        int i10;
        long j2;
        t05 m11860u;
        representation.getClass();
        flowBubbleStyle.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1844956712);
        int i11 = i4 & 1;
        if (i11 != 0) {
            i5 = i3 | 6;
            av3Var2 = av3Var;
        } else if ((i3 & 6) == 0) {
            av3Var2 = av3Var;
            i5 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i3;
        } else {
            av3Var2 = av3Var;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= gp0Var.m11826c(f) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= (i3 & 512) == 0 ? gp0Var.m11832f(representation) : gp0Var.m11836h(representation) ? y13.f42929j : 128;
        }
        int i12 = i4 & 8;
        if (i12 != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= gp0Var.m11830e(j) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= (32768 & i3) == 0 ? gp0Var.m11832f(flowBubbleStyle) : gp0Var.m11836h(flowBubbleStyle) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i13 = i4 & 32;
        if (i13 != 0) {
            i5 |= 196608;
        } else if ((196608 & i3) == 0) {
            i6 = i;
            i5 |= gp0Var.m11828d(i6) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            i7 = i4 & 64;
            if (i7 == 0) {
                i5 |= 1572864;
            } else if ((1572864 & i3) == 0) {
                i8 = i2;
                i5 |= gp0Var.m11828d(i8) ? 1048576 : 524288;
                if (gp0Var.m11817V(i5 & 1, (i5 & 599187) != 599186)) {
                    av3Var3 = i11 != 0 ? xu3.f42743d : av3Var2;
                    long j3 = i12 != 0 ? wk0.f41513f : j;
                    i9 = i13 != 0 ? 10 : i6;
                    i10 = i7 != 0 ? 0 : i8;
                    if (!flowBubbleStyle.equals(FlowBubbleStyle.MaterialG3Style.INSTANCE)) {
                        throw xp5.m20986r(-818084290, gp0Var, false);
                    }
                    gp0Var.m11831e0(409255950);
                    int i14 = i5 >> 3;
                    int i15 = (i5 & 14) | (i14 & 112) | ((i5 << 3) & 896) | (i5 & 7168) | (57344 & i14) | (i14 & 458752);
                    j2 = j3;
                    representation2 = representation;
                    m22818WaveformViewHorizontalfWhpE4E(av3Var3, representation2, f, j2, i9, i10, gp0Var, i15, 0);
                    gp0Var.m11854q(false);
                } else {
                    representation2 = representation;
                    gp0Var.m11820Y();
                    av3Var3 = av3Var2;
                    i9 = i6;
                    i10 = i8;
                    j2 = j;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    br6 br6Var = new br6();
                    br6Var.f8072d = av3Var3;
                    br6Var.f8073e = f;
                    br6Var.f8074i = representation2;
                    br6Var.f8075v = j2;
                    br6Var.f8076w = flowBubbleStyle;
                    br6Var.f8068A = i9;
                    br6Var.f8069B = i10;
                    br6Var.f8070L = i3;
                    br6Var.f8071M = i4;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = br6Var;
                    return;
                }
                return;
            }
            i8 = i2;
            if (gp0Var.m11817V(i5 & 1, (i5 & 599187) != 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        i6 = i;
        i7 = i4 & 64;
        if (i7 == 0) {
        }
        i8 = i2;
        if (gp0Var.m11817V(i5 & 1, (i5 & 599187) != 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WaveformComposable_hYmLsZ8$lambda$0(av3 av3Var, float f, Representation representation, long j, FlowBubbleStyle flowBubbleStyle, int i, int i2, int i3, int i4, yo0 yo0Var, int i5) {
        m22817WaveformComposablehYmLsZ8(av3Var, f, representation, j, flowBubbleStyle, i, i2, yo0Var, ec4.m9957S(i3 | 1), i4);
        return Unit.f27308a;
    }

    private static final void WaveformHorizontalFrozenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1726415635);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22818WaveformViewHorizontalfWhpE4E(null, Representation.FrozenTranscription.INSTANCE, 0.5f, wk0.f41513f, 0, 0, gp0Var, 3504, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(22);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WaveformHorizontalFrozenPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WaveformHorizontalFrozenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WaveformHorizontalPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1353134739);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22818WaveformViewHorizontalfWhpE4E(null, Representation.Dictation.INSTANCE, 0.5f, wk0.f41513f, 0, 0, gp0Var, 3504, 49);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(23);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WaveformHorizontalPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WaveformHorizontalPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* renamed from: WaveformViewHorizontal-fWhpE4E, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22818WaveformViewHorizontalfWhpE4E(av3 av3Var, Representation representation, float f, long j, int i, int i2, yo0 yo0Var, int i3, int i4) {
        av3 av3Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        av3 av3Var3;
        gp0 gp0Var;
        t05 m11860u;
        uy3 uy3Var;
        float f2;
        zt5 zt5Var;
        Unit unit;
        Object obj;
        int i10;
        float f3;
        uy3 uy3Var2;
        float f4;
        float f5;
        gp0 gp0Var2;
        int i11;
        int i12;
        Object obj2;
        long j2 = j;
        representation.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(1826284025);
        int i13 = i4 & 1;
        if (i13 != 0) {
            i5 = i3 | 6;
            av3Var2 = av3Var;
        } else if ((i3 & 6) == 0) {
            av3Var2 = av3Var;
            i5 = (gp0Var3.m11832f(av3Var2) ? 4 : 2) | i3;
        } else {
            av3Var2 = av3Var;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= (i3 & 64) == 0 ? gp0Var3.m11832f(representation) : gp0Var3.m11836h(representation) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= gp0Var3.m11826c(f) ? y13.f42929j : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= gp0Var3.m11830e(j2) ? 2048 : 1024;
        }
        int i14 = i4 & 16;
        if (i14 != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i6 = i;
            i5 |= gp0Var3.m11828d(i6) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i7 = i4 & 32;
            if (i7 == 0) {
                i5 |= 196608;
                i8 = i2;
            } else {
                i8 = i2;
                if ((i3 & 196608) == 0) {
                    i5 |= gp0Var3.m11828d(i8) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                }
            }
            i9 = i5;
            if (gp0Var3.m11817V(i9 & 1, (i5 & 74899) == 74898)) {
                gp0 gp0Var4 = gp0Var3;
                gp0Var4.m11820Y();
                av3Var3 = av3Var2;
                gp0Var = gp0Var4;
            } else {
                av3Var3 = i13 != 0 ? xu3.f42743d : av3Var2;
                int i15 = i14 != 0 ? 10 : i6;
                if (i7 != 0) {
                    i8 = 0;
                }
                c81 c81Var = (c81) gp0Var3.m11840j(AbstractC0421m.f4870h);
                float mo571k0 = c81Var.mo571k0(3.0f);
                float mo571k02 = c81Var.mo571k0(4.0f);
                int i16 = i15;
                float f6 = mo571k0 + mo571k02;
                float mo571k03 = c81Var.mo571k0(3.0f);
                float mo571k04 = c81Var.mo571k0(32.0f);
                Object m11815Q = gp0Var3.m11815Q();
                Object obj3 = xo0.f42596a;
                if (m11815Q == obj3) {
                    m11815Q = new sg4(0.0f);
                    gp0Var3.m11851o0(m11815Q);
                }
                ux3 ux3Var = (ux3) m11815Q;
                Object m11815Q2 = gp0Var3.m11815Q();
                if (m11815Q2 == obj3) {
                    m11815Q2 = Long.valueOf(System.nanoTime());
                    gp0Var3.m11851o0(m11815Q2);
                }
                long longValue = ((Number) m11815Q2).longValue();
                uy3 m989k = AbstractC0302h.m989k(Float.valueOf(f), gp0Var3);
                Object m11815Q3 = gp0Var3.m11815Q();
                if (m11815Q3 == obj3) {
                    uy3Var = m989k;
                    ArrayList arrayList = new ArrayList(10);
                    f2 = mo571k02;
                    int i17 = 0;
                    for (int i18 = 10; i17 < i18; i18 = 10) {
                        arrayList.add(Float.valueOf(mo571k03));
                        i17++;
                    }
                    m11815Q3 = AbstractC0302h.m985g(arrayList);
                    gp0Var3.m11851o0(m11815Q3);
                } else {
                    uy3Var = m989k;
                    f2 = mo571k02;
                }
                uy3 uy3Var3 = (uy3) m11815Q3;
                int i19 = i9 & 112;
                boolean z = i19 == 32 || ((i9 & 64) != 0 && gp0Var3.m11836h(representation));
                Object m11815Q4 = gp0Var3.m11815Q();
                if (z || m11815Q4 == obj3) {
                    m11815Q4 = new WaveformKt$WaveformViewHorizontal$1$1(representation, null);
                    gp0Var3.m11851o0(m11815Q4);
                }
                tj1.m19490d(gp0Var3, representation, (Function2) m11815Q4);
                int i20 = i8;
                uy3 uy3Var4 = uy3Var;
                zt5 m398b = AbstractC0055b.m398b((!representation.equals(Representation.Dictation.INSTANCE) && representation.equals(Representation.Transcription.INSTANCE)) ? 0.33f : 1.0f, null, "opacity", gp0Var3, 3072, 22);
                Unit unit2 = Unit.f27308a;
                boolean m11832f = gp0Var3.m11832f(uy3Var4) | (i19 == 32 || ((i9 & 64) != 0 && gp0Var3.m11836h(representation))) | gp0Var3.m11826c(mo571k04) | gp0Var3.m11826c(mo571k03);
                Object m11815Q5 = gp0Var3.m11815Q();
                if (m11832f || m11815Q5 == obj3) {
                    gp0 gp0Var5 = gp0Var3;
                    zt5Var = m398b;
                    unit = unit2;
                    obj = obj3;
                    i10 = i9;
                    f3 = f2;
                    uy3Var2 = uy3Var3;
                    f4 = mo571k0;
                    f5 = mo571k03;
                    Object waveformKt$WaveformViewHorizontal$2$1 = new WaveformKt$WaveformViewHorizontal$2$1(representation, uy3Var2, uy3Var4, ux3Var, mo571k04, f5, longValue, null);
                    gp0Var5.m11851o0(waveformKt$WaveformViewHorizontal$2$1);
                    m11815Q5 = waveformKt$WaveformViewHorizontal$2$1;
                    gp0Var2 = gp0Var5;
                } else {
                    f5 = mo571k03;
                    zt5Var = m398b;
                    gp0Var2 = gp0Var3;
                    unit = unit2;
                    obj = obj3;
                    i10 = i9;
                    f3 = f2;
                    uy3Var2 = uy3Var3;
                    f4 = mo571k0;
                }
                tj1.m19490d(gp0Var2, unit, (Function2) m11815Q5);
                av3 m624c = AbstractC0119b.m624c(AbstractC0119b.m640s(av3Var3, ((i16 - 1) * 4) + (i16 * 3)), 1.0f);
                int i21 = i10;
                boolean m11826c = ((57344 & i21) == 16384) | gp0Var2.m11826c(f4) | gp0Var2.m11826c(f3) | ((458752 & i21) == 131072) | (i19 == 32 || ((i21 & 64) != 0 && gp0Var2.m11836h(representation))) | gp0Var2.m11826c(f5) | gp0Var2.m11826c(f6);
                boolean z2 = (i21 & 7168) == 2048;
                zt5 zt5Var2 = zt5Var;
                boolean m11832f2 = m11826c | z2 | gp0Var2.m11832f(zt5Var2);
                Object m11815Q6 = gp0Var2.m11815Q();
                if (m11832f2 || m11815Q6 == obj) {
                    cr6 cr6Var = new cr6();
                    i11 = i16;
                    cr6Var.f15281d = i11;
                    cr6Var.f15282e = f4;
                    cr6Var.f15283i = f3;
                    i12 = i20;
                    cr6Var.f15284v = i12;
                    cr6Var.f15285w = representation;
                    cr6Var.f15276A = uy3Var2;
                    cr6Var.f15277B = f5;
                    cr6Var.f15278L = f6;
                    j2 = j;
                    cr6Var.f15279M = j2;
                    cr6Var.f15280N = zt5Var2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(cr6Var);
                    obj2 = cr6Var;
                } else {
                    i11 = i16;
                    j2 = j;
                    i12 = i20;
                    obj2 = m11815Q6;
                }
                i13.m12508b(m624c, (Function1) obj2, gp0Var2, 0);
                i6 = i11;
                i8 = i12;
                gp0Var = gp0Var2;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                dr6 dr6Var = new dr6();
                dr6Var.f16248d = av3Var3;
                dr6Var.f16249e = representation;
                dr6Var.f16250i = f;
                dr6Var.f16251v = j2;
                dr6Var.f16252w = i6;
                dr6Var.f16245A = i8;
                dr6Var.f16246B = i3;
                dr6Var.f16247L = i4;
                VarHandle.storeStoreFence();
                m11860u.f38135d = dr6Var;
                return;
            }
            return;
        }
        i6 = i;
        i7 = i4 & 32;
        if (i7 == 0) {
        }
        i9 = i5;
        if (gp0Var3.m11817V(i9 & 1, (i5 & 74899) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final float WaveformViewHorizontal_fWhpE4E$lambda$11(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WaveformViewHorizontal_fWhpE4E$lambda$13$0(int i, float f, float f2, int i2, Representation representation, uy3 uy3Var, float f3, float f4, long j, zt5 zt5Var, lg1 lg1Var) {
        List<Float> frozenHeights;
        Float f5;
        float floatValue;
        lg1Var.getClass();
        float intBitsToFloat = (Float.intBitsToFloat((int) (lg1Var.mo12038b() >> 32)) - (((i - 1) * f2) + (i * f))) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (lg1Var.mo12038b() & 4294967295L));
        int i3 = i2 + i;
        for (int i4 = i2; i4 < i3; i4++) {
            if (Intrinsics.m14858c(representation, Representation.Dictation.INSTANCE)) {
                Float f6 = (Float) CollectionsKt.m14759P(i4, (List) uy3Var.getValue());
                if (f6 != null) {
                    floatValue = f6.floatValue();
                }
                floatValue = f3;
            } else {
                if (Intrinsics.m14858c(representation, Representation.FrozenTranscription.INSTANCE) && (frozenHeights = WaveformState.INSTANCE.getFrozenHeights()) != null && (f5 = (Float) CollectionsKt.m14759P(i4, frozenHeights)) != null) {
                    floatValue = f5.floatValue();
                }
                floatValue = f3;
            }
            if (floatValue > intBitsToFloat2) {
                floatValue = intBitsToFloat2;
            }
            long floatToRawIntBits = (Float.floatToRawIntBits(((i4 - i2) * f4) + intBitsToFloat) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (lg1Var.mo12038b() & 4294967295L)) - floatValue) / 2.0f) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(floatValue) & 4294967295L);
            float f7 = f / 2.0f;
            lg1Var.mo12043i0(j, (r24 & 2) != 0 ? 0L : floatToRawIntBits, floatToRawIntBits2, (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), (r24 & 16) != 0 ? wu1.f41774a : null, (r24 & 32) != 0 ? 1.0f : WaveformViewHorizontal_fWhpE4E$lambda$11(zt5Var));
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WaveformViewHorizontal_fWhpE4E$lambda$14(av3 av3Var, Representation representation, float f, long j, int i, int i2, int i3, int i4, yo0 yo0Var, int i5) {
        m22818WaveformViewHorizontalfWhpE4E(av3Var, representation, f, j, i, i2, yo0Var, ec4.m9957S(i3 | 1), i4);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float WaveformViewHorizontal_fWhpE4E$lambda$5(ux3 ux3Var) {
        return ((sg4) ux3Var).m19037k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WaveformViewHorizontal_fWhpE4E$lambda$6(ux3 ux3Var, float f) {
        ((sg4) ux3Var).m19038l(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float WaveformViewHorizontal_fWhpE4E$lambda$8(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float calculateBarHeight(float f, float f2, float f3, int i, long j) {
        double nanoTime = ((i * 0.1d) + ((System.nanoTime() - j) / 1.0E9d)) % 1.0d;
        if (nanoTime != 0.0d && Math.signum(nanoTime) != Math.signum(1.0d)) {
            nanoTime += 1.0d;
        }
        double d = nanoTime / 1.0d;
        Constants constants = Constants.INSTANCE;
        float floatValue = ((Number) ((Pair) CollectionsKt.m14764U(constants.getKeyframes())).f27294e).floatValue();
        int size = constants.getKeyframes().size() - 1;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            Constants constants2 = Constants.INSTANCE;
            Pair<Double, Float> pair = constants2.getKeyframes().get(i2);
            double doubleValue = ((Number) pair.f27293d).doubleValue();
            float floatValue2 = ((Number) pair.f27294e).floatValue();
            i2++;
            Pair<Double, Float> pair2 = constants2.getKeyframes().get(i2);
            double doubleValue2 = ((Number) pair2.f27293d).doubleValue();
            float floatValue3 = ((Number) pair2.f27294e).floatValue();
            if (d >= doubleValue && d < doubleValue2) {
                floatValue = ((floatValue3 - floatValue2) * ((float) ((d - doubleValue) / (doubleValue2 - doubleValue)))) + floatValue2;
                break;
            }
        }
        Constants constants3 = Constants.INSTANCE;
        float[] barScales = constants3.getBarScales();
        constants3.getBarScales().getClass();
        return Math.max(f3, Math.max(f3, floatValue * barScales[ny4.m17294f(i, 0, r2.length - 1)] * f2) * f);
    }
}

// ===== FILE: com/wispr/p010ui/bubble/component/WaveformState.java =====
package com.wispr.p010ui.bubble.component;

import java.util.List;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0006\u0010\u000b\u001a\u00020\bR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/bubble/component/WaveformState;", "", "<init>", "()V", "frozenBarHeights", "", "", "setFrozenHeights", "", "heights", "getFrozenHeights", "clearFrozenHeights", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WaveformState {
    public static final int $stable = 0;
    public static final WaveformState INSTANCE = new WaveformState();
    private static volatile List<Float> frozenBarHeights;

    private WaveformState() {
    }

    public final void clearFrozenHeights() {
        frozenBarHeights = null;
    }

    public final List<Float> getFrozenHeights() {
        return frozenBarHeights;
    }

    public final void setFrozenHeights(List<Float> heights) {
        heights.getClass();
        frozenBarHeights = heights;
    }
}
