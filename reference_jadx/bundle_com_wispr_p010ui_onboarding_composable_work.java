
// ===== FILE: com/wispr/p010ui/onboarding/composable/work/ComposableSingletons$RolePickerDialogKt.java =====
package com.wispr.p010ui.onboarding.composable.work;

import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.ColorKt;
import com.wispr.p010ui.C1966R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p000.do0;
import p000.gp0;
import p000.nf4;
import p000.qj2;
import p000.xe4;
import p000.yo0;

@Metadata(m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$RolePickerDialogKt {
    public static final ComposableSingletons$RolePickerDialogKt INSTANCE = new ComposableSingletons$RolePickerDialogKt();

    /* renamed from: lambda$-1160569886, reason: not valid java name */
    private static Function2<yo0, Integer, Unit> f45036lambda$1160569886 = new C0303a(false, -1160569886, new do0(19));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1160569886$lambda$0(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            qj2.m18301b(nf4.m16963r(C1966R.drawable.ic_arrow_back, gp0Var, 0), xe4.m20884w(gp0Var, C1966R.string.onboarding_work_answers_back), null, ColorKt.getNeutral900(), gp0Var, 8, 4);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* renamed from: getLambda$-1160569886$ui, reason: not valid java name */
    public final Function2<yo0, Integer, Unit> m22869getLambda$1160569886$ui() {
        return f45036lambda$1160569886;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1.java =====
package com.wispr.p010ui.onboarding.composable.work;

import androidx.compose.runtime.AbstractC0302h;
import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import p000.C3727tq;
import p000.nc1;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.work.OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1", m19201f = "OnboardingAboutYourselfComposable.kt", m19202l = {217}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14581d;

    /* renamed from: e */
    public final /* synthetic */ Function1 f14582e;

    /* renamed from: i */
    public final /* synthetic */ q66 f14583i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1(Function1 function1, q66 q66Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14582e = function1;
        this.f14583i = q66Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1(this.f14582e, this.f14583i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14581d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            nc1 nc1Var = new nc1(2);
            nc1Var.f32206e = this.f14583i;
            VarHandle.storeStoreFence();
            FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 m15471n = FlowKt.m15471n(FlowKt.m15468k(AbstractC0302h.m990l(nc1Var)), 1);
            C3727tq c3727tq = new C3727tq(1);
            c3727tq.f38794e = this.f14582e;
            VarHandle.storeStoreFence();
            this.f14581d = 1;
            if (m15471n.collect(c3727tq, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1.java =====
package com.wispr.p010ui.onboarding.composable.work;

import java.lang.invoke.VarHandle;
import kotlin.AbstractC3244b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import p000.C3821w6;
import p000.l61;
import p000.nv0;
import p000.q66;
import p000.ra0;
import p000.sz0;

@Metadata(m14735d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14736d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14737k = 3, m14738mv = {2, 4, 0}, m14740xi = 1328)
@sz0(m19200c = "com.wispr.ui.onboarding.composable.work.OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1", m19201f = "OnboardingAboutYourselfComposable.kt", m19202l = {220}, m19203m = "invokeSuspend", m19204v = 2)
/* loaded from: classes3.dex */
public final class OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1 extends SuspendLambda implements Function2<CoroutineScope, nv0<? super Unit>, Object> {

    /* renamed from: d */
    public int f14584d;

    /* renamed from: e */
    public final /* synthetic */ StateFlow f14585e;

    /* renamed from: i */
    public final /* synthetic */ q66 f14586i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1(StateFlow stateFlow, q66 q66Var, nv0 nv0Var) {
        super(2, nv0Var);
        this.f14585e = stateFlow;
        this.f14586i = q66Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final nv0 create(Object obj, nv0 nv0Var) {
        return new OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1(this.f14585e, this.f14586i, nv0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1) create((CoroutineScope) obj, (nv0) obj2)).invokeSuspend(Unit.f27308a);
        return CoroutineSingletons.f27361d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f27361d;
        int i = this.f14584d;
        if (i == 0) {
            AbstractC3244b.m14748b(obj);
            C3821w6 c3821w6 = new C3821w6(9);
            c3821w6.f41010e = this.f14586i;
            VarHandle.storeStoreFence();
            this.f14584d = 1;
            if (this.f14585e.collect(c3821w6, this) == coroutineSingletons) {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/OnboardingAboutYourselfComposableKt.java =====
package com.wispr.p010ui.onboarding.composable.work;

import androidx.compose.animation.AbstractC0046a;
import androidx.compose.animation.AbstractC0067i;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.data.onboarding.OnboardingAnswerKeys;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.SelectableComponentsKt;
import com.wispr.design.components.SelectionFieldComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.design.preview.FlowScreenPreviews;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.onboarding.work.AboutYourselfUiState;
import com.wispr.p010ui.onboarding.work.OnboardingRole;
import com.wispr.p010ui.onboarding.work.OnboardingRoleType;
import com.wispr.p010ui.onboarding.work.WorkAnswersSubmission;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.AbstractC3839wo;
import p000.C2429h4;
import p000.C3186j6;
import p000.C3198ji;
import p000.C3504oa;
import p000.C3793vf;
import p000.InterfaceC3511oh;
import p000.av3;
import p000.b22;
import p000.bm1;
import p000.c86;
import p000.d04;
import p000.e34;
import p000.ec4;
import p000.f20;
import p000.g26;
import p000.g74;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.lp1;
import p000.o44;
import p000.ol0;
import p000.p02;
import p000.q66;
import p000.qa7;
import p000.ql0;
import p000.rl0;
import p000.t05;
import p000.tf6;
import p000.tj1;
import p000.uc0;
import p000.uy3;
import p000.vo0;
import p000.w70;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u007f\u0010\u0010\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010&\u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010(\u001a\u00020\u0007H\u0003¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020\u0007H\u0003¢\u0006\u0004\b*\u0010)\u001a\u000f\u0010+\u001a\u00020\u0007H\u0003¢\u0006\u0004\b+\u0010)\u001a\u000f\u0010,\u001a\u00020\u0007H\u0003¢\u0006\u0004\b,\u0010)\u001a\u000f\u0010-\u001a\u00020\u0007H\u0003¢\u0006\u0004\b-\u0010)\u001a\u000f\u0010.\u001a\u00020\u0007H\u0003¢\u0006\u0004\b.\u0010)\u001a\u000f\u0010/\u001a\u00020\u0007H\u0003¢\u0006\u0004\b/\u0010)\u001a\u000f\u00100\u001a\u00020\u0007H\u0003¢\u0006\u0004\b0\u0010)\u001a\u000f\u00101\u001a\u00020\u0007H\u0003¢\u0006\u0004\b1\u0010)\u001a\u000f\u00102\u001a\u00020\u0007H\u0003¢\u0006\u0004\b2\u0010)\"\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u0006:²\u0006\f\u0010\u0012\u001a\u00020\u00018\nX\u008a\u0084\u0002²\u0006\u000e\u00107\u001a\u0002068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u0002068\n@\nX\u008a\u008e\u0002²\u0006\f\u00109\u001a\u0002068\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/ui/onboarding/work/AboutYourselfUiState;", "stateFlow", "", "otherRoleTextFlow", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/work/OnboardingRole;", "", "onRoleSelected", "Lcom/wispr/ui/onboarding/work/OnboardingRoleType;", "onRoleTypeSelected", "onOtherRoleTextChanged", "Lkotlin/Function0;", "onNextClick", "Lav3;", "modifier", "OnboardingAboutYourselfComposable", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "state", "Lq66;", "otherRoleState", "onOpenRolePicker", "onOpenRoleTypeSheet", "AboutYourselfFields", "(Lcom/wispr/ui/onboarding/work/AboutYourselfUiState;Lq66;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "selectedRoleType", "RoleTypeOptions", "(Lcom/wispr/ui/onboarding/work/OnboardingRoleType;Lkotlin/jvm/functions/Function1;Lyo0;I)V", "fieldState", "textFlow", "onTextChanged", "OtherRoleTextSync", "(Lq66;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lyo0;I)V", OnboardingAnswerKeys.ROLE, "roleType", "otherText", "Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "submission", "AboutYourselfPreview", "(Lcom/wispr/ui/onboarding/work/OnboardingRole;Lcom/wispr/ui/onboarding/work/OnboardingRoleType;Ljava/lang/String;Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;Lyo0;II)V", "AboutYourselfEmptyPreview", "(Lyo0;I)V", "AboutYourselfNoRoleTypePreview", "AboutYourselfRoleTypeEmptyPreview", "AboutYourselfRoleTypeSelectedPreview", "AboutYourselfOtherEmptyPreview", "AboutYourselfOtherFilledPreview", "AboutYourselfSaveFailedPreview", "AboutYourselfSubmittingPreview", "RoleTypeOptionsPreview", "RoleTypeOptionsEmptyPreview", "Lc86;", "fieldLabelStyle", "Lc86;", "", "showRolePicker", "showRoleTypeSheet", "canSubmit", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingAboutYourselfComposableKt {
    private static final c86 fieldLabelStyle = c86.m2902a(TypeKt.getDefaultTextStyle(), ColorKt.getNeutral800(), 0, b22.f7394N, null, 0, 0, null, 16777210);

    @FlowScreenPreviews
    private static final void AboutYourselfEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1070330986);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(null, null, null, null, gp0Var, 0, 15);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(17);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void AboutYourselfFields(AboutYourselfUiState aboutYourselfUiState, q66 q66Var, Function0<Unit> function0, Function0<Unit> function02, yo0 yo0Var, int i) {
        int i2;
        String m20884w;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-861820813);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(aboutYourselfUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11832f(q66Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function0) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function02) ? 2048 : 1024;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(AbstractC0119b.m626e(xu3.f42743d, 1.0f));
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18211U = qa7.m18211U(maxWidth360dp, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 0.0f, 13);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(dpSize.m22710getLargeD9Ej5fM()), g26.f18686T, gp0Var, 0);
            int hashCode = Long.hashCode(gp0Var.f19555T);
            gj4 m11844l = gp0Var.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(gp0Var, m18211U);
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
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.onboarding_role_change);
            String m20884w3 = xe4.m20884w(gp0Var, C1966R.string.onboarding_role_label);
            OnboardingRole role = aboutYourselfUiState.getRole();
            if (role == null) {
                gp0Var.m11831e0(609622273);
                gp0Var.m11854q(false);
                m20884w = null;
            } else {
                gp0Var.m11831e0(609622274);
                m20884w = xe4.m20884w(gp0Var, role.getLabelRes());
                gp0Var.m11854q(false);
            }
            SelectionFieldComponentsKt.SelectionField(m20884w3, m20884w, xe4.m20884w(gp0Var, C1966R.string.onboarding_role_placeholder), m20884w2, function0, null, gp0Var, (i2 << 6) & 57344, 32);
            boolean z = aboutYourselfUiState.getRole() == OnboardingRole.OTHER;
            bm1 m298a = AbstractC0067i.m437d(null, 3).m298a(AbstractC0067i.m436c(15));
            lp1 m16149a = AbstractC0067i.m438e(null, 3).m16149a(AbstractC0067i.m442i(15));
            uc0 uc0Var = new uc0(11);
            uc0Var.f39393e = q66Var;
            VarHandle.storeStoreFence();
            C0303a m12497E = i13.m12497E(922162149, uc0Var, gp0Var);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f2043a;
            AbstractC0046a.m385d(columnScopeInstance, z, null, m298a, m16149a, null, m12497E, gp0Var, 1600518, 18);
            boolean showsRoleType = aboutYourselfUiState.getShowsRoleType();
            bm1 m298a2 = AbstractC0067i.m437d(null, 3).m298a(AbstractC0067i.m436c(15));
            lp1 m16149a2 = AbstractC0067i.m438e(null, 3).m16149a(AbstractC0067i.m442i(15));
            f20 f20Var = new f20(i3);
            f20Var.f17641i = aboutYourselfUiState;
            f20Var.f17640e = m20884w2;
            f20Var.f17642v = function02;
            VarHandle.storeStoreFence();
            AbstractC0046a.m385d(columnScopeInstance, showsRoleType, null, m298a2, m16149a2, null, i13.m12497E(1820189582, f20Var, gp0Var), gp0Var, 1600518, 18);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(8);
            c3504oa.f33177w = aboutYourselfUiState;
            c3504oa.f33172A = q66Var;
            c3504oa.f33176v = function0;
            c3504oa.f33174e = function02;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfFields$lambda$0$1(q66 q66Var, InterfaceC3511oh interfaceC3511oh, yo0 yo0Var, int i) {
        interfaceC3511oh.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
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
            String m20884w = xe4.m20884w(gp0Var, C1966R.string.onboarding_other_role_label);
            h76.m12055d(m20884w, null, 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, fieldLabelStyle, gp0Var, 0, 12582912, 131070);
            SelectableComponentsKt.AttributionInputSelector(q66Var, m20884w, xe4.m20884w(gp0Var, C1966R.string.onboarding_other_role_placeholder), null, OtherRoleInputTransformation.INSTANCE, gp0Var, 24576, 8);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfFields$lambda$0$2(AboutYourselfUiState aboutYourselfUiState, String str, Function0 function0, InterfaceC3511oh interfaceC3511oh, yo0 yo0Var, int i) {
        String m20884w;
        interfaceC3511oh.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            String m20884w2 = xe4.m20884w(gp0Var, C1966R.string.onboarding_role_type_label);
            OnboardingRoleType roleType = aboutYourselfUiState.getRoleType();
            if (roleType == null) {
                gp0Var.m11831e0(1305872272);
                gp0Var.m11854q(false);
                m20884w = null;
            } else {
                gp0Var.m11831e0(1305872273);
                m20884w = xe4.m20884w(gp0Var, roleType.getLabelRes());
                gp0Var.m11854q(false);
            }
            SelectionFieldComponentsKt.SelectionField(m20884w2, m20884w, xe4.m20884w(gp0Var, C1966R.string.onboarding_role_type_placeholder), str, function0, null, gp0Var, 0, 32);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfFields$lambda$1(AboutYourselfUiState aboutYourselfUiState, q66 q66Var, Function0 function0, Function0 function02, int i, yo0 yo0Var, int i2) {
        AboutYourselfFields(aboutYourselfUiState, q66Var, function0, function02, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfNoRoleTypePreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(870451850);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.CONSULTANT, null, null, null, gp0Var, 6, 14);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(14);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfNoRoleTypePreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfNoRoleTypePreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfOtherEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1836379294);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.OTHER, null, null, null, gp0Var, 6, 14);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(11);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfOtherEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfOtherEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfOtherFilledPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1586776197);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.OTHER, null, "Architect", null, gp0Var, 390, 10);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(10);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfOtherFilledPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfOtherFilledPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void AboutYourselfPreview(OnboardingRole onboardingRole, OnboardingRoleType onboardingRoleType, String str, WorkAnswersSubmission workAnswersSubmission, yo0 yo0Var, int i, int i2) {
        int i3;
        Object obj;
        int i4;
        OnboardingRole onboardingRole2;
        OnboardingRoleType onboardingRoleType2;
        WorkAnswersSubmission workAnswersSubmission2;
        t05 m11860u;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1105680736);
        int i5 = i2 & 1;
        int i6 = 2;
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(onboardingRole == null ? -1 : onboardingRole.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11828d(onboardingRoleType == null ? -1 : onboardingRoleType.ordinal()) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            obj = str;
            i3 |= gp0Var.m11832f(obj) ? y13.f42929j : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= gp0Var.m11828d(workAnswersSubmission != null ? workAnswersSubmission.ordinal() : -1) ? 2048 : 1024;
            }
            int i9 = 0;
            int i10 = 1;
            if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0Var.m11820Y();
                onboardingRole2 = onboardingRole;
                onboardingRoleType2 = onboardingRoleType;
                workAnswersSubmission2 = workAnswersSubmission;
            } else {
                onboardingRole2 = i5 != 0 ? null : onboardingRole;
                onboardingRoleType2 = i7 != 0 ? null : onboardingRoleType;
                Object obj2 = i8 != 0 ? "" : obj;
                WorkAnswersSubmission workAnswersSubmission3 = i4 != 0 ? WorkAnswersSubmission.Idle : workAnswersSubmission;
                Object m11815Q = gp0Var.m11815Q();
                Object obj3 = xo0.f42596a;
                if (m11815Q == obj3) {
                    m11815Q = StateFlowKt.m15518a(new AboutYourselfUiState(OnboardingRole.getEntries(), onboardingRole2, onboardingRoleType2, workAnswersSubmission3));
                    gp0Var.m11851o0(m11815Q);
                }
                MutableStateFlow mutableStateFlow = (MutableStateFlow) m11815Q;
                Object m11815Q2 = gp0Var.m11815Q();
                if (m11815Q2 == obj3) {
                    m11815Q2 = StateFlowKt.m15518a(obj2);
                    gp0Var.m11851o0(m11815Q2);
                }
                MutableStateFlow mutableStateFlow2 = (MutableStateFlow) m11815Q2;
                FillElement fillElement = AbstractC0119b.f2069c;
                boolean m11836h = gp0Var.m11836h(mutableStateFlow);
                Object m11815Q3 = gp0Var.m11815Q();
                Object obj4 = m11815Q3;
                if (m11836h || m11815Q3 == obj3) {
                    g74 g74Var = new g74(i9);
                    g74Var.f18849e = mutableStateFlow;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(g74Var);
                    obj4 = g74Var;
                }
                Function1 function1 = (Function1) obj4;
                boolean m11836h2 = gp0Var.m11836h(mutableStateFlow);
                Object m11815Q4 = gp0Var.m11815Q();
                Object obj5 = m11815Q4;
                if (m11836h2 || m11815Q4 == obj3) {
                    g74 g74Var2 = new g74(i10);
                    g74Var2.f18849e = mutableStateFlow;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(g74Var2);
                    obj5 = g74Var2;
                }
                Function1 function12 = (Function1) obj5;
                boolean m11836h3 = gp0Var.m11836h(mutableStateFlow2);
                Object m11815Q5 = gp0Var.m11815Q();
                Object obj6 = m11815Q5;
                if (m11836h3 || m11815Q5 == obj3) {
                    g74 g74Var3 = new g74(i6);
                    g74Var3.f18849e = mutableStateFlow2;
                    VarHandle.storeStoreFence();
                    gp0Var.m11851o0(g74Var3);
                    obj6 = g74Var3;
                }
                Function1 function13 = (Function1) obj6;
                Object m11815Q6 = gp0Var.m11815Q();
                if (m11815Q6 == obj3) {
                    m11815Q6 = new e34(7);
                    gp0Var.m11851o0(m11815Q6);
                }
                workAnswersSubmission2 = workAnswersSubmission3;
                OnboardingAboutYourselfComposable(mutableStateFlow, mutableStateFlow2, function1, function12, function13, (Function0) m11815Q6, fillElement, gp0Var, 1769472, 0);
                obj = obj2;
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2429h4 c2429h4 = new C2429h4(8);
                c2429h4.f20123v = onboardingRole2;
                c2429h4.f20124w = onboardingRoleType2;
                c2429h4.f20118A = obj;
                c2429h4.f20119B = workAnswersSubmission2;
                c2429h4.f20121e = i;
                c2429h4.f20122i = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2429h4;
                return;
            }
            return;
        }
        obj = str;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        int i92 = 0;
        int i102 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfPreview$lambda$2$0(MutableStateFlow mutableStateFlow, OnboardingRole onboardingRole) {
        onboardingRole.getClass();
        mutableStateFlow.setValue(AboutYourselfUiState.copy$default((AboutYourselfUiState) mutableStateFlow.getValue(), null, onboardingRole, null, null, 9, null));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfPreview$lambda$3$0(MutableStateFlow mutableStateFlow, OnboardingRoleType onboardingRoleType) {
        onboardingRoleType.getClass();
        mutableStateFlow.setValue(AboutYourselfUiState.copy$default((AboutYourselfUiState) mutableStateFlow.getValue(), null, null, onboardingRoleType, null, 11, null));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfPreview$lambda$4$0(MutableStateFlow mutableStateFlow, String str) {
        str.getClass();
        mutableStateFlow.setValue(str);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfPreview$lambda$6(OnboardingRole onboardingRole, OnboardingRoleType onboardingRoleType, String str, WorkAnswersSubmission workAnswersSubmission, int i, int i2, yo0 yo0Var, int i3) {
        AboutYourselfPreview(onboardingRole, onboardingRoleType, str, workAnswersSubmission, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfRoleTypeEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1091822426);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.DEVELOPER, null, null, null, gp0Var, 6, 14);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(13);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfRoleTypeEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfRoleTypeEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfRoleTypeSelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-83139344);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.DEVELOPER, OnboardingRoleType.MANAGER, null, null, gp0Var, 54, 12);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(18);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfRoleTypeSelectedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfRoleTypeSelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfSaveFailedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(855849857);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.DEVELOPER, OnboardingRoleType.MANAGER, null, WorkAnswersSubmission.Failed, gp0Var, 3126, 4);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(16);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfSaveFailedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfSaveFailedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void AboutYourselfSubmittingPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1753709845);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            AboutYourselfPreview(OnboardingRole.STUDENT, null, null, WorkAnswersSubmission.Submitting, gp0Var, 3078, 6);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(15);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutYourselfSubmittingPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        AboutYourselfSubmittingPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void OnboardingAboutYourselfComposable(kotlinx.coroutines.flow.StateFlow<com.wispr.p010ui.onboarding.work.AboutYourselfUiState> r32, kotlinx.coroutines.flow.StateFlow<java.lang.String> r33, kotlin.jvm.functions.Function1<? super com.wispr.p010ui.onboarding.work.OnboardingRole, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super com.wispr.p010ui.onboarding.work.OnboardingRoleType, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, p000.av3 r38, p000.yo0 r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wispr.p010ui.onboarding.composable.work.OnboardingAboutYourselfComposableKt.OnboardingAboutYourselfComposable(kotlinx.coroutines.flow.StateFlow, kotlinx.coroutines.flow.StateFlow, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, av3, yo0, int, int):void");
    }

    private static final AboutYourselfUiState OnboardingAboutYourselfComposable$lambda$0(zt5 zt5Var) {
        return (AboutYourselfUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 OnboardingAboutYourselfComposable$lambda$1$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$10(Function0 function0, zt5 zt5Var, zt5 zt5Var2, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            WorkAnswersNextButtonKt.WorkAnswersNextButton(OnboardingAboutYourselfComposable$lambda$8(zt5Var), OnboardingAboutYourselfComposable$lambda$0(zt5Var2).getSubmission(), function0, null, gp0Var, 0, 8);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$11$0(Function1 function1, uy3 uy3Var, OnboardingRole onboardingRole) {
        onboardingRole.getClass();
        function1.invoke(onboardingRole);
        OnboardingAboutYourselfComposable$lambda$3(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$12$0(uy3 uy3Var) {
        OnboardingAboutYourselfComposable$lambda$3(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$13$0(uy3 uy3Var) {
        OnboardingAboutYourselfComposable$lambda$6(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r8 == p000.xo0.f42596a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit OnboardingAboutYourselfComposable$lambda$14(Function1 function1, uy3 uy3Var, zt5 zt5Var, rl0 rl0Var, yo0 yo0Var, int i) {
        Object obj;
        rl0Var.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 17) != 16)) {
            OnboardingRoleType roleType = OnboardingAboutYourselfComposable$lambda$0(zt5Var).getRoleType();
            boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11832f(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            if (!m11832f) {
                obj = m11815Q;
            }
            w70 w70Var = new w70(2);
            w70Var.f41036e = function1;
            w70Var.f41037i = uy3Var;
            VarHandle.storeStoreFence();
            gp0Var.m11851o0(w70Var);
            obj = w70Var;
            RoleTypeOptions(roleType, (Function1) obj, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$14$0$0(Function1 function1, uy3 uy3Var, OnboardingRoleType onboardingRoleType) {
        onboardingRoleType.getClass();
        function1.invoke(onboardingRoleType);
        OnboardingAboutYourselfComposable$lambda$6(uy3Var, false);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$15(StateFlow stateFlow, StateFlow stateFlow2, Function1 function1, Function1 function12, Function1 function13, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingAboutYourselfComposable(stateFlow, stateFlow2, function1, function12, function13, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    private static final boolean OnboardingAboutYourselfComposable$lambda$2(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void OnboardingAboutYourselfComposable$lambda$3(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uy3 OnboardingAboutYourselfComposable$lambda$4$0() {
        return AbstractC0302h.m985g(Boolean.FALSE);
    }

    private static final boolean OnboardingAboutYourselfComposable$lambda$5(uy3 uy3Var) {
        return ((Boolean) uy3Var.getValue()).booleanValue();
    }

    private static final void OnboardingAboutYourselfComposable$lambda$6(uy3 uy3Var, boolean z) {
        uy3Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OnboardingAboutYourselfComposable$lambda$7$0(q66 q66Var, zt5 zt5Var) {
        return OnboardingAboutYourselfComposable$lambda$0(zt5Var).canSubmit(OnboardingAboutYourselfComposable$lambda$0(zt5Var).getRole() == OnboardingRole.OTHER ? q66Var.m18146c().f29821i.toString() : "");
    }

    private static final boolean OnboardingAboutYourselfComposable$lambda$8(zt5 zt5Var) {
        return ((Boolean) zt5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$9(q66 q66Var, uy3 uy3Var, uy3 uy3Var2, zt5 zt5Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            AboutYourselfUiState OnboardingAboutYourselfComposable$lambda$0 = OnboardingAboutYourselfComposable$lambda$0(zt5Var);
            boolean m11832f = gp0Var.m11832f(uy3Var);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                C3186j6 c3186j6 = new C3186j6(28);
                c3186j6.f25429e = uy3Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3186j6);
                obj = c3186j6;
            }
            Function0 function0 = (Function0) obj;
            boolean m11832f2 = gp0Var.m11832f(uy3Var2);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11832f2 || m11815Q2 == tf6Var) {
                C3186j6 c3186j62 = new C3186j6(29);
                c3186j62.f25429e = uy3Var2;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3186j62);
                obj2 = c3186j62;
            }
            AboutYourselfFields(OnboardingAboutYourselfComposable$lambda$0, q66Var, function0, (Function0) obj2, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$9$0$0(uy3 uy3Var) {
        OnboardingAboutYourselfComposable$lambda$3(uy3Var, true);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingAboutYourselfComposable$lambda$9$1$0(uy3 uy3Var) {
        OnboardingAboutYourselfComposable$lambda$6(uy3Var, true);
        return Unit.f27308a;
    }

    private static final void OtherRoleTextSync(q66 q66Var, StateFlow<String> stateFlow, Function1<? super String, Unit> function1, yo0 yo0Var, int i) {
        int i2;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1721166387);
        if ((i & 6) == 0) {
            i2 = (gp0Var.m11832f(q66Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? gp0Var.m11832f(stateFlow) : gp0Var.m11836h(stateFlow) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function1) ? 256 : 128;
        }
        if (gp0Var.m11817V(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean z = ((i2 & 896) == 256) | (i3 == 4);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (z || m11815Q == tf6Var) {
                m11815Q = new OnboardingAboutYourselfComposableKt$OtherRoleTextSync$1$1(function1, q66Var, null);
                gp0Var.m11851o0(m11815Q);
            }
            tj1.m19490d(gp0Var, q66Var, (Function2) m11815Q);
            boolean z2 = ((i2 & 112) == 32 || ((i2 & 64) != 0 && gp0Var.m11836h(stateFlow))) | (i3 == 4);
            Object m11815Q2 = gp0Var.m11815Q();
            if (z2 || m11815Q2 == tf6Var) {
                m11815Q2 = new OnboardingAboutYourselfComposableKt$OtherRoleTextSync$2$1(stateFlow, q66Var, null);
                gp0Var.m11851o0(m11815Q2);
            }
            tj1.m19492f(q66Var, stateFlow, (Function2) m11815Q2, gp0Var);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3793vf c3793vf = new C3793vf(15);
            c3793vf.f40340v = q66Var;
            c3793vf.f40341w = stateFlow;
            c3793vf.f40338e = function1;
            c3793vf.f40339i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3793vf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtherRoleTextSync$lambda$2(q66 q66Var, StateFlow stateFlow, Function1 function1, int i, yo0 yo0Var, int i2) {
        OtherRoleTextSync(q66Var, stateFlow, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [gp0, yo0] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, p02] */
    /* JADX WARN: Type inference failed for: r9v5 */
    private static final void RoleTypeOptions(OnboardingRoleType onboardingRoleType, Function1<? super OnboardingRoleType, Unit> function1, yo0 yo0Var, int i) {
        ?? r8 = (gp0) yo0Var;
        r8.m11835g0(293372825);
        int i2 = (i & 6) == 0 ? (r8.m11828d(onboardingRoleType == null ? -1 : onboardingRoleType.ordinal()) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= r8.m11836h(function1) ? 32 : 16;
        }
        int i3 = i2;
        if (r8.m11817V(i3 & 1, (i3 & 19) != 18)) {
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22715getSmallD9Ej5fM()), g26.f18686T, r8, 0);
            int hashCode = Long.hashCode(r8.f19555T);
            gj4 m11844l = r8.m11844l();
            xu3 xu3Var = xu3.f42743d;
            av3 m1010d = AbstractC0308b.m1010d(r8, xu3Var);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            r8.m11839i0();
            if (r8.f19554S) {
                r8.m11842k(function0);
            } else {
                r8.m11857r0();
            }
            ha4.m12129z(r8, m17638a, C0370d.f4412g);
            ha4.m12129z(r8, m11844l, C0370d.f4411f);
            ha4.m12122s(r8, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(r8, C0370d.f4416k);
            ha4.m12129z(r8, m1010d, C0370d.f4409d);
            r8.m11831e0(-1058872926);
            for (OnboardingRoleType onboardingRoleType2 : OnboardingRoleType.getEntries()) {
                av3 m626e = AbstractC0119b.m626e(xu3Var, 1.0f);
                String m20884w = xe4.m20884w(r8, onboardingRoleType2.getLabelRes());
                boolean z = onboardingRoleType2 == onboardingRoleType;
                boolean m11828d = ((i3 & 112) == 32) | r8.m11828d(onboardingRoleType2.ordinal());
                Function0 m11815Q = r8.m11815Q();
                if (m11828d || m11815Q == xo0.f42596a) {
                    m11815Q = new p02(20);
                    m11815Q.f34144e = function1;
                    m11815Q.f34145i = onboardingRoleType2;
                    VarHandle.storeStoreFence();
                    r8.m11851o0(m11815Q);
                }
                SelectableComponentsKt.AttributionSelector(m626e, m20884w, z, null, m11815Q, r8, 6, 8);
            }
            r8.m11854q(false);
            r8.m11854q(true);
        } else {
            r8.m11820Y();
        }
        t05 m11860u = r8.m11860u();
        if (m11860u != null) {
            C3198ji c3198ji = new C3198ji(13);
            c3198ji.f25784i = onboardingRoleType;
            c3198ji.f25785v = function1;
            c3198ji.f25783e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3198ji;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoleTypeOptions$lambda$0$0$0$0(Function1 function1, OnboardingRoleType onboardingRoleType) {
        function1.invoke(onboardingRoleType);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoleTypeOptions$lambda$1(OnboardingRoleType onboardingRoleType, Function1 function1, int i, yo0 yo0Var, int i2) {
        RoleTypeOptions(onboardingRoleType, function1, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void RoleTypeOptionsEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1496882964);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 m18207Q = qa7.m18207Q(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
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
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(5);
                gp0Var.m11851o0(m11815Q);
            }
            RoleTypeOptions(null, (Function1) m11815Q, gp0Var, 54);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(9);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoleTypeOptionsEmptyPreview$lambda$0$0$0(OnboardingRoleType onboardingRoleType) {
        onboardingRoleType.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoleTypeOptionsEmptyPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        RoleTypeOptionsEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void RoleTypeOptionsPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1048409785);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            av3 m18207Q = qa7.m18207Q(xu3.f42743d, DpSize.INSTANCE.m22712getMediumD9Ej5fM());
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var, 0);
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
            ha4.m12129z(gp0Var, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var, C0370d.f4416k);
            ha4.m12129z(gp0Var, m1010d, C0370d.f4409d);
            OnboardingRoleType onboardingRoleType = OnboardingRoleType.MANAGER;
            Object m11815Q = gp0Var.m11815Q();
            if (m11815Q == xo0.f42596a) {
                m11815Q = new d04(6);
                gp0Var.m11851o0(m11815Q);
            }
            RoleTypeOptions(onboardingRoleType, (Function1) m11815Q, gp0Var, 54);
            gp0Var.m11854q(true);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            o44 o44Var = new o44(12);
            o44Var.f32972e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = o44Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoleTypeOptionsPreview$lambda$0$0$0(OnboardingRoleType onboardingRoleType) {
        onboardingRoleType.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoleTypeOptionsPreview$lambda$1(int i, yo0 yo0Var, int i2) {
        RoleTypeOptionsPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/OnboardingWorkEnvironmentComposableKt.java =====
package com.wispr.p010ui.onboarding.composable.work;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.runtime.internal.C0303a;
import androidx.lifecycle.compose.AbstractC0498a;
import com.wispr.design.DpSize;
import com.wispr.design.components.SelectionFieldComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.design.preview.FlowScreenPreviews;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.onboarding.composable.OnboardingStepComposableKt;
import com.wispr.p010ui.onboarding.work.WorkAnswersSubmission;
import com.wispr.p010ui.onboarding.work.WorkEnvironment;
import com.wispr.p010ui.onboarding.work.WorkEnvironmentUiState;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p000.AbstractC3839wo;
import p000.C2429h4;
import p000.C2443hi;
import p000.C3224k6;
import p000.C3460n5;
import p000.a84;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.g74;
import p000.gj4;
import p000.gp0;
import p000.ha4;
import p000.i13;
import p000.k74;
import p000.k84;
import p000.l74;
import p000.nf4;
import p000.ol0;
import p000.p02;
import p000.qa7;
import p000.ql0;
import p000.t05;
import p000.uy3;
import p000.vo0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;
import p000.zt5;

@Metadata(m14735d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aI\u0010\u000b\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u000f\u0010\u0016\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0016\u0010\u0013\u001a\u000f\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0019²\u0006\f\u0010\u0018\u001a\u00020\u00018\nX\u008a\u0084\u0002"}, m14736d2 = {"Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wispr/ui/onboarding/work/WorkEnvironmentUiState;", "stateFlow", "Lkotlin/Function1;", "Lcom/wispr/ui/onboarding/work/WorkEnvironment;", "", "onEnvironmentSelected", "Lkotlin/Function0;", "onNextClick", "Lav3;", "modifier", "OnboardingWorkEnvironmentComposable", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "selection", "Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "submission", "WorkEnvironmentPreview", "(Lcom/wispr/ui/onboarding/work/WorkEnvironment;Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;Lyo0;II)V", "WorkEnvironmentEmptyPreview", "(Lyo0;I)V", "WorkEnvironmentNoPreview", "WorkEnvironmentSometimesPreview", "WorkEnvironmentYesPreview", "WorkEnvironmentSaveFailedPreview", "state", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OnboardingWorkEnvironmentComposableKt {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OnboardingWorkEnvironmentComposable(StateFlow<WorkEnvironmentUiState> stateFlow, Function1<? super WorkEnvironment, Unit> function1, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        gp0 gp0Var;
        av3 av3Var3;
        t05 m11860u;
        stateFlow.getClass();
        function1.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(146106038);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? gp0Var2.m11832f(stateFlow) : gp0Var2.m11836h(stateFlow) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? 2048 : 1024;
            int i5 = 1;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0Var = gp0Var2;
                gp0Var.m11820Y();
                av3Var3 = av3Var2;
            } else {
                av3 av3Var4 = i4 != 0 ? xu3.f42743d : av3Var2;
                uy3 m1665b = AbstractC0498a.m1665b(stateFlow, gp0Var2, i3 & 14);
                int i6 = i3;
                C2443hi c2443hi = new C2443hi(xe4.m20884w(gp0Var2, C1966R.string.onboarding_work_environment_title));
                av3 av3Var5 = av3Var4;
                C2443hi c2443hi2 = new C2443hi(xe4.m20884w(gp0Var2, C1966R.string.onboarding_work_environment_subtitle));
                C3224k6 c3224k6 = new C3224k6(23);
                c3224k6.f26696e = function1;
                c3224k6.f26697i = m1665b;
                VarHandle.storeStoreFence();
                C0303a m12497E = i13.m12497E(-1235061057, c3224k6, gp0Var2);
                k74 k74Var = new k74(i5);
                k74Var.f26756e = function0;
                k74Var.f26757i = m1665b;
                VarHandle.storeStoreFence();
                gp0Var = gp0Var2;
                av3Var3 = av3Var5;
                OnboardingStepComposableKt.m22866OnboardingStepComposablekHXz5GE(av3Var3, c2443hi, c2443hi2, null, false, null, null, false, m12497E, null, i13.m12497E(-1079855026, k74Var, gp0Var2), gp0Var, ((i6 >> 9) & 14) | 100663296, 6, 760);
            }
            m11860u = gp0Var.m11860u();
            if (m11860u == null) {
                C2429h4 c2429h4 = new C2429h4(10);
                c2429h4.f20123v = stateFlow;
                c2429h4.f20118A = function1;
                c2429h4.f20124w = function0;
                c2429h4.f20119B = av3Var3;
                c2429h4.f20121e = i;
                c2429h4.f20122i = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2429h4;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        int i52 = 1;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var.m11860u();
        if (m11860u == null) {
        }
    }

    private static final WorkEnvironmentUiState OnboardingWorkEnvironmentComposable$lambda$0(zt5 zt5Var) {
        return (WorkEnvironmentUiState) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, p02] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v1, types: [gp0, yo0] */
    public static final Unit OnboardingWorkEnvironmentComposable$lambda$1(Function1 function1, zt5 zt5Var, yo0 yo0Var, int i) {
        ?? r11 = (gp0) yo0Var;
        if (r11.m11817V(i & 1, (i & 3) != 2)) {
            String m20884w = xe4.m20884w(r11, C1966R.string.onboarding_selected_content_description);
            av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(AbstractC0119b.m626e(xu3.f42743d, 1.0f));
            DpSize dpSize = DpSize.INSTANCE;
            av3 m16965t = nf4.m16965t(qa7.m18211U(maxWidth360dp, 0.0f, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 0.0f, 13));
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(dpSize.m22712getMediumD9Ej5fM()), g26.f18686T, r11, 0);
            int hashCode = Long.hashCode(r11.f19555T);
            gj4 m11844l = r11.m11844l();
            av3 m1010d = AbstractC0308b.m1010d(r11, m16965t);
            vo0.f40536a.getClass();
            Function0 function0 = C0370d.f4407b;
            r11.m11839i0();
            if (r11.f19554S) {
                r11.m11842k(function0);
            } else {
                r11.m11857r0();
            }
            ha4.m12129z(r11, m17638a, C0370d.f4412g);
            ha4.m12129z(r11, m11844l, C0370d.f4411f);
            ha4.m12122s(r11, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(r11, C0370d.f4416k);
            ha4.m12129z(r11, m1010d, C0370d.f4409d);
            r11.m11831e0(1848061203);
            for (WorkEnvironment workEnvironment : WorkEnvironment.getEntries()) {
                String m20884w2 = xe4.m20884w(r11, workEnvironment.getTitleRes());
                String m20884w3 = xe4.m20884w(r11, workEnvironment.getDescriptionRes());
                boolean z = workEnvironment == OnboardingWorkEnvironmentComposable$lambda$0(zt5Var).getSelection();
                boolean m11832f = r11.m11832f(function1) | r11.m11828d(workEnvironment.ordinal());
                Function0 m11815Q = r11.m11815Q();
                if (m11832f || m11815Q == xo0.f42596a) {
                    m11815Q = new p02(22);
                    m11815Q.f34144e = function1;
                    m11815Q.f34145i = workEnvironment;
                    VarHandle.storeStoreFence();
                    r11.m11851o0(m11815Q);
                }
                SelectionFieldComponentsKt.DescriptiveSelectableCard(m20884w2, m20884w3, z, m20884w, m11815Q, null, r11, 0, 32);
            }
            r11.m11854q(false);
            r11.m11854q(true);
        } else {
            r11.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingWorkEnvironmentComposable$lambda$1$0$0$0$0(Function1 function1, WorkEnvironment workEnvironment) {
        function1.invoke(workEnvironment);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingWorkEnvironmentComposable$lambda$2(Function0 function0, zt5 zt5Var, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            WorkAnswersNextButtonKt.WorkAnswersNextButton(OnboardingWorkEnvironmentComposable$lambda$0(zt5Var).getCanSubmit(), OnboardingWorkEnvironmentComposable$lambda$0(zt5Var).getSubmission(), function0, null, gp0Var, 0, 8);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnboardingWorkEnvironmentComposable$lambda$3(StateFlow stateFlow, Function1 function1, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        OnboardingWorkEnvironmentComposable(stateFlow, function1, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void WorkEnvironmentEmptyPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(143281450);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WorkEnvironmentPreview(null, null, gp0Var, 0, 3);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(28);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentEmptyPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WorkEnvironmentEmptyPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void WorkEnvironmentNoPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1244033074);
        int i2 = 2;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WorkEnvironmentPreview(WorkEnvironment.f14750NO, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentNoPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WorkEnvironmentNoPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final void WorkEnvironmentPreview(WorkEnvironment workEnvironment, WorkAnswersSubmission workAnswersSubmission, yo0 yo0Var, int i, int i2) {
        int i3;
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(463434897);
        int i4 = i2 & 1;
        int i5 = 4;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (gp0Var.m11828d(workEnvironment == null ? -1 : workEnvironment.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= gp0Var.m11828d(workAnswersSubmission != null ? workAnswersSubmission.ordinal() : -1) ? 32 : 16;
        }
        int i7 = 1;
        if (gp0Var.m11817V(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                workEnvironment = null;
            }
            if (i6 != 0) {
                workAnswersSubmission = WorkAnswersSubmission.Idle;
            }
            Object m11815Q = gp0Var.m11815Q();
            Object obj = xo0.f42596a;
            if (m11815Q == obj) {
                m11815Q = StateFlowKt.m15518a(new WorkEnvironmentUiState(workEnvironment, workAnswersSubmission));
                gp0Var.m11851o0(m11815Q);
            }
            MutableStateFlow mutableStateFlow = (MutableStateFlow) m11815Q;
            FillElement fillElement = AbstractC0119b.f2069c;
            boolean m11836h = gp0Var.m11836h(mutableStateFlow);
            Object m11815Q2 = gp0Var.m11815Q();
            Object obj2 = m11815Q2;
            if (m11836h || m11815Q2 == obj) {
                g74 g74Var = new g74(i5);
                g74Var.f18849e = mutableStateFlow;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(g74Var);
                obj2 = g74Var;
            }
            Function1 function1 = (Function1) obj2;
            Object m11815Q3 = gp0Var.m11815Q();
            if (m11815Q3 == obj) {
                m11815Q3 = new a84(i7);
                gp0Var.m11851o0(m11815Q3);
            }
            OnboardingWorkEnvironmentComposable(mutableStateFlow, function1, (Function0) m11815Q3, fillElement, gp0Var, 3456, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3460n5 c3460n5 = new C3460n5(9);
            c3460n5.f31914w = workEnvironment;
            c3460n5.f31911e = workAnswersSubmission;
            c3460n5.f31912i = i;
            c3460n5.f31913v = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3460n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentPreview$lambda$1$0(MutableStateFlow mutableStateFlow, WorkEnvironment workEnvironment) {
        workEnvironment.getClass();
        mutableStateFlow.setValue(WorkEnvironmentUiState.copy$default((WorkEnvironmentUiState) mutableStateFlow.getValue(), workEnvironment, null, 2, null));
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentPreview$lambda$3(WorkEnvironment workEnvironment, WorkAnswersSubmission workAnswersSubmission, int i, int i2, yo0 yo0Var, int i3) {
        WorkEnvironmentPreview(workEnvironment, workAnswersSubmission, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void WorkEnvironmentSaveFailedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-885793515);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WorkEnvironmentPreview(WorkEnvironment.SOMETIMES, WorkAnswersSubmission.Failed, gp0Var, 54, 0);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentSaveFailedPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WorkEnvironmentSaveFailedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void WorkEnvironmentSometimesPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(2058507461);
        int i2 = 1;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WorkEnvironmentPreview(WorkEnvironment.SOMETIMES, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            k84 k84Var = new k84(i2);
            k84Var.f26777e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = k84Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentSometimesPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WorkEnvironmentSometimesPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void WorkEnvironmentYesPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(70702288);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            WorkEnvironmentPreview(WorkEnvironment.YES, null, gp0Var, 6, 2);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            l74 l74Var = new l74(29);
            l74Var.f29925e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = l74Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkEnvironmentYesPreview$lambda$0(int i, yo0 yo0Var, int i2) {
        WorkEnvironmentYesPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/OtherRoleInputTransformation.java =====
package com.wispr.p010ui.onboarding.composable.work;

import kotlin.Metadata;
import p000.k46;
import p000.no2;
import p000.rg5;
import p000.t13;
import p000.we0;

@Metadata(m14735d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14736d2 = {"Lcom/wispr/ui/onboarding/composable/work/OtherRoleInputTransformation;", "Lno2;", "<init>", "()V", "Lk46;", "", "transformInput", "(Lk46;)V", "ui"}, m14737k = 1, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class OtherRoleInputTransformation implements no2 {
    public static final int $stable = 0;
    public static final OtherRoleInputTransformation INSTANCE = new OtherRoleInputTransformation();

    private OtherRoleInputTransformation() {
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

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/RolePickerDialogKt.java =====
package com.wispr.p010ui.onboarding.composable.work;

import android.content.res.Resources;
import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.lazy.C0125c;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.platform.AbstractC0415g;
import androidx.compose.p001ui.platform.AbstractC0424p;
import androidx.compose.p001ui.semantics.AbstractC0441d;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import androidx.compose.p001ui.semantics.C0444g;
import androidx.compose.p001ui.window.AbstractC0467b;
import androidx.compose.runtime.AbstractC0302h;
import androidx.compose.runtime.internal.C0303a;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.SearchComponentsKt;
import com.wispr.design.components.SelectableComponentsKt;
import com.wispr.design.extension.BrushExtensionKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.design.preview.FlowScreenPreviews;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.accessibility.AccessibilityEventProcessor;
import com.wispr.p010ui.onboarding.work.OnboardingRole;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import p000.AbstractC3839wo;
import p000.C3220k2;
import p000.C3443mq;
import p000.C3504oa;
import p000.C3763uo;
import p000.a85;
import p000.av3;
import p000.b00;
import p000.b85;
import p000.c53;
import p000.c85;
import p000.db7;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.i13;
import p000.ja3;
import p000.kl4;
import p000.lg5;
import p000.ll4;
import p000.nf4;
import p000.np3;
import p000.np4;
import p000.nx3;
import p000.ok0;
import p000.ol0;
import p000.q66;
import p000.qa3;
import p000.qa7;
import p000.ql0;
import p000.qm1;
import p000.qm6;
import p000.ra7;
import p000.rg5;
import p000.sa3;
import p000.t03;
import p000.t05;
import p000.tf6;
import p000.v52;
import p000.vb4;
import p000.vo0;
import p000.wk0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.y73;
import p000.yo0;
import p000.zb1;
import p000.zt5;
import p000.zx6;

@Metadata(m14735d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u001aI\u0010\t\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001aQ\u0010\u000e\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0019\u0010\u0017\u001a\u000f\u0010\u001a\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001a\u0010\u0017¨\u0006\u001c²\u0006\u0012\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u00008\nX\u008a\u0084\u0002"}, m14736d2 = {"", "Lcom/wispr/ui/onboarding/work/OnboardingRole;", "roleOrder", "selectedRole", "Lkotlin/Function1;", "", "onRoleSelected", "Lkotlin/Function0;", "onDismiss", "RolePickerDialog", "(Ljava/util/List;Lcom/wispr/ui/onboarding/work/OnboardingRole;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "Lq66;", "searchState", "onBack", "RolePickerContent", "(Ljava/util/List;Lcom/wispr/ui/onboarding/work/OnboardingRole;Lq66;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lyo0;I)V", "La85;", "options", "", "query", "filterRoles", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "RolePickerNoSelectionPreview", "(Lyo0;I)V", "RolePickerSelectedPreview", "RolePickerSearchPreview", "RolePickerNoMatchPreview", "visibleOptions", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class RolePickerDialogKt {
    private static final void RolePickerContent(List<? extends OnboardingRole> list, OnboardingRole onboardingRole, q66 q66Var, Function1<? super OnboardingRole, Unit> function1, Function0<Unit> function0, yo0 yo0Var, int i) {
        gp0 gp0Var;
        Object m983e;
        int i2 = i;
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(1523833334);
        int i3 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? gp0Var2.m11832f(list) : gp0Var2.m11836h(list) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= gp0Var2.m11828d(onboardingRole == null ? -1 : onboardingRole.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= gp0Var2.m11832f(q66Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= gp0Var2.m11836h(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? AccessibilityEventProcessor.CONTENT_CHANGE_TYPE_EXPANDED : 8192;
        }
        if (gp0Var2.m11817V(i3 & 1, (i3 & 9363) != 9362)) {
            Resources resources = (Resources) gp0Var2.m11840j(AbstractC0415g.f4838c);
            boolean m11832f = ((i3 & 14) == 4 || ((i3 & 8) != 0 && gp0Var2.m11832f(list))) | gp0Var2.m11832f(resources);
            Object m11815Q = gp0Var2.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            Object obj = m11815Q;
            if (m11832f || m11815Q == tf6Var) {
                ArrayList arrayList = new ArrayList(ok0.m17613p(list, 10));
                for (OnboardingRole onboardingRole2 : list) {
                    String string = resources.getString(onboardingRole2.getLabelRes());
                    string.getClass();
                    a85 a85Var = new a85();
                    a85Var.f227a = onboardingRole2;
                    a85Var.f228b = string;
                    VarHandle.storeStoreFence();
                    arrayList.add(a85Var);
                }
                gp0Var2.m11851o0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            boolean m11832f2 = gp0Var2.m11832f(list2) | ((i3 & 896) == 256);
            Object m11815Q2 = gp0Var2.m11815Q();
            if (m11832f2 || m11815Q2 == tf6Var) {
                c53 c53Var = new c53(1);
                c53Var.f8458e = list2;
                c53Var.f8459i = q66Var;
                VarHandle.storeStoreFence();
                m983e = AbstractC0302h.m983e(c53Var);
                gp0Var2.m11851o0(m983e);
            } else {
                m983e = m11815Q2;
            }
            zt5 zt5Var = (zt5) m983e;
            C0125c m18994a = sa3.m18994a(gp0Var2);
            av3 m9192H = db7.m9192H(db7.m9216c0(nx3.m17272q(AbstractC0119b.f2069c, wk0.f41513f, np3.f32564O), AbstractC0424p.m1486a(), new qm6(24)));
            DpSize dpSize = DpSize.INSTANCE;
            av3 m18209S = qa7.m18209S(m9192H, dpSize.m22712getMediumD9Ej5fM(), 0.0f, 2);
            ql0 m17638a = ol0.m17638a(AbstractC3839wo.f41611c, g26.f18686T, gp0Var2, 0);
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
            ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
            ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
            ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
            ha4.m12126w(gp0Var2, C0370d.f4416k);
            ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
            ra7.m18587c(function0, null, false, null, null, ComposableSingletons$RolePickerDialogKt.INSTANCE.m22869getLambda$1160569886$ui(), gp0Var2, ((i3 >> 12) & 14) | 1572864, 62);
            float m22715getSmallD9Ej5fM = dpSize.m22715getSmallD9Ej5fM();
            xu3 xu3Var = xu3.f42743d;
            av3 m18211U = qa7.m18211U(xu3Var, 0.0f, m22715getSmallD9Ej5fM, 0.0f, 0.0f, 13);
            Object m11815Q3 = gp0Var2.m11815Q();
            if (m11815Q3 == tf6Var) {
                m11815Q3 = new kl4(16);
                gp0Var2.m11851o0(m11815Q3);
            }
            h76.m12055d(xe4.m20884w(gp0Var2, C1966R.string.onboarding_role_picker_title), lg5.m16097c(m18211U, false, (Function1) m11815Q3), 0L, null, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, TypeKt.getExtraLargeTextStyle(), gp0Var2, 0, 0, 131068);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22710getLargeD9Ej5fM()));
            int i4 = i3;
            SearchComponentsKt.SearchBox(ModifierExtensionKt.maxWidth360dp(xu3Var), q66Var, xe4.m20884w(gp0Var2, C1966R.string.onboarding_role_search_hint), gp0Var2, (i3 >> 3) & 112, 0);
            nf4.m16947b(gp0Var2, AbstractC0119b.m628g(xu3Var, dpSize.m22712getMediumD9Ej5fM()));
            av3 fadingEdge = ModifierExtensionKt.fadingEdge(ColumnScopeInstance.f2043a.m621c(AbstractC0119b.m626e(xu3Var, 1.0f), 1.0f, true), BrushExtensionKt.defaultFadingEdgeBrush(m18994a, gp0Var2, 0));
            C3763uo m20583g = AbstractC3839wo.m20583g(dpSize.m22715getSmallD9Ej5fM());
            boolean m11832f3 = gp0Var2.m11832f(zt5Var) | ((i4 & 112) == 32) | ((i4 & 7168) == 2048);
            Object m11815Q4 = gp0Var2.m11815Q();
            Object obj2 = m11815Q4;
            if (m11832f3 || m11815Q4 == tf6Var) {
                b85 b85Var = new b85(0);
                b85Var.f7518e = zt5Var;
                b85Var.f7519i = onboardingRole;
                b85Var.f7520v = function1;
                VarHandle.storeStoreFence();
                gp0Var2.m11851o0(b85Var);
                obj2 = b85Var;
            }
            i2 = i;
            zx6.m21722b(fadingEdge, m18994a, null, m20583g, null, null, false, null, (Function1) obj2, gp0Var2, 0, 492);
            gp0 gp0Var3 = gp0Var2;
            gp0Var3.m11854q(true);
            gp0Var = gp0Var3;
        } else {
            gp0Var2.m11820Y();
            gp0Var = gp0Var2;
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3443mq c3443mq = new C3443mq(7);
            c3443mq.f31449i = list;
            c3443mq.f31450v = onboardingRole;
            c3443mq.f31445A = q66Var;
            c3443mq.f31451w = function1;
            c3443mq.f31446B = function0;
            c3443mq.f31448e = i2;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3443mq;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List RolePickerContent$lambda$1$0(List list, q66 q66Var) {
        return filterRoles(list, q66Var.m18146c().f29821i.toString());
    }

    private static final List<a85> RolePickerContent$lambda$2(zt5 zt5Var) {
        return (List) zt5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerContent$lambda$3$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        t03[] t03VarArr = AbstractC0443f.f5069a;
        C0444g c0444g = AbstractC0441d.f5048h;
        Unit unit = Unit.f27308a;
        rg5Var.mo1500a(c0444g, unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerContent$lambda$3$1$0(zt5 zt5Var, final OnboardingRole onboardingRole, final Function1 function1, qa3 qa3Var) {
        qa3Var.getClass();
        final List<a85> RolePickerContent$lambda$2 = RolePickerContent$lambda$2(zt5Var);
        final kl4 kl4Var = new kl4(14);
        final C2138xde3041a4 c2138xde3041a4 = new Function1() { // from class: com.wispr.ui.onboarding.composable.work.RolePickerDialogKt$RolePickerContent$lambda$3$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((a85) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(a85 a85Var) {
                return null;
            }
        };
        ((ja3) qa3Var).m14137a0(RolePickerContent$lambda$2.size(), new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.work.RolePickerDialogKt$RolePickerContent$lambda$3$1$0$$inlined$items$default$2
            public final Object invoke(int i) {
                return Function1.this.invoke(RolePickerContent$lambda$2.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new Function1<Integer, Object>() { // from class: com.wispr.ui.onboarding.composable.work.RolePickerDialogKt$RolePickerContent$lambda$3$1$0$$inlined$items$default$3
            public final Object invoke(int i) {
                return Function1.this.invoke(RolePickerContent$lambda$2.get(i));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }, new C0303a(true, 802480018, new v52() { // from class: com.wispr.ui.onboarding.composable.work.RolePickerDialogKt$RolePickerContent$lambda$3$1$0$$inlined$items$default$4
            /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
            
                if (r14 == p000.xo0.f42596a) goto L31;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke(y73 y73Var, int i, yo0 yo0Var, int i2) {
                int i3;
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
                a85 a85Var = (a85) RolePickerContent$lambda$2.get(i);
                gp0Var.m11831e0(426475377);
                av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3.f42743d);
                String str = a85Var.f228b;
                boolean z = a85Var.f227a == onboardingRole;
                boolean m11832f = gp0Var.m11832f(function1) | gp0Var.m11832f(a85Var);
                Object m11815Q = gp0Var.m11815Q();
                if (!m11832f) {
                    obj = m11815Q;
                }
                Function1 function12 = function1;
                C3220k2 c3220k2 = new C3220k2(23);
                c3220k2.f26563e = function12;
                c3220k2.f26564i = a85Var;
                VarHandle.storeStoreFence();
                gp0Var.m11851o0(c3220k2);
                obj = c3220k2;
                SelectableComponentsKt.AttributionSelector(maxWidth360dp, str, z, null, (Function0) obj, gp0Var, 0, 8);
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
    public static final Object RolePickerContent$lambda$3$1$0$0(a85 a85Var) {
        a85Var.getClass();
        return a85Var.f227a.name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerContent$lambda$4(List list, OnboardingRole onboardingRole, q66 q66Var, Function1 function1, Function0 function0, int i, yo0 yo0Var, int i2) {
        RolePickerContent(list, onboardingRole, q66Var, function1, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    public static final void RolePickerDialog(List<? extends OnboardingRole> list, OnboardingRole onboardingRole, Function1<? super OnboardingRole, Unit> function1, Function0<Unit> function0, yo0 yo0Var, int i) {
        int i2;
        Function0<Unit> function02;
        list.getClass();
        function1.getClass();
        function0.getClass();
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1768444053);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? gp0Var.m11832f(list) : gp0Var.m11836h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gp0Var.m11828d(onboardingRole == null ? -1 : onboardingRole.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gp0Var.m11836h(function1) ? y13.f42929j : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gp0Var.m11836h(function0) ? 2048 : 1024;
        }
        boolean z = false;
        if (gp0Var.m11817V(i2 & 1, (i2 & 1171) != 1170)) {
            zb1 zb1Var = new zb1(39, z, z);
            b00 b00Var = new b00(5);
            b00Var.f7351e = list;
            b00Var.f7352i = onboardingRole;
            b00Var.f7353v = function1;
            b00Var.f7354w = function0;
            VarHandle.storeStoreFence();
            function02 = function0;
            AbstractC0467b.m1565a(function02, zb1Var, i13.m12497E(1760506846, b00Var, gp0Var), gp0Var, ((i2 >> 9) & 14) | 432, 0);
        } else {
            function02 = function0;
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            C3504oa c3504oa = new C3504oa(10);
            c3504oa.f33177w = list;
            c3504oa.f33172A = onboardingRole;
            c3504oa.f33174e = function1;
            c3504oa.f33176v = function02;
            c3504oa.f33175i = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = c3504oa;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerDialog$lambda$0(List list, OnboardingRole onboardingRole, Function1 function1, Function0 function0, yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        if (gp0Var.m11817V(i & 1, (i & 3) != 2)) {
            RolePickerContent(list, onboardingRole, vb4.m20011E(null, gp0Var, 0, 3), function1, function0, gp0Var, 0);
        } else {
            gp0Var.m11820Y();
        }
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerDialog$lambda$1(List list, OnboardingRole onboardingRole, Function1 function1, Function0 function0, int i, yo0 yo0Var, int i2) {
        RolePickerDialog(list, onboardingRole, function1, function0, yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void RolePickerNoMatchPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(1816888957);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            qm1 entries = OnboardingRole.getEntries();
            q66 m20011E = vb4.m20011E("astronaut", gp0Var, 6, 2);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new kl4(13);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new np4(27);
                gp0Var.m11851o0(m11815Q2);
            }
            RolePickerContent(entries, null, m20011E, function1, (Function0) m11815Q2, gp0Var, 27696);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(17);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerNoMatchPreview$lambda$0$0(OnboardingRole onboardingRole) {
        onboardingRole.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerNoMatchPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        RolePickerNoMatchPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void RolePickerNoSelectionPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-1315818492);
        int i2 = 0;
        if (gp0Var.m11817V(i & 1, i != 0)) {
            qm1 entries = OnboardingRole.getEntries();
            q66 m20011E = vb4.m20011E(null, gp0Var, 0, 3);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new kl4(17);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new c85(i2);
                gp0Var.m11851o0(m11815Q2);
            }
            RolePickerContent(entries, null, m20011E, function1, (Function0) m11815Q2, gp0Var, 27696);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(20);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerNoSelectionPreview$lambda$0$0(OnboardingRole onboardingRole) {
        onboardingRole.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerNoSelectionPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        RolePickerNoSelectionPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void RolePickerSearchPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(-84717499);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            qm1 entries = OnboardingRole.getEntries();
            q66 m20011E = vb4.m20011E("de", gp0Var, 6, 2);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new kl4(12);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new np4(29);
                gp0Var.m11851o0(m11815Q2);
            }
            RolePickerContent(entries, null, m20011E, function1, (Function0) m11815Q2, gp0Var, 27696);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(19);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerSearchPreview$lambda$0$0(OnboardingRole onboardingRole) {
        onboardingRole.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerSearchPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        RolePickerSearchPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    @FlowScreenPreviews
    private static final void RolePickerSelectedPreview(yo0 yo0Var, int i) {
        gp0 gp0Var = (gp0) yo0Var;
        gp0Var.m11835g0(280582648);
        if (gp0Var.m11817V(i & 1, i != 0)) {
            qm1 entries = OnboardingRole.getEntries();
            OnboardingRole onboardingRole = OnboardingRole.DEVELOPER;
            q66 m20011E = vb4.m20011E(null, gp0Var, 0, 3);
            Object m11815Q = gp0Var.m11815Q();
            tf6 tf6Var = xo0.f42596a;
            if (m11815Q == tf6Var) {
                m11815Q = new kl4(15);
                gp0Var.m11851o0(m11815Q);
            }
            Function1 function1 = (Function1) m11815Q;
            Object m11815Q2 = gp0Var.m11815Q();
            if (m11815Q2 == tf6Var) {
                m11815Q2 = new np4(28);
                gp0Var.m11851o0(m11815Q2);
            }
            RolePickerContent(entries, onboardingRole, m20011E, function1, (Function0) m11815Q2, gp0Var, 27696);
        } else {
            gp0Var.m11820Y();
        }
        t05 m11860u = gp0Var.m11860u();
        if (m11860u != null) {
            ll4 ll4Var = new ll4(18);
            ll4Var.f30341e = i;
            VarHandle.storeStoreFence();
            m11860u.f38135d = ll4Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerSelectedPreview$lambda$0$0(OnboardingRole onboardingRole) {
        onboardingRole.getClass();
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RolePickerSelectedPreview$lambda$2(int i, yo0 yo0Var, int i2) {
        RolePickerSelectedPreview(yo0Var, ec4.m9957S(i | 1));
        return Unit.f27308a;
    }

    private static final List<a85> filterRoles(List<a85> list, String str) {
        String obj = StringsKt.m15189h0(str).toString();
        if (obj.length() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            a85 a85Var = (a85) obj2;
            if (a85Var.f227a == OnboardingRole.OTHER || StringsKt.m15161F(a85Var.f228b, obj, true)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}

// ===== FILE: com/wispr/p010ui/onboarding/composable/work/WorkAnswersNextButtonKt.java =====
package com.wispr.p010ui.onboarding.composable.work;

import androidx.compose.foundation.layout.AbstractC0119b;
import androidx.compose.p001ui.AbstractC0308b;
import androidx.compose.p001ui.node.C0370d;
import androidx.compose.p001ui.semantics.AbstractC0443f;
import com.wispr.design.ColorKt;
import com.wispr.design.DpSize;
import com.wispr.design.TypeKt;
import com.wispr.design.components.ButtonComponentsKt;
import com.wispr.design.extension.ModifierExtensionKt;
import com.wispr.p010ui.C1966R;
import com.wispr.p010ui.onboarding.work.WorkAnswersSubmission;
import java.lang.invoke.VarHandle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000.AbstractC3839wo;
import p000.C2394g6;
import p000.a36;
import p000.av3;
import p000.ec4;
import p000.g26;
import p000.gj4;
import p000.gp0;
import p000.h76;
import p000.ha4;
import p000.kv6;
import p000.lg5;
import p000.ol0;
import p000.ql0;
import p000.rg5;
import p000.t05;
import p000.vo0;
import p000.xe4;
import p000.xo0;
import p000.xu3;
import p000.y13;
import p000.yo0;

@Metadata(m14735d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m14736d2 = {"", "enabled", "Lcom/wispr/ui/onboarding/work/WorkAnswersSubmission;", "submission", "Lkotlin/Function0;", "", "onClick", "Lav3;", "modifier", "WorkAnswersNextButton", "(ZLcom/wispr/ui/onboarding/work/WorkAnswersSubmission;Lkotlin/jvm/functions/Function0;Lav3;Lyo0;II)V", "ui"}, m14737k = 2, m14738mv = {2, 4, 0}, m14740xi = 48)
/* loaded from: classes3.dex */
public final class WorkAnswersNextButtonKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void WorkAnswersNextButton(boolean z, WorkAnswersSubmission workAnswersSubmission, Function0<Unit> function0, av3 av3Var, yo0 yo0Var, int i, int i2) {
        int i3;
        av3 av3Var2;
        av3 av3Var3;
        t05 m11860u;
        gp0 gp0Var;
        boolean z2;
        boolean z3;
        workAnswersSubmission.getClass();
        function0.getClass();
        gp0 gp0Var2 = (gp0) yo0Var;
        gp0Var2.m11835g0(378680982);
        if ((i & 6) == 0) {
            i3 = (gp0Var2.m11834g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gp0Var2.m11828d(workAnswersSubmission.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gp0Var2.m11836h(function0) ? y13.f42929j : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            av3Var2 = av3Var;
            i3 |= gp0Var2.m11832f(av3Var2) ? 2048 : 1024;
            if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
                gp0Var2.m11820Y();
                av3Var3 = av3Var2;
            } else {
                xu3 xu3Var = xu3.f42743d;
                av3 av3Var4 = i4 != 0 ? xu3Var : av3Var2;
                boolean z4 = workAnswersSubmission == WorkAnswersSubmission.Failed;
                av3 m626e = AbstractC0119b.m626e(av3Var4, 1.0f);
                ql0 m17638a = ol0.m17638a(AbstractC3839wo.m20583g(DpSize.INSTANCE.m22715getSmallD9Ej5fM()), g26.f18687U, gp0Var2, 48);
                int hashCode = Long.hashCode(gp0Var2.f19555T);
                gj4 m11844l = gp0Var2.m11844l();
                av3 m1010d = AbstractC0308b.m1010d(gp0Var2, m626e);
                vo0.f40536a.getClass();
                Function0 function02 = C0370d.f4407b;
                gp0Var2.m11839i0();
                if (gp0Var2.f19554S) {
                    gp0Var2.m11842k(function02);
                } else {
                    gp0Var2.m11857r0();
                }
                ha4.m12129z(gp0Var2, m17638a, C0370d.f4412g);
                ha4.m12129z(gp0Var2, m11844l, C0370d.f4411f);
                ha4.m12122s(gp0Var2, Integer.valueOf(hashCode), C0370d.f4415j);
                ha4.m12126w(gp0Var2, C0370d.f4416k);
                ha4.m12129z(gp0Var2, m1010d, C0370d.f4409d);
                if (z4) {
                    gp0Var2.m11831e0(900930787);
                    av3 maxWidth360dp = ModifierExtensionKt.maxWidth360dp(xu3Var);
                    Object m11815Q = gp0Var2.m11815Q();
                    if (m11815Q == xo0.f42596a) {
                        z3 = false;
                        m11815Q = new kv6(0 == true ? 1 : 0);
                        gp0Var2.m11851o0(m11815Q);
                    } else {
                        z3 = false;
                    }
                    z2 = true;
                    h76.m12055d(xe4.m20884w(gp0Var2, C1966R.string.onboarding_work_answers_save_failed), lg5.m16097c(maxWidth360dp, z3, (Function1) m11815Q), ColorKt.getNeutral800(), null, 0L, null, 0L, a36.m68a(3), 0L, 0, false, 0, 0, null, TypeKt.getDefaultTextStyle(), gp0Var2, 0, 0, 130040);
                    gp0Var = gp0Var2;
                    gp0Var.m11854q(z3);
                } else {
                    gp0Var = gp0Var2;
                    z2 = true;
                    gp0Var.m11831e0(901297238);
                    gp0Var.m11854q(false);
                }
                av3Var3 = av3Var4;
                gp0 gp0Var3 = gp0Var;
                boolean z5 = z2;
                gp0Var2 = gp0Var3;
                ButtonComponentsKt.OnboardingButton(null, z, xe4.m20884w(gp0Var, z4 ? C1966R.string.onboarding_work_answers_retry : C1966R.string.onboarding_work_answers_next), function0, gp0Var2, (i3 << 3) & 7280, 1);
                gp0Var2.m11854q(z5);
            }
            m11860u = gp0Var2.m11860u();
            if (m11860u == null) {
                C2394g6 c2394g6 = new C2394g6(6);
                c2394g6.f18812i = z;
                c2394g6.f18808A = workAnswersSubmission;
                c2394g6.f18809B = function0;
                c2394g6.f18811e = av3Var3;
                c2394g6.f18813v = i;
                c2394g6.f18814w = i2;
                VarHandle.storeStoreFence();
                m11860u.f38135d = c2394g6;
                return;
            }
            return;
        }
        av3Var2 = av3Var;
        if (gp0Var2.m11817V(i3 & 1, (i3 & 1171) == 1170)) {
        }
        m11860u = gp0Var2.m11860u();
        if (m11860u == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkAnswersNextButton$lambda$0$0$0(rg5 rg5Var) {
        rg5Var.getClass();
        AbstractC0443f.m1529i(rg5Var, 0);
        return Unit.f27308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkAnswersNextButton$lambda$1(boolean z, WorkAnswersSubmission workAnswersSubmission, Function0 function0, av3 av3Var, int i, int i2, yo0 yo0Var, int i3) {
        WorkAnswersNextButton(z, workAnswersSubmission, function0, av3Var, yo0Var, ec4.m9957S(i | 1), i2);
        return Unit.f27308a;
    }
}
