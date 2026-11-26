
// ===== FILE: com/wispr/p010ui/home/composable/ComposableSingletons$EducationCardPagerKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000.av3;
import p000.f95;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.nf4;
import p000.nx3;
import p000.qj2;
import p000.qn3;
import p000.vo0;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xn0;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$EducationCardPagerKt {
    public static final ComposableSingletons$EducationCardPagerKt INSTANCE = new ComposableSingletons$EducationCardPagerKt();
    private static Function2<yo0, Integer, Unit> lambda$504641718 = new C0303a(false, 504641718, new xn0(12));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_504641718$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            float m22706getExtraLargeD9Ej5fM = DpSize.INSTANCE.m22706getExtraLargeD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m17272q = nx3.m17272q(AbstractC0119b.m636o(xu3Var, m22706getExtraLargeD9Ej5fM), ColorKt.getEducationDismissBackground(), f95.f17898a);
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
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_close, gp0Var, 0), xe4.m20884w(gp0Var, C1966R.string.dismiss_content_description), AbstractC0119b.m636o(xu3Var, DimenKt.getTranscriptLogCardIconSizeMedium()), wk0.f41513f, gp0Var, 3080, 0);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    public final Function2<yo0, Integer, Unit> getLambda$504641718$ui() {
        return lambda$504641718;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/ComposableSingletons$FeedbackFormComposableKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3582q5;
import p000.gp0;
import p000.h76;
import p000.n56;
import p000.u52;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$FeedbackFormComposableKt {
    public static final ComposableSingletons$FeedbackFormComposableKt INSTANCE = new ComposableSingletons$FeedbackFormComposableKt();

    /* renamed from: lambda$-1464086895, reason: not valid java name */
    private static u52 f45015lambda$1464086895 = new C0303a(false, -1464086895, new C3582q5(17));
    private static Function2<yo0, Integer, Unit> lambda$1423218995 = new C0303a(false, 1423218995, new xn0(13));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1423218995$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1464086895$lambda$0(n56 n56Var, yo0 yo0Var, int i) {
        n56Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Share with us what's working, what's not", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1464086895$ui, reason: not valid java name */
    public final u52 m22840getLambda$1464086895$ui() {
        return f45015lambda$1464086895;
    }

    public final Function2<yo0, Integer, Unit> getLambda$1423218995$ui() {
        return lambda$1423218995;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/ComposableSingletons$HowToUseComposableKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.view.RoundedBorderSquareKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.gp0;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$HowToUseComposableKt {
    public static final ComposableSingletons$HowToUseComposableKt INSTANCE = new ComposableSingletons$HowToUseComposableKt();

    /* renamed from: lambda$-1148111855, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45016lambda$1148111855 = new C0303a(false, -1148111855, new xn0(17));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1148111855$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            RoundedBorderSquareKt.RoundedBorderSquare(null, C1966R.drawable.bg_placeholder_onboarding, true, null, gp0Var, 384, 9);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1148111855$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22841getLambda$1148111855$ui() {
        return f45016lambda$1148111855;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/ComposableSingletons$LeaveFeedbackDialogKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.runtime.internal.C0303a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.C3582q5;
import p000.gp0;
import p000.h76;
import p000.o95;
import p000.u52;
import p000.xn0;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$LeaveFeedbackDialogKt {
    public static final ComposableSingletons$LeaveFeedbackDialogKt INSTANCE = new ComposableSingletons$LeaveFeedbackDialogKt();
    private static u52 lambda$591634748 = new C0303a(false, 591634748, new C3582q5(27));
    private static Function2<yo0, Integer, Unit> lambda$917571585 = new C0303a(false, 917571585, new xn0(20));

    /* renamed from: lambda$-1663209861, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45017lambda$1663209861 = new C0303a(false, -1663209861, new xn0(21));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_591634748$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Cancel", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_917571585$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Leave feedback", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1663209861$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Describe your feedback", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1663209861$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22842getLambda$1663209861$ui() {
        return f45017lambda$1663209861;
    }

    public final u52 getLambda$591634748$ui() {
        return lambda$591634748;
    }

    public final Function2<yo0, Integer, Unit> getLambda$917571585$ui() {
        return lambda$917571585;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/ComposableSingletons$PlayStoreReviewNudgeKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.design.TypeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.c86;
import p000.do0;
import p000.eo0;
import p000.gp0;
import p000.h76;
import p000.o95;
import p000.qa7;
import p000.qj2;
import p000.u52;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$PlayStoreReviewNudgeKt {
    public static final ComposableSingletons$PlayStoreReviewNudgeKt INSTANCE = new ComposableSingletons$PlayStoreReviewNudgeKt();
    private static u52 lambda$367491627 = new C0303a(false, 367491627, new eo0(10));
    private static u52 lambda$1168695981 = new C0303a(false, 1168695981, new eo0(11));

    /* renamed from: lambda$-950363933, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45018lambda$950363933 = new C0303a(false, -950363933, new do0(17));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1168695981$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Leave Feedback", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getNudgeButtonTextStyle(), ColorKt.getVast(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_367491627$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Rate us 5 stars", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getNudgeButtonTextStyle(), ColorKt.getPlayStoreReviewNudgeCream(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 6, 0, 131070);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__950363933$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18300a(qa7.m18198F(), "Dismiss", null, ColorKt.getVast(), gp0Var, 48, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-950363933$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22843getLambda$950363933$ui() {
        return f45018lambda$950363933;
    }

    public final u52 getLambda$1168695981$ui() {
        return lambda$1168695981;
    }

    public final u52 getLambda$367491627$ui() {
        return lambda$367491627;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/ComposableSingletons$TranscriptLogCardKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.eo0;
import p000.gp0;
import p000.h76;
import p000.io0;
import p000.nf4;
import p000.o95;
import p000.qj2;
import p000.u52;
import p000.xu3;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$TranscriptLogCardKt {
    public static final ComposableSingletons$TranscriptLogCardKt INSTANCE = new ComposableSingletons$TranscriptLogCardKt();
    private static u52 lambda$856746969 = new C0303a(false, 856746969, new eo0(20));

    /* renamed from: lambda$-113143529, reason: not valid java name */
    private static u52 f45020lambda$113143529 = new C0303a(false, -113143529, new eo0(21));

    /* renamed from: lambda$-1094151758, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45019lambda$1094151758 = new C0303a(false, -1094151758, new io0(3));

    /* renamed from: lambda$-1579097007, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45021lambda$1579097007 = new C0303a(false, -1579097007, new io0(4));
    private static Function2<yo0, Integer, Unit> lambda$71892777 = new C0303a(false, 71892777, new io0(5));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_71892777$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(C1803R.drawable.ic_kebab_menu, gp0Var, 0), "More options", AbstractC0119b.m636o(xu3.f42743d, DimenKt.getTranscriptLogCardOverflowIconSize()), ColorKt.getNeutral500(), gp0Var, 56, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_856746969$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Delete", null, ColorKt.getDeleteActionColor(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262138);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1094151758$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Delete transcript", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__113143529$lambda$0(o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            h76.m12055d("Cancel", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1579097007$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d("Are you sure you want to delete this transcript? Once deleted it cannot be recovered.", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 6, 0, 262142);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1094151758$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22844getLambda$1094151758$ui() {
        return f45019lambda$1094151758;
    }

    /* renamed from: getLambda$-113143529$ui, reason: not valid java name */
    public final u52 m22845getLambda$113143529$ui() {
        return f45020lambda$113143529;
    }

    /* renamed from: getLambda$-1579097007$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22846getLambda$1579097007$ui() {
        return f45021lambda$1579097007;
    }

    public final Function2<yo0, Integer, Unit> getLambda$71892777$ui() {
        return lambda$71892777;
    }

    public final u52 getLambda$856746969$ui() {
        return lambda$856746969;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/EducationCardPagerKt$EducationCardPager$2$1.java =====
package com.wispr.p010ui.home.composable;

import com.wispr.p010ui.home.EducationCardContent;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p000.nv0;
import p000.sz0;
import p000.z31;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.composable.EducationCardPagerKt$EducationCardPager$2$1", m19201f = "EducationCardPager.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EducationCardPagerKt$EducationCardPager$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ List f14327d;

    /* renamed from: e */
    public final /* synthetic */ z31 f14328e;

    /* renamed from: i */
    public final /* synthetic */ Set f14329i;

    /* renamed from: v */
    public final /* synthetic */ Function1 f14330v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EducationCardPagerKt$EducationCardPager$2$1(List list, z31 z31Var, Set set, Function1 function1, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14327d = list;
        this.f14328e = z31Var;
        this.f14329i = set;
        this.f14330v = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new EducationCardPagerKt$EducationCardPager$2$1(this.f14327d, this.f14328e, this.f14329i, this.f14330v, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EducationCardPagerKt$EducationCardPager$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        EducationCardContent educationCardContent = (EducationCardContent) CollectionsKt.m14759P(this.f14328e.m699p(), this.f14327d);
        if (educationCardContent == null) {
            return Unit.f27308a;
        }
        if (this.f14329i.add(educationCardContent.getId())) {
            this.f14330v.invoke(educationCardContent.getId());
        }
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/EducationCardPagerKt$EducationCardVideo$3$1.java =====
package com.wispr.p010ui.home.composable;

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
@sz0(m19200c = "com.wispr.ui.home.composable.EducationCardPagerKt$EducationCardVideo$3$1", m19201f = "EducationCardPager.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class EducationCardPagerKt$EducationCardVideo$3$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ pp1 f14331d;

    /* renamed from: e */
    public final /* synthetic */ boolean f14332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EducationCardPagerKt$EducationCardVideo$3$1(pp1 pp1Var, boolean z, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14331d = pp1Var;
        this.f14332e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new EducationCardPagerKt$EducationCardVideo$3$1(this.f14331d, this.f14332e, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EducationCardPagerKt$EducationCardVideo$3$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        pp1 pp1Var = this.f14331d;
        if (pp1Var == null) {
            return Unit.f27308a;
        }
        boolean z = this.f14332e;
        if (z) {
            cq1 cq1Var = (cq1) pp1Var;
            if (cq1Var.m8877n() == 1) {
                cq1Var.m8885w();
            }
        }
        ((cq1) pp1Var).m8855G(z);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/EducationCardPagerKt.java =====
package com.wispr.p010ui.home.composable;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.pager.AbstractC0142e;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0425q;
import androidx.compose.p001ui.viewinterop.AbstractC0458c;
import androidx.compose.runtime.AbstractC0302h;
import androidx.media3.common.PlaybackException;
import androidx.media3.p002ui.PlayerView;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.home.EducationCardContent;
import com.wispr.p010ui.home.HomeViewModel;
import com.wispr.p010ui.p011di.VideoCacheEntryPoint;
import com.wispr.p010ui.view.LifecycleAwareExoPlayerKt;
import com.wispr.p010ui.view.PageIndicatorKt;
import flow_api.p014v1.LanguageOuterClass;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2392g4;
import p000.C2429h4;
import p000.C3208js;
import p000.C3225k7;
import p000.C3385l5;
import p000.C3387l7;
import p000.C3422m5;
import p000.C3460n5;
import p000.C3507od;
import p000.a36;
import p000.ae1;
import p000.av3;
import p000.b50;
import p000.bc6;
import p000.be1;
import p000.bp3;
import p000.ce4;
import p000.cq1;
import p000.db0;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.et3;
import p000.f75;
import p000.fp2;
import p000.fp3;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.h92;
import p000.ha4;
import p000.i13;
import p000.j96;
import p000.je4;
import p000.jo6;
import p000.ku0;
import p000.kx0;
import p000.l21;
import p000.le4;
import p000.ma0;
import p000.md0;
import p000.mf4;
import p000.nd0;
import p000.nf4;
import p000.nj1;
import p000.nx3;
import p000.ny4;
import p000.o40;
import p000.oj1;
import p000.ol0;
import p000.on2;
import p000.op1;
import p000.pj1;
import p000.pm4;
import p000.pp1;
import p000.qa7;
import p000.qj1;
import p000.ql0;
import p000.qm4;
import p000.qn3;
import p000.qy0;
import p000.ra7;
import p000.rb1;
import p000.rj1;
import p000.rl0;
import p000.rm4;
import p000.s31;
import p000.se4;
import p000.sg4;
import p000.sj1;
import p000.sm4;
import p000.sx2;
import p000.t05;
import p000.t31;
import p000.tf6;
import p000.tg4;
import p000.tj1;
import p000.tm4;
import p000.um4;
import p000.uy0;
import p000.uy3;
import p000.v10;
import p000.vo0;
import p000.w31;
import p000.wb6;
import p000.wk0;
import p000.x40;
import p000.xe4;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z31;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u001aQ\u0010\n\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aG\u0010\u0015\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aU\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001c\u001a\u00020\u00052\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\u000e\u0010 \u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"", "Lcom/wispr/ui/home/EducationCardContent;", "visibleCards", "Lkotlin/Function1;", "", "", "onDismissCard", "onCardShown", "Lav3;", "modifier", "EducationCardPager", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lav3;Lyo0;II)V", "content", "Lkotlin/Function0;", "onDismiss", "", "isActive", "Landroidx/compose/foundation/pager/e;", "pagerState", "", "page", "EducationCard", "(Lcom/wispr/ui/home/EducationCardContent;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/pager/e;ILav3;Lyo0;II)V", "videoResId", "videoUrl", "thumbnailResId", "EducationCardVideo", "(Lav3;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ZLandroidx/compose/foundation/pager/e;ILyo0;II)V", "EducationCardVideoThumbnail", "(Ljava/lang/Integer;Lav3;Lyo0;II)V", "EducationCardPreview", "(Lyo0;I)V", "hasRenderedFirstFrame", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class EducationCardPagerKt {
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void EducationCard(EducationCardContent educationCardContent, Function0<Unit> function0, boolean z, AbstractC0142e abstractC0142e, int i, av3 av3Var, yo0 yo0Var, int i2, int i3) {
        int i4;
        t05 m11860u;
        int i5;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1948031072);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? gp0Var.m11832f(educationCardContent) : gp0Var.m11836h(educationCardContent) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11834g(z) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gp0Var.m11832f(abstractC0142e) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= gp0Var.m11828d(i) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        int i6 = i3 & 32;
        if (i6 == 0) {
            i5 = (196608 & i2) == 0 ? gp0Var.m11832f(av3Var) ? 131072 : ETagPayloadStore.CHUNK_CHARS : 196608;
            if (gp0Var.m11817V(i4 & 1, (74899 & i4) == 74898)) {
                gp0Var.m11820Y();
            } else {
                if (i6 != 0) {
                    av3Var = xu3.f42743d;
                }
                av3 m626e = AbstractC0119b.m626e(av3Var, 1.0f);
                e95 defaultMediumRoundedCornerShape = ThemeKt.getDefaultMediumRoundedCornerShape();
                md0 m21737k = zx6.m21737k(wk0.f41513f, gp0Var, 24582);
                nd0 m21738l = zx6.m21738l(0.0f, 62);
                qj1 qj1Var = new qj1();
                qj1Var.f35614d = function0;
                qj1Var.f35615e = educationCardContent;
                qj1Var.f35616i = z;
                qj1Var.f35617v = abstractC0142e;
                qj1Var.f35618w = i;
                VarHandle.storeStoreFence();
                nx3.m17253e(m626e, defaultMediumRoundedCornerShape, m21737k, m21738l, i13.m12497E(1202634002, qj1Var, gp0Var), gp0Var, 196608);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                rj1 rj1Var = new rj1();
                rj1Var.f36543d = educationCardContent;
                rj1Var.f36544e = function0;
                rj1Var.f36545i = z;
                rj1Var.f36546v = abstractC0142e;
                rj1Var.f36547w = i;
                rj1Var.f36540A = av3Var;
                rj1Var.f36541B = i2;
                rj1Var.f36542L = i3;
                VarHandle.storeStoreFence();
                m11860u.f38135d = rj1Var;
                return;
            }
            return;
        }
        i4 |= i5;
        if (gp0Var.m11817V(i4 & 1, (74899 & i4) == 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCard$lambda$0(Function0 function0, EducationCardContent educationCardContent, boolean z, AbstractC0142e abstractC0142e, int i, rl0 rl0Var, yo0 yo0Var, int i2) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i2 & 1, (i2 & 17) != 16)) {
            v10 v10Var = g26.f18716v;
            qn3 m20769d = x40.m20769d(v10Var, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function02 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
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
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(m626e, 0.0f, dpSize.m22715getSmallD9Ej5fM(), 0.0f, 0.0f, 13);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18211U);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            h76.m12055d(xe4.m20884w(gp0Var, educationCardContent.getTitleResId()), AbstractC0119b.m626e(xu3Var, 1.0f), 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getEducationCardTitleStyle(), gp0Var, 48, 0, 130044);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            h76.m12055d(xe4.m20884w(gp0Var, educationCardContent.getSubtitleResId()), qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getEducationCardSubtitleHorizontalPadding(), 0.0f, 2), 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getEducationCardSubtitleStyle(), gp0Var, 0, 0, 130044);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 m18211U2 = qa7.m18211U(AbstractC0119b.m628g(AbstractC0119b.m626e(xu3Var, 1.0f), DimenKt.getEducationCardVideoSize()), dpSize.m22715getSmallD9Ej5fM(), 0.0f, dpSize.m22715getSmallD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM(), 2);
            qn3 m20769d2 = x40.m20769d(v10Var, false);
            int hashCode3 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l3 = gp0Var.m11844l();
            av3 m1010d3 = AbstractC0308b.m1010d(gp0Var, m18211U2);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function02);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m20769d2, function2);
            ha4.m12129z(gp0Var, m11844l3, function22);
            db0.m9173w(hashCode3, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d3, function24);
            EducationCardVideo(null, educationCardContent.getVideoResId(), educationCardContent.getVideoUrl(), educationCardContent.getThumbnailResId(), z, abstractC0142e, i, gp0Var, 0, 1);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
            ra7.m18587c(function0, AbstractC0119b.m636o(qa7.m18211U(b50.f7459a.mo85a(xu3Var, g26.f18673A), 0.0f, dpSize.m22715getSmallD9Ej5fM(), dpSize.m22715getSmallD9Ej5fM(), 0.0f, 9), dpSize.m22706getExtraLargeD9Ej5fM()), false, null, null, ComposableSingletons$EducationCardPagerKt.INSTANCE.getLambda$504641718$ui(), gp0Var, 1572864, 60);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCard$lambda$1(EducationCardContent educationCardContent, Function0 function0, boolean z, AbstractC0142e abstractC0142e, int i, av3 av3Var, int i2, int i3, yo0 yo0Var, int i4) {
        EducationCard(educationCardContent, function0, z, abstractC0142e, i, av3Var, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EducationCardPager(List<EducationCardContent> list, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        Function1<? super String, Unit> function13;
        int i4;
        av3 av3Var2;
        int i5;
        int i6;
        Function1<? super String, Unit> function14;
        gp0 gp0Var;
        t05 m11860u;
        Function1<? super String, Unit> function15;
        Object educationCardPagerKt$EducationCardPager$2$1;
        int i7;
        xu3 xu3Var;
        ?? r5;
        Object obj;
        list.getClass();
        function1.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(2138972017);
        int i8 = 2;
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function13 = function12;
            i3 |= gp0Var2.m11836h(function13) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                av3Var2 = av3Var;
                i3 |= gp0Var2.m11832f(av3Var2) ? 2048 : 1024;
                i5 = i3;
                if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
                    Object obj2 = xo0.f42596a;
                    if (i9 != 0) {
                        Object m11815Q = gp0Var2.m11815Q();
                        Object obj3 = m11815Q;
                        if (m11815Q == obj2) {
                            Object w31Var = new w31(26);
                            gp0Var2.m11851o0(w31Var);
                            obj3 = w31Var;
                        }
                        function15 = (Function1) obj3;
                    } else {
                        function15 = function13;
                    }
                    xu3 xu3Var2 = xu3.f42743d;
                    if (i4 != 0) {
                        av3Var2 = xu3Var2;
                    }
                    int i10 = i5 & 14;
                    boolean z = i10 == 4 || ((i5 & 8) != 0 && gp0Var2.m11836h(list));
                    Object m11815Q2 = gp0Var2.m11815Q();
                    Object obj4 = m11815Q2;
                    if (z || m11815Q2 == obj2) {
                        C3225k7 c3225k7 = new C3225k7(i8);
                        c3225k7.f26741e = list;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c3225k7);
                        obj4 = c3225k7;
                    }
                    z31 m19021b = se4.m19021b(0, (Function0) obj4, gp0Var2, 0, 3);
                    Object m11815Q3 = gp0Var2.m11815Q();
                    Object obj5 = m11815Q3;
                    if (m11815Q3 == obj2) {
                        Object linkedHashSet = new LinkedHashSet();
                        gp0Var2.m11851o0(linkedHashSet);
                        obj5 = linkedHashSet;
                    }
                    Set set = (Set) obj5;
                    Integer valueOf = Integer.valueOf(m19021b.m699p());
                    boolean m11832f = (i10 == 4 || ((i5 & 8) != 0 && gp0Var2.m11836h(list))) | gp0Var2.m11832f(m19021b) | gp0Var2.m11836h(set) | ((i5 & 896) == 256);
                    Object m11815Q4 = gp0Var2.m11815Q();
                    if (m11832f || m11815Q4 == obj2) {
                        function14 = function15;
                        i7 = i10;
                        xu3Var = xu3Var2;
                        educationCardPagerKt$EducationCardPager$2$1 = new EducationCardPagerKt$EducationCardPager$2$1(list, m19021b, set, function14, null);
                        gp0Var2.m11851o0(educationCardPagerKt$EducationCardPager$2$1);
                    } else {
                        function14 = function15;
                        xu3Var = xu3Var2;
                        educationCardPagerKt$EducationCardPager$2$1 = m11815Q4;
                        i7 = i10;
                    }
                    tj1.m19492f(valueOf, list, (Function2) educationCardPagerKt$EducationCardPager$2$1, gp0Var2);
                    av3 m626e = AbstractC0119b.m626e(av3Var2, 1.0f);
                    ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
                    xu3 xu3Var3 = xu3Var;
                    av3 av3Var3 = av3Var2;
                    int hashCode = Long.hashCode(gp0Var2.f19555T);
                    gj4 m11844l = gp0Var2.m11844l();
                    av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m626e);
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
                    DpSize dpSize = DpSize.INSTANCE;
                    float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
                    boolean z2 = i7 == 4 || ((i5 & 8) != 0 && gp0Var2.m11836h(list));
                    Object m11815Q5 = gp0Var2.m11815Q();
                    if (z2 || m11815Q5 == obj2) {
                        r5 = 1;
                        C3387l7 c3387l7 = new C3387l7(true ? 1 : 0);
                        c3387l7.f29909e = list;
                        VarHandle.storeStoreFence();
                        gp0Var2.m11851o0(c3387l7);
                        obj = c3387l7;
                    } else {
                        r5 = 1;
                        obj = m11815Q5;
                    }
                    Function1 function16 = (Function1) obj;
                    sj1 sj1Var = new sj1(0);
                    sj1Var.f37613e = list;
                    sj1Var.f37614i = m19021b;
                    sj1Var.f37615v = function1;
                    VarHandle.storeStoreFence();
                    ce4.m3038a(m19021b, null, null, null, 1, m22712getMediumD9Ej5fM, null, null, false, function16, null, null, null, i13.m12497E(487119080, sj1Var, gp0Var2), gp0Var2, 24576, 24576, 15310);
                    gp0 gp0Var3 = gp0Var2;
                    if (list.size() > r5) {
                        gp0Var3.m11831e0(173689711);
                        nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var3, dpSize.m22715getSmallD9Ej5fM()));
                        PageIndicatorKt.m22895PageIndicatoreaDK9VM(m19021b, AbstractC0119b.m626e(xu3Var3, 1.0f), ColorKt.getNeutral800(), ColorKt.getIndicatorInactive(), gp0Var3, 48, 0);
                        gp0Var3.m11854q(false);
                    } else {
                        gp0Var3.m11831e0(173978011);
                        gp0Var3.m11854q(false);
                    }
                    gp0Var3.m11854q(r5);
                    av3Var2 = av3Var3;
                    i6 = 4;
                    gp0Var = gp0Var3;
                } else {
                    i6 = 4;
                    gp0Var2.m11820Y();
                    function14 = function13;
                    gp0Var = gp0Var2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2429h4 c2429h4 = new C2429h4(i6);
                    c2429h4.f20123v = list;
                    c2429h4.f20124w = function1;
                    c2429h4.f20118A = function14;
                    c2429h4.f20119B = av3Var2;
                    c2429h4.f20121e = i;
                    c2429h4.f20122i = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2429h4;
                    return;
                }
                return;
            }
            av3Var2 = av3Var;
            i5 = i3;
            if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        function13 = function12;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        av3Var2 = av3Var;
        i5 = i3;
        if (gp0Var2.m11817V(i5 & 1, (i5 & 1171) != 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardPager$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object EducationCardPager$lambda$4$0$0(List list, int i) {
        String id;
        EducationCardContent educationCardContent = (EducationCardContent) CollectionsKt.m14759P(i, list);
        return (educationCardContent == null || (id = educationCardContent.getId()) == null) ? xp5.m20978j(i, "fallback_") : id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r7 == p000.xo0.f42596a) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit EducationCardPager$lambda$4$1(List list, AbstractC0142e abstractC0142e, Function1 function1, je4 je4Var, int i, yo0 yo0Var, int i2) {
        int i3;
        Object obj;
        je4Var.getClass();
        if ((i2 & 48) == 0) {
            i3 = (((gp0) yo0Var).m11828d(i) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 145) != 144)) {
            EducationCardContent educationCardContent = (EducationCardContent) CollectionsKt.m14759P(i, list);
            if (educationCardContent == null) {
                return Unit.f27308a;
            }
            boolean m11832f = gp0Var.m11832f(educationCardContent.getId());
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C2392g4 c2392g4 = new C2392g4(25);
            c2392g4.f18749e = function1;
            c2392g4.f18750i = educationCardContent;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2392g4);
            obj = c2392g4;
            EducationCard(educationCardContent, (Function0) obj, i == abstractC0142e.m699p(), abstractC0142e, i, null, gp0Var, ((i3 << 9) & 57344) | EducationCardContent.$stable, 32);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardPager$lambda$4$1$0$0(Function1 function1, EducationCardContent educationCardContent) {
        function1.invoke(educationCardContent.getId());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardPager$lambda$5(List list, Function1 function1, Function1 function12, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        EducationCardPager(list, function1, function12, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void EducationCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1513829405);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            List<EducationCardContent> allEducationCards = HomeViewModel.INSTANCE.getAllEducationCards();
            EducationCardContent educationCardContent = allEducationCards.get(0);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new qy0(28);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            boolean m11836h = gp0Var.m11836h(allEducationCards);
            Object m11815Q2 = gp0Var.m11815Q();
            int i2 = 3;
            Object obj = m11815Q2;
            if (m11836h || m11815Q2 == tf6Var) {
                C3225k7 c3225k7 = new C3225k7(i2);
                c3225k7.f26741e = allEducationCards;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3225k7);
                obj = c3225k7;
            }
            EducationCard(educationCardContent, function0, true, se4.m19021b(0, (Function0) obj, gp0Var, 0, 3), 0, null, gp0Var, EducationCardContent.$stable | 25008, 32);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            uy0 uy0Var = new uy0(25);
            uy0Var.f39948e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = uy0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        EducationCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void EducationCardVideo(av3 av3Var, Integer num, String str, Integer num2, boolean z, AbstractC0142e abstractC0142e, int i, yo0 yo0Var, int i2, int i3) {
        av3 av3Var2;
        int i4;
        String str2;
        int i5;
        Integer num3;
        int i6;
        String str3;
        t05 m11860u;
        boolean z2;
        FillElement fillElement;
        ?? r15;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(475838395);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            av3Var2 = av3Var;
        } else if ((i2 & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i2;
        } else {
            av3Var2 = av3Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11832f(num) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            String str4 = str;
            i4 |= gp0Var.m11832f(str4) ? y13.f42929j : 128;
            str2 = str4;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                num3 = num2;
                i4 |= gp0Var.m11832f(num3) ? 2048 : 1024;
                if ((i2 & 24576) == 0) {
                    i4 |= gp0Var.m11834g(z) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                }
                if ((196608 & i2) == 0) {
                    i4 |= gp0Var.m11832f(abstractC0142e) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                }
                if ((1572864 & i2) == 0) {
                    i4 |= gp0Var.m11828d(i) ? 1048576 : 524288;
                }
                if (gp0Var.m11817V(i4 & 1, (599187 & i4) != 599186)) {
                    if (i7 != 0) {
                        av3Var2 = xu3.f42743d;
                    }
                    if (i8 != 0) {
                        str2 = 0;
                    }
                    if (i5 != 0) {
                        num3 = null;
                    }
                    Context context = (Context) gp0Var.m11840j(AbstractC0415g.f4837b);
                    long vast = ColorKt.getVast();
                    FillElement fillElement2 = AbstractC0119b.f2069c;
                    av3 m17272q = nx3.m17272q(nx3.m17278w(av3Var2.then(fillElement2), ThemeKt.getDefaultRoundedCornerShape()), vast, ThemeKt.getDefaultRoundedCornerShape());
                    if (num == null && str2 == 0) {
                        gp0Var.m11831e0(-1984894450);
                        gp0Var.m11854q(false);
                        z2 = true;
                    } else {
                        gp0Var.m11831e0(2014183074);
                        boolean booleanValue = ((Boolean) gp0Var.m11840j(AbstractC0425q.f4909a)).booleanValue();
                        gp0Var.m11854q(false);
                        z2 = booleanValue;
                    }
                    if (z2) {
                        gp0Var.m11831e0(-1984821806);
                        int i9 = 0;
                        EducationCardVideoThumbnail(num3, m17272q, gp0Var, (i4 >> 9) & 14, 0);
                        gp0Var.m11854q(false);
                        t05 m11860u2 = gp0Var.m11860u();
                        if (m11860u2 != null) {
                            nj1 nj1Var = new nj1(i9);
                            nj1Var.f32442e = av3Var2;
                            nj1Var.f32443i = num;
                            nj1Var.f32444v = str2;
                            nj1Var.f32445w = num3;
                            nj1Var.f32436A = z;
                            nj1Var.f32437B = abstractC0142e;
                            nj1Var.f32438L = i;
                            nj1Var.f32439M = i2;
                            nj1Var.f32440N = i3;
                            VarHandle.storeStoreFence();
                            m11860u2.f38135d = nj1Var;
                            return;
                        }
                        return;
                    }
                    gp0Var.m11831e0(-1984709369);
                    gp0Var.m11854q(false);
                    boolean m11832f = gp0Var.m11832f(context);
                    av3 av3Var3 = av3Var2;
                    Object m11815Q = gp0Var.m11815Q();
                    Object obj = xo0.f42596a;
                    if (m11832f || m11815Q == obj) {
                        m11815Q = ((VideoCacheEntryPoint) qa7.m18240z(context, VideoCacheEntryPoint.class)).cacheDataSourceFactory();
                        gp0Var.m11851o0(m11815Q);
                    }
                    ma0 ma0Var = (ma0) m11815Q;
                    Integer num4 = str2 == 0 ? num : str2;
                    num4.getClass();
                    int i10 = i4;
                    boolean m11836h = gp0Var.m11836h(ma0Var) | ((i4 & 896) == 256) | ((i10 & 112) == 32);
                    Object m11815Q2 = gp0Var.m11815Q();
                    Object obj2 = m11815Q2;
                    if (m11836h || m11815Q2 == obj) {
                        C3385l5 c3385l5 = new C3385l5(14);
                        c3385l5.f29830e = ma0Var;
                        c3385l5.f29831i = str2;
                        c3385l5.f29832v = num;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(c3385l5);
                        obj2 = c3385l5;
                    }
                    pp1 pp1Var = (pp1) LifecycleAwareExoPlayerKt.rememberLifecycleAwareExoPlayer(num4, (Function1) obj2, gp0Var, 0).getValue();
                    boolean m11832f2 = gp0Var.m11832f(pp1Var);
                    Object m11815Q3 = gp0Var.m11815Q();
                    if (m11832f2 || m11815Q3 == obj) {
                        m11815Q3 = AbstractC0302h.m985g(Boolean.FALSE);
                        gp0Var.m11851o0(m11815Q3);
                    }
                    uy3 uy3Var = (uy3) m11815Q3;
                    boolean m11836h2 = gp0Var.m11836h(pp1Var) | gp0Var.m11832f(uy3Var);
                    Object m11815Q4 = gp0Var.m11815Q();
                    Object obj3 = m11815Q4;
                    if (m11836h2 || m11815Q4 == obj) {
                        oj1 oj1Var = new oj1(0);
                        oj1Var.f33500e = pp1Var;
                        oj1Var.f33501i = uy3Var;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(oj1Var);
                        obj3 = oj1Var;
                    }
                    tj1.m19488b(pp1Var, (Function1) obj3, gp0Var);
                    Boolean valueOf = Boolean.valueOf(z);
                    String str5 = str2;
                    boolean m11836h3 = gp0Var.m11836h(pp1Var) | ((i10 & 57344) == 16384);
                    Object m11815Q5 = gp0Var.m11815Q();
                    if (m11836h3 || m11815Q5 == obj) {
                        m11815Q5 = new EducationCardPagerKt$EducationCardVideo$3$1(pp1Var, z, null);
                        gp0Var.m11851o0(m11815Q5);
                    }
                    int i11 = i10 >> 9;
                    tj1.m19492f(pp1Var, valueOf, (Function2) m11815Q5, gp0Var);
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
                    if (pp1Var != null) {
                        gp0Var.m11831e0(359933639);
                        fillElement = fillElement2;
                        av3 m17278w = nx3.m17278w(fillElement, ThemeKt.getDefaultRoundedCornerShape());
                        boolean m11832f3 = gp0Var.m11832f(uy3Var) | ((i10 & 458752) == 131072) | ((i10 & 3670016) == 1048576);
                        Object m11815Q6 = gp0Var.m11815Q();
                        Object obj4 = m11815Q6;
                        if (m11832f3 || m11815Q6 == obj) {
                            pj1 pj1Var = new pj1(0);
                            pj1Var.f34687i = abstractC0142e;
                            pj1Var.f34686e = i;
                            pj1Var.f34688v = uy3Var;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(pj1Var);
                            obj4 = pj1Var;
                        }
                        av3 m1095a = AbstractC0329d.m1095a(m17278w, (Function1) obj4);
                        boolean m11830e = gp0Var.m11830e(vast);
                        Object m11815Q7 = gp0Var.m11815Q();
                        Object obj5 = m11815Q7;
                        if (m11830e || m11815Q7 == obj) {
                            C3507od c3507od = new C3507od(4);
                            c3507od.f33282e = vast;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(c3507od);
                            obj5 = c3507od;
                        }
                        Function1 function1 = (Function1) obj5;
                        boolean m11836h4 = gp0Var.m11836h(pp1Var);
                        Object m11815Q8 = gp0Var.m11815Q();
                        Object obj6 = m11815Q8;
                        if (m11836h4 || m11815Q8 == obj) {
                            C3422m5 c3422m5 = new C3422m5(1);
                            c3422m5.f30947e = pp1Var;
                            VarHandle.storeStoreFence();
                            gp0Var.m11851o0(c3422m5);
                            obj6 = c3422m5;
                        }
                        r15 = 0;
                        AbstractC0458c.m1562a(function1, m1095a, (Function1) obj6, gp0Var, 0);
                        gp0Var.m11854q(false);
                    } else {
                        fillElement = fillElement2;
                        r15 = 0;
                        gp0Var.m11831e0(360810381);
                        gp0Var.m11854q(false);
                    }
                    if (EducationCardVideo$lambda$4(uy3Var)) {
                        gp0Var.m11831e0(360966125);
                        gp0Var.m11854q(r15);
                    } else {
                        gp0Var.m11831e0(360851766);
                        EducationCardVideoThumbnail(num3, fillElement, gp0Var, (i11 & 14) | 48, r15);
                        gp0Var.m11854q(r15);
                    }
                    i6 = 1;
                    gp0Var.m11854q(true);
                    str3 = str5;
                    av3Var2 = av3Var3;
                } else {
                    i6 = 1;
                    gp0Var.m11820Y();
                    str3 = str2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    nj1 nj1Var2 = new nj1(i6);
                    nj1Var2.f32442e = av3Var2;
                    nj1Var2.f32443i = num;
                    nj1Var2.f32444v = str3;
                    nj1Var2.f32445w = num3;
                    nj1Var2.f32436A = z;
                    nj1Var2.f32437B = abstractC0142e;
                    nj1Var2.f32438L = i;
                    nj1Var2.f32439M = i2;
                    nj1Var2.f32440N = i3;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = nj1Var2;
                    return;
                }
                return;
            }
            num3 = num2;
            if ((i2 & 24576) == 0) {
            }
            if ((196608 & i2) == 0) {
            }
            if ((1572864 & i2) == 0) {
            }
            if (gp0Var.m11817V(i4 & 1, (599187 & i4) != 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        str2 = str;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        num3 = num2;
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) == 0) {
        }
        if ((1572864 & i2) == 0) {
        }
        if (gp0Var.m11817V(i4 & 1, (599187 & i4) != 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardVideo$lambda$0(av3 av3Var, Integer num, String str, Integer num2, boolean z, AbstractC0142e abstractC0142e, int i, int i2, int i3, yo0 yo0Var, int i4) {
        EducationCardVideo(av3Var, num, str, num2, z, abstractC0142e, i, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pp1 EducationCardVideo$lambda$2$0(ma0 ma0Var, String str, Integer num, Context context) {
        context.getClass();
        op1 op1Var = new op1(context);
        t31 t31Var = new t31(ma0Var, new l21());
        fp2.m11333n(!op1Var.f33766t);
        s31 s31Var = new s31(1);
        s31Var.f37128e = t31Var;
        VarHandle.storeStoreFence();
        op1Var.f33750d = s31Var;
        cq1 m17702a = op1Var.m17702a();
        if (str == null) {
            str = "android.resource://" + context.getPackageName() + "/" + num;
        }
        m17702a.m8853E(bp3.m2654a(str));
        m17702a.m8856H(1);
        m17702a.m8863O();
        m17702a.f15195V = 2;
        m17702a.m8852D(2, 4, 2);
        return m17702a;
    }

    private static final boolean EducationCardVideo$lambda$4(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EducationCardVideo$lambda$5(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.wispr.ui.home.composable.EducationCardPagerKt$EducationCardVideo$2$1$listener$1, java.lang.Object] */
    public static final ae1 EducationCardVideo$lambda$6$0(final pp1 pp1Var, final uy3 uy3Var, be1 be1Var) {
        be1Var.getClass();
        if (pp1Var == null) {
            return new ae1() { // from class: com.wispr.ui.home.composable.EducationCardPagerKt$EducationCardVideo$lambda$6$0$$inlined$onDispose$1
                @Override // p000.ae1
                public void dispose() {
                }
            };
        }
        final ?? r2 = new sm4() { // from class: com.wispr.ui.home.composable.EducationCardPagerKt$EducationCardVideo$2$1$listener$1
            public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C3208js c3208js) {
            }

            public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(qm4 qm4Var) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onCues(List list) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onCues(kx0 kx0Var) {
            }

            public /* bridge */ /* synthetic */ void onDeviceInfoChanged(rb1 rb1Var) {
            }

            public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onEvents(um4 um4Var, rm4 rm4Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
            }

            public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMediaItemTransition(bp3 bp3Var, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMediaMetadataChanged(fp3 fp3Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onMetadata(et3 et3Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(pm4 pm4Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            }

            public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(fp3 fp3Var) {
            }

            @Override // p000.sm4
            @Deprecated
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onPositionDiscontinuity(tm4 tm4Var, tm4 tm4Var2, int i) {
            }

            @Override // p000.sm4
            public void onRenderedFirstFrame() {
                EducationCardPagerKt.EducationCardVideo$lambda$5(uy3.this, true);
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
            }

            public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
            }

            public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTimelineChanged(j96 j96Var, int i) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(wb6 wb6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onTracksChanged(bc6 bc6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onVideoSizeChanged(jo6 jo6Var) {
            }

            @Override // p000.sm4
            public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
            }
        };
        ((cq1) pp1Var).f15220l.m2484a(r2);
        return new ae1() { // from class: com.wispr.ui.home.composable.EducationCardPagerKt$EducationCardVideo$lambda$6$0$$inlined$onDispose$2
            @Override // p000.ae1
            public void dispose() {
                ((cq1) pp1.this).m8886x(r2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardVideo$lambda$8$0$0(AbstractC0142e abstractC0142e, int i, uy3 uy3Var, h92 h92Var) {
        h92Var.getClass();
        float f = 0.0f;
        if (EducationCardVideo$lambda$4(uy3Var)) {
            le4 le4Var = abstractC0142e.f2290d;
            if (i < 0 || i > abstractC0142e.mo696m()) {
                StringBuilder m19189u = sx2.m19189u(i, "page ", " is not within the range 0 to ");
                m19189u.append(abstractC0142e.mo696m());
                on2.m17673a(m19189u.toString());
            }
            f = 1.0f - ny4.m17293e(Math.abs((i - ((tg4) le4Var.f30163i).m19465k()) - ((sg4) le4Var.f30164v).m19037k()), 0.0f, 1.0f);
        }
        ((f75) h92Var).m10427c(f);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerView EducationCardVideo$lambda$8$1$0(long j, Context context) {
        context.getClass();
        PlayerView playerView = new PlayerView(context);
        playerView.setUseController(false);
        playerView.setBackgroundColor(dd0.m9314i0(j));
        return playerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardVideo$lambda$8$2$0(pp1 pp1Var, PlayerView playerView) {
        playerView.getClass();
        if (playerView.getPlayer() != pp1Var) {
            playerView.setPlayer(pp1Var);
        }
        playerView.setResizeMode(0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardVideo$lambda$9(av3 av3Var, Integer num, String str, Integer num2, boolean z, AbstractC0142e abstractC0142e, int i, int i2, int i3, yo0 yo0Var, int i4) {
        EducationCardVideo(av3Var, num, str, num2, z, abstractC0142e, i, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void EducationCardVideoThumbnail(Integer num, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-882711252);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(num) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11832f(av3Var) ? 32 : 16;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                av3Var = xu3.f42743d;
            }
            if (num != null) {
                gp0Var.m11831e0(1234003829);
                mf4 m16963r = nf4.m16963r(num.intValue(), gp0Var, i3 & 14);
                ku0.f29498a.getClass();
                o40.m17399e(m16963r, null, nx3.m17278w(av3Var, ThemeKt.getDefaultRoundedCornerShape()), null, g26.f18699f0, 0.0f, null, gp0Var, 24632, LanguageOuterClass.Language.LANGUAGE_GERMAN_SWISS_VALUE);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1234235926);
                x40.m20766a(nx3.m17272q(av3Var, ColorKt.getNeutral100(), ThemeKt.getDefaultRoundedCornerShape()), gp0Var, 0);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(5);
            c3460n5.f31914w = num;
            c3460n5.f31911e = av3Var;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EducationCardVideoThumbnail$lambda$0(Integer num, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        EducationCardVideoThumbnail(num, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/FeedbackFormComposableKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.components.TextFieldComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C2268e6;
import p000.av3;
import p000.db0;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.in1;
import p000.k02;
import p000.nc1;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.q66;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.t56;
import p000.us1;
import p000.vb4;
import p000.vo0;
import p000.vr0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lq66;", "textFieldState", "Lkotlin/Function1;", "", "", "onSendClick", "FeedbackFormComposable", "(Lav3;Lq66;Lkotlin/jvm/functions/Function1;Lyo0;II)V", "FeedbackFormPreview", "(Lyo0;I)V", "", "hasText", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class FeedbackFormComposableKt {
    public static final void FeedbackFormComposable(av3 av3Var, q66 q66Var, Function1<? super String, Unit> function1, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        q66 q66Var2;
        Function1<? super String, Unit> function12;
        int i4;
        Object obj;
        q66Var.getClass();
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1267532672);
        int i5 = i2 & 1;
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
            i3 |= gp0Var.m11832f(q66Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11836h(function1) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i3 & 1, (i3 & 147) != 146)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i5 != 0 ? xu3Var : av3Var2;
            e95 defaultLargeRoundedCornerShape = ThemeKt.getDefaultLargeRoundedCornerShape();
            av3 m17272q = nx3.m17272q(nx3.m17278w(AbstractC0119b.m626e(av3Var3, 1.0f), defaultLargeRoundedCornerShape), dd0.m9307f(4294046193L), defaultLargeRoundedCornerShape);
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
            Function2 function2 = C0370d.f4412g;
            ha4.m12129z(gp0Var, m20769d, function2);
            Function2 function22 = C0370d.f4411f;
            ha4.m12129z(gp0Var, m11844l, function22);
            Integer valueOf = Integer.valueOf(hashCode);
            Function2 function23 = C0370d.f4415j;
            ha4.m12122s(gp0Var, valueOf, function23);
            Function1 function13 = C0370d.f4416k;
            ha4.m12126w(gp0Var, function13);
            Function2 function24 = C0370d.f4409d;
            ha4.m12129z(gp0Var, m1010d, function24);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, xu3Var);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function0);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function13);
            ha4.m12129z(gp0Var, m1010d2, function24);
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            h76.m12055d("Send Feedback", qa7.m18209S(qa7.m18209S(m626e, 0.0f, dpSize.m22710getLargeD9Ej5fM(), 1), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), ColorKt.getM3Gray(), null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getLargeBoldTextStyle(), gp0Var, 6, 0, 131064);
            Object m11815Q = gp0Var.m11815Q();
            Object obj2 = xo0.f42596a;
            if (m11815Q == obj2) {
                nc1 nc1Var = new nc1(1);
                nc1Var.f32206e = q66Var;
                VarHandle.storeStoreFence();
                m11815Q = AbstractC0302h.m983e(nc1Var);
                gp0Var.m11851o0(m11815Q);
            }
            zt5 zt5Var = (zt5) m11815Q;
            av3 m639r = AbstractC0119b.m639r(AbstractC0119b.m626e(xu3Var, 1.0f), 0.0f, 200.0f, 0.0f, 13);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == obj2) {
                m11815Q2 = new in1(4);
                gp0Var.m11851o0(m11815Q2);
            }
            av3 m20204G = vr0.m20204G(m639r, (Function1) m11815Q2);
            t56 t56Var = new t56(2, 1, 0);
            ComposableSingletons$FeedbackFormComposableKt composableSingletons$FeedbackFormComposableKt = ComposableSingletons$FeedbackFormComposableKt.INSTANCE;
            int i6 = i3;
            int i7 = i6 & 112;
            av3 av3Var4 = av3Var3;
            TextFieldComponentsKt.InputTextField(m20204G, q66Var, false, t56Var, null, null, composableSingletons$FeedbackFormComposableKt.m22840getLambda$1464086895$ui(), composableSingletons$FeedbackFormComposableKt.getLambda$1423218995$ui(), null, null, null, gp0Var, i7 | 14158848, 0, 1844);
            q66Var2 = q66Var;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            i4 = 2;
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2));
            boolean FeedbackFormComposable$lambda$0$0$1 = FeedbackFormComposable$lambda$0$0$1(zt5Var);
            boolean z = (i7 == 32) | ((i6 & 896) == 256);
            Object m11815Q3 = gp0Var.m11815Q();
            if (z || m11815Q3 == obj2) {
                us1 us1Var = new us1(0);
                function12 = function1;
                us1Var.f39775e = function12;
                us1Var.f39776i = q66Var2;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(us1Var);
                obj = us1Var;
            } else {
                function12 = function1;
                obj = m11815Q3;
            }
            ButtonComponentsKt.OnboardingButton(maxWidth360dp, FeedbackFormComposable$lambda$0$0$1, "Send", (Function0) obj, gp0Var, 384, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            q66Var2 = q66Var;
            function12 = function1;
            i4 = 2;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2268e6 c2268e6 = new C2268e6(i4);
            c2268e6.f16704e = av3Var2;
            c2268e6.f16707w = q66Var2;
            c2268e6.f16702A = function12;
            c2268e6.f16705i = i;
            c2268e6.f16706v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2268e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FeedbackFormComposable$lambda$0$0$0$0(q66 q66Var) {
        return !StringsKt.m15169N(q66Var.m18146c().f29821i);
    }

    private static final boolean FeedbackFormComposable$lambda$0$0$1(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackFormComposable$lambda$0$0$2$0(k02 k02Var) {
        k02Var.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackFormComposable$lambda$0$0$3$0(Function1 function1, q66 q66Var) {
        function1.invoke(q66Var.m18146c().f29821i.toString());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackFormComposable$lambda$1(av3 av3Var, q66 q66Var, Function1 function1, int i, int i2, yo0 yo0Var, int i3) {
        FeedbackFormComposable(av3Var, q66Var, function1, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void FeedbackFormPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-107220757);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            int i2 = 3;
            q66 m20011E = vb4.m20011E(null, gp0Var, 0, 3);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new in1(i2);
                gp0Var.m11851o0(m11815Q);
            }
            FeedbackFormComposable(null, m20011E, (Function1) m11815Q, gp0Var, 384, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(2);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackFormPreview$lambda$0$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeedbackFormPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        FeedbackFormPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/HowToUseComposableKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.view.Step;
import com.wispr.p010ui.view.StepByStepInstructionStepKt;
import com.wispr.p010ui.view.StepByStepInstructionsComposableKt;
import com.wispr.p010ui.view.Style;
import com.wispr.p010ui.view.VideoPlayerKt;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C3895y4;
import p000.a36;
import p000.av3;
import p000.db0;
import p000.dd0;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.hn1;
import p000.nf4;
import p000.ol0;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.t05;
import p000.u26;
import p000.vo0;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.yo0;
import p000.zx1;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lav3;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "HowToUseComposable", "(Lav3;Lkotlin/jvm/functions/Function0;Lyo0;II)V", "HowToUsePreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class HowToUseComposableKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void HowToUseComposable(av3 av3Var, Function0<Unit> function0, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function02 = function0;
        function02.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-21678533);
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
            av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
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
            DpSize dpSize = DpSize.INSTANCE;
            av3 av3Var4 = av3Var3;
            av3 m19692R = u26.m19692R(qa7.m18207Q(xu3Var, dpSize.m22715getSmallD9Ej5fM()), u26.m19690P(gp0Var), true, true);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18687U, gp0Var, 48);
            int i5 = i3;
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m19692R);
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
            h76.m12055d("How to use Flow", qa7.m18211U(AbstractC0119b.m626e(xu3Var, 1.0f), 0.0f, 0.0f, 0.0f, dpSize.m22710getLargeD9Ej5fM(), 7), ColorKt.getM3Gray(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getLargeBoldTextStyle(), gp0Var, 6, 0, 130040);
            zx6.m21720a(null, dpSize.m22717getXxSmallD9Ej5fM(), dd0.m9307f(4293650924L), gp0Var, 384, 1);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            int i6 = 2;
            StepByStepInstructionsComposableKt.StepByStepInstructionsComposable(qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), C3246b.m14801j(new Step("Open any app", null, i6, 0 == true ? 1 : 0), new Step("Tap on the text field", 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0), new Step("Flow Bubble appears", 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0), new Step("Hold or tap to speak", 0 == true ? 1 : 0, i6, 0 == true ? 1 : 0)), gp0Var, Step.$stable << 3, 0);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
            StepByStepInstructionStepKt.m22900StepByStepInstructionStepwBJOh4Y(qa7.m18209S(AbstractC0119b.m626e(xu3Var, 1.0f), dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2), "✤ ", "Wispr hides once you tap out", Style.Neutral, 0L, 0L, gp0Var, 3504, 48);
            gp0Var = gp0Var;
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            VideoPlayerKt.VideoPlayer(null, C1966R.raw.vid_how_flow_works, false, ComposableSingletons$HowToUseComposableKt.INSTANCE.m22841getLambda$1148111855$ui(), gp0Var, 3072, 5);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22706getExtraLargeD9Ej5fM()));
            function02 = function0;
            ButtonComponentsKt.OnboardingButton(ModifierExtensionKt.maxWidth360dp(qa7.m18209S(xu3Var, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2)), false, "Got it", function02, gp0Var, ((i5 << 6) & 7168) | 384, 2);
            gp0Var.m11854q(true);
            gp0Var.m11854q(true);
            av3Var2 = av3Var4;
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3895y4 c3895y4 = new C3895y4(8);
            c3895y4.f42990i = av3Var2;
            c3895y4.f42989e = function02;
            c3895y4.f42991v = i;
            c3895y4.f42992w = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3895y4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HowToUseComposable$lambda$1(av3 av3Var, Function0 function0, int i, int i2, yo0 yo0Var, int i3) {
        HowToUseComposable(av3Var, function0, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void HowToUsePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(181981637);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new zx1(22);
                gp0Var.m11851o0(m11815Q);
            }
            HowToUseComposable(null, (Function0) m11815Q, gp0Var, 48, 1);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            hn1 hn1Var = new hn1(26);
            hn1Var.f20699e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = hn1Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HowToUsePreview$lambda$1(int i, yo0 yo0Var, int i2) {
        HowToUsePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/InsightsCardPagerKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.home.HomeSummaryState;
import com.wispr.p010ui.home.InsightPagerItem;
import com.wispr.p010ui.view.PageIndicatorKt;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C3246b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p000.AbstractC3839wo;
import p000.C2268e6;
import p000.C3225k7;
import p000.C3387l7;
import p000.a36;
import p000.ap2;
import p000.av3;
import p000.c86;
import p000.ce4;
import p000.e95;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.je4;
import p000.md0;
import p000.nd0;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.ow2;
import p000.qa7;
import p000.ql0;
import p000.ra0;
import p000.rl0;
import p000.se4;
import p000.sj2;
import p000.t05;
import p000.tf6;
import p000.vo0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.yo2;
import p000.z31;
import p000.zo2;
import p000.zx6;

@Metadata(m14735d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001e\u0010\u001d\"\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/ui/home/HomeSummaryState;", "summaryState", "", "Lcom/wispr/ui/home/InsightPagerItem;", "pagerItems", "", "InsightsCardPager", "(Lav3;Lcom/wispr/ui/home/HomeSummaryState;Ljava/util/List;Lyo0;II)V", "", "value", "", "unit", "subtitle", "tagline", "Lwk0;", "titleColor", "", "isError", "errorUnit", "StatInsightCard-1YH7lEI", "(Lav3;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Lyo0;II)V", "StatInsightCard", "item", "index", "insightPagerItemKey", "(Lcom/wispr/ui/home/InsightPagerItem;I)Ljava/lang/String;", "InsightsCardPagerPreview", "(Lyo0;I)V", "StatInsightCardPreview", "Ljava/text/NumberFormat;", "numberFormat", "Ljava/text/NumberFormat;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class InsightsCardPagerKt {
    private static final NumberFormat numberFormat;

    static {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.getClass();
        numberFormat = numberInstance;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x012a, code lost:
    
        if (r6 == r13) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InsightsCardPager(av3 av3Var, HomeSummaryState homeSummaryState, List<? extends InsightPagerItem> list, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        gp0 gp0Var;
        Object obj;
        homeSummaryState.getClass();
        list.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-162633401);
        int i4 = i2 & 1;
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
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? gp0Var2.m11832f(homeSummaryState) : gp0Var2.m11836h(homeSummaryState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 256 : 128;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 147) != 146)) {
            xu3 xu3Var = xu3.f42743d;
            av3 av3Var3 = i4 != 0 ? xu3Var : av3Var2;
            int i5 = i3 & 896;
            boolean z = i5 == 256 || ((i3 & 512) != 0 && gp0Var2.m11836h(list));
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj2 = m11815Q;
            if (z || m11815Q == tf6Var) {
                C3225k7 c3225k7 = new C3225k7(5);
                c3225k7.f26741e = list;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(c3225k7);
                obj2 = c3225k7;
            }
            z31 m19021b = se4.m19021b(0, (Function0) obj2, gp0Var2, 0, 3);
            av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m626e);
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
            DpSize dpSize = DpSize.INSTANCE;
            float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
            boolean z2 = !homeSummaryState.isLoading();
            boolean z3 = i5 == 256 || ((i3 & 512) != 0 && gp0Var2.m11836h(list));
            Object m11815Q2 = gp0Var2.m11815Q();
            if (!z3) {
                obj = m11815Q2;
            }
            C3387l7 c3387l7 = new C3387l7(2);
            c3387l7.f29909e = list;
            VarHandle.storeStoreFence();
            gp0Var2.m11851o0(c3387l7);
            obj = c3387l7;
            yo2 yo2Var = new yo2(0);
            yo2Var.f43579e = list;
            yo2Var.f43580i = homeSummaryState;
            VarHandle.storeStoreFence();
            ce4.m3038a(m19021b, null, null, null, 0, m22712getMediumD9Ej5fM, null, null, z2, (Function1) obj, null, null, null, i13.m12497E(-1537908368, yo2Var, gp0Var2), gp0Var2, 0, 24576, 15070);
            gp0 gp0Var3 = gp0Var2;
            nf4.m16947b(gp0Var3, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
            PageIndicatorKt.m22895PageIndicatoreaDK9VM(m19021b, AbstractC0119b.m626e(xu3Var, 1.0f), ColorKt.getNeutral800(), ColorKt.getIndicatorInactive(), gp0Var3, 48, 0);
            gp0Var3.m11854q(true);
            av3Var2 = av3Var3;
            gp0Var = gp0Var3;
        } else {
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C2268e6 c2268e6 = new C2268e6(3);
            c2268e6.f16704e = av3Var2;
            c2268e6.f16707w = homeSummaryState;
            c2268e6.f16702A = list;
            c2268e6.f16705i = i;
            c2268e6.f16706v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c2268e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object InsightsCardPager$lambda$1$0$0(List list, int i) {
        String insightPagerItemKey;
        InsightPagerItem insightPagerItem = (InsightPagerItem) CollectionsKt.m14759P(i, list);
        return (insightPagerItem == null || (insightPagerItemKey = insightPagerItemKey(insightPagerItem, i)) == null) ? xp5.m20978j(i, "fallback_") : insightPagerItemKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsightsCardPager$lambda$1$1(List list, HomeSummaryState homeSummaryState, je4 je4Var, int i, yo0 yo0Var, int i2) {
        int i3;
        je4Var.getClass();
        if ((i2 & 48) == 0) {
            i3 = i2 | (((gp0) yo0Var).m11828d(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i3 & 1, (i3 & 145) != 144)) {
            InsightPagerItem insightPagerItem = (InsightPagerItem) CollectionsKt.m14759P(i, list);
            if (insightPagerItem == null) {
                return Unit.f27308a;
            }
            av3 m628g = AbstractC0119b.m628g(xu3.f42743d, DimenKt.getInsightsCardHeight());
            if (insightPagerItem.equals(InsightPagerItem.TotalProgress.INSTANCE)) {
                gp0Var.m11831e0(-1411785308);
                TotalProgressCardKt.TotalProgressCard(m628g, homeSummaryState.getTotalWords(), homeSummaryState.getMilestoneText(), homeSummaryState.isLoading(), homeSummaryState.isError(), gp0Var, 0, 0);
                gp0Var.m11854q(false);
            } else if (insightPagerItem.equals(InsightPagerItem.Apps.INSTANCE)) {
                gp0Var.m11831e0(-1411367335);
                m22847StatInsightCard1YH7lEI(m628g, homeSummaryState.getAppCount(), homeSummaryState.getAppCount() == 1 ? "app" : "apps", "Number of apps you are flowing in.", homeSummaryState.getAppsTagline(), ColorKt.getNeutral800(), homeSummaryState.isError(), "apps", gp0Var, 12585984, 0);
                gp0Var.m11854q(false);
            } else if (insightPagerItem.equals(InsightPagerItem.WPM.INSTANCE)) {
                gp0Var.m11831e0(-1410787387);
                m22847StatInsightCard1YH7lEI(m628g, homeSummaryState.getWordsPerMinute(), "wpm", "This is your words per minute.", homeSummaryState.getWpmTagline(), ColorKt.getStatsGreen(), homeSummaryState.isError(), "wpm", gp0Var, 12586368, 0);
                gp0Var.m11854q(false);
            } else {
                if (!insightPagerItem.equals(InsightPagerItem.Weeks.INSTANCE)) {
                    throw xp5.m20986r(-461184367, gp0Var, false);
                }
                gp0Var.m11831e0(-1410246127);
                m22847StatInsightCard1YH7lEI(m628g, homeSummaryState.getWeekStreak(), homeSummaryState.getWeekStreak() == 1 ? "week" : "weeks", "This is your current week streak.", homeSummaryState.getWeeksTagline(), ColorKt.getStatsOrange(), homeSummaryState.isError(), "weeks", gp0Var, 12585984, 0);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsightsCardPager$lambda$2(av3 av3Var, HomeSummaryState homeSummaryState, List list, int i, int i2, yo0 yo0Var, int i3) {
        InsightsCardPager(av3Var, homeSummaryState, list, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void InsightsCardPagerPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(698925800);
        int i2 = 6;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            InsightsCardPager(null, new HomeSummaryState(1234, "You've written 24 postcards!", 5, "Five weeks! Flow is becoming second nature.", 8, "Flow is becoming part of your toolkit.", 92, "Impressive speed!", false, false, 512, null), C3246b.m14801j(InsightPagerItem.TotalProgress.INSTANCE, InsightPagerItem.Weeks.INSTANCE, InsightPagerItem.Apps.INSTANCE, InsightPagerItem.WPM.INSTANCE), gp0Var, (HomeSummaryState.$stable << 3) | 384 | (InsightPagerItem.$stable << 6), 1);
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
    public static final Unit InsightsCardPagerPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        InsightsCardPagerPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ac  */
    /* renamed from: StatInsightCard-1YH7lEI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m22847StatInsightCard1YH7lEI(av3 av3Var, int i, String str, String str2, String str3, long j, boolean z, String str4, yo0 yo0Var, int i2, int i3) {
        int i4;
        boolean z2;
        int i5;
        String str5;
        av3 av3Var2;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2120787623);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (gp0Var.m11832f(av3Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gp0Var.m11832f(str2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= gp0Var.m11832f(str3) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= gp0Var.m11830e(j) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
        }
        int i7 = i3 & 64;
        if (i7 != 0) {
            i4 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            z2 = z;
            i4 |= gp0Var.m11834g(z2) ? 1048576 : 524288;
            i5 = i3 & 128;
            if (i5 == 0) {
                i4 |= 12582912;
            } else if ((12582912 & i2) == 0) {
                str5 = str4;
                i4 |= gp0Var.m11832f(str5) ? 8388608 : 4194304;
                if (gp0Var.m11817V(i4 & 1, (i4 & 4793491) != 4793490)) {
                    av3 av3Var3 = i6 != 0 ? xu3.f42743d : av3Var;
                    boolean z3 = i7 != 0 ? false : z2;
                    if (i5 != 0) {
                        str5 = "";
                    }
                    av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                    e95 defaultLargeRoundedCornerShape = ThemeKt.getDefaultLargeRoundedCornerShape();
                    md0 m21737k = zx6.m21737k(FlowColors.INSTANCE.m22720getDefaultTipColor0d7_KjU(), gp0Var, 24576);
                    nd0 m21738l = zx6.m21738l(0.0f, 62);
                    zo2 zo2Var = new zo2();
                    zo2Var.f44606d = i;
                    zo2Var.f44607e = str;
                    zo2Var.f44608i = z3;
                    zo2Var.f44609v = str5;
                    zo2Var.f44610w = j;
                    zo2Var.f44604A = str2;
                    zo2Var.f44605B = str3;
                    VarHandle.storeStoreFence();
                    nx3.m17253e(m626e, defaultLargeRoundedCornerShape, m21737k, m21738l, i13.m12497E(-2040746635, zo2Var, gp0Var), gp0Var, 196608);
                    av3Var2 = av3Var3;
                    z2 = z3;
                } else {
                    gp0Var.m11820Y();
                    av3Var2 = av3Var;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    ap2 ap2Var = new ap2();
                    ap2Var.f6995d = av3Var2;
                    ap2Var.f6996e = i;
                    ap2Var.f6997i = str;
                    ap2Var.f6998v = str2;
                    ap2Var.f6999w = str3;
                    ap2Var.f6990A = j;
                    ap2Var.f6991B = z2;
                    ap2Var.f6992L = str5;
                    ap2Var.f6993M = i2;
                    ap2Var.f6994N = i3;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = ap2Var;
                    return;
                }
                return;
            }
            str5 = str4;
            if (gp0Var.m11817V(i4 & 1, (i4 & 4793491) != 4793490)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z2 = z;
        i5 = i3 & 128;
        if (i5 == 0) {
        }
        str5 = str4;
        if (gp0Var.m11817V(i4 & 1, (i4 & 4793491) != 4793490)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    private static final void StatInsightCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(894544452);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            m22847StatInsightCard1YH7lEI(null, 5, "weeks", "This is your current week streak.", "Five weeks! Flow is becoming second nature.", ColorKt.getStatsOrange(), false, null, gp0Var, 28080, 193);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(5);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatInsightCardPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        StatInsightCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatInsightCard_1YH7lEI$lambda$0(int i, String str, boolean z, String str2, long j, String str3, String str4, rl0 rl0Var, yo0 yo0Var, int i2) {
        gp0 gp0Var;
        rl0Var.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 17) != 16)) {
            boolean m11828d = gp0Var2.m11828d(i) | gp0Var2.m11832f(str);
            Object m11815Q = gp0Var2.m11815Q();
            if (m11828d || m11815Q == xo0.f42596a) {
                m11815Q = numberFormat.format(Integer.valueOf(i)) + " " + str;
                gp0Var2.m11851o0(m11815Q);
            }
            String str5 = (String) m11815Q;
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(fillElement, dpSize.m22718getXxxLargeD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var2, 54);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18209S);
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
            xu3 xu3Var = xu3.f42743d;
            if (z) {
                gp0Var2.m11831e0(-2098424627);
                h76.m12055d("0 " + str2, null, ColorKt.getEmptyStateTextColor(), ow2.m17766b0(TypeKt.getWordCountNumberStyle().f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, TypeKt.getWordCountNumberStyle(), gp0Var2, 0, 24576, 113650);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                h76.m12055d("Unable to load stats", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 6, 0, 130046);
                gp0Var = gp0Var2;
                gp0Var.m11854q(false);
            } else {
                gp0Var2.m11831e0(-2097744146);
                c86 wordCountNumberSmallStyle = str5.length() > 8 ? TypeKt.getWordCountNumberSmallStyle() : TypeKt.getWordCountNumberStyle();
                h76.m12055d(str5, null, j, ow2.m17766b0(wordCountNumberSmallStyle.f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, wordCountNumberSmallStyle, gp0Var2, 0, 24576, 113650);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                h76.m12055d(str3, null, 0L, ow2.m17766b0(TypeKt.getTranscriptBodyStyle().f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 0, 24576, 113654);
                nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                h76.m12055d(str4, null, 0L, ow2.m17766b0(TypeKt.getTranscriptBodyStyle().f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 0, 24576, 113654);
                gp0Var = gp0Var2;
                gp0Var.m11854q(false);
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatInsightCard_1YH7lEI$lambda$1(av3 av3Var, int i, String str, String str2, String str3, long j, boolean z, String str4, int i2, int i3, yo0 yo0Var, int i4) {
        m22847StatInsightCard1YH7lEI(av3Var, i, str, str2, str3, j, z, str4, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final String insightPagerItemKey(InsightPagerItem insightPagerItem, int i) {
        if (Intrinsics.m14858c(insightPagerItem, InsightPagerItem.TotalProgress.INSTANCE)) {
            return xp5.m20978j(i, "TotalProgress_");
        }
        if (Intrinsics.m14858c(insightPagerItem, InsightPagerItem.Weeks.INSTANCE)) {
            return xp5.m20978j(i, "Weeks_");
        }
        if (Intrinsics.m14858c(insightPagerItem, InsightPagerItem.Apps.INSTANCE)) {
            return xp5.m20978j(i, "Apps_");
        }
        if (Intrinsics.m14858c(insightPagerItem, InsightPagerItem.WPM.INSTANCE)) {
            return xp5.m20978j(i, "WPM_");
        }
        ra0.m18540d();
        return null;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1.java =====
package com.wispr.p010ui.home.composable;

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
@sz0(m19200c = "com.wispr.ui.home.composable.LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1", m19201f = "LeaveFeedbackDialog.kt", m19202l = {}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public final /* synthetic */ g02 f14333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1(g02 g02Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14333d = g02Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1(this.f14333d, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        AbstractC3244b.m14748b(obj);
        g02.m11505a(this.f14333d);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/LeaveFeedbackDialogKt.java =====
package com.wispr.p010ui.home.composable;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.review.ReviewNudgeRepository;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C2477ig;
import p000.C3554pe;
import p000.C3555pf;
import p000.av3;
import p000.b80;
import p000.bp2;
import p000.bw0;
import p000.dn3;
import p000.ec4;
import p000.fl0;
import p000.fp2;
import p000.fv0;
import p000.g02;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.gt1;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.kj1;
import p000.ku4;
import p000.m95;
import p000.n95;
import p000.nx3;
import p000.o95;
import p000.pw5;
import p000.qa4;
import p000.re0;
import p000.sj2;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.u73;
import p000.uy3;
import p000.vb4;
import p000.vo0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.ys1;

@Metadata(m14735d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u001a9\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"", "isSending", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "onSend", "LeaveFeedbackDialog", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lyo0;I)V", "LeaveFeedbackDialogPreview", "(Lyo0;I)V", "", "FEEDBACK_COUNTER_THRESHOLD", "I", "feedbackText", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class LeaveFeedbackDialogKt {
    private static final int FEEDBACK_COUNTER_THRESHOLD = 1600;

    public static final void LeaveFeedbackDialog(boolean z, Function0<Unit> function0, Function1<? super String, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1913334753);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11834g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function1) ? y13.f42929j : 128;
        }
        int i3 = 1;
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            Object[] objArr = new Object[0];
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new bp2(22);
                gp0Var.m11851o0(m11815Q);
            }
            uy3 uy3Var = (uy3) qa4.m18191v(objArr, (Function0) m11815Q, gp0Var);
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new g02();
                gp0Var.m11851o0(m11815Q2);
            }
            g02 g02Var = (g02) m11815Q2;
            Unit unit = Unit.f27308a;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new LeaveFeedbackDialogKt$LeaveFeedbackDialog$1$1(g02Var, null);
                gp0Var.m11851o0(m11815Q3);
            }
            tj1.m19490d(gp0Var, unit, (Function2) m11815Q3);
            fl0 m18679r = re0.m18679r((Context) gp0Var.m11840j(AbstractC0415g.f4837b));
            kj1 kj1Var = new kj1(i3);
            kj1Var.f27064e = z;
            kj1Var.f27067w = function0;
            kj1Var.f27062A = function1;
            kj1Var.f27065i = uy3Var;
            kj1Var.f27066v = g02Var;
            VarHandle.storeStoreFence();
            dn3.m9563b(m18679r, null, null, i13.m12497E(-1943418187, kj1Var, gp0Var), gp0Var, 3072, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3555pf c3555pf = new C3555pf(i3);
            c3555pf.f34573e = z;
            c3555pf.f34574i = function0;
            c3555pf.f34576w = function1;
            c3555pf.f34575v = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3555pf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 LeaveFeedbackDialog$lambda$0$0() {
        return AbstractC0302h.m985g("");
    }

    private static final String LeaveFeedbackDialog$lambda$1(uy3 uy3Var) {
        return (String) uy3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r6 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit LeaveFeedbackDialog$lambda$5(boolean z, Function0 function0, Function1 function1, uy3 uy3Var, g02 g02Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        int i3 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11834g = gp0Var.m11834g(z) | gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11834g) {
                obj = m11815Q;
            }
            fv0 fv0Var = new fv0(i2);
            fv0Var.f18506e = z;
            fv0Var.f18507i = function0;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(fv0Var);
            obj = fv0Var;
            ys1 ys1Var = new ys1(i2);
            ys1Var.f43695i = function1;
            ys1Var.f43696v = uy3Var;
            ys1Var.f43694e = z;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(-1397492995, ys1Var, gp0Var);
            bw0 bw0Var = new bw0(i3);
            bw0Var.f8213i = function0;
            bw0Var.f8212e = z;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(-239960705, bw0Var, gp0Var);
            Function2<yo0, Integer, Unit> lambda$917571585$ui = ComposableSingletons$LeaveFeedbackDialogKt.INSTANCE.getLambda$917571585$ui();
            ys1 ys1Var2 = new ys1(i3);
            ys1Var2.f43695i = g02Var;
            ys1Var2.f43694e = z;
            ys1Var2.f43696v = uy3Var;
            VarHandle.storeStoreFence();
            nx3.m17245a((Function0) obj, m12497E, null, m12497E2, null, lambda$917571585$ui, i13.m12497E(1496337730, ys1Var2, gp0Var), null, 0L, 0L, 0L, 0L, null, gp0Var, 1772592, 16276);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$5$0$0(boolean z, Function0 function0) {
        if (!z) {
            function0.invoke();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (r4 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit LeaveFeedbackDialog$lambda$5$1(Function1 function1, uy3 uy3Var, boolean z, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11832f(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            b80 b80Var = new b80(i2);
            b80Var.f7503e = function1;
            b80Var.f7504i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(b80Var);
            obj = b80Var;
            Function0 function0 = (Function0) obj;
            boolean z2 = (StringsKt.m15169N(LeaveFeedbackDialog$lambda$1(uy3Var)) || z) ? false : true;
            gt1 gt1Var = new gt1(i2);
            gt1Var.f19706e = z;
            VarHandle.storeStoreFence();
            AbstractC0242b.m855i(function0, null, z2, null, null, null, i13.m12497E(-565897542, gt1Var, gp0Var), gp0Var, WordLimitSheetLaunch.FLAGS, 506);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$5$1$0$0(Function1 function1, uy3 uy3Var) {
        function1.invoke(StringsKt.m15189h0(LeaveFeedbackDialog$lambda$1(uy3Var)).toString());
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$5$1$1(boolean z, o95 o95Var, yo0 yo0Var, int i) {
        o95Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            gp0Var.m11820Y();
        } else if (z) {
            gp0Var.m11831e0(-906982763);
            DpSize dpSize = DpSize.INSTANCE;
            n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM()), g26.f18684R, gp0Var, 48);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            ku4.m15726a(AbstractC0119b.m636o(xu3Var, dpSize.m22712getMediumD9Ej5fM()), 0L, dpSize.m22717getXxSmallD9Ej5fM(), 0L, 0, 0.0f, gp0Var, 0, 58);
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.support_sending), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262142);
            gp0Var.m11854q(true);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(-906432947);
            h76.m12055d(xe4.m20884w(gp0Var, C1966R.string.support_send), null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262142);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$5$2(Function0 function0, boolean z, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AbstractC0242b.m855i(function0, null, !z, null, null, null, ComposableSingletons$LeaveFeedbackDialogKt.INSTANCE.getLambda$591634748$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 506);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
    
        if (r5 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit LeaveFeedbackDialog$lambda$5$3(g02 g02Var, boolean z, uy3 uy3Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m11344y = fp2.m11344y(AbstractC0119b.m629h(AbstractC0119b.m626e(xu3.f42743d, 1.0f), 120.0f, Float.NaN), g02Var);
            String LeaveFeedbackDialog$lambda$1 = LeaveFeedbackDialog$lambda$1(uy3Var);
            boolean z2 = !z;
            boolean m11832f = gp0Var.m11832f(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C2477ig c2477ig = new C2477ig(10);
            c2477ig.f21557e = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2477ig);
            obj = c2477ig;
            Function2<yo0, Integer, Unit> m22842getLambda$1663209861$ui = ComposableSingletons$LeaveFeedbackDialogKt.INSTANCE.m22842getLambda$1663209861$ui();
            C3554pe c3554pe = new C3554pe(i2);
            c3554pe.f34545e = uy3Var;
            VarHandle.storeStoreFence();
            vb4.m20016a(LeaveFeedbackDialog$lambda$1, (Function1) obj, m11344y, z2, null, null, m22842getLambda$1663209861$ui, i13.m12497E(1761354345, c3554pe, gp0Var), false, null, null, null, false, 5, 0, null, null, gp0Var, 12582912, 100663680, 8122224);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$5$3$0$0(uy3 uy3Var, String str) {
        str.getClass();
        uy3Var.setValue(pw5.m18068D(ReviewNudgeRepository.FEEDBACK_MAX_LENGTH, str));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$5$3$1(uy3 uy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            gp0Var.m11820Y();
        } else if (LeaveFeedbackDialog$lambda$1(uy3Var).length() >= FEEDBACK_COUNTER_THRESHOLD) {
            gp0Var.m11831e0(891920396);
            h76.m12055d(LeaveFeedbackDialog$lambda$1(uy3Var).length() + " / 2000", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, gp0Var, 0, 0, 262142);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(892025145);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialog$lambda$6(boolean z, Function0 function0, Function1 function1, int i, yo0 yo0Var, int i2) {
        LeaveFeedbackDialog(z, function0, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void LeaveFeedbackDialogPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1297049000);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new bp2(21);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new u73(6);
                gp0Var.m11851o0(m11815Q2);
            }
            LeaveFeedbackDialog(false, function0, (Function1) m11815Q2, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            sj2 sj2Var = new sj2(17);
            sj2Var.f37617e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = sj2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialogPreview$lambda$1$0(String str) {
        str.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LeaveFeedbackDialogPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        LeaveFeedbackDialogPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/PlayStoreReviewNudgeKt.java =====
package com.wispr.p010ui.home.composable;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.window.AbstractC0467b;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC3839wo;
import p000.C2317fi;
import p000.C3775uz;
import p000.C3793vf;
import p000.a36;
import p000.a84;
import p000.av3;
import p000.b22;
import p000.b50;
import p000.ck5;
import p000.d46;
import p000.db0;
import p000.dd0;
import p000.e95;
import p000.ec4;
import p000.f95;
import p000.g26;
import p000.gd4;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.i80;
import p000.ir5;
import p000.ll4;
import p000.md0;
import p000.mm4;
import p000.nd0;
import p000.nf4;
import p000.nm4;
import p000.nx3;
import p000.o40;
import p000.o70;
import p000.ol0;
import p000.ow2;
import p000.qa7;
import p000.ql0;
import p000.qn3;
import p000.ra7;
import p000.rl0;
import p000.t05;
import p000.tf6;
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
import p000.zx6;

@Metadata(m14735d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a9\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m14736d2 = {"Lkotlin/Function0;", "", "onRate5Stars", "onLeaveFeedback", "onDismiss", "PlayStoreReviewNudge", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "PlayStoreReviewNudgePreview", "(Lyo0;I)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PlayStoreReviewNudgeKt {
    public static final void PlayStoreReviewNudge(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function04;
        function0.getClass();
        function02.getClass();
        function03.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1051313738);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11836h(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 16;
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function03) ? y13.f42929j : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((Configuration) gp0Var.m11840j(AbstractC0415g.f4836a)).screenHeightDp < 770;
            float playStoreReviewNudgeImageWidthCompact = z ? DimenKt.getPlayStoreReviewNudgeImageWidthCompact() : DimenKt.getPlayStoreReviewNudgeImageWidth();
            float playStoreReviewNudgeImageHeightCompact = z ? DimenKt.getPlayStoreReviewNudgeImageHeightCompact() : DimenKt.getPlayStoreReviewNudgeImageHeight();
            mm4 mm4Var = new mm4();
            mm4Var.f31380d = function03;
            mm4Var.f31381e = playStoreReviewNudgeImageWidthCompact;
            mm4Var.f31382i = playStoreReviewNudgeImageHeightCompact;
            mm4Var.f31383v = function0;
            mm4Var.f31384w = function02;
            VarHandle.storeStoreFence();
            function04 = function03;
            AbstractC0467b.m1565a(function04, null, i13.m12497E(-128797747, mm4Var, gp0Var), gp0Var, ((i2 >> 6) & 14) | 384, 2);
        } else {
            function04 = function03;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(i3);
            c3793vf.f40340v = function0;
            c3793vf.f40341w = function02;
            c3793vf.f40338e = function04;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayStoreReviewNudge$lambda$0(Function0 function0, float f, float f2, Function0 function02, Function0 function03, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            av3 m640s = AbstractC0119b.m640s(xu3.f42743d, DimenKt.getPlayStoreReviewNudgeCardWidth());
            DpSize dpSize = DpSize.INSTANCE;
            e95 m10457b = f95.m10457b(dpSize.m22712getMediumD9Ej5fM());
            md0 m21737k = zx6.m21737k(ColorKt.getPlayStoreReviewNudgeBackground(), gp0Var, 24576);
            nd0 m21738l = zx6.m21738l(dpSize.m22707getExtraSmallD9Ej5fM(), 62);
            nm4 nm4Var = new nm4();
            nm4Var.f32494d = function0;
            nm4Var.f32495e = f;
            nm4Var.f32496i = f2;
            nm4Var.f32497v = function02;
            nm4Var.f32498w = function03;
            VarHandle.storeStoreFence();
            nx3.m17253e(m640s, m10457b, m21737k, m21738l, i13.m12497E(276358463, nm4Var, gp0Var), gp0Var, 196608);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayStoreReviewNudge$lambda$0$0(Function0 function0, float f, float f2, Function0 function02, Function0 function03, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            qn3 m20769d = x40.m20769d(g26.f18716v, false);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, xu3Var);
            vo0.f40536a.getClass();
            Function0 function04 = C0370d.f4407b;
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function04);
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
            av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18210T = qa7.m18210T(m626e, dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), dpSize.m22710getLargeD9Ej5fM(), dpSize.m22706getExtraLargeD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var, 54);
            int hashCode2 = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l2 = gp0Var.m11844l();
            av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, m18210T);
            gp0Var.m11839i0();
            if (gp0Var.f19554S) {
                gp0Var.m11842k(function04);
            } else {
                gp0Var.m11857r0();
            }
            ha4.m12129z(gp0Var, m17638a, function2);
            ha4.m12129z(gp0Var, m11844l2, function22);
            db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
            ha4.m12129z(gp0Var, m1010d2, function24);
            nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
            C2317fi c2317fi = new C2317fi();
            int m10554h = c2317fi.m10554h(new ir5(0L, 0L, (b22) null, v12.m19911a(1), (w12) null, (x02) null, (String) null, 0L, (C3775uz) null, (w66) null, (wh3) null, 0L, (d46) null, (ck5) null, 65527));
            try {
                c2317fi.m10549c("Enjoying");
                c2317fi.m10551e(m10554h);
                c2317fi.m10549c(" Flow?");
                h76.m12056e(c2317fi.m10555i(), null, ColorKt.getVast(), ow2.m17766b0(TypeKt.getDayHeaderStyle().f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, null, TypeKt.getDayHeaderStyle(), gp0Var, 0, 24576, 244722);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                o40.m17399e(nf4.m16963r(C1966R.drawable.img_playstore_review_nudge, gp0Var, 0), "Review illustration", AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, f), f2), null, null, 0.0f, null, gp0Var, 56, 120);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                h76.m12055d("Please support Flow by rating us on Google Play or sharing feedback.", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getNudgeBodyStyle(), gp0Var, 6, 0, 131070);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
                av3 m628g = AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, DimenKt.getPlayStoreReviewNudgeButtonWidth()), DimenKt.getPlayStoreReviewNudgeButtonHeight());
                e95 defaultRoundedCornerShape = ThemeKt.getDefaultRoundedCornerShape();
                gd4 gd4Var = i80.f21312a;
                o70 m12566a = i80.m12566a(ColorKt.getVast(), ColorKt.getPlayStoreReviewNudgeCream(), gp0Var, 12);
                ComposableSingletons$PlayStoreReviewNudgeKt composableSingletons$PlayStoreReviewNudgeKt = ComposableSingletons$PlayStoreReviewNudgeKt.INSTANCE;
                AbstractC0242b.m847a(function02, m628g, false, defaultRoundedCornerShape, m12566a, null, null, null, composableSingletons$PlayStoreReviewNudgeKt.getLambda$367491627$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 484);
                nf4.m16947b(gp0Var, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                AbstractC0242b.m849c(function03, AbstractC0119b.m628g(AbstractC0119b.m640s(xu3Var, DimenKt.getPlayStoreReviewNudgeButtonWidth()), DimenKt.getPlayStoreReviewNudgeButtonHeight()), false, ThemeKt.getDefaultRoundedCornerShape(), i80.m12570e(ColorKt.getVast(), gp0Var), dd0.m9299b(dpSize.m22708getHairlineD9Ej5fM(), ColorKt.getVast()), null, composableSingletons$PlayStoreReviewNudgeKt.getLambda$1168695981$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 420);
                gp0Var.m11854q(true);
                ra7.m18587c(function0, AbstractC0119b.m636o(qa7.m18207Q(b50.f7459a.mo85a(xu3Var, g26.f18673A), dpSize.m22715getSmallD9Ej5fM()), dpSize.m22718getXxxLargeD9Ej5fM()), false, null, null, composableSingletons$PlayStoreReviewNudgeKt.m22843getLambda$950363933$ui(), gp0Var, 1572864, 60);
                gp0Var.m11854q(true);
            } catch (Throwable th) {
                c2317fi.m10551e(m10554h);
                throw th;
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayStoreReviewNudge$lambda$1(Function0 function0, Function0 function02, Function0 function03, int i, yo0 yo0Var, int i2) {
        PlayStoreReviewNudge(function0, function02, function03, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void PlayStoreReviewNudgePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-512375714);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new a84(27);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new a84(28);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new a84(29);
                gp0Var.m11851o0(m11815Q3);
            }
            PlayStoreReviewNudge(function0, function02, (Function0) m11815Q3, gp0Var, 438);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(2);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlayStoreReviewNudgePreview$lambda$3(int i, yo0 yo0Var, int i2) {
        PlayStoreReviewNudgePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/PulseAlphaKt.java =====
package com.wispr.p010ui.home.composable;

import com.wispr.design.AnimKt;
import kotlin.Metadata;
import p000.en2;
import p000.gp0;
import p000.sg4;
import p000.ux3;
import p000.vy4;
import p000.xo0;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14736d2 = {"", "isLoading", "Lzt5;", "", "rememberPulseAlpha", "(ZLyo0;I)Lzt5;", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class PulseAlphaKt {
    public static final zt5 rememberPulseAlpha(boolean z, yo0 yo0Var, int i) {
        if (z) {
            gp0 gp0Var = (gp0) yo0Var;
            gp0Var.m11831e0(-1789150177);
            en2 m20308f = vy4.m20308f(vy4.m20326x(gp0Var), 0.3f, 1.0f, AnimKt.normalInfinitePulsating$default(null, 1, null), gp0Var, 29112);
            gp0Var.m11854q(false);
            return m20308f;
        }
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11831e0(-1788907168);
        Object m11815Q = gp0Var2.m11815Q();
        if (m11815Q == xo0.f42596a) {
            m11815Q = new sg4(1.0f);
            gp0Var2.m11851o0(m11815Q);
        }
        ux3 ux3Var = (ux3) m11815Q;
        gp0Var2.m11854q(false);
        return ux3Var;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/TotalProgressCardKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.graphics.AbstractC0329d;
import androidx.compose.p001ui.node.C0370d;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.FlowColors;
import com.wispr.design.ThemeKt;
import com.wispr.design.TypeKt;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.transcription.TranscriptionHistoryLimitProvider;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.AbstractC3839wo;
import p000.C2259dy;
import p000.a36;
import p000.aq5;
import p000.av3;
import p000.c86;
import p000.e95;
import p000.ec4;
import p000.f75;
import p000.g26;
import p000.gb6;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.h92;
import p000.ha4;
import p000.hb6;
import p000.i13;
import p000.md0;
import p000.nd0;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.ow2;
import p000.qa7;
import p000.ql0;
import p000.rl0;
import p000.t05;
import p000.tf6;
import p000.vo0;
import p000.xo0;
import p000.xp5;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a=\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a\u000f\u0010\u0010\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\r\u001a\u000f\u0010\u0011\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0011\u0010\r\u001a\u000f\u0010\u0012\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0012\u0010\r\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002"}, m14736d2 = {"Lav3;", "modifier", "", "totalWords", "", "milestoneText", "", "isLoading", "isError", "", "TotalProgressCard", "(Lav3;ILjava/lang/String;ZZLyo0;II)V", "TotalProgressCardPreview", "(Lyo0;I)V", "TotalProgressCardEmptyPreview", "TotalProgressCardLargeNumberPreview", "TotalProgressCardHugeNumberPreview", "TotalProgressCardErrorPreview", "TotalProgressCardLoadingPreview", "Ljava/text/NumberFormat;", "numberFormat", "Ljava/text/NumberFormat;", "", "pulseAlpha", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TotalProgressCardKt {
    private static final NumberFormat numberFormat;

    static {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.getClass();
        numberFormat = numberInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TotalProgressCard(av3 av3Var, int i, String str, boolean z, boolean z2, yo0 yo0Var, int i2, int i3) {
        av3 av3Var2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        av3 av3Var3;
        t05 m11860u;
        str.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(950541659);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            av3Var2 = av3Var;
        } else if ((i2 & 6) == 0) {
            av3Var2 = av3Var;
            i4 = (gp0Var.m11832f(av3Var2) ? 4 : 2) | i2;
        } else {
            av3Var2 = av3Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gp0Var.m11828d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        int i7 = i3 & 8;
        if (i7 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            z3 = z;
            i4 |= gp0Var.m11834g(z3) ? 2048 : 1024;
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                z4 = z2;
                i4 |= gp0Var.m11834g(z4) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                if (gp0Var.m11817V(i4 & 1, (i4 & 9363) != 9362)) {
                    av3Var3 = i6 != 0 ? xu3.f42743d : av3Var2;
                    if (i7 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    zt5 rememberPulseAlpha = PulseAlphaKt.rememberPulseAlpha(z3, gp0Var, (i4 >> 9) & 14);
                    boolean z5 = (i4 & 112) == 32;
                    Object m11815Q = gp0Var.m11815Q();
                    tf6 tf6Var = xo0.f42596a;
                    if (z5 || m11815Q == tf6Var) {
                        m11815Q = numberFormat.format(Integer.valueOf(i));
                        gp0Var.m11851o0(m11815Q);
                    }
                    String str2 = (String) m11815Q;
                    av3 m626e = AbstractC0119b.m626e(av3Var3, 1.0f);
                    boolean m11832f = ((i4 & 7168) == 2048) | gp0Var.m11832f(rememberPulseAlpha);
                    Object m11815Q2 = gp0Var.m11815Q();
                    Object obj = m11815Q2;
                    if (m11832f || m11815Q2 == tf6Var) {
                        C2259dy c2259dy = new C2259dy(5);
                        c2259dy.f16392e = z3;
                        c2259dy.f16393i = rememberPulseAlpha;
                        VarHandle.storeStoreFence();
                        gp0Var.m11851o0(c2259dy);
                        obj = c2259dy;
                    }
                    av3 m1095a = AbstractC0329d.m1095a(m626e, (Function1) obj);
                    e95 defaultLargeRoundedCornerShape = ThemeKt.getDefaultLargeRoundedCornerShape();
                    md0 m21737k = zx6.m21737k(FlowColors.INSTANCE.m22720getDefaultTipColor0d7_KjU(), gp0Var, 24576);
                    nd0 m21738l = zx6.m21738l(0.0f, 62);
                    gb6 gb6Var = new gb6();
                    gb6Var.f19007d = z3;
                    gb6Var.f19008e = z4;
                    gb6Var.f19009i = i;
                    gb6Var.f19010v = str2;
                    gb6Var.f19011w = str;
                    VarHandle.storeStoreFence();
                    nx3.m17253e(m1095a, defaultLargeRoundedCornerShape, m21737k, m21738l, i13.m12497E(-777901875, gb6Var, gp0Var), gp0Var, 196608);
                } else {
                    gp0Var.m11820Y();
                    av3Var3 = av3Var2;
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    hb6 hb6Var = new hb6();
                    hb6Var.f20383d = av3Var3;
                    hb6Var.f20384e = i;
                    hb6Var.f20385i = str;
                    hb6Var.f20386v = z3;
                    hb6Var.f20387w = z4;
                    hb6Var.f20381A = i2;
                    hb6Var.f20382B = i3;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = hb6Var;
                    return;
                }
                return;
            }
            z4 = z2;
            if (gp0Var.m11817V(i4 & 1, (i4 & 9363) != 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z3 = z;
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        z4 = z2;
        if (gp0Var.m11817V(i4 & 1, (i4 & 9363) != 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    private static final float TotalProgressCard$lambda$0(zt5 zt5Var) {
        return ((Number) zt5Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCard$lambda$2$0(boolean z, zt5 zt5Var, h92 h92Var) {
        h92Var.getClass();
        ((f75) h92Var).m10427c(z ? TotalProgressCard$lambda$0(zt5Var) : 1.0f);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCard$lambda$3(boolean z, boolean z2, int i, String str, String str2, rl0 rl0Var, yo0 yo0Var, int i2) {
        gp0 gp0Var;
        rl0Var.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        if (gp0Var2.m11817V(i2 & 1, (i2 & 17) != 16)) {
            FillElement fillElement = AbstractC0119b.f2069c;
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(fillElement, dpSize.m22718getXxxLargeD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41613e, g26.f18687U, gp0Var2, 54);
            int hashCode = Long.hashCode(gp0Var2.f19555T);
            gj4 m11844l = gp0Var2.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18209S);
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
            if (z) {
                gp0Var2.m11831e0(-774236859);
                h76.m12055d("Counting your\nwords", null, ColorKt.getLoadingIndicatorColor(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDayHeaderStyle(), gp0Var2, 6, 0, 130042);
                gp0Var = gp0Var2;
                gp0Var.m11854q(false);
            } else {
                xu3 xu3Var = xu3.f42743d;
                if (z2) {
                    gp0Var2.m11831e0(-773947474);
                    h76.m12055d("0 words", null, ColorKt.getEmptyStateTextColor(), ow2.m17766b0(TypeKt.getWordCountNumberStyle().f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, TypeKt.getWordCountNumberStyle(), gp0Var2, 6, 24576, 113650);
                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                    h76.m12055d("Unable to load stats", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 6, 0, 130046);
                    gp0Var = gp0Var2;
                    gp0Var.m11854q(false);
                } else {
                    gp0Var2.m11831e0(-773276882);
                    c86 wordCountNumberSmallStyle = i >= 10000 ? TypeKt.getWordCountNumberSmallStyle() : TypeKt.getWordCountNumberStyle();
                    h76.m12055d(xp5.m20980l(str, " words"), null, 0L, ow2.m17766b0(wordCountNumberSmallStyle.f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, wordCountNumberSmallStyle, gp0Var2, 0, 24576, 113654);
                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22715getSmallD9Ej5fM()));
                    h76.m12055d("spoken so far", null, 0L, null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 6, 0, 130046);
                    nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22707getExtraSmallD9Ej5fM()));
                    h76.m12055d(str2, null, 0L, ow2.m17766b0(TypeKt.getTranscriptBodyStyle().f8530a.f25029b), 0L, null, 0L, a36.m68a(3), 0L, 0, false, 1, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, 0, 24576, 113654);
                    gp0Var = gp0Var2;
                    gp0Var.m11854q(false);
                }
            }
            gp0Var.m11854q(true);
        } else {
            gp0Var2.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCard$lambda$4(av3 av3Var, int i, String str, boolean z, boolean z2, int i2, int i3, yo0 yo0Var, int i4) {
        TotalProgressCard(av3Var, i, str, z, z2, yo0Var, ec4.m9957S(i2 | 1), i3);
        return Unit.f27308a;
    }

    private static final void TotalProgressCardEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1958184111);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TotalProgressCard(null, 0, "Start dictating to track your progress.", false, false, gp0Var, 432, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(23);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCardEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TotalProgressCardEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TotalProgressCardErrorPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(822054506);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TotalProgressCard(null, 0, "", false, true, gp0Var, 25008, 9);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(24);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCardErrorPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TotalProgressCardErrorPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TotalProgressCardHugeNumberPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2145670012);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TotalProgressCard(null, 1000000, "You've written 10 complete books!", false, false, gp0Var, 432, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(26);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCardHugeNumberPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TotalProgressCardHugeNumberPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TotalProgressCardLargeNumberPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(384476422);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TotalProgressCard(null, TranscriptionHistoryLimitProvider.LOW_LIMIT, "You've written 2 college essays!", false, false, gp0Var, 432, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(25);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCardLargeNumberPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TotalProgressCardLargeNumberPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TotalProgressCardLoadingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1195205214);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TotalProgressCard(null, 0, "", true, false, gp0Var, 3504, 17);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(27);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCardLoadingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TotalProgressCardLoadingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TotalProgressCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1503359304);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            TotalProgressCard(null, 1234, "You've written 24 postcards!", false, false, gp0Var, 432, 25);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(22);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalProgressCardPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TotalProgressCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/TranscriptLogCardKt$TranscriptLogCard$1$1.java =====
package com.wispr.p010ui.home.composable;

import flow_api.p014v1.LanguageOuterClass;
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
import p000.zx3;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.home.composable.TranscriptLogCardKt$TranscriptLogCard$1$1", m19201f = "TranscriptLogCard.kt", m19202l = {LanguageOuterClass.Language.LANGUAGE_HAUSA_VALUE}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class TranscriptLogCardKt$TranscriptLogCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14334d;

    /* renamed from: e */
    public final /* synthetic */ zx3 f14335e;

    /* renamed from: i */
    public final /* synthetic */ uy3 f14336i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptLogCardKt$TranscriptLogCard$1$1(zx3 zx3Var, uy3 uy3Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14335e = zx3Var;
        this.f14336i = uy3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new TranscriptLogCardKt$TranscriptLogCard$1$1(this.f14335e, this.f14336i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TranscriptLogCardKt$TranscriptLogCard$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int TranscriptLogCard$lambda$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14334d;
        uy3 uy3Var = this.f14336i;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            TranscriptLogCard$lambda$2 = TranscriptLogCardKt.TranscriptLogCard$lambda$2(this.f14335e);
            if (TranscriptLogCard$lambda$2 > 0) {
                TranscriptLogCardKt.TranscriptLogCard$lambda$6(uy3Var, true);
                this.f14334d = 1;
                if (DelayKt.m15300b(1500L, this) == coroutineSingletons) {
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
        TranscriptLogCardKt.TranscriptLogCard$lambda$6(uy3Var, false);
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/home/composable/TranscriptLogCardKt.java =====
package com.wispr.p010ui.home.composable;

import androidx.compose.animation.AbstractC0046a;
import androidx.compose.foundation.AbstractC0074e;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.material3.AbstractC0242b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.networking.ETagPayloadStore;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.wispr.data.transcription.TranscriptionHistoryEntity;
import com.wispr.design.C1803R;
import com.wispr.design.ColorKt;
import com.wispr.design.DimenKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.flowapp.activity.WordLimitSheetLaunch;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.transcription.TranscribeRepository;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C3328d;
import kotlin.text.StringsKt;
import p000.AbstractC3715te;
import p000.AbstractC3839wo;
import p000.C2428h3;
import p000.C2468i6;
import p000.C3554pe;
import p000.C3563pn;
import p000.C3581q4;
import p000.C3770uu;
import p000.aq5;
import p000.av3;
import p000.br3;
import p000.c86;
import p000.db0;
import p000.dn3;
import p000.ec4;
import p000.ef3;
import p000.fl0;
import p000.g26;
import p000.gj4;
import p000.gl0;
import p000.gp0;
import p000.gr3;
import p000.h76;
import p000.ha4;
import p000.hc6;
import p000.i13;
import p000.ic6;
import p000.j10;
import p000.jc6;
import p000.k74;
import p000.ku4;
import p000.lg5;
import p000.m95;
import p000.mf4;
import p000.n10;
import p000.n95;
import p000.nf4;
import p000.nx3;
import p000.ol0;
import p000.q74;
import p000.qa7;
import p000.qi5;
import p000.qj2;
import p000.ql0;
import p000.qn3;
import p000.ra7;
import p000.rg5;
import p000.rl0;
import p000.t05;
import p000.t36;
import p000.tf6;
import p000.tg4;
import p000.tj1;
import p000.uj5;
import p000.ut0;
import p000.uy3;
import p000.v63;
import p000.vo0;
import p000.wk0;
import p000.wy5;
import p000.x40;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.z50;
import p000.zx3;

@Metadata(m14735d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001ao\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0013\u001a\u00020\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aa\u0010\u0019\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a}\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\n2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u007f\u0010 \u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b \u0010!\u001ai\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010&\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020\u0005H\u0003¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020\u0005H\u0003¢\u0006\u0004\b*\u0010)\u001a\u000f\u0010+\u001a\u00020\u0005H\u0003¢\u0006\u0004\b+\u0010)\u001a\u000f\u0010,\u001a\u00020\u0005H\u0003¢\u0006\u0004\b,\u0010)\u001a\u000f\u0010-\u001a\u00020\u0005H\u0003¢\u0006\u0004\b-\u0010)\u001a\u000f\u0010.\u001a\u00020\u0005H\u0003¢\u0006\u0004\b.\u0010)\u001a\u000f\u0010/\u001a\u00020\u0005H\u0003¢\u0006\u0004\b/\u0010)\u001a\u000f\u00100\u001a\u00020\u0005H\u0003¢\u0006\u0004\b0\u0010)\u001a\u000f\u00101\u001a\u00020\u0005H\u0003¢\u0006\u0004\b1\u0010)\"\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00105\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u001c\u0010<\u001a\n ;*\u0004\u0018\u00010:0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=\"\u001c\u0010>\u001a\n ;*\u0004\u0018\u00010:0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=¨\u0006C²\u0006\u000e\u0010@\u001a\u00020?8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010A\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010B\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m14736d2 = {"Lav3;", "modifier", "Lcom/wispr/data/transcription/TranscriptionHistoryEntity;", "transcript", "Lkotlin/Function0;", "", "onCopyClick", "onReportClick", "onDeleteClick", "onRetryClick", "", "isRetrying", "TranscriptLogCard", "(Lav3;Lcom/wispr/data/transcription/TranscriptionHistoryEntity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLyo0;II)V", "Lmf4;", "icon", "", "label", "onClick", "enabled", "Lwk0;", "contentColor", "MenuOptionItem-FV1VA1c", "(Lav3;Lmf4;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLwk0;Lyo0;II)V", "MenuOptionItem", "TranscriptOverflowMenu", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLyo0;II)V", DiagnosticsEntry.TIMESTAMP_KEY, "showCopied", "TranscriptTimestampRow", "(Ljava/lang/String;Lav3;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLyo0;II)V", "displayText", "TranscriptLogCardContent", "(Lav3;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLyo0;II)V", "FailedTranscriptLogCardContent", "(Lav3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLyo0;II)V", "", "epochMillis", "formatTimestamp", "(J)Ljava/lang/String;", "TranscriptLogCardPreview", "(Lyo0;I)V", "TranscriptLogCardNoTextPreview", "TranscriptLogCardLongTextPreview", "TranscriptLogCardNoReportPreview", "TranscriptLogCardFailedPreview", "TranscriptLogCardRetryingPreview", "TranscriptLogCardFailedNoAudioPreview", "TranscriptLogCardFailedReportOnlyPreview", "TranscriptLogCardFailedNoActionsPreview", "Lfl0;", "cachedLightColorScheme", "Lfl0;", "COPIED_CONFIRMATION_MILLIS", "J", "Lbf1;", "OverflowButtonInset", "F", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "timeFormatter", "Ljava/time/format/DateTimeFormatter;", "dateTimeFormatter", "", "copyCount", "showMenu", "showDeleteConfirmation", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class TranscriptLogCardKt {
    private static final long COPIED_CONFIRMATION_MILLIS = 1500;
    private static final fl0 cachedLightColorScheme = gl0.m11727h(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 65535);
    private static final float OverflowButtonInset = (48.0f - DimenKt.getTranscriptLogCardOverflowIconSize()) / 2.0f;
    private static final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mma");
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, h:mma");

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void FailedTranscriptLogCardContent(av3 av3Var, String str, String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, boolean z, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function04;
        int i4;
        Function0<Unit> function05;
        int i5;
        Function0<Unit> function06;
        int i6;
        int i7;
        String str3;
        String str4;
        int i8;
        boolean z2;
        Function0<Unit> function07;
        t05 m11860u;
        av3 av3Var3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1049632719);
        int i9 = i2 & 1;
        if (i9 != 0) {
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
            i3 |= gp0Var.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(str2) ? y13.f42929j : 128;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            function04 = function0;
            i3 |= gp0Var.m11836h(function04) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                function05 = function02;
                i3 |= gp0Var.m11836h(function05) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    function06 = function03;
                    i3 |= gp0Var.m11836h(function06) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                    } else if ((1572864 & i) == 0) {
                        i3 |= gp0Var.m11834g(z) ? 1048576 : 524288;
                        i7 = i3;
                        if (gp0Var.m11817V(i7 & 1, (i7 & 599187) != 599186)) {
                            xu3 xu3Var = xu3.f42743d;
                            av3 av3Var4 = i9 != 0 ? xu3Var : av3Var2;
                            Function0<Unit> function08 = i10 != 0 ? null : function04;
                            Function0<Unit> function09 = i4 != 0 ? null : function05;
                            Function0<Unit> function010 = i5 != 0 ? null : function06;
                            boolean z3 = i6 != 0 ? false : z;
                            av3 m626e = AbstractC0119b.m626e(av3Var4, 1.0f);
                            DpSize dpSize = DpSize.INSTANCE;
                            float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
                            float m22712getMediumD9Ej5fM2 = dpSize.m22712getMediumD9Ej5fM();
                            float m22712getMediumD9Ej5fM3 = dpSize.m22712getMediumD9Ej5fM();
                            float f = OverflowButtonInset;
                            av3 m18210T = qa7.m18210T(m626e, m22712getMediumD9Ej5fM, m22712getMediumD9Ej5fM2, m22712getMediumD9Ej5fM3 - f, dpSize.m22712getMediumD9Ej5fM() - f);
                            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
                            int hashCode = Long.hashCode(gp0Var.f19555T);
                            gj4 m11844l = gp0Var.m11844l();
                            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18210T);
                            vo0.f40536a.getClass();
                            Function0 function011 = C0370d.f4407b;
                            gp0Var.m11839i0();
                            if (gp0Var.f19554S) {
                                gp0Var.m11842k(function011);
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
                            if (z3) {
                                gp0Var.m11831e0(993166701);
                                n95 m16404a = m95.m16404a(AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM()), g26.f18684R, gp0Var, 48);
                                int hashCode2 = Long.hashCode(gp0Var.f19555T);
                                gj4 m11844l2 = gp0Var.m11844l();
                                av3 m1010d2 = AbstractC0308b.m1010d(gp0Var, xu3Var);
                                gp0Var.m11839i0();
                                if (gp0Var.f19554S) {
                                    gp0Var.m11842k(function011);
                                } else {
                                    gp0Var.m11857r0();
                                }
                                ha4.m12129z(gp0Var, m16404a, function2);
                                ha4.m12129z(gp0Var, m11844l2, function22);
                                db0.m9173w(hashCode2, gp0Var, function23, gp0Var, function1);
                                ha4.m12129z(gp0Var, m1010d2, function24);
                                av3Var3 = av3Var4;
                                ku4.m15726a(AbstractC0119b.m636o(xu3Var, dpSize.m22712getMediumD9Ej5fM()), ColorKt.getM3Gray(), dpSize.m22717getXxSmallD9Ej5fM(), 0L, 0, 0.0f, gp0Var, 0, 56);
                                h76.m12055d("Retrying…", null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, 6, 0, 131070);
                                gp0Var = gp0Var;
                                gp0Var.m11854q(true);
                                gp0Var.m11854q(false);
                                str3 = str;
                            } else {
                                av3Var3 = av3Var4;
                                gp0Var.m11831e0(993821886);
                                h76.m12055d(str, qa7.m18211U(xu3Var, 0.0f, 0.0f, f, 0.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 2, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var, ((i7 >> 3) & 14) | 48, 384, 126972);
                                str3 = str;
                                gp0Var = gp0Var;
                                gp0Var.m11854q(false);
                            }
                            i8 = 3;
                            int i11 = i7 << 3;
                            str4 = str2;
                            Function0<Unit> function012 = function08;
                            Function0<Unit> function013 = function09;
                            function07 = function010;
                            boolean z4 = z3;
                            TranscriptTimestampRow(str4, null, false, null, function012, function013, function07, z4, gp0Var, ((i7 >> 6) & 14) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (i11 & 29360128), 14);
                            gp0Var.m11854q(true);
                            function05 = function013;
                            z2 = z4;
                            function04 = function012;
                            av3Var2 = av3Var3;
                        } else {
                            str3 = str;
                            str4 = str2;
                            i8 = 3;
                            gp0Var.m11820Y();
                            z2 = z;
                            function07 = function06;
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                            C3770uu c3770uu = new C3770uu(i8);
                            c3770uu.f39820i = av3Var2;
                            c3770uu.f39814B = str3;
                            c3770uu.f39815L = str4;
                            c3770uu.f39819e = function04;
                            c3770uu.f39816M = function05;
                            c3770uu.f39817N = function07;
                            c3770uu.f39821v = z2;
                            c3770uu.f39822w = i;
                            c3770uu.f39813A = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = c3770uu;
                            return;
                        }
                        return;
                    }
                    i7 = i3;
                    if (gp0Var.m11817V(i7 & 1, (i7 & 599187) != 599186)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                function06 = function03;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                i7 = i3;
                if (gp0Var.m11817V(i7 & 1, (i7 & 599187) != 599186)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            function05 = function02;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            function06 = function03;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            i7 = i3;
            if (gp0Var.m11817V(i7 & 1, (i7 & 599187) != 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        function04 = function0;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function05 = function02;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        function06 = function03;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        i7 = i3;
        if (gp0Var.m11817V(i7 & 1, (i7 & 599187) != 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FailedTranscriptLogCardContent$lambda$1(av3 av3Var, String str, String str2, Function0 function0, Function0 function02, Function0 function03, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        FailedTranscriptLogCardContent(av3Var, str, str2, function0, function02, function03, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0090  */
    /* renamed from: MenuOptionItem-FV1VA1c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m22848MenuOptionItemFV1VA1c(av3 av3Var, mf4 mf4Var, String str, Function0<Unit> function0, boolean z, wk0 wk0Var, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z2;
        int i4;
        wk0 wk0Var2;
        t05 m11860u;
        wk0 wk0Var3;
        gr3 m2666a;
        long j;
        Function0<Unit> function02 = function0;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-2076656885);
        int i5 = i2 & 1;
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
            i3 |= (i & 64) == 0 ? gp0Var.m11832f(mf4Var) : gp0Var.m11836h(mf4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var.m11832f(str) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gp0Var.m11836h(function02) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i3 |= gp0Var.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((196608 & i) == 0) {
                wk0Var2 = wk0Var;
                i3 |= gp0Var.m11832f(wk0Var2) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                if (gp0Var.m11817V(i3 & 1, (74899 & i3) != 74898)) {
                    if (i5 != 0) {
                        av3Var2 = xu3.f42743d;
                    }
                    if (i6 != 0) {
                        z2 = true;
                    }
                    wk0 wk0Var4 = i4 != 0 ? null : wk0Var2;
                    if (wk0Var4 != null) {
                        gp0Var.m11831e0(-975544467);
                        float f = br3.f8033a;
                        long j2 = wk0Var4.f41522a;
                        long j3 = wk0.f41520m;
                        gr3 m2666a2 = br3.m2666a((fl0) gp0Var.m11840j(gl0.f19464a));
                        if (j2 != 16) {
                            wk0Var3 = wk0Var4;
                            j = j2;
                        } else {
                            wk0Var3 = wk0Var4;
                            j = m2666a2.f19657a;
                        }
                        if (j2 == 16) {
                            j2 = m2666a2.f19658b;
                        }
                        long j4 = j2;
                        long j5 = j3 != 16 ? j3 : m2666a2.f19659c;
                        long j6 = j3 != 16 ? j3 : m2666a2.f19660d;
                        long j7 = j3 != 16 ? j3 : m2666a2.f19661e;
                        if (j3 == 16) {
                            j3 = m2666a2.f19662f;
                        }
                        m2666a = new gr3(j, j4, j5, j6, j7, j3);
                        gp0Var.m11854q(false);
                    } else {
                        wk0Var3 = wk0Var4;
                        gp0Var.m11831e0(-975435130);
                        float f2 = br3.f8033a;
                        m2666a = br3.m2666a((fl0) gp0Var.m11840j(gl0.f19464a));
                        gp0Var.m11854q(false);
                    }
                    gr3 gr3Var = m2666a;
                    C3581q4 c3581q4 = new C3581q4(11);
                    c3581q4.f35182e = str;
                    VarHandle.storeStoreFence();
                    C0303a m12497E = i13.m12497E(-569539269, c3581q4, gp0Var);
                    t36 t36Var = new t36(3);
                    t36Var.f38218e = mf4Var;
                    VarHandle.storeStoreFence();
                    function02 = function0;
                    AbstractC3715te.m19404b(m12497E, function02, av3Var2, i13.m12497E(-1486442856, t36Var, gp0Var), null, z2, gr3Var, null, gp0Var, ((i3 >> 6) & 112) | 3078 | ((i3 << 6) & 896) | ((i3 << 3) & 458752), RCHTTPStatusCodes.BAD_REQUEST);
                    wk0Var2 = wk0Var3;
                } else {
                    gp0Var.m11820Y();
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                    C2428h3 c2428h3 = new C2428h3(6);
                    c2428h3.f20098i = av3Var2;
                    c2428h3.f20095M = mf4Var;
                    c2428h3.f20094L = str;
                    c2428h3.f20097e = function02;
                    c2428h3.f20099v = z2;
                    c2428h3.f20100w = wk0Var2;
                    c2428h3.f20092A = i;
                    c2428h3.f20093B = i2;
                    VarHandle.storeStoreFence();
                    m11860u.f38135d = c2428h3;
                    return;
                }
                return;
            }
            wk0Var2 = wk0Var;
            if (gp0Var.m11817V(i3 & 1, (74899 & i3) != 74898)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        z2 = z;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        wk0Var2 = wk0Var;
        if (gp0Var.m11817V(i3 & 1, (74899 & i3) != 74898)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuOptionItem_FV1VA1c$lambda$0(String str, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            h76.m12055d(str, null, ((wk0) gp0Var.m11840j(ut0.f39804a)).f41522a, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var, 0, 0, 131066);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuOptionItem_FV1VA1c$lambda$1(mf4 mf4Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(mf4Var, null, AbstractC0119b.m636o(xu3.f42743d, DpSize.INSTANCE.m22710getLargeD9Ej5fM()), 0L, gp0Var, 56, 8);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuOptionItem_FV1VA1c$lambda$2(av3 av3Var, mf4 mf4Var, String str, Function0 function0, boolean z, wk0 wk0Var, int i, int i2, yo0 yo0Var, int i3) {
        m22848MenuOptionItemFV1VA1c(av3Var, mf4Var, str, function0, z, wk0Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TranscriptLogCard(av3 av3Var, TranscriptionHistoryEntity transcriptionHistoryEntity, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, boolean z, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        Function0<Unit> function05;
        int i4;
        Function0<Unit> function06;
        int i5;
        int i6;
        boolean z2;
        Function0<Unit> function07;
        av3 av3Var3;
        Function0<Unit> function08;
        Function0<Unit> function09;
        boolean z3;
        gp0 gp0Var;
        t05 m11860u;
        Function0<Unit> function010;
        transcriptionHistoryEntity.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1832073510);
        int i7 = i2 & 1;
        if (i7 != 0) {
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
            i3 |= gp0Var2.m11836h(transcriptionHistoryEntity) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            function05 = function02;
            i3 |= gp0Var2.m11836h(function05) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                function06 = function03;
                i3 |= gp0Var2.m11836h(function06) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    i3 |= gp0Var2.m11836h(function04) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                        z2 = z;
                    } else {
                        z2 = z;
                        if ((i & 1572864) == 0) {
                            i3 |= gp0Var2.m11834g(z2) ? 1048576 : 524288;
                        }
                    }
                    if (gp0Var2.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
                        gp0Var2.m11820Y();
                        function07 = function04;
                        av3Var3 = av3Var2;
                        function08 = function05;
                        function09 = function06;
                        z3 = z2;
                        gp0Var = gp0Var2;
                    } else {
                        av3Var3 = i7 != 0 ? xu3.f42743d : av3Var2;
                        function08 = i8 != 0 ? null : function05;
                        function09 = i4 != 0 ? null : function06;
                        function07 = i5 != 0 ? null : function04;
                        z3 = i6 != 0 ? false : z2;
                        boolean isFailureFunnelStatus = TranscribeRepository.INSTANCE.isFailureFunnelStatus(transcriptionHistoryEntity.getStatus());
                        boolean m11830e = gp0Var2.m11830e(transcriptionHistoryEntity.getCreatedAt());
                        Object m11815Q = gp0Var2.m11815Q();
                        tf6 tf6Var = xo0.f42596a;
                        if (m11830e || m11815Q == tf6Var) {
                            m11815Q = formatTimestamp(transcriptionHistoryEntity.getCreatedAt());
                            gp0Var2.m11851o0(m11815Q);
                        }
                        String str = (String) m11815Q;
                        if (isFailureFunnelStatus) {
                            gp0Var2.m11831e0(-1141933505);
                            String errorMessage = transcriptionHistoryEntity.getErrorMessage();
                            if (errorMessage == null) {
                                errorMessage = "Transcription failed";
                            }
                            FailedTranscriptLogCardContent(av3Var3, errorMessage, str, function08, function07, function09, z3, gp0Var2, (i3 & 7182) | ((i3 >> 3) & 57344) | ((i3 << 3) & 458752) | (i3 & 3670016), 0);
                            gp0Var2.m11854q(false);
                            gp0Var = gp0Var2;
                        } else {
                            gp0Var2.m11831e0(-1141518384);
                            boolean m11832f = gp0Var2.m11832f(transcriptionHistoryEntity.getId());
                            Object m11815Q2 = gp0Var2.m11815Q();
                            if (m11832f || m11815Q2 == tf6Var) {
                                m11815Q2 = new tg4(0);
                                gp0Var2.m11851o0(m11815Q2);
                            }
                            zx3 zx3Var = (zx3) m11815Q2;
                            boolean m11832f2 = gp0Var2.m11832f(transcriptionHistoryEntity.getId());
                            Object m11815Q3 = gp0Var2.m11815Q();
                            if (m11832f2 || m11815Q3 == tf6Var) {
                                m11815Q3 = AbstractC0302h.m985g(Boolean.FALSE);
                                gp0Var2.m11851o0(m11815Q3);
                            }
                            uy3 uy3Var = (uy3) m11815Q3;
                            Integer valueOf = Integer.valueOf(TranscriptLogCard$lambda$2(zx3Var));
                            boolean m11832f3 = gp0Var2.m11832f(zx3Var) | gp0Var2.m11832f(uy3Var);
                            av3 av3Var4 = av3Var3;
                            Object m11815Q4 = gp0Var2.m11815Q();
                            if (m11832f3 || m11815Q4 == tf6Var) {
                                function010 = function08;
                                m11815Q4 = new TranscriptLogCardKt$TranscriptLogCard$1$1(zx3Var, uy3Var, null);
                                gp0Var2.m11851o0(m11815Q4);
                            } else {
                                function010 = function08;
                            }
                            tj1.m19490d(gp0Var2, valueOf, (Function2) m11815Q4);
                            String transcriptionText = transcriptionHistoryEntity.getTranscriptionText();
                            if (transcriptionText == null) {
                                transcriptionText = "";
                            }
                            boolean TranscriptLogCard$lambda$5 = TranscriptLogCard$lambda$5(uy3Var);
                            boolean m11832f4 = ((i3 & 896) == 256) | gp0Var2.m11832f(zx3Var);
                            Object m11815Q5 = gp0Var2.m11815Q();
                            Object obj = m11815Q5;
                            if (m11832f4 || m11815Q5 == tf6Var) {
                                qi5 qi5Var = new qi5(11);
                                qi5Var.f35608e = function0;
                                qi5Var.f35609i = zx3Var;
                                VarHandle.storeStoreFence();
                                gp0Var2.m11851o0(qi5Var);
                                obj = qi5Var;
                            }
                            int i9 = i3 & 14;
                            int i10 = i3 << 6;
                            int i11 = i9 | (i10 & 458752) | (i10 & 3670016) | (29360128 & i10) | (i10 & 234881024);
                            Function0<Unit> function011 = function07;
                            boolean z4 = z3;
                            Function0<Unit> function012 = function09;
                            Function0<Unit> function013 = function010;
                            String str2 = transcriptionText;
                            av3Var3 = av3Var4;
                            TranscriptLogCardContent(av3Var3, str2, str, TranscriptLogCard$lambda$5, (Function0) obj, function013, function012, function011, z4, gp0Var2, i11, 0);
                            function08 = function013;
                            function09 = function012;
                            function07 = function011;
                            z3 = z4;
                            gp0 gp0Var3 = gp0Var2;
                            gp0Var3.m11854q(false);
                            gp0Var = gp0Var3;
                        }
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        C3770uu c3770uu = new C3770uu(2);
                        c3770uu.f39820i = av3Var3;
                        c3770uu.f39814B = transcriptionHistoryEntity;
                        c3770uu.f39819e = function0;
                        c3770uu.f39815L = function08;
                        c3770uu.f39816M = function09;
                        c3770uu.f39817N = function07;
                        c3770uu.f39821v = z3;
                        c3770uu.f39822w = i;
                        c3770uu.f39813A = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = c3770uu;
                        return;
                    }
                    return;
                }
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                if (gp0Var2.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function06 = function03;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            if (gp0Var2.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        function05 = function02;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function06 = function03;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 599187) == 599186)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int TranscriptLogCard$lambda$2(zx3 zx3Var) {
        return ((tg4) zx3Var).m19465k();
    }

    private static final void TranscriptLogCard$lambda$3(zx3 zx3Var, int i) {
        ((tg4) zx3Var).m19466l(i);
    }

    private static final boolean TranscriptLogCard$lambda$5(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TranscriptLogCard$lambda$6(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCard$lambda$8$0(Function0 function0, zx3 zx3Var) {
        function0.invoke();
        TranscriptLogCard$lambda$3(zx3Var, TranscriptLogCard$lambda$2(zx3Var) + 1);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCard$lambda$9(av3 av3Var, TranscriptionHistoryEntity transcriptionHistoryEntity, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        TranscriptLogCard(av3Var, transcriptionHistoryEntity, function0, function02, function03, function04, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void TranscriptLogCardContent(av3 av3Var, String str, String str2, boolean z, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, boolean z2, yo0 yo0Var, int i, int i2) {
        av3 av3Var2;
        int i3;
        boolean z3;
        int i4;
        Function0<Unit> function05;
        int i5;
        Function0<Unit> function06;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function07;
        String str3;
        gp0 gp0Var;
        String str4;
        boolean z4;
        Function0<Unit> function08;
        Function0<Unit> function09;
        t05 m11860u;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1169814102);
        int i9 = i2 & 1;
        if (i9 != 0) {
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
            i3 |= gp0Var2.m11832f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11832f(str2) ? y13.f42929j : 128;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z3 = z;
            i3 |= gp0Var2.m11834g(z3) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i3 |= gp0Var2.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= gp0Var2.m11836h(function02) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
            }
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else if ((1572864 & i) == 0) {
                function05 = function03;
                i3 |= gp0Var2.m11836h(function05) ? 1048576 : 524288;
                i5 = i2 & 128;
                if (i5 != 0) {
                    i3 |= 12582912;
                } else if ((12582912 & i) == 0) {
                    function06 = function04;
                    i3 |= gp0Var2.m11836h(function06) ? 8388608 : 4194304;
                    i6 = i2 & y13.f42929j;
                    if (i6 == 0) {
                        i7 = i6;
                        i8 = i3 | 100663296;
                    } else {
                        if ((i & 100663296) == 0) {
                            i7 = i6;
                            i3 |= gp0Var2.m11834g(z2) ? 67108864 : 33554432;
                        } else {
                            i7 = i6;
                        }
                        i8 = i3;
                    }
                    if (gp0Var2.m11817V(i8 & 1, (i8 & 38347923) == 38347922)) {
                        function07 = function02;
                        str3 = str2;
                        gp0Var = gp0Var2;
                        str4 = str;
                        gp0Var.m11820Y();
                        z4 = z2;
                        function08 = function05;
                        function09 = function06;
                    } else {
                        xu3 xu3Var = xu3.f42743d;
                        av3 av3Var3 = i9 != 0 ? xu3Var : av3Var2;
                        boolean z5 = i10 != 0 ? false : z3;
                        Function0<Unit> function010 = i4 != 0 ? null : function05;
                        Function0<Unit> function011 = i5 != 0 ? null : function06;
                        boolean z6 = i7 != 0 ? false : z2;
                        av3 m482d = AbstractC0074e.m482d(AbstractC0119b.m626e(av3Var3, 1.0f), !StringsKt.m15169N(str), "Copy transcript", null, function0, 12);
                        DpSize dpSize = DpSize.INSTANCE;
                        float m22712getMediumD9Ej5fM = dpSize.m22712getMediumD9Ej5fM();
                        float m22712getMediumD9Ej5fM2 = dpSize.m22712getMediumD9Ej5fM();
                        float m22712getMediumD9Ej5fM3 = dpSize.m22712getMediumD9Ej5fM();
                        float f = OverflowButtonInset;
                        av3 m18210T = qa7.m18210T(m482d, m22712getMediumD9Ej5fM, m22712getMediumD9Ej5fM2, m22712getMediumD9Ej5fM3 - f, dpSize.m22712getMediumD9Ej5fM() - f);
                        ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
                        int hashCode = Long.hashCode(gp0Var2.f19555T);
                        gj4 m11844l = gp0Var2.m11844l();
                        av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m18210T);
                        vo0.f40536a.getClass();
                        Function0 function012 = C0370d.f4407b;
                        gp0Var2.m11839i0();
                        if (gp0Var2.f19554S) {
                            gp0Var2.m11842k(function012);
                        } else {
                            gp0Var2.m11857r0();
                        }
                        ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
                        ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                        ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                        ha4.m12126w(gp0Var2, C0370d.f4416k);
                        ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                        int i11 = i8 >> 3;
                        av3 av3Var4 = av3Var3;
                        h76.m12055d(str, qa7.m18211U(xu3Var, 0.0f, 0.0f, f, 0.0f, 11), 0L, null, 0L, null, 0L, null, 0L, 2, false, 0, 0, null, TypeKt.getTranscriptBodyStyle(), gp0Var2, (i11 & 14) | 48, 384, 126972);
                        str4 = str;
                        int i12 = i8 >> 6;
                        int i13 = (i12 & 458752) | (i12 & 14) | (i11 & 896) | (57344 & i11) | (i8 & 3670016) | (29360128 & i11);
                        str3 = str2;
                        function07 = function02;
                        gp0Var = gp0Var2;
                        boolean z7 = z5;
                        function08 = function010;
                        function09 = function011;
                        boolean z8 = z6;
                        TranscriptTimestampRow(str3, null, z7, !StringsKt.m15169N(str4) ? function0 : null, function07, function09, function08, z8, gp0Var, i13, 2);
                        gp0Var.m11854q(true);
                        z4 = z8;
                        av3Var2 = av3Var4;
                        z3 = z7;
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                        jc6 jc6Var = new jc6();
                        jc6Var.f25668d = av3Var2;
                        jc6Var.f25669e = str4;
                        jc6Var.f25670i = str3;
                        jc6Var.f25671v = z3;
                        jc6Var.f25672w = function0;
                        jc6Var.f25662A = function07;
                        jc6Var.f25663B = function08;
                        jc6Var.f25664L = function09;
                        jc6Var.f25665M = z4;
                        jc6Var.f25666N = i;
                        jc6Var.f25667O = i2;
                        VarHandle.storeStoreFence();
                        m11860u.f38135d = jc6Var;
                        return;
                    }
                    return;
                }
                function06 = function04;
                i6 = i2 & y13.f42929j;
                if (i6 == 0) {
                }
                if (gp0Var2.m11817V(i8 & 1, (i8 & 38347923) == 38347922)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            function05 = function03;
            i5 = i2 & 128;
            if (i5 != 0) {
            }
            function06 = function04;
            i6 = i2 & y13.f42929j;
            if (i6 == 0) {
            }
            if (gp0Var2.m11817V(i8 & 1, (i8 & 38347923) == 38347922)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        z3 = z;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        function05 = function03;
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        function06 = function04;
        i6 = i2 & y13.f42929j;
        if (i6 == 0) {
        }
        if (gp0Var2.m11817V(i8 & 1, (i8 & 38347923) == 38347922)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardContent$lambda$1(av3 av3Var, String str, String str2, boolean z, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z2, int i, int i2, yo0 yo0Var, int i3) {
        TranscriptLogCardContent(av3Var, str, str2, z, function0, function02, function03, function04, z2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardFailedNoActionsPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-638160793);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            FailedTranscriptLogCardContent(null, "Transcription failed", "3:45pm", null, null, null, false, gp0Var, 432, 121);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(6);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardFailedNoActionsPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardFailedNoActionsPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardFailedNoAudioPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-248252736);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new hc6(5);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new hc6(6);
                gp0Var.m11851o0(m11815Q2);
            }
            FailedTranscriptLogCardContent(null, "Transcription failed", "3:45pm", function0, null, (Function0) m11815Q2, false, gp0Var, 200112, 81);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(2);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardFailedNoAudioPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardFailedNoAudioPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardFailedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-72412539);
        int i2 = 28;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new uj5(26);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new uj5(27);
                gp0Var.m11851o0(m11815Q2);
            }
            Function0 function02 = (Function0) m11815Q2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new uj5(i2);
                gp0Var.m11851o0(m11815Q3);
            }
            FailedTranscriptLogCardContent(null, "Transcription failed", "3:45pm", function0, function02, (Function0) m11815Q3, false, gp0Var, 224688, 65);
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
    public static final Unit TranscriptLogCardFailedPreview$lambda$3(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardFailedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardFailedReportOnlyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1835253403);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(8);
                gp0Var.m11851o0(m11815Q);
            }
            FailedTranscriptLogCardContent(null, "Transcription failed", "3:45pm", (Function0) m11815Q, null, null, false, gp0Var, 3504, 113);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(3);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardFailedReportOnlyPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardFailedReportOnlyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardLongTextPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1747832815);
        int i2 = 0;
        int i3 = 29;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new uj5(i3);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new hc6(i2);
                gp0Var.m11851o0(m11815Q2);
            }
            TranscriptLogCardContent(null, "So I was thinking about this the other day and I realized that we really need to reconsider our approach to the whole infrastructure migration. The current timeline doesn't account for the additional testing we'll need to do, and honestly the dependencies between the services are way more complex than we initially estimated. We should probably set up a meeting with the platform team to discuss the rollback strategy and figure out what the minimum viable migration path looks like before we commit to anything.", "Dec 3, 11:45am", false, function0, (Function0) m11815Q2, null, null, false, gp0Var, 221568, 457);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            aq5 aq5Var = new aq5(i3);
            aq5Var.f7063e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = aq5Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardLongTextPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardLongTextPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardNoReportPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(916970653);
        int i2 = 0;
        int i3 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new hc6(i3);
                gp0Var.m11851o0(m11815Q);
            }
            TranscriptLogCardContent(null, "Quick note about tomorrow's standup — I'll be five minutes late.", "4:15pm", false, (Function0) m11815Q, null, null, null, false, gp0Var, 221616, 457);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(i2);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardNoReportPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardNoReportPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardNoTextPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1618711510);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new hc6(2);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new hc6(4);
                gp0Var.m11851o0(m11815Q2);
            }
            TranscriptLogCardContent(null, "", "Jan 15, 9:00am", false, function0, (Function0) m11815Q2, null, null, false, gp0Var, 221616, 457);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(i2);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardNoTextPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardNoTextPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(718183208);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new hc6(9);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new hc6(10);
                gp0Var.m11851o0(m11815Q2);
            }
            TranscriptLogCardContent(null, "Hey team, I wanted to follow up on the discussion we had yesterday about the new feature rollout.", "2:30pm", false, function0, (Function0) m11815Q2, null, null, false, gp0Var, 221616, 457);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(4);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void TranscriptLogCardRetryingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1524816258);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new hc6(3);
                gp0Var.m11851o0(m11815Q);
            }
            Function0 function0 = (Function0) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new hc6(7);
                gp0Var.m11851o0(m11815Q2);
            }
            FailedTranscriptLogCardContent(null, "Transcription failed", "3:45pm", function0, null, (Function0) m11815Q2, true, gp0Var, 1772976, 17);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ic6 ic6Var = new ic6(5);
            ic6Var.f21446e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ic6Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptLogCardRetryingPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        TranscriptLogCardRetryingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void TranscriptOverflowMenu(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, boolean z, yo0 yo0Var, int i, int i2) {
        int i3;
        Function0<Unit> function05;
        int i4;
        int i5;
        Function0<Unit> function06;
        int i6;
        boolean z2;
        Function0<Unit> function07;
        Function0<Unit> function08;
        Function0<Unit> function09;
        gp0 gp0Var;
        t05 m11860u;
        Function0<Unit> function010;
        boolean z3;
        uy3 uy3Var;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(-1703855283);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var2.m11836h(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function05 = function02;
            i3 |= gp0Var2.m11836h(function05) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= gp0Var2.m11836h(function03) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function06 = function04;
                    i3 |= gp0Var2.m11836h(function06) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        z2 = z;
                        i3 |= gp0Var2.m11834g(z2) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                        if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                            function07 = i7 != 0 ? null : function0;
                            function09 = i8 != 0 ? null : function05;
                            Function0<Unit> function011 = i4 != 0 ? null : function03;
                            if (i5 != 0) {
                                function06 = null;
                            }
                            if (i6 != 0) {
                                z2 = false;
                            }
                            Object m11815Q = gp0Var2.m11815Q();
                            Object obj = xo0.f42596a;
                            if (m11815Q == obj) {
                                m11815Q = AbstractC0302h.m985g(Boolean.FALSE);
                                gp0Var2.m11851o0(m11815Q);
                            }
                            uy3 uy3Var2 = (uy3) m11815Q;
                            Object m11815Q2 = gp0Var2.m11815Q();
                            if (m11815Q2 == obj) {
                                m11815Q2 = AbstractC0302h.m985g(Boolean.FALSE);
                                gp0Var2.m11851o0(m11815Q2);
                            }
                            uy3 uy3Var3 = (uy3) m11815Q2;
                            if (!TranscriptOverflowMenu$lambda$4(uy3Var3) || function06 == null) {
                                function010 = function011;
                                z3 = false;
                                uy3Var = uy3Var3;
                                gp0Var2.m11831e0(-1627862763);
                                gp0Var2.m11854q(false);
                            } else {
                                gp0Var2.m11831e0(-1628725741);
                                Function0<Unit> function012 = function011;
                                fl0 fl0Var = cachedLightColorScheme;
                                k74 k74Var = new k74(3);
                                k74Var.f26757i = uy3Var3;
                                k74Var.f26756e = function06;
                                VarHandle.storeStoreFence();
                                function010 = function012;
                                z3 = false;
                                uy3Var = uy3Var3;
                                dn3.m9563b(fl0Var, null, null, i13.m12497E(212105342, k74Var, gp0Var2), gp0Var2, 3078, 6);
                                gp0Var2.m11854q(false);
                            }
                            qn3 m20769d = x40.m20769d(g26.f18716v, z3);
                            int hashCode = Long.hashCode(gp0Var2.f19555T);
                            gj4 m11844l = gp0Var2.m11844l();
                            av3 m1010d = AbstractC0308b.m1010d(gp0Var2, xu3.f42743d);
                            vo0.f40536a.getClass();
                            Function0 function013 = C0370d.f4407b;
                            gp0Var2.m11839i0();
                            if (gp0Var2.f19554S) {
                                gp0Var2.m11842k(function013);
                            } else {
                                gp0Var2.m11857r0();
                            }
                            ha4.m12129z(gp0Var2, m20769d, C0370d.f4412g);
                            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                            ha4.m12126w(gp0Var2, C0370d.f4416k);
                            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                            Object m11815Q3 = gp0Var2.m11815Q();
                            Object obj2 = m11815Q3;
                            if (m11815Q3 == obj) {
                                q74 q74Var = new q74(13);
                                q74Var.f35274e = uy3Var2;
                                VarHandle.storeStoreFence();
                                gp0Var2.m11851o0(q74Var);
                                obj2 = q74Var;
                            }
                            ra7.m18587c((Function0) obj2, null, false, null, null, ComposableSingletons$TranscriptLogCardKt.INSTANCE.getLambda$71892777$ui(), gp0Var2, 1572870, 62);
                            gp0 gp0Var3 = gp0Var2;
                            fl0 fl0Var2 = cachedLightColorScheme;
                            j10 j10Var = new j10(2);
                            j10Var.f25285e = uy3Var2;
                            j10Var.f25286i = function07;
                            j10Var.f25281A = function09;
                            j10Var.f25288w = z2;
                            function08 = function010;
                            j10Var.f25282B = function08;
                            j10Var.f25283L = function06;
                            j10Var.f25287v = uy3Var;
                            VarHandle.storeStoreFence();
                            dn3.m9563b(fl0Var2, null, null, i13.m12497E(769909683, j10Var, gp0Var3), gp0Var3, 3078, 6);
                            gp0Var3.m11854q(true);
                            gp0Var = gp0Var3;
                        } else {
                            gp0Var2.m11820Y();
                            function07 = function0;
                            function08 = function03;
                            function09 = function05;
                            gp0Var = gp0Var2;
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u != null) {
                            z50 z50Var = new z50(6);
                            z50Var.f44064v = function07;
                            z50Var.f44065w = function09;
                            z50Var.f44062e = function08;
                            z50Var.f44060L = function06;
                            z50Var.f44063i = z2;
                            z50Var.f44058A = i;
                            z50Var.f44059B = i2;
                            VarHandle.storeStoreFence();
                            m11860u.f38135d = z50Var;
                            return;
                        }
                        return;
                    }
                    z2 = z;
                    if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u != null) {
                    }
                }
                function06 = function04;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                z2 = z;
                if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u != null) {
                }
            }
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function06 = function04;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            z2 = z;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u != null) {
            }
        }
        function05 = function02;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function06 = function04;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        z2 = z;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u != null) {
        }
    }

    private static final boolean TranscriptOverflowMenu$lambda$1(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void TranscriptOverflowMenu$lambda$2(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    private static final boolean TranscriptOverflowMenu$lambda$4(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void TranscriptOverflowMenu$lambda$5(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$6(uy3 uy3Var, Function0 function0, yo0 yo0Var, int i) {
        int i2 = 2;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            Object obj = m11815Q;
            if (m11815Q == xo0.f42596a) {
                q74 q74Var = new q74(12);
                q74Var.f35274e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(q74Var);
                obj = q74Var;
            }
            k74 k74Var = new k74(i2);
            k74Var.f26756e = function0;
            k74Var.f26757i = uy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(845629238, k74Var, gp0Var);
            C3554pe c3554pe = new C3554pe(i2);
            c3554pe.f34545e = uy3Var;
            VarHandle.storeStoreFence();
            C0303a m12497E2 = i13.m12497E(-124261260, c3554pe, gp0Var);
            ComposableSingletons$TranscriptLogCardKt composableSingletons$TranscriptLogCardKt = ComposableSingletons$TranscriptLogCardKt.INSTANCE;
            nx3.m17245a((Function0) obj, m12497E, null, m12497E2, null, composableSingletons$TranscriptLogCardKt.m22844getLambda$1094151758$ui(), composableSingletons$TranscriptLogCardKt.m22846getLambda$1579097007$ui(), null, 0L, 0L, 0L, 0L, null, gp0Var, 1772598, 16276);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$6$0$0(uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$5(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r1 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit TranscriptOverflowMenu$lambda$6$1(Function0 function0, uy3 uy3Var, yo0 yo0Var, int i) {
        Object obj;
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean m11832f = gp0Var.m11832f(function0);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            C2468i6 c2468i6 = new C2468i6(i2);
            c2468i6.f21262e = function0;
            c2468i6.f21263i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(c2468i6);
            obj = c2468i6;
            AbstractC0242b.m855i((Function0) obj, null, false, null, null, null, ComposableSingletons$TranscriptLogCardKt.INSTANCE.getLambda$856746969$ui(), gp0Var, WordLimitSheetLaunch.FLAGS, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$6$1$0$0(Function0 function0, uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$5(uy3Var, false);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$6$2(uy3 uy3Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            Object m11815Q = gp0Var.m11815Q();
            Object obj = m11815Q;
            if (m11815Q == xo0.f42596a) {
                q74 q74Var = new q74(14);
                q74Var.f35274e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(q74Var);
                obj = q74Var;
            }
            AbstractC0242b.m855i((Function0) obj, null, false, null, null, null, ComposableSingletons$TranscriptLogCardKt.INSTANCE.m22845getLambda$113143529$ui(), gp0Var, 805306374, 510);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$6$2$0$0(uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$5(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$0$0(uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$2(uy3Var, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1(uy3 uy3Var, Function0 function0, Function0 function02, boolean z, Function0 function03, Function0 function04, uy3 uy3Var2, yo0 yo0Var, int i) {
        int i2 = 1;
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            boolean TranscriptOverflowMenu$lambda$1 = TranscriptOverflowMenu$lambda$1(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            Object obj = m11815Q;
            if (m11815Q == xo0.f42596a) {
                q74 q74Var = new q74(11);
                q74Var.f35274e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(q74Var);
                obj = q74Var;
            }
            av3 m641t = AbstractC0119b.m641t(xu3.f42743d, DimenKt.getTranscriptLogCardMenuMinWidth(), 0.0f, 2);
            long j = wk0.f41513f;
            C3563pn c3563pn = new C3563pn(i2);
            c3563pn.f34792e = function0;
            c3563pn.f34795w = function02;
            c3563pn.f34793i = z;
            c3563pn.f34788A = function03;
            c3563pn.f34789B = function04;
            c3563pn.f34794v = uy3Var;
            c3563pn.f34790L = uy3Var2;
            VarHandle.storeStoreFence();
            AbstractC3715te.m19403a(TranscriptOverflowMenu$lambda$1, (Function0) obj, m641t, 0L, null, null, null, j, 0.0f, i13.m12497E(-318996968, c3563pn, gp0Var), gp0Var, 12582960);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1$0$0(uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$2(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1$1(Function0 function0, Function0 function02, boolean z, Function0 function03, Function0 function04, uy3 uy3Var, uy3 uy3Var2, rl0 rl0Var, yo0 yo0Var, int i) {
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            tf6 tf6Var = xo0.f42596a;
            if (function0 != null) {
                gp0Var.m11831e0(1524005372);
                mf4 m16963r = nf4.m16963r(C1966R.drawable.ic_copy, gp0Var, 0);
                boolean m11832f = gp0Var.m11832f(function0);
                Object m11815Q = gp0Var.m11815Q();
                Object obj = m11815Q;
                if (m11832f || m11815Q == tf6Var) {
                    C2468i6 c2468i6 = new C2468i6(2);
                    c2468i6.f21262e = function0;
                    c2468i6.f21263i = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(c2468i6);
                    obj = c2468i6;
                }
                m22848MenuOptionItemFV1VA1c(null, m16963r, "Copy", (Function0) obj, false, null, gp0Var, 448, 49);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1524326346);
                gp0Var.m11854q(false);
            }
            if (function02 != null) {
                gp0Var.m11831e0(1524401490);
                mf4 m16963r2 = nf4.m16963r(C1966R.drawable.ic_retry, gp0Var, 0);
                boolean z2 = !z;
                boolean m11832f2 = gp0Var.m11832f(function02);
                Object m11815Q2 = gp0Var.m11815Q();
                Object obj2 = m11815Q2;
                if (m11832f2 || m11815Q2 == tf6Var) {
                    C2468i6 c2468i62 = new C2468i6(3);
                    c2468i62.f21262e = function02;
                    c2468i62.f21263i = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(c2468i62);
                    obj2 = c2468i62;
                }
                m22848MenuOptionItemFV1VA1c(null, m16963r2, "Retry", (Function0) obj2, z2, null, gp0Var, 448, 33);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1524749930);
                gp0Var.m11854q(false);
            }
            if (function03 != null) {
                gp0Var.m11831e0(1524804118);
                mf4 m16963r3 = nf4.m16963r(C1966R.drawable.ic_report, gp0Var, 0);
                boolean m11832f3 = gp0Var.m11832f(function03);
                Object m11815Q3 = gp0Var.m11815Q();
                Object obj3 = m11815Q3;
                if (m11832f3 || m11815Q3 == tf6Var) {
                    C2468i6 c2468i63 = new C2468i6(4);
                    c2468i63.f21262e = function03;
                    c2468i63.f21263i = uy3Var;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(c2468i63);
                    obj3 = c2468i63;
                }
                m22848MenuOptionItemFV1VA1c(null, m16963r3, "Report", (Function0) obj3, false, null, gp0Var, 448, 49);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1525130858);
                gp0Var.m11854q(false);
            }
            if (function04 != null) {
                gp0Var.m11831e0(1525209319);
                mf4 m16963r4 = nf4.m16963r(C1966R.drawable.ic_delete, gp0Var, 0);
                boolean z3 = !z;
                long deleteActionColor = ColorKt.getDeleteActionColor();
                Object m11815Q4 = gp0Var.m11815Q();
                Object obj4 = m11815Q4;
                if (m11815Q4 == tf6Var) {
                    qi5 qi5Var = new qi5(12);
                    qi5Var.f35608e = uy3Var;
                    qi5Var.f35609i = uy3Var2;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(qi5Var);
                    obj4 = qi5Var;
                }
                m22848MenuOptionItemFV1VA1c(null, m16963r4, "Delete", (Function0) obj4, z3, wk0.m20549a(deleteActionColor), gp0Var, 3520, 1);
                gp0Var.m11854q(false);
            } else {
                gp0Var.m11831e0(1525629834);
                gp0Var.m11854q(false);
            }
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1$1$0$0(Function0 function0, uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$2(uy3Var, false);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1$1$1$0(Function0 function0, uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$2(uy3Var, false);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1$1$2$0(Function0 function0, uy3 uy3Var) {
        TranscriptOverflowMenu$lambda$2(uy3Var, false);
        function0.invoke();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$7$1$1$3$0(uy3 uy3Var, uy3 uy3Var2) {
        TranscriptOverflowMenu$lambda$2(uy3Var, false);
        TranscriptOverflowMenu$lambda$5(uy3Var2, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptOverflowMenu$lambda$8(Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, int i, int i2, yo0 yo0Var, int i3) {
        TranscriptOverflowMenu(function0, function02, function03, function04, z, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void TranscriptTimestampRow(String str, av3 av3Var, boolean z, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, boolean z2, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        int i4;
        boolean z3;
        int i5;
        Function0<Unit> function05;
        int i6;
        Function0<Unit> function06;
        int i7;
        Function0<Unit> function07;
        int i8;
        int i9;
        int i10;
        int i11;
        Function0<Unit> function08;
        boolean z4;
        t05 m11860u;
        boolean z5;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-794178958);
        if ((i & 6) == 0) {
            i3 = (gp0Var.m11832f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var.m11832f(av3Var2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z3 = z;
                i3 |= gp0Var.m11834g(z3) ? y13.f42929j : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function05 = function0;
                    i3 |= gp0Var.m11836h(function05) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        function06 = function02;
                        i3 |= gp0Var.m11836h(function06) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= 196608;
                        } else if ((196608 & i) == 0) {
                            function07 = function03;
                            i3 |= gp0Var.m11836h(function07) ? 131072 : ETagPayloadStore.CHUNK_CHARS;
                            i8 = i2 & 64;
                            if (i8 == 0) {
                                i3 |= 1572864;
                            } else if ((i & 1572864) == 0) {
                                i3 |= gp0Var.m11836h(function04) ? 1048576 : 524288;
                            }
                            int i13 = i3;
                            i9 = i2 & 128;
                            if (i9 == 0) {
                                i11 = i13 | 12582912;
                                i10 = i9;
                            } else if ((i & 12582912) == 0) {
                                i10 = i9;
                                i11 = i13 | (gp0Var.m11834g(z2) ? 8388608 : 4194304);
                            } else {
                                i10 = i9;
                                i11 = i13;
                            }
                            if (gp0Var.m11817V(i11 & 1, (i11 & 4793491) == 4793490)) {
                                gp0Var.m11820Y();
                                function08 = function04;
                                z4 = z2;
                            } else {
                                if (i12 != 0) {
                                    av3Var2 = xu3.f42743d;
                                }
                                if (i4 != 0) {
                                    z3 = false;
                                }
                                if (i5 != 0) {
                                    function05 = null;
                                }
                                if (i6 != 0) {
                                    function06 = null;
                                }
                                if (i7 != 0) {
                                    function07 = null;
                                }
                                Function0<Unit> function09 = i8 == 0 ? function04 : null;
                                boolean z6 = i10 != 0 ? false : z2;
                                av3 m626e = AbstractC0119b.m626e(av3Var2, 1.0f);
                                n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
                                boolean z7 = z3;
                                int hashCode = Long.hashCode(gp0Var.f19555T);
                                gj4 m11844l = gp0Var.m11844l();
                                av3 m1010d = AbstractC0308b.m1010d(gp0Var, m626e);
                                vo0.f40536a.getClass();
                                Function0 function010 = C0370d.f4407b;
                                gp0Var.m11839i0();
                                Function0<Unit> function011 = function09;
                                if (gp0Var.f19554S) {
                                    gp0Var.m11842k(function010);
                                } else {
                                    gp0Var.m11857r0();
                                }
                                ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
                                ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
                                ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
                                ha4.m12126w(gp0Var, C0370d.f4416k);
                                ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
                                v63 v63Var = new v63(1.0f, true);
                                Object m11815Q = gp0Var.m11815Q();
                                if (m11815Q == xo0.f42596a) {
                                    m11815Q = new wy5(27);
                                    gp0Var.m11851o0(m11815Q);
                                }
                                av3 m16097c = lg5.m16097c(v63Var, false, (Function1) m11815Q);
                                Boolean valueOf = Boolean.valueOf(z7);
                                ef3 ef3Var = new ef3(5);
                                ef3Var.f16953e = str;
                                VarHandle.storeStoreFence();
                                int i14 = i11 >> 6;
                                AbstractC0046a.m389h(valueOf, m16097c, null, "timestampCopied", i13.m12497E(1116232303, ef3Var, gp0Var), gp0Var, (i14 & 14) | 27648, 4);
                                if (function05 == null && function06 == null && function07 == null && function011 == null) {
                                    gp0Var.m11831e0(-1681211148);
                                    gp0Var.m11854q(false);
                                    z5 = z6;
                                } else {
                                    gp0Var.m11831e0(-1681483111);
                                    int i15 = i11 >> 9;
                                    boolean z8 = z6;
                                    TranscriptOverflowMenu(function05, function07, function06, function011, z8, gp0Var, (i15 & 57344) | (i15 & 14) | ((i11 >> 12) & 112) | (i14 & 896) | (i15 & 7168), 0);
                                    z5 = z8;
                                    gp0Var.m11854q(false);
                                }
                                gp0Var.m11854q(true);
                                z3 = z7;
                                function08 = function011;
                                z4 = z5;
                            }
                            m11860u = gp0Var.m11860u();
                            if (m11860u == null) {
                                n10 n10Var = new n10(2);
                                n10Var.f31810B = str;
                                n10Var.f31816e = av3Var2;
                                n10Var.f31817i = z3;
                                n10Var.f31813N = function05;
                                n10Var.f31814O = function06;
                                n10Var.f31811L = function07;
                                n10Var.f31812M = function08;
                                n10Var.f31818v = z4;
                                n10Var.f31819w = i;
                                n10Var.f31809A = i2;
                                VarHandle.storeStoreFence();
                                m11860u.f38135d = n10Var;
                                return;
                            }
                            return;
                        }
                        function07 = function03;
                        i8 = i2 & 64;
                        if (i8 == 0) {
                        }
                        int i132 = i3;
                        i9 = i2 & 128;
                        if (i9 == 0) {
                        }
                        if (gp0Var.m11817V(i11 & 1, (i11 & 4793491) == 4793490)) {
                        }
                        m11860u = gp0Var.m11860u();
                        if (m11860u == null) {
                        }
                    }
                    function06 = function02;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    function07 = function03;
                    i8 = i2 & 64;
                    if (i8 == 0) {
                    }
                    int i1322 = i3;
                    i9 = i2 & 128;
                    if (i9 == 0) {
                    }
                    if (gp0Var.m11817V(i11 & 1, (i11 & 4793491) == 4793490)) {
                    }
                    m11860u = gp0Var.m11860u();
                    if (m11860u == null) {
                    }
                }
                function05 = function0;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                function06 = function02;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                function07 = function03;
                i8 = i2 & 64;
                if (i8 == 0) {
                }
                int i13222 = i3;
                i9 = i2 & 128;
                if (i9 == 0) {
                }
                if (gp0Var.m11817V(i11 & 1, (i11 & 4793491) == 4793490)) {
                }
                m11860u = gp0Var.m11860u();
                if (m11860u == null) {
                }
            }
            z3 = z;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function05 = function0;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function06 = function02;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            function07 = function03;
            i8 = i2 & 64;
            if (i8 == 0) {
            }
            int i132222 = i3;
            i9 = i2 & 128;
            if (i9 == 0) {
            }
            if (gp0Var.m11817V(i11 & 1, (i11 & 4793491) == 4793490)) {
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
            }
        }
        av3Var2 = av3Var;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function05 = function0;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function06 = function02;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        function07 = function03;
        i8 = i2 & 64;
        if (i8 == 0) {
        }
        int i1322222 = i3;
        i9 = i2 & 128;
        if (i9 == 0) {
        }
        if (gp0Var.m11817V(i11 & 1, (i11 & 4793491) == 4793490)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptTimestampRow$lambda$0$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1529i(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptTimestampRow$lambda$0$1(String str, boolean z, yo0 yo0Var, int i) {
        int i2;
        if ((i & 6) == 0) {
            i2 = i | (((gp0) yo0Var).m11834g(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        gp0 gp0Var = (gp0) yo0Var;
        if (!gp0Var.m11817V(i2 & 1, (i2 & 19) != 18)) {
            gp0Var.m11820Y();
        } else if (z) {
            gp0Var.m11831e0(2039789277);
            n95 m16404a = m95.m16404a(AbstractC3839wo.f41609a, g26.f18684R, gp0Var, 48);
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
            ha4.m12129z(gp0Var, m16404a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            qj2.m18301b(nf4.m16963r(C1803R.drawable.ic_check, gp0Var, 0), null, AbstractC0119b.m636o(xu3Var, DimenKt.getTranscriptLogCardCopiedIconSize()), ColorKt.getNeutral500(), gp0Var, 56, 0);
            h76.m12055d("Copied", qa7.m18211U(xu3Var, DpSize.INSTANCE.m22707getExtraSmallD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, c86.m2902a(TypeKt.getTranscriptTimeStyle(), ColorKt.getNeutral500(), 0L, null, null, 0L, 0L, null, 16777214), gp0Var, 6, 0, 131068);
            gp0Var.m11854q(true);
            gp0Var.m11854q(false);
        } else {
            gp0Var.m11831e0(2040433984);
            h76.m12055d(str, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getTranscriptTimeStyle(), gp0Var, 0, 0, 131070);
            gp0Var.m11854q(false);
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptTimestampRow$lambda$1(String str, av3 av3Var, boolean z, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z2, int i, int i2, yo0 yo0Var, int i3) {
        TranscriptTimestampRow(str, av3Var, z, function0, function02, function03, function04, z2, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final String formatTimestamp(long j) {
        ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault());
        String format = Intrinsics.m14858c(atZone.toLocalDate(), LocalDate.now()) ? atZone.format(timeFormatter) : atZone.format(dateTimeFormatter);
        format.getClass();
        return C3328d.m15211r(C3328d.m15211r(format, "AM", "am"), "PM", "pm");
    }
}
