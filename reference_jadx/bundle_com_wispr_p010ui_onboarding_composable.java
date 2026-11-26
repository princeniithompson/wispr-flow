
// ===== FILE: com/wispr/p010ui/onboarding/composable/AccessibilityGhostGuideComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.data.flowbar.GhostKind;
import com.wispr.design.DpSize;
import com.wispr.design.components.GuideSteps;
import com.wispr.design.components.NumberedStepsPanelKt;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.C2391g3;
import p000.C3780v3;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.qa7;
import p000.qn3;
import p000.t05;
import p000.vo0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\n\u001a\u000f\u0010\r\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\n\u001a\u000f\u0010\u000e\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m14736d2 = {"Lcom/wispr/data/flowbar/GhostKind;", "kind", "", "needsAutostart", "Lav3;", "modifier", "", "AccessibilityGhostGuideComposable", "(Lcom/wispr/data/flowbar/GhostKind;ZLav3;Lyo0;II)V", "AccessibilityGhostGuideRestartPendingPreview", "(Lyo0;I)V", "AccessibilityGhostGuideUserLockedPreview", "AccessibilityGhostGuideUserLockedPixelPreview", "AccessibilityGhostGuideDarkPreview", "AccessibilityGhostGuideLargeFontPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityGhostGuideComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccessibilityGhostGuideComposable(GhostKind ghostKind, boolean z, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        t05 m11860u;
        ghostKind.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1071141668);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(ghostKind.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11834g(z) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? y13.f42929j : 128;
            if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
                i4 = 0;
                gp0Var.m11820Y();
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
                String m20884w = xe4.m20884w(gp0Var, C1966R.string.accessibility_ghost_guide_step_autostart);
                String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.accessibility_ghost_guide_step_off);
                String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.accessibility_ghost_guide_step_on);
                boolean m11832f = ((i3 & 112) == 32) | ((i3 & 14) == 4) | gp0Var.m11832f(m20884w) | gp0Var.m11832f(m20884w2) | gp0Var.m11832f(m20884w3);
                Object m11815Q = gp0Var.m11815Q();
                if (m11832f || m11815Q == xo0.f42596a) {
                    m11815Q = (ghostKind == GhostKind.UserLocked && z) ? GuideSteps.INSTANCE.m6060of(m20884w, m20884w2, m20884w3) : GuideSteps.INSTANCE.m6060of(m20884w2, m20884w3);
                    gp0Var.m11851o0(m11815Q);
                }
                GuideSteps guideSteps = (GuideSteps) m11815Q;
                av3 then = av3Var3.then(AbstractC0119b.f2069c);
                qn3 m20769d = x40.m20769d(g26.f18678L, false);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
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
                i4 = 0;
                NumberedStepsPanelKt.m22748NumberedStepsPaneloYZfOzg(xe4.m20884w(gp0Var, C1966R.string.accessibility_ghost_guide_title), guideSteps, qa7.m18207Q(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()), 0L, 0L, 0L, gp0Var, 0, 56);
                gp0Var.m11854q(true);
                av3Var2 = av3Var3;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3780v3 c3780v3 = new C3780v3(i4);
                c3780v3.f40072A = ghostKind;
                c3780v3.f40075i = z;
                c3780v3.f40074e = av3Var2;
                c3780v3.f40076v = i;
                c3780v3.f40077w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3780v3;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityGhostGuideComposable$lambda$2(GhostKind ghostKind, boolean z, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilityGhostGuideComposable(ghostKind, z, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AccessibilityGhostGuideDarkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1339100501);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AccessibilityGhostGuideComposable(GhostKind.RestartPending, false, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(11);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityGhostGuideDarkPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AccessibilityGhostGuideDarkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityGhostGuideLargeFontPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-958985969);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AccessibilityGhostGuideComposable(GhostKind.UserLocked, true, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(8);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityGhostGuideLargeFontPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AccessibilityGhostGuideLargeFontPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityGhostGuideRestartPendingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1465801383);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AccessibilityGhostGuideComposable(GhostKind.RestartPending, false, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(10);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityGhostGuideRestartPendingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AccessibilityGhostGuideRestartPendingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityGhostGuideUserLockedPixelPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(360691510);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AccessibilityGhostGuideComposable(GhostKind.UserLocked, false, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(12);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityGhostGuideUserLockedPixelPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AccessibilityGhostGuideUserLockedPixelPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityGhostGuideUserLockedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1811777900);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AccessibilityGhostGuideComposable(GhostKind.UserLocked, true, null, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(9);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityGhostGuideUserLockedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AccessibilityGhostGuideUserLockedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/AccessibilityInstructionStep.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.data.privacy.AudioSharingTelemetry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/AccessibilityInstructionStep;", "", AudioSharingTelemetry.Content.TEXT, "", "showsCard", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getShowsCard", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccessibilityInstructionStep {
    public static final int $stable = 0;
    private final boolean showsCard;
    private final String text;

    public AccessibilityInstructionStep(String str, boolean z) {
        str.getClass();
        this.text = str;
        this.showsCard = z;
    }

    public static /* synthetic */ AccessibilityInstructionStep copy$default(AccessibilityInstructionStep accessibilityInstructionStep, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = accessibilityInstructionStep.text;
        }
        if ((i & 2) != 0) {
            z = accessibilityInstructionStep.showsCard;
        }
        return accessibilityInstructionStep.copy(str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowsCard() {
        return this.showsCard;
    }

    public final AccessibilityInstructionStep copy(String text, boolean showsCard) {
        text.getClass();
        return new AccessibilityInstructionStep(text, showsCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessibilityInstructionStep)) {
            return false;
        }
        AccessibilityInstructionStep accessibilityInstructionStep = (AccessibilityInstructionStep) other;
        return Intrinsics.m14858c(this.text, accessibilityInstructionStep.text) && this.showsCard == accessibilityInstructionStep.showsCard;
    }

    public final boolean getShowsCard() {
        return this.showsCard;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showsCard) + (this.text.hashCode() * 31);
    }

    public String toString() {
        return "AccessibilityInstructionStep(text=" + this.text + ", showsCard=" + this.showsCard + ")";
    }

    public /* synthetic */ AccessibilityInstructionStep(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/AccessibilityLegalComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2266e4;
import p000.C2302f3;
import p000.C2317fi;
import p000.C2391g3;
import p000.C3685so;
import p000.C3775uz;
import p000.av3;
import p000.b22;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.dd0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ir5;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.u26;
import p000.v12;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001a5\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\n\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000b\u0010\t\u001a\u000f\u0010\f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onAgreeClick", "onNotNowClick", "AccessibilityLegalComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "AccessibilityLegalSmallPreview", "(Lyo0;I)V", "AccessibilityLegalPreview", "AccessibilityLegalFoldPreview", "AccessibilityLegalTabletPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityLegalComposableKt {
    public static final void AccessibilityLegalComposable(av3 av3Var, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function03;
        Function0<Unit> function04;
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1175813429);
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
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function02) ? y13.f42929j : 128;
        }
        int i5 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            t10 t10Var = g26.f18686T;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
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
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            av3 av3Var4 = av3Var3;
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            int i6 = i3;
            av3 m19692R = u26.m19692R(ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true), u26.m19690P(gp0Var), true, true);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m19692R, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var, 0);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18209S);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a2, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            h76.m12055d("Accessibility Permissions Required", null, ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var, 6, 0, 131066);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            av3 m18207Q = qa7.m18207Q(nx3.m17272q(AbstractC0119b.m626e(xu3Var, 1.0f), dd0.m9307f(4294046193L), ThemeKt.getDefaultLargeRoundedCornerShape()), dpSize.m22710getLargeD9Ej5fM());
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18207Q);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d3, function24);
            C2317fi c2317fi = new C2317fi();
            b22 b22Var = b22.f7394N;
            c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("Accessibility Permission Required");
            c2317fi.m10550d();
            c2317fi.m10549c("\nWispr Flow needs access to your device's accessibility features to insert your voice dictations directly into other apps.");
            c2317fi.m10549c("\n\n");
            c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("We limit what we access");
            c2317fi.m10550d();
            c2317fi.m10549c("\nWispr Flow uses information like the app/website you’re in to format your dictations as emails or messages, and appears if a text field is active. We do not appear in sensitive fields, such as credit card forms or password fields.");
            c2317fi.m10549c("\n\n");
            c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("We respect your privacy");
            c2317fi.m10550d();
            c2317fi.m10549c("\nYou can control whether your data is used to improve models. If opted out, no transcription data will be used to evaluate, train, or improve AI models.");
            c2317fi.m10549c("\n\n");
            c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("Why Wispr Flow needs this");
            c2317fi.m10550d();
            c2317fi.m10549c("\nWispr Flow inserts your voice dictations directly into emails, messages, documents, and other apps. To insert text accurately, we need permission to access your screen.");
            c2317fi.m10549c("\n\n");
            c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("What Wispr Flow accesses");
            c2317fi.m10550d();
            c2317fi.m10549c("\n• The text visible on your screen and the layout of text fields (to detect where to insert your voice)");
            c2317fi.m10549c("\n• The name and URL of apps and websites you're using (to understand context e.g. if you're in Gmail, we format as an email)");
            c2317fi.m10549c("\n• Limited text box contents from the active app to improve transcription — for example, identifying the names of a recipient of an email");
            c2317fi.m10549c("\n• Information about the input field, to prevent Wispr Flow from appearing in sensitive applications such as banking apps and password fields");
            c2317fi.m10549c("\n\n");
            c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("How we protect your data");
            c2317fi.m10550d();
            c2317fi.m10549c("\n• Wispr Flow does NOT insert text into passwords or credit card fields");
            c2317fi.m10549c("\n• Wispr Flow does NOT appear in banking apps or password managers");
            c2317fi.m10549c("\n• You can control whether your data is used to improve models. If opted out, no transcription data will be used to evaluate, train, or improve AI models.");
            c2317fi.m10549c("\n• You can turn this off anytime in Settings");
            h76.m12056e(c2317fi.m10555i(), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, OnboardingStepComposableKt.getDescriptionStyle(), gp0Var, 0, 0, 262142);
            gp0Var.m11854q(true);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            gp0Var.m11854q(true);
            av3 m18209S2 = qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22715getSmallD9Ej5fM(), 0.0f, 2);
            ql0 m17638a3 = ol0.m17638a(c3685so, g26.f18687U, gp0Var, 48);
            int hashCode4 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l4 = gp0Var.m11844l();
            av3 m1010d4 = AbstractC0308b.m1010d(gp0Var, m18209S2);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a3, function2);
            ha4.m12129z(gp0Var, m11844l4, function22);
            db0.m9173w(hashCode4, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d4, function24);
            gp0Var = gp0Var;
            i5 = 0;
            ButtonComponentsKt.OnboardingButton(null, false, "Agree", function0, gp0Var, ((i6 << 6) & 7168) | 384, 3);
            function03 = function0;
            AbstractC2387g.m11501w(dpSize, xu3Var, gp0Var);
            function04 = function02;
            ButtonComponentsKt.OnboardingSecondaryButton(null, false, "Not now", function04, gp0Var, ((i6 << 3) & 7168) | 384, 3);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            function03 = function0;
            function04 = function02;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2266e4 c2266e4 = new C2266e4(i5);
            c2266e4.f16567v = av3Var2;
            c2266e4.f16565e = function03;
            c2266e4.f16566i = function04;
            c2266e4.f16568w = i;
            c2266e4.f16563A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2266e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalComposable$lambda$1(av3 av3Var, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilityLegalComposable(av3Var, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AccessibilityLegalFoldPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1431514142);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(14);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(15);
                gp0Var.m11851o0(m11815Q2);
            }
            AccessibilityLegalComposable(null, function0, (Function0) m11815Q2, gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(16);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalFoldPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccessibilityLegalFoldPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityLegalPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1940201373);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(12);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(13);
                gp0Var.m11851o0(m11815Q2);
            }
            AccessibilityLegalComposable(null, function0, (Function0) m11815Q2, gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(15);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccessibilityLegalPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityLegalSmallPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(104328174);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(10);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(11);
                gp0Var.m11851o0(m11815Q2);
            }
            AccessibilityLegalComposable(null, function0, (Function0) m11815Q2, gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(14);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalSmallPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccessibilityLegalSmallPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityLegalTabletPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-985391267);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(8);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(9);
                gp0Var.m11851o0(m11815Q2);
            }
            AccessibilityLegalComposable(null, function0, (Function0) m11815Q2, gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(13);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalTabletPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        AccessibilityLegalTabletPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/AccessibilityPermissionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import android.content.Intent;
import androidx.compose.animation.AbstractC0046a;
import androidx.compose.animation.AbstractC0067i;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC3839wo;
import p000.C0006a5;
import p000.C0634b5;
import p000.C2302f3;
import p000.C2391g3;
import p000.C2443hi;
import p000.C3421m4;
import p000.C3498o4;
import p000.C3544p4;
import p000.C3581q4;
import p000.C3618r4;
import p000.C3665s4;
import p000.C3705t4;
import p000.C3743u4;
import p000.C3781v4;
import p000.C3819w4;
import p000.C3856x4;
import p000.C3895y4;
import p000.C3932z4;
import p000.InterfaceC3511oh;
import p000.am1;
import p000.av3;
import p000.ay3;
import p000.b22;
import p000.b50;
import p000.ba4;
import p000.c86;
import p000.db0;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h76;
import p000.ha4;
import p000.hx0;
import p000.i13;
import p000.lg1;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.si1;
import p000.sx2;
import p000.t05;
import p000.t40;
import p000.tf4;
import p000.tf6;
import p000.tj1;
import p000.u10;
import p000.u26;
import p000.ug4;
import p000.uy3;
import p000.v10;
import p000.v63;
import p000.vo0;
import p000.wg4;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001aa\u0010\u0018\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010!\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010$\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\"2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0002H\u0003¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010)\u001a\u00020\u0013H\u0003¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\u0013H\u0003¢\u0006\u0004\b+\u0010*\u001a\u0017\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u000fH\u0003¢\u0006\u0004\b-\u0010.\u001a\u000f\u0010/\u001a\u00020\u0013H\u0003¢\u0006\u0004\b/\u0010*\u001a\u000f\u00100\u001a\u00020\u0013H\u0003¢\u0006\u0004\b0\u0010*\u001a\u000f\u00101\u001a\u00020\u0013H\u0003¢\u0006\u0004\b1\u0010*\"\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010:\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00106\"\u0014\u0010;\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00106\"\u0014\u0010<\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00106\"\u0014\u0010=\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106\"\u0014\u0010?\u001a\u00020>8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u00106\"\u0014\u0010@\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010A\"\u0014\u0010B\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010A\"\u0014\u0010C\u001a\u00020>8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u00106\"\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006K²\u0006\u000e\u0010G\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010H\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020>8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010J\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "manufacturer", "", "accessibilityPermissionStepOneLabel", "(Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;)Ljava/lang/String;", "", "Lcom/wispr/ui/onboarding/composable/AccessibilityInstructionStep;", "accessibilityPermissionInstructionSteps", "(Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;)Ljava/util/List;", "", "durationMs", "Lam1;", "stepEnterTransition", "(I)Lam1;", "Lzt5;", "", "hasAccessibilityPermission", "accessibilityShortcutEnabled", "Lkotlin/Function0;", "", "launchAccessibilitySettings", "onAccessibilityShortcutError", "accessibilityPermissionGranted", "manufacturerOverride", "AccessibilityPermissionComposable", "(Lzt5;Lzt5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;Lyo0;II)V", "number", AudioSharingTelemetry.Content.TEXT, "Lwk0;", "textColor", "content", "InstructionStep-cf5BqRc", "(ILjava/lang/String;JLkotlin/jvm/functions/Function2;Lyo0;II)V", "InstructionStep", "Lav3;", "modifier", "ShortcutEnabledComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "label", "DownloadedAppsMockCard", "(Ljava/lang/String;Lyo0;I)V", "WisprFlowToggleMockCard", "(Lyo0;I)V", "ShortcutWarningMockCard", "isOn", "MockToggleSwitch", "(ZLyo0;I)V", "AccessibilityPermPreview", "AccessibilityPermXiaomiPreview", "AccessibilityPermShortcutEnabledPreview", "Le95;", "MockCardShape", "Le95;", "MockCardBackground", "J", "Lbf1;", "MockCardWidth", "F", "MockInnerCardBackground", "MockToggleGreen", "MockToggleTrackGray", "RedX", "", "HOLD_DURATION_MS", "ANIMATION_DURATION_MS", "I", "TAP_ANIMATION_DURATION_MS", "TAP_DEBOUNCE_MS", "Lc86;", "stepTextStyle", "Lc86;", "currentStep", "lastAdvanceWasTap", "lastTapTime", "hasAdvancedOnGrant", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityPermissionComposableKt {
    private static final int ANIMATION_DURATION_MS = 300;
    private static final long HOLD_DURATION_MS = 800;
    private static final int TAP_ANIMATION_DURATION_MS = 50;
    private static final long TAP_DEBOUNCE_MS = 50;
    private static final e95 MockCardShape = f95.m10457b(6.0f);
    private static final long MockCardBackground = dd0.m9307f(4294046193L);
    private static final float MockCardWidth = 240.0f;
    private static final long MockInnerCardBackground = dd0.m9307f(4294769918L);
    private static final long MockToggleGreen = dd0.m9307f(4281648985L);
    private static final long MockToggleTrackGray = dd0.m9307f(4292927712L);
    private static final long RedX = dd0.m9307f(4293212469L);
    private static final c86 stepTextStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), 0, 0, b22.f7393M, null, 0, ba4.m2351j(24), null, 16646139);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceProtectionManager.Manufacturer.values().length];
            try {
                iArr[DeviceProtectionManager.Manufacturer.SAMSUNG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceProtectionManager.Manufacturer.VIVO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceProtectionManager.Manufacturer.MOTOROLA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void AccessibilityPermPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-670341152);
        int i2 = 17;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Boolean bool = Boolean.FALSE;
            wg4 m985g = AbstractC0302h.m985g(bool);
            wg4 m985g2 = AbstractC0302h.m985g(bool);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(24);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(16);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new C2302f3(i2);
                gp0Var.m11851o0(m11815Q3);
            }
            AccessibilityPermissionComposable(m985g, m985g2, function0, function02, (Function0) m11815Q3, DeviceProtectionManager.Manufacturer.GOOGLE, gp0Var, 224640, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(i2);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        AccessibilityPermPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityPermShortcutEnabledPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1067414597);
        int i2 = 21;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Boolean bool = Boolean.TRUE;
            wg4 m985g = AbstractC0302h.m985g(bool);
            wg4 m985g2 = AbstractC0302h.m985g(bool);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(i2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(22);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new C2302f3(23);
                gp0Var.m11851o0(m11815Q3);
            }
            AccessibilityPermissionComposable(m985g, m985g2, function0, function02, (Function0) m11815Q3, null, gp0Var, 28032, 32);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(i2);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermShortcutEnabledPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        AccessibilityPermShortcutEnabledPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AccessibilityPermXiaomiPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1051470715);
        int i2 = 20;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Boolean bool = Boolean.FALSE;
            wg4 m985g = AbstractC0302h.m985g(bool);
            wg4 m985g2 = AbstractC0302h.m985g(bool);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2302f3(18);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2302f3(19);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new C2302f3(i2);
                gp0Var.m11851o0(m11815Q3);
            }
            AccessibilityPermissionComposable(m985g, m985g2, function0, function02, (Function0) m11815Q3, DeviceProtectionManager.Manufacturer.XIAOMI, gp0Var, 224640, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(i2);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermXiaomiPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        AccessibilityPermXiaomiPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccessibilityPermissionComposable(zt5 zt5Var, zt5 zt5Var2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, DeviceProtectionManager.Manufacturer manufacturer, yo0 yo0Var, int i, int i2) {
        int i3;
        int i4;
        DeviceProtectionManager.Manufacturer manufacturer2;
        gp0 gp0Var;
        t05 m11860u;
        int i5;
        int i6;
        uy3 uy3Var;
        uy3 uy3Var2;
        ?? r9;
        Object obj;
        Function0<Unit> function04 = function0;
        Function0<Unit> function05 = function03;
        zt5Var.getClass();
        zt5Var2.getClass();
        function04.getClass();
        function02.getClass();
        function05.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1728445535);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(zt5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11832f(zt5Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function04) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var2.m11836h(function05) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i7 = i2 & 32;
        int i8 = 196608;
        if (i7 == 0) {
            if ((196608 & i) == 0) {
                i8 = gp0Var2.m11828d(manufacturer == null ? -1 : manufacturer.ordinal()) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            }
            if (gp0Var2.m11817V(i3 & 1, (74899 & i3) == 74898)) {
                i4 = 1;
                gp0Var2.m11820Y();
                manufacturer2 = manufacturer;
                gp0Var = gp0Var2;
            } else {
                DeviceProtectionManager.Manufacturer manufacturer3 = i7 != 0 ? null : manufacturer;
                boolean z = (i3 & 458752) == 131072;
                Object m11815Q = gp0Var2.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                if (z || m11815Q == tf6Var) {
                    m11815Q = manufacturer3 == null ? DeviceProtectionManager.INSTANCE.getManufacturer() : manufacturer3;
                    gp0Var2.m11851o0(m11815Q);
                }
                DeviceProtectionManager.Manufacturer manufacturer4 = (DeviceProtectionManager.Manufacturer) m11815Q;
                boolean m11828d = gp0Var2.m11828d(manufacturer4.ordinal());
                Object m11815Q2 = gp0Var2.m11815Q();
                if (m11828d || m11815Q2 == tf6Var) {
                    m11815Q2 = accessibilityPermissionInstructionSteps(manufacturer4);
                    gp0Var2.m11851o0(m11815Q2);
                }
                List list = (List) m11815Q2;
                boolean m11828d2 = gp0Var2.m11828d(manufacturer4.ordinal());
                Object m11815Q3 = gp0Var2.m11815Q();
                if (m11828d2 || m11815Q3 == tf6Var) {
                    m11815Q3 = accessibilityPermissionStepOneLabel(manufacturer4);
                    gp0Var2.m11851o0(m11815Q3);
                }
                String str = (String) m11815Q3;
                boolean z2 = manufacturer4 == DeviceProtectionManager.Manufacturer.XIAOMI;
                Boolean bool = (Boolean) zt5Var2.getValue();
                boolean booleanValue = bool.booleanValue();
                boolean z3 = z2;
                int i9 = i3;
                boolean m11834g = gp0Var2.m11834g(booleanValue) | ((i3 & 7168) == 2048);
                Object m11815Q4 = gp0Var2.m11815Q();
                if (m11834g || m11815Q4 == tf6Var) {
                    m11815Q4 = new C2085x6d1ce113(booleanValue, function02, null);
                    gp0Var2.m11851o0(m11815Q4);
                }
                tj1.m19490d(gp0Var2, bool, (Function2) m11815Q4);
                if (booleanValue) {
                    gp0Var2.m11831e0(-240878646);
                    Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                    boolean m11836h = gp0Var2.m11836h(context);
                    Object m11815Q5 = gp0Var2.m11815Q();
                    if (m11836h || m11815Q5 == tf6Var) {
                        r9 = 0;
                        C3665s4 c3665s4 = new C3665s4(false ? 1 : 0);
                        c3665s4.f37142e = context;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c3665s4);
                        obj = c3665s4;
                    } else {
                        r9 = 0;
                        obj = m11815Q5;
                    }
                    ShortcutEnabledComposable(null, (Function0) obj, gp0Var2, r9, 1);
                    gp0Var2.m11854q(r9);
                    t05 m11860u2 = gp0Var2.m11860u();
                    if (m11860u2 != null) {
                        C3705t4 c3705t4 = new C3705t4(r9);
                        c3705t4.f38228e = zt5Var;
                        c3705t4.f38229i = zt5Var2;
                        c3705t4.f38230v = function04;
                        c3705t4.f38231w = function02;
                        c3705t4.f38223A = function05;
                        c3705t4.f38224B = manufacturer3;
                        c3705t4.f38225L = i;
                        c3705t4.f38226M = i2;
                        VarHandle.storeStoreFence();
                        m11860u2.f38135d = c3705t4;
                        return;
                    }
                    return;
                }
                gp0Var2.m11831e0(-240393341);
                gp0Var2.m11854q(false);
                int size = list.size();
                Object m11815Q6 = gp0Var2.m11815Q();
                if (m11815Q6 == tf6Var) {
                    m11815Q6 = AbstractC0302h.m985g(0);
                    gp0Var2.m11851o0(m11815Q6);
                }
                uy3 uy3Var3 = (uy3) m11815Q6;
                Object m11815Q7 = gp0Var2.m11815Q();
                if (m11815Q7 == tf6Var) {
                    m11815Q7 = AbstractC0302h.m985g(Boolean.FALSE);
                    gp0Var2.m11851o0(m11815Q7);
                }
                uy3 uy3Var4 = (uy3) m11815Q7;
                boolean z4 = AccessibilityPermissionComposable$lambda$7(uy3Var3) >= 1;
                boolean z5 = AccessibilityPermissionComposable$lambda$7(uy3Var3) >= 2;
                DeviceProtectionManager.Manufacturer manufacturer5 = manufacturer3;
                boolean z6 = list.size() > 3;
                boolean z7 = z6 && AccessibilityPermissionComposable$lambda$7(uy3Var3) >= 3;
                boolean z8 = AccessibilityPermissionComposable$lambda$7(uy3Var3) >= size;
                int i10 = AccessibilityPermissionComposable$lambda$10(uy3Var4) ? 50 : 300;
                Object m11815Q8 = gp0Var2.m11815Q();
                if (m11815Q8 == tf6Var) {
                    m11815Q8 = new ug4(0L);
                    gp0Var2.m11851o0(m11815Q8);
                }
                gy3 gy3Var = (gy3) m11815Q8;
                Integer valueOf = Integer.valueOf(AccessibilityPermissionComposable$lambda$7(uy3Var3));
                boolean m11828d3 = gp0Var2.m11828d(size) | gp0Var2.m11828d(i10);
                Object m11815Q9 = gp0Var2.m11815Q();
                if (m11828d3 || m11815Q9 == tf6Var) {
                    m11815Q9 = new C2086x6d1cec56(size, i10, uy3Var3, uy3Var4, null);
                    i5 = size;
                    i6 = i10;
                    uy3Var = uy3Var3;
                    uy3Var2 = uy3Var4;
                    gp0Var2.m11851o0(m11815Q9);
                } else {
                    i6 = i10;
                    i5 = size;
                    uy3Var = uy3Var3;
                    uy3Var2 = uy3Var4;
                }
                tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q9);
                Object m11815Q10 = gp0Var2.m11815Q();
                if (m11815Q10 == tf6Var) {
                    m11815Q10 = t40.m19335d();
                    gp0Var2.m11851o0(m11815Q10);
                }
                ay3 ay3Var = (ay3) m11815Q10;
                FillElement fillElement = AbstractC0119b.f2069c;
                boolean z9 = z8;
                av3 m19692R = u26.m19692R(fillElement, u26.m19690P(gp0Var2), true, true);
                av3 av3Var = xu3.f42743d;
                if (z3) {
                    av3Var = qa7.m18211U(av3Var, MockCardWidth, MockCardWidth, MockCardWidth, DpSize.INSTANCE.m22712getMediumD9Ej5fM() + OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
                }
                av3 then = m19692R.then(av3Var);
                boolean z10 = !z9;
                boolean m11828d4 = gp0Var2.m11828d(i5);
                Object m11815Q11 = gp0Var2.m11815Q();
                Object obj2 = m11815Q11;
                if (m11828d4 || m11815Q11 == tf6Var) {
                    C3743u4 c3743u4 = new C3743u4();
                    c3743u4.f39136d = i5;
                    c3743u4.f39137e = gy3Var;
                    c3743u4.f39138i = uy3Var;
                    c3743u4.f39139v = uy3Var2;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c3743u4);
                    obj2 = c3743u4;
                }
                av3 m480b = AbstractC0074e.m480b(fillElement, ay3Var, null, z10, null, (Function0) obj2, 24);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m480b);
                vo0.f40536a.getClass();
                Function0 function06 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function06);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m20769d, C0370d.f4412g);
                ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var2, C0370d.f4416k);
                ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                C2443hi c2443hi = new C2443hi("Allow Wispr Flow to paste in your dictations");
                C2443hi c2443hi2 = new C2443hi("");
                C3781v4 c3781v4 = new C3781v4();
                c3781v4.f40103d = then;
                c3781v4.f40104e = list;
                c3781v4.f40105i = z4;
                c3781v4.f40106v = i6;
                c3781v4.f40107w = z5;
                c3781v4.f40100A = z6;
                c3781v4.f40101B = z7;
                c3781v4.f40102L = str;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(-597711440, c3781v4, gp0Var2);
                C3819w4 c3819w4 = new C3819w4(0);
                c3819w4.f40969e = z9;
                c3819w4.f40971v = i6;
                function04 = function0;
                c3819w4.f40970i = function04;
                VarHandle.storeStoreFence();
                C0303a m12497E2 = i13.m12497E(-1415463039, c3819w4, gp0Var2);
                manufacturer2 = manufacturer5;
                i4 = 1;
                OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(null, c2443hi, c2443hi2, null, false, null, null, false, m12497E, null, m12497E2, gp0Var2, 113246640, 6, 633);
                gp0 gp0Var3 = gp0Var2;
                gp0Var3.m11854q(true);
                Object m11815Q12 = gp0Var3.m11815Q();
                if (m11815Q12 == tf6Var) {
                    m11815Q12 = AbstractC0302h.m985g(Boolean.FALSE);
                    gp0Var3.m11851o0(m11815Q12);
                }
                uy3 uy3Var5 = (uy3) m11815Q12;
                if (!((Boolean) zt5Var.getValue()).booleanValue() || ((Boolean) zt5Var2.getValue()).booleanValue() || AccessibilityPermissionComposable$lambda$20(uy3Var5)) {
                    function05 = function03;
                    gp0Var3.m11831e0(-234483997);
                    gp0Var3.m11854q(false);
                    gp0Var = gp0Var3;
                } else {
                    gp0Var3.m11831e0(-234609888);
                    Unit unit = Unit.f27308a;
                    boolean z11 = (i9 & 57344) == 16384;
                    Object m11815Q13 = gp0Var3.m11815Q();
                    if (z11 || m11815Q13 == tf6Var) {
                        function05 = function03;
                        m11815Q13 = new C2087x6d1cf799(function05, uy3Var5, null);
                        gp0Var3.m11851o0(m11815Q13);
                    } else {
                        function05 = function03;
                    }
                    tj1.m19490d(gp0Var3, unit, (Function2) m11815Q13);
                    gp0Var3.m11854q(false);
                    gp0Var = gp0Var3;
                }
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3705t4 c3705t42 = new C3705t4(i4);
                c3705t42.f38228e = zt5Var;
                c3705t42.f38229i = zt5Var2;
                c3705t42.f38230v = function04;
                c3705t42.f38231w = function02;
                c3705t42.f38223A = function05;
                c3705t42.f38224B = manufacturer2;
                c3705t42.f38225L = i;
                c3705t42.f38226M = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3705t42;
                return;
            }
            return;
        }
        i3 |= i8;
        if (gp0Var2.m11817V(i3 & 1, (74899 & i3) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final boolean AccessibilityPermissionComposable$lambda$10(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccessibilityPermissionComposable$lambda$11(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final long AccessibilityPermissionComposable$lambda$13(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void AccessibilityPermissionComposable$lambda$14(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$17$0(int i, gy3 gy3Var, uy3 uy3Var, uy3 uy3Var2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - AccessibilityPermissionComposable$lambda$13(gy3Var) >= 50 && AccessibilityPermissionComposable$lambda$7(uy3Var) < i) {
            AccessibilityPermissionComposable$lambda$14(gy3Var, currentTimeMillis);
            AccessibilityPermissionComposable$lambda$11(uy3Var2, true);
            AccessibilityPermissionComposable$lambda$8(uy3Var, AccessibilityPermissionComposable$lambda$7(uy3Var) + 1);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$0(av3 av3Var, List list, boolean z, int i, boolean z2, boolean z3, boolean z4, String str, yo0 yo0Var, int i2) {
        int i3 = 0;
        int i4 = 1;
        int i5 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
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
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            String text = ((AccessibilityInstructionStep) list.get(0)).getText();
            long m3Gray = ColorKt.getM3Gray();
            C3581q4 c3581q4 = new C3581q4(i3);
            c3581q4.f35182e = str;
            VarHandle.storeStoreFence();
            m22849InstructionStepcf5BqRc(1, text, m3Gray, i13.m12497E(-1806670770, c3581q4, gp0Var), gp0Var, 3078, 0);
            am1 stepEnterTransition = stepEnterTransition(i);
            C3618r4 c3618r4 = new C3618r4(i3);
            c3618r4.f36100e = list;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-953871070, c3618r4, gp0Var);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            AbstractC0046a.m385d(columnScopeInstance, z, null, stepEnterTransition, null, null, m12497E, gp0Var, 1572870, 26);
            am1 stepEnterTransition2 = stepEnterTransition(i);
            C3618r4 c3618r42 = new C3618r4(i4);
            c3618r42.f36100e = list;
            VarHandle.storeStoreFence();
            AbstractC0046a.m385d(columnScopeInstance, z2, null, stepEnterTransition2, null, null, i13.m12497E(-920205621, c3618r42, gp0Var), gp0Var, 1572870, 26);
            if (z3) {
                gp0Var.m11831e0(1503396262);
                am1 stepEnterTransition3 = stepEnterTransition(i);
                C3618r4 c3618r43 = new C3618r4(i5);
                c3618r43.f36100e = list;
                VarHandle.storeStoreFence();
                AbstractC0046a.m385d(columnScopeInstance, z4, null, stepEnterTransition3, null, null, i13.m12497E(-1802471641, c3618r43, gp0Var), gp0Var, 1572870, 26);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1503859464);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$0$0$0(String str, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            DownloadedAppsMockCard(str, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$0$0$1(List list, InterfaceC3511oh interfaceC3511oh, yo0 yo0Var, int i) {
        interfaceC3511oh.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            m22849InstructionStepcf5BqRc(2, ((AccessibilityInstructionStep) list.get(1)).getText(), ColorKt.getNeutral800(), ComposableSingletons$AccessibilityPermissionComposableKt.INSTANCE.m22850getLambda$1049354122$ui(), gp0Var, 3078, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$0$0$2(List list, InterfaceC3511oh interfaceC3511oh, yo0 yo0Var, int i) {
        interfaceC3511oh.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            m22849InstructionStepcf5BqRc(3, ((AccessibilityInstructionStep) list.get(2)).getText(), ColorKt.getNeutral800(), ComposableSingletons$AccessibilityPermissionComposableKt.INSTANCE.getLambda$1809861919$ui(), gp0Var, 3078, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$0$0$3(List list, InterfaceC3511oh interfaceC3511oh, yo0 yo0Var, int i) {
        interfaceC3511oh.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            m22849InstructionStepcf5BqRc(4, ((AccessibilityInstructionStep) list.get(3)).getText(), ColorKt.getNeutral800(), null, gp0Var, 6, 8);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$1(boolean z, int i, Function0 function0, yo0 yo0Var, int i2) {
        int i3 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            am1 stepEnterTransition = stepEnterTransition(i);
            C0634b5 c0634b5 = new C0634b5(i3);
            c0634b5.f7458e = function0;
            VarHandle.storeStoreFence();
            AbstractC0046a.m386e(z, null, stepEnterTransition, null, null, i13.m12497E(-413497767, c0634b5, gp0Var), gp0Var, 196608, 26);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (r11 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit AccessibilityPermissionComposable$lambda$18$1$0(Function0 function0, InterfaceC3511oh interfaceC3511oh, yo0 yo0Var, int i) {
        Object obj;
        interfaceC3511oh.getClass();
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3.f42743d);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3498o4 c3498o4 = new C3498o4(i2);
            c3498o4.f32947e = function0;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3498o4);
            obj = c3498o4;
            ButtonComponentsKt.OnboardingButton(maxWidth360dp, false, "Open settings", (Function0) obj, gp0Var, 384, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$18$1$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    private static final boolean AccessibilityPermissionComposable$lambda$20(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccessibilityPermissionComposable$lambda$21(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$23(zt5 zt5Var, zt5 zt5Var2, Function0 function0, Function0 function02, Function0 function03, DeviceProtectionManager.Manufacturer manufacturer, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilityPermissionComposable(zt5Var, zt5Var2, function0, function02, function03, manufacturer, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$4$0(Context context) {
        context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionComposable$lambda$5(zt5 zt5Var, zt5 zt5Var2, Function0 function0, Function0 function02, Function0 function03, DeviceProtectionManager.Manufacturer manufacturer, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilityPermissionComposable(zt5Var, zt5Var2, function0, function02, function03, manufacturer, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AccessibilityPermissionComposable$lambda$7(uy3 uy3Var) {
        return ((Number) uy3Var.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccessibilityPermissionComposable$lambda$8(uy3 uy3Var, int i) {
        uy3Var.setValue(Integer.valueOf(i));
    }

    private static final void DownloadedAppsMockCard(String str, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(864467432);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            e95 e95Var = MockCardShape;
            av3 m18207Q = qa7.m18207Q(AbstractC0119b.m628g(AbstractC0119b.m640s(nx3.m17272q(tf4.m19418I(xu3.f42743d, 4.0f, e95Var, 0L, 0L, 28), MockCardBackground, e95Var), MockCardWidth), 40.0f), 11.0f);
            qn3 m20769d = x40.m20769d(g26.f18675B, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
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
            h76.m12055d(str, null, wk0.f41509b, null, ba4.m2351j(11), b22.f7394N, 0L, null, ba4.m2351j(17), 0, false, 0, 0, null, null, gp0Var, (i2 & 14) | 1597824, 48, 260010);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C0006a5 c0006a5 = new C0006a5(0);
            c0006a5.f147e = str;
            c0006a5.f148i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c0006a5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadedAppsMockCard$lambda$1(String str, int i, yo0 yo0Var, int i2) {
        DownloadedAppsMockCard(str, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0065  */
    /* renamed from: InstructionStep-cf5BqRc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m22849InstructionStepcf5BqRc(int i, String str, long j, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i2, int i3) {
        int i4;
        Function2<? super yo0, ? super Integer, Unit> function22;
        gp0 gp0Var;
        t05 m11860u;
        String str2 = str;
        long j2 = j;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1183115568);
        if ((i2 & 6) == 0) {
            i4 = (gp0Var2.m11828d(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var2.m11832f(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var2.m11830e(j2) ? y13.f42929j : 128;
        }
        int i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            function22 = function2;
            i4 |= gp0Var2.m11836h(function22) ? 2048 : 1024;
            if (gp0Var2.m11817V(i4 & 1, (i4 & 1171) == 1170)) {
                gp0Var = gp0Var2;
                gp0Var.m11820Y();
            } else {
                if (i5 != 0) {
                    function22 = null;
                }
                DpSize dpSize = DpSize.INSTANCE;
                float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
                xu3 xu3Var = xu3.f42743d;
                av3 m18207Q = qa7.m18207Q(xu3Var, m22712getMediumD9Ej5fM);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(14.0f), g26.f18686T, gp0Var2, 6);
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18207Q);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function0);
                } else {
                    gp0Var2.m11857r0();
                }
                Function2 function23 = C0370d.f4412g;
                ha4.m12129z(gp0Var2, m17638a, function23);
                Function2 function24 = C0370d.f4411f;
                ha4.m12129z(gp0Var2, m11844l, function24);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function25 = C0370d.f4415j;
                ha4.m12122s(gp0Var2, valueOf, function25);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var2, function1);
                Function2 function26 = C0370d.f4409d;
                ha4.m12129z(gp0Var2, m1010d, function26);
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18683Q, gp0Var2, 48);
                Function2<? super yo0, ? super Integer, Unit> function27 = function22;
                int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l2 = gp0Var2.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m626e);
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function0);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m16404a, function23);
                ha4.m12129z(gp0Var2, m11844l2, function24);
                db0.m9173w(hashCode2, gp0Var2, function25, gp0Var2, function1);
                ha4.m12129z(gp0Var2, m1010d2, function26);
                c86 c86Var = stepTextStyle;
                int i6 = i4 & 896;
                h76.m12055d(i + ".", null, j, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86Var, gp0Var2, i6, 12582912, 131066);
                int i7 = ((i4 >> 3) & 14) | i6;
                str2 = str;
                j2 = j;
                h76.m12055d(str2, qa7.m18211U(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM(), MockCardWidth, MockCardWidth, MockCardWidth, 14).then(new v63(1.0f, true)), j2, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86Var, gp0Var2, i7, 12582912, 131064);
                gp0Var = gp0Var2;
                gp0Var.m11854q(true);
                function22 = function27;
                if (function22 == null) {
                    gp0Var.m11831e0(-1039745872);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(-1039745871);
                    av3 m18211U = qa7.m18211U(xu3Var, dpSize.m22710getLargeD9Ej5fM(), MockCardWidth, MockCardWidth, MockCardWidth, 14);
                    qn3 m20769d = x40.m20769d(g26.f18716v, false);
                    int hashCode3 = Long.hashCode(gp0Var.f19555T);
                    gj4 m11844l3 = gp0Var.m11844l();
                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18211U);
                    gp0Var.m11839i0();
                    if (gp0Var.f19554S) {
                        gp0Var.m11842k(function0);
                    } else {
                        gp0Var.m11857r0();
                    }
                    ha4.m12129z(gp0Var, m20769d, function23);
                    ha4.m12129z(gp0Var, m11844l3, function24);
                    db0.m9173w(hashCode3, gp0Var, function25, gp0Var, function1);
                    ha4.m12129z(gp0Var, m1010d3, function26);
                    sx2.m19166B(0, function22, gp0Var, true, false);
                }
                gp0Var.m11854q(true);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C3932z4 c3932z4 = new C3932z4();
                c3932z4.f44039d = i;
                c3932z4.f44040e = str2;
                c3932z4.f44041i = j2;
                c3932z4.f44042v = function22;
                c3932z4.f44043w = i2;
                c3932z4.f44038A = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c3932z4;
                return;
            }
            return;
        }
        function22 = function2;
        if (gp0Var2.m11817V(i4 & 1, (i4 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstructionStep_cf5BqRc$lambda$1(int i, String str, long j, Function2 function2, int i2, int i3, yo0 yo0Var, int i4) {
        m22849InstructionStepcf5BqRc(i, str, j, function2, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void MockToggleSwitch(boolean z, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(704699856);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11834g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            long j = z ? MockToggleGreen : MockToggleTrackGray;
            v10 v10Var = z ? g26.f18679M : g26.f18675B;
            xu3 xu3Var = xu3.f42743d;
            av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, 26.0f), 14.0f);
            e95 e95Var = f95.f17898a;
            av3 m17272q = nx3.m17272q(m628g, j, e95Var);
            qn3 m20769d = x40.m20769d(v10Var, false);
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
            x40.m20766a(nx3.m17272q(AbstractC0119b.m636o(qa7.m18207Q(xu3Var, 2.0f), 10.0f), wk0.f41513f, e95Var), gp0Var, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3544p4 c3544p4 = new C3544p4();
            c3544p4.f34229d = z;
            c3544p4.f34230e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3544p4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MockToggleSwitch$lambda$1(boolean z, int i, yo0 yo0Var, int i2) {
        MockToggleSwitch(z, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void ShortcutEnabledComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1548920511);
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
        int i5 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(av3Var3, MockCardWidth, dpSize.m22712getMediumD9Ej5fM(), MockCardWidth, MockCardWidth, 13);
            av3 av3Var4 = av3Var3;
            qn3 m20769d = x40.m20769d(g26.f18718w, false);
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
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            o40.m17399e(nf4.m16963r(C1966R.drawable.ic_alert_triangle, gp0Var, 0), "Image", AbstractC0119b.m636o(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()), null, null, MockCardWidth, null, gp0Var, 56, 120);
            av3 m18211U2 = qa7.m18211U(av3Var4, MockCardWidth, dpSize.m22710getLargeD9Ej5fM(), MockCardWidth, MockCardWidth, 13);
            C2443hi c2443hi = new C2443hi("Oops, something isn't right");
            Function2<yo0, Integer, Unit> lambda$1570584594$ui = ComposableSingletons$AccessibilityPermissionComposableKt.INSTANCE.getLambda$1570584594$ui();
            C3856x4 c3856x4 = new C3856x4(i5);
            c3856x4.f42049e = function0;
            VarHandle.storeStoreFence();
            OnboardingStepComposableKt.m22865OnboardingStepComposableUi509Ec(m18211U2, c2443hi, "Accessibility access is required to insert your dictations", null, false, null, null, false, lambda$1570584594$ui, i13.m12497E(1436001905, c3856x4, gp0Var), gp0Var, 905970096, 248);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(0);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007a, code lost:
    
        if (r13 == p000.xo0.f42596a) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit ShortcutEnabledComposable$lambda$0$0(Function0 function0, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            float m22712getMediumD9Ej5fM = DpSize.INSTANCE.m22712getMediumD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m18207Q = qa7.m18207Q(xu3Var, m22712getMediumD9Ej5fM);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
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
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3498o4 c3498o4 = new C3498o4(i2);
            c3498o4.f32947e = function0;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3498o4);
            obj = c3498o4;
            ButtonComponentsKt.OnboardingButton(m626e, false, "Open settings", (Function0) obj, gp0Var, 390, 2);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShortcutEnabledComposable$lambda$0$0$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShortcutEnabledComposable$lambda$1(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        ShortcutEnabledComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShortcutWarningMockCard(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-692088330);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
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
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            e95 e95Var = MockCardShape;
            av3 m640s = AbstractC0119b.m640s(nx3.m17272q(tf4.m19418I(xu3Var, 4.0f, e95Var, 0L, 0L, 28), MockCardBackground, e95Var), MockCardWidth);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(m640s, dpSize.m22715getSmallD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18207Q);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            av3 m18208R = qa7.m18208R(nx3.m17272q(AbstractC0119b.m626e(xu3Var, 1.0f), MockInnerCardBackground, e95Var), dpSize.m22715getSmallD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM());
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41615g, g26.f18684R, gp0Var, 54);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18208R);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m16404a, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d3, function24);
            h76.m12055d("Wispr Flow shortcut", null, wk0.f41509b, null, ba4.m2351j(11), b22.f7394N, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 1597830, 0, 262058);
            gp0Var = gp0Var;
            MockToggleSwitch(false, gp0Var, 6);
            int i2 = 1;
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
            av3 m636o = AbstractC0119b.m636o(qa7.m18211U(b50.f7459a.mo85a(xu3Var, g26.f18679M), MockCardWidth, MockCardWidth, 4.0f, MockCardWidth, 11), 32.0f);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C3421m4(i2);
                gp0Var.m11851o0(m11815Q);
            }
            i13.m12508b(m636o, (Function1) m11815Q, gp0Var, 48);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(19);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShortcutWarningMockCard$lambda$0$1$0(lg1 lg1Var) {
        lg1Var.getClass();
        float mo571k0 = lg1Var.mo571k0(3.0f);
        float mo571k02 = lg1Var.mo571k0(6.0f);
        long j = RedX;
        float intBitsToFloat = Float.intBitsToFloat((int) (lg1Var.mo12038b() >> 32)) - mo571k02;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (lg1Var.mo12038b() & 4294967295L)) - mo571k02;
        lg1Var.mo12045o(j, (Float.floatToRawIntBits(mo571k02) << 32) | (Float.floatToRawIntBits(mo571k02) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), mo571k0, (r19 & 16) != 0 ? 0 : 1);
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lg1Var.mo12038b() >> 32)) - mo571k02) << 32) | (Float.floatToRawIntBits(mo571k02) & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat((int) (lg1Var.mo12038b() & 4294967295L)) - mo571k02;
        lg1Var.mo12045o(j, floatToRawIntBits, (Float.floatToRawIntBits(mo571k02) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L), mo571k0, (r19 & 16) != 0 ? 0 : 1);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShortcutWarningMockCard$lambda$1(int i, yo0 yo0Var, int i2) {
        ShortcutWarningMockCard(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WisprFlowToggleMockCard(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(502473831);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            e95 e95Var = MockCardShape;
            xu3 xu3Var = xu3.f42743d;
            av3 m18207Q = qa7.m18207Q(AbstractC0119b.m640s(nx3.m17272q(tf4.m19418I(xu3Var, 4.0f, e95Var, 0L, 0L, 28), MockCardBackground, e95Var), MockCardWidth), 6.0f);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(6.0f), g26.f18686T, gp0Var, 6);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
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
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            u10 u10Var = g26.f18684R;
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(4.0f), u10Var, gp0Var, 54);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, xu3Var);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m16404a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            long m2351j = ba4.m2351j(11);
            b22 b22Var = b22.f7394N;
            long j = wk0.f41509b;
            h76.m12055d("❮", null, j, null, m2351j, b22Var, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 1597830, 0, 262058);
            h76.m12055d("Wispr Flow", null, j, null, ba4.m2351j(11), b22Var, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 1597830, 0, 262058);
            gp0Var.m11854q(true);
            av3 m17272q = nx3.m17272q(AbstractC0119b.m626e(xu3Var, 1.0f), MockInnerCardBackground, e95Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18208R = qa7.m18208R(m17272q, dpSize.m22715getSmallD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM());
            n95 m16404a2 = m95.m16404a(AbstractC3839wo.f41615g, u10Var, gp0Var, 54);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18208R);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m16404a2, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d3, function24);
            h76.m12055d("On", null, j, null, ba4.m2351j(11), b22Var, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 1597830, 0, 262058);
            gp0Var = gp0Var;
            MockToggleSwitch(true, gp0Var, 6);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(18);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WisprFlowToggleMockCard$lambda$1(int i, yo0 yo0Var, int i2) {
        WisprFlowToggleMockCard(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final List<AccessibilityInstructionStep> accessibilityPermissionInstructionSteps(DeviceProtectionManager.Manufacturer manufacturer) {
        manufacturer.getClass();
        boolean z = false;
        int i = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        List<AccessibilityInstructionStep> m14801j = C3246b.m14801j(new AccessibilityInstructionStep("Locate the list of apps that has accessibility permissions", z, i, defaultConstructorMarker), new AccessibilityInstructionStep("Locate this toggle and turn it on", z, i, defaultConstructorMarker), new AccessibilityInstructionStep("Don’t turn the shortcut on!", z, i, defaultConstructorMarker));
        return manufacturer == DeviceProtectionManager.Manufacturer.XIAOMI ? CollectionsKt.m14771b0(m14801j, new AccessibilityInstructionStep("Tap OK\nFlow needs this permission to insert text into fields", false)) : m14801j;
    }

    public static final String accessibilityPermissionStepOneLabel(DeviceProtectionManager.Manufacturer manufacturer) {
        manufacturer.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[manufacturer.ordinal()];
        return i != 1 ? (i == 2 || i == 3) ? "Wispr Flow" : "Downloaded apps" : "Installed apps";
    }

    private static final am1 stepEnterTransition(int i) {
        hx0 hx0Var = si1.f37591a;
        return AbstractC0067i.m437d(zx6.m21727d0(i, 0, hx0Var, 2), 2).m298a(AbstractC0067i.m445l(zx6.m21727d0(i, 0, hx0Var, 2), new C3421m4(2)));
    }

    public static /* synthetic */ am1 stepEnterTransition$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 300;
        }
        return stepEnterTransition(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int stepEnterTransition$lambda$0(int i) {
        return i / 4;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/AccessibilitySettingsPipGuideComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import p000.C2391g3;
import p000.C3223k5;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gp0;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.t05;
import p000.xe4;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14736d2 = {"Lav3;", "modifier", "", "AccessibilitySettingsPipGuideComposable", "(Lav3;Lyo0;II)V", "AccessibilitySettingsPipGuidePreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilitySettingsPipGuideComposableKt {
    public static final void AccessibilitySettingsPipGuideComposable(av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1323587041);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            mf4 m16963r = nf4.m16963r(C1966R.drawable.pip_accessibility_guide, gp0Var, 0);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.pip_accessibility_guide_description);
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, m20884w, av3Var.then(AbstractC0119b.f2069c), null, g26.f18699f0, 0.0f, null, gp0Var, 24584, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(i5);
            c3223k5.f26662e = av3Var;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilitySettingsPipGuideComposable$lambda$0(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilitySettingsPipGuideComposable(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void AccessibilitySettingsPipGuidePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1194309535);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AccessibilitySettingsPipGuideComposable(null, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2391g3 c2391g3 = new C2391g3(22);
            c2391g3.f18729e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2391g3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilitySettingsPipGuidePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AccessibilitySettingsPipGuidePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/AccessibilitySettingsPipVideoComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.viewinterop.AbstractC0458c;
import androidx.compose.runtime.AbstractC0302h;
import androidx.media3.p002ui.PlayerView;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.view.LifecycleAwareExoPlayerKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.C2302f3;
import p000.C3385l5;
import p000.C3421m4;
import p000.C3422m5;
import p000.C3460n5;
import p000.ae1;
import p000.be1;
import p000.bg3;
import p000.bp3;
import p000.cq1;
import p000.ec4;
import p000.gp0;
import p000.hl6;
import p000.op1;
import p000.pp1;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.tp1;
import p000.uy3;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a5\u0010\u0006\u001a\u00020\u00022\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\u0018\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlin/Function1;", "Lpp1;", "", "onPlayerBound", "Lkotlin/Function0;", "onPlayerReleased", "AccessibilitySettingsPipVideoComposable", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "currentOnPlayerBound", "currentOnPlayerReleased", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilitySettingsPipVideoComposableKt {
    public static final void AccessibilitySettingsPipVideoComposable(Function1<? super pp1, Unit> function1, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-298932535);
        int i4 = i2 & 1;
        int i5 = 4;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11836h(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        int i7 = 0;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            tf6 tf6Var = xo0.f42596a;
            if (i4 != 0) {
                Object m11815Q = gp0Var.m11815Q();
                if (m11815Q == tf6Var) {
                    m11815Q = new C3421m4(i5);
                    gp0Var.m11851o0(m11815Q);
                }
                function1 = (Function1) m11815Q;
            }
            if (i6 != 0) {
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11815Q2 == tf6Var) {
                    m11815Q2 = new C2302f3(28);
                    gp0Var.m11851o0(m11815Q2);
                }
                function0 = (Function0) m11815Q2;
            }
            Integer valueOf = Integer.valueOf(C1966R.raw.vid_pip_access_perm);
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new C3421m4(5);
                gp0Var.m11851o0(m11815Q3);
            }
            pp1 pp1Var = (pp1) LifecycleAwareExoPlayerKt.rememberLifecycleAwareExoPlayer(valueOf, (Function1) m11815Q3, gp0Var, 48).getValue();
            uy3 m989k = AbstractC0302h.m989k(function1, gp0Var);
            uy3 m989k2 = AbstractC0302h.m989k(function0, gp0Var);
            boolean m11836h = gp0Var.m11836h(pp1Var) | gp0Var.m11832f(m989k) | gp0Var.m11832f(m989k2);
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj = m11815Q4;
            if (m11836h || m11815Q4 == tf6Var) {
                C3385l5 c3385l5 = new C3385l5(i7);
                c3385l5.f29830e = pp1Var;
                c3385l5.f29831i = m989k;
                c3385l5.f29832v = m989k2;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3385l5);
                obj = c3385l5;
            }
            tj1.m19488b(pp1Var, (Function1) obj, gp0Var);
            if (pp1Var != null) {
                gp0Var.m11831e0(-2030796498);
                FillElement fillElement = AbstractC0119b.f2069c;
                Object m11815Q5 = gp0Var.m11815Q();
                if (m11815Q5 == tf6Var) {
                    m11815Q5 = new C3421m4(6);
                    gp0Var.m11851o0(m11815Q5);
                }
                Function1 function12 = (Function1) m11815Q5;
                boolean m11836h2 = gp0Var.m11836h(pp1Var);
                Object m11815Q6 = gp0Var.m11815Q();
                Object obj2 = m11815Q6;
                if (m11836h2 || m11815Q6 == tf6Var) {
                    C3422m5 c3422m5 = new C3422m5(i7);
                    c3422m5.f30947e = pp1Var;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(c3422m5);
                    obj2 = c3422m5;
                }
                AbstractC0458c.m1562a(function12, fillElement, (Function1) obj2, gp0Var, 54);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-2030472455);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(i7);
            c3460n5.f31914w = function1;
            c3460n5.f31911e = function0;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilitySettingsPipVideoComposable$lambda$0$0(pp1 pp1Var) {
        pp1Var.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pp1 AccessibilitySettingsPipVideoComposable$lambda$2$0(Context context) {
        context.getClass();
        cq1 m17702a = new op1(context).m17702a();
        m17702a.m8863O();
        float m12323h = hl6.m12323h(0.0f, 0.0f, 1.0f);
        if (m17702a.f15199Z != m12323h) {
            m17702a.f15199Z = m12323h;
            m17702a.m8852D(1, 2, Float.valueOf(m17702a.f15174A.f41714e * m12323h));
            bg3 bg3Var = m17702a.f15220l;
            tp1 tp1Var = new tp1();
            tp1Var.f38785d = m12323h;
            VarHandle.storeStoreFence();
            bg3Var.m2488e(22, tp1Var);
        }
        m17702a.m8853E(bp3.m2654a("android.resource://" + context.getPackageName() + "/" + C1966R.raw.vid_pip_access_perm));
        m17702a.m8856H(2);
        m17702a.m8855G(true);
        m17702a.m8885w();
        return m17702a;
    }

    private static final Function1<pp1, Unit> AccessibilitySettingsPipVideoComposable$lambda$3(zt5 zt5Var) {
        return (Function1) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> AccessibilitySettingsPipVideoComposable$lambda$4(zt5 zt5Var) {
        return (Function0) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ae1 AccessibilitySettingsPipVideoComposable$lambda$5$0(pp1 pp1Var, zt5 zt5Var, final zt5 zt5Var2, be1 be1Var) {
        be1Var.getClass();
        if (pp1Var == null) {
            return new ae1() { // from class: com.wispr.ui.onboarding.composable.AccessibilitySettingsPipVideoComposableKt$AccessibilitySettingsPipVideoComposable$lambda$5$0$$inlined$onDispose$1
                @Override // p000.ae1
                public void dispose() {
                }
            };
        }
        AccessibilitySettingsPipVideoComposable$lambda$3(zt5Var).invoke(pp1Var);
        return new ae1() { // from class: com.wispr.ui.onboarding.composable.AccessibilitySettingsPipVideoComposableKt$AccessibilitySettingsPipVideoComposable$lambda$5$0$$inlined$onDispose$2
            @Override // p000.ae1
            public void dispose() {
                Function0 AccessibilitySettingsPipVideoComposable$lambda$4;
                AccessibilitySettingsPipVideoComposable$lambda$4 = AccessibilitySettingsPipVideoComposableKt.AccessibilitySettingsPipVideoComposable$lambda$4(zt5.this);
                AccessibilitySettingsPipVideoComposable$lambda$4.invoke();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerView AccessibilitySettingsPipVideoComposable$lambda$6$0(Context context) {
        context.getClass();
        PlayerView playerView = new PlayerView(context);
        playerView.setUseController(false);
        playerView.setResizeMode(0);
        return playerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilitySettingsPipVideoComposable$lambda$7$0(pp1 pp1Var, PlayerView playerView) {
        playerView.getClass();
        playerView.setPlayer(pp1Var);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilitySettingsPipVideoComposable$lambda$8(Function1 function1, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilitySettingsPipVideoComposable(function1, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/AttributionInputTransformation.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.Metadata;
import p000.k46;
import p000.no2;
import p000.rg5;
import p000.t13;
import p000.we0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/AttributionInputTransformation;", "Lno2;", "<init>", "()V", "Lk46;", "", "transformInput", "(Lk46;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AttributionInputTransformation implements no2 {
    public static final int $stable = 0;
    public static final AttributionInputTransformation INSTANCE = new AttributionInputTransformation();

    private AttributionInputTransformation() {
    }

    @Override // p000.no2
    public /* bridge */ void applySemantics(rg5 rg5Var) {
    }

    @Override // p000.no2
    public /* bridge */ t13 getKeyboardOptions() {
        return null;
    }

    @Override // p000.no2
    public void transformInput(k46 k46Var) {
        k46Var.getClass();
        we0 we0Var = k46Var.f26654i;
        if (we0Var.length() > 100) {
            k46Var.m14542c(100, we0Var.length(), "");
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/BatteryConsequenceComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.DpSize;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2256dv;
import p000.C2280ei;
import p000.C2443hi;
import p000.C3883xu;
import p000.av3;
import p000.db0;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.j10;
import p000.k10;
import p000.ku0;
import p000.nf4;
import p000.o40;
import p000.ol0;
import p000.ql0;
import p000.t05;
import p000.tf6;
import p000.vo0;
import p000.wg4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ao\u0010\f\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14736d2 = {"Lzt5;", "", "isBatteryOptimizationExempt", "Lkotlin/Function0;", "", "onPermissionGranted", "onSkip", "Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "manufacturerOverride", "hasStartedBatteryMonitor", "onStartBatteryMonitor", "onStopBatteryMonitor", "BatteryConsequenceComposable", "(Lzt5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "BubbleIllustration", "(Lyo0;I)V", "BatteryConsequencePreview", "Le95;", "IllustrationShape", "Le95;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryConsequenceComposableKt {
    private static final e95 IllustrationShape = f95.m10457b(DpSize.INSTANCE.m22712getMediumD9Ej5fM());

    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BatteryConsequenceComposable(zt5 zt5Var, Function0<Unit> function0, Function0<Unit> function02, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0<Unit> function03, Function0<Unit> function04, yo0 yo0Var, int i, int i2) {
        boolean z2;
        int i3;
        Function0<Unit> function05;
        int i4;
        Function0<Unit> function06;
        gp0 gp0Var;
        int i5;
        DeviceProtectionManager.Manufacturer manufacturer2;
        t05 m11860u;
        Function0<Unit> function07;
        Function0<Unit> function08;
        zt5Var.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1320966258);
        int i6 = (i & 6) == 0 ? (gp0Var2.m11832f(zt5Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= gp0Var2.m11836h(function02) ? y13.f42929j : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i6 |= 3072;
        } else if ((i & 3072) == 0) {
            i6 |= gp0Var2.m11828d(manufacturer == null ? -1 : manufacturer.ordinal()) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i6 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i6 |= gp0Var2.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i3 = i2 & 32;
            if (i3 == 0) {
                i6 |= 196608;
            } else if ((196608 & i) == 0) {
                function05 = function03;
                i6 |= gp0Var2.m11836h(function05) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                i4 = i2 & 64;
                if (i4 != 0) {
                    i6 |= 1572864;
                } else if ((1572864 & i) == 0) {
                    function06 = function04;
                    i6 |= gp0Var2.m11836h(function06) ? 1048576 : 524288;
                    if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
                        gp0Var = gp0Var2;
                        i5 = 0;
                        gp0Var.m11820Y();
                        manufacturer2 = manufacturer;
                    } else {
                        DeviceProtectionManager.Manufacturer manufacturer3 = i7 != 0 ? null : manufacturer;
                        boolean z3 = i8 != 0 ? false : z2;
                        tf6 tf6Var = xo0.f42596a;
                        if (i3 != 0) {
                            Object m11815Q = gp0Var2.m11815Q();
                            if (m11815Q == tf6Var) {
                                m11815Q = new C2256dv(10);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            function07 = (Function0) m11815Q;
                        } else {
                            function07 = function05;
                        }
                        if (i4 != 0) {
                            Object m11815Q2 = gp0Var2.m11815Q();
                            if (m11815Q2 == tf6Var) {
                                m11815Q2 = new C2256dv(11);
                                gp0Var2.m11851o0(m11815Q2);
                            }
                            function08 = (Function0) m11815Q2;
                        } else {
                            function08 = function06;
                        }
                        boolean z4 = (i6 & 7168) == 2048;
                        Object m11815Q3 = gp0Var2.m11815Q();
                        if (z4 || m11815Q3 == tf6Var) {
                            m11815Q3 = manufacturer3 == null ? DeviceProtectionManager.INSTANCE.getManufacturer() : manufacturer3;
                            gp0Var2.m11851o0(m11815Q3);
                        }
                        DeviceProtectionManager.Manufacturer manufacturer4 = (DeviceProtectionManager.Manufacturer) m11815Q3;
                        StringBuilder sb = new StringBuilder(16);
                        ArrayList m11493o = AbstractC2387g.m11493o();
                        String m9164n = db0.m9164n(sb, "Access the Flow Bubble whenever you type");
                        ArrayList arrayList = new ArrayList(m11493o.size());
                        int i9 = 0;
                        for (int size = m11493o.size(); i9 < size; size = size) {
                            i9 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i9), arrayList, i9, 1);
                            m11493o = m11493o;
                        }
                        C2443hi c2443hi = new C2443hi(m9164n, arrayList);
                        StringBuilder sb2 = new StringBuilder(16);
                        ArrayList m11493o2 = AbstractC2387g.m11493o();
                        String m9164n2 = db0.m9164n(sb2, "Select \"Allow\" for a consistent experience");
                        ArrayList arrayList2 = new ArrayList(m11493o2.size());
                        int i10 = 0;
                        for (int size2 = m11493o2.size(); i10 < size2; size2 = size2) {
                            i10 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i10), arrayList2, i10, 1);
                            m11493o2 = m11493o2;
                        }
                        C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
                        Function2<yo0, Integer, Unit> m22851getLambda$514440567$ui = ComposableSingletons$BatteryConsequenceComposableKt.INSTANCE.m22851getLambda$514440567$ui();
                        j10 j10Var = new j10(0);
                        j10Var.f25285e = zt5Var;
                        j10Var.f25286i = function0;
                        j10Var.f25287v = manufacturer4;
                        j10Var.f25288w = z3;
                        j10Var.f25281A = function07;
                        j10Var.f25282B = function08;
                        j10Var.f25283L = function02;
                        VarHandle.storeStoreFence();
                        gp0Var = gp0Var2;
                        Function0<Unit> function09 = function08;
                        i5 = 0;
                        OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(null, c2443hi, c2443hi2, null, false, null, null, false, m22851getLambda$514440567$ui, null, i13.m12497E(1523929562, j10Var, gp0Var2), gp0Var, 100663296, 6, 761);
                        manufacturer2 = manufacturer3;
                        z2 = z3;
                        function05 = function07;
                        function06 = function09;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        k10 k10Var = new k10(i5);
                        k10Var.f26525e = zt5Var;
                        k10Var.f26526i = function0;
                        k10Var.f26527v = function02;
                        k10Var.f26528w = manufacturer2;
                        k10Var.f26519A = z2;
                        k10Var.f26520B = function05;
                        k10Var.f26521L = function06;
                        k10Var.f26522M = i;
                        k10Var.f26523N = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = k10Var;
                        return;
                    }
                    return;
                }
                function06 = function04;
                if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function05 = function03;
            i4 = i2 & 64;
            if (i4 != 0) {
            }
            function06 = function04;
            if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        z2 = z;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        function05 = function03;
        i4 = i2 & 64;
        if (i4 != 0) {
        }
        function06 = function04;
        if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryConsequenceComposable$lambda$5(zt5 zt5Var, Function0 function0, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function02, Function0 function03, Function0 function04, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            BatteryStepCtaKt.BatteryStepPrimaryButton("Continue", zt5Var, manufacturer, false, z, function02, function03, null, gp0Var, 3078, 128);
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
            ButtonComponentsKt.OnboardingSecondaryButton(null, false, "Skip", function04, gp0Var, 384, 3);
            gp0Var.m11854q(true);
            BatteryStepCtaKt.BatteryPermissionGrantedEffect(zt5Var, function0, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryConsequenceComposable$lambda$6(zt5 zt5Var, Function0 function0, Function0 function02, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function03, Function0 function04, int i, int i2, yo0 yo0Var, int i3) {
        BatteryConsequenceComposable(zt5Var, function0, function02, manufacturer, z, function03, function04, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BatteryConsequencePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1462096589);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            wg4 m985g = AbstractC0302h.m985g(Boolean.FALSE);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2256dv(12);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(13);
                gp0Var.m11851o0(m11815Q2);
            }
            BatteryConsequenceComposable(m985g, function0, (Function0) m11815Q2, DeviceProtectionManager.Manufacturer.GOOGLE, false, null, null, gp0Var, 3504, 112);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(17);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryConsequencePreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BatteryConsequencePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BubbleIllustration(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1773094029);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3.f42743d);
            ku0.f29498a.getClass();
            o40.m17399e(nf4.m16963r(C1966R.drawable.bg_battery_consequence_bubble, gp0Var, 0), "Image", maxWidth360dp, null, g26.f18701h0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(16);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BubbleIllustration$lambda$0(int i, yo0 yo0Var, int i2) {
        BubbleIllustration(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/BatteryGuidanceComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2256dv;
import p000.C2280ei;
import p000.C2443hi;
import p000.C3198ji;
import p000.C3693st;
import p000.C3883xu;
import p000.av3;
import p000.b22;
import p000.ba4;
import p000.c86;
import p000.db0;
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
import p000.i13;
import p000.j10;
import p000.k10;
import p000.lg5;
import p000.m06;
import p000.m95;
import p000.mf4;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.qj2;
import p000.ql0;
import p000.qn3;
import p000.rg5;
import p000.t05;
import p000.t40;
import p000.tf6;
import p000.v27;
import p000.v63;
import p000.vo0;
import p000.wg4;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ao\u0010\f\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m14736d2 = {"Lzt5;", "", "isBatteryOptimizationExempt", "Lkotlin/Function0;", "", "onPermissionGranted", "onSkip", "Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "manufacturerOverride", "hasStartedBatteryMonitor", "onStartBatteryMonitor", "onStopBatteryMonitor", "BatteryGuidanceComposable", "(Lzt5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "label", "content", "GuidanceStep", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lyo0;I)V", "AppRowCard", "(Lyo0;I)V", "NoRestrictionsCard", "BatteryGuidancePreview", "Le95;", "CardShape", "Le95;", "Lc86;", "stepTitleStyle", "Lc86;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryGuidanceComposableKt {
    private static final e95 CardShape = f95.m10457b(DpSize.INSTANCE.m22715getSmallD9Ej5fM());
    private static final c86 stepTitleStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral800(), 0, b22.f7394N, null, 0, 0, null, 16777210);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppRowCard(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1837524839);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C3693st(12);
                gp0Var.m11851o0(m11815Q);
            }
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(lg5.m16096b(xu3Var, (Function1) m11815Q), 1.0f);
            e95 e95Var = CardShape;
            av3 m17278w = nx3.m17278w(m626e, e95Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(t40.m19341j(m17278w, dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getBorderLight(), e95Var), dpSize.m22712getMediumD9Ej5fM());
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22712getMediumD9Ej5fM()), g26.f18684R, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m16404a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            av3 m17272q = nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(xu3Var, dpSize.m22716getXxLargeD9Ej5fM()), f95.m10457b(dpSize.m22715getSmallD9Ej5fM())), ColorKt.getM3Gray(), np3.f32564O);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17272q);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var, 0);
            long j = wk0.f41513f;
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(j), v27.m19943X(5));
            e30 e30Var = new e30();
            e30Var.f43479a = blendModeColorFilter;
            e30Var.f16547b = j;
            e30Var.f16548c = 5;
            VarHandle.storeStoreFence();
            o40.m17399e(m16963r, null, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), null, null, 0.0f, e30Var, gp0Var, 1572920, 56);
            gp0Var.m11854q(true);
            h76.m12055d("Wispr Flow", new v63(1.0f, true), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral800(), 0L, b22.f7394N, null, 0L, 0L, null, 16777210), gp0Var, 6, 0, 131068);
            gp0Var = gp0Var;
            m06.m16352a(true, null, null, false, null, gp0Var, 54, 124);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(19);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRowCard$lambda$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRowCard$lambda$2(int i, yo0 yo0Var, int i2) {
        AppRowCard(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BatteryGuidanceComposable(zt5 zt5Var, Function0<Unit> function0, Function0<Unit> function02, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0<Unit> function03, Function0<Unit> function04, yo0 yo0Var, int i, int i2) {
        boolean z2;
        int i3;
        Function0<Unit> function05;
        int i4;
        Function0<Unit> function06;
        gp0 gp0Var;
        int i5;
        DeviceProtectionManager.Manufacturer manufacturer2;
        t05 m11860u;
        Function0<Unit> function07;
        Function0<Unit> function08;
        zt5Var.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1067177588);
        int i6 = (i & 6) == 0 ? (gp0Var2.m11832f(zt5Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= gp0Var2.m11836h(function02) ? y13.f42929j : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i6 |= 3072;
        } else if ((i & 3072) == 0) {
            i6 |= gp0Var2.m11828d(manufacturer == null ? -1 : manufacturer.ordinal()) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i6 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i6 |= gp0Var2.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i3 = i2 & 32;
            if (i3 == 0) {
                i6 |= 196608;
            } else if ((196608 & i) == 0) {
                function05 = function03;
                i6 |= gp0Var2.m11836h(function05) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                i4 = i2 & 64;
                if (i4 != 0) {
                    i6 |= 1572864;
                } else if ((1572864 & i) == 0) {
                    function06 = function04;
                    i6 |= gp0Var2.m11836h(function06) ? 1048576 : 524288;
                    if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
                        gp0Var = gp0Var2;
                        i5 = 1;
                        gp0Var.m11820Y();
                        manufacturer2 = manufacturer;
                    } else {
                        DeviceProtectionManager.Manufacturer manufacturer3 = i7 != 0 ? null : manufacturer;
                        boolean z3 = i8 != 0 ? false : z2;
                        tf6 tf6Var = xo0.f42596a;
                        if (i3 != 0) {
                            Object m11815Q = gp0Var2.m11815Q();
                            if (m11815Q == tf6Var) {
                                m11815Q = new C2256dv(16);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            function07 = (Function0) m11815Q;
                        } else {
                            function07 = function05;
                        }
                        if (i4 != 0) {
                            Object m11815Q2 = gp0Var2.m11815Q();
                            if (m11815Q2 == tf6Var) {
                                m11815Q2 = new C2256dv(17);
                                gp0Var2.m11851o0(m11815Q2);
                            }
                            function08 = (Function0) m11815Q2;
                        } else {
                            function08 = function06;
                        }
                        boolean z4 = (i6 & 7168) == 2048;
                        Object m11815Q3 = gp0Var2.m11815Q();
                        if (z4 || m11815Q3 == tf6Var) {
                            m11815Q3 = manufacturer3 == null ? DeviceProtectionManager.INSTANCE.getManufacturer() : manufacturer3;
                            gp0Var2.m11851o0(m11815Q3);
                        }
                        DeviceProtectionManager.Manufacturer manufacturer4 = (DeviceProtectionManager.Manufacturer) m11815Q3;
                        StringBuilder sb = new StringBuilder(16);
                        ArrayList m11493o = AbstractC2387g.m11493o();
                        String m9164n = db0.m9164n(sb, "Access the Flow Bubble whenever you type");
                        ArrayList arrayList = new ArrayList(m11493o.size());
                        int i9 = 0;
                        for (int size = m11493o.size(); i9 < size; size = size) {
                            i9 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i9), arrayList, i9, 1);
                            m11493o = m11493o;
                        }
                        C2443hi c2443hi = new C2443hi(m9164n, arrayList);
                        StringBuilder sb2 = new StringBuilder(16);
                        ArrayList m11493o2 = AbstractC2387g.m11493o();
                        new ArrayList();
                        String sb3 = sb2.toString();
                        ArrayList arrayList2 = new ArrayList(m11493o2.size());
                        int i10 = 0;
                        for (int size2 = m11493o2.size(); i10 < size2; size2 = size2) {
                            i10 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i10), arrayList2, i10, 1);
                            m11493o2 = m11493o2;
                        }
                        C2443hi c2443hi2 = new C2443hi(sb3, arrayList2);
                        Function2<yo0, Integer, Unit> lambda$504946123$ui = ComposableSingletons$BatteryGuidanceComposableKt.INSTANCE.getLambda$504946123$ui();
                        j10 j10Var = new j10(1);
                        j10Var.f25285e = zt5Var;
                        j10Var.f25286i = function0;
                        j10Var.f25287v = manufacturer4;
                        j10Var.f25288w = z3;
                        j10Var.f25281A = function07;
                        j10Var.f25282B = function08;
                        j10Var.f25283L = function02;
                        VarHandle.storeStoreFence();
                        gp0Var = gp0Var2;
                        Function0<Unit> function09 = function08;
                        i5 = 1;
                        OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(null, c2443hi, c2443hi2, null, false, null, null, false, lambda$504946123$ui, null, i13.m12497E(-1431962148, j10Var, gp0Var2), gp0Var, 100663296, 6, 761);
                        manufacturer2 = manufacturer3;
                        z2 = z3;
                        function05 = function07;
                        function06 = function09;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        k10 k10Var = new k10(i5);
                        k10Var.f26525e = zt5Var;
                        k10Var.f26526i = function0;
                        k10Var.f26527v = function02;
                        k10Var.f26528w = manufacturer2;
                        k10Var.f26519A = z2;
                        k10Var.f26520B = function05;
                        k10Var.f26521L = function06;
                        k10Var.f26522M = i;
                        k10Var.f26523N = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = k10Var;
                        return;
                    }
                    return;
                }
                function06 = function04;
                if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function05 = function03;
            i4 = i2 & 64;
            if (i4 != 0) {
            }
            function06 = function04;
            if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        z2 = z;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        function05 = function03;
        i4 = i2 & 64;
        if (i4 != 0) {
        }
        function06 = function04;
        if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryGuidanceComposable$lambda$5(zt5 zt5Var, Function0 function0, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function02, Function0 function03, Function0 function04, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            BatteryStepCtaKt.BatteryStepPrimaryButton("Continue", zt5Var, manufacturer, true, z, function02, function03, null, gp0Var, 3078, 128);
            AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
            ButtonComponentsKt.OnboardingSecondaryButton(null, false, "Skip", function04, gp0Var, 384, 3);
            gp0Var.m11854q(true);
            BatteryStepCtaKt.BatteryPermissionGrantedEffect(zt5Var, function0, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryGuidanceComposable$lambda$6(zt5 zt5Var, Function0 function0, Function0 function02, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function03, Function0 function04, int i, int i2, yo0 yo0Var, int i3) {
        BatteryGuidanceComposable(zt5Var, function0, function02, manufacturer, z, function03, function04, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void BatteryGuidancePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1662907775);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            wg4 m985g = AbstractC0302h.m985g(Boolean.FALSE);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new C2256dv(14);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new C2256dv(15);
                gp0Var.m11851o0(m11815Q2);
            }
            BatteryGuidanceComposable(m985g, function0, (Function0) m11815Q2, DeviceProtectionManager.Manufacturer.XIAOMI, false, null, null, gp0Var, 3504, 112);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(18);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryGuidancePreview$lambda$2(int i, yo0 yo0Var, int i2) {
        BatteryGuidancePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GuidanceStep(String str, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i) {
        int i2;
        Function2<? super yo0, ? super Integer, Unit> function22;
        gp0 gp0Var;
        int i3;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1741135438);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var2.m11832f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(function2) ? 32 : 16;
        }
        int i4 = i2;
        if (gp0Var2.m11817V(i4 & 1, (i4 & 19) != 18)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22715getSmallD9Ej5fM()), g26.f18686T, gp0Var2, 0);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, xu3.f42743d);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, stepTitleStyle, gp0Var2, i4 & 14, 12582912, 131070);
            gp0Var = gp0Var2;
            function22 = function2;
            i3 = 1;
            AbstractC2387g.m11498t((i4 >> 3) & 14, function22, gp0Var, true);
        } else {
            function22 = function2;
            gp0Var = gp0Var2;
            i3 = 1;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(i3);
            c3198ji.f25784i = str;
            c3198ji.f25785v = function22;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GuidanceStep$lambda$1(String str, Function2 function2, int i, yo0 yo0Var, int i2) {
        GuidanceStep(str, function2, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NoRestrictionsCard(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1110001750);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            int i2 = 13;
            if (m11815Q == xo0.f42596a) {
                m11815Q = new C3693st(i2);
                gp0Var.m11851o0(m11815Q);
            }
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(lg5.m16096b(xu3Var, (Function1) m11815Q), 1.0f);
            e95 e95Var = CardShape;
            av3 m17278w = nx3.m17278w(m626e, e95Var);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18207Q = qa7.m18207Q(t40.m19341j(m17278w, dpSize.m22717getXxSmallD9Ej5fM(), ColorKt.getBorderLight(), e95Var), dpSize.m22712getMediumD9Ej5fM());
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM()), g26.f18684R, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m16404a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            v63 v63Var = new v63(1.0f, true);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(dpSize.m22717getXxSmallD9Ej5fM()), g26.f18686T, gp0Var, 0);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, v63Var);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            h76.m12055d("No restrictions", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral800(), 0L, b22.f7394N, null, 0L, 0L, null, 16777210), gp0Var, 6, 0, 131070);
            h76.m12055d("Battery saver doesn't restrict app's activity", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral500(), ba4.m2351j(13), null, null, 0L, 0L, null, 16777212), gp0Var, 6, 0, 131070);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
            qj2.m18300a(t40.m19310A(), null, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), ColorKt.getNeutral800(), gp0Var, 48, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3883xu c3883xu = new C3883xu(20);
            c3883xu.f42733e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3883xu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoRestrictionsCard$lambda$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoRestrictionsCard$lambda$2(int i, yo0 yo0Var, int i2) {
        NoRestrictionsCard(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/BatteryOptionContent.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.xp5;

@Metadata(m14735d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/BatteryOptionContent;", "", "label", "", "isSelected", "", "isDimmed", "<init>", "(Ljava/lang/String;ZZ)V", "getLabel", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BatteryOptionContent {
    public static final int $stable = 0;
    private final boolean isDimmed;
    private final boolean isSelected;
    private final String label;

    public BatteryOptionContent(String str, boolean z, boolean z2) {
        str.getClass();
        this.label = str;
        this.isSelected = z;
        this.isDimmed = z2;
    }

    public static /* synthetic */ BatteryOptionContent copy$default(BatteryOptionContent batteryOptionContent, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = batteryOptionContent.label;
        }
        if ((i & 2) != 0) {
            z = batteryOptionContent.isSelected;
        }
        if ((i & 4) != 0) {
            z2 = batteryOptionContent.isDimmed;
        }
        return batteryOptionContent.copy(str, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsDimmed() {
        return this.isDimmed;
    }

    public final BatteryOptionContent copy(String label, boolean isSelected, boolean isDimmed) {
        label.getClass();
        return new BatteryOptionContent(label, isSelected, isDimmed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryOptionContent)) {
            return false;
        }
        BatteryOptionContent batteryOptionContent = (BatteryOptionContent) other;
        return Intrinsics.m14858c(this.label, batteryOptionContent.label) && this.isSelected == batteryOptionContent.isSelected && this.isDimmed == batteryOptionContent.isDimmed;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isDimmed) + xp5.m20973e(this.label.hashCode() * 31, 31, this.isSelected);
    }

    public final boolean isDimmed() {
        return this.isDimmed;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        String str = this.label;
        boolean z = this.isSelected;
        boolean z2 = this.isDimmed;
        StringBuilder sb = new StringBuilder("BatteryOptionContent(label=");
        sb.append(str);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(", isDimmed=");
        return AbstractC2387g.m11489k(sb, z2, ")");
    }

    public /* synthetic */ BatteryOptionContent(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? false : z2);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1", m19201f = "BatteryStepCta.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ Function0 f14418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1(Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14418d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1(this.f14418d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14418d.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/BatteryStepCtaKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.compose.p001ui.platform.AbstractC0415g;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C0629b0;
import p000.C0673c8;
import p000.C3198ji;
import p000.C3226k8;
import p000.C3693st;
import p000.av3;
import p000.ec4;
import p000.gp0;
import p000.m10;
import p000.n10;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.vy4;
import p000.xk3;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001ac\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0012\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14736d2 = {"", AudioSharingTelemetry.Content.TEXT, "Lzt5;", "", "isBatteryOptimizationExempt", "Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "manufacturer", "useXiaomiSettingsLaunch", "hasStartedBatteryMonitor", "Lkotlin/Function0;", "", "onStartBatteryMonitor", "onStopBatteryMonitor", "Lav3;", "modifier", "BatteryStepPrimaryButton", "(Ljava/lang/String;Lzt5;Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "onPermissionGranted", "BatteryPermissionGrantedEffect", "(Lzt5;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "BatteryCtaFailureMessage", "Ljava/lang/String;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class BatteryStepCtaKt {
    private static final String BatteryCtaFailureMessage = "Something went wrong. You can try again or optionally skip this step.";

    public static final void BatteryPermissionGrantedEffect(zt5 zt5Var, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        zt5Var.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1600235382);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(zt5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if (!gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            gp0Var.m11820Y();
        } else if (((Boolean) zt5Var.getValue()).booleanValue()) {
            gp0Var.m11831e0(1524890010);
            boolean z = (i2 & 112) == 32;
            Object m11815Q = gp0Var.m11815Q();
            if (z || m11815Q == xo0.f42596a) {
                m11815Q = new BatteryStepCtaKt$BatteryPermissionGrantedEffect$1$1(function0, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, "BackgroundPermissionGranted", (Function2) m11815Q);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(1524980344);
            gp0Var.m11854q(false);
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(i3);
            c3198ji.f25784i = zt5Var;
            c3198ji.f25785v = function0;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryPermissionGrantedEffect$lambda$1(zt5 zt5Var, Function0 function0, int i, yo0 yo0Var, int i2) {
        BatteryPermissionGrantedEffect(zt5Var, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BatteryStepPrimaryButton(String str, zt5 zt5Var, DeviceProtectionManager.Manufacturer manufacturer, boolean z, boolean z2, Function0<Unit> function0, Function0<Unit> function02, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        int i4;
        av3 av3Var2;
        int i5;
        av3 maxWidth360dp;
        Object m11815Q;
        tf6 tf6Var;
        av3 av3Var3;
        boolean m11836h;
        int i6;
        Object obj;
        int i7;
        str.getClass();
        zt5Var.getClass();
        manufacturer.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(317736338);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(zt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11828d(manufacturer.ordinal()) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11834g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var.m11836h(function0) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i3 |= gp0Var.m11836h(function02) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0 && gp0Var.m11832f(av3Var)) {
                i7 = 8388608;
                i3 |= i7;
            }
            i7 = 4194304;
            i3 |= i7;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 4793491) != 4793490)) {
            gp0Var.m11823a0();
            if ((i & 1) != 0 && !gp0Var.m11801C()) {
                gp0Var.m11820Y();
                if ((i2 & 128) != 0) {
                    i3 &= -29360129;
                }
            } else if ((i2 & 128) != 0) {
                i5 = i3 & (-29360129);
                maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3.f42743d);
                gp0Var.m11856r();
                Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
                C3226k8 c3226k8 = new C3226k8(3);
                m11815Q = gp0Var.m11815Q();
                tf6Var = xo0.f42596a;
                if (m11815Q != tf6Var) {
                    av3Var3 = maxWidth360dp;
                    m11815Q = new C3693st(16);
                    gp0Var.m11851o0(m11815Q);
                } else {
                    av3Var3 = maxWidth360dp;
                }
                xk3 m20327y = vy4.m20327y(c3226k8, (Function1) m11815Q, gp0Var, 48);
                m11836h = ((i5 & 112) != 32) | ((i5 & 896) != 256) | ((57344 & i5) != 16384) | ((3670016 & i5) != 1048576) | ((458752 & i5) != 131072) | ((i5 & 7168) == 2048) | gp0Var.m11836h(context) | gp0Var.m11836h(m20327y);
                Object m11815Q2 = gp0Var.m11815Q();
                if (!m11836h || m11815Q2 == tf6Var) {
                    i6 = 0;
                    m10 m10Var = new m10(i6);
                    m10Var.f30778A = zt5Var;
                    m10Var.f30779B = manufacturer;
                    m10Var.f30783e = z2;
                    m10Var.f30784i = function02;
                    m10Var.f30785v = function0;
                    m10Var.f30786w = z;
                    m10Var.f30780L = context;
                    m10Var.f30781M = m20327y;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(m10Var);
                    obj = m10Var;
                } else {
                    i6 = 0;
                    obj = m11815Q2;
                }
                av3Var2 = av3Var3;
                i4 = i6;
                ButtonComponentsKt.OnboardingButton(av3Var2, false, str, (Function0) obj, gp0Var, ((i5 << 6) & 896) | ((i5 >> 21) & 14), 2);
            }
            i5 = i3;
            maxWidth360dp = av3Var;
            gp0Var.m11856r();
            Context context2 = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            C3226k8 c3226k82 = new C3226k8(3);
            m11815Q = gp0Var.m11815Q();
            tf6Var = xo0.f42596a;
            if (m11815Q != tf6Var) {
            }
            xk3 m20327y2 = vy4.m20327y(c3226k82, (Function1) m11815Q, gp0Var, 48);
            m11836h = ((i5 & 112) != 32) | ((i5 & 896) != 256) | ((57344 & i5) != 16384) | ((3670016 & i5) != 1048576) | ((458752 & i5) != 131072) | ((i5 & 7168) == 2048) | gp0Var.m11836h(context2) | gp0Var.m11836h(m20327y2);
            Object m11815Q22 = gp0Var.m11815Q();
            if (m11836h) {
            }
            i6 = 0;
            m10 m10Var2 = new m10(i6);
            m10Var2.f30778A = zt5Var;
            m10Var2.f30779B = manufacturer;
            m10Var2.f30783e = z2;
            m10Var2.f30784i = function02;
            m10Var2.f30785v = function0;
            m10Var2.f30786w = z;
            m10Var2.f30780L = context2;
            m10Var2.f30781M = m20327y2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(m10Var2);
            obj = m10Var2;
            av3Var2 = av3Var3;
            i4 = i6;
            ButtonComponentsKt.OnboardingButton(av3Var2, false, str, (Function0) obj, gp0Var, ((i5 << 6) & 896) | ((i5 >> 21) & 14), 2);
        } else {
            i4 = 0;
            gp0Var.m11820Y();
            av3Var2 = av3Var;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            n10 n10Var = new n10(i4);
            n10Var.f31810B = str;
            n10Var.f31811L = zt5Var;
            n10Var.f31812M = manufacturer;
            n10Var.f31817i = z;
            n10Var.f31818v = z2;
            n10Var.f31813N = function0;
            n10Var.f31814O = function02;
            n10Var.f31816e = av3Var2;
            n10Var.f31819w = i;
            n10Var.f31809A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = n10Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryStepPrimaryButton$lambda$0$0(C0673c8 c0673c8) {
        c0673c8.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryStepPrimaryButton$lambda$1$0(zt5 zt5Var, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function0, Function0 function02, boolean z2, Context context, xk3 xk3Var) {
        boolean launchBatteryOptimizationRequest;
        if (((Boolean) zt5Var.getValue()).booleanValue()) {
            return Unit.f27308a;
        }
        boolean requiresOffActivityBatteryFlow = DeviceProtectionManager.INSTANCE.requiresOffActivityBatteryFlow(manufacturer);
        if (requiresOffActivityBatteryFlow) {
            if (z) {
                function0.invoke();
            }
            function02.invoke();
        }
        if (z2) {
            launchBatteryOptimizationRequest = BatteryPermissionCoordinator.INSTANCE.launchBestBatterySettings(context);
        } else {
            BatteryPermissionCoordinator batteryPermissionCoordinator = BatteryPermissionCoordinator.INSTANCE;
            C0629b0 c0629b0 = new C0629b0(11);
            c0629b0.f7349e = xk3Var;
            VarHandle.storeStoreFence();
            launchBatteryOptimizationRequest = batteryPermissionCoordinator.launchBatteryOptimizationRequest(context, c0629b0);
        }
        if (!launchBatteryOptimizationRequest) {
            if (requiresOffActivityBatteryFlow) {
                function0.invoke();
            }
            Toast.makeText(context, BatteryCtaFailureMessage, 1).show();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryStepPrimaryButton$lambda$1$0$0(xk3 xk3Var, Intent intent) {
        intent.getClass();
        xk3Var.mo11991a(intent);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BatteryStepPrimaryButton$lambda$2(String str, zt5 zt5Var, DeviceProtectionManager.Manufacturer manufacturer, boolean z, boolean z2, Function0 function0, Function0 function02, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        BatteryStepPrimaryButton(str, zt5Var, manufacturer, z, z2, function0, function02, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2085x6d1ce113.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.AccessibilityPermissionComposableKt$AccessibilityPermissionComposable$1$1", m19201f = "AccessibilityPermissionComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.AccessibilityPermissionComposableKt$AccessibilityPermissionComposable$1$1 */
/* loaded from: classes3.dex */
public final class C2085x6d1ce113 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ boolean f14409d;

    /* renamed from: e */
    public final /* synthetic */ Function0 f14410e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2085x6d1ce113(boolean z, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14409d = z;
        this.f14410e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2085x6d1ce113(this.f14409d, this.f14410e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2085x6d1ce113) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (this.f14409d) {
            this.f14410e.invoke();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2086x6d1cec56.java =====
package com.wispr.p010ui.onboarding.composable;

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
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.AccessibilityPermissionComposableKt$AccessibilityPermissionComposable$4$1", m19201f = "AccessibilityPermissionComposable.kt", m19202l = {195, 198}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.AccessibilityPermissionComposableKt$AccessibilityPermissionComposable$4$1 */
/* loaded from: classes3.dex */
public final class C2086x6d1cec56 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14411d;

    /* renamed from: e */
    public final /* synthetic */ int f14412e;

    /* renamed from: i */
    public final /* synthetic */ int f14413i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f14414v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f14415w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2086x6d1cec56(int i, int i2, uy3 uy3Var, uy3 uy3Var2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14412e = i;
        this.f14413i = i2;
        this.f14414v = uy3Var;
        this.f14415w = uy3Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2086x6d1cec56(this.f14412e, this.f14413i, this.f14414v, this.f14415w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2086x6d1cec56) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(800, r7) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(r5, r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int AccessibilityPermissionComposable$lambda$7;
        int AccessibilityPermissionComposable$lambda$72;
        int AccessibilityPermissionComposable$lambda$73;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14411d;
        uy3 uy3Var = this.f14414v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            AccessibilityPermissionComposable$lambda$7 = AccessibilityPermissionComposableKt.AccessibilityPermissionComposable$lambda$7(uy3Var);
            if (AccessibilityPermissionComposable$lambda$7 >= this.f14412e) {
                return Unit.f27308a;
            }
            AccessibilityPermissionComposable$lambda$72 = AccessibilityPermissionComposableKt.AccessibilityPermissionComposable$lambda$7(uy3Var);
            if (AccessibilityPermissionComposable$lambda$72 > 0) {
                long j = this.f14413i;
                this.f14411d = 1;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                AccessibilityPermissionComposableKt.AccessibilityPermissionComposable$lambda$11(this.f14415w, false);
                AccessibilityPermissionComposable$lambda$73 = AccessibilityPermissionComposableKt.AccessibilityPermissionComposable$lambda$7(uy3Var);
                AccessibilityPermissionComposableKt.AccessibilityPermissionComposable$lambda$8(uy3Var, AccessibilityPermissionComposable$lambda$73 + 1);
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
        }
        this.f14411d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2087x6d1cf799.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.AccessibilityPermissionComposableKt$AccessibilityPermissionComposable$7$1", m19201f = "AccessibilityPermissionComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.AccessibilityPermissionComposableKt$AccessibilityPermissionComposable$7$1 */
/* loaded from: classes3.dex */
public final class C2087x6d1cf799 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ Function0 f14416d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14417e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2087x6d1cf799(Function0 function0, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14416d = function0;
        this.f14417e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2087x6d1cf799(this.f14416d, this.f14417e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2087x6d1cf799) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        AccessibilityPermissionComposableKt.AccessibilityPermissionComposable$lambda$21(this.f14417e, true);
        this.f14416d.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2090x5d56a08c.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnScreenPermissionComposableKt$RequestOnScreenPermissionComposable$3$2$1", m19201f = "OnScreenPermissionComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnScreenPermissionComposableKt$RequestOnScreenPermissionComposable$3$2$1 */
/* loaded from: classes3.dex */
public final class C2090x5d56a08c extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ Function0 f14419d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14420e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2090x5d56a08c(Function0 function0, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14419d = function0;
        this.f14420e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2090x5d56a08c(this.f14419d, this.f14420e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2090x5d56a08c) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        OnScreenPermissionComposableKt.RequestOnScreenPermissionComposable$lambda$2$3(this.f14420e, true);
        this.f14419d.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2096x116c61df.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.C2416gs;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionTextField$1$1", m19201f = "OnboardingAttributionInlineSecondaryComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionTextField$1$1 */
/* loaded from: classes3.dex */
public final class C2096x116c61df extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ C2416gs f14421d;

    /* renamed from: e */
    public final /* synthetic */ g02 f14422e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2096x116c61df(C2416gs c2416gs, g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14421d = c2416gs;
        this.f14422e = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2096x116c61df(this.f14421d, this.f14422e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2096x116c61df) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        C2416gs c2416gs = this.f14421d;
        if (!c2416gs.f19672a) {
            c2416gs.f19672a = true;
            g02.m11505a(this.f14422e);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2097x116c65a0.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.relocation.C0146a;
import androidx.compose.runtime.AbstractC0302h;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import p000.C2303f4;
import p000.C2416gs;
import p000.c81;
import p000.d04;
import p000.nt6;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionTextField$2$1", m19201f = "OnboardingAttributionInlineSecondaryComposable.kt", m19202l = {353, 354, 355}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionTextField$2$1 */
/* loaded from: classes3.dex */
public final class C2097x116c65a0 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ uy3 f14423A;

    /* renamed from: B */
    public final /* synthetic */ zx3 f14424B;

    /* renamed from: L */
    public final /* synthetic */ nt6 f14425L;

    /* renamed from: M */
    public final /* synthetic */ c81 f14426M;

    /* renamed from: N */
    public final /* synthetic */ nt6 f14427N;

    /* renamed from: d */
    public int f14428d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14429e;

    /* renamed from: i */
    public final /* synthetic */ C2416gs f14430i;

    /* renamed from: v */
    public final /* synthetic */ String f14431v;

    /* renamed from: w */
    public final /* synthetic */ C0146a f14432w;

    @Metadata(m14735d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14736d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionTextField$2$1$2", m19201f = "OnboardingAttributionInlineSecondaryComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionTextField$2$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Integer>, nv0<? super Boolean>, Object> {

        /* renamed from: d */
        public /* synthetic */ Object f14433d;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, nv0Var);
            anonymousClass2.f14433d = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Pair) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.f14433d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            int intValue = ((Number) pair.f27293d).intValue();
            return Boolean.valueOf(intValue > 0 && intValue == ((Number) pair.f27294e).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2097x116c65a0(boolean z, C2416gs c2416gs, String str, C0146a c0146a, uy3 uy3Var, zx3 zx3Var, nt6 nt6Var, c81 c81Var, nt6 nt6Var2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14429e = z;
        this.f14430i = c2416gs;
        this.f14431v = str;
        this.f14432w = c0146a;
        this.f14423A = uy3Var;
        this.f14424B = zx3Var;
        this.f14425L = nt6Var;
        this.f14426M = c81Var;
        this.f14427N = nt6Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2097x116c65a0(this.f14429e, this.f14430i, this.f14431v, this.f14432w, this.f14423A, this.f14424B, this.f14425L, this.f14426M, this.f14427N, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2097x116c65a0) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0093, code lost:
    
        if (r8.f14432w.m704a(null, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0095, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
    
        if (p000.ls2.m16239w(getF28564w()).mo928P(r9, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r9 != r6.f19674c) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.m15477t(r9, r1, r8) == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean AttributionTextField$lambda$6;
        int AttributionTextField$lambda$3;
        int AttributionTextField$lambda$32;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14428d;
        zx3 zx3Var = this.f14424B;
        C2416gs c2416gs = this.f14430i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            boolean z = this.f14429e;
            if (!z) {
                c2416gs.f19673b = false;
            }
            if (z) {
                AttributionTextField$lambda$6 = OnboardingAttributionInlineSecondaryComposableKt.AttributionTextField$lambda$6(this.f14423A);
                if (AttributionTextField$lambda$6) {
                    if (c2416gs.f19673b) {
                        if (this.f14431v == null) {
                            AttributionTextField$lambda$3 = OnboardingAttributionInlineSecondaryComposableKt.AttributionTextField$lambda$3(zx3Var);
                        }
                    }
                    C2303f4 c2303f4 = new C2303f4(25);
                    c2303f4.f17708i = this.f14425L;
                    c2303f4.f17709v = this.f14426M;
                    c2303f4.f17707e = this.f14427N;
                    VarHandle.storeStoreFence();
                    Flow m990l = AbstractC0302h.m990l(c2303f4);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                    this.f14428d = 1;
                }
            }
            return Unit.f27308a;
        }
        if (i == 1) {
            AbstractC3244b.m14748b(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                c2416gs.f19673b = true;
                AttributionTextField$lambda$32 = OnboardingAttributionInlineSecondaryComposableKt.AttributionTextField$lambda$3(zx3Var);
                c2416gs.f19674c = AttributionTextField$lambda$32;
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
            this.f14428d = 3;
        }
        d04 d04Var = new d04(9);
        this.f14428d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2098xc2c54155.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.runtime.AbstractC0302h;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.AbstractFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import p000.C3473nh;
import p000.nc1;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;
import p000.uy3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$OnboardingAttributionInlineSecondaryComposable$1$1", m19201f = "OnboardingAttributionInlineSecondaryComposable.kt", m19202l = {131}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$OnboardingAttributionInlineSecondaryComposable$1$1 */
/* loaded from: classes3.dex */
public final class C2098xc2c54155 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14434d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14435e;

    /* renamed from: i */
    public final /* synthetic */ StateFlow f14436i;

    /* renamed from: v */
    public final /* synthetic */ zt5 f14437v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f14438w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2098xc2c54155(q66 q66Var, StateFlow stateFlow, zt5 zt5Var, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14435e = q66Var;
        this.f14436i = stateFlow;
        this.f14437v = zt5Var;
        this.f14438w = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2098xc2c54155(this.f14435e, this.f14436i, this.f14437v, this.f14438w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2098xc2c54155) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14434d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            nc1 nc1Var = new nc1(3);
            nc1Var.f32206e = this.f14435e;
            VarHandle.storeStoreFence();
            Flow m990l = AbstractC0302h.m990l(nc1Var);
            C3473nh c3473nh = new C3473nh(4);
            c3473nh.f32374e = this.f14436i;
            c3473nh.f32375i = this.f14437v;
            c3473nh.f32376v = this.f14438w;
            VarHandle.storeStoreFence();
            this.f14434d = 1;
            if (((AbstractFlow) m990l).collect(c3473nh, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2109x27fed1e9.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.animation.core.C0054a;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.si1;
import p000.sz0;
import p000.te6;
import p000.uy3;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingCompletedNoticeComposableKt$OnboardingCompletedNoticeComposable$1$1", m19201f = "OnboardingCompletedNoticeComposable.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_NEPALI_VALUE, LanguageOuterClass.Language.LANGUAGE_MONGOLIAN_VALUE, LanguageOuterClass.Language.LANGUAGE_SWAHILI_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingCompletedNoticeComposableKt$OnboardingCompletedNoticeComposable$1$1 */
/* loaded from: classes3.dex */
public final class C2109x27fed1e9 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14439d;

    /* renamed from: e */
    public final /* synthetic */ C0054a f14440e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14441i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2109x27fed1e9(C0054a c0054a, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14440e = c0054a;
        this.f14441i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2109x27fed1e9(this.f14440e, this.f14441i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2109x27fed1e9) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(300, r9) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (androidx.compose.animation.core.C0054a.m393c(r11.f14440e, r6, r7, null, r9, 12) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(400, r11) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C2109x27fed1e9 c2109x27fed1e9;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14439d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14439d = 1;
        } else if (i == 1) {
            AbstractC3244b.m14748b(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC3244b.m14748b(obj);
                c2109x27fed1e9 = this;
                OnboardingCompletedNoticeComposableKt.OnboardingCompletedNoticeComposable$lambda$3(c2109x27fed1e9.f14441i, true);
                return Unit.f27308a;
            }
            AbstractC3244b.m14748b(obj);
            c2109x27fed1e9 = this;
            c2109x27fed1e9.f14439d = 3;
        }
        Float f = new Float(1.0f);
        te6 m21727d0 = zx6.m21727d0(300, 0, si1.f37592b, 2);
        this.f14439d = 2;
        c2109x27fed1e9 = this;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2110xf6ffff35.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.animation.core.C0054a;
import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ra0;
import p000.si1;
import p000.sz0;
import p000.te6;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingEducateBubbleIntroComposableKt$OnboardingEducateBubbleIntroComposable$1$1", m19201f = "OnboardingEducateBubbleIntroComposable.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_KANNADA_VALUE, LanguageOuterClass.Language.LANGUAGE_ESTONIAN_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingEducateBubbleIntroComposableKt$OnboardingEducateBubbleIntroComposable$1$1 */
/* loaded from: classes3.dex */
public final class C2110xf6ffff35 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14442d;

    /* renamed from: e */
    public final /* synthetic */ C0054a f14443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2110xf6ffff35(C0054a c0054a, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14443e = c0054a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2110xf6ffff35(this.f14443e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2110xf6ffff35) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (androidx.compose.animation.core.C0054a.m393c(r10.f14443e, r5, r6, null, r10, 12) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (kotlinx.coroutines.DelayKt.m15300b(1, r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14442d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14442d = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    AbstractC3244b.m14748b(obj);
                    return Unit.f27308a;
                }
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        Float f = new Float(92.0f);
        te6 m21727d0 = zx6.m21727d0(ColorExtractionConstants.MAXIMUM_BRIGHTNESS_THRESHOLD, 0, si1.f37593c, 2);
        this.f14442d = 2;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2111xa1b3b0ae.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.shared.language.Language;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.ok0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingLanguageSetupComposableKt$OnboardingLanguageSetupComposable$2$1", m19201f = "OnboardingLanguageSetupComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingLanguageSetupComposableKt$OnboardingLanguageSetupComposable$2$1 */
/* loaded from: classes3.dex */
public final class C2111xa1b3b0ae extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ uy3 f14444d;

    /* renamed from: e */
    public final /* synthetic */ List f14445e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14446i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2111xa1b3b0ae(uy3 uy3Var, List list, uy3 uy3Var2, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14444d = uy3Var;
        this.f14445e = list;
        this.f14446i = uy3Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2111xa1b3b0ae(this.f14444d, this.f14445e, this.f14446i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2111xa1b3b0ae) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        uy3 uy3Var;
        List OnboardingLanguageSetupComposable$lambda$7;
        List OnboardingLanguageSetupComposable$lambda$72;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        if (((Boolean) this.f14444d.getValue()).booleanValue()) {
            return Unit.f27308a;
        }
        List list = this.f14445e;
        ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Language) it.next()).getCode());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            uy3Var = this.f14446i;
            if (!hasNext) {
                break;
            }
            Object next = it2.next();
            OnboardingLanguageSetupComposable$lambda$72 = OnboardingLanguageSetupComposableKt.OnboardingLanguageSetupComposable$lambda$7(uy3Var);
            if (!OnboardingLanguageSetupComposable$lambda$72.contains((String) next)) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            OnboardingLanguageSetupComposable$lambda$7 = OnboardingLanguageSetupComposableKt.OnboardingLanguageSetupComposable$lambda$7(uy3Var);
            uy3Var.setValue(CollectionsKt.m14769Z(arrayList2, OnboardingLanguageSetupComposable$lambda$7));
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2112xfd851583.java =====
package com.wispr.p010ui.onboarding.composable;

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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$1$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {112}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$1$1 */
/* loaded from: classes3.dex */
public final class C2112xfd851583 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14449d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14450e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14451i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2112xfd851583(uy3 uy3Var, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14450e = z;
        this.f14451i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2112xfd851583(this.f14451i, this.f14450e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2112xfd851583) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14449d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (this.f14450e) {
                this.f14449d = 1;
                if (DelayKt.m15300b(2000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$4(this.f14451i, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2113xfd851944.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;
import p000.vb4;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$2$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {125}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$2$1 */
/* loaded from: classes3.dex */
public final class C2113xfd851944 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14452d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14453e;

    /* renamed from: i */
    public final /* synthetic */ g02 f14454i;

    /* renamed from: v */
    public final /* synthetic */ OnboardingViewModel f14455v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2113xfd851944(q66 q66Var, g02 g02Var, OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14453e = q66Var;
        this.f14454i = g02Var;
        this.f14455v = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2113xfd851944(this.f14453e, this.f14454i, this.f14455v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2113xfd851944) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14452d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            q66 q66Var = this.f14453e;
            if (q66Var.m18146c().f29821i.length() > 0) {
                vb4.m20012F(q66Var, "");
            }
            g02.m11505a(this.f14454i);
            FlowBubbleUseCaseImpl flowBubbleUseCase = this.f14455v.getFlowBubbleUseCase();
            FlowBubbleUIEvent.DisplayFlowBubble displayFlowBubble = FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE;
            this.f14452d = 1;
            if (flowBubbleUseCase.onUIEvent(displayFlowBubble, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2114xfd851d05.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.data.transcription.FileTranscribeResult;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.l61;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$3$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {131}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$3$1 */
/* loaded from: classes3.dex */
public final class C2114xfd851d05 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14456d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14457e;

    /* renamed from: i */
    public final /* synthetic */ q66 f14458i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f14459v;

    /* renamed from: w */
    public final /* synthetic */ Context f14460w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2114xfd851d05(OnboardingViewModel onboardingViewModel, q66 q66Var, uy3 uy3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14457e = onboardingViewModel;
        this.f14458i = q66Var;
        this.f14459v = uy3Var;
        this.f14460w = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2114xfd851d05(this.f14457e, this.f14458i, this.f14459v, this.f14460w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C2114xfd851d05) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14456d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14457e;
            MutableSharedFlow<FileTranscribeResult> fileTranscriptionFlow = onboardingViewModel.getFlowBubbleUseCase().getFileTranscriptionFlow();
            C2137a c2137a = new C2137a(0);
            c2137a.f14577e = onboardingViewModel;
            c2137a.f14578i = this.f14458i;
            c2137a.f14579v = this.f14459v;
            c2137a.f14580w = this.f14460w;
            VarHandle.storeStoreFence();
            this.f14456d = 1;
            if (fileTranscriptionFlow.collect(c2137a, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2115x632c952c.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.k46;
import p000.nv0;
import p000.q66;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "nonNullText", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$3$1$1$1$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$3$1$1$1$1 */
/* loaded from: classes3.dex */
final class C2115x632c952c extends SuspendLambda implements Function2<String, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public /* synthetic */ Object f14461d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14462e;

    /* renamed from: i */
    public final /* synthetic */ k46 f14463i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2115x632c952c(q66 q66Var, k46 k46Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14462e = q66Var;
        this.f14463i = k46Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        C2115x632c952c c2115x632c952c = new C2115x632c952c(this.f14462e, this.f14463i, nv0Var);
        c2115x632c952c.f14461d = obj;
        return c2115x632c952c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C2115x632c952c) create((String) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return Boolean.TRUE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.f14461d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        q66 q66Var = this.f14462e;
        int length = q66Var.m18146c().f29821i.length() > 0 ? q66Var.m18146c().f29821i.length() : 0;
        this.f14463i.m14542c(length, length, str);
        return Boolean.TRUE;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2116x5dff2c32.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.k46;
import p000.nv0;
import p000.q66;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$3$1$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {145}, m19203m = "emit", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$3$1$1$emit$1 */
/* loaded from: classes3.dex */
final class C2116x5dff2c32 extends ContinuationImpl {

    /* renamed from: A */
    public int f14464A;

    /* renamed from: d */
    public q66 f14465d;

    /* renamed from: e */
    public k46 f14466e;

    /* renamed from: i */
    public boolean f14467i;

    /* renamed from: v */
    public /* synthetic */ Object f14468v;

    /* renamed from: w */
    public final /* synthetic */ C2137a f14469w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2116x5dff2c32(C2137a c2137a, nv0 nv0Var) {
        super(nv0Var);
        this.f14469w = c2137a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14468v = obj;
        this.f14464A |= Integer.MIN_VALUE;
        return this.f14469w.m8058a(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2117xfd8520c6.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.shared.flow.FlowState;
import java.util.Objects;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$4$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$4$1 */
/* loaded from: classes3.dex */
public final class C2117xfd8520c6 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingStep.TiyValueRepStep f14470d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14471e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14472i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f14473v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2117xfd8520c6(OnboardingStep.TiyValueRepStep tiyValueRepStep, OnboardingViewModel onboardingViewModel, zt5 zt5Var, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14470d = tiyValueRepStep;
        this.f14471e = onboardingViewModel;
        this.f14472i = zt5Var;
        this.f14473v = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2117xfd8520c6(this.f14470d, this.f14471e, this.f14472i, this.f14473v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2117xfd8520c6) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowState OnboardingTiyValueRepComposable$lambda$0;
        TiyRep OnboardingTiyValueRepComposable$lambda$1;
        TiyRep OnboardingTiyValueRepComposable$lambda$12;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        OnboardingTiyValueRepComposable$lambda$0 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$0(this.f14472i);
        Objects.checkIndex(0, 3);
        if (OnboardingTiyValueRepComposable$lambda$0 != null) {
            boolean z = OnboardingTiyValueRepComposable$lambda$0 instanceof FlowState.Recording;
            uy3 uy3Var = this.f14473v;
            OnboardingViewModel onboardingViewModel = this.f14471e;
            OnboardingStep.TiyValueRepStep tiyValueRepStep = this.f14470d;
            if (z) {
                if (!(tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.EmailRecordingStep) && !(tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.NotesRecordingStep)) {
                    OnboardingTiyValueRepComposable$lambda$12 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                    onboardingViewModel.onRepDictationStarted(OnboardingTiyValueRepComposable$lambda$12);
                }
            } else if ((OnboardingTiyValueRepComposable$lambda$0 instanceof FlowState.Processing) && !(tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.EmailProcessingStep) && !(tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.NotesProcessingStep)) {
                OnboardingTiyValueRepComposable$lambda$1 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                onboardingViewModel.onRepDictationCompleted(OnboardingTiyValueRepComposable$lambda$1);
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2118x3d5e25fe.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.VoiceRecorder;
import java.io.File;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {254, 258, 268, 275}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1 */
/* loaded from: classes3.dex */
public final class C2118x3d5e25fe extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14474d;

    /* renamed from: e */
    public final /* synthetic */ VoiceRecorder f14475e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14476i;

    /* renamed from: v */
    public final /* synthetic */ OnboardingViewModel f14477v;

    /* renamed from: w */
    public final /* synthetic */ zt5 f14478w;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingViewModel f14479d;

        /* renamed from: e */
        public final /* synthetic */ zt5 f14480e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14479d = onboardingViewModel;
            this.f14480e = zt5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(this.f14479d, this.f14480e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TiyRep OnboardingTiyValueRepComposable$lambda$1;
            TiyRep OnboardingTiyValueRepComposable$lambda$12;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            zt5 zt5Var = this.f14480e;
            OnboardingTiyValueRepComposable$lambda$1 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(zt5Var);
            OnboardingViewModel onboardingViewModel = this.f14479d;
            if (onboardingViewModel.consumeRepDictationResult(OnboardingTiyValueRepComposable$lambda$1)) {
                OnboardingTiyValueRepComposable$lambda$12 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(zt5Var);
                onboardingViewModel.onRepTranscribeFailed(OnboardingTiyValueRepComposable$lambda$12);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$2", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingViewModel f14481d;

        /* renamed from: e */
        public final /* synthetic */ zt5 f14482e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14481d = onboardingViewModel;
            this.f14482e = zt5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass2(this.f14481d, this.f14482e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TiyRep OnboardingTiyValueRepComposable$lambda$1;
            TiyRep OnboardingTiyValueRepComposable$lambda$12;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            zt5 zt5Var = this.f14482e;
            OnboardingTiyValueRepComposable$lambda$1 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(zt5Var);
            OnboardingViewModel onboardingViewModel = this.f14481d;
            if (onboardingViewModel.consumeRepDictationResult(OnboardingTiyValueRepComposable$lambda$1)) {
                OnboardingTiyValueRepComposable$lambda$12 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(zt5Var);
                onboardingViewModel.onRepTranscribeFailed(OnboardingTiyValueRepComposable$lambda$12);
            }
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$3", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingViewModel f14483d;

        /* renamed from: e */
        public final /* synthetic */ zt5 f14484e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14483d = onboardingViewModel;
            this.f14484e = zt5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass3(this.f14483d, this.f14484e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TiyRep OnboardingTiyValueRepComposable$lambda$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            OnboardingTiyValueRepComposable$lambda$1 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(this.f14484e);
            this.f14483d.onRepDictationCancelled(OnboardingTiyValueRepComposable$lambda$1);
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2118x3d5e25fe(VoiceRecorder voiceRecorder, boolean z, OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14475e = voiceRecorder;
        this.f14476i = z;
        this.f14477v = onboardingViewModel;
        this.f14478w = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2118x3d5e25fe(this.f14475e, this.f14476i, this.f14477v, this.f14478w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2118x3d5e25fe) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0083, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r13, r1, r12) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r13, r1, r12) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        if (r13 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r13, r1, r12) == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14474d;
        boolean z = this.f14476i;
        zt5 zt5Var = this.f14478w;
        OnboardingViewModel onboardingViewModel = this.f14477v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            File stopRecording$default = VoiceRecorder.stopRecording$default(this.f14475e, null, 1, null);
            if (!z || stopRecording$default == null) {
                if (z) {
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    HandlerContext handlerContext = MainDispatcherLoader.f29212a;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(onboardingViewModel, zt5Var, null);
                    this.f14474d = 3;
                }
                if (!z) {
                }
            } else {
                C2119xe346ee72 c2119xe346ee72 = new C2119xe346ee72(onboardingViewModel, stopRecording$default, null);
                this.f14474d = 1;
                obj = TimeoutKt.m15383c(10000L, c2119xe346ee72, this);
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            AbstractC3244b.m14748b(obj);
            if (((Unit) obj) == null) {
                DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
                HandlerContext handlerContext2 = MainDispatcherLoader.f29212a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(onboardingViewModel, zt5Var, null);
                this.f14474d = 2;
            }
            if (!z) {
            }
        } else if (i == 2 || i == 3) {
            AbstractC3244b.m14748b(obj);
            if (!z) {
                DefaultScheduler defaultScheduler3 = Dispatchers.f28594a;
                HandlerContext handlerContext3 = MainDispatcherLoader.f29212a;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(onboardingViewModel, zt5Var, null);
                this.f14474d = 4;
            }
        } else {
            if (i != 4) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2119xe346ee72.java =====
package com.wispr.p010ui.onboarding.composable;

import com.revenuecat.purchases.p006ui.revenuecatui.helpers.ColorExtractionConstants;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import java.io.File;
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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$completed$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {ColorExtractionConstants.COLOR_COMPONENT_MASK}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$1$completed$1 */
/* loaded from: classes3.dex */
final class C2119xe346ee72 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14485d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14486e;

    /* renamed from: i */
    public final /* synthetic */ File f14487i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2119xe346ee72(OnboardingViewModel onboardingViewModel, File file, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14486e = onboardingViewModel;
        this.f14487i = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2119xe346ee72(this.f14486e, this.f14487i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2119xe346ee72) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14485d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = this.f14486e.getFlowBubbleUseCase();
            this.f14485d = 1;
            if (flowBubbleUseCase.transcribeAudioFile(this.f14487i, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2120x3d5e25ff.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.VoiceRecorder;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.wb3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$2", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$2$1$2 */
/* loaded from: classes3.dex */
public final class C2120x3d5e25ff extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ VoiceRecorder f14488d;

    /* renamed from: e */
    public final /* synthetic */ Context f14489e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14490i;

    /* renamed from: v */
    public final /* synthetic */ wb3 f14491v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2120x3d5e25ff(VoiceRecorder voiceRecorder, Context context, OnboardingViewModel onboardingViewModel, wb3 wb3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14488d = voiceRecorder;
        this.f14489e = context;
        this.f14490i = onboardingViewModel;
        this.f14491v = wb3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2120x3d5e25ff(this.f14488d, this.f14489e, this.f14490i, this.f14491v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2120x3d5e25ff) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        VoiceRecorder voiceRecorder = this.f14488d;
        if (VoiceRecorder.startRecording$default(voiceRecorder, this.f14489e, null, 2, null)) {
            this.f14490i.getFlowBubbleUseCase().collectForAudioLevel(this.f14491v, voiceRecorder.getLevelStateFlow());
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2121x3d6c3d7f.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$3$1$1", m19201f = "OnboardingTiyValueRepComposable.kt", m19202l = {311}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTiyValueRepComposableKt$OnboardingTiyValueRepComposable$5$2$2$3$1$1 */
/* loaded from: classes3.dex */
public final class C2121x3d6c3d7f extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14492d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14493e;

    /* renamed from: i */
    public final /* synthetic */ FlowBubbleUIEvent f14494i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2121x3d6c3d7f(OnboardingViewModel onboardingViewModel, FlowBubbleUIEvent flowBubbleUIEvent, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14493e = onboardingViewModel;
        this.f14494i = flowBubbleUIEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2121x3d6c3d7f(this.f14493e, this.f14494i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2121x3d6c3d7f) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14492d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = this.f14493e.getFlowBubbleUseCase();
            this.f14492d = 1;
            if (flowBubbleUseCase.onUIEvent(this.f14494i, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2122x268f9ad.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.StorageError;
import com.wispr.transcription.VoiceRecorder;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import p000.C0622au;
import p000.l61;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {131}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$1$1 */
/* loaded from: classes3.dex */
public final class C2122x268f9ad extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14495d;

    /* renamed from: e */
    public final /* synthetic */ VoiceRecorder f14496e;

    /* renamed from: i */
    public final /* synthetic */ Context f14497i;

    /* renamed from: v */
    public final /* synthetic */ OnboardingViewModel f14498v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2122x268f9ad(VoiceRecorder voiceRecorder, Context context, OnboardingViewModel onboardingViewModel, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14496e = voiceRecorder;
        this.f14497i = context;
        this.f14498v = onboardingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2122x268f9ad(this.f14496e, this.f14497i, this.f14498v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C2122x268f9ad) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14495d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            SharedFlow<StorageError> storageErrorFlow = this.f14496e.getStorageErrorFlow();
            C0622au c0622au = new C0622au(7);
            c0622au.f7167e = this.f14497i;
            c0622au.f7168i = this.f14498v;
            VarHandle.storeStoreFence();
            this.f14495d = 1;
            if (storageErrorFlow.collect(c0622au, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2123xc2d75fc.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nq5;
import p000.nv0;
import p000.q71;
import p000.sz0;
import p000.yz1;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$1$1 */
/* loaded from: classes3.dex */
public final class C2123xc2d75fc extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ yz1 f14499d;

    /* renamed from: e */
    public final /* synthetic */ nq5 f14500e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2123xc2d75fc(yz1 yz1Var, nq5 nq5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14499d = yz1Var;
        this.f14500e = nq5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2123xc2d75fc(this.f14499d, this.f14500e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2123xc2d75fc) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        yz1.m21442a(this.f14499d);
        nq5 nq5Var = this.f14500e;
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2124xb6c41a8b.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.runtime.AbstractC0302h;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.AbstractFlow;
import kotlinx.coroutines.flow.Flow;
import p000.C0622au;
import p000.nc1;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;
import p000.y13;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {y13.f42929j}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$1$1 */
/* loaded from: classes3.dex */
public final class C2124xb6c41a8b extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14501d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14502e;

    /* renamed from: i */
    public final /* synthetic */ Function0 f14503i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2124xb6c41a8b(q66 q66Var, Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14502e = q66Var;
        this.f14503i = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2124xb6c41a8b(this.f14502e, this.f14503i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2124xb6c41a8b) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14501d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            q66 q66Var = this.f14502e;
            String obj2 = q66Var.m18146c().f29821i.toString();
            nc1 nc1Var = new nc1(4);
            nc1Var.f32206e = q66Var;
            VarHandle.storeStoreFence();
            Flow m990l = AbstractC0302h.m990l(nc1Var);
            C0622au c0622au = new C0622au(8);
            c0622au.f7168i = obj2;
            c0622au.f7167e = this.f14503i;
            VarHandle.storeStoreFence();
            this.f14501d = 1;
            if (((AbstractFlow) m990l).collect(c0622au, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2125xb6c41e4c.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.data.transcription.FileTranscribeResult;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import p000.l61;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$2$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {267}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$2$1 */
/* loaded from: classes3.dex */
public final class C2125xb6c41e4c extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14504d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14505e;

    /* renamed from: i */
    public final /* synthetic */ q66 f14506i;

    /* renamed from: v */
    public final /* synthetic */ uy3 f14507v;

    /* renamed from: w */
    public final /* synthetic */ Context f14508w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2125xb6c41e4c(OnboardingViewModel onboardingViewModel, q66 q66Var, uy3 uy3Var, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14505e = onboardingViewModel;
        this.f14506i = q66Var;
        this.f14507v = uy3Var;
        this.f14508w = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2125xb6c41e4c(this.f14505e, this.f14506i, this.f14507v, this.f14508w, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C2125xb6c41e4c) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14504d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            OnboardingViewModel onboardingViewModel = this.f14505e;
            MutableSharedFlow<FileTranscribeResult> fileTranscriptionFlow = onboardingViewModel.getFlowBubbleUseCase().getFileTranscriptionFlow();
            C2137a c2137a = new C2137a(1);
            c2137a.f14577e = onboardingViewModel;
            c2137a.f14578i = this.f14506i;
            c2137a.f14579v = this.f14507v;
            c2137a.f14580w = this.f14508w;
            VarHandle.storeStoreFence();
            this.f14504d = 1;
            if (fileTranscriptionFlow.collect(c2137a, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2126x83414533.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p000.k46;
import p000.nv0;
import p000.q66;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14736d2 = {"<anonymous>", "", "nonNullText", ""}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$2$1$1$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$2$1$1$1$1 */
/* loaded from: classes3.dex */
final class C2126x83414533 extends SuspendLambda implements Function2<String, nv0<? super Boolean>, Object> {

    /* renamed from: d */
    public /* synthetic */ Object f14509d;

    /* renamed from: e */
    public final /* synthetic */ q66 f14510e;

    /* renamed from: i */
    public final /* synthetic */ k46 f14511i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2126x83414533(q66 q66Var, k46 k46Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14510e = q66Var;
        this.f14511i = k46Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        C2126x83414533 c2126x83414533 = new C2126x83414533(this.f14510e, this.f14511i, nv0Var);
        c2126x83414533.f14509d = obj;
        return c2126x83414533;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C2126x83414533) create((String) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return Boolean.TRUE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.f14509d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        q66 q66Var = this.f14510e;
        int length = q66Var.m18146c().f29821i.length() > 0 ? q66Var.m18146c().f29821i.length() : 0;
        this.f14511i.m14542c(length, length, str);
        return Boolean.TRUE;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2127xa56faacb.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p000.k46;
import p000.nv0;
import p000.q66;
import p000.sz0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$2$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {277}, m19203m = "emit", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$2$1$1$emit$1 */
/* loaded from: classes3.dex */
final class C2127xa56faacb extends ContinuationImpl {

    /* renamed from: d */
    public q66 f14512d;

    /* renamed from: e */
    public k46 f14513e;

    /* renamed from: i */
    public /* synthetic */ Object f14514i;

    /* renamed from: v */
    public final /* synthetic */ C2137a f14515v;

    /* renamed from: w */
    public int f14516w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2127xa56faacb(C2137a c2137a, nv0 nv0Var) {
        super(nv0Var);
        this.f14515v = c2137a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f14514i = obj;
        this.f14516w |= Integer.MIN_VALUE;
        return this.f14515v.m8058a(null, this);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2128xb6c425ce.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.g02;
import p000.nv0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$4$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$4$1 */
/* loaded from: classes3.dex */
public final class C2128xb6c425ce extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f14517d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2128xb6c425ce(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14517d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2128xb6c425ce(this.f14517d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2128xb6c425ce) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f14517d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2129xb6c4298f.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import androidx.lifecycle.C0508l;
import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.VoiceRecorder;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.aj4;
import p000.ej4;
import p000.g02;
import p000.nq5;
import p000.nv0;
import p000.q71;
import p000.ra0;
import p000.sz0;
import p000.uy3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$5$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {402}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$5$1 */
/* loaded from: classes3.dex */
public final class C2129xb6c4298f extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ C0508l f14518A;

    /* renamed from: B */
    public final /* synthetic */ OnboardingStep.TIYOnboardingStep f14519B;

    /* renamed from: L */
    public final /* synthetic */ uy3 f14520L;

    /* renamed from: M */
    public final /* synthetic */ g02 f14521M;

    /* renamed from: N */
    public final /* synthetic */ nq5 f14522N;

    /* renamed from: O */
    public final /* synthetic */ VoiceRecorder f14523O;

    /* renamed from: P */
    public final /* synthetic */ Context f14524P;

    /* renamed from: d */
    public int f14525d;

    /* renamed from: e */
    public final /* synthetic */ aj4 f14526e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14527i;

    /* renamed from: v */
    public final /* synthetic */ boolean f14528v;

    /* renamed from: w */
    public final /* synthetic */ OnboardingViewModel f14529w;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$5$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$3$5$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ VoiceRecorder f14530d;

        /* renamed from: e */
        public final /* synthetic */ Context f14531e;

        /* renamed from: i */
        public final /* synthetic */ OnboardingViewModel f14532i;

        /* renamed from: v */
        public final /* synthetic */ C0508l f14533v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VoiceRecorder voiceRecorder, Context context, OnboardingViewModel onboardingViewModel, C0508l c0508l, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14530d = voiceRecorder;
            this.f14531e = context;
            this.f14532i = onboardingViewModel;
            this.f14533v = c0508l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(this.f14530d, this.f14531e, this.f14532i, this.f14533v, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            VoiceRecorder voiceRecorder = this.f14530d;
            if (VoiceRecorder.startRecording$default(voiceRecorder, this.f14531e, null, 2, null)) {
                this.f14532i.getFlowBubbleUseCase().collectForAudioLevel(this.f14533v, voiceRecorder.getLevelStateFlow());
            }
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2129xb6c4298f(aj4 aj4Var, boolean z, boolean z2, OnboardingViewModel onboardingViewModel, C0508l c0508l, OnboardingStep.TIYOnboardingStep tIYOnboardingStep, uy3 uy3Var, g02 g02Var, nq5 nq5Var, VoiceRecorder voiceRecorder, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14526e = aj4Var;
        this.f14527i = z;
        this.f14528v = z2;
        this.f14529w = onboardingViewModel;
        this.f14518A = c0508l;
        this.f14519B = tIYOnboardingStep;
        this.f14520L = uy3Var;
        this.f14521M = g02Var;
        this.f14522N = nq5Var;
        this.f14523O = voiceRecorder;
        this.f14524P = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2129xb6c4298f(this.f14526e, this.f14527i, this.f14528v, this.f14529w, this.f14518A, this.f14519B, this.f14520L, this.f14521M, this.f14522N, this.f14523O, this.f14524P, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2129xb6c4298f) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14525d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            aj4 aj4Var = this.f14526e;
            if (!ej4.m10074a(aj4Var.getStatus()) || this.f14527i || this.f14528v) {
                if (!(this.f14519B instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) && (((Boolean) this.f14520L.getValue()).booleanValue() || !ej4.m10074a(aj4Var.getStatus()))) {
                    g02.m11505a(this.f14521M);
                    nq5 nq5Var = this.f14522N;
                    if (nq5Var != null) {
                        ((q71) nq5Var).m18154b();
                    }
                }
                return Unit.f27308a;
            }
            OnboardingViewModel onboardingViewModel = this.f14529w;
            if (onboardingViewModel.consumeRepMicRecovery()) {
                return Unit.f27308a;
            }
            onboardingViewModel.resetMicRequestCount();
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.f29260e;
            Context context = this.f14524P;
            VoiceRecorder voiceRecorder = this.f14523O;
            C0508l c0508l = this.f14518A;
            BuildersKt.m15240d(c0508l, defaultIoScheduler, null, new AnonymousClass1(voiceRecorder, context, onboardingViewModel, c0508l, null), 2);
            FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
            FlowBubbleUIEvent.StartDictation startDictation = new FlowBubbleUIEvent.StartDictation(false, false);
            this.f14525d = 1;
            if (flowBubbleUseCase.onUIEvent(startDictation, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2130xc2d813f.java =====
package com.wispr.p010ui.onboarding.composable;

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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$4$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {447}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$4$1 */
/* loaded from: classes3.dex */
public final class C2130xc2d813f extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14534d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14535e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14536i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2130xc2d813f(uy3 uy3Var, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14535e = z;
        this.f14536i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2130xc2d813f(this.f14536i, this.f14535e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2130xc2d813f) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14534d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (this.f14535e) {
                this.f14534d = 1;
                if (DelayKt.m15300b(2000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f27308a;
        }
        if (i != 1) {
            ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC3244b.m14748b(obj);
        OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$7(this.f14536i, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2131x271cf0ed.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.VoiceRecorder;
import java.io.File;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.aj4;
import p000.nv0;
import p000.ra0;
import p000.sz0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {658, 662, 670, 675}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1 */
/* loaded from: classes3.dex */
public final class C2131x271cf0ed extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ aj4 f14537A;

    /* renamed from: d */
    public int f14538d;

    /* renamed from: e */
    public final /* synthetic */ VoiceRecorder f14539e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14540i;

    /* renamed from: v */
    public final /* synthetic */ OnboardingViewModel f14541v;

    /* renamed from: w */
    public final /* synthetic */ zt5 f14542w;

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingViewModel f14543d;

        /* renamed from: e */
        public final /* synthetic */ zt5 f14544e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14543d = onboardingViewModel;
            this.f14544e = zt5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass1(this.f14543d, this.f14544e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean OnboardingTryItYourselfComposable$lambda$4$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            OnboardingTryItYourselfComposable$lambda$4$0 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$0(this.f14544e);
            this.f14543d.onNoAudioTextError(OnboardingTryItYourselfComposable$lambda$4$0);
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$2", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingViewModel f14545d;

        /* renamed from: e */
        public final /* synthetic */ zt5 f14546e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OnboardingViewModel onboardingViewModel, zt5 zt5Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14545d = onboardingViewModel;
            this.f14546e = zt5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass2(this.f14545d, this.f14546e, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean OnboardingTryItYourselfComposable$lambda$4$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            OnboardingTryItYourselfComposable$lambda$4$0 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$0(this.f14546e);
            this.f14545d.onNoAudioTextError(OnboardingTryItYourselfComposable$lambda$4$0);
            return Unit.f27308a;
        }
    }

    @Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    @sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$3", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
    /* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

        /* renamed from: d */
        public final /* synthetic */ OnboardingViewModel f14547d;

        /* renamed from: e */
        public final /* synthetic */ aj4 f14548e;

        /* renamed from: i */
        public final /* synthetic */ zt5 f14549i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OnboardingViewModel onboardingViewModel, aj4 aj4Var, zt5 zt5Var, nv0 nv0Var) {
            super(2, nv0Var);
            this.f14547d = onboardingViewModel;
            this.f14548e = aj4Var;
            this.f14549i = zt5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final nv0 create(Object obj, nv0 nv0Var) {
            return new AnonymousClass3(this.f14547d, this.f14548e, this.f14549i, nv0Var);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean OnboardingTryItYourselfComposable$lambda$4$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
            AbstractC3244b.m14748b(obj);
            OnboardingTryItYourselfComposable$lambda$4$0 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$0(this.f14549i);
            this.f14547d.onTextFieldFocused(OnboardingTryItYourselfComposable$lambda$4$0, this.f14548e.getStatus());
            return Unit.f27308a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2131x271cf0ed(VoiceRecorder voiceRecorder, boolean z, OnboardingViewModel onboardingViewModel, zt5 zt5Var, aj4 aj4Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14539e = voiceRecorder;
        this.f14540i = z;
        this.f14541v = onboardingViewModel;
        this.f14542w = zt5Var;
        this.f14537A = aj4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2131x271cf0ed(this.f14539e, this.f14540i, this.f14541v, this.f14542w, this.f14537A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2131x271cf0ed) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0086, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r13, r1, r12) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r13, r1, r12) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r13 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (kotlinx.coroutines.BuildersKt.m15243g(r13, r1, r12) == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14538d;
        boolean z = this.f14540i;
        zt5 zt5Var = this.f14542w;
        OnboardingViewModel onboardingViewModel = this.f14541v;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            File stopRecording$default = VoiceRecorder.stopRecording$default(this.f14539e, null, 1, null);
            if (!z || stopRecording$default == null) {
                if (z) {
                    DefaultScheduler defaultScheduler = Dispatchers.f28594a;
                    HandlerContext handlerContext = MainDispatcherLoader.f29212a;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(onboardingViewModel, zt5Var, null);
                    this.f14538d = 3;
                }
                if (!z) {
                }
            } else {
                C2132x2f79cae1 c2132x2f79cae1 = new C2132x2f79cae1(onboardingViewModel, stopRecording$default, null);
                this.f14538d = 1;
                obj = TimeoutKt.m15383c(10000L, c2132x2f79cae1, this);
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            AbstractC3244b.m14748b(obj);
            if (((Unit) obj) == null) {
                DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
                HandlerContext handlerContext2 = MainDispatcherLoader.f29212a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(onboardingViewModel, zt5Var, null);
                this.f14538d = 2;
            }
            if (!z) {
            }
        } else if (i == 2 || i == 3) {
            AbstractC3244b.m14748b(obj);
            if (!z) {
                DefaultScheduler defaultScheduler3 = Dispatchers.f28594a;
                HandlerContext handlerContext3 = MainDispatcherLoader.f29212a;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(onboardingViewModel, this.f14537A, zt5Var, null);
                this.f14538d = 4;
            }
        } else {
            if (i != 4) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2132x2f79cae1.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import java.io.File;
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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$completed$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {659}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$1$completed$1 */
/* loaded from: classes3.dex */
final class C2132x2f79cae1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14550d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14551e;

    /* renamed from: i */
    public final /* synthetic */ File f14552i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2132x2f79cae1(OnboardingViewModel onboardingViewModel, File file, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14551e = onboardingViewModel;
        this.f14552i = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2132x2f79cae1(this.f14551e, this.f14552i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2132x2f79cae1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14550d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = this.f14551e.getFlowBubbleUseCase();
            this.f14550d = 1;
            if (flowBubbleUseCase.transcribeAudioFile(this.f14552i, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2133x271cf0ee.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.VoiceRecorder;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.wb3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$2", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$2 */
/* loaded from: classes3.dex */
public final class C2133x271cf0ee extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ VoiceRecorder f14553d;

    /* renamed from: e */
    public final /* synthetic */ Context f14554e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14555i;

    /* renamed from: v */
    public final /* synthetic */ wb3 f14556v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2133x271cf0ee(VoiceRecorder voiceRecorder, Context context, OnboardingViewModel onboardingViewModel, wb3 wb3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14553d = voiceRecorder;
        this.f14554e = context;
        this.f14555i = onboardingViewModel;
        this.f14556v = wb3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2133x271cf0ee(this.f14553d, this.f14554e, this.f14555i, this.f14556v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2133x271cf0ee) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        VoiceRecorder voiceRecorder = this.f14553d;
        if (VoiceRecorder.startRecording$default(voiceRecorder, this.f14554e, null, 2, null)) {
            this.f14555i.getFlowBubbleUseCase().collectForAudioLevel(this.f14556v, voiceRecorder.getLevelStateFlow());
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2134x271cf0ef.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.transcription.VoiceRecorder;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.wb3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$3", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$3$1$3 */
/* loaded from: classes3.dex */
public final class C2134x271cf0ef extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ VoiceRecorder f14557d;

    /* renamed from: e */
    public final /* synthetic */ Context f14558e;

    /* renamed from: i */
    public final /* synthetic */ OnboardingViewModel f14559i;

    /* renamed from: v */
    public final /* synthetic */ wb3 f14560v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2134x271cf0ef(VoiceRecorder voiceRecorder, Context context, OnboardingViewModel onboardingViewModel, wb3 wb3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14557d = voiceRecorder;
        this.f14558e = context;
        this.f14559i = onboardingViewModel;
        this.f14560v = wb3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2134x271cf0ef(this.f14557d, this.f14558e, this.f14559i, this.f14560v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2134x271cf0ef) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        VoiceRecorder voiceRecorder = this.f14557d;
        if (VoiceRecorder.startRecording$default(voiceRecorder, this.f14558e, null, 2, null)) {
            this.f14559i.getFlowBubbleUseCase().collectForAudioLevel(this.f14560v, voiceRecorder.getLevelStateFlow());
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2135x27473770.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$6$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {798}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$5$6$1$1 */
/* loaded from: classes3.dex */
public final class C2135x27473770 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14561d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14562e;

    /* renamed from: i */
    public final /* synthetic */ FlowBubbleUIEvent f14563i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2135x27473770(OnboardingViewModel onboardingViewModel, FlowBubbleUIEvent flowBubbleUIEvent, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14562e = onboardingViewModel;
        this.f14563i = flowBubbleUIEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2135x27473770(this.f14562e, this.f14563i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2135x27473770) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14561d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            FlowBubbleUseCaseImpl flowBubbleUseCase = this.f14562e.getFlowBubbleUseCase();
            this.f14561d = 1;
            if (flowBubbleUseCase.onUIEvent(this.f14563i, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2136xb6e05c52.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.shared.flow.FlowState;
import java.util.Objects;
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
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$6$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$OnboardingTryItYourselfComposable$3$5$6$1 */
/* loaded from: classes3.dex */
public final class C2136xb6e05c52 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ OnboardingStep.TIYOnboardingStep f14564d;

    /* renamed from: e */
    public final /* synthetic */ OnboardingViewModel f14565e;

    /* renamed from: i */
    public final /* synthetic */ boolean f14566i;

    /* renamed from: v */
    public final /* synthetic */ zt5 f14567v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2136xb6e05c52(OnboardingStep.TIYOnboardingStep tIYOnboardingStep, OnboardingViewModel onboardingViewModel, boolean z, zt5 zt5Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14564d = tIYOnboardingStep;
        this.f14565e = onboardingViewModel;
        this.f14566i = z;
        this.f14567v = zt5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2136xb6e05c52(this.f14564d, this.f14565e, this.f14566i, this.f14567v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2136xb6e05c52) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowState OnboardingTryItYourselfComposable$lambda$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        OnboardingTryItYourselfComposable$lambda$0 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$0(this.f14567v);
        boolean z = OnboardingTryItYourselfComposable$lambda$0 instanceof FlowState.Recording;
        boolean z2 = this.f14566i;
        OnboardingViewModel onboardingViewModel = this.f14565e;
        OnboardingStep.TIYOnboardingStep tIYOnboardingStep = this.f14564d;
        if (z) {
            Objects.checkIndex(0, 3);
            if (tIYOnboardingStep == null || (!(tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep) && !(tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep))) {
                onboardingViewModel.startDictation(z2);
            }
        } else if (OnboardingTryItYourselfComposable$lambda$0 instanceof FlowState.Processing) {
            Objects.checkIndex(0, 3);
            if (tIYOnboardingStep == null || (!(tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep) && !(tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingStep))) {
                onboardingViewModel.onDictationCompleted(z2);
            }
        } else if (!Intrinsics.m14858c(OnboardingTryItYourselfComposable$lambda$0, FlowState.Ready.INSTANCE) && !Intrinsics.m14858c(OnboardingTryItYourselfComposable$lambda$0, FlowState.Idle.INSTANCE) && !(OnboardingTryItYourselfComposable$lambda$0 instanceof FlowState.Error) && !(OnboardingTryItYourselfComposable$lambda$0 instanceof FlowState.Repair)) {
            ra0.m18540d();
            return null;
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/C2137a.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import com.wispr.data.transcription.FileTranscribeResult;
import com.wispr.data.transcription.TranscribeResult;
import com.wispr.data.transcription.TranscriptionContractKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.TiyRepExampleMatch;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import kotlin.AbstractC3244b;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import p000.k46;
import p000.nv0;
import p000.oe4;
import p000.q66;
import p000.ra0;
import p000.uy3;
import p000.y13;

/* renamed from: com.wispr.ui.onboarding.composable.a */
/* loaded from: classes3.dex */
public final class C2137a implements FlowCollector {

    /* renamed from: d */
    public final /* synthetic */ int f14576d;

    /* renamed from: e */
    public /* synthetic */ OnboardingViewModel f14577e;

    /* renamed from: i */
    public /* synthetic */ q66 f14578i;

    /* renamed from: v */
    public /* synthetic */ uy3 f14579v;

    /* renamed from: w */
    public /* synthetic */ Context f14580w;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0123  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12, types: [q66] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8058a(FileTranscribeResult fileTranscribeResult, nv0 nv0Var) {
        C2116x5dff2c32 c2116x5dff2c32;
        int i;
        TiyRep OnboardingTiyValueRepComposable$lambda$1;
        TiyRep OnboardingTiyValueRepComposable$lambda$12;
        TiyRep OnboardingTiyValueRepComposable$lambda$13;
        q66 q66Var;
        q66 q66Var2;
        Object handleTranscribeResult;
        k46 k46Var;
        boolean z;
        TiyRep OnboardingTiyValueRepComposable$lambda$14;
        C2127xa56faacb c2127xa56faacb;
        int i2;
        boolean OnboardingTryItYourselfComposable$lambda$4$0;
        k46 k46Var2;
        Object handleTranscribeResult2;
        boolean OnboardingTryItYourselfComposable$lambda$4$02;
        q66 q66Var3 = "call to 'resume' before 'invoke' with coroutine";
        switch (this.f14576d) {
            case 0:
                uy3 uy3Var = this.f14579v;
                OnboardingViewModel onboardingViewModel = this.f14577e;
                if (nv0Var instanceof C2116x5dff2c32) {
                    c2116x5dff2c32 = (C2116x5dff2c32) nv0Var;
                    int i3 = c2116x5dff2c32.f14464A;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c2116x5dff2c32.f14464A = i3 - Integer.MIN_VALUE;
                        Object obj = c2116x5dff2c32.f14468v;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
                        i = c2116x5dff2c32.f14464A;
                        if (i != 0) {
                            AbstractC3244b.m14748b(obj);
                            OnboardingTiyValueRepComposable$lambda$1 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                            if (!onboardingViewModel.consumeRepDictationResult(OnboardingTiyValueRepComposable$lambda$1)) {
                                return Unit.f27308a;
                            }
                            TranscribeResult transcribeResult = fileTranscribeResult != null ? fileTranscribeResult.getTranscribeResult() : null;
                            String plainText = transcribeResult != null ? transcribeResult.getPlainText() : null;
                            if (plainText == null || plainText.length() == 0) {
                                OnboardingTiyValueRepComposable$lambda$12 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                                onboardingViewModel.onRepTranscribeFailed(OnboardingTiyValueRepComposable$lambda$12);
                                return Unit.f27308a;
                            }
                            TiyRepExampleMatch tiyRepExampleMatch = TiyRepExampleMatch.INSTANCE;
                            OnboardingTiyValueRepComposable$lambda$13 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                            String llmText = transcribeResult.getLlmText();
                            if (llmText == null) {
                                llmText = plainText;
                            }
                            boolean matches = tiyRepExampleMatch.matches(OnboardingTiyValueRepComposable$lambda$13, llmText);
                            double toAudioDurationSecondsDouble = TranscriptionContractKt.getToAudioDurationSecondsDouble(transcribeResult);
                            q66 q66Var4 = this.f14578i;
                            Context context = this.f14580w;
                            k46 m18149f = q66Var4.m18149f();
                            try {
                                oe4.m17538r(m18149f);
                                FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
                                String packageName = context.getApplicationContext().getPackageName();
                                String llmText2 = transcribeResult.getLlmText();
                                String detectedLanguage = transcribeResult.getDetectedLanguage();
                                Double d = new Double(toAudioDurationSecondsDouble);
                                C2115x632c952c c2115x632c952c = new C2115x632c952c(q66Var4, m18149f, null);
                                c2116x5dff2c32.f14465d = q66Var4;
                                c2116x5dff2c32.f14466e = m18149f;
                                c2116x5dff2c32.f14467i = matches;
                                c2116x5dff2c32.f14464A = 1;
                                q66Var = q66Var4;
                                try {
                                    handleTranscribeResult = flowBubbleUseCase.handleTranscribeResult(plainText, (r45 & 2) != 0 ? null : null, (r45 & 4) != 0 ? null : llmText2, (r45 & 8) != 0 ? null : packageName, (r45 & 16) != 0 ? null : detectedLanguage, (r45 & 32) != 0 ? null : d, (r45 & 64) != 0 ? null : null, (r45 & 128) != 0 ? null : null, (r45 & y13.f42929j) != 0, (r45 & 512) != 0, (r45 & 1024) != 0 ? null : null, (r45 & 2048) != 0 ? null : null, (r45 & 4096) != 0 ? null : null, (r45 & 8192) != 0 ? null : null, (r45 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : null, (32768 & r45) != 0 ? null : null, (65536 & r45) != 0 ? null : null, (r45 & 131072) != 0 ? null : null, c2115x632c952c, c2116x5dff2c32);
                                    if (handleTranscribeResult == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    k46Var = m18149f;
                                    z = matches;
                                    q66Var2 = q66Var;
                                } catch (Throwable th) {
                                    th = th;
                                    q66Var2 = q66Var;
                                    q66Var2.m18148e(false);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                q66Var = q66Var4;
                            }
                        } else {
                            if (i != 1) {
                                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z = c2116x5dff2c32.f14467i;
                            k46Var = c2116x5dff2c32.f14466e;
                            q66Var2 = c2116x5dff2c32.f14465d;
                            try {
                                AbstractC3244b.m14748b(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                q66Var2.m18148e(false);
                                throw th;
                            }
                        }
                        q66Var2.m18145b(k46Var);
                        q66Var2.m18148e(false);
                        OnboardingTiyValueRepComposable$lambda$14 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                        onboardingViewModel.onRepTranscribeCompleted(OnboardingTiyValueRepComposable$lambda$14, z);
                        return Unit.f27308a;
                    }
                }
                c2116x5dff2c32 = new C2116x5dff2c32(this, nv0Var);
                Object obj2 = c2116x5dff2c32.f14468v;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f27361d;
                i = c2116x5dff2c32.f14464A;
                if (i != 0) {
                }
                q66Var2.m18145b(k46Var);
                q66Var2.m18148e(false);
                OnboardingTiyValueRepComposable$lambda$14 = OnboardingTiyValueRepComposableKt.OnboardingTiyValueRepComposable$lambda$1(uy3Var);
                onboardingViewModel.onRepTranscribeCompleted(OnboardingTiyValueRepComposable$lambda$14, z);
                return Unit.f27308a;
            default:
                uy3 uy3Var2 = this.f14579v;
                OnboardingViewModel onboardingViewModel2 = this.f14577e;
                try {
                    if (nv0Var instanceof C2127xa56faacb) {
                        c2127xa56faacb = (C2127xa56faacb) nv0Var;
                        int i4 = c2127xa56faacb.f14516w;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            c2127xa56faacb.f14516w = i4 - Integer.MIN_VALUE;
                            Object obj3 = c2127xa56faacb.f14514i;
                            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.f27361d;
                            i2 = c2127xa56faacb.f14516w;
                            if (i2 != 0) {
                                AbstractC3244b.m14748b(obj3);
                                TranscribeResult transcribeResult2 = fileTranscribeResult != null ? fileTranscribeResult.getTranscribeResult() : null;
                                String plainText2 = transcribeResult2 != null ? transcribeResult2.getPlainText() : null;
                                if (plainText2 == null || plainText2.length() == 0) {
                                    OnboardingTryItYourselfComposable$lambda$4$0 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$0(uy3Var2);
                                    onboardingViewModel2.onNoAudioTextError(OnboardingTryItYourselfComposable$lambda$4$0);
                                    return Unit.f27308a;
                                }
                                double toAudioDurationSecondsDouble2 = TranscriptionContractKt.getToAudioDurationSecondsDouble(transcribeResult2);
                                q66 q66Var5 = this.f14578i;
                                Context context2 = this.f14580w;
                                k46 m18149f2 = q66Var5.m18149f();
                                oe4.m17538r(m18149f2);
                                FlowBubbleUseCaseImpl flowBubbleUseCase2 = onboardingViewModel2.getFlowBubbleUseCase();
                                String packageName2 = context2.getApplicationContext().getPackageName();
                                String llmText3 = transcribeResult2.getLlmText();
                                String detectedLanguage2 = transcribeResult2.getDetectedLanguage();
                                Double d2 = new Double(toAudioDurationSecondsDouble2);
                                C2126x83414533 c2126x83414533 = new C2126x83414533(q66Var5, m18149f2, null);
                                c2127xa56faacb.f14512d = q66Var5;
                                c2127xa56faacb.f14513e = m18149f2;
                                c2127xa56faacb.f14516w = 1;
                                k46Var2 = m18149f2;
                                handleTranscribeResult2 = flowBubbleUseCase2.handleTranscribeResult(plainText2, (r45 & 2) != 0 ? null : null, (r45 & 4) != 0 ? null : llmText3, (r45 & 8) != 0 ? null : packageName2, (r45 & 16) != 0 ? null : detectedLanguage2, (r45 & 32) != 0 ? null : d2, (r45 & 64) != 0 ? null : null, (r45 & 128) != 0 ? null : null, (r45 & y13.f42929j) != 0, (r45 & 512) != 0, (r45 & 1024) != 0 ? null : null, (r45 & 2048) != 0 ? null : null, (r45 & 4096) != 0 ? null : null, (r45 & 8192) != 0 ? null : null, (r45 & AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED) != 0 ? null : null, (32768 & r45) != 0 ? null : null, (65536 & r45) != 0 ? null : null, (r45 & 131072) != 0 ? null : null, c2126x83414533, c2127xa56faacb);
                                q66Var3 = q66Var5;
                                if (handleTranscribeResult2 == coroutineSingletons3) {
                                    return coroutineSingletons3;
                                }
                            } else {
                                if (i2 != 1) {
                                    ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                k46Var2 = c2127xa56faacb.f14513e;
                                q66 q66Var6 = c2127xa56faacb.f14512d;
                                AbstractC3244b.m14748b(obj3);
                                q66Var3 = q66Var6;
                            }
                            q66Var3.m18145b(k46Var2);
                            q66Var3.m18148e(false);
                            OnboardingTryItYourselfComposable$lambda$4$02 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$0(uy3Var2);
                            if (OnboardingTryItYourselfComposable$lambda$4$02) {
                                onboardingViewModel2.onBasicTutorialTranscribeCompleted();
                            } else {
                                onboardingViewModel2.onPTTTranscribeCompleted();
                            }
                            return Unit.f27308a;
                        }
                    }
                    if (i2 != 0) {
                    }
                    q66Var3.m18145b(k46Var2);
                    q66Var3.m18148e(false);
                    OnboardingTryItYourselfComposable$lambda$4$02 = OnboardingTryItYourselfComposableKt.OnboardingTryItYourselfComposable$lambda$4$0(uy3Var2);
                    if (OnboardingTryItYourselfComposable$lambda$4$02) {
                    }
                    return Unit.f27308a;
                } catch (Throwable th4) {
                    q66Var3.m18148e(false);
                    throw th4;
                }
                c2127xa56faacb = new C2127xa56faacb(this, nv0Var);
                Object obj32 = c2127xa56faacb.f14514i;
                CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.f27361d;
                i2 = c2127xa56faacb.f14516w;
                break;
        }
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* bridge */ /* synthetic */ Object emit(Object obj, nv0 nv0Var) {
        switch (this.f14576d) {
        }
        return m8058a((FileTranscribeResult) obj, nv0Var);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$AccessibilityPermissionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.extension.ComposableExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2443hi;
import p000.C3601qo;
import p000.av3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ku0;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AccessibilityPermissionComposableKt {
    public static final ComposableSingletons$AccessibilityPermissionComposableKt INSTANCE = new ComposableSingletons$AccessibilityPermissionComposableKt();

    /* renamed from: lambda$-1049354122, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45022lambda$1049354122 = new C0303a(false, -1049354122, new C3601qo(6));
    private static Function2<yo0, Integer, Unit> lambda$1809861919 = new C0303a(false, 1809861919, new C3601qo(7));
    private static Function2<yo0, Integer, Unit> lambda$1570584594 = new C0303a(false, 1570584594, new C3601qo(8));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1570584594$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 54);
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
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            DpSize dpSize = DpSize.INSTANCE;
            float m22715getSmallD9Ej5fM = dpSize.m22715getSmallD9Ej5fM() + dpSize.m22706getExtraLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m17278w = nx3.m17278w(AbstractC0119b.m639r(qa7.m18211U(xu3Var, 0.0f, m22715getSmallD9Ej5fM, 0.0f, 0.0f, 13), 0.0f, 0.0f, ComposableExtensionKt.onboardingVideoSize(gp0Var, 0), 11), ThemeKt.getDefaultRoundedCornerShape());
            ku0.f29498a.getClass();
            o40.m17399e(nf4.m16963r(C1966R.drawable.bg_accessibility_shortcut_enabled, gp0Var, 0), "Image", m17278w, null, g26.f18701h0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
            h76.m12056e(new C2443hi("Make sure this shortcut is turned off"), qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, OnboardingStepComposableKt.getDescriptionStyle(), gp0Var, 6, 0, 262140);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1809861919$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AccessibilityPermissionComposableKt.ShortcutWarningMockCard(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1049354122$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AccessibilityPermissionComposableKt.WisprFlowToggleMockCard(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1049354122$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22850getLambda$1049354122$ui() {
        return f45022lambda$1049354122;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1570584594$ui() {
        return lambda$1570584594;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1809861919$ui() {
        return lambda$1809861919;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$BatteryConsequenceComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.design.components.WarningCalloutKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C3601qo;
import p000.av3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ol0;
import p000.ql0;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$BatteryConsequenceComposableKt {
    public static final ComposableSingletons$BatteryConsequenceComposableKt INSTANCE = new ComposableSingletons$BatteryConsequenceComposableKt();

    /* renamed from: lambda$-514440567, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45023lambda$514440567 = new C0303a(false, -514440567, new C3601qo(21));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__514440567$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22710getLargeD9Ej5fM()), g26.f18687U, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            BatteryConsequenceComposableKt.BubbleIllustration(gp0Var, 0);
            WarningCalloutKt.m22757WarningCallouteaDK9VM("Battery saving mode disables the Flow Bubble, preventing it from appearing when you need it.", null, 0L, 0L, gp0Var, 0, 14);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-514440567$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22851getLambda$514440567$ui() {
        return f45023lambda$514440567;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$BatteryGuidanceComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.design.components.BenefitRowKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C3601qo;
import p000.av3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ol0;
import p000.ql0;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$BatteryGuidanceComposableKt {
    public static final ComposableSingletons$BatteryGuidanceComposableKt INSTANCE = new ComposableSingletons$BatteryGuidanceComposableKt();
    private static Function2<yo0, Integer, Unit> lambda$432435523 = new C0303a(false, 432435523, new C3601qo(22));

    /* renamed from: lambda$-966228564, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45025lambda$966228564 = new C0303a(false, -966228564, new C3601qo(23));

    /* renamed from: lambda$-1042067125, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45024lambda$1042067125 = new C0303a(false, -1042067125, new C3601qo(24));
    private static Function2<yo0, Integer, Unit> lambda$504946123 = new C0303a(false, 504946123, new C3601qo(25));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_432435523$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            BatteryGuidanceComposableKt.AppRowCard(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_504946123$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM()), g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            BatteryGuidanceComposableKt.GuidanceStep("1. Locate the Wispr Flow app", lambda$432435523, gp0Var, 54);
            BatteryGuidanceComposableKt.GuidanceStep("2. Set battery to \"No Restrictions\"", f45025lambda$966228564, gp0Var, 54);
            BatteryGuidanceComposableKt.GuidanceStep("3. This allows Flow to remain available", f45024lambda$1042067125, gp0Var, 54);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1042067125$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22715getSmallD9Ej5fM()), g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            BenefitRowKt.m22731BenefitRowFNF3uiM("Limited battery usage", null, 0L, gp0Var, 6, 6);
            BenefitRowKt.m22731BenefitRowFNF3uiM("Never lose Flow permissions or access", null, 0L, gp0Var, 6, 6);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__966228564$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            BatteryGuidanceComposableKt.NoRestrictionsCard(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1042067125$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22852getLambda$1042067125$ui() {
        return f45024lambda$1042067125;
    }

    /* renamed from: getLambda$-966228564$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22853getLambda$966228564$ui() {
        return f45025lambda$966228564;
    }

    public final Function2<yo0, Integer, Unit> getLambda$432435523$ui() {
        return lambda$432435523;
    }

    public final Function2<yo0, Integer, Unit> getLambda$504946123$ui() {
        return lambda$504946123;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$EducateAboutPermissionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C2443hi;
import p000.C3582q5;
import p000.av3;
import p000.c50;
import p000.c86;
import p000.d50;
import p000.g26;
import p000.gp0;
import p000.h76;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.qa7;
import p000.u26;
import p000.u52;
import p000.xn0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$EducateAboutPermissionComposableKt {
    public static final ComposableSingletons$EducateAboutPermissionComposableKt INSTANCE = new ComposableSingletons$EducateAboutPermissionComposableKt();
    private static Function2<yo0, Integer, Unit> lambda$339040141 = new C0303a(false, 339040141, new xn0(11));

    /* renamed from: lambda$-715251586, reason: not valid java name */
    private static u52 f45026lambda$715251586 = new C0303a(false, -715251586, new C3582q5(16));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_339040141$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            EducateAboutPermissionComposableKt.ShowreelVideoFallbackImage(null, gp0Var, 0, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__715251586$lambda$0(c50 c50Var, yo0 yo0Var, int i) {
        int i2;
        C2443hi buildShowreelFallbackHeadline;
        c86 c86Var;
        c50Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(c50Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            d50 d50Var = (d50) c50Var;
            float m9076d = d50Var.m9076d() * 1.2792684f;
            float m9075c = d50Var.m9075c() * 0.5739458f;
            xu3 xu3Var = xu3.f42743d;
            av3 m19688N = u26.m19688N(AbstractC0119b.m637p(xu3Var, m9076d, m9075c), d50Var.m9076d() * (-0.13981536f), d50Var.m9075c() * 0.433333f);
            mf4 m16963r = nf4.m16963r(C1966R.drawable.bg_showreel_fallback_swash, gp0Var, 0);
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, null, m19688N, null, g26.f18705k0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
            av3 m640s = AbstractC0119b.m640s(qa7.m18211U(xu3Var, d50Var.m9076d() * 0.068517976f, d50Var.m9075c() * 0.1f, 0.0f, 0.0f, 12), d50Var.m9076d() * 0.8629629f);
            buildShowreelFallbackHeadline = EducateAboutPermissionComposableKt.buildShowreelFallbackHeadline();
            c86Var = EducateAboutPermissionComposableKt.showreelFallbackHeadlineStyle;
            h76.m12056e(buildShowreelFallbackHeadline, m640s, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, c86Var, gp0Var, 0, 100663296, 262140);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-715251586$ui, reason: not valid java name */
    public final u52 m22854getLambda$715251586$ui() {
        return f45026lambda$715251586;
    }

    public final Function2<yo0, Integer, Unit> getLambda$339040141$ui() {
        return lambda$339040141;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnScreenPermissionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ThemeKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.extension.ComposableExtensionKt;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.av3;
import p000.g26;
import p000.gp0;
import p000.ku0;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.xn0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnScreenPermissionComposableKt {
    public static final ComposableSingletons$OnScreenPermissionComposableKt INSTANCE = new ComposableSingletons$OnScreenPermissionComposableKt();

    /* renamed from: lambda$-1352959196, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45027lambda$1352959196 = new C0303a(false, -1352959196, new xn0(23));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1352959196$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m17278w = nx3.m17278w(AbstractC0119b.m639r(xu3.f42743d, 0.0f, 0.0f, ComposableExtensionKt.onboardingVideoSize(gp0Var, 0), 11), ThemeKt.getDefaultRoundedCornerShape());
            ku0.f29498a.getClass();
            o40.m17399e(nf4.m16963r(C1966R.drawable.bg_display_over_other_apps, gp0Var, 0), "Image", m17278w, null, g26.f18701h0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1352959196$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22855getLambda$1352959196$ui() {
        return f45027lambda$1352959196;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnboardingCompletedComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.av3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ku0;
import p000.mf4;
import p000.nf4;
import p000.o40;
import p000.qa7;
import p000.qn3;
import p000.vo0;
import p000.x40;
import p000.xn0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingCompletedComposableKt {
    public static final ComposableSingletons$OnboardingCompletedComposableKt INSTANCE = new ComposableSingletons$OnboardingCompletedComposableKt();
    private static Function2<yo0, Integer, Unit> lambda$1920238641 = new C0303a(false, 1920238641, new xn0(24));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1920238641$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m18211U = qa7.m18211U(AbstractC0119b.m626e(xu3Var, 1.0f), 0.0f, DpSize.INSTANCE.m22710getLargeD9Ej5fM(), 0.0f, 0.0f, 13);
            qn3 m20769d = x40.m20769d(g26.f18718w, false);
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
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            av3 m626e = AbstractC0119b.m626e(AbstractC0119b.m641t(xu3Var, 0.0f, 350.0f, 1), 1.0f);
            mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_onboarding_notifications, gp0Var, 0);
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, "Notifications", m626e, null, g26.f18701h0, 0.0f, null, gp0Var, 25016, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1920238641$ui() {
        return lambda$1920238641;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnboardingLanguageSetupComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingLanguageSetupComposableKt {
    public static final ComposableSingletons$OnboardingLanguageSetupComposableKt INSTANCE = new ComposableSingletons$OnboardingLanguageSetupComposableKt();

    /* renamed from: lambda$-1300925020, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45028lambda$1300925020 = new C0303a(false, -1300925020, new xn0(25));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1300925020$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1300925020$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22856getLambda$1300925020$ui() {
        return f45028lambda$1300925020;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnboardingStartedComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingStartedComposableKt {
    public static final ComposableSingletons$OnboardingStartedComposableKt INSTANCE = new ComposableSingletons$OnboardingStartedComposableKt();
    private static Function2<yo0, Integer, Unit> lambda$629186006 = new C0303a(false, 629186006, new xn0(27));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_629186006$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            OnboardingStartedFallbackComposableKt.OnboardingStartedFallbackComposable(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$629186006$ui() {
        return lambda$629186006;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnboardingStepComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.components.ButtonComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.do0;
import p000.gp0;
import p000.t70;
import p000.xn0;
import p000.xo0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingStepComposableKt {
    public static final ComposableSingletons$OnboardingStepComposableKt INSTANCE = new ComposableSingletons$OnboardingStepComposableKt();

    /* renamed from: lambda$-181411323, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45030lambda$181411323 = new C0303a(false, -181411323, new xn0(28));

    /* renamed from: lambda$-2123589788, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45031lambda$2123589788 = new C0303a(false, -2123589788, new xn0(29));
    private static Function2<yo0, Integer, Unit> lambda$1910914036 = new C0303a(false, 1910914036, new do0(0));
    private static Function2<yo0, Integer, Unit> lambda$462907189 = new C0303a(false, 462907189, new do0(1));

    /* renamed from: lambda$-785762189, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45032lambda$785762189 = new C0303a(false, -785762189, new do0(2));

    /* renamed from: lambda$-1679697100, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45029lambda$1679697100 = new C0303a(false, -1679697100, new do0(3));
    private static Function2<yo0, Integer, Unit> lambda$1235610158 = new C0303a(false, 1235610158, new do0(4));
    private static Function2<yo0, Integer, Unit> lambda$1157619887 = new C0303a(false, 1157619887, new do0(5));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1157619887$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new t70(25);
                gp0Var.m11851o0(m11815Q);
            }
            ButtonComponentsKt.OnboardingButton(null, false, "Give it a try!", (Function0) m11815Q, gp0Var, 3456, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1235610158$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1910914036$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_462907189$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new t70(24);
                gp0Var.m11851o0(m11815Q);
            }
            ButtonComponentsKt.OnboardingButton(null, false, "Give it a try!", (Function0) m11815Q, gp0Var, 3456, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1679697100$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new t70(26);
                gp0Var.m11851o0(m11815Q);
            }
            ButtonComponentsKt.OnboardingButton(null, false, "Give it a try!", (Function0) m11815Q, gp0Var, 3456, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__181411323$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2123589788$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new t70(27);
                gp0Var.m11851o0(m11815Q);
            }
            ButtonComponentsKt.OnboardingButton(null, false, "Give it a try!", (Function0) m11815Q, gp0Var, 3456, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__785762189$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1679697100$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22857getLambda$1679697100$ui() {
        return f45029lambda$1679697100;
    }

    /* renamed from: getLambda$-181411323$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22858getLambda$181411323$ui() {
        return f45030lambda$181411323;
    }

    /* renamed from: getLambda$-2123589788$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22859getLambda$2123589788$ui() {
        return f45031lambda$2123589788;
    }

    /* renamed from: getLambda$-785762189$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22860getLambda$785762189$ui() {
        return f45032lambda$785762189;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1157619887$ui() {
        return lambda$1157619887;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1235610158$ui() {
        return lambda$1235610158;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1910914036$ui() {
        return lambda$1910914036;
    }

    public final Function2<yo0, Integer, Unit> getLambda$462907189$ui() {
        return lambda$462907189;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnboardingTiyValueRepComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.TypeKt;
import com.wispr.design.components.TextFieldComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.a36;
import p000.av3;
import p000.do0;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.qn3;
import p000.vb4;
import p000.vo0;
import p000.x40;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingTiyValueRepComposableKt {
    public static final ComposableSingletons$OnboardingTiyValueRepComposableKt INSTANCE = new ComposableSingletons$OnboardingTiyValueRepComposableKt();

    /* renamed from: lambda$-367411581, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45034lambda$367411581 = new C0303a(false, -367411581, new do0(6));
    private static Function2<yo0, Integer, Unit> lambda$495143004 = new C0303a(false, 495143004, new do0(7));

    /* renamed from: lambda$-1810627921, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45033lambda$1810627921 = new C0303a(false, -1810627921, new do0(8));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_495143004$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            TextFieldComponentsKt.DocumentStyleTextField(vb4.m20011E("Hey, I am using Wispr Flow on WhatsApp.", gp0Var, 6, 2), null, 0, 0, null, false, null, gp0Var, 196608, 94);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1810627921$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            TextFieldComponentsKt.DocumentStyleTextField(vb4.m20011E("Hi Tim,\n\nAre you free Friday at 4pm?\n\nThanks,\nBen", gp0Var, 6, 2), null, 0, 0, null, false, null, gp0Var, 0, 126);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__367411581$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            TextFieldComponentsKt.DocumentStyleTextField(vb4.m20011E(null, gp0Var, 0, 3), null, 0, 0, null, false, null, gp0Var, 0, 126);
            h76.m12055d("Tap here", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH1MobileStyle(), gp0Var, 6, 0, 130046);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1810627921$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22861getLambda$1810627921$ui() {
        return f45033lambda$1810627921;
    }

    /* renamed from: getLambda$-367411581$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22862getLambda$367411581$ui() {
        return f45034lambda$367411581;
    }

    public final Function2<yo0, Integer, Unit> getLambda$495143004$ui() {
        return lambda$495143004;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/ComposableSingletons$OnboardingTryItYourselfComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.C1803R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.do0;
import p000.gp0;
import p000.h76;
import p000.nf4;
import p000.o40;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$OnboardingTryItYourselfComposableKt {
    public static final ComposableSingletons$OnboardingTryItYourselfComposableKt INSTANCE = new ComposableSingletons$OnboardingTryItYourselfComposableKt();

    /* renamed from: lambda$-2077029141, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45035lambda$2077029141 = new C0303a(false, -2077029141, new do0(9));
    private static Function2<yo0, Integer, Unit> lambda$1802890570 = new C0303a(false, 1802890570, new do0(10));
    private static Function2<yo0, Integer, Unit> lambda$1387842985 = new C0303a(false, 1387842985, new do0(11));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1387842985$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            o40.m17399e(nf4.m16963r(C1803R.drawable.ic_send, gp0Var, 0), "Dummy emoji icon", null, null, null, 0.0f, null, gp0Var, 56, 124);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1802890570$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            o40.m17399e(nf4.m16963r(C1803R.drawable.ic_mood, gp0Var, 0), "Dummy emoji icon", null, null, null, 0.0f, null, gp0Var, 56, 124);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2077029141$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-2077029141$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22863getLambda$2077029141$ui() {
        return f45035lambda$2077029141;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1387842985$ui() {
        return lambda$1387842985;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1802890570$ui() {
        return lambda$1802890570;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/EducateAboutPermissionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.extension.ComposableExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3223k5;
import p000.C3498o4;
import p000.C3775uz;
import p000.C3856x4;
import p000.C3895y4;
import p000.av3;
import p000.b22;
import p000.ba4;
import p000.c86;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gp0;
import p000.i13;
import p000.ir5;
import p000.np3;
import p000.nx3;
import p000.qa7;
import p000.re0;
import p000.t05;
import p000.t10;
import p000.v12;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e\"\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e\"\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e\"\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e\"\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "EducateAboutPermissionComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "Lhi;", "buildShowreelFallbackHeadline", "()Lhi;", "ShowreelVideoFallbackImage", "(Lav3;Lyo0;II)V", "", "showreelFallbackDesignWidth", "F", "showreelFallbackDesignHeight", "showreelFallbackSwashWidth", "showreelFallbackSwashHeight", "showreelFallbackSwashX", "showreelFallbackSwashY", "showreelFallbackTextX", "showreelFallbackTextY", "showreelFallbackTextWidth", "Lc86;", "showreelFallbackHeadlineStyle", "Lc86;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EducateAboutPermissionComposableKt {
    private static final float showreelFallbackDesignHeight = 500.0f;
    private static final float showreelFallbackDesignWidth = 345.0f;
    private static final c86 showreelFallbackHeadlineStyle = c86.m2902a(TypeKt.getWordCountNumberStyle(), ColorKt.getVast(), ba4.m2351j(62), null, null, ba4.m2356o(-1.85f, 4294967296L), ba4.m2351j(56), null, 16646012);
    private static final float showreelFallbackSwashHeight = 286.9729f;
    private static final float showreelFallbackSwashWidth = 441.3476f;
    private static final float showreelFallbackSwashX = -48.2363f;
    private static final float showreelFallbackSwashY = 216.6665f;
    private static final float showreelFallbackTextWidth = 297.7222f;
    private static final float showreelFallbackTextX = 23.6387f;
    private static final float showreelFallbackTextY = 50.0f;

    public static final void EducateAboutPermissionComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1678323433);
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
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            av3 av3Var3 = i4 != 0 ? xu3.f42743d : av3Var2;
            av3 m18211U = qa7.m18211U(av3Var3, 0.0f, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 0.0f, 13);
            av3 av3Var4 = av3Var3;
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "The Flow Bubble works in over 100,000 apps!");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i6 = 0; i6 < size; i6 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i6), arrayList, i6, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            new ArrayList();
            String sb3 = sb2.toString();
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i7 = 0; i7 < size2; i7 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i7), arrayList2, i7, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(sb3, arrayList2);
            int i8 = C1966R.raw.vid_showreel;
            t10 t10Var = g26.f18687U;
            Integer valueOf = Integer.valueOf(i8);
            Function2<yo0, Integer, Unit> lambda$339040141$ui = ComposableSingletons$EducateAboutPermissionComposableKt.INSTANCE.getLambda$339040141$ui();
            C3856x4 c3856x4 = new C3856x4(i5);
            c3856x4.f42049e = function0;
            VarHandle.storeStoreFence();
            OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(m18211U, c2443hi, c2443hi2, valueOf, false, t10Var, null, false, null, lambda$339040141$ui, i13.m12497E(1565741695, c3856x4, gp0Var), gp0Var, 805527552, 6, 448);
            av3Var2 = av3Var4;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(6);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r14 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit EducateAboutPermissionComposable$lambda$2(Function0 function0, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(qa7.m18211U(xu3.f42743d, 0.0f, 0.0f, 0.0f, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 7));
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3498o4 c3498o4 = new C3498o4(7);
            c3498o4.f32947e = function0;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3498o4);
            obj = c3498o4;
            ButtonComponentsKt.OnboardingButton(maxWidth360dp, false, "Next", (Function0) obj, gp0Var, 384, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducateAboutPermissionComposable$lambda$2$0$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducateAboutPermissionComposable$lambda$3(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        EducateAboutPermissionComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShowreelVideoFallbackImage(av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(22405012);
        int i4 = i2 & 1;
        int i5 = 2;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            re0.m18655b(nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(av3Var, ComposableExtensionKt.onboardingVideoSize(gp0Var, 0)), ThemeKt.getDefaultLargeRoundedCornerShape()), ColorKt.getDawn(), np3.f32564O), null, false, ComposableSingletons$EducateAboutPermissionComposableKt.INSTANCE.m22854getLambda$715251586$ui(), gp0Var, 3072, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(i5);
            c3223k5.f26662e = av3Var;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowreelVideoFallbackImage$lambda$0(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        ShowreelVideoFallbackImage(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2443hi buildShowreelFallbackHeadline() {
        C2317fi c2317fi = new C2317fi();
        c2317fi.m10549c("The\nvoice-to-text\nthat works ");
        int m10554h = c2317fi.m10554h(new ir5(0L, 0L, (b22) null, v12.m19911a(1), (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65527));
        try {
            c2317fi.m10549c("everywhere");
            c2317fi.m10551e(m10554h);
            return c2317fi.m10555i();
        } catch (Throwable th) {
            c2317fi.m10551e(m10554h);
            throw th;
        }
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/LanguageSuggestionsSectionKt.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.shared.language.Language;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function1;
import p000.av3;
import p000.ch2;
import p000.ec4;
import p000.gp0;
import p000.sj2;
import p000.t05;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a;\u0010\b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"", "Lcom/wispr/shared/language/Language;", "suggestedLanguages", "Lkotlin/Function1;", "", "onAdd", "Lav3;", "modifier", "LanguageSuggestionsSection", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lav3;Lyo0;II)V", "LanguageSuggestionsSectionPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LanguageSuggestionsSectionKt {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void LanguageSuggestionsSection(java.util.List<com.wispr.shared.language.Language> r32, kotlin.jvm.functions.Function1<? super com.wispr.shared.language.Language, kotlin.Unit> r33, p000.av3 r34, p000.yo0 r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.p010ui.onboarding.composable.LanguageSuggestionsSectionKt.LanguageSuggestionsSection(java.util.List, kotlin.jvm.functions.Function1, av3, yo0, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSuggestionsSection$lambda$0(List list, Function1 function1, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        LanguageSuggestionsSection(list, function1, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSuggestionsSection$lambda$1$0$0$0(Function1 function1, Language language) {
        function1.invoke(language);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSuggestionsSection$lambda$2(List list, Function1 function1, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        LanguageSuggestionsSection(list, function1, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void LanguageSuggestionsSectionPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-833059094);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List m14801j = C3246b.m14801j(new Language("hien", "Hinglish"), new Language("hi", "Hindi (हिन्दी)"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new ch2(24);
                gp0Var.m11851o0(m11815Q);
            }
            LanguageSuggestionsSection(m14801j, (Function1) m11815Q, null, gp0Var, 48, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(13);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSuggestionsSectionPreview$lambda$0$0(Language language) {
        language.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSuggestionsSectionPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        LanguageSuggestionsSectionPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnScreenPermissionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.components.ButtonComponentsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2441hg;
import p000.C2443hi;
import p000.C3793vf;
import p000.db0;
import p000.e34;
import p000.ec4;
import p000.g26;
import p000.gp0;
import p000.i13;
import p000.je2;
import p000.o44;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.tj1;
import p000.uy3;
import p000.wg4;
import p000.xo0;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a3\u0010\b\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lzt5;", "", "hasOverlayPermission", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "permissionGranted", "RequestOnScreenPermissionComposable", "(Lzt5;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "RequestOnScreenPermissionPreview", "(Lyo0;I)V", "hasAdvancedOnGrant", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnScreenPermissionComposableKt {
    public static final void RequestOnScreenPermissionComposable(zt5 zt5Var, Context context, Function0<Unit> function0, yo0 yo0Var, int i) {
        zt5Var.getClass();
        context.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(828297613);
        int i2 = (i & 6) == 0 ? (gp0Var.m11832f(zt5Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(context) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Allow Wispr Flow to\nappear over other apps");
            ArrayList arrayList = new ArrayList(m11493o.size());
            for (int i3 = 0; i3 < m11493o.size(); i3 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i3), arrayList, i3, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "It can't work without this");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            for (int i4 = 0; i4 < m11493o2.size(); i4 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i4), arrayList2, i4, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            t10 t10Var = g26.f18687U;
            Function2<yo0, Integer, Unit> m22855getLambda$1352959196$ui = ComposableSingletons$OnScreenPermissionComposableKt.INSTANCE.m22855getLambda$1352959196$ui();
            C2441hg c2441hg = new C2441hg(6);
            c2441hg.f20535e = zt5Var;
            c2441hg.f20537v = context;
            c2441hg.f20536i = function0;
            VarHandle.storeStoreFence();
            OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(null, c2443hi, c2443hi2, null, false, t10Var, null, false, m22855getLambda$1352959196$ui, null, i13.m12497E(72113909, c2441hg, gp0Var), gp0Var, 100859904, 6, 729);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(14);
            c3793vf.f40340v = zt5Var;
            c3793vf.f40341w = context;
            c3793vf.f40338e = function0;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestOnScreenPermissionComposable$lambda$2(zt5 zt5Var, Context context, Function0 function0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11832f = gp0Var.m11832f(zt5Var) | gp0Var.m11836h(context);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                je2 je2Var = new je2();
                je2Var.f25708e = zt5Var;
                je2Var.f25709i = context;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(je2Var);
                obj = je2Var;
            }
            ButtonComponentsKt.OnboardingButton(null, false, "Open Settings", (Function0) obj, gp0Var, 384, 3);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var.m11851o0(m11815Q2);
            }
            uy3 uy3Var = (uy3) m11815Q2;
            if (!((Boolean) zt5Var.getValue()).booleanValue() || RequestOnScreenPermissionComposable$lambda$2$2(uy3Var)) {
                gp0Var.m11831e0(862670125);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(862530780);
                Unit unit = Unit.f27308a;
                boolean m11832f2 = gp0Var.m11832f(function0);
                Object m11815Q3 = gp0Var.m11815Q();
                if (m11832f2 || m11815Q3 == tf6Var) {
                    m11815Q3 = new C2090x5d56a08c(function0, uy3Var, null);
                    gp0Var.m11851o0(m11815Q3);
                }
                tj1.m19490d(gp0Var, unit, (Function2) m11815Q3);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestOnScreenPermissionComposable$lambda$2$0$0(zt5 zt5Var, Context context) {
        if (!((Boolean) zt5Var.getValue()).booleanValue()) {
            context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())));
        }
        return Unit.f27308a;
    }

    private static final boolean RequestOnScreenPermissionComposable$lambda$2$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RequestOnScreenPermissionComposable$lambda$2$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestOnScreenPermissionComposable$lambda$3(zt5 zt5Var, Context context, Function0 function0, int i, yo0 yo0Var, int i2) {
        RequestOnScreenPermissionComposable(zt5Var, context, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void RequestOnScreenPermissionPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1618161042);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            wg4 m985g = AbstractC0302h.m985g(Boolean.FALSE);
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(4);
                gp0Var.m11851o0(m11815Q);
            }
            RequestOnScreenPermissionComposable(m985g, context, (Function0) m11815Q, gp0Var, 384);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(8);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestOnScreenPermissionPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        RequestOnScreenPermissionPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingAttributionInlineSecondaryComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.foundation.relocation.C0146a;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.focus.FocusStateImpl;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.attribution.AttributionSecondaryAttribute;
import com.wispr.data.attribution.SecondaryType;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.SelectableComponentsKt;
import com.wispr.design.extension.BrushExtensionKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.flowapp.navigation.MarketingDeepLinkRoutingKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.extension.UniqueKeyed;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.AbstractC3839wo;
import p000.C0682ch;
import p000.C2303f4;
import p000.C2416gs;
import p000.C2429h4;
import p000.C2477ig;
import p000.C3504oa;
import p000.C3583q6;
import p000.C3685so;
import p000.C3724tn;
import p000.C3763uo;
import p000.C3780v3;
import p000.C3875xn;
import p000.ao5;
import p000.av3;
import p000.c81;
import p000.c86;
import p000.d04;
import p000.db0;
import p000.db7;
import p000.e34;
import p000.ec4;
import p000.em6;
import p000.eq2;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.g74;
import p000.gd4;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h74;
import p000.h76;
import p000.ha4;
import p000.hu6;
import p000.i74;
import p000.ja3;
import p000.k02;
import p000.l81;
import p000.ls2;
import p000.nx3;
import p000.o44;
import p000.ok0;
import p000.ol0;
import p000.q00;
import p000.q66;
import p000.qa3;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.sa3;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.tg4;
import p000.tj1;
import p000.uc0;
import p000.ug4;
import p000.un0;
import p000.uu2;
import p000.uy3;
import p000.v52;
import p000.vb4;
import p000.vd3;
import p000.vg6;
import p000.vo0;
import p000.vr0;
import p000.vs1;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.zt5;
import p000.zx3;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0083\u0001\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u000f\u0010\u0015\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u000f\u0010\u0016\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0016\u0010\u0012\u001a\u000f\u0010\u0017\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0017\u0010\u0012\u001a/\u0010\u001c\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aM\u0010\"\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\"\u0010#\u001a7\u0010'\u001a\u00020\t2\u0006\u0010%\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0003¢\u0006\u0004\b'\u0010(\u001a)\u0010)\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b)\u0010*\u001a5\u0010,\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b,\u0010-\"\u0014\u0010/\u001a\u00020.8\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00101\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u00102\" \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020.038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u0006;²\u0006\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u0018\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b8\nX\u008a\u0084\u0002²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00109\u001a\u00020.8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/data/attribution/AttributionItem;", "item", "Lkotlinx/coroutines/flow/StateFlow;", "", "selectedSecondaryIdFlow", "freeTextFlow", "Lkotlin/Function1;", "", "onOptionSelected", "onFreeTextChanged", "Lkotlin/Function0;", "onNextClick", "onBackClick", "OnboardingAttributionInlineSecondaryComposable", "(Lav3;Lcom/wispr/data/attribution/AttributionItem;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "AttributionOptionsEmptyPreview", "(Lyo0;I)V", "AttributionOptionsSelectedPreview", "AttributionOtherEmptyPreview", "AttributionOtherTextPreview", "AttributionFreeTextEmptyPreview", "AttributionFreeTextMultilinePreview", "selectedId", AudioSharingTelemetry.Content.TEXT, "", "freeText", "AttributionSecondaryPreview", "(Ljava/lang/String;Ljava/lang/String;ZLyo0;II)V", "Lq66;", "textState", "Lgs;", "focusState", "AttributionSecondaryList", "(Lav3;Lcom/wispr/data/attribution/AttributionItem;Ljava/lang/String;Lq66;Lgs;Lkotlin/jvm/functions/Function1;Lyo0;I)V", "Lcom/wispr/data/attribution/SecondaryType;", "secondary", "onClick", "AttributionNextButton", "(Lcom/wispr/data/attribution/SecondaryType;Ljava/lang/String;Lq66;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "secondaryNextEnabled", "(Lcom/wispr/data/attribution/SecondaryType;Ljava/lang/String;Ljava/lang/String;)Z", "inlineLabel", "AttributionTextField", "(Lq66;Lgs;Lav3;Ljava/lang/String;Lyo0;II)V", "", "OTHER_INPUT_MAX_LENGTH", "I", "FREE_TEXT_PLACEHOLDER", "Ljava/lang/String;", "", "socialIconMap", "Ljava/util/Map;", "onTextChanged", "", "lastClickTime", "fieldHeight", "isFocused", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingAttributionInlineSecondaryComposableKt {
    private static final String FREE_TEXT_PLACEHOLDER = "Type your answer...";
    public static final int OTHER_INPUT_MAX_LENGTH = 100;
    private static final Map<String, Integer> socialIconMap = C3248c.m14838f(new Pair("tiktok", Integer.valueOf(C1803R.drawable.ic_social_tiktok)), new Pair("instagram", Integer.valueOf(C1803R.drawable.ic_social_instagram)), new Pair("twitter", Integer.valueOf(C1803R.drawable.ic_social_twitter)), new Pair("threads", Integer.valueOf(C1803R.drawable.ic_social_threads)), new Pair("reddit", Integer.valueOf(C1803R.drawable.ic_social_reddit)), new Pair("discord", Integer.valueOf(C1803R.drawable.ic_social_discord)), new Pair("facebook", Integer.valueOf(C1803R.drawable.ic_social_facebook)), new Pair(MarketingDeepLinkRoutingKt.DEEP_LINK_PAGE_LINKEDIN, Integer.valueOf(C1803R.drawable.ic_social_linkedin)));

    private static final void AttributionFreeTextEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(432807821);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AttributionSecondaryPreview(null, null, true, gp0Var, 384, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(22);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionFreeTextEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AttributionFreeTextEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionFreeTextMultilinePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1712976685);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AttributionSecondaryPreview(null, "A friend recommended it\nWe work together\nI wanted to try dictation", true, gp0Var, 432, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(23);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionFreeTextMultilinePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AttributionFreeTextMultilinePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionNextButton(SecondaryType secondaryType, String str, q66 q66Var, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-289551435);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(secondaryType) : gp0Var.m11836h(secondaryType) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11832f(q66Var) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            av3 m626e = AbstractC0119b.m626e(xu3.f42743d, 1.0f);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m626e);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            function02 = function0;
            ButtonComponentsKt.OnboardingButton(null, secondaryNextEnabled(secondaryType, str, q66Var.m18146c().f29821i.toString()), "Next", function02, gp0Var, (i2 & 7168) | 384, 1);
            gp0Var.m11854q(true);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(9);
            c3504oa.f33177w = secondaryType;
            c3504oa.f33172A = str;
            c3504oa.f33174e = q66Var;
            c3504oa.f33176v = function02;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionNextButton$lambda$1(SecondaryType secondaryType, String str, q66 q66Var, Function0 function0, int i, yo0 yo0Var, int i2) {
        AttributionNextButton(secondaryType, str, q66Var, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionOptionsEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1931907088);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AttributionSecondaryPreview(null, null, false, gp0Var, 0, 7);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(20);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionOptionsEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AttributionOptionsEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionOptionsSelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1550709272);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AttributionSecondaryPreview("creator", null, false, gp0Var, 6, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(21);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionOptionsSelectedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AttributionOptionsSelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionOtherEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1944744926);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AttributionSecondaryPreview("other", null, false, gp0Var, 6, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(19);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionOtherEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AttributionOtherEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionOtherTextPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-227546332);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AttributionSecondaryPreview("other", "A friend recommended it", false, gp0Var, 54, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(24);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionOtherTextPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AttributionOtherTextPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AttributionSecondaryList(av3 av3Var, AttributionItem attributionItem, String str, q66 q66Var, C2416gs c2416gs, Function1<? super String, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var;
        int i3;
        boolean z;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1790617376);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11836h(attributionItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11832f(str) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11832f(q66Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var2.m11836h(c2416gs) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gp0Var2.m11836h(function1) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if (gp0Var2.m11817V(i2 & 1, (74899 & i2) != 74898)) {
            WeakHashMap weakHashMap = hu6.f20914w;
            boolean booleanValue = ((Boolean) vg6.m20060f(gp0Var2).f20917c.f8728d.getValue()).booleanValue();
            C0125c m18994a = sa3.m18994a(gp0Var2);
            SecondaryType secondaryAttributes = attributionItem.getSecondaryAttributes();
            boolean m11832f = gp0Var2.m11832f(secondaryAttributes);
            Object m11815Q = gp0Var2.m11815Q();
            int i4 = 7;
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                if (secondaryAttributes instanceof SecondaryType.Options) {
                    List<AttributionSecondaryAttribute> items = ((SecondaryType.Options) secondaryAttributes).getItems();
                    List<Object> ensureUniqueKeys = KotlinExtensionKt.ensureUniqueKeys(items, new Function1<AttributionSecondaryAttribute, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionSecondaryList$lambda$0$$inlined$withUniqueKeys$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(AttributionSecondaryAttribute attributionSecondaryAttribute) {
                            return attributionSecondaryAttribute.getId();
                        }
                    }, new d04(i4));
                    z = booleanValue;
                    ArrayList arrayList = new ArrayList(ok0.m17613p(items, 10));
                    Iterator it = items.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        Object next = it2.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            C3246b.m14806o();
                            throw null;
                        }
                        arrayList.add(new UniqueKeyed(ensureUniqueKeys.get(i5).toString(), next));
                        it = it2;
                        i5 = i6;
                    }
                    m11815Q = arrayList;
                } else {
                    z = booleanValue;
                    m11815Q = EmptyList.f27311d;
                }
                gp0Var2.m11851o0(m11815Q);
            } else {
                z = booleanValue;
            }
            List list = (List) m11815Q;
            av3 fadingEdge = ModifierExtensionKt.fadingEdge(AbstractC0119b.m626e(av3Var, 1.0f), BrushExtensionKt.defaultFadingEdgeBrush(m18994a, gp0Var2, 0));
            gd4 m18219d = qa7.m18219d(z ? 0.0f : OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
            C3763uo m20583g = AbstractC3839wo.m20583g(11.0f);
            boolean m11836h = gp0Var2.m11836h(attributionItem) | gp0Var2.m11836h(secondaryAttributes) | gp0Var2.m11836h(list) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | gp0Var2.m11836h(c2416gs) | ((i2 & 458752) == 131072);
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj = m11815Q2;
            if (m11836h || m11815Q2 == tf6Var) {
                C3875xn c3875xn = new C3875xn(3);
                c3875xn.f42568w = secondaryAttributes;
                c3875xn.f42561A = list;
                c3875xn.f42562B = attributionItem;
                c3875xn.f42563L = str;
                c3875xn.f42565e = q66Var;
                c3875xn.f42566i = c2416gs;
                c3875xn.f42567v = function1;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3875xn);
                obj = c3875xn;
            }
            gp0Var = gp0Var2;
            i3 = 2;
            zx6.m21722b(fadingEdge, m18994a, m18219d, m20583g, null, null, false, null, (Function1) obj, gp0Var, 24576, 488);
        } else {
            gp0Var = gp0Var2;
            i3 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            un0 un0Var = new un0(i3);
            un0Var.f39709e = av3Var;
            un0Var.f39710i = attributionItem;
            un0Var.f39711v = str;
            un0Var.f39712w = q66Var;
            un0Var.f39705A = c2416gs;
            un0Var.f39707L = function1;
            un0Var.f39706B = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = un0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryList$lambda$0$0(Object obj) {
        obj.getClass();
        FlowLoggerKt.logw$default("AttributionSecondary", "Duplicate attribution id in payload: " + obj, (Throwable) null, 4, (Object) null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryList$lambda$1$0(SecondaryType secondaryType, final List list, AttributionItem attributionItem, final String str, final q66 q66Var, final C2416gs c2416gs, final Function1 function1, qa3 qa3Var) {
        qa3Var.getClass();
        uc0 uc0Var = new uc0(12);
        uc0Var.f39393e = attributionItem;
        VarHandle.storeStoreFence();
        ((ja3) qa3Var).m14136Z(null, null, new C0303a(true, 1689438955, uc0Var));
        if (secondaryType instanceof SecondaryType.Options) {
            final d04 d04Var = new d04(8);
            final C2092x94fcd97 c2092x94fcd97 = new Function1() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionSecondaryList$lambda$1$0$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((UniqueKeyed<AttributionSecondaryAttribute>) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(UniqueKeyed<AttributionSecondaryAttribute> uniqueKeyed) {
                    return null;
                }
            };
            ((ja3) qa3Var).m14137a0(list.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionSecondaryList$lambda$1$0$$inlined$items$default$2
                public final Object invoke(int i) {
                    return Function1.this.invoke(list.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }
            }, new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionSecondaryList$lambda$1$0$$inlined$items$default$3
                public final Object invoke(int i) {
                    return Function1.this.invoke(list.get(i));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }
            }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionInlineSecondaryComposableKt$AttributionSecondaryList$lambda$1$0$$inlined$items$default$4
                /* JADX WARN: Code restructure failed: missing block: B:34:0x00d1, code lost:
                
                    if (r3 == p000.xo0.f42596a) goto L37;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                    int i3;
                    Integer num;
                    Object obj;
                    Map map;
                    gp0 gp0Var;
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2);
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
                    }
                    gp0 gp0Var2 = (gp0) yo0Var;
                    if (!gp0Var2.m11817V(i3 & 1, (i3 & 147) != 146)) {
                        gp0Var2.m11820Y();
                        return;
                    }
                    UniqueKeyed uniqueKeyed = (UniqueKeyed) list.get(i);
                    gp0Var2.m11831e0(655592137);
                    AttributionSecondaryAttribute attributionSecondaryAttribute = (AttributionSecondaryAttribute) uniqueKeyed.getValue();
                    av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2));
                    boolean m14858c = Intrinsics.m14858c(str, attributionSecondaryAttribute.getId());
                    if (m14858c && Intrinsics.m14858c(attributionSecondaryAttribute.getId(), "other")) {
                        gp0Var2.m11831e0(655839113);
                        OnboardingAttributionInlineSecondaryComposableKt.AttributionTextField(q66Var, c2416gs, maxWidth360dp, attributionSecondaryAttribute.getTitle(), gp0Var2, 0, 0);
                        gp0Var2.m11854q(false);
                        gp0Var = gp0Var2;
                    } else {
                        gp0Var2.m11831e0(656102427);
                        String title = attributionSecondaryAttribute.getTitle();
                        if (attributionSecondaryAttribute.getIcon()) {
                            map = OnboardingAttributionInlineSecondaryComposableKt.socialIconMap;
                            num = (Integer) map.get(attributionSecondaryAttribute.getId());
                        } else {
                            num = null;
                        }
                        Integer num2 = num;
                        boolean m11832f = gp0Var2.m11832f(function1) | gp0Var2.m11836h(attributionSecondaryAttribute);
                        Object m11815Q = gp0Var2.m11815Q();
                        if (!m11832f) {
                            obj = m11815Q;
                        }
                        Function1 function12 = function1;
                        i74 i74Var = new i74(0);
                        i74Var.f21291e = function12;
                        i74Var.f21292i = attributionSecondaryAttribute;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(i74Var);
                        obj = i74Var;
                        SelectableComponentsKt.AttributionSelector(maxWidth360dp, title, m14858c, num2, (Function0) obj, gp0Var2, 0, 0);
                        gp0 gp0Var3 = gp0Var2;
                        gp0Var3.m11854q(false);
                        gp0Var = gp0Var3;
                    }
                    gp0Var.m11854q(false);
                }

                @Override // p000.v52
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((y73) obj, ((Number) obj2).intValue(), (yo0) obj3, ((Number) obj4).intValue());
                    return Unit.f27308a;
                }
            }));
        } else if (Intrinsics.m14858c(secondaryType, SecondaryType.FreeText.INSTANCE)) {
            C3724tn c3724tn = new C3724tn(7);
            c3724tn.f38727e = q66Var;
            c3724tn.f38728i = c2416gs;
            VarHandle.storeStoreFence();
            ((ja3) qa3Var).m14136Z(null, null, new C0303a(true, 1962809514, c3724tn));
        } else if (!Intrinsics.m14858c(secondaryType, SecondaryType.None.INSTANCE)) {
            ra0.m18540d();
            return null;
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryList$lambda$1$0$0(AttributionItem attributionItem, y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d(attributionItem.getLabel(), qa7.m18211U(AbstractC0119b.m626e(xu3.f42743d, 1.0f), 0.0f, 0.0f, 0.0f, DpSize.INSTANCE.m22712getMediumD9Ej5fM() - 11.0f, 7), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var, 0, 0, 131064);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object AttributionSecondaryList$lambda$1$0$1(UniqueKeyed uniqueKeyed) {
        uniqueKeyed.getClass();
        return uniqueKeyed.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryList$lambda$1$0$3(q66 q66Var, C2416gs c2416gs, y73 y73Var, yo0 yo0Var, int i) {
        y73Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            AttributionTextField(q66Var, c2416gs, null, null, gp0Var, 0, 12);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryList$lambda$2(av3 av3Var, AttributionItem attributionItem, String str, q66 q66Var, C2416gs c2416gs, Function1 function1, int i, yo0 yo0Var, int i2) {
        AttributionSecondaryList(av3Var, attributionItem, str, q66Var, c2416gs, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void AttributionSecondaryPreview(String str, String str2, boolean z, yo0 yo0Var, int i, int i2) {
        Object obj;
        int i3;
        Object obj2;
        int i4;
        boolean z2;
        Object obj3;
        Object obj4;
        t05 m11860u;
        SecondaryType options;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1198632427);
        int i5 = i2 & 1;
        int i6 = 4;
        if (i5 != 0) {
            i3 = i | 6;
            obj = str;
        } else if ((i & 6) == 0) {
            obj = str;
            i3 = (gp0Var.m11832f(obj) ? 4 : 2) | i;
        } else {
            obj = str;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            obj2 = str2;
            i3 |= gp0Var.m11832f(obj2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z2 = z;
                i3 |= gp0Var.m11834g(z2) ? y13.f42929j : 128;
                if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
                    obj3 = i5 != 0 ? null : obj;
                    obj4 = i7 != 0 ? "" : obj2;
                    boolean z3 = i4 != 0 ? false : z2;
                    Object m11815Q = gp0Var.m11815Q();
                    Object obj5 = xo0.f42596a;
                    if (m11815Q == obj5) {
                        m11815Q = StateFlowKt.m15518a(obj3);
                        gp0Var.m11851o0(m11815Q);
                    }
                    MutableStateFlow mutableStateFlow = (MutableStateFlow) m11815Q;
                    Object m11815Q2 = gp0Var.m11815Q();
                    if (m11815Q2 == obj5) {
                        m11815Q2 = StateFlowKt.m15518a(obj4);
                        gp0Var.m11851o0(m11815Q2);
                    }
                    MutableStateFlow mutableStateFlow2 = (MutableStateFlow) m11815Q2;
                    Object m11815Q3 = gp0Var.m11815Q();
                    if (m11815Q3 == obj5) {
                        if (z3) {
                            options = SecondaryType.FreeText.INSTANCE;
                        } else {
                            int i8 = 4;
                            DefaultConstructorMarker defaultConstructorMarker = null;
                            boolean z4 = false;
                            options = new SecondaryType.Options(C3246b.m14801j(new AttributionSecondaryAttribute("creator", "A creator I follow", z4, i8, defaultConstructorMarker), new AttributionSecondaryAttribute("other", "Other", z4, i8, defaultConstructorMarker)));
                        }
                        Object attributionItem = new AttributionItem("instagram", "Which creator introduced you to Wispr Flow?", "Instagram", options);
                        gp0Var.m11851o0(attributionItem);
                        m11815Q3 = attributionItem;
                    }
                    AttributionItem attributionItem2 = (AttributionItem) m11815Q3;
                    FillElement fillElement = AbstractC0119b.f2069c;
                    boolean m11836h = gp0Var.m11836h(mutableStateFlow2) | gp0Var.m11836h(mutableStateFlow);
                    Object m11815Q4 = gp0Var.m11815Q();
                    Object obj6 = m11815Q4;
                    if (m11836h || m11815Q4 == obj5) {
                        vd3 vd3Var = new vd3(5);
                        vd3Var.f40299e = mutableStateFlow2;
                        vd3Var.f40300i = mutableStateFlow;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(vd3Var);
                        obj6 = vd3Var;
                    }
                    Function1 function1 = (Function1) obj6;
                    boolean m11836h2 = gp0Var.m11836h(mutableStateFlow2);
                    Object m11815Q5 = gp0Var.m11815Q();
                    Object obj7 = m11815Q5;
                    if (m11836h2 || m11815Q5 == obj5) {
                        g74 g74Var = new g74(3);
                        g74Var.f18849e = mutableStateFlow2;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(g74Var);
                        obj7 = g74Var;
                    }
                    Function1 function12 = (Function1) obj7;
                    Object m11815Q6 = gp0Var.m11815Q();
                    if (m11815Q6 == obj5) {
                        m11815Q6 = new e34(8);
                        gp0Var.m11851o0(m11815Q6);
                    }
                    Function0 function0 = (Function0) m11815Q6;
                    Object m11815Q7 = gp0Var.m11815Q();
                    if (m11815Q7 == obj5) {
                        m11815Q7 = new e34(9);
                        gp0Var.m11851o0(m11815Q7);
                    }
                    OnboardingAttributionInlineSecondaryComposable(fillElement, attributionItem2, mutableStateFlow, mutableStateFlow2, function1, function12, function0, (Function0) m11815Q7, gp0Var, 14155782, 0);
                    z2 = z3;
                } else {
                    gp0Var.m11820Y();
                    obj3 = obj;
                    obj4 = obj2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C3780v3 c3780v3 = new C3780v3(i6);
                    c3780v3.f40072A = obj3;
                    c3780v3.f40074e = obj4;
                    c3780v3.f40075i = z2;
                    c3780v3.f40076v = i;
                    c3780v3.f40077w = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c3780v3;
                    return;
                }
                return;
            }
            z2 = z;
            if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        obj2 = str2;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryPreview$lambda$3$0(MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, String str) {
        str.getClass();
        if (!Intrinsics.m14858c(str, "other")) {
            mutableStateFlow.setValue("");
        }
        mutableStateFlow2.setValue(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryPreview$lambda$4$0(MutableStateFlow mutableStateFlow, String str) {
        str.getClass();
        mutableStateFlow.setValue(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionSecondaryPreview$lambda$7(String str, String str2, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        AttributionSecondaryPreview(str, str2, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AttributionTextField(q66 q66Var, C2416gs c2416gs, av3 av3Var, String str, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        String str2;
        int i5;
        gp0 gp0Var;
        t05 m11860u;
        av3 av3Var3;
        String str3;
        xu3 xu3Var;
        uy3 uy3Var;
        C0146a c0146a;
        g02 g02Var;
        tf6 tf6Var;
        Boolean bool;
        int i6;
        xu3 xu3Var2;
        Boolean bool2;
        zx3 zx3Var;
        uy3 uy3Var2;
        av3 av3Var4;
        av3 av3Var5;
        String str4;
        q66 q66Var2 = q66Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-702895526);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(q66Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(c2416gs) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str2 = str;
                i3 |= gp0Var2.m11832f(str2) ? 2048 : 1024;
                i5 = i3;
                if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
                    xu3 xu3Var3 = xu3.f42743d;
                    if (i7 != 0) {
                        av3Var2 = xu3Var3;
                    }
                    if (i4 != 0) {
                        av3Var3 = av3Var2;
                        str3 = null;
                    } else {
                        av3Var3 = av3Var2;
                        str3 = str2;
                    }
                    Object m11815Q = gp0Var2.m11815Q();
                    tf6 tf6Var2 = xo0.f42596a;
                    if (m11815Q == tf6Var2) {
                        m11815Q = new g02();
                        gp0Var2.m11851o0(m11815Q);
                    }
                    g02 g02Var2 = (g02) m11815Q;
                    Object m11815Q2 = gp0Var2.m11815Q();
                    if (m11815Q2 == tf6Var2) {
                        m11815Q2 = qa7.m18214a();
                        gp0Var2.m11851o0(m11815Q2);
                    }
                    C0146a c0146a2 = (C0146a) m11815Q2;
                    WeakHashMap weakHashMap = hu6.f20914w;
                    Boolean bool3 = (Boolean) vg6.m20060f(gp0Var2).f20917c.f8728d.getValue();
                    boolean booleanValue = bool3.booleanValue();
                    C0682ch c0682ch = vg6.m20060f(gp0Var2).f20917c;
                    em6 em6Var = vg6.m20060f(gp0Var2).f20932r;
                    c81 c81Var = (c81) gp0Var2.m11840j(AbstractC0421m.f4870h);
                    Object m11815Q3 = gp0Var2.m11815Q();
                    if (m11815Q3 == tf6Var2) {
                        xu3Var = xu3Var3;
                        m11815Q3 = new tg4(0);
                        gp0Var2.m11851o0(m11815Q3);
                    } else {
                        xu3Var = xu3Var3;
                    }
                    zx3 zx3Var2 = (zx3) m11815Q3;
                    Object m11815Q4 = gp0Var2.m11815Q();
                    if (m11815Q4 == tf6Var2) {
                        m11815Q4 = AbstractC0302h.m985g(Boolean.FALSE);
                        gp0Var2.m11851o0(m11815Q4);
                    }
                    uy3 uy3Var3 = (uy3) m11815Q4;
                    boolean m11836h = gp0Var2.m11836h(c2416gs);
                    Object m11815Q5 = gp0Var2.m11815Q();
                    if (m11836h || m11815Q5 == tf6Var2) {
                        uy3Var = uy3Var3;
                        m11815Q5 = new C2096x116c61df(c2416gs, g02Var2, null);
                        gp0Var2.m11851o0(m11815Q5);
                    } else {
                        uy3Var = uy3Var3;
                    }
                    tj1.m19490d(gp0Var2, c2416gs, (Function2) m11815Q5);
                    Integer valueOf = Integer.valueOf(AttributionTextField$lambda$3(zx3Var2));
                    Boolean valueOf2 = Boolean.valueOf(AttributionTextField$lambda$6(uy3Var));
                    boolean m11834g = gp0Var2.m11834g(booleanValue) | gp0Var2.m11836h(c2416gs) | ((i5 & 7168) == 2048) | gp0Var2.m11832f(c0682ch) | gp0Var2.m11832f(c81Var) | gp0Var2.m11832f(em6Var) | gp0Var2.m11836h(c0146a2);
                    Object m11815Q6 = gp0Var2.m11815Q();
                    if (m11834g || m11815Q6 == tf6Var2) {
                        av3 av3Var6 = av3Var3;
                        c0146a = c0146a2;
                        g02Var = g02Var2;
                        tf6Var = tf6Var2;
                        bool = bool3;
                        i6 = i5;
                        xu3Var2 = xu3Var;
                        bool2 = valueOf2;
                        zx3Var = zx3Var2;
                        uy3Var2 = uy3Var;
                        av3Var4 = av3Var6;
                        C2097x116c65a0 c2097x116c65a0 = new C2097x116c65a0(booleanValue, c2416gs, str3, c0146a, uy3Var2, zx3Var, c0682ch, c81Var, em6Var, null);
                        gp0Var2.m11851o0(c2097x116c65a0);
                        m11815Q6 = c2097x116c65a0;
                    } else {
                        av3Var4 = av3Var3;
                        g02Var = g02Var2;
                        tf6Var = tf6Var2;
                        bool = bool3;
                        c0146a = c0146a2;
                        i6 = i5;
                        xu3Var2 = xu3Var;
                        uy3Var2 = uy3Var;
                        bool2 = valueOf2;
                        zx3Var = zx3Var2;
                    }
                    tj1.m19491e(bool, valueOf, bool2, (Function2) m11815Q6, gp0Var2);
                    av3 m18225j = qa7.m18225j(av3Var4, c0146a);
                    Object m11815Q7 = gp0Var2.m11815Q();
                    tf6 tf6Var3 = tf6Var;
                    Object obj = m11815Q7;
                    if (m11815Q7 == tf6Var3) {
                        vs1 vs1Var = new vs1(2);
                        vs1Var.f40645e = zx3Var;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(vs1Var);
                        obj = vs1Var;
                    }
                    av3 m17237S = nx3.m17237S(m18225j, (Function1) obj);
                    xu3 xu3Var4 = xu3Var2;
                    av3 m11344y = fp2.m11344y(xu3Var4, g02Var);
                    Object m11815Q8 = gp0Var2.m11815Q();
                    Object obj2 = m11815Q8;
                    if (m11815Q8 == tf6Var3) {
                        C2477ig c2477ig = new C2477ig(11);
                        c2477ig.f21557e = uy3Var2;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c2477ig);
                        obj2 = c2477ig;
                    }
                    av3 m20204G = vr0.m20204G(m11344y, (Function1) obj2);
                    if (str3 != null) {
                        gp0Var2.m11831e0(-1993367112);
                        String str5 = str3;
                        q66Var2 = q66Var;
                        SelectableComponentsKt.AttributionInputSelector(q66Var2, str5, FREE_TEXT_PLACEHOLDER, m17237S.then(m20204G), AttributionInputTransformation.INSTANCE, gp0Var2, (i6 & 14) | 24960 | ((i6 >> 6) & 112), 0);
                        gp0Var = gp0Var2;
                        gp0Var.m11854q(false);
                        av3Var5 = av3Var4;
                        str4 = str5;
                    } else {
                        String str6 = str3;
                        gp0Var = gp0Var2;
                        gp0Var.m11831e0(-1993063870);
                        av3 m17272q = nx3.m17272q(ButtonComponentsKt.defaultBorder(AbstractC0119b.m639r(AbstractC0119b.m626e(m17237S, 1.0f), 0.0f, DimenKt.getButtonComponentHeight(), 0.0f, 13), true), ColorKt.getNeutral50(), ThemeKt.getDefaultRoundedCornerShape());
                        DpSize dpSize = DpSize.INSTANCE;
                        av3 m18208R = qa7.m18208R(m17272q, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22712getMediumD9Ej5fM());
                        qn3 m20769d = x40.m20769d(g26.f18716v, false);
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
                        ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
                        ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                        ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                        ha4.m12126w(gp0Var, C0370d.f4416k);
                        ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                        c86 c86Var = new c86(ColorKt.getM3Gray(), 0L, null, null, 0L, 0, 0, 0L, 16777214);
                        AttributionInputTransformation attributionInputTransformation = AttributionInputTransformation.INSTANCE;
                        av3 then = AbstractC0119b.m626e(xu3Var4, 1.0f).then(m20204G);
                        l81 l81Var = new l81(19);
                        l81Var.f29936e = q66Var;
                        l81Var.f29937i = c86Var;
                        VarHandle.storeStoreFence();
                        av3Var5 = av3Var4;
                        str4 = str6;
                        q66Var2 = q66Var;
                        q00.m18092b(q66Var2, then, false, attributionInputTransformation, c86Var, null, null, null, null, l81Var, null, gp0Var, (i6 & 14) | 24576, 0, 24524);
                        gp0Var.m11854q(true);
                        gp0Var.m11854q(false);
                    }
                    str2 = str4;
                    av3Var2 = av3Var5;
                } else {
                    gp0Var = gp0Var2;
                    gp0Var.m11820Y();
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2429h4 c2429h4 = new C2429h4(9);
                    c2429h4.f20123v = q66Var2;
                    c2429h4.f20124w = c2416gs;
                    c2429h4.f20118A = av3Var2;
                    c2429h4.f20119B = str2;
                    c2429h4.f20121e = i;
                    c2429h4.f20122i = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2429h4;
                    return;
                }
                return;
            }
            str2 = str;
            i5 = i3;
            if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        av3Var2 = av3Var;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str2 = str;
        i5 = i3;
        if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionTextField$lambda$10$0(zx3 zx3Var, eq2 eq2Var) {
        AttributionTextField$lambda$4(zx3Var, (int) (eq2Var.f17278a & 4294967295L));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionTextField$lambda$11$0(uy3 uy3Var, k02 k02Var) {
        k02Var.getClass();
        AttributionTextField$lambda$7(uy3Var, ((FocusStateImpl) k02Var).m1045b());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttributionTextField$lambda$13(q66 q66Var, C2416gs c2416gs, av3 av3Var, String str, int i, int i2, yo0 yo0Var, int i3) {
        AttributionTextField(q66Var, c2416gs, av3Var, str, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AttributionTextField$lambda$3(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void AttributionTextField$lambda$4(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AttributionTextField$lambda$6(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void AttributionTextField$lambda$7(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    public static final void OnboardingAttributionInlineSecondaryComposable(av3 av3Var, AttributionItem attributionItem, StateFlow<String> stateFlow, StateFlow<String> stateFlow2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function1<? super String, Unit> function13;
        AttributionItem attributionItem2;
        Function0<Unit> function03;
        StateFlow<String> stateFlow3;
        gp0 gp0Var;
        int i4;
        int i5;
        uy3 uy3Var;
        Object obj;
        Function1<? super String, Unit> function14 = function12;
        attributionItem.getClass();
        stateFlow.getClass();
        stateFlow2.getClass();
        function1.getClass();
        function14.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-636894875);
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
            i3 |= gp0Var2.m11836h(attributionItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var2.m11832f(stateFlow) : gp0Var2.m11836h(stateFlow) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? gp0Var2.m11832f(stateFlow2) : gp0Var2.m11836h(stateFlow2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var2.m11836h(function14) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((i & 1572864) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 8388608 : 4194304;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 4793491) != 4793490)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i6 != 0 ? xu3Var : av3Var2;
            uy3 m1665b = AbstractC0498a.m1665b(stateFlow, gp0Var2, (i3 >> 6) & 14);
            boolean m11832f = gp0Var2.m11832f(attributionItem.getId()) | gp0Var2.m11832f(OnboardingAttributionInlineSecondaryComposable$lambda$0(m1665b));
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                m11815Q = (Intrinsics.m14858c(OnboardingAttributionInlineSecondaryComposable$lambda$0(m1665b), "other") || Intrinsics.m14858c(attributionItem.getSecondaryAttributes(), SecondaryType.FreeText.INSTANCE)) ? (String) stateFlow2.getValue() : "";
                gp0Var2.m11851o0(m11815Q);
            }
            String str = (String) m11815Q;
            String id = attributionItem.getId();
            String OnboardingAttributionInlineSecondaryComposable$lambda$0 = OnboardingAttributionInlineSecondaryComposable$lambda$0(m1665b);
            ao5 ao5Var = gp0Var2.f19542G;
            int i7 = ao5Var.f6971g;
            Object m16237u = ls2.m16237u(i7 < ao5Var.f6972h ? ao5Var.m2099p(ao5Var.f6966b, i7) : null, id, OnboardingAttributionInlineSecondaryComposable$lambda$0);
            if (m16237u == null) {
                m16237u = new uu2(id, OnboardingAttributionInlineSecondaryComposable$lambda$0);
            }
            gp0Var2.m11827c0(2124370405, m16237u);
            q66 m20011E = vb4.m20011E(str, gp0Var2, 0, 2);
            gp0Var2.m11854q(false);
            boolean m11832f2 = gp0Var2.m11832f(attributionItem.getId()) | gp0Var2.m11832f(OnboardingAttributionInlineSecondaryComposable$lambda$0(m1665b));
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11832f2 || m11815Q2 == tf6Var) {
                m11815Q2 = new C2416gs();
                gp0Var2.m11851o0(m11815Q2);
            }
            C2416gs c2416gs = (C2416gs) m11815Q2;
            uy3 m989k = AbstractC0302h.m989k(function14, gp0Var2);
            boolean m11832f3 = ((i3 & 896) == 256 || ((i3 & 512) != 0 && gp0Var2.m11836h(stateFlow))) | gp0Var2.m11832f(m20011E) | gp0Var2.m11832f(m1665b) | gp0Var2.m11832f(m989k);
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11832f3 || m11815Q3 == tf6Var) {
                i4 = i3;
                i5 = 0;
                C2098xc2c54155 c2098xc2c54155 = new C2098xc2c54155(m20011E, stateFlow, m1665b, m989k, null);
                uy3Var = m1665b;
                gp0Var2.m11851o0(c2098xc2c54155);
                m11815Q3 = c2098xc2c54155;
            } else {
                uy3Var = m1665b;
                i4 = i3;
                i5 = 0;
            }
            tj1.m19490d(gp0Var2, m20011E, (Function2) m11815Q3);
            av3 m9192H = db7.m9192H(av3Var3);
            t10 t10Var = g26.f18686T;
            C3685so c3685so = AbstractC3839wo.f41611c;
            ql0 m17638a = ol0.m17638a(c3685so, t10Var, gp0Var2, i5);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m9192H);
            vo0.f40536a.getClass();
            Function0 function04 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function04);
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
            Function1 function15 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function15);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11815Q4 == tf6Var) {
                m11815Q4 = new ug4(0L);
                gp0Var2.m11851o0(m11815Q4);
            }
            gy3 gy3Var = (gy3) m11815Q4;
            long OnboardingAttributionInlineSecondaryComposable$lambda$5$1 = OnboardingAttributionInlineSecondaryComposable$lambda$5$1(gy3Var);
            boolean z = (i4 & 29360128) == 8388608;
            Object m11815Q5 = gp0Var2.m11815Q();
            Object obj2 = m11815Q5;
            if (z || m11815Q5 == tf6Var) {
                C3583q6 c3583q6 = new C3583q6(5);
                c3583q6.f35237e = function02;
                c3583q6.f35238i = gy3Var;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3583q6);
                obj2 = c3583q6;
            }
            TopBarBackNavIconKt.TopBarBackNavIcon(OnboardingAttributionInlineSecondaryComposable$lambda$5$1, (Function1) obj2, gp0Var2, 0);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            av3 m18207Q = qa7.m18207Q(AbstractC0119b.m626e(columnScopeInstance.m621c(xu3Var, 1.0f, true), 1.0f), DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            ql0 m17638a2 = ol0.m17638a(c3685so, t10Var, gp0Var2, 0);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18207Q);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function04);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a2, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function15);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            stateFlow3 = stateFlow;
            AttributionSecondaryList(columnScopeInstance.m621c(xu3Var, 1.0f, true), attributionItem, OnboardingAttributionInlineSecondaryComposable$lambda$0(uy3Var), m20011E, c2416gs, function1, gp0Var2, (i4 & 112) | ((i4 << 3) & 458752));
            function13 = function1;
            gp0 gp0Var3 = gp0Var2;
            attributionItem2 = attributionItem;
            SecondaryType secondaryAttributes = attributionItem2.getSecondaryAttributes();
            String OnboardingAttributionInlineSecondaryComposable$lambda$02 = OnboardingAttributionInlineSecondaryComposable$lambda$0(uy3Var);
            boolean m11832f4 = ((i4 & 458752) == 131072) | gp0Var3.m11832f(m20011E) | ((i4 & 3670016) == 1048576);
            Object m11815Q6 = gp0Var3.m11815Q();
            if (m11832f4 || m11815Q6 == tf6Var) {
                C2303f4 c2303f4 = new C2303f4(24);
                function14 = function12;
                c2303f4.f17708i = function14;
                c2303f4.f17709v = m20011E;
                function03 = function0;
                c2303f4.f17707e = function03;
                VarHandle.storeStoreFence();
                gp0Var3.m11851o0(c2303f4);
                obj = c2303f4;
            } else {
                function14 = function12;
                function03 = function0;
                obj = m11815Q6;
            }
            AttributionNextButton(secondaryAttributes, OnboardingAttributionInlineSecondaryComposable$lambda$02, m20011E, (Function0) obj, gp0Var3, 0);
            gp0Var3.m11854q(true);
            gp0Var3.m11854q(true);
            av3Var2 = av3Var3;
            gp0Var = gp0Var3;
        } else {
            function13 = function1;
            attributionItem2 = attributionItem;
            function03 = function0;
            stateFlow3 = stateFlow;
            gp0 gp0Var4 = gp0Var2;
            gp0Var4.m11820Y();
            gp0Var = gp0Var4;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            h74 h74Var = new h74(0);
            h74Var.f20248e = av3Var2;
            h74Var.f20249i = attributionItem2;
            h74Var.f20250v = stateFlow3;
            h74Var.f20251w = stateFlow2;
            h74Var.f20241A = function13;
            h74Var.f20242B = function14;
            h74Var.f20243L = function03;
            h74Var.f20244M = function02;
            h74Var.f20245N = i;
            h74Var.f20246O = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = h74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OnboardingAttributionInlineSecondaryComposable$lambda$0(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<String, Unit> OnboardingAttributionInlineSecondaryComposable$lambda$3(zt5 zt5Var) {
        return (Function1) zt5Var.getValue();
    }

    private static final long OnboardingAttributionInlineSecondaryComposable$lambda$5$1(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void OnboardingAttributionInlineSecondaryComposable$lambda$5$2(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionInlineSecondaryComposable$lambda$5$3$0(Function0 function0, gy3 gy3Var, long j) {
        OnboardingAttributionInlineSecondaryComposable$lambda$5$2(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionInlineSecondaryComposable$lambda$5$4$0$0(Function1 function1, q66 q66Var, Function0 function0) {
        function1.invoke(q66Var.m18146c().f29821i.toString());
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionInlineSecondaryComposable$lambda$6(av3 av3Var, AttributionItem attributionItem, StateFlow stateFlow, StateFlow stateFlow2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingAttributionInlineSecondaryComposable(av3Var, attributionItem, stateFlow, stateFlow2, function1, function12, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final boolean secondaryNextEnabled(SecondaryType secondaryType, String str, String str2) {
        secondaryType.getClass();
        str2.getClass();
        if (secondaryType instanceof SecondaryType.Options) {
            return Intrinsics.m14858c(str, "other") ? !StringsKt.m15169N(str2) : str != null;
        }
        if (Intrinsics.m14858c(secondaryType, SecondaryType.FreeText.INSTANCE)) {
            return !StringsKt.m15169N(str2);
        }
        if (Intrinsics.m14858c(secondaryType, SecondaryType.None.INSTANCE)) {
            return false;
        }
        ra0.m18540d();
        return false;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingAttributionPrimaryComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.design.DpSize;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.SelectableComponentsKt;
import com.wispr.design.extension.BrushExtensionKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.extension.UniqueKeyed;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2280ei;
import p000.C2431h6;
import p000.C2441hg;
import p000.C2443hi;
import p000.C3220k2;
import p000.C3763uo;
import p000.av3;
import p000.d04;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.j74;
import p000.ja3;
import p000.k74;
import p000.ok0;
import p000.ol0;
import p000.qa3;
import p000.qa7;
import p000.ql0;
import p000.sa3;
import p000.t05;
import p000.tf6;
import p000.uy3;
import p000.v52;
import p000.vo0;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aY\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u000e\u0010\u0011\u001a\u0004\u0018\u00010\u00038\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "Lcom/wispr/data/attribution/AttributionItem;", "attributionItems", "Lkotlinx/coroutines/flow/StateFlow;", "selectedPrimaryItemFlow", "Lkotlin/Function1;", "", "onItemSelected", "Lkotlin/Function0;", "onNextClick", "OnboardingAttributionPrimaryComposable", "(Lav3;Ljava/util/List;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "ATTRIBUTION_PRIMARY_TAG", "Ljava/lang/String;", "selectedItem", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingAttributionPrimaryComposableKt {
    private static final String ATTRIBUTION_PRIMARY_TAG = "AttributionPrimary";

    public static final void OnboardingAttributionPrimaryComposable(av3 av3Var, List<AttributionItem> list, StateFlow<AttributionItem> stateFlow, Function1<? super AttributionItem, Unit> function1, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        int i4;
        list.getClass();
        stateFlow.getClass();
        function1.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(678146937);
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
            i3 |= (i & 64) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var2.m11832f(stateFlow) : gp0Var2.m11836h(stateFlow) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            if (i5 != 0) {
                av3Var2 = xu3.f42743d;
            }
            uy3 m1665b = AbstractC0498a.m1665b(stateFlow, gp0Var2, (i3 >> 6) & 14);
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Where did you hear about us?");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            int i6 = 0;
            while (i6 < size) {
                i6 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i6), arrayList, i6, 1);
                av3Var2 = av3Var2;
                i3 = i3;
            }
            av3 av3Var3 = av3Var2;
            int i7 = i3;
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            int i8 = 0;
            while (i8 < size2) {
                i8 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i8), arrayList2, i8, 1);
                c2443hi = c2443hi;
            }
            C2443hi c2443hi2 = c2443hi;
            C2443hi c2443hi3 = new C2443hi(m9164n2, arrayList2);
            C2441hg c2441hg = new C2441hg(8);
            c2441hg.f20535e = list;
            c2441hg.f20537v = m1665b;
            c2441hg.f20536i = function1;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1613027522, c2441hg, gp0Var2);
            k74 k74Var = new k74(0);
            k74Var.f26756e = function0;
            k74Var.f26757i = m1665b;
            VarHandle.storeStoreFence();
            i4 = 2;
            gp0Var = gp0Var2;
            OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(av3Var3, c2443hi2, c2443hi3, null, false, null, null, false, m12497E, null, i13.m12497E(2064347921, k74Var, gp0Var2), gp0Var, (i7 & 14) | 113246208, 6, 632);
            av3Var2 = av3Var3;
        } else {
            gp0Var = gp0Var2;
            i4 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2431h6 c2431h6 = new C2431h6(i4);
            c2431h6.f20193B = av3Var2;
            c2431h6.f20194L = list;
            c2431h6.f20197i = stateFlow;
            c2431h6.f20198v = function1;
            c2431h6.f20196e = function0;
            c2431h6.f20199w = i;
            c2431h6.f20192A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2431h6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttributionItem OnboardingAttributionPrimaryComposable$lambda$0(zt5 zt5Var) {
        return (AttributionItem) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionPrimaryComposable$lambda$3(List list, zt5 zt5Var, Function1 function1, yo0 yo0Var, int i) {
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m18211U = qa7.m18211U(AbstractC0119b.f2069c, 0.0f, 0.0f, 0.0f, OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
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
            C0125c m18994a = sa3.m18994a(gp0Var);
            boolean m11832f = gp0Var.m11832f(list);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11832f || m11815Q == tf6Var) {
                List<Object> ensureUniqueKeys = KotlinExtensionKt.ensureUniqueKeys(list, new Function1<AttributionItem, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionPrimaryComposableKt$OnboardingAttributionPrimaryComposable$lambda$3$0$0$$inlined$withUniqueKeys$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(AttributionItem attributionItem) {
                        return attributionItem.getId();
                    }
                }, new d04(10));
                ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        C3246b.m14806o();
                        throw null;
                    }
                    arrayList.add(new UniqueKeyed(ensureUniqueKeys.get(i3).toString(), obj));
                    i3 = i4;
                }
                gp0Var.m11851o0(arrayList);
                m11815Q = arrayList;
            }
            List list2 = (List) m11815Q;
            av3 fadingEdge = ModifierExtensionKt.fadingEdge(AbstractC0119b.f2069c, BrushExtensionKt.defaultFadingEdgeBrush(m18994a, gp0Var, 0));
            C3763uo m20583g = AbstractC3839wo.m20583g(DpSize.INSTANCE.m22715getSmallD9Ej5fM());
            boolean m11836h = gp0Var.m11836h(list2) | gp0Var.m11832f(zt5Var) | gp0Var.m11832f(function1);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h || m11815Q2 == tf6Var) {
                j74 j74Var = new j74(i2);
                j74Var.f25494e = list2;
                j74Var.f25495i = function1;
                j74Var.f25496v = zt5Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(j74Var);
                obj2 = j74Var;
            }
            zx6.m21722b(fadingEdge, m18994a, null, m20583g, null, null, false, null, (Function1) obj2, gp0Var, 0, 492);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionPrimaryComposable$lambda$3$0$0$0(Object obj) {
        obj.getClass();
        FlowLoggerKt.logw$default(ATTRIBUTION_PRIMARY_TAG, "Duplicate attribution id in payload: " + obj, (Throwable) null, 4, (Object) null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionPrimaryComposable$lambda$3$0$1$0(final List list, final Function1 function1, final zt5 zt5Var, qa3 qa3Var) {
        qa3Var.getClass();
        final d04 d04Var = new d04(11);
        final C2100xc541728d c2100xc541728d = new Function1() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionPrimaryComposableKt$OnboardingAttributionPrimaryComposable$lambda$3$0$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((UniqueKeyed<AttributionItem>) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(UniqueKeyed<AttributionItem> uniqueKeyed) {
                return null;
            }
        };
        ((ja3) qa3Var).m14137a0(list.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionPrimaryComposableKt$OnboardingAttributionPrimaryComposable$lambda$3$0$1$0$$inlined$items$default$2
            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionPrimaryComposableKt$OnboardingAttributionPrimaryComposable$lambda$3$0$1$0$$inlined$items$default$3
            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionPrimaryComposableKt$OnboardingAttributionPrimaryComposable$lambda$3$0$1$0$$inlined$items$default$4
            /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
            
                if (r14 == p000.xo0.f42596a) goto L31;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                int i3;
                AttributionItem OnboardingAttributionPrimaryComposable$lambda$0;
                Object obj;
                if ((i2 & 6) == 0) {
                    i3 = (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
                }
                gp0 gp0Var = (gp0) yo0Var;
                if (!gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
                    gp0Var.m11820Y();
                    return;
                }
                UniqueKeyed uniqueKeyed = (UniqueKeyed) list.get(i);
                gp0Var.m11831e0(-1972330727);
                AttributionItem attributionItem = (AttributionItem) uniqueKeyed.getValue();
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2));
                String title = attributionItem.getTitle();
                OnboardingAttributionPrimaryComposable$lambda$0 = OnboardingAttributionPrimaryComposableKt.OnboardingAttributionPrimaryComposable$lambda$0(zt5Var);
                boolean m14858c = Intrinsics.m14858c(OnboardingAttributionPrimaryComposable$lambda$0 != null ? OnboardingAttributionPrimaryComposable$lambda$0.getId() : null, attributionItem.getId());
                boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11836h(attributionItem);
                Object m11815Q = gp0Var.m11815Q();
                if (!m11832f) {
                    obj = m11815Q;
                }
                Function1 function12 = function1;
                C3220k2 c3220k2 = new C3220k2(22);
                c3220k2.f26563e = function12;
                c3220k2.f26564i = attributionItem;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3220k2);
                obj = c3220k2;
                SelectableComponentsKt.AttributionSelector(maxWidth360dp, title, m14858c, null, (Function0) obj, gp0Var, 0, 8);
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
    public static final Object OnboardingAttributionPrimaryComposable$lambda$3$0$1$0$0(UniqueKeyed uniqueKeyed) {
        uniqueKeyed.getClass();
        return uniqueKeyed.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionPrimaryComposable$lambda$4(Function0 function0, zt5 zt5Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ButtonComponentsKt.OnboardingButton(null, OnboardingAttributionPrimaryComposable$lambda$0(zt5Var) != null, "Next", function0, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionPrimaryComposable$lambda$5(av3 av3Var, List list, StateFlow stateFlow, Function1 function1, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingAttributionPrimaryComposable(av3Var, list, stateFlow, function1, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingAttributionSecondaryComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.attribution.AttributionItem;
import com.wispr.data.attribution.AttributionSecondaryAttribute;
import com.wispr.data.attribution.SecondaryType;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.SelectableComponentsKt;
import com.wispr.design.extension.BrushExtensionKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.flowapp.navigation.MarketingDeepLinkRoutingKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.extension.UniqueKeyed;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.C3248c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2280ei;
import p000.C2443hi;
import p000.C3583q6;
import p000.C3763uo;
import p000.av3;
import p000.b00;
import p000.c86;
import p000.d04;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.h74;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.i74;
import p000.j74;
import p000.ja3;
import p000.nx3;
import p000.od0;
import p000.ok0;
import p000.ol0;
import p000.q00;
import p000.qa3;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.sa3;
import p000.t05;
import p000.tf6;
import p000.ug4;
import p000.uy3;
import p000.v52;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0083\u0001\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\" \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/data/attribution/AttributionItem;", "item", "Lkotlinx/coroutines/flow/StateFlow;", "", "selectedSecondaryIdFlow", "freeTextFlow", "Lkotlin/Function1;", "", "onOptionSelected", "onFreeTextChanged", "Lkotlin/Function0;", "onNextClick", "onBackClick", "OnboardingAttributionSecondaryComposable", "(Lav3;Lcom/wispr/data/attribution/AttributionItem;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "ATTRIBUTION_SECONDARY_TAG", "Ljava/lang/String;", "", "", "socialIconMap", "Ljava/util/Map;", "selectedId", "freeText", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingAttributionSecondaryComposableKt {
    private static final String ATTRIBUTION_SECONDARY_TAG = "AttributionSecondary";
    private static final Map<String, Integer> socialIconMap = C3248c.m14838f(new Pair("tiktok", Integer.valueOf(C1803R.drawable.ic_social_tiktok)), new Pair("instagram", Integer.valueOf(C1803R.drawable.ic_social_instagram)), new Pair("twitter", Integer.valueOf(C1803R.drawable.ic_social_twitter)), new Pair("threads", Integer.valueOf(C1803R.drawable.ic_social_threads)), new Pair("reddit", Integer.valueOf(C1803R.drawable.ic_social_reddit)), new Pair("discord", Integer.valueOf(C1803R.drawable.ic_social_discord)), new Pair("facebook", Integer.valueOf(C1803R.drawable.ic_social_facebook)), new Pair(MarketingDeepLinkRoutingKt.DEEP_LINK_PAGE_LINKEDIN, Integer.valueOf(C1803R.drawable.ic_social_linkedin)));

    public static final void OnboardingAttributionSecondaryComposable(av3 av3Var, AttributionItem attributionItem, StateFlow<String> stateFlow, StateFlow<String> stateFlow2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        int i4;
        attributionItem.getClass();
        stateFlow.getClass();
        stateFlow2.getClass();
        function1.getClass();
        function12.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(109956741);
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
            i3 |= gp0Var2.m11836h(attributionItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var2.m11832f(stateFlow) : gp0Var2.m11836h(stateFlow) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? gp0Var2.m11832f(stateFlow2) : gp0Var2.m11836h(stateFlow2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var2.m11836h(function12) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= gp0Var2.m11836h(function02) ? 8388608 : 4194304;
        }
        int i6 = i3;
        if (gp0Var2.m11817V(i6 & 1, (4793491 & i3) != 4793490)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
            uy3 m1665b = AbstractC0498a.m1665b(stateFlow, gp0Var2, (i6 >> 6) & 14);
            uy3 m1665b2 = AbstractC0498a.m1665b(stateFlow2, gp0Var2, (i6 >> 9) & 14);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, av3Var3);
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
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new ug4(0L);
                gp0Var2.m11851o0(m11815Q);
            }
            gy3 gy3Var = (gy3) m11815Q;
            long OnboardingAttributionSecondaryComposable$lambda$2$1 = OnboardingAttributionSecondaryComposable$lambda$2$1(gy3Var);
            boolean z = (i6 & 29360128) == 8388608;
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj = m11815Q2;
            if (z || m11815Q2 == tf6Var) {
                C3583q6 c3583q6 = new C3583q6(6);
                c3583q6.f35237e = function02;
                c3583q6.f35238i = gy3Var;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3583q6);
                obj = c3583q6;
            }
            int i7 = 0;
            TopBarBackNavIconKt.TopBarBackNavIcon(OnboardingAttributionSecondaryComposable$lambda$2$1, (Function1) obj, gp0Var2, 0);
            av3 m621c = ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true);
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            new ArrayList();
            sb.append(attributionItem.getLabel());
            String sb2 = sb.toString();
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            while (i7 < size) {
                i7 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i7), arrayList, i7, 1);
                m621c = m621c;
                m11493o = m11493o;
            }
            av3 av3Var4 = m621c;
            C2443hi c2443hi = new C2443hi(sb2, arrayList);
            StringBuilder sb3 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb3, "");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            int i8 = 0;
            while (i8 < size2) {
                i8 = AbstractC2387g.m11479a(sb3, (C2280ei) m11493o2.get(i8), arrayList2, i8, 1);
                c2443hi = c2443hi;
                m11493o2 = m11493o2;
            }
            C2443hi c2443hi2 = c2443hi;
            C2443hi c2443hi3 = new C2443hi(m9164n, arrayList2);
            od0 od0Var = new od0(1);
            od0Var.f33285e = attributionItem;
            od0Var.f33286i = m1665b;
            od0Var.f33287v = function1;
            od0Var.f33288w = function12;
            od0Var.f33283A = m1665b2;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(287264422, od0Var, gp0Var2);
            b00 b00Var = new b00(3);
            b00Var.f7351e = attributionItem;
            b00Var.f7353v = function0;
            b00Var.f7352i = m1665b;
            b00Var.f7354w = m1665b2;
            VarHandle.storeStoreFence();
            i4 = 1;
            OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(av3Var4, c2443hi2, c2443hi3, null, false, null, null, false, m12497E, null, i13.m12497E(-2040761801, b00Var, gp0Var2), gp0Var2, 113246208, 6, 632);
            gp0Var = gp0Var2;
            gp0Var.m11854q(true);
            av3Var2 = av3Var3;
        } else {
            gp0Var = gp0Var2;
            i4 = 1;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            h74 h74Var = new h74(i4);
            h74Var.f20248e = av3Var2;
            h74Var.f20249i = attributionItem;
            h74Var.f20250v = stateFlow;
            h74Var.f20251w = stateFlow2;
            h74Var.f20241A = function1;
            h74Var.f20242B = function12;
            h74Var.f20243L = function0;
            h74Var.f20244M = function02;
            h74Var.f20245N = i;
            h74Var.f20246O = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = h74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OnboardingAttributionSecondaryComposable$lambda$0(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final String OnboardingAttributionSecondaryComposable$lambda$1(zt5 zt5Var) {
        return (String) zt5Var.getValue();
    }

    private static final long OnboardingAttributionSecondaryComposable$lambda$2$1(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void OnboardingAttributionSecondaryComposable$lambda$2$2(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionSecondaryComposable$lambda$2$3$0(Function0 function0, gy3 gy3Var, long j) {
        OnboardingAttributionSecondaryComposable$lambda$2$2(gy3Var, j);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionSecondaryComposable$lambda$2$6(AttributionItem attributionItem, zt5 zt5Var, Function1 function1, Function1 function12, zt5 zt5Var2, yo0 yo0Var, int i) {
        gp0 gp0Var;
        gp0 gp0Var2;
        int i2 = 1;
        gp0 gp0Var3 = (gp0) yo0Var;
        if (gp0Var3.m11817V(i & 1, (i & 3) != 2)) {
            av3 m18211U = qa7.m18211U(AbstractC0119b.f2069c, 0.0f, 0.0f, 0.0f, OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var3, 48);
            int hashCode = Long.hashCode(gp0Var3.f19555T);
            gj4 m11844l = gp0Var3.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var3, m18211U);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var3.m11839i0();
            if (gp0Var3.f19554S) {
                gp0Var3.m11842k(function0);
            } else {
                gp0Var3.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var3, m17638a, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var3, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var3, valueOf, function23);
            Function1 function13 = C0370d.f4416k;
            ha4.m12126w(gp0Var3, function13);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var3, m1010d, function24);
            SecondaryType secondaryAttributes = attributionItem.getSecondaryAttributes();
            if (secondaryAttributes instanceof SecondaryType.Options) {
                gp0Var3.m11831e0(-1769460580);
                C0125c m18994a = sa3.m18994a(gp0Var3);
                SecondaryType.Options options = (SecondaryType.Options) secondaryAttributes;
                boolean m11832f = gp0Var3.m11832f(options.getItems());
                Object m11815Q = gp0Var3.m11815Q();
                tf6 tf6Var = xo0.f42596a;
                Object obj = m11815Q;
                if (m11832f || m11815Q == tf6Var) {
                    List<AttributionSecondaryAttribute> items = options.getItems();
                    List<Object> ensureUniqueKeys = KotlinExtensionKt.ensureUniqueKeys(items, new Function1<AttributionSecondaryAttribute, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionSecondaryComposableKt$OnboardingAttributionSecondaryComposable$lambda$2$6$0$0$$inlined$withUniqueKeys$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(AttributionSecondaryAttribute attributionSecondaryAttribute) {
                            return attributionSecondaryAttribute.getId();
                        }
                    }, new d04(12));
                    ArrayList arrayList = new ArrayList(ok0.m17613p(items, 10));
                    int i3 = 0;
                    for (Object obj2 : items) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            C3246b.m14806o();
                            throw null;
                        }
                        arrayList.add(new UniqueKeyed(ensureUniqueKeys.get(i3).toString(), obj2));
                        i3 = i4;
                    }
                    gp0Var3.m11851o0(arrayList);
                    obj = arrayList;
                }
                List list = (List) obj;
                av3 fadingEdge = ModifierExtensionKt.fadingEdge(AbstractC0119b.f2069c, BrushExtensionKt.defaultFadingEdgeBrush(m18994a, gp0Var3, 0));
                C3763uo m20583g = AbstractC3839wo.m20583g(11.0f);
                boolean m11836h = gp0Var3.m11836h(list) | gp0Var3.m11832f(zt5Var) | gp0Var3.m11832f(function1);
                Object m11815Q2 = gp0Var3.m11815Q();
                Object obj3 = m11815Q2;
                if (m11836h || m11815Q2 == tf6Var) {
                    j74 j74Var = new j74(i2);
                    j74Var.f25494e = list;
                    j74Var.f25495i = function1;
                    j74Var.f25496v = zt5Var;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(j74Var);
                    obj3 = j74Var;
                }
                zx6.m21722b(fadingEdge, m18994a, null, m20583g, null, null, false, null, (Function1) obj3, gp0Var3, 24576, 492);
                gp0Var3.m11854q(false);
                gp0Var2 = gp0Var3;
            } else if (Intrinsics.m14858c(secondaryAttributes, SecondaryType.FreeText.INSTANCE)) {
                gp0Var3.m11831e0(-1767593326);
                xu3 xu3Var = xu3.f42743d;
                av3 m17272q = nx3.m17272q(ButtonComponentsKt.defaultBorder(AbstractC0119b.m639r(AbstractC0119b.m626e(xu3Var, 1.0f), 0.0f, DimenKt.getButtonComponentHeight(), 0.0f, 13), true), ColorKt.getNeutral50(), ThemeKt.getDefaultRoundedCornerShape());
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18208R = qa7.m18208R(m17272q, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22712getMediumD9Ej5fM());
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                gj4 m11844l2 = gp0Var3.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18208R);
                gp0Var3.m11839i0();
                if (gp0Var3.f19554S) {
                    gp0Var3.m11842k(function0);
                } else {
                    gp0Var3.m11857r0();
                }
                ha4.m12129z(gp0Var3, m20769d, function2);
                ha4.m12129z(gp0Var3, m11844l2, function22);
                db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function13);
                ha4.m12129z(gp0Var3, m1010d2, function24);
                if (OnboardingAttributionSecondaryComposable$lambda$1(zt5Var2).length() == 0) {
                    gp0Var3.m11831e0(355922565);
                    h76.m12055d("Type your answer...", null, ColorKt.getNeutral500(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var3, 6, 0, 262138);
                    gp0 gp0Var4 = gp0Var3;
                    gp0Var4.m11854q(false);
                    gp0Var = gp0Var4;
                } else {
                    gp0Var3.m11831e0(356157049);
                    gp0Var3.m11854q(false);
                    gp0Var = gp0Var3;
                }
                gp0 gp0Var5 = gp0Var;
                q00.m18093c(OnboardingAttributionSecondaryComposable$lambda$1(zt5Var2), function12, AbstractC0119b.m626e(xu3Var, 1.0f), false, new c86(ColorKt.getM3Gray(), 0L, null, null, 0L, 0, 0, 0L, 16777214), null, null, false, 0, 0, null, null, null, null, null, gp0Var5, 384, 0, 65496);
                gp0 gp0Var6 = gp0Var5;
                gp0Var6.m11854q(true);
                gp0Var6.m11854q(false);
                gp0Var2 = gp0Var6;
            } else {
                if (!Intrinsics.m14858c(secondaryAttributes, SecondaryType.None.INSTANCE)) {
                    throw xp5.m20986r(-472722951, gp0Var3, false);
                }
                gp0Var3.m11831e0(-1766250561);
                gp0Var3.m11854q(false);
                gp0Var2 = gp0Var3;
            }
            gp0Var2.m11854q(true);
        } else {
            gp0Var3.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionSecondaryComposable$lambda$2$6$0$0$0(Object obj) {
        obj.getClass();
        FlowLoggerKt.logw$default(ATTRIBUTION_SECONDARY_TAG, "Duplicate attribution id in payload: " + obj, (Throwable) null, 4, (Object) null);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionSecondaryComposable$lambda$2$6$0$1$0(final List list, final Function1 function1, final zt5 zt5Var, qa3 qa3Var) {
        qa3Var.getClass();
        final d04 d04Var = new d04(13);
        final C2105x33bbac1c c2105x33bbac1c = new Function1() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionSecondaryComposableKt$OnboardingAttributionSecondaryComposable$lambda$2$6$0$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((UniqueKeyed<AttributionSecondaryAttribute>) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(UniqueKeyed<AttributionSecondaryAttribute> uniqueKeyed) {
                return null;
            }
        };
        ((ja3) qa3Var).m14137a0(list.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionSecondaryComposableKt$OnboardingAttributionSecondaryComposable$lambda$2$6$0$1$0$$inlined$items$default$2
            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionSecondaryComposableKt$OnboardingAttributionSecondaryComposable$lambda$2$6$0$1$0$$inlined$items$default$3
            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.onboarding.composable.OnboardingAttributionSecondaryComposableKt$OnboardingAttributionSecondaryComposable$lambda$2$6$0$1$0$$inlined$items$default$4
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00a9, code lost:
            
                if (r3 == p000.xo0.f42596a) goto L32;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                int i3;
                String OnboardingAttributionSecondaryComposable$lambda$0;
                Integer num;
                Object obj;
                Map map;
                if ((i2 & 6) == 0) {
                    i3 = i2 | (((gp0) yo0Var).m11832f(y73Var) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= ((gp0) yo0Var).m11828d(i) ? 32 : 16;
                }
                gp0 gp0Var = (gp0) yo0Var;
                if (!gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
                    gp0Var.m11820Y();
                    return;
                }
                UniqueKeyed uniqueKeyed = (UniqueKeyed) list.get(i);
                gp0Var.m11831e0(1650360254);
                AttributionSecondaryAttribute attributionSecondaryAttribute = (AttributionSecondaryAttribute) uniqueKeyed.getValue();
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(qa7.m18209S(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2));
                String title = attributionSecondaryAttribute.getTitle();
                OnboardingAttributionSecondaryComposable$lambda$0 = OnboardingAttributionSecondaryComposableKt.OnboardingAttributionSecondaryComposable$lambda$0(zt5Var);
                boolean m14858c = Intrinsics.m14858c(OnboardingAttributionSecondaryComposable$lambda$0, attributionSecondaryAttribute.getId());
                if (attributionSecondaryAttribute.getIcon()) {
                    map = OnboardingAttributionSecondaryComposableKt.socialIconMap;
                    num = (Integer) map.get(attributionSecondaryAttribute.getId());
                } else {
                    num = null;
                }
                Integer num2 = num;
                boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11836h(attributionSecondaryAttribute);
                Object m11815Q = gp0Var.m11815Q();
                if (!m11832f) {
                    obj = m11815Q;
                }
                Function1 function12 = function1;
                i74 i74Var = new i74(1);
                i74Var.f21291e = function12;
                i74Var.f21292i = attributionSecondaryAttribute;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(i74Var);
                obj = i74Var;
                SelectableComponentsKt.AttributionSelector(maxWidth360dp, title, m14858c, num2, (Function0) obj, gp0Var, 0, 0);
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
    public static final Object OnboardingAttributionSecondaryComposable$lambda$2$6$0$1$0$0(UniqueKeyed uniqueKeyed) {
        uniqueKeyed.getClass();
        return uniqueKeyed.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (kotlin.text.StringsKt.m15169N(OnboardingAttributionSecondaryComposable$lambda$1(r14)) == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (OnboardingAttributionSecondaryComposable$lambda$0(r13) != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit OnboardingAttributionSecondaryComposable$lambda$2$7(AttributionItem attributionItem, Function0 function0, zt5 zt5Var, zt5 zt5Var2, yo0 yo0Var, int i) {
        boolean z;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            SecondaryType secondaryAttributes = attributionItem.getSecondaryAttributes();
            if (!(secondaryAttributes instanceof SecondaryType.Options)) {
                if (!Intrinsics.m14858c(secondaryAttributes, SecondaryType.FreeText.INSTANCE)) {
                    if (!Intrinsics.m14858c(secondaryAttributes, SecondaryType.None.INSTANCE)) {
                        ra0.m18540d();
                        return null;
                    }
                }
                z = false;
            }
            ButtonComponentsKt.OnboardingButton(null, z, "Next", function0, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAttributionSecondaryComposable$lambda$3(av3 av3Var, AttributionItem attributionItem, StateFlow stateFlow, StateFlow stateFlow2, Function1 function1, Function1 function12, Function0 function0, Function0 function02, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingAttributionSecondaryComposable(av3Var, attributionItem, stateFlow, stateFlow2, function1, function12, function0, function02, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingCompletedComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2280ei;
import p000.C2443hi;
import p000.C3224k6;
import p000.C3620r6;
import p000.av3;
import p000.ba4;
import p000.db0;
import p000.e34;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.nf4;
import p000.o44;
import p000.o70;
import p000.ol0;
import p000.ql0;
import p000.t05;
import p000.t10;
import p000.tf6;
import p000.vo0;
import p000.wk0;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a+\u0010\u0004\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m14736d2 = {"Lkotlin/Function0;", "", "onAllowClicked", "onSkipClicked", "OnboardingCompletedComposable", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "OnboardingCompletedPreview", "(Lyo0;I)V", "OnboardingCompletedSmallScreenPreview", "OnboardingCompletedFoldablePreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingCompletedComposableKt {
    public static final void OnboardingCompletedComposable(Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        function0.getClass();
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(749183912);
        int i2 = (i & 6) == 0 ? (gp0Var.m11836h(function0) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Don’t speak into the void");
            ArrayList arrayList = new ArrayList(m11493o.size());
            for (int i3 = 0; i3 < m11493o.size(); i3 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i3), arrayList, i3, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "Get notified instantly if anything interrupts your speech");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            for (int i4 = 0; i4 < m11493o2.size(); i4 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i4), arrayList2, i4, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            t10 t10Var = g26.f18686T;
            Function2<yo0, Integer, Unit> lambda$1920238641$ui = ComposableSingletons$OnboardingCompletedComposableKt.INSTANCE.getLambda$1920238641$ui();
            C3224k6 c3224k6 = new C3224k6(22);
            c3224k6.f26696e = function0;
            c3224k6.f26697i = function02;
            VarHandle.storeStoreFence();
            OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(fillElement, c2443hi, c2443hi2, null, false, t10Var, null, false, lambda$1920238641$ui, null, i13.m12497E(-2088115904, c3224k6, gp0Var), gp0Var, 100859910, 6, 728);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3620r6 c3620r6 = new C3620r6(3);
            c3620r6.f36140e = function0;
            c3620r6.f36141i = function02;
            c3620r6.f36142v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3620r6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedComposable$lambda$2(Function0 function0, Function0 function02, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41612d, g26.f18687U, gp0Var, 54);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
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
            ButtonComponentsKt.OnboardingButton(ModifierExtensionKt.maxWidth360dp(xu3Var), false, "Allow notifications", function0, gp0Var, 384, 2);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
            ButtonComponentsKt.m22736PrimaryButtontSWGlSI(ModifierExtensionKt.maxWidth360dp(xu3Var), false, "Skip", ba4.m2351j(16), null, new o70(wk0.f41513f, ColorKt.getM3Gray(), wk0.m20551c(0.3f, ColorKt.getM3Gray()), wk0.m20551c(0.3f, ColorKt.getM3Gray())), null, 0L, function02, gp0Var, 3456, 210);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedComposable$lambda$3(Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        OnboardingCompletedComposable(function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingCompletedFoldablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1159492390);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new e34(12);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new e34(13);
                gp0Var.m11851o0(m11815Q2);
            }
            OnboardingCompletedComposable(function0, (Function0) m11815Q2, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(27);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedFoldablePreview$lambda$2(int i, yo0 yo0Var, int i2) {
        OnboardingCompletedFoldablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingCompletedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(749206943);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new e34(14);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new e34(15);
                gp0Var.m11851o0(m11815Q2);
            }
            OnboardingCompletedComposable(function0, (Function0) m11815Q2, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(25);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        OnboardingCompletedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingCompletedSmallScreenPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-923344434);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new e34(10);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new e34(11);
                gp0Var.m11851o0(m11815Q2);
            }
            OnboardingCompletedComposable(function0, (Function0) m11815Q2, gp0Var, 54);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(26);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedSmallScreenPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        OnboardingCompletedSmallScreenPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingCompletedNoticeComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.animation.core.C0054a;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.animation.SpokedWheelAnimationKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3775uz;
import p000.C3895y4;
import p000.av3;
import p000.b22;
import p000.b50;
import p000.cd2;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.e34;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ir5;
import p000.ku0;
import p000.ls2;
import p000.mf4;
import p000.nf4;
import p000.nx3;
import p000.o40;
import p000.o44;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.tf6;
import p000.tg4;
import p000.tj1;
import p000.u26;
import p000.uy3;
import p000.v10;
import p000.v12;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zx3;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\u000e\u0010\u0014\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "OnboardingCompletedNoticeComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "OnboardingCompletedNoticePreview", "(Lyo0;I)V", "", "currentCycle", "", "loopEnabled", "nextSpokedWheelCycle", "(IZ)I", "", "POINT_TWO_REVEAL_DELAY_MS", "J", "LOOP_SPOKED_WHEEL_ANIMATION", "Z", "showSpokedWheel", "spokedWheelCycle", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingCompletedNoticeComposableKt {
    private static final boolean LOOP_SPOKED_WHEEL_ANIMATION = true;
    public static final long POINT_TWO_REVEAL_DELAY_MS = 400;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static final void OnboardingCompletedNoticeComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        ?? r7;
        gp0 gp0Var2;
        Function0<Unit> function02 = function0;
        function02.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-990529079);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = i | (gp0Var3.m11832f(av3Var2) ? 4 : 2);
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11836h(function02) ? 32 : 16;
        }
        if (gp0Var3.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            Object m11815Q = gp0Var3.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = ls2.m16219a(0.0f);
                gp0Var3.m11851o0(m11815Q);
            }
            C0054a c0054a = (C0054a) m11815Q;
            Object m11815Q2 = gp0Var3.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var3.m11851o0(m11815Q2);
            }
            uy3 uy3Var = (uy3) m11815Q2;
            Object m11815Q3 = gp0Var3.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new tg4(0);
                gp0Var3.m11851o0(m11815Q3);
            }
            zx3 zx3Var = (zx3) m11815Q3;
            Unit unit = Unit.f27308a;
            boolean m11836h = gp0Var3.m11836h(c0054a);
            Object m11815Q4 = gp0Var3.m11815Q();
            if (m11836h || m11815Q4 == tf6Var) {
                m11815Q4 = new C2109x27fed1e9(c0054a, uy3Var, null);
                gp0Var3.m11851o0(m11815Q4);
            }
            tj1.m19490d(gp0Var3, unit, (Function2) m11815Q4);
            C2317fi c2317fi = new C2317fi();
            c2317fi.m10549c("1. You ");
            b22 b22Var = b22.f7395O;
            int m10554h = c2317fi.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            try {
                c2317fi.m10549c("won't see");
                c2317fi.m10551e(m10554h);
                c2317fi.m10549c(" the Flow Bubble right away");
                C2443hi m10555i = c2317fi.m10555i();
                C2317fi c2317fi2 = new C2317fi();
                c2317fi2.m10549c("2. It'll appear when your text box is ");
                int m10554h2 = c2317fi2.m10554h(new ir5(0L, 0L, b22Var, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
                try {
                    c2317fi2.m10549c("active");
                    c2317fi2.m10551e(m10554h2);
                    C2443hi m10555i2 = c2317fi2.m10555i();
                    FillElement fillElement = AbstractC0119b.f2069c;
                    av3 then = av3Var3.then(fillElement);
                    v10 v10Var = g26.f18716v;
                    av3 av3Var4 = av3Var3;
                    qn3 m20769d = x40.m20769d(v10Var, false);
                    int hashCode = Long.hashCode(gp0Var3.f19555T);
                    gj4 m11844l = gp0Var3.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var3, then);
                    vo0.f40536a.getClass();
                    Function0 function03 = C0370d.f4407b;
                    gp0Var3.m11839i0();
                    if (gp0Var3.f19554S) {
                        gp0Var3.m11842k(function03);
                    } else {
                        gp0Var3.m11857r0();
                    }
                    Function2 function2 = C0370d.f4412g;
                    ha4.m12129z(gp0Var3, m20769d, function2);
                    Function2 function22 = C0370d.f4411f;
                    ha4.m12129z(gp0Var3, m11844l, function22);
                    Integer valueOf = Integer.valueOf(hashCode);
                    Function2 function23 = C0370d.f4415j;
                    ha4.m12122s(gp0Var3, valueOf, function23);
                    Function1 function1 = C0370d.f4416k;
                    ha4.m12126w(gp0Var3, function1);
                    Function2 function24 = C0370d.f4409d;
                    ha4.m12129z(gp0Var3, m1010d, function24);
                    DpSize dpSize = DpSize.INSTANCE;
                    int i5 = i3;
                    av3 m18209S = qa7.m18209S(fillElement, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var3, 0);
                    int hashCode2 = Long.hashCode(gp0Var3.f19555T);
                    gj4 m11844l2 = gp0Var3.m11844l();
                    av3 m1010d2 = AbstractC0308b.m1010d(gp0Var3, m18209S);
                    gp0Var3.m11839i0();
                    if (gp0Var3.f19554S) {
                        gp0Var3.m11842k(function03);
                    } else {
                        gp0Var3.m11857r0();
                    }
                    ha4.m12129z(gp0Var3, m17638a, function2);
                    ha4.m12129z(gp0Var3, m11844l2, function22);
                    db0.m9173w(hashCode2, gp0Var3, function23, gp0Var3, function1);
                    ha4.m12129z(gp0Var3, m1010d2, function24);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                    h76.m12055d("You're all set!", null, ColorKt.getNeutral800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var3, 6, 0, 131066);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                    h76.m12055d("Here's what to expect...", null, ColorKt.getNeutral800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var3, 6, 0, 131066);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                    h76.m12056e(m10555i, null, ColorKt.getNeutral800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, TypeKt.getTranscriptBodyStyle(), gp0Var3, 0, 0, 262138);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                    h76.m12056e(m10555i2, zx6.m21732g(xu3Var, ((Number) c0054a.m394d()).floatValue()), ColorKt.getNeutral800(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, TypeKt.getTranscriptBodyStyle(), gp0Var3, 0, 0, 262136);
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                    av3 m21732g = zx6.m21732g(xu3Var, ((Number) c0054a.m394d()).floatValue());
                    qn3 m20769d2 = x40.m20769d(v10Var, false);
                    int hashCode3 = Long.hashCode(gp0Var3.f19555T);
                    gj4 m11844l3 = gp0Var3.m11844l();
                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var3, m21732g);
                    gp0Var3.m11839i0();
                    if (gp0Var3.f19554S) {
                        gp0Var3.m11842k(function03);
                    } else {
                        gp0Var3.m11857r0();
                    }
                    ha4.m12129z(gp0Var3, m20769d2, function2);
                    ha4.m12129z(gp0Var3, m11844l3, function22);
                    db0.m9173w(hashCode3, gp0Var3, function23, gp0Var3, function1);
                    ha4.m12129z(gp0Var3, m1010d3, function24);
                    av3 m17278w = nx3.m17278w(AbstractC0119b.m640s(xu3Var, 262.0f), f95.m10457b(6.0f));
                    mf4 m16963r = nf4.m16963r(C1966R.drawable.img_keyboard_with_textfield, gp0Var3, 0);
                    ku0.f29498a.getClass();
                    o40.m17399e(m16963r, "Keyboard with text field", m17278w, null, g26.f18701h0, 0.0f, null, gp0Var3, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
                    gp0 gp0Var4 = gp0Var3;
                    if (OnboardingCompletedNoticeComposable$lambda$2(uy3Var)) {
                        gp0Var4.m11831e0(-1862174040);
                        av3 m19688N = u26.m19688N(xu3Var, 200.0f, 4.0f);
                        qn3 m20769d3 = x40.m20769d(v10Var, false);
                        int hashCode4 = Long.hashCode(gp0Var4.f19555T);
                        gj4 m11844l4 = gp0Var4.m11844l();
                        av3 m1010d4 = AbstractC0308b.m1010d(gp0Var4, m19688N);
                        gp0Var4.m11839i0();
                        if (gp0Var4.f19554S) {
                            gp0Var4.m11842k(function03);
                        } else {
                            gp0Var4.m11857r0();
                        }
                        ha4.m12129z(gp0Var4, m20769d3, function2);
                        ha4.m12129z(gp0Var4, m11844l4, function22);
                        db0.m9173w(hashCode4, gp0Var4, function23, gp0Var4, function1);
                        ha4.m12129z(gp0Var4, m1010d4, function24);
                        gp0Var4.m11827c0(1141543371, Integer.valueOf(OnboardingCompletedNoticeComposable$lambda$5(zx3Var)));
                        Object m11815Q5 = gp0Var4.m11815Q();
                        Object obj = m11815Q5;
                        if (m11815Q5 == tf6Var) {
                            cd2 cd2Var = new cd2(18);
                            cd2Var.f8606e = zx3Var;
                            VarHandle.storeStoreFence();
                            gp0Var4.m11851o0(cd2Var);
                            obj = cd2Var;
                        }
                        SpokedWheelAnimationKt.m22728SpokedWheelAnimationKLGhzwk(null, 60.0f, 20.0f, 8.0f, 0L, (Function0) obj, gp0Var4, 224688, 1);
                        gp0 gp0Var5 = gp0Var4;
                        gp0Var5.m11854q(false);
                        r7 = 1;
                        gp0Var5.m11854q(true);
                        gp0Var5.m11854q(false);
                        gp0Var2 = gp0Var5;
                    } else {
                        r7 = 1;
                        gp0Var4.m11831e0(-1861356229);
                        gp0Var4.m11854q(false);
                        gp0Var2 = gp0Var4;
                    }
                    gp0Var2.m11854q(r7);
                    gp0Var2.m11854q(r7);
                    function02 = function0;
                    gp0 gp0Var6 = gp0Var2;
                    ButtonComponentsKt.OnboardingButton(ModifierExtensionKt.maxWidth360dp(b50.f7459a.mo85a(qa7.m18209S(xu3Var, 0.0f, dpSize.m22712getMediumD9Ej5fM(), r7), g26.f18681O)), false, "Finish", function02, gp0Var6, ((i5 << 6) & 7168) | 384, 2);
                    gp0Var6.m11854q(r7);
                    av3Var2 = av3Var4;
                    gp0Var = gp0Var6;
                } finally {
                }
            } finally {
            }
        } else {
            gp0Var3.m11820Y();
            gp0Var = gp0Var3;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(10);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function02;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedNoticeComposable$lambda$10$0$0$0$0$0(zx3 zx3Var) {
        OnboardingCompletedNoticeComposable$lambda$6(zx3Var, nextSpokedWheelCycle(OnboardingCompletedNoticeComposable$lambda$5(zx3Var), true));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedNoticeComposable$lambda$11(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingCompletedNoticeComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean OnboardingCompletedNoticeComposable$lambda$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OnboardingCompletedNoticeComposable$lambda$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final int OnboardingCompletedNoticeComposable$lambda$5(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void OnboardingCompletedNoticeComposable$lambda$6(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final void OnboardingCompletedNoticePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2063682721);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(16);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingCompletedNoticeComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(28);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingCompletedNoticePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingCompletedNoticePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final int nextSpokedWheelCycle(int i, boolean z) {
        return z ? i + 1 : i;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingEducateBubbleIntroComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.animation.core.C0054a;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.animation.SpokedWheelAnimationKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3775uz;
import p000.C3895y4;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.e34;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ir5;
import p000.ls2;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.o44;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.tj1;
import p000.v10;
import p000.v12;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wh3;
import p000.x02;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "OnboardingEducateBubbleIntroComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "OnboardingEducateBubbleIntroPreview", "(Lyo0;I)V", "", "GROW_ANIMATION_DURATION", "I", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingEducateBubbleIntroComposableKt {
    private static final int GROW_ANIMATION_DURATION = 700;

    public static final void OnboardingEducateBubbleIntroComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1785737463);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = i | (gp0Var2.m11832f(av3Var2) ? 4 : 2);
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            Object m11815Q = gp0Var2.m11815Q();
            Object obj = xo0.f42596a;
            if (m11815Q == obj) {
                m11815Q = ls2.m16219a(64.0f);
                gp0Var2.m11851o0(m11815Q);
            }
            C0054a c0054a = (C0054a) m11815Q;
            Unit unit = Unit.f27308a;
            boolean m11836h = gp0Var2.m11836h(c0054a);
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11836h || m11815Q2 == obj) {
                m11815Q2 = new C2110xf6ffff35(c0054a, null);
                gp0Var2.m11851o0(m11815Q2);
            }
            tj1.m19490d(gp0Var2, unit, (Function2) m11815Q2);
            C2317fi c2317fi = new C2317fi();
            c2317fi.m10549c("Use Wispr Flow in any app with the ");
            c2317fi.m10554h(new ir5(0L, 0L, b22.f7394N, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
            c2317fi.m10549c("Flow Bubble");
            c2317fi.m10550d();
            C2443hi m10555i = c2317fi.m10555i();
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(then, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var2, 48);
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
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 av3Var4 = av3Var3;
            h76.m12055d("How it works", AbstractC0119b.m626e(xu3Var, 1.0f), ColorKt.getM3Gray(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var2, 54, 0, 130040);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            h76.m12056e(m10555i, AbstractC0119b.m626e(xu3Var, 1.0f), ColorKt.getNeutral800(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, null, TypeKt.getLargeTextStyle(), gp0Var2, 48, 0, 261112);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            nf4.m16947b(gp0Var2, columnScopeInstance.m621c(xu3Var, 1.0f, true));
            av3 m636o = AbstractC0119b.m636o(xu3Var, 190.0f);
            v10 v10Var = g26.f18678L;
            qn3 m20769d = x40.m20769d(v10Var, false);
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m636o);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m20769d, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            av3 m17272q = nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(xu3Var, ((Number) c0054a.m394d()).floatValue()), f95.m10457b(10.0f)), ColorKt.getPrimary300(), np3.f32564O);
            qn3 m20769d2 = x40.m20769d(v10Var, false);
            int hashCode3 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l3 = gp0Var2.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var2, m17272q);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function02);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m20769d2, function2);
            ha4.m12129z(gp0Var2, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var2, function23, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d3, function24);
            o40.m17399e(nf4.m16963r(C1966R.drawable.ic_bar_wispr, gp0Var2, 0), "Flow Bubble", AbstractC0119b.m636o(xu3Var, ((Number) c0054a.m394d()).floatValue() / 2.0f), null, null, 0.0f, null, gp0Var2, 56, 120);
            gp0Var2.m11854q(true);
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == obj) {
                m11815Q3 = new e34(17);
                gp0Var2.m11851o0(m11815Q3);
            }
            SpokedWheelAnimationKt.m22728SpokedWheelAnimationKLGhzwk(null, 190.0f, 82.0f, 15.0f, 701L, (Function0) m11815Q3, gp0Var2, 200112, 1);
            gp0Var = gp0Var2;
            gp0Var.m11854q(true);
            nf4.m16947b(gp0Var, columnScopeInstance.m621c(xu3Var, 3.0f, true));
            ButtonComponentsKt.OnboardingButton(null, false, "Next", function0, gp0Var, ((i3 << 6) & 7168) | 384, 3);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(11);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingEducateBubbleIntroComposable$lambda$4(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingEducateBubbleIntroComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void OnboardingEducateBubbleIntroPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-217689075);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(18);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingEducateBubbleIntroComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(29);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingEducateBubbleIntroPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingEducateBubbleIntroPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingEducateVisibilityComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.C3223k5;
import p000.C3895y4;
import p000.av3;
import p000.b50;
import p000.db0;
import p000.e34;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.ku0;
import p000.l74;
import p000.mf4;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.qa7;
import p000.qn3;
import p000.t05;
import p000.u26;
import p000.v10;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "OnboardingEducateVisibilityComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "OnboardingEducateVisibilityCard", "(Lav3;Lyo0;II)V", "OnboardingEducateVisibilityPreview", "(Lyo0;I)V", "", "visibilityCardHeadlineText", "Ljava/lang/String;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingEducateVisibilityComposableKt {
    private static final String visibilityCardHeadlineText = "Wispr Flow turns your voice into\nperfectly formatted text in every app";

    private static final void OnboardingEducateVisibilityCard(av3 av3Var, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1856345394);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = i | (gp0Var.m11832f(av3Var2) ? 4 : 2);
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 3) != 2)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var4 = i4 != 0 ? xu3Var : av3Var2;
            av3 m626e = AbstractC0119b.m626e(av3Var4, 1.0f);
            v10 v10Var = g26.f18716v;
            qn3 m20769d = x40.m20769d(v10Var, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m626e);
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
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            av3 m19702f = u26.m19702f(AbstractC0119b.m626e(av3Var4, 0.9f), 0.6666667f, false);
            v10 v10Var2 = g26.f18718w;
            b50 b50Var = b50.f7459a;
            av3 mo85a = b50Var.mo85a(m19702f, v10Var2);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m17272q = nx3.m17272q(nx3.m17278w(mo85a, f95.m10457b(dpSize.m22712getMediumD9Ej5fM())), ColorKt.getDawn(), np3.f32564O);
            qn3 m20769d2 = x40.m20769d(v10Var, false);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m17272q);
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
            av3 mo85a2 = b50Var.mo85a(AbstractC0119b.m626e(xu3Var, 1.0f), g26.f18681O);
            mf4 m16963r = nf4.m16963r(C1966R.drawable.bg_onboarding_visibility_swash, gp0Var, 0);
            ku0.f29498a.getClass();
            o40.m17399e(m16963r, null, mo85a2, null, g26.f18698e0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
            av3Var3 = av3Var4;
            h76.m12055d(visibilityCardHeadlineText, qa7.m18207Q(xu3Var, dpSize.m22710getLargeD9Ej5fM()), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var, 6, 0, 131068);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3223k5 c3223k5 = new C3223k5(4);
            c3223k5.f26662e = av3Var3;
            c3223k5.f26663i = i;
            c3223k5.f26664v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3223k5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingEducateVisibilityCard$lambda$1(av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingEducateVisibilityCard(av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final void OnboardingEducateVisibilityComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        av3 av3Var3;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(874691873);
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
            av3 av3Var4 = i4 != 0 ? xu3Var : av3Var2;
            av3 then = av3Var4.then(AbstractC0119b.f2069c);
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
            v10 v10Var = g26.f18718w;
            b50 b50Var = b50.f7459a;
            av3 mo85a = b50Var.mo85a(xu3Var, v10Var);
            DpSize dpSize = DpSize.INSTANCE;
            OnboardingEducateVisibilityCard(ModifierExtensionKt.maxWidth360dp(qa7.m18211U(mo85a, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 0.0f, 13)), gp0Var, 0, 0);
            av3Var3 = av3Var4;
            ButtonComponentsKt.OnboardingButton(ModifierExtensionKt.maxWidth360dp(b50Var.mo85a(qa7.m18211U(xu3Var, 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7), g26.f18681O)), false, "Next", function0, gp0Var, ((i3 << 6) & 7168) | 384, 2);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(12);
            c3895y4.f42990i = av3Var3;
            c3895y4.f42989e = function0;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingEducateVisibilityComposable$lambda$1(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingEducateVisibilityComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void OnboardingEducateVisibilityPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1979645153);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(19);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingEducateVisibilityComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(i2);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingEducateVisibilityPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingEducateVisibilityPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingLanguageSetupComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.DpSize;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.composable.LanguageSelectorComposableKt;
import com.wispr.p010ui.onboarding.interactor.LanguageStepSubmission;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.view.TopBarBackNavIconKt;
import com.wispr.shared.analytics.AnalyticsEvent;
import com.wispr.shared.language.Language;
import com.wispr.shared.language.LanguageSuggestions;
import com.wispr.shared.language.LanguageToggleKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3245a;
import kotlin.collections.C3246b;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2243dh;
import p000.C2280ei;
import p000.C2428h3;
import p000.C2443hi;
import p000.C2459hy;
import p000.C3203jn;
import p000.C3225k7;
import p000.C3385l5;
import p000.C3387l7;
import p000.C3684sn;
import p000.C3829we;
import p000.a50;
import p000.av3;
import p000.b44;
import p000.bo0;
import p000.d04;
import p000.db0;
import p000.e34;
import p000.ec4;
import p000.ec5;
import p000.fc5;
import p000.g26;
import p000.gc5;
import p000.gj4;
import p000.gp0;
import p000.gy3;
import p000.ha4;
import p000.i13;
import p000.io0;
import p000.l74;
import p000.ok0;
import p000.ol0;
import p000.p74;
import p000.q74;
import p000.qa4;
import p000.qa7;
import p000.ql0;
import p000.rl0;
import p000.t05;
import p000.tf6;
import p000.tg4;
import p000.tj1;
import p000.u26;
import p000.ug4;
import p000.uy3;
import p000.v52;
import p000.vd3;
import p000.vo0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.yh3;
import p000.yo0;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0081\u0001\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062(\b\u0002\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u000f\u0010\u001d\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001d\u0010\u001a\u001a\u000f\u0010\u001e\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001e\u0010\u001a\u001a\u000f\u0010\u001f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001f\u0010\u001a¨\u0006%²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "Lcom/wispr/shared/language/Language;", "allLanguages", "initialSelectedLanguages", "", "showSuggestions", "Lkotlin/Function4;", "Lcom/wispr/shared/analytics/AnalyticsEvent$LanguageAnalyticsEvent$Source;", "", "", "onLanguageSelectionChanged", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/interactor/LanguageStepSubmission;", "onNextButtonClick", "OnboardingLanguageSetupComposable", "(Lav3;Ljava/util/List;Ljava/util/List;ZLv52;Lkotlin/jvm/functions/Function1;Lyo0;II)V", "Lec5;", "languageListSaver", "(Ljava/util/List;)Lec5;", "getDefaultLanguagesFromLocale", "(Lyo0;I)Ljava/util/List;", "getDeviceRegionFromLocale", "(Lyo0;I)Ljava/lang/String;", "OnboardingLanguageSetupPreview", "(Lyo0;I)V", "OnboardingLanguageSetupSuggestionsIndiaPreview", "OnboardingLanguageSetupSuggestionsHindiSelectedPreview", "OnboardingLanguageSetupSuggestionsWidestPreview", "OnboardingLanguageSetupSuggestionsEmptySelectionPreview", "OnboardingLanguageSetupSuggestionsDeviceSizesPreview", "", "suggestionAddedCount", "shownSuggestionCodes", "", "lastClickTime", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingLanguageSetupComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:123:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OnboardingLanguageSetupComposable(av3 av3Var, List<Language> list, List<Language> list2, boolean z, v52 v52Var, Function1<? super LanguageStepSubmission, Unit> function1, yo0 yo0Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        v52 v52Var2;
        List<Language> list3;
        List<Language> list4;
        av3 av3Var2;
        gp0 gp0Var;
        t05 m11860u;
        List<Language> list5;
        boolean z3;
        av3 av3Var3;
        int i5;
        v52 v52Var3;
        uy3 uy3Var;
        String m20884w;
        String str;
        Object obj;
        int i6;
        int i7;
        int i8;
        List<Language> list6 = list;
        List<Language> list7 = list2;
        function1.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1288322290);
        int i9 = i2 & 1;
        int i10 = 4;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var2.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? gp0Var2.m11832f(list6) : gp0Var2.m11836h(list6)) {
                    i8 = 32;
                    i3 |= i8;
                }
            }
            i8 = 16;
            i3 |= i8;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                if ((i & 512) == 0 ? gp0Var2.m11832f(list7) : gp0Var2.m11836h(list7)) {
                    i7 = 256;
                    i3 |= i7;
                }
            }
            i7 = 128;
            i3 |= i7;
        }
        int i11 = i2 & 8;
        if (i11 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z2 = z;
            i3 |= gp0Var2.m11834g(z2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                v52Var2 = v52Var;
                i3 |= gp0Var2.m11836h(v52Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                if ((i & 196608) == 0) {
                    i3 |= gp0Var2.m11836h(function1) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                }
                if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
                    gp0Var2.m11823a0();
                    int i12 = i & 1;
                    xu3 xu3Var = xu3.f42743d;
                    Object obj2 = xo0.f42596a;
                    if (i12 == 0 || gp0Var2.m11801C()) {
                        av3 av3Var4 = i9 != 0 ? xu3Var : av3Var;
                        if ((i2 & 2) != 0) {
                            list6 = Language.INSTANCE.getAllLanguages();
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            list7 = getDefaultLanguagesFromLocale(gp0Var2, 0);
                            i3 &= -897;
                        }
                        if (i11 != 0) {
                            z2 = false;
                        }
                        if (i4 != 0) {
                            Object m11815Q = gp0Var2.m11815Q();
                            if (m11815Q == obj2) {
                                m11815Q = new bo0(i10);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            v52 v52Var4 = (v52) m11815Q;
                            list5 = list7;
                            v52Var2 = v52Var4;
                        } else {
                            list5 = list7;
                        }
                        z3 = z2;
                        list4 = list6;
                        av3Var3 = av3Var4;
                        i5 = i3;
                    } else {
                        gp0Var2.m11820Y();
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        list5 = list7;
                        z3 = z2;
                        list4 = list6;
                        i5 = i3;
                        av3Var3 = av3Var;
                    }
                    gp0Var2.m11856r();
                    Object m11815Q2 = gp0Var2.m11815Q();
                    if (m11815Q2 == obj2) {
                        m11815Q2 = AbstractC0302h.m985g(Boolean.FALSE);
                        gp0Var2.m11851o0(m11815Q2);
                    }
                    uy3 uy3Var2 = (uy3) m11815Q2;
                    Object[] objArr = new Object[0];
                    ec5 languageListSaver = languageListSaver(list4);
                    boolean z4 = (((i5 & 896) ^ 384) > 256 && gp0Var2.m11836h(list5)) || (i5 & 384) == 256;
                    Object m11815Q3 = gp0Var2.m11815Q();
                    boolean z5 = z4;
                    int i13 = 6;
                    Object obj3 = m11815Q3;
                    if (z5 || m11815Q3 == obj2) {
                        C3225k7 c3225k7 = new C3225k7(i13);
                        c3225k7.f26741e = list5;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c3225k7);
                        obj3 = c3225k7;
                    }
                    Object[] copyOf = Arrays.copyOf(objArr, 0);
                    languageListSaver.getClass();
                    C3829we c3829we = new C3829we(19);
                    c3829we.f41383e = languageListSaver;
                    VarHandle.storeStoreFence();
                    b44 b44Var = new b44(11);
                    b44Var.f7449e = languageListSaver;
                    VarHandle.storeStoreFence();
                    List<Language> list8 = list5;
                    uy3 uy3Var3 = (uy3) qa4.m18189t(copyOf, fc5.m10490a(c3829we, b44Var), null, (Function0) obj3, gp0Var2, 384, 0);
                    Object[] objArr2 = new Object[0];
                    Object m11815Q4 = gp0Var2.m11815Q();
                    if (m11815Q4 == obj2) {
                        m11815Q4 = new e34(20);
                        gp0Var2.m11851o0(m11815Q4);
                    }
                    zx3 zx3Var = (zx3) qa4.m18191v(objArr2, (Function0) m11815Q4, gp0Var2);
                    Object[] objArr3 = new Object[0];
                    Object m11815Q5 = gp0Var2.m11815Q();
                    if (m11815Q5 == obj2) {
                        m11815Q5 = new e34(21);
                        gp0Var2.m11851o0(m11815Q5);
                    }
                    uy3 uy3Var4 = (uy3) qa4.m18191v(objArr3, (Function0) m11815Q5, gp0Var2);
                    boolean isEmpty = list8.isEmpty();
                    Object m11815Q6 = gp0Var2.m11815Q();
                    if (m11815Q6 == obj2) {
                        v52Var3 = v52Var2;
                        m11815Q6 = new ug4(0L);
                        gp0Var2.m11851o0(m11815Q6);
                    } else {
                        v52Var3 = v52Var2;
                    }
                    gy3 gy3Var = (gy3) m11815Q6;
                    String deviceRegionFromLocale = getDeviceRegionFromLocale(gp0Var2, 0);
                    boolean m11832f = ((i5 & 7168) == 2048) | gp0Var2.m11832f(deviceRegionFromLocale) | gp0Var2.m11832f((List) uy3Var3.getValue());
                    Object m11815Q7 = gp0Var2.m11815Q();
                    if (m11832f || m11815Q7 == obj2) {
                        m11815Q7 = z3 ? LanguageSuggestions.INSTANCE.forRegion(deviceRegionFromLocale, (List) uy3Var3.getValue()) : EmptyList.f27311d;
                        gp0Var2.m11851o0(m11815Q7);
                    }
                    List list9 = (List) m11815Q7;
                    Object value = uy3Var2.getValue();
                    boolean m11836h = gp0Var2.m11836h(list9) | gp0Var2.m11832f(uy3Var4);
                    Object m11815Q8 = gp0Var2.m11815Q();
                    if (m11836h || m11815Q8 == obj2) {
                        uy3Var = uy3Var2;
                        m11815Q8 = new C2111xa1b3b0ae(uy3Var, list9, uy3Var4, null);
                        gp0Var2.m11851o0(m11815Q8);
                    } else {
                        uy3Var = uy3Var2;
                    }
                    tj1.m19492f(list9, value, (Function2) m11815Q8, gp0Var2);
                    if (isEmpty || ((Collection) uy3Var3.getValue()).isEmpty()) {
                        gp0Var2.m11831e0(583254585);
                        m20884w = xe4.m20884w(gp0Var2, C1966R.string.language_selector_onboarding_description_empty);
                        gp0Var2.m11854q(false);
                    } else {
                        gp0Var2.m11831e0(583168095);
                        m20884w = xe4.m20884w(gp0Var2, C1966R.string.language_selector_onboarding_description);
                        gp0Var2.m11854q(false);
                    }
                    boolean booleanValue = ((Boolean) uy3Var.getValue()).booleanValue();
                    Object m11815Q9 = gp0Var2.m11815Q();
                    if (m11815Q9 == obj2) {
                        str = m20884w;
                        q74 q74Var = new q74(2);
                        q74Var.f35274e = uy3Var;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(q74Var);
                        obj = q74Var;
                    } else {
                        str = m20884w;
                        obj = m11815Q9;
                    }
                    u26.m19698a(booleanValue, 48, (Function0) obj, gp0Var2, 0);
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 6);
                    int hashCode = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l = gp0Var2.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var2, av3Var3);
                    vo0.f40536a.getClass();
                    Function0 function0 = C0370d.f4407b;
                    gp0Var2.m11839i0();
                    av3 av3Var5 = av3Var3;
                    if (gp0Var2.f19554S) {
                        gp0Var2.m11842k(function0);
                    } else {
                        gp0Var2.m11857r0();
                    }
                    ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
                    ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                    ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                    ha4.m12126w(gp0Var2, C0370d.f4416k);
                    ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                    if (((Boolean) uy3Var.getValue()).booleanValue()) {
                        gp0Var2.m11831e0(380394250);
                        long OnboardingLanguageSetupComposable$lambda$10 = OnboardingLanguageSetupComposable$lambda$10(gy3Var);
                        Object m11815Q10 = gp0Var2.m11815Q();
                        Object obj4 = m11815Q10;
                        if (m11815Q10 == obj2) {
                            vd3 vd3Var = new vd3(6);
                            vd3Var.f40300i = uy3Var;
                            vd3Var.f40299e = gy3Var;
                            VarHandle.storeStoreFence();
                            gp0Var2.m11851o0(vd3Var);
                            obj4 = vd3Var;
                        }
                        TopBarBackNavIconKt.TopBarBackNavIcon(OnboardingLanguageSetupComposable$lambda$10, (Function1) obj4, gp0Var2, 48);
                        i6 = 0;
                        gp0Var2.m11854q(false);
                    } else {
                        i6 = 0;
                        gp0Var2.m11831e0(380574918);
                        gp0Var2.m11854q(false);
                    }
                    av3 m621c = ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true);
                    StringBuilder sb = new StringBuilder(16);
                    ArrayList m11493o = AbstractC2387g.m11493o();
                    new ArrayList();
                    sb.append(xe4.m20884w(gp0Var2, ((Boolean) uy3Var.getValue()).booleanValue() ? C1966R.string.language_selector_edit_title : C1966R.string.language_selector_onboarding_title));
                    String sb2 = sb.toString();
                    ArrayList arrayList = new ArrayList(m11493o.size());
                    int size = m11493o.size();
                    for (int i14 = i6; i14 < size; i14 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i14), arrayList, i14, 1)) {
                    }
                    C2443hi c2443hi = new C2443hi(sb2, arrayList);
                    StringBuilder sb3 = new StringBuilder(16);
                    ArrayList m11493o2 = AbstractC2387g.m11493o();
                    new ArrayList();
                    sb3.append(((Boolean) uy3Var.getValue()).booleanValue() ? "" : str);
                    String sb4 = sb3.toString();
                    ArrayList arrayList2 = new ArrayList(m11493o2.size());
                    int size2 = m11493o2.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        i15 = AbstractC2387g.m11479a(sb3, (C2280ei) m11493o2.get(i15), arrayList2, i15, 1);
                        m621c = m621c;
                    }
                    av3 av3Var6 = m621c;
                    C2443hi c2443hi2 = new C2443hi(sb4, arrayList2);
                    p74 p74Var = new p74();
                    p74Var.f34366d = list4;
                    p74Var.f34367e = uy3Var3;
                    p74Var.f34368i = uy3Var;
                    v52 v52Var5 = v52Var3;
                    p74Var.f34369v = v52Var5;
                    p74Var.f34370w = deviceRegionFromLocale;
                    p74Var.f34362A = list9;
                    p74Var.f34363B = zx3Var;
                    p74Var.f34364L = function1;
                    p74Var.f34365M = uy3Var4;
                    VarHandle.storeStoreFence();
                    OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(av3Var6, c2443hi, c2443hi2, null, false, null, null, false, i13.m12497E(679811987, p74Var, gp0Var2), null, ComposableSingletons$OnboardingLanguageSetupComposableKt.INSTANCE.m22856getLambda$1300925020$ui(), gp0Var2, 113246208, 6, 632);
                    gp0 gp0Var3 = gp0Var2;
                    gp0Var3.m11854q(true);
                    v52Var2 = v52Var5;
                    z2 = z3;
                    list3 = list8;
                    av3Var2 = av3Var5;
                    gp0Var = gp0Var3;
                } else {
                    gp0Var2.m11820Y();
                    list3 = list7;
                    list4 = list6;
                    av3Var2 = av3Var;
                    gp0Var = gp0Var2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2428h3 c2428h3 = new C2428h3(2);
                    c2428h3.f20098i = av3Var2;
                    c2428h3.f20094L = list4;
                    c2428h3.f20097e = list3;
                    c2428h3.f20099v = z2;
                    c2428h3.f20095M = v52Var2;
                    c2428h3.f20100w = function1;
                    c2428h3.f20092A = i;
                    c2428h3.f20093B = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2428h3;
                    return;
                }
                return;
            }
            v52Var2 = v52Var;
            if ((i & 196608) == 0) {
            }
            if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z2 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        v52Var2 = v52Var;
        if ((i & 196608) == 0) {
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 74899) != 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$0$0(Language language, boolean z, AnalyticsEvent.LanguageAnalyticsEvent.Source source, String str) {
        language.getClass();
        source.getClass();
        return Unit.f27308a;
    }

    private static final long OnboardingLanguageSetupComposable$lambda$10(gy3 gy3Var) {
        return ((ug4) gy3Var).m19809k();
    }

    private static final void OnboardingLanguageSetupComposable$lambda$11(gy3 gy3Var, long j) {
        ((ug4) gy3Var).m19810l(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$14$0(uy3 uy3Var) {
        uy3Var.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$0$0(uy3 uy3Var, gy3 gy3Var, long j) {
        OnboardingLanguageSetupComposable$lambda$11(gy3Var, j);
        uy3Var.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0046, code lost:
    
        if (r8 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3(List list, uy3 uy3Var, uy3 uy3Var2, v52 v52Var, String str, List list2, zx3 zx3Var, Function1 function1, uy3 uy3Var3, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        int i3 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            List list3 = (List) uy3Var.getValue();
            boolean booleanValue = ((Boolean) uy3Var2.getValue()).booleanValue();
            boolean m11832f = gp0Var.m11832f(uy3Var) | gp0Var.m11832f(v52Var) | gp0Var.m11832f(str);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3385l5 c3385l5 = new C3385l5(25);
            c3385l5.f29831i = uy3Var;
            c3385l5.f29830e = v52Var;
            c3385l5.f29832v = str;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3385l5);
            obj = c3385l5;
            C3684sn c3684sn = new C3684sn(i2);
            c3684sn.f37719i = list2;
            c3684sn.f37720v = v52Var;
            c3684sn.f37718e = uy3Var;
            c3684sn.f37721w = zx3Var;
            c3684sn.f37716A = str;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(1154247277, c3684sn, gp0Var);
            C3684sn c3684sn2 = new C3684sn(i3);
            c3684sn2.f37718e = uy3Var;
            c3684sn2.f37716A = function1;
            c3684sn2.f37719i = uy3Var3;
            c3684sn2.f37720v = zx3Var;
            c3684sn2.f37721w = uy3Var2;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(564859301, c3684sn2, gp0Var);
            C2459hy c2459hy = new C2459hy(i2);
            c2459hy.f20980e = uy3Var2;
            VarHandle.storeStoreFence();
            LanguageSelectorComposableKt.m22827LanguageSelectorComposableeKw1uXw(null, list, list3, booleanValue, (Function1) obj, m12497E, m12497E2, i13.m12497E(-2064234300, c2459hy, gp0Var), OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), gp0Var, 14352384, 1);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$0$0(uy3 uy3Var, v52 v52Var, String str, Language language) {
        language.getClass();
        boolean z = !((List) uy3Var.getValue()).contains(language);
        uy3Var.setValue(LanguageToggleKt.toggleLanguage((List) uy3Var.getValue(), language));
        v52Var.invoke(language, Boolean.valueOf(z), AnalyticsEvent.LanguageAnalyticsEvent.Source.ONBOARDING, str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r12 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$1(List list, v52 v52Var, uy3 uy3Var, zx3 zx3Var, String str, rl0 rl0Var, yo0 yo0Var, int i) {
        Object obj;
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            boolean m11832f = gp0Var.m11832f(uy3Var) | gp0Var.m11832f(zx3Var) | gp0Var.m11832f(v52Var) | gp0Var.m11832f(str);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C2243dh c2243dh = new C2243dh(8);
            c2243dh.f16050e = uy3Var;
            c2243dh.f16051i = v52Var;
            c2243dh.f16052v = str;
            c2243dh.f16053w = zx3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2243dh);
            obj = c2243dh;
            LanguageSuggestionsSectionKt.LanguageSuggestionsSection(list, (Function1) obj, null, gp0Var, 0, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$1$0$0(uy3 uy3Var, v52 v52Var, String str, zx3 zx3Var, Language language) {
        language.getClass();
        if (!((List) uy3Var.getValue()).contains(language)) {
            uy3Var.setValue(LanguageToggleKt.selectLanguage((List) uy3Var.getValue(), language));
            OnboardingLanguageSetupComposable$lambda$5(zx3Var, OnboardingLanguageSetupComposable$lambda$4(zx3Var) + 1);
            v52Var.invoke(language, Boolean.TRUE, AnalyticsEvent.LanguageAnalyticsEvent.Source.ONBOARDING_SUGGESTION, str);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0100, code lost:
    
        if (r8 == r14) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$2(uy3 uy3Var, Function1 function1, uy3 uy3Var2, zx3 zx3Var, uy3 uy3Var3, a50 a50Var, yo0 yo0Var, int i) {
        Object obj;
        a50Var.getClass();
        int i2 = 0;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41612d, g26.f18687U, gp0Var, 54);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m626e);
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
            av3 m626e2 = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(qa7.m18209S(m626e2, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.language_selector_add_more);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj2 = m11815Q;
            if (m11815Q == tf6Var) {
                q74 q74Var = new q74(i2);
                q74Var.f35274e = uy3Var3;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(q74Var);
                obj2 = q74Var;
            }
            ButtonComponentsKt.OnboardingSecondaryButton(m18211U, false, m20884w, (Function0) obj2, gp0Var, 3072, 2);
            av3 m18209S = qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.language_selector_next);
            boolean z = !((Collection) uy3Var.getValue()).isEmpty();
            boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11832f(uy3Var) | gp0Var.m11832f(uy3Var2) | gp0Var.m11832f(zx3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q2;
            }
            C3203jn c3203jn = new C3203jn(9);
            c3203jn.f25945w = function1;
            c3203jn.f25942e = uy3Var;
            c3203jn.f25944v = uy3Var2;
            c3203jn.f25943i = zx3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3203jn);
            obj = c3203jn;
            ButtonComponentsKt.OnboardingButton(m18209S, z, m20884w2, (Function0) obj, gp0Var, 0, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$2$0$0$0(uy3 uy3Var) {
        uy3Var.setValue(Boolean.TRUE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$2$0$1$0(Function1 function1, uy3 uy3Var, uy3 uy3Var2, zx3 zx3Var) {
        function1.invoke(new LanguageStepSubmission((List) uy3Var.getValue(), OnboardingLanguageSetupComposable$lambda$7(uy3Var2), OnboardingLanguageSetupComposable$lambda$4(zx3Var)));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$3(uy3 uy3Var, a50 a50Var, yo0 yo0Var, int i) {
        int i2;
        a50Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(a50Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            av3 m626e = AbstractC0119b.m626e(a50Var.mo85a(xu3.f42743d, g26.f18678L), 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(qa7.m18209S(m626e, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7);
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.language_selector_done);
            Object m11815Q = gp0Var.m11815Q();
            Object obj = m11815Q;
            if (m11815Q == xo0.f42596a) {
                q74 q74Var = new q74(i3);
                q74Var.f35274e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(q74Var);
                obj = q74Var;
            }
            ButtonComponentsKt.OnboardingButton(m18211U, false, m20884w, (Function0) obj, gp0Var, 3072, 2);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$15$3$3$0$0(uy3 uy3Var) {
        uy3Var.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupComposable$lambda$16(av3 av3Var, List list, List list2, boolean z, v52 v52Var, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingLanguageSetupComposable(av3Var, list, list2, z, v52Var, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zx3 OnboardingLanguageSetupComposable$lambda$3$0() {
        return new tg4(0);
    }

    private static final int OnboardingLanguageSetupComposable$lambda$4(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void OnboardingLanguageSetupComposable$lambda$5(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 OnboardingLanguageSetupComposable$lambda$6$0() {
        return AbstractC0302h.m985g(EmptyList.f27311d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> OnboardingLanguageSetupComposable$lambda$7(uy3 uy3Var) {
        return (List) uy3Var.getValue();
    }

    private static final void OnboardingLanguageSetupPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1817122527);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<Language> allLanguages = Language.INSTANCE.getAllLanguages();
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(25);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingLanguageSetupComposable(null, allLanguages, m14794c, false, null, (Function1) m11815Q, gp0Var, 196608, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(2);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupPreview$lambda$0$0(LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingLanguageSetupPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingLanguageSetupSuggestionsDeviceSizesPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1280917844);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List m14801j = C3246b.m14801j(new Language("en", "English"), new Language("de", "German"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(29);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingLanguageSetupComposable(null, null, m14801j, true, null, (Function1) m11815Q, gp0Var, 199680, 19);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(6);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsDeviceSizesPreview$lambda$0$0(LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsDeviceSizesPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingLanguageSetupSuggestionsDeviceSizesPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingLanguageSetupSuggestionsEmptySelectionPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-118958891);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            EmptyList emptyList = EmptyList.f27311d;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(26);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingLanguageSetupComposable(null, null, emptyList, true, null, (Function1) m11815Q, gp0Var, 200064, 19);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(3);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OnboardingLanguageSetupSuggestionsEmptySelectionPreview$lambda$0$0 */
    public static final Unit m7936x4d63ceff(LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsEmptySelectionPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingLanguageSetupSuggestionsEmptySelectionPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingLanguageSetupSuggestionsHindiSelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1751486813);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List m14801j = C3246b.m14801j(new Language("en", "English"), new Language("hi", "Hindi (हिन्दी)"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(24);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingLanguageSetupComposable(null, null, m14801j, true, null, (Function1) m11815Q, gp0Var, 199680, 19);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(i2);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OnboardingLanguageSetupSuggestionsHindiSelectedPreview$lambda$0$0 */
    public static final Unit m7937x4b29ff63(LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsHindiSelectedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingLanguageSetupSuggestionsHindiSelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingLanguageSetupSuggestionsIndiaPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2075063161);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(27);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingLanguageSetupComposable(null, null, m14794c, true, null, (Function1) m11815Q, gp0Var, 199680, 19);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(4);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsIndiaPreview$lambda$0$0(LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsIndiaPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingLanguageSetupSuggestionsIndiaPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingLanguageSetupSuggestionsWidestPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(353601226);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List m14794c = C3245a.m14794c(new Language("en", "English"));
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(28);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingLanguageSetupComposable(null, null, m14794c, true, null, (Function1) m11815Q, gp0Var, 199680, 19);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(5);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsWidestPreview$lambda$0$0(LanguageStepSubmission languageStepSubmission) {
        languageStepSubmission.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingLanguageSetupSuggestionsWidestPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingLanguageSetupSuggestionsWidestPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010c A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<Language> getDefaultLanguagesFromLocale(yo0 yo0Var, int i) {
        Language fromCode;
        Language fromCode2;
        int hashCode;
        yh3 m21262a = yh3.m21262a(((Configuration) ((gp0) yo0Var).m11840j(AbstractC0415g.f4836a)).getLocales().toLanguageTags());
        m21262a.getClass();
        ArrayList arrayList = new ArrayList();
        int size = m21262a.f43397a.f44467a.size();
        int i2 = 0;
        while (true) {
            String str = "en";
            if (i2 >= size) {
                break;
            }
            Locale m21265b = m21262a.m21265b(i2);
            if (m21265b != null) {
                String language = m21265b.getLanguage();
                String country = m21265b.getCountry();
                String script = m21265b.getScript();
                if (language != null) {
                    int hashCode2 = language.hashCode();
                    if (hashCode2 == 3201) {
                        str = "de";
                        if (language.equals("de")) {
                            if (Intrinsics.m14858c(country, "CH") || Intrinsics.m14858c(country, "LI")) {
                                str = "dech";
                            }
                            Language.Companion companion = Language.INSTANCE;
                            str.getClass();
                            fromCode2 = companion.fromCode(str);
                            if (fromCode2 != null) {
                            }
                        }
                    } else if (hashCode2 != 3241) {
                        if (hashCode2 == 3886) {
                            str = "zh";
                            if (language.equals("zh")) {
                                if (C3246b.m14801j("CN", "SG").contains(country) || Intrinsics.m14858c(script, "Hans")) {
                                    str = "zhcn";
                                }
                                Language.Companion companion2 = Language.INSTANCE;
                                str.getClass();
                                fromCode2 = companion2.fromCode(str);
                                if (fromCode2 != null && !arrayList.contains(fromCode2)) {
                                    arrayList.add(fromCode2);
                                }
                            }
                        }
                    } else if (language.equals("en")) {
                        if (country != null && ((hashCode = country.hashCode()) == 2100 ? country.equals("AU") : hashCode == 2142 ? country.equals("CA") : !(hashCode == 2267 ? !country.equals("GB") : !(hashCode == 2332 ? country.equals("IE") : hashCode == 2508 ? country.equals("NZ") : hashCode == 2855 && country.equals("ZA"))))) {
                            str = "engb";
                        }
                        Language.Companion companion22 = Language.INSTANCE;
                        str.getClass();
                        fromCode2 = companion22.fromCode(str);
                        if (fromCode2 != null) {
                            arrayList.add(fromCode2);
                        }
                    }
                }
                str = language;
                Language.Companion companion222 = Language.INSTANCE;
                str.getClass();
                fromCode2 = companion222.fromCode(str);
                if (fromCode2 != null) {
                }
            }
            i2++;
        }
        if (arrayList.isEmpty() && (fromCode = Language.INSTANCE.fromCode("en")) != null) {
            arrayList.add(fromCode);
        }
        return arrayList;
    }

    public static final String getDeviceRegionFromLocale(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11831e0(-479890936);
        LocaleList locales = ((Configuration) gp0Var.m11840j(AbstractC0415g.f4836a)).getLocales();
        locales.getClass();
        if (locales.isEmpty()) {
            gp0Var.m11854q(false);
            return null;
        }
        String country = locales.get(0).getCountry();
        country.getClass();
        String str = StringsKt.m15169N(country) ? null : country;
        gp0Var.m11854q(false);
        return str;
    }

    private static final ec5 languageListSaver(List<Language> list) {
        io0 io0Var = new io0(28);
        C3387l7 c3387l7 = new C3387l7(3);
        c3387l7.f29909e = list;
        VarHandle.storeStoreFence();
        return fc5.m10490a(io0Var, c3387l7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List languageListSaver$lambda$0(gc5 gc5Var, List list) {
        gc5Var.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Language) it.next()).getCode());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List languageListSaver$lambda$1(List list, List list2) {
        Object obj;
        ArrayList m9170t = db0.m9170t(list2);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (Intrinsics.m14858c(((Language) obj).getCode(), str)) {
                    break;
                }
            }
            Language language = (Language) obj;
            if (language == null) {
                language = Language.INSTANCE.fromCode(str);
            }
            if (language != null) {
                m9170t.add(language);
            }
        }
        return m9170t;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingPrivacyNoticeComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2443hi;
import p000.C3707t6;
import p000.db0;
import p000.ec4;
import p000.gp0;
import p000.l74;
import p000.r74;
import p000.t05;
import p000.xo0;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/composable/UserPrivacyPreferences;", "", "onPrivacyNoticeAcknowledged", "OnboardingPrivacyNoticeComposable", "(Lkotlin/jvm/functions/Function1;Lyo0;I)V", "OnboardingPrivacyNoticePreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingPrivacyNoticeComposableKt {
    public static final void OnboardingPrivacyNoticeComposable(Function1<? super UserPrivacyPreferences, Unit> function1, yo0 yo0Var, int i) {
        Function1<? super UserPrivacyPreferences, Unit> function12;
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(953758717);
        int i2 = (i & 6) == 0 ? (gp0Var.m11836h(function1) ? 4 : 2) | i : i;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Your data is safe");
            ArrayList arrayList = new ArrayList(m11493o.size());
            for (int i3 = 0; i3 < m11493o.size(); i3 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i3), arrayList, i3, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "Choose how flow handles your voice and text");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            for (int i4 = 0; i4 < m11493o2.size(); i4 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i4), arrayList2, i4, 1)) {
            }
            function12 = function1;
            PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable(null, c2443hi, new C2443hi(m9164n2, arrayList2), null, function12, gp0Var, (i2 << 12) & 57344, 9);
        } else {
            function12 = function1;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(8);
            c3707t6.f38298i = function12;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingPrivacyNoticeComposable$lambda$2(Function1 function1, int i, yo0 yo0Var, int i2) {
        OnboardingPrivacyNoticeComposable(function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingPrivacyNoticePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1566993025);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new r74(i2);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingPrivacyNoticeComposable((Function1) m11815Q, gp0Var, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(7);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingPrivacyNoticePreview$lambda$0$0(UserPrivacyPreferences userPrivacyPreferences) {
        userPrivacyPreferences.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingPrivacyNoticePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingPrivacyNoticePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingStartedComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.C2431h6;
import p000.C2443hi;
import p000.C3498o4;
import p000.a36;
import p000.av3;
import p000.e34;
import p000.ec4;
import p000.g26;
import p000.gp0;
import p000.hf3;
import p000.i13;
import p000.l74;
import p000.t05;
import p000.t10;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aG\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14736d2 = {"Lav3;", "modifier", "Lhi;", "titleText", "La36;", "titleTextAlign", "", "ctaText", "Lkotlin/Function0;", "", "onButtonClick", "OnboardingStartedComposable-WIh9qBc", "(Lav3;Lhi;La36;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "OnboardingStartedComposable", "OnboardingStartedPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingStartedComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /* renamed from: OnboardingStartedComposable-WIh9qBc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22864OnboardingStartedComposableWIh9qBc(av3 av3Var, C2443hi c2443hi, a36 a36Var, String str, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        C2443hi c2443hi2;
        int i4;
        a36 a36Var2;
        int i5;
        String str2;
        a36 a36Var3;
        t05 m11860u;
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1174566093);
        int i6 = i2 & 1;
        int i7 = 2;
        if (i6 != 0) {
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
            c2443hi2 = c2443hi;
            i3 |= gp0Var.m11832f(c2443hi2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                a36Var2 = a36Var;
                i3 |= gp0Var.m11832f(a36Var2) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    str2 = str;
                    i3 |= gp0Var.m11832f(str2) ? 2048 : 1024;
                    if ((i & 24576) == 0) {
                        i3 |= gp0Var.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                    }
                    if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                        gp0Var.m11820Y();
                        a36Var3 = a36Var2;
                    } else {
                        av3 av3Var3 = i6 != 0 ? xu3.f42743d : av3Var2;
                        if (i8 != 0) {
                            c2443hi2 = new C2443hi("How it works");
                        }
                        a36Var3 = i4 != 0 ? null : a36Var2;
                        String str3 = i5 != 0 ? "Give it a try!" : str2;
                        av3 m624c = AbstractC0119b.m624c(av3Var3, 1.0f);
                        C2443hi c2443hi3 = c2443hi2;
                        t10 t10Var = g26.f18687U;
                        Integer valueOf = Integer.valueOf(C1966R.raw.vid_flow_appear);
                        Function2<yo0, Integer, Unit> lambda$629186006$ui = ComposableSingletons$OnboardingStartedComposableKt.INSTANCE.getLambda$629186006$ui();
                        hf3 hf3Var = new hf3(i7);
                        hf3Var.f20517i = str3;
                        hf3Var.f20516e = function0;
                        VarHandle.storeStoreFence();
                        C0303a m12497E = i13.m12497E(1636108695, hf3Var, gp0Var);
                        int i9 = (i3 & 112) | 906166656 | ((i3 << 12) & 3670016);
                        String str4 = str3;
                        OnboardingStepComposableKt.m22865OnboardingStepComposableUi509Ec(m624c, c2443hi3, "", valueOf, false, t10Var, a36Var3, false, lambda$629186006$ui, m12497E, gp0Var, i9, 144);
                        c2443hi2 = c2443hi3;
                        av3Var2 = av3Var3;
                        str2 = str4;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        C2431h6 c2431h6 = new C2431h6(3);
                        c2431h6.f20193B = av3Var2;
                        c2431h6.f20194L = c2443hi2;
                        c2431h6.f20197i = a36Var3;
                        c2431h6.f20198v = str2;
                        c2431h6.f20196e = function0;
                        c2431h6.f20199w = i;
                        c2431h6.f20192A = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = c2431h6;
                        return;
                    }
                    return;
                }
                str2 = str;
                if ((i & 24576) == 0) {
                }
                if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            a36Var2 = a36Var;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            str2 = str;
            if ((i & 24576) == 0) {
            }
            if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        c2443hi2 = c2443hi;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        a36Var2 = a36Var;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        str2 = str;
        if ((i & 24576) == 0) {
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) == 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r11 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit OnboardingStartedComposable_WIh9qBc$lambda$0(String str, Function0 function0, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C3498o4 c3498o4 = new C3498o4(13);
            c3498o4.f32947e = function0;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c3498o4);
            obj = c3498o4;
            ButtonComponentsKt.OnboardingButton(null, false, str, (Function0) obj, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStartedComposable_WIh9qBc$lambda$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStartedComposable_WIh9qBc$lambda$1(av3 av3Var, C2443hi c2443hi, a36 a36Var, String str, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        m22864OnboardingStartedComposableWIh9qBc(av3Var, c2443hi, a36Var, str, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void OnboardingStartedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2041341215);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new e34(29);
                gp0Var.m11851o0(m11815Q);
            }
            m22864OnboardingStartedComposableWIh9qBc(null, null, null, null, (Function0) m11815Q, gp0Var, 24576, 15);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(10);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStartedPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingStartedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingStartedFallbackComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.C1803R;
import com.wispr.p010ui.view.IconifiedInstructionParagraphKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p000.AbstractC3839wo;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.l74;
import p000.ol0;
import p000.ql0;
import p000.t05;
import p000.vo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, m14736d2 = {"", "OnboardingStartedFallbackComposable", "(Lyo0;I)V", "OnboardingStartedFallbackPreview", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingStartedFallbackComposableKt {
    public static final void OnboardingStartedFallbackComposable(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1991606086);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            IconifiedInstructionParagraphKt.IconifiedInstructionParagraph(null, C1803R.drawable.ic_tap, "Tap in any text field", "Flow appears automatically", null, 0, gp0Var, 3456, 49);
            IconifiedInstructionParagraphKt.IconifiedInstructionParagraph(null, C1803R.drawable.ic_mic_sm, "Press and hold to speak", "Say what you want to write", null, 0, gp0Var, 3456, 49);
            IconifiedInstructionParagraphKt.IconifiedInstructionParagraph(null, C1803R.drawable.ic_font, "Your speech becomes text", "Right where you're typing.\nIn any app.", null, 0, gp0Var, 3456, 49);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(11);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStartedFallbackComposable$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingStartedFallbackComposable(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingStartedFallbackPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(73245535);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            OnboardingStartedFallbackComposable(gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(12);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStartedFallbackPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        OnboardingStartedFallbackPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingStepComposableKt$VideoStepBody$3$1.java =====
package com.wispr.p010ui.onboarding.composable;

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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingStepComposableKt$VideoStepBody$3$1", m19201f = "OnboardingStepComposable.kt", m19202l = {237}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingStepComposableKt$VideoStepBody$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14447d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14448e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingStepComposableKt$VideoStepBody$3$1(uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14448e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingStepComposableKt$VideoStepBody$3$1(this.f14448e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingStepComposableKt$VideoStepBody$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14447d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14447d = 1;
            if (DelayKt.m15300b(150L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingStepComposableKt.VideoStepBody$lambda$2(this.f14448e, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingStepComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.animation.core.AbstractC0055b;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.RoundedBorderSquareKt;
import com.wispr.p010ui.view.VideoPlayerKt;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2441hg;
import p000.C2443hi;
import p000.C3460n5;
import p000.InterfaceC3862xa;
import p000.a36;
import p000.av3;
import p000.b22;
import p000.c86;
import p000.db0;
import p000.ec4;
import p000.f75;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.h92;
import p000.ha4;
import p000.i13;
import p000.l74;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.q41;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.sx2;
import p000.t05;
import p000.ti1;
import p000.tj1;
import p000.u26;
import p000.uy3;
import p000.vo0;
import p000.x40;
import p000.x74;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.y74;
import p000.yd5;
import p000.yo0;
import p000.z74;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a{\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0091\u0001\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\b2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001au\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00022\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001f\u001a\u00020\u00102\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\u0010H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010#\u001a\u00020\u0010H\u0003¢\u0006\u0004\b#\u0010\"\u001a\u000f\u0010$\u001a\u00020\u0010H\u0003¢\u0006\u0004\b$\u0010\"\u001a\u000f\u0010%\u001a\u00020\u0010H\u0003¢\u0006\u0004\b%\u0010\"\"\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*¨\u00060²\u0006\u000e\u0010-\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "", "description", "", "videoResId", "", "isEdgeToEdgeImage", "Lxa;", "horizontalAlignment", "La36;", "titleTextAlign", "contentScrollable", "Lkotlin/Function0;", "", "imgPlaceholderComposable", "content", "OnboardingStepComposable-Ui509Ec", "(Lav3;Lhi;Ljava/lang/String;Ljava/lang/Integer;ZLxa;La36;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lyo0;II)V", "OnboardingStepComposable", "mainContent", "videoFallbackContent", "bottomOverlayContent", "OnboardingStepComposable-kHXz5GE", "(Lav3;Lhi;Lhi;Ljava/lang/Integer;ZLxa;La36;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lyo0;III)V", "componentModifier", "OnboardingStepContent-SIJ1_Z0", "(Lav3;ZLxa;Lav3;Lhi;La36;Lhi;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lyo0;I)V", "OnboardingStepContent", "VideoStepBody", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lyo0;I)V", "OnboardingStepSmallPreview", "(Lyo0;I)V", "OnboardingStepPreview", "OnboardingStepFoldPreview", "OnboardingStepTabletPreview", "Lc86;", "descriptionBoldStyle", "Lc86;", "getDescriptionBoldStyle", "()Lc86;", "descriptionStyle", "getDescriptionStyle", "isVisible", "", "animatedAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingStepComposableKt {
    private static final c86 descriptionBoldStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral800(), 0, b22.f7394N, null, 0, 0, null, 16777210);
    private static final c86 descriptionStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral800(), 0, null, null, 0, 0, null, 16777214);

    /* JADX WARN: Removed duplicated region for block: B:106:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00bd  */
    /* renamed from: OnboardingStepComposable-Ui509Ec, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22865OnboardingStepComposableUi509Ec(av3 av3Var, C2443hi c2443hi, String str, Integer num, boolean z, InterfaceC3862xa interfaceC3862xa, a36 a36Var, boolean z2, Function2<? super yo0, ? super Integer, Unit> function2, Function2<? super yo0, ? super Integer, Unit> function22, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Integer num2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        C2443hi c2443hi2;
        int i9;
        InterfaceC3862xa interfaceC3862xa2;
        a36 a36Var2;
        boolean z4;
        Integer num3;
        boolean z5;
        t05 m11860u;
        c2443hi.getClass();
        str.getClass();
        function2.getClass();
        function22.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1255585996);
        int i10 = i2 & 1;
        if (i10 != 0) {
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
            i3 |= gp0Var.m11832f(c2443hi) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        int i11 = i2 & 8;
        if (i11 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            num2 = num;
            i3 |= gp0Var.m11832f(num2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z3 = z;
                i3 |= gp0Var.m11834g(z3) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    i3 |= gp0Var.m11832f(interfaceC3862xa) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= gp0Var.m11832f(a36Var) ? 1048576 : 524288;
                    }
                    i7 = i2 & 128;
                    if (i7 == 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i8 = i7;
                        i3 |= gp0Var.m11834g(z2) ? 8388608 : 4194304;
                        if ((i & 100663296) == 0) {
                            i3 |= gp0Var.m11836h(function2) ? 67108864 : 33554432;
                        }
                        if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                            i3 |= gp0Var.m11836h(function22) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                        }
                        if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) != 306783378)) {
                            av3 av3Var3 = i10 != 0 ? xu3.f42743d : av3Var2;
                            num3 = i11 != 0 ? null : num2;
                            z5 = i4 != 0 ? false : z3;
                            InterfaceC3862xa interfaceC3862xa3 = i5 != 0 ? g26.f18686T : interfaceC3862xa;
                            int i12 = i3;
                            a36Var2 = i6 != 0 ? null : a36Var;
                            z4 = i8 != 0 ? true : z2;
                            i9 = 0;
                            c2443hi2 = c2443hi;
                            m22866OnboardingStepComposablekHXz5GE(av3Var3, c2443hi2, new C2443hi(str), num3, z5, interfaceC3862xa3, a36Var2, z4, num3 == null ? function2 : null, num3 != null ? function2 : null, function22, gp0Var, 33553534 & i12, (i12 >> 27) & 14, 0);
                            InterfaceC3862xa interfaceC3862xa4 = interfaceC3862xa3;
                            av3Var2 = av3Var3;
                            interfaceC3862xa2 = interfaceC3862xa4;
                        } else {
                            c2443hi2 = c2443hi;
                            i9 = 0;
                            gp0Var.m11820Y();
                            interfaceC3862xa2 = interfaceC3862xa;
                            a36Var2 = a36Var;
                            z4 = z2;
                            num3 = num2;
                            z5 = z3;
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                            y74 y74Var = new y74(i9);
                            y74Var.f43117i = av3Var2;
                            y74Var.f43109L = c2443hi2;
                            y74Var.f43116e = str;
                            y74Var.f43110M = num3;
                            y74Var.f43118v = z5;
                            y74Var.f43111N = interfaceC3862xa2;
                            y74Var.f43112O = a36Var2;
                            y74Var.f43119w = z4;
                            y74Var.f43113P = function2;
                            y74Var.f43114Q = function22;
                            y74Var.f43107A = i;
                            y74Var.f43108B = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = y74Var;
                            return;
                        }
                        return;
                    }
                    i8 = i7;
                    if ((i & 100663296) == 0) {
                    }
                    if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                    }
                    if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) != 306783378)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                i7 = i2 & 128;
                if (i7 == 0) {
                }
                i8 = i7;
                if ((i & 100663296) == 0) {
                }
                if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                }
                if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) != 306783378)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            z3 = z;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            i7 = i2 & 128;
            if (i7 == 0) {
            }
            i8 = i7;
            if ((i & 100663296) == 0) {
            }
            if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
            }
            if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) != 306783378)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        num2 = num;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        i7 = i2 & 128;
        if (i7 == 0) {
        }
        i8 = i7;
        if ((i & 100663296) == 0) {
        }
        if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 306783379) != 306783378)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02df  */
    /* renamed from: OnboardingStepComposable-kHXz5GE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22866OnboardingStepComposablekHXz5GE(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, Integer num, boolean z, InterfaceC3862xa interfaceC3862xa, a36 a36Var, boolean z2, Function2<? super yo0, ? super Integer, Unit> function2, Function2<? super yo0, ? super Integer, Unit> function22, Function2<? super yo0, ? super Integer, Unit> function23, yo0 yo0Var, int i, int i2, int i3) {
        av3 av3Var2;
        int i4;
        Integer num2;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        InterfaceC3862xa interfaceC3862xa2;
        a36 a36Var2;
        boolean z4;
        Function2<? super yo0, ? super Integer, Unit> function24;
        Integer num3;
        Function2<? super yo0, ? super Integer, Unit> function25;
        t05 m11860u;
        C2443hi c2443hi3 = c2443hi;
        Function2<? super yo0, ? super Integer, Unit> function26 = function23;
        c2443hi3.getClass();
        c2443hi2.getClass();
        function26.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-108957311);
        int i15 = i3 & 1;
        if (i15 != 0) {
            i4 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= gp0Var.m11832f(c2443hi3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= gp0Var.m11832f(c2443hi2) ? y13.f42929j : 128;
        }
        int i16 = i3 & 8;
        if (i16 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            num2 = num;
            i4 |= gp0Var.m11832f(num2) ? 2048 : 1024;
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                z3 = z;
                i4 |= gp0Var.m11834g(z3) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                i6 = i3 & 32;
                if (i6 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    i4 |= gp0Var.m11832f(interfaceC3862xa) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    i4 |= gp0Var.m11832f(a36Var) ? 1048576 : 524288;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    i9 = i8;
                    i4 |= gp0Var.m11834g(z2) ? 8388608 : 4194304;
                    i10 = i3 & y13.f42929j;
                    if (i10 == 0) {
                        i4 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i11 = i10;
                        i4 |= gp0Var.m11836h(function2) ? 67108864 : 33554432;
                        i12 = i3 & 512;
                        if (i12 != 0) {
                            i4 |= WordLimitSheetLaunch.FLAGS;
                        } else if ((i & WordLimitSheetLaunch.FLAGS) == 0) {
                            i13 = i12;
                            i4 |= gp0Var.m11836h(function22) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
                            if ((i2 & 6) != 0) {
                                i14 = i2 | (gp0Var.m11836h(function26) ? 4 : 2);
                            } else {
                                i14 = i2;
                            }
                            if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i14 & 3) != 2)) {
                                gp0Var.m11820Y();
                                interfaceC3862xa2 = interfaceC3862xa;
                                a36Var2 = a36Var;
                                z4 = z2;
                                function24 = function22;
                                num3 = num2;
                                function25 = function2;
                            } else {
                                xu3 xu3Var = xu3.f42743d;
                                av3 av3Var3 = i15 != 0 ? xu3Var : av3Var2;
                                num3 = i16 != 0 ? null : num2;
                                boolean z5 = i5 != 0 ? false : z3;
                                InterfaceC3862xa interfaceC3862xa3 = i6 != 0 ? g26.f18686T : interfaceC3862xa;
                                int i17 = i4;
                                a36Var2 = i7 != 0 ? null : a36Var;
                                boolean z6 = i9 != 0 ? true : z2;
                                function25 = i11 != 0 ? null : function2;
                                boolean z7 = z6;
                                function24 = i13 != 0 ? null : function22;
                                boolean z8 = z5 && (nf4.m16955j(1, gp0Var).f40660a.f41797a < 600);
                                float m22712getMediumD9Ej5fM = z8 ? 0.0f : DpSize.INSTANCE.m22712getMediumD9Ej5fM();
                                av3 m18209S = z8 ? qa7.m18209S(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM(), 0.0f, 2) : xu3Var;
                                av3 m18207Q = qa7.m18207Q(av3Var3.then(AbstractC0119b.f2069c), m22712getMediumD9Ej5fM);
                                int i18 = (i17 >> 9) & 896;
                                av3 av3Var4 = av3Var3;
                                av3 av3Var5 = m18209S;
                                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, interfaceC3862xa3, gp0Var, (i18 >> 3) & 112);
                                InterfaceC3862xa interfaceC3862xa4 = interfaceC3862xa3;
                                int hashCode = Long.hashCode(gp0Var.f19555T);
                                gj4 m11844l = gp0Var.m11844l();
                                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18207Q);
                                vo0.f40536a.getClass();
                                Function0 function0 = C0370d.f4407b;
                                gp0Var.m11839i0();
                                if (gp0Var.f19554S) {
                                    gp0Var.m11842k(function0);
                                } else {
                                    gp0Var.m11857r0();
                                }
                                Function2 function27 = C0370d.f4412g;
                                ha4.m12129z(gp0Var, m17638a, function27);
                                Function2 function28 = C0370d.f4411f;
                                ha4.m12129z(gp0Var, m11844l, function28);
                                Integer valueOf = Integer.valueOf(hashCode);
                                Function2 function29 = C0370d.f4415j;
                                ha4.m12122s(gp0Var, valueOf, function29);
                                Function1 function1 = C0370d.f4416k;
                                ha4.m12126w(gp0Var, function1);
                                Function2 function210 = C0370d.f4409d;
                                ha4.m12129z(gp0Var, m1010d, function210);
                                int i19 = i17 << 12;
                                int i20 = ((i17 >> 18) & 112) | i18 | ((i17 << 9) & 57344) | ((i17 >> 3) & 458752) | (i19 & 3670016) | (i19 & 29360128) | (234881024 & i17) | (1879048192 & i17);
                                z4 = z7;
                                c2443hi3 = c2443hi;
                                m22867OnboardingStepContentSIJ1_Z0(AbstractC0119b.m626e(ColumnScopeInstance.f2043a.m621c(xu3Var, 1.0f, true), 1.0f), z4, interfaceC3862xa4, av3Var5, c2443hi3, a36Var2, c2443hi2, num3, function25, function24, gp0Var, i20);
                                av3 m626e = AbstractC0119b.m626e(av3Var5, 1.0f);
                                qn3 m20769d = x40.m20769d(g26.f18678L, false);
                                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                                gj4 m11844l2 = gp0Var.m11844l();
                                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m626e);
                                gp0Var.m11839i0();
                                if (gp0Var.f19554S) {
                                    gp0Var.m11842k(function0);
                                } else {
                                    gp0Var.m11857r0();
                                }
                                ha4.m12129z(gp0Var, m20769d, function27);
                                ha4.m12129z(gp0Var, m11844l2, function28);
                                db0.m9173w(hashCode2, gp0Var, function29, gp0Var, function1);
                                ha4.m12129z(gp0Var, m1010d2, function210);
                                function26 = function23;
                                sx2.m19166B(i14 & 14, function26, gp0Var, true, true);
                                interfaceC3862xa2 = interfaceC3862xa4;
                                av3Var2 = av3Var4;
                                z3 = z5;
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u == null) {
                                z74 z74Var = new z74();
                                z74Var.f44158d = av3Var2;
                                z74Var.f44159e = c2443hi3;
                                z74Var.f44160i = c2443hi2;
                                z74Var.f44161v = num3;
                                z74Var.f44162w = z3;
                                z74Var.f44149A = interfaceC3862xa2;
                                z74Var.f44150B = a36Var2;
                                z74Var.f44151L = z4;
                                z74Var.f44152M = function25;
                                z74Var.f44153N = function24;
                                z74Var.f44154O = function26;
                                z74Var.f44155P = i;
                                z74Var.f44156Q = i2;
                                z74Var.f44157R = i3;
                                VarHandle.storeStoreFence();
                                m11860u.f38135d = z74Var;
                                return;
                            }
                            return;
                        }
                        i13 = i12;
                        if ((i2 & 6) != 0) {
                        }
                        if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i14 & 3) != 2)) {
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u == null) {
                        }
                    }
                    i11 = i10;
                    i12 = i3 & 512;
                    if (i12 != 0) {
                    }
                    i13 = i12;
                    if ((i2 & 6) != 0) {
                    }
                    if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i14 & 3) != 2)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                    }
                }
                i9 = i8;
                i10 = i3 & y13.f42929j;
                if (i10 == 0) {
                }
                i11 = i10;
                i12 = i3 & 512;
                if (i12 != 0) {
                }
                i13 = i12;
                if ((i2 & 6) != 0) {
                }
                if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i14 & 3) != 2)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            z3 = z;
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i7 = i3 & 64;
            if (i7 != 0) {
            }
            i8 = i3 & 128;
            if (i8 != 0) {
            }
            i9 = i8;
            i10 = i3 & y13.f42929j;
            if (i10 == 0) {
            }
            i11 = i10;
            i12 = i3 & 512;
            if (i12 != 0) {
            }
            i13 = i12;
            if ((i2 & 6) != 0) {
            }
            if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i14 & 3) != 2)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        num2 = num;
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        z3 = z;
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i7 = i3 & 64;
        if (i7 != 0) {
        }
        i8 = i3 & 128;
        if (i8 != 0) {
        }
        i9 = i8;
        i10 = i3 & y13.f42929j;
        if (i10 == 0) {
        }
        i11 = i10;
        i12 = i3 & 512;
        if (i12 != 0) {
        }
        i13 = i12;
        if ((i2 & 6) != 0) {
        }
        if (gp0Var.m11817V(i4 & 1, (i4 & 306783379) == 306783378 || (i14 & 3) != 2)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepComposable_Ui509Ec$lambda$0(av3 av3Var, C2443hi c2443hi, String str, Integer num, boolean z, InterfaceC3862xa interfaceC3862xa, a36 a36Var, boolean z2, Function2 function2, Function2 function22, int i, int i2, yo0 yo0Var, int i3) {
        m22865OnboardingStepComposableUi509Ec(av3Var, c2443hi, str, num, z, interfaceC3862xa, a36Var, z2, function2, function22, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepComposable_kHXz5GE$lambda$1(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, Integer num, boolean z, InterfaceC3862xa interfaceC3862xa, a36 a36Var, boolean z2, Function2 function2, Function2 function22, Function2 function23, int i, int i2, int i3, yo0 yo0Var, int i4) {
        m22866OnboardingStepComposablekHXz5GE(av3Var, c2443hi, c2443hi2, num, z, interfaceC3862xa, a36Var, z2, function2, function22, function23, yo0Var, ec4.m9957S(i | 1), ec4.m9957S(i2), i3);
        return Unit.f27308a;
    }

    /* renamed from: OnboardingStepContent-SIJ1_Z0, reason: not valid java name */
    private static final void m22867OnboardingStepContentSIJ1_Z0(av3 av3Var, boolean z, InterfaceC3862xa interfaceC3862xa, av3 av3Var2, C2443hi c2443hi, a36 a36Var, C2443hi c2443hi2, Integer num, Function2<? super yo0, ? super Integer, Unit> function2, Function2<? super yo0, ? super Integer, Unit> function22, yo0 yo0Var, int i) {
        int i2;
        Function2<? super yo0, ? super Integer, Unit> function23;
        C2443hi c2443hi3;
        gp0 gp0Var;
        av3 av3Var3 = av3Var2;
        C2443hi c2443hi4 = c2443hi2;
        Function2<? super yo0, ? super Integer, Unit> function24 = function22;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(2059620111);
        if ((i & 6) == 0) {
            i2 = (gp0Var2.m11832f(av3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var2.m11834g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var2.m11832f(interfaceC3862xa) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var2.m11832f(av3Var3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gp0Var2.m11832f(c2443hi) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gp0Var2.m11832f(a36Var) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i2 |= gp0Var2.m11832f(c2443hi4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gp0Var2.m11832f(num) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= gp0Var2.m11836h(function2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= gp0Var2.m11836h(function24) ? 536870912 : BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK;
        }
        if (gp0Var2.m11817V(i2 & 1, (306783379 & i2) != 306783378)) {
            yd5 m19690P = u26.m19690P(gp0Var2);
            xu3 xu3Var = xu3.f42743d;
            av3 then = av3Var.then(z ? u26.m19692R(xu3Var, m19690P, true, true) : xu3Var);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, interfaceC3862xa, gp0Var2, ((i2 & 896) >> 3) & 112);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, then);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function0);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            int i3 = (i2 >> 6) & 112;
            int i4 = i2;
            h76.m12056e(c2443hi, av3Var2, ColorKt.getM3Gray(), null, 0L, null, 0L, a36Var, 0L, 0, false, 0, 0, null, null, TypeKt.getExtraLargeTextStyle(), gp0Var2, ((i2 >> 12) & 14) | i3, (i2 >> 15) & 14, 261112);
            gp0Var = gp0Var2;
            if (c2443hi2.f20582e.length() > 0) {
                gp0Var.m11831e0(307188612);
                xp5.m20989u(DpSize.INSTANCE, xu3Var, gp0Var);
                av3Var3 = av3Var2;
                c2443hi3 = c2443hi;
                h76.m12056e(c2443hi2, av3Var3, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, descriptionStyle, gp0Var, ((i4 >> 18) & 14) | i3, 100663296, 262140);
                c2443hi4 = c2443hi2;
                gp0Var = gp0Var;
                gp0Var.m11854q(false);
            } else {
                av3Var3 = av3Var2;
                c2443hi4 = c2443hi2;
                c2443hi3 = c2443hi;
                gp0Var.m11831e0(307397149);
                gp0Var.m11854q(false);
            }
            xp5.m20989u(DpSize.INSTANCE, xu3Var, gp0Var);
            if (num != null) {
                gp0Var.m11831e0(307483577);
                function23 = function2;
                function24 = function22;
                VideoStepBody(num.intValue(), function23, function24, gp0Var, (i4 >> 21) & 1022);
                gp0Var.m11854q(false);
            } else {
                function23 = function2;
                function24 = function22;
                gp0Var.m11831e0(307704917);
                if (function23 == null) {
                    gp0Var.m11831e0(307704916);
                    gp0Var.m11854q(false);
                } else {
                    gp0Var.m11831e0(9925965);
                    AbstractC2387g.m11498t((i4 >> 24) & 14, function23, gp0Var, false);
                }
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            function23 = function2;
            c2443hi3 = c2443hi;
            gp0Var = gp0Var2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            x74 x74Var = new x74();
            x74Var.f42149d = av3Var;
            x74Var.f42150e = z;
            x74Var.f42151i = interfaceC3862xa;
            x74Var.f42152v = av3Var3;
            x74Var.f42153w = c2443hi3;
            x74Var.f42143A = a36Var;
            x74Var.f42144B = c2443hi4;
            x74Var.f42145L = num;
            x74Var.f42146M = function23;
            x74Var.f42147N = function24;
            x74Var.f42148O = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = x74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepContent_SIJ1_Z0$lambda$1(av3 av3Var, boolean z, InterfaceC3862xa interfaceC3862xa, av3 av3Var2, C2443hi c2443hi, a36 a36Var, C2443hi c2443hi2, Integer num, Function2 function2, Function2 function22, int i, yo0 yo0Var, int i2) {
        m22867OnboardingStepContentSIJ1_Z0(av3Var, z, interfaceC3862xa, av3Var2, c2443hi, a36Var, c2443hi2, num, function2, function22, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingStepFoldPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1685610602);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C2443hi c2443hi = new C2443hi("How it works");
            ComposableSingletons$OnboardingStepComposableKt composableSingletons$OnboardingStepComposableKt = ComposableSingletons$OnboardingStepComposableKt.INSTANCE;
            m22865OnboardingStepComposableUi509Ec(null, c2443hi, "", null, false, null, null, false, composableSingletons$OnboardingStepComposableKt.m22860getLambda$785762189$ui(), composableSingletons$OnboardingStepComposableKt.m22857getLambda$1679697100$ui(), gp0Var, 905970096, 249);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(14);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepFoldPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        OnboardingStepFoldPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingStepPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-293800085);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C2443hi c2443hi = new C2443hi("How it works");
            ComposableSingletons$OnboardingStepComposableKt composableSingletons$OnboardingStepComposableKt = ComposableSingletons$OnboardingStepComposableKt.INSTANCE;
            m22865OnboardingStepComposableUi509Ec(null, c2443hi, "", null, false, null, null, false, composableSingletons$OnboardingStepComposableKt.getLambda$1910914036$ui(), composableSingletons$OnboardingStepComposableKt.getLambda$462907189$ui(), gp0Var, 905970096, 249);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(15);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        OnboardingStepPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingStepSmallPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-878266130);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C2443hi c2443hi = new C2443hi("How it works");
            ComposableSingletons$OnboardingStepComposableKt composableSingletons$OnboardingStepComposableKt = ComposableSingletons$OnboardingStepComposableKt.INSTANCE;
            m22865OnboardingStepComposableUi509Ec(null, c2443hi, "", null, false, null, null, false, composableSingletons$OnboardingStepComposableKt.m22858getLambda$181411323$ui(), composableSingletons$OnboardingStepComposableKt.m22859getLambda$2123589788$ui(), gp0Var, 905970096, 249);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(13);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepSmallPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        OnboardingStepSmallPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void OnboardingStepTabletPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1107947621);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C2443hi c2443hi = new C2443hi("How it works");
            ComposableSingletons$OnboardingStepComposableKt composableSingletons$OnboardingStepComposableKt = ComposableSingletons$OnboardingStepComposableKt.INSTANCE;
            m22865OnboardingStepComposableUi509Ec(null, c2443hi, "", null, false, null, null, false, composableSingletons$OnboardingStepComposableKt.getLambda$1235610158$ui(), composableSingletons$OnboardingStepComposableKt.getLambda$1157619887$ui(), gp0Var, 905970096, 249);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(16);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingStepTabletPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        OnboardingStepTabletPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void VideoStepBody(int i, Function2<? super yo0, ? super Integer, Unit> function2, Function2<? super yo0, ? super Integer, Unit> function22, yo0 yo0Var, int i2) {
        int i3;
        int i4;
        gp0 gp0Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1813895264);
        int i5 = 2;
        if ((i2 & 6) == 0) {
            i3 = (gp0Var2.m11828d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= gp0Var2.m11836h(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= gp0Var2.m11836h(function22) ? y13.f42929j : 128;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 14) == 4;
            Object m11815Q = gp0Var2.m11815Q();
            Object obj = xo0.f42596a;
            if (z || m11815Q == obj) {
                m11815Q = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) m11815Q;
            zt5 m398b = AbstractC0055b.m398b(VideoStepBody$lambda$1(uy3Var) ? 1.0f : 0.0f, zx6.m21727d0(750, 0, ti1.f38613a, 2), "videoVisibilityAnimation", gp0Var2, 3072, 20);
            boolean m11832f = gp0Var2.m11832f(m398b);
            Object m11815Q2 = gp0Var2.m11815Q();
            Object obj2 = m11815Q2;
            if (m11832f || m11815Q2 == obj) {
                q41 q41Var = new q41(i5);
                q41Var.f35184e = m398b;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(q41Var);
                obj2 = q41Var;
            }
            av3 m17278w = nx3.m17278w(AbstractC0329d.m1095a(xu3.f42743d, (Function1) obj2), ThemeKt.getDefaultLargeRoundedCornerShape());
            C2441hg c2441hg = new C2441hg(9);
            c2441hg.f20535e = function22;
            c2441hg.f20537v = m398b;
            c2441hg.f20536i = function2;
            VarHandle.storeStoreFence();
            i4 = i;
            VideoPlayerKt.VideoPlayer(m17278w, i4, false, i13.m12497E(1075155570, c2441hg, gp0Var2), gp0Var2, ((i3 << 3) & 112) | 3072, 4);
            gp0 gp0Var3 = gp0Var2;
            Integer valueOf = Integer.valueOf(i4);
            boolean m11832f2 = gp0Var3.m11832f(uy3Var);
            Object m11815Q3 = gp0Var3.m11815Q();
            if (m11832f2 || m11815Q3 == obj) {
                m11815Q3 = new OnboardingStepComposableKt$VideoStepBody$3$1(uy3Var, null);
                gp0Var3.m11851o0(m11815Q3);
            }
            tj1.m19490d(gp0Var3, valueOf, (Function2) m11815Q3);
            gp0Var = gp0Var3;
        } else {
            i4 = i;
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(7);
            c3460n5.f31912i = i4;
            c3460n5.f31914w = function2;
            c3460n5.f31911e = function22;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    private static final boolean VideoStepBody$lambda$1(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VideoStepBody$lambda$2(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final float VideoStepBody$lambda$3(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStepBody$lambda$4$0(zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(VideoStepBody$lambda$3(zt5Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (r14 == p000.xo0.f42596a) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit VideoStepBody$lambda$5(Function2 function2, zt5 zt5Var, Function2 function22, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (function2 != null) {
            gp0Var.m11831e0(-1906458189);
            function2.invoke(gp0Var, 0);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(-1906384564);
            boolean m11832f = gp0Var.m11832f(zt5Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            q41 q41Var = new q41(3);
            q41Var.f35184e = zt5Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(q41Var);
            obj = q41Var;
            RoundedBorderSquareKt.RoundedBorderSquare(AbstractC0329d.m1095a(xu3.f42743d, (Function1) obj), C1966R.drawable.bg_placeholder_onboarding, false, function22, gp0Var, 0, 4);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStepBody$lambda$5$0$0(zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(VideoStepBody$lambda$3(zt5Var));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStepBody$lambda$7(int i, Function2 function2, Function2 function22, int i2, yo0 yo0Var, int i3) {
        VideoStepBody(i, function2, function22, yo0Var, ec4.m9957S(i2 | 1));
        return Unit.f27308a;
    }

    public static final c86 getDescriptionBoldStyle() {
        return descriptionBoldStyle;
    }

    public static final c86 getDescriptionStyle() {
        return descriptionStyle;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingTiyAllSetComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C3895y4;
import p000.a36;
import p000.a84;
import p000.av3;
import p000.b22;
import p000.b50;
import p000.ba4;
import p000.db0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.l74;
import p000.nf4;
import p000.o40;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.v10;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onNextClick", "OnboardingTiyAllSetComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "OnboardingTiyAllSetPreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingTiyAllSetComposableKt {
    public static final void OnboardingTiyAllSetComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function02 = function0;
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1820878213);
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
            i3 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, then);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            v10 v10Var = g26.f18678L;
            b50 b50Var = b50.f7459a;
            av3 mo85a = b50Var.mo85a(xu3Var, v10Var);
            av3 av3Var4 = av3Var3;
            int i5 = i3;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, mo85a);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function03);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            o40.m17399e(nf4.m16963r(C1803R.drawable.ic_sparkle_bordered, gp0Var, 0), "Sparkles", AbstractC0119b.m636o(xu3Var, 48.0f), null, null, 0.0f, null, gp0Var, 440, 120);
            h76.m12055d("You're all set", null, ColorKt.getVast(), null, ba4.m2351j(60), null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var, 24582, 0, 130026);
            gp0Var = gp0Var;
            DpSize dpSize = DpSize.INSTANCE;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            h76.m12055d("Flow is ready to use", null, ColorKt.getVast(), null, 0L, b22.f7394N, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, 1572870, 0, 129978);
            gp0Var.m11854q(true);
            function02 = function0;
            ButtonComponentsKt.OnboardingButton(ModifierExtensionKt.maxWidth360dp(qa7.m18211U(b50Var.mo85a(xu3Var, g26.f18681O), 0.0f, 0.0f, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 7)), false, "Next", function02, gp0Var, ((i5 << 6) & 7168) | 384, 2);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(13);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function02;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyAllSetComposable$lambda$1(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingTiyAllSetComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void OnboardingTiyAllSetPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(30244703);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new a84(i2);
                gp0Var.m11851o0(m11815Q);
            }
            OnboardingTiyAllSetComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(17);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyAllSetPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        OnboardingTiyAllSetPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingTiyValueRepComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import android.graphics.BlendModeColorFilter;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.AbstractC0510n;
import androidx.lifecycle.C0508l;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.data.privacy.AudioSharingTelemetry;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.TextFieldComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.FlowScreenKt;
import com.wispr.p010ui.bubble.RecordingToggleResult;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.OnboardingContractKt;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.TiyRep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.shared.flow.FlowState;
import com.wispr.transcription.VoiceRecorder;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2268e6;
import p000.C2441hg;
import p000.C2443hi;
import p000.C3198ji;
import p000.C3460n5;
import p000.C3882xt;
import p000.a50;
import p000.aj4;
import p000.av3;
import p000.b22;
import p000.b50;
import p000.ba4;
import p000.c84;
import p000.d84;
import p000.db0;
import p000.dd0;
import p000.e30;
import p000.e84;
import p000.ec3;
import p000.ec4;
import p000.ej4;
import p000.eo0;
import p000.f95;
import p000.fp2;
import p000.ft1;
import p000.g02;
import p000.g26;
import p000.gf2;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.l74;
import p000.m95;
import p000.mf4;
import p000.n95;
import p000.nf4;
import p000.np3;
import p000.nx3;
import p000.o40;
import p000.oh3;
import p000.ol0;
import p000.q66;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.ra0;
import p000.rl0;
import p000.s74;
import p000.t05;
import p000.t10;
import p000.t40;
import p000.tf6;
import p000.tj1;
import p000.u52;
import p000.uy3;
import p000.v10;
import p000.v27;
import p000.vb4;
import p000.vo0;
import p000.wb3;
import p000.wk0;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aO\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010 \u001a\u00020\t*\u00020\u001c2\b\b\u0001\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0015H\u0003¢\u0006\u0004\b \u0010!\u001a1\u0010%\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\b\b\u0002\u0010$\u001a\u00020\u001dH\u0003¢\u0006\u0004\b%\u0010&\u001a\u000f\u0010'\u001a\u00020\tH\u0003¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010)\u001a\u00020\tH\u0003¢\u0006\u0004\b)\u0010(\u001a\u000f\u0010*\u001a\u00020\tH\u0003¢\u0006\u0004\b*\u0010(\u001a\u000f\u0010+\u001a\u00020\tH\u0003¢\u0006\u0004\b+\u0010(\u001a\u000f\u0010,\u001a\u00020\tH\u0003¢\u0006\u0004\b,\u0010(\u001a\u000f\u0010-\u001a\u00020\tH\u0003¢\u0006\u0004\b-\u0010(\u001a\u000f\u0010.\u001a\u00020\tH\u0003¢\u0006\u0004\b.\u0010(\u001a\u000f\u0010/\u001a\u00020\tH\u0003¢\u0006\u0004\b/\u0010(\u001a\u000f\u00100\u001a\u00020\tH\u0003¢\u0006\u0004\b0\u0010(\"\u0014\u00102\u001a\u0002018\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00106\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00108\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00107\"\u0018\u0010$\u001a\u00020\u001d*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006@²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010?\u001a\u00020>8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;", "step", "Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel;", "viewModel", "Laj4;", "micPermissionState", "Lkotlin/Function0;", "", "launchAudioRequest", "Lcom/wispr/transcription/VoiceRecorder;", "voiceRecorder", "Landroid/content/Context;", "context", "OnboardingTiyValueRepComposable", "(Lav3;Lcom/wispr/ui/onboarding/OnboardingStep$TiyValueRepStep;Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel;Laj4;Lkotlin/jvm/functions/Function0;Lcom/wispr/transcription/VoiceRecorder;Landroid/content/Context;Lyo0;II)V", "Lcom/wispr/ui/onboarding/TiyRep;", "Lcom/wispr/ui/onboarding/composable/TiyMockChrome;", "mockChrome", "(Lcom/wispr/ui/onboarding/TiyRep;)Lcom/wispr/ui/onboarding/composable/TiyMockChrome;", "", "ghostScript", "(Lcom/wispr/ui/onboarding/TiyRep;)Ljava/lang/String;", "chrome", "content", "TiyAppMockCard", "(Lcom/wispr/ui/onboarding/composable/TiyMockChrome;Lav3;Lkotlin/jvm/functions/Function2;Lyo0;II)V", "La50;", "", "iconRes", "appName", "MockHeaderAppLabel", "(La50;ILjava/lang/String;Lyo0;I)V", AudioSharingTelemetry.Content.TEXT, "ghost", "minHeightInLines", "PreviewMockCard", "(Lcom/wispr/ui/onboarding/composable/TiyMockChrome;Ljava/lang/String;Ljava/lang/String;ILyo0;II)V", "TiyMockCardWhatsAppPreview", "(Lyo0;I)V", "TiyMockCardWhatsAppTapHerePreview", "TiyMockCardWhatsAppDisabledPreview", "TiyMockCardGmailPreview", "TiyMockCardNotesPreview", "TiyMockCardGmailDarkPreview", "TiyMockCardGmailFontScale115Preview", "TiyMockCardGmailFontScale130Preview", "TiyMockCardFoldablePreview", "", "RECORDING_COPY_SWAP_DELAY_MS", "J", "Lwk0;", "whatsAppSendGreen", "PREVIEW_EMAIL", "Ljava/lang/String;", "PREVIEW_NOTES", "getMinHeightInLines", "(Lcom/wispr/ui/onboarding/TiyRep;)I", "Lcom/wispr/shared/flow/FlowState;", "flowState", "repLatest", "", "showTapOnceMessage", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingTiyValueRepComposableKt {
    private static final String PREVIEW_EMAIL = "Hi Tim,\n\nAre you free Friday at 4pm?\n\nThanks,\nBen";
    private static final String PREVIEW_NOTES = "Things to do today:\n- order groceries\n- go on a walk\n- call mom";
    public static final long RECORDING_COPY_SWAP_DELAY_MS = 2000;
    private static final long whatsAppSendGreen = dd0.m9307f(4290504639L);

    @Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TiyRep.values().length];
            try {
                iArr[TiyRep.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TiyRep.NOTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TiyMockChrome.values().length];
            try {
                iArr2[TiyMockChrome.WHATSAPP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TiyMockChrome.GMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TiyMockChrome.NOTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final void MockHeaderAppLabel(a50 a50Var, int i, String str, yo0 yo0Var, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-66967699);
        if ((i2 & 6) == 0) {
            i3 = (gp0Var.m11832f(a50Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        int i4 = i3;
        if (gp0Var.m11817V(i4 & 1, (i4 & 147) != 146)) {
            v10 v10Var = g26.f18675B;
            xu3 xu3Var = xu3.f42743d;
            av3 mo85a = a50Var.mo85a(xu3Var, v10Var);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, mo85a);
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
            mf4 m16963r = nf4.m16963r(i, gp0Var, (i4 >> 3) & 14);
            DpSize dpSize = DpSize.INSTANCE;
            o40.m17399e(m16963r, null, AbstractC0119b.m636o(xu3Var, dpSize.m22710getLargeD9Ej5fM()), null, null, 0.0f, null, gp0Var, 56, 120);
            nf4.m16947b(gp0Var, AbstractC0119b.m636o(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            h76.m12055d(str, null, 0L, null, ba4.m2351j(14), b22.f7394N, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, ((i4 >> 6) & 14) | 1597440, 0, 262062);
            gp0Var = gp0Var;
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(8);
            c3460n5.f31914w = a50Var;
            c3460n5.f31912i = i;
            c3460n5.f31911e = str;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MockHeaderAppLabel$lambda$1(a50 a50Var, int i, String str, int i2, yo0 yo0Var, int i3) {
        MockHeaderAppLabel(a50Var, i, str, yo0Var, ec4.m9957S(i2 | 1));
        return Unit.f27308a;
    }

    public static final void OnboardingTiyValueRepComposable(av3 av3Var, OnboardingStep.TiyValueRepStep tiyValueRepStep, OnboardingViewModel onboardingViewModel, aj4 aj4Var, Function0<Unit> function0, VoiceRecorder voiceRecorder, Context context, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        aj4 aj4Var2;
        Function0<Unit> function02;
        VoiceRecorder voiceRecorder2;
        gp0 gp0Var;
        OnboardingStep.TiyValueRepStep tiyValueRepStep2;
        OnboardingViewModel onboardingViewModel2;
        Context context2;
        Object c2114xfd851d05;
        OnboardingViewModel onboardingViewModel3;
        tf6 tf6Var;
        int i4;
        xu3 xu3Var;
        char c;
        q66 q66Var;
        uy3 uy3Var;
        av3 av3Var3;
        tiyValueRepStep.getClass();
        onboardingViewModel.getClass();
        aj4Var.getClass();
        function0.getClass();
        voiceRecorder.getClass();
        context.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1143535737);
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
            i3 |= (i & 64) == 0 ? gp0Var2.m11832f(tiyValueRepStep) : gp0Var2.m11836h(tiyValueRepStep) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var2.m11832f(onboardingViewModel) : gp0Var2.m11836h(onboardingViewModel) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var2.m11832f(aj4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var2.m11836h(voiceRecorder) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i3 |= gp0Var2.m11836h(context) ? 1048576 : 524288;
        }
        if (gp0Var2.m11817V(i3 & 1, (599187 & i3) != 599186)) {
            xu3 xu3Var2 = xu3.f42743d;
            av3 av3Var4 = i5 != 0 ? xu3Var2 : av3Var2;
            uy3 m1665b = AbstractC0498a.m1665b(onboardingViewModel.getFlowBubbleUseCase().getFlowStateFlow(), gp0Var2, 0);
            C0508l m1669a = AbstractC0510n.m1669a((ec3) gp0Var2.m11840j(oh3.f33445a));
            TiyRep rep = tiyValueRepStep.getRep();
            uy3 m989k = AbstractC0302h.m989k(rep, gp0Var2);
            boolean z = (tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.EmailCompletedStep) || (tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.NotesCompletedStep);
            av3 av3Var5 = av3Var4;
            boolean z2 = (tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.EmailRecordingStep) || (tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.NotesRecordingStep);
            boolean m11828d = gp0Var2.m11828d(rep.ordinal()) | gp0Var2.m11834g(z2);
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var2 = xo0.f42596a;
            if (m11828d || m11815Q == tf6Var2) {
                m11815Q = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var2.m11851o0(m11815Q);
            }
            uy3 uy3Var2 = (uy3) m11815Q;
            Boolean valueOf = Boolean.valueOf(z2);
            boolean m11834g = gp0Var2.m11834g(z2) | gp0Var2.m11832f(uy3Var2);
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11834g || m11815Q2 == tf6Var2) {
                m11815Q2 = new C2112xfd851583(uy3Var2, z2, null);
                gp0Var2.m11851o0(m11815Q2);
            }
            tj1.m19492f(rep, valueOf, (Function2) m11815Q2, gp0Var2);
            boolean z3 = z2;
            q66 m20011E = vb4.m20011E(null, gp0Var2, 0, 3);
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var2) {
                m11815Q3 = new g02();
                gp0Var2.m11851o0(m11815Q3);
            }
            g02 g02Var = (g02) m11815Q3;
            int i6 = i3 & 896;
            boolean m11832f = gp0Var2.m11832f(m20011E) | (i6 == 256 || ((i3 & 512) != 0 && gp0Var2.m11836h(onboardingViewModel)));
            Object m11815Q4 = gp0Var2.m11815Q();
            if (m11832f || m11815Q4 == tf6Var2) {
                m11815Q4 = new C2113xfd851944(m20011E, g02Var, onboardingViewModel, null);
                gp0Var2.m11851o0(m11815Q4);
            }
            tj1.m19490d(gp0Var2, rep, (Function2) m11815Q4);
            Unit unit = Unit.f27308a;
            boolean m11832f2 = (i6 == 256 || ((i3 & 512) != 0 && gp0Var2.m11836h(onboardingViewModel))) | gp0Var2.m11832f(m989k) | gp0Var2.m11832f(m20011E) | gp0Var2.m11836h(context);
            Object m11815Q5 = gp0Var2.m11815Q();
            if (m11832f2 || m11815Q5 == tf6Var2) {
                onboardingViewModel3 = onboardingViewModel;
                tf6Var = tf6Var2;
                i4 = i3;
                xu3Var = xu3Var2;
                c = 6;
                c2114xfd851d05 = new C2114xfd851d05(onboardingViewModel3, m20011E, m989k, context, null);
                q66Var = m20011E;
                uy3Var = m989k;
                gp0Var2.m11851o0(c2114xfd851d05);
            } else {
                onboardingViewModel3 = onboardingViewModel;
                tf6Var = tf6Var2;
                xu3Var = xu3Var2;
                q66Var = m20011E;
                c = 6;
                c2114xfd851d05 = m11815Q5;
                i4 = i3;
                uy3Var = m989k;
            }
            tj1.m19490d(gp0Var2, unit, (Function2) c2114xfd851d05);
            FlowState OnboardingTiyValueRepComposable$lambda$0 = OnboardingTiyValueRepComposable$lambda$0(m1665b);
            boolean m11832f3 = (i6 == 256 || ((i4 & 512) != 0 && gp0Var2.m11836h(onboardingViewModel3))) | gp0Var2.m11832f(m1665b) | ((i4 & 112) == 32 || ((i4 & 64) != 0 && gp0Var2.m11836h(tiyValueRepStep))) | gp0Var2.m11832f(uy3Var);
            Object m11815Q6 = gp0Var2.m11815Q();
            if (m11832f3 || m11815Q6 == tf6Var) {
                av3Var3 = av3Var5;
                C2117xfd8520c6 c2117xfd8520c6 = new C2117xfd8520c6(tiyValueRepStep, onboardingViewModel3, m1665b, uy3Var, null);
                gp0Var2.m11851o0(c2117xfd8520c6);
                m11815Q6 = c2117xfd8520c6;
            } else {
                av3Var3 = av3Var5;
            }
            tj1.m19490d(gp0Var2, OnboardingTiyValueRepComposable$lambda$0, (Function2) m11815Q6);
            av3 then = av3Var3.then(AbstractC0119b.f2069c);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, then);
            vo0.f40536a.getClass();
            Function0 function03 = C0370d.f4407b;
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function03);
            } else {
                gp0Var2.m11857r0();
            }
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var2, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var2, m11844l, function22);
            Integer valueOf2 = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var2, valueOf2, function23);
            Function1 function1 = C0370d.f4416k;
            ha4.m12126w(gp0Var2, function1);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var2, m1010d, function24);
            uy3 uy3Var3 = uy3Var;
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(AbstractC0119b.m624c(b50.f7459a.mo85a(xu3Var, g26.f18718w), 1.0f));
            t10 t10Var = g26.f18687U;
            av3 av3Var6 = av3Var3;
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, t10Var, gp0Var2, 48);
            q66 q66Var2 = q66Var;
            int hashCode2 = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l2 = gp0Var2.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, maxWidth360dp);
            gp0Var2.m11839i0();
            if (gp0Var2.f19554S) {
                gp0Var2.m11842k(function03);
            } else {
                gp0Var2.m11857r0();
            }
            ha4.m12129z(gp0Var2, m17638a, function2);
            ha4.m12129z(gp0Var2, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var2, function23, gp0Var2, function1);
            ha4.m12129z(gp0Var2, m1010d2, function24);
            TiyMockChrome mockChrome = mockChrome(rep);
            C2441hg c2441hg = new C2441hg(10);
            c2441hg.f20535e = g02Var;
            c2441hg.f20537v = rep;
            c2441hg.f20536i = q66Var2;
            VarHandle.storeStoreFence();
            tiyValueRepStep2 = tiyValueRepStep;
            onboardingViewModel2 = onboardingViewModel;
            TiyAppMockCard(mockChrome, null, i13.m12497E(438186231, c2441hg, gp0Var2), gp0Var2, 384, 2);
            gp0Var2.m11854q(true);
            C2443hi buildTapOnceMessage = (z3 && OnboardingTiyValueRepComposable$lambda$3(uy3Var2)) ? OnboardingContractKt.buildTapOnceMessage() : tiyValueRepStep2.getMessage();
            if (!z) {
                t10Var = g26.f18688V;
            }
            t10 t10Var2 = t10Var;
            int i7 = z ? 3 : 6;
            e84 e84Var = new e84();
            e84Var.f16786d = z;
            e84Var.f16787e = onboardingViewModel2;
            e84Var.f16788i = tiyValueRepStep2;
            e84Var.f16789v = context;
            voiceRecorder2 = voiceRecorder;
            e84Var.f16790w = voiceRecorder2;
            e84Var.f16782A = uy3Var3;
            e84Var.f16783B = m1669a;
            aj4Var2 = aj4Var;
            e84Var.f16784L = aj4Var2;
            function02 = function0;
            e84Var.f16785M = function02;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-152054338, e84Var, gp0Var2);
            gp0Var = gp0Var2;
            context2 = context;
            OnboardingTryItYourselfComposableKt.m22868TiyFlowBubbleColumnUvT535Q(buildTapOnceMessage, null, t10Var2, i7, m12497E, gp0Var, 24576, 2);
            gp0Var.m11854q(true);
            av3Var2 = av3Var6;
        } else {
            aj4Var2 = aj4Var;
            function02 = function0;
            voiceRecorder2 = voiceRecorder;
            gp0Var = gp0Var2;
            tiyValueRepStep2 = tiyValueRepStep;
            onboardingViewModel2 = onboardingViewModel;
            context2 = context;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3882xt c3882xt = new C3882xt(6);
            c3882xt.f42697e = av3Var2;
            c3882xt.f42698i = tiyValueRepStep2;
            c3882xt.f42699v = onboardingViewModel2;
            c3882xt.f42691A = aj4Var2;
            c3882xt.f42700w = function02;
            c3882xt.f42692B = voiceRecorder2;
            c3882xt.f42695N = context2;
            c3882xt.f42693L = i;
            c3882xt.f42694M = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3882xt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlowState OnboardingTiyValueRepComposable$lambda$0(zt5 zt5Var) {
        return (FlowState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TiyRep OnboardingTiyValueRepComposable$lambda$1(zt5 zt5Var) {
        return (TiyRep) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyValueRepComposable$lambda$10$0$0(g02 g02Var, TiyRep tiyRep, q66 q66Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            TextFieldComponentsKt.DocumentStyleTextField(q66Var, fp2.m11344y(xu3.f42743d, g02Var), getMinHeightInLines(tiyRep), 7, ghostScript(tiyRep), false, null, gp0Var, 3072, 96);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyValueRepComposable$lambda$10$1(boolean z, OnboardingViewModel onboardingViewModel, OnboardingStep.TiyValueRepStep tiyValueRepStep, Context context, VoiceRecorder voiceRecorder, zt5 zt5Var, wb3 wb3Var, aj4 aj4Var, Function0 function0, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            xu3 xu3Var = xu3.f42743d;
            Object obj = xo0.f42596a;
            if (z) {
                gp0Var.m11831e0(1339753387);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM()));
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3Var);
                boolean m11836h = gp0Var.m11836h(onboardingViewModel);
                Object m11815Q = gp0Var.m11815Q();
                Object obj2 = m11815Q;
                if (m11836h || m11815Q == obj) {
                    s74 s74Var = new s74(15);
                    s74Var.f37286e = onboardingViewModel;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(s74Var);
                    obj2 = s74Var;
                }
                ButtonComponentsKt.OnboardingButton(maxWidth360dp, false, "Next", (Function0) obj2, gp0Var, 384, 2);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1340192874);
                AbstractC2387g.m11501w(DpSize.INSTANCE, xu3Var, gp0Var);
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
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
                OnboardingTryItYourselfComposableKt.TiyBubblePulsar(tiyValueRepStep, context, gp0Var, OnboardingStep.TiyValueRepStep.$stable);
                av3 m17272q = nx3.m17272q(nx3.m17279x(AbstractC0119b.m644w(xu3Var, null, 3)), wk0.f41519l, ThemeKt.getDefaultLargeRoundedCornerShape());
                FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11815Q2 == obj) {
                    m11815Q2 = new eo0(29);
                    gp0Var.m11851o0(m11815Q2);
                }
                u52 u52Var = (u52) m11815Q2;
                boolean m11836h2 = gp0Var.m11836h(voiceRecorder) | gp0Var.m11836h(onboardingViewModel) | gp0Var.m11832f(zt5Var) | gp0Var.m11836h(wb3Var) | gp0Var.m11832f(aj4Var) | gp0Var.m11836h(context) | gp0Var.m11832f(function0);
                Object m11815Q3 = gp0Var.m11815Q();
                Object obj3 = m11815Q3;
                if (m11836h2 || m11815Q3 == obj) {
                    c84 c84Var = new c84();
                    c84Var.f8523d = voiceRecorder;
                    c84Var.f8524e = onboardingViewModel;
                    c84Var.f8525i = wb3Var;
                    c84Var.f8526v = aj4Var;
                    c84Var.f8527w = function0;
                    c84Var.f8521A = zt5Var;
                    c84Var.f8522B = context;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(c84Var);
                    obj3 = c84Var;
                }
                Function2 function2 = (Function2) obj3;
                boolean m11836h3 = gp0Var.m11836h(wb3Var) | gp0Var.m11836h(onboardingViewModel);
                Object m11815Q4 = gp0Var.m11815Q();
                Object obj4 = m11815Q4;
                if (m11836h3 || m11815Q4 == obj) {
                    d84 d84Var = new d84(0);
                    d84Var.f15776e = wb3Var;
                    d84Var.f15777i = onboardingViewModel;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(d84Var);
                    obj4 = d84Var;
                }
                FlowScreenKt.FlowScreen(m17272q, flowBubbleUseCase, u52Var, 0, 0, 0, 0, true, false, false, false, function2, null, null, null, null, null, null, null, (Function1) obj4, gp0Var, (FlowBubbleUseCaseImpl.$stable << 3) | 14380416, 0, 521984);
                gp0Var.m11854q(true);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyValueRepComposable$lambda$10$1$0$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.finishRep();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyValueRepComposable$lambda$10$1$1$0$0(int i, int i2, int i3) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecordingToggleResult OnboardingTiyValueRepComposable$lambda$10$1$1$1$0(VoiceRecorder voiceRecorder, OnboardingViewModel onboardingViewModel, wb3 wb3Var, aj4 aj4Var, Function0 function0, zt5 zt5Var, Context context, boolean z, boolean z2) {
        if (voiceRecorder.getIsRecording()) {
            if (z) {
                onboardingViewModel.markRepDictationInFlight(OnboardingTiyValueRepComposable$lambda$1(zt5Var));
            }
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            BuildersKt.m15240d(wb3Var, DefaultIoScheduler.f29260e, null, new C2118x3d5e25fe(voiceRecorder, z, onboardingViewModel, zt5Var, null), 2);
            return z ? new RecordingToggleResult(FlowBubbleUIEvent.StopDictation.INSTANCE, false) : new RecordingToggleResult(FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE, false);
        }
        if (ej4.m10074a(aj4Var.getStatus())) {
            DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
            BuildersKt.m15240d(wb3Var, DefaultIoScheduler.f29260e, null, new C2120x3d5e25ff(voiceRecorder, context, onboardingViewModel, wb3Var, null), 2);
            return new RecordingToggleResult(new FlowBubbleUIEvent.StartDictation(false, false), true);
        }
        function0.invoke();
        onboardingViewModel.onRepMicPermissionRequested(OnboardingTiyValueRepComposable$lambda$1(zt5Var), aj4Var.getStatus());
        return new RecordingToggleResult(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyValueRepComposable$lambda$10$1$1$2$0(wb3 wb3Var, OnboardingViewModel onboardingViewModel, FlowBubbleUIEvent flowBubbleUIEvent) {
        flowBubbleUIEvent.getClass();
        BuildersKt.m15240d(wb3Var, null, null, new C2121x3d6c3d7f(onboardingViewModel, flowBubbleUIEvent, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTiyValueRepComposable$lambda$11(av3 av3Var, OnboardingStep.TiyValueRepStep tiyValueRepStep, OnboardingViewModel onboardingViewModel, aj4 aj4Var, Function0 function0, VoiceRecorder voiceRecorder, Context context, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingTiyValueRepComposable(av3Var, tiyValueRepStep, onboardingViewModel, aj4Var, function0, voiceRecorder, context, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean OnboardingTiyValueRepComposable$lambda$3(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OnboardingTiyValueRepComposable$lambda$4(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final void PreviewMockCard(TiyMockChrome tiyMockChrome, String str, String str2, int i, yo0 yo0Var, int i2, int i3) {
        int i4;
        TiyMockChrome tiyMockChrome2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1705136815);
        if ((i2 & 6) == 0) {
            i4 = (gp0Var.m11828d(tiyMockChrome.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11832f(str2) ? y13.f42929j : 128;
        }
        int i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= gp0Var.m11828d(i) ? 2048 : 1024;
        }
        int i6 = 1;
        if (gp0Var.m11817V(i4 & 1, (i4 & 1171) != 1170)) {
            if (i5 != 0) {
                i = 5;
            }
            av3 m18207Q = qa7.m18207Q(ModifierExtensionKt.maxWidth360dp(xu3.f42743d), DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            C3198ji c3198ji = new C3198ji(14);
            c3198ji.f25784i = str;
            c3198ji.f25783e = i;
            c3198ji.f25785v = str2;
            VarHandle.storeStoreFence();
            tiyMockChrome2 = tiyMockChrome;
            TiyAppMockCard(tiyMockChrome2, m18207Q, i13.m12497E(1135273973, c3198ji, gp0Var), gp0Var, (i4 & 14) | 384, 0);
        } else {
            tiyMockChrome2 = tiyMockChrome;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ft1 ft1Var = new ft1(i6);
            ft1Var.f18424A = tiyMockChrome2;
            ft1Var.f18427e = str;
            ft1Var.f18425B = str2;
            ft1Var.f18428i = i;
            ft1Var.f18429v = i2;
            ft1Var.f18430w = i3;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ft1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMockCard$lambda$0(String str, int i, String str2, yo0 yo0Var, int i2) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            TextFieldComponentsKt.DocumentStyleTextField(vb4.m20011E(str, gp0Var, 0, 2), null, i, 0, str2, false, null, gp0Var, 0, LanguageOuterClass.Language.LANGUAGE_UNDETERMINED_VALUE);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMockCard$lambda$1(TiyMockChrome tiyMockChrome, String str, String str2, int i, int i2, int i3, yo0 yo0Var, int i4) {
        PreviewMockCard(tiyMockChrome, str, str2, i, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TiyAppMockCard(TiyMockChrome tiyMockChrome, av3 av3Var, Function2<? super yo0, ? super Integer, Unit> function2, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        Function2<? super yo0, ? super Integer, Unit> function22;
        int i5;
        av3 av3Var3;
        t05 m11860u;
        int i6;
        boolean z;
        boolean z2;
        v10 v10Var = g26.f18678L;
        v10 v10Var2 = g26.f18679M;
        tiyMockChrome.getClass();
        function2.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1435277397);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(tiyMockChrome.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= gp0Var.m11836h(function2) ? y13.f42929j : 128;
            }
            i4 = i3;
            if (gp0Var.m11817V(i4 & 1, (i4 & 147) == 146)) {
                function22 = function2;
                i5 = 5;
                gp0Var.m11820Y();
                av3Var3 = av3Var2;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var4 = i7 != 0 ? xu3Var : av3Var2;
                av3 av3Var5 = av3Var4;
                av3 m19341j = t40.m19341j(nx3.m17278w(AbstractC0119b.m626e(av3Var4, 1.0f), ThemeKt.getDefaultLargeRoundedCornerShape()), 1.0f, ColorKt.getM3Gray(), ThemeKt.getDefaultLargeRoundedCornerShape());
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
                int hashCode = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l = gp0Var.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m19341j);
                vo0.f40536a.getClass();
                Function0 function0 = C0370d.f4407b;
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function0);
                } else {
                    gp0Var.m11857r0();
                }
                Function2 function23 = C0370d.f4412g;
                ha4.m12129z(gp0Var, m17638a, function23);
                Function2 function24 = C0370d.f4411f;
                ha4.m12129z(gp0Var, m11844l, function24);
                Integer valueOf = Integer.valueOf(hashCode);
                Function2 function25 = C0370d.f4415j;
                ha4.m12122s(gp0Var, valueOf, function25);
                Function1 function1 = C0370d.f4416k;
                ha4.m12126w(gp0Var, function1);
                Function2 function26 = C0370d.f4409d;
                ha4.m12129z(gp0Var, m1010d, function26);
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                long neutral100 = ColorKt.getNeutral100();
                gf2 gf2Var = np3.f32564O;
                av3 m17272q = nx3.m17272q(m626e, neutral100, gf2Var);
                DpSize dpSize = DpSize.INSTANCE;
                av3 m18208R = qa7.m18208R(m17272q, dpSize.m22712getMediumD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM());
                qn3 m20769d = x40.m20769d(g26.f18716v, false);
                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                gj4 m11844l2 = gp0Var.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18208R);
                gp0Var.m11839i0();
                if (gp0Var.f19554S) {
                    gp0Var.m11842k(function0);
                } else {
                    gp0Var.m11857r0();
                }
                ha4.m12129z(gp0Var, m20769d, function23);
                ha4.m12129z(gp0Var, m11844l2, function24);
                db0.m9173w(hashCode2, gp0Var, function25, gp0Var, function1);
                ha4.m12129z(gp0Var, m1010d2, function26);
                int i8 = WhenMappings.$EnumSwitchMapping$1[tiyMockChrome.ordinal()];
                b50 b50Var = b50.f7459a;
                if (i8 != 1) {
                    if (i8 == 2) {
                        z2 = true;
                        i6 = i4;
                        av3Var3 = av3Var5;
                        gp0Var.m11831e0(359088894);
                        MockHeaderAppLabel(b50Var, C1966R.drawable.ic_app_gmail, "Gmail", gp0Var, 390);
                        mf4 m16963r = nf4.m16963r(C1803R.drawable.ic_send, gp0Var, 0);
                        av3 mo85a = b50Var.mo85a(xu3Var, v10Var2);
                        long m3Gray = ColorKt.getM3Gray();
                        BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(dd0.m9314i0(m3Gray), v27.m19943X(5));
                        e30 e30Var = new e30();
                        e30Var.f43479a = blendModeColorFilter;
                        e30Var.f16547b = m3Gray;
                        e30Var.f16548c = 5;
                        VarHandle.storeStoreFence();
                        o40.m17399e(m16963r, null, mo85a, null, null, 0.0f, e30Var, gp0Var, 56, 56);
                        gp0Var.m11854q(false);
                        i5 = 5;
                    } else {
                        if (i8 != 3) {
                            throw xp5.m20986r(-681181216, gp0Var, false);
                        }
                        gp0Var.m11831e0(359775172);
                        mf4 m16963r2 = nf4.m16963r(C1803R.drawable.ic_check, gp0Var, 0);
                        av3 m636o = AbstractC0119b.m636o(b50Var.mo85a(xu3Var, g26.f18675B), dpSize.m22710getLargeD9Ej5fM());
                        long m3Gray2 = ColorKt.getM3Gray();
                        BlendModeColorFilter blendModeColorFilter2 = new BlendModeColorFilter(dd0.m9314i0(m3Gray2), v27.m19943X(5));
                        e30 e30Var2 = new e30();
                        e30Var2.f43479a = blendModeColorFilter2;
                        e30Var2.f16547b = m3Gray2;
                        e30Var2.f16548c = 5;
                        VarHandle.storeStoreFence();
                        av3Var3 = av3Var5;
                        o40.m17399e(m16963r2, null, m636o, null, null, 0.0f, e30Var2, gp0Var, 56, 56);
                        z2 = true;
                        i6 = i4;
                        h76.m12055d("Notes", b50Var.mo85a(xu3Var, v10Var), 0L, null, ba4.m2351j(14), b22.f7394N, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 1597446, 0, 262060);
                        gp0Var = gp0Var;
                        mf4 m16963r3 = nf4.m16963r(C1966R.drawable.ic_overflow, gp0Var, 0);
                        av3 m636o2 = AbstractC0119b.m636o(b50Var.mo85a(xu3Var, v10Var2), dpSize.m22710getLargeD9Ej5fM());
                        long neutral500 = ColorKt.getNeutral500();
                        BlendModeColorFilter blendModeColorFilter3 = new BlendModeColorFilter(dd0.m9314i0(neutral500), v27.m19943X(5));
                        e30 e30Var3 = new e30();
                        e30Var3.f43479a = blendModeColorFilter3;
                        e30Var3.f16547b = neutral500;
                        i5 = 5;
                        e30Var3.f16548c = 5;
                        VarHandle.storeStoreFence();
                        o40.m17399e(m16963r3, null, m636o2, null, null, 0.0f, e30Var3, gp0Var, 56, 56);
                        gp0Var.m11854q(false);
                    }
                    z = z2;
                } else {
                    i6 = i4;
                    av3Var3 = av3Var5;
                    gp0Var.m11831e0(358218848);
                    MockHeaderAppLabel(b50Var, C1966R.drawable.ic_app_whatsapp, "WhatsApp", gp0Var, 390);
                    av3 m17272q2 = nx3.m17272q(nx3.m17278w(AbstractC0119b.m636o(b50Var.mo85a(xu3Var, v10Var2), dpSize.m22710getLargeD9Ej5fM()), f95.f17898a), whatsAppSendGreen, gf2Var);
                    qn3 m20769d2 = x40.m20769d(v10Var, false);
                    int hashCode3 = Long.hashCode(gp0Var.f19555T);
                    gj4 m11844l3 = gp0Var.m11844l();
                    av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m17272q2);
                    gp0Var.m11839i0();
                    if (gp0Var.f19554S) {
                        gp0Var.m11842k(function0);
                    } else {
                        gp0Var.m11857r0();
                    }
                    ha4.m12129z(gp0Var, m20769d2, function23);
                    ha4.m12129z(gp0Var, m11844l3, function24);
                    db0.m9173w(hashCode3, gp0Var, function25, gp0Var, function1);
                    ha4.m12129z(gp0Var, m1010d3, function26);
                    mf4 m16963r4 = nf4.m16963r(C1803R.drawable.ic_send, gp0Var, 0);
                    av3 m636o3 = AbstractC0119b.m636o(xu3Var, dpSize.m22712getMediumD9Ej5fM());
                    long j = wk0.f41513f;
                    BlendModeColorFilter blendModeColorFilter4 = new BlendModeColorFilter(dd0.m9314i0(j), v27.m19943X(5));
                    e30 e30Var4 = new e30();
                    e30Var4.f43479a = blendModeColorFilter4;
                    e30Var4.f16547b = j;
                    i5 = 5;
                    e30Var4.f16548c = 5;
                    VarHandle.storeStoreFence();
                    z = true;
                    o40.m17399e(m16963r4, null, m636o3, null, null, 0.0f, e30Var4, gp0Var, 1572920, 56);
                    gp0Var.m11854q(true);
                    gp0Var.m11854q(false);
                }
                gp0Var.m11854q(z);
                function22 = function2;
                AbstractC2387g.m11498t((i6 >> 6) & 14, function22, gp0Var, z);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2268e6 c2268e6 = new C2268e6(i5);
                c2268e6.f16707w = tiyMockChrome;
                c2268e6.f16704e = av3Var3;
                c2268e6.f16702A = function22;
                c2268e6.f16705i = i;
                c2268e6.f16706v = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2268e6;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if ((i & 384) == 0) {
        }
        i4 = i3;
        if (gp0Var.m11817V(i4 & 1, (i4 & 147) == 146)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyAppMockCard$lambda$1(TiyMockChrome tiyMockChrome, av3 av3Var, Function2 function2, int i, int i2, yo0 yo0Var, int i3) {
        TiyAppMockCard(tiyMockChrome, av3Var, function2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void TiyMockCardFoldablePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1865316195);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            xu3 xu3Var = xu3.f42743d;
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m626e);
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
            TiyAppMockCard(TiyMockChrome.GMAIL, qa7.m18207Q(ModifierExtensionKt.maxWidth360dp(b50.f7459a.mo85a(xu3Var, g26.f18718w)), DpSize.INSTANCE.m22712getMediumD9Ej5fM()), ComposableSingletons$OnboardingTiyValueRepComposableKt.INSTANCE.m22861getLambda$1810627921$ui(), gp0Var, 390, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(24);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardFoldablePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        TiyMockCardFoldablePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardGmailDarkPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1280448036);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PreviewMockCard(TiyMockChrome.GMAIL, PREVIEW_EMAIL, "Compose email", getMinHeightInLines(TiyRep.EMAIL), gp0Var, 438, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(19);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardGmailDarkPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardGmailDarkPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardGmailFontScale115Preview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-202528672);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PreviewMockCard(TiyMockChrome.GMAIL, PREVIEW_EMAIL, "Compose email", getMinHeightInLines(TiyRep.EMAIL), gp0Var, 438, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(20);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardGmailFontScale115Preview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardGmailFontScale115Preview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardGmailFontScale130Preview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(387268889);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PreviewMockCard(TiyMockChrome.GMAIL, PREVIEW_EMAIL, "Compose email", getMinHeightInLines(TiyRep.EMAIL), gp0Var, 438, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(22);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardGmailFontScale130Preview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardGmailFontScale130Preview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardGmailPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-588203450);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PreviewMockCard(TiyMockChrome.GMAIL, PREVIEW_EMAIL, "Compose email", getMinHeightInLines(TiyRep.EMAIL), gp0Var, 438, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(21);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardGmailPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardGmailPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardNotesPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-237227031);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PreviewMockCard(TiyMockChrome.NOTES, PREVIEW_NOTES, "Take a note", 0, gp0Var, 438, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(23);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardNotesPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardNotesPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardWhatsAppDisabledPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-116819434);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TiyAppMockCard(TiyMockChrome.WHATSAPP, qa7.m18207Q(zx6.m21732g(ModifierExtensionKt.maxWidth360dp(xu3.f42743d), 0.4f), DpSize.INSTANCE.m22712getMediumD9Ej5fM()), ComposableSingletons$OnboardingTiyValueRepComposableKt.INSTANCE.getLambda$495143004$ui(), gp0Var, 390, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(18);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardWhatsAppDisabledPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardWhatsAppDisabledPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardWhatsAppPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-79020166);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            PreviewMockCard(TiyMockChrome.WHATSAPP, "Hey! Running 5 late, see you soon.", "Message", 0, gp0Var, 438, 8);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(25);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardWhatsAppPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardWhatsAppPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TiyMockCardWhatsAppTapHerePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1552510345);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TiyAppMockCard(TiyMockChrome.WHATSAPP, qa7.m18207Q(ModifierExtensionKt.maxWidth360dp(xu3.f42743d), DpSize.INSTANCE.m22712getMediumD9Ej5fM()), ComposableSingletons$OnboardingTiyValueRepComposableKt.INSTANCE.m22862getLambda$367411581$ui(), gp0Var, 390, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(26);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyMockCardWhatsAppTapHerePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TiyMockCardWhatsAppTapHerePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final int getMinHeightInLines(TiyRep tiyRep) {
        tiyRep.getClass();
        return tiyRep == TiyRep.EMAIL ? 6 : 5;
    }

    private static final String ghostScript(TiyRep tiyRep) {
        int i = WhenMappings.$EnumSwitchMapping$0[tiyRep.ordinal()];
        if (i == 1) {
            return "Hey Tim, would love to connect. Are you available on Friday at 3pm...actually 4pm? Thanks, Ben";
        }
        if (i == 2) {
            return "Things to do today: order groceries, go on a walk, call mom";
        }
        ra0.m18540d();
        return null;
    }

    public static final TiyMockChrome mockChrome(TiyRep tiyRep) {
        tiyRep.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[tiyRep.ordinal()];
        if (i == 1) {
            return TiyMockChrome.GMAIL;
        }
        if (i == 2) {
            return TiyMockChrome.NOTES;
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1.java =====
package com.wispr.p010ui.onboarding.composable;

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
@sz0(m19200c = "com.wispr.ui.onboarding.composable.OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1", m19201f = "OnboardingTryItYourselfComposable.kt", m19202l = {930}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14568d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14569e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1(uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14569e = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1(this.f14569e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14568d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            this.f14568d = 1;
            if (DelayKt.m15300b(5000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                ra0.m18551p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC3244b.m14748b(obj);
        }
        OnboardingTryItYourselfComposableKt.TiyBubblePulsar$lambda$2(this.f14569e, true);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/OnboardingTryItYourselfComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.animation.core.C0056c;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.focus.FocusStateImpl;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0421m;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.AbstractC0510n;
import androidx.lifecycle.C0508l;
import androidx.lifecycle.compose.AbstractC0498a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.animation.SpokedWheelAnimationKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.TextFieldComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.bubble.FlowBubbleUIEvent;
import com.wispr.p010ui.bubble.FlowScreenKt;
import com.wispr.p010ui.bubble.RecordingToggleResult;
import com.wispr.p010ui.bubble.usecase.FlowBubbleUseCaseImpl;
import com.wispr.p010ui.onboarding.MayRequireLeavingApp;
import com.wispr.p010ui.onboarding.OnboardingContractKt;
import com.wispr.p010ui.onboarding.OnboardingStep;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.protection.BatteryPermissionCoordinator;
import com.wispr.p010ui.view.PulsatingCircularPointerKt;
import com.wispr.shared.flow.FlowState;
import com.wispr.transcription.VoiceRecorder;
import com.wispr.util.FlowLoggerKt;
import com.wispr.util.KotlinExtensionKt;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import p000.AbstractC3839wo;
import p000.C2303f4;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3198ji;
import p000.C3203jn;
import p000.C3638rf;
import p000.C3775uz;
import p000.C3882xt;
import p000.InterfaceC3862xa;
import p000.a36;
import p000.aj4;
import p000.av3;
import p000.ay3;
import p000.b22;
import p000.b50;
import p000.ba4;
import p000.c86;
import p000.ck5;
import p000.d46;
import p000.d84;
import p000.db0;
import p000.dj4;
import p000.ec3;
import p000.ec4;
import p000.ej4;
import p000.en2;
import p000.f84;
import p000.f95;
import p000.ff1;
import p000.fp2;
import p000.g02;
import p000.g26;
import p000.g84;
import p000.gb3;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.h84;
import p000.ha4;
import p000.i13;
import p000.ih3;
import p000.ir5;
import p000.it6;
import p000.k00;
import p000.k02;
import p000.kj1;
import p000.l74;
import p000.lg1;
import p000.nf4;
import p000.nq5;
import p000.nx3;
import p000.oh3;
import p000.ol0;
import p000.p02;
import p000.q66;
import p000.q71;
import p000.q74;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.r74;
import p000.r81;
import p000.ra0;
import p000.rl0;
import p000.s74;
import p000.t05;
import p000.t40;
import p000.t56;
import p000.te6;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.u52;
import p000.uy3;
import p000.v10;
import p000.v12;
import p000.vb4;
import p000.vd3;
import p000.vo0;
import p000.vr0;
import p000.vy4;
import p000.w12;
import p000.w66;
import p000.wb3;
import p000.wg4;
import p000.wh3;
import p000.wk0;
import p000.x02;
import p000.x40;
import p000.xg1;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.yu0;
import p000.yy0;
import p000.yz1;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aO\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001aN\u0010&\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0 ¢\u0006\u0002\b\"H\u0001¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010)\u001a\u00020\tH\u0003¢\u0006\u0004\b)\u0010*\u001a)\u0010/\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100\"\u0014\u00102\u001a\u0002018\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106\"\u0017\u00108\u001a\u0002048\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010:\"\u0014\u0010;\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00106\"\u0014\u0010<\u001a\u0002018\u0000X\u0080T¢\u0006\u0006\n\u0004\b<\u00103¨\u0006E²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\u000e\u0010@\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\f\u0010C\u001a\u00020B8\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020B8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;", "step", "Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel;", "viewModel", "Laj4;", "micPermissionState", "Lkotlin/Function0;", "", "launchAudioRequest", "Lcom/wispr/transcription/VoiceRecorder;", "voiceRecorder", "Landroid/content/Context;", "context", "OnboardingTryItYourselfComposable", "(Lav3;Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel;Laj4;Lkotlin/jvm/functions/Function0;Lcom/wispr/transcription/VoiceRecorder;Landroid/content/Context;Lyo0;II)V", "Ldj4;", "micPermissionStatus", "", "micReqCount", "", "shouldShowTiyFlowBubble", "(Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;Ldj4;I)Z", "TiyBubblePulsar", "(Lcom/wispr/ui/onboarding/OnboardingStep$TIYOnboardingStep;Landroid/content/Context;Lyo0;I)V", "Lhi;", "coachText", "Lxa;", "horizontalAlignment", "La36;", "coachTextAlign", "Lkotlin/Function1;", "Lrl0;", "Lrq1;", "content", "TiyFlowBubbleColumn-UvT535Q", "(Lhi;Lav3;Lxa;ILu52;Lyo0;II)V", "TiyFlowBubbleColumn", "TiyPulsatingPointer", "(Landroid/content/Context;Lyo0;I)V", "TiyTapOutsideRipple", "(Lyo0;I)V", "Lyz1;", "focusManager", "Lnq5;", "keyboardController", "handlePTTCompleted", "(Lcom/wispr/ui/onboarding/viewmodel/OnboardingViewModel;Lyz1;Lnq5;)V", "", "REP_NUDGE_PULSAR_DELAY_MS", "J", "Lbf1;", "bubbleContainerSize", "F", "pulsatingCircleRadius", "startPaddingForPTTButton", "getStartPaddingForPTTButton", "()F", "actionButtonTopPadding", "TRANSCRIBE_TIMEOUT_MS", "Lcom/wispr/shared/flow/FlowState;", "flowState", "isPTTTutorialLatest", "showTapOnceMessage", "showPulsar", "", "rippleRadius", "rippleAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingTryItYourselfComposableKt {
    private static final long REP_NUDGE_PULSAR_DELAY_MS = 5000;
    public static final long TRANSCRIBE_TIMEOUT_MS = 10000;
    private static final float bubbleContainerSize = DimenKt.getFlowBubbleShadowElevation() + (DimenKt.getFlowBubbleHeight() - DimenKt.getFlowBubbleIconPadding());
    private static final float pulsatingCircleRadius = (DimenKt.getFlowBubbleHeight() - DimenKt.getFlowBubbleShadowElevation()) * 2.0f;
    private static final float startPaddingForPTTButton = DimenKt.getFlowBubbleShadowElevation() + (DimenKt.getFlowBubbleIconPadding() + (DimenKt.getFlowBubbleHeight() * 2.0f));
    private static final float actionButtonTopPadding = DimenKt.getFlowBubbleShadowElevation() + (DimenKt.getFlowBubbleHeight() - (DimenKt.getButtonComponentHeight() / 2.0f));

    /* JADX WARN: Code restructure failed: missing block: B:169:0x052b, code lost:
    
        if (r3.m11836h(r1) != false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0869, code lost:
    
        if (r2 == r1) goto L320;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OnboardingTryItYourselfComposable(av3 av3Var, OnboardingStep.TIYOnboardingStep tIYOnboardingStep, OnboardingViewModel onboardingViewModel, aj4 aj4Var, Function0<Unit> function0, VoiceRecorder voiceRecorder, Context context, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        OnboardingStep.TIYOnboardingStep tIYOnboardingStep2;
        aj4 aj4Var2;
        Context context2;
        Function0<Unit> function02;
        VoiceRecorder voiceRecorder2;
        OnboardingViewModel onboardingViewModel2;
        av3 av3Var3;
        gp0 gp0Var;
        int i5;
        Object obj;
        boolean z;
        xu3 xu3Var;
        int i6;
        Function2 function2;
        g02 g02Var;
        OnboardingViewModel onboardingViewModel3;
        boolean z2;
        boolean m11832f;
        Object m11815Q;
        uy3 uy3Var;
        Function2 function22;
        Function1 function1;
        Function0 function03;
        Function2 function23;
        Activity activity;
        C0508l c0508l;
        g02 g02Var2;
        Function2 function24;
        Function2 function25;
        av3 av3Var4;
        boolean z3;
        int i7;
        int i8;
        q66 q66Var;
        boolean m11834g;
        Object obj2;
        Function1 function12;
        OnboardingStep.TIYOnboardingStep tIYOnboardingStep3;
        uy3 uy3Var2;
        uy3 uy3Var3;
        Context context3;
        gp0 gp0Var2;
        Object m11815Q2;
        dj4 status;
        nq5 nq5Var;
        boolean m11832f2;
        Object c2129xb6c4298f;
        xu3 xu3Var2;
        Function2 function26;
        Function1 function13;
        Object obj3;
        dj4 dj4Var;
        gp0 gp0Var3;
        boolean z4;
        nq5 nq5Var2;
        boolean z5;
        boolean m11834g2;
        Object obj4;
        uy3 uy3Var4;
        boolean m11834g3;
        Object m11815Q3;
        boolean z6;
        TiyMockChrome tiyMockChrome;
        float f;
        v10 v10Var = g26.f18678L;
        v10 v10Var2 = g26.f18716v;
        tIYOnboardingStep.getClass();
        onboardingViewModel.getClass();
        aj4Var.getClass();
        function0.getClass();
        voiceRecorder.getClass();
        context.getClass();
        gp0 gp0Var4 = (gp0) yo0Var;
        gp0Var4.m11835g0(-1178461890);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            av3Var2 = av3Var;
        } else if ((i & 6) == 0) {
            av3Var2 = av3Var;
            i3 = (gp0Var4.m11832f(av3Var2) ? 4 : 2) | i;
        } else {
            av3Var2 = av3Var;
            i3 = i;
        }
        int i10 = i3;
        if ((i & 48) == 0) {
            i4 = i10 | ((i & 64) == 0 ? gp0Var4.m11832f(tIYOnboardingStep) : gp0Var4.m11836h(tIYOnboardingStep) ? 32 : 16);
        } else {
            i4 = i10;
        }
        if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? gp0Var4.m11832f(onboardingViewModel) : gp0Var4.m11836h(onboardingViewModel) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= gp0Var4.m11832f(aj4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= gp0Var4.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= gp0Var4.m11836h(voiceRecorder) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        if ((1572864 & i) == 0) {
            i4 |= gp0Var4.m11836h(context) ? 1048576 : 524288;
        }
        int i11 = i4;
        if (gp0Var4.m11817V(i11 & 1, (i11 & 599187) != 599186)) {
            xu3 xu3Var3 = xu3.f42743d;
            av3 av3Var5 = i9 != 0 ? xu3Var3 : av3Var2;
            uy3 m1665b = AbstractC0498a.m1665b(onboardingViewModel.getFlowBubbleUseCase().getFlowStateFlow(), gp0Var4, 0);
            uy3 m1665b2 = AbstractC0498a.m1665b(onboardingViewModel.getMicRequestCount(), gp0Var4, 0);
            C0508l m1669a = AbstractC0510n.m1669a((ec3) gp0Var4.m11840j(oh3.f33445a));
            Activity activity2 = (Activity) gp0Var4.m11840j(ih3.f21578a);
            boolean z7 = ((Configuration) gp0Var4.m11840j(AbstractC0415g.f4836a)).fontScale > 1.0f;
            int i12 = i11 & 896;
            boolean m11836h = gp0Var4.m11836h(voiceRecorder) | gp0Var4.m11836h(context) | (i12 == 256 || ((i11 & 512) != 0 && gp0Var4.m11836h(onboardingViewModel)));
            Object m11815Q4 = gp0Var4.m11815Q();
            Object obj5 = xo0.f42596a;
            if (m11836h || m11815Q4 == obj5) {
                m11815Q4 = new C2122x268f9ad(voiceRecorder, context, onboardingViewModel, null);
                gp0Var4.m11851o0(m11815Q4);
            }
            tj1.m19490d(gp0Var4, voiceRecorder, (Function2) m11815Q4);
            FlowLoggerKt.logd("OnboardingTryItYourselfComposable", "#onboarding #tiy step = " + tIYOnboardingStep);
            boolean z8 = tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep;
            b50 b50Var = b50.f7459a;
            if (z8) {
                gp0Var4.m11831e0(-494267200);
                av3 then = av3Var5.then(AbstractC0119b.f2069c);
                qn3 m20769d = x40.m20769d(v10Var2, false);
                int hashCode = Long.hashCode(gp0Var4.f19555T);
                gj4 m11844l = gp0Var4.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var4, then);
                vo0.f40536a.getClass();
                Function0 function04 = C0370d.f4407b;
                gp0Var4.m11839i0();
                if (gp0Var4.f19554S) {
                    gp0Var4.m11842k(function04);
                } else {
                    gp0Var4.m11857r0();
                }
                ha4.m12129z(gp0Var4, m20769d, C0370d.f4412g);
                ha4.m12129z(gp0Var4, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var4, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var4, C0370d.f4416k);
                ha4.m12129z(gp0Var4, m1010d, C0370d.f4409d);
                av3 mo85a = b50Var.mo85a(xu3Var3, v10Var);
                C2317fi c2317fi = new C2317fi();
                c2317fi.m10549c("You can also\n");
                c2317fi.m10554h(new ir5(0L, 0L, b22.f7394N, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
                c2317fi.m10549c("\"Press and Hold\"");
                c2317fi.m10550d();
                c2317fi.m10549c("\nthe Flow Bubble");
                h76.m12056e(c2317fi.m10555i(), mo85a, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, null, c86.m2902a(TypeKt.getH1MobileStyle(), 0L, ba4.m2351j(24), b22.f7392L, null, 0L, ba4.m2351j(32), null, 16646137), gp0Var4, 0, 0, 261116);
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(b50Var.mo85a(xu3Var3, g26.f18681O));
                boolean z9 = ((i11 & 7168) == 2048) | (i12 == 256 || ((i11 & 512) != 0 && gp0Var4.m11836h(onboardingViewModel)));
                Object m11815Q5 = gp0Var4.m11815Q();
                Object obj6 = m11815Q5;
                if (z9 || m11815Q5 == obj5) {
                    p02 p02Var = new p02(21);
                    p02Var.f34144e = onboardingViewModel;
                    p02Var.f34145i = aj4Var;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(p02Var);
                    obj6 = p02Var;
                }
                ButtonComponentsKt.OnboardingButton(maxWidth360dp, false, "Try it out", (Function0) obj6, gp0Var4, 384, 2);
                gp0Var4.m11854q(true);
                gp0Var4.m11854q(false);
                function02 = function0;
                voiceRecorder2 = voiceRecorder;
                context2 = context;
                av3Var3 = av3Var5;
                tIYOnboardingStep2 = tIYOnboardingStep;
                aj4Var2 = aj4Var;
                gp0Var = gp0Var4;
                onboardingViewModel2 = onboardingViewModel;
            } else {
                gp0Var4.m11831e0(-492063689);
                nq5 nq5Var3 = (nq5) gp0Var4.m11840j(AbstractC0421m.f4878p);
                yz1 yz1Var = (yz1) gp0Var4.m11840j(AbstractC0421m.f4871i);
                FillElement fillElement = AbstractC0119b.f2069c;
                av3 then2 = av3Var5.then(fillElement);
                av3 av3Var6 = av3Var5;
                qn3 m20769d2 = x40.m20769d(v10Var2, false);
                int hashCode2 = Long.hashCode(gp0Var4.f19555T);
                gj4 m11844l2 = gp0Var4.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var4, then2);
                vo0.f40536a.getClass();
                Function0 function05 = C0370d.f4407b;
                gp0Var4.m11839i0();
                if (gp0Var4.f19554S) {
                    gp0Var4.m11842k(function05);
                } else {
                    gp0Var4.m11857r0();
                }
                Function2 function27 = C0370d.f4412g;
                ha4.m12129z(gp0Var4, m20769d2, function27);
                Function2 function28 = C0370d.f4411f;
                ha4.m12129z(gp0Var4, m11844l2, function28);
                Integer valueOf = Integer.valueOf(hashCode2);
                Function2 function29 = C0370d.f4415j;
                ha4.m12122s(gp0Var4, valueOf, function29);
                Function1 function14 = C0370d.f4416k;
                ha4.m12126w(gp0Var4, function14);
                Function2 function210 = C0370d.f4409d;
                ha4.m12129z(gp0Var4, m1010d2, function210);
                boolean z10 = tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep;
                uy3 m989k = AbstractC0302h.m989k(Boolean.valueOf(z10), gp0Var4);
                Objects.checkIndex(0, 6);
                char c = tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep ? (char) 0 : tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep ? (char) 1 : tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep ? (char) 2 : tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep ? (char) 3 : tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep ? (char) 4 : (char) 65534;
                boolean z11 = c == 0 || c == 1 || c == 2 || c == 3 || c == 4;
                int i13 = i11 & 112;
                boolean m11836h2 = (i13 == 32 || ((i11 & 64) != 0 && gp0Var4.m11836h(tIYOnboardingStep))) | (i12 == 256 || ((i11 & 512) != 0 && gp0Var4.m11836h(onboardingViewModel))) | gp0Var4.m11836h(yz1Var) | gp0Var4.m11832f(nq5Var3);
                Object m11815Q6 = gp0Var4.m11815Q();
                if (m11836h2 || m11815Q6 == obj5) {
                    i5 = i13;
                    C3203jn c3203jn = new C3203jn(11);
                    c3203jn.f25945w = tIYOnboardingStep;
                    c3203jn.f25942e = onboardingViewModel;
                    c3203jn.f25944v = yz1Var;
                    c3203jn.f25943i = nq5Var3;
                    VarHandle.storeStoreFence();
                    gp0Var4.m11851o0(c3203jn);
                    obj = c3203jn;
                } else {
                    i5 = i13;
                    obj = m11815Q6;
                }
                Function0 function06 = (Function0) obj;
                boolean z12 = tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep;
                if (z12) {
                    gp0Var4.m11831e0(235764553);
                    Unit unit = Unit.f27308a;
                    boolean m11836h3 = gp0Var4.m11836h(yz1Var) | gp0Var4.m11832f(nq5Var3);
                    Object m11815Q7 = gp0Var4.m11815Q();
                    if (m11836h3 || m11815Q7 == obj5) {
                        z = z12;
                        m11815Q7 = new C2123xc2d75fc(yz1Var, nq5Var3, null);
                        gp0Var4.m11851o0(m11815Q7);
                    } else {
                        z = z12;
                    }
                    tj1.m19490d(gp0Var4, unit, (Function2) m11815Q7);
                    gp0Var4.m11854q(false);
                } else {
                    z = z12;
                    gp0Var4.m11831e0(235923118);
                    gp0Var4.m11854q(false);
                }
                Object m11815Q8 = gp0Var4.m11815Q();
                if (m11815Q8 == obj5) {
                    m11815Q8 = t40.m19335d();
                    gp0Var4.m11851o0(m11815Q8);
                }
                av3 m480b = AbstractC0074e.m480b(fillElement, (ay3) m11815Q8, null, z11, null, function06, 24);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var4, 48);
                int hashCode3 = Long.hashCode(gp0Var4.f19555T);
                gj4 m11844l3 = gp0Var4.m11844l();
                av3 m1010d3 = AbstractC0308b.m1010d(gp0Var4, m480b);
                gp0Var4.m11839i0();
                if (gp0Var4.f19554S) {
                    gp0Var4.m11842k(function05);
                } else {
                    gp0Var4.m11857r0();
                }
                ha4.m12129z(gp0Var4, m17638a, function27);
                ha4.m12129z(gp0Var4, m11844l3, function28);
                db0.m9173w(hashCode3, gp0Var4, function29, gp0Var4, function14);
                ha4.m12129z(gp0Var4, m1010d3, function210);
                if (onboardingViewModel.isTiyPttRevampArm()) {
                    xu3Var = xu3Var3;
                    i6 = 0;
                    gp0Var4.m11831e0(-2031799964);
                    gp0Var4.m11854q(false);
                } else {
                    gp0Var4.m11831e0(-2031885493);
                    xu3Var = xu3Var3;
                    nf4.m16947b(gp0Var4, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22712getMediumD9Ej5fM()));
                    i6 = 0;
                    gp0Var4.m11854q(false);
                }
                q66 m20011E = vb4.m20011E(null, gp0Var4, i6, 3);
                Object m11815Q9 = gp0Var4.m11815Q();
                if (m11815Q9 == obj5) {
                    m11815Q9 = AbstractC0302h.m985g(Boolean.FALSE);
                    gp0Var4.m11851o0(m11815Q9);
                }
                uy3 uy3Var5 = (uy3) m11815Q9;
                Object m11815Q10 = gp0Var4.m11815Q();
                if (m11815Q10 == obj5) {
                    m11815Q10 = new g02();
                    gp0Var4.m11851o0(m11815Q10);
                }
                g02 g02Var3 = (g02) m11815Q10;
                if (z11) {
                    gp0Var4.m11831e0(-2031451431);
                    Unit unit2 = Unit.f27308a;
                    boolean m11832f3 = gp0Var4.m11832f(m20011E) | gp0Var4.m11832f(function06);
                    function2 = function27;
                    Object m11815Q11 = gp0Var4.m11815Q();
                    if (m11832f3 || m11815Q11 == obj5) {
                        g02Var = g02Var3;
                        m11815Q11 = new C2124xb6c41a8b(m20011E, function06, null);
                        gp0Var4.m11851o0(m11815Q11);
                    } else {
                        g02Var = g02Var3;
                    }
                    tj1.m19490d(gp0Var4, unit2, (Function2) m11815Q11);
                    gp0Var4.m11854q(false);
                } else {
                    function2 = function27;
                    g02Var = g02Var3;
                    gp0Var4.m11831e0(-2031010332);
                    gp0Var4.m11854q(false);
                }
                Unit unit3 = Unit.f27308a;
                if (i12 != 256) {
                    if ((i11 & 512) != 0) {
                        onboardingViewModel3 = onboardingViewModel;
                    } else {
                        onboardingViewModel3 = onboardingViewModel;
                    }
                    z2 = false;
                    m11832f = z2 | gp0Var4.m11832f(m989k) | gp0Var4.m11832f(m20011E) | gp0Var4.m11836h(context);
                    m11815Q = gp0Var4.m11815Q();
                    if (!m11832f || m11815Q == obj5) {
                        uy3Var = m1665b;
                        function22 = function210;
                        function1 = function14;
                        function03 = function05;
                        function23 = function29;
                        activity = activity2;
                        c0508l = m1669a;
                        g02Var2 = g02Var;
                        function24 = function2;
                        function25 = function28;
                        av3Var4 = av3Var6;
                        z3 = z10;
                        i7 = y13.f42929j;
                        i8 = i12;
                        q66Var = m20011E;
                        m11815Q = new C2125xb6c41e4c(onboardingViewModel3, q66Var, m989k, context, null);
                        gp0Var4.m11851o0(m11815Q);
                    } else {
                        uy3Var = m1665b;
                        q66Var = m20011E;
                        function22 = function210;
                        function1 = function14;
                        function03 = function05;
                        function23 = function29;
                        activity = activity2;
                        c0508l = m1669a;
                        g02Var2 = g02Var;
                        function24 = function2;
                        function25 = function28;
                        av3Var4 = av3Var6;
                        z3 = z10;
                        i7 = y13.f42929j;
                        i8 = i12;
                    }
                    tj1.m19490d(gp0Var4, unit3, (Function2) m11815Q);
                    int i14 = i11 & 7168;
                    m11834g = (i8 != i7 || ((i11 & 512) != 0 && gp0Var4.m11836h(onboardingViewModel3))) | gp0Var4.m11834g(z3) | (i14 != 2048);
                    Object m11815Q12 = gp0Var4.m11815Q();
                    if (!m11834g || m11815Q12 == obj5) {
                        C3638rf c3638rf = new C3638rf(3);
                        c3638rf.f36463i = uy3Var5;
                        c3638rf.f36464v = onboardingViewModel3;
                        c3638rf.f36462e = z3;
                        c3638rf.f36465w = aj4Var;
                        VarHandle.storeStoreFence();
                        gp0Var4.m11851o0(c3638rf);
                        obj2 = c3638rf;
                    } else {
                        obj2 = m11815Q12;
                    }
                    function12 = (Function1) obj2;
                    if (onboardingViewModel3.isTiyPttRevampArm() || z3) {
                        tIYOnboardingStep3 = tIYOnboardingStep;
                        uy3Var2 = m989k;
                        uy3Var3 = uy3Var5;
                        context3 = context;
                        onboardingViewModel2 = onboardingViewModel3;
                        gp0Var4.m11831e0(-2025915978);
                        av3 m20204G = vr0.m20204G(nx3.m17278w(AbstractC0119b.m626e(fp2.m11344y(xu3Var, g02Var2), 1.0f), ThemeKt.getDefaultLargeRoundedCornerShape()), function12);
                        t56 t56Var = new t56(!z7 ? 1 : 3, 1, 0);
                        ComposableSingletons$OnboardingTryItYourselfComposableKt composableSingletons$OnboardingTryItYourselfComposableKt = ComposableSingletons$OnboardingTryItYourselfComposableKt.INSTANCE;
                        TextFieldComponentsKt.InputTextField(m20204G, q66Var, false, t56Var, null, null, null, composableSingletons$OnboardingTryItYourselfComposableKt.m22863getLambda$2077029141$ui(), composableSingletons$OnboardingTryItYourselfComposableKt.getLambda$1802890570$ui(), composableSingletons$OnboardingTryItYourselfComposableKt.getLambda$1387842985$ui(), null, gp0Var4, 918552576, 0, 1140);
                        gp0Var2 = gp0Var4;
                        gp0Var2.m11854q(false);
                    } else {
                        gp0Var4.m11831e0(-2027785898);
                        TiyMockChrome tiyMockChrome2 = TiyMockChrome.WHATSAPP;
                        av3 maxWidth360dp2 = ModifierExtensionKt.maxWidth360dp(xu3Var);
                        if (z) {
                            tiyMockChrome = tiyMockChrome2;
                            f = 0.4f;
                        } else {
                            tiyMockChrome = tiyMockChrome2;
                            f = 1.0f;
                        }
                        av3 m21732g = zx6.m21732g(maxWidth360dp2, f);
                        kj1 kj1Var = new kj1(2);
                        kj1Var.f27066v = g02Var2;
                        kj1Var.f27064e = z;
                        kj1Var.f27067w = q66Var;
                        kj1Var.f27065i = function12;
                        kj1Var.f27062A = tIYOnboardingStep;
                        VarHandle.storeStoreFence();
                        C0303a m12497E = i13.m12497E(1417112741, kj1Var, gp0Var4);
                        tIYOnboardingStep3 = tIYOnboardingStep;
                        uy3Var2 = m989k;
                        uy3Var3 = uy3Var5;
                        context3 = context;
                        onboardingViewModel2 = onboardingViewModel3;
                        OnboardingTiyValueRepComposableKt.TiyAppMockCard(tiyMockChrome, m21732g, m12497E, gp0Var4, 390, 0);
                        gp0Var4.m11854q(false);
                        gp0Var2 = gp0Var4;
                    }
                    if (z3) {
                        gp0Var2.m11831e0(-2024543484);
                        gp0Var2.m11854q(false);
                    } else {
                        gp0Var2.m11831e0(-2024696283);
                        Object m11815Q13 = gp0Var2.m11815Q();
                        if (m11815Q13 == obj5) {
                            m11815Q13 = new C2128xb6c425ce(g02Var2, null);
                            gp0Var2.m11851o0(m11815Q13);
                        }
                        tj1.m19490d(gp0Var2, "InitialFocusOnTextField", (Function2) m11815Q13);
                        gp0Var2.m11854q(false);
                    }
                    m11815Q2 = gp0Var2.m11815Q();
                    if (m11815Q2 == obj5) {
                        m11815Q2 = Boolean.valueOf(ej4.m10074a(aj4Var.getStatus()));
                        gp0Var2.m11851o0(m11815Q2);
                    }
                    boolean booleanValue = ((Boolean) m11815Q2).booleanValue();
                    status = aj4Var.getStatus();
                    C0508l c0508l2 = c0508l;
                    boolean m11834g4 = (i14 != 2048) | gp0Var2.m11834g(z3) | (i8 != 256 || ((i11 & 512) != 0 && gp0Var2.m11836h(onboardingViewModel2))) | gp0Var2.m11836h(c0508l2) | gp0Var2.m11836h(voiceRecorder) | gp0Var2.m11836h(context3) | (i5 != 32 || ((i11 & 64) != 0 && gp0Var2.m11836h(tIYOnboardingStep3)));
                    nq5Var = nq5Var3;
                    m11832f2 = m11834g4 | gp0Var2.m11832f(nq5Var);
                    Object m11815Q14 = gp0Var2.m11815Q();
                    if (!m11832f2 || m11815Q14 == obj5) {
                        OnboardingViewModel onboardingViewModel4 = onboardingViewModel2;
                        Context context4 = context3;
                        xu3Var2 = xu3Var;
                        function26 = function22;
                        function13 = function1;
                        g02 g02Var4 = g02Var2;
                        obj3 = obj5;
                        dj4Var = status;
                        gp0Var3 = gp0Var2;
                        z4 = z3;
                        OnboardingStep.TIYOnboardingStep tIYOnboardingStep4 = tIYOnboardingStep3;
                        c2129xb6c4298f = new C2129xb6c4298f(aj4Var, booleanValue, z4, onboardingViewModel4, c0508l2, tIYOnboardingStep4, uy3Var3, g02Var4, nq5Var, voiceRecorder, context4, null);
                        tIYOnboardingStep2 = tIYOnboardingStep4;
                        nq5Var = nq5Var;
                        context2 = context4;
                        aj4Var2 = aj4Var;
                        voiceRecorder2 = voiceRecorder;
                        onboardingViewModel2 = onboardingViewModel4;
                        gp0Var3.m11851o0(c2129xb6c4298f);
                    } else {
                        function26 = function22;
                        function13 = function1;
                        dj4Var = status;
                        z4 = z3;
                        obj3 = obj5;
                        context2 = context3;
                        aj4Var2 = aj4Var;
                        gp0Var3 = gp0Var2;
                        c2129xb6c4298f = m11815Q14;
                        xu3Var2 = xu3Var;
                        voiceRecorder2 = voiceRecorder;
                        tIYOnboardingStep2 = tIYOnboardingStep3;
                    }
                    tj1.m19490d(gp0Var3, dj4Var, (Function2) c2129xb6c4298f);
                    DpSize dpSize = DpSize.INSTANCE;
                    xp5.m20989u(dpSize, xu3Var2, gp0Var3);
                    if (tIYOnboardingStep2 instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) {
                        nq5Var2 = nq5Var;
                        gp0Var3.m11831e0(-2021309502);
                        gp0Var3.m11854q(false);
                    } else {
                        gp0Var3.m11831e0(-2021801565);
                        if (onboardingViewModel2.isTiyPttRevampArm()) {
                            nq5Var2 = nq5Var;
                            z6 = false;
                            gp0Var3.m11831e0(-2021361148);
                            gp0Var3.m11854q(false);
                        } else {
                            gp0Var3.m11831e0(-2021744587);
                            av3 m626e = AbstractC0119b.m626e(xu3Var2, 1.0f);
                            qn3 m20769d3 = x40.m20769d(v10Var2, false);
                            nq5Var2 = nq5Var;
                            int hashCode4 = Long.hashCode(gp0Var3.f19555T);
                            gj4 m11844l4 = gp0Var3.m11844l();
                            av3 m1010d4 = AbstractC0308b.m1010d(gp0Var3, m626e);
                            gp0Var3.m11839i0();
                            if (gp0Var3.f19554S) {
                                gp0Var3.m11842k(function03);
                            } else {
                                gp0Var3.m11857r0();
                            }
                            ha4.m12129z(gp0Var3, m20769d3, function24);
                            ha4.m12129z(gp0Var3, m11844l4, function25);
                            db0.m9173w(hashCode4, gp0Var3, function23, gp0Var3, function13);
                            ha4.m12129z(gp0Var3, m1010d4, function26);
                            h76.m12056e(((OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) tIYOnboardingStep2).getHintMessage(), b50Var.mo85a(xu3Var2, v10Var), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, TypeKt.getH1MobileStyle(), gp0Var3, 0, 0, 262140);
                            gp0Var3.m11854q(true);
                            z6 = false;
                            gp0Var3.m11854q(false);
                        }
                        gp0Var3.m11854q(z6);
                    }
                    nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize.m22712getMediumD9Ej5fM()));
                    gp0Var3.m11854q(true);
                    z5 = (onboardingViewModel2.isTiyPttRevampArm() || z4 || !(tIYOnboardingStep2 instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep)) ? false : true;
                    m11834g2 = gp0Var3.m11834g(z5);
                    Object m11815Q15 = gp0Var3.m11815Q();
                    if (m11834g2) {
                        obj4 = obj3;
                    } else {
                        obj4 = obj3;
                    }
                    m11815Q15 = AbstractC0302h.m985g(Boolean.FALSE);
                    gp0Var3.m11851o0(m11815Q15);
                    uy3Var4 = (uy3) m11815Q15;
                    Boolean valueOf2 = Boolean.valueOf(z5);
                    m11834g3 = gp0Var3.m11834g(z5) | gp0Var3.m11832f(uy3Var4);
                    m11815Q3 = gp0Var3.m11815Q();
                    if (!m11834g3 || m11815Q3 == obj4) {
                        m11815Q3 = new C2130xc2d813f(uy3Var4, z5, null);
                        gp0Var3.m11851o0(m11815Q3);
                    }
                    tj1.m19490d(gp0Var3, valueOf2, (Function2) m11815Q3);
                    C2443hi message = (z5 || !OnboardingTryItYourselfComposable$lambda$4$6(uy3Var4)) ? tIYOnboardingStep2.getMessage() : OnboardingContractKt.buildTapOnceMessage();
                    yy0 yy0Var = new yy0(1);
                    yy0Var.f43895v = tIYOnboardingStep2;
                    yy0Var.f43896w = aj4Var2;
                    yy0Var.f43881A = onboardingViewModel2;
                    yy0Var.f43882B = context2;
                    yy0Var.f43883L = activity;
                    yy0Var.f43884M = uy3Var;
                    yy0Var.f43893e = z4;
                    yy0Var.f43885N = m1665b2;
                    av3Var3 = av3Var4;
                    yy0Var.f43886O = av3Var3;
                    yy0Var.f43887P = voiceRecorder2;
                    yy0Var.f43888Q = c0508l2;
                    yy0Var.f43889R = uy3Var2;
                    yy0Var.f43890S = yz1Var;
                    yy0Var.f43891T = nq5Var2;
                    function02 = function0;
                    yy0Var.f43894i = function02;
                    VarHandle.storeStoreFence();
                    gp0 gp0Var5 = gp0Var3;
                    m22868TiyFlowBubbleColumnUvT535Q(message, null, null, 0, i13.m12497E(-274605153, yy0Var, gp0Var3), gp0Var5, 24576, 14);
                    gp0 gp0Var6 = gp0Var5;
                    gp0Var6.m11854q(true);
                    gp0Var6.m11854q(false);
                    gp0Var = gp0Var6;
                } else {
                    onboardingViewModel3 = onboardingViewModel;
                }
                z2 = true;
                m11832f = z2 | gp0Var4.m11832f(m989k) | gp0Var4.m11832f(m20011E) | gp0Var4.m11836h(context);
                m11815Q = gp0Var4.m11815Q();
                if (m11832f) {
                }
                uy3Var = m1665b;
                function22 = function210;
                function1 = function14;
                function03 = function05;
                function23 = function29;
                activity = activity2;
                c0508l = m1669a;
                g02Var2 = g02Var;
                function24 = function2;
                function25 = function28;
                av3Var4 = av3Var6;
                z3 = z10;
                i7 = y13.f42929j;
                i8 = i12;
                q66Var = m20011E;
                m11815Q = new C2125xb6c41e4c(onboardingViewModel3, q66Var, m989k, context, null);
                gp0Var4.m11851o0(m11815Q);
                tj1.m19490d(gp0Var4, unit3, (Function2) m11815Q);
                int i142 = i11 & 7168;
                m11834g = (i8 != i7 || ((i11 & 512) != 0 && gp0Var4.m11836h(onboardingViewModel3))) | gp0Var4.m11834g(z3) | (i142 != 2048);
                Object m11815Q122 = gp0Var4.m11815Q();
                if (m11834g) {
                }
                C3638rf c3638rf2 = new C3638rf(3);
                c3638rf2.f36463i = uy3Var5;
                c3638rf2.f36464v = onboardingViewModel3;
                c3638rf2.f36462e = z3;
                c3638rf2.f36465w = aj4Var;
                VarHandle.storeStoreFence();
                gp0Var4.m11851o0(c3638rf2);
                obj2 = c3638rf2;
                function12 = (Function1) obj2;
                if (onboardingViewModel3.isTiyPttRevampArm()) {
                }
                tIYOnboardingStep3 = tIYOnboardingStep;
                uy3Var2 = m989k;
                uy3Var3 = uy3Var5;
                context3 = context;
                onboardingViewModel2 = onboardingViewModel3;
                gp0Var4.m11831e0(-2025915978);
                av3 m20204G2 = vr0.m20204G(nx3.m17278w(AbstractC0119b.m626e(fp2.m11344y(xu3Var, g02Var2), 1.0f), ThemeKt.getDefaultLargeRoundedCornerShape()), function12);
                t56 t56Var2 = new t56(!z7 ? 1 : 3, 1, 0);
                ComposableSingletons$OnboardingTryItYourselfComposableKt composableSingletons$OnboardingTryItYourselfComposableKt2 = ComposableSingletons$OnboardingTryItYourselfComposableKt.INSTANCE;
                TextFieldComponentsKt.InputTextField(m20204G2, q66Var, false, t56Var2, null, null, null, composableSingletons$OnboardingTryItYourselfComposableKt2.m22863getLambda$2077029141$ui(), composableSingletons$OnboardingTryItYourselfComposableKt2.getLambda$1802890570$ui(), composableSingletons$OnboardingTryItYourselfComposableKt2.getLambda$1387842985$ui(), null, gp0Var4, 918552576, 0, 1140);
                gp0Var2 = gp0Var4;
                gp0Var2.m11854q(false);
                if (z3) {
                }
                m11815Q2 = gp0Var2.m11815Q();
                if (m11815Q2 == obj5) {
                }
                boolean booleanValue2 = ((Boolean) m11815Q2).booleanValue();
                status = aj4Var.getStatus();
                C0508l c0508l22 = c0508l;
                boolean m11834g42 = (i142 != 2048) | gp0Var2.m11834g(z3) | (i8 != 256 || ((i11 & 512) != 0 && gp0Var2.m11836h(onboardingViewModel2))) | gp0Var2.m11836h(c0508l22) | gp0Var2.m11836h(voiceRecorder) | gp0Var2.m11836h(context3) | (i5 != 32 || ((i11 & 64) != 0 && gp0Var2.m11836h(tIYOnboardingStep3)));
                nq5Var = nq5Var3;
                m11832f2 = m11834g42 | gp0Var2.m11832f(nq5Var);
                Object m11815Q142 = gp0Var2.m11815Q();
                if (m11832f2) {
                }
                OnboardingViewModel onboardingViewModel42 = onboardingViewModel2;
                Context context42 = context3;
                xu3Var2 = xu3Var;
                function26 = function22;
                function13 = function1;
                g02 g02Var42 = g02Var2;
                obj3 = obj5;
                dj4Var = status;
                gp0Var3 = gp0Var2;
                z4 = z3;
                OnboardingStep.TIYOnboardingStep tIYOnboardingStep42 = tIYOnboardingStep3;
                c2129xb6c4298f = new C2129xb6c4298f(aj4Var, booleanValue2, z4, onboardingViewModel42, c0508l22, tIYOnboardingStep42, uy3Var3, g02Var42, nq5Var, voiceRecorder, context42, null);
                tIYOnboardingStep2 = tIYOnboardingStep42;
                nq5Var = nq5Var;
                context2 = context42;
                aj4Var2 = aj4Var;
                voiceRecorder2 = voiceRecorder;
                onboardingViewModel2 = onboardingViewModel42;
                gp0Var3.m11851o0(c2129xb6c4298f);
                tj1.m19490d(gp0Var3, dj4Var, (Function2) c2129xb6c4298f);
                DpSize dpSize2 = DpSize.INSTANCE;
                xp5.m20989u(dpSize2, xu3Var2, gp0Var3);
                if (tIYOnboardingStep2 instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) {
                }
                nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var2, dpSize2.m22712getMediumD9Ej5fM()));
                gp0Var3.m11854q(true);
                if (onboardingViewModel2.isTiyPttRevampArm()) {
                }
                m11834g2 = gp0Var3.m11834g(z5);
                Object m11815Q152 = gp0Var3.m11815Q();
                if (m11834g2) {
                }
                m11815Q152 = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var3.m11851o0(m11815Q152);
                uy3Var4 = (uy3) m11815Q152;
                Boolean valueOf22 = Boolean.valueOf(z5);
                m11834g3 = gp0Var3.m11834g(z5) | gp0Var3.m11832f(uy3Var4);
                m11815Q3 = gp0Var3.m11815Q();
                if (!m11834g3) {
                }
                m11815Q3 = new C2130xc2d813f(uy3Var4, z5, null);
                gp0Var3.m11851o0(m11815Q3);
                tj1.m19490d(gp0Var3, valueOf22, (Function2) m11815Q3);
                if (z5) {
                }
                yy0 yy0Var2 = new yy0(1);
                yy0Var2.f43895v = tIYOnboardingStep2;
                yy0Var2.f43896w = aj4Var2;
                yy0Var2.f43881A = onboardingViewModel2;
                yy0Var2.f43882B = context2;
                yy0Var2.f43883L = activity;
                yy0Var2.f43884M = uy3Var;
                yy0Var2.f43893e = z4;
                yy0Var2.f43885N = m1665b2;
                av3Var3 = av3Var4;
                yy0Var2.f43886O = av3Var3;
                yy0Var2.f43887P = voiceRecorder2;
                yy0Var2.f43888Q = c0508l22;
                yy0Var2.f43889R = uy3Var2;
                yy0Var2.f43890S = yz1Var;
                yy0Var2.f43891T = nq5Var2;
                function02 = function0;
                yy0Var2.f43894i = function02;
                VarHandle.storeStoreFence();
                gp0 gp0Var52 = gp0Var3;
                m22868TiyFlowBubbleColumnUvT535Q(message, null, null, 0, i13.m12497E(-274605153, yy0Var2, gp0Var3), gp0Var52, 24576, 14);
                gp0 gp0Var62 = gp0Var52;
                gp0Var62.m11854q(true);
                gp0Var62.m11854q(false);
                gp0Var = gp0Var62;
            }
        } else {
            tIYOnboardingStep2 = tIYOnboardingStep;
            aj4Var2 = aj4Var;
            context2 = context;
            function02 = function0;
            voiceRecorder2 = voiceRecorder;
            onboardingViewModel2 = onboardingViewModel;
            gp0Var4.m11820Y();
            av3Var3 = av3Var2;
            gp0Var = gp0Var4;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3882xt c3882xt = new C3882xt(7);
            c3882xt.f42697e = av3Var3;
            c3882xt.f42698i = tIYOnboardingStep2;
            c3882xt.f42699v = onboardingViewModel2;
            c3882xt.f42691A = aj4Var2;
            c3882xt.f42700w = function02;
            c3882xt.f42692B = voiceRecorder2;
            c3882xt.f42695N = context2;
            c3882xt.f42693L = i;
            c3882xt.f42694M = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3882xt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlowState OnboardingTryItYourselfComposable$lambda$0(zt5 zt5Var) {
        return (FlowState) zt5Var.getValue();
    }

    private static final int OnboardingTryItYourselfComposable$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$3$1$0(OnboardingViewModel onboardingViewModel, aj4 aj4Var) {
        onboardingViewModel.onPrePTTNoticeAcknowledged(aj4Var.getStatus());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OnboardingTryItYourselfComposable$lambda$4$0(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$1$0(OnboardingStep.TIYOnboardingStep tIYOnboardingStep, OnboardingViewModel onboardingViewModel, yz1 yz1Var, nq5 nq5Var) {
        Objects.checkIndex(0, 6);
        if (tIYOnboardingStep != null) {
            if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep) {
                onboardingViewModel.finishBasicTutorial();
            } else if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep) {
                yz1.m21442a(yz1Var);
                onboardingViewModel.onTextFieldUnfocused(false);
            } else if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep) {
                onboardingViewModel.finishTeachLane();
            } else if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep) {
                handlePTTCompleted(onboardingViewModel, yz1Var, nq5Var);
            } else if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep) {
                onboardingViewModel.finishBothTutorials();
            }
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$4$4$0(uy3 uy3Var, OnboardingViewModel onboardingViewModel, boolean z, aj4 aj4Var, k02 k02Var) {
        k02Var.getClass();
        FocusStateImpl focusStateImpl = (FocusStateImpl) k02Var;
        uy3Var.setValue(Boolean.valueOf(focusStateImpl.m1045b()));
        if (focusStateImpl.m1045b()) {
            onboardingViewModel.onTextFieldFocused(z, aj4Var.getStatus());
        } else if (!z) {
            onboardingViewModel.onTextFieldUnfocused(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$4$5(g02 g02Var, boolean z, q66 q66Var, Function1 function1, OnboardingStep.TIYOnboardingStep tIYOnboardingStep, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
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
            TextFieldComponentsKt.DocumentStyleTextField(q66Var, fp2.m11344y(xu3Var, g02Var), 0, 0, null, !z, function1, gp0Var, 0, 28);
            if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) {
                gp0Var.m11831e0(-229222473);
                h76.m12055d("Tap here", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getH1MobileStyle(), gp0Var, 6, 0, 130046);
                gp0Var = gp0Var;
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-229119677);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    private static final boolean OnboardingTryItYourselfComposable$lambda$4$6(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OnboardingTryItYourselfComposable$lambda$4$7(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9(OnboardingStep.TIYOnboardingStep tIYOnboardingStep, aj4 aj4Var, OnboardingViewModel onboardingViewModel, Context context, Activity activity, zt5 zt5Var, boolean z, zt5 zt5Var2, av3 av3Var, VoiceRecorder voiceRecorder, wb3 wb3Var, zt5 zt5Var3, yz1 yz1Var, nq5 nq5Var, Function0 function0, rl0 rl0Var, yo0 yo0Var, int i) {
        int i2;
        boolean z2;
        boolean z3;
        gp0 gp0Var;
        boolean m11832f;
        Object m11815Q;
        gp0 gp0Var2;
        rl0Var.getClass();
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11832f(rl0Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2;
        boolean z4 = (i2 & 19) != 18;
        gp0 gp0Var3 = (gp0) yo0Var;
        if (gp0Var3.m11817V(i3 & 1, z4)) {
            boolean shouldShowTiyFlowBubble = shouldShowTiyFlowBubble(tIYOnboardingStep, aj4Var.getStatus(), OnboardingTryItYourselfComposable$lambda$1(zt5Var2));
            boolean z5 = (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep) || (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep);
            boolean z6 = (tIYOnboardingStep instanceof MayRequireLeavingApp) && !ej4.m10074a(aj4Var.getStatus()) && ((MayRequireLeavingApp) tIYOnboardingStep).needAllowingExplicitly(OnboardingTryItYourselfComposable$lambda$1(zt5Var2));
            FlowLoggerKt.logd(KotlinExtensionKt.tag(rl0Var), "#tiy show: settings button? " + z6 + ", flow bubble? " + shouldShowTiyFlowBubble + ", star? " + z5);
            boolean z7 = tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep;
            xu3 xu3Var = xu3.f42743d;
            Object obj = xo0.f42596a;
            if (z7) {
                gp0Var3.m11831e0(1151951161);
                av3 m18211U = qa7.m18211U(AbstractC0119b.m639r(xu3Var, 220.0f, 0.0f, 0.0f, 14), 0.0f, actionButtonTopPadding, DimenKt.getFlowBubbleEdgeMargin(), 0.0f, 9);
                boolean m11836h = gp0Var3.m11836h(onboardingViewModel);
                Object m11815Q2 = gp0Var3.m11815Q();
                Object obj2 = m11815Q2;
                if (m11836h || m11815Q2 == obj) {
                    s74 s74Var = new s74(16);
                    s74Var.f37286e = onboardingViewModel;
                    VarHandle.storeStoreFence();
                    gp0Var3.m11851o0(s74Var);
                    obj2 = s74Var;
                }
                ButtonComponentsKt.OnboardingButton(m18211U, false, "Continue", (Function0) obj2, gp0Var3, 384, 2);
                gp0 gp0Var4 = gp0Var3;
                gp0Var4.m11854q(false);
                gp0Var2 = gp0Var4;
            } else {
                gp0 gp0Var5 = gp0Var3;
                if (z5) {
                    gp0Var5.m11831e0(1152505906);
                    boolean z8 = tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep;
                    Object m11815Q3 = gp0Var5.m11815Q();
                    if (m11815Q3 == obj) {
                        m11815Q3 = AbstractC0302h.m985g(Boolean.FALSE);
                        gp0Var5.m11851o0(m11815Q3);
                    }
                    uy3 uy3Var = (uy3) m11815Q3;
                    if (((Boolean) uy3Var.getValue()).booleanValue()) {
                        gp0Var5.m11831e0(1152736887);
                        av3 m18211U2 = qa7.m18211U(AbstractC0119b.m639r(xu3Var, 220.0f, 0.0f, 0.0f, 14), 0.0f, actionButtonTopPadding, DimenKt.getFlowBubbleEdgeMargin(), 0.0f, 9);
                        String str = z8 ? "Continue" : "Next";
                        boolean m11834g = gp0Var5.m11834g(z8) | gp0Var5.m11836h(onboardingViewModel);
                        Object m11815Q4 = gp0Var5.m11815Q();
                        Object obj3 = m11815Q4;
                        if (m11834g || m11815Q4 == obj) {
                            k00 k00Var = new k00(2);
                            k00Var.f26495e = z8;
                            k00Var.f26496i = onboardingViewModel;
                            VarHandle.storeStoreFence();
                            gp0Var5.m11851o0(k00Var);
                            obj3 = k00Var;
                        }
                        ButtonComponentsKt.OnboardingButton(m18211U2, false, str, (Function0) obj3, gp0Var5, 0, 2);
                        z3 = false;
                        gp0Var5.m11854q(false);
                    } else {
                        gp0Var5.m11831e0(1153539384);
                        nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var, DimenKt.getFlowBubbleShadowPadding()));
                        av3 m18211U3 = qa7.m18211U(xu3Var, 0.0f, 0.0f, DimenKt.getFlowBubbleShadowElevation() + (DimenKt.getFlowBubbleEdgeMargin() - DimenKt.getFlowBubbleShadowPadding()), 0.0f, 11);
                        Object m11815Q5 = gp0Var5.m11815Q();
                        Object obj4 = m11815Q5;
                        if (m11815Q5 == obj) {
                            q74 q74Var = new q74(4);
                            q74Var.f35274e = uy3Var;
                            VarHandle.storeStoreFence();
                            gp0Var5.m11851o0(q74Var);
                            obj4 = q74Var;
                        }
                        SpokedWheelAnimationKt.m22728SpokedWheelAnimationKLGhzwk(m18211U3, 0.0f, 0.0f, 0.0f, 0L, (Function0) obj4, gp0Var5, 196608, 30);
                        z3 = false;
                        gp0Var5.m11854q(false);
                    }
                    gp0Var5.m11854q(z3);
                    gp0Var2 = gp0Var5;
                } else if (z6) {
                    gp0Var5.m11831e0(1154131515);
                    av3 m18211U4 = qa7.m18211U(AbstractC0119b.m639r(xu3Var, 220.0f, 0.0f, 0.0f, 14), 0.0f, actionButtonTopPadding, DimenKt.getFlowBubbleEdgeMargin(), 0.0f, 9);
                    boolean m11836h2 = gp0Var5.m11836h(context) | gp0Var5.m11836h(activity) | ((i3 & 14) == 4);
                    Object m11815Q6 = gp0Var5.m11815Q();
                    Object obj5 = m11815Q6;
                    if (m11836h2 || m11815Q6 == obj) {
                        C2303f4 c2303f4 = new C2303f4(29);
                        c2303f4.f17708i = activity;
                        c2303f4.f17707e = rl0Var;
                        c2303f4.f17709v = context;
                        VarHandle.storeStoreFence();
                        gp0Var5.m11851o0(c2303f4);
                        obj5 = c2303f4;
                    }
                    ButtonComponentsKt.OnboardingButton(m18211U4, false, "Open Settings", (Function0) obj5, gp0Var5, 384, 2);
                    gp0Var5.m11854q(false);
                    gp0Var2 = gp0Var5;
                } else {
                    if (shouldShowTiyFlowBubble) {
                        gp0Var5.m11831e0(1155955989);
                        DpSize dpSize = DpSize.INSTANCE;
                        nf4.m16947b(gp0Var5, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                        qn3 m20769d = x40.m20769d(g26.f18716v, false);
                        int hashCode = Long.hashCode(gp0Var5.f19555T);
                        gj4 m11844l = gp0Var5.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var5, xu3Var);
                        vo0.f40536a.getClass();
                        Function0 function02 = C0370d.f4407b;
                        gp0Var5.m11839i0();
                        if (gp0Var5.f19554S) {
                            gp0Var5.m11842k(function02);
                        } else {
                            gp0Var5.m11857r0();
                        }
                        ha4.m12129z(gp0Var5, m20769d, C0370d.f4412g);
                        ha4.m12129z(gp0Var5, m11844l, C0370d.f4411f);
                        ha4.m12122s(gp0Var5, Integer.valueOf(hashCode), C0370d.f4415j);
                        ha4.m12126w(gp0Var5, C0370d.f4416k);
                        ha4.m12129z(gp0Var5, m1010d, C0370d.f4409d);
                        TiyBubblePulsar(tIYOnboardingStep, context, gp0Var5, OnboardingStep.TIYOnboardingStep.$stable);
                        if ((tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep) && ((OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep) tIYOnboardingStep).getLongPressSuccess()) {
                            gp0Var5.m11831e0(1505265662);
                            av3 m18211U5 = qa7.m18211U(av3Var, startPaddingForPTTButton, DimenKt.getFlowBubbleHeight(), 0.0f, 0.0f, 12);
                            Object m11815Q7 = gp0Var5.m11815Q();
                            if (m11815Q7 == obj) {
                                m11815Q7 = new r74(19);
                                gp0Var5.m11851o0(m11815Q7);
                            }
                            i13.m12508b(m18211U5, (Function1) m11815Q7, gp0Var5, 48);
                            gp0Var5.m11854q(false);
                        } else {
                            gp0Var5.m11831e0(1505847067);
                            gp0Var5.m11854q(false);
                        }
                        av3 m17272q = nx3.m17272q(nx3.m17279x(AbstractC0119b.m644w(xu3Var, null, 3)), wk0.f41519l, f95.m10457b(dpSize.m22711getLargeRoundedD9Ej5fM()));
                        FlowBubbleUseCaseImpl flowBubbleUseCase = onboardingViewModel.getFlowBubbleUseCase();
                        Object m11815Q8 = gp0Var5.m11815Q();
                        if (m11815Q8 == obj) {
                            m11815Q8 = new f84(0);
                            gp0Var5.m11851o0(m11815Q8);
                        }
                        u52 u52Var = (u52) m11815Q8;
                        z2 = z;
                        boolean m11836h3 = gp0Var5.m11836h(voiceRecorder) | gp0Var5.m11836h(wb3Var) | gp0Var5.m11836h(onboardingViewModel) | gp0Var5.m11832f(zt5Var3) | gp0Var5.m11832f(aj4Var) | gp0Var5.m11836h(tIYOnboardingStep) | gp0Var5.m11836h(yz1Var) | gp0Var5.m11832f(nq5Var) | gp0Var5.m11834g(z2) | gp0Var5.m11836h(context) | gp0Var5.m11832f(function0);
                        Object m11815Q9 = gp0Var5.m11815Q();
                        Object obj6 = m11815Q9;
                        if (m11836h3 || m11815Q9 == obj) {
                            g84 g84Var = new g84();
                            g84Var.f18888d = voiceRecorder;
                            g84Var.f18889e = wb3Var;
                            g84Var.f18890i = tIYOnboardingStep;
                            g84Var.f18891v = onboardingViewModel;
                            g84Var.f18892w = yz1Var;
                            g84Var.f18882A = nq5Var;
                            g84Var.f18883B = z2;
                            g84Var.f18884L = aj4Var;
                            g84Var.f18885M = function0;
                            g84Var.f18886N = zt5Var3;
                            g84Var.f18887O = context;
                            VarHandle.storeStoreFence();
                            gp0Var5.m11851o0(g84Var);
                            obj6 = g84Var;
                        }
                        Function2 function2 = (Function2) obj6;
                        boolean m11836h4 = gp0Var5.m11836h(onboardingViewModel) | gp0Var5.m11836h(yz1Var) | gp0Var5.m11832f(nq5Var) | gp0Var5.m11832f(aj4Var) | gp0Var5.m11834g(z2);
                        Object m11815Q10 = gp0Var5.m11815Q();
                        Object obj7 = m11815Q10;
                        if (m11836h4 || m11815Q10 == obj) {
                            h84 h84Var = new h84(0);
                            h84Var.f20275e = onboardingViewModel;
                            h84Var.f20276i = yz1Var;
                            h84Var.f20277v = nq5Var;
                            h84Var.f20278w = aj4Var;
                            h84Var.f20273A = z2;
                            VarHandle.storeStoreFence();
                            gp0Var5.m11851o0(h84Var);
                            obj7 = h84Var;
                        }
                        Function0 function03 = (Function0) obj7;
                        boolean m11836h5 = gp0Var5.m11836h(onboardingViewModel) | gp0Var5.m11836h(yz1Var) | gp0Var5.m11832f(nq5Var) | gp0Var5.m11832f(aj4Var) | gp0Var5.m11834g(z2);
                        Object m11815Q11 = gp0Var5.m11815Q();
                        Object obj8 = m11815Q11;
                        if (m11836h5 || m11815Q11 == obj) {
                            h84 h84Var2 = new h84(1);
                            h84Var2.f20275e = onboardingViewModel;
                            h84Var2.f20276i = yz1Var;
                            h84Var2.f20277v = nq5Var;
                            h84Var2.f20278w = aj4Var;
                            h84Var2.f20273A = z2;
                            VarHandle.storeStoreFence();
                            gp0Var5.m11851o0(h84Var2);
                            obj8 = h84Var2;
                        }
                        Function0 function04 = (Function0) obj8;
                        boolean m11836h6 = gp0Var5.m11836h(wb3Var) | gp0Var5.m11836h(onboardingViewModel);
                        Object m11815Q12 = gp0Var5.m11815Q();
                        Object obj9 = m11815Q12;
                        if (m11836h6 || m11815Q12 == obj) {
                            d84 d84Var = new d84(1);
                            d84Var.f15776e = wb3Var;
                            d84Var.f15777i = onboardingViewModel;
                            VarHandle.storeStoreFence();
                            gp0Var5.m11851o0(d84Var);
                            obj9 = d84Var;
                        }
                        FlowScreenKt.FlowScreen(m17272q, flowBubbleUseCase, u52Var, 0, 0, 0, 0, true, false, false, false, function2, function03, function04, null, null, null, null, null, (Function1) obj9, gp0Var5, (FlowBubbleUseCaseImpl.$stable << 3) | 14380416, 0, 509696);
                        gp0Var5.m11854q(true);
                        gp0Var5.m11854q(false);
                        gp0Var = gp0Var5;
                    } else {
                        z2 = z;
                        if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingFailedStep) {
                            gp0Var5.m11831e0(1171342343);
                        } else {
                            gp0Var5.m11831e0(1171400003);
                        }
                        gp0Var5.m11854q(false);
                        gp0Var = gp0Var5;
                    }
                    FlowState OnboardingTryItYourselfComposable$lambda$0 = OnboardingTryItYourselfComposable$lambda$0(zt5Var);
                    m11832f = gp0Var.m11832f(zt5Var) | gp0Var.m11836h(tIYOnboardingStep) | gp0Var.m11836h(onboardingViewModel) | gp0Var.m11834g(z2);
                    m11815Q = gp0Var.m11815Q();
                    if (!m11832f || m11815Q == obj) {
                        m11815Q = new C2136xb6e05c52(tIYOnboardingStep, onboardingViewModel, z2, zt5Var, null);
                        gp0Var.m11851o0(m11815Q);
                    }
                    tj1.m19490d(gp0Var, OnboardingTryItYourselfComposable$lambda$0, (Function2) m11815Q);
                }
            }
            z2 = z;
            gp0Var = gp0Var2;
            FlowState OnboardingTryItYourselfComposable$lambda$02 = OnboardingTryItYourselfComposable$lambda$0(zt5Var);
            m11832f = gp0Var.m11832f(zt5Var) | gp0Var.m11836h(tIYOnboardingStep) | gp0Var.m11836h(onboardingViewModel) | gp0Var.m11834g(z2);
            m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
            }
            m11815Q = new C2136xb6e05c52(tIYOnboardingStep, onboardingViewModel, z2, zt5Var, null);
            gp0Var.m11851o0(m11815Q);
            tj1.m19490d(gp0Var, OnboardingTryItYourselfComposable$lambda$02, (Function2) m11815Q);
        } else {
            gp0Var3.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$0$0(OnboardingViewModel onboardingViewModel) {
        onboardingViewModel.finishBasicTutorial();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$2$0(boolean z, OnboardingViewModel onboardingViewModel) {
        if (z) {
            onboardingViewModel.finishTeachLane();
        } else {
            onboardingViewModel.finishBothTutorials();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$3$0(uy3 uy3Var) {
        uy3Var.setValue(Boolean.TRUE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$4$0(Activity activity, rl0 rl0Var, Context context) {
        Context applicationContext;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(BatteryPermissionCoordinator.NEW_TASK_FLAG_MASK);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        if (activity == null || (applicationContext = activity.getApplicationContext()) == null) {
            Toast.makeText(context, "Something went wrong. Please uninstall/re-install the app", 1).show();
        } else {
            applicationContext.startActivity(intent);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$5$0$0(lg1 lg1Var) {
        lg1Var.getClass();
        lg1.m16094x(lg1Var, ColorKt.getPrimary300(), 640.0f, 0L, 0.0f, null, 124);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$5$1$0(int i, int i2, int i3) {
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecordingToggleResult OnboardingTryItYourselfComposable$lambda$4$9$5$2$0(VoiceRecorder voiceRecorder, wb3 wb3Var, OnboardingStep.TIYOnboardingStep tIYOnboardingStep, OnboardingViewModel onboardingViewModel, yz1 yz1Var, nq5 nq5Var, boolean z, aj4 aj4Var, Function0 function0, zt5 zt5Var, Context context, boolean z2, boolean z3) {
        if (voiceRecorder.getIsRecording()) {
            DefaultScheduler defaultScheduler = Dispatchers.f28594a;
            BuildersKt.m15240d(wb3Var, DefaultIoScheduler.f29260e, null, new C2131x271cf0ed(voiceRecorder, z2, onboardingViewModel, zt5Var, aj4Var, null), 2);
            return z2 ? z3 ? new RecordingToggleResult(FlowBubbleUIEvent.StopHoldToDictate.INSTANCE, false) : new RecordingToggleResult(FlowBubbleUIEvent.StopDictation.INSTANCE, false) : new RecordingToggleResult(FlowBubbleUIEvent.DisplayFlowBubble.INSTANCE, false);
        }
        Objects.checkIndex(0, 5);
        if (tIYOnboardingStep != null) {
            if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep) {
                onboardingViewModel.finishBasicTutorial();
                return new RecordingToggleResult(null, false);
            }
            if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep) {
                onboardingViewModel.onTextFieldUnfocused(false);
                return new RecordingToggleResult(null, false);
            }
            if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep) {
                handlePTTCompleted(onboardingViewModel, yz1Var, nq5Var);
                return new RecordingToggleResult(null, false);
            }
            if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep) {
                onboardingViewModel.finishBothTutorials();
                return new RecordingToggleResult(null, false);
            }
        }
        if (!z) {
            if (ej4.m10074a(aj4Var.getStatus())) {
                DefaultScheduler defaultScheduler2 = Dispatchers.f28594a;
                BuildersKt.m15240d(wb3Var, DefaultIoScheduler.f29260e, null, new C2134x271cf0ef(voiceRecorder, context, onboardingViewModel, wb3Var, null), 2);
                return new RecordingToggleResult(new FlowBubbleUIEvent.StartDictation(z3, false), true);
            }
            function0.invoke();
            onboardingViewModel.onMicPermissionRequested(false, aj4Var.getStatus());
            return new RecordingToggleResult(null, false);
        }
        if (!z3) {
            onboardingViewModel.onPTTLongPressFailed();
            return new RecordingToggleResult(null, false);
        }
        if (ej4.m10074a(aj4Var.getStatus())) {
            DefaultScheduler defaultScheduler3 = Dispatchers.f28594a;
            BuildersKt.m15240d(wb3Var, DefaultIoScheduler.f29260e, null, new C2133x271cf0ee(voiceRecorder, context, onboardingViewModel, wb3Var, null), 2);
            return new RecordingToggleResult(new FlowBubbleUIEvent.StartDictation(true, false), true);
        }
        function0.invoke();
        onboardingViewModel.onMicPermissionRequested(true, aj4Var.getStatus());
        return new RecordingToggleResult(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OnboardingTryItYourselfComposable$lambda$4$9$5$3$0(OnboardingViewModel onboardingViewModel, yz1 yz1Var, nq5 nq5Var, aj4 aj4Var, boolean z) {
        OnboardingStep onboardingStep = (OnboardingStep) onboardingViewModel.getOnboardingStepStateFlow().getValue();
        Objects.checkIndex(0, 5);
        if (onboardingStep != null) {
            if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep) {
                onboardingViewModel.finishBasicTutorial();
                return true;
            }
            if (onboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep) {
                onboardingViewModel.onTextFieldUnfocused(false);
                return true;
            }
            if (onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep) {
                handlePTTCompleted(onboardingViewModel, yz1Var, nq5Var);
                return true;
            }
            if (onboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep) {
                onboardingViewModel.finishBothTutorials();
                return true;
            }
        }
        if (!ej4.m10074a(aj4Var.getStatus()) || !z) {
            return false;
        }
        onboardingViewModel.onReadyFlowBarPressedError(true, aj4Var.getStatus());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OnboardingTryItYourselfComposable$lambda$4$9$5$4$0(OnboardingViewModel onboardingViewModel, yz1 yz1Var, nq5 nq5Var, aj4 aj4Var, boolean z) {
        if (onboardingViewModel.getOnboardingStepStateFlow().getValue() instanceof OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep) {
            onboardingViewModel.finishBasicTutorial();
            return true;
        }
        if (onboardingViewModel.getOnboardingStepStateFlow().getValue() instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep) {
            handlePTTCompleted(onboardingViewModel, yz1Var, nq5Var);
            return true;
        }
        if (onboardingViewModel.getOnboardingStepStateFlow().getValue() instanceof OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep) {
            onboardingViewModel.finishBothTutorials();
            return true;
        }
        if (!ej4.m10074a(aj4Var.getStatus()) || z) {
            return false;
        }
        onboardingViewModel.onReadyFlowBarPressedError(false, aj4Var.getStatus());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$4$9$5$5$0(wb3 wb3Var, OnboardingViewModel onboardingViewModel, FlowBubbleUIEvent flowBubbleUIEvent) {
        flowBubbleUIEvent.getClass();
        BuildersKt.m15240d(wb3Var, null, null, new C2135x27473770(onboardingViewModel, flowBubbleUIEvent, null), 3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingTryItYourselfComposable$lambda$5(av3 av3Var, OnboardingStep.TIYOnboardingStep tIYOnboardingStep, OnboardingViewModel onboardingViewModel, aj4 aj4Var, Function0 function0, VoiceRecorder voiceRecorder, Context context, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingTryItYourselfComposable(av3Var, tIYOnboardingStep, onboardingViewModel, aj4Var, function0, voiceRecorder, context, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final void TiyBubblePulsar(OnboardingStep.TIYOnboardingStep tIYOnboardingStep, Context context, yo0 yo0Var, int i) {
        int i2;
        tIYOnboardingStep.getClass();
        context.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1926463320);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(tIYOnboardingStep) : gp0Var.m11836h(tIYOnboardingStep) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(context) ? 32 : 16;
        }
        boolean z = true;
        if (!gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            gp0Var.m11820Y();
        } else if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep) {
            gp0Var.m11831e0(-200340380);
            TiyPulsatingPointer(context, gp0Var, (i2 >> 3) & 14);
            gp0Var.m11854q(false);
        } else if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep) {
            gp0Var.m11831e0(-200336892);
            TiyPulsatingPointer(context, gp0Var, (i2 >> 3) & 14);
            gp0Var.m11854q(false);
        } else if ((tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep) && !((OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep) tIYOnboardingStep).getLongPressSuccess()) {
            gp0Var.m11831e0(-200332156);
            TiyPulsatingPointer(context, gp0Var, (i2 >> 3) & 14);
            gp0Var.m11854q(false);
        } else if (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep) {
            gp0Var.m11831e0(-200328387);
            TiyTapOutsideRipple(gp0Var, 0);
            gp0Var.m11854q(false);
        } else if (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep) {
            gp0Var.m11831e0(-200325283);
            TiyTapOutsideRipple(gp0Var, 0);
            gp0Var.m11854q(false);
        } else if ((tIYOnboardingStep instanceof OnboardingStep.TiyValueRepStep.EmailTapStep) || (tIYOnboardingStep instanceof OnboardingStep.TiyValueRepStep.NotesTapStep)) {
            gp0Var.m11831e0(-1914957941);
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !gp0Var.m11832f(tIYOnboardingStep))) {
                z = false;
            }
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (z || m11815Q == tf6Var) {
                m11815Q = AbstractC0302h.m985g(Boolean.FALSE);
                gp0Var.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) m11815Q;
            boolean m11832f = gp0Var.m11832f(uy3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11832f || m11815Q2 == tf6Var) {
                m11815Q2 = new OnboardingTryItYourselfComposableKt$TiyBubblePulsar$1$1(uy3Var, null);
                gp0Var.m11851o0(m11815Q2);
            }
            tj1.m19490d(gp0Var, tIYOnboardingStep, (Function2) m11815Q2);
            if (TiyBubblePulsar$lambda$1(uy3Var)) {
                gp0Var.m11831e0(-200312956);
                TiyPulsatingPointer(context, gp0Var, (i2 >> 3) & 14);
            } else {
                gp0Var.m11831e0(-1914707430);
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(-1914691558);
            gp0Var.m11854q(false);
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(15);
            c3198ji.f25784i = tIYOnboardingStep;
            c3198ji.f25785v = context;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    private static final boolean TiyBubblePulsar$lambda$1(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TiyBubblePulsar$lambda$2(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyBubblePulsar$lambda$4(OnboardingStep.TIYOnboardingStep tIYOnboardingStep, Context context, int i, yo0 yo0Var, int i2) {
        TiyBubblePulsar(tIYOnboardingStep, context, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x004b  */
    /* renamed from: TiyFlowBubbleColumn-UvT535Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m22868TiyFlowBubbleColumnUvT535Q(C2443hi c2443hi, av3 av3Var, InterfaceC3862xa interfaceC3862xa, int i, u52 u52Var, yo0 yo0Var, int i2, int i3) {
        int i4;
        av3 av3Var2;
        int i5;
        InterfaceC3862xa interfaceC3862xa2;
        int i6;
        u52 u52Var2;
        gp0 gp0Var;
        int i7;
        t05 m11860u;
        int i8;
        av3 av3Var3;
        InterfaceC3862xa interfaceC3862xa3;
        int i9;
        gb3 gb3Var;
        r81 r81Var;
        int i10;
        c2443hi.getClass();
        u52Var.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1195278051);
        if ((i2 & 6) == 0) {
            i4 = (gp0Var2.m11832f(c2443hi) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            av3Var2 = av3Var;
            i4 |= gp0Var2.m11832f(av3Var2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                interfaceC3862xa2 = interfaceC3862xa;
                i4 |= gp0Var2.m11832f(interfaceC3862xa2) ? y13.f42929j : 128;
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        i6 = i;
                        if (gp0Var2.m11828d(i6)) {
                            i10 = 2048;
                            i4 |= i10;
                        }
                    } else {
                        i6 = i;
                    }
                    i10 = 1024;
                    i4 |= i10;
                } else {
                    i6 = i;
                }
                if ((i2 & 24576) == 0) {
                    i4 |= gp0Var2.m11836h(u52Var) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                }
                if (gp0Var2.m11817V(i4 & 1, (i4 & 9363) != 9362)) {
                    gp0Var2.m11823a0();
                    int i12 = i2 & 1;
                    xu3 xu3Var = xu3.f42743d;
                    if (i12 == 0 || gp0Var2.m11801C()) {
                        if (i11 != 0) {
                            av3Var2 = xu3Var;
                        }
                        if (i5 != 0) {
                            interfaceC3862xa2 = g26.f18688V;
                        }
                        if ((i3 & 8) != 0) {
                            av3 av3Var4 = av3Var2;
                            i8 = i4 & (-7169);
                            av3Var3 = av3Var4;
                            interfaceC3862xa3 = interfaceC3862xa2;
                            i9 = 6;
                            gp0Var2.m11856r();
                            gb3Var = (gb3) ((it6) gp0Var2.m11840j(AbstractC0421m.f4882t));
                            if (gb3Var.f19002b == null) {
                                Function0 function0 = gb3Var.f19001a;
                                if (function0 == null || (r81Var = (r81) function0.invoke()) == null) {
                                    r81Var = r81.f36183c;
                                }
                                gb3Var.f19002b = AbstractC0302h.m985g(r81Var);
                                gb3Var.f19001a = null;
                            }
                            wg4 wg4Var = gb3Var.f19002b;
                            wg4Var.getClass();
                            av3 m18211U = qa7.m18211U(av3Var3.then(AbstractC0119b.f2069c), 0.0f, 0.0f, 0.0f, ((DimenKt.getFlowBubbleHeight() * 2.0f) / 3.0f) + (ff1.m10536a(((r81) wg4Var.getValue()).f36185b) / 3.0f), 7);
                            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41612d, interfaceC3862xa3, gp0Var2, 6 | ((((i8 & 896) | 48) >> 3) & 112));
                            int hashCode = Long.hashCode(gp0Var2.f19555T);
                            gj4 m11844l = gp0Var2.m11844l();
                            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18211U);
                            vo0.f40536a.getClass();
                            Function0 function02 = C0370d.f4407b;
                            gp0Var2.m11839i0();
                            if (gp0Var2.f19554S) {
                                gp0Var2.m11857r0();
                            } else {
                                gp0Var2.m11842k(function02);
                            }
                            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
                            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                            ha4.m12126w(gp0Var2, C0370d.f4416k);
                            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                            DpSize dpSize = DpSize.INSTANCE;
                            int i13 = i8 >> 9;
                            av3 av3Var5 = av3Var3;
                            h76.m12056e(c2443hi, qa7.m18209S(qa7.m18211U(xu3Var, 0.0f, 0.0f, dpSize.m22717getXxSmallD9Ej5fM(), 0.0f, 11), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, a36.m68a(i9), 0L, 0, false, 0, 0, null, null, TypeKt.getH1MobileStyle(), gp0Var2, i8 & 14, i13 & 14, 261116);
                            gp0Var = gp0Var2;
                            u52Var2 = u52Var;
                            u52Var2.invoke(ColumnScopeInstance.f2043a, gp0Var, Integer.valueOf(6 | (i13 & 112)));
                            i7 = 1;
                            gp0Var.m11854q(true);
                            i6 = i9;
                            av3Var2 = av3Var5;
                            interfaceC3862xa2 = interfaceC3862xa3;
                        }
                    } else {
                        gp0Var2.m11820Y();
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                    }
                    av3 av3Var6 = av3Var2;
                    i8 = i4;
                    av3Var3 = av3Var6;
                    interfaceC3862xa3 = interfaceC3862xa2;
                    i9 = i6;
                    gp0Var2.m11856r();
                    gb3Var = (gb3) ((it6) gp0Var2.m11840j(AbstractC0421m.f4882t));
                    if (gb3Var.f19002b == null) {
                    }
                    wg4 wg4Var2 = gb3Var.f19002b;
                    wg4Var2.getClass();
                    av3 m18211U2 = qa7.m18211U(av3Var3.then(AbstractC0119b.f2069c), 0.0f, 0.0f, 0.0f, ((DimenKt.getFlowBubbleHeight() * 2.0f) / 3.0f) + (ff1.m10536a(((r81) wg4Var2.getValue()).f36185b) / 3.0f), 7);
                    ql0 m17638a2 = ol0.m17638a(AbstractC3839wo.f41612d, interfaceC3862xa3, gp0Var2, 6 | ((((i8 & 896) | 48) >> 3) & 112));
                    int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l2 = gp0Var2.m11844l();
                    av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18211U2);
                    vo0.f40536a.getClass();
                    Function0 function022 = C0370d.f4407b;
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                    }
                    ha4.m12129z(gp0Var2, m17638a2, C0370d.f4412g);
                    ha4.m12129z(gp0Var2, m11844l2, C0370d.f4411f);
                    ha4.m12122s(gp0Var2, Integer.valueOf(hashCode2), C0370d.f4415j);
                    ha4.m12126w(gp0Var2, C0370d.f4416k);
                    ha4.m12129z(gp0Var2, m1010d2, C0370d.f4409d);
                    DpSize dpSize2 = DpSize.INSTANCE;
                    int i132 = i8 >> 9;
                    av3 av3Var52 = av3Var3;
                    h76.m12056e(c2443hi, qa7.m18209S(qa7.m18211U(xu3Var, 0.0f, 0.0f, dpSize2.m22717getXxSmallD9Ej5fM(), 0.0f, 11), dpSize2.m22712getMediumD9Ej5fM(), 0.0f, 2), 0L, null, 0L, null, 0L, a36.m68a(i9), 0L, 0, false, 0, 0, null, null, TypeKt.getH1MobileStyle(), gp0Var2, i8 & 14, i132 & 14, 261116);
                    gp0Var = gp0Var2;
                    u52Var2 = u52Var;
                    u52Var2.invoke(ColumnScopeInstance.f2043a, gp0Var, Integer.valueOf(6 | (i132 & 112)));
                    i7 = 1;
                    gp0Var.m11854q(true);
                    i6 = i9;
                    av3Var2 = av3Var52;
                    interfaceC3862xa2 = interfaceC3862xa3;
                } else {
                    u52Var2 = u52Var;
                    gp0Var = gp0Var2;
                    i7 = 1;
                    gp0Var.m11820Y();
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    xg1 xg1Var = new xg1(i7);
                    xg1Var.f42318A = c2443hi;
                    xg1Var.f42322e = av3Var2;
                    xg1Var.f42319B = interfaceC3862xa2;
                    xg1Var.f42323i = i6;
                    xg1Var.f42320L = u52Var2;
                    xg1Var.f42324v = i2;
                    xg1Var.f42325w = i3;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = xg1Var;
                    return;
                }
                return;
            }
            interfaceC3862xa2 = interfaceC3862xa;
            if ((i2 & 3072) == 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            if (gp0Var2.m11817V(i4 & 1, (i4 & 9363) != 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        av3Var2 = av3Var;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        interfaceC3862xa2 = interfaceC3862xa;
        if ((i2 & 3072) == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if (gp0Var2.m11817V(i4 & 1, (i4 & 9363) != 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyFlowBubbleColumn_UvT535Q$lambda$1(C2443hi c2443hi, av3 av3Var, InterfaceC3862xa interfaceC3862xa, int i, u52 u52Var, int i2, int i3, yo0 yo0Var, int i4) {
        m22868TiyFlowBubbleColumnUvT535Q(c2443hi, av3Var, interfaceC3862xa, i, u52Var, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    public static final void TiyPulsatingPointer(Context context, yo0 yo0Var, int i) {
        context.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(700052474);
        int i2 = i & 1;
        if (gp0Var.m11817V(i2, i2 != 0)) {
            float f = bubbleContainerSize;
            PulsatingCircularPointerKt.m22897PulsatingCircularPointerrAjV9yQ(qa7.m18211U(xu3.f42743d, f, f, 0.0f, 0.0f, 12), pulsatingCircleRadius, gp0Var, 48, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            yu0 yu0Var = new yu0(2);
            yu0Var.f43751e = context;
            yu0Var.f43752i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = yu0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyPulsatingPointer$lambda$0(Context context, int i, yo0 yo0Var, int i2) {
        TiyPulsatingPointer(context, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0072, code lost:
    
        if (r3 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void TiyTapOutsideRipple(yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1787063485);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            C0056c m20326x = vy4.m20326x(gp0Var);
            te6 m21727d0 = zx6.m21727d0(1200, 0, null, 6);
            RepeatMode repeatMode = RepeatMode.f1154d;
            en2 m20308f = vy4.m20308f(m20326x, 16.0f, 160.0f, zx6.m21702H(m21727d0, repeatMode, 4), gp0Var, 29112);
            en2 m20308f2 = vy4.m20308f(m20326x, 0.35f, 0.0f, zx6.m21702H(zx6.m21727d0(1200, 0, null, 6), repeatMode, 4), gp0Var, 29112);
            av3 m19689O = u26.m19689O(qa7.m18211U(xu3.f42743d, 0.0f, DimenKt.getFlowBubbleHeight(), 0.0f, 0.0f, 13), (-DimenKt.getFlowBubbleHeight()) * 2.0f, 0.0f, 2);
            boolean m11832f = gp0Var.m11832f(m20308f) | gp0Var.m11832f(m20308f2);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            vd3 vd3Var = new vd3(9);
            vd3Var.f40299e = m20308f;
            vd3Var.f40300i = m20308f2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(vd3Var);
            obj = vd3Var;
            i13.m12508b(m19689O, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(27);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    private static final float TiyTapOutsideRipple$lambda$0(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    private static final float TiyTapOutsideRipple$lambda$1(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyTapOutsideRipple$lambda$2$0(zt5 zt5Var, zt5 zt5Var2, lg1 lg1Var) {
        lg1Var.getClass();
        lg1.m16094x(lg1Var, ColorKt.getVividPurple(), TiyTapOutsideRipple$lambda$0(zt5Var), 0L, TiyTapOutsideRipple$lambda$1(zt5Var2), null, 116);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiyTapOutsideRipple$lambda$3(int i, yo0 yo0Var, int i2) {
        TiyTapOutsideRipple(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final float getStartPaddingForPTTButton() {
        return startPaddingForPTTButton;
    }

    private static final void handlePTTCompleted(OnboardingViewModel onboardingViewModel, yz1 yz1Var, nq5 nq5Var) {
        yz1.m21442a(yz1Var);
        if (nq5Var != null) {
            ((q71) nq5Var).m18153a();
        }
        onboardingViewModel.finishPTTTutorial();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean shouldShowTiyFlowBubble(OnboardingStep.TIYOnboardingStep tIYOnboardingStep, dj4 dj4Var, int i) {
        tIYOnboardingStep.getClass();
        dj4Var.getClass();
        if (Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.TutorialOnboardingStep.MicRequestDeniedStep.INSTANCE) || (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.RequestMicPermissionStep) || Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.TutorialOnboardingStep.TutorialCompletedStep.INSTANCE) || (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarReadyStep) || (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarRecordingStep) || (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialFlowBarProcessingStep) || (tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialTranscribeFailedStep) || (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkBarReadyStep) || (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkRecordingStep) || (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkErrorStep) || (tIYOnboardingStep instanceof OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingStep) || Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.PushToTalkTutorialStep.PushToTalkTutorialCompletedStep.INSTANCE)) {
            return ((tIYOnboardingStep instanceof MayRequireLeavingApp) && !ej4.m10074a(dj4Var) && ((MayRequireLeavingApp) tIYOnboardingStep).needAllowingExplicitly(i)) ? false : true;
        }
        if (!(tIYOnboardingStep instanceof OnboardingStep.TutorialOnboardingStep.TutorialRequestFocusStep) && !Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.PushToTalkTutorialStep.TryItYourselfCompletedStep.INSTANCE) && !Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.PushToTalkTutorialStep.PrePushToTalkTutorialNoticeStep.INSTANCE) && !Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.PushToTalkTutorialStep.PushToTalkProcessingFailedStep.INSTANCE)) {
            if (Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.TutorialOnboardingStep.TiyTapOutsideStep.INSTANCE)) {
                return true;
            }
            if (Intrinsics.m14858c(tIYOnboardingStep, OnboardingStep.TutorialOnboardingStep.TiyPopoDisappearsStep.INSTANCE)) {
                return false;
            }
            if (tIYOnboardingStep instanceof OnboardingStep.TiyValueRepStep) {
                OnboardingStep.TiyValueRepStep tiyValueRepStep = (OnboardingStep.TiyValueRepStep) tIYOnboardingStep;
                return ((tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.EmailCompletedStep) || (tiyValueRepStep instanceof OnboardingStep.TiyValueRepStep.NotesCompletedStep) || tiyValueRepStep.equals(OnboardingStep.TiyValueRepStep.EmailSkippedStep.INSTANCE) || tiyValueRepStep.equals(OnboardingStep.TiyValueRepStep.NotesSkippedStep.INSTANCE)) ? false : true;
            }
            ra0.m18540d();
        }
        return false;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.uy3;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1", m19201f = "PrivacyNoticeTextComposable.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: A */
    public final /* synthetic */ zt5 f14570A;

    /* renamed from: d */
    public final /* synthetic */ uy3 f14571d;

    /* renamed from: e */
    public final /* synthetic */ uy3 f14572e;

    /* renamed from: i */
    public final /* synthetic */ zt5 f14573i;

    /* renamed from: v */
    public final /* synthetic */ zt5 f14574v;

    /* renamed from: w */
    public final /* synthetic */ uy3 f14575w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1(uy3 uy3Var, uy3 uy3Var2, zt5 zt5Var, zt5 zt5Var2, uy3 uy3Var3, zt5 zt5Var3, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14571d = uy3Var;
        this.f14572e = uy3Var2;
        this.f14573i = zt5Var;
        this.f14574v = zt5Var2;
        this.f14575w = uy3Var3;
        this.f14570A = zt5Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1(this.f14571d, this.f14572e, this.f14573i, this.f14574v, this.f14575w, this.f14570A, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean PrivacyNoticeTextComposable$lambda$2;
        boolean PrivacyNoticeTextComposable$lambda$0;
        boolean PrivacyNoticeTextComposable$lambda$6;
        boolean PrivacyNoticeTextComposable$lambda$1;
        boolean PrivacyNoticeTextComposable$lambda$12;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        PrivacyNoticeTextComposable$lambda$2 = PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable$lambda$2(this.f14573i);
        if (PrivacyNoticeTextComposable$lambda$2) {
            return Unit.f27308a;
        }
        PrivacyNoticeTextComposable$lambda$0 = PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable$lambda$0(this.f14574v);
        uy3 uy3Var = this.f14572e;
        uy3 uy3Var2 = this.f14571d;
        if (PrivacyNoticeTextComposable$lambda$0) {
            uy3Var2.setValue(Boolean.TRUE);
            uy3Var.setValue(Boolean.FALSE);
        } else {
            uy3 uy3Var3 = this.f14575w;
            PrivacyNoticeTextComposable$lambda$6 = PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable$lambda$6(uy3Var3);
            if (!PrivacyNoticeTextComposable$lambda$6) {
                zt5 zt5Var = this.f14570A;
                PrivacyNoticeTextComposable$lambda$1 = PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable$lambda$1(zt5Var);
                uy3Var2.setValue(Boolean.valueOf(PrivacyNoticeTextComposable$lambda$1));
                PrivacyNoticeTextComposable$lambda$12 = PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable$lambda$1(zt5Var);
                uy3Var.setValue(Boolean.valueOf(!PrivacyNoticeTextComposable$lambda$12));
                PrivacyNoticeTextComposableKt.PrivacyNoticeTextComposable$lambda$7(uy3Var3, true);
            }
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/PrivacyNoticeTextComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.C1803R;
import com.wispr.design.DpSize;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.LoaderComponentsKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.payment.PrivacyViewModel;
import com.wispr.p010ui.view.BorderedCheckedItemKt;
import com.wispr.p010ui.view.BorderedCheckedItemStyle;
import com.wispr.shared.preferences.PreferenceKeys;
import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC2387g;
import p000.C2280ei;
import p000.C2431h6;
import p000.C2443hi;
import p000.av3;
import p000.c80;
import p000.db0;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.ib2;
import p000.jc1;
import p000.jt4;
import p000.kl4;
import p000.ll4;
import p000.ls2;
import p000.mp6;
import p000.n10;
import p000.nf4;
import p000.np4;
import p000.qa4;
import p000.qa7;
import p000.qc4;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uh3;
import p000.uy3;
import p000.vo0;
import p000.vw0;
import p000.wg4;
import p000.x40;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z94;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\u001aG\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001ak\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0017\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u000f\u0010\u0018\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u001b²\u0006\f\u0010\u0011\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lhi;", CustomerIOPushNotificationHandler.TITLE_KEY, "description", "Lcom/wispr/ui/payment/PrivacyViewModel;", "privacyViewModel", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/composable/UserPrivacyPreferences;", "", "onPrivacyNoticeAcknowledged", "PrivacyNoticeTextComposable", "(Lav3;Lhi;Lhi;Lcom/wispr/ui/payment/PrivacyViewModel;Lkotlin/jvm/functions/Function1;Lyo0;II)V", "Luy3;", "", PreferenceKeys.KEY_HELP_US_IMPROVE_ON, PreferenceKeys.KEY_PRIVACY_MODE_ON, "isPrivacyModeLocked", "isLoading", "CustomizePrivacyComposable", "(Lav3;Lhi;Lhi;Luy3;Luy3;ZZLkotlin/jvm/functions/Function1;Lyo0;II)V", "PrivacyNoticeTextPreview", "(Lyo0;I)V", "PrivacyNoticeTextEnterprisePreview", "PrivacyNoticeTextLoadingPreview", "initialPrivacyModeOn", "seeded", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PrivacyNoticeTextComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void CustomizePrivacyComposable(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, uy3 uy3Var, uy3 uy3Var2, boolean z, boolean z2, Function1<? super UserPrivacyPreferences, Unit> function1, yo0 yo0Var, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        av3 av3Var2;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-314854018);
        if ((i & 48) == 0) {
            i3 = (gp0Var.m11832f(c2443hi) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(c2443hi2) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11832f(uy3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11832f(uy3Var2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gp0Var.m11834g(z) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        int i5 = i2 & 64;
        if (i5 != 0) {
            i3 |= 1572864;
        } else if ((1572864 & i) == 0) {
            z3 = z2;
            i3 |= gp0Var.m11834g(z3) ? 1048576 : 524288;
            if ((12582912 & i) == 0) {
                i3 |= gp0Var.m11836h(function1) ? 8388608 : 4194304;
            }
            if (gp0Var.m11817V(i3 & 1, (4793489 & i3) == 4793488)) {
                i4 = 1;
                gp0Var.m11820Y();
                av3Var2 = av3Var;
            } else {
                av3 av3Var3 = (i2 & 1) != 0 ? xu3.f42743d : av3Var;
                boolean z4 = i5 != 0 ? false : z3;
                jt4 jt4Var = new jt4();
                jt4Var.f26280d = z4;
                jt4Var.f26281e = z;
                jt4Var.f26282i = uy3Var;
                jt4Var.f26283v = uy3Var2;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(-1891737209, jt4Var, gp0Var);
                c80 c80Var = new c80(3);
                c80Var.f8513e = z4;
                c80Var.f8515v = function1;
                c80Var.f8514i = uy3Var;
                c80Var.f8516w = uy3Var2;
                VarHandle.storeStoreFence();
                i4 = 1;
                OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(null, c2443hi, c2443hi2, null, false, null, null, false, m12497E, null, i13.m12497E(-1430477034, c80Var, gp0Var), gp0Var, (i3 & 112) | 100663296 | (i3 & 896), 6, 761);
                av3Var2 = av3Var3;
                z3 = z4;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                n10 n10Var = new n10(i4);
                n10Var.f31816e = av3Var2;
                n10Var.f31810B = c2443hi;
                n10Var.f31811L = c2443hi2;
                n10Var.f31812M = uy3Var;
                n10Var.f31813N = uy3Var2;
                n10Var.f31817i = z;
                n10Var.f31818v = z3;
                n10Var.f31814O = function1;
                n10Var.f31819w = i;
                n10Var.f31809A = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = n10Var;
                return;
            }
            return;
        }
        z3 = z2;
        if ((12582912 & i) == 0) {
        }
        if (gp0Var.m11817V(i3 & 1, (4793489 & i3) == 4793488)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomizePrivacyComposable$lambda$0(boolean z, boolean z2, uy3 uy3Var, uy3 uy3Var2, yo0 yo0Var, int i) {
        int i2 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (z) {
            gp0Var.m11831e0(1817704289);
            av3 m18211U = qa7.m18211U(AbstractC0119b.f2069c, 0.0f, 0.0f, 0.0f, OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
            qn3 m20769d = x40.m20769d(g26.f18678L, false);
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
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            LoaderComponentsKt.m22746DefaultCircularLoaderd_3_b6Q(0L, 0L, 0.0f, gp0Var, 0, 7);
            gp0Var.m11854q(true);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(1818087573);
            DpSize dpSize = DpSize.INSTANCE;
            xu3 xu3Var = xu3.f42743d;
            xp5.m20989u(dpSize, xu3Var, gp0Var);
            av3 m21732g = z2 ? zx6.m21732g(xu3Var, 0.7f) : xu3Var;
            BorderedCheckedItemStyle.PlainStyle plainStyle = BorderedCheckedItemStyle.PlainStyle.INSTANCE;
            boolean booleanValue = ((Boolean) uy3Var.getValue()).booleanValue();
            boolean z3 = !z2;
            boolean m11832f = gp0Var.m11832f(uy3Var) | gp0Var.m11832f(uy3Var2);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                jc1 jc1Var = new jc1(i2);
                jc1Var.f25657e = uy3Var;
                jc1Var.f25658i = uy3Var2;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(jc1Var);
                obj = jc1Var;
            }
            BorderedCheckedItemKt.BorderedCheckedItem(m21732g, "Improve the model for everyone", "To make Flow better, this option lets us collect your audio, transcripts, and edits to evaluate, train, and improve Wispr features and AI models.", plainStyle, booleanValue, z3, (Function1) obj, gp0Var, 3120, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            BorderedCheckedItemStyle.IconOnlyStyle iconOnlyStyle = new BorderedCheckedItemStyle.IconOnlyStyle(C1803R.drawable.ic_lock_privacy);
            boolean booleanValue2 = ((Boolean) uy3Var2.getValue()).booleanValue();
            boolean m11832f2 = gp0Var.m11832f(uy3Var2) | gp0Var.m11832f(uy3Var);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11832f2 || m11815Q2 == tf6Var) {
                jc1 jc1Var2 = new jc1(3);
                jc1Var2.f25657e = uy3Var2;
                jc1Var2.f25658i = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(jc1Var2);
                obj2 = jc1Var2;
            }
            BorderedCheckedItemKt.BorderedCheckedItem(null, "Don't share data", "None of your dictation data will be used for model training by us or any third party.", iconOnlyStyle, booleanValue2, false, (Function1) obj2, gp0Var, (BorderedCheckedItemStyle.IconOnlyStyle.$stable << 9) | 48, 33);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomizePrivacyComposable$lambda$0$1$0(uy3 uy3Var, uy3 uy3Var2, boolean z) {
        uy3Var.setValue(Boolean.TRUE);
        uy3Var2.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomizePrivacyComposable$lambda$0$2$0(uy3 uy3Var, uy3 uy3Var2, boolean z) {
        uy3Var.setValue(Boolean.TRUE);
        uy3Var2.setValue(Boolean.FALSE);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r1 == p000.xo0.f42596a) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit CustomizePrivacyComposable$lambda$1(boolean z, Function1 function1, uy3 uy3Var, uy3 uy3Var2, yo0 yo0Var, int i) {
        Object obj;
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (z) {
            gp0Var.m11831e0(-675361588);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(-675770013);
            boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11832f(uy3Var) | gp0Var.m11832f(uy3Var2);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            z94 z94Var = new z94(5);
            z94Var.f44217e = function1;
            z94Var.f44218i = uy3Var;
            z94Var.f44219v = uy3Var2;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(z94Var);
            obj = z94Var;
            ButtonComponentsKt.OnboardingButton(null, false, "Next", (Function0) obj, gp0Var, 384, 3);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomizePrivacyComposable$lambda$1$0$0(Function1 function1, uy3 uy3Var, uy3 uy3Var2) {
        function1.invoke(new UserPrivacyPreferences(((Boolean) uy3Var.getValue()).booleanValue(), ((Boolean) uy3Var2.getValue()).booleanValue()));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomizePrivacyComposable$lambda$2(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, uy3 uy3Var, uy3 uy3Var2, boolean z, boolean z2, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        CustomizePrivacyComposable(av3Var, c2443hi, c2443hi2, uy3Var, uy3Var2, z, z2, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    public static final void PrivacyNoticeTextComposable(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, PrivacyViewModel privacyViewModel, Function1<? super UserPrivacyPreferences, Unit> function1, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        int i4;
        PrivacyViewModel privacyViewModel2;
        av3 av3Var3;
        int i5;
        av3 av3Var4;
        av3 av3Var5;
        uy3 uy3Var;
        uy3 uy3Var2;
        uy3 uy3Var3;
        int i6;
        C2443hi c2443hi3 = c2443hi;
        C2443hi c2443hi4 = c2443hi2;
        PrivacyViewModel privacyViewModel3 = privacyViewModel;
        c2443hi3.getClass();
        c2443hi4.getClass();
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(960816232);
        int i7 = i2 & 1;
        int i8 = 2;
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
            i3 |= gp0Var.m11832f(c2443hi3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(c2443hi4) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                if ((i & 4096) == 0 ? gp0Var.m11832f(privacyViewModel3) : gp0Var.m11836h(privacyViewModel3)) {
                    i6 = 2048;
                    i3 |= i6;
                }
            }
            i6 = 1024;
            i3 |= i6;
        }
        if ((i & 24576) == 0) {
            i3 |= gp0Var.m11836h(function1) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            gp0Var.m11823a0();
            if ((i & 1) == 0 || gp0Var.m11801C()) {
                av3 av3Var6 = i7 != 0 ? xu3.f42743d : av3Var2;
                if ((i2 & 8) != 0) {
                    i5 = 0;
                    mp6 m19815a = uh3.m19815a(gp0Var);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    } else {
                        privacyViewModel3 = (PrivacyViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(PrivacyViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var);
                        i3 &= -7169;
                    }
                } else {
                    i5 = 0;
                }
                privacyViewModel2 = privacyViewModel3;
                av3Var4 = av3Var6;
            } else {
                gp0Var.m11820Y();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                privacyViewModel2 = privacyViewModel3;
                av3Var4 = av3Var2;
                i5 = 0;
            }
            gp0Var.m11856r();
            uy3 m980b = AbstractC0302h.m980b(privacyViewModel2.isPrivacyModeLocked(), gp0Var);
            uy3 m980b2 = AbstractC0302h.m980b(privacyViewModel2.getInitialPrivacyModeOn(), gp0Var);
            uy3 m980b3 = AbstractC0302h.m980b(privacyViewModel2.isLoading(), gp0Var);
            Object[] objArr = new Object[i5];
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new np4(i8);
                gp0Var.m11851o0(m11815Q);
            }
            uy3 uy3Var4 = (uy3) qa4.m18191v(objArr, (Function0) m11815Q, gp0Var);
            Object[] objArr2 = new Object[0];
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                av3Var5 = av3Var4;
                m11815Q2 = new np4(3);
                gp0Var.m11851o0(m11815Q2);
            } else {
                av3Var5 = av3Var4;
            }
            uy3 uy3Var5 = (uy3) qa4.m18191v(objArr2, (Function0) m11815Q2, gp0Var);
            Object[] objArr3 = new Object[0];
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new np4(4);
                gp0Var.m11851o0(m11815Q3);
            }
            uy3 uy3Var6 = (uy3) qa4.m18191v(objArr3, (Function0) m11815Q3, gp0Var);
            Boolean valueOf = Boolean.valueOf(PrivacyNoticeTextComposable$lambda$2(m980b3));
            Boolean valueOf2 = Boolean.valueOf(PrivacyNoticeTextComposable$lambda$0(m980b));
            Boolean valueOf3 = Boolean.valueOf(PrivacyNoticeTextComposable$lambda$1(m980b2));
            boolean m11832f = gp0Var.m11832f(m980b3) | gp0Var.m11832f(m980b) | gp0Var.m11832f(uy3Var5) | gp0Var.m11832f(uy3Var4) | gp0Var.m11832f(uy3Var6) | gp0Var.m11832f(m980b2);
            Object m11815Q4 = gp0Var.m11815Q();
            if (m11832f || m11815Q4 == tf6Var) {
                uy3Var = m980b3;
                uy3Var2 = m980b;
                uy3Var3 = uy3Var4;
                PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1 privacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1 = new PrivacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1(uy3Var5, uy3Var3, uy3Var, uy3Var2, uy3Var6, m980b2, null);
                gp0Var.m11851o0(privacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1);
                m11815Q4 = privacyNoticeTextComposableKt$PrivacyNoticeTextComposable$1$1;
            } else {
                uy3Var2 = m980b;
                uy3Var3 = uy3Var4;
                uy3Var = m980b3;
            }
            tj1.m19491e(valueOf, valueOf2, valueOf3, (Function2) m11815Q4, gp0Var);
            av3Var3 = av3Var5;
            c2443hi3 = c2443hi;
            c2443hi4 = c2443hi2;
            i4 = 4;
            CustomizePrivacyComposable(av3Var3, c2443hi3, c2443hi4, uy3Var3, uy3Var5, PrivacyNoticeTextComposable$lambda$0(uy3Var2), PrivacyNoticeTextComposable$lambda$2(uy3Var), function1, gp0Var, (i3 & 1022) | ((i3 << 9) & 29360128), 0);
        } else {
            i4 = 4;
            gp0Var.m11820Y();
            privacyViewModel2 = privacyViewModel3;
            av3Var3 = av3Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2431h6 c2431h6 = new C2431h6(i4);
            c2431h6.f20193B = av3Var3;
            c2431h6.f20194L = c2443hi3;
            c2431h6.f20196e = c2443hi4;
            c2431h6.f20197i = privacyViewModel2;
            c2431h6.f20198v = function1;
            c2431h6.f20199w = i;
            c2431h6.f20192A = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2431h6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PrivacyNoticeTextComposable$lambda$0(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PrivacyNoticeTextComposable$lambda$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PrivacyNoticeTextComposable$lambda$2(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 PrivacyNoticeTextComposable$lambda$3$0() {
        return AbstractC0302h.m985g(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 PrivacyNoticeTextComposable$lambda$4$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 PrivacyNoticeTextComposable$lambda$5$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PrivacyNoticeTextComposable$lambda$6(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PrivacyNoticeTextComposable$lambda$7(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextComposable$lambda$9(av3 av3Var, C2443hi c2443hi, C2443hi c2443hi2, PrivacyViewModel privacyViewModel, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        PrivacyNoticeTextComposable(av3Var, c2443hi, c2443hi2, privacyViewModel, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void PrivacyNoticeTextEnterprisePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1981956416);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Your data is safe");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i2 = 0; i2 < size; i2 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i2), arrayList, i2, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "Choose how Flow handles your voice and text");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i3 = 0; i3 < size2; i3 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i3), arrayList2, i3, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            wg4 m985g = AbstractC0302h.m985g(Boolean.FALSE);
            wg4 m985g2 = AbstractC0302h.m985g(Boolean.TRUE);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new kl4(4);
                gp0Var.m11851o0(m11815Q);
            }
            CustomizePrivacyComposable(null, c2443hi, c2443hi2, m985g, m985g2, true, false, (Function1) m11815Q, gp0Var, 12779520, 65);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(3);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextEnterprisePreview$lambda$2$0(UserPrivacyPreferences userPrivacyPreferences) {
        userPrivacyPreferences.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextEnterprisePreview$lambda$3(int i, yo0 yo0Var, int i2) {
        PrivacyNoticeTextEnterprisePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PrivacyNoticeTextLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(705344509);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Your data is safe");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i2 = 0; i2 < size; i2 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i2), arrayList, i2, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "Choose how flow handles your voice and text");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i3 = 0; i3 < size2; i3 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i3), arrayList2, i3, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            wg4 m985g = AbstractC0302h.m985g(Boolean.TRUE);
            wg4 m985g2 = AbstractC0302h.m985g(Boolean.FALSE);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new kl4(5);
                gp0Var.m11851o0(m11815Q);
            }
            CustomizePrivacyComposable(null, c2443hi, c2443hi2, m985g, m985g2, false, true, (Function1) m11815Q, gp0Var, 14352384, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(4);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextLoadingPreview$lambda$2$0(UserPrivacyPreferences userPrivacyPreferences) {
        userPrivacyPreferences.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextLoadingPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        PrivacyNoticeTextLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PrivacyNoticeTextPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1264650369);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            StringBuilder sb = new StringBuilder(16);
            ArrayList m11493o = AbstractC2387g.m11493o();
            String m9164n = db0.m9164n(sb, "Your data is safe");
            ArrayList arrayList = new ArrayList(m11493o.size());
            int size = m11493o.size();
            for (int i2 = 0; i2 < size; i2 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i2), arrayList, i2, 1)) {
            }
            C2443hi c2443hi = new C2443hi(m9164n, arrayList);
            StringBuilder sb2 = new StringBuilder(16);
            ArrayList m11493o2 = AbstractC2387g.m11493o();
            String m9164n2 = db0.m9164n(sb2, "Choose how flow handles your voice and text");
            ArrayList arrayList2 = new ArrayList(m11493o2.size());
            int size2 = m11493o2.size();
            for (int i3 = 0; i3 < size2; i3 = AbstractC2387g.m11479a(sb2, (C2280ei) m11493o2.get(i3), arrayList2, i3, 1)) {
            }
            C2443hi c2443hi2 = new C2443hi(m9164n2, arrayList2);
            wg4 m985g = AbstractC0302h.m985g(Boolean.TRUE);
            wg4 m985g2 = AbstractC0302h.m985g(Boolean.FALSE);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new kl4(6);
                gp0Var.m11851o0(m11815Q);
            }
            CustomizePrivacyComposable(null, c2443hi, c2443hi2, m985g, m985g2, false, false, (Function1) m11815Q, gp0Var, 12779520, 65);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(5);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextPreview$lambda$2$0(UserPrivacyPreferences userPrivacyPreferences) {
        userPrivacyPreferences.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyNoticeTextPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        PrivacyNoticeTextPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/RequestBackgroundExecutionComposableKt.java =====
package com.wispr.p010ui.onboarding.composable;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import coil3.compose.AsyncImagePainter;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.onboarding.viewmodel.OnboardingViewModel;
import com.wispr.p010ui.protection.DeviceProtectionManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import p000.AbstractC2387g;
import p000.AbstractC3839wo;
import p000.C2280ei;
import p000.C2317fi;
import p000.C2443hi;
import p000.C3235kh;
import p000.C3404lo;
import p000.C3482nq;
import p000.C3707t6;
import p000.C3775uz;
import p000.C3878xq;
import p000.av3;
import p000.b00;
import p000.b22;
import p000.ba4;
import p000.ck5;
import p000.cl2;
import p000.d46;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ir5;
import p000.j45;
import p000.k10;
import p000.kh3;
import p000.ku0;
import p000.ll4;
import p000.ls2;
import p000.m95;
import p000.n95;
import p000.nf4;
import p000.nn0;
import p000.np4;
import p000.nx3;
import p000.o70;
import p000.ok2;
import p000.ol0;
import p000.pn0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.qw6;
import p000.t05;
import p000.t40;
import p000.tf4;
import p000.tf6;
import p000.v12;
import p000.vk2;
import p000.vo0;
import p000.w12;
import p000.w66;
import p000.wg4;
import p000.wh3;
import p000.wk0;
import p000.x02;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zk2;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001ao\u0010\u0010\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\r\u001a\u00020\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0015\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001c\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%\"\u0014\u0010'\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%\"\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010%¨\u0006)"}, m14736d2 = {"Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;", "manufacturer", "Lcom/wispr/ui/onboarding/composable/RequestBackgroundExecutionContent;", "requestBackgroundExecutionContent", "(Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;)Lcom/wispr/ui/onboarding/composable/RequestBackgroundExecutionContent;", "Lzt5;", "", "isBatteryOptimizationExempt", "Lkotlin/Function0;", "", "onPermissionGranted", "onSkip", "manufacturerOverride", "hasStartedBatteryMonitor", "onStartBatteryMonitor", "onStopBatteryMonitor", "RequestBackgroundExecutionComposable", "(Lzt5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wispr/ui/protection/DeviceProtectionManager$Manufacturer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "", "Lcom/wispr/ui/onboarding/composable/BatteryOptionContent;", "options", "XiaomiBatteryOptions", "(Ljava/util/List;Lyo0;I)V", "option", "XiaomiBatteryOptionCard", "(Lcom/wispr/ui/onboarding/composable/BatteryOptionContent;Lyo0;I)V", "RequestBackgroundExecutionPreview", "(Lyo0;I)V", "RequestBackgroundExecutionXiaomiPreview", "Le95;", "XiaomiOptionShape", "Le95;", "Lbf1;", "XiaomiOptionWidth", "F", "Lwk0;", "XiaomiOptionSelectedBg", "J", "XiaomiOptionDefaultBg", "XiaomiOptionSelectedText", "XiaomiOptionDefaultText", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RequestBackgroundExecutionComposableKt {
    private static final e95 XiaomiOptionShape = f95.m10457b(6.0f);
    private static final float XiaomiOptionWidth = 240.0f;
    private static final long XiaomiOptionSelectedBg = dd0.m9307f(4292865279L);
    private static final long XiaomiOptionDefaultBg = dd0.m9307f(4294046193L);
    private static final long XiaomiOptionSelectedText = dd0.m9307f(4278677503L);
    private static final long XiaomiOptionDefaultText = dd0.m9307f(4278190080L);

    /* JADX WARN: Removed duplicated region for block: B:116:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RequestBackgroundExecutionComposable(zt5 zt5Var, Function0<Unit> function0, Function0<Unit> function02, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0<Unit> function03, Function0<Unit> function04, yo0 yo0Var, int i, int i2) {
        boolean z2;
        int i3;
        Function0<Unit> function05;
        int i4;
        Function0<Unit> function06;
        Function0<Unit> function07;
        gp0 gp0Var;
        int i5;
        DeviceProtectionManager.Manufacturer manufacturer2;
        t05 m11860u;
        Function0<Unit> function08;
        C2443hi m10555i;
        zt5Var.getClass();
        function0.getClass();
        function02.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1917456594);
        int i6 = (i & 6) == 0 ? (gp0Var2.m11832f(zt5Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= gp0Var2.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= gp0Var2.m11836h(function02) ? y13.f42929j : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i6 |= 3072;
        } else if ((i & 3072) == 0) {
            i6 |= gp0Var2.m11828d(manufacturer == null ? -1 : manufacturer.ordinal()) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i6 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i6 |= gp0Var2.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i3 = i2 & 32;
            if (i3 == 0) {
                i6 |= 196608;
            } else if ((196608 & i) == 0) {
                function05 = function03;
                i6 |= gp0Var2.m11836h(function05) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                i4 = i2 & 64;
                if (i4 != 0) {
                    i6 |= 1572864;
                    function06 = function04;
                } else {
                    function06 = function04;
                    if ((i & 1572864) == 0) {
                        i6 |= gp0Var2.m11836h(function06) ? 1048576 : 524288;
                    }
                }
                if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) != 599186)) {
                    DeviceProtectionManager.Manufacturer manufacturer3 = i7 != 0 ? null : manufacturer;
                    boolean z3 = i8 != 0 ? false : z2;
                    tf6 tf6Var = xo0.f42596a;
                    if (i3 != 0) {
                        Object m11815Q = gp0Var2.m11815Q();
                        if (m11815Q == tf6Var) {
                            m11815Q = new np4(24);
                            gp0Var2.m11851o0(m11815Q);
                        }
                        function08 = (Function0) m11815Q;
                    } else {
                        function08 = function05;
                    }
                    if (i4 != 0) {
                        Object m11815Q2 = gp0Var2.m11815Q();
                        if (m11815Q2 == tf6Var) {
                            m11815Q2 = new np4(25);
                            gp0Var2.m11851o0(m11815Q2);
                        }
                        function06 = (Function0) m11815Q2;
                    }
                    Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                    boolean z4 = (i6 & 7168) == 2048;
                    Object m11815Q3 = gp0Var2.m11815Q();
                    if (z4 || m11815Q3 == tf6Var) {
                        m11815Q3 = manufacturer3 == null ? DeviceProtectionManager.INSTANCE.getManufacturer() : manufacturer3;
                        gp0Var2.m11851o0(m11815Q3);
                    }
                    DeviceProtectionManager.Manufacturer manufacturer4 = (DeviceProtectionManager.Manufacturer) m11815Q3;
                    boolean m11828d = gp0Var2.m11828d(manufacturer4.ordinal());
                    Object m11815Q4 = gp0Var2.m11815Q();
                    if (m11828d || m11815Q4 == tf6Var) {
                        m11815Q4 = requestBackgroundExecutionContent(manufacturer4);
                        gp0Var2.m11851o0(m11815Q4);
                    }
                    RequestBackgroundExecutionContent requestBackgroundExecutionContent = (RequestBackgroundExecutionContent) m11815Q4;
                    Object m11815Q5 = gp0Var2.m11815Q();
                    if (m11815Q5 == tf6Var) {
                        qw6 qw6Var = new qw6(context);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        C3235kh c3235kh = new C3235kh();
                        nn0 nn0Var = new nn0(0);
                        nn0Var.f32504e = c3235kh;
                        VarHandle.storeStoreFence();
                        arrayList5.add(nn0Var);
                        qw6Var.f35880i = new pn0(t40.m19330W(arrayList), t40.m19330W(arrayList2), t40.m19330W(arrayList3), t40.m19330W(arrayList4), t40.m19330W(arrayList5));
                        m11815Q5 = qw6Var.m18409g();
                        gp0Var2.m11851o0(m11815Q5);
                    }
                    ok2 ok2Var = (ok2) m11815Q5;
                    boolean m11832f = gp0Var2.m11832f(requestBackgroundExecutionContent.getDescription()) | gp0Var2.m11832f(requestBackgroundExecutionContent.getDescriptionBoldPart());
                    Object m11815Q6 = gp0Var2.m11815Q();
                    if (m11832f || m11815Q6 == tf6Var) {
                        if (requestBackgroundExecutionContent.getDescriptionBoldPart() == null) {
                            StringBuilder sb = new StringBuilder(16);
                            ArrayList m11493o = AbstractC2387g.m11493o();
                            new ArrayList();
                            sb.append(requestBackgroundExecutionContent.getDescription());
                            String sb2 = sb.toString();
                            ArrayList arrayList6 = new ArrayList(m11493o.size());
                            int i9 = 0;
                            for (int size = m11493o.size(); i9 < size; size = size) {
                                i9 = AbstractC2387g.m11479a(sb, (C2280ei) m11493o.get(i9), arrayList6, i9, 1);
                                m11493o = m11493o;
                            }
                            m10555i = new C2443hi(sb2, arrayList6);
                        } else {
                            C2317fi c2317fi = new C2317fi();
                            String descriptionBoldPart = requestBackgroundExecutionContent.getDescriptionBoldPart();
                            int m15167L = StringsKt.m15167L(requestBackgroundExecutionContent.getDescription(), descriptionBoldPart, 0, false, 6);
                            if (m15167L < 0) {
                                c2317fi.m10549c(requestBackgroundExecutionContent.getDescription());
                            } else {
                                c2317fi.m10549c(requestBackgroundExecutionContent.getDescription().substring(0, m15167L));
                                int m10554h = c2317fi.m10554h(new ir5(0L, 0L, b22.f7395O, (v12) null, (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65531));
                                try {
                                    c2317fi.m10549c(descriptionBoldPart);
                                    c2317fi.m10551e(m10554h);
                                    c2317fi.m10549c(requestBackgroundExecutionContent.getDescription().substring(descriptionBoldPart.length() + m15167L));
                                } catch (Throwable th) {
                                    c2317fi.m10551e(m10554h);
                                    throw th;
                                }
                            }
                            m10555i = c2317fi.m10555i();
                        }
                        m11815Q6 = m10555i;
                        gp0Var2.m11851o0(m11815Q6);
                    }
                    C2443hi c2443hi = (C2443hi) m11815Q6;
                    int i10 = nf4.m16955j(1, gp0Var2).f40660a.f41797a;
                    xu3 xu3Var = xu3.f42743d;
                    av3 m17278w = i10 < 600 ? nx3.m17278w(AbstractC0119b.m626e(xu3Var, 1.0f), ThemeKt.getDefaultLargeRoundedCornerShape()) : AbstractC0119b.m626e(AbstractC0119b.m641t(xu3Var, 0.0f, 350.0f, 1), 1.0f);
                    StringBuilder sb3 = new StringBuilder(16);
                    ArrayList m11493o2 = AbstractC2387g.m11493o();
                    new ArrayList();
                    sb3.append(requestBackgroundExecutionContent.getTitle());
                    String sb4 = sb3.toString();
                    ArrayList arrayList7 = new ArrayList(m11493o2.size());
                    int size2 = m11493o2.size();
                    Function0<Unit> function09 = function06;
                    int i11 = 0;
                    while (i11 < size2) {
                        i11 = AbstractC2387g.m11479a(sb3, (C2280ei) m11493o2.get(i11), arrayList7, i11, 1);
                        size2 = size2;
                        m11493o2 = m11493o2;
                    }
                    C2443hi c2443hi2 = new C2443hi(sb4, arrayList7);
                    boolean showXiaomiOptions = true ^ requestBackgroundExecutionContent.getShowXiaomiOptions();
                    b00 b00Var = new b00(4);
                    b00Var.f7352i = requestBackgroundExecutionContent;
                    b00Var.f7353v = context;
                    b00Var.f7354w = ok2Var;
                    b00Var.f7351e = m17278w;
                    VarHandle.storeStoreFence();
                    C0303a m12497E = i13.m12497E(923987177, b00Var, gp0Var2);
                    j45 j45Var = new j45();
                    j45Var.f25384d = zt5Var;
                    j45Var.f25385e = function0;
                    j45Var.f25386i = requestBackgroundExecutionContent;
                    j45Var.f25387v = manufacturer4;
                    j45Var.f25388w = z3;
                    j45Var.f25381A = function08;
                    j45Var.f25382B = function09;
                    j45Var.f25383L = function02;
                    VarHandle.storeStoreFence();
                    C0303a m12497E2 = i13.m12497E(1280522810, j45Var, gp0Var2);
                    gp0Var = gp0Var2;
                    function07 = function02;
                    i5 = 2;
                    OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(null, c2443hi2, c2443hi, null, showXiaomiOptions, null, null, false, m12497E, null, m12497E2, gp0Var, 100663296, 6, 745);
                    function05 = function08;
                    function06 = function09;
                    z2 = z3;
                    manufacturer2 = manufacturer3;
                } else {
                    function07 = function02;
                    gp0Var = gp0Var2;
                    i5 = 2;
                    gp0Var.m11820Y();
                    manufacturer2 = manufacturer;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    k10 k10Var = new k10(i5);
                    k10Var.f26525e = zt5Var;
                    k10Var.f26526i = function0;
                    k10Var.f26527v = function07;
                    k10Var.f26528w = manufacturer2;
                    k10Var.f26519A = z2;
                    k10Var.f26520B = function05;
                    k10Var.f26521L = function06;
                    k10Var.f26522M = i;
                    k10Var.f26523N = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = k10Var;
                    return;
                }
                return;
            }
            function05 = function03;
            i4 = i2 & 64;
            if (i4 != 0) {
            }
            if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) != 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z2 = z;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        function05 = function03;
        i4 = i2 & 64;
        if (i4 != 0) {
        }
        if (gp0Var2.m11817V(i6 & 1, (i6 & 599187) != 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestBackgroundExecutionComposable$lambda$7(RequestBackgroundExecutionContent requestBackgroundExecutionContent, Context context, ok2 ok2Var, av3 av3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (requestBackgroundExecutionContent.getShowXiaomiOptions()) {
            gp0Var.m11831e0(56637034);
            XiaomiBatteryOptions(requestBackgroundExecutionContent.getOptions(), gp0Var, 0);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(56738218);
            av3 m18211U = qa7.m18211U(AbstractC0329d.m1098d(xu3.f42743d, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 524031), 0.0f, 0.0f, 0.0f, OnboardingViewModel.INSTANCE.m22870getOnboardingBottomPaddingD9Ej5fM(), 7);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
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
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            vk2 vk2Var = new vk2(context);
            vk2Var.f40461c = Integer.valueOf(C1966R.raw.bg_apps_loop);
            cl2.m3119a(vk2Var);
            zk2 m20082a = vk2Var.m20082a();
            ku0.f29498a.getClass();
            ls2.m16220b(new C3878xq(m20082a, (C3482nq) gp0Var.m11840j(kh3.f27036a), ok2Var), av3Var, AsyncImagePainter.f9240Z, g26.f18678L, g26.f18701h0, gp0Var, 1572912, 0);
            gp0Var.m11854q(true);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestBackgroundExecutionComposable$lambda$8(zt5 zt5Var, Function0 function0, RequestBackgroundExecutionContent requestBackgroundExecutionContent, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function02, Function0 function03, Function0 function04, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            BatteryStepCtaKt.BatteryStepPrimaryButton(requestBackgroundExecutionContent.getPrimaryButtonText(), zt5Var, manufacturer, requestBackgroundExecutionContent.getShowXiaomiOptions(), z, function02, function03, null, gp0Var, 0, 128);
            if (requestBackgroundExecutionContent.getShowSkipButton()) {
                gp0Var.m11831e0(-736397712);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, DpSize.INSTANCE.m22715getSmallD9Ej5fM()));
                ButtonComponentsKt.m22736PrimaryButtontSWGlSI(ModifierExtensionKt.maxWidth360dp(xu3Var), false, "Skip", ba4.m2351j(16), null, new o70(wk0.f41513f, ColorKt.getM3Gray(), wk0.m20551c(0.3f, ColorKt.getM3Gray()), wk0.m20551c(0.3f, ColorKt.getM3Gray())), null, 0L, function04, gp0Var, 3456, 210);
                gp0Var = gp0Var;
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(-735657742);
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
            BatteryStepCtaKt.BatteryPermissionGrantedEffect(zt5Var, function0, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestBackgroundExecutionComposable$lambda$9(zt5 zt5Var, Function0 function0, Function0 function02, DeviceProtectionManager.Manufacturer manufacturer, boolean z, Function0 function03, Function0 function04, int i, int i2, yo0 yo0Var, int i3) {
        RequestBackgroundExecutionComposable(zt5Var, function0, function02, manufacturer, z, function03, function04, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void RequestBackgroundExecutionPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1350440323);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            wg4 m985g = AbstractC0302h.m985g(Boolean.FALSE);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new np4(22);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new np4(23);
                gp0Var.m11851o0(m11815Q2);
            }
            RequestBackgroundExecutionComposable(m985g, function0, (Function0) m11815Q2, DeviceProtectionManager.Manufacturer.GOOGLE, false, null, null, gp0Var, 3504, 112);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(16);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestBackgroundExecutionPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        RequestBackgroundExecutionPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void RequestBackgroundExecutionXiaomiPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-900260152);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            wg4 m985g = AbstractC0302h.m985g(Boolean.FALSE);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new np4(20);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new np4(21);
                gp0Var.m11851o0(m11815Q2);
            }
            RequestBackgroundExecutionComposable(m985g, function0, (Function0) m11815Q2, DeviceProtectionManager.Manufacturer.XIAOMI, false, null, null, gp0Var, 3504, 112);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(15);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequestBackgroundExecutionXiaomiPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        RequestBackgroundExecutionXiaomiPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void XiaomiBatteryOptionCard(BatteryOptionContent batteryOptionContent, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1438252630);
        if ((i & 6) == 0) {
            i2 = i | (gp0Var.m11832f(batteryOptionContent) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            float f = batteryOptionContent.isDimmed() ? 0.4f : 1.0f;
            xu3 xu3Var = xu3.f42743d;
            av3 m21732g = zx6.m21732g(xu3Var, f);
            e95 e95Var = XiaomiOptionShape;
            av3 m640s = AbstractC0119b.m640s(nx3.m17272q(tf4.m19418I(m21732g, 4.0f, e95Var, 0L, 0L, 28), batteryOptionContent.isSelected() ? XiaomiOptionSelectedBg : XiaomiOptionDefaultBg, e95Var), XiaomiOptionWidth);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(AbstractC0119b.m628g(m640s, dpSize.m22716getXxLargeD9Ej5fM()), dpSize.m22715getSmallD9Ej5fM(), 0.0f, 2);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41615g, g26.f18684R, gp0Var, 54);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            h76.m12055d(batteryOptionContent.getLabel(), null, batteryOptionContent.isSelected() ? XiaomiOptionSelectedText : XiaomiOptionDefaultText, null, ba4.m2351j(11), b22.f7394N, 0L, null, ba4.m2351j(17), 0, false, 0, 0, null, null, gp0Var, 1597440, 48, 260010);
            gp0Var = gp0Var;
            if (batteryOptionContent.isSelected()) {
                gp0Var.m11831e0(723411539);
                h76.m12055d("✓", null, XiaomiOptionSelectedText, null, ba4.m2351j(16), b22.f7395O, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 1597830, 0, 262058);
                gp0Var = gp0Var;
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(723603584);
                nf4.m16947b(gp0Var, AbstractC0119b.m640s(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3707t6 c3707t6 = new C3707t6(10);
            c3707t6.f38298i = batteryOptionContent;
            c3707t6.f38297e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3707t6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XiaomiBatteryOptionCard$lambda$1(BatteryOptionContent batteryOptionContent, int i, yo0 yo0Var, int i2) {
        XiaomiBatteryOptionCard(batteryOptionContent, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void XiaomiBatteryOptions(List<BatteryOptionContent> list, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1191875328);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 3) != 2)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(14.0f), g26.f18686T, gp0Var, 6);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3.f42743d);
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
            gp0Var.m11831e0(1653644636);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                XiaomiBatteryOptionCard((BatteryOptionContent) it.next(), gp0Var, 0);
            }
            gp0Var.m11854q(false);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3404lo c3404lo = new C3404lo(i3);
            c3404lo.f30381e = list;
            c3404lo.f30382i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3404lo;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit XiaomiBatteryOptions$lambda$1(List list, int i, yo0 yo0Var, int i2) {
        XiaomiBatteryOptions(list, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final RequestBackgroundExecutionContent requestBackgroundExecutionContent(DeviceProtectionManager.Manufacturer manufacturer) {
        manufacturer.getClass();
        if (manufacturer != DeviceProtectionManager.Manufacturer.XIAOMI) {
            return new RequestBackgroundExecutionContent("Keep Flow running in the background", "This keeps Flow ready when you need it. You can change this anytime in settings.", null, "Allow", true, false, null, 68, null);
        }
        return new RequestBackgroundExecutionContent("Keep Wispr Flow running in the background", "Select No restrictions", "No restrictions", "Open settings", true, true, C3246b.m14801j(new BatteryOptionContent("No restrictions", true, false, 4, null), new BatteryOptionContent("Battery saver (recommended)", false, true)));
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/RequestBackgroundExecutionContent.java =====
package com.wispr.p010ui.onboarding.composable;

import io.customer.messagingpush.CustomerIOPushNotificationHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC2387g;
import p000.db0;
import p000.xp5;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JW\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0014\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0000¨\u0006&"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/RequestBackgroundExecutionContent;", "", CustomerIOPushNotificationHandler.TITLE_KEY, "", "description", "descriptionBoldPart", "primaryButtonText", "showSkipButton", "", "showXiaomiOptions", "options", "", "Lcom/wispr/ui/onboarding/composable/BatteryOptionContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getDescriptionBoldPart", "getPrimaryButtonText", "getShowSkipButton", "()Z", "getShowXiaomiOptions", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class RequestBackgroundExecutionContent {
    public static final int $stable = 8;
    private final String description;
    private final String descriptionBoldPart;
    private final List<BatteryOptionContent> options;
    private final String primaryButtonText;
    private final boolean showSkipButton;
    private final boolean showXiaomiOptions;
    private final String title;

    public RequestBackgroundExecutionContent(String str, String str2, String str3, String str4, boolean z, boolean z2, List<BatteryOptionContent> list) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        list.getClass();
        this.title = str;
        this.description = str2;
        this.descriptionBoldPart = str3;
        this.primaryButtonText = str4;
        this.showSkipButton = z;
        this.showXiaomiOptions = z2;
        this.options = list;
    }

    public static /* synthetic */ RequestBackgroundExecutionContent copy$default(RequestBackgroundExecutionContent requestBackgroundExecutionContent, String str, String str2, String str3, String str4, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = requestBackgroundExecutionContent.title;
        }
        if ((i & 2) != 0) {
            str2 = requestBackgroundExecutionContent.description;
        }
        if ((i & 4) != 0) {
            str3 = requestBackgroundExecutionContent.descriptionBoldPart;
        }
        if ((i & 8) != 0) {
            str4 = requestBackgroundExecutionContent.primaryButtonText;
        }
        if ((i & 16) != 0) {
            z = requestBackgroundExecutionContent.showSkipButton;
        }
        if ((i & 32) != 0) {
            z2 = requestBackgroundExecutionContent.showXiaomiOptions;
        }
        if ((i & 64) != 0) {
            list = requestBackgroundExecutionContent.options;
        }
        boolean z3 = z2;
        List list2 = list;
        boolean z4 = z;
        String str5 = str3;
        return requestBackgroundExecutionContent.copy(str, str2, str5, str4, z4, z3, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescriptionBoldPart() {
        return this.descriptionBoldPart;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getShowSkipButton() {
        return this.showSkipButton;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getShowXiaomiOptions() {
        return this.showXiaomiOptions;
    }

    public final List<BatteryOptionContent> component7() {
        return this.options;
    }

    public final RequestBackgroundExecutionContent copy(String title, String description, String descriptionBoldPart, String primaryButtonText, boolean showSkipButton, boolean showXiaomiOptions, List<BatteryOptionContent> options) {
        title.getClass();
        description.getClass();
        primaryButtonText.getClass();
        options.getClass();
        return new RequestBackgroundExecutionContent(title, description, descriptionBoldPart, primaryButtonText, showSkipButton, showXiaomiOptions, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestBackgroundExecutionContent)) {
            return false;
        }
        RequestBackgroundExecutionContent requestBackgroundExecutionContent = (RequestBackgroundExecutionContent) other;
        return Intrinsics.m14858c(this.title, requestBackgroundExecutionContent.title) && Intrinsics.m14858c(this.description, requestBackgroundExecutionContent.description) && Intrinsics.m14858c(this.descriptionBoldPart, requestBackgroundExecutionContent.descriptionBoldPart) && Intrinsics.m14858c(this.primaryButtonText, requestBackgroundExecutionContent.primaryButtonText) && this.showSkipButton == requestBackgroundExecutionContent.showSkipButton && this.showXiaomiOptions == requestBackgroundExecutionContent.showXiaomiOptions && Intrinsics.m14858c(this.options, requestBackgroundExecutionContent.options);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDescriptionBoldPart() {
        return this.descriptionBoldPart;
    }

    public final List<BatteryOptionContent> getOptions() {
        return this.options;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final boolean getShowSkipButton() {
        return this.showSkipButton;
    }

    public final boolean getShowXiaomiOptions() {
        return this.showXiaomiOptions;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int m20974f = xp5.m20974f(this.title.hashCode() * 31, this.description, 31);
        String str = this.descriptionBoldPart;
        return this.options.hashCode() + xp5.m20973e(xp5.m20973e(xp5.m20974f((m20974f + (str == null ? 0 : str.hashCode())) * 31, this.primaryButtonText, 31), 31, this.showSkipButton), 31, this.showXiaomiOptions);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.description;
        String str3 = this.descriptionBoldPart;
        String str4 = this.primaryButtonText;
        boolean z = this.showSkipButton;
        boolean z2 = this.showXiaomiOptions;
        List<BatteryOptionContent> list = this.options;
        StringBuilder m11491m = AbstractC2387g.m11491m("RequestBackgroundExecutionContent(title=", str, ", description=", str2, ", descriptionBoldPart=");
        xp5.m20992x(m11491m, str3, ", primaryButtonText=", str4, ", showSkipButton=");
        db0.m9148B(m11491m, z, ", showXiaomiOptions=", z2, ", options=");
        return AbstractC2387g.m11488j(m11491m, list, ")");
    }

    public RequestBackgroundExecutionContent(String str, String str2, String str3, String str4, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, str4, z, z2, (i & 64) != 0 ? EmptyList.f27311d : list);
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/TiyMockChrome.java =====
package com.wispr.p010ui.onboarding.composable;

import kotlin.Metadata;
import kotlin.enums.AbstractC3261a;
import p000.qm1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/TiyMockChrome;", "", "<init>", "(Ljava/lang/String;I)V", "WHATSAPP", "GMAIL", "NOTES", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TiyMockChrome {
    private static final /* synthetic */ qm1 $ENTRIES;
    private static final /* synthetic */ TiyMockChrome[] $VALUES;
    public static final TiyMockChrome WHATSAPP = new TiyMockChrome("WHATSAPP", 0);
    public static final TiyMockChrome GMAIL = new TiyMockChrome("GMAIL", 1);
    public static final TiyMockChrome NOTES = new TiyMockChrome("NOTES", 2);

    private static final /* synthetic */ TiyMockChrome[] $values() {
        return new TiyMockChrome[]{WHATSAPP, GMAIL, NOTES};
    }

    static {
        TiyMockChrome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC3261a.m14855a($values);
    }

    private TiyMockChrome(String str, int i) {
    }

    public static qm1 getEntries() {
        return $ENTRIES;
    }

    public static TiyMockChrome valueOf(String str) {
        return (TiyMockChrome) Enum.valueOf(TiyMockChrome.class, str);
    }

    public static TiyMockChrome[] values() {
        return (TiyMockChrome[]) $VALUES.clone();
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/UserPrivacyPreferences.java =====
package com.wispr.p010ui.onboarding.composable;

import com.wispr.shared.preferences.PreferenceKeys;
import kotlin.Metadata;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/UserPrivacyPreferences;", "", PreferenceKeys.KEY_HELP_US_IMPROVE_ON, "", PreferenceKeys.KEY_PRIVACY_MODE_ON, "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "ui", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UserPrivacyPreferences {
    public static final int $stable = 0;
    private final boolean isHelpUsImproveOn;
    private final boolean isPrivacyModeOn;

    public UserPrivacyPreferences(boolean z, boolean z2) {
        this.isHelpUsImproveOn = z;
        this.isPrivacyModeOn = z2;
    }

    public static /* synthetic */ UserPrivacyPreferences copy$default(UserPrivacyPreferences userPrivacyPreferences, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = userPrivacyPreferences.isHelpUsImproveOn;
        }
        if ((i & 2) != 0) {
            z2 = userPrivacyPreferences.isPrivacyModeOn;
        }
        return userPrivacyPreferences.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsHelpUsImproveOn() {
        return this.isHelpUsImproveOn;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsPrivacyModeOn() {
        return this.isPrivacyModeOn;
    }

    public final UserPrivacyPreferences copy(boolean isHelpUsImproveOn, boolean isPrivacyModeOn) {
        return new UserPrivacyPreferences(isHelpUsImproveOn, isPrivacyModeOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPrivacyPreferences)) {
            return false;
        }
        UserPrivacyPreferences userPrivacyPreferences = (UserPrivacyPreferences) other;
        return this.isHelpUsImproveOn == userPrivacyPreferences.isHelpUsImproveOn && this.isPrivacyModeOn == userPrivacyPreferences.isPrivacyModeOn;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPrivacyModeOn) + (Boolean.hashCode(this.isHelpUsImproveOn) * 31);
    }

    public final boolean isHelpUsImproveOn() {
        return this.isHelpUsImproveOn;
    }

    public final boolean isPrivacyModeOn() {
        return this.isPrivacyModeOn;
    }

    public String toString() {
        return "UserPrivacyPreferences(isHelpUsImproveOn=" + this.isHelpUsImproveOn + ", isPrivacyModeOn=" + this.isPrivacyModeOn + ")";
    }
}
