
// ===== FILE: com/wispr/p010ui/legal/AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1.java =====
package com.wispr.p010ui.legal;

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
@sz0(m19200c = "com.wispr.ui.legal.AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1", m19201f = "AccessibilityLegalScreen.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ Function0 f14337d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1(Function0 function0, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14337d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1(this.f14337d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        this.f14337d.invoke();
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/legal/AccessibilityLegalScreenKt.java =====
package com.wispr.p010ui.legal;

import android.content.Context;
import android.content.Intent;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import com.wispr.design.DpSize;
import com.wispr.p010ui.extension.WindowGuardsKt;
import com.wispr.p010ui.onboarding.OnboardingScreenKt;
import com.wispr.p010ui.onboarding.composable.AccessibilityLegalComposableKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.C2303f4;
import p000.C2392g4;
import p000.C2429h4;
import p000.av3;
import p000.ec4;
import p000.f35;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.ib2;
import p000.ls2;
import p000.mp6;
import p000.qa7;
import p000.qc4;
import p000.qn3;
import p000.ra0;
import p000.t05;
import p000.tj1;
import p000.uh3;
import p000.vo0;
import p000.vw0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aC\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lcom/wispr/ui/legal/LegalViewModel;", "legalViewModel", "Lkotlin/Function0;", "", "onPermissionGranted", "onBackPressed", "onAgreedAndOpenSettings", "AccessibilityLegalScreen", "(Lcom/wispr/ui/legal/LegalViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityLegalScreenKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018e  */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccessibilityLegalScreen(LegalViewModel legalViewModel, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var;
        LegalViewModel legalViewModel2;
        ?? r0;
        int i4;
        LegalViewModel legalViewModel3;
        int i5;
        gp0 gp0Var2;
        boolean booleanValue;
        boolean m11836h;
        boolean z;
        int i6;
        function0.getClass();
        function02.getClass();
        function03.getClass();
        gp0 gp0Var3 = (gp0) yo0Var;
        gp0Var3.m11835g0(-637703406);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                if ((i & 8) == 0 ? gp0Var3.m11832f(legalViewModel) : gp0Var3.m11836h(legalViewModel)) {
                    i6 = 4;
                    i3 = i6 | i;
                }
            }
            i6 = 2;
            i3 = i6 | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var3.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var3.m11836h(function02) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var3.m11836h(function03) ? 2048 : 1024;
        }
        if (gp0Var3.m11817V(i3 & 1, (i3 & 1171) != 1170)) {
            gp0Var3.m11823a0();
            if ((i & 1) == 0 || gp0Var3.m11801C()) {
                if ((i2 & 1) != 0) {
                    mp6 m19815a = uh3.m19815a(gp0Var3);
                    if (m19815a == null) {
                        ra0.m18551p("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return;
                    }
                    gp0 gp0Var4 = gp0Var3;
                    r0 = 0;
                    i4 = i3 & (-15);
                    legalViewModel3 = (LegalViewModel) qc4.m18243A(f35.f17688a.getOrCreateKotlinClass(LegalViewModel.class), m19815a, null, ls2.m16230n(m19815a, gp0Var4), m19815a instanceof ib2 ? ((ib2) m19815a).getDefaultViewModelCreationExtras() : vw0.f40740b, gp0Var4);
                    i5 = 1;
                    gp0Var2 = gp0Var4;
                    gp0Var2.m11856r();
                    WindowGuardsKt.ObscuredTouchFilter(gp0Var2, r0);
                    Context context = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                    zt5 zt5Var = (zt5) OnboardingScreenKt.rememberAccessibilityPermissionState(null, gp0Var2, r0, i5).f27293d;
                    zt5 rememberAccessibilityShortcutEnabledState = OnboardingScreenKt.rememberAccessibilityShortcutEnabledState(gp0Var2, r0);
                    booleanValue = ((Boolean) zt5Var.getValue()).booleanValue();
                    Object obj = xo0.f42596a;
                    if (booleanValue || ((Boolean) rememberAccessibilityShortcutEnabledState.getValue()).booleanValue()) {
                        gp0Var2.m11831e0(-1180848752);
                        gp0Var2.m11854q(r0);
                    } else {
                        gp0Var2.m11831e0(-1180941969);
                        boolean z2 = (i4 & 112) == 32 ? true : r0;
                        Object m11815Q = gp0Var2.m11815Q();
                        if (z2 || m11815Q == obj) {
                            m11815Q = new AccessibilityLegalScreenKt$AccessibilityLegalScreen$1$1(function0, null);
                            gp0Var2.m11851o0(m11815Q);
                        }
                        tj1.m19490d(gp0Var2, "permissionGranted", (Function2) m11815Q);
                        gp0Var2.m11854q(r0);
                    }
                    DpSize dpSize = DpSize.INSTANCE;
                    av3 m18210T = qa7.m18210T(xu3.f42743d, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM() + dpSize.m22718getXxxLargeD9Ej5fM());
                    qn3 m20769d = x40.m20769d(g26.f18716v, r0);
                    int hashCode = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l = gp0Var2.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18210T);
                    vo0.f40536a.getClass();
                    Function0 function04 = C0370d.f4407b;
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                        gp0Var2.m11857r0();
                    } else {
                        gp0Var2.m11842k(function04);
                    }
                    ha4.m12129z(gp0Var2, m20769d, C0370d.f4412g);
                    ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                    ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                    ha4.m12126w(gp0Var2, C0370d.f4416k);
                    ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                    int i7 = (i4 & 14) ^ 6;
                    m11836h = ((i7 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4) | gp0Var2.m11836h(context) | ((i4 & 7168) != 2048);
                    Object m11815Q2 = gp0Var2.m11815Q();
                    Object obj2 = m11815Q2;
                    if (!m11836h || m11815Q2 == obj) {
                        C2303f4 c2303f4 = new C2303f4(0);
                        c2303f4.f17708i = legalViewModel3;
                        c2303f4.f17709v = context;
                        c2303f4.f17707e = function03;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c2303f4);
                        obj2 = c2303f4;
                    }
                    Function0 function05 = (Function0) obj2;
                    z = ((i4 & 896) != 256) | ((i7 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4);
                    Object m11815Q3 = gp0Var2.m11815Q();
                    Object obj3 = m11815Q3;
                    if (!z || m11815Q3 == obj) {
                        C2392g4 c2392g4 = new C2392g4(0);
                        c2392g4.f18749e = legalViewModel3;
                        c2392g4.f18750i = function02;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c2392g4);
                        obj3 = c2392g4;
                    }
                    gp0 gp0Var5 = gp0Var2;
                    legalViewModel2 = legalViewModel3;
                    AccessibilityLegalComposableKt.AccessibilityLegalComposable(null, function05, (Function0) obj3, gp0Var5, 0, 1);
                    gp0Var = gp0Var5;
                    gp0Var.m11854q(true);
                }
                int i8 = i3;
                r0 = 0;
                i5 = 1;
                gp0Var2 = gp0Var3;
                legalViewModel3 = legalViewModel;
                i4 = i8;
                gp0Var2.m11856r();
                WindowGuardsKt.ObscuredTouchFilter(gp0Var2, r0);
                Context context2 = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                zt5 zt5Var2 = (zt5) OnboardingScreenKt.rememberAccessibilityPermissionState(null, gp0Var2, r0, i5).f27293d;
                zt5 rememberAccessibilityShortcutEnabledState2 = OnboardingScreenKt.rememberAccessibilityShortcutEnabledState(gp0Var2, r0);
                booleanValue = ((Boolean) zt5Var2.getValue()).booleanValue();
                Object obj4 = xo0.f42596a;
                if (booleanValue) {
                }
                gp0Var2.m11831e0(-1180848752);
                gp0Var2.m11854q(r0);
                DpSize dpSize2 = DpSize.INSTANCE;
                av3 m18210T2 = qa7.m18210T(xu3.f42743d, dpSize2.m22710getLargeD9Ej5fM(), dpSize2.m22710getLargeD9Ej5fM(), dpSize2.m22710getLargeD9Ej5fM(), dpSize2.m22715getSmallD9Ej5fM() + dpSize2.m22718getXxxLargeD9Ej5fM());
                qn3 m20769d2 = x40.m20769d(g26.f18716v, r0);
                int hashCode2 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l2 = gp0Var2.m11844l();
                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var2, m18210T2);
                vo0.f40536a.getClass();
                Function0 function042 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                }
                ha4.m12129z(gp0Var2, m20769d2, C0370d.f4412g);
                ha4.m12129z(gp0Var2, m11844l2, C0370d.f4411f);
                ha4.m12122s(gp0Var2, Integer.valueOf(hashCode2), C0370d.f4415j);
                ha4.m12126w(gp0Var2, C0370d.f4416k);
                ha4.m12129z(gp0Var2, m1010d2, C0370d.f4409d);
                int i72 = (i4 & 14) ^ 6;
                m11836h = ((i72 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4) | gp0Var2.m11836h(context2) | ((i4 & 7168) != 2048);
                Object m11815Q22 = gp0Var2.m11815Q();
                Object obj22 = m11815Q22;
                if (!m11836h) {
                }
                C2303f4 c2303f42 = new C2303f4(0);
                c2303f42.f17708i = legalViewModel3;
                c2303f42.f17709v = context2;
                c2303f42.f17707e = function03;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c2303f42);
                obj22 = c2303f42;
                Function0 function052 = (Function0) obj22;
                if (i72 <= 4) {
                }
                z = ((i4 & 896) != 256) | ((i72 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4);
                Object m11815Q32 = gp0Var2.m11815Q();
                Object obj32 = m11815Q32;
                if (!z) {
                }
                C2392g4 c2392g42 = new C2392g4(0);
                c2392g42.f18749e = legalViewModel3;
                c2392g42.f18750i = function02;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c2392g42);
                obj32 = c2392g42;
                gp0 gp0Var52 = gp0Var2;
                legalViewModel2 = legalViewModel3;
                AccessibilityLegalComposableKt.AccessibilityLegalComposable(null, function052, (Function0) obj32, gp0Var52, 0, 1);
                gp0Var = gp0Var52;
                gp0Var.m11854q(true);
            } else {
                gp0Var3.m11820Y();
                if ((i2 & 1) != 0) {
                    legalViewModel3 = legalViewModel;
                    i4 = i3 & (-15);
                    r0 = 0;
                    i5 = 1;
                    gp0Var2 = gp0Var3;
                    gp0Var2.m11856r();
                    WindowGuardsKt.ObscuredTouchFilter(gp0Var2, r0);
                    Context context22 = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                    zt5 zt5Var22 = (zt5) OnboardingScreenKt.rememberAccessibilityPermissionState(null, gp0Var2, r0, i5).f27293d;
                    zt5 rememberAccessibilityShortcutEnabledState22 = OnboardingScreenKt.rememberAccessibilityShortcutEnabledState(gp0Var2, r0);
                    booleanValue = ((Boolean) zt5Var22.getValue()).booleanValue();
                    Object obj42 = xo0.f42596a;
                    if (booleanValue) {
                    }
                    gp0Var2.m11831e0(-1180848752);
                    gp0Var2.m11854q(r0);
                    DpSize dpSize22 = DpSize.INSTANCE;
                    av3 m18210T22 = qa7.m18210T(xu3.f42743d, dpSize22.m22710getLargeD9Ej5fM(), dpSize22.m22710getLargeD9Ej5fM(), dpSize22.m22710getLargeD9Ej5fM(), dpSize22.m22715getSmallD9Ej5fM() + dpSize22.m22718getXxxLargeD9Ej5fM());
                    qn3 m20769d22 = x40.m20769d(g26.f18716v, r0);
                    int hashCode22 = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l22 = gp0Var2.m11844l();
                    av3 m1010d22 = AbstractC0308b.m1010d(gp0Var2, m18210T22);
                    vo0.f40536a.getClass();
                    Function0 function0422 = C0370d.f4407b;
                    gp0Var2.m11839i0();
                    if (gp0Var2.f19554S) {
                    }
                    ha4.m12129z(gp0Var2, m20769d22, C0370d.f4412g);
                    ha4.m12129z(gp0Var2, m11844l22, C0370d.f4411f);
                    ha4.m12122s(gp0Var2, Integer.valueOf(hashCode22), C0370d.f4415j);
                    ha4.m12126w(gp0Var2, C0370d.f4416k);
                    ha4.m12129z(gp0Var2, m1010d22, C0370d.f4409d);
                    int i722 = (i4 & 14) ^ 6;
                    m11836h = ((i722 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4) | gp0Var2.m11836h(context22) | ((i4 & 7168) != 2048);
                    Object m11815Q222 = gp0Var2.m11815Q();
                    Object obj222 = m11815Q222;
                    if (!m11836h) {
                    }
                    C2303f4 c2303f422 = new C2303f4(0);
                    c2303f422.f17708i = legalViewModel3;
                    c2303f422.f17709v = context22;
                    c2303f422.f17707e = function03;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c2303f422);
                    obj222 = c2303f422;
                    Function0 function0522 = (Function0) obj222;
                    if (i722 <= 4) {
                    }
                    z = ((i4 & 896) != 256) | ((i722 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4);
                    Object m11815Q322 = gp0Var2.m11815Q();
                    Object obj322 = m11815Q322;
                    if (!z) {
                    }
                    C2392g4 c2392g422 = new C2392g4(0);
                    c2392g422.f18749e = legalViewModel3;
                    c2392g422.f18750i = function02;
                    VarHandle.storeStoreFence();
                    gp0Var2.m11851o0(c2392g422);
                    obj322 = c2392g422;
                    gp0 gp0Var522 = gp0Var2;
                    legalViewModel2 = legalViewModel3;
                    AccessibilityLegalComposableKt.AccessibilityLegalComposable(null, function0522, (Function0) obj322, gp0Var522, 0, 1);
                    gp0Var = gp0Var522;
                    gp0Var.m11854q(true);
                }
                int i82 = i3;
                r0 = 0;
                i5 = 1;
                gp0Var2 = gp0Var3;
                legalViewModel3 = legalViewModel;
                i4 = i82;
                gp0Var2.m11856r();
                WindowGuardsKt.ObscuredTouchFilter(gp0Var2, r0);
                Context context222 = (Context) gp0Var2.m11840j(AbstractC0415g.f4837b);
                zt5 zt5Var222 = (zt5) OnboardingScreenKt.rememberAccessibilityPermissionState(null, gp0Var2, r0, i5).f27293d;
                zt5 rememberAccessibilityShortcutEnabledState222 = OnboardingScreenKt.rememberAccessibilityShortcutEnabledState(gp0Var2, r0);
                booleanValue = ((Boolean) zt5Var222.getValue()).booleanValue();
                Object obj422 = xo0.f42596a;
                if (booleanValue) {
                }
                gp0Var2.m11831e0(-1180848752);
                gp0Var2.m11854q(r0);
                DpSize dpSize222 = DpSize.INSTANCE;
                av3 m18210T222 = qa7.m18210T(xu3.f42743d, dpSize222.m22710getLargeD9Ej5fM(), dpSize222.m22710getLargeD9Ej5fM(), dpSize222.m22710getLargeD9Ej5fM(), dpSize222.m22715getSmallD9Ej5fM() + dpSize222.m22718getXxxLargeD9Ej5fM());
                qn3 m20769d222 = x40.m20769d(g26.f18716v, r0);
                int hashCode222 = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l222 = gp0Var2.m11844l();
                av3 m1010d222 = AbstractC0308b.m1010d(gp0Var2, m18210T222);
                vo0.f40536a.getClass();
                Function0 function04222 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                }
                ha4.m12129z(gp0Var2, m20769d222, C0370d.f4412g);
                ha4.m12129z(gp0Var2, m11844l222, C0370d.f4411f);
                ha4.m12122s(gp0Var2, Integer.valueOf(hashCode222), C0370d.f4415j);
                ha4.m12126w(gp0Var2, C0370d.f4416k);
                ha4.m12129z(gp0Var2, m1010d222, C0370d.f4409d);
                int i7222 = (i4 & 14) ^ 6;
                m11836h = ((i7222 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4) | gp0Var2.m11836h(context222) | ((i4 & 7168) != 2048);
                Object m11815Q2222 = gp0Var2.m11815Q();
                Object obj2222 = m11815Q2222;
                if (!m11836h) {
                }
                C2303f4 c2303f4222 = new C2303f4(0);
                c2303f4222.f17708i = legalViewModel3;
                c2303f4222.f17709v = context222;
                c2303f4222.f17707e = function03;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c2303f4222);
                obj2222 = c2303f4222;
                Function0 function05222 = (Function0) obj2222;
                if (i7222 <= 4) {
                }
                z = ((i4 & 896) != 256) | ((i7222 <= 4 && gp0Var2.m11836h(legalViewModel3)) || (i4 & 6) == 4);
                Object m11815Q3222 = gp0Var2.m11815Q();
                Object obj3222 = m11815Q3222;
                if (!z) {
                }
                C2392g4 c2392g4222 = new C2392g4(0);
                c2392g4222.f18749e = legalViewModel3;
                c2392g4222.f18750i = function02;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c2392g4222);
                obj3222 = c2392g4222;
                gp0 gp0Var5222 = gp0Var2;
                legalViewModel2 = legalViewModel3;
                AccessibilityLegalComposableKt.AccessibilityLegalComposable(null, function05222, (Function0) obj3222, gp0Var5222, 0, 1);
                gp0Var = gp0Var5222;
                gp0Var.m11854q(true);
            }
        } else {
            gp0Var = gp0Var3;
            gp0Var.m11820Y();
            legalViewModel2 = legalViewModel;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2429h4 c2429h4 = new C2429h4(0);
            c2429h4.f20123v = legalViewModel2;
            c2429h4.f20124w = function0;
            c2429h4.f20118A = function02;
            c2429h4.f20119B = function03;
            c2429h4.f20121e = i;
            c2429h4.f20122i = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2429h4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalScreen$lambda$1$0$0(LegalViewModel legalViewModel, Context context, Function0 function0) {
        legalViewModel.onAppLegalCTA("agree");
        context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalScreen$lambda$1$1$0(LegalViewModel legalViewModel, Function0 function0) {
        legalViewModel.onAppLegalCTA("Not now");
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityLegalScreen$lambda$2(LegalViewModel legalViewModel, Function0 function0, Function0 function02, Function0 function03, int i, int i2, yo0 yo0Var, int i3) {
        AccessibilityLegalScreen(legalViewModel, function0, function02, function03, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/legal/AccessibilityPermissionScreenKt.java =====
package com.wispr.p010ui.legal;

import android.content.Context;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import com.wispr.design.DpSize;
import com.wispr.p010ui.onboarding.OnboardingScreenKt;
import com.wispr.p010ui.onboarding.composable.AccessibilityPermissionComposableKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.C0670c5;
import p000.C2231d5;
import p000.C2302f3;
import p000.C3498o4;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.qa7;
import p000.qn3;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u26;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aA\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"", "hasAgreedToAccessibilityLegal", "Lkotlin/Function0;", "", "onOpenSettingsClick", "onStillNoPermission", "onPermissionGranted", "AccessibilityPermissionScreen", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class AccessibilityPermissionScreenKt {
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [boolean, int] */
    public static final void AccessibilityPermissionScreen(boolean z, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, yo0 yo0Var, int i) {
        int i2;
        ?? r7;
        Object obj;
        function0.getClass();
        function02.getClass();
        function03.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1380331383);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11834g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function03) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
            Pair<zt5, Function0<Unit>> rememberAccessibilityPermissionState = OnboardingScreenKt.rememberAccessibilityPermissionState(null, gp0Var, 0, 1);
            zt5 zt5Var = (zt5) rememberAccessibilityPermissionState.f27293d;
            Function0<Unit> function04 = (Function0) rememberAccessibilityPermissionState.f27294e;
            zt5 rememberAccessibilityShortcutEnabledState = OnboardingScreenKt.rememberAccessibilityShortcutEnabledState(gp0Var, 0);
            Boolean valueOf = Boolean.valueOf(z);
            boolean m11836h = ((i2 & 14) == 4) | gp0Var.m11836h(context);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj2 = m11815Q;
            if (m11836h || m11815Q == tf6Var) {
                C2066xae69e151 c2066xae69e151 = new C2066xae69e151(z, context, null);
                gp0Var.m11851o0(c2066xae69e151);
                obj2 = c2066xae69e151;
            }
            tj1.m19490d(gp0Var, valueOf, (Function2) obj2);
            boolean m11832f = gp0Var.m11832f(zt5Var) | ((i2 & 896) == 256);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11832f || m11815Q2 == tf6Var) {
                r7 = 0;
                C0670c5 c0670c5 = new C0670c5(false ? 1 : 0);
                c0670c5.f8452e = zt5Var;
                c0670c5.f8453i = function02;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c0670c5);
                obj = c0670c5;
            } else {
                r7 = 0;
                obj = m11815Q2;
            }
            u26.m19698a(r7, r7, (Function0) obj, gp0Var, 1);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18210T = qa7.m18210T(xu3.f42743d, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM() + dpSize.m22718getXxxLargeD9Ej5fM());
            qn3 m20769d = x40.m20769d(g26.f18716v, r7);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18210T);
            vo0.f40536a.getClass();
            Function0 function05 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function05);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            Function0<Unit> function06 = z ? function04 : function0;
            Object m11815Q3 = gp0Var.m11815Q();
            Object obj3 = m11815Q3;
            if (m11815Q3 == tf6Var) {
                C2302f3 c2302f3 = new C2302f3(25);
                gp0Var.m11851o0(c2302f3);
                obj3 = c2302f3;
            }
            Function0 function07 = (Function0) obj3;
            boolean z2 = (i2 & 7168) == 2048;
            Object m11815Q4 = gp0Var.m11815Q();
            Object obj4 = m11815Q4;
            if (z2 || m11815Q4 == tf6Var) {
                C3498o4 c3498o4 = new C3498o4(2);
                c3498o4.f32947e = function03;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3498o4);
                obj4 = c3498o4;
            }
            AccessibilityPermissionComposableKt.AccessibilityPermissionComposable(zt5Var, rememberAccessibilityShortcutEnabledState, function06, function07, (Function0) obj4, null, gp0Var, 3072, 32);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2231d5 c2231d5 = new C2231d5(0);
            c2231d5.f15637e = z;
            c2231d5.f15638i = function0;
            c2231d5.f15639v = function02;
            c2231d5.f15635A = function03;
            c2231d5.f15640w = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2231d5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionScreen$lambda$1$0(zt5 zt5Var, Function0 function0) {
        if (!((Boolean) zt5Var.getValue()).booleanValue()) {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionScreen$lambda$2$1$0(Function0 function0) {
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccessibilityPermissionScreen$lambda$3(boolean z, Function0 function0, Function0 function02, Function0 function03, int i, yo0 yo0Var, int i2) {
        AccessibilityPermissionScreen(z, function0, function02, function03, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/legal/C2066xae69e151.java =====
package com.wispr.p010ui.legal;

import android.content.Context;
import com.wispr.p010ui.extension.PermissionPollingKt;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.C3665s4;
import p000.nv0;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.legal.AccessibilityPermissionScreenKt$AccessibilityPermissionScreen$1$1", m19201f = "AccessibilityPermissionScreen.kt", m19202l = {45}, m19203m = "invokeSuspend", m19204v = 2)
/* renamed from: com.wispr.ui.legal.AccessibilityPermissionScreenKt$AccessibilityPermissionScreen$1$1 */
/* loaded from: classes3.dex */
public final class C2066xae69e151 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14338d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14339e;

    /* renamed from: i */
    public final /* synthetic */ Context f14340i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2066xae69e151(boolean z, Context context, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14339e = z;
        this.f14340i = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new C2066xae69e151(this.f14339e, this.f14340i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2066xae69e151) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14338d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            if (!this.f14339e) {
                return Unit.f27308a;
            }
            C3665s4 c3665s4 = new C3665s4(1);
            Context context = this.f14340i;
            c3665s4.f37142e = context;
            VarHandle.storeStoreFence();
            this.f14338d = 1;
            if (PermissionPollingKt.m22834awaitGrantAndBringToForegroundjKevqZI$default(context, 0L, 0L, c3665s4, this, 6, null) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/legal/LegalViewModel.java =====
package com.wispr.p010ui.legal;

import com.wispr.analytics.AnalyticsInteractor;
import com.wispr.shared.analytics.AnalyticsEvent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import p000.dp6;
import p000.um3;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m14736d2 = {"Lcom/wispr/ui/legal/LegalViewModel;", "Ldp6;", "Lcom/wispr/analytics/AnalyticsInteractor;", "analyticsInteractor", "<init>", "(Lcom/wispr/analytics/AnalyticsInteractor;)V", "", "ctaText", "", "onAppLegalCTA", "(Ljava/lang/String;)V", "Lcom/wispr/analytics/AnalyticsInteractor;", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LegalViewModel extends dp6 {
    public static final int $stable = 8;
    private final AnalyticsInteractor analyticsInteractor;

    public LegalViewModel(AnalyticsInteractor analyticsInteractor) {
        analyticsInteractor.getClass();
        this.analyticsInteractor = analyticsInteractor;
    }

    public final void onAppLegalCTA(String ctaText) {
        ctaText.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ctaText);
        AnalyticsInteractor.capture$default(this.analyticsInteractor, new AnalyticsEvent.AppEvent.AllowAccessibilityAppEvent(um3.m19856b(new Pair(AnalyticsEvent.Property.CTA.getKey(), arrayList))), null, null, null, null, 30, null);
    }
}

// ===== FILE: com/wispr/p010ui/legal/LegalViewModel_Factory.java =====
package com.wispr.p010ui.legal;

import com.wispr.analytics.AnalyticsInteractor;
import p000.xw4;

/* loaded from: classes3.dex */
public final class LegalViewModel_Factory implements xw4 {
    private final xw4 analyticsInteractorProvider;

    private LegalViewModel_Factory(xw4 xw4Var) {
        this.analyticsInteractorProvider = xw4Var;
    }

    public static LegalViewModel_Factory create(xw4 xw4Var) {
        return new LegalViewModel_Factory(xw4Var);
    }

    public static LegalViewModel newInstance(AnalyticsInteractor analyticsInteractor) {
        return new LegalViewModel(analyticsInteractor);
    }

    @Override // p000.yw4
    public LegalViewModel get() {
        return newInstance((AnalyticsInteractor) this.analyticsInteractorProvider.get());
    }
}

// ===== FILE: com/wispr/p010ui/legal/LegalViewModel_HiltModules.java =====
package com.wispr.p010ui.legal;

import p000.dp6;

/* loaded from: classes3.dex */
public final class LegalViewModel_HiltModules {

    public static abstract class BindsModule {
        private BindsModule() {
        }

        public abstract dp6 binds(LegalViewModel legalViewModel);
    }

    public static final class KeyModule {
        private KeyModule() {
        }

        public static boolean provide() {
            return true;
        }
    }

    private LegalViewModel_HiltModules() {
    }
}

// ===== FILE: com/wispr/p010ui/legal/LegalViewModel_HiltModules_BindsModule_Binds_LazyMapKey.java =====
package com.wispr.p010ui.legal;

/* loaded from: classes3.dex */
public final class LegalViewModel_HiltModules_BindsModule_Binds_LazyMapKey {
    static LegalViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.legal.LegalViewModel";
}

// ===== FILE: com/wispr/p010ui/legal/LegalViewModel_HiltModules_KeyModule_ProvideFactory.java =====
package com.wispr.p010ui.legal;

import com.wispr.p010ui.legal.LegalViewModel_HiltModules;
import p000.qb3;
import p000.xw4;

/* loaded from: classes3.dex */
public final class LegalViewModel_HiltModules_KeyModule_ProvideFactory implements xw4 {
    public static LegalViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return qb3.f35378a;
    }

    public static boolean provide() {
        return LegalViewModel_HiltModules.KeyModule.provide();
    }

    @Override // p000.yw4
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}

// ===== FILE: com/wispr/p010ui/legal/LegalViewModel_HiltModules_KeyModule_Provide_LazyMapKey.java =====
package com.wispr.p010ui.legal;

/* loaded from: classes3.dex */
public final class LegalViewModel_HiltModules_KeyModule_Provide_LazyMapKey {
    static LegalViewModel keepFieldType = null;
    public static String lazyClassKeyName = "com.wispr.ui.legal.LegalViewModel";
}
