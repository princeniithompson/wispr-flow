
// ===== FILE: com/wispr/p010ui/payment/monetization/ComposableSingletons$DrawerPlanSectionKt.java =====
package com.wispr.p010ui.payment.monetization;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.p010ui.payment.monetization.DrawerPlanUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$DrawerPlanSectionKt {
    public static final ComposableSingletons$DrawerPlanSectionKt INSTANCE = new ComposableSingletons$DrawerPlanSectionKt();
    private static Function2<yo0, Integer, Unit> lambda$508495028 = new C0303a(false, 508495028, new xn0(7));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_508495028$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            DrawerPlanSectionKt.DrawerPlanPreview(new DrawerPlanUiState.Usage(1250, DrawerPlanUiState.UsageBand.SoftLimit), gp0Var, DrawerPlanUiState.Usage.$stable);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$508495028$ui() {
        return lambda$508495028;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/DrawerPlanSectionKt.java =====
package com.wispr.p010ui.payment.monetization;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.p001ui.platform.AbstractC0425q;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import androidx.compose.p001ui.unit.LayoutDirection;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.auth.workos.WorkOsSessionDelegate;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.LinkTextKt;
import com.wispr.design.components.ShimmerPlaceholderKt;
import com.wispr.design.components.UsageProgressBarKt;
import com.wispr.nano.NanoColorsKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.payment.monetization.DrawerPlanUiState;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.wordlimit.WeeklyWordLimits;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2266e4;
import p000.C3707t6;
import p000.C3724tn;
import p000.av3;
import p000.b10;
import p000.b22;
import p000.c86;
import p000.e95;
import p000.ec4;
import p000.f35;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.lg5;
import p000.ls2;
import p000.ly0;
import p000.mp6;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.qc4;
import p000.ql0;
import p000.qy0;
import p000.ra0;
import p000.ra7;
import p000.rg5;
import p000.t05;
import p000.tf6;
import p000.u10;
import p000.uh3;
import p000.uy0;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.xe4;
import p000.xg1;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.xy1;
import p000.y13;
import p000.yg1;
import p000.yo0;
import p000.yy1;
import p000.zg1;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\u000e\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0000H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u001b\u0010\u0016\u001a\u000f\u0010\u001c\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u001c\u0010\u0016\u001a\u000f\u0010\u001d\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u001d\u0010\u0016\u001a\u000f\u0010\u001e\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u001e\u0010\u0016\u001a\u000f\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u001f\u0010\u0016\u001a\u000f\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0004\b \u0010\u0016\u001a\u000f\u0010!\u001a\u00020\u0001H\u0003¢\u0006\u0004\b!\u0010\u0016\u001a\u000f\u0010\"\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\"\u0010\u0016\u001a\u000f\u0010#\u001a\u00020\u0001H\u0003¢\u0006\u0004\b#\u0010\u0016\u001a\u000f\u0010$\u001a\u00020\u0001H\u0003¢\u0006\u0004\b$\u0010\u0016\"\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'\"\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00102\u001a\u00020/8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00103¨\u0006=²\u0006\f\u00105\u001a\u0002048\nX\u008a\u0084\u0002²\u0006\u000e\u00107\u001a\u0004\u0018\u0001068\nX\u008a\u0084\u0002²\u0006\f\u00109\u001a\u0002088\nX\u008a\u0084\u0002²\u0006\u000e\u0010:\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlin/Function0;", "", "onUpgradeClick", "", "isDrawerVisible", "Lav3;", "modifier", "DrawerPlanSection", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "state", "", "softLimit", "onUpgradeNowClick", "DrawerPlanContent", "(Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "wordsUsed", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$UsageBand;", "band", "DrawerUsage", "(IILcom/wispr/ui/payment/monetization/DrawerPlanUiState$UsageBand;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "DrawerUsageUnavailable", "(Lyo0;I)V", "DrawerUsageShimmer", "(Lkotlin/jvm/functions/Function0;Lyo0;I)V", "DrawerPlanPreview", "(Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;Lyo0;I)V", "DrawerPlanUnderLimitPreview", "DrawerPlanWarningPreview", "DrawerPlanAtLimitPreview", "DrawerPlanHardCappedPreview", "DrawerPlanLoadingPreview", "DrawerPlanUnavailablePreview", "DrawerPlanAtLimitLargeFontPreview", "DrawerPlanUnavailableLargeFontPreview", "DrawerPlanLoadingLargeFontPreview", "DrawerPlanAtLimitRtlPreview", "Lc86;", "usageLabelStyle", "Lc86;", "atLimitLabelStyle", "Lwk0;", "AtLimitBarFill", "J", "Le95;", "BarShimmerShape", "Le95;", "", "EmptyProgress", "Lkotlin/jvm/functions/Function0;", "LabelShimmerWidthFraction", "F", "Lcom/wispr/payment/repository/PlanState;", "planState", "Lcom/wispr/payment/subscription/StoreEntitlement;", "entitlement", "Lcom/wispr/payment/wordlimit/WordLimitState;", "wordLimitState", "rawWordsUsed", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "weeklyWordLimits", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class DrawerPlanSectionKt {
    private static final long AtLimitBarFill;
    private static final e95 BarShimmerShape;
    private static final Function0<Float> EmptyProgress;
    private static final float LabelShimmerWidthFraction = 0.7f;
    private static final c86 atLimitLabelStyle;
    private static final c86 usageLabelStyle;

    static {
        c86 m2902a = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getM3Gray(), AtLimitBarFill, b22.f7394N, null, AtLimitBarFill, AtLimitBarFill, null, 16777210);
        usageLabelStyle = m2902a;
        atLimitLabelStyle = c86.m2902a(m2902a, NanoColorsKt.getRed600(), AtLimitBarFill, null, null, AtLimitBarFill, AtLimitBarFill, null, 16777214);
        AtLimitBarFill = NanoColorsKt.getRed500();
        BarShimmerShape = f95.m10457b(DpSize.INSTANCE.m22717getXxSmallD9Ej5fM());
        EmptyProgress = new qy0(22);
    }

    private static final void DrawerPlanAtLimitLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1509381172);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(new DrawerPlanUiState.Usage(WorkOsSessionDelegate.f12623z, DrawerPlanUiState.UsageBand.SoftLimit), gp0Var, DrawerPlanUiState.Usage.$stable);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(13);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanAtLimitLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanAtLimitLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanAtLimitPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(896444286);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(new DrawerPlanUiState.Usage(1250, DrawerPlanUiState.UsageBand.SoftLimit), gp0Var, DrawerPlanUiState.Usage.$stable);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(16);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanAtLimitPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanAtLimitPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanAtLimitRtlPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1713647604);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            nx3.m17255f(AbstractC0421m.f4876n.mo16702a(LayoutDirection.f5170e), ComposableSingletons$DrawerPlanSectionKt.INSTANCE.getLambda$508495028$ui(), gp0Var, 56);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(19);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanAtLimitRtlPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanAtLimitRtlPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DrawerPlanContent(DrawerPlanUiState drawerPlanUiState, int i, Function0<Boolean> function0, Function0<Unit> function02, av3 av3Var, yo0 yo0Var, int i2, int i3) {
        int i4;
        av3 av3Var2;
        av3 av3Var3;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-883213918);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? gp0Var.m11832f(drawerPlanUiState) : gp0Var.m11836h(drawerPlanUiState) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gp0Var.m11836h(function02) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            av3Var2 = av3Var;
            i4 |= gp0Var.m11832f(av3Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            int i6 = 0;
            if (gp0Var.m11817V(i4 & 1, (i4 & 9363) == 9362)) {
                gp0Var.m11820Y();
                av3Var3 = av3Var2;
            } else {
                av3Var3 = i5 != 0 ? xu3.f42743d : av3Var2;
                av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(av3Var3, 1.0f), 0.0f, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 1);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18209S);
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
                if (Intrinsics.m14858c(drawerPlanUiState, DrawerPlanUiState.Loading.INSTANCE)) {
                    gp0Var.m11831e0(1126135437);
                    DrawerUsageShimmer(function0, gp0Var, (i4 >> 6) & 14);
                    gp0Var.m11854q(false);
                } else if (Intrinsics.m14858c(drawerPlanUiState, DrawerPlanUiState.Unavailable.INSTANCE)) {
                    gp0Var.m11831e0(1126138576);
                    DrawerUsageUnavailable(gp0Var, 0);
                    gp0Var.m11854q(false);
                } else {
                    if (!(drawerPlanUiState instanceof DrawerPlanUiState.Usage)) {
                        throw xp5.m20986r(1126134024, gp0Var, false);
                    }
                    gp0Var.m11831e0(1126140896);
                    DrawerPlanUiState.Usage usage = (DrawerPlanUiState.Usage) drawerPlanUiState;
                    DrawerUsage(usage.getWordsUsed(), i, usage.getBand(), function02, gp0Var, i4 & 7280);
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(true);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                xg1 xg1Var = new xg1(i6);
                xg1Var.f42318A = drawerPlanUiState;
                xg1Var.f42323i = i;
                xg1Var.f42319B = function0;
                xg1Var.f42320L = function02;
                xg1Var.f42322e = av3Var3;
                xg1Var.f42324v = i2;
                xg1Var.f42325w = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = xg1Var;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        int i62 = 0;
        if (gp0Var.m11817V(i4 & 1, (i4 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanContent$lambda$1(DrawerPlanUiState drawerPlanUiState, int i, Function0 function0, Function0 function02, av3 av3Var, int i2, int i3, yo0 yo0Var, int i4) {
        DrawerPlanContent(drawerPlanUiState, i, function0, function02, av3Var, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void DrawerPlanHardCappedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2092114194);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(new DrawerPlanUiState.Usage(1500, DrawerPlanUiState.UsageBand.HardCap), gp0Var, DrawerPlanUiState.Usage.$stable);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(18);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanHardCappedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanHardCappedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanLoadingLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(287895336);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(DrawerPlanUiState.Loading.INSTANCE, gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(14);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanLoadingLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanLoadingLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-518444534);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(DrawerPlanUiState.Loading.INSTANCE, gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(21);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanLoadingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DrawerPlanPreview(DrawerPlanUiState drawerPlanUiState, yo0 yo0Var, int i) {
        int i2;
        DrawerPlanUiState drawerPlanUiState2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-421392541);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(drawerPlanUiState) : gp0Var.m11836h(drawerPlanUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            int soft = WeeklyWordLimits.INSTANCE.getDEFAULT().getSoft();
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qy0(23);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new qy0(24);
                gp0Var.m11851o0(m11815Q2);
            }
            drawerPlanUiState2 = drawerPlanUiState;
            DrawerPlanContent(drawerPlanUiState2, soft, function0, (Function0) m11815Q2, null, gp0Var, (i2 & 14) | 3456, 16);
        } else {
            drawerPlanUiState2 = drawerPlanUiState;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(3);
            c3707t6.f38298i = drawerPlanUiState2;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DrawerPlanPreview$lambda$0$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanPreview$lambda$2(DrawerPlanUiState drawerPlanUiState, int i, yo0 yo0Var, int i2) {
        DrawerPlanPreview(drawerPlanUiState, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DrawerPlanSection(Function0<Unit> function0, Function0<Boolean> function02, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        av3 av3Var3;
        gp0 gp0Var;
        t05 m11860u;
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(534961716);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? y13.f42929j : 128;
            int i5 = 1;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 147) == 146)) {
                gp0 gp0Var3 = gp0Var2;
                gp0Var3.m11820Y();
                av3Var3 = av3Var2;
                gp0Var = gp0Var3;
            } else {
                av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
                if (((Boolean) gp0Var2.m11840j(AbstractC0425q.f4909a)).booleanValue()) {
                    t05 m11860u2 = gp0Var2.m11860u();
                    if (m11860u2 != null) {
                        C2266e4 c2266e4 = new C2266e4(i5);
                        c2266e4.f16565e = function0;
                        c2266e4.f16566i = function02;
                        c2266e4.f16567v = av3Var3;
                        c2266e4.f16568w = i;
                        c2266e4.f16563A = i2;
                        VarHandle.storeStoreFence();
                        m11860u2.f38135d = c2266e4;
                        return;
                    }
                    return;
                }
                mp6 m19815a = uh3.m19815a(gp0Var2);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                gp0 gp0Var4 = gp0Var2;
                MonetizationViewModel monetizationViewModel = (MonetizationViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(MonetizationViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var2), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var2);
                uy3 m1665b = AbstractC0498a.m1665b(monetizationViewModel.getPlanState(), gp0Var4, 0);
                uy3 m1665b2 = AbstractC0498a.m1665b(monetizationViewModel.getStoreEntitlement(), gp0Var4, 0);
                uy3 m1665b3 = AbstractC0498a.m1665b(monetizationViewModel.getWordLimitState(), gp0Var4, 0);
                uy3 m1665b4 = AbstractC0498a.m1665b(monetizationViewModel.getWordsUsed(), gp0Var4, 0);
                uy3 m1665b5 = AbstractC0498a.m1665b(monetizationViewModel.getWeeklyWordLimits(), gp0Var4, 0);
                Object DrawerPlanSection$lambda$1 = DrawerPlanSection$lambda$1(m1665b);
                Object DrawerPlanSection$lambda$2 = DrawerPlanSection$lambda$2(m1665b2);
                Object DrawerPlanSection$lambda$3 = DrawerPlanSection$lambda$3(m1665b3);
                int i6 = i3;
                boolean m11832f = gp0Var4.m11832f(DrawerPlanSection$lambda$4(m1665b4)) | gp0Var4.m11832f(DrawerPlanSection$lambda$3) | gp0Var4.m11832f(DrawerPlanSection$lambda$2) | gp0Var4.m11832f(DrawerPlanSection$lambda$1);
                Object m11815Q = gp0Var4.m11815Q();
                Object obj = xo0.f42596a;
                if (m11832f || m11815Q == obj) {
                    m11815Q = DrawerPlanUiState.INSTANCE.from(DrawerPlanSection$lambda$1(m1665b), DrawerPlanSection$lambda$2(m1665b2), DrawerPlanSection$lambda$3(m1665b3), DrawerPlanSection$lambda$4(m1665b4));
                    gp0Var4.m11851o0(m11815Q);
                }
                DrawerPlanUiState drawerPlanUiState = (DrawerPlanUiState) m11815Q;
                if (drawerPlanUiState == null) {
                    t05 m11860u3 = gp0Var4.m11860u();
                    if (m11860u3 != null) {
                        C2266e4 c2266e42 = new C2266e4(2);
                        c2266e42.f16565e = function0;
                        c2266e42.f16566i = function02;
                        c2266e42.f16567v = av3Var3;
                        c2266e42.f16568w = i;
                        c2266e42.f16563A = i2;
                        VarHandle.storeStoreFence();
                        m11860u3.f38135d = c2266e42;
                        return;
                    }
                    return;
                }
                boolean m11832f2 = gp0Var4.m11832f(monetizationViewModel) | ((i6 & 14) == 4);
                Object m11815Q2 = gp0Var4.m11815Q();
                Object obj2 = m11815Q2;
                if (m11832f2 || m11815Q2 == obj) {
                    ly0 ly0Var = new ly0(1);
                    ly0Var.f30652e = monetizationViewModel;
                    ly0Var.f30653i = function0;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(ly0Var);
                    obj2 = ly0Var;
                }
                DrawerPlanContent(drawerPlanUiState, DrawerPlanSection$lambda$5(m1665b5).getLimits().getSoft(), function02, (Function0) obj2, av3Var3, gp0Var4, (57344 & (i6 << 6)) | ((i6 << 3) & 896), 0);
                gp0Var = gp0Var4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2266e4 c2266e43 = new C2266e4(3);
                c2266e43.f16565e = function0;
                c2266e43.f16566i = function02;
                c2266e43.f16567v = av3Var3;
                c2266e43.f16568w = i;
                c2266e43.f16563A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2266e43;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        int i52 = 1;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanSection$lambda$0(Function0 function0, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        DrawerPlanSection(function0, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final PlanState DrawerPlanSection$lambda$1(zt5 zt5Var) {
        return (PlanState) zt5Var.getValue();
    }

    private static final StoreEntitlement DrawerPlanSection$lambda$2(zt5 zt5Var) {
        return (StoreEntitlement) zt5Var.getValue();
    }

    private static final WordLimitState DrawerPlanSection$lambda$3(zt5 zt5Var) {
        return (WordLimitState) zt5Var.getValue();
    }

    private static final Integer DrawerPlanSection$lambda$4(zt5 zt5Var) {
        return (Integer) zt5Var.getValue();
    }

    private static final WeeklyWordLimitsSnapshot DrawerPlanSection$lambda$5(zt5 zt5Var) {
        return (WeeklyWordLimitsSnapshot) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanSection$lambda$7(Function0 function0, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        DrawerPlanSection(function0, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanSection$lambda$8$0(MonetizationViewModel monetizationViewModel, Function0 function0) {
        monetizationViewModel.onUpgradeEntryTapped(MonetizationViewModel.CTA_UPGRADE_NOW, MonetizationViewModel.ENTRY_DRAWER);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanSection$lambda$9(Function0 function0, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        DrawerPlanSection(function0, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void DrawerPlanUnavailableLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2018591548);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(DrawerPlanUiState.Unavailable.INSTANCE, gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(22);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanUnavailableLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanUnavailableLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanUnavailablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1237176458);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(DrawerPlanUiState.Unavailable.INSTANCE, gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(17);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanUnavailablePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanUnavailablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanUnderLimitPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1121525805);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(new DrawerPlanUiState.Usage(200, DrawerPlanUiState.UsageBand.Free), gp0Var, DrawerPlanUiState.Usage.$stable);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(12);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanUnderLimitPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanUnderLimitPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void DrawerPlanWarningPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1361987670);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            DrawerPlanPreview(new DrawerPlanUiState.Usage(850, DrawerPlanUiState.UsageBand.Warning), gp0Var, DrawerPlanUiState.Usage.$stable);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(15);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerPlanWarningPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        DrawerPlanWarningPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x011e, code lost:
    
        if (r4 == p000.xo0.f42596a) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DrawerUsage(int i, int i2, DrawerPlanUiState.UsageBand usageBand, Function0<Unit> function0, yo0 yo0Var, int i3) {
        int i4;
        gp0 gp0Var;
        int i5;
        boolean z;
        gp0 gp0Var2;
        Object obj;
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(963361724);
        if ((i3 & 6) == 0) {
            i4 = (gp0Var3.m11828d(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= gp0Var3.m11828d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= gp0Var3.m11828d(usageBand.ordinal()) ? y13.f42929j : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= gp0Var3.m11836h(function0) ? 2048 : 1024;
        }
        if (gp0Var3.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
            String m20884w = xe4.m20884w(gp0Var3, usageBand.getLabelRes());
            if (usageBand.getAtLimit()) {
                gp0Var3.m11831e0(537870239);
                C3724tn c3724tn = new C3724tn(3);
                c3724tn.f38727e = m20884w;
                c3724tn.f38728i = function0;
                VarHandle.storeStoreFence();
                gp0 gp0Var4 = gp0Var3;
                i5 = i4;
                ra7.m18585a(null, null, AbstractC3839wo.f41613e, null, 0, 0, i13.m12497E(39607612, c3724tn, gp0Var3), gp0Var4, 1573248, 59);
                gp0Var4.m11854q(false);
                z = false;
                gp0Var2 = gp0Var4;
            } else {
                i5 = i4;
                gp0Var3.m11831e0(538530539);
                z = false;
                h76.m12055d(m20884w, null, AtLimitBarFill, null, AtLimitBarFill, null, AtLimitBarFill, null, AtLimitBarFill, 0, false, 0, 0, null, usageLabelStyle, gp0Var3, 0, 12582912, 131070);
                gp0 gp0Var5 = gp0Var3;
                gp0Var5.m11854q(false);
                gp0Var2 = gp0Var5;
            }
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3.f42743d, gp0Var2);
            boolean z2 = ((i5 & 14) == 4 ? true : z) | ((i5 & 112) != 32 ? z : true);
            Object m11815Q = gp0Var2.m11815Q();
            if (!z2) {
                obj = m11815Q;
            }
            yg1 yg1Var = new yg1();
            yg1Var.f43378d = i;
            yg1Var.f43379e = i2;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(yg1Var);
            obj = yg1Var;
            gp0 gp0Var6 = gp0Var2;
            UsageProgressBarKt.m22756UsageProgressBareaDK9VM((Function0) obj, null, usageBand.getAtLimit() ? AtLimitBarFill : ColorKt.getVividPurple(), AtLimitBarFill, gp0Var6, 0, 10);
            gp0Var = gp0Var6;
        } else {
            gp0Var = gp0Var3;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            zg1 zg1Var = new zg1();
            zg1Var.f44447d = i;
            zg1Var.f44448e = i2;
            zg1Var.f44449i = usageBand;
            zg1Var.f44450v = function0;
            zg1Var.f44451w = i3;
            VarHandle.storeStoreFence();
            m11860u.f38135d = zg1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUsage$lambda$0(String str, Function0 function0, xy1 xy1Var, yo0 yo0Var, int i) {
        int i2;
        xy1Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(xy1Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            c86 c86Var = atLimitLabelStyle;
            u10 u10Var = g26.f18684R;
            yy1 yy1Var = (yy1) xy1Var;
            xu3 xu3Var = xu3.f42743d;
            h76.m12055d(str, yy1Var.mo17496b(xu3Var, u10Var), AtLimitBarFill, null, AtLimitBarFill, null, AtLimitBarFill, null, AtLimitBarFill, 0, false, 0, 0, null, c86Var, gp0Var, 0, 12582912, 131068);
            nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM()));
            LinkTextKt.m22745LinkTextuDo3WH8(xe4.m20884w(gp0Var, C1966R.string.drawer_upgrade_now), function0, yy1Var.mo17496b(xu3Var, u10Var), AtLimitBarFill, usageLabelStyle, gp0Var, 24576, 8);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float DrawerUsage$lambda$1$0(int i, int i2) {
        return i / i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUsage$lambda$2(int i, int i2, DrawerPlanUiState.UsageBand usageBand, Function0 function0, int i3, yo0 yo0Var, int i4) {
        DrawerUsage(i, i2, usageBand, function0, yo0Var, ec4.m9957S(i3 | 1));
        return Unit.f27308a;
    }

    private static final void DrawerUsageShimmer(Function0<Boolean> function0, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1585107089);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 0.7f);
            DpSize dpSize = DpSize.INSTANCE;
            ShimmerPlaceholderKt.ShimmerPlaceholder(AbstractC0119b.m628g(m626e, dpSize.m22712getMediumD9Ej5fM()), ThemeKt.getDefaultRoundedCornerShape(), ((Boolean) function0.invoke()).booleanValue(), gp0Var, 0, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            ShimmerPlaceholderKt.ShimmerPlaceholder(AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22707getExtraSmallD9Ej5fM()), BarShimmerShape, ((Boolean) function0.invoke()).booleanValue(), gp0Var, 48, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(i3);
            c3707t6.f38298i = function0;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUsageShimmer$lambda$0(Function0 function0, int i, yo0 yo0Var, int i2) {
        DrawerUsageShimmer(function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DrawerUsageUnavailable(yo0 yo0Var, int i) {
        gp0 gp0Var;
        Object obj;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-436362300);
        int i2 = 20;
        if (gp0Var2.m11817V(i & 1, i != 0)) {
            String m20884w = xe4.m20884w(gp0Var2, C1966R.string.drawer_word_count_unavailable_content_description);
            String m20884w2 = xe4.m20884w(gp0Var2, C1966R.string.word_limit_free_usage);
            c86 c86Var = usageLabelStyle;
            boolean m11832f = gp0Var2.m11832f(m20884w);
            Object m11815Q = gp0Var2.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            b10 b10Var = new b10(i2);
            b10Var.f7369e = m20884w;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(b10Var);
            obj = b10Var;
            xu3 xu3Var = xu3.f42743d;
            gp0Var = gp0Var2;
            h76.m12055d(m20884w2, lg5.m16097c(xu3Var, false, (Function1) obj), AtLimitBarFill, null, AtLimitBarFill, null, AtLimitBarFill, null, AtLimitBarFill, 0, false, 0, 0, null, c86Var, gp0Var, 0, 12582912, 131068);
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
            UsageProgressBarKt.m22756UsageProgressBareaDK9VM(EmptyProgress, null, AtLimitBarFill, AtLimitBarFill, gp0Var, 6, 14);
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(20);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUsageUnavailable$lambda$0$0(String str, rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1526f(str, rg5Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DrawerUsageUnavailable$lambda$1(int i, yo0 yo0Var, int i2) {
        DrawerUsageUnavailable(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EmptyProgress$lambda$0() {
        return 0.0f;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/DrawerPlanUiState.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.p010ui.C1966R;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.AbstractC3261a;
import kotlin.jvm.internal.Intrinsics;
import p000.qm1;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00062\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0003\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "", "Loading", "Unavailable", "Usage", "UsageBand", "Companion", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Loading;", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Unavailable;", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Usage;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public interface DrawerPlanUiState {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m14735d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Companion;", "", "<init>", "()V", "from", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "planState", "Lcom/wispr/payment/repository/PlanState;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "wordLimitState", "Lcom/wispr/payment/wordlimit/WordLimitState;", "rawWordsUsed", "", "(Lcom/wispr/payment/repository/PlanState;Lcom/wispr/payment/subscription/StoreEntitlement;Lcom/wispr/payment/wordlimit/WordLimitState;Ljava/lang/Integer;)Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final DrawerPlanUiState from(PlanState planState, StoreEntitlement entitlement, WordLimitState wordLimitState, Integer rawWordsUsed) {
            Pair pair;
            planState.getClass();
            wordLimitState.getClass();
            if (entitlement != null && entitlement.isProActive()) {
                return null;
            }
            if (planState instanceof PlanState.PlanLoading) {
                return Loading.INSTANCE;
            }
            if (!UpsellPolicy.INSTANCE.isEligible(planState, entitlement)) {
                return null;
            }
            if (planState instanceof PlanState.PlanError) {
                return Unavailable.INSTANCE;
            }
            if (wordLimitState instanceof WordLimitState.Warning) {
                pair = new Pair(Integer.valueOf(((WordLimitState.Warning) wordLimitState).getWordsUsed()), UsageBand.Warning);
            } else if (wordLimitState instanceof WordLimitState.Exhausted) {
                pair = new Pair(Integer.valueOf(((WordLimitState.Exhausted) wordLimitState).getWordsUsed()), UsageBand.SoftLimit);
            } else if (wordLimitState instanceof WordLimitState.HardCapped) {
                pair = new Pair(Integer.valueOf(((WordLimitState.HardCapped) wordLimitState).getWordsUsed()), UsageBand.HardCap);
            } else {
                if (!Intrinsics.m14858c(wordLimitState, WordLimitState.None.INSTANCE) && !Intrinsics.m14858c(wordLimitState, WordLimitState.Unknown.INSTANCE)) {
                    ra0.m18540d();
                    return null;
                }
                if (rawWordsUsed == null) {
                    return Loading.INSTANCE;
                }
                pair = new Pair(rawWordsUsed, UsageBand.Free);
            }
            return new Usage(((Number) pair.f27293d).intValue(), (UsageBand) pair.f27294e);
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Loading;", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Loading implements DrawerPlanUiState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return -929006730;
        }

        public String toString() {
            return "Loading";
        }
    }

    @Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Unavailable;", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Unavailable implements DrawerPlanUiState {
        public static final int $stable = 0;
        public static final Unavailable INSTANCE = new Unavailable();

        private Unavailable() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unavailable);
        }

        public int hashCode() {
            return 716817802;
        }

        public String toString() {
            return "Unavailable";
        }
    }

    @Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$Usage;", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState;", "wordsUsed", "", "band", "Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$UsageBand;", "<init>", "(ILcom/wispr/ui/payment/monetization/DrawerPlanUiState$UsageBand;)V", "getWordsUsed", "()I", "getBand", "()Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$UsageBand;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final /* data */ class Usage implements DrawerPlanUiState {
        public static final int $stable = 0;
        private final UsageBand band;
        private final int wordsUsed;

        public Usage(int i, UsageBand usageBand) {
            usageBand.getClass();
            this.wordsUsed = i;
            this.band = usageBand;
        }

        public static /* synthetic */ Usage copy$default(Usage usage, int i, UsageBand usageBand, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = usage.wordsUsed;
            }
            if ((i2 & 2) != 0) {
                usageBand = usage.band;
            }
            return usage.copy(i, usageBand);
        }

        /* renamed from: component1, reason: from getter */
        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        /* renamed from: component2, reason: from getter */
        public final UsageBand getBand() {
            return this.band;
        }

        public final Usage copy(int wordsUsed, UsageBand band) {
            band.getClass();
            return new Usage(wordsUsed, band);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Usage)) {
                return false;
            }
            Usage usage = (Usage) other;
            return this.wordsUsed == usage.wordsUsed && this.band == usage.band;
        }

        public final UsageBand getBand() {
            return this.band;
        }

        public final int getWordsUsed() {
            return this.wordsUsed;
        }

        public int hashCode() {
            return this.band.hashCode() + (Integer.hashCode(this.wordsUsed) * 31);
        }

        public String toString() {
            return "Usage(wordsUsed=" + this.wordsUsed + ", band=" + this.band + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\f\b\u0001\u0010\u0002\u001a\u00020\u0003:\u0002\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/DrawerPlanUiState$UsageBand;", "", "labelRes", "", "Landroidx/annotation/StringRes;", "atLimit", "", "<init>", "(Ljava/lang/String;IIZ)V", "getLabelRes", "()I", "getAtLimit", "()Z", PaymentRepository.DISPLAY_NAME_FREE, "Warning", "SoftLimit", "HardCap", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
    public static final class UsageBand {
        private static final /* synthetic */ qm1 $ENTRIES;
        private static final /* synthetic */ UsageBand[] $VALUES;
        private final boolean atLimit;
        private final int labelRes;
        public static final UsageBand Free = new UsageBand(PaymentRepository.DISPLAY_NAME_FREE, 0, C1966R.string.word_limit_free_usage, false);
        public static final UsageBand Warning = new UsageBand("Warning", 1, C1966R.string.word_limit_approaching, false);
        public static final UsageBand SoftLimit = new UsageBand("SoftLimit", 2, C1966R.string.word_limit_reached, true);
        public static final UsageBand HardCap = new UsageBand("HardCap", 3, C1966R.string.drawer_no_words_remaining, true);

        private static final /* synthetic */ UsageBand[] $values() {
            return new UsageBand[]{Free, Warning, SoftLimit, HardCap};
        }

        static {
            UsageBand[] $values = $values();
            $VALUES = $values;
            $ENTRIES = AbstractC3261a.m14855a($values);
        }

        private UsageBand(String str, int i, int i2, boolean z) {
            this.labelRes = i2;
            this.atLimit = z;
        }

        public static qm1 getEntries() {
            return $ENTRIES;
        }

        public static UsageBand valueOf(String str) {
            return (UsageBand) Enum.valueOf(UsageBand.class, str);
        }

        public static UsageBand[] values() {
            return (UsageBand[]) $VALUES.clone();
        }

        public final boolean getAtLimit() {
            return this.atLimit;
        }

        public final int getLabelRes() {
            return this.labelRes;
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/ExploreOutcome.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/ExploreOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "Opened", "NotEligible", "VerificationFailed", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ExploreOutcome {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ ExploreOutcome[] $VALUES;
    public static final ExploreOutcome Opened = new ExploreOutcome("Opened", 0);
    public static final ExploreOutcome NotEligible = new ExploreOutcome("NotEligible", 1);
    public static final ExploreOutcome VerificationFailed = new ExploreOutcome("VerificationFailed", 2);

    private static final /* synthetic */ ExploreOutcome[] $values() {
        return new ExploreOutcome[]{Opened, NotEligible, VerificationFailed};
    }

    static {
        ExploreOutcome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private ExploreOutcome(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static ExploreOutcome valueOf(String str) {
        return (ExploreOutcome) Enum.valueOf(ExploreOutcome.class, str);
    }

    public static ExploreOutcome[] values() {
        return (ExploreOutcome[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationImpressionLatch.java =====
package com.wispr.p010ui.payment.monetization;

import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/MonetizationImpressionLatch;", "", "<init>", "()V", "reported", "", "", "tryLatch", "", SubscriberAttributeKt.JSON_NAME_KEY, "clear", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class MonetizationImpressionLatch {
    public static final int $stable = 0;
    public static final MonetizationImpressionLatch INSTANCE = new MonetizationImpressionLatch();
    private static final Set<String> reported = new LinkedHashSet();

    private MonetizationImpressionLatch() {
    }

    public final void clear() {
        Set<String> set = reported;
        synchronized (set) {
            set.clear();
        }
    }

    public final boolean tryLatch(String key) {
        boolean add;
        key.getClass();
        Set<String> set = reported;
        synchronized (set) {
            add = set.add(key);
        }
        return add;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$autoOpenPaywall$1.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel", m19201f = "MonetizationViewModel.kt", m19202l = {216, 219}, m19203m = "autoOpenPaywall", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$autoOpenPaywall$1 extends ContinuationImpl {

    /* renamed from: d */
    public String f14779d;

    /* renamed from: e */
    public /* synthetic */ Object f14780e;

    /* renamed from: i */
    public final /* synthetic */ MonetizationViewModel f14781i;

    /* renamed from: v */
    public int f14782v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$autoOpenPaywall$1(MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(nv0Var);
        this.f14781i = monetizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14780e = obj;
        this.f14782v |= Integer.MIN_VALUE;
        return this.f14781i.autoOpenPaywall(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$autoOpenPaywall$2.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.payment.repository.PlanState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/repository/PlanState;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$autoOpenPaywall$2", m19201f = "MonetizationViewModel.kt", m19202l = {216}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$autoOpenPaywall$2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super PlanState>, Object> {

    /* renamed from: d */
    public int f14783d;

    /* renamed from: e */
    public final /* synthetic */ MonetizationViewModel f14784e;

    @Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "it", "Lcom/wispr/payment/repository/PlanState;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$autoOpenPaywall$2$1", m19201f = "MonetizationViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.payment.monetization.MonetizationViewModel$autoOpenPaywall$2$1 */
    final class C21661 extends SuspendLambda implements Function2<PlanState, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public /* synthetic */ Object f14785d;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            C21661 c21661 = new C21661(2, nv0Var);
            c21661.f14785d = obj;
            return c21661;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21661) create((PlanState) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PlanState planState = (PlanState) this.f14785d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            return Boolean.valueOf(!(planState instanceof PlanState.PlanLoading));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$autoOpenPaywall$2(MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14784e = monetizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new MonetizationViewModel$autoOpenPaywall$2(this.f14784e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MonetizationViewModel$autoOpenPaywall$2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14783d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        StateFlow<PlanState> planState = this.f14784e.getPlanState();
        C21661 c21661 = new C21661(2, null);
        this.f14783d = 1;
        Object m15477t = FlowKt.m15477t(planState, c21661, this);
        return m15477t == coroutineSingletons ? coroutineSingletons : m15477t;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$ensurePaywallOffering$1.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel", m19201f = "MonetizationViewModel.kt", m19202l = {269}, m19203m = "ensurePaywallOffering", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$ensurePaywallOffering$1 extends ContinuationImpl {

    /* renamed from: d */
    public /* synthetic */ Object f14786d;

    /* renamed from: e */
    public final /* synthetic */ MonetizationViewModel f14787e;

    /* renamed from: i */
    public int f14788i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$ensurePaywallOffering$1(MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(nv0Var);
        this.f14787e = monetizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14786d = obj;
        this.f14788i |= Integer.MIN_VALUE;
        return this.f14787e.ensurePaywallOffering(this);
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$onExplorePlanTapped$1.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$onExplorePlanTapped$1", m19201f = "MonetizationViewModel.kt", m19202l = {191}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$onExplorePlanTapped$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public MutableSharedFlow f14789d;

    /* renamed from: e */
    public int f14790e;

    /* renamed from: i */
    public final /* synthetic */ MonetizationViewModel f14791i;

    /* renamed from: v */
    public final /* synthetic */ String f14792v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$onExplorePlanTapped$1(MonetizationViewModel monetizationViewModel, String str, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14791i = monetizationViewModel;
        this.f14792v = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new MonetizationViewModel$onExplorePlanTapped$1(this.f14791i, this.f14792v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MonetizationViewModel$onExplorePlanTapped$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableSharedFlow mutableSharedFlow;
        Object openPaywallVerified;
        MutableSharedFlow mutableSharedFlow2;
        MutableStateFlow mutableStateFlow2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14790e;
        MonetizationViewModel monetizationViewModel = this.f14791i;
        try {
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                mutableSharedFlow = monetizationViewModel._exploreOutcome;
                String str = this.f14792v;
                this.f14789d = mutableSharedFlow;
                this.f14790e = 1;
                openPaywallVerified = monetizationViewModel.openPaywallVerified(str, this);
                if (openPaywallVerified == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = openPaywallVerified;
                mutableSharedFlow2 = mutableSharedFlow;
            } else {
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutableSharedFlow2 = this.f14789d;
                AbstractC3244b.m14748b(obj);
            }
            mutableSharedFlow2.mo15489b(obj);
            mutableStateFlow2 = monetizationViewModel._exploreInFlight;
            mutableStateFlow2.setValue(Boolean.FALSE);
            return Unit.f27308a;
        } catch (Throwable th) {
            mutableStateFlow = monetizationViewModel._exploreInFlight;
            mutableStateFlow.setValue(Boolean.FALSE);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$openPaywallVerified$1.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.nv0;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 560)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel", m19201f = "MonetizationViewModel.kt", m19202l = {239}, m19203m = "openPaywallVerified", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$openPaywallVerified$1 extends ContinuationImpl {

    /* renamed from: d */
    public String f14793d;

    /* renamed from: e */
    public /* synthetic */ Object f14794e;

    /* renamed from: i */
    public final /* synthetic */ MonetizationViewModel f14795i;

    /* renamed from: v */
    public int f14796v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$openPaywallVerified$1(MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(nv0Var);
        this.f14795i = monetizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object openPaywallVerified;
        this.f14794e = obj;
        this.f14796v |= Integer.MIN_VALUE;
        openPaywallVerified = this.f14795i.openPaywallVerified(null, this);
        return openPaywallVerified;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$openPaywallVerified$fresh$1.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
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

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/repository/PlanState$PlanLoaded;", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$openPaywallVerified$fresh$1", m19201f = "MonetizationViewModel.kt", m19202l = {239}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$openPaywallVerified$fresh$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super PlanState.PlanLoaded>, Object> {

    /* renamed from: d */
    public int f14797d;

    /* renamed from: e */
    public final /* synthetic */ MonetizationViewModel f14798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$openPaywallVerified$fresh$1(MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14798e = monetizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new MonetizationViewModel$openPaywallVerified$fresh$1(this.f14798e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MonetizationViewModel$openPaywallVerified$fresh$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PaymentRepository paymentRepository;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14797d;
        if (i != 0) {
            if (i == 1) {
                AbstractC3244b.m14748b(obj);
                return obj;
            }
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        paymentRepository = this.f14798e.paymentRepository;
        this.f14797d = 1;
        Object fetchLabelResolvedPlanLoaded = paymentRepository.fetchLabelResolvedPlanLoaded(this);
        return fetchLabelResolvedPlanLoaded == coroutineSingletons ? coroutineSingletons : fetchLabelResolvedPlanLoaded;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$upsellEligible$1.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, m14736d2 = {"<anonymous>", "", CustomerIoInteractor.TRAIT_PLAN, "Lcom/wispr/payment/repository/PlanState;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$upsellEligible$1", m19201f = "MonetizationViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$upsellEligible$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ PlanState f14799d;

    /* renamed from: e */
    public /* synthetic */ StoreEntitlement f14800e;

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MonetizationViewModel$upsellEligible$1 monetizationViewModel$upsellEligible$1 = new MonetizationViewModel$upsellEligible$1(3, (nv0) obj3);
        monetizationViewModel$upsellEligible$1.f14799d = (PlanState) obj;
        monetizationViewModel$upsellEligible$1.f14800e = (StoreEntitlement) obj2;
        return monetizationViewModel$upsellEligible$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PlanState planState = this.f14799d;
        StoreEntitlement storeEntitlement = this.f14800e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        return Boolean.valueOf(UpsellPolicy.INSTANCE.isEligible(planState, storeEntitlement));
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel$visibleWordLimitCard$1.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.payment.wordlimit.WordLimitState;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p000.nv0;
import p000.sz0;
import p000.u52;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m14736d2 = {"<anonymous>", "Lcom/wispr/payment/wordlimit/WordLimitState;", "state", "<unused var>", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$visibleWordLimitCard$1", m19201f = "MonetizationViewModel.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class MonetizationViewModel$visibleWordLimitCard$1 extends SuspendLambda implements u52 {

    /* renamed from: d */
    public /* synthetic */ WordLimitState f14801d;

    /* renamed from: e */
    public final /* synthetic */ MonetizationViewModel f14802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonetizationViewModel$visibleWordLimitCard$1(MonetizationViewModel monetizationViewModel, nv0 nv0Var) {
        super(3, nv0Var);
        this.f14802e = monetizationViewModel;
    }

    @Override // p000.u52
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        MonetizationViewModel$visibleWordLimitCard$1 monetizationViewModel$visibleWordLimitCard$1 = new MonetizationViewModel$visibleWordLimitCard$1(this.f14802e, (nv0) obj3);
        monetizationViewModel$visibleWordLimitCard$1.f14801d = (WordLimitState) obj;
        return monetizationViewModel$visibleWordLimitCard$1.invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean isCardDismissed;
        WordLimitState wordLimitState = this.f14801d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        isCardDismissed = this.f14802e.isCardDismissed(wordLimitState);
        return isCardDismissed ? WordLimitState.None.INSTANCE : wordLimitState;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel.java =====
package com.wispr.p010ui.payment.monetization;

import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.common.Constants;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.revenuecat.purchases.common.workflows.WorkflowScreenType;
import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.analytics.CustomerIoInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.p010ui.payment.wordlimit.WordLimitSheetKind;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.payment.wordlimit.WeeklyWordLimitsSnapshot;
import com.wispr.payment.wordlimit.WordLimitEngine;
import com.wispr.payment.wordlimit.WordLimitPolicy;
import com.wispr.payment.wordlimit.WordLimitState;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.preferences.PreferenceKeys;
import com.wispr.util.FlowLoggerKt;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3248c;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.dk0;
import p000.dp6;
import p000.fp6;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.um3;
import p000.xp5;
import p000.zy0;

@Metadata(m14735d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u008d\u00012\u00020\u0001:\u0002\u008d\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010 H\u0086@¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u001cJ\r\u0010$\u001a\u00020\u0014¢\u0006\u0004\b$\u0010\u001cJ\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010\u001cJ\r\u0010&\u001a\u00020\u0014¢\u0006\u0004\b&\u0010\u001cJ#\u0010)\u001a\u00020\u00142\b\u0010'\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b)\u0010\u001aJ\r\u0010*\u001a\u00020\u0014¢\u0006\u0004\b*\u0010\u001cJ\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010\u001cJ\u0015\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u0010\u001cJ\u0015\u00102\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u0016J\u001d\u00104\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0012¢\u0006\u0004\b4\u0010\u001aJ\u0015\u00105\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0012¢\u0006\u0004\b5\u0010\u0016J\r\u00106\u001a\u00020\u0014¢\u0006\u0004\b6\u0010\u001cJ\u0015\u00109\u001a\u00020\u00142\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0012¢\u0006\u0004\b<\u0010\u0016J\u0015\u0010=\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0012¢\u0006\u0004\b=\u0010\u0016J\u0015\u0010>\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0012¢\u0006\u0004\b>\u0010\u0016J\r\u0010?\u001a\u00020\u0014¢\u0006\u0004\b?\u0010\u001cJ\u000f\u0010@\u001a\u00020\u0014H\u0002¢\u0006\u0004\b@\u0010\u001cJ\u0017\u0010A\u001a\u00020,2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0014H\u0002¢\u0006\u0004\bC\u0010\u001cJ\u000f\u0010D\u001a\u00020,H\u0002¢\u0006\u0004\bD\u0010EJ\u0018\u0010F\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u0012H\u0082@¢\u0006\u0004\bF\u0010\u001fJ\u0017\u0010G\u001a\u00020,2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020,2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00142\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010SR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010VR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010WR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u0002070X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020I0X8\u0006¢\u0006\f\n\u0004\b]\u0010Z\u001a\u0004\b^\u0010\\R\u001f\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010_0X8\u0006¢\u0006\f\n\u0004\b`\u0010Z\u001a\u0004\ba\u0010\\R\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020b0X8\u0006¢\u0006\f\n\u0004\bc\u0010Z\u001a\u0004\bd\u0010\\R\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0X8\u0006¢\u0006\f\n\u0004\bf\u0010Z\u001a\u0004\bg\u0010\\R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020,0X8\u0006¢\u0006\f\n\u0004\bh\u0010Z\u001a\u0004\bi\u0010\\R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020_0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020I0X8\u0006¢\u0006\f\n\u0004\bm\u0010Z\u001a\u0004\bn\u0010\\R\u001c\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010o0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010lR\u001f\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010o0X8\u0006¢\u0006\f\n\u0004\bq\u0010Z\u001a\u0004\br\u0010\\R\u001c\u0010s\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010lR\u001f\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0X8\u0006¢\u0006\f\n\u0004\bt\u0010Z\u001a\u0004\bu\u0010\\R\u0016\u0010v\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010wR\u0016\u0010y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010{\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010wR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u001d0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\"\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020,0j8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010lR \u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020,0X8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010Z\u001a\u0005\b\u0086\u0001\u0010\\R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00128F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008e\u0001"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/MonetizationViewModel;", "Ldp6;", "Lcom/wispr/payment/repository/PaymentRepository;", "paymentRepository", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "purchaseInteractor", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "wordLimitEngine", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "subscriptionsClient", "Lcom/wispr/data/preferences/SharedPrefsManager;", "sharedPrefsManager", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "Lcom/wispr/payment/MonetizationGate;", "monetizationGate", "<init>", "(Lcom/wispr/payment/repository/PaymentRepository;Lcom/wispr/payment/interactor/PurchaseInteractor;Lcom/wispr/payment/wordlimit/WordLimitEngine;Lcom/wispr/payment/subscription/SubscriptionsClient;Lcom/wispr/data/preferences/SharedPrefsManager;Lcom/wispr/analytics/AnalyticsInteractor;Lcom/wispr/payment/MonetizationGate;)V", "", "source", "", "onExplorePlanTapped", "(Ljava/lang/String;)V", "ctaName", "entryPoint", "onUpgradeEntryTapped", "(Ljava/lang/String;Ljava/lang/String;)V", "onContactSalesTapped", "()V", "Lcom/wispr/ui/payment/monetization/ExploreOutcome;", "autoOpenPaywall", "(Ljava/lang/String;Lnv0;)Ljava/lang/Object;", "Lcom/revenuecat/purchases/Offering;", "ensurePaywallOffering", "(Lnv0;)Ljava/lang/Object;", "onPaywallShown", "onPaywallDismissed", "onPaywallUnavailable", "onPaywallHostDetached", "productId", "basePlanId", "onPaywallPurchaseCompleted", "onPaywallPurchaseCancelled", "onPaywallRestoreStarted", "", "restoredProEntitlement", "onPaywallRestoreCompleted", "(Z)V", "onPaywallRestoreError", "card", "onCardViewed", WordLimitSheetKind.PROPERTY_CTA, "onCardCtaClicked", "onCardClosed", "onDrawerOpened", "Lcom/wispr/payment/repository/PlanState;", CustomerIoInteractor.TRAIT_PLAN, "onManagePlanTapped", "(Lcom/wispr/payment/repository/PlanState;)V", "planLabel", "onCancelPlanTapped", "onResubscribePlanTapped", "onManagePlayLinkTapped", "onPlayManagementLaunched", "dropPaywallRequest", "shouldDropForPaidPlan", "(Lcom/wispr/payment/repository/PlanState;)Z", "releaseRestoreGuard", "canShowPaywall", "()Z", "openPaywallVerified", "showPaywall", "(Ljava/lang/String;)Z", "Lcom/wispr/payment/wordlimit/WordLimitState;", "state", "isCardDismissed", "(Lcom/wispr/payment/wordlimit/WordLimitState;)Z", "Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;", "event", "capture", "(Lcom/wispr/shared/analytics/AnalyticsEvent$MonetizationEvent;)V", "Lcom/wispr/payment/repository/PaymentRepository;", "Lcom/wispr/payment/interactor/PurchaseInteractor;", "Lcom/wispr/payment/wordlimit/WordLimitEngine;", "Lcom/wispr/payment/subscription/SubscriptionsClient;", "Lcom/wispr/data/preferences/SharedPrefsManager;", "Lcom/wispr/analytics/AnalyticsInteractor;", "Lcom/wispr/payment/MonetizationGate;", "Lkotlinx/coroutines/flow/StateFlow;", "planState", "Lkotlinx/coroutines/flow/StateFlow;", "getPlanState", "()Lkotlinx/coroutines/flow/StateFlow;", "wordLimitState", "getWordLimitState", "", "wordsUsed", "getWordsUsed", "Lcom/wispr/payment/wordlimit/WeeklyWordLimitsSnapshot;", "weeklyWordLimits", "getWeeklyWordLimits", "Lcom/wispr/payment/subscription/StoreEntitlement;", "storeEntitlement", "getStoreEntitlement", "upsellEligible", "getUpsellEligible", "Lkotlinx/coroutines/flow/MutableStateFlow;", "dismissalsChanged", "Lkotlinx/coroutines/flow/MutableStateFlow;", "visibleWordLimitCard", "getVisibleWordLimitCard", "Lcom/wispr/ui/payment/monetization/PaywallRequest;", "_paywall", WorkflowScreenType.PAYWALL, "getPaywall", "_paywallOffering", "paywallOffering", "getPaywallOffering", "paywallPurchaseCompleted", "Z", "paywallViewedReported", "paywallEntryPoint", "Ljava/lang/String;", "paywallRestoreInProgress", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_exploreOutcome", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "exploreOutcome", "Lkotlinx/coroutines/flow/SharedFlow;", "getExploreOutcome", "()Lkotlinx/coroutines/flow/SharedFlow;", "_exploreInFlight", "exploreInFlight", "getExploreInFlight", "Lkotlinx/coroutines/Job;", "exploreJob", "Lkotlinx/coroutines/Job;", "getStoreProductId", "()Ljava/lang/String;", "storeProductId", "Companion", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class MonetizationViewModel extends dp6 {
    public static final String CARD_NO_WORDS = "no_words_left";
    public static final String CARD_WORDS_LEFT = "words_left";
    public static final String CTA_CONTACT_SALES = "contact_sales";
    public static final String CTA_EXPLORE_PLANS = "explore_plans";
    public static final String CTA_GET_UNLIMITED_WORDS = "get_unlimited_words";
    public static final String CTA_MANAGE_PLAN = "manage_plan";
    public static final String CTA_SETTINGS_UPGRADE = "settings_upgrade";
    public static final String CTA_UPGRADE_NOW = "upgrade_now";
    public static final String ENTRY_ACCOUNT = "account";
    public static final String ENTRY_BUBBLE_MODAL = "bubble_modal";
    public static final String ENTRY_DRAWER = "drawer";
    public static final String ENTRY_HOME_CARD = "home_card";
    public static final String ENTRY_NOTIFICATION = "notification";
    public static final String ENTRY_PLAN_PAGE = "plan_page";
    public static final String ENTRY_SETTINGS = "settings";
    private static final long EXPLORE_VERIFY_TIMEOUT_MS = 8000;
    public static final String VALUE_UNKNOWN = "unknown";
    private final MutableStateFlow<Boolean> _exploreInFlight;
    private final MutableSharedFlow<ExploreOutcome> _exploreOutcome;
    private final MutableStateFlow<PaywallRequest> _paywall;
    private final MutableStateFlow<Offering> _paywallOffering;
    private final AnalyticsInteractor analyticsInteractor;
    private final MutableStateFlow<Integer> dismissalsChanged;
    private final StateFlow<Boolean> exploreInFlight;
    private Job exploreJob;
    private final SharedFlow<ExploreOutcome> exploreOutcome;
    private final MonetizationGate monetizationGate;
    private final PaymentRepository paymentRepository;
    private final StateFlow<PaywallRequest> paywall;
    private String paywallEntryPoint;
    private final StateFlow<Offering> paywallOffering;
    private boolean paywallPurchaseCompleted;
    private boolean paywallRestoreInProgress;
    private boolean paywallViewedReported;
    private final StateFlow<PlanState> planState;
    private final PurchaseInteractor purchaseInteractor;
    private final SharedPrefsManager sharedPrefsManager;
    private final StateFlow<StoreEntitlement> storeEntitlement;
    private final SubscriptionsClient subscriptionsClient;
    private final StateFlow<Boolean> upsellEligible;
    private final StateFlow<WordLimitState> visibleWordLimitCard;
    private final StateFlow<WeeklyWordLimitsSnapshot> weeklyWordLimits;
    private final WordLimitEngine wordLimitEngine;
    private final StateFlow<WordLimitState> wordLimitState;
    private final StateFlow<Integer> wordsUsed;
    public static final int $stable = 8;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.payment.monetization.MonetizationViewModel$1", m19201f = "MonetizationViewModel.kt", m19202l = {130}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.payment.monetization.MonetizationViewModel$1 */
    public static final class C21651 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public int f14777d;

        public C21651(nv0 nv0Var) {
            super(2, nv0Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return MonetizationViewModel.this.new C21651(nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C21651) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
            return CoroutineSingletons.f27361d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            int i = this.f14777d;
            int i2 = 1;
            if (i == 0) {
                AbstractC3244b.m14748b(obj);
                MonetizationViewModel monetizationViewModel = MonetizationViewModel.this;
                StateFlow<PlanState> planState = monetizationViewModel.getPlanState();
                zy0 zy0Var = new zy0(i2);
                zy0Var.f44876e = monetizationViewModel;
                VarHandle.storeStoreFence();
                this.f14777d = 1;
                if (planState.collect(zy0Var, this) == coroutineSingletons) {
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

    public MonetizationViewModel(PaymentRepository paymentRepository, PurchaseInteractor purchaseInteractor, WordLimitEngine wordLimitEngine, SubscriptionsClient subscriptionsClient, SharedPrefsManager sharedPrefsManager, AnalyticsInteractor analyticsInteractor, MonetizationGate monetizationGate) {
        paymentRepository.getClass();
        purchaseInteractor.getClass();
        wordLimitEngine.getClass();
        subscriptionsClient.getClass();
        sharedPrefsManager.getClass();
        analyticsInteractor.getClass();
        monetizationGate.getClass();
        this.paymentRepository = paymentRepository;
        this.purchaseInteractor = purchaseInteractor;
        this.wordLimitEngine = wordLimitEngine;
        this.subscriptionsClient = subscriptionsClient;
        this.sharedPrefsManager = sharedPrefsManager;
        this.analyticsInteractor = analyticsInteractor;
        this.monetizationGate = monetizationGate;
        StateFlow<PlanState> userPlanStateFlow = paymentRepository.getUserPlanStateFlow();
        this.planState = userPlanStateFlow;
        this.wordLimitState = wordLimitEngine.getWordLimitStateFlow();
        this.wordsUsed = wordLimitEngine.getWordsUsedStateFlow();
        this.weeklyWordLimits = wordLimitEngine.getWeeklyWordLimitsStateFlow();
        StateFlow<StoreEntitlement> storeEntitlement = purchaseInteractor.getStoreEntitlement();
        this.storeEntitlement = storeEntitlement;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 m15480w = FlowKt.m15480w(userPlanStateFlow, storeEntitlement, new MonetizationViewModel$upsellEligible$1(3, null));
        dk0 m11349a = fp6.m11349a(this);
        SharingStarted m15515a = SharingStarted.Companion.m15515a(2);
        Boolean bool = Boolean.FALSE;
        this.upsellEligible = FlowKt.m15455G(m15480w, m11349a, m15515a, bool);
        MutableStateFlow<Integer> m15518a = StateFlowKt.m15518a(0);
        this.dismissalsChanged = m15518a;
        this.visibleWordLimitCard = FlowKt.m15455G(FlowKt.m15480w(wordLimitEngine.getWordLimitStateFlow(), m15518a, new MonetizationViewModel$visibleWordLimitCard$1(this, null)), fp6.m11349a(this), SharingStarted.Companion.m15515a(2), WordLimitState.Unknown.INSTANCE);
        MutableStateFlow<PaywallRequest> m15518a2 = StateFlowKt.m15518a(null);
        this._paywall = m15518a2;
        this.paywall = FlowKt.m15459b(m15518a2);
        MutableStateFlow<Offering> m15518a3 = StateFlowKt.m15518a(null);
        this._paywallOffering = m15518a3;
        this.paywallOffering = FlowKt.m15459b(m15518a3);
        this.paywallEntryPoint = "unknown";
        SharedFlowImpl m15509b = SharedFlowKt.m15509b(0, 1, null, 5);
        this._exploreOutcome = m15509b;
        this.exploreOutcome = FlowKt.m15458a(m15509b);
        MutableStateFlow<Boolean> m15518a4 = StateFlowKt.m15518a(bool);
        this._exploreInFlight = m15518a4;
        this.exploreInFlight = FlowKt.m15459b(m15518a4);
        BuildersKt.m15240d(fp6.m11349a(this), null, null, new C21651(null), 3);
    }

    private final boolean canShowPaywall() {
        return UpsellPolicy.INSTANCE.isEligible((PlanState) this.planState.getValue(), (StoreEntitlement) this.storeEntitlement.getValue());
    }

    private final void capture(AnalyticsEvent.MonetizationEvent event) {
        if (this.monetizationGate.isEnabled()) {
            AnalyticsInteractor.capture$default(this.analyticsInteractor, event, null, null, null, null, 30, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dropPaywallRequest() {
        this._paywall.setValue(null);
        this._paywallOffering.setValue(null);
        this.paywallRestoreInProgress = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCardDismissed(WordLimitState state) {
        String str;
        if (state instanceof WordLimitState.Warning) {
            str = PreferenceKeys.KEY_WORD_LIMIT_WARNING_CARD_DISMISSED_AT;
        } else {
            if (!(state instanceof WordLimitState.Exhausted)) {
                if ((state instanceof WordLimitState.HardCapped) || Intrinsics.m14858c(state, WordLimitState.None.INSTANCE) || Intrinsics.m14858c(state, WordLimitState.Unknown.INSTANCE)) {
                    return false;
                }
                ra0.m18540d();
                return false;
            }
            str = PreferenceKeys.KEY_WORD_LIMIT_EXHAUSTED_CARD_DISMISSED_AT;
        }
        return WordLimitPolicy.INSTANCE.isMarkerInCurrentWeek(this.sharedPrefsManager.getLong(str, 0L), System.currentTimeMillis());
    }

    public static /* synthetic */ void onPaywallPurchaseCompleted$default(MonetizationViewModel monetizationViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        monetizationViewModel.onPaywallPurchaseCompleted(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object openPaywallVerified(String str, nv0<? super ExploreOutcome> nv0Var) {
        MonetizationViewModel$openPaywallVerified$1 monetizationViewModel$openPaywallVerified$1;
        int i;
        PlanState.PlanLoaded planLoaded;
        if (nv0Var instanceof MonetizationViewModel$openPaywallVerified$1) {
            monetizationViewModel$openPaywallVerified$1 = (MonetizationViewModel$openPaywallVerified$1) nv0Var;
            int i2 = monetizationViewModel$openPaywallVerified$1.f14796v;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                monetizationViewModel$openPaywallVerified$1.f14796v = i2 - Integer.MIN_VALUE;
                Object obj = monetizationViewModel$openPaywallVerified$1.f14794e;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = monetizationViewModel$openPaywallVerified$1.f14796v;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    if (this.planState.getValue() instanceof PlanState.PlanLoading) {
                        return ExploreOutcome.VerificationFailed;
                    }
                    if (!canShowPaywall()) {
                        FlowLoggerKt.logd("MonetizationViewModel", "Paywall suppressed: plan unresolved or already entitled");
                        return ExploreOutcome.NotEligible;
                    }
                    MonetizationViewModel$openPaywallVerified$fresh$1 monetizationViewModel$openPaywallVerified$fresh$1 = new MonetizationViewModel$openPaywallVerified$fresh$1(this, null);
                    monetizationViewModel$openPaywallVerified$1.f14793d = str;
                    monetizationViewModel$openPaywallVerified$1.f14796v = 1;
                    obj = TimeoutKt.m15383c(EXPLORE_VERIFY_TIMEOUT_MS, monetizationViewModel$openPaywallVerified$fresh$1, monetizationViewModel$openPaywallVerified$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = monetizationViewModel$openPaywallVerified$1.f14793d;
                    AbstractC3244b.m14748b(obj);
                }
                planLoaded = (PlanState.PlanLoaded) obj;
                if (planLoaded != null) {
                    return ExploreOutcome.VerificationFailed;
                }
                if (UpsellPolicy.INSTANCE.isEligible(planLoaded, (StoreEntitlement) this.storeEntitlement.getValue())) {
                    return showPaywall(str) ? ExploreOutcome.Opened : ExploreOutcome.NotEligible;
                }
                this.paymentRepository.refresh();
                return ExploreOutcome.NotEligible;
            }
        }
        monetizationViewModel$openPaywallVerified$1 = new MonetizationViewModel$openPaywallVerified$1(this, nv0Var);
        Object obj2 = monetizationViewModel$openPaywallVerified$1.f14794e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = monetizationViewModel$openPaywallVerified$1.f14796v;
        if (i != 0) {
        }
        planLoaded = (PlanState.PlanLoaded) obj2;
        if (planLoaded != null) {
        }
    }

    private final void releaseRestoreGuard() {
        this.paywallRestoreInProgress = false;
        if (shouldDropForPaidPlan((PlanState) this.planState.getValue())) {
            FlowLoggerKt.logd("MonetizationViewModel", "Paywall closed: the plan is no longer eligible");
            dropPaywallRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldDropForPaidPlan(PlanState plan) {
        return (!(plan instanceof PlanState.PlanLoaded) || ((PlanState.PlanLoaded) plan).isBasic() || this._paywall.getValue() == null || this.paywallPurchaseCompleted || this.paywallRestoreInProgress) ? false : true;
    }

    private final boolean showPaywall(String entryPoint) {
        if (!canShowPaywall()) {
            FlowLoggerKt.logd("MonetizationViewModel", "Paywall suppressed: plan unresolved or already entitled");
            return false;
        }
        this.paywallPurchaseCompleted = false;
        this.paywallRestoreInProgress = false;
        this.paywallViewedReported = false;
        this.paywallEntryPoint = entryPoint;
        this._paywallOffering.setValue(null);
        this._paywall.setValue(new PaywallRequest("default"));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r9 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.m15383c(10000, r9, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[Catch: all -> 0x002b, TRY_ENTER, TryCatch #0 {all -> 0x002b, blocks: (B:11:0x0027, B:12:0x0068, B:24:0x005d), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object autoOpenPaywall(String str, nv0<? super ExploreOutcome> nv0Var) {
        MonetizationViewModel$autoOpenPaywall$1 monetizationViewModel$autoOpenPaywall$1;
        int i;
        try {
            if (nv0Var instanceof MonetizationViewModel$autoOpenPaywall$1) {
                monetizationViewModel$autoOpenPaywall$1 = (MonetizationViewModel$autoOpenPaywall$1) nv0Var;
                int i2 = monetizationViewModel$autoOpenPaywall$1.f14782v;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    monetizationViewModel$autoOpenPaywall$1.f14782v = i2 - Integer.MIN_VALUE;
                    Object obj = monetizationViewModel$autoOpenPaywall$1.f14780e;
                    Object obj2 = CoroutineSingletons.f27361d;
                    i = monetizationViewModel$autoOpenPaywall$1.f14782v;
                    if (i != 0) {
                        AbstractC3244b.m14748b(obj);
                        MonetizationViewModel$autoOpenPaywall$2 monetizationViewModel$autoOpenPaywall$2 = new MonetizationViewModel$autoOpenPaywall$2(this, null);
                        monetizationViewModel$autoOpenPaywall$1.f14779d = str;
                        monetizationViewModel$autoOpenPaywall$1.f14782v = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                AbstractC3244b.m14748b(obj);
                                return (ExploreOutcome) obj;
                            }
                            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str = monetizationViewModel$autoOpenPaywall$1.f14779d;
                        AbstractC3244b.m14748b(obj);
                    }
                    if (this._exploreInFlight.mo15491d(Boolean.FALSE, Boolean.TRUE)) {
                        return ExploreOutcome.VerificationFailed;
                    }
                    monetizationViewModel$autoOpenPaywall$1.f14779d = null;
                    monetizationViewModel$autoOpenPaywall$1.f14782v = 2;
                    obj = openPaywallVerified(str, monetizationViewModel$autoOpenPaywall$1);
                }
            }
            if (i != 0) {
            }
            if (this._exploreInFlight.mo15491d(Boolean.FALSE, Boolean.TRUE)) {
            }
        } finally {
            this._exploreInFlight.setValue(Boolean.FALSE);
        }
        monetizationViewModel$autoOpenPaywall$1 = new MonetizationViewModel$autoOpenPaywall$1(this, nv0Var);
        Object obj3 = monetizationViewModel$autoOpenPaywall$1.f14780e;
        Object obj22 = CoroutineSingletons.f27361d;
        i = monetizationViewModel$autoOpenPaywall$1.f14782v;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensurePaywallOffering(nv0<? super Offering> nv0Var) {
        MonetizationViewModel$ensurePaywallOffering$1 monetizationViewModel$ensurePaywallOffering$1;
        int i;
        if (nv0Var instanceof MonetizationViewModel$ensurePaywallOffering$1) {
            monetizationViewModel$ensurePaywallOffering$1 = (MonetizationViewModel$ensurePaywallOffering$1) nv0Var;
            int i2 = monetizationViewModel$ensurePaywallOffering$1.f14788i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                monetizationViewModel$ensurePaywallOffering$1.f14788i = i2 - Integer.MIN_VALUE;
                Object obj = monetizationViewModel$ensurePaywallOffering$1.f14786d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                i = monetizationViewModel$ensurePaywallOffering$1.f14788i;
                Offering offering = null;
                if (i != 0) {
                    AbstractC3244b.m14748b(obj);
                    Offering offering2 = (Offering) this._paywallOffering.getValue();
                    if (offering2 != null) {
                        return offering2;
                    }
                    PaywallRequest paywallRequest = (PaywallRequest) this._paywall.getValue();
                    if (paywallRequest != null) {
                        SubscriptionsClient subscriptionsClient = this.subscriptionsClient;
                        String offeringId = paywallRequest.getOfferingId();
                        monetizationViewModel$ensurePaywallOffering$1.f14788i = 1;
                        obj = subscriptionsClient.getStoreOffering(offeringId, monetizationViewModel$ensurePaywallOffering$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    this._paywallOffering.setValue(offering);
                    return offering;
                }
                if (i != 1) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                offering = (Offering) obj;
                this._paywallOffering.setValue(offering);
                return offering;
            }
        }
        monetizationViewModel$ensurePaywallOffering$1 = new MonetizationViewModel$ensurePaywallOffering$1(this, nv0Var);
        Object obj2 = monetizationViewModel$ensurePaywallOffering$1.f14786d;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
        i = monetizationViewModel$ensurePaywallOffering$1.f14788i;
        Offering offering3 = null;
        if (i != 0) {
        }
        offering3 = (Offering) obj2;
        this._paywallOffering.setValue(offering3);
        return offering3;
    }

    public final StateFlow<Boolean> getExploreInFlight() {
        return this.exploreInFlight;
    }

    public final SharedFlow<ExploreOutcome> getExploreOutcome() {
        return this.exploreOutcome;
    }

    public final StateFlow<PaywallRequest> getPaywall() {
        return this.paywall;
    }

    public final StateFlow<Offering> getPaywallOffering() {
        return this.paywallOffering;
    }

    public final StateFlow<PlanState> getPlanState() {
        return this.planState;
    }

    public final StateFlow<StoreEntitlement> getStoreEntitlement() {
        return this.storeEntitlement;
    }

    public final String getStoreProductId() {
        StoreEntitlement storeEntitlement = (StoreEntitlement) this.storeEntitlement.getValue();
        if (storeEntitlement != null) {
            return storeEntitlement.getProductId();
        }
        return null;
    }

    public final StateFlow<Boolean> getUpsellEligible() {
        return this.upsellEligible;
    }

    public final StateFlow<WordLimitState> getVisibleWordLimitCard() {
        return this.visibleWordLimitCard;
    }

    public final StateFlow<WeeklyWordLimitsSnapshot> getWeeklyWordLimits() {
        return this.weeklyWordLimits;
    }

    public final StateFlow<WordLimitState> getWordLimitState() {
        return this.wordLimitState;
    }

    public final StateFlow<Integer> getWordsUsed() {
        return this.wordsUsed;
    }

    public final void onCancelPlanTapped(String planLabel) {
        planLabel.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.CancelPlanCtaTapped(xp5.m20985q("plan_type", planLabel)));
    }

    public final void onCardClosed(String card) {
        card.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.NotificationCardClosed(xp5.m20985q("card", card)));
        SharedPrefsManager.putLong$default(this.sharedPrefsManager, Intrinsics.m14858c(card, CARD_WORDS_LEFT) ? PreferenceKeys.KEY_WORD_LIMIT_WARNING_CARD_DISMISSED_AT : PreferenceKeys.KEY_WORD_LIMIT_EXHAUSTED_CARD_DISMISSED_AT, System.currentTimeMillis(), false, 4, null);
        MutableStateFlow<Integer> mutableStateFlow = this.dismissalsChanged;
        mutableStateFlow.setValue(Integer.valueOf(((Number) mutableStateFlow.getValue()).intValue() + 1));
    }

    public final void onCardCtaClicked(String card, String cta) {
        card.getClass();
        cta.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.NotificationCardCtaClicked(C3248c.m14838f(new Pair("card", card), new Pair(WordLimitSheetKind.PROPERTY_CTA, cta))));
    }

    public final void onCardViewed(String card) {
        card.getClass();
        long lastWeeklyResetEpochMillis = WordLimitPolicy.INSTANCE.lastWeeklyResetEpochMillis(System.currentTimeMillis());
        if (MonetizationImpressionLatch.INSTANCE.tryLatch("card_viewed:" + card + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + lastWeeklyResetEpochMillis)) {
            capture(new AnalyticsEvent.MonetizationEvent.NotificationCardViewed(xp5.m20985q("card", card)));
        }
    }

    public final void onContactSalesTapped() {
        onUpgradeEntryTapped(CTA_CONTACT_SALES, ENTRY_PLAN_PAGE);
    }

    public final void onDrawerOpened() {
        String str;
        Integer num;
        Object value = this.planState.getValue();
        PlanState.PlanLoaded planLoaded = value instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) value : null;
        if (planLoaded == null || (str = planLoaded.getPlan()) == null) {
            str = "unknown";
        }
        capture(new AnalyticsEvent.MonetizationEvent.HamburgerMenuOpened(xp5.m20985q("plan_type", str)));
        if (planLoaded == null || !planLoaded.isBasic() || (num = (Integer) this.wordsUsed.getValue()) == null) {
            return;
        }
        capture(new AnalyticsEvent.MonetizationEvent.WeeklyWordCountViewed(um3.m19856b(new Pair("word_count", Integer.valueOf(num.intValue())))));
    }

    public final void onExplorePlanTapped(String source) {
        source.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.UpgradeCtaTapped(C3248c.m14838f(new Pair("cta_name", CTA_EXPLORE_PLANS), new Pair("entry_point", source))));
        if (this._exploreInFlight.mo15491d(Boolean.FALSE, Boolean.TRUE)) {
            this.exploreJob = BuildersKt.m15240d(fp6.m11349a(this), null, null, new MonetizationViewModel$onExplorePlanTapped$1(this, source, null), 3);
        }
    }

    public final void onManagePlanTapped(PlanState plan) {
        plan.getClass();
        boolean z = plan instanceof PlanState.PlanLoaded;
        if (z) {
            PlanState.PlanLoaded planLoaded = (PlanState.PlanLoaded) plan;
            if (!planLoaded.isBasic()) {
                capture(new AnalyticsEvent.MonetizationEvent.ManagePlanCtaTapped(C3248c.m14838f(new Pair("plan_type", planLoaded.getPlan()), new Pair("entry_point", ENTRY_ACCOUNT))));
                return;
            }
        }
        if (z || (plan instanceof PlanState.PlanError)) {
            onUpgradeEntryTapped(CTA_MANAGE_PLAN, ENTRY_ACCOUNT);
        }
    }

    public final void onManagePlayLinkTapped(String planLabel) {
        planLabel.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.ManagePlanCtaTapped(C3248c.m14838f(new Pair("plan_type", planLabel), new Pair("entry_point", ENTRY_PLAN_PAGE))));
    }

    public final void onPaywallDismissed() {
        PaywallRequest paywallRequest = (PaywallRequest) this._paywall.getValue();
        if (paywallRequest == null) {
            return;
        }
        dropPaywallRequest();
        if (this.paywallPurchaseCompleted) {
            return;
        }
        capture(new AnalyticsEvent.MonetizationEvent.PaywallDismissed(C3248c.m14838f(new Pair("offering_id", paywallRequest.getOfferingId()), new Pair("entry_point", this.paywallEntryPoint))));
    }

    public final void onPaywallHostDetached() {
        Job job = this.exploreJob;
        if (job != null) {
            job.mo15328e(null);
        }
        this.exploreJob = null;
        if (this._paywall.getValue() == null) {
            return;
        }
        FlowLoggerKt.logd("MonetizationViewModel", "Paywall host detached with a pending request; dropping it");
        dropPaywallRequest();
    }

    public final void onPaywallPurchaseCancelled() {
        String str;
        PaywallRequest paywallRequest = (PaywallRequest) this._paywall.getValue();
        if (paywallRequest == null || (str = paywallRequest.getOfferingId()) == null) {
            str = "unknown";
        }
        capture(new AnalyticsEvent.MonetizationEvent.PaywallPurchaseCancelled(C3248c.m14838f(new Pair("offering_id", str), new Pair("entry_point", this.paywallEntryPoint))));
    }

    public final void onPaywallPurchaseCompleted(String productId, String basePlanId) {
        String str;
        PaywallRequest paywallRequest = (PaywallRequest) this._paywall.getValue();
        this.paywallPurchaseCompleted = true;
        MapBuilder mapBuilder = new MapBuilder();
        if (paywallRequest == null || (str = paywallRequest.getOfferingId()) == null) {
            str = "unknown";
        }
        mapBuilder.put("offering_id", str);
        mapBuilder.put("entry_point", this.paywallEntryPoint);
        if (productId != null) {
            mapBuilder.put(DiagnosticsTracker.PRODUCT_ID_KEY, productId);
        }
        if (basePlanId != null) {
            mapBuilder.put("base_plan_id", basePlanId);
        }
        capture(new AnalyticsEvent.MonetizationEvent.PaywallPurchaseCompleted(mapBuilder.m14824b()));
        this.analyticsInteractor.flush();
        this.purchaseInteractor.launchPaywallReconciliation();
    }

    public final void onPaywallRestoreCompleted(boolean restoredProEntitlement) {
        String str;
        if (!restoredProEntitlement) {
            releaseRestoreGuard();
            FlowLoggerKt.logd("MonetizationViewModel", "Paywall restore completed with no pro entitlement");
            return;
        }
        this.paywallPurchaseCompleted = true;
        this.paywallRestoreInProgress = false;
        PaywallRequest paywallRequest = (PaywallRequest) this._paywall.getValue();
        if (paywallRequest == null || (str = paywallRequest.getOfferingId()) == null) {
            str = "unknown";
        }
        capture(new AnalyticsEvent.MonetizationEvent.PaywallRestoreCompleted(C3248c.m14838f(new Pair("offering_id", str), new Pair("entry_point", this.paywallEntryPoint))));
        this.analyticsInteractor.flush();
        this.purchaseInteractor.launchPaywallReconciliation();
    }

    public final void onPaywallRestoreError() {
        releaseRestoreGuard();
    }

    public final void onPaywallRestoreStarted() {
        String str;
        this.paywallRestoreInProgress = true;
        PaywallRequest paywallRequest = (PaywallRequest) this._paywall.getValue();
        if (paywallRequest == null || (str = paywallRequest.getOfferingId()) == null) {
            str = "unknown";
        }
        capture(new AnalyticsEvent.MonetizationEvent.PaywallRestoreStarted(C3248c.m14838f(new Pair("offering_id", str), new Pair("entry_point", this.paywallEntryPoint))));
    }

    public final void onPaywallShown() {
        PaywallRequest paywallRequest;
        String str;
        if (this.paywallViewedReported || (paywallRequest = (PaywallRequest) this._paywall.getValue()) == null) {
            return;
        }
        this.paywallViewedReported = true;
        Pair pair = new Pair("offering_id", paywallRequest.getOfferingId());
        Object value = this.planState.getValue();
        PlanState.PlanLoaded planLoaded = value instanceof PlanState.PlanLoaded ? (PlanState.PlanLoaded) value : null;
        if (planLoaded == null || (str = planLoaded.getPlan()) == null) {
            str = "unknown";
        }
        capture(new AnalyticsEvent.MonetizationEvent.PaywallViewed(C3248c.m14838f(pair, new Pair("plan_type", str), new Pair("entry_point", this.paywallEntryPoint))));
    }

    public final void onPaywallUnavailable() {
        FlowLoggerKt.logd("MonetizationViewModel", "Paywall unavailable: offering could not be resolved");
        dropPaywallRequest();
    }

    public final void onPlayManagementLaunched() {
        this.purchaseInteractor.onPlayManagementOpened();
    }

    public final void onResubscribePlanTapped(String planLabel) {
        planLabel.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.ResubscribePlanCtaTapped(xp5.m20985q("plan_type", planLabel)));
    }

    public final void onUpgradeEntryTapped(String ctaName, String entryPoint) {
        ctaName.getClass();
        entryPoint.getClass();
        capture(new AnalyticsEvent.MonetizationEvent.UpgradeCtaTapped(C3248c.m14838f(new Pair("cta_name", ctaName), new Pair("entry_point", entryPoint))));
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModelKt.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, m14736d2 = {"TAG", "", "PLAN_RESOLVE_TIMEOUT_MS", "", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class MonetizationViewModelKt {
    private static final long PLAN_RESOLVE_TIMEOUT_MS = 10000;
    private static final String TAG = "MonetizationViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel_Factory.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.data.preferences.SharedPrefsManager;
import com.wispr.payment.MonetizationGate;
import com.wispr.payment.interactor.PurchaseInteractor;
import com.wispr.payment.repository.PaymentRepository;
import com.wispr.payment.subscription.SubscriptionsClient;
import com.wispr.payment.wordlimit.WordLimitEngine;
import p000.xw4;

/* loaded from: classes3.dex */
public final class MonetizationViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;
    private final xw4 monetizationGateProvider;
    private final xw4 paymentRepositoryProvider;
    private final xw4 purchaseInteractorProvider;
    private final xw4 sharedPrefsManagerProvider;
    private final xw4 subscriptionsClientProvider;
    private final xw4 wordLimitEngineProvider;

    private MonetizationViewModel_Factory(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        this.paymentRepositoryProvider = xw4Var;
        this.purchaseInteractorProvider = xw4Var2;
        this.wordLimitEngineProvider = xw4Var3;
        this.subscriptionsClientProvider = xw4Var4;
        this.sharedPrefsManagerProvider = xw4Var5;
        this.analyticsInteractorProvider = xw4Var6;
        this.monetizationGateProvider = xw4Var7;
    }

    public static MonetizationViewModel_Factory create(xw4 xw4Var, xw4 xw4Var2, xw4 xw4Var3, xw4 xw4Var4, xw4 xw4Var5, xw4 xw4Var6, xw4 xw4Var7) {
        return new MonetizationViewModel_Factory(xw4Var, xw4Var2, xw4Var3, xw4Var4, xw4Var5, xw4Var6, xw4Var7);
    }

    public static MonetizationViewModel newInstance(PaymentRepository paymentRepository, PurchaseInteractor purchaseInteractor, WordLimitEngine wordLimitEngine, SubscriptionsClient subscriptionsClient, SharedPrefsManager sharedPrefsManager, AnalyticsInteractor analyticsInteractor, MonetizationGate monetizationGate) {
        return new MonetizationViewModel(paymentRepository, purchaseInteractor, wordLimitEngine, subscriptionsClient, sharedPrefsManager, analyticsInteractor, monetizationGate);
    }

    @Override // p000.yw4
    public MonetizationViewModel get() {
        return newInstance((PaymentRepository) this.paymentRepositoryProvider.get(), (PurchaseInteractor) this.purchaseInteractorProvider.get(), (WordLimitEngine) this.wordLimitEngineProvider.get(), (SubscriptionsClient) this.subscriptionsClientProvider.get(), (SharedPrefsManager) this.sharedPrefsManagerProvider.get(), (AnalyticsInteractor) this.analyticsInteractorProvider.get(), (MonetizationGate) this.monetizationGateProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel_HiltModules.java =====
package com.wispr.p010ui.payment.monetization;

import p000.dp6;

/* loaded from: classes3.dex */
public final class MonetizationViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(MonetizationViewModel monetizationViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private MonetizationViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.payment.monetization;

/* loaded from: classes3.dex */
public final class MonetizationViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static MonetizationViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.monetization.MonetizationViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.p010ui.payment.monetization.MonetizationViewModel_HiltModules;
import p000.mv3;
import p000.xw4;

/* loaded from: classes3.dex */
public final class MonetizationViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static MonetizationViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return mv3.f31648a;
    }

    public static boolean provide() {
        return MonetizationViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/MonetizationViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.payment.monetization;

/* loaded from: classes3.dex */
public final class MonetizationViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static MonetizationViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.payment.monetization.MonetizationViewModel";
}

// ===== FILE: com/wispr/p010ui/payment/monetization/PaywallRequest.java =====
package com.wispr.p010ui.payment.monetization;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.db0;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/PaywallRequest;", "", "offeringId", "", "<init>", "(Ljava/lang/String;)V", "getOfferingId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PaywallRequest {
    public static final int $stable = 0;
    private final String offeringId;

    public PaywallRequest(String str) {
        str.getClass();
        this.offeringId = str;
    }

    public static /* synthetic */ PaywallRequest copy$default(PaywallRequest paywallRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paywallRequest.offeringId;
        }
        return paywallRequest.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOfferingId() {
        return this.offeringId;
    }

    public final PaywallRequest copy(String offeringId) {
        offeringId.getClass();
        return new PaywallRequest(offeringId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaywallRequest) && Intrinsics.m14858c(this.offeringId, ((PaywallRequest) other).offeringId);
    }

    public final String getOfferingId() {
        return this.offeringId;
    }

    public int hashCode() {
        return this.offeringId.hashCode();
    }

    public String toString() {
        return db0.m9160j("PaywallRequest(offeringId=", this.offeringId, ")");
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/UpgradeToProSettingsItemKt.java =====
package com.wispr.p010ui.payment.monetization;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0425q;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.components.ShimmerPlaceholderKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.settings.SettingsItemKt;
import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C3895y4;
import p000.av3;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.hc6;
import p000.ib2;
import p000.ic6;
import p000.ls2;
import p000.ly0;
import p000.mp6;
import p000.nf4;
import p000.ol0;
import p000.qc4;
import p000.ql0;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\t\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0012²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "UpgradeToProSettingsItem", "(Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "UpgradeToProRow", "UpgradeToProRowPreview", "(Lyo0;I)V", "UpgradeToProRowLargeFontPreview", "Lbf1;", "PlaceholderHeight", "F", "Lcom/wispr/payment/repository/PlanState;", "planState", "Lcom/wispr/payment/subscription/StoreEntitlement;", "entitlement", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UpgradeToProSettingsItemKt {
    private static final float PlaceholderHeight;

    static {
        DpSize dpSize = DpSize.INSTANCE;
        PlaceholderHeight = dpSize.m22712getMediumD9Ej5fM() + dpSize.m22709getHugeD9Ej5fM();
    }

    private static final void UpgradeToProRow(Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function02;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2099489750);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        int i5 = 16;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            if (i4 != 0) {
                av3Var = xu3Var;
            }
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, av3Var);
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
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
            function02 = function0;
            SettingsItemKt.SettingsItem(xe4.m20884w(gp0Var, C1966R.string.settings_upgrade_title), function02, null, xe4.m20884w(gp0Var, C1966R.string.settings_upgrade_description), false, gp0Var, (i3 << 3) & 112, 20);
            gp0Var.m11854q(true);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(i5);
            c3895y4.f42989e = function02;
            c3895y4.f42990i = av3Var;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeToProRow$lambda$1(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        UpgradeToProRow(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void UpgradeToProRowLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-306112435);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(15);
                gp0Var.m11851o0(m11815Q);
            }
            UpgradeToProRow((Function0) m11815Q, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(8);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeToProRowLargeFontPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        UpgradeToProRowLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void UpgradeToProRowPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-885365585);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(16);
                gp0Var.m11851o0(m11815Q);
            }
            UpgradeToProRow((Function0) m11815Q, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(9);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeToProRowPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        UpgradeToProRowPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void UpgradeToProSettingsItem(Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        av3 av3Var3;
        gp0 gp0Var;
        t05 m11860u;
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1993479086);
        int i5 = 2;
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? 32 : 16;
            i4 = i3;
            if (gp0Var2.m11817V(i4 & 1, (i4 & 19) == 18)) {
                gp0 gp0Var3 = gp0Var2;
                gp0Var3.m11820Y();
                av3Var3 = av3Var2;
                gp0Var = gp0Var3;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3Var3 = i6 != 0 ? xu3Var : av3Var2;
                if (((Boolean) gp0Var2.m11840j(AbstractC0425q.f4909a)).booleanValue()) {
                    t05 m11860u2 = gp0Var2.m11860u();
                    if (m11860u2 != null) {
                        C3895y4 c3895y4 = new C3895y4(14);
                        c3895y4.f42989e = function0;
                        c3895y4.f42990i = av3Var3;
                        c3895y4.f42991v = i;
                        c3895y4.f42992w = i2;
                        VarHandle.storeStoreFence();
                        m11860u2.f38135d = c3895y4;
                        return;
                    }
                    return;
                }
                mp6 m19815a = uh3.m19815a(gp0Var2);
                if (m19815a == null) {
                    ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                gp0 gp0Var4 = gp0Var2;
                MonetizationViewModel monetizationViewModel = (MonetizationViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(MonetizationViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                uy3 m1665b = AbstractC0498a.m1665b(monetizationViewModel.getPlanState(), gp0Var4, 0);
                uy3 m1665b2 = AbstractC0498a.m1665b(monetizationViewModel.getStoreEntitlement(), gp0Var4, 0);
                boolean m11832f = gp0Var4.m11832f(UpgradeToProSettingsItem$lambda$1(m1665b)) | gp0Var4.m11832f(UpgradeToProSettingsItem$lambda$2(m1665b2));
                Object m11815Q = gp0Var4.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                if (m11832f || m11815Q == tf6Var) {
                    m11815Q = Boolean.valueOf(UpsellPolicy.INSTANCE.isEligible(UpgradeToProSettingsItem$lambda$1(m1665b), UpgradeToProSettingsItem$lambda$2(m1665b2)));
                    gp0Var4.m11851o0(m11815Q);
                }
                if (((Boolean) m11815Q).booleanValue()) {
                    gp0Var4.m11831e0(-177964671);
                    boolean m11836h = gp0Var4.m11836h(monetizationViewModel) | ((i4 & 14) == 4);
                    Object m11815Q2 = gp0Var4.m11815Q();
                    Object obj = m11815Q2;
                    if (m11836h || m11815Q2 == tf6Var) {
                        ly0 ly0Var = new ly0(i5);
                        ly0Var.f30652e = monetizationViewModel;
                        ly0Var.f30653i = function0;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(ly0Var);
                        obj = ly0Var;
                    }
                    UpgradeToProRow((Function0) obj, av3Var3, gp0Var4, i4 & 112, 0);
                    gp0Var4.m11854q(false);
                    gp0Var = gp0Var4;
                } else if (UpgradeToProSettingsItem$lambda$1(m1665b) instanceof PlanState.PlanLoading) {
                    gp0Var4.m11831e0(-177952427);
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var4, 0);
                    int hashCode = Long.hashCode(gp0Var4.f19555T);
                    gj4 m11844l = gp0Var4.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var4, av3Var3);
                    vo0.f40536a.getClass();
                    Function0 function02 = C0370d.f4407b;
                    gp0Var4.m11839i0();
                    if (gp0Var4.f19554S) {
                        gp0Var4.m11842k(function02);
                    } else {
                        gp0Var4.m11857r0();
                    }
                    ha4.m12129z(gp0Var4, m17638a, C0370d.f4412g);
                    ha4.m12129z(gp0Var4, m11844l, C0370d.f4411f);
                    ha4.m12122s(gp0Var4, Integer.valueOf(hashCode), C0370d.f4415j);
                    ha4.m12126w(gp0Var4, C0370d.f4416k);
                    ha4.m12129z(gp0Var4, m1010d, C0370d.f4409d);
                    nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
                    ShimmerPlaceholderKt.ShimmerPlaceholder(AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), PlaceholderHeight), ThemeKt.getDefaultMediumRoundedCornerShape(), false, gp0Var4, 6, 4);
                    gp0 gp0Var5 = gp0Var4;
                    gp0Var5.m11854q(true);
                    gp0Var5.m11854q(false);
                    gp0Var = gp0Var5;
                } else {
                    gp0Var4.m11831e0(-177941834);
                    gp0Var4.m11854q(false);
                    gp0Var = gp0Var4;
                }
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3895y4 c3895y42 = new C3895y4(15);
                c3895y42.f42989e = function0;
                c3895y42.f42990i = av3Var3;
                c3895y42.f42991v = i;
                c3895y42.f42992w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3895y42;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        i4 = i3;
        if (gp0Var2.m11817V(i4 & 1, (i4 & 19) == 18)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeToProSettingsItem$lambda$0(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        UpgradeToProSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final PlanState UpgradeToProSettingsItem$lambda$1(zt5 zt5Var) {
        return (PlanState) zt5Var.getValue();
    }

    private static final StoreEntitlement UpgradeToProSettingsItem$lambda$2(zt5 zt5Var) {
        return (StoreEntitlement) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeToProSettingsItem$lambda$4$0(MonetizationViewModel monetizationViewModel, Function0 function0) {
        monetizationViewModel.onUpgradeEntryTapped(MonetizationViewModel.CTA_SETTINGS_UPGRADE, MonetizationViewModel.ENTRY_SETTINGS);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpgradeToProSettingsItem$lambda$6(Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        UpgradeToProSettingsItem(function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/payment/monetization/UpsellPolicy.java =====
package com.wispr.p010ui.payment.monetization;

import com.wispr.payment.repository.PlanState;
import com.wispr.payment.subscription.StoreEntitlement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000.ra0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tÊ\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, m14736d2 = {"Lcom/wispr/ui/payment/monetization/UpsellPolicy;", "", "<init>", "()V", "isEligible", "", "planState", "Lcom/wispr/payment/repository/PlanState;", "entitlement", "Lcom/wispr/payment/subscription/StoreEntitlement;", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class UpsellPolicy {
    public static final int $stable = 0;
    public static final UpsellPolicy INSTANCE = new UpsellPolicy();

    private UpsellPolicy() {
    }

    public final boolean isEligible(PlanState planState, StoreEntitlement entitlement) {
        planState.getClass();
        if (entitlement != null && entitlement.isProActive()) {
            return false;
        }
        if (planState instanceof PlanState.PlanLoaded) {
            return ((PlanState.PlanLoaded) planState).isBasic();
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
